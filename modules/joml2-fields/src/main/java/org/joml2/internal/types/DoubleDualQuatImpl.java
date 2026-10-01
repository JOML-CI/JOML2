// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.types;

import org.joml2.*;
import org.joml2.Math;
import org.joml2.internal.storeload.*;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;

/**
 * Generated implementation of {@link DoubleDualQuat} backed by individual scalar fields.
 * <p>
 * Not part of the public API - obtain instances through the {@link Joml} factory methods.
 */
public final class DoubleDualQuatImpl implements DoubleDualQuat {
    public double rX;
    public double rY;
    public double rZ;
    public double rW;
    public double dX;
    public double dY;
    public double dZ;
    public double dW;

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
        rW = 1;
    }

    public DoubleDualQuatImpl(double rX, double rY, double rZ, double rW, double dX, double dY, double dZ, double dW) {
        this.rX = rX;
        this.rY = rY;
        this.rZ = rZ;
        this.rW = rW;
        this.dX = dX;
        this.dY = dY;
        this.dZ = dZ;
        this.dW = dW;
    }

    public DoubleDualQuatImpl(DoubleDualQuatR src) {
        DoubleDualQuatImpl srcImpl = (DoubleDualQuatImpl) src;
        this.rX = srcImpl.rX;
        this.rY = srcImpl.rY;
        this.rZ = srcImpl.rZ;
        this.rW = srcImpl.rW;
        this.dX = srcImpl.dX;
        this.dY = srcImpl.dY;
        this.dZ = srcImpl.dZ;
        this.dW = srcImpl.dW;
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
        DoubleDualQuatImpl otherImpl = (DoubleDualQuatImpl) other;
        double otherRX = otherImpl.rX;
        double otherRY = otherImpl.rY;
        double otherRZ = otherImpl.rZ;
        double otherRW = otherImpl.rW;
        double otherDX = otherImpl.dX;
        double otherDY = otherImpl.dY;
        double otherDZ = otherImpl.dZ;
        double otherDW = otherImpl.dW;
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        d.rX = otherRX + this.rX;
        d.rY = otherRY + this.rY;
        d.rZ = otherRZ + this.rZ;
        d.rW = otherRW + this.rW;
        d.dX = otherDX + this.dX;
        d.dY = otherDY + this.dY;
        d.dZ = otherDZ + this.dZ;
        d.dW = otherDW + this.dW;
        return d;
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
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        d.rX = otherRX + this.rX;
        d.rY = otherRY + this.rY;
        d.rZ = otherRZ + this.rZ;
        d.rW = otherRW + this.rW;
        d.dX = otherDX + this.dX;
        d.dY = otherDY + this.dY;
        d.dZ = otherDZ + this.dZ;
        d.dW = otherDW + this.dW;
        return d;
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
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        d.rX = scalar * this.rX;
        d.rY = scalar * this.rY;
        d.rZ = scalar * this.rZ;
        d.rW = scalar * this.rW;
        d.dX = scalar * this.dX;
        d.dY = scalar * this.dY;
        d.dZ = scalar * this.dZ;
        d.dW = scalar * this.dW;
        return d;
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
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        d.rX = -this.rX;
        d.rY = -this.rY;
        d.rZ = -this.rZ;
        d.rW = -this.rW;
        d.dX = -this.dX;
        d.dY = -this.dY;
        d.dZ = -this.dZ;
        d.dW = -this.dW;
        return d;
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
        DoubleDualQuatImpl otherImpl = (DoubleDualQuatImpl) other;
        double otherRX = otherImpl.rX;
        double otherRY = otherImpl.rY;
        double otherRZ = otherImpl.rZ;
        double otherRW = otherImpl.rW;
        double otherDX = otherImpl.dX;
        double otherDY = otherImpl.dY;
        double otherDZ = otherImpl.dZ;
        double otherDW = otherImpl.dW;
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        d.rX = this.rX - otherRX;
        d.rY = this.rY - otherRY;
        d.rZ = this.rZ - otherRZ;
        d.rW = this.rW - otherRW;
        d.dX = this.dX - otherDX;
        d.dY = this.dY - otherDY;
        d.dZ = this.dZ - otherDZ;
        d.dW = this.dW - otherDW;
        return d;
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
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        d.rX = this.rX - otherRX;
        d.rY = this.rY - otherRY;
        d.rZ = this.rZ - otherRZ;
        d.rW = this.rW - otherRW;
        d.dX = this.dX - otherDX;
        d.dY = this.dY - otherDY;
        d.dZ = this.dZ - otherDZ;
        d.dW = this.dW - otherDW;
        return d;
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
        DoubleDualQuatImpl vImpl = (DoubleDualQuatImpl) v;
        double vRX = vImpl.rX;
        double vRY = vImpl.rY;
        double vRZ = vImpl.rZ;
        double vRW = vImpl.rW;
        double vDX = vImpl.dX;
        double vDY = vImpl.dY;
        double vDZ = vImpl.dZ;
        double vDW = vImpl.dW;
        this.rX = vRX;
        this.rY = vRY;
        this.rZ = vRZ;
        this.rW = vRW;
        this.dX = vDX;
        this.dY = vDY;
        this.dZ = vDZ;
        this.dW = vDW;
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
        this.rX = vRX;
        this.rY = vRY;
        this.rZ = vRZ;
        this.rW = vRW;
        this.dX = vDX;
        this.dY = vDY;
        this.dZ = vDZ;
        this.dW = vDW;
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
        FloatDualQuatImpl d = (FloatDualQuatImpl) dest;
        d.rX = (float) this.rX;
        d.rY = (float) this.rY;
        d.rZ = (float) this.rZ;
        d.rW = (float) this.rW;
        d.dX = (float) this.dX;
        d.dY = (float) this.dY;
        d.dZ = (float) this.dZ;
        d.dW = (float) this.dW;
        return d;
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
        DoubleRigidImpl rImpl = (DoubleRigidImpl) r;
        return makeFromRigid(rImpl.tX, rImpl.tY, rImpl.tZ, rImpl.rX, rImpl.rY, rImpl.rZ, rImpl.rW);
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
            double _t0 = 0.5 * rTZ;
            double _t1 = 0.5 * rTY;
            double _t2 = 0.5 * rTX;
            this.rX = rRX;
            this.rY = rRY;
            this.rZ = rRZ;
            this.rW = rRW;
            this.dX = java.lang.Math.fma(-rRY, _t0, java.lang.Math.fma(rRZ, _t1, rRW * _t2));
            this.dY = java.lang.Math.fma(rRX, _t0, java.lang.Math.fma(rRW, _t1, -(rRZ * _t2)));
            this.dZ = java.lang.Math.fma(rRW, _t0, java.lang.Math.fma(rRY, _t2, -(rRX * _t1)));
            this.dW = -java.lang.Math.fma(rRZ, _t0, java.lang.Math.fma(rRX, _t2, rRY * _t1));
            return this;
        } else {
            double _t0 = 0.5 * rTZ;
            double _t1 = 0.5 * rTY;
            double _t2 = 0.5 * rTX;
            this.rX = rRX;
            this.rY = rRY;
            this.rZ = rRZ;
            this.rW = rRW;
            this.dX = rRZ * _t1 + rRW * _t2 - rRY * _t0;
            this.dY = rRX * _t0 + (rRW * _t1 - rRZ * _t2);
            this.dZ = rRW * _t0 + (rRY * _t2 - rRX * _t1);
            this.dW = -(rRZ * _t0 + (rRX * _t2 + rRY * _t1));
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
        DoubleTransformImpl tImpl = (DoubleTransformImpl) t;
        return makeFromTransform(tImpl.tX, tImpl.tY, tImpl.tZ, tImpl.rX, tImpl.rY, tImpl.rZ, tImpl.rW, tImpl.sX, tImpl.sY, tImpl.sZ);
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
            double _t0 = 0.5 * tTZ;
            double _t1 = 0.5 * tTY;
            double _t2 = 0.5 * tTX;
            this.rX = tRX;
            this.rY = tRY;
            this.rZ = tRZ;
            this.rW = tRW;
            this.dX = java.lang.Math.fma(-tRY, _t0, java.lang.Math.fma(tRZ, _t1, tRW * _t2));
            this.dY = java.lang.Math.fma(tRX, _t0, java.lang.Math.fma(tRW, _t1, -(tRZ * _t2)));
            this.dZ = java.lang.Math.fma(tRW, _t0, java.lang.Math.fma(tRY, _t2, -(tRX * _t1)));
            this.dW = -java.lang.Math.fma(tRZ, _t0, java.lang.Math.fma(tRX, _t2, tRY * _t1));
            return this;
        } else {
            double _t0 = 0.5 * tTZ;
            double _t1 = 0.5 * tTY;
            double _t2 = 0.5 * tTX;
            this.rX = tRX;
            this.rY = tRY;
            this.rZ = tRZ;
            this.rW = tRW;
            this.dX = tRZ * _t1 + tRW * _t2 - tRY * _t0;
            this.dY = tRX * _t0 + (tRW * _t1 - tRZ * _t2);
            this.dZ = tRW * _t0 + (tRY * _t2 - tRX * _t1);
            this.dW = -(tRZ * _t0 + (tRX * _t2 + tRY * _t1));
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
        if (!org.joml2.internal.FmaSwitch.ON) return toRigid_mulAdd(dest);
        DoubleRigidImpl d = (DoubleRigidImpl) dest;
        d.tX = 2.0 * (java.lang.Math.fma(this.rY, this.dZ, -(this.rZ * this.dY)) + java.lang.Math.fma(this.rW, this.dX, this.rX * -this.dW));
        d.tY = 2.0 * (java.lang.Math.fma(this.rZ, this.dX, -(this.rX * this.dZ)) + java.lang.Math.fma(this.rW, this.dY, this.rY * -this.dW));
        d.tZ = 2.0 * (java.lang.Math.fma(this.rX, this.dY, -(this.rY * this.dX)) + java.lang.Math.fma(this.rW, this.dZ, this.rZ * -this.dW));
        d.rX = this.rX;
        d.rY = this.rY;
        d.rZ = this.rZ;
        d.rW = this.rW;
        return d;
    }

    /** {@code toRigid} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleRigid toRigid_mulAdd(@Mutated DoubleRigid dest) {
        DoubleRigidImpl d = (DoubleRigidImpl) dest;
        d.tX = 2.0 * (this.rY * this.dZ - this.rZ * this.dY + (this.rW * this.dX - this.rX * this.dW));
        d.tY = 2.0 * (this.rZ * this.dX - this.rX * this.dZ + (this.rW * this.dY - this.rY * this.dW));
        d.tZ = 2.0 * (this.rX * this.dY - this.rY * this.dX + (this.rW * this.dZ - this.rZ * this.dW));
        d.rX = this.rX;
        d.rY = this.rY;
        d.rZ = this.rZ;
        d.rW = this.rW;
        return d;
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
        if (!org.joml2.internal.FmaSwitch.ON) return toTransform_mulAdd(dest);
        DoubleTransformImpl d = (DoubleTransformImpl) dest;
        d.tX = 2.0 * (java.lang.Math.fma(this.rY, this.dZ, -(this.rZ * this.dY)) + java.lang.Math.fma(this.rW, this.dX, this.rX * -this.dW));
        d.tY = 2.0 * (java.lang.Math.fma(this.rZ, this.dX, -(this.rX * this.dZ)) + java.lang.Math.fma(this.rW, this.dY, this.rY * -this.dW));
        d.tZ = 2.0 * (java.lang.Math.fma(this.rX, this.dY, -(this.rY * this.dX)) + java.lang.Math.fma(this.rW, this.dZ, this.rZ * -this.dW));
        d.rX = this.rX;
        d.rY = this.rY;
        d.rZ = this.rZ;
        d.rW = this.rW;
        d.sX = 1.0;
        d.sY = 1.0;
        d.sZ = 1.0;
        return d;
    }

    /** {@code toTransform} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleTransform toTransform_mulAdd(@Mutated DoubleTransform dest) {
        DoubleTransformImpl d = (DoubleTransformImpl) dest;
        d.tX = 2.0 * (this.rY * this.dZ - this.rZ * this.dY + (this.rW * this.dX - this.rX * this.dW));
        d.tY = 2.0 * (this.rZ * this.dX - this.rX * this.dZ + (this.rW * this.dY - this.rY * this.dW));
        d.tZ = 2.0 * (this.rX * this.dY - this.rY * this.dX + (this.rW * this.dZ - this.rZ * this.dW));
        d.rX = this.rX;
        d.rY = this.rY;
        d.rZ = this.rZ;
        d.rW = this.rW;
        d.sX = 1.0;
        d.sY = 1.0;
        d.sZ = 1.0;
        return d;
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
            return java.lang.Math.abs(java.lang.Math.fma(this.rX, this.rX, java.lang.Math.fma(this.rY, this.rY, java.lang.Math.fma(this.rZ, this.rZ, java.lang.Math.fma(this.rW, this.rW, -1.0))))) <= epsilon;
        } else {
            return java.lang.Math.abs(this.rX * this.rX + (this.rY * this.rY + (this.rZ * this.rZ + (this.rW * this.rW - 1.0)))) <= epsilon;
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
        Double3Impl axisImpl = (Double3Impl) axis;
        Double3Impl translationImpl = (Double3Impl) translation;
        double axisX = axisImpl.x;
        double axisY = axisImpl.y;
        double axisZ = axisImpl.z;
        double translationX = translationImpl.x;
        double translationY = translationImpl.y;
        double translationZ = translationImpl.z;
        if (!org.joml2.internal.FmaSwitch.ON) return makeFromAxisAngle_mulAdd(axisX, axisY, axisZ, angle, translationX, translationY, translationZ);
        double _t0 = 0.5 * angle;
        double _t1 = Math.sinWithCos(_t0);
        double _t2 = Math.cosWithSin(_t0);
        double _t3 = 0.5 * translationZ;
        double _t4 = 0.5 * translationX;
        double _t5 = 0.5 * translationY;
        double _t6 = axisX * _t1;
        double _t7 = axisY * _t1;
        double _t8 = axisZ * _t1;
        this.rX = _t6;
        this.rY = _t7;
        this.rZ = _t8;
        this.rW = _t2;
        this.dX = java.lang.Math.fma(-_t3, _t7, java.lang.Math.fma(_t4, _t2, _t5 * _t8));
        this.dY = java.lang.Math.fma(_t3, _t6, java.lang.Math.fma(_t5, _t2, -(_t4 * _t8)));
        this.dZ = java.lang.Math.fma(_t3, _t2, java.lang.Math.fma(_t4, _t7, -(_t5 * _t6)));
        this.dW = -java.lang.Math.fma(_t3, _t8, java.lang.Math.fma(_t4, _t6, _t5 * _t7));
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
        double _t0 = 0.5 * angle;
        double _t1 = Math.sinWithCos(_t0);
        double _t2 = Math.cosWithSin(_t0);
        double _t3 = 0.5 * translationZ;
        double _t4 = 0.5 * translationX;
        double _t5 = 0.5 * translationY;
        double _t6 = axisX * _t1;
        double _t7 = axisY * _t1;
        double _t8 = axisZ * _t1;
        this.rX = _t6;
        this.rY = _t7;
        this.rZ = _t8;
        this.rW = _t2;
        this.dX = java.lang.Math.fma(-_t3, _t7, java.lang.Math.fma(_t4, _t2, _t5 * _t8));
        this.dY = java.lang.Math.fma(_t3, _t6, java.lang.Math.fma(_t5, _t2, -(_t4 * _t8)));
        this.dZ = java.lang.Math.fma(_t3, _t2, java.lang.Math.fma(_t4, _t7, -(_t5 * _t6)));
        this.dW = -java.lang.Math.fma(_t3, _t8, java.lang.Math.fma(_t4, _t6, _t5 * _t7));
        return this;
    }

    /** {@code makeFromAxisAngle} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat makeFromAxisAngle_mulAdd(double axisX, double axisY, double axisZ, double angle, double translationX, double translationY, double translationZ) {
        double _t0 = 0.5 * angle;
        double _t1 = Math.sinWithCos(_t0);
        double _t2 = Math.cosWithSin(_t0);
        double _t3 = 0.5 * translationZ;
        double _t4 = 0.5 * translationX;
        double _t5 = 0.5 * translationY;
        double _t6 = axisX * _t1;
        double _t7 = axisY * _t1;
        double _t8 = axisZ * _t1;
        this.rX = _t6;
        this.rY = _t7;
        this.rZ = _t8;
        this.rW = _t2;
        this.dX = _t4 * _t2 + _t5 * _t8 - _t3 * _t7;
        this.dY = _t3 * _t6 + (_t5 * _t2 - _t4 * _t8);
        this.dZ = _t3 * _t2 + (_t4 * _t7 - _t5 * _t6);
        this.dW = -(_t3 * _t8 + (_t4 * _t6 + _t5 * _t7));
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
        this.rX = 0.0;
        this.rY = 0.0;
        this.rZ = 0.0;
        this.rW = 1.0;
        this.dX = 0.0;
        this.dY = 0.0;
        this.dZ = 0.0;
        this.dW = 0.0;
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
        Double3Impl translationImpl = (Double3Impl) translation;
        DoubleQuatImpl rotationImpl = (DoubleQuatImpl) rotation;
        return makeTranslationRotation(translationImpl.x, translationImpl.y, translationImpl.z, rotationImpl.x, rotationImpl.y, rotationImpl.z, rotationImpl.w);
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
            double _t0 = 0.5 * translationZ;
            double _t1 = 0.5 * translationY;
            double _t2 = 0.5 * translationX;
            this.rX = rotationX;
            this.rY = rotationY;
            this.rZ = rotationZ;
            this.rW = rotationW;
            this.dX = java.lang.Math.fma(-rotationY, _t0, java.lang.Math.fma(rotationZ, _t1, rotationW * _t2));
            this.dY = java.lang.Math.fma(rotationX, _t0, java.lang.Math.fma(rotationW, _t1, -(rotationZ * _t2)));
            this.dZ = java.lang.Math.fma(rotationW, _t0, java.lang.Math.fma(rotationY, _t2, -(rotationX * _t1)));
            this.dW = -java.lang.Math.fma(rotationZ, _t0, java.lang.Math.fma(rotationX, _t2, rotationY * _t1));
            return this;
        } else {
            double _t0 = 0.5 * translationZ;
            double _t1 = 0.5 * translationY;
            double _t2 = 0.5 * translationX;
            this.rX = rotationX;
            this.rY = rotationY;
            this.rZ = rotationZ;
            this.rW = rotationW;
            this.dX = rotationZ * _t1 + rotationW * _t2 - rotationY * _t0;
            this.dY = rotationX * _t0 + (rotationW * _t1 - rotationZ * _t2);
            this.dZ = rotationW * _t0 + (rotationY * _t2 - rotationX * _t1);
            this.dW = -(rotationZ * _t0 + (rotationX * _t2 + rotationY * _t1));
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
        this.rX = 0.0;
        this.rY = 0.0;
        this.rZ = 0.0;
        this.rW = 0.0;
        this.dX = 0.0;
        this.dY = 0.0;
        this.dZ = 0.0;
        this.dW = 0.0;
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
        DoubleQuatImpl rotationImpl = (DoubleQuatImpl) rotation;
        double rotationX = rotationImpl.x;
        double rotationY = rotationImpl.y;
        double rotationZ = rotationImpl.z;
        double rotationW = rotationImpl.w;
        this.rX = rotationX;
        this.rY = rotationY;
        this.rZ = rotationZ;
        this.rW = rotationW;
        this.dX = 0.0;
        this.dY = 0.0;
        this.dZ = 0.0;
        this.dW = 0.0;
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
        this.rX = rotationX;
        this.rY = rotationY;
        this.rZ = rotationZ;
        this.rW = rotationW;
        this.dX = 0.0;
        this.dY = 0.0;
        this.dZ = 0.0;
        this.dW = 0.0;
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
        DoubleQuatImpl rotationImpl = (DoubleQuatImpl) rotation;
        Double3Impl translationImpl = (Double3Impl) translation;
        return set(rotationImpl.x, rotationImpl.y, rotationImpl.z, rotationImpl.w, translationImpl.x, translationImpl.y, translationImpl.z);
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
            double _t0 = 0.5 * translationZ;
            double _t1 = 0.5 * translationY;
            double _t2 = 0.5 * translationX;
            this.rX = rotationX;
            this.rY = rotationY;
            this.rZ = rotationZ;
            this.rW = rotationW;
            this.dX = java.lang.Math.fma(-rotationY, _t0, java.lang.Math.fma(rotationZ, _t1, rotationW * _t2));
            this.dY = java.lang.Math.fma(rotationX, _t0, java.lang.Math.fma(rotationW, _t1, -(rotationZ * _t2)));
            this.dZ = java.lang.Math.fma(rotationW, _t0, java.lang.Math.fma(rotationY, _t2, -(rotationX * _t1)));
            this.dW = -java.lang.Math.fma(rotationZ, _t0, java.lang.Math.fma(rotationX, _t2, rotationY * _t1));
            return this;
        } else {
            double _t0 = 0.5 * translationZ;
            double _t1 = 0.5 * translationY;
            double _t2 = 0.5 * translationX;
            this.rX = rotationX;
            this.rY = rotationY;
            this.rZ = rotationZ;
            this.rW = rotationW;
            this.dX = rotationZ * _t1 + rotationW * _t2 - rotationY * _t0;
            this.dY = rotationX * _t0 + (rotationW * _t1 - rotationZ * _t2);
            this.dZ = rotationW * _t0 + (rotationY * _t2 - rotationX * _t1);
            this.dW = -(rotationZ * _t0 + (rotationX * _t2 + rotationY * _t1));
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
        Double3Impl translationImpl = (Double3Impl) translation;
        double translationX = translationImpl.x;
        double translationY = translationImpl.y;
        double translationZ = translationImpl.z;
        this.rX = 0.0;
        this.rY = 0.0;
        this.rZ = 0.0;
        this.rW = 1.0;
        this.dX = 0.5 * translationX;
        this.dY = 0.5 * translationY;
        this.dZ = 0.5 * translationZ;
        this.dW = 0.0;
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
        this.rX = 0.0;
        this.rY = 0.0;
        this.rZ = 0.0;
        this.rW = 1.0;
        this.dX = 0.5 * translationX;
        this.dY = 0.5 * translationY;
        this.dZ = 0.5 * translationZ;
        this.dW = 0.0;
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
        DoubleDualQuatImpl otherImpl = (DoubleDualQuatImpl) other;
        double otherRX = otherImpl.rX;
        double otherRY = otherImpl.rY;
        double otherRZ = otherImpl.rZ;
        double otherRW = otherImpl.rW;
        double otherDX = otherImpl.dX;
        double otherDY = otherImpl.dY;
        double otherDZ = otherImpl.dZ;
        double otherDW = otherImpl.dW;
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
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _t0 = 1.0 - t;
        double _t10 = java.lang.Math.fma(otherRX, this.rX, otherRY * this.rY) + java.lang.Math.fma(otherRZ, this.rZ, otherRW * this.rW) < 0.0 ? -t : t;
        double _t11 = java.lang.Math.fma(otherRX, _t10, this.rX * _t0);
        double _t12 = java.lang.Math.fma(otherRY, _t10, this.rY * _t0);
        double _t13 = java.lang.Math.fma(otherRZ, _t10, this.rZ * _t0);
        double _t14 = java.lang.Math.fma(otherRW, _t10, this.rW * _t0);
        double _t20 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t11, _t11, _t12 * _t12) + java.lang.Math.fma(_t13, _t13, _t14 * _t14));
        double _t21 = _t0 * _t20;
        double _t22 = _t20 * _t10;
        d.rX = _t11 * _t20;
        d.rY = _t12 * _t20;
        d.rZ = _t13 * _t20;
        d.rW = _t14 * _t20;
        d.dX = java.lang.Math.fma(otherDX, _t22, this.dX * _t21);
        d.dY = java.lang.Math.fma(otherDY, _t22, this.dY * _t21);
        d.dZ = java.lang.Math.fma(otherDZ, _t22, this.dZ * _t21);
        d.dW = java.lang.Math.fma(otherDW, _t22, this.dW * _t21);
        return d;
    }

    /** {@code dlb} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat dlb_mulAdd(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, double t, @Mutated DoubleDualQuat dest) {
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _t0 = 1.0 - t;
        double _t10 = otherRX * this.rX + otherRY * this.rY + (otherRZ * this.rZ + otherRW * this.rW) < 0.0 ? -t : t;
        double _t11 = otherRX * _t10 + this.rX * _t0;
        double _t12 = otherRY * _t10 + this.rY * _t0;
        double _t13 = otherRZ * _t10 + this.rZ * _t0;
        double _t14 = otherRW * _t10 + this.rW * _t0;
        double _t20 = 1.0 / java.lang.Math.sqrt(_t11 * _t11 + _t12 * _t12 + (_t13 * _t13 + _t14 * _t14));
        double _t21 = _t0 * _t20;
        double _t22 = _t20 * _t10;
        d.rX = _t11 * _t20;
        d.rY = _t12 * _t20;
        d.rZ = _t13 * _t20;
        d.rW = _t14 * _t20;
        d.dX = otherDX * _t22 + this.dX * _t21;
        d.dY = otherDY * _t22 + this.dY * _t21;
        d.dZ = otherDZ * _t22 + this.dZ * _t21;
        d.dW = otherDW * _t22 + this.dW * _t21;
        return d;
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
        DoubleDualQuatImpl otherImpl = (DoubleDualQuatImpl) other;
        double otherRX = otherImpl.rX;
        double otherRY = otherImpl.rY;
        double otherRZ = otherImpl.rZ;
        double otherRW = otherImpl.rW;
        double otherDX = otherImpl.dX;
        double otherDY = otherImpl.dY;
        double otherDZ = otherImpl.dZ;
        double otherDW = otherImpl.dW;
        if (!org.joml2.internal.FmaSwitch.ON) return lerp_mulAdd(otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW, t, dest);
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        d.rX = java.lang.Math.fma(t, otherRX - this.rX, this.rX);
        d.rY = java.lang.Math.fma(t, otherRY - this.rY, this.rY);
        d.rZ = java.lang.Math.fma(t, otherRZ - this.rZ, this.rZ);
        d.rW = java.lang.Math.fma(t, otherRW - this.rW, this.rW);
        d.dX = java.lang.Math.fma(t, otherDX - this.dX, this.dX);
        d.dY = java.lang.Math.fma(t, otherDY - this.dY, this.dY);
        d.dZ = java.lang.Math.fma(t, otherDZ - this.dZ, this.dZ);
        d.dW = java.lang.Math.fma(t, otherDW - this.dW, this.dW);
        return d;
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
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        d.rX = java.lang.Math.fma(t, otherRX - this.rX, this.rX);
        d.rY = java.lang.Math.fma(t, otherRY - this.rY, this.rY);
        d.rZ = java.lang.Math.fma(t, otherRZ - this.rZ, this.rZ);
        d.rW = java.lang.Math.fma(t, otherRW - this.rW, this.rW);
        d.dX = java.lang.Math.fma(t, otherDX - this.dX, this.dX);
        d.dY = java.lang.Math.fma(t, otherDY - this.dY, this.dY);
        d.dZ = java.lang.Math.fma(t, otherDZ - this.dZ, this.dZ);
        d.dW = java.lang.Math.fma(t, otherDW - this.dW, this.dW);
        return d;
    }

    /** {@code lerp} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat lerp_mulAdd(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, double t, @Mutated DoubleDualQuat dest) {
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        d.rX = t * (otherRX - this.rX) + this.rX;
        d.rY = t * (otherRY - this.rY) + this.rY;
        d.rZ = t * (otherRZ - this.rZ) + this.rZ;
        d.rW = t * (otherRW - this.rW) + this.rW;
        d.dX = t * (otherDX - this.dX) + this.dX;
        d.dY = t * (otherDY - this.dY) + this.dY;
        d.dZ = t * (otherDZ - this.dZ) + this.dZ;
        d.dW = t * (otherDW - this.dW) + this.dW;
        return d;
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
        DoubleDualQuatImpl otherImpl = (DoubleDualQuatImpl) other;
        return sclerp(otherImpl.rX, otherImpl.rY, otherImpl.rZ, otherImpl.rW, otherImpl.dX, otherImpl.dY, otherImpl.dZ, otherImpl.dW, t, dest);
    }

    /** Private store group 0 of {@code sclerp}: computes and stores it; reached only through it. */
    private void sclerp_s341e3a49_c0_fma(DoubleDualQuatImpl _dst, double otherRX, double _t39, double _r2, double _t37, double otherRY, double _r3, double otherRZ, double _r1, double otherRW, double _r0) {
        _dst.rX = java.lang.Math.fma(otherRX, _t39, _r2 * _t37);
        _dst.rY = java.lang.Math.fma(otherRY, _t39, _r3 * _t37);
        _dst.rZ = java.lang.Math.fma(otherRZ, _t39, _r1 * _t37);
        _dst.rW = java.lang.Math.fma(otherRW, _t39, _r0 * _t37);
    }

    /** Private store group 1 of {@code sclerp}: computes and stores it; reached only through it. */
    private void sclerp_s341e3a49_c1_fma(DoubleDualQuatImpl _dst, double otherDX, double _t39, double _r4, double _t37, double otherRX, double _t43, double _r2, double _t44, double otherDY, double _r5, double otherRY, double _r3, double otherDZ, double _r6, double otherRZ, double _r1, double otherDW, double _r7, double otherRW, double _r0) {
        _dst.dX = java.lang.Math.fma(otherDX, _t39, java.lang.Math.fma(_r4, _t37, java.lang.Math.fma(otherRX, _t43, _r2 * _t44)));
        _dst.dY = java.lang.Math.fma(otherDY, _t39, java.lang.Math.fma(_r5, _t37, java.lang.Math.fma(otherRY, _t43, _r3 * _t44)));
        _dst.dZ = java.lang.Math.fma(otherDZ, _t39, java.lang.Math.fma(_r6, _t37, java.lang.Math.fma(otherRZ, _t43, _r1 * _t44)));
        _dst.dW = java.lang.Math.fma(otherDW, _t39, java.lang.Math.fma(_r7, _t37, java.lang.Math.fma(otherRW, _t43, _r0 * _t44)));
    }

    /** Private store group 1 of {@code sclerp}: computes and stores it; reached only through it. */
    private void sclerp_s341e3a49_c1_mulAdd(DoubleDualQuatImpl _dst, double otherDX, double _t39, double _r4, double _t37, double otherRX, double _t43, double _r2, double _t44, double otherDY, double _r5, double otherRY, double _r3, double otherDZ, double _r6, double otherRZ, double _r1, double otherDW, double _r7, double otherRW, double _r0) {
        _dst.dX = otherDX * _t39 + (_r4 * _t37 + (otherRX * _t43 + _r2 * _t44));
        _dst.dY = otherDY * _t39 + (_r5 * _t37 + (otherRY * _t43 + _r3 * _t44));
        _dst.dZ = otherDZ * _t39 + (_r6 * _t37 + (otherRZ * _t43 + _r1 * _t44));
        _dst.dW = otherDW * _t39 + (_r7 * _t37 + (otherRW * _t43 + _r0 * _t44));
    }

    /** Private tail of {@code sclerp}; reached only through it. */
    private void sclerp_s341e3a49_tail_fma(DoubleDualQuatImpl _dst, double _t17, double _t20, double _t21, double _t23, double t, double _t2, double _t13, double _t26, double otherRX, double _r2, double otherRY, double _r3, double otherRZ, double _r1, double otherRW, double _r0, double otherDX, double _r4, double otherDY, double _r5, double otherDZ, double _r6, double otherDW, double _r7) {
        double _t29 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t17, _t20, _t20));
        double _t31 = Math.sinWithCos(_t21) * _t29;
        double _t32 = java.lang.Math.fma(-_t31, _t17, _t23);
        double _t36, _t37;
        if (t < 0.5) {
            _t36 = _t31;
            _t37 = _t32;
        } else {
            _t36 = _t32;
            _t37 = _t31;
        }
        double _t38 = java.lang.Math.fma(_t31, _t17, -(_t23 * _t2)) * _t29 * _t29;
        double _t39 = _t13 < 0.0 ? -_t36 : _t36;
        double _t40 = java.lang.Math.fma(-_t38, _t17, java.lang.Math.fma(_t31, _t2, -_t31));
        double _t43, _t44;
        if (t < 0.5) {
            _t43 = _t26 * _t38;
            _t44 = _t40 * (_t13 < 0.0 ? -_t26 : _t26);
        } else {
            _t43 = _t26 * _t40;
            _t44 = _t38 * (_t13 < 0.0 ? -_t26 : _t26);
        }
        sclerp_s341e3a49_c0_fma(_dst, otherRX, _t39, _r2, _t37, otherRY, _r3, otherRZ, _r1, otherRW, _r0);
        sclerp_s341e3a49_c1_fma(_dst, otherDX, _t39, _r4, _t37, otherRX, _t43, _r2, _t44, otherDY, _r5, otherRY, _r3, otherDZ, _r6, otherRZ, _r1, otherDW, _r7, otherRW, _r0);
    }

    /** Private tail of {@code sclerp}; reached only through it. */
    private void sclerp_s341e3a49_tail_mulAdd(DoubleDualQuatImpl _dst, double _t17, double _t20, double _t21, double _t23, double t, double _t2, double _t13, double _t26, double otherRX, double _r2, double otherRY, double _r3, double otherRZ, double _r1, double otherRW, double _r0, double otherDX, double _r4, double otherDY, double _r5, double otherDZ, double _r6, double otherDW, double _r7) {
        double _t29 = 1.0 / java.lang.Math.sqrt(_t20 * (_t17 + 1));
        double _t31 = Math.sinWithCos(_t21) * _t29;
        double _t32 = _t23 - _t31 * _t17;
        double _t36, _t37;
        if (t < 0.5) {
            _t36 = _t31;
            _t37 = _t32;
        } else {
            _t36 = _t32;
            _t37 = _t31;
        }
        double _t38 = (_t31 * _t17 - _t23 * _t2) * _t29 * _t29;
        double _t39 = _t13 < 0.0 ? -_t36 : _t36;
        double _t40 = _t31 * (_t2 - 1) - _t38 * _t17;
        double _t43, _t44;
        if (t < 0.5) {
            _t43 = _t26 * _t38;
            _t44 = _t40 * (_t13 < 0.0 ? -_t26 : _t26);
        } else {
            _t43 = _t26 * _t40;
            _t44 = _t38 * (_t13 < 0.0 ? -_t26 : _t26);
        }
        _dst.rX = otherRX * _t39 + _r2 * _t37;
        _dst.rY = otherRY * _t39 + _r3 * _t37;
        _dst.rZ = otherRZ * _t39 + _r1 * _t37;
        _dst.rW = otherRW * _t39 + _r0 * _t37;
        sclerp_s341e3a49_c1_mulAdd(_dst, otherDX, _t39, _r4, _t37, otherRX, _t43, _r2, _t44, otherDY, _r5, otherRY, _r3, otherDZ, _r6, otherRZ, _r1, otherDW, _r7, otherRW, _r0);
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
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _r0 = this.rW;
        double _r1 = this.rZ;
        double _r2 = this.rX;
        double _r3 = this.rY;
        double _r4 = this.dX;
        double _r5 = this.dY;
        double _r6 = this.dZ;
        double _r7 = this.dW;
        double _t2 = Math.min(t, 1.0 - t);
        double _t13 = java.lang.Math.fma(otherRW, _r0, java.lang.Math.fma(otherRZ, _r1, java.lang.Math.fma(otherRX, _r2, otherRY * _r3)));
        double _t17 = Math.min(java.lang.Math.abs(_t13), 0.9999999999999999);
        double _t21 = Math.acos(_t17) * _t2;
        sclerp_s341e3a49_tail_fma(d, _t17, 1.0 - _t17, _t21, Math.cosWithSin(_t21), t, _t2, _t13, java.lang.Math.fma(otherDX, _r2, otherDY * _r3) + java.lang.Math.fma(otherDZ, _r1, otherDW * _r0) + (java.lang.Math.fma(otherRX, _r4, otherRY * _r5) + java.lang.Math.fma(otherRZ, _r6, otherRW * _r7)), otherRX, _r2, otherRY, _r3, otherRZ, _r1, otherRW, _r0, otherDX, _r4, otherDY, _r5, otherDZ, _r6, otherDW, _r7);
        return d;
    }

    /** {@code sclerp} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat sclerp_mulAdd(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, double t, @Mutated DoubleDualQuat dest) {
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _r0 = this.rW;
        double _r1 = this.rZ;
        double _r2 = this.rX;
        double _r3 = this.rY;
        double _r4 = this.dX;
        double _r5 = this.dY;
        double _r6 = this.dZ;
        double _r7 = this.dW;
        double _t2 = Math.min(t, 1.0 - t);
        double _t13 = otherRW * _r0 + (otherRZ * _r1 + (otherRX * _r2 + otherRY * _r3));
        double _t17 = Math.min(java.lang.Math.abs(_t13), 0.9999999999999999);
        double _t21 = Math.acos(_t17) * _t2;
        sclerp_s341e3a49_tail_mulAdd(d, _t17, 1.0 - _t17, _t21, Math.cosWithSin(_t21), t, _t2, _t13, otherDX * _r2 + otherDY * _r3 + (otherDZ * _r1 + otherDW * _r0) + (otherRX * _r4 + otherRY * _r5 + (otherRZ * _r6 + otherRW * _r7)), otherRX, _r2, otherRY, _r3, otherRZ, _r1, otherRW, _r0, otherDX, _r4, otherDY, _r5, otherDZ, _r6, otherDW, _r7);
        return d;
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
        DoubleDualQuatImpl otherImpl = (DoubleDualQuatImpl) other;
        double otherRX = otherImpl.rX;
        double otherRY = otherImpl.rY;
        double otherRZ = otherImpl.rZ;
        double otherRW = otherImpl.rW;
        double otherDX = otherImpl.dX;
        double otherDY = otherImpl.dY;
        double otherDZ = otherImpl.dZ;
        double otherDW = otherImpl.dW;
        if (org.joml2.internal.FmaSwitch.ON) {
            DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
            double _r0 = this.rW;
            double _r1 = this.rX;
            double _r2 = this.rY;
            double _r3 = this.rZ;
            double _r4 = this.dW;
            double _r5 = this.dX;
            double _r6 = this.dY;
            double _r7 = this.dZ;
            mul_s15ca02b0_c0_fma(d, otherRX, _r0, otherRW, _r1, otherRZ, _r2, otherRY, _r3);
            mul_s15ca02b0_c1_fma(d, otherRX, _r4, otherRW, _r5, otherRZ, _r6, otherRY, _r7, otherDX, _r0, otherDW, _r1, otherDZ, _r2, otherDY, _r3);
            return d;
        } else {
            DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
            double _r0 = this.rW;
            double _r1 = this.rX;
            double _r2 = this.rY;
            double _r3 = this.rZ;
            double _r4 = this.dW;
            double _r5 = this.dX;
            double _r6 = this.dY;
            double _r7 = this.dZ;
            mul_s15ca02b0_c0_mulAdd(d, otherRX, _r0, otherRW, _r1, otherRZ, _r2, otherRY, _r3);
            mul_s15ca02b0_c1_mulAdd(d, otherRX, _r4, otherRW, _r5, otherRZ, _r6, otherRY, _r7, otherDX, _r0, otherDW, _r1, otherDZ, _r2, otherDY, _r3);
            return d;
        }
    }

    /** Private store group 0 of {@code mul}: computes and stores it; reached only through it. */
    private void mul_s15ca02b0_c0_fma(DoubleDualQuatImpl _dst, double otherRX, double _r0, double otherRW, double _r1, double otherRZ, double _r2, double otherRY, double _r3) {
        _dst.rX = java.lang.Math.fma(otherRX, _r0, otherRW * _r1) + java.lang.Math.fma(otherRZ, _r2, -otherRY * _r3);
        _dst.rY = java.lang.Math.fma(otherRX, _r3, otherRW * _r2) + java.lang.Math.fma(otherRY, _r0, otherRZ * -_r1);
        _dst.rZ = java.lang.Math.fma(otherRY, _r1, otherRZ * _r0) + java.lang.Math.fma(otherRW, _r3, -otherRX * _r2);
        _dst.rW = java.lang.Math.fma(otherRW, _r0, otherRX * -_r1) - java.lang.Math.fma(otherRY, _r2, otherRZ * _r3);
    }

    /** Private store group 0 of {@code mul}: computes and stores it; reached only through it. */
    private void mul_s15ca02b0_c0_mulAdd(DoubleDualQuatImpl _dst, double otherRX, double _r0, double otherRW, double _r1, double otherRZ, double _r2, double otherRY, double _r3) {
        _dst.rX = otherRX * _r0 + otherRW * _r1 + (otherRZ * _r2 - otherRY * _r3);
        _dst.rY = otherRX * _r3 + otherRW * _r2 + (otherRY * _r0 - otherRZ * _r1);
        _dst.rZ = otherRY * _r1 + otherRZ * _r0 + (otherRW * _r3 - otherRX * _r2);
        _dst.rW = otherRW * _r0 - otherRX * _r1 - (otherRY * _r2 + otherRZ * _r3);
    }

    /** Private store group 1 of {@code mul}: computes and stores it; reached only through it. */
    private void mul_s15ca02b0_c1_fma(DoubleDualQuatImpl _dst, double otherRX, double _r4, double otherRW, double _r5, double otherRZ, double _r6, double otherRY, double _r7, double otherDX, double _r0, double otherDW, double _r1, double otherDZ, double _r2, double otherDY, double _r3) {
        _dst.dX = java.lang.Math.fma(otherRX, _r4, otherRW * _r5) + java.lang.Math.fma(otherRZ, _r6, -otherRY * _r7) + (java.lang.Math.fma(otherDX, _r0, otherDW * _r1) + java.lang.Math.fma(otherDZ, _r2, otherDY * -_r3));
        _dst.dY = java.lang.Math.fma(otherRX, _r7, otherRW * _r6) + java.lang.Math.fma(otherRY, _r4, -otherRZ * _r5) + (java.lang.Math.fma(otherDX, _r3, otherDW * _r2) + java.lang.Math.fma(otherDY, _r0, otherDZ * -_r1));
        _dst.dZ = java.lang.Math.fma(otherRY, _r5, otherRZ * _r4) + java.lang.Math.fma(otherRW, _r7, -otherRX * _r6) + (java.lang.Math.fma(otherDY, _r1, otherDZ * _r0) + java.lang.Math.fma(otherDW, _r3, otherDX * -_r2));
        _dst.dW = java.lang.Math.fma(otherRW, _r4, -otherRX * _r5) + java.lang.Math.fma(-otherRZ, _r7, -otherRY * _r6) + (java.lang.Math.fma(otherDW, _r0, otherDX * -_r1) + java.lang.Math.fma(otherDZ, -_r3, otherDY * -_r2));
    }

    /** Private store group 1 of {@code mul}: computes and stores it; reached only through it. */
    private void mul_s15ca02b0_c1_mulAdd(DoubleDualQuatImpl _dst, double otherRX, double _r4, double otherRW, double _r5, double otherRZ, double _r6, double otherRY, double _r7, double otherDX, double _r0, double otherDW, double _r1, double otherDZ, double _r2, double otherDY, double _r3) {
        _dst.dX = otherRX * _r4 + otherRW * _r5 + (otherRZ * _r6 - otherRY * _r7) + (otherDX * _r0 + otherDW * _r1 + (otherDZ * _r2 - otherDY * _r3));
        _dst.dY = otherRX * _r7 + otherRW * _r6 + (otherRY * _r4 - otherRZ * _r5) + (otherDX * _r3 + otherDW * _r2 + (otherDY * _r0 - otherDZ * _r1));
        _dst.dZ = otherRY * _r5 + otherRZ * _r4 + (otherRW * _r7 - otherRX * _r6) + (otherDY * _r1 + otherDZ * _r0 + (otherDW * _r3 - otherDX * _r2));
        _dst.dW = otherRW * _r4 - otherRX * _r5 + (-otherRZ * _r7 - otherRY * _r6) + (otherDW * _r0 - otherDX * _r1 + (otherDZ * -_r3 - otherDY * _r2));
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
        if (org.joml2.internal.FmaSwitch.ON) {
            DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
            double _r0 = this.rW;
            double _r1 = this.rX;
            double _r2 = this.rY;
            double _r3 = this.rZ;
            double _r4 = this.dW;
            double _r5 = this.dX;
            double _r6 = this.dY;
            double _r7 = this.dZ;
            mul_s15ca02b0_c0_fma(d, otherRX, _r0, otherRW, _r1, otherRZ, _r2, otherRY, _r3);
            mul_s15ca02b0_c1_fma(d, otherRX, _r4, otherRW, _r5, otherRZ, _r6, otherRY, _r7, otherDX, _r0, otherDW, _r1, otherDZ, _r2, otherDY, _r3);
            return d;
        } else {
            DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
            double _r0 = this.rW;
            double _r1 = this.rX;
            double _r2 = this.rY;
            double _r3 = this.rZ;
            double _r4 = this.dW;
            double _r5 = this.dX;
            double _r6 = this.dY;
            double _r7 = this.dZ;
            mul_s15ca02b0_c0_mulAdd(d, otherRX, _r0, otherRW, _r1, otherRZ, _r2, otherRY, _r3);
            mul_s15ca02b0_c1_mulAdd(d, otherRX, _r4, otherRW, _r5, otherRZ, _r6, otherRY, _r7, otherDX, _r0, otherDW, _r1, otherDZ, _r2, otherDY, _r3);
            return d;
        }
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
        DoubleDualQuatImpl otherImpl = (DoubleDualQuatImpl) other;
        double otherRX = otherImpl.rX;
        double otherRY = otherImpl.rY;
        double otherRZ = otherImpl.rZ;
        double otherRW = otherImpl.rW;
        double otherDX = otherImpl.dX;
        double otherDY = otherImpl.dY;
        double otherDZ = otherImpl.dZ;
        double otherDW = otherImpl.dW;
        if (org.joml2.internal.FmaSwitch.ON) {
            DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
            double _r0 = this.rW;
            double _r1 = this.rX;
            double _r2 = this.rZ;
            double _r3 = this.rY;
            double _r4 = this.dW;
            double _r5 = this.dX;
            double _r6 = this.dZ;
            double _r7 = this.dY;
            preMul_s15ca02b0_c0_fma(d, otherRX, _r0, otherRW, _r1, otherRY, _r2, otherRZ, _r3);
            preMul_s15ca02b0_c1_fma(d, otherRX, _r4, otherRW, _r5, otherRY, _r6, otherRZ, _r7, otherDX, _r0, otherDW, _r1, otherDY, _r2, otherDZ, _r3);
            return d;
        } else {
            DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
            double _r0 = this.rW;
            double _r1 = this.rX;
            double _r2 = this.rZ;
            double _r3 = this.rY;
            double _r4 = this.dW;
            double _r5 = this.dX;
            double _r6 = this.dZ;
            double _r7 = this.dY;
            preMul_s15ca02b0_c0_mulAdd(d, otherRX, _r0, otherRW, _r1, otherRY, _r2, otherRZ, _r3);
            preMul_s15ca02b0_c1_mulAdd(d, otherRX, _r4, otherRW, _r5, otherRY, _r6, otherRZ, _r7, otherDX, _r0, otherDW, _r1, otherDY, _r2, otherDZ, _r3);
            return d;
        }
    }

    /** Private store group 0 of {@code preMul}: computes and stores it; reached only through it. */
    private void preMul_s15ca02b0_c0_fma(DoubleDualQuatImpl _dst, double otherRX, double _r0, double otherRW, double _r1, double otherRY, double _r2, double otherRZ, double _r3) {
        _dst.rX = java.lang.Math.fma(otherRX, _r0, otherRW * _r1) + java.lang.Math.fma(otherRY, _r2, -otherRZ * _r3);
        _dst.rY = java.lang.Math.fma(otherRY, _r0, otherRZ * _r1) + java.lang.Math.fma(otherRW, _r3, -otherRX * _r2);
        _dst.rZ = java.lang.Math.fma(otherRX, _r3, otherRW * _r2) + java.lang.Math.fma(otherRZ, _r0, -otherRY * _r1);
        _dst.rW = java.lang.Math.fma(otherRW, _r0, -otherRX * _r1) - java.lang.Math.fma(otherRY, _r3, otherRZ * _r2);
    }

    /** Private store group 0 of {@code preMul}: computes and stores it; reached only through it. */
    private void preMul_s15ca02b0_c0_mulAdd(DoubleDualQuatImpl _dst, double otherRX, double _r0, double otherRW, double _r1, double otherRY, double _r2, double otherRZ, double _r3) {
        _dst.rX = otherRX * _r0 + otherRW * _r1 + (otherRY * _r2 - otherRZ * _r3);
        _dst.rY = otherRY * _r0 + otherRZ * _r1 + (otherRW * _r3 - otherRX * _r2);
        _dst.rZ = otherRX * _r3 + otherRW * _r2 + (otherRZ * _r0 - otherRY * _r1);
        _dst.rW = otherRW * _r0 - otherRX * _r1 - (otherRY * _r3 + otherRZ * _r2);
    }

    /** Private store group 1 of {@code preMul}: computes and stores it; reached only through it. */
    private void preMul_s15ca02b0_c1_fma(DoubleDualQuatImpl _dst, double otherRX, double _r4, double otherRW, double _r5, double otherRY, double _r6, double otherRZ, double _r7, double otherDX, double _r0, double otherDW, double _r1, double otherDY, double _r2, double otherDZ, double _r3) {
        _dst.dX = java.lang.Math.fma(otherRX, _r4, otherRW * _r5) + java.lang.Math.fma(otherRY, _r6, -otherRZ * _r7) + (java.lang.Math.fma(otherDX, _r0, otherDW * _r1) + java.lang.Math.fma(otherDY, _r2, otherDZ * -_r3));
        _dst.dY = java.lang.Math.fma(otherRY, _r4, otherRZ * _r5) + java.lang.Math.fma(otherRW, _r7, -otherRX * _r6) + (java.lang.Math.fma(otherDY, _r0, otherDZ * _r1) + java.lang.Math.fma(otherDW, _r3, otherDX * -_r2));
        _dst.dZ = java.lang.Math.fma(otherRX, _r7, otherRW * _r6) + java.lang.Math.fma(otherRZ, _r4, -otherRY * _r5) + (java.lang.Math.fma(otherDX, _r3, otherDW * _r2) + java.lang.Math.fma(otherDZ, _r0, otherDY * -_r1));
        _dst.dW = java.lang.Math.fma(otherRW, _r4, -otherRX * _r5) + java.lang.Math.fma(-otherRZ, _r6, -otherRY * _r7) + (java.lang.Math.fma(otherDW, _r0, otherDX * -_r1) + java.lang.Math.fma(otherDZ, -_r2, otherDY * -_r3));
    }

    /** Private store group 1 of {@code preMul}: computes and stores it; reached only through it. */
    private void preMul_s15ca02b0_c1_mulAdd(DoubleDualQuatImpl _dst, double otherRX, double _r4, double otherRW, double _r5, double otherRY, double _r6, double otherRZ, double _r7, double otherDX, double _r0, double otherDW, double _r1, double otherDY, double _r2, double otherDZ, double _r3) {
        _dst.dX = otherRX * _r4 + otherRW * _r5 + (otherRY * _r6 - otherRZ * _r7) + (otherDX * _r0 + otherDW * _r1 + (otherDY * _r2 - otherDZ * _r3));
        _dst.dY = otherRY * _r4 + otherRZ * _r5 + (otherRW * _r7 - otherRX * _r6) + (otherDY * _r0 + otherDZ * _r1 + (otherDW * _r3 - otherDX * _r2));
        _dst.dZ = otherRX * _r7 + otherRW * _r6 + (otherRZ * _r4 - otherRY * _r5) + (otherDX * _r3 + otherDW * _r2 + (otherDZ * _r0 - otherDY * _r1));
        _dst.dW = otherRW * _r4 - otherRX * _r5 + (-otherRZ * _r6 - otherRY * _r7) + (otherDW * _r0 - otherDX * _r1 + (otherDZ * -_r2 - otherDY * _r3));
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
        if (org.joml2.internal.FmaSwitch.ON) {
            DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
            double _r0 = this.rW;
            double _r1 = this.rX;
            double _r2 = this.rZ;
            double _r3 = this.rY;
            double _r4 = this.dW;
            double _r5 = this.dX;
            double _r6 = this.dZ;
            double _r7 = this.dY;
            preMul_s15ca02b0_c0_fma(d, otherRX, _r0, otherRW, _r1, otherRY, _r2, otherRZ, _r3);
            preMul_s15ca02b0_c1_fma(d, otherRX, _r4, otherRW, _r5, otherRY, _r6, otherRZ, _r7, otherDX, _r0, otherDW, _r1, otherDY, _r2, otherDZ, _r3);
            return d;
        } else {
            DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
            double _r0 = this.rW;
            double _r1 = this.rX;
            double _r2 = this.rZ;
            double _r3 = this.rY;
            double _r4 = this.dW;
            double _r5 = this.dX;
            double _r6 = this.dZ;
            double _r7 = this.dY;
            preMul_s15ca02b0_c0_mulAdd(d, otherRX, _r0, otherRW, _r1, otherRY, _r2, otherRZ, _r3);
            preMul_s15ca02b0_c1_mulAdd(d, otherRX, _r4, otherRW, _r5, otherRY, _r6, otherRZ, _r7, otherDX, _r0, otherDW, _r1, otherDY, _r2, otherDZ, _r3);
            return d;
        }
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
        DoubleDualQuatImpl otherImpl = (DoubleDualQuatImpl) other;
        return addScaled(otherImpl.rX, otherImpl.rY, otherImpl.rZ, otherImpl.rW, otherImpl.dX, otherImpl.dY, otherImpl.dZ, otherImpl.dW, weight, dest);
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
            DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
            d.rX = java.lang.Math.fma(weight, otherRX, this.rX);
            d.rY = java.lang.Math.fma(weight, otherRY, this.rY);
            d.rZ = java.lang.Math.fma(weight, otherRZ, this.rZ);
            d.rW = java.lang.Math.fma(weight, otherRW, this.rW);
            d.dX = java.lang.Math.fma(weight, otherDX, this.dX);
            d.dY = java.lang.Math.fma(weight, otherDY, this.dY);
            d.dZ = java.lang.Math.fma(weight, otherDZ, this.dZ);
            d.dW = java.lang.Math.fma(weight, otherDW, this.dW);
            return d;
        } else {
            DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
            d.rX = weight * otherRX + this.rX;
            d.rY = weight * otherRY + this.rY;
            d.rZ = weight * otherRZ + this.rZ;
            d.rW = weight * otherRW + this.rW;
            d.dX = weight * otherDX + this.dX;
            d.dY = weight * otherDY + this.dY;
            d.dZ = weight * otherDZ + this.dZ;
            d.dW = weight * otherDW + this.dW;
            return d;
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
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        d.rX = -this.rX;
        d.rY = -this.rY;
        d.rZ = -this.rZ;
        d.rW = this.rW;
        d.dX = -this.dX;
        d.dY = -this.dY;
        d.dZ = -this.dZ;
        d.dW = this.dW;
        return d;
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
        DoubleDualQuatImpl otherImpl = (DoubleDualQuatImpl) other;
        return difference(otherImpl.rX, otherImpl.rY, otherImpl.rZ, otherImpl.rW, otherImpl.dX, otherImpl.dY, otherImpl.dZ, otherImpl.dW, dest);
    }

    /** Private store group 0 of {@code difference}: computes and stores it; reached only through it. */
    private void difference_s15ca02b0_c0_fma(DoubleDualQuatImpl _dst, double otherRX, double _r0, double otherRW, double _r1, double otherRY, double _r2, double otherRZ, double _r3, double _t0) {
        _dst.rX = java.lang.Math.fma(otherRX, _r0, -otherRW * _r1) + java.lang.Math.fma(otherRY, _r2, otherRZ * -_r3);
        _dst.rY = java.lang.Math.fma(otherRY, _r0, otherRZ * _r1) + java.lang.Math.fma(_t0, _r2, -otherRW * _r3);
        _dst.rZ = java.lang.Math.fma(otherRX, _r3, -otherRW * _r2) + java.lang.Math.fma(otherRZ, _r0, otherRY * -_r1);
        _dst.rW = java.lang.Math.fma(otherRX, _r1, otherRW * _r0) - java.lang.Math.fma(otherRZ, -_r2, otherRY * -_r3);
    }

    /** Private store group 0 of {@code difference}: computes and stores it; reached only through it. */
    private void difference_s15ca02b0_c0_mulAdd(DoubleDualQuatImpl _dst, double otherRX, double _r0, double otherRW, double _r1, double otherRY, double _r2, double otherRZ, double _r3, double _t0) {
        _dst.rX = otherRX * _r0 - otherRW * _r1 + (otherRY * _r2 - otherRZ * _r3);
        _dst.rY = otherRY * _r0 + otherRZ * _r1 + (_t0 * _r2 - otherRW * _r3);
        _dst.rZ = otherRX * _r3 - otherRW * _r2 + (otherRZ * _r0 - otherRY * _r1);
        _dst.rW = otherRX * _r1 + otherRW * _r0 - (otherRZ * -_r2 - otherRY * _r3);
    }

    /** Private store group 1 of {@code difference}: computes and stores it; reached only through it. */
    private void difference_s15ca02b0_c1_fma(DoubleDualQuatImpl _dst, double otherRX, double _r4, double otherRW, double _r5, double otherRY, double _r6, double otherRZ, double _r7, double otherDX, double _r0, double otherDW, double _r1, double otherDY, double _r2, double otherDZ, double _r3, double _t0) {
        _dst.dX = java.lang.Math.fma(otherRX, _r4, -otherRW * _r5) + java.lang.Math.fma(otherRY, _r6, -(otherRZ * _r7)) + (java.lang.Math.fma(otherDX, _r0, otherDW * -_r1) + java.lang.Math.fma(otherDY, _r2, otherDZ * -_r3));
        _dst.dY = java.lang.Math.fma(otherRY, _r4, otherRZ * _r5) + java.lang.Math.fma(_t0, _r6, -otherRW * _r7) + (java.lang.Math.fma(otherDY, _r0, otherDZ * _r1) + java.lang.Math.fma(otherDX, -_r2, otherDW * -_r3));
        _dst.dZ = java.lang.Math.fma(otherRX, _r7, -otherRW * _r6) + java.lang.Math.fma(otherRZ, _r4, -(otherRY * _r5)) + (java.lang.Math.fma(otherDX, _r3, otherDW * -_r2) + java.lang.Math.fma(otherDZ, _r0, otherDY * -_r1));
        _dst.dW = java.lang.Math.fma(otherRX, _r5, otherRW * _r4) + java.lang.Math.fma(otherRY, _r7, otherRZ * _r6) + (java.lang.Math.fma(otherDX, _r1, otherDW * _r0) + java.lang.Math.fma(otherDY, _r3, otherDZ * _r2));
    }

    /** Private store group 1 of {@code difference}: computes and stores it; reached only through it. */
    private void difference_s15ca02b0_c1_mulAdd(DoubleDualQuatImpl _dst, double otherRX, double _r4, double otherRW, double _r5, double otherRY, double _r6, double otherRZ, double _r7, double otherDX, double _r0, double otherDW, double _r1, double otherDY, double _r2, double otherDZ, double _r3, double _t0) {
        _dst.dX = otherRX * _r4 - otherRW * _r5 + (otherRY * _r6 - otherRZ * _r7) + (otherDX * _r0 - otherDW * _r1 + (otherDY * _r2 - otherDZ * _r3));
        _dst.dY = otherRY * _r4 + otherRZ * _r5 + (_t0 * _r6 - otherRW * _r7) + (otherDY * _r0 + otherDZ * _r1 + (otherDX * -_r2 - otherDW * _r3));
        _dst.dZ = otherRX * _r7 - otherRW * _r6 + (otherRZ * _r4 - otherRY * _r5) + (otherDX * _r3 - otherDW * _r2 + (otherDZ * _r0 - otherDY * _r1));
        _dst.dW = otherRX * _r5 + otherRW * _r4 + (otherRY * _r7 + otherRZ * _r6) + (otherDX * _r1 + otherDW * _r0 + (otherDY * _r3 + otherDZ * _r2));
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
        if (org.joml2.internal.FmaSwitch.ON) {
            DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
            double _r0 = this.rW;
            double _r1 = this.rX;
            double _r2 = this.rZ;
            double _r3 = this.rY;
            double _r4 = this.dW;
            double _r5 = this.dX;
            double _r6 = this.dZ;
            double _r7 = this.dY;
            double _t0 = -otherRX;
            difference_s15ca02b0_c0_fma(d, otherRX, _r0, otherRW, _r1, otherRY, _r2, otherRZ, _r3, _t0);
            difference_s15ca02b0_c1_fma(d, otherRX, _r4, otherRW, _r5, otherRY, _r6, otherRZ, _r7, otherDX, _r0, otherDW, _r1, otherDY, _r2, otherDZ, _r3, _t0);
            return d;
        } else {
            DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
            double _r0 = this.rW;
            double _r1 = this.rX;
            double _r2 = this.rZ;
            double _r3 = this.rY;
            double _r4 = this.dW;
            double _r5 = this.dX;
            double _r6 = this.dZ;
            double _r7 = this.dY;
            double _t0 = -otherRX;
            difference_s15ca02b0_c0_mulAdd(d, otherRX, _r0, otherRW, _r1, otherRY, _r2, otherRZ, _r3, _t0);
            difference_s15ca02b0_c1_mulAdd(d, otherRX, _r4, otherRW, _r5, otherRY, _r6, otherRZ, _r7, otherDX, _r0, otherDW, _r1, otherDY, _r2, otherDZ, _r3, _t0);
            return d;
        }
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
        DoubleDualQuatImpl otherImpl = (DoubleDualQuatImpl) other;
        double otherRX = otherImpl.rX;
        double otherRY = otherImpl.rY;
        double otherRZ = otherImpl.rZ;
        double otherRW = otherImpl.rW;
        double otherDX = otherImpl.dX;
        double otherDY = otherImpl.dY;
        double otherDZ = otherImpl.dZ;
        double otherDW = otherImpl.dW;
        if (org.joml2.internal.FmaSwitch.ON) {
            return java.lang.Math.fma(otherRX, this.rX, otherRY * this.rY) + java.lang.Math.fma(otherRZ, this.rZ, otherRW * this.rW) + (java.lang.Math.fma(otherDX, this.dX, otherDY * this.dY) + java.lang.Math.fma(otherDZ, this.dZ, otherDW * this.dW));
        } else {
            return otherRX * this.rX + otherRY * this.rY + (otherRZ * this.rZ + otherRW * this.rW) + (otherDX * this.dX + otherDY * this.dY + (otherDZ * this.dZ + otherDW * this.dW));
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
            return java.lang.Math.fma(otherRX, this.rX, otherRY * this.rY) + java.lang.Math.fma(otherRZ, this.rZ, otherRW * this.rW) + (java.lang.Math.fma(otherDX, this.dX, otherDY * this.dY) + java.lang.Math.fma(otherDZ, this.dZ, otherDW * this.dW));
        } else {
            return otherRX * this.rX + otherRY * this.rY + (otherRZ * this.rZ + otherRW * this.rW) + (otherDX * this.dX + otherDY * this.dY + (otherDZ * this.dZ + otherDW * this.dW));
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
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        d.rX = this.rX;
        d.rY = this.rY;
        d.rZ = this.rZ;
        d.rW = this.rW;
        d.dX = -this.dX;
        d.dY = -this.dY;
        d.dZ = -this.dZ;
        d.dW = -this.dW;
        return d;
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
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _t4 = java.lang.Math.fma(this.rZ, this.dZ, java.lang.Math.fma(this.rX, this.dX, this.rY * this.dY));
        double _t5 = java.lang.Math.fma(this.rX, this.rX, java.lang.Math.fma(this.rY, this.rY, java.lang.Math.fma(this.rZ, this.rZ, 1.232595164407831E-32)));
        double _t6 = java.lang.Math.sqrt(_t5);
        double _t9 = Math.cosWithSin(_t6);
        double _t11 = Math.sinWithCos(_t6) / _t6;
        double _sp0 = _t4 * (_t9 - _t11) / _t5;
        double _rd0 = this.rX;
        double _rd1 = this.rY;
        double _rd2 = this.rZ;
        d.rX = _rd0 * _t11;
        d.rY = _rd1 * _t11;
        d.rZ = _rd2 * _t11;
        d.rW = _t9;
        d.dX = java.lang.Math.fma(this.dX, _t11, _rd0 * _sp0);
        d.dY = java.lang.Math.fma(this.dY, _t11, _rd1 * _sp0);
        d.dZ = java.lang.Math.fma(this.dZ, _t11, _rd2 * _sp0);
        d.dW = -(_t4 * _t11);
        return d;
    }

    /** {@code exp} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat exp_mulAdd(@Mutated DoubleDualQuat dest) {
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _t4 = this.rZ * this.dZ + (this.rX * this.dX + this.rY * this.dY);
        double _t5 = this.rX * this.rX + (this.rY * this.rY + (this.rZ * this.rZ + 1.232595164407831E-32));
        double _t6 = java.lang.Math.sqrt(_t5);
        double _t9 = Math.cosWithSin(_t6);
        double _t11 = Math.sinWithCos(_t6) / _t6;
        double _sp0 = _t4 * (_t9 - _t11) / _t5;
        double _rd0 = this.rX;
        double _rd1 = this.rY;
        double _rd2 = this.rZ;
        d.rX = _rd0 * _t11;
        d.rY = _rd1 * _t11;
        d.rZ = _rd2 * _t11;
        d.rW = _t9;
        d.dX = this.dX * _t11 + _rd0 * _sp0;
        d.dY = this.dY * _t11 + _rd1 * _sp0;
        d.dZ = this.dZ * _t11 + _rd2 * _sp0;
        d.dW = -(_t4 * _t11);
        return d;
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
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        d.x = this.dX;
        d.y = this.dY;
        d.z = this.dZ;
        d.w = this.dW;
        return d;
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
        Double3Impl d = (Double3Impl) dest;
        double _t4 = this.rY * this.rZ;
        double _t5 = this.rY * this.rW;
        double _t6 = java.lang.Math.fma(-this.rX, this.rX, 0.5);
        double _t7 = java.lang.Math.fma(this.rX, this.rW, _t4);
        double _t8 = java.lang.Math.fma(this.rX, this.rW, -_t4);
        double _t9 = java.lang.Math.fma(-this.rY, this.rY, _t6);
        double _t10 = java.lang.Math.fma(-this.rZ, this.rZ, _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 1.9721522630525295E-31) {
            d.x = Math.atan2(_t7, _t10);
            d.z = 0.0;
        } else {
            d.x = Math.atan2(_t8, _t9);
            d.z = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.rX, this.rY, this.rZ * this.rW), _t9, java.lang.Math.fma(this.rX, this.rZ, -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
        }
        d.y = Math.atan2(java.lang.Math.fma(this.rX, this.rZ, _t5), java.lang.Math.sqrt(_t12));
        return d;
    }

    /** {@code getEulerAnglesXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesXYZ_mulAdd(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t4 = this.rY * this.rZ;
        double _t5 = this.rY * this.rW;
        double _t6 = 0.5 - this.rX * this.rX;
        double _t7 = this.rX * this.rW + _t4;
        double _t8 = this.rX * this.rW - _t4;
        double _t9 = _t6 - this.rY * this.rY;
        double _t10 = _t6 - this.rZ * this.rZ;
        double _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 1.9721522630525295E-31) {
            d.x = Math.atan2(_t7, _t10);
            d.z = 0.0;
        } else {
            d.x = Math.atan2(_t8, _t9);
            d.z = Math.atan2((this.rX * this.rY + this.rZ * this.rW) * _t9 + (this.rX * this.rZ - _t5) * _t8, _t7 * _t8 + _t9 * _t10);
        }
        d.y = Math.atan2(this.rX * this.rZ + _t5, java.lang.Math.sqrt(_t12));
        return d;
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
        Double3Impl d = (Double3Impl) dest;
        double _t4 = this.rY * this.rZ;
        double _t5 = this.rY * this.rW;
        double _t6 = java.lang.Math.fma(-this.rX, this.rX, 0.5);
        double _t7 = java.lang.Math.fma(this.rX, this.rW, _t4);
        double _t8 = java.lang.Math.fma(this.rX, this.rW, -_t4);
        double _t9 = java.lang.Math.fma(-this.rY, this.rY, _t6);
        double _t10 = java.lang.Math.fma(-this.rZ, this.rZ, _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 0.25 * epsilon) {
            d.x = Math.atan2(_t7, _t10);
            d.z = 0.0;
        } else {
            d.x = Math.atan2(_t8, _t9);
            d.z = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.rX, this.rY, this.rZ * this.rW), _t9, java.lang.Math.fma(this.rX, this.rZ, -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
        }
        d.y = Math.atan2(java.lang.Math.fma(this.rX, this.rZ, _t5), java.lang.Math.sqrt(_t12));
        return d;
    }

    /** {@code getEulerAnglesXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesXYZ_mulAdd(double epsilon, @Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t4 = this.rY * this.rZ;
        double _t5 = this.rY * this.rW;
        double _t6 = 0.5 - this.rX * this.rX;
        double _t7 = this.rX * this.rW + _t4;
        double _t8 = this.rX * this.rW - _t4;
        double _t9 = _t6 - this.rY * this.rY;
        double _t10 = _t6 - this.rZ * this.rZ;
        double _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 0.25 * epsilon) {
            d.x = Math.atan2(_t7, _t10);
            d.z = 0.0;
        } else {
            d.x = Math.atan2(_t8, _t9);
            d.z = Math.atan2((this.rX * this.rY + this.rZ * this.rW) * _t9 + (this.rX * this.rZ - _t5) * _t8, _t7 * _t8 + _t9 * _t10);
        }
        d.y = Math.atan2(this.rX * this.rZ + _t5, java.lang.Math.sqrt(_t12));
        return d;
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
        Double3Impl d = (Double3Impl) dest;
        double _t1 = -this.rX;
        double _t4 = this.rY * this.rZ;
        double _t5 = this.rZ * this.rW;
        double _t6 = java.lang.Math.fma(_t1, this.rX, 0.5);
        double _t7 = java.lang.Math.fma(this.rX, this.rW, _t4);
        double _t8 = java.lang.Math.fma(this.rX, this.rW, -_t4);
        double _t9 = java.lang.Math.fma(-this.rZ, this.rZ, _t6);
        double _t10 = java.lang.Math.fma(-this.rY, this.rY, _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 1.9721522630525295E-31) {
            d.x = Math.atan2(_t8, _t10);
            d.y = 0.0;
        } else {
            d.x = Math.atan2(_t7, _t9);
            d.y = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.rX, this.rY, _t5), _t7, _t9 * java.lang.Math.fma(-this.rX, this.rZ, this.rY * this.rW)), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
        }
        d.z = Math.atan2(java.lang.Math.fma(_t1, this.rY, _t5), java.lang.Math.sqrt(_t12));
        return d;
    }

    /** {@code getEulerAnglesXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesXZY_mulAdd(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t1 = -this.rX;
        double _t4 = this.rY * this.rZ;
        double _t5 = this.rZ * this.rW;
        double _t6 = _t1 * this.rX + 0.5;
        double _t7 = this.rX * this.rW + _t4;
        double _t8 = this.rX * this.rW - _t4;
        double _t9 = _t6 - this.rZ * this.rZ;
        double _t10 = _t6 - this.rY * this.rY;
        double _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 1.9721522630525295E-31) {
            d.x = Math.atan2(_t8, _t10);
            d.y = 0.0;
        } else {
            d.x = Math.atan2(_t7, _t9);
            d.y = Math.atan2((this.rX * this.rY + _t5) * _t7 + _t9 * (this.rY * this.rW - this.rX * this.rZ), _t7 * _t8 + _t10 * _t9);
        }
        d.z = Math.atan2(_t1 * this.rY + _t5, java.lang.Math.sqrt(_t12));
        return d;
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
        Double3Impl d = (Double3Impl) dest;
        double _t1 = -this.rX;
        double _t4 = this.rY * this.rZ;
        double _t5 = this.rZ * this.rW;
        double _t6 = java.lang.Math.fma(_t1, this.rX, 0.5);
        double _t7 = java.lang.Math.fma(this.rX, this.rW, _t4);
        double _t8 = java.lang.Math.fma(this.rX, this.rW, -_t4);
        double _t9 = java.lang.Math.fma(-this.rZ, this.rZ, _t6);
        double _t10 = java.lang.Math.fma(-this.rY, this.rY, _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 0.25 * epsilon) {
            d.x = Math.atan2(_t8, _t10);
            d.y = 0.0;
        } else {
            d.x = Math.atan2(_t7, _t9);
            d.y = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.rX, this.rY, _t5), _t7, _t9 * java.lang.Math.fma(-this.rX, this.rZ, this.rY * this.rW)), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
        }
        d.z = Math.atan2(java.lang.Math.fma(_t1, this.rY, _t5), java.lang.Math.sqrt(_t12));
        return d;
    }

    /** {@code getEulerAnglesXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesXZY_mulAdd(double epsilon, @Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t1 = -this.rX;
        double _t4 = this.rY * this.rZ;
        double _t5 = this.rZ * this.rW;
        double _t6 = _t1 * this.rX + 0.5;
        double _t7 = this.rX * this.rW + _t4;
        double _t8 = this.rX * this.rW - _t4;
        double _t9 = _t6 - this.rZ * this.rZ;
        double _t10 = _t6 - this.rY * this.rY;
        double _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 0.25 * epsilon) {
            d.x = Math.atan2(_t8, _t10);
            d.y = 0.0;
        } else {
            d.x = Math.atan2(_t7, _t9);
            d.y = Math.atan2((this.rX * this.rY + _t5) * _t7 + _t9 * (this.rY * this.rW - this.rX * this.rZ), _t7 * _t8 + _t10 * _t9);
        }
        d.z = Math.atan2(_t1 * this.rY + _t5, java.lang.Math.sqrt(_t12));
        return d;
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
        Double3Impl d = (Double3Impl) dest;
        double _t0 = -this.rX;
        double _t4 = this.rY * this.rZ;
        double _t5 = this.rY * this.rW;
        double _t6 = java.lang.Math.fma(-this.rY, this.rY, 0.5);
        double _t7 = java.lang.Math.fma(this.rX, this.rZ, _t5);
        double _t8 = java.lang.Math.fma(_t0, this.rZ, _t5);
        double _t9 = java.lang.Math.fma(_t0, this.rX, _t6);
        double _t10 = java.lang.Math.fma(-this.rZ, this.rZ, _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        d.x = Math.atan2(java.lang.Math.fma(this.rX, this.rW, -_t4), java.lang.Math.sqrt(_t12));
        if (_t12 <= 1.9721522630525295E-31) {
            d.y = Math.atan2(_t8, _t10);
            d.z = 0.0;
        } else {
            d.y = Math.atan2(_t7, _t9);
            d.z = Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(this.rX, this.rW, _t4), _t9 * java.lang.Math.fma(-this.rX, this.rY, this.rZ * this.rW)), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
        }
        return d;
    }

    /** {@code getEulerAnglesYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesYXZ_mulAdd(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t0 = -this.rX;
        double _t4 = this.rY * this.rZ;
        double _t5 = this.rY * this.rW;
        double _t6 = 0.5 - this.rY * this.rY;
        double _t7 = this.rX * this.rZ + _t5;
        double _t8 = _t0 * this.rZ + _t5;
        double _t9 = _t0 * this.rX + _t6;
        double _t10 = _t6 - this.rZ * this.rZ;
        double _t12 = _t7 * _t7 + _t9 * _t9;
        d.x = Math.atan2(this.rX * this.rW - _t4, java.lang.Math.sqrt(_t12));
        if (_t12 <= 1.9721522630525295E-31) {
            d.y = Math.atan2(_t8, _t10);
            d.z = 0.0;
        } else {
            d.y = Math.atan2(_t7, _t9);
            d.z = Math.atan2(_t7 * (this.rX * this.rW + _t4) + _t9 * (this.rZ * this.rW - this.rX * this.rY), _t7 * _t8 + _t9 * _t10);
        }
        return d;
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
        Double3Impl d = (Double3Impl) dest;
        double _t0 = -this.rX;
        double _t4 = this.rY * this.rZ;
        double _t5 = this.rY * this.rW;
        double _t6 = java.lang.Math.fma(-this.rY, this.rY, 0.5);
        double _t7 = java.lang.Math.fma(this.rX, this.rZ, _t5);
        double _t8 = java.lang.Math.fma(_t0, this.rZ, _t5);
        double _t9 = java.lang.Math.fma(_t0, this.rX, _t6);
        double _t10 = java.lang.Math.fma(-this.rZ, this.rZ, _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        d.x = Math.atan2(java.lang.Math.fma(this.rX, this.rW, -_t4), java.lang.Math.sqrt(_t12));
        if (_t12 <= 0.25 * epsilon) {
            d.y = Math.atan2(_t8, _t10);
            d.z = 0.0;
        } else {
            d.y = Math.atan2(_t7, _t9);
            d.z = Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(this.rX, this.rW, _t4), _t9 * java.lang.Math.fma(-this.rX, this.rY, this.rZ * this.rW)), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
        }
        return d;
    }

    /** {@code getEulerAnglesYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesYXZ_mulAdd(double epsilon, @Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t0 = -this.rX;
        double _t4 = this.rY * this.rZ;
        double _t5 = this.rY * this.rW;
        double _t6 = 0.5 - this.rY * this.rY;
        double _t7 = this.rX * this.rZ + _t5;
        double _t8 = _t0 * this.rZ + _t5;
        double _t9 = _t0 * this.rX + _t6;
        double _t10 = _t6 - this.rZ * this.rZ;
        double _t12 = _t7 * _t7 + _t9 * _t9;
        d.x = Math.atan2(this.rX * this.rW - _t4, java.lang.Math.sqrt(_t12));
        if (_t12 <= 0.25 * epsilon) {
            d.y = Math.atan2(_t8, _t10);
            d.z = 0.0;
        } else {
            d.y = Math.atan2(_t7, _t9);
            d.z = Math.atan2(_t7 * (this.rX * this.rW + _t4) + _t9 * (this.rZ * this.rW - this.rX * this.rY), _t7 * _t8 + _t9 * _t10);
        }
        return d;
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
        Double3Impl d = (Double3Impl) dest;
        double _t4 = this.rX * this.rZ;
        double _t5 = this.rZ * this.rW;
        double _t6 = java.lang.Math.fma(-this.rY, this.rY, 0.5);
        double _t7 = java.lang.Math.fma(this.rY, this.rW, _t4);
        double _t8 = java.lang.Math.fma(this.rY, this.rW, -_t4);
        double _t9 = java.lang.Math.fma(-this.rZ, this.rZ, _t6);
        double _t10 = java.lang.Math.fma(-this.rX, this.rX, _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 1.9721522630525295E-31) {
            d.x = 0.0;
            d.y = Math.atan2(_t7, _t10);
        } else {
            d.x = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.rX, this.rW, this.rY * this.rZ), _t9, java.lang.Math.fma(this.rX, this.rY, -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
            d.y = Math.atan2(_t8, _t9);
        }
        d.z = Math.atan2(java.lang.Math.fma(this.rX, this.rY, _t5), java.lang.Math.sqrt(_t12));
        return d;
    }

    /** {@code getEulerAnglesYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesYZX_mulAdd(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t4 = this.rX * this.rZ;
        double _t5 = this.rZ * this.rW;
        double _t6 = 0.5 - this.rY * this.rY;
        double _t7 = this.rY * this.rW + _t4;
        double _t8 = this.rY * this.rW - _t4;
        double _t9 = _t6 - this.rZ * this.rZ;
        double _t10 = _t6 - this.rX * this.rX;
        double _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 1.9721522630525295E-31) {
            d.x = 0.0;
            d.y = Math.atan2(_t7, _t10);
        } else {
            d.x = Math.atan2((this.rX * this.rW + this.rY * this.rZ) * _t9 + (this.rX * this.rY - _t5) * _t8, _t7 * _t8 + _t10 * _t9);
            d.y = Math.atan2(_t8, _t9);
        }
        d.z = Math.atan2(this.rX * this.rY + _t5, java.lang.Math.sqrt(_t12));
        return d;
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
        Double3Impl d = (Double3Impl) dest;
        double _t4 = this.rX * this.rZ;
        double _t5 = this.rZ * this.rW;
        double _t6 = java.lang.Math.fma(-this.rY, this.rY, 0.5);
        double _t7 = java.lang.Math.fma(this.rY, this.rW, _t4);
        double _t8 = java.lang.Math.fma(this.rY, this.rW, -_t4);
        double _t9 = java.lang.Math.fma(-this.rZ, this.rZ, _t6);
        double _t10 = java.lang.Math.fma(-this.rX, this.rX, _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 0.25 * epsilon) {
            d.x = 0.0;
            d.y = Math.atan2(_t7, _t10);
        } else {
            d.x = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.rX, this.rW, this.rY * this.rZ), _t9, java.lang.Math.fma(this.rX, this.rY, -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
            d.y = Math.atan2(_t8, _t9);
        }
        d.z = Math.atan2(java.lang.Math.fma(this.rX, this.rY, _t5), java.lang.Math.sqrt(_t12));
        return d;
    }

    /** {@code getEulerAnglesYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesYZX_mulAdd(double epsilon, @Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t4 = this.rX * this.rZ;
        double _t5 = this.rZ * this.rW;
        double _t6 = 0.5 - this.rY * this.rY;
        double _t7 = this.rY * this.rW + _t4;
        double _t8 = this.rY * this.rW - _t4;
        double _t9 = _t6 - this.rZ * this.rZ;
        double _t10 = _t6 - this.rX * this.rX;
        double _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 0.25 * epsilon) {
            d.x = 0.0;
            d.y = Math.atan2(_t7, _t10);
        } else {
            d.x = Math.atan2((this.rX * this.rW + this.rY * this.rZ) * _t9 + (this.rX * this.rY - _t5) * _t8, _t7 * _t8 + _t10 * _t9);
            d.y = Math.atan2(_t8, _t9);
        }
        d.z = Math.atan2(this.rX * this.rY + _t5, java.lang.Math.sqrt(_t12));
        return d;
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
        Double3Impl d = (Double3Impl) dest;
        double _t0 = -this.rX;
        double _t4 = this.rY * this.rZ;
        double _t5 = this.rX * this.rY;
        double _t6 = java.lang.Math.fma(-this.rZ, this.rZ, 0.5);
        double _t7 = java.lang.Math.fma(this.rZ, this.rW, _t5);
        double _t8 = java.lang.Math.fma(this.rZ, this.rW, -_t5);
        double _t9 = java.lang.Math.fma(_t0, this.rX, _t6);
        double _t10 = java.lang.Math.fma(-this.rY, this.rY, _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        d.x = Math.atan2(java.lang.Math.fma(this.rX, this.rW, _t4), java.lang.Math.sqrt(_t12));
        if (_t12 <= 1.9721522630525295E-31) {
            d.y = 0.0;
            d.z = Math.atan2(_t7, _t10);
        } else {
            d.y = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.rX, this.rZ, this.rY * this.rW), _t9, java.lang.Math.fma(_t0, this.rW, _t4) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
            d.z = Math.atan2(_t8, _t9);
        }
        return d;
    }

    /** {@code getEulerAnglesZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesZXY_mulAdd(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t0 = -this.rX;
        double _t4 = this.rY * this.rZ;
        double _t5 = this.rX * this.rY;
        double _t6 = 0.5 - this.rZ * this.rZ;
        double _t7 = this.rZ * this.rW + _t5;
        double _t8 = this.rZ * this.rW - _t5;
        double _t9 = _t0 * this.rX + _t6;
        double _t10 = _t6 - this.rY * this.rY;
        double _t12 = _t9 * _t9 + _t8 * _t8;
        d.x = Math.atan2(this.rX * this.rW + _t4, java.lang.Math.sqrt(_t12));
        if (_t12 <= 1.9721522630525295E-31) {
            d.y = 0.0;
            d.z = Math.atan2(_t7, _t10);
        } else {
            d.y = Math.atan2((this.rX * this.rZ + this.rY * this.rW) * _t9 + (_t0 * this.rW + _t4) * _t8, _t7 * _t8 + _t9 * _t10);
            d.z = Math.atan2(_t8, _t9);
        }
        return d;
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
        Double3Impl d = (Double3Impl) dest;
        double _t0 = -this.rX;
        double _t4 = this.rY * this.rZ;
        double _t5 = this.rX * this.rY;
        double _t6 = java.lang.Math.fma(-this.rZ, this.rZ, 0.5);
        double _t7 = java.lang.Math.fma(this.rZ, this.rW, _t5);
        double _t8 = java.lang.Math.fma(this.rZ, this.rW, -_t5);
        double _t9 = java.lang.Math.fma(_t0, this.rX, _t6);
        double _t10 = java.lang.Math.fma(-this.rY, this.rY, _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        d.x = Math.atan2(java.lang.Math.fma(this.rX, this.rW, _t4), java.lang.Math.sqrt(_t12));
        if (_t12 <= 0.25 * epsilon) {
            d.y = 0.0;
            d.z = Math.atan2(_t7, _t10);
        } else {
            d.y = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.rX, this.rZ, this.rY * this.rW), _t9, java.lang.Math.fma(_t0, this.rW, _t4) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
            d.z = Math.atan2(_t8, _t9);
        }
        return d;
    }

    /** {@code getEulerAnglesZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesZXY_mulAdd(double epsilon, @Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t0 = -this.rX;
        double _t4 = this.rY * this.rZ;
        double _t5 = this.rX * this.rY;
        double _t6 = 0.5 - this.rZ * this.rZ;
        double _t7 = this.rZ * this.rW + _t5;
        double _t8 = this.rZ * this.rW - _t5;
        double _t9 = _t0 * this.rX + _t6;
        double _t10 = _t6 - this.rY * this.rY;
        double _t12 = _t9 * _t9 + _t8 * _t8;
        d.x = Math.atan2(this.rX * this.rW + _t4, java.lang.Math.sqrt(_t12));
        if (_t12 <= 0.25 * epsilon) {
            d.y = 0.0;
            d.z = Math.atan2(_t7, _t10);
        } else {
            d.y = Math.atan2((this.rX * this.rZ + this.rY * this.rW) * _t9 + (_t0 * this.rW + _t4) * _t8, _t7 * _t8 + _t9 * _t10);
            d.z = Math.atan2(_t8, _t9);
        }
        return d;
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
        Double3Impl d = (Double3Impl) dest;
        double _t3 = -this.rX;
        double _t4 = this.rZ * this.rW;
        double _t5 = this.rY * this.rW;
        double _t6 = java.lang.Math.fma(-this.rZ, this.rZ, 0.5);
        double _t7 = java.lang.Math.fma(this.rX, this.rY, _t4);
        double _t8 = java.lang.Math.fma(_t3, this.rY, _t4);
        double _t9 = java.lang.Math.fma(-this.rY, this.rY, _t6);
        double _t10 = java.lang.Math.fma(_t3, this.rX, _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 1.9721522630525295E-31) {
            d.x = 0.0;
            d.z = Math.atan2(_t8, _t10);
        } else {
            d.x = Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(this.rX, this.rZ, _t5), _t9 * java.lang.Math.fma(-this.rY, this.rZ, this.rX * this.rW)), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
            d.z = Math.atan2(_t7, _t9);
        }
        d.y = Math.atan2(java.lang.Math.fma(_t3, this.rZ, _t5), java.lang.Math.sqrt(_t12));
        return d;
    }

    /** {@code getEulerAnglesZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesZYX_mulAdd(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t3 = -this.rX;
        double _t4 = this.rZ * this.rW;
        double _t5 = this.rY * this.rW;
        double _t6 = 0.5 - this.rZ * this.rZ;
        double _t7 = this.rX * this.rY + _t4;
        double _t8 = _t3 * this.rY + _t4;
        double _t9 = _t6 - this.rY * this.rY;
        double _t10 = _t3 * this.rX + _t6;
        double _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 1.9721522630525295E-31) {
            d.x = 0.0;
            d.z = Math.atan2(_t8, _t10);
        } else {
            d.x = Math.atan2(_t7 * (this.rX * this.rZ + _t5) + _t9 * (this.rX * this.rW - this.rY * this.rZ), _t7 * _t8 + _t10 * _t9);
            d.z = Math.atan2(_t7, _t9);
        }
        d.y = Math.atan2(_t3 * this.rZ + _t5, java.lang.Math.sqrt(_t12));
        return d;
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
        Double3Impl d = (Double3Impl) dest;
        double _t3 = -this.rX;
        double _t4 = this.rZ * this.rW;
        double _t5 = this.rY * this.rW;
        double _t6 = java.lang.Math.fma(-this.rZ, this.rZ, 0.5);
        double _t7 = java.lang.Math.fma(this.rX, this.rY, _t4);
        double _t8 = java.lang.Math.fma(_t3, this.rY, _t4);
        double _t9 = java.lang.Math.fma(-this.rY, this.rY, _t6);
        double _t10 = java.lang.Math.fma(_t3, this.rX, _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 0.25 * epsilon) {
            d.x = 0.0;
            d.z = Math.atan2(_t8, _t10);
        } else {
            d.x = Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(this.rX, this.rZ, _t5), _t9 * java.lang.Math.fma(-this.rY, this.rZ, this.rX * this.rW)), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
            d.z = Math.atan2(_t7, _t9);
        }
        d.y = Math.atan2(java.lang.Math.fma(_t3, this.rZ, _t5), java.lang.Math.sqrt(_t12));
        return d;
    }

    /** {@code getEulerAnglesZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesZYX_mulAdd(double epsilon, @Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t3 = -this.rX;
        double _t4 = this.rZ * this.rW;
        double _t5 = this.rY * this.rW;
        double _t6 = 0.5 - this.rZ * this.rZ;
        double _t7 = this.rX * this.rY + _t4;
        double _t8 = _t3 * this.rY + _t4;
        double _t9 = _t6 - this.rY * this.rY;
        double _t10 = _t3 * this.rX + _t6;
        double _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 0.25 * epsilon) {
            d.x = 0.0;
            d.z = Math.atan2(_t8, _t10);
        } else {
            d.x = Math.atan2(_t7 * (this.rX * this.rZ + _t5) + _t9 * (this.rX * this.rW - this.rY * this.rZ), _t7 * _t8 + _t10 * _t9);
            d.z = Math.atan2(_t7, _t9);
        }
        d.y = Math.atan2(_t3 * this.rZ + _t5, java.lang.Math.sqrt(_t12));
        return d;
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
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        d.x = this.rX;
        d.y = this.rY;
        d.z = this.rZ;
        d.w = this.rW;
        return d;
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
        Double3Impl d = (Double3Impl) dest;
        d.x = 2.0 * (java.lang.Math.fma(this.rY, this.dZ, -(this.rZ * this.dY)) + java.lang.Math.fma(this.rW, this.dX, this.rX * -this.dW));
        d.y = 2.0 * (java.lang.Math.fma(this.rZ, this.dX, -(this.rX * this.dZ)) + java.lang.Math.fma(this.rW, this.dY, this.rY * -this.dW));
        d.z = 2.0 * (java.lang.Math.fma(this.rX, this.dY, -(this.rY * this.dX)) + java.lang.Math.fma(this.rW, this.dZ, this.rZ * -this.dW));
        return d;
    }

    /** {@code getTranslation} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getTranslation_mulAdd(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        d.x = 2.0 * (this.rY * this.dZ - this.rZ * this.dY + (this.rW * this.dX - this.rX * this.dW));
        d.y = 2.0 * (this.rZ * this.dX - this.rX * this.dZ + (this.rW * this.dY - this.rY * this.dW));
        d.z = 2.0 * (this.rX * this.dY - this.rY * this.dX + (this.rW * this.dZ - this.rZ * this.dW));
        return d;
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
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        d.rX = -this.rX;
        d.rY = -this.rY;
        d.rZ = -this.rZ;
        d.rW = this.rW;
        d.dX = -this.dX;
        d.dY = -this.dY;
        d.dZ = -this.dZ;
        d.dW = this.dW;
        return d;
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
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _t8_inv = 1.0 / (java.lang.Math.fma(this.rX, this.rX, this.rY * this.rY) + java.lang.Math.fma(this.rZ, this.rZ, this.rW * this.rW));
        double _sp0 = 2.0 * (java.lang.Math.fma(this.rX, this.dX, this.rY * this.dY) + java.lang.Math.fma(this.rZ, this.dZ, this.rW * this.dW)) * _t8_inv * _t8_inv;
        double _rd0 = this.rX;
        double _rd1 = this.rY;
        double _rd2 = this.rZ;
        double _rd3 = this.rW;
        d.rX = _rd0 * -_t8_inv;
        d.rY = _rd1 * -_t8_inv;
        d.rZ = _rd2 * -_t8_inv;
        d.rW = _rd3 * _t8_inv;
        d.dX = java.lang.Math.fma(_rd0, _sp0, this.dX * -_t8_inv);
        d.dY = java.lang.Math.fma(_rd1, _sp0, this.dY * -_t8_inv);
        d.dZ = java.lang.Math.fma(_rd2, _sp0, this.dZ * -_t8_inv);
        d.dW = java.lang.Math.fma(this.dW, _t8_inv, -(_rd3 * _sp0));
        return d;
    }

    /** {@code invert} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat invert_mulAdd(@Mutated DoubleDualQuat dest) {
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _t8_inv = 1.0 / (this.rX * this.rX + this.rY * this.rY + (this.rZ * this.rZ + this.rW * this.rW));
        double _sp0 = 2.0 * (this.rX * this.dX + this.rY * this.dY + (this.rZ * this.dZ + this.rW * this.dW)) * _t8_inv * _t8_inv;
        double _rd0 = this.rX;
        double _rd1 = this.rY;
        double _rd2 = this.rZ;
        double _rd3 = this.rW;
        d.rX = _rd0 * -_t8_inv;
        d.rY = _rd1 * -_t8_inv;
        d.rZ = _rd2 * -_t8_inv;
        d.rW = _rd3 * _t8_inv;
        d.dX = _rd0 * _sp0 - this.dX * _t8_inv;
        d.dY = _rd1 * _sp0 - this.dY * _t8_inv;
        d.dZ = _rd2 * _sp0 - this.dZ * _t8_inv;
        d.dW = this.dW * _t8_inv - _rd3 * _sp0;
        return d;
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
            return java.lang.Math.sqrt(java.lang.Math.fma(this.rX, this.rX, this.rY * this.rY) + java.lang.Math.fma(this.rZ, this.rZ, this.rW * this.rW));
        } else {
            return java.lang.Math.sqrt(this.rX * this.rX + this.rY * this.rY + (this.rZ * this.rZ + this.rW * this.rW));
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
            return java.lang.Math.fma(this.rX, this.rX, this.rY * this.rY) + java.lang.Math.fma(this.rZ, this.rZ, this.rW * this.rW);
        } else {
            return this.rX * this.rX + this.rY * this.rY + (this.rZ * this.rZ + this.rW * this.rW);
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
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _t0 = java.lang.Math.abs(this.rW);
        double _t3 = java.lang.Math.fma(this.rX, this.rX, java.lang.Math.fma(this.rY, this.rY, java.lang.Math.fma(this.rZ, this.rZ, 1.232595164407831E-32)));
        double _t7 = Math.atan2(java.lang.Math.sqrt(_t3), _t0) / java.lang.Math.sqrt(_t3);
        double _sp0 = this.dW * java.lang.Math.fma(_t7, _t0, -1.0) / _t3;
        double _t10 = this.rW < 0.0 ? -_t7 : _t7;
        double _rd0 = this.rX;
        double _rd1 = this.rY;
        double _rd2 = this.rZ;
        d.rX = _rd0 * _t10;
        d.rY = _rd1 * _t10;
        d.rZ = _rd2 * _t10;
        d.rW = 0.0;
        d.dX = java.lang.Math.fma(this.dX, _t10, _rd0 * _sp0);
        d.dY = java.lang.Math.fma(this.dY, _t10, _rd1 * _sp0);
        d.dZ = java.lang.Math.fma(this.dZ, _t10, _rd2 * _sp0);
        d.dW = 0.0;
        return d;
    }

    /** {@code log} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat log_mulAdd(@Mutated DoubleDualQuat dest) {
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _t0 = java.lang.Math.abs(this.rW);
        double _t3 = this.rX * this.rX + (this.rY * this.rY + (this.rZ * this.rZ + 1.232595164407831E-32));
        double _t7 = Math.atan2(java.lang.Math.sqrt(_t3), _t0) / java.lang.Math.sqrt(_t3);
        double _sp0 = this.dW * (_t7 * _t0 - 1.0) / _t3;
        double _t10 = this.rW < 0.0 ? -_t7 : _t7;
        double _rd0 = this.rX;
        double _rd1 = this.rY;
        double _rd2 = this.rZ;
        d.rX = _rd0 * _t10;
        d.rY = _rd1 * _t10;
        d.rZ = _rd2 * _t10;
        d.rW = 0.0;
        d.dX = this.dX * _t10 + _rd0 * _sp0;
        d.dY = this.dY * _t10 + _rd1 * _sp0;
        d.dZ = this.dZ * _t10 + _rd2 * _sp0;
        d.dW = 0.0;
        return d;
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
        if (org.joml2.internal.FmaSwitch.ON) return makeFromMatrix_fma(m);
        return makeFromMatrix_mulAdd(m);
    }

    /** {@code makeFromMatrix} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat makeFromMatrix_fma(Double4x4R m) {
        Double4x4Impl mImpl = (Double4x4Impl) m;
        double _t1 = 1.0 - mImpl.m00;
        double _t2 = 0.5 * mImpl.m23;
        double _t3 = 0.5 * mImpl.m03;
        double _t4 = 0.5 * mImpl.m13;
        double _t6 = mImpl.m21 - mImpl.m12;
        double _t8 = mImpl.m01 + mImpl.m10;
        double _t9 = mImpl.m02 + mImpl.m20;
        double _t10 = mImpl.m02 - mImpl.m20;
        double _t11 = mImpl.m12 + mImpl.m21;
        double _t12 = mImpl.m10 - mImpl.m01;
        double _t16 = mImpl.m22 + (mImpl.m00 + mImpl.m11);
        double _t17 = 1.0 + _t16;
        double _t18 = mImpl.m00 + (1.0 - mImpl.m11 - mImpl.m22);
        double _t19 = mImpl.m11 + (_t1 - mImpl.m22);
        double _t20 = mImpl.m22 + (_t1 - mImpl.m11);
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t17);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t19);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t20);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t18);
        double _t65, _t66, _t67, _t68;
        if (_t16 > 0.0) {
            _t65 = _sp0 * _t6;
            _t66 = _sp0 * _t10;
            _t67 = _sp0 * _t12;
            _t68 = 0.5 * java.lang.Math.sqrt(_t17);
        } else {
            if (mImpl.m00 > Math.max(mImpl.m11, mImpl.m22)) {
                _t65 = 0.5 * java.lang.Math.sqrt(_t18);
                _t66 = _sp3 * _t8;
                _t67 = _sp3 * _t9;
                _t68 = _sp3 * _t6;
            } else {
                if (mImpl.m11 > mImpl.m22) {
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
        this.rX = _t65;
        this.rY = _t66;
        this.rZ = _t67;
        this.rW = _t68;
        this.dX = java.lang.Math.fma(-_t2, _t66, java.lang.Math.fma(_t3, _t68, _t4 * _t67));
        this.dY = java.lang.Math.fma(_t2, _t65, java.lang.Math.fma(_t4, _t68, -(_t3 * _t67)));
        this.dZ = java.lang.Math.fma(_t2, _t68, java.lang.Math.fma(_t3, _t66, -(_t4 * _t65)));
        this.dW = -java.lang.Math.fma(_t2, _t67, java.lang.Math.fma(_t3, _t65, _t4 * _t66));
        return this;
    }

    /** {@code makeFromMatrix} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat makeFromMatrix_mulAdd(Double4x4R m) {
        Double4x4Impl mImpl = (Double4x4Impl) m;
        double _t1 = 1.0 - mImpl.m00;
        double _t2 = 0.5 * mImpl.m23;
        double _t3 = 0.5 * mImpl.m03;
        double _t4 = 0.5 * mImpl.m13;
        double _t6 = mImpl.m21 - mImpl.m12;
        double _t8 = mImpl.m01 + mImpl.m10;
        double _t9 = mImpl.m02 + mImpl.m20;
        double _t10 = mImpl.m02 - mImpl.m20;
        double _t11 = mImpl.m12 + mImpl.m21;
        double _t12 = mImpl.m10 - mImpl.m01;
        double _t16 = mImpl.m22 + (mImpl.m00 + mImpl.m11);
        double _t17 = 1.0 + _t16;
        double _t18 = mImpl.m00 + (1.0 - mImpl.m11 - mImpl.m22);
        double _t19 = mImpl.m11 + (_t1 - mImpl.m22);
        double _t20 = mImpl.m22 + (_t1 - mImpl.m11);
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t17);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t19);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t20);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t18);
        double _t65, _t66, _t67, _t68;
        if (_t16 > 0.0) {
            _t65 = _sp0 * _t6;
            _t66 = _sp0 * _t10;
            _t67 = _sp0 * _t12;
            _t68 = 0.5 * java.lang.Math.sqrt(_t17);
        } else {
            if (mImpl.m00 > Math.max(mImpl.m11, mImpl.m22)) {
                _t65 = 0.5 * java.lang.Math.sqrt(_t18);
                _t66 = _sp3 * _t8;
                _t67 = _sp3 * _t9;
                _t68 = _sp3 * _t6;
            } else {
                if (mImpl.m11 > mImpl.m22) {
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
        this.rX = _t65;
        this.rY = _t66;
        this.rZ = _t67;
        this.rW = _t68;
        this.dX = _t3 * _t68 + _t4 * _t67 - _t2 * _t66;
        this.dY = _t2 * _t65 + (_t4 * _t68 - _t3 * _t67);
        this.dZ = _t2 * _t68 + (_t3 * _t66 - _t4 * _t65);
        this.dW = -(_t2 * _t67 + (_t3 * _t65 + _t4 * _t66));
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
        if (org.joml2.internal.FmaSwitch.ON) return makeFromMatrix_fma(m);
        return makeFromMatrix_mulAdd(m);
    }

    /** {@code makeFromMatrix} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat makeFromMatrix_fma(Double3x4R m) {
        Double3x4Impl mImpl = (Double3x4Impl) m;
        double _t1 = 1.0 - mImpl.m00;
        double _t2 = 0.5 * mImpl.m23;
        double _t3 = 0.5 * mImpl.m03;
        double _t4 = 0.5 * mImpl.m13;
        double _t6 = mImpl.m21 - mImpl.m12;
        double _t8 = mImpl.m01 + mImpl.m10;
        double _t9 = mImpl.m02 + mImpl.m20;
        double _t10 = mImpl.m02 - mImpl.m20;
        double _t11 = mImpl.m12 + mImpl.m21;
        double _t12 = mImpl.m10 - mImpl.m01;
        double _t16 = mImpl.m22 + (mImpl.m00 + mImpl.m11);
        double _t17 = 1.0 + _t16;
        double _t18 = mImpl.m00 + (1.0 - mImpl.m11 - mImpl.m22);
        double _t19 = mImpl.m11 + (_t1 - mImpl.m22);
        double _t20 = mImpl.m22 + (_t1 - mImpl.m11);
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t17);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t19);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t20);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t18);
        double _t65, _t66, _t67, _t68;
        if (_t16 > 0.0) {
            _t65 = _sp0 * _t6;
            _t66 = _sp0 * _t10;
            _t67 = _sp0 * _t12;
            _t68 = 0.5 * java.lang.Math.sqrt(_t17);
        } else {
            if (mImpl.m00 > Math.max(mImpl.m11, mImpl.m22)) {
                _t65 = 0.5 * java.lang.Math.sqrt(_t18);
                _t66 = _sp3 * _t8;
                _t67 = _sp3 * _t9;
                _t68 = _sp3 * _t6;
            } else {
                if (mImpl.m11 > mImpl.m22) {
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
        this.rX = _t65;
        this.rY = _t66;
        this.rZ = _t67;
        this.rW = _t68;
        this.dX = java.lang.Math.fma(-_t2, _t66, java.lang.Math.fma(_t3, _t68, _t4 * _t67));
        this.dY = java.lang.Math.fma(_t2, _t65, java.lang.Math.fma(_t4, _t68, -(_t3 * _t67)));
        this.dZ = java.lang.Math.fma(_t2, _t68, java.lang.Math.fma(_t3, _t66, -(_t4 * _t65)));
        this.dW = -java.lang.Math.fma(_t2, _t67, java.lang.Math.fma(_t3, _t65, _t4 * _t66));
        return this;
    }

    /** {@code makeFromMatrix} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat makeFromMatrix_mulAdd(Double3x4R m) {
        Double3x4Impl mImpl = (Double3x4Impl) m;
        double _t1 = 1.0 - mImpl.m00;
        double _t2 = 0.5 * mImpl.m23;
        double _t3 = 0.5 * mImpl.m03;
        double _t4 = 0.5 * mImpl.m13;
        double _t6 = mImpl.m21 - mImpl.m12;
        double _t8 = mImpl.m01 + mImpl.m10;
        double _t9 = mImpl.m02 + mImpl.m20;
        double _t10 = mImpl.m02 - mImpl.m20;
        double _t11 = mImpl.m12 + mImpl.m21;
        double _t12 = mImpl.m10 - mImpl.m01;
        double _t16 = mImpl.m22 + (mImpl.m00 + mImpl.m11);
        double _t17 = 1.0 + _t16;
        double _t18 = mImpl.m00 + (1.0 - mImpl.m11 - mImpl.m22);
        double _t19 = mImpl.m11 + (_t1 - mImpl.m22);
        double _t20 = mImpl.m22 + (_t1 - mImpl.m11);
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t17);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t19);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t20);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t18);
        double _t65, _t66, _t67, _t68;
        if (_t16 > 0.0) {
            _t65 = _sp0 * _t6;
            _t66 = _sp0 * _t10;
            _t67 = _sp0 * _t12;
            _t68 = 0.5 * java.lang.Math.sqrt(_t17);
        } else {
            if (mImpl.m00 > Math.max(mImpl.m11, mImpl.m22)) {
                _t65 = 0.5 * java.lang.Math.sqrt(_t18);
                _t66 = _sp3 * _t8;
                _t67 = _sp3 * _t9;
                _t68 = _sp3 * _t6;
            } else {
                if (mImpl.m11 > mImpl.m22) {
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
        this.rX = _t65;
        this.rY = _t66;
        this.rZ = _t67;
        this.rW = _t68;
        this.dX = _t3 * _t68 + _t4 * _t67 - _t2 * _t66;
        this.dY = _t2 * _t65 + (_t4 * _t68 - _t3 * _t67);
        this.dZ = _t2 * _t68 + (_t3 * _t66 - _t4 * _t65);
        this.dW = -(_t2 * _t67 + (_t3 * _t65 + _t4 * _t66));
        return this;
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
        Double3x3Impl mImpl = (Double3x3Impl) m;
        double _r0 = mImpl.m00;
        double _r1 = mImpl.m21;
        double _r2 = mImpl.m12;
        double _r3 = mImpl.m11;
        double _r4 = mImpl.m22;
        double _r5 = mImpl.m01;
        double _r6 = mImpl.m10;
        double _r7 = mImpl.m02;
        double _r8 = mImpl.m20;
        double _t1 = 1.0 - _r0;
        double _t3 = _r1 - _r2;
        double _t4 = Math.max(_r3, _r4);
        double _t5 = _r5 + _r6;
        double _t6 = _r7 + _r8;
        double _t13 = _r4 + (_r0 + _r3);
        double _t14 = 1.0 + _t13;
        double _t15 = _r0 + (1.0 - _r3 - _r4);
        double _t16 = _r3 + (_t1 - _r4);
        double _t17 = _r4 + (_t1 - _r3);
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t14);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t16);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t17);
        this.rX = _t13 > 0.0 ? _sp0 * _t3 : _r0 > _t4 ? 0.5 * java.lang.Math.sqrt(_t15) : _r3 > _r4 ? _sp1 * _t5 : _sp2 * _t6;
        return makeFromMatrix_s81574d1e_1(this, _r0, _r3, _r4, _t3, _t4, _t5, _t6, _r7 - _r8, _r2 + _r1, _r6 - _r5, _t13, _t14, _t16, _t17, _sp0, _sp1, _sp2, 0.5 / java.lang.Math.sqrt(_t15));
    }

    /** Piece 2 of {@code makeFromMatrix}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeFromMatrix_s81574d1e_1(DoubleDualQuatImpl d, double _r0, double _r3, double _r4, double _t3, double _t4, double _t5, double _t6, double _t7, double _t8, double _t9, double _t13, double _t14, double _t16, double _t17, double _sp0, double _sp1, double _sp2, double _sp3) {
        d.rY = _t13 > 0.0 ? _sp0 * _t7 : _r0 > _t4 ? _sp3 * _t5 : _r3 > _r4 ? 0.5 * java.lang.Math.sqrt(_t16) : _sp2 * _t8;
        d.rZ = _t13 > 0.0 ? _sp0 * _t9 : _r0 > _t4 ? _sp3 * _t6 : _r3 > _r4 ? _sp1 * _t8 : 0.5 * java.lang.Math.sqrt(_t17);
        d.rW = _t13 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t14) : _r0 > _t4 ? _sp3 * _t3 : _r3 > _r4 ? _sp1 * _t7 : _sp2 * _t9;
        d.dX = 0.0;
        d.dY = 0.0;
        d.dZ = 0.0;
        d.dW = 0.0;
        return d;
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
        if (!org.joml2.internal.FmaSwitch.ON) return normalize_mulAdd(dest);
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _t4 = java.lang.Math.fma(this.rX, this.rX, this.rY * this.rY) + java.lang.Math.fma(this.rZ, this.rZ, this.rW * this.rW);
        double _t6 = _t4 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t4) : 0.0;
        d.rX = this.rX * _t6;
        d.rY = this.rY * _t6;
        d.rZ = this.rZ * _t6;
        d.rW = this.rW * _t6;
        d.dX = this.dX * _t6;
        d.dY = this.dY * _t6;
        d.dZ = this.dZ * _t6;
        d.dW = this.dW * _t6;
        return d;
    }

    /** {@code normalize} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat normalize_mulAdd(@Mutated DoubleDualQuat dest) {
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _t4 = this.rX * this.rX + this.rY * this.rY + (this.rZ * this.rZ + this.rW * this.rW);
        double _t6 = _t4 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t4) : 0.0;
        d.rX = this.rX * _t6;
        d.rY = this.rY * _t6;
        d.rZ = this.rZ * _t6;
        d.rW = this.rW * _t6;
        d.dX = this.dX * _t6;
        d.dY = this.dY * _t6;
        d.dZ = this.dZ * _t6;
        d.dW = this.dW * _t6;
        return d;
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
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _t0 = java.lang.Math.abs(this.rW);
        double _t3 = java.lang.Math.fma(this.rX, this.rX, java.lang.Math.fma(this.rY, this.rY, java.lang.Math.fma(this.rZ, this.rZ, 1.232595164407831E-32)));
        double _t7 = t * Math.atan2(java.lang.Math.sqrt(_t3), _t0);
        double _t9 = Math.cosWithSin(_t7);
        double _t12 = Math.sinWithCos(_t7) / java.lang.Math.sqrt(_t3);
        double _sp0 = this.dW * java.lang.Math.fma(_t12, _t0, -(t * _t9)) / _t3;
        double _t15 = this.rW < 0.0 ? -_t12 : _t12;
        double _rd0 = this.rX;
        double _rd1 = this.rY;
        double _rd2 = this.rZ;
        d.rX = _rd0 * _t15;
        d.rY = _rd1 * _t15;
        d.rZ = _rd2 * _t15;
        d.rW = _t9;
        d.dX = java.lang.Math.fma(this.dX, _t15, _rd0 * _sp0);
        d.dY = java.lang.Math.fma(this.dY, _t15, _rd1 * _sp0);
        d.dZ = java.lang.Math.fma(this.dZ, _t15, _rd2 * _sp0);
        d.dW = t * this.dW * _t15;
        return d;
    }

    /** {@code pow} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat pow_mulAdd(double t, @Mutated DoubleDualQuat dest) {
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _t0 = java.lang.Math.abs(this.rW);
        double _t3 = this.rX * this.rX + (this.rY * this.rY + (this.rZ * this.rZ + 1.232595164407831E-32));
        double _t7 = t * Math.atan2(java.lang.Math.sqrt(_t3), _t0);
        double _t9 = Math.cosWithSin(_t7);
        double _t12 = Math.sinWithCos(_t7) / java.lang.Math.sqrt(_t3);
        double _sp0 = this.dW * (_t12 * _t0 - t * _t9) / _t3;
        double _t15 = this.rW < 0.0 ? -_t12 : _t12;
        double _rd0 = this.rX;
        double _rd1 = this.rY;
        double _rd2 = this.rZ;
        d.rX = _rd0 * _t15;
        d.rY = _rd1 * _t15;
        d.rZ = _rd2 * _t15;
        d.rW = _t9;
        d.dX = this.dX * _t15 + _rd0 * _sp0;
        d.dY = this.dY * _t15 + _rd1 * _sp0;
        d.dZ = this.dZ * _t15 + _rd2 * _sp0;
        d.dW = t * this.dW * _t15;
        return d;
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
        DoubleQuatImpl dualImpl = (DoubleQuatImpl) dual;
        double dualX = dualImpl.x;
        double dualY = dualImpl.y;
        double dualZ = dualImpl.z;
        double dualW = dualImpl.w;
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        d.rX = this.rX;
        d.rY = this.rY;
        d.rZ = this.rZ;
        d.rW = this.rW;
        d.dX = dualX;
        d.dY = dualY;
        d.dZ = dualZ;
        d.dW = dualW;
        return d;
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
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        d.rX = this.rX;
        d.rY = this.rY;
        d.rZ = this.rZ;
        d.rW = this.rW;
        d.dX = dualX;
        d.dY = dualY;
        d.dZ = dualZ;
        d.dW = dualW;
        return d;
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
        DoubleQuatImpl realImpl = (DoubleQuatImpl) real;
        double realX = realImpl.x;
        double realY = realImpl.y;
        double realZ = realImpl.z;
        double realW = realImpl.w;
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        d.rX = realX;
        d.rY = realY;
        d.rZ = realZ;
        d.rW = realW;
        d.dX = this.dX;
        d.dY = this.dY;
        d.dZ = this.dZ;
        d.dW = this.dW;
        return d;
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
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        d.rX = realX;
        d.rY = realY;
        d.rZ = realZ;
        d.rW = realW;
        d.dX = this.dX;
        d.dY = this.dY;
        d.dZ = this.dZ;
        d.dW = this.dW;
        return d;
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
        DoubleQuatImpl rotationImpl = (DoubleQuatImpl) rotation;
        return setRotation(rotationImpl.x, rotationImpl.y, rotationImpl.z, rotationImpl.w, dest);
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
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _t18 = java.lang.Math.fma(this.rX, this.dY, -(this.rY * this.dX)) + java.lang.Math.fma(this.rW, this.dZ, this.rZ * -this.dW);
        double _t19 = java.lang.Math.fma(this.rZ, this.dX, -(this.rX * this.dZ)) + java.lang.Math.fma(this.rW, this.dY, this.rY * -this.dW);
        double _t20 = java.lang.Math.fma(this.rY, this.dZ, -(this.rZ * this.dY)) + java.lang.Math.fma(this.rW, this.dX, this.rX * -this.dW);
        d.rX = rotationX;
        d.rY = rotationY;
        d.rZ = rotationZ;
        d.rW = rotationW;
        d.dX = java.lang.Math.fma(-rotationY, _t18, java.lang.Math.fma(rotationZ, _t19, rotationW * _t20));
        d.dY = java.lang.Math.fma(rotationX, _t18, java.lang.Math.fma(rotationW, _t19, -(rotationZ * _t20)));
        d.dZ = java.lang.Math.fma(rotationW, _t18, java.lang.Math.fma(rotationY, _t20, -(rotationX * _t19)));
        d.dW = -java.lang.Math.fma(rotationZ, _t18, java.lang.Math.fma(rotationX, _t20, rotationY * _t19));
        return d;
    }

    /** {@code setRotation} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat setRotation_mulAdd(double rotationX, double rotationY, double rotationZ, double rotationW, @Mutated DoubleDualQuat dest) {
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _t18 = this.rX * this.dY - this.rY * this.dX + (this.rW * this.dZ - this.rZ * this.dW);
        double _t19 = this.rZ * this.dX - this.rX * this.dZ + (this.rW * this.dY - this.rY * this.dW);
        double _t20 = this.rY * this.dZ - this.rZ * this.dY + (this.rW * this.dX - this.rX * this.dW);
        d.rX = rotationX;
        d.rY = rotationY;
        d.rZ = rotationZ;
        d.rW = rotationW;
        d.dX = rotationZ * _t19 + rotationW * _t20 - rotationY * _t18;
        d.dY = rotationX * _t18 + (rotationW * _t19 - rotationZ * _t20);
        d.dZ = rotationW * _t18 + (rotationY * _t20 - rotationX * _t19);
        d.dW = -(rotationZ * _t18 + (rotationX * _t20 + rotationY * _t19));
        return d;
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
        Double3Impl translationImpl = (Double3Impl) translation;
        double translationX = translationImpl.x;
        double translationY = translationImpl.y;
        double translationZ = translationImpl.z;
        if (!org.joml2.internal.FmaSwitch.ON) return setTranslation_mulAdd(translationX, translationY, translationZ, dest);
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _t0 = 0.5 * translationZ;
        double _t1 = 0.5 * translationY;
        double _t2 = 0.5 * translationX;
        double _rd0 = this.rX;
        double _rd1 = this.rY;
        double _rd2 = this.rZ;
        double _rd3 = this.rW;
        d.rX = _rd0;
        d.rY = _rd1;
        d.rZ = _rd2;
        d.rW = _rd3;
        d.dX = java.lang.Math.fma(-_rd1, _t0, java.lang.Math.fma(_rd2, _t1, _rd3 * _t2));
        d.dY = java.lang.Math.fma(_rd0, _t0, java.lang.Math.fma(_rd3, _t1, -(_rd2 * _t2)));
        d.dZ = java.lang.Math.fma(_rd3, _t0, java.lang.Math.fma(_rd1, _t2, -(_rd0 * _t1)));
        d.dW = -java.lang.Math.fma(_rd2, _t0, java.lang.Math.fma(_rd0, _t2, _rd1 * _t1));
        return d;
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
        if (!org.joml2.internal.FmaSwitch.ON) return setTranslation_mulAdd(translationX, translationY, translationZ, dest);
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _t0 = 0.5 * translationZ;
        double _t1 = 0.5 * translationY;
        double _t2 = 0.5 * translationX;
        double _rd0 = this.rX;
        double _rd1 = this.rY;
        double _rd2 = this.rZ;
        double _rd3 = this.rW;
        d.rX = _rd0;
        d.rY = _rd1;
        d.rZ = _rd2;
        d.rW = _rd3;
        d.dX = java.lang.Math.fma(-_rd1, _t0, java.lang.Math.fma(_rd2, _t1, _rd3 * _t2));
        d.dY = java.lang.Math.fma(_rd0, _t0, java.lang.Math.fma(_rd3, _t1, -(_rd2 * _t2)));
        d.dZ = java.lang.Math.fma(_rd3, _t0, java.lang.Math.fma(_rd1, _t2, -(_rd0 * _t1)));
        d.dW = -java.lang.Math.fma(_rd2, _t0, java.lang.Math.fma(_rd0, _t2, _rd1 * _t1));
        return d;
    }

    /** {@code setTranslation} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat setTranslation_mulAdd(double translationX, double translationY, double translationZ, @Mutated DoubleDualQuat dest) {
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _t0 = 0.5 * translationZ;
        double _t1 = 0.5 * translationY;
        double _t2 = 0.5 * translationX;
        double _rd0 = this.rX;
        double _rd1 = this.rY;
        double _rd2 = this.rZ;
        double _rd3 = this.rW;
        d.rX = _rd0;
        d.rY = _rd1;
        d.rZ = _rd2;
        d.rW = _rd3;
        d.dX = _rd2 * _t1 + _rd3 * _t2 - _rd1 * _t0;
        d.dY = _rd0 * _t0 + (_rd3 * _t1 - _rd2 * _t2);
        d.dZ = _rd3 * _t0 + (_rd1 * _t2 - _rd0 * _t1);
        d.dW = -(_rd2 * _t0 + (_rd0 * _t2 + _rd1 * _t1));
        return d;
    }

    /** Private column 0 of {@code toMatrix}: computes and stores it; reached only through it. */
    private void toMatrix_s20bb8ca5_c0_fma(Double4x4Impl _dst, double _t0, double _t3, double _t10, double _r0, double _t5, double _t7, double _r2, double _t8) {
        _dst.m00 = java.lang.Math.fma(_t0, _t3, _t10);
        _dst.m10 = java.lang.Math.fma(_r0, _t5, _t7);
        _dst.m20 = java.lang.Math.fma(_r2, _t5, -_t8);
        _dst.m30 = 0.0;
    }

    /** Private column 1 of {@code toMatrix}: computes and stores it; reached only through it. */
    private void toMatrix_s20bb8ca5_c1_fma(Double4x4Impl _dst, double _r0, double _t5, double _t7, double _t2, double _t10, double _r2, double _t3, double _t9) {
        _dst.m01 = java.lang.Math.fma(_r0, _t5, -_t7);
        _dst.m11 = java.lang.Math.fma(_t2, _t5, _t10);
        _dst.m21 = java.lang.Math.fma(_r2, _t3, _t9);
        _dst.m31 = 0.0;
    }

    /** Private column 2 of {@code toMatrix}: computes and stores it; reached only through it. */
    private void toMatrix_s20bb8ca5_c2_fma(Double4x4Impl _dst, double _r2, double _t5, double _t8, double _t3, double _t9, double _t2, double _t0) {
        _dst.m02 = java.lang.Math.fma(_r2, _t5, _t8);
        _dst.m12 = java.lang.Math.fma(_r2, _t3, -_t9);
        _dst.m22 = java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0));
        _dst.m32 = 0.0;
    }

    /** Private column 3 of {@code toMatrix}: computes and stores it; reached only through it. */
    private void toMatrix_s20bb8ca5_c3_fma(Double4x4Impl _dst, double _r4, double _t6, double _r5, double _t5, double _r6, double _t3, double _r7, double _t4) {
        _dst.m03 = java.lang.Math.fma(_r4, _t6, -_r5 * _t5) + java.lang.Math.fma(_r6, _t3, -(_r7 * _t4));
        _dst.m13 = java.lang.Math.fma(_r4, _t4, -(_r6 * _t5)) + java.lang.Math.fma(_r7, _t6, -_r5 * _t3);
        _dst.m23 = java.lang.Math.fma(_r7, _t5, -(_r4 * _t3)) + java.lang.Math.fma(_r6, _t6, -_r5 * _t4);
        _dst.m33 = 1.0;
    }

    /** Private column 3 of {@code toMatrix}: computes and stores it; reached only through it. */
    private void toMatrix_s20bb8ca5_c3_mulAdd(Double4x4Impl _dst, double _r4, double _t6, double _r5, double _t5, double _r6, double _t3, double _r7, double _t4) {
        _dst.m03 = _r4 * _t6 - _r5 * _t5 + (_r6 * _t3 - _r7 * _t4);
        _dst.m13 = _r4 * _t4 - _r6 * _t5 + (_r7 * _t6 - _r5 * _t3);
        _dst.m23 = _r7 * _t5 - _r4 * _t3 + (_r6 * _t6 - _r5 * _t4);
        _dst.m33 = 1.0;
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
        if (!org.joml2.internal.FmaSwitch.ON) return toMatrix_mulAdd(dest);
        Double4x4Impl d = (Double4x4Impl) dest;
        double _r0 = this.rY;
        double _r1 = this.rX;
        double _r2 = this.rZ;
        double _r3 = this.rW;
        double _r4 = this.dX;
        double _r5 = this.dW;
        double _r6 = this.dZ;
        double _r7 = this.dY;
        double _t0 = -_r0;
        double _t2 = -_r1;
        double _t3 = _r0 + _r0;
        double _t4 = _r2 + _r2;
        double _t5 = _r1 + _r1;
        double _t7 = _r3 * _t4;
        double _t8 = _r3 * _t3;
        double _t9 = _r3 * _t5;
        double _t10 = java.lang.Math.fma(-_r2, _t4, 1.0);
        toMatrix_s20bb8ca5_c0_fma(d, _t0, _t3, _t10, _r0, _t5, _t7, _r2, _t8);
        toMatrix_s20bb8ca5_c1_fma(d, _r0, _t5, _t7, _t2, _t10, _r2, _t3, _t9);
        toMatrix_s20bb8ca5_c2_fma(d, _r2, _t5, _t8, _t3, _t9, _t2, _t0);
        toMatrix_s20bb8ca5_c3_fma(d, _r4, _r3 + _r3, _r5, _t5, _r6, _t3, _r7, _t4);
        d.properties = Joml.BIT_RIGID;
        return d;
    }

    /** {@code toMatrix} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double4x4 toMatrix_mulAdd(@Mutated Double4x4 dest) {
        Double4x4Impl d = (Double4x4Impl) dest;
        double _r0 = this.rY;
        double _r1 = this.rX;
        double _r2 = this.rZ;
        double _r3 = this.rW;
        double _r4 = this.dX;
        double _r5 = this.dW;
        double _r6 = this.dZ;
        double _r7 = this.dY;
        double _t0 = -_r0;
        double _t2 = -_r1;
        double _t3 = _r0 + _r0;
        double _t4 = _r2 + _r2;
        double _t5 = _r1 + _r1;
        double _t7 = _r3 * _t4;
        double _t8 = _r3 * _t3;
        double _t9 = _r3 * _t5;
        double _t10 = 1.0 - _r2 * _t4;
        d.m00 = _t0 * _t3 + _t10;
        d.m10 = _r0 * _t5 + _t7;
        d.m20 = _r2 * _t5 - _t8;
        d.m30 = 0.0;
        d.m01 = _r0 * _t5 - _t7;
        d.m11 = _t2 * _t5 + _t10;
        d.m21 = _r2 * _t3 + _t9;
        d.m31 = 0.0;
        d.m02 = _r2 * _t5 + _t8;
        d.m12 = _r2 * _t3 - _t9;
        d.m22 = _t2 * _t5 + (_t0 * _t3 + 1.0);
        d.m32 = 0.0;
        toMatrix_s20bb8ca5_c3_mulAdd(d, _r4, _r3 + _r3, _r5, _t5, _r6, _t3, _r7, _t4);
        d.properties = Joml.BIT_RIGID;
        return d;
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
        Double3x3Impl d = (Double3x3Impl) dest;
        double _t0 = -this.rY;
        double _t2 = -this.rX;
        double _t3 = this.rY + this.rY;
        double _t4 = this.rZ + this.rZ;
        double _t5 = this.rX + this.rX;
        double _t6 = this.rW * _t4;
        double _t7 = this.rW * _t3;
        double _t8 = this.rW * _t5;
        double _t9 = java.lang.Math.fma(-this.rZ, _t4, 1.0);
        d.m00 = java.lang.Math.fma(_t0, _t3, _t9);
        d.m10 = java.lang.Math.fma(this.rY, _t5, _t6);
        d.m20 = java.lang.Math.fma(this.rZ, _t5, -_t7);
        d.m01 = java.lang.Math.fma(this.rY, _t5, -_t6);
        d.m11 = java.lang.Math.fma(_t2, _t5, _t9);
        d.m21 = java.lang.Math.fma(this.rZ, _t3, _t8);
        d.m02 = java.lang.Math.fma(this.rZ, _t5, _t7);
        d.m12 = java.lang.Math.fma(this.rZ, _t3, -_t8);
        d.m22 = java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0));
        d.properties = 0;
        return d;
    }

    /** {@code toMatrix3x3} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3x3 toMatrix3x3_mulAdd(@Mutated Double3x3 dest) {
        Double3x3Impl d = (Double3x3Impl) dest;
        double _t0 = -this.rY;
        double _t2 = -this.rX;
        double _t3 = this.rY + this.rY;
        double _t4 = this.rZ + this.rZ;
        double _t5 = this.rX + this.rX;
        double _t6 = this.rW * _t4;
        double _t7 = this.rW * _t3;
        double _t8 = this.rW * _t5;
        double _t9 = 1.0 - this.rZ * _t4;
        d.m00 = _t0 * _t3 + _t9;
        d.m10 = this.rY * _t5 + _t6;
        d.m20 = this.rZ * _t5 - _t7;
        d.m01 = this.rY * _t5 - _t6;
        d.m11 = _t2 * _t5 + _t9;
        d.m21 = this.rZ * _t3 + _t8;
        d.m02 = this.rZ * _t5 + _t7;
        d.m12 = this.rZ * _t3 - _t8;
        d.m22 = _t2 * _t5 + (_t0 * _t3 + 1.0);
        d.properties = 0;
        return d;
    }

    /** Private column 0 of {@code toMatrix3x4}: computes and stores it; reached only through it. */
    private void toMatrix3x4_s38da5fc6_c0_fma(Double3x4Impl _dst, double _t0, double _t3, double _t10, double _r0, double _t5, double _t7, double _r2, double _t8) {
        _dst.m00 = java.lang.Math.fma(_t0, _t3, _t10);
        _dst.m10 = java.lang.Math.fma(_r0, _t5, _t7);
        _dst.m20 = java.lang.Math.fma(_r2, _t5, -_t8);
    }

    /** Private column 1 of {@code toMatrix3x4}: computes and stores it; reached only through it. */
    private void toMatrix3x4_s38da5fc6_c1_fma(Double3x4Impl _dst, double _r0, double _t5, double _t7, double _t2, double _t10, double _r2, double _t3, double _t9) {
        _dst.m01 = java.lang.Math.fma(_r0, _t5, -_t7);
        _dst.m11 = java.lang.Math.fma(_t2, _t5, _t10);
        _dst.m21 = java.lang.Math.fma(_r2, _t3, _t9);
    }

    /** Private column 2 of {@code toMatrix3x4}: computes and stores it; reached only through it. */
    private void toMatrix3x4_s38da5fc6_c2_fma(Double3x4Impl _dst, double _r2, double _t5, double _t8, double _t3, double _t9, double _t2, double _t0) {
        _dst.m02 = java.lang.Math.fma(_r2, _t5, _t8);
        _dst.m12 = java.lang.Math.fma(_r2, _t3, -_t9);
        _dst.m22 = java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0));
    }

    /** Private column 3 of {@code toMatrix3x4}: computes and stores it; reached only through it. */
    private void toMatrix3x4_s38da5fc6_c3_fma(Double3x4Impl _dst, double _r4, double _t6, double _r5, double _t5, double _r6, double _t3, double _r7, double _t4) {
        _dst.m03 = java.lang.Math.fma(_r4, _t6, -_r5 * _t5) + java.lang.Math.fma(_r6, _t3, -(_r7 * _t4));
        _dst.m13 = java.lang.Math.fma(_r4, _t4, -(_r6 * _t5)) + java.lang.Math.fma(_r7, _t6, -_r5 * _t3);
        _dst.m23 = java.lang.Math.fma(_r7, _t5, -(_r4 * _t3)) + java.lang.Math.fma(_r6, _t6, -_r5 * _t4);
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
        Double3x4Impl d = (Double3x4Impl) dest;
        double _r0 = this.rY;
        double _r1 = this.rX;
        double _r2 = this.rZ;
        double _r3 = this.rW;
        double _r4 = this.dX;
        double _r5 = this.dW;
        double _r6 = this.dZ;
        double _r7 = this.dY;
        double _t0 = -_r0;
        double _t2 = -_r1;
        double _t3 = _r0 + _r0;
        double _t4 = _r2 + _r2;
        double _t5 = _r1 + _r1;
        double _t7 = _r3 * _t4;
        double _t8 = _r3 * _t3;
        double _t9 = _r3 * _t5;
        double _t10 = java.lang.Math.fma(-_r2, _t4, 1.0);
        toMatrix3x4_s38da5fc6_c0_fma(d, _t0, _t3, _t10, _r0, _t5, _t7, _r2, _t8);
        toMatrix3x4_s38da5fc6_c1_fma(d, _r0, _t5, _t7, _t2, _t10, _r2, _t3, _t9);
        toMatrix3x4_s38da5fc6_c2_fma(d, _r2, _t5, _t8, _t3, _t9, _t2, _t0);
        toMatrix3x4_s38da5fc6_c3_fma(d, _r4, _r3 + _r3, _r5, _t5, _r6, _t3, _r7, _t4);
        d.properties = Joml.BIT_RIGID;
        return d;
    }

    /** {@code toMatrix3x4} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3x4 toMatrix3x4_mulAdd(@Mutated Double3x4 dest) {
        Double3x4Impl d = (Double3x4Impl) dest;
        double _r0 = this.rY;
        double _r1 = this.rX;
        double _r2 = this.rZ;
        double _r3 = this.rW;
        double _r4 = this.dX;
        double _r5 = this.dW;
        double _r6 = this.dZ;
        double _r7 = this.dY;
        double _t0 = -_r0;
        double _t2 = -_r1;
        double _t3 = _r0 + _r0;
        double _t4 = _r2 + _r2;
        double _t5 = _r1 + _r1;
        double _t7 = _r3 * _t4;
        double _t8 = _r3 * _t3;
        double _t9 = _r3 * _t5;
        double _t10 = 1.0 - _r2 * _t4;
        d.m00 = _t0 * _t3 + _t10;
        d.m10 = _r0 * _t5 + _t7;
        d.m20 = _r2 * _t5 - _t8;
        d.m01 = _r0 * _t5 - _t7;
        d.m11 = _t2 * _t5 + _t10;
        d.m21 = _r2 * _t3 + _t9;
        d.m02 = _r2 * _t5 + _t8;
        d.m12 = _r2 * _t3 - _t9;
        d.m22 = _t2 * _t5 + (_t0 * _t3 + 1.0);
        {
            double _t6 = _r3 + _r3;
            d.m03 = _r4 * _t6 - _r5 * _t5 + (_r6 * _t3 - _r7 * _t4);
            d.m13 = _r4 * _t4 - _r6 * _t5 + (_r7 * _t6 - _r5 * _t3);
            d.m23 = _r7 * _t5 - _r4 * _t3 + (_r6 * _t6 - _r5 * _t4);
        }
        d.properties = Joml.BIT_RIGID;
        return d;
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_lh_fma(Double3R dir, Double3R up, @Mutated DoubleDualQuat dest) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        double dirX = dirImpl.x;
        double dirY = dirImpl.y;
        double dirZ = dirImpl.z;
        double upX = upImpl.x;
        double upY = upImpl.y;
        double upZ = upImpl.z;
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
        return lookAlong_lh_sdfd26858_1_fma(dirX, dirY, dirZ, upX, upY, upZ, dest, (DoubleDualQuatImpl) dest, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t30, _t31, _t32, java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30)));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_lh_mulAdd(Double3R dir, Double3R up, @Mutated DoubleDualQuat dest) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        double dirX = dirImpl.x;
        double dirY = dirImpl.y;
        double dirZ = dirImpl.z;
        double upX = upImpl.x;
        double upY = upImpl.y;
        double upZ = upImpl.z;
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
        return lookAlong_lh_sdfd26858_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dest, (DoubleDualQuatImpl) dest, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t30, _t31, _t32, _t31 * _t31 + (_t32 * _t32 + _t30 * _t30));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat lookAlong_lh_fma(Double3R dir, Double3R up) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        return lookAlong_lh_fma(dirImpl.x, dirImpl.y, dirImpl.z, upImpl.x, upImpl.y, upImpl.z);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat lookAlong_lh_mulAdd(Double3R dir, Double3R up) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        return lookAlong_lh_mulAdd(dirImpl.x, dirImpl.y, dirImpl.z, upImpl.x, upImpl.y, upImpl.z);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_lh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, @Mutated DoubleDualQuat dest) {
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
        return lookAlong_lh_sdfd26858_1_fma(dirX, dirY, dirZ, upX, upY, upZ, dest, (DoubleDualQuatImpl) dest, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t30, _t31, _t32, java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30)));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_lh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, @Mutated DoubleDualQuat dest) {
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
        return lookAlong_lh_sdfd26858_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dest, (DoubleDualQuatImpl) dest, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t30, _t31, _t32, _t31 * _t31 + (_t32 * _t32 + _t30 * _t30));
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_sdfd26858_1_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, DoubleDualQuat dest, DoubleDualQuatImpl d, double _t1, double _t7, double _t12, double _t13, double _t14, double _t15, double _t30, double _t31, double _t32, double _t35) {
        if (!(_t35 > java.lang.Math.fma(java.lang.Math.fma(_t7, _t7, _t35), 1.0097419586828951E-28, 2.2250738585072014E-308) && _t35 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, dest);
        double _t39 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t40 = _t30 * _t39;
        double _t41 = _t31 * _t39;
        double _t42 = _t32 * _t39;
        double _t43 = java.lang.Math.fma(-_t30, _t39, 1.0);
        double _t58 = java.lang.Math.fma(_t14, _t42, -(_t15 * _t40));
        double _t59 = java.lang.Math.fma(_t15, _t41, -(_t13 * _t42));
        return lookAlong_lh_sdfd26858_2_fma(dirZ, d, _t1, _t12, _t13, _t14, _t30, _t39, _t40, _t41, _t43, java.lang.Math.fma(dirX, _t12, _t41), java.lang.Math.fma(_t31, _t39, -_t14), java.lang.Math.fma(_t13, _t40, -(_t14 * _t41)), java.lang.Math.fma(dirY, _t12, _t58), java.lang.Math.fma(dirY, _t12, -_t58), java.lang.Math.fma(_t32, _t39, _t59), java.lang.Math.fma(-_t32, _t39, _t59), java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(dirZ, _t12, 1.0)))), java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(_t1, _t12, 1.0)))), java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, _t43))));
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_sdfd26858_1_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, DoubleDualQuat dest, DoubleDualQuatImpl d, double _t1, double _t7, double _t12, double _t13, double _t14, double _t15, double _t30, double _t31, double _t32, double _t35) {
        if (!(_t35 > (_t7 * _t7 + _t35) * 1.0097419586828951E-28 + 2.2250738585072014E-308 && _t35 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dest);
        double _t39 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t40 = _t30 * _t39;
        double _t41 = _t31 * _t39;
        double _t42 = _t32 * _t39;
        double _t43 = 1.0 - _t30 * _t39;
        double _t58 = _t14 * _t42 - _t15 * _t40;
        double _t59 = _t15 * _t41 - _t13 * _t42;
        return lookAlong_lh_sdfd26858_2_mulAdd(dirZ, d, _t1, _t12, _t13, _t14, _t30, _t39, _t40, _t41, _t43, dirX * _t12 + _t41, _t31 * _t39 - _t14, _t13 * _t40 - _t14 * _t41, dirY * _t12 + _t58, dirY * _t12 - _t58, _t32 * _t39 + _t59, _t59 - _t32 * _t39, _t13 * _t40 + (_t30 * _t39 + (dirZ * _t12 + 1.0) - _t14 * _t41), _t30 * _t39 + (_t14 * _t41 + (_t1 * _t12 + 1.0) - _t13 * _t40), dirZ * _t12 + (_t14 * _t41 + _t43 - _t13 * _t40));
    }

    /** Piece 3 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_sdfd26858_2_fma(double dirZ, DoubleDualQuatImpl d, double _t1, double _t12, double _t13, double _t14, double _t30, double _t39, double _t40, double _t41, double _t43, double _t44, double _t48, double _t56, double _t61, double _t63, double _t66, double _t67, double _t70, double _t72, double _t73) {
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
        return lookAlong_lh_sdfd26858_3_fma(d, _t118, _t119, _t120, _t121, this.rX, this.rY, this.rZ, this.dX, this.dY, this.dZ);
    }

    /** Piece 3 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_sdfd26858_2_mulAdd(double dirZ, DoubleDualQuatImpl d, double _t1, double _t12, double _t13, double _t14, double _t30, double _t39, double _t40, double _t41, double _t43, double _t44, double _t48, double _t56, double _t61, double _t63, double _t66, double _t67, double _t70, double _t72, double _t73) {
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
        return lookAlong_lh_sdfd26858_3_mulAdd(d, _t118, _t119, _t120, _t121, this.rX, this.rY, this.rZ, this.dX, this.dY, this.dZ);
    }

    /**
     * Piece 4 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_lh_sdfd26858_3_fma(DoubleDualQuatImpl d, double _t118, double _t119, double _t120, double _t121, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5) {
        d.rX = java.lang.Math.fma(_rd0, _t121, this.rW * _t118) + java.lang.Math.fma(_rd1, _t119, -(_rd2 * _t120));
        d.rY = java.lang.Math.fma(_rd1, _t121, _rd2 * _t118) + java.lang.Math.fma(this.rW, _t120, -_rd0 * _t119);
        d.rZ = java.lang.Math.fma(_rd0, _t120, this.rW * _t119) + java.lang.Math.fma(_rd2, _t121, -(_rd1 * _t118));
        d.rW = java.lang.Math.fma(this.rW, _t121, -_rd0 * _t118) - java.lang.Math.fma(_rd1, _t120, _rd2 * _t119);
        d.dX = java.lang.Math.fma(_rd3, _t121, this.dW * _t118) + java.lang.Math.fma(_rd4, _t119, -(_rd5 * _t120));
        d.dY = java.lang.Math.fma(_rd4, _t121, _rd5 * _t118) + java.lang.Math.fma(this.dW, _t120, -_rd3 * _t119);
        d.dZ = java.lang.Math.fma(_rd3, _t120, this.dW * _t119) + java.lang.Math.fma(_rd5, _t121, -(_rd4 * _t118));
        d.dW = java.lang.Math.fma(this.dW, _t121, -_rd3 * _t118) - java.lang.Math.fma(_rd4, _t120, _rd5 * _t119);
        return d;
    }

    /**
     * Piece 4 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_lh_sdfd26858_3_mulAdd(DoubleDualQuatImpl d, double _t118, double _t119, double _t120, double _t121, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5) {
        d.rX = _rd0 * _t121 + this.rW * _t118 + (_rd1 * _t119 - _rd2 * _t120);
        d.rY = _rd1 * _t121 + _rd2 * _t118 + (this.rW * _t120 - _rd0 * _t119);
        d.rZ = _rd0 * _t120 + this.rW * _t119 + (_rd2 * _t121 - _rd1 * _t118);
        d.rW = this.rW * _t121 - _rd0 * _t118 - (_rd1 * _t120 + _rd2 * _t119);
        d.dX = _rd3 * _t121 + this.dW * _t118 + (_rd4 * _t119 - _rd5 * _t120);
        d.dY = _rd4 * _t121 + _rd5 * _t118 + (this.dW * _t120 - _rd3 * _t119);
        d.dZ = _rd3 * _t120 + this.dW * _t119 + (_rd5 * _t121 - _rd4 * _t118);
        d.dW = this.dW * _t121 - _rd3 * _t118 - (_rd4 * _t120 + _rd5 * _t119);
        return d;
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
        return lookAlong_lh_degenerate_s70dff771_1_fma((DoubleDualQuatImpl) dest, _t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(-_t24, _t18, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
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
        return lookAlong_lh_degenerate_s70dff771_1_mulAdd((DoubleDualQuatImpl) dest, _t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, 1.0 - _t24 * _t18, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    /** Piece 2 of {@code lookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_degenerate_s70dff771_1_fma(DoubleDualQuatImpl d, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return lookAlong_lh_degenerate_s70dff771_2_fma(d, _t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), java.lang.Math.fma(_t54, _t28, -(_t53 * _t27)), java.lang.Math.fma(_t53, _t26, -(_t56 * _t28)), java.lang.Math.fma(_t22, _t24, _t73), java.lang.Math.fma(_t22, _t24, -_t73), java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(_t24, _t18, 1.0)))), java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t54, _t28, java.lang.Math.fma(_t53, _t27, _t32))));
    }

    /** Piece 2 of {@code lookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_degenerate_s70dff771_1_mulAdd(DoubleDualQuatImpl d, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return lookAlong_lh_degenerate_s70dff771_2_mulAdd(d, _t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t54 * _t28 - _t53 * _t27, _t53 * _t26 - _t56 * _t28, _t22 * _t24 + _t73, _t22 * _t24 - _t73, _t54 * _t28 + (_t52 * _t49 + (_t24 * _t18 + 1.0) - _t53 * _t27), _t52 * _t49 + (_t53 * _t27 + _t32 - _t54 * _t28));
    }

    /**
     * Piece 3 of {@code lookAlong_lh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_lh_degenerate_s70dff771_2_fma(DoubleDualQuatImpl d, double _t18, double _t24, double _t27, double _t28, double _t32, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t76, double _t77, double _t81, double _t83) {
        double _t84 = java.lang.Math.fma(_t24, _t18, java.lang.Math.fma(-_t54, _t28, java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t52, -_t49, 1.0))));
        double _t87 = java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t52, -_t49, _t32)));
        return lookAlong_lh_degenerate_s70dff771_3_fma(d, _t18, _t24, _t28, _t49, _t52, _t54, _t57, _t59, _t69, _t76, _t77, _t81, _t83, _t84, 0.5 / java.lang.Math.sqrt(_t81), 0.5 / java.lang.Math.sqrt(_t83), _t87, 0.5 / java.lang.Math.sqrt(_t84), 0.5 / java.lang.Math.sqrt(_t87), java.lang.Math.fma(_t52, _t50, _t72), java.lang.Math.fma(-_t52, _t50, _t72));
    }

    /**
     * Piece 3 of {@code lookAlong_lh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_lh_degenerate_s70dff771_2_mulAdd(DoubleDualQuatImpl d, double _t18, double _t24, double _t27, double _t28, double _t32, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t76, double _t77, double _t81, double _t83) {
        double _t84 = _t24 * _t18 + (_t53 * _t27 + (1.0 - _t52 * _t49) - _t54 * _t28);
        double _t87 = _t54 * _t28 + (_t32 - _t52 * _t49 - _t53 * _t27);
        return lookAlong_lh_degenerate_s70dff771_3_mulAdd(d, _t18, _t24, _t28, _t49, _t52, _t54, _t57, _t59, _t69, _t76, _t77, _t81, _t83, _t84, 0.5 / java.lang.Math.sqrt(_t81), 0.5 / java.lang.Math.sqrt(_t83), _t87, 0.5 / java.lang.Math.sqrt(_t84), 0.5 / java.lang.Math.sqrt(_t87), _t52 * _t50 + _t72, _t72 - _t52 * _t50);
    }

    /**
     * Piece 4 of {@code lookAlong_lh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_lh_degenerate_s70dff771_3_fma(DoubleDualQuatImpl d, double _t18, double _t24, double _t28, double _t49, double _t52, double _t54, double _t57, double _t59, double _t69, double _t76, double _t77, double _t81, double _t83, double _t84, double _sp0, double _sp3, double _t87, double _sp2, double _sp1, double _t97, double _t98) {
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
        double _rd0 = this.rX;
        double _rd1 = this.rY;
        double _rd2 = this.rZ;
        double _rd3 = this.dX;
        double _rd4 = this.dY;
        double _rd5 = this.dZ;
        d.rX = java.lang.Math.fma(_rd0, _t134, this.rW * _t131) + java.lang.Math.fma(_rd1, _t132, -(_rd2 * _t133));
        d.rY = java.lang.Math.fma(_rd1, _t134, _rd2 * _t131) + java.lang.Math.fma(this.rW, _t133, -_rd0 * _t132);
        return lookAlong_lh_degenerate_s70dff771_4_fma(d, _t131, _t132, _t133, _t134, _rd0, _rd1, _rd2, _rd3, _rd4, _rd5);
    }

    /**
     * Piece 4 of {@code lookAlong_lh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_lh_degenerate_s70dff771_3_mulAdd(DoubleDualQuatImpl d, double _t18, double _t24, double _t28, double _t49, double _t52, double _t54, double _t57, double _t59, double _t69, double _t76, double _t77, double _t81, double _t83, double _t84, double _sp0, double _sp3, double _t87, double _sp2, double _sp1, double _t97, double _t98) {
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
        double _rd0 = this.rX;
        double _rd1 = this.rY;
        double _rd2 = this.rZ;
        double _rd3 = this.dX;
        double _rd4 = this.dY;
        double _rd5 = this.dZ;
        d.rX = _rd0 * _t134 + this.rW * _t131 + (_rd1 * _t132 - _rd2 * _t133);
        d.rY = _rd1 * _t134 + _rd2 * _t131 + (this.rW * _t133 - _rd0 * _t132);
        return lookAlong_lh_degenerate_s70dff771_4_mulAdd(d, _t131, _t132, _t133, _t134, _rd0, _rd1, _rd2, _rd3, _rd4, _rd5);
    }

    /**
     * Piece 5 of {@code lookAlong_lh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_lh_degenerate_s70dff771_4_fma(DoubleDualQuatImpl d, double _t131, double _t132, double _t133, double _t134, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5) {
        d.rZ = java.lang.Math.fma(_rd0, _t133, this.rW * _t132) + java.lang.Math.fma(_rd2, _t134, -(_rd1 * _t131));
        d.rW = java.lang.Math.fma(this.rW, _t134, -_rd0 * _t131) - java.lang.Math.fma(_rd1, _t133, _rd2 * _t132);
        d.dX = java.lang.Math.fma(_rd3, _t134, this.dW * _t131) + java.lang.Math.fma(_rd4, _t132, -(_rd5 * _t133));
        d.dY = java.lang.Math.fma(_rd4, _t134, _rd5 * _t131) + java.lang.Math.fma(this.dW, _t133, -_rd3 * _t132);
        d.dZ = java.lang.Math.fma(_rd3, _t133, this.dW * _t132) + java.lang.Math.fma(_rd5, _t134, -(_rd4 * _t131));
        d.dW = java.lang.Math.fma(this.dW, _t134, -_rd3 * _t131) - java.lang.Math.fma(_rd4, _t133, _rd5 * _t132);
        return d;
    }

    /**
     * Piece 5 of {@code lookAlong_lh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_lh_degenerate_s70dff771_4_mulAdd(DoubleDualQuatImpl d, double _t131, double _t132, double _t133, double _t134, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5) {
        d.rZ = _rd0 * _t133 + this.rW * _t132 + (_rd2 * _t134 - _rd1 * _t131);
        d.rW = this.rW * _t134 - _rd0 * _t131 - (_rd1 * _t133 + _rd2 * _t132);
        d.dX = _rd3 * _t134 + this.dW * _t131 + (_rd4 * _t132 - _rd5 * _t133);
        d.dY = _rd4 * _t134 + _rd5 * _t131 + (this.dW * _t133 - _rd3 * _t132);
        d.dZ = _rd3 * _t133 + this.dW * _t132 + (_rd5 * _t134 - _rd4 * _t131);
        d.dW = this.dW * _t134 - _rd3 * _t131 - (_rd4 * _t133 + _rd5 * _t132);
        return d;
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_rh_fma(Double3R dir, Double3R up, @Mutated DoubleDualQuat dest) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        double dirX = dirImpl.x;
        double dirY = dirImpl.y;
        double dirZ = dirImpl.z;
        double upX = upImpl.x;
        double upY = upImpl.y;
        double upZ = upImpl.z;
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, dest);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t31 = java.lang.Math.fma(dirY, _t22, -(dirZ * _t23));
        double _t32 = java.lang.Math.fma(dirX, _t23, -(dirY * _t24));
        double _t33 = java.lang.Math.fma(dirZ, _t24, -dirX * _t22);
        return lookAlong_rh_sddf1a146_1_fma(dirX, dirY, dirZ, upX, upY, upZ, dest, (DoubleDualQuatImpl) dest, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0), _t31, _t32, _t33, java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33)));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_rh_mulAdd(Double3R dir, Double3R up, @Mutated DoubleDualQuat dest) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        double dirX = dirImpl.x;
        double dirY = dirImpl.y;
        double dirZ = dirImpl.z;
        double upX = upImpl.x;
        double upY = upImpl.y;
        double upZ = upImpl.z;
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dest);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upY - dirY * _sp0;
        double _t24 = upX - dirX * _sp0;
        double _t31 = dirY * _t22 - dirZ * _t23;
        double _t32 = dirX * _t23 - dirY * _t24;
        double _t33 = dirZ * _t24 - dirX * _t22;
        return lookAlong_rh_sddf1a146_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dest, (DoubleDualQuatImpl) dest, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0, _t31, _t32, _t33, _t32 * _t32 + (_t31 * _t31 + _t33 * _t33));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat lookAlong_rh_fma(Double3R dir, Double3R up) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        return lookAlong_rh_fma(dirImpl.x, dirImpl.y, dirImpl.z, upImpl.x, upImpl.y, upImpl.z);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat lookAlong_rh_mulAdd(Double3R dir, Double3R up) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        return lookAlong_rh_mulAdd(dirImpl.x, dirImpl.y, dirImpl.z, upImpl.x, upImpl.y, upImpl.z);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_rh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, @Mutated DoubleDualQuat dest) {
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, dest);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t31 = java.lang.Math.fma(dirY, _t22, -(dirZ * _t23));
        double _t32 = java.lang.Math.fma(dirX, _t23, -(dirY * _t24));
        double _t33 = java.lang.Math.fma(dirZ, _t24, -dirX * _t22);
        return lookAlong_rh_sddf1a146_1_fma(dirX, dirY, dirZ, upX, upY, upZ, dest, (DoubleDualQuatImpl) dest, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0), _t31, _t32, _t33, java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33)));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_rh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, @Mutated DoubleDualQuat dest) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dest);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upY - dirY * _sp0;
        double _t24 = upX - dirX * _sp0;
        double _t31 = dirY * _t22 - dirZ * _t23;
        double _t32 = dirX * _t23 - dirY * _t24;
        double _t33 = dirZ * _t24 - dirX * _t22;
        return lookAlong_rh_sddf1a146_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dest, (DoubleDualQuatImpl) dest, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0, _t31, _t32, _t33, _t32 * _t32 + (_t31 * _t31 + _t33 * _t33));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_rh_sddf1a146_1_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, DoubleDualQuat dest, DoubleDualQuatImpl d, double _t0, double _t8, double _t13, double _t14, double _t15, double _t16, double _t17, double _t31, double _t32, double _t33, double _t36) {
        if (!(_t36 > java.lang.Math.fma(java.lang.Math.fma(_t8, _t8, _t36), 1.0097419586828951E-28, 2.2250738585072014E-308) && _t36 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, dest);
        double _t40 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t41 = _t32 * _t40;
        double _t42 = _t31 * _t40;
        double _t43 = _t33 * _t40;
        double _t58 = java.lang.Math.fma(_t16, _t42, -_t14 * _t43);
        double _t59 = java.lang.Math.fma(_t15, _t43, -_t16 * _t41);
        double _t71 = java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, _t17)));
        double _t74 = java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(-_t31, _t40, _t17)));
        return lookAlong_rh_sddf1a146_2_fma(d, _t0, _t13, _t14, _t15, _t31, _t40, _t41, _t42, java.lang.Math.fma(dirX, _t13, _t41), java.lang.Math.fma(_t32, _t40, -_t14), java.lang.Math.fma(_t14, _t41, -_t15 * _t42), java.lang.Math.fma(-dirY, _t13, _t58), -_t16 - _t58, java.lang.Math.fma(_t33, _t40, _t59), java.lang.Math.fma(-_t33, _t40, _t59), _t71, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t0, _t13, 1.0)))), 0.5 / java.lang.Math.sqrt(_t71), _t74, 0.5 / java.lang.Math.sqrt(_t74));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_rh_sddf1a146_1_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, DoubleDualQuat dest, DoubleDualQuatImpl d, double _t0, double _t8, double _t13, double _t14, double _t15, double _t16, double _t17, double _t31, double _t32, double _t33, double _t36) {
        if (!(_t36 > (_t8 * _t8 + _t36) * 1.0097419586828951E-28 + 2.2250738585072014E-308 && _t36 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dest);
        double _t40 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t41 = _t32 * _t40;
        double _t42 = _t31 * _t40;
        double _t43 = _t33 * _t40;
        double _t58 = _t16 * _t42 - _t14 * _t43;
        double _t59 = _t15 * _t43 - _t16 * _t41;
        double _t71 = _t31 * _t40 + (_t15 * _t42 + _t17 - _t14 * _t41);
        double _t74 = _t14 * _t41 + (_t17 - _t31 * _t40 - _t15 * _t42);
        return lookAlong_rh_sddf1a146_2_mulAdd(d, _t0, _t13, _t14, _t15, _t31, _t40, _t41, _t42, dirX * _t13 + _t41, _t32 * _t40 - _t14, _t14 * _t41 - _t15 * _t42, _t58 - dirY * _t13, -_t16 - _t58, _t33 * _t40 + _t59, _t59 - _t33 * _t40, _t71, _t14 * _t41 + (_t31 * _t40 + (_t0 * _t13 + 1.0) - _t15 * _t42), 0.5 / java.lang.Math.sqrt(_t71), _t74, 0.5 / java.lang.Math.sqrt(_t74));
    }

    /**
     * Piece 3 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_rh_sddf1a146_2_fma(DoubleDualQuatImpl d, double _t0, double _t13, double _t14, double _t15, double _t31, double _t40, double _t41, double _t42, double _t45, double _t49, double _t57, double _t63, double _t65, double _t67, double _t68, double _t71, double _t72, double _sp2, double _t74, double _sp4) {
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
        return lookAlong_rh_sddf1a146_3_fma(d, _t119, _t120, _t121, _t122, this.rX, this.rY, this.rZ, this.dX, this.dY, this.dZ);
    }

    /**
     * Piece 3 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_rh_sddf1a146_2_mulAdd(DoubleDualQuatImpl d, double _t0, double _t13, double _t14, double _t15, double _t31, double _t40, double _t41, double _t42, double _t45, double _t49, double _t57, double _t63, double _t65, double _t67, double _t68, double _t71, double _t72, double _sp2, double _t74, double _sp4) {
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
        return lookAlong_rh_sddf1a146_3_mulAdd(d, _t119, _t120, _t121, _t122, this.rX, this.rY, this.rZ, this.dX, this.dY, this.dZ);
    }

    /**
     * Piece 4 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_rh_sddf1a146_3_fma(DoubleDualQuatImpl d, double _t119, double _t120, double _t121, double _t122, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5) {
        d.rX = java.lang.Math.fma(_rd0, _t120, this.rW * _t121) + java.lang.Math.fma(_rd1, _t122, -(_rd2 * _t119));
        d.rY = java.lang.Math.fma(_rd1, _t120, _rd2 * _t121) + java.lang.Math.fma(this.rW, _t119, -_rd0 * _t122);
        d.rZ = java.lang.Math.fma(_rd0, _t119, this.rW * _t122) + java.lang.Math.fma(_rd2, _t120, -(_rd1 * _t121));
        d.rW = java.lang.Math.fma(this.rW, _t120, -_rd0 * _t121) - java.lang.Math.fma(_rd1, _t119, _rd2 * _t122);
        d.dX = java.lang.Math.fma(_rd3, _t120, this.dW * _t121) + java.lang.Math.fma(_rd4, _t122, -(_rd5 * _t119));
        d.dY = java.lang.Math.fma(_rd4, _t120, _rd5 * _t121) + java.lang.Math.fma(this.dW, _t119, -_rd3 * _t122);
        d.dZ = java.lang.Math.fma(_rd3, _t119, this.dW * _t122) + java.lang.Math.fma(_rd5, _t120, -(_rd4 * _t121));
        d.dW = java.lang.Math.fma(this.dW, _t120, -_rd3 * _t121) - java.lang.Math.fma(_rd4, _t119, _rd5 * _t122);
        return d;
    }

    /**
     * Piece 4 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_rh_sddf1a146_3_mulAdd(DoubleDualQuatImpl d, double _t119, double _t120, double _t121, double _t122, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5) {
        d.rX = _rd0 * _t120 + this.rW * _t121 + (_rd1 * _t122 - _rd2 * _t119);
        d.rY = _rd1 * _t120 + _rd2 * _t121 + (this.rW * _t119 - _rd0 * _t122);
        d.rZ = _rd0 * _t119 + this.rW * _t122 + (_rd2 * _t120 - _rd1 * _t121);
        d.rW = this.rW * _t120 - _rd0 * _t121 - (_rd1 * _t119 + _rd2 * _t122);
        d.dX = _rd3 * _t120 + this.dW * _t121 + (_rd4 * _t122 - _rd5 * _t119);
        d.dY = _rd4 * _t120 + _rd5 * _t121 + (this.dW * _t119 - _rd3 * _t122);
        d.dZ = _rd3 * _t119 + this.dW * _t122 + (_rd5 * _t120 - _rd4 * _t121);
        d.dW = this.dW * _t120 - _rd3 * _t121 - (_rd4 * _t119 + _rd5 * _t122);
        return d;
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
        return lookAlong_rh_degenerate_s73d0647b_1_fma((DoubleDualQuatImpl) dest, _t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(_t18, _t24, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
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
        return lookAlong_rh_degenerate_s73d0647b_1_mulAdd((DoubleDualQuatImpl) dest, _t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, _t18 * _t24 + 1.0, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    /** Piece 2 of {@code lookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_rh_degenerate_s73d0647b_1_fma(DoubleDualQuatImpl d, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return lookAlong_rh_degenerate_s73d0647b_2_fma(d, _t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), java.lang.Math.fma(_t53, _t27, _t54 * -_t28), java.lang.Math.fma(_t56, _t28, _t53 * -_t26), java.lang.Math.fma(_t20, -_t24, _t73), -_t26 - _t73, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t54, _t28, _t31))), java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t54, -_t28, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t18, _t24, 1.0)))));
    }

    /** Piece 2 of {@code lookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_rh_degenerate_s73d0647b_1_mulAdd(DoubleDualQuatImpl d, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return lookAlong_rh_degenerate_s73d0647b_2_mulAdd(d, _t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t53 * _t27 - _t54 * _t28, _t56 * _t28 - _t53 * _t26, _t73 - _t20 * _t24, -_t26 - _t73, _t52 * _t49 + (_t54 * _t28 + _t31 - _t53 * _t27), _t53 * _t27 + (_t52 * _t49 + (1.0 - _t18 * _t24) - _t54 * _t28));
    }

    /**
     * Piece 3 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_rh_degenerate_s73d0647b_2_fma(DoubleDualQuatImpl d, double _t18, double _t24, double _t27, double _t28, double _t31, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t76, double _t77, double _t81, double _t82) {
        double _t84 = java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t54, -_t28, java.lang.Math.fma(_t52, -_t49, _t31)));
        double _t88 = java.lang.Math.fma(-_t18, _t24, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(_t52, -_t49, 1.0))));
        return lookAlong_rh_degenerate_s73d0647b_3_fma(d, _t18, _t24, _t28, _t49, _t52, _t54, _t57, _t59, _t69, _t76, _t77, _t81, _t82, 0.5 / java.lang.Math.sqrt(_t81), _t84, 0.5 / java.lang.Math.sqrt(_t84), _t88, 0.5 / java.lang.Math.sqrt(_t82), 0.5 / java.lang.Math.sqrt(_t88), java.lang.Math.fma(_t52, _t50, _t72), java.lang.Math.fma(-_t52, _t50, _t72));
    }

    /**
     * Piece 3 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_rh_degenerate_s73d0647b_2_mulAdd(DoubleDualQuatImpl d, double _t18, double _t24, double _t27, double _t28, double _t31, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t76, double _t77, double _t81, double _t82) {
        double _t84 = _t53 * _t27 + (_t31 - _t52 * _t49 - _t54 * _t28);
        double _t88 = _t54 * _t28 + (1.0 - _t52 * _t49) - _t53 * _t27 - _t18 * _t24;
        return lookAlong_rh_degenerate_s73d0647b_3_mulAdd(d, _t18, _t24, _t28, _t49, _t52, _t54, _t57, _t59, _t69, _t76, _t77, _t81, _t82, 0.5 / java.lang.Math.sqrt(_t81), _t84, 0.5 / java.lang.Math.sqrt(_t84), _t88, 0.5 / java.lang.Math.sqrt(_t82), 0.5 / java.lang.Math.sqrt(_t88), _t52 * _t50 + _t72, _t72 - _t52 * _t50);
    }

    /**
     * Piece 4 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_rh_degenerate_s73d0647b_3_fma(DoubleDualQuatImpl d, double _t18, double _t24, double _t28, double _t49, double _t52, double _t54, double _t57, double _t59, double _t69, double _t76, double _t77, double _t81, double _t82, double _sp1, double _t84, double _sp3, double _t88, double _sp0, double _sp2, double _t97, double _t98) {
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
        double _rd0 = this.rX;
        double _rd1 = this.rY;
        double _rd2 = this.rZ;
        double _rd3 = this.dX;
        double _rd4 = this.dY;
        double _rd5 = this.dZ;
        d.rX = java.lang.Math.fma(_rd0, _t132, this.rW * _t133) + java.lang.Math.fma(_rd1, _t134, -(_rd2 * _t131));
        d.rY = java.lang.Math.fma(_rd1, _t132, _rd2 * _t133) + java.lang.Math.fma(this.rW, _t131, -_rd0 * _t134);
        return lookAlong_rh_degenerate_s73d0647b_4_fma(d, _t131, _t132, _t133, _t134, _rd0, _rd1, _rd2, _rd3, _rd4, _rd5);
    }

    /**
     * Piece 4 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_rh_degenerate_s73d0647b_3_mulAdd(DoubleDualQuatImpl d, double _t18, double _t24, double _t28, double _t49, double _t52, double _t54, double _t57, double _t59, double _t69, double _t76, double _t77, double _t81, double _t82, double _sp1, double _t84, double _sp3, double _t88, double _sp0, double _sp2, double _t97, double _t98) {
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
        double _rd0 = this.rX;
        double _rd1 = this.rY;
        double _rd2 = this.rZ;
        double _rd3 = this.dX;
        double _rd4 = this.dY;
        double _rd5 = this.dZ;
        d.rX = _rd0 * _t132 + this.rW * _t133 + (_rd1 * _t134 - _rd2 * _t131);
        d.rY = _rd1 * _t132 + _rd2 * _t133 + (this.rW * _t131 - _rd0 * _t134);
        return lookAlong_rh_degenerate_s73d0647b_4_mulAdd(d, _t131, _t132, _t133, _t134, _rd0, _rd1, _rd2, _rd3, _rd4, _rd5);
    }

    /**
     * Piece 5 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_rh_degenerate_s73d0647b_4_fma(DoubleDualQuatImpl d, double _t131, double _t132, double _t133, double _t134, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5) {
        d.rZ = java.lang.Math.fma(_rd0, _t131, this.rW * _t134) + java.lang.Math.fma(_rd2, _t132, -(_rd1 * _t133));
        d.rW = java.lang.Math.fma(this.rW, _t132, -_rd0 * _t133) - java.lang.Math.fma(_rd1, _t131, _rd2 * _t134);
        d.dX = java.lang.Math.fma(_rd3, _t132, this.dW * _t133) + java.lang.Math.fma(_rd4, _t134, -(_rd5 * _t131));
        d.dY = java.lang.Math.fma(_rd4, _t132, _rd5 * _t133) + java.lang.Math.fma(this.dW, _t131, -_rd3 * _t134);
        d.dZ = java.lang.Math.fma(_rd3, _t131, this.dW * _t134) + java.lang.Math.fma(_rd5, _t132, -(_rd4 * _t133));
        d.dW = java.lang.Math.fma(this.dW, _t132, -_rd3 * _t133) - java.lang.Math.fma(_rd4, _t131, _rd5 * _t134);
        return d;
    }

    /**
     * Piece 5 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_rh_degenerate_s73d0647b_4_mulAdd(DoubleDualQuatImpl d, double _t131, double _t132, double _t133, double _t134, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5) {
        d.rZ = _rd0 * _t131 + this.rW * _t134 + (_rd2 * _t132 - _rd1 * _t133);
        d.rW = this.rW * _t132 - _rd0 * _t133 - (_rd1 * _t131 + _rd2 * _t134);
        d.dX = _rd3 * _t132 + this.dW * _t133 + (_rd4 * _t134 - _rd5 * _t131);
        d.dY = _rd4 * _t132 + _rd5 * _t133 + (this.dW * _t131 - _rd3 * _t134);
        d.dZ = _rd3 * _t131 + this.dW * _t134 + (_rd5 * _t132 - _rd4 * _t133);
        d.dW = this.dW * _t132 - _rd3 * _t133 - (_rd4 * _t131 + _rd5 * _t134);
        return d;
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
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        double dirX = dirImpl.x;
        double dirY = dirImpl.y;
        double dirZ = dirImpl.z;
        double upX = upImpl.x;
        double upY = upImpl.y;
        double upZ = upImpl.z;
        double _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest);
        double _t12 = 1.0 / java.lang.Math.sqrt(_t6);
        double _t21 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t30 = java.lang.Math.fma(dirZ, _t21, -dirY * _t22);
        double _t31 = java.lang.Math.fma(dirY, _t23, -(dirX * _t21));
        double _t32 = java.lang.Math.fma(dirX, _t22, -(dirZ * _t23));
        return lookAlong_lh_s8fed854b_1_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest, (DoubleDualQuatImpl) dest, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t30, _t31, _t32, java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30)));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_lh_mulAdd(Double3R dir, Double3R up, double epsilon, @Mutated DoubleDualQuat dest) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        double dirX = dirImpl.x;
        double dirY = dirImpl.y;
        double dirZ = dirImpl.z;
        double upX = upImpl.x;
        double upY = upImpl.y;
        double upZ = upImpl.z;
        double _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest);
        double _t12 = 1.0 / java.lang.Math.sqrt(_t6);
        double _t21 = upY - dirY * _sp0;
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upX - dirX * _sp0;
        double _t30 = dirZ * _t21 - dirY * _t22;
        double _t31 = dirY * _t23 - dirX * _t21;
        double _t32 = dirX * _t22 - dirZ * _t23;
        return lookAlong_lh_s8fed854b_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest, (DoubleDualQuatImpl) dest, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t30, _t31, _t32, _t31 * _t31 + (_t32 * _t32 + _t30 * _t30));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat lookAlong_lh_fma(Double3R dir, Double3R up, double epsilon) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        return lookAlong_lh_fma(dirImpl.x, dirImpl.y, dirImpl.z, upImpl.x, upImpl.y, upImpl.z, epsilon);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat lookAlong_lh_mulAdd(Double3R dir, Double3R up, double epsilon) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        return lookAlong_lh_mulAdd(dirImpl.x, dirImpl.y, dirImpl.z, upImpl.x, upImpl.y, upImpl.z, epsilon);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_lh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, @Mutated DoubleDualQuat dest) {
        double _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest);
        double _t12 = 1.0 / java.lang.Math.sqrt(_t6);
        double _t21 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t30 = java.lang.Math.fma(dirZ, _t21, -dirY * _t22);
        double _t31 = java.lang.Math.fma(dirY, _t23, -(dirX * _t21));
        double _t32 = java.lang.Math.fma(dirX, _t22, -(dirZ * _t23));
        return lookAlong_lh_s8fed854b_1_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest, (DoubleDualQuatImpl) dest, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t30, _t31, _t32, java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30)));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_lh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, @Mutated DoubleDualQuat dest) {
        double _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest);
        double _t12 = 1.0 / java.lang.Math.sqrt(_t6);
        double _t21 = upY - dirY * _sp0;
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upX - dirX * _sp0;
        double _t30 = dirZ * _t21 - dirY * _t22;
        double _t31 = dirY * _t23 - dirX * _t21;
        double _t32 = dirX * _t22 - dirZ * _t23;
        return lookAlong_lh_s8fed854b_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest, (DoubleDualQuatImpl) dest, -dirZ, _t7, _t12, dirZ * _t12, dirX * _t12, dirY * _t12, _t30, _t31, _t32, _t31 * _t31 + (_t32 * _t32 + _t30 * _t30));
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_s8fed854b_1_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, DoubleDualQuat dest, DoubleDualQuatImpl d, double _t1, double _t7, double _t12, double _t13, double _t14, double _t15, double _t30, double _t31, double _t32, double _t35) {
        if (!(_t35 > java.lang.Math.fma(epsilon + 5.048709793414476E-29, java.lang.Math.fma(_t7, _t7, _t35), 2.2250738585072014E-308))) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest);
        double _t39 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t40 = _t30 * _t39;
        double _t41 = _t31 * _t39;
        double _t42 = _t32 * _t39;
        double _t43 = java.lang.Math.fma(-_t30, _t39, 1.0);
        double _t58 = java.lang.Math.fma(_t14, _t42, -(_t15 * _t40));
        double _t59 = java.lang.Math.fma(_t15, _t41, -(_t13 * _t42));
        double _t70 = java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(dirZ, _t12, 1.0))));
        return lookAlong_lh_s8fed854b_2_fma(dirZ, d, _t1, _t12, _t13, _t14, _t30, _t39, _t40, _t41, _t43, java.lang.Math.fma(dirX, _t12, _t41), java.lang.Math.fma(_t31, _t39, -_t14), java.lang.Math.fma(_t13, _t40, -(_t14 * _t41)), java.lang.Math.fma(dirY, _t12, _t58), java.lang.Math.fma(dirY, _t12, -_t58), java.lang.Math.fma(_t32, _t39, _t59), java.lang.Math.fma(-_t32, _t39, _t59), _t70, java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(_t1, _t12, 1.0)))), java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, _t43))), 0.5 / java.lang.Math.sqrt(_t70));
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_s8fed854b_1_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, DoubleDualQuat dest, DoubleDualQuatImpl d, double _t1, double _t7, double _t12, double _t13, double _t14, double _t15, double _t30, double _t31, double _t32, double _t35) {
        if (!(_t35 > (epsilon + 5.048709793414476E-29) * (_t7 * _t7 + _t35) + 2.2250738585072014E-308)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest);
        double _t39 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t40 = _t30 * _t39;
        double _t41 = _t31 * _t39;
        double _t42 = _t32 * _t39;
        double _t43 = 1.0 - _t30 * _t39;
        double _t58 = _t14 * _t42 - _t15 * _t40;
        double _t59 = _t15 * _t41 - _t13 * _t42;
        double _t70 = _t13 * _t40 + (_t30 * _t39 + (dirZ * _t12 + 1.0) - _t14 * _t41);
        return lookAlong_lh_s8fed854b_2_mulAdd(dirZ, d, _t1, _t12, _t13, _t14, _t30, _t39, _t40, _t41, _t43, dirX * _t12 + _t41, _t31 * _t39 - _t14, _t13 * _t40 - _t14 * _t41, dirY * _t12 + _t58, dirY * _t12 - _t58, _t32 * _t39 + _t59, _t59 - _t32 * _t39, _t70, _t30 * _t39 + (_t14 * _t41 + (_t1 * _t12 + 1.0) - _t13 * _t40), dirZ * _t12 + (_t14 * _t41 + _t43 - _t13 * _t40), 0.5 / java.lang.Math.sqrt(_t70));
    }

    /** Piece 3 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_s8fed854b_2_fma(double dirZ, DoubleDualQuatImpl d, double _t1, double _t12, double _t13, double _t14, double _t30, double _t39, double _t40, double _t41, double _t43, double _t44, double _t48, double _t56, double _t61, double _t63, double _t66, double _t67, double _t70, double _t72, double _t73, double _sp1) {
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
        return lookAlong_lh_sdfd26858_3_fma(d, _t118, _t119, _t120, _t121, this.rX, this.rY, this.rZ, this.dX, this.dY, this.dZ);
    }

    /** Piece 3 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_s8fed854b_2_mulAdd(double dirZ, DoubleDualQuatImpl d, double _t1, double _t12, double _t13, double _t14, double _t30, double _t39, double _t40, double _t41, double _t43, double _t44, double _t48, double _t56, double _t61, double _t63, double _t66, double _t67, double _t70, double _t72, double _t73, double _sp1) {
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
        return lookAlong_lh_sdfd26858_3_mulAdd(d, _t118, _t119, _t120, _t121, this.rX, this.rY, this.rZ, this.dX, this.dY, this.dZ);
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
        return lookAlong_lh_degenerate_s905703ba_1_fma(epsilon, (DoubleDualQuatImpl) dest, _t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(-_t24, _t18, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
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
        return lookAlong_lh_degenerate_s905703ba_1_mulAdd(epsilon, (DoubleDualQuatImpl) dest, _t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, 1.0 - _t24 * _t18, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    /** Piece 2 of {@code lookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_degenerate_s905703ba_1_fma(double epsilon, DoubleDualQuatImpl d, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return lookAlong_lh_degenerate_s70dff771_2_fma(d, _t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), java.lang.Math.fma(_t54, _t28, -(_t53 * _t27)), java.lang.Math.fma(_t53, _t26, -(_t56 * _t28)), java.lang.Math.fma(_t22, _t24, _t73), java.lang.Math.fma(_t22, _t24, -_t73), java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(_t24, _t18, 1.0)))), java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t54, _t28, java.lang.Math.fma(_t53, _t27, _t32))));
    }

    /** Piece 2 of {@code lookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_degenerate_s905703ba_1_mulAdd(double epsilon, DoubleDualQuatImpl d, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return lookAlong_lh_degenerate_s70dff771_2_mulAdd(d, _t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t54 * _t28 - _t53 * _t27, _t53 * _t26 - _t56 * _t28, _t22 * _t24 + _t73, _t22 * _t24 - _t73, _t54 * _t28 + (_t52 * _t49 + (_t24 * _t18 + 1.0) - _t53 * _t27), _t52 * _t49 + (_t53 * _t27 + _t32 - _t54 * _t28));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_rh_fma(Double3R dir, Double3R up, double epsilon, @Mutated DoubleDualQuat dest) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        double dirX = dirImpl.x;
        double dirY = dirImpl.y;
        double dirZ = dirImpl.z;
        double upX = upImpl.x;
        double upY = upImpl.y;
        double upZ = upImpl.z;
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t31 = java.lang.Math.fma(dirY, _t22, -(dirZ * _t23));
        double _t32 = java.lang.Math.fma(dirX, _t23, -(dirY * _t24));
        double _t33 = java.lang.Math.fma(dirZ, _t24, -dirX * _t22);
        return lookAlong_rh_s4e86df7d_1_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest, (DoubleDualQuatImpl) dest, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0), _t31, _t32, _t33, java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33)));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_rh_mulAdd(Double3R dir, Double3R up, double epsilon, @Mutated DoubleDualQuat dest) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        double dirX = dirImpl.x;
        double dirY = dirImpl.y;
        double dirZ = dirImpl.z;
        double upX = upImpl.x;
        double upY = upImpl.y;
        double upZ = upImpl.z;
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upY - dirY * _sp0;
        double _t24 = upX - dirX * _sp0;
        double _t31 = dirY * _t22 - dirZ * _t23;
        double _t32 = dirX * _t23 - dirY * _t24;
        double _t33 = dirZ * _t24 - dirX * _t22;
        return lookAlong_rh_s4e86df7d_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest, (DoubleDualQuatImpl) dest, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0, _t31, _t32, _t33, _t32 * _t32 + (_t31 * _t31 + _t33 * _t33));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat lookAlong_rh_fma(Double3R dir, Double3R up, double epsilon) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        return lookAlong_rh_fma(dirImpl.x, dirImpl.y, dirImpl.z, upImpl.x, upImpl.y, upImpl.z, epsilon);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat lookAlong_rh_mulAdd(Double3R dir, Double3R up, double epsilon) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        return lookAlong_rh_mulAdd(dirImpl.x, dirImpl.y, dirImpl.z, upImpl.x, upImpl.y, upImpl.z, epsilon);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_rh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, @Mutated DoubleDualQuat dest) {
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t31 = java.lang.Math.fma(dirY, _t22, -(dirZ * _t23));
        double _t32 = java.lang.Math.fma(dirX, _t23, -(dirY * _t24));
        double _t33 = java.lang.Math.fma(dirZ, _t24, -dirX * _t22);
        return lookAlong_rh_s4e86df7d_1_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest, (DoubleDualQuatImpl) dest, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0), _t31, _t32, _t33, java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33)));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_rh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, @Mutated DoubleDualQuat dest) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest);
        double _t13 = 1.0 / java.lang.Math.sqrt(_t7);
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upY - dirY * _sp0;
        double _t24 = upX - dirX * _sp0;
        double _t31 = dirY * _t22 - dirZ * _t23;
        double _t32 = dirX * _t23 - dirY * _t24;
        double _t33 = dirZ * _t24 - dirX * _t22;
        return lookAlong_rh_s4e86df7d_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest, (DoubleDualQuatImpl) dest, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0, _t31, _t32, _t33, _t32 * _t32 + (_t31 * _t31 + _t33 * _t33));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_rh_s4e86df7d_1_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, DoubleDualQuat dest, DoubleDualQuatImpl d, double _t0, double _t8, double _t13, double _t14, double _t15, double _t16, double _t17, double _t31, double _t32, double _t33, double _t36) {
        if (!(_t36 > java.lang.Math.fma(epsilon + 5.048709793414476E-29, java.lang.Math.fma(_t8, _t8, _t36), 2.2250738585072014E-308))) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest);
        double _t40 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t41 = _t32 * _t40;
        double _t42 = _t31 * _t40;
        double _t43 = _t33 * _t40;
        double _t58 = java.lang.Math.fma(_t16, _t42, -_t14 * _t43);
        double _t59 = java.lang.Math.fma(_t15, _t43, -_t16 * _t41);
        double _t71 = java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, _t17)));
        double _t74 = java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(-_t31, _t40, _t17)));
        return lookAlong_rh_sddf1a146_2_fma(d, _t0, _t13, _t14, _t15, _t31, _t40, _t41, _t42, java.lang.Math.fma(dirX, _t13, _t41), java.lang.Math.fma(_t32, _t40, -_t14), java.lang.Math.fma(_t14, _t41, -_t15 * _t42), java.lang.Math.fma(-dirY, _t13, _t58), -_t16 - _t58, java.lang.Math.fma(_t33, _t40, _t59), java.lang.Math.fma(-_t33, _t40, _t59), _t71, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t0, _t13, 1.0)))), 0.5 / java.lang.Math.sqrt(_t71), _t74, 0.5 / java.lang.Math.sqrt(_t74));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_rh_s4e86df7d_1_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, DoubleDualQuat dest, DoubleDualQuatImpl d, double _t0, double _t8, double _t13, double _t14, double _t15, double _t16, double _t17, double _t31, double _t32, double _t33, double _t36) {
        if (!(_t36 > (epsilon + 5.048709793414476E-29) * (_t8 * _t8 + _t36) + 2.2250738585072014E-308)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest);
        double _t40 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t41 = _t32 * _t40;
        double _t42 = _t31 * _t40;
        double _t43 = _t33 * _t40;
        double _t58 = _t16 * _t42 - _t14 * _t43;
        double _t59 = _t15 * _t43 - _t16 * _t41;
        double _t71 = _t31 * _t40 + (_t15 * _t42 + _t17 - _t14 * _t41);
        double _t74 = _t14 * _t41 + (_t17 - _t31 * _t40 - _t15 * _t42);
        return lookAlong_rh_sddf1a146_2_mulAdd(d, _t0, _t13, _t14, _t15, _t31, _t40, _t41, _t42, dirX * _t13 + _t41, _t32 * _t40 - _t14, _t14 * _t41 - _t15 * _t42, _t58 - dirY * _t13, -_t16 - _t58, _t33 * _t40 + _t59, _t59 - _t33 * _t40, _t71, _t14 * _t41 + (_t31 * _t40 + (_t0 * _t13 + 1.0) - _t15 * _t42), 0.5 / java.lang.Math.sqrt(_t71), _t74, 0.5 / java.lang.Math.sqrt(_t74));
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
        return lookAlong_rh_degenerate_s54cfeab0_1_fma(epsilon, (DoubleDualQuatImpl) dest, _t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(_t18, _t24, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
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
        return lookAlong_rh_degenerate_s54cfeab0_1_mulAdd(epsilon, (DoubleDualQuatImpl) dest, _t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, _t18 * _t24 + 1.0, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    /** Piece 2 of {@code lookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_rh_degenerate_s54cfeab0_1_fma(double epsilon, DoubleDualQuatImpl d, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return lookAlong_rh_degenerate_s73d0647b_2_fma(d, _t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), java.lang.Math.fma(_t53, _t27, _t54 * -_t28), java.lang.Math.fma(_t56, _t28, _t53 * -_t26), java.lang.Math.fma(_t20, -_t24, _t73), -_t26 - _t73, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t54, _t28, _t31))), java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t54, -_t28, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t18, _t24, 1.0)))));
    }

    /** Piece 2 of {@code lookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_rh_degenerate_s54cfeab0_1_mulAdd(double epsilon, DoubleDualQuatImpl d, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return lookAlong_rh_degenerate_s73d0647b_2_mulAdd(d, _t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t53 * _t27 - _t54 * _t28, _t56 * _t28 - _t53 * _t26, _t73 - _t20 * _t24, -_t26 - _t73, _t52 * _t49 + (_t54 * _t28 + _t31 - _t53 * _t27), _t53 * _t27 + (_t52 * _t49 + (1.0 - _t18 * _t24) - _t54 * _t28));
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
        Double3Impl axisImpl = (Double3Impl) axis;
        double axisX = axisImpl.x;
        double axisY = axisImpl.y;
        double axisZ = axisImpl.z;
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return makeRotationX(axisX * angle);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return makeRotationY(axisY * angle);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return makeRotationZ(axisZ * angle);
        double _t0 = 0.5 * angle;
        double _t1 = Math.sinWithCos(_t0);
        this.rX = axisX * _t1;
        this.rY = axisY * _t1;
        this.rZ = axisZ * _t1;
        this.rW = Math.cosWithSin(_t0);
        this.dX = 0.0;
        this.dY = 0.0;
        this.dZ = 0.0;
        this.dW = 0.0;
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
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return makeRotationX(axisX * angle);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return makeRotationY(axisY * angle);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return makeRotationZ(axisZ * angle);
        double _t0 = 0.5 * angle;
        double _t1 = Math.sinWithCos(_t0);
        this.rX = axisX * _t1;
        this.rY = axisY * _t1;
        this.rZ = axisZ * _t1;
        this.rW = Math.cosWithSin(_t0);
        this.dX = 0.0;
        this.dY = 0.0;
        this.dZ = 0.0;
        this.dW = 0.0;
        return this;
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_lh_fma(Double3R dir, Double3R up) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        double dirX = dirImpl.x;
        double dirY = dirImpl.y;
        double dirZ = dirImpl.z;
        double upX = upImpl.x;
        double upY = upImpl.y;
        double upZ = upImpl.z;
        double _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        double _t21 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t30 = java.lang.Math.fma(dirZ, _t21, -dirY * _t22);
        double _t31 = java.lang.Math.fma(dirY, _t23, -(dirX * _t21));
        double _t32 = java.lang.Math.fma(dirX, _t22, -(dirZ * _t23));
        double _t35 = java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30));
        if (!(_t35 > java.lang.Math.fma(java.lang.Math.fma(_t7, _t7, _t35), 1.0097419586828951E-28, 2.2250738585072014E-308) && _t35 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_lh_s5c9915aa_1_fma(dirX, dirY, dirZ, this, 1.0 / java.lang.Math.sqrt(_t6), _t30, _t31, _t32, 1.0 / java.lang.Math.sqrt(_t35), -dirZ);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_lh_mulAdd(Double3R dir, Double3R up) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        double dirX = dirImpl.x;
        double dirY = dirImpl.y;
        double dirZ = dirImpl.z;
        double upX = upImpl.x;
        double upY = upImpl.y;
        double upZ = upImpl.z;
        double _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        double _t21 = upY - dirY * _sp0;
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upX - dirX * _sp0;
        double _t30 = dirZ * _t21 - dirY * _t22;
        double _t31 = dirY * _t23 - dirX * _t21;
        double _t32 = dirX * _t22 - dirZ * _t23;
        double _t35 = _t31 * _t31 + (_t32 * _t32 + _t30 * _t30);
        if (!(_t35 > (_t7 * _t7 + _t35) * 1.0097419586828951E-28 + 2.2250738585072014E-308 && _t35 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_lh_s5c9915aa_1_mulAdd(dirX, dirY, dirZ, this, 1.0 / java.lang.Math.sqrt(_t6), _t30, _t31, _t32, 1.0 / java.lang.Math.sqrt(_t35), -dirZ);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_lh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        double _t21 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t30 = java.lang.Math.fma(dirZ, _t21, -dirY * _t22);
        double _t31 = java.lang.Math.fma(dirY, _t23, -(dirX * _t21));
        double _t32 = java.lang.Math.fma(dirX, _t22, -(dirZ * _t23));
        double _t35 = java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30));
        if (!(_t35 > java.lang.Math.fma(java.lang.Math.fma(_t7, _t7, _t35), 1.0097419586828951E-28, 2.2250738585072014E-308) && _t35 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_lh_s5c9915aa_1_fma(dirX, dirY, dirZ, this, 1.0 / java.lang.Math.sqrt(_t6), _t30, _t31, _t32, 1.0 / java.lang.Math.sqrt(_t35), -dirZ);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_lh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        double _t21 = upY - dirY * _sp0;
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upX - dirX * _sp0;
        double _t30 = dirZ * _t21 - dirY * _t22;
        double _t31 = dirY * _t23 - dirX * _t21;
        double _t32 = dirX * _t22 - dirZ * _t23;
        double _t35 = _t31 * _t31 + (_t32 * _t32 + _t30 * _t30);
        if (!(_t35 > (_t7 * _t7 + _t35) * 1.0097419586828951E-28 + 2.2250738585072014E-308 && _t35 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_lh_s5c9915aa_1_mulAdd(dirX, dirY, dirZ, this, 1.0 / java.lang.Math.sqrt(_t6), _t30, _t31, _t32, 1.0 / java.lang.Math.sqrt(_t35), -dirZ);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_lh_s5c9915aa_1_fma(double dirX, double dirY, double dirZ, DoubleDualQuatImpl d, double _t12, double _t30, double _t31, double _t32, double _t39, double _t1) {
        double _t13 = dirZ * _t12;
        double _t14 = dirX * _t12;
        double _t15 = dirY * _t12;
        double _t40 = _t30 * _t39;
        double _t41 = _t31 * _t39;
        double _t42 = _t32 * _t39;
        double _t43 = java.lang.Math.fma(-_t30, _t39, 1.0);
        double _t56 = java.lang.Math.fma(_t13, _t40, -(_t14 * _t41));
        double _t57 = java.lang.Math.fma(_t14, _t42, -(_t15 * _t40));
        double _t59 = java.lang.Math.fma(_t15, _t41, -(_t13 * _t42));
        double _t70 = java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(dirZ, _t12, 1.0))));
        return makeRotationLookAlong_lh_s5c9915aa_2(d, _t13, _t40, java.lang.Math.fma(dirX, _t12, _t41), java.lang.Math.fma(_t31, _t39, -_t14), _t56, java.lang.Math.fma(dirY, _t12, _t57), java.lang.Math.fma(dirY, _t12, -_t57), Math.max(_t56, _t13), java.lang.Math.fma(_t32, _t39, _t59), java.lang.Math.fma(-_t32, _t39, _t59), java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(_t30, _t39, _t56)), _t70, 0.5 / java.lang.Math.sqrt(_t70), java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(_t1, _t12, 1.0)))), java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, _t43))), java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t1, _t12, _t43))));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_lh_s5c9915aa_1_mulAdd(double dirX, double dirY, double dirZ, DoubleDualQuatImpl d, double _t12, double _t30, double _t31, double _t32, double _t39, double _t1) {
        double _t13 = dirZ * _t12;
        double _t14 = dirX * _t12;
        double _t15 = dirY * _t12;
        double _t40 = _t30 * _t39;
        double _t41 = _t31 * _t39;
        double _t42 = _t32 * _t39;
        double _t43 = 1.0 - _t30 * _t39;
        double _t56 = _t13 * _t40 - _t14 * _t41;
        double _t57 = _t14 * _t42 - _t15 * _t40;
        double _t59 = _t15 * _t41 - _t13 * _t42;
        double _t70 = _t13 * _t40 + (_t30 * _t39 + (dirZ * _t12 + 1.0) - _t14 * _t41);
        return makeRotationLookAlong_lh_s5c9915aa_2(d, _t13, _t40, dirX * _t12 + _t41, _t31 * _t39 - _t14, _t56, dirY * _t12 + _t57, dirY * _t12 - _t57, Math.max(_t56, _t13), _t32 * _t39 + _t59, _t59 - _t32 * _t39, dirZ * _t12 + (_t30 * _t39 + _t56), _t70, 0.5 / java.lang.Math.sqrt(_t70), _t30 * _t39 + (_t14 * _t41 + (_t1 * _t12 + 1.0) - _t13 * _t40), dirZ * _t12 + (_t14 * _t41 + _t43 - _t13 * _t40), _t13 * _t40 + (_t1 * _t12 + _t43 - _t14 * _t41));
    }

    /** Piece 3 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_lh_s5c9915aa_2(DoubleDualQuatImpl d, double _t13, double _t40, double _t44, double _t49, double _t56, double _t61, double _t62, double _t63, double _t66, double _t67, double _t69, double _t70, double _sp1, double _t72, double _t73, double _t74) {
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t73);
        double _sp4 = 0.5 / java.lang.Math.sqrt(_t72);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t74);
        d.rX = _t69 > 0.0 ? _sp1 * _t62 : _t40 > _t63 ? 0.5 * java.lang.Math.sqrt(_t72) : _t56 > _t13 ? _sp2 * _t66 : _sp3 * _t44;
        d.rY = _t69 > 0.0 ? _sp1 * _t49 : _t40 > _t63 ? _sp4 * _t66 : _t56 > _t13 ? 0.5 * java.lang.Math.sqrt(_t74) : _sp3 * _t61;
        d.rZ = _t69 > 0.0 ? _sp1 * _t67 : _t40 > _t63 ? _sp4 * _t44 : _t56 > _t13 ? _sp2 * _t61 : 0.5 * java.lang.Math.sqrt(_t73);
        d.rW = _t69 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t70) : _t40 > _t63 ? _sp4 * _t62 : _t56 > _t13 ? _sp2 * _t49 : _sp3 * _t67;
        d.dX = 0.0;
        d.dY = 0.0;
        d.dZ = 0.0;
        d.dW = 0.0;
        return d;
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
        return makeRotationLookAlong_lh_degenerate_s4577925b_1_fma(this, _t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(-_t24, _t18, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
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
        return makeRotationLookAlong_lh_degenerate_s4577925b_1_mulAdd(this, _t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, 1.0 - _t24 * _t18, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_lh_degenerate_s4577925b_1_fma(DoubleDualQuatImpl d, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        double _t69 = java.lang.Math.fma(_t54, _t28, -(_t53 * _t27));
        double _t73 = java.lang.Math.fma(_t56, _t27, -(_t54 * _t26));
        return makeRotationLookAlong_lh_degenerate_s4577925b_2_fma(d, _t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), _t69, java.lang.Math.fma(_t53, _t26, -(_t56 * _t28)), Math.max(_t69, _t28), java.lang.Math.fma(_t22, _t24, _t73), java.lang.Math.fma(_t22, _t24, -_t73), java.lang.Math.fma(_t24, _t18, java.lang.Math.fma(_t52, _t49, _t69)));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_lh_degenerate_s4577925b_1_mulAdd(DoubleDualQuatImpl d, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        double _t69 = _t54 * _t28 - _t53 * _t27;
        double _t73 = _t56 * _t27 - _t54 * _t26;
        return makeRotationLookAlong_lh_degenerate_s4577925b_2_mulAdd(d, _t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t69, _t53 * _t26 - _t56 * _t28, Math.max(_t69, _t28), _t22 * _t24 + _t73, _t22 * _t24 - _t73, _t24 * _t18 + (_t52 * _t49 + _t69));
    }

    /** Piece 3 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_lh_degenerate_s4577925b_2_fma(DoubleDualQuatImpl d, double _t18, double _t24, double _t27, double _t28, double _t32, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t74, double _t76, double _t77, double _t80) {
        double _t81 = java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(_t24, _t18, 1.0))));
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t81);
        double _t83 = java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t54, _t28, java.lang.Math.fma(_t53, _t27, _t32)));
        double _t84 = java.lang.Math.fma(_t24, _t18, java.lang.Math.fma(-_t54, _t28, java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t52, -_t49, 1.0))));
        double _t85 = java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t52, -_t49, _t32)));
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t84);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t85);
        double _t89 = java.lang.Math.fma(_t52, _t50, _t72);
        d.rX = _t80 > 0.0 ? _sp0 * _t77 : _t54 > _t74 ? 0.5 * java.lang.Math.sqrt(_t83) : _t69 > _t28 ? _sp1 * _t89 : _sp2 * _t57;
        return makeRotationLookAlong_lh_degenerate_s4577925b_3(d, _t28, _t54, _t57, _t59, _t69, _t74, _t76, _t77, _t80, _t81, _sp0, _t84, _t85, _sp2, 0.5 / java.lang.Math.sqrt(_t83), _sp1, _t89, java.lang.Math.fma(-_t52, _t50, _t72));
    }

    /** Piece 3 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_lh_degenerate_s4577925b_2_mulAdd(DoubleDualQuatImpl d, double _t18, double _t24, double _t27, double _t28, double _t32, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t74, double _t76, double _t77, double _t80) {
        double _t81 = _t54 * _t28 + (_t52 * _t49 + (_t24 * _t18 + 1.0) - _t53 * _t27);
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t81);
        double _t83 = _t52 * _t49 + (_t53 * _t27 + _t32 - _t54 * _t28);
        double _t84 = _t24 * _t18 + (_t53 * _t27 + (1.0 - _t52 * _t49) - _t54 * _t28);
        double _t85 = _t54 * _t28 + (_t32 - _t52 * _t49 - _t53 * _t27);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t84);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t85);
        double _t89 = _t52 * _t50 + _t72;
        d.rX = _t80 > 0.0 ? _sp0 * _t77 : _t54 > _t74 ? 0.5 * java.lang.Math.sqrt(_t83) : _t69 > _t28 ? _sp1 * _t89 : _sp2 * _t57;
        return makeRotationLookAlong_lh_degenerate_s4577925b_3(d, _t28, _t54, _t57, _t59, _t69, _t74, _t76, _t77, _t80, _t81, _sp0, _t84, _t85, _sp2, 0.5 / java.lang.Math.sqrt(_t83), _sp1, _t89, _t72 - _t52 * _t50);
    }

    /** Piece 4 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_lh_degenerate_s4577925b_3(DoubleDualQuatImpl d, double _t28, double _t54, double _t57, double _t59, double _t69, double _t74, double _t76, double _t77, double _t80, double _t81, double _sp0, double _t84, double _t85, double _sp2, double _sp3, double _sp1, double _t89, double _t90) {
        d.rY = _t80 > 0.0 ? _sp0 * _t59 : _t54 > _t74 ? _sp3 * _t89 : _t69 > _t28 ? 0.5 * java.lang.Math.sqrt(_t85) : _sp2 * _t76;
        d.rZ = _t80 > 0.0 ? _sp0 * _t90 : _t54 > _t74 ? _sp3 * _t57 : _t69 > _t28 ? _sp1 * _t76 : 0.5 * java.lang.Math.sqrt(_t84);
        d.rW = _t80 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t81) : _t54 > _t74 ? _sp3 * _t77 : _t69 > _t28 ? _sp1 * _t59 : _sp2 * _t90;
        d.dX = 0.0;
        d.dY = 0.0;
        d.dZ = 0.0;
        d.dW = 0.0;
        return d;
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_rh_fma(Double3R dir, Double3R up) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        return makeRotationLookAlong_rh_fma(dirImpl.x, dirImpl.y, dirImpl.z, upImpl.x, upImpl.y, upImpl.z);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_rh_mulAdd(Double3R dir, Double3R up) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        return makeRotationLookAlong_rh_mulAdd(dirImpl.x, dirImpl.y, dirImpl.z, upImpl.x, upImpl.y, upImpl.z);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_rh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        double _t36 = java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33));
        if (!(_t36 > java.lang.Math.fma(java.lang.Math.fma(_t8, _t8, _t36), 1.0097419586828951E-28, 2.2250738585072014E-308) && _t36 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        double _t40 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t41 = _t32 * _t40;
        return makeRotationLookAlong_rh_sf0b2d43c_1_fma(dirY, this, _t13, _t31, _t32, _t33, _t40, -dirZ, dirX * _t13, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0), _t41, _t31 * _t40, _t33 * _t40, java.lang.Math.fma(dirX, _t13, _t41));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_rh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        double _t36 = _t32 * _t32 + (_t31 * _t31 + _t33 * _t33);
        if (!(_t36 > (_t8 * _t8 + _t36) * 1.0097419586828951E-28 + 2.2250738585072014E-308 && _t36 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        double _t40 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t41 = _t32 * _t40;
        return makeRotationLookAlong_rh_sf0b2d43c_1_mulAdd(dirY, this, _t13, _t31, _t32, _t33, _t40, -dirZ, dirX * _t13, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0, _t41, _t31 * _t40, _t33 * _t40, dirX * _t13 + _t41);
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private DoubleDualQuat makeRotationLookAlong_rh_sf0b2d43c_1_fma(double dirY, DoubleDualQuatImpl d, double _t13, double _t31, double _t32, double _t33, double _t40, double _t0, double _t14, double _t15, double _t16, double _t17, double _t41, double _t42, double _t43, double _t45) {
        double _t57 = java.lang.Math.fma(_t14, _t41, -_t15 * _t42);
        double _t58 = java.lang.Math.fma(_t16, _t42, -_t14 * _t43);
        double _t59 = java.lang.Math.fma(_t15, _t43, -_t16 * _t41);
        double _t71 = java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, _t17)));
        double _t72 = java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t0, _t13, 1.0))));
        double _t73 = java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(-_t31, _t40, _t17)));
        double _t77 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, java.lang.Math.fma(-_t31, _t40, 1.0))));
        return makeRotationLookAlong_rh_sf0b2d43c_2(d, _t15, _t42, _t45, java.lang.Math.fma(_t32, _t40, -_t14), _t57, java.lang.Math.fma(-dirY, _t13, _t58), -_t16 - _t58, Math.max(_t57, -_t15), java.lang.Math.fma(_t33, _t40, _t59), java.lang.Math.fma(-_t33, _t40, _t59), java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t31, _t40, _t57)), _t71, _t72, _t73, 0.5 / java.lang.Math.sqrt(_t71), 0.5 / java.lang.Math.sqrt(_t72), 0.5 / java.lang.Math.sqrt(_t73), _t77, 0.5 / java.lang.Math.sqrt(_t77));
    }

    /**
     * Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private DoubleDualQuat makeRotationLookAlong_rh_sf0b2d43c_1_mulAdd(double dirY, DoubleDualQuatImpl d, double _t13, double _t31, double _t32, double _t33, double _t40, double _t0, double _t14, double _t15, double _t16, double _t17, double _t41, double _t42, double _t43, double _t45) {
        double _t57 = _t14 * _t41 - _t15 * _t42;
        double _t58 = _t16 * _t42 - _t14 * _t43;
        double _t59 = _t15 * _t43 - _t16 * _t41;
        double _t71 = _t31 * _t40 + (_t15 * _t42 + _t17 - _t14 * _t41);
        double _t72 = _t14 * _t41 + (_t31 * _t40 + (_t0 * _t13 + 1.0) - _t15 * _t42);
        double _t73 = _t14 * _t41 + (_t17 - _t31 * _t40 - _t15 * _t42);
        double _t77 = _t0 * _t13 + (_t15 * _t42 + (1.0 - _t31 * _t40) - _t14 * _t41);
        return makeRotationLookAlong_rh_sf0b2d43c_2(d, _t15, _t42, _t45, _t32 * _t40 - _t14, _t57, _t58 - dirY * _t13, -_t16 - _t58, Math.max(_t57, -_t15), _t33 * _t40 + _t59, _t59 - _t33 * _t40, _t0 * _t13 + (_t31 * _t40 + _t57), _t71, _t72, _t73, 0.5 / java.lang.Math.sqrt(_t71), 0.5 / java.lang.Math.sqrt(_t72), 0.5 / java.lang.Math.sqrt(_t73), _t77, 0.5 / java.lang.Math.sqrt(_t77));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private DoubleDualQuat makeRotationLookAlong_rh_sf0b2d43c_2(DoubleDualQuatImpl d, double _t15, double _t42, double _t45, double _t49, double _t57, double _t63, double _t64, double _t65, double _t67, double _t68, double _t70, double _t71, double _t72, double _t73, double _sp4, double _sp1, double _sp2, double _t77, double _sp3) {
        d.rX = _t70 > 0.0 ? _sp1 * _t64 : _t42 > _t65 ? 0.5 * java.lang.Math.sqrt(_t71) : _t57 > -_t15 ? _sp2 * _t67 : _sp3 * _t49;
        d.rY = _t70 > 0.0 ? _sp1 * _t45 : _t42 > _t65 ? _sp4 * _t67 : _t57 > -_t15 ? 0.5 * java.lang.Math.sqrt(_t73) : _sp3 * _t63;
        d.rZ = _t70 > 0.0 ? _sp1 * _t68 : _t42 > _t65 ? _sp4 * _t49 : _t57 > -_t15 ? _sp2 * _t63 : 0.5 * java.lang.Math.sqrt(_t77);
        d.rW = _t70 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t72) : _t42 > _t65 ? _sp4 * _t64 : _t57 > -_t15 ? _sp2 * _t45 : _sp3 * _t68;
        d.dX = 0.0;
        d.dY = 0.0;
        d.dZ = 0.0;
        d.dW = 0.0;
        return d;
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
        return makeRotationLookAlong_rh_degenerate_sbd49e209_1_fma(this, _t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(_t18, _t24, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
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
        return makeRotationLookAlong_rh_degenerate_sbd49e209_1_mulAdd(this, _t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, _t18 * _t24 + 1.0, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_rh_degenerate_sbd49e209_1_fma(DoubleDualQuatImpl d, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        double _t69 = java.lang.Math.fma(_t53, _t27, _t54 * -_t28);
        double _t73 = java.lang.Math.fma(_t54, _t26, _t56 * -_t27);
        return makeRotationLookAlong_rh_degenerate_sbd49e209_2_fma(d, _t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), _t69, java.lang.Math.fma(_t56, _t28, _t53 * -_t26), Math.max(_t69, -_t28), java.lang.Math.fma(_t20, -_t24, _t73), -_t26 - _t73, java.lang.Math.fma(_t18, -_t24, java.lang.Math.fma(_t52, _t49, _t69)), java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t54, _t28, _t31))));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_rh_degenerate_sbd49e209_1_mulAdd(DoubleDualQuatImpl d, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        double _t69 = _t53 * _t27 - _t54 * _t28;
        double _t73 = _t54 * _t26 - _t56 * _t27;
        return makeRotationLookAlong_rh_degenerate_sbd49e209_2_mulAdd(d, _t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t69, _t56 * _t28 - _t53 * _t26, Math.max(_t69, -_t28), _t73 - _t20 * _t24, -_t26 - _t73, _t52 * _t49 + _t69 - _t18 * _t24, _t52 * _t49 + (_t54 * _t28 + _t31 - _t53 * _t27));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private DoubleDualQuat makeRotationLookAlong_rh_degenerate_sbd49e209_2_fma(DoubleDualQuatImpl d, double _t18, double _t24, double _t27, double _t28, double _t31, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t75, double _t76, double _t77, double _t80, double _t81) {
        double _t82 = java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t54, -_t28, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t18, _t24, 1.0))));
        double _t83 = java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t54, -_t28, java.lang.Math.fma(_t52, -_t49, _t31)));
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t82);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t83);
        double _t87 = java.lang.Math.fma(-_t18, _t24, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(_t52, -_t49, 1.0))));
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t87);
        double _t89 = java.lang.Math.fma(_t52, _t50, _t72);
        d.rX = _t80 > 0.0 ? _sp0 * _t77 : _t54 > _t75 ? 0.5 * java.lang.Math.sqrt(_t81) : _t69 > -_t28 ? _sp1 * _t89 : _sp2 * _t59;
        return makeRotationLookAlong_rh_degenerate_sbd49e209_3(d, _t28, _t54, _t57, _t59, _t69, _t75, _t76, _t77, _t80, _t82, _t83, 0.5 / java.lang.Math.sqrt(_t81), _sp0, _sp1, _t87, _sp2, _t89, java.lang.Math.fma(-_t52, _t50, _t72));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private DoubleDualQuat makeRotationLookAlong_rh_degenerate_sbd49e209_2_mulAdd(DoubleDualQuatImpl d, double _t18, double _t24, double _t27, double _t28, double _t31, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t75, double _t76, double _t77, double _t80, double _t81) {
        double _t82 = _t53 * _t27 + (_t52 * _t49 + (1.0 - _t18 * _t24) - _t54 * _t28);
        double _t83 = _t53 * _t27 + (_t31 - _t52 * _t49 - _t54 * _t28);
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t82);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t83);
        double _t87 = _t54 * _t28 + (1.0 - _t52 * _t49) - _t53 * _t27 - _t18 * _t24;
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t87);
        double _t89 = _t52 * _t50 + _t72;
        d.rX = _t80 > 0.0 ? _sp0 * _t77 : _t54 > _t75 ? 0.5 * java.lang.Math.sqrt(_t81) : _t69 > -_t28 ? _sp1 * _t89 : _sp2 * _t59;
        return makeRotationLookAlong_rh_degenerate_sbd49e209_3(d, _t28, _t54, _t57, _t59, _t69, _t75, _t76, _t77, _t80, _t82, _t83, 0.5 / java.lang.Math.sqrt(_t81), _sp0, _sp1, _t87, _sp2, _t89, _t72 - _t52 * _t50);
    }

    /**
     * Piece 4 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private DoubleDualQuat makeRotationLookAlong_rh_degenerate_sbd49e209_3(DoubleDualQuatImpl d, double _t28, double _t54, double _t57, double _t59, double _t69, double _t75, double _t76, double _t77, double _t80, double _t82, double _t83, double _sp3, double _sp0, double _sp1, double _t87, double _sp2, double _t89, double _t90) {
        d.rY = _t80 > 0.0 ? _sp0 * _t57 : _t54 > _t75 ? _sp3 * _t89 : _t69 > -_t28 ? 0.5 * java.lang.Math.sqrt(_t83) : _sp2 * _t76;
        d.rZ = _t80 > 0.0 ? _sp0 * _t90 : _t54 > _t75 ? _sp3 * _t59 : _t69 > -_t28 ? _sp1 * _t76 : 0.5 * java.lang.Math.sqrt(_t87);
        d.rW = _t80 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t82) : _t54 > _t75 ? _sp3 * _t77 : _t69 > -_t28 ? _sp1 * _t57 : _sp2 * _t90;
        d.dX = 0.0;
        d.dY = 0.0;
        d.dZ = 0.0;
        d.dW = 0.0;
        return d;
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
    @Mutated public DoubleDualQuat makeRotationLookAlong(Double3R dir, Double3R up) { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dir, up) : makeRotationLookAlong_rh_mulAdd(dir, up); }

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
    @Mutated public DoubleDualQuat makeRotationLookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ) : makeRotationLookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ); }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_lh_fma(Double3R dir, Double3R up, double epsilon) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        return makeRotationLookAlong_lh_fma(dirImpl.x, dirImpl.y, dirImpl.z, upImpl.x, upImpl.y, upImpl.z, epsilon);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_lh_mulAdd(Double3R dir, Double3R up, double epsilon) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        return makeRotationLookAlong_lh_mulAdd(dirImpl.x, dirImpl.y, dirImpl.z, upImpl.x, upImpl.y, upImpl.z, epsilon);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_lh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        double _t35 = java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30));
        if (!(_t35 > java.lang.Math.fma(epsilon + 5.048709793414476E-29, java.lang.Math.fma(_t7, _t7, _t35), 2.2250738585072014E-308))) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t39 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t41 = _t31 * _t39;
        return makeRotationLookAlong_lh_s4c0dc561_1_fma(dirY, dirZ, this, _t12, _t30, _t31, _t32, _t39, -dirZ, dirZ * _t12, dirX * _t12, dirY * _t12, _t30 * _t39, _t41, _t32 * _t39, java.lang.Math.fma(-_t30, _t39, 1.0), java.lang.Math.fma(dirX, _t12, _t41));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_lh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        double _t35 = _t31 * _t31 + (_t32 * _t32 + _t30 * _t30);
        if (!(_t35 > (epsilon + 5.048709793414476E-29) * (_t7 * _t7 + _t35) + 2.2250738585072014E-308)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t39 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t41 = _t31 * _t39;
        return makeRotationLookAlong_lh_s4c0dc561_1_mulAdd(dirY, dirZ, this, _t12, _t30, _t31, _t32, _t39, -dirZ, dirZ * _t12, dirX * _t12, dirY * _t12, _t30 * _t39, _t41, _t32 * _t39, 1.0 - _t30 * _t39, dirX * _t12 + _t41);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_lh_s4c0dc561_1_fma(double dirY, double dirZ, DoubleDualQuatImpl d, double _t12, double _t30, double _t31, double _t32, double _t39, double _t1, double _t13, double _t14, double _t15, double _t40, double _t41, double _t42, double _t43, double _t44) {
        double _t56 = java.lang.Math.fma(_t13, _t40, -(_t14 * _t41));
        double _t57 = java.lang.Math.fma(_t14, _t42, -(_t15 * _t40));
        double _t59 = java.lang.Math.fma(_t15, _t41, -(_t13 * _t42));
        double _t70 = java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(dirZ, _t12, 1.0))));
        double _t72 = java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(_t1, _t12, 1.0))));
        double _t73 = java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, _t43)));
        double _t74 = java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t1, _t12, _t43)));
        return makeRotationLookAlong_lh_s4c0dc561_2(d, _t13, _t40, _t44, java.lang.Math.fma(_t31, _t39, -_t14), _t56, java.lang.Math.fma(dirY, _t12, _t57), java.lang.Math.fma(dirY, _t12, -_t57), Math.max(_t56, _t13), java.lang.Math.fma(_t32, _t39, _t59), java.lang.Math.fma(-_t32, _t39, _t59), java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(_t30, _t39, _t56)), _t70, 0.5 / java.lang.Math.sqrt(_t70), _t72, _t73, _t74, 0.5 / java.lang.Math.sqrt(_t73), 0.5 / java.lang.Math.sqrt(_t72), 0.5 / java.lang.Math.sqrt(_t74));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_lh_s4c0dc561_1_mulAdd(double dirY, double dirZ, DoubleDualQuatImpl d, double _t12, double _t30, double _t31, double _t32, double _t39, double _t1, double _t13, double _t14, double _t15, double _t40, double _t41, double _t42, double _t43, double _t44) {
        double _t56 = _t13 * _t40 - _t14 * _t41;
        double _t57 = _t14 * _t42 - _t15 * _t40;
        double _t59 = _t15 * _t41 - _t13 * _t42;
        double _t70 = _t13 * _t40 + (_t30 * _t39 + (dirZ * _t12 + 1.0) - _t14 * _t41);
        double _t72 = _t30 * _t39 + (_t14 * _t41 + (_t1 * _t12 + 1.0) - _t13 * _t40);
        double _t73 = dirZ * _t12 + (_t14 * _t41 + _t43 - _t13 * _t40);
        double _t74 = _t13 * _t40 + (_t1 * _t12 + _t43 - _t14 * _t41);
        return makeRotationLookAlong_lh_s4c0dc561_2(d, _t13, _t40, _t44, _t31 * _t39 - _t14, _t56, dirY * _t12 + _t57, dirY * _t12 - _t57, Math.max(_t56, _t13), _t32 * _t39 + _t59, _t59 - _t32 * _t39, dirZ * _t12 + (_t30 * _t39 + _t56), _t70, 0.5 / java.lang.Math.sqrt(_t70), _t72, _t73, _t74, 0.5 / java.lang.Math.sqrt(_t73), 0.5 / java.lang.Math.sqrt(_t72), 0.5 / java.lang.Math.sqrt(_t74));
    }

    /** Piece 3 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_lh_s4c0dc561_2(DoubleDualQuatImpl d, double _t13, double _t40, double _t44, double _t49, double _t56, double _t61, double _t62, double _t63, double _t66, double _t67, double _t69, double _t70, double _sp1, double _t72, double _t73, double _t74, double _sp3, double _sp4, double _sp2) {
        d.rX = _t69 > 0.0 ? _sp1 * _t62 : _t40 > _t63 ? 0.5 * java.lang.Math.sqrt(_t72) : _t56 > _t13 ? _sp2 * _t66 : _sp3 * _t44;
        d.rY = _t69 > 0.0 ? _sp1 * _t49 : _t40 > _t63 ? _sp4 * _t66 : _t56 > _t13 ? 0.5 * java.lang.Math.sqrt(_t74) : _sp3 * _t61;
        d.rZ = _t69 > 0.0 ? _sp1 * _t67 : _t40 > _t63 ? _sp4 * _t44 : _t56 > _t13 ? _sp2 * _t61 : 0.5 * java.lang.Math.sqrt(_t73);
        d.rW = _t69 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t70) : _t40 > _t63 ? _sp4 * _t62 : _t56 > _t13 ? _sp2 * _t49 : _sp3 * _t67;
        d.dX = 0.0;
        d.dY = 0.0;
        d.dZ = 0.0;
        d.dW = 0.0;
        return d;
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
        return makeRotationLookAlong_lh_degenerate_s76e68778_1_fma(epsilon, this, _t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(-_t24, _t18, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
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
        return makeRotationLookAlong_lh_degenerate_s76e68778_1_mulAdd(epsilon, this, _t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, 1.0 - _t24 * _t18, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_lh_degenerate_s76e68778_1_fma(double epsilon, DoubleDualQuatImpl d, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        double _t69 = java.lang.Math.fma(_t54, _t28, -(_t53 * _t27));
        double _t73 = java.lang.Math.fma(_t56, _t27, -(_t54 * _t26));
        return makeRotationLookAlong_lh_degenerate_s76e68778_2_fma(d, _t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), _t69, java.lang.Math.fma(_t53, _t26, -(_t56 * _t28)), Math.max(_t69, _t28), java.lang.Math.fma(_t22, _t24, _t73), java.lang.Math.fma(_t22, _t24, -_t73), java.lang.Math.fma(_t24, _t18, java.lang.Math.fma(_t52, _t49, _t69)), java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(_t24, _t18, 1.0)))));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_lh_degenerate_s76e68778_1_mulAdd(double epsilon, DoubleDualQuatImpl d, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        double _t69 = _t54 * _t28 - _t53 * _t27;
        double _t73 = _t56 * _t27 - _t54 * _t26;
        return makeRotationLookAlong_lh_degenerate_s76e68778_2_mulAdd(d, _t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t69, _t53 * _t26 - _t56 * _t28, Math.max(_t69, _t28), _t22 * _t24 + _t73, _t22 * _t24 - _t73, _t24 * _t18 + (_t52 * _t49 + _t69), _t54 * _t28 + (_t52 * _t49 + (_t24 * _t18 + 1.0) - _t53 * _t27));
    }

    /** Piece 3 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_lh_degenerate_s76e68778_2_fma(DoubleDualQuatImpl d, double _t18, double _t24, double _t27, double _t28, double _t32, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t74, double _t76, double _t77, double _t80, double _t81) {
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t81);
        double _t83 = java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t54, _t28, java.lang.Math.fma(_t53, _t27, _t32)));
        double _t84 = java.lang.Math.fma(_t24, _t18, java.lang.Math.fma(-_t54, _t28, java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t52, -_t49, 1.0))));
        double _t85 = java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t52, -_t49, _t32)));
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t84);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t83);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t85);
        double _t89 = java.lang.Math.fma(_t52, _t50, _t72);
        d.rX = _t80 > 0.0 ? _sp0 * _t77 : _t54 > _t74 ? 0.5 * java.lang.Math.sqrt(_t83) : _t69 > _t28 ? _sp1 * _t89 : _sp2 * _t57;
        d.rY = _t80 > 0.0 ? _sp0 * _t59 : _t54 > _t74 ? _sp3 * _t89 : _t69 > _t28 ? 0.5 * java.lang.Math.sqrt(_t85) : _sp2 * _t76;
        return makeRotationLookAlong_lh_degenerate_s76e68778_3(d, _t28, _t54, _t57, _t59, _t69, _t74, _t76, _t77, _t80, _t81, _sp0, _t84, _sp2, _sp3, _sp1, java.lang.Math.fma(-_t52, _t50, _t72));
    }

    /** Piece 3 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_lh_degenerate_s76e68778_2_mulAdd(DoubleDualQuatImpl d, double _t18, double _t24, double _t27, double _t28, double _t32, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t74, double _t76, double _t77, double _t80, double _t81) {
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t81);
        double _t83 = _t52 * _t49 + (_t53 * _t27 + _t32 - _t54 * _t28);
        double _t84 = _t24 * _t18 + (_t53 * _t27 + (1.0 - _t52 * _t49) - _t54 * _t28);
        double _t85 = _t54 * _t28 + (_t32 - _t52 * _t49 - _t53 * _t27);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t84);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t83);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t85);
        double _t89 = _t52 * _t50 + _t72;
        d.rX = _t80 > 0.0 ? _sp0 * _t77 : _t54 > _t74 ? 0.5 * java.lang.Math.sqrt(_t83) : _t69 > _t28 ? _sp1 * _t89 : _sp2 * _t57;
        d.rY = _t80 > 0.0 ? _sp0 * _t59 : _t54 > _t74 ? _sp3 * _t89 : _t69 > _t28 ? 0.5 * java.lang.Math.sqrt(_t85) : _sp2 * _t76;
        return makeRotationLookAlong_lh_degenerate_s76e68778_3(d, _t28, _t54, _t57, _t59, _t69, _t74, _t76, _t77, _t80, _t81, _sp0, _t84, _sp2, _sp3, _sp1, _t72 - _t52 * _t50);
    }

    /** Piece 4 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_lh_degenerate_s76e68778_3(DoubleDualQuatImpl d, double _t28, double _t54, double _t57, double _t59, double _t69, double _t74, double _t76, double _t77, double _t80, double _t81, double _sp0, double _t84, double _sp2, double _sp3, double _sp1, double _t90) {
        d.rZ = _t80 > 0.0 ? _sp0 * _t90 : _t54 > _t74 ? _sp3 * _t57 : _t69 > _t28 ? _sp1 * _t76 : 0.5 * java.lang.Math.sqrt(_t84);
        d.rW = _t80 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t81) : _t54 > _t74 ? _sp3 * _t77 : _t69 > _t28 ? _sp1 * _t59 : _sp2 * _t90;
        d.dX = 0.0;
        d.dY = 0.0;
        d.dZ = 0.0;
        d.dW = 0.0;
        return d;
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_rh_fma(Double3R dir, Double3R up, double epsilon) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        return makeRotationLookAlong_rh_fma(dirImpl.x, dirImpl.y, dirImpl.z, upImpl.x, upImpl.y, upImpl.z, epsilon);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_rh_mulAdd(Double3R dir, Double3R up, double epsilon) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        return makeRotationLookAlong_rh_mulAdd(dirImpl.x, dirImpl.y, dirImpl.z, upImpl.x, upImpl.y, upImpl.z, epsilon);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_rh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        double _t36 = java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33));
        if (!(_t36 > java.lang.Math.fma(epsilon + 5.048709793414476E-29, java.lang.Math.fma(_t8, _t8, _t36), 2.2250738585072014E-308))) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t40 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t41 = _t32 * _t40;
        return makeRotationLookAlong_rh_sf0b2d43c_1_fma(dirY, this, _t13, _t31, _t32, _t33, _t40, -dirZ, dirX * _t13, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0), _t41, _t31 * _t40, _t33 * _t40, java.lang.Math.fma(dirX, _t13, _t41));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleDualQuat makeRotationLookAlong_rh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        double _t36 = _t32 * _t32 + (_t31 * _t31 + _t33 * _t33);
        if (!(_t36 > (epsilon + 5.048709793414476E-29) * (_t8 * _t8 + _t36) + 2.2250738585072014E-308)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t40 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t41 = _t32 * _t40;
        return makeRotationLookAlong_rh_sf0b2d43c_1_mulAdd(dirY, this, _t13, _t31, _t32, _t33, _t40, -dirZ, dirX * _t13, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0, _t41, _t31 * _t40, _t33 * _t40, dirX * _t13 + _t41);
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
        return makeRotationLookAlong_rh_degenerate_sf59a41da_1_fma(epsilon, this, _t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(_t18, _t24, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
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
        return makeRotationLookAlong_rh_degenerate_sf59a41da_1_mulAdd(epsilon, this, _t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, _t18 * _t24 + 1.0, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_rh_degenerate_sf59a41da_1_fma(double epsilon, DoubleDualQuatImpl d, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        double _t69 = java.lang.Math.fma(_t53, _t27, _t54 * -_t28);
        double _t73 = java.lang.Math.fma(_t54, _t26, _t56 * -_t27);
        return makeRotationLookAlong_rh_degenerate_sbd49e209_2_fma(d, _t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), _t69, java.lang.Math.fma(_t56, _t28, _t53 * -_t26), Math.max(_t69, -_t28), java.lang.Math.fma(_t20, -_t24, _t73), -_t26 - _t73, java.lang.Math.fma(_t18, -_t24, java.lang.Math.fma(_t52, _t49, _t69)), java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t54, _t28, _t31))));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat makeRotationLookAlong_rh_degenerate_sf59a41da_1_mulAdd(double epsilon, DoubleDualQuatImpl d, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        double _t69 = _t53 * _t27 - _t54 * _t28;
        double _t73 = _t54 * _t26 - _t56 * _t27;
        return makeRotationLookAlong_rh_degenerate_sbd49e209_2_mulAdd(d, _t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t69, _t56 * _t28 - _t53 * _t26, Math.max(_t69, -_t28), _t73 - _t20 * _t24, -_t26 - _t73, _t52 * _t49 + _t69 - _t18 * _t24, _t52 * _t49 + (_t54 * _t28 + _t31 - _t53 * _t27));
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
    @Mutated public DoubleDualQuat makeRotationLookAlong(Double3R dir, Double3R up, double epsilon) { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dir, up, epsilon) : makeRotationLookAlong_rh_mulAdd(dir, up, epsilon); }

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
    @Mutated public DoubleDualQuat makeRotationLookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon) : makeRotationLookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon); }

    /**
     * Set this dual quaternion to a rotation of {@code angle} radians about the X axis.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return this
     */
    @Mutated public DoubleDualQuat makeRotationX(double angle) {
        double _t0 = 0.5 * angle;
        this.rX = Math.sinWithCos(_t0);
        this.rY = 0.0;
        this.rZ = 0.0;
        this.rW = Math.cosWithSin(_t0);
        this.dX = 0.0;
        this.dY = 0.0;
        this.dZ = 0.0;
        this.dW = 0.0;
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
        if (!org.joml2.internal.FmaSwitch.ON) return makeRotationXYZ_mulAdd(angleX, angleY, angleZ);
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
        this.rX = java.lang.Math.fma(_t9, _t5, _t10 * _t8);
        this.rY = java.lang.Math.fma(_t10, _t5, _t9 * -_t8);
        this.rZ = java.lang.Math.fma(_t11, _t5, _t12 * _t8);
        this.rW = java.lang.Math.fma(_t12, _t5, _t11 * -_t8);
        this.dX = 0.0;
        this.dY = 0.0;
        this.dZ = 0.0;
        this.dW = 0.0;
        return this;
    }

    /** {@code makeRotationXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat makeRotationXYZ_mulAdd(double angleX, double angleY, double angleZ) {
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
        this.rX = _t9 * _t5 + _t10 * _t8;
        this.rY = _t10 * _t5 - _t9 * _t8;
        this.rZ = _t11 * _t5 + _t12 * _t8;
        this.rW = _t12 * _t5 - _t11 * _t8;
        this.dX = 0.0;
        this.dY = 0.0;
        this.dZ = 0.0;
        this.dW = 0.0;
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
        if (!org.joml2.internal.FmaSwitch.ON) return makeRotationXZY_mulAdd(angleX, angleZ, angleY);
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
        this.rX = java.lang.Math.fma(_t9, _t5, -(_t10 * _t8));
        this.rY = java.lang.Math.fma(_t11, _t8, -(_t12 * _t5));
        this.rZ = java.lang.Math.fma(_t9, _t8, _t10 * _t5);
        this.rW = java.lang.Math.fma(_t12, _t8, _t11 * _t5);
        this.dX = 0.0;
        this.dY = 0.0;
        this.dZ = 0.0;
        this.dW = 0.0;
        return this;
    }

    /** {@code makeRotationXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat makeRotationXZY_mulAdd(double angleX, double angleZ, double angleY) {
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
        this.rX = _t9 * _t5 - _t10 * _t8;
        this.rY = _t11 * _t8 - _t12 * _t5;
        this.rZ = _t9 * _t8 + _t10 * _t5;
        this.rW = _t12 * _t8 + _t11 * _t5;
        this.dX = 0.0;
        this.dY = 0.0;
        this.dZ = 0.0;
        this.dW = 0.0;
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
        double _t0 = 0.5 * angle;
        this.rX = 0.0;
        this.rY = Math.sinWithCos(_t0);
        this.rZ = 0.0;
        this.rW = Math.cosWithSin(_t0);
        this.dX = 0.0;
        this.dY = 0.0;
        this.dZ = 0.0;
        this.dW = 0.0;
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
        if (!org.joml2.internal.FmaSwitch.ON) return makeRotationYXZ_mulAdd(angleY, angleX, angleZ);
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
        this.rX = java.lang.Math.fma(_t9, _t5, _t10 * _t8);
        this.rY = java.lang.Math.fma(_t10, _t5, -(_t9 * _t8));
        this.rZ = java.lang.Math.fma(_t11, _t8, -(_t12 * _t5));
        this.rW = java.lang.Math.fma(_t12, _t8, _t11 * _t5);
        this.dX = 0.0;
        this.dY = 0.0;
        this.dZ = 0.0;
        this.dW = 0.0;
        return this;
    }

    /** {@code makeRotationYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat makeRotationYXZ_mulAdd(double angleY, double angleX, double angleZ) {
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
        this.rX = _t9 * _t5 + _t10 * _t8;
        this.rY = _t10 * _t5 - _t9 * _t8;
        this.rZ = _t11 * _t8 - _t12 * _t5;
        this.rW = _t12 * _t8 + _t11 * _t5;
        this.dX = 0.0;
        this.dY = 0.0;
        this.dZ = 0.0;
        this.dW = 0.0;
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
        if (!org.joml2.internal.FmaSwitch.ON) return makeRotationYZX_mulAdd(angleY, angleZ, angleX);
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
        this.rX = java.lang.Math.fma(_t9, _t5, _t10 * _t8);
        this.rY = java.lang.Math.fma(_t11, _t5, _t12 * _t8);
        this.rZ = java.lang.Math.fma(_t12, _t5, _t11 * -_t8);
        this.rW = java.lang.Math.fma(_t10, _t5, _t9 * -_t8);
        this.dX = 0.0;
        this.dY = 0.0;
        this.dZ = 0.0;
        this.dW = 0.0;
        return this;
    }

    /** {@code makeRotationYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat makeRotationYZX_mulAdd(double angleY, double angleZ, double angleX) {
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
        this.rX = _t9 * _t5 + _t10 * _t8;
        this.rY = _t11 * _t5 + _t12 * _t8;
        this.rZ = _t12 * _t5 - _t11 * _t8;
        this.rW = _t10 * _t5 - _t9 * _t8;
        this.dX = 0.0;
        this.dY = 0.0;
        this.dZ = 0.0;
        this.dW = 0.0;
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
        double _t0 = 0.5 * angle;
        this.rX = 0.0;
        this.rY = 0.0;
        this.rZ = Math.sinWithCos(_t0);
        this.rW = Math.cosWithSin(_t0);
        this.dX = 0.0;
        this.dY = 0.0;
        this.dZ = 0.0;
        this.dW = 0.0;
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
        if (!org.joml2.internal.FmaSwitch.ON) return makeRotationZXY_mulAdd(angleZ, angleX, angleY);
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
        this.rX = java.lang.Math.fma(_t9, _t5, _t10 * -_t8);
        this.rY = java.lang.Math.fma(_t11, _t5, _t12 * _t8);
        this.rZ = java.lang.Math.fma(_t9, _t8, _t10 * _t5);
        this.rW = java.lang.Math.fma(_t12, _t5, _t11 * -_t8);
        this.dX = 0.0;
        this.dY = 0.0;
        this.dZ = 0.0;
        this.dW = 0.0;
        return this;
    }

    /** {@code makeRotationZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat makeRotationZXY_mulAdd(double angleZ, double angleX, double angleY) {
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
        this.rX = _t9 * _t5 - _t10 * _t8;
        this.rY = _t11 * _t5 + _t12 * _t8;
        this.rZ = _t9 * _t8 + _t10 * _t5;
        this.rW = _t12 * _t5 - _t11 * _t8;
        this.dX = 0.0;
        this.dY = 0.0;
        this.dZ = 0.0;
        this.dW = 0.0;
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
        if (!org.joml2.internal.FmaSwitch.ON) return makeRotationZYX_mulAdd(angleZ, angleY, angleX);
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
        this.rX = java.lang.Math.fma(_t9, _t5, -(_t10 * _t8));
        this.rY = java.lang.Math.fma(_t11, _t8, _t12 * _t5);
        this.rZ = java.lang.Math.fma(_t12, _t8, -(_t11 * _t5));
        this.rW = java.lang.Math.fma(_t10, _t5, _t9 * _t8);
        this.dX = 0.0;
        this.dY = 0.0;
        this.dZ = 0.0;
        this.dW = 0.0;
        return this;
    }

    /** {@code makeRotationZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat makeRotationZYX_mulAdd(double angleZ, double angleY, double angleX) {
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
        this.rX = _t9 * _t5 - _t10 * _t8;
        this.rY = _t11 * _t8 + _t12 * _t5;
        this.rZ = _t12 * _t8 - _t11 * _t5;
        this.rW = _t10 * _t5 + _t9 * _t8;
        this.dX = 0.0;
        this.dY = 0.0;
        this.dZ = 0.0;
        this.dW = 0.0;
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
        DoubleQuatImpl rotationImpl = (DoubleQuatImpl) rotation;
        double rotationX = rotationImpl.x;
        double rotationY = rotationImpl.y;
        double rotationZ = rotationImpl.z;
        double rotationW = rotationImpl.w;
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
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _rd0 = this.rX;
        double _rd1 = this.rY;
        double _rd2 = this.rZ;
        double _rd3 = this.dX;
        double _rd4 = this.dY;
        double _rd5 = this.dZ;
        d.rX = java.lang.Math.fma(rotationX, this.rW, rotationW * _rd0) + java.lang.Math.fma(rotationY, _rd2, -rotationZ * _rd1);
        d.rY = java.lang.Math.fma(rotationY, this.rW, rotationZ * _rd0) + java.lang.Math.fma(rotationW, _rd1, -rotationX * _rd2);
        d.rZ = java.lang.Math.fma(rotationX, _rd1, rotationW * _rd2) + java.lang.Math.fma(rotationZ, this.rW, -rotationY * _rd0);
        d.rW = java.lang.Math.fma(rotationW, this.rW, -rotationX * _rd0) - java.lang.Math.fma(rotationY, _rd1, rotationZ * _rd2);
        d.dX = java.lang.Math.fma(rotationX, this.dW, rotationW * _rd3) + java.lang.Math.fma(rotationY, _rd5, -rotationZ * _rd4);
        d.dY = java.lang.Math.fma(rotationY, this.dW, rotationZ * _rd3) + java.lang.Math.fma(rotationW, _rd4, -rotationX * _rd5);
        d.dZ = java.lang.Math.fma(rotationX, _rd4, rotationW * _rd5) + java.lang.Math.fma(rotationZ, this.dW, -rotationY * _rd3);
        d.dW = java.lang.Math.fma(rotationW, this.dW, -rotationX * _rd3) - java.lang.Math.fma(rotationY, _rd4, rotationZ * _rd5);
        return d;
    }

    /** {@code preRotate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat preRotate_mulAdd(double rotationX, double rotationY, double rotationZ, double rotationW, @Mutated DoubleDualQuat dest) {
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _rd0 = this.rX;
        double _rd1 = this.rY;
        double _rd2 = this.rZ;
        double _rd3 = this.dX;
        double _rd4 = this.dY;
        double _rd5 = this.dZ;
        d.rX = rotationX * this.rW + rotationW * _rd0 + (rotationY * _rd2 - rotationZ * _rd1);
        d.rY = rotationY * this.rW + rotationZ * _rd0 + (rotationW * _rd1 - rotationX * _rd2);
        d.rZ = rotationX * _rd1 + rotationW * _rd2 + (rotationZ * this.rW - rotationY * _rd0);
        d.rW = rotationW * this.rW - rotationX * _rd0 - (rotationY * _rd1 + rotationZ * _rd2);
        d.dX = rotationX * this.dW + rotationW * _rd3 + (rotationY * _rd5 - rotationZ * _rd4);
        d.dY = rotationY * this.dW + rotationZ * _rd3 + (rotationW * _rd4 - rotationX * _rd5);
        d.dZ = rotationX * _rd4 + rotationW * _rd5 + (rotationZ * this.dW - rotationY * _rd3);
        d.dW = rotationW * this.dW - rotationX * _rd3 - (rotationY * _rd4 + rotationZ * _rd5);
        return d;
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
        DoubleQuatImpl rotationImpl = (DoubleQuatImpl) rotation;
        double rotationX = rotationImpl.x;
        double rotationY = rotationImpl.y;
        double rotationZ = rotationImpl.z;
        double rotationW = rotationImpl.w;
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
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _rd0 = this.rX;
        double _rd1 = this.rY;
        double _rd2 = this.rZ;
        double _rd3 = this.dX;
        double _rd4 = this.dY;
        double _rd5 = this.dZ;
        d.rX = java.lang.Math.fma(rotationX, this.rW, rotationW * _rd0) + java.lang.Math.fma(rotationZ, _rd1, -rotationY * _rd2);
        d.rY = java.lang.Math.fma(rotationX, _rd2, rotationW * _rd1) + java.lang.Math.fma(rotationY, this.rW, -rotationZ * _rd0);
        d.rZ = java.lang.Math.fma(rotationY, _rd0, rotationZ * this.rW) + java.lang.Math.fma(rotationW, _rd2, -rotationX * _rd1);
        d.rW = java.lang.Math.fma(rotationW, this.rW, -rotationX * _rd0) - java.lang.Math.fma(rotationY, _rd1, rotationZ * _rd2);
        d.dX = java.lang.Math.fma(rotationX, this.dW, rotationW * _rd3) + java.lang.Math.fma(rotationZ, _rd4, -rotationY * _rd5);
        d.dY = java.lang.Math.fma(rotationX, _rd5, rotationW * _rd4) + java.lang.Math.fma(rotationY, this.dW, -rotationZ * _rd3);
        d.dZ = java.lang.Math.fma(rotationY, _rd3, rotationZ * this.dW) + java.lang.Math.fma(rotationW, _rd5, -rotationX * _rd4);
        d.dW = java.lang.Math.fma(rotationW, this.dW, -rotationX * _rd3) - java.lang.Math.fma(rotationY, _rd4, rotationZ * _rd5);
        return d;
    }

    /** {@code rotate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotate_mulAdd(double rotationX, double rotationY, double rotationZ, double rotationW, @Mutated DoubleDualQuat dest) {
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _rd0 = this.rX;
        double _rd1 = this.rY;
        double _rd2 = this.rZ;
        double _rd3 = this.dX;
        double _rd4 = this.dY;
        double _rd5 = this.dZ;
        d.rX = rotationX * this.rW + rotationW * _rd0 + (rotationZ * _rd1 - rotationY * _rd2);
        d.rY = rotationX * _rd2 + rotationW * _rd1 + (rotationY * this.rW - rotationZ * _rd0);
        d.rZ = rotationY * _rd0 + rotationZ * this.rW + (rotationW * _rd2 - rotationX * _rd1);
        d.rW = rotationW * this.rW - rotationX * _rd0 - (rotationY * _rd1 + rotationZ * _rd2);
        d.dX = rotationX * this.dW + rotationW * _rd3 + (rotationZ * _rd4 - rotationY * _rd5);
        d.dY = rotationX * _rd5 + rotationW * _rd4 + (rotationY * this.dW - rotationZ * _rd3);
        d.dZ = rotationY * _rd3 + rotationZ * this.dW + (rotationW * _rd5 - rotationX * _rd4);
        d.dW = rotationW * this.dW - rotationX * _rd3 - (rotationY * _rd4 + rotationZ * _rd5);
        return d;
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
        Double3Impl axisImpl = (Double3Impl) axis;
        double axisX = axisImpl.x;
        double axisY = axisImpl.y;
        double axisZ = axisImpl.z;
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return rotateX(axisX * angle, dest);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return rotateY(axisY * angle, dest);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return rotateZ(axisZ * angle, dest);
        if (!org.joml2.internal.FmaSwitch.ON) return rotateAxis_mulAdd(angle, axisX, axisY, axisZ, dest);
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _r0 = this.rX;
        double _r1 = this.rW;
        double _r2 = this.rY;
        double _r3 = this.rZ;
        double _r4 = this.dX;
        double _r5 = this.dW;
        double _r6 = this.dY;
        double _r7 = this.dZ;
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        rotateAxis_s42f2628b_c0_fma(d, _r0, _t1, axisX, _r1, axisZ, _r2, axisY, _r3, _t2);
        rotateAxis_s42f2628b_c1_fma(d, _r4, _t1, axisX, _r5, axisZ, _r6, axisY, _r7, _t2);
        return d;
    }

    /** Private store group 0 of {@code rotateAxis}: computes and stores it; reached only through it. */
    private void rotateAxis_s42f2628b_c0_fma(DoubleDualQuatImpl _dst, double _r0, double _t1, double axisX, double _r1, double axisZ, double _r2, double axisY, double _r3, double _t2) {
        _dst.rX = java.lang.Math.fma(_r0, _t1, java.lang.Math.fma(axisX, _r1, java.lang.Math.fma(axisZ, _r2, -axisY * _r3)) * _t2);
        _dst.rY = java.lang.Math.fma(_r2, _t1, java.lang.Math.fma(axisY, _r1, java.lang.Math.fma(axisX, _r3, -axisZ * _r0)) * _t2);
        _dst.rZ = java.lang.Math.fma(_r3, _t1, java.lang.Math.fma(axisZ, _r1, java.lang.Math.fma(axisY, _r0, -axisX * _r2)) * _t2);
        _dst.rW = java.lang.Math.fma(_r1, _t1, -java.lang.Math.fma(axisZ, _r3, java.lang.Math.fma(axisX, _r0, axisY * _r2)) * _t2);
    }

    /** Private store group 1 of {@code rotateAxis}: computes and stores it; reached only through it. */
    private void rotateAxis_s42f2628b_c1_fma(DoubleDualQuatImpl _dst, double _r4, double _t1, double axisX, double _r5, double axisZ, double _r6, double axisY, double _r7, double _t2) {
        _dst.dX = java.lang.Math.fma(_r4, _t1, java.lang.Math.fma(axisX, _r5, java.lang.Math.fma(axisZ, _r6, -axisY * _r7)) * _t2);
        _dst.dY = java.lang.Math.fma(_r6, _t1, java.lang.Math.fma(axisY, _r5, java.lang.Math.fma(axisX, _r7, -axisZ * _r4)) * _t2);
        _dst.dZ = java.lang.Math.fma(_r7, _t1, java.lang.Math.fma(axisZ, _r5, java.lang.Math.fma(axisY, _r4, -axisX * _r6)) * _t2);
        _dst.dW = java.lang.Math.fma(_r5, _t1, -java.lang.Math.fma(axisZ, _r7, java.lang.Math.fma(axisX, _r4, axisY * _r6)) * _t2);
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
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _r0 = this.rX;
        double _r1 = this.rW;
        double _r2 = this.rY;
        double _r3 = this.rZ;
        double _r4 = this.dX;
        double _r5 = this.dW;
        double _r6 = this.dY;
        double _r7 = this.dZ;
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        rotateAxis_s42f2628b_c0_fma(d, _r0, _t1, axisX, _r1, axisZ, _r2, axisY, _r3, _t2);
        rotateAxis_s42f2628b_c1_fma(d, _r4, _t1, axisX, _r5, axisZ, _r6, axisY, _r7, _t2);
        return d;
    }

    /** {@code rotateAxis} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateAxis_mulAdd(double angle, double axisX, double axisY, double axisZ, @Mutated DoubleDualQuat dest) {
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _r0 = this.rX;
        double _r1 = this.rW;
        double _r2 = this.rY;
        double _r3 = this.rZ;
        double _r4 = this.dX;
        double _r5 = this.dW;
        double _r6 = this.dY;
        double _r7 = this.dZ;
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        d.rX = _r0 * _t1 + (axisX * _r1 + (axisZ * _r2 - axisY * _r3)) * _t2;
        d.rY = _r2 * _t1 + (axisY * _r1 + (axisX * _r3 - axisZ * _r0)) * _t2;
        d.rZ = _r3 * _t1 + (axisZ * _r1 + (axisY * _r0 - axisX * _r2)) * _t2;
        d.rW = _r1 * _t1 - (axisZ * _r3 + (axisX * _r0 + axisY * _r2)) * _t2;
        d.dX = _r4 * _t1 + (axisX * _r5 + (axisZ * _r6 - axisY * _r7)) * _t2;
        d.dY = _r6 * _t1 + (axisY * _r5 + (axisX * _r7 - axisZ * _r4)) * _t2;
        d.dZ = _r7 * _t1 + (axisZ * _r5 + (axisY * _r4 - axisX * _r6)) * _t2;
        d.dW = _r5 * _t1 - (axisZ * _r7 + (axisX * _r4 + axisY * _r6)) * _t2;
        return d;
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
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        double _rd0 = this.rX;
        double _rd1 = this.rY;
        double _rd2 = this.dX;
        double _rd3 = this.dY;
        d.rX = java.lang.Math.fma(_rd0, _t1, this.rW * _t2);
        d.rY = java.lang.Math.fma(_rd1, _t1, this.rZ * _t2);
        d.rZ = java.lang.Math.fma(this.rZ, _t1, -(_rd1 * _t2));
        d.rW = java.lang.Math.fma(this.rW, _t1, -(_rd0 * _t2));
        d.dX = java.lang.Math.fma(_rd2, _t1, this.dW * _t2);
        d.dY = java.lang.Math.fma(_rd3, _t1, this.dZ * _t2);
        d.dZ = java.lang.Math.fma(this.dZ, _t1, -(_rd3 * _t2));
        d.dW = java.lang.Math.fma(this.dW, _t1, -(_rd2 * _t2));
        return d;
    }

    /** {@code rotateX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateX_mulAdd(double angle, @Mutated DoubleDualQuat dest) {
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        double _rd0 = this.rX;
        double _rd1 = this.rY;
        double _rd2 = this.dX;
        double _rd3 = this.dY;
        d.rX = _rd0 * _t1 + this.rW * _t2;
        d.rY = _rd1 * _t1 + this.rZ * _t2;
        d.rZ = this.rZ * _t1 - _rd1 * _t2;
        d.rW = this.rW * _t1 - _rd0 * _t2;
        d.dX = _rd2 * _t1 + this.dW * _t2;
        d.dY = _rd3 * _t1 + this.dZ * _t2;
        d.dZ = this.dZ * _t1 - _rd3 * _t2;
        d.dW = this.dW * _t1 - _rd2 * _t2;
        return d;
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
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _r0 = this.rX;
        double _r1 = this.rW;
        double _r2 = this.rY;
        double _r3 = this.rZ;
        double _r4 = this.dX;
        double _r5 = this.dW;
        double _r6 = this.dY;
        double _r7 = this.dZ;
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
        d.rX = java.lang.Math.fma(_r0, _t21, _r1 * _t19) + java.lang.Math.fma(_r2, _t20, -(_r3 * _t22));
        return rotateXYZ_sf95923e6_1_fma(d, _r0, _r1, _r2, _r3, _r4, _r5, _r6, _r7, _t19, _t20, _t21, _t22);
    }

    /** {@code rotateXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateXYZ_mulAdd(double angleX, double angleY, double angleZ, @Mutated DoubleDualQuat dest) {
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _r0 = this.rX;
        double _r1 = this.rW;
        double _r2 = this.rY;
        double _r3 = this.rZ;
        double _r4 = this.dX;
        double _r5 = this.dW;
        double _r6 = this.dY;
        double _r7 = this.dZ;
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
        d.rX = _r0 * _t21 + _r1 * _t19 + (_r2 * _t20 - _r3 * _t22);
        return rotateXYZ_sf95923e6_1_mulAdd(d, _r0, _r1, _r2, _r3, _r4, _r5, _r6, _r7, _t19, _t20, _t21, _t22);
    }

    /** Piece 2 of {@code rotateXYZ}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat rotateXYZ_sf95923e6_1_fma(DoubleDualQuatImpl d, double _r0, double _r1, double _r2, double _r3, double _r4, double _r5, double _r6, double _r7, double _t19, double _t20, double _t21, double _t22) {
        d.rY = java.lang.Math.fma(_r2, _t21, _r3 * _t19) + java.lang.Math.fma(_r1, _t22, -_r0 * _t20);
        d.rZ = java.lang.Math.fma(_r0, _t22, _r1 * _t20) + java.lang.Math.fma(_r3, _t21, -(_r2 * _t19));
        d.rW = java.lang.Math.fma(_r1, _t21, -_r0 * _t19) - java.lang.Math.fma(_r2, _t22, _r3 * _t20);
        d.dX = java.lang.Math.fma(_r4, _t21, _r5 * _t19) + java.lang.Math.fma(_r6, _t20, -(_r7 * _t22));
        d.dY = java.lang.Math.fma(_r6, _t21, _r7 * _t19) + java.lang.Math.fma(_r5, _t22, -_r4 * _t20);
        d.dZ = java.lang.Math.fma(_r4, _t22, _r5 * _t20) + java.lang.Math.fma(_r7, _t21, -(_r6 * _t19));
        d.dW = java.lang.Math.fma(_r5, _t21, -_r4 * _t19) - java.lang.Math.fma(_r6, _t22, _r7 * _t20);
        return d;
    }

    /** Piece 2 of {@code rotateXYZ}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat rotateXYZ_sf95923e6_1_mulAdd(DoubleDualQuatImpl d, double _r0, double _r1, double _r2, double _r3, double _r4, double _r5, double _r6, double _r7, double _t19, double _t20, double _t21, double _t22) {
        d.rY = _r2 * _t21 + _r3 * _t19 + (_r1 * _t22 - _r0 * _t20);
        d.rZ = _r0 * _t22 + _r1 * _t20 + (_r3 * _t21 - _r2 * _t19);
        d.rW = _r1 * _t21 - _r0 * _t19 - (_r2 * _t22 + _r3 * _t20);
        d.dX = _r4 * _t21 + _r5 * _t19 + (_r6 * _t20 - _r7 * _t22);
        d.dY = _r6 * _t21 + _r7 * _t19 + (_r5 * _t22 - _r4 * _t20);
        d.dZ = _r4 * _t22 + _r5 * _t20 + (_r7 * _t21 - _r6 * _t19);
        d.dW = _r5 * _t21 - _r4 * _t19 - (_r6 * _t22 + _r7 * _t20);
        return d;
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
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _r0 = this.rX;
        double _r1 = this.rW;
        double _r2 = this.rY;
        double _r3 = this.rZ;
        double _r4 = this.dX;
        double _r5 = this.dW;
        double _r6 = this.dY;
        double _r7 = this.dZ;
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
        d.rX = java.lang.Math.fma(_r0, _t19, _r1 * _t21) + java.lang.Math.fma(_r2, _t20, -(_r3 * _t22));
        return rotateXZY_s82778362_1_fma(d, _r0, _r1, _r2, _r3, _r4, _r5, _r6, _r7, _t19, _t20, _t21, _t22);
    }

    /** {@code rotateXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateXZY_mulAdd(double angleX, double angleZ, double angleY, @Mutated DoubleDualQuat dest) {
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _r0 = this.rX;
        double _r1 = this.rW;
        double _r2 = this.rY;
        double _r3 = this.rZ;
        double _r4 = this.dX;
        double _r5 = this.dW;
        double _r6 = this.dY;
        double _r7 = this.dZ;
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
        d.rX = _r0 * _t19 + _r1 * _t21 + (_r2 * _t20 - _r3 * _t22);
        return rotateXZY_s82778362_1_mulAdd(d, _r0, _r1, _r2, _r3, _r4, _r5, _r6, _r7, _t19, _t20, _t21, _t22);
    }

    /** Piece 2 of {@code rotateXZY}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat rotateXZY_s82778362_1_fma(DoubleDualQuatImpl d, double _r0, double _r1, double _r2, double _r3, double _r4, double _r5, double _r6, double _r7, double _t19, double _t20, double _t21, double _t22) {
        d.rY = java.lang.Math.fma(_r2, _t19, _r3 * _t21) + java.lang.Math.fma(_r1, _t22, -_r0 * _t20);
        d.rZ = java.lang.Math.fma(_r0, _t22, _r1 * _t20) + java.lang.Math.fma(_r3, _t19, -(_r2 * _t21));
        d.rW = java.lang.Math.fma(_r1, _t19, -_r0 * _t21) - java.lang.Math.fma(_r2, _t22, _r3 * _t20);
        d.dX = java.lang.Math.fma(_r4, _t19, _r5 * _t21) + java.lang.Math.fma(_r6, _t20, -(_r7 * _t22));
        d.dY = java.lang.Math.fma(_r6, _t19, _r7 * _t21) + java.lang.Math.fma(_r5, _t22, -_r4 * _t20);
        d.dZ = java.lang.Math.fma(_r4, _t22, _r5 * _t20) + java.lang.Math.fma(_r7, _t19, -(_r6 * _t21));
        d.dW = java.lang.Math.fma(_r5, _t19, -_r4 * _t21) - java.lang.Math.fma(_r6, _t22, _r7 * _t20);
        return d;
    }

    /** Piece 2 of {@code rotateXZY}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat rotateXZY_s82778362_1_mulAdd(DoubleDualQuatImpl d, double _r0, double _r1, double _r2, double _r3, double _r4, double _r5, double _r6, double _r7, double _t19, double _t20, double _t21, double _t22) {
        d.rY = _r2 * _t19 + _r3 * _t21 + (_r1 * _t22 - _r0 * _t20);
        d.rZ = _r0 * _t22 + _r1 * _t20 + (_r3 * _t19 - _r2 * _t21);
        d.rW = _r1 * _t19 - _r0 * _t21 - (_r2 * _t22 + _r3 * _t20);
        d.dX = _r4 * _t19 + _r5 * _t21 + (_r6 * _t20 - _r7 * _t22);
        d.dY = _r6 * _t19 + _r7 * _t21 + (_r5 * _t22 - _r4 * _t20);
        d.dZ = _r4 * _t22 + _r5 * _t20 + (_r7 * _t19 - _r6 * _t21);
        d.dW = _r5 * _t19 - _r4 * _t21 - (_r6 * _t22 + _r7 * _t20);
        return d;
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
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        double _rd0 = this.rX;
        double _rd1 = this.rY;
        double _rd2 = this.dX;
        double _rd3 = this.dY;
        d.rX = java.lang.Math.fma(_rd0, _t1, -(this.rZ * _t2));
        d.rY = java.lang.Math.fma(_rd1, _t1, this.rW * _t2);
        d.rZ = java.lang.Math.fma(_rd0, _t2, this.rZ * _t1);
        d.rW = java.lang.Math.fma(this.rW, _t1, -(_rd1 * _t2));
        d.dX = java.lang.Math.fma(_rd2, _t1, -(this.dZ * _t2));
        d.dY = java.lang.Math.fma(_rd3, _t1, this.dW * _t2);
        d.dZ = java.lang.Math.fma(_rd2, _t2, this.dZ * _t1);
        d.dW = java.lang.Math.fma(this.dW, _t1, -(_rd3 * _t2));
        return d;
    }

    /** {@code rotateY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateY_mulAdd(double angle, @Mutated DoubleDualQuat dest) {
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        double _rd0 = this.rX;
        double _rd1 = this.rY;
        double _rd2 = this.dX;
        double _rd3 = this.dY;
        d.rX = _rd0 * _t1 - this.rZ * _t2;
        d.rY = _rd1 * _t1 + this.rW * _t2;
        d.rZ = _rd0 * _t2 + this.rZ * _t1;
        d.rW = this.rW * _t1 - _rd1 * _t2;
        d.dX = _rd2 * _t1 - this.dZ * _t2;
        d.dY = _rd3 * _t1 + this.dW * _t2;
        d.dZ = _rd2 * _t2 + this.dZ * _t1;
        d.dW = this.dW * _t1 - _rd3 * _t2;
        return d;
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
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _r0 = this.rX;
        double _r1 = this.rW;
        double _r2 = this.rY;
        double _r3 = this.rZ;
        double _r4 = this.dX;
        double _r5 = this.dW;
        double _r6 = this.dY;
        double _r7 = this.dZ;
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
        d.rX = java.lang.Math.fma(_r0, _t19, _r1 * _t20) + java.lang.Math.fma(_r2, _t21, -(_r3 * _t22));
        return rotateYXZ_se2acb55a_1_fma(d, _r0, _r1, _r2, _r3, _r4, _r5, _r6, _r7, _t19, _t20, _t21, _t22);
    }

    /** {@code rotateYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateYXZ_mulAdd(double angleY, double angleX, double angleZ, @Mutated DoubleDualQuat dest) {
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _r0 = this.rX;
        double _r1 = this.rW;
        double _r2 = this.rY;
        double _r3 = this.rZ;
        double _r4 = this.dX;
        double _r5 = this.dW;
        double _r6 = this.dY;
        double _r7 = this.dZ;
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
        d.rX = _r0 * _t19 + _r1 * _t20 + (_r2 * _t21 - _r3 * _t22);
        return rotateYXZ_se2acb55a_1_mulAdd(d, _r0, _r1, _r2, _r3, _r4, _r5, _r6, _r7, _t19, _t20, _t21, _t22);
    }

    /** Piece 2 of {@code rotateYXZ}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat rotateYXZ_se2acb55a_1_fma(DoubleDualQuatImpl d, double _r0, double _r1, double _r2, double _r3, double _r4, double _r5, double _r6, double _r7, double _t19, double _t20, double _t21, double _t22) {
        d.rY = java.lang.Math.fma(_r2, _t19, _r3 * _t20) + java.lang.Math.fma(_r1, _t22, -_r0 * _t21);
        d.rZ = java.lang.Math.fma(_r0, _t22, _r1 * _t21) + java.lang.Math.fma(_r3, _t19, -(_r2 * _t20));
        d.rW = java.lang.Math.fma(_r1, _t19, -_r0 * _t20) - java.lang.Math.fma(_r2, _t22, _r3 * _t21);
        d.dX = java.lang.Math.fma(_r4, _t19, _r5 * _t20) + java.lang.Math.fma(_r6, _t21, -(_r7 * _t22));
        d.dY = java.lang.Math.fma(_r6, _t19, _r7 * _t20) + java.lang.Math.fma(_r5, _t22, -_r4 * _t21);
        d.dZ = java.lang.Math.fma(_r4, _t22, _r5 * _t21) + java.lang.Math.fma(_r7, _t19, -(_r6 * _t20));
        d.dW = java.lang.Math.fma(_r5, _t19, -_r4 * _t20) - java.lang.Math.fma(_r6, _t22, _r7 * _t21);
        return d;
    }

    /** Piece 2 of {@code rotateYXZ}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat rotateYXZ_se2acb55a_1_mulAdd(DoubleDualQuatImpl d, double _r0, double _r1, double _r2, double _r3, double _r4, double _r5, double _r6, double _r7, double _t19, double _t20, double _t21, double _t22) {
        d.rY = _r2 * _t19 + _r3 * _t20 + (_r1 * _t22 - _r0 * _t21);
        d.rZ = _r0 * _t22 + _r1 * _t21 + (_r3 * _t19 - _r2 * _t20);
        d.rW = _r1 * _t19 - _r0 * _t20 - (_r2 * _t22 + _r3 * _t21);
        d.dX = _r4 * _t19 + _r5 * _t20 + (_r6 * _t21 - _r7 * _t22);
        d.dY = _r6 * _t19 + _r7 * _t20 + (_r5 * _t22 - _r4 * _t21);
        d.dZ = _r4 * _t22 + _r5 * _t21 + (_r7 * _t19 - _r6 * _t20);
        d.dW = _r5 * _t19 - _r4 * _t20 - (_r6 * _t22 + _r7 * _t21);
        return d;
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
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _r0 = this.rX;
        double _r1 = this.rW;
        double _r2 = this.rY;
        double _r3 = this.rZ;
        double _r4 = this.dX;
        double _r5 = this.dW;
        double _r6 = this.dY;
        double _r7 = this.dZ;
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
        d.rX = java.lang.Math.fma(_r0, _t21, _r1 * _t19) + java.lang.Math.fma(_r2, _t22, -(_r3 * _t20));
        return rotateYZX_s483bd26a_1_fma(d, _r0, _r1, _r2, _r3, _r4, _r5, _r6, _r7, _t19, _t20, _t21, _t22);
    }

    /** {@code rotateYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateYZX_mulAdd(double angleY, double angleZ, double angleX, @Mutated DoubleDualQuat dest) {
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _r0 = this.rX;
        double _r1 = this.rW;
        double _r2 = this.rY;
        double _r3 = this.rZ;
        double _r4 = this.dX;
        double _r5 = this.dW;
        double _r6 = this.dY;
        double _r7 = this.dZ;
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
        d.rX = _r0 * _t21 + _r1 * _t19 + (_r2 * _t22 - _r3 * _t20);
        return rotateYZX_s483bd26a_1_mulAdd(d, _r0, _r1, _r2, _r3, _r4, _r5, _r6, _r7, _t19, _t20, _t21, _t22);
    }

    /** Piece 2 of {@code rotateYZX}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat rotateYZX_s483bd26a_1_fma(DoubleDualQuatImpl d, double _r0, double _r1, double _r2, double _r3, double _r4, double _r5, double _r6, double _r7, double _t19, double _t20, double _t21, double _t22) {
        d.rY = java.lang.Math.fma(_r2, _t21, _r3 * _t19) + java.lang.Math.fma(_r1, _t20, -_r0 * _t22);
        d.rZ = java.lang.Math.fma(_r0, _t20, _r1 * _t22) + java.lang.Math.fma(_r3, _t21, -(_r2 * _t19));
        d.rW = java.lang.Math.fma(_r1, _t21, -_r0 * _t19) - java.lang.Math.fma(_r2, _t20, _r3 * _t22);
        d.dX = java.lang.Math.fma(_r4, _t21, _r5 * _t19) + java.lang.Math.fma(_r6, _t22, -(_r7 * _t20));
        d.dY = java.lang.Math.fma(_r6, _t21, _r7 * _t19) + java.lang.Math.fma(_r5, _t20, -_r4 * _t22);
        d.dZ = java.lang.Math.fma(_r4, _t20, _r5 * _t22) + java.lang.Math.fma(_r7, _t21, -(_r6 * _t19));
        d.dW = java.lang.Math.fma(_r5, _t21, -_r4 * _t19) - java.lang.Math.fma(_r6, _t20, _r7 * _t22);
        return d;
    }

    /** Piece 2 of {@code rotateYZX}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat rotateYZX_s483bd26a_1_mulAdd(DoubleDualQuatImpl d, double _r0, double _r1, double _r2, double _r3, double _r4, double _r5, double _r6, double _r7, double _t19, double _t20, double _t21, double _t22) {
        d.rY = _r2 * _t21 + _r3 * _t19 + (_r1 * _t20 - _r0 * _t22);
        d.rZ = _r0 * _t20 + _r1 * _t22 + (_r3 * _t21 - _r2 * _t19);
        d.rW = _r1 * _t21 - _r0 * _t19 - (_r2 * _t20 + _r3 * _t22);
        d.dX = _r4 * _t21 + _r5 * _t19 + (_r6 * _t22 - _r7 * _t20);
        d.dY = _r6 * _t21 + _r7 * _t19 + (_r5 * _t20 - _r4 * _t22);
        d.dZ = _r4 * _t20 + _r5 * _t22 + (_r7 * _t21 - _r6 * _t19);
        d.dW = _r5 * _t21 - _r4 * _t19 - (_r6 * _t20 + _r7 * _t22);
        return d;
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
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        double _rd0 = this.rX;
        double _rd1 = this.rZ;
        double _rd2 = this.dX;
        double _rd3 = this.dZ;
        d.rX = java.lang.Math.fma(_rd0, _t1, this.rY * _t2);
        d.rY = java.lang.Math.fma(this.rY, _t1, -(_rd0 * _t2));
        d.rZ = java.lang.Math.fma(_rd1, _t1, this.rW * _t2);
        d.rW = java.lang.Math.fma(this.rW, _t1, -(_rd1 * _t2));
        d.dX = java.lang.Math.fma(_rd2, _t1, this.dY * _t2);
        d.dY = java.lang.Math.fma(this.dY, _t1, -(_rd2 * _t2));
        d.dZ = java.lang.Math.fma(_rd3, _t1, this.dW * _t2);
        d.dW = java.lang.Math.fma(this.dW, _t1, -(_rd3 * _t2));
        return d;
    }

    /** {@code rotateZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateZ_mulAdd(double angle, @Mutated DoubleDualQuat dest) {
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        double _rd0 = this.rX;
        double _rd1 = this.rZ;
        double _rd2 = this.dX;
        double _rd3 = this.dZ;
        d.rX = _rd0 * _t1 + this.rY * _t2;
        d.rY = this.rY * _t1 - _rd0 * _t2;
        d.rZ = _rd1 * _t1 + this.rW * _t2;
        d.rW = this.rW * _t1 - _rd1 * _t2;
        d.dX = _rd2 * _t1 + this.dY * _t2;
        d.dY = this.dY * _t1 - _rd2 * _t2;
        d.dZ = _rd3 * _t1 + this.dW * _t2;
        d.dW = this.dW * _t1 - _rd3 * _t2;
        return d;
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
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _r0 = this.rX;
        double _r1 = this.rW;
        double _r2 = this.rY;
        double _r3 = this.rZ;
        double _r4 = this.dX;
        double _r5 = this.dW;
        double _r6 = this.dY;
        double _r7 = this.dZ;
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
        d.rX = java.lang.Math.fma(_r0, _t21, _r1 * _t22) + java.lang.Math.fma(_r2, _t19, -(_r3 * _t20));
        return rotateZXY_s3ffbc50a_1_fma(d, _r0, _r1, _r2, _r3, _r4, _r5, _r6, _r7, _t19, _t20, _t21, _t22);
    }

    /** {@code rotateZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateZXY_mulAdd(double angleZ, double angleX, double angleY, @Mutated DoubleDualQuat dest) {
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _r0 = this.rX;
        double _r1 = this.rW;
        double _r2 = this.rY;
        double _r3 = this.rZ;
        double _r4 = this.dX;
        double _r5 = this.dW;
        double _r6 = this.dY;
        double _r7 = this.dZ;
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
        d.rX = _r0 * _t21 + _r1 * _t22 + (_r2 * _t19 - _r3 * _t20);
        return rotateZXY_s3ffbc50a_1_mulAdd(d, _r0, _r1, _r2, _r3, _r4, _r5, _r6, _r7, _t19, _t20, _t21, _t22);
    }

    /** Piece 2 of {@code rotateZXY}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat rotateZXY_s3ffbc50a_1_fma(DoubleDualQuatImpl d, double _r0, double _r1, double _r2, double _r3, double _r4, double _r5, double _r6, double _r7, double _t19, double _t20, double _t21, double _t22) {
        d.rY = java.lang.Math.fma(_r2, _t21, _r3 * _t22) + java.lang.Math.fma(_r1, _t20, -_r0 * _t19);
        d.rZ = java.lang.Math.fma(_r0, _t20, _r1 * _t19) + java.lang.Math.fma(_r3, _t21, -(_r2 * _t22));
        d.rW = java.lang.Math.fma(_r1, _t21, -_r0 * _t22) - java.lang.Math.fma(_r2, _t20, _r3 * _t19);
        d.dX = java.lang.Math.fma(_r4, _t21, _r5 * _t22) + java.lang.Math.fma(_r6, _t19, -(_r7 * _t20));
        d.dY = java.lang.Math.fma(_r6, _t21, _r7 * _t22) + java.lang.Math.fma(_r5, _t20, -_r4 * _t19);
        d.dZ = java.lang.Math.fma(_r4, _t20, _r5 * _t19) + java.lang.Math.fma(_r7, _t21, -(_r6 * _t22));
        d.dW = java.lang.Math.fma(_r5, _t21, -_r4 * _t22) - java.lang.Math.fma(_r6, _t20, _r7 * _t19);
        return d;
    }

    /** Piece 2 of {@code rotateZXY}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat rotateZXY_s3ffbc50a_1_mulAdd(DoubleDualQuatImpl d, double _r0, double _r1, double _r2, double _r3, double _r4, double _r5, double _r6, double _r7, double _t19, double _t20, double _t21, double _t22) {
        d.rY = _r2 * _t21 + _r3 * _t22 + (_r1 * _t20 - _r0 * _t19);
        d.rZ = _r0 * _t20 + _r1 * _t19 + (_r3 * _t21 - _r2 * _t22);
        d.rW = _r1 * _t21 - _r0 * _t22 - (_r2 * _t20 + _r3 * _t19);
        d.dX = _r4 * _t21 + _r5 * _t22 + (_r6 * _t19 - _r7 * _t20);
        d.dY = _r6 * _t21 + _r7 * _t22 + (_r5 * _t20 - _r4 * _t19);
        d.dZ = _r4 * _t20 + _r5 * _t19 + (_r7 * _t21 - _r6 * _t22);
        d.dW = _r5 * _t21 - _r4 * _t22 - (_r6 * _t20 + _r7 * _t19);
        return d;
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
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _r0 = this.rX;
        double _r1 = this.rW;
        double _r2 = this.rY;
        double _r3 = this.rZ;
        double _r4 = this.dX;
        double _r5 = this.dW;
        double _r6 = this.dY;
        double _r7 = this.dZ;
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
        d.rX = java.lang.Math.fma(_r0, _t19, _r1 * _t21) + java.lang.Math.fma(_r2, _t22, -(_r3 * _t20));
        return rotateZYX_s779bee86_1_fma(d, _r0, _r1, _r2, _r3, _r4, _r5, _r6, _r7, _t19, _t20, _t21, _t22);
    }

    /** {@code rotateZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateZYX_mulAdd(double angleZ, double angleY, double angleX, @Mutated DoubleDualQuat dest) {
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _r0 = this.rX;
        double _r1 = this.rW;
        double _r2 = this.rY;
        double _r3 = this.rZ;
        double _r4 = this.dX;
        double _r5 = this.dW;
        double _r6 = this.dY;
        double _r7 = this.dZ;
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
        d.rX = _r0 * _t19 + _r1 * _t21 + (_r2 * _t22 - _r3 * _t20);
        return rotateZYX_s779bee86_1_mulAdd(d, _r0, _r1, _r2, _r3, _r4, _r5, _r6, _r7, _t19, _t20, _t21, _t22);
    }

    /** Piece 2 of {@code rotateZYX}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat rotateZYX_s779bee86_1_fma(DoubleDualQuatImpl d, double _r0, double _r1, double _r2, double _r3, double _r4, double _r5, double _r6, double _r7, double _t19, double _t20, double _t21, double _t22) {
        d.rY = java.lang.Math.fma(_r2, _t19, _r3 * _t21) + java.lang.Math.fma(_r1, _t20, -_r0 * _t22);
        d.rZ = java.lang.Math.fma(_r0, _t20, _r1 * _t22) + java.lang.Math.fma(_r3, _t19, -(_r2 * _t21));
        d.rW = java.lang.Math.fma(_r1, _t19, -_r0 * _t21) - java.lang.Math.fma(_r2, _t20, _r3 * _t22);
        d.dX = java.lang.Math.fma(_r4, _t19, _r5 * _t21) + java.lang.Math.fma(_r6, _t22, -(_r7 * _t20));
        d.dY = java.lang.Math.fma(_r6, _t19, _r7 * _t21) + java.lang.Math.fma(_r5, _t20, -_r4 * _t22);
        d.dZ = java.lang.Math.fma(_r4, _t20, _r5 * _t22) + java.lang.Math.fma(_r7, _t19, -(_r6 * _t21));
        d.dW = java.lang.Math.fma(_r5, _t19, -_r4 * _t21) - java.lang.Math.fma(_r6, _t20, _r7 * _t22);
        return d;
    }

    /** Piece 2 of {@code rotateZYX}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat rotateZYX_s779bee86_1_mulAdd(DoubleDualQuatImpl d, double _r0, double _r1, double _r2, double _r3, double _r4, double _r5, double _r6, double _r7, double _t19, double _t20, double _t21, double _t22) {
        d.rY = _r2 * _t19 + _r3 * _t21 + (_r1 * _t20 - _r0 * _t22);
        d.rZ = _r0 * _t20 + _r1 * _t22 + (_r3 * _t19 - _r2 * _t21);
        d.rW = _r1 * _t19 - _r0 * _t21 - (_r2 * _t20 + _r3 * _t22);
        d.dX = _r4 * _t19 + _r5 * _t21 + (_r6 * _t22 - _r7 * _t20);
        d.dY = _r6 * _t19 + _r7 * _t21 + (_r5 * _t20 - _r4 * _t22);
        d.dZ = _r4 * _t20 + _r5 * _t22 + (_r7 * _t19 - _r6 * _t21);
        d.dW = _r5 * _t19 - _r4 * _t21 - (_r6 * _t20 + _r7 * _t22);
        return d;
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
        Double3Impl translationImpl = (Double3Impl) translation;
        double translationX = translationImpl.x;
        double translationY = translationImpl.y;
        double translationZ = translationImpl.z;
        if (!org.joml2.internal.FmaSwitch.ON) return translate_mulAdd(translationX, translationY, translationZ, dest);
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _t0 = -this.rZ;
        double _t1 = -this.rX;
        double _t2 = -this.rY;
        double _t3 = 0.5 * translationZ;
        double _t4 = 0.5 * translationY;
        double _t5 = 0.5 * translationX;
        double _rd0 = this.rX;
        double _rd1 = this.rY;
        double _rd2 = this.rZ;
        double _rd3 = this.rW;
        d.rX = _rd0;
        d.rY = _rd1;
        d.rZ = _rd2;
        d.rW = _rd3;
        d.dX = java.lang.Math.fma(_rd1, _t3, java.lang.Math.fma(_t0, _t4, java.lang.Math.fma(_rd3, _t5, this.dX)));
        d.dY = java.lang.Math.fma(_rd3, _t4, java.lang.Math.fma(_t1, _t3, java.lang.Math.fma(_rd2, _t5, this.dY)));
        d.dZ = java.lang.Math.fma(_rd0, _t4, java.lang.Math.fma(_rd3, _t3, java.lang.Math.fma(_t2, _t5, this.dZ)));
        d.dW = java.lang.Math.fma(_t1, _t5, java.lang.Math.fma(_t2, _t4, java.lang.Math.fma(_t0, _t3, this.dW)));
        return d;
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
        if (!org.joml2.internal.FmaSwitch.ON) return translate_mulAdd(translationX, translationY, translationZ, dest);
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _t0 = -this.rZ;
        double _t1 = -this.rX;
        double _t2 = -this.rY;
        double _t3 = 0.5 * translationZ;
        double _t4 = 0.5 * translationY;
        double _t5 = 0.5 * translationX;
        double _rd0 = this.rX;
        double _rd1 = this.rY;
        double _rd2 = this.rZ;
        double _rd3 = this.rW;
        d.rX = _rd0;
        d.rY = _rd1;
        d.rZ = _rd2;
        d.rW = _rd3;
        d.dX = java.lang.Math.fma(_rd1, _t3, java.lang.Math.fma(_t0, _t4, java.lang.Math.fma(_rd3, _t5, this.dX)));
        d.dY = java.lang.Math.fma(_rd3, _t4, java.lang.Math.fma(_t1, _t3, java.lang.Math.fma(_rd2, _t5, this.dY)));
        d.dZ = java.lang.Math.fma(_rd0, _t4, java.lang.Math.fma(_rd3, _t3, java.lang.Math.fma(_t2, _t5, this.dZ)));
        d.dW = java.lang.Math.fma(_t1, _t5, java.lang.Math.fma(_t2, _t4, java.lang.Math.fma(_t0, _t3, this.dW)));
        return d;
    }

    /** {@code translate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat translate_mulAdd(double translationX, double translationY, double translationZ, @Mutated DoubleDualQuat dest) {
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        double _t0 = -this.rZ;
        double _t1 = -this.rX;
        double _t2 = -this.rY;
        double _t3 = 0.5 * translationZ;
        double _t4 = 0.5 * translationY;
        double _t5 = 0.5 * translationX;
        double _rd0 = this.rX;
        double _rd1 = this.rY;
        double _rd2 = this.rZ;
        double _rd3 = this.rW;
        d.rX = _rd0;
        d.rY = _rd1;
        d.rZ = _rd2;
        d.rW = _rd3;
        d.dX = _rd1 * _t3 + (_t0 * _t4 + (_rd3 * _t5 + this.dX));
        d.dY = _rd3 * _t4 + (_t1 * _t3 + (_rd2 * _t5 + this.dY));
        d.dZ = _rd0 * _t4 + (_rd3 * _t3 + (_t2 * _t5 + this.dZ));
        d.dW = _t1 * _t5 + (_t2 * _t4 + (_t0 * _t3 + this.dW));
        return d;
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
        Double3Impl pImpl = (Double3Impl) p;
        double pX = pImpl.x;
        double pY = pImpl.y;
        double pZ = pImpl.z;
        if (!org.joml2.internal.FmaSwitch.ON) return transform_mulAdd(pX, pY, pZ, dest);
        Double3Impl d = (Double3Impl) dest;
        double _t1 = -this.rZ;
        double _t4 = -this.rX;
        double _t5 = -this.rY;
        double _t6 = this.dW + this.dW;
        double _t13 = 2.0 * java.lang.Math.fma(pY, this.rX, java.lang.Math.fma(pX, -this.rY, this.dZ));
        double _t14 = 2.0 * java.lang.Math.fma(pX, this.rZ, java.lang.Math.fma(pZ, -this.rX, this.dY));
        double _t15 = 2.0 * java.lang.Math.fma(pZ, this.rY, java.lang.Math.fma(pY, -this.rZ, this.dX));
        d.x = java.lang.Math.fma(this.rY, _t13, java.lang.Math.fma(_t1, _t14, java.lang.Math.fma(this.rW, _t15, java.lang.Math.fma(_t4, _t6, pX))));
        d.y = java.lang.Math.fma(this.rZ, _t15, java.lang.Math.fma(_t4, _t13, java.lang.Math.fma(this.rW, _t14, java.lang.Math.fma(_t5, _t6, pY))));
        d.z = java.lang.Math.fma(this.rX, _t14, java.lang.Math.fma(_t5, _t15, java.lang.Math.fma(this.rW, _t13, java.lang.Math.fma(_t1, _t6, pZ))));
        return d;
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
        Double3Impl d = (Double3Impl) dest;
        double _t1 = -this.rZ;
        double _t4 = -this.rX;
        double _t5 = -this.rY;
        double _t6 = this.dW + this.dW;
        double _t13 = 2.0 * java.lang.Math.fma(pY, this.rX, java.lang.Math.fma(pX, -this.rY, this.dZ));
        double _t14 = 2.0 * java.lang.Math.fma(pX, this.rZ, java.lang.Math.fma(pZ, -this.rX, this.dY));
        double _t15 = 2.0 * java.lang.Math.fma(pZ, this.rY, java.lang.Math.fma(pY, -this.rZ, this.dX));
        d.x = java.lang.Math.fma(this.rY, _t13, java.lang.Math.fma(_t1, _t14, java.lang.Math.fma(this.rW, _t15, java.lang.Math.fma(_t4, _t6, pX))));
        d.y = java.lang.Math.fma(this.rZ, _t15, java.lang.Math.fma(_t4, _t13, java.lang.Math.fma(this.rW, _t14, java.lang.Math.fma(_t5, _t6, pY))));
        d.z = java.lang.Math.fma(this.rX, _t14, java.lang.Math.fma(_t5, _t15, java.lang.Math.fma(this.rW, _t13, java.lang.Math.fma(_t1, _t6, pZ))));
        return d;
    }

    /** {@code transform} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 transform_mulAdd(double pX, double pY, double pZ, @Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t1 = -this.rZ;
        double _t4 = -this.rX;
        double _t5 = -this.rY;
        double _t6 = this.dW + this.dW;
        double _t13 = 2.0 * (pY * this.rX + (this.dZ - pX * this.rY));
        double _t14 = 2.0 * (pX * this.rZ + (this.dY - pZ * this.rX));
        double _t15 = 2.0 * (pZ * this.rY + (this.dX - pY * this.rZ));
        d.x = this.rY * _t13 + (_t1 * _t14 + (this.rW * _t15 + (_t4 * _t6 + pX)));
        d.y = this.rZ * _t15 + (_t4 * _t13 + (this.rW * _t14 + (_t5 * _t6 + pY)));
        d.z = this.rX * _t14 + (_t5 * _t15 + (this.rW * _t13 + (_t1 * _t6 + pZ)));
        return d;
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
        Double3Impl vImpl = (Double3Impl) v;
        double vX = vImpl.x;
        double vY = vImpl.y;
        double vZ = vImpl.z;
        if (!org.joml2.internal.FmaSwitch.ON) return transformDirection_mulAdd(vX, vY, vZ, dest);
        Double3Impl d = (Double3Impl) dest;
        double _t9 = 2.0 * java.lang.Math.fma(this.rX, vY, -(this.rY * vX));
        double _t10 = 2.0 * java.lang.Math.fma(this.rZ, vX, -(this.rX * vZ));
        double _t11 = 2.0 * java.lang.Math.fma(this.rY, vZ, -(this.rZ * vY));
        d.x = java.lang.Math.fma(this.rY, _t9, java.lang.Math.fma(-this.rZ, _t10, java.lang.Math.fma(this.rW, _t11, vX)));
        d.y = java.lang.Math.fma(this.rZ, _t11, java.lang.Math.fma(-this.rX, _t9, java.lang.Math.fma(this.rW, _t10, vY)));
        d.z = java.lang.Math.fma(this.rX, _t10, java.lang.Math.fma(-this.rY, _t11, java.lang.Math.fma(this.rW, _t9, vZ)));
        return d;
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
        Double3Impl d = (Double3Impl) dest;
        double _t9 = 2.0 * java.lang.Math.fma(this.rX, vY, -(this.rY * vX));
        double _t10 = 2.0 * java.lang.Math.fma(this.rZ, vX, -(this.rX * vZ));
        double _t11 = 2.0 * java.lang.Math.fma(this.rY, vZ, -(this.rZ * vY));
        d.x = java.lang.Math.fma(this.rY, _t9, java.lang.Math.fma(-this.rZ, _t10, java.lang.Math.fma(this.rW, _t11, vX)));
        d.y = java.lang.Math.fma(this.rZ, _t11, java.lang.Math.fma(-this.rX, _t9, java.lang.Math.fma(this.rW, _t10, vY)));
        d.z = java.lang.Math.fma(this.rX, _t10, java.lang.Math.fma(-this.rY, _t11, java.lang.Math.fma(this.rW, _t9, vZ)));
        return d;
    }

    /** {@code transformDirection} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 transformDirection_mulAdd(double vX, double vY, double vZ, @Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t9 = 2.0 * (this.rX * vY - this.rY * vX);
        double _t10 = 2.0 * (this.rZ * vX - this.rX * vZ);
        double _t11 = 2.0 * (this.rY * vZ - this.rZ * vY);
        d.x = this.rY * _t9 + (this.rW * _t11 + vX - this.rZ * _t10);
        d.y = this.rZ * _t11 + (this.rW * _t10 + vY - this.rX * _t9);
        d.z = this.rX * _t10 + (this.rW * _t9 + vZ - this.rY * _t11);
        return d;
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
        Double3Impl vImpl = (Double3Impl) v;
        double vX = vImpl.x;
        double vY = vImpl.y;
        double vZ = vImpl.z;
        if (!org.joml2.internal.FmaSwitch.ON) return transformDirectionInverse_mulAdd(vX, vY, vZ, dest);
        Double3Impl d = (Double3Impl) dest;
        double _t9 = 2.0 * java.lang.Math.fma(this.rX, vZ, -(this.rZ * vX));
        double _t10 = 2.0 * java.lang.Math.fma(this.rY, vX, -(this.rX * vY));
        double _t11 = 2.0 * java.lang.Math.fma(this.rZ, vY, -(this.rY * vZ));
        d.x = java.lang.Math.fma(this.rZ, _t9, java.lang.Math.fma(-this.rY, _t10, java.lang.Math.fma(this.rW, _t11, vX)));
        d.y = java.lang.Math.fma(this.rX, _t10, java.lang.Math.fma(-this.rZ, _t11, java.lang.Math.fma(this.rW, _t9, vY)));
        d.z = java.lang.Math.fma(this.rY, _t11, java.lang.Math.fma(-this.rX, _t9, java.lang.Math.fma(this.rW, _t10, vZ)));
        return d;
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
        Double3Impl d = (Double3Impl) dest;
        double _t9 = 2.0 * java.lang.Math.fma(this.rX, vZ, -(this.rZ * vX));
        double _t10 = 2.0 * java.lang.Math.fma(this.rY, vX, -(this.rX * vY));
        double _t11 = 2.0 * java.lang.Math.fma(this.rZ, vY, -(this.rY * vZ));
        d.x = java.lang.Math.fma(this.rZ, _t9, java.lang.Math.fma(-this.rY, _t10, java.lang.Math.fma(this.rW, _t11, vX)));
        d.y = java.lang.Math.fma(this.rX, _t10, java.lang.Math.fma(-this.rZ, _t11, java.lang.Math.fma(this.rW, _t9, vY)));
        d.z = java.lang.Math.fma(this.rY, _t11, java.lang.Math.fma(-this.rX, _t9, java.lang.Math.fma(this.rW, _t10, vZ)));
        return d;
    }

    /** {@code transformDirectionInverse} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 transformDirectionInverse_mulAdd(double vX, double vY, double vZ, @Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t9 = 2.0 * (this.rX * vZ - this.rZ * vX);
        double _t10 = 2.0 * (this.rY * vX - this.rX * vY);
        double _t11 = 2.0 * (this.rZ * vY - this.rY * vZ);
        d.x = this.rZ * _t9 + (this.rW * _t11 + vX - this.rY * _t10);
        d.y = this.rX * _t10 + (this.rW * _t9 + vY - this.rZ * _t11);
        d.z = this.rY * _t11 + (this.rW * _t10 + vZ - this.rX * _t9);
        return d;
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
        Double3Impl pImpl = (Double3Impl) p;
        double pX = pImpl.x;
        double pY = pImpl.y;
        double pZ = pImpl.z;
        if (!org.joml2.internal.FmaSwitch.ON) return transformInverse_mulAdd(pX, pY, pZ, dest);
        Double3Impl d = (Double3Impl) dest;
        double _t6 = this.dW + this.dW;
        double _t13 = 2.0 * java.lang.Math.fma(pZ, this.rX, java.lang.Math.fma(-pX, this.rZ, -this.dY));
        double _t14 = 2.0 * java.lang.Math.fma(pX, this.rY, java.lang.Math.fma(-pY, this.rX, -this.dZ));
        double _t15 = 2.0 * java.lang.Math.fma(pY, this.rZ, java.lang.Math.fma(-pZ, this.rY, -this.dX));
        d.x = java.lang.Math.fma(this.rX, _t6, java.lang.Math.fma(this.rZ, _t13, java.lang.Math.fma(-this.rY, _t14, java.lang.Math.fma(this.rW, _t15, pX))));
        d.y = java.lang.Math.fma(this.rY, _t6, java.lang.Math.fma(this.rX, _t14, java.lang.Math.fma(-this.rZ, _t15, java.lang.Math.fma(this.rW, _t13, pY))));
        d.z = java.lang.Math.fma(this.rZ, _t6, java.lang.Math.fma(this.rY, _t15, java.lang.Math.fma(-this.rX, _t13, java.lang.Math.fma(this.rW, _t14, pZ))));
        return d;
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
        Double3Impl d = (Double3Impl) dest;
        double _t6 = this.dW + this.dW;
        double _t13 = 2.0 * java.lang.Math.fma(pZ, this.rX, java.lang.Math.fma(-pX, this.rZ, -this.dY));
        double _t14 = 2.0 * java.lang.Math.fma(pX, this.rY, java.lang.Math.fma(-pY, this.rX, -this.dZ));
        double _t15 = 2.0 * java.lang.Math.fma(pY, this.rZ, java.lang.Math.fma(-pZ, this.rY, -this.dX));
        d.x = java.lang.Math.fma(this.rX, _t6, java.lang.Math.fma(this.rZ, _t13, java.lang.Math.fma(-this.rY, _t14, java.lang.Math.fma(this.rW, _t15, pX))));
        d.y = java.lang.Math.fma(this.rY, _t6, java.lang.Math.fma(this.rX, _t14, java.lang.Math.fma(-this.rZ, _t15, java.lang.Math.fma(this.rW, _t13, pY))));
        d.z = java.lang.Math.fma(this.rZ, _t6, java.lang.Math.fma(this.rY, _t15, java.lang.Math.fma(-this.rX, _t13, java.lang.Math.fma(this.rW, _t14, pZ))));
        return d;
    }

    /** {@code transformInverse} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 transformInverse_mulAdd(double pX, double pY, double pZ, @Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t6 = this.dW + this.dW;
        double _t13 = 2.0 * (pZ * this.rX + (-pX * this.rZ - this.dY));
        double _t14 = 2.0 * (pX * this.rY + (-pY * this.rX - this.dZ));
        double _t15 = 2.0 * (pY * this.rZ + (-pZ * this.rY - this.dX));
        d.x = this.rX * _t6 + (this.rZ * _t13 + (this.rW * _t15 + pX - this.rY * _t14));
        d.y = this.rY * _t6 + (this.rX * _t14 + (this.rW * _t13 + pY - this.rZ * _t15));
        d.z = this.rZ * _t6 + (this.rY * _t15 + (this.rW * _t14 + pZ - this.rX * _t13));
        return d;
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
        Double3Impl d = (Double3Impl) dest;
        double _t1 = -this.rZ;
        double _t4 = -this.rX;
        double _t5 = -this.rY;
        double _t6 = this.dW + this.dW;
        double _t13 = 2.0 * java.lang.Math.fma(pY, this.rX, java.lang.Math.fma(pX, -this.rY, this.dZ));
        double _t14 = 2.0 * java.lang.Math.fma(pX, this.rZ, java.lang.Math.fma(pZ, -this.rX, this.dY));
        double _t15 = 2.0 * java.lang.Math.fma(pZ, this.rY, java.lang.Math.fma(pY, -this.rZ, this.dX));
        d.x = java.lang.Math.fma(this.rY, _t13, java.lang.Math.fma(_t1, _t14, java.lang.Math.fma(this.rW, _t15, java.lang.Math.fma(_t4, _t6, pX))));
        d.y = java.lang.Math.fma(this.rZ, _t15, java.lang.Math.fma(_t4, _t13, java.lang.Math.fma(this.rW, _t14, java.lang.Math.fma(_t5, _t6, pY))));
        d.z = java.lang.Math.fma(this.rX, _t14, java.lang.Math.fma(_t5, _t15, java.lang.Math.fma(this.rW, _t13, java.lang.Math.fma(_t1, _t6, pZ))));
        return d;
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
        Double3Impl d = (Double3Impl) dest;
        double _t6 = this.dW + this.dW;
        double _t13 = 2.0 * java.lang.Math.fma(pZ, this.rX, java.lang.Math.fma(-pX, this.rZ, -this.dY));
        double _t14 = 2.0 * java.lang.Math.fma(pX, this.rY, java.lang.Math.fma(-pY, this.rX, -this.dZ));
        double _t15 = 2.0 * java.lang.Math.fma(pY, this.rZ, java.lang.Math.fma(-pZ, this.rY, -this.dX));
        d.x = java.lang.Math.fma(this.rX, _t6, java.lang.Math.fma(this.rZ, _t13, java.lang.Math.fma(-this.rY, _t14, java.lang.Math.fma(this.rW, _t15, pX))));
        d.y = java.lang.Math.fma(this.rY, _t6, java.lang.Math.fma(this.rX, _t14, java.lang.Math.fma(-this.rZ, _t15, java.lang.Math.fma(this.rW, _t13, pY))));
        d.z = java.lang.Math.fma(this.rZ, _t6, java.lang.Math.fma(this.rY, _t15, java.lang.Math.fma(-this.rX, _t13, java.lang.Math.fma(this.rW, _t14, pZ))));
        return d;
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
        Double3Impl d = (Double3Impl) dest;
        double _t9 = 2.0 * java.lang.Math.fma(this.rX, vY, -(this.rY * vX));
        double _t10 = 2.0 * java.lang.Math.fma(this.rZ, vX, -(this.rX * vZ));
        double _t11 = 2.0 * java.lang.Math.fma(this.rY, vZ, -(this.rZ * vY));
        d.x = java.lang.Math.fma(this.rY, _t9, java.lang.Math.fma(-this.rZ, _t10, java.lang.Math.fma(this.rW, _t11, vX)));
        d.y = java.lang.Math.fma(this.rZ, _t11, java.lang.Math.fma(-this.rX, _t9, java.lang.Math.fma(this.rW, _t10, vY)));
        d.z = java.lang.Math.fma(this.rX, _t10, java.lang.Math.fma(-this.rY, _t11, java.lang.Math.fma(this.rW, _t9, vZ)));
        return d;
    }

    public double rX() { return this.rX; }
    public double rY() { return this.rY; }
    public double rZ() { return this.rZ; }
    public double rW() { return this.rW; }
    public double dX() { return this.dX; }
    public double dY() { return this.dY; }
    public double dZ() { return this.dZ; }
    public double dW() { return this.dW; }

    @Override public String toString() {
        return "DoubleDualQuat(" + this.rX + ", " + this.rY + ", " + this.rZ + ", " + this.rW + ", " + this.dX + ", " + this.dY + ", " + this.dZ + ", " + this.dW + ")";
    }

    @Override public boolean equals(@org.jspecify.annotations.Nullable Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof DoubleDualQuatImpl)) return false;
        DoubleDualQuatImpl o = (DoubleDualQuatImpl) obj;
        return Double.doubleToLongBits(rX) == Double.doubleToLongBits(o.rX)
            && Double.doubleToLongBits(rY) == Double.doubleToLongBits(o.rY)
            && Double.doubleToLongBits(rZ) == Double.doubleToLongBits(o.rZ)
            && Double.doubleToLongBits(rW) == Double.doubleToLongBits(o.rW)
            && Double.doubleToLongBits(dX) == Double.doubleToLongBits(o.dX)
            && Double.doubleToLongBits(dY) == Double.doubleToLongBits(o.dY)
            && Double.doubleToLongBits(dZ) == Double.doubleToLongBits(o.dZ)
            && Double.doubleToLongBits(dW) == Double.doubleToLongBits(o.dW);
    }

    @Override public int hashCode() {
        int h = 1;
        h = 31 * h + (int) (Double.doubleToLongBits(rX) ^ Double.doubleToLongBits(rX) >>> 32);
        h = 31 * h + (int) (Double.doubleToLongBits(rY) ^ Double.doubleToLongBits(rY) >>> 32);
        h = 31 * h + (int) (Double.doubleToLongBits(rZ) ^ Double.doubleToLongBits(rZ) >>> 32);
        h = 31 * h + (int) (Double.doubleToLongBits(rW) ^ Double.doubleToLongBits(rW) >>> 32);
        h = 31 * h + (int) (Double.doubleToLongBits(dX) ^ Double.doubleToLongBits(dX) >>> 32);
        h = 31 * h + (int) (Double.doubleToLongBits(dY) ^ Double.doubleToLongBits(dY) >>> 32);
        h = 31 * h + (int) (Double.doubleToLongBits(dZ) ^ Double.doubleToLongBits(dZ) >>> 32);
        h = 31 * h + (int) (Double.doubleToLongBits(dW) ^ Double.doubleToLongBits(dW) >>> 32);
        return h;
    }

    @Override public boolean isFinite() {
        return Double.isFinite(rX)
            && Double.isFinite(rY)
            && Double.isFinite(rZ)
            && Double.isFinite(rW)
            && Double.isFinite(dX)
            && Double.isFinite(dY)
            && Double.isFinite(dZ)
            && Double.isFinite(dW);
    }

    @Override public boolean isNaN() {
        return Double.isNaN(rX)
            || Double.isNaN(rY)
            || Double.isNaN(rZ)
            || Double.isNaN(rW)
            || Double.isNaN(dX)
            || Double.isNaN(dY)
            || Double.isNaN(dZ)
            || Double.isNaN(dW);
    }

    @Override public boolean equalsEpsilon(DoubleDualQuatR other, double epsilon) {
        DoubleDualQuatImpl otherImpl = (DoubleDualQuatImpl) other;
        return java.lang.Math.abs(rX - otherImpl.rX) <= epsilon
            && java.lang.Math.abs(rY - otherImpl.rY) <= epsilon
            && java.lang.Math.abs(rZ - otherImpl.rZ) <= epsilon
            && java.lang.Math.abs(rW - otherImpl.rW) <= epsilon
            && java.lang.Math.abs(dX - otherImpl.dX) <= epsilon
            && java.lang.Math.abs(dY - otherImpl.dY) <= epsilon
            && java.lang.Math.abs(dZ - otherImpl.dZ) <= epsilon
            && java.lang.Math.abs(dW - otherImpl.dW) <= epsilon;
    }

    public double[] store(@Mutated double[] dest, int offset) {
        dest[offset] = this.rX;
        dest[offset + 1] = this.rY;
        dest[offset + 2] = this.rZ;
        dest[offset + 3] = this.rW;
        dest[offset + 4] = this.dX;
        dest[offset + 5] = this.dY;
        dest[offset + 6] = this.dZ;
        dest[offset + 7] = this.dW;
        return dest;
    }

    @Mutated public DoubleDualQuat load(double[] src, int offset) {
        this.rX = src[offset];
        this.rY = src[offset + 1];
        this.rZ = src[offset + 2];
        this.rW = src[offset + 3];
        this.dX = src[offset + 4];
        this.dY = src[offset + 5];
        this.dZ = src[offset + 6];
        this.dW = src[offset + 7];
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
        dest[offset] = (float) this.rX;
        dest[offset + 1] = (float) this.rY;
        dest[offset + 2] = (float) this.rZ;
        dest[offset + 3] = (float) this.rW;
        dest[offset + 4] = (float) this.dX;
        dest[offset + 5] = (float) this.dY;
        dest[offset + 6] = (float) this.dZ;
        dest[offset + 7] = (float) this.dW;
        return dest;
    }

    @Mutated public DoubleDualQuat load(float[] src, int offset) {
        this.rX = src[offset];
        this.rY = src[offset + 1];
        this.rZ = src[offset + 2];
        this.rW = src[offset + 3];
        this.dX = src[offset + 4];
        this.dY = src[offset + 5];
        this.dZ = src[offset + 6];
        this.dW = src[offset + 7];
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
