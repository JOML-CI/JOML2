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
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;

/**
 * Generated implementation of {@link DoubleRigid} backed by a {@code double[]} array, with Vector
 * API SIMD kernels where profitable.
 * <p>
 * Not part of the public API - obtain instances through the {@link Joml} factory methods.
 */
public final class DoubleRigidImpl implements DoubleRigid {
    public double[] data;

    /** Store/load dispatch targets, picked on the first store/load (see {@code Joml.storeLoadBackend()}). */
    private static final class StoreLoad {
        static final DoubleRigidSegOps SEG_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new DoubleRigidSegOpsUnsafe()
            : new DoubleRigidSegOpsMS();
        static final DoubleRigidBbOps BB_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new DoubleRigidBbOpsUnsafe()
            : new DoubleRigidBbOpsApi();
        static final DoubleRigidRawOps RAW_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new DoubleRigidRawOpsUnsafe()
            : new DoubleRigidRawOpsApi();
    }

    public DoubleRigidImpl() {
        data = new double[7];
        data[6] = 1;
    }

    public DoubleRigidImpl(double tX, double tY, double tZ, double rX, double rY, double rZ, double rW) {
        double[] dd = this.data = new double[7];
        dd[0] = tX;
        dd[1] = tY;
        dd[2] = tZ;
        dd[3] = rX;
        dd[4] = rY;
        dd[5] = rZ;
        dd[6] = rW;
    }

    public DoubleRigidImpl(DoubleRigidR src) {
        double[] srcData = ((DoubleRigidImpl) src).data;
        double[] dd = this.data = new double[7];
        dd[0] = srcData[0];
        dd[1] = srcData[1];
        dd[2] = srcData[2];
        dd[3] = srcData[3];
        dd[4] = srcData[4];
        dd[5] = srcData[5];
        dd[6] = srcData[6];
    }

    /**
     * Set this rigid transform to the rotation of {@code angle} radians about the axis
     * {@code axis}, combined with a translation by {@code translation}.
     * <p>
     * Valid input: {@code axis} must have unit length.
     *
     * @param axis the rotation axis
     * @param angle the angle in radians
     * @param translation the translation
     * @return this
     */
    @Mutated public DoubleRigid makeFromAxisAngle(Double3R axis, double angle, Double3R translation) {
        double[] axisData = ((Double3Impl) axis).data;
        double[] translationData = ((Double3Impl) translation).data;
        double axisX = axisData[0];
        double axisY = axisData[1];
        double axisZ = axisData[2];
        double translationY = translationData[1];
        double translationZ = translationData[2];
        double[] dd = this.data;
        double _t0 = 0.5 * angle;
        double _t1 = Math.sinWithCos(_t0);
        dd[0] = translationData[0];
        dd[1] = translationY;
        dd[2] = translationZ;
        dd[3] = axisX * _t1;
        dd[4] = axisY * _t1;
        dd[5] = axisZ * _t1;
        dd[6] = Math.cosWithSin(_t0);
        return this;
    }

    /**
     * Set this rigid transform to the rotation of {@code angle} radians about the axis
     * ({@code axisX}, {@code axisY}, {@code axisZ}), combined with a translation by
     * ({@code translationX}, {@code translationY}, {@code translationZ}).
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
    @Mutated public DoubleRigid makeFromAxisAngle(double axisX, double axisY, double axisZ, double angle, double translationX, double translationY, double translationZ) {
        double[] dd = this.data;
        double _t0 = 0.5 * angle;
        double _t1 = Math.sinWithCos(_t0);
        dd[0] = translationX;
        dd[1] = translationY;
        dd[2] = translationZ;
        dd[3] = axisX * _t1;
        dd[4] = axisY * _t1;
        dd[5] = axisZ * _t1;
        dd[6] = Math.cosWithSin(_t0);
        return this;
    }

    /**
     * Set this rigid transform to a rigid transformation that first rotates by {@code rotation} and
     * then translates by {@code translation} ({@code T * R}).
     * <p>
     * Valid input: {@code rotation} must have unit length.
     *
     * @param translation the translation
     * @param rotation the rotation
     * @return this
     */
    @Mutated public DoubleRigid makeTranslationRotation(Double3R translation, DoubleQuatR rotation) {
        double[] translationData = ((Double3Impl) translation).data;
        double[] rotationData = ((DoubleQuatImpl) rotation).data;
        double translationY = translationData[1];
        double translationZ = translationData[2];
        double rotationX = rotationData[0];
        double rotationY = rotationData[1];
        double rotationZ = rotationData[2];
        double rotationW = rotationData[3];
        double[] dd = this.data;
        dd[0] = translationData[0];
        dd[1] = translationY;
        dd[2] = translationZ;
        dd[3] = rotationX;
        dd[4] = rotationY;
        dd[5] = rotationZ;
        dd[6] = rotationW;
        return this;
    }

    /**
     * Set this rigid transform to a rigid transformation that first rotates by ({@code rotationX},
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
    @Mutated public DoubleRigid makeTranslationRotation(double translationX, double translationY, double translationZ, double rotationX, double rotationY, double rotationZ, double rotationW) {
        double[] dd = this.data;
        dd[0] = translationX;
        dd[1] = translationY;
        dd[2] = translationZ;
        dd[3] = rotationX;
        dd[4] = rotationY;
        dd[5] = rotationZ;
        dd[6] = rotationW;
        return this;
    }

    /**
     * Set this rigid transform to the given values.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param v the rigid transform to copy
     * @return this
     */
    @Mutated public DoubleRigid set(DoubleRigidR v) {
        double[] vData = ((DoubleRigidImpl) v).data;
        double vTY = vData[1];
        double vTZ = vData[2];
        double vRX = vData[3];
        double vRY = vData[4];
        double vRZ = vData[5];
        double vRW = vData[6];
        double[] dd = this.data;
        dd[0] = vData[0];
        dd[1] = vTY;
        dd[2] = vTZ;
        dd[3] = vRX;
        dd[4] = vRY;
        dd[5] = vRZ;
        dd[6] = vRW;
        return this;
    }

    /**
     * Set this rigid transform to the given values.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param vTX the {@code tX} component of the rigid transform
     *        {@code (vTX, vTY, vTZ, vRX, vRY, vRZ, vRW)}
     * @param vTY the {@code tY} component of the rigid transform
     *        {@code (vTX, vTY, vTZ, vRX, vRY, vRZ, vRW)}
     * @param vTZ the {@code tZ} component of the rigid transform
     *        {@code (vTX, vTY, vTZ, vRX, vRY, vRZ, vRW)}
     * @param vRX the {@code rX} component of the rigid transform
     *        {@code (vTX, vTY, vTZ, vRX, vRY, vRZ, vRW)}
     * @param vRY the {@code rY} component of the rigid transform
     *        {@code (vTX, vTY, vTZ, vRX, vRY, vRZ, vRW)}
     * @param vRZ the {@code rZ} component of the rigid transform
     *        {@code (vTX, vTY, vTZ, vRX, vRY, vRZ, vRW)}
     * @param vRW the {@code rW} component of the rigid transform
     *        {@code (vTX, vTY, vTZ, vRX, vRY, vRZ, vRW)}
     * @return this
     */
    @Mutated public DoubleRigid set(double vTX, double vTY, double vTZ, double vRX, double vRY, double vRZ, double vRW) {
        double[] dd = this.data;
        dd[0] = vTX;
        dd[1] = vTY;
        dd[2] = vTZ;
        dd[3] = vRX;
        dd[4] = vRY;
        dd[5] = vRZ;
        dd[6] = vRW;
        return this;
    }

    /**
     * Set the rotation of this rigid transform to {@code r} and store the result in {@code dest}.
     * <p>
     * Valid input: {@code r} must have unit length.
     *
     * @param r the new rotation
     * @param dest the destination
     * @return dest
     */
    public DoubleRigid setRotation(DoubleQuatR r, @Mutated DoubleRigid dest) {
        double[] rData = ((DoubleQuatImpl) r).data;
        double rX = rData[0];
        double rY = rData[1];
        double rZ = rData[2];
        double rW = rData[3];
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = rX;
        dd[4] = rY;
        dd[5] = rZ;
        dd[6] = rW;
        return dest;
    }

    /**
     * Set the rotation of this rigid transform to ({@code rX}, {@code rY}, {@code rZ}, {@code rW})
     * and store the result in {@code dest}.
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
    public DoubleRigid setRotation(double rX, double rY, double rZ, double rW, @Mutated DoubleRigid dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = rX;
        dd[4] = rY;
        dd[5] = rZ;
        dd[6] = rW;
        return dest;
    }

    /**
     * Set the translation of this rigid transform to {@code t} and store the result in
     * {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param t the translation vector
     * @param dest the destination
     * @return dest
     */
    public DoubleRigid setTranslation(Double3R t, @Mutated DoubleRigid dest) {
        double[] tData = ((Double3Impl) t).data;
        if (COL_NARROW) return setTranslation_narrow(t, dest);
        double tY = tData[1];
        double tZ = tData[2];
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        dd[0] = tData[0];
        dd[1] = tY;
        dd[2] = tZ;
        DoubleVector.fromArray(COL_SPECIES, sd, 3).intoArray(dd, 3);
        return dest;
    }

    /**
     * Set the translation of this rigid transform to ({@code tX}, {@code tY}, {@code tZ}) and store
     * the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param tX the {@code x} component of the vector {@code (tX, tY, tZ)}
     * @param tY the {@code y} component of the vector {@code (tX, tY, tZ)}
     * @param tZ the {@code z} component of the vector {@code (tX, tY, tZ)}
     * @param dest the destination
     * @return dest
     */
    public DoubleRigid setTranslation(double tX, double tY, double tZ, @Mutated DoubleRigid dest) {
        if (COL_NARROW) return setTranslation_narrow(tX, tY, tZ, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        dd[0] = tX;
        dd[1] = tY;
        dd[2] = tZ;
        DoubleVector.fromArray(COL_SPECIES, sd, 3).intoArray(dd, 3);
        return dest;
    }

    /**
     * Set this rigid transform to the rigid motion of the unit dual quaternion {@code dq} (an exact
     * conversion - both represent rotation plus translation).
     * <p>
     * Valid input: {@code dq} must be a unit dual quaternion.
     *
     * @param dq the dual quaternion to convert
     * @return this
     */
    @Mutated public DoubleRigid makeFromDualQuat(DoubleDualQuatR dq) {
        double[] dqData = ((DoubleDualQuatImpl) dq).data;
        return makeFromDualQuat(dqData[0], dqData[1], dqData[2], dqData[3], dqData[4], dqData[5], dqData[6], dqData[7]);
    }

    /**
     * Set this rigid transform to the rigid motion of the unit dual quaternion ({@code dqRX},
     * {@code dqRY}, {@code dqRZ}, {@code dqRW}, {@code dqDX}, {@code dqDY}, {@code dqDZ},
     * {@code dqDW}) (an exact conversion - both represent rotation plus translation).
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
    @Mutated public DoubleRigid makeFromDualQuat(double dqRX, double dqRY, double dqRZ, double dqRW, double dqDX, double dqDY, double dqDZ, double dqDW) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double[] dd = this.data;
            dd[0] = 2.0 * (java.lang.Math.fma(dqRY, dqDZ, -(dqRZ * dqDY)) + java.lang.Math.fma(dqRW, dqDX, dqRX * -dqDW));
            dd[1] = 2.0 * (java.lang.Math.fma(dqRZ, dqDX, -(dqRX * dqDZ)) + java.lang.Math.fma(dqRW, dqDY, dqRY * -dqDW));
            dd[2] = 2.0 * (java.lang.Math.fma(dqRX, dqDY, -(dqRY * dqDX)) + java.lang.Math.fma(dqRW, dqDZ, dqRZ * -dqDW));
            dd[3] = dqRX;
            dd[4] = dqRY;
            dd[5] = dqRZ;
            dd[6] = dqRW;
            return this;
        } else {
            double[] dd = this.data;
            dd[0] = 2.0 * (dqRY * dqDZ - dqRZ * dqDY + (dqRW * dqDX - dqRX * dqDW));
            dd[1] = 2.0 * (dqRZ * dqDX - dqRX * dqDZ + (dqRW * dqDY - dqRY * dqDW));
            dd[2] = 2.0 * (dqRX * dqDY - dqRY * dqDX + (dqRW * dqDZ - dqRZ * dqDW));
            dd[3] = dqRX;
            dd[4] = dqRY;
            dd[5] = dqRZ;
            dd[6] = dqRW;
            return this;
        }
    }

    /**
     * Set this rigid transform to the rotation extracted from the given matrix, with zero
     * translation (scale is removed by normalizing the columns, but shear is not removed: a sheared
     * block yields a rotation quaternion that is not unit length; a mirroring block (negative
     * determinant) loses its mirror: the rotation is that of the block with its first column
     * negated).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param m the matrix to convert
     * @return this
     */
    @Mutated public DoubleRigid makeFromMatrix(Double3x3R m) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeFromMatrix_mulAdd(m);
        double[] dd = this.data;
        double[] mData = ((Double3x3Impl) m).data;
        double _ld0 = mData[4];
        double _ld1 = mData[8];
        double _ld2 = mData[5];
        double _ld3 = mData[3];
        double _ld4 = mData[6];
        double _ld5 = mData[7];
        double _ld6 = mData[2];
        double _ld7 = mData[0];
        double _ld8 = mData[1];
        double _ct0 = java.lang.Math.fma(_ld2, _ld2, java.lang.Math.fma(_ld3, _ld3, _ld0 * _ld0));
        if (!(_ct0 > 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_fma(m);
        double _ct1 = java.lang.Math.fma(_ld1, _ld1, java.lang.Math.fma(_ld4, _ld4, _ld5 * _ld5));
        if (!(_ct1 > 2.2250738585072014E-308 && _ct1 < Double.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_fma(m);
        double _ct2 = java.lang.Math.fma(_ld6, _ld6, java.lang.Math.fma(_ld7, _ld7, _ld8 * _ld8));
        if (!(_ct2 > 2.2250738585072014E-308 && _ct2 < Double.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_fma(m);
        dd[0] = 0.0;
        dd[1] = 0.0;
        dd[2] = 0.0;
        makeFromMatrix_s81574d1e_520_fma(dd, _ld0, _ld1, _ld2, _ld3, _ld4, _ld5, _ld6, _ld7, _ld8, _ct0, _ct1, _ct2);
        return this;
    }

    /** {@code makeFromMatrix} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid makeFromMatrix_mulAdd(Double3x3R m) {
        double[] dd = this.data;
        double[] mData = ((Double3x3Impl) m).data;
        double _ld0 = mData[4];
        double _ld1 = mData[8];
        double _ld2 = mData[5];
        double _ld3 = mData[3];
        double _ld4 = mData[6];
        double _ld5 = mData[7];
        double _ld6 = mData[2];
        double _ld7 = mData[0];
        double _ld8 = mData[1];
        double _ct0 = _ld2 * _ld2 + (_ld3 * _ld3 + _ld0 * _ld0);
        if (!(_ct0 > 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_mulAdd(m);
        double _ct1 = _ld1 * _ld1 + (_ld4 * _ld4 + _ld5 * _ld5);
        if (!(_ct1 > 2.2250738585072014E-308 && _ct1 < Double.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_mulAdd(m);
        double _ct2 = _ld6 * _ld6 + (_ld7 * _ld7 + _ld8 * _ld8);
        if (!(_ct2 > 2.2250738585072014E-308 && _ct2 < Double.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_mulAdd(m);
        dd[0] = 0.0;
        dd[1] = 0.0;
        dd[2] = 0.0;
        makeFromMatrix_s81574d1e_520_mulAdd(dd, _ld0, _ld1, _ld2, _ld3, _ld4, _ld5, _ld6, _ld7, _ld8, _ct0, _ct1, _ct2);
        return this;
    }

    /**
     * Part of {@code makeFromMatrix}, split to fit the inline budget. Shared by 3 identical private
     * paths of {@code makeFromMatrix}; reached only through it.
     */
    private void makeFromMatrix_s81574d1e_520_fma(double[] dd, double _ld0, double _ld1, double _ld2, double _ld3, double _ld4, double _ld5, double _ld6, double _ld7, double _ld8, double _ct0, double _ct1, double _ct2) {
        double _t15 = 1.0 / java.lang.Math.sqrt(_ct0);
        double _t16 = 1.0 / java.lang.Math.sqrt(_ct1);
        double _t17 = 1.0 / java.lang.Math.sqrt(_ct2);
        double _t18 = _ld8 * _t17;
        double _t19 = _ld1 * _t16;
        double _t20 = _ld5 * _t16;
        double _t21 = _ld6 * _t17;
        double _t23 = _ld2 * _t15;
        double _t24 = _ld0 * _t15;
        double _t26 = _ld7 * _t17;
        double _t43, _t44, _t45;
        if (java.lang.Math.fma(java.lang.Math.fma(-_t18, _t19, _t20 * _t21), _ld3 * _t15, java.lang.Math.fma(java.lang.Math.fma(_t18, _t23, -(_t24 * _t21)), _ld4 * _t16, java.lang.Math.fma(_t24, _t19, -(_t20 * _t23)) * _t26)) < 0.0) {
            _t43 = -_t26;
            _t44 = -_t18;
            _t45 = -_t21;
        } else {
            _t43 = _t26;
            _t44 = _t18;
            _t45 = _t21;
        }
        double _t46 = 1.0 + _t43;
        double _t58 = java.lang.Math.fma(_ld0, _t15, java.lang.Math.fma(_ld1, _t16, _t46));
        makeFromMatrix_s81574d1e_520_s5844c544_1_fma(dd, _ld0, _ld1, -_ld0, -_ld1, _t15, _t16, _t19, _t24, java.lang.Math.fma(_ld5, _t16, _t23), java.lang.Math.fma(_ld2, _t15, -_t20), _t43, _t46, 1.0 - _t43, java.lang.Math.fma(_ld3, _t15, _t44), java.lang.Math.fma(_ld4, _t16, _t45), java.lang.Math.fma(_ld4, _t16, -_t45), java.lang.Math.fma(-_ld3, _t15, _t44), _t58, 0.5 / java.lang.Math.sqrt(_t58));
    }

    /**
     * Part of {@code makeFromMatrix}, split to fit the inline budget. Shared by 3 identical private
     * paths of {@code makeFromMatrix}; reached only through it.
     */
    private void makeFromMatrix_s81574d1e_520_mulAdd(double[] dd, double _ld0, double _ld1, double _ld2, double _ld3, double _ld4, double _ld5, double _ld6, double _ld7, double _ld8, double _ct0, double _ct1, double _ct2) {
        double _t15 = 1.0 / java.lang.Math.sqrt(_ct0);
        double _t16 = 1.0 / java.lang.Math.sqrt(_ct1);
        double _t17 = 1.0 / java.lang.Math.sqrt(_ct2);
        double _t18 = _ld8 * _t17;
        double _t19 = _ld1 * _t16;
        double _t20 = _ld5 * _t16;
        double _t21 = _ld6 * _t17;
        double _t23 = _ld2 * _t15;
        double _t24 = _ld0 * _t15;
        double _t26 = _ld7 * _t17;
        double _t43, _t44, _t45;
        if ((_t20 * _t21 - _t18 * _t19) * (_ld3 * _t15) + ((_t18 * _t23 - _t24 * _t21) * (_ld4 * _t16) + (_t24 * _t19 - _t20 * _t23) * _t26) < 0.0) {
            _t43 = -_t26;
            _t44 = -_t18;
            _t45 = -_t21;
        } else {
            _t43 = _t26;
            _t44 = _t18;
            _t45 = _t21;
        }
        double _t46 = 1.0 + _t43;
        double _t58 = _ld0 * _t15 + (_ld1 * _t16 + _t46);
        makeFromMatrix_s81574d1e_520_s5844c544_1_mulAdd(dd, _ld0, _ld1, -_ld0, -_ld1, _t15, _t16, _t19, _t24, _ld5 * _t16 + _t23, _ld2 * _t15 - _t20, _t43, _t46, 1.0 - _t43, _ld3 * _t15 + _t44, _ld4 * _t16 + _t45, _ld4 * _t16 - _t45, _t44 - _ld3 * _t15, _t58, 0.5 / java.lang.Math.sqrt(_t58));
    }

    /**
     * Piece 2 of {@code makeFromMatrix_s81574d1e_520}, split to fit the inline budget. Shared by 3
     * identical private paths of {@code makeFromMatrix}; reached only through it.
     */
    private void makeFromMatrix_s81574d1e_520_s5844c544_1_fma(double[] dd, double _ld0, double _ld1, double _t0, double _t1, double _t15, double _t16, double _t19, double _t24, double _t27, double _t31, double _t43, double _t46, double _t47, double _t49, double _t50, double _t51, double _t52, double _t58, double _sp0) {
        double _t60 = java.lang.Math.fma(_ld0, _t15, java.lang.Math.fma(_t1, _t16, _t47));
        double _t61 = java.lang.Math.fma(_ld1, _t16, java.lang.Math.fma(_t0, _t15, _t47));
        double _t62 = java.lang.Math.fma(_t0, _t15, java.lang.Math.fma(_t1, _t16, _t46));
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t60);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t61);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t62);
        if (java.lang.Math.fma(_ld0, _t15, java.lang.Math.fma(_ld1, _t16, _t43)) > 0.0) {
            dd[3] = _sp0 * _t31;
            dd[4] = _sp0 * _t51;
            dd[5] = _sp0 * _t52;
            dd[6] = 0.5 * java.lang.Math.sqrt(_t58);
        } else {
            if (_t43 > Math.max(_t24, _t19)) {
                dd[3] = 0.5 * java.lang.Math.sqrt(_t62);
                dd[4] = _sp3 * _t49;
                dd[5] = _sp3 * _t50;
                dd[6] = _sp3 * _t31;
            } else {
                if (_t24 > _t19) {
                    dd[3] = _sp1 * _t49;
                    dd[4] = 0.5 * java.lang.Math.sqrt(_t60);
                    dd[5] = _sp1 * _t27;
                    dd[6] = _sp1 * _t51;
                } else {
                    dd[3] = _sp2 * _t50;
                    dd[4] = _sp2 * _t27;
                    dd[5] = 0.5 * java.lang.Math.sqrt(_t61);
                    dd[6] = _sp2 * _t52;
                }
            }
        }
    }

    /**
     * Piece 2 of {@code makeFromMatrix_s81574d1e_520}, split to fit the inline budget. Shared by 3
     * identical private paths of {@code makeFromMatrix}; reached only through it.
     */
    private void makeFromMatrix_s81574d1e_520_s5844c544_1_mulAdd(double[] dd, double _ld0, double _ld1, double _t0, double _t1, double _t15, double _t16, double _t19, double _t24, double _t27, double _t31, double _t43, double _t46, double _t47, double _t49, double _t50, double _t51, double _t52, double _t58, double _sp0) {
        double _t60 = _ld0 * _t15 + (_t1 * _t16 + _t47);
        double _t61 = _ld1 * _t16 + (_t0 * _t15 + _t47);
        double _t62 = _t0 * _t15 + (_t1 * _t16 + _t46);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t60);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t61);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t62);
        if (_ld0 * _t15 + (_ld1 * _t16 + _t43) > 0.0) {
            dd[3] = _sp0 * _t31;
            dd[4] = _sp0 * _t51;
            dd[5] = _sp0 * _t52;
            dd[6] = 0.5 * java.lang.Math.sqrt(_t58);
        } else {
            if (_t43 > Math.max(_t24, _t19)) {
                dd[3] = 0.5 * java.lang.Math.sqrt(_t62);
                dd[4] = _sp3 * _t49;
                dd[5] = _sp3 * _t50;
                dd[6] = _sp3 * _t31;
            } else {
                if (_t24 > _t19) {
                    dd[3] = _sp1 * _t49;
                    dd[4] = 0.5 * java.lang.Math.sqrt(_t60);
                    dd[5] = _sp1 * _t27;
                    dd[6] = _sp1 * _t51;
                } else {
                    dd[3] = _sp2 * _t50;
                    dd[4] = _sp2 * _t27;
                    dd[5] = 0.5 * java.lang.Math.sqrt(_t61);
                    dd[6] = _sp2 * _t52;
                }
            }
        }
    }

    /**
     * Degenerate-input path of {@code makeFromMatrix}: its methods leave here when a column of the
     * linear block is zero or its squared length leaves the normal floating-point range (or is
     * NaN); reached only through them.
     */
    @Mutated private DoubleRigid makeFromMatrix_degenerate_fma(Double3x3R m) {
        double[] dd = this.data;
        double[] mData = ((Double3x3Impl) m).data;
        double _t0 = unitScale(mData[3], mData[4], mData[5]);
        double _t1 = unitScale(mData[6], mData[7], mData[8]);
        double _t2 = unitScale(mData[0], mData[1], mData[2]);
        double _t12 = mData[5] * _t0;
        double _t13 = mData[3] * _t0;
        double _t14 = mData[4] * _t0;
        double _t15 = mData[8] * _t1;
        double _t16 = mData[6] * _t1;
        double _t17 = mData[7] * _t1;
        double _t18 = mData[2] * _t2;
        double _t19 = mData[0] * _t2;
        double _t20 = mData[1] * _t2;
        double _t27 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t13, _t13, _t14 * _t14));
        double _t28 = java.lang.Math.fma(_t15, _t15, java.lang.Math.fma(_t16, _t16, _t17 * _t17));
        double _t29 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        double _t30 = 1.0 / java.lang.Math.sqrt(_t29);
        double _t31 = 1.0 / java.lang.Math.sqrt(_t28);
        double _t32 = 1.0 / java.lang.Math.sqrt(_t27);
        double _t33 = _t30 * _t20;
        double _t34 = _t30 * _t18;
        double _t35 = _t30 * _t19;
        double _t36 = _t31 * _t17;
        double _t37 = _t31 * _t15;
        double _t38 = _t31 * _t16;
        double _t39 = _t32 * _t13;
        double _t40 = _t32 * _t14;
        double _t41 = _t32 * _t12;
        double _t42 = java.lang.Math.abs(_t34);
        double _t43 = java.lang.Math.abs(_t35);
        double _t44 = java.lang.Math.abs(_t37);
        double _t45 = java.lang.Math.abs(_t38);
        double _t46 = java.lang.Math.abs(_t41);
        double _t47 = java.lang.Math.abs(_t39);
        double _t81 = _t42 < _t43 ? -_t35 : _t34;
        double _t82 = _t44 < _t45 ? -_t38 : _t37;
        double _t83 = _t46 < _t47 ? -_t39 : _t41;
        double _t90 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t33, _t33, _t81 * _t81));
        double _t91 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t36, _t36, _t82 * _t82));
        double _t92 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t40, _t40, _t83 * _t83));
        double _t93 = _t90 * (_t42 < _t43 ? _t33 : 0.0);
        double _t94 = _t91 * (_t44 < _t45 ? _t36 : 0.0);
        double _t95 = _t92 * (_t46 < _t47 ? _t40 : 0.0);
        double _t96 = _t91 * (_t44 < _t45 ? 0.0 : -_t36);
        double _t97 = _t90 * (_t42 < _t43 ? 0.0 : -_t33);
        double _t98 = _t92 * (_t46 < _t47 ? 0.0 : -_t40);
        double _t105 = _t91 * _t82;
        double _t106 = _t92 * _t83;
        double _t107 = _t90 * _t81;
        double _t156, _t158, _t161, _t157, _t159, _t162, _t160, _t163, _t164;
        if (_t27 <= 0.0) {
            if (_t28 <= 0.0) {
                if (_t29 <= 0.0) {
                    _t156 = 0.0;
                    _t158 = 1.0;
                    _t161 = 0.0;
                    _t157 = 0.0;
                    _t159 = 0.0;
                    _t162 = 1.0;
                    _t160 = 0.0;
                    _t163 = 0.0;
                    _t164 = 1.0;
                } else {
                    _t156 = _t93;
                    _t158 = _t107;
                    _t161 = _t97;
                    _t157 = java.lang.Math.fma(_t34, _t93, -(_t35 * _t97));
                    _t159 = java.lang.Math.fma(_t33, _t97, -_t34 * _t107);
                    _t162 = java.lang.Math.fma(_t35, _t107, -(_t33 * _t93));
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            } else {
                if (_t29 <= 0.0) {
                    _t156 = java.lang.Math.fma(_t36, _t96, -_t37 * _t105);
                    _t158 = java.lang.Math.fma(_t37, _t94, -(_t38 * _t96));
                    _t161 = java.lang.Math.fma(_t38, _t105, -_t36 * _t94);
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = _t96;
                    _t163 = _t105;
                    _t164 = _t94;
                } else {
                    _t156 = java.lang.Math.fma(_t34, _t36, _t33 * -_t37);
                    _t158 = java.lang.Math.fma(_t35, _t37, -_t34 * _t38);
                    _t161 = java.lang.Math.fma(_t33, _t38, _t35 * -_t36);
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            }
        } else {
            if (_t28 <= 0.0) {
                if (_t29 <= 0.0) {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = _t106;
                    _t159 = _t95;
                    _t162 = _t98;
                    _t160 = java.lang.Math.fma(_t39, _t106, -(_t40 * _t95));
                    _t163 = java.lang.Math.fma(_t41, _t95, -(_t39 * _t98));
                    _t164 = java.lang.Math.fma(_t40, _t98, -_t41 * _t106);
                } else {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = java.lang.Math.fma(_t34, _t39, -(_t35 * _t41));
                    _t159 = java.lang.Math.fma(_t33, _t41, _t34 * -_t40);
                    _t162 = java.lang.Math.fma(_t35, _t40, -(_t33 * _t39));
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            } else {
                if (_t29 <= 0.0) {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = java.lang.Math.fma(_t39, _t36, -(_t40 * _t38));
                    _t163 = java.lang.Math.fma(_t41, _t38, -(_t39 * _t37));
                    _t164 = java.lang.Math.fma(_t40, _t37, -_t41 * _t36);
                } else {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            }
        }
        double _t170 = _t161 - _t157;
        double _t172 = _t161 + _t157;
        double _t182, _t183, _t184;
        if (java.lang.Math.fma(java.lang.Math.fma(_t156, _t157, -(_t158 * _t159)), _t160, java.lang.Math.fma(java.lang.Math.fma(_t161, _t159, -(_t156 * _t162)), _t163, java.lang.Math.fma(_t158, _t162, -(_t161 * _t157)) * _t164)) < 0.0) {
            _t182 = -_t164;
            _t183 = -_t163;
            _t184 = -_t160;
        } else {
            _t182 = _t164;
            _t183 = _t163;
            _t184 = _t160;
        }
        double _t187 = _t183 + _t156;
        double _t188 = _t184 + _t159;
        double _t189 = _t159 - _t184;
        double _t190 = _t183 - _t156;
        double _t194 = _t182 + _t158 + _t162;
        double _t195 = 1.0 + _t194;
        double _t196 = 1.0 + _t182 - _t158 - _t162;
        double _t197 = 1.0 + _t158 - _t182 - _t162;
        double _t198 = 1.0 + _t162 - _t182 - _t158;
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t195);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t197);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t198);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t196);
        dd[0] = 0.0;
        dd[1] = 0.0;
        dd[2] = 0.0;
        if (_t194 > 0.0) {
            dd[3] = _sp0 * _t170;
            dd[4] = _sp0 * _t189;
            dd[5] = _sp0 * _t190;
            dd[6] = 0.5 * java.lang.Math.sqrt(_t195);
        } else {
            if (_t182 > Math.max(_t158, _t162)) {
                dd[3] = 0.5 * java.lang.Math.sqrt(_t196);
                dd[4] = _sp3 * _t187;
                dd[5] = _sp3 * _t188;
                dd[6] = _sp3 * _t170;
            } else {
                if (_t158 > _t162) {
                    dd[3] = _sp1 * _t187;
                    dd[4] = 0.5 * java.lang.Math.sqrt(_t197);
                    dd[5] = _sp1 * _t172;
                    dd[6] = _sp1 * _t189;
                } else {
                    dd[3] = _sp2 * _t188;
                    dd[4] = _sp2 * _t172;
                    dd[5] = 0.5 * java.lang.Math.sqrt(_t198);
                    dd[6] = _sp2 * _t190;
                }
            }
        }
        return this;
    }

    /**
     * Degenerate-input path of {@code makeFromMatrix}: its methods leave here when a column of the
     * linear block is zero or its squared length leaves the normal floating-point range (or is
     * NaN); reached only through them.
     */
    @Mutated private DoubleRigid makeFromMatrix_degenerate_mulAdd(Double3x3R m) {
        double[] dd = this.data;
        double[] mData = ((Double3x3Impl) m).data;
        double _t0 = unitScale(mData[3], mData[4], mData[5]);
        double _t1 = unitScale(mData[6], mData[7], mData[8]);
        double _t2 = unitScale(mData[0], mData[1], mData[2]);
        double _t12 = mData[5] * _t0;
        double _t13 = mData[3] * _t0;
        double _t14 = mData[4] * _t0;
        double _t15 = mData[8] * _t1;
        double _t16 = mData[6] * _t1;
        double _t17 = mData[7] * _t1;
        double _t18 = mData[2] * _t2;
        double _t19 = mData[0] * _t2;
        double _t20 = mData[1] * _t2;
        double _t27 = _t12 * _t12 + (_t13 * _t13 + _t14 * _t14);
        double _t28 = _t15 * _t15 + (_t16 * _t16 + _t17 * _t17);
        double _t29 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        double _t30 = 1.0 / java.lang.Math.sqrt(_t29);
        double _t31 = 1.0 / java.lang.Math.sqrt(_t28);
        double _t32 = 1.0 / java.lang.Math.sqrt(_t27);
        double _t33 = _t30 * _t20;
        double _t34 = _t30 * _t18;
        double _t35 = _t30 * _t19;
        double _t36 = _t31 * _t17;
        double _t37 = _t31 * _t15;
        double _t38 = _t31 * _t16;
        double _t39 = _t32 * _t13;
        double _t40 = _t32 * _t14;
        double _t41 = _t32 * _t12;
        double _t42 = java.lang.Math.abs(_t34);
        double _t43 = java.lang.Math.abs(_t35);
        double _t44 = java.lang.Math.abs(_t37);
        double _t45 = java.lang.Math.abs(_t38);
        double _t46 = java.lang.Math.abs(_t41);
        double _t47 = java.lang.Math.abs(_t39);
        double _t81 = _t42 < _t43 ? -_t35 : _t34;
        double _t82 = _t44 < _t45 ? -_t38 : _t37;
        double _t83 = _t46 < _t47 ? -_t39 : _t41;
        double _t90 = 1.0 / java.lang.Math.sqrt(_t33 * _t33 + _t81 * _t81);
        double _t91 = 1.0 / java.lang.Math.sqrt(_t36 * _t36 + _t82 * _t82);
        double _t92 = 1.0 / java.lang.Math.sqrt(_t40 * _t40 + _t83 * _t83);
        double _t93 = _t90 * (_t42 < _t43 ? _t33 : 0.0);
        double _t94 = _t91 * (_t44 < _t45 ? _t36 : 0.0);
        double _t95 = _t92 * (_t46 < _t47 ? _t40 : 0.0);
        double _t96 = _t91 * (_t44 < _t45 ? 0.0 : -_t36);
        double _t97 = _t90 * (_t42 < _t43 ? 0.0 : -_t33);
        double _t98 = _t92 * (_t46 < _t47 ? 0.0 : -_t40);
        double _t105 = _t91 * _t82;
        double _t106 = _t92 * _t83;
        double _t107 = _t90 * _t81;
        double _t156, _t158, _t161, _t157, _t159, _t162, _t160, _t163, _t164;
        if (_t27 <= 0.0) {
            if (_t28 <= 0.0) {
                if (_t29 <= 0.0) {
                    _t156 = 0.0;
                    _t158 = 1.0;
                    _t161 = 0.0;
                    _t157 = 0.0;
                    _t159 = 0.0;
                    _t162 = 1.0;
                    _t160 = 0.0;
                    _t163 = 0.0;
                    _t164 = 1.0;
                } else {
                    _t156 = _t93;
                    _t158 = _t107;
                    _t161 = _t97;
                    _t157 = _t34 * _t93 - _t35 * _t97;
                    _t159 = _t33 * _t97 - _t34 * _t107;
                    _t162 = _t35 * _t107 - _t33 * _t93;
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            } else {
                if (_t29 <= 0.0) {
                    _t156 = _t36 * _t96 - _t37 * _t105;
                    _t158 = _t37 * _t94 - _t38 * _t96;
                    _t161 = _t38 * _t105 - _t36 * _t94;
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = _t96;
                    _t163 = _t105;
                    _t164 = _t94;
                } else {
                    _t156 = _t34 * _t36 - _t33 * _t37;
                    _t158 = _t35 * _t37 - _t34 * _t38;
                    _t161 = _t33 * _t38 - _t35 * _t36;
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            }
        } else {
            if (_t28 <= 0.0) {
                if (_t29 <= 0.0) {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = _t106;
                    _t159 = _t95;
                    _t162 = _t98;
                    _t160 = _t39 * _t106 - _t40 * _t95;
                    _t163 = _t41 * _t95 - _t39 * _t98;
                    _t164 = _t40 * _t98 - _t41 * _t106;
                } else {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = _t34 * _t39 - _t35 * _t41;
                    _t159 = _t33 * _t41 - _t34 * _t40;
                    _t162 = _t35 * _t40 - _t33 * _t39;
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            } else {
                if (_t29 <= 0.0) {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = _t39 * _t36 - _t40 * _t38;
                    _t163 = _t41 * _t38 - _t39 * _t37;
                    _t164 = _t40 * _t37 - _t41 * _t36;
                } else {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            }
        }
        double _t170 = _t161 - _t157;
        double _t172 = _t161 + _t157;
        double _t182, _t183, _t184;
        if ((_t156 * _t157 - _t158 * _t159) * _t160 + ((_t161 * _t159 - _t156 * _t162) * _t163 + (_t158 * _t162 - _t161 * _t157) * _t164) < 0.0) {
            _t182 = -_t164;
            _t183 = -_t163;
            _t184 = -_t160;
        } else {
            _t182 = _t164;
            _t183 = _t163;
            _t184 = _t160;
        }
        double _t187 = _t183 + _t156;
        double _t188 = _t184 + _t159;
        double _t189 = _t159 - _t184;
        double _t190 = _t183 - _t156;
        double _t194 = _t182 + _t158 + _t162;
        double _t195 = 1.0 + _t194;
        double _t196 = 1.0 + _t182 - _t158 - _t162;
        double _t197 = 1.0 + _t158 - _t182 - _t162;
        double _t198 = 1.0 + _t162 - _t182 - _t158;
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t195);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t197);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t198);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t196);
        dd[0] = 0.0;
        dd[1] = 0.0;
        dd[2] = 0.0;
        if (_t194 > 0.0) {
            dd[3] = _sp0 * _t170;
            dd[4] = _sp0 * _t189;
            dd[5] = _sp0 * _t190;
            dd[6] = 0.5 * java.lang.Math.sqrt(_t195);
        } else {
            if (_t182 > Math.max(_t158, _t162)) {
                dd[3] = 0.5 * java.lang.Math.sqrt(_t196);
                dd[4] = _sp3 * _t187;
                dd[5] = _sp3 * _t188;
                dd[6] = _sp3 * _t170;
            } else {
                if (_t158 > _t162) {
                    dd[3] = _sp1 * _t187;
                    dd[4] = 0.5 * java.lang.Math.sqrt(_t197);
                    dd[5] = _sp1 * _t172;
                    dd[6] = _sp1 * _t189;
                } else {
                    dd[3] = _sp2 * _t188;
                    dd[4] = _sp2 * _t172;
                    dd[5] = 0.5 * java.lang.Math.sqrt(_t198);
                    dd[6] = _sp2 * _t190;
                }
            }
        }
        return this;
    }

    /**
     * Set this rigid transform to the rigid decomposition of the given affine matrix: translation
     * from the last column, rotation from the column-normalized upper-left 3x3 block (scale is
     * removed by normalizing the columns, but shear is not removed: a sheared block yields a
     * rotation quaternion that is not unit length; a mirroring block (negative determinant) loses
     * its mirror: the rotation is that of the block with its first column negated).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param m the matrix to convert
     * @return this
     */
    @Mutated public DoubleRigid makeFromMatrix(Double3x4R m) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeFromMatrix_mulAdd(m);
        double[] dd = this.data;
        double[] mData = ((Double3x4Impl) m).data;
        double _ld0 = mData[5];
        double _ld1 = mData[10];
        double _ld2 = mData[9];
        double _ld3 = mData[1];
        double _ld4 = mData[2];
        double _ld5 = mData[6];
        double _ld6 = mData[8];
        double _ld7 = mData[0];
        double _ld8 = mData[4];
        double _ld10 = mData[7];
        double _ld11 = mData[11];
        double _ct0 = java.lang.Math.fma(_ld2, _ld2, java.lang.Math.fma(_ld3, _ld3, _ld0 * _ld0));
        if (!(_ct0 > 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_fma(m);
        double _ct1 = java.lang.Math.fma(_ld1, _ld1, java.lang.Math.fma(_ld4, _ld4, _ld5 * _ld5));
        if (!(_ct1 > 2.2250738585072014E-308 && _ct1 < Double.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_fma(m);
        double _ct2 = java.lang.Math.fma(_ld6, _ld6, java.lang.Math.fma(_ld7, _ld7, _ld8 * _ld8));
        if (!(_ct2 > 2.2250738585072014E-308 && _ct2 < Double.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_fma(m);
        dd[0] = mData[3];
        dd[1] = _ld10;
        dd[2] = _ld11;
        makeFromMatrix_s81574d1e_520_fma(dd, _ld0, _ld1, _ld2, _ld3, _ld4, _ld5, _ld6, _ld7, _ld8, _ct0, _ct1, _ct2);
        return this;
    }

    /** {@code makeFromMatrix} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid makeFromMatrix_mulAdd(Double3x4R m) {
        double[] dd = this.data;
        double[] mData = ((Double3x4Impl) m).data;
        double _ld0 = mData[5];
        double _ld1 = mData[10];
        double _ld2 = mData[9];
        double _ld3 = mData[1];
        double _ld4 = mData[2];
        double _ld5 = mData[6];
        double _ld6 = mData[8];
        double _ld7 = mData[0];
        double _ld8 = mData[4];
        double _ld10 = mData[7];
        double _ld11 = mData[11];
        double _ct0 = _ld2 * _ld2 + (_ld3 * _ld3 + _ld0 * _ld0);
        if (!(_ct0 > 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_mulAdd(m);
        double _ct1 = _ld1 * _ld1 + (_ld4 * _ld4 + _ld5 * _ld5);
        if (!(_ct1 > 2.2250738585072014E-308 && _ct1 < Double.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_mulAdd(m);
        double _ct2 = _ld6 * _ld6 + (_ld7 * _ld7 + _ld8 * _ld8);
        if (!(_ct2 > 2.2250738585072014E-308 && _ct2 < Double.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_mulAdd(m);
        dd[0] = mData[3];
        dd[1] = _ld10;
        dd[2] = _ld11;
        makeFromMatrix_s81574d1e_520_mulAdd(dd, _ld0, _ld1, _ld2, _ld3, _ld4, _ld5, _ld6, _ld7, _ld8, _ct0, _ct1, _ct2);
        return this;
    }

    /**
     * Degenerate-input path of {@code makeFromMatrix}: its methods leave here when a column of the
     * linear block is zero or its squared length leaves the normal floating-point range (or is
     * NaN); reached only through them.
     */
    @Mutated private DoubleRigid makeFromMatrix_degenerate_fma(Double3x4R m) {
        double[] dd = this.data;
        double[] mData = ((Double3x4Impl) m).data;
        double _t0 = unitScale(mData[1], mData[5], mData[9]);
        double _t1 = unitScale(mData[2], mData[6], mData[10]);
        double _t2 = unitScale(mData[0], mData[4], mData[8]);
        double _t12 = mData[9] * _t0;
        double _t13 = mData[1] * _t0;
        double _t14 = mData[5] * _t0;
        double _t15 = mData[10] * _t1;
        double _t16 = mData[2] * _t1;
        double _t17 = mData[6] * _t1;
        double _t18 = mData[8] * _t2;
        double _t19 = mData[0] * _t2;
        double _t20 = mData[4] * _t2;
        double _t27 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t13, _t13, _t14 * _t14));
        double _t28 = java.lang.Math.fma(_t15, _t15, java.lang.Math.fma(_t16, _t16, _t17 * _t17));
        double _t29 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        double _t30 = 1.0 / java.lang.Math.sqrt(_t29);
        double _t31 = 1.0 / java.lang.Math.sqrt(_t28);
        double _t32 = 1.0 / java.lang.Math.sqrt(_t27);
        double _t33 = _t30 * _t20;
        double _t34 = _t30 * _t18;
        double _t35 = _t30 * _t19;
        double _t36 = _t31 * _t17;
        double _t37 = _t31 * _t15;
        double _t38 = _t31 * _t16;
        double _t39 = _t32 * _t13;
        double _t40 = _t32 * _t14;
        double _t41 = _t32 * _t12;
        double _t42 = java.lang.Math.abs(_t34);
        double _t43 = java.lang.Math.abs(_t35);
        double _t44 = java.lang.Math.abs(_t37);
        double _t45 = java.lang.Math.abs(_t38);
        double _t46 = java.lang.Math.abs(_t41);
        double _t47 = java.lang.Math.abs(_t39);
        double _t81 = _t42 < _t43 ? -_t35 : _t34;
        double _t82 = _t44 < _t45 ? -_t38 : _t37;
        double _t83 = _t46 < _t47 ? -_t39 : _t41;
        double _t90 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t33, _t33, _t81 * _t81));
        double _t91 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t36, _t36, _t82 * _t82));
        double _t92 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t40, _t40, _t83 * _t83));
        double _t93 = _t90 * (_t42 < _t43 ? _t33 : 0.0);
        double _t94 = _t91 * (_t44 < _t45 ? _t36 : 0.0);
        double _t95 = _t92 * (_t46 < _t47 ? _t40 : 0.0);
        double _t96 = _t91 * (_t44 < _t45 ? 0.0 : -_t36);
        double _t97 = _t90 * (_t42 < _t43 ? 0.0 : -_t33);
        double _t98 = _t92 * (_t46 < _t47 ? 0.0 : -_t40);
        double _t105 = _t91 * _t82;
        double _t106 = _t92 * _t83;
        double _t107 = _t90 * _t81;
        double _t156, _t158, _t161, _t157, _t159, _t162, _t160, _t163, _t164;
        if (_t27 <= 0.0) {
            if (_t28 <= 0.0) {
                if (_t29 <= 0.0) {
                    _t156 = 0.0;
                    _t158 = 1.0;
                    _t161 = 0.0;
                    _t157 = 0.0;
                    _t159 = 0.0;
                    _t162 = 1.0;
                    _t160 = 0.0;
                    _t163 = 0.0;
                    _t164 = 1.0;
                } else {
                    _t156 = _t93;
                    _t158 = _t107;
                    _t161 = _t97;
                    _t157 = java.lang.Math.fma(_t34, _t93, -(_t35 * _t97));
                    _t159 = java.lang.Math.fma(_t33, _t97, -_t34 * _t107);
                    _t162 = java.lang.Math.fma(_t35, _t107, -(_t33 * _t93));
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            } else {
                if (_t29 <= 0.0) {
                    _t156 = java.lang.Math.fma(_t36, _t96, -_t37 * _t105);
                    _t158 = java.lang.Math.fma(_t37, _t94, -(_t38 * _t96));
                    _t161 = java.lang.Math.fma(_t38, _t105, -_t36 * _t94);
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = _t96;
                    _t163 = _t105;
                    _t164 = _t94;
                } else {
                    _t156 = java.lang.Math.fma(_t34, _t36, _t33 * -_t37);
                    _t158 = java.lang.Math.fma(_t35, _t37, -_t34 * _t38);
                    _t161 = java.lang.Math.fma(_t33, _t38, _t35 * -_t36);
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            }
        } else {
            if (_t28 <= 0.0) {
                if (_t29 <= 0.0) {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = _t106;
                    _t159 = _t95;
                    _t162 = _t98;
                    _t160 = java.lang.Math.fma(_t39, _t106, -(_t40 * _t95));
                    _t163 = java.lang.Math.fma(_t41, _t95, -(_t39 * _t98));
                    _t164 = java.lang.Math.fma(_t40, _t98, -_t41 * _t106);
                } else {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = java.lang.Math.fma(_t34, _t39, -(_t35 * _t41));
                    _t159 = java.lang.Math.fma(_t33, _t41, _t34 * -_t40);
                    _t162 = java.lang.Math.fma(_t35, _t40, -(_t33 * _t39));
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            } else {
                if (_t29 <= 0.0) {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = java.lang.Math.fma(_t39, _t36, -(_t40 * _t38));
                    _t163 = java.lang.Math.fma(_t41, _t38, -(_t39 * _t37));
                    _t164 = java.lang.Math.fma(_t40, _t37, -_t41 * _t36);
                } else {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            }
        }
        double _t170 = _t161 - _t157;
        double _t172 = _t161 + _t157;
        double _t182, _t183, _t184;
        if (java.lang.Math.fma(java.lang.Math.fma(_t156, _t157, -(_t158 * _t159)), _t160, java.lang.Math.fma(java.lang.Math.fma(_t161, _t159, -(_t156 * _t162)), _t163, java.lang.Math.fma(_t158, _t162, -(_t161 * _t157)) * _t164)) < 0.0) {
            _t182 = -_t164;
            _t183 = -_t163;
            _t184 = -_t160;
        } else {
            _t182 = _t164;
            _t183 = _t163;
            _t184 = _t160;
        }
        double _t187 = _t183 + _t156;
        double _t188 = _t184 + _t159;
        double _t189 = _t159 - _t184;
        double _t190 = _t183 - _t156;
        double _t194 = _t182 + _t158 + _t162;
        double _t195 = 1.0 + _t194;
        double _t196 = 1.0 + _t182 - _t158 - _t162;
        double _t197 = 1.0 + _t158 - _t182 - _t162;
        double _t198 = 1.0 + _t162 - _t182 - _t158;
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t195);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t197);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t198);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t196);
        dd[0] = mData[3];
        dd[1] = mData[7];
        dd[2] = mData[11];
        if (_t194 > 0.0) {
            dd[3] = _sp0 * _t170;
            dd[4] = _sp0 * _t189;
            dd[5] = _sp0 * _t190;
            dd[6] = 0.5 * java.lang.Math.sqrt(_t195);
        } else {
            if (_t182 > Math.max(_t158, _t162)) {
                dd[3] = 0.5 * java.lang.Math.sqrt(_t196);
                dd[4] = _sp3 * _t187;
                dd[5] = _sp3 * _t188;
                dd[6] = _sp3 * _t170;
            } else {
                if (_t158 > _t162) {
                    dd[3] = _sp1 * _t187;
                    dd[4] = 0.5 * java.lang.Math.sqrt(_t197);
                    dd[5] = _sp1 * _t172;
                    dd[6] = _sp1 * _t189;
                } else {
                    dd[3] = _sp2 * _t188;
                    dd[4] = _sp2 * _t172;
                    dd[5] = 0.5 * java.lang.Math.sqrt(_t198);
                    dd[6] = _sp2 * _t190;
                }
            }
        }
        return this;
    }

    /**
     * Degenerate-input path of {@code makeFromMatrix}: its methods leave here when a column of the
     * linear block is zero or its squared length leaves the normal floating-point range (or is
     * NaN); reached only through them.
     */
    @Mutated private DoubleRigid makeFromMatrix_degenerate_mulAdd(Double3x4R m) {
        double[] dd = this.data;
        double[] mData = ((Double3x4Impl) m).data;
        double _t0 = unitScale(mData[1], mData[5], mData[9]);
        double _t1 = unitScale(mData[2], mData[6], mData[10]);
        double _t2 = unitScale(mData[0], mData[4], mData[8]);
        double _t12 = mData[9] * _t0;
        double _t13 = mData[1] * _t0;
        double _t14 = mData[5] * _t0;
        double _t15 = mData[10] * _t1;
        double _t16 = mData[2] * _t1;
        double _t17 = mData[6] * _t1;
        double _t18 = mData[8] * _t2;
        double _t19 = mData[0] * _t2;
        double _t20 = mData[4] * _t2;
        double _t27 = _t12 * _t12 + (_t13 * _t13 + _t14 * _t14);
        double _t28 = _t15 * _t15 + (_t16 * _t16 + _t17 * _t17);
        double _t29 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        double _t30 = 1.0 / java.lang.Math.sqrt(_t29);
        double _t31 = 1.0 / java.lang.Math.sqrt(_t28);
        double _t32 = 1.0 / java.lang.Math.sqrt(_t27);
        double _t33 = _t30 * _t20;
        double _t34 = _t30 * _t18;
        double _t35 = _t30 * _t19;
        double _t36 = _t31 * _t17;
        double _t37 = _t31 * _t15;
        double _t38 = _t31 * _t16;
        double _t39 = _t32 * _t13;
        double _t40 = _t32 * _t14;
        double _t41 = _t32 * _t12;
        double _t42 = java.lang.Math.abs(_t34);
        double _t43 = java.lang.Math.abs(_t35);
        double _t44 = java.lang.Math.abs(_t37);
        double _t45 = java.lang.Math.abs(_t38);
        double _t46 = java.lang.Math.abs(_t41);
        double _t47 = java.lang.Math.abs(_t39);
        double _t81 = _t42 < _t43 ? -_t35 : _t34;
        double _t82 = _t44 < _t45 ? -_t38 : _t37;
        double _t83 = _t46 < _t47 ? -_t39 : _t41;
        double _t90 = 1.0 / java.lang.Math.sqrt(_t33 * _t33 + _t81 * _t81);
        double _t91 = 1.0 / java.lang.Math.sqrt(_t36 * _t36 + _t82 * _t82);
        double _t92 = 1.0 / java.lang.Math.sqrt(_t40 * _t40 + _t83 * _t83);
        double _t93 = _t90 * (_t42 < _t43 ? _t33 : 0.0);
        double _t94 = _t91 * (_t44 < _t45 ? _t36 : 0.0);
        double _t95 = _t92 * (_t46 < _t47 ? _t40 : 0.0);
        double _t96 = _t91 * (_t44 < _t45 ? 0.0 : -_t36);
        double _t97 = _t90 * (_t42 < _t43 ? 0.0 : -_t33);
        double _t98 = _t92 * (_t46 < _t47 ? 0.0 : -_t40);
        double _t105 = _t91 * _t82;
        double _t106 = _t92 * _t83;
        double _t107 = _t90 * _t81;
        double _t156, _t158, _t161, _t157, _t159, _t162, _t160, _t163, _t164;
        if (_t27 <= 0.0) {
            if (_t28 <= 0.0) {
                if (_t29 <= 0.0) {
                    _t156 = 0.0;
                    _t158 = 1.0;
                    _t161 = 0.0;
                    _t157 = 0.0;
                    _t159 = 0.0;
                    _t162 = 1.0;
                    _t160 = 0.0;
                    _t163 = 0.0;
                    _t164 = 1.0;
                } else {
                    _t156 = _t93;
                    _t158 = _t107;
                    _t161 = _t97;
                    _t157 = _t34 * _t93 - _t35 * _t97;
                    _t159 = _t33 * _t97 - _t34 * _t107;
                    _t162 = _t35 * _t107 - _t33 * _t93;
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            } else {
                if (_t29 <= 0.0) {
                    _t156 = _t36 * _t96 - _t37 * _t105;
                    _t158 = _t37 * _t94 - _t38 * _t96;
                    _t161 = _t38 * _t105 - _t36 * _t94;
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = _t96;
                    _t163 = _t105;
                    _t164 = _t94;
                } else {
                    _t156 = _t34 * _t36 - _t33 * _t37;
                    _t158 = _t35 * _t37 - _t34 * _t38;
                    _t161 = _t33 * _t38 - _t35 * _t36;
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            }
        } else {
            if (_t28 <= 0.0) {
                if (_t29 <= 0.0) {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = _t106;
                    _t159 = _t95;
                    _t162 = _t98;
                    _t160 = _t39 * _t106 - _t40 * _t95;
                    _t163 = _t41 * _t95 - _t39 * _t98;
                    _t164 = _t40 * _t98 - _t41 * _t106;
                } else {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = _t34 * _t39 - _t35 * _t41;
                    _t159 = _t33 * _t41 - _t34 * _t40;
                    _t162 = _t35 * _t40 - _t33 * _t39;
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            } else {
                if (_t29 <= 0.0) {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = _t39 * _t36 - _t40 * _t38;
                    _t163 = _t41 * _t38 - _t39 * _t37;
                    _t164 = _t40 * _t37 - _t41 * _t36;
                } else {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            }
        }
        double _t170 = _t161 - _t157;
        double _t172 = _t161 + _t157;
        double _t182, _t183, _t184;
        if ((_t156 * _t157 - _t158 * _t159) * _t160 + ((_t161 * _t159 - _t156 * _t162) * _t163 + (_t158 * _t162 - _t161 * _t157) * _t164) < 0.0) {
            _t182 = -_t164;
            _t183 = -_t163;
            _t184 = -_t160;
        } else {
            _t182 = _t164;
            _t183 = _t163;
            _t184 = _t160;
        }
        double _t187 = _t183 + _t156;
        double _t188 = _t184 + _t159;
        double _t189 = _t159 - _t184;
        double _t190 = _t183 - _t156;
        double _t194 = _t182 + _t158 + _t162;
        double _t195 = 1.0 + _t194;
        double _t196 = 1.0 + _t182 - _t158 - _t162;
        double _t197 = 1.0 + _t158 - _t182 - _t162;
        double _t198 = 1.0 + _t162 - _t182 - _t158;
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t195);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t197);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t198);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t196);
        dd[0] = mData[3];
        dd[1] = mData[7];
        dd[2] = mData[11];
        if (_t194 > 0.0) {
            dd[3] = _sp0 * _t170;
            dd[4] = _sp0 * _t189;
            dd[5] = _sp0 * _t190;
            dd[6] = 0.5 * java.lang.Math.sqrt(_t195);
        } else {
            if (_t182 > Math.max(_t158, _t162)) {
                dd[3] = 0.5 * java.lang.Math.sqrt(_t196);
                dd[4] = _sp3 * _t187;
                dd[5] = _sp3 * _t188;
                dd[6] = _sp3 * _t170;
            } else {
                if (_t158 > _t162) {
                    dd[3] = _sp1 * _t187;
                    dd[4] = 0.5 * java.lang.Math.sqrt(_t197);
                    dd[5] = _sp1 * _t172;
                    dd[6] = _sp1 * _t189;
                } else {
                    dd[3] = _sp2 * _t188;
                    dd[4] = _sp2 * _t172;
                    dd[5] = 0.5 * java.lang.Math.sqrt(_t198);
                    dd[6] = _sp2 * _t190;
                }
            }
        }
        return this;
    }

    /**
     * Set this rigid transform to the rigid decomposition of the given affine matrix: translation
     * from the last column, rotation from the column-normalized upper-left 3x3 block (scale is
     * removed by normalizing the columns, but shear is not removed: a sheared block yields a
     * rotation quaternion that is not unit length; a mirroring block (negative determinant) loses
     * its mirror: the rotation is that of the block with its first column negated).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param m the matrix to convert
     * @return this
     */
    @Mutated public DoubleRigid makeFromMatrix(Double4x4R m) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeFromMatrix_mulAdd(m);
        double[] dd = this.data;
        double[] mData = ((Double4x4Impl) m).data;
        double _ld0 = mData[5];
        double _ld1 = mData[10];
        double _ld2 = mData[6];
        double _ld3 = mData[4];
        double _ld4 = mData[8];
        double _ld5 = mData[9];
        double _ld6 = mData[2];
        double _ld7 = mData[0];
        double _ld8 = mData[1];
        double _ld10 = mData[13];
        double _ld11 = mData[14];
        double _ct0 = java.lang.Math.fma(_ld2, _ld2, java.lang.Math.fma(_ld3, _ld3, _ld0 * _ld0));
        if (!(_ct0 > 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_fma(m);
        double _ct1 = java.lang.Math.fma(_ld1, _ld1, java.lang.Math.fma(_ld4, _ld4, _ld5 * _ld5));
        if (!(_ct1 > 2.2250738585072014E-308 && _ct1 < Double.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_fma(m);
        double _ct2 = java.lang.Math.fma(_ld6, _ld6, java.lang.Math.fma(_ld7, _ld7, _ld8 * _ld8));
        if (!(_ct2 > 2.2250738585072014E-308 && _ct2 < Double.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_fma(m);
        dd[0] = mData[12];
        dd[1] = _ld10;
        dd[2] = _ld11;
        makeFromMatrix_s81574d1e_520_fma(dd, _ld0, _ld1, _ld2, _ld3, _ld4, _ld5, _ld6, _ld7, _ld8, _ct0, _ct1, _ct2);
        return this;
    }

    /** {@code makeFromMatrix} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid makeFromMatrix_mulAdd(Double4x4R m) {
        double[] dd = this.data;
        double[] mData = ((Double4x4Impl) m).data;
        double _ld0 = mData[5];
        double _ld1 = mData[10];
        double _ld2 = mData[6];
        double _ld3 = mData[4];
        double _ld4 = mData[8];
        double _ld5 = mData[9];
        double _ld6 = mData[2];
        double _ld7 = mData[0];
        double _ld8 = mData[1];
        double _ld10 = mData[13];
        double _ld11 = mData[14];
        double _ct0 = _ld2 * _ld2 + (_ld3 * _ld3 + _ld0 * _ld0);
        if (!(_ct0 > 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_mulAdd(m);
        double _ct1 = _ld1 * _ld1 + (_ld4 * _ld4 + _ld5 * _ld5);
        if (!(_ct1 > 2.2250738585072014E-308 && _ct1 < Double.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_mulAdd(m);
        double _ct2 = _ld6 * _ld6 + (_ld7 * _ld7 + _ld8 * _ld8);
        if (!(_ct2 > 2.2250738585072014E-308 && _ct2 < Double.POSITIVE_INFINITY)) return makeFromMatrix_degenerate_mulAdd(m);
        dd[0] = mData[12];
        dd[1] = _ld10;
        dd[2] = _ld11;
        makeFromMatrix_s81574d1e_520_mulAdd(dd, _ld0, _ld1, _ld2, _ld3, _ld4, _ld5, _ld6, _ld7, _ld8, _ct0, _ct1, _ct2);
        return this;
    }

    /**
     * Degenerate-input path of {@code makeFromMatrix}: its methods leave here when a column of the
     * linear block is zero or its squared length leaves the normal floating-point range (or is
     * NaN); reached only through them.
     */
    @Mutated private DoubleRigid makeFromMatrix_degenerate_fma(Double4x4R m) {
        double[] dd = this.data;
        double[] mData = ((Double4x4Impl) m).data;
        double _t0 = unitScale(mData[4], mData[5], mData[6]);
        double _t1 = unitScale(mData[8], mData[9], mData[10]);
        double _t2 = unitScale(mData[0], mData[1], mData[2]);
        double _t12 = mData[6] * _t0;
        double _t13 = mData[4] * _t0;
        double _t14 = mData[5] * _t0;
        double _t15 = mData[10] * _t1;
        double _t16 = mData[8] * _t1;
        double _t17 = mData[9] * _t1;
        double _t18 = mData[2] * _t2;
        double _t19 = mData[0] * _t2;
        double _t20 = mData[1] * _t2;
        double _t27 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t13, _t13, _t14 * _t14));
        double _t28 = java.lang.Math.fma(_t15, _t15, java.lang.Math.fma(_t16, _t16, _t17 * _t17));
        double _t29 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20));
        double _t30 = 1.0 / java.lang.Math.sqrt(_t29);
        double _t31 = 1.0 / java.lang.Math.sqrt(_t28);
        double _t32 = 1.0 / java.lang.Math.sqrt(_t27);
        double _t33 = _t30 * _t20;
        double _t34 = _t30 * _t18;
        double _t35 = _t30 * _t19;
        double _t36 = _t31 * _t17;
        double _t37 = _t31 * _t15;
        double _t38 = _t31 * _t16;
        double _t39 = _t32 * _t13;
        double _t40 = _t32 * _t14;
        double _t41 = _t32 * _t12;
        double _t42 = java.lang.Math.abs(_t34);
        double _t43 = java.lang.Math.abs(_t35);
        double _t44 = java.lang.Math.abs(_t37);
        double _t45 = java.lang.Math.abs(_t38);
        double _t46 = java.lang.Math.abs(_t41);
        double _t47 = java.lang.Math.abs(_t39);
        double _t81 = _t42 < _t43 ? -_t35 : _t34;
        double _t82 = _t44 < _t45 ? -_t38 : _t37;
        double _t83 = _t46 < _t47 ? -_t39 : _t41;
        double _t90 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t33, _t33, _t81 * _t81));
        double _t91 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t36, _t36, _t82 * _t82));
        double _t92 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t40, _t40, _t83 * _t83));
        double _t93 = _t90 * (_t42 < _t43 ? _t33 : 0.0);
        double _t94 = _t91 * (_t44 < _t45 ? _t36 : 0.0);
        double _t95 = _t92 * (_t46 < _t47 ? _t40 : 0.0);
        double _t96 = _t91 * (_t44 < _t45 ? 0.0 : -_t36);
        double _t97 = _t90 * (_t42 < _t43 ? 0.0 : -_t33);
        double _t98 = _t92 * (_t46 < _t47 ? 0.0 : -_t40);
        double _t105 = _t91 * _t82;
        double _t106 = _t92 * _t83;
        double _t107 = _t90 * _t81;
        double _t156, _t158, _t161, _t157, _t159, _t162, _t160, _t163, _t164;
        if (_t27 <= 0.0) {
            if (_t28 <= 0.0) {
                if (_t29 <= 0.0) {
                    _t156 = 0.0;
                    _t158 = 1.0;
                    _t161 = 0.0;
                    _t157 = 0.0;
                    _t159 = 0.0;
                    _t162 = 1.0;
                    _t160 = 0.0;
                    _t163 = 0.0;
                    _t164 = 1.0;
                } else {
                    _t156 = _t93;
                    _t158 = _t107;
                    _t161 = _t97;
                    _t157 = java.lang.Math.fma(_t34, _t93, -(_t35 * _t97));
                    _t159 = java.lang.Math.fma(_t33, _t97, -_t34 * _t107);
                    _t162 = java.lang.Math.fma(_t35, _t107, -(_t33 * _t93));
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            } else {
                if (_t29 <= 0.0) {
                    _t156 = java.lang.Math.fma(_t36, _t96, -_t37 * _t105);
                    _t158 = java.lang.Math.fma(_t37, _t94, -(_t38 * _t96));
                    _t161 = java.lang.Math.fma(_t38, _t105, -_t36 * _t94);
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = _t96;
                    _t163 = _t105;
                    _t164 = _t94;
                } else {
                    _t156 = java.lang.Math.fma(_t34, _t36, _t33 * -_t37);
                    _t158 = java.lang.Math.fma(_t35, _t37, -_t34 * _t38);
                    _t161 = java.lang.Math.fma(_t33, _t38, _t35 * -_t36);
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            }
        } else {
            if (_t28 <= 0.0) {
                if (_t29 <= 0.0) {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = _t106;
                    _t159 = _t95;
                    _t162 = _t98;
                    _t160 = java.lang.Math.fma(_t39, _t106, -(_t40 * _t95));
                    _t163 = java.lang.Math.fma(_t41, _t95, -(_t39 * _t98));
                    _t164 = java.lang.Math.fma(_t40, _t98, -_t41 * _t106);
                } else {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = java.lang.Math.fma(_t34, _t39, -(_t35 * _t41));
                    _t159 = java.lang.Math.fma(_t33, _t41, _t34 * -_t40);
                    _t162 = java.lang.Math.fma(_t35, _t40, -(_t33 * _t39));
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            } else {
                if (_t29 <= 0.0) {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = java.lang.Math.fma(_t39, _t36, -(_t40 * _t38));
                    _t163 = java.lang.Math.fma(_t41, _t38, -(_t39 * _t37));
                    _t164 = java.lang.Math.fma(_t40, _t37, -_t41 * _t36);
                } else {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            }
        }
        double _t170 = _t161 - _t157;
        double _t172 = _t161 + _t157;
        double _t182, _t183, _t184;
        if (java.lang.Math.fma(java.lang.Math.fma(_t156, _t157, -(_t158 * _t159)), _t160, java.lang.Math.fma(java.lang.Math.fma(_t161, _t159, -(_t156 * _t162)), _t163, java.lang.Math.fma(_t158, _t162, -(_t161 * _t157)) * _t164)) < 0.0) {
            _t182 = -_t164;
            _t183 = -_t163;
            _t184 = -_t160;
        } else {
            _t182 = _t164;
            _t183 = _t163;
            _t184 = _t160;
        }
        double _t187 = _t183 + _t156;
        double _t188 = _t184 + _t159;
        double _t189 = _t159 - _t184;
        double _t190 = _t183 - _t156;
        double _t194 = _t182 + _t158 + _t162;
        double _t195 = 1.0 + _t194;
        double _t196 = 1.0 + _t182 - _t158 - _t162;
        double _t197 = 1.0 + _t158 - _t182 - _t162;
        double _t198 = 1.0 + _t162 - _t182 - _t158;
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t195);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t197);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t198);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t196);
        dd[0] = mData[12];
        dd[1] = mData[13];
        dd[2] = mData[14];
        if (_t194 > 0.0) {
            dd[3] = _sp0 * _t170;
            dd[4] = _sp0 * _t189;
            dd[5] = _sp0 * _t190;
            dd[6] = 0.5 * java.lang.Math.sqrt(_t195);
        } else {
            if (_t182 > Math.max(_t158, _t162)) {
                dd[3] = 0.5 * java.lang.Math.sqrt(_t196);
                dd[4] = _sp3 * _t187;
                dd[5] = _sp3 * _t188;
                dd[6] = _sp3 * _t170;
            } else {
                if (_t158 > _t162) {
                    dd[3] = _sp1 * _t187;
                    dd[4] = 0.5 * java.lang.Math.sqrt(_t197);
                    dd[5] = _sp1 * _t172;
                    dd[6] = _sp1 * _t189;
                } else {
                    dd[3] = _sp2 * _t188;
                    dd[4] = _sp2 * _t172;
                    dd[5] = 0.5 * java.lang.Math.sqrt(_t198);
                    dd[6] = _sp2 * _t190;
                }
            }
        }
        return this;
    }

    /**
     * Degenerate-input path of {@code makeFromMatrix}: its methods leave here when a column of the
     * linear block is zero or its squared length leaves the normal floating-point range (or is
     * NaN); reached only through them.
     */
    @Mutated private DoubleRigid makeFromMatrix_degenerate_mulAdd(Double4x4R m) {
        double[] dd = this.data;
        double[] mData = ((Double4x4Impl) m).data;
        double _t0 = unitScale(mData[4], mData[5], mData[6]);
        double _t1 = unitScale(mData[8], mData[9], mData[10]);
        double _t2 = unitScale(mData[0], mData[1], mData[2]);
        double _t12 = mData[6] * _t0;
        double _t13 = mData[4] * _t0;
        double _t14 = mData[5] * _t0;
        double _t15 = mData[10] * _t1;
        double _t16 = mData[8] * _t1;
        double _t17 = mData[9] * _t1;
        double _t18 = mData[2] * _t2;
        double _t19 = mData[0] * _t2;
        double _t20 = mData[1] * _t2;
        double _t27 = _t12 * _t12 + (_t13 * _t13 + _t14 * _t14);
        double _t28 = _t15 * _t15 + (_t16 * _t16 + _t17 * _t17);
        double _t29 = _t18 * _t18 + (_t19 * _t19 + _t20 * _t20);
        double _t30 = 1.0 / java.lang.Math.sqrt(_t29);
        double _t31 = 1.0 / java.lang.Math.sqrt(_t28);
        double _t32 = 1.0 / java.lang.Math.sqrt(_t27);
        double _t33 = _t30 * _t20;
        double _t34 = _t30 * _t18;
        double _t35 = _t30 * _t19;
        double _t36 = _t31 * _t17;
        double _t37 = _t31 * _t15;
        double _t38 = _t31 * _t16;
        double _t39 = _t32 * _t13;
        double _t40 = _t32 * _t14;
        double _t41 = _t32 * _t12;
        double _t42 = java.lang.Math.abs(_t34);
        double _t43 = java.lang.Math.abs(_t35);
        double _t44 = java.lang.Math.abs(_t37);
        double _t45 = java.lang.Math.abs(_t38);
        double _t46 = java.lang.Math.abs(_t41);
        double _t47 = java.lang.Math.abs(_t39);
        double _t81 = _t42 < _t43 ? -_t35 : _t34;
        double _t82 = _t44 < _t45 ? -_t38 : _t37;
        double _t83 = _t46 < _t47 ? -_t39 : _t41;
        double _t90 = 1.0 / java.lang.Math.sqrt(_t33 * _t33 + _t81 * _t81);
        double _t91 = 1.0 / java.lang.Math.sqrt(_t36 * _t36 + _t82 * _t82);
        double _t92 = 1.0 / java.lang.Math.sqrt(_t40 * _t40 + _t83 * _t83);
        double _t93 = _t90 * (_t42 < _t43 ? _t33 : 0.0);
        double _t94 = _t91 * (_t44 < _t45 ? _t36 : 0.0);
        double _t95 = _t92 * (_t46 < _t47 ? _t40 : 0.0);
        double _t96 = _t91 * (_t44 < _t45 ? 0.0 : -_t36);
        double _t97 = _t90 * (_t42 < _t43 ? 0.0 : -_t33);
        double _t98 = _t92 * (_t46 < _t47 ? 0.0 : -_t40);
        double _t105 = _t91 * _t82;
        double _t106 = _t92 * _t83;
        double _t107 = _t90 * _t81;
        double _t156, _t158, _t161, _t157, _t159, _t162, _t160, _t163, _t164;
        if (_t27 <= 0.0) {
            if (_t28 <= 0.0) {
                if (_t29 <= 0.0) {
                    _t156 = 0.0;
                    _t158 = 1.0;
                    _t161 = 0.0;
                    _t157 = 0.0;
                    _t159 = 0.0;
                    _t162 = 1.0;
                    _t160 = 0.0;
                    _t163 = 0.0;
                    _t164 = 1.0;
                } else {
                    _t156 = _t93;
                    _t158 = _t107;
                    _t161 = _t97;
                    _t157 = _t34 * _t93 - _t35 * _t97;
                    _t159 = _t33 * _t97 - _t34 * _t107;
                    _t162 = _t35 * _t107 - _t33 * _t93;
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            } else {
                if (_t29 <= 0.0) {
                    _t156 = _t36 * _t96 - _t37 * _t105;
                    _t158 = _t37 * _t94 - _t38 * _t96;
                    _t161 = _t38 * _t105 - _t36 * _t94;
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = _t96;
                    _t163 = _t105;
                    _t164 = _t94;
                } else {
                    _t156 = _t34 * _t36 - _t33 * _t37;
                    _t158 = _t35 * _t37 - _t34 * _t38;
                    _t161 = _t33 * _t38 - _t35 * _t36;
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            }
        } else {
            if (_t28 <= 0.0) {
                if (_t29 <= 0.0) {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = _t106;
                    _t159 = _t95;
                    _t162 = _t98;
                    _t160 = _t39 * _t106 - _t40 * _t95;
                    _t163 = _t41 * _t95 - _t39 * _t98;
                    _t164 = _t40 * _t98 - _t41 * _t106;
                } else {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = _t34 * _t39 - _t35 * _t41;
                    _t159 = _t33 * _t41 - _t34 * _t40;
                    _t162 = _t35 * _t40 - _t33 * _t39;
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            } else {
                if (_t29 <= 0.0) {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = _t39 * _t36 - _t40 * _t38;
                    _t163 = _t41 * _t38 - _t39 * _t37;
                    _t164 = _t40 * _t37 - _t41 * _t36;
                } else {
                    _t156 = _t39;
                    _t158 = _t40;
                    _t161 = _t41;
                    _t157 = _t36;
                    _t159 = _t38;
                    _t162 = _t37;
                    _t160 = _t34;
                    _t163 = _t33;
                    _t164 = _t35;
                }
            }
        }
        double _t170 = _t161 - _t157;
        double _t172 = _t161 + _t157;
        double _t182, _t183, _t184;
        if ((_t156 * _t157 - _t158 * _t159) * _t160 + ((_t161 * _t159 - _t156 * _t162) * _t163 + (_t158 * _t162 - _t161 * _t157) * _t164) < 0.0) {
            _t182 = -_t164;
            _t183 = -_t163;
            _t184 = -_t160;
        } else {
            _t182 = _t164;
            _t183 = _t163;
            _t184 = _t160;
        }
        double _t187 = _t183 + _t156;
        double _t188 = _t184 + _t159;
        double _t189 = _t159 - _t184;
        double _t190 = _t183 - _t156;
        double _t194 = _t182 + _t158 + _t162;
        double _t195 = 1.0 + _t194;
        double _t196 = 1.0 + _t182 - _t158 - _t162;
        double _t197 = 1.0 + _t158 - _t182 - _t162;
        double _t198 = 1.0 + _t162 - _t182 - _t158;
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t195);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t197);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t198);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t196);
        dd[0] = mData[12];
        dd[1] = mData[13];
        dd[2] = mData[14];
        if (_t194 > 0.0) {
            dd[3] = _sp0 * _t170;
            dd[4] = _sp0 * _t189;
            dd[5] = _sp0 * _t190;
            dd[6] = 0.5 * java.lang.Math.sqrt(_t195);
        } else {
            if (_t182 > Math.max(_t158, _t162)) {
                dd[3] = 0.5 * java.lang.Math.sqrt(_t196);
                dd[4] = _sp3 * _t187;
                dd[5] = _sp3 * _t188;
                dd[6] = _sp3 * _t170;
            } else {
                if (_t158 > _t162) {
                    dd[3] = _sp1 * _t187;
                    dd[4] = 0.5 * java.lang.Math.sqrt(_t197);
                    dd[5] = _sp1 * _t172;
                    dd[6] = _sp1 * _t189;
                } else {
                    dd[3] = _sp2 * _t188;
                    dd[4] = _sp2 * _t172;
                    dd[5] = 0.5 * java.lang.Math.sqrt(_t198);
                    dd[6] = _sp2 * _t190;
                }
            }
        }
        return this;
    }

    /**
     * Set this rigid transform to the rigid motion (rotation and translation) of the given
     * transform; the scale is dropped (a rigid transform cannot represent it).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param t the transform to convert
     * @return this
     */
    @Mutated public DoubleRigid makeFromTransform(DoubleTransformR t) {
        double[] tData = ((DoubleTransformImpl) t).data;
        double tTY = tData[1];
        double tTZ = tData[2];
        double tRX = tData[3];
        double tRY = tData[4];
        double tRZ = tData[5];
        double tRW = tData[6];
        double[] dd = this.data;
        dd[0] = tData[0];
        dd[1] = tTY;
        dd[2] = tTZ;
        dd[3] = tRX;
        dd[4] = tRY;
        dd[5] = tRZ;
        dd[6] = tRW;
        return this;
    }

    /**
     * Set this rigid transform to the rigid motion (rotation and translation) of the given
     * transform; the scale is dropped (a rigid transform cannot represent it).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param tTX the {@code tX} component of the transform
     *        {@code (tTX, tTY, tTZ, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ)}
     * @param tTY the {@code tY} component of the transform
     *        {@code (tTX, tTY, tTZ, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ)}
     * @param tTZ the {@code tZ} component of the transform
     *        {@code (tTX, tTY, tTZ, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ)}
     * @param tRX the {@code rX} component of the transform
     *        {@code (tTX, tTY, tTZ, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ)}
     * @param tRY the {@code rY} component of the transform
     *        {@code (tTX, tTY, tTZ, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ)}
     * @param tRZ the {@code rZ} component of the transform
     *        {@code (tTX, tTY, tTZ, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ)}
     * @param tRW the {@code rW} component of the transform
     *        {@code (tTX, tTY, tTZ, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ)}
     * @param tSX the {@code sX} component of the transform
     *        {@code (tTX, tTY, tTZ, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ)}
     * @param tSY the {@code sY} component of the transform
     *        {@code (tTX, tTY, tTZ, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ)}
     * @param tSZ the {@code sZ} component of the transform
     *        {@code (tTX, tTY, tTZ, tRX, tRY, tRZ, tRW, tSX, tSY, tSZ)}
     * @return this
     */
    @Mutated public DoubleRigid makeFromTransform(double tTX, double tTY, double tTZ, double tRX, double tRY, double tRZ, double tRW, double tSX, double tSY, double tSZ) {
        double[] dd = this.data;
        dd[0] = tTX;
        dd[1] = tTY;
        dd[2] = tTZ;
        dd[3] = tRX;
        dd[4] = tRY;
        dd[5] = tRZ;
        dd[6] = tRW;
        return this;
    }

    /**
     * Convert this rigid transform to {@code float} precision and store the result in {@code dest}.
     * <p>
     * The conversion may lose precision or range.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public FloatRigid toFloat(@Mutated FloatRigid dest) {
        double[] sd = this.data;
        float[] dd = ((FloatRigidImpl) dest).data;
        dd[0] = (float) sd[0];
        dd[1] = (float) sd[1];
        dd[2] = (float) sd[2];
        dd[3] = (float) sd[3];
        dd[4] = (float) sd[4];
        dd[5] = (float) sd[5];
        dd[6] = (float) sd[6];
        return dest;
    }

    /**
     * Convert this rigid transform to a unit dual quaternion encoding the same rigid motion (an
     * exact conversion) and store the result in {@code dest}.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat toDualQuat(@Mutated DoubleDualQuat dest) {
        if (COL_NARROW) return toDualQuat_narrow(dest);
        if (!org.joml2.internal.FmaSwitch.ON) return toDualQuat_mulAdd(dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * sd[2];
        double _t1 = 0.5 * sd[1];
        double _t2 = 0.5 * sd[0];
        DoubleVector.fromArray(COL_SPECIES, sd, 3).intoArray(dd, 0);
        dd[4] = java.lang.Math.fma(-sd[4], _t0, java.lang.Math.fma(sd[5], _t1, sd[6] * _t2));
        dd[5] = java.lang.Math.fma(sd[3], _t0, java.lang.Math.fma(sd[6], _t1, -(sd[5] * _t2)));
        dd[6] = java.lang.Math.fma(sd[6], _t0, java.lang.Math.fma(sd[4], _t2, -(sd[3] * _t1)));
        dd[7] = -java.lang.Math.fma(sd[5], _t0, java.lang.Math.fma(sd[3], _t2, sd[4] * _t1));
        return dest;
    }

    /** {@code toDualQuat} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat toDualQuat_mulAdd(@Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * sd[2];
        double _t1 = 0.5 * sd[1];
        double _t2 = 0.5 * sd[0];
        DoubleVector.fromArray(COL_SPECIES, sd, 3).intoArray(dd, 0);
        dd[4] = sd[5] * _t1 + sd[6] * _t2 - sd[4] * _t0;
        dd[5] = sd[3] * _t0 + (sd[6] * _t1 - sd[5] * _t2);
        dd[6] = sd[6] * _t0 + (sd[4] * _t2 - sd[3] * _t1);
        dd[7] = -(sd[5] * _t0 + (sd[3] * _t2 + sd[4] * _t1));
        return dest;
    }

    /**
     * Compute the matrix representation of this rigid transform and store the result in
     * {@code dest}.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double4x4 toMatrix(@Mutated Double4x4 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return toMatrix_mulAdd(dest);
        double[] sd = this.data;
        double[] dd = ((Double4x4Impl) dest).data;
        double _t0 = -sd[4];
        double _t2 = -sd[3];
        double _t3 = sd[4] + sd[4];
        double _t4 = sd[5] + sd[5];
        double _t5 = sd[3] + sd[3];
        double _t6 = sd[6] * _t4;
        double _t7 = sd[6] * _t3;
        double _t8 = sd[6] * _t5;
        double _t9 = java.lang.Math.fma(-sd[5], _t4, 1.0);
        double _rd0 = sd[4];
        double _rd1 = sd[5];
        dd[0] = java.lang.Math.fma(_t0, _t3, _t9);
        dd[1] = java.lang.Math.fma(_rd0, _t5, _t6);
        dd[2] = java.lang.Math.fma(_rd1, _t5, -_t7);
        dd[3] = 0.0;
        dd[4] = java.lang.Math.fma(_rd0, _t5, -_t6);
        dd[5] = java.lang.Math.fma(_t2, _t5, _t9);
        dd[6] = java.lang.Math.fma(_rd1, _t3, _t8);
        dd[7] = 0.0;
        dd[8] = java.lang.Math.fma(_rd1, _t5, _t7);
        dd[9] = java.lang.Math.fma(_rd1, _t3, -_t8);
        dd[10] = java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0));
        dd[11] = 0.0;
        dd[12] = sd[0];
        dd[13] = sd[1];
        dd[14] = sd[2];
        dd[15] = 1.0;
        ((Double4x4Impl) dest).properties = Joml.BIT_RIGID;
        return dest;
    }

    /** {@code toMatrix} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double4x4 toMatrix_mulAdd(@Mutated Double4x4 dest) {
        double[] sd = this.data;
        double[] dd = ((Double4x4Impl) dest).data;
        double _t0 = -sd[4];
        double _t2 = -sd[3];
        double _t3 = sd[4] + sd[4];
        double _t4 = sd[5] + sd[5];
        double _t5 = sd[3] + sd[3];
        double _t6 = sd[6] * _t4;
        double _t7 = sd[6] * _t3;
        double _t8 = sd[6] * _t5;
        double _t9 = 1.0 - sd[5] * _t4;
        double _rd0 = sd[4];
        double _rd1 = sd[5];
        dd[0] = _t0 * _t3 + _t9;
        dd[1] = _rd0 * _t5 + _t6;
        dd[2] = _rd1 * _t5 - _t7;
        dd[3] = 0.0;
        dd[4] = _rd0 * _t5 - _t6;
        dd[5] = _t2 * _t5 + _t9;
        dd[6] = _rd1 * _t3 + _t8;
        dd[7] = 0.0;
        dd[8] = _rd1 * _t5 + _t7;
        dd[9] = _rd1 * _t3 - _t8;
        dd[10] = _t2 * _t5 + (_t0 * _t3 + 1.0);
        dd[11] = 0.0;
        dd[12] = sd[0];
        dd[13] = sd[1];
        dd[14] = sd[2];
        dd[15] = 1.0;
        ((Double4x4Impl) dest).properties = Joml.BIT_RIGID;
        return dest;
    }

    /**
     * Compute the 3x3 matrix representation of the rotation of this rigid transform (the
     * translation is dropped) and store the result in {@code dest}.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3x3 toMatrix3x3(@Mutated Double3x3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return toMatrix3x3_mulAdd(dest);
        double[] sd = this.data;
        double[] dd = ((Double3x3Impl) dest).data;
        double _t0 = -sd[4];
        double _t2 = -sd[3];
        double _t3 = sd[4] + sd[4];
        double _t4 = sd[5] + sd[5];
        double _t5 = sd[3] + sd[3];
        double _t6 = sd[6] * _t4;
        double _t7 = sd[6] * _t3;
        double _t8 = sd[6] * _t5;
        double _t9 = java.lang.Math.fma(-sd[5], _t4, 1.0);
        double _rd0 = sd[4];
        double _rd1 = sd[5];
        dd[0] = java.lang.Math.fma(_t0, _t3, _t9);
        dd[1] = java.lang.Math.fma(_rd0, _t5, _t6);
        dd[2] = java.lang.Math.fma(_rd1, _t5, -_t7);
        dd[3] = java.lang.Math.fma(_rd0, _t5, -_t6);
        dd[4] = java.lang.Math.fma(_t2, _t5, _t9);
        dd[5] = java.lang.Math.fma(_rd1, _t3, _t8);
        dd[6] = java.lang.Math.fma(_rd1, _t5, _t7);
        dd[7] = java.lang.Math.fma(_rd1, _t3, -_t8);
        dd[8] = java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0));
        ((Double3x3Impl) dest).properties = 0;
        return dest;
    }

    /** {@code toMatrix3x3} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3x3 toMatrix3x3_mulAdd(@Mutated Double3x3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3x3Impl) dest).data;
        double _t0 = -sd[4];
        double _t2 = -sd[3];
        double _t3 = sd[4] + sd[4];
        double _t4 = sd[5] + sd[5];
        double _t5 = sd[3] + sd[3];
        double _t6 = sd[6] * _t4;
        double _t7 = sd[6] * _t3;
        double _t8 = sd[6] * _t5;
        double _t9 = 1.0 - sd[5] * _t4;
        double _rd0 = sd[4];
        double _rd1 = sd[5];
        dd[0] = _t0 * _t3 + _t9;
        dd[1] = _rd0 * _t5 + _t6;
        dd[2] = _rd1 * _t5 - _t7;
        dd[3] = _rd0 * _t5 - _t6;
        dd[4] = _t2 * _t5 + _t9;
        dd[5] = _rd1 * _t3 + _t8;
        dd[6] = _rd1 * _t5 + _t7;
        dd[7] = _rd1 * _t3 - _t8;
        dd[8] = _t2 * _t5 + (_t0 * _t3 + 1.0);
        ((Double3x3Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Compute the 3x4 matrix representation of this rigid transform (the omitted last row is
     * implicitly {@code 0, 0, 0, 1}) and store the result in {@code dest}.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3x4 toMatrix3x4(@Mutated Double3x4 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return toMatrix3x4_mulAdd(dest);
        double[] sd = this.data;
        double[] dd = ((Double3x4Impl) dest).data;
        double _t0 = -sd[4];
        double _t2 = -sd[3];
        double _t3 = sd[4] + sd[4];
        double _t4 = sd[5] + sd[5];
        double _t5 = sd[3] + sd[3];
        double _t6 = sd[6] * _t4;
        double _t7 = sd[6] * _t3;
        double _t8 = sd[6] * _t5;
        double _t9 = java.lang.Math.fma(-sd[5], _t4, 1.0);
        double _rd0 = sd[4];
        double _rd1 = sd[5];
        dd[0] = java.lang.Math.fma(_t0, _t3, _t9);
        dd[1] = java.lang.Math.fma(_rd0, _t5, -_t6);
        dd[2] = java.lang.Math.fma(_rd1, _t5, _t7);
        dd[3] = sd[0];
        dd[4] = java.lang.Math.fma(_rd0, _t5, _t6);
        dd[5] = java.lang.Math.fma(_t2, _t5, _t9);
        dd[6] = java.lang.Math.fma(_rd1, _t3, -_t8);
        dd[7] = sd[1];
        dd[8] = java.lang.Math.fma(_rd1, _t5, -_t7);
        dd[9] = java.lang.Math.fma(_rd1, _t3, _t8);
        dd[10] = java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0));
        dd[11] = sd[2];
        ((Double3x4Impl) dest).properties = Joml.BIT_RIGID;
        return dest;
    }

    /** {@code toMatrix3x4} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3x4 toMatrix3x4_mulAdd(@Mutated Double3x4 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3x4Impl) dest).data;
        double _t0 = -sd[4];
        double _t2 = -sd[3];
        double _t3 = sd[4] + sd[4];
        double _t4 = sd[5] + sd[5];
        double _t5 = sd[3] + sd[3];
        double _t6 = sd[6] * _t4;
        double _t7 = sd[6] * _t3;
        double _t8 = sd[6] * _t5;
        double _t9 = 1.0 - sd[5] * _t4;
        double _rd0 = sd[4];
        double _rd1 = sd[5];
        dd[0] = _t0 * _t3 + _t9;
        dd[1] = _rd0 * _t5 - _t6;
        dd[2] = _rd1 * _t5 + _t7;
        dd[3] = sd[0];
        dd[4] = _rd0 * _t5 + _t6;
        dd[5] = _t2 * _t5 + _t9;
        dd[6] = _rd1 * _t3 - _t8;
        dd[7] = sd[1];
        dd[8] = _rd1 * _t5 - _t7;
        dd[9] = _rd1 * _t3 + _t8;
        dd[10] = _t2 * _t5 + (_t0 * _t3 + 1.0);
        dd[11] = sd[2];
        ((Double3x4Impl) dest).properties = Joml.BIT_RIGID;
        return dest;
    }

    /**
     * Widen this rigid transform to a TRS transform (same translation and rotation, scale = 1) and
     * store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform toTransform(@Mutated DoubleTransform dest) {
        if (COL_NARROW) return toTransform_narrow(dest);
        double[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        DoubleVector.fromArray(COL_SPECIES, sd, 0).intoArray(dd, 0);
        dd[4] = sd[4];
        dd[5] = sd[5];
        dd[6] = sd[6];
        dd[7] = 1.0;
        dd[8] = 1.0;
        dd[9] = 1.0;
        return dest;
    }

    /**
     * Set this rigid transform to the identity.
     * <p>
     * Valid input: no input required.
     *
     * @return this
     */
    @Mutated public DoubleRigid makeIdentity() {
        double[] dd = this.data;
        System.arraycopy(DATA_0, 0, dd, 0, 7);
        return this;
    }

    /**
     * Set this rigid transform to a pure rotation by {@code rotation} (zero translation).
     * <p>
     * Valid input: {@code rotation} must have unit length.
     *
     * @param rotation the rotation
     * @return this
     */
    @Mutated public DoubleRigid set(DoubleQuatR rotation) {
        double[] rotationData = ((DoubleQuatImpl) rotation).data;
        double rotationX = rotationData[0];
        double rotationY = rotationData[1];
        double rotationZ = rotationData[2];
        double rotationW = rotationData[3];
        double[] dd = this.data;
        dd[0] = 0.0;
        dd[1] = 0.0;
        dd[2] = 0.0;
        dd[3] = rotationX;
        dd[4] = rotationY;
        dd[5] = rotationZ;
        dd[6] = rotationW;
        return this;
    }

    /**
     * Set this rigid transform to a pure rotation by ({@code rotationX}, {@code rotationY},
     * {@code rotationZ}, {@code rotationW}) (zero translation).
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
    @Mutated public DoubleRigid set(double rotationX, double rotationY, double rotationZ, double rotationW) {
        double[] dd = this.data;
        dd[0] = 0.0;
        dd[1] = 0.0;
        dd[2] = 0.0;
        dd[3] = rotationX;
        dd[4] = rotationY;
        dd[5] = rotationZ;
        dd[6] = rotationW;
        return this;
    }

    /**
     * Set this rigid transform to a pure translation by {@code translation} (identity rotation).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param translation the translation
     * @return this
     */
    @Mutated public DoubleRigid set(Double3R translation) {
        double[] translationData = ((Double3Impl) translation).data;
        if (COL_NARROW) return set_narrow(translation);
        double translationY = translationData[1];
        double translationZ = translationData[2];
        double[] dd = this.data;
        dd[0] = translationData[0];
        dd[1] = translationY;
        dd[2] = translationZ;
        VEC_1.intoArray(dd, 3);
        return this;
    }

    /**
     * Set this rigid transform to a pure translation by ({@code translationX},
     * {@code translationY}, {@code translationZ}) (identity rotation).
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
    @Mutated public DoubleRigid set(double translationX, double translationY, double translationZ) {
        if (COL_NARROW) return set_narrow(translationX, translationY, translationZ);
        double[] dd = this.data;
        dd[0] = translationX;
        dd[1] = translationY;
        dd[2] = translationZ;
        VEC_1.intoArray(dd, 3);
        return this;
    }

    /**
     * Interpolate between this rigid transform and {@code other} using the interpolation factor
     * {@code t}, interpolating the translation linearly and the rotation via shortest-arc slerp,
     * and store the result in {@code dest}.
     * <p>
     * The interpolation starts at this rigid transform (interpolation factor {@code 0}) and ends at
     * {@code other} (interpolation factor {@code 1}). Each linearly interpolated component is
     * {@code this + (other - this) * t}, as in JOML and glMatrix: monotone in {@code t} and exact
     * at {@code 0}, but at {@code 1} exact only up to the rounding of {@code other - this}, which
     * shows when this component is much larger in magnitude than the other one (1e17 towards 1 ends
     * at 0).
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length; the rotation of
     * {@code other} must have unit length; {@code t} must lie in {@code [0, 1]}.
     *
     * @param other the rigid transform to interpolate towards
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @param dest the destination
     * @return dest
     */
    public DoubleRigid lerp(DoubleRigidR other, double t, @Mutated DoubleRigid dest) {
        double[] otherData = ((DoubleRigidImpl) other).data;
        double otherTX = otherData[0];
        double otherTY = otherData[1];
        double otherTZ = otherData[2];
        double otherRX = otherData[3];
        double otherRY = otherData[4];
        double otherRZ = otherData[5];
        double otherRW = otherData[6];
        if (!org.joml2.internal.FmaSwitch.ON) return lerp_mulAdd(otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, t, dest);
        double[] sd = this.data;
        double _t0 = 1.0 - t;
        double _t4 = java.lang.Math.fma(otherRW, sd[6], java.lang.Math.fma(otherRZ, sd[5], java.lang.Math.fma(otherRX, sd[3], otherRY * sd[4])));
        double _t6 = Math.min(1.0, java.lang.Math.abs(_t4));
        double _t7 = Math.acos(_t6);
        double _t12, _t13;
        if (_t6 < 1.0) {
            _t12 = Math.sin(t * _t7);
            _t13 = Math.sin(_t0 * _t7);
        } else {
            _t12 = t;
            _t13 = _t0;
        }
        double _t18 = _t4 < 0.0 ? -_t12 : _t12;
        return lerp_s649c5e17_1_fma(otherTX, otherTY, otherTZ, t, dest, sd, ((DoubleRigidImpl) dest).data, java.lang.Math.fma(otherRX, _t18, sd[3] * _t13), java.lang.Math.fma(otherRW, _t18, sd[6] * _t13), java.lang.Math.fma(otherRZ, _t18, sd[5] * _t13), java.lang.Math.fma(otherRY, _t18, sd[4] * _t13));
    }

    /**
     * Interpolate between this rigid transform and ({@code otherTX}, {@code otherTY},
     * {@code otherTZ}, {@code otherRX}, {@code otherRY}, {@code otherRZ}, {@code otherRW}) using
     * the interpolation factor {@code t}, interpolating the translation linearly and the rotation
     * via shortest-arc slerp, and store the result in {@code dest}.
     * <p>
     * The interpolation starts at this rigid transform (interpolation factor {@code 0}) and ends at
     * ({@code otherTX}, {@code otherTY}, {@code otherTZ}, {@code otherRX}, {@code otherRY},
     * {@code otherRZ}, {@code otherRW}) (interpolation factor {@code 1}). Each linearly
     * interpolated component is {@code this + (other - this) * t}, as in JOML and glMatrix:
     * monotone in {@code t} and exact at {@code 0}, but at {@code 1} exact only up to the rounding
     * of {@code other - this}, which shows when this component is much larger in magnitude than the
     * other one (1e17 towards 1 ends at 0).
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length;
     * {@code (otherRX, otherRY, otherRZ, otherRW)} must have unit length; {@code t} must lie in
     * {@code [0, 1]}.
     *
     * @param otherTX the {@code tX} component of the rigid transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW)}
     * @param otherTY the {@code tY} component of the rigid transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW)}
     * @param otherTZ the {@code tZ} component of the rigid transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW)}
     * @param otherRX the {@code rX} component of the rigid transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW)}
     * @param otherRY the {@code rY} component of the rigid transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW)}
     * @param otherRZ the {@code rZ} component of the rigid transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW)}
     * @param otherRW the {@code rW} component of the rigid transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW)}
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @param dest the destination
     * @return dest
     */
    public DoubleRigid lerp(double otherTX, double otherTY, double otherTZ, double otherRX, double otherRY, double otherRZ, double otherRW, double t, @Mutated DoubleRigid dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return lerp_mulAdd(otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, t, dest);
        double[] sd = this.data;
        double _t0 = 1.0 - t;
        double _t4 = java.lang.Math.fma(otherRW, sd[6], java.lang.Math.fma(otherRZ, sd[5], java.lang.Math.fma(otherRX, sd[3], otherRY * sd[4])));
        double _t6 = Math.min(1.0, java.lang.Math.abs(_t4));
        double _t7 = Math.acos(_t6);
        double _t12, _t13;
        if (_t6 < 1.0) {
            _t12 = Math.sin(t * _t7);
            _t13 = Math.sin(_t0 * _t7);
        } else {
            _t12 = t;
            _t13 = _t0;
        }
        double _t18 = _t4 < 0.0 ? -_t12 : _t12;
        return lerp_s649c5e17_1_fma(otherTX, otherTY, otherTZ, t, dest, sd, ((DoubleRigidImpl) dest).data, java.lang.Math.fma(otherRX, _t18, sd[3] * _t13), java.lang.Math.fma(otherRW, _t18, sd[6] * _t13), java.lang.Math.fma(otherRZ, _t18, sd[5] * _t13), java.lang.Math.fma(otherRY, _t18, sd[4] * _t13));
    }

    /** {@code lerp} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid lerp_mulAdd(double otherTX, double otherTY, double otherTZ, double otherRX, double otherRY, double otherRZ, double otherRW, double t, @Mutated DoubleRigid dest) {
        double[] sd = this.data;
        double _t0 = 1.0 - t;
        double _t4 = otherRW * sd[6] + (otherRZ * sd[5] + (otherRX * sd[3] + otherRY * sd[4]));
        double _t6 = Math.min(1.0, java.lang.Math.abs(_t4));
        double _t7 = Math.acos(_t6);
        double _t12, _t13;
        if (_t6 < 1.0) {
            _t12 = Math.sin(t * _t7);
            _t13 = Math.sin(_t0 * _t7);
        } else {
            _t12 = t;
            _t13 = _t0;
        }
        double _t18 = _t4 < 0.0 ? -_t12 : _t12;
        return lerp_s649c5e17_1_mulAdd(otherTX, otherTY, otherTZ, t, dest, sd, ((DoubleRigidImpl) dest).data, otherRX * _t18 + sd[3] * _t13, otherRW * _t18 + sd[6] * _t13, otherRZ * _t18 + sd[5] * _t13, otherRY * _t18 + sd[4] * _t13);
    }

    /** Piece 2 of {@code lerp}, split to fit the inline budget; reached only through it. */
    private DoubleRigid lerp_s649c5e17_1_fma(double otherTX, double otherTY, double otherTZ, double t, DoubleRigid dest, double[] sd, double[] dd, double _t19, double _t20, double _t21, double _t22) {
        double _t27 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t20, _t20, java.lang.Math.fma(_t21, _t21, java.lang.Math.fma(_t19, _t19, _t22 * _t22))));
        dd[0] = java.lang.Math.fma(t, otherTX - sd[0], sd[0]);
        dd[1] = java.lang.Math.fma(t, otherTY - sd[1], sd[1]);
        dd[2] = java.lang.Math.fma(t, otherTZ - sd[2], sd[2]);
        dd[3] = _t19 * _t27;
        dd[4] = _t22 * _t27;
        dd[5] = _t21 * _t27;
        dd[6] = _t20 * _t27;
        return dest;
    }

    /** Piece 2 of {@code lerp}, split to fit the inline budget; reached only through it. */
    private DoubleRigid lerp_s649c5e17_1_mulAdd(double otherTX, double otherTY, double otherTZ, double t, DoubleRigid dest, double[] sd, double[] dd, double _t19, double _t20, double _t21, double _t22) {
        double _t27 = 1.0 / java.lang.Math.sqrt(_t20 * _t20 + (_t21 * _t21 + (_t19 * _t19 + _t22 * _t22)));
        dd[0] = t * (otherTX - sd[0]) + sd[0];
        dd[1] = t * (otherTY - sd[1]) + sd[1];
        dd[2] = t * (otherTZ - sd[2]) + sd[2];
        dd[3] = _t19 * _t27;
        dd[4] = _t22 * _t27;
        dd[5] = _t21 * _t27;
        dd[6] = _t20 * _t27;
        return dest;
    }

    /**
     * Multiply this rigid transform by {@code other} and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this rigid transform and {@code R} is the
     * other operand. In {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length; the rotation of
     * {@code other} must have unit length.
     *
     * @param other the right operand
     * @param dest the destination
     * @return dest
     */
    public DoubleRigid mul(DoubleRigidR other, @Mutated DoubleRigid dest) {
        double[] otherData = ((DoubleRigidImpl) other).data;
        return mul(otherData[0], otherData[1], otherData[2], otherData[3], otherData[4], otherData[5], otherData[6], dest);
    }

    /**
     * Multiply this rigid transform by ({@code otherTX}, {@code otherTY}, {@code otherTZ},
     * {@code otherRX}, {@code otherRY}, {@code otherRZ}, {@code otherRW}) and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this rigid transform and {@code R} is the
     * other operand. In {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length;
     * {@code (otherRX, otherRY, otherRZ, otherRW)} must have unit length.
     *
     * @param otherTX the {@code tX} component of the rigid transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW)}
     * @param otherTY the {@code tY} component of the rigid transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW)}
     * @param otherTZ the {@code tZ} component of the rigid transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW)}
     * @param otherRX the {@code rX} component of the rigid transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW)}
     * @param otherRY the {@code rY} component of the rigid transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW)}
     * @param otherRZ the {@code rZ} component of the rigid transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW)}
     * @param otherRW the {@code rW} component of the rigid transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW)}
     * @param dest the destination
     * @return dest
     */
    public DoubleRigid mul(double otherTX, double otherTY, double otherTZ, double otherRX, double otherRY, double otherRZ, double otherRW, @Mutated DoubleRigid dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return mul_mulAdd(otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _t9 = 2.0 * java.lang.Math.fma(otherTY, sd[3], -(otherTX * sd[4]));
        double _t10 = 2.0 * java.lang.Math.fma(otherTX, sd[5], -(otherTZ * sd[3]));
        double _t11 = 2.0 * java.lang.Math.fma(otherTZ, sd[4], -(otherTY * sd[5]));
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(_rd1, _t9, java.lang.Math.fma(-_rd2, _t10, java.lang.Math.fma(_rd3, _t11, sd[0] + otherTX)));
        dd[1] = java.lang.Math.fma(_rd2, _t11, java.lang.Math.fma(-_rd0, _t9, java.lang.Math.fma(_rd3, _t10, sd[1] + otherTY)));
        dd[2] = java.lang.Math.fma(_rd0, _t10, java.lang.Math.fma(-_rd1, _t11, java.lang.Math.fma(_rd3, _t9, sd[2] + otherTZ)));
        dd[3] = java.lang.Math.fma(otherRX, _rd3, otherRW * _rd0) + java.lang.Math.fma(otherRZ, _rd1, otherRY * -_rd2);
        return mul_s4beb5f4d_1_fma(otherRX, otherRY, otherRZ, otherRW, dest, dd, _rd0, _rd1, _rd2, _rd3);
    }

    /** {@code mul} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid mul_mulAdd(double otherTX, double otherTY, double otherTZ, double otherRX, double otherRY, double otherRZ, double otherRW, @Mutated DoubleRigid dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _t9 = 2.0 * (otherTY * sd[3] - otherTX * sd[4]);
        double _t10 = 2.0 * (otherTX * sd[5] - otherTZ * sd[3]);
        double _t11 = 2.0 * (otherTZ * sd[4] - otherTY * sd[5]);
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = _rd1 * _t9 + (_rd3 * _t11 + (sd[0] + otherTX) - _rd2 * _t10);
        dd[1] = _rd2 * _t11 + (_rd3 * _t10 + (sd[1] + otherTY) - _rd0 * _t9);
        dd[2] = _rd0 * _t10 + (_rd3 * _t9 + (sd[2] + otherTZ) - _rd1 * _t11);
        dd[3] = otherRX * _rd3 + otherRW * _rd0 + (otherRZ * _rd1 - otherRY * _rd2);
        dd[4] = otherRX * _rd2 + otherRW * _rd1 + (otherRY * _rd3 - otherRZ * _rd0);
        dd[5] = otherRY * _rd0 + otherRZ * _rd3 + (otherRW * _rd2 - otherRX * _rd1);
        dd[6] = otherRW * _rd3 - otherRX * _rd0 - (otherRY * _rd1 + otherRZ * _rd2);
        return dest;
    }

    /** Piece 2 of {@code mul}, split to fit the inline budget; reached only through it. */
    private DoubleRigid mul_s4beb5f4d_1_fma(double otherRX, double otherRY, double otherRZ, double otherRW, DoubleRigid dest, double[] dd, double _rd0, double _rd1, double _rd2, double _rd3) {
        dd[4] = java.lang.Math.fma(otherRX, _rd2, otherRW * _rd1) + java.lang.Math.fma(otherRY, _rd3, otherRZ * -_rd0);
        dd[5] = java.lang.Math.fma(otherRY, _rd0, otherRZ * _rd3) + java.lang.Math.fma(otherRW, _rd2, otherRX * -_rd1);
        dd[6] = java.lang.Math.fma(otherRW, _rd3, otherRX * -_rd0) - java.lang.Math.fma(otherRY, _rd1, otherRZ * _rd2);
        return dest;
    }

    /**
     * Multiply this rigid transform on the left by {@code other} and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code R * M}, where {@code M} is this rigid transform and {@code R} is the
     * other operand. In {@code R * M * v}, {@code R} acts last.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length; the rotation of
     * {@code other} must have unit length.
     *
     * @param other the left operand
     * @param dest the destination
     * @return dest
     */
    public DoubleRigid preMul(DoubleRigidR other, @Mutated DoubleRigid dest) {
        double[] otherData = ((DoubleRigidImpl) other).data;
        return preMul(otherData[0], otherData[1], otherData[2], otherData[3], otherData[4], otherData[5], otherData[6], dest);
    }

    /**
     * Multiply this rigid transform on the left by ({@code otherTX}, {@code otherTY},
     * {@code otherTZ}, {@code otherRX}, {@code otherRY}, {@code otherRZ}, {@code otherRW}) and
     * store the result in {@code dest}.
     * <p>
     * The result is {@code R * M}, where {@code M} is this rigid transform and {@code R} is the
     * other operand. In {@code R * M * v}, {@code R} acts last.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length;
     * {@code (otherRX, otherRY, otherRZ, otherRW)} must have unit length.
     *
     * @param otherTX the {@code tX} component of the rigid transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW)}
     * @param otherTY the {@code tY} component of the rigid transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW)}
     * @param otherTZ the {@code tZ} component of the rigid transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW)}
     * @param otherRX the {@code rX} component of the rigid transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW)}
     * @param otherRY the {@code rY} component of the rigid transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW)}
     * @param otherRZ the {@code rZ} component of the rigid transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW)}
     * @param otherRW the {@code rW} component of the rigid transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW)}
     * @param dest the destination
     * @return dest
     */
    public DoubleRigid preMul(double otherTX, double otherTY, double otherTZ, double otherRX, double otherRY, double otherRZ, double otherRW, @Mutated DoubleRigid dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return preMul_mulAdd(otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _t9 = 2.0 * java.lang.Math.fma(otherRX, sd[1], -(otherRY * sd[0]));
        double _t10 = 2.0 * java.lang.Math.fma(otherRZ, sd[0], -(otherRX * sd[2]));
        double _t11 = 2.0 * java.lang.Math.fma(otherRY, sd[2], -(otherRZ * sd[1]));
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(otherRY, _t9, java.lang.Math.fma(-otherRZ, _t10, java.lang.Math.fma(otherRW, _t11, otherTX + sd[0])));
        dd[1] = java.lang.Math.fma(otherRZ, _t11, java.lang.Math.fma(-otherRX, _t9, java.lang.Math.fma(otherRW, _t10, otherTY + sd[1])));
        dd[2] = java.lang.Math.fma(otherRX, _t10, java.lang.Math.fma(-otherRY, _t11, java.lang.Math.fma(otherRW, _t9, otherTZ + sd[2])));
        dd[3] = java.lang.Math.fma(otherRX, _rd3, otherRW * _rd0) + java.lang.Math.fma(otherRY, _rd2, -otherRZ * _rd1);
        return preMul_sb8a5841c_1_fma(otherRX, otherRY, otherRZ, otherRW, dest, dd, _rd0, _rd1, _rd2, _rd3);
    }

    /** {@code preMul} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid preMul_mulAdd(double otherTX, double otherTY, double otherTZ, double otherRX, double otherRY, double otherRZ, double otherRW, @Mutated DoubleRigid dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _t9 = 2.0 * (otherRX * sd[1] - otherRY * sd[0]);
        double _t10 = 2.0 * (otherRZ * sd[0] - otherRX * sd[2]);
        double _t11 = 2.0 * (otherRY * sd[2] - otherRZ * sd[1]);
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = otherRY * _t9 + (otherRW * _t11 + (otherTX + sd[0]) - otherRZ * _t10);
        dd[1] = otherRZ * _t11 + (otherRW * _t10 + (otherTY + sd[1]) - otherRX * _t9);
        dd[2] = otherRX * _t10 + (otherRW * _t9 + (otherTZ + sd[2]) - otherRY * _t11);
        dd[3] = otherRX * _rd3 + otherRW * _rd0 + (otherRY * _rd2 - otherRZ * _rd1);
        dd[4] = otherRY * _rd3 + otherRZ * _rd0 + (otherRW * _rd1 - otherRX * _rd2);
        dd[5] = otherRX * _rd1 + otherRW * _rd2 + (otherRZ * _rd3 - otherRY * _rd0);
        dd[6] = otherRW * _rd3 - otherRX * _rd0 - (otherRY * _rd1 + otherRZ * _rd2);
        return dest;
    }

    /** Piece 2 of {@code preMul}, split to fit the inline budget; reached only through it. */
    private DoubleRigid preMul_sb8a5841c_1_fma(double otherRX, double otherRY, double otherRZ, double otherRW, DoubleRigid dest, double[] dd, double _rd0, double _rd1, double _rd2, double _rd3) {
        dd[4] = java.lang.Math.fma(otherRY, _rd3, otherRZ * _rd0) + java.lang.Math.fma(otherRW, _rd1, -otherRX * _rd2);
        dd[5] = java.lang.Math.fma(otherRX, _rd1, otherRW * _rd2) + java.lang.Math.fma(otherRZ, _rd3, -otherRY * _rd0);
        dd[6] = java.lang.Math.fma(otherRW, _rd3, -otherRX * _rd0) - java.lang.Math.fma(otherRY, _rd1, otherRZ * _rd2);
        return dest;
    }

    /**
     * Find the rigid transformation {@code D} that satisfies {@code this * D = other}
     * ({@code D = this^-1 * other}) and store the result in {@code dest}.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length.
     *
     * @param other the target rigid transform, reached by composing this rigid transform with the
     *        result
     * @param dest the destination
     * @return dest
     */
    public DoubleRigid difference(DoubleRigidR other, @Mutated DoubleRigid dest) {
        double[] otherData = ((DoubleRigidImpl) other).data;
        double otherTX = otherData[0];
        double otherTY = otherData[1];
        double otherTZ = otherData[2];
        double otherRX = otherData[3];
        double otherRY = otherData[4];
        double otherRZ = otherData[5];
        double otherRW = otherData[6];
        if (!org.joml2.internal.FmaSwitch.ON) return difference_mulAdd(otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _t0 = otherTZ - sd[2];
        double _t1 = otherTX - sd[0];
        double _t2 = otherTY - sd[1];
        double _t12 = 2.0 * java.lang.Math.fma(sd[3], _t0, -(sd[5] * _t1));
        double _t13 = 2.0 * java.lang.Math.fma(sd[4], _t1, -(sd[3] * _t2));
        double _t14 = 2.0 * java.lang.Math.fma(sd[5], _t2, -(sd[4] * _t0));
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(_rd2, _t12, java.lang.Math.fma(-_rd1, _t13, java.lang.Math.fma(_rd3, _t14, _t1)));
        dd[1] = java.lang.Math.fma(_rd0, _t13, java.lang.Math.fma(-_rd2, _t14, java.lang.Math.fma(_rd3, _t12, _t2)));
        return difference_s8691f906_1_fma(otherRX, otherRY, otherRZ, otherRW, dest, dd, _t0, _t12, _t13, _t14, _rd0, _rd1, _rd2, _rd3);
    }

    /**
     * Find the rigid transformation {@code D} that satisfies
     * {@code this * D = (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW)}
     * ({@code D = this^-1 * (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW)}) and
     * store the result in {@code dest}.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length.
     *
     * @param otherTX the {@code tX} component of the rigid transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW)}
     * @param otherTY the {@code tY} component of the rigid transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW)}
     * @param otherTZ the {@code tZ} component of the rigid transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW)}
     * @param otherRX the {@code rX} component of the rigid transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW)}
     * @param otherRY the {@code rY} component of the rigid transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW)}
     * @param otherRZ the {@code rZ} component of the rigid transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW)}
     * @param otherRW the {@code rW} component of the rigid transform
     *        {@code (otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW)}
     * @param dest the destination
     * @return dest
     */
    public DoubleRigid difference(double otherTX, double otherTY, double otherTZ, double otherRX, double otherRY, double otherRZ, double otherRW, @Mutated DoubleRigid dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return difference_mulAdd(otherTX, otherTY, otherTZ, otherRX, otherRY, otherRZ, otherRW, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _t0 = otherTZ - sd[2];
        double _t1 = otherTX - sd[0];
        double _t2 = otherTY - sd[1];
        double _t12 = 2.0 * java.lang.Math.fma(sd[3], _t0, -(sd[5] * _t1));
        double _t13 = 2.0 * java.lang.Math.fma(sd[4], _t1, -(sd[3] * _t2));
        double _t14 = 2.0 * java.lang.Math.fma(sd[5], _t2, -(sd[4] * _t0));
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(_rd2, _t12, java.lang.Math.fma(-_rd1, _t13, java.lang.Math.fma(_rd3, _t14, _t1)));
        dd[1] = java.lang.Math.fma(_rd0, _t13, java.lang.Math.fma(-_rd2, _t14, java.lang.Math.fma(_rd3, _t12, _t2)));
        return difference_s8691f906_1_fma(otherRX, otherRY, otherRZ, otherRW, dest, dd, _t0, _t12, _t13, _t14, _rd0, _rd1, _rd2, _rd3);
    }

    /** {@code difference} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid difference_mulAdd(double otherTX, double otherTY, double otherTZ, double otherRX, double otherRY, double otherRZ, double otherRW, @Mutated DoubleRigid dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _t0 = otherTZ - sd[2];
        double _t1 = otherTX - sd[0];
        double _t2 = otherTY - sd[1];
        double _t12 = 2.0 * (sd[3] * _t0 - sd[5] * _t1);
        double _t13 = 2.0 * (sd[4] * _t1 - sd[3] * _t2);
        double _t14 = 2.0 * (sd[5] * _t2 - sd[4] * _t0);
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = _rd2 * _t12 + (_rd3 * _t14 + _t1 - _rd1 * _t13);
        dd[1] = _rd0 * _t13 + (_rd3 * _t12 + _t2 - _rd2 * _t14);
        dd[2] = _rd1 * _t14 + (_rd3 * _t13 + _t0 - _rd0 * _t12);
        dd[3] = otherRX * _rd3 - otherRW * _rd0 + (otherRY * _rd2 - otherRZ * _rd1);
        dd[4] = otherRY * _rd3 + otherRZ * _rd0 + (otherRX * -_rd2 - otherRW * _rd1);
        dd[5] = otherRX * _rd1 - otherRW * _rd2 + (otherRZ * _rd3 - otherRY * _rd0);
        dd[6] = otherRX * _rd0 + otherRW * _rd3 - (otherRZ * -_rd2 - otherRY * _rd1);
        return dest;
    }

    /** Piece 2 of {@code difference}, split to fit the inline budget; reached only through it. */
    private DoubleRigid difference_s8691f906_1_fma(double otherRX, double otherRY, double otherRZ, double otherRW, DoubleRigid dest, double[] dd, double _t0, double _t12, double _t13, double _t14, double _rd0, double _rd1, double _rd2, double _rd3) {
        dd[2] = java.lang.Math.fma(_rd1, _t14, java.lang.Math.fma(-_rd0, _t12, java.lang.Math.fma(_rd3, _t13, _t0)));
        dd[3] = java.lang.Math.fma(otherRX, _rd3, otherRW * -_rd0) + java.lang.Math.fma(otherRY, _rd2, otherRZ * -_rd1);
        dd[4] = java.lang.Math.fma(otherRY, _rd3, otherRZ * _rd0) + java.lang.Math.fma(otherRX, -_rd2, otherRW * -_rd1);
        dd[5] = java.lang.Math.fma(otherRX, _rd1, otherRW * -_rd2) + java.lang.Math.fma(otherRZ, _rd3, otherRY * -_rd0);
        dd[6] = java.lang.Math.fma(otherRX, _rd0, otherRW * _rd3) - java.lang.Math.fma(otherRZ, -_rd2, otherRY * -_rd1);
        return dest;
    }

    /**
     * Invert this rigid transform without dividing by scale factors and store the result in
     * {@code dest}.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public DoubleRigid invert(@Mutated DoubleRigid dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return invert_mulAdd(dest);
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _t0 = -sd[4];
        double _t1 = -sd[5];
        double _t2 = -sd[3];
        double _t12 = 2.0 * java.lang.Math.fma(sd[0], sd[5], -sd[2] * sd[3]);
        double _t13 = 2.0 * java.lang.Math.fma(sd[1], sd[3], -sd[0] * sd[4]);
        double _t14 = 2.0 * java.lang.Math.fma(sd[2], sd[4], -sd[1] * sd[5]);
        double _rd0 = sd[6];
        dd[0] = java.lang.Math.fma(sd[5], _t12, java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_rd0, _t14, -sd[0])));
        dd[1] = java.lang.Math.fma(sd[3], _t13, java.lang.Math.fma(_t1, _t14, java.lang.Math.fma(_rd0, _t12, -sd[1])));
        dd[2] = java.lang.Math.fma(sd[4], _t14, java.lang.Math.fma(_t2, _t12, java.lang.Math.fma(_rd0, _t13, -sd[2])));
        dd[3] = _t2;
        dd[4] = _t0;
        dd[5] = _t1;
        dd[6] = _rd0;
        return dest;
    }

    /** {@code invert} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid invert_mulAdd(@Mutated DoubleRigid dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _t0 = -sd[4];
        double _t1 = -sd[5];
        double _t2 = -sd[3];
        double _t12 = 2.0 * (sd[0] * sd[5] - sd[2] * sd[3]);
        double _t13 = 2.0 * (sd[1] * sd[3] - sd[0] * sd[4]);
        double _t14 = 2.0 * (sd[2] * sd[4] - sd[1] * sd[5]);
        double _rd0 = sd[6];
        dd[0] = sd[5] * _t12 + (_t0 * _t13 + (_rd0 * _t14 - sd[0]));
        dd[1] = sd[3] * _t13 + (_t1 * _t14 + (_rd0 * _t12 - sd[1]));
        dd[2] = sd[4] * _t14 + (_t2 * _t12 + (_rd0 * _t13 - sd[2]));
        dd[3] = _t2;
        dd[4] = _t0;
        dd[5] = _t1;
        dd[6] = _rd0;
        return dest;
    }

    /**
     * Normalize this rigid transform so that its rotation part has unit length, leaving its
     * translation unchanged (a zero-length rotation yields the zero quaternion), and store the
     * result in {@code dest}.
     * <p>
     * Valid input: nonzero magnitudes must lie between {@code 1.5e-154} and {@code 3.8e153}.
     *
     * @param dest the destination
     * @return dest
     */
    public DoubleRigid normalize(@Mutated DoubleRigid dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double[] sd = this.data;
            double[] dd = ((DoubleRigidImpl) dest).data;
            double _t3 = java.lang.Math.fma(sd[6], sd[6], java.lang.Math.fma(sd[5], sd[5], java.lang.Math.fma(sd[3], sd[3], sd[4] * sd[4])));
            double _t5 = _t3 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t3) : 0.0;
            dd[0] = sd[0];
            dd[1] = sd[1];
            dd[2] = sd[2];
            dd[3] = sd[3] * _t5;
            dd[4] = sd[4] * _t5;
            dd[5] = sd[5] * _t5;
            dd[6] = sd[6] * _t5;
            return dest;
        } else {
            double[] sd = this.data;
            double[] dd = ((DoubleRigidImpl) dest).data;
            double _t3 = sd[6] * sd[6] + (sd[5] * sd[5] + (sd[3] * sd[3] + sd[4] * sd[4]));
            double _t5 = _t3 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t3) : 0.0;
            dd[0] = sd[0];
            dd[1] = sd[1];
            dd[2] = sd[2];
            dd[3] = sd[3] * _t5;
            dd[4] = sd[4] * _t5;
            dd[5] = sd[5] * _t5;
            dd[6] = sd[6] * _t5;
            return dest;
        }
    }

    /**
     * Get the Euler angles in radians of this rigid transform for rotations about the X, Y and Z
     * axes, in that order (intrinsic rotations, each about the axes the previous ones turned: the
     * matrix product {@code Rx * Ry * Rz}, so a vector is rotated about the fixed Z axis first,
     * then Y, then X) and store the result in {@code dest}.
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
     * {@code double} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesXYZ(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesXYZ_mulAdd(dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t4 = sd[4] * sd[5];
        double _t5 = sd[4] * sd[6];
        double _t6 = java.lang.Math.fma(-sd[3], sd[3], 0.5);
        double _t7 = java.lang.Math.fma(sd[3], sd[6], _t4);
        double _t8 = java.lang.Math.fma(sd[3], sd[6], -_t4);
        double _t9 = java.lang.Math.fma(-sd[4], sd[4], _t6);
        double _t10 = java.lang.Math.fma(-sd[5], sd[5], _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 1.9721522630525295E-31) {
            dd[0] = Math.atan2(_t7, _t10);
            dd[2] = 0.0;
        } else {
            dd[0] = Math.atan2(_t8, _t9);
            dd[2] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[3], sd[4], sd[5] * sd[6]), _t9, java.lang.Math.fma(sd[3], sd[5], -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
        }
        dd[1] = Math.atan2(java.lang.Math.fma(sd[3], sd[5], _t5), java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesXYZ_mulAdd(@Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t4 = sd[4] * sd[5];
        double _t5 = sd[4] * sd[6];
        double _t6 = 0.5 - sd[3] * sd[3];
        double _t7 = sd[3] * sd[6] + _t4;
        double _t8 = sd[3] * sd[6] - _t4;
        double _t9 = _t6 - sd[4] * sd[4];
        double _t10 = _t6 - sd[5] * sd[5];
        double _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 1.9721522630525295E-31) {
            dd[0] = Math.atan2(_t7, _t10);
            dd[2] = 0.0;
        } else {
            dd[0] = Math.atan2(_t8, _t9);
            dd[2] = Math.atan2((sd[3] * sd[4] + sd[5] * sd[6]) * _t9 + (sd[3] * sd[5] - _t5) * _t8, _t7 * _t8 + _t9 * _t10);
        }
        dd[1] = Math.atan2(sd[3] * sd[5] + _t5, java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the Euler angles in radians of this rigid transform for rotations about the X, Y and Z
     * axes, in that order (intrinsic rotations, each about the axes the previous ones turned: the
     * matrix product {@code Rx * Ry * Rz}, so a vector is rotated about the fixed Z axis first,
     * then Y, then X) and store the result in {@code dest}.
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
     * {@code double} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length; {@code epsilon} must
     * lie in {@code [0, 1)}.
     *
     * @param epsilon the gimbal-lock tolerance: the rotation counts as locked when the squared
     *        cosine of the middle angle is at most {@code epsilon} times the sum of the squares it
     *        is formed from (the first angle then carries the coupled rotation and the last is 0);
     *        the overload without it uses {@code 2^-100}
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesXYZ(double epsilon, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesXYZ_mulAdd(epsilon, dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t4 = sd[4] * sd[5];
        double _t5 = sd[4] * sd[6];
        double _t6 = java.lang.Math.fma(-sd[3], sd[3], 0.5);
        double _t7 = java.lang.Math.fma(sd[3], sd[6], _t4);
        double _t8 = java.lang.Math.fma(sd[3], sd[6], -_t4);
        double _t9 = java.lang.Math.fma(-sd[4], sd[4], _t6);
        double _t10 = java.lang.Math.fma(-sd[5], sd[5], _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 0.25 * epsilon) {
            dd[0] = Math.atan2(_t7, _t10);
            dd[2] = 0.0;
        } else {
            dd[0] = Math.atan2(_t8, _t9);
            dd[2] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[3], sd[4], sd[5] * sd[6]), _t9, java.lang.Math.fma(sd[3], sd[5], -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
        }
        dd[1] = Math.atan2(java.lang.Math.fma(sd[3], sd[5], _t5), java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesXYZ_mulAdd(double epsilon, @Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t4 = sd[4] * sd[5];
        double _t5 = sd[4] * sd[6];
        double _t6 = 0.5 - sd[3] * sd[3];
        double _t7 = sd[3] * sd[6] + _t4;
        double _t8 = sd[3] * sd[6] - _t4;
        double _t9 = _t6 - sd[4] * sd[4];
        double _t10 = _t6 - sd[5] * sd[5];
        double _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 0.25 * epsilon) {
            dd[0] = Math.atan2(_t7, _t10);
            dd[2] = 0.0;
        } else {
            dd[0] = Math.atan2(_t8, _t9);
            dd[2] = Math.atan2((sd[3] * sd[4] + sd[5] * sd[6]) * _t9 + (sd[3] * sd[5] - _t5) * _t8, _t7 * _t8 + _t9 * _t10);
        }
        dd[1] = Math.atan2(sd[3] * sd[5] + _t5, java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the Euler angles in radians of this rigid transform for rotations about the X, Z and Y
     * axes, in that order (intrinsic rotations, each about the axes the previous ones turned: the
     * matrix product {@code Rx * Rz * Ry}, so a vector is rotated about the fixed Y axis first,
     * then Z, then X) and store the result in {@code dest}.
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
     * {@code double} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesXZY(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesXZY_mulAdd(dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t1 = -sd[3];
        double _t4 = sd[4] * sd[5];
        double _t5 = sd[5] * sd[6];
        double _t6 = java.lang.Math.fma(_t1, sd[3], 0.5);
        double _t7 = java.lang.Math.fma(sd[3], sd[6], _t4);
        double _t8 = java.lang.Math.fma(sd[3], sd[6], -_t4);
        double _t9 = java.lang.Math.fma(-sd[5], sd[5], _t6);
        double _t10 = java.lang.Math.fma(-sd[4], sd[4], _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 1.9721522630525295E-31) {
            dd[0] = Math.atan2(_t8, _t10);
            dd[1] = 0.0;
        } else {
            dd[0] = Math.atan2(_t7, _t9);
            dd[1] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[3], sd[4], _t5), _t7, _t9 * java.lang.Math.fma(-sd[3], sd[5], sd[4] * sd[6])), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
        }
        dd[2] = Math.atan2(java.lang.Math.fma(_t1, sd[4], _t5), java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesXZY_mulAdd(@Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t1 = -sd[3];
        double _t4 = sd[4] * sd[5];
        double _t5 = sd[5] * sd[6];
        double _t6 = _t1 * sd[3] + 0.5;
        double _t7 = sd[3] * sd[6] + _t4;
        double _t8 = sd[3] * sd[6] - _t4;
        double _t9 = _t6 - sd[5] * sd[5];
        double _t10 = _t6 - sd[4] * sd[4];
        double _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 1.9721522630525295E-31) {
            dd[0] = Math.atan2(_t8, _t10);
            dd[1] = 0.0;
        } else {
            dd[0] = Math.atan2(_t7, _t9);
            dd[1] = Math.atan2((sd[3] * sd[4] + _t5) * _t7 + _t9 * (sd[4] * sd[6] - sd[3] * sd[5]), _t7 * _t8 + _t10 * _t9);
        }
        dd[2] = Math.atan2(_t1 * sd[4] + _t5, java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the Euler angles in radians of this rigid transform for rotations about the X, Z and Y
     * axes, in that order (intrinsic rotations, each about the axes the previous ones turned: the
     * matrix product {@code Rx * Rz * Ry}, so a vector is rotated about the fixed Y axis first,
     * then Z, then X) and store the result in {@code dest}.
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
     * {@code double} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length; {@code epsilon} must
     * lie in {@code [0, 1)}.
     *
     * @param epsilon the gimbal-lock tolerance: the rotation counts as locked when the squared
     *        cosine of the middle angle is at most {@code epsilon} times the sum of the squares it
     *        is formed from (the first angle then carries the coupled rotation and the last is 0);
     *        the overload without it uses {@code 2^-100}
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesXZY(double epsilon, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesXZY_mulAdd(epsilon, dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t1 = -sd[3];
        double _t4 = sd[4] * sd[5];
        double _t5 = sd[5] * sd[6];
        double _t6 = java.lang.Math.fma(_t1, sd[3], 0.5);
        double _t7 = java.lang.Math.fma(sd[3], sd[6], _t4);
        double _t8 = java.lang.Math.fma(sd[3], sd[6], -_t4);
        double _t9 = java.lang.Math.fma(-sd[5], sd[5], _t6);
        double _t10 = java.lang.Math.fma(-sd[4], sd[4], _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 0.25 * epsilon) {
            dd[0] = Math.atan2(_t8, _t10);
            dd[1] = 0.0;
        } else {
            dd[0] = Math.atan2(_t7, _t9);
            dd[1] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[3], sd[4], _t5), _t7, _t9 * java.lang.Math.fma(-sd[3], sd[5], sd[4] * sd[6])), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
        }
        dd[2] = Math.atan2(java.lang.Math.fma(_t1, sd[4], _t5), java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesXZY_mulAdd(double epsilon, @Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t1 = -sd[3];
        double _t4 = sd[4] * sd[5];
        double _t5 = sd[5] * sd[6];
        double _t6 = _t1 * sd[3] + 0.5;
        double _t7 = sd[3] * sd[6] + _t4;
        double _t8 = sd[3] * sd[6] - _t4;
        double _t9 = _t6 - sd[5] * sd[5];
        double _t10 = _t6 - sd[4] * sd[4];
        double _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 0.25 * epsilon) {
            dd[0] = Math.atan2(_t8, _t10);
            dd[1] = 0.0;
        } else {
            dd[0] = Math.atan2(_t7, _t9);
            dd[1] = Math.atan2((sd[3] * sd[4] + _t5) * _t7 + _t9 * (sd[4] * sd[6] - sd[3] * sd[5]), _t7 * _t8 + _t10 * _t9);
        }
        dd[2] = Math.atan2(_t1 * sd[4] + _t5, java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the Euler angles in radians of this rigid transform for rotations about the Y, X and Z
     * axes, in that order (intrinsic rotations, each about the axes the previous ones turned: the
     * matrix product {@code Ry * Rx * Rz}, so a vector is rotated about the fixed Z axis first,
     * then X, then Y) and store the result in {@code dest}.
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
     * {@code double} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesYXZ(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesYXZ_mulAdd(dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t0 = -sd[3];
        double _t4 = sd[4] * sd[5];
        double _t5 = sd[4] * sd[6];
        double _t6 = java.lang.Math.fma(-sd[4], sd[4], 0.5);
        double _t7 = java.lang.Math.fma(sd[3], sd[5], _t5);
        double _t8 = java.lang.Math.fma(_t0, sd[5], _t5);
        double _t9 = java.lang.Math.fma(_t0, sd[3], _t6);
        double _t10 = java.lang.Math.fma(-sd[5], sd[5], _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        dd[0] = Math.atan2(java.lang.Math.fma(sd[3], sd[6], -_t4), java.lang.Math.sqrt(_t12));
        if (_t12 <= 1.9721522630525295E-31) {
            dd[1] = Math.atan2(_t8, _t10);
            dd[2] = 0.0;
        } else {
            dd[1] = Math.atan2(_t7, _t9);
            dd[2] = Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(sd[3], sd[6], _t4), _t9 * java.lang.Math.fma(-sd[3], sd[4], sd[5] * sd[6])), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
        }
        return dest;
    }

    /** {@code getEulerAnglesYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesYXZ_mulAdd(@Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t0 = -sd[3];
        double _t4 = sd[4] * sd[5];
        double _t5 = sd[4] * sd[6];
        double _t6 = 0.5 - sd[4] * sd[4];
        double _t7 = sd[3] * sd[5] + _t5;
        double _t8 = _t0 * sd[5] + _t5;
        double _t9 = _t0 * sd[3] + _t6;
        double _t10 = _t6 - sd[5] * sd[5];
        double _t12 = _t7 * _t7 + _t9 * _t9;
        dd[0] = Math.atan2(sd[3] * sd[6] - _t4, java.lang.Math.sqrt(_t12));
        if (_t12 <= 1.9721522630525295E-31) {
            dd[1] = Math.atan2(_t8, _t10);
            dd[2] = 0.0;
        } else {
            dd[1] = Math.atan2(_t7, _t9);
            dd[2] = Math.atan2(_t7 * (sd[3] * sd[6] + _t4) + _t9 * (sd[5] * sd[6] - sd[3] * sd[4]), _t7 * _t8 + _t9 * _t10);
        }
        return dest;
    }

    /**
     * Get the Euler angles in radians of this rigid transform for rotations about the Y, X and Z
     * axes, in that order (intrinsic rotations, each about the axes the previous ones turned: the
     * matrix product {@code Ry * Rx * Rz}, so a vector is rotated about the fixed Z axis first,
     * then X, then Y) and store the result in {@code dest}.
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
     * {@code double} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length; {@code epsilon} must
     * lie in {@code [0, 1)}.
     *
     * @param epsilon the gimbal-lock tolerance: the rotation counts as locked when the squared
     *        cosine of the middle angle is at most {@code epsilon} times the sum of the squares it
     *        is formed from (the first angle then carries the coupled rotation and the last is 0);
     *        the overload without it uses {@code 2^-100}
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesYXZ(double epsilon, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesYXZ_mulAdd(epsilon, dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t0 = -sd[3];
        double _t4 = sd[4] * sd[5];
        double _t5 = sd[4] * sd[6];
        double _t6 = java.lang.Math.fma(-sd[4], sd[4], 0.5);
        double _t7 = java.lang.Math.fma(sd[3], sd[5], _t5);
        double _t8 = java.lang.Math.fma(_t0, sd[5], _t5);
        double _t9 = java.lang.Math.fma(_t0, sd[3], _t6);
        double _t10 = java.lang.Math.fma(-sd[5], sd[5], _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        dd[0] = Math.atan2(java.lang.Math.fma(sd[3], sd[6], -_t4), java.lang.Math.sqrt(_t12));
        if (_t12 <= 0.25 * epsilon) {
            dd[1] = Math.atan2(_t8, _t10);
            dd[2] = 0.0;
        } else {
            dd[1] = Math.atan2(_t7, _t9);
            dd[2] = Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(sd[3], sd[6], _t4), _t9 * java.lang.Math.fma(-sd[3], sd[4], sd[5] * sd[6])), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
        }
        return dest;
    }

    /** {@code getEulerAnglesYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesYXZ_mulAdd(double epsilon, @Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t0 = -sd[3];
        double _t4 = sd[4] * sd[5];
        double _t5 = sd[4] * sd[6];
        double _t6 = 0.5 - sd[4] * sd[4];
        double _t7 = sd[3] * sd[5] + _t5;
        double _t8 = _t0 * sd[5] + _t5;
        double _t9 = _t0 * sd[3] + _t6;
        double _t10 = _t6 - sd[5] * sd[5];
        double _t12 = _t7 * _t7 + _t9 * _t9;
        dd[0] = Math.atan2(sd[3] * sd[6] - _t4, java.lang.Math.sqrt(_t12));
        if (_t12 <= 0.25 * epsilon) {
            dd[1] = Math.atan2(_t8, _t10);
            dd[2] = 0.0;
        } else {
            dd[1] = Math.atan2(_t7, _t9);
            dd[2] = Math.atan2(_t7 * (sd[3] * sd[6] + _t4) + _t9 * (sd[5] * sd[6] - sd[3] * sd[4]), _t7 * _t8 + _t9 * _t10);
        }
        return dest;
    }

    /**
     * Get the Euler angles in radians of this rigid transform for rotations about the Y, Z and X
     * axes, in that order (intrinsic rotations, each about the axes the previous ones turned: the
     * matrix product {@code Ry * Rz * Rx}, so a vector is rotated about the fixed X axis first,
     * then Z, then Y) and store the result in {@code dest}.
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
     * {@code double} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesYZX(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesYZX_mulAdd(dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t4 = sd[3] * sd[5];
        double _t5 = sd[5] * sd[6];
        double _t6 = java.lang.Math.fma(-sd[4], sd[4], 0.5);
        double _t7 = java.lang.Math.fma(sd[4], sd[6], _t4);
        double _t8 = java.lang.Math.fma(sd[4], sd[6], -_t4);
        double _t9 = java.lang.Math.fma(-sd[5], sd[5], _t6);
        double _t10 = java.lang.Math.fma(-sd[3], sd[3], _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 1.9721522630525295E-31) {
            dd[0] = 0.0;
            dd[1] = Math.atan2(_t7, _t10);
        } else {
            dd[0] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[3], sd[6], sd[4] * sd[5]), _t9, java.lang.Math.fma(sd[3], sd[4], -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
            dd[1] = Math.atan2(_t8, _t9);
        }
        dd[2] = Math.atan2(java.lang.Math.fma(sd[3], sd[4], _t5), java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesYZX_mulAdd(@Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t4 = sd[3] * sd[5];
        double _t5 = sd[5] * sd[6];
        double _t6 = 0.5 - sd[4] * sd[4];
        double _t7 = sd[4] * sd[6] + _t4;
        double _t8 = sd[4] * sd[6] - _t4;
        double _t9 = _t6 - sd[5] * sd[5];
        double _t10 = _t6 - sd[3] * sd[3];
        double _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 1.9721522630525295E-31) {
            dd[0] = 0.0;
            dd[1] = Math.atan2(_t7, _t10);
        } else {
            dd[0] = Math.atan2((sd[3] * sd[6] + sd[4] * sd[5]) * _t9 + (sd[3] * sd[4] - _t5) * _t8, _t7 * _t8 + _t10 * _t9);
            dd[1] = Math.atan2(_t8, _t9);
        }
        dd[2] = Math.atan2(sd[3] * sd[4] + _t5, java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the Euler angles in radians of this rigid transform for rotations about the Y, Z and X
     * axes, in that order (intrinsic rotations, each about the axes the previous ones turned: the
     * matrix product {@code Ry * Rz * Rx}, so a vector is rotated about the fixed X axis first,
     * then Z, then Y) and store the result in {@code dest}.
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
     * {@code double} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length; {@code epsilon} must
     * lie in {@code [0, 1)}.
     *
     * @param epsilon the gimbal-lock tolerance: the rotation counts as locked when the squared
     *        cosine of the middle angle is at most {@code epsilon} times the sum of the squares it
     *        is formed from (the first angle then carries the coupled rotation and the last is 0);
     *        the overload without it uses {@code 2^-100}
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesYZX(double epsilon, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesYZX_mulAdd(epsilon, dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t4 = sd[3] * sd[5];
        double _t5 = sd[5] * sd[6];
        double _t6 = java.lang.Math.fma(-sd[4], sd[4], 0.5);
        double _t7 = java.lang.Math.fma(sd[4], sd[6], _t4);
        double _t8 = java.lang.Math.fma(sd[4], sd[6], -_t4);
        double _t9 = java.lang.Math.fma(-sd[5], sd[5], _t6);
        double _t10 = java.lang.Math.fma(-sd[3], sd[3], _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 0.25 * epsilon) {
            dd[0] = 0.0;
            dd[1] = Math.atan2(_t7, _t10);
        } else {
            dd[0] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[3], sd[6], sd[4] * sd[5]), _t9, java.lang.Math.fma(sd[3], sd[4], -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
            dd[1] = Math.atan2(_t8, _t9);
        }
        dd[2] = Math.atan2(java.lang.Math.fma(sd[3], sd[4], _t5), java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesYZX_mulAdd(double epsilon, @Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t4 = sd[3] * sd[5];
        double _t5 = sd[5] * sd[6];
        double _t6 = 0.5 - sd[4] * sd[4];
        double _t7 = sd[4] * sd[6] + _t4;
        double _t8 = sd[4] * sd[6] - _t4;
        double _t9 = _t6 - sd[5] * sd[5];
        double _t10 = _t6 - sd[3] * sd[3];
        double _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 0.25 * epsilon) {
            dd[0] = 0.0;
            dd[1] = Math.atan2(_t7, _t10);
        } else {
            dd[0] = Math.atan2((sd[3] * sd[6] + sd[4] * sd[5]) * _t9 + (sd[3] * sd[4] - _t5) * _t8, _t7 * _t8 + _t10 * _t9);
            dd[1] = Math.atan2(_t8, _t9);
        }
        dd[2] = Math.atan2(sd[3] * sd[4] + _t5, java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the Euler angles in radians of this rigid transform for rotations about the Z, X and Y
     * axes, in that order (intrinsic rotations, each about the axes the previous ones turned: the
     * matrix product {@code Rz * Rx * Ry}, so a vector is rotated about the fixed Y axis first,
     * then X, then Z) and store the result in {@code dest}.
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
     * {@code double} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesZXY(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesZXY_mulAdd(dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t0 = -sd[3];
        double _t4 = sd[4] * sd[5];
        double _t5 = sd[3] * sd[4];
        double _t6 = java.lang.Math.fma(-sd[5], sd[5], 0.5);
        double _t7 = java.lang.Math.fma(sd[5], sd[6], _t5);
        double _t8 = java.lang.Math.fma(sd[5], sd[6], -_t5);
        double _t9 = java.lang.Math.fma(_t0, sd[3], _t6);
        double _t10 = java.lang.Math.fma(-sd[4], sd[4], _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        dd[0] = Math.atan2(java.lang.Math.fma(sd[3], sd[6], _t4), java.lang.Math.sqrt(_t12));
        if (_t12 <= 1.9721522630525295E-31) {
            dd[1] = 0.0;
            dd[2] = Math.atan2(_t7, _t10);
        } else {
            dd[1] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[3], sd[5], sd[4] * sd[6]), _t9, java.lang.Math.fma(_t0, sd[6], _t4) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
            dd[2] = Math.atan2(_t8, _t9);
        }
        return dest;
    }

    /** {@code getEulerAnglesZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesZXY_mulAdd(@Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t0 = -sd[3];
        double _t4 = sd[4] * sd[5];
        double _t5 = sd[3] * sd[4];
        double _t6 = 0.5 - sd[5] * sd[5];
        double _t7 = sd[5] * sd[6] + _t5;
        double _t8 = sd[5] * sd[6] - _t5;
        double _t9 = _t0 * sd[3] + _t6;
        double _t10 = _t6 - sd[4] * sd[4];
        double _t12 = _t9 * _t9 + _t8 * _t8;
        dd[0] = Math.atan2(sd[3] * sd[6] + _t4, java.lang.Math.sqrt(_t12));
        if (_t12 <= 1.9721522630525295E-31) {
            dd[1] = 0.0;
            dd[2] = Math.atan2(_t7, _t10);
        } else {
            dd[1] = Math.atan2((sd[3] * sd[5] + sd[4] * sd[6]) * _t9 + (_t0 * sd[6] + _t4) * _t8, _t7 * _t8 + _t9 * _t10);
            dd[2] = Math.atan2(_t8, _t9);
        }
        return dest;
    }

    /**
     * Get the Euler angles in radians of this rigid transform for rotations about the Z, X and Y
     * axes, in that order (intrinsic rotations, each about the axes the previous ones turned: the
     * matrix product {@code Rz * Rx * Ry}, so a vector is rotated about the fixed Y axis first,
     * then X, then Z) and store the result in {@code dest}.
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
     * {@code double} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length; {@code epsilon} must
     * lie in {@code [0, 1)}.
     *
     * @param epsilon the gimbal-lock tolerance: the rotation counts as locked when the squared
     *        cosine of the middle angle is at most {@code epsilon} times the sum of the squares it
     *        is formed from (the first angle then carries the coupled rotation and the last is 0);
     *        the overload without it uses {@code 2^-100}
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesZXY(double epsilon, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesZXY_mulAdd(epsilon, dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t0 = -sd[3];
        double _t4 = sd[4] * sd[5];
        double _t5 = sd[3] * sd[4];
        double _t6 = java.lang.Math.fma(-sd[5], sd[5], 0.5);
        double _t7 = java.lang.Math.fma(sd[5], sd[6], _t5);
        double _t8 = java.lang.Math.fma(sd[5], sd[6], -_t5);
        double _t9 = java.lang.Math.fma(_t0, sd[3], _t6);
        double _t10 = java.lang.Math.fma(-sd[4], sd[4], _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        dd[0] = Math.atan2(java.lang.Math.fma(sd[3], sd[6], _t4), java.lang.Math.sqrt(_t12));
        if (_t12 <= 0.25 * epsilon) {
            dd[1] = 0.0;
            dd[2] = Math.atan2(_t7, _t10);
        } else {
            dd[1] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[3], sd[5], sd[4] * sd[6]), _t9, java.lang.Math.fma(_t0, sd[6], _t4) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
            dd[2] = Math.atan2(_t8, _t9);
        }
        return dest;
    }

    /** {@code getEulerAnglesZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesZXY_mulAdd(double epsilon, @Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t0 = -sd[3];
        double _t4 = sd[4] * sd[5];
        double _t5 = sd[3] * sd[4];
        double _t6 = 0.5 - sd[5] * sd[5];
        double _t7 = sd[5] * sd[6] + _t5;
        double _t8 = sd[5] * sd[6] - _t5;
        double _t9 = _t0 * sd[3] + _t6;
        double _t10 = _t6 - sd[4] * sd[4];
        double _t12 = _t9 * _t9 + _t8 * _t8;
        dd[0] = Math.atan2(sd[3] * sd[6] + _t4, java.lang.Math.sqrt(_t12));
        if (_t12 <= 0.25 * epsilon) {
            dd[1] = 0.0;
            dd[2] = Math.atan2(_t7, _t10);
        } else {
            dd[1] = Math.atan2((sd[3] * sd[5] + sd[4] * sd[6]) * _t9 + (_t0 * sd[6] + _t4) * _t8, _t7 * _t8 + _t9 * _t10);
            dd[2] = Math.atan2(_t8, _t9);
        }
        return dest;
    }

    /**
     * Get the Euler angles in radians of this rigid transform for rotations about the Z, Y and X
     * axes, in that order (intrinsic rotations, each about the axes the previous ones turned: the
     * matrix product {@code Rz * Ry * Rx}, so a vector is rotated about the fixed X axis first,
     * then Y, then Z) and store the result in {@code dest}.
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
     * {@code double} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesZYX(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesZYX_mulAdd(dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t3 = -sd[3];
        double _t4 = sd[5] * sd[6];
        double _t5 = sd[4] * sd[6];
        double _t6 = java.lang.Math.fma(-sd[5], sd[5], 0.5);
        double _t7 = java.lang.Math.fma(sd[3], sd[4], _t4);
        double _t8 = java.lang.Math.fma(_t3, sd[4], _t4);
        double _t9 = java.lang.Math.fma(-sd[4], sd[4], _t6);
        double _t10 = java.lang.Math.fma(_t3, sd[3], _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 1.9721522630525295E-31) {
            dd[0] = 0.0;
            dd[2] = Math.atan2(_t8, _t10);
        } else {
            dd[0] = Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(sd[3], sd[5], _t5), _t9 * java.lang.Math.fma(-sd[4], sd[5], sd[3] * sd[6])), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
            dd[2] = Math.atan2(_t7, _t9);
        }
        dd[1] = Math.atan2(java.lang.Math.fma(_t3, sd[5], _t5), java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesZYX_mulAdd(@Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t3 = -sd[3];
        double _t4 = sd[5] * sd[6];
        double _t5 = sd[4] * sd[6];
        double _t6 = 0.5 - sd[5] * sd[5];
        double _t7 = sd[3] * sd[4] + _t4;
        double _t8 = _t3 * sd[4] + _t4;
        double _t9 = _t6 - sd[4] * sd[4];
        double _t10 = _t3 * sd[3] + _t6;
        double _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 1.9721522630525295E-31) {
            dd[0] = 0.0;
            dd[2] = Math.atan2(_t8, _t10);
        } else {
            dd[0] = Math.atan2(_t7 * (sd[3] * sd[5] + _t5) + _t9 * (sd[3] * sd[6] - sd[4] * sd[5]), _t7 * _t8 + _t10 * _t9);
            dd[2] = Math.atan2(_t7, _t9);
        }
        dd[1] = Math.atan2(_t3 * sd[5] + _t5, java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the Euler angles in radians of this rigid transform for rotations about the Z, Y and X
     * axes, in that order (intrinsic rotations, each about the axes the previous ones turned: the
     * matrix product {@code Rz * Ry * Rx}, so a vector is rotated about the fixed X axis first,
     * then Y, then Z) and store the result in {@code dest}.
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
     * {@code double} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length; {@code epsilon} must
     * lie in {@code [0, 1)}.
     *
     * @param epsilon the gimbal-lock tolerance: the rotation counts as locked when the squared
     *        cosine of the middle angle is at most {@code epsilon} times the sum of the squares it
     *        is formed from (the first angle then carries the coupled rotation and the last is 0);
     *        the overload without it uses {@code 2^-100}
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesZYX(double epsilon, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesZYX_mulAdd(epsilon, dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t3 = -sd[3];
        double _t4 = sd[5] * sd[6];
        double _t5 = sd[4] * sd[6];
        double _t6 = java.lang.Math.fma(-sd[5], sd[5], 0.5);
        double _t7 = java.lang.Math.fma(sd[3], sd[4], _t4);
        double _t8 = java.lang.Math.fma(_t3, sd[4], _t4);
        double _t9 = java.lang.Math.fma(-sd[4], sd[4], _t6);
        double _t10 = java.lang.Math.fma(_t3, sd[3], _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 0.25 * epsilon) {
            dd[0] = 0.0;
            dd[2] = Math.atan2(_t8, _t10);
        } else {
            dd[0] = Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(sd[3], sd[5], _t5), _t9 * java.lang.Math.fma(-sd[4], sd[5], sd[3] * sd[6])), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
            dd[2] = Math.atan2(_t7, _t9);
        }
        dd[1] = Math.atan2(java.lang.Math.fma(_t3, sd[5], _t5), java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesZYX_mulAdd(double epsilon, @Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t3 = -sd[3];
        double _t4 = sd[5] * sd[6];
        double _t5 = sd[4] * sd[6];
        double _t6 = 0.5 - sd[5] * sd[5];
        double _t7 = sd[3] * sd[4] + _t4;
        double _t8 = _t3 * sd[4] + _t4;
        double _t9 = _t6 - sd[4] * sd[4];
        double _t10 = _t3 * sd[3] + _t6;
        double _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 0.25 * epsilon) {
            dd[0] = 0.0;
            dd[2] = Math.atan2(_t8, _t10);
        } else {
            dd[0] = Math.atan2(_t7 * (sd[3] * sd[5] + _t5) + _t9 * (sd[3] * sd[6] - sd[4] * sd[5]), _t7 * _t8 + _t10 * _t9);
            dd[2] = Math.atan2(_t7, _t9);
        }
        dd[1] = Math.atan2(_t3 * sd[5] + _t5, java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the rotation of this rigid transform and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat getRotation(@Mutated DoubleQuat dest) {
        if (COL_NARROW) return getRotation_narrow(dest);
        double[] sd = this.data;
        double[] dd = ((DoubleQuatImpl) dest).data;
        DoubleVector.fromArray(COL_SPECIES, sd, 3).intoArray(dd, 0);
        return dest;
    }

    /**
     * Get the translation of this rigid transform and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 getTranslation(@Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        return dest;
    }

    /**
     * Set this rigid transform to a rotation of {@code angle} radians about the axis {@code axis}.
     * <p>
     * Valid input: {@code axis} must have unit length.
     *
     * @param angle the angle in radians
     * @param axis the rotation axis
     * @return this
     */
    @Mutated public DoubleRigid makeRotationAxis(double angle, Double3R axis) {
        double[] axisData = ((Double3Impl) axis).data;
        double axisX = axisData[0];
        double axisY = axisData[1];
        double axisZ = axisData[2];
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return makeRotationX(axisX * angle);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return makeRotationY(axisY * angle);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return makeRotationZ(axisZ * angle);
        double[] dd = this.data;
        double _t0 = 0.5 * angle;
        double _t1 = Math.sinWithCos(_t0);
        dd[0] = 0.0;
        dd[1] = 0.0;
        dd[2] = 0.0;
        dd[3] = axisX * _t1;
        dd[4] = axisY * _t1;
        dd[5] = axisZ * _t1;
        dd[6] = Math.cosWithSin(_t0);
        return this;
    }

    /**
     * Set this rigid transform to a rotation of {@code angle} radians about the axis
     * ({@code axisX}, {@code axisY}, {@code axisZ}).
     * <p>
     * Valid input: {@code (axisX, axisY, axisZ)} must have unit length.
     *
     * @param angle the angle in radians
     * @param axisX the {@code x} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @param axisY the {@code y} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @param axisZ the {@code z} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @return this
     */
    @Mutated public DoubleRigid makeRotationAxis(double angle, double axisX, double axisY, double axisZ) {
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return makeRotationX(axisX * angle);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return makeRotationY(axisY * angle);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return makeRotationZ(axisZ * angle);
        double[] dd = this.data;
        double _t0 = 0.5 * angle;
        double _t1 = Math.sinWithCos(_t0);
        dd[0] = 0.0;
        dd[1] = 0.0;
        dd[2] = 0.0;
        dd[3] = axisX * _t1;
        dd[4] = axisY * _t1;
        dd[5] = axisZ * _t1;
        dd[6] = Math.cosWithSin(_t0);
        return this;
    }

    /**
     * Set this rigid transform to a rotation of {@code angle} radians about the X axis.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return this
     */
    @Mutated public DoubleRigid makeRotationX(double angle) {
        double[] dd = this.data;
        double _t0 = 0.5 * angle;
        dd[0] = 0.0;
        dd[1] = 0.0;
        dd[2] = 0.0;
        dd[3] = Math.sinWithCos(_t0);
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = Math.cosWithSin(_t0);
        return this;
    }

    /**
     * Set this rigid transform to a rotation of {@code angleX}, {@code angleY} and {@code angleZ}
     * radians about the X, Y and Z axes, in that order (intrinsic rotations, each about the axes
     * the previous ones turned: the matrix product {@code Rx * Ry * Rz}, so a vector is rotated
     * about the fixed Z axis first, then Y, then X).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @return this
     */
    @Mutated public DoubleRigid makeRotationXYZ(double angleX, double angleY, double angleZ) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeRotationXYZ_mulAdd(angleX, angleY, angleZ);
        double[] dd = this.data;
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleY;
        double _t2 = 0.5 * angleZ;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.cosWithSin(_t1);
        double _t5 = Math.cosWithSin(_t2);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t0);
        double _t8 = Math.sinWithCos(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t3 * _t6;
        double _t12 = _t7 * _t4;
        dd[0] = 0.0;
        dd[1] = 0.0;
        dd[2] = 0.0;
        dd[3] = java.lang.Math.fma(_t9, _t5, _t10 * _t8);
        dd[4] = java.lang.Math.fma(_t10, _t5, _t9 * -_t8);
        dd[5] = java.lang.Math.fma(_t11, _t5, _t12 * _t8);
        dd[6] = java.lang.Math.fma(_t12, _t5, _t11 * -_t8);
        return this;
    }

    /** {@code makeRotationXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid makeRotationXYZ_mulAdd(double angleX, double angleY, double angleZ) {
        double[] dd = this.data;
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleY;
        double _t2 = 0.5 * angleZ;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.cosWithSin(_t1);
        double _t5 = Math.cosWithSin(_t2);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t0);
        double _t8 = Math.sinWithCos(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t3 * _t6;
        double _t12 = _t7 * _t4;
        dd[0] = 0.0;
        dd[1] = 0.0;
        dd[2] = 0.0;
        dd[3] = _t9 * _t5 + _t10 * _t8;
        dd[4] = _t10 * _t5 - _t9 * _t8;
        dd[5] = _t11 * _t5 + _t12 * _t8;
        dd[6] = _t12 * _t5 - _t11 * _t8;
        return this;
    }

    /**
     * Set this rigid transform to a rotation of {@code angleX}, {@code angleZ} and {@code angleY}
     * radians about the X, Z and Y axes, in that order (intrinsic rotations, each about the axes
     * the previous ones turned: the matrix product {@code Rx * Rz * Ry}, so a vector is rotated
     * about the fixed Y axis first, then Z, then X).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @return this
     */
    @Mutated public DoubleRigid makeRotationXZY(double angleX, double angleZ, double angleY) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeRotationXZY_mulAdd(angleX, angleZ, angleY);
        double[] dd = this.data;
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleY;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.cosWithSin(_t1);
        double _t5 = Math.cosWithSin(_t2);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t0);
        double _t8 = Math.sinWithCos(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t7 * _t4;
        double _t12 = _t3 * _t6;
        dd[0] = 0.0;
        dd[1] = 0.0;
        dd[2] = 0.0;
        dd[3] = java.lang.Math.fma(_t9, _t5, -(_t10 * _t8));
        dd[4] = java.lang.Math.fma(_t11, _t8, -(_t12 * _t5));
        dd[5] = java.lang.Math.fma(_t9, _t8, _t10 * _t5);
        dd[6] = java.lang.Math.fma(_t12, _t8, _t11 * _t5);
        return this;
    }

    /** {@code makeRotationXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid makeRotationXZY_mulAdd(double angleX, double angleZ, double angleY) {
        double[] dd = this.data;
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleY;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.cosWithSin(_t1);
        double _t5 = Math.cosWithSin(_t2);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t0);
        double _t8 = Math.sinWithCos(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t7 * _t4;
        double _t12 = _t3 * _t6;
        dd[0] = 0.0;
        dd[1] = 0.0;
        dd[2] = 0.0;
        dd[3] = _t9 * _t5 - _t10 * _t8;
        dd[4] = _t11 * _t8 - _t12 * _t5;
        dd[5] = _t9 * _t8 + _t10 * _t5;
        dd[6] = _t12 * _t8 + _t11 * _t5;
        return this;
    }

    /**
     * Set this rigid transform to a rotation of {@code angle} radians about the Y axis.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return this
     */
    @Mutated public DoubleRigid makeRotationY(double angle) {
        if (COL_NARROW) return makeRotationY_narrow(angle);
        double[] dd = this.data;
        double _t0 = 0.5 * angle;
        VEC_2.intoArray(dd, 0);
        dd[4] = Math.sinWithCos(_t0);
        dd[5] = 0.0;
        dd[6] = Math.cosWithSin(_t0);
        return this;
    }

    /**
     * Set this rigid transform to a rotation of {@code angleY}, {@code angleX} and {@code angleZ}
     * radians about the Y, X and Z axes, in that order (intrinsic rotations, each about the axes
     * the previous ones turned: the matrix product {@code Ry * Rx * Rz}, so a vector is rotated
     * about the fixed Z axis first, then X, then Y).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @return this
     */
    @Mutated public DoubleRigid makeRotationYXZ(double angleY, double angleX, double angleZ) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeRotationYXZ_mulAdd(angleY, angleX, angleZ);
        double[] dd = this.data;
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleY;
        double _t2 = 0.5 * angleZ;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.cosWithSin(_t1);
        double _t5 = Math.cosWithSin(_t2);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t0);
        double _t8 = Math.sinWithCos(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t7 * _t4;
        double _t12 = _t3 * _t6;
        dd[0] = 0.0;
        dd[1] = 0.0;
        dd[2] = 0.0;
        dd[3] = java.lang.Math.fma(_t9, _t5, _t10 * _t8);
        dd[4] = java.lang.Math.fma(_t10, _t5, -(_t9 * _t8));
        dd[5] = java.lang.Math.fma(_t11, _t8, -(_t12 * _t5));
        dd[6] = java.lang.Math.fma(_t12, _t8, _t11 * _t5);
        return this;
    }

    /** {@code makeRotationYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid makeRotationYXZ_mulAdd(double angleY, double angleX, double angleZ) {
        double[] dd = this.data;
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleY;
        double _t2 = 0.5 * angleZ;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.cosWithSin(_t1);
        double _t5 = Math.cosWithSin(_t2);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t0);
        double _t8 = Math.sinWithCos(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t7 * _t4;
        double _t12 = _t3 * _t6;
        dd[0] = 0.0;
        dd[1] = 0.0;
        dd[2] = 0.0;
        dd[3] = _t9 * _t5 + _t10 * _t8;
        dd[4] = _t10 * _t5 - _t9 * _t8;
        dd[5] = _t11 * _t8 - _t12 * _t5;
        dd[6] = _t12 * _t8 + _t11 * _t5;
        return this;
    }

    /**
     * Set this rigid transform to a rotation of {@code angleY}, {@code angleZ} and {@code angleX}
     * radians about the Y, Z and X axes, in that order (intrinsic rotations, each about the axes
     * the previous ones turned: the matrix product {@code Ry * Rz * Rx}, so a vector is rotated
     * about the fixed X axis first, then Z, then Y).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleX the angle in radians to rotate about the X axis
     * @return this
     */
    @Mutated public DoubleRigid makeRotationYZX(double angleY, double angleZ, double angleX) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeRotationYZX_mulAdd(angleY, angleZ, angleX);
        double[] dd = this.data;
        double _t0 = 0.5 * angleY;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleX;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.sinWithCos(_t1);
        double _t5 = Math.cosWithSin(_t2);
        double _t6 = Math.cosWithSin(_t0);
        double _t7 = Math.cosWithSin(_t1);
        double _t8 = Math.sinWithCos(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t3 * _t7;
        double _t12 = _t4 * _t6;
        dd[0] = 0.0;
        dd[1] = 0.0;
        dd[2] = 0.0;
        dd[3] = java.lang.Math.fma(_t9, _t5, _t10 * _t8);
        dd[4] = java.lang.Math.fma(_t11, _t5, _t12 * _t8);
        dd[5] = java.lang.Math.fma(_t12, _t5, _t11 * -_t8);
        dd[6] = java.lang.Math.fma(_t10, _t5, _t9 * -_t8);
        return this;
    }

    /** {@code makeRotationYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid makeRotationYZX_mulAdd(double angleY, double angleZ, double angleX) {
        double[] dd = this.data;
        double _t0 = 0.5 * angleY;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleX;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.sinWithCos(_t1);
        double _t5 = Math.cosWithSin(_t2);
        double _t6 = Math.cosWithSin(_t0);
        double _t7 = Math.cosWithSin(_t1);
        double _t8 = Math.sinWithCos(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t3 * _t7;
        double _t12 = _t4 * _t6;
        dd[0] = 0.0;
        dd[1] = 0.0;
        dd[2] = 0.0;
        dd[3] = _t9 * _t5 + _t10 * _t8;
        dd[4] = _t11 * _t5 + _t12 * _t8;
        dd[5] = _t12 * _t5 - _t11 * _t8;
        dd[6] = _t10 * _t5 - _t9 * _t8;
        return this;
    }

    /**
     * Set this rigid transform to a rotation of {@code angle} radians about the Z axis.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return this
     */
    @Mutated public DoubleRigid makeRotationZ(double angle) {
        if (COL_NARROW) return makeRotationZ_narrow(angle);
        double[] dd = this.data;
        double _t0 = 0.5 * angle;
        VEC_2.intoArray(dd, 0);
        dd[4] = 0.0;
        dd[5] = Math.sinWithCos(_t0);
        dd[6] = Math.cosWithSin(_t0);
        return this;
    }

    /**
     * Set this rigid transform to a rotation of {@code angleZ}, {@code angleX} and {@code angleY}
     * radians about the Z, X and Y axes, in that order (intrinsic rotations, each about the axes
     * the previous ones turned: the matrix product {@code Rz * Rx * Ry}, so a vector is rotated
     * about the fixed Y axis first, then X, then Z).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @return this
     */
    @Mutated public DoubleRigid makeRotationZXY(double angleZ, double angleX, double angleY) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeRotationZXY_mulAdd(angleZ, angleX, angleY);
        double[] dd = this.data;
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleY;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.cosWithSin(_t1);
        double _t5 = Math.cosWithSin(_t2);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t0);
        double _t8 = Math.sinWithCos(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t3 * _t6;
        double _t12 = _t7 * _t4;
        dd[0] = 0.0;
        dd[1] = 0.0;
        dd[2] = 0.0;
        dd[3] = java.lang.Math.fma(_t9, _t5, _t10 * -_t8);
        dd[4] = java.lang.Math.fma(_t11, _t5, _t12 * _t8);
        dd[5] = java.lang.Math.fma(_t9, _t8, _t10 * _t5);
        dd[6] = java.lang.Math.fma(_t12, _t5, _t11 * -_t8);
        return this;
    }

    /** {@code makeRotationZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid makeRotationZXY_mulAdd(double angleZ, double angleX, double angleY) {
        double[] dd = this.data;
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleY;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.cosWithSin(_t1);
        double _t5 = Math.cosWithSin(_t2);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t0);
        double _t8 = Math.sinWithCos(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t3 * _t6;
        double _t12 = _t7 * _t4;
        dd[0] = 0.0;
        dd[1] = 0.0;
        dd[2] = 0.0;
        dd[3] = _t9 * _t5 - _t10 * _t8;
        dd[4] = _t11 * _t5 + _t12 * _t8;
        dd[5] = _t9 * _t8 + _t10 * _t5;
        dd[6] = _t12 * _t5 - _t11 * _t8;
        return this;
    }

    /**
     * Set this rigid transform to a rotation of {@code angleZ}, {@code angleY} and {@code angleX}
     * radians about the Z, Y and X axes, in that order (intrinsic rotations, each about the axes
     * the previous ones turned: the matrix product {@code Rz * Ry * Rx}, so a vector is rotated
     * about the fixed X axis first, then Y, then Z).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleX the angle in radians to rotate about the X axis
     * @return this
     */
    @Mutated public DoubleRigid makeRotationZYX(double angleZ, double angleY, double angleX) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeRotationZYX_mulAdd(angleZ, angleY, angleX);
        double[] dd = this.data;
        double _t0 = 0.5 * angleY;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleX;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.cosWithSin(_t1);
        double _t5 = Math.sinWithCos(_t2);
        double _t6 = Math.sinWithCos(_t0);
        double _t7 = Math.sinWithCos(_t1);
        double _t8 = Math.cosWithSin(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t6 * _t4;
        double _t12 = _t7 * _t3;
        dd[0] = 0.0;
        dd[1] = 0.0;
        dd[2] = 0.0;
        dd[3] = java.lang.Math.fma(_t9, _t5, -(_t10 * _t8));
        dd[4] = java.lang.Math.fma(_t11, _t8, _t12 * _t5);
        dd[5] = java.lang.Math.fma(_t12, _t8, -(_t11 * _t5));
        dd[6] = java.lang.Math.fma(_t10, _t5, _t9 * _t8);
        return this;
    }

    /** {@code makeRotationZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid makeRotationZYX_mulAdd(double angleZ, double angleY, double angleX) {
        double[] dd = this.data;
        double _t0 = 0.5 * angleY;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleX;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.cosWithSin(_t1);
        double _t5 = Math.sinWithCos(_t2);
        double _t6 = Math.sinWithCos(_t0);
        double _t7 = Math.sinWithCos(_t1);
        double _t8 = Math.cosWithSin(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t6 * _t4;
        double _t12 = _t7 * _t3;
        dd[0] = 0.0;
        dd[1] = 0.0;
        dd[2] = 0.0;
        dd[3] = _t9 * _t5 - _t10 * _t8;
        dd[4] = _t11 * _t8 + _t12 * _t5;
        dd[5] = _t12 * _t8 - _t11 * _t5;
        dd[6] = _t10 * _t5 + _t9 * _t8;
        return this;
    }

    /**
     * Apply the rotation represented by the quaternion {@code rotation} to this rigid transform and
     * store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this rigid transform and {@code R} is the
     * rotation. In {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: {@code rotation} must have unit length.
     *
     * @param rotation the rotation to apply
     * @param dest the destination
     * @return dest
     */
    public DoubleRigid rotate(DoubleQuatR rotation, @Mutated DoubleRigid dest) {
        double[] rotationData = ((DoubleQuatImpl) rotation).data;
        double rotationX = rotationData[0];
        double rotationY = rotationData[1];
        double rotationZ = rotationData[2];
        double rotationW = rotationData[3];
        if (!org.joml2.internal.FmaSwitch.ON) return rotate_mulAdd(rotationX, rotationY, rotationZ, rotationW, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(rotationX, _rd3, rotationW * _rd0) + java.lang.Math.fma(rotationZ, _rd1, -(rotationY * _rd2));
        dd[4] = java.lang.Math.fma(rotationX, _rd2, rotationW * _rd1) + java.lang.Math.fma(rotationY, _rd3, rotationZ * -_rd0);
        dd[5] = java.lang.Math.fma(rotationY, _rd0, rotationZ * _rd3) + java.lang.Math.fma(rotationW, _rd2, -(rotationX * _rd1));
        dd[6] = java.lang.Math.fma(rotationW, _rd3, rotationX * -_rd0) - java.lang.Math.fma(rotationY, _rd1, rotationZ * _rd2);
        return dest;
    }

    /**
     * Apply the rotation represented by the quaternion ({@code rotationX}, {@code rotationY},
     * {@code rotationZ}, {@code rotationW}) to this rigid transform and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this rigid transform and {@code R} is the
     * rotation. In {@code M * R * v}, {@code R} acts first.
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
    public DoubleRigid rotate(double rotationX, double rotationY, double rotationZ, double rotationW, @Mutated DoubleRigid dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotate_mulAdd(rotationX, rotationY, rotationZ, rotationW, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(rotationX, _rd3, rotationW * _rd0) + java.lang.Math.fma(rotationZ, _rd1, -(rotationY * _rd2));
        dd[4] = java.lang.Math.fma(rotationX, _rd2, rotationW * _rd1) + java.lang.Math.fma(rotationY, _rd3, rotationZ * -_rd0);
        dd[5] = java.lang.Math.fma(rotationY, _rd0, rotationZ * _rd3) + java.lang.Math.fma(rotationW, _rd2, -(rotationX * _rd1));
        dd[6] = java.lang.Math.fma(rotationW, _rd3, rotationX * -_rd0) - java.lang.Math.fma(rotationY, _rd1, rotationZ * _rd2);
        return dest;
    }

    /** {@code rotate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid rotate_mulAdd(double rotationX, double rotationY, double rotationZ, double rotationW, @Mutated DoubleRigid dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = rotationX * _rd3 + rotationW * _rd0 + (rotationZ * _rd1 - rotationY * _rd2);
        dd[4] = rotationX * _rd2 + rotationW * _rd1 + (rotationY * _rd3 - rotationZ * _rd0);
        dd[5] = rotationY * _rd0 + rotationZ * _rd3 + (rotationW * _rd2 - rotationX * _rd1);
        dd[6] = rotationW * _rd3 - rotationX * _rd0 - (rotationY * _rd1 + rotationZ * _rd2);
        return dest;
    }

    /**
     * Apply a rotation of {@code angle} radians about the axis {@code axis} to this rigid transform
     * and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this rigid transform and {@code R} is the
     * rotation. In {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: {@code axis} must have unit length.
     *
     * @param angle the angle in radians
     * @param axis the rotation axis
     * @param dest the destination
     * @return dest
     */
    public DoubleRigid rotateAxis(double angle, Double3R axis, @Mutated DoubleRigid dest) {
        double[] axisData = ((Double3Impl) axis).data;
        double axisX = axisData[0];
        double axisY = axisData[1];
        double axisZ = axisData[2];
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return rotateX(axisX * angle, dest);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return rotateY(axisY * angle, dest);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return rotateZ(axisZ * angle, dest);
        if (org.joml2.internal.FmaSwitch.ON) return rotateAxis_fma(angle, axisX, axisY, axisZ, dest);
        return rotateAxis_mulAdd(angle, axisX, axisY, axisZ, dest);
    }

    /**
     * Apply a rotation of {@code angle} radians about the axis ({@code axisX}, {@code axisY},
     * {@code axisZ}) to this rigid transform and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this rigid transform and {@code R} is the
     * rotation. In {@code M * R * v}, {@code R} acts first.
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
    public DoubleRigid rotateAxis(double angle, double axisX, double axisY, double axisZ, @Mutated DoubleRigid dest) {
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return rotateX(axisX * angle, dest);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return rotateY(axisY * angle, dest);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return rotateZ(axisZ * angle, dest);
        if (org.joml2.internal.FmaSwitch.ON) return rotateAxis_fma(angle, axisX, axisY, axisZ, dest);
        return rotateAxis_mulAdd(angle, axisX, axisY, axisZ, dest);
    }

    /** {@code rotateAxis} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid rotateAxis_fma(double angle, double axisX, double axisY, double axisZ, @Mutated DoubleRigid dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(_rd0, _t1, java.lang.Math.fma(axisX, _rd3, java.lang.Math.fma(axisZ, _rd1, -(axisY * _rd2))) * _t2);
        dd[4] = java.lang.Math.fma(_rd1, _t1, java.lang.Math.fma(axisY, _rd3, java.lang.Math.fma(axisX, _rd2, -(axisZ * _rd0))) * _t2);
        dd[5] = java.lang.Math.fma(_rd2, _t1, java.lang.Math.fma(axisZ, _rd3, java.lang.Math.fma(axisY, _rd0, -(axisX * _rd1))) * _t2);
        dd[6] = java.lang.Math.fma(_rd3, _t1, -java.lang.Math.fma(axisZ, _rd2, java.lang.Math.fma(axisX, _rd0, axisY * _rd1)) * _t2);
        return dest;
    }

    /** {@code rotateAxis} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid rotateAxis_mulAdd(double angle, double axisX, double axisY, double axisZ, @Mutated DoubleRigid dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = _rd0 * _t1 + (axisX * _rd3 + (axisZ * _rd1 - axisY * _rd2)) * _t2;
        dd[4] = _rd1 * _t1 + (axisY * _rd3 + (axisX * _rd2 - axisZ * _rd0)) * _t2;
        dd[5] = _rd2 * _t1 + (axisZ * _rd3 + (axisY * _rd0 - axisX * _rd1)) * _t2;
        dd[6] = _rd3 * _t1 - (axisZ * _rd2 + (axisX * _rd0 + axisY * _rd1)) * _t2;
        return dest;
    }

    /**
     * Apply a rotation of {@code angle} radians about the X axis to this rigid transform and store
     * the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this rigid transform and {@code R} is the
     * rotation. In {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @param dest the destination
     * @return dest
     */
    public DoubleRigid rotateX(double angle, @Mutated DoubleRigid dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double[] sd = this.data;
            double[] dd = ((DoubleRigidImpl) dest).data;
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            double _rd0 = sd[3];
            double _rd1 = sd[4];
            double _rd2 = sd[5];
            double _rd3 = sd[6];
            dd[0] = sd[0];
            dd[1] = sd[1];
            dd[2] = sd[2];
            dd[3] = java.lang.Math.fma(_rd0, _t1, _rd3 * _t2);
            dd[4] = java.lang.Math.fma(_rd1, _t1, _rd2 * _t2);
            dd[5] = java.lang.Math.fma(_rd2, _t1, -(_rd1 * _t2));
            dd[6] = java.lang.Math.fma(_rd3, _t1, -(_rd0 * _t2));
            return dest;
        } else {
            double[] sd = this.data;
            double[] dd = ((DoubleRigidImpl) dest).data;
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            double _rd0 = sd[3];
            double _rd1 = sd[4];
            double _rd2 = sd[5];
            double _rd3 = sd[6];
            dd[0] = sd[0];
            dd[1] = sd[1];
            dd[2] = sd[2];
            dd[3] = _rd0 * _t1 + _rd3 * _t2;
            dd[4] = _rd1 * _t1 + _rd2 * _t2;
            dd[5] = _rd2 * _t1 - _rd1 * _t2;
            dd[6] = _rd3 * _t1 - _rd0 * _t2;
            return dest;
        }
    }

    /**
     * Apply a rotation of {@code angleX}, {@code angleY} and {@code angleZ} radians about the X, Y
     * and Z axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rx * Ry * Rz}, so a vector is rotated about the fixed Z axis first,
     * then Y, then X), to this rigid transform and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this rigid transform and {@code R} is the
     * rotation. In {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param dest the destination
     * @return dest
     */
    public DoubleRigid rotateXYZ(double angleX, double angleY, double angleZ, @Mutated DoubleRigid dest) {
        if (org.joml2.internal.FmaSwitch.ON) return rotateXYZ_fma(angleX, angleY, angleZ, dest);
        return rotateXYZ_mulAdd(angleX, angleY, angleZ, dest);
    }

    /** {@code rotateXYZ} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid rotateXYZ_fma(double angleX, double angleY, double angleZ, @Mutated DoubleRigid dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleY;
        double _t2 = 0.5 * angleZ;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.sinWithCos(_t0);
        double _t5 = Math.cosWithSin(_t1);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.sinWithCos(_t2);
        double _t8 = Math.cosWithSin(_t2);
        double _t15 = java.lang.Math.fma(sd[4], _t3, sd[5] * _t4);
        double _t16 = java.lang.Math.fma(sd[3], _t3, sd[6] * _t4);
        double _t17 = java.lang.Math.fma(sd[6], _t3, -(sd[3] * _t4));
        double _t18 = java.lang.Math.fma(sd[5], _t3, -(sd[4] * _t4));
        double _t25 = java.lang.Math.fma(_t15, _t5, _t17 * _t6);
        double _t26 = java.lang.Math.fma(_t16, _t6, _t18 * _t5);
        double _t27 = java.lang.Math.fma(_t16, _t5, _t18 * -_t6);
        double _t28 = java.lang.Math.fma(_t17, _t5, _t15 * -_t6);
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(_t25, _t7, _t27 * _t8);
        dd[4] = java.lang.Math.fma(_t25, _t8, _t27 * -_t7);
        dd[5] = java.lang.Math.fma(_t26, _t8, _t28 * _t7);
        dd[6] = java.lang.Math.fma(_t28, _t8, _t26 * -_t7);
        return dest;
    }

    /** {@code rotateXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid rotateXYZ_mulAdd(double angleX, double angleY, double angleZ, @Mutated DoubleRigid dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleY;
        double _t2 = 0.5 * angleZ;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.sinWithCos(_t0);
        double _t5 = Math.cosWithSin(_t1);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.sinWithCos(_t2);
        double _t8 = Math.cosWithSin(_t2);
        double _t15 = sd[4] * _t3 + sd[5] * _t4;
        double _t16 = sd[3] * _t3 + sd[6] * _t4;
        double _t17 = sd[6] * _t3 - sd[3] * _t4;
        double _t18 = sd[5] * _t3 - sd[4] * _t4;
        double _t25 = _t15 * _t5 + _t17 * _t6;
        double _t26 = _t16 * _t6 + _t18 * _t5;
        double _t27 = _t16 * _t5 - _t18 * _t6;
        double _t28 = _t17 * _t5 - _t15 * _t6;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = _t25 * _t7 + _t27 * _t8;
        dd[4] = _t25 * _t8 - _t27 * _t7;
        dd[5] = _t26 * _t8 + _t28 * _t7;
        dd[6] = _t28 * _t8 - _t26 * _t7;
        return dest;
    }

    /**
     * Apply a rotation of {@code angleX}, {@code angleZ} and {@code angleY} radians about the X, Z
     * and Y axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rx * Rz * Ry}, so a vector is rotated about the fixed Y axis first,
     * then Z, then X), to this rigid transform and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this rigid transform and {@code R} is the
     * rotation. In {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @param dest the destination
     * @return dest
     */
    public DoubleRigid rotateXZY(double angleX, double angleZ, double angleY, @Mutated DoubleRigid dest) {
        if (org.joml2.internal.FmaSwitch.ON) return rotateXZY_fma(angleX, angleZ, angleY, dest);
        return rotateXZY_mulAdd(angleX, angleZ, angleY, dest);
    }

    /** {@code rotateXZY} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid rotateXZY_fma(double angleX, double angleZ, double angleY, @Mutated DoubleRigid dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleY;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.sinWithCos(_t0);
        double _t5 = Math.cosWithSin(_t1);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t2);
        double _t8 = Math.sinWithCos(_t2);
        double _t15 = java.lang.Math.fma(sd[3], _t3, sd[6] * _t4);
        double _t16 = java.lang.Math.fma(sd[4], _t3, sd[5] * _t4);
        double _t17 = java.lang.Math.fma(sd[5], _t3, -(sd[4] * _t4));
        double _t18 = java.lang.Math.fma(sd[6], _t3, -(sd[3] * _t4));
        double _t25 = java.lang.Math.fma(_t15, _t5, _t16 * _t6);
        double _t26 = java.lang.Math.fma(_t16, _t5, _t15 * -_t6);
        double _t27 = java.lang.Math.fma(_t17, _t5, _t18 * _t6);
        double _t28 = java.lang.Math.fma(_t18, _t5, _t17 * -_t6);
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(_t25, _t7, _t27 * -_t8);
        dd[4] = java.lang.Math.fma(_t26, _t7, _t28 * _t8);
        dd[5] = java.lang.Math.fma(_t25, _t8, _t27 * _t7);
        dd[6] = java.lang.Math.fma(_t28, _t7, _t26 * -_t8);
        return dest;
    }

    /** {@code rotateXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid rotateXZY_mulAdd(double angleX, double angleZ, double angleY, @Mutated DoubleRigid dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleY;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.sinWithCos(_t0);
        double _t5 = Math.cosWithSin(_t1);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t2);
        double _t8 = Math.sinWithCos(_t2);
        double _t15 = sd[3] * _t3 + sd[6] * _t4;
        double _t16 = sd[4] * _t3 + sd[5] * _t4;
        double _t17 = sd[5] * _t3 - sd[4] * _t4;
        double _t18 = sd[6] * _t3 - sd[3] * _t4;
        double _t25 = _t15 * _t5 + _t16 * _t6;
        double _t26 = _t16 * _t5 - _t15 * _t6;
        double _t27 = _t17 * _t5 + _t18 * _t6;
        double _t28 = _t18 * _t5 - _t17 * _t6;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = _t25 * _t7 - _t27 * _t8;
        dd[4] = _t26 * _t7 + _t28 * _t8;
        dd[5] = _t25 * _t8 + _t27 * _t7;
        dd[6] = _t28 * _t7 - _t26 * _t8;
        return dest;
    }

    /**
     * Apply a rotation of {@code angle} radians about the Y axis to this rigid transform and store
     * the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this rigid transform and {@code R} is the
     * rotation. In {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @param dest the destination
     * @return dest
     */
    public DoubleRigid rotateY(double angle, @Mutated DoubleRigid dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double[] sd = this.data;
            double[] dd = ((DoubleRigidImpl) dest).data;
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            double _rd0 = sd[3];
            double _rd1 = sd[4];
            double _rd2 = sd[5];
            double _rd3 = sd[6];
            dd[0] = sd[0];
            dd[1] = sd[1];
            dd[2] = sd[2];
            dd[3] = java.lang.Math.fma(_rd0, _t1, -(_rd2 * _t2));
            dd[4] = java.lang.Math.fma(_rd1, _t1, _rd3 * _t2);
            dd[5] = java.lang.Math.fma(_rd0, _t2, _rd2 * _t1);
            dd[6] = java.lang.Math.fma(_rd3, _t1, -(_rd1 * _t2));
            return dest;
        } else {
            double[] sd = this.data;
            double[] dd = ((DoubleRigidImpl) dest).data;
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            double _rd0 = sd[3];
            double _rd1 = sd[4];
            double _rd2 = sd[5];
            double _rd3 = sd[6];
            dd[0] = sd[0];
            dd[1] = sd[1];
            dd[2] = sd[2];
            dd[3] = _rd0 * _t1 - _rd2 * _t2;
            dd[4] = _rd1 * _t1 + _rd3 * _t2;
            dd[5] = _rd0 * _t2 + _rd2 * _t1;
            dd[6] = _rd3 * _t1 - _rd1 * _t2;
            return dest;
        }
    }

    /**
     * Apply a rotation of {@code angleY}, {@code angleX} and {@code angleZ} radians about the Y, X
     * and Z axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Ry * Rx * Rz}, so a vector is rotated about the fixed Z axis first,
     * then X, then Y), to this rigid transform and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this rigid transform and {@code R} is the
     * rotation. In {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param dest the destination
     * @return dest
     */
    public DoubleRigid rotateYXZ(double angleY, double angleX, double angleZ, @Mutated DoubleRigid dest) {
        if (org.joml2.internal.FmaSwitch.ON) return rotateYXZ_fma(angleY, angleX, angleZ, dest);
        return rotateYXZ_mulAdd(angleY, angleX, angleZ, dest);
    }

    /** {@code rotateYXZ} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid rotateYXZ_fma(double angleY, double angleX, double angleZ, @Mutated DoubleRigid dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _t0 = 0.5 * angleY;
        double _t1 = 0.5 * angleX;
        double _t2 = 0.5 * angleZ;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.cosWithSin(_t0);
        double _t5 = Math.sinWithCos(_t1);
        double _t6 = Math.cosWithSin(_t1);
        double _t7 = Math.sinWithCos(_t2);
        double _t8 = Math.cosWithSin(_t2);
        double _t15 = java.lang.Math.fma(sd[3], _t3, sd[5] * _t4);
        double _t16 = java.lang.Math.fma(sd[4], _t4, sd[6] * _t3);
        double _t17 = java.lang.Math.fma(sd[3], _t4, -(sd[5] * _t3));
        double _t18 = java.lang.Math.fma(sd[6], _t4, -(sd[4] * _t3));
        double _t25 = java.lang.Math.fma(_t15, _t5, _t16 * _t6);
        double _t26 = java.lang.Math.fma(_t15, _t6, _t16 * -_t5);
        double _t27 = java.lang.Math.fma(_t17, _t6, _t18 * _t5);
        double _t28 = java.lang.Math.fma(_t18, _t6, _t17 * -_t5);
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(_t25, _t7, _t27 * _t8);
        dd[4] = java.lang.Math.fma(_t25, _t8, _t27 * -_t7);
        dd[5] = java.lang.Math.fma(_t26, _t8, _t28 * _t7);
        dd[6] = java.lang.Math.fma(_t28, _t8, _t26 * -_t7);
        return dest;
    }

    /** {@code rotateYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid rotateYXZ_mulAdd(double angleY, double angleX, double angleZ, @Mutated DoubleRigid dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _t0 = 0.5 * angleY;
        double _t1 = 0.5 * angleX;
        double _t2 = 0.5 * angleZ;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.cosWithSin(_t0);
        double _t5 = Math.sinWithCos(_t1);
        double _t6 = Math.cosWithSin(_t1);
        double _t7 = Math.sinWithCos(_t2);
        double _t8 = Math.cosWithSin(_t2);
        double _t15 = sd[3] * _t3 + sd[5] * _t4;
        double _t16 = sd[4] * _t4 + sd[6] * _t3;
        double _t17 = sd[3] * _t4 - sd[5] * _t3;
        double _t18 = sd[6] * _t4 - sd[4] * _t3;
        double _t25 = _t15 * _t5 + _t16 * _t6;
        double _t26 = _t15 * _t6 - _t16 * _t5;
        double _t27 = _t17 * _t6 + _t18 * _t5;
        double _t28 = _t18 * _t6 - _t17 * _t5;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = _t25 * _t7 + _t27 * _t8;
        dd[4] = _t25 * _t8 - _t27 * _t7;
        dd[5] = _t26 * _t8 + _t28 * _t7;
        dd[6] = _t28 * _t8 - _t26 * _t7;
        return dest;
    }

    /**
     * Apply a rotation of {@code angleY}, {@code angleZ} and {@code angleX} radians about the Y, Z
     * and X axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Ry * Rz * Rx}, so a vector is rotated about the fixed X axis first,
     * then Z, then Y), to this rigid transform and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this rigid transform and {@code R} is the
     * rotation. In {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleX the angle in radians to rotate about the X axis
     * @param dest the destination
     * @return dest
     */
    public DoubleRigid rotateYZX(double angleY, double angleZ, double angleX, @Mutated DoubleRigid dest) {
        if (org.joml2.internal.FmaSwitch.ON) return rotateYZX_fma(angleY, angleZ, angleX, dest);
        return rotateYZX_mulAdd(angleY, angleZ, angleX, dest);
    }

    /** {@code rotateYZX} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid rotateYZX_fma(double angleY, double angleZ, double angleX, @Mutated DoubleRigid dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _t0 = 0.5 * angleY;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleX;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.sinWithCos(_t0);
        double _t5 = Math.sinWithCos(_t1);
        double _t6 = Math.cosWithSin(_t1);
        double _t7 = Math.cosWithSin(_t2);
        double _t8 = Math.sinWithCos(_t2);
        double _t15 = java.lang.Math.fma(sd[4], _t3, sd[6] * _t4);
        double _t16 = java.lang.Math.fma(sd[3], _t4, sd[5] * _t3);
        double _t17 = java.lang.Math.fma(sd[3], _t3, -(sd[5] * _t4));
        double _t18 = java.lang.Math.fma(sd[6], _t3, -(sd[4] * _t4));
        double _t25 = java.lang.Math.fma(_t15, _t5, _t17 * _t6);
        double _t26 = java.lang.Math.fma(_t16, _t6, _t18 * _t5);
        double _t27 = java.lang.Math.fma(_t18, _t6, _t16 * -_t5);
        double _t28 = java.lang.Math.fma(_t15, _t6, _t17 * -_t5);
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(_t25, _t7, _t27 * _t8);
        dd[4] = java.lang.Math.fma(_t26, _t8, _t28 * _t7);
        dd[5] = java.lang.Math.fma(_t26, _t7, _t28 * -_t8);
        dd[6] = java.lang.Math.fma(_t27, _t7, _t25 * -_t8);
        return dest;
    }

    /** {@code rotateYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid rotateYZX_mulAdd(double angleY, double angleZ, double angleX, @Mutated DoubleRigid dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _t0 = 0.5 * angleY;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleX;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.sinWithCos(_t0);
        double _t5 = Math.sinWithCos(_t1);
        double _t6 = Math.cosWithSin(_t1);
        double _t7 = Math.cosWithSin(_t2);
        double _t8 = Math.sinWithCos(_t2);
        double _t15 = sd[4] * _t3 + sd[6] * _t4;
        double _t16 = sd[3] * _t4 + sd[5] * _t3;
        double _t17 = sd[3] * _t3 - sd[5] * _t4;
        double _t18 = sd[6] * _t3 - sd[4] * _t4;
        double _t25 = _t15 * _t5 + _t17 * _t6;
        double _t26 = _t16 * _t6 + _t18 * _t5;
        double _t27 = _t18 * _t6 - _t16 * _t5;
        double _t28 = _t15 * _t6 - _t17 * _t5;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = _t25 * _t7 + _t27 * _t8;
        dd[4] = _t26 * _t8 + _t28 * _t7;
        dd[5] = _t26 * _t7 - _t28 * _t8;
        dd[6] = _t27 * _t7 - _t25 * _t8;
        return dest;
    }

    /**
     * Apply a rotation of {@code angle} radians about the Z axis to this rigid transform and store
     * the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this rigid transform and {@code R} is the
     * rotation. In {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @param dest the destination
     * @return dest
     */
    public DoubleRigid rotateZ(double angle, @Mutated DoubleRigid dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double[] sd = this.data;
            double[] dd = ((DoubleRigidImpl) dest).data;
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            double _rd0 = sd[3];
            double _rd1 = sd[4];
            double _rd2 = sd[5];
            double _rd3 = sd[6];
            dd[0] = sd[0];
            dd[1] = sd[1];
            dd[2] = sd[2];
            dd[3] = java.lang.Math.fma(_rd0, _t1, _rd1 * _t2);
            dd[4] = java.lang.Math.fma(_rd1, _t1, -(_rd0 * _t2));
            dd[5] = java.lang.Math.fma(_rd2, _t1, _rd3 * _t2);
            dd[6] = java.lang.Math.fma(_rd3, _t1, -(_rd2 * _t2));
            return dest;
        } else {
            double[] sd = this.data;
            double[] dd = ((DoubleRigidImpl) dest).data;
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            double _rd0 = sd[3];
            double _rd1 = sd[4];
            double _rd2 = sd[5];
            double _rd3 = sd[6];
            dd[0] = sd[0];
            dd[1] = sd[1];
            dd[2] = sd[2];
            dd[3] = _rd0 * _t1 + _rd1 * _t2;
            dd[4] = _rd1 * _t1 - _rd0 * _t2;
            dd[5] = _rd2 * _t1 + _rd3 * _t2;
            dd[6] = _rd3 * _t1 - _rd2 * _t2;
            return dest;
        }
    }

    /**
     * Apply a rotation of {@code angleZ}, {@code angleX} and {@code angleY} radians about the Z, X
     * and Y axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rz * Rx * Ry}, so a vector is rotated about the fixed Y axis first,
     * then X, then Z), to this rigid transform and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this rigid transform and {@code R} is the
     * rotation. In {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @param dest the destination
     * @return dest
     */
    public DoubleRigid rotateZXY(double angleZ, double angleX, double angleY, @Mutated DoubleRigid dest) {
        if (org.joml2.internal.FmaSwitch.ON) return rotateZXY_fma(angleZ, angleX, angleY, dest);
        return rotateZXY_mulAdd(angleZ, angleX, angleY, dest);
    }

    /** {@code rotateZXY} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid rotateZXY_fma(double angleZ, double angleX, double angleY, @Mutated DoubleRigid dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _t0 = 0.5 * angleZ;
        double _t1 = 0.5 * angleX;
        double _t2 = 0.5 * angleY;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.sinWithCos(_t0);
        double _t5 = Math.cosWithSin(_t1);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t2);
        double _t8 = Math.sinWithCos(_t2);
        double _t15 = java.lang.Math.fma(sd[3], _t3, sd[4] * _t4);
        double _t16 = java.lang.Math.fma(sd[5], _t3, sd[6] * _t4);
        double _t17 = java.lang.Math.fma(sd[6], _t3, -(sd[5] * _t4));
        double _t18 = java.lang.Math.fma(sd[4], _t3, -(sd[3] * _t4));
        double _t25 = java.lang.Math.fma(_t15, _t5, _t17 * _t6);
        double _t26 = java.lang.Math.fma(_t16, _t6, _t18 * _t5);
        double _t27 = java.lang.Math.fma(_t16, _t5, _t18 * -_t6);
        double _t28 = java.lang.Math.fma(_t17, _t5, _t15 * -_t6);
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(_t25, _t7, _t27 * -_t8);
        dd[4] = java.lang.Math.fma(_t26, _t7, _t28 * _t8);
        dd[5] = java.lang.Math.fma(_t25, _t8, _t27 * _t7);
        dd[6] = java.lang.Math.fma(_t28, _t7, _t26 * -_t8);
        return dest;
    }

    /** {@code rotateZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid rotateZXY_mulAdd(double angleZ, double angleX, double angleY, @Mutated DoubleRigid dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _t0 = 0.5 * angleZ;
        double _t1 = 0.5 * angleX;
        double _t2 = 0.5 * angleY;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.sinWithCos(_t0);
        double _t5 = Math.cosWithSin(_t1);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t2);
        double _t8 = Math.sinWithCos(_t2);
        double _t15 = sd[3] * _t3 + sd[4] * _t4;
        double _t16 = sd[5] * _t3 + sd[6] * _t4;
        double _t17 = sd[6] * _t3 - sd[5] * _t4;
        double _t18 = sd[4] * _t3 - sd[3] * _t4;
        double _t25 = _t15 * _t5 + _t17 * _t6;
        double _t26 = _t16 * _t6 + _t18 * _t5;
        double _t27 = _t16 * _t5 - _t18 * _t6;
        double _t28 = _t17 * _t5 - _t15 * _t6;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = _t25 * _t7 - _t27 * _t8;
        dd[4] = _t26 * _t7 + _t28 * _t8;
        dd[5] = _t25 * _t8 + _t27 * _t7;
        dd[6] = _t28 * _t7 - _t26 * _t8;
        return dest;
    }

    /**
     * Apply a rotation of {@code angleZ}, {@code angleY} and {@code angleX} radians about the Z, Y
     * and X axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rz * Ry * Rx}, so a vector is rotated about the fixed X axis first,
     * then Y, then Z), to this rigid transform and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this rigid transform and {@code R} is the
     * rotation. In {@code M * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleX the angle in radians to rotate about the X axis
     * @param dest the destination
     * @return dest
     */
    public DoubleRigid rotateZYX(double angleZ, double angleY, double angleX, @Mutated DoubleRigid dest) {
        if (org.joml2.internal.FmaSwitch.ON) return rotateZYX_fma(angleZ, angleY, angleX, dest);
        return rotateZYX_mulAdd(angleZ, angleY, angleX, dest);
    }

    /** {@code rotateZYX} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid rotateZYX_fma(double angleZ, double angleY, double angleX, @Mutated DoubleRigid dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _t0 = 0.5 * angleZ;
        double _t1 = 0.5 * angleY;
        double _t2 = 0.5 * angleX;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.sinWithCos(_t0);
        double _t5 = Math.cosWithSin(_t1);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t2);
        double _t8 = Math.sinWithCos(_t2);
        double _t15 = java.lang.Math.fma(sd[3], _t3, sd[4] * _t4);
        double _t16 = java.lang.Math.fma(sd[5], _t3, sd[6] * _t4);
        double _t17 = java.lang.Math.fma(sd[6], _t3, -(sd[5] * _t4));
        double _t18 = java.lang.Math.fma(sd[4], _t3, -(sd[3] * _t4));
        double _t25 = java.lang.Math.fma(_t15, _t6, _t16 * _t5);
        double _t26 = java.lang.Math.fma(_t15, _t5, _t16 * -_t6);
        double _t27 = java.lang.Math.fma(_t18, _t5, _t17 * _t6);
        double _t28 = java.lang.Math.fma(_t17, _t5, _t18 * -_t6);
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = java.lang.Math.fma(_t26, _t7, _t28 * _t8);
        dd[4] = java.lang.Math.fma(_t25, _t8, _t27 * _t7);
        dd[5] = java.lang.Math.fma(_t25, _t7, _t27 * -_t8);
        dd[6] = java.lang.Math.fma(_t28, _t7, _t26 * -_t8);
        return dest;
    }

    /** {@code rotateZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid rotateZYX_mulAdd(double angleZ, double angleY, double angleX, @Mutated DoubleRigid dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _t0 = 0.5 * angleZ;
        double _t1 = 0.5 * angleY;
        double _t2 = 0.5 * angleX;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.sinWithCos(_t0);
        double _t5 = Math.cosWithSin(_t1);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t2);
        double _t8 = Math.sinWithCos(_t2);
        double _t15 = sd[3] * _t3 + sd[4] * _t4;
        double _t16 = sd[5] * _t3 + sd[6] * _t4;
        double _t17 = sd[6] * _t3 - sd[5] * _t4;
        double _t18 = sd[4] * _t3 - sd[3] * _t4;
        double _t25 = _t15 * _t6 + _t16 * _t5;
        double _t26 = _t15 * _t5 - _t16 * _t6;
        double _t27 = _t18 * _t5 + _t17 * _t6;
        double _t28 = _t17 * _t5 - _t18 * _t6;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = _t26 * _t7 + _t28 * _t8;
        dd[4] = _t25 * _t8 + _t27 * _t7;
        dd[5] = _t25 * _t7 - _t27 * _t8;
        dd[6] = _t28 * _t7 - _t26 * _t8;
        return dest;
    }

    /**
     * Apply a translation by {@code translation} to this rigid transform and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code M * T}, where {@code M} is this rigid transform and {@code T} is the
     * translation. In {@code M * T * v}, {@code T} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param translation the translation offsets
     * @param dest the destination
     * @return dest
     */
    public DoubleRigid translate(Double3R translation, @Mutated DoubleRigid dest) {
        double[] translationData = ((Double3Impl) translation).data;
        if (COL_NARROW) return translate_narrow(translation, dest);
        double translationX = translationData[0];
        double translationY = translationData[1];
        double translationZ = translationData[2];
        if (!org.joml2.internal.FmaSwitch.ON) return translate_mulAdd(translationX, translationY, translationZ, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _t9 = 2.0 * java.lang.Math.fma(sd[3], translationY, -(sd[4] * translationX));
        double _t10 = 2.0 * java.lang.Math.fma(sd[5], translationX, -(sd[3] * translationZ));
        double _t11 = 2.0 * java.lang.Math.fma(sd[4], translationZ, -(sd[5] * translationY));
        dd[0] = java.lang.Math.fma(sd[4], _t9, java.lang.Math.fma(-sd[5], _t10, java.lang.Math.fma(sd[6], _t11, sd[0] + translationX)));
        dd[1] = java.lang.Math.fma(sd[5], _t11, java.lang.Math.fma(-sd[3], _t9, java.lang.Math.fma(sd[6], _t10, sd[1] + translationY)));
        dd[2] = java.lang.Math.fma(sd[3], _t10, java.lang.Math.fma(-sd[4], _t11, java.lang.Math.fma(sd[6], _t9, sd[2] + translationZ)));
        DoubleVector.fromArray(COL_SPECIES, sd, 3).intoArray(dd, 3);
        return dest;
    }

    /**
     * Apply a translation by ({@code translationX}, {@code translationY}, {@code translationZ}) to
     * this rigid transform and store the result in {@code dest}.
     * <p>
     * The result is {@code M * T}, where {@code M} is this rigid transform and {@code T} is the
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
    public DoubleRigid translate(double translationX, double translationY, double translationZ, @Mutated DoubleRigid dest) {
        if (COL_NARROW) return translate_narrow(translationX, translationY, translationZ, dest);
        if (!org.joml2.internal.FmaSwitch.ON) return translate_mulAdd(translationX, translationY, translationZ, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _t9 = 2.0 * java.lang.Math.fma(sd[3], translationY, -(sd[4] * translationX));
        double _t10 = 2.0 * java.lang.Math.fma(sd[5], translationX, -(sd[3] * translationZ));
        double _t11 = 2.0 * java.lang.Math.fma(sd[4], translationZ, -(sd[5] * translationY));
        dd[0] = java.lang.Math.fma(sd[4], _t9, java.lang.Math.fma(-sd[5], _t10, java.lang.Math.fma(sd[6], _t11, sd[0] + translationX)));
        dd[1] = java.lang.Math.fma(sd[5], _t11, java.lang.Math.fma(-sd[3], _t9, java.lang.Math.fma(sd[6], _t10, sd[1] + translationY)));
        dd[2] = java.lang.Math.fma(sd[3], _t10, java.lang.Math.fma(-sd[4], _t11, java.lang.Math.fma(sd[6], _t9, sd[2] + translationZ)));
        DoubleVector.fromArray(COL_SPECIES, sd, 3).intoArray(dd, 3);
        return dest;
    }

    /** {@code translate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid translate_mulAdd(double translationX, double translationY, double translationZ, @Mutated DoubleRigid dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _t9 = 2.0 * (sd[3] * translationY - sd[4] * translationX);
        double _t10 = 2.0 * (sd[5] * translationX - sd[3] * translationZ);
        double _t11 = 2.0 * (sd[4] * translationZ - sd[5] * translationY);
        dd[0] = sd[4] * _t9 + (sd[6] * _t11 + (sd[0] + translationX) - sd[5] * _t10);
        dd[1] = sd[5] * _t11 + (sd[6] * _t10 + (sd[1] + translationY) - sd[3] * _t9);
        dd[2] = sd[3] * _t10 + (sd[6] * _t9 + (sd[2] + translationZ) - sd[4] * _t11);
        DoubleVector.fromArray(COL_SPECIES, sd, 3).intoArray(dd, 3);
        return dest;
    }

    /**
     * Transform {@code v} by this rigid transform and store the result in {@code dest}.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length.
     *
     * @param v the vector to transform
     * @param dest the destination
     * @return dest
     */
    public Double3 transform(Double3R v, @Mutated Double3 dest) {
        double[] vData = ((Double3Impl) v).data;
        double vX = vData[0];
        double vY = vData[1];
        double vZ = vData[2];
        if (!org.joml2.internal.FmaSwitch.ON) return transform_mulAdd(vX, vY, vZ, dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t9 = 2.0 * java.lang.Math.fma(sd[3], vY, -(sd[4] * vX));
        double _t10 = 2.0 * java.lang.Math.fma(sd[5], vX, -(sd[3] * vZ));
        double _t11 = 2.0 * java.lang.Math.fma(sd[4], vZ, -(sd[5] * vY));
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(_rd1, _t9, java.lang.Math.fma(-_rd2, _t10, java.lang.Math.fma(_rd3, _t11, sd[0] + vX)));
        dd[1] = java.lang.Math.fma(_rd2, _t11, java.lang.Math.fma(-_rd0, _t9, java.lang.Math.fma(_rd3, _t10, sd[1] + vY)));
        dd[2] = java.lang.Math.fma(_rd0, _t10, java.lang.Math.fma(-_rd1, _t11, java.lang.Math.fma(_rd3, _t9, sd[2] + vZ)));
        return dest;
    }

    /**
     * Transform ({@code vX}, {@code vY}, {@code vZ}) by this rigid transform and store the result
     * in {@code dest}.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ)}
     * @param dest the destination
     * @return dest
     */
    public Double3 transform(double vX, double vY, double vZ, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return transform_mulAdd(vX, vY, vZ, dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t9 = 2.0 * java.lang.Math.fma(sd[3], vY, -(sd[4] * vX));
        double _t10 = 2.0 * java.lang.Math.fma(sd[5], vX, -(sd[3] * vZ));
        double _t11 = 2.0 * java.lang.Math.fma(sd[4], vZ, -(sd[5] * vY));
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(_rd1, _t9, java.lang.Math.fma(-_rd2, _t10, java.lang.Math.fma(_rd3, _t11, sd[0] + vX)));
        dd[1] = java.lang.Math.fma(_rd2, _t11, java.lang.Math.fma(-_rd0, _t9, java.lang.Math.fma(_rd3, _t10, sd[1] + vY)));
        dd[2] = java.lang.Math.fma(_rd0, _t10, java.lang.Math.fma(-_rd1, _t11, java.lang.Math.fma(_rd3, _t9, sd[2] + vZ)));
        return dest;
    }

    /** {@code transform} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 transform_mulAdd(double vX, double vY, double vZ, @Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t9 = 2.0 * (sd[3] * vY - sd[4] * vX);
        double _t10 = 2.0 * (sd[5] * vX - sd[3] * vZ);
        double _t11 = 2.0 * (sd[4] * vZ - sd[5] * vY);
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = _rd1 * _t9 + (_rd3 * _t11 + (sd[0] + vX) - _rd2 * _t10);
        dd[1] = _rd2 * _t11 + (_rd3 * _t10 + (sd[1] + vY) - _rd0 * _t9);
        dd[2] = _rd0 * _t10 + (_rd3 * _t9 + (sd[2] + vZ) - _rd1 * _t11);
        return dest;
    }

    /**
     * Transform the direction by the rotation part of this rigid transform, ignoring the
     * translation, and store the result in {@code dest}.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length.
     *
     * @param v the direction to transform
     * @param dest the destination
     * @return dest
     */
    public Double3 transformDirection(Double3R v, @Mutated Double3 dest) {
        double[] vData = ((Double3Impl) v).data;
        double vX = vData[0];
        double vY = vData[1];
        double vZ = vData[2];
        if (!org.joml2.internal.FmaSwitch.ON) return transformDirection_mulAdd(vX, vY, vZ, dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t9 = 2.0 * java.lang.Math.fma(sd[3], vY, -(sd[4] * vX));
        double _t10 = 2.0 * java.lang.Math.fma(sd[5], vX, -(sd[3] * vZ));
        double _t11 = 2.0 * java.lang.Math.fma(sd[4], vZ, -(sd[5] * vY));
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(_rd1, _t9, java.lang.Math.fma(-_rd2, _t10, java.lang.Math.fma(_rd3, _t11, vX)));
        dd[1] = java.lang.Math.fma(_rd2, _t11, java.lang.Math.fma(-_rd0, _t9, java.lang.Math.fma(_rd3, _t10, vY)));
        dd[2] = java.lang.Math.fma(_rd0, _t10, java.lang.Math.fma(-_rd1, _t11, java.lang.Math.fma(_rd3, _t9, vZ)));
        return dest;
    }

    /**
     * Transform the direction by the rotation part of this rigid transform, ignoring the
     * translation, and store the result in {@code dest}.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ)}
     * @param dest the destination
     * @return dest
     */
    public Double3 transformDirection(double vX, double vY, double vZ, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return transformDirection_mulAdd(vX, vY, vZ, dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t9 = 2.0 * java.lang.Math.fma(sd[3], vY, -(sd[4] * vX));
        double _t10 = 2.0 * java.lang.Math.fma(sd[5], vX, -(sd[3] * vZ));
        double _t11 = 2.0 * java.lang.Math.fma(sd[4], vZ, -(sd[5] * vY));
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(_rd1, _t9, java.lang.Math.fma(-_rd2, _t10, java.lang.Math.fma(_rd3, _t11, vX)));
        dd[1] = java.lang.Math.fma(_rd2, _t11, java.lang.Math.fma(-_rd0, _t9, java.lang.Math.fma(_rd3, _t10, vY)));
        dd[2] = java.lang.Math.fma(_rd0, _t10, java.lang.Math.fma(-_rd1, _t11, java.lang.Math.fma(_rd3, _t9, vZ)));
        return dest;
    }

    /** {@code transformDirection} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 transformDirection_mulAdd(double vX, double vY, double vZ, @Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t9 = 2.0 * (sd[3] * vY - sd[4] * vX);
        double _t10 = 2.0 * (sd[5] * vX - sd[3] * vZ);
        double _t11 = 2.0 * (sd[4] * vZ - sd[5] * vY);
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = _rd1 * _t9 + (_rd3 * _t11 + vX - _rd2 * _t10);
        dd[1] = _rd2 * _t11 + (_rd3 * _t10 + vY - _rd0 * _t9);
        dd[2] = _rd0 * _t10 + (_rd3 * _t9 + vZ - _rd1 * _t11);
        return dest;
    }

    /**
     * Transform the given direction by the inverse of this rigid transform's rotation (world to
     * local), ignoring the translation, without materializing {@code invert()}, and store the
     * result in {@code dest}.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length.
     *
     * @param v the direction to transform
     * @param dest the destination
     * @return dest
     */
    public Double3 transformDirectionInverse(Double3R v, @Mutated Double3 dest) {
        double[] vData = ((Double3Impl) v).data;
        double vX = vData[0];
        double vY = vData[1];
        double vZ = vData[2];
        if (!org.joml2.internal.FmaSwitch.ON) return transformDirectionInverse_mulAdd(vX, vY, vZ, dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t9 = 2.0 * java.lang.Math.fma(sd[3], vZ, -(sd[5] * vX));
        double _t10 = 2.0 * java.lang.Math.fma(sd[4], vX, -(sd[3] * vY));
        double _t11 = 2.0 * java.lang.Math.fma(sd[5], vY, -(sd[4] * vZ));
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(_rd2, _t9, java.lang.Math.fma(-_rd1, _t10, java.lang.Math.fma(_rd3, _t11, vX)));
        dd[1] = java.lang.Math.fma(_rd0, _t10, java.lang.Math.fma(-_rd2, _t11, java.lang.Math.fma(_rd3, _t9, vY)));
        dd[2] = java.lang.Math.fma(_rd1, _t11, java.lang.Math.fma(-_rd0, _t9, java.lang.Math.fma(_rd3, _t10, vZ)));
        return dest;
    }

    /**
     * Transform the given direction by the inverse of this rigid transform's rotation (world to
     * local), ignoring the translation, without materializing {@code invert()}, and store the
     * result in {@code dest}.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ)}
     * @param dest the destination
     * @return dest
     */
    public Double3 transformDirectionInverse(double vX, double vY, double vZ, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return transformDirectionInverse_mulAdd(vX, vY, vZ, dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t9 = 2.0 * java.lang.Math.fma(sd[3], vZ, -(sd[5] * vX));
        double _t10 = 2.0 * java.lang.Math.fma(sd[4], vX, -(sd[3] * vY));
        double _t11 = 2.0 * java.lang.Math.fma(sd[5], vY, -(sd[4] * vZ));
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(_rd2, _t9, java.lang.Math.fma(-_rd1, _t10, java.lang.Math.fma(_rd3, _t11, vX)));
        dd[1] = java.lang.Math.fma(_rd0, _t10, java.lang.Math.fma(-_rd2, _t11, java.lang.Math.fma(_rd3, _t9, vY)));
        dd[2] = java.lang.Math.fma(_rd1, _t11, java.lang.Math.fma(-_rd0, _t9, java.lang.Math.fma(_rd3, _t10, vZ)));
        return dest;
    }

    /** {@code transformDirectionInverse} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 transformDirectionInverse_mulAdd(double vX, double vY, double vZ, @Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t9 = 2.0 * (sd[3] * vZ - sd[5] * vX);
        double _t10 = 2.0 * (sd[4] * vX - sd[3] * vY);
        double _t11 = 2.0 * (sd[5] * vY - sd[4] * vZ);
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = _rd2 * _t9 + (_rd3 * _t11 + vX - _rd1 * _t10);
        dd[1] = _rd0 * _t10 + (_rd3 * _t9 + vY - _rd2 * _t11);
        dd[2] = _rd1 * _t11 + (_rd3 * _t10 + vZ - _rd0 * _t9);
        return dest;
    }

    /**
     * Transform {@code p} by the inverse of this rigid transform and store the result in
     * {@code dest}.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length.
     *
     * @param p the position to transform
     * @param dest the destination
     * @return dest
     */
    public Double3 transformInverse(Double3R p, @Mutated Double3 dest) {
        double[] pData = ((Double3Impl) p).data;
        double pX = pData[0];
        double pY = pData[1];
        double pZ = pData[2];
        if (!org.joml2.internal.FmaSwitch.ON) return transformInverse_mulAdd(pX, pY, pZ, dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t0 = pZ - sd[2];
        double _t1 = pX - sd[0];
        double _t2 = pY - sd[1];
        double _t12 = 2.0 * java.lang.Math.fma(sd[3], _t0, -(sd[5] * _t1));
        double _t13 = 2.0 * java.lang.Math.fma(sd[4], _t1, -(sd[3] * _t2));
        double _t14 = 2.0 * java.lang.Math.fma(sd[5], _t2, -(sd[4] * _t0));
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(_rd2, _t12, java.lang.Math.fma(-_rd1, _t13, java.lang.Math.fma(_rd3, _t14, _t1)));
        dd[1] = java.lang.Math.fma(_rd0, _t13, java.lang.Math.fma(-_rd2, _t14, java.lang.Math.fma(_rd3, _t12, _t2)));
        dd[2] = java.lang.Math.fma(_rd1, _t14, java.lang.Math.fma(-_rd0, _t12, java.lang.Math.fma(_rd3, _t13, _t0)));
        return dest;
    }

    /**
     * Transform ({@code pX}, {@code pY}, {@code pZ}) by the inverse of this rigid transform and
     * store the result in {@code dest}.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length.
     *
     * @param pX the {@code x} component of the vector {@code (pX, pY, pZ)}
     * @param pY the {@code y} component of the vector {@code (pX, pY, pZ)}
     * @param pZ the {@code z} component of the vector {@code (pX, pY, pZ)}
     * @param dest the destination
     * @return dest
     */
    public Double3 transformInverse(double pX, double pY, double pZ, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return transformInverse_mulAdd(pX, pY, pZ, dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t0 = pZ - sd[2];
        double _t1 = pX - sd[0];
        double _t2 = pY - sd[1];
        double _t12 = 2.0 * java.lang.Math.fma(sd[3], _t0, -(sd[5] * _t1));
        double _t13 = 2.0 * java.lang.Math.fma(sd[4], _t1, -(sd[3] * _t2));
        double _t14 = 2.0 * java.lang.Math.fma(sd[5], _t2, -(sd[4] * _t0));
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(_rd2, _t12, java.lang.Math.fma(-_rd1, _t13, java.lang.Math.fma(_rd3, _t14, _t1)));
        dd[1] = java.lang.Math.fma(_rd0, _t13, java.lang.Math.fma(-_rd2, _t14, java.lang.Math.fma(_rd3, _t12, _t2)));
        dd[2] = java.lang.Math.fma(_rd1, _t14, java.lang.Math.fma(-_rd0, _t12, java.lang.Math.fma(_rd3, _t13, _t0)));
        return dest;
    }

    /** {@code transformInverse} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 transformInverse_mulAdd(double pX, double pY, double pZ, @Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t0 = pZ - sd[2];
        double _t1 = pX - sd[0];
        double _t2 = pY - sd[1];
        double _t12 = 2.0 * (sd[3] * _t0 - sd[5] * _t1);
        double _t13 = 2.0 * (sd[4] * _t1 - sd[3] * _t2);
        double _t14 = 2.0 * (sd[5] * _t2 - sd[4] * _t0);
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = _rd2 * _t12 + (_rd3 * _t14 + _t1 - _rd1 * _t13);
        dd[1] = _rd0 * _t13 + (_rd3 * _t12 + _t2 - _rd2 * _t14);
        dd[2] = _rd1 * _t14 + (_rd3 * _t13 + _t0 - _rd0 * _t12);
        return dest;
    }

    /**
     * Transform the position by this rigid transform, treating it as a point with an implicit
     * {@code w = 1}, and store the result in {@code dest}.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length.
     *
     * @param v the position to transform
     * @param dest the destination
     * @return dest
     */
    public Double3 transformPosition(Double3R v, @Mutated Double3 dest) {
        return transform(v, dest);
    }

    /**
     * Transform the position by this rigid transform, treating it as a point with an implicit
     * {@code w = 1}, and store the result in {@code dest}.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ)}
     * @param dest the destination
     * @return dest
     */
    public Double3 transformPosition(double vX, double vY, double vZ, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return transform_mulAdd(vX, vY, vZ, dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t9 = 2.0 * java.lang.Math.fma(sd[3], vY, -(sd[4] * vX));
        double _t10 = 2.0 * java.lang.Math.fma(sd[5], vX, -(sd[3] * vZ));
        double _t11 = 2.0 * java.lang.Math.fma(sd[4], vZ, -(sd[5] * vY));
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(_rd1, _t9, java.lang.Math.fma(-_rd2, _t10, java.lang.Math.fma(_rd3, _t11, sd[0] + vX)));
        dd[1] = java.lang.Math.fma(_rd2, _t11, java.lang.Math.fma(-_rd0, _t9, java.lang.Math.fma(_rd3, _t10, sd[1] + vY)));
        dd[2] = java.lang.Math.fma(_rd0, _t10, java.lang.Math.fma(-_rd1, _t11, java.lang.Math.fma(_rd3, _t9, sd[2] + vZ)));
        return dest;
    }

    /**
     * Transform the given position by the inverse of this rigid transform (world to local), without
     * materializing {@code invert()}, and store the result in {@code dest}.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length.
     *
     * @param p the position to transform
     * @param dest the destination
     * @return dest
     */
    public Double3 transformPositionInverse(Double3R p, @Mutated Double3 dest) {
        return transformInverse(p, dest);
    }

    /**
     * Transform the given position by the inverse of this rigid transform (world to local), without
     * materializing {@code invert()}, and store the result in {@code dest}.
     * <p>
     * Valid input: the rotation of this rigid transform must have unit length.
     *
     * @param pX the {@code x} component of the vector {@code (pX, pY, pZ)}
     * @param pY the {@code y} component of the vector {@code (pX, pY, pZ)}
     * @param pZ the {@code z} component of the vector {@code (pX, pY, pZ)}
     * @param dest the destination
     * @return dest
     */
    public Double3 transformPositionInverse(double pX, double pY, double pZ, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return transformInverse_mulAdd(pX, pY, pZ, dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t0 = pZ - sd[2];
        double _t1 = pX - sd[0];
        double _t2 = pY - sd[1];
        double _t12 = 2.0 * java.lang.Math.fma(sd[3], _t0, -(sd[5] * _t1));
        double _t13 = 2.0 * java.lang.Math.fma(sd[4], _t1, -(sd[3] * _t2));
        double _t14 = 2.0 * java.lang.Math.fma(sd[5], _t2, -(sd[4] * _t0));
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(_rd2, _t12, java.lang.Math.fma(-_rd1, _t13, java.lang.Math.fma(_rd3, _t14, _t1)));
        dd[1] = java.lang.Math.fma(_rd0, _t13, java.lang.Math.fma(-_rd2, _t14, java.lang.Math.fma(_rd3, _t12, _t2)));
        dd[2] = java.lang.Math.fma(_rd1, _t14, java.lang.Math.fma(-_rd0, _t12, java.lang.Math.fma(_rd3, _t13, _t0)));
        return dest;
    }

    public double tX() { return data[0]; }
    public double tY() { return data[1]; }
    public double tZ() { return data[2]; }
    public double rX() { return data[3]; }
    public double rY() { return data[4]; }
    public double rZ() { return data[5]; }
    public double rW() { return data[6]; }

    @Override public String toString() {
        return "DoubleRigid(" + this.data[0] + ", " + this.data[1] + ", " + this.data[2] + ", " + this.data[3] + ", " + this.data[4] + ", " + this.data[5] + ", " + this.data[6] + ")";
    }

    @Override public boolean equals(@org.jspecify.annotations.Nullable Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof DoubleRigidImpl)) return false;
        DoubleRigidImpl o = (DoubleRigidImpl) obj;
        return java.util.Arrays.equals(data, o.data);
    }

    @Override public int hashCode() {
        return java.util.Arrays.hashCode(data);
    }

    @Override public boolean isFinite() {
        return Double.isFinite(data[0])
            && Double.isFinite(data[1])
            && Double.isFinite(data[2])
            && Double.isFinite(data[3])
            && Double.isFinite(data[4])
            && Double.isFinite(data[5])
            && Double.isFinite(data[6]);
    }

    @Override public boolean isNaN() {
        return Double.isNaN(data[0])
            || Double.isNaN(data[1])
            || Double.isNaN(data[2])
            || Double.isNaN(data[3])
            || Double.isNaN(data[4])
            || Double.isNaN(data[5])
            || Double.isNaN(data[6]);
    }

    @Override public boolean equalsEpsilon(DoubleRigidR other, double epsilon) {
        double[] otherData = ((DoubleRigidImpl) other).data;
        double[] sd = this.data;
        return java.lang.Math.abs(sd[0] - otherData[0]) <= epsilon
            && java.lang.Math.abs(sd[1] - otherData[1]) <= epsilon
            && java.lang.Math.abs(sd[2] - otherData[2]) <= epsilon
            && java.lang.Math.abs(sd[3] - otherData[3]) <= epsilon
            && java.lang.Math.abs(sd[4] - otherData[4]) <= epsilon
            && java.lang.Math.abs(sd[5] - otherData[5]) <= epsilon
            && java.lang.Math.abs(sd[6] - otherData[6]) <= epsilon;
    }

    public double[] store(@Mutated double[] dest, int offset) {
        dest[offset] = this.data[0];
        dest[offset + 1] = this.data[1];
        dest[offset + 2] = this.data[2];
        dest[offset + 3] = this.data[3];
        dest[offset + 4] = this.data[4];
        dest[offset + 5] = this.data[5];
        dest[offset + 6] = this.data[6];
        return dest;
    }

    @Mutated public DoubleRigid load(double[] src, int offset) {
        this.data[0] = src[offset];
        this.data[1] = src[offset + 1];
        this.data[2] = src[offset + 2];
        this.data[3] = src[offset + 3];
        this.data[4] = src[offset + 4];
        this.data[5] = src[offset + 5];
        this.data[6] = src[offset + 6];
        return this;
    }

    public DoubleBuffer store(@Mutated DoubleBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, buf.position(), buf);
    }

    public DoubleBuffer storeAbsolute(int index, @Mutated DoubleBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, index, buf);
    }

    public DoubleBuffer storeRelative(@Mutated DoubleBuffer buf) {
        if (buf.remaining() < 7) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeAbsolute(this, pos, buf);
        buf.position(pos + 7);
        return buf;
    }

    @Mutated public DoubleRigid load(DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(this, buf.position(), buf);
    }

    @Mutated public DoubleRigid loadAbsolute(int index, DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(this, index, buf);
    }

    @Mutated public DoubleRigid loadRelative(DoubleBuffer buf) {
        if (buf.remaining() < 7) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadAbsolute(this, pos, buf);
        buf.position(pos + 7);
        return this;
    }

    public ByteBuffer store(@Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, buf.position(), buf);
    }

    public ByteBuffer storeAbsolute(int index, @Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, index, buf);
    }

    public ByteBuffer storeRelative(@Mutated ByteBuffer buf) {
        if (buf.remaining() < 56) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeAbsolute(this, pos, buf);
        buf.position(pos + 56);
        return buf;
    }

    @Mutated public DoubleRigid load(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(this, buf.position(), buf);
    }

    @Mutated public DoubleRigid loadAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(this, index, buf);
    }

    @Mutated public DoubleRigid loadRelative(ByteBuffer buf) {
        if (buf.remaining() < 56) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadAbsolute(this, pos, buf);
        buf.position(pos + 56);
        return this;
    }

    public DoubleRigid storeUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeUnsafe(this, address);
    }

    @Mutated public DoubleRigid loadUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadUnsafe(this, address);
    }

    public MemorySegment store(@Mutated MemorySegment dest) { return StoreLoad.SEG_OPS.store(this, 0L, dest); }

    public MemorySegment store(long offset, @Mutated MemorySegment dest) {
        return StoreLoad.SEG_OPS.store(this, offset, dest);
    }

    @Mutated public DoubleRigid load(MemorySegment src) { return StoreLoad.SEG_OPS.load(this, 0L, src); }

    @Mutated public DoubleRigid load(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.load(this, offset, src);
    }

    public float[] store(@Mutated float[] dest, int offset) {
        dest[offset] = (float) this.data[0];
        dest[offset + 1] = (float) this.data[1];
        dest[offset + 2] = (float) this.data[2];
        dest[offset + 3] = (float) this.data[3];
        dest[offset + 4] = (float) this.data[4];
        dest[offset + 5] = (float) this.data[5];
        dest[offset + 6] = (float) this.data[6];
        return dest;
    }

    @Mutated public DoubleRigid load(float[] src, int offset) {
        this.data[0] = src[offset];
        this.data[1] = src[offset + 1];
        this.data[2] = src[offset + 2];
        this.data[3] = src[offset + 3];
        this.data[4] = src[offset + 4];
        this.data[5] = src[offset + 5];
        this.data[6] = src[offset + 6];
        return this;
    }

    public FloatBuffer store(@Mutated FloatBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, buf.position(), buf);
    }

    public FloatBuffer storeAbsolute(int index, @Mutated FloatBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, index, buf);
    }

    public FloatBuffer storeRelative(@Mutated FloatBuffer buf) {
        if (buf.remaining() < 7) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeAbsolute(this, pos, buf);
        buf.position(pos + 7);
        return buf;
    }

    @Mutated public DoubleRigid load(FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(this, buf.position(), buf);
    }

    @Mutated public DoubleRigid loadAbsolute(int index, FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(this, index, buf);
    }

    @Mutated public DoubleRigid loadRelative(FloatBuffer buf) {
        if (buf.remaining() < 7) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadAbsolute(this, pos, buf);
        buf.position(pos + 7);
        return this;
    }

    public ByteBuffer storeFloat(@Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeFloatAbsolute(this, buf.position(), buf);
    }

    public ByteBuffer storeFloatAbsolute(int index, @Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeFloatAbsolute(this, index, buf);
    }

    public ByteBuffer storeFloatRelative(@Mutated ByteBuffer buf) {
        if (buf.remaining() < 28) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeFloatAbsolute(this, pos, buf);
        buf.position(pos + 28);
        return buf;
    }

    @Mutated public DoubleRigid loadFloat(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadFloatAbsolute(this, buf.position(), buf);
    }

    @Mutated public DoubleRigid loadFloatAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadFloatAbsolute(this, index, buf);
    }

    @Mutated public DoubleRigid loadFloatRelative(ByteBuffer buf) {
        if (buf.remaining() < 28) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadFloatAbsolute(this, pos, buf);
        buf.position(pos + 28);
        return this;
    }

    public DoubleRigid storeFloatUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeFloatUnsafe(this, address);
    }

    @Mutated public DoubleRigid loadFloatUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadFloatUnsafe(this, address);
    }

    public MemorySegment storeFloat(@Mutated MemorySegment dest) { return StoreLoad.SEG_OPS.storeFloat(this, 0L, dest); }

    public MemorySegment storeFloat(long offset, @Mutated MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeFloat(this, offset, dest);
    }

    @Mutated public DoubleRigid loadFloat(MemorySegment src) { return StoreLoad.SEG_OPS.loadFloat(this, 0L, src); }

    @Mutated public DoubleRigid loadFloat(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.loadFloat(this, offset, src);
    }

    private static final VectorSpecies<Double> COL_SPECIES = DoubleVector.SPECIES_256;
    private static final DoubleVector VEC_1 = DoubleVector.fromArray(COL_SPECIES, new double[] {0.0, 0.0, 0.0, 1.0}, 0);
    private static final DoubleVector VEC_2 = DoubleVector.fromArray(COL_SPECIES, new double[] {0.0, 0.0, 0.0, 0.0}, 0);
    private static final double[] DATA_0 = new double[] {0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0};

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

    /** The column species is wider than this machine's vector unit, or {@code joml.strictMath} is on (the same result on every machine, whatever its vector unit holds): take the scalar twins. */
    private static final boolean COL_NARROW = org.joml2.Math.strictMath() || COL_SPECIES.length() > DoubleVector.SPECIES_PREFERRED.length();

    private DoubleRigid setTranslation_narrow(Double3R t, @Mutated DoubleRigid dest) {
        double[] tData = ((Double3Impl) t).data;
        double tY = tData[1];
        double tZ = tData[2];
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        dd[0] = tData[0];
        dd[1] = tY;
        dd[2] = tZ;
        dd[3] = sd[3];
        dd[4] = sd[4];
        dd[5] = sd[5];
        dd[6] = sd[6];
        return dest;
    }

    private DoubleRigid setTranslation_narrow(double tX, double tY, double tZ, @Mutated DoubleRigid dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        dd[0] = tX;
        dd[1] = tY;
        dd[2] = tZ;
        dd[3] = sd[3];
        dd[4] = sd[4];
        dd[5] = sd[5];
        dd[6] = sd[6];
        return dest;
    }

    private DoubleDualQuat toDualQuat_narrow(@Mutated DoubleDualQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return toDualQuat_mulAdd_narrow(dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * sd[2];
        double _t1 = 0.5 * sd[1];
        double _t2 = 0.5 * sd[0];
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = _rd0;
        dd[1] = _rd1;
        dd[2] = _rd2;
        dd[3] = _rd3;
        dd[4] = java.lang.Math.fma(-_rd1, _t0, java.lang.Math.fma(_rd2, _t1, _rd3 * _t2));
        dd[5] = java.lang.Math.fma(_rd0, _t0, java.lang.Math.fma(_rd3, _t1, -(_rd2 * _t2)));
        dd[6] = java.lang.Math.fma(_rd3, _t0, java.lang.Math.fma(_rd1, _t2, -(_rd0 * _t1)));
        dd[7] = -java.lang.Math.fma(_rd2, _t0, java.lang.Math.fma(_rd0, _t2, _rd1 * _t1));
        return dest;
    }

    private DoubleTransform toTransform_narrow(@Mutated DoubleTransform dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = sd[3];
        dd[4] = sd[4];
        dd[5] = sd[5];
        dd[6] = sd[6];
        dd[7] = 1.0;
        dd[8] = 1.0;
        dd[9] = 1.0;
        return dest;
    }

    private DoubleRigid set_narrow(Double3R translation) {
        double[] translationData = ((Double3Impl) translation).data;
        double translationY = translationData[1];
        double translationZ = translationData[2];
        double[] dd = this.data;
        dd[0] = translationData[0];
        dd[1] = translationY;
        dd[2] = translationZ;
        dd[3] = 0.0;
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 1.0;
        return this;
    }

    private DoubleRigid set_narrow(double translationX, double translationY, double translationZ) {
        double[] dd = this.data;
        dd[0] = translationX;
        dd[1] = translationY;
        dd[2] = translationZ;
        dd[3] = 0.0;
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 1.0;
        return this;
    }

    private DoubleQuat getRotation_narrow(@Mutated DoubleQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleQuatImpl) dest).data;
        dd[0] = sd[3];
        dd[1] = sd[4];
        dd[2] = sd[5];
        dd[3] = sd[6];
        return dest;
    }

    private DoubleRigid makeRotationY_narrow(double angle) {
        double[] dd = this.data;
        double _t0 = 0.5 * angle;
        dd[0] = 0.0;
        dd[1] = 0.0;
        dd[2] = 0.0;
        dd[3] = 0.0;
        dd[4] = Math.sinWithCos(_t0);
        dd[5] = 0.0;
        dd[6] = Math.cosWithSin(_t0);
        return this;
    }

    private DoubleRigid makeRotationZ_narrow(double angle) {
        double[] dd = this.data;
        double _t0 = 0.5 * angle;
        dd[0] = 0.0;
        dd[1] = 0.0;
        dd[2] = 0.0;
        dd[3] = 0.0;
        dd[4] = 0.0;
        dd[5] = Math.sinWithCos(_t0);
        dd[6] = Math.cosWithSin(_t0);
        return this;
    }

    private DoubleRigid translate_narrow(Double3R translation, @Mutated DoubleRigid dest) {
        double[] translationData = ((Double3Impl) translation).data;
        double translationX = translationData[0];
        double translationY = translationData[1];
        double translationZ = translationData[2];
        if (!org.joml2.internal.FmaSwitch.ON) return translate_mulAdd_narrow(translationX, translationY, translationZ, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _t9 = 2.0 * java.lang.Math.fma(sd[3], translationY, -(sd[4] * translationX));
        double _t10 = 2.0 * java.lang.Math.fma(sd[5], translationX, -(sd[3] * translationZ));
        double _t11 = 2.0 * java.lang.Math.fma(sd[4], translationZ, -(sd[5] * translationY));
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(_rd1, _t9, java.lang.Math.fma(-_rd2, _t10, java.lang.Math.fma(_rd3, _t11, sd[0] + translationX)));
        dd[1] = java.lang.Math.fma(_rd2, _t11, java.lang.Math.fma(-_rd0, _t9, java.lang.Math.fma(_rd3, _t10, sd[1] + translationY)));
        dd[2] = java.lang.Math.fma(_rd0, _t10, java.lang.Math.fma(-_rd1, _t11, java.lang.Math.fma(_rd3, _t9, sd[2] + translationZ)));
        dd[3] = _rd0;
        dd[4] = _rd1;
        dd[5] = _rd2;
        dd[6] = _rd3;
        return dest;
    }

    private DoubleRigid translate_narrow(double translationX, double translationY, double translationZ, @Mutated DoubleRigid dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return translate_mulAdd_narrow(translationX, translationY, translationZ, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _t9 = 2.0 * java.lang.Math.fma(sd[3], translationY, -(sd[4] * translationX));
        double _t10 = 2.0 * java.lang.Math.fma(sd[5], translationX, -(sd[3] * translationZ));
        double _t11 = 2.0 * java.lang.Math.fma(sd[4], translationZ, -(sd[5] * translationY));
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = java.lang.Math.fma(_rd1, _t9, java.lang.Math.fma(-_rd2, _t10, java.lang.Math.fma(_rd3, _t11, sd[0] + translationX)));
        dd[1] = java.lang.Math.fma(_rd2, _t11, java.lang.Math.fma(-_rd0, _t9, java.lang.Math.fma(_rd3, _t10, sd[1] + translationY)));
        dd[2] = java.lang.Math.fma(_rd0, _t10, java.lang.Math.fma(-_rd1, _t11, java.lang.Math.fma(_rd3, _t9, sd[2] + translationZ)));
        dd[3] = _rd0;
        dd[4] = _rd1;
        dd[5] = _rd2;
        dd[6] = _rd3;
        return dest;
    }

    private DoubleDualQuat toDualQuat_mulAdd_narrow(@Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * sd[2];
        double _t1 = 0.5 * sd[1];
        double _t2 = 0.5 * sd[0];
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = _rd0;
        dd[1] = _rd1;
        dd[2] = _rd2;
        dd[3] = _rd3;
        dd[4] = _rd2 * _t1 + _rd3 * _t2 - _rd1 * _t0;
        dd[5] = _rd0 * _t0 + (_rd3 * _t1 - _rd2 * _t2);
        dd[6] = _rd3 * _t0 + (_rd1 * _t2 - _rd0 * _t1);
        dd[7] = -(_rd2 * _t0 + (_rd0 * _t2 + _rd1 * _t1));
        return dest;
    }

    private DoubleRigid translate_mulAdd_narrow(double translationX, double translationY, double translationZ, @Mutated DoubleRigid dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _t9 = 2.0 * (sd[3] * translationY - sd[4] * translationX);
        double _t10 = 2.0 * (sd[5] * translationX - sd[3] * translationZ);
        double _t11 = 2.0 * (sd[4] * translationZ - sd[5] * translationY);
        double _rd0 = sd[3];
        double _rd1 = sd[4];
        double _rd2 = sd[5];
        double _rd3 = sd[6];
        dd[0] = _rd1 * _t9 + (_rd3 * _t11 + (sd[0] + translationX) - _rd2 * _t10);
        dd[1] = _rd2 * _t11 + (_rd3 * _t10 + (sd[1] + translationY) - _rd0 * _t9);
        dd[2] = _rd0 * _t10 + (_rd3 * _t9 + (sd[2] + translationZ) - _rd1 * _t11);
        dd[3] = _rd0;
        dd[4] = _rd1;
        dd[5] = _rd2;
        dd[6] = _rd3;
        return dest;
    }
}
