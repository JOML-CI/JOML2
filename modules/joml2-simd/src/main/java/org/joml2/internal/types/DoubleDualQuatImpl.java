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
 * Generated implementation of {@link DoubleDualQuat} backed by a {@code double[]} array, with
 * Vector API SIMD kernels where profitable.
 * <p>
 * Not part of the public API - obtain instances through the {@link Joml} factory methods.
 */
public final class DoubleDualQuatImpl implements DoubleDualQuat {
    public double[] data;

    /** Store/load dispatch targets, picked on the first store/load (see {@code Joml.storeLoadBackend()}). */
    private static final class StoreLoad {
        static final DoubleDualQuatSegOps SEG_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new DoubleDualQuatSegOpsUnsafe()
            : new DoubleDualQuatSegOpsMS();
        static final DoubleDualQuatBbOps BB_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new DoubleDualQuatBbOpsUnsafe()
            : new DoubleDualQuatBbOpsApi();
        static final DoubleDualQuatRawOps RAW_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new DoubleDualQuatRawOpsUnsafe()
            : new DoubleDualQuatRawOpsApi();
    }

    public DoubleDualQuatImpl() {
        data = new double[8];
        data[3] = 1;
    }

    public DoubleDualQuatImpl(double rX, double rY, double rZ, double rW, double dX, double dY, double dZ, double dW) {
        double[] dd = this.data = new double[8];
        dd[0] = rX;
        dd[1] = rY;
        dd[2] = rZ;
        dd[3] = rW;
        dd[4] = dX;
        dd[5] = dY;
        dd[6] = dZ;
        dd[7] = dW;
    }

    public DoubleDualQuatImpl(DoubleDualQuatR src) {
        double[] srcData = ((DoubleDualQuatImpl) src).data;
        double[] dd = this.data = new double[8];
        dd[0] = srcData[0];
        dd[1] = srcData[1];
        dd[2] = srcData[2];
        dd[3] = srcData[3];
        dd[4] = srcData[4];
        dd[5] = srcData[5];
        dd[6] = srcData[6];
        dd[7] = srcData[7];
    }

    /**
     * Add {@code other} to this dual quaternion and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the dual quaternion to add
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat add(DoubleDualQuatR other, @Mutated DoubleDualQuat dest) {
        double[] otherData = ((DoubleDualQuatImpl) other).data;
        double otherRY = otherData[1];
        double otherRZ = otherData[2];
        double otherRW = otherData[3];
        double otherDX = otherData[4];
        double otherDY = otherData[5];
        double otherDZ = otherData[6];
        double otherDW = otherData[7];
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        dd[0] = otherData[0] + sd[0];
        dd[1] = otherRY + sd[1];
        dd[2] = otherRZ + sd[2];
        dd[3] = otherRW + sd[3];
        dd[4] = otherDX + sd[4];
        dd[5] = otherDY + sd[5];
        dd[6] = otherDZ + sd[6];
        dd[7] = otherDW + sd[7];
        return dest;
    }

    /**
     * Add ({@code otherRX}, {@code otherRY}, {@code otherRZ}, {@code otherRW}, {@code otherDX},
     * {@code otherDY}, {@code otherDZ}, {@code otherDW}) to this dual quaternion and store the
     * result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param otherRX the {@code rX} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherRY the {@code rY} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherRZ the {@code rZ} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherRW the {@code rW} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDX the {@code dX} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDY the {@code dY} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDZ the {@code dZ} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDW the {@code dW} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat add(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        dd[0] = otherRX + sd[0];
        dd[1] = otherRY + sd[1];
        dd[2] = otherRZ + sd[2];
        dd[3] = otherRW + sd[3];
        dd[4] = otherDX + sd[4];
        dd[5] = otherDY + sd[5];
        dd[6] = otherDZ + sd[6];
        dd[7] = otherDW + sd[7];
        return dest;
    }

    /**
     * Multiply each component of this dual quaternion by {@code scalar} and store the result in
     * {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param scalar the factor to multiply each component by
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat mul(double scalar, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        dd[0] = scalar * sd[0];
        dd[1] = scalar * sd[1];
        dd[2] = scalar * sd[2];
        dd[3] = scalar * sd[3];
        dd[4] = scalar * sd[4];
        dd[5] = scalar * sd[5];
        dd[6] = scalar * sd[6];
        dd[7] = scalar * sd[7];
        return dest;
    }

    /**
     * Negate this dual quaternion and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat negate(@Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        dd[0] = -sd[0];
        dd[1] = -sd[1];
        dd[2] = -sd[2];
        dd[3] = -sd[3];
        dd[4] = -sd[4];
        dd[5] = -sd[5];
        dd[6] = -sd[6];
        dd[7] = -sd[7];
        return dest;
    }

    /**
     * Subtract {@code other} from this dual quaternion and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the dual quaternion to subtract
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat sub(DoubleDualQuatR other, @Mutated DoubleDualQuat dest) {
        double[] otherData = ((DoubleDualQuatImpl) other).data;
        double otherRY = otherData[1];
        double otherRZ = otherData[2];
        double otherRW = otherData[3];
        double otherDX = otherData[4];
        double otherDY = otherData[5];
        double otherDZ = otherData[6];
        double otherDW = otherData[7];
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        dd[0] = sd[0] - otherData[0];
        dd[1] = sd[1] - otherRY;
        dd[2] = sd[2] - otherRZ;
        dd[3] = sd[3] - otherRW;
        dd[4] = sd[4] - otherDX;
        dd[5] = sd[5] - otherDY;
        dd[6] = sd[6] - otherDZ;
        dd[7] = sd[7] - otherDW;
        return dest;
    }

    /**
     * Subtract ({@code otherRX}, {@code otherRY}, {@code otherRZ}, {@code otherRW},
     * {@code otherDX}, {@code otherDY}, {@code otherDZ}, {@code otherDW}) from this dual quaternion
     * and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param otherRX the {@code rX} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherRY the {@code rY} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherRZ the {@code rZ} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherRW the {@code rW} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDX the {@code dX} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDY the {@code dY} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDZ the {@code dZ} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDW the {@code dW} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat sub(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        dd[0] = sd[0] - otherRX;
        dd[1] = sd[1] - otherRY;
        dd[2] = sd[2] - otherRZ;
        dd[3] = sd[3] - otherRW;
        dd[4] = sd[4] - otherDX;
        dd[5] = sd[5] - otherDY;
        dd[6] = sd[6] - otherDZ;
        dd[7] = sd[7] - otherDW;
        return dest;
    }

    /**
     * Set this dual quaternion to the given values.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param v the dual quaternion to copy
     * @return this
     */
    @Mutated public DoubleDualQuat set(DoubleDualQuatR v) {
        double[] vData = ((DoubleDualQuatImpl) v).data;
        double vRY = vData[1];
        double vRZ = vData[2];
        double vRW = vData[3];
        double vDX = vData[4];
        double vDY = vData[5];
        double vDZ = vData[6];
        double vDW = vData[7];
        double[] dd = this.data;
        dd[0] = vData[0];
        dd[1] = vRY;
        dd[2] = vRZ;
        dd[3] = vRW;
        dd[4] = vDX;
        dd[5] = vDY;
        dd[6] = vDZ;
        dd[7] = vDW;
        return this;
    }

    /**
     * Set this dual quaternion to the given values.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param vRX the {@code rX} component of the dual quaternion
     *        {@code (vRX, vRY, vRZ, vRW, vDX, vDY, vDZ, vDW)}
     * @param vRY the {@code rY} component of the dual quaternion
     *        {@code (vRX, vRY, vRZ, vRW, vDX, vDY, vDZ, vDW)}
     * @param vRZ the {@code rZ} component of the dual quaternion
     *        {@code (vRX, vRY, vRZ, vRW, vDX, vDY, vDZ, vDW)}
     * @param vRW the {@code rW} component of the dual quaternion
     *        {@code (vRX, vRY, vRZ, vRW, vDX, vDY, vDZ, vDW)}
     * @param vDX the {@code dX} component of the dual quaternion
     *        {@code (vRX, vRY, vRZ, vRW, vDX, vDY, vDZ, vDW)}
     * @param vDY the {@code dY} component of the dual quaternion
     *        {@code (vRX, vRY, vRZ, vRW, vDX, vDY, vDZ, vDW)}
     * @param vDZ the {@code dZ} component of the dual quaternion
     *        {@code (vRX, vRY, vRZ, vRW, vDX, vDY, vDZ, vDW)}
     * @param vDW the {@code dW} component of the dual quaternion
     *        {@code (vRX, vRY, vRZ, vRW, vDX, vDY, vDZ, vDW)}
     * @return this
     */
    @Mutated public DoubleDualQuat set(double vRX, double vRY, double vRZ, double vRW, double vDX, double vDY, double vDZ, double vDW) {
        double[] dd = this.data;
        dd[0] = vRX;
        dd[1] = vRY;
        dd[2] = vRZ;
        dd[3] = vRW;
        dd[4] = vDX;
        dd[5] = vDY;
        dd[6] = vDZ;
        dd[7] = vDW;
        return this;
    }

    /**
     * Convert this dual quaternion to {@code float} precision and store the result in {@code dest}.
     * <p>
     * The conversion may lose precision or range.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public FloatDualQuat toFloat(@Mutated FloatDualQuat dest) {
        double[] sd = this.data;
        float[] dd = ((FloatDualQuatImpl) dest).data;
        dd[0] = (float) sd[0];
        dd[1] = (float) sd[1];
        dd[2] = (float) sd[2];
        dd[3] = (float) sd[3];
        dd[4] = (float) sd[4];
        dd[5] = (float) sd[5];
        dd[6] = (float) sd[6];
        dd[7] = (float) sd[7];
        return dest;
    }

    /**
     * Set this dual quaternion to the rigid motion of the given rigid transform (an exact
     * conversion - both represent rotation plus translation).
     * <p>
     * Valid input: the rotation of {@code r} must have unit length.
     *
     * @param r the rigid transform to convert
     * @return this
     */
    @Mutated public DoubleDualQuat makeFromRigid(DoubleRigidR r) {
        double[] rData = ((DoubleRigidImpl) r).data;
        return makeFromRigid(rData[0], rData[1], rData[2], rData[3], rData[4], rData[5], rData[6]);
    }

    /**
     * Set this dual quaternion to the rigid motion of the given rigid transform (an exact
     * conversion - both represent rotation plus translation).
     * <p>
     * Valid input: {@code (rRX, rRY, rRZ, rRW)} must have unit length.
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
    @Mutated public DoubleDualQuat makeFromRigid(double rTX, double rTY, double rTZ, double rRX, double rRY, double rRZ, double rRW) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double[] dd = this.data;
            double _t0 = 0.5 * rTZ;
            double _t1 = 0.5 * rTY;
            double _t2 = 0.5 * rTX;
            dd[0] = rRX;
            dd[1] = rRY;
            dd[2] = rRZ;
            dd[3] = rRW;
            dd[4] = java.lang.Math.fma(-rRY, _t0, java.lang.Math.fma(rRZ, _t1, rRW * _t2));
            dd[5] = java.lang.Math.fma(rRX, _t0, java.lang.Math.fma(rRW, _t1, -(rRZ * _t2)));
            dd[6] = java.lang.Math.fma(rRW, _t0, java.lang.Math.fma(rRY, _t2, -(rRX * _t1)));
            dd[7] = -java.lang.Math.fma(rRZ, _t0, java.lang.Math.fma(rRX, _t2, rRY * _t1));
            return this;
        } else {
            double[] dd = this.data;
            double _t0 = 0.5 * rTZ;
            double _t1 = 0.5 * rTY;
            double _t2 = 0.5 * rTX;
            dd[0] = rRX;
            dd[1] = rRY;
            dd[2] = rRZ;
            dd[3] = rRW;
            dd[4] = rRZ * _t1 + rRW * _t2 - rRY * _t0;
            dd[5] = rRX * _t0 + (rRW * _t1 - rRZ * _t2);
            dd[6] = rRW * _t0 + (rRY * _t2 - rRX * _t1);
            dd[7] = -(rRZ * _t0 + (rRX * _t2 + rRY * _t1));
            return this;
        }
    }

    /**
     * Set this dual quaternion to the rigid motion (rotation and translation) of the given
     * transform; the scale is dropped (dual quaternions cannot represent it).
     * <p>
     * Valid input: the rotation of {@code t} must have unit length.
     *
     * @param t the transform to convert
     * @return this
     */
    @Mutated public DoubleDualQuat makeFromTransform(DoubleTransformR t) {
        double[] tData = ((DoubleTransformImpl) t).data;
        return makeFromTransform(tData[0], tData[1], tData[2], tData[3], tData[4], tData[5], tData[6], tData[7], tData[8], tData[9]);
    }

    /**
     * Set this dual quaternion to the rigid motion (rotation and translation) of the given
     * transform; the scale is dropped (dual quaternions cannot represent it).
     * <p>
     * Valid input: {@code (tRX, tRY, tRZ, tRW)} must have unit length.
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
    @Mutated public DoubleDualQuat makeFromTransform(double tTX, double tTY, double tTZ, double tRX, double tRY, double tRZ, double tRW, double tSX, double tSY, double tSZ) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double[] dd = this.data;
            double _t0 = 0.5 * tTZ;
            double _t1 = 0.5 * tTY;
            double _t2 = 0.5 * tTX;
            dd[0] = tRX;
            dd[1] = tRY;
            dd[2] = tRZ;
            dd[3] = tRW;
            dd[4] = java.lang.Math.fma(-tRY, _t0, java.lang.Math.fma(tRZ, _t1, tRW * _t2));
            dd[5] = java.lang.Math.fma(tRX, _t0, java.lang.Math.fma(tRW, _t1, -(tRZ * _t2)));
            dd[6] = java.lang.Math.fma(tRW, _t0, java.lang.Math.fma(tRY, _t2, -(tRX * _t1)));
            dd[7] = -java.lang.Math.fma(tRZ, _t0, java.lang.Math.fma(tRX, _t2, tRY * _t1));
            return this;
        } else {
            double[] dd = this.data;
            double _t0 = 0.5 * tTZ;
            double _t1 = 0.5 * tTY;
            double _t2 = 0.5 * tTX;
            dd[0] = tRX;
            dd[1] = tRY;
            dd[2] = tRZ;
            dd[3] = tRW;
            dd[4] = tRZ * _t1 + tRW * _t2 - tRY * _t0;
            dd[5] = tRX * _t0 + (tRW * _t1 - tRZ * _t2);
            dd[6] = tRW * _t0 + (tRY * _t2 - tRX * _t1);
            dd[7] = -(tRZ * _t0 + (tRX * _t2 + tRY * _t1));
            return this;
        }
    }

    /**
     * Convert this unit dual quaternion to a rigid transform (an exact conversion - both represent
     * rotation plus translation) and store the result in {@code dest}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param dest the destination
     * @return dest
     */
    public DoubleRigid toRigid(@Mutated DoubleRigid dest) {
        if (COL_NARROW) return toRigid_narrow(dest);
        if (!org.joml2.internal.FmaSwitch.ON) return toRigid_mulAdd(dest);
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        dd[0] = 2.0 * (java.lang.Math.fma(sd[1], sd[6], -(sd[2] * sd[5])) + java.lang.Math.fma(sd[3], sd[4], sd[0] * -sd[7]));
        dd[1] = 2.0 * (java.lang.Math.fma(sd[2], sd[4], -(sd[0] * sd[6])) + java.lang.Math.fma(sd[3], sd[5], sd[1] * -sd[7]));
        dd[2] = 2.0 * (java.lang.Math.fma(sd[0], sd[5], -(sd[1] * sd[4])) + java.lang.Math.fma(sd[3], sd[6], sd[2] * -sd[7]));
        DoubleVector.fromArray(COL_SPECIES, sd, 0).intoArray(dd, 3);
        return dest;
    }

    /** {@code toRigid} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid toRigid_mulAdd(@Mutated DoubleRigid dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        dd[0] = 2.0 * (sd[1] * sd[6] - sd[2] * sd[5] + (sd[3] * sd[4] - sd[0] * sd[7]));
        dd[1] = 2.0 * (sd[2] * sd[4] - sd[0] * sd[6] + (sd[3] * sd[5] - sd[1] * sd[7]));
        dd[2] = 2.0 * (sd[0] * sd[5] - sd[1] * sd[4] + (sd[3] * sd[6] - sd[2] * sd[7]));
        DoubleVector.fromArray(COL_SPECIES, sd, 0).intoArray(dd, 3);
        return dest;
    }

    /**
     * Convert this unit dual quaternion to a TRS transform (translation and rotation from the rigid
     * motion, scale = 1) and store the result in {@code dest}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param dest the destination
     * @return dest
     */
    public DoubleTransform toTransform(@Mutated DoubleTransform dest) {
        if (COL_NARROW) return toTransform_narrow(dest);
        if (!org.joml2.internal.FmaSwitch.ON) return toTransform_mulAdd(dest);
        double[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        dd[0] = 2.0 * (java.lang.Math.fma(sd[1], sd[6], -(sd[2] * sd[5])) + java.lang.Math.fma(sd[3], sd[4], sd[0] * -sd[7]));
        dd[1] = 2.0 * (java.lang.Math.fma(sd[2], sd[4], -(sd[0] * sd[6])) + java.lang.Math.fma(sd[3], sd[5], sd[1] * -sd[7]));
        dd[2] = 2.0 * (java.lang.Math.fma(sd[0], sd[5], -(sd[1] * sd[4])) + java.lang.Math.fma(sd[3], sd[6], sd[2] * -sd[7]));
        DoubleVector.fromArray(COL_SPECIES, sd, 0).intoArray(dd, 3);
        dd[7] = 1.0;
        dd[8] = 1.0;
        dd[9] = 1.0;
        return dest;
    }

    /** {@code toTransform} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleTransform toTransform_mulAdd(@Mutated DoubleTransform dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        dd[0] = 2.0 * (sd[1] * sd[6] - sd[2] * sd[5] + (sd[3] * sd[4] - sd[0] * sd[7]));
        dd[1] = 2.0 * (sd[2] * sd[4] - sd[0] * sd[6] + (sd[3] * sd[5] - sd[1] * sd[7]));
        dd[2] = 2.0 * (sd[0] * sd[5] - sd[1] * sd[4] + (sd[3] * sd[6] - sd[2] * sd[7]));
        DoubleVector.fromArray(COL_SPECIES, sd, 0).intoArray(dd, 3);
        dd[7] = 1.0;
        dd[8] = 1.0;
        dd[9] = 1.0;
        return dest;
    }

    /**
     * Determine whether the real (rotation) part of this dual quaternion has unit length.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @param epsilon the maximum allowed deviation of the squared real-part length from {@code 1}
     * @return {@code true} if the real (rotation) part of this dual quaternion has unit length,
     *        {@code false} otherwise
     */
    public boolean isUnit(double epsilon) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double[] sd = this.data;
            return java.lang.Math.abs(java.lang.Math.fma(sd[0], sd[0], java.lang.Math.fma(sd[1], sd[1], java.lang.Math.fma(sd[2], sd[2], java.lang.Math.fma(sd[3], sd[3], -1.0))))) <= epsilon;
        } else {
            double[] sd = this.data;
            return java.lang.Math.abs(sd[0] * sd[0] + (sd[1] * sd[1] + (sd[2] * sd[2] + (sd[3] * sd[3] - 1.0)))) <= epsilon;
        }
    }

    /**
     * Set this dual quaternion to the rotation of {@code angle} radians about the axis
     * {@code axis}, combined with a translation by {@code translation}.
     * <p>
     * Valid input: {@code axis} must have unit length.
     *
     * @param axis the rotation axis
     * @param angle the angle in radians
     * @param translation the translation
     * @return this
     */
    @Mutated public DoubleDualQuat makeFromAxisAngle(Double3R axis, double angle, Double3R translation) {
        double[] axisData = ((Double3Impl) axis).data;
        double[] translationData = ((Double3Impl) translation).data;
        double axisX = axisData[0];
        double axisY = axisData[1];
        double axisZ = axisData[2];
        double translationX = translationData[0];
        double translationY = translationData[1];
        double translationZ = translationData[2];
        if (!org.joml2.internal.FmaSwitch.ON) return makeFromAxisAngle_mulAdd(axisX, axisY, axisZ, angle, translationX, translationY, translationZ);
        double[] dd = this.data;
        double _t0 = 0.5 * angle;
        double _t1 = Math.sinWithCos(_t0);
        double _t2 = Math.cosWithSin(_t0);
        double _t3 = 0.5 * translationZ;
        double _t4 = 0.5 * translationX;
        double _t5 = 0.5 * translationY;
        double _t6 = axisX * _t1;
        double _t7 = axisY * _t1;
        double _t8 = axisZ * _t1;
        dd[0] = _t6;
        dd[1] = _t7;
        dd[2] = _t8;
        dd[3] = _t2;
        dd[4] = java.lang.Math.fma(-_t3, _t7, java.lang.Math.fma(_t4, _t2, _t5 * _t8));
        dd[5] = java.lang.Math.fma(_t3, _t6, java.lang.Math.fma(_t5, _t2, -(_t4 * _t8)));
        dd[6] = java.lang.Math.fma(_t3, _t2, java.lang.Math.fma(_t4, _t7, -(_t5 * _t6)));
        dd[7] = -java.lang.Math.fma(_t3, _t8, java.lang.Math.fma(_t4, _t6, _t5 * _t7));
        return this;
    }

    /**
     * Set this dual quaternion to the rotation of {@code angle} radians about the axis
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
    @Mutated public DoubleDualQuat makeFromAxisAngle(double axisX, double axisY, double axisZ, double angle, double translationX, double translationY, double translationZ) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeFromAxisAngle_mulAdd(axisX, axisY, axisZ, angle, translationX, translationY, translationZ);
        double[] dd = this.data;
        double _t0 = 0.5 * angle;
        double _t1 = Math.sinWithCos(_t0);
        double _t2 = Math.cosWithSin(_t0);
        double _t3 = 0.5 * translationZ;
        double _t4 = 0.5 * translationX;
        double _t5 = 0.5 * translationY;
        double _t6 = axisX * _t1;
        double _t7 = axisY * _t1;
        double _t8 = axisZ * _t1;
        dd[0] = _t6;
        dd[1] = _t7;
        dd[2] = _t8;
        dd[3] = _t2;
        dd[4] = java.lang.Math.fma(-_t3, _t7, java.lang.Math.fma(_t4, _t2, _t5 * _t8));
        dd[5] = java.lang.Math.fma(_t3, _t6, java.lang.Math.fma(_t5, _t2, -(_t4 * _t8)));
        dd[6] = java.lang.Math.fma(_t3, _t2, java.lang.Math.fma(_t4, _t7, -(_t5 * _t6)));
        dd[7] = -java.lang.Math.fma(_t3, _t8, java.lang.Math.fma(_t4, _t6, _t5 * _t7));
        return this;
    }

    /** {@code makeFromAxisAngle} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat makeFromAxisAngle_mulAdd(double axisX, double axisY, double axisZ, double angle, double translationX, double translationY, double translationZ) {
        double[] dd = this.data;
        double _t0 = 0.5 * angle;
        double _t1 = Math.sinWithCos(_t0);
        double _t2 = Math.cosWithSin(_t0);
        double _t3 = 0.5 * translationZ;
        double _t4 = 0.5 * translationX;
        double _t5 = 0.5 * translationY;
        double _t6 = axisX * _t1;
        double _t7 = axisY * _t1;
        double _t8 = axisZ * _t1;
        dd[0] = _t6;
        dd[1] = _t7;
        dd[2] = _t8;
        dd[3] = _t2;
        dd[4] = _t4 * _t2 + _t5 * _t8 - _t3 * _t7;
        dd[5] = _t3 * _t6 + (_t5 * _t2 - _t4 * _t8);
        dd[6] = _t3 * _t2 + (_t4 * _t7 - _t5 * _t6);
        dd[7] = -(_t3 * _t8 + (_t4 * _t6 + _t5 * _t7));
        return this;
    }

    /**
     * Set this dual quaternion to the identity.
     * <p>
     * Valid input: no input required.
     *
     * @return this
     */
    @Mutated public DoubleDualQuat makeIdentity() {
        if (COL_NARROW) return makeIdentity_narrow();
        double[] dd = this.data;
        double[] _DATA_0 = DATA_0;
        if (DoubleVector.SPECIES_PREFERRED.length() >= 8) {
            DoubleVector.fromArray(DoubleVector.SPECIES_512, _DATA_0, 0).intoArray(dd, 0);
        } else {
            DoubleVector.fromArray(COL_SPECIES, _DATA_0, 0).intoArray(dd, 0);
            DoubleVector.fromArray(COL_SPECIES, _DATA_0, 4).intoArray(dd, 4);
        }
        return this;
    }

    /**
     * Set this dual quaternion to a rigid transformation that first rotates by {@code rotation} and
     * then translates by {@code translation} ({@code T * R}).
     * <p>
     * Valid input: {@code rotation} must have unit length.
     *
     * @param translation the translation
     * @param rotation the rotation
     * @return this
     */
    @Mutated public DoubleDualQuat makeTranslationRotation(Double3R translation, DoubleQuatR rotation) {
        double[] translationData = ((Double3Impl) translation).data;
        double[] rotationData = ((DoubleQuatImpl) rotation).data;
        return makeTranslationRotation(translationData[0], translationData[1], translationData[2], rotationData[0], rotationData[1], rotationData[2], rotationData[3]);
    }

    /**
     * Set this dual quaternion to a rigid transformation that first rotates by ({@code rotationX},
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
    @Mutated public DoubleDualQuat makeTranslationRotation(double translationX, double translationY, double translationZ, double rotationX, double rotationY, double rotationZ, double rotationW) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double[] dd = this.data;
            double _t0 = 0.5 * translationZ;
            double _t1 = 0.5 * translationY;
            double _t2 = 0.5 * translationX;
            dd[0] = rotationX;
            dd[1] = rotationY;
            dd[2] = rotationZ;
            dd[3] = rotationW;
            dd[4] = java.lang.Math.fma(-rotationY, _t0, java.lang.Math.fma(rotationZ, _t1, rotationW * _t2));
            dd[5] = java.lang.Math.fma(rotationX, _t0, java.lang.Math.fma(rotationW, _t1, -(rotationZ * _t2)));
            dd[6] = java.lang.Math.fma(rotationW, _t0, java.lang.Math.fma(rotationY, _t2, -(rotationX * _t1)));
            dd[7] = -java.lang.Math.fma(rotationZ, _t0, java.lang.Math.fma(rotationX, _t2, rotationY * _t1));
            return this;
        } else {
            double[] dd = this.data;
            double _t0 = 0.5 * translationZ;
            double _t1 = 0.5 * translationY;
            double _t2 = 0.5 * translationX;
            dd[0] = rotationX;
            dd[1] = rotationY;
            dd[2] = rotationZ;
            dd[3] = rotationW;
            dd[4] = rotationZ * _t1 + rotationW * _t2 - rotationY * _t0;
            dd[5] = rotationX * _t0 + (rotationW * _t1 - rotationZ * _t2);
            dd[6] = rotationW * _t0 + (rotationY * _t2 - rotationX * _t1);
            dd[7] = -(rotationZ * _t0 + (rotationX * _t2 + rotationY * _t1));
            return this;
        }
    }

    /**
     * Set all components of this dual quaternion to zero.
     * <p>
     * Valid input: no input required.
     *
     * @return this
     */
    @Mutated public DoubleDualQuat makeZero() {
        if (COL_NARROW) return makeZero_narrow();
        double[] dd = this.data;
        double[] _DATA_1 = DATA_1;
        if (DoubleVector.SPECIES_PREFERRED.length() >= 8) {
            DoubleVector.fromArray(DoubleVector.SPECIES_512, _DATA_1, 0).intoArray(dd, 0);
        } else {
            DoubleVector.fromArray(COL_SPECIES, _DATA_1, 0).intoArray(dd, 0);
            DoubleVector.fromArray(COL_SPECIES, _DATA_1, 4).intoArray(dd, 4);
        }
        return this;
    }

    /**
     * Set this dual quaternion to a pure rotation by {@code rotation} (zero translation).
     * <p>
     * Valid input: {@code rotation} must have unit length.
     *
     * @param rotation the rotation
     * @return this
     */
    @Mutated public DoubleDualQuat set(DoubleQuatR rotation) {
        double[] rotationData = ((DoubleQuatImpl) rotation).data;
        if (COL_NARROW) return set_narrow(rotation);
        double rotationY = rotationData[1];
        double rotationZ = rotationData[2];
        double rotationW = rotationData[3];
        double[] dd = this.data;
        dd[0] = rotationData[0];
        dd[1] = rotationY;
        dd[2] = rotationZ;
        dd[3] = rotationW;
        VEC_2.intoArray(dd, 4);
        return this;
    }

    /**
     * Set this dual quaternion to a pure rotation by ({@code rotationX}, {@code rotationY},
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
    @Mutated public DoubleDualQuat set(double rotationX, double rotationY, double rotationZ, double rotationW) {
        if (COL_NARROW) return set_narrow(rotationX, rotationY, rotationZ, rotationW);
        double[] dd = this.data;
        dd[0] = rotationX;
        dd[1] = rotationY;
        dd[2] = rotationZ;
        dd[3] = rotationW;
        VEC_2.intoArray(dd, 4);
        return this;
    }

    /**
     * Set this dual quaternion to the given values.
     * <p>
     * Valid input: {@code rotation} must have unit length.
     *
     * @param rotation the rotation
     * @param translation the translation
     * @return this
     */
    @Mutated public DoubleDualQuat set(DoubleQuatR rotation, Double3R translation) {
        double[] rotationData = ((DoubleQuatImpl) rotation).data;
        double[] translationData = ((Double3Impl) translation).data;
        return set(rotationData[0], rotationData[1], rotationData[2], rotationData[3], translationData[0], translationData[1], translationData[2]);
    }

    /**
     * Set this dual quaternion to the given values.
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
     * @param translationX the {@code x} component of the vector
     *        {@code (translationX, translationY, translationZ)}
     * @param translationY the {@code y} component of the vector
     *        {@code (translationX, translationY, translationZ)}
     * @param translationZ the {@code z} component of the vector
     *        {@code (translationX, translationY, translationZ)}
     * @return this
     */
    @Mutated public DoubleDualQuat set(double rotationX, double rotationY, double rotationZ, double rotationW, double translationX, double translationY, double translationZ) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double[] dd = this.data;
            double _t0 = 0.5 * translationZ;
            double _t1 = 0.5 * translationY;
            double _t2 = 0.5 * translationX;
            dd[0] = rotationX;
            dd[1] = rotationY;
            dd[2] = rotationZ;
            dd[3] = rotationW;
            dd[4] = java.lang.Math.fma(-rotationY, _t0, java.lang.Math.fma(rotationZ, _t1, rotationW * _t2));
            dd[5] = java.lang.Math.fma(rotationX, _t0, java.lang.Math.fma(rotationW, _t1, -(rotationZ * _t2)));
            dd[6] = java.lang.Math.fma(rotationW, _t0, java.lang.Math.fma(rotationY, _t2, -(rotationX * _t1)));
            dd[7] = -java.lang.Math.fma(rotationZ, _t0, java.lang.Math.fma(rotationX, _t2, rotationY * _t1));
            return this;
        } else {
            double[] dd = this.data;
            double _t0 = 0.5 * translationZ;
            double _t1 = 0.5 * translationY;
            double _t2 = 0.5 * translationX;
            dd[0] = rotationX;
            dd[1] = rotationY;
            dd[2] = rotationZ;
            dd[3] = rotationW;
            dd[4] = rotationZ * _t1 + rotationW * _t2 - rotationY * _t0;
            dd[5] = rotationX * _t0 + (rotationW * _t1 - rotationZ * _t2);
            dd[6] = rotationW * _t0 + (rotationY * _t2 - rotationX * _t1);
            dd[7] = -(rotationZ * _t0 + (rotationX * _t2 + rotationY * _t1));
            return this;
        }
    }

    /**
     * Set this dual quaternion to a pure translation by {@code translation} (identity rotation).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param translation the translation
     * @return this
     */
    @Mutated public DoubleDualQuat set(Double3R translation) {
        double[] translationData = ((Double3Impl) translation).data;
        if (COL_NARROW) return set_narrow(translation);
        double translationX = translationData[0];
        double translationY = translationData[1];
        double translationZ = translationData[2];
        double[] dd = this.data;
        VEC_3.intoArray(dd, 0);
        dd[4] = 0.5 * translationX;
        dd[5] = 0.5 * translationY;
        dd[6] = 0.5 * translationZ;
        dd[7] = 0.0;
        return this;
    }

    /**
     * Set this dual quaternion to a pure translation by ({@code translationX},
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
    @Mutated public DoubleDualQuat set(double translationX, double translationY, double translationZ) {
        if (COL_NARROW) return set_narrow(translationX, translationY, translationZ);
        double[] dd = this.data;
        VEC_3.intoArray(dd, 0);
        dd[4] = 0.5 * translationX;
        dd[5] = 0.5 * translationY;
        dd[6] = 0.5 * translationZ;
        dd[7] = 0.0;
        return this;
    }

    /**
     * Blend this dual quaternion with {@code other} using dual-quaternion linear blending with the
     * weight {@code t} and store the result in {@code dest}.
     * <p>
     * The interpolation starts at this dual quaternion (weight {@code 0}) and ends at {@code other}
     * (weight {@code 1}).
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion; {@code other} must be a
     * unit dual quaternion; {@code t} must lie in {@code [0, 1]}.
     *
     * @param other the dual quaternion to blend towards
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat dlb(DoubleDualQuatR other, double t, @Mutated DoubleDualQuat dest) {
        double[] otherData = ((DoubleDualQuatImpl) other).data;
        double otherRX = otherData[0];
        double otherRY = otherData[1];
        double otherRZ = otherData[2];
        double otherRW = otherData[3];
        double otherDX = otherData[4];
        double otherDY = otherData[5];
        double otherDZ = otherData[6];
        double otherDW = otherData[7];
        if (org.joml2.internal.FmaSwitch.ON) return dlb_fma(otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW, t, dest);
        return dlb_mulAdd(otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW, t, dest);
    }

    /**
     * Blend this dual quaternion with ({@code otherRX}, {@code otherRY}, {@code otherRZ},
     * {@code otherRW}, {@code otherDX}, {@code otherDY}, {@code otherDZ}, {@code otherDW}) using
     * dual-quaternion linear blending with the weight {@code t} and store the result in
     * {@code dest}.
     * <p>
     * The interpolation starts at this dual quaternion (weight {@code 0}) and ends at
     * ({@code otherRX}, {@code otherRY}, {@code otherRZ}, {@code otherRW}, {@code otherDX},
     * {@code otherDY}, {@code otherDZ}, {@code otherDW}) (weight {@code 1}).
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion;
     * {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)} must be a
     * unit dual quaternion; {@code t} must lie in {@code [0, 1]}.
     *
     * @param otherRX the {@code rX} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherRY the {@code rY} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherRZ the {@code rZ} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherRW the {@code rW} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDX the {@code dX} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDY the {@code dY} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDZ the {@code dZ} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDW the {@code dW} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat dlb(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, double t, @Mutated DoubleDualQuat dest) {
        if (org.joml2.internal.FmaSwitch.ON) return dlb_fma(otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW, t, dest);
        return dlb_mulAdd(otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW, t, dest);
    }

    /** {@code dlb} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat dlb_fma(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, double t, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 1.0 - t;
        double _t10 = java.lang.Math.fma(otherRX, sd[0], otherRY * sd[1]) + java.lang.Math.fma(otherRZ, sd[2], otherRW * sd[3]) < 0.0 ? -t : t;
        double _t11 = java.lang.Math.fma(otherRX, _t10, sd[0] * _t0);
        double _t12 = java.lang.Math.fma(otherRY, _t10, sd[1] * _t0);
        double _t13 = java.lang.Math.fma(otherRZ, _t10, sd[2] * _t0);
        double _t14 = java.lang.Math.fma(otherRW, _t10, sd[3] * _t0);
        double _t20 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t11, _t11, _t12 * _t12) + java.lang.Math.fma(_t13, _t13, _t14 * _t14));
        double _t21 = _t0 * _t20;
        double _t22 = _t20 * _t10;
        dd[0] = _t11 * _t20;
        dd[1] = _t12 * _t20;
        dd[2] = _t13 * _t20;
        dd[3] = _t14 * _t20;
        dd[4] = java.lang.Math.fma(otherDX, _t22, sd[4] * _t21);
        dd[5] = java.lang.Math.fma(otherDY, _t22, sd[5] * _t21);
        dd[6] = java.lang.Math.fma(otherDZ, _t22, sd[6] * _t21);
        dd[7] = java.lang.Math.fma(otherDW, _t22, sd[7] * _t21);
        return dest;
    }

    /** {@code dlb} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat dlb_mulAdd(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, double t, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 1.0 - t;
        double _t10 = otherRX * sd[0] + otherRY * sd[1] + (otherRZ * sd[2] + otherRW * sd[3]) < 0.0 ? -t : t;
        double _t11 = otherRX * _t10 + sd[0] * _t0;
        double _t12 = otherRY * _t10 + sd[1] * _t0;
        double _t13 = otherRZ * _t10 + sd[2] * _t0;
        double _t14 = otherRW * _t10 + sd[3] * _t0;
        double _t20 = 1.0 / java.lang.Math.sqrt(_t11 * _t11 + _t12 * _t12 + (_t13 * _t13 + _t14 * _t14));
        double _t21 = _t0 * _t20;
        double _t22 = _t20 * _t10;
        dd[0] = _t11 * _t20;
        dd[1] = _t12 * _t20;
        dd[2] = _t13 * _t20;
        dd[3] = _t14 * _t20;
        dd[4] = otherDX * _t22 + sd[4] * _t21;
        dd[5] = otherDY * _t22 + sd[5] * _t21;
        dd[6] = otherDZ * _t22 + sd[6] * _t21;
        dd[7] = otherDW * _t22 + sd[7] * _t21;
        return dest;
    }

    /**
     * Linearly interpolate between this dual quaternion and {@code other} using the interpolation
     * factor {@code t} and store the result in {@code dest}.
     * <p>
     * The interpolation starts at this dual quaternion (interpolation factor {@code 0}) and ends at
     * {@code other} (interpolation factor {@code 1}). Each linearly interpolated component is
     * {@code this + (other - this) * t}, as in JOML and glMatrix: monotone in {@code t} and exact
     * at {@code 0}, but at {@code 1} exact only up to the rounding of {@code other - this}, which
     * shows when this component is much larger in magnitude than the other one (1e17 towards 1 ends
     * at 0).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the dual quaternion to interpolate towards
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat lerp(DoubleDualQuatR other, double t, @Mutated DoubleDualQuat dest) {
        double[] otherData = ((DoubleDualQuatImpl) other).data;
        double otherRX = otherData[0];
        double otherRY = otherData[1];
        double otherRZ = otherData[2];
        double otherRW = otherData[3];
        double otherDX = otherData[4];
        double otherDY = otherData[5];
        double otherDZ = otherData[6];
        double otherDW = otherData[7];
        if (!org.joml2.internal.FmaSwitch.ON) return lerp_mulAdd(otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW, t, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        dd[0] = java.lang.Math.fma(t, otherRX - sd[0], sd[0]);
        dd[1] = java.lang.Math.fma(t, otherRY - sd[1], sd[1]);
        dd[2] = java.lang.Math.fma(t, otherRZ - sd[2], sd[2]);
        dd[3] = java.lang.Math.fma(t, otherRW - sd[3], sd[3]);
        dd[4] = java.lang.Math.fma(t, otherDX - sd[4], sd[4]);
        dd[5] = java.lang.Math.fma(t, otherDY - sd[5], sd[5]);
        dd[6] = java.lang.Math.fma(t, otherDZ - sd[6], sd[6]);
        dd[7] = java.lang.Math.fma(t, otherDW - sd[7], sd[7]);
        return dest;
    }

    /**
     * Linearly interpolate between this dual quaternion and ({@code otherRX}, {@code otherRY},
     * {@code otherRZ}, {@code otherRW}, {@code otherDX}, {@code otherDY}, {@code otherDZ},
     * {@code otherDW}) using the interpolation factor {@code t} and store the result in
     * {@code dest}.
     * <p>
     * The interpolation starts at this dual quaternion (interpolation factor {@code 0}) and ends at
     * ({@code otherRX}, {@code otherRY}, {@code otherRZ}, {@code otherRW}, {@code otherDX},
     * {@code otherDY}, {@code otherDZ}, {@code otherDW}) (interpolation factor {@code 1}). Each
     * linearly interpolated component is {@code this + (other - this) * t}, as in JOML and
     * glMatrix: monotone in {@code t} and exact at {@code 0}, but at {@code 1} exact only up to the
     * rounding of {@code other - this}, which shows when this component is much larger in magnitude
     * than the other one (1e17 towards 1 ends at 0).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param otherRX the {@code rX} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherRY the {@code rY} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherRZ the {@code rZ} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherRW the {@code rW} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDX the {@code dX} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDY the {@code dY} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDZ the {@code dZ} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDW the {@code dW} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat lerp(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, double t, @Mutated DoubleDualQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return lerp_mulAdd(otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW, t, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        dd[0] = java.lang.Math.fma(t, otherRX - sd[0], sd[0]);
        dd[1] = java.lang.Math.fma(t, otherRY - sd[1], sd[1]);
        dd[2] = java.lang.Math.fma(t, otherRZ - sd[2], sd[2]);
        dd[3] = java.lang.Math.fma(t, otherRW - sd[3], sd[3]);
        dd[4] = java.lang.Math.fma(t, otherDX - sd[4], sd[4]);
        dd[5] = java.lang.Math.fma(t, otherDY - sd[5], sd[5]);
        dd[6] = java.lang.Math.fma(t, otherDZ - sd[6], sd[6]);
        dd[7] = java.lang.Math.fma(t, otherDW - sd[7], sd[7]);
        return dest;
    }

    /** {@code lerp} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat lerp_mulAdd(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, double t, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        dd[0] = t * (otherRX - sd[0]) + sd[0];
        dd[1] = t * (otherRY - sd[1]) + sd[1];
        dd[2] = t * (otherRZ - sd[2]) + sd[2];
        dd[3] = t * (otherRW - sd[3]) + sd[3];
        dd[4] = t * (otherDX - sd[4]) + sd[4];
        dd[5] = t * (otherDY - sd[5]) + sd[5];
        dd[6] = t * (otherDZ - sd[6]) + sd[6];
        dd[7] = t * (otherDW - sd[7]) + sd[7];
        return dest;
    }

    /**
     * Screw-linearly interpolate between this dual quaternion and {@code other} using the
     * interpolation factor {@code t} and store the result in {@code dest}.
     * <p>
     * The interpolation starts at this dual quaternion (interpolation factor {@code 0}) and ends at
     * {@code other} (interpolation factor {@code 1}).
     * <p>
     * Valid input: {@code other} must be a unit dual quaternion; this dual quaternion must be a
     * unit dual quaternion; {@code t} must lie in {@code [0, 1]}.
     *
     * @param other the dual quaternion to interpolate towards
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat sclerp(DoubleDualQuatR other, double t, @Mutated DoubleDualQuat dest) {
        double[] otherData = ((DoubleDualQuatImpl) other).data;
        double otherRX = otherData[0];
        double otherRY = otherData[1];
        double otherRZ = otherData[2];
        double otherRW = otherData[3];
        double otherDX = otherData[4];
        double otherDY = otherData[5];
        double otherDZ = otherData[6];
        double otherDW = otherData[7];
        if (!org.joml2.internal.FmaSwitch.ON) return sclerp_mulAdd(otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW, t, dest);
        double[] sd = this.data;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _t2 = Math.min(t, 1.0 - t);
        double _t13 = java.lang.Math.fma(otherRW, _rd3, java.lang.Math.fma(otherRZ, _rd2, java.lang.Math.fma(otherRX, _rd0, otherRY * _rd1)));
        double _t17 = Math.min(java.lang.Math.abs(_t13), 0.9999999999999999);
        double _t21 = Math.acos(_t17) * _t2;
        double _t23 = Math.cosWithSin(_t21);
        double _t20 = 1.0 - _t17;
        double _t29 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t17, _t20, _t20));
        double _t31 = Math.sinWithCos(_t21) * _t29;
        return sclerp_sea9d2379_2_fma(otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW, t, dest, _rd0, _rd1, _rd2, _rd3, sd[4], sd[5], sd[6], sd[7], ((DoubleDualQuatImpl) dest).data, _t2, _t13, _t17, _t23, _t29, _t31, java.lang.Math.fma(-_t31, _t17, _t23));
    }

    /**
     * Screw-linearly interpolate between this dual quaternion and ({@code otherRX},
     * {@code otherRY}, {@code otherRZ}, {@code otherRW}, {@code otherDX}, {@code otherDY},
     * {@code otherDZ}, {@code otherDW}) using the interpolation factor {@code t} and store the
     * result in {@code dest}.
     * <p>
     * The interpolation starts at this dual quaternion (interpolation factor {@code 0}) and ends at
     * ({@code otherRX}, {@code otherRY}, {@code otherRZ}, {@code otherRW}, {@code otherDX},
     * {@code otherDY}, {@code otherDZ}, {@code otherDW}) (interpolation factor {@code 1}).
     * <p>
     * Valid input: {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * must be a unit dual quaternion; this dual quaternion must be a unit dual quaternion;
     * {@code t} must lie in {@code [0, 1]}.
     *
     * @param otherRX the {@code rX} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherRY the {@code rY} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherRZ the {@code rZ} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherRW the {@code rW} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDX the {@code dX} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDY the {@code dY} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDZ the {@code dZ} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDW the {@code dW} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat sclerp(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, double t, @Mutated DoubleDualQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return sclerp_mulAdd(otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW, t, dest);
        double[] sd = this.data;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _t2 = Math.min(t, 1.0 - t);
        double _t13 = java.lang.Math.fma(otherRW, _rd3, java.lang.Math.fma(otherRZ, _rd2, java.lang.Math.fma(otherRX, _rd0, otherRY * _rd1)));
        double _t17 = Math.min(java.lang.Math.abs(_t13), 0.9999999999999999);
        double _t21 = Math.acos(_t17) * _t2;
        double _t23 = Math.cosWithSin(_t21);
        double _t20 = 1.0 - _t17;
        double _t29 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t17, _t20, _t20));
        double _t31 = Math.sinWithCos(_t21) * _t29;
        return sclerp_sea9d2379_2_fma(otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW, t, dest, _rd0, _rd1, _rd2, _rd3, sd[4], sd[5], sd[6], sd[7], ((DoubleDualQuatImpl) dest).data, _t2, _t13, _t17, _t23, _t29, _t31, java.lang.Math.fma(-_t31, _t17, _t23));
    }

    /** {@code sclerp} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat sclerp_mulAdd(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, double t, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _t2 = Math.min(t, 1.0 - t);
        double _t13 = otherRW * _rd3 + (otherRZ * _rd2 + (otherRX * _rd0 + otherRY * _rd1));
        double _t17 = Math.min(java.lang.Math.abs(_t13), 0.9999999999999999);
        double _t21 = Math.acos(_t17) * _t2;
        double _t23 = Math.cosWithSin(_t21);
        double _t29 = 1.0 / java.lang.Math.sqrt((1.0 - _t17) * (_t17 + 1));
        double _t31 = Math.sinWithCos(_t21) * _t29;
        return sclerp_sea9d2379_2_mulAdd(otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW, t, dest, _rd0, _rd1, _rd2, _rd3, sd[4], sd[5], sd[6], sd[7], ((DoubleDualQuatImpl) dest).data, _t2, _t13, _t17, _t23, _t29, _t31, _t23 - _t31 * _t17);
    }

    /** Part 1 of {@code sclerp}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat sclerp_sea9d2379_1_fma(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, DoubleDualQuat dest, double _rd0, double _rd1, double _rd2, double _rd3, double _ld0, double _ld1, double _ld2, double _ld3, double[] dd, double _t37, double _t39, double _t43, double _t44) {
        dd[0] = java.lang.Math.fma(otherRX, _t39, _rd0 * _t37);
        dd[1] = java.lang.Math.fma(otherRY, _t39, _rd1 * _t37);
        dd[2] = java.lang.Math.fma(otherRZ, _t39, _rd2 * _t37);
        dd[3] = java.lang.Math.fma(otherRW, _t39, _rd3 * _t37);
        dd[4] = java.lang.Math.fma(otherDX, _t39, java.lang.Math.fma(_ld0, _t37, java.lang.Math.fma(otherRX, _t43, _rd0 * _t44)));
        dd[5] = java.lang.Math.fma(otherDY, _t39, java.lang.Math.fma(_ld1, _t37, java.lang.Math.fma(otherRY, _t43, _rd1 * _t44)));
        dd[6] = java.lang.Math.fma(otherDZ, _t39, java.lang.Math.fma(_ld2, _t37, java.lang.Math.fma(otherRZ, _t43, _rd2 * _t44)));
        dd[7] = java.lang.Math.fma(otherDW, _t39, java.lang.Math.fma(_ld3, _t37, java.lang.Math.fma(otherRW, _t43, _rd3 * _t44)));
        return dest;
    }

    /** Part 1 of {@code sclerp}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat sclerp_sea9d2379_1_mulAdd(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, DoubleDualQuat dest, double _rd0, double _rd1, double _rd2, double _rd3, double _ld0, double _ld1, double _ld2, double _ld3, double[] dd, double _t37, double _t39, double _t43, double _t44) {
        dd[0] = otherRX * _t39 + _rd0 * _t37;
        dd[1] = otherRY * _t39 + _rd1 * _t37;
        dd[2] = otherRZ * _t39 + _rd2 * _t37;
        dd[3] = otherRW * _t39 + _rd3 * _t37;
        dd[4] = otherDX * _t39 + (_ld0 * _t37 + (otherRX * _t43 + _rd0 * _t44));
        dd[5] = otherDY * _t39 + (_ld1 * _t37 + (otherRY * _t43 + _rd1 * _t44));
        dd[6] = otherDZ * _t39 + (_ld2 * _t37 + (otherRZ * _t43 + _rd2 * _t44));
        dd[7] = otherDW * _t39 + (_ld3 * _t37 + (otherRW * _t43 + _rd3 * _t44));
        return dest;
    }

    /** Piece 2 of {@code sclerp}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat sclerp_sea9d2379_2_fma(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, double t, DoubleDualQuat dest, double _rd0, double _rd1, double _rd2, double _rd3, double _ld0, double _ld1, double _ld2, double _ld3, double[] dd, double _t2, double _t13, double _t17, double _t23, double _t29, double _t31, double _t32) {
        double _t36, _t37;
        if (t < 0.5) {
            _t36 = _t31;
            _t37 = _t32;
        } else {
            _t36 = _t32;
            _t37 = _t31;
        }
        double _t26 = java.lang.Math.fma(otherDX, _rd0, otherDY * _rd1) + java.lang.Math.fma(otherDZ, _rd2, otherDW * _rd3) + (java.lang.Math.fma(otherRX, _ld0, otherRY * _ld1) + java.lang.Math.fma(otherRZ, _ld2, otherRW * _ld3));
        double _t38 = java.lang.Math.fma(_t31, _t17, -(_t23 * _t2)) * _t29 * _t29;
        double _t40 = java.lang.Math.fma(-_t38, _t17, java.lang.Math.fma(_t31, _t2, -_t31));
        double _t43, _t44;
        if (t < 0.5) {
            _t43 = _t26 * _t38;
            _t44 = _t40 * (_t13 < 0.0 ? -_t26 : _t26);
        } else {
            _t43 = _t26 * _t40;
            _t44 = _t38 * (_t13 < 0.0 ? -_t26 : _t26);
        }
        return sclerp_sea9d2379_1_fma(otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW, dest, _rd0, _rd1, _rd2, _rd3, _ld0, _ld1, _ld2, _ld3, dd, _t37, _t13 < 0.0 ? -_t36 : _t36, _t43, _t44);
    }

    /** Piece 2 of {@code sclerp}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat sclerp_sea9d2379_2_mulAdd(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, double t, DoubleDualQuat dest, double _rd0, double _rd1, double _rd2, double _rd3, double _ld0, double _ld1, double _ld2, double _ld3, double[] dd, double _t2, double _t13, double _t17, double _t23, double _t29, double _t31, double _t32) {
        double _t36, _t37;
        if (t < 0.5) {
            _t36 = _t31;
            _t37 = _t32;
        } else {
            _t36 = _t32;
            _t37 = _t31;
        }
        double _t26 = otherDX * _rd0 + otherDY * _rd1 + (otherDZ * _rd2 + otherDW * _rd3) + (otherRX * _ld0 + otherRY * _ld1 + (otherRZ * _ld2 + otherRW * _ld3));
        double _t38 = (_t31 * _t17 - _t23 * _t2) * _t29 * _t29;
        double _t40 = _t31 * (_t2 - 1) - _t38 * _t17;
        double _t43, _t44;
        if (t < 0.5) {
            _t43 = _t26 * _t38;
            _t44 = _t40 * (_t13 < 0.0 ? -_t26 : _t26);
        } else {
            _t43 = _t26 * _t40;
            _t44 = _t38 * (_t13 < 0.0 ? -_t26 : _t26);
        }
        return sclerp_sea9d2379_1_mulAdd(otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW, dest, _rd0, _rd1, _rd2, _rd3, _ld0, _ld1, _ld2, _ld3, dd, _t37, _t13 < 0.0 ? -_t36 : _t36, _t43, _t44);
    }

    /**
     * Multiply this dual quaternion by {@code other} and store the result in {@code dest}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this dual quaternion and {@code R} is the
     * other operand. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the right operand
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat mul(DoubleDualQuatR other, @Mutated DoubleDualQuat dest) {
        double[] otherData = ((DoubleDualQuatImpl) other).data;
        return mul(otherData[0], otherData[1], otherData[2], otherData[3], otherData[4], otherData[5], otherData[6], otherData[7], dest);
    }

    /**
     * Multiply this dual quaternion by ({@code otherRX}, {@code otherRY}, {@code otherRZ},
     * {@code otherRW}, {@code otherDX}, {@code otherDY}, {@code otherDZ}, {@code otherDW}) and
     * store the result in {@code dest}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this dual quaternion and {@code R} is the
     * other operand. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param otherRX the {@code rX} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherRY the {@code rY} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherRZ the {@code rZ} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherRW the {@code rW} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDX the {@code dX} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDY the {@code dY} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDZ the {@code dZ} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDW the {@code dW} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat mul(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, @Mutated DoubleDualQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return mul_mulAdd(otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = java.lang.Math.fma(otherRX, _rd3, otherRW * _rd0) + java.lang.Math.fma(otherRZ, _rd1, -otherRY * _rd2);
        dd[1] = java.lang.Math.fma(otherRX, _rd2, otherRW * _rd1) + java.lang.Math.fma(otherRY, _rd3, otherRZ * -_rd0);
        dd[2] = java.lang.Math.fma(otherRY, _rd0, otherRZ * _rd3) + java.lang.Math.fma(otherRW, _rd2, -otherRX * _rd1);
        dd[3] = java.lang.Math.fma(otherRW, _rd3, otherRX * -_rd0) - java.lang.Math.fma(otherRY, _rd1, otherRZ * _rd2);
        dd[4] = java.lang.Math.fma(otherRX, _rd7, otherRW * _rd4) + java.lang.Math.fma(otherRZ, _rd5, -otherRY * _rd6) + (java.lang.Math.fma(otherDX, _rd3, otherDW * _rd0) + java.lang.Math.fma(otherDZ, _rd1, otherDY * -_rd2));
        return mul_sc0028309_1_fma(otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW, dest, dd, _rd0, _rd1, _rd2, _rd3, _rd4, _rd5, _rd6, _rd7);
    }

    /** {@code mul} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat mul_mulAdd(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = otherRX * _rd3 + otherRW * _rd0 + (otherRZ * _rd1 - otherRY * _rd2);
        dd[1] = otherRX * _rd2 + otherRW * _rd1 + (otherRY * _rd3 - otherRZ * _rd0);
        dd[2] = otherRY * _rd0 + otherRZ * _rd3 + (otherRW * _rd2 - otherRX * _rd1);
        dd[3] = otherRW * _rd3 - otherRX * _rd0 - (otherRY * _rd1 + otherRZ * _rd2);
        dd[4] = otherRX * _rd7 + otherRW * _rd4 + (otherRZ * _rd5 - otherRY * _rd6) + (otherDX * _rd3 + otherDW * _rd0 + (otherDZ * _rd1 - otherDY * _rd2));
        return mul_sc0028309_1_mulAdd(otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW, dest, dd, _rd0, _rd1, _rd2, _rd3, _rd4, _rd5, _rd6, _rd7);
    }

    /** Piece 2 of {@code mul}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat mul_sc0028309_1_fma(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, DoubleDualQuat dest, double[] dd, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5, double _rd6, double _rd7) {
        dd[5] = java.lang.Math.fma(otherRX, _rd6, otherRW * _rd5) + java.lang.Math.fma(otherRY, _rd7, -otherRZ * _rd4) + (java.lang.Math.fma(otherDX, _rd2, otherDW * _rd1) + java.lang.Math.fma(otherDY, _rd3, otherDZ * -_rd0));
        dd[6] = java.lang.Math.fma(otherRY, _rd4, otherRZ * _rd7) + java.lang.Math.fma(otherRW, _rd6, -otherRX * _rd5) + (java.lang.Math.fma(otherDY, _rd0, otherDZ * _rd3) + java.lang.Math.fma(otherDW, _rd2, otherDX * -_rd1));
        dd[7] = java.lang.Math.fma(otherRW, _rd7, -otherRX * _rd4) + java.lang.Math.fma(-otherRZ, _rd6, -otherRY * _rd5) + (java.lang.Math.fma(otherDW, _rd3, otherDX * -_rd0) + java.lang.Math.fma(otherDZ, -_rd2, otherDY * -_rd1));
        return dest;
    }

    /** Piece 2 of {@code mul}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat mul_sc0028309_1_mulAdd(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, DoubleDualQuat dest, double[] dd, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5, double _rd6, double _rd7) {
        dd[5] = otherRX * _rd6 + otherRW * _rd5 + (otherRY * _rd7 - otherRZ * _rd4) + (otherDX * _rd2 + otherDW * _rd1 + (otherDY * _rd3 - otherDZ * _rd0));
        dd[6] = otherRY * _rd4 + otherRZ * _rd7 + (otherRW * _rd6 - otherRX * _rd5) + (otherDY * _rd0 + otherDZ * _rd3 + (otherDW * _rd2 - otherDX * _rd1));
        dd[7] = otherRW * _rd7 - otherRX * _rd4 + (-otherRZ * _rd6 - otherRY * _rd5) + (otherDW * _rd3 - otherDX * _rd0 + (otherDZ * -_rd2 - otherDY * _rd1));
        return dest;
    }

    /**
     * Multiply this dual quaternion on the left by {@code other} and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code R * Q}, where {@code Q} is this dual quaternion and {@code R} is the
     * other operand. In {@code R * Q * v}, {@code R} acts last.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the left operand
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat preMul(DoubleDualQuatR other, @Mutated DoubleDualQuat dest) {
        double[] otherData = ((DoubleDualQuatImpl) other).data;
        return preMul(otherData[0], otherData[1], otherData[2], otherData[3], otherData[4], otherData[5], otherData[6], otherData[7], dest);
    }

    /**
     * Multiply this dual quaternion on the left by ({@code otherRX}, {@code otherRY},
     * {@code otherRZ}, {@code otherRW}, {@code otherDX}, {@code otherDY}, {@code otherDZ},
     * {@code otherDW}) and store the result in {@code dest}.
     * <p>
     * The result is {@code R * Q}, where {@code Q} is this dual quaternion and {@code R} is the
     * other operand. In {@code R * Q * v}, {@code R} acts last.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param otherRX the {@code rX} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherRY the {@code rY} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherRZ the {@code rZ} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherRW the {@code rW} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDX the {@code dX} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDY the {@code dY} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDZ the {@code dZ} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDW the {@code dW} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat preMul(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, @Mutated DoubleDualQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return preMul_mulAdd(otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = java.lang.Math.fma(otherRX, _rd3, otherRW * _rd0) + java.lang.Math.fma(otherRY, _rd2, -otherRZ * _rd1);
        dd[1] = java.lang.Math.fma(otherRY, _rd3, otherRZ * _rd0) + java.lang.Math.fma(otherRW, _rd1, -otherRX * _rd2);
        dd[2] = java.lang.Math.fma(otherRX, _rd1, otherRW * _rd2) + java.lang.Math.fma(otherRZ, _rd3, -otherRY * _rd0);
        dd[3] = java.lang.Math.fma(otherRW, _rd3, -otherRX * _rd0) - java.lang.Math.fma(otherRY, _rd1, otherRZ * _rd2);
        dd[4] = java.lang.Math.fma(otherRX, _rd7, otherRW * _rd4) + java.lang.Math.fma(otherRY, _rd6, -otherRZ * _rd5) + (java.lang.Math.fma(otherDX, _rd3, otherDW * _rd0) + java.lang.Math.fma(otherDY, _rd2, otherDZ * -_rd1));
        return preMul_s8abe26fa_1_fma(otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW, dest, dd, _rd0, _rd1, _rd2, _rd3, _rd4, _rd5, _rd6, _rd7);
    }

    /** {@code preMul} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat preMul_mulAdd(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = otherRX * _rd3 + otherRW * _rd0 + (otherRY * _rd2 - otherRZ * _rd1);
        dd[1] = otherRY * _rd3 + otherRZ * _rd0 + (otherRW * _rd1 - otherRX * _rd2);
        dd[2] = otherRX * _rd1 + otherRW * _rd2 + (otherRZ * _rd3 - otherRY * _rd0);
        dd[3] = otherRW * _rd3 - otherRX * _rd0 - (otherRY * _rd1 + otherRZ * _rd2);
        dd[4] = otherRX * _rd7 + otherRW * _rd4 + (otherRY * _rd6 - otherRZ * _rd5) + (otherDX * _rd3 + otherDW * _rd0 + (otherDY * _rd2 - otherDZ * _rd1));
        return preMul_s8abe26fa_1_mulAdd(otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW, dest, dd, _rd0, _rd1, _rd2, _rd3, _rd4, _rd5, _rd6, _rd7);
    }

    /** Piece 2 of {@code preMul}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat preMul_s8abe26fa_1_fma(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, DoubleDualQuat dest, double[] dd, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5, double _rd6, double _rd7) {
        dd[5] = java.lang.Math.fma(otherRY, _rd7, otherRZ * _rd4) + java.lang.Math.fma(otherRW, _rd5, -otherRX * _rd6) + (java.lang.Math.fma(otherDY, _rd3, otherDZ * _rd0) + java.lang.Math.fma(otherDW, _rd1, otherDX * -_rd2));
        dd[6] = java.lang.Math.fma(otherRX, _rd5, otherRW * _rd6) + java.lang.Math.fma(otherRZ, _rd7, -otherRY * _rd4) + (java.lang.Math.fma(otherDX, _rd1, otherDW * _rd2) + java.lang.Math.fma(otherDZ, _rd3, otherDY * -_rd0));
        dd[7] = java.lang.Math.fma(otherRW, _rd7, -otherRX * _rd4) + java.lang.Math.fma(-otherRZ, _rd6, -otherRY * _rd5) + (java.lang.Math.fma(otherDW, _rd3, otherDX * -_rd0) + java.lang.Math.fma(otherDZ, -_rd2, otherDY * -_rd1));
        return dest;
    }

    /** Piece 2 of {@code preMul}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat preMul_s8abe26fa_1_mulAdd(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, DoubleDualQuat dest, double[] dd, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5, double _rd6, double _rd7) {
        dd[5] = otherRY * _rd7 + otherRZ * _rd4 + (otherRW * _rd5 - otherRX * _rd6) + (otherDY * _rd3 + otherDZ * _rd0 + (otherDW * _rd1 - otherDX * _rd2));
        dd[6] = otherRX * _rd5 + otherRW * _rd6 + (otherRZ * _rd7 - otherRY * _rd4) + (otherDX * _rd1 + otherDW * _rd2 + (otherDZ * _rd3 - otherDY * _rd0));
        dd[7] = otherRW * _rd7 - otherRX * _rd4 + (-otherRZ * _rd6 - otherRY * _rd5) + (otherDW * _rd3 - otherDX * _rd0 + (otherDZ * -_rd2 - otherDY * _rd1));
        return dest;
    }

    /**
     * Add {@code other} scaled by {@code weight} to this dual quaternion and store the result in
     * {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the dual quaternion to scale and add
     * @param weight the factor to scale {@code other} by before adding
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat addScaled(DoubleDualQuatR other, double weight, @Mutated DoubleDualQuat dest) {
        double[] otherData = ((DoubleDualQuatImpl) other).data;
        return addScaled(otherData[0], otherData[1], otherData[2], otherData[3], otherData[4], otherData[5], otherData[6], otherData[7], weight, dest);
    }

    /**
     * Add ({@code otherRX}, {@code otherRY}, {@code otherRZ}, {@code otherRW}, {@code otherDX},
     * {@code otherDY}, {@code otherDZ}, {@code otherDW}) scaled by {@code weight} to this dual
     * quaternion and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param otherRX the {@code rX} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherRY the {@code rY} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherRZ the {@code rZ} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherRW the {@code rW} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDX the {@code dX} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDY the {@code dY} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDZ the {@code dZ} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDW the {@code dW} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param weight the factor to scale ({@code otherRX}, {@code otherRY}, {@code otherRZ},
     *        {@code otherRW}, {@code otherDX}, {@code otherDY}, {@code otherDZ}, {@code otherDW})
     *        by before adding
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat addScaled(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, double weight, @Mutated DoubleDualQuat dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double[] sd = this.data;
            double[] dd = ((DoubleDualQuatImpl) dest).data;
            dd[0] = java.lang.Math.fma(weight, otherRX, sd[0]);
            dd[1] = java.lang.Math.fma(weight, otherRY, sd[1]);
            dd[2] = java.lang.Math.fma(weight, otherRZ, sd[2]);
            dd[3] = java.lang.Math.fma(weight, otherRW, sd[3]);
            dd[4] = java.lang.Math.fma(weight, otherDX, sd[4]);
            dd[5] = java.lang.Math.fma(weight, otherDY, sd[5]);
            dd[6] = java.lang.Math.fma(weight, otherDZ, sd[6]);
            dd[7] = java.lang.Math.fma(weight, otherDW, sd[7]);
            return dest;
        } else {
            double[] sd = this.data;
            double[] dd = ((DoubleDualQuatImpl) dest).data;
            dd[0] = weight * otherRX + sd[0];
            dd[1] = weight * otherRY + sd[1];
            dd[2] = weight * otherRZ + sd[2];
            dd[3] = weight * otherRW + sd[3];
            dd[4] = weight * otherDX + sd[4];
            dd[5] = weight * otherDY + sd[5];
            dd[6] = weight * otherDZ + sd[6];
            dd[7] = weight * otherDW + sd[7];
            return dest;
        }
    }

    /**
     * Conjugate both parts of this dual quaternion (the inverse for a unit dual quaternion) and
     * store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat conjugate(@Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        dd[0] = -sd[0];
        dd[1] = -sd[1];
        dd[2] = -sd[2];
        dd[3] = sd[3];
        dd[4] = -sd[4];
        dd[5] = -sd[5];
        dd[6] = -sd[6];
        dd[7] = sd[7];
        return dest;
    }

    /**
     * Find the rigid transformation {@code D} that satisfies {@code this * D = other}
     * ({@code D = this^-1 * other}) and store the result in {@code dest}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param other the target dual quaternion, reached by composing this dual quaternion with the
     *        result
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat difference(DoubleDualQuatR other, @Mutated DoubleDualQuat dest) {
        double[] otherData = ((DoubleDualQuatImpl) other).data;
        return difference(otherData[0], otherData[1], otherData[2], otherData[3], otherData[4], otherData[5], otherData[6], otherData[7], dest);
    }

    /**
     * Find the rigid transformation {@code D} that satisfies
     * {@code this * D = (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * ({@code D = this^-1 * (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)})
     * and store the result in {@code dest}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param otherRX the {@code rX} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherRY the {@code rY} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherRZ the {@code rZ} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherRW the {@code rW} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDX the {@code dX} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDY the {@code dY} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDZ the {@code dZ} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDW the {@code dW} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat difference(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, @Mutated DoubleDualQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return difference_mulAdd(otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = -otherRX;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = java.lang.Math.fma(otherRX, _rd3, -otherRW * _rd0) + java.lang.Math.fma(otherRY, _rd2, otherRZ * -_rd1);
        dd[1] = java.lang.Math.fma(otherRY, _rd3, otherRZ * _rd0) + java.lang.Math.fma(_t0, _rd2, -otherRW * _rd1);
        dd[2] = java.lang.Math.fma(otherRX, _rd1, -otherRW * _rd2) + java.lang.Math.fma(otherRZ, _rd3, otherRY * -_rd0);
        dd[3] = java.lang.Math.fma(otherRX, _rd0, otherRW * _rd3) - java.lang.Math.fma(otherRZ, -_rd2, otherRY * -_rd1);
        return difference_sb481444_1_fma(otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW, dest, dd, _t0, _rd0, _rd1, _rd2, _rd3, _rd4, _rd5, _rd6, _rd7);
    }

    /** {@code difference} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat difference_mulAdd(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = -otherRX;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = otherRX * _rd3 - otherRW * _rd0 + (otherRY * _rd2 - otherRZ * _rd1);
        dd[1] = otherRY * _rd3 + otherRZ * _rd0 + (_t0 * _rd2 - otherRW * _rd1);
        dd[2] = otherRX * _rd1 - otherRW * _rd2 + (otherRZ * _rd3 - otherRY * _rd0);
        dd[3] = otherRX * _rd0 + otherRW * _rd3 - (otherRZ * -_rd2 - otherRY * _rd1);
        return difference_sb481444_1_mulAdd(otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW, dest, dd, _t0, _rd0, _rd1, _rd2, _rd3, _rd4, _rd5, _rd6, _rd7);
    }

    /** Piece 2 of {@code difference}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat difference_sb481444_1_fma(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, DoubleDualQuat dest, double[] dd, double _t0, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5, double _rd6, double _rd7) {
        dd[4] = java.lang.Math.fma(otherRX, _rd7, -otherRW * _rd4) + java.lang.Math.fma(otherRY, _rd6, -(otherRZ * _rd5)) + (java.lang.Math.fma(otherDX, _rd3, otherDW * -_rd0) + java.lang.Math.fma(otherDY, _rd2, otherDZ * -_rd1));
        dd[5] = java.lang.Math.fma(otherRY, _rd7, otherRZ * _rd4) + java.lang.Math.fma(_t0, _rd6, -otherRW * _rd5) + (java.lang.Math.fma(otherDY, _rd3, otherDZ * _rd0) + java.lang.Math.fma(otherDX, -_rd2, otherDW * -_rd1));
        dd[6] = java.lang.Math.fma(otherRX, _rd5, -otherRW * _rd6) + java.lang.Math.fma(otherRZ, _rd7, -(otherRY * _rd4)) + (java.lang.Math.fma(otherDX, _rd1, otherDW * -_rd2) + java.lang.Math.fma(otherDZ, _rd3, otherDY * -_rd0));
        dd[7] = java.lang.Math.fma(otherRX, _rd4, otherRW * _rd7) + java.lang.Math.fma(otherRY, _rd5, otherRZ * _rd6) + (java.lang.Math.fma(otherDX, _rd0, otherDW * _rd3) + java.lang.Math.fma(otherDY, _rd1, otherDZ * _rd2));
        return dest;
    }

    /** Piece 2 of {@code difference}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat difference_sb481444_1_mulAdd(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, DoubleDualQuat dest, double[] dd, double _t0, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5, double _rd6, double _rd7) {
        dd[4] = otherRX * _rd7 - otherRW * _rd4 + (otherRY * _rd6 - otherRZ * _rd5) + (otherDX * _rd3 - otherDW * _rd0 + (otherDY * _rd2 - otherDZ * _rd1));
        dd[5] = otherRY * _rd7 + otherRZ * _rd4 + (_t0 * _rd6 - otherRW * _rd5) + (otherDY * _rd3 + otherDZ * _rd0 + (otherDX * -_rd2 - otherDW * _rd1));
        dd[6] = otherRX * _rd5 - otherRW * _rd6 + (otherRZ * _rd7 - otherRY * _rd4) + (otherDX * _rd1 - otherDW * _rd2 + (otherDZ * _rd3 - otherDY * _rd0));
        dd[7] = otherRX * _rd4 + otherRW * _rd7 + (otherRY * _rd5 + otherRZ * _rd6) + (otherDX * _rd0 + otherDW * _rd3 + (otherDY * _rd1 + otherDZ * _rd2));
        return dest;
    }

    /**
     * Compute the dot product of this dual quaternion and {@code other}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the other operand of the dot product
     * @return the dot product of this dual quaternion and {@code other}
     */
    public double dot(DoubleDualQuatR other) {
        double[] otherData = ((DoubleDualQuatImpl) other).data;
        double otherRX = otherData[0];
        double otherRY = otherData[1];
        double otherRZ = otherData[2];
        double otherRW = otherData[3];
        double otherDX = otherData[4];
        double otherDY = otherData[5];
        double otherDZ = otherData[6];
        double otherDW = otherData[7];
        if (org.joml2.internal.FmaSwitch.ON) {
            double[] sd = this.data;
            return java.lang.Math.fma(otherRX, sd[0], otherRY * sd[1]) + java.lang.Math.fma(otherRZ, sd[2], otherRW * sd[3]) + (java.lang.Math.fma(otherDX, sd[4], otherDY * sd[5]) + java.lang.Math.fma(otherDZ, sd[6], otherDW * sd[7]));
        } else {
            double[] sd = this.data;
            return otherRX * sd[0] + otherRY * sd[1] + (otherRZ * sd[2] + otherRW * sd[3]) + (otherDX * sd[4] + otherDY * sd[5] + (otherDZ * sd[6] + otherDW * sd[7]));
        }
    }

    /**
     * Compute the dot product of this dual quaternion and ({@code otherRX}, {@code otherRY},
     * {@code otherRZ}, {@code otherRW}, {@code otherDX}, {@code otherDY}, {@code otherDZ},
     * {@code otherDW}).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param otherRX the {@code rX} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherRY the {@code rY} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherRZ the {@code rZ} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherRW the {@code rW} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDX the {@code dX} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDY the {@code dY} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDZ the {@code dZ} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @param otherDW the {@code dW} component of the dual quaternion
     *        {@code (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * @return the dot product of this dual quaternion and ({@code otherRX}, {@code otherRY},
     *        {@code otherRZ}, {@code otherRW}, {@code otherDX}, {@code otherDY}, {@code otherDZ},
     *        {@code otherDW})
     */
    public double dot(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double[] sd = this.data;
            return java.lang.Math.fma(otherRX, sd[0], otherRY * sd[1]) + java.lang.Math.fma(otherRZ, sd[2], otherRW * sd[3]) + (java.lang.Math.fma(otherDX, sd[4], otherDY * sd[5]) + java.lang.Math.fma(otherDZ, sd[6], otherDW * sd[7]));
        } else {
            double[] sd = this.data;
            return otherRX * sd[0] + otherRY * sd[1] + (otherRZ * sd[2] + otherRW * sd[3]) + (otherDX * sd[4] + otherDY * sd[5] + (otherDZ * sd[6] + otherDW * sd[7]));
        }
    }

    /**
     * Compute the dual-number conjugate of this dual quaternion and store the result in
     * {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat dualConjugate(@Mutated DoubleDualQuat dest) {
        if (COL_NARROW) return dualConjugate_narrow(dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        DoubleVector.fromArray(COL_SPECIES, sd, 0).intoArray(dd, 0);
        dd[4] = -sd[4];
        dd[5] = -sd[5];
        dd[6] = -sd[6];
        dd[7] = -sd[7];
        return dest;
    }

    /**
     * Compute the exponential of this dual quaternion and store the result in {@code dest}.
     * <p>
     * Interpret the input as a screw motion generator like the one returned by {@code log}. Ignore
     * the scalar parts {@code rW} and {@code dW}, treating both as zero. The result is a unit dual
     * quaternion.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat exp(@Mutated DoubleDualQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return exp_mulAdd(dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t4 = java.lang.Math.fma(sd[2], sd[6], java.lang.Math.fma(sd[0], sd[4], sd[1] * sd[5]));
        double _t5 = java.lang.Math.fma(sd[0], sd[0], java.lang.Math.fma(sd[1], sd[1], java.lang.Math.fma(sd[2], sd[2], 1.232595164407831E-32)));
        double _t6 = java.lang.Math.sqrt(_t5);
        double _t9 = Math.cosWithSin(_t6);
        double _t11 = Math.sinWithCos(_t6) / _t6;
        double _sp0 = _t4 * (_t9 - _t11) / _t5;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        dd[0] = _rd0 * _t11;
        dd[1] = _rd1 * _t11;
        dd[2] = _rd2 * _t11;
        dd[3] = _t9;
        dd[4] = java.lang.Math.fma(sd[4], _t11, _rd0 * _sp0);
        dd[5] = java.lang.Math.fma(sd[5], _t11, _rd1 * _sp0);
        dd[6] = java.lang.Math.fma(sd[6], _t11, _rd2 * _sp0);
        dd[7] = -(_t4 * _t11);
        return dest;
    }

    /** {@code exp} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat exp_mulAdd(@Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t4 = sd[2] * sd[6] + (sd[0] * sd[4] + sd[1] * sd[5]);
        double _t5 = sd[0] * sd[0] + (sd[1] * sd[1] + (sd[2] * sd[2] + 1.232595164407831E-32));
        double _t6 = java.lang.Math.sqrt(_t5);
        double _t9 = Math.cosWithSin(_t6);
        double _t11 = Math.sinWithCos(_t6) / _t6;
        double _sp0 = _t4 * (_t9 - _t11) / _t5;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        dd[0] = _rd0 * _t11;
        dd[1] = _rd1 * _t11;
        dd[2] = _rd2 * _t11;
        dd[3] = _t9;
        dd[4] = sd[4] * _t11 + _rd0 * _sp0;
        dd[5] = sd[5] * _t11 + _rd1 * _sp0;
        dd[6] = sd[6] * _t11 + _rd2 * _sp0;
        dd[7] = -(_t4 * _t11);
        return dest;
    }

    /**
     * Get the dual part of this dual quaternion and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat getDual(@Mutated DoubleQuat dest) {
        if (COL_NARROW) return getDual_narrow(dest);
        double[] sd = this.data;
        double[] dd = ((DoubleQuatImpl) dest).data;
        DoubleVector.fromArray(COL_SPECIES, sd, 4).intoArray(dd, 0);
        return dest;
    }

    /**
     * Get the Euler angles in radians of this dual quaternion for rotations about the X, Y and Z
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
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesXYZ(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesXYZ_mulAdd(dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t4 = sd[1] * sd[2];
        double _t5 = sd[1] * sd[3];
        double _t6 = java.lang.Math.fma(-sd[0], sd[0], 0.5);
        double _t7 = java.lang.Math.fma(sd[0], sd[3], _t4);
        double _t8 = java.lang.Math.fma(sd[0], sd[3], -_t4);
        double _t9 = java.lang.Math.fma(-sd[1], sd[1], _t6);
        double _t10 = java.lang.Math.fma(-sd[2], sd[2], _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 1.9721522630525295E-31) {
            dd[0] = Math.atan2(_t7, _t10);
            dd[2] = 0.0;
        } else {
            dd[0] = Math.atan2(_t8, _t9);
            dd[2] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[0], sd[1], sd[2] * sd[3]), _t9, java.lang.Math.fma(sd[0], sd[2], -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
        }
        dd[1] = Math.atan2(java.lang.Math.fma(sd[0], sd[2], _t5), java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesXYZ_mulAdd(@Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t4 = sd[1] * sd[2];
        double _t5 = sd[1] * sd[3];
        double _t6 = 0.5 - sd[0] * sd[0];
        double _t7 = sd[0] * sd[3] + _t4;
        double _t8 = sd[0] * sd[3] - _t4;
        double _t9 = _t6 - sd[1] * sd[1];
        double _t10 = _t6 - sd[2] * sd[2];
        double _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 1.9721522630525295E-31) {
            dd[0] = Math.atan2(_t7, _t10);
            dd[2] = 0.0;
        } else {
            dd[0] = Math.atan2(_t8, _t9);
            dd[2] = Math.atan2((sd[0] * sd[1] + sd[2] * sd[3]) * _t9 + (sd[0] * sd[2] - _t5) * _t8, _t7 * _t8 + _t9 * _t10);
        }
        dd[1] = Math.atan2(sd[0] * sd[2] + _t5, java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the Euler angles in radians of this dual quaternion for rotations about the X, Y and Z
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
     * Valid input: this dual quaternion must be a unit dual quaternion; {@code epsilon} must lie in
     * {@code [0, 1)}.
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
        double _t4 = sd[1] * sd[2];
        double _t5 = sd[1] * sd[3];
        double _t6 = java.lang.Math.fma(-sd[0], sd[0], 0.5);
        double _t7 = java.lang.Math.fma(sd[0], sd[3], _t4);
        double _t8 = java.lang.Math.fma(sd[0], sd[3], -_t4);
        double _t9 = java.lang.Math.fma(-sd[1], sd[1], _t6);
        double _t10 = java.lang.Math.fma(-sd[2], sd[2], _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 0.25 * epsilon) {
            dd[0] = Math.atan2(_t7, _t10);
            dd[2] = 0.0;
        } else {
            dd[0] = Math.atan2(_t8, _t9);
            dd[2] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[0], sd[1], sd[2] * sd[3]), _t9, java.lang.Math.fma(sd[0], sd[2], -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
        }
        dd[1] = Math.atan2(java.lang.Math.fma(sd[0], sd[2], _t5), java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesXYZ_mulAdd(double epsilon, @Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t4 = sd[1] * sd[2];
        double _t5 = sd[1] * sd[3];
        double _t6 = 0.5 - sd[0] * sd[0];
        double _t7 = sd[0] * sd[3] + _t4;
        double _t8 = sd[0] * sd[3] - _t4;
        double _t9 = _t6 - sd[1] * sd[1];
        double _t10 = _t6 - sd[2] * sd[2];
        double _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 0.25 * epsilon) {
            dd[0] = Math.atan2(_t7, _t10);
            dd[2] = 0.0;
        } else {
            dd[0] = Math.atan2(_t8, _t9);
            dd[2] = Math.atan2((sd[0] * sd[1] + sd[2] * sd[3]) * _t9 + (sd[0] * sd[2] - _t5) * _t8, _t7 * _t8 + _t9 * _t10);
        }
        dd[1] = Math.atan2(sd[0] * sd[2] + _t5, java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the Euler angles in radians of this dual quaternion for rotations about the X, Z and Y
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
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesXZY(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesXZY_mulAdd(dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t1 = -sd[0];
        double _t4 = sd[1] * sd[2];
        double _t5 = sd[2] * sd[3];
        double _t6 = java.lang.Math.fma(_t1, sd[0], 0.5);
        double _t7 = java.lang.Math.fma(sd[0], sd[3], _t4);
        double _t8 = java.lang.Math.fma(sd[0], sd[3], -_t4);
        double _t9 = java.lang.Math.fma(-sd[2], sd[2], _t6);
        double _t10 = java.lang.Math.fma(-sd[1], sd[1], _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 1.9721522630525295E-31) {
            dd[0] = Math.atan2(_t8, _t10);
            dd[1] = 0.0;
        } else {
            dd[0] = Math.atan2(_t7, _t9);
            dd[1] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[0], sd[1], _t5), _t7, _t9 * java.lang.Math.fma(-sd[0], sd[2], sd[1] * sd[3])), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
        }
        dd[2] = Math.atan2(java.lang.Math.fma(_t1, sd[1], _t5), java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesXZY_mulAdd(@Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t1 = -sd[0];
        double _t4 = sd[1] * sd[2];
        double _t5 = sd[2] * sd[3];
        double _t6 = _t1 * sd[0] + 0.5;
        double _t7 = sd[0] * sd[3] + _t4;
        double _t8 = sd[0] * sd[3] - _t4;
        double _t9 = _t6 - sd[2] * sd[2];
        double _t10 = _t6 - sd[1] * sd[1];
        double _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 1.9721522630525295E-31) {
            dd[0] = Math.atan2(_t8, _t10);
            dd[1] = 0.0;
        } else {
            dd[0] = Math.atan2(_t7, _t9);
            dd[1] = Math.atan2((sd[0] * sd[1] + _t5) * _t7 + _t9 * (sd[1] * sd[3] - sd[0] * sd[2]), _t7 * _t8 + _t10 * _t9);
        }
        dd[2] = Math.atan2(_t1 * sd[1] + _t5, java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the Euler angles in radians of this dual quaternion for rotations about the X, Z and Y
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
     * Valid input: this dual quaternion must be a unit dual quaternion; {@code epsilon} must lie in
     * {@code [0, 1)}.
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
        double _t1 = -sd[0];
        double _t4 = sd[1] * sd[2];
        double _t5 = sd[2] * sd[3];
        double _t6 = java.lang.Math.fma(_t1, sd[0], 0.5);
        double _t7 = java.lang.Math.fma(sd[0], sd[3], _t4);
        double _t8 = java.lang.Math.fma(sd[0], sd[3], -_t4);
        double _t9 = java.lang.Math.fma(-sd[2], sd[2], _t6);
        double _t10 = java.lang.Math.fma(-sd[1], sd[1], _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 0.25 * epsilon) {
            dd[0] = Math.atan2(_t8, _t10);
            dd[1] = 0.0;
        } else {
            dd[0] = Math.atan2(_t7, _t9);
            dd[1] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[0], sd[1], _t5), _t7, _t9 * java.lang.Math.fma(-sd[0], sd[2], sd[1] * sd[3])), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
        }
        dd[2] = Math.atan2(java.lang.Math.fma(_t1, sd[1], _t5), java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesXZY_mulAdd(double epsilon, @Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t1 = -sd[0];
        double _t4 = sd[1] * sd[2];
        double _t5 = sd[2] * sd[3];
        double _t6 = _t1 * sd[0] + 0.5;
        double _t7 = sd[0] * sd[3] + _t4;
        double _t8 = sd[0] * sd[3] - _t4;
        double _t9 = _t6 - sd[2] * sd[2];
        double _t10 = _t6 - sd[1] * sd[1];
        double _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 0.25 * epsilon) {
            dd[0] = Math.atan2(_t8, _t10);
            dd[1] = 0.0;
        } else {
            dd[0] = Math.atan2(_t7, _t9);
            dd[1] = Math.atan2((sd[0] * sd[1] + _t5) * _t7 + _t9 * (sd[1] * sd[3] - sd[0] * sd[2]), _t7 * _t8 + _t10 * _t9);
        }
        dd[2] = Math.atan2(_t1 * sd[1] + _t5, java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the Euler angles in radians of this dual quaternion for rotations about the Y, X and Z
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
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesYXZ(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesYXZ_mulAdd(dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t0 = -sd[0];
        double _t4 = sd[1] * sd[2];
        double _t5 = sd[1] * sd[3];
        double _t6 = java.lang.Math.fma(-sd[1], sd[1], 0.5);
        double _t7 = java.lang.Math.fma(sd[0], sd[2], _t5);
        double _t8 = java.lang.Math.fma(_t0, sd[2], _t5);
        double _t9 = java.lang.Math.fma(_t0, sd[0], _t6);
        double _t10 = java.lang.Math.fma(-sd[2], sd[2], _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        dd[0] = Math.atan2(java.lang.Math.fma(sd[0], sd[3], -_t4), java.lang.Math.sqrt(_t12));
        if (_t12 <= 1.9721522630525295E-31) {
            dd[1] = Math.atan2(_t8, _t10);
            dd[2] = 0.0;
        } else {
            dd[1] = Math.atan2(_t7, _t9);
            dd[2] = Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(sd[0], sd[3], _t4), _t9 * java.lang.Math.fma(-sd[0], sd[1], sd[2] * sd[3])), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
        }
        return dest;
    }

    /** {@code getEulerAnglesYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesYXZ_mulAdd(@Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t0 = -sd[0];
        double _t4 = sd[1] * sd[2];
        double _t5 = sd[1] * sd[3];
        double _t6 = 0.5 - sd[1] * sd[1];
        double _t7 = sd[0] * sd[2] + _t5;
        double _t8 = _t0 * sd[2] + _t5;
        double _t9 = _t0 * sd[0] + _t6;
        double _t10 = _t6 - sd[2] * sd[2];
        double _t12 = _t7 * _t7 + _t9 * _t9;
        dd[0] = Math.atan2(sd[0] * sd[3] - _t4, java.lang.Math.sqrt(_t12));
        if (_t12 <= 1.9721522630525295E-31) {
            dd[1] = Math.atan2(_t8, _t10);
            dd[2] = 0.0;
        } else {
            dd[1] = Math.atan2(_t7, _t9);
            dd[2] = Math.atan2(_t7 * (sd[0] * sd[3] + _t4) + _t9 * (sd[2] * sd[3] - sd[0] * sd[1]), _t7 * _t8 + _t9 * _t10);
        }
        return dest;
    }

    /**
     * Get the Euler angles in radians of this dual quaternion for rotations about the Y, X and Z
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
     * Valid input: this dual quaternion must be a unit dual quaternion; {@code epsilon} must lie in
     * {@code [0, 1)}.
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
        double _t0 = -sd[0];
        double _t4 = sd[1] * sd[2];
        double _t5 = sd[1] * sd[3];
        double _t6 = java.lang.Math.fma(-sd[1], sd[1], 0.5);
        double _t7 = java.lang.Math.fma(sd[0], sd[2], _t5);
        double _t8 = java.lang.Math.fma(_t0, sd[2], _t5);
        double _t9 = java.lang.Math.fma(_t0, sd[0], _t6);
        double _t10 = java.lang.Math.fma(-sd[2], sd[2], _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        dd[0] = Math.atan2(java.lang.Math.fma(sd[0], sd[3], -_t4), java.lang.Math.sqrt(_t12));
        if (_t12 <= 0.25 * epsilon) {
            dd[1] = Math.atan2(_t8, _t10);
            dd[2] = 0.0;
        } else {
            dd[1] = Math.atan2(_t7, _t9);
            dd[2] = Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(sd[0], sd[3], _t4), _t9 * java.lang.Math.fma(-sd[0], sd[1], sd[2] * sd[3])), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
        }
        return dest;
    }

    /** {@code getEulerAnglesYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesYXZ_mulAdd(double epsilon, @Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t0 = -sd[0];
        double _t4 = sd[1] * sd[2];
        double _t5 = sd[1] * sd[3];
        double _t6 = 0.5 - sd[1] * sd[1];
        double _t7 = sd[0] * sd[2] + _t5;
        double _t8 = _t0 * sd[2] + _t5;
        double _t9 = _t0 * sd[0] + _t6;
        double _t10 = _t6 - sd[2] * sd[2];
        double _t12 = _t7 * _t7 + _t9 * _t9;
        dd[0] = Math.atan2(sd[0] * sd[3] - _t4, java.lang.Math.sqrt(_t12));
        if (_t12 <= 0.25 * epsilon) {
            dd[1] = Math.atan2(_t8, _t10);
            dd[2] = 0.0;
        } else {
            dd[1] = Math.atan2(_t7, _t9);
            dd[2] = Math.atan2(_t7 * (sd[0] * sd[3] + _t4) + _t9 * (sd[2] * sd[3] - sd[0] * sd[1]), _t7 * _t8 + _t9 * _t10);
        }
        return dest;
    }

    /**
     * Get the Euler angles in radians of this dual quaternion for rotations about the Y, Z and X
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
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesYZX(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesYZX_mulAdd(dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t4 = sd[0] * sd[2];
        double _t5 = sd[2] * sd[3];
        double _t6 = java.lang.Math.fma(-sd[1], sd[1], 0.5);
        double _t7 = java.lang.Math.fma(sd[1], sd[3], _t4);
        double _t8 = java.lang.Math.fma(sd[1], sd[3], -_t4);
        double _t9 = java.lang.Math.fma(-sd[2], sd[2], _t6);
        double _t10 = java.lang.Math.fma(-sd[0], sd[0], _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 1.9721522630525295E-31) {
            dd[0] = 0.0;
            dd[1] = Math.atan2(_t7, _t10);
        } else {
            dd[0] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[0], sd[3], sd[1] * sd[2]), _t9, java.lang.Math.fma(sd[0], sd[1], -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
            dd[1] = Math.atan2(_t8, _t9);
        }
        dd[2] = Math.atan2(java.lang.Math.fma(sd[0], sd[1], _t5), java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesYZX_mulAdd(@Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t4 = sd[0] * sd[2];
        double _t5 = sd[2] * sd[3];
        double _t6 = 0.5 - sd[1] * sd[1];
        double _t7 = sd[1] * sd[3] + _t4;
        double _t8 = sd[1] * sd[3] - _t4;
        double _t9 = _t6 - sd[2] * sd[2];
        double _t10 = _t6 - sd[0] * sd[0];
        double _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 1.9721522630525295E-31) {
            dd[0] = 0.0;
            dd[1] = Math.atan2(_t7, _t10);
        } else {
            dd[0] = Math.atan2((sd[0] * sd[3] + sd[1] * sd[2]) * _t9 + (sd[0] * sd[1] - _t5) * _t8, _t7 * _t8 + _t10 * _t9);
            dd[1] = Math.atan2(_t8, _t9);
        }
        dd[2] = Math.atan2(sd[0] * sd[1] + _t5, java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the Euler angles in radians of this dual quaternion for rotations about the Y, Z and X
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
     * Valid input: this dual quaternion must be a unit dual quaternion; {@code epsilon} must lie in
     * {@code [0, 1)}.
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
        double _t4 = sd[0] * sd[2];
        double _t5 = sd[2] * sd[3];
        double _t6 = java.lang.Math.fma(-sd[1], sd[1], 0.5);
        double _t7 = java.lang.Math.fma(sd[1], sd[3], _t4);
        double _t8 = java.lang.Math.fma(sd[1], sd[3], -_t4);
        double _t9 = java.lang.Math.fma(-sd[2], sd[2], _t6);
        double _t10 = java.lang.Math.fma(-sd[0], sd[0], _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 0.25 * epsilon) {
            dd[0] = 0.0;
            dd[1] = Math.atan2(_t7, _t10);
        } else {
            dd[0] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[0], sd[3], sd[1] * sd[2]), _t9, java.lang.Math.fma(sd[0], sd[1], -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
            dd[1] = Math.atan2(_t8, _t9);
        }
        dd[2] = Math.atan2(java.lang.Math.fma(sd[0], sd[1], _t5), java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesYZX_mulAdd(double epsilon, @Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t4 = sd[0] * sd[2];
        double _t5 = sd[2] * sd[3];
        double _t6 = 0.5 - sd[1] * sd[1];
        double _t7 = sd[1] * sd[3] + _t4;
        double _t8 = sd[1] * sd[3] - _t4;
        double _t9 = _t6 - sd[2] * sd[2];
        double _t10 = _t6 - sd[0] * sd[0];
        double _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 0.25 * epsilon) {
            dd[0] = 0.0;
            dd[1] = Math.atan2(_t7, _t10);
        } else {
            dd[0] = Math.atan2((sd[0] * sd[3] + sd[1] * sd[2]) * _t9 + (sd[0] * sd[1] - _t5) * _t8, _t7 * _t8 + _t10 * _t9);
            dd[1] = Math.atan2(_t8, _t9);
        }
        dd[2] = Math.atan2(sd[0] * sd[1] + _t5, java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the Euler angles in radians of this dual quaternion for rotations about the Z, X and Y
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
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesZXY(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesZXY_mulAdd(dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t0 = -sd[0];
        double _t4 = sd[1] * sd[2];
        double _t5 = sd[0] * sd[1];
        double _t6 = java.lang.Math.fma(-sd[2], sd[2], 0.5);
        double _t7 = java.lang.Math.fma(sd[2], sd[3], _t5);
        double _t8 = java.lang.Math.fma(sd[2], sd[3], -_t5);
        double _t9 = java.lang.Math.fma(_t0, sd[0], _t6);
        double _t10 = java.lang.Math.fma(-sd[1], sd[1], _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        dd[0] = Math.atan2(java.lang.Math.fma(sd[0], sd[3], _t4), java.lang.Math.sqrt(_t12));
        if (_t12 <= 1.9721522630525295E-31) {
            dd[1] = 0.0;
            dd[2] = Math.atan2(_t7, _t10);
        } else {
            dd[1] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[0], sd[2], sd[1] * sd[3]), _t9, java.lang.Math.fma(_t0, sd[3], _t4) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
            dd[2] = Math.atan2(_t8, _t9);
        }
        return dest;
    }

    /** {@code getEulerAnglesZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesZXY_mulAdd(@Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t0 = -sd[0];
        double _t4 = sd[1] * sd[2];
        double _t5 = sd[0] * sd[1];
        double _t6 = 0.5 - sd[2] * sd[2];
        double _t7 = sd[2] * sd[3] + _t5;
        double _t8 = sd[2] * sd[3] - _t5;
        double _t9 = _t0 * sd[0] + _t6;
        double _t10 = _t6 - sd[1] * sd[1];
        double _t12 = _t9 * _t9 + _t8 * _t8;
        dd[0] = Math.atan2(sd[0] * sd[3] + _t4, java.lang.Math.sqrt(_t12));
        if (_t12 <= 1.9721522630525295E-31) {
            dd[1] = 0.0;
            dd[2] = Math.atan2(_t7, _t10);
        } else {
            dd[1] = Math.atan2((sd[0] * sd[2] + sd[1] * sd[3]) * _t9 + (_t0 * sd[3] + _t4) * _t8, _t7 * _t8 + _t9 * _t10);
            dd[2] = Math.atan2(_t8, _t9);
        }
        return dest;
    }

    /**
     * Get the Euler angles in radians of this dual quaternion for rotations about the Z, X and Y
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
     * Valid input: this dual quaternion must be a unit dual quaternion; {@code epsilon} must lie in
     * {@code [0, 1)}.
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
        double _t0 = -sd[0];
        double _t4 = sd[1] * sd[2];
        double _t5 = sd[0] * sd[1];
        double _t6 = java.lang.Math.fma(-sd[2], sd[2], 0.5);
        double _t7 = java.lang.Math.fma(sd[2], sd[3], _t5);
        double _t8 = java.lang.Math.fma(sd[2], sd[3], -_t5);
        double _t9 = java.lang.Math.fma(_t0, sd[0], _t6);
        double _t10 = java.lang.Math.fma(-sd[1], sd[1], _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        dd[0] = Math.atan2(java.lang.Math.fma(sd[0], sd[3], _t4), java.lang.Math.sqrt(_t12));
        if (_t12 <= 0.25 * epsilon) {
            dd[1] = 0.0;
            dd[2] = Math.atan2(_t7, _t10);
        } else {
            dd[1] = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(sd[0], sd[2], sd[1] * sd[3]), _t9, java.lang.Math.fma(_t0, sd[3], _t4) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
            dd[2] = Math.atan2(_t8, _t9);
        }
        return dest;
    }

    /** {@code getEulerAnglesZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesZXY_mulAdd(double epsilon, @Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t0 = -sd[0];
        double _t4 = sd[1] * sd[2];
        double _t5 = sd[0] * sd[1];
        double _t6 = 0.5 - sd[2] * sd[2];
        double _t7 = sd[2] * sd[3] + _t5;
        double _t8 = sd[2] * sd[3] - _t5;
        double _t9 = _t0 * sd[0] + _t6;
        double _t10 = _t6 - sd[1] * sd[1];
        double _t12 = _t9 * _t9 + _t8 * _t8;
        dd[0] = Math.atan2(sd[0] * sd[3] + _t4, java.lang.Math.sqrt(_t12));
        if (_t12 <= 0.25 * epsilon) {
            dd[1] = 0.0;
            dd[2] = Math.atan2(_t7, _t10);
        } else {
            dd[1] = Math.atan2((sd[0] * sd[2] + sd[1] * sd[3]) * _t9 + (_t0 * sd[3] + _t4) * _t8, _t7 * _t8 + _t9 * _t10);
            dd[2] = Math.atan2(_t8, _t9);
        }
        return dest;
    }

    /**
     * Get the Euler angles in radians of this dual quaternion for rotations about the Z, Y and X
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
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesZYX(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesZYX_mulAdd(dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t3 = -sd[0];
        double _t4 = sd[2] * sd[3];
        double _t5 = sd[1] * sd[3];
        double _t6 = java.lang.Math.fma(-sd[2], sd[2], 0.5);
        double _t7 = java.lang.Math.fma(sd[0], sd[1], _t4);
        double _t8 = java.lang.Math.fma(_t3, sd[1], _t4);
        double _t9 = java.lang.Math.fma(-sd[1], sd[1], _t6);
        double _t10 = java.lang.Math.fma(_t3, sd[0], _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 1.9721522630525295E-31) {
            dd[0] = 0.0;
            dd[2] = Math.atan2(_t8, _t10);
        } else {
            dd[0] = Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(sd[0], sd[2], _t5), _t9 * java.lang.Math.fma(-sd[1], sd[2], sd[0] * sd[3])), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
            dd[2] = Math.atan2(_t7, _t9);
        }
        dd[1] = Math.atan2(java.lang.Math.fma(_t3, sd[2], _t5), java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesZYX_mulAdd(@Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t3 = -sd[0];
        double _t4 = sd[2] * sd[3];
        double _t5 = sd[1] * sd[3];
        double _t6 = 0.5 - sd[2] * sd[2];
        double _t7 = sd[0] * sd[1] + _t4;
        double _t8 = _t3 * sd[1] + _t4;
        double _t9 = _t6 - sd[1] * sd[1];
        double _t10 = _t3 * sd[0] + _t6;
        double _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 1.9721522630525295E-31) {
            dd[0] = 0.0;
            dd[2] = Math.atan2(_t8, _t10);
        } else {
            dd[0] = Math.atan2(_t7 * (sd[0] * sd[2] + _t5) + _t9 * (sd[0] * sd[3] - sd[1] * sd[2]), _t7 * _t8 + _t10 * _t9);
            dd[2] = Math.atan2(_t7, _t9);
        }
        dd[1] = Math.atan2(_t3 * sd[2] + _t5, java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the Euler angles in radians of this dual quaternion for rotations about the Z, Y and X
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
     * Valid input: this dual quaternion must be a unit dual quaternion; {@code epsilon} must lie in
     * {@code [0, 1)}.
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
        double _t3 = -sd[0];
        double _t4 = sd[2] * sd[3];
        double _t5 = sd[1] * sd[3];
        double _t6 = java.lang.Math.fma(-sd[2], sd[2], 0.5);
        double _t7 = java.lang.Math.fma(sd[0], sd[1], _t4);
        double _t8 = java.lang.Math.fma(_t3, sd[1], _t4);
        double _t9 = java.lang.Math.fma(-sd[1], sd[1], _t6);
        double _t10 = java.lang.Math.fma(_t3, sd[0], _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 0.25 * epsilon) {
            dd[0] = 0.0;
            dd[2] = Math.atan2(_t8, _t10);
        } else {
            dd[0] = Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(sd[0], sd[2], _t5), _t9 * java.lang.Math.fma(-sd[1], sd[2], sd[0] * sd[3])), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
            dd[2] = Math.atan2(_t7, _t9);
        }
        dd[1] = Math.atan2(java.lang.Math.fma(_t3, sd[2], _t5), java.lang.Math.sqrt(_t12));
        return dest;
    }

    /** {@code getEulerAnglesZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesZYX_mulAdd(double epsilon, @Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t3 = -sd[0];
        double _t4 = sd[2] * sd[3];
        double _t5 = sd[1] * sd[3];
        double _t6 = 0.5 - sd[2] * sd[2];
        double _t7 = sd[0] * sd[1] + _t4;
        double _t8 = _t3 * sd[1] + _t4;
        double _t9 = _t6 - sd[1] * sd[1];
        double _t10 = _t3 * sd[0] + _t6;
        double _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 0.25 * epsilon) {
            dd[0] = 0.0;
            dd[2] = Math.atan2(_t8, _t10);
        } else {
            dd[0] = Math.atan2(_t7 * (sd[0] * sd[2] + _t5) + _t9 * (sd[0] * sd[3] - sd[1] * sd[2]), _t7 * _t8 + _t10 * _t9);
            dd[2] = Math.atan2(_t7, _t9);
        }
        dd[1] = Math.atan2(_t3 * sd[2] + _t5, java.lang.Math.sqrt(_t12));
        return dest;
    }

    /**
     * Get the rotation of this dual quaternion, i.e. its raw real part (a unit quaternion only when
     * this dual quaternion has unit length) and store the result in {@code dest}.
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
        DoubleVector.fromArray(COL_SPECIES, sd, 0).intoArray(dd, 0);
        return dest;
    }

    /**
     * Get the translation of this dual quaternion, i.e. {@code 2 * dual * conj(real)} (the actual
     * translation only when this dual quaternion has unit length) and store the result in
     * {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 getTranslation(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getTranslation_mulAdd(dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = 2.0 * (java.lang.Math.fma(_rd1, _rd6, -(_rd2 * _rd5)) + java.lang.Math.fma(_rd3, _rd4, _rd0 * -_rd7));
        dd[1] = 2.0 * (java.lang.Math.fma(_rd2, _rd4, -(_rd0 * _rd6)) + java.lang.Math.fma(_rd3, _rd5, _rd1 * -_rd7));
        dd[2] = 2.0 * (java.lang.Math.fma(_rd0, _rd5, -(_rd1 * _rd4)) + java.lang.Math.fma(_rd3, _rd6, _rd2 * -_rd7));
        return dest;
    }

    /** {@code getTranslation} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getTranslation_mulAdd(@Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = 2.0 * (_rd1 * _rd6 - _rd2 * _rd5 + (_rd3 * _rd4 - _rd0 * _rd7));
        dd[1] = 2.0 * (_rd2 * _rd4 - _rd0 * _rd6 + (_rd3 * _rd5 - _rd1 * _rd7));
        dd[2] = 2.0 * (_rd0 * _rd5 - _rd1 * _rd4 + (_rd3 * _rd6 - _rd2 * _rd7));
        return dest;
    }

    /**
     * Compute the inverse of this dual quaternion (its conjugate, for a unit dual quaternion) and
     * store the result in {@code dest}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat inverseUnit(@Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        dd[0] = -sd[0];
        dd[1] = -sd[1];
        dd[2] = -sd[2];
        dd[3] = sd[3];
        dd[4] = -sd[4];
        dd[5] = -sd[5];
        dd[6] = -sd[6];
        dd[7] = sd[7];
        return dest;
    }

    /**
     * Invert this dual quaternion and store the result in {@code dest}.
     * <p>
     * Valid input: the real part of this dual quaternion must be non-zero.
     *
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat invert(@Mutated DoubleDualQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return invert_mulAdd(dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t8_inv = 1.0 / (java.lang.Math.fma(sd[0], sd[0], sd[1] * sd[1]) + java.lang.Math.fma(sd[2], sd[2], sd[3] * sd[3]));
        double _sp0 = 2.0 * (java.lang.Math.fma(sd[0], sd[4], sd[1] * sd[5]) + java.lang.Math.fma(sd[2], sd[6], sd[3] * sd[7])) * _t8_inv * _t8_inv;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        dd[0] = _rd0 * -_t8_inv;
        dd[1] = _rd1 * -_t8_inv;
        dd[2] = _rd2 * -_t8_inv;
        dd[3] = _rd3 * _t8_inv;
        dd[4] = java.lang.Math.fma(_rd0, _sp0, sd[4] * -_t8_inv);
        dd[5] = java.lang.Math.fma(_rd1, _sp0, sd[5] * -_t8_inv);
        dd[6] = java.lang.Math.fma(_rd2, _sp0, sd[6] * -_t8_inv);
        dd[7] = java.lang.Math.fma(sd[7], _t8_inv, -(_rd3 * _sp0));
        return dest;
    }

    /** {@code invert} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat invert_mulAdd(@Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t8_inv = 1.0 / (sd[0] * sd[0] + sd[1] * sd[1] + (sd[2] * sd[2] + sd[3] * sd[3]));
        double _sp0 = 2.0 * (sd[0] * sd[4] + sd[1] * sd[5] + (sd[2] * sd[6] + sd[3] * sd[7])) * _t8_inv * _t8_inv;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        dd[0] = _rd0 * -_t8_inv;
        dd[1] = _rd1 * -_t8_inv;
        dd[2] = _rd2 * -_t8_inv;
        dd[3] = _rd3 * _t8_inv;
        dd[4] = _rd0 * _sp0 - sd[4] * _t8_inv;
        dd[5] = _rd1 * _sp0 - sd[5] * _t8_inv;
        dd[6] = _rd2 * _sp0 - sd[6] * _t8_inv;
        dd[7] = sd[7] * _t8_inv - _rd3 * _sp0;
        return dest;
    }

    /**
     * Compute the length of this dual quaternion's real (rotation) part.
     * <p>
     * Result range: {@code [0, Infinity)}.
     * <p>
     * Valid input: nonzero magnitudes must lie between {@code 1.5e-154} and {@code 3.8e153}.
     *
     * @return the length of this dual quaternion's real (rotation) part
     */
    public double length() {
        if (org.joml2.internal.FmaSwitch.ON) {
            double[] sd = this.data;
            return java.lang.Math.sqrt(java.lang.Math.fma(sd[0], sd[0], sd[1] * sd[1]) + java.lang.Math.fma(sd[2], sd[2], sd[3] * sd[3]));
        } else {
            double[] sd = this.data;
            return java.lang.Math.sqrt(sd[0] * sd[0] + sd[1] * sd[1] + (sd[2] * sd[2] + sd[3] * sd[3]));
        }
    }

    /**
     * Compute the squared length of this dual quaternion's real (rotation) part.
     * <p>
     * Result range: {@code [0, Infinity)}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the squared length of this dual quaternion's real (rotation) part
     */
    public double lengthSquared() {
        if (org.joml2.internal.FmaSwitch.ON) {
            double[] sd = this.data;
            return java.lang.Math.fma(sd[0], sd[0], sd[1] * sd[1]) + java.lang.Math.fma(sd[2], sd[2], sd[3] * sd[3]);
        } else {
            double[] sd = this.data;
            return sd[0] * sd[0] + sd[1] * sd[1] + (sd[2] * sd[2] + sd[3] * sd[3]);
        }
    }

    /**
     * Compute the natural logarithm of this dual quaternion and store the result in {@code dest}.
     * <p>
     * The input must be a unit dual quaternion. The result is a pure dual quaternion with both
     * scalar parts zero, ready to pass to {@code exp}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat log(@Mutated DoubleDualQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return log_mulAdd(dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = java.lang.Math.abs(sd[3]);
        double _t3 = java.lang.Math.fma(sd[0], sd[0], java.lang.Math.fma(sd[1], sd[1], java.lang.Math.fma(sd[2], sd[2], 1.232595164407831E-32)));
        double _t7 = Math.atan2(java.lang.Math.sqrt(_t3), _t0) / java.lang.Math.sqrt(_t3);
        double _sp0 = sd[7] * java.lang.Math.fma(_t7, _t0, -1.0) / _t3;
        double _t10 = sd[3] < 0.0 ? -_t7 : _t7;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        dd[0] = _rd0 * _t10;
        dd[1] = _rd1 * _t10;
        dd[2] = _rd2 * _t10;
        dd[3] = 0.0;
        dd[4] = java.lang.Math.fma(sd[4], _t10, _rd0 * _sp0);
        dd[5] = java.lang.Math.fma(sd[5], _t10, _rd1 * _sp0);
        dd[6] = java.lang.Math.fma(sd[6], _t10, _rd2 * _sp0);
        dd[7] = 0.0;
        return dest;
    }

    /** {@code log} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat log_mulAdd(@Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = java.lang.Math.abs(sd[3]);
        double _t3 = sd[0] * sd[0] + (sd[1] * sd[1] + (sd[2] * sd[2] + 1.232595164407831E-32));
        double _t7 = Math.atan2(java.lang.Math.sqrt(_t3), _t0) / java.lang.Math.sqrt(_t3);
        double _sp0 = sd[7] * (_t7 * _t0 - 1.0) / _t3;
        double _t10 = sd[3] < 0.0 ? -_t7 : _t7;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        dd[0] = _rd0 * _t10;
        dd[1] = _rd1 * _t10;
        dd[2] = _rd2 * _t10;
        dd[3] = 0.0;
        dd[4] = sd[4] * _t10 + _rd0 * _sp0;
        dd[5] = sd[5] * _t10 + _rd1 * _sp0;
        dd[6] = sd[6] * _t10 + _rd2 * _sp0;
        dd[7] = 0.0;
        return dest;
    }

    /**
     * Set this dual quaternion to the rigid motion of the given matrix: rotation from its
     * upper-left 3x3 block and translation from its last column.
     * <p>
     * Valid input: {@code m} must be a rigid transformation (a rotation with any translation).
     *
     * @param m the matrix to convert
     * @return this
     */
    @Mutated public DoubleDualQuat makeFromMatrix(Double4x4R m) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeFromMatrix_mulAdd(m);
        double[] mData = ((Double4x4Impl) m).data;
        double _t1 = 1.0 - mData[0];
        double _t16 = mData[10] + (mData[0] + mData[5]);
        double _t17 = 1.0 + _t16;
        double _t18 = mData[0] + (1.0 - mData[5] - mData[10]);
        double _t19 = mData[5] + (_t1 - mData[10]);
        double _t20 = mData[10] + (_t1 - mData[5]);
        return makeFromMatrix_sf64e4286_1_fma(this.data, mData, 0.5 * mData[14], 0.5 * mData[12], 0.5 * mData[13], mData[6] - mData[9], mData[4] + mData[1], mData[8] + mData[2], mData[8] - mData[2], mData[9] + mData[6], mData[1] - mData[4], _t16, _t17, _t18, _t19, _t20, 0.5 / java.lang.Math.sqrt(_t17), 0.5 / java.lang.Math.sqrt(_t19), 0.5 / java.lang.Math.sqrt(_t20), 0.5 / java.lang.Math.sqrt(_t18));
    }

    /** {@code makeFromMatrix} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat makeFromMatrix_mulAdd(Double4x4R m) {
        double[] mData = ((Double4x4Impl) m).data;
        double _t1 = 1.0 - mData[0];
        double _t16 = mData[10] + (mData[0] + mData[5]);
        double _t17 = 1.0 + _t16;
        double _t18 = mData[0] + (1.0 - mData[5] - mData[10]);
        double _t19 = mData[5] + (_t1 - mData[10]);
        double _t20 = mData[10] + (_t1 - mData[5]);
        return makeFromMatrix_sf64e4286_1_mulAdd(this.data, mData, 0.5 * mData[14], 0.5 * mData[12], 0.5 * mData[13], mData[6] - mData[9], mData[4] + mData[1], mData[8] + mData[2], mData[8] - mData[2], mData[9] + mData[6], mData[1] - mData[4], _t16, _t17, _t18, _t19, _t20, 0.5 / java.lang.Math.sqrt(_t17), 0.5 / java.lang.Math.sqrt(_t19), 0.5 / java.lang.Math.sqrt(_t20), 0.5 / java.lang.Math.sqrt(_t18));
    }

    /**
     * Piece 2 of {@code makeFromMatrix}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code makeFromMatrix}; reached only through it.
     */
    private DoubleDualQuat makeFromMatrix_sf64e4286_1_fma(double[] dd, double[] mData, double _t2, double _t3, double _t4, double _t6, double _t8, double _t9, double _t10, double _t11, double _t12, double _t16, double _t17, double _t18, double _t19, double _t20, double _sp0, double _sp1, double _sp2, double _sp3) {
        double _t65, _t66, _t67, _t68;
        if (_t16 > 0.0) {
            _t65 = _sp0 * _t6;
            _t66 = _sp0 * _t10;
            _t67 = _sp0 * _t12;
            _t68 = 0.5 * java.lang.Math.sqrt(_t17);
        } else {
            if (mData[0] > Math.max(mData[5], mData[10])) {
                _t65 = 0.5 * java.lang.Math.sqrt(_t18);
                _t66 = _sp3 * _t8;
                _t67 = _sp3 * _t9;
                _t68 = _sp3 * _t6;
            } else {
                if (mData[5] > mData[10]) {
                    _t65 = _sp1 * _t8;
                    _t66 = 0.5 * java.lang.Math.sqrt(_t19);
                    _t67 = _sp1 * _t11;
                    _t68 = _sp1 * _t10;
                } else {
                    _t65 = _sp2 * _t9;
                    _t66 = _sp2 * _t11;
                    _t67 = 0.5 * java.lang.Math.sqrt(_t20);
                    _t68 = _sp2 * _t12;
                }
            }
        }
        dd[0] = _t65;
        dd[1] = _t66;
        dd[2] = _t67;
        dd[3] = _t68;
        dd[4] = java.lang.Math.fma(-_t2, _t66, java.lang.Math.fma(_t3, _t68, _t4 * _t67));
        dd[5] = java.lang.Math.fma(_t2, _t65, java.lang.Math.fma(_t4, _t68, -(_t3 * _t67)));
        dd[6] = java.lang.Math.fma(_t2, _t68, java.lang.Math.fma(_t3, _t66, -(_t4 * _t65)));
        dd[7] = -java.lang.Math.fma(_t2, _t67, java.lang.Math.fma(_t3, _t65, _t4 * _t66));
        return this;
    }

    /**
     * Piece 2 of {@code makeFromMatrix}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code makeFromMatrix}; reached only through it.
     */
    private DoubleDualQuat makeFromMatrix_sf64e4286_1_mulAdd(double[] dd, double[] mData, double _t2, double _t3, double _t4, double _t6, double _t8, double _t9, double _t10, double _t11, double _t12, double _t16, double _t17, double _t18, double _t19, double _t20, double _sp0, double _sp1, double _sp2, double _sp3) {
        double _t65, _t66, _t67, _t68;
        if (_t16 > 0.0) {
            _t65 = _sp0 * _t6;
            _t66 = _sp0 * _t10;
            _t67 = _sp0 * _t12;
            _t68 = 0.5 * java.lang.Math.sqrt(_t17);
        } else {
            if (mData[0] > Math.max(mData[5], mData[10])) {
                _t65 = 0.5 * java.lang.Math.sqrt(_t18);
                _t66 = _sp3 * _t8;
                _t67 = _sp3 * _t9;
                _t68 = _sp3 * _t6;
            } else {
                if (mData[5] > mData[10]) {
                    _t65 = _sp1 * _t8;
                    _t66 = 0.5 * java.lang.Math.sqrt(_t19);
                    _t67 = _sp1 * _t11;
                    _t68 = _sp1 * _t10;
                } else {
                    _t65 = _sp2 * _t9;
                    _t66 = _sp2 * _t11;
                    _t67 = 0.5 * java.lang.Math.sqrt(_t20);
                    _t68 = _sp2 * _t12;
                }
            }
        }
        dd[0] = _t65;
        dd[1] = _t66;
        dd[2] = _t67;
        dd[3] = _t68;
        dd[4] = _t3 * _t68 + _t4 * _t67 - _t2 * _t66;
        dd[5] = _t2 * _t65 + (_t4 * _t68 - _t3 * _t67);
        dd[6] = _t2 * _t68 + (_t3 * _t66 - _t4 * _t65);
        dd[7] = -(_t2 * _t67 + (_t3 * _t65 + _t4 * _t66));
        return this;
    }

    /**
     * Set this dual quaternion to the rigid motion of the given matrix: rotation from its
     * upper-left 3x3 block and translation from its last column.
     * <p>
     * Valid input: {@code m} must be a rigid transformation (a rotation with any translation).
     *
     * @param m the matrix to convert
     * @return this
     */
    @Mutated public DoubleDualQuat makeFromMatrix(Double3x4R m) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeFromMatrix_mulAdd(m);
        double[] mData = ((Double3x4Impl) m).data;
        double _t1 = 1.0 - mData[0];
        double _t16 = mData[10] + (mData[0] + mData[5]);
        double _t17 = 1.0 + _t16;
        double _t18 = mData[0] + (1.0 - mData[5] - mData[10]);
        double _t19 = mData[5] + (_t1 - mData[10]);
        double _t20 = mData[10] + (_t1 - mData[5]);
        return makeFromMatrix_sf64e4286_1_fma(this.data, mData, 0.5 * mData[11], 0.5 * mData[3], 0.5 * mData[7], mData[9] - mData[6], mData[1] + mData[4], mData[2] + mData[8], mData[2] - mData[8], mData[6] + mData[9], mData[4] - mData[1], _t16, _t17, _t18, _t19, _t20, 0.5 / java.lang.Math.sqrt(_t17), 0.5 / java.lang.Math.sqrt(_t19), 0.5 / java.lang.Math.sqrt(_t20), 0.5 / java.lang.Math.sqrt(_t18));
    }

    /** {@code makeFromMatrix} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat makeFromMatrix_mulAdd(Double3x4R m) {
        double[] mData = ((Double3x4Impl) m).data;
        double _t1 = 1.0 - mData[0];
        double _t16 = mData[10] + (mData[0] + mData[5]);
        double _t17 = 1.0 + _t16;
        double _t18 = mData[0] + (1.0 - mData[5] - mData[10]);
        double _t19 = mData[5] + (_t1 - mData[10]);
        double _t20 = mData[10] + (_t1 - mData[5]);
        return makeFromMatrix_sf64e4286_1_mulAdd(this.data, mData, 0.5 * mData[11], 0.5 * mData[3], 0.5 * mData[7], mData[9] - mData[6], mData[1] + mData[4], mData[2] + mData[8], mData[2] - mData[8], mData[6] + mData[9], mData[4] - mData[1], _t16, _t17, _t18, _t19, _t20, 0.5 / java.lang.Math.sqrt(_t17), 0.5 / java.lang.Math.sqrt(_t19), 0.5 / java.lang.Math.sqrt(_t20), 0.5 / java.lang.Math.sqrt(_t18));
    }

    /**
     * Set this dual quaternion to the rotation represented by the given matrix, with zero
     * translation. The rotation block must be orthonormal with determinant +1. Scale or shear can
     * change the angle. Use {@code getNormalizedRotation} to remove scale first.
     * <p>
     * Valid input: {@code m} must be a rotation matrix.
     *
     * @param m the matrix to convert
     * @return this
     */
    @Mutated public DoubleDualQuat makeFromMatrix(Double3x3R m) {
        if (COL_NARROW) return makeFromMatrix_narrow(m);
        double[] mData = ((Double3x3Impl) m).data;
        double _t1 = 1.0 - mData[0];
        double _t13 = mData[8] + (mData[0] + mData[4]);
        double _t14 = 1.0 + _t13;
        double _t15 = mData[0] + (1.0 - mData[4] - mData[8]);
        double _t16 = mData[4] + (_t1 - mData[8]);
        double _t17 = mData[8] + (_t1 - mData[4]);
        return makeFromMatrix_s81574d1e_1(this.data, mData, mData[5] - mData[7], mData[3] + mData[1], mData[6] + mData[2], mData[6] - mData[2], mData[7] + mData[5], mData[1] - mData[3], _t13, _t14, _t15, _t16, _t17, 0.5 / java.lang.Math.sqrt(_t14), 0.5 / java.lang.Math.sqrt(_t16), 0.5 / java.lang.Math.sqrt(_t17), 0.5 / java.lang.Math.sqrt(_t15));
    }

    /** Piece 2 of {@code makeFromMatrix}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeFromMatrix_s81574d1e_1(double[] dd, double[] mData, double _t3, double _t5, double _t6, double _t7, double _t8, double _t9, double _t13, double _t14, double _t15, double _t16, double _t17, double _sp0, double _sp1, double _sp2, double _sp3) {
        if (_t13 > 0.0) {
            dd[0] = _sp0 * _t3;
            dd[1] = _sp0 * _t7;
            dd[2] = _sp0 * _t9;
            dd[3] = 0.5 * java.lang.Math.sqrt(_t14);
        } else {
            if (mData[0] > Math.max(mData[4], mData[8])) {
                dd[0] = 0.5 * java.lang.Math.sqrt(_t15);
                dd[1] = _sp3 * _t5;
                dd[2] = _sp3 * _t6;
                dd[3] = _sp3 * _t3;
            } else {
                if (mData[4] > mData[8]) {
                    dd[0] = _sp1 * _t5;
                    dd[1] = 0.5 * java.lang.Math.sqrt(_t16);
                    dd[2] = _sp1 * _t8;
                    dd[3] = _sp1 * _t7;
                } else {
                    dd[0] = _sp2 * _t6;
                    dd[1] = _sp2 * _t8;
                    dd[2] = 0.5 * java.lang.Math.sqrt(_t17);
                    dd[3] = _sp2 * _t9;
                }
            }
        }
        VEC_2.intoArray(dd, 4);
        return this;
    }

    /**
     * Normalize this dual quaternion so that its real (rotation) part has unit length (a zero real
     * part yields the zero dual quaternion) and store the result in {@code dest}.
     * <p>
     * Valid input: nonzero magnitudes must lie between {@code 1.5e-154} and {@code 3.8e153}.
     *
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat normalize(@Mutated DoubleDualQuat dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double[] sd = this.data;
            double[] dd = ((DoubleDualQuatImpl) dest).data;
            double _t4 = java.lang.Math.fma(sd[0], sd[0], sd[1] * sd[1]) + java.lang.Math.fma(sd[2], sd[2], sd[3] * sd[3]);
            double _t6 = _t4 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t4) : 0.0;
            dd[0] = sd[0] * _t6;
            dd[1] = sd[1] * _t6;
            dd[2] = sd[2] * _t6;
            dd[3] = sd[3] * _t6;
            dd[4] = sd[4] * _t6;
            dd[5] = sd[5] * _t6;
            dd[6] = sd[6] * _t6;
            dd[7] = sd[7] * _t6;
            return dest;
        } else {
            double[] sd = this.data;
            double[] dd = ((DoubleDualQuatImpl) dest).data;
            double _t4 = sd[0] * sd[0] + sd[1] * sd[1] + (sd[2] * sd[2] + sd[3] * sd[3]);
            double _t6 = _t4 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t4) : 0.0;
            dd[0] = sd[0] * _t6;
            dd[1] = sd[1] * _t6;
            dd[2] = sd[2] * _t6;
            dd[3] = sd[3] * _t6;
            dd[4] = sd[4] * _t6;
            dd[5] = sd[5] * _t6;
            dd[6] = sd[6] * _t6;
            dd[7] = sd[7] * _t6;
            return dest;
        }
    }

    /**
     * Raise this dual quaternion to the power of {@code t} (screw-motion power: {@code t = 0}
     * yields the identity, {@code t = 1} yields {@code this}) and store the result in {@code dest}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion; {@code t} must lie in
     * {@code [-67108864, 67108864]}.
     *
     * @param t the exponent
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat pow(double t, @Mutated DoubleDualQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return pow_mulAdd(t, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = java.lang.Math.abs(sd[3]);
        double _t3 = java.lang.Math.fma(sd[0], sd[0], java.lang.Math.fma(sd[1], sd[1], java.lang.Math.fma(sd[2], sd[2], 1.232595164407831E-32)));
        double _t7 = t * Math.atan2(java.lang.Math.sqrt(_t3), _t0);
        double _t9 = Math.cosWithSin(_t7);
        double _t12 = Math.sinWithCos(_t7) / java.lang.Math.sqrt(_t3);
        double _sp0 = sd[7] * java.lang.Math.fma(_t12, _t0, -(t * _t9)) / _t3;
        double _t15 = sd[3] < 0.0 ? -_t12 : _t12;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        dd[0] = _rd0 * _t15;
        dd[1] = _rd1 * _t15;
        dd[2] = _rd2 * _t15;
        dd[3] = _t9;
        dd[4] = java.lang.Math.fma(sd[4], _t15, _rd0 * _sp0);
        dd[5] = java.lang.Math.fma(sd[5], _t15, _rd1 * _sp0);
        dd[6] = java.lang.Math.fma(sd[6], _t15, _rd2 * _sp0);
        dd[7] = t * sd[7] * _t15;
        return dest;
    }

    /** {@code pow} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat pow_mulAdd(double t, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = java.lang.Math.abs(sd[3]);
        double _t3 = sd[0] * sd[0] + (sd[1] * sd[1] + (sd[2] * sd[2] + 1.232595164407831E-32));
        double _t7 = t * Math.atan2(java.lang.Math.sqrt(_t3), _t0);
        double _t9 = Math.cosWithSin(_t7);
        double _t12 = Math.sinWithCos(_t7) / java.lang.Math.sqrt(_t3);
        double _sp0 = sd[7] * (_t12 * _t0 - t * _t9) / _t3;
        double _t15 = sd[3] < 0.0 ? -_t12 : _t12;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        dd[0] = _rd0 * _t15;
        dd[1] = _rd1 * _t15;
        dd[2] = _rd2 * _t15;
        dd[3] = _t9;
        dd[4] = sd[4] * _t15 + _rd0 * _sp0;
        dd[5] = sd[5] * _t15 + _rd1 * _sp0;
        dd[6] = sd[6] * _t15 + _rd2 * _sp0;
        dd[7] = t * sd[7] * _t15;
        return dest;
    }

    /**
     * Set the dual half of this dual quaternion to {@code dual}, keeping the real (rotation) half
     * as it is, and store the result in {@code dest}.
     * <p>
     * The encoded translation {@code 2 * dual * conj(real)} follows the new dual half; use
     * {@code setTranslation} to set the translation itself.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dual the new dual half
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat setDual(DoubleQuatR dual, @Mutated DoubleDualQuat dest) {
        double[] dualData = ((DoubleQuatImpl) dual).data;
        if (COL_NARROW) return setDual_narrow(dual, dest);
        double dualX = dualData[0];
        double dualY = dualData[1];
        double dualZ = dualData[2];
        double dualW = dualData[3];
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        DoubleVector.fromArray(COL_SPECIES, sd, 0).intoArray(dd, 0);
        dd[4] = dualX;
        dd[5] = dualY;
        dd[6] = dualZ;
        dd[7] = dualW;
        return dest;
    }

    /**
     * Set the dual half of this dual quaternion to ({@code dualX}, {@code dualY}, {@code dualZ},
     * {@code dualW}), keeping the real (rotation) half as it is, and store the result in
     * {@code dest}.
     * <p>
     * The encoded translation {@code 2 * dual * conj(real)} follows the new dual half; use
     * {@code setTranslation} to set the translation itself.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dualX the {@code x} component of the new dual half
     *        {@code (dualX, dualY, dualZ, dualW)}
     * @param dualY the {@code y} component of the new dual half
     *        {@code (dualX, dualY, dualZ, dualW)}
     * @param dualZ the {@code z} component of the new dual half
     *        {@code (dualX, dualY, dualZ, dualW)}
     * @param dualW the {@code w} component of the new dual half
     *        {@code (dualX, dualY, dualZ, dualW)}
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat setDual(double dualX, double dualY, double dualZ, double dualW, @Mutated DoubleDualQuat dest) {
        if (COL_NARROW) return setDual_narrow(dualX, dualY, dualZ, dualW, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        DoubleVector.fromArray(COL_SPECIES, sd, 0).intoArray(dd, 0);
        dd[4] = dualX;
        dd[5] = dualY;
        dd[6] = dualZ;
        dd[7] = dualW;
        return dest;
    }

    /**
     * Set the real (rotation) half of this dual quaternion to {@code real}, keeping the dual half
     * as it is, and store the result in {@code dest}.
     * <p>
     * The encoded translation {@code 2 * dual * conj(real)} changes with the real half; use
     * {@code setRotation} to replace the rotation and keep the translation.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param real the new real (rotation) half
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat setReal(DoubleQuatR real, @Mutated DoubleDualQuat dest) {
        double[] realData = ((DoubleQuatImpl) real).data;
        if (COL_NARROW) return setReal_narrow(real, dest);
        double realY = realData[1];
        double realZ = realData[2];
        double realW = realData[3];
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        dd[0] = realData[0];
        dd[1] = realY;
        dd[2] = realZ;
        dd[3] = realW;
        DoubleVector.fromArray(COL_SPECIES, sd, 4).intoArray(dd, 4);
        return dest;
    }

    /**
     * Set the real (rotation) half of this dual quaternion to ({@code realX}, {@code realY},
     * {@code realZ}, {@code realW}), keeping the dual half as it is, and store the result in
     * {@code dest}.
     * <p>
     * The encoded translation {@code 2 * dual * conj(real)} changes with the real half; use
     * {@code setRotation} to replace the rotation and keep the translation.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param realX the {@code x} component of the new real (rotation) half
     *        {@code (realX, realY, realZ, realW)}
     * @param realY the {@code y} component of the new real (rotation) half
     *        {@code (realX, realY, realZ, realW)}
     * @param realZ the {@code z} component of the new real (rotation) half
     *        {@code (realX, realY, realZ, realW)}
     * @param realW the {@code w} component of the new real (rotation) half
     *        {@code (realX, realY, realZ, realW)}
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat setReal(double realX, double realY, double realZ, double realW, @Mutated DoubleDualQuat dest) {
        if (COL_NARROW) return setReal_narrow(realX, realY, realZ, realW, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        dd[0] = realX;
        dd[1] = realY;
        dd[2] = realZ;
        dd[3] = realW;
        DoubleVector.fromArray(COL_SPECIES, sd, 4).intoArray(dd, 4);
        return dest;
    }

    /**
     * Set the rotation of this dual quaternion to {@code rotation} and store the result in
     * {@code dest}.
     * <p>
     * Valid input: {@code rotation} must have unit length.
     *
     * @param rotation the new rotation
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat setRotation(DoubleQuatR rotation, @Mutated DoubleDualQuat dest) {
        double[] rotationData = ((DoubleQuatImpl) rotation).data;
        return setRotation(rotationData[0], rotationData[1], rotationData[2], rotationData[3], dest);
    }

    /**
     * Set the rotation of this dual quaternion to ({@code rotationX}, {@code rotationY},
     * {@code rotationZ}, {@code rotationW}) and store the result in {@code dest}.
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
    public DoubleDualQuat setRotation(double rotationX, double rotationY, double rotationZ, double rotationW, @Mutated DoubleDualQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return setRotation_mulAdd(rotationX, rotationY, rotationZ, rotationW, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t18 = java.lang.Math.fma(sd[0], sd[5], -(sd[1] * sd[4])) + java.lang.Math.fma(sd[3], sd[6], sd[2] * -sd[7]);
        double _t19 = java.lang.Math.fma(sd[2], sd[4], -(sd[0] * sd[6])) + java.lang.Math.fma(sd[3], sd[5], sd[1] * -sd[7]);
        double _t20 = java.lang.Math.fma(sd[1], sd[6], -(sd[2] * sd[5])) + java.lang.Math.fma(sd[3], sd[4], sd[0] * -sd[7]);
        dd[0] = rotationX;
        dd[1] = rotationY;
        dd[2] = rotationZ;
        dd[3] = rotationW;
        dd[4] = java.lang.Math.fma(-rotationY, _t18, java.lang.Math.fma(rotationZ, _t19, rotationW * _t20));
        dd[5] = java.lang.Math.fma(rotationX, _t18, java.lang.Math.fma(rotationW, _t19, -(rotationZ * _t20)));
        dd[6] = java.lang.Math.fma(rotationW, _t18, java.lang.Math.fma(rotationY, _t20, -(rotationX * _t19)));
        dd[7] = -java.lang.Math.fma(rotationZ, _t18, java.lang.Math.fma(rotationX, _t20, rotationY * _t19));
        return dest;
    }

    /** {@code setRotation} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat setRotation_mulAdd(double rotationX, double rotationY, double rotationZ, double rotationW, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t18 = sd[0] * sd[5] - sd[1] * sd[4] + (sd[3] * sd[6] - sd[2] * sd[7]);
        double _t19 = sd[2] * sd[4] - sd[0] * sd[6] + (sd[3] * sd[5] - sd[1] * sd[7]);
        double _t20 = sd[1] * sd[6] - sd[2] * sd[5] + (sd[3] * sd[4] - sd[0] * sd[7]);
        dd[0] = rotationX;
        dd[1] = rotationY;
        dd[2] = rotationZ;
        dd[3] = rotationW;
        dd[4] = rotationZ * _t19 + rotationW * _t20 - rotationY * _t18;
        dd[5] = rotationX * _t18 + (rotationW * _t19 - rotationZ * _t20);
        dd[6] = rotationW * _t18 + (rotationY * _t20 - rotationX * _t19);
        dd[7] = -(rotationZ * _t18 + (rotationX * _t20 + rotationY * _t19));
        return dest;
    }

    /**
     * Set the translation of this dual quaternion to {@code translation} and store the result in
     * {@code dest}.
     * <p>
     * Valid input: the real part of this dual quaternion must have unit length.
     *
     * @param translation the new translation
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat setTranslation(Double3R translation, @Mutated DoubleDualQuat dest) {
        double[] translationData = ((Double3Impl) translation).data;
        if (COL_NARROW) return setTranslation_narrow(translation, dest);
        double translationX = translationData[0];
        double translationY = translationData[1];
        double translationZ = translationData[2];
        if (!org.joml2.internal.FmaSwitch.ON) return setTranslation_mulAdd(translationX, translationY, translationZ, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * translationZ;
        double _t1 = 0.5 * translationY;
        double _t2 = 0.5 * translationX;
        dd[4] = java.lang.Math.fma(-sd[1], _t0, java.lang.Math.fma(sd[2], _t1, sd[3] * _t2));
        dd[5] = java.lang.Math.fma(sd[0], _t0, java.lang.Math.fma(sd[3], _t1, -(sd[2] * _t2)));
        dd[6] = java.lang.Math.fma(sd[3], _t0, java.lang.Math.fma(sd[1], _t2, -(sd[0] * _t1)));
        dd[7] = -java.lang.Math.fma(sd[2], _t0, java.lang.Math.fma(sd[0], _t2, sd[1] * _t1));
        DoubleVector.fromArray(COL_SPECIES, sd, 0).intoArray(dd, 0);
        return dest;
    }

    /**
     * Set the translation of this dual quaternion to ({@code translationX}, {@code translationY},
     * {@code translationZ}) and store the result in {@code dest}.
     * <p>
     * Valid input: the real part of this dual quaternion must have unit length.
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
    public DoubleDualQuat setTranslation(double translationX, double translationY, double translationZ, @Mutated DoubleDualQuat dest) {
        if (COL_NARROW) return setTranslation_narrow(translationX, translationY, translationZ, dest);
        if (!org.joml2.internal.FmaSwitch.ON) return setTranslation_mulAdd(translationX, translationY, translationZ, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * translationZ;
        double _t1 = 0.5 * translationY;
        double _t2 = 0.5 * translationX;
        dd[4] = java.lang.Math.fma(-sd[1], _t0, java.lang.Math.fma(sd[2], _t1, sd[3] * _t2));
        dd[5] = java.lang.Math.fma(sd[0], _t0, java.lang.Math.fma(sd[3], _t1, -(sd[2] * _t2)));
        dd[6] = java.lang.Math.fma(sd[3], _t0, java.lang.Math.fma(sd[1], _t2, -(sd[0] * _t1)));
        dd[7] = -java.lang.Math.fma(sd[2], _t0, java.lang.Math.fma(sd[0], _t2, sd[1] * _t1));
        DoubleVector.fromArray(COL_SPECIES, sd, 0).intoArray(dd, 0);
        return dest;
    }

    /** {@code setTranslation} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat setTranslation_mulAdd(double translationX, double translationY, double translationZ, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * translationZ;
        double _t1 = 0.5 * translationY;
        double _t2 = 0.5 * translationX;
        dd[4] = sd[2] * _t1 + sd[3] * _t2 - sd[1] * _t0;
        dd[5] = sd[0] * _t0 + (sd[3] * _t1 - sd[2] * _t2);
        dd[6] = sd[3] * _t0 + (sd[1] * _t2 - sd[0] * _t1);
        dd[7] = -(sd[2] * _t0 + (sd[0] * _t2 + sd[1] * _t1));
        DoubleVector.fromArray(COL_SPECIES, sd, 0).intoArray(dd, 0);
        return dest;
    }

    /**
     * Compute the matrix representation of this dual quaternion and store the result in
     * {@code dest}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param dest the destination
     * @return dest
     */
    public Double4x4 toMatrix(@Mutated Double4x4 dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double[] sd = this.data;
            double _t3 = sd[1] + sd[1];
            double _t4 = sd[2] + sd[2];
            double _t5 = sd[0] + sd[0];
            return toMatrix_s9c292502_1_fma(dest, ((Double4x4Impl) dest).data, -sd[1], -sd[0], _t3, _t4, _t5, sd[3] + sd[3], sd[3] * _t4, sd[3] * _t3, sd[3] * _t5, java.lang.Math.fma(-sd[2], _t4, 1.0), sd[1], sd[2], sd[4], sd[5], sd[6], sd[7]);
        } else {
            double[] sd = this.data;
            double _t3 = sd[1] + sd[1];
            double _t4 = sd[2] + sd[2];
            double _t5 = sd[0] + sd[0];
            return toMatrix_s9c292502_1_mulAdd(dest, ((Double4x4Impl) dest).data, -sd[1], -sd[0], _t3, _t4, _t5, sd[3] + sd[3], sd[3] * _t4, sd[3] * _t3, sd[3] * _t5, 1.0 - sd[2] * _t4, sd[1], sd[2], sd[4], sd[5], sd[6], sd[7]);
        }
    }

    /** Piece 2 of {@code toMatrix}, split to fit the inline budget; reached only through it. */
    private Double4x4 toMatrix_s9c292502_1_fma(Double4x4 dest, double[] dd, double _t0, double _t2, double _t3, double _t4, double _t5, double _t6, double _t7, double _t8, double _t9, double _t10, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5) {
        dd[0] = java.lang.Math.fma(_t0, _t3, _t10);
        dd[1] = java.lang.Math.fma(_rd0, _t5, _t7);
        dd[2] = java.lang.Math.fma(_rd1, _t5, -_t8);
        dd[3] = 0.0;
        dd[4] = java.lang.Math.fma(_rd0, _t5, -_t7);
        dd[5] = java.lang.Math.fma(_t2, _t5, _t10);
        dd[6] = java.lang.Math.fma(_rd1, _t3, _t9);
        dd[7] = 0.0;
        dd[8] = java.lang.Math.fma(_rd1, _t5, _t8);
        dd[9] = java.lang.Math.fma(_rd1, _t3, -_t9);
        dd[10] = java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0));
        dd[11] = 0.0;
        dd[12] = java.lang.Math.fma(_rd2, _t6, -_rd5 * _t5) + java.lang.Math.fma(_rd4, _t3, -(_rd3 * _t4));
        dd[13] = java.lang.Math.fma(_rd2, _t4, -(_rd4 * _t5)) + java.lang.Math.fma(_rd3, _t6, -_rd5 * _t3);
        dd[14] = java.lang.Math.fma(_rd3, _t5, -(_rd2 * _t3)) + java.lang.Math.fma(_rd4, _t6, -_rd5 * _t4);
        dd[15] = 1.0;
        ((Double4x4Impl) dest).properties = Joml.BIT_RIGID;
        return dest;
    }

    /** Piece 2 of {@code toMatrix}, split to fit the inline budget; reached only through it. */
    private Double4x4 toMatrix_s9c292502_1_mulAdd(Double4x4 dest, double[] dd, double _t0, double _t2, double _t3, double _t4, double _t5, double _t6, double _t7, double _t8, double _t9, double _t10, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5) {
        dd[0] = _t0 * _t3 + _t10;
        dd[1] = _rd0 * _t5 + _t7;
        dd[2] = _rd1 * _t5 - _t8;
        dd[3] = 0.0;
        dd[4] = _rd0 * _t5 - _t7;
        dd[5] = _t2 * _t5 + _t10;
        dd[6] = _rd1 * _t3 + _t9;
        dd[7] = 0.0;
        dd[8] = _rd1 * _t5 + _t8;
        dd[9] = _rd1 * _t3 - _t9;
        dd[10] = _t2 * _t5 + (_t0 * _t3 + 1.0);
        dd[11] = 0.0;
        dd[12] = _rd2 * _t6 - _rd5 * _t5 + (_rd4 * _t3 - _rd3 * _t4);
        dd[13] = _rd2 * _t4 - _rd4 * _t5 + (_rd3 * _t6 - _rd5 * _t3);
        dd[14] = _rd3 * _t5 - _rd2 * _t3 + (_rd4 * _t6 - _rd5 * _t4);
        dd[15] = 1.0;
        ((Double4x4Impl) dest).properties = Joml.BIT_RIGID;
        return dest;
    }

    /**
     * Compute the 3x3 matrix representation of the rotation part of this dual quaternion (the
     * encoded translation is dropped) and store the result in {@code dest}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3x3 toMatrix3x3(@Mutated Double3x3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return toMatrix3x3_mulAdd(dest);
        double[] sd = this.data;
        double[] dd = ((Double3x3Impl) dest).data;
        double _t0 = -sd[1];
        double _t2 = -sd[0];
        double _t3 = sd[1] + sd[1];
        double _t4 = sd[2] + sd[2];
        double _t5 = sd[0] + sd[0];
        double _t6 = sd[3] * _t4;
        double _t7 = sd[3] * _t3;
        double _t8 = sd[3] * _t5;
        double _t9 = java.lang.Math.fma(-sd[2], _t4, 1.0);
        double _rd0 = sd[1];
        double _rd1 = sd[2];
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
        double _t0 = -sd[1];
        double _t2 = -sd[0];
        double _t3 = sd[1] + sd[1];
        double _t4 = sd[2] + sd[2];
        double _t5 = sd[0] + sd[0];
        double _t6 = sd[3] * _t4;
        double _t7 = sd[3] * _t3;
        double _t8 = sd[3] * _t5;
        double _t9 = 1.0 - sd[2] * _t4;
        double _rd0 = sd[1];
        double _rd1 = sd[2];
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
     * Compute the 3x4 matrix representation of this dual quaternion (the omitted last row is
     * implicitly {@code 0, 0, 0, 1}) and store the result in {@code dest}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3x4 toMatrix3x4(@Mutated Double3x4 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return toMatrix3x4_mulAdd(dest);
        double[] sd = this.data;
        double[] dd = ((Double3x4Impl) dest).data;
        double _t0 = -sd[1];
        double _t2 = -sd[0];
        double _t3 = sd[1] + sd[1];
        double _t4 = sd[2] + sd[2];
        double _t5 = sd[0] + sd[0];
        double _t6 = sd[3] + sd[3];
        double _t7 = sd[3] * _t4;
        double _t8 = sd[3] * _t3;
        double _t9 = sd[3] * _t5;
        double _t10 = java.lang.Math.fma(-sd[2], _t4, 1.0);
        double _rd0 = sd[1];
        double _rd1 = sd[2];
        double _rd2 = sd[4];
        double _rd3 = sd[5];
        double _rd4 = sd[6];
        double _rd5 = sd[7];
        dd[0] = java.lang.Math.fma(_t0, _t3, _t10);
        dd[1] = java.lang.Math.fma(_rd0, _t5, -_t7);
        dd[2] = java.lang.Math.fma(_rd1, _t5, _t8);
        dd[3] = java.lang.Math.fma(_rd2, _t6, -_rd5 * _t5) + java.lang.Math.fma(_rd4, _t3, -(_rd3 * _t4));
        dd[4] = java.lang.Math.fma(_rd0, _t5, _t7);
        dd[5] = java.lang.Math.fma(_t2, _t5, _t10);
        dd[6] = java.lang.Math.fma(_rd1, _t3, -_t9);
        return toMatrix3x4_sec42bb4e_1_fma(dest, dd, _t0, _t2, _t3, _t4, _t5, _t6, _t8, _t9, _rd1, _rd2, _rd3, _rd4, _rd5);
    }

    /** {@code toMatrix3x4} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3x4 toMatrix3x4_mulAdd(@Mutated Double3x4 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3x4Impl) dest).data;
        double _t0 = -sd[1];
        double _t2 = -sd[0];
        double _t3 = sd[1] + sd[1];
        double _t4 = sd[2] + sd[2];
        double _t5 = sd[0] + sd[0];
        double _t6 = sd[3] + sd[3];
        double _t7 = sd[3] * _t4;
        double _t8 = sd[3] * _t3;
        double _t9 = sd[3] * _t5;
        double _t10 = 1.0 - sd[2] * _t4;
        double _rd0 = sd[1];
        double _rd1 = sd[2];
        double _rd2 = sd[4];
        double _rd3 = sd[5];
        double _rd4 = sd[6];
        double _rd5 = sd[7];
        dd[0] = _t0 * _t3 + _t10;
        dd[1] = _rd0 * _t5 - _t7;
        dd[2] = _rd1 * _t5 + _t8;
        dd[3] = _rd2 * _t6 - _rd5 * _t5 + (_rd4 * _t3 - _rd3 * _t4);
        dd[4] = _rd0 * _t5 + _t7;
        dd[5] = _t2 * _t5 + _t10;
        dd[6] = _rd1 * _t3 - _t9;
        dd[7] = _rd2 * _t4 - _rd4 * _t5 + (_rd3 * _t6 - _rd5 * _t3);
        dd[8] = _rd1 * _t5 - _t8;
        dd[9] = _rd1 * _t3 + _t9;
        dd[10] = _t2 * _t5 + (_t0 * _t3 + 1.0);
        dd[11] = _rd3 * _t5 - _rd2 * _t3 + (_rd4 * _t6 - _rd5 * _t4);
        ((Double3x4Impl) dest).properties = Joml.BIT_RIGID;
        return dest;
    }

    /** Piece 2 of {@code toMatrix3x4}, split to fit the inline budget; reached only through it. */
    private Double3x4 toMatrix3x4_sec42bb4e_1_fma(Double3x4 dest, double[] dd, double _t0, double _t2, double _t3, double _t4, double _t5, double _t6, double _t8, double _t9, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5) {
        dd[7] = java.lang.Math.fma(_rd2, _t4, -(_rd4 * _t5)) + java.lang.Math.fma(_rd3, _t6, -_rd5 * _t3);
        dd[8] = java.lang.Math.fma(_rd1, _t5, -_t8);
        dd[9] = java.lang.Math.fma(_rd1, _t3, _t9);
        dd[10] = java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0));
        dd[11] = java.lang.Math.fma(_rd3, _t5, -(_rd2 * _t3)) + java.lang.Math.fma(_rd4, _t6, -_rd5 * _t4);
        ((Double3x4Impl) dest).properties = Joml.BIT_RIGID;
        return dest;
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_lh_fma(Double3R dir, Double3R up, @Mutated DoubleDualQuat dest) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        double dirX = dirData[0];
        double dirY = dirData[1];
        double dirZ = dirData[2];
        double upX = upData[0];
        double upY = upData[1];
        double upZ = upData[2];
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, dest);
        double _t12 = 1.0 / java.lang.Math.sqrt(_t6);
        double _t21 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t30 = java.lang.Math.fma(dirZ, _t21, -dirY * _t22);
        double _t31 = java.lang.Math.fma(dirY, _t23, -(dirX * _t21));
        double _t32 = java.lang.Math.fma(dirX, _t22, -(dirZ * _t23));
        return lookAlong_lh_sdfd26858_1_fma(dirX, dirY, dirZ, upX, upY, upZ, dest, sd, dd, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t30, _t31, _t32, java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30)));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_lh_mulAdd(Double3R dir, Double3R up, @Mutated DoubleDualQuat dest) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        double dirX = dirData[0];
        double dirY = dirData[1];
        double dirZ = dirData[2];
        double upX = upData[0];
        double upY = upData[1];
        double upZ = upData[2];
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dest);
        double _t12 = 1.0 / java.lang.Math.sqrt(_t6);
        double _t21 = upY - dirY * _sp0;
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upX - dirX * _sp0;
        double _t30 = dirZ * _t21 - dirY * _t22;
        double _t31 = dirY * _t23 - dirX * _t21;
        double _t32 = dirX * _t22 - dirZ * _t23;
        return lookAlong_lh_sdfd26858_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dest, sd, dd, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t30, _t31, _t32, _t31 * _t31 + (_t32 * _t32 + _t30 * _t30));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat lookAlong_lh_fma(Double3R dir, Double3R up) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        return lookAlong_lh_fma(dirData[0], dirData[1], dirData[2], upData[0], upData[1], upData[2]);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat lookAlong_lh_mulAdd(Double3R dir, Double3R up) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        return lookAlong_lh_mulAdd(dirData[0], dirData[1], dirData[2], upData[0], upData[1], upData[2]);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_lh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, dest);
        double _t12 = 1.0 / java.lang.Math.sqrt(_t6);
        double _t21 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t30 = java.lang.Math.fma(dirZ, _t21, -dirY * _t22);
        double _t31 = java.lang.Math.fma(dirY, _t23, -(dirX * _t21));
        double _t32 = java.lang.Math.fma(dirX, _t22, -(dirZ * _t23));
        return lookAlong_lh_sdfd26858_1_fma(dirX, dirY, dirZ, upX, upY, upZ, dest, sd, dd, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t30, _t31, _t32, java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30)));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_lh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dest);
        double _t12 = 1.0 / java.lang.Math.sqrt(_t6);
        double _t21 = upY - dirY * _sp0;
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upX - dirX * _sp0;
        double _t30 = dirZ * _t21 - dirY * _t22;
        double _t31 = dirY * _t23 - dirX * _t21;
        double _t32 = dirX * _t22 - dirZ * _t23;
        return lookAlong_lh_sdfd26858_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dest, sd, dd, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t30, _t31, _t32, _t31 * _t31 + (_t32 * _t32 + _t30 * _t30));
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_sdfd26858_1_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, DoubleDualQuat dest, double[] sd, double[] dd, double _t1, double _t7, double _t12, double _t13, double _t14, double _t15, double _t30, double _t31, double _t32, double _t35) {
        if (!(_t35 > java.lang.Math.fma(java.lang.Math.fma(_t7, _t7, _t35), 1.0097419586828951E-28, 2.2250738585072014E-308) && _t35 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, dest);
        double _t39 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t40 = _t30 * _t39;
        double _t41 = _t31 * _t39;
        double _t42 = _t32 * _t39;
        double _t43 = java.lang.Math.fma(-_t30, _t39, 1.0);
        double _t58 = java.lang.Math.fma(_t14, _t42, -(_t15 * _t40));
        double _t59 = java.lang.Math.fma(_t15, _t41, -(_t13 * _t42));
        return lookAlong_lh_sdfd26858_2_fma(dirZ, dest, sd, dd, _t1, _t12, _t13, _t14, _t30, _t39, _t40, _t41, _t43, java.lang.Math.fma(dirX, _t12, _t41), java.lang.Math.fma(_t31, _t39, -_t14), java.lang.Math.fma(_t13, _t40, -(_t14 * _t41)), java.lang.Math.fma(dirY, _t12, _t58), java.lang.Math.fma(dirY, _t12, -_t58), java.lang.Math.fma(_t32, _t39, _t59), java.lang.Math.fma(-_t32, _t39, _t59), java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(dirZ, _t12, 1.0)))), java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(_t1, _t12, 1.0)))), java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, _t43))));
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_sdfd26858_1_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, DoubleDualQuat dest, double[] sd, double[] dd, double _t1, double _t7, double _t12, double _t13, double _t14, double _t15, double _t30, double _t31, double _t32, double _t35) {
        if (!(_t35 > (_t7 * _t7 + _t35) * 1.0097419586828951E-28 + 2.2250738585072014E-308 && _t35 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dest);
        double _t39 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t40 = _t30 * _t39;
        double _t41 = _t31 * _t39;
        double _t42 = _t32 * _t39;
        double _t43 = 1.0 - _t30 * _t39;
        double _t58 = _t14 * _t42 - _t15 * _t40;
        double _t59 = _t15 * _t41 - _t13 * _t42;
        return lookAlong_lh_sdfd26858_2_mulAdd(dirZ, dest, sd, dd, _t1, _t12, _t13, _t14, _t30, _t39, _t40, _t41, _t43, dirX * _t12 + _t41, _t31 * _t39 - _t14, _t13 * _t40 - _t14 * _t41, dirY * _t12 + _t58, dirY * _t12 - _t58, _t32 * _t39 + _t59, _t59 - _t32 * _t39, _t13 * _t40 + (_t30 * _t39 + (dirZ * _t12 + 1.0) - _t14 * _t41), _t30 * _t39 + (_t14 * _t41 + (_t1 * _t12 + 1.0) - _t13 * _t40), dirZ * _t12 + (_t14 * _t41 + _t43 - _t13 * _t40));
    }

    /** Piece 3 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_sdfd26858_2_fma(double dirZ, DoubleDualQuat dest, double[] sd, double[] dd, double _t1, double _t12, double _t13, double _t14, double _t30, double _t39, double _t40, double _t41, double _t43, double _t44, double _t48, double _t56, double _t61, double _t63, double _t66, double _t67, double _t70, double _t72, double _t73) {
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t70);
        double _sp4 = 0.5 / java.lang.Math.sqrt(_t72);
        double _t76 = java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t1, _t12, _t43)));
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t73);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t76);
        double _t118, _t119, _t120, _t121;
        if (java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(_t30, _t39, _t56)) > 0.0) {
            _t118 = _sp1 * _t63;
            _t119 = _sp1 * _t67;
            _t120 = _sp1 * _t48;
            _t121 = 0.5 * java.lang.Math.sqrt(_t70);
        } else {
            if (_t40 > Math.max(_t56, _t13)) {
                _t118 = 0.5 * java.lang.Math.sqrt(_t72);
                _t119 = _sp4 * _t44;
                _t120 = _sp4 * _t66;
                _t121 = _sp4 * _t63;
            } else {
                if (_t56 > _t13) {
                    _t118 = _sp2 * _t66;
                    _t119 = _sp2 * _t61;
                    _t120 = 0.5 * java.lang.Math.sqrt(_t76);
                    _t121 = _sp2 * _t48;
                } else {
                    _t118 = _sp3 * _t44;
                    _t119 = 0.5 * java.lang.Math.sqrt(_t73);
                    _t120 = _sp3 * _t61;
                    _t121 = _sp3 * _t67;
                }
            }
        }
        return lookAlong_lh_sdfd26858_3_fma(dest, dd, _t118, _t119, _t120, _t121, sd[0], sd[1], sd[2], sd[3], sd[4], sd[5], sd[6], sd[7]);
    }

    /** Piece 3 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_sdfd26858_2_mulAdd(double dirZ, DoubleDualQuat dest, double[] sd, double[] dd, double _t1, double _t12, double _t13, double _t14, double _t30, double _t39, double _t40, double _t41, double _t43, double _t44, double _t48, double _t56, double _t61, double _t63, double _t66, double _t67, double _t70, double _t72, double _t73) {
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t70);
        double _sp4 = 0.5 / java.lang.Math.sqrt(_t72);
        double _t76 = _t13 * _t40 + (_t1 * _t12 + _t43 - _t14 * _t41);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t73);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t76);
        double _t118, _t119, _t120, _t121;
        if (dirZ * _t12 + (_t30 * _t39 + _t56) > 0.0) {
            _t118 = _sp1 * _t63;
            _t119 = _sp1 * _t67;
            _t120 = _sp1 * _t48;
            _t121 = 0.5 * java.lang.Math.sqrt(_t70);
        } else {
            if (_t40 > Math.max(_t56, _t13)) {
                _t118 = 0.5 * java.lang.Math.sqrt(_t72);
                _t119 = _sp4 * _t44;
                _t120 = _sp4 * _t66;
                _t121 = _sp4 * _t63;
            } else {
                if (_t56 > _t13) {
                    _t118 = _sp2 * _t66;
                    _t119 = _sp2 * _t61;
                    _t120 = 0.5 * java.lang.Math.sqrt(_t76);
                    _t121 = _sp2 * _t48;
                } else {
                    _t118 = _sp3 * _t44;
                    _t119 = 0.5 * java.lang.Math.sqrt(_t73);
                    _t120 = _sp3 * _t61;
                    _t121 = _sp3 * _t67;
                }
            }
        }
        return lookAlong_lh_sdfd26858_3_mulAdd(dest, dd, _t118, _t119, _t120, _t121, sd[0], sd[1], sd[2], sd[3], sd[4], sd[5], sd[6], sd[7]);
    }

    /** Piece 4 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_sdfd26858_3_fma(DoubleDualQuat dest, double[] dd, double _t118, double _t119, double _t120, double _t121, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5, double _rd6, double _rd7) {
        dd[0] = java.lang.Math.fma(_rd0, _t121, _rd3 * _t118) + java.lang.Math.fma(_rd1, _t119, -(_rd2 * _t120));
        dd[1] = java.lang.Math.fma(_rd1, _t121, _rd2 * _t118) + java.lang.Math.fma(_rd3, _t120, -_rd0 * _t119);
        dd[2] = java.lang.Math.fma(_rd0, _t120, _rd3 * _t119) + java.lang.Math.fma(_rd2, _t121, -(_rd1 * _t118));
        dd[3] = java.lang.Math.fma(_rd3, _t121, -_rd0 * _t118) - java.lang.Math.fma(_rd1, _t120, _rd2 * _t119);
        dd[4] = java.lang.Math.fma(_rd4, _t121, _rd7 * _t118) + java.lang.Math.fma(_rd5, _t119, -(_rd6 * _t120));
        dd[5] = java.lang.Math.fma(_rd5, _t121, _rd6 * _t118) + java.lang.Math.fma(_rd7, _t120, -_rd4 * _t119);
        dd[6] = java.lang.Math.fma(_rd4, _t120, _rd7 * _t119) + java.lang.Math.fma(_rd6, _t121, -(_rd5 * _t118));
        dd[7] = java.lang.Math.fma(_rd7, _t121, -_rd4 * _t118) - java.lang.Math.fma(_rd5, _t120, _rd6 * _t119);
        return dest;
    }

    /** Piece 4 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_sdfd26858_3_mulAdd(DoubleDualQuat dest, double[] dd, double _t118, double _t119, double _t120, double _t121, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5, double _rd6, double _rd7) {
        dd[0] = _rd0 * _t121 + _rd3 * _t118 + (_rd1 * _t119 - _rd2 * _t120);
        dd[1] = _rd1 * _t121 + _rd2 * _t118 + (_rd3 * _t120 - _rd0 * _t119);
        dd[2] = _rd0 * _t120 + _rd3 * _t119 + (_rd2 * _t121 - _rd1 * _t118);
        dd[3] = _rd3 * _t121 - _rd0 * _t118 - (_rd1 * _t120 + _rd2 * _t119);
        dd[4] = _rd4 * _t121 + _rd7 * _t118 + (_rd5 * _t119 - _rd6 * _t120);
        dd[5] = _rd5 * _t121 + _rd6 * _t118 + (_rd7 * _t120 - _rd4 * _t119);
        dd[6] = _rd4 * _t120 + _rd7 * _t119 + (_rd6 * _t121 - _rd5 * _t118);
        dd[7] = _rd7 * _t121 - _rd4 * _t118 - (_rd5 * _t120 + _rd6 * _t119);
        return dest;
    }

    /**
     * Private in-place self-form body of {@code lookAlong} for {@code Handedness.LEFT_HANDED};
     * reached only through the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat lookAlong_lh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        return lookAlong_lh_fma(dirX, dirY, dirZ, upX, upY, upZ, Joml.RETURN_NEW ? Joml.doubleDualQuat() : this);
    }

    /**
     * Private in-place self-form body of {@code lookAlong} for {@code Handedness.LEFT_HANDED};
     * reached only through the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat lookAlong_lh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        return lookAlong_lh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, Joml.RETURN_NEW ? Joml.doubleDualQuat() : this);
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleDualQuat lookAlong_lh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, @Mutated DoubleDualQuat dest) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t16 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        double _t18, _t19, _t20, _t21, _t22, _t23, _t24;
        if (_t16 == 0.0) {
            _t18 = 1.0;
            _t19 = 0.0;
            _t20 = 1.0;
            _t21 = 0.0;
            _t22 = 0.0;
            _t23 = 0.0;
            _t24 = 1.0;
        } else {
            _t18 = _t8;
            _t19 = upX * _t1;
            _t20 = upY * _t1;
            _t21 = _t9;
            _t22 = _t10;
            _t23 = upZ * _t1;
            _t24 = 1.0 / java.lang.Math.sqrt(_t16);
        }
        double _t27 = _t21 * _t24;
        double _t28 = _t24 * _t18;
        double _t29 = java.lang.Math.abs(_t27);
        double _t30 = java.lang.Math.abs(_t28);
        double _t33 = detCold(_t19, _t20, _t21, _t22);
        double _t34 = detCold(_t23, _t19, _t18, _t21);
        double _t35 = detCold(_t20, _t23, _t22, _t18);
        return lookAlong_lh_degenerate_s70dff771_1_fma(dest, this.data, ((DoubleDualQuatImpl) dest).data, _t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(-_t24, _t18, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleDualQuat lookAlong_lh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, @Mutated DoubleDualQuat dest) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t16 = _t8 * _t8 + (_t9 * _t9 + _t10 * _t10);
        double _t18, _t19, _t20, _t21, _t22, _t23, _t24;
        if (_t16 == 0.0) {
            _t18 = 1.0;
            _t19 = 0.0;
            _t20 = 1.0;
            _t21 = 0.0;
            _t22 = 0.0;
            _t23 = 0.0;
            _t24 = 1.0;
        } else {
            _t18 = _t8;
            _t19 = upX * _t1;
            _t20 = upY * _t1;
            _t21 = _t9;
            _t22 = _t10;
            _t23 = upZ * _t1;
            _t24 = 1.0 / java.lang.Math.sqrt(_t16);
        }
        double _t27 = _t21 * _t24;
        double _t28 = _t24 * _t18;
        double _t29 = java.lang.Math.abs(_t27);
        double _t30 = java.lang.Math.abs(_t28);
        double _t33 = detCold(_t19, _t20, _t21, _t22);
        double _t34 = detCold(_t23, _t19, _t18, _t21);
        double _t35 = detCold(_t20, _t23, _t22, _t18);
        return lookAlong_lh_degenerate_s70dff771_1_mulAdd(dest, this.data, ((DoubleDualQuatImpl) dest).data, _t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, 1.0 - _t24 * _t18, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    /** Piece 2 of {@code lookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_degenerate_s70dff771_1_fma(DoubleDualQuat dest, double[] sd, double[] dd, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
        double _t48, _t49, _t50, _t52;
        if (_t46 <= _t16 * java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t19, _t19, _t20 * _t20)) * 5.048709793414476E-29) {
            if (_t29 > _t30) {
                _t48 = 0.0;
                _t49 = -_t26;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t26, _t26, _t43 * _t43));
            } else {
                _t48 = _t26;
                _t49 = 0.0;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t26, _t26, _t43 * _t43));
            }
        } else {
            _t48 = _t33;
            _t49 = _t35;
            _t50 = _t34;
            _t52 = 1.0 / java.lang.Math.sqrt(_t46);
        }
        double _t53 = _t52 * _t48;
        double _t54 = _t52 * _t49;
        double _t56 = _t52 * _t50;
        double _t73 = java.lang.Math.fma(_t56, _t27, -(_t54 * _t26));
        return lookAlong_lh_degenerate_s70dff771_2_fma(dest, sd, dd, _t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), java.lang.Math.fma(_t54, _t28, -(_t53 * _t27)), java.lang.Math.fma(_t53, _t26, -(_t56 * _t28)), java.lang.Math.fma(_t22, _t24, _t73), java.lang.Math.fma(_t22, _t24, -_t73), java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(_t24, _t18, 1.0)))));
    }

    /** Piece 2 of {@code lookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_degenerate_s70dff771_1_mulAdd(DoubleDualQuat dest, double[] sd, double[] dd, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
        double _t48, _t49, _t50, _t52;
        if (_t46 <= _t16 * (_t23 * _t23 + (_t19 * _t19 + _t20 * _t20)) * 5.048709793414476E-29) {
            if (_t29 > _t30) {
                _t48 = 0.0;
                _t49 = -_t26;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(_t26 * _t26 + _t43 * _t43);
            } else {
                _t48 = _t26;
                _t49 = 0.0;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(_t26 * _t26 + _t43 * _t43);
            }
        } else {
            _t48 = _t33;
            _t49 = _t35;
            _t50 = _t34;
            _t52 = 1.0 / java.lang.Math.sqrt(_t46);
        }
        double _t53 = _t52 * _t48;
        double _t54 = _t52 * _t49;
        double _t56 = _t52 * _t50;
        double _t73 = _t56 * _t27 - _t54 * _t26;
        return lookAlong_lh_degenerate_s70dff771_2_mulAdd(dest, sd, dd, _t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t54 * _t28 - _t53 * _t27, _t53 * _t26 - _t56 * _t28, _t22 * _t24 + _t73, _t22 * _t24 - _t73, _t54 * _t28 + (_t52 * _t49 + (_t24 * _t18 + 1.0) - _t53 * _t27));
    }

    /**
     * Piece 3 of {@code lookAlong_lh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_lh_degenerate_s70dff771_2_fma(DoubleDualQuat dest, double[] sd, double[] dd, double _t18, double _t24, double _t27, double _t28, double _t32, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t76, double _t77, double _t81) {
        double _t83 = java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t54, _t28, java.lang.Math.fma(_t53, _t27, _t32)));
        double _t84 = java.lang.Math.fma(_t24, _t18, java.lang.Math.fma(-_t54, _t28, java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t52, -_t49, 1.0))));
        double _t87 = java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t52, -_t49, _t32)));
        return lookAlong_lh_degenerate_s70dff771_3_fma(dest, sd, dd, _t18, _t24, _t28, _t49, _t52, _t54, _t57, _t59, _t69, _t76, _t77, _t81, _t83, _t84, 0.5 / java.lang.Math.sqrt(_t81), 0.5 / java.lang.Math.sqrt(_t83), _t87, 0.5 / java.lang.Math.sqrt(_t84), 0.5 / java.lang.Math.sqrt(_t87), java.lang.Math.fma(_t52, _t50, _t72), java.lang.Math.fma(-_t52, _t50, _t72));
    }

    /**
     * Piece 3 of {@code lookAlong_lh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_lh_degenerate_s70dff771_2_mulAdd(DoubleDualQuat dest, double[] sd, double[] dd, double _t18, double _t24, double _t27, double _t28, double _t32, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t76, double _t77, double _t81) {
        double _t83 = _t52 * _t49 + (_t53 * _t27 + _t32 - _t54 * _t28);
        double _t84 = _t24 * _t18 + (_t53 * _t27 + (1.0 - _t52 * _t49) - _t54 * _t28);
        double _t87 = _t54 * _t28 + (_t32 - _t52 * _t49 - _t53 * _t27);
        return lookAlong_lh_degenerate_s70dff771_3_mulAdd(dest, sd, dd, _t18, _t24, _t28, _t49, _t52, _t54, _t57, _t59, _t69, _t76, _t77, _t81, _t83, _t84, 0.5 / java.lang.Math.sqrt(_t81), 0.5 / java.lang.Math.sqrt(_t83), _t87, 0.5 / java.lang.Math.sqrt(_t84), 0.5 / java.lang.Math.sqrt(_t87), _t52 * _t50 + _t72, _t72 - _t52 * _t50);
    }

    /**
     * Piece 4 of {@code lookAlong_lh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_lh_degenerate_s70dff771_3_fma(DoubleDualQuat dest, double[] sd, double[] dd, double _t18, double _t24, double _t28, double _t49, double _t52, double _t54, double _t57, double _t59, double _t69, double _t76, double _t77, double _t81, double _t83, double _t84, double _sp0, double _sp3, double _t87, double _sp2, double _sp1, double _t97, double _t98) {
        double _t131, _t132, _t133, _t134;
        if (java.lang.Math.fma(_t24, _t18, java.lang.Math.fma(_t52, _t49, _t69)) > 0.0) {
            _t131 = _sp0 * _t77;
            _t132 = _sp0 * _t98;
            _t133 = _sp0 * _t59;
            _t134 = 0.5 * java.lang.Math.sqrt(_t81);
        } else {
            if (_t54 > Math.max(_t69, _t28)) {
                _t131 = 0.5 * java.lang.Math.sqrt(_t83);
                _t132 = _sp3 * _t57;
                _t133 = _sp3 * _t97;
                _t134 = _sp3 * _t77;
            } else {
                if (_t69 > _t28) {
                    _t131 = _sp1 * _t97;
                    _t132 = _sp1 * _t76;
                    _t133 = 0.5 * java.lang.Math.sqrt(_t87);
                    _t134 = _sp1 * _t59;
                } else {
                    _t131 = _sp2 * _t57;
                    _t132 = 0.5 * java.lang.Math.sqrt(_t84);
                    _t133 = _sp2 * _t76;
                    _t134 = _sp2 * _t98;
                }
            }
        }
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = java.lang.Math.fma(_rd0, _t134, _rd3 * _t131) + java.lang.Math.fma(_rd1, _t132, -(_rd2 * _t133));
        return lookAlong_lh_degenerate_s70dff771_4_fma(dest, dd, _t131, _t132, _t133, _t134, _rd0, _rd1, _rd2, _rd3, _rd4, _rd5, _rd6, _rd7);
    }

    /**
     * Piece 4 of {@code lookAlong_lh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_lh_degenerate_s70dff771_3_mulAdd(DoubleDualQuat dest, double[] sd, double[] dd, double _t18, double _t24, double _t28, double _t49, double _t52, double _t54, double _t57, double _t59, double _t69, double _t76, double _t77, double _t81, double _t83, double _t84, double _sp0, double _sp3, double _t87, double _sp2, double _sp1, double _t97, double _t98) {
        double _t131, _t132, _t133, _t134;
        if (_t24 * _t18 + (_t52 * _t49 + _t69) > 0.0) {
            _t131 = _sp0 * _t77;
            _t132 = _sp0 * _t98;
            _t133 = _sp0 * _t59;
            _t134 = 0.5 * java.lang.Math.sqrt(_t81);
        } else {
            if (_t54 > Math.max(_t69, _t28)) {
                _t131 = 0.5 * java.lang.Math.sqrt(_t83);
                _t132 = _sp3 * _t57;
                _t133 = _sp3 * _t97;
                _t134 = _sp3 * _t77;
            } else {
                if (_t69 > _t28) {
                    _t131 = _sp1 * _t97;
                    _t132 = _sp1 * _t76;
                    _t133 = 0.5 * java.lang.Math.sqrt(_t87);
                    _t134 = _sp1 * _t59;
                } else {
                    _t131 = _sp2 * _t57;
                    _t132 = 0.5 * java.lang.Math.sqrt(_t84);
                    _t133 = _sp2 * _t76;
                    _t134 = _sp2 * _t98;
                }
            }
        }
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = _rd0 * _t134 + _rd3 * _t131 + (_rd1 * _t132 - _rd2 * _t133);
        return lookAlong_lh_degenerate_s70dff771_4_mulAdd(dest, dd, _t131, _t132, _t133, _t134, _rd0, _rd1, _rd2, _rd3, _rd4, _rd5, _rd6, _rd7);
    }

    /**
     * Piece 5 of {@code lookAlong_lh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_lh_degenerate_s70dff771_4_fma(DoubleDualQuat dest, double[] dd, double _t131, double _t132, double _t133, double _t134, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5, double _rd6, double _rd7) {
        dd[1] = java.lang.Math.fma(_rd1, _t134, _rd2 * _t131) + java.lang.Math.fma(_rd3, _t133, -_rd0 * _t132);
        dd[2] = java.lang.Math.fma(_rd0, _t133, _rd3 * _t132) + java.lang.Math.fma(_rd2, _t134, -(_rd1 * _t131));
        dd[3] = java.lang.Math.fma(_rd3, _t134, -_rd0 * _t131) - java.lang.Math.fma(_rd1, _t133, _rd2 * _t132);
        dd[4] = java.lang.Math.fma(_rd4, _t134, _rd7 * _t131) + java.lang.Math.fma(_rd5, _t132, -(_rd6 * _t133));
        dd[5] = java.lang.Math.fma(_rd5, _t134, _rd6 * _t131) + java.lang.Math.fma(_rd7, _t133, -_rd4 * _t132);
        dd[6] = java.lang.Math.fma(_rd4, _t133, _rd7 * _t132) + java.lang.Math.fma(_rd6, _t134, -(_rd5 * _t131));
        dd[7] = java.lang.Math.fma(_rd7, _t134, -_rd4 * _t131) - java.lang.Math.fma(_rd5, _t133, _rd6 * _t132);
        return dest;
    }

    /**
     * Piece 5 of {@code lookAlong_lh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_lh_degenerate_s70dff771_4_mulAdd(DoubleDualQuat dest, double[] dd, double _t131, double _t132, double _t133, double _t134, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5, double _rd6, double _rd7) {
        dd[1] = _rd1 * _t134 + _rd2 * _t131 + (_rd3 * _t133 - _rd0 * _t132);
        dd[2] = _rd0 * _t133 + _rd3 * _t132 + (_rd2 * _t134 - _rd1 * _t131);
        dd[3] = _rd3 * _t134 - _rd0 * _t131 - (_rd1 * _t133 + _rd2 * _t132);
        dd[4] = _rd4 * _t134 + _rd7 * _t131 + (_rd5 * _t132 - _rd6 * _t133);
        dd[5] = _rd5 * _t134 + _rd6 * _t131 + (_rd7 * _t133 - _rd4 * _t132);
        dd[6] = _rd4 * _t133 + _rd7 * _t132 + (_rd6 * _t134 - _rd5 * _t131);
        dd[7] = _rd7 * _t134 - _rd4 * _t131 - (_rd5 * _t133 + _rd6 * _t132);
        return dest;
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_rh_fma(Double3R dir, Double3R up, @Mutated DoubleDualQuat dest) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        double dirX = dirData[0];
        double dirY = dirData[1];
        double dirZ = dirData[2];
        double upX = upData[0];
        double upY = upData[1];
        double upZ = upData[2];
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, dest);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        return lookAlong_rh_sddf1a146_1_fma(dirX, dirY, dirZ, upX, upY, upZ, dest, sd, dd, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0), java.lang.Math.fma(dirY, _t22, -(dirZ * _t23)), java.lang.Math.fma(dirX, _t23, -(dirY * _t24)), java.lang.Math.fma(dirZ, _t24, -dirX * _t22));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_rh_mulAdd(Double3R dir, Double3R up, @Mutated DoubleDualQuat dest) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        double dirX = dirData[0];
        double dirY = dirData[1];
        double dirZ = dirData[2];
        double upX = upData[0];
        double upY = upData[1];
        double upZ = upData[2];
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dest);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upY - dirY * _sp0;
        double _t24 = upX - dirX * _sp0;
        return lookAlong_rh_sddf1a146_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dest, sd, dd, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0, dirY * _t22 - dirZ * _t23, dirX * _t23 - dirY * _t24, dirZ * _t24 - dirX * _t22);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat lookAlong_rh_fma(Double3R dir, Double3R up) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        return lookAlong_rh_fma(dirData[0], dirData[1], dirData[2], upData[0], upData[1], upData[2]);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat lookAlong_rh_mulAdd(Double3R dir, Double3R up) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        return lookAlong_rh_mulAdd(dirData[0], dirData[1], dirData[2], upData[0], upData[1], upData[2]);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_rh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, dest);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        return lookAlong_rh_sddf1a146_1_fma(dirX, dirY, dirZ, upX, upY, upZ, dest, sd, dd, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0), java.lang.Math.fma(dirY, _t22, -(dirZ * _t23)), java.lang.Math.fma(dirX, _t23, -(dirY * _t24)), java.lang.Math.fma(dirZ, _t24, -dirX * _t22));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_rh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dest);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upY - dirY * _sp0;
        double _t24 = upX - dirX * _sp0;
        return lookAlong_rh_sddf1a146_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dest, sd, dd, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0, dirY * _t22 - dirZ * _t23, dirX * _t23 - dirY * _t24, dirZ * _t24 - dirX * _t22);
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_rh_sddf1a146_1_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, DoubleDualQuat dest, double[] sd, double[] dd, double _t0, double _t8, double _t13, double _t14, double _t15, double _t16, double _t17, double _t31, double _t32, double _t33) {
        double _t36 = java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33));
        if (!(_t36 > java.lang.Math.fma(java.lang.Math.fma(_t8, _t8, _t36), 1.0097419586828951E-28, 2.2250738585072014E-308) && _t36 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, dest);
        double _t40 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t41 = _t32 * _t40;
        double _t42 = _t31 * _t40;
        double _t43 = _t33 * _t40;
        double _t58 = java.lang.Math.fma(_t16, _t42, -_t14 * _t43);
        double _t59 = java.lang.Math.fma(_t15, _t43, -_t16 * _t41);
        double _t71 = java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, _t17)));
        return lookAlong_rh_sddf1a146_2_fma(dest, sd, dd, _t0, _t13, _t14, _t15, _t17, _t31, _t40, _t41, _t42, java.lang.Math.fma(dirX, _t13, _t41), java.lang.Math.fma(_t32, _t40, -_t14), java.lang.Math.fma(_t14, _t41, -_t15 * _t42), java.lang.Math.fma(-dirY, _t13, _t58), -_t16 - _t58, java.lang.Math.fma(_t33, _t40, _t59), java.lang.Math.fma(-_t33, _t40, _t59), _t71, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t0, _t13, 1.0)))), 0.5 / java.lang.Math.sqrt(_t71));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_rh_sddf1a146_1_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, DoubleDualQuat dest, double[] sd, double[] dd, double _t0, double _t8, double _t13, double _t14, double _t15, double _t16, double _t17, double _t31, double _t32, double _t33) {
        double _t36 = _t32 * _t32 + (_t31 * _t31 + _t33 * _t33);
        if (!(_t36 > (_t8 * _t8 + _t36) * 1.0097419586828951E-28 + 2.2250738585072014E-308 && _t36 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dest);
        double _t40 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t41 = _t32 * _t40;
        double _t42 = _t31 * _t40;
        double _t43 = _t33 * _t40;
        double _t58 = _t16 * _t42 - _t14 * _t43;
        double _t59 = _t15 * _t43 - _t16 * _t41;
        double _t71 = _t31 * _t40 + (_t15 * _t42 + _t17 - _t14 * _t41);
        return lookAlong_rh_sddf1a146_2_mulAdd(dest, sd, dd, _t0, _t13, _t14, _t15, _t17, _t31, _t40, _t41, _t42, dirX * _t13 + _t41, _t32 * _t40 - _t14, _t14 * _t41 - _t15 * _t42, _t58 - dirY * _t13, -_t16 - _t58, _t33 * _t40 + _t59, _t59 - _t33 * _t40, _t71, _t14 * _t41 + (_t31 * _t40 + (_t0 * _t13 + 1.0) - _t15 * _t42), 0.5 / java.lang.Math.sqrt(_t71));
    }

    /**
     * Piece 3 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_rh_sddf1a146_2_fma(DoubleDualQuat dest, double[] sd, double[] dd, double _t0, double _t13, double _t14, double _t15, double _t17, double _t31, double _t40, double _t41, double _t42, double _t45, double _t49, double _t57, double _t63, double _t65, double _t67, double _t68, double _t71, double _t72, double _sp2) {
        double _t74 = java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(-_t31, _t40, _t17)));
        double _sp4 = 0.5 / java.lang.Math.sqrt(_t74);
        double _t78 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, java.lang.Math.fma(-_t31, _t40, 1.0))));
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t72);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t78);
        double _t119, _t120, _t121, _t122;
        if (java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t31, _t40, _t57)) > 0.0) {
            _t119 = _sp1 * _t45;
            _t120 = 0.5 * java.lang.Math.sqrt(_t72);
            _t121 = _sp1 * _t65;
            _t122 = _sp1 * _t68;
        } else {
            if (_t42 > Math.max(_t57, -_t15)) {
                _t119 = _sp2 * _t67;
                _t120 = _sp2 * _t65;
                _t121 = 0.5 * java.lang.Math.sqrt(_t71);
                _t122 = _sp2 * _t49;
            } else {
                if (_t57 > -_t15) {
                    _t119 = 0.5 * java.lang.Math.sqrt(_t74);
                    _t120 = _sp4 * _t45;
                    _t121 = _sp4 * _t67;
                    _t122 = _sp4 * _t63;
                } else {
                    _t119 = _sp3 * _t63;
                    _t120 = _sp3 * _t68;
                    _t121 = _sp3 * _t49;
                    _t122 = 0.5 * java.lang.Math.sqrt(_t78);
                }
            }
        }
        return lookAlong_rh_sddf1a146_3_fma(dest, sd, dd, _t119, _t120, _t121, _t122, sd[0], sd[1], sd[2], sd[3], sd[4], sd[5]);
    }

    /**
     * Piece 3 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_rh_sddf1a146_2_mulAdd(DoubleDualQuat dest, double[] sd, double[] dd, double _t0, double _t13, double _t14, double _t15, double _t17, double _t31, double _t40, double _t41, double _t42, double _t45, double _t49, double _t57, double _t63, double _t65, double _t67, double _t68, double _t71, double _t72, double _sp2) {
        double _t74 = _t14 * _t41 + (_t17 - _t31 * _t40 - _t15 * _t42);
        double _sp4 = 0.5 / java.lang.Math.sqrt(_t74);
        double _t78 = _t0 * _t13 + (_t15 * _t42 + (1.0 - _t31 * _t40) - _t14 * _t41);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t72);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t78);
        double _t119, _t120, _t121, _t122;
        if (_t0 * _t13 + (_t31 * _t40 + _t57) > 0.0) {
            _t119 = _sp1 * _t45;
            _t120 = 0.5 * java.lang.Math.sqrt(_t72);
            _t121 = _sp1 * _t65;
            _t122 = _sp1 * _t68;
        } else {
            if (_t42 > Math.max(_t57, -_t15)) {
                _t119 = _sp2 * _t67;
                _t120 = _sp2 * _t65;
                _t121 = 0.5 * java.lang.Math.sqrt(_t71);
                _t122 = _sp2 * _t49;
            } else {
                if (_t57 > -_t15) {
                    _t119 = 0.5 * java.lang.Math.sqrt(_t74);
                    _t120 = _sp4 * _t45;
                    _t121 = _sp4 * _t67;
                    _t122 = _sp4 * _t63;
                } else {
                    _t119 = _sp3 * _t63;
                    _t120 = _sp3 * _t68;
                    _t121 = _sp3 * _t49;
                    _t122 = 0.5 * java.lang.Math.sqrt(_t78);
                }
            }
        }
        return lookAlong_rh_sddf1a146_3_mulAdd(dest, sd, dd, _t119, _t120, _t121, _t122, sd[0], sd[1], sd[2], sd[3], sd[4], sd[5]);
    }

    /**
     * Piece 4 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_rh_sddf1a146_3_fma(DoubleDualQuat dest, double[] sd, double[] dd, double _t119, double _t120, double _t121, double _t122, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5) {
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = java.lang.Math.fma(_rd0, _t120, _rd3 * _t121) + java.lang.Math.fma(_rd1, _t122, -(_rd2 * _t119));
        dd[1] = java.lang.Math.fma(_rd1, _t120, _rd2 * _t121) + java.lang.Math.fma(_rd3, _t119, -_rd0 * _t122);
        dd[2] = java.lang.Math.fma(_rd0, _t119, _rd3 * _t122) + java.lang.Math.fma(_rd2, _t120, -(_rd1 * _t121));
        dd[3] = java.lang.Math.fma(_rd3, _t120, -_rd0 * _t121) - java.lang.Math.fma(_rd1, _t119, _rd2 * _t122);
        dd[4] = java.lang.Math.fma(_rd4, _t120, _rd7 * _t121) + java.lang.Math.fma(_rd5, _t122, -(_rd6 * _t119));
        dd[5] = java.lang.Math.fma(_rd5, _t120, _rd6 * _t121) + java.lang.Math.fma(_rd7, _t119, -_rd4 * _t122);
        dd[6] = java.lang.Math.fma(_rd4, _t119, _rd7 * _t122) + java.lang.Math.fma(_rd6, _t120, -(_rd5 * _t121));
        dd[7] = java.lang.Math.fma(_rd7, _t120, -_rd4 * _t121) - java.lang.Math.fma(_rd5, _t119, _rd6 * _t122);
        return dest;
    }

    /**
     * Piece 4 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_rh_sddf1a146_3_mulAdd(DoubleDualQuat dest, double[] sd, double[] dd, double _t119, double _t120, double _t121, double _t122, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5) {
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = _rd0 * _t120 + _rd3 * _t121 + (_rd1 * _t122 - _rd2 * _t119);
        dd[1] = _rd1 * _t120 + _rd2 * _t121 + (_rd3 * _t119 - _rd0 * _t122);
        dd[2] = _rd0 * _t119 + _rd3 * _t122 + (_rd2 * _t120 - _rd1 * _t121);
        dd[3] = _rd3 * _t120 - _rd0 * _t121 - (_rd1 * _t119 + _rd2 * _t122);
        dd[4] = _rd4 * _t120 + _rd7 * _t121 + (_rd5 * _t122 - _rd6 * _t119);
        dd[5] = _rd5 * _t120 + _rd6 * _t121 + (_rd7 * _t119 - _rd4 * _t122);
        dd[6] = _rd4 * _t119 + _rd7 * _t122 + (_rd6 * _t120 - _rd5 * _t121);
        dd[7] = _rd7 * _t120 - _rd4 * _t121 - (_rd5 * _t119 + _rd6 * _t122);
        return dest;
    }

    /**
     * Private in-place self-form body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED};
     * reached only through the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat lookAlong_rh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        return lookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ, Joml.RETURN_NEW ? Joml.doubleDualQuat() : this);
    }

    /**
     * Private in-place self-form body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED};
     * reached only through the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat lookAlong_rh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        return lookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, Joml.RETURN_NEW ? Joml.doubleDualQuat() : this);
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleDualQuat lookAlong_rh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, @Mutated DoubleDualQuat dest) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t16 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        double _t18, _t19, _t20, _t21, _t22, _t23, _t24;
        if (_t16 == 0.0) {
            _t18 = -1.0;
            _t19 = 0.0;
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 1.0;
            _t23 = 0.0;
            _t24 = 1.0;
        } else {
            _t18 = _t8;
            _t19 = _t9;
            _t20 = _t10;
            _t21 = upX * _t1;
            _t22 = upY * _t1;
            _t23 = upZ * _t1;
            _t24 = 1.0 / java.lang.Math.sqrt(_t16);
        }
        double _t27 = _t19 * _t24;
        double _t28 = _t18 * _t24;
        double _t29 = java.lang.Math.abs(_t27);
        double _t30 = java.lang.Math.abs(_t28);
        double _t33 = detCold(_t19, _t20, _t21, _t22);
        double _t34 = detCold(_t18, _t19, _t23, _t21);
        double _t35 = detCold(_t20, _t18, _t22, _t23);
        return lookAlong_rh_degenerate_s73d0647b_1_fma(dest, this.data, ((DoubleDualQuatImpl) dest).data, _t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(_t18, _t24, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleDualQuat lookAlong_rh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, @Mutated DoubleDualQuat dest) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t16 = _t8 * _t8 + (_t9 * _t9 + _t10 * _t10);
        double _t18, _t19, _t20, _t21, _t22, _t23, _t24;
        if (_t16 == 0.0) {
            _t18 = -1.0;
            _t19 = 0.0;
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 1.0;
            _t23 = 0.0;
            _t24 = 1.0;
        } else {
            _t18 = _t8;
            _t19 = _t9;
            _t20 = _t10;
            _t21 = upX * _t1;
            _t22 = upY * _t1;
            _t23 = upZ * _t1;
            _t24 = 1.0 / java.lang.Math.sqrt(_t16);
        }
        double _t27 = _t19 * _t24;
        double _t28 = _t18 * _t24;
        double _t29 = java.lang.Math.abs(_t27);
        double _t30 = java.lang.Math.abs(_t28);
        double _t33 = detCold(_t19, _t20, _t21, _t22);
        double _t34 = detCold(_t18, _t19, _t23, _t21);
        double _t35 = detCold(_t20, _t18, _t22, _t23);
        return lookAlong_rh_degenerate_s73d0647b_1_mulAdd(dest, this.data, ((DoubleDualQuatImpl) dest).data, _t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, _t18 * _t24 + 1.0, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    /** Piece 2 of {@code lookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_rh_degenerate_s73d0647b_1_fma(DoubleDualQuat dest, double[] sd, double[] dd, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
        double _t48, _t49, _t50, _t52;
        if (_t46 <= _t16 * java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t21, _t21, _t22 * _t22)) * 5.048709793414476E-29) {
            if (_t29 > _t30) {
                _t48 = 0.0;
                _t49 = -_t26;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t26, _t26, _t43 * _t43));
            } else {
                _t48 = _t26;
                _t49 = 0.0;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t26, _t26, _t43 * _t43));
            }
        } else {
            _t48 = _t33;
            _t49 = _t35;
            _t50 = _t34;
            _t52 = 1.0 / java.lang.Math.sqrt(_t46);
        }
        double _t53 = _t52 * _t48;
        double _t54 = _t52 * _t49;
        double _t56 = _t52 * _t50;
        double _t73 = java.lang.Math.fma(_t54, _t26, _t56 * -_t27);
        return lookAlong_rh_degenerate_s73d0647b_2_fma(dest, sd, dd, _t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), java.lang.Math.fma(_t53, _t27, _t54 * -_t28), java.lang.Math.fma(_t56, _t28, _t53 * -_t26), java.lang.Math.fma(_t20, -_t24, _t73), -_t26 - _t73, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t54, _t28, _t31))), java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t54, -_t28, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t18, _t24, 1.0)))));
    }

    /** Piece 2 of {@code lookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_rh_degenerate_s73d0647b_1_mulAdd(DoubleDualQuat dest, double[] sd, double[] dd, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
        double _t48, _t49, _t50, _t52;
        if (_t46 <= _t16 * (_t23 * _t23 + (_t21 * _t21 + _t22 * _t22)) * 5.048709793414476E-29) {
            if (_t29 > _t30) {
                _t48 = 0.0;
                _t49 = -_t26;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(_t26 * _t26 + _t43 * _t43);
            } else {
                _t48 = _t26;
                _t49 = 0.0;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(_t26 * _t26 + _t43 * _t43);
            }
        } else {
            _t48 = _t33;
            _t49 = _t35;
            _t50 = _t34;
            _t52 = 1.0 / java.lang.Math.sqrt(_t46);
        }
        double _t53 = _t52 * _t48;
        double _t54 = _t52 * _t49;
        double _t56 = _t52 * _t50;
        double _t73 = _t54 * _t26 - _t56 * _t27;
        return lookAlong_rh_degenerate_s73d0647b_2_mulAdd(dest, sd, dd, _t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t53 * _t27 - _t54 * _t28, _t56 * _t28 - _t53 * _t26, _t73 - _t20 * _t24, -_t26 - _t73, _t52 * _t49 + (_t54 * _t28 + _t31 - _t53 * _t27), _t53 * _t27 + (_t52 * _t49 + (1.0 - _t18 * _t24) - _t54 * _t28));
    }

    /**
     * Piece 3 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_rh_degenerate_s73d0647b_2_fma(DoubleDualQuat dest, double[] sd, double[] dd, double _t18, double _t24, double _t27, double _t28, double _t31, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t76, double _t77, double _t81, double _t82) {
        double _t84 = java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t54, -_t28, java.lang.Math.fma(_t52, -_t49, _t31)));
        double _t88 = java.lang.Math.fma(-_t18, _t24, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(_t52, -_t49, 1.0))));
        return lookAlong_rh_degenerate_s73d0647b_3_fma(dest, sd, dd, _t18, _t24, _t28, _t49, _t52, _t54, _t57, _t59, _t69, _t76, _t77, _t81, _t82, 0.5 / java.lang.Math.sqrt(_t81), _t84, 0.5 / java.lang.Math.sqrt(_t84), _t88, 0.5 / java.lang.Math.sqrt(_t82), 0.5 / java.lang.Math.sqrt(_t88), java.lang.Math.fma(_t52, _t50, _t72), java.lang.Math.fma(-_t52, _t50, _t72));
    }

    /**
     * Piece 3 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_rh_degenerate_s73d0647b_2_mulAdd(DoubleDualQuat dest, double[] sd, double[] dd, double _t18, double _t24, double _t27, double _t28, double _t31, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t76, double _t77, double _t81, double _t82) {
        double _t84 = _t53 * _t27 + (_t31 - _t52 * _t49 - _t54 * _t28);
        double _t88 = _t54 * _t28 + (1.0 - _t52 * _t49) - _t53 * _t27 - _t18 * _t24;
        return lookAlong_rh_degenerate_s73d0647b_3_mulAdd(dest, sd, dd, _t18, _t24, _t28, _t49, _t52, _t54, _t57, _t59, _t69, _t76, _t77, _t81, _t82, 0.5 / java.lang.Math.sqrt(_t81), _t84, 0.5 / java.lang.Math.sqrt(_t84), _t88, 0.5 / java.lang.Math.sqrt(_t82), 0.5 / java.lang.Math.sqrt(_t88), _t52 * _t50 + _t72, _t72 - _t52 * _t50);
    }

    /**
     * Piece 4 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_rh_degenerate_s73d0647b_3_fma(DoubleDualQuat dest, double[] sd, double[] dd, double _t18, double _t24, double _t28, double _t49, double _t52, double _t54, double _t57, double _t59, double _t69, double _t76, double _t77, double _t81, double _t82, double _sp1, double _t84, double _sp3, double _t88, double _sp0, double _sp2, double _t97, double _t98) {
        double _t131, _t132, _t133, _t134;
        if (java.lang.Math.fma(_t18, -_t24, java.lang.Math.fma(_t52, _t49, _t69)) > 0.0) {
            _t131 = _sp0 * _t57;
            _t132 = 0.5 * java.lang.Math.sqrt(_t82);
            _t133 = _sp0 * _t77;
            _t134 = _sp0 * _t98;
        } else {
            if (_t54 > Math.max(_t69, -_t28)) {
                _t131 = _sp1 * _t97;
                _t132 = _sp1 * _t77;
                _t133 = 0.5 * java.lang.Math.sqrt(_t81);
                _t134 = _sp1 * _t59;
            } else {
                if (_t69 > -_t28) {
                    _t131 = 0.5 * java.lang.Math.sqrt(_t84);
                    _t132 = _sp3 * _t57;
                    _t133 = _sp3 * _t97;
                    _t134 = _sp3 * _t76;
                } else {
                    _t131 = _sp2 * _t76;
                    _t132 = _sp2 * _t98;
                    _t133 = _sp2 * _t59;
                    _t134 = 0.5 * java.lang.Math.sqrt(_t88);
                }
            }
        }
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = java.lang.Math.fma(_rd0, _t132, _rd3 * _t133) + java.lang.Math.fma(_rd1, _t134, -(_rd2 * _t131));
        return lookAlong_rh_degenerate_s73d0647b_4_fma(dest, dd, _t131, _t132, _t133, _t134, _rd0, _rd1, _rd2, _rd3, _rd4, _rd5, _rd6, _rd7);
    }

    /**
     * Piece 4 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_rh_degenerate_s73d0647b_3_mulAdd(DoubleDualQuat dest, double[] sd, double[] dd, double _t18, double _t24, double _t28, double _t49, double _t52, double _t54, double _t57, double _t59, double _t69, double _t76, double _t77, double _t81, double _t82, double _sp1, double _t84, double _sp3, double _t88, double _sp0, double _sp2, double _t97, double _t98) {
        double _t131, _t132, _t133, _t134;
        if (_t52 * _t49 + _t69 - _t18 * _t24 > 0.0) {
            _t131 = _sp0 * _t57;
            _t132 = 0.5 * java.lang.Math.sqrt(_t82);
            _t133 = _sp0 * _t77;
            _t134 = _sp0 * _t98;
        } else {
            if (_t54 > Math.max(_t69, -_t28)) {
                _t131 = _sp1 * _t97;
                _t132 = _sp1 * _t77;
                _t133 = 0.5 * java.lang.Math.sqrt(_t81);
                _t134 = _sp1 * _t59;
            } else {
                if (_t69 > -_t28) {
                    _t131 = 0.5 * java.lang.Math.sqrt(_t84);
                    _t132 = _sp3 * _t57;
                    _t133 = _sp3 * _t97;
                    _t134 = _sp3 * _t76;
                } else {
                    _t131 = _sp2 * _t76;
                    _t132 = _sp2 * _t98;
                    _t133 = _sp2 * _t59;
                    _t134 = 0.5 * java.lang.Math.sqrt(_t88);
                }
            }
        }
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = _rd0 * _t132 + _rd3 * _t133 + (_rd1 * _t134 - _rd2 * _t131);
        return lookAlong_rh_degenerate_s73d0647b_4_mulAdd(dest, dd, _t131, _t132, _t133, _t134, _rd0, _rd1, _rd2, _rd3, _rd4, _rd5, _rd6, _rd7);
    }

    /**
     * Piece 5 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_rh_degenerate_s73d0647b_4_fma(DoubleDualQuat dest, double[] dd, double _t131, double _t132, double _t133, double _t134, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5, double _rd6, double _rd7) {
        dd[1] = java.lang.Math.fma(_rd1, _t132, _rd2 * _t133) + java.lang.Math.fma(_rd3, _t131, -_rd0 * _t134);
        dd[2] = java.lang.Math.fma(_rd0, _t131, _rd3 * _t134) + java.lang.Math.fma(_rd2, _t132, -(_rd1 * _t133));
        dd[3] = java.lang.Math.fma(_rd3, _t132, -_rd0 * _t133) - java.lang.Math.fma(_rd1, _t131, _rd2 * _t134);
        dd[4] = java.lang.Math.fma(_rd4, _t132, _rd7 * _t133) + java.lang.Math.fma(_rd5, _t134, -(_rd6 * _t131));
        dd[5] = java.lang.Math.fma(_rd5, _t132, _rd6 * _t133) + java.lang.Math.fma(_rd7, _t131, -_rd4 * _t134);
        dd[6] = java.lang.Math.fma(_rd4, _t131, _rd7 * _t134) + java.lang.Math.fma(_rd6, _t132, -(_rd5 * _t133));
        dd[7] = java.lang.Math.fma(_rd7, _t132, -_rd4 * _t133) - java.lang.Math.fma(_rd5, _t131, _rd6 * _t134);
        return dest;
    }

    /**
     * Piece 5 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_rh_degenerate_s73d0647b_4_mulAdd(DoubleDualQuat dest, double[] dd, double _t131, double _t132, double _t133, double _t134, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5, double _rd6, double _rd7) {
        dd[1] = _rd1 * _t132 + _rd2 * _t133 + (_rd3 * _t131 - _rd0 * _t134);
        dd[2] = _rd0 * _t131 + _rd3 * _t134 + (_rd2 * _t132 - _rd1 * _t133);
        dd[3] = _rd3 * _t132 - _rd0 * _t133 - (_rd1 * _t131 + _rd2 * _t134);
        dd[4] = _rd4 * _t132 + _rd7 * _t133 + (_rd5 * _t134 - _rd6 * _t131);
        dd[5] = _rd5 * _t132 + _rd6 * _t133 + (_rd7 * _t131 - _rd4 * _t134);
        dd[6] = _rd4 * _t131 + _rd7 * _t134 + (_rd6 * _t132 - _rd5 * _t133);
        dd[7] = _rd7 * _t132 - _rd4 * _t133 - (_rd5 * _t131 + _rd6 * _t134);
        return dest;
    }

    /**
     * Apply a view rotation looking along {@code dir} from the origin to this dual quaternion and
     * store the result in {@code dest}.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this dual quaternion and {@code L} is the
     * "look along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within an angle of about 32 units in the last place of 1) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dir the direction to look along, i.e. the direction mapped to {@code -z}
     *        (right-handed) or {@code +z} (left-handed)
     * @param up the direction of "up"
     * @param handedness the handedness of the coordinate system to map into
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat lookAlong(Double3R dir, Double3R up, Handedness handedness, @Mutated DoubleDualQuat dest) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_lh_fma(dir, up, dest) : lookAlong_lh_mulAdd(dir, up, dest); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dir, up, dest) : lookAlong_rh_mulAdd(dir, up, dest); }
        }
    }

    /**
     * Apply a view rotation looking along {@code dir} from the origin to this dual quaternion.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this dual quaternion and {@code L} is the
     * "look along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within an angle of about 32 units in the last place of 1) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dir the direction to look along, i.e. the direction mapped to {@code -z}
     *        (right-handed) or {@code +z} (left-handed)
     * @param up the direction of "up"
     * @param handedness the handedness of the coordinate system to map into
     * @return this (a new instance when {@code Joml.RETURN_NEW} is enabled)
     */
    @Mutated public DoubleDualQuat lookAlong(Double3R dir, Double3R up, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_lh_fma(dir, up) : lookAlong_lh_mulAdd(dir, up); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dir, up) : lookAlong_rh_mulAdd(dir, up); }
        }
    }

    /**
     * Apply a view rotation looking along ({@code dirX}, {@code dirY}, {@code dirZ}) from the
     * origin to this dual quaternion and store the result in {@code dest}.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this dual quaternion and {@code L} is the
     * "look along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within an angle of about 32 units in the last place of 1) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dirX the {@code x} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirY the {@code y} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirZ the {@code z} component of the vector {@code (dirX, dirY, dirZ)}
     * @param upX the {@code x} component of the vector {@code (upX, upY, upZ)}
     * @param upY the {@code y} component of the vector {@code (upX, upY, upZ)}
     * @param upZ the {@code z} component of the vector {@code (upX, upY, upZ)}
     * @param handedness the handedness of the coordinate system to map into
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat lookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, Handedness handedness, @Mutated DoubleDualQuat dest) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_lh_fma(dirX, dirY, dirZ, upX, upY, upZ, dest) : lookAlong_lh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dest); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ, dest) : lookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dest); }
        }
    }

    /**
     * Apply a view rotation looking along ({@code dirX}, {@code dirY}, {@code dirZ}) from the
     * origin to this dual quaternion.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this dual quaternion and {@code L} is the
     * "look along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within an angle of about 32 units in the last place of 1) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dirX the {@code x} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirY the {@code y} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirZ the {@code z} component of the vector {@code (dirX, dirY, dirZ)}
     * @param upX the {@code x} component of the vector {@code (upX, upY, upZ)}
     * @param upY the {@code y} component of the vector {@code (upX, upY, upZ)}
     * @param upZ the {@code z} component of the vector {@code (upX, upY, upZ)}
     * @param handedness the handedness of the coordinate system to map into
     * @return this (a new instance when {@code Joml.RETURN_NEW} is enabled)
     */
    @Mutated public DoubleDualQuat lookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_lh_fma(dirX, dirY, dirZ, upX, upY, upZ) : lookAlong_lh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ) : lookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ); }
        }
    }

    /**
     * Apply a view rotation looking along {@code dir} from the origin to this dual quaternion and
     * store the result in {@code dest}.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this dual quaternion and {@code L} is the
     * "look along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within an angle of about 32 units in the last place of 1) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included.
     * <p>
     * Uses {@link Handedness#RIGHT_HANDED} for {@code handedness}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dir the direction to look along, i.e. the direction mapped to {@code -z}
     *        (right-handed) or {@code +z} (left-handed)
     * @param up the direction of "up"
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat lookAlong(Double3R dir, Double3R up, @Mutated DoubleDualQuat dest) { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dir, up, dest) : lookAlong_rh_mulAdd(dir, up, dest); }

    /**
     * Apply a view rotation looking along {@code dir} from the origin to this dual quaternion.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this dual quaternion and {@code L} is the
     * "look along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within an angle of about 32 units in the last place of 1) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included.
     * <p>
     * Uses {@link Handedness#RIGHT_HANDED} for {@code handedness}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dir the direction to look along, i.e. the direction mapped to {@code -z}
     *        (right-handed) or {@code +z} (left-handed)
     * @param up the direction of "up"
     * @return this (a new instance when {@code Joml.RETURN_NEW} is enabled)
     */
    @Mutated public DoubleDualQuat lookAlong(Double3R dir, Double3R up) { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dir, up) : lookAlong_rh_mulAdd(dir, up); }

    /**
     * Apply a view rotation looking along ({@code dirX}, {@code dirY}, {@code dirZ}) from the
     * origin to this dual quaternion and store the result in {@code dest}.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this dual quaternion and {@code L} is the
     * "look along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within an angle of about 32 units in the last place of 1) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included.
     * <p>
     * Uses {@link Handedness#RIGHT_HANDED} for {@code handedness}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dirX the {@code x} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirY the {@code y} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirZ the {@code z} component of the vector {@code (dirX, dirY, dirZ)}
     * @param upX the {@code x} component of the vector {@code (upX, upY, upZ)}
     * @param upY the {@code y} component of the vector {@code (upX, upY, upZ)}
     * @param upZ the {@code z} component of the vector {@code (upX, upY, upZ)}
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat lookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, @Mutated DoubleDualQuat dest) { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ, dest) : lookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dest); }

    /**
     * Apply a view rotation looking along ({@code dirX}, {@code dirY}, {@code dirZ}) from the
     * origin to this dual quaternion.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this dual quaternion and {@code L} is the
     * "look along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within an angle of about 32 units in the last place of 1) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included.
     * <p>
     * Uses {@link Handedness#RIGHT_HANDED} for {@code handedness}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dirX the {@code x} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirY the {@code y} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirZ the {@code z} component of the vector {@code (dirX, dirY, dirZ)}
     * @param upX the {@code x} component of the vector {@code (upX, upY, upZ)}
     * @param upY the {@code y} component of the vector {@code (upX, upY, upZ)}
     * @param upZ the {@code z} component of the vector {@code (upX, upY, upZ)}
     * @return this (a new instance when {@code Joml.RETURN_NEW} is enabled)
     */
    @Mutated public DoubleDualQuat lookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ) : lookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ); }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_lh_fma(Double3R dir, Double3R up, double epsilon, @Mutated DoubleDualQuat dest) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        double dirX = dirData[0];
        double dirY = dirData[1];
        double dirZ = dirData[2];
        double upX = upData[0];
        double upY = upData[1];
        double upZ = upData[2];
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest);
        double _t12 = 1.0 / java.lang.Math.sqrt(_t6);
        double _t21 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirX, _sp0, upX);
        return lookAlong_lh_s8fed854b_1_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest, sd, dd, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, java.lang.Math.fma(dirZ, _t21, -dirY * _t22), java.lang.Math.fma(dirY, _t23, -(dirX * _t21)), java.lang.Math.fma(dirX, _t22, -(dirZ * _t23)));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_lh_mulAdd(Double3R dir, Double3R up, double epsilon, @Mutated DoubleDualQuat dest) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        double dirX = dirData[0];
        double dirY = dirData[1];
        double dirZ = dirData[2];
        double upX = upData[0];
        double upY = upData[1];
        double upZ = upData[2];
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest);
        double _t12 = 1.0 / java.lang.Math.sqrt(_t6);
        double _t21 = upY - dirY * _sp0;
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upX - dirX * _sp0;
        return lookAlong_lh_s8fed854b_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest, sd, dd, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, dirZ * _t21 - dirY * _t22, dirY * _t23 - dirX * _t21, dirX * _t22 - dirZ * _t23);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat lookAlong_lh_fma(Double3R dir, Double3R up, double epsilon) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        return lookAlong_lh_fma(dirData[0], dirData[1], dirData[2], upData[0], upData[1], upData[2], epsilon);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat lookAlong_lh_mulAdd(Double3R dir, Double3R up, double epsilon) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        return lookAlong_lh_mulAdd(dirData[0], dirData[1], dirData[2], upData[0], upData[1], upData[2], epsilon);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_lh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest);
        double _t12 = 1.0 / java.lang.Math.sqrt(_t6);
        double _t21 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirX, _sp0, upX);
        return lookAlong_lh_s8fed854b_1_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest, sd, dd, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, java.lang.Math.fma(dirZ, _t21, -dirY * _t22), java.lang.Math.fma(dirY, _t23, -(dirX * _t21)), java.lang.Math.fma(dirX, _t22, -(dirZ * _t23)));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_lh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest);
        double _t12 = 1.0 / java.lang.Math.sqrt(_t6);
        double _t21 = upY - dirY * _sp0;
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upX - dirX * _sp0;
        return lookAlong_lh_s8fed854b_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest, sd, dd, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, dirZ * _t21 - dirY * _t22, dirY * _t23 - dirX * _t21, dirX * _t22 - dirZ * _t23);
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_s8fed854b_1_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, DoubleDualQuat dest, double[] sd, double[] dd, double _t1, double _t7, double _t12, double _t13, double _t14, double _t15, double _t30, double _t31, double _t32) {
        double _t35 = java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30));
        if (!(_t35 > java.lang.Math.fma(epsilon + 5.048709793414476E-29, java.lang.Math.fma(_t7, _t7, _t35), 2.2250738585072014E-308))) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest);
        double _t39 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t40 = _t30 * _t39;
        double _t41 = _t31 * _t39;
        double _t42 = _t32 * _t39;
        double _t58 = java.lang.Math.fma(_t14, _t42, -(_t15 * _t40));
        double _t59 = java.lang.Math.fma(_t15, _t41, -(_t13 * _t42));
        return lookAlong_lh_s8fed854b_2_fma(dirZ, dest, sd, dd, _t1, _t12, _t13, _t14, _t30, _t39, _t40, _t41, java.lang.Math.fma(-_t30, _t39, 1.0), java.lang.Math.fma(dirX, _t12, _t41), java.lang.Math.fma(_t31, _t39, -_t14), java.lang.Math.fma(_t13, _t40, -(_t14 * _t41)), java.lang.Math.fma(dirY, _t12, _t58), java.lang.Math.fma(dirY, _t12, -_t58), java.lang.Math.fma(_t32, _t39, _t59), java.lang.Math.fma(-_t32, _t39, _t59), java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(dirZ, _t12, 1.0)))), java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(_t1, _t12, 1.0)))));
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_s8fed854b_1_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, DoubleDualQuat dest, double[] sd, double[] dd, double _t1, double _t7, double _t12, double _t13, double _t14, double _t15, double _t30, double _t31, double _t32) {
        double _t35 = _t31 * _t31 + (_t32 * _t32 + _t30 * _t30);
        if (!(_t35 > (epsilon + 5.048709793414476E-29) * (_t7 * _t7 + _t35) + 2.2250738585072014E-308)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest);
        double _t39 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t40 = _t30 * _t39;
        double _t41 = _t31 * _t39;
        double _t42 = _t32 * _t39;
        double _t58 = _t14 * _t42 - _t15 * _t40;
        double _t59 = _t15 * _t41 - _t13 * _t42;
        return lookAlong_lh_s8fed854b_2_mulAdd(dirZ, dest, sd, dd, _t1, _t12, _t13, _t14, _t30, _t39, _t40, _t41, 1.0 - _t30 * _t39, dirX * _t12 + _t41, _t31 * _t39 - _t14, _t13 * _t40 - _t14 * _t41, dirY * _t12 + _t58, dirY * _t12 - _t58, _t32 * _t39 + _t59, _t59 - _t32 * _t39, _t13 * _t40 + (_t30 * _t39 + (dirZ * _t12 + 1.0) - _t14 * _t41), _t30 * _t39 + (_t14 * _t41 + (_t1 * _t12 + 1.0) - _t13 * _t40));
    }

    /** Piece 3 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_s8fed854b_2_fma(double dirZ, DoubleDualQuat dest, double[] sd, double[] dd, double _t1, double _t12, double _t13, double _t14, double _t30, double _t39, double _t40, double _t41, double _t43, double _t44, double _t48, double _t56, double _t61, double _t63, double _t66, double _t67, double _t70, double _t72) {
        double _t73 = java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, _t43)));
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t70);
        double _sp4 = 0.5 / java.lang.Math.sqrt(_t72);
        double _t76 = java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t1, _t12, _t43)));
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t73);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t76);
        double _t118, _t119, _t120, _t121;
        if (java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(_t30, _t39, _t56)) > 0.0) {
            _t118 = _sp1 * _t63;
            _t119 = _sp1 * _t67;
            _t120 = _sp1 * _t48;
            _t121 = 0.5 * java.lang.Math.sqrt(_t70);
        } else {
            if (_t40 > Math.max(_t56, _t13)) {
                _t118 = 0.5 * java.lang.Math.sqrt(_t72);
                _t119 = _sp4 * _t44;
                _t120 = _sp4 * _t66;
                _t121 = _sp4 * _t63;
            } else {
                if (_t56 > _t13) {
                    _t118 = _sp2 * _t66;
                    _t119 = _sp2 * _t61;
                    _t120 = 0.5 * java.lang.Math.sqrt(_t76);
                    _t121 = _sp2 * _t48;
                } else {
                    _t118 = _sp3 * _t44;
                    _t119 = 0.5 * java.lang.Math.sqrt(_t73);
                    _t120 = _sp3 * _t61;
                    _t121 = _sp3 * _t67;
                }
            }
        }
        return lookAlong_lh_s8fed854b_3_fma(dest, sd, dd, _t118, _t119, _t120, _t121, sd[0], sd[1], sd[2], sd[3]);
    }

    /** Piece 3 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_s8fed854b_2_mulAdd(double dirZ, DoubleDualQuat dest, double[] sd, double[] dd, double _t1, double _t12, double _t13, double _t14, double _t30, double _t39, double _t40, double _t41, double _t43, double _t44, double _t48, double _t56, double _t61, double _t63, double _t66, double _t67, double _t70, double _t72) {
        double _t73 = dirZ * _t12 + (_t14 * _t41 + _t43 - _t13 * _t40);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t70);
        double _sp4 = 0.5 / java.lang.Math.sqrt(_t72);
        double _t76 = _t13 * _t40 + (_t1 * _t12 + _t43 - _t14 * _t41);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t73);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t76);
        double _t118, _t119, _t120, _t121;
        if (dirZ * _t12 + (_t30 * _t39 + _t56) > 0.0) {
            _t118 = _sp1 * _t63;
            _t119 = _sp1 * _t67;
            _t120 = _sp1 * _t48;
            _t121 = 0.5 * java.lang.Math.sqrt(_t70);
        } else {
            if (_t40 > Math.max(_t56, _t13)) {
                _t118 = 0.5 * java.lang.Math.sqrt(_t72);
                _t119 = _sp4 * _t44;
                _t120 = _sp4 * _t66;
                _t121 = _sp4 * _t63;
            } else {
                if (_t56 > _t13) {
                    _t118 = _sp2 * _t66;
                    _t119 = _sp2 * _t61;
                    _t120 = 0.5 * java.lang.Math.sqrt(_t76);
                    _t121 = _sp2 * _t48;
                } else {
                    _t118 = _sp3 * _t44;
                    _t119 = 0.5 * java.lang.Math.sqrt(_t73);
                    _t120 = _sp3 * _t61;
                    _t121 = _sp3 * _t67;
                }
            }
        }
        return lookAlong_lh_s8fed854b_3_mulAdd(dest, sd, dd, _t118, _t119, _t120, _t121, sd[0], sd[1], sd[2], sd[3]);
    }

    /** Piece 4 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_s8fed854b_3_fma(DoubleDualQuat dest, double[] sd, double[] dd, double _t118, double _t119, double _t120, double _t121, double _rd0, double _rd1, double _rd2, double _rd3) {
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = java.lang.Math.fma(_rd0, _t121, _rd3 * _t118) + java.lang.Math.fma(_rd1, _t119, -(_rd2 * _t120));
        dd[1] = java.lang.Math.fma(_rd1, _t121, _rd2 * _t118) + java.lang.Math.fma(_rd3, _t120, -_rd0 * _t119);
        dd[2] = java.lang.Math.fma(_rd0, _t120, _rd3 * _t119) + java.lang.Math.fma(_rd2, _t121, -(_rd1 * _t118));
        dd[3] = java.lang.Math.fma(_rd3, _t121, -_rd0 * _t118) - java.lang.Math.fma(_rd1, _t120, _rd2 * _t119);
        dd[4] = java.lang.Math.fma(_rd4, _t121, _rd7 * _t118) + java.lang.Math.fma(_rd5, _t119, -(_rd6 * _t120));
        dd[5] = java.lang.Math.fma(_rd5, _t121, _rd6 * _t118) + java.lang.Math.fma(_rd7, _t120, -_rd4 * _t119);
        dd[6] = java.lang.Math.fma(_rd4, _t120, _rd7 * _t119) + java.lang.Math.fma(_rd6, _t121, -(_rd5 * _t118));
        dd[7] = java.lang.Math.fma(_rd7, _t121, -_rd4 * _t118) - java.lang.Math.fma(_rd5, _t120, _rd6 * _t119);
        return dest;
    }

    /** Piece 4 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_s8fed854b_3_mulAdd(DoubleDualQuat dest, double[] sd, double[] dd, double _t118, double _t119, double _t120, double _t121, double _rd0, double _rd1, double _rd2, double _rd3) {
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = _rd0 * _t121 + _rd3 * _t118 + (_rd1 * _t119 - _rd2 * _t120);
        dd[1] = _rd1 * _t121 + _rd2 * _t118 + (_rd3 * _t120 - _rd0 * _t119);
        dd[2] = _rd0 * _t120 + _rd3 * _t119 + (_rd2 * _t121 - _rd1 * _t118);
        dd[3] = _rd3 * _t121 - _rd0 * _t118 - (_rd1 * _t120 + _rd2 * _t119);
        dd[4] = _rd4 * _t121 + _rd7 * _t118 + (_rd5 * _t119 - _rd6 * _t120);
        dd[5] = _rd5 * _t121 + _rd6 * _t118 + (_rd7 * _t120 - _rd4 * _t119);
        dd[6] = _rd4 * _t120 + _rd7 * _t119 + (_rd6 * _t121 - _rd5 * _t118);
        dd[7] = _rd7 * _t121 - _rd4 * _t118 - (_rd5 * _t120 + _rd6 * _t119);
        return dest;
    }

    /**
     * Private in-place self-form body of {@code lookAlong} for {@code Handedness.LEFT_HANDED};
     * reached only through the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat lookAlong_lh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        return lookAlong_lh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, Joml.RETURN_NEW ? Joml.doubleDualQuat() : this);
    }

    /**
     * Private in-place self-form body of {@code lookAlong} for {@code Handedness.LEFT_HANDED};
     * reached only through the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat lookAlong_lh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        return lookAlong_lh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, Joml.RETURN_NEW ? Joml.doubleDualQuat() : this);
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleDualQuat lookAlong_lh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, @Mutated DoubleDualQuat dest) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t16 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        double _t18, _t19, _t20, _t21, _t22, _t23, _t24;
        if (_t16 == 0.0) {
            _t18 = 1.0;
            _t19 = 0.0;
            _t20 = 1.0;
            _t21 = 0.0;
            _t22 = 0.0;
            _t23 = 0.0;
            _t24 = 1.0;
        } else {
            _t18 = _t8;
            _t19 = upX * _t1;
            _t20 = upY * _t1;
            _t21 = _t9;
            _t22 = _t10;
            _t23 = upZ * _t1;
            _t24 = 1.0 / java.lang.Math.sqrt(_t16);
        }
        double _t27 = _t21 * _t24;
        double _t28 = _t24 * _t18;
        double _t29 = java.lang.Math.abs(_t27);
        double _t30 = java.lang.Math.abs(_t28);
        double _t33 = detCold(_t19, _t20, _t21, _t22);
        double _t34 = detCold(_t23, _t19, _t18, _t21);
        double _t35 = detCold(_t20, _t23, _t22, _t18);
        return lookAlong_lh_degenerate_s905703ba_1_fma(epsilon, dest, this.data, ((DoubleDualQuatImpl) dest).data, _t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(-_t24, _t18, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleDualQuat lookAlong_lh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, @Mutated DoubleDualQuat dest) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t16 = _t8 * _t8 + (_t9 * _t9 + _t10 * _t10);
        double _t18, _t19, _t20, _t21, _t22, _t23, _t24;
        if (_t16 == 0.0) {
            _t18 = 1.0;
            _t19 = 0.0;
            _t20 = 1.0;
            _t21 = 0.0;
            _t22 = 0.0;
            _t23 = 0.0;
            _t24 = 1.0;
        } else {
            _t18 = _t8;
            _t19 = upX * _t1;
            _t20 = upY * _t1;
            _t21 = _t9;
            _t22 = _t10;
            _t23 = upZ * _t1;
            _t24 = 1.0 / java.lang.Math.sqrt(_t16);
        }
        double _t27 = _t21 * _t24;
        double _t28 = _t24 * _t18;
        double _t29 = java.lang.Math.abs(_t27);
        double _t30 = java.lang.Math.abs(_t28);
        double _t33 = detCold(_t19, _t20, _t21, _t22);
        double _t34 = detCold(_t23, _t19, _t18, _t21);
        double _t35 = detCold(_t20, _t23, _t22, _t18);
        return lookAlong_lh_degenerate_s905703ba_1_mulAdd(epsilon, dest, this.data, ((DoubleDualQuatImpl) dest).data, _t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, 1.0 - _t24 * _t18, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    /** Piece 2 of {@code lookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_degenerate_s905703ba_1_fma(double epsilon, DoubleDualQuat dest, double[] sd, double[] dd, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
        double _t48, _t49, _t50, _t52;
        if (_t46 <= epsilon * _t16 * java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t19, _t19, _t20 * _t20))) {
            if (_t29 > _t30) {
                _t48 = 0.0;
                _t49 = -_t26;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t26, _t26, _t43 * _t43));
            } else {
                _t48 = _t26;
                _t49 = 0.0;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t26, _t26, _t43 * _t43));
            }
        } else {
            _t48 = _t33;
            _t49 = _t35;
            _t50 = _t34;
            _t52 = 1.0 / java.lang.Math.sqrt(_t46);
        }
        double _t53 = _t52 * _t48;
        double _t54 = _t52 * _t49;
        double _t56 = _t52 * _t50;
        double _t73 = java.lang.Math.fma(_t56, _t27, -(_t54 * _t26));
        return lookAlong_lh_degenerate_s70dff771_2_fma(dest, sd, dd, _t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), java.lang.Math.fma(_t54, _t28, -(_t53 * _t27)), java.lang.Math.fma(_t53, _t26, -(_t56 * _t28)), java.lang.Math.fma(_t22, _t24, _t73), java.lang.Math.fma(_t22, _t24, -_t73), java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(_t24, _t18, 1.0)))));
    }

    /** Piece 2 of {@code lookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_degenerate_s905703ba_1_mulAdd(double epsilon, DoubleDualQuat dest, double[] sd, double[] dd, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
        double _t48, _t49, _t50, _t52;
        if (_t46 <= epsilon * _t16 * (_t23 * _t23 + (_t19 * _t19 + _t20 * _t20))) {
            if (_t29 > _t30) {
                _t48 = 0.0;
                _t49 = -_t26;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(_t26 * _t26 + _t43 * _t43);
            } else {
                _t48 = _t26;
                _t49 = 0.0;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(_t26 * _t26 + _t43 * _t43);
            }
        } else {
            _t48 = _t33;
            _t49 = _t35;
            _t50 = _t34;
            _t52 = 1.0 / java.lang.Math.sqrt(_t46);
        }
        double _t53 = _t52 * _t48;
        double _t54 = _t52 * _t49;
        double _t56 = _t52 * _t50;
        double _t73 = _t56 * _t27 - _t54 * _t26;
        return lookAlong_lh_degenerate_s70dff771_2_mulAdd(dest, sd, dd, _t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t54 * _t28 - _t53 * _t27, _t53 * _t26 - _t56 * _t28, _t22 * _t24 + _t73, _t22 * _t24 - _t73, _t54 * _t28 + (_t52 * _t49 + (_t24 * _t18 + 1.0) - _t53 * _t27));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_rh_fma(Double3R dir, Double3R up, double epsilon, @Mutated DoubleDualQuat dest) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        double dirX = dirData[0];
        double dirY = dirData[1];
        double dirZ = dirData[2];
        double upX = upData[0];
        double upY = upData[1];
        double upZ = upData[2];
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        return lookAlong_rh_s4e86df7d_1_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest, sd, dd, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0), java.lang.Math.fma(dirY, _t22, -(dirZ * _t23)), java.lang.Math.fma(dirX, _t23, -(dirY * _t24)), java.lang.Math.fma(dirZ, _t24, -dirX * _t22));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_rh_mulAdd(Double3R dir, Double3R up, double epsilon, @Mutated DoubleDualQuat dest) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        double dirX = dirData[0];
        double dirY = dirData[1];
        double dirZ = dirData[2];
        double upX = upData[0];
        double upY = upData[1];
        double upZ = upData[2];
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upY - dirY * _sp0;
        double _t24 = upX - dirX * _sp0;
        return lookAlong_rh_s4e86df7d_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest, sd, dd, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0, dirY * _t22 - dirZ * _t23, dirX * _t23 - dirY * _t24, dirZ * _t24 - dirX * _t22);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat lookAlong_rh_fma(Double3R dir, Double3R up, double epsilon) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        return lookAlong_rh_fma(dirData[0], dirData[1], dirData[2], upData[0], upData[1], upData[2], epsilon);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat lookAlong_rh_mulAdd(Double3R dir, Double3R up, double epsilon) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        return lookAlong_rh_mulAdd(dirData[0], dirData[1], dirData[2], upData[0], upData[1], upData[2], epsilon);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_rh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        return lookAlong_rh_s4e86df7d_1_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest, sd, dd, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0), java.lang.Math.fma(dirY, _t22, -(dirZ * _t23)), java.lang.Math.fma(dirX, _t23, -(dirY * _t24)), java.lang.Math.fma(dirZ, _t24, -dirX * _t22));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_rh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upY - dirY * _sp0;
        double _t24 = upX - dirX * _sp0;
        return lookAlong_rh_s4e86df7d_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest, sd, dd, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0, dirY * _t22 - dirZ * _t23, dirX * _t23 - dirY * _t24, dirZ * _t24 - dirX * _t22);
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_rh_s4e86df7d_1_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, DoubleDualQuat dest, double[] sd, double[] dd, double _t0, double _t8, double _t13, double _t14, double _t15, double _t16, double _t17, double _t31, double _t32, double _t33) {
        double _t36 = java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33));
        if (!(_t36 > java.lang.Math.fma(epsilon + 5.048709793414476E-29, java.lang.Math.fma(_t8, _t8, _t36), 2.2250738585072014E-308))) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest);
        double _t40 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t41 = _t32 * _t40;
        double _t42 = _t31 * _t40;
        double _t43 = _t33 * _t40;
        double _t58 = java.lang.Math.fma(_t16, _t42, -_t14 * _t43);
        double _t59 = java.lang.Math.fma(_t15, _t43, -_t16 * _t41);
        double _t71 = java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, _t17)));
        return lookAlong_rh_sddf1a146_2_fma(dest, sd, dd, _t0, _t13, _t14, _t15, _t17, _t31, _t40, _t41, _t42, java.lang.Math.fma(dirX, _t13, _t41), java.lang.Math.fma(_t32, _t40, -_t14), java.lang.Math.fma(_t14, _t41, -_t15 * _t42), java.lang.Math.fma(-dirY, _t13, _t58), -_t16 - _t58, java.lang.Math.fma(_t33, _t40, _t59), java.lang.Math.fma(-_t33, _t40, _t59), _t71, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t0, _t13, 1.0)))), 0.5 / java.lang.Math.sqrt(_t71));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_rh_s4e86df7d_1_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, DoubleDualQuat dest, double[] sd, double[] dd, double _t0, double _t8, double _t13, double _t14, double _t15, double _t16, double _t17, double _t31, double _t32, double _t33) {
        double _t36 = _t32 * _t32 + (_t31 * _t31 + _t33 * _t33);
        if (!(_t36 > (epsilon + 5.048709793414476E-29) * (_t8 * _t8 + _t36) + 2.2250738585072014E-308)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest);
        double _t40 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t41 = _t32 * _t40;
        double _t42 = _t31 * _t40;
        double _t43 = _t33 * _t40;
        double _t58 = _t16 * _t42 - _t14 * _t43;
        double _t59 = _t15 * _t43 - _t16 * _t41;
        double _t71 = _t31 * _t40 + (_t15 * _t42 + _t17 - _t14 * _t41);
        return lookAlong_rh_sddf1a146_2_mulAdd(dest, sd, dd, _t0, _t13, _t14, _t15, _t17, _t31, _t40, _t41, _t42, dirX * _t13 + _t41, _t32 * _t40 - _t14, _t14 * _t41 - _t15 * _t42, _t58 - dirY * _t13, -_t16 - _t58, _t33 * _t40 + _t59, _t59 - _t33 * _t40, _t71, _t14 * _t41 + (_t31 * _t40 + (_t0 * _t13 + 1.0) - _t15 * _t42), 0.5 / java.lang.Math.sqrt(_t71));
    }

    /**
     * Private in-place self-form body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED};
     * reached only through the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat lookAlong_rh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        return lookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, Joml.RETURN_NEW ? Joml.doubleDualQuat() : this);
    }

    /**
     * Private in-place self-form body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED};
     * reached only through the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat lookAlong_rh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        return lookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, Joml.RETURN_NEW ? Joml.doubleDualQuat() : this);
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleDualQuat lookAlong_rh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, @Mutated DoubleDualQuat dest) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t16 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        double _t18, _t19, _t20, _t21, _t22, _t23, _t24;
        if (_t16 == 0.0) {
            _t18 = -1.0;
            _t19 = 0.0;
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 1.0;
            _t23 = 0.0;
            _t24 = 1.0;
        } else {
            _t18 = _t8;
            _t19 = _t9;
            _t20 = _t10;
            _t21 = upX * _t1;
            _t22 = upY * _t1;
            _t23 = upZ * _t1;
            _t24 = 1.0 / java.lang.Math.sqrt(_t16);
        }
        double _t27 = _t19 * _t24;
        double _t28 = _t18 * _t24;
        double _t29 = java.lang.Math.abs(_t27);
        double _t30 = java.lang.Math.abs(_t28);
        double _t33 = detCold(_t19, _t20, _t21, _t22);
        double _t34 = detCold(_t18, _t19, _t23, _t21);
        double _t35 = detCold(_t20, _t18, _t22, _t23);
        return lookAlong_rh_degenerate_s54cfeab0_1_fma(epsilon, dest, this.data, ((DoubleDualQuatImpl) dest).data, _t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(_t18, _t24, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleDualQuat lookAlong_rh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, @Mutated DoubleDualQuat dest) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t16 = _t8 * _t8 + (_t9 * _t9 + _t10 * _t10);
        double _t18, _t19, _t20, _t21, _t22, _t23, _t24;
        if (_t16 == 0.0) {
            _t18 = -1.0;
            _t19 = 0.0;
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 1.0;
            _t23 = 0.0;
            _t24 = 1.0;
        } else {
            _t18 = _t8;
            _t19 = _t9;
            _t20 = _t10;
            _t21 = upX * _t1;
            _t22 = upY * _t1;
            _t23 = upZ * _t1;
            _t24 = 1.0 / java.lang.Math.sqrt(_t16);
        }
        double _t27 = _t19 * _t24;
        double _t28 = _t18 * _t24;
        double _t29 = java.lang.Math.abs(_t27);
        double _t30 = java.lang.Math.abs(_t28);
        double _t33 = detCold(_t19, _t20, _t21, _t22);
        double _t34 = detCold(_t18, _t19, _t23, _t21);
        double _t35 = detCold(_t20, _t18, _t22, _t23);
        return lookAlong_rh_degenerate_s54cfeab0_1_mulAdd(epsilon, dest, this.data, ((DoubleDualQuatImpl) dest).data, _t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, _t18 * _t24 + 1.0, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    /** Piece 2 of {@code lookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_rh_degenerate_s54cfeab0_1_fma(double epsilon, DoubleDualQuat dest, double[] sd, double[] dd, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
        double _t48, _t49, _t50, _t52;
        if (_t46 <= epsilon * _t16 * java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t21, _t21, _t22 * _t22))) {
            if (_t29 > _t30) {
                _t48 = 0.0;
                _t49 = -_t26;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t26, _t26, _t43 * _t43));
            } else {
                _t48 = _t26;
                _t49 = 0.0;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t26, _t26, _t43 * _t43));
            }
        } else {
            _t48 = _t33;
            _t49 = _t35;
            _t50 = _t34;
            _t52 = 1.0 / java.lang.Math.sqrt(_t46);
        }
        double _t53 = _t52 * _t48;
        double _t54 = _t52 * _t49;
        double _t56 = _t52 * _t50;
        double _t73 = java.lang.Math.fma(_t54, _t26, _t56 * -_t27);
        return lookAlong_rh_degenerate_s73d0647b_2_fma(dest, sd, dd, _t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), java.lang.Math.fma(_t53, _t27, _t54 * -_t28), java.lang.Math.fma(_t56, _t28, _t53 * -_t26), java.lang.Math.fma(_t20, -_t24, _t73), -_t26 - _t73, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t54, _t28, _t31))), java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t54, -_t28, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t18, _t24, 1.0)))));
    }

    /** Piece 2 of {@code lookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_rh_degenerate_s54cfeab0_1_mulAdd(double epsilon, DoubleDualQuat dest, double[] sd, double[] dd, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
        double _t48, _t49, _t50, _t52;
        if (_t46 <= epsilon * _t16 * (_t23 * _t23 + (_t21 * _t21 + _t22 * _t22))) {
            if (_t29 > _t30) {
                _t48 = 0.0;
                _t49 = -_t26;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(_t26 * _t26 + _t43 * _t43);
            } else {
                _t48 = _t26;
                _t49 = 0.0;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(_t26 * _t26 + _t43 * _t43);
            }
        } else {
            _t48 = _t33;
            _t49 = _t35;
            _t50 = _t34;
            _t52 = 1.0 / java.lang.Math.sqrt(_t46);
        }
        double _t53 = _t52 * _t48;
        double _t54 = _t52 * _t49;
        double _t56 = _t52 * _t50;
        double _t73 = _t54 * _t26 - _t56 * _t27;
        return lookAlong_rh_degenerate_s73d0647b_2_mulAdd(dest, sd, dd, _t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t53 * _t27 - _t54 * _t28, _t56 * _t28 - _t53 * _t26, _t73 - _t20 * _t24, -_t26 - _t73, _t52 * _t49 + (_t54 * _t28 + _t31 - _t53 * _t27), _t53 * _t27 + (_t52 * _t49 + (1.0 - _t18 * _t24) - _t54 * _t28));
    }

    /**
     * Apply a view rotation looking along {@code dir} from the origin to this dual quaternion and
     * store the result in {@code dest}.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this dual quaternion and {@code L} is the
     * "look along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within the angle whose squared sine is {@code epsilon}) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @param dir the direction to look along, i.e. the direction mapped to {@code -z}
     *        (right-handed) or {@code +z} (left-handed)
     * @param up the direction of "up"
     * @param epsilon the squared sine of the angle between {@code up} and the direction at or below
     *        which they count as parallel (a direction perpendicular to the view then takes the
     *        place of {@code up}); the overload without it uses {@code 2^-94}
     * @param handedness the handedness of the coordinate system to map into
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat lookAlong(Double3R dir, Double3R up, double epsilon, Handedness handedness, @Mutated DoubleDualQuat dest) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_lh_fma(dir, up, epsilon, dest) : lookAlong_lh_mulAdd(dir, up, epsilon, dest); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dir, up, epsilon, dest) : lookAlong_rh_mulAdd(dir, up, epsilon, dest); }
        }
    }

    /**
     * Apply a view rotation looking along {@code dir} from the origin to this dual quaternion.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this dual quaternion and {@code L} is the
     * "look along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within the angle whose squared sine is {@code epsilon}) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @param dir the direction to look along, i.e. the direction mapped to {@code -z}
     *        (right-handed) or {@code +z} (left-handed)
     * @param up the direction of "up"
     * @param epsilon the squared sine of the angle between {@code up} and the direction at or below
     *        which they count as parallel (a direction perpendicular to the view then takes the
     *        place of {@code up}); the overload without it uses {@code 2^-94}
     * @param handedness the handedness of the coordinate system to map into
     * @return this (a new instance when {@code Joml.RETURN_NEW} is enabled)
     */
    @Mutated public DoubleDualQuat lookAlong(Double3R dir, Double3R up, double epsilon, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_lh_fma(dir, up, epsilon) : lookAlong_lh_mulAdd(dir, up, epsilon); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dir, up, epsilon) : lookAlong_rh_mulAdd(dir, up, epsilon); }
        }
    }

    /**
     * Apply a view rotation looking along ({@code dirX}, {@code dirY}, {@code dirZ}) from the
     * origin to this dual quaternion and store the result in {@code dest}.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this dual quaternion and {@code L} is the
     * "look along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within the angle whose squared sine is {@code epsilon}) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @param dirX the {@code x} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirY the {@code y} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirZ the {@code z} component of the vector {@code (dirX, dirY, dirZ)}
     * @param upX the {@code x} component of the vector {@code (upX, upY, upZ)}
     * @param upY the {@code y} component of the vector {@code (upX, upY, upZ)}
     * @param upZ the {@code z} component of the vector {@code (upX, upY, upZ)}
     * @param epsilon the squared sine of the angle between {@code up} and the direction at or below
     *        which they count as parallel (a direction perpendicular to the view then takes the
     *        place of {@code up}); the overload without it uses {@code 2^-94}
     * @param handedness the handedness of the coordinate system to map into
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat lookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, Handedness handedness, @Mutated DoubleDualQuat dest) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_lh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest) : lookAlong_lh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest) : lookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest); }
        }
    }

    /**
     * Apply a view rotation looking along ({@code dirX}, {@code dirY}, {@code dirZ}) from the
     * origin to this dual quaternion.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this dual quaternion and {@code L} is the
     * "look along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within the angle whose squared sine is {@code epsilon}) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @param dirX the {@code x} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirY the {@code y} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirZ the {@code z} component of the vector {@code (dirX, dirY, dirZ)}
     * @param upX the {@code x} component of the vector {@code (upX, upY, upZ)}
     * @param upY the {@code y} component of the vector {@code (upX, upY, upZ)}
     * @param upZ the {@code z} component of the vector {@code (upX, upY, upZ)}
     * @param epsilon the squared sine of the angle between {@code up} and the direction at or below
     *        which they count as parallel (a direction perpendicular to the view then takes the
     *        place of {@code up}); the overload without it uses {@code 2^-94}
     * @param handedness the handedness of the coordinate system to map into
     * @return this (a new instance when {@code Joml.RETURN_NEW} is enabled)
     */
    @Mutated public DoubleDualQuat lookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_lh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon) : lookAlong_lh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon) : lookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon); }
        }
    }

    /**
     * Apply a view rotation looking along {@code dir} from the origin to this dual quaternion and
     * store the result in {@code dest}.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this dual quaternion and {@code L} is the
     * "look along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within the angle whose squared sine is {@code epsilon}) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included.
     * <p>
     * Uses {@link Handedness#RIGHT_HANDED} for {@code handedness}.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @param dir the direction to look along, i.e. the direction mapped to {@code -z}
     *        (right-handed) or {@code +z} (left-handed)
     * @param up the direction of "up"
     * @param epsilon the squared sine of the angle between {@code up} and the direction at or below
     *        which they count as parallel (a direction perpendicular to the view then takes the
     *        place of {@code up}); the overload without it uses {@code 2^-94}
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat lookAlong(Double3R dir, Double3R up, double epsilon, @Mutated DoubleDualQuat dest) { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dir, up, epsilon, dest) : lookAlong_rh_mulAdd(dir, up, epsilon, dest); }

    /**
     * Apply a view rotation looking along {@code dir} from the origin to this dual quaternion.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this dual quaternion and {@code L} is the
     * "look along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within the angle whose squared sine is {@code epsilon}) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included.
     * <p>
     * Uses {@link Handedness#RIGHT_HANDED} for {@code handedness}.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @param dir the direction to look along, i.e. the direction mapped to {@code -z}
     *        (right-handed) or {@code +z} (left-handed)
     * @param up the direction of "up"
     * @param epsilon the squared sine of the angle between {@code up} and the direction at or below
     *        which they count as parallel (a direction perpendicular to the view then takes the
     *        place of {@code up}); the overload without it uses {@code 2^-94}
     * @return this (a new instance when {@code Joml.RETURN_NEW} is enabled)
     */
    @Mutated public DoubleDualQuat lookAlong(Double3R dir, Double3R up, double epsilon) { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dir, up, epsilon) : lookAlong_rh_mulAdd(dir, up, epsilon); }

    /**
     * Apply a view rotation looking along ({@code dirX}, {@code dirY}, {@code dirZ}) from the
     * origin to this dual quaternion and store the result in {@code dest}.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this dual quaternion and {@code L} is the
     * "look along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within the angle whose squared sine is {@code epsilon}) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included.
     * <p>
     * Uses {@link Handedness#RIGHT_HANDED} for {@code handedness}.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @param dirX the {@code x} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirY the {@code y} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirZ the {@code z} component of the vector {@code (dirX, dirY, dirZ)}
     * @param upX the {@code x} component of the vector {@code (upX, upY, upZ)}
     * @param upY the {@code y} component of the vector {@code (upX, upY, upZ)}
     * @param upZ the {@code z} component of the vector {@code (upX, upY, upZ)}
     * @param epsilon the squared sine of the angle between {@code up} and the direction at or below
     *        which they count as parallel (a direction perpendicular to the view then takes the
     *        place of {@code up}); the overload without it uses {@code 2^-94}
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat lookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, @Mutated DoubleDualQuat dest) { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest) : lookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest); }

    /**
     * Apply a view rotation looking along ({@code dirX}, {@code dirY}, {@code dirZ}) from the
     * origin to this dual quaternion.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this dual quaternion and {@code L} is the
     * "look along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within the angle whose squared sine is {@code epsilon}) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included.
     * <p>
     * Uses {@link Handedness#RIGHT_HANDED} for {@code handedness}.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @param dirX the {@code x} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirY the {@code y} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirZ the {@code z} component of the vector {@code (dirX, dirY, dirZ)}
     * @param upX the {@code x} component of the vector {@code (upX, upY, upZ)}
     * @param upY the {@code y} component of the vector {@code (upX, upY, upZ)}
     * @param upZ the {@code z} component of the vector {@code (upX, upY, upZ)}
     * @param epsilon the squared sine of the angle between {@code up} and the direction at or below
     *        which they count as parallel (a direction perpendicular to the view then takes the
     *        place of {@code up}); the overload without it uses {@code 2^-94}
     * @return this (a new instance when {@code Joml.RETURN_NEW} is enabled)
     */
    @Mutated public DoubleDualQuat lookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon) : lookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon); }

    /**
     * Set this dual quaternion to a rotation of {@code angle} radians about the axis {@code axis}.
     * <p>
     * Valid input: {@code axis} must have unit length.
     *
     * @param angle the angle in radians
     * @param axis the rotation axis
     * @return this
     */
    @Mutated public DoubleDualQuat makeRotationAxis(double angle, Double3R axis) {
        double[] axisData = ((Double3Impl) axis).data;
        if (COL_NARROW) return makeRotationAxis_narrow(angle, axis);
        double axisX = axisData[0];
        double axisY = axisData[1];
        double axisZ = axisData[2];
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return makeRotationX(axisX * angle);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return makeRotationY(axisY * angle);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return makeRotationZ(axisZ * angle);
        double[] dd = this.data;
        double _t0 = 0.5 * angle;
        double _t1 = Math.sinWithCos(_t0);
        dd[0] = axisX * _t1;
        dd[1] = axisY * _t1;
        dd[2] = axisZ * _t1;
        dd[3] = Math.cosWithSin(_t0);
        VEC_2.intoArray(dd, 4);
        return this;
    }

    /**
     * Set this dual quaternion to a rotation of {@code angle} radians about the axis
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
    @Mutated public DoubleDualQuat makeRotationAxis(double angle, double axisX, double axisY, double axisZ) {
        if (COL_NARROW) return makeRotationAxis_narrow(angle, axisX, axisY, axisZ);
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return makeRotationX(axisX * angle);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return makeRotationY(axisY * angle);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return makeRotationZ(axisZ * angle);
        double[] dd = this.data;
        double _t0 = 0.5 * angle;
        double _t1 = Math.sinWithCos(_t0);
        dd[0] = axisX * _t1;
        dd[1] = axisY * _t1;
        dd[2] = axisZ * _t1;
        dd[3] = Math.cosWithSin(_t0);
        VEC_2.intoArray(dd, 4);
        return this;
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_lh_fma(Double3R dir, Double3R up) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        double dirX = dirData[0];
        double dirY = dirData[1];
        double dirZ = dirData[2];
        double upX = upData[0];
        double upY = upData[1];
        double upZ = upData[2];
        double[] dd = this.data;
        double _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        double _t12 = 1.0 / java.lang.Math.sqrt(_t6);
        double _t21 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t30 = java.lang.Math.fma(dirZ, _t21, -dirY * _t22);
        double _t31 = java.lang.Math.fma(dirY, _t23, -(dirX * _t21));
        double _t32 = java.lang.Math.fma(dirX, _t22, -(dirZ * _t23));
        return makeRotationLookAlong_lh_s5c9915aa_1_fma(dirX, dirY, dirZ, upX, upY, upZ, dd, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t30, _t31, _t32, java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30)));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_lh_mulAdd(Double3R dir, Double3R up) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        double dirX = dirData[0];
        double dirY = dirData[1];
        double dirZ = dirData[2];
        double upX = upData[0];
        double upY = upData[1];
        double upZ = upData[2];
        double[] dd = this.data;
        double _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        double _t12 = 1.0 / java.lang.Math.sqrt(_t6);
        double _t21 = upY - dirY * _sp0;
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upX - dirX * _sp0;
        double _t30 = dirZ * _t21 - dirY * _t22;
        double _t31 = dirY * _t23 - dirX * _t21;
        double _t32 = dirX * _t22 - dirZ * _t23;
        return makeRotationLookAlong_lh_s5c9915aa_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dd, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t30, _t31, _t32, _t31 * _t31 + (_t32 * _t32 + _t30 * _t30));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_lh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double[] dd = this.data;
        double _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        double _t12 = 1.0 / java.lang.Math.sqrt(_t6);
        double _t21 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t30 = java.lang.Math.fma(dirZ, _t21, -dirY * _t22);
        double _t31 = java.lang.Math.fma(dirY, _t23, -(dirX * _t21));
        double _t32 = java.lang.Math.fma(dirX, _t22, -(dirZ * _t23));
        return makeRotationLookAlong_lh_s5c9915aa_1_fma(dirX, dirY, dirZ, upX, upY, upZ, dd, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t30, _t31, _t32, java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30)));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_lh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double[] dd = this.data;
        double _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        double _t12 = 1.0 / java.lang.Math.sqrt(_t6);
        double _t21 = upY - dirY * _sp0;
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upX - dirX * _sp0;
        double _t30 = dirZ * _t21 - dirY * _t22;
        double _t31 = dirY * _t23 - dirX * _t21;
        double _t32 = dirX * _t22 - dirZ * _t23;
        return makeRotationLookAlong_lh_s5c9915aa_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dd, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t30, _t31, _t32, _t31 * _t31 + (_t32 * _t32 + _t30 * _t30));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_lh_s5c9915aa_1_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double[] dd, double _t1, double _t7, double _t12, double _t13, double _t14, double _t15, double _t30, double _t31, double _t32, double _t35) {
        if (!(_t35 > java.lang.Math.fma(java.lang.Math.fma(_t7, _t7, _t35), 1.0097419586828951E-28, 2.2250738585072014E-308) && _t35 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        double _t39 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t40 = _t30 * _t39;
        double _t41 = _t31 * _t39;
        double _t42 = _t32 * _t39;
        double _t57 = java.lang.Math.fma(_t14, _t42, -(_t15 * _t40));
        double _t59 = java.lang.Math.fma(_t15, _t41, -(_t13 * _t42));
        double _t70 = java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(dirZ, _t12, 1.0))));
        return makeRotationLookAlong_lh_s5c9915aa_2_fma(dirZ, dd, _t1, _t12, _t13, _t14, _t30, _t39, _t40, _t41, java.lang.Math.fma(-_t30, _t39, 1.0), java.lang.Math.fma(dirX, _t12, _t41), java.lang.Math.fma(_t31, _t39, -_t14), java.lang.Math.fma(_t13, _t40, -(_t14 * _t41)), java.lang.Math.fma(dirY, _t12, _t57), java.lang.Math.fma(dirY, _t12, -_t57), java.lang.Math.fma(_t32, _t39, _t59), java.lang.Math.fma(-_t32, _t39, _t59), _t70, 0.5 / java.lang.Math.sqrt(_t70), java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(_t1, _t12, 1.0)))));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_lh_s5c9915aa_1_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double[] dd, double _t1, double _t7, double _t12, double _t13, double _t14, double _t15, double _t30, double _t31, double _t32, double _t35) {
        if (!(_t35 > (_t7 * _t7 + _t35) * 1.0097419586828951E-28 + 2.2250738585072014E-308 && _t35 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        double _t39 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t40 = _t30 * _t39;
        double _t41 = _t31 * _t39;
        double _t42 = _t32 * _t39;
        double _t57 = _t14 * _t42 - _t15 * _t40;
        double _t59 = _t15 * _t41 - _t13 * _t42;
        double _t70 = _t13 * _t40 + (_t30 * _t39 + (dirZ * _t12 + 1.0) - _t14 * _t41);
        return makeRotationLookAlong_lh_s5c9915aa_2_mulAdd(dirZ, dd, _t1, _t12, _t13, _t14, _t30, _t39, _t40, _t41, 1.0 - _t30 * _t39, dirX * _t12 + _t41, _t31 * _t39 - _t14, _t13 * _t40 - _t14 * _t41, dirY * _t12 + _t57, dirY * _t12 - _t57, _t32 * _t39 + _t59, _t59 - _t32 * _t39, _t70, 0.5 / java.lang.Math.sqrt(_t70), _t30 * _t39 + (_t14 * _t41 + (_t1 * _t12 + 1.0) - _t13 * _t40));
    }

    /** Piece 3 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_lh_s5c9915aa_2_fma(double dirZ, double[] dd, double _t1, double _t12, double _t13, double _t14, double _t30, double _t39, double _t40, double _t41, double _t43, double _t44, double _t49, double _t56, double _t61, double _t62, double _t66, double _t67, double _t70, double _sp1, double _t72) {
        double _t73 = java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, _t43)));
        double _t74 = java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t1, _t12, _t43)));
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t73);
        double _sp4 = 0.5 / java.lang.Math.sqrt(_t72);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t74);
        if (java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(_t30, _t39, _t56)) > 0.0) {
            dd[0] = _sp1 * _t62;
            dd[1] = _sp1 * _t49;
            dd[2] = _sp1 * _t67;
            dd[3] = 0.5 * java.lang.Math.sqrt(_t70);
        } else {
            if (_t40 > Math.max(_t56, _t13)) {
                dd[0] = 0.5 * java.lang.Math.sqrt(_t72);
                dd[1] = _sp4 * _t66;
                dd[2] = _sp4 * _t44;
                dd[3] = _sp4 * _t62;
            } else {
                if (_t56 > _t13) {
                    dd[0] = _sp2 * _t66;
                    dd[1] = 0.5 * java.lang.Math.sqrt(_t74);
                    dd[2] = _sp2 * _t61;
                    dd[3] = _sp2 * _t49;
                } else {
                    dd[0] = _sp3 * _t44;
                    dd[1] = _sp3 * _t61;
                    dd[2] = 0.5 * java.lang.Math.sqrt(_t73);
                    dd[3] = _sp3 * _t67;
                }
            }
        }
        VEC_2.intoArray(dd, 4);
        return this;
    }

    /** Piece 3 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_lh_s5c9915aa_2_mulAdd(double dirZ, double[] dd, double _t1, double _t12, double _t13, double _t14, double _t30, double _t39, double _t40, double _t41, double _t43, double _t44, double _t49, double _t56, double _t61, double _t62, double _t66, double _t67, double _t70, double _sp1, double _t72) {
        double _t73 = dirZ * _t12 + (_t14 * _t41 + _t43 - _t13 * _t40);
        double _t74 = _t13 * _t40 + (_t1 * _t12 + _t43 - _t14 * _t41);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t73);
        double _sp4 = 0.5 / java.lang.Math.sqrt(_t72);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t74);
        if (dirZ * _t12 + (_t30 * _t39 + _t56) > 0.0) {
            dd[0] = _sp1 * _t62;
            dd[1] = _sp1 * _t49;
            dd[2] = _sp1 * _t67;
            dd[3] = 0.5 * java.lang.Math.sqrt(_t70);
        } else {
            if (_t40 > Math.max(_t56, _t13)) {
                dd[0] = 0.5 * java.lang.Math.sqrt(_t72);
                dd[1] = _sp4 * _t66;
                dd[2] = _sp4 * _t44;
                dd[3] = _sp4 * _t62;
            } else {
                if (_t56 > _t13) {
                    dd[0] = _sp2 * _t66;
                    dd[1] = 0.5 * java.lang.Math.sqrt(_t74);
                    dd[2] = _sp2 * _t61;
                    dd[3] = _sp2 * _t49;
                } else {
                    dd[0] = _sp3 * _t44;
                    dd[1] = _sp3 * _t61;
                    dd[2] = 0.5 * java.lang.Math.sqrt(_t73);
                    dd[3] = _sp3 * _t67;
                }
            }
        }
        VEC_2.intoArray(dd, 4);
        return this;
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_lh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t16 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        double _t18, _t19, _t20, _t21, _t22, _t23, _t24;
        if (_t16 == 0.0) {
            _t18 = 1.0;
            _t19 = 0.0;
            _t20 = 1.0;
            _t21 = 0.0;
            _t22 = 0.0;
            _t23 = 0.0;
            _t24 = 1.0;
        } else {
            _t18 = _t8;
            _t19 = upX * _t1;
            _t20 = upY * _t1;
            _t21 = _t9;
            _t22 = _t10;
            _t23 = upZ * _t1;
            _t24 = 1.0 / java.lang.Math.sqrt(_t16);
        }
        double _t27 = _t21 * _t24;
        double _t28 = _t24 * _t18;
        double _t29 = java.lang.Math.abs(_t27);
        double _t30 = java.lang.Math.abs(_t28);
        double _t33 = detCold(_t19, _t20, _t21, _t22);
        double _t34 = detCold(_t23, _t19, _t18, _t21);
        double _t35 = detCold(_t20, _t23, _t22, _t18);
        return makeRotationLookAlong_lh_degenerate_s4577925b_1_fma(this.data, _t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(-_t24, _t18, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_lh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t16 = _t8 * _t8 + (_t9 * _t9 + _t10 * _t10);
        double _t18, _t19, _t20, _t21, _t22, _t23, _t24;
        if (_t16 == 0.0) {
            _t18 = 1.0;
            _t19 = 0.0;
            _t20 = 1.0;
            _t21 = 0.0;
            _t22 = 0.0;
            _t23 = 0.0;
            _t24 = 1.0;
        } else {
            _t18 = _t8;
            _t19 = upX * _t1;
            _t20 = upY * _t1;
            _t21 = _t9;
            _t22 = _t10;
            _t23 = upZ * _t1;
            _t24 = 1.0 / java.lang.Math.sqrt(_t16);
        }
        double _t27 = _t21 * _t24;
        double _t28 = _t24 * _t18;
        double _t29 = java.lang.Math.abs(_t27);
        double _t30 = java.lang.Math.abs(_t28);
        double _t33 = detCold(_t19, _t20, _t21, _t22);
        double _t34 = detCold(_t23, _t19, _t18, _t21);
        double _t35 = detCold(_t20, _t23, _t22, _t18);
        return makeRotationLookAlong_lh_degenerate_s4577925b_1_mulAdd(this.data, _t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, 1.0 - _t24 * _t18, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_lh_degenerate_s4577925b_1_fma(double[] dd, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
        double _t48, _t49, _t50, _t52;
        if (_t46 <= _t16 * java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t19, _t19, _t20 * _t20)) * 5.048709793414476E-29) {
            if (_t29 > _t30) {
                _t48 = 0.0;
                _t49 = -_t26;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t26, _t26, _t43 * _t43));
            } else {
                _t48 = _t26;
                _t49 = 0.0;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t26, _t26, _t43 * _t43));
            }
        } else {
            _t48 = _t33;
            _t49 = _t35;
            _t50 = _t34;
            _t52 = 1.0 / java.lang.Math.sqrt(_t46);
        }
        double _t53 = _t52 * _t48;
        double _t54 = _t52 * _t49;
        double _t56 = _t52 * _t50;
        double _t73 = java.lang.Math.fma(_t56, _t27, -(_t54 * _t26));
        double _t81 = java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(_t24, _t18, 1.0))));
        return makeRotationLookAlong_lh_degenerate_s4577925b_2_fma(dd, _t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), java.lang.Math.fma(_t54, _t28, -(_t53 * _t27)), java.lang.Math.fma(_t53, _t26, -(_t56 * _t28)), java.lang.Math.fma(_t22, _t24, _t73), java.lang.Math.fma(_t22, _t24, -_t73), _t81, 0.5 / java.lang.Math.sqrt(_t81));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_lh_degenerate_s4577925b_1_mulAdd(double[] dd, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
        double _t48, _t49, _t50, _t52;
        if (_t46 <= _t16 * (_t23 * _t23 + (_t19 * _t19 + _t20 * _t20)) * 5.048709793414476E-29) {
            if (_t29 > _t30) {
                _t48 = 0.0;
                _t49 = -_t26;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(_t26 * _t26 + _t43 * _t43);
            } else {
                _t48 = _t26;
                _t49 = 0.0;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(_t26 * _t26 + _t43 * _t43);
            }
        } else {
            _t48 = _t33;
            _t49 = _t35;
            _t50 = _t34;
            _t52 = 1.0 / java.lang.Math.sqrt(_t46);
        }
        double _t53 = _t52 * _t48;
        double _t54 = _t52 * _t49;
        double _t56 = _t52 * _t50;
        double _t73 = _t56 * _t27 - _t54 * _t26;
        double _t81 = _t54 * _t28 + (_t52 * _t49 + (_t24 * _t18 + 1.0) - _t53 * _t27);
        return makeRotationLookAlong_lh_degenerate_s4577925b_2_mulAdd(dd, _t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t54 * _t28 - _t53 * _t27, _t53 * _t26 - _t56 * _t28, _t22 * _t24 + _t73, _t22 * _t24 - _t73, _t81, 0.5 / java.lang.Math.sqrt(_t81));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private DoubleDualQuat makeRotationLookAlong_lh_degenerate_s4577925b_2_fma(double[] dd, double _t18, double _t24, double _t27, double _t28, double _t32, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t76, double _t77, double _t81, double _sp0) {
        double _t83 = java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t54, _t28, java.lang.Math.fma(_t53, _t27, _t32)));
        double _t84 = java.lang.Math.fma(_t24, _t18, java.lang.Math.fma(-_t54, _t28, java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t52, -_t49, 1.0))));
        double _t85 = java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t52, -_t49, _t32)));
        return makeRotationLookAlong_lh_degenerate_s4577925b_3_fma(dd, _t18, _t24, _t28, _t49, _t52, _t54, _t57, _t59, _t69, _t76, _t77, _t81, _sp0, _t83, _t84, _t85, 0.5 / java.lang.Math.sqrt(_t84), 0.5 / java.lang.Math.sqrt(_t83), 0.5 / java.lang.Math.sqrt(_t85), java.lang.Math.fma(_t52, _t50, _t72), java.lang.Math.fma(-_t52, _t50, _t72));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private DoubleDualQuat makeRotationLookAlong_lh_degenerate_s4577925b_2_mulAdd(double[] dd, double _t18, double _t24, double _t27, double _t28, double _t32, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t76, double _t77, double _t81, double _sp0) {
        double _t83 = _t52 * _t49 + (_t53 * _t27 + _t32 - _t54 * _t28);
        double _t84 = _t24 * _t18 + (_t53 * _t27 + (1.0 - _t52 * _t49) - _t54 * _t28);
        double _t85 = _t54 * _t28 + (_t32 - _t52 * _t49 - _t53 * _t27);
        return makeRotationLookAlong_lh_degenerate_s4577925b_3_mulAdd(dd, _t18, _t24, _t28, _t49, _t52, _t54, _t57, _t59, _t69, _t76, _t77, _t81, _sp0, _t83, _t84, _t85, 0.5 / java.lang.Math.sqrt(_t84), 0.5 / java.lang.Math.sqrt(_t83), 0.5 / java.lang.Math.sqrt(_t85), _t52 * _t50 + _t72, _t72 - _t52 * _t50);
    }

    /**
     * Piece 4 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private DoubleDualQuat makeRotationLookAlong_lh_degenerate_s4577925b_3_fma(double[] dd, double _t18, double _t24, double _t28, double _t49, double _t52, double _t54, double _t57, double _t59, double _t69, double _t76, double _t77, double _t81, double _sp0, double _t83, double _t84, double _t85, double _sp2, double _sp3, double _sp1, double _t89, double _t90) {
        if (java.lang.Math.fma(_t24, _t18, java.lang.Math.fma(_t52, _t49, _t69)) > 0.0) {
            dd[0] = _sp0 * _t77;
            dd[1] = _sp0 * _t59;
            dd[2] = _sp0 * _t90;
            dd[3] = 0.5 * java.lang.Math.sqrt(_t81);
        } else {
            if (_t54 > Math.max(_t69, _t28)) {
                dd[0] = 0.5 * java.lang.Math.sqrt(_t83);
                dd[1] = _sp3 * _t89;
                dd[2] = _sp3 * _t57;
                dd[3] = _sp3 * _t77;
            } else {
                if (_t69 > _t28) {
                    dd[0] = _sp1 * _t89;
                    dd[1] = 0.5 * java.lang.Math.sqrt(_t85);
                    dd[2] = _sp1 * _t76;
                    dd[3] = _sp1 * _t59;
                } else {
                    dd[0] = _sp2 * _t57;
                    dd[1] = _sp2 * _t76;
                    dd[2] = 0.5 * java.lang.Math.sqrt(_t84);
                    dd[3] = _sp2 * _t90;
                }
            }
        }
        VEC_2.intoArray(dd, 4);
        return this;
    }

    /**
     * Piece 4 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private DoubleDualQuat makeRotationLookAlong_lh_degenerate_s4577925b_3_mulAdd(double[] dd, double _t18, double _t24, double _t28, double _t49, double _t52, double _t54, double _t57, double _t59, double _t69, double _t76, double _t77, double _t81, double _sp0, double _t83, double _t84, double _t85, double _sp2, double _sp3, double _sp1, double _t89, double _t90) {
        if (_t24 * _t18 + (_t52 * _t49 + _t69) > 0.0) {
            dd[0] = _sp0 * _t77;
            dd[1] = _sp0 * _t59;
            dd[2] = _sp0 * _t90;
            dd[3] = 0.5 * java.lang.Math.sqrt(_t81);
        } else {
            if (_t54 > Math.max(_t69, _t28)) {
                dd[0] = 0.5 * java.lang.Math.sqrt(_t83);
                dd[1] = _sp3 * _t89;
                dd[2] = _sp3 * _t57;
                dd[3] = _sp3 * _t77;
            } else {
                if (_t69 > _t28) {
                    dd[0] = _sp1 * _t89;
                    dd[1] = 0.5 * java.lang.Math.sqrt(_t85);
                    dd[2] = _sp1 * _t76;
                    dd[3] = _sp1 * _t59;
                } else {
                    dd[0] = _sp2 * _t57;
                    dd[1] = _sp2 * _t76;
                    dd[2] = 0.5 * java.lang.Math.sqrt(_t84);
                    dd[3] = _sp2 * _t90;
                }
            }
        }
        VEC_2.intoArray(dd, 4);
        return this;
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_rh_fma(Double3R dir, Double3R up) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        double dirX = dirData[0];
        double dirY = dirData[1];
        double dirZ = dirData[2];
        double upX = upData[0];
        double upY = upData[1];
        double upZ = upData[2];
        double[] dd = this.data;
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t31 = java.lang.Math.fma(dirY, _t22, -(dirZ * _t23));
        double _t32 = java.lang.Math.fma(dirX, _t23, -(dirY * _t24));
        double _t33 = java.lang.Math.fma(dirZ, _t24, -dirX * _t22);
        return makeRotationLookAlong_rh_sf0b2d43c_1_fma(dirX, dirY, dirZ, upX, upY, upZ, dd, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0), _t31, _t32, _t33, java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33)));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_rh_mulAdd(Double3R dir, Double3R up) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        double dirX = dirData[0];
        double dirY = dirData[1];
        double dirZ = dirData[2];
        double upX = upData[0];
        double upY = upData[1];
        double upZ = upData[2];
        double[] dd = this.data;
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upY - dirY * _sp0;
        double _t24 = upX - dirX * _sp0;
        double _t31 = dirY * _t22 - dirZ * _t23;
        double _t32 = dirX * _t23 - dirY * _t24;
        double _t33 = dirZ * _t24 - dirX * _t22;
        return makeRotationLookAlong_rh_sf0b2d43c_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dd, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0, _t31, _t32, _t33, _t32 * _t32 + (_t31 * _t31 + _t33 * _t33));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_rh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double[] dd = this.data;
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t31 = java.lang.Math.fma(dirY, _t22, -(dirZ * _t23));
        double _t32 = java.lang.Math.fma(dirX, _t23, -(dirY * _t24));
        double _t33 = java.lang.Math.fma(dirZ, _t24, -dirX * _t22);
        return makeRotationLookAlong_rh_sf0b2d43c_1_fma(dirX, dirY, dirZ, upX, upY, upZ, dd, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0), _t31, _t32, _t33, java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33)));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_rh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double[] dd = this.data;
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upY - dirY * _sp0;
        double _t24 = upX - dirX * _sp0;
        double _t31 = dirY * _t22 - dirZ * _t23;
        double _t32 = dirX * _t23 - dirY * _t24;
        double _t33 = dirZ * _t24 - dirX * _t22;
        return makeRotationLookAlong_rh_sf0b2d43c_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dd, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0, _t31, _t32, _t33, _t32 * _t32 + (_t31 * _t31 + _t33 * _t33));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_rh_sf0b2d43c_1_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double[] dd, double _t0, double _t8, double _t13, double _t14, double _t15, double _t16, double _t17, double _t31, double _t32, double _t33, double _t36) {
        if (!(_t36 > java.lang.Math.fma(java.lang.Math.fma(_t8, _t8, _t36), 1.0097419586828951E-28, 2.2250738585072014E-308) && _t36 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        double _t40 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t41 = _t32 * _t40;
        double _t42 = _t31 * _t40;
        double _t43 = _t33 * _t40;
        double _t58 = java.lang.Math.fma(_t16, _t42, -_t14 * _t43);
        double _t59 = java.lang.Math.fma(_t15, _t43, -_t16 * _t41);
        double _t71 = java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, _t17)));
        double _t72 = java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t0, _t13, 1.0))));
        return makeRotationLookAlong_rh_sf0b2d43c_2_fma(dd, _t0, _t13, _t14, _t15, _t31, _t40, _t41, _t42, java.lang.Math.fma(dirX, _t13, _t41), java.lang.Math.fma(_t32, _t40, -_t14), java.lang.Math.fma(_t14, _t41, -_t15 * _t42), java.lang.Math.fma(-dirY, _t13, _t58), -_t16 - _t58, java.lang.Math.fma(_t33, _t40, _t59), java.lang.Math.fma(-_t33, _t40, _t59), _t71, _t72, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(-_t31, _t40, _t17))), 0.5 / java.lang.Math.sqrt(_t71), 0.5 / java.lang.Math.sqrt(_t72));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_rh_sf0b2d43c_1_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double[] dd, double _t0, double _t8, double _t13, double _t14, double _t15, double _t16, double _t17, double _t31, double _t32, double _t33, double _t36) {
        if (!(_t36 > (_t8 * _t8 + _t36) * 1.0097419586828951E-28 + 2.2250738585072014E-308 && _t36 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        double _t40 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t41 = _t32 * _t40;
        double _t42 = _t31 * _t40;
        double _t43 = _t33 * _t40;
        double _t58 = _t16 * _t42 - _t14 * _t43;
        double _t59 = _t15 * _t43 - _t16 * _t41;
        double _t71 = _t31 * _t40 + (_t15 * _t42 + _t17 - _t14 * _t41);
        double _t72 = _t14 * _t41 + (_t31 * _t40 + (_t0 * _t13 + 1.0) - _t15 * _t42);
        return makeRotationLookAlong_rh_sf0b2d43c_2_mulAdd(dd, _t0, _t13, _t14, _t15, _t31, _t40, _t41, _t42, dirX * _t13 + _t41, _t32 * _t40 - _t14, _t14 * _t41 - _t15 * _t42, _t58 - dirY * _t13, -_t16 - _t58, _t33 * _t40 + _t59, _t59 - _t33 * _t40, _t71, _t72, _t14 * _t41 + (_t17 - _t31 * _t40 - _t15 * _t42), 0.5 / java.lang.Math.sqrt(_t71), 0.5 / java.lang.Math.sqrt(_t72));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private DoubleDualQuat makeRotationLookAlong_rh_sf0b2d43c_2_fma(double[] dd, double _t0, double _t13, double _t14, double _t15, double _t31, double _t40, double _t41, double _t42, double _t45, double _t49, double _t57, double _t63, double _t64, double _t67, double _t68, double _t71, double _t72, double _t73, double _sp4, double _sp1) {
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t73);
        double _t77 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, java.lang.Math.fma(-_t31, _t40, 1.0))));
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t77);
        if (java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t31, _t40, _t57)) > 0.0) {
            dd[0] = _sp1 * _t64;
            dd[1] = _sp1 * _t45;
            dd[2] = _sp1 * _t68;
            dd[3] = 0.5 * java.lang.Math.sqrt(_t72);
        } else {
            if (_t42 > Math.max(_t57, -_t15)) {
                dd[0] = 0.5 * java.lang.Math.sqrt(_t71);
                dd[1] = _sp4 * _t67;
                dd[2] = _sp4 * _t49;
                dd[3] = _sp4 * _t64;
            } else {
                if (_t57 > -_t15) {
                    dd[0] = _sp2 * _t67;
                    dd[1] = 0.5 * java.lang.Math.sqrt(_t73);
                    dd[2] = _sp2 * _t63;
                    dd[3] = _sp2 * _t45;
                } else {
                    dd[0] = _sp3 * _t49;
                    dd[1] = _sp3 * _t63;
                    dd[2] = 0.5 * java.lang.Math.sqrt(_t77);
                    dd[3] = _sp3 * _t68;
                }
            }
        }
        VEC_2.intoArray(dd, 4);
        return this;
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private DoubleDualQuat makeRotationLookAlong_rh_sf0b2d43c_2_mulAdd(double[] dd, double _t0, double _t13, double _t14, double _t15, double _t31, double _t40, double _t41, double _t42, double _t45, double _t49, double _t57, double _t63, double _t64, double _t67, double _t68, double _t71, double _t72, double _t73, double _sp4, double _sp1) {
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t73);
        double _t77 = _t0 * _t13 + (_t15 * _t42 + (1.0 - _t31 * _t40) - _t14 * _t41);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t77);
        if (_t0 * _t13 + (_t31 * _t40 + _t57) > 0.0) {
            dd[0] = _sp1 * _t64;
            dd[1] = _sp1 * _t45;
            dd[2] = _sp1 * _t68;
            dd[3] = 0.5 * java.lang.Math.sqrt(_t72);
        } else {
            if (_t42 > Math.max(_t57, -_t15)) {
                dd[0] = 0.5 * java.lang.Math.sqrt(_t71);
                dd[1] = _sp4 * _t67;
                dd[2] = _sp4 * _t49;
                dd[3] = _sp4 * _t64;
            } else {
                if (_t57 > -_t15) {
                    dd[0] = _sp2 * _t67;
                    dd[1] = 0.5 * java.lang.Math.sqrt(_t73);
                    dd[2] = _sp2 * _t63;
                    dd[3] = _sp2 * _t45;
                } else {
                    dd[0] = _sp3 * _t49;
                    dd[1] = _sp3 * _t63;
                    dd[2] = 0.5 * java.lang.Math.sqrt(_t77);
                    dd[3] = _sp3 * _t68;
                }
            }
        }
        VEC_2.intoArray(dd, 4);
        return this;
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_rh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t16 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        double _t18, _t19, _t20, _t21, _t22, _t23, _t24;
        if (_t16 == 0.0) {
            _t18 = -1.0;
            _t19 = 0.0;
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 1.0;
            _t23 = 0.0;
            _t24 = 1.0;
        } else {
            _t18 = _t8;
            _t19 = _t9;
            _t20 = _t10;
            _t21 = upX * _t1;
            _t22 = upY * _t1;
            _t23 = upZ * _t1;
            _t24 = 1.0 / java.lang.Math.sqrt(_t16);
        }
        double _t27 = _t19 * _t24;
        double _t28 = _t18 * _t24;
        double _t29 = java.lang.Math.abs(_t27);
        double _t30 = java.lang.Math.abs(_t28);
        double _t33 = detCold(_t19, _t20, _t21, _t22);
        double _t34 = detCold(_t18, _t19, _t23, _t21);
        double _t35 = detCold(_t20, _t18, _t22, _t23);
        return makeRotationLookAlong_rh_degenerate_sbd49e209_1_fma(this.data, _t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(_t18, _t24, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_rh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t16 = _t8 * _t8 + (_t9 * _t9 + _t10 * _t10);
        double _t18, _t19, _t20, _t21, _t22, _t23, _t24;
        if (_t16 == 0.0) {
            _t18 = -1.0;
            _t19 = 0.0;
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 1.0;
            _t23 = 0.0;
            _t24 = 1.0;
        } else {
            _t18 = _t8;
            _t19 = _t9;
            _t20 = _t10;
            _t21 = upX * _t1;
            _t22 = upY * _t1;
            _t23 = upZ * _t1;
            _t24 = 1.0 / java.lang.Math.sqrt(_t16);
        }
        double _t27 = _t19 * _t24;
        double _t28 = _t18 * _t24;
        double _t29 = java.lang.Math.abs(_t27);
        double _t30 = java.lang.Math.abs(_t28);
        double _t33 = detCold(_t19, _t20, _t21, _t22);
        double _t34 = detCold(_t18, _t19, _t23, _t21);
        double _t35 = detCold(_t20, _t18, _t22, _t23);
        return makeRotationLookAlong_rh_degenerate_sbd49e209_1_mulAdd(this.data, _t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, _t18 * _t24 + 1.0, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_rh_degenerate_sbd49e209_1_fma(double[] dd, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
        double _t48, _t49, _t50, _t52;
        if (_t46 <= _t16 * java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t21, _t21, _t22 * _t22)) * 5.048709793414476E-29) {
            if (_t29 > _t30) {
                _t48 = 0.0;
                _t49 = -_t26;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t26, _t26, _t43 * _t43));
            } else {
                _t48 = _t26;
                _t49 = 0.0;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t26, _t26, _t43 * _t43));
            }
        } else {
            _t48 = _t33;
            _t49 = _t35;
            _t50 = _t34;
            _t52 = 1.0 / java.lang.Math.sqrt(_t46);
        }
        double _t53 = _t52 * _t48;
        double _t54 = _t52 * _t49;
        double _t56 = _t52 * _t50;
        double _t73 = java.lang.Math.fma(_t54, _t26, _t56 * -_t27);
        return makeRotationLookAlong_rh_degenerate_sbd49e209_2_fma(dd, _t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), java.lang.Math.fma(_t53, _t27, _t54 * -_t28), java.lang.Math.fma(_t56, _t28, _t53 * -_t26), java.lang.Math.fma(_t20, -_t24, _t73), -_t26 - _t73, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t54, _t28, _t31))), java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t54, -_t28, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t18, _t24, 1.0)))));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_rh_degenerate_sbd49e209_1_mulAdd(double[] dd, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
        double _t48, _t49, _t50, _t52;
        if (_t46 <= _t16 * (_t23 * _t23 + (_t21 * _t21 + _t22 * _t22)) * 5.048709793414476E-29) {
            if (_t29 > _t30) {
                _t48 = 0.0;
                _t49 = -_t26;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(_t26 * _t26 + _t43 * _t43);
            } else {
                _t48 = _t26;
                _t49 = 0.0;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(_t26 * _t26 + _t43 * _t43);
            }
        } else {
            _t48 = _t33;
            _t49 = _t35;
            _t50 = _t34;
            _t52 = 1.0 / java.lang.Math.sqrt(_t46);
        }
        double _t53 = _t52 * _t48;
        double _t54 = _t52 * _t49;
        double _t56 = _t52 * _t50;
        double _t73 = _t54 * _t26 - _t56 * _t27;
        return makeRotationLookAlong_rh_degenerate_sbd49e209_2_mulAdd(dd, _t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t53 * _t27 - _t54 * _t28, _t56 * _t28 - _t53 * _t26, _t73 - _t20 * _t24, -_t26 - _t73, _t52 * _t49 + (_t54 * _t28 + _t31 - _t53 * _t27), _t53 * _t27 + (_t52 * _t49 + (1.0 - _t18 * _t24) - _t54 * _t28));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private DoubleDualQuat makeRotationLookAlong_rh_degenerate_sbd49e209_2_fma(double[] dd, double _t18, double _t24, double _t27, double _t28, double _t31, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t76, double _t77, double _t81, double _t82) {
        double _t83 = java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t54, -_t28, java.lang.Math.fma(_t52, -_t49, _t31)));
        double _t87 = java.lang.Math.fma(-_t18, _t24, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(_t52, -_t49, 1.0))));
        return makeRotationLookAlong_rh_degenerate_sbd49e209_3_fma(dd, _t18, _t24, _t28, _t49, _t52, _t54, _t57, _t59, _t69, _t76, _t77, _t81, _t82, _t83, 0.5 / java.lang.Math.sqrt(_t81), 0.5 / java.lang.Math.sqrt(_t82), 0.5 / java.lang.Math.sqrt(_t83), _t87, 0.5 / java.lang.Math.sqrt(_t87), java.lang.Math.fma(_t52, _t50, _t72), java.lang.Math.fma(-_t52, _t50, _t72));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private DoubleDualQuat makeRotationLookAlong_rh_degenerate_sbd49e209_2_mulAdd(double[] dd, double _t18, double _t24, double _t27, double _t28, double _t31, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t76, double _t77, double _t81, double _t82) {
        double _t83 = _t53 * _t27 + (_t31 - _t52 * _t49 - _t54 * _t28);
        double _t87 = _t54 * _t28 + (1.0 - _t52 * _t49) - _t53 * _t27 - _t18 * _t24;
        return makeRotationLookAlong_rh_degenerate_sbd49e209_3_mulAdd(dd, _t18, _t24, _t28, _t49, _t52, _t54, _t57, _t59, _t69, _t76, _t77, _t81, _t82, _t83, 0.5 / java.lang.Math.sqrt(_t81), 0.5 / java.lang.Math.sqrt(_t82), 0.5 / java.lang.Math.sqrt(_t83), _t87, 0.5 / java.lang.Math.sqrt(_t87), _t52 * _t50 + _t72, _t72 - _t52 * _t50);
    }

    /**
     * Piece 4 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private DoubleDualQuat makeRotationLookAlong_rh_degenerate_sbd49e209_3_fma(double[] dd, double _t18, double _t24, double _t28, double _t49, double _t52, double _t54, double _t57, double _t59, double _t69, double _t76, double _t77, double _t81, double _t82, double _t83, double _sp3, double _sp0, double _sp1, double _t87, double _sp2, double _t89, double _t90) {
        if (java.lang.Math.fma(_t18, -_t24, java.lang.Math.fma(_t52, _t49, _t69)) > 0.0) {
            dd[0] = _sp0 * _t77;
            dd[1] = _sp0 * _t57;
            dd[2] = _sp0 * _t90;
            dd[3] = 0.5 * java.lang.Math.sqrt(_t82);
        } else {
            if (_t54 > Math.max(_t69, -_t28)) {
                dd[0] = 0.5 * java.lang.Math.sqrt(_t81);
                dd[1] = _sp3 * _t89;
                dd[2] = _sp3 * _t59;
                dd[3] = _sp3 * _t77;
            } else {
                if (_t69 > -_t28) {
                    dd[0] = _sp1 * _t89;
                    dd[1] = 0.5 * java.lang.Math.sqrt(_t83);
                    dd[2] = _sp1 * _t76;
                    dd[3] = _sp1 * _t57;
                } else {
                    dd[0] = _sp2 * _t59;
                    dd[1] = _sp2 * _t76;
                    dd[2] = 0.5 * java.lang.Math.sqrt(_t87);
                    dd[3] = _sp2 * _t90;
                }
            }
        }
        VEC_2.intoArray(dd, 4);
        return this;
    }

    /**
     * Piece 4 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private DoubleDualQuat makeRotationLookAlong_rh_degenerate_sbd49e209_3_mulAdd(double[] dd, double _t18, double _t24, double _t28, double _t49, double _t52, double _t54, double _t57, double _t59, double _t69, double _t76, double _t77, double _t81, double _t82, double _t83, double _sp3, double _sp0, double _sp1, double _t87, double _sp2, double _t89, double _t90) {
        if (_t52 * _t49 + _t69 - _t18 * _t24 > 0.0) {
            dd[0] = _sp0 * _t77;
            dd[1] = _sp0 * _t57;
            dd[2] = _sp0 * _t90;
            dd[3] = 0.5 * java.lang.Math.sqrt(_t82);
        } else {
            if (_t54 > Math.max(_t69, -_t28)) {
                dd[0] = 0.5 * java.lang.Math.sqrt(_t81);
                dd[1] = _sp3 * _t89;
                dd[2] = _sp3 * _t59;
                dd[3] = _sp3 * _t77;
            } else {
                if (_t69 > -_t28) {
                    dd[0] = _sp1 * _t89;
                    dd[1] = 0.5 * java.lang.Math.sqrt(_t83);
                    dd[2] = _sp1 * _t76;
                    dd[3] = _sp1 * _t57;
                } else {
                    dd[0] = _sp2 * _t59;
                    dd[1] = _sp2 * _t76;
                    dd[2] = 0.5 * java.lang.Math.sqrt(_t87);
                    dd[3] = _sp2 * _t90;
                }
            }
        }
        VEC_2.intoArray(dd, 4);
        return this;
    }

    /**
     * Set this dual quaternion to a view rotation looking along {@code dir} from the origin.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within an angle of about 32 units in the last place of 1) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dir the direction to look along, i.e. the direction mapped to {@code -z}
     *        (right-handed) or {@code +z} (left-handed)
     * @param up the direction of "up"
     * @param handedness the handedness of the coordinate system to map into
     * @return this
     */
    @Mutated public DoubleDualQuat makeRotationLookAlong(Double3R dir, Double3R up, Handedness handedness) {
        if (COL_NARROW) return makeRotationLookAlong_narrow(dir, up, handedness);
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_lh_fma(dir, up) : makeRotationLookAlong_lh_mulAdd(dir, up); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dir, up) : makeRotationLookAlong_rh_mulAdd(dir, up); }
        }
    }

    /**
     * Set this dual quaternion to a view rotation looking along ({@code dirX}, {@code dirY},
     * {@code dirZ}) from the origin.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within an angle of about 32 units in the last place of 1) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dirX the {@code x} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirY the {@code y} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirZ the {@code z} component of the vector {@code (dirX, dirY, dirZ)}
     * @param upX the {@code x} component of the vector {@code (upX, upY, upZ)}
     * @param upY the {@code y} component of the vector {@code (upX, upY, upZ)}
     * @param upZ the {@code z} component of the vector {@code (upX, upY, upZ)}
     * @param handedness the handedness of the coordinate system to map into
     * @return this
     */
    @Mutated public DoubleDualQuat makeRotationLookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, Handedness handedness) {
        if (COL_NARROW) return makeRotationLookAlong_narrow(dirX, dirY, dirZ, upX, upY, upZ, handedness);
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_lh_fma(dirX, dirY, dirZ, upX, upY, upZ) : makeRotationLookAlong_lh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ) : makeRotationLookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ); }
        }
    }

    /**
     * Set this dual quaternion to a view rotation looking along {@code dir} from the origin.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within an angle of about 32 units in the last place of 1) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included.
     * <p>
     * Uses {@link Handedness#RIGHT_HANDED} for {@code handedness}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dir the direction to look along, i.e. the direction mapped to {@code -z}
     *        (right-handed) or {@code +z} (left-handed)
     * @param up the direction of "up"
     * @return this
     */
    @Mutated public DoubleDualQuat makeRotationLookAlong(Double3R dir, Double3R up) {
        if (COL_NARROW) return makeRotationLookAlong_narrow(dir, up);
        return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dir, up) : makeRotationLookAlong_rh_mulAdd(dir, up);
    }

    /**
     * Set this dual quaternion to a view rotation looking along ({@code dirX}, {@code dirY},
     * {@code dirZ}) from the origin.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within an angle of about 32 units in the last place of 1) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included.
     * <p>
     * Uses {@link Handedness#RIGHT_HANDED} for {@code handedness}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dirX the {@code x} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirY the {@code y} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirZ the {@code z} component of the vector {@code (dirX, dirY, dirZ)}
     * @param upX the {@code x} component of the vector {@code (upX, upY, upZ)}
     * @param upY the {@code y} component of the vector {@code (upX, upY, upZ)}
     * @param upZ the {@code z} component of the vector {@code (upX, upY, upZ)}
     * @return this
     */
    @Mutated public DoubleDualQuat makeRotationLookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        if (COL_NARROW) return makeRotationLookAlong_narrow(dirX, dirY, dirZ, upX, upY, upZ);
        return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ) : makeRotationLookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_lh_fma(Double3R dir, Double3R up, double epsilon) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        double dirX = dirData[0];
        double dirY = dirData[1];
        double dirZ = dirData[2];
        double upX = upData[0];
        double upY = upData[1];
        double upZ = upData[2];
        double[] dd = this.data;
        double _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t12 = 1.0 / java.lang.Math.sqrt(_t6);
        double _t21 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t30 = java.lang.Math.fma(dirZ, _t21, -dirY * _t22);
        double _t31 = java.lang.Math.fma(dirY, _t23, -(dirX * _t21));
        double _t32 = java.lang.Math.fma(dirX, _t22, -(dirZ * _t23));
        return makeRotationLookAlong_lh_s4c0dc561_1_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dd, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t30, _t31, _t32, java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30)));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_lh_mulAdd(Double3R dir, Double3R up, double epsilon) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        double dirX = dirData[0];
        double dirY = dirData[1];
        double dirZ = dirData[2];
        double upX = upData[0];
        double upY = upData[1];
        double upZ = upData[2];
        double[] dd = this.data;
        double _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t12 = 1.0 / java.lang.Math.sqrt(_t6);
        double _t21 = upY - dirY * _sp0;
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upX - dirX * _sp0;
        double _t30 = dirZ * _t21 - dirY * _t22;
        double _t31 = dirY * _t23 - dirX * _t21;
        double _t32 = dirX * _t22 - dirZ * _t23;
        return makeRotationLookAlong_lh_s4c0dc561_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dd, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t30, _t31, _t32, _t31 * _t31 + (_t32 * _t32 + _t30 * _t30));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_lh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double[] dd = this.data;
        double _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t12 = 1.0 / java.lang.Math.sqrt(_t6);
        double _t21 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t30 = java.lang.Math.fma(dirZ, _t21, -dirY * _t22);
        double _t31 = java.lang.Math.fma(dirY, _t23, -(dirX * _t21));
        double _t32 = java.lang.Math.fma(dirX, _t22, -(dirZ * _t23));
        return makeRotationLookAlong_lh_s4c0dc561_1_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dd, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t30, _t31, _t32, java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30)));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_lh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double[] dd = this.data;
        double _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t12 = 1.0 / java.lang.Math.sqrt(_t6);
        double _t21 = upY - dirY * _sp0;
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upX - dirX * _sp0;
        double _t30 = dirZ * _t21 - dirY * _t22;
        double _t31 = dirY * _t23 - dirX * _t21;
        double _t32 = dirX * _t22 - dirZ * _t23;
        return makeRotationLookAlong_lh_s4c0dc561_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dd, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t30, _t31, _t32, _t31 * _t31 + (_t32 * _t32 + _t30 * _t30));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_lh_s4c0dc561_1_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, double[] dd, double _t1, double _t7, double _t12, double _t13, double _t14, double _t15, double _t30, double _t31, double _t32, double _t35) {
        if (!(_t35 > java.lang.Math.fma(epsilon + 5.048709793414476E-29, java.lang.Math.fma(_t7, _t7, _t35), 2.2250738585072014E-308))) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t39 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t40 = _t30 * _t39;
        double _t41 = _t31 * _t39;
        double _t42 = _t32 * _t39;
        double _t43 = java.lang.Math.fma(-_t30, _t39, 1.0);
        double _t57 = java.lang.Math.fma(_t14, _t42, -(_t15 * _t40));
        double _t59 = java.lang.Math.fma(_t15, _t41, -(_t13 * _t42));
        double _t70 = java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(dirZ, _t12, 1.0))));
        return makeRotationLookAlong_lh_s4c0dc561_2_fma(dirZ, dd, _t1, _t12, _t13, _t14, _t30, _t39, _t40, _t41, _t43, java.lang.Math.fma(dirX, _t12, _t41), java.lang.Math.fma(_t31, _t39, -_t14), java.lang.Math.fma(_t13, _t40, -(_t14 * _t41)), java.lang.Math.fma(dirY, _t12, _t57), java.lang.Math.fma(dirY, _t12, -_t57), java.lang.Math.fma(_t32, _t39, _t59), java.lang.Math.fma(-_t32, _t39, _t59), _t70, 0.5 / java.lang.Math.sqrt(_t70), java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(_t1, _t12, 1.0)))), java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, _t43))));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_lh_s4c0dc561_1_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, double[] dd, double _t1, double _t7, double _t12, double _t13, double _t14, double _t15, double _t30, double _t31, double _t32, double _t35) {
        if (!(_t35 > (epsilon + 5.048709793414476E-29) * (_t7 * _t7 + _t35) + 2.2250738585072014E-308)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t39 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t40 = _t30 * _t39;
        double _t41 = _t31 * _t39;
        double _t42 = _t32 * _t39;
        double _t43 = 1.0 - _t30 * _t39;
        double _t57 = _t14 * _t42 - _t15 * _t40;
        double _t59 = _t15 * _t41 - _t13 * _t42;
        double _t70 = _t13 * _t40 + (_t30 * _t39 + (dirZ * _t12 + 1.0) - _t14 * _t41);
        return makeRotationLookAlong_lh_s4c0dc561_2_mulAdd(dirZ, dd, _t1, _t12, _t13, _t14, _t30, _t39, _t40, _t41, _t43, dirX * _t12 + _t41, _t31 * _t39 - _t14, _t13 * _t40 - _t14 * _t41, dirY * _t12 + _t57, dirY * _t12 - _t57, _t32 * _t39 + _t59, _t59 - _t32 * _t39, _t70, 0.5 / java.lang.Math.sqrt(_t70), _t30 * _t39 + (_t14 * _t41 + (_t1 * _t12 + 1.0) - _t13 * _t40), dirZ * _t12 + (_t14 * _t41 + _t43 - _t13 * _t40));
    }

    /** Piece 3 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_lh_s4c0dc561_2_fma(double dirZ, double[] dd, double _t1, double _t12, double _t13, double _t14, double _t30, double _t39, double _t40, double _t41, double _t43, double _t44, double _t49, double _t56, double _t61, double _t62, double _t66, double _t67, double _t70, double _sp1, double _t72, double _t73) {
        double _t74 = java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t1, _t12, _t43)));
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t73);
        double _sp4 = 0.5 / java.lang.Math.sqrt(_t72);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t74);
        if (java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(_t30, _t39, _t56)) > 0.0) {
            dd[0] = _sp1 * _t62;
            dd[1] = _sp1 * _t49;
            dd[2] = _sp1 * _t67;
            dd[3] = 0.5 * java.lang.Math.sqrt(_t70);
        } else {
            if (_t40 > Math.max(_t56, _t13)) {
                dd[0] = 0.5 * java.lang.Math.sqrt(_t72);
                dd[1] = _sp4 * _t66;
                dd[2] = _sp4 * _t44;
                dd[3] = _sp4 * _t62;
            } else {
                if (_t56 > _t13) {
                    dd[0] = _sp2 * _t66;
                    dd[1] = 0.5 * java.lang.Math.sqrt(_t74);
                    dd[2] = _sp2 * _t61;
                    dd[3] = _sp2 * _t49;
                } else {
                    dd[0] = _sp3 * _t44;
                    dd[1] = _sp3 * _t61;
                    dd[2] = 0.5 * java.lang.Math.sqrt(_t73);
                    dd[3] = _sp3 * _t67;
                }
            }
        }
        VEC_2.intoArray(dd, 4);
        return this;
    }

    /** Piece 3 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_lh_s4c0dc561_2_mulAdd(double dirZ, double[] dd, double _t1, double _t12, double _t13, double _t14, double _t30, double _t39, double _t40, double _t41, double _t43, double _t44, double _t49, double _t56, double _t61, double _t62, double _t66, double _t67, double _t70, double _sp1, double _t72, double _t73) {
        double _t74 = _t13 * _t40 + (_t1 * _t12 + _t43 - _t14 * _t41);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t73);
        double _sp4 = 0.5 / java.lang.Math.sqrt(_t72);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t74);
        if (dirZ * _t12 + (_t30 * _t39 + _t56) > 0.0) {
            dd[0] = _sp1 * _t62;
            dd[1] = _sp1 * _t49;
            dd[2] = _sp1 * _t67;
            dd[3] = 0.5 * java.lang.Math.sqrt(_t70);
        } else {
            if (_t40 > Math.max(_t56, _t13)) {
                dd[0] = 0.5 * java.lang.Math.sqrt(_t72);
                dd[1] = _sp4 * _t66;
                dd[2] = _sp4 * _t44;
                dd[3] = _sp4 * _t62;
            } else {
                if (_t56 > _t13) {
                    dd[0] = _sp2 * _t66;
                    dd[1] = 0.5 * java.lang.Math.sqrt(_t74);
                    dd[2] = _sp2 * _t61;
                    dd[3] = _sp2 * _t49;
                } else {
                    dd[0] = _sp3 * _t44;
                    dd[1] = _sp3 * _t61;
                    dd[2] = 0.5 * java.lang.Math.sqrt(_t73);
                    dd[3] = _sp3 * _t67;
                }
            }
        }
        VEC_2.intoArray(dd, 4);
        return this;
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_lh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t16 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        double _t18, _t19, _t20, _t21, _t22, _t23, _t24;
        if (_t16 == 0.0) {
            _t18 = 1.0;
            _t19 = 0.0;
            _t20 = 1.0;
            _t21 = 0.0;
            _t22 = 0.0;
            _t23 = 0.0;
            _t24 = 1.0;
        } else {
            _t18 = _t8;
            _t19 = upX * _t1;
            _t20 = upY * _t1;
            _t21 = _t9;
            _t22 = _t10;
            _t23 = upZ * _t1;
            _t24 = 1.0 / java.lang.Math.sqrt(_t16);
        }
        double _t27 = _t21 * _t24;
        double _t28 = _t24 * _t18;
        double _t29 = java.lang.Math.abs(_t27);
        double _t30 = java.lang.Math.abs(_t28);
        double _t33 = detCold(_t19, _t20, _t21, _t22);
        double _t34 = detCold(_t23, _t19, _t18, _t21);
        double _t35 = detCold(_t20, _t23, _t22, _t18);
        return makeRotationLookAlong_lh_degenerate_s76e68778_1_fma(epsilon, this.data, _t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(-_t24, _t18, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_lh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t16 = _t8 * _t8 + (_t9 * _t9 + _t10 * _t10);
        double _t18, _t19, _t20, _t21, _t22, _t23, _t24;
        if (_t16 == 0.0) {
            _t18 = 1.0;
            _t19 = 0.0;
            _t20 = 1.0;
            _t21 = 0.0;
            _t22 = 0.0;
            _t23 = 0.0;
            _t24 = 1.0;
        } else {
            _t18 = _t8;
            _t19 = upX * _t1;
            _t20 = upY * _t1;
            _t21 = _t9;
            _t22 = _t10;
            _t23 = upZ * _t1;
            _t24 = 1.0 / java.lang.Math.sqrt(_t16);
        }
        double _t27 = _t21 * _t24;
        double _t28 = _t24 * _t18;
        double _t29 = java.lang.Math.abs(_t27);
        double _t30 = java.lang.Math.abs(_t28);
        double _t33 = detCold(_t19, _t20, _t21, _t22);
        double _t34 = detCold(_t23, _t19, _t18, _t21);
        double _t35 = detCold(_t20, _t23, _t22, _t18);
        return makeRotationLookAlong_lh_degenerate_s76e68778_1_mulAdd(epsilon, this.data, _t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, 1.0 - _t24 * _t18, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_lh_degenerate_s76e68778_1_fma(double epsilon, double[] dd, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
        double _t48, _t49, _t50, _t52;
        if (_t46 <= epsilon * _t16 * java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t19, _t19, _t20 * _t20))) {
            if (_t29 > _t30) {
                _t48 = 0.0;
                _t49 = -_t26;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t26, _t26, _t43 * _t43));
            } else {
                _t48 = _t26;
                _t49 = 0.0;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t26, _t26, _t43 * _t43));
            }
        } else {
            _t48 = _t33;
            _t49 = _t35;
            _t50 = _t34;
            _t52 = 1.0 / java.lang.Math.sqrt(_t46);
        }
        double _t53 = _t52 * _t48;
        double _t54 = _t52 * _t49;
        double _t56 = _t52 * _t50;
        double _t73 = java.lang.Math.fma(_t56, _t27, -(_t54 * _t26));
        double _t81 = java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(_t24, _t18, 1.0))));
        return makeRotationLookAlong_lh_degenerate_s4577925b_2_fma(dd, _t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), java.lang.Math.fma(_t54, _t28, -(_t53 * _t27)), java.lang.Math.fma(_t53, _t26, -(_t56 * _t28)), java.lang.Math.fma(_t22, _t24, _t73), java.lang.Math.fma(_t22, _t24, -_t73), _t81, 0.5 / java.lang.Math.sqrt(_t81));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_lh_degenerate_s76e68778_1_mulAdd(double epsilon, double[] dd, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
        double _t48, _t49, _t50, _t52;
        if (_t46 <= epsilon * _t16 * (_t23 * _t23 + (_t19 * _t19 + _t20 * _t20))) {
            if (_t29 > _t30) {
                _t48 = 0.0;
                _t49 = -_t26;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(_t26 * _t26 + _t43 * _t43);
            } else {
                _t48 = _t26;
                _t49 = 0.0;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(_t26 * _t26 + _t43 * _t43);
            }
        } else {
            _t48 = _t33;
            _t49 = _t35;
            _t50 = _t34;
            _t52 = 1.0 / java.lang.Math.sqrt(_t46);
        }
        double _t53 = _t52 * _t48;
        double _t54 = _t52 * _t49;
        double _t56 = _t52 * _t50;
        double _t73 = _t56 * _t27 - _t54 * _t26;
        double _t81 = _t54 * _t28 + (_t52 * _t49 + (_t24 * _t18 + 1.0) - _t53 * _t27);
        return makeRotationLookAlong_lh_degenerate_s4577925b_2_mulAdd(dd, _t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t54 * _t28 - _t53 * _t27, _t53 * _t26 - _t56 * _t28, _t22 * _t24 + _t73, _t22 * _t24 - _t73, _t81, 0.5 / java.lang.Math.sqrt(_t81));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_rh_fma(Double3R dir, Double3R up, double epsilon) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        double dirX = dirData[0];
        double dirY = dirData[1];
        double dirZ = dirData[2];
        double upX = upData[0];
        double upY = upData[1];
        double upZ = upData[2];
        double[] dd = this.data;
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t31 = java.lang.Math.fma(dirY, _t22, -(dirZ * _t23));
        double _t32 = java.lang.Math.fma(dirX, _t23, -(dirY * _t24));
        double _t33 = java.lang.Math.fma(dirZ, _t24, -dirX * _t22);
        return makeRotationLookAlong_rh_sacb5e2cf_1_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dd, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0), _t31, _t32, _t33, java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33)));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_rh_mulAdd(Double3R dir, Double3R up, double epsilon) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        double dirX = dirData[0];
        double dirY = dirData[1];
        double dirZ = dirData[2];
        double upX = upData[0];
        double upY = upData[1];
        double upZ = upData[2];
        double[] dd = this.data;
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upY - dirY * _sp0;
        double _t24 = upX - dirX * _sp0;
        double _t31 = dirY * _t22 - dirZ * _t23;
        double _t32 = dirX * _t23 - dirY * _t24;
        double _t33 = dirZ * _t24 - dirX * _t22;
        return makeRotationLookAlong_rh_sacb5e2cf_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dd, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0, _t31, _t32, _t33, _t32 * _t32 + (_t31 * _t31 + _t33 * _t33));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_rh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double[] dd = this.data;
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t31 = java.lang.Math.fma(dirY, _t22, -(dirZ * _t23));
        double _t32 = java.lang.Math.fma(dirX, _t23, -(dirY * _t24));
        double _t33 = java.lang.Math.fma(dirZ, _t24, -dirX * _t22);
        return makeRotationLookAlong_rh_sacb5e2cf_1_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dd, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0), _t31, _t32, _t33, java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33)));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_rh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double[] dd = this.data;
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upY - dirY * _sp0;
        double _t24 = upX - dirX * _sp0;
        double _t31 = dirY * _t22 - dirZ * _t23;
        double _t32 = dirX * _t23 - dirY * _t24;
        double _t33 = dirZ * _t24 - dirX * _t22;
        return makeRotationLookAlong_rh_sacb5e2cf_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dd, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0, _t31, _t32, _t33, _t32 * _t32 + (_t31 * _t31 + _t33 * _t33));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_rh_sacb5e2cf_1_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, double[] dd, double _t0, double _t8, double _t13, double _t14, double _t15, double _t16, double _t17, double _t31, double _t32, double _t33, double _t36) {
        if (!(_t36 > java.lang.Math.fma(epsilon + 5.048709793414476E-29, java.lang.Math.fma(_t8, _t8, _t36), 2.2250738585072014E-308))) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t40 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t41 = _t32 * _t40;
        double _t42 = _t31 * _t40;
        double _t43 = _t33 * _t40;
        double _t58 = java.lang.Math.fma(_t16, _t42, -_t14 * _t43);
        double _t59 = java.lang.Math.fma(_t15, _t43, -_t16 * _t41);
        double _t71 = java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, _t17)));
        double _t72 = java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t0, _t13, 1.0))));
        return makeRotationLookAlong_rh_sf0b2d43c_2_fma(dd, _t0, _t13, _t14, _t15, _t31, _t40, _t41, _t42, java.lang.Math.fma(dirX, _t13, _t41), java.lang.Math.fma(_t32, _t40, -_t14), java.lang.Math.fma(_t14, _t41, -_t15 * _t42), java.lang.Math.fma(-dirY, _t13, _t58), -_t16 - _t58, java.lang.Math.fma(_t33, _t40, _t59), java.lang.Math.fma(-_t33, _t40, _t59), _t71, _t72, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(-_t31, _t40, _t17))), 0.5 / java.lang.Math.sqrt(_t71), 0.5 / java.lang.Math.sqrt(_t72));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_rh_sacb5e2cf_1_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, double[] dd, double _t0, double _t8, double _t13, double _t14, double _t15, double _t16, double _t17, double _t31, double _t32, double _t33, double _t36) {
        if (!(_t36 > (epsilon + 5.048709793414476E-29) * (_t8 * _t8 + _t36) + 2.2250738585072014E-308)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t40 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t41 = _t32 * _t40;
        double _t42 = _t31 * _t40;
        double _t43 = _t33 * _t40;
        double _t58 = _t16 * _t42 - _t14 * _t43;
        double _t59 = _t15 * _t43 - _t16 * _t41;
        double _t71 = _t31 * _t40 + (_t15 * _t42 + _t17 - _t14 * _t41);
        double _t72 = _t14 * _t41 + (_t31 * _t40 + (_t0 * _t13 + 1.0) - _t15 * _t42);
        return makeRotationLookAlong_rh_sf0b2d43c_2_mulAdd(dd, _t0, _t13, _t14, _t15, _t31, _t40, _t41, _t42, dirX * _t13 + _t41, _t32 * _t40 - _t14, _t14 * _t41 - _t15 * _t42, _t58 - dirY * _t13, -_t16 - _t58, _t33 * _t40 + _t59, _t59 - _t33 * _t40, _t71, _t72, _t14 * _t41 + (_t17 - _t31 * _t40 - _t15 * _t42), 0.5 / java.lang.Math.sqrt(_t71), 0.5 / java.lang.Math.sqrt(_t72));
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_rh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t16 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        double _t18, _t19, _t20, _t21, _t22, _t23, _t24;
        if (_t16 == 0.0) {
            _t18 = -1.0;
            _t19 = 0.0;
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 1.0;
            _t23 = 0.0;
            _t24 = 1.0;
        } else {
            _t18 = _t8;
            _t19 = _t9;
            _t20 = _t10;
            _t21 = upX * _t1;
            _t22 = upY * _t1;
            _t23 = upZ * _t1;
            _t24 = 1.0 / java.lang.Math.sqrt(_t16);
        }
        double _t27 = _t19 * _t24;
        double _t28 = _t18 * _t24;
        double _t29 = java.lang.Math.abs(_t27);
        double _t30 = java.lang.Math.abs(_t28);
        double _t33 = detCold(_t19, _t20, _t21, _t22);
        double _t34 = detCold(_t18, _t19, _t23, _t21);
        double _t35 = detCold(_t20, _t18, _t22, _t23);
        return makeRotationLookAlong_rh_degenerate_sf59a41da_1_fma(epsilon, this.data, _t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(_t18, _t24, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_rh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t16 = _t8 * _t8 + (_t9 * _t9 + _t10 * _t10);
        double _t18, _t19, _t20, _t21, _t22, _t23, _t24;
        if (_t16 == 0.0) {
            _t18 = -1.0;
            _t19 = 0.0;
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 1.0;
            _t23 = 0.0;
            _t24 = 1.0;
        } else {
            _t18 = _t8;
            _t19 = _t9;
            _t20 = _t10;
            _t21 = upX * _t1;
            _t22 = upY * _t1;
            _t23 = upZ * _t1;
            _t24 = 1.0 / java.lang.Math.sqrt(_t16);
        }
        double _t27 = _t19 * _t24;
        double _t28 = _t18 * _t24;
        double _t29 = java.lang.Math.abs(_t27);
        double _t30 = java.lang.Math.abs(_t28);
        double _t33 = detCold(_t19, _t20, _t21, _t22);
        double _t34 = detCold(_t18, _t19, _t23, _t21);
        double _t35 = detCold(_t20, _t18, _t22, _t23);
        return makeRotationLookAlong_rh_degenerate_sf59a41da_1_mulAdd(epsilon, this.data, _t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, _t18 * _t24 + 1.0, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_rh_degenerate_sf59a41da_1_fma(double epsilon, double[] dd, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
        double _t48, _t49, _t50, _t52;
        if (_t46 <= epsilon * _t16 * java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t21, _t21, _t22 * _t22))) {
            if (_t29 > _t30) {
                _t48 = 0.0;
                _t49 = -_t26;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t26, _t26, _t43 * _t43));
            } else {
                _t48 = _t26;
                _t49 = 0.0;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t26, _t26, _t43 * _t43));
            }
        } else {
            _t48 = _t33;
            _t49 = _t35;
            _t50 = _t34;
            _t52 = 1.0 / java.lang.Math.sqrt(_t46);
        }
        double _t53 = _t52 * _t48;
        double _t54 = _t52 * _t49;
        double _t56 = _t52 * _t50;
        double _t73 = java.lang.Math.fma(_t54, _t26, _t56 * -_t27);
        return makeRotationLookAlong_rh_degenerate_sbd49e209_2_fma(dd, _t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), java.lang.Math.fma(_t53, _t27, _t54 * -_t28), java.lang.Math.fma(_t56, _t28, _t53 * -_t26), java.lang.Math.fma(_t20, -_t24, _t73), -_t26 - _t73, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t54, _t28, _t31))), java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t54, -_t28, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t18, _t24, 1.0)))));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_rh_degenerate_sf59a41da_1_mulAdd(double epsilon, double[] dd, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
        double _t48, _t49, _t50, _t52;
        if (_t46 <= epsilon * _t16 * (_t23 * _t23 + (_t21 * _t21 + _t22 * _t22))) {
            if (_t29 > _t30) {
                _t48 = 0.0;
                _t49 = -_t26;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(_t26 * _t26 + _t43 * _t43);
            } else {
                _t48 = _t26;
                _t49 = 0.0;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(_t26 * _t26 + _t43 * _t43);
            }
        } else {
            _t48 = _t33;
            _t49 = _t35;
            _t50 = _t34;
            _t52 = 1.0 / java.lang.Math.sqrt(_t46);
        }
        double _t53 = _t52 * _t48;
        double _t54 = _t52 * _t49;
        double _t56 = _t52 * _t50;
        double _t73 = _t54 * _t26 - _t56 * _t27;
        return makeRotationLookAlong_rh_degenerate_sbd49e209_2_mulAdd(dd, _t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t53 * _t27 - _t54 * _t28, _t56 * _t28 - _t53 * _t26, _t73 - _t20 * _t24, -_t26 - _t73, _t52 * _t49 + (_t54 * _t28 + _t31 - _t53 * _t27), _t53 * _t27 + (_t52 * _t49 + (1.0 - _t18 * _t24) - _t54 * _t28));
    }

    /**
     * Set this dual quaternion to a view rotation looking along {@code dir} from the origin.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within the angle whose squared sine is {@code epsilon}) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @param dir the direction to look along, i.e. the direction mapped to {@code -z}
     *        (right-handed) or {@code +z} (left-handed)
     * @param up the direction of "up"
     * @param epsilon the squared sine of the angle between {@code up} and the direction at or below
     *        which they count as parallel (a direction perpendicular to the view then takes the
     *        place of {@code up}); the overload without it uses {@code 2^-94}
     * @param handedness the handedness of the coordinate system to map into
     * @return this
     */
    @Mutated public DoubleDualQuat makeRotationLookAlong(Double3R dir, Double3R up, double epsilon, Handedness handedness) {
        if (COL_NARROW) return makeRotationLookAlong_narrow(dir, up, epsilon, handedness);
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_lh_fma(dir, up, epsilon) : makeRotationLookAlong_lh_mulAdd(dir, up, epsilon); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dir, up, epsilon) : makeRotationLookAlong_rh_mulAdd(dir, up, epsilon); }
        }
    }

    /**
     * Set this dual quaternion to a view rotation looking along ({@code dirX}, {@code dirY},
     * {@code dirZ}) from the origin.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within the angle whose squared sine is {@code epsilon}) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @param dirX the {@code x} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirY the {@code y} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirZ the {@code z} component of the vector {@code (dirX, dirY, dirZ)}
     * @param upX the {@code x} component of the vector {@code (upX, upY, upZ)}
     * @param upY the {@code y} component of the vector {@code (upX, upY, upZ)}
     * @param upZ the {@code z} component of the vector {@code (upX, upY, upZ)}
     * @param epsilon the squared sine of the angle between {@code up} and the direction at or below
     *        which they count as parallel (a direction perpendicular to the view then takes the
     *        place of {@code up}); the overload without it uses {@code 2^-94}
     * @param handedness the handedness of the coordinate system to map into
     * @return this
     */
    @Mutated public DoubleDualQuat makeRotationLookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, Handedness handedness) {
        if (COL_NARROW) return makeRotationLookAlong_narrow(dirX, dirY, dirZ, upX, upY, upZ, epsilon, handedness);
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_lh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon) : makeRotationLookAlong_lh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon) : makeRotationLookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon); }
        }
    }

    /**
     * Set this dual quaternion to a view rotation looking along {@code dir} from the origin.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within the angle whose squared sine is {@code epsilon}) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included.
     * <p>
     * Uses {@link Handedness#RIGHT_HANDED} for {@code handedness}.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @param dir the direction to look along, i.e. the direction mapped to {@code -z}
     *        (right-handed) or {@code +z} (left-handed)
     * @param up the direction of "up"
     * @param epsilon the squared sine of the angle between {@code up} and the direction at or below
     *        which they count as parallel (a direction perpendicular to the view then takes the
     *        place of {@code up}); the overload without it uses {@code 2^-94}
     * @return this
     */
    @Mutated public DoubleDualQuat makeRotationLookAlong(Double3R dir, Double3R up, double epsilon) {
        if (COL_NARROW) return makeRotationLookAlong_narrow(dir, up, epsilon);
        return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dir, up, epsilon) : makeRotationLookAlong_rh_mulAdd(dir, up, epsilon);
    }

    /**
     * Set this dual quaternion to a view rotation looking along ({@code dirX}, {@code dirY},
     * {@code dirZ}) from the origin.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within the angle whose squared sine is {@code epsilon}) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included.
     * <p>
     * Uses {@link Handedness#RIGHT_HANDED} for {@code handedness}.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @param dirX the {@code x} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirY the {@code y} component of the vector {@code (dirX, dirY, dirZ)}
     * @param dirZ the {@code z} component of the vector {@code (dirX, dirY, dirZ)}
     * @param upX the {@code x} component of the vector {@code (upX, upY, upZ)}
     * @param upY the {@code y} component of the vector {@code (upX, upY, upZ)}
     * @param upZ the {@code z} component of the vector {@code (upX, upY, upZ)}
     * @param epsilon the squared sine of the angle between {@code up} and the direction at or below
     *        which they count as parallel (a direction perpendicular to the view then takes the
     *        place of {@code up}); the overload without it uses {@code 2^-94}
     * @return this
     */
    @Mutated public DoubleDualQuat makeRotationLookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        if (COL_NARROW) return makeRotationLookAlong_narrow(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon) : makeRotationLookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
    }

    /**
     * Set this dual quaternion to a rotation of {@code angle} radians about the X axis.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return this
     */
    @Mutated public DoubleDualQuat makeRotationX(double angle) {
        if (COL_NARROW) return makeRotationX_narrow(angle);
        double[] dd = this.data;
        double _t0 = 0.5 * angle;
        dd[0] = Math.sinWithCos(_t0);
        dd[1] = 0.0;
        dd[2] = 0.0;
        dd[3] = Math.cosWithSin(_t0);
        VEC_2.intoArray(dd, 4);
        return this;
    }

    /**
     * Set this dual quaternion to a rotation of {@code angleX}, {@code angleY} and {@code angleZ}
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
    @Mutated public DoubleDualQuat makeRotationXYZ(double angleX, double angleY, double angleZ) {
        if (COL_NARROW) return makeRotationXYZ_narrow(angleX, angleY, angleZ);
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
        dd[0] = java.lang.Math.fma(_t9, _t5, _t10 * _t8);
        dd[1] = java.lang.Math.fma(_t10, _t5, _t9 * -_t8);
        dd[2] = java.lang.Math.fma(_t11, _t5, _t12 * _t8);
        dd[3] = java.lang.Math.fma(_t12, _t5, _t11 * -_t8);
        VEC_2.intoArray(dd, 4);
        return this;
    }

    /** {@code makeRotationXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat makeRotationXYZ_mulAdd(double angleX, double angleY, double angleZ) {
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
        dd[0] = _t9 * _t5 + _t10 * _t8;
        dd[1] = _t10 * _t5 - _t9 * _t8;
        dd[2] = _t11 * _t5 + _t12 * _t8;
        dd[3] = _t12 * _t5 - _t11 * _t8;
        VEC_2.intoArray(dd, 4);
        return this;
    }

    /**
     * Set this dual quaternion to a rotation of {@code angleX}, {@code angleZ} and {@code angleY}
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
    @Mutated public DoubleDualQuat makeRotationXZY(double angleX, double angleZ, double angleY) {
        if (COL_NARROW) return makeRotationXZY_narrow(angleX, angleZ, angleY);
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
        dd[0] = java.lang.Math.fma(_t9, _t5, -(_t10 * _t8));
        dd[1] = java.lang.Math.fma(_t11, _t8, -(_t12 * _t5));
        dd[2] = java.lang.Math.fma(_t9, _t8, _t10 * _t5);
        dd[3] = java.lang.Math.fma(_t12, _t8, _t11 * _t5);
        VEC_2.intoArray(dd, 4);
        return this;
    }

    /** {@code makeRotationXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat makeRotationXZY_mulAdd(double angleX, double angleZ, double angleY) {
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
        dd[0] = _t9 * _t5 - _t10 * _t8;
        dd[1] = _t11 * _t8 - _t12 * _t5;
        dd[2] = _t9 * _t8 + _t10 * _t5;
        dd[3] = _t12 * _t8 + _t11 * _t5;
        VEC_2.intoArray(dd, 4);
        return this;
    }

    /**
     * Set this dual quaternion to a rotation of {@code angle} radians about the Y axis.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return this
     */
    @Mutated public DoubleDualQuat makeRotationY(double angle) {
        if (COL_NARROW) return makeRotationY_narrow(angle);
        double[] dd = this.data;
        double _t0 = 0.5 * angle;
        dd[0] = 0.0;
        dd[1] = Math.sinWithCos(_t0);
        dd[2] = 0.0;
        dd[3] = Math.cosWithSin(_t0);
        VEC_2.intoArray(dd, 4);
        return this;
    }

    /**
     * Set this dual quaternion to a rotation of {@code angleY}, {@code angleX} and {@code angleZ}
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
    @Mutated public DoubleDualQuat makeRotationYXZ(double angleY, double angleX, double angleZ) {
        if (COL_NARROW) return makeRotationYXZ_narrow(angleY, angleX, angleZ);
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
        dd[0] = java.lang.Math.fma(_t9, _t5, _t10 * _t8);
        dd[1] = java.lang.Math.fma(_t10, _t5, -(_t9 * _t8));
        dd[2] = java.lang.Math.fma(_t11, _t8, -(_t12 * _t5));
        dd[3] = java.lang.Math.fma(_t12, _t8, _t11 * _t5);
        VEC_2.intoArray(dd, 4);
        return this;
    }

    /** {@code makeRotationYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat makeRotationYXZ_mulAdd(double angleY, double angleX, double angleZ) {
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
        dd[0] = _t9 * _t5 + _t10 * _t8;
        dd[1] = _t10 * _t5 - _t9 * _t8;
        dd[2] = _t11 * _t8 - _t12 * _t5;
        dd[3] = _t12 * _t8 + _t11 * _t5;
        VEC_2.intoArray(dd, 4);
        return this;
    }

    /**
     * Set this dual quaternion to a rotation of {@code angleY}, {@code angleZ} and {@code angleX}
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
    @Mutated public DoubleDualQuat makeRotationYZX(double angleY, double angleZ, double angleX) {
        if (COL_NARROW) return makeRotationYZX_narrow(angleY, angleZ, angleX);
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
        dd[0] = java.lang.Math.fma(_t9, _t5, _t10 * _t8);
        dd[1] = java.lang.Math.fma(_t11, _t5, _t12 * _t8);
        dd[2] = java.lang.Math.fma(_t12, _t5, _t11 * -_t8);
        dd[3] = java.lang.Math.fma(_t10, _t5, _t9 * -_t8);
        VEC_2.intoArray(dd, 4);
        return this;
    }

    /** {@code makeRotationYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat makeRotationYZX_mulAdd(double angleY, double angleZ, double angleX) {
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
        dd[0] = _t9 * _t5 + _t10 * _t8;
        dd[1] = _t11 * _t5 + _t12 * _t8;
        dd[2] = _t12 * _t5 - _t11 * _t8;
        dd[3] = _t10 * _t5 - _t9 * _t8;
        VEC_2.intoArray(dd, 4);
        return this;
    }

    /**
     * Set this dual quaternion to a rotation of {@code angle} radians about the Z axis.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return this
     */
    @Mutated public DoubleDualQuat makeRotationZ(double angle) {
        if (COL_NARROW) return makeRotationZ_narrow(angle);
        double[] dd = this.data;
        double _t0 = 0.5 * angle;
        dd[0] = 0.0;
        dd[1] = 0.0;
        dd[2] = Math.sinWithCos(_t0);
        dd[3] = Math.cosWithSin(_t0);
        VEC_2.intoArray(dd, 4);
        return this;
    }

    /**
     * Set this dual quaternion to a rotation of {@code angleZ}, {@code angleX} and {@code angleY}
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
    @Mutated public DoubleDualQuat makeRotationZXY(double angleZ, double angleX, double angleY) {
        if (COL_NARROW) return makeRotationZXY_narrow(angleZ, angleX, angleY);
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
        dd[0] = java.lang.Math.fma(_t9, _t5, _t10 * -_t8);
        dd[1] = java.lang.Math.fma(_t11, _t5, _t12 * _t8);
        dd[2] = java.lang.Math.fma(_t9, _t8, _t10 * _t5);
        dd[3] = java.lang.Math.fma(_t12, _t5, _t11 * -_t8);
        VEC_2.intoArray(dd, 4);
        return this;
    }

    /** {@code makeRotationZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat makeRotationZXY_mulAdd(double angleZ, double angleX, double angleY) {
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
        dd[0] = _t9 * _t5 - _t10 * _t8;
        dd[1] = _t11 * _t5 + _t12 * _t8;
        dd[2] = _t9 * _t8 + _t10 * _t5;
        dd[3] = _t12 * _t5 - _t11 * _t8;
        VEC_2.intoArray(dd, 4);
        return this;
    }

    /**
     * Set this dual quaternion to a rotation of {@code angleZ}, {@code angleY} and {@code angleX}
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
    @Mutated public DoubleDualQuat makeRotationZYX(double angleZ, double angleY, double angleX) {
        if (COL_NARROW) return makeRotationZYX_narrow(angleZ, angleY, angleX);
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
        dd[0] = java.lang.Math.fma(_t9, _t5, -(_t10 * _t8));
        dd[1] = java.lang.Math.fma(_t11, _t8, _t12 * _t5);
        dd[2] = java.lang.Math.fma(_t12, _t8, -(_t11 * _t5));
        dd[3] = java.lang.Math.fma(_t10, _t5, _t9 * _t8);
        VEC_2.intoArray(dd, 4);
        return this;
    }

    /** {@code makeRotationZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat makeRotationZYX_mulAdd(double angleZ, double angleY, double angleX) {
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
        dd[0] = _t9 * _t5 - _t10 * _t8;
        dd[1] = _t11 * _t8 + _t12 * _t5;
        dd[2] = _t12 * _t8 - _t11 * _t5;
        dd[3] = _t10 * _t5 + _t9 * _t8;
        VEC_2.intoArray(dd, 4);
        return this;
    }

    /**
     * Pre-multiply the rotation represented by the quaternion {@code rotation} onto this dual
     * quaternion and store the result in {@code dest}.
     * <p>
     * The result is {@code R * Q}, where {@code Q} is this dual quaternion and {@code R} is the
     * rotation. In {@code R * Q * v}, {@code R} acts last.
     * <p>
     * Valid input: {@code rotation} must have unit length.
     *
     * @param rotation the rotation
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat preRotate(DoubleQuatR rotation, @Mutated DoubleDualQuat dest) {
        double[] rotationData = ((DoubleQuatImpl) rotation).data;
        double rotationX = rotationData[0];
        double rotationY = rotationData[1];
        double rotationZ = rotationData[2];
        double rotationW = rotationData[3];
        if (org.joml2.internal.FmaSwitch.ON) return preRotate_fma(rotationX, rotationY, rotationZ, rotationW, dest);
        return preRotate_mulAdd(rotationX, rotationY, rotationZ, rotationW, dest);
    }

    /**
     * Pre-multiply the rotation represented by the quaternion ({@code rotationX},
     * {@code rotationY}, {@code rotationZ}, {@code rotationW}) onto this dual quaternion and store
     * the result in {@code dest}.
     * <p>
     * The result is {@code R * Q}, where {@code Q} is this dual quaternion and {@code R} is the
     * rotation. In {@code R * Q * v}, {@code R} acts last.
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
    public DoubleDualQuat preRotate(double rotationX, double rotationY, double rotationZ, double rotationW, @Mutated DoubleDualQuat dest) {
        if (org.joml2.internal.FmaSwitch.ON) return preRotate_fma(rotationX, rotationY, rotationZ, rotationW, dest);
        return preRotate_mulAdd(rotationX, rotationY, rotationZ, rotationW, dest);
    }

    /** {@code preRotate} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat preRotate_fma(double rotationX, double rotationY, double rotationZ, double rotationW, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = java.lang.Math.fma(rotationX, _rd3, rotationW * _rd0) + java.lang.Math.fma(rotationY, _rd2, -rotationZ * _rd1);
        dd[1] = java.lang.Math.fma(rotationY, _rd3, rotationZ * _rd0) + java.lang.Math.fma(rotationW, _rd1, -rotationX * _rd2);
        dd[2] = java.lang.Math.fma(rotationX, _rd1, rotationW * _rd2) + java.lang.Math.fma(rotationZ, _rd3, -rotationY * _rd0);
        dd[3] = java.lang.Math.fma(rotationW, _rd3, -rotationX * _rd0) - java.lang.Math.fma(rotationY, _rd1, rotationZ * _rd2);
        dd[4] = java.lang.Math.fma(rotationX, _rd7, rotationW * _rd4) + java.lang.Math.fma(rotationY, _rd6, -rotationZ * _rd5);
        dd[5] = java.lang.Math.fma(rotationY, _rd7, rotationZ * _rd4) + java.lang.Math.fma(rotationW, _rd5, -rotationX * _rd6);
        dd[6] = java.lang.Math.fma(rotationX, _rd5, rotationW * _rd6) + java.lang.Math.fma(rotationZ, _rd7, -rotationY * _rd4);
        dd[7] = java.lang.Math.fma(rotationW, _rd7, -rotationX * _rd4) - java.lang.Math.fma(rotationY, _rd5, rotationZ * _rd6);
        return dest;
    }

    /** {@code preRotate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat preRotate_mulAdd(double rotationX, double rotationY, double rotationZ, double rotationW, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = rotationX * _rd3 + rotationW * _rd0 + (rotationY * _rd2 - rotationZ * _rd1);
        dd[1] = rotationY * _rd3 + rotationZ * _rd0 + (rotationW * _rd1 - rotationX * _rd2);
        dd[2] = rotationX * _rd1 + rotationW * _rd2 + (rotationZ * _rd3 - rotationY * _rd0);
        dd[3] = rotationW * _rd3 - rotationX * _rd0 - (rotationY * _rd1 + rotationZ * _rd2);
        dd[4] = rotationX * _rd7 + rotationW * _rd4 + (rotationY * _rd6 - rotationZ * _rd5);
        dd[5] = rotationY * _rd7 + rotationZ * _rd4 + (rotationW * _rd5 - rotationX * _rd6);
        dd[6] = rotationX * _rd5 + rotationW * _rd6 + (rotationZ * _rd7 - rotationY * _rd4);
        dd[7] = rotationW * _rd7 - rotationX * _rd4 - (rotationY * _rd5 + rotationZ * _rd6);
        return dest;
    }

    /**
     * Apply the rotation represented by the quaternion {@code rotation} to this dual quaternion and
     * store the result in {@code dest}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this dual quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: {@code rotation} must have unit length.
     *
     * @param rotation the rotation to apply
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat rotate(DoubleQuatR rotation, @Mutated DoubleDualQuat dest) {
        double[] rotationData = ((DoubleQuatImpl) rotation).data;
        double rotationX = rotationData[0];
        double rotationY = rotationData[1];
        double rotationZ = rotationData[2];
        double rotationW = rotationData[3];
        if (org.joml2.internal.FmaSwitch.ON) return rotate_fma(rotationX, rotationY, rotationZ, rotationW, dest);
        return rotate_mulAdd(rotationX, rotationY, rotationZ, rotationW, dest);
    }

    /**
     * Apply the rotation represented by the quaternion ({@code rotationX}, {@code rotationY},
     * {@code rotationZ}, {@code rotationW}) to this dual quaternion and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this dual quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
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
    public DoubleDualQuat rotate(double rotationX, double rotationY, double rotationZ, double rotationW, @Mutated DoubleDualQuat dest) {
        if (org.joml2.internal.FmaSwitch.ON) return rotate_fma(rotationX, rotationY, rotationZ, rotationW, dest);
        return rotate_mulAdd(rotationX, rotationY, rotationZ, rotationW, dest);
    }

    /** {@code rotate} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotate_fma(double rotationX, double rotationY, double rotationZ, double rotationW, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = java.lang.Math.fma(rotationX, _rd3, rotationW * _rd0) + java.lang.Math.fma(rotationZ, _rd1, -rotationY * _rd2);
        dd[1] = java.lang.Math.fma(rotationX, _rd2, rotationW * _rd1) + java.lang.Math.fma(rotationY, _rd3, -rotationZ * _rd0);
        dd[2] = java.lang.Math.fma(rotationY, _rd0, rotationZ * _rd3) + java.lang.Math.fma(rotationW, _rd2, -rotationX * _rd1);
        dd[3] = java.lang.Math.fma(rotationW, _rd3, -rotationX * _rd0) - java.lang.Math.fma(rotationY, _rd1, rotationZ * _rd2);
        dd[4] = java.lang.Math.fma(rotationX, _rd7, rotationW * _rd4) + java.lang.Math.fma(rotationZ, _rd5, -rotationY * _rd6);
        dd[5] = java.lang.Math.fma(rotationX, _rd6, rotationW * _rd5) + java.lang.Math.fma(rotationY, _rd7, -rotationZ * _rd4);
        dd[6] = java.lang.Math.fma(rotationY, _rd4, rotationZ * _rd7) + java.lang.Math.fma(rotationW, _rd6, -rotationX * _rd5);
        dd[7] = java.lang.Math.fma(rotationW, _rd7, -rotationX * _rd4) - java.lang.Math.fma(rotationY, _rd5, rotationZ * _rd6);
        return dest;
    }

    /** {@code rotate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotate_mulAdd(double rotationX, double rotationY, double rotationZ, double rotationW, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = rotationX * _rd3 + rotationW * _rd0 + (rotationZ * _rd1 - rotationY * _rd2);
        dd[1] = rotationX * _rd2 + rotationW * _rd1 + (rotationY * _rd3 - rotationZ * _rd0);
        dd[2] = rotationY * _rd0 + rotationZ * _rd3 + (rotationW * _rd2 - rotationX * _rd1);
        dd[3] = rotationW * _rd3 - rotationX * _rd0 - (rotationY * _rd1 + rotationZ * _rd2);
        dd[4] = rotationX * _rd7 + rotationW * _rd4 + (rotationZ * _rd5 - rotationY * _rd6);
        dd[5] = rotationX * _rd6 + rotationW * _rd5 + (rotationY * _rd7 - rotationZ * _rd4);
        dd[6] = rotationY * _rd4 + rotationZ * _rd7 + (rotationW * _rd6 - rotationX * _rd5);
        dd[7] = rotationW * _rd7 - rotationX * _rd4 - (rotationY * _rd5 + rotationZ * _rd6);
        return dest;
    }

    /**
     * Apply a rotation of {@code angle} radians about the axis {@code axis} to this dual quaternion
     * and store the result in {@code dest}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this dual quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: {@code axis} must have unit length.
     *
     * @param angle the angle in radians
     * @param axis the rotation axis
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat rotateAxis(double angle, Double3R axis, @Mutated DoubleDualQuat dest) {
        double[] axisData = ((Double3Impl) axis).data;
        double axisX = axisData[0];
        double axisY = axisData[1];
        double axisZ = axisData[2];
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return rotateX(axisX * angle, dest);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return rotateY(axisY * angle, dest);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return rotateZ(axisZ * angle, dest);
        if (!org.joml2.internal.FmaSwitch.ON) return rotateAxis_mulAdd(angle, axisX, axisY, axisZ, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = java.lang.Math.fma(_rd0, _t1, java.lang.Math.fma(axisX, _rd3, java.lang.Math.fma(axisZ, _rd1, -axisY * _rd2)) * _t2);
        return rotateAxis_s52c225a2_1_fma(axisX, axisY, axisZ, dest, dd, _t1, _t2, _rd0, _rd1, _rd2, _rd3, _rd4, _rd5, _rd6, _rd7);
    }

    /**
     * Apply a rotation of {@code angle} radians about the axis ({@code axisX}, {@code axisY},
     * {@code axisZ}) to this dual quaternion and store the result in {@code dest}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this dual quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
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
    public DoubleDualQuat rotateAxis(double angle, double axisX, double axisY, double axisZ, @Mutated DoubleDualQuat dest) {
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return rotateX(axisX * angle, dest);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return rotateY(axisY * angle, dest);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return rotateZ(axisZ * angle, dest);
        if (!org.joml2.internal.FmaSwitch.ON) return rotateAxis_mulAdd(angle, axisX, axisY, axisZ, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = java.lang.Math.fma(_rd0, _t1, java.lang.Math.fma(axisX, _rd3, java.lang.Math.fma(axisZ, _rd1, -axisY * _rd2)) * _t2);
        return rotateAxis_s52c225a2_1_fma(axisX, axisY, axisZ, dest, dd, _t1, _t2, _rd0, _rd1, _rd2, _rd3, _rd4, _rd5, _rd6, _rd7);
    }

    /** {@code rotateAxis} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateAxis_mulAdd(double angle, double axisX, double axisY, double axisZ, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = _rd0 * _t1 + (axisX * _rd3 + (axisZ * _rd1 - axisY * _rd2)) * _t2;
        dd[1] = _rd1 * _t1 + (axisY * _rd3 + (axisX * _rd2 - axisZ * _rd0)) * _t2;
        dd[2] = _rd2 * _t1 + (axisZ * _rd3 + (axisY * _rd0 - axisX * _rd1)) * _t2;
        dd[3] = _rd3 * _t1 - (axisZ * _rd2 + (axisX * _rd0 + axisY * _rd1)) * _t2;
        dd[4] = _rd4 * _t1 + (axisX * _rd7 + (axisZ * _rd5 - axisY * _rd6)) * _t2;
        dd[5] = _rd5 * _t1 + (axisY * _rd7 + (axisX * _rd6 - axisZ * _rd4)) * _t2;
        dd[6] = _rd6 * _t1 + (axisZ * _rd7 + (axisY * _rd4 - axisX * _rd5)) * _t2;
        dd[7] = _rd7 * _t1 - (axisZ * _rd6 + (axisX * _rd4 + axisY * _rd5)) * _t2;
        return dest;
    }

    /** Piece 2 of {@code rotateAxis}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat rotateAxis_s52c225a2_1_fma(double axisX, double axisY, double axisZ, DoubleDualQuat dest, double[] dd, double _t1, double _t2, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5, double _rd6, double _rd7) {
        dd[1] = java.lang.Math.fma(_rd1, _t1, java.lang.Math.fma(axisY, _rd3, java.lang.Math.fma(axisX, _rd2, -axisZ * _rd0)) * _t2);
        dd[2] = java.lang.Math.fma(_rd2, _t1, java.lang.Math.fma(axisZ, _rd3, java.lang.Math.fma(axisY, _rd0, -axisX * _rd1)) * _t2);
        dd[3] = java.lang.Math.fma(_rd3, _t1, -java.lang.Math.fma(axisZ, _rd2, java.lang.Math.fma(axisX, _rd0, axisY * _rd1)) * _t2);
        dd[4] = java.lang.Math.fma(_rd4, _t1, java.lang.Math.fma(axisX, _rd7, java.lang.Math.fma(axisZ, _rd5, -axisY * _rd6)) * _t2);
        dd[5] = java.lang.Math.fma(_rd5, _t1, java.lang.Math.fma(axisY, _rd7, java.lang.Math.fma(axisX, _rd6, -axisZ * _rd4)) * _t2);
        dd[6] = java.lang.Math.fma(_rd6, _t1, java.lang.Math.fma(axisZ, _rd7, java.lang.Math.fma(axisY, _rd4, -axisX * _rd5)) * _t2);
        dd[7] = java.lang.Math.fma(_rd7, _t1, -java.lang.Math.fma(axisZ, _rd6, java.lang.Math.fma(axisX, _rd4, axisY * _rd5)) * _t2);
        return dest;
    }

    /**
     * Apply a rotation of {@code angle} radians about the X axis to this dual quaternion and store
     * the result in {@code dest}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this dual quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat rotateX(double angle, @Mutated DoubleDualQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateX_mulAdd(angle, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = java.lang.Math.fma(_rd0, _t1, _rd3 * _t2);
        dd[1] = java.lang.Math.fma(_rd1, _t1, _rd2 * _t2);
        dd[2] = java.lang.Math.fma(_rd2, _t1, -(_rd1 * _t2));
        dd[3] = java.lang.Math.fma(_rd3, _t1, -(_rd0 * _t2));
        dd[4] = java.lang.Math.fma(_rd4, _t1, _rd7 * _t2);
        dd[5] = java.lang.Math.fma(_rd5, _t1, _rd6 * _t2);
        dd[6] = java.lang.Math.fma(_rd6, _t1, -(_rd5 * _t2));
        dd[7] = java.lang.Math.fma(_rd7, _t1, -(_rd4 * _t2));
        return dest;
    }

    /** {@code rotateX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateX_mulAdd(double angle, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = _rd0 * _t1 + _rd3 * _t2;
        dd[1] = _rd1 * _t1 + _rd2 * _t2;
        dd[2] = _rd2 * _t1 - _rd1 * _t2;
        dd[3] = _rd3 * _t1 - _rd0 * _t2;
        dd[4] = _rd4 * _t1 + _rd7 * _t2;
        dd[5] = _rd5 * _t1 + _rd6 * _t2;
        dd[6] = _rd6 * _t1 - _rd5 * _t2;
        dd[7] = _rd7 * _t1 - _rd4 * _t2;
        return dest;
    }

    /**
     * Apply a rotation of {@code angleX}, {@code angleY} and {@code angleZ} radians about the X, Y
     * and Z axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rx * Ry * Rz}, so a vector is rotated about the fixed Z axis first,
     * then Y, then X), to this dual quaternion and store the result in {@code dest}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this dual quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat rotateXYZ(double angleX, double angleY, double angleZ, @Mutated DoubleDualQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateXYZ_mulAdd(angleX, angleY, angleZ, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleY;
        double _t2 = 0.5 * angleZ;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.cosWithSin(_t1);
        double _t5 = Math.cosWithSin(_t2);
        double _t6 = Math.sinWithCos(_t0);
        double _t7 = Math.sinWithCos(_t1);
        double _t8 = Math.sinWithCos(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t6 * _t4;
        double _t12 = _t7 * _t3;
        double _t19 = java.lang.Math.fma(_t11, _t5, _t12 * _t8);
        double _t20 = java.lang.Math.fma(_t10, _t5, _t9 * _t8);
        double _t21 = java.lang.Math.fma(_t9, _t5, _t10 * -_t8);
        double _t22 = java.lang.Math.fma(_t12, _t5, _t11 * -_t8);
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = java.lang.Math.fma(_rd0, _t21, _rd3 * _t19) + java.lang.Math.fma(_rd1, _t20, -(_rd2 * _t22));
        return rotateXYZ_sf95923e6_1_fma(dest, dd, _t19, _t20, _t21, _t22, _rd0, _rd1, _rd2, _rd3, _rd4, _rd5, _rd6, _rd7);
    }

    /** {@code rotateXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateXYZ_mulAdd(double angleX, double angleY, double angleZ, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleY;
        double _t2 = 0.5 * angleZ;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.cosWithSin(_t1);
        double _t5 = Math.cosWithSin(_t2);
        double _t6 = Math.sinWithCos(_t0);
        double _t7 = Math.sinWithCos(_t1);
        double _t8 = Math.sinWithCos(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t6 * _t4;
        double _t12 = _t7 * _t3;
        double _t19 = _t11 * _t5 + _t12 * _t8;
        double _t20 = _t10 * _t5 + _t9 * _t8;
        double _t21 = _t9 * _t5 - _t10 * _t8;
        double _t22 = _t12 * _t5 - _t11 * _t8;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = _rd0 * _t21 + _rd3 * _t19 + (_rd1 * _t20 - _rd2 * _t22);
        return rotateXYZ_sf95923e6_1_mulAdd(dest, dd, _t19, _t20, _t21, _t22, _rd0, _rd1, _rd2, _rd3, _rd4, _rd5, _rd6, _rd7);
    }

    /** Piece 2 of {@code rotateXYZ}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat rotateXYZ_sf95923e6_1_fma(DoubleDualQuat dest, double[] dd, double _t19, double _t20, double _t21, double _t22, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5, double _rd6, double _rd7) {
        dd[1] = java.lang.Math.fma(_rd1, _t21, _rd2 * _t19) + java.lang.Math.fma(_rd3, _t22, -_rd0 * _t20);
        dd[2] = java.lang.Math.fma(_rd0, _t22, _rd3 * _t20) + java.lang.Math.fma(_rd2, _t21, -(_rd1 * _t19));
        dd[3] = java.lang.Math.fma(_rd3, _t21, -_rd0 * _t19) - java.lang.Math.fma(_rd1, _t22, _rd2 * _t20);
        dd[4] = java.lang.Math.fma(_rd4, _t21, _rd7 * _t19) + java.lang.Math.fma(_rd5, _t20, -(_rd6 * _t22));
        dd[5] = java.lang.Math.fma(_rd5, _t21, _rd6 * _t19) + java.lang.Math.fma(_rd7, _t22, -_rd4 * _t20);
        dd[6] = java.lang.Math.fma(_rd4, _t22, _rd7 * _t20) + java.lang.Math.fma(_rd6, _t21, -(_rd5 * _t19));
        dd[7] = java.lang.Math.fma(_rd7, _t21, -_rd4 * _t19) - java.lang.Math.fma(_rd5, _t22, _rd6 * _t20);
        return dest;
    }

    /** Piece 2 of {@code rotateXYZ}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat rotateXYZ_sf95923e6_1_mulAdd(DoubleDualQuat dest, double[] dd, double _t19, double _t20, double _t21, double _t22, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5, double _rd6, double _rd7) {
        dd[1] = _rd1 * _t21 + _rd2 * _t19 + (_rd3 * _t22 - _rd0 * _t20);
        dd[2] = _rd0 * _t22 + _rd3 * _t20 + (_rd2 * _t21 - _rd1 * _t19);
        dd[3] = _rd3 * _t21 - _rd0 * _t19 - (_rd1 * _t22 + _rd2 * _t20);
        dd[4] = _rd4 * _t21 + _rd7 * _t19 + (_rd5 * _t20 - _rd6 * _t22);
        dd[5] = _rd5 * _t21 + _rd6 * _t19 + (_rd7 * _t22 - _rd4 * _t20);
        dd[6] = _rd4 * _t22 + _rd7 * _t20 + (_rd6 * _t21 - _rd5 * _t19);
        dd[7] = _rd7 * _t21 - _rd4 * _t19 - (_rd5 * _t22 + _rd6 * _t20);
        return dest;
    }

    /**
     * Apply a rotation of {@code angleX}, {@code angleZ} and {@code angleY} radians about the X, Z
     * and Y axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rx * Rz * Ry}, so a vector is rotated about the fixed Y axis first,
     * then Z, then X), to this dual quaternion and store the result in {@code dest}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this dual quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat rotateXZY(double angleX, double angleZ, double angleY, @Mutated DoubleDualQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateXZY_mulAdd(angleX, angleZ, angleY, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleY;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.sinWithCos(_t1);
        double _t5 = Math.sinWithCos(_t2);
        double _t6 = Math.cosWithSin(_t0);
        double _t7 = Math.cosWithSin(_t1);
        double _t8 = Math.cosWithSin(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t3 * _t7;
        double _t12 = _t4 * _t6;
        double _t19 = java.lang.Math.fma(_t9, _t5, _t10 * _t8);
        double _t20 = java.lang.Math.fma(_t11, _t5, _t12 * _t8);
        double _t21 = java.lang.Math.fma(_t11, _t8, -(_t12 * _t5));
        double _t22 = java.lang.Math.fma(_t10, _t5, -(_t9 * _t8));
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = java.lang.Math.fma(_rd0, _t19, _rd3 * _t21) + java.lang.Math.fma(_rd1, _t20, -(_rd2 * _t22));
        return rotateXZY_s82778362_1_fma(dest, dd, _t19, _t20, _t21, _t22, _rd0, _rd1, _rd2, _rd3, _rd4, _rd5, _rd6, _rd7);
    }

    /** {@code rotateXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateXZY_mulAdd(double angleX, double angleZ, double angleY, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleY;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.sinWithCos(_t1);
        double _t5 = Math.sinWithCos(_t2);
        double _t6 = Math.cosWithSin(_t0);
        double _t7 = Math.cosWithSin(_t1);
        double _t8 = Math.cosWithSin(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t3 * _t7;
        double _t12 = _t4 * _t6;
        double _t19 = _t9 * _t5 + _t10 * _t8;
        double _t20 = _t11 * _t5 + _t12 * _t8;
        double _t21 = _t11 * _t8 - _t12 * _t5;
        double _t22 = _t10 * _t5 - _t9 * _t8;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = _rd0 * _t19 + _rd3 * _t21 + (_rd1 * _t20 - _rd2 * _t22);
        return rotateXZY_s82778362_1_mulAdd(dest, dd, _t19, _t20, _t21, _t22, _rd0, _rd1, _rd2, _rd3, _rd4, _rd5, _rd6, _rd7);
    }

    /** Piece 2 of {@code rotateXZY}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat rotateXZY_s82778362_1_fma(DoubleDualQuat dest, double[] dd, double _t19, double _t20, double _t21, double _t22, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5, double _rd6, double _rd7) {
        dd[1] = java.lang.Math.fma(_rd1, _t19, _rd2 * _t21) + java.lang.Math.fma(_rd3, _t22, -_rd0 * _t20);
        dd[2] = java.lang.Math.fma(_rd0, _t22, _rd3 * _t20) + java.lang.Math.fma(_rd2, _t19, -(_rd1 * _t21));
        dd[3] = java.lang.Math.fma(_rd3, _t19, -_rd0 * _t21) - java.lang.Math.fma(_rd1, _t22, _rd2 * _t20);
        dd[4] = java.lang.Math.fma(_rd4, _t19, _rd7 * _t21) + java.lang.Math.fma(_rd5, _t20, -(_rd6 * _t22));
        dd[5] = java.lang.Math.fma(_rd5, _t19, _rd6 * _t21) + java.lang.Math.fma(_rd7, _t22, -_rd4 * _t20);
        dd[6] = java.lang.Math.fma(_rd4, _t22, _rd7 * _t20) + java.lang.Math.fma(_rd6, _t19, -(_rd5 * _t21));
        dd[7] = java.lang.Math.fma(_rd7, _t19, -_rd4 * _t21) - java.lang.Math.fma(_rd5, _t22, _rd6 * _t20);
        return dest;
    }

    /** Piece 2 of {@code rotateXZY}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat rotateXZY_s82778362_1_mulAdd(DoubleDualQuat dest, double[] dd, double _t19, double _t20, double _t21, double _t22, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5, double _rd6, double _rd7) {
        dd[1] = _rd1 * _t19 + _rd2 * _t21 + (_rd3 * _t22 - _rd0 * _t20);
        dd[2] = _rd0 * _t22 + _rd3 * _t20 + (_rd2 * _t19 - _rd1 * _t21);
        dd[3] = _rd3 * _t19 - _rd0 * _t21 - (_rd1 * _t22 + _rd2 * _t20);
        dd[4] = _rd4 * _t19 + _rd7 * _t21 + (_rd5 * _t20 - _rd6 * _t22);
        dd[5] = _rd5 * _t19 + _rd6 * _t21 + (_rd7 * _t22 - _rd4 * _t20);
        dd[6] = _rd4 * _t22 + _rd7 * _t20 + (_rd6 * _t19 - _rd5 * _t21);
        dd[7] = _rd7 * _t19 - _rd4 * _t21 - (_rd5 * _t22 + _rd6 * _t20);
        return dest;
    }

    /**
     * Apply a rotation of {@code angle} radians about the Y axis to this dual quaternion and store
     * the result in {@code dest}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this dual quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat rotateY(double angle, @Mutated DoubleDualQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateY_mulAdd(angle, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = java.lang.Math.fma(_rd0, _t1, -(_rd2 * _t2));
        dd[1] = java.lang.Math.fma(_rd1, _t1, _rd3 * _t2);
        dd[2] = java.lang.Math.fma(_rd0, _t2, _rd2 * _t1);
        dd[3] = java.lang.Math.fma(_rd3, _t1, -(_rd1 * _t2));
        dd[4] = java.lang.Math.fma(_rd4, _t1, -(_rd6 * _t2));
        dd[5] = java.lang.Math.fma(_rd5, _t1, _rd7 * _t2);
        dd[6] = java.lang.Math.fma(_rd4, _t2, _rd6 * _t1);
        dd[7] = java.lang.Math.fma(_rd7, _t1, -(_rd5 * _t2));
        return dest;
    }

    /** {@code rotateY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateY_mulAdd(double angle, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = _rd0 * _t1 - _rd2 * _t2;
        dd[1] = _rd1 * _t1 + _rd3 * _t2;
        dd[2] = _rd0 * _t2 + _rd2 * _t1;
        dd[3] = _rd3 * _t1 - _rd1 * _t2;
        dd[4] = _rd4 * _t1 - _rd6 * _t2;
        dd[5] = _rd5 * _t1 + _rd7 * _t2;
        dd[6] = _rd4 * _t2 + _rd6 * _t1;
        dd[7] = _rd7 * _t1 - _rd5 * _t2;
        return dest;
    }

    /**
     * Apply a rotation of {@code angleY}, {@code angleX} and {@code angleZ} radians about the Y, X
     * and Z axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Ry * Rx * Rz}, so a vector is rotated about the fixed Z axis first,
     * then X, then Y), to this dual quaternion and store the result in {@code dest}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this dual quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat rotateYXZ(double angleY, double angleX, double angleZ, @Mutated DoubleDualQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateYXZ_mulAdd(angleY, angleX, angleZ, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleY;
        double _t2 = 0.5 * angleZ;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.sinWithCos(_t1);
        double _t5 = Math.sinWithCos(_t2);
        double _t6 = Math.cosWithSin(_t0);
        double _t7 = Math.cosWithSin(_t1);
        double _t8 = Math.cosWithSin(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t3 * _t7;
        double _t12 = _t4 * _t6;
        double _t19 = java.lang.Math.fma(_t9, _t5, _t10 * _t8);
        double _t20 = java.lang.Math.fma(_t11, _t8, _t12 * _t5);
        double _t21 = java.lang.Math.fma(_t10, _t5, -(_t9 * _t8));
        double _t22 = java.lang.Math.fma(_t12, _t8, -(_t11 * _t5));
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = java.lang.Math.fma(_rd0, _t19, _rd3 * _t20) + java.lang.Math.fma(_rd1, _t21, -(_rd2 * _t22));
        return rotateYXZ_se2acb55a_1_fma(dest, dd, _t19, _t20, _t21, _t22, _rd0, _rd1, _rd2, _rd3, _rd4, _rd5, _rd6, _rd7);
    }

    /** {@code rotateYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateYXZ_mulAdd(double angleY, double angleX, double angleZ, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleY;
        double _t2 = 0.5 * angleZ;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.sinWithCos(_t1);
        double _t5 = Math.sinWithCos(_t2);
        double _t6 = Math.cosWithSin(_t0);
        double _t7 = Math.cosWithSin(_t1);
        double _t8 = Math.cosWithSin(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t3 * _t7;
        double _t12 = _t4 * _t6;
        double _t19 = _t9 * _t5 + _t10 * _t8;
        double _t20 = _t11 * _t8 + _t12 * _t5;
        double _t21 = _t10 * _t5 - _t9 * _t8;
        double _t22 = _t12 * _t8 - _t11 * _t5;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = _rd0 * _t19 + _rd3 * _t20 + (_rd1 * _t21 - _rd2 * _t22);
        return rotateYXZ_se2acb55a_1_mulAdd(dest, dd, _t19, _t20, _t21, _t22, _rd0, _rd1, _rd2, _rd3, _rd4, _rd5, _rd6, _rd7);
    }

    /** Piece 2 of {@code rotateYXZ}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat rotateYXZ_se2acb55a_1_fma(DoubleDualQuat dest, double[] dd, double _t19, double _t20, double _t21, double _t22, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5, double _rd6, double _rd7) {
        dd[1] = java.lang.Math.fma(_rd1, _t19, _rd2 * _t20) + java.lang.Math.fma(_rd3, _t22, -_rd0 * _t21);
        dd[2] = java.lang.Math.fma(_rd0, _t22, _rd3 * _t21) + java.lang.Math.fma(_rd2, _t19, -(_rd1 * _t20));
        dd[3] = java.lang.Math.fma(_rd3, _t19, -_rd0 * _t20) - java.lang.Math.fma(_rd1, _t22, _rd2 * _t21);
        dd[4] = java.lang.Math.fma(_rd4, _t19, _rd7 * _t20) + java.lang.Math.fma(_rd5, _t21, -(_rd6 * _t22));
        dd[5] = java.lang.Math.fma(_rd5, _t19, _rd6 * _t20) + java.lang.Math.fma(_rd7, _t22, -_rd4 * _t21);
        dd[6] = java.lang.Math.fma(_rd4, _t22, _rd7 * _t21) + java.lang.Math.fma(_rd6, _t19, -(_rd5 * _t20));
        dd[7] = java.lang.Math.fma(_rd7, _t19, -_rd4 * _t20) - java.lang.Math.fma(_rd5, _t22, _rd6 * _t21);
        return dest;
    }

    /** Piece 2 of {@code rotateYXZ}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat rotateYXZ_se2acb55a_1_mulAdd(DoubleDualQuat dest, double[] dd, double _t19, double _t20, double _t21, double _t22, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5, double _rd6, double _rd7) {
        dd[1] = _rd1 * _t19 + _rd2 * _t20 + (_rd3 * _t22 - _rd0 * _t21);
        dd[2] = _rd0 * _t22 + _rd3 * _t21 + (_rd2 * _t19 - _rd1 * _t20);
        dd[3] = _rd3 * _t19 - _rd0 * _t20 - (_rd1 * _t22 + _rd2 * _t21);
        dd[4] = _rd4 * _t19 + _rd7 * _t20 + (_rd5 * _t21 - _rd6 * _t22);
        dd[5] = _rd5 * _t19 + _rd6 * _t20 + (_rd7 * _t22 - _rd4 * _t21);
        dd[6] = _rd4 * _t22 + _rd7 * _t21 + (_rd6 * _t19 - _rd5 * _t20);
        dd[7] = _rd7 * _t19 - _rd4 * _t20 - (_rd5 * _t22 + _rd6 * _t21);
        return dest;
    }

    /**
     * Apply a rotation of {@code angleY}, {@code angleZ} and {@code angleX} radians about the Y, Z
     * and X axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Ry * Rz * Rx}, so a vector is rotated about the fixed X axis first,
     * then Z, then Y), to this dual quaternion and store the result in {@code dest}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this dual quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleX the angle in radians to rotate about the X axis
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat rotateYZX(double angleY, double angleZ, double angleX, @Mutated DoubleDualQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateYZX_mulAdd(angleY, angleZ, angleX, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * angleY;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleX;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.cosWithSin(_t1);
        double _t5 = Math.cosWithSin(_t2);
        double _t6 = Math.sinWithCos(_t0);
        double _t7 = Math.sinWithCos(_t1);
        double _t8 = Math.sinWithCos(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t7 * _t3;
        double _t12 = _t6 * _t4;
        double _t19 = java.lang.Math.fma(_t10, _t5, _t9 * _t8);
        double _t20 = java.lang.Math.fma(_t12, _t5, _t11 * _t8);
        double _t21 = java.lang.Math.fma(_t9, _t5, _t10 * -_t8);
        double _t22 = java.lang.Math.fma(_t11, _t5, _t12 * -_t8);
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = java.lang.Math.fma(_rd0, _t21, _rd3 * _t19) + java.lang.Math.fma(_rd1, _t22, -(_rd2 * _t20));
        return rotateYZX_s483bd26a_1_fma(dest, dd, _t19, _t20, _t21, _t22, _rd0, _rd1, _rd2, _rd3, _rd4, _rd5, _rd6, _rd7);
    }

    /** {@code rotateYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateYZX_mulAdd(double angleY, double angleZ, double angleX, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * angleY;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleX;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.cosWithSin(_t1);
        double _t5 = Math.cosWithSin(_t2);
        double _t6 = Math.sinWithCos(_t0);
        double _t7 = Math.sinWithCos(_t1);
        double _t8 = Math.sinWithCos(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t7 * _t3;
        double _t12 = _t6 * _t4;
        double _t19 = _t10 * _t5 + _t9 * _t8;
        double _t20 = _t12 * _t5 + _t11 * _t8;
        double _t21 = _t9 * _t5 - _t10 * _t8;
        double _t22 = _t11 * _t5 - _t12 * _t8;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = _rd0 * _t21 + _rd3 * _t19 + (_rd1 * _t22 - _rd2 * _t20);
        return rotateYZX_s483bd26a_1_mulAdd(dest, dd, _t19, _t20, _t21, _t22, _rd0, _rd1, _rd2, _rd3, _rd4, _rd5, _rd6, _rd7);
    }

    /** Piece 2 of {@code rotateYZX}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat rotateYZX_s483bd26a_1_fma(DoubleDualQuat dest, double[] dd, double _t19, double _t20, double _t21, double _t22, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5, double _rd6, double _rd7) {
        dd[1] = java.lang.Math.fma(_rd1, _t21, _rd2 * _t19) + java.lang.Math.fma(_rd3, _t20, -_rd0 * _t22);
        dd[2] = java.lang.Math.fma(_rd0, _t20, _rd3 * _t22) + java.lang.Math.fma(_rd2, _t21, -(_rd1 * _t19));
        dd[3] = java.lang.Math.fma(_rd3, _t21, -_rd0 * _t19) - java.lang.Math.fma(_rd1, _t20, _rd2 * _t22);
        dd[4] = java.lang.Math.fma(_rd4, _t21, _rd7 * _t19) + java.lang.Math.fma(_rd5, _t22, -(_rd6 * _t20));
        dd[5] = java.lang.Math.fma(_rd5, _t21, _rd6 * _t19) + java.lang.Math.fma(_rd7, _t20, -_rd4 * _t22);
        dd[6] = java.lang.Math.fma(_rd4, _t20, _rd7 * _t22) + java.lang.Math.fma(_rd6, _t21, -(_rd5 * _t19));
        dd[7] = java.lang.Math.fma(_rd7, _t21, -_rd4 * _t19) - java.lang.Math.fma(_rd5, _t20, _rd6 * _t22);
        return dest;
    }

    /** Piece 2 of {@code rotateYZX}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat rotateYZX_s483bd26a_1_mulAdd(DoubleDualQuat dest, double[] dd, double _t19, double _t20, double _t21, double _t22, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5, double _rd6, double _rd7) {
        dd[1] = _rd1 * _t21 + _rd2 * _t19 + (_rd3 * _t20 - _rd0 * _t22);
        dd[2] = _rd0 * _t20 + _rd3 * _t22 + (_rd2 * _t21 - _rd1 * _t19);
        dd[3] = _rd3 * _t21 - _rd0 * _t19 - (_rd1 * _t20 + _rd2 * _t22);
        dd[4] = _rd4 * _t21 + _rd7 * _t19 + (_rd5 * _t22 - _rd6 * _t20);
        dd[5] = _rd5 * _t21 + _rd6 * _t19 + (_rd7 * _t20 - _rd4 * _t22);
        dd[6] = _rd4 * _t20 + _rd7 * _t22 + (_rd6 * _t21 - _rd5 * _t19);
        dd[7] = _rd7 * _t21 - _rd4 * _t19 - (_rd5 * _t20 + _rd6 * _t22);
        return dest;
    }

    /**
     * Apply a rotation of {@code angle} radians about the Z axis to this dual quaternion and store
     * the result in {@code dest}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this dual quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat rotateZ(double angle, @Mutated DoubleDualQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateZ_mulAdd(angle, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = java.lang.Math.fma(_rd0, _t1, _rd1 * _t2);
        dd[1] = java.lang.Math.fma(_rd1, _t1, -(_rd0 * _t2));
        dd[2] = java.lang.Math.fma(_rd2, _t1, _rd3 * _t2);
        dd[3] = java.lang.Math.fma(_rd3, _t1, -(_rd2 * _t2));
        dd[4] = java.lang.Math.fma(_rd4, _t1, _rd5 * _t2);
        dd[5] = java.lang.Math.fma(_rd5, _t1, -(_rd4 * _t2));
        dd[6] = java.lang.Math.fma(_rd6, _t1, _rd7 * _t2);
        dd[7] = java.lang.Math.fma(_rd7, _t1, -(_rd6 * _t2));
        return dest;
    }

    /** {@code rotateZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateZ_mulAdd(double angle, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = _rd0 * _t1 + _rd1 * _t2;
        dd[1] = _rd1 * _t1 - _rd0 * _t2;
        dd[2] = _rd2 * _t1 + _rd3 * _t2;
        dd[3] = _rd3 * _t1 - _rd2 * _t2;
        dd[4] = _rd4 * _t1 + _rd5 * _t2;
        dd[5] = _rd5 * _t1 - _rd4 * _t2;
        dd[6] = _rd6 * _t1 + _rd7 * _t2;
        dd[7] = _rd7 * _t1 - _rd6 * _t2;
        return dest;
    }

    /**
     * Apply a rotation of {@code angleZ}, {@code angleX} and {@code angleY} radians about the Z, X
     * and Y axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rz * Rx * Ry}, so a vector is rotated about the fixed Y axis first,
     * then X, then Z), to this dual quaternion and store the result in {@code dest}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this dual quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat rotateZXY(double angleZ, double angleX, double angleY, @Mutated DoubleDualQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateZXY_mulAdd(angleZ, angleX, angleY, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleY;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.cosWithSin(_t1);
        double _t5 = Math.cosWithSin(_t2);
        double _t6 = Math.sinWithCos(_t0);
        double _t7 = Math.sinWithCos(_t1);
        double _t8 = Math.sinWithCos(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t6 * _t4;
        double _t12 = _t7 * _t3;
        double _t19 = java.lang.Math.fma(_t11, _t8, _t12 * _t5);
        double _t20 = java.lang.Math.fma(_t10, _t5, _t9 * _t8);
        double _t21 = java.lang.Math.fma(_t9, _t5, _t10 * -_t8);
        double _t22 = java.lang.Math.fma(_t11, _t5, _t12 * -_t8);
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = java.lang.Math.fma(_rd0, _t21, _rd3 * _t22) + java.lang.Math.fma(_rd1, _t19, -(_rd2 * _t20));
        return rotateZXY_s3ffbc50a_1_fma(dest, dd, _t19, _t20, _t21, _t22, _rd0, _rd1, _rd2, _rd3, _rd4, _rd5, _rd6, _rd7);
    }

    /** {@code rotateZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateZXY_mulAdd(double angleZ, double angleX, double angleY, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleY;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.cosWithSin(_t1);
        double _t5 = Math.cosWithSin(_t2);
        double _t6 = Math.sinWithCos(_t0);
        double _t7 = Math.sinWithCos(_t1);
        double _t8 = Math.sinWithCos(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t6 * _t4;
        double _t12 = _t7 * _t3;
        double _t19 = _t11 * _t8 + _t12 * _t5;
        double _t20 = _t10 * _t5 + _t9 * _t8;
        double _t21 = _t9 * _t5 - _t10 * _t8;
        double _t22 = _t11 * _t5 - _t12 * _t8;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = _rd0 * _t21 + _rd3 * _t22 + (_rd1 * _t19 - _rd2 * _t20);
        return rotateZXY_s3ffbc50a_1_mulAdd(dest, dd, _t19, _t20, _t21, _t22, _rd0, _rd1, _rd2, _rd3, _rd4, _rd5, _rd6, _rd7);
    }

    /** Piece 2 of {@code rotateZXY}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat rotateZXY_s3ffbc50a_1_fma(DoubleDualQuat dest, double[] dd, double _t19, double _t20, double _t21, double _t22, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5, double _rd6, double _rd7) {
        dd[1] = java.lang.Math.fma(_rd1, _t21, _rd2 * _t22) + java.lang.Math.fma(_rd3, _t20, -_rd0 * _t19);
        dd[2] = java.lang.Math.fma(_rd0, _t20, _rd3 * _t19) + java.lang.Math.fma(_rd2, _t21, -(_rd1 * _t22));
        dd[3] = java.lang.Math.fma(_rd3, _t21, -_rd0 * _t22) - java.lang.Math.fma(_rd1, _t20, _rd2 * _t19);
        dd[4] = java.lang.Math.fma(_rd4, _t21, _rd7 * _t22) + java.lang.Math.fma(_rd5, _t19, -(_rd6 * _t20));
        dd[5] = java.lang.Math.fma(_rd5, _t21, _rd6 * _t22) + java.lang.Math.fma(_rd7, _t20, -_rd4 * _t19);
        dd[6] = java.lang.Math.fma(_rd4, _t20, _rd7 * _t19) + java.lang.Math.fma(_rd6, _t21, -(_rd5 * _t22));
        dd[7] = java.lang.Math.fma(_rd7, _t21, -_rd4 * _t22) - java.lang.Math.fma(_rd5, _t20, _rd6 * _t19);
        return dest;
    }

    /** Piece 2 of {@code rotateZXY}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat rotateZXY_s3ffbc50a_1_mulAdd(DoubleDualQuat dest, double[] dd, double _t19, double _t20, double _t21, double _t22, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5, double _rd6, double _rd7) {
        dd[1] = _rd1 * _t21 + _rd2 * _t22 + (_rd3 * _t20 - _rd0 * _t19);
        dd[2] = _rd0 * _t20 + _rd3 * _t19 + (_rd2 * _t21 - _rd1 * _t22);
        dd[3] = _rd3 * _t21 - _rd0 * _t22 - (_rd1 * _t20 + _rd2 * _t19);
        dd[4] = _rd4 * _t21 + _rd7 * _t22 + (_rd5 * _t19 - _rd6 * _t20);
        dd[5] = _rd5 * _t21 + _rd6 * _t22 + (_rd7 * _t20 - _rd4 * _t19);
        dd[6] = _rd4 * _t20 + _rd7 * _t19 + (_rd6 * _t21 - _rd5 * _t22);
        dd[7] = _rd7 * _t21 - _rd4 * _t22 - (_rd5 * _t20 + _rd6 * _t19);
        return dest;
    }

    /**
     * Apply a rotation of {@code angleZ}, {@code angleY} and {@code angleX} radians about the Z, Y
     * and X axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rz * Ry * Rx}, so a vector is rotated about the fixed X axis first,
     * then Y, then Z), to this dual quaternion and store the result in {@code dest}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this dual quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleX the angle in radians to rotate about the X axis
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat rotateZYX(double angleZ, double angleY, double angleX, @Mutated DoubleDualQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateZYX_mulAdd(angleZ, angleY, angleX, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * angleY;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleX;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.sinWithCos(_t1);
        double _t5 = Math.sinWithCos(_t2);
        double _t6 = Math.cosWithSin(_t0);
        double _t7 = Math.cosWithSin(_t1);
        double _t8 = Math.cosWithSin(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t4 * _t6;
        double _t12 = _t3 * _t7;
        double _t19 = java.lang.Math.fma(_t9, _t5, _t10 * _t8);
        double _t20 = java.lang.Math.fma(_t12, _t8, _t11 * _t5);
        double _t21 = java.lang.Math.fma(_t10, _t5, -(_t9 * _t8));
        double _t22 = java.lang.Math.fma(_t11, _t8, -(_t12 * _t5));
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = java.lang.Math.fma(_rd0, _t19, _rd3 * _t21) + java.lang.Math.fma(_rd1, _t22, -(_rd2 * _t20));
        return rotateZYX_s779bee86_1_fma(dest, dd, _t19, _t20, _t21, _t22, _rd0, _rd1, _rd2, _rd3, _rd4, _rd5, _rd6, _rd7);
    }

    /** {@code rotateZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateZYX_mulAdd(double angleZ, double angleY, double angleX, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * angleY;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleX;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.sinWithCos(_t1);
        double _t5 = Math.sinWithCos(_t2);
        double _t6 = Math.cosWithSin(_t0);
        double _t7 = Math.cosWithSin(_t1);
        double _t8 = Math.cosWithSin(_t2);
        double _t9 = _t3 * _t4;
        double _t10 = _t6 * _t7;
        double _t11 = _t4 * _t6;
        double _t12 = _t3 * _t7;
        double _t19 = _t9 * _t5 + _t10 * _t8;
        double _t20 = _t12 * _t8 + _t11 * _t5;
        double _t21 = _t10 * _t5 - _t9 * _t8;
        double _t22 = _t11 * _t8 - _t12 * _t5;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = _rd0 * _t19 + _rd3 * _t21 + (_rd1 * _t22 - _rd2 * _t20);
        return rotateZYX_s779bee86_1_mulAdd(dest, dd, _t19, _t20, _t21, _t22, _rd0, _rd1, _rd2, _rd3, _rd4, _rd5, _rd6, _rd7);
    }

    /** Piece 2 of {@code rotateZYX}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat rotateZYX_s779bee86_1_fma(DoubleDualQuat dest, double[] dd, double _t19, double _t20, double _t21, double _t22, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5, double _rd6, double _rd7) {
        dd[1] = java.lang.Math.fma(_rd1, _t19, _rd2 * _t21) + java.lang.Math.fma(_rd3, _t20, -_rd0 * _t22);
        dd[2] = java.lang.Math.fma(_rd0, _t20, _rd3 * _t22) + java.lang.Math.fma(_rd2, _t19, -(_rd1 * _t21));
        dd[3] = java.lang.Math.fma(_rd3, _t19, -_rd0 * _t21) - java.lang.Math.fma(_rd1, _t20, _rd2 * _t22);
        dd[4] = java.lang.Math.fma(_rd4, _t19, _rd7 * _t21) + java.lang.Math.fma(_rd5, _t22, -(_rd6 * _t20));
        dd[5] = java.lang.Math.fma(_rd5, _t19, _rd6 * _t21) + java.lang.Math.fma(_rd7, _t20, -_rd4 * _t22);
        dd[6] = java.lang.Math.fma(_rd4, _t20, _rd7 * _t22) + java.lang.Math.fma(_rd6, _t19, -(_rd5 * _t21));
        dd[7] = java.lang.Math.fma(_rd7, _t19, -_rd4 * _t21) - java.lang.Math.fma(_rd5, _t20, _rd6 * _t22);
        return dest;
    }

    /** Piece 2 of {@code rotateZYX}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat rotateZYX_s779bee86_1_mulAdd(DoubleDualQuat dest, double[] dd, double _t19, double _t20, double _t21, double _t22, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5, double _rd6, double _rd7) {
        dd[1] = _rd1 * _t19 + _rd2 * _t21 + (_rd3 * _t20 - _rd0 * _t22);
        dd[2] = _rd0 * _t20 + _rd3 * _t22 + (_rd2 * _t19 - _rd1 * _t21);
        dd[3] = _rd3 * _t19 - _rd0 * _t21 - (_rd1 * _t20 + _rd2 * _t22);
        dd[4] = _rd4 * _t19 + _rd7 * _t21 + (_rd5 * _t22 - _rd6 * _t20);
        dd[5] = _rd5 * _t19 + _rd6 * _t21 + (_rd7 * _t20 - _rd4 * _t22);
        dd[6] = _rd4 * _t20 + _rd7 * _t22 + (_rd6 * _t19 - _rd5 * _t21);
        dd[7] = _rd7 * _t19 - _rd4 * _t21 - (_rd5 * _t20 + _rd6 * _t22);
        return dest;
    }

    /**
     * Apply a translation by {@code translation} to this dual quaternion and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code Q * T}, where {@code Q} is this dual quaternion and {@code T} is the
     * translation. In {@code Q * T * v}, {@code T} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param translation the translation offsets
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat translate(Double3R translation, @Mutated DoubleDualQuat dest) {
        double[] translationData = ((Double3Impl) translation).data;
        if (COL_NARROW) return translate_narrow(translation, dest);
        double translationX = translationData[0];
        double translationY = translationData[1];
        double translationZ = translationData[2];
        if (!org.joml2.internal.FmaSwitch.ON) return translate_mulAdd(translationX, translationY, translationZ, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = -sd[2];
        double _t1 = -sd[0];
        double _t2 = -sd[1];
        double _t3 = 0.5 * translationZ;
        double _t4 = 0.5 * translationY;
        double _t5 = 0.5 * translationX;
        dd[4] = java.lang.Math.fma(sd[1], _t3, java.lang.Math.fma(_t0, _t4, java.lang.Math.fma(sd[3], _t5, sd[4])));
        dd[5] = java.lang.Math.fma(sd[3], _t4, java.lang.Math.fma(_t1, _t3, java.lang.Math.fma(sd[2], _t5, sd[5])));
        dd[6] = java.lang.Math.fma(sd[0], _t4, java.lang.Math.fma(sd[3], _t3, java.lang.Math.fma(_t2, _t5, sd[6])));
        dd[7] = java.lang.Math.fma(_t1, _t5, java.lang.Math.fma(_t2, _t4, java.lang.Math.fma(_t0, _t3, sd[7])));
        DoubleVector.fromArray(COL_SPECIES, sd, 0).intoArray(dd, 0);
        return dest;
    }

    /**
     * Apply a translation by ({@code translationX}, {@code translationY}, {@code translationZ}) to
     * this dual quaternion and store the result in {@code dest}.
     * <p>
     * The result is {@code Q * T}, where {@code Q} is this dual quaternion and {@code T} is the
     * translation. In {@code Q * T * v}, {@code T} acts first.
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
    public DoubleDualQuat translate(double translationX, double translationY, double translationZ, @Mutated DoubleDualQuat dest) {
        if (COL_NARROW) return translate_narrow(translationX, translationY, translationZ, dest);
        if (!org.joml2.internal.FmaSwitch.ON) return translate_mulAdd(translationX, translationY, translationZ, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = -sd[2];
        double _t1 = -sd[0];
        double _t2 = -sd[1];
        double _t3 = 0.5 * translationZ;
        double _t4 = 0.5 * translationY;
        double _t5 = 0.5 * translationX;
        dd[4] = java.lang.Math.fma(sd[1], _t3, java.lang.Math.fma(_t0, _t4, java.lang.Math.fma(sd[3], _t5, sd[4])));
        dd[5] = java.lang.Math.fma(sd[3], _t4, java.lang.Math.fma(_t1, _t3, java.lang.Math.fma(sd[2], _t5, sd[5])));
        dd[6] = java.lang.Math.fma(sd[0], _t4, java.lang.Math.fma(sd[3], _t3, java.lang.Math.fma(_t2, _t5, sd[6])));
        dd[7] = java.lang.Math.fma(_t1, _t5, java.lang.Math.fma(_t2, _t4, java.lang.Math.fma(_t0, _t3, sd[7])));
        DoubleVector.fromArray(COL_SPECIES, sd, 0).intoArray(dd, 0);
        return dest;
    }

    /** {@code translate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat translate_mulAdd(double translationX, double translationY, double translationZ, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = -sd[2];
        double _t1 = -sd[0];
        double _t2 = -sd[1];
        double _t3 = 0.5 * translationZ;
        double _t4 = 0.5 * translationY;
        double _t5 = 0.5 * translationX;
        dd[4] = sd[1] * _t3 + (_t0 * _t4 + (sd[3] * _t5 + sd[4]));
        dd[5] = sd[3] * _t4 + (_t1 * _t3 + (sd[2] * _t5 + sd[5]));
        dd[6] = sd[0] * _t4 + (sd[3] * _t3 + (_t2 * _t5 + sd[6]));
        dd[7] = _t1 * _t5 + (_t2 * _t4 + (_t0 * _t3 + sd[7]));
        DoubleVector.fromArray(COL_SPECIES, sd, 0).intoArray(dd, 0);
        return dest;
    }

    /**
     * Transform {@code p} by this dual quaternion and store the result in {@code dest}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param p the position to transform
     * @param dest the destination
     * @return dest
     */
    public Double3 transform(Double3R p, @Mutated Double3 dest) {
        double[] pData = ((Double3Impl) p).data;
        double pX = pData[0];
        double pY = pData[1];
        double pZ = pData[2];
        if (!org.joml2.internal.FmaSwitch.ON) return transform_mulAdd(pX, pY, pZ, dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t1 = -sd[2];
        double _t4 = -sd[0];
        double _t5 = -sd[1];
        double _t6 = sd[7] + sd[7];
        double _t13 = 2.0 * java.lang.Math.fma(pY, sd[0], java.lang.Math.fma(pX, -sd[1], sd[6]));
        double _t14 = 2.0 * java.lang.Math.fma(pX, sd[2], java.lang.Math.fma(pZ, -sd[0], sd[5]));
        double _t15 = 2.0 * java.lang.Math.fma(pZ, sd[1], java.lang.Math.fma(pY, -sd[2], sd[4]));
        double _rd0 = sd[3];
        dd[0] = java.lang.Math.fma(sd[1], _t13, java.lang.Math.fma(_t1, _t14, java.lang.Math.fma(_rd0, _t15, java.lang.Math.fma(_t4, _t6, pX))));
        dd[1] = java.lang.Math.fma(sd[2], _t15, java.lang.Math.fma(_t4, _t13, java.lang.Math.fma(_rd0, _t14, java.lang.Math.fma(_t5, _t6, pY))));
        dd[2] = java.lang.Math.fma(sd[0], _t14, java.lang.Math.fma(_t5, _t15, java.lang.Math.fma(_rd0, _t13, java.lang.Math.fma(_t1, _t6, pZ))));
        return dest;
    }

    /**
     * Transform ({@code pX}, {@code pY}, {@code pZ}) by this dual quaternion and store the result
     * in {@code dest}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param pX the {@code x} component of the vector {@code (pX, pY, pZ)}
     * @param pY the {@code y} component of the vector {@code (pX, pY, pZ)}
     * @param pZ the {@code z} component of the vector {@code (pX, pY, pZ)}
     * @param dest the destination
     * @return dest
     */
    public Double3 transform(double pX, double pY, double pZ, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return transform_mulAdd(pX, pY, pZ, dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t1 = -sd[2];
        double _t4 = -sd[0];
        double _t5 = -sd[1];
        double _t6 = sd[7] + sd[7];
        double _t13 = 2.0 * java.lang.Math.fma(pY, sd[0], java.lang.Math.fma(pX, -sd[1], sd[6]));
        double _t14 = 2.0 * java.lang.Math.fma(pX, sd[2], java.lang.Math.fma(pZ, -sd[0], sd[5]));
        double _t15 = 2.0 * java.lang.Math.fma(pZ, sd[1], java.lang.Math.fma(pY, -sd[2], sd[4]));
        double _rd0 = sd[3];
        dd[0] = java.lang.Math.fma(sd[1], _t13, java.lang.Math.fma(_t1, _t14, java.lang.Math.fma(_rd0, _t15, java.lang.Math.fma(_t4, _t6, pX))));
        dd[1] = java.lang.Math.fma(sd[2], _t15, java.lang.Math.fma(_t4, _t13, java.lang.Math.fma(_rd0, _t14, java.lang.Math.fma(_t5, _t6, pY))));
        dd[2] = java.lang.Math.fma(sd[0], _t14, java.lang.Math.fma(_t5, _t15, java.lang.Math.fma(_rd0, _t13, java.lang.Math.fma(_t1, _t6, pZ))));
        return dest;
    }

    /** {@code transform} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 transform_mulAdd(double pX, double pY, double pZ, @Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t1 = -sd[2];
        double _t4 = -sd[0];
        double _t5 = -sd[1];
        double _t6 = sd[7] + sd[7];
        double _t13 = 2.0 * (pY * sd[0] + (sd[6] - pX * sd[1]));
        double _t14 = 2.0 * (pX * sd[2] + (sd[5] - pZ * sd[0]));
        double _t15 = 2.0 * (pZ * sd[1] + (sd[4] - pY * sd[2]));
        double _rd0 = sd[3];
        dd[0] = sd[1] * _t13 + (_t1 * _t14 + (_rd0 * _t15 + (_t4 * _t6 + pX)));
        dd[1] = sd[2] * _t15 + (_t4 * _t13 + (_rd0 * _t14 + (_t5 * _t6 + pY)));
        dd[2] = sd[0] * _t14 + (_t5 * _t15 + (_rd0 * _t13 + (_t1 * _t6 + pZ)));
        return dest;
    }

    /**
     * Transform the direction by this dual quaternion, ignoring any translation, and store the
     * result in {@code dest}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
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
        double _t9 = 2.0 * java.lang.Math.fma(sd[0], vY, -(sd[1] * vX));
        double _t10 = 2.0 * java.lang.Math.fma(sd[2], vX, -(sd[0] * vZ));
        double _t11 = 2.0 * java.lang.Math.fma(sd[1], vZ, -(sd[2] * vY));
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        dd[0] = java.lang.Math.fma(_rd1, _t9, java.lang.Math.fma(-_rd2, _t10, java.lang.Math.fma(_rd3, _t11, vX)));
        dd[1] = java.lang.Math.fma(_rd2, _t11, java.lang.Math.fma(-_rd0, _t9, java.lang.Math.fma(_rd3, _t10, vY)));
        dd[2] = java.lang.Math.fma(_rd0, _t10, java.lang.Math.fma(-_rd1, _t11, java.lang.Math.fma(_rd3, _t9, vZ)));
        return dest;
    }

    /**
     * Transform the direction by this dual quaternion, ignoring any translation, and store the
     * result in {@code dest}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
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
        double _t9 = 2.0 * java.lang.Math.fma(sd[0], vY, -(sd[1] * vX));
        double _t10 = 2.0 * java.lang.Math.fma(sd[2], vX, -(sd[0] * vZ));
        double _t11 = 2.0 * java.lang.Math.fma(sd[1], vZ, -(sd[2] * vY));
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        dd[0] = java.lang.Math.fma(_rd1, _t9, java.lang.Math.fma(-_rd2, _t10, java.lang.Math.fma(_rd3, _t11, vX)));
        dd[1] = java.lang.Math.fma(_rd2, _t11, java.lang.Math.fma(-_rd0, _t9, java.lang.Math.fma(_rd3, _t10, vY)));
        dd[2] = java.lang.Math.fma(_rd0, _t10, java.lang.Math.fma(-_rd1, _t11, java.lang.Math.fma(_rd3, _t9, vZ)));
        return dest;
    }

    /** {@code transformDirection} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 transformDirection_mulAdd(double vX, double vY, double vZ, @Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t9 = 2.0 * (sd[0] * vY - sd[1] * vX);
        double _t10 = 2.0 * (sd[2] * vX - sd[0] * vZ);
        double _t11 = 2.0 * (sd[1] * vZ - sd[2] * vY);
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        dd[0] = _rd1 * _t9 + (_rd3 * _t11 + vX - _rd2 * _t10);
        dd[1] = _rd2 * _t11 + (_rd3 * _t10 + vY - _rd0 * _t9);
        dd[2] = _rd0 * _t10 + (_rd3 * _t9 + vZ - _rd1 * _t11);
        return dest;
    }

    /**
     * Transform the given direction by the inverse of this dual quaternion's rotation (world to
     * local), ignoring the translation, without materializing {@code invert()}, and store the
     * result in {@code dest}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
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
        double _t9 = 2.0 * java.lang.Math.fma(sd[0], vZ, -(sd[2] * vX));
        double _t10 = 2.0 * java.lang.Math.fma(sd[1], vX, -(sd[0] * vY));
        double _t11 = 2.0 * java.lang.Math.fma(sd[2], vY, -(sd[1] * vZ));
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        dd[0] = java.lang.Math.fma(_rd2, _t9, java.lang.Math.fma(-_rd1, _t10, java.lang.Math.fma(_rd3, _t11, vX)));
        dd[1] = java.lang.Math.fma(_rd0, _t10, java.lang.Math.fma(-_rd2, _t11, java.lang.Math.fma(_rd3, _t9, vY)));
        dd[2] = java.lang.Math.fma(_rd1, _t11, java.lang.Math.fma(-_rd0, _t9, java.lang.Math.fma(_rd3, _t10, vZ)));
        return dest;
    }

    /**
     * Transform the given direction by the inverse of this dual quaternion's rotation (world to
     * local), ignoring the translation, without materializing {@code invert()}, and store the
     * result in {@code dest}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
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
        double _t9 = 2.0 * java.lang.Math.fma(sd[0], vZ, -(sd[2] * vX));
        double _t10 = 2.0 * java.lang.Math.fma(sd[1], vX, -(sd[0] * vY));
        double _t11 = 2.0 * java.lang.Math.fma(sd[2], vY, -(sd[1] * vZ));
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        dd[0] = java.lang.Math.fma(_rd2, _t9, java.lang.Math.fma(-_rd1, _t10, java.lang.Math.fma(_rd3, _t11, vX)));
        dd[1] = java.lang.Math.fma(_rd0, _t10, java.lang.Math.fma(-_rd2, _t11, java.lang.Math.fma(_rd3, _t9, vY)));
        dd[2] = java.lang.Math.fma(_rd1, _t11, java.lang.Math.fma(-_rd0, _t9, java.lang.Math.fma(_rd3, _t10, vZ)));
        return dest;
    }

    /** {@code transformDirectionInverse} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 transformDirectionInverse_mulAdd(double vX, double vY, double vZ, @Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t9 = 2.0 * (sd[0] * vZ - sd[2] * vX);
        double _t10 = 2.0 * (sd[1] * vX - sd[0] * vY);
        double _t11 = 2.0 * (sd[2] * vY - sd[1] * vZ);
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        dd[0] = _rd2 * _t9 + (_rd3 * _t11 + vX - _rd1 * _t10);
        dd[1] = _rd0 * _t10 + (_rd3 * _t9 + vY - _rd2 * _t11);
        dd[2] = _rd1 * _t11 + (_rd3 * _t10 + vZ - _rd0 * _t9);
        return dest;
    }

    /**
     * Transform {@code p} by the inverse of this dual quaternion and store the result in
     * {@code dest}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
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
        double _t6 = sd[7] + sd[7];
        double _t13 = 2.0 * java.lang.Math.fma(pZ, sd[0], java.lang.Math.fma(-pX, sd[2], -sd[5]));
        double _t14 = 2.0 * java.lang.Math.fma(pX, sd[1], java.lang.Math.fma(-pY, sd[0], -sd[6]));
        double _t15 = 2.0 * java.lang.Math.fma(pY, sd[2], java.lang.Math.fma(-pZ, sd[1], -sd[4]));
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        dd[0] = java.lang.Math.fma(_rd0, _t6, java.lang.Math.fma(_rd2, _t13, java.lang.Math.fma(-_rd1, _t14, java.lang.Math.fma(_rd3, _t15, pX))));
        dd[1] = java.lang.Math.fma(_rd1, _t6, java.lang.Math.fma(_rd0, _t14, java.lang.Math.fma(-_rd2, _t15, java.lang.Math.fma(_rd3, _t13, pY))));
        dd[2] = java.lang.Math.fma(_rd2, _t6, java.lang.Math.fma(_rd1, _t15, java.lang.Math.fma(-_rd0, _t13, java.lang.Math.fma(_rd3, _t14, pZ))));
        return dest;
    }

    /**
     * Transform ({@code pX}, {@code pY}, {@code pZ}) by the inverse of this dual quaternion and
     * store the result in {@code dest}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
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
        double _t6 = sd[7] + sd[7];
        double _t13 = 2.0 * java.lang.Math.fma(pZ, sd[0], java.lang.Math.fma(-pX, sd[2], -sd[5]));
        double _t14 = 2.0 * java.lang.Math.fma(pX, sd[1], java.lang.Math.fma(-pY, sd[0], -sd[6]));
        double _t15 = 2.0 * java.lang.Math.fma(pY, sd[2], java.lang.Math.fma(-pZ, sd[1], -sd[4]));
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        dd[0] = java.lang.Math.fma(_rd0, _t6, java.lang.Math.fma(_rd2, _t13, java.lang.Math.fma(-_rd1, _t14, java.lang.Math.fma(_rd3, _t15, pX))));
        dd[1] = java.lang.Math.fma(_rd1, _t6, java.lang.Math.fma(_rd0, _t14, java.lang.Math.fma(-_rd2, _t15, java.lang.Math.fma(_rd3, _t13, pY))));
        dd[2] = java.lang.Math.fma(_rd2, _t6, java.lang.Math.fma(_rd1, _t15, java.lang.Math.fma(-_rd0, _t13, java.lang.Math.fma(_rd3, _t14, pZ))));
        return dest;
    }

    /** {@code transformInverse} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 transformInverse_mulAdd(double pX, double pY, double pZ, @Mutated Double3 dest) {
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t6 = sd[7] + sd[7];
        double _t13 = 2.0 * (pZ * sd[0] + (-pX * sd[2] - sd[5]));
        double _t14 = 2.0 * (pX * sd[1] + (-pY * sd[0] - sd[6]));
        double _t15 = 2.0 * (pY * sd[2] + (-pZ * sd[1] - sd[4]));
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        dd[0] = _rd0 * _t6 + (_rd2 * _t13 + (_rd3 * _t15 + pX - _rd1 * _t14));
        dd[1] = _rd1 * _t6 + (_rd0 * _t14 + (_rd3 * _t13 + pY - _rd2 * _t15));
        dd[2] = _rd2 * _t6 + (_rd1 * _t15 + (_rd3 * _t14 + pZ - _rd0 * _t13));
        return dest;
    }

    /**
     * Transform the position by this dual quaternion, treating it as a point with an implicit
     * {@code w = 1}, and store the result in {@code dest}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param p the position to transform
     * @param dest the destination
     * @return dest
     */
    public Double3 transformPosition(Double3R p, @Mutated Double3 dest) {
        return transform(p, dest);
    }

    /**
     * Transform the position by this dual quaternion, treating it as a point with an implicit
     * {@code w = 1}, and store the result in {@code dest}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param pX the {@code x} component of the vector {@code (pX, pY, pZ)}
     * @param pY the {@code y} component of the vector {@code (pX, pY, pZ)}
     * @param pZ the {@code z} component of the vector {@code (pX, pY, pZ)}
     * @param dest the destination
     * @return dest
     */
    public Double3 transformPosition(double pX, double pY, double pZ, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return transform_mulAdd(pX, pY, pZ, dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t1 = -sd[2];
        double _t4 = -sd[0];
        double _t5 = -sd[1];
        double _t6 = sd[7] + sd[7];
        double _t13 = 2.0 * java.lang.Math.fma(pY, sd[0], java.lang.Math.fma(pX, -sd[1], sd[6]));
        double _t14 = 2.0 * java.lang.Math.fma(pX, sd[2], java.lang.Math.fma(pZ, -sd[0], sd[5]));
        double _t15 = 2.0 * java.lang.Math.fma(pZ, sd[1], java.lang.Math.fma(pY, -sd[2], sd[4]));
        double _rd0 = sd[3];
        dd[0] = java.lang.Math.fma(sd[1], _t13, java.lang.Math.fma(_t1, _t14, java.lang.Math.fma(_rd0, _t15, java.lang.Math.fma(_t4, _t6, pX))));
        dd[1] = java.lang.Math.fma(sd[2], _t15, java.lang.Math.fma(_t4, _t13, java.lang.Math.fma(_rd0, _t14, java.lang.Math.fma(_t5, _t6, pY))));
        dd[2] = java.lang.Math.fma(sd[0], _t14, java.lang.Math.fma(_t5, _t15, java.lang.Math.fma(_rd0, _t13, java.lang.Math.fma(_t1, _t6, pZ))));
        return dest;
    }

    /**
     * Transform the given position by the inverse of this dual quaternion (world to local), without
     * materializing {@code invert()}, and store the result in {@code dest}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param p the position to transform
     * @param dest the destination
     * @return dest
     */
    public Double3 transformPositionInverse(Double3R p, @Mutated Double3 dest) {
        return transformInverse(p, dest);
    }

    /**
     * Transform the given position by the inverse of this dual quaternion (world to local), without
     * materializing {@code invert()}, and store the result in {@code dest}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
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
        double _t6 = sd[7] + sd[7];
        double _t13 = 2.0 * java.lang.Math.fma(pZ, sd[0], java.lang.Math.fma(-pX, sd[2], -sd[5]));
        double _t14 = 2.0 * java.lang.Math.fma(pX, sd[1], java.lang.Math.fma(-pY, sd[0], -sd[6]));
        double _t15 = 2.0 * java.lang.Math.fma(pY, sd[2], java.lang.Math.fma(-pZ, sd[1], -sd[4]));
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        dd[0] = java.lang.Math.fma(_rd0, _t6, java.lang.Math.fma(_rd2, _t13, java.lang.Math.fma(-_rd1, _t14, java.lang.Math.fma(_rd3, _t15, pX))));
        dd[1] = java.lang.Math.fma(_rd1, _t6, java.lang.Math.fma(_rd0, _t14, java.lang.Math.fma(-_rd2, _t15, java.lang.Math.fma(_rd3, _t13, pY))));
        dd[2] = java.lang.Math.fma(_rd2, _t6, java.lang.Math.fma(_rd1, _t15, java.lang.Math.fma(-_rd0, _t13, java.lang.Math.fma(_rd3, _t14, pZ))));
        return dest;
    }

    /**
     * Transform the given vector by the rotation part of this dual quaternion, ignoring the
     * translation, and store the result in {@code dest}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param v the vector to transform
     * @param dest the destination
     * @return dest
     */
    public Double3 transformVector(Double3R v, @Mutated Double3 dest) {
        return transformDirection(v, dest);
    }

    /**
     * Transform the given vector by the rotation part of this dual quaternion, ignoring the
     * translation, and store the result in {@code dest}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ)}
     * @param dest the destination
     * @return dest
     */
    public Double3 transformVector(double vX, double vY, double vZ, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return transformDirection_mulAdd(vX, vY, vZ, dest);
        double[] sd = this.data;
        double[] dd = ((Double3Impl) dest).data;
        double _t9 = 2.0 * java.lang.Math.fma(sd[0], vY, -(sd[1] * vX));
        double _t10 = 2.0 * java.lang.Math.fma(sd[2], vX, -(sd[0] * vZ));
        double _t11 = 2.0 * java.lang.Math.fma(sd[1], vZ, -(sd[2] * vY));
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        dd[0] = java.lang.Math.fma(_rd1, _t9, java.lang.Math.fma(-_rd2, _t10, java.lang.Math.fma(_rd3, _t11, vX)));
        dd[1] = java.lang.Math.fma(_rd2, _t11, java.lang.Math.fma(-_rd0, _t9, java.lang.Math.fma(_rd3, _t10, vY)));
        dd[2] = java.lang.Math.fma(_rd0, _t10, java.lang.Math.fma(-_rd1, _t11, java.lang.Math.fma(_rd3, _t9, vZ)));
        return dest;
    }

    public double rX() { return data[0]; }
    public double rY() { return data[1]; }
    public double rZ() { return data[2]; }
    public double rW() { return data[3]; }
    public double dX() { return data[4]; }
    public double dY() { return data[5]; }
    public double dZ() { return data[6]; }
    public double dW() { return data[7]; }

    @Override public String toString() {
        return "DoubleDualQuat(" + this.data[0] + ", " + this.data[1] + ", " + this.data[2] + ", " + this.data[3] + ", " + this.data[4] + ", " + this.data[5] + ", " + this.data[6] + ", " + this.data[7] + ")";
    }

    @Override public boolean equals(@org.jspecify.annotations.Nullable Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof DoubleDualQuatImpl)) return false;
        DoubleDualQuatImpl o = (DoubleDualQuatImpl) obj;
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
            && Double.isFinite(data[6])
            && Double.isFinite(data[7]);
    }

    @Override public boolean isNaN() {
        return Double.isNaN(data[0])
            || Double.isNaN(data[1])
            || Double.isNaN(data[2])
            || Double.isNaN(data[3])
            || Double.isNaN(data[4])
            || Double.isNaN(data[5])
            || Double.isNaN(data[6])
            || Double.isNaN(data[7]);
    }

    @Override public boolean equalsEpsilon(DoubleDualQuatR other, double epsilon) {
        double[] otherData = ((DoubleDualQuatImpl) other).data;
        double[] sd = this.data;
        return java.lang.Math.abs(sd[0] - otherData[0]) <= epsilon
            && java.lang.Math.abs(sd[1] - otherData[1]) <= epsilon
            && java.lang.Math.abs(sd[2] - otherData[2]) <= epsilon
            && java.lang.Math.abs(sd[3] - otherData[3]) <= epsilon
            && java.lang.Math.abs(sd[4] - otherData[4]) <= epsilon
            && java.lang.Math.abs(sd[5] - otherData[5]) <= epsilon
            && java.lang.Math.abs(sd[6] - otherData[6]) <= epsilon
            && java.lang.Math.abs(sd[7] - otherData[7]) <= epsilon;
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
        return dest;
    }

    @Mutated public DoubleDualQuat load(double[] src, int offset) {
        this.data[0] = src[offset];
        this.data[1] = src[offset + 1];
        this.data[2] = src[offset + 2];
        this.data[3] = src[offset + 3];
        this.data[4] = src[offset + 4];
        this.data[5] = src[offset + 5];
        this.data[6] = src[offset + 6];
        this.data[7] = src[offset + 7];
        return this;
    }

    public DoubleBuffer store(@Mutated DoubleBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, buf.position(), buf);
    }

    public DoubleBuffer storeAbsolute(int index, @Mutated DoubleBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, index, buf);
    }

    public DoubleBuffer storeRelative(@Mutated DoubleBuffer buf) {
        if (buf.remaining() < 8) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeAbsolute(this, pos, buf);
        buf.position(pos + 8);
        return buf;
    }

    @Mutated public DoubleDualQuat load(DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(this, buf.position(), buf);
    }

    @Mutated public DoubleDualQuat loadAbsolute(int index, DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(this, index, buf);
    }

    @Mutated public DoubleDualQuat loadRelative(DoubleBuffer buf) {
        if (buf.remaining() < 8) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadAbsolute(this, pos, buf);
        buf.position(pos + 8);
        return this;
    }

    public ByteBuffer store(@Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, buf.position(), buf);
    }

    public ByteBuffer storeAbsolute(int index, @Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, index, buf);
    }

    public ByteBuffer storeRelative(@Mutated ByteBuffer buf) {
        if (buf.remaining() < 64) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeAbsolute(this, pos, buf);
        buf.position(pos + 64);
        return buf;
    }

    @Mutated public DoubleDualQuat load(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(this, buf.position(), buf);
    }

    @Mutated public DoubleDualQuat loadAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(this, index, buf);
    }

    @Mutated public DoubleDualQuat loadRelative(ByteBuffer buf) {
        if (buf.remaining() < 64) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadAbsolute(this, pos, buf);
        buf.position(pos + 64);
        return this;
    }

    public DoubleDualQuat storeUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeUnsafe(this, address);
    }

    @Mutated public DoubleDualQuat loadUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadUnsafe(this, address);
    }

    public MemorySegment store(@Mutated MemorySegment dest) { return StoreLoad.SEG_OPS.store(this, 0L, dest); }

    public MemorySegment store(long offset, @Mutated MemorySegment dest) {
        return StoreLoad.SEG_OPS.store(this, offset, dest);
    }

    @Mutated public DoubleDualQuat load(MemorySegment src) { return StoreLoad.SEG_OPS.load(this, 0L, src); }

    @Mutated public DoubleDualQuat load(long offset, MemorySegment src) {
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
        dest[offset + 7] = (float) this.data[7];
        return dest;
    }

    @Mutated public DoubleDualQuat load(float[] src, int offset) {
        this.data[0] = src[offset];
        this.data[1] = src[offset + 1];
        this.data[2] = src[offset + 2];
        this.data[3] = src[offset + 3];
        this.data[4] = src[offset + 4];
        this.data[5] = src[offset + 5];
        this.data[6] = src[offset + 6];
        this.data[7] = src[offset + 7];
        return this;
    }

    public FloatBuffer store(@Mutated FloatBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, buf.position(), buf);
    }

    public FloatBuffer storeAbsolute(int index, @Mutated FloatBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, index, buf);
    }

    public FloatBuffer storeRelative(@Mutated FloatBuffer buf) {
        if (buf.remaining() < 8) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeAbsolute(this, pos, buf);
        buf.position(pos + 8);
        return buf;
    }

    @Mutated public DoubleDualQuat load(FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(this, buf.position(), buf);
    }

    @Mutated public DoubleDualQuat loadAbsolute(int index, FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(this, index, buf);
    }

    @Mutated public DoubleDualQuat loadRelative(FloatBuffer buf) {
        if (buf.remaining() < 8) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadAbsolute(this, pos, buf);
        buf.position(pos + 8);
        return this;
    }

    public ByteBuffer storeFloat(@Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeFloatAbsolute(this, buf.position(), buf);
    }

    public ByteBuffer storeFloatAbsolute(int index, @Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeFloatAbsolute(this, index, buf);
    }

    public ByteBuffer storeFloatRelative(@Mutated ByteBuffer buf) {
        if (buf.remaining() < 32) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeFloatAbsolute(this, pos, buf);
        buf.position(pos + 32);
        return buf;
    }

    @Mutated public DoubleDualQuat loadFloat(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadFloatAbsolute(this, buf.position(), buf);
    }

    @Mutated public DoubleDualQuat loadFloatAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadFloatAbsolute(this, index, buf);
    }

    @Mutated public DoubleDualQuat loadFloatRelative(ByteBuffer buf) {
        if (buf.remaining() < 32) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadFloatAbsolute(this, pos, buf);
        buf.position(pos + 32);
        return this;
    }

    public DoubleDualQuat storeFloatUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeFloatUnsafe(this, address);
    }

    @Mutated public DoubleDualQuat loadFloatUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadFloatUnsafe(this, address);
    }

    public MemorySegment storeFloat(@Mutated MemorySegment dest) { return StoreLoad.SEG_OPS.storeFloat(this, 0L, dest); }

    public MemorySegment storeFloat(long offset, @Mutated MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeFloat(this, offset, dest);
    }

    @Mutated public DoubleDualQuat loadFloat(MemorySegment src) { return StoreLoad.SEG_OPS.loadFloat(this, 0L, src); }

    @Mutated public DoubleDualQuat loadFloat(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.loadFloat(this, offset, src);
    }

    private static final VectorSpecies<Double> COL_SPECIES = DoubleVector.SPECIES_256;
    private static final DoubleVector VEC_2 = DoubleVector.fromArray(COL_SPECIES, new double[] {0.0, 0.0, 0.0, 0.0}, 0);
    private static final DoubleVector VEC_3 = DoubleVector.fromArray(COL_SPECIES, new double[] {0.0, 0.0, 0.0, 1.0}, 0);
    private static final double[] DATA_0 = new double[] {0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0};
    private static final double[] DATA_1 = new double[] {0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0};

    /**
     * Residual of a + b = sum + error (TwoSum). Shared by 2 identical private paths of
     * {@code detCold}; reached only through it.
     */
    private static double detCold_sumError(double a, double b, double sum) {
        double t = sum - a;
        return a - (sum - t) + (b - t);
    }

    /**
     * Dekker split for the product residual, including where FMA is disabled. Shared by 2 identical
     * private paths of {@code detCold}; reached only through it.
     */
    private static double detCold_productError(double a, double b, double p) {
        double u = 134217729.0 * a, v = 134217729.0 * b;
        double ah = u - (u - a), bh = v - (v - b), al = a - ah, bl = b - bh;
        return ah * bh - p + al * bh + ah * bl + al * bl;
    }

    /**
     * Correction for the rounded difference of two rounded products. Shared by 2 identical private
     * paths of {@code detCold}; reached only through it.
     */
    private static double detCold_low(double b, double c, double d, double e, double p, double q, double diff) {
        return detCold_sumError(p, -q, diff) + (detCold_productError(b, c, p) - detCold_productError(d, e, q));
    }

    /**
     * Renormalize the minor before scaling. For almost equal rows the product errors can be as
     * large as the entire minor. Shared by 2 identical private paths of {@code detCold}; reached
     * only through it.
     */
    private static double detCold(double a, double b, double c, double d) {
        double p = a * d, q = b * c, diff = p - q;
        return diff + detCold_low(a, d, b, c, p, q, diff);
    }

    /**
     * The power of two that brings max(|a|, |b|, |c|) into [1, 2), from the largest exponent field:
     * multiplying by it is exact. Clamped to [2^-1022, 2^1022], so zero and subnormal values scale
     * up without overflow and the largest doubles land in [2, 4). Shared by 2 identical private
     * paths of {@code unitScale}; reached only through it.
     */
    private static double unitScale(double a, double b, double c) {
        long e = java.lang.Math.max(java.lang.Math.max(Double.doubleToRawLongBits(a) & 0x7FF0000000000000L,
                Double.doubleToRawLongBits(b) & 0x7FF0000000000000L), Double.doubleToRawLongBits(c) & 0x7FF0000000000000L);
        return Double.longBitsToDouble(0x7FE0000000000000L
                - java.lang.Math.min(java.lang.Math.max(e, 0x0010000000000000L), 0x7FD0000000000000L));
    }

    /** The column species is wider than this machine's vector unit, or {@code joml.strictMath} is on (the same result on every machine, whatever its vector unit holds): take the scalar twins. */
    private static final boolean COL_NARROW = org.joml2.Math.strictMath() || COL_SPECIES.length() > DoubleVector.SPECIES_PREFERRED.length();

    private DoubleRigid toRigid_narrow(@Mutated DoubleRigid dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return toRigid_mulAdd_narrow(dest);
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = 2.0 * (java.lang.Math.fma(_rd1, _rd6, -(_rd2 * _rd5)) + java.lang.Math.fma(_rd3, _rd4, _rd0 * -_rd7));
        dd[1] = 2.0 * (java.lang.Math.fma(_rd2, _rd4, -(_rd0 * _rd6)) + java.lang.Math.fma(_rd3, _rd5, _rd1 * -_rd7));
        dd[2] = 2.0 * (java.lang.Math.fma(_rd0, _rd5, -(_rd1 * _rd4)) + java.lang.Math.fma(_rd3, _rd6, _rd2 * -_rd7));
        dd[3] = _rd0;
        dd[4] = _rd1;
        dd[5] = _rd2;
        dd[6] = _rd3;
        return dest;
    }

    private DoubleTransform toTransform_narrow(@Mutated DoubleTransform dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return toTransform_mulAdd_narrow(dest);
        double[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = 2.0 * (java.lang.Math.fma(_rd1, _rd6, -(_rd2 * _rd5)) + java.lang.Math.fma(_rd3, _rd4, _rd0 * -_rd7));
        dd[1] = 2.0 * (java.lang.Math.fma(_rd2, _rd4, -(_rd0 * _rd6)) + java.lang.Math.fma(_rd3, _rd5, _rd1 * -_rd7));
        dd[2] = 2.0 * (java.lang.Math.fma(_rd0, _rd5, -(_rd1 * _rd4)) + java.lang.Math.fma(_rd3, _rd6, _rd2 * -_rd7));
        dd[3] = _rd0;
        dd[4] = _rd1;
        dd[5] = _rd2;
        dd[6] = _rd3;
        dd[7] = 1.0;
        dd[8] = 1.0;
        dd[9] = 1.0;
        return dest;
    }

    private DoubleDualQuat makeIdentity_narrow() {
        double[] dd = this.data;
        dd[0] = 0.0;
        dd[1] = 0.0;
        dd[2] = 0.0;
        dd[3] = 1.0;
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat makeZero_narrow() {
        double[] dd = this.data;
        dd[0] = 0.0;
        dd[1] = 0.0;
        dd[2] = 0.0;
        dd[3] = 0.0;
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat set_narrow(DoubleQuatR rotation) {
        double[] rotationData = ((DoubleQuatImpl) rotation).data;
        double rotationY = rotationData[1];
        double rotationZ = rotationData[2];
        double rotationW = rotationData[3];
        double[] dd = this.data;
        dd[0] = rotationData[0];
        dd[1] = rotationY;
        dd[2] = rotationZ;
        dd[3] = rotationW;
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat set_narrow(double rotationX, double rotationY, double rotationZ, double rotationW) {
        double[] dd = this.data;
        dd[0] = rotationX;
        dd[1] = rotationY;
        dd[2] = rotationZ;
        dd[3] = rotationW;
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat set_narrow(Double3R translation) {
        double[] translationData = ((Double3Impl) translation).data;
        double translationX = translationData[0];
        double translationY = translationData[1];
        double translationZ = translationData[2];
        double[] dd = this.data;
        dd[0] = 0.0;
        dd[1] = 0.0;
        dd[2] = 0.0;
        dd[3] = 1.0;
        dd[4] = 0.5 * translationX;
        dd[5] = 0.5 * translationY;
        dd[6] = 0.5 * translationZ;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat set_narrow(double translationX, double translationY, double translationZ) {
        double[] dd = this.data;
        dd[0] = 0.0;
        dd[1] = 0.0;
        dd[2] = 0.0;
        dd[3] = 1.0;
        dd[4] = 0.5 * translationX;
        dd[5] = 0.5 * translationY;
        dd[6] = 0.5 * translationZ;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat dualConjugate_narrow(@Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = sd[3];
        dd[4] = -sd[4];
        dd[5] = -sd[5];
        dd[6] = -sd[6];
        dd[7] = -sd[7];
        return dest;
    }

    private DoubleQuat getDual_narrow(@Mutated DoubleQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleQuatImpl) dest).data;
        dd[0] = sd[4];
        dd[1] = sd[5];
        dd[2] = sd[6];
        dd[3] = sd[7];
        return dest;
    }

    private DoubleQuat getRotation_narrow(@Mutated DoubleQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleQuatImpl) dest).data;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = sd[3];
        return dest;
    }

    private DoubleDualQuat setDual_narrow(DoubleQuatR dual, @Mutated DoubleDualQuat dest) {
        double[] dualData = ((DoubleQuatImpl) dual).data;
        double dualX = dualData[0];
        double dualY = dualData[1];
        double dualZ = dualData[2];
        double dualW = dualData[3];
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = sd[3];
        dd[4] = dualX;
        dd[5] = dualY;
        dd[6] = dualZ;
        dd[7] = dualW;
        return dest;
    }

    private DoubleDualQuat setDual_narrow(double dualX, double dualY, double dualZ, double dualW, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = sd[3];
        dd[4] = dualX;
        dd[5] = dualY;
        dd[6] = dualZ;
        dd[7] = dualW;
        return dest;
    }

    private DoubleDualQuat setReal_narrow(DoubleQuatR real, @Mutated DoubleDualQuat dest) {
        double[] realData = ((DoubleQuatImpl) real).data;
        double realY = realData[1];
        double realZ = realData[2];
        double realW = realData[3];
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        dd[0] = realData[0];
        dd[1] = realY;
        dd[2] = realZ;
        dd[3] = realW;
        dd[4] = sd[4];
        dd[5] = sd[5];
        dd[6] = sd[6];
        dd[7] = sd[7];
        return dest;
    }

    private DoubleDualQuat setReal_narrow(double realX, double realY, double realZ, double realW, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        dd[0] = realX;
        dd[1] = realY;
        dd[2] = realZ;
        dd[3] = realW;
        dd[4] = sd[4];
        dd[5] = sd[5];
        dd[6] = sd[6];
        dd[7] = sd[7];
        return dest;
    }

    private DoubleDualQuat setTranslation_narrow(Double3R translation, @Mutated DoubleDualQuat dest) {
        double[] translationData = ((Double3Impl) translation).data;
        double translationX = translationData[0];
        double translationY = translationData[1];
        double translationZ = translationData[2];
        if (!org.joml2.internal.FmaSwitch.ON) return setTranslation_mulAdd_narrow(translationX, translationY, translationZ, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * translationZ;
        double _t1 = 0.5 * translationY;
        double _t2 = 0.5 * translationX;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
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

    private DoubleDualQuat setTranslation_narrow(double translationX, double translationY, double translationZ, @Mutated DoubleDualQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return setTranslation_mulAdd_narrow(translationX, translationY, translationZ, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * translationZ;
        double _t1 = 0.5 * translationY;
        double _t2 = 0.5 * translationX;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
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

    private DoubleDualQuat makeRotationAxis_narrow(double angle, Double3R axis) {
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
        dd[0] = axisX * _t1;
        dd[1] = axisY * _t1;
        dd[2] = axisZ * _t1;
        dd[3] = Math.cosWithSin(_t0);
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat makeRotationAxis_narrow(double angle, double axisX, double axisY, double axisZ) {
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return makeRotationX(axisX * angle);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return makeRotationY(axisY * angle);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return makeRotationZ(axisZ * angle);
        double[] dd = this.data;
        double _t0 = 0.5 * angle;
        double _t1 = Math.sinWithCos(_t0);
        dd[0] = axisX * _t1;
        dd[1] = axisY * _t1;
        dd[2] = axisZ * _t1;
        dd[3] = Math.cosWithSin(_t0);
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat makeRotationX_narrow(double angle) {
        double[] dd = this.data;
        double _t0 = 0.5 * angle;
        dd[0] = Math.sinWithCos(_t0);
        dd[1] = 0.0;
        dd[2] = 0.0;
        dd[3] = Math.cosWithSin(_t0);
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat makeRotationXYZ_narrow(double angleX, double angleY, double angleZ) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeRotationXYZ_mulAdd_narrow(angleX, angleY, angleZ);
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
        dd[0] = java.lang.Math.fma(_t9, _t5, _t10 * _t8);
        dd[1] = java.lang.Math.fma(_t10, _t5, _t9 * -_t8);
        dd[2] = java.lang.Math.fma(_t11, _t5, _t12 * _t8);
        dd[3] = java.lang.Math.fma(_t12, _t5, _t11 * -_t8);
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat makeRotationXZY_narrow(double angleX, double angleZ, double angleY) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeRotationXZY_mulAdd_narrow(angleX, angleZ, angleY);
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
        dd[0] = java.lang.Math.fma(_t9, _t5, -(_t10 * _t8));
        dd[1] = java.lang.Math.fma(_t11, _t8, -(_t12 * _t5));
        dd[2] = java.lang.Math.fma(_t9, _t8, _t10 * _t5);
        dd[3] = java.lang.Math.fma(_t12, _t8, _t11 * _t5);
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat makeRotationY_narrow(double angle) {
        double[] dd = this.data;
        double _t0 = 0.5 * angle;
        dd[0] = 0.0;
        dd[1] = Math.sinWithCos(_t0);
        dd[2] = 0.0;
        dd[3] = Math.cosWithSin(_t0);
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat makeRotationYXZ_narrow(double angleY, double angleX, double angleZ) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeRotationYXZ_mulAdd_narrow(angleY, angleX, angleZ);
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
        dd[0] = java.lang.Math.fma(_t9, _t5, _t10 * _t8);
        dd[1] = java.lang.Math.fma(_t10, _t5, -(_t9 * _t8));
        dd[2] = java.lang.Math.fma(_t11, _t8, -(_t12 * _t5));
        dd[3] = java.lang.Math.fma(_t12, _t8, _t11 * _t5);
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat makeRotationYZX_narrow(double angleY, double angleZ, double angleX) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeRotationYZX_mulAdd_narrow(angleY, angleZ, angleX);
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
        dd[0] = java.lang.Math.fma(_t9, _t5, _t10 * _t8);
        dd[1] = java.lang.Math.fma(_t11, _t5, _t12 * _t8);
        dd[2] = java.lang.Math.fma(_t12, _t5, _t11 * -_t8);
        dd[3] = java.lang.Math.fma(_t10, _t5, _t9 * -_t8);
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat makeRotationZ_narrow(double angle) {
        double[] dd = this.data;
        double _t0 = 0.5 * angle;
        dd[0] = 0.0;
        dd[1] = 0.0;
        dd[2] = Math.sinWithCos(_t0);
        dd[3] = Math.cosWithSin(_t0);
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat makeRotationZXY_narrow(double angleZ, double angleX, double angleY) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeRotationZXY_mulAdd_narrow(angleZ, angleX, angleY);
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
        dd[0] = java.lang.Math.fma(_t9, _t5, _t10 * -_t8);
        dd[1] = java.lang.Math.fma(_t11, _t5, _t12 * _t8);
        dd[2] = java.lang.Math.fma(_t9, _t8, _t10 * _t5);
        dd[3] = java.lang.Math.fma(_t12, _t5, _t11 * -_t8);
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat makeRotationZYX_narrow(double angleZ, double angleY, double angleX) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeRotationZYX_mulAdd_narrow(angleZ, angleY, angleX);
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
        dd[0] = java.lang.Math.fma(_t9, _t5, -(_t10 * _t8));
        dd[1] = java.lang.Math.fma(_t11, _t8, _t12 * _t5);
        dd[2] = java.lang.Math.fma(_t12, _t8, -(_t11 * _t5));
        dd[3] = java.lang.Math.fma(_t10, _t5, _t9 * _t8);
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat translate_narrow(Double3R translation, @Mutated DoubleDualQuat dest) {
        double[] translationData = ((Double3Impl) translation).data;
        double translationX = translationData[0];
        double translationY = translationData[1];
        double translationZ = translationData[2];
        if (!org.joml2.internal.FmaSwitch.ON) return translate_mulAdd_narrow(translationX, translationY, translationZ, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = -sd[2];
        double _t1 = -sd[0];
        double _t2 = -sd[1];
        double _t3 = 0.5 * translationZ;
        double _t4 = 0.5 * translationY;
        double _t5 = 0.5 * translationX;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        dd[0] = _rd0;
        dd[1] = _rd1;
        dd[2] = _rd2;
        dd[3] = _rd3;
        dd[4] = java.lang.Math.fma(_rd1, _t3, java.lang.Math.fma(_t0, _t4, java.lang.Math.fma(_rd3, _t5, sd[4])));
        dd[5] = java.lang.Math.fma(_rd3, _t4, java.lang.Math.fma(_t1, _t3, java.lang.Math.fma(_rd2, _t5, sd[5])));
        dd[6] = java.lang.Math.fma(_rd0, _t4, java.lang.Math.fma(_rd3, _t3, java.lang.Math.fma(_t2, _t5, sd[6])));
        dd[7] = java.lang.Math.fma(_t1, _t5, java.lang.Math.fma(_t2, _t4, java.lang.Math.fma(_t0, _t3, sd[7])));
        return dest;
    }

    private DoubleDualQuat translate_narrow(double translationX, double translationY, double translationZ, @Mutated DoubleDualQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return translate_mulAdd_narrow(translationX, translationY, translationZ, dest);
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = -sd[2];
        double _t1 = -sd[0];
        double _t2 = -sd[1];
        double _t3 = 0.5 * translationZ;
        double _t4 = 0.5 * translationY;
        double _t5 = 0.5 * translationX;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        dd[0] = _rd0;
        dd[1] = _rd1;
        dd[2] = _rd2;
        dd[3] = _rd3;
        dd[4] = java.lang.Math.fma(_rd1, _t3, java.lang.Math.fma(_t0, _t4, java.lang.Math.fma(_rd3, _t5, sd[4])));
        dd[5] = java.lang.Math.fma(_rd3, _t4, java.lang.Math.fma(_t1, _t3, java.lang.Math.fma(_rd2, _t5, sd[5])));
        dd[6] = java.lang.Math.fma(_rd0, _t4, java.lang.Math.fma(_rd3, _t3, java.lang.Math.fma(_t2, _t5, sd[6])));
        dd[7] = java.lang.Math.fma(_t1, _t5, java.lang.Math.fma(_t2, _t4, java.lang.Math.fma(_t0, _t3, sd[7])));
        return dest;
    }

    private DoubleDualQuat makeFromMatrix_narrow(Double3x3R m) {
        double[] mData = ((Double3x3Impl) m).data;
        double _t1 = 1.0 - mData[0];
        double _t13 = mData[8] + (mData[0] + mData[4]);
        double _t14 = 1.0 + _t13;
        double _t15 = mData[0] + (1.0 - mData[4] - mData[8]);
        double _t16 = mData[4] + (_t1 - mData[8]);
        double _t17 = mData[8] + (_t1 - mData[4]);
        return makeFromMatrix_s81574d1e_1_narrow(this.data, mData, mData[5] - mData[7], mData[3] + mData[1], mData[6] + mData[2], mData[6] - mData[2], mData[7] + mData[5], mData[1] - mData[3], _t13, _t14, _t15, _t16, _t17, 0.5 / java.lang.Math.sqrt(_t14), 0.5 / java.lang.Math.sqrt(_t16), 0.5 / java.lang.Math.sqrt(_t17), 0.5 / java.lang.Math.sqrt(_t15));
    }

    private DoubleDualQuat makeRotationLookAlong_narrow(Double3R dir, Double3R up, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_lh_fma_narrow(dir, up) : makeRotationLookAlong_lh_mulAdd_narrow(dir, up); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma_narrow(dir, up) : makeRotationLookAlong_rh_mulAdd_narrow(dir, up); }
        }
    }

    private DoubleDualQuat makeRotationLookAlong_narrow(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_lh_fma_narrow(dirX, dirY, dirZ, upX, upY, upZ) : makeRotationLookAlong_lh_mulAdd_narrow(dirX, dirY, dirZ, upX, upY, upZ); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma_narrow(dirX, dirY, dirZ, upX, upY, upZ) : makeRotationLookAlong_rh_mulAdd_narrow(dirX, dirY, dirZ, upX, upY, upZ); }
        }
    }

    private DoubleDualQuat makeRotationLookAlong_narrow(Double3R dir, Double3R up) { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma_narrow(dir, up) : makeRotationLookAlong_rh_mulAdd_narrow(dir, up); }
    private DoubleDualQuat makeRotationLookAlong_narrow(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma_narrow(dirX, dirY, dirZ, upX, upY, upZ) : makeRotationLookAlong_rh_mulAdd_narrow(dirX, dirY, dirZ, upX, upY, upZ); }

    private DoubleDualQuat makeRotationLookAlong_narrow(Double3R dir, Double3R up, double epsilon, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_lh_fma_narrow(dir, up, epsilon) : makeRotationLookAlong_lh_mulAdd_narrow(dir, up, epsilon); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma_narrow(dir, up, epsilon) : makeRotationLookAlong_rh_mulAdd_narrow(dir, up, epsilon); }
        }
    }

    private DoubleDualQuat makeRotationLookAlong_narrow(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_lh_fma_narrow(dirX, dirY, dirZ, upX, upY, upZ, epsilon) : makeRotationLookAlong_lh_mulAdd_narrow(dirX, dirY, dirZ, upX, upY, upZ, epsilon); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma_narrow(dirX, dirY, dirZ, upX, upY, upZ, epsilon) : makeRotationLookAlong_rh_mulAdd_narrow(dirX, dirY, dirZ, upX, upY, upZ, epsilon); }
        }
    }

    private DoubleDualQuat makeRotationLookAlong_narrow(Double3R dir, Double3R up, double epsilon) { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma_narrow(dir, up, epsilon) : makeRotationLookAlong_rh_mulAdd_narrow(dir, up, epsilon); }
    private DoubleDualQuat makeRotationLookAlong_narrow(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma_narrow(dirX, dirY, dirZ, upX, upY, upZ, epsilon) : makeRotationLookAlong_rh_mulAdd_narrow(dirX, dirY, dirZ, upX, upY, upZ, epsilon); }

    private DoubleRigid toRigid_mulAdd_narrow(@Mutated DoubleRigid dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleRigidImpl) dest).data;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = 2.0 * (_rd1 * _rd6 - _rd2 * _rd5 + (_rd3 * _rd4 - _rd0 * _rd7));
        dd[1] = 2.0 * (_rd2 * _rd4 - _rd0 * _rd6 + (_rd3 * _rd5 - _rd1 * _rd7));
        dd[2] = 2.0 * (_rd0 * _rd5 - _rd1 * _rd4 + (_rd3 * _rd6 - _rd2 * _rd7));
        dd[3] = _rd0;
        dd[4] = _rd1;
        dd[5] = _rd2;
        dd[6] = _rd3;
        return dest;
    }

    private DoubleTransform toTransform_mulAdd_narrow(@Mutated DoubleTransform dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleTransformImpl) dest).data;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = 2.0 * (_rd1 * _rd6 - _rd2 * _rd5 + (_rd3 * _rd4 - _rd0 * _rd7));
        dd[1] = 2.0 * (_rd2 * _rd4 - _rd0 * _rd6 + (_rd3 * _rd5 - _rd1 * _rd7));
        dd[2] = 2.0 * (_rd0 * _rd5 - _rd1 * _rd4 + (_rd3 * _rd6 - _rd2 * _rd7));
        dd[3] = _rd0;
        dd[4] = _rd1;
        dd[5] = _rd2;
        dd[6] = _rd3;
        dd[7] = 1.0;
        dd[8] = 1.0;
        dd[9] = 1.0;
        return dest;
    }

    private DoubleDualQuat setTranslation_mulAdd_narrow(double translationX, double translationY, double translationZ, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = 0.5 * translationZ;
        double _t1 = 0.5 * translationY;
        double _t2 = 0.5 * translationX;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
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

    private DoubleDualQuat makeRotationXYZ_mulAdd_narrow(double angleX, double angleY, double angleZ) {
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
        dd[0] = _t9 * _t5 + _t10 * _t8;
        dd[1] = _t10 * _t5 - _t9 * _t8;
        dd[2] = _t11 * _t5 + _t12 * _t8;
        dd[3] = _t12 * _t5 - _t11 * _t8;
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat makeRotationXZY_mulAdd_narrow(double angleX, double angleZ, double angleY) {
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
        dd[0] = _t9 * _t5 - _t10 * _t8;
        dd[1] = _t11 * _t8 - _t12 * _t5;
        dd[2] = _t9 * _t8 + _t10 * _t5;
        dd[3] = _t12 * _t8 + _t11 * _t5;
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat makeRotationYXZ_mulAdd_narrow(double angleY, double angleX, double angleZ) {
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
        dd[0] = _t9 * _t5 + _t10 * _t8;
        dd[1] = _t10 * _t5 - _t9 * _t8;
        dd[2] = _t11 * _t8 - _t12 * _t5;
        dd[3] = _t12 * _t8 + _t11 * _t5;
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat makeRotationYZX_mulAdd_narrow(double angleY, double angleZ, double angleX) {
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
        dd[0] = _t9 * _t5 + _t10 * _t8;
        dd[1] = _t11 * _t5 + _t12 * _t8;
        dd[2] = _t12 * _t5 - _t11 * _t8;
        dd[3] = _t10 * _t5 - _t9 * _t8;
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat makeRotationZXY_mulAdd_narrow(double angleZ, double angleX, double angleY) {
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
        dd[0] = _t9 * _t5 - _t10 * _t8;
        dd[1] = _t11 * _t5 + _t12 * _t8;
        dd[2] = _t9 * _t8 + _t10 * _t5;
        dd[3] = _t12 * _t5 - _t11 * _t8;
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat makeRotationZYX_mulAdd_narrow(double angleZ, double angleY, double angleX) {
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
        dd[0] = _t9 * _t5 - _t10 * _t8;
        dd[1] = _t11 * _t8 + _t12 * _t5;
        dd[2] = _t12 * _t8 - _t11 * _t5;
        dd[3] = _t10 * _t5 + _t9 * _t8;
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat translate_mulAdd_narrow(double translationX, double translationY, double translationZ, @Mutated DoubleDualQuat dest) {
        double[] sd = this.data;
        double[] dd = ((DoubleDualQuatImpl) dest).data;
        double _t0 = -sd[2];
        double _t1 = -sd[0];
        double _t2 = -sd[1];
        double _t3 = 0.5 * translationZ;
        double _t4 = 0.5 * translationY;
        double _t5 = 0.5 * translationX;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        dd[0] = _rd0;
        dd[1] = _rd1;
        dd[2] = _rd2;
        dd[3] = _rd3;
        dd[4] = _rd1 * _t3 + (_t0 * _t4 + (_rd3 * _t5 + sd[4]));
        dd[5] = _rd3 * _t4 + (_t1 * _t3 + (_rd2 * _t5 + sd[5]));
        dd[6] = _rd0 * _t4 + (_rd3 * _t3 + (_t2 * _t5 + sd[6]));
        dd[7] = _t1 * _t5 + (_t2 * _t4 + (_t0 * _t3 + sd[7]));
        return dest;
    }

    private DoubleDualQuat makeFromMatrix_s81574d1e_1_narrow(double[] dd, double[] mData, double _t3, double _t5, double _t6, double _t7, double _t8, double _t9, double _t13, double _t14, double _t15, double _t16, double _t17, double _sp0, double _sp1, double _sp2, double _sp3) {
        if (_t13 > 0.0) {
            dd[0] = _sp0 * _t3;
            dd[1] = _sp0 * _t7;
            dd[2] = _sp0 * _t9;
            dd[3] = 0.5 * java.lang.Math.sqrt(_t14);
        } else {
            if (mData[0] > Math.max(mData[4], mData[8])) {
                dd[0] = 0.5 * java.lang.Math.sqrt(_t15);
                dd[1] = _sp3 * _t5;
                dd[2] = _sp3 * _t6;
                dd[3] = _sp3 * _t3;
            } else {
                if (mData[4] > mData[8]) {
                    dd[0] = _sp1 * _t5;
                    dd[1] = 0.5 * java.lang.Math.sqrt(_t16);
                    dd[2] = _sp1 * _t8;
                    dd[3] = _sp1 * _t7;
                } else {
                    dd[0] = _sp2 * _t6;
                    dd[1] = _sp2 * _t8;
                    dd[2] = 0.5 * java.lang.Math.sqrt(_t17);
                    dd[3] = _sp2 * _t9;
                }
            }
        }
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat makeRotationLookAlong_lh_fma_narrow(Double3R dir, Double3R up) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        double dirX = dirData[0];
        double dirY = dirData[1];
        double dirZ = dirData[2];
        double upX = upData[0];
        double upY = upData[1];
        double upZ = upData[2];
        double[] dd = this.data;
        double _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_fma_narrow(dirX, dirY, dirZ, upX, upY, upZ);
        double _t12 = 1.0 / java.lang.Math.sqrt(_t6);
        double _t21 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t30 = java.lang.Math.fma(dirZ, _t21, -dirY * _t22);
        double _t31 = java.lang.Math.fma(dirY, _t23, -(dirX * _t21));
        double _t32 = java.lang.Math.fma(dirX, _t22, -(dirZ * _t23));
        return makeRotationLookAlong_lh_s5c9915aa_1_fma_narrow(dirX, dirY, dirZ, upX, upY, upZ, dd, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t30, _t31, _t32, java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30)));
    }

    private DoubleDualQuat makeRotationLookAlong_lh_fma_narrow(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double[] dd = this.data;
        double _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_fma_narrow(dirX, dirY, dirZ, upX, upY, upZ);
        double _t12 = 1.0 / java.lang.Math.sqrt(_t6);
        double _t21 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t30 = java.lang.Math.fma(dirZ, _t21, -dirY * _t22);
        double _t31 = java.lang.Math.fma(dirY, _t23, -(dirX * _t21));
        double _t32 = java.lang.Math.fma(dirX, _t22, -(dirZ * _t23));
        return makeRotationLookAlong_lh_s5c9915aa_1_fma_narrow(dirX, dirY, dirZ, upX, upY, upZ, dd, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t30, _t31, _t32, java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30)));
    }

    private DoubleDualQuat makeRotationLookAlong_lh_fma_narrow(Double3R dir, Double3R up, double epsilon) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        double dirX = dirData[0];
        double dirY = dirData[1];
        double dirZ = dirData[2];
        double upX = upData[0];
        double upY = upData[1];
        double upZ = upData[2];
        double[] dd = this.data;
        double _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_fma_narrow(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t12 = 1.0 / java.lang.Math.sqrt(_t6);
        double _t21 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t30 = java.lang.Math.fma(dirZ, _t21, -dirY * _t22);
        double _t31 = java.lang.Math.fma(dirY, _t23, -(dirX * _t21));
        double _t32 = java.lang.Math.fma(dirX, _t22, -(dirZ * _t23));
        return makeRotationLookAlong_lh_s4c0dc561_1_fma_narrow(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dd, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t30, _t31, _t32, java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30)));
    }

    private DoubleDualQuat makeRotationLookAlong_lh_fma_narrow(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double[] dd = this.data;
        double _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_fma_narrow(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t12 = 1.0 / java.lang.Math.sqrt(_t6);
        double _t21 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t30 = java.lang.Math.fma(dirZ, _t21, -dirY * _t22);
        double _t31 = java.lang.Math.fma(dirY, _t23, -(dirX * _t21));
        double _t32 = java.lang.Math.fma(dirX, _t22, -(dirZ * _t23));
        return makeRotationLookAlong_lh_s4c0dc561_1_fma_narrow(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dd, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t30, _t31, _t32, java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30)));
    }

    private DoubleDualQuat makeRotationLookAlong_lh_mulAdd_narrow(Double3R dir, Double3R up) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        double dirX = dirData[0];
        double dirY = dirData[1];
        double dirZ = dirData[2];
        double upX = upData[0];
        double upY = upData[1];
        double upZ = upData[2];
        double[] dd = this.data;
        double _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_mulAdd_narrow(dirX, dirY, dirZ, upX, upY, upZ);
        double _t12 = 1.0 / java.lang.Math.sqrt(_t6);
        double _t21 = upY - dirY * _sp0;
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upX - dirX * _sp0;
        double _t30 = dirZ * _t21 - dirY * _t22;
        double _t31 = dirY * _t23 - dirX * _t21;
        double _t32 = dirX * _t22 - dirZ * _t23;
        return makeRotationLookAlong_lh_s5c9915aa_1_mulAdd_narrow(dirX, dirY, dirZ, upX, upY, upZ, dd, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t30, _t31, _t32, _t31 * _t31 + (_t32 * _t32 + _t30 * _t30));
    }

    private DoubleDualQuat makeRotationLookAlong_lh_mulAdd_narrow(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double[] dd = this.data;
        double _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_mulAdd_narrow(dirX, dirY, dirZ, upX, upY, upZ);
        double _t12 = 1.0 / java.lang.Math.sqrt(_t6);
        double _t21 = upY - dirY * _sp0;
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upX - dirX * _sp0;
        double _t30 = dirZ * _t21 - dirY * _t22;
        double _t31 = dirY * _t23 - dirX * _t21;
        double _t32 = dirX * _t22 - dirZ * _t23;
        return makeRotationLookAlong_lh_s5c9915aa_1_mulAdd_narrow(dirX, dirY, dirZ, upX, upY, upZ, dd, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t30, _t31, _t32, _t31 * _t31 + (_t32 * _t32 + _t30 * _t30));
    }

    private DoubleDualQuat makeRotationLookAlong_lh_mulAdd_narrow(Double3R dir, Double3R up, double epsilon) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        double dirX = dirData[0];
        double dirY = dirData[1];
        double dirZ = dirData[2];
        double upX = upData[0];
        double upY = upData[1];
        double upZ = upData[2];
        double[] dd = this.data;
        double _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_mulAdd_narrow(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t12 = 1.0 / java.lang.Math.sqrt(_t6);
        double _t21 = upY - dirY * _sp0;
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upX - dirX * _sp0;
        double _t30 = dirZ * _t21 - dirY * _t22;
        double _t31 = dirY * _t23 - dirX * _t21;
        double _t32 = dirX * _t22 - dirZ * _t23;
        return makeRotationLookAlong_lh_s4c0dc561_1_mulAdd_narrow(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dd, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t30, _t31, _t32, _t31 * _t31 + (_t32 * _t32 + _t30 * _t30));
    }

    private DoubleDualQuat makeRotationLookAlong_lh_mulAdd_narrow(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double[] dd = this.data;
        double _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_mulAdd_narrow(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t12 = 1.0 / java.lang.Math.sqrt(_t6);
        double _t21 = upY - dirY * _sp0;
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upX - dirX * _sp0;
        double _t30 = dirZ * _t21 - dirY * _t22;
        double _t31 = dirY * _t23 - dirX * _t21;
        double _t32 = dirX * _t22 - dirZ * _t23;
        return makeRotationLookAlong_lh_s4c0dc561_1_mulAdd_narrow(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dd, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t30, _t31, _t32, _t31 * _t31 + (_t32 * _t32 + _t30 * _t30));
    }

    private DoubleDualQuat makeRotationLookAlong_rh_fma_narrow(Double3R dir, Double3R up) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        double dirX = dirData[0];
        double dirY = dirData[1];
        double dirZ = dirData[2];
        double upX = upData[0];
        double upY = upData[1];
        double upZ = upData[2];
        double[] dd = this.data;
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_fma_narrow(dirX, dirY, dirZ, upX, upY, upZ);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t31 = java.lang.Math.fma(dirY, _t22, -(dirZ * _t23));
        double _t32 = java.lang.Math.fma(dirX, _t23, -(dirY * _t24));
        double _t33 = java.lang.Math.fma(dirZ, _t24, -dirX * _t22);
        return makeRotationLookAlong_rh_sf0b2d43c_1_fma_narrow(dirX, dirY, dirZ, upX, upY, upZ, dd, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0), _t31, _t32, _t33, java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33)));
    }

    private DoubleDualQuat makeRotationLookAlong_rh_fma_narrow(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double[] dd = this.data;
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_fma_narrow(dirX, dirY, dirZ, upX, upY, upZ);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t31 = java.lang.Math.fma(dirY, _t22, -(dirZ * _t23));
        double _t32 = java.lang.Math.fma(dirX, _t23, -(dirY * _t24));
        double _t33 = java.lang.Math.fma(dirZ, _t24, -dirX * _t22);
        return makeRotationLookAlong_rh_sf0b2d43c_1_fma_narrow(dirX, dirY, dirZ, upX, upY, upZ, dd, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0), _t31, _t32, _t33, java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33)));
    }

    private DoubleDualQuat makeRotationLookAlong_rh_fma_narrow(Double3R dir, Double3R up, double epsilon) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        double dirX = dirData[0];
        double dirY = dirData[1];
        double dirZ = dirData[2];
        double upX = upData[0];
        double upY = upData[1];
        double upZ = upData[2];
        double[] dd = this.data;
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_fma_narrow(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t31 = java.lang.Math.fma(dirY, _t22, -(dirZ * _t23));
        double _t32 = java.lang.Math.fma(dirX, _t23, -(dirY * _t24));
        double _t33 = java.lang.Math.fma(dirZ, _t24, -dirX * _t22);
        return makeRotationLookAlong_rh_sacb5e2cf_1_fma_narrow(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dd, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0), _t31, _t32, _t33, java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33)));
    }

    private DoubleDualQuat makeRotationLookAlong_rh_fma_narrow(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double[] dd = this.data;
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_fma_narrow(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t31 = java.lang.Math.fma(dirY, _t22, -(dirZ * _t23));
        double _t32 = java.lang.Math.fma(dirX, _t23, -(dirY * _t24));
        double _t33 = java.lang.Math.fma(dirZ, _t24, -dirX * _t22);
        return makeRotationLookAlong_rh_sacb5e2cf_1_fma_narrow(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dd, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0), _t31, _t32, _t33, java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33)));
    }

    private DoubleDualQuat makeRotationLookAlong_rh_mulAdd_narrow(Double3R dir, Double3R up) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        double dirX = dirData[0];
        double dirY = dirData[1];
        double dirZ = dirData[2];
        double upX = upData[0];
        double upY = upData[1];
        double upZ = upData[2];
        double[] dd = this.data;
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_mulAdd_narrow(dirX, dirY, dirZ, upX, upY, upZ);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upY - dirY * _sp0;
        double _t24 = upX - dirX * _sp0;
        double _t31 = dirY * _t22 - dirZ * _t23;
        double _t32 = dirX * _t23 - dirY * _t24;
        double _t33 = dirZ * _t24 - dirX * _t22;
        return makeRotationLookAlong_rh_sf0b2d43c_1_mulAdd_narrow(dirX, dirY, dirZ, upX, upY, upZ, dd, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0, _t31, _t32, _t33, _t32 * _t32 + (_t31 * _t31 + _t33 * _t33));
    }

    private DoubleDualQuat makeRotationLookAlong_rh_mulAdd_narrow(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double[] dd = this.data;
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_mulAdd_narrow(dirX, dirY, dirZ, upX, upY, upZ);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upY - dirY * _sp0;
        double _t24 = upX - dirX * _sp0;
        double _t31 = dirY * _t22 - dirZ * _t23;
        double _t32 = dirX * _t23 - dirY * _t24;
        double _t33 = dirZ * _t24 - dirX * _t22;
        return makeRotationLookAlong_rh_sf0b2d43c_1_mulAdd_narrow(dirX, dirY, dirZ, upX, upY, upZ, dd, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0, _t31, _t32, _t33, _t32 * _t32 + (_t31 * _t31 + _t33 * _t33));
    }

    private DoubleDualQuat makeRotationLookAlong_rh_mulAdd_narrow(Double3R dir, Double3R up, double epsilon) {
        double[] dirData = ((Double3Impl) dir).data;
        double[] upData = ((Double3Impl) up).data;
        double dirX = dirData[0];
        double dirY = dirData[1];
        double dirZ = dirData[2];
        double upX = upData[0];
        double upY = upData[1];
        double upZ = upData[2];
        double[] dd = this.data;
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_mulAdd_narrow(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upY - dirY * _sp0;
        double _t24 = upX - dirX * _sp0;
        double _t31 = dirY * _t22 - dirZ * _t23;
        double _t32 = dirX * _t23 - dirY * _t24;
        double _t33 = dirZ * _t24 - dirX * _t22;
        return makeRotationLookAlong_rh_sacb5e2cf_1_mulAdd_narrow(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dd, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0, _t31, _t32, _t33, _t32 * _t32 + (_t31 * _t31 + _t33 * _t33));
    }

    private DoubleDualQuat makeRotationLookAlong_rh_mulAdd_narrow(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double[] dd = this.data;
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_mulAdd_narrow(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upY - dirY * _sp0;
        double _t24 = upX - dirX * _sp0;
        double _t31 = dirY * _t22 - dirZ * _t23;
        double _t32 = dirX * _t23 - dirY * _t24;
        double _t33 = dirZ * _t24 - dirX * _t22;
        return makeRotationLookAlong_rh_sacb5e2cf_1_mulAdd_narrow(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dd, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0, _t31, _t32, _t33, _t32 * _t32 + (_t31 * _t31 + _t33 * _t33));
    }

    private DoubleDualQuat makeRotationLookAlong_lh_degenerate_fma_narrow(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t16 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        double _t18, _t19, _t20, _t21, _t22, _t23, _t24;
        if (_t16 == 0.0) {
            _t18 = 1.0;
            _t19 = 0.0;
            _t20 = 1.0;
            _t21 = 0.0;
            _t22 = 0.0;
            _t23 = 0.0;
            _t24 = 1.0;
        } else {
            _t18 = _t8;
            _t19 = upX * _t1;
            _t20 = upY * _t1;
            _t21 = _t9;
            _t22 = _t10;
            _t23 = upZ * _t1;
            _t24 = 1.0 / java.lang.Math.sqrt(_t16);
        }
        double _t27 = _t21 * _t24;
        double _t28 = _t24 * _t18;
        double _t29 = java.lang.Math.abs(_t27);
        double _t30 = java.lang.Math.abs(_t28);
        double _t33 = detCold(_t19, _t20, _t21, _t22);
        double _t34 = detCold(_t23, _t19, _t18, _t21);
        double _t35 = detCold(_t20, _t23, _t22, _t18);
        return makeRotationLookAlong_lh_degenerate_s4577925b_1_fma_narrow(this.data, _t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(-_t24, _t18, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
    }

    private DoubleDualQuat makeRotationLookAlong_lh_degenerate_fma_narrow(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t16 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        double _t18, _t19, _t20, _t21, _t22, _t23, _t24;
        if (_t16 == 0.0) {
            _t18 = 1.0;
            _t19 = 0.0;
            _t20 = 1.0;
            _t21 = 0.0;
            _t22 = 0.0;
            _t23 = 0.0;
            _t24 = 1.0;
        } else {
            _t18 = _t8;
            _t19 = upX * _t1;
            _t20 = upY * _t1;
            _t21 = _t9;
            _t22 = _t10;
            _t23 = upZ * _t1;
            _t24 = 1.0 / java.lang.Math.sqrt(_t16);
        }
        double _t27 = _t21 * _t24;
        double _t28 = _t24 * _t18;
        double _t29 = java.lang.Math.abs(_t27);
        double _t30 = java.lang.Math.abs(_t28);
        double _t33 = detCold(_t19, _t20, _t21, _t22);
        double _t34 = detCold(_t23, _t19, _t18, _t21);
        double _t35 = detCold(_t20, _t23, _t22, _t18);
        return makeRotationLookAlong_lh_degenerate_s76e68778_1_fma_narrow(epsilon, this.data, _t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(-_t24, _t18, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
    }

    private DoubleDualQuat makeRotationLookAlong_lh_s5c9915aa_1_fma_narrow(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double[] dd, double _t1, double _t7, double _t12, double _t13, double _t14, double _t15, double _t30, double _t31, double _t32, double _t35) {
        if (!(_t35 > java.lang.Math.fma(java.lang.Math.fma(_t7, _t7, _t35), 1.0097419586828951E-28, 2.2250738585072014E-308) && _t35 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_fma_narrow(dirX, dirY, dirZ, upX, upY, upZ);
        double _t39 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t40 = _t30 * _t39;
        double _t41 = _t31 * _t39;
        double _t42 = _t32 * _t39;
        double _t57 = java.lang.Math.fma(_t14, _t42, -(_t15 * _t40));
        double _t59 = java.lang.Math.fma(_t15, _t41, -(_t13 * _t42));
        double _t70 = java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(dirZ, _t12, 1.0))));
        return makeRotationLookAlong_lh_s5c9915aa_2_fma_narrow(dirZ, dd, _t1, _t12, _t13, _t14, _t30, _t39, _t40, _t41, java.lang.Math.fma(-_t30, _t39, 1.0), java.lang.Math.fma(dirX, _t12, _t41), java.lang.Math.fma(_t31, _t39, -_t14), java.lang.Math.fma(_t13, _t40, -(_t14 * _t41)), java.lang.Math.fma(dirY, _t12, _t57), java.lang.Math.fma(dirY, _t12, -_t57), java.lang.Math.fma(_t32, _t39, _t59), java.lang.Math.fma(-_t32, _t39, _t59), _t70, 0.5 / java.lang.Math.sqrt(_t70), java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(_t1, _t12, 1.0)))));
    }

    private DoubleDualQuat makeRotationLookAlong_lh_s4c0dc561_1_fma_narrow(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, double[] dd, double _t1, double _t7, double _t12, double _t13, double _t14, double _t15, double _t30, double _t31, double _t32, double _t35) {
        if (!(_t35 > java.lang.Math.fma(epsilon + 5.048709793414476E-29, java.lang.Math.fma(_t7, _t7, _t35), 2.2250738585072014E-308))) return makeRotationLookAlong_lh_degenerate_fma_narrow(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t39 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t40 = _t30 * _t39;
        double _t41 = _t31 * _t39;
        double _t42 = _t32 * _t39;
        double _t43 = java.lang.Math.fma(-_t30, _t39, 1.0);
        double _t57 = java.lang.Math.fma(_t14, _t42, -(_t15 * _t40));
        double _t59 = java.lang.Math.fma(_t15, _t41, -(_t13 * _t42));
        double _t70 = java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(dirZ, _t12, 1.0))));
        return makeRotationLookAlong_lh_s4c0dc561_2_fma_narrow(dirZ, dd, _t1, _t12, _t13, _t14, _t30, _t39, _t40, _t41, _t43, java.lang.Math.fma(dirX, _t12, _t41), java.lang.Math.fma(_t31, _t39, -_t14), java.lang.Math.fma(_t13, _t40, -(_t14 * _t41)), java.lang.Math.fma(dirY, _t12, _t57), java.lang.Math.fma(dirY, _t12, -_t57), java.lang.Math.fma(_t32, _t39, _t59), java.lang.Math.fma(-_t32, _t39, _t59), _t70, 0.5 / java.lang.Math.sqrt(_t70), java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(_t1, _t12, 1.0)))), java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, _t43))));
    }

    private DoubleDualQuat makeRotationLookAlong_lh_degenerate_mulAdd_narrow(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t16 = _t8 * _t8 + (_t9 * _t9 + _t10 * _t10);
        double _t18, _t19, _t20, _t21, _t22, _t23, _t24;
        if (_t16 == 0.0) {
            _t18 = 1.0;
            _t19 = 0.0;
            _t20 = 1.0;
            _t21 = 0.0;
            _t22 = 0.0;
            _t23 = 0.0;
            _t24 = 1.0;
        } else {
            _t18 = _t8;
            _t19 = upX * _t1;
            _t20 = upY * _t1;
            _t21 = _t9;
            _t22 = _t10;
            _t23 = upZ * _t1;
            _t24 = 1.0 / java.lang.Math.sqrt(_t16);
        }
        double _t27 = _t21 * _t24;
        double _t28 = _t24 * _t18;
        double _t29 = java.lang.Math.abs(_t27);
        double _t30 = java.lang.Math.abs(_t28);
        double _t33 = detCold(_t19, _t20, _t21, _t22);
        double _t34 = detCold(_t23, _t19, _t18, _t21);
        double _t35 = detCold(_t20, _t23, _t22, _t18);
        return makeRotationLookAlong_lh_degenerate_s4577925b_1_mulAdd_narrow(this.data, _t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, 1.0 - _t24 * _t18, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    private DoubleDualQuat makeRotationLookAlong_lh_degenerate_mulAdd_narrow(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t16 = _t8 * _t8 + (_t9 * _t9 + _t10 * _t10);
        double _t18, _t19, _t20, _t21, _t22, _t23, _t24;
        if (_t16 == 0.0) {
            _t18 = 1.0;
            _t19 = 0.0;
            _t20 = 1.0;
            _t21 = 0.0;
            _t22 = 0.0;
            _t23 = 0.0;
            _t24 = 1.0;
        } else {
            _t18 = _t8;
            _t19 = upX * _t1;
            _t20 = upY * _t1;
            _t21 = _t9;
            _t22 = _t10;
            _t23 = upZ * _t1;
            _t24 = 1.0 / java.lang.Math.sqrt(_t16);
        }
        double _t27 = _t21 * _t24;
        double _t28 = _t24 * _t18;
        double _t29 = java.lang.Math.abs(_t27);
        double _t30 = java.lang.Math.abs(_t28);
        double _t33 = detCold(_t19, _t20, _t21, _t22);
        double _t34 = detCold(_t23, _t19, _t18, _t21);
        double _t35 = detCold(_t20, _t23, _t22, _t18);
        return makeRotationLookAlong_lh_degenerate_s76e68778_1_mulAdd_narrow(epsilon, this.data, _t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, 1.0 - _t24 * _t18, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    private DoubleDualQuat makeRotationLookAlong_lh_s5c9915aa_1_mulAdd_narrow(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double[] dd, double _t1, double _t7, double _t12, double _t13, double _t14, double _t15, double _t30, double _t31, double _t32, double _t35) {
        if (!(_t35 > (_t7 * _t7 + _t35) * 1.0097419586828951E-28 + 2.2250738585072014E-308 && _t35 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_mulAdd_narrow(dirX, dirY, dirZ, upX, upY, upZ);
        double _t39 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t40 = _t30 * _t39;
        double _t41 = _t31 * _t39;
        double _t42 = _t32 * _t39;
        double _t57 = _t14 * _t42 - _t15 * _t40;
        double _t59 = _t15 * _t41 - _t13 * _t42;
        double _t70 = _t13 * _t40 + (_t30 * _t39 + (dirZ * _t12 + 1.0) - _t14 * _t41);
        return makeRotationLookAlong_lh_s5c9915aa_2_mulAdd_narrow(dirZ, dd, _t1, _t12, _t13, _t14, _t30, _t39, _t40, _t41, 1.0 - _t30 * _t39, dirX * _t12 + _t41, _t31 * _t39 - _t14, _t13 * _t40 - _t14 * _t41, dirY * _t12 + _t57, dirY * _t12 - _t57, _t32 * _t39 + _t59, _t59 - _t32 * _t39, _t70, 0.5 / java.lang.Math.sqrt(_t70), _t30 * _t39 + (_t14 * _t41 + (_t1 * _t12 + 1.0) - _t13 * _t40));
    }

    private DoubleDualQuat makeRotationLookAlong_lh_s4c0dc561_1_mulAdd_narrow(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, double[] dd, double _t1, double _t7, double _t12, double _t13, double _t14, double _t15, double _t30, double _t31, double _t32, double _t35) {
        if (!(_t35 > (epsilon + 5.048709793414476E-29) * (_t7 * _t7 + _t35) + 2.2250738585072014E-308)) return makeRotationLookAlong_lh_degenerate_mulAdd_narrow(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t39 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t40 = _t30 * _t39;
        double _t41 = _t31 * _t39;
        double _t42 = _t32 * _t39;
        double _t43 = 1.0 - _t30 * _t39;
        double _t57 = _t14 * _t42 - _t15 * _t40;
        double _t59 = _t15 * _t41 - _t13 * _t42;
        double _t70 = _t13 * _t40 + (_t30 * _t39 + (dirZ * _t12 + 1.0) - _t14 * _t41);
        return makeRotationLookAlong_lh_s4c0dc561_2_mulAdd_narrow(dirZ, dd, _t1, _t12, _t13, _t14, _t30, _t39, _t40, _t41, _t43, dirX * _t12 + _t41, _t31 * _t39 - _t14, _t13 * _t40 - _t14 * _t41, dirY * _t12 + _t57, dirY * _t12 - _t57, _t32 * _t39 + _t59, _t59 - _t32 * _t39, _t70, 0.5 / java.lang.Math.sqrt(_t70), _t30 * _t39 + (_t14 * _t41 + (_t1 * _t12 + 1.0) - _t13 * _t40), dirZ * _t12 + (_t14 * _t41 + _t43 - _t13 * _t40));
    }

    private DoubleDualQuat makeRotationLookAlong_rh_degenerate_fma_narrow(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t16 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        double _t18, _t19, _t20, _t21, _t22, _t23, _t24;
        if (_t16 == 0.0) {
            _t18 = -1.0;
            _t19 = 0.0;
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 1.0;
            _t23 = 0.0;
            _t24 = 1.0;
        } else {
            _t18 = _t8;
            _t19 = _t9;
            _t20 = _t10;
            _t21 = upX * _t1;
            _t22 = upY * _t1;
            _t23 = upZ * _t1;
            _t24 = 1.0 / java.lang.Math.sqrt(_t16);
        }
        double _t27 = _t19 * _t24;
        double _t28 = _t18 * _t24;
        double _t29 = java.lang.Math.abs(_t27);
        double _t30 = java.lang.Math.abs(_t28);
        double _t33 = detCold(_t19, _t20, _t21, _t22);
        double _t34 = detCold(_t18, _t19, _t23, _t21);
        double _t35 = detCold(_t20, _t18, _t22, _t23);
        return makeRotationLookAlong_rh_degenerate_sbd49e209_1_fma_narrow(this.data, _t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(_t18, _t24, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
    }

    private DoubleDualQuat makeRotationLookAlong_rh_degenerate_fma_narrow(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t16 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        double _t18, _t19, _t20, _t21, _t22, _t23, _t24;
        if (_t16 == 0.0) {
            _t18 = -1.0;
            _t19 = 0.0;
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 1.0;
            _t23 = 0.0;
            _t24 = 1.0;
        } else {
            _t18 = _t8;
            _t19 = _t9;
            _t20 = _t10;
            _t21 = upX * _t1;
            _t22 = upY * _t1;
            _t23 = upZ * _t1;
            _t24 = 1.0 / java.lang.Math.sqrt(_t16);
        }
        double _t27 = _t19 * _t24;
        double _t28 = _t18 * _t24;
        double _t29 = java.lang.Math.abs(_t27);
        double _t30 = java.lang.Math.abs(_t28);
        double _t33 = detCold(_t19, _t20, _t21, _t22);
        double _t34 = detCold(_t18, _t19, _t23, _t21);
        double _t35 = detCold(_t20, _t18, _t22, _t23);
        return makeRotationLookAlong_rh_degenerate_sf59a41da_1_fma_narrow(epsilon, this.data, _t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(_t18, _t24, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
    }

    private DoubleDualQuat makeRotationLookAlong_rh_sf0b2d43c_1_fma_narrow(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double[] dd, double _t0, double _t8, double _t13, double _t14, double _t15, double _t16, double _t17, double _t31, double _t32, double _t33, double _t36) {
        if (!(_t36 > java.lang.Math.fma(java.lang.Math.fma(_t8, _t8, _t36), 1.0097419586828951E-28, 2.2250738585072014E-308) && _t36 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_fma_narrow(dirX, dirY, dirZ, upX, upY, upZ);
        double _t40 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t41 = _t32 * _t40;
        double _t42 = _t31 * _t40;
        double _t43 = _t33 * _t40;
        double _t58 = java.lang.Math.fma(_t16, _t42, -_t14 * _t43);
        double _t59 = java.lang.Math.fma(_t15, _t43, -_t16 * _t41);
        double _t71 = java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, _t17)));
        double _t72 = java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t0, _t13, 1.0))));
        return makeRotationLookAlong_rh_sf0b2d43c_2_fma_narrow(dd, _t0, _t13, _t14, _t15, _t31, _t40, _t41, _t42, java.lang.Math.fma(dirX, _t13, _t41), java.lang.Math.fma(_t32, _t40, -_t14), java.lang.Math.fma(_t14, _t41, -_t15 * _t42), java.lang.Math.fma(-dirY, _t13, _t58), -_t16 - _t58, java.lang.Math.fma(_t33, _t40, _t59), java.lang.Math.fma(-_t33, _t40, _t59), _t71, _t72, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(-_t31, _t40, _t17))), 0.5 / java.lang.Math.sqrt(_t71), 0.5 / java.lang.Math.sqrt(_t72));
    }

    private DoubleDualQuat makeRotationLookAlong_rh_sacb5e2cf_1_fma_narrow(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, double[] dd, double _t0, double _t8, double _t13, double _t14, double _t15, double _t16, double _t17, double _t31, double _t32, double _t33, double _t36) {
        if (!(_t36 > java.lang.Math.fma(epsilon + 5.048709793414476E-29, java.lang.Math.fma(_t8, _t8, _t36), 2.2250738585072014E-308))) return makeRotationLookAlong_rh_degenerate_fma_narrow(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t40 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t41 = _t32 * _t40;
        double _t42 = _t31 * _t40;
        double _t43 = _t33 * _t40;
        double _t58 = java.lang.Math.fma(_t16, _t42, -_t14 * _t43);
        double _t59 = java.lang.Math.fma(_t15, _t43, -_t16 * _t41);
        double _t71 = java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, _t17)));
        double _t72 = java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t0, _t13, 1.0))));
        return makeRotationLookAlong_rh_sf0b2d43c_2_fma_narrow(dd, _t0, _t13, _t14, _t15, _t31, _t40, _t41, _t42, java.lang.Math.fma(dirX, _t13, _t41), java.lang.Math.fma(_t32, _t40, -_t14), java.lang.Math.fma(_t14, _t41, -_t15 * _t42), java.lang.Math.fma(-dirY, _t13, _t58), -_t16 - _t58, java.lang.Math.fma(_t33, _t40, _t59), java.lang.Math.fma(-_t33, _t40, _t59), _t71, _t72, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(-_t31, _t40, _t17))), 0.5 / java.lang.Math.sqrt(_t71), 0.5 / java.lang.Math.sqrt(_t72));
    }

    private DoubleDualQuat makeRotationLookAlong_rh_degenerate_mulAdd_narrow(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t16 = _t8 * _t8 + (_t9 * _t9 + _t10 * _t10);
        double _t18, _t19, _t20, _t21, _t22, _t23, _t24;
        if (_t16 == 0.0) {
            _t18 = -1.0;
            _t19 = 0.0;
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 1.0;
            _t23 = 0.0;
            _t24 = 1.0;
        } else {
            _t18 = _t8;
            _t19 = _t9;
            _t20 = _t10;
            _t21 = upX * _t1;
            _t22 = upY * _t1;
            _t23 = upZ * _t1;
            _t24 = 1.0 / java.lang.Math.sqrt(_t16);
        }
        double _t27 = _t19 * _t24;
        double _t28 = _t18 * _t24;
        double _t29 = java.lang.Math.abs(_t27);
        double _t30 = java.lang.Math.abs(_t28);
        double _t33 = detCold(_t19, _t20, _t21, _t22);
        double _t34 = detCold(_t18, _t19, _t23, _t21);
        double _t35 = detCold(_t20, _t18, _t22, _t23);
        return makeRotationLookAlong_rh_degenerate_sbd49e209_1_mulAdd_narrow(this.data, _t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, _t18 * _t24 + 1.0, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    private DoubleDualQuat makeRotationLookAlong_rh_degenerate_mulAdd_narrow(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t16 = _t8 * _t8 + (_t9 * _t9 + _t10 * _t10);
        double _t18, _t19, _t20, _t21, _t22, _t23, _t24;
        if (_t16 == 0.0) {
            _t18 = -1.0;
            _t19 = 0.0;
            _t20 = 0.0;
            _t21 = 0.0;
            _t22 = 1.0;
            _t23 = 0.0;
            _t24 = 1.0;
        } else {
            _t18 = _t8;
            _t19 = _t9;
            _t20 = _t10;
            _t21 = upX * _t1;
            _t22 = upY * _t1;
            _t23 = upZ * _t1;
            _t24 = 1.0 / java.lang.Math.sqrt(_t16);
        }
        double _t27 = _t19 * _t24;
        double _t28 = _t18 * _t24;
        double _t29 = java.lang.Math.abs(_t27);
        double _t30 = java.lang.Math.abs(_t28);
        double _t33 = detCold(_t19, _t20, _t21, _t22);
        double _t34 = detCold(_t18, _t19, _t23, _t21);
        double _t35 = detCold(_t20, _t18, _t22, _t23);
        return makeRotationLookAlong_rh_degenerate_sf59a41da_1_mulAdd_narrow(epsilon, this.data, _t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, _t18 * _t24 + 1.0, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    private DoubleDualQuat makeRotationLookAlong_rh_sf0b2d43c_1_mulAdd_narrow(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double[] dd, double _t0, double _t8, double _t13, double _t14, double _t15, double _t16, double _t17, double _t31, double _t32, double _t33, double _t36) {
        if (!(_t36 > (_t8 * _t8 + _t36) * 1.0097419586828951E-28 + 2.2250738585072014E-308 && _t36 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_mulAdd_narrow(dirX, dirY, dirZ, upX, upY, upZ);
        double _t40 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t41 = _t32 * _t40;
        double _t42 = _t31 * _t40;
        double _t43 = _t33 * _t40;
        double _t58 = _t16 * _t42 - _t14 * _t43;
        double _t59 = _t15 * _t43 - _t16 * _t41;
        double _t71 = _t31 * _t40 + (_t15 * _t42 + _t17 - _t14 * _t41);
        double _t72 = _t14 * _t41 + (_t31 * _t40 + (_t0 * _t13 + 1.0) - _t15 * _t42);
        return makeRotationLookAlong_rh_sf0b2d43c_2_mulAdd_narrow(dd, _t0, _t13, _t14, _t15, _t31, _t40, _t41, _t42, dirX * _t13 + _t41, _t32 * _t40 - _t14, _t14 * _t41 - _t15 * _t42, _t58 - dirY * _t13, -_t16 - _t58, _t33 * _t40 + _t59, _t59 - _t33 * _t40, _t71, _t72, _t14 * _t41 + (_t17 - _t31 * _t40 - _t15 * _t42), 0.5 / java.lang.Math.sqrt(_t71), 0.5 / java.lang.Math.sqrt(_t72));
    }

    private DoubleDualQuat makeRotationLookAlong_rh_sacb5e2cf_1_mulAdd_narrow(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, double[] dd, double _t0, double _t8, double _t13, double _t14, double _t15, double _t16, double _t17, double _t31, double _t32, double _t33, double _t36) {
        if (!(_t36 > (epsilon + 5.048709793414476E-29) * (_t8 * _t8 + _t36) + 2.2250738585072014E-308)) return makeRotationLookAlong_rh_degenerate_mulAdd_narrow(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t40 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t41 = _t32 * _t40;
        double _t42 = _t31 * _t40;
        double _t43 = _t33 * _t40;
        double _t58 = _t16 * _t42 - _t14 * _t43;
        double _t59 = _t15 * _t43 - _t16 * _t41;
        double _t71 = _t31 * _t40 + (_t15 * _t42 + _t17 - _t14 * _t41);
        double _t72 = _t14 * _t41 + (_t31 * _t40 + (_t0 * _t13 + 1.0) - _t15 * _t42);
        return makeRotationLookAlong_rh_sf0b2d43c_2_mulAdd_narrow(dd, _t0, _t13, _t14, _t15, _t31, _t40, _t41, _t42, dirX * _t13 + _t41, _t32 * _t40 - _t14, _t14 * _t41 - _t15 * _t42, _t58 - dirY * _t13, -_t16 - _t58, _t33 * _t40 + _t59, _t59 - _t33 * _t40, _t71, _t72, _t14 * _t41 + (_t17 - _t31 * _t40 - _t15 * _t42), 0.5 / java.lang.Math.sqrt(_t71), 0.5 / java.lang.Math.sqrt(_t72));
    }

    private DoubleDualQuat makeRotationLookAlong_lh_degenerate_s4577925b_1_fma_narrow(double[] dd, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
        double _t48, _t49, _t50, _t52;
        if (_t46 <= _t16 * java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t19, _t19, _t20 * _t20)) * 5.048709793414476E-29) {
            if (_t29 > _t30) {
                _t48 = 0.0;
                _t49 = -_t26;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t26, _t26, _t43 * _t43));
            } else {
                _t48 = _t26;
                _t49 = 0.0;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t26, _t26, _t43 * _t43));
            }
        } else {
            _t48 = _t33;
            _t49 = _t35;
            _t50 = _t34;
            _t52 = 1.0 / java.lang.Math.sqrt(_t46);
        }
        double _t53 = _t52 * _t48;
        double _t54 = _t52 * _t49;
        double _t56 = _t52 * _t50;
        double _t73 = java.lang.Math.fma(_t56, _t27, -(_t54 * _t26));
        double _t81 = java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(_t24, _t18, 1.0))));
        return makeRotationLookAlong_lh_degenerate_s4577925b_2_fma_narrow(dd, _t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), java.lang.Math.fma(_t54, _t28, -(_t53 * _t27)), java.lang.Math.fma(_t53, _t26, -(_t56 * _t28)), java.lang.Math.fma(_t22, _t24, _t73), java.lang.Math.fma(_t22, _t24, -_t73), _t81, 0.5 / java.lang.Math.sqrt(_t81));
    }

    private DoubleDualQuat makeRotationLookAlong_lh_degenerate_s76e68778_1_fma_narrow(double epsilon, double[] dd, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
        double _t48, _t49, _t50, _t52;
        if (_t46 <= epsilon * _t16 * java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t19, _t19, _t20 * _t20))) {
            if (_t29 > _t30) {
                _t48 = 0.0;
                _t49 = -_t26;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t26, _t26, _t43 * _t43));
            } else {
                _t48 = _t26;
                _t49 = 0.0;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t26, _t26, _t43 * _t43));
            }
        } else {
            _t48 = _t33;
            _t49 = _t35;
            _t50 = _t34;
            _t52 = 1.0 / java.lang.Math.sqrt(_t46);
        }
        double _t53 = _t52 * _t48;
        double _t54 = _t52 * _t49;
        double _t56 = _t52 * _t50;
        double _t73 = java.lang.Math.fma(_t56, _t27, -(_t54 * _t26));
        double _t81 = java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(_t24, _t18, 1.0))));
        return makeRotationLookAlong_lh_degenerate_s4577925b_2_fma_narrow(dd, _t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), java.lang.Math.fma(_t54, _t28, -(_t53 * _t27)), java.lang.Math.fma(_t53, _t26, -(_t56 * _t28)), java.lang.Math.fma(_t22, _t24, _t73), java.lang.Math.fma(_t22, _t24, -_t73), _t81, 0.5 / java.lang.Math.sqrt(_t81));
    }

    private DoubleDualQuat makeRotationLookAlong_lh_s5c9915aa_2_fma_narrow(double dirZ, double[] dd, double _t1, double _t12, double _t13, double _t14, double _t30, double _t39, double _t40, double _t41, double _t43, double _t44, double _t49, double _t56, double _t61, double _t62, double _t66, double _t67, double _t70, double _sp1, double _t72) {
        double _t73 = java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, _t43)));
        double _t74 = java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t1, _t12, _t43)));
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t73);
        double _sp4 = 0.5 / java.lang.Math.sqrt(_t72);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t74);
        if (java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(_t30, _t39, _t56)) > 0.0) {
            dd[0] = _sp1 * _t62;
            dd[1] = _sp1 * _t49;
            dd[2] = _sp1 * _t67;
            dd[3] = 0.5 * java.lang.Math.sqrt(_t70);
        } else {
            if (_t40 > Math.max(_t56, _t13)) {
                dd[0] = 0.5 * java.lang.Math.sqrt(_t72);
                dd[1] = _sp4 * _t66;
                dd[2] = _sp4 * _t44;
                dd[3] = _sp4 * _t62;
            } else {
                if (_t56 > _t13) {
                    dd[0] = _sp2 * _t66;
                    dd[1] = 0.5 * java.lang.Math.sqrt(_t74);
                    dd[2] = _sp2 * _t61;
                    dd[3] = _sp2 * _t49;
                } else {
                    dd[0] = _sp3 * _t44;
                    dd[1] = _sp3 * _t61;
                    dd[2] = 0.5 * java.lang.Math.sqrt(_t73);
                    dd[3] = _sp3 * _t67;
                }
            }
        }
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat makeRotationLookAlong_lh_s4c0dc561_2_fma_narrow(double dirZ, double[] dd, double _t1, double _t12, double _t13, double _t14, double _t30, double _t39, double _t40, double _t41, double _t43, double _t44, double _t49, double _t56, double _t61, double _t62, double _t66, double _t67, double _t70, double _sp1, double _t72, double _t73) {
        double _t74 = java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t1, _t12, _t43)));
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t73);
        double _sp4 = 0.5 / java.lang.Math.sqrt(_t72);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t74);
        if (java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(_t30, _t39, _t56)) > 0.0) {
            dd[0] = _sp1 * _t62;
            dd[1] = _sp1 * _t49;
            dd[2] = _sp1 * _t67;
            dd[3] = 0.5 * java.lang.Math.sqrt(_t70);
        } else {
            if (_t40 > Math.max(_t56, _t13)) {
                dd[0] = 0.5 * java.lang.Math.sqrt(_t72);
                dd[1] = _sp4 * _t66;
                dd[2] = _sp4 * _t44;
                dd[3] = _sp4 * _t62;
            } else {
                if (_t56 > _t13) {
                    dd[0] = _sp2 * _t66;
                    dd[1] = 0.5 * java.lang.Math.sqrt(_t74);
                    dd[2] = _sp2 * _t61;
                    dd[3] = _sp2 * _t49;
                } else {
                    dd[0] = _sp3 * _t44;
                    dd[1] = _sp3 * _t61;
                    dd[2] = 0.5 * java.lang.Math.sqrt(_t73);
                    dd[3] = _sp3 * _t67;
                }
            }
        }
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat makeRotationLookAlong_lh_degenerate_s4577925b_1_mulAdd_narrow(double[] dd, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
        double _t48, _t49, _t50, _t52;
        if (_t46 <= _t16 * (_t23 * _t23 + (_t19 * _t19 + _t20 * _t20)) * 5.048709793414476E-29) {
            if (_t29 > _t30) {
                _t48 = 0.0;
                _t49 = -_t26;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(_t26 * _t26 + _t43 * _t43);
            } else {
                _t48 = _t26;
                _t49 = 0.0;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(_t26 * _t26 + _t43 * _t43);
            }
        } else {
            _t48 = _t33;
            _t49 = _t35;
            _t50 = _t34;
            _t52 = 1.0 / java.lang.Math.sqrt(_t46);
        }
        double _t53 = _t52 * _t48;
        double _t54 = _t52 * _t49;
        double _t56 = _t52 * _t50;
        double _t73 = _t56 * _t27 - _t54 * _t26;
        double _t81 = _t54 * _t28 + (_t52 * _t49 + (_t24 * _t18 + 1.0) - _t53 * _t27);
        return makeRotationLookAlong_lh_degenerate_s4577925b_2_mulAdd_narrow(dd, _t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t54 * _t28 - _t53 * _t27, _t53 * _t26 - _t56 * _t28, _t22 * _t24 + _t73, _t22 * _t24 - _t73, _t81, 0.5 / java.lang.Math.sqrt(_t81));
    }

    private DoubleDualQuat makeRotationLookAlong_lh_degenerate_s76e68778_1_mulAdd_narrow(double epsilon, double[] dd, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
        double _t48, _t49, _t50, _t52;
        if (_t46 <= epsilon * _t16 * (_t23 * _t23 + (_t19 * _t19 + _t20 * _t20))) {
            if (_t29 > _t30) {
                _t48 = 0.0;
                _t49 = -_t26;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(_t26 * _t26 + _t43 * _t43);
            } else {
                _t48 = _t26;
                _t49 = 0.0;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(_t26 * _t26 + _t43 * _t43);
            }
        } else {
            _t48 = _t33;
            _t49 = _t35;
            _t50 = _t34;
            _t52 = 1.0 / java.lang.Math.sqrt(_t46);
        }
        double _t53 = _t52 * _t48;
        double _t54 = _t52 * _t49;
        double _t56 = _t52 * _t50;
        double _t73 = _t56 * _t27 - _t54 * _t26;
        double _t81 = _t54 * _t28 + (_t52 * _t49 + (_t24 * _t18 + 1.0) - _t53 * _t27);
        return makeRotationLookAlong_lh_degenerate_s4577925b_2_mulAdd_narrow(dd, _t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t54 * _t28 - _t53 * _t27, _t53 * _t26 - _t56 * _t28, _t22 * _t24 + _t73, _t22 * _t24 - _t73, _t81, 0.5 / java.lang.Math.sqrt(_t81));
    }

    private DoubleDualQuat makeRotationLookAlong_lh_s5c9915aa_2_mulAdd_narrow(double dirZ, double[] dd, double _t1, double _t12, double _t13, double _t14, double _t30, double _t39, double _t40, double _t41, double _t43, double _t44, double _t49, double _t56, double _t61, double _t62, double _t66, double _t67, double _t70, double _sp1, double _t72) {
        double _t73 = dirZ * _t12 + (_t14 * _t41 + _t43 - _t13 * _t40);
        double _t74 = _t13 * _t40 + (_t1 * _t12 + _t43 - _t14 * _t41);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t73);
        double _sp4 = 0.5 / java.lang.Math.sqrt(_t72);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t74);
        if (dirZ * _t12 + (_t30 * _t39 + _t56) > 0.0) {
            dd[0] = _sp1 * _t62;
            dd[1] = _sp1 * _t49;
            dd[2] = _sp1 * _t67;
            dd[3] = 0.5 * java.lang.Math.sqrt(_t70);
        } else {
            if (_t40 > Math.max(_t56, _t13)) {
                dd[0] = 0.5 * java.lang.Math.sqrt(_t72);
                dd[1] = _sp4 * _t66;
                dd[2] = _sp4 * _t44;
                dd[3] = _sp4 * _t62;
            } else {
                if (_t56 > _t13) {
                    dd[0] = _sp2 * _t66;
                    dd[1] = 0.5 * java.lang.Math.sqrt(_t74);
                    dd[2] = _sp2 * _t61;
                    dd[3] = _sp2 * _t49;
                } else {
                    dd[0] = _sp3 * _t44;
                    dd[1] = _sp3 * _t61;
                    dd[2] = 0.5 * java.lang.Math.sqrt(_t73);
                    dd[3] = _sp3 * _t67;
                }
            }
        }
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat makeRotationLookAlong_lh_s4c0dc561_2_mulAdd_narrow(double dirZ, double[] dd, double _t1, double _t12, double _t13, double _t14, double _t30, double _t39, double _t40, double _t41, double _t43, double _t44, double _t49, double _t56, double _t61, double _t62, double _t66, double _t67, double _t70, double _sp1, double _t72, double _t73) {
        double _t74 = _t13 * _t40 + (_t1 * _t12 + _t43 - _t14 * _t41);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t73);
        double _sp4 = 0.5 / java.lang.Math.sqrt(_t72);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t74);
        if (dirZ * _t12 + (_t30 * _t39 + _t56) > 0.0) {
            dd[0] = _sp1 * _t62;
            dd[1] = _sp1 * _t49;
            dd[2] = _sp1 * _t67;
            dd[3] = 0.5 * java.lang.Math.sqrt(_t70);
        } else {
            if (_t40 > Math.max(_t56, _t13)) {
                dd[0] = 0.5 * java.lang.Math.sqrt(_t72);
                dd[1] = _sp4 * _t66;
                dd[2] = _sp4 * _t44;
                dd[3] = _sp4 * _t62;
            } else {
                if (_t56 > _t13) {
                    dd[0] = _sp2 * _t66;
                    dd[1] = 0.5 * java.lang.Math.sqrt(_t74);
                    dd[2] = _sp2 * _t61;
                    dd[3] = _sp2 * _t49;
                } else {
                    dd[0] = _sp3 * _t44;
                    dd[1] = _sp3 * _t61;
                    dd[2] = 0.5 * java.lang.Math.sqrt(_t73);
                    dd[3] = _sp3 * _t67;
                }
            }
        }
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat makeRotationLookAlong_rh_degenerate_sbd49e209_1_fma_narrow(double[] dd, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
        double _t48, _t49, _t50, _t52;
        if (_t46 <= _t16 * java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t21, _t21, _t22 * _t22)) * 5.048709793414476E-29) {
            if (_t29 > _t30) {
                _t48 = 0.0;
                _t49 = -_t26;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t26, _t26, _t43 * _t43));
            } else {
                _t48 = _t26;
                _t49 = 0.0;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t26, _t26, _t43 * _t43));
            }
        } else {
            _t48 = _t33;
            _t49 = _t35;
            _t50 = _t34;
            _t52 = 1.0 / java.lang.Math.sqrt(_t46);
        }
        double _t53 = _t52 * _t48;
        double _t54 = _t52 * _t49;
        double _t56 = _t52 * _t50;
        double _t73 = java.lang.Math.fma(_t54, _t26, _t56 * -_t27);
        return makeRotationLookAlong_rh_degenerate_sbd49e209_2_fma_narrow(dd, _t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), java.lang.Math.fma(_t53, _t27, _t54 * -_t28), java.lang.Math.fma(_t56, _t28, _t53 * -_t26), java.lang.Math.fma(_t20, -_t24, _t73), -_t26 - _t73, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t54, _t28, _t31))), java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t54, -_t28, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t18, _t24, 1.0)))));
    }

    private DoubleDualQuat makeRotationLookAlong_rh_degenerate_sf59a41da_1_fma_narrow(double epsilon, double[] dd, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
        double _t48, _t49, _t50, _t52;
        if (_t46 <= epsilon * _t16 * java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t21, _t21, _t22 * _t22))) {
            if (_t29 > _t30) {
                _t48 = 0.0;
                _t49 = -_t26;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t26, _t26, _t43 * _t43));
            } else {
                _t48 = _t26;
                _t49 = 0.0;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t26, _t26, _t43 * _t43));
            }
        } else {
            _t48 = _t33;
            _t49 = _t35;
            _t50 = _t34;
            _t52 = 1.0 / java.lang.Math.sqrt(_t46);
        }
        double _t53 = _t52 * _t48;
        double _t54 = _t52 * _t49;
        double _t56 = _t52 * _t50;
        double _t73 = java.lang.Math.fma(_t54, _t26, _t56 * -_t27);
        return makeRotationLookAlong_rh_degenerate_sbd49e209_2_fma_narrow(dd, _t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), java.lang.Math.fma(_t53, _t27, _t54 * -_t28), java.lang.Math.fma(_t56, _t28, _t53 * -_t26), java.lang.Math.fma(_t20, -_t24, _t73), -_t26 - _t73, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t54, _t28, _t31))), java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t54, -_t28, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t18, _t24, 1.0)))));
    }

    private DoubleDualQuat makeRotationLookAlong_rh_sf0b2d43c_2_fma_narrow(double[] dd, double _t0, double _t13, double _t14, double _t15, double _t31, double _t40, double _t41, double _t42, double _t45, double _t49, double _t57, double _t63, double _t64, double _t67, double _t68, double _t71, double _t72, double _t73, double _sp4, double _sp1) {
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t73);
        double _t77 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, java.lang.Math.fma(-_t31, _t40, 1.0))));
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t77);
        if (java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t31, _t40, _t57)) > 0.0) {
            dd[0] = _sp1 * _t64;
            dd[1] = _sp1 * _t45;
            dd[2] = _sp1 * _t68;
            dd[3] = 0.5 * java.lang.Math.sqrt(_t72);
        } else {
            if (_t42 > Math.max(_t57, -_t15)) {
                dd[0] = 0.5 * java.lang.Math.sqrt(_t71);
                dd[1] = _sp4 * _t67;
                dd[2] = _sp4 * _t49;
                dd[3] = _sp4 * _t64;
            } else {
                if (_t57 > -_t15) {
                    dd[0] = _sp2 * _t67;
                    dd[1] = 0.5 * java.lang.Math.sqrt(_t73);
                    dd[2] = _sp2 * _t63;
                    dd[3] = _sp2 * _t45;
                } else {
                    dd[0] = _sp3 * _t49;
                    dd[1] = _sp3 * _t63;
                    dd[2] = 0.5 * java.lang.Math.sqrt(_t77);
                    dd[3] = _sp3 * _t68;
                }
            }
        }
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat makeRotationLookAlong_rh_degenerate_sbd49e209_1_mulAdd_narrow(double[] dd, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
        double _t48, _t49, _t50, _t52;
        if (_t46 <= _t16 * (_t23 * _t23 + (_t21 * _t21 + _t22 * _t22)) * 5.048709793414476E-29) {
            if (_t29 > _t30) {
                _t48 = 0.0;
                _t49 = -_t26;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(_t26 * _t26 + _t43 * _t43);
            } else {
                _t48 = _t26;
                _t49 = 0.0;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(_t26 * _t26 + _t43 * _t43);
            }
        } else {
            _t48 = _t33;
            _t49 = _t35;
            _t50 = _t34;
            _t52 = 1.0 / java.lang.Math.sqrt(_t46);
        }
        double _t53 = _t52 * _t48;
        double _t54 = _t52 * _t49;
        double _t56 = _t52 * _t50;
        double _t73 = _t54 * _t26 - _t56 * _t27;
        return makeRotationLookAlong_rh_degenerate_sbd49e209_2_mulAdd_narrow(dd, _t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t53 * _t27 - _t54 * _t28, _t56 * _t28 - _t53 * _t26, _t73 - _t20 * _t24, -_t26 - _t73, _t52 * _t49 + (_t54 * _t28 + _t31 - _t53 * _t27), _t53 * _t27 + (_t52 * _t49 + (1.0 - _t18 * _t24) - _t54 * _t28));
    }

    private DoubleDualQuat makeRotationLookAlong_rh_degenerate_sf59a41da_1_mulAdd_narrow(double epsilon, double[] dd, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
        double _t48, _t49, _t50, _t52;
        if (_t46 <= epsilon * _t16 * (_t23 * _t23 + (_t21 * _t21 + _t22 * _t22))) {
            if (_t29 > _t30) {
                _t48 = 0.0;
                _t49 = -_t26;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(_t26 * _t26 + _t43 * _t43);
            } else {
                _t48 = _t26;
                _t49 = 0.0;
                _t50 = _t43;
                _t52 = 1.0 / java.lang.Math.sqrt(_t26 * _t26 + _t43 * _t43);
            }
        } else {
            _t48 = _t33;
            _t49 = _t35;
            _t50 = _t34;
            _t52 = 1.0 / java.lang.Math.sqrt(_t46);
        }
        double _t53 = _t52 * _t48;
        double _t54 = _t52 * _t49;
        double _t56 = _t52 * _t50;
        double _t73 = _t54 * _t26 - _t56 * _t27;
        return makeRotationLookAlong_rh_degenerate_sbd49e209_2_mulAdd_narrow(dd, _t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t53 * _t27 - _t54 * _t28, _t56 * _t28 - _t53 * _t26, _t73 - _t20 * _t24, -_t26 - _t73, _t52 * _t49 + (_t54 * _t28 + _t31 - _t53 * _t27), _t53 * _t27 + (_t52 * _t49 + (1.0 - _t18 * _t24) - _t54 * _t28));
    }

    private DoubleDualQuat makeRotationLookAlong_rh_sf0b2d43c_2_mulAdd_narrow(double[] dd, double _t0, double _t13, double _t14, double _t15, double _t31, double _t40, double _t41, double _t42, double _t45, double _t49, double _t57, double _t63, double _t64, double _t67, double _t68, double _t71, double _t72, double _t73, double _sp4, double _sp1) {
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t73);
        double _t77 = _t0 * _t13 + (_t15 * _t42 + (1.0 - _t31 * _t40) - _t14 * _t41);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t77);
        if (_t0 * _t13 + (_t31 * _t40 + _t57) > 0.0) {
            dd[0] = _sp1 * _t64;
            dd[1] = _sp1 * _t45;
            dd[2] = _sp1 * _t68;
            dd[3] = 0.5 * java.lang.Math.sqrt(_t72);
        } else {
            if (_t42 > Math.max(_t57, -_t15)) {
                dd[0] = 0.5 * java.lang.Math.sqrt(_t71);
                dd[1] = _sp4 * _t67;
                dd[2] = _sp4 * _t49;
                dd[3] = _sp4 * _t64;
            } else {
                if (_t57 > -_t15) {
                    dd[0] = _sp2 * _t67;
                    dd[1] = 0.5 * java.lang.Math.sqrt(_t73);
                    dd[2] = _sp2 * _t63;
                    dd[3] = _sp2 * _t45;
                } else {
                    dd[0] = _sp3 * _t49;
                    dd[1] = _sp3 * _t63;
                    dd[2] = 0.5 * java.lang.Math.sqrt(_t77);
                    dd[3] = _sp3 * _t68;
                }
            }
        }
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat makeRotationLookAlong_lh_degenerate_s4577925b_2_fma_narrow(double[] dd, double _t18, double _t24, double _t27, double _t28, double _t32, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t76, double _t77, double _t81, double _sp0) {
        double _t83 = java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t54, _t28, java.lang.Math.fma(_t53, _t27, _t32)));
        double _t84 = java.lang.Math.fma(_t24, _t18, java.lang.Math.fma(-_t54, _t28, java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t52, -_t49, 1.0))));
        double _t85 = java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t52, -_t49, _t32)));
        return makeRotationLookAlong_lh_degenerate_s4577925b_3_fma_narrow(dd, _t18, _t24, _t28, _t49, _t52, _t54, _t57, _t59, _t69, _t76, _t77, _t81, _sp0, _t83, _t84, _t85, 0.5 / java.lang.Math.sqrt(_t84), 0.5 / java.lang.Math.sqrt(_t83), 0.5 / java.lang.Math.sqrt(_t85), java.lang.Math.fma(_t52, _t50, _t72), java.lang.Math.fma(-_t52, _t50, _t72));
    }

    private DoubleDualQuat makeRotationLookAlong_lh_degenerate_s4577925b_2_mulAdd_narrow(double[] dd, double _t18, double _t24, double _t27, double _t28, double _t32, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t76, double _t77, double _t81, double _sp0) {
        double _t83 = _t52 * _t49 + (_t53 * _t27 + _t32 - _t54 * _t28);
        double _t84 = _t24 * _t18 + (_t53 * _t27 + (1.0 - _t52 * _t49) - _t54 * _t28);
        double _t85 = _t54 * _t28 + (_t32 - _t52 * _t49 - _t53 * _t27);
        return makeRotationLookAlong_lh_degenerate_s4577925b_3_mulAdd_narrow(dd, _t18, _t24, _t28, _t49, _t52, _t54, _t57, _t59, _t69, _t76, _t77, _t81, _sp0, _t83, _t84, _t85, 0.5 / java.lang.Math.sqrt(_t84), 0.5 / java.lang.Math.sqrt(_t83), 0.5 / java.lang.Math.sqrt(_t85), _t52 * _t50 + _t72, _t72 - _t52 * _t50);
    }

    private DoubleDualQuat makeRotationLookAlong_rh_degenerate_sbd49e209_2_fma_narrow(double[] dd, double _t18, double _t24, double _t27, double _t28, double _t31, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t76, double _t77, double _t81, double _t82) {
        double _t83 = java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t54, -_t28, java.lang.Math.fma(_t52, -_t49, _t31)));
        double _t87 = java.lang.Math.fma(-_t18, _t24, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(_t52, -_t49, 1.0))));
        return makeRotationLookAlong_rh_degenerate_sbd49e209_3_fma_narrow(dd, _t18, _t24, _t28, _t49, _t52, _t54, _t57, _t59, _t69, _t76, _t77, _t81, _t82, _t83, 0.5 / java.lang.Math.sqrt(_t81), 0.5 / java.lang.Math.sqrt(_t82), 0.5 / java.lang.Math.sqrt(_t83), _t87, 0.5 / java.lang.Math.sqrt(_t87), java.lang.Math.fma(_t52, _t50, _t72), java.lang.Math.fma(-_t52, _t50, _t72));
    }

    private DoubleDualQuat makeRotationLookAlong_rh_degenerate_sbd49e209_2_mulAdd_narrow(double[] dd, double _t18, double _t24, double _t27, double _t28, double _t31, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t76, double _t77, double _t81, double _t82) {
        double _t83 = _t53 * _t27 + (_t31 - _t52 * _t49 - _t54 * _t28);
        double _t87 = _t54 * _t28 + (1.0 - _t52 * _t49) - _t53 * _t27 - _t18 * _t24;
        return makeRotationLookAlong_rh_degenerate_sbd49e209_3_mulAdd_narrow(dd, _t18, _t24, _t28, _t49, _t52, _t54, _t57, _t59, _t69, _t76, _t77, _t81, _t82, _t83, 0.5 / java.lang.Math.sqrt(_t81), 0.5 / java.lang.Math.sqrt(_t82), 0.5 / java.lang.Math.sqrt(_t83), _t87, 0.5 / java.lang.Math.sqrt(_t87), _t52 * _t50 + _t72, _t72 - _t52 * _t50);
    }

    private DoubleDualQuat makeRotationLookAlong_lh_degenerate_s4577925b_3_fma_narrow(double[] dd, double _t18, double _t24, double _t28, double _t49, double _t52, double _t54, double _t57, double _t59, double _t69, double _t76, double _t77, double _t81, double _sp0, double _t83, double _t84, double _t85, double _sp2, double _sp3, double _sp1, double _t89, double _t90) {
        if (java.lang.Math.fma(_t24, _t18, java.lang.Math.fma(_t52, _t49, _t69)) > 0.0) {
            dd[0] = _sp0 * _t77;
            dd[1] = _sp0 * _t59;
            dd[2] = _sp0 * _t90;
            dd[3] = 0.5 * java.lang.Math.sqrt(_t81);
        } else {
            if (_t54 > Math.max(_t69, _t28)) {
                dd[0] = 0.5 * java.lang.Math.sqrt(_t83);
                dd[1] = _sp3 * _t89;
                dd[2] = _sp3 * _t57;
                dd[3] = _sp3 * _t77;
            } else {
                if (_t69 > _t28) {
                    dd[0] = _sp1 * _t89;
                    dd[1] = 0.5 * java.lang.Math.sqrt(_t85);
                    dd[2] = _sp1 * _t76;
                    dd[3] = _sp1 * _t59;
                } else {
                    dd[0] = _sp2 * _t57;
                    dd[1] = _sp2 * _t76;
                    dd[2] = 0.5 * java.lang.Math.sqrt(_t84);
                    dd[3] = _sp2 * _t90;
                }
            }
        }
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat makeRotationLookAlong_lh_degenerate_s4577925b_3_mulAdd_narrow(double[] dd, double _t18, double _t24, double _t28, double _t49, double _t52, double _t54, double _t57, double _t59, double _t69, double _t76, double _t77, double _t81, double _sp0, double _t83, double _t84, double _t85, double _sp2, double _sp3, double _sp1, double _t89, double _t90) {
        if (_t24 * _t18 + (_t52 * _t49 + _t69) > 0.0) {
            dd[0] = _sp0 * _t77;
            dd[1] = _sp0 * _t59;
            dd[2] = _sp0 * _t90;
            dd[3] = 0.5 * java.lang.Math.sqrt(_t81);
        } else {
            if (_t54 > Math.max(_t69, _t28)) {
                dd[0] = 0.5 * java.lang.Math.sqrt(_t83);
                dd[1] = _sp3 * _t89;
                dd[2] = _sp3 * _t57;
                dd[3] = _sp3 * _t77;
            } else {
                if (_t69 > _t28) {
                    dd[0] = _sp1 * _t89;
                    dd[1] = 0.5 * java.lang.Math.sqrt(_t85);
                    dd[2] = _sp1 * _t76;
                    dd[3] = _sp1 * _t59;
                } else {
                    dd[0] = _sp2 * _t57;
                    dd[1] = _sp2 * _t76;
                    dd[2] = 0.5 * java.lang.Math.sqrt(_t84);
                    dd[3] = _sp2 * _t90;
                }
            }
        }
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat makeRotationLookAlong_rh_degenerate_sbd49e209_3_fma_narrow(double[] dd, double _t18, double _t24, double _t28, double _t49, double _t52, double _t54, double _t57, double _t59, double _t69, double _t76, double _t77, double _t81, double _t82, double _t83, double _sp3, double _sp0, double _sp1, double _t87, double _sp2, double _t89, double _t90) {
        if (java.lang.Math.fma(_t18, -_t24, java.lang.Math.fma(_t52, _t49, _t69)) > 0.0) {
            dd[0] = _sp0 * _t77;
            dd[1] = _sp0 * _t57;
            dd[2] = _sp0 * _t90;
            dd[3] = 0.5 * java.lang.Math.sqrt(_t82);
        } else {
            if (_t54 > Math.max(_t69, -_t28)) {
                dd[0] = 0.5 * java.lang.Math.sqrt(_t81);
                dd[1] = _sp3 * _t89;
                dd[2] = _sp3 * _t59;
                dd[3] = _sp3 * _t77;
            } else {
                if (_t69 > -_t28) {
                    dd[0] = _sp1 * _t89;
                    dd[1] = 0.5 * java.lang.Math.sqrt(_t83);
                    dd[2] = _sp1 * _t76;
                    dd[3] = _sp1 * _t57;
                } else {
                    dd[0] = _sp2 * _t59;
                    dd[1] = _sp2 * _t76;
                    dd[2] = 0.5 * java.lang.Math.sqrt(_t87);
                    dd[3] = _sp2 * _t90;
                }
            }
        }
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }

    private DoubleDualQuat makeRotationLookAlong_rh_degenerate_sbd49e209_3_mulAdd_narrow(double[] dd, double _t18, double _t24, double _t28, double _t49, double _t52, double _t54, double _t57, double _t59, double _t69, double _t76, double _t77, double _t81, double _t82, double _t83, double _sp3, double _sp0, double _sp1, double _t87, double _sp2, double _t89, double _t90) {
        if (_t52 * _t49 + _t69 - _t18 * _t24 > 0.0) {
            dd[0] = _sp0 * _t77;
            dd[1] = _sp0 * _t57;
            dd[2] = _sp0 * _t90;
            dd[3] = 0.5 * java.lang.Math.sqrt(_t82);
        } else {
            if (_t54 > Math.max(_t69, -_t28)) {
                dd[0] = 0.5 * java.lang.Math.sqrt(_t81);
                dd[1] = _sp3 * _t89;
                dd[2] = _sp3 * _t59;
                dd[3] = _sp3 * _t77;
            } else {
                if (_t69 > -_t28) {
                    dd[0] = _sp1 * _t89;
                    dd[1] = 0.5 * java.lang.Math.sqrt(_t83);
                    dd[2] = _sp1 * _t76;
                    dd[3] = _sp1 * _t57;
                } else {
                    dd[0] = _sp2 * _t59;
                    dd[1] = _sp2 * _t76;
                    dd[2] = 0.5 * java.lang.Math.sqrt(_t87);
                    dd[3] = _sp2 * _t90;
                }
            }
        }
        dd[4] = 0.0;
        dd[5] = 0.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        return this;
    }
}
