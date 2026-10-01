// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.types;

import org.joml2.*;
import org.joml2.Math;
import org.joml2.internal.storeload.*;
import jdk.incubator.vector.*;
import org.joml2.internal.simd.*;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import org.joml2.internal.unsafe.HeapSegments;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.DoubleBuffer;

/**
 * Generated implementation of {@link FloatTransform} backed by a {@code float[]} array, with Vector
 * API SIMD kernels where profitable.
 * <p>
 * Not part of the public API - obtain instances through the {@link Joml} factory methods.
 */
public final class FloatTransformImpl implements FloatTransform {
    public float[] data;

    /** Store/load dispatch targets, picked on the first store/load (see {@code Joml.storeLoadBackend()}). */
    private static final class StoreLoad {
        static final FloatTransformSegOps SEG_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new FloatTransformSegOpsUnsafe()
            : new FloatTransformSegOpsMS();
        static final FloatTransformBbOps BB_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new FloatTransformBbOpsUnsafe()
            : new FloatTransformBbOpsApi();
        static final FloatTransformRawOps RAW_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new FloatTransformRawOpsUnsafe()
            : new FloatTransformRawOpsApi();
    }

    public FloatTransformImpl() {
        data = new float[10];
        data[6] = 1;
        data[7] = 1;
        data[8] = 1;
        data[9] = 1;
    }

    public FloatTransformImpl(float tX, float tY, float tZ, float rX, float rY, float rZ, float rW, float sX, float sY, float sZ) {
        float[] dd = this.data = new float[10];
        dd[0] = tX;
        dd[1] = tY;
        dd[2] = tZ;
        dd[3] = rX;
        dd[4] = rY;
        dd[5] = rZ;
        dd[6] = rW;
        dd[7] = sX;
        dd[8] = sY;
        dd[9] = sZ;
    }

    public FloatTransformImpl(FloatTransformR src) {
        float[] srcData = ((FloatTransformImpl) src).data;
        float[] dd = this.data = new float[10];
        dd[0] = srcData[0];
        dd[1] = srcData[1];
        dd[2] = srcData[2];
        dd[3] = srcData[3];
        dd[4] = srcData[4];
        dd[5] = srcData[5];
        dd[6] = srcData[6];
        dd[7] = srcData[7];
        dd[8] = srcData[8];
        dd[9] = srcData[9];
    }

    /**
     * Set this transform to the rotation of {@code angle} radians about the axis {@code axis},
     * combined with a translation by {@code translation}.
     * <p>
     * Valid input: {@code axis} must have unit length.
     *
     * @param axis the rotation axis
     * @param angle the angle in radians
     * @param translation the translation
     * @return this
     */
    @Mutated public FloatTransform makeFromAxisAngle(Float3R axis, float angle, Float3R translation) {
        float[] axisData = ((Float3Impl) axis).data;
        float[] translationData = ((Float3Impl) translation).data;
        float axisX = axisData[0];
        float axisY = axisData[1];
        float axisZ = axisData[2];
        float translationY = translationData[1];
        float translationZ = translationData[2];
        float[] dd = this.data;
        float _t0 = 0.5f * angle;
        float _t1 = Math.sinWithCos(_t0);
        dd[0] = translationData[0];
        dd[1] = translationY;
        dd[2] = translationZ;
        dd[3] = axisX * _t1;
        dd[4] = axisY * _t1;
        dd[5] = axisZ * _t1;
        dd[6] = Math.cosWithSin(_t0);
        dd[7] = 1.0f;
        dd[8] = 1.0f;
        dd[9] = 1.0f;
        return this;
    }

    /**
     * Set this transform to the rotation of {@code angle} radians about the axis ({@code axisX},
     * {@code axisY}, {@code axisZ}), combined with a translation by ({@code translationX},
     * {@code translationY}, {@code translationZ}).
     * <p>
     * Valid input: {@code (axisX, axisY, axisZ)} must have unit length.
     *
     * @param axisX the {@code x} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @param axisY the {@code y} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @param axisZ the {@code z} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @param angle the angle in radians
     * @param translationX the {@code x} component of the vector
     *        {@code (translationX, translationY, translationZ)}
     * @param translationY the {@code y} component of the vector
     *        {@code (translationX, translationY, translationZ)}
     * @param translationZ the {@code z} component of the vector
     *        {@code (translationX, translationY, translationZ)}
     * @return this
     */
    @Mutated public FloatTransform makeFromAxisAngle(float axisX, float axisY, float axisZ, float angle, float translationX, float translationY, float translationZ) {
        float[] dd = this.data;
        float _t0 = 0.5f * angle;
        float _t1 = Math.sinWithCos(_t0);
        dd[0] = translationX;
        dd[1] = translationY;
        dd[2] = translationZ;
        dd[3] = axisX * _t1;
        dd[4] = axisY * _t1;
        dd[5] = axisZ * _t1;
        dd[6] = Math.cosWithSin(_t0);
        dd[7] = 1.0f;
        dd[8] = 1.0f;
        dd[9] = 1.0f;
        return this;
    }

    /**
     * Set this transform to a rigid transformation that first rotates by {@code rotation} and then
     * translates by {@code translation} ({@code T * R}).
     * <p>
     * Valid input: {@code rotation} must have unit length.
     *
     * @param translation the translation
     * @param rotation the rotation
     * @return this
     */
    @Mutated public FloatTransform makeTranslationRotation(Float3R translation, FloatQuatR rotation) {
        float[] translationData = ((Float3Impl) translation).data;
        float[] rotationData = ((FloatQuatImpl) rotation).data;
        float translationY = translationData[1];
        float translationZ = translationData[2];
        float rotationX = rotationData[0];
        float rotationY = rotationData[1];
        float rotationZ = rotationData[2];
        float rotationW = rotationData[3];
        float[] dd = this.data;
        dd[0] = translationData[0];
        dd[1] = translationY;
        dd[2] = translationZ;
        dd[3] = rotationX;
        dd[4] = rotationY;
        dd[5] = rotationZ;
        dd[6] = rotationW;
        dd[7] = 1.0f;
        dd[8] = 1.0f;
        dd[9] = 1.0f;
        return this;
    }

    /**
     * Set this transform to a rigid transformation that first rotates by ({@code rotationX},
     * {@code rotationY}, {@code rotationZ}, {@code rotationW}) and then translates by
     * ({@code translationX}, {@code translationY}, {@code translationZ}) ({@code T * R}).
     * <p>
     * Valid input: {@code (rotationX, rotationY, rotationZ, rotationW)} must have unit length.
     *
     * @param translationX the {@code x} component of the vector
     *        {@code (translationX, translationY, translationZ)}
     * @param translationY the {@code y} component of the vector
     *        {@code (translationX, translationY, translationZ)}
     * @param translationZ the {@code z} component of the vector
     *        {@code (translationX, translationY, translationZ)}
     * @param rotationX the {@code x} component of the quaternion
     *        {@code (rotationX, rotationY, rotationZ, rotationW)}
     * @param rotationY the {@code y} component of the quaternion
     *        {@code (rotationX, rotationY, rotationZ, rotationW)}
     * @param rotationZ the {@code z} component of the quaternion
     *        {@code (rotationX, rotationY, rotationZ, rotationW)}
     * @param rotationW the {@code w} component of the quaternion
     *        {@code (rotationX, rotationY, rotationZ, rotationW)}
     * @return this
     */
    @Mutated public FloatTransform makeTranslationRotation(float translationX, float translationY, float translationZ, float rotationX, float rotationY, float rotationZ, float rotationW) {
        float[] dd = this.data;
        dd[0] = translationX;
        dd[1] = translationY;
        dd[2] = translationZ;
        dd[3] = rotationX;
        dd[4] = rotationY;
        dd[5] = rotationZ;
        dd[6] = rotationW;
        dd[7] = 1.0f;
        dd[8] = 1.0f;
        dd[9] = 1.0f;
        return this;
    }

    /**
     * Set this transform to a transform that scales, then rotates, then translates.
     * <p>
     * Valid input: {@code rotation} must have unit length.
     *
     * @param translation the translation
     * @param rotation the rotation
     * @param scale the scale factors
     * @return this
     */
    @Mutated public FloatTransform makeTranslationRotationScale(Float3R translation, FloatQuatR rotation, Float3R scale) {
        float[] translationData = ((Float3Impl) translation).data;
        float[] rotationData = ((FloatQuatImpl) rotation).data;
        float[] scaleData = ((Float3Impl) scale).data;
        float translationY = translationData[1];
        float translationZ = translationData[2];
        float rotationX = rotationData[0];
        float rotationY = rotationData[1];
        float rotationZ = rotationData[2];
        float rotationW = rotationData[3];
        float scaleX = scaleData[0];
        float scaleY = scaleData[1];
        float scaleZ = scaleData[2];
        float[] dd = this.data;
        dd[0] = translationData[0];
        dd[1] = translationY;
        dd[2] = translationZ;
        dd[3] = rotationX;
        dd[4] = rotationY;
        dd[5] = rotationZ;
        dd[6] = rotationW;
        dd[7] = scaleX;
        dd[8] = scaleY;
        dd[9] = scaleZ;
        return this;
    }

    /**
     * Set this transform to a transform that scales, then rotates, then translates.
     * <p>
     * Valid input: {@code (rotationX, rotationY, rotationZ, rotationW)} must have unit length.
     *
     * @param translationX the {@code x} component of the vector
     *        {@code (translationX, translationY, translationZ)}
     * @param translationY the {@code y} component of the vector
     *        {@code (translationX, translationY, translationZ)}
     * @param translationZ the {@code z} component of the vector
     *        {@code (translationX, translationY, translationZ)}
     * @param rotationX the {@code x} component of the quaternion
     *        {@code (rotationX, rotationY, rotationZ, rotationW)}
     * @param rotationY the {@code y} component of the quaternion
     *        {@code (rotationX, rotationY, rotationZ, rotationW)}
     * @param rotationZ the {@code z} component of the quaternion
     *        {@code (rotationX, rotationY, rotationZ, rotationW)}
     * @param rotationW the {@code w} component of the quaternion
     *        {@code (rotationX, rotationY, rotationZ, rotationW)}
     * @param scaleX the {@code x} component of the vector {@code (scaleX, scaleY, scaleZ)}
     * @param scaleY the {@code y} component of the vector {@code (scaleX, scaleY, scaleZ)}
     * @param scaleZ the {@code z} component of the vector {@code (scaleX, scaleY, scaleZ)}
     * @return this
     */
    @Mutated public FloatTransform makeTranslationRotationScale(float translationX, float translationY, float translationZ, float rotationX, float rotationY, float rotationZ, float rotationW, float scaleX, float scaleY, float scaleZ) {
        float[] dd = this.data;
        dd[0] = translationX;
        dd[1] = translationY;
        dd[2] = translationZ;
        dd[3] = rotationX;
        dd[4] = rotationY;
        dd[5] = rotationZ;
        dd[6] = rotationW;
        dd[7] = scaleX;
        dd[8] = scaleY;
        dd[9] = scaleZ;
        return this;
    }

    /**
     * Set this transform to the given values.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param v the transform to copy
     * @return this
     */
    @Mutated public FloatTransform set(FloatTransformR v) {
        float[] vData = ((FloatTransformImpl) v).data;
        float vTY = vData[1];
        float vTZ = vData[2];
        float vRX = vData[3];
        float vRY = vData[4];
        float vRZ = vData[5];
        float vRW = vData[6];
        float vSX = vData[7];
        float vSY = vData[8];
        float vSZ = vData[9];
        float[] dd = this.data;
        dd[0] = vData[0];
        dd[1] = vTY;
        dd[2] = vTZ;
        dd[3] = vRX;
        dd[4] = vRY;
        dd[5] = vRZ;
        dd[6] = vRW;
        dd[7] = vSX;
        dd[8] = vSY;
        dd[9] = vSZ;
        return this;
    }

    /**
     * Set this transform to the given values.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param vTX the {@code tX} component of the transform
     *        {@code (vTX, vTY, vTZ, vRX, vRY, vRZ, vRW, vSX, vSY, vSZ)}
     * @param vTY the {@code tY} component of the transform
     *        {@code (vTX, vTY, vTZ, vRX, vRY, vRZ, vRW, vSX, vSY, vSZ)}
     * @param vTZ the {@code tZ} component of the transform
     *        {@code (vTX, vTY, vTZ, vRX, vRY, vRZ, vRW, vSX, vSY, vSZ)}
     * @param vRX the {@code rX} component of the transform
     *        {@code (vTX, vTY, vTZ, vRX, vRY, vRZ, vRW, vSX, vSY, vSZ)}
     * @param vRY the {@code rY} component of the transform
     *        {@code (vTX, vTY, vTZ, vRX, vRY, vRZ, vRW, vSX, vSY, vSZ)}
     * @param vRZ the {@code rZ} component of the transform
     *        {@code (vTX, vTY, vTZ, vRX, vRY, vRZ, vRW, vSX, vSY, vSZ)}
     * @param vRW the {@code rW} component of the transform
     *        {@code (vTX, vTY, vTZ, vRX, vRY, vRZ, vRW, vSX, vSY, vSZ)}
     * @param vSX the {@code sX} component of the transform
     *        {@code (vTX, vTY, vTZ, vRX, vRY, vRZ, vRW, vSX, vSY, vSZ)}
     * @param vSY the {@code sY} component of the transform
     *        {@code (vTX, vTY, vTZ, vRX, vRY, vRZ, vRW, vSX, vSY, vSZ)}
     * @param vSZ the {@code sZ} component of the transform
     *        {@code (vTX, vTY, vTZ, vRX, vRY, vRZ, vRW, vSX, vSY, vSZ)}
     * @return this
     */
    @Mutated public FloatTransform set(float vTX, float vTY, float vTZ, float vRX, float vRY, float vRZ, float vRW, float vSX, float vSY, float vSZ) {
        float[] dd = this.data;
        dd[0] = vTX;
        dd[1] = vTY;
        dd[2] = vTZ;
        dd[3] = vRX;
        dd[4] = vRY;
        dd[5] = vRZ;
        dd[6] = vRW;
        dd[7] = vSX;
        dd[8] = vSY;
        dd[9] = vSZ;
        return this;
    }

    /**
     * Set the rotation of this transform to {@code r} and store the result in {@code dest}.
     * <p>
     * Valid input: {@code r} must have unit length.
     *
     * @param r the new rotation
     * @param dest the destination
     * @return dest
     */
    public FloatTransform setRotation(FloatQuatR r, @Mutated FloatTransform dest) {
        float[] rData = ((FloatQuatImpl) r).data;
        float rX = rData[0];
        float rY = rData[1];
        float rZ = rData[2];
        float rW = rData[3];
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = rX;
        dd[4] = rY;
        dd[5] = rZ;
        dd[6] = rW;
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Set the rotation of this transform to {@code r} and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: {@code r} must have unit length.
     *
     * @param r the new rotation
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform setRotation(FloatQuatR r, @Mutated DoubleTransform dest) {
        float[] rData = ((FloatQuatImpl) r).data;
        float rX = rData[0];
        float rY = rData[1];
        float rZ = rData[2];
        float rW = rData[3];
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = rX;
        dd[4] = rY;
        dd[5] = rZ;
        dd[6] = rW;
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Set the rotation of this transform to ({@code rX}, {@code rY}, {@code rZ}, {@code rW}) and
     * store the result in {@code dest}.
     * <p>
     * Valid input: {@code (rX, rY, rZ, rW)} must have unit length.
     *
     * @param rX the {@code x} component of the quaternion {@code (rX, rY, rZ, rW)}
     * @param rY the {@code y} component of the quaternion {@code (rX, rY, rZ, rW)}
     * @param rZ the {@code z} component of the quaternion {@code (rX, rY, rZ, rW)}
     * @param rW the {@code w} component of the quaternion {@code (rX, rY, rZ, rW)}
     * @param dest the destination
     * @return dest
     */
    public FloatTransform setRotation(float rX, float rY, float rZ, float rW, @Mutated FloatTransform dest) {
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = rX;
        dd[4] = rY;
        dd[5] = rZ;
        dd[6] = rW;
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Set the rotation of this transform to ({@code rX}, {@code rY}, {@code rZ}, {@code rW}) and
     * store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: {@code (rX, rY, rZ, rW)} must have unit length.
     *
     * @param rX the {@code x} component of the quaternion {@code (rX, rY, rZ, rW)}
     * @param rY the {@code y} component of the quaternion {@code (rX, rY, rZ, rW)}
     * @param rZ the {@code z} component of the quaternion {@code (rX, rY, rZ, rW)}
     * @param rW the {@code w} component of the quaternion {@code (rX, rY, rZ, rW)}
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform setRotation(float rX, float rY, float rZ, float rW, @Mutated DoubleTransform dest) {
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = rX;
        dd[4] = rY;
        dd[5] = rZ;
        dd[6] = rW;
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Set the scale of this transform to {@code s} and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param s the scale factors
     * @param dest the destination
     * @return dest
     */
    public FloatTransform setScale(Float3R s, @Mutated FloatTransform dest) {
        float[] sData = ((Float3Impl) s).data;
        float sX = sData[0];
        float sY = sData[1];
        float sZ = sData[2];
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        FloatVector.fromArray(COL_SPECIES, sd, 0).intoArray(dd, 0);
        dd[4] = sd[4];
        dd[5] = sd[5];
        dd[6] = sd[6];
        dd[7] = sX;
        dd[8] = sY;
        dd[9] = sZ;
        return dest;
    }

    /**
     * Set the scale of this transform to {@code s} and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param s the scale factors
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform setScale(Float3R s, @Mutated DoubleTransform dest) {
        float[] sData = ((Float3Impl) s).data;
        float sX = sData[0];
        float sY = sData[1];
        float sZ = sData[2];
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = sd[3];
        dd[4] = sd[4];
        dd[5] = sd[5];
        dd[6] = sd[6];
        dd[7] = sX;
        dd[8] = sY;
        dd[9] = sZ;
        return dest;
    }

    /**
     * Set the scale of this transform to ({@code sX}, {@code sY}, {@code sZ}) and store the result
     * in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param sX the {@code x} component of the vector {@code (sX, sY, sZ)}
     * @param sY the {@code y} component of the vector {@code (sX, sY, sZ)}
     * @param sZ the {@code z} component of the vector {@code (sX, sY, sZ)}
     * @param dest the destination
     * @return dest
     */
    public FloatTransform setScale(float sX, float sY, float sZ, @Mutated FloatTransform dest) {
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        FloatVector.fromArray(COL_SPECIES, sd, 0).intoArray(dd, 0);
        dd[4] = sd[4];
        dd[5] = sd[5];
        dd[6] = sd[6];
        dd[7] = sX;
        dd[8] = sY;
        dd[9] = sZ;
        return dest;
    }

    /**
     * Set the scale of this transform to ({@code sX}, {@code sY}, {@code sZ}) and store the result
     * in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param sX the {@code x} component of the vector {@code (sX, sY, sZ)}
     * @param sY the {@code y} component of the vector {@code (sX, sY, sZ)}
     * @param sZ the {@code z} component of the vector {@code (sX, sY, sZ)}
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform setScale(float sX, float sY, float sZ, @Mutated DoubleTransform dest) {
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = sd[3];
        dd[4] = sd[4];
        dd[5] = sd[5];
        dd[6] = sd[6];
        dd[7] = sX;
        dd[8] = sY;
        dd[9] = sZ;
        return dest;
    }

    /**
     * Set the scale of this transform to {@code uniform} and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param uniform the uniform scale factor
     * @param dest the destination
     * @return dest
     */
    public FloatTransform setScale(float uniform, @Mutated FloatTransform dest) {
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        FloatVector.fromArray(COL_SPECIES, sd, 0).intoArray(dd, 0);
        dd[4] = sd[4];
        dd[5] = sd[5];
        dd[6] = sd[6];
        dd[7] = uniform;
        dd[8] = uniform;
        dd[9] = uniform;
        return dest;
    }

    /**
     * Set the scale of this transform to {@code uniform} and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param uniform the uniform scale factor
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform setScale(float uniform, @Mutated DoubleTransform dest) {
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = sd[3];
        dd[4] = sd[4];
        dd[5] = sd[5];
        dd[6] = sd[6];
        dd[7] = uniform;
        dd[8] = uniform;
        dd[9] = uniform;
        return dest;
    }

    /**
     * Set the translation of this transform to {@code t} and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param t the translation vector
     * @param dest the destination
     * @return dest
     */
    public FloatTransform setTranslation(Float3R t, @Mutated FloatTransform dest) {
        float[] tData = ((Float3Impl) t).data;
        float tY = tData[1];
        float tZ = tData[2];
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        dd[0] = tData[0];
        dd[1] = tY;
        dd[2] = tZ;
        FloatVector.fromArray(COL_SPECIES, sd, 3).intoArray(dd, 3);
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Set the translation of this transform to {@code t} and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param t the translation vector
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform setTranslation(Float3R t, @Mutated DoubleTransform dest) {
        float[] tData = ((Float3Impl) t).data;
        float tY = tData[1];
        float tZ = tData[2];
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        dd[0] = tData[0];
        dd[1] = tY;
        dd[2] = tZ;
        dd[3] = sd[3];
        dd[4] = sd[4];
        dd[5] = sd[5];
        dd[6] = sd[6];
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Set the translation of this transform to ({@code tX}, {@code tY}, {@code tZ}) and store the
     * result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param tX the {@code x} component of the vector {@code (tX, tY, tZ)}
     * @param tY the {@code y} component of the vector {@code (tX, tY, tZ)}
     * @param tZ the {@code z} component of the vector {@code (tX, tY, tZ)}
     * @param dest the destination
     * @return dest
     */
    public FloatTransform setTranslation(float tX, float tY, float tZ, @Mutated FloatTransform dest) {
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        dd[0] = tX;
        dd[1] = tY;
        dd[2] = tZ;
        FloatVector.fromArray(COL_SPECIES, sd, 3).intoArray(dd, 3);
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Set the translation of this transform to ({@code tX}, {@code tY}, {@code tZ}) and store the
     * result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param tX the {@code x} component of the vector {@code (tX, tY, tZ)}
     * @param tY the {@code y} component of the vector {@code (tX, tY, tZ)}
     * @param tZ the {@code z} component of the vector {@code (tX, tY, tZ)}
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform setTranslation(float tX, float tY, float tZ, @Mutated DoubleTransform dest) {
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        dd[0] = tX;
        dd[1] = tY;
        dd[2] = tZ;
        dd[3] = sd[3];
        dd[4] = sd[4];
        dd[5] = sd[5];
        dd[6] = sd[6];
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Set this transform to the rigid motion of the unit dual quaternion {@code dq} (its
     * translation and rotation, scale = 1).
     * <p>
     * Valid input: {@code dq} must be a unit dual quaternion.
     *
     * @param dq the dual quaternion to convert
     * @return this
     */
    @Mutated public FloatTransform makeFromDualQuat(FloatDualQuatR dq) {
        float[] dqData = ((FloatDualQuatImpl) dq).data;
        return makeFromDualQuat(dqData[0], dqData[1], dqData[2], dqData[3], dqData[4], dqData[5], dqData[6], dqData[7]);
    }

    /**
     * Set this transform to the rigid motion of the unit dual quaternion ({@code dqRX},
     * {@code dqRY}, {@code dqRZ}, {@code dqRW}, {@code dqDX}, {@code dqDY}, {@code dqDZ},
     * {@code dqDW}) (its translation and rotation, scale = 1).
     * <p>
     * Valid input: {@code (dqRX, dqRY, dqRZ, dqRW, dqDX, dqDY, dqDZ, dqDW)} must be a unit dual
     * quaternion.
     *
     * @param dqRX the {@code rX} component of the dual quaternion
     *        {@code (dqRX, dqRY, dqRZ, dqRW, dqDX, dqDY, dqDZ, dqDW)}
     * @param dqRY the {@code rY} component of the dual quaternion
     *        {@code (dqRX, dqRY, dqRZ, dqRW, dqDX, dqDY, dqDZ, dqDW)}
     * @param dqRZ the {@code rZ} component of the dual quaternion
     *        {@code (dqRX, dqRY, dqRZ, dqRW, dqDX, dqDY, dqDZ, dqDW)}
     * @param dqRW the {@code rW} component of the dual quaternion
     *        {@code (dqRX, dqRY, dqRZ, dqRW, dqDX, dqDY, dqDZ, dqDW)}
     * @param dqDX the {@code dX} component of the dual quaternion
     *        {@code (dqRX, dqRY, dqRZ, dqRW, dqDX, dqDY, dqDZ, dqDW)}
     * @param dqDY the {@code dY} component of the dual quaternion
     *        {@code (dqRX, dqRY, dqRZ, dqRW, dqDX, dqDY, dqDZ, dqDW)}
     * @param dqDZ the {@code dZ} component of the dual quaternion
     *        {@code (dqRX, dqRY, dqRZ, dqRW, dqDX, dqDY, dqDZ, dqDW)}
     * @param dqDW the {@code dW} component of the dual quaternion
     *        {@code (dqRX, dqRY, dqRZ, dqRW, dqDX, dqDY, dqDZ, dqDW)}
     * @return this
     */
    @Mutated public FloatTransform makeFromDualQuat(float dqRX, float dqRY, float dqRZ, float dqRW, float dqDX, float dqDY, float dqDZ, float dqDW) {
        if (org.joml2.internal.FmaSwitch.ON) {
            float[] dd = this.data;
            dd[0] = 2.0f * (java.lang.Math.fma(dqRY, dqDZ, -(dqRZ * dqDY)) + java.lang.Math.fma(dqRW, dqDX, dqRX * -dqDW));
            dd[1] = 2.0f * (java.lang.Math.fma(dqRZ, dqDX, -(dqRX * dqDZ)) + java.lang.Math.fma(dqRW, dqDY, dqRY * -dqDW));
            dd[2] = 2.0f * (java.lang.Math.fma(dqRX, dqDY, -(dqRY * dqDX)) + java.lang.Math.fma(dqRW, dqDZ, dqRZ * -dqDW));
            dd[3] = dqRX;
            dd[4] = dqRY;
            dd[5] = dqRZ;
            dd[6] = dqRW;
            dd[7] = 1.0f;
            dd[8] = 1.0f;
            dd[9] = 1.0f;
            return this;
        } else {
            float[] dd = this.data;
            dd[0] = 2.0f * (dqRY * dqDZ - dqRZ * dqDY + (dqRW * dqDX - dqRX * dqDW));
            dd[1] = 2.0f * (dqRZ * dqDX - dqRX * dqDZ + (dqRW * dqDY - dqRY * dqDW));
            dd[2] = 2.0f * (dqRX * dqDY - dqRY * dqDX + (dqRW * dqDZ - dqRZ * dqDW));
            dd[3] = dqRX;
            dd[4] = dqRY;
            dd[5] = dqRZ;
            dd[6] = dqRW;
            dd[7] = 1.0f;
            dd[8] = 1.0f;
            dd[9] = 1.0f;
            return this;
        }
    }

    /**
     * Set this transform to the decomposition of the given matrix's linear {@code R * S} block,
     * with zero translation (scale is removed by normalizing the columns, but shear is not removed:
     * a sheared block yields a rotation quaternion that is not unit length; a mirroring block
     * (negative determinant) gives a negative x scale, and the rotation of the block with its first
     * column negated).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param m the matrix to convert
     * @return this
     */
    @Mutated public FloatTransform makeFromMatrix(Float3x3R m) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeFromMatrix_mulAdd(m);
        float[] dd = this.data;
        float[] mData = ((Float3x3Impl) m).data;
        float _ld0 = mData[4];
        float _ld1 = mData[8];
        float _ld2 = mData[5];
        float _ld3 = mData[3];
        float _ld4 = mData[6];
        float _ld5 = mData[7];
        float _ld6 = mData[2];
        float _ld7 = mData[0];
        float _ld8 = mData[1];
        float _t12 = java.lang.Math.fma(_ld2, _ld2, java.lang.Math.fma(_ld3, _ld3, _ld0 * _ld0));
        if (!(_t12 > 1.1754944E-38f && _t12 < Float.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_fma(m);
        float _t13 = java.lang.Math.fma(_ld1, _ld1, java.lang.Math.fma(_ld4, _ld4, _ld5 * _ld5));
        if (!(_t13 > 1.1754944E-38f && _t13 < Float.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_fma(m);
        float _t14 = java.lang.Math.fma(_ld6, _ld6, java.lang.Math.fma(_ld7, _ld7, _ld8 * _ld8));
        if (!(_t14 > 1.1754944E-38f && _t14 < Float.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_fma(m);
        float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t12);
        float _t16 = 1.0f / (float) java.lang.Math.sqrt(_t13);
        float _t18 = (float) java.lang.Math.sqrt(_t14);
        float _t17 = 1.0f / _t18;
        return makeFromMatrix_s4398bb65_3_fma(dd, _ld0, _ld1, _ld2, _ld3, _ld4, _ld5, _ld7, -_ld0, -_ld1, _t12, _t13, _t15, _t16, _t18, _t17, _ld8 * _t17, _ld1 * _t16, _ld5 * _t16, _ld6 * _t17, _ld2 * _t15);
    }

    /** {@code makeFromMatrix} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatTransform makeFromMatrix_mulAdd(Float3x3R m) {
        float[] dd = this.data;
        float[] mData = ((Float3x3Impl) m).data;
        float _ld0 = mData[4];
        float _ld1 = mData[8];
        float _ld2 = mData[5];
        float _ld3 = mData[3];
        float _ld4 = mData[6];
        float _ld5 = mData[7];
        float _ld6 = mData[2];
        float _ld7 = mData[0];
        float _ld8 = mData[1];
        float _t12 = _ld2 * _ld2 + (_ld3 * _ld3 + _ld0 * _ld0);
        if (!(_t12 > 1.1754944E-38f && _t12 < Float.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_mulAdd(m);
        float _t13 = _ld1 * _ld1 + (_ld4 * _ld4 + _ld5 * _ld5);
        if (!(_t13 > 1.1754944E-38f && _t13 < Float.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_mulAdd(m);
        float _t14 = _ld6 * _ld6 + (_ld7 * _ld7 + _ld8 * _ld8);
        if (!(_t14 > 1.1754944E-38f && _t14 < Float.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_mulAdd(m);
        float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t12);
        float _t16 = 1.0f / (float) java.lang.Math.sqrt(_t13);
        float _t18 = (float) java.lang.Math.sqrt(_t14);
        float _t17 = 1.0f / _t18;
        return makeFromMatrix_s4398bb65_3_mulAdd(dd, _ld0, _ld1, _ld2, _ld3, _ld4, _ld5, _ld7, -_ld0, -_ld1, _t12, _t13, _t15, _t16, _t18, _t17, _ld8 * _t17, _ld1 * _t16, _ld5 * _t16, _ld6 * _t17, _ld2 * _t15);
    }

    /**
     * Part 1 of {@code makeFromMatrix}, split to fit the inline budget. Shared by 3 identical
     * private paths of {@code makeFromMatrix}; reached only through it.
     */
    private float makeFromMatrix_s4398bb65_1_fma(float _ld3, float _ld4, float _t15, float _t16, float _t19, float _t20, float _t21, float _t22, float _t24, float _t25, float _t27) {
        return java.lang.Math.fma(java.lang.Math.fma(-_t19, _t20, _t21 * _t22), _ld3 * _t15, java.lang.Math.fma(java.lang.Math.fma(_t19, _t24, -(_t25 * _t22)), _ld4 * _t16, java.lang.Math.fma(_t25, _t20, -(_t21 * _t24)) * _t27));
    }

    /** Part 2 of {@code makeFromMatrix}, split to fit the inline budget; reached only through it. */
    private void makeFromMatrix_s4398bb65_2(float[] dd, float _t12, float _t18, float _t20, float _t25, float _t28, float _t32, float _t33, float _t43, float _t44, float _t50, float _t51, float _t52, float _t53, float _t58, float _t59, float _sp0, float _t61, float _t62, float _t63) {
        float _sp1 = 0.5f / (float) java.lang.Math.sqrt(_t61);
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t62);
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t63);
        dd[0] = 0.0f;
        dd[1] = 0.0f;
        dd[2] = 0.0f;
        dd[3] = _t58 > 0.0f ? _sp0 * _t32 : _t44 > _t33 ? 0.5f * (float) java.lang.Math.sqrt(_t63) : _t25 > _t20 ? _sp1 * _t50 : _sp2 * _t51;
        dd[4] = _t58 > 0.0f ? _sp0 * _t52 : _t44 > _t33 ? _sp3 * _t50 : _t25 > _t20 ? 0.5f * (float) java.lang.Math.sqrt(_t61) : _sp2 * _t28;
        dd[5] = _t58 > 0.0f ? _sp0 * _t53 : _t44 > _t33 ? _sp3 * _t51 : _t25 > _t20 ? _sp1 * _t28 : 0.5f * (float) java.lang.Math.sqrt(_t62);
        dd[6] = _t58 > 0.0f ? 0.5f * (float) java.lang.Math.sqrt(_t59) : _t44 > _t33 ? _sp3 * _t32 : _t25 > _t20 ? _sp1 * _t52 : _sp2 * _t53;
        dd[7] = _t43 < 0.0f ? -_t18 : _t18;
        dd[8] = (float) java.lang.Math.sqrt(_t12);
    }

    /** Piece 2 of {@code makeFromMatrix}, split to fit the inline budget; reached only through it. */
    private FloatTransform makeFromMatrix_s4398bb65_3_fma(float[] dd, float _ld0, float _ld1, float _ld2, float _ld3, float _ld4, float _ld5, float _ld7, float _t0, float _t1, float _t12, float _t13, float _t15, float _t16, float _t18, float _t17, float _t19, float _t20, float _t21, float _t22, float _t24) {
        float _t25 = _ld0 * _t15;
        float _t27 = _ld7 * _t17;
        float _t43 = makeFromMatrix_s4398bb65_1_fma(_ld3, _ld4, _t15, _t16, _t19, _t20, _t21, _t22, _t24, _t25, _t27);
        float _t44, _t45, _t46;
        if (_t43 < 0.0f) {
            _t44 = -_t27;
            _t45 = -_t19;
            _t46 = -_t22;
        } else {
            _t44 = _t27;
            _t45 = _t19;
            _t46 = _t22;
        }
        float _t47 = 1.0f + _t44;
        float _t48 = 1.0f - _t44;
        float _t59 = java.lang.Math.fma(_ld0, _t15, java.lang.Math.fma(_ld1, _t16, _t47));
        makeFromMatrix_s4398bb65_2(dd, _t12, _t18, _t20, _t25, java.lang.Math.fma(_ld5, _t16, _t24), java.lang.Math.fma(_ld2, _t15, -_t21), Math.max(_t25, _t20), _t43, _t44, java.lang.Math.fma(_ld3, _t15, _t45), java.lang.Math.fma(_ld4, _t16, _t46), java.lang.Math.fma(_ld4, _t16, -_t46), java.lang.Math.fma(-_ld3, _t15, _t45), java.lang.Math.fma(_ld0, _t15, java.lang.Math.fma(_ld1, _t16, _t44)), _t59, 0.5f / (float) java.lang.Math.sqrt(_t59), java.lang.Math.fma(_ld0, _t15, java.lang.Math.fma(_t1, _t16, _t48)), java.lang.Math.fma(_ld1, _t16, java.lang.Math.fma(_t0, _t15, _t48)), java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_t1, _t16, _t47)));
        dd[9] = (float) java.lang.Math.sqrt(_t13);
        return this;
    }

    /** Piece 2 of {@code makeFromMatrix}, split to fit the inline budget; reached only through it. */
    private FloatTransform makeFromMatrix_s4398bb65_3_mulAdd(float[] dd, float _ld0, float _ld1, float _ld2, float _ld3, float _ld4, float _ld5, float _ld7, float _t0, float _t1, float _t12, float _t13, float _t15, float _t16, float _t18, float _t17, float _t19, float _t20, float _t21, float _t22, float _t24) {
        float _t25 = _ld0 * _t15;
        float _t27 = _ld7 * _t17;
        float _t43 = (_t21 * _t22 - _t19 * _t20) * (_ld3 * _t15) + ((_t19 * _t24 - _t25 * _t22) * (_ld4 * _t16) + (_t25 * _t20 - _t21 * _t24) * _t27);
        float _t44, _t45, _t46;
        if (_t43 < 0.0f) {
            _t44 = -_t27;
            _t45 = -_t19;
            _t46 = -_t22;
        } else {
            _t44 = _t27;
            _t45 = _t19;
            _t46 = _t22;
        }
        float _t47 = 1.0f + _t44;
        float _t48 = 1.0f - _t44;
        float _t59 = _ld0 * _t15 + (_ld1 * _t16 + _t47);
        makeFromMatrix_s4398bb65_2(dd, _t12, _t18, _t20, _t25, _ld5 * _t16 + _t24, _ld2 * _t15 - _t21, Math.max(_t25, _t20), _t43, _t44, _ld3 * _t15 + _t45, _ld4 * _t16 + _t46, _ld4 * _t16 - _t46, _t45 - _ld3 * _t15, _ld0 * _t15 + (_ld1 * _t16 + _t44), _t59, 0.5f / (float) java.lang.Math.sqrt(_t59), _ld0 * _t15 + (_t1 * _t16 + _t48), _ld1 * _t16 + (_t0 * _t15 + _t48), _t0 * _t15 + (_t1 * _t16 + _t47));
        dd[9] = (float) java.lang.Math.sqrt(_t13);
        return this;
    }

    /**
     * Degenerate-input path of {@code makeFromMatrix}: its methods leave here when a column of the
     * linear block is zero or its squared length leaves the normal floating-point range (or is
     * NaN); reached only through them.
     */
    @Mutated private FloatTransform makeFromMatrix_degenerate_fma(Float3x3R m) {
        float[] dd = this.data;
        float[] mData = ((Float3x3Impl) m).data;
        float _t0 = unitScale(mData[3], mData[4], mData[5]);
        float _t1 = unitScale(mData[6], mData[7], mData[8]);
        float _t2 = unitScale(mData[0], mData[1], mData[2]);
        float _t12 = mData[5] * _t0;
        float _t13 = mData[3] * _t0;
        float _t14 = mData[4] * _t0;
        float _t15 = mData[8] * _t1;
        float _t16 = mData[6] * _t1;
        float _t17 = mData[7] * _t1;
        float _t18 = mData[2] * _t2;
        float _t19 = mData[0] * _t2;
        float _t20 = mData[1] * _t2;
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
        dd[0] = 0.0f;
        dd[1] = 0.0f;
        dd[2] = 0.0f;
        dd[3] = _t197 > 0.0f ? _sp0 * _t173 : _t185 > _t174 ? 0.5f * (float) java.lang.Math.sqrt(_t199) : _t161 > _t165 ? _sp1 * _t190 : _sp2 * _t191;
        dd[4] = _t197 > 0.0f ? _sp0 * _t192 : _t185 > _t174 ? _sp3 * _t190 : _t161 > _t165 ? 0.5f * (float) java.lang.Math.sqrt(_t200) : _sp2 * _t175;
        dd[5] = _t197 > 0.0f ? _sp0 * _t193 : _t185 > _t174 ? _sp3 * _t191 : _t161 > _t165 ? _sp1 * _t175 : 0.5f * (float) java.lang.Math.sqrt(_t201);
        dd[6] = _t197 > 0.0f ? 0.5f * (float) java.lang.Math.sqrt(_t198) : _t185 > _t174 ? _sp3 * _t173 : _t161 > _t165 ? _sp1 * _t192 : _sp2 * _t193;
        dd[7] = _t184 < 0.0f ? -_t50 : _t50;
        dd[8] = _t27 <= 0.0f ? 0.0f : (float) java.lang.Math.sqrt(_t27) / _t0;
        dd[9] = _t28 <= 0.0f ? 0.0f : (float) java.lang.Math.sqrt(_t28) / _t1;
        return this;
    }

    /**
     * Degenerate-input path of {@code makeFromMatrix}: its methods leave here when a column of the
     * linear block is zero or its squared length leaves the normal floating-point range (or is
     * NaN); reached only through them.
     */
    @Mutated private FloatTransform makeFromMatrix_degenerate_mulAdd(Float3x3R m) {
        float[] dd = this.data;
        float[] mData = ((Float3x3Impl) m).data;
        float _t0 = unitScale(mData[3], mData[4], mData[5]);
        float _t1 = unitScale(mData[6], mData[7], mData[8]);
        float _t2 = unitScale(mData[0], mData[1], mData[2]);
        float _t12 = mData[5] * _t0;
        float _t13 = mData[3] * _t0;
        float _t14 = mData[4] * _t0;
        float _t15 = mData[8] * _t1;
        float _t16 = mData[6] * _t1;
        float _t17 = mData[7] * _t1;
        float _t18 = mData[2] * _t2;
        float _t19 = mData[0] * _t2;
        float _t20 = mData[1] * _t2;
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
        dd[0] = 0.0f;
        dd[1] = 0.0f;
        dd[2] = 0.0f;
        dd[3] = _t197 > 0.0f ? _sp0 * _t173 : _t185 > _t174 ? 0.5f * (float) java.lang.Math.sqrt(_t199) : _t161 > _t165 ? _sp1 * _t190 : _sp2 * _t191;
        dd[4] = _t197 > 0.0f ? _sp0 * _t192 : _t185 > _t174 ? _sp3 * _t190 : _t161 > _t165 ? 0.5f * (float) java.lang.Math.sqrt(_t200) : _sp2 * _t175;
        dd[5] = _t197 > 0.0f ? _sp0 * _t193 : _t185 > _t174 ? _sp3 * _t191 : _t161 > _t165 ? _sp1 * _t175 : 0.5f * (float) java.lang.Math.sqrt(_t201);
        dd[6] = _t197 > 0.0f ? 0.5f * (float) java.lang.Math.sqrt(_t198) : _t185 > _t174 ? _sp3 * _t173 : _t161 > _t165 ? _sp1 * _t192 : _sp2 * _t193;
        dd[7] = _t184 < 0.0f ? -_t50 : _t50;
        dd[8] = _t27 <= 0.0f ? 0.0f : (float) java.lang.Math.sqrt(_t27) / _t0;
        dd[9] = _t28 <= 0.0f ? 0.0f : (float) java.lang.Math.sqrt(_t28) / _t1;
        return this;
    }

    /**
     * Set this transform to the TRS decomposition of the given affine matrix: translation from the
     * last column, scale from the column lengths of the upper-left 3x3 block, rotation from the
     * column-normalized block (scale is removed by normalizing the columns, but shear is not
     * removed: a sheared block yields a rotation quaternion that is not unit length; a mirroring
     * block (negative determinant) gives a negative x scale, and the rotation of the block with its
     * first column negated).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param m the matrix to convert
     * @return this
     */
    @Mutated public FloatTransform makeFromMatrix(Float3x4R m) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeFromMatrix_mulAdd(m);
        float[] dd = this.data;
        float[] mData = ((Float3x4Impl) m).data;
        float _ld0 = mData[5];
        float _ld1 = mData[10];
        float _ld2 = mData[9];
        float _ld3 = mData[1];
        float _ld4 = mData[2];
        float _ld5 = mData[6];
        float _ld6 = mData[8];
        float _ld7 = mData[0];
        float _ld8 = mData[4];
        float _ld10 = mData[7];
        float _ld11 = mData[11];
        float _t12 = java.lang.Math.fma(_ld2, _ld2, java.lang.Math.fma(_ld3, _ld3, _ld0 * _ld0));
        if (!(_t12 > 1.1754944E-38f && _t12 < Float.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_fma(m);
        float _t13 = java.lang.Math.fma(_ld1, _ld1, java.lang.Math.fma(_ld4, _ld4, _ld5 * _ld5));
        if (!(_t13 > 1.1754944E-38f && _t13 < Float.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_fma(m);
        float _t14 = java.lang.Math.fma(_ld6, _ld6, java.lang.Math.fma(_ld7, _ld7, _ld8 * _ld8));
        if (!(_t14 > 1.1754944E-38f && _t14 < Float.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_fma(m);
        float _t16 = 1.0f / (float) java.lang.Math.sqrt(_t13);
        float _t18 = (float) java.lang.Math.sqrt(_t14);
        float _t17 = 1.0f / _t18;
        return makeFromMatrix_s7b6de20e_3_fma(dd, mData, _ld0, _ld1, _ld2, _ld3, _ld4, _ld5, _ld6, _ld7, _ld10, _ld11, -_ld0, -_ld1, _t12, _t13, 1.0f / (float) java.lang.Math.sqrt(_t12), _t16, _t18, _t17, _ld8 * _t17, _ld1 * _t16);
    }

    /** {@code makeFromMatrix} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatTransform makeFromMatrix_mulAdd(Float3x4R m) {
        float[] dd = this.data;
        float[] mData = ((Float3x4Impl) m).data;
        float _ld0 = mData[5];
        float _ld1 = mData[10];
        float _ld2 = mData[9];
        float _ld3 = mData[1];
        float _ld4 = mData[2];
        float _ld5 = mData[6];
        float _ld6 = mData[8];
        float _ld7 = mData[0];
        float _ld8 = mData[4];
        float _ld10 = mData[7];
        float _ld11 = mData[11];
        float _t12 = _ld2 * _ld2 + (_ld3 * _ld3 + _ld0 * _ld0);
        if (!(_t12 > 1.1754944E-38f && _t12 < Float.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_mulAdd(m);
        float _t13 = _ld1 * _ld1 + (_ld4 * _ld4 + _ld5 * _ld5);
        if (!(_t13 > 1.1754944E-38f && _t13 < Float.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_mulAdd(m);
        float _t14 = _ld6 * _ld6 + (_ld7 * _ld7 + _ld8 * _ld8);
        if (!(_t14 > 1.1754944E-38f && _t14 < Float.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_mulAdd(m);
        float _t16 = 1.0f / (float) java.lang.Math.sqrt(_t13);
        float _t18 = (float) java.lang.Math.sqrt(_t14);
        float _t17 = 1.0f / _t18;
        return makeFromMatrix_s7b6de20e_3_mulAdd(dd, mData, _ld0, _ld1, _ld2, _ld3, _ld4, _ld5, _ld6, _ld7, _ld10, _ld11, -_ld0, -_ld1, _t12, _t13, 1.0f / (float) java.lang.Math.sqrt(_t12), _t16, _t18, _t17, _ld8 * _t17, _ld1 * _t16);
    }

    /** Part 2 of {@code makeFromMatrix}, split to fit the inline budget; reached only through it. */
    private void makeFromMatrix_s7b6de20e_2(float[] dd, float[] mData, float _ld10, float _ld11, float _t18, float _t20, float _t25, float _t28, float _t32, float _t33, float _t43, float _t44, float _t50, float _t51, float _t52, float _t53, float _t58, float _t59, float _sp0, float _t61, float _t62, float _t63) {
        float _sp1 = 0.5f / (float) java.lang.Math.sqrt(_t61);
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t62);
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t63);
        dd[0] = mData[3];
        dd[1] = _ld10;
        dd[2] = _ld11;
        dd[3] = _t58 > 0.0f ? _sp0 * _t32 : _t44 > _t33 ? 0.5f * (float) java.lang.Math.sqrt(_t63) : _t25 > _t20 ? _sp1 * _t50 : _sp2 * _t51;
        dd[4] = _t58 > 0.0f ? _sp0 * _t52 : _t44 > _t33 ? _sp3 * _t50 : _t25 > _t20 ? 0.5f * (float) java.lang.Math.sqrt(_t61) : _sp2 * _t28;
        dd[5] = _t58 > 0.0f ? _sp0 * _t53 : _t44 > _t33 ? _sp3 * _t51 : _t25 > _t20 ? _sp1 * _t28 : 0.5f * (float) java.lang.Math.sqrt(_t62);
        dd[6] = _t58 > 0.0f ? 0.5f * (float) java.lang.Math.sqrt(_t59) : _t44 > _t33 ? _sp3 * _t32 : _t25 > _t20 ? _sp1 * _t52 : _sp2 * _t53;
        dd[7] = _t43 < 0.0f ? -_t18 : _t18;
    }

    /** Piece 2 of {@code makeFromMatrix}, split to fit the inline budget; reached only through it. */
    private FloatTransform makeFromMatrix_s7b6de20e_3_fma(float[] dd, float[] mData, float _ld0, float _ld1, float _ld2, float _ld3, float _ld4, float _ld5, float _ld6, float _ld7, float _ld10, float _ld11, float _t0, float _t1, float _t12, float _t13, float _t15, float _t16, float _t18, float _t17, float _t19, float _t20) {
        float _t21 = _ld5 * _t16;
        float _t22 = _ld6 * _t17;
        float _t24 = _ld2 * _t15;
        float _t25 = _ld0 * _t15;
        float _t27 = _ld7 * _t17;
        float _t43 = makeFromMatrix_s4398bb65_1_fma(_ld3, _ld4, _t15, _t16, _t19, _t20, _t21, _t22, _t24, _t25, _t27);
        float _t44, _t45, _t46;
        if (_t43 < 0.0f) {
            _t44 = -_t27;
            _t45 = -_t19;
            _t46 = -_t22;
        } else {
            _t44 = _t27;
            _t45 = _t19;
            _t46 = _t22;
        }
        float _t47 = 1.0f + _t44;
        float _t48 = 1.0f - _t44;
        float _t59 = java.lang.Math.fma(_ld0, _t15, java.lang.Math.fma(_ld1, _t16, _t47));
        makeFromMatrix_s7b6de20e_2(dd, mData, _ld10, _ld11, _t18, _t20, _t25, java.lang.Math.fma(_ld5, _t16, _t24), java.lang.Math.fma(_ld2, _t15, -_t21), Math.max(_t25, _t20), _t43, _t44, java.lang.Math.fma(_ld3, _t15, _t45), java.lang.Math.fma(_ld4, _t16, _t46), java.lang.Math.fma(_ld4, _t16, -_t46), java.lang.Math.fma(-_ld3, _t15, _t45), java.lang.Math.fma(_ld0, _t15, java.lang.Math.fma(_ld1, _t16, _t44)), _t59, 0.5f / (float) java.lang.Math.sqrt(_t59), java.lang.Math.fma(_ld0, _t15, java.lang.Math.fma(_t1, _t16, _t48)), java.lang.Math.fma(_ld1, _t16, java.lang.Math.fma(_t0, _t15, _t48)), java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_t1, _t16, _t47)));
        dd[8] = (float) java.lang.Math.sqrt(_t12);
        dd[9] = (float) java.lang.Math.sqrt(_t13);
        return this;
    }

    /** Piece 2 of {@code makeFromMatrix}, split to fit the inline budget; reached only through it. */
    private FloatTransform makeFromMatrix_s7b6de20e_3_mulAdd(float[] dd, float[] mData, float _ld0, float _ld1, float _ld2, float _ld3, float _ld4, float _ld5, float _ld6, float _ld7, float _ld10, float _ld11, float _t0, float _t1, float _t12, float _t13, float _t15, float _t16, float _t18, float _t17, float _t19, float _t20) {
        float _t21 = _ld5 * _t16;
        float _t22 = _ld6 * _t17;
        float _t24 = _ld2 * _t15;
        float _t25 = _ld0 * _t15;
        float _t27 = _ld7 * _t17;
        float _t43 = (_t21 * _t22 - _t19 * _t20) * (_ld3 * _t15) + ((_t19 * _t24 - _t25 * _t22) * (_ld4 * _t16) + (_t25 * _t20 - _t21 * _t24) * _t27);
        float _t44, _t45, _t46;
        if (_t43 < 0.0f) {
            _t44 = -_t27;
            _t45 = -_t19;
            _t46 = -_t22;
        } else {
            _t44 = _t27;
            _t45 = _t19;
            _t46 = _t22;
        }
        float _t47 = 1.0f + _t44;
        float _t48 = 1.0f - _t44;
        float _t59 = _ld0 * _t15 + (_ld1 * _t16 + _t47);
        makeFromMatrix_s7b6de20e_2(dd, mData, _ld10, _ld11, _t18, _t20, _t25, _ld5 * _t16 + _t24, _ld2 * _t15 - _t21, Math.max(_t25, _t20), _t43, _t44, _ld3 * _t15 + _t45, _ld4 * _t16 + _t46, _ld4 * _t16 - _t46, _t45 - _ld3 * _t15, _ld0 * _t15 + (_ld1 * _t16 + _t44), _t59, 0.5f / (float) java.lang.Math.sqrt(_t59), _ld0 * _t15 + (_t1 * _t16 + _t48), _ld1 * _t16 + (_t0 * _t15 + _t48), _t0 * _t15 + (_t1 * _t16 + _t47));
        dd[8] = (float) java.lang.Math.sqrt(_t12);
        dd[9] = (float) java.lang.Math.sqrt(_t13);
        return this;
    }

    /**
     * Degenerate-input path of {@code makeFromMatrix}: its methods leave here when a column of the
     * linear block is zero or its squared length leaves the normal floating-point range (or is
     * NaN); reached only through them.
     */
    @Mutated private FloatTransform makeFromMatrix_degenerate_fma(Float3x4R m) {
        float[] dd = this.data;
        float[] mData = ((Float3x4Impl) m).data;
        float _t0 = unitScale(mData[1], mData[5], mData[9]);
        float _t1 = unitScale(mData[2], mData[6], mData[10]);
        float _t2 = unitScale(mData[0], mData[4], mData[8]);
        float _t12 = mData[9] * _t0;
        float _t13 = mData[1] * _t0;
        float _t14 = mData[5] * _t0;
        float _t15 = mData[10] * _t1;
        float _t16 = mData[2] * _t1;
        float _t17 = mData[6] * _t1;
        float _t18 = mData[8] * _t2;
        float _t19 = mData[0] * _t2;
        float _t20 = mData[4] * _t2;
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
        dd[0] = mData[3];
        dd[1] = mData[7];
        dd[2] = mData[11];
        dd[3] = _t197 > 0.0f ? _sp0 * _t173 : _t185 > _t174 ? 0.5f * (float) java.lang.Math.sqrt(_t199) : _t161 > _t165 ? _sp1 * _t190 : _sp2 * _t191;
        dd[4] = _t197 > 0.0f ? _sp0 * _t192 : _t185 > _t174 ? _sp3 * _t190 : _t161 > _t165 ? 0.5f * (float) java.lang.Math.sqrt(_t200) : _sp2 * _t175;
        dd[5] = _t197 > 0.0f ? _sp0 * _t193 : _t185 > _t174 ? _sp3 * _t191 : _t161 > _t165 ? _sp1 * _t175 : 0.5f * (float) java.lang.Math.sqrt(_t201);
        dd[6] = _t197 > 0.0f ? 0.5f * (float) java.lang.Math.sqrt(_t198) : _t185 > _t174 ? _sp3 * _t173 : _t161 > _t165 ? _sp1 * _t192 : _sp2 * _t193;
        dd[7] = _t184 < 0.0f ? -_t50 : _t50;
        dd[8] = _t27 <= 0.0f ? 0.0f : (float) java.lang.Math.sqrt(_t27) / _t0;
        dd[9] = _t28 <= 0.0f ? 0.0f : (float) java.lang.Math.sqrt(_t28) / _t1;
        return this;
    }

    /**
     * Degenerate-input path of {@code makeFromMatrix}: its methods leave here when a column of the
     * linear block is zero or its squared length leaves the normal floating-point range (or is
     * NaN); reached only through them.
     */
    @Mutated private FloatTransform makeFromMatrix_degenerate_mulAdd(Float3x4R m) {
        float[] dd = this.data;
        float[] mData = ((Float3x4Impl) m).data;
        float _t0 = unitScale(mData[1], mData[5], mData[9]);
        float _t1 = unitScale(mData[2], mData[6], mData[10]);
        float _t2 = unitScale(mData[0], mData[4], mData[8]);
        float _t12 = mData[9] * _t0;
        float _t13 = mData[1] * _t0;
        float _t14 = mData[5] * _t0;
        float _t15 = mData[10] * _t1;
        float _t16 = mData[2] * _t1;
        float _t17 = mData[6] * _t1;
        float _t18 = mData[8] * _t2;
        float _t19 = mData[0] * _t2;
        float _t20 = mData[4] * _t2;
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
        dd[0] = mData[3];
        dd[1] = mData[7];
        dd[2] = mData[11];
        dd[3] = _t197 > 0.0f ? _sp0 * _t173 : _t185 > _t174 ? 0.5f * (float) java.lang.Math.sqrt(_t199) : _t161 > _t165 ? _sp1 * _t190 : _sp2 * _t191;
        dd[4] = _t197 > 0.0f ? _sp0 * _t192 : _t185 > _t174 ? _sp3 * _t190 : _t161 > _t165 ? 0.5f * (float) java.lang.Math.sqrt(_t200) : _sp2 * _t175;
        dd[5] = _t197 > 0.0f ? _sp0 * _t193 : _t185 > _t174 ? _sp3 * _t191 : _t161 > _t165 ? _sp1 * _t175 : 0.5f * (float) java.lang.Math.sqrt(_t201);
        dd[6] = _t197 > 0.0f ? 0.5f * (float) java.lang.Math.sqrt(_t198) : _t185 > _t174 ? _sp3 * _t173 : _t161 > _t165 ? _sp1 * _t192 : _sp2 * _t193;
        dd[7] = _t184 < 0.0f ? -_t50 : _t50;
        dd[8] = _t27 <= 0.0f ? 0.0f : (float) java.lang.Math.sqrt(_t27) / _t0;
        dd[9] = _t28 <= 0.0f ? 0.0f : (float) java.lang.Math.sqrt(_t28) / _t1;
        return this;
    }

    /**
     * Set this transform to the TRS decomposition of the given affine matrix: translation from the
     * last column, scale from the column lengths of the upper-left 3x3 block, rotation from the
     * column-normalized block (scale is removed by normalizing the columns, but shear is not
     * removed: a sheared block yields a rotation quaternion that is not unit length; a mirroring
     * block (negative determinant) gives a negative x scale, and the rotation of the block with its
     * first column negated).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param m the matrix to convert
     * @return this
     */
    @Mutated public FloatTransform makeFromMatrix(Float4x4R m) {
        if (org.joml2.internal.FmaSwitch.ON) return makeFromMatrix_fma(m);
        return makeFromMatrix_mulAdd(m);
    }

    /** {@code makeFromMatrix} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatTransform makeFromMatrix_fma(Float4x4R m) {
        float[] dd = this.data;
        float[] mData = ((Float4x4Impl) m).data;
        float _ld0 = mData[5];
        float _ld1 = mData[10];
        float _ld2 = mData[6];
        float _ld3 = mData[4];
        float _ld4 = mData[8];
        float _ld5 = mData[9];
        float _ld6 = mData[2];
        float _ld7 = mData[0];
        float _ld8 = mData[1];
        float _ld10 = mData[13];
        float _ld11 = mData[14];
        float _t12 = java.lang.Math.fma(_ld2, _ld2, java.lang.Math.fma(_ld3, _ld3, _ld0 * _ld0));
        if (!(_t12 > 1.1754944E-38f && _t12 < Float.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_fma(m);
        float _t13 = java.lang.Math.fma(_ld1, _ld1, java.lang.Math.fma(_ld4, _ld4, _ld5 * _ld5));
        if (!(_t13 > 1.1754944E-38f && _t13 < Float.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_fma(m);
        float _t14 = java.lang.Math.fma(_ld6, _ld6, java.lang.Math.fma(_ld7, _ld7, _ld8 * _ld8));
        if (!(_t14 > 1.1754944E-38f && _t14 < Float.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_fma(m);
        float _t16 = 1.0f / (float) java.lang.Math.sqrt(_t13);
        float _t18 = (float) java.lang.Math.sqrt(_t14);
        float _t17 = 1.0f / _t18;
        return makeFromMatrix_s40927f3d_3_fma(dd, mData, _ld0, _ld1, _ld2, _ld3, _ld4, _ld5, _ld7, _ld10, _ld11, -_ld0, -_ld1, _t12, _t13, 1.0f / (float) java.lang.Math.sqrt(_t12), _t16, _t18, _t17, _ld8 * _t17, _ld1 * _t16, _ld5 * _t16, _ld6 * _t17);
    }

    /** {@code makeFromMatrix} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatTransform makeFromMatrix_mulAdd(Float4x4R m) {
        float[] dd = this.data;
        float[] mData = ((Float4x4Impl) m).data;
        float _ld0 = mData[5];
        float _ld1 = mData[10];
        float _ld2 = mData[6];
        float _ld3 = mData[4];
        float _ld4 = mData[8];
        float _ld5 = mData[9];
        float _ld6 = mData[2];
        float _ld7 = mData[0];
        float _ld8 = mData[1];
        float _ld10 = mData[13];
        float _ld11 = mData[14];
        float _t12 = _ld2 * _ld2 + (_ld3 * _ld3 + _ld0 * _ld0);
        if (!(_t12 > 1.1754944E-38f && _t12 < Float.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_mulAdd(m);
        float _t13 = _ld1 * _ld1 + (_ld4 * _ld4 + _ld5 * _ld5);
        if (!(_t13 > 1.1754944E-38f && _t13 < Float.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_mulAdd(m);
        float _t14 = _ld6 * _ld6 + (_ld7 * _ld7 + _ld8 * _ld8);
        if (!(_t14 > 1.1754944E-38f && _t14 < Float.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_mulAdd(m);
        float _t16 = 1.0f / (float) java.lang.Math.sqrt(_t13);
        float _t18 = (float) java.lang.Math.sqrt(_t14);
        float _t17 = 1.0f / _t18;
        return makeFromMatrix_s40927f3d_3_mulAdd(dd, mData, _ld0, _ld1, _ld2, _ld3, _ld4, _ld5, _ld7, _ld10, _ld11, -_ld0, -_ld1, _t12, _t13, 1.0f / (float) java.lang.Math.sqrt(_t12), _t16, _t18, _t17, _ld8 * _t17, _ld1 * _t16, _ld5 * _t16, _ld6 * _t17);
    }

    /** Part 2 of {@code makeFromMatrix}, split to fit the inline budget; reached only through it. */
    private void makeFromMatrix_s40927f3d_2(float[] dd, float[] mData, float _ld10, float _ld11, float _t12, float _t18, float _t20, float _t25, float _t28, float _t32, float _t33, float _t43, float _t44, float _t50, float _t51, float _t52, float _t53, float _t58, float _t59, float _sp0, float _t61, float _t62, float _t63, float _sp1) {
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t62);
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t63);
        dd[0] = mData[12];
        dd[1] = _ld10;
        dd[2] = _ld11;
        dd[3] = _t58 > 0.0f ? _sp0 * _t32 : _t44 > _t33 ? 0.5f * (float) java.lang.Math.sqrt(_t63) : _t25 > _t20 ? _sp1 * _t50 : _sp2 * _t51;
        dd[4] = _t58 > 0.0f ? _sp0 * _t52 : _t44 > _t33 ? _sp3 * _t50 : _t25 > _t20 ? 0.5f * (float) java.lang.Math.sqrt(_t61) : _sp2 * _t28;
        dd[5] = _t58 > 0.0f ? _sp0 * _t53 : _t44 > _t33 ? _sp3 * _t51 : _t25 > _t20 ? _sp1 * _t28 : 0.5f * (float) java.lang.Math.sqrt(_t62);
        dd[6] = _t58 > 0.0f ? 0.5f * (float) java.lang.Math.sqrt(_t59) : _t44 > _t33 ? _sp3 * _t32 : _t25 > _t20 ? _sp1 * _t52 : _sp2 * _t53;
        dd[7] = _t43 < 0.0f ? -_t18 : _t18;
        dd[8] = (float) java.lang.Math.sqrt(_t12);
    }

    /** Piece 2 of {@code makeFromMatrix}, split to fit the inline budget; reached only through it. */
    private FloatTransform makeFromMatrix_s40927f3d_3_fma(float[] dd, float[] mData, float _ld0, float _ld1, float _ld2, float _ld3, float _ld4, float _ld5, float _ld7, float _ld10, float _ld11, float _t0, float _t1, float _t12, float _t13, float _t15, float _t16, float _t18, float _t17, float _t19, float _t20, float _t21, float _t22) {
        float _t24 = _ld2 * _t15;
        float _t25 = _ld0 * _t15;
        float _t27 = _ld7 * _t17;
        float _t43 = makeFromMatrix_s4398bb65_1_fma(_ld3, _ld4, _t15, _t16, _t19, _t20, _t21, _t22, _t24, _t25, _t27);
        float _t44, _t45, _t46;
        if (_t43 < 0.0f) {
            _t44 = -_t27;
            _t45 = -_t19;
            _t46 = -_t22;
        } else {
            _t44 = _t27;
            _t45 = _t19;
            _t46 = _t22;
        }
        float _t47 = 1.0f + _t44;
        float _t48 = 1.0f - _t44;
        float _t59 = java.lang.Math.fma(_ld0, _t15, java.lang.Math.fma(_ld1, _t16, _t47));
        float _t61 = java.lang.Math.fma(_ld0, _t15, java.lang.Math.fma(_t1, _t16, _t48));
        makeFromMatrix_s40927f3d_2(dd, mData, _ld10, _ld11, _t12, _t18, _t20, _t25, java.lang.Math.fma(_ld5, _t16, _t24), java.lang.Math.fma(_ld2, _t15, -_t21), Math.max(_t25, _t20), _t43, _t44, java.lang.Math.fma(_ld3, _t15, _t45), java.lang.Math.fma(_ld4, _t16, _t46), java.lang.Math.fma(_ld4, _t16, -_t46), java.lang.Math.fma(-_ld3, _t15, _t45), java.lang.Math.fma(_ld0, _t15, java.lang.Math.fma(_ld1, _t16, _t44)), _t59, 0.5f / (float) java.lang.Math.sqrt(_t59), _t61, java.lang.Math.fma(_ld1, _t16, java.lang.Math.fma(_t0, _t15, _t48)), java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_t1, _t16, _t47)), 0.5f / (float) java.lang.Math.sqrt(_t61));
        dd[9] = (float) java.lang.Math.sqrt(_t13);
        return this;
    }

    /** Piece 2 of {@code makeFromMatrix}, split to fit the inline budget; reached only through it. */
    private FloatTransform makeFromMatrix_s40927f3d_3_mulAdd(float[] dd, float[] mData, float _ld0, float _ld1, float _ld2, float _ld3, float _ld4, float _ld5, float _ld7, float _ld10, float _ld11, float _t0, float _t1, float _t12, float _t13, float _t15, float _t16, float _t18, float _t17, float _t19, float _t20, float _t21, float _t22) {
        float _t24 = _ld2 * _t15;
        float _t25 = _ld0 * _t15;
        float _t27 = _ld7 * _t17;
        float _t43 = (_t21 * _t22 - _t19 * _t20) * (_ld3 * _t15) + ((_t19 * _t24 - _t25 * _t22) * (_ld4 * _t16) + (_t25 * _t20 - _t21 * _t24) * _t27);
        float _t44, _t45, _t46;
        if (_t43 < 0.0f) {
            _t44 = -_t27;
            _t45 = -_t19;
            _t46 = -_t22;
        } else {
            _t44 = _t27;
            _t45 = _t19;
            _t46 = _t22;
        }
        float _t47 = 1.0f + _t44;
        float _t48 = 1.0f - _t44;
        float _t59 = _ld0 * _t15 + (_ld1 * _t16 + _t47);
        float _t61 = _ld0 * _t15 + (_t1 * _t16 + _t48);
        makeFromMatrix_s40927f3d_2(dd, mData, _ld10, _ld11, _t12, _t18, _t20, _t25, _ld5 * _t16 + _t24, _ld2 * _t15 - _t21, Math.max(_t25, _t20), _t43, _t44, _ld3 * _t15 + _t45, _ld4 * _t16 + _t46, _ld4 * _t16 - _t46, _t45 - _ld3 * _t15, _ld0 * _t15 + (_ld1 * _t16 + _t44), _t59, 0.5f / (float) java.lang.Math.sqrt(_t59), _t61, _ld1 * _t16 + (_t0 * _t15 + _t48), _t0 * _t15 + (_t1 * _t16 + _t47), 0.5f / (float) java.lang.Math.sqrt(_t61));
        dd[9] = (float) java.lang.Math.sqrt(_t13);
        return this;
    }

    /**
     * Degenerate-input path of {@code makeFromMatrix}: its methods leave here when a column of the
     * linear block is zero or its squared length leaves the normal floating-point range (or is
     * NaN); reached only through them.
     */
    @Mutated private FloatTransform makeFromMatrix_degenerate_fma(Float4x4R m) {
        float[] dd = this.data;
        float[] mData = ((Float4x4Impl) m).data;
        float _t0 = unitScale(mData[4], mData[5], mData[6]);
        float _t1 = unitScale(mData[8], mData[9], mData[10]);
        float _t2 = unitScale(mData[0], mData[1], mData[2]);
        float _t12 = mData[6] * _t0;
        float _t13 = mData[4] * _t0;
        float _t14 = mData[5] * _t0;
        float _t15 = mData[10] * _t1;
        float _t16 = mData[8] * _t1;
        float _t17 = mData[9] * _t1;
        float _t18 = mData[2] * _t2;
        float _t19 = mData[0] * _t2;
        float _t20 = mData[1] * _t2;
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
        dd[0] = mData[12];
        dd[1] = mData[13];
        dd[2] = mData[14];
        dd[3] = _t197 > 0.0f ? _sp0 * _t173 : _t185 > _t174 ? 0.5f * (float) java.lang.Math.sqrt(_t199) : _t161 > _t165 ? _sp1 * _t190 : _sp2 * _t191;
        dd[4] = _t197 > 0.0f ? _sp0 * _t192 : _t185 > _t174 ? _sp3 * _t190 : _t161 > _t165 ? 0.5f * (float) java.lang.Math.sqrt(_t200) : _sp2 * _t175;
        dd[5] = _t197 > 0.0f ? _sp0 * _t193 : _t185 > _t174 ? _sp3 * _t191 : _t161 > _t165 ? _sp1 * _t175 : 0.5f * (float) java.lang.Math.sqrt(_t201);
        dd[6] = _t197 > 0.0f ? 0.5f * (float) java.lang.Math.sqrt(_t198) : _t185 > _t174 ? _sp3 * _t173 : _t161 > _t165 ? _sp1 * _t192 : _sp2 * _t193;
        dd[7] = _t184 < 0.0f ? -_t50 : _t50;
        dd[8] = _t27 <= 0.0f ? 0.0f : (float) java.lang.Math.sqrt(_t27) / _t0;
        dd[9] = _t28 <= 0.0f ? 0.0f : (float) java.lang.Math.sqrt(_t28) / _t1;
        return this;
    }

    /**
     * Degenerate-input path of {@code makeFromMatrix}: its methods leave here when a column of the
     * linear block is zero or its squared length leaves the normal floating-point range (or is
     * NaN); reached only through them.
     */
    @Mutated private FloatTransform makeFromMatrix_degenerate_mulAdd(Float4x4R m) {
        float[] dd = this.data;
        float[] mData = ((Float4x4Impl) m).data;
        float _t0 = unitScale(mData[4], mData[5], mData[6]);
        float _t1 = unitScale(mData[8], mData[9], mData[10]);
        float _t2 = unitScale(mData[0], mData[1], mData[2]);
        float _t12 = mData[6] * _t0;
        float _t13 = mData[4] * _t0;
        float _t14 = mData[5] * _t0;
        float _t15 = mData[10] * _t1;
        float _t16 = mData[8] * _t1;
        float _t17 = mData[9] * _t1;
        float _t18 = mData[2] * _t2;
        float _t19 = mData[0] * _t2;
        float _t20 = mData[1] * _t2;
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
        dd[0] = mData[12];
        dd[1] = mData[13];
        dd[2] = mData[14];
        dd[3] = _t197 > 0.0f ? _sp0 * _t173 : _t185 > _t174 ? 0.5f * (float) java.lang.Math.sqrt(_t199) : _t161 > _t165 ? _sp1 * _t190 : _sp2 * _t191;
        dd[4] = _t197 > 0.0f ? _sp0 * _t192 : _t185 > _t174 ? _sp3 * _t190 : _t161 > _t165 ? 0.5f * (float) java.lang.Math.sqrt(_t200) : _sp2 * _t175;
        dd[5] = _t197 > 0.0f ? _sp0 * _t193 : _t185 > _t174 ? _sp3 * _t191 : _t161 > _t165 ? _sp1 * _t175 : 0.5f * (float) java.lang.Math.sqrt(_t201);
        dd[6] = _t197 > 0.0f ? 0.5f * (float) java.lang.Math.sqrt(_t198) : _t185 > _t174 ? _sp3 * _t173 : _t161 > _t165 ? _sp1 * _t192 : _sp2 * _t193;
        dd[7] = _t184 < 0.0f ? -_t50 : _t50;
        dd[8] = _t27 <= 0.0f ? 0.0f : (float) java.lang.Math.sqrt(_t27) / _t0;
        dd[9] = _t28 <= 0.0f ? 0.0f : (float) java.lang.Math.sqrt(_t28) / _t1;
        return this;
    }

    /**
     * Set this transform to the given rigid transform's motion (translation and rotation), with
     * scale = 1.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param r the rigid transform to convert
     * @return this
     */
    @Mutated public FloatTransform makeFromRigid(FloatRigidR r) {
        float[] rData = ((FloatRigidImpl) r).data;
        float rTY = rData[1];
        float rTZ = rData[2];
        float rRX = rData[3];
        float rRY = rData[4];
        float rRZ = rData[5];
        float rRW = rData[6];
        float[] dd = this.data;
        dd[0] = rData[0];
        dd[1] = rTY;
        dd[2] = rTZ;
        dd[3] = rRX;
        dd[4] = rRY;
        dd[5] = rRZ;
        dd[6] = rRW;
        dd[7] = 1.0f;
        dd[8] = 1.0f;
        dd[9] = 1.0f;
        return this;
    }

    /**
     * Set this transform to the given rigid transform's motion (translation and rotation), with
     * scale = 1.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param rTX the {@code tX} component of the rigid transform
     *        {@code (rTX, rTY, rTZ, rRX, rRY, rRZ, rRW)}
     * @param rTY the {@code tY} component of the rigid transform
     *        {@code (rTX, rTY, rTZ, rRX, rRY, rRZ, rRW)}
     * @param rTZ the {@code tZ} component of the rigid transform
     *        {@code (rTX, rTY, rTZ, rRX, rRY, rRZ, rRW)}
     * @param rRX the {@code rX} component of the rigid transform
     *        {@code (rTX, rTY, rTZ, rRX, rRY, rRZ, rRW)}
     * @param rRY the {@code rY} component of the rigid transform
     *        {@code (rTX, rTY, rTZ, rRX, rRY, rRZ, rRW)}
     * @param rRZ the {@code rZ} component of the rigid transform
     *        {@code (rTX, rTY, rTZ, rRX, rRY, rRZ, rRW)}
     * @param rRW the {@code rW} component of the rigid transform
     *        {@code (rTX, rTY, rTZ, rRX, rRY, rRZ, rRW)}
     * @return this
     */
    @Mutated public FloatTransform makeFromRigid(float rTX, float rTY, float rTZ, float rRX, float rRY, float rRZ, float rRW) {
        float[] dd = this.data;
        dd[0] = rTX;
        dd[1] = rTY;
        dd[2] = rTZ;
        dd[3] = rRX;
        dd[4] = rRY;
        dd[5] = rRZ;
        dd[6] = rRW;
        dd[7] = 1.0f;
        dd[8] = 1.0f;
        dd[9] = 1.0f;
        return this;
    }

    /**
     * Convert this transform's rigid motion (rotation and translation) to a unit dual quaternion;
     * the scale is dropped (dual quaternions cannot represent it) and store the result in
     * {@code dest}.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public FloatDualQuat toDualQuat(@Mutated FloatDualQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return toDualQuat_mulAdd(dest);
        float[] sd = this.data;
        float[] dd = ((FloatDualQuatImpl) dest).data;
        float _t0 = 0.5f * sd[2];
        float _t1 = 0.5f * sd[1];
        float _t2 = 0.5f * sd[0];
        FloatVector.fromArray(COL_SPECIES, sd, 3).intoArray(dd, 0);
        dd[4] = java.lang.Math.fma(-sd[4], _t0, java.lang.Math.fma(sd[5], _t1, sd[6] * _t2));
        dd[5] = java.lang.Math.fma(sd[3], _t0, java.lang.Math.fma(sd[6], _t1, -(sd[5] * _t2)));
        dd[6] = java.lang.Math.fma(sd[6], _t0, java.lang.Math.fma(sd[4], _t2, -(sd[3] * _t1)));
        dd[7] = -java.lang.Math.fma(sd[5], _t0, java.lang.Math.fma(sd[3], _t2, sd[4] * _t1));
        return dest;
    }

    /** {@code toDualQuat} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatDualQuat toDualQuat_mulAdd(@Mutated FloatDualQuat dest) {
        float[] sd = this.data;
        float[] dd = ((FloatDualQuatImpl) dest).data;
        float _t0 = 0.5f * sd[2];
        float _t1 = 0.5f * sd[1];
        float _t2 = 0.5f * sd[0];
        FloatVector.fromArray(COL_SPECIES, sd, 3).intoArray(dd, 0);
        dd[4] = sd[5] * _t1 + sd[6] * _t2 - sd[4] * _t0;
        dd[5] = sd[3] * _t0 + (sd[6] * _t1 - sd[5] * _t2);
        dd[6] = sd[6] * _t0 + (sd[4] * _t2 - sd[3] * _t1);
        dd[7] = -(sd[5] * _t0 + (sd[3] * _t2 + sd[4] * _t1));
        return dest;
    }

    /**
     * Convert this transform's rigid motion (rotation and translation) to a unit dual quaternion;
     * the scale is dropped (dual quaternions cannot represent it) and store the result in
     * {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat toDualQuat(@Mutated DoubleDualQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return toDualQuat_mulAdd(dest);
        float[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        float _t0 = 0.5f * sd[2];
        float _t1 = 0.5f * sd[1];
        float _t2 = 0.5f * sd[0];
        dd[0] = sd[3];
        dd[1] = sd[4];
        dd[2] = sd[5];
        dd[3] = sd[6];
        dd[4] = java.lang.Math.fma(-sd[4], _t0, java.lang.Math.fma(sd[5], _t1, sd[6] * _t2));
        dd[5] = java.lang.Math.fma(sd[3], _t0, java.lang.Math.fma(sd[6], _t1, -(sd[5] * _t2)));
        dd[6] = java.lang.Math.fma(sd[6], _t0, java.lang.Math.fma(sd[4], _t2, -(sd[3] * _t1)));
        dd[7] = -java.lang.Math.fma(sd[5], _t0, java.lang.Math.fma(sd[3], _t2, sd[4] * _t1));
        return dest;
    }

    /** {@code toDualQuat} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat toDualQuat_mulAdd(@Mutated DoubleDualQuat dest) {
        float[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        float _t0 = 0.5f * sd[2];
        float _t1 = 0.5f * sd[1];
        float _t2 = 0.5f * sd[0];
        dd[0] = sd[3];
        dd[1] = sd[4];
        dd[2] = sd[5];
        dd[3] = sd[6];
        dd[4] = sd[5] * _t1 + sd[6] * _t2 - sd[4] * _t0;
        dd[5] = sd[3] * _t0 + (sd[6] * _t1 - sd[5] * _t2);
        dd[6] = sd[6] * _t0 + (sd[4] * _t2 - sd[3] * _t1);
        dd[7] = -(sd[5] * _t0 + (sd[3] * _t2 + sd[4] * _t1));
        return dest;
    }

    /**
     * Compute the matrix representation of this transform and store the result in {@code dest}.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Float4x4 toMatrix(@Mutated Float4x4 dest) {
        if (org.joml2.internal.FmaSwitch.ON) return toMatrix_fma(dest);
        return toMatrix_mulAdd(dest);
    }

    /** {@code toMatrix} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float4x4 toMatrix_fma(@Mutated Float4x4 dest) {
        float[] sd = this.data;
        float[] dd = ((Float4x4Impl) dest).data;
        float _t0 = sd[7] + sd[7];
        float _t1 = sd[8] + sd[8];
        float _t2 = sd[9] + sd[9];
        float _t3 = sd[5] * sd[5];
        float _t4 = sd[5] * sd[6];
        float _t5 = sd[4] * sd[6];
        float _t6 = sd[3] * sd[6];
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        dd[0] = java.lang.Math.fma(-java.lang.Math.fma(_rd1, _rd1, _t3), _t0, sd[7]);
        dd[1] = java.lang.Math.fma(_rd0, _rd1, _t4) * _t0;
        dd[2] = java.lang.Math.fma(_rd0, _rd2, -_t5) * _t0;
        dd[3] = 0.0f;
        dd[4] = java.lang.Math.fma(_rd0, _rd1, -_t4) * _t1;
        dd[5] = java.lang.Math.fma(-java.lang.Math.fma(_rd0, _rd0, _t3), _t1, sd[8]);
        dd[6] = java.lang.Math.fma(_rd1, _rd2, _t6) * _t1;
        dd[7] = 0.0f;
        dd[8] = java.lang.Math.fma(_rd0, _rd2, _t5) * _t2;
        dd[9] = java.lang.Math.fma(_rd1, _rd2, -_t6) * _t2;
        dd[10] = java.lang.Math.fma(-java.lang.Math.fma(_rd0, _rd0, _rd1 * _rd1), _t2, sd[9]);
        dd[11] = 0.0f;
        dd[12] = sd[0];
        dd[13] = sd[1];
        dd[14] = sd[2];
        dd[15] = 1.0f;
        ((Float4x4Impl) dest).properties = Joml.BIT_AFFINE;
        return dest;
    }

    /** {@code toMatrix} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float4x4 toMatrix_mulAdd(@Mutated Float4x4 dest) {
        float[] sd = this.data;
        float[] dd = ((Float4x4Impl) dest).data;
        float _t0 = sd[7] + sd[7];
        float _t1 = sd[8] + sd[8];
        float _t2 = sd[9] + sd[9];
        float _t3 = sd[5] * sd[5];
        float _t4 = sd[5] * sd[6];
        float _t5 = sd[4] * sd[6];
        float _t6 = sd[3] * sd[6];
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        dd[0] = sd[7] - (_rd1 * _rd1 + _t3) * _t0;
        dd[1] = (_rd0 * _rd1 + _t4) * _t0;
        dd[2] = (_rd0 * _rd2 - _t5) * _t0;
        dd[3] = 0.0f;
        dd[4] = (_rd0 * _rd1 - _t4) * _t1;
        dd[5] = sd[8] - (_rd0 * _rd0 + _t3) * _t1;
        dd[6] = (_rd1 * _rd2 + _t6) * _t1;
        dd[7] = 0.0f;
        dd[8] = (_rd0 * _rd2 + _t5) * _t2;
        dd[9] = (_rd1 * _rd2 - _t6) * _t2;
        dd[10] = sd[9] - (_rd0 * _rd0 + _rd1 * _rd1) * _t2;
        dd[11] = 0.0f;
        dd[12] = sd[0];
        dd[13] = sd[1];
        dd[14] = sd[2];
        dd[15] = 1.0f;
        ((Float4x4Impl) dest).properties = Joml.BIT_AFFINE;
        return dest;
    }

    /**
     * Compute the matrix representation of this transform and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double4x4 toMatrix(@Mutated Double4x4 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return toMatrix_mulAdd(dest);
        float[] sd = this.data;
        double[] dd = ((Double4x4Impl) dest).data;
        float _t0 = sd[7] + sd[7];
        float _t1 = sd[8] + sd[8];
        float _t2 = sd[9] + sd[9];
        float _t3 = sd[5] * sd[5];
        float _t4 = sd[5] * sd[6];
        float _t5 = sd[4] * sd[6];
        float _t6 = sd[3] * sd[6];
        dd[0] = java.lang.Math.fma(-java.lang.Math.fma(sd[4], sd[4], _t3), _t0, sd[7]);
        dd[1] = java.lang.Math.fma(sd[3], sd[4], _t4) * _t0;
        dd[2] = java.lang.Math.fma(sd[3], sd[5], -_t5) * _t0;
        dd[3] = 0.0f;
        dd[4] = java.lang.Math.fma(sd[3], sd[4], -_t4) * _t1;
        dd[5] = java.lang.Math.fma(-java.lang.Math.fma(sd[3], sd[3], _t3), _t1, sd[8]);
        dd[6] = java.lang.Math.fma(sd[4], sd[5], _t6) * _t1;
        dd[7] = 0.0f;
        dd[8] = java.lang.Math.fma(sd[3], sd[5], _t5) * _t2;
        dd[9] = java.lang.Math.fma(sd[4], sd[5], -_t6) * _t2;
        return toMatrix_s9c292502_1_fma(dest, sd, dd, _t2);
    }

    /** {@code toMatrix} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double4x4 toMatrix_mulAdd(@Mutated Double4x4 dest) {
        float[] sd = this.data;
        double[] dd = ((Double4x4Impl) dest).data;
        float _t0 = sd[7] + sd[7];
        float _t1 = sd[8] + sd[8];
        float _t2 = sd[9] + sd[9];
        float _t3 = sd[5] * sd[5];
        float _t4 = sd[5] * sd[6];
        float _t5 = sd[4] * sd[6];
        float _t6 = sd[3] * sd[6];
        dd[0] = sd[7] - (sd[4] * sd[4] + _t3) * _t0;
        dd[1] = (sd[3] * sd[4] + _t4) * _t0;
        dd[2] = (sd[3] * sd[5] - _t5) * _t0;
        dd[3] = 0.0f;
        dd[4] = (sd[3] * sd[4] - _t4) * _t1;
        dd[5] = sd[8] - (sd[3] * sd[3] + _t3) * _t1;
        dd[6] = (sd[4] * sd[5] + _t6) * _t1;
        dd[7] = 0.0f;
        dd[8] = (sd[3] * sd[5] + _t5) * _t2;
        dd[9] = (sd[4] * sd[5] - _t6) * _t2;
        dd[10] = sd[9] - (sd[3] * sd[3] + sd[4] * sd[4]) * _t2;
        dd[11] = 0.0f;
        dd[12] = sd[0];
        dd[13] = sd[1];
        dd[14] = sd[2];
        dd[15] = 1.0f;
        ((Double4x4Impl) dest).properties = Joml.BIT_AFFINE;
        return dest;
    }

    /** Piece 2 of {@code toMatrix}, split to fit the inline budget; reached only through it. */
    private Double4x4 toMatrix_s9c292502_1_fma(Double4x4 dest, float[] sd, double[] dd, float _t2) {
        dd[10] = java.lang.Math.fma(-java.lang.Math.fma(sd[3], sd[3], sd[4] * sd[4]), _t2, sd[9]);
        dd[11] = 0.0f;
        dd[12] = sd[0];
        dd[13] = sd[1];
        dd[14] = sd[2];
        dd[15] = 1.0f;
        ((Double4x4Impl) dest).properties = Joml.BIT_AFFINE;
        return dest;
    }

    /**
     * Compute the 3x3 linear block ({@code R * S}) of this transform (the translation is dropped)
     * and store the result in {@code dest}.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Float3x3 toMatrix3x3(@Mutated Float3x3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return toMatrix3x3_mulAdd(dest);
        float[] sd = this.data;
        float[] dd = ((Float3x3Impl) dest).data;
        float _t0 = sd[7] + sd[7];
        float _t1 = sd[8] + sd[8];
        float _t2 = sd[9] + sd[9];
        float _t3 = sd[5] * sd[5];
        float _t4 = sd[5] * sd[6];
        float _t5 = sd[4] * sd[6];
        float _t6 = sd[3] * sd[6];
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        dd[0] = java.lang.Math.fma(-java.lang.Math.fma(_rd1, _rd1, _t3), _t0, sd[7]);
        dd[1] = java.lang.Math.fma(_rd0, _rd1, _t4) * _t0;
        dd[2] = java.lang.Math.fma(_rd0, _rd2, -_t5) * _t0;
        dd[3] = java.lang.Math.fma(_rd0, _rd1, -_t4) * _t1;
        dd[4] = java.lang.Math.fma(-java.lang.Math.fma(_rd0, _rd0, _t3), _t1, sd[8]);
        dd[5] = java.lang.Math.fma(_rd1, _rd2, _t6) * _t1;
        dd[6] = java.lang.Math.fma(_rd0, _rd2, _t5) * _t2;
        dd[7] = java.lang.Math.fma(_rd1, _rd2, -_t6) * _t2;
        dd[8] = java.lang.Math.fma(-java.lang.Math.fma(_rd0, _rd0, _rd1 * _rd1), _t2, sd[9]);
        ((Float3x3Impl) dest).properties = 0;
        return dest;
    }

    /** {@code toMatrix3x3} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3x3 toMatrix3x3_mulAdd(@Mutated Float3x3 dest) {
        float[] sd = this.data;
        float[] dd = ((Float3x3Impl) dest).data;
        float _t0 = sd[7] + sd[7];
        float _t1 = sd[8] + sd[8];
        float _t2 = sd[9] + sd[9];
        float _t3 = sd[5] * sd[5];
        float _t4 = sd[5] * sd[6];
        float _t5 = sd[4] * sd[6];
        float _t6 = sd[3] * sd[6];
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        dd[0] = sd[7] - (_rd1 * _rd1 + _t3) * _t0;
        dd[1] = (_rd0 * _rd1 + _t4) * _t0;
        dd[2] = (_rd0 * _rd2 - _t5) * _t0;
        dd[3] = (_rd0 * _rd1 - _t4) * _t1;
        dd[4] = sd[8] - (_rd0 * _rd0 + _t3) * _t1;
        dd[5] = (_rd1 * _rd2 + _t6) * _t1;
        dd[6] = (_rd0 * _rd2 + _t5) * _t2;
        dd[7] = (_rd1 * _rd2 - _t6) * _t2;
        dd[8] = sd[9] - (_rd0 * _rd0 + _rd1 * _rd1) * _t2;
        ((Float3x3Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Compute the 3x3 linear block ({@code R * S}) of this transform (the translation is dropped)
     * and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3x3 toMatrix3x3(@Mutated Double3x3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return toMatrix3x3_mulAdd(dest);
        float[] sd = this.data;
        double[] dd = ((Double3x3Impl) dest).data;
        float _t0 = sd[7] + sd[7];
        float _t1 = sd[8] + sd[8];
        float _t2 = sd[9] + sd[9];
        float _t3 = sd[5] * sd[5];
        float _t4 = sd[5] * sd[6];
        float _t5 = sd[4] * sd[6];
        float _t6 = sd[3] * sd[6];
        dd[0] = java.lang.Math.fma(-java.lang.Math.fma(sd[4], sd[4], _t3), _t0, sd[7]);
        dd[1] = java.lang.Math.fma(sd[3], sd[4], _t4) * _t0;
        dd[2] = java.lang.Math.fma(sd[3], sd[5], -_t5) * _t0;
        dd[3] = java.lang.Math.fma(sd[3], sd[4], -_t4) * _t1;
        dd[4] = java.lang.Math.fma(-java.lang.Math.fma(sd[3], sd[3], _t3), _t1, sd[8]);
        dd[5] = java.lang.Math.fma(sd[4], sd[5], _t6) * _t1;
        dd[6] = java.lang.Math.fma(sd[3], sd[5], _t5) * _t2;
        dd[7] = java.lang.Math.fma(sd[4], sd[5], -_t6) * _t2;
        dd[8] = java.lang.Math.fma(-java.lang.Math.fma(sd[3], sd[3], sd[4] * sd[4]), _t2, sd[9]);
        ((Double3x3Impl) dest).properties = 0;
        return dest;
    }

    /** {@code toMatrix3x3} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3x3 toMatrix3x3_mulAdd(@Mutated Double3x3 dest) {
        float[] sd = this.data;
        double[] dd = ((Double3x3Impl) dest).data;
        float _t0 = sd[7] + sd[7];
        float _t1 = sd[8] + sd[8];
        float _t2 = sd[9] + sd[9];
        float _t3 = sd[5] * sd[5];
        float _t4 = sd[5] * sd[6];
        float _t5 = sd[4] * sd[6];
        float _t6 = sd[3] * sd[6];
        dd[0] = sd[7] - (sd[4] * sd[4] + _t3) * _t0;
        dd[1] = (sd[3] * sd[4] + _t4) * _t0;
        dd[2] = (sd[3] * sd[5] - _t5) * _t0;
        dd[3] = (sd[3] * sd[4] - _t4) * _t1;
        dd[4] = sd[8] - (sd[3] * sd[3] + _t3) * _t1;
        dd[5] = (sd[4] * sd[5] + _t6) * _t1;
        dd[6] = (sd[3] * sd[5] + _t5) * _t2;
        dd[7] = (sd[4] * sd[5] - _t6) * _t2;
        dd[8] = sd[9] - (sd[3] * sd[3] + sd[4] * sd[4]) * _t2;
        ((Double3x3Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Compute the 3x4 matrix representation of this transform (the omitted last row is implicitly
     * {@code 0, 0, 0, 1}) and store the result in {@code dest}.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Float3x4 toMatrix3x4(@Mutated Float3x4 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return toMatrix3x4_mulAdd(dest);
        float[] sd = this.data;
        float[] dd = ((Float3x4Impl) dest).data;
        float _t0 = sd[7] + sd[7];
        float _t1 = sd[8] + sd[8];
        float _t2 = sd[9] + sd[9];
        float _t3 = sd[5] * sd[5];
        float _t4 = sd[5] * sd[6];
        float _t5 = sd[4] * sd[6];
        float _t6 = sd[3] * sd[6];
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        dd[0] = java.lang.Math.fma(-java.lang.Math.fma(_rd1, _rd1, _t3), _t0, sd[7]);
        dd[1] = java.lang.Math.fma(_rd0, _rd1, -_t4) * _t1;
        dd[2] = java.lang.Math.fma(_rd0, _rd2, _t5) * _t2;
        dd[3] = sd[0];
        dd[4] = java.lang.Math.fma(_rd0, _rd1, _t4) * _t0;
        dd[5] = java.lang.Math.fma(-java.lang.Math.fma(_rd0, _rd0, _t3), _t1, sd[8]);
        dd[6] = java.lang.Math.fma(_rd1, _rd2, -_t6) * _t2;
        dd[7] = sd[1];
        dd[8] = java.lang.Math.fma(_rd0, _rd2, -_t5) * _t0;
        dd[9] = java.lang.Math.fma(_rd1, _rd2, _t6) * _t1;
        dd[10] = java.lang.Math.fma(-java.lang.Math.fma(_rd0, _rd0, _rd1 * _rd1), _t2, sd[9]);
        dd[11] = sd[2];
        ((Float3x4Impl) dest).properties = Joml.BIT_AFFINE;
        return dest;
    }

    /** {@code toMatrix3x4} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3x4 toMatrix3x4_mulAdd(@Mutated Float3x4 dest) {
        float[] sd = this.data;
        float[] dd = ((Float3x4Impl) dest).data;
        float _t0 = sd[7] + sd[7];
        float _t1 = sd[8] + sd[8];
        float _t2 = sd[9] + sd[9];
        float _t3 = sd[5] * sd[5];
        float _t4 = sd[5] * sd[6];
        float _t5 = sd[4] * sd[6];
        float _t6 = sd[3] * sd[6];
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        dd[0] = sd[7] - (_rd1 * _rd1 + _t3) * _t0;
        dd[1] = (_rd0 * _rd1 - _t4) * _t1;
        dd[2] = (_rd0 * _rd2 + _t5) * _t2;
        dd[3] = sd[0];
        dd[4] = (_rd0 * _rd1 + _t4) * _t0;
        dd[5] = sd[8] - (_rd0 * _rd0 + _t3) * _t1;
        dd[6] = (_rd1 * _rd2 - _t6) * _t2;
        dd[7] = sd[1];
        dd[8] = (_rd0 * _rd2 - _t5) * _t0;
        dd[9] = (_rd1 * _rd2 + _t6) * _t1;
        dd[10] = sd[9] - (_rd0 * _rd0 + _rd1 * _rd1) * _t2;
        dd[11] = sd[2];
        ((Float3x4Impl) dest).properties = Joml.BIT_AFFINE;
        return dest;
    }

    /**
     * Compute the 3x4 matrix representation of this transform (the omitted last row is implicitly
     * {@code 0, 0, 0, 1}) and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3x4 toMatrix3x4(@Mutated Double3x4 dest) {
        if (org.joml2.internal.FmaSwitch.ON) return toMatrix3x4_fma(dest);
        return toMatrix3x4_mulAdd(dest);
    }

    /** {@code toMatrix3x4} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3x4 toMatrix3x4_fma(@Mutated Double3x4 dest) {
        float[] sd = this.data;
        double[] dd = ((Double3x4Impl) dest).data;
        float _t0 = sd[7] + sd[7];
        float _t1 = sd[8] + sd[8];
        float _t2 = sd[9] + sd[9];
        float _t3 = sd[5] * sd[5];
        float _t4 = sd[5] * sd[6];
        float _t5 = sd[4] * sd[6];
        float _t6 = sd[3] * sd[6];
        dd[0] = java.lang.Math.fma(-java.lang.Math.fma(sd[4], sd[4], _t3), _t0, sd[7]);
        dd[1] = java.lang.Math.fma(sd[3], sd[4], -_t4) * _t1;
        dd[2] = java.lang.Math.fma(sd[3], sd[5], _t5) * _t2;
        dd[3] = sd[0];
        dd[4] = java.lang.Math.fma(sd[3], sd[4], _t4) * _t0;
        dd[5] = java.lang.Math.fma(-java.lang.Math.fma(sd[3], sd[3], _t3), _t1, sd[8]);
        dd[6] = java.lang.Math.fma(sd[4], sd[5], -_t6) * _t2;
        dd[7] = sd[1];
        dd[8] = java.lang.Math.fma(sd[3], sd[5], -_t5) * _t0;
        dd[9] = java.lang.Math.fma(sd[4], sd[5], _t6) * _t1;
        dd[10] = java.lang.Math.fma(-java.lang.Math.fma(sd[3], sd[3], sd[4] * sd[4]), _t2, sd[9]);
        dd[11] = sd[2];
        ((Double3x4Impl) dest).properties = Joml.BIT_AFFINE;
        return dest;
    }

    /** {@code toMatrix3x4} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3x4 toMatrix3x4_mulAdd(@Mutated Double3x4 dest) {
        float[] sd = this.data;
        double[] dd = ((Double3x4Impl) dest).data;
        float _t0 = sd[7] + sd[7];
        float _t1 = sd[8] + sd[8];
        float _t2 = sd[9] + sd[9];
        float _t3 = sd[5] * sd[5];
        float _t4 = sd[5] * sd[6];
        float _t5 = sd[4] * sd[6];
        float _t6 = sd[3] * sd[6];
        dd[0] = sd[7] - (sd[4] * sd[4] + _t3) * _t0;
        dd[1] = (sd[3] * sd[4] - _t4) * _t1;
        dd[2] = (sd[3] * sd[5] + _t5) * _t2;
        dd[3] = sd[0];
        dd[4] = (sd[3] * sd[4] + _t4) * _t0;
        dd[5] = sd[8] - (sd[3] * sd[3] + _t3) * _t1;
        dd[6] = (sd[4] * sd[5] - _t6) * _t2;
        dd[7] = sd[1];
        dd[8] = (sd[3] * sd[5] - _t5) * _t0;
        dd[9] = (sd[4] * sd[5] + _t6) * _t1;
        dd[10] = sd[9] - (sd[3] * sd[3] + sd[4] * sd[4]) * _t2;
        dd[11] = sd[2];
        ((Double3x4Impl) dest).properties = Joml.BIT_AFFINE;
        return dest;
    }

    /**
     * Narrow this transform to a rigid transform (translation and rotation; the scale is dropped)
     * and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public FloatRigid toRigid(@Mutated FloatRigid dest) {
        float[] sd = this.data;
        float[] dd = ((FloatRigidImpl) dest).data;
        FloatVector.fromArray(COL_SPECIES, sd, 0).intoArray(dd, 0);
        dd[4] = sd[4];
        dd[5] = sd[5];
        dd[6] = sd[6];
        return dest;
    }

    /**
     * Narrow this transform to a rigid transform (translation and rotation; the scale is dropped)
     * and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public DoubleRigid toRigid(@Mutated DoubleRigid dest) {
        float[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = sd[3];
        dd[4] = sd[4];
        dd[5] = sd[5];
        dd[6] = sd[6];
        return dest;
    }

    /**
     * Convert this transform to {@code double} precision and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform toDouble(@Mutated DoubleTransform dest) {
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = sd[3];
        dd[4] = sd[4];
        dd[5] = sd[5];
        dd[6] = sd[6];
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Set this transform to the identity.
     * <p>
     * Valid input: no input required.
     *
     * @return this
     */
    @Mutated public FloatTransform makeIdentity() {
        float[] dd = this.data;
        System.arraycopy(DATA_0, 0, dd, 0, 10);
        return this;
    }

    /**
     * Set this transform to a pure rotation by {@code rotation} (zero translation, unit scale).
     * <p>
     * Valid input: {@code rotation} must have unit length.
     *
     * @param rotation the rotation
     * @return this
     */
    @Mutated public FloatTransform set(FloatQuatR rotation) {
        float[] rotationData = ((FloatQuatImpl) rotation).data;
        float rotationX = rotationData[0];
        float rotationY = rotationData[1];
        float rotationZ = rotationData[2];
        float rotationW = rotationData[3];
        float[] dd = this.data;
        dd[0] = 0.0f;
        dd[1] = 0.0f;
        dd[2] = 0.0f;
        dd[3] = rotationX;
        dd[4] = rotationY;
        dd[5] = rotationZ;
        dd[6] = rotationW;
        dd[7] = 1.0f;
        dd[8] = 1.0f;
        dd[9] = 1.0f;
        return this;
    }

    /**
     * Set this transform to a pure rotation by ({@code rotationX}, {@code rotationY},
     * {@code rotationZ}, {@code rotationW}) (zero translation, unit scale).
     * <p>
     * Valid input: {@code (rotationX, rotationY, rotationZ, rotationW)} must have unit length.
     *
     * @param rotationX the {@code x} component of the quaternion
     *        {@code (rotationX, rotationY, rotationZ, rotationW)}
     * @param rotationY the {@code y} component of the quaternion
     *        {@code (rotationX, rotationY, rotationZ, rotationW)}
     * @param rotationZ the {@code z} component of the quaternion
     *        {@code (rotationX, rotationY, rotationZ, rotationW)}
     * @param rotationW the {@code w} component of the quaternion
     *        {@code (rotationX, rotationY, rotationZ, rotationW)}
     * @return this
     */
    @Mutated public FloatTransform set(float rotationX, float rotationY, float rotationZ, float rotationW) {
        float[] dd = this.data;
        dd[0] = 0.0f;
        dd[1] = 0.0f;
        dd[2] = 0.0f;
        dd[3] = rotationX;
        dd[4] = rotationY;
        dd[5] = rotationZ;
        dd[6] = rotationW;
        dd[7] = 1.0f;
        dd[8] = 1.0f;
        dd[9] = 1.0f;
        return this;
    }

    /**
     * Set this transform to a pure translation by {@code translation} (identity rotation, unit
     * scale).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param translation the translation
     * @return this
     */
    @Mutated public FloatTransform set(Float3R translation) {
        float[] translationData = ((Float3Impl) translation).data;
        float translationY = translationData[1];
        float translationZ = translationData[2];
        float[] dd = this.data;
        dd[0] = translationData[0];
        dd[1] = translationY;
        dd[2] = translationZ;
        VEC_1.intoArray(dd, 3);
        dd[7] = 1.0f;
        dd[8] = 1.0f;
        dd[9] = 1.0f;
        return this;
    }

    /**
     * Set this transform to a pure translation by ({@code translationX}, {@code translationY},
     * {@code translationZ}) (identity rotation, unit scale).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param translationX the {@code x} component of the vector
     *        {@code (translationX, translationY, translationZ)}
     * @param translationY the {@code y} component of the vector
     *        {@code (translationX, translationY, translationZ)}
     * @param translationZ the {@code z} component of the vector
     *        {@code (translationX, translationY, translationZ)}
     * @return this
     */
    @Mutated public FloatTransform set(float translationX, float translationY, float translationZ) {
        float[] dd = this.data;
        dd[0] = translationX;
        dd[1] = translationY;
        dd[2] = translationZ;
        VEC_1.intoArray(dd, 3);
        dd[7] = 1.0f;
        dd[8] = 1.0f;
        dd[9] = 1.0f;
        return this;
    }

    /**
     * Interpolate between this transform and {@code other} using the interpolation factor
     * {@code t}, interpolating translation and scale linearly and the rotation via shortest-arc
     * slerp, and store the result in {@code dest}.
     * <p>
     * The interpolation starts at this transform (interpolation factor {@code 0}) and ends at
     * {@code other} (interpolation factor {@code 1}). Each linearly interpolated component is
     * {@code this + (other - this) * t}, as in JOML and glMatrix: monotone in {@code t} and exact
     * at {@code 0}, but at {@code 1} exact only up to the rounding of {@code other - this}, which
     * shows when this component is much larger in magnitude than the other one (1e8 towards 1 ends
     * at 0).
     * <p>
     * Valid input: the rotation of this transform must have unit length; the rotation of
     * {@code other} must have unit length; {@code t} must lie in {@code [0, 1]}.
     *
     * @param other the transform to interpolate towards
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @param dest the destination
     * @return dest
     */
    public FloatTransform lerp(FloatTransformR other, float t, @Mutated FloatTransform dest) {
        float[] otherData = ((FloatTransformImpl) other).data;
        float otherTX = otherData[0];
        float otherTY = otherData[1];
        float otherTZ = otherData[2];
        float otherRX = otherData[3];
        float otherRY = otherData[4];
        float otherRZ = otherData[5];
        float otherRW = otherData[6];
        float otherSX = otherData[7];
        float otherSY = otherData[8];
        float otherSZ = otherData[9];
        if (!org.joml2.internal.FmaSwitch.ON) return lerp_mulAdd(otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ, t, dest);
        float[] sd = this.data;
        float _t3 = java.lang.Math.fma(otherRW, sd[6], java.lang.Math.fma(otherRZ, sd[5], java.lang.Math.fma(otherRX, sd[3], otherRY * sd[4])));
        float _t5 = Math.min(1.0f, java.lang.Math.abs(_t3));
        float _t7 = t * Math.acos(_t5);
        float _t13 = _t5 < 1.0f ? Math.sinWithCos(_t7) / (float) java.lang.Math.sqrt(java.lang.Math.fma(-_t5, _t5, 1.0f)) : t;
        float _t14 = java.lang.Math.fma(-_t5, _t13, Math.cosWithSin(_t7));
        float _t19 = _t3 < 0.0f ? -_t13 : _t13;
        return lerp_se37c393f_1_fma(otherTX, otherTY, otherTZ, otherRY, otherRZ, otherSX, otherSY, otherSZ, t, dest, sd, ((FloatTransformImpl) dest).data, _t14, _t19, java.lang.Math.fma(otherRX, _t19, sd[3] * _t14), java.lang.Math.fma(otherRW, _t19, sd[6] * _t14));
    }

    /**
     * Interpolate between this transform and {@code other} using the interpolation factor
     * {@code t}, interpolating translation and scale linearly and the rotation via shortest-arc
     * slerp, and store the result in {@code dest}.
     * <p>
     * The interpolation starts at this transform (interpolation factor {@code 0}) and ends at
     * {@code other} (interpolation factor {@code 1}). Each linearly interpolated component is
     * {@code this + (other - this) * t}, as in JOML and glMatrix: monotone in {@code t} and exact
     * at {@code 0}, but at {@code 1} exact only up to the rounding of {@code other - this}, which
     * shows when this component is much larger in magnitude than the other one (1e8 towards 1 ends
     * at 0).
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length; the rotation of
     * {@code other} must have unit length; {@code t} must lie in {@code [0, 1]}.
     *
     * @param other the transform to interpolate towards
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform lerp(FloatTransformR other, float t, @Mutated DoubleTransform dest) {
        float[] otherData = ((FloatTransformImpl) other).data;
        float otherTX = otherData[0];
        float otherTY = otherData[1];
        float otherTZ = otherData[2];
        float otherRX = otherData[3];
        float otherRY = otherData[4];
        float otherRZ = otherData[5];
        float otherRW = otherData[6];
        float otherSX = otherData[7];
        float otherSY = otherData[8];
        float otherSZ = otherData[9];
        if (!org.joml2.internal.FmaSwitch.ON) return lerp_mulAdd(otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ, t, dest);
        float[] sd = this.data;
        float _t3 = java.lang.Math.fma(otherRW, sd[6], java.lang.Math.fma(otherRZ, sd[5], java.lang.Math.fma(otherRX, sd[3], otherRY * sd[4])));
        float _t5 = Math.min(1.0f, java.lang.Math.abs(_t3));
        float _t7 = t * Math.acos(_t5);
        float _t13 = _t5 < 1.0f ? Math.sinWithCos(_t7) / (float) java.lang.Math.sqrt(java.lang.Math.fma(-_t5, _t5, 1.0f)) : t;
        float _t14 = java.lang.Math.fma(-_t5, _t13, Math.cosWithSin(_t7));
        float _t19 = _t3 < 0.0f ? -_t13 : _t13;
        return lerp_s82cffb32_1_fma(otherTX, otherTY, otherTZ, otherRY, otherRZ, otherSX, otherSY, otherSZ, t, dest, sd, ((DoubleTransformImpl) dest).data, _t14, _t19, java.lang.Math.fma(otherRX, _t19, sd[3] * _t14), java.lang.Math.fma(otherRW, _t19, sd[6] * _t14));
    }

    /**
     * Interpolate between this transform and ({@code otherTX}, {@code otherTY}, {@code otherTZ},
     * {@code otherRX}, {@code otherRY}, {@code otherRZ}, {@code otherRW}, {@code otherSX},
     * {@code otherSY}, {@code otherSZ}) using the interpolation factor {@code t}, interpolating
     * translation and scale linearly and the rotation via shortest-arc slerp, and store the result
     * in {@code dest}.
     * <p>
     * The interpolation starts at this transform (interpolation factor {@code 0}) and ends at
     * ({@code otherTX}, {@code otherTY}, {@code otherTZ}, {@code otherRX}, {@code otherRY},
     * {@code otherRZ}, {@code otherRW}, {@code otherSX}, {@code otherSY}, {@code otherSZ})
     * (interpolation factor {@code 1}). Each linearly interpolated component is
     * {@code this + (other - this) * t}, as in JOML and glMatrix: monotone in {@code t} and exact
     * at {@code 0}, but at {@code 1} exact only up to the rounding of {@code other - this}, which
     * shows when this component is much larger in magnitude than the other one (1e8 towards 1 ends
     * at 0).
     * <p>
     * Valid input: the rotation of this transform must have unit length;
     * {@code (otherRX, otherRY, otherRZ, otherRW)} must have unit length; {@code t} must lie in
     * {@code [0, 1]}.
     *
     * @param otherTX the {@code tX} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherTY the {@code tY} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherTZ the {@code tZ} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRX the {@code rX} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRY the {@code rY} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRZ the {@code rZ} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRW the {@code rW} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherSX the {@code sX} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherSY the {@code sY} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherSZ the {@code sZ} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @param dest the destination
     * @return dest
     */
    public FloatTransform lerp(float otherTX, float otherTY, float otherTZ, float otherRX, float otherRY, float otherRZ, float otherRW, float otherSX, float otherSY, float otherSZ, float t, @Mutated FloatTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return lerp_mulAdd(otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ, t, dest);
        float[] sd = this.data;
        float _t3 = java.lang.Math.fma(otherRW, sd[6], java.lang.Math.fma(otherRZ, sd[5], java.lang.Math.fma(otherRX, sd[3], otherRY * sd[4])));
        float _t5 = Math.min(1.0f, java.lang.Math.abs(_t3));
        float _t7 = t * Math.acos(_t5);
        float _t13 = _t5 < 1.0f ? Math.sinWithCos(_t7) / (float) java.lang.Math.sqrt(java.lang.Math.fma(-_t5, _t5, 1.0f)) : t;
        float _t14 = java.lang.Math.fma(-_t5, _t13, Math.cosWithSin(_t7));
        float _t19 = _t3 < 0.0f ? -_t13 : _t13;
        return lerp_se37c393f_1_fma(otherTX, otherTY, otherTZ, otherRY, otherRZ, otherSX, otherSY, otherSZ, t, dest, sd, ((FloatTransformImpl) dest).data, _t14, _t19, java.lang.Math.fma(otherRX, _t19, sd[3] * _t14), java.lang.Math.fma(otherRW, _t19, sd[6] * _t14));
    }

    /** {@code lerp} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatTransform lerp_mulAdd(float otherTX, float otherTY, float otherTZ, float otherRX, float otherRY, float otherRZ, float otherRW, float otherSX, float otherSY, float otherSZ, float t, @Mutated FloatTransform dest) {
        float[] sd = this.data;
        float _t3 = otherRW * sd[6] + (otherRZ * sd[5] + (otherRX * sd[3] + otherRY * sd[4]));
        float _t5 = Math.min(1.0f, java.lang.Math.abs(_t3));
        float _t7 = t * Math.acos(_t5);
        float _t13 = _t5 < 1.0f ? Math.sinWithCos(_t7) / (float) java.lang.Math.sqrt(1.0f - _t5 * _t5) : t;
        float _t14 = Math.cosWithSin(_t7) - _t5 * _t13;
        float _t19 = _t3 < 0.0f ? -_t13 : _t13;
        return lerp_se37c393f_1_mulAdd(otherTX, otherTY, otherTZ, otherRY, otherRZ, otherSX, otherSY, otherSZ, t, dest, sd, ((FloatTransformImpl) dest).data, _t14, _t19, otherRX * _t19 + sd[3] * _t14, otherRW * _t19 + sd[6] * _t14);
    }

    /** Piece 2 of {@code lerp}, split to fit the inline budget; reached only through it. */
    private FloatTransform lerp_se37c393f_1_fma(float otherTX, float otherTY, float otherTZ, float otherRY, float otherRZ, float otherSX, float otherSY, float otherSZ, float t, FloatTransform dest, float[] sd, float[] dd, float _t14, float _t19, float _t20, float _t21) {
        float _t22 = java.lang.Math.fma(otherRZ, _t19, sd[5] * _t14);
        float _t23 = java.lang.Math.fma(otherRY, _t19, sd[4] * _t14);
        float _t28 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t21, _t21, java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t20, _t20, _t23 * _t23))));
        dd[0] = java.lang.Math.fma(t, otherTX - sd[0], sd[0]);
        dd[1] = java.lang.Math.fma(t, otherTY - sd[1], sd[1]);
        dd[2] = java.lang.Math.fma(t, otherTZ - sd[2], sd[2]);
        dd[3] = _t20 * _t28;
        dd[4] = _t23 * _t28;
        dd[5] = _t22 * _t28;
        dd[6] = _t21 * _t28;
        dd[7] = java.lang.Math.fma(t, otherSX - sd[7], sd[7]);
        dd[8] = java.lang.Math.fma(t, otherSY - sd[8], sd[8]);
        dd[9] = java.lang.Math.fma(t, otherSZ - sd[9], sd[9]);
        return dest;
    }

    /** Piece 2 of {@code lerp}, split to fit the inline budget; reached only through it. */
    private FloatTransform lerp_se37c393f_1_mulAdd(float otherTX, float otherTY, float otherTZ, float otherRY, float otherRZ, float otherSX, float otherSY, float otherSZ, float t, FloatTransform dest, float[] sd, float[] dd, float _t14, float _t19, float _t20, float _t21) {
        float _t22 = otherRZ * _t19 + sd[5] * _t14;
        float _t23 = otherRY * _t19 + sd[4] * _t14;
        float _t28 = 1.0f / (float) java.lang.Math.sqrt(_t21 * _t21 + (_t22 * _t22 + (_t20 * _t20 + _t23 * _t23)));
        dd[0] = t * (otherTX - sd[0]) + sd[0];
        dd[1] = t * (otherTY - sd[1]) + sd[1];
        dd[2] = t * (otherTZ - sd[2]) + sd[2];
        dd[3] = _t20 * _t28;
        dd[4] = _t23 * _t28;
        dd[5] = _t22 * _t28;
        dd[6] = _t21 * _t28;
        dd[7] = t * (otherSX - sd[7]) + sd[7];
        dd[8] = t * (otherSY - sd[8]) + sd[8];
        dd[9] = t * (otherSZ - sd[9]) + sd[9];
        return dest;
    }

    /**
     * Interpolate between this transform and ({@code otherTX}, {@code otherTY}, {@code otherTZ},
     * {@code otherRX}, {@code otherRY}, {@code otherRZ}, {@code otherRW}, {@code otherSX},
     * {@code otherSY}, {@code otherSZ}) using the interpolation factor {@code t}, interpolating
     * translation and scale linearly and the rotation via shortest-arc slerp, and store the result
     * in {@code dest}.
     * <p>
     * The interpolation starts at this transform (interpolation factor {@code 0}) and ends at
     * ({@code otherTX}, {@code otherTY}, {@code otherTZ}, {@code otherRX}, {@code otherRY},
     * {@code otherRZ}, {@code otherRW}, {@code otherSX}, {@code otherSY}, {@code otherSZ})
     * (interpolation factor {@code 1}). Each linearly interpolated component is
     * {@code this + (other - this) * t}, as in JOML and glMatrix: monotone in {@code t} and exact
     * at {@code 0}, but at {@code 1} exact only up to the rounding of {@code other - this}, which
     * shows when this component is much larger in magnitude than the other one (1e8 towards 1 ends
     * at 0).
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length;
     * {@code (otherRX, otherRY, otherRZ, otherRW)} must have unit length; {@code t} must lie in
     * {@code [0, 1]}.
     *
     * @param otherTX the {@code tX} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherTY the {@code tY} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherTZ the {@code tZ} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRX the {@code rX} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRY the {@code rY} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRZ the {@code rZ} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRW the {@code rW} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherSX the {@code sX} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherSY the {@code sY} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherSZ the {@code sZ} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform lerp(float otherTX, float otherTY, float otherTZ, float otherRX, float otherRY, float otherRZ, float otherRW, float otherSX, float otherSY, float otherSZ, float t, @Mutated DoubleTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return lerp_mulAdd(otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ, t, dest);
        float[] sd = this.data;
        float _t3 = java.lang.Math.fma(otherRW, sd[6], java.lang.Math.fma(otherRZ, sd[5], java.lang.Math.fma(otherRX, sd[3], otherRY * sd[4])));
        float _t5 = Math.min(1.0f, java.lang.Math.abs(_t3));
        float _t7 = t * Math.acos(_t5);
        float _t13 = _t5 < 1.0f ? Math.sinWithCos(_t7) / (float) java.lang.Math.sqrt(java.lang.Math.fma(-_t5, _t5, 1.0f)) : t;
        float _t14 = java.lang.Math.fma(-_t5, _t13, Math.cosWithSin(_t7));
        float _t19 = _t3 < 0.0f ? -_t13 : _t13;
        return lerp_s82cffb32_1_fma(otherTX, otherTY, otherTZ, otherRY, otherRZ, otherSX, otherSY, otherSZ, t, dest, sd, ((DoubleTransformImpl) dest).data, _t14, _t19, java.lang.Math.fma(otherRX, _t19, sd[3] * _t14), java.lang.Math.fma(otherRW, _t19, sd[6] * _t14));
    }

    /** {@code lerp} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleTransform lerp_mulAdd(float otherTX, float otherTY, float otherTZ, float otherRX, float otherRY, float otherRZ, float otherRW, float otherSX, float otherSY, float otherSZ, float t, @Mutated DoubleTransform dest) {
        float[] sd = this.data;
        float _t3 = otherRW * sd[6] + (otherRZ * sd[5] + (otherRX * sd[3] + otherRY * sd[4]));
        float _t5 = Math.min(1.0f, java.lang.Math.abs(_t3));
        float _t7 = t * Math.acos(_t5);
        float _t13 = _t5 < 1.0f ? Math.sinWithCos(_t7) / (float) java.lang.Math.sqrt(1.0f - _t5 * _t5) : t;
        float _t14 = Math.cosWithSin(_t7) - _t5 * _t13;
        float _t19 = _t3 < 0.0f ? -_t13 : _t13;
        return lerp_s82cffb32_1_mulAdd(otherTX, otherTY, otherTZ, otherRY, otherRZ, otherSX, otherSY, otherSZ, t, dest, sd, ((DoubleTransformImpl) dest).data, _t14, _t19, otherRX * _t19 + sd[3] * _t14, otherRW * _t19 + sd[6] * _t14);
    }

    /** Piece 2 of {@code lerp}, split to fit the inline budget; reached only through it. */
    private DoubleTransform lerp_s82cffb32_1_fma(float otherTX, float otherTY, float otherTZ, float otherRY, float otherRZ, float otherSX, float otherSY, float otherSZ, float t, DoubleTransform dest, float[] sd, double[] dd, float _t14, float _t19, float _t20, float _t21) {
        float _t22 = java.lang.Math.fma(otherRZ, _t19, sd[5] * _t14);
        float _t23 = java.lang.Math.fma(otherRY, _t19, sd[4] * _t14);
        float _t28 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t21, _t21, java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t20, _t20, _t23 * _t23))));
        dd[0] = java.lang.Math.fma(t, otherTX - sd[0], sd[0]);
        dd[1] = java.lang.Math.fma(t, otherTY - sd[1], sd[1]);
        dd[2] = java.lang.Math.fma(t, otherTZ - sd[2], sd[2]);
        dd[3] = _t20 * _t28;
        dd[4] = _t23 * _t28;
        dd[5] = _t22 * _t28;
        dd[6] = _t21 * _t28;
        dd[7] = java.lang.Math.fma(t, otherSX - sd[7], sd[7]);
        dd[8] = java.lang.Math.fma(t, otherSY - sd[8], sd[8]);
        dd[9] = java.lang.Math.fma(t, otherSZ - sd[9], sd[9]);
        return dest;
    }

    /** Piece 2 of {@code lerp}, split to fit the inline budget; reached only through it. */
    private DoubleTransform lerp_s82cffb32_1_mulAdd(float otherTX, float otherTY, float otherTZ, float otherRY, float otherRZ, float otherSX, float otherSY, float otherSZ, float t, DoubleTransform dest, float[] sd, double[] dd, float _t14, float _t19, float _t20, float _t21) {
        float _t22 = otherRZ * _t19 + sd[5] * _t14;
        float _t23 = otherRY * _t19 + sd[4] * _t14;
        float _t28 = 1.0f / (float) java.lang.Math.sqrt(_t21 * _t21 + (_t22 * _t22 + (_t20 * _t20 + _t23 * _t23)));
        dd[0] = t * (otherTX - sd[0]) + sd[0];
        dd[1] = t * (otherTY - sd[1]) + sd[1];
        dd[2] = t * (otherTZ - sd[2]) + sd[2];
        dd[3] = _t20 * _t28;
        dd[4] = _t23 * _t28;
        dd[5] = _t22 * _t28;
        dd[6] = _t21 * _t28;
        dd[7] = t * (otherSX - sd[7]) + sd[7];
        dd[8] = t * (otherSY - sd[8]) + sd[8];
        dd[9] = t * (otherSZ - sd[9]) + sd[9];
        return dest;
    }

    /**
     * Multiply this transform by {@code other} and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this transform and {@code R} is the other
     * operand. In {@code M * R * v}, {@code R} acts first.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * Valid input: the rotation of this transform must have unit length; the rotation of
     * {@code other} must have unit length.
     *
     * @param other the right operand
     * @param dest the destination
     * @return dest
     */
    public FloatTransform mul(FloatTransformR other, @Mutated FloatTransform dest) {
        float[] otherData = ((FloatTransformImpl) other).data;
        float otherTX = otherData[0];
        float otherTY = otherData[1];
        float otherTZ = otherData[2];
        float otherRX = otherData[3];
        float otherRY = otherData[4];
        float otherRZ = otherData[5];
        float otherRW = otherData[6];
        float otherSX = otherData[7];
        float otherSY = otherData[8];
        float otherSZ = otherData[9];
        if (!org.joml2.internal.FmaSwitch.ON) return mul_mulAdd(otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ, dest);
        float[] sd = this.data;
        float _t0 = otherTY * sd[8];
        float _t1 = otherTX * sd[7];
        float _t2 = otherTZ * sd[9];
        return mul_s829558c4_1_fma(otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ, dest, sd, ((FloatTransformImpl) dest).data, 2.0f * java.lang.Math.fma(sd[3], _t0, -(sd[4] * _t1)), 2.0f * java.lang.Math.fma(sd[5], _t1, -(sd[3] * _t2)), 2.0f * java.lang.Math.fma(sd[4], _t2, -(sd[5] * _t0)), sd[3], sd[4], sd[5], sd[6], sd[7], sd[8], sd[9]);
    }

    /**
     * Multiply this transform by {@code other} and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this transform and {@code R} is the other
     * operand. In {@code M * R * v}, {@code R} acts first.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length; the rotation of
     * {@code other} must have unit length.
     *
     * @param other the right operand
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform mul(FloatTransformR other, @Mutated DoubleTransform dest) {
        float[] otherData = ((FloatTransformImpl) other).data;
        float otherTX = otherData[0];
        float otherTY = otherData[1];
        float otherTZ = otherData[2];
        float otherRX = otherData[3];
        float otherRY = otherData[4];
        float otherRZ = otherData[5];
        float otherRW = otherData[6];
        float otherSX = otherData[7];
        float otherSY = otherData[8];
        float otherSZ = otherData[9];
        if (!org.joml2.internal.FmaSwitch.ON) return mul_mulAdd(otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ, dest);
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _t0 = otherTY * sd[8];
        float _t1 = otherTX * sd[7];
        float _t2 = otherTZ * sd[9];
        float _t12 = 2.0f * java.lang.Math.fma(sd[3], _t0, -(sd[4] * _t1));
        float _t13 = 2.0f * java.lang.Math.fma(sd[5], _t1, -(sd[3] * _t2));
        float _t14 = 2.0f * java.lang.Math.fma(sd[4], _t2, -(sd[5] * _t0));
        dd[0] = java.lang.Math.fma(sd[4], _t12, java.lang.Math.fma(-sd[5], _t13, java.lang.Math.fma(sd[6], _t14, java.lang.Math.fma(otherTX, sd[7], sd[0]))));
        return mul_sfbb7313b_1_fma(otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ, dest, sd, dd, _t12, _t13, _t14);
    }

    /**
     * Multiply this transform by ({@code otherTX}, {@code otherTY}, {@code otherTZ},
     * {@code otherRX}, {@code otherRY}, {@code otherRZ}, {@code otherRW}, {@code otherSX},
     * {@code otherSY}, {@code otherSZ}) and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this transform and {@code R} is the other
     * operand. In {@code M * R * v}, {@code R} acts first.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * Valid input: the rotation of this transform must have unit length;
     * {@code (otherRX, otherRY, otherRZ, otherRW)} must have unit length.
     *
     * @param otherTX the {@code tX} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherTY the {@code tY} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherTZ the {@code tZ} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRX the {@code rX} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRY the {@code rY} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRZ the {@code rZ} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRW the {@code rW} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherSX the {@code sX} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherSY the {@code sY} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherSZ the {@code sZ} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param dest the destination
     * @return dest
     */
    public FloatTransform mul(float otherTX, float otherTY, float otherTZ, float otherRX, float otherRY, float otherRZ, float otherRW, float otherSX, float otherSY, float otherSZ, @Mutated FloatTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return mul_mulAdd(otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ, dest);
        float[] sd = this.data;
        float _t0 = otherTY * sd[8];
        float _t1 = otherTX * sd[7];
        float _t2 = otherTZ * sd[9];
        return mul_s829558c4_1_fma(otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ, dest, sd, ((FloatTransformImpl) dest).data, 2.0f * java.lang.Math.fma(sd[3], _t0, -(sd[4] * _t1)), 2.0f * java.lang.Math.fma(sd[5], _t1, -(sd[3] * _t2)), 2.0f * java.lang.Math.fma(sd[4], _t2, -(sd[5] * _t0)), sd[3], sd[4], sd[5], sd[6], sd[7], sd[8], sd[9]);
    }

    /** {@code mul} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatTransform mul_mulAdd(float otherTX, float otherTY, float otherTZ, float otherRX, float otherRY, float otherRZ, float otherRW, float otherSX, float otherSY, float otherSZ, @Mutated FloatTransform dest) {
        float[] sd = this.data;
        float _t0 = otherTY * sd[8];
        float _t1 = otherTX * sd[7];
        float _t2 = otherTZ * sd[9];
        return mul_s829558c4_1_mulAdd(otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ, dest, sd, ((FloatTransformImpl) dest).data, 2.0f * (sd[3] * _t0 - sd[4] * _t1), 2.0f * (sd[5] * _t1 - sd[3] * _t2), 2.0f * (sd[4] * _t2 - sd[5] * _t0), sd[3], sd[4], sd[5], sd[6], sd[7], sd[8], sd[9]);
    }

    /** Piece 2 of {@code mul}, split to fit the inline budget; reached only through it. */
    private FloatTransform mul_s829558c4_1_fma(float otherTX, float otherTY, float otherTZ, float otherRX, float otherRY, float otherRZ, float otherRW, float otherSX, float otherSY, float otherSZ, FloatTransform dest, float[] sd, float[] dd, float _t12, float _t13, float _t14, float _rd0, float _rd1, float _rd2, float _rd3, float _rd4, float _rd5, float _rd6) {
        dd[0] = java.lang.Math.fma(_rd1, _t12, java.lang.Math.fma(-_rd2, _t13, java.lang.Math.fma(_rd3, _t14, java.lang.Math.fma(otherTX, _rd4, sd[0]))));
        dd[1] = java.lang.Math.fma(_rd2, _t14, java.lang.Math.fma(-_rd0, _t12, java.lang.Math.fma(_rd3, _t13, java.lang.Math.fma(otherTY, _rd5, sd[1]))));
        dd[2] = java.lang.Math.fma(_rd0, _t13, java.lang.Math.fma(-_rd1, _t14, java.lang.Math.fma(_rd3, _t12, java.lang.Math.fma(otherTZ, _rd6, sd[2]))));
        dd[3] = java.lang.Math.fma(otherRX, _rd3, otherRW * _rd0) + java.lang.Math.fma(otherRZ, _rd1, otherRY * -_rd2);
        dd[4] = java.lang.Math.fma(otherRY, _rd3, otherRW * _rd1) + java.lang.Math.fma(otherRX, _rd2, otherRZ * -_rd0);
        dd[5] = java.lang.Math.fma(otherRZ, _rd3, otherRW * _rd2) + java.lang.Math.fma(otherRY, _rd0, otherRX * -_rd1);
        dd[6] = java.lang.Math.fma(otherRW, _rd3, otherRX * -_rd0) - java.lang.Math.fma(otherRY, _rd1, otherRZ * _rd2);
        dd[7] = otherSX * _rd4;
        dd[8] = otherSY * _rd5;
        dd[9] = otherSZ * _rd6;
        return dest;
    }

    /** Piece 2 of {@code mul}, split to fit the inline budget; reached only through it. */
    private FloatTransform mul_s829558c4_1_mulAdd(float otherTX, float otherTY, float otherTZ, float otherRX, float otherRY, float otherRZ, float otherRW, float otherSX, float otherSY, float otherSZ, FloatTransform dest, float[] sd, float[] dd, float _t12, float _t13, float _t14, float _rd0, float _rd1, float _rd2, float _rd3, float _rd4, float _rd5, float _rd6) {
        dd[0] = _rd1 * _t12 + (_rd3 * _t14 + (otherTX * _rd4 + sd[0]) - _rd2 * _t13);
        dd[1] = _rd2 * _t14 + (_rd3 * _t13 + (otherTY * _rd5 + sd[1]) - _rd0 * _t12);
        dd[2] = _rd0 * _t13 + (_rd3 * _t12 + (otherTZ * _rd6 + sd[2]) - _rd1 * _t14);
        dd[3] = otherRX * _rd3 + otherRW * _rd0 + (otherRZ * _rd1 - otherRY * _rd2);
        dd[4] = otherRY * _rd3 + otherRW * _rd1 + (otherRX * _rd2 - otherRZ * _rd0);
        dd[5] = otherRZ * _rd3 + otherRW * _rd2 + (otherRY * _rd0 - otherRX * _rd1);
        dd[6] = otherRW * _rd3 - otherRX * _rd0 - (otherRY * _rd1 + otherRZ * _rd2);
        dd[7] = otherSX * _rd4;
        dd[8] = otherSY * _rd5;
        dd[9] = otherSZ * _rd6;
        return dest;
    }

    /**
     * Multiply this transform by ({@code otherTX}, {@code otherTY}, {@code otherTZ},
     * {@code otherRX}, {@code otherRY}, {@code otherRZ}, {@code otherRW}, {@code otherSX},
     * {@code otherSY}, {@code otherSZ}) and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this transform and {@code R} is the other
     * operand. In {@code M * R * v}, {@code R} acts first.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length;
     * {@code (otherRX, otherRY, otherRZ, otherRW)} must have unit length.
     *
     * @param otherTX the {@code tX} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherTY the {@code tY} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherTZ the {@code tZ} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRX the {@code rX} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRY the {@code rY} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRZ the {@code rZ} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRW the {@code rW} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherSX the {@code sX} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherSY the {@code sY} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherSZ the {@code sZ} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform mul(float otherTX, float otherTY, float otherTZ, float otherRX, float otherRY, float otherRZ, float otherRW, float otherSX, float otherSY, float otherSZ, @Mutated DoubleTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return mul_mulAdd(otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ, dest);
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _t0 = otherTY * sd[8];
        float _t1 = otherTX * sd[7];
        float _t2 = otherTZ * sd[9];
        float _t12 = 2.0f * java.lang.Math.fma(sd[3], _t0, -(sd[4] * _t1));
        float _t13 = 2.0f * java.lang.Math.fma(sd[5], _t1, -(sd[3] * _t2));
        float _t14 = 2.0f * java.lang.Math.fma(sd[4], _t2, -(sd[5] * _t0));
        dd[0] = java.lang.Math.fma(sd[4], _t12, java.lang.Math.fma(-sd[5], _t13, java.lang.Math.fma(sd[6], _t14, java.lang.Math.fma(otherTX, sd[7], sd[0]))));
        return mul_sfbb7313b_1_fma(otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ, dest, sd, dd, _t12, _t13, _t14);
    }

    /** {@code mul} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleTransform mul_mulAdd(float otherTX, float otherTY, float otherTZ, float otherRX, float otherRY, float otherRZ, float otherRW, float otherSX, float otherSY, float otherSZ, @Mutated DoubleTransform dest) {
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _t0 = otherTY * sd[8];
        float _t1 = otherTX * sd[7];
        float _t2 = otherTZ * sd[9];
        float _t12 = 2.0f * (sd[3] * _t0 - sd[4] * _t1);
        float _t13 = 2.0f * (sd[5] * _t1 - sd[3] * _t2);
        float _t14 = 2.0f * (sd[4] * _t2 - sd[5] * _t0);
        dd[0] = sd[4] * _t12 + (sd[6] * _t14 + (otherTX * sd[7] + sd[0]) - sd[5] * _t13);
        return mul_sfbb7313b_1_mulAdd(otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ, dest, sd, dd, _t12, _t13, _t14);
    }

    /** Piece 2 of {@code mul}, split to fit the inline budget; reached only through it. */
    private DoubleTransform mul_sfbb7313b_1_fma(float otherTY, float otherTZ, float otherRX, float otherRY, float otherRZ, float otherRW, float otherSX, float otherSY, float otherSZ, DoubleTransform dest, float[] sd, double[] dd, float _t12, float _t13, float _t14) {
        dd[1] = java.lang.Math.fma(sd[5], _t14, java.lang.Math.fma(-sd[3], _t12, java.lang.Math.fma(sd[6], _t13, java.lang.Math.fma(otherTY, sd[8], sd[1]))));
        dd[2] = java.lang.Math.fma(sd[3], _t13, java.lang.Math.fma(-sd[4], _t14, java.lang.Math.fma(sd[6], _t12, java.lang.Math.fma(otherTZ, sd[9], sd[2]))));
        dd[3] = java.lang.Math.fma(otherRX, sd[6], otherRW * sd[3]) + java.lang.Math.fma(otherRZ, sd[4], otherRY * -sd[5]);
        dd[4] = java.lang.Math.fma(otherRY, sd[6], otherRW * sd[4]) + java.lang.Math.fma(otherRX, sd[5], otherRZ * -sd[3]);
        dd[5] = java.lang.Math.fma(otherRZ, sd[6], otherRW * sd[5]) + java.lang.Math.fma(otherRY, sd[3], otherRX * -sd[4]);
        dd[6] = java.lang.Math.fma(otherRW, sd[6], otherRX * -sd[3]) - java.lang.Math.fma(otherRY, sd[4], otherRZ * sd[5]);
        dd[7] = otherSX * sd[7];
        dd[8] = otherSY * sd[8];
        dd[9] = otherSZ * sd[9];
        return dest;
    }

    /** Piece 2 of {@code mul}, split to fit the inline budget; reached only through it. */
    private DoubleTransform mul_sfbb7313b_1_mulAdd(float otherTY, float otherTZ, float otherRX, float otherRY, float otherRZ, float otherRW, float otherSX, float otherSY, float otherSZ, DoubleTransform dest, float[] sd, double[] dd, float _t12, float _t13, float _t14) {
        dd[1] = sd[5] * _t14 + (sd[6] * _t13 + (otherTY * sd[8] + sd[1]) - sd[3] * _t12);
        dd[2] = sd[3] * _t13 + (sd[6] * _t12 + (otherTZ * sd[9] + sd[2]) - sd[4] * _t14);
        dd[3] = otherRX * sd[6] + otherRW * sd[3] + (otherRZ * sd[4] - otherRY * sd[5]);
        dd[4] = otherRY * sd[6] + otherRW * sd[4] + (otherRX * sd[5] - otherRZ * sd[3]);
        dd[5] = otherRZ * sd[6] + otherRW * sd[5] + (otherRY * sd[3] - otherRX * sd[4]);
        dd[6] = otherRW * sd[6] - otherRX * sd[3] - (otherRY * sd[4] + otherRZ * sd[5]);
        dd[7] = otherSX * sd[7];
        dd[8] = otherSY * sd[8];
        dd[9] = otherSZ * sd[9];
        return dest;
    }

    /**
     * Multiply this transform on the left by {@code other} and store the result in {@code dest}.
     * <p>
     * The result is {@code R * M}, where {@code M} is this transform and {@code R} is the other
     * operand. In {@code R * M * v}, {@code R} acts last.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * Valid input: the rotation of this transform must have unit length; the rotation of
     * {@code other} must have unit length.
     *
     * @param other the left operand
     * @param dest the destination
     * @return dest
     */
    public FloatTransform preMul(FloatTransformR other, @Mutated FloatTransform dest) {
        float[] otherData = ((FloatTransformImpl) other).data;
        float otherTX = otherData[0];
        float otherTY = otherData[1];
        float otherTZ = otherData[2];
        float otherRX = otherData[3];
        float otherRY = otherData[4];
        float otherRZ = otherData[5];
        float otherRW = otherData[6];
        float otherSX = otherData[7];
        float otherSY = otherData[8];
        float otherSZ = otherData[9];
        if (!org.joml2.internal.FmaSwitch.ON) return preMul_mulAdd(otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ, dest);
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _t0 = otherSY * sd[1];
        float _t1 = otherSX * sd[0];
        float _t2 = otherSZ * sd[2];
        float _t12 = 2.0f * java.lang.Math.fma(otherRX, _t0, -(otherRY * _t1));
        float _t13 = 2.0f * java.lang.Math.fma(otherRZ, _t1, -(otherRX * _t2));
        float _t14 = 2.0f * java.lang.Math.fma(otherRY, _t2, -(otherRZ * _t0));
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(otherRY, _t12, java.lang.Math.fma(-otherRZ, _t13, java.lang.Math.fma(otherRW, _t14, java.lang.Math.fma(otherSX, sd[0], otherTX))));
        return preMul_s6485f9ab_1_fma(otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ, dest, sd, dd, _t12, _t13, _t14, _rd0, _rd1, _rd2, _rd3);
    }

    /**
     * Multiply this transform on the left by {@code other} and store the result in {@code dest}.
     * <p>
     * The result is {@code R * M}, where {@code M} is this transform and {@code R} is the other
     * operand. In {@code R * M * v}, {@code R} acts last.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length; the rotation of
     * {@code other} must have unit length.
     *
     * @param other the left operand
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform preMul(FloatTransformR other, @Mutated DoubleTransform dest) {
        float[] otherData = ((FloatTransformImpl) other).data;
        return preMul(otherData[0], otherData[1], otherData[2], otherData[3], otherData[4], otherData[5], otherData[6], otherData[7], otherData[8], otherData[9], dest);
    }

    /**
     * Multiply this transform on the left by ({@code otherTX}, {@code otherTY}, {@code otherTZ},
     * {@code otherRX}, {@code otherRY}, {@code otherRZ}, {@code otherRW}, {@code otherSX},
     * {@code otherSY}, {@code otherSZ}) and store the result in {@code dest}.
     * <p>
     * The result is {@code R * M}, where {@code M} is this transform and {@code R} is the other
     * operand. In {@code R * M * v}, {@code R} acts last.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * Valid input: the rotation of this transform must have unit length;
     * {@code (otherRX, otherRY, otherRZ, otherRW)} must have unit length.
     *
     * @param otherTX the {@code tX} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherTY the {@code tY} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherTZ the {@code tZ} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRX the {@code rX} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRY the {@code rY} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRZ the {@code rZ} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRW the {@code rW} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherSX the {@code sX} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherSY the {@code sY} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherSZ the {@code sZ} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param dest the destination
     * @return dest
     */
    public FloatTransform preMul(float otherTX, float otherTY, float otherTZ, float otherRX, float otherRY, float otherRZ, float otherRW, float otherSX, float otherSY, float otherSZ, @Mutated FloatTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return preMul_mulAdd(otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ, dest);
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _t0 = otherSY * sd[1];
        float _t1 = otherSX * sd[0];
        float _t2 = otherSZ * sd[2];
        float _t12 = 2.0f * java.lang.Math.fma(otherRX, _t0, -(otherRY * _t1));
        float _t13 = 2.0f * java.lang.Math.fma(otherRZ, _t1, -(otherRX * _t2));
        float _t14 = 2.0f * java.lang.Math.fma(otherRY, _t2, -(otherRZ * _t0));
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(otherRY, _t12, java.lang.Math.fma(-otherRZ, _t13, java.lang.Math.fma(otherRW, _t14, java.lang.Math.fma(otherSX, sd[0], otherTX))));
        return preMul_s6485f9ab_1_fma(otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ, dest, sd, dd, _t12, _t13, _t14, _rd0, _rd1, _rd2, _rd3);
    }

    /** {@code preMul} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatTransform preMul_mulAdd(float otherTX, float otherTY, float otherTZ, float otherRX, float otherRY, float otherRZ, float otherRW, float otherSX, float otherSY, float otherSZ, @Mutated FloatTransform dest) {
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _t0 = otherSY * sd[1];
        float _t1 = otherSX * sd[0];
        float _t2 = otherSZ * sd[2];
        float _t12 = 2.0f * (otherRX * _t0 - otherRY * _t1);
        float _t13 = 2.0f * (otherRZ * _t1 - otherRX * _t2);
        float _t14 = 2.0f * (otherRY * _t2 - otherRZ * _t0);
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = otherRY * _t12 + (otherRW * _t14 + (otherSX * sd[0] + otherTX) - otherRZ * _t13);
        return preMul_s6485f9ab_1_mulAdd(otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ, dest, sd, dd, _t12, _t13, _t14, _rd0, _rd1, _rd2, _rd3);
    }

    /** Piece 2 of {@code preMul}, split to fit the inline budget; reached only through it. */
    private FloatTransform preMul_s6485f9ab_1_fma(float otherTY, float otherTZ, float otherRX, float otherRY, float otherRZ, float otherRW, float otherSX, float otherSY, float otherSZ, FloatTransform dest, float[] sd, float[] dd, float _t12, float _t13, float _t14, float _rd0, float _rd1, float _rd2, float _rd3) {
        dd[1] = java.lang.Math.fma(otherRZ, _t14, java.lang.Math.fma(-otherRX, _t12, java.lang.Math.fma(otherRW, _t13, java.lang.Math.fma(otherSY, sd[1], otherTY))));
        dd[2] = java.lang.Math.fma(otherRX, _t13, java.lang.Math.fma(-otherRY, _t14, java.lang.Math.fma(otherRW, _t12, java.lang.Math.fma(otherSZ, sd[2], otherTZ))));
        dd[3] = java.lang.Math.fma(otherRX, _rd3, otherRW * _rd0) + java.lang.Math.fma(otherRY, _rd2, -otherRZ * _rd1);
        dd[4] = java.lang.Math.fma(otherRY, _rd3, otherRW * _rd1) + java.lang.Math.fma(otherRZ, _rd0, -otherRX * _rd2);
        dd[5] = java.lang.Math.fma(otherRZ, _rd3, otherRW * _rd2) + java.lang.Math.fma(otherRX, _rd1, -otherRY * _rd0);
        dd[6] = java.lang.Math.fma(otherRW, _rd3, -otherRX * _rd0) - java.lang.Math.fma(otherRY, _rd1, otherRZ * _rd2);
        dd[7] = otherSX * sd[7];
        dd[8] = otherSY * sd[8];
        dd[9] = otherSZ * sd[9];
        return dest;
    }

    /** Piece 2 of {@code preMul}, split to fit the inline budget; reached only through it. */
    private FloatTransform preMul_s6485f9ab_1_mulAdd(float otherTY, float otherTZ, float otherRX, float otherRY, float otherRZ, float otherRW, float otherSX, float otherSY, float otherSZ, FloatTransform dest, float[] sd, float[] dd, float _t12, float _t13, float _t14, float _rd0, float _rd1, float _rd2, float _rd3) {
        dd[1] = otherRZ * _t14 + (otherRW * _t13 + (otherSY * sd[1] + otherTY) - otherRX * _t12);
        dd[2] = otherRX * _t13 + (otherRW * _t12 + (otherSZ * sd[2] + otherTZ) - otherRY * _t14);
        dd[3] = otherRX * _rd3 + otherRW * _rd0 + (otherRY * _rd2 - otherRZ * _rd1);
        dd[4] = otherRY * _rd3 + otherRW * _rd1 + (otherRZ * _rd0 - otherRX * _rd2);
        dd[5] = otherRZ * _rd3 + otherRW * _rd2 + (otherRX * _rd1 - otherRY * _rd0);
        dd[6] = otherRW * _rd3 - otherRX * _rd0 - (otherRY * _rd1 + otherRZ * _rd2);
        dd[7] = otherSX * sd[7];
        dd[8] = otherSY * sd[8];
        dd[9] = otherSZ * sd[9];
        return dest;
    }

    /**
     * Multiply this transform on the left by ({@code otherTX}, {@code otherTY}, {@code otherTZ},
     * {@code otherRX}, {@code otherRY}, {@code otherRZ}, {@code otherRW}, {@code otherSX},
     * {@code otherSY}, {@code otherSZ}) and store the result in {@code dest}.
     * <p>
     * The result is {@code R * M}, where {@code M} is this transform and {@code R} is the other
     * operand. In {@code R * M * v}, {@code R} acts last.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length;
     * {@code (otherRX, otherRY, otherRZ, otherRW)} must have unit length.
     *
     * @param otherTX the {@code tX} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherTY the {@code tY} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherTZ the {@code tZ} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRX the {@code rX} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRY the {@code rY} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRZ the {@code rZ} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRW the {@code rW} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherSX the {@code sX} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherSY the {@code sY} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherSZ the {@code sZ} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform preMul(float otherTX, float otherTY, float otherTZ, float otherRX, float otherRY, float otherRZ, float otherRW, float otherSX, float otherSY, float otherSZ, @Mutated DoubleTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return preMul_mulAdd(otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ, dest);
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _t0 = otherSY * sd[1];
        float _t1 = otherSX * sd[0];
        float _t2 = otherSZ * sd[2];
        float _t12 = 2.0f * java.lang.Math.fma(otherRX, _t0, -(otherRY * _t1));
        float _t13 = 2.0f * java.lang.Math.fma(otherRZ, _t1, -(otherRX * _t2));
        float _t14 = 2.0f * java.lang.Math.fma(otherRY, _t2, -(otherRZ * _t0));
        dd[0] = java.lang.Math.fma(otherRY, _t12, java.lang.Math.fma(-otherRZ, _t13, java.lang.Math.fma(otherRW, _t14, java.lang.Math.fma(otherSX, sd[0], otherTX))));
        dd[1] = java.lang.Math.fma(otherRZ, _t14, java.lang.Math.fma(-otherRX, _t12, java.lang.Math.fma(otherRW, _t13, java.lang.Math.fma(otherSY, sd[1], otherTY))));
        dd[2] = java.lang.Math.fma(otherRX, _t13, java.lang.Math.fma(-otherRY, _t14, java.lang.Math.fma(otherRW, _t12, java.lang.Math.fma(otherSZ, sd[2], otherTZ))));
        dd[3] = java.lang.Math.fma(otherRX, sd[6], otherRW * sd[3]) + java.lang.Math.fma(otherRY, sd[5], -otherRZ * sd[4]);
        return preMul_s742ed43e_1_fma(otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ, dest, sd, dd);
    }

    /** {@code preMul} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleTransform preMul_mulAdd(float otherTX, float otherTY, float otherTZ, float otherRX, float otherRY, float otherRZ, float otherRW, float otherSX, float otherSY, float otherSZ, @Mutated DoubleTransform dest) {
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _t0 = otherSY * sd[1];
        float _t1 = otherSX * sd[0];
        float _t2 = otherSZ * sd[2];
        float _t12 = 2.0f * (otherRX * _t0 - otherRY * _t1);
        float _t13 = 2.0f * (otherRZ * _t1 - otherRX * _t2);
        float _t14 = 2.0f * (otherRY * _t2 - otherRZ * _t0);
        dd[0] = otherRY * _t12 + (otherRW * _t14 + (otherSX * sd[0] + otherTX) - otherRZ * _t13);
        dd[1] = otherRZ * _t14 + (otherRW * _t13 + (otherSY * sd[1] + otherTY) - otherRX * _t12);
        dd[2] = otherRX * _t13 + (otherRW * _t12 + (otherSZ * sd[2] + otherTZ) - otherRY * _t14);
        dd[3] = otherRX * sd[6] + otherRW * sd[3] + (otherRY * sd[5] - otherRZ * sd[4]);
        return preMul_s742ed43e_1_mulAdd(otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ, dest, sd, dd);
    }

    /** Piece 2 of {@code preMul}, split to fit the inline budget; reached only through it. */
    private DoubleTransform preMul_s742ed43e_1_fma(float otherRX, float otherRY, float otherRZ, float otherRW, float otherSX, float otherSY, float otherSZ, DoubleTransform dest, float[] sd, double[] dd) {
        dd[4] = java.lang.Math.fma(otherRY, sd[6], otherRW * sd[4]) + java.lang.Math.fma(otherRZ, sd[3], -otherRX * sd[5]);
        dd[5] = java.lang.Math.fma(otherRZ, sd[6], otherRW * sd[5]) + java.lang.Math.fma(otherRX, sd[4], -otherRY * sd[3]);
        dd[6] = java.lang.Math.fma(otherRW, sd[6], -otherRX * sd[3]) - java.lang.Math.fma(otherRY, sd[4], otherRZ * sd[5]);
        dd[7] = otherSX * sd[7];
        dd[8] = otherSY * sd[8];
        dd[9] = otherSZ * sd[9];
        return dest;
    }

    /** Piece 2 of {@code preMul}, split to fit the inline budget; reached only through it. */
    private DoubleTransform preMul_s742ed43e_1_mulAdd(float otherRX, float otherRY, float otherRZ, float otherRW, float otherSX, float otherSY, float otherSZ, DoubleTransform dest, float[] sd, double[] dd) {
        dd[4] = otherRY * sd[6] + otherRW * sd[4] + (otherRZ * sd[3] - otherRX * sd[5]);
        dd[5] = otherRZ * sd[6] + otherRW * sd[5] + (otherRX * sd[4] - otherRY * sd[3]);
        dd[6] = otherRW * sd[6] - otherRX * sd[3] - (otherRY * sd[4] + otherRZ * sd[5]);
        dd[7] = otherSX * sd[7];
        dd[8] = otherSY * sd[8];
        dd[9] = otherSZ * sd[9];
        return dest;
    }

    /**
     * Find the translation-rotation-scale transformation {@code D} that satisfies
     * {@code this * D = other} and store the result in {@code dest}.
     * <p>
     * The product of this transform and the result is the operand for every non-zero scale of this
     * transform. A transform carries no shear, so under a non-uniform scale that product is not the
     * composition of the two (applying the result to a point and then this transform is the same as
     * applying the operand only for a uniform scale), and the result is not
     * {@code this.invert().mul(...)} of the operand: the product is not associative there.
     * <p>
     * Valid input: the rotation of this transform must have unit length; each component of the
     * scale of this transform must be non-zero.
     *
     * @param other the target transform, reached by composing this transform with the result
     * @param dest the destination
     * @return dest
     */
    public FloatTransform difference(FloatTransformR other, @Mutated FloatTransform dest) {
        float[] otherData = ((FloatTransformImpl) other).data;
        float otherTX = otherData[0];
        float otherTY = otherData[1];
        float otherTZ = otherData[2];
        float otherRX = otherData[3];
        float otherRY = otherData[4];
        float otherRZ = otherData[5];
        float otherRW = otherData[6];
        float otherSX = otherData[7];
        float otherSY = otherData[8];
        float otherSZ = otherData[9];
        if (!org.joml2.internal.FmaSwitch.ON) return difference_mulAdd(otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ, dest);
        float[] sd = this.data;
        float _t0 = otherTZ - sd[2];
        float _t1 = otherTX - sd[0];
        float _t2 = otherTY - sd[1];
        return difference_s3157bc99_1_fma(otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ, dest, ((FloatTransformImpl) dest).data, 1.0f / sd[7], 1.0f / sd[8], 1.0f / sd[9], _t0, _t1, _t2, 2.0f * java.lang.Math.fma(sd[3], _t0, -(sd[5] * _t1)), 2.0f * java.lang.Math.fma(sd[4], _t1, -(sd[3] * _t2)), 2.0f * java.lang.Math.fma(sd[5], _t2, -(sd[4] * _t0)), sd[3], sd[4], sd[5], sd[6]);
    }

    /**
     * Find the translation-rotation-scale transformation {@code D} that satisfies
     * {@code this * D = other} and store the result in {@code dest}.
     * <p>
     * The product of this transform and the result is the operand for every non-zero scale of this
     * transform. A transform carries no shear, so under a non-uniform scale that product is not the
     * composition of the two (applying the result to a point and then this transform is the same as
     * applying the operand only for a uniform scale), and the result is not
     * {@code this.invert().mul(...)} of the operand: the product is not associative there.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length; each component of the
     * scale of this transform must be non-zero.
     *
     * @param other the target transform, reached by composing this transform with the result
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform difference(FloatTransformR other, @Mutated DoubleTransform dest) {
        float[] otherData = ((FloatTransformImpl) other).data;
        return difference(otherData[0], otherData[1], otherData[2], otherData[3], otherData[4], otherData[5], otherData[6], otherData[7], otherData[8], otherData[9], dest);
    }

    /**
     * Find the translation-rotation-scale transformation {@code D} that satisfies
     * {@code this * D = (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * and store the result in {@code dest}.
     * <p>
     * The product of this transform and the result is the operand for every non-zero scale of this
     * transform. A transform carries no shear, so under a non-uniform scale that product is not the
     * composition of the two (applying the result to a point and then this transform is the same as
     * applying the operand only for a uniform scale), and the result is not
     * {@code this.invert().mul(...)} of the operand: the product is not associative there.
     * <p>
     * Valid input: the rotation of this transform must have unit length; each component of the
     * scale of this transform must be non-zero.
     *
     * @param otherTX the {@code tX} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherTY the {@code tY} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherTZ the {@code tZ} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRX the {@code rX} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRY the {@code rY} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRZ the {@code rZ} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRW the {@code rW} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherSX the {@code sX} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherSY the {@code sY} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherSZ the {@code sZ} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param dest the destination
     * @return dest
     */
    public FloatTransform difference(float otherTX, float otherTY, float otherTZ, float otherRX, float otherRY, float otherRZ, float otherRW, float otherSX, float otherSY, float otherSZ, @Mutated FloatTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return difference_mulAdd(otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ, dest);
        float[] sd = this.data;
        float _t0 = otherTZ - sd[2];
        float _t1 = otherTX - sd[0];
        float _t2 = otherTY - sd[1];
        return difference_s3157bc99_1_fma(otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ, dest, ((FloatTransformImpl) dest).data, 1.0f / sd[7], 1.0f / sd[8], 1.0f / sd[9], _t0, _t1, _t2, 2.0f * java.lang.Math.fma(sd[3], _t0, -(sd[5] * _t1)), 2.0f * java.lang.Math.fma(sd[4], _t1, -(sd[3] * _t2)), 2.0f * java.lang.Math.fma(sd[5], _t2, -(sd[4] * _t0)), sd[3], sd[4], sd[5], sd[6]);
    }

    /** {@code difference} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatTransform difference_mulAdd(float otherTX, float otherTY, float otherTZ, float otherRX, float otherRY, float otherRZ, float otherRW, float otherSX, float otherSY, float otherSZ, @Mutated FloatTransform dest) {
        float[] sd = this.data;
        float _t0 = otherTZ - sd[2];
        float _t1 = otherTX - sd[0];
        float _t2 = otherTY - sd[1];
        return difference_s3157bc99_1_mulAdd(otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ, dest, ((FloatTransformImpl) dest).data, 1.0f / sd[7], 1.0f / sd[8], 1.0f / sd[9], _t0, _t1, _t2, 2.0f * (sd[3] * _t0 - sd[5] * _t1), 2.0f * (sd[4] * _t1 - sd[3] * _t2), 2.0f * (sd[5] * _t2 - sd[4] * _t0), sd[3], sd[4], sd[5], sd[6]);
    }

    /** Piece 2 of {@code difference}, split to fit the inline budget; reached only through it. */
    private FloatTransform difference_s3157bc99_1_fma(float otherRX, float otherRY, float otherRZ, float otherRW, float otherSX, float otherSY, float otherSZ, FloatTransform dest, float[] dd, float _rcp0, float _rcp1, float _rcp2, float _t0, float _t1, float _t2, float _t12, float _t13, float _t14, float _rd0, float _rd1, float _rd2, float _rd3) {
        dd[0] = java.lang.Math.fma(_rd2, _t12, java.lang.Math.fma(-_rd1, _t13, java.lang.Math.fma(_rd3, _t14, _t1))) * _rcp0;
        dd[1] = java.lang.Math.fma(_rd0, _t13, java.lang.Math.fma(-_rd2, _t14, java.lang.Math.fma(_rd3, _t12, _t2))) * _rcp1;
        dd[2] = java.lang.Math.fma(_rd1, _t14, java.lang.Math.fma(-_rd0, _t12, java.lang.Math.fma(_rd3, _t13, _t0))) * _rcp2;
        dd[3] = java.lang.Math.fma(otherRX, _rd3, otherRW * -_rd0) + java.lang.Math.fma(otherRY, _rd2, otherRZ * -_rd1);
        dd[4] = java.lang.Math.fma(otherRY, _rd3, otherRW * -_rd1) + java.lang.Math.fma(otherRZ, _rd0, otherRX * -_rd2);
        dd[5] = java.lang.Math.fma(otherRX, _rd1, otherRY * -_rd0) + java.lang.Math.fma(otherRZ, _rd3, otherRW * -_rd2);
        dd[6] = java.lang.Math.fma(otherRX, _rd0, otherRW * _rd3) - java.lang.Math.fma(otherRZ, -_rd2, otherRY * -_rd1);
        dd[7] = otherSX * _rcp0;
        dd[8] = otherSY * _rcp1;
        dd[9] = otherSZ * _rcp2;
        return dest;
    }

    /** Piece 2 of {@code difference}, split to fit the inline budget; reached only through it. */
    private FloatTransform difference_s3157bc99_1_mulAdd(float otherRX, float otherRY, float otherRZ, float otherRW, float otherSX, float otherSY, float otherSZ, FloatTransform dest, float[] dd, float _rcp0, float _rcp1, float _rcp2, float _t0, float _t1, float _t2, float _t12, float _t13, float _t14, float _rd0, float _rd1, float _rd2, float _rd3) {
        dd[0] = (_rd2 * _t12 + (_rd3 * _t14 + _t1 - _rd1 * _t13)) * _rcp0;
        dd[1] = (_rd0 * _t13 + (_rd3 * _t12 + _t2 - _rd2 * _t14)) * _rcp1;
        dd[2] = (_rd1 * _t14 + (_rd3 * _t13 + _t0 - _rd0 * _t12)) * _rcp2;
        dd[3] = otherRX * _rd3 - otherRW * _rd0 + (otherRY * _rd2 - otherRZ * _rd1);
        dd[4] = otherRY * _rd3 - otherRW * _rd1 + (otherRZ * _rd0 - otherRX * _rd2);
        dd[5] = otherRX * _rd1 - otherRY * _rd0 + (otherRZ * _rd3 - otherRW * _rd2);
        dd[6] = otherRX * _rd0 + otherRW * _rd3 - (otherRZ * -_rd2 - otherRY * _rd1);
        dd[7] = otherSX * _rcp0;
        dd[8] = otherSY * _rcp1;
        dd[9] = otherSZ * _rcp2;
        return dest;
    }

    /**
     * Find the translation-rotation-scale transformation {@code D} that satisfies
     * {@code this * D = (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * and store the result in {@code dest}.
     * <p>
     * The product of this transform and the result is the operand for every non-zero scale of this
     * transform. A transform carries no shear, so under a non-uniform scale that product is not the
     * composition of the two (applying the result to a point and then this transform is the same as
     * applying the operand only for a uniform scale), and the result is not
     * {@code this.invert().mul(...)} of the operand: the product is not associative there.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length; each component of the
     * scale of this transform must be non-zero.
     *
     * @param otherTX the {@code tX} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherTY the {@code tY} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherTZ the {@code tZ} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRX the {@code rX} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRY the {@code rY} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRZ the {@code rZ} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherRW the {@code rW} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherSX the {@code sX} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherSY the {@code sY} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param otherSZ the {@code sZ} component of the transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ)}
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform difference(float otherTX, float otherTY, float otherTZ, float otherRX, float otherRY, float otherRZ, float otherRW, float otherSX, float otherSY, float otherSZ, @Mutated DoubleTransform dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            float[] sd = this.data;
            float _t0 = otherTZ - sd[2];
            float _t1 = otherTX - sd[0];
            float _t2 = otherTY - sd[1];
            return difference_s2880de78_1_fma(otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ, dest, sd, ((DoubleTransformImpl) dest).data, 1.0f / sd[7], 1.0f / sd[8], 1.0f / sd[9], _t0, _t1, _t2, 2.0f * java.lang.Math.fma(sd[3], _t0, -(sd[5] * _t1)), 2.0f * java.lang.Math.fma(sd[4], _t1, -(sd[3] * _t2)), 2.0f * java.lang.Math.fma(sd[5], _t2, -(sd[4] * _t0)));
        } else {
            float[] sd = this.data;
            float _t0 = otherTZ - sd[2];
            float _t1 = otherTX - sd[0];
            float _t2 = otherTY - sd[1];
            return difference_s2880de78_1_mulAdd(otherRX, otherRY, otherRZ, otherRW, otherSX, otherSY, otherSZ, dest, sd, ((DoubleTransformImpl) dest).data, 1.0f / sd[7], 1.0f / sd[8], 1.0f / sd[9], _t0, _t1, _t2, 2.0f * (sd[3] * _t0 - sd[5] * _t1), 2.0f * (sd[4] * _t1 - sd[3] * _t2), 2.0f * (sd[5] * _t2 - sd[4] * _t0));
        }
    }

    /** Piece 2 of {@code difference}, split to fit the inline budget; reached only through it. */
    private DoubleTransform difference_s2880de78_1_fma(float otherRX, float otherRY, float otherRZ, float otherRW, float otherSX, float otherSY, float otherSZ, DoubleTransform dest, float[] sd, double[] dd, float _rcp0, float _rcp1, float _rcp2, float _t0, float _t1, float _t2, float _t12, float _t13, float _t14) {
        dd[0] = java.lang.Math.fma(sd[5], _t12, java.lang.Math.fma(-sd[4], _t13, java.lang.Math.fma(sd[6], _t14, _t1))) * _rcp0;
        dd[1] = java.lang.Math.fma(sd[3], _t13, java.lang.Math.fma(-sd[5], _t14, java.lang.Math.fma(sd[6], _t12, _t2))) * _rcp1;
        dd[2] = java.lang.Math.fma(sd[4], _t14, java.lang.Math.fma(-sd[3], _t12, java.lang.Math.fma(sd[6], _t13, _t0))) * _rcp2;
        dd[3] = java.lang.Math.fma(otherRX, sd[6], otherRW * -sd[3]) + java.lang.Math.fma(otherRY, sd[5], otherRZ * -sd[4]);
        dd[4] = java.lang.Math.fma(otherRY, sd[6], otherRW * -sd[4]) + java.lang.Math.fma(otherRZ, sd[3], otherRX * -sd[5]);
        dd[5] = java.lang.Math.fma(otherRX, sd[4], otherRY * -sd[3]) + java.lang.Math.fma(otherRZ, sd[6], otherRW * -sd[5]);
        dd[6] = java.lang.Math.fma(otherRX, sd[3], otherRW * sd[6]) - java.lang.Math.fma(otherRZ, -sd[5], otherRY * -sd[4]);
        dd[7] = otherSX * _rcp0;
        dd[8] = otherSY * _rcp1;
        dd[9] = otherSZ * _rcp2;
        return dest;
    }

    /** Piece 2 of {@code difference}, split to fit the inline budget; reached only through it. */
    private DoubleTransform difference_s2880de78_1_mulAdd(float otherRX, float otherRY, float otherRZ, float otherRW, float otherSX, float otherSY, float otherSZ, DoubleTransform dest, float[] sd, double[] dd, float _rcp0, float _rcp1, float _rcp2, float _t0, float _t1, float _t2, float _t12, float _t13, float _t14) {
        dd[0] = (sd[5] * _t12 + (sd[6] * _t14 + _t1 - sd[4] * _t13)) * _rcp0;
        dd[1] = (sd[3] * _t13 + (sd[6] * _t12 + _t2 - sd[5] * _t14)) * _rcp1;
        dd[2] = (sd[4] * _t14 + (sd[6] * _t13 + _t0 - sd[3] * _t12)) * _rcp2;
        dd[3] = otherRX * sd[6] - otherRW * sd[3] + (otherRY * sd[5] - otherRZ * sd[4]);
        dd[4] = otherRY * sd[6] - otherRW * sd[4] + (otherRZ * sd[3] - otherRX * sd[5]);
        dd[5] = otherRX * sd[4] - otherRY * sd[3] + (otherRZ * sd[6] - otherRW * sd[5]);
        dd[6] = otherRX * sd[3] + otherRW * sd[6] - (otherRZ * -sd[5] - otherRY * sd[4]);
        dd[7] = otherSX * _rcp0;
        dd[8] = otherSY * _rcp1;
        dd[9] = otherSZ * _rcp2;
        return dest;
    }

    /**
     * Invert this transform within its shear-free translation-rotation-scale form
     * ({@code inverse.mul(this)} is the identity) and store the result in {@code dest}.
     * <p>
     * The result is the exact pointwise inverse only for a rigid or uniformly scaled transform:
     * under non-uniform scale, undoing {@code transformPosition} needs a shear that this type
     * cannot hold, so {@code this.mul(inverse)} is not the identity and the inverse does not map
     * transformed points back. {@code transformPositionInverse} and {@code transformVectorInverse}
     * do that exactly for any scale. A zero scale component has no inverse: the corresponding
     * inverse scale is infinite (with the sign of the zero) and the inverse translation is not
     * finite.
     * <p>
     * Valid input: the rotation of this transform must have unit length; each component of the
     * scale of this transform must be non-zero.
     *
     * @param dest the destination
     * @return dest
     */
    public FloatTransform invert(@Mutated FloatTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return invert_mulAdd(dest);
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _rcp0 = 1.0f / sd[7];
        float _sp0 = sd[0] * _rcp0;
        float _rcp1 = 1.0f / sd[9];
        float _sp1 = sd[2] * _rcp1;
        float _rcp2 = 1.0f / sd[8];
        float _sp2 = sd[1] * _rcp2;
        float _t0 = -sd[4];
        float _t1 = -sd[5];
        float _t2 = -sd[3];
        float _t18 = 2.0f * java.lang.Math.fma(_sp0, sd[5], -(_sp1 * sd[3]));
        float _t19 = 2.0f * java.lang.Math.fma(_sp2, sd[3], -(_sp0 * sd[4]));
        float _t20 = 2.0f * java.lang.Math.fma(_sp1, sd[4], -(_sp2 * sd[5]));
        float _rd0 = sd[6];
        dd[0] = java.lang.Math.fma(sd[5], _t18, java.lang.Math.fma(_t0, _t19, java.lang.Math.fma(_rd0, _t20, -_sp0)));
        dd[1] = java.lang.Math.fma(sd[3], _t19, java.lang.Math.fma(_t1, _t20, java.lang.Math.fma(_rd0, _t18, -_sp2)));
        dd[2] = java.lang.Math.fma(sd[4], _t20, java.lang.Math.fma(_t2, _t18, java.lang.Math.fma(_rd0, _t19, -_sp1)));
        dd[3] = _t2;
        dd[4] = _t0;
        dd[5] = _t1;
        dd[6] = _rd0;
        dd[7] = _rcp0;
        dd[8] = _rcp2;
        dd[9] = _rcp1;
        return dest;
    }

    /** {@code invert} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatTransform invert_mulAdd(@Mutated FloatTransform dest) {
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _rcp0 = 1.0f / sd[7];
        float _sp0 = sd[0] * _rcp0;
        float _rcp1 = 1.0f / sd[9];
        float _sp1 = sd[2] * _rcp1;
        float _rcp2 = 1.0f / sd[8];
        float _sp2 = sd[1] * _rcp2;
        float _t0 = -sd[4];
        float _t1 = -sd[5];
        float _t2 = -sd[3];
        float _t18 = 2.0f * (_sp0 * sd[5] - _sp1 * sd[3]);
        float _t19 = 2.0f * (_sp2 * sd[3] - _sp0 * sd[4]);
        float _t20 = 2.0f * (_sp1 * sd[4] - _sp2 * sd[5]);
        float _rd0 = sd[6];
        dd[0] = sd[5] * _t18 + (_t0 * _t19 + (_rd0 * _t20 - _sp0));
        dd[1] = sd[3] * _t19 + (_t1 * _t20 + (_rd0 * _t18 - _sp2));
        dd[2] = sd[4] * _t20 + (_t2 * _t18 + (_rd0 * _t19 - _sp1));
        dd[3] = _t2;
        dd[4] = _t0;
        dd[5] = _t1;
        dd[6] = _rd0;
        dd[7] = _rcp0;
        dd[8] = _rcp2;
        dd[9] = _rcp1;
        return dest;
    }

    /**
     * Invert this transform within its shear-free translation-rotation-scale form
     * ({@code inverse.mul(this)} is the identity) and store the result in {@code dest}.
     * <p>
     * The result is the exact pointwise inverse only for a rigid or uniformly scaled transform:
     * under non-uniform scale, undoing {@code transformPosition} needs a shear that this type
     * cannot hold, so {@code this.mul(inverse)} is not the identity and the inverse does not map
     * transformed points back. {@code transformPositionInverse} and {@code transformVectorInverse}
     * do that exactly for any scale. A zero scale component has no inverse: the corresponding
     * inverse scale is infinite (with the sign of the zero) and the inverse translation is not
     * finite.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length; each component of the
     * scale of this transform must be non-zero.
     *
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform invert(@Mutated DoubleTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return invert_mulAdd(dest);
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _rcp0 = 1.0f / sd[7];
        float _sp0 = sd[0] * _rcp0;
        float _rcp1 = 1.0f / sd[9];
        float _sp1 = sd[2] * _rcp1;
        float _rcp2 = 1.0f / sd[8];
        float _sp2 = sd[1] * _rcp2;
        float _t0 = -sd[4];
        float _t1 = -sd[5];
        float _t2 = -sd[3];
        float _t18 = 2.0f * java.lang.Math.fma(_sp0, sd[5], -(_sp1 * sd[3]));
        float _t19 = 2.0f * java.lang.Math.fma(_sp2, sd[3], -(_sp0 * sd[4]));
        float _t20 = 2.0f * java.lang.Math.fma(_sp1, sd[4], -(_sp2 * sd[5]));
        dd[0] = java.lang.Math.fma(sd[5], _t18, java.lang.Math.fma(_t0, _t19, java.lang.Math.fma(sd[6], _t20, -_sp0)));
        dd[1] = java.lang.Math.fma(sd[3], _t19, java.lang.Math.fma(_t1, _t20, java.lang.Math.fma(sd[6], _t18, -_sp2)));
        dd[2] = java.lang.Math.fma(sd[4], _t20, java.lang.Math.fma(_t2, _t18, java.lang.Math.fma(sd[6], _t19, -_sp1)));
        dd[3] = _t2;
        dd[4] = _t0;
        dd[5] = _t1;
        dd[6] = sd[6];
        dd[7] = _rcp0;
        dd[8] = _rcp2;
        dd[9] = _rcp1;
        return dest;
    }

    /** {@code invert} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleTransform invert_mulAdd(@Mutated DoubleTransform dest) {
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _rcp0 = 1.0f / sd[7];
        float _sp0 = sd[0] * _rcp0;
        float _rcp1 = 1.0f / sd[9];
        float _sp1 = sd[2] * _rcp1;
        float _rcp2 = 1.0f / sd[8];
        float _sp2 = sd[1] * _rcp2;
        float _t0 = -sd[4];
        float _t1 = -sd[5];
        float _t2 = -sd[3];
        float _t18 = 2.0f * (_sp0 * sd[5] - _sp1 * sd[3]);
        float _t19 = 2.0f * (_sp2 * sd[3] - _sp0 * sd[4]);
        float _t20 = 2.0f * (_sp1 * sd[4] - _sp2 * sd[5]);
        dd[0] = sd[5] * _t18 + (_t0 * _t19 + (sd[6] * _t20 - _sp0));
        dd[1] = sd[3] * _t19 + (_t1 * _t20 + (sd[6] * _t18 - _sp2));
        dd[2] = sd[4] * _t20 + (_t2 * _t18 + (sd[6] * _t19 - _sp1));
        dd[3] = _t2;
        dd[4] = _t0;
        dd[5] = _t1;
        dd[6] = sd[6];
        dd[7] = _rcp0;
        dd[8] = _rcp2;
        dd[9] = _rcp1;
        return dest;
    }

    /**
     * Normalize this transform so that its rotation part has unit length, leaving its translation
     * and scale unchanged (a zero-length rotation yields the zero quaternion), and store the result
     * in {@code dest}.
     * <p>
     * Valid input: nonzero magnitudes must lie between {@code 1e-19} and {@code 5e18}.
     *
     * @param dest the destination
     * @return dest
     */
    public FloatTransform normalize(@Mutated FloatTransform dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            float[] sd = this.data;
            float[] dd = ((FloatTransformImpl) dest).data;
            float _t3 = java.lang.Math.fma(sd[6], sd[6], java.lang.Math.fma(sd[5], sd[5], java.lang.Math.fma(sd[3], sd[3], sd[4] * sd[4])));
            float _t5 = _t3 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t3) : 0.0f;
            dd[0] = sd[0];
            dd[1] = sd[1];
            dd[2] = sd[2];
            dd[3] = sd[3] * _t5;
            dd[4] = sd[4] * _t5;
            dd[5] = sd[5] * _t5;
            dd[6] = sd[6] * _t5;
            dd[7] = sd[7];
            dd[8] = sd[8];
            dd[9] = sd[9];
            return dest;
        } else {
            float[] sd = this.data;
            float[] dd = ((FloatTransformImpl) dest).data;
            float _t3 = sd[6] * sd[6] + (sd[5] * sd[5] + (sd[3] * sd[3] + sd[4] * sd[4]));
            float _t5 = _t3 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t3) : 0.0f;
            dd[0] = sd[0];
            dd[1] = sd[1];
            dd[2] = sd[2];
            dd[3] = sd[3] * _t5;
            dd[4] = sd[4] * _t5;
            dd[5] = sd[5] * _t5;
            dd[6] = sd[6] * _t5;
            dd[7] = sd[7];
            dd[8] = sd[8];
            dd[9] = sd[9];
            return dest;
        }
    }

    /**
     * Normalize this transform so that its rotation part has unit length, leaving its translation
     * and scale unchanged (a zero-length rotation yields the zero quaternion), and store the result
     * in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: nonzero magnitudes must lie between {@code 1e-19} and {@code 5e18}.
     *
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform normalize(@Mutated DoubleTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return normalize_mulAdd(dest);
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _t3 = java.lang.Math.fma(sd[6], sd[6], java.lang.Math.fma(sd[5], sd[5], java.lang.Math.fma(sd[3], sd[3], sd[4] * sd[4])));
        float _t5 = _t3 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t3) : 0.0f;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = sd[3] * _t5;
        dd[4] = sd[4] * _t5;
        dd[5] = sd[5] * _t5;
        dd[6] = sd[6] * _t5;
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /** {@code normalize} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleTransform normalize_mulAdd(@Mutated DoubleTransform dest) {
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _t3 = sd[6] * sd[6] + (sd[5] * sd[5] + (sd[3] * sd[3] + sd[4] * sd[4]));
        float _t5 = _t3 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t3) : 0.0f;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = sd[3] * _t5;
        dd[4] = sd[4] * _t5;
        dd[5] = sd[5] * _t5;
        dd[6] = sd[6] * _t5;
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Get the Euler angles in radians of this transform for rotations about the X, Y and Z axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rx * Ry * Rz}, so a vector is rotated about the fixed Z axis first, then Y,
     * then X) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationXYZ(e.x(), e.y(), e.z())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Float3 getEulerAnglesXYZ(@Mutated Float3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesXYZ_mulAdd(dest);
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[4] * sd[6];
        float _t6 = java.lang.Math.fma(-sd[3], sd[3], 0.5f);
        float _t7 = java.lang.Math.fma(sd[3], sd[6], _t4);
        float _t8 = java.lang.Math.fma(sd[3], sd[6], -_t4);
        float _t9 = java.lang.Math.fma(-sd[4], sd[4], _t6);
        float _t10 = java.lang.Math.fma(-sd[5], sd[5], _t6);
        float _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 5.684342E-14f) {
            dd[0] = Math.atan2(_t7, _t10);
            dd[2] = 0.0f;
        } else {
            dd[0] = Math.atan2(_t8, _t9);
            dd[2] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[3], sd[4], sd[5] * sd[6]), _t9, java.lang.Math.fma(sd[3], sd[5], -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
        }
        dd[1] = Math.atan2(java.lang.Math.fma(sd[3], sd[5], _t5), (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 getEulerAnglesXYZ_mulAdd(@Mutated Float3 dest) {
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[4] * sd[6];
        float _t6 = 0.5f - sd[3] * sd[3];
        float _t7 = sd[3] * sd[6] + _t4;
        float _t8 = sd[3] * sd[6] - _t4;
        float _t9 = _t6 - sd[4] * sd[4];
        float _t10 = _t6 - sd[5] * sd[5];
        float _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 5.684342E-14f) {
            dd[0] = Math.atan2(_t7, _t10);
            dd[2] = 0.0f;
        } else {
            dd[0] = Math.atan2(_t8, _t9);
            dd[2] = Math.atan2((sd[3] * sd[4] + sd[5] * sd[6]) * _t9 + (sd[3] * sd[5] - _t5) * _t8, _t7 * _t8 + _t9 * _t10);
        }
        dd[1] = Math.atan2(sd[3] * sd[5] + _t5, (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the Euler angles in radians of this transform for rotations about the X, Y and Z axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rx * Ry * Rz}, so a vector is rotated about the fixed Z axis first, then Y,
     * then X) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationXYZ(e.x(), e.y(), e.z())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesXYZ(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesXYZ_mulAdd(dest);
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[4] * sd[6];
        float _t6 = java.lang.Math.fma(-sd[3], sd[3], 0.5f);
        float _t7 = java.lang.Math.fma(sd[3], sd[6], _t4);
        float _t8 = java.lang.Math.fma(sd[3], sd[6], -_t4);
        float _t9 = java.lang.Math.fma(-sd[4], sd[4], _t6);
        float _t10 = java.lang.Math.fma(-sd[5], sd[5], _t6);
        float _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 5.684342E-14f) {
            dd[0] = Math.atan2(_t7, _t10);
            dd[2] = 0.0f;
        } else {
            dd[0] = Math.atan2(_t8, _t9);
            dd[2] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[3], sd[4], sd[5] * sd[6]), _t9, java.lang.Math.fma(sd[3], sd[5], -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
        }
        dd[1] = Math.atan2(java.lang.Math.fma(sd[3], sd[5], _t5), (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesXYZ_mulAdd(@Mutated Double3 dest) {
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[4] * sd[6];
        float _t6 = 0.5f - sd[3] * sd[3];
        float _t7 = sd[3] * sd[6] + _t4;
        float _t8 = sd[3] * sd[6] - _t4;
        float _t9 = _t6 - sd[4] * sd[4];
        float _t10 = _t6 - sd[5] * sd[5];
        float _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 5.684342E-14f) {
            dd[0] = Math.atan2(_t7, _t10);
            dd[2] = 0.0f;
        } else {
            dd[0] = Math.atan2(_t8, _t9);
            dd[2] = Math.atan2((sd[3] * sd[4] + sd[5] * sd[6]) * _t9 + (sd[3] * sd[5] - _t5) * _t8, _t7 * _t8 + _t9 * _t10);
        }
        dd[1] = Math.atan2(sd[3] * sd[5] + _t5, (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the Euler angles in radians of this transform for rotations about the X, Y and Z axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rx * Ry * Rz}, so a vector is rotated about the fixed Z axis first, then Y,
     * then X) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationXYZ(e.x(), e.y(), e.z())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: the rotation of this transform must have unit length; {@code epsilon} must lie
     * in {@code [0, 1)}.
     *
     * @param epsilon the gimbal-lock tolerance: the rotation counts as locked when the squared
     *        cosine of the middle angle is at most {@code epsilon} times the sum of the squares it
     *        is formed from (the first angle then carries the coupled rotation and the last is 0);
     *        the overload without it uses {@code 2^-42}
     * @param dest the destination
     * @return dest
     */
    public Float3 getEulerAnglesXYZ(float epsilon, @Mutated Float3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesXYZ_mulAdd(epsilon, dest);
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[4] * sd[6];
        float _t6 = java.lang.Math.fma(-sd[3], sd[3], 0.5f);
        float _t7 = java.lang.Math.fma(sd[3], sd[6], _t4);
        float _t8 = java.lang.Math.fma(sd[3], sd[6], -_t4);
        float _t9 = java.lang.Math.fma(-sd[4], sd[4], _t6);
        float _t10 = java.lang.Math.fma(-sd[5], sd[5], _t6);
        float _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 0.25f * epsilon) {
            dd[0] = Math.atan2(_t7, _t10);
            dd[2] = 0.0f;
        } else {
            dd[0] = Math.atan2(_t8, _t9);
            dd[2] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[3], sd[4], sd[5] * sd[6]), _t9, java.lang.Math.fma(sd[3], sd[5], -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
        }
        dd[1] = Math.atan2(java.lang.Math.fma(sd[3], sd[5], _t5), (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 getEulerAnglesXYZ_mulAdd(float epsilon, @Mutated Float3 dest) {
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[4] * sd[6];
        float _t6 = 0.5f - sd[3] * sd[3];
        float _t7 = sd[3] * sd[6] + _t4;
        float _t8 = sd[3] * sd[6] - _t4;
        float _t9 = _t6 - sd[4] * sd[4];
        float _t10 = _t6 - sd[5] * sd[5];
        float _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 0.25f * epsilon) {
            dd[0] = Math.atan2(_t7, _t10);
            dd[2] = 0.0f;
        } else {
            dd[0] = Math.atan2(_t8, _t9);
            dd[2] = Math.atan2((sd[3] * sd[4] + sd[5] * sd[6]) * _t9 + (sd[3] * sd[5] - _t5) * _t8, _t7 * _t8 + _t9 * _t10);
        }
        dd[1] = Math.atan2(sd[3] * sd[5] + _t5, (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the Euler angles in radians of this transform for rotations about the X, Y and Z axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rx * Ry * Rz}, so a vector is rotated about the fixed Z axis first, then Y,
     * then X) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationXYZ(e.x(), e.y(), e.z())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length; {@code epsilon} must lie
     * in {@code [0, 1)}.
     *
     * @param epsilon the gimbal-lock tolerance: the rotation counts as locked when the squared
     *        cosine of the middle angle is at most {@code epsilon} times the sum of the squares it
     *        is formed from (the first angle then carries the coupled rotation and the last is 0);
     *        the overload without it uses {@code 2^-42}
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesXYZ(float epsilon, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesXYZ_mulAdd(epsilon, dest);
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[4] * sd[6];
        float _t6 = java.lang.Math.fma(-sd[3], sd[3], 0.5f);
        float _t7 = java.lang.Math.fma(sd[3], sd[6], _t4);
        float _t8 = java.lang.Math.fma(sd[3], sd[6], -_t4);
        float _t9 = java.lang.Math.fma(-sd[4], sd[4], _t6);
        float _t10 = java.lang.Math.fma(-sd[5], sd[5], _t6);
        float _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 0.25f * epsilon) {
            dd[0] = Math.atan2(_t7, _t10);
            dd[2] = 0.0f;
        } else {
            dd[0] = Math.atan2(_t8, _t9);
            dd[2] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[3], sd[4], sd[5] * sd[6]), _t9, java.lang.Math.fma(sd[3], sd[5], -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
        }
        dd[1] = Math.atan2(java.lang.Math.fma(sd[3], sd[5], _t5), (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesXYZ_mulAdd(float epsilon, @Mutated Double3 dest) {
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[4] * sd[6];
        float _t6 = 0.5f - sd[3] * sd[3];
        float _t7 = sd[3] * sd[6] + _t4;
        float _t8 = sd[3] * sd[6] - _t4;
        float _t9 = _t6 - sd[4] * sd[4];
        float _t10 = _t6 - sd[5] * sd[5];
        float _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 0.25f * epsilon) {
            dd[0] = Math.atan2(_t7, _t10);
            dd[2] = 0.0f;
        } else {
            dd[0] = Math.atan2(_t8, _t9);
            dd[2] = Math.atan2((sd[3] * sd[4] + sd[5] * sd[6]) * _t9 + (sd[3] * sd[5] - _t5) * _t8, _t7 * _t8 + _t9 * _t10);
        }
        dd[1] = Math.atan2(sd[3] * sd[5] + _t5, (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the Euler angles in radians of this transform for rotations about the X, Z and Y axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rx * Rz * Ry}, so a vector is rotated about the fixed Y axis first, then Z,
     * then X) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationXZY(e.x(), e.z(), e.y())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Float3 getEulerAnglesXZY(@Mutated Float3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesXZY_mulAdd(dest);
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t1 = -sd[3];
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[5] * sd[6];
        float _t6 = java.lang.Math.fma(_t1, sd[3], 0.5f);
        float _t7 = java.lang.Math.fma(sd[3], sd[6], _t4);
        float _t8 = java.lang.Math.fma(sd[3], sd[6], -_t4);
        float _t9 = java.lang.Math.fma(-sd[5], sd[5], _t6);
        float _t10 = java.lang.Math.fma(-sd[4], sd[4], _t6);
        float _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 5.684342E-14f) {
            dd[0] = Math.atan2(_t8, _t10);
            dd[1] = 0.0f;
        } else {
            dd[0] = Math.atan2(_t7, _t9);
            dd[1] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[3], sd[4], _t5), _t7, _t9 * java.lang.Math.fma(-sd[3], sd[5], sd[4] * sd[6])), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
        }
        dd[2] = Math.atan2(java.lang.Math.fma(_t1, sd[4], _t5), (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 getEulerAnglesXZY_mulAdd(@Mutated Float3 dest) {
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t1 = -sd[3];
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[5] * sd[6];
        float _t6 = _t1 * sd[3] + 0.5f;
        float _t7 = sd[3] * sd[6] + _t4;
        float _t8 = sd[3] * sd[6] - _t4;
        float _t9 = _t6 - sd[5] * sd[5];
        float _t10 = _t6 - sd[4] * sd[4];
        float _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 5.684342E-14f) {
            dd[0] = Math.atan2(_t8, _t10);
            dd[1] = 0.0f;
        } else {
            dd[0] = Math.atan2(_t7, _t9);
            dd[1] = Math.atan2((sd[3] * sd[4] + _t5) * _t7 + _t9 * (sd[4] * sd[6] - sd[3] * sd[5]), _t7 * _t8 + _t10 * _t9);
        }
        dd[2] = Math.atan2(_t1 * sd[4] + _t5, (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the Euler angles in radians of this transform for rotations about the X, Z and Y axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rx * Rz * Ry}, so a vector is rotated about the fixed Y axis first, then Z,
     * then X) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationXZY(e.x(), e.z(), e.y())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesXZY(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesXZY_mulAdd(dest);
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t1 = -sd[3];
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[5] * sd[6];
        float _t6 = java.lang.Math.fma(_t1, sd[3], 0.5f);
        float _t7 = java.lang.Math.fma(sd[3], sd[6], _t4);
        float _t8 = java.lang.Math.fma(sd[3], sd[6], -_t4);
        float _t9 = java.lang.Math.fma(-sd[5], sd[5], _t6);
        float _t10 = java.lang.Math.fma(-sd[4], sd[4], _t6);
        float _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 5.684342E-14f) {
            dd[0] = Math.atan2(_t8, _t10);
            dd[1] = 0.0f;
        } else {
            dd[0] = Math.atan2(_t7, _t9);
            dd[1] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[3], sd[4], _t5), _t7, _t9 * java.lang.Math.fma(-sd[3], sd[5], sd[4] * sd[6])), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
        }
        dd[2] = Math.atan2(java.lang.Math.fma(_t1, sd[4], _t5), (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesXZY_mulAdd(@Mutated Double3 dest) {
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t1 = -sd[3];
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[5] * sd[6];
        float _t6 = _t1 * sd[3] + 0.5f;
        float _t7 = sd[3] * sd[6] + _t4;
        float _t8 = sd[3] * sd[6] - _t4;
        float _t9 = _t6 - sd[5] * sd[5];
        float _t10 = _t6 - sd[4] * sd[4];
        float _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 5.684342E-14f) {
            dd[0] = Math.atan2(_t8, _t10);
            dd[1] = 0.0f;
        } else {
            dd[0] = Math.atan2(_t7, _t9);
            dd[1] = Math.atan2((sd[3] * sd[4] + _t5) * _t7 + _t9 * (sd[4] * sd[6] - sd[3] * sd[5]), _t7 * _t8 + _t10 * _t9);
        }
        dd[2] = Math.atan2(_t1 * sd[4] + _t5, (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the Euler angles in radians of this transform for rotations about the X, Z and Y axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rx * Rz * Ry}, so a vector is rotated about the fixed Y axis first, then Z,
     * then X) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationXZY(e.x(), e.z(), e.y())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: the rotation of this transform must have unit length; {@code epsilon} must lie
     * in {@code [0, 1)}.
     *
     * @param epsilon the gimbal-lock tolerance: the rotation counts as locked when the squared
     *        cosine of the middle angle is at most {@code epsilon} times the sum of the squares it
     *        is formed from (the first angle then carries the coupled rotation and the last is 0);
     *        the overload without it uses {@code 2^-42}
     * @param dest the destination
     * @return dest
     */
    public Float3 getEulerAnglesXZY(float epsilon, @Mutated Float3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesXZY_mulAdd(epsilon, dest);
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t1 = -sd[3];
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[5] * sd[6];
        float _t6 = java.lang.Math.fma(_t1, sd[3], 0.5f);
        float _t7 = java.lang.Math.fma(sd[3], sd[6], _t4);
        float _t8 = java.lang.Math.fma(sd[3], sd[6], -_t4);
        float _t9 = java.lang.Math.fma(-sd[5], sd[5], _t6);
        float _t10 = java.lang.Math.fma(-sd[4], sd[4], _t6);
        float _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 0.25f * epsilon) {
            dd[0] = Math.atan2(_t8, _t10);
            dd[1] = 0.0f;
        } else {
            dd[0] = Math.atan2(_t7, _t9);
            dd[1] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[3], sd[4], _t5), _t7, _t9 * java.lang.Math.fma(-sd[3], sd[5], sd[4] * sd[6])), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
        }
        dd[2] = Math.atan2(java.lang.Math.fma(_t1, sd[4], _t5), (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 getEulerAnglesXZY_mulAdd(float epsilon, @Mutated Float3 dest) {
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t1 = -sd[3];
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[5] * sd[6];
        float _t6 = _t1 * sd[3] + 0.5f;
        float _t7 = sd[3] * sd[6] + _t4;
        float _t8 = sd[3] * sd[6] - _t4;
        float _t9 = _t6 - sd[5] * sd[5];
        float _t10 = _t6 - sd[4] * sd[4];
        float _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 0.25f * epsilon) {
            dd[0] = Math.atan2(_t8, _t10);
            dd[1] = 0.0f;
        } else {
            dd[0] = Math.atan2(_t7, _t9);
            dd[1] = Math.atan2((sd[3] * sd[4] + _t5) * _t7 + _t9 * (sd[4] * sd[6] - sd[3] * sd[5]), _t7 * _t8 + _t10 * _t9);
        }
        dd[2] = Math.atan2(_t1 * sd[4] + _t5, (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the Euler angles in radians of this transform for rotations about the X, Z and Y axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rx * Rz * Ry}, so a vector is rotated about the fixed Y axis first, then Z,
     * then X) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationXZY(e.x(), e.z(), e.y())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length; {@code epsilon} must lie
     * in {@code [0, 1)}.
     *
     * @param epsilon the gimbal-lock tolerance: the rotation counts as locked when the squared
     *        cosine of the middle angle is at most {@code epsilon} times the sum of the squares it
     *        is formed from (the first angle then carries the coupled rotation and the last is 0);
     *        the overload without it uses {@code 2^-42}
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesXZY(float epsilon, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesXZY_mulAdd(epsilon, dest);
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t1 = -sd[3];
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[5] * sd[6];
        float _t6 = java.lang.Math.fma(_t1, sd[3], 0.5f);
        float _t7 = java.lang.Math.fma(sd[3], sd[6], _t4);
        float _t8 = java.lang.Math.fma(sd[3], sd[6], -_t4);
        float _t9 = java.lang.Math.fma(-sd[5], sd[5], _t6);
        float _t10 = java.lang.Math.fma(-sd[4], sd[4], _t6);
        float _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 0.25f * epsilon) {
            dd[0] = Math.atan2(_t8, _t10);
            dd[1] = 0.0f;
        } else {
            dd[0] = Math.atan2(_t7, _t9);
            dd[1] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[3], sd[4], _t5), _t7, _t9 * java.lang.Math.fma(-sd[3], sd[5], sd[4] * sd[6])), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
        }
        dd[2] = Math.atan2(java.lang.Math.fma(_t1, sd[4], _t5), (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesXZY_mulAdd(float epsilon, @Mutated Double3 dest) {
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t1 = -sd[3];
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[5] * sd[6];
        float _t6 = _t1 * sd[3] + 0.5f;
        float _t7 = sd[3] * sd[6] + _t4;
        float _t8 = sd[3] * sd[6] - _t4;
        float _t9 = _t6 - sd[5] * sd[5];
        float _t10 = _t6 - sd[4] * sd[4];
        float _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 0.25f * epsilon) {
            dd[0] = Math.atan2(_t8, _t10);
            dd[1] = 0.0f;
        } else {
            dd[0] = Math.atan2(_t7, _t9);
            dd[1] = Math.atan2((sd[3] * sd[4] + _t5) * _t7 + _t9 * (sd[4] * sd[6] - sd[3] * sd[5]), _t7 * _t8 + _t10 * _t9);
        }
        dd[2] = Math.atan2(_t1 * sd[4] + _t5, (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the Euler angles in radians of this transform for rotations about the Y, X and Z axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Ry * Rx * Rz}, so a vector is rotated about the fixed Z axis first, then X,
     * then Y) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationYXZ(e.y(), e.x(), e.z())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Float3 getEulerAnglesYXZ(@Mutated Float3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesYXZ_mulAdd(dest);
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t0 = -sd[3];
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[4] * sd[6];
        float _t6 = java.lang.Math.fma(-sd[4], sd[4], 0.5f);
        float _t7 = java.lang.Math.fma(sd[3], sd[5], _t5);
        float _t8 = java.lang.Math.fma(_t0, sd[5], _t5);
        float _t9 = java.lang.Math.fma(_t0, sd[3], _t6);
        float _t10 = java.lang.Math.fma(-sd[5], sd[5], _t6);
        float _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        dd[0] = Math.atan2(java.lang.Math.fma(sd[3], sd[6], -_t4), (float) java.lang.Math.sqrt(_t12));
        if (_t12 <= 5.684342E-14f) {
            dd[1] = Math.atan2(_t8, _t10);
            dd[2] = 0.0f;
        } else {
            dd[1] = Math.atan2(_t7, _t9);
            dd[2] = Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(sd[3], sd[6], _t4), _t9 * java.lang.Math.fma(-sd[3], sd[4], sd[5] * sd[6])), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
        }
        return dest;
    }

    /** {@code getEulerAnglesYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 getEulerAnglesYXZ_mulAdd(@Mutated Float3 dest) {
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t0 = -sd[3];
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[4] * sd[6];
        float _t6 = 0.5f - sd[4] * sd[4];
        float _t7 = sd[3] * sd[5] + _t5;
        float _t8 = _t0 * sd[5] + _t5;
        float _t9 = _t0 * sd[3] + _t6;
        float _t10 = _t6 - sd[5] * sd[5];
        float _t12 = _t7 * _t7 + _t9 * _t9;
        dd[0] = Math.atan2(sd[3] * sd[6] - _t4, (float) java.lang.Math.sqrt(_t12));
        if (_t12 <= 5.684342E-14f) {
            dd[1] = Math.atan2(_t8, _t10);
            dd[2] = 0.0f;
        } else {
            dd[1] = Math.atan2(_t7, _t9);
            dd[2] = Math.atan2(_t7 * (sd[3] * sd[6] + _t4) + _t9 * (sd[5] * sd[6] - sd[3] * sd[4]), _t7 * _t8 + _t9 * _t10);
        }
        return dest;
    }

    /**
     * Get the Euler angles in radians of this transform for rotations about the Y, X and Z axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Ry * Rx * Rz}, so a vector is rotated about the fixed Z axis first, then X,
     * then Y) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationYXZ(e.y(), e.x(), e.z())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesYXZ(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesYXZ_mulAdd(dest);
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t0 = -sd[3];
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[4] * sd[6];
        float _t6 = java.lang.Math.fma(-sd[4], sd[4], 0.5f);
        float _t7 = java.lang.Math.fma(sd[3], sd[5], _t5);
        float _t8 = java.lang.Math.fma(_t0, sd[5], _t5);
        float _t9 = java.lang.Math.fma(_t0, sd[3], _t6);
        float _t10 = java.lang.Math.fma(-sd[5], sd[5], _t6);
        float _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        dd[0] = Math.atan2(java.lang.Math.fma(sd[3], sd[6], -_t4), (float) java.lang.Math.sqrt(_t12));
        if (_t12 <= 5.684342E-14f) {
            dd[1] = Math.atan2(_t8, _t10);
            dd[2] = 0.0f;
        } else {
            dd[1] = Math.atan2(_t7, _t9);
            dd[2] = Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(sd[3], sd[6], _t4), _t9 * java.lang.Math.fma(-sd[3], sd[4], sd[5] * sd[6])), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
        }
        return dest;
    }

    /** {@code getEulerAnglesYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesYXZ_mulAdd(@Mutated Double3 dest) {
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t0 = -sd[3];
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[4] * sd[6];
        float _t6 = 0.5f - sd[4] * sd[4];
        float _t7 = sd[3] * sd[5] + _t5;
        float _t8 = _t0 * sd[5] + _t5;
        float _t9 = _t0 * sd[3] + _t6;
        float _t10 = _t6 - sd[5] * sd[5];
        float _t12 = _t7 * _t7 + _t9 * _t9;
        dd[0] = Math.atan2(sd[3] * sd[6] - _t4, (float) java.lang.Math.sqrt(_t12));
        if (_t12 <= 5.684342E-14f) {
            dd[1] = Math.atan2(_t8, _t10);
            dd[2] = 0.0f;
        } else {
            dd[1] = Math.atan2(_t7, _t9);
            dd[2] = Math.atan2(_t7 * (sd[3] * sd[6] + _t4) + _t9 * (sd[5] * sd[6] - sd[3] * sd[4]), _t7 * _t8 + _t9 * _t10);
        }
        return dest;
    }

    /**
     * Get the Euler angles in radians of this transform for rotations about the Y, X and Z axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Ry * Rx * Rz}, so a vector is rotated about the fixed Z axis first, then X,
     * then Y) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationYXZ(e.y(), e.x(), e.z())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: the rotation of this transform must have unit length; {@code epsilon} must lie
     * in {@code [0, 1)}.
     *
     * @param epsilon the gimbal-lock tolerance: the rotation counts as locked when the squared
     *        cosine of the middle angle is at most {@code epsilon} times the sum of the squares it
     *        is formed from (the first angle then carries the coupled rotation and the last is 0);
     *        the overload without it uses {@code 2^-42}
     * @param dest the destination
     * @return dest
     */
    public Float3 getEulerAnglesYXZ(float epsilon, @Mutated Float3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesYXZ_mulAdd(epsilon, dest);
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t0 = -sd[3];
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[4] * sd[6];
        float _t6 = java.lang.Math.fma(-sd[4], sd[4], 0.5f);
        float _t7 = java.lang.Math.fma(sd[3], sd[5], _t5);
        float _t8 = java.lang.Math.fma(_t0, sd[5], _t5);
        float _t9 = java.lang.Math.fma(_t0, sd[3], _t6);
        float _t10 = java.lang.Math.fma(-sd[5], sd[5], _t6);
        float _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        dd[0] = Math.atan2(java.lang.Math.fma(sd[3], sd[6], -_t4), (float) java.lang.Math.sqrt(_t12));
        if (_t12 <= 0.25f * epsilon) {
            dd[1] = Math.atan2(_t8, _t10);
            dd[2] = 0.0f;
        } else {
            dd[1] = Math.atan2(_t7, _t9);
            dd[2] = Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(sd[3], sd[6], _t4), _t9 * java.lang.Math.fma(-sd[3], sd[4], sd[5] * sd[6])), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
        }
        return dest;
    }

    /** {@code getEulerAnglesYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 getEulerAnglesYXZ_mulAdd(float epsilon, @Mutated Float3 dest) {
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t0 = -sd[3];
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[4] * sd[6];
        float _t6 = 0.5f - sd[4] * sd[4];
        float _t7 = sd[3] * sd[5] + _t5;
        float _t8 = _t0 * sd[5] + _t5;
        float _t9 = _t0 * sd[3] + _t6;
        float _t10 = _t6 - sd[5] * sd[5];
        float _t12 = _t7 * _t7 + _t9 * _t9;
        dd[0] = Math.atan2(sd[3] * sd[6] - _t4, (float) java.lang.Math.sqrt(_t12));
        if (_t12 <= 0.25f * epsilon) {
            dd[1] = Math.atan2(_t8, _t10);
            dd[2] = 0.0f;
        } else {
            dd[1] = Math.atan2(_t7, _t9);
            dd[2] = Math.atan2(_t7 * (sd[3] * sd[6] + _t4) + _t9 * (sd[5] * sd[6] - sd[3] * sd[4]), _t7 * _t8 + _t9 * _t10);
        }
        return dest;
    }

    /**
     * Get the Euler angles in radians of this transform for rotations about the Y, X and Z axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Ry * Rx * Rz}, so a vector is rotated about the fixed Z axis first, then X,
     * then Y) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationYXZ(e.y(), e.x(), e.z())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length; {@code epsilon} must lie
     * in {@code [0, 1)}.
     *
     * @param epsilon the gimbal-lock tolerance: the rotation counts as locked when the squared
     *        cosine of the middle angle is at most {@code epsilon} times the sum of the squares it
     *        is formed from (the first angle then carries the coupled rotation and the last is 0);
     *        the overload without it uses {@code 2^-42}
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesYXZ(float epsilon, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesYXZ_mulAdd(epsilon, dest);
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t0 = -sd[3];
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[4] * sd[6];
        float _t6 = java.lang.Math.fma(-sd[4], sd[4], 0.5f);
        float _t7 = java.lang.Math.fma(sd[3], sd[5], _t5);
        float _t8 = java.lang.Math.fma(_t0, sd[5], _t5);
        float _t9 = java.lang.Math.fma(_t0, sd[3], _t6);
        float _t10 = java.lang.Math.fma(-sd[5], sd[5], _t6);
        float _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        dd[0] = Math.atan2(java.lang.Math.fma(sd[3], sd[6], -_t4), (float) java.lang.Math.sqrt(_t12));
        if (_t12 <= 0.25f * epsilon) {
            dd[1] = Math.atan2(_t8, _t10);
            dd[2] = 0.0f;
        } else {
            dd[1] = Math.atan2(_t7, _t9);
            dd[2] = Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(sd[3], sd[6], _t4), _t9 * java.lang.Math.fma(-sd[3], sd[4], sd[5] * sd[6])), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
        }
        return dest;
    }

    /** {@code getEulerAnglesYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesYXZ_mulAdd(float epsilon, @Mutated Double3 dest) {
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t0 = -sd[3];
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[4] * sd[6];
        float _t6 = 0.5f - sd[4] * sd[4];
        float _t7 = sd[3] * sd[5] + _t5;
        float _t8 = _t0 * sd[5] + _t5;
        float _t9 = _t0 * sd[3] + _t6;
        float _t10 = _t6 - sd[5] * sd[5];
        float _t12 = _t7 * _t7 + _t9 * _t9;
        dd[0] = Math.atan2(sd[3] * sd[6] - _t4, (float) java.lang.Math.sqrt(_t12));
        if (_t12 <= 0.25f * epsilon) {
            dd[1] = Math.atan2(_t8, _t10);
            dd[2] = 0.0f;
        } else {
            dd[1] = Math.atan2(_t7, _t9);
            dd[2] = Math.atan2(_t7 * (sd[3] * sd[6] + _t4) + _t9 * (sd[5] * sd[6] - sd[3] * sd[4]), _t7 * _t8 + _t9 * _t10);
        }
        return dest;
    }

    /**
     * Get the Euler angles in radians of this transform for rotations about the Y, Z and X axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Ry * Rz * Rx}, so a vector is rotated about the fixed X axis first, then Z,
     * then Y) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationYZX(e.y(), e.z(), e.x())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Float3 getEulerAnglesYZX(@Mutated Float3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesYZX_mulAdd(dest);
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t4 = sd[3] * sd[5];
        float _t5 = sd[5] * sd[6];
        float _t6 = java.lang.Math.fma(-sd[4], sd[4], 0.5f);
        float _t7 = java.lang.Math.fma(sd[4], sd[6], _t4);
        float _t8 = java.lang.Math.fma(sd[4], sd[6], -_t4);
        float _t9 = java.lang.Math.fma(-sd[5], sd[5], _t6);
        float _t10 = java.lang.Math.fma(-sd[3], sd[3], _t6);
        float _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 5.684342E-14f) {
            dd[0] = 0.0f;
            dd[1] = Math.atan2(_t7, _t10);
        } else {
            dd[0] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[3], sd[6], sd[4] * sd[5]), _t9, java.lang.Math.fma(sd[3], sd[4], -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
            dd[1] = Math.atan2(_t8, _t9);
        }
        dd[2] = Math.atan2(java.lang.Math.fma(sd[3], sd[4], _t5), (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 getEulerAnglesYZX_mulAdd(@Mutated Float3 dest) {
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t4 = sd[3] * sd[5];
        float _t5 = sd[5] * sd[6];
        float _t6 = 0.5f - sd[4] * sd[4];
        float _t7 = sd[4] * sd[6] + _t4;
        float _t8 = sd[4] * sd[6] - _t4;
        float _t9 = _t6 - sd[5] * sd[5];
        float _t10 = _t6 - sd[3] * sd[3];
        float _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 5.684342E-14f) {
            dd[0] = 0.0f;
            dd[1] = Math.atan2(_t7, _t10);
        } else {
            dd[0] = Math.atan2((sd[3] * sd[6] + sd[4] * sd[5]) * _t9 + (sd[3] * sd[4] - _t5) * _t8, _t7 * _t8 + _t10 * _t9);
            dd[1] = Math.atan2(_t8, _t9);
        }
        dd[2] = Math.atan2(sd[3] * sd[4] + _t5, (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the Euler angles in radians of this transform for rotations about the Y, Z and X axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Ry * Rz * Rx}, so a vector is rotated about the fixed X axis first, then Z,
     * then Y) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationYZX(e.y(), e.z(), e.x())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesYZX(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesYZX_mulAdd(dest);
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t4 = sd[3] * sd[5];
        float _t5 = sd[5] * sd[6];
        float _t6 = java.lang.Math.fma(-sd[4], sd[4], 0.5f);
        float _t7 = java.lang.Math.fma(sd[4], sd[6], _t4);
        float _t8 = java.lang.Math.fma(sd[4], sd[6], -_t4);
        float _t9 = java.lang.Math.fma(-sd[5], sd[5], _t6);
        float _t10 = java.lang.Math.fma(-sd[3], sd[3], _t6);
        float _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 5.684342E-14f) {
            dd[0] = 0.0f;
            dd[1] = Math.atan2(_t7, _t10);
        } else {
            dd[0] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[3], sd[6], sd[4] * sd[5]), _t9, java.lang.Math.fma(sd[3], sd[4], -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
            dd[1] = Math.atan2(_t8, _t9);
        }
        dd[2] = Math.atan2(java.lang.Math.fma(sd[3], sd[4], _t5), (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesYZX_mulAdd(@Mutated Double3 dest) {
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t4 = sd[3] * sd[5];
        float _t5 = sd[5] * sd[6];
        float _t6 = 0.5f - sd[4] * sd[4];
        float _t7 = sd[4] * sd[6] + _t4;
        float _t8 = sd[4] * sd[6] - _t4;
        float _t9 = _t6 - sd[5] * sd[5];
        float _t10 = _t6 - sd[3] * sd[3];
        float _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 5.684342E-14f) {
            dd[0] = 0.0f;
            dd[1] = Math.atan2(_t7, _t10);
        } else {
            dd[0] = Math.atan2((sd[3] * sd[6] + sd[4] * sd[5]) * _t9 + (sd[3] * sd[4] - _t5) * _t8, _t7 * _t8 + _t10 * _t9);
            dd[1] = Math.atan2(_t8, _t9);
        }
        dd[2] = Math.atan2(sd[3] * sd[4] + _t5, (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the Euler angles in radians of this transform for rotations about the Y, Z and X axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Ry * Rz * Rx}, so a vector is rotated about the fixed X axis first, then Z,
     * then Y) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationYZX(e.y(), e.z(), e.x())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: the rotation of this transform must have unit length; {@code epsilon} must lie
     * in {@code [0, 1)}.
     *
     * @param epsilon the gimbal-lock tolerance: the rotation counts as locked when the squared
     *        cosine of the middle angle is at most {@code epsilon} times the sum of the squares it
     *        is formed from (the first angle then carries the coupled rotation and the last is 0);
     *        the overload without it uses {@code 2^-42}
     * @param dest the destination
     * @return dest
     */
    public Float3 getEulerAnglesYZX(float epsilon, @Mutated Float3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesYZX_mulAdd(epsilon, dest);
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t4 = sd[3] * sd[5];
        float _t5 = sd[5] * sd[6];
        float _t6 = java.lang.Math.fma(-sd[4], sd[4], 0.5f);
        float _t7 = java.lang.Math.fma(sd[4], sd[6], _t4);
        float _t8 = java.lang.Math.fma(sd[4], sd[6], -_t4);
        float _t9 = java.lang.Math.fma(-sd[5], sd[5], _t6);
        float _t10 = java.lang.Math.fma(-sd[3], sd[3], _t6);
        float _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 0.25f * epsilon) {
            dd[0] = 0.0f;
            dd[1] = Math.atan2(_t7, _t10);
        } else {
            dd[0] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[3], sd[6], sd[4] * sd[5]), _t9, java.lang.Math.fma(sd[3], sd[4], -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
            dd[1] = Math.atan2(_t8, _t9);
        }
        dd[2] = Math.atan2(java.lang.Math.fma(sd[3], sd[4], _t5), (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 getEulerAnglesYZX_mulAdd(float epsilon, @Mutated Float3 dest) {
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t4 = sd[3] * sd[5];
        float _t5 = sd[5] * sd[6];
        float _t6 = 0.5f - sd[4] * sd[4];
        float _t7 = sd[4] * sd[6] + _t4;
        float _t8 = sd[4] * sd[6] - _t4;
        float _t9 = _t6 - sd[5] * sd[5];
        float _t10 = _t6 - sd[3] * sd[3];
        float _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 0.25f * epsilon) {
            dd[0] = 0.0f;
            dd[1] = Math.atan2(_t7, _t10);
        } else {
            dd[0] = Math.atan2((sd[3] * sd[6] + sd[4] * sd[5]) * _t9 + (sd[3] * sd[4] - _t5) * _t8, _t7 * _t8 + _t10 * _t9);
            dd[1] = Math.atan2(_t8, _t9);
        }
        dd[2] = Math.atan2(sd[3] * sd[4] + _t5, (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the Euler angles in radians of this transform for rotations about the Y, Z and X axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Ry * Rz * Rx}, so a vector is rotated about the fixed X axis first, then Z,
     * then Y) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationYZX(e.y(), e.z(), e.x())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length; {@code epsilon} must lie
     * in {@code [0, 1)}.
     *
     * @param epsilon the gimbal-lock tolerance: the rotation counts as locked when the squared
     *        cosine of the middle angle is at most {@code epsilon} times the sum of the squares it
     *        is formed from (the first angle then carries the coupled rotation and the last is 0);
     *        the overload without it uses {@code 2^-42}
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesYZX(float epsilon, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesYZX_mulAdd(epsilon, dest);
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t4 = sd[3] * sd[5];
        float _t5 = sd[5] * sd[6];
        float _t6 = java.lang.Math.fma(-sd[4], sd[4], 0.5f);
        float _t7 = java.lang.Math.fma(sd[4], sd[6], _t4);
        float _t8 = java.lang.Math.fma(sd[4], sd[6], -_t4);
        float _t9 = java.lang.Math.fma(-sd[5], sd[5], _t6);
        float _t10 = java.lang.Math.fma(-sd[3], sd[3], _t6);
        float _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 0.25f * epsilon) {
            dd[0] = 0.0f;
            dd[1] = Math.atan2(_t7, _t10);
        } else {
            dd[0] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[3], sd[6], sd[4] * sd[5]), _t9, java.lang.Math.fma(sd[3], sd[4], -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
            dd[1] = Math.atan2(_t8, _t9);
        }
        dd[2] = Math.atan2(java.lang.Math.fma(sd[3], sd[4], _t5), (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesYZX_mulAdd(float epsilon, @Mutated Double3 dest) {
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t4 = sd[3] * sd[5];
        float _t5 = sd[5] * sd[6];
        float _t6 = 0.5f - sd[4] * sd[4];
        float _t7 = sd[4] * sd[6] + _t4;
        float _t8 = sd[4] * sd[6] - _t4;
        float _t9 = _t6 - sd[5] * sd[5];
        float _t10 = _t6 - sd[3] * sd[3];
        float _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 0.25f * epsilon) {
            dd[0] = 0.0f;
            dd[1] = Math.atan2(_t7, _t10);
        } else {
            dd[0] = Math.atan2((sd[3] * sd[6] + sd[4] * sd[5]) * _t9 + (sd[3] * sd[4] - _t5) * _t8, _t7 * _t8 + _t10 * _t9);
            dd[1] = Math.atan2(_t8, _t9);
        }
        dd[2] = Math.atan2(sd[3] * sd[4] + _t5, (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the Euler angles in radians of this transform for rotations about the Z, X and Y axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rz * Rx * Ry}, so a vector is rotated about the fixed Y axis first, then X,
     * then Z) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationZXY(e.z(), e.x(), e.y())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Float3 getEulerAnglesZXY(@Mutated Float3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesZXY_mulAdd(dest);
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t0 = -sd[3];
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[3] * sd[4];
        float _t6 = java.lang.Math.fma(-sd[5], sd[5], 0.5f);
        float _t7 = java.lang.Math.fma(sd[5], sd[6], _t5);
        float _t8 = java.lang.Math.fma(sd[5], sd[6], -_t5);
        float _t9 = java.lang.Math.fma(_t0, sd[3], _t6);
        float _t10 = java.lang.Math.fma(-sd[4], sd[4], _t6);
        float _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        dd[0] = Math.atan2(java.lang.Math.fma(sd[3], sd[6], _t4), (float) java.lang.Math.sqrt(_t12));
        if (_t12 <= 5.684342E-14f) {
            dd[1] = 0.0f;
            dd[2] = Math.atan2(_t7, _t10);
        } else {
            dd[1] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[3], sd[5], sd[4] * sd[6]), _t9, java.lang.Math.fma(_t0, sd[6], _t4) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
            dd[2] = Math.atan2(_t8, _t9);
        }
        return dest;
    }

    /** {@code getEulerAnglesZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 getEulerAnglesZXY_mulAdd(@Mutated Float3 dest) {
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t0 = -sd[3];
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[3] * sd[4];
        float _t6 = 0.5f - sd[5] * sd[5];
        float _t7 = sd[5] * sd[6] + _t5;
        float _t8 = sd[5] * sd[6] - _t5;
        float _t9 = _t0 * sd[3] + _t6;
        float _t10 = _t6 - sd[4] * sd[4];
        float _t12 = _t9 * _t9 + _t8 * _t8;
        dd[0] = Math.atan2(sd[3] * sd[6] + _t4, (float) java.lang.Math.sqrt(_t12));
        if (_t12 <= 5.684342E-14f) {
            dd[1] = 0.0f;
            dd[2] = Math.atan2(_t7, _t10);
        } else {
            dd[1] = Math.atan2((sd[3] * sd[5] + sd[4] * sd[6]) * _t9 + (_t0 * sd[6] + _t4) * _t8, _t7 * _t8 + _t9 * _t10);
            dd[2] = Math.atan2(_t8, _t9);
        }
        return dest;
    }

    /**
     * Get the Euler angles in radians of this transform for rotations about the Z, X and Y axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rz * Rx * Ry}, so a vector is rotated about the fixed Y axis first, then X,
     * then Z) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationZXY(e.z(), e.x(), e.y())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesZXY(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesZXY_mulAdd(dest);
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t0 = -sd[3];
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[3] * sd[4];
        float _t6 = java.lang.Math.fma(-sd[5], sd[5], 0.5f);
        float _t7 = java.lang.Math.fma(sd[5], sd[6], _t5);
        float _t8 = java.lang.Math.fma(sd[5], sd[6], -_t5);
        float _t9 = java.lang.Math.fma(_t0, sd[3], _t6);
        float _t10 = java.lang.Math.fma(-sd[4], sd[4], _t6);
        float _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        dd[0] = Math.atan2(java.lang.Math.fma(sd[3], sd[6], _t4), (float) java.lang.Math.sqrt(_t12));
        if (_t12 <= 5.684342E-14f) {
            dd[1] = 0.0f;
            dd[2] = Math.atan2(_t7, _t10);
        } else {
            dd[1] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[3], sd[5], sd[4] * sd[6]), _t9, java.lang.Math.fma(_t0, sd[6], _t4) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
            dd[2] = Math.atan2(_t8, _t9);
        }
        return dest;
    }

    /** {@code getEulerAnglesZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesZXY_mulAdd(@Mutated Double3 dest) {
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t0 = -sd[3];
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[3] * sd[4];
        float _t6 = 0.5f - sd[5] * sd[5];
        float _t7 = sd[5] * sd[6] + _t5;
        float _t8 = sd[5] * sd[6] - _t5;
        float _t9 = _t0 * sd[3] + _t6;
        float _t10 = _t6 - sd[4] * sd[4];
        float _t12 = _t9 * _t9 + _t8 * _t8;
        dd[0] = Math.atan2(sd[3] * sd[6] + _t4, (float) java.lang.Math.sqrt(_t12));
        if (_t12 <= 5.684342E-14f) {
            dd[1] = 0.0f;
            dd[2] = Math.atan2(_t7, _t10);
        } else {
            dd[1] = Math.atan2((sd[3] * sd[5] + sd[4] * sd[6]) * _t9 + (_t0 * sd[6] + _t4) * _t8, _t7 * _t8 + _t9 * _t10);
            dd[2] = Math.atan2(_t8, _t9);
        }
        return dest;
    }

    /**
     * Get the Euler angles in radians of this transform for rotations about the Z, X and Y axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rz * Rx * Ry}, so a vector is rotated about the fixed Y axis first, then X,
     * then Z) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationZXY(e.z(), e.x(), e.y())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: the rotation of this transform must have unit length; {@code epsilon} must lie
     * in {@code [0, 1)}.
     *
     * @param epsilon the gimbal-lock tolerance: the rotation counts as locked when the squared
     *        cosine of the middle angle is at most {@code epsilon} times the sum of the squares it
     *        is formed from (the first angle then carries the coupled rotation and the last is 0);
     *        the overload without it uses {@code 2^-42}
     * @param dest the destination
     * @return dest
     */
    public Float3 getEulerAnglesZXY(float epsilon, @Mutated Float3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesZXY_mulAdd(epsilon, dest);
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t0 = -sd[3];
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[3] * sd[4];
        float _t6 = java.lang.Math.fma(-sd[5], sd[5], 0.5f);
        float _t7 = java.lang.Math.fma(sd[5], sd[6], _t5);
        float _t8 = java.lang.Math.fma(sd[5], sd[6], -_t5);
        float _t9 = java.lang.Math.fma(_t0, sd[3], _t6);
        float _t10 = java.lang.Math.fma(-sd[4], sd[4], _t6);
        float _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        dd[0] = Math.atan2(java.lang.Math.fma(sd[3], sd[6], _t4), (float) java.lang.Math.sqrt(_t12));
        if (_t12 <= 0.25f * epsilon) {
            dd[1] = 0.0f;
            dd[2] = Math.atan2(_t7, _t10);
        } else {
            dd[1] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[3], sd[5], sd[4] * sd[6]), _t9, java.lang.Math.fma(_t0, sd[6], _t4) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
            dd[2] = Math.atan2(_t8, _t9);
        }
        return dest;
    }

    /** {@code getEulerAnglesZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 getEulerAnglesZXY_mulAdd(float epsilon, @Mutated Float3 dest) {
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t0 = -sd[3];
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[3] * sd[4];
        float _t6 = 0.5f - sd[5] * sd[5];
        float _t7 = sd[5] * sd[6] + _t5;
        float _t8 = sd[5] * sd[6] - _t5;
        float _t9 = _t0 * sd[3] + _t6;
        float _t10 = _t6 - sd[4] * sd[4];
        float _t12 = _t9 * _t9 + _t8 * _t8;
        dd[0] = Math.atan2(sd[3] * sd[6] + _t4, (float) java.lang.Math.sqrt(_t12));
        if (_t12 <= 0.25f * epsilon) {
            dd[1] = 0.0f;
            dd[2] = Math.atan2(_t7, _t10);
        } else {
            dd[1] = Math.atan2((sd[3] * sd[5] + sd[4] * sd[6]) * _t9 + (_t0 * sd[6] + _t4) * _t8, _t7 * _t8 + _t9 * _t10);
            dd[2] = Math.atan2(_t8, _t9);
        }
        return dest;
    }

    /**
     * Get the Euler angles in radians of this transform for rotations about the Z, X and Y axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rz * Rx * Ry}, so a vector is rotated about the fixed Y axis first, then X,
     * then Z) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationZXY(e.z(), e.x(), e.y())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length; {@code epsilon} must lie
     * in {@code [0, 1)}.
     *
     * @param epsilon the gimbal-lock tolerance: the rotation counts as locked when the squared
     *        cosine of the middle angle is at most {@code epsilon} times the sum of the squares it
     *        is formed from (the first angle then carries the coupled rotation and the last is 0);
     *        the overload without it uses {@code 2^-42}
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesZXY(float epsilon, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesZXY_mulAdd(epsilon, dest);
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t0 = -sd[3];
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[3] * sd[4];
        float _t6 = java.lang.Math.fma(-sd[5], sd[5], 0.5f);
        float _t7 = java.lang.Math.fma(sd[5], sd[6], _t5);
        float _t8 = java.lang.Math.fma(sd[5], sd[6], -_t5);
        float _t9 = java.lang.Math.fma(_t0, sd[3], _t6);
        float _t10 = java.lang.Math.fma(-sd[4], sd[4], _t6);
        float _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        dd[0] = Math.atan2(java.lang.Math.fma(sd[3], sd[6], _t4), (float) java.lang.Math.sqrt(_t12));
        if (_t12 <= 0.25f * epsilon) {
            dd[1] = 0.0f;
            dd[2] = Math.atan2(_t7, _t10);
        } else {
            dd[1] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[3], sd[5], sd[4] * sd[6]), _t9, java.lang.Math.fma(_t0, sd[6], _t4) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
            dd[2] = Math.atan2(_t8, _t9);
        }
        return dest;
    }

    /** {@code getEulerAnglesZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesZXY_mulAdd(float epsilon, @Mutated Double3 dest) {
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t0 = -sd[3];
        float _t4 = sd[4] * sd[5];
        float _t5 = sd[3] * sd[4];
        float _t6 = 0.5f - sd[5] * sd[5];
        float _t7 = sd[5] * sd[6] + _t5;
        float _t8 = sd[5] * sd[6] - _t5;
        float _t9 = _t0 * sd[3] + _t6;
        float _t10 = _t6 - sd[4] * sd[4];
        float _t12 = _t9 * _t9 + _t8 * _t8;
        dd[0] = Math.atan2(sd[3] * sd[6] + _t4, (float) java.lang.Math.sqrt(_t12));
        if (_t12 <= 0.25f * epsilon) {
            dd[1] = 0.0f;
            dd[2] = Math.atan2(_t7, _t10);
        } else {
            dd[1] = Math.atan2((sd[3] * sd[5] + sd[4] * sd[6]) * _t9 + (_t0 * sd[6] + _t4) * _t8, _t7 * _t8 + _t9 * _t10);
            dd[2] = Math.atan2(_t8, _t9);
        }
        return dest;
    }

    /**
     * Get the Euler angles in radians of this transform for rotations about the Z, Y and X axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rz * Ry * Rx}, so a vector is rotated about the fixed X axis first, then Y,
     * then Z) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationZYX(e.z(), e.y(), e.x())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Float3 getEulerAnglesZYX(@Mutated Float3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesZYX_mulAdd(dest);
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t3 = -sd[3];
        float _t4 = sd[5] * sd[6];
        float _t5 = sd[4] * sd[6];
        float _t6 = java.lang.Math.fma(-sd[5], sd[5], 0.5f);
        float _t7 = java.lang.Math.fma(sd[3], sd[4], _t4);
        float _t8 = java.lang.Math.fma(_t3, sd[4], _t4);
        float _t9 = java.lang.Math.fma(-sd[4], sd[4], _t6);
        float _t10 = java.lang.Math.fma(_t3, sd[3], _t6);
        float _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 5.684342E-14f) {
            dd[0] = 0.0f;
            dd[2] = Math.atan2(_t8, _t10);
        } else {
            dd[0] = Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(sd[3], sd[5], _t5), _t9 * java.lang.Math.fma(-sd[4], sd[5], sd[3] * sd[6])), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
            dd[2] = Math.atan2(_t7, _t9);
        }
        dd[1] = Math.atan2(java.lang.Math.fma(_t3, sd[5], _t5), (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 getEulerAnglesZYX_mulAdd(@Mutated Float3 dest) {
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t3 = -sd[3];
        float _t4 = sd[5] * sd[6];
        float _t5 = sd[4] * sd[6];
        float _t6 = 0.5f - sd[5] * sd[5];
        float _t7 = sd[3] * sd[4] + _t4;
        float _t8 = _t3 * sd[4] + _t4;
        float _t9 = _t6 - sd[4] * sd[4];
        float _t10 = _t3 * sd[3] + _t6;
        float _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 5.684342E-14f) {
            dd[0] = 0.0f;
            dd[2] = Math.atan2(_t8, _t10);
        } else {
            dd[0] = Math.atan2(_t7 * (sd[3] * sd[5] + _t5) + _t9 * (sd[3] * sd[6] - sd[4] * sd[5]), _t7 * _t8 + _t10 * _t9);
            dd[2] = Math.atan2(_t7, _t9);
        }
        dd[1] = Math.atan2(_t3 * sd[5] + _t5, (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the Euler angles in radians of this transform for rotations about the Z, Y and X axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rz * Ry * Rx}, so a vector is rotated about the fixed X axis first, then Y,
     * then Z) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationZYX(e.z(), e.y(), e.x())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesZYX(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesZYX_mulAdd(dest);
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t3 = -sd[3];
        float _t4 = sd[5] * sd[6];
        float _t5 = sd[4] * sd[6];
        float _t6 = java.lang.Math.fma(-sd[5], sd[5], 0.5f);
        float _t7 = java.lang.Math.fma(sd[3], sd[4], _t4);
        float _t8 = java.lang.Math.fma(_t3, sd[4], _t4);
        float _t9 = java.lang.Math.fma(-sd[4], sd[4], _t6);
        float _t10 = java.lang.Math.fma(_t3, sd[3], _t6);
        float _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 5.684342E-14f) {
            dd[0] = 0.0f;
            dd[2] = Math.atan2(_t8, _t10);
        } else {
            dd[0] = Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(sd[3], sd[5], _t5), _t9 * java.lang.Math.fma(-sd[4], sd[5], sd[3] * sd[6])), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
            dd[2] = Math.atan2(_t7, _t9);
        }
        dd[1] = Math.atan2(java.lang.Math.fma(_t3, sd[5], _t5), (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesZYX_mulAdd(@Mutated Double3 dest) {
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t3 = -sd[3];
        float _t4 = sd[5] * sd[6];
        float _t5 = sd[4] * sd[6];
        float _t6 = 0.5f - sd[5] * sd[5];
        float _t7 = sd[3] * sd[4] + _t4;
        float _t8 = _t3 * sd[4] + _t4;
        float _t9 = _t6 - sd[4] * sd[4];
        float _t10 = _t3 * sd[3] + _t6;
        float _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 5.684342E-14f) {
            dd[0] = 0.0f;
            dd[2] = Math.atan2(_t8, _t10);
        } else {
            dd[0] = Math.atan2(_t7 * (sd[3] * sd[5] + _t5) + _t9 * (sd[3] * sd[6] - sd[4] * sd[5]), _t7 * _t8 + _t10 * _t9);
            dd[2] = Math.atan2(_t7, _t9);
        }
        dd[1] = Math.atan2(_t3 * sd[5] + _t5, (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the Euler angles in radians of this transform for rotations about the Z, Y and X axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rz * Ry * Rx}, so a vector is rotated about the fixed X axis first, then Y,
     * then Z) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationZYX(e.z(), e.y(), e.x())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: the rotation of this transform must have unit length; {@code epsilon} must lie
     * in {@code [0, 1)}.
     *
     * @param epsilon the gimbal-lock tolerance: the rotation counts as locked when the squared
     *        cosine of the middle angle is at most {@code epsilon} times the sum of the squares it
     *        is formed from (the first angle then carries the coupled rotation and the last is 0);
     *        the overload without it uses {@code 2^-42}
     * @param dest the destination
     * @return dest
     */
    public Float3 getEulerAnglesZYX(float epsilon, @Mutated Float3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesZYX_mulAdd(epsilon, dest);
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t3 = -sd[3];
        float _t4 = sd[5] * sd[6];
        float _t5 = sd[4] * sd[6];
        float _t6 = java.lang.Math.fma(-sd[5], sd[5], 0.5f);
        float _t7 = java.lang.Math.fma(sd[3], sd[4], _t4);
        float _t8 = java.lang.Math.fma(_t3, sd[4], _t4);
        float _t9 = java.lang.Math.fma(-sd[4], sd[4], _t6);
        float _t10 = java.lang.Math.fma(_t3, sd[3], _t6);
        float _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 0.25f * epsilon) {
            dd[0] = 0.0f;
            dd[2] = Math.atan2(_t8, _t10);
        } else {
            dd[0] = Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(sd[3], sd[5], _t5), _t9 * java.lang.Math.fma(-sd[4], sd[5], sd[3] * sd[6])), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
            dd[2] = Math.atan2(_t7, _t9);
        }
        dd[1] = Math.atan2(java.lang.Math.fma(_t3, sd[5], _t5), (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 getEulerAnglesZYX_mulAdd(float epsilon, @Mutated Float3 dest) {
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t3 = -sd[3];
        float _t4 = sd[5] * sd[6];
        float _t5 = sd[4] * sd[6];
        float _t6 = 0.5f - sd[5] * sd[5];
        float _t7 = sd[3] * sd[4] + _t4;
        float _t8 = _t3 * sd[4] + _t4;
        float _t9 = _t6 - sd[4] * sd[4];
        float _t10 = _t3 * sd[3] + _t6;
        float _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 0.25f * epsilon) {
            dd[0] = 0.0f;
            dd[2] = Math.atan2(_t8, _t10);
        } else {
            dd[0] = Math.atan2(_t7 * (sd[3] * sd[5] + _t5) + _t9 * (sd[3] * sd[6] - sd[4] * sd[5]), _t7 * _t8 + _t10 * _t9);
            dd[2] = Math.atan2(_t7, _t9);
        }
        dd[1] = Math.atan2(_t3 * sd[5] + _t5, (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the Euler angles in radians of this transform for rotations about the Z, Y and X axes, in
     * that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rz * Ry * Rx}, so a vector is rotated about the fixed X axis first, then Y,
     * then Z) and store the result in {@code dest}.
     * <p>
     * The result holds each angle at the component of its axis, not at its position in the order:
     * the angle about X in {@code x}, about Y in {@code y} and about Z in {@code z}. So, with
     * {@code e} the result, {@code makeRotationZYX(e.z(), e.y(), e.x())}, which takes the angles in
     * the order of its name, rebuilds the rotation.
     * <p>
     * At gimbal lock (a middle rotation of ±90 degrees) the decomposition is not unique; one valid
     * set of angles is returned.
     * <p>
     * The middle angle is recovered with {@code atan2} rather than {@code asin}, so it keeps full
     * {@code float} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length; {@code epsilon} must lie
     * in {@code [0, 1)}.
     *
     * @param epsilon the gimbal-lock tolerance: the rotation counts as locked when the squared
     *        cosine of the middle angle is at most {@code epsilon} times the sum of the squares it
     *        is formed from (the first angle then carries the coupled rotation and the last is 0);
     *        the overload without it uses {@code 2^-42}
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesZYX(float epsilon, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesZYX_mulAdd(epsilon, dest);
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t3 = -sd[3];
        float _t4 = sd[5] * sd[6];
        float _t5 = sd[4] * sd[6];
        float _t6 = java.lang.Math.fma(-sd[5], sd[5], 0.5f);
        float _t7 = java.lang.Math.fma(sd[3], sd[4], _t4);
        float _t8 = java.lang.Math.fma(_t3, sd[4], _t4);
        float _t9 = java.lang.Math.fma(-sd[4], sd[4], _t6);
        float _t10 = java.lang.Math.fma(_t3, sd[3], _t6);
        float _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 0.25f * epsilon) {
            dd[0] = 0.0f;
            dd[2] = Math.atan2(_t8, _t10);
        } else {
            dd[0] = Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(sd[3], sd[5], _t5), _t9 * java.lang.Math.fma(-sd[4], sd[5], sd[3] * sd[6])), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
            dd[2] = Math.atan2(_t7, _t9);
        }
        dd[1] = Math.atan2(java.lang.Math.fma(_t3, sd[5], _t5), (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesZYX_mulAdd(float epsilon, @Mutated Double3 dest) {
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t3 = -sd[3];
        float _t4 = sd[5] * sd[6];
        float _t5 = sd[4] * sd[6];
        float _t6 = 0.5f - sd[5] * sd[5];
        float _t7 = sd[3] * sd[4] + _t4;
        float _t8 = _t3 * sd[4] + _t4;
        float _t9 = _t6 - sd[4] * sd[4];
        float _t10 = _t3 * sd[3] + _t6;
        float _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 0.25f * epsilon) {
            dd[0] = 0.0f;
            dd[2] = Math.atan2(_t8, _t10);
        } else {
            dd[0] = Math.atan2(_t7 * (sd[3] * sd[5] + _t5) + _t9 * (sd[3] * sd[6] - sd[4] * sd[5]), _t7 * _t8 + _t10 * _t9);
            dd[2] = Math.atan2(_t7, _t9);
        }
        dd[1] = Math.atan2(_t3 * sd[5] + _t5, (float) java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the rotation of this transform and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public FloatQuat getRotation(@Mutated FloatQuat dest) {
        float[] sd = this.data;
        float[] dd = ((FloatQuatImpl) dest).data;
        FloatVector.fromArray(COL_SPECIES, sd, 3).intoArray(dd, 0);
        return dest;
    }

    /**
     * Get the rotation of this transform and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat getRotation(@Mutated DoubleQuat dest) {
        float[] sd = this.data;
        double[] dd = ((DoubleQuatImpl) dest).data;
        dd[0] = sd[3];
        dd[1] = sd[4];
        dd[2] = sd[5];
        dd[3] = sd[6];
        return dest;
    }

    /**
     * Get the scaling factors of this transform and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public Float3 getScale(@Mutated Float3 dest) {
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        dd[0] = sd[7];
        dd[1] = sd[8];
        dd[2] = sd[9];
        return dest;
    }

    /**
     * Get the scaling factors of this transform and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 getScale(@Mutated Double3 dest) {
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        dd[0] = sd[7];
        dd[1] = sd[8];
        dd[2] = sd[9];
        return dest;
    }

    /**
     * Get the translation of this transform and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public Float3 getTranslation(@Mutated Float3 dest) {
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        return dest;
    }

    /**
     * Get the translation of this transform and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 getTranslation(@Mutated Double3 dest) {
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        return dest;
    }

    /**
     * Set this transform to a rotation of {@code angle} radians about the axis {@code axis}.
     * <p>
     * Valid input: {@code axis} must have unit length.
     *
     * @param angle the angle in radians
     * @param axis the rotation axis
     * @return this
     */
    @Mutated public FloatTransform makeRotationAxis(float angle, Float3R axis) {
        float[] axisData = ((Float3Impl) axis).data;
        float axisX = axisData[0];
        float axisY = axisData[1];
        float axisZ = axisData[2];
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return makeRotationX(axisX * angle);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return makeRotationY(axisY * angle);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return makeRotationZ(axisZ * angle);
        float[] dd = this.data;
        float _t0 = 0.5f * angle;
        float _t1 = Math.sinWithCos(_t0);
        dd[0] = 0.0f;
        dd[1] = 0.0f;
        dd[2] = 0.0f;
        dd[3] = axisX * _t1;
        dd[4] = axisY * _t1;
        dd[5] = axisZ * _t1;
        dd[6] = Math.cosWithSin(_t0);
        dd[7] = 1.0f;
        dd[8] = 1.0f;
        dd[9] = 1.0f;
        return this;
    }

    /**
     * Set this transform to a rotation of {@code angle} radians about the axis ({@code axisX},
     * {@code axisY}, {@code axisZ}).
     * <p>
     * Valid input: {@code (axisX, axisY, axisZ)} must have unit length.
     *
     * @param angle the angle in radians
     * @param axisX the {@code x} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @param axisY the {@code y} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @param axisZ the {@code z} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @return this
     */
    @Mutated public FloatTransform makeRotationAxis(float angle, float axisX, float axisY, float axisZ) {
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return makeRotationX(axisX * angle);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return makeRotationY(axisY * angle);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return makeRotationZ(axisZ * angle);
        float[] dd = this.data;
        float _t0 = 0.5f * angle;
        float _t1 = Math.sinWithCos(_t0);
        dd[0] = 0.0f;
        dd[1] = 0.0f;
        dd[2] = 0.0f;
        dd[3] = axisX * _t1;
        dd[4] = axisY * _t1;
        dd[5] = axisZ * _t1;
        dd[6] = Math.cosWithSin(_t0);
        dd[7] = 1.0f;
        dd[8] = 1.0f;
        dd[9] = 1.0f;
        return this;
    }

    /**
     * Set this transform to a rotation of {@code angle} radians about the X axis.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return this
     */
    @Mutated public FloatTransform makeRotationX(float angle) {
        float[] dd = this.data;
        float _t0 = 0.5f * angle;
        dd[0] = 0.0f;
        dd[1] = 0.0f;
        dd[2] = 0.0f;
        dd[3] = Math.sinWithCos(_t0);
        dd[4] = 0.0f;
        dd[5] = 0.0f;
        dd[6] = Math.cosWithSin(_t0);
        dd[7] = 1.0f;
        dd[8] = 1.0f;
        dd[9] = 1.0f;
        return this;
    }

    /**
     * Set this transform to a rotation of {@code angleX}, {@code angleY} and {@code angleZ} radians
     * about the X, Y and Z axes, in that order (intrinsic rotations, each about the axes the
     * previous ones turned: the matrix product {@code Rx * Ry * Rz}, so a vector is rotated about
     * the fixed Z axis first, then Y, then X).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @return this
     */
    @Mutated public FloatTransform makeRotationXYZ(float angleX, float angleY, float angleZ) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeRotationXYZ_mulAdd(angleX, angleY, angleZ);
        float[] dd = this.data;
        float _t0 = 0.5f * angleX;
        float _t1 = 0.5f * angleY;
        float _t2 = 0.5f * angleZ;
        float _t3 = Math.sinWithCos(_t0);
        float _t4 = Math.cosWithSin(_t1);
        float _t5 = Math.cosWithSin(_t2);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t0);
        float _t8 = Math.sinWithCos(_t2);
        float _t9 = _t3 * _t4;
        float _t10 = _t6 * _t7;
        float _t11 = _t3 * _t6;
        float _t12 = _t7 * _t4;
        dd[0] = 0.0f;
        dd[1] = 0.0f;
        dd[2] = 0.0f;
        dd[3] = java.lang.Math.fma(_t9, _t5, _t10 * _t8);
        dd[4] = java.lang.Math.fma(_t10, _t5, _t9 * -_t8);
        dd[5] = java.lang.Math.fma(_t11, _t5, _t12 * _t8);
        dd[6] = java.lang.Math.fma(_t12, _t5, _t11 * -_t8);
        dd[7] = 1.0f;
        dd[8] = 1.0f;
        dd[9] = 1.0f;
        return this;
    }

    /** {@code makeRotationXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatTransform makeRotationXYZ_mulAdd(float angleX, float angleY, float angleZ) {
        float[] dd = this.data;
        float _t0 = 0.5f * angleX;
        float _t1 = 0.5f * angleY;
        float _t2 = 0.5f * angleZ;
        float _t3 = Math.sinWithCos(_t0);
        float _t4 = Math.cosWithSin(_t1);
        float _t5 = Math.cosWithSin(_t2);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t0);
        float _t8 = Math.sinWithCos(_t2);
        float _t9 = _t3 * _t4;
        float _t10 = _t6 * _t7;
        float _t11 = _t3 * _t6;
        float _t12 = _t7 * _t4;
        dd[0] = 0.0f;
        dd[1] = 0.0f;
        dd[2] = 0.0f;
        dd[3] = _t9 * _t5 + _t10 * _t8;
        dd[4] = _t10 * _t5 - _t9 * _t8;
        dd[5] = _t11 * _t5 + _t12 * _t8;
        dd[6] = _t12 * _t5 - _t11 * _t8;
        dd[7] = 1.0f;
        dd[8] = 1.0f;
        dd[9] = 1.0f;
        return this;
    }

    /**
     * Set this transform to a rotation of {@code angleX}, {@code angleZ} and {@code angleY} radians
     * about the X, Z and Y axes, in that order (intrinsic rotations, each about the axes the
     * previous ones turned: the matrix product {@code Rx * Rz * Ry}, so a vector is rotated about
     * the fixed Y axis first, then Z, then X).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @return this
     */
    @Mutated public FloatTransform makeRotationXZY(float angleX, float angleZ, float angleY) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeRotationXZY_mulAdd(angleX, angleZ, angleY);
        float[] dd = this.data;
        float _t0 = 0.5f * angleX;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleY;
        float _t3 = Math.sinWithCos(_t0);
        float _t4 = Math.cosWithSin(_t1);
        float _t5 = Math.cosWithSin(_t2);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t0);
        float _t8 = Math.sinWithCos(_t2);
        float _t9 = _t3 * _t4;
        float _t10 = _t6 * _t7;
        float _t11 = _t7 * _t4;
        float _t12 = _t3 * _t6;
        dd[0] = 0.0f;
        dd[1] = 0.0f;
        dd[2] = 0.0f;
        dd[3] = java.lang.Math.fma(_t9, _t5, -(_t10 * _t8));
        dd[4] = java.lang.Math.fma(_t11, _t8, -(_t12 * _t5));
        dd[5] = java.lang.Math.fma(_t9, _t8, _t10 * _t5);
        dd[6] = java.lang.Math.fma(_t12, _t8, _t11 * _t5);
        dd[7] = 1.0f;
        dd[8] = 1.0f;
        dd[9] = 1.0f;
        return this;
    }

    /** {@code makeRotationXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatTransform makeRotationXZY_mulAdd(float angleX, float angleZ, float angleY) {
        float[] dd = this.data;
        float _t0 = 0.5f * angleX;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleY;
        float _t3 = Math.sinWithCos(_t0);
        float _t4 = Math.cosWithSin(_t1);
        float _t5 = Math.cosWithSin(_t2);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t0);
        float _t8 = Math.sinWithCos(_t2);
        float _t9 = _t3 * _t4;
        float _t10 = _t6 * _t7;
        float _t11 = _t7 * _t4;
        float _t12 = _t3 * _t6;
        dd[0] = 0.0f;
        dd[1] = 0.0f;
        dd[2] = 0.0f;
        dd[3] = _t9 * _t5 - _t10 * _t8;
        dd[4] = _t11 * _t8 - _t12 * _t5;
        dd[5] = _t9 * _t8 + _t10 * _t5;
        dd[6] = _t12 * _t8 + _t11 * _t5;
        dd[7] = 1.0f;
        dd[8] = 1.0f;
        dd[9] = 1.0f;
        return this;
    }

    /**
     * Set this transform to a rotation of {@code angle} radians about the Y axis.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return this
     */
    @Mutated public FloatTransform makeRotationY(float angle) {
        float[] dd = this.data;
        float _t0 = 0.5f * angle;
        VEC_2.intoArray(dd, 0);
        dd[4] = Math.sinWithCos(_t0);
        dd[5] = 0.0f;
        dd[6] = Math.cosWithSin(_t0);
        dd[7] = 1.0f;
        dd[8] = 1.0f;
        dd[9] = 1.0f;
        return this;
    }

    /**
     * Set this transform to a rotation of {@code angleY}, {@code angleX} and {@code angleZ} radians
     * about the Y, X and Z axes, in that order (intrinsic rotations, each about the axes the
     * previous ones turned: the matrix product {@code Ry * Rx * Rz}, so a vector is rotated about
     * the fixed Z axis first, then X, then Y).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @return this
     */
    @Mutated public FloatTransform makeRotationYXZ(float angleY, float angleX, float angleZ) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeRotationYXZ_mulAdd(angleY, angleX, angleZ);
        float[] dd = this.data;
        float _t0 = 0.5f * angleX;
        float _t1 = 0.5f * angleY;
        float _t2 = 0.5f * angleZ;
        float _t3 = Math.sinWithCos(_t0);
        float _t4 = Math.cosWithSin(_t1);
        float _t5 = Math.cosWithSin(_t2);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t0);
        float _t8 = Math.sinWithCos(_t2);
        float _t9 = _t3 * _t4;
        float _t10 = _t6 * _t7;
        float _t11 = _t7 * _t4;
        float _t12 = _t3 * _t6;
        dd[0] = 0.0f;
        dd[1] = 0.0f;
        dd[2] = 0.0f;
        dd[3] = java.lang.Math.fma(_t9, _t5, _t10 * _t8);
        dd[4] = java.lang.Math.fma(_t10, _t5, -(_t9 * _t8));
        dd[5] = java.lang.Math.fma(_t11, _t8, -(_t12 * _t5));
        dd[6] = java.lang.Math.fma(_t12, _t8, _t11 * _t5);
        dd[7] = 1.0f;
        dd[8] = 1.0f;
        dd[9] = 1.0f;
        return this;
    }

    /** {@code makeRotationYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatTransform makeRotationYXZ_mulAdd(float angleY, float angleX, float angleZ) {
        float[] dd = this.data;
        float _t0 = 0.5f * angleX;
        float _t1 = 0.5f * angleY;
        float _t2 = 0.5f * angleZ;
        float _t3 = Math.sinWithCos(_t0);
        float _t4 = Math.cosWithSin(_t1);
        float _t5 = Math.cosWithSin(_t2);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t0);
        float _t8 = Math.sinWithCos(_t2);
        float _t9 = _t3 * _t4;
        float _t10 = _t6 * _t7;
        float _t11 = _t7 * _t4;
        float _t12 = _t3 * _t6;
        dd[0] = 0.0f;
        dd[1] = 0.0f;
        dd[2] = 0.0f;
        dd[3] = _t9 * _t5 + _t10 * _t8;
        dd[4] = _t10 * _t5 - _t9 * _t8;
        dd[5] = _t11 * _t8 - _t12 * _t5;
        dd[6] = _t12 * _t8 + _t11 * _t5;
        dd[7] = 1.0f;
        dd[8] = 1.0f;
        dd[9] = 1.0f;
        return this;
    }

    /**
     * Set this transform to a rotation of {@code angleY}, {@code angleZ} and {@code angleX} radians
     * about the Y, Z and X axes, in that order (intrinsic rotations, each about the axes the
     * previous ones turned: the matrix product {@code Ry * Rz * Rx}, so a vector is rotated about
     * the fixed X axis first, then Z, then Y).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleX the angle in radians to rotate about the X axis
     * @return this
     */
    @Mutated public FloatTransform makeRotationYZX(float angleY, float angleZ, float angleX) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeRotationYZX_mulAdd(angleY, angleZ, angleX);
        float[] dd = this.data;
        float _t0 = 0.5f * angleY;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleX;
        float _t3 = Math.sinWithCos(_t0);
        float _t4 = Math.sinWithCos(_t1);
        float _t5 = Math.cosWithSin(_t2);
        float _t6 = Math.cosWithSin(_t0);
        float _t7 = Math.cosWithSin(_t1);
        float _t8 = Math.sinWithCos(_t2);
        float _t9 = _t3 * _t4;
        float _t10 = _t6 * _t7;
        float _t11 = _t3 * _t7;
        float _t12 = _t4 * _t6;
        dd[0] = 0.0f;
        dd[1] = 0.0f;
        dd[2] = 0.0f;
        dd[3] = java.lang.Math.fma(_t9, _t5, _t10 * _t8);
        dd[4] = java.lang.Math.fma(_t11, _t5, _t12 * _t8);
        dd[5] = java.lang.Math.fma(_t12, _t5, _t11 * -_t8);
        dd[6] = java.lang.Math.fma(_t10, _t5, _t9 * -_t8);
        dd[7] = 1.0f;
        dd[8] = 1.0f;
        dd[9] = 1.0f;
        return this;
    }

    /** {@code makeRotationYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatTransform makeRotationYZX_mulAdd(float angleY, float angleZ, float angleX) {
        float[] dd = this.data;
        float _t0 = 0.5f * angleY;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleX;
        float _t3 = Math.sinWithCos(_t0);
        float _t4 = Math.sinWithCos(_t1);
        float _t5 = Math.cosWithSin(_t2);
        float _t6 = Math.cosWithSin(_t0);
        float _t7 = Math.cosWithSin(_t1);
        float _t8 = Math.sinWithCos(_t2);
        float _t9 = _t3 * _t4;
        float _t10 = _t6 * _t7;
        float _t11 = _t3 * _t7;
        float _t12 = _t4 * _t6;
        dd[0] = 0.0f;
        dd[1] = 0.0f;
        dd[2] = 0.0f;
        dd[3] = _t9 * _t5 + _t10 * _t8;
        dd[4] = _t11 * _t5 + _t12 * _t8;
        dd[5] = _t12 * _t5 - _t11 * _t8;
        dd[6] = _t10 * _t5 - _t9 * _t8;
        dd[7] = 1.0f;
        dd[8] = 1.0f;
        dd[9] = 1.0f;
        return this;
    }

    /**
     * Set this transform to a rotation of {@code angle} radians about the Z axis.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return this
     */
    @Mutated public FloatTransform makeRotationZ(float angle) {
        float[] dd = this.data;
        float _t0 = 0.5f * angle;
        VEC_2.intoArray(dd, 0);
        dd[4] = 0.0f;
        dd[5] = Math.sinWithCos(_t0);
        dd[6] = Math.cosWithSin(_t0);
        dd[7] = 1.0f;
        dd[8] = 1.0f;
        dd[9] = 1.0f;
        return this;
    }

    /**
     * Set this transform to a rotation of {@code angleZ}, {@code angleX} and {@code angleY} radians
     * about the Z, X and Y axes, in that order (intrinsic rotations, each about the axes the
     * previous ones turned: the matrix product {@code Rz * Rx * Ry}, so a vector is rotated about
     * the fixed Y axis first, then X, then Z).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @return this
     */
    @Mutated public FloatTransform makeRotationZXY(float angleZ, float angleX, float angleY) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeRotationZXY_mulAdd(angleZ, angleX, angleY);
        float[] dd = this.data;
        float _t0 = 0.5f * angleX;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleY;
        float _t3 = Math.sinWithCos(_t0);
        float _t4 = Math.cosWithSin(_t1);
        float _t5 = Math.cosWithSin(_t2);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t0);
        float _t8 = Math.sinWithCos(_t2);
        float _t9 = _t3 * _t4;
        float _t10 = _t6 * _t7;
        float _t11 = _t3 * _t6;
        float _t12 = _t7 * _t4;
        dd[0] = 0.0f;
        dd[1] = 0.0f;
        dd[2] = 0.0f;
        dd[3] = java.lang.Math.fma(_t9, _t5, _t10 * -_t8);
        dd[4] = java.lang.Math.fma(_t11, _t5, _t12 * _t8);
        dd[5] = java.lang.Math.fma(_t9, _t8, _t10 * _t5);
        dd[6] = java.lang.Math.fma(_t12, _t5, _t11 * -_t8);
        dd[7] = 1.0f;
        dd[8] = 1.0f;
        dd[9] = 1.0f;
        return this;
    }

    /** {@code makeRotationZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatTransform makeRotationZXY_mulAdd(float angleZ, float angleX, float angleY) {
        float[] dd = this.data;
        float _t0 = 0.5f * angleX;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleY;
        float _t3 = Math.sinWithCos(_t0);
        float _t4 = Math.cosWithSin(_t1);
        float _t5 = Math.cosWithSin(_t2);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t0);
        float _t8 = Math.sinWithCos(_t2);
        float _t9 = _t3 * _t4;
        float _t10 = _t6 * _t7;
        float _t11 = _t3 * _t6;
        float _t12 = _t7 * _t4;
        dd[0] = 0.0f;
        dd[1] = 0.0f;
        dd[2] = 0.0f;
        dd[3] = _t9 * _t5 - _t10 * _t8;
        dd[4] = _t11 * _t5 + _t12 * _t8;
        dd[5] = _t9 * _t8 + _t10 * _t5;
        dd[6] = _t12 * _t5 - _t11 * _t8;
        dd[7] = 1.0f;
        dd[8] = 1.0f;
        dd[9] = 1.0f;
        return this;
    }

    /**
     * Set this transform to a rotation of {@code angleZ}, {@code angleY} and {@code angleX} radians
     * about the Z, Y and X axes, in that order (intrinsic rotations, each about the axes the
     * previous ones turned: the matrix product {@code Rz * Ry * Rx}, so a vector is rotated about
     * the fixed X axis first, then Y, then Z).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleX the angle in radians to rotate about the X axis
     * @return this
     */
    @Mutated public FloatTransform makeRotationZYX(float angleZ, float angleY, float angleX) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeRotationZYX_mulAdd(angleZ, angleY, angleX);
        float[] dd = this.data;
        float _t0 = 0.5f * angleY;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleX;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.cosWithSin(_t1);
        float _t5 = Math.sinWithCos(_t2);
        float _t6 = Math.sinWithCos(_t0);
        float _t7 = Math.sinWithCos(_t1);
        float _t8 = Math.cosWithSin(_t2);
        float _t9 = _t3 * _t4;
        float _t10 = _t6 * _t7;
        float _t11 = _t6 * _t4;
        float _t12 = _t7 * _t3;
        dd[0] = 0.0f;
        dd[1] = 0.0f;
        dd[2] = 0.0f;
        dd[3] = java.lang.Math.fma(_t9, _t5, -(_t10 * _t8));
        dd[4] = java.lang.Math.fma(_t11, _t8, _t12 * _t5);
        dd[5] = java.lang.Math.fma(_t12, _t8, -(_t11 * _t5));
        dd[6] = java.lang.Math.fma(_t10, _t5, _t9 * _t8);
        dd[7] = 1.0f;
        dd[8] = 1.0f;
        dd[9] = 1.0f;
        return this;
    }

    /** {@code makeRotationZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatTransform makeRotationZYX_mulAdd(float angleZ, float angleY, float angleX) {
        float[] dd = this.data;
        float _t0 = 0.5f * angleY;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleX;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.cosWithSin(_t1);
        float _t5 = Math.sinWithCos(_t2);
        float _t6 = Math.sinWithCos(_t0);
        float _t7 = Math.sinWithCos(_t1);
        float _t8 = Math.cosWithSin(_t2);
        float _t9 = _t3 * _t4;
        float _t10 = _t6 * _t7;
        float _t11 = _t6 * _t4;
        float _t12 = _t7 * _t3;
        dd[0] = 0.0f;
        dd[1] = 0.0f;
        dd[2] = 0.0f;
        dd[3] = _t9 * _t5 - _t10 * _t8;
        dd[4] = _t11 * _t8 + _t12 * _t5;
        dd[5] = _t12 * _t8 - _t11 * _t5;
        dd[6] = _t10 * _t5 + _t9 * _t8;
        dd[7] = 1.0f;
        dd[8] = 1.0f;
        dd[9] = 1.0f;
        return this;
    }

    /**
     * Set this transform to a scaling by {@code scale}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param scale the scale factors
     * @return this
     */
    @Mutated public FloatTransform makeScaling(Float3R scale) {
        float[] scaleData = ((Float3Impl) scale).data;
        float scaleX = scaleData[0];
        float scaleY = scaleData[1];
        float scaleZ = scaleData[2];
        float[] dd = this.data;
        VEC_2.intoArray(dd, 0);
        dd[4] = 0.0f;
        dd[5] = 0.0f;
        dd[6] = 1.0f;
        dd[7] = scaleX;
        dd[8] = scaleY;
        dd[9] = scaleZ;
        return this;
    }

    /**
     * Set this transform to a scaling by ({@code scaleX}, {@code scaleY}, {@code scaleZ}).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param scaleX the {@code x} component of the vector {@code (scaleX, scaleY, scaleZ)}
     * @param scaleY the {@code y} component of the vector {@code (scaleX, scaleY, scaleZ)}
     * @param scaleZ the {@code z} component of the vector {@code (scaleX, scaleY, scaleZ)}
     * @return this
     */
    @Mutated public FloatTransform makeScaling(float scaleX, float scaleY, float scaleZ) {
        float[] dd = this.data;
        VEC_2.intoArray(dd, 0);
        dd[4] = 0.0f;
        dd[5] = 0.0f;
        dd[6] = 1.0f;
        dd[7] = scaleX;
        dd[8] = scaleY;
        dd[9] = scaleZ;
        return this;
    }

    /**
     * Set this transform to a scaling by {@code scale}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param scale the scale factor
     * @return this
     */
    @Mutated public FloatTransform makeScaling(float scale) {
        float[] dd = this.data;
        VEC_2.intoArray(dd, 0);
        dd[4] = 0.0f;
        dd[5] = 0.0f;
        dd[6] = 1.0f;
        dd[7] = scale;
        dd[8] = scale;
        dd[9] = scale;
        return this;
    }

    /**
     * Apply the rotation represented by the quaternion {@code rotation} to this transform and store
     * the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this transform and {@code R} is the rotation.
     * In {@code M * R * v}, {@code R} acts first.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * Valid input: {@code rotation} must have unit length.
     *
     * @param rotation the rotation to apply
     * @param dest the destination
     * @return dest
     */
    public FloatTransform rotate(FloatQuatR rotation, @Mutated FloatTransform dest) {
        float[] rotationData = ((FloatQuatImpl) rotation).data;
        float rotationX = rotationData[0];
        float rotationY = rotationData[1];
        float rotationZ = rotationData[2];
        float rotationW = rotationData[3];
        if (!org.joml2.internal.FmaSwitch.ON) return rotate_mulAdd(rotationX, rotationY, rotationZ, rotationW, dest);
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(rotationX, _rd3, rotationW * _rd0) + java.lang.Math.fma(rotationZ, _rd1, -(rotationY * _rd2));
        dd[4] = java.lang.Math.fma(rotationY, _rd3, rotationW * _rd1) + java.lang.Math.fma(rotationX, _rd2, rotationZ * -_rd0);
        dd[5] = java.lang.Math.fma(rotationZ, _rd3, rotationW * _rd2) + java.lang.Math.fma(rotationY, _rd0, -(rotationX * _rd1));
        dd[6] = java.lang.Math.fma(rotationW, _rd3, rotationX * -_rd0) - java.lang.Math.fma(rotationY, _rd1, rotationZ * _rd2);
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Apply the rotation represented by the quaternion {@code rotation} to this transform and store
     * the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this transform and {@code R} is the rotation.
     * In {@code M * R * v}, {@code R} acts first.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: {@code rotation} must have unit length.
     *
     * @param rotation the rotation to apply
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform rotate(FloatQuatR rotation, @Mutated DoubleTransform dest) {
        float[] rotationData = ((FloatQuatImpl) rotation).data;
        float rotationX = rotationData[0];
        float rotationY = rotationData[1];
        float rotationZ = rotationData[2];
        float rotationW = rotationData[3];
        if (!org.joml2.internal.FmaSwitch.ON) return rotate_mulAdd(rotationX, rotationY, rotationZ, rotationW, dest);
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(rotationX, sd[6], rotationW * sd[3]) + java.lang.Math.fma(rotationZ, sd[4], -(rotationY * sd[5]));
        dd[4] = java.lang.Math.fma(rotationY, sd[6], rotationW * sd[4]) + java.lang.Math.fma(rotationX, sd[5], rotationZ * -sd[3]);
        dd[5] = java.lang.Math.fma(rotationZ, sd[6], rotationW * sd[5]) + java.lang.Math.fma(rotationY, sd[3], -(rotationX * sd[4]));
        dd[6] = java.lang.Math.fma(rotationW, sd[6], rotationX * -sd[3]) - java.lang.Math.fma(rotationY, sd[4], rotationZ * sd[5]);
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Apply the rotation represented by the quaternion ({@code rotationX}, {@code rotationY},
     * {@code rotationZ}, {@code rotationW}) to this transform and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this transform and {@code R} is the rotation.
     * In {@code M * R * v}, {@code R} acts first.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * Valid input: {@code (rotationX, rotationY, rotationZ, rotationW)} must have unit length.
     *
     * @param rotationX the {@code x} component of the quaternion
     *        {@code (rotationX, rotationY, rotationZ, rotationW)}
     * @param rotationY the {@code y} component of the quaternion
     *        {@code (rotationX, rotationY, rotationZ, rotationW)}
     * @param rotationZ the {@code z} component of the quaternion
     *        {@code (rotationX, rotationY, rotationZ, rotationW)}
     * @param rotationW the {@code w} component of the quaternion
     *        {@code (rotationX, rotationY, rotationZ, rotationW)}
     * @param dest the destination
     * @return dest
     */
    public FloatTransform rotate(float rotationX, float rotationY, float rotationZ, float rotationW, @Mutated FloatTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotate_mulAdd(rotationX, rotationY, rotationZ, rotationW, dest);
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(rotationX, _rd3, rotationW * _rd0) + java.lang.Math.fma(rotationZ, _rd1, -(rotationY * _rd2));
        dd[4] = java.lang.Math.fma(rotationY, _rd3, rotationW * _rd1) + java.lang.Math.fma(rotationX, _rd2, rotationZ * -_rd0);
        dd[5] = java.lang.Math.fma(rotationZ, _rd3, rotationW * _rd2) + java.lang.Math.fma(rotationY, _rd0, -(rotationX * _rd1));
        dd[6] = java.lang.Math.fma(rotationW, _rd3, rotationX * -_rd0) - java.lang.Math.fma(rotationY, _rd1, rotationZ * _rd2);
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /** {@code rotate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatTransform rotate_mulAdd(float rotationX, float rotationY, float rotationZ, float rotationW, @Mutated FloatTransform dest) {
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = rotationX * _rd3 + rotationW * _rd0 + (rotationZ * _rd1 - rotationY * _rd2);
        dd[4] = rotationY * _rd3 + rotationW * _rd1 + (rotationX * _rd2 - rotationZ * _rd0);
        dd[5] = rotationZ * _rd3 + rotationW * _rd2 + (rotationY * _rd0 - rotationX * _rd1);
        dd[6] = rotationW * _rd3 - rotationX * _rd0 - (rotationY * _rd1 + rotationZ * _rd2);
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Apply the rotation represented by the quaternion ({@code rotationX}, {@code rotationY},
     * {@code rotationZ}, {@code rotationW}) to this transform and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this transform and {@code R} is the rotation.
     * In {@code M * R * v}, {@code R} acts first.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: {@code (rotationX, rotationY, rotationZ, rotationW)} must have unit length.
     *
     * @param rotationX the {@code x} component of the quaternion
     *        {@code (rotationX, rotationY, rotationZ, rotationW)}
     * @param rotationY the {@code y} component of the quaternion
     *        {@code (rotationX, rotationY, rotationZ, rotationW)}
     * @param rotationZ the {@code z} component of the quaternion
     *        {@code (rotationX, rotationY, rotationZ, rotationW)}
     * @param rotationW the {@code w} component of the quaternion
     *        {@code (rotationX, rotationY, rotationZ, rotationW)}
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform rotate(float rotationX, float rotationY, float rotationZ, float rotationW, @Mutated DoubleTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotate_mulAdd(rotationX, rotationY, rotationZ, rotationW, dest);
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(rotationX, sd[6], rotationW * sd[3]) + java.lang.Math.fma(rotationZ, sd[4], -(rotationY * sd[5]));
        dd[4] = java.lang.Math.fma(rotationY, sd[6], rotationW * sd[4]) + java.lang.Math.fma(rotationX, sd[5], rotationZ * -sd[3]);
        dd[5] = java.lang.Math.fma(rotationZ, sd[6], rotationW * sd[5]) + java.lang.Math.fma(rotationY, sd[3], -(rotationX * sd[4]));
        dd[6] = java.lang.Math.fma(rotationW, sd[6], rotationX * -sd[3]) - java.lang.Math.fma(rotationY, sd[4], rotationZ * sd[5]);
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /** {@code rotate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleTransform rotate_mulAdd(float rotationX, float rotationY, float rotationZ, float rotationW, @Mutated DoubleTransform dest) {
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = rotationX * sd[6] + rotationW * sd[3] + (rotationZ * sd[4] - rotationY * sd[5]);
        dd[4] = rotationY * sd[6] + rotationW * sd[4] + (rotationX * sd[5] - rotationZ * sd[3]);
        dd[5] = rotationZ * sd[6] + rotationW * sd[5] + (rotationY * sd[3] - rotationX * sd[4]);
        dd[6] = rotationW * sd[6] - rotationX * sd[3] - (rotationY * sd[4] + rotationZ * sd[5]);
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Apply a rotation of {@code angle} radians about the axis {@code axis} to this transform and
     * store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this transform and {@code R} is the rotation.
     * In {@code M * R * v}, {@code R} acts first.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * Valid input: {@code axis} must have unit length.
     *
     * @param angle the angle in radians
     * @param axis the rotation axis
     * @param dest the destination
     * @return dest
     */
    public FloatTransform rotateAxis(float angle, Float3R axis, @Mutated FloatTransform dest) {
        float[] axisData = ((Float3Impl) axis).data;
        float axisX = axisData[0];
        float axisY = axisData[1];
        float axisZ = axisData[2];
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return rotateX(axisX * angle, dest);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return rotateY(axisY * angle, dest);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return rotateZ(axisZ * angle, dest);
        if (!org.joml2.internal.FmaSwitch.ON) return rotateAxis_mulAdd(angle, axisX, axisY, axisZ, dest);
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(_rd0, _t1, java.lang.Math.fma(axisX, _rd3, java.lang.Math.fma(axisZ, _rd1, -(axisY * _rd2))) * _t2);
        return rotateAxis_s8fb069da_1_fma(axisX, axisY, axisZ, dest, sd, dd, _t1, _t2, _rd0, _rd1, _rd2, _rd3);
    }

    /**
     * Apply a rotation of {@code angle} radians about the axis {@code axis} to this transform and
     * store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this transform and {@code R} is the rotation.
     * In {@code M * R * v}, {@code R} acts first.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: {@code axis} must have unit length.
     *
     * @param angle the angle in radians
     * @param axis the rotation axis
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform rotateAxis(float angle, Float3R axis, @Mutated DoubleTransform dest) {
        float[] axisData = ((Float3Impl) axis).data;
        return rotateAxis(angle, axisData[0], axisData[1], axisData[2], dest);
    }

    /**
     * Apply a rotation of {@code angle} radians about the axis ({@code axisX}, {@code axisY},
     * {@code axisZ}) to this transform and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this transform and {@code R} is the rotation.
     * In {@code M * R * v}, {@code R} acts first.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * Valid input: {@code (axisX, axisY, axisZ)} must have unit length.
     *
     * @param angle the angle in radians
     * @param axisX the {@code x} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @param axisY the {@code y} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @param axisZ the {@code z} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @param dest the destination
     * @return dest
     */
    public FloatTransform rotateAxis(float angle, float axisX, float axisY, float axisZ, @Mutated FloatTransform dest) {
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return rotateX(axisX * angle, dest);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return rotateY(axisY * angle, dest);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return rotateZ(axisZ * angle, dest);
        if (!org.joml2.internal.FmaSwitch.ON) return rotateAxis_mulAdd(angle, axisX, axisY, axisZ, dest);
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(_rd0, _t1, java.lang.Math.fma(axisX, _rd3, java.lang.Math.fma(axisZ, _rd1, -(axisY * _rd2))) * _t2);
        return rotateAxis_s8fb069da_1_fma(axisX, axisY, axisZ, dest, sd, dd, _t1, _t2, _rd0, _rd1, _rd2, _rd3);
    }

    /** {@code rotateAxis} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatTransform rotateAxis_mulAdd(float angle, float axisX, float axisY, float axisZ, @Mutated FloatTransform dest) {
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = _rd0 * _t1 + (axisX * _rd3 + (axisZ * _rd1 - axisY * _rd2)) * _t2;
        dd[4] = _rd1 * _t1 + (axisY * _rd3 + (axisX * _rd2 - axisZ * _rd0)) * _t2;
        dd[5] = _rd2 * _t1 + (axisZ * _rd3 + (axisY * _rd0 - axisX * _rd1)) * _t2;
        dd[6] = _rd3 * _t1 - (axisZ * _rd2 + (axisX * _rd0 + axisY * _rd1)) * _t2;
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /** Piece 2 of {@code rotateAxis}, split to fit the inline budget; reached only through it. */
    private FloatTransform rotateAxis_s8fb069da_1_fma(float axisX, float axisY, float axisZ, FloatTransform dest, float[] sd, float[] dd, float _t1, float _t2, float _rd0, float _rd1, float _rd2, float _rd3) {
        dd[4] = java.lang.Math.fma(_rd1, _t1, java.lang.Math.fma(axisY, _rd3, java.lang.Math.fma(axisX, _rd2, -(axisZ * _rd0))) * _t2);
        dd[5] = java.lang.Math.fma(_rd2, _t1, java.lang.Math.fma(axisZ, _rd3, java.lang.Math.fma(axisY, _rd0, -(axisX * _rd1))) * _t2);
        dd[6] = java.lang.Math.fma(_rd3, _t1, -java.lang.Math.fma(axisZ, _rd2, java.lang.Math.fma(axisX, _rd0, axisY * _rd1)) * _t2);
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Apply a rotation of {@code angle} radians about the axis ({@code axisX}, {@code axisY},
     * {@code axisZ}) to this transform and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this transform and {@code R} is the rotation.
     * In {@code M * R * v}, {@code R} acts first.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: {@code (axisX, axisY, axisZ)} must have unit length.
     *
     * @param angle the angle in radians
     * @param axisX the {@code x} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @param axisY the {@code y} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @param axisZ the {@code z} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform rotateAxis(float angle, float axisX, float axisY, float axisZ, @Mutated DoubleTransform dest) {
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return rotateX(axisX * angle, dest);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return rotateY(axisY * angle, dest);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return rotateZ(axisZ * angle, dest);
        if (!org.joml2.internal.FmaSwitch.ON) return rotateAxis_mulAdd(angle, axisX, axisY, axisZ, dest);
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(sd[3], _t1, java.lang.Math.fma(axisX, sd[6], java.lang.Math.fma(axisZ, sd[4], -(axisY * sd[5]))) * _t2);
        dd[4] = java.lang.Math.fma(sd[4], _t1, java.lang.Math.fma(axisY, sd[6], java.lang.Math.fma(axisX, sd[5], -(axisZ * sd[3]))) * _t2);
        return rotateAxis_se932841d_1_fma(axisX, axisY, axisZ, dest, sd, dd, _t1, _t2);
    }

    /** {@code rotateAxis} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleTransform rotateAxis_mulAdd(float angle, float axisX, float axisY, float axisZ, @Mutated DoubleTransform dest) {
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = sd[3] * _t1 + (axisX * sd[6] + (axisZ * sd[4] - axisY * sd[5])) * _t2;
        dd[4] = sd[4] * _t1 + (axisY * sd[6] + (axisX * sd[5] - axisZ * sd[3])) * _t2;
        dd[5] = sd[5] * _t1 + (axisZ * sd[6] + (axisY * sd[3] - axisX * sd[4])) * _t2;
        dd[6] = sd[6] * _t1 - (axisZ * sd[5] + (axisX * sd[3] + axisY * sd[4])) * _t2;
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /** Piece 2 of {@code rotateAxis}, split to fit the inline budget; reached only through it. */
    private DoubleTransform rotateAxis_se932841d_1_fma(float axisX, float axisY, float axisZ, DoubleTransform dest, float[] sd, double[] dd, float _t1, float _t2) {
        dd[5] = java.lang.Math.fma(sd[5], _t1, java.lang.Math.fma(axisZ, sd[6], java.lang.Math.fma(axisY, sd[3], -(axisX * sd[4]))) * _t2);
        dd[6] = java.lang.Math.fma(sd[6], _t1, -java.lang.Math.fma(axisZ, sd[5], java.lang.Math.fma(axisX, sd[3], axisY * sd[4])) * _t2);
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Apply a rotation of {@code angle} radians about the X axis to this transform and store the
     * result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this transform and {@code R} is the rotation.
     * In {@code M * R * v}, {@code R} acts first.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @param dest the destination
     * @return dest
     */
    public FloatTransform rotateX(float angle, @Mutated FloatTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateX_mulAdd(angle, dest);
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(_rd0, _t1, _rd3 * _t2);
        dd[4] = java.lang.Math.fma(_rd1, _t1, _rd2 * _t2);
        dd[5] = java.lang.Math.fma(_rd2, _t1, -(_rd1 * _t2));
        dd[6] = java.lang.Math.fma(_rd3, _t1, -(_rd0 * _t2));
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /** {@code rotateX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatTransform rotateX_mulAdd(float angle, @Mutated FloatTransform dest) {
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = _rd0 * _t1 + _rd3 * _t2;
        dd[4] = _rd1 * _t1 + _rd2 * _t2;
        dd[5] = _rd2 * _t1 - _rd1 * _t2;
        dd[6] = _rd3 * _t1 - _rd0 * _t2;
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Apply a rotation of {@code angle} radians about the X axis to this transform and store the
     * result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this transform and {@code R} is the rotation.
     * In {@code M * R * v}, {@code R} acts first.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform rotateX(float angle, @Mutated DoubleTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateX_mulAdd(angle, dest);
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(sd[3], _t1, sd[6] * _t2);
        dd[4] = java.lang.Math.fma(sd[4], _t1, sd[5] * _t2);
        dd[5] = java.lang.Math.fma(sd[5], _t1, -(sd[4] * _t2));
        dd[6] = java.lang.Math.fma(sd[6], _t1, -(sd[3] * _t2));
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /** {@code rotateX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleTransform rotateX_mulAdd(float angle, @Mutated DoubleTransform dest) {
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = sd[3] * _t1 + sd[6] * _t2;
        dd[4] = sd[4] * _t1 + sd[5] * _t2;
        dd[5] = sd[5] * _t1 - sd[4] * _t2;
        dd[6] = sd[6] * _t1 - sd[3] * _t2;
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Apply a rotation of {@code angleX}, {@code angleY} and {@code angleZ} radians about the X, Y
     * and Z axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rx * Ry * Rz}, so a vector is rotated about the fixed Z axis first,
     * then Y, then X), to this transform and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this transform and {@code R} is the rotation.
     * In {@code M * R * v}, {@code R} acts first.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param dest the destination
     * @return dest
     */
    public FloatTransform rotateXYZ(float angleX, float angleY, float angleZ, @Mutated FloatTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateXYZ_mulAdd(angleX, angleY, angleZ, dest);
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _t0 = 0.5f * angleX;
        float _t1 = 0.5f * angleY;
        float _t2 = 0.5f * angleZ;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.sinWithCos(_t2);
        float _t8 = Math.cosWithSin(_t2);
        float _t15 = java.lang.Math.fma(sd[4], _t3, sd[5] * _t4);
        float _t16 = java.lang.Math.fma(sd[3], _t3, sd[6] * _t4);
        float _t17 = java.lang.Math.fma(sd[6], _t3, -(sd[3] * _t4));
        float _t18 = java.lang.Math.fma(sd[5], _t3, -(sd[4] * _t4));
        float _t25 = java.lang.Math.fma(_t15, _t5, _t17 * _t6);
        float _t27 = java.lang.Math.fma(_t16, _t5, _t18 * -_t6);
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(_t25, _t7, _t27 * _t8);
        dd[4] = java.lang.Math.fma(_t25, _t8, _t27 * -_t7);
        return rotateXYZ_s99db4da9_1_fma(dest, sd, dd, _t7, _t8, java.lang.Math.fma(_t16, _t6, _t18 * _t5), java.lang.Math.fma(_t17, _t5, _t15 * -_t6));
    }

    /** {@code rotateXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatTransform rotateXYZ_mulAdd(float angleX, float angleY, float angleZ, @Mutated FloatTransform dest) {
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _t0 = 0.5f * angleX;
        float _t1 = 0.5f * angleY;
        float _t2 = 0.5f * angleZ;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.sinWithCos(_t2);
        float _t8 = Math.cosWithSin(_t2);
        float _t15 = sd[4] * _t3 + sd[5] * _t4;
        float _t16 = sd[3] * _t3 + sd[6] * _t4;
        float _t17 = sd[6] * _t3 - sd[3] * _t4;
        float _t18 = sd[5] * _t3 - sd[4] * _t4;
        float _t25 = _t15 * _t5 + _t17 * _t6;
        float _t27 = _t16 * _t5 - _t18 * _t6;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = _t25 * _t7 + _t27 * _t8;
        dd[4] = _t25 * _t8 - _t27 * _t7;
        float _t26 = _t16 * _t6 + _t18 * _t5;
        float _t28 = _t17 * _t5 - _t15 * _t6;
        dd[5] = _t26 * _t8 + _t28 * _t7;
        dd[6] = _t28 * _t8 - _t26 * _t7;
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Piece 2 of {@code rotateXYZ}, split to fit the inline budget. Shared by the identical private
     * paths of {@code rotateXYZ} and {@code rotateYXZ}; reached only through them.
     */
    private FloatTransform rotateXYZ_s99db4da9_1_fma(FloatTransform dest, float[] sd, float[] dd, float _t7, float _t8, float _t26, float _t28) {
        dd[5] = java.lang.Math.fma(_t26, _t8, _t28 * _t7);
        dd[6] = java.lang.Math.fma(_t28, _t8, _t26 * -_t7);
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Apply a rotation of {@code angleX}, {@code angleY} and {@code angleZ} radians about the X, Y
     * and Z axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rx * Ry * Rz}, so a vector is rotated about the fixed Z axis first,
     * then Y, then X), to this transform and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this transform and {@code R} is the rotation.
     * In {@code M * R * v}, {@code R} acts first.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform rotateXYZ(float angleX, float angleY, float angleZ, @Mutated DoubleTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateXYZ_mulAdd(angleX, angleY, angleZ, dest);
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _t0 = 0.5f * angleX;
        float _t1 = 0.5f * angleY;
        float _t2 = 0.5f * angleZ;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.sinWithCos(_t2);
        float _t8 = Math.cosWithSin(_t2);
        float _t15 = java.lang.Math.fma(sd[4], _t3, sd[5] * _t4);
        float _t16 = java.lang.Math.fma(sd[3], _t3, sd[6] * _t4);
        float _t17 = java.lang.Math.fma(sd[6], _t3, -(sd[3] * _t4));
        float _t18 = java.lang.Math.fma(sd[5], _t3, -(sd[4] * _t4));
        float _t25 = java.lang.Math.fma(_t15, _t5, _t17 * _t6);
        float _t27 = java.lang.Math.fma(_t16, _t5, _t18 * -_t6);
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(_t25, _t7, _t27 * _t8);
        dd[4] = java.lang.Math.fma(_t25, _t8, _t27 * -_t7);
        return rotateXYZ_se7d3bf68_1_fma(dest, sd, dd, _t7, _t8, java.lang.Math.fma(_t16, _t6, _t18 * _t5), java.lang.Math.fma(_t17, _t5, _t15 * -_t6));
    }

    /** {@code rotateXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleTransform rotateXYZ_mulAdd(float angleX, float angleY, float angleZ, @Mutated DoubleTransform dest) {
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _t0 = 0.5f * angleX;
        float _t1 = 0.5f * angleY;
        float _t2 = 0.5f * angleZ;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.sinWithCos(_t2);
        float _t8 = Math.cosWithSin(_t2);
        float _t15 = sd[4] * _t3 + sd[5] * _t4;
        float _t16 = sd[3] * _t3 + sd[6] * _t4;
        float _t17 = sd[6] * _t3 - sd[3] * _t4;
        float _t18 = sd[5] * _t3 - sd[4] * _t4;
        float _t25 = _t15 * _t5 + _t17 * _t6;
        float _t27 = _t16 * _t5 - _t18 * _t6;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = _t25 * _t7 + _t27 * _t8;
        dd[4] = _t25 * _t8 - _t27 * _t7;
        return rotateXYZ_se7d3bf68_1_mulAdd(dest, sd, dd, _t7, _t8, _t16 * _t6 + _t18 * _t5, _t17 * _t5 - _t15 * _t6);
    }

    /**
     * Piece 2 of {@code rotateXYZ}, split to fit the inline budget. Shared by the identical private
     * paths of {@code rotateXYZ} and {@code rotateYXZ}; reached only through them.
     */
    private DoubleTransform rotateXYZ_se7d3bf68_1_fma(DoubleTransform dest, float[] sd, double[] dd, float _t7, float _t8, float _t26, float _t28) {
        dd[5] = java.lang.Math.fma(_t26, _t8, _t28 * _t7);
        dd[6] = java.lang.Math.fma(_t28, _t8, _t26 * -_t7);
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Piece 2 of {@code rotateXYZ}, split to fit the inline budget. Shared by the identical private
     * paths of {@code rotateXYZ} and {@code rotateYXZ}; reached only through them.
     */
    private DoubleTransform rotateXYZ_se7d3bf68_1_mulAdd(DoubleTransform dest, float[] sd, double[] dd, float _t7, float _t8, float _t26, float _t28) {
        dd[5] = _t26 * _t8 + _t28 * _t7;
        dd[6] = _t28 * _t8 - _t26 * _t7;
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Apply a rotation of {@code angleX}, {@code angleZ} and {@code angleY} radians about the X, Z
     * and Y axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rx * Rz * Ry}, so a vector is rotated about the fixed Y axis first,
     * then Z, then X), to this transform and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this transform and {@code R} is the rotation.
     * In {@code M * R * v}, {@code R} acts first.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @param dest the destination
     * @return dest
     */
    public FloatTransform rotateXZY(float angleX, float angleZ, float angleY, @Mutated FloatTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateXZY_mulAdd(angleX, angleZ, angleY, dest);
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _t0 = 0.5f * angleX;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleY;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _t15 = java.lang.Math.fma(sd[3], _t3, sd[6] * _t4);
        float _t16 = java.lang.Math.fma(sd[4], _t3, sd[5] * _t4);
        float _t17 = java.lang.Math.fma(sd[5], _t3, -(sd[4] * _t4));
        float _t18 = java.lang.Math.fma(sd[6], _t3, -(sd[3] * _t4));
        float _t25 = java.lang.Math.fma(_t15, _t5, _t16 * _t6);
        float _t27 = java.lang.Math.fma(_t17, _t5, _t18 * _t6);
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(_t25, _t7, _t27 * -_t8);
        return rotateXZY_s32fc2323_1_fma(dest, sd, dd, _t7, _t8, _t25, java.lang.Math.fma(_t16, _t5, _t15 * -_t6), _t27, java.lang.Math.fma(_t18, _t5, _t17 * -_t6));
    }

    /** {@code rotateXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatTransform rotateXZY_mulAdd(float angleX, float angleZ, float angleY, @Mutated FloatTransform dest) {
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _t0 = 0.5f * angleX;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleY;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _t15 = sd[3] * _t3 + sd[6] * _t4;
        float _t16 = sd[4] * _t3 + sd[5] * _t4;
        float _t17 = sd[5] * _t3 - sd[4] * _t4;
        float _t18 = sd[6] * _t3 - sd[3] * _t4;
        float _t25 = _t15 * _t5 + _t16 * _t6;
        float _t27 = _t17 * _t5 + _t18 * _t6;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = _t25 * _t7 - _t27 * _t8;
        float _t26 = _t16 * _t5 - _t15 * _t6;
        float _t28 = _t18 * _t5 - _t17 * _t6;
        dd[4] = _t26 * _t7 + _t28 * _t8;
        dd[5] = _t25 * _t8 + _t27 * _t7;
        dd[6] = _t28 * _t7 - _t26 * _t8;
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Piece 2 of {@code rotateXZY}, split to fit the inline budget. Shared by the identical private
     * paths of {@code rotateXZY} and {@code rotateZXY}; reached only through them.
     */
    private FloatTransform rotateXZY_s32fc2323_1_fma(FloatTransform dest, float[] sd, float[] dd, float _t7, float _t8, float _t25, float _t26, float _t27, float _t28) {
        dd[4] = java.lang.Math.fma(_t26, _t7, _t28 * _t8);
        dd[5] = java.lang.Math.fma(_t25, _t8, _t27 * _t7);
        dd[6] = java.lang.Math.fma(_t28, _t7, _t26 * -_t8);
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Apply a rotation of {@code angleX}, {@code angleZ} and {@code angleY} radians about the X, Z
     * and Y axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rx * Rz * Ry}, so a vector is rotated about the fixed Y axis first,
     * then Z, then X), to this transform and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this transform and {@code R} is the rotation.
     * In {@code M * R * v}, {@code R} acts first.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform rotateXZY(float angleX, float angleZ, float angleY, @Mutated DoubleTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateXZY_mulAdd(angleX, angleZ, angleY, dest);
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _t0 = 0.5f * angleX;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleY;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _t15 = java.lang.Math.fma(sd[3], _t3, sd[6] * _t4);
        float _t16 = java.lang.Math.fma(sd[4], _t3, sd[5] * _t4);
        float _t17 = java.lang.Math.fma(sd[5], _t3, -(sd[4] * _t4));
        float _t18 = java.lang.Math.fma(sd[6], _t3, -(sd[3] * _t4));
        float _t25 = java.lang.Math.fma(_t15, _t5, _t16 * _t6);
        float _t27 = java.lang.Math.fma(_t17, _t5, _t18 * _t6);
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(_t25, _t7, _t27 * -_t8);
        return rotateXZY_s2b40626_1_fma(dest, sd, dd, _t7, _t8, _t25, java.lang.Math.fma(_t16, _t5, _t15 * -_t6), _t27, java.lang.Math.fma(_t18, _t5, _t17 * -_t6));
    }

    /** {@code rotateXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleTransform rotateXZY_mulAdd(float angleX, float angleZ, float angleY, @Mutated DoubleTransform dest) {
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _t0 = 0.5f * angleX;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleY;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _t15 = sd[3] * _t3 + sd[6] * _t4;
        float _t16 = sd[4] * _t3 + sd[5] * _t4;
        float _t17 = sd[5] * _t3 - sd[4] * _t4;
        float _t18 = sd[6] * _t3 - sd[3] * _t4;
        float _t25 = _t15 * _t5 + _t16 * _t6;
        float _t27 = _t17 * _t5 + _t18 * _t6;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = _t25 * _t7 - _t27 * _t8;
        return rotateXZY_s2b40626_1_mulAdd(dest, sd, dd, _t7, _t8, _t25, _t16 * _t5 - _t15 * _t6, _t27, _t18 * _t5 - _t17 * _t6);
    }

    /**
     * Piece 2 of {@code rotateXZY}, split to fit the inline budget. Shared by the identical private
     * paths of {@code rotateXZY} and {@code rotateZXY}; reached only through them.
     */
    private DoubleTransform rotateXZY_s2b40626_1_fma(DoubleTransform dest, float[] sd, double[] dd, float _t7, float _t8, float _t25, float _t26, float _t27, float _t28) {
        dd[4] = java.lang.Math.fma(_t26, _t7, _t28 * _t8);
        dd[5] = java.lang.Math.fma(_t25, _t8, _t27 * _t7);
        dd[6] = java.lang.Math.fma(_t28, _t7, _t26 * -_t8);
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Piece 2 of {@code rotateXZY}, split to fit the inline budget. Shared by the identical private
     * paths of {@code rotateXZY} and {@code rotateZXY}; reached only through them.
     */
    private DoubleTransform rotateXZY_s2b40626_1_mulAdd(DoubleTransform dest, float[] sd, double[] dd, float _t7, float _t8, float _t25, float _t26, float _t27, float _t28) {
        dd[4] = _t26 * _t7 + _t28 * _t8;
        dd[5] = _t25 * _t8 + _t27 * _t7;
        dd[6] = _t28 * _t7 - _t26 * _t8;
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Apply a rotation of {@code angle} radians about the Y axis to this transform and store the
     * result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this transform and {@code R} is the rotation.
     * In {@code M * R * v}, {@code R} acts first.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @param dest the destination
     * @return dest
     */
    public FloatTransform rotateY(float angle, @Mutated FloatTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateY_mulAdd(angle, dest);
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(_rd0, _t1, -(_rd2 * _t2));
        dd[4] = java.lang.Math.fma(_rd1, _t1, _rd3 * _t2);
        dd[5] = java.lang.Math.fma(_rd0, _t2, _rd2 * _t1);
        dd[6] = java.lang.Math.fma(_rd3, _t1, -(_rd1 * _t2));
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /** {@code rotateY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatTransform rotateY_mulAdd(float angle, @Mutated FloatTransform dest) {
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = _rd0 * _t1 - _rd2 * _t2;
        dd[4] = _rd1 * _t1 + _rd3 * _t2;
        dd[5] = _rd0 * _t2 + _rd2 * _t1;
        dd[6] = _rd3 * _t1 - _rd1 * _t2;
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Apply a rotation of {@code angle} radians about the Y axis to this transform and store the
     * result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this transform and {@code R} is the rotation.
     * In {@code M * R * v}, {@code R} acts first.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform rotateY(float angle, @Mutated DoubleTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateY_mulAdd(angle, dest);
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(sd[3], _t1, -(sd[5] * _t2));
        dd[4] = java.lang.Math.fma(sd[4], _t1, sd[6] * _t2);
        dd[5] = java.lang.Math.fma(sd[3], _t2, sd[5] * _t1);
        dd[6] = java.lang.Math.fma(sd[6], _t1, -(sd[4] * _t2));
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /** {@code rotateY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleTransform rotateY_mulAdd(float angle, @Mutated DoubleTransform dest) {
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = sd[3] * _t1 - sd[5] * _t2;
        dd[4] = sd[4] * _t1 + sd[6] * _t2;
        dd[5] = sd[3] * _t2 + sd[5] * _t1;
        dd[6] = sd[6] * _t1 - sd[4] * _t2;
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Apply a rotation of {@code angleY}, {@code angleX} and {@code angleZ} radians about the Y, X
     * and Z axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Ry * Rx * Rz}, so a vector is rotated about the fixed Z axis first,
     * then X, then Y), to this transform and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this transform and {@code R} is the rotation.
     * In {@code M * R * v}, {@code R} acts first.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param dest the destination
     * @return dest
     */
    public FloatTransform rotateYXZ(float angleY, float angleX, float angleZ, @Mutated FloatTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateYXZ_mulAdd(angleY, angleX, angleZ, dest);
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _t0 = 0.5f * angleY;
        float _t1 = 0.5f * angleX;
        float _t2 = 0.5f * angleZ;
        float _t3 = Math.sinWithCos(_t0);
        float _t4 = Math.cosWithSin(_t0);
        float _t5 = Math.sinWithCos(_t1);
        float _t6 = Math.cosWithSin(_t1);
        float _t7 = Math.sinWithCos(_t2);
        float _t8 = Math.cosWithSin(_t2);
        float _t15 = java.lang.Math.fma(sd[3], _t3, sd[5] * _t4);
        float _t16 = java.lang.Math.fma(sd[4], _t4, sd[6] * _t3);
        float _t17 = java.lang.Math.fma(sd[3], _t4, -(sd[5] * _t3));
        float _t18 = java.lang.Math.fma(sd[6], _t4, -(sd[4] * _t3));
        float _t25 = java.lang.Math.fma(_t15, _t5, _t16 * _t6);
        float _t27 = java.lang.Math.fma(_t17, _t6, _t18 * _t5);
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(_t25, _t7, _t27 * _t8);
        dd[4] = java.lang.Math.fma(_t25, _t8, _t27 * -_t7);
        return rotateXYZ_s99db4da9_1_fma(dest, sd, dd, _t7, _t8, java.lang.Math.fma(_t15, _t6, _t16 * -_t5), java.lang.Math.fma(_t18, _t6, _t17 * -_t5));
    }

    /** {@code rotateYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatTransform rotateYXZ_mulAdd(float angleY, float angleX, float angleZ, @Mutated FloatTransform dest) {
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _t0 = 0.5f * angleY;
        float _t1 = 0.5f * angleX;
        float _t2 = 0.5f * angleZ;
        float _t3 = Math.sinWithCos(_t0);
        float _t4 = Math.cosWithSin(_t0);
        float _t5 = Math.sinWithCos(_t1);
        float _t6 = Math.cosWithSin(_t1);
        float _t7 = Math.sinWithCos(_t2);
        float _t8 = Math.cosWithSin(_t2);
        float _t15 = sd[3] * _t3 + sd[5] * _t4;
        float _t16 = sd[4] * _t4 + sd[6] * _t3;
        float _t17 = sd[3] * _t4 - sd[5] * _t3;
        float _t18 = sd[6] * _t4 - sd[4] * _t3;
        float _t25 = _t15 * _t5 + _t16 * _t6;
        float _t27 = _t17 * _t6 + _t18 * _t5;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = _t25 * _t7 + _t27 * _t8;
        dd[4] = _t25 * _t8 - _t27 * _t7;
        float _t26 = _t15 * _t6 - _t16 * _t5;
        float _t28 = _t18 * _t6 - _t17 * _t5;
        dd[5] = _t26 * _t8 + _t28 * _t7;
        dd[6] = _t28 * _t8 - _t26 * _t7;
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Apply a rotation of {@code angleY}, {@code angleX} and {@code angleZ} radians about the Y, X
     * and Z axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Ry * Rx * Rz}, so a vector is rotated about the fixed Z axis first,
     * then X, then Y), to this transform and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this transform and {@code R} is the rotation.
     * In {@code M * R * v}, {@code R} acts first.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform rotateYXZ(float angleY, float angleX, float angleZ, @Mutated DoubleTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateYXZ_mulAdd(angleY, angleX, angleZ, dest);
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _t0 = 0.5f * angleY;
        float _t1 = 0.5f * angleX;
        float _t2 = 0.5f * angleZ;
        float _t3 = Math.sinWithCos(_t0);
        float _t4 = Math.cosWithSin(_t0);
        float _t5 = Math.sinWithCos(_t1);
        float _t6 = Math.cosWithSin(_t1);
        float _t7 = Math.sinWithCos(_t2);
        float _t8 = Math.cosWithSin(_t2);
        float _t15 = java.lang.Math.fma(sd[3], _t3, sd[5] * _t4);
        float _t16 = java.lang.Math.fma(sd[4], _t4, sd[6] * _t3);
        float _t17 = java.lang.Math.fma(sd[3], _t4, -(sd[5] * _t3));
        float _t18 = java.lang.Math.fma(sd[6], _t4, -(sd[4] * _t3));
        float _t25 = java.lang.Math.fma(_t15, _t5, _t16 * _t6);
        float _t27 = java.lang.Math.fma(_t17, _t6, _t18 * _t5);
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(_t25, _t7, _t27 * _t8);
        dd[4] = java.lang.Math.fma(_t25, _t8, _t27 * -_t7);
        return rotateXYZ_se7d3bf68_1_fma(dest, sd, dd, _t7, _t8, java.lang.Math.fma(_t15, _t6, _t16 * -_t5), java.lang.Math.fma(_t18, _t6, _t17 * -_t5));
    }

    /** {@code rotateYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleTransform rotateYXZ_mulAdd(float angleY, float angleX, float angleZ, @Mutated DoubleTransform dest) {
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _t0 = 0.5f * angleY;
        float _t1 = 0.5f * angleX;
        float _t2 = 0.5f * angleZ;
        float _t3 = Math.sinWithCos(_t0);
        float _t4 = Math.cosWithSin(_t0);
        float _t5 = Math.sinWithCos(_t1);
        float _t6 = Math.cosWithSin(_t1);
        float _t7 = Math.sinWithCos(_t2);
        float _t8 = Math.cosWithSin(_t2);
        float _t15 = sd[3] * _t3 + sd[5] * _t4;
        float _t16 = sd[4] * _t4 + sd[6] * _t3;
        float _t17 = sd[3] * _t4 - sd[5] * _t3;
        float _t18 = sd[6] * _t4 - sd[4] * _t3;
        float _t25 = _t15 * _t5 + _t16 * _t6;
        float _t27 = _t17 * _t6 + _t18 * _t5;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = _t25 * _t7 + _t27 * _t8;
        dd[4] = _t25 * _t8 - _t27 * _t7;
        return rotateXYZ_se7d3bf68_1_mulAdd(dest, sd, dd, _t7, _t8, _t15 * _t6 - _t16 * _t5, _t18 * _t6 - _t17 * _t5);
    }

    /**
     * Apply a rotation of {@code angleY}, {@code angleZ} and {@code angleX} radians about the Y, Z
     * and X axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Ry * Rz * Rx}, so a vector is rotated about the fixed X axis first,
     * then Z, then Y), to this transform and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this transform and {@code R} is the rotation.
     * In {@code M * R * v}, {@code R} acts first.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleX the angle in radians to rotate about the X axis
     * @param dest the destination
     * @return dest
     */
    public FloatTransform rotateYZX(float angleY, float angleZ, float angleX, @Mutated FloatTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateYZX_mulAdd(angleY, angleZ, angleX, dest);
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _t0 = 0.5f * angleY;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleX;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.sinWithCos(_t1);
        float _t6 = Math.cosWithSin(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _t15 = java.lang.Math.fma(sd[4], _t3, sd[6] * _t4);
        float _t16 = java.lang.Math.fma(sd[3], _t4, sd[5] * _t3);
        float _t17 = java.lang.Math.fma(sd[3], _t3, -(sd[5] * _t4));
        float _t18 = java.lang.Math.fma(sd[6], _t3, -(sd[4] * _t4));
        float _t25 = java.lang.Math.fma(_t15, _t5, _t17 * _t6);
        float _t26 = java.lang.Math.fma(_t16, _t6, _t18 * _t5);
        float _t27 = java.lang.Math.fma(_t18, _t6, _t16 * -_t5);
        float _t28 = java.lang.Math.fma(_t15, _t6, _t17 * -_t5);
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(_t25, _t7, _t27 * _t8);
        dd[4] = java.lang.Math.fma(_t26, _t8, _t28 * _t7);
        return rotateYZX_sfdd45cbf_1_fma(dest, sd, dd, _t7, _t8, _t25, _t26, _t27, _t28);
    }

    /** {@code rotateYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatTransform rotateYZX_mulAdd(float angleY, float angleZ, float angleX, @Mutated FloatTransform dest) {
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _t0 = 0.5f * angleY;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleX;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.sinWithCos(_t1);
        float _t6 = Math.cosWithSin(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _t15 = sd[4] * _t3 + sd[6] * _t4;
        float _t16 = sd[3] * _t4 + sd[5] * _t3;
        float _t17 = sd[3] * _t3 - sd[5] * _t4;
        float _t18 = sd[6] * _t3 - sd[4] * _t4;
        float _t25 = _t15 * _t5 + _t17 * _t6;
        float _t26 = _t16 * _t6 + _t18 * _t5;
        float _t27 = _t18 * _t6 - _t16 * _t5;
        float _t28 = _t15 * _t6 - _t17 * _t5;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = _t25 * _t7 + _t27 * _t8;
        dd[4] = _t26 * _t8 + _t28 * _t7;
        dd[5] = _t26 * _t7 - _t28 * _t8;
        dd[6] = _t27 * _t7 - _t25 * _t8;
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /** Piece 2 of {@code rotateYZX}, split to fit the inline budget; reached only through it. */
    private FloatTransform rotateYZX_sfdd45cbf_1_fma(FloatTransform dest, float[] sd, float[] dd, float _t7, float _t8, float _t25, float _t26, float _t27, float _t28) {
        dd[5] = java.lang.Math.fma(_t26, _t7, _t28 * -_t8);
        dd[6] = java.lang.Math.fma(_t27, _t7, _t25 * -_t8);
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Apply a rotation of {@code angleY}, {@code angleZ} and {@code angleX} radians about the Y, Z
     * and X axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Ry * Rz * Rx}, so a vector is rotated about the fixed X axis first,
     * then Z, then Y), to this transform and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this transform and {@code R} is the rotation.
     * In {@code M * R * v}, {@code R} acts first.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleX the angle in radians to rotate about the X axis
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform rotateYZX(float angleY, float angleZ, float angleX, @Mutated DoubleTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateYZX_mulAdd(angleY, angleZ, angleX, dest);
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _t0 = 0.5f * angleY;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleX;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.sinWithCos(_t1);
        float _t6 = Math.cosWithSin(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _t15 = java.lang.Math.fma(sd[4], _t3, sd[6] * _t4);
        float _t16 = java.lang.Math.fma(sd[3], _t4, sd[5] * _t3);
        float _t17 = java.lang.Math.fma(sd[3], _t3, -(sd[5] * _t4));
        float _t18 = java.lang.Math.fma(sd[6], _t3, -(sd[4] * _t4));
        float _t25 = java.lang.Math.fma(_t15, _t5, _t17 * _t6);
        float _t27 = java.lang.Math.fma(_t18, _t6, _t16 * -_t5);
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(_t25, _t7, _t27 * _t8);
        return rotateYZX_s7b8fddb2_1_fma(dest, sd, dd, _t7, _t8, _t25, java.lang.Math.fma(_t16, _t6, _t18 * _t5), _t27, java.lang.Math.fma(_t15, _t6, _t17 * -_t5));
    }

    /** {@code rotateYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleTransform rotateYZX_mulAdd(float angleY, float angleZ, float angleX, @Mutated DoubleTransform dest) {
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _t0 = 0.5f * angleY;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleX;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.sinWithCos(_t1);
        float _t6 = Math.cosWithSin(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _t15 = sd[4] * _t3 + sd[6] * _t4;
        float _t16 = sd[3] * _t4 + sd[5] * _t3;
        float _t17 = sd[3] * _t3 - sd[5] * _t4;
        float _t18 = sd[6] * _t3 - sd[4] * _t4;
        float _t25 = _t15 * _t5 + _t17 * _t6;
        float _t27 = _t18 * _t6 - _t16 * _t5;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = _t25 * _t7 + _t27 * _t8;
        return rotateYZX_s7b8fddb2_1_mulAdd(dest, sd, dd, _t7, _t8, _t25, _t16 * _t6 + _t18 * _t5, _t27, _t15 * _t6 - _t17 * _t5);
    }

    /** Piece 2 of {@code rotateYZX}, split to fit the inline budget; reached only through it. */
    private DoubleTransform rotateYZX_s7b8fddb2_1_fma(DoubleTransform dest, float[] sd, double[] dd, float _t7, float _t8, float _t25, float _t26, float _t27, float _t28) {
        dd[4] = java.lang.Math.fma(_t26, _t8, _t28 * _t7);
        dd[5] = java.lang.Math.fma(_t26, _t7, _t28 * -_t8);
        dd[6] = java.lang.Math.fma(_t27, _t7, _t25 * -_t8);
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /** Piece 2 of {@code rotateYZX}, split to fit the inline budget; reached only through it. */
    private DoubleTransform rotateYZX_s7b8fddb2_1_mulAdd(DoubleTransform dest, float[] sd, double[] dd, float _t7, float _t8, float _t25, float _t26, float _t27, float _t28) {
        dd[4] = _t26 * _t8 + _t28 * _t7;
        dd[5] = _t26 * _t7 - _t28 * _t8;
        dd[6] = _t27 * _t7 - _t25 * _t8;
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Apply a rotation of {@code angle} radians about the Z axis to this transform and store the
     * result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this transform and {@code R} is the rotation.
     * In {@code M * R * v}, {@code R} acts first.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @param dest the destination
     * @return dest
     */
    public FloatTransform rotateZ(float angle, @Mutated FloatTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateZ_mulAdd(angle, dest);
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(_rd0, _t1, _rd1 * _t2);
        dd[4] = java.lang.Math.fma(_rd1, _t1, -(_rd0 * _t2));
        dd[5] = java.lang.Math.fma(_rd2, _t1, _rd3 * _t2);
        dd[6] = java.lang.Math.fma(_rd3, _t1, -(_rd2 * _t2));
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /** {@code rotateZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatTransform rotateZ_mulAdd(float angle, @Mutated FloatTransform dest) {
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = _rd0 * _t1 + _rd1 * _t2;
        dd[4] = _rd1 * _t1 - _rd0 * _t2;
        dd[5] = _rd2 * _t1 + _rd3 * _t2;
        dd[6] = _rd3 * _t1 - _rd2 * _t2;
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Apply a rotation of {@code angle} radians about the Z axis to this transform and store the
     * result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this transform and {@code R} is the rotation.
     * In {@code M * R * v}, {@code R} acts first.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform rotateZ(float angle, @Mutated DoubleTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateZ_mulAdd(angle, dest);
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(sd[3], _t1, sd[4] * _t2);
        dd[4] = java.lang.Math.fma(sd[4], _t1, -(sd[3] * _t2));
        dd[5] = java.lang.Math.fma(sd[5], _t1, sd[6] * _t2);
        dd[6] = java.lang.Math.fma(sd[6], _t1, -(sd[5] * _t2));
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /** {@code rotateZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleTransform rotateZ_mulAdd(float angle, @Mutated DoubleTransform dest) {
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = sd[3] * _t1 + sd[4] * _t2;
        dd[4] = sd[4] * _t1 - sd[3] * _t2;
        dd[5] = sd[5] * _t1 + sd[6] * _t2;
        dd[6] = sd[6] * _t1 - sd[5] * _t2;
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Apply a rotation of {@code angleZ}, {@code angleX} and {@code angleY} radians about the Z, X
     * and Y axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rz * Rx * Ry}, so a vector is rotated about the fixed Y axis first,
     * then X, then Z), to this transform and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this transform and {@code R} is the rotation.
     * In {@code M * R * v}, {@code R} acts first.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @param dest the destination
     * @return dest
     */
    public FloatTransform rotateZXY(float angleZ, float angleX, float angleY, @Mutated FloatTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateZXY_mulAdd(angleZ, angleX, angleY, dest);
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _t0 = 0.5f * angleZ;
        float _t1 = 0.5f * angleX;
        float _t2 = 0.5f * angleY;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _t15 = java.lang.Math.fma(sd[3], _t3, sd[4] * _t4);
        float _t16 = java.lang.Math.fma(sd[5], _t3, sd[6] * _t4);
        float _t17 = java.lang.Math.fma(sd[6], _t3, -(sd[5] * _t4));
        float _t18 = java.lang.Math.fma(sd[4], _t3, -(sd[3] * _t4));
        float _t25 = java.lang.Math.fma(_t15, _t5, _t17 * _t6);
        float _t27 = java.lang.Math.fma(_t16, _t5, _t18 * -_t6);
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(_t25, _t7, _t27 * -_t8);
        return rotateXZY_s32fc2323_1_fma(dest, sd, dd, _t7, _t8, _t25, java.lang.Math.fma(_t16, _t6, _t18 * _t5), _t27, java.lang.Math.fma(_t17, _t5, _t15 * -_t6));
    }

    /** {@code rotateZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatTransform rotateZXY_mulAdd(float angleZ, float angleX, float angleY, @Mutated FloatTransform dest) {
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _t0 = 0.5f * angleZ;
        float _t1 = 0.5f * angleX;
        float _t2 = 0.5f * angleY;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _t15 = sd[3] * _t3 + sd[4] * _t4;
        float _t16 = sd[5] * _t3 + sd[6] * _t4;
        float _t17 = sd[6] * _t3 - sd[5] * _t4;
        float _t18 = sd[4] * _t3 - sd[3] * _t4;
        float _t25 = _t15 * _t5 + _t17 * _t6;
        float _t27 = _t16 * _t5 - _t18 * _t6;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = _t25 * _t7 - _t27 * _t8;
        float _t26 = _t16 * _t6 + _t18 * _t5;
        float _t28 = _t17 * _t5 - _t15 * _t6;
        dd[4] = _t26 * _t7 + _t28 * _t8;
        dd[5] = _t25 * _t8 + _t27 * _t7;
        dd[6] = _t28 * _t7 - _t26 * _t8;
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Apply a rotation of {@code angleZ}, {@code angleX} and {@code angleY} radians about the Z, X
     * and Y axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rz * Rx * Ry}, so a vector is rotated about the fixed Y axis first,
     * then X, then Z), to this transform and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this transform and {@code R} is the rotation.
     * In {@code M * R * v}, {@code R} acts first.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform rotateZXY(float angleZ, float angleX, float angleY, @Mutated DoubleTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateZXY_mulAdd(angleZ, angleX, angleY, dest);
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _t0 = 0.5f * angleZ;
        float _t1 = 0.5f * angleX;
        float _t2 = 0.5f * angleY;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _t15 = java.lang.Math.fma(sd[3], _t3, sd[4] * _t4);
        float _t16 = java.lang.Math.fma(sd[5], _t3, sd[6] * _t4);
        float _t17 = java.lang.Math.fma(sd[6], _t3, -(sd[5] * _t4));
        float _t18 = java.lang.Math.fma(sd[4], _t3, -(sd[3] * _t4));
        float _t25 = java.lang.Math.fma(_t15, _t5, _t17 * _t6);
        float _t27 = java.lang.Math.fma(_t16, _t5, _t18 * -_t6);
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(_t25, _t7, _t27 * -_t8);
        return rotateXZY_s2b40626_1_fma(dest, sd, dd, _t7, _t8, _t25, java.lang.Math.fma(_t16, _t6, _t18 * _t5), _t27, java.lang.Math.fma(_t17, _t5, _t15 * -_t6));
    }

    /** {@code rotateZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleTransform rotateZXY_mulAdd(float angleZ, float angleX, float angleY, @Mutated DoubleTransform dest) {
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _t0 = 0.5f * angleZ;
        float _t1 = 0.5f * angleX;
        float _t2 = 0.5f * angleY;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _t15 = sd[3] * _t3 + sd[4] * _t4;
        float _t16 = sd[5] * _t3 + sd[6] * _t4;
        float _t17 = sd[6] * _t3 - sd[5] * _t4;
        float _t18 = sd[4] * _t3 - sd[3] * _t4;
        float _t25 = _t15 * _t5 + _t17 * _t6;
        float _t27 = _t16 * _t5 - _t18 * _t6;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = _t25 * _t7 - _t27 * _t8;
        return rotateXZY_s2b40626_1_mulAdd(dest, sd, dd, _t7, _t8, _t25, _t16 * _t6 + _t18 * _t5, _t27, _t17 * _t5 - _t15 * _t6);
    }

    /**
     * Apply a rotation of {@code angleZ}, {@code angleY} and {@code angleX} radians about the Z, Y
     * and X axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rz * Ry * Rx}, so a vector is rotated about the fixed X axis first,
     * then Y, then Z), to this transform and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this transform and {@code R} is the rotation.
     * In {@code M * R * v}, {@code R} acts first.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleX the angle in radians to rotate about the X axis
     * @param dest the destination
     * @return dest
     */
    public FloatTransform rotateZYX(float angleZ, float angleY, float angleX, @Mutated FloatTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateZYX_mulAdd(angleZ, angleY, angleX, dest);
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _t0 = 0.5f * angleZ;
        float _t1 = 0.5f * angleY;
        float _t2 = 0.5f * angleX;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _t15 = java.lang.Math.fma(sd[3], _t3, sd[4] * _t4);
        float _t16 = java.lang.Math.fma(sd[5], _t3, sd[6] * _t4);
        float _t17 = java.lang.Math.fma(sd[6], _t3, -(sd[5] * _t4));
        float _t18 = java.lang.Math.fma(sd[4], _t3, -(sd[3] * _t4));
        float _t25 = java.lang.Math.fma(_t15, _t6, _t16 * _t5);
        float _t26 = java.lang.Math.fma(_t15, _t5, _t16 * -_t6);
        float _t27 = java.lang.Math.fma(_t18, _t5, _t17 * _t6);
        float _t28 = java.lang.Math.fma(_t17, _t5, _t18 * -_t6);
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(_t26, _t7, _t28 * _t8);
        dd[4] = java.lang.Math.fma(_t25, _t8, _t27 * _t7);
        return rotateZYX_sc1f2f90d_1_fma(dest, sd, dd, _t7, _t8, _t25, _t26, _t27, _t28);
    }

    /** {@code rotateZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatTransform rotateZYX_mulAdd(float angleZ, float angleY, float angleX, @Mutated FloatTransform dest) {
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _t0 = 0.5f * angleZ;
        float _t1 = 0.5f * angleY;
        float _t2 = 0.5f * angleX;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _t15 = sd[3] * _t3 + sd[4] * _t4;
        float _t16 = sd[5] * _t3 + sd[6] * _t4;
        float _t17 = sd[6] * _t3 - sd[5] * _t4;
        float _t18 = sd[4] * _t3 - sd[3] * _t4;
        float _t25 = _t15 * _t6 + _t16 * _t5;
        float _t26 = _t15 * _t5 - _t16 * _t6;
        float _t27 = _t18 * _t5 + _t17 * _t6;
        float _t28 = _t17 * _t5 - _t18 * _t6;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = _t26 * _t7 + _t28 * _t8;
        dd[4] = _t25 * _t8 + _t27 * _t7;
        dd[5] = _t25 * _t7 - _t27 * _t8;
        dd[6] = _t28 * _t7 - _t26 * _t8;
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /** Piece 2 of {@code rotateZYX}, split to fit the inline budget; reached only through it. */
    private FloatTransform rotateZYX_sc1f2f90d_1_fma(FloatTransform dest, float[] sd, float[] dd, float _t7, float _t8, float _t25, float _t26, float _t27, float _t28) {
        dd[5] = java.lang.Math.fma(_t25, _t7, _t27 * -_t8);
        dd[6] = java.lang.Math.fma(_t28, _t7, _t26 * -_t8);
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Apply a rotation of {@code angleZ}, {@code angleY} and {@code angleX} radians about the Z, Y
     * and X axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rz * Ry * Rx}, so a vector is rotated about the fixed X axis first,
     * then Y, then Z), to this transform and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this transform and {@code R} is the rotation.
     * In {@code M * R * v}, {@code R} acts first.
     * <p>
     * A transform carries no shear, so this composition is exact only for a uniform scale: under a
     * non-uniform scale the shear the product would have is dropped, and applying the result to a
     * point is then not the same as applying the operands one after the other (likewise
     * {@code invert()} composes with {@code this} to the identity but is not the pointwise inverse;
     * {@code transformPositionInverse} is).
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleX the angle in radians to rotate about the X axis
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform rotateZYX(float angleZ, float angleY, float angleX, @Mutated DoubleTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateZYX_mulAdd(angleZ, angleY, angleX, dest);
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _t0 = 0.5f * angleZ;
        float _t1 = 0.5f * angleY;
        float _t2 = 0.5f * angleX;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _t15 = java.lang.Math.fma(sd[3], _t3, sd[4] * _t4);
        float _t16 = java.lang.Math.fma(sd[5], _t3, sd[6] * _t4);
        float _t17 = java.lang.Math.fma(sd[6], _t3, -(sd[5] * _t4));
        float _t18 = java.lang.Math.fma(sd[4], _t3, -(sd[3] * _t4));
        float _t26 = java.lang.Math.fma(_t15, _t5, _t16 * -_t6);
        float _t28 = java.lang.Math.fma(_t17, _t5, _t18 * -_t6);
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(_t26, _t7, _t28 * _t8);
        return rotateZYX_s6bfed75c_1_fma(dest, sd, dd, _t7, _t8, java.lang.Math.fma(_t15, _t6, _t16 * _t5), _t26, java.lang.Math.fma(_t18, _t5, _t17 * _t6), _t28);
    }

    /** {@code rotateZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleTransform rotateZYX_mulAdd(float angleZ, float angleY, float angleX, @Mutated DoubleTransform dest) {
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _t0 = 0.5f * angleZ;
        float _t1 = 0.5f * angleY;
        float _t2 = 0.5f * angleX;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _t15 = sd[3] * _t3 + sd[4] * _t4;
        float _t16 = sd[5] * _t3 + sd[6] * _t4;
        float _t17 = sd[6] * _t3 - sd[5] * _t4;
        float _t18 = sd[4] * _t3 - sd[3] * _t4;
        float _t26 = _t15 * _t5 - _t16 * _t6;
        float _t28 = _t17 * _t5 - _t18 * _t6;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = _t26 * _t7 + _t28 * _t8;
        return rotateZYX_s6bfed75c_1_mulAdd(dest, sd, dd, _t7, _t8, _t15 * _t6 + _t16 * _t5, _t26, _t18 * _t5 + _t17 * _t6, _t28);
    }

    /** Piece 2 of {@code rotateZYX}, split to fit the inline budget; reached only through it. */
    private DoubleTransform rotateZYX_s6bfed75c_1_fma(DoubleTransform dest, float[] sd, double[] dd, float _t7, float _t8, float _t25, float _t26, float _t27, float _t28) {
        dd[4] = java.lang.Math.fma(_t25, _t8, _t27 * _t7);
        dd[5] = java.lang.Math.fma(_t25, _t7, _t27 * -_t8);
        dd[6] = java.lang.Math.fma(_t28, _t7, _t26 * -_t8);
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /** Piece 2 of {@code rotateZYX}, split to fit the inline budget; reached only through it. */
    private DoubleTransform rotateZYX_s6bfed75c_1_mulAdd(DoubleTransform dest, float[] sd, double[] dd, float _t7, float _t8, float _t25, float _t26, float _t27, float _t28) {
        dd[4] = _t25 * _t8 + _t27 * _t7;
        dd[5] = _t25 * _t7 - _t27 * _t8;
        dd[6] = _t28 * _t7 - _t26 * _t8;
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Apply a scaling by {@code scale} to this transform and store the result in {@code dest}.
     * <p>
     * The result is {@code M * S}, where {@code M} is this transform and {@code S} is the scaling.
     * In {@code M * S * v}, {@code S} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param scale the scale factors
     * @param dest the destination
     * @return dest
     */
    public FloatTransform scale(Float3R scale, @Mutated FloatTransform dest) {
        float[] scaleData = ((Float3Impl) scale).data;
        float scaleX = scaleData[0];
        float scaleY = scaleData[1];
        float scaleZ = scaleData[2];
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        FloatVector.fromArray(COL_SPECIES, sd, 0).intoArray(dd, 0);
        dd[4] = sd[4];
        dd[5] = sd[5];
        dd[6] = sd[6];
        dd[7] = scaleX * sd[7];
        dd[8] = scaleY * sd[8];
        dd[9] = scaleZ * sd[9];
        return dest;
    }

    /**
     * Apply a scaling by {@code scale} to this transform and store the result in {@code dest}.
     * <p>
     * The result is {@code M * S}, where {@code M} is this transform and {@code S} is the scaling.
     * In {@code M * S * v}, {@code S} acts first.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param scale the scale factors
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform scale(Float3R scale, @Mutated DoubleTransform dest) {
        float[] scaleData = ((Float3Impl) scale).data;
        float scaleX = scaleData[0];
        float scaleY = scaleData[1];
        float scaleZ = scaleData[2];
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = sd[3];
        dd[4] = sd[4];
        dd[5] = sd[5];
        dd[6] = sd[6];
        dd[7] = scaleX * sd[7];
        dd[8] = scaleY * sd[8];
        dd[9] = scaleZ * sd[9];
        return dest;
    }

    /**
     * Apply a scaling by ({@code scaleX}, {@code scaleY}, {@code scaleZ}) to this transform and
     * store the result in {@code dest}.
     * <p>
     * The result is {@code M * S}, where {@code M} is this transform and {@code S} is the scaling.
     * In {@code M * S * v}, {@code S} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param scaleX the {@code x} component of the vector {@code (scaleX, scaleY, scaleZ)}
     * @param scaleY the {@code y} component of the vector {@code (scaleX, scaleY, scaleZ)}
     * @param scaleZ the {@code z} component of the vector {@code (scaleX, scaleY, scaleZ)}
     * @param dest the destination
     * @return dest
     */
    public FloatTransform scale(float scaleX, float scaleY, float scaleZ, @Mutated FloatTransform dest) {
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        FloatVector.fromArray(COL_SPECIES, sd, 0).intoArray(dd, 0);
        dd[4] = sd[4];
        dd[5] = sd[5];
        dd[6] = sd[6];
        dd[7] = scaleX * sd[7];
        dd[8] = scaleY * sd[8];
        dd[9] = scaleZ * sd[9];
        return dest;
    }

    /**
     * Apply a scaling by ({@code scaleX}, {@code scaleY}, {@code scaleZ}) to this transform and
     * store the result in {@code dest}.
     * <p>
     * The result is {@code M * S}, where {@code M} is this transform and {@code S} is the scaling.
     * In {@code M * S * v}, {@code S} acts first.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param scaleX the {@code x} component of the vector {@code (scaleX, scaleY, scaleZ)}
     * @param scaleY the {@code y} component of the vector {@code (scaleX, scaleY, scaleZ)}
     * @param scaleZ the {@code z} component of the vector {@code (scaleX, scaleY, scaleZ)}
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform scale(float scaleX, float scaleY, float scaleZ, @Mutated DoubleTransform dest) {
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = sd[3];
        dd[4] = sd[4];
        dd[5] = sd[5];
        dd[6] = sd[6];
        dd[7] = scaleX * sd[7];
        dd[8] = scaleY * sd[8];
        dd[9] = scaleZ * sd[9];
        return dest;
    }

    /**
     * Apply a scaling by {@code scale} to this transform and store the result in {@code dest}.
     * <p>
     * The result is {@code M * S}, where {@code M} is this transform and {@code S} is the scaling.
     * In {@code M * S * v}, {@code S} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param scale the scale factor
     * @param dest the destination
     * @return dest
     */
    public FloatTransform scale(float scale, @Mutated FloatTransform dest) {
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        FloatVector.fromArray(COL_SPECIES, sd, 0).intoArray(dd, 0);
        dd[4] = sd[4];
        dd[5] = sd[5];
        dd[6] = sd[6];
        dd[7] = scale * sd[7];
        dd[8] = scale * sd[8];
        dd[9] = scale * sd[9];
        return dest;
    }

    /**
     * Apply a scaling by {@code scale} to this transform and store the result in {@code dest}.
     * <p>
     * The result is {@code M * S}, where {@code M} is this transform and {@code S} is the scaling.
     * In {@code M * S * v}, {@code S} acts first.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param scale the scale factor
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform scale(float scale, @Mutated DoubleTransform dest) {
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = sd[3];
        dd[4] = sd[4];
        dd[5] = sd[5];
        dd[6] = sd[6];
        dd[7] = scale * sd[7];
        dd[8] = scale * sd[8];
        dd[9] = scale * sd[9];
        return dest;
    }

    /**
     * Apply a translation by {@code translation} to this transform and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code M * T}, where {@code M} is this transform and {@code T} is the
     * translation. In {@code M * T * v}, {@code T} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param translation the translation offsets
     * @param dest the destination
     * @return dest
     */
    public FloatTransform translate(Float3R translation, @Mutated FloatTransform dest) {
        float[] translationData = ((Float3Impl) translation).data;
        return translate(translationData[0], translationData[1], translationData[2], dest);
    }

    /**
     * Apply a translation by {@code translation} to this transform and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code M * T}, where {@code M} is this transform and {@code T} is the
     * translation. In {@code M * T * v}, {@code T} acts first.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param translation the translation offsets
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform translate(Float3R translation, @Mutated DoubleTransform dest) {
        float[] translationData = ((Float3Impl) translation).data;
        float translationX = translationData[0];
        float translationY = translationData[1];
        float translationZ = translationData[2];
        if (org.joml2.internal.FmaSwitch.ON) return translate_fma(translationX, translationY, translationZ, dest);
        return translate_mulAdd(translationX, translationY, translationZ, dest);
    }

    /**
     * Apply a translation by ({@code translationX}, {@code translationY}, {@code translationZ}) to
     * this transform and store the result in {@code dest}.
     * <p>
     * The result is {@code M * T}, where {@code M} is this transform and {@code T} is the
     * translation. In {@code M * T * v}, {@code T} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param translationX the {@code x} component of the vector
     *        {@code (translationX, translationY, translationZ)}
     * @param translationY the {@code y} component of the vector
     *        {@code (translationX, translationY, translationZ)}
     * @param translationZ the {@code z} component of the vector
     *        {@code (translationX, translationY, translationZ)}
     * @param dest the destination
     * @return dest
     */
    public FloatTransform translate(float translationX, float translationY, float translationZ, @Mutated FloatTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return translate_mulAdd(translationX, translationY, translationZ, dest);
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _t0 = sd[8] * translationY;
        float _t1 = sd[7] * translationX;
        float _t2 = sd[9] * translationZ;
        float _t12 = 2.0f * java.lang.Math.fma(sd[3], _t0, -(sd[4] * _t1));
        float _t13 = 2.0f * java.lang.Math.fma(sd[5], _t1, -(sd[3] * _t2));
        float _t14 = 2.0f * java.lang.Math.fma(sd[4], _t2, -(sd[5] * _t0));
        dd[0] = java.lang.Math.fma(sd[4], _t12, java.lang.Math.fma(-sd[5], _t13, java.lang.Math.fma(sd[6], _t14, java.lang.Math.fma(sd[7], translationX, sd[0]))));
        dd[1] = java.lang.Math.fma(sd[5], _t14, java.lang.Math.fma(-sd[3], _t12, java.lang.Math.fma(sd[6], _t13, java.lang.Math.fma(sd[8], translationY, sd[1]))));
        dd[2] = java.lang.Math.fma(sd[3], _t13, java.lang.Math.fma(-sd[4], _t14, java.lang.Math.fma(sd[6], _t12, java.lang.Math.fma(sd[9], translationZ, sd[2]))));
        FloatVector.fromArray(COL_SPECIES, sd, 3).intoArray(dd, 3);
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /** {@code translate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatTransform translate_mulAdd(float translationX, float translationY, float translationZ, @Mutated FloatTransform dest) {
        float[] sd = this.data;
        float[] dd = ((FloatTransformImpl) dest).data;
        float _t0 = sd[8] * translationY;
        float _t1 = sd[7] * translationX;
        float _t2 = sd[9] * translationZ;
        float _t12 = 2.0f * (sd[3] * _t0 - sd[4] * _t1);
        float _t13 = 2.0f * (sd[5] * _t1 - sd[3] * _t2);
        float _t14 = 2.0f * (sd[4] * _t2 - sd[5] * _t0);
        dd[0] = sd[4] * _t12 + (sd[6] * _t14 + (sd[7] * translationX + sd[0]) - sd[5] * _t13);
        dd[1] = sd[5] * _t14 + (sd[6] * _t13 + (sd[8] * translationY + sd[1]) - sd[3] * _t12);
        dd[2] = sd[3] * _t13 + (sd[6] * _t12 + (sd[9] * translationZ + sd[2]) - sd[4] * _t14);
        FloatVector.fromArray(COL_SPECIES, sd, 3).intoArray(dd, 3);
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Apply a translation by ({@code translationX}, {@code translationY}, {@code translationZ}) to
     * this transform and store the result in {@code dest}.
     * <p>
     * The result is {@code M * T}, where {@code M} is this transform and {@code T} is the
     * translation. In {@code M * T * v}, {@code T} acts first.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param translationX the {@code x} component of the vector
     *        {@code (translationX, translationY, translationZ)}
     * @param translationY the {@code y} component of the vector
     *        {@code (translationX, translationY, translationZ)}
     * @param translationZ the {@code z} component of the vector
     *        {@code (translationX, translationY, translationZ)}
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform translate(float translationX, float translationY, float translationZ, @Mutated DoubleTransform dest) {
        if (org.joml2.internal.FmaSwitch.ON) return translate_fma(translationX, translationY, translationZ, dest);
        return translate_mulAdd(translationX, translationY, translationZ, dest);
    }

    /** {@code translate} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleTransform translate_fma(float translationX, float translationY, float translationZ, @Mutated DoubleTransform dest) {
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _t0 = sd[8] * translationY;
        float _t1 = sd[7] * translationX;
        float _t2 = sd[9] * translationZ;
        float _t12 = 2.0f * java.lang.Math.fma(sd[3], _t0, -(sd[4] * _t1));
        float _t13 = 2.0f * java.lang.Math.fma(sd[5], _t1, -(sd[3] * _t2));
        float _t14 = 2.0f * java.lang.Math.fma(sd[4], _t2, -(sd[5] * _t0));
        dd[0] = java.lang.Math.fma(sd[4], _t12, java.lang.Math.fma(-sd[5], _t13, java.lang.Math.fma(sd[6], _t14, java.lang.Math.fma(sd[7], translationX, sd[0]))));
        dd[1] = java.lang.Math.fma(sd[5], _t14, java.lang.Math.fma(-sd[3], _t12, java.lang.Math.fma(sd[6], _t13, java.lang.Math.fma(sd[8], translationY, sd[1]))));
        dd[2] = java.lang.Math.fma(sd[3], _t13, java.lang.Math.fma(-sd[4], _t14, java.lang.Math.fma(sd[6], _t12, java.lang.Math.fma(sd[9], translationZ, sd[2]))));
        dd[3] = sd[3];
        dd[4] = sd[4];
        dd[5] = sd[5];
        dd[6] = sd[6];
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /** {@code translate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleTransform translate_mulAdd(float translationX, float translationY, float translationZ, @Mutated DoubleTransform dest) {
        float[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        float _t0 = sd[8] * translationY;
        float _t1 = sd[7] * translationX;
        float _t2 = sd[9] * translationZ;
        float _t12 = 2.0f * (sd[3] * _t0 - sd[4] * _t1);
        float _t13 = 2.0f * (sd[5] * _t1 - sd[3] * _t2);
        float _t14 = 2.0f * (sd[4] * _t2 - sd[5] * _t0);
        dd[0] = sd[4] * _t12 + (sd[6] * _t14 + (sd[7] * translationX + sd[0]) - sd[5] * _t13);
        dd[1] = sd[5] * _t14 + (sd[6] * _t13 + (sd[8] * translationY + sd[1]) - sd[3] * _t12);
        dd[2] = sd[3] * _t13 + (sd[6] * _t12 + (sd[9] * translationZ + sd[2]) - sd[4] * _t14);
        dd[3] = sd[3];
        dd[4] = sd[4];
        dd[5] = sd[5];
        dd[6] = sd[6];
        dd[7] = sd[7];
        dd[8] = sd[8];
        dd[9] = sd[9];
        return dest;
    }

    /**
     * Transform {@code v} by this transform and store the result in {@code dest}.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param v the vector to transform
     * @param dest the destination
     * @return dest
     */
    public Float3 transform(Float3R v, @Mutated Float3 dest) {
        float[] vData = ((Float3Impl) v).data;
        float vX = vData[0];
        float vY = vData[1];
        float vZ = vData[2];
        if (!org.joml2.internal.FmaSwitch.ON) return transform_mulAdd(vX, vY, vZ, dest);
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t0 = sd[8] * vY;
        float _t1 = sd[7] * vX;
        float _t2 = sd[9] * vZ;
        float _t12 = 2.0f * java.lang.Math.fma(sd[3], _t0, -(sd[4] * _t1));
        float _t13 = 2.0f * java.lang.Math.fma(sd[5], _t1, -(sd[3] * _t2));
        float _t14 = 2.0f * java.lang.Math.fma(sd[4], _t2, -(sd[5] * _t0));
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(_rd1, _t12, java.lang.Math.fma(-_rd2, _t13, java.lang.Math.fma(_rd3, _t14, java.lang.Math.fma(sd[7], vX, sd[0]))));
        dd[1] = java.lang.Math.fma(_rd2, _t14, java.lang.Math.fma(-_rd0, _t12, java.lang.Math.fma(_rd3, _t13, java.lang.Math.fma(sd[8], vY, sd[1]))));
        dd[2] = java.lang.Math.fma(_rd0, _t13, java.lang.Math.fma(-_rd1, _t14, java.lang.Math.fma(_rd3, _t12, java.lang.Math.fma(sd[9], vZ, sd[2]))));
        return dest;
    }

    /**
     * Transform {@code v} by this transform and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param v the vector to transform
     * @param dest the destination
     * @return dest
     */
    public Double3 transform(Float3R v, @Mutated Double3 dest) {
        float[] vData = ((Float3Impl) v).data;
        float vX = vData[0];
        float vY = vData[1];
        float vZ = vData[2];
        if (!org.joml2.internal.FmaSwitch.ON) return transform_mulAdd(vX, vY, vZ, dest);
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t0 = sd[8] * vY;
        float _t1 = sd[7] * vX;
        float _t2 = sd[9] * vZ;
        float _t12 = 2.0f * java.lang.Math.fma(sd[3], _t0, -(sd[4] * _t1));
        float _t13 = 2.0f * java.lang.Math.fma(sd[5], _t1, -(sd[3] * _t2));
        float _t14 = 2.0f * java.lang.Math.fma(sd[4], _t2, -(sd[5] * _t0));
        dd[0] = java.lang.Math.fma(sd[4], _t12, java.lang.Math.fma(-sd[5], _t13, java.lang.Math.fma(sd[6], _t14, java.lang.Math.fma(sd[7], vX, sd[0]))));
        dd[1] = java.lang.Math.fma(sd[5], _t14, java.lang.Math.fma(-sd[3], _t12, java.lang.Math.fma(sd[6], _t13, java.lang.Math.fma(sd[8], vY, sd[1]))));
        dd[2] = java.lang.Math.fma(sd[3], _t13, java.lang.Math.fma(-sd[4], _t14, java.lang.Math.fma(sd[6], _t12, java.lang.Math.fma(sd[9], vZ, sd[2]))));
        return dest;
    }

    /**
     * Transform ({@code vX}, {@code vY}, {@code vZ}) by this transform and store the result in
     * {@code dest}.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ)}
     * @param dest the destination
     * @return dest
     */
    public Float3 transform(float vX, float vY, float vZ, @Mutated Float3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return transform_mulAdd(vX, vY, vZ, dest);
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t0 = sd[8] * vY;
        float _t1 = sd[7] * vX;
        float _t2 = sd[9] * vZ;
        float _t12 = 2.0f * java.lang.Math.fma(sd[3], _t0, -(sd[4] * _t1));
        float _t13 = 2.0f * java.lang.Math.fma(sd[5], _t1, -(sd[3] * _t2));
        float _t14 = 2.0f * java.lang.Math.fma(sd[4], _t2, -(sd[5] * _t0));
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(_rd1, _t12, java.lang.Math.fma(-_rd2, _t13, java.lang.Math.fma(_rd3, _t14, java.lang.Math.fma(sd[7], vX, sd[0]))));
        dd[1] = java.lang.Math.fma(_rd2, _t14, java.lang.Math.fma(-_rd0, _t12, java.lang.Math.fma(_rd3, _t13, java.lang.Math.fma(sd[8], vY, sd[1]))));
        dd[2] = java.lang.Math.fma(_rd0, _t13, java.lang.Math.fma(-_rd1, _t14, java.lang.Math.fma(_rd3, _t12, java.lang.Math.fma(sd[9], vZ, sd[2]))));
        return dest;
    }

    /** {@code transform} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 transform_mulAdd(float vX, float vY, float vZ, @Mutated Float3 dest) {
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t0 = sd[8] * vY;
        float _t1 = sd[7] * vX;
        float _t2 = sd[9] * vZ;
        float _t12 = 2.0f * (sd[3] * _t0 - sd[4] * _t1);
        float _t13 = 2.0f * (sd[5] * _t1 - sd[3] * _t2);
        float _t14 = 2.0f * (sd[4] * _t2 - sd[5] * _t0);
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = _rd1 * _t12 + (_rd3 * _t14 + (sd[7] * vX + sd[0]) - _rd2 * _t13);
        dd[1] = _rd2 * _t14 + (_rd3 * _t13 + (sd[8] * vY + sd[1]) - _rd0 * _t12);
        dd[2] = _rd0 * _t13 + (_rd3 * _t12 + (sd[9] * vZ + sd[2]) - _rd1 * _t14);
        return dest;
    }

    /**
     * Transform ({@code vX}, {@code vY}, {@code vZ}) by this transform and store the result in
     * {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ)}
     * @param dest the destination
     * @return dest
     */
    public Double3 transform(float vX, float vY, float vZ, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return transform_mulAdd(vX, vY, vZ, dest);
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t0 = sd[8] * vY;
        float _t1 = sd[7] * vX;
        float _t2 = sd[9] * vZ;
        float _t12 = 2.0f * java.lang.Math.fma(sd[3], _t0, -(sd[4] * _t1));
        float _t13 = 2.0f * java.lang.Math.fma(sd[5], _t1, -(sd[3] * _t2));
        float _t14 = 2.0f * java.lang.Math.fma(sd[4], _t2, -(sd[5] * _t0));
        dd[0] = java.lang.Math.fma(sd[4], _t12, java.lang.Math.fma(-sd[5], _t13, java.lang.Math.fma(sd[6], _t14, java.lang.Math.fma(sd[7], vX, sd[0]))));
        dd[1] = java.lang.Math.fma(sd[5], _t14, java.lang.Math.fma(-sd[3], _t12, java.lang.Math.fma(sd[6], _t13, java.lang.Math.fma(sd[8], vY, sd[1]))));
        dd[2] = java.lang.Math.fma(sd[3], _t13, java.lang.Math.fma(-sd[4], _t14, java.lang.Math.fma(sd[6], _t12, java.lang.Math.fma(sd[9], vZ, sd[2]))));
        return dest;
    }

    /** {@code transform} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 transform_mulAdd(float vX, float vY, float vZ, @Mutated Double3 dest) {
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t0 = sd[8] * vY;
        float _t1 = sd[7] * vX;
        float _t2 = sd[9] * vZ;
        float _t12 = 2.0f * (sd[3] * _t0 - sd[4] * _t1);
        float _t13 = 2.0f * (sd[5] * _t1 - sd[3] * _t2);
        float _t14 = 2.0f * (sd[4] * _t2 - sd[5] * _t0);
        dd[0] = sd[4] * _t12 + (sd[6] * _t14 + (sd[7] * vX + sd[0]) - sd[5] * _t13);
        dd[1] = sd[5] * _t14 + (sd[6] * _t13 + (sd[8] * vY + sd[1]) - sd[3] * _t12);
        dd[2] = sd[3] * _t13 + (sd[6] * _t12 + (sd[9] * vZ + sd[2]) - sd[4] * _t14);
        return dest;
    }

    /**
     * Transform the direction by the rotation part of this transform, ignoring translation and
     * scale, and store the result in {@code dest}.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param v the direction to transform
     * @param dest the destination
     * @return dest
     */
    public Float3 transformDirection(Float3R v, @Mutated Float3 dest) {
        float[] vData = ((Float3Impl) v).data;
        float vX = vData[0];
        float vY = vData[1];
        float vZ = vData[2];
        if (!org.joml2.internal.FmaSwitch.ON) return transformDirection_mulAdd(vX, vY, vZ, dest);
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t9 = 2.0f * java.lang.Math.fma(sd[3], vY, -(sd[4] * vX));
        float _t10 = 2.0f * java.lang.Math.fma(sd[5], vX, -(sd[3] * vZ));
        float _t11 = 2.0f * java.lang.Math.fma(sd[4], vZ, -(sd[5] * vY));
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(_rd1, _t9, java.lang.Math.fma(-_rd2, _t10, java.lang.Math.fma(_rd3, _t11, vX)));
        dd[1] = java.lang.Math.fma(_rd2, _t11, java.lang.Math.fma(-_rd0, _t9, java.lang.Math.fma(_rd3, _t10, vY)));
        dd[2] = java.lang.Math.fma(_rd0, _t10, java.lang.Math.fma(-_rd1, _t11, java.lang.Math.fma(_rd3, _t9, vZ)));
        return dest;
    }

    /**
     * Transform the direction by the rotation part of this transform, ignoring translation and
     * scale, and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param v the direction to transform
     * @param dest the destination
     * @return dest
     */
    public Double3 transformDirection(Float3R v, @Mutated Double3 dest) {
        float[] vData = ((Float3Impl) v).data;
        float vX = vData[0];
        float vY = vData[1];
        float vZ = vData[2];
        if (!org.joml2.internal.FmaSwitch.ON) return transformDirection_mulAdd(vX, vY, vZ, dest);
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t9 = 2.0f * java.lang.Math.fma(sd[3], vY, -(sd[4] * vX));
        float _t10 = 2.0f * java.lang.Math.fma(sd[5], vX, -(sd[3] * vZ));
        float _t11 = 2.0f * java.lang.Math.fma(sd[4], vZ, -(sd[5] * vY));
        dd[0] = java.lang.Math.fma(sd[4], _t9, java.lang.Math.fma(-sd[5], _t10, java.lang.Math.fma(sd[6], _t11, vX)));
        dd[1] = java.lang.Math.fma(sd[5], _t11, java.lang.Math.fma(-sd[3], _t9, java.lang.Math.fma(sd[6], _t10, vY)));
        dd[2] = java.lang.Math.fma(sd[3], _t10, java.lang.Math.fma(-sd[4], _t11, java.lang.Math.fma(sd[6], _t9, vZ)));
        return dest;
    }

    /**
     * Transform the direction by the rotation part of this transform, ignoring translation and
     * scale, and store the result in {@code dest}.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ)}
     * @param dest the destination
     * @return dest
     */
    public Float3 transformDirection(float vX, float vY, float vZ, @Mutated Float3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return transformDirection_mulAdd(vX, vY, vZ, dest);
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t9 = 2.0f * java.lang.Math.fma(sd[3], vY, -(sd[4] * vX));
        float _t10 = 2.0f * java.lang.Math.fma(sd[5], vX, -(sd[3] * vZ));
        float _t11 = 2.0f * java.lang.Math.fma(sd[4], vZ, -(sd[5] * vY));
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(_rd1, _t9, java.lang.Math.fma(-_rd2, _t10, java.lang.Math.fma(_rd3, _t11, vX)));
        dd[1] = java.lang.Math.fma(_rd2, _t11, java.lang.Math.fma(-_rd0, _t9, java.lang.Math.fma(_rd3, _t10, vY)));
        dd[2] = java.lang.Math.fma(_rd0, _t10, java.lang.Math.fma(-_rd1, _t11, java.lang.Math.fma(_rd3, _t9, vZ)));
        return dest;
    }

    /** {@code transformDirection} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 transformDirection_mulAdd(float vX, float vY, float vZ, @Mutated Float3 dest) {
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t9 = 2.0f * (sd[3] * vY - sd[4] * vX);
        float _t10 = 2.0f * (sd[5] * vX - sd[3] * vZ);
        float _t11 = 2.0f * (sd[4] * vZ - sd[5] * vY);
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = _rd1 * _t9 + (_rd3 * _t11 + vX - _rd2 * _t10);
        dd[1] = _rd2 * _t11 + (_rd3 * _t10 + vY - _rd0 * _t9);
        dd[2] = _rd0 * _t10 + (_rd3 * _t9 + vZ - _rd1 * _t11);
        return dest;
    }

    /**
     * Transform the direction by the rotation part of this transform, ignoring translation and
     * scale, and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ)}
     * @param dest the destination
     * @return dest
     */
    public Double3 transformDirection(float vX, float vY, float vZ, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return transformDirection_mulAdd(vX, vY, vZ, dest);
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t9 = 2.0f * java.lang.Math.fma(sd[3], vY, -(sd[4] * vX));
        float _t10 = 2.0f * java.lang.Math.fma(sd[5], vX, -(sd[3] * vZ));
        float _t11 = 2.0f * java.lang.Math.fma(sd[4], vZ, -(sd[5] * vY));
        dd[0] = java.lang.Math.fma(sd[4], _t9, java.lang.Math.fma(-sd[5], _t10, java.lang.Math.fma(sd[6], _t11, vX)));
        dd[1] = java.lang.Math.fma(sd[5], _t11, java.lang.Math.fma(-sd[3], _t9, java.lang.Math.fma(sd[6], _t10, vY)));
        dd[2] = java.lang.Math.fma(sd[3], _t10, java.lang.Math.fma(-sd[4], _t11, java.lang.Math.fma(sd[6], _t9, vZ)));
        return dest;
    }

    /** {@code transformDirection} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 transformDirection_mulAdd(float vX, float vY, float vZ, @Mutated Double3 dest) {
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t9 = 2.0f * (sd[3] * vY - sd[4] * vX);
        float _t10 = 2.0f * (sd[5] * vX - sd[3] * vZ);
        float _t11 = 2.0f * (sd[4] * vZ - sd[5] * vY);
        dd[0] = sd[4] * _t9 + (sd[6] * _t11 + vX - sd[5] * _t10);
        dd[1] = sd[5] * _t11 + (sd[6] * _t10 + vY - sd[3] * _t9);
        dd[2] = sd[3] * _t10 + (sd[6] * _t9 + vZ - sd[4] * _t11);
        return dest;
    }

    /**
     * Transform the given direction by the inverse of this transform's rotation (world to local),
     * ignoring translation and scale, without materializing {@code invert()}, and store the result
     * in {@code dest}.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param v the direction to transform
     * @param dest the destination
     * @return dest
     */
    public Float3 transformDirectionInverse(Float3R v, @Mutated Float3 dest) {
        float[] vData = ((Float3Impl) v).data;
        float vX = vData[0];
        float vY = vData[1];
        float vZ = vData[2];
        if (!org.joml2.internal.FmaSwitch.ON) return transformDirectionInverse_mulAdd(vX, vY, vZ, dest);
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t9 = 2.0f * java.lang.Math.fma(sd[3], vZ, -(sd[5] * vX));
        float _t10 = 2.0f * java.lang.Math.fma(sd[4], vX, -(sd[3] * vY));
        float _t11 = 2.0f * java.lang.Math.fma(sd[5], vY, -(sd[4] * vZ));
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(_rd2, _t9, java.lang.Math.fma(-_rd1, _t10, java.lang.Math.fma(_rd3, _t11, vX)));
        dd[1] = java.lang.Math.fma(_rd0, _t10, java.lang.Math.fma(-_rd2, _t11, java.lang.Math.fma(_rd3, _t9, vY)));
        dd[2] = java.lang.Math.fma(_rd1, _t11, java.lang.Math.fma(-_rd0, _t9, java.lang.Math.fma(_rd3, _t10, vZ)));
        return dest;
    }

    /**
     * Transform the given direction by the inverse of this transform's rotation (world to local),
     * ignoring translation and scale, without materializing {@code invert()}, and store the result
     * in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param v the direction to transform
     * @param dest the destination
     * @return dest
     */
    public Double3 transformDirectionInverse(Float3R v, @Mutated Double3 dest) {
        float[] vData = ((Float3Impl) v).data;
        float vX = vData[0];
        float vY = vData[1];
        float vZ = vData[2];
        if (!org.joml2.internal.FmaSwitch.ON) return transformDirectionInverse_mulAdd(vX, vY, vZ, dest);
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t9 = 2.0f * java.lang.Math.fma(sd[3], vZ, -(sd[5] * vX));
        float _t10 = 2.0f * java.lang.Math.fma(sd[4], vX, -(sd[3] * vY));
        float _t11 = 2.0f * java.lang.Math.fma(sd[5], vY, -(sd[4] * vZ));
        dd[0] = java.lang.Math.fma(sd[5], _t9, java.lang.Math.fma(-sd[4], _t10, java.lang.Math.fma(sd[6], _t11, vX)));
        dd[1] = java.lang.Math.fma(sd[3], _t10, java.lang.Math.fma(-sd[5], _t11, java.lang.Math.fma(sd[6], _t9, vY)));
        dd[2] = java.lang.Math.fma(sd[4], _t11, java.lang.Math.fma(-sd[3], _t9, java.lang.Math.fma(sd[6], _t10, vZ)));
        return dest;
    }

    /**
     * Transform the given direction by the inverse of this transform's rotation (world to local),
     * ignoring translation and scale, without materializing {@code invert()}, and store the result
     * in {@code dest}.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ)}
     * @param dest the destination
     * @return dest
     */
    public Float3 transformDirectionInverse(float vX, float vY, float vZ, @Mutated Float3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return transformDirectionInverse_mulAdd(vX, vY, vZ, dest);
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t9 = 2.0f * java.lang.Math.fma(sd[3], vZ, -(sd[5] * vX));
        float _t10 = 2.0f * java.lang.Math.fma(sd[4], vX, -(sd[3] * vY));
        float _t11 = 2.0f * java.lang.Math.fma(sd[5], vY, -(sd[4] * vZ));
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(_rd2, _t9, java.lang.Math.fma(-_rd1, _t10, java.lang.Math.fma(_rd3, _t11, vX)));
        dd[1] = java.lang.Math.fma(_rd0, _t10, java.lang.Math.fma(-_rd2, _t11, java.lang.Math.fma(_rd3, _t9, vY)));
        dd[2] = java.lang.Math.fma(_rd1, _t11, java.lang.Math.fma(-_rd0, _t9, java.lang.Math.fma(_rd3, _t10, vZ)));
        return dest;
    }

    /** {@code transformDirectionInverse} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 transformDirectionInverse_mulAdd(float vX, float vY, float vZ, @Mutated Float3 dest) {
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t9 = 2.0f * (sd[3] * vZ - sd[5] * vX);
        float _t10 = 2.0f * (sd[4] * vX - sd[3] * vY);
        float _t11 = 2.0f * (sd[5] * vY - sd[4] * vZ);
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = _rd2 * _t9 + (_rd3 * _t11 + vX - _rd1 * _t10);
        dd[1] = _rd0 * _t10 + (_rd3 * _t9 + vY - _rd2 * _t11);
        dd[2] = _rd1 * _t11 + (_rd3 * _t10 + vZ - _rd0 * _t9);
        return dest;
    }

    /**
     * Transform the given direction by the inverse of this transform's rotation (world to local),
     * ignoring translation and scale, without materializing {@code invert()}, and store the result
     * in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ)}
     * @param dest the destination
     * @return dest
     */
    public Double3 transformDirectionInverse(float vX, float vY, float vZ, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return transformDirectionInverse_mulAdd(vX, vY, vZ, dest);
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t9 = 2.0f * java.lang.Math.fma(sd[3], vZ, -(sd[5] * vX));
        float _t10 = 2.0f * java.lang.Math.fma(sd[4], vX, -(sd[3] * vY));
        float _t11 = 2.0f * java.lang.Math.fma(sd[5], vY, -(sd[4] * vZ));
        dd[0] = java.lang.Math.fma(sd[5], _t9, java.lang.Math.fma(-sd[4], _t10, java.lang.Math.fma(sd[6], _t11, vX)));
        dd[1] = java.lang.Math.fma(sd[3], _t10, java.lang.Math.fma(-sd[5], _t11, java.lang.Math.fma(sd[6], _t9, vY)));
        dd[2] = java.lang.Math.fma(sd[4], _t11, java.lang.Math.fma(-sd[3], _t9, java.lang.Math.fma(sd[6], _t10, vZ)));
        return dest;
    }

    /** {@code transformDirectionInverse} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 transformDirectionInverse_mulAdd(float vX, float vY, float vZ, @Mutated Double3 dest) {
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t9 = 2.0f * (sd[3] * vZ - sd[5] * vX);
        float _t10 = 2.0f * (sd[4] * vX - sd[3] * vY);
        float _t11 = 2.0f * (sd[5] * vY - sd[4] * vZ);
        dd[0] = sd[5] * _t9 + (sd[6] * _t11 + vX - sd[4] * _t10);
        dd[1] = sd[3] * _t10 + (sd[6] * _t9 + vY - sd[5] * _t11);
        dd[2] = sd[4] * _t11 + (sd[6] * _t10 + vZ - sd[3] * _t9);
        return dest;
    }

    /**
     * Transform {@code p} by the inverse of this transform and store the result in {@code dest}.
     * <p>
     * Valid input: the rotation of this transform must have unit length; each component of the
     * scale of this transform must be non-zero.
     *
     * @param p the position to transform
     * @param dest the destination
     * @return dest
     */
    public Float3 transformInverse(Float3R p, @Mutated Float3 dest) {
        float[] pData = ((Float3Impl) p).data;
        float pX = pData[0];
        float pY = pData[1];
        float pZ = pData[2];
        if (!org.joml2.internal.FmaSwitch.ON) return transformInverse_mulAdd(pX, pY, pZ, dest);
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t0 = pZ - sd[2];
        float _t1 = pX - sd[0];
        float _t2 = pY - sd[1];
        float _t12 = 2.0f * java.lang.Math.fma(sd[3], _t0, -(sd[5] * _t1));
        float _t13 = 2.0f * java.lang.Math.fma(sd[4], _t1, -(sd[3] * _t2));
        float _t14 = 2.0f * java.lang.Math.fma(sd[5], _t2, -(sd[4] * _t0));
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(_rd2, _t12, java.lang.Math.fma(-_rd1, _t13, java.lang.Math.fma(_rd3, _t14, _t1))) / sd[7];
        dd[1] = java.lang.Math.fma(_rd0, _t13, java.lang.Math.fma(-_rd2, _t14, java.lang.Math.fma(_rd3, _t12, _t2))) / sd[8];
        dd[2] = java.lang.Math.fma(_rd1, _t14, java.lang.Math.fma(-_rd0, _t12, java.lang.Math.fma(_rd3, _t13, _t0))) / sd[9];
        return dest;
    }

    /**
     * Transform {@code p} by the inverse of this transform and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length; each component of the
     * scale of this transform must be non-zero.
     *
     * @param p the position to transform
     * @param dest the destination
     * @return dest
     */
    public Double3 transformInverse(Float3R p, @Mutated Double3 dest) {
        float[] pData = ((Float3Impl) p).data;
        float pX = pData[0];
        float pY = pData[1];
        float pZ = pData[2];
        if (!org.joml2.internal.FmaSwitch.ON) return transformInverse_mulAdd(pX, pY, pZ, dest);
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t0 = pZ - sd[2];
        float _t1 = pX - sd[0];
        float _t2 = pY - sd[1];
        float _t12 = 2.0f * java.lang.Math.fma(sd[3], _t0, -(sd[5] * _t1));
        float _t13 = 2.0f * java.lang.Math.fma(sd[4], _t1, -(sd[3] * _t2));
        float _t14 = 2.0f * java.lang.Math.fma(sd[5], _t2, -(sd[4] * _t0));
        dd[0] = java.lang.Math.fma(sd[5], _t12, java.lang.Math.fma(-sd[4], _t13, java.lang.Math.fma(sd[6], _t14, _t1))) / sd[7];
        dd[1] = java.lang.Math.fma(sd[3], _t13, java.lang.Math.fma(-sd[5], _t14, java.lang.Math.fma(sd[6], _t12, _t2))) / sd[8];
        dd[2] = java.lang.Math.fma(sd[4], _t14, java.lang.Math.fma(-sd[3], _t12, java.lang.Math.fma(sd[6], _t13, _t0))) / sd[9];
        return dest;
    }

    /**
     * Transform ({@code pX}, {@code pY}, {@code pZ}) by the inverse of this transform and store the
     * result in {@code dest}.
     * <p>
     * Valid input: the rotation of this transform must have unit length; each component of the
     * scale of this transform must be non-zero.
     *
     * @param pX the {@code x} component of the vector {@code (pX, pY, pZ)}
     * @param pY the {@code y} component of the vector {@code (pX, pY, pZ)}
     * @param pZ the {@code z} component of the vector {@code (pX, pY, pZ)}
     * @param dest the destination
     * @return dest
     */
    public Float3 transformInverse(float pX, float pY, float pZ, @Mutated Float3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return transformInverse_mulAdd(pX, pY, pZ, dest);
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t0 = pZ - sd[2];
        float _t1 = pX - sd[0];
        float _t2 = pY - sd[1];
        float _t12 = 2.0f * java.lang.Math.fma(sd[3], _t0, -(sd[5] * _t1));
        float _t13 = 2.0f * java.lang.Math.fma(sd[4], _t1, -(sd[3] * _t2));
        float _t14 = 2.0f * java.lang.Math.fma(sd[5], _t2, -(sd[4] * _t0));
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(_rd2, _t12, java.lang.Math.fma(-_rd1, _t13, java.lang.Math.fma(_rd3, _t14, _t1))) / sd[7];
        dd[1] = java.lang.Math.fma(_rd0, _t13, java.lang.Math.fma(-_rd2, _t14, java.lang.Math.fma(_rd3, _t12, _t2))) / sd[8];
        dd[2] = java.lang.Math.fma(_rd1, _t14, java.lang.Math.fma(-_rd0, _t12, java.lang.Math.fma(_rd3, _t13, _t0))) / sd[9];
        return dest;
    }

    /** {@code transformInverse} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 transformInverse_mulAdd(float pX, float pY, float pZ, @Mutated Float3 dest) {
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t0 = pZ - sd[2];
        float _t1 = pX - sd[0];
        float _t2 = pY - sd[1];
        float _t12 = 2.0f * (sd[3] * _t0 - sd[5] * _t1);
        float _t13 = 2.0f * (sd[4] * _t1 - sd[3] * _t2);
        float _t14 = 2.0f * (sd[5] * _t2 - sd[4] * _t0);
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = (_rd2 * _t12 + (_rd3 * _t14 + _t1 - _rd1 * _t13)) / sd[7];
        dd[1] = (_rd0 * _t13 + (_rd3 * _t12 + _t2 - _rd2 * _t14)) / sd[8];
        dd[2] = (_rd1 * _t14 + (_rd3 * _t13 + _t0 - _rd0 * _t12)) / sd[9];
        return dest;
    }

    /**
     * Transform ({@code pX}, {@code pY}, {@code pZ}) by the inverse of this transform and store the
     * result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length; each component of the
     * scale of this transform must be non-zero.
     *
     * @param pX the {@code x} component of the vector {@code (pX, pY, pZ)}
     * @param pY the {@code y} component of the vector {@code (pX, pY, pZ)}
     * @param pZ the {@code z} component of the vector {@code (pX, pY, pZ)}
     * @param dest the destination
     * @return dest
     */
    public Double3 transformInverse(float pX, float pY, float pZ, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return transformInverse_mulAdd(pX, pY, pZ, dest);
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t0 = pZ - sd[2];
        float _t1 = pX - sd[0];
        float _t2 = pY - sd[1];
        float _t12 = 2.0f * java.lang.Math.fma(sd[3], _t0, -(sd[5] * _t1));
        float _t13 = 2.0f * java.lang.Math.fma(sd[4], _t1, -(sd[3] * _t2));
        float _t14 = 2.0f * java.lang.Math.fma(sd[5], _t2, -(sd[4] * _t0));
        dd[0] = java.lang.Math.fma(sd[5], _t12, java.lang.Math.fma(-sd[4], _t13, java.lang.Math.fma(sd[6], _t14, _t1))) / sd[7];
        dd[1] = java.lang.Math.fma(sd[3], _t13, java.lang.Math.fma(-sd[5], _t14, java.lang.Math.fma(sd[6], _t12, _t2))) / sd[8];
        dd[2] = java.lang.Math.fma(sd[4], _t14, java.lang.Math.fma(-sd[3], _t12, java.lang.Math.fma(sd[6], _t13, _t0))) / sd[9];
        return dest;
    }

    /** {@code transformInverse} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 transformInverse_mulAdd(float pX, float pY, float pZ, @Mutated Double3 dest) {
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t0 = pZ - sd[2];
        float _t1 = pX - sd[0];
        float _t2 = pY - sd[1];
        float _t12 = 2.0f * (sd[3] * _t0 - sd[5] * _t1);
        float _t13 = 2.0f * (sd[4] * _t1 - sd[3] * _t2);
        float _t14 = 2.0f * (sd[5] * _t2 - sd[4] * _t0);
        dd[0] = (sd[5] * _t12 + (sd[6] * _t14 + _t1 - sd[4] * _t13)) / sd[7];
        dd[1] = (sd[3] * _t13 + (sd[6] * _t12 + _t2 - sd[5] * _t14)) / sd[8];
        dd[2] = (sd[4] * _t14 + (sd[6] * _t13 + _t0 - sd[3] * _t12)) / sd[9];
        return dest;
    }

    /**
     * Transform the position by this transform, treating it as a point with an implicit
     * {@code w = 1}, and store the result in {@code dest}.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param v the position to transform
     * @param dest the destination
     * @return dest
     */
    public Float3 transformPosition(Float3R v, @Mutated Float3 dest) {
        return transform(v, dest);
    }

    /**
     * Transform the position by this transform, treating it as a point with an implicit
     * {@code w = 1}, and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param v the position to transform
     * @param dest the destination
     * @return dest
     */
    public Double3 transformPosition(Float3R v, @Mutated Double3 dest) {
        return transform(v, dest);
    }

    /**
     * Transform the position by this transform, treating it as a point with an implicit
     * {@code w = 1}, and store the result in {@code dest}.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ)}
     * @param dest the destination
     * @return dest
     */
    public Float3 transformPosition(float vX, float vY, float vZ, @Mutated Float3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return transform_mulAdd(vX, vY, vZ, dest);
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t0 = sd[8] * vY;
        float _t1 = sd[7] * vX;
        float _t2 = sd[9] * vZ;
        float _t12 = 2.0f * java.lang.Math.fma(sd[3], _t0, -(sd[4] * _t1));
        float _t13 = 2.0f * java.lang.Math.fma(sd[5], _t1, -(sd[3] * _t2));
        float _t14 = 2.0f * java.lang.Math.fma(sd[4], _t2, -(sd[5] * _t0));
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(_rd1, _t12, java.lang.Math.fma(-_rd2, _t13, java.lang.Math.fma(_rd3, _t14, java.lang.Math.fma(sd[7], vX, sd[0]))));
        dd[1] = java.lang.Math.fma(_rd2, _t14, java.lang.Math.fma(-_rd0, _t12, java.lang.Math.fma(_rd3, _t13, java.lang.Math.fma(sd[8], vY, sd[1]))));
        dd[2] = java.lang.Math.fma(_rd0, _t13, java.lang.Math.fma(-_rd1, _t14, java.lang.Math.fma(_rd3, _t12, java.lang.Math.fma(sd[9], vZ, sd[2]))));
        return dest;
    }

    /**
     * Transform the position by this transform, treating it as a point with an implicit
     * {@code w = 1}, and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ)}
     * @param dest the destination
     * @return dest
     */
    public Double3 transformPosition(float vX, float vY, float vZ, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return transform_mulAdd(vX, vY, vZ, dest);
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t0 = sd[8] * vY;
        float _t1 = sd[7] * vX;
        float _t2 = sd[9] * vZ;
        float _t12 = 2.0f * java.lang.Math.fma(sd[3], _t0, -(sd[4] * _t1));
        float _t13 = 2.0f * java.lang.Math.fma(sd[5], _t1, -(sd[3] * _t2));
        float _t14 = 2.0f * java.lang.Math.fma(sd[4], _t2, -(sd[5] * _t0));
        dd[0] = java.lang.Math.fma(sd[4], _t12, java.lang.Math.fma(-sd[5], _t13, java.lang.Math.fma(sd[6], _t14, java.lang.Math.fma(sd[7], vX, sd[0]))));
        dd[1] = java.lang.Math.fma(sd[5], _t14, java.lang.Math.fma(-sd[3], _t12, java.lang.Math.fma(sd[6], _t13, java.lang.Math.fma(sd[8], vY, sd[1]))));
        dd[2] = java.lang.Math.fma(sd[3], _t13, java.lang.Math.fma(-sd[4], _t14, java.lang.Math.fma(sd[6], _t12, java.lang.Math.fma(sd[9], vZ, sd[2]))));
        return dest;
    }

    /**
     * Transform the given position by the inverse of this transform (world to local), without
     * materializing {@code invert()}, and store the result in {@code dest}.
     * <p>
     * Valid input: the rotation of this transform must have unit length; each component of the
     * scale of this transform must be non-zero.
     *
     * @param p the position to transform
     * @param dest the destination
     * @return dest
     */
    public Float3 transformPositionInverse(Float3R p, @Mutated Float3 dest) {
        return transformInverse(p, dest);
    }

    /**
     * Transform the given position by the inverse of this transform (world to local), without
     * materializing {@code invert()}, and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length; each component of the
     * scale of this transform must be non-zero.
     *
     * @param p the position to transform
     * @param dest the destination
     * @return dest
     */
    public Double3 transformPositionInverse(Float3R p, @Mutated Double3 dest) {
        return transformInverse(p, dest);
    }

    /**
     * Transform the given position by the inverse of this transform (world to local), without
     * materializing {@code invert()}, and store the result in {@code dest}.
     * <p>
     * Valid input: the rotation of this transform must have unit length; each component of the
     * scale of this transform must be non-zero.
     *
     * @param pX the {@code x} component of the vector {@code (pX, pY, pZ)}
     * @param pY the {@code y} component of the vector {@code (pX, pY, pZ)}
     * @param pZ the {@code z} component of the vector {@code (pX, pY, pZ)}
     * @param dest the destination
     * @return dest
     */
    public Float3 transformPositionInverse(float pX, float pY, float pZ, @Mutated Float3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return transformInverse_mulAdd(pX, pY, pZ, dest);
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t0 = pZ - sd[2];
        float _t1 = pX - sd[0];
        float _t2 = pY - sd[1];
        float _t12 = 2.0f * java.lang.Math.fma(sd[3], _t0, -(sd[5] * _t1));
        float _t13 = 2.0f * java.lang.Math.fma(sd[4], _t1, -(sd[3] * _t2));
        float _t14 = 2.0f * java.lang.Math.fma(sd[5], _t2, -(sd[4] * _t0));
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(_rd2, _t12, java.lang.Math.fma(-_rd1, _t13, java.lang.Math.fma(_rd3, _t14, _t1))) / sd[7];
        dd[1] = java.lang.Math.fma(_rd0, _t13, java.lang.Math.fma(-_rd2, _t14, java.lang.Math.fma(_rd3, _t12, _t2))) / sd[8];
        dd[2] = java.lang.Math.fma(_rd1, _t14, java.lang.Math.fma(-_rd0, _t12, java.lang.Math.fma(_rd3, _t13, _t0))) / sd[9];
        return dest;
    }

    /**
     * Transform the given position by the inverse of this transform (world to local), without
     * materializing {@code invert()}, and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length; each component of the
     * scale of this transform must be non-zero.
     *
     * @param pX the {@code x} component of the vector {@code (pX, pY, pZ)}
     * @param pY the {@code y} component of the vector {@code (pX, pY, pZ)}
     * @param pZ the {@code z} component of the vector {@code (pX, pY, pZ)}
     * @param dest the destination
     * @return dest
     */
    public Double3 transformPositionInverse(float pX, float pY, float pZ, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return transformInverse_mulAdd(pX, pY, pZ, dest);
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t0 = pZ - sd[2];
        float _t1 = pX - sd[0];
        float _t2 = pY - sd[1];
        float _t12 = 2.0f * java.lang.Math.fma(sd[3], _t0, -(sd[5] * _t1));
        float _t13 = 2.0f * java.lang.Math.fma(sd[4], _t1, -(sd[3] * _t2));
        float _t14 = 2.0f * java.lang.Math.fma(sd[5], _t2, -(sd[4] * _t0));
        dd[0] = java.lang.Math.fma(sd[5], _t12, java.lang.Math.fma(-sd[4], _t13, java.lang.Math.fma(sd[6], _t14, _t1))) / sd[7];
        dd[1] = java.lang.Math.fma(sd[3], _t13, java.lang.Math.fma(-sd[5], _t14, java.lang.Math.fma(sd[6], _t12, _t2))) / sd[8];
        dd[2] = java.lang.Math.fma(sd[4], _t14, java.lang.Math.fma(-sd[3], _t12, java.lang.Math.fma(sd[6], _t13, _t0))) / sd[9];
        return dest;
    }

    /**
     * Transform the given vector by the linear part of this transform, i.e. apply its scale and
     * rotation but not its translation, and store the result in {@code dest}.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param v the vector to transform
     * @param dest the destination
     * @return dest
     */
    public Float3 transformVector(Float3R v, @Mutated Float3 dest) {
        float[] vData = ((Float3Impl) v).data;
        float vX = vData[0];
        float vY = vData[1];
        float vZ = vData[2];
        if (!org.joml2.internal.FmaSwitch.ON) return transformVector_mulAdd(vX, vY, vZ, dest);
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t3 = sd[8] * vY;
        float _t4 = sd[7] * vX;
        float _t5 = sd[9] * vZ;
        float _t15 = 2.0f * java.lang.Math.fma(sd[3], _t3, -(sd[4] * _t4));
        float _t16 = 2.0f * java.lang.Math.fma(sd[5], _t4, -(sd[3] * _t5));
        float _t17 = 2.0f * java.lang.Math.fma(sd[4], _t5, -(sd[5] * _t3));
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(_rd1, _t15, java.lang.Math.fma(-_rd2, _t16, java.lang.Math.fma(_rd3, _t17, _t4)));
        dd[1] = java.lang.Math.fma(_rd2, _t17, java.lang.Math.fma(-_rd0, _t15, java.lang.Math.fma(_rd3, _t16, _t3)));
        dd[2] = java.lang.Math.fma(_rd0, _t16, java.lang.Math.fma(-_rd1, _t17, java.lang.Math.fma(_rd3, _t15, _t5)));
        return dest;
    }

    /**
     * Transform the given vector by the linear part of this transform, i.e. apply its scale and
     * rotation but not its translation, and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param v the vector to transform
     * @param dest the destination
     * @return dest
     */
    public Double3 transformVector(Float3R v, @Mutated Double3 dest) {
        float[] vData = ((Float3Impl) v).data;
        float vX = vData[0];
        float vY = vData[1];
        float vZ = vData[2];
        if (!org.joml2.internal.FmaSwitch.ON) return transformVector_mulAdd(vX, vY, vZ, dest);
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t3 = sd[8] * vY;
        float _t4 = sd[7] * vX;
        float _t5 = sd[9] * vZ;
        float _t15 = 2.0f * java.lang.Math.fma(sd[3], _t3, -(sd[4] * _t4));
        float _t16 = 2.0f * java.lang.Math.fma(sd[5], _t4, -(sd[3] * _t5));
        float _t17 = 2.0f * java.lang.Math.fma(sd[4], _t5, -(sd[5] * _t3));
        dd[0] = java.lang.Math.fma(sd[4], _t15, java.lang.Math.fma(-sd[5], _t16, java.lang.Math.fma(sd[6], _t17, _t4)));
        dd[1] = java.lang.Math.fma(sd[5], _t17, java.lang.Math.fma(-sd[3], _t15, java.lang.Math.fma(sd[6], _t16, _t3)));
        dd[2] = java.lang.Math.fma(sd[3], _t16, java.lang.Math.fma(-sd[4], _t17, java.lang.Math.fma(sd[6], _t15, _t5)));
        return dest;
    }

    /**
     * Transform the given vector by the linear part of this transform, i.e. apply its scale and
     * rotation but not its translation, and store the result in {@code dest}.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ)}
     * @param dest the destination
     * @return dest
     */
    public Float3 transformVector(float vX, float vY, float vZ, @Mutated Float3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return transformVector_mulAdd(vX, vY, vZ, dest);
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t3 = sd[8] * vY;
        float _t4 = sd[7] * vX;
        float _t5 = sd[9] * vZ;
        float _t15 = 2.0f * java.lang.Math.fma(sd[3], _t3, -(sd[4] * _t4));
        float _t16 = 2.0f * java.lang.Math.fma(sd[5], _t4, -(sd[3] * _t5));
        float _t17 = 2.0f * java.lang.Math.fma(sd[4], _t5, -(sd[5] * _t3));
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(_rd1, _t15, java.lang.Math.fma(-_rd2, _t16, java.lang.Math.fma(_rd3, _t17, _t4)));
        dd[1] = java.lang.Math.fma(_rd2, _t17, java.lang.Math.fma(-_rd0, _t15, java.lang.Math.fma(_rd3, _t16, _t3)));
        dd[2] = java.lang.Math.fma(_rd0, _t16, java.lang.Math.fma(-_rd1, _t17, java.lang.Math.fma(_rd3, _t15, _t5)));
        return dest;
    }

    /** {@code transformVector} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 transformVector_mulAdd(float vX, float vY, float vZ, @Mutated Float3 dest) {
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t3 = sd[8] * vY;
        float _t4 = sd[7] * vX;
        float _t5 = sd[9] * vZ;
        float _t15 = 2.0f * (sd[3] * _t3 - sd[4] * _t4);
        float _t16 = 2.0f * (sd[5] * _t4 - sd[3] * _t5);
        float _t17 = 2.0f * (sd[4] * _t5 - sd[5] * _t3);
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = _rd1 * _t15 + (_rd3 * _t17 + _t4 - _rd2 * _t16);
        dd[1] = _rd2 * _t17 + (_rd3 * _t16 + _t3 - _rd0 * _t15);
        dd[2] = _rd0 * _t16 + (_rd3 * _t15 + _t5 - _rd1 * _t17);
        return dest;
    }

    /**
     * Transform the given vector by the linear part of this transform, i.e. apply its scale and
     * rotation but not its translation, and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ)}
     * @param dest the destination
     * @return dest
     */
    public Double3 transformVector(float vX, float vY, float vZ, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return transformVector_mulAdd(vX, vY, vZ, dest);
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t3 = sd[8] * vY;
        float _t4 = sd[7] * vX;
        float _t5 = sd[9] * vZ;
        float _t15 = 2.0f * java.lang.Math.fma(sd[3], _t3, -(sd[4] * _t4));
        float _t16 = 2.0f * java.lang.Math.fma(sd[5], _t4, -(sd[3] * _t5));
        float _t17 = 2.0f * java.lang.Math.fma(sd[4], _t5, -(sd[5] * _t3));
        dd[0] = java.lang.Math.fma(sd[4], _t15, java.lang.Math.fma(-sd[5], _t16, java.lang.Math.fma(sd[6], _t17, _t4)));
        dd[1] = java.lang.Math.fma(sd[5], _t17, java.lang.Math.fma(-sd[3], _t15, java.lang.Math.fma(sd[6], _t16, _t3)));
        dd[2] = java.lang.Math.fma(sd[3], _t16, java.lang.Math.fma(-sd[4], _t17, java.lang.Math.fma(sd[6], _t15, _t5)));
        return dest;
    }

    /** {@code transformVector} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 transformVector_mulAdd(float vX, float vY, float vZ, @Mutated Double3 dest) {
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t3 = sd[8] * vY;
        float _t4 = sd[7] * vX;
        float _t5 = sd[9] * vZ;
        float _t15 = 2.0f * (sd[3] * _t3 - sd[4] * _t4);
        float _t16 = 2.0f * (sd[5] * _t4 - sd[3] * _t5);
        float _t17 = 2.0f * (sd[4] * _t5 - sd[5] * _t3);
        dd[0] = sd[4] * _t15 + (sd[6] * _t17 + _t4 - sd[5] * _t16);
        dd[1] = sd[5] * _t17 + (sd[6] * _t16 + _t3 - sd[3] * _t15);
        dd[2] = sd[3] * _t16 + (sd[6] * _t15 + _t5 - sd[4] * _t17);
        return dest;
    }

    /**
     * Transform the given vector by the inverse of this transform's linear part (world to local),
     * i.e. undo its rotation and scale but not its translation, without materializing
     * {@code invert()}, and store the result in {@code dest}.
     * <p>
     * Valid input: the rotation of this transform must have unit length; each component of the
     * scale of this transform must be non-zero.
     *
     * @param v the vector to transform
     * @param dest the destination
     * @return dest
     */
    public Float3 transformVectorInverse(Float3R v, @Mutated Float3 dest) {
        float[] vData = ((Float3Impl) v).data;
        float vX = vData[0];
        float vY = vData[1];
        float vZ = vData[2];
        if (!org.joml2.internal.FmaSwitch.ON) return transformVectorInverse_mulAdd(vX, vY, vZ, dest);
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t9 = 2.0f * java.lang.Math.fma(sd[3], vZ, -(sd[5] * vX));
        float _t10 = 2.0f * java.lang.Math.fma(sd[4], vX, -(sd[3] * vY));
        float _t11 = 2.0f * java.lang.Math.fma(sd[5], vY, -(sd[4] * vZ));
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(_rd2, _t9, java.lang.Math.fma(-_rd1, _t10, java.lang.Math.fma(_rd3, _t11, vX))) / sd[7];
        dd[1] = java.lang.Math.fma(_rd0, _t10, java.lang.Math.fma(-_rd2, _t11, java.lang.Math.fma(_rd3, _t9, vY))) / sd[8];
        dd[2] = java.lang.Math.fma(_rd1, _t11, java.lang.Math.fma(-_rd0, _t9, java.lang.Math.fma(_rd3, _t10, vZ))) / sd[9];
        return dest;
    }

    /**
     * Transform the given vector by the inverse of this transform's linear part (world to local),
     * i.e. undo its rotation and scale but not its translation, without materializing
     * {@code invert()}, and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length; each component of the
     * scale of this transform must be non-zero.
     *
     * @param v the vector to transform
     * @param dest the destination
     * @return dest
     */
    public Double3 transformVectorInverse(Float3R v, @Mutated Double3 dest) {
        float[] vData = ((Float3Impl) v).data;
        float vX = vData[0];
        float vY = vData[1];
        float vZ = vData[2];
        if (!org.joml2.internal.FmaSwitch.ON) return transformVectorInverse_mulAdd(vX, vY, vZ, dest);
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t9 = 2.0f * java.lang.Math.fma(sd[3], vZ, -(sd[5] * vX));
        float _t10 = 2.0f * java.lang.Math.fma(sd[4], vX, -(sd[3] * vY));
        float _t11 = 2.0f * java.lang.Math.fma(sd[5], vY, -(sd[4] * vZ));
        dd[0] = java.lang.Math.fma(sd[5], _t9, java.lang.Math.fma(-sd[4], _t10, java.lang.Math.fma(sd[6], _t11, vX))) / sd[7];
        dd[1] = java.lang.Math.fma(sd[3], _t10, java.lang.Math.fma(-sd[5], _t11, java.lang.Math.fma(sd[6], _t9, vY))) / sd[8];
        dd[2] = java.lang.Math.fma(sd[4], _t11, java.lang.Math.fma(-sd[3], _t9, java.lang.Math.fma(sd[6], _t10, vZ))) / sd[9];
        return dest;
    }

    /**
     * Transform the given vector by the inverse of this transform's linear part (world to local),
     * i.e. undo its rotation and scale but not its translation, without materializing
     * {@code invert()}, and store the result in {@code dest}.
     * <p>
     * Valid input: the rotation of this transform must have unit length; each component of the
     * scale of this transform must be non-zero.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ)}
     * @param dest the destination
     * @return dest
     */
    public Float3 transformVectorInverse(float vX, float vY, float vZ, @Mutated Float3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return transformVectorInverse_mulAdd(vX, vY, vZ, dest);
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t9 = 2.0f * java.lang.Math.fma(sd[3], vZ, -(sd[5] * vX));
        float _t10 = 2.0f * java.lang.Math.fma(sd[4], vX, -(sd[3] * vY));
        float _t11 = 2.0f * java.lang.Math.fma(sd[5], vY, -(sd[4] * vZ));
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(_rd2, _t9, java.lang.Math.fma(-_rd1, _t10, java.lang.Math.fma(_rd3, _t11, vX))) / sd[7];
        dd[1] = java.lang.Math.fma(_rd0, _t10, java.lang.Math.fma(-_rd2, _t11, java.lang.Math.fma(_rd3, _t9, vY))) / sd[8];
        dd[2] = java.lang.Math.fma(_rd1, _t11, java.lang.Math.fma(-_rd0, _t9, java.lang.Math.fma(_rd3, _t10, vZ))) / sd[9];
        return dest;
    }

    /** {@code transformVectorInverse} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 transformVectorInverse_mulAdd(float vX, float vY, float vZ, @Mutated Float3 dest) {
        float[] sd = this.data;
        float[] dd = ((Float3Impl) dest).data;
        float _t9 = 2.0f * (sd[3] * vZ - sd[5] * vX);
        float _t10 = 2.0f * (sd[4] * vX - sd[3] * vY);
        float _t11 = 2.0f * (sd[5] * vY - sd[4] * vZ);
        float _rd0 = sd[3];
        float _rd1 = sd[4];
        float _rd2 = sd[5];
        float _rd3 = sd[6];
        dd[0] = (_rd2 * _t9 + (_rd3 * _t11 + vX - _rd1 * _t10)) / sd[7];
        dd[1] = (_rd0 * _t10 + (_rd3 * _t9 + vY - _rd2 * _t11)) / sd[8];
        dd[2] = (_rd1 * _t11 + (_rd3 * _t10 + vZ - _rd0 * _t9)) / sd[9];
        return dest;
    }

    /**
     * Transform the given vector by the inverse of this transform's linear part (world to local),
     * i.e. undo its rotation and scale but not its translation, without materializing
     * {@code invert()}, and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the rotation of this transform must have unit length; each component of the
     * scale of this transform must be non-zero.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ)}
     * @param dest the destination
     * @return dest
     */
    public Double3 transformVectorInverse(float vX, float vY, float vZ, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return transformVectorInverse_mulAdd(vX, vY, vZ, dest);
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t9 = 2.0f * java.lang.Math.fma(sd[3], vZ, -(sd[5] * vX));
        float _t10 = 2.0f * java.lang.Math.fma(sd[4], vX, -(sd[3] * vY));
        float _t11 = 2.0f * java.lang.Math.fma(sd[5], vY, -(sd[4] * vZ));
        dd[0] = java.lang.Math.fma(sd[5], _t9, java.lang.Math.fma(-sd[4], _t10, java.lang.Math.fma(sd[6], _t11, vX))) / sd[7];
        dd[1] = java.lang.Math.fma(sd[3], _t10, java.lang.Math.fma(-sd[5], _t11, java.lang.Math.fma(sd[6], _t9, vY))) / sd[8];
        dd[2] = java.lang.Math.fma(sd[4], _t11, java.lang.Math.fma(-sd[3], _t9, java.lang.Math.fma(sd[6], _t10, vZ))) / sd[9];
        return dest;
    }

    /** {@code transformVectorInverse} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 transformVectorInverse_mulAdd(float vX, float vY, float vZ, @Mutated Double3 dest) {
        float[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        float _t9 = 2.0f * (sd[3] * vZ - sd[5] * vX);
        float _t10 = 2.0f * (sd[4] * vX - sd[3] * vY);
        float _t11 = 2.0f * (sd[5] * vY - sd[4] * vZ);
        dd[0] = (sd[5] * _t9 + (sd[6] * _t11 + vX - sd[4] * _t10)) / sd[7];
        dd[1] = (sd[3] * _t10 + (sd[6] * _t9 + vY - sd[5] * _t11)) / sd[8];
        dd[2] = (sd[4] * _t11 + (sd[6] * _t10 + vZ - sd[3] * _t9)) / sd[9];
        return dest;
    }

    public float tX() { return data[0]; }
    public float tY() { return data[1]; }
    public float tZ() { return data[2]; }
    public float rX() { return data[3]; }
    public float rY() { return data[4]; }
    public float rZ() { return data[5]; }
    public float rW() { return data[6]; }
    public float sX() { return data[7]; }
    public float sY() { return data[8]; }
    public float sZ() { return data[9]; }

    @Override public String toString() {
        return "FloatTransform(" + this.data[0] + ", " + this.data[1] + ", " + this.data[2] + ", " + this.data[3] + ", " + this.data[4] + ", " + this.data[5] + ", " + this.data[6] + ", " + this.data[7] + ", " + this.data[8] + ", " + this.data[9] + ")";
    }

    @Override public boolean equals(@org.jspecify.annotations.Nullable Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof FloatTransformImpl)) return false;
        FloatTransformImpl o = (FloatTransformImpl) obj;
        return java.util.Arrays.equals(data, o.data);
    }

    @Override public int hashCode() {
        return java.util.Arrays.hashCode(data);
    }

    @Override public boolean isFinite() {
        return Float.isFinite(data[0])
            && Float.isFinite(data[1])
            && Float.isFinite(data[2])
            && Float.isFinite(data[3])
            && Float.isFinite(data[4])
            && Float.isFinite(data[5])
            && Float.isFinite(data[6])
            && Float.isFinite(data[7])
            && Float.isFinite(data[8])
            && Float.isFinite(data[9]);
    }

    @Override public boolean isNaN() {
        return Float.isNaN(data[0])
            || Float.isNaN(data[1])
            || Float.isNaN(data[2])
            || Float.isNaN(data[3])
            || Float.isNaN(data[4])
            || Float.isNaN(data[5])
            || Float.isNaN(data[6])
            || Float.isNaN(data[7])
            || Float.isNaN(data[8])
            || Float.isNaN(data[9]);
    }

    @Override public boolean equalsEpsilon(FloatTransformR other, float epsilon) {
        float[] otherData = ((FloatTransformImpl) other).data;
        float[] sd = this.data;
        return java.lang.Math.abs(sd[0] - otherData[0]) <= epsilon
            && java.lang.Math.abs(sd[1] - otherData[1]) <= epsilon
            && java.lang.Math.abs(sd[2] - otherData[2]) <= epsilon
            && java.lang.Math.abs(sd[3] - otherData[3]) <= epsilon
            && java.lang.Math.abs(sd[4] - otherData[4]) <= epsilon
            && java.lang.Math.abs(sd[5] - otherData[5]) <= epsilon
            && java.lang.Math.abs(sd[6] - otherData[6]) <= epsilon
            && java.lang.Math.abs(sd[7] - otherData[7]) <= epsilon
            && java.lang.Math.abs(sd[8] - otherData[8]) <= epsilon
            && java.lang.Math.abs(sd[9] - otherData[9]) <= epsilon;
    }

    public float[] store(@Mutated float[] dest, int offset) {
        dest[offset] = this.data[0];
        dest[offset + 1] = this.data[1];
        dest[offset + 2] = this.data[2];
        dest[offset + 3] = this.data[3];
        dest[offset + 4] = this.data[4];
        dest[offset + 5] = this.data[5];
        dest[offset + 6] = this.data[6];
        dest[offset + 7] = this.data[7];
        dest[offset + 8] = this.data[8];
        dest[offset + 9] = this.data[9];
        return dest;
    }

    @Mutated public FloatTransform load(float[] src, int offset) {
        this.data[0] = src[offset];
        this.data[1] = src[offset + 1];
        this.data[2] = src[offset + 2];
        this.data[3] = src[offset + 3];
        this.data[4] = src[offset + 4];
        this.data[5] = src[offset + 5];
        this.data[6] = src[offset + 6];
        this.data[7] = src[offset + 7];
        this.data[8] = src[offset + 8];
        this.data[9] = src[offset + 9];
        return this;
    }

    public FloatBuffer store(@Mutated FloatBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, buf.position(), buf);
    }

    public FloatBuffer storeAbsolute(int index, @Mutated FloatBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, index, buf);
    }

    public FloatBuffer storeRelative(@Mutated FloatBuffer buf) {
        if (buf.remaining() < 10) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeAbsolute(this, pos, buf);
        buf.position(pos + 10);
        return buf;
    }

    @Mutated public FloatTransform load(FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(this, buf.position(), buf);
    }

    @Mutated public FloatTransform loadAbsolute(int index, FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(this, index, buf);
    }

    @Mutated public FloatTransform loadRelative(FloatBuffer buf) {
        if (buf.remaining() < 10) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadAbsolute(this, pos, buf);
        buf.position(pos + 10);
        return this;
    }

    public ByteBuffer store(@Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, buf.position(), buf);
    }

    public ByteBuffer storeAbsolute(int index, @Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, index, buf);
    }

    public ByteBuffer storeRelative(@Mutated ByteBuffer buf) {
        if (buf.remaining() < 40) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeAbsolute(this, pos, buf);
        buf.position(pos + 40);
        return buf;
    }

    @Mutated public FloatTransform load(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(this, buf.position(), buf);
    }

    @Mutated public FloatTransform loadAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(this, index, buf);
    }

    @Mutated public FloatTransform loadRelative(ByteBuffer buf) {
        if (buf.remaining() < 40) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadAbsolute(this, pos, buf);
        buf.position(pos + 40);
        return this;
    }

    public FloatTransform storeUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeUnsafe(this, address);
    }

    @Mutated public FloatTransform loadUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadUnsafe(this, address);
    }

    public MemorySegment store(@Mutated MemorySegment dest) { return StoreLoad.SEG_OPS.store(this, 0L, dest); }

    public MemorySegment store(long offset, @Mutated MemorySegment dest) {
        return StoreLoad.SEG_OPS.store(this, offset, dest);
    }

    @Mutated public FloatTransform load(MemorySegment src) { return StoreLoad.SEG_OPS.load(this, 0L, src); }

    @Mutated public FloatTransform load(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.load(this, offset, src);
    }

    public double[] store(@Mutated double[] dest, int offset) {
        dest[offset] = this.data[0];
        dest[offset + 1] = this.data[1];
        dest[offset + 2] = this.data[2];
        dest[offset + 3] = this.data[3];
        dest[offset + 4] = this.data[4];
        dest[offset + 5] = this.data[5];
        dest[offset + 6] = this.data[6];
        dest[offset + 7] = this.data[7];
        dest[offset + 8] = this.data[8];
        dest[offset + 9] = this.data[9];
        return dest;
    }

    @Mutated public FloatTransform load(double[] src, int offset) {
        this.data[0] = (float) src[offset];
        this.data[1] = (float) src[offset + 1];
        this.data[2] = (float) src[offset + 2];
        this.data[3] = (float) src[offset + 3];
        this.data[4] = (float) src[offset + 4];
        this.data[5] = (float) src[offset + 5];
        this.data[6] = (float) src[offset + 6];
        this.data[7] = (float) src[offset + 7];
        this.data[8] = (float) src[offset + 8];
        this.data[9] = (float) src[offset + 9];
        return this;
    }

    public DoubleBuffer store(@Mutated DoubleBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, buf.position(), buf);
    }

    public DoubleBuffer storeAbsolute(int index, @Mutated DoubleBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, index, buf);
    }

    public DoubleBuffer storeRelative(@Mutated DoubleBuffer buf) {
        if (buf.remaining() < 10) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeAbsolute(this, pos, buf);
        buf.position(pos + 10);
        return buf;
    }

    @Mutated public FloatTransform load(DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(this, buf.position(), buf);
    }

    @Mutated public FloatTransform loadAbsolute(int index, DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(this, index, buf);
    }

    @Mutated public FloatTransform loadRelative(DoubleBuffer buf) {
        if (buf.remaining() < 10) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadAbsolute(this, pos, buf);
        buf.position(pos + 10);
        return this;
    }

    public ByteBuffer storeDouble(@Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeDoubleAbsolute(this, buf.position(), buf);
    }

    public ByteBuffer storeDoubleAbsolute(int index, @Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeDoubleAbsolute(this, index, buf);
    }

    public ByteBuffer storeDoubleRelative(@Mutated ByteBuffer buf) {
        if (buf.remaining() < 80) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeDoubleAbsolute(this, pos, buf);
        buf.position(pos + 80);
        return buf;
    }

    @Mutated public FloatTransform loadDouble(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadDoubleAbsolute(this, buf.position(), buf);
    }

    @Mutated public FloatTransform loadDoubleAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadDoubleAbsolute(this, index, buf);
    }

    @Mutated public FloatTransform loadDoubleRelative(ByteBuffer buf) {
        if (buf.remaining() < 80) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadDoubleAbsolute(this, pos, buf);
        buf.position(pos + 80);
        return this;
    }

    public FloatTransform storeDoubleUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeDoubleUnsafe(this, address);
    }

    @Mutated public FloatTransform loadDoubleUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadDoubleUnsafe(this, address);
    }

    public MemorySegment storeDouble(@Mutated MemorySegment dest) { return StoreLoad.SEG_OPS.storeDouble(this, 0L, dest); }

    public MemorySegment storeDouble(long offset, @Mutated MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeDouble(this, offset, dest);
    }

    @Mutated public FloatTransform loadDouble(MemorySegment src) { return StoreLoad.SEG_OPS.loadDouble(this, 0L, src); }

    @Mutated public FloatTransform loadDouble(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.loadDouble(this, offset, src);
    }

    private static final VectorSpecies<Float> COL_SPECIES = FloatVector.SPECIES_128;
    private static final FloatVector VEC_1 = FloatVector.fromArray(COL_SPECIES, new float[] {0.0f, 0.0f, 0.0f, 1.0f}, 0);
    private static final FloatVector VEC_2 = FloatVector.fromArray(COL_SPECIES, new float[] {0.0f, 0.0f, 0.0f, 0.0f}, 0);
    private static final float[] DATA_0 = new float[] {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f};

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
