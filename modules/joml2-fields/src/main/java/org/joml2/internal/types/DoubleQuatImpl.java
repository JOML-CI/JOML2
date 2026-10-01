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
 * Generated implementation of {@link DoubleQuat} backed by individual scalar fields.
 * <p>
 * Not part of the public API - obtain instances through the {@link Joml} factory methods.
 */
public final class DoubleQuatImpl implements DoubleQuat {
    public double x;
    public double y;
    public double z;
    public double w;

    /** Store/load dispatch targets, picked on the first store/load (see {@code Joml.storeLoadBackend()}). */
    private static final class StoreLoad {
        static final DoubleQuatSegOps SEG_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new DoubleQuatSegOpsUnsafe()
            : new DoubleQuatSegOpsMS();
        static final DoubleQuatBbOps BB_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new DoubleQuatBbOpsUnsafe()
            : new DoubleQuatBbOpsApi();
        static final DoubleQuatRawOps RAW_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new DoubleQuatRawOpsUnsafe()
            : new DoubleQuatRawOpsApi();
    }

    public DoubleQuatImpl() {
        w = 1;
    }

    public DoubleQuatImpl(double x, double y, double z, double w) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.w = w;
    }

    public DoubleQuatImpl(DoubleQuatR src) {
        DoubleQuatImpl srcImpl = (DoubleQuatImpl) src;
        this.x = srcImpl.x;
        this.y = srcImpl.y;
        this.z = srcImpl.z;
        this.w = srcImpl.w;
    }

    /**
     * Invert this quaternion and store the result in {@code dest}.
     * <p>
     * Valid input: this quaternion must be non-zero.
     *
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat invert(@Mutated DoubleQuat dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _t3_inv = 1.0 / java.lang.Math.fma(this.w, this.w, java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y)));
            d.x = this.x * -_t3_inv;
            d.y = this.y * -_t3_inv;
            d.z = this.z * -_t3_inv;
            d.w = this.w * _t3_inv;
            return d;
        } else {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _t3_inv = 1.0 / (this.w * this.w + (this.z * this.z + (this.x * this.x + this.y * this.y)));
            d.x = this.x * -_t3_inv;
            d.y = this.y * -_t3_inv;
            d.z = this.z * -_t3_inv;
            d.w = this.w * _t3_inv;
            return d;
        }
    }

    /**
     * Compute the inverse of the product of this quaternion and {@code other} as
     * {@code (this * other)^-1} and store the result in {@code dest}.
     * <p>
     * Valid input: this quaternion must be non-zero; {@code other} must be non-zero.
     *
     * @param other the right factor of the product
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat invertProduct(DoubleQuatR other, @Mutated DoubleQuat dest) {
        DoubleQuatImpl otherImpl = (DoubleQuatImpl) other;
        double otherX = otherImpl.x;
        double otherY = otherImpl.y;
        double otherZ = otherImpl.z;
        double otherW = otherImpl.w;
        if (!org.joml2.internal.FmaSwitch.ON) return invertProduct_mulAdd(otherX, otherY, otherZ, otherW, dest);
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t20 = java.lang.Math.fma(otherX, this.w, otherW * this.x) + java.lang.Math.fma(otherZ, this.y, -(otherY * this.z));
        double _t21 = java.lang.Math.fma(otherW, this.w, -otherX * this.x) - java.lang.Math.fma(otherY, this.y, otherZ * this.z);
        double _t22 = java.lang.Math.fma(otherY, this.x, otherZ * this.w) + java.lang.Math.fma(otherW, this.z, -otherX * this.y);
        double _t23 = java.lang.Math.fma(otherX, this.z, otherW * this.y) + java.lang.Math.fma(otherY, this.w, -(otherZ * this.x));
        double _t27_inv = 1.0 / java.lang.Math.fma(_t21, _t21, java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t23, _t23, _t20 * _t20)));
        d.x = _t20 * -_t27_inv;
        d.y = _t23 * -_t27_inv;
        d.z = _t22 * -_t27_inv;
        d.w = _t21 * _t27_inv;
        return d;
    }

    /**
     * Compute the inverse of the product of this quaternion and ({@code otherX}, {@code otherY},
     * {@code otherZ}, {@code otherW}) and store the result in {@code dest}.
     * <p>
     * Valid input: this quaternion must be non-zero; {@code (otherX, otherY, otherZ, otherW)} must
     * be non-zero.
     *
     * @param otherX the {@code x} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherY the {@code y} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherZ the {@code z} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherW the {@code w} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat invertProduct(double otherX, double otherY, double otherZ, double otherW, @Mutated DoubleQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return invertProduct_mulAdd(otherX, otherY, otherZ, otherW, dest);
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t20 = java.lang.Math.fma(otherX, this.w, otherW * this.x) + java.lang.Math.fma(otherZ, this.y, -(otherY * this.z));
        double _t21 = java.lang.Math.fma(otherW, this.w, -otherX * this.x) - java.lang.Math.fma(otherY, this.y, otherZ * this.z);
        double _t22 = java.lang.Math.fma(otherY, this.x, otherZ * this.w) + java.lang.Math.fma(otherW, this.z, -otherX * this.y);
        double _t23 = java.lang.Math.fma(otherX, this.z, otherW * this.y) + java.lang.Math.fma(otherY, this.w, -(otherZ * this.x));
        double _t27_inv = 1.0 / java.lang.Math.fma(_t21, _t21, java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t23, _t23, _t20 * _t20)));
        d.x = _t20 * -_t27_inv;
        d.y = _t23 * -_t27_inv;
        d.z = _t22 * -_t27_inv;
        d.w = _t21 * _t27_inv;
        return d;
    }

    /** {@code invertProduct} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat invertProduct_mulAdd(double otherX, double otherY, double otherZ, double otherW, @Mutated DoubleQuat dest) {
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t20 = otherX * this.w + otherW * this.x + (otherZ * this.y - otherY * this.z);
        double _t21 = otherW * this.w - otherX * this.x - (otherY * this.y + otherZ * this.z);
        double _t22 = otherY * this.x + otherZ * this.w + (otherW * this.z - otherX * this.y);
        double _t23 = otherX * this.z + otherW * this.y + (otherY * this.w - otherZ * this.x);
        double _t27_inv = 1.0 / (_t21 * _t21 + (_t22 * _t22 + (_t23 * _t23 + _t20 * _t20)));
        d.x = _t20 * -_t27_inv;
        d.y = _t23 * -_t27_inv;
        d.z = _t22 * -_t27_inv;
        d.w = _t21 * _t27_inv;
        return d;
    }

    /**
     * Add {@code other} to this quaternion and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the quaternion to add
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat add(DoubleQuatR other, @Mutated DoubleQuat dest) {
        DoubleQuatImpl otherImpl = (DoubleQuatImpl) other;
        double otherX = otherImpl.x;
        double otherY = otherImpl.y;
        double otherZ = otherImpl.z;
        double otherW = otherImpl.w;
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        d.x = otherX + this.x;
        d.y = otherY + this.y;
        d.z = otherZ + this.z;
        d.w = otherW + this.w;
        return d;
    }

    /**
     * Add ({@code otherX}, {@code otherY}, {@code otherZ}, {@code otherW}) to this quaternion and
     * store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param otherX the {@code x} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherY the {@code y} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherZ the {@code z} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherW the {@code w} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat add(double otherX, double otherY, double otherZ, double otherW, @Mutated DoubleQuat dest) {
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        d.x = otherX + this.x;
        d.y = otherY + this.y;
        d.z = otherZ + this.z;
        d.w = otherW + this.w;
        return d;
    }

    /**
     * Multiply each component of this quaternion by {@code scalar} and store the result in
     * {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param scalar the factor to multiply each component by
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat mul(double scalar, @Mutated DoubleQuat dest) {
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        d.x = scalar * this.x;
        d.y = scalar * this.y;
        d.z = scalar * this.z;
        d.w = scalar * this.w;
        return d;
    }

    /**
     * Negate this quaternion and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat negate(@Mutated DoubleQuat dest) {
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        d.x = -this.x;
        d.y = -this.y;
        d.z = -this.z;
        d.w = -this.w;
        return d;
    }

    /**
     * Subtract {@code other} from this quaternion and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the quaternion to subtract
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat sub(DoubleQuatR other, @Mutated DoubleQuat dest) {
        DoubleQuatImpl otherImpl = (DoubleQuatImpl) other;
        double otherX = otherImpl.x;
        double otherY = otherImpl.y;
        double otherZ = otherImpl.z;
        double otherW = otherImpl.w;
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        d.x = this.x - otherX;
        d.y = this.y - otherY;
        d.z = this.z - otherZ;
        d.w = this.w - otherW;
        return d;
    }

    /**
     * Subtract ({@code otherX}, {@code otherY}, {@code otherZ}, {@code otherW}) from this
     * quaternion and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param otherX the {@code x} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherY the {@code y} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherZ the {@code z} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherW the {@code w} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat sub(double otherX, double otherY, double otherZ, double otherW, @Mutated DoubleQuat dest) {
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        d.x = this.x - otherX;
        d.y = this.y - otherY;
        d.z = this.z - otherZ;
        d.w = this.w - otherW;
        return d;
    }

    /**
     * Set this quaternion to the unit quaternion
     * {@code (sqrt(1 - u1) sin(2 PI u2), sqrt(1 - u1) cos(2 PI u2), sqrt(u1) sin(2 PI u3), sqrt(u1) cos(2 PI u3))},
     * Shoemake's construction: samples uniformly distributed in {@code [0, 1)} give a rotation
     * uniformly distributed over all rotations ({@code makeRandomRotation} draws them from a
     * {@link java.util.Random}).
     * <p>
     * Valid input: {@code u1} must lie in {@code [0, 1]}; {@code u2} must lie in {@code [0, 1]};
     * {@code u3} must lie in {@code [0, 1]}.
     *
     * @param u1 the sample that splits the unit length between {@code (x, y)} and {@code (z, w)},
     *        uniformly distributed in {@code [0, 1)} for a uniformly distributed rotation
     * @param u2 the fraction of a full turn of {@code (x, y)}, uniformly distributed in
     *        {@code [0, 1)} for a uniformly distributed rotation
     * @param u3 the fraction of a full turn of {@code (z, w)}, uniformly distributed in
     *        {@code [0, 1)} for a uniformly distributed rotation
     * @return this
     */
    @Mutated public DoubleQuat makeUniformRotation(double u1, double u2, double u3) {
        double _t0 = java.lang.Math.sqrt(u1);
        double _t1 = u2 * 6.283185307179586;
        double _t3 = u3 * 6.283185307179586;
        double _t4 = java.lang.Math.sqrt(1.0 - u1);
        this.x = Math.sinWithCos(_t1) * _t4;
        this.y = Math.cosWithSin(_t1) * _t4;
        this.z = Math.sinWithCos(_t3) * _t0;
        this.w = Math.cosWithSin(_t3) * _t0;
        return this;
    }

    /**
     * Set this quaternion to the given values.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param v the quaternion to copy
     * @return this
     */
    @Mutated public DoubleQuat set(DoubleQuatR v) {
        DoubleQuatImpl vImpl = (DoubleQuatImpl) v;
        double vX = vImpl.x;
        double vY = vImpl.y;
        double vZ = vImpl.z;
        double vW = vImpl.w;
        this.x = vX;
        this.y = vY;
        this.z = vZ;
        this.w = vW;
        return this;
    }

    /**
     * Set this quaternion to the given values.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param vX the {@code x} component of the quaternion {@code (vX, vY, vZ, vW)}
     * @param vY the {@code y} component of the quaternion {@code (vX, vY, vZ, vW)}
     * @param vZ the {@code z} component of the quaternion {@code (vX, vY, vZ, vW)}
     * @param vW the {@code w} component of the quaternion {@code (vX, vY, vZ, vW)}
     * @return this
     */
    @Mutated public DoubleQuat set(double vX, double vY, double vZ, double vW) {
        this.x = vX;
        this.y = vY;
        this.z = vZ;
        this.w = vW;
        return this;
    }

    /**
     * Convert this quaternion to {@code float} precision and store the result in {@code dest}.
     * <p>
     * The conversion may lose precision or range.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public FloatQuat toFloat(@Mutated FloatQuat dest) {
        FloatQuatImpl d = (FloatQuatImpl) dest;
        d.x = (float) this.x;
        d.y = (float) this.y;
        d.z = (float) this.z;
        d.w = (float) this.w;
        return d;
    }

    /**
     * Set this quaternion to the rotation (real) part of the unit dual quaternion {@code dq}.
     * <p>
     * Valid input: {@code dq} must be a unit dual quaternion.
     *
     * @param dq the dual quaternion to convert
     * @return this
     */
    @Mutated public DoubleQuat makeFromDualQuat(DoubleDualQuatR dq) {
        DoubleDualQuatImpl dqImpl = (DoubleDualQuatImpl) dq;
        double dqRX = dqImpl.rX;
        double dqRY = dqImpl.rY;
        double dqRZ = dqImpl.rZ;
        double dqRW = dqImpl.rW;
        this.x = dqRX;
        this.y = dqRY;
        this.z = dqRZ;
        this.w = dqRW;
        return this;
    }

    /**
     * Set this quaternion to the rotation (real) part of the unit dual quaternion ({@code dqRX},
     * {@code dqRY}, {@code dqRZ}, {@code dqRW}, {@code dqDX}, {@code dqDY}, {@code dqDZ},
     * {@code dqDW}).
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
    @Mutated public DoubleQuat makeFromDualQuat(double dqRX, double dqRY, double dqRZ, double dqRW, double dqDX, double dqDY, double dqDZ, double dqDW) {
        this.x = dqRX;
        this.y = dqRY;
        this.z = dqRZ;
        this.w = dqRW;
        return this;
    }

    /**
     * Set this quaternion to the rotation represented by the given matrix. The rotation block must
     * be orthonormal with determinant +1. Scale or shear can change the angle. Use
     * {@code getNormalizedRotation} to remove scale first.
     * <p>
     * Valid input: {@code m} must be a rotation matrix.
     *
     * @param m the matrix to convert
     * @return this
     */
    @Mutated public DoubleQuat makeFromMatrix(Double3x3R m) {
        Double3x3Impl mImpl = (Double3x3Impl) m;
        double _r0 = mImpl.m00;
        double _r1 = mImpl.m11;
        double _r2 = mImpl.m21;
        double _r3 = mImpl.m12;
        double _r4 = mImpl.m22;
        double _r5 = mImpl.m01;
        double _r6 = mImpl.m10;
        double _r7 = mImpl.m02;
        double _r8 = mImpl.m20;
        double _t0 = _r0 + _r1;
        double _t1 = _r2 - _r3;
        double _t2 = Math.max(_r1, _r4);
        double _t4 = _r5 + _r6;
        double _t6 = _r7 + _r8;
        double _t10 = _r4 + _t0;
        double _t14 = 1.0 + _t10;
        double _t15 = 1.0 + (_r0 - (_r1 + _r4));
        double _t16 = 1.0 + (_r1 - (_r0 + _r4));
        double _t17 = 1.0 + (_r4 - _t0);
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t14);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t16);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t17);
        this.x = _t10 > 0.0 ? _sp0 * _t1 : _r0 > _t2 ? 0.5 * java.lang.Math.sqrt(_t15) : _r1 > _r4 ? _sp1 * _t4 : _sp2 * _t6;
        return makeFromMatrix_s81574d1e_1(this, _r0, _r1, _r4, _t1, _t2, _t4, _t6, _r7 - _r8, _r3 + _r2, _r6 - _r5, _t10, _t14, _t16, _t17, _sp0, _sp1, _sp2, 0.5 / java.lang.Math.sqrt(_t15));
    }

    /**
     * Piece 2 of {@code makeFromMatrix}, split to fit the inline budget. Shared by 3 identical
     * private paths of {@code makeFromMatrix}; reached only through it.
     */
    private DoubleQuat makeFromMatrix_s81574d1e_1(DoubleQuatImpl d, double _r0, double _r1, double _r4, double _t1, double _t2, double _t4, double _t6, double _t7, double _t8, double _t9, double _t10, double _t14, double _t16, double _t17, double _sp0, double _sp1, double _sp2, double _sp3) {
        d.y = _t10 > 0.0 ? _sp0 * _t7 : _r0 > _t2 ? _sp3 * _t4 : _r1 > _r4 ? 0.5 * java.lang.Math.sqrt(_t16) : _sp2 * _t8;
        d.z = _t10 > 0.0 ? _sp0 * _t9 : _r0 > _t2 ? _sp3 * _t6 : _r1 > _r4 ? _sp1 * _t8 : 0.5 * java.lang.Math.sqrt(_t17);
        d.w = _t10 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t14) : _r0 > _t2 ? _sp3 * _t1 : _r1 > _r4 ? _sp1 * _t7 : _sp2 * _t9;
        return d;
    }

    /**
     * Set this quaternion to the rotation represented by the given matrix. The rotation block must
     * be orthonormal with determinant +1. Scale or shear can change the angle. Use
     * {@code getNormalizedRotation} to remove scale first.
     * <p>
     * Valid input: {@code m} must be a rigid transformation (a rotation with any translation).
     *
     * @param m the matrix to convert
     * @return this
     */
    @Mutated public DoubleQuat makeFromMatrix(Double3x4R m) {
        Double3x4Impl mImpl = (Double3x4Impl) m;
        double _r0 = mImpl.m00;
        double _r1 = mImpl.m11;
        double _r2 = mImpl.m21;
        double _r3 = mImpl.m12;
        double _r4 = mImpl.m22;
        double _r5 = mImpl.m01;
        double _r6 = mImpl.m10;
        double _r7 = mImpl.m02;
        double _r8 = mImpl.m20;
        double _t0 = _r0 + _r1;
        double _t1 = _r2 - _r3;
        double _t2 = Math.max(_r1, _r4);
        double _t4 = _r5 + _r6;
        double _t6 = _r7 + _r8;
        double _t10 = _r4 + _t0;
        double _t14 = 1.0 + _t10;
        double _t15 = 1.0 + (_r0 - (_r1 + _r4));
        double _t16 = 1.0 + (_r1 - (_r0 + _r4));
        double _t17 = 1.0 + (_r4 - _t0);
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t14);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t16);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t17);
        this.x = _t10 > 0.0 ? _sp0 * _t1 : _r0 > _t2 ? 0.5 * java.lang.Math.sqrt(_t15) : _r1 > _r4 ? _sp1 * _t4 : _sp2 * _t6;
        return makeFromMatrix_s81574d1e_1(this, _r0, _r1, _r4, _t1, _t2, _t4, _t6, _r7 - _r8, _r3 + _r2, _r6 - _r5, _t10, _t14, _t16, _t17, _sp0, _sp1, _sp2, 0.5 / java.lang.Math.sqrt(_t15));
    }

    /**
     * Set this quaternion to the rotation represented by the given matrix. The rotation block must
     * be orthonormal with determinant +1. Scale or shear can change the angle. Use
     * {@code getNormalizedRotation} to remove scale first.
     * <p>
     * Valid input: {@code m} must be a rigid transformation (a rotation with any translation).
     *
     * @param m the matrix to convert
     * @return this
     */
    @Mutated public DoubleQuat makeFromMatrix(Double4x4R m) {
        Double4x4Impl mImpl = (Double4x4Impl) m;
        double _r0 = mImpl.m00;
        double _r1 = mImpl.m11;
        double _r2 = mImpl.m21;
        double _r3 = mImpl.m12;
        double _r4 = mImpl.m22;
        double _r5 = mImpl.m01;
        double _r6 = mImpl.m10;
        double _r7 = mImpl.m02;
        double _r8 = mImpl.m20;
        double _t0 = _r0 + _r1;
        double _t1 = _r2 - _r3;
        double _t2 = Math.max(_r1, _r4);
        double _t4 = _r5 + _r6;
        double _t6 = _r7 + _r8;
        double _t10 = _r4 + _t0;
        double _t14 = 1.0 + _t10;
        double _t15 = 1.0 + (_r0 - (_r1 + _r4));
        double _t16 = 1.0 + (_r1 - (_r0 + _r4));
        double _t17 = 1.0 + (_r4 - _t0);
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t14);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t16);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t17);
        this.x = _t10 > 0.0 ? _sp0 * _t1 : _r0 > _t2 ? 0.5 * java.lang.Math.sqrt(_t15) : _r1 > _r4 ? _sp1 * _t4 : _sp2 * _t6;
        return makeFromMatrix_s81574d1e_1(this, _r0, _r1, _r4, _t1, _t2, _t4, _t6, _r7 - _r8, _r3 + _r2, _r6 - _r5, _t10, _t14, _t16, _t17, _sp0, _sp1, _sp2, 0.5 / java.lang.Math.sqrt(_t15));
    }

    /**
     * Convert this quaternion to a pure-rotation dual quaternion (zero dual part) and store the
     * result in {@code dest}.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public DoubleDualQuat toDualQuat(@Mutated DoubleDualQuat dest) {
        DoubleDualQuatImpl d = (DoubleDualQuatImpl) dest;
        d.rX = this.x;
        d.rY = this.y;
        d.rZ = this.z;
        d.rW = this.w;
        d.dX = 0.0;
        d.dY = 0.0;
        d.dZ = 0.0;
        d.dW = 0.0;
        return d;
    }

    /**
     * Compute the matrix representation of this quaternion and store the result in {@code dest}.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double4x4 toMatrix(@Mutated Double4x4 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return toMatrix_mulAdd(dest);
        Double4x4Impl d = (Double4x4Impl) dest;
        double _t0 = -this.y;
        double _t2 = -this.x;
        double _t3 = this.y + this.y;
        double _t4 = this.z + this.z;
        double _t5 = this.x + this.x;
        double _t6 = this.w * _t4;
        double _t7 = this.w * _t3;
        double _t8 = this.w * _t5;
        double _t9 = java.lang.Math.fma(-this.z, _t4, 1.0);
        d.m00 = java.lang.Math.fma(_t0, _t3, _t9);
        d.m10 = java.lang.Math.fma(this.y, _t5, _t6);
        d.m20 = java.lang.Math.fma(this.z, _t5, -_t7);
        d.m30 = 0.0;
        d.m01 = java.lang.Math.fma(this.y, _t5, -_t6);
        d.m11 = java.lang.Math.fma(_t2, _t5, _t9);
        d.m21 = java.lang.Math.fma(this.z, _t3, _t8);
        d.m31 = 0.0;
        d.m02 = java.lang.Math.fma(this.z, _t5, _t7);
        d.m12 = java.lang.Math.fma(this.z, _t3, -_t8);
        d.m22 = java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0));
        d.m32 = 0.0;
        d.m03 = 0.0;
        d.m13 = 0.0;
        d.m23 = 0.0;
        d.m33 = 1.0;
        d.properties = Joml.BIT_RIGID;
        return d;
    }

    /** {@code toMatrix} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double4x4 toMatrix_mulAdd(@Mutated Double4x4 dest) {
        Double4x4Impl d = (Double4x4Impl) dest;
        double _t0 = -this.y;
        double _t2 = -this.x;
        double _t3 = this.y + this.y;
        double _t4 = this.z + this.z;
        double _t5 = this.x + this.x;
        double _t6 = this.w * _t4;
        double _t7 = this.w * _t3;
        double _t8 = this.w * _t5;
        double _t9 = 1.0 - this.z * _t4;
        d.m00 = _t0 * _t3 + _t9;
        d.m10 = this.y * _t5 + _t6;
        d.m20 = this.z * _t5 - _t7;
        d.m30 = 0.0;
        d.m01 = this.y * _t5 - _t6;
        d.m11 = _t2 * _t5 + _t9;
        d.m21 = this.z * _t3 + _t8;
        d.m31 = 0.0;
        d.m02 = this.z * _t5 + _t7;
        d.m12 = this.z * _t3 - _t8;
        d.m22 = _t2 * _t5 + (_t0 * _t3 + 1.0);
        d.m32 = 0.0;
        d.m03 = 0.0;
        d.m13 = 0.0;
        d.m23 = 0.0;
        d.m33 = 1.0;
        d.properties = Joml.BIT_RIGID;
        return d;
    }

    /**
     * Compute the 3x3 rotation matrix representation of this quaternion and store the result in
     * {@code dest}.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3x3 toMatrix3x3(@Mutated Double3x3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return toMatrix3x3_mulAdd(dest);
        Double3x3Impl d = (Double3x3Impl) dest;
        double _t0 = -this.y;
        double _t2 = -this.x;
        double _t3 = this.y + this.y;
        double _t4 = this.z + this.z;
        double _t5 = this.x + this.x;
        double _t6 = this.w * _t4;
        double _t7 = this.w * _t3;
        double _t8 = this.w * _t5;
        double _t9 = java.lang.Math.fma(-this.z, _t4, 1.0);
        d.m00 = java.lang.Math.fma(_t0, _t3, _t9);
        d.m10 = java.lang.Math.fma(this.y, _t5, _t6);
        d.m20 = java.lang.Math.fma(this.z, _t5, -_t7);
        d.m01 = java.lang.Math.fma(this.y, _t5, -_t6);
        d.m11 = java.lang.Math.fma(_t2, _t5, _t9);
        d.m21 = java.lang.Math.fma(this.z, _t3, _t8);
        d.m02 = java.lang.Math.fma(this.z, _t5, _t7);
        d.m12 = java.lang.Math.fma(this.z, _t3, -_t8);
        d.m22 = java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0));
        d.properties = 0;
        return d;
    }

    /** {@code toMatrix3x3} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3x3 toMatrix3x3_mulAdd(@Mutated Double3x3 dest) {
        Double3x3Impl d = (Double3x3Impl) dest;
        double _t0 = -this.y;
        double _t2 = -this.x;
        double _t3 = this.y + this.y;
        double _t4 = this.z + this.z;
        double _t5 = this.x + this.x;
        double _t6 = this.w * _t4;
        double _t7 = this.w * _t3;
        double _t8 = this.w * _t5;
        double _t9 = 1.0 - this.z * _t4;
        d.m00 = _t0 * _t3 + _t9;
        d.m10 = this.y * _t5 + _t6;
        d.m20 = this.z * _t5 - _t7;
        d.m01 = this.y * _t5 - _t6;
        d.m11 = _t2 * _t5 + _t9;
        d.m21 = this.z * _t3 + _t8;
        d.m02 = this.z * _t5 + _t7;
        d.m12 = this.z * _t3 - _t8;
        d.m22 = _t2 * _t5 + (_t0 * _t3 + 1.0);
        d.properties = 0;
        return d;
    }

    /**
     * Compute the 3x4 matrix representation of this quaternion (the omitted last row is implicitly
     * {@code 0, 0, 0, 1}) and store the result in {@code dest}.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3x4 toMatrix3x4(@Mutated Double3x4 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return toMatrix3x4_mulAdd(dest);
        Double3x4Impl d = (Double3x4Impl) dest;
        double _t0 = -this.y;
        double _t2 = -this.x;
        double _t3 = this.y + this.y;
        double _t4 = this.z + this.z;
        double _t5 = this.x + this.x;
        double _t6 = this.w * _t4;
        double _t7 = this.w * _t3;
        double _t8 = this.w * _t5;
        double _t9 = java.lang.Math.fma(-this.z, _t4, 1.0);
        d.m00 = java.lang.Math.fma(_t0, _t3, _t9);
        d.m01 = java.lang.Math.fma(this.y, _t5, -_t6);
        d.m02 = java.lang.Math.fma(this.z, _t5, _t7);
        d.m03 = 0.0;
        d.m10 = java.lang.Math.fma(this.y, _t5, _t6);
        d.m11 = java.lang.Math.fma(_t2, _t5, _t9);
        d.m12 = java.lang.Math.fma(this.z, _t3, -_t8);
        d.m13 = 0.0;
        d.m20 = java.lang.Math.fma(this.z, _t5, -_t7);
        d.m21 = java.lang.Math.fma(this.z, _t3, _t8);
        d.m22 = java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0));
        d.m23 = 0.0;
        d.properties = Joml.BIT_RIGID;
        return d;
    }

    /** {@code toMatrix3x4} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3x4 toMatrix3x4_mulAdd(@Mutated Double3x4 dest) {
        Double3x4Impl d = (Double3x4Impl) dest;
        double _t0 = -this.y;
        double _t2 = -this.x;
        double _t3 = this.y + this.y;
        double _t4 = this.z + this.z;
        double _t5 = this.x + this.x;
        double _t6 = this.w * _t4;
        double _t7 = this.w * _t3;
        double _t8 = this.w * _t5;
        double _t9 = 1.0 - this.z * _t4;
        d.m00 = _t0 * _t3 + _t9;
        d.m01 = this.y * _t5 - _t6;
        d.m02 = this.z * _t5 + _t7;
        d.m03 = 0.0;
        d.m10 = this.y * _t5 + _t6;
        d.m11 = _t2 * _t5 + _t9;
        d.m12 = this.z * _t3 - _t8;
        d.m13 = 0.0;
        d.m20 = this.z * _t5 - _t7;
        d.m21 = this.z * _t3 + _t8;
        d.m22 = _t2 * _t5 + (_t0 * _t3 + 1.0);
        d.m23 = 0.0;
        d.properties = Joml.BIT_RIGID;
        return d;
    }

    /**
     * Decompose this quaternion into a twist about {@code axis} followed by a swing about an axis
     * perpendicular to it, storing them in {@code twist} and {@code swing} respectively, such that
     * {@code swing * twist} is this rotation (the twist acts on a vector first).
     * <p>
     * Equivalent to calling {@code getSwing} and {@code getTwist} separately, but shares the work.
     * The twist is the identity rotation ({@code IDENTITY} or its negation) when the rotation is a
     * pure swing; in the 180-degree perpendicular case, where it is undefined, it is
     * {@code IDENTITY}.
     * <p>
     * Valid input: {@code axis} must have unit length; this quaternion must have unit length.
     *
     * @param axis the rotation axis
     * @param swing receives the swing
     * @param twist receives the twist
     * @return this
     */
    public DoubleQuat decomposeSwingTwist(Double3R axis, @Mutated DoubleQuat swing, @Mutated DoubleQuat twist) {
        Double3Impl axisImpl = (Double3Impl) axis;
        double axisX = axisImpl.x;
        double axisY = axisImpl.y;
        double axisZ = axisImpl.z;
        if (org.joml2.internal.FmaSwitch.ON) return decomposeSwingTwist_fma(axisX, axisY, axisZ, swing, twist);
        return decomposeSwingTwist_mulAdd(axisX, axisY, axisZ, swing, twist);
    }

    /**
     * Decompose this quaternion into a twist about ({@code axisX}, {@code axisY}, {@code axisZ})
     * followed by a swing about an axis perpendicular to it, storing them in {@code twist} and
     * {@code swing} respectively, such that {@code swing * twist} is this rotation (the twist acts
     * on a vector first).
     * <p>
     * Equivalent to calling {@code getSwing} and {@code getTwist} separately, but shares the work.
     * The twist is the identity rotation ({@code IDENTITY} or its negation) when the rotation is a
     * pure swing; in the 180-degree perpendicular case, where it is undefined, it is
     * {@code IDENTITY}.
     * <p>
     * Valid input: {@code (axisX, axisY, axisZ)} must have unit length; this quaternion must have
     * unit length.
     *
     * @param axisX the {@code x} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @param axisY the {@code y} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @param axisZ the {@code z} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @param swing receives the swing
     * @param twist receives the twist
     * @return this
     */
    public DoubleQuat decomposeSwingTwist(double axisX, double axisY, double axisZ, @Mutated DoubleQuat swing, @Mutated DoubleQuat twist) {
        if (org.joml2.internal.FmaSwitch.ON) return decomposeSwingTwist_fma(axisX, axisY, axisZ, swing, twist);
        return decomposeSwingTwist_mulAdd(axisX, axisY, axisZ, swing, twist);
    }

    /** {@code decomposeSwingTwist} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat decomposeSwingTwist_fma(double axisX, double axisY, double axisZ, @Mutated DoubleQuat swing, @Mutated DoubleQuat twist) {
        DoubleQuatImpl d0 = (DoubleQuatImpl) swing;
        DoubleQuatImpl d1 = (DoubleQuatImpl) twist;
        double _t2 = java.lang.Math.fma(axisZ, this.z, java.lang.Math.fma(axisX, this.x, axisY * this.y));
        double _t4 = java.lang.Math.fma(this.w, this.w, _t2 * _t2);
        double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
        double _t8, _t9;
        if (_t4 > 1.0E-30) {
            _t8 = this.w * _t5;
            _t9 = _t2 * _t5;
        } else {
            _t8 = 1.0;
            _t9 = 0.0;
        }
        double _t10 = axisZ * _t9;
        double _t11 = axisY * _t9;
        double _t12 = axisX * _t9;
        double _rd0 = this.x;
        double _rd1 = this.y;
        d0.x = java.lang.Math.fma(-_rd1, _t10, java.lang.Math.fma(this.z, _t11, java.lang.Math.fma(_rd0, _t8, -this.w * _t12)));
        d0.y = java.lang.Math.fma(-this.z, _t12, java.lang.Math.fma(_rd0, _t10, java.lang.Math.fma(_rd1, _t8, -this.w * _t11)));
        d0.z = java.lang.Math.fma(-_rd0, _t11, java.lang.Math.fma(_rd1, _t12, java.lang.Math.fma(this.z, _t8, -this.w * _t10)));
        d0.w = _t4 > 1.0E-30 ? java.lang.Math.sqrt(_t4) : this.w;
        d1.x = _t12;
        d1.y = _t11;
        d1.z = _t10;
        d1.w = _t8;
        return this;
    }

    /** {@code decomposeSwingTwist} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat decomposeSwingTwist_mulAdd(double axisX, double axisY, double axisZ, @Mutated DoubleQuat swing, @Mutated DoubleQuat twist) {
        DoubleQuatImpl d0 = (DoubleQuatImpl) swing;
        DoubleQuatImpl d1 = (DoubleQuatImpl) twist;
        double _t2 = axisZ * this.z + (axisX * this.x + axisY * this.y);
        double _t4 = this.w * this.w + _t2 * _t2;
        double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
        double _t8, _t9;
        if (_t4 > 1.0E-30) {
            _t8 = this.w * _t5;
            _t9 = _t2 * _t5;
        } else {
            _t8 = 1.0;
            _t9 = 0.0;
        }
        double _t10 = axisZ * _t9;
        double _t11 = axisY * _t9;
        double _t12 = axisX * _t9;
        double _rd0 = this.x;
        double _rd1 = this.y;
        d0.x = this.z * _t11 + (_rd0 * _t8 - this.w * _t12) - _rd1 * _t10;
        d0.y = _rd0 * _t10 + (_rd1 * _t8 - this.w * _t11) - this.z * _t12;
        d0.z = _rd1 * _t12 + (this.z * _t8 - this.w * _t10) - _rd0 * _t11;
        d0.w = _t4 > 1.0E-30 ? java.lang.Math.sqrt(_t4) : this.w;
        d1.x = _t12;
        d1.y = _t11;
        d1.z = _t10;
        d1.w = _t8;
        return this;
    }

    /**
     * Extract the swing component of this quaternion: the rotation perpendicular to {@code axis} in
     * the swing-twist decomposition, and store the result in {@code dest}.
     * <p>
     * The swing carries the rotation that tilts the axis itself; its own axis is perpendicular to
     * the given one.
     * <p>
     * Valid input: {@code axis} must have unit length; this quaternion must have unit length.
     *
     * @param axis the rotation axis
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat getSwing(Double3R axis, @Mutated DoubleQuat dest) {
        Double3Impl axisImpl = (Double3Impl) axis;
        double axisX = axisImpl.x;
        double axisY = axisImpl.y;
        double axisZ = axisImpl.z;
        if (!org.joml2.internal.FmaSwitch.ON) return getSwing_mulAdd(axisX, axisY, axisZ, dest);
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t2 = java.lang.Math.fma(axisZ, this.z, java.lang.Math.fma(axisX, this.x, axisY * this.y));
        double _t4 = java.lang.Math.fma(this.w, this.w, _t2 * _t2);
        double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
        double _t8, _t9;
        if (_t4 > 1.0E-30) {
            _t8 = this.w * _t5;
            _t9 = _t2 * _t5;
        } else {
            _t8 = 1.0;
            _t9 = 0.0;
        }
        double _t10 = axisZ * _t9;
        double _t11 = axisY * _t9;
        double _t12 = axisX * _t9;
        double _rd0 = this.x;
        double _rd1 = this.y;
        d.x = java.lang.Math.fma(-_rd1, _t10, java.lang.Math.fma(this.z, _t11, java.lang.Math.fma(_rd0, _t8, -this.w * _t12)));
        d.y = java.lang.Math.fma(-this.z, _t12, java.lang.Math.fma(_rd0, _t10, java.lang.Math.fma(_rd1, _t8, -this.w * _t11)));
        d.z = java.lang.Math.fma(-_rd0, _t11, java.lang.Math.fma(_rd1, _t12, java.lang.Math.fma(this.z, _t8, -this.w * _t10)));
        d.w = _t4 > 1.0E-30 ? java.lang.Math.sqrt(_t4) : this.w;
        return d;
    }

    /**
     * Extract the swing component of this quaternion: the rotation perpendicular to ({@code axisX},
     * {@code axisY}, {@code axisZ}) in the swing-twist decomposition, and store the result in
     * {@code dest}.
     * <p>
     * The swing carries the rotation that tilts the axis itself; its own axis is perpendicular to
     * the given one.
     * <p>
     * Valid input: {@code (axisX, axisY, axisZ)} must have unit length; this quaternion must have
     * unit length.
     *
     * @param axisX the {@code x} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @param axisY the {@code y} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @param axisZ the {@code z} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat getSwing(double axisX, double axisY, double axisZ, @Mutated DoubleQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getSwing_mulAdd(axisX, axisY, axisZ, dest);
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t2 = java.lang.Math.fma(axisZ, this.z, java.lang.Math.fma(axisX, this.x, axisY * this.y));
        double _t4 = java.lang.Math.fma(this.w, this.w, _t2 * _t2);
        double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
        double _t8, _t9;
        if (_t4 > 1.0E-30) {
            _t8 = this.w * _t5;
            _t9 = _t2 * _t5;
        } else {
            _t8 = 1.0;
            _t9 = 0.0;
        }
        double _t10 = axisZ * _t9;
        double _t11 = axisY * _t9;
        double _t12 = axisX * _t9;
        double _rd0 = this.x;
        double _rd1 = this.y;
        d.x = java.lang.Math.fma(-_rd1, _t10, java.lang.Math.fma(this.z, _t11, java.lang.Math.fma(_rd0, _t8, -this.w * _t12)));
        d.y = java.lang.Math.fma(-this.z, _t12, java.lang.Math.fma(_rd0, _t10, java.lang.Math.fma(_rd1, _t8, -this.w * _t11)));
        d.z = java.lang.Math.fma(-_rd0, _t11, java.lang.Math.fma(_rd1, _t12, java.lang.Math.fma(this.z, _t8, -this.w * _t10)));
        d.w = _t4 > 1.0E-30 ? java.lang.Math.sqrt(_t4) : this.w;
        return d;
    }

    /** {@code getSwing} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat getSwing_mulAdd(double axisX, double axisY, double axisZ, @Mutated DoubleQuat dest) {
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t2 = axisZ * this.z + (axisX * this.x + axisY * this.y);
        double _t4 = this.w * this.w + _t2 * _t2;
        double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
        double _t8, _t9;
        if (_t4 > 1.0E-30) {
            _t8 = this.w * _t5;
            _t9 = _t2 * _t5;
        } else {
            _t8 = 1.0;
            _t9 = 0.0;
        }
        double _t10 = axisZ * _t9;
        double _t11 = axisY * _t9;
        double _t12 = axisX * _t9;
        double _rd0 = this.x;
        double _rd1 = this.y;
        d.x = this.z * _t11 + (_rd0 * _t8 - this.w * _t12) - _rd1 * _t10;
        d.y = _rd0 * _t10 + (_rd1 * _t8 - this.w * _t11) - this.z * _t12;
        d.z = _rd1 * _t12 + (this.z * _t8 - this.w * _t10) - _rd0 * _t11;
        d.w = _t4 > 1.0E-30 ? java.lang.Math.sqrt(_t4) : this.w;
        return d;
    }

    /**
     * Extract the twist component of this quaternion: the rotation about {@code axis} in the
     * swing-twist decomposition, and store the result in {@code dest}.
     * <p>
     * The twist is the rotation about the axis alone; it is the identity rotation ({@code IDENTITY}
     * or its negation) when the rotation is a pure swing, and {@code IDENTITY} in the 180-degree
     * perpendicular case where the twist angle is undefined.
     * <p>
     * Valid input: {@code axis} must have unit length.
     *
     * @param axis the rotation axis
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat getTwist(Double3R axis, @Mutated DoubleQuat dest) {
        Double3Impl axisImpl = (Double3Impl) axis;
        double axisX = axisImpl.x;
        double axisY = axisImpl.y;
        double axisZ = axisImpl.z;
        if (org.joml2.internal.FmaSwitch.ON) {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _t2 = java.lang.Math.fma(axisZ, this.z, java.lang.Math.fma(axisX, this.x, axisY * this.y));
            double _t4 = java.lang.Math.fma(this.w, this.w, _t2 * _t2);
            double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
            double _t7 = _t4 > 1.0E-30 ? _t2 * _t5 : 0.0;
            d.x = axisX * _t7;
            d.y = axisY * _t7;
            d.z = axisZ * _t7;
            d.w = _t4 > 1.0E-30 ? this.w * _t5 : 1.0;
            return d;
        } else {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _t2 = axisZ * this.z + (axisX * this.x + axisY * this.y);
            double _t4 = this.w * this.w + _t2 * _t2;
            double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
            double _t7 = _t4 > 1.0E-30 ? _t2 * _t5 : 0.0;
            d.x = axisX * _t7;
            d.y = axisY * _t7;
            d.z = axisZ * _t7;
            d.w = _t4 > 1.0E-30 ? this.w * _t5 : 1.0;
            return d;
        }
    }

    /**
     * Extract the twist component of this quaternion: the rotation about ({@code axisX},
     * {@code axisY}, {@code axisZ}) in the swing-twist decomposition, and store the result in
     * {@code dest}.
     * <p>
     * The twist is the rotation about the axis alone; it is the identity rotation ({@code IDENTITY}
     * or its negation) when the rotation is a pure swing, and {@code IDENTITY} in the 180-degree
     * perpendicular case where the twist angle is undefined.
     * <p>
     * Valid input: {@code (axisX, axisY, axisZ)} must have unit length.
     *
     * @param axisX the {@code x} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @param axisY the {@code y} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @param axisZ the {@code z} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat getTwist(double axisX, double axisY, double axisZ, @Mutated DoubleQuat dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _t2 = java.lang.Math.fma(axisZ, this.z, java.lang.Math.fma(axisX, this.x, axisY * this.y));
            double _t4 = java.lang.Math.fma(this.w, this.w, _t2 * _t2);
            double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
            double _t7 = _t4 > 1.0E-30 ? _t2 * _t5 : 0.0;
            d.x = axisX * _t7;
            d.y = axisY * _t7;
            d.z = axisZ * _t7;
            d.w = _t4 > 1.0E-30 ? this.w * _t5 : 1.0;
            return d;
        } else {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _t2 = axisZ * this.z + (axisX * this.x + axisY * this.y);
            double _t4 = this.w * this.w + _t2 * _t2;
            double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
            double _t7 = _t4 > 1.0E-30 ? _t2 * _t5 : 0.0;
            d.x = axisX * _t7;
            d.y = axisY * _t7;
            d.z = axisZ * _t7;
            d.w = _t4 > 1.0E-30 ? this.w * _t5 : 1.0;
            return d;
        }
    }

    /**
     * Set this quaternion to the identity.
     * <p>
     * Valid input: no input required.
     *
     * @return this
     */
    @Mutated public DoubleQuat makeIdentity() {
        this.x = 0.0;
        this.y = 0.0;
        this.z = 0.0;
        this.w = 1.0;
        return this;
    }

    /**
     * Set all components of this quaternion to zero.
     * <p>
     * Valid input: no input required.
     *
     * @return this
     */
    @Mutated public DoubleQuat makeZero() {
        this.x = 0.0;
        this.y = 0.0;
        this.z = 0.0;
        this.w = 0.0;
        return this;
    }

    /**
     * Linearly interpolate between this quaternion and {@code other} using the interpolation factor
     * {@code t} and store the result in {@code dest}.
     * <p>
     * The interpolation starts at this quaternion (interpolation factor {@code 0}) and ends at
     * {@code other} (interpolation factor {@code 1}). Each linearly interpolated component is
     * {@code this + (other - this) * t}, as in JOML and glMatrix: monotone in {@code t} and exact
     * at {@code 0}, but at {@code 1} exact only up to the rounding of {@code other - this}, which
     * shows when this component is much larger in magnitude than the other one (1e17 towards 1 ends
     * at 0).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the quaternion to interpolate towards
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat lerp(DoubleQuatR other, double t, @Mutated DoubleQuat dest) {
        DoubleQuatImpl otherImpl = (DoubleQuatImpl) other;
        double otherX = otherImpl.x;
        double otherY = otherImpl.y;
        double otherZ = otherImpl.z;
        double otherW = otherImpl.w;
        if (org.joml2.internal.FmaSwitch.ON) {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            d.x = java.lang.Math.fma(t, otherX - this.x, this.x);
            d.y = java.lang.Math.fma(t, otherY - this.y, this.y);
            d.z = java.lang.Math.fma(t, otherZ - this.z, this.z);
            d.w = java.lang.Math.fma(t, otherW - this.w, this.w);
            return d;
        } else {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            d.x = t * (otherX - this.x) + this.x;
            d.y = t * (otherY - this.y) + this.y;
            d.z = t * (otherZ - this.z) + this.z;
            d.w = t * (otherW - this.w) + this.w;
            return d;
        }
    }

    /**
     * Linearly interpolate between this quaternion and ({@code otherX}, {@code otherY},
     * {@code otherZ}, {@code otherW}) using the interpolation factor {@code t} and store the result
     * in {@code dest}.
     * <p>
     * The interpolation starts at this quaternion (interpolation factor {@code 0}) and ends at
     * ({@code otherX}, {@code otherY}, {@code otherZ}, {@code otherW}) (interpolation factor
     * {@code 1}). Each linearly interpolated component is {@code this + (other - this) * t}, as in
     * JOML and glMatrix: monotone in {@code t} and exact at {@code 0}, but at {@code 1} exact only
     * up to the rounding of {@code other - this}, which shows when this component is much larger in
     * magnitude than the other one (1e17 towards 1 ends at 0).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param otherX the {@code x} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherY the {@code y} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherZ the {@code z} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherW the {@code w} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat lerp(double otherX, double otherY, double otherZ, double otherW, double t, @Mutated DoubleQuat dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            d.x = java.lang.Math.fma(t, otherX - this.x, this.x);
            d.y = java.lang.Math.fma(t, otherY - this.y, this.y);
            d.z = java.lang.Math.fma(t, otherZ - this.z, this.z);
            d.w = java.lang.Math.fma(t, otherW - this.w, this.w);
            return d;
        } else {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            d.x = t * (otherX - this.x) + this.x;
            d.y = t * (otherY - this.y) + this.y;
            d.z = t * (otherZ - this.z) + this.z;
            d.w = t * (otherW - this.w) + this.w;
            return d;
        }
    }

    /**
     * Interpolate between this quaternion and {@code target} using the interpolation factor
     * {@code alpha} and normalize the result and store the result in {@code dest}.
     * <p>
     * The interpolation starts at this quaternion (interpolation factor {@code 0}) and ends at
     * {@code target} (interpolation factor {@code 1}).
     * <p>
     * Valid input: {@code alpha} must lie in {@code [0, 1]}.
     *
     * @param target the target rotation
     * @param alpha the interpolation factor, typically within {@code [0, 1]}
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat nlerp(DoubleQuatR target, double alpha, @Mutated DoubleQuat dest) {
        DoubleQuatImpl targetImpl = (DoubleQuatImpl) target;
        double targetX = targetImpl.x;
        double targetY = targetImpl.y;
        double targetZ = targetImpl.z;
        double targetW = targetImpl.w;
        if (!org.joml2.internal.FmaSwitch.ON) return nlerp_mulAdd(targetX, targetY, targetZ, targetW, alpha, dest);
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t0 = 1.0 - alpha;
        double _t5 = java.lang.Math.fma(alpha, targetW, this.w * _t0);
        double _t6 = java.lang.Math.fma(alpha, targetZ, this.z * _t0);
        double _t7 = java.lang.Math.fma(alpha, targetX, this.x * _t0);
        double _t8 = java.lang.Math.fma(alpha, targetY, this.y * _t0);
        double _t12 = java.lang.Math.fma(_t5, _t5, java.lang.Math.fma(_t6, _t6, java.lang.Math.fma(_t7, _t7, _t8 * _t8)));
        double _t13 = 1.0 / java.lang.Math.sqrt(_t12);
        if (_t12 != 0.0) {
            d.x = _t7 * _t13;
            d.y = _t8 * _t13;
            d.z = _t6 * _t13;
            d.w = _t5 * _t13;
        } else {
            d.x = 0.0;
            d.y = 0.0;
            d.z = 0.0;
            d.w = 0.0;
        }
        return d;
    }

    /**
     * Interpolate between this quaternion and ({@code targetX}, {@code targetY}, {@code targetZ},
     * {@code targetW}) using the interpolation factor {@code alpha} and normalize the result and
     * store the result in {@code dest}.
     * <p>
     * The interpolation starts at this quaternion (interpolation factor {@code 0}) and ends at
     * ({@code targetX}, {@code targetY}, {@code targetZ}, {@code targetW}) (interpolation factor
     * {@code 1}).
     * <p>
     * Valid input: {@code alpha} must lie in {@code [0, 1]}.
     *
     * @param targetX the {@code x} component of the quaternion
     *        {@code (targetX, targetY, targetZ, targetW)}
     * @param targetY the {@code y} component of the quaternion
     *        {@code (targetX, targetY, targetZ, targetW)}
     * @param targetZ the {@code z} component of the quaternion
     *        {@code (targetX, targetY, targetZ, targetW)}
     * @param targetW the {@code w} component of the quaternion
     *        {@code (targetX, targetY, targetZ, targetW)}
     * @param alpha the interpolation factor, typically within {@code [0, 1]}
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat nlerp(double targetX, double targetY, double targetZ, double targetW, double alpha, @Mutated DoubleQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return nlerp_mulAdd(targetX, targetY, targetZ, targetW, alpha, dest);
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t0 = 1.0 - alpha;
        double _t5 = java.lang.Math.fma(alpha, targetW, this.w * _t0);
        double _t6 = java.lang.Math.fma(alpha, targetZ, this.z * _t0);
        double _t7 = java.lang.Math.fma(alpha, targetX, this.x * _t0);
        double _t8 = java.lang.Math.fma(alpha, targetY, this.y * _t0);
        double _t12 = java.lang.Math.fma(_t5, _t5, java.lang.Math.fma(_t6, _t6, java.lang.Math.fma(_t7, _t7, _t8 * _t8)));
        double _t13 = 1.0 / java.lang.Math.sqrt(_t12);
        if (_t12 != 0.0) {
            d.x = _t7 * _t13;
            d.y = _t8 * _t13;
            d.z = _t6 * _t13;
            d.w = _t5 * _t13;
        } else {
            d.x = 0.0;
            d.y = 0.0;
            d.z = 0.0;
            d.w = 0.0;
        }
        return d;
    }

    /** {@code nlerp} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat nlerp_mulAdd(double targetX, double targetY, double targetZ, double targetW, double alpha, @Mutated DoubleQuat dest) {
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t0 = 1.0 - alpha;
        double _t5 = alpha * targetW + this.w * _t0;
        double _t6 = alpha * targetZ + this.z * _t0;
        double _t7 = alpha * targetX + this.x * _t0;
        double _t8 = alpha * targetY + this.y * _t0;
        double _t12 = _t5 * _t5 + (_t6 * _t6 + (_t7 * _t7 + _t8 * _t8));
        double _t13 = 1.0 / java.lang.Math.sqrt(_t12);
        if (_t12 != 0.0) {
            d.x = _t7 * _t13;
            d.y = _t8 * _t13;
            d.z = _t6 * _t13;
            d.w = _t5 * _t13;
        } else {
            d.x = 0.0;
            d.y = 0.0;
            d.z = 0.0;
            d.w = 0.0;
        }
        return d;
    }

    /**
     * Interpolate along the shortest path between this quaternion and {@code target} using the
     * interpolation factor {@code alpha} and normalize the result and store the result in
     * {@code dest}.
     * <p>
     * The interpolation starts at this quaternion (interpolation factor {@code 0}) and ends at
     * {@code target} (interpolation factor {@code 1}), or at its negation - the same rotation -
     * when the two quaternions' dot product is negative.
     * <p>
     * Valid input: {@code alpha} must lie in {@code [0, 1]}.
     *
     * @param target the target rotation
     * @param alpha the interpolation factor, typically within {@code [0, 1]}
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat nlerpShortest(DoubleQuatR target, double alpha, @Mutated DoubleQuat dest) {
        DoubleQuatImpl targetImpl = (DoubleQuatImpl) target;
        double targetX = targetImpl.x;
        double targetY = targetImpl.y;
        double targetZ = targetImpl.z;
        double targetW = targetImpl.w;
        if (!org.joml2.internal.FmaSwitch.ON) return nlerpShortest_mulAdd(targetX, targetY, targetZ, targetW, alpha, dest);
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t0 = 1.0 - alpha;
        double _t5 = java.lang.Math.fma(this.w, targetW, java.lang.Math.fma(this.z, targetZ, java.lang.Math.fma(this.x, targetX, this.y * targetY))) < 0.0 ? -alpha : alpha;
        double _t10 = java.lang.Math.fma(this.w, _t0, targetW * _t5);
        double _t11 = java.lang.Math.fma(this.z, _t0, targetZ * _t5);
        double _t12 = java.lang.Math.fma(this.x, _t0, targetX * _t5);
        double _t13 = java.lang.Math.fma(this.y, _t0, targetY * _t5);
        double _t17 = java.lang.Math.fma(_t10, _t10, java.lang.Math.fma(_t11, _t11, java.lang.Math.fma(_t12, _t12, _t13 * _t13)));
        double _t18 = 1.0 / java.lang.Math.sqrt(_t17);
        if (_t17 != 0.0) {
            d.x = _t12 * _t18;
            d.y = _t13 * _t18;
            d.z = _t11 * _t18;
            d.w = _t10 * _t18;
        } else {
            d.x = 0.0;
            d.y = 0.0;
            d.z = 0.0;
            d.w = 0.0;
        }
        return d;
    }

    /**
     * Interpolate along the shortest path between this quaternion and ({@code targetX},
     * {@code targetY}, {@code targetZ}, {@code targetW}) using the interpolation factor
     * {@code alpha} and normalize the result and store the result in {@code dest}.
     * <p>
     * The interpolation starts at this quaternion (interpolation factor {@code 0}) and ends at
     * ({@code targetX}, {@code targetY}, {@code targetZ}, {@code targetW}) (interpolation factor
     * {@code 1}), or at its negation - the same rotation - when the two quaternions' dot product is
     * negative.
     * <p>
     * Valid input: {@code alpha} must lie in {@code [0, 1]}.
     *
     * @param targetX the {@code x} component of the quaternion
     *        {@code (targetX, targetY, targetZ, targetW)}
     * @param targetY the {@code y} component of the quaternion
     *        {@code (targetX, targetY, targetZ, targetW)}
     * @param targetZ the {@code z} component of the quaternion
     *        {@code (targetX, targetY, targetZ, targetW)}
     * @param targetW the {@code w} component of the quaternion
     *        {@code (targetX, targetY, targetZ, targetW)}
     * @param alpha the interpolation factor, typically within {@code [0, 1]}
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat nlerpShortest(double targetX, double targetY, double targetZ, double targetW, double alpha, @Mutated DoubleQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return nlerpShortest_mulAdd(targetX, targetY, targetZ, targetW, alpha, dest);
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t0 = 1.0 - alpha;
        double _t5 = java.lang.Math.fma(this.w, targetW, java.lang.Math.fma(this.z, targetZ, java.lang.Math.fma(this.x, targetX, this.y * targetY))) < 0.0 ? -alpha : alpha;
        double _t10 = java.lang.Math.fma(this.w, _t0, targetW * _t5);
        double _t11 = java.lang.Math.fma(this.z, _t0, targetZ * _t5);
        double _t12 = java.lang.Math.fma(this.x, _t0, targetX * _t5);
        double _t13 = java.lang.Math.fma(this.y, _t0, targetY * _t5);
        double _t17 = java.lang.Math.fma(_t10, _t10, java.lang.Math.fma(_t11, _t11, java.lang.Math.fma(_t12, _t12, _t13 * _t13)));
        double _t18 = 1.0 / java.lang.Math.sqrt(_t17);
        if (_t17 != 0.0) {
            d.x = _t12 * _t18;
            d.y = _t13 * _t18;
            d.z = _t11 * _t18;
            d.w = _t10 * _t18;
        } else {
            d.x = 0.0;
            d.y = 0.0;
            d.z = 0.0;
            d.w = 0.0;
        }
        return d;
    }

    /** {@code nlerpShortest} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat nlerpShortest_mulAdd(double targetX, double targetY, double targetZ, double targetW, double alpha, @Mutated DoubleQuat dest) {
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t0 = 1.0 - alpha;
        double _t5 = this.w * targetW + (this.z * targetZ + (this.x * targetX + this.y * targetY)) < 0.0 ? -alpha : alpha;
        double _t10 = this.w * _t0 + targetW * _t5;
        double _t11 = this.z * _t0 + targetZ * _t5;
        double _t12 = this.x * _t0 + targetX * _t5;
        double _t13 = this.y * _t0 + targetY * _t5;
        double _t17 = _t10 * _t10 + (_t11 * _t11 + (_t12 * _t12 + _t13 * _t13));
        double _t18 = 1.0 / java.lang.Math.sqrt(_t17);
        if (_t17 != 0.0) {
            d.x = _t12 * _t18;
            d.y = _t13 * _t18;
            d.z = _t11 * _t18;
            d.w = _t10 * _t18;
        } else {
            d.x = 0.0;
            d.y = 0.0;
            d.z = 0.0;
            d.w = 0.0;
        }
        return d;
    }

    /**
     * Spherically interpolate between this quaternion and {@code target} using the interpolation
     * factor {@code alpha} and store the result in {@code dest}.
     * <p>
     * This method interpolates along the arc as given: when the two quaternions' dot product is
     * negative, the longer path around the sphere is taken. Use {@link #slerpShortest} (or negate
     * one operand) to always interpolate along the shorter arc. For nearly opposite quaternions -
     * nearly the same rotation, taken the long way round - both interpolation weights grow like 1 /
     * sin of the angle between them and largely cancel, so the error grows like an ulp over that
     * sine, up to a few percent at the smallest one this method still interpolates along (1e-6 in
     * {@code float}, 1e-14 in {@code double}); the shorter arc has no such loss.
     * <p>
     * The interpolation starts at this quaternion (interpolation factor {@code 0}) and ends at
     * {@code target} (interpolation factor {@code 1}).
     * <p>
     * Valid input: {@code target} must have unit length; this quaternion must have unit length;
     * {@code alpha} must lie in {@code [0, 1]}.
     *
     * @param target the target rotation
     * @param alpha the interpolation factor, typically within {@code [0, 1]}
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat slerp(DoubleQuatR target, double alpha, @Mutated DoubleQuat dest) {
        DoubleQuatImpl targetImpl = (DoubleQuatImpl) target;
        return slerp(targetImpl.x, targetImpl.y, targetImpl.z, targetImpl.w, alpha, dest);
    }

    /**
     * Spherically interpolate between this quaternion and ({@code targetX}, {@code targetY},
     * {@code targetZ}, {@code targetW}) using the interpolation factor {@code alpha} and store the
     * result in {@code dest}.
     * <p>
     * This method interpolates along the arc as given: when the two quaternions' dot product is
     * negative, the longer path around the sphere is taken. Use {@link #slerpShortest} (or negate
     * one operand) to always interpolate along the shorter arc. For nearly opposite quaternions -
     * nearly the same rotation, taken the long way round - both interpolation weights grow like 1 /
     * sin of the angle between them and largely cancel, so the error grows like an ulp over that
     * sine, up to a few percent at the smallest one this method still interpolates along (1e-6 in
     * {@code float}, 1e-14 in {@code double}); the shorter arc has no such loss.
     * <p>
     * The interpolation starts at this quaternion (interpolation factor {@code 0}) and ends at
     * ({@code targetX}, {@code targetY}, {@code targetZ}, {@code targetW}) (interpolation factor
     * {@code 1}).
     * <p>
     * Valid input: {@code (targetX, targetY, targetZ, targetW)} must have unit length; this
     * quaternion must have unit length; {@code alpha} must lie in {@code [0, 1]}.
     *
     * @param targetX the {@code x} component of the quaternion
     *        {@code (targetX, targetY, targetZ, targetW)}
     * @param targetY the {@code y} component of the quaternion
     *        {@code (targetX, targetY, targetZ, targetW)}
     * @param targetZ the {@code z} component of the quaternion
     *        {@code (targetX, targetY, targetZ, targetW)}
     * @param targetW the {@code w} component of the quaternion
     *        {@code (targetX, targetY, targetZ, targetW)}
     * @param alpha the interpolation factor, typically within {@code [0, 1]}
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat slerp(double targetX, double targetY, double targetZ, double targetW, double alpha, @Mutated DoubleQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return slerp_mulAdd(targetX, targetY, targetZ, targetW, alpha, dest);
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t2 = this.w + targetW;
        double _t3 = this.z + targetZ;
        double _t4 = this.x + targetX;
        double _t5 = this.y + targetY;
        double _t10 = Math.min(4.0, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5))));
        double _t14 = Math.min(alpha, 1.0 - alpha) * quatArcAngle(_t10);
        double _ct0 = java.lang.Math.sqrt((4.0 - _t10) * _t10);
        if (!(_ct0 > 2.0E-14 && _ct0 < Double.POSITIVE_INFINITY)) return slerp_degenerate_fma(targetX, targetY, targetZ, targetW, alpha, dest);
        double _t22 = 2.0 * Math.sinWithCos(_t14) / _ct0;
        double _t24 = java.lang.Math.fma(java.lang.Math.fma(-0.5, _t10, 1.0), _t22, Math.cosWithSin(_t14));
        double _t25, _t26;
        if (alpha < 0.5) {
            _t25 = _t24;
            _t26 = _t22;
        } else {
            _t25 = _t22;
            _t26 = _t24;
        }
        d.x = java.lang.Math.fma(this.x, _t25, targetX * _t26);
        d.y = java.lang.Math.fma(this.y, _t25, targetY * _t26);
        d.z = java.lang.Math.fma(this.z, _t25, targetZ * _t26);
        d.w = java.lang.Math.fma(this.w, _t25, targetW * _t26);
        return d;
    }

    /** {@code slerp} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat slerp_mulAdd(double targetX, double targetY, double targetZ, double targetW, double alpha, @Mutated DoubleQuat dest) {
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t2 = this.w + targetW;
        double _t3 = this.z + targetZ;
        double _t4 = this.x + targetX;
        double _t5 = this.y + targetY;
        double _t10 = Math.min(4.0, _t2 * _t2 + (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5)));
        double _t14 = Math.min(alpha, 1.0 - alpha) * quatArcAngle(_t10);
        double _ct0 = java.lang.Math.sqrt((4.0 - _t10) * _t10);
        if (!(_ct0 > 2.0E-14 && _ct0 < Double.POSITIVE_INFINITY)) return slerp_degenerate_mulAdd(targetX, targetY, targetZ, targetW, alpha, dest);
        double _t22 = 2.0 * Math.sinWithCos(_t14) / _ct0;
        double _t24 = (1.0 - 0.5 * _t10) * _t22 + Math.cosWithSin(_t14);
        double _t25, _t26;
        if (alpha < 0.5) {
            _t25 = _t24;
            _t26 = _t22;
        } else {
            _t25 = _t22;
            _t26 = _t24;
        }
        d.x = this.x * _t25 + targetX * _t26;
        d.y = this.y * _t25 + targetY * _t26;
        d.z = this.z * _t25 + targetZ * _t26;
        d.w = this.w * _t25 + targetW * _t26;
        return d;
    }

    /**
     * Degenerate-arc path of {@code slerp}: its methods leave here when the two quaternions are
     * equal or opposite to within the precision (the sine of the angle between them is too small to
     * divide by) or NaN; reached only through them.
     */
    private DoubleQuat slerp_degenerate_fma(double targetX, double targetY, double targetZ, double targetW, double alpha, @Mutated DoubleQuat dest) {
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t1 = this.w + targetW;
        double _t2 = this.z + targetZ;
        double _t3 = this.x + targetX;
        double _t4 = this.y + targetY;
        double _t5 = alpha < 0.5 ? 1.0 : 0.0;
        double _t11 = Math.min(4.0, java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, _t4 * _t4))));
        double _t13, _t14;
        if (_t11 > 4.0 - _t11) {
            _t13 = 1.0 - alpha;
            _t14 = alpha;
        } else {
            _t13 = _t5;
            _t14 = 1.0 - _t5;
        }
        d.x = java.lang.Math.fma(this.x, _t13, targetX * _t14);
        d.y = java.lang.Math.fma(this.y, _t13, targetY * _t14);
        d.z = java.lang.Math.fma(this.z, _t13, targetZ * _t14);
        d.w = java.lang.Math.fma(this.w, _t13, targetW * _t14);
        return d;
    }

    /**
     * Degenerate-arc path of {@code slerp}: its methods leave here when the two quaternions are
     * equal or opposite to within the precision (the sine of the angle between them is too small to
     * divide by) or NaN; reached only through them.
     */
    private DoubleQuat slerp_degenerate_mulAdd(double targetX, double targetY, double targetZ, double targetW, double alpha, @Mutated DoubleQuat dest) {
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t1 = this.w + targetW;
        double _t2 = this.z + targetZ;
        double _t3 = this.x + targetX;
        double _t4 = this.y + targetY;
        double _t5 = alpha < 0.5 ? 1.0 : 0.0;
        double _t11 = Math.min(4.0, _t1 * _t1 + (_t2 * _t2 + (_t3 * _t3 + _t4 * _t4)));
        double _t13, _t14;
        if (_t11 > 4.0 - _t11) {
            _t13 = 1.0 - alpha;
            _t14 = alpha;
        } else {
            _t13 = _t5;
            _t14 = 1.0 - _t5;
        }
        d.x = this.x * _t13 + targetX * _t14;
        d.y = this.y * _t13 + targetY * _t14;
        d.z = this.z * _t13 + targetZ * _t14;
        d.w = this.w * _t13 + targetW * _t14;
        return d;
    }

    /**
     * Spherically interpolate along the shortest path between this quaternion and {@code target}
     * using the interpolation factor {@code alpha} and store the result in {@code dest}.
     * <p>
     * The interpolation starts at this quaternion (interpolation factor {@code 0}) and ends at
     * {@code target} (interpolation factor {@code 1}), or at its negation - the same rotation -
     * when the two quaternions' dot product is negative.
     * <p>
     * Valid input: {@code target} must have unit length; this quaternion must have unit length;
     * {@code alpha} must lie in {@code [0, 1]}.
     *
     * @param target the target rotation
     * @param alpha the interpolation factor, typically within {@code [0, 1]}
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat slerpShortest(DoubleQuatR target, double alpha, @Mutated DoubleQuat dest) {
        DoubleQuatImpl targetImpl = (DoubleQuatImpl) target;
        return slerpShortest(targetImpl.x, targetImpl.y, targetImpl.z, targetImpl.w, alpha, dest);
    }

    /**
     * Spherically interpolate along the shortest path between this quaternion and ({@code targetX},
     * {@code targetY}, {@code targetZ}, {@code targetW}) using the interpolation factor
     * {@code alpha} and store the result in {@code dest}.
     * <p>
     * The interpolation starts at this quaternion (interpolation factor {@code 0}) and ends at
     * ({@code targetX}, {@code targetY}, {@code targetZ}, {@code targetW}) (interpolation factor
     * {@code 1}), or at its negation - the same rotation - when the two quaternions' dot product is
     * negative.
     * <p>
     * Valid input: {@code (targetX, targetY, targetZ, targetW)} must have unit length; this
     * quaternion must have unit length; {@code alpha} must lie in {@code [0, 1]}.
     *
     * @param targetX the {@code x} component of the quaternion
     *        {@code (targetX, targetY, targetZ, targetW)}
     * @param targetY the {@code y} component of the quaternion
     *        {@code (targetX, targetY, targetZ, targetW)}
     * @param targetZ the {@code z} component of the quaternion
     *        {@code (targetX, targetY, targetZ, targetW)}
     * @param targetW the {@code w} component of the quaternion
     *        {@code (targetX, targetY, targetZ, targetW)}
     * @param alpha the interpolation factor, typically within {@code [0, 1]}
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat slerpShortest(double targetX, double targetY, double targetZ, double targetW, double alpha, @Mutated DoubleQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return slerpShortest_mulAdd(targetX, targetY, targetZ, targetW, alpha, dest);
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t0 = 1.0 - alpha;
        double _t4 = java.lang.Math.fma(this.w, targetW, java.lang.Math.fma(this.z, targetZ, java.lang.Math.fma(this.x, targetX, this.y * targetY)));
        double _t6 = Math.min(1.0, java.lang.Math.abs(_t4));
        double _t7 = Math.acos(_t6);
        double _t12, _t13;
        if (_t6 < 1.0) {
            _t12 = Math.sin(alpha * _t7);
            _t13 = Math.sin(_t0 * _t7);
        } else {
            _t12 = alpha;
            _t13 = _t0;
        }
        double _t14 = _t4 < 0.0 ? -_t12 : _t12;
        double _t19 = java.lang.Math.fma(this.x, _t13, targetX * _t14);
        double _t20 = java.lang.Math.fma(this.w, _t13, targetW * _t14);
        double _t21 = java.lang.Math.fma(this.z, _t13, targetZ * _t14);
        double _t22 = java.lang.Math.fma(this.y, _t13, targetY * _t14);
        double _t27 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t20, _t20, java.lang.Math.fma(_t21, _t21, java.lang.Math.fma(_t19, _t19, _t22 * _t22))));
        d.x = _t19 * _t27;
        d.y = _t22 * _t27;
        d.z = _t21 * _t27;
        d.w = _t20 * _t27;
        return d;
    }

    /** {@code slerpShortest} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat slerpShortest_mulAdd(double targetX, double targetY, double targetZ, double targetW, double alpha, @Mutated DoubleQuat dest) {
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t0 = 1.0 - alpha;
        double _t4 = this.w * targetW + (this.z * targetZ + (this.x * targetX + this.y * targetY));
        double _t6 = Math.min(1.0, java.lang.Math.abs(_t4));
        double _t7 = Math.acos(_t6);
        double _t12, _t13;
        if (_t6 < 1.0) {
            _t12 = Math.sin(alpha * _t7);
            _t13 = Math.sin(_t0 * _t7);
        } else {
            _t12 = alpha;
            _t13 = _t0;
        }
        double _t14 = _t4 < 0.0 ? -_t12 : _t12;
        double _t19 = this.x * _t13 + targetX * _t14;
        double _t20 = this.w * _t13 + targetW * _t14;
        double _t21 = this.z * _t13 + targetZ * _t14;
        double _t22 = this.y * _t13 + targetY * _t14;
        double _t27 = 1.0 / java.lang.Math.sqrt(_t20 * _t20 + (_t21 * _t21 + (_t19 * _t19 + _t22 * _t22)));
        d.x = _t19 * _t27;
        d.y = _t22 * _t27;
        d.z = _t21 * _t27;
        d.w = _t20 * _t27;
        return d;
    }

    /**
     * Perform spherical quadrangle interpolation (SQUAD) between this quaternion (the start
     * rotation) and the target rotation, shaped by the two inner control quaternions, and store the
     * result in {@code dest}.
     * <p>
     * Valid input: this quaternion must have unit length; {@code control0} must have unit length;
     * {@code control1} must have unit length; {@code target} must have unit length; {@code t} must
     * lie in {@code [0, 1]}.
     *
     * @param control0 the inner control quaternion associated with the start rotation
     * @param control1 the inner control quaternion associated with the end rotation
     * @param target the target rotation
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat squad(DoubleQuatR control0, DoubleQuatR control1, DoubleQuatR target, double t, @Mutated DoubleQuat dest) {
        DoubleQuatImpl control0Impl = (DoubleQuatImpl) control0;
        DoubleQuatImpl control1Impl = (DoubleQuatImpl) control1;
        DoubleQuatImpl targetImpl = (DoubleQuatImpl) target;
        return squad(control0Impl.x, control0Impl.y, control0Impl.z, control0Impl.w, control1Impl.x, control1Impl.y, control1Impl.z, control1Impl.w, targetImpl.x, targetImpl.y, targetImpl.z, targetImpl.w, t, dest);
    }

    /**
     * Perform spherical quadrangle interpolation (SQUAD) between this quaternion (the start
     * rotation) and the target rotation, shaped by the two inner control quaternions, and store the
     * result in {@code dest}.
     * <p>
     * Valid input: this quaternion must have unit length;
     * {@code (control0X, control0Y, control0Z, control0W)} must have unit length;
     * {@code (control1X, control1Y, control1Z, control1W)} must have unit length;
     * {@code (targetX, targetY, targetZ, targetW)} must have unit length; {@code t} must lie in
     * {@code [0, 1]}.
     *
     * @param control0X the {@code x} component of the quaternion
     *        {@code (control0X, control0Y, control0Z, control0W)}
     * @param control0Y the {@code y} component of the quaternion
     *        {@code (control0X, control0Y, control0Z, control0W)}
     * @param control0Z the {@code z} component of the quaternion
     *        {@code (control0X, control0Y, control0Z, control0W)}
     * @param control0W the {@code w} component of the quaternion
     *        {@code (control0X, control0Y, control0Z, control0W)}
     * @param control1X the {@code x} component of the quaternion
     *        {@code (control1X, control1Y, control1Z, control1W)}
     * @param control1Y the {@code y} component of the quaternion
     *        {@code (control1X, control1Y, control1Z, control1W)}
     * @param control1Z the {@code z} component of the quaternion
     *        {@code (control1X, control1Y, control1Z, control1W)}
     * @param control1W the {@code w} component of the quaternion
     *        {@code (control1X, control1Y, control1Z, control1W)}
     * @param targetX the {@code x} component of the quaternion
     *        {@code (targetX, targetY, targetZ, targetW)}
     * @param targetY the {@code y} component of the quaternion
     *        {@code (targetX, targetY, targetZ, targetW)}
     * @param targetZ the {@code z} component of the quaternion
     *        {@code (targetX, targetY, targetZ, targetW)}
     * @param targetW the {@code w} component of the quaternion
     *        {@code (targetX, targetY, targetZ, targetW)}
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat squad(double control0X, double control0Y, double control0Z, double control0W, double control1X, double control1Y, double control1Z, double control1W, double targetX, double targetY, double targetZ, double targetW, double t, @Mutated DoubleQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return squad_mulAdd(control0X, control0Y, control0Z, control0W, control1X, control1Y, control1Z, control1W, targetX, targetY, targetZ, targetW, t, dest);
        double _r0 = this.w;
        double _r1 = this.z;
        double _r2 = this.x;
        double _r3 = this.y;
        double _t0 = 1.0 - t;
        double _t2 = control0W + control1W;
        double _t3 = control0Z + control1Z;
        double _t4 = control0X + control1X;
        double _t5 = control0Y + control1Y;
        double _t7 = _r0 + targetW;
        double _t8 = _r1 + targetZ;
        double _t9 = _r2 + targetX;
        double _t10 = _r3 + targetY;
        double _t20 = Math.min(4.0, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5))));
        double _t21 = Math.min(4.0, java.lang.Math.fma(_t7, _t7, java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10))));
        return squad_s2d5a8506_1_fma(control0X, control0Y, control0Z, control0W, control1X, control1Y, control1Z, control1W, targetX, targetY, targetZ, targetW, t, (DoubleQuatImpl) dest, _r0, _r1, _r2, _r3, Math.min(t, _t0), _t0 * (t + t), _t20, _t21, 4.0 - _t20, 4.0 - _t21);
    }

    /** {@code squad} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat squad_mulAdd(double control0X, double control0Y, double control0Z, double control0W, double control1X, double control1Y, double control1Z, double control1W, double targetX, double targetY, double targetZ, double targetW, double t, @Mutated DoubleQuat dest) {
        double _r0 = this.w;
        double _r1 = this.z;
        double _r2 = this.x;
        double _r3 = this.y;
        double _t0 = 1.0 - t;
        double _t2 = control0W + control1W;
        double _t3 = control0Z + control1Z;
        double _t4 = control0X + control1X;
        double _t5 = control0Y + control1Y;
        double _t7 = _r0 + targetW;
        double _t8 = _r1 + targetZ;
        double _t9 = _r2 + targetX;
        double _t10 = _r3 + targetY;
        double _t20 = Math.min(4.0, _t2 * _t2 + (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5)));
        double _t21 = Math.min(4.0, _t7 * _t7 + (_t8 * _t8 + (_t9 * _t9 + _t10 * _t10)));
        return squad_s2d5a8506_1_mulAdd(control0X, control0Y, control0Z, control0W, control1X, control1Y, control1Z, control1W, targetX, targetY, targetZ, targetW, t, (DoubleQuatImpl) dest, _r0, _r1, _r2, _r3, Math.min(t, _t0), _t0 * (t + t), _t20, _t21, 4.0 - _t20, 4.0 - _t21);
    }

    /** Piece 2 of {@code squad}, split to fit the inline budget; reached only through it. */
    private DoubleQuat squad_s2d5a8506_1_fma(double control0X, double control0Y, double control0Z, double control0W, double control1X, double control1Y, double control1Z, double control1W, double targetX, double targetY, double targetZ, double targetW, double t, DoubleQuatImpl d, double _r0, double _r1, double _r2, double _r3, double _t6, double _t11, double _t20, double _t21, double _t24, double _t25) {
        double _t30 = _t6 * quatArcAngle(_t20);
        double _t31 = _t6 * quatArcAngle(_t21);
        double _t38 = java.lang.Math.sqrt(_t24 * _t20);
        double _t40 = java.lang.Math.sqrt(_t25 * _t21);
        double _t44 = _t20 > _t24 ? _t6 : 0.0;
        double _t45 = _t21 > _t25 ? _t6 : 0.0;
        double _t48 = 2.0 / _t38 * Math.sinWithCos(_t30);
        double _t49 = 2.0 / _t40 * Math.sinWithCos(_t31);
        double _t52, _t54;
        if (_t38 > 2.0E-14) {
            _t52 = _t48;
            _t54 = java.lang.Math.fma(java.lang.Math.fma(-0.5, _t20, 1.0), _t48, Math.cosWithSin(_t30));
        } else {
            _t52 = _t44;
            _t54 = 1.0 - _t44;
        }
        double _t53, _t55;
        if (_t40 > 2.0E-14) {
            _t53 = _t49;
            _t55 = java.lang.Math.fma(java.lang.Math.fma(-0.5, _t21, 1.0), _t49, Math.cosWithSin(_t31));
        } else {
            _t53 = _t45;
            _t55 = 1.0 - _t45;
        }
        double _t56, _t57, _t58, _t59;
        if (t < 0.5) {
            _t56 = _t54;
            _t57 = _t52;
            _t58 = _t55;
            _t59 = _t53;
        } else {
            _t56 = _t52;
            _t57 = _t54;
            _t58 = _t53;
            _t59 = _t55;
        }
        return squad_s2d5a8506_2_fma(control0Y, control0Z, control1Y, control1Z, targetX, targetY, targetZ, d, _r1, _r2, _r3, _t11, _t56, _t57, _t58, _t59, java.lang.Math.fma(control0X, _t56, control1X * _t57), java.lang.Math.fma(control0W, _t56, control1W * _t57), java.lang.Math.fma(_r0, _t58, targetW * _t59));
    }

    /** Piece 2 of {@code squad}, split to fit the inline budget; reached only through it. */
    private DoubleQuat squad_s2d5a8506_1_mulAdd(double control0X, double control0Y, double control0Z, double control0W, double control1X, double control1Y, double control1Z, double control1W, double targetX, double targetY, double targetZ, double targetW, double t, DoubleQuatImpl d, double _r0, double _r1, double _r2, double _r3, double _t6, double _t11, double _t20, double _t21, double _t24, double _t25) {
        double _t30 = _t6 * quatArcAngle(_t20);
        double _t31 = _t6 * quatArcAngle(_t21);
        double _t38 = java.lang.Math.sqrt(_t24 * _t20);
        double _t40 = java.lang.Math.sqrt(_t25 * _t21);
        double _t44 = _t20 > _t24 ? _t6 : 0.0;
        double _t45 = _t21 > _t25 ? _t6 : 0.0;
        double _t48 = 2.0 / _t38 * Math.sinWithCos(_t30);
        double _t49 = 2.0 / _t40 * Math.sinWithCos(_t31);
        double _t52, _t54;
        if (_t38 > 2.0E-14) {
            _t52 = _t48;
            _t54 = (1.0 - 0.5 * _t20) * _t48 + Math.cosWithSin(_t30);
        } else {
            _t52 = _t44;
            _t54 = 1.0 - _t44;
        }
        double _t53, _t55;
        if (_t40 > 2.0E-14) {
            _t53 = _t49;
            _t55 = (1.0 - 0.5 * _t21) * _t49 + Math.cosWithSin(_t31);
        } else {
            _t53 = _t45;
            _t55 = 1.0 - _t45;
        }
        double _t56, _t57, _t58, _t59;
        if (t < 0.5) {
            _t56 = _t54;
            _t57 = _t52;
            _t58 = _t55;
            _t59 = _t53;
        } else {
            _t56 = _t52;
            _t57 = _t54;
            _t58 = _t53;
            _t59 = _t55;
        }
        return squad_s2d5a8506_2_mulAdd(control0Y, control0Z, control1Y, control1Z, targetX, targetY, targetZ, d, _r1, _r2, _r3, _t11, _t56, _t57, _t58, _t59, control0X * _t56 + control1X * _t57, control0W * _t56 + control1W * _t57, _r0 * _t58 + targetW * _t59);
    }

    /** Piece 3 of {@code squad}, split to fit the inline budget; reached only through it. */
    private DoubleQuat squad_s2d5a8506_2_fma(double control0Y, double control0Z, double control1Y, double control1Z, double targetX, double targetY, double targetZ, DoubleQuatImpl d, double _r1, double _r2, double _r3, double _t11, double _t56, double _t57, double _t58, double _t59, double _t68, double _t69, double _t70) {
        double _t71 = java.lang.Math.fma(control0Z, _t56, control1Z * _t57);
        double _t72 = java.lang.Math.fma(_r1, _t58, targetZ * _t59);
        double _t73 = java.lang.Math.fma(_r2, _t58, targetX * _t59);
        double _t74 = java.lang.Math.fma(control0Y, _t56, control1Y * _t57);
        double _t75 = java.lang.Math.fma(_r3, _t58, targetY * _t59);
        double _t76 = _t69 + _t70;
        double _t77 = _t71 + _t72;
        double _t78 = _t68 + _t73;
        double _t79 = _t74 + _t75;
        double _t84 = Math.min(4.0, java.lang.Math.fma(_t76, _t76, java.lang.Math.fma(_t77, _t77, java.lang.Math.fma(_t78, _t78, _t79 * _t79))));
        double _t86 = 4.0 - _t84;
        double _t89 = _t11 * quatArcAngle(_t84);
        double _t93 = java.lang.Math.sqrt(_t86 * _t84);
        double _t96 = _t84 > _t86 ? _t11 : 0.0;
        double _t98 = 2.0 / _t93 * Math.sinWithCos(_t89);
        double _t100, _t101;
        if (_t93 > 2.0E-14) {
            _t100 = _t98;
            _t101 = java.lang.Math.fma(java.lang.Math.fma(-0.5, _t84, 1.0), _t98, Math.cosWithSin(_t89));
        } else {
            _t100 = _t96;
            _t101 = 1.0 - _t96;
        }
        d.x = java.lang.Math.fma(_t68, _t100, _t73 * _t101);
        d.y = java.lang.Math.fma(_t74, _t100, _t75 * _t101);
        d.z = java.lang.Math.fma(_t71, _t100, _t72 * _t101);
        d.w = java.lang.Math.fma(_t69, _t100, _t70 * _t101);
        return d;
    }

    /** Piece 3 of {@code squad}, split to fit the inline budget; reached only through it. */
    private DoubleQuat squad_s2d5a8506_2_mulAdd(double control0Y, double control0Z, double control1Y, double control1Z, double targetX, double targetY, double targetZ, DoubleQuatImpl d, double _r1, double _r2, double _r3, double _t11, double _t56, double _t57, double _t58, double _t59, double _t68, double _t69, double _t70) {
        double _t71 = control0Z * _t56 + control1Z * _t57;
        double _t72 = _r1 * _t58 + targetZ * _t59;
        double _t73 = _r2 * _t58 + targetX * _t59;
        double _t74 = control0Y * _t56 + control1Y * _t57;
        double _t75 = _r3 * _t58 + targetY * _t59;
        double _t76 = _t69 + _t70;
        double _t77 = _t71 + _t72;
        double _t78 = _t68 + _t73;
        double _t79 = _t74 + _t75;
        double _t84 = Math.min(4.0, _t76 * _t76 + (_t77 * _t77 + (_t78 * _t78 + _t79 * _t79)));
        double _t86 = 4.0 - _t84;
        double _t89 = _t11 * quatArcAngle(_t84);
        double _t93 = java.lang.Math.sqrt(_t86 * _t84);
        double _t96 = _t84 > _t86 ? _t11 : 0.0;
        double _t98 = 2.0 / _t93 * Math.sinWithCos(_t89);
        double _t100, _t101;
        if (_t93 > 2.0E-14) {
            _t100 = _t98;
            _t101 = (1.0 - 0.5 * _t84) * _t98 + Math.cosWithSin(_t89);
        } else {
            _t100 = _t96;
            _t101 = 1.0 - _t96;
        }
        d.x = _t68 * _t100 + _t73 * _t101;
        d.y = _t74 * _t100 + _t75 * _t101;
        d.z = _t71 * _t100 + _t72 * _t101;
        d.w = _t69 * _t100 + _t70 * _t101;
        return d;
    }

    /**
     * Multiply this quaternion by {@code other} and store the result in {@code dest}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this quaternion and {@code R} is the other
     * operand. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the right operand
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat mul(DoubleQuatR other, @Mutated DoubleQuat dest) {
        DoubleQuatImpl otherImpl = (DoubleQuatImpl) other;
        return mul(otherImpl.x, otherImpl.y, otherImpl.z, otherImpl.w, dest);
    }

    /**
     * Multiply this quaternion by ({@code otherX}, {@code otherY}, {@code otherZ}, {@code otherW})
     * and store the result in {@code dest}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this quaternion and {@code R} is the other
     * operand. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param otherX the {@code x} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherY the {@code y} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherZ the {@code z} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherW the {@code w} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat mul(double otherX, double otherY, double otherZ, double otherW, @Mutated DoubleQuat dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _rd0 = this.x;
            double _rd1 = this.y;
            double _rd2 = this.z;
            d.x = java.lang.Math.fma(otherX, this.w, otherW * _rd0) + java.lang.Math.fma(otherZ, _rd1, -(otherY * _rd2));
            d.y = java.lang.Math.fma(otherX, _rd2, otherW * _rd1) + java.lang.Math.fma(otherY, this.w, otherZ * -_rd0);
            d.z = java.lang.Math.fma(otherY, _rd0, otherZ * this.w) + java.lang.Math.fma(otherW, _rd2, -(otherX * _rd1));
            d.w = java.lang.Math.fma(otherW, this.w, otherX * -_rd0) - java.lang.Math.fma(otherY, _rd1, otherZ * _rd2);
            return d;
        } else {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _rd0 = this.x;
            double _rd1 = this.y;
            double _rd2 = this.z;
            d.x = otherX * this.w + otherW * _rd0 + (otherZ * _rd1 - otherY * _rd2);
            d.y = otherX * _rd2 + otherW * _rd1 + (otherY * this.w - otherZ * _rd0);
            d.z = otherY * _rd0 + otherZ * this.w + (otherW * _rd2 - otherX * _rd1);
            d.w = otherW * this.w - otherX * _rd0 - (otherY * _rd1 + otherZ * _rd2);
            return d;
        }
    }

    /**
     * Pre-multiply the transformation {@code other} onto this quaternion and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code T * Q}, where {@code Q} is this quaternion and {@code T} is the given
     * transformation. In {@code T * Q * v}, {@code T} acts last.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the left operand
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat preMul(DoubleQuatR other, @Mutated DoubleQuat dest) {
        DoubleQuatImpl otherImpl = (DoubleQuatImpl) other;
        return preMul(otherImpl.x, otherImpl.y, otherImpl.z, otherImpl.w, dest);
    }

    /**
     * Pre-multiply the transformation ({@code otherX}, {@code otherY}, {@code otherZ},
     * {@code otherW}) onto this quaternion and store the result in {@code dest}.
     * <p>
     * The result is {@code T * Q}, where {@code Q} is this quaternion and {@code T} is the given
     * transformation. In {@code T * Q * v}, {@code T} acts last.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param otherX the {@code x} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherY the {@code y} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherZ the {@code z} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherW the {@code w} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat preMul(double otherX, double otherY, double otherZ, double otherW, @Mutated DoubleQuat dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _rd0 = this.x;
            double _rd1 = this.y;
            double _rd2 = this.z;
            d.x = java.lang.Math.fma(otherX, this.w, otherW * _rd0) + java.lang.Math.fma(otherY, _rd2, -(otherZ * _rd1));
            d.y = java.lang.Math.fma(otherY, this.w, otherZ * _rd0) + java.lang.Math.fma(otherW, _rd1, -otherX * _rd2);
            d.z = java.lang.Math.fma(otherX, _rd1, otherW * _rd2) + java.lang.Math.fma(otherZ, this.w, -(otherY * _rd0));
            d.w = java.lang.Math.fma(otherW, this.w, -otherX * _rd0) - java.lang.Math.fma(otherY, _rd1, otherZ * _rd2);
            return d;
        } else {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _rd0 = this.x;
            double _rd1 = this.y;
            double _rd2 = this.z;
            d.x = otherX * this.w + otherW * _rd0 + (otherY * _rd2 - otherZ * _rd1);
            d.y = otherY * this.w + otherZ * _rd0 + (otherW * _rd1 - otherX * _rd2);
            d.z = otherX * _rd1 + otherW * _rd2 + (otherZ * this.w - otherY * _rd0);
            d.w = otherW * this.w - otherX * _rd0 - (otherY * _rd1 + otherZ * _rd2);
            return d;
        }
    }

    /**
     * Add {@code other} scaled by {@code weight} to this quaternion and store the result in
     * {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the quaternion to scale and add
     * @param weight the factor to scale {@code other} by before adding
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat addScaled(DoubleQuatR other, double weight, @Mutated DoubleQuat dest) {
        DoubleQuatImpl otherImpl = (DoubleQuatImpl) other;
        double otherX = otherImpl.x;
        double otherY = otherImpl.y;
        double otherZ = otherImpl.z;
        double otherW = otherImpl.w;
        if (org.joml2.internal.FmaSwitch.ON) {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            d.x = java.lang.Math.fma(weight, otherX, this.x);
            d.y = java.lang.Math.fma(weight, otherY, this.y);
            d.z = java.lang.Math.fma(weight, otherZ, this.z);
            d.w = java.lang.Math.fma(weight, otherW, this.w);
            return d;
        } else {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            d.x = weight * otherX + this.x;
            d.y = weight * otherY + this.y;
            d.z = weight * otherZ + this.z;
            d.w = weight * otherW + this.w;
            return d;
        }
    }

    /**
     * Add ({@code otherX}, {@code otherY}, {@code otherZ}, {@code otherW}) scaled by {@code weight}
     * to this quaternion and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param otherX the {@code x} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherY the {@code y} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherZ the {@code z} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherW the {@code w} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param weight the factor to scale ({@code otherX}, {@code otherY}, {@code otherZ},
     *        {@code otherW}) by before adding
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat addScaled(double otherX, double otherY, double otherZ, double otherW, double weight, @Mutated DoubleQuat dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            d.x = java.lang.Math.fma(weight, otherX, this.x);
            d.y = java.lang.Math.fma(weight, otherY, this.y);
            d.z = java.lang.Math.fma(weight, otherZ, this.z);
            d.w = java.lang.Math.fma(weight, otherW, this.w);
            return d;
        } else {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            d.x = weight * otherX + this.x;
            d.y = weight * otherY + this.y;
            d.z = weight * otherZ + this.z;
            d.w = weight * otherW + this.w;
            return d;
        }
    }

    /**
     * Compute the rotation angle of this quaternion in radians.
     * <p>
     * Using {@code atan2} preserves {@code double} precision near zero, where {@code acos} loses
     * accuracy.
     * <p>
     * Result range: {@code [0, 2*PI]}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the rotation angle of this quaternion in radians
     */
    public double angle() {
        if (org.joml2.internal.FmaSwitch.ON) {
            return 2.0 * Math.atan2(java.lang.Math.sqrt(java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y))), this.w);
        } else {
            return 2.0 * Math.atan2(java.lang.Math.sqrt(this.z * this.z + (this.x * this.x + this.y * this.y)), this.w);
        }
    }

    /**
     * Compute the shortest angle in radians between the rotations of this quaternion and
     * {@code other}, in {@code [0, PI]} (zero for a quaternion and its negation).
     * <p>
     * Using {@code atan2} preserves {@code double} precision near zero, where {@code acos} loses
     * accuracy.
     * <p>
     * Valid input: this quaternion must have unit length; {@code other} must have unit length.
     *
     * @param other the quaternion to measure the angle to
     * @return the shortest angle in radians between the rotations of this quaternion and
     *        {@code other}, in {@code [0, PI]} (zero for a quaternion and its negation)
     */
    public double angleTo(DoubleQuatR other) {
        DoubleQuatImpl otherImpl = (DoubleQuatImpl) other;
        double otherX = otherImpl.x;
        double otherY = otherImpl.y;
        double otherZ = otherImpl.z;
        double otherW = otherImpl.w;
        if (!org.joml2.internal.FmaSwitch.ON) return angleTo_mulAdd(otherX, otherY, otherZ, otherW);
        double _t7 = java.lang.Math.fma(otherW, this.w, java.lang.Math.fma(otherZ, this.z, java.lang.Math.fma(otherX, this.x, otherY * this.y)));
        double _t8 = java.lang.Math.abs(_t7);
        double _t9 = _t7 < 0.0 ? -1.0 : 1.0;
        double _t10 = java.lang.Math.fma(-otherW, _t9, this.w);
        double _t11 = java.lang.Math.fma(-otherZ, _t9, this.z);
        double _t12 = java.lang.Math.fma(-otherX, _t9, this.x);
        double _t13 = java.lang.Math.fma(-otherY, _t9, this.y);
        double _t17 = java.lang.Math.fma(_t10, _t10, java.lang.Math.fma(_t11, _t11, java.lang.Math.fma(_t12, _t12, _t13 * _t13)));
        return 2.0 * Math.atan2(java.lang.Math.sqrt(_t17 * java.lang.Math.fma(0.25, _t17, _t8)), _t8);
    }

    /**
     * Compute the shortest angle in radians between the rotations of this quaternion and
     * ({@code otherX}, {@code otherY}, {@code otherZ}, {@code otherW}), in {@code [0, PI]} (zero
     * for a quaternion and its negation).
     * <p>
     * Using {@code atan2} preserves {@code double} precision near zero, where {@code acos} loses
     * accuracy.
     * <p>
     * Valid input: this quaternion must have unit length; {@code (otherX, otherY, otherZ, otherW)}
     * must have unit length.
     *
     * @param otherX the {@code x} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherY the {@code y} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherZ the {@code z} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherW the {@code w} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @return the shortest angle in radians between the rotations of this quaternion and
     *        ({@code otherX}, {@code otherY}, {@code otherZ}, {@code otherW}), in {@code [0, PI]}
     *        (zero for a quaternion and its negation)
     */
    public double angleTo(double otherX, double otherY, double otherZ, double otherW) {
        if (!org.joml2.internal.FmaSwitch.ON) return angleTo_mulAdd(otherX, otherY, otherZ, otherW);
        double _t7 = java.lang.Math.fma(otherW, this.w, java.lang.Math.fma(otherZ, this.z, java.lang.Math.fma(otherX, this.x, otherY * this.y)));
        double _t8 = java.lang.Math.abs(_t7);
        double _t9 = _t7 < 0.0 ? -1.0 : 1.0;
        double _t10 = java.lang.Math.fma(-otherW, _t9, this.w);
        double _t11 = java.lang.Math.fma(-otherZ, _t9, this.z);
        double _t12 = java.lang.Math.fma(-otherX, _t9, this.x);
        double _t13 = java.lang.Math.fma(-otherY, _t9, this.y);
        double _t17 = java.lang.Math.fma(_t10, _t10, java.lang.Math.fma(_t11, _t11, java.lang.Math.fma(_t12, _t12, _t13 * _t13)));
        return 2.0 * Math.atan2(java.lang.Math.sqrt(_t17 * java.lang.Math.fma(0.25, _t17, _t8)), _t8);
    }

    /** {@code angleTo} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private double angleTo_mulAdd(double otherX, double otherY, double otherZ, double otherW) {
        double _t7 = otherW * this.w + (otherZ * this.z + (otherX * this.x + otherY * this.y));
        double _t8 = java.lang.Math.abs(_t7);
        double _t9 = _t7 < 0.0 ? -1.0 : 1.0;
        double _t10 = this.w - otherW * _t9;
        double _t11 = this.z - otherZ * _t9;
        double _t12 = this.x - otherX * _t9;
        double _t13 = this.y - otherY * _t9;
        double _t17 = _t10 * _t10 + (_t11 * _t11 + (_t12 * _t12 + _t13 * _t13));
        return 2.0 * Math.atan2(java.lang.Math.sqrt(_t17 * (0.25 * _t17 + _t8)), _t8);
    }

    /**
     * Get the normalized rotation axis of this quaternion (zero when the rotation angle is zero)
     * and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 axis(@Mutated Double3 dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            Double3Impl d = (Double3Impl) dest;
            double _t2 = java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y));
            double _t4 = _t2 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t2) : 0.0;
            d.x = this.x * _t4;
            d.y = this.y * _t4;
            d.z = this.z * _t4;
            return d;
        } else {
            Double3Impl d = (Double3Impl) dest;
            double _t2 = this.z * this.z + (this.x * this.x + this.y * this.y);
            double _t4 = _t2 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t2) : 0.0;
            d.x = this.x * _t4;
            d.y = this.y * _t4;
            d.z = this.z * _t4;
            return d;
        }
    }

    /**
     * Compute the nonnegative {@code w} that gives this quaternion unit length for its current
     * {@code x}, {@code y} and {@code z}, and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat calculateW(@Mutated DoubleQuat dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _t0 = java.lang.Math.abs(this.x);
            double _t1 = java.lang.Math.abs(this.y);
            double _t2 = java.lang.Math.abs(this.z);
            double _t3 = Math.max(_t0, _t1);
            double _t4 = Math.min(_t0, _t1);
            double _t5 = Math.min(_t3, _t2);
            double _t6 = Math.max(_t3, _t2);
            d.x = this.x;
            d.y = this.y;
            d.z = this.z;
            d.w = java.lang.Math.sqrt(Math.max(0.0, java.lang.Math.fma(-_t5, _t5, java.lang.Math.fma(-_t4, _t4, java.lang.Math.fma(-_t6, _t6, 1.0)))));
            return d;
        } else {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _t0 = java.lang.Math.abs(this.x);
            double _t1 = java.lang.Math.abs(this.y);
            double _t2 = java.lang.Math.abs(this.z);
            double _t3 = Math.max(_t0, _t1);
            double _t4 = Math.min(_t0, _t1);
            double _t5 = Math.min(_t3, _t2);
            double _t6 = Math.max(_t3, _t2);
            d.x = this.x;
            d.y = this.y;
            d.z = this.z;
            d.w = java.lang.Math.sqrt(Math.max(0.0, 1.0 - _t6 * _t6 - _t4 * _t4 - _t5 * _t5));
            return d;
        }
    }

    /**
     * Conjugate this quaternion and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat conjugate(@Mutated DoubleQuat dest) {
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        d.x = -this.x;
        d.y = -this.y;
        d.z = -this.z;
        d.w = this.w;
        return d;
    }

    /**
     * Conjugate this quaternion by {@code q}, i.e. compute {@code q * this * q^-1}, and store the
     * result in {@code dest}.
     * <p>
     * Valid input: {@code q} must have unit length.
     *
     * @param q the quaternion to conjugate by
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat conjugateBy(DoubleQuatR q, @Mutated DoubleQuat dest) {
        DoubleQuatImpl qImpl = (DoubleQuatImpl) q;
        double qX = qImpl.x;
        double qY = qImpl.y;
        double qZ = qImpl.z;
        double qW = qImpl.w;
        if (!org.joml2.internal.FmaSwitch.ON) return conjugateBy_mulAdd(qX, qY, qZ, qW, dest);
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t0 = -qY;
        double _t13 = java.lang.Math.fma(_t0, this.x, java.lang.Math.fma(qX, this.y, qW * this.z));
        double _t14 = java.lang.Math.fma(qZ, this.x, java.lang.Math.fma(qW, this.y, -(qX * this.z)));
        double _t15 = java.lang.Math.fma(qW, this.x, java.lang.Math.fma(qY, this.z, -qZ * this.y));
        double _t16 = -(qX * this.x) - java.lang.Math.fma(qY, this.y, qZ * this.z);
        d.x = java.lang.Math.fma(qY, _t13, -qZ * _t14) + java.lang.Math.fma(qW, _t15, -qX * _t16);
        d.y = java.lang.Math.fma(qZ, _t15, -(qY * _t16)) + java.lang.Math.fma(qW, _t14, -qX * _t13);
        d.z = java.lang.Math.fma(qX, _t14, qW * _t13) + java.lang.Math.fma(_t0, _t15, -qZ * _t16);
        d.w = this.w;
        return d;
    }

    /**
     * Conjugate this quaternion by ({@code qX}, {@code qY}, {@code qZ}, {@code qW}), i.e. compute
     * {@code q * this * q^-1}, and store the result in {@code dest}.
     * <p>
     * Valid input: {@code (qX, qY, qZ, qW)} must have unit length.
     *
     * @param qX the {@code x} component of the quaternion {@code (qX, qY, qZ, qW)}
     * @param qY the {@code y} component of the quaternion {@code (qX, qY, qZ, qW)}
     * @param qZ the {@code z} component of the quaternion {@code (qX, qY, qZ, qW)}
     * @param qW the {@code w} component of the quaternion {@code (qX, qY, qZ, qW)}
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat conjugateBy(double qX, double qY, double qZ, double qW, @Mutated DoubleQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return conjugateBy_mulAdd(qX, qY, qZ, qW, dest);
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t0 = -qY;
        double _t13 = java.lang.Math.fma(_t0, this.x, java.lang.Math.fma(qX, this.y, qW * this.z));
        double _t14 = java.lang.Math.fma(qZ, this.x, java.lang.Math.fma(qW, this.y, -(qX * this.z)));
        double _t15 = java.lang.Math.fma(qW, this.x, java.lang.Math.fma(qY, this.z, -qZ * this.y));
        double _t16 = -(qX * this.x) - java.lang.Math.fma(qY, this.y, qZ * this.z);
        d.x = java.lang.Math.fma(qY, _t13, -qZ * _t14) + java.lang.Math.fma(qW, _t15, -qX * _t16);
        d.y = java.lang.Math.fma(qZ, _t15, -(qY * _t16)) + java.lang.Math.fma(qW, _t14, -qX * _t13);
        d.z = java.lang.Math.fma(qX, _t14, qW * _t13) + java.lang.Math.fma(_t0, _t15, -qZ * _t16);
        d.w = this.w;
        return d;
    }

    /** {@code conjugateBy} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat conjugateBy_mulAdd(double qX, double qY, double qZ, double qW, @Mutated DoubleQuat dest) {
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t0 = -qY;
        double _t13 = _t0 * this.x + (qX * this.y + qW * this.z);
        double _t14 = qZ * this.x + (qW * this.y - qX * this.z);
        double _t15 = qW * this.x + (qY * this.z - qZ * this.y);
        double _t16 = -(qX * this.x) - (qY * this.y + qZ * this.z);
        d.x = qY * _t13 - qZ * _t14 + (qW * _t15 - qX * _t16);
        d.y = qZ * _t15 - qY * _t16 + (qW * _t14 - qX * _t13);
        d.z = qX * _t14 + qW * _t13 + (_t0 * _t15 - qZ * _t16);
        d.w = this.w;
        return d;
    }

    /**
     * Find the rotation {@code D} that satisfies {@code this * D = other}
     * ({@code D = this^-1 * other}) and store the result in {@code dest}.
     * <p>
     * Valid input: this quaternion must be non-zero.
     *
     * @param other the target quaternion, reached by composing this quaternion with the result
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat difference(DoubleQuatR other, @Mutated DoubleQuat dest) {
        DoubleQuatImpl otherImpl = (DoubleQuatImpl) other;
        double otherX = otherImpl.x;
        double otherY = otherImpl.y;
        double otherZ = otherImpl.z;
        double otherW = otherImpl.w;
        if (!org.joml2.internal.FmaSwitch.ON) return difference_mulAdd(otherX, otherY, otherZ, otherW, dest);
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t3_inv = 1.0 / java.lang.Math.fma(this.w, this.w, java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y)));
        double _sp1 = _t3_inv * this.z;
        double _sp0 = this.y * _t3_inv;
        double _rd0 = this.x;
        double _rd1 = this.y;
        d.x = (java.lang.Math.fma(otherX, this.w, -otherW * _rd0) + java.lang.Math.fma(otherY, this.z, -otherZ * _rd1)) * _t3_inv;
        d.y = java.lang.Math.fma(java.lang.Math.fma(otherY, this.w, otherZ * _rd0), _t3_inv, java.lang.Math.fma(-otherX, _sp1, -otherW * _sp0));
        d.z = (java.lang.Math.fma(otherX, _rd1, -otherW * this.z) + java.lang.Math.fma(otherZ, this.w, -otherY * _rd0)) * _t3_inv;
        d.w = java.lang.Math.fma(java.lang.Math.fma(otherX, _rd0, otherW * this.w), _t3_inv, java.lang.Math.fma(otherZ, _sp1, otherY * _sp0));
        return d;
    }

    /**
     * Find the rotation {@code D} that satisfies
     * {@code this * D = (otherX, otherY, otherZ, otherW)}
     * ({@code D = this^-1 * (otherX, otherY, otherZ, otherW)}) and store the result in
     * {@code dest}.
     * <p>
     * Valid input: this quaternion must be non-zero.
     *
     * @param otherX the {@code x} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherY the {@code y} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherZ the {@code z} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherW the {@code w} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat difference(double otherX, double otherY, double otherZ, double otherW, @Mutated DoubleQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return difference_mulAdd(otherX, otherY, otherZ, otherW, dest);
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t3_inv = 1.0 / java.lang.Math.fma(this.w, this.w, java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y)));
        double _sp1 = _t3_inv * this.z;
        double _sp0 = this.y * _t3_inv;
        double _rd0 = this.x;
        double _rd1 = this.y;
        d.x = (java.lang.Math.fma(otherX, this.w, -otherW * _rd0) + java.lang.Math.fma(otherY, this.z, -otherZ * _rd1)) * _t3_inv;
        d.y = java.lang.Math.fma(java.lang.Math.fma(otherY, this.w, otherZ * _rd0), _t3_inv, java.lang.Math.fma(-otherX, _sp1, -otherW * _sp0));
        d.z = (java.lang.Math.fma(otherX, _rd1, -otherW * this.z) + java.lang.Math.fma(otherZ, this.w, -otherY * _rd0)) * _t3_inv;
        d.w = java.lang.Math.fma(java.lang.Math.fma(otherX, _rd0, otherW * this.w), _t3_inv, java.lang.Math.fma(otherZ, _sp1, otherY * _sp0));
        return d;
    }

    /** {@code difference} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat difference_mulAdd(double otherX, double otherY, double otherZ, double otherW, @Mutated DoubleQuat dest) {
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t3_inv = 1.0 / (this.w * this.w + (this.z * this.z + (this.x * this.x + this.y * this.y)));
        double _sp1 = _t3_inv * this.z;
        double _sp0 = this.y * _t3_inv;
        double _rd0 = this.x;
        double _rd1 = this.y;
        d.x = (otherX * this.w - otherW * _rd0 + (otherY * this.z - otherZ * _rd1)) * _t3_inv;
        d.y = (otherY * this.w + otherZ * _rd0) * _t3_inv + (-otherX * _sp1 - otherW * _sp0);
        d.z = (otherX * _rd1 - otherW * this.z + (otherZ * this.w - otherY * _rd0)) * _t3_inv;
        d.w = (otherX * _rd0 + otherW * this.w) * _t3_inv + (otherZ * _sp1 + otherY * _sp0);
        return d;
    }

    /**
     * Compute the dot product of this quaternion and {@code other}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the other operand of the dot product
     * @return the dot product of this quaternion and {@code other}
     */
    public double dot(DoubleQuatR other) {
        DoubleQuatImpl otherImpl = (DoubleQuatImpl) other;
        double otherX = otherImpl.x;
        double otherY = otherImpl.y;
        double otherZ = otherImpl.z;
        double otherW = otherImpl.w;
        if (org.joml2.internal.FmaSwitch.ON) {
            return java.lang.Math.fma(otherW, this.w, java.lang.Math.fma(otherZ, this.z, java.lang.Math.fma(otherX, this.x, otherY * this.y)));
        } else {
            return otherW * this.w + (otherZ * this.z + (otherX * this.x + otherY * this.y));
        }
    }

    /**
     * Compute the dot product of this quaternion and ({@code otherX}, {@code otherY},
     * {@code otherZ}, {@code otherW}).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param otherX the {@code x} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherY the {@code y} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherZ the {@code z} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherW the {@code w} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @return the dot product of this quaternion and ({@code otherX}, {@code otherY},
     *        {@code otherZ}, {@code otherW})
     */
    public double dot(double otherX, double otherY, double otherZ, double otherW) {
        if (org.joml2.internal.FmaSwitch.ON) {
            return java.lang.Math.fma(otherW, this.w, java.lang.Math.fma(otherZ, this.z, java.lang.Math.fma(otherX, this.x, otherY * this.y)));
        } else {
            return otherW * this.w + (otherZ * this.z + (otherX * this.x + otherY * this.y));
        }
    }

    /**
     * Compute the exponential of this quaternion and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat exp(@Mutated DoubleQuat dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _t2 = Math.exp(this.w);
            if (!(_t2 < Double.POSITIVE_INFINITY)) return exp_degenerate_fma(dest);
            double _t4 = java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y));
            double _t5 = java.lang.Math.sqrt(_t4);
            double _t11 = _t2 * (_t4 > 0.0 ? Math.sinWithCos(_t5) / _t5 : 1.0);
            d.x = this.x * _t11;
            d.y = this.y * _t11;
            d.z = this.z * _t11;
            d.w = Math.cosWithSin(_t5) * _t2;
            return d;
        } else {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _t2 = Math.exp(this.w);
            if (!(_t2 < Double.POSITIVE_INFINITY)) return exp_degenerate_mulAdd(dest);
            double _t4 = this.z * this.z + (this.x * this.x + this.y * this.y);
            double _t5 = java.lang.Math.sqrt(_t4);
            double _t11 = _t2 * (_t4 > 0.0 ? Math.sinWithCos(_t5) / _t5 : 1.0);
            d.x = this.x * _t11;
            d.y = this.y * _t11;
            d.z = this.z * _t11;
            d.w = Math.cosWithSin(_t5) * _t2;
            return d;
        }
    }

    /**
     * Degenerate-input path of {@code exp}: its methods leave here when the exponential of the
     * scalar part overflows or is NaN; reached only through them.
     */
    private DoubleQuat exp_degenerate_fma(@Mutated DoubleQuat dest) {
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t3 = Math.min(Math.exp(0.5 * this.w), 1.7976931348623157E308);
        double _t5 = java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y));
        double _t6 = java.lang.Math.sqrt(_t5);
        double _t11 = _t5 > 0.0 ? Math.sinWithCos(_t6) / _t6 : 1.0;
        d.x = _t3 * (_t3 * (this.x * _t11));
        d.y = _t3 * (_t3 * (this.y * _t11));
        d.z = _t3 * (_t3 * (this.z * _t11));
        d.w = _t3 * (_t3 * Math.cosWithSin(_t6));
        return d;
    }

    /**
     * Degenerate-input path of {@code exp}: its methods leave here when the exponential of the
     * scalar part overflows or is NaN; reached only through them.
     */
    private DoubleQuat exp_degenerate_mulAdd(@Mutated DoubleQuat dest) {
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t3 = Math.min(Math.exp(0.5 * this.w), 1.7976931348623157E308);
        double _t5 = this.z * this.z + (this.x * this.x + this.y * this.y);
        double _t6 = java.lang.Math.sqrt(_t5);
        double _t11 = _t5 > 0.0 ? Math.sinWithCos(_t6) / _t6 : 1.0;
        d.x = _t3 * (_t3 * (this.x * _t11));
        d.y = _t3 * (_t3 * (this.y * _t11));
        d.z = _t3 * (_t3 * (this.z * _t11));
        d.w = _t3 * (_t3 * Math.cosWithSin(_t6));
        return d;
    }

    /**
     * Get the Euler angles in radians of this quaternion for rotations about the X, Y and Z axes,
     * in that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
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
     * {@code double} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesXYZ(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesXYZ_mulAdd(dest);
        Double3Impl d = (Double3Impl) dest;
        double _t4 = this.y * this.z;
        double _t5 = this.y * this.w;
        double _t6 = java.lang.Math.fma(-this.x, this.x, 0.5);
        double _t7 = java.lang.Math.fma(this.x, this.w, _t4);
        double _t8 = java.lang.Math.fma(this.x, this.w, -_t4);
        double _t9 = java.lang.Math.fma(-this.y, this.y, _t6);
        double _t10 = java.lang.Math.fma(-this.z, this.z, _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 1.9721522630525295E-31) {
            d.x = Math.atan2(_t7, _t10);
            d.z = 0.0;
        } else {
            d.x = Math.atan2(_t8, _t9);
            d.z = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.x, this.y, this.z * this.w), _t9, java.lang.Math.fma(this.x, this.z, -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
        }
        d.y = Math.atan2(java.lang.Math.fma(this.x, this.z, _t5), java.lang.Math.sqrt(_t12));
        return d;
    }

    /** {@code getEulerAnglesXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesXYZ_mulAdd(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t4 = this.y * this.z;
        double _t5 = this.y * this.w;
        double _t6 = 0.5 - this.x * this.x;
        double _t7 = this.x * this.w + _t4;
        double _t8 = this.x * this.w - _t4;
        double _t9 = _t6 - this.y * this.y;
        double _t10 = _t6 - this.z * this.z;
        double _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 1.9721522630525295E-31) {
            d.x = Math.atan2(_t7, _t10);
            d.z = 0.0;
        } else {
            d.x = Math.atan2(_t8, _t9);
            d.z = Math.atan2((this.x * this.y + this.z * this.w) * _t9 + (this.x * this.z - _t5) * _t8, _t7 * _t8 + _t9 * _t10);
        }
        d.y = Math.atan2(this.x * this.z + _t5, java.lang.Math.sqrt(_t12));
        return d;
    }

    /**
     * Get the Euler angles in radians of this quaternion for rotations about the X, Y and Z axes,
     * in that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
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
     * {@code double} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: this quaternion must have unit length; {@code epsilon} must lie in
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
        double _t4 = this.y * this.z;
        double _t5 = this.y * this.w;
        double _t6 = java.lang.Math.fma(-this.x, this.x, 0.5);
        double _t7 = java.lang.Math.fma(this.x, this.w, _t4);
        double _t8 = java.lang.Math.fma(this.x, this.w, -_t4);
        double _t9 = java.lang.Math.fma(-this.y, this.y, _t6);
        double _t10 = java.lang.Math.fma(-this.z, this.z, _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 0.25 * epsilon) {
            d.x = Math.atan2(_t7, _t10);
            d.z = 0.0;
        } else {
            d.x = Math.atan2(_t8, _t9);
            d.z = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.x, this.y, this.z * this.w), _t9, java.lang.Math.fma(this.x, this.z, -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
        }
        d.y = Math.atan2(java.lang.Math.fma(this.x, this.z, _t5), java.lang.Math.sqrt(_t12));
        return d;
    }

    /** {@code getEulerAnglesXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesXYZ_mulAdd(double epsilon, @Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t4 = this.y * this.z;
        double _t5 = this.y * this.w;
        double _t6 = 0.5 - this.x * this.x;
        double _t7 = this.x * this.w + _t4;
        double _t8 = this.x * this.w - _t4;
        double _t9 = _t6 - this.y * this.y;
        double _t10 = _t6 - this.z * this.z;
        double _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 0.25 * epsilon) {
            d.x = Math.atan2(_t7, _t10);
            d.z = 0.0;
        } else {
            d.x = Math.atan2(_t8, _t9);
            d.z = Math.atan2((this.x * this.y + this.z * this.w) * _t9 + (this.x * this.z - _t5) * _t8, _t7 * _t8 + _t9 * _t10);
        }
        d.y = Math.atan2(this.x * this.z + _t5, java.lang.Math.sqrt(_t12));
        return d;
    }

    /**
     * Get the Euler angles in radians of this quaternion for rotations about the X, Z and Y axes,
     * in that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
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
     * {@code double} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesXZY(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesXZY_mulAdd(dest);
        Double3Impl d = (Double3Impl) dest;
        double _t1 = -this.x;
        double _t4 = this.y * this.z;
        double _t5 = this.z * this.w;
        double _t6 = java.lang.Math.fma(_t1, this.x, 0.5);
        double _t7 = java.lang.Math.fma(this.x, this.w, _t4);
        double _t8 = java.lang.Math.fma(this.x, this.w, -_t4);
        double _t9 = java.lang.Math.fma(-this.z, this.z, _t6);
        double _t10 = java.lang.Math.fma(-this.y, this.y, _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 1.9721522630525295E-31) {
            d.x = Math.atan2(_t8, _t10);
            d.y = 0.0;
        } else {
            d.x = Math.atan2(_t7, _t9);
            d.y = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.x, this.y, _t5), _t7, _t9 * java.lang.Math.fma(-this.x, this.z, this.y * this.w)), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
        }
        d.z = Math.atan2(java.lang.Math.fma(_t1, this.y, _t5), java.lang.Math.sqrt(_t12));
        return d;
    }

    /** {@code getEulerAnglesXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesXZY_mulAdd(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t1 = -this.x;
        double _t4 = this.y * this.z;
        double _t5 = this.z * this.w;
        double _t6 = _t1 * this.x + 0.5;
        double _t7 = this.x * this.w + _t4;
        double _t8 = this.x * this.w - _t4;
        double _t9 = _t6 - this.z * this.z;
        double _t10 = _t6 - this.y * this.y;
        double _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 1.9721522630525295E-31) {
            d.x = Math.atan2(_t8, _t10);
            d.y = 0.0;
        } else {
            d.x = Math.atan2(_t7, _t9);
            d.y = Math.atan2((this.x * this.y + _t5) * _t7 + _t9 * (this.y * this.w - this.x * this.z), _t7 * _t8 + _t10 * _t9);
        }
        d.z = Math.atan2(_t1 * this.y + _t5, java.lang.Math.sqrt(_t12));
        return d;
    }

    /**
     * Get the Euler angles in radians of this quaternion for rotations about the X, Z and Y axes,
     * in that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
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
     * {@code double} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: this quaternion must have unit length; {@code epsilon} must lie in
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
        double _t1 = -this.x;
        double _t4 = this.y * this.z;
        double _t5 = this.z * this.w;
        double _t6 = java.lang.Math.fma(_t1, this.x, 0.5);
        double _t7 = java.lang.Math.fma(this.x, this.w, _t4);
        double _t8 = java.lang.Math.fma(this.x, this.w, -_t4);
        double _t9 = java.lang.Math.fma(-this.z, this.z, _t6);
        double _t10 = java.lang.Math.fma(-this.y, this.y, _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 0.25 * epsilon) {
            d.x = Math.atan2(_t8, _t10);
            d.y = 0.0;
        } else {
            d.x = Math.atan2(_t7, _t9);
            d.y = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.x, this.y, _t5), _t7, _t9 * java.lang.Math.fma(-this.x, this.z, this.y * this.w)), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
        }
        d.z = Math.atan2(java.lang.Math.fma(_t1, this.y, _t5), java.lang.Math.sqrt(_t12));
        return d;
    }

    /** {@code getEulerAnglesXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesXZY_mulAdd(double epsilon, @Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t1 = -this.x;
        double _t4 = this.y * this.z;
        double _t5 = this.z * this.w;
        double _t6 = _t1 * this.x + 0.5;
        double _t7 = this.x * this.w + _t4;
        double _t8 = this.x * this.w - _t4;
        double _t9 = _t6 - this.z * this.z;
        double _t10 = _t6 - this.y * this.y;
        double _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 0.25 * epsilon) {
            d.x = Math.atan2(_t8, _t10);
            d.y = 0.0;
        } else {
            d.x = Math.atan2(_t7, _t9);
            d.y = Math.atan2((this.x * this.y + _t5) * _t7 + _t9 * (this.y * this.w - this.x * this.z), _t7 * _t8 + _t10 * _t9);
        }
        d.z = Math.atan2(_t1 * this.y + _t5, java.lang.Math.sqrt(_t12));
        return d;
    }

    /**
     * Get the Euler angles in radians of this quaternion for rotations about the Y, X and Z axes,
     * in that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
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
     * {@code double} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesYXZ(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesYXZ_mulAdd(dest);
        Double3Impl d = (Double3Impl) dest;
        double _t0 = -this.x;
        double _t4 = this.y * this.z;
        double _t5 = this.y * this.w;
        double _t6 = java.lang.Math.fma(-this.y, this.y, 0.5);
        double _t7 = java.lang.Math.fma(this.x, this.z, _t5);
        double _t8 = java.lang.Math.fma(_t0, this.z, _t5);
        double _t9 = java.lang.Math.fma(_t0, this.x, _t6);
        double _t10 = java.lang.Math.fma(-this.z, this.z, _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        d.x = Math.atan2(java.lang.Math.fma(this.x, this.w, -_t4), java.lang.Math.sqrt(_t12));
        if (_t12 <= 1.9721522630525295E-31) {
            d.y = Math.atan2(_t8, _t10);
            d.z = 0.0;
        } else {
            d.y = Math.atan2(_t7, _t9);
            d.z = Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(this.x, this.w, _t4), _t9 * java.lang.Math.fma(-this.x, this.y, this.z * this.w)), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
        }
        return d;
    }

    /** {@code getEulerAnglesYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesYXZ_mulAdd(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t0 = -this.x;
        double _t4 = this.y * this.z;
        double _t5 = this.y * this.w;
        double _t6 = 0.5 - this.y * this.y;
        double _t7 = this.x * this.z + _t5;
        double _t8 = _t0 * this.z + _t5;
        double _t9 = _t0 * this.x + _t6;
        double _t10 = _t6 - this.z * this.z;
        double _t12 = _t7 * _t7 + _t9 * _t9;
        d.x = Math.atan2(this.x * this.w - _t4, java.lang.Math.sqrt(_t12));
        if (_t12 <= 1.9721522630525295E-31) {
            d.y = Math.atan2(_t8, _t10);
            d.z = 0.0;
        } else {
            d.y = Math.atan2(_t7, _t9);
            d.z = Math.atan2(_t7 * (this.x * this.w + _t4) + _t9 * (this.z * this.w - this.x * this.y), _t7 * _t8 + _t9 * _t10);
        }
        return d;
    }

    /**
     * Get the Euler angles in radians of this quaternion for rotations about the Y, X and Z axes,
     * in that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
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
     * {@code double} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: this quaternion must have unit length; {@code epsilon} must lie in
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
        double _t0 = -this.x;
        double _t4 = this.y * this.z;
        double _t5 = this.y * this.w;
        double _t6 = java.lang.Math.fma(-this.y, this.y, 0.5);
        double _t7 = java.lang.Math.fma(this.x, this.z, _t5);
        double _t8 = java.lang.Math.fma(_t0, this.z, _t5);
        double _t9 = java.lang.Math.fma(_t0, this.x, _t6);
        double _t10 = java.lang.Math.fma(-this.z, this.z, _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        d.x = Math.atan2(java.lang.Math.fma(this.x, this.w, -_t4), java.lang.Math.sqrt(_t12));
        if (_t12 <= 0.25 * epsilon) {
            d.y = Math.atan2(_t8, _t10);
            d.z = 0.0;
        } else {
            d.y = Math.atan2(_t7, _t9);
            d.z = Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(this.x, this.w, _t4), _t9 * java.lang.Math.fma(-this.x, this.y, this.z * this.w)), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
        }
        return d;
    }

    /** {@code getEulerAnglesYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesYXZ_mulAdd(double epsilon, @Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t0 = -this.x;
        double _t4 = this.y * this.z;
        double _t5 = this.y * this.w;
        double _t6 = 0.5 - this.y * this.y;
        double _t7 = this.x * this.z + _t5;
        double _t8 = _t0 * this.z + _t5;
        double _t9 = _t0 * this.x + _t6;
        double _t10 = _t6 - this.z * this.z;
        double _t12 = _t7 * _t7 + _t9 * _t9;
        d.x = Math.atan2(this.x * this.w - _t4, java.lang.Math.sqrt(_t12));
        if (_t12 <= 0.25 * epsilon) {
            d.y = Math.atan2(_t8, _t10);
            d.z = 0.0;
        } else {
            d.y = Math.atan2(_t7, _t9);
            d.z = Math.atan2(_t7 * (this.x * this.w + _t4) + _t9 * (this.z * this.w - this.x * this.y), _t7 * _t8 + _t9 * _t10);
        }
        return d;
    }

    /**
     * Get the Euler angles in radians of this quaternion for rotations about the Y, Z and X axes,
     * in that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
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
     * {@code double} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesYZX(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesYZX_mulAdd(dest);
        Double3Impl d = (Double3Impl) dest;
        double _t4 = this.x * this.z;
        double _t5 = this.z * this.w;
        double _t6 = java.lang.Math.fma(-this.y, this.y, 0.5);
        double _t7 = java.lang.Math.fma(this.y, this.w, _t4);
        double _t8 = java.lang.Math.fma(this.y, this.w, -_t4);
        double _t9 = java.lang.Math.fma(-this.z, this.z, _t6);
        double _t10 = java.lang.Math.fma(-this.x, this.x, _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 1.9721522630525295E-31) {
            d.x = 0.0;
            d.y = Math.atan2(_t7, _t10);
        } else {
            d.x = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.x, this.w, this.y * this.z), _t9, java.lang.Math.fma(this.x, this.y, -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
            d.y = Math.atan2(_t8, _t9);
        }
        d.z = Math.atan2(java.lang.Math.fma(this.x, this.y, _t5), java.lang.Math.sqrt(_t12));
        return d;
    }

    /** {@code getEulerAnglesYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesYZX_mulAdd(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t4 = this.x * this.z;
        double _t5 = this.z * this.w;
        double _t6 = 0.5 - this.y * this.y;
        double _t7 = this.y * this.w + _t4;
        double _t8 = this.y * this.w - _t4;
        double _t9 = _t6 - this.z * this.z;
        double _t10 = _t6 - this.x * this.x;
        double _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 1.9721522630525295E-31) {
            d.x = 0.0;
            d.y = Math.atan2(_t7, _t10);
        } else {
            d.x = Math.atan2((this.x * this.w + this.y * this.z) * _t9 + (this.x * this.y - _t5) * _t8, _t7 * _t8 + _t10 * _t9);
            d.y = Math.atan2(_t8, _t9);
        }
        d.z = Math.atan2(this.x * this.y + _t5, java.lang.Math.sqrt(_t12));
        return d;
    }

    /**
     * Get the Euler angles in radians of this quaternion for rotations about the Y, Z and X axes,
     * in that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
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
     * {@code double} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: this quaternion must have unit length; {@code epsilon} must lie in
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
        double _t4 = this.x * this.z;
        double _t5 = this.z * this.w;
        double _t6 = java.lang.Math.fma(-this.y, this.y, 0.5);
        double _t7 = java.lang.Math.fma(this.y, this.w, _t4);
        double _t8 = java.lang.Math.fma(this.y, this.w, -_t4);
        double _t9 = java.lang.Math.fma(-this.z, this.z, _t6);
        double _t10 = java.lang.Math.fma(-this.x, this.x, _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 0.25 * epsilon) {
            d.x = 0.0;
            d.y = Math.atan2(_t7, _t10);
        } else {
            d.x = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.x, this.w, this.y * this.z), _t9, java.lang.Math.fma(this.x, this.y, -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
            d.y = Math.atan2(_t8, _t9);
        }
        d.z = Math.atan2(java.lang.Math.fma(this.x, this.y, _t5), java.lang.Math.sqrt(_t12));
        return d;
    }

    /** {@code getEulerAnglesYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesYZX_mulAdd(double epsilon, @Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t4 = this.x * this.z;
        double _t5 = this.z * this.w;
        double _t6 = 0.5 - this.y * this.y;
        double _t7 = this.y * this.w + _t4;
        double _t8 = this.y * this.w - _t4;
        double _t9 = _t6 - this.z * this.z;
        double _t10 = _t6 - this.x * this.x;
        double _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 0.25 * epsilon) {
            d.x = 0.0;
            d.y = Math.atan2(_t7, _t10);
        } else {
            d.x = Math.atan2((this.x * this.w + this.y * this.z) * _t9 + (this.x * this.y - _t5) * _t8, _t7 * _t8 + _t10 * _t9);
            d.y = Math.atan2(_t8, _t9);
        }
        d.z = Math.atan2(this.x * this.y + _t5, java.lang.Math.sqrt(_t12));
        return d;
    }

    /**
     * Get the Euler angles in radians of this quaternion for rotations about the Z, X and Y axes,
     * in that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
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
     * {@code double} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesZXY(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesZXY_mulAdd(dest);
        Double3Impl d = (Double3Impl) dest;
        double _t0 = -this.x;
        double _t4 = this.y * this.z;
        double _t5 = this.x * this.y;
        double _t6 = java.lang.Math.fma(-this.z, this.z, 0.5);
        double _t7 = java.lang.Math.fma(this.z, this.w, _t5);
        double _t8 = java.lang.Math.fma(this.z, this.w, -_t5);
        double _t9 = java.lang.Math.fma(_t0, this.x, _t6);
        double _t10 = java.lang.Math.fma(-this.y, this.y, _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        d.x = Math.atan2(java.lang.Math.fma(this.x, this.w, _t4), java.lang.Math.sqrt(_t12));
        if (_t12 <= 1.9721522630525295E-31) {
            d.y = 0.0;
            d.z = Math.atan2(_t7, _t10);
        } else {
            d.y = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.x, this.z, this.y * this.w), _t9, java.lang.Math.fma(_t0, this.w, _t4) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
            d.z = Math.atan2(_t8, _t9);
        }
        return d;
    }

    /** {@code getEulerAnglesZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesZXY_mulAdd(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t0 = -this.x;
        double _t4 = this.y * this.z;
        double _t5 = this.x * this.y;
        double _t6 = 0.5 - this.z * this.z;
        double _t7 = this.z * this.w + _t5;
        double _t8 = this.z * this.w - _t5;
        double _t9 = _t0 * this.x + _t6;
        double _t10 = _t6 - this.y * this.y;
        double _t12 = _t9 * _t9 + _t8 * _t8;
        d.x = Math.atan2(this.x * this.w + _t4, java.lang.Math.sqrt(_t12));
        if (_t12 <= 1.9721522630525295E-31) {
            d.y = 0.0;
            d.z = Math.atan2(_t7, _t10);
        } else {
            d.y = Math.atan2((this.x * this.z + this.y * this.w) * _t9 + (_t0 * this.w + _t4) * _t8, _t7 * _t8 + _t9 * _t10);
            d.z = Math.atan2(_t8, _t9);
        }
        return d;
    }

    /**
     * Get the Euler angles in radians of this quaternion for rotations about the Z, X and Y axes,
     * in that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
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
     * {@code double} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: this quaternion must have unit length; {@code epsilon} must lie in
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
        double _t0 = -this.x;
        double _t4 = this.y * this.z;
        double _t5 = this.x * this.y;
        double _t6 = java.lang.Math.fma(-this.z, this.z, 0.5);
        double _t7 = java.lang.Math.fma(this.z, this.w, _t5);
        double _t8 = java.lang.Math.fma(this.z, this.w, -_t5);
        double _t9 = java.lang.Math.fma(_t0, this.x, _t6);
        double _t10 = java.lang.Math.fma(-this.y, this.y, _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        d.x = Math.atan2(java.lang.Math.fma(this.x, this.w, _t4), java.lang.Math.sqrt(_t12));
        if (_t12 <= 0.25 * epsilon) {
            d.y = 0.0;
            d.z = Math.atan2(_t7, _t10);
        } else {
            d.y = Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.x, this.z, this.y * this.w), _t9, java.lang.Math.fma(_t0, this.w, _t4) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10));
            d.z = Math.atan2(_t8, _t9);
        }
        return d;
    }

    /** {@code getEulerAnglesZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesZXY_mulAdd(double epsilon, @Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t0 = -this.x;
        double _t4 = this.y * this.z;
        double _t5 = this.x * this.y;
        double _t6 = 0.5 - this.z * this.z;
        double _t7 = this.z * this.w + _t5;
        double _t8 = this.z * this.w - _t5;
        double _t9 = _t0 * this.x + _t6;
        double _t10 = _t6 - this.y * this.y;
        double _t12 = _t9 * _t9 + _t8 * _t8;
        d.x = Math.atan2(this.x * this.w + _t4, java.lang.Math.sqrt(_t12));
        if (_t12 <= 0.25 * epsilon) {
            d.y = 0.0;
            d.z = Math.atan2(_t7, _t10);
        } else {
            d.y = Math.atan2((this.x * this.z + this.y * this.w) * _t9 + (_t0 * this.w + _t4) * _t8, _t7 * _t8 + _t9 * _t10);
            d.z = Math.atan2(_t8, _t9);
        }
        return d;
    }

    /**
     * Get the Euler angles in radians of this quaternion for rotations about the Z, Y and X axes,
     * in that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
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
     * {@code double} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 getEulerAnglesZYX(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesZYX_mulAdd(dest);
        Double3Impl d = (Double3Impl) dest;
        double _t3 = -this.x;
        double _t4 = this.z * this.w;
        double _t5 = this.y * this.w;
        double _t6 = java.lang.Math.fma(-this.z, this.z, 0.5);
        double _t7 = java.lang.Math.fma(this.x, this.y, _t4);
        double _t8 = java.lang.Math.fma(_t3, this.y, _t4);
        double _t9 = java.lang.Math.fma(-this.y, this.y, _t6);
        double _t10 = java.lang.Math.fma(_t3, this.x, _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 1.9721522630525295E-31) {
            d.x = 0.0;
            d.z = Math.atan2(_t8, _t10);
        } else {
            d.x = Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(this.x, this.z, _t5), _t9 * java.lang.Math.fma(-this.y, this.z, this.x * this.w)), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
            d.z = Math.atan2(_t7, _t9);
        }
        d.y = Math.atan2(java.lang.Math.fma(_t3, this.z, _t5), java.lang.Math.sqrt(_t12));
        return d;
    }

    /** {@code getEulerAnglesZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesZYX_mulAdd(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t3 = -this.x;
        double _t4 = this.z * this.w;
        double _t5 = this.y * this.w;
        double _t6 = 0.5 - this.z * this.z;
        double _t7 = this.x * this.y + _t4;
        double _t8 = _t3 * this.y + _t4;
        double _t9 = _t6 - this.y * this.y;
        double _t10 = _t3 * this.x + _t6;
        double _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 1.9721522630525295E-31) {
            d.x = 0.0;
            d.z = Math.atan2(_t8, _t10);
        } else {
            d.x = Math.atan2(_t7 * (this.x * this.z + _t5) + _t9 * (this.x * this.w - this.y * this.z), _t7 * _t8 + _t10 * _t9);
            d.z = Math.atan2(_t7, _t9);
        }
        d.y = Math.atan2(_t3 * this.z + _t5, java.lang.Math.sqrt(_t12));
        return d;
    }

    /**
     * Get the Euler angles in radians of this quaternion for rotations about the Z, Y and X axes,
     * in that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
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
     * {@code double} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: this quaternion must have unit length; {@code epsilon} must lie in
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
        double _t3 = -this.x;
        double _t4 = this.z * this.w;
        double _t5 = this.y * this.w;
        double _t6 = java.lang.Math.fma(-this.z, this.z, 0.5);
        double _t7 = java.lang.Math.fma(this.x, this.y, _t4);
        double _t8 = java.lang.Math.fma(_t3, this.y, _t4);
        double _t9 = java.lang.Math.fma(-this.y, this.y, _t6);
        double _t10 = java.lang.Math.fma(_t3, this.x, _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 0.25 * epsilon) {
            d.x = 0.0;
            d.z = Math.atan2(_t8, _t10);
        } else {
            d.x = Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(this.x, this.z, _t5), _t9 * java.lang.Math.fma(-this.y, this.z, this.x * this.w)), java.lang.Math.fma(_t7, _t8, _t10 * _t9));
            d.z = Math.atan2(_t7, _t9);
        }
        d.y = Math.atan2(java.lang.Math.fma(_t3, this.z, _t5), java.lang.Math.sqrt(_t12));
        return d;
    }

    /** {@code getEulerAnglesZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesZYX_mulAdd(double epsilon, @Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t3 = -this.x;
        double _t4 = this.z * this.w;
        double _t5 = this.y * this.w;
        double _t6 = 0.5 - this.z * this.z;
        double _t7 = this.x * this.y + _t4;
        double _t8 = _t3 * this.y + _t4;
        double _t9 = _t6 - this.y * this.y;
        double _t10 = _t3 * this.x + _t6;
        double _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 0.25 * epsilon) {
            d.x = 0.0;
            d.z = Math.atan2(_t8, _t10);
        } else {
            d.x = Math.atan2(_t7 * (this.x * this.z + _t5) + _t9 * (this.x * this.w - this.y * this.z), _t7 * _t8 + _t10 * _t9);
            d.z = Math.atan2(_t7, _t9);
        }
        d.y = Math.atan2(_t3 * this.z + _t5, java.lang.Math.sqrt(_t12));
        return d;
    }

    /**
     * Integrate the angular velocity in the reference frame over the time step and apply the
     * resulting rotation on the left ({@code dq * this}) and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angularVel the angular velocity, in radians per second, applied in the reference frame
     * @param dt the time step
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat integrate(Double3R angularVel, double dt, @Mutated DoubleQuat dest) {
        Double3Impl angularVelImpl = (Double3Impl) angularVel;
        double angularVelX = angularVelImpl.x;
        double angularVelY = angularVelImpl.y;
        double angularVelZ = angularVelImpl.z;
        if (!org.joml2.internal.FmaSwitch.ON) return integrate_mulAdd(angularVelX, angularVelY, angularVelZ, dt, dest);
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t0 = 0.5 * dt;
        double _t1 = angularVelZ * _t0;
        double _t2 = angularVelX * _t0;
        double _t3 = angularVelY * _t0;
        double _t6 = java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, _t3 * _t3));
        double _t7 = java.lang.Math.sqrt(_t6);
        double _t9 = Math.cosWithSin(_t7);
        double _t12 = _t6 > 0.0 ? Math.sinWithCos(_t7) / _t7 : 1.0;
        double _rd0 = this.x;
        double _rd1 = this.y;
        double _rd2 = this.z;
        d.x = java.lang.Math.fma(_rd0, _t9, java.lang.Math.fma(this.w, _t2, java.lang.Math.fma(_rd2, _t3, -(_rd1 * _t1))) * _t12);
        d.y = java.lang.Math.fma(_rd1, _t9, java.lang.Math.fma(this.w, _t3, java.lang.Math.fma(_rd0, _t1, -(_rd2 * _t2))) * _t12);
        d.z = java.lang.Math.fma(_rd2, _t9, java.lang.Math.fma(this.w, _t1, java.lang.Math.fma(_rd1, _t2, -(_rd0 * _t3))) * _t12);
        d.w = java.lang.Math.fma(this.w, _t9, -java.lang.Math.fma(_rd2, _t1, java.lang.Math.fma(_rd0, _t2, _rd1 * _t3)) * _t12);
        return d;
    }

    /**
     * Integrate the angular velocity in the reference frame over the time step and apply the
     * resulting rotation on the left ({@code dq * this}) and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angularVelX the {@code x} component of the vector
     *        {@code (angularVelX, angularVelY, angularVelZ)}
     * @param angularVelY the {@code y} component of the vector
     *        {@code (angularVelX, angularVelY, angularVelZ)}
     * @param angularVelZ the {@code z} component of the vector
     *        {@code (angularVelX, angularVelY, angularVelZ)}
     * @param dt the time step
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat integrate(double angularVelX, double angularVelY, double angularVelZ, double dt, @Mutated DoubleQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return integrate_mulAdd(angularVelX, angularVelY, angularVelZ, dt, dest);
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t0 = 0.5 * dt;
        double _t1 = angularVelZ * _t0;
        double _t2 = angularVelX * _t0;
        double _t3 = angularVelY * _t0;
        double _t6 = java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, _t3 * _t3));
        double _t7 = java.lang.Math.sqrt(_t6);
        double _t9 = Math.cosWithSin(_t7);
        double _t12 = _t6 > 0.0 ? Math.sinWithCos(_t7) / _t7 : 1.0;
        double _rd0 = this.x;
        double _rd1 = this.y;
        double _rd2 = this.z;
        d.x = java.lang.Math.fma(_rd0, _t9, java.lang.Math.fma(this.w, _t2, java.lang.Math.fma(_rd2, _t3, -(_rd1 * _t1))) * _t12);
        d.y = java.lang.Math.fma(_rd1, _t9, java.lang.Math.fma(this.w, _t3, java.lang.Math.fma(_rd0, _t1, -(_rd2 * _t2))) * _t12);
        d.z = java.lang.Math.fma(_rd2, _t9, java.lang.Math.fma(this.w, _t1, java.lang.Math.fma(_rd1, _t2, -(_rd0 * _t3))) * _t12);
        d.w = java.lang.Math.fma(this.w, _t9, -java.lang.Math.fma(_rd2, _t1, java.lang.Math.fma(_rd0, _t2, _rd1 * _t3)) * _t12);
        return d;
    }

    /** {@code integrate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat integrate_mulAdd(double angularVelX, double angularVelY, double angularVelZ, double dt, @Mutated DoubleQuat dest) {
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t0 = 0.5 * dt;
        double _t1 = angularVelZ * _t0;
        double _t2 = angularVelX * _t0;
        double _t3 = angularVelY * _t0;
        double _t6 = _t1 * _t1 + (_t2 * _t2 + _t3 * _t3);
        double _t7 = java.lang.Math.sqrt(_t6);
        double _t9 = Math.cosWithSin(_t7);
        double _t12 = _t6 > 0.0 ? Math.sinWithCos(_t7) / _t7 : 1.0;
        double _rd0 = this.x;
        double _rd1 = this.y;
        double _rd2 = this.z;
        d.x = _rd0 * _t9 + (this.w * _t2 + (_rd2 * _t3 - _rd1 * _t1)) * _t12;
        d.y = _rd1 * _t9 + (this.w * _t3 + (_rd0 * _t1 - _rd2 * _t2)) * _t12;
        d.z = _rd2 * _t9 + (this.w * _t1 + (_rd1 * _t2 - _rd0 * _t3)) * _t12;
        d.w = this.w * _t9 - (_rd2 * _t1 + (_rd0 * _t2 + _rd1 * _t3)) * _t12;
        return d;
    }

    /**
     * Obtain the direction of {@code -X} before the transformation represented by this quaternion
     * is applied and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 invNegativeX(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return invNegativeX_mulAdd(dest);
        Double3Impl d = (Double3Impl) dest;
        double _t7 = java.lang.Math.fma(this.x, this.z, this.y * this.w);
        double _t8 = java.lang.Math.fma(this.x, this.y, -this.z * this.w);
        double _t12 = 0.5 * java.lang.Math.fma(-this.z, this.z, java.lang.Math.fma(-this.y, this.y, java.lang.Math.fma(this.x, this.x, this.w * this.w)));
        double _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            d.x = -(_t12 * _t15);
            d.y = -(_t8 * _t15);
            d.z = -(_t7 * _t15);
        } else {
            d.x = 0.0;
            d.y = 0.0;
            d.z = 0.0;
        }
        return d;
    }

    /** {@code invNegativeX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 invNegativeX_mulAdd(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t7 = this.x * this.z + this.y * this.w;
        double _t8 = this.x * this.y - this.z * this.w;
        double _t12 = 0.5 * (this.x * this.x + this.w * this.w - this.y * this.y - this.z * this.z);
        double _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            d.x = -(_t12 * _t15);
            d.y = -(_t8 * _t15);
            d.z = -(_t7 * _t15);
        } else {
            d.x = 0.0;
            d.y = 0.0;
            d.z = 0.0;
        }
        return d;
    }

    /**
     * Obtain the direction of {@code -Y} before the transformation represented by this quaternion
     * is applied and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 invNegativeY(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return invNegativeY_mulAdd(dest);
        Double3Impl d = (Double3Impl) dest;
        double _t7 = java.lang.Math.fma(this.x, this.y, this.z * this.w);
        double _t8 = java.lang.Math.fma(this.y, this.z, -this.x * this.w);
        double _t12 = 0.5 * java.lang.Math.fma(-this.x, this.x, java.lang.Math.fma(-this.z, this.z, java.lang.Math.fma(this.y, this.y, this.w * this.w)));
        double _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            d.x = -(_t7 * _t15);
            d.y = -(_t12 * _t15);
            d.z = -(_t8 * _t15);
        } else {
            d.x = 0.0;
            d.y = 0.0;
            d.z = 0.0;
        }
        return d;
    }

    /** {@code invNegativeY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 invNegativeY_mulAdd(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t7 = this.x * this.y + this.z * this.w;
        double _t8 = this.y * this.z - this.x * this.w;
        double _t12 = 0.5 * (this.y * this.y + this.w * this.w - this.z * this.z - this.x * this.x);
        double _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            d.x = -(_t7 * _t15);
            d.y = -(_t12 * _t15);
            d.z = -(_t8 * _t15);
        } else {
            d.x = 0.0;
            d.y = 0.0;
            d.z = 0.0;
        }
        return d;
    }

    /**
     * Obtain the direction of {@code -Z} before the transformation represented by this quaternion
     * is applied and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 invNegativeZ(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return invNegativeZ_mulAdd(dest);
        Double3Impl d = (Double3Impl) dest;
        double _t7 = java.lang.Math.fma(this.x, this.w, this.y * this.z);
        double _t8 = java.lang.Math.fma(this.x, this.z, -this.y * this.w);
        double _t12 = 0.5 * java.lang.Math.fma(-this.y, this.y, java.lang.Math.fma(-this.x, this.x, java.lang.Math.fma(this.z, this.z, this.w * this.w)));
        double _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            d.x = -(_t8 * _t15);
            d.y = -(_t7 * _t15);
            d.z = -(_t12 * _t15);
        } else {
            d.x = 0.0;
            d.y = 0.0;
            d.z = 0.0;
        }
        return d;
    }

    /** {@code invNegativeZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 invNegativeZ_mulAdd(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t7 = this.x * this.w + this.y * this.z;
        double _t8 = this.x * this.z - this.y * this.w;
        double _t12 = 0.5 * (this.z * this.z + this.w * this.w - this.x * this.x - this.y * this.y);
        double _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            d.x = -(_t8 * _t15);
            d.y = -(_t7 * _t15);
            d.z = -(_t12 * _t15);
        } else {
            d.x = 0.0;
            d.y = 0.0;
            d.z = 0.0;
        }
        return d;
    }

    /**
     * Obtain the direction of {@code -X} before the transformation represented by this quaternion
     * is applied and store the result in {@code dest}.
     * <p>
     * This method skips the normalization the plain variant performs.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 invNormalizedNegativeX(@Mutated Double3 dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            Double3Impl d = (Double3Impl) dest;
            double _t0 = this.z + this.z;
            double _t1 = this.y + this.y;
            d.x = java.lang.Math.fma(this.z, _t0, java.lang.Math.fma(this.y, _t1, -1.0));
            d.y = java.lang.Math.fma(this.w, _t0, -(this.x * _t1));
            d.z = -java.lang.Math.fma(this.x, _t0, this.w * _t1);
            return d;
        } else {
            Double3Impl d = (Double3Impl) dest;
            double _t0 = this.z + this.z;
            double _t1 = this.y + this.y;
            d.x = this.z * _t0 + (this.y * _t1 - 1.0);
            d.y = this.w * _t0 - this.x * _t1;
            d.z = -(this.x * _t0 + this.w * _t1);
            return d;
        }
    }

    /**
     * Obtain the direction of {@code -Y} before the transformation represented by this quaternion
     * is applied and store the result in {@code dest}.
     * <p>
     * This method skips the normalization the plain variant performs.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 invNormalizedNegativeY(@Mutated Double3 dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            Double3Impl d = (Double3Impl) dest;
            double _t0 = this.x + this.x;
            double _t1 = this.z + this.z;
            d.x = -java.lang.Math.fma(this.y, _t0, this.w * _t1);
            d.y = java.lang.Math.fma(this.x, _t0, java.lang.Math.fma(this.z, _t1, -1.0));
            d.z = java.lang.Math.fma(this.w, _t0, -(this.y * _t1));
            return d;
        } else {
            Double3Impl d = (Double3Impl) dest;
            double _t0 = this.x + this.x;
            double _t1 = this.z + this.z;
            d.x = -(this.y * _t0 + this.w * _t1);
            d.y = this.x * _t0 + (this.z * _t1 - 1.0);
            d.z = this.w * _t0 - this.y * _t1;
            return d;
        }
    }

    /**
     * Obtain the direction of {@code -Z} before the transformation represented by this quaternion
     * is applied and store the result in {@code dest}.
     * <p>
     * This method skips the normalization the plain variant performs.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 invNormalizedNegativeZ(@Mutated Double3 dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            Double3Impl d = (Double3Impl) dest;
            double _t0 = this.y + this.y;
            double _t1 = this.x + this.x;
            d.x = java.lang.Math.fma(this.w, _t0, -(this.z * _t1));
            d.y = -java.lang.Math.fma(this.z, _t0, this.w * _t1);
            d.z = java.lang.Math.fma(this.y, _t0, java.lang.Math.fma(this.x, _t1, -1.0));
            return d;
        } else {
            Double3Impl d = (Double3Impl) dest;
            double _t0 = this.y + this.y;
            double _t1 = this.x + this.x;
            d.x = this.w * _t0 - this.z * _t1;
            d.y = -(this.z * _t0 + this.w * _t1);
            d.z = this.y * _t0 + (this.x * _t1 - 1.0);
            return d;
        }
    }

    /**
     * Obtain the direction of {@code +X} before the transformation represented by this quaternion
     * is applied and store the result in {@code dest}.
     * <p>
     * This method skips the normalization the plain variant performs.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 invNormalizedPositiveX(@Mutated Double3 dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            Double3Impl d = (Double3Impl) dest;
            double _t0 = this.y + this.y;
            double _t1 = this.z + this.z;
            d.x = java.lang.Math.fma(-this.y, _t0, java.lang.Math.fma(-this.z, _t1, 1.0));
            d.y = java.lang.Math.fma(this.x, _t0, -(this.w * _t1));
            d.z = java.lang.Math.fma(this.x, _t1, this.w * _t0);
            return d;
        } else {
            Double3Impl d = (Double3Impl) dest;
            double _t0 = this.y + this.y;
            double _t1 = this.z + this.z;
            d.x = 1.0 - this.z * _t1 - this.y * _t0;
            d.y = this.x * _t0 - this.w * _t1;
            d.z = this.x * _t1 + this.w * _t0;
            return d;
        }
    }

    /**
     * Obtain the direction of {@code +Y} before the transformation represented by this quaternion
     * is applied and store the result in {@code dest}.
     * <p>
     * This method skips the normalization the plain variant performs.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 invNormalizedPositiveY(@Mutated Double3 dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            Double3Impl d = (Double3Impl) dest;
            double _t0 = this.x + this.x;
            double _t1 = this.z + this.z;
            d.x = java.lang.Math.fma(this.y, _t0, this.w * _t1);
            d.y = java.lang.Math.fma(-this.z, _t1, java.lang.Math.fma(-this.x, _t0, 1.0));
            d.z = java.lang.Math.fma(this.y, _t1, -(this.w * _t0));
            return d;
        } else {
            Double3Impl d = (Double3Impl) dest;
            double _t0 = this.x + this.x;
            double _t1 = this.z + this.z;
            d.x = this.y * _t0 + this.w * _t1;
            d.y = 1.0 - this.x * _t0 - this.z * _t1;
            d.z = this.y * _t1 - this.w * _t0;
            return d;
        }
    }

    /**
     * Obtain the direction of {@code +Z} before the transformation represented by this quaternion
     * is applied and store the result in {@code dest}.
     * <p>
     * This method skips the normalization the plain variant performs.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 invNormalizedPositiveZ(@Mutated Double3 dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            Double3Impl d = (Double3Impl) dest;
            double _t0 = this.x + this.x;
            double _t1 = this.y + this.y;
            d.x = java.lang.Math.fma(this.z, _t0, -(this.w * _t1));
            d.y = java.lang.Math.fma(this.z, _t1, this.w * _t0);
            d.z = java.lang.Math.fma(-this.x, _t0, java.lang.Math.fma(-this.y, _t1, 1.0));
            return d;
        } else {
            Double3Impl d = (Double3Impl) dest;
            double _t0 = this.x + this.x;
            double _t1 = this.y + this.y;
            d.x = this.z * _t0 - this.w * _t1;
            d.y = this.z * _t1 + this.w * _t0;
            d.z = 1.0 - this.y * _t1 - this.x * _t0;
            return d;
        }
    }

    /**
     * Obtain the direction of {@code +X} before the transformation represented by this quaternion
     * is applied and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 invPositiveX(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return invPositiveX_mulAdd(dest);
        Double3Impl d = (Double3Impl) dest;
        double _t7 = java.lang.Math.fma(this.x, this.z, this.y * this.w);
        double _t8 = java.lang.Math.fma(this.x, this.y, -this.z * this.w);
        double _t12 = 0.5 * java.lang.Math.fma(-this.z, this.z, java.lang.Math.fma(-this.y, this.y, java.lang.Math.fma(this.x, this.x, this.w * this.w)));
        double _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            d.x = _t12 * _t15;
            d.y = _t8 * _t15;
            d.z = _t7 * _t15;
        } else {
            d.x = 0.0;
            d.y = 0.0;
            d.z = 0.0;
        }
        return d;
    }

    /** {@code invPositiveX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 invPositiveX_mulAdd(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t7 = this.x * this.z + this.y * this.w;
        double _t8 = this.x * this.y - this.z * this.w;
        double _t12 = 0.5 * (this.x * this.x + this.w * this.w - this.y * this.y - this.z * this.z);
        double _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            d.x = _t12 * _t15;
            d.y = _t8 * _t15;
            d.z = _t7 * _t15;
        } else {
            d.x = 0.0;
            d.y = 0.0;
            d.z = 0.0;
        }
        return d;
    }

    /**
     * Obtain the direction of {@code +Y} before the transformation represented by this quaternion
     * is applied and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 invPositiveY(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return invPositiveY_mulAdd(dest);
        Double3Impl d = (Double3Impl) dest;
        double _t7 = java.lang.Math.fma(this.x, this.y, this.z * this.w);
        double _t8 = java.lang.Math.fma(this.y, this.z, -this.x * this.w);
        double _t12 = 0.5 * java.lang.Math.fma(-this.x, this.x, java.lang.Math.fma(-this.z, this.z, java.lang.Math.fma(this.y, this.y, this.w * this.w)));
        double _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            d.x = _t7 * _t15;
            d.y = _t12 * _t15;
            d.z = _t8 * _t15;
        } else {
            d.x = 0.0;
            d.y = 0.0;
            d.z = 0.0;
        }
        return d;
    }

    /** {@code invPositiveY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 invPositiveY_mulAdd(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t7 = this.x * this.y + this.z * this.w;
        double _t8 = this.y * this.z - this.x * this.w;
        double _t12 = 0.5 * (this.y * this.y + this.w * this.w - this.z * this.z - this.x * this.x);
        double _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            d.x = _t7 * _t15;
            d.y = _t12 * _t15;
            d.z = _t8 * _t15;
        } else {
            d.x = 0.0;
            d.y = 0.0;
            d.z = 0.0;
        }
        return d;
    }

    /**
     * Obtain the direction of {@code +Z} before the transformation represented by this quaternion
     * is applied and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 invPositiveZ(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return invPositiveZ_mulAdd(dest);
        Double3Impl d = (Double3Impl) dest;
        double _t7 = java.lang.Math.fma(this.x, this.w, this.y * this.z);
        double _t8 = java.lang.Math.fma(this.x, this.z, -this.y * this.w);
        double _t12 = 0.5 * java.lang.Math.fma(-this.y, this.y, java.lang.Math.fma(-this.x, this.x, java.lang.Math.fma(this.z, this.z, this.w * this.w)));
        double _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            d.x = _t8 * _t15;
            d.y = _t7 * _t15;
            d.z = _t12 * _t15;
        } else {
            d.x = 0.0;
            d.y = 0.0;
            d.z = 0.0;
        }
        return d;
    }

    /** {@code invPositiveZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 invPositiveZ_mulAdd(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t7 = this.x * this.w + this.y * this.z;
        double _t8 = this.x * this.z - this.y * this.w;
        double _t12 = 0.5 * (this.z * this.z + this.w * this.w - this.x * this.x - this.y * this.y);
        double _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            d.x = _t8 * _t15;
            d.y = _t7 * _t15;
            d.z = _t12 * _t15;
        } else {
            d.x = 0.0;
            d.y = 0.0;
            d.z = 0.0;
        }
        return d;
    }

    /**
     * Compute the length of this quaternion.
     * <p>
     * Result range: {@code [0, Infinity)}.
     * <p>
     * Valid input: nonzero magnitudes must lie between {@code 1.5e-154} and {@code 3.8e153}.
     *
     * @return the length of this quaternion
     */
    public double length() {
        if (org.joml2.internal.FmaSwitch.ON) {
            return java.lang.Math.sqrt(java.lang.Math.fma(this.w, this.w, java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y))));
        } else {
            return java.lang.Math.sqrt(this.w * this.w + (this.z * this.z + (this.x * this.x + this.y * this.y)));
        }
    }

    /**
     * Compute the squared length of this quaternion.
     * <p>
     * Result range: {@code [0, Infinity)}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the squared length of this quaternion
     */
    public double lengthSquared() {
        if (org.joml2.internal.FmaSwitch.ON) {
            return java.lang.Math.fma(this.w, this.w, java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y)));
        } else {
            return this.w * this.w + (this.z * this.z + (this.x * this.x + this.y * this.y));
        }
    }

    /**
     * Compute the natural logarithm of this quaternion and store the result in {@code dest}.
     * <p>
     * The rotation angle is recovered with {@code atan2}, so it keeps full {@code double}
     * resolution down to 0 - small rotations are not truncated.
     * <p>
     * For a negative real quaternion ({@code x = y = z = 0}, {@code w < 0}), the axis of rotation
     * is undetermined. This method returns the logarithm of {@code -w} with a zero vector part.
     * Applying {@code exp} to that result gives the positive real quaternion.
     * <p>
     * Valid input: this quaternion must be non-zero.
     *
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat log(@Mutated DoubleQuat dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _t2 = java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y));
            double _t7 = _t2 > 0.0 ? Math.atan2(java.lang.Math.sqrt(_t2), this.w) / java.lang.Math.sqrt(_t2) : 0.0;
            d.x = this.x * _t7;
            d.y = this.y * _t7;
            d.z = this.z * _t7;
            d.w = 0.5 * Math.log(java.lang.Math.fma(this.w, this.w, _t2));
            return d;
        } else {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _t2 = this.z * this.z + (this.x * this.x + this.y * this.y);
            double _t7 = _t2 > 0.0 ? Math.atan2(java.lang.Math.sqrt(_t2), this.w) / java.lang.Math.sqrt(_t2) : 0.0;
            d.x = this.x * _t7;
            d.y = this.y * _t7;
            d.z = this.z * _t7;
            d.w = 0.5 * Math.log(this.w * this.w + _t2);
            return d;
        }
    }

    /**
     * Obtain the direction of {@code -X} after the transformation represented by this quaternion is
     * applied and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 negativeX(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return negativeX_mulAdd(dest);
        Double3Impl d = (Double3Impl) dest;
        double _t7 = java.lang.Math.fma(this.x, this.y, this.z * this.w);
        double _t8 = java.lang.Math.fma(this.x, this.z, -this.y * this.w);
        double _t12 = 0.5 * java.lang.Math.fma(-this.z, this.z, java.lang.Math.fma(-this.y, this.y, java.lang.Math.fma(this.x, this.x, this.w * this.w)));
        double _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            d.x = -(_t12 * _t15);
            d.y = -(_t7 * _t15);
            d.z = -(_t8 * _t15);
        } else {
            d.x = 0.0;
            d.y = 0.0;
            d.z = 0.0;
        }
        return d;
    }

    /** {@code negativeX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 negativeX_mulAdd(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t7 = this.x * this.y + this.z * this.w;
        double _t8 = this.x * this.z - this.y * this.w;
        double _t12 = 0.5 * (this.x * this.x + this.w * this.w - this.y * this.y - this.z * this.z);
        double _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            d.x = -(_t12 * _t15);
            d.y = -(_t7 * _t15);
            d.z = -(_t8 * _t15);
        } else {
            d.x = 0.0;
            d.y = 0.0;
            d.z = 0.0;
        }
        return d;
    }

    /**
     * Obtain the direction of {@code -Y} after the transformation represented by this quaternion is
     * applied and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 negativeY(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return negativeY_mulAdd(dest);
        Double3Impl d = (Double3Impl) dest;
        double _t7 = java.lang.Math.fma(this.x, this.w, this.y * this.z);
        double _t8 = java.lang.Math.fma(this.x, this.y, -this.z * this.w);
        double _t12 = 0.5 * java.lang.Math.fma(-this.x, this.x, java.lang.Math.fma(-this.z, this.z, java.lang.Math.fma(this.y, this.y, this.w * this.w)));
        double _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            d.x = -(_t8 * _t15);
            d.y = -(_t12 * _t15);
            d.z = -(_t7 * _t15);
        } else {
            d.x = 0.0;
            d.y = 0.0;
            d.z = 0.0;
        }
        return d;
    }

    /** {@code negativeY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 negativeY_mulAdd(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t7 = this.x * this.w + this.y * this.z;
        double _t8 = this.x * this.y - this.z * this.w;
        double _t12 = 0.5 * (this.y * this.y + this.w * this.w - this.z * this.z - this.x * this.x);
        double _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            d.x = -(_t8 * _t15);
            d.y = -(_t12 * _t15);
            d.z = -(_t7 * _t15);
        } else {
            d.x = 0.0;
            d.y = 0.0;
            d.z = 0.0;
        }
        return d;
    }

    /**
     * Obtain the direction of {@code -Z} after the transformation represented by this quaternion is
     * applied and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 negativeZ(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return negativeZ_mulAdd(dest);
        Double3Impl d = (Double3Impl) dest;
        double _t7 = java.lang.Math.fma(this.x, this.z, this.y * this.w);
        double _t8 = java.lang.Math.fma(this.y, this.z, -this.x * this.w);
        double _t12 = 0.5 * java.lang.Math.fma(-this.y, this.y, java.lang.Math.fma(-this.x, this.x, java.lang.Math.fma(this.z, this.z, this.w * this.w)));
        double _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            d.x = -(_t7 * _t15);
            d.y = -(_t8 * _t15);
            d.z = -(_t12 * _t15);
        } else {
            d.x = 0.0;
            d.y = 0.0;
            d.z = 0.0;
        }
        return d;
    }

    /** {@code negativeZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 negativeZ_mulAdd(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t7 = this.x * this.z + this.y * this.w;
        double _t8 = this.y * this.z - this.x * this.w;
        double _t12 = 0.5 * (this.z * this.z + this.w * this.w - this.x * this.x - this.y * this.y);
        double _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            d.x = -(_t7 * _t15);
            d.y = -(_t8 * _t15);
            d.z = -(_t12 * _t15);
        } else {
            d.x = 0.0;
            d.y = 0.0;
            d.z = 0.0;
        }
        return d;
    }

    /**
     * Normalize this quaternion to unit length and store the result in {@code dest}.
     * <p>
     * Valid input: nonzero magnitudes must lie between {@code 1.5e-154} and {@code 3.8e153}.
     *
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat normalize(@Mutated DoubleQuat dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _t3 = java.lang.Math.fma(this.w, this.w, java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y)));
            double _t4 = 1.0 / java.lang.Math.sqrt(_t3);
            if (_t3 != 0.0) {
                d.x = this.x * _t4;
                d.y = this.y * _t4;
                d.z = this.z * _t4;
                d.w = this.w * _t4;
            } else {
                d.x = 0.0;
                d.y = 0.0;
                d.z = 0.0;
                d.w = 0.0;
            }
            return d;
        } else {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _t3 = this.w * this.w + (this.z * this.z + (this.x * this.x + this.y * this.y));
            double _t4 = 1.0 / java.lang.Math.sqrt(_t3);
            if (_t3 != 0.0) {
                d.x = this.x * _t4;
                d.y = this.y * _t4;
                d.z = this.z * _t4;
                d.w = this.w * _t4;
            } else {
                d.x = 0.0;
                d.y = 0.0;
                d.z = 0.0;
                d.w = 0.0;
            }
            return d;
        }
    }

    /**
     * Obtain the direction of {@code -X} after the transformation represented by this quaternion is
     * applied and store the result in {@code dest}.
     * <p>
     * This method skips the normalization the plain variant performs.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 normalizedNegativeX(@Mutated Double3 dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            Double3Impl d = (Double3Impl) dest;
            double _t0 = this.z + this.z;
            double _t1 = this.y + this.y;
            d.x = java.lang.Math.fma(this.z, _t0, java.lang.Math.fma(this.y, _t1, -1.0));
            d.y = -java.lang.Math.fma(this.x, _t1, this.w * _t0);
            d.z = java.lang.Math.fma(this.w, _t1, -(this.x * _t0));
            return d;
        } else {
            Double3Impl d = (Double3Impl) dest;
            double _t0 = this.z + this.z;
            double _t1 = this.y + this.y;
            d.x = this.z * _t0 + (this.y * _t1 - 1.0);
            d.y = -(this.x * _t1 + this.w * _t0);
            d.z = this.w * _t1 - this.x * _t0;
            return d;
        }
    }

    /**
     * Obtain the direction of {@code -Y} after the transformation represented by this quaternion is
     * applied and store the result in {@code dest}.
     * <p>
     * This method skips the normalization the plain variant performs.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 normalizedNegativeY(@Mutated Double3 dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            Double3Impl d = (Double3Impl) dest;
            double _t0 = this.z + this.z;
            double _t1 = this.x + this.x;
            d.x = java.lang.Math.fma(this.w, _t0, -(this.y * _t1));
            d.y = java.lang.Math.fma(this.x, _t1, java.lang.Math.fma(this.z, _t0, -1.0));
            d.z = -java.lang.Math.fma(this.y, _t0, this.w * _t1);
            return d;
        } else {
            Double3Impl d = (Double3Impl) dest;
            double _t0 = this.z + this.z;
            double _t1 = this.x + this.x;
            d.x = this.w * _t0 - this.y * _t1;
            d.y = this.x * _t1 + (this.z * _t0 - 1.0);
            d.z = -(this.y * _t0 + this.w * _t1);
            return d;
        }
    }

    /**
     * Obtain the direction of {@code -Z} after the transformation represented by this quaternion is
     * applied and store the result in {@code dest}.
     * <p>
     * This method skips the normalization the plain variant performs.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 normalizedNegativeZ(@Mutated Double3 dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            Double3Impl d = (Double3Impl) dest;
            double _t0 = this.x + this.x;
            double _t1 = this.y + this.y;
            d.x = -java.lang.Math.fma(this.z, _t0, this.w * _t1);
            d.y = java.lang.Math.fma(this.w, _t0, -(this.z * _t1));
            d.z = java.lang.Math.fma(this.y, _t1, java.lang.Math.fma(this.x, _t0, -1.0));
            return d;
        } else {
            Double3Impl d = (Double3Impl) dest;
            double _t0 = this.x + this.x;
            double _t1 = this.y + this.y;
            d.x = -(this.z * _t0 + this.w * _t1);
            d.y = this.w * _t0 - this.z * _t1;
            d.z = this.y * _t1 + (this.x * _t0 - 1.0);
            return d;
        }
    }

    /**
     * Obtain the direction of {@code +X} after the transformation represented by this quaternion is
     * applied and store the result in {@code dest}.
     * <p>
     * This method skips the normalization the plain variant performs.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 normalizedPositiveX(@Mutated Double3 dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            Double3Impl d = (Double3Impl) dest;
            double _t0 = this.y + this.y;
            double _t1 = this.z + this.z;
            d.x = java.lang.Math.fma(-this.y, _t0, java.lang.Math.fma(-this.z, _t1, 1.0));
            d.y = java.lang.Math.fma(this.x, _t0, this.w * _t1);
            d.z = java.lang.Math.fma(this.x, _t1, -(this.w * _t0));
            return d;
        } else {
            Double3Impl d = (Double3Impl) dest;
            double _t0 = this.y + this.y;
            double _t1 = this.z + this.z;
            d.x = 1.0 - this.z * _t1 - this.y * _t0;
            d.y = this.x * _t0 + this.w * _t1;
            d.z = this.x * _t1 - this.w * _t0;
            return d;
        }
    }

    /**
     * Obtain the direction of {@code +Y} after the transformation represented by this quaternion is
     * applied and store the result in {@code dest}.
     * <p>
     * This method skips the normalization the plain variant performs.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 normalizedPositiveY(@Mutated Double3 dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            Double3Impl d = (Double3Impl) dest;
            double _t0 = this.x + this.x;
            double _t1 = this.z + this.z;
            d.x = java.lang.Math.fma(this.y, _t0, -(this.w * _t1));
            d.y = java.lang.Math.fma(-this.z, _t1, java.lang.Math.fma(-this.x, _t0, 1.0));
            d.z = java.lang.Math.fma(this.y, _t1, this.w * _t0);
            return d;
        } else {
            Double3Impl d = (Double3Impl) dest;
            double _t0 = this.x + this.x;
            double _t1 = this.z + this.z;
            d.x = this.y * _t0 - this.w * _t1;
            d.y = 1.0 - this.x * _t0 - this.z * _t1;
            d.z = this.y * _t1 + this.w * _t0;
            return d;
        }
    }

    /**
     * Obtain the direction of {@code +Z} after the transformation represented by this quaternion is
     * applied and store the result in {@code dest}.
     * <p>
     * This method skips the normalization the plain variant performs.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 normalizedPositiveZ(@Mutated Double3 dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            Double3Impl d = (Double3Impl) dest;
            double _t0 = this.x + this.x;
            double _t1 = this.y + this.y;
            d.x = java.lang.Math.fma(this.z, _t0, this.w * _t1);
            d.y = java.lang.Math.fma(this.z, _t1, -(this.w * _t0));
            d.z = java.lang.Math.fma(-this.x, _t0, java.lang.Math.fma(-this.y, _t1, 1.0));
            return d;
        } else {
            Double3Impl d = (Double3Impl) dest;
            double _t0 = this.x + this.x;
            double _t1 = this.y + this.y;
            d.x = this.z * _t0 + this.w * _t1;
            d.y = this.z * _t1 - this.w * _t0;
            d.z = 1.0 - this.y * _t1 - this.x * _t0;
            return d;
        }
    }

    /**
     * Obtain the direction of {@code +X} after the transformation represented by this quaternion is
     * applied and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 positiveX(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return positiveX_mulAdd(dest);
        Double3Impl d = (Double3Impl) dest;
        double _t7 = java.lang.Math.fma(this.x, this.y, this.z * this.w);
        double _t8 = java.lang.Math.fma(this.x, this.z, -this.y * this.w);
        double _t12 = 0.5 * java.lang.Math.fma(-this.z, this.z, java.lang.Math.fma(-this.y, this.y, java.lang.Math.fma(this.x, this.x, this.w * this.w)));
        double _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            d.x = _t12 * _t15;
            d.y = _t7 * _t15;
            d.z = _t8 * _t15;
        } else {
            d.x = 0.0;
            d.y = 0.0;
            d.z = 0.0;
        }
        return d;
    }

    /** {@code positiveX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 positiveX_mulAdd(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t7 = this.x * this.y + this.z * this.w;
        double _t8 = this.x * this.z - this.y * this.w;
        double _t12 = 0.5 * (this.x * this.x + this.w * this.w - this.y * this.y - this.z * this.z);
        double _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            d.x = _t12 * _t15;
            d.y = _t7 * _t15;
            d.z = _t8 * _t15;
        } else {
            d.x = 0.0;
            d.y = 0.0;
            d.z = 0.0;
        }
        return d;
    }

    /**
     * Obtain the direction of {@code +Y} after the transformation represented by this quaternion is
     * applied and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 positiveY(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return positiveY_mulAdd(dest);
        Double3Impl d = (Double3Impl) dest;
        double _t7 = java.lang.Math.fma(this.x, this.w, this.y * this.z);
        double _t8 = java.lang.Math.fma(this.x, this.y, -this.z * this.w);
        double _t12 = 0.5 * java.lang.Math.fma(-this.x, this.x, java.lang.Math.fma(-this.z, this.z, java.lang.Math.fma(this.y, this.y, this.w * this.w)));
        double _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            d.x = _t8 * _t15;
            d.y = _t12 * _t15;
            d.z = _t7 * _t15;
        } else {
            d.x = 0.0;
            d.y = 0.0;
            d.z = 0.0;
        }
        return d;
    }

    /** {@code positiveY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 positiveY_mulAdd(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t7 = this.x * this.w + this.y * this.z;
        double _t8 = this.x * this.y - this.z * this.w;
        double _t12 = 0.5 * (this.y * this.y + this.w * this.w - this.z * this.z - this.x * this.x);
        double _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            d.x = _t8 * _t15;
            d.y = _t12 * _t15;
            d.z = _t7 * _t15;
        } else {
            d.x = 0.0;
            d.y = 0.0;
            d.z = 0.0;
        }
        return d;
    }

    /**
     * Obtain the direction of {@code +Z} after the transformation represented by this quaternion is
     * applied and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public Double3 positiveZ(@Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return positiveZ_mulAdd(dest);
        Double3Impl d = (Double3Impl) dest;
        double _t7 = java.lang.Math.fma(this.x, this.z, this.y * this.w);
        double _t8 = java.lang.Math.fma(this.y, this.z, -this.x * this.w);
        double _t12 = 0.5 * java.lang.Math.fma(-this.y, this.y, java.lang.Math.fma(-this.x, this.x, java.lang.Math.fma(this.z, this.z, this.w * this.w)));
        double _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            d.x = _t7 * _t15;
            d.y = _t8 * _t15;
            d.z = _t12 * _t15;
        } else {
            d.x = 0.0;
            d.y = 0.0;
            d.z = 0.0;
        }
        return d;
    }

    /** {@code positiveZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 positiveZ_mulAdd(@Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t7 = this.x * this.z + this.y * this.w;
        double _t8 = this.y * this.z - this.x * this.w;
        double _t12 = 0.5 * (this.z * this.z + this.w * this.w - this.x * this.x - this.y * this.y);
        double _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
        double _t15 = 1.0 / java.lang.Math.sqrt(_t14);
        if (_t14 != 0.0) {
            d.x = _t7 * _t15;
            d.y = _t8 * _t15;
            d.z = _t12 * _t15;
        } else {
            d.x = 0.0;
            d.y = 0.0;
            d.z = 0.0;
        }
        return d;
    }

    /**
     * Raise this quaternion to the power of {@code t}, i.e. compute {@code exp(t * log(this))}, and
     * store the result in {@code dest}.
     * <p>
     * The rotation angle is recovered with {@code atan2}, so it keeps full {@code double}
     * resolution down to 0 - small rotations are not truncated.
     * <p>
     * Valid input: {@code t} must lie in {@code [-67108864, 67108864]}.
     *
     * @param t the exponent
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat pow(double t, @Mutated DoubleQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return pow_mulAdd(t, dest);
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t2 = java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y));
        double _t7 = t * Math.atan2(java.lang.Math.sqrt(_t2), this.w);
        double _t14 = Math.exp(t == 0.0 ? 0.0 : t * 0.5 * Math.log(java.lang.Math.fma(this.w, this.w, _t2)));
        if (!(_t14 < Double.POSITIVE_INFINITY)) return pow_degenerate_fma(t, dest);
        double _t15 = _t2 > 0.0 ? 1.0 / java.lang.Math.sqrt(_t2) : 0.0;
        double _t16 = Math.sinWithCos(_t7) * _t14;
        d.x = _t16 * (this.x * _t15);
        d.y = _t16 * (this.y * _t15);
        d.z = _t16 * (this.z * _t15);
        d.w = _t14 * (_t2 > 0.0 ? Math.cosWithSin(_t7) : 1.0);
        return d;
    }

    /** {@code pow} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat pow_mulAdd(double t, @Mutated DoubleQuat dest) {
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t2 = this.z * this.z + (this.x * this.x + this.y * this.y);
        double _t7 = t * Math.atan2(java.lang.Math.sqrt(_t2), this.w);
        double _t14 = Math.exp(t == 0.0 ? 0.0 : t * 0.5 * Math.log(this.w * this.w + _t2));
        if (!(_t14 < Double.POSITIVE_INFINITY)) return pow_degenerate_mulAdd(t, dest);
        double _t15 = _t2 > 0.0 ? 1.0 / java.lang.Math.sqrt(_t2) : 0.0;
        double _t16 = Math.sinWithCos(_t7) * _t14;
        d.x = _t16 * (this.x * _t15);
        d.y = _t16 * (this.y * _t15);
        d.z = _t16 * (this.z * _t15);
        d.w = _t14 * (_t2 > 0.0 ? Math.cosWithSin(_t7) : 1.0);
        return d;
    }

    /**
     * Degenerate-input path of {@code pow}: its methods leave here when the exponential of the
     * scalar part overflows or is NaN; reached only through them.
     */
    private DoubleQuat pow_degenerate_fma(double t, @Mutated DoubleQuat dest) {
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t2 = java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y));
        double _t8 = t * Math.atan2(java.lang.Math.sqrt(_t2), this.w);
        double _t9 = Math.sinWithCos(_t8);
        double _t15 = Math.min(Math.exp(0.5 * (t == 0.0 ? 0.0 : t * 0.5 * Math.log(java.lang.Math.fma(this.w, this.w, _t2)))), 1.7976931348623157E308);
        double _t16 = _t2 > 0.0 ? 1.0 / java.lang.Math.sqrt(_t2) : 0.0;
        d.x = _t15 * (_t15 * (_t9 * (this.x * _t16)));
        d.y = _t15 * (_t15 * (_t9 * (this.y * _t16)));
        d.z = _t15 * (_t15 * (_t9 * (this.z * _t16)));
        d.w = _t15 * (_t15 * (_t2 > 0.0 ? Math.cosWithSin(_t8) : 1.0));
        return d;
    }

    /**
     * Degenerate-input path of {@code pow}: its methods leave here when the exponential of the
     * scalar part overflows or is NaN; reached only through them.
     */
    private DoubleQuat pow_degenerate_mulAdd(double t, @Mutated DoubleQuat dest) {
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t2 = this.z * this.z + (this.x * this.x + this.y * this.y);
        double _t8 = t * Math.atan2(java.lang.Math.sqrt(_t2), this.w);
        double _t9 = Math.sinWithCos(_t8);
        double _t15 = Math.min(Math.exp(0.5 * (t == 0.0 ? 0.0 : t * 0.5 * Math.log(this.w * this.w + _t2))), 1.7976931348623157E308);
        double _t16 = _t2 > 0.0 ? 1.0 / java.lang.Math.sqrt(_t2) : 0.0;
        d.x = _t15 * (_t15 * (_t9 * (this.x * _t16)));
        d.y = _t15 * (_t15 * (_t9 * (this.y * _t16)));
        d.z = _t15 * (_t15 * (_t9 * (this.z * _t16)));
        d.w = _t15 * (_t15 * (_t2 > 0.0 ? Math.cosWithSin(_t8) : 1.0));
        return d;
    }

    /**
     * Multiply this quaternion on the left by {@code other} and store the result in {@code dest}.
     * <p>
     * The result is {@code R * Q}, where {@code Q} is this quaternion and {@code R} is the other
     * operand. In {@code R * Q * v}, {@code R} acts last.
     * <p>
     * Identical to {@link #preMul}; the lower-case spelling is kept for JOML 1 source
     * compatibility.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the left operand
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat premul(DoubleQuatR other, @Mutated DoubleQuat dest) {
        return preMul(other, dest);
    }

    /**
     * Multiply this quaternion on the left by ({@code otherX}, {@code otherY}, {@code otherZ},
     * {@code otherW}) and store the result in {@code dest}.
     * <p>
     * The result is {@code R * Q}, where {@code Q} is this quaternion and {@code R} is the other
     * operand. In {@code R * Q * v}, {@code R} acts last.
     * <p>
     * Identical to {@link #preMul}; the lower-case spelling is kept for JOML 1 source
     * compatibility.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param otherX the {@code x} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherY the {@code y} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherZ the {@code z} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param otherW the {@code w} component of the quaternion
     *        {@code (otherX, otherY, otherZ, otherW)}
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat premul(double otherX, double otherY, double otherZ, double otherW, @Mutated DoubleQuat dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _rd0 = this.x;
            double _rd1 = this.y;
            double _rd2 = this.z;
            d.x = java.lang.Math.fma(otherX, this.w, otherW * _rd0) + java.lang.Math.fma(otherY, _rd2, -(otherZ * _rd1));
            d.y = java.lang.Math.fma(otherY, this.w, otherZ * _rd0) + java.lang.Math.fma(otherW, _rd1, -otherX * _rd2);
            d.z = java.lang.Math.fma(otherX, _rd1, otherW * _rd2) + java.lang.Math.fma(otherZ, this.w, -(otherY * _rd0));
            d.w = java.lang.Math.fma(otherW, this.w, -otherX * _rd0) - java.lang.Math.fma(otherY, _rd1, otherZ * _rd2);
            return d;
        } else {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _rd0 = this.x;
            double _rd1 = this.y;
            double _rd2 = this.z;
            d.x = otherX * this.w + otherW * _rd0 + (otherY * _rd2 - otherZ * _rd1);
            d.y = otherY * this.w + otherZ * _rd0 + (otherW * _rd1 - otherX * _rd2);
            d.z = otherX * _rd1 + otherW * _rd2 + (otherZ * this.w - otherY * _rd0);
            d.w = otherW * this.w - otherX * _rd0 - (otherY * _rd1 + otherZ * _rd2);
            return d;
        }
    }

    /**
     * Rotate this quaternion towards {@code target}, by at most the specified angle, and store the
     * result in {@code dest}.
     * <p>
     * The angle between the rotations comes from the differences of their components, so it keeps
     * full {@code double} resolution down to 0 - the last small step is not lost.
     * <p>
     * Valid input: this quaternion must have unit length; {@code target} must have unit length;
     * {@code step} must not be negative.
     *
     * @param target the target rotation
     * @param step the maximum rotation angle in radians
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat rotateTowards(DoubleQuatR target, double step, @Mutated DoubleQuat dest) {
        DoubleQuatImpl targetImpl = (DoubleQuatImpl) target;
        double targetX = targetImpl.x;
        double targetY = targetImpl.y;
        double targetZ = targetImpl.z;
        double targetW = targetImpl.w;
        if (!org.joml2.internal.FmaSwitch.ON) return rotateTowards_mulAdd(targetX, targetY, targetZ, targetW, step, dest);
        double _r0 = this.w;
        double _r1 = this.z;
        double _r2 = this.x;
        double _r3 = this.y;
        double _t5 = Math.min(0.5 * step, 2.0);
        double _t11 = java.lang.Math.fma(_r0, targetW, java.lang.Math.fma(_r1, targetZ, java.lang.Math.fma(_r2, targetX, _r3 * targetY)));
        double _t12 = java.lang.Math.abs(_t11);
        double _t13 = _t11 < 0.0 ? -1.0 : 1.0;
        double _t14 = java.lang.Math.fma(-targetW, _t13, _r0);
        double _t15 = java.lang.Math.fma(-targetZ, _t13, _r1);
        double _t16 = java.lang.Math.fma(-targetX, _t13, _r2);
        double _t17 = java.lang.Math.fma(-targetY, _t13, _r3);
        double _t21 = java.lang.Math.fma(_t14, _t14, java.lang.Math.fma(_t15, _t15, java.lang.Math.fma(_t16, _t16, _t17 * _t17)));
        double _t25 = Math.sinWithCos(_t5) / java.lang.Math.sqrt(_t21 * java.lang.Math.fma(0.25, _t21, _t12));
        return rotateTowards_sbfa68797_1_fma(targetX, targetY, targetZ, targetW, (DoubleQuatImpl) dest, _r0, _r1, _r2, _r3, _t13, _t25, java.lang.Math.fma(-_t25, _t12, Math.cosWithSin(_t5)));
    }

    /**
     * Rotate this quaternion towards ({@code targetX}, {@code targetY}, {@code targetZ},
     * {@code targetW}), by at most the specified angle, and store the result in {@code dest}.
     * <p>
     * The angle between the rotations comes from the differences of their components, so it keeps
     * full {@code double} resolution down to 0 - the last small step is not lost.
     * <p>
     * Valid input: this quaternion must have unit length;
     * {@code (targetX, targetY, targetZ, targetW)} must have unit length; {@code step} must not be
     * negative.
     *
     * @param targetX the {@code x} component of the quaternion
     *        {@code (targetX, targetY, targetZ, targetW)}
     * @param targetY the {@code y} component of the quaternion
     *        {@code (targetX, targetY, targetZ, targetW)}
     * @param targetZ the {@code z} component of the quaternion
     *        {@code (targetX, targetY, targetZ, targetW)}
     * @param targetW the {@code w} component of the quaternion
     *        {@code (targetX, targetY, targetZ, targetW)}
     * @param step the maximum rotation angle in radians
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat rotateTowards(double targetX, double targetY, double targetZ, double targetW, double step, @Mutated DoubleQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateTowards_mulAdd(targetX, targetY, targetZ, targetW, step, dest);
        double _r0 = this.w;
        double _r1 = this.z;
        double _r2 = this.x;
        double _r3 = this.y;
        double _t5 = Math.min(0.5 * step, 2.0);
        double _t11 = java.lang.Math.fma(_r0, targetW, java.lang.Math.fma(_r1, targetZ, java.lang.Math.fma(_r2, targetX, _r3 * targetY)));
        double _t12 = java.lang.Math.abs(_t11);
        double _t13 = _t11 < 0.0 ? -1.0 : 1.0;
        double _t14 = java.lang.Math.fma(-targetW, _t13, _r0);
        double _t15 = java.lang.Math.fma(-targetZ, _t13, _r1);
        double _t16 = java.lang.Math.fma(-targetX, _t13, _r2);
        double _t17 = java.lang.Math.fma(-targetY, _t13, _r3);
        double _t21 = java.lang.Math.fma(_t14, _t14, java.lang.Math.fma(_t15, _t15, java.lang.Math.fma(_t16, _t16, _t17 * _t17)));
        double _t25 = Math.sinWithCos(_t5) / java.lang.Math.sqrt(_t21 * java.lang.Math.fma(0.25, _t21, _t12));
        return rotateTowards_sbfa68797_1_fma(targetX, targetY, targetZ, targetW, (DoubleQuatImpl) dest, _r0, _r1, _r2, _r3, _t13, _t25, java.lang.Math.fma(-_t25, _t12, Math.cosWithSin(_t5)));
    }

    /** {@code rotateTowards} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat rotateTowards_mulAdd(double targetX, double targetY, double targetZ, double targetW, double step, @Mutated DoubleQuat dest) {
        double _r0 = this.w;
        double _r1 = this.z;
        double _r2 = this.x;
        double _r3 = this.y;
        double _t5 = Math.min(0.5 * step, 2.0);
        double _t11 = _r0 * targetW + (_r1 * targetZ + (_r2 * targetX + _r3 * targetY));
        double _t12 = java.lang.Math.abs(_t11);
        double _t13 = _t11 < 0.0 ? -1.0 : 1.0;
        double _t14 = _r0 - targetW * _t13;
        double _t15 = _r1 - targetZ * _t13;
        double _t16 = _r2 - targetX * _t13;
        double _t17 = _r3 - targetY * _t13;
        double _t21 = _t14 * _t14 + (_t15 * _t15 + (_t16 * _t16 + _t17 * _t17));
        double _t25 = Math.sinWithCos(_t5) / java.lang.Math.sqrt(_t21 * (0.25 * _t21 + _t12));
        return rotateTowards_sbfa68797_1_mulAdd(targetX, targetY, targetZ, targetW, (DoubleQuatImpl) dest, _r0, _r1, _r2, _r3, _t13, _t25, Math.cosWithSin(_t5) - _t25 * _t12);
    }

    /** Piece 2 of {@code rotateTowards}, split to fit the inline budget; reached only through it. */
    private DoubleQuat rotateTowards_sbfa68797_1_fma(double targetX, double targetY, double targetZ, double targetW, DoubleQuatImpl d, double _r0, double _r1, double _r2, double _r3, double _t13, double _t25, double _t27) {
        double _t28, _t29;
        if (_t27 > 0.0) {
            _t28 = _t27;
            _t29 = _t25 * _t13;
        } else {
            _t28 = 0.0;
            _t29 = _t13;
        }
        double _t34 = java.lang.Math.fma(_r2, _t28, targetX * _t29);
        double _t35 = java.lang.Math.fma(_r0, _t28, targetW * _t29);
        double _t36 = java.lang.Math.fma(_r1, _t28, targetZ * _t29);
        double _t37 = java.lang.Math.fma(_r3, _t28, targetY * _t29);
        double _t42 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t35, _t35, java.lang.Math.fma(_t36, _t36, java.lang.Math.fma(_t34, _t34, _t37 * _t37))));
        d.x = _t34 * _t42;
        d.y = _t37 * _t42;
        d.z = _t36 * _t42;
        d.w = _t35 * _t42;
        return d;
    }

    /** Piece 2 of {@code rotateTowards}, split to fit the inline budget; reached only through it. */
    private DoubleQuat rotateTowards_sbfa68797_1_mulAdd(double targetX, double targetY, double targetZ, double targetW, DoubleQuatImpl d, double _r0, double _r1, double _r2, double _r3, double _t13, double _t25, double _t27) {
        double _t28, _t29;
        if (_t27 > 0.0) {
            _t28 = _t27;
            _t29 = _t25 * _t13;
        } else {
            _t28 = 0.0;
            _t29 = _t13;
        }
        double _t34 = _r2 * _t28 + targetX * _t29;
        double _t35 = _r0 * _t28 + targetW * _t29;
        double _t36 = _r1 * _t28 + targetZ * _t29;
        double _t37 = _r3 * _t28 + targetY * _t29;
        double _t42 = 1.0 / java.lang.Math.sqrt(_t35 * _t35 + (_t36 * _t36 + (_t34 * _t34 + _t37 * _t37)));
        d.x = _t34 * _t42;
        d.y = _t37 * _t42;
        d.z = _t36 * _t42;
        d.w = _t35 * _t42;
        return d;
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_lh_fma(Double3R dir, Double3R up, @Mutated DoubleQuat dest) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        return lookAlong_lh_fma(dirImpl.x, dirImpl.y, dirImpl.z, upImpl.x, upImpl.y, upImpl.z, dest);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_lh_mulAdd(Double3R dir, Double3R up, @Mutated DoubleQuat dest) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        return lookAlong_lh_mulAdd(dirImpl.x, dirImpl.y, dirImpl.z, upImpl.x, upImpl.y, upImpl.z, dest);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleQuat lookAlong_lh_fma(Double3R dir, Double3R up) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        return lookAlong_lh_fma(dirImpl.x, dirImpl.y, dirImpl.z, upImpl.x, upImpl.y, upImpl.z);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleQuat lookAlong_lh_mulAdd(Double3R dir, Double3R up) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        return lookAlong_lh_mulAdd(dirImpl.x, dirImpl.y, dirImpl.z, upImpl.x, upImpl.y, upImpl.z);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_lh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, @Mutated DoubleQuat dest) {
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
        double _t35 = java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30));
        if (!(_t35 > java.lang.Math.fma(java.lang.Math.fma(_t7, _t7, _t35), 1.0097419586828951E-28, 2.2250738585072014E-308) && _t35 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, dest);
        double _t39 = 1.0 / java.lang.Math.sqrt(_t35);
        return lookAlong_lh_sd504c7d6_1_fma(dirX, dirY, dirZ, (DoubleQuatImpl) dest, _t12, _t30, _t31, _t32, _t39, this.x, this.w, this.y, this.z, -dirZ, dirZ * _t12, dirX * _t12, dirY * _t12, _t30 * _t39, _t31 * _t39);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_lh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, @Mutated DoubleQuat dest) {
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
        double _t35 = _t31 * _t31 + (_t32 * _t32 + _t30 * _t30);
        if (!(_t35 > (_t7 * _t7 + _t35) * 1.0097419586828951E-28 + 2.2250738585072014E-308 && _t35 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dest);
        double _t39 = 1.0 / java.lang.Math.sqrt(_t35);
        return lookAlong_lh_sd504c7d6_1_mulAdd(dirX, dirY, dirZ, (DoubleQuatImpl) dest, _t12, _t30, _t31, _t32, _t39, this.x, this.w, this.y, this.z, -dirZ, dirZ * _t12, dirX * _t12, dirY * _t12, _t30 * _t39, _t31 * _t39);
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_lh_sd504c7d6_1_fma(double dirX, double dirY, double dirZ, DoubleQuatImpl d, double _t12, double _t30, double _t31, double _t32, double _t39, double _r0, double _r1, double _r2, double _r3, double _t1, double _t13, double _t14, double _t15, double _t40, double _t41) {
        double _t42 = _t32 * _t39;
        double _t43 = java.lang.Math.fma(-_t30, _t39, 1.0);
        double _t58 = java.lang.Math.fma(_t14, _t42, -(_t15 * _t40));
        double _t59 = java.lang.Math.fma(_t15, _t41, -(_t13 * _t42));
        double _t70 = java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(dirZ, _t12, 1.0))));
        double _t72 = java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(_t1, _t12, 1.0))));
        double _t73 = java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, _t43)));
        double _t76 = java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t1, _t12, _t43)));
        return lookAlong_lh_sd504c7d6_2_fma(dirZ, d, _t12, _t30, _t39, _r0, _r1, _r2, _r3, _t13, _t40, java.lang.Math.fma(dirX, _t12, _t41), java.lang.Math.fma(_t31, _t39, -_t14), java.lang.Math.fma(_t13, _t40, -(_t14 * _t41)), java.lang.Math.fma(dirY, _t12, _t58), java.lang.Math.fma(dirY, _t12, -_t58), java.lang.Math.fma(_t32, _t39, _t59), java.lang.Math.fma(-_t32, _t39, _t59), _t70, _t72, _t73, 0.5 / java.lang.Math.sqrt(_t70), 0.5 / java.lang.Math.sqrt(_t72), _t76, 0.5 / java.lang.Math.sqrt(_t73), 0.5 / java.lang.Math.sqrt(_t76));
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_lh_sd504c7d6_1_mulAdd(double dirX, double dirY, double dirZ, DoubleQuatImpl d, double _t12, double _t30, double _t31, double _t32, double _t39, double _r0, double _r1, double _r2, double _r3, double _t1, double _t13, double _t14, double _t15, double _t40, double _t41) {
        double _t42 = _t32 * _t39;
        double _t43 = 1.0 - _t30 * _t39;
        double _t58 = _t14 * _t42 - _t15 * _t40;
        double _t59 = _t15 * _t41 - _t13 * _t42;
        double _t70 = _t13 * _t40 + (_t30 * _t39 + (dirZ * _t12 + 1.0) - _t14 * _t41);
        double _t72 = _t30 * _t39 + (_t14 * _t41 + (_t1 * _t12 + 1.0) - _t13 * _t40);
        double _t73 = dirZ * _t12 + (_t14 * _t41 + _t43 - _t13 * _t40);
        double _t76 = _t13 * _t40 + (_t1 * _t12 + _t43 - _t14 * _t41);
        return lookAlong_lh_sd504c7d6_2_mulAdd(dirZ, d, _t12, _t30, _t39, _r0, _r1, _r2, _r3, _t13, _t40, dirX * _t12 + _t41, _t31 * _t39 - _t14, _t13 * _t40 - _t14 * _t41, dirY * _t12 + _t58, dirY * _t12 - _t58, _t32 * _t39 + _t59, _t59 - _t32 * _t39, _t70, _t72, _t73, 0.5 / java.lang.Math.sqrt(_t70), 0.5 / java.lang.Math.sqrt(_t72), _t76, 0.5 / java.lang.Math.sqrt(_t73), 0.5 / java.lang.Math.sqrt(_t76));
    }

    /** Piece 3 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_lh_sd504c7d6_2_fma(double dirZ, DoubleQuatImpl d, double _t12, double _t30, double _t39, double _r0, double _r1, double _r2, double _r3, double _t13, double _t40, double _t44, double _t48, double _t56, double _t61, double _t63, double _t66, double _t67, double _t70, double _t72, double _t73, double _sp1, double _sp4, double _t76, double _sp3, double _sp2) {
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
        d.x = java.lang.Math.fma(_r0, _t121, _r1 * _t118) + java.lang.Math.fma(_r2, _t119, -(_r3 * _t120));
        d.y = java.lang.Math.fma(_r2, _t121, _r3 * _t118) + java.lang.Math.fma(_r1, _t120, -_r0 * _t119);
        d.z = java.lang.Math.fma(_r0, _t120, _r1 * _t119) + java.lang.Math.fma(_r3, _t121, -(_r2 * _t118));
        d.w = java.lang.Math.fma(_r1, _t121, -_r0 * _t118) - java.lang.Math.fma(_r2, _t120, _r3 * _t119);
        return d;
    }

    /** Piece 3 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_lh_sd504c7d6_2_mulAdd(double dirZ, DoubleQuatImpl d, double _t12, double _t30, double _t39, double _r0, double _r1, double _r2, double _r3, double _t13, double _t40, double _t44, double _t48, double _t56, double _t61, double _t63, double _t66, double _t67, double _t70, double _t72, double _t73, double _sp1, double _sp4, double _t76, double _sp3, double _sp2) {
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
        d.x = _r0 * _t121 + _r1 * _t118 + (_r2 * _t119 - _r3 * _t120);
        d.y = _r2 * _t121 + _r3 * _t118 + (_r1 * _t120 - _r0 * _t119);
        d.z = _r0 * _t120 + _r1 * _t119 + (_r3 * _t121 - _r2 * _t118);
        d.w = _r1 * _t121 - _r0 * _t118 - (_r2 * _t120 + _r3 * _t119);
        return d;
    }

    /**
     * Private in-place self-form body of {@code lookAlong} for {@code Handedness.LEFT_HANDED};
     * reached only through the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleQuat lookAlong_lh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        return lookAlong_lh_fma(dirX, dirY, dirZ, upX, upY, upZ, Joml.RETURN_NEW ? Joml.doubleQuat() : this);
    }

    /**
     * Private in-place self-form body of {@code lookAlong} for {@code Handedness.LEFT_HANDED};
     * reached only through the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleQuat lookAlong_lh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        return lookAlong_lh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, Joml.RETURN_NEW ? Joml.doubleQuat() : this);
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleQuat lookAlong_lh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, @Mutated DoubleQuat dest) {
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
        return lookAlong_lh_degenerate_s8cf8056b_1_fma((DoubleQuatImpl) dest, this.x, this.w, this.y, this.z, _t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(-_t24, _t18, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleQuat lookAlong_lh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, @Mutated DoubleQuat dest) {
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
        return lookAlong_lh_degenerate_s8cf8056b_1_mulAdd((DoubleQuatImpl) dest, this.x, this.w, this.y, this.z, _t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, 1.0 - _t24 * _t18, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    /** Piece 2 of {@code lookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_lh_degenerate_s8cf8056b_1_fma(DoubleQuatImpl d, double _r0, double _r1, double _r2, double _r3, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return lookAlong_lh_degenerate_s8cf8056b_2_fma(d, _r0, _r1, _r2, _r3, _t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), java.lang.Math.fma(_t54, _t28, -(_t53 * _t27)), java.lang.Math.fma(_t53, _t26, -(_t56 * _t28)), java.lang.Math.fma(_t22, _t24, _t73), java.lang.Math.fma(_t22, _t24, -_t73), java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(_t24, _t18, 1.0)))));
    }

    /** Piece 2 of {@code lookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_lh_degenerate_s8cf8056b_1_mulAdd(DoubleQuatImpl d, double _r0, double _r1, double _r2, double _r3, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return lookAlong_lh_degenerate_s8cf8056b_2_mulAdd(d, _r0, _r1, _r2, _r3, _t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t54 * _t28 - _t53 * _t27, _t53 * _t26 - _t56 * _t28, _t22 * _t24 + _t73, _t22 * _t24 - _t73, _t54 * _t28 + (_t52 * _t49 + (_t24 * _t18 + 1.0) - _t53 * _t27));
    }

    /**
     * Piece 3 of {@code lookAlong_lh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleQuat lookAlong_lh_degenerate_s8cf8056b_2_fma(DoubleQuatImpl d, double _r0, double _r1, double _r2, double _r3, double _t18, double _t24, double _t27, double _t28, double _t32, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t76, double _t77, double _t81) {
        double _t83 = java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t54, _t28, java.lang.Math.fma(_t53, _t27, _t32)));
        double _t84 = java.lang.Math.fma(_t24, _t18, java.lang.Math.fma(-_t54, _t28, java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t52, -_t49, 1.0))));
        double _t87 = java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t52, -_t49, _t32)));
        return lookAlong_lh_degenerate_s8cf8056b_3_fma(d, _r0, _r1, _r2, _r3, _t18, _t24, _t28, _t49, _t52, _t54, _t57, _t59, _t69, _t76, _t77, _t81, _t83, _t84, 0.5 / java.lang.Math.sqrt(_t81), 0.5 / java.lang.Math.sqrt(_t83), _t87, 0.5 / java.lang.Math.sqrt(_t84), 0.5 / java.lang.Math.sqrt(_t87), java.lang.Math.fma(_t52, _t50, _t72), java.lang.Math.fma(-_t52, _t50, _t72));
    }

    /**
     * Piece 3 of {@code lookAlong_lh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleQuat lookAlong_lh_degenerate_s8cf8056b_2_mulAdd(DoubleQuatImpl d, double _r0, double _r1, double _r2, double _r3, double _t18, double _t24, double _t27, double _t28, double _t32, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t76, double _t77, double _t81) {
        double _t83 = _t52 * _t49 + (_t53 * _t27 + _t32 - _t54 * _t28);
        double _t84 = _t24 * _t18 + (_t53 * _t27 + (1.0 - _t52 * _t49) - _t54 * _t28);
        double _t87 = _t54 * _t28 + (_t32 - _t52 * _t49 - _t53 * _t27);
        return lookAlong_lh_degenerate_s8cf8056b_3_mulAdd(d, _r0, _r1, _r2, _r3, _t18, _t24, _t28, _t49, _t52, _t54, _t57, _t59, _t69, _t76, _t77, _t81, _t83, _t84, 0.5 / java.lang.Math.sqrt(_t81), 0.5 / java.lang.Math.sqrt(_t83), _t87, 0.5 / java.lang.Math.sqrt(_t84), 0.5 / java.lang.Math.sqrt(_t87), _t52 * _t50 + _t72, _t72 - _t52 * _t50);
    }

    /**
     * Piece 4 of {@code lookAlong_lh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleQuat lookAlong_lh_degenerate_s8cf8056b_3_fma(DoubleQuatImpl d, double _r0, double _r1, double _r2, double _r3, double _t18, double _t24, double _t28, double _t49, double _t52, double _t54, double _t57, double _t59, double _t69, double _t76, double _t77, double _t81, double _t83, double _t84, double _sp0, double _sp3, double _t87, double _sp2, double _sp1, double _t97, double _t98) {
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
        d.x = java.lang.Math.fma(_r0, _t134, _r1 * _t131) + java.lang.Math.fma(_r2, _t132, -(_r3 * _t133));
        d.y = java.lang.Math.fma(_r2, _t134, _r3 * _t131) + java.lang.Math.fma(_r1, _t133, -_r0 * _t132);
        d.z = java.lang.Math.fma(_r0, _t133, _r1 * _t132) + java.lang.Math.fma(_r3, _t134, -(_r2 * _t131));
        d.w = java.lang.Math.fma(_r1, _t134, -_r0 * _t131) - java.lang.Math.fma(_r2, _t133, _r3 * _t132);
        return d;
    }

    /**
     * Piece 4 of {@code lookAlong_lh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleQuat lookAlong_lh_degenerate_s8cf8056b_3_mulAdd(DoubleQuatImpl d, double _r0, double _r1, double _r2, double _r3, double _t18, double _t24, double _t28, double _t49, double _t52, double _t54, double _t57, double _t59, double _t69, double _t76, double _t77, double _t81, double _t83, double _t84, double _sp0, double _sp3, double _t87, double _sp2, double _sp1, double _t97, double _t98) {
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
        d.x = _r0 * _t134 + _r1 * _t131 + (_r2 * _t132 - _r3 * _t133);
        d.y = _r2 * _t134 + _r3 * _t131 + (_r1 * _t133 - _r0 * _t132);
        d.z = _r0 * _t133 + _r1 * _t132 + (_r3 * _t134 - _r2 * _t131);
        d.w = _r1 * _t134 - _r0 * _t131 - (_r2 * _t133 + _r3 * _t132);
        return d;
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_rh_fma(Double3R dir, Double3R up, @Mutated DoubleQuat dest) {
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
        return lookAlong_rh_s183ca1c4_1_fma(dirX, dirY, dirZ, upX, upY, upZ, dest, (DoubleQuatImpl) dest, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0), _t31, _t32, _t33, java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33)));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_rh_mulAdd(Double3R dir, Double3R up, @Mutated DoubleQuat dest) {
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
        return lookAlong_rh_s183ca1c4_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dest, (DoubleQuatImpl) dest, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0, _t31, _t32, _t33, _t32 * _t32 + (_t31 * _t31 + _t33 * _t33));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleQuat lookAlong_rh_fma(Double3R dir, Double3R up) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        return lookAlong_rh_fma(dirImpl.x, dirImpl.y, dirImpl.z, upImpl.x, upImpl.y, upImpl.z);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleQuat lookAlong_rh_mulAdd(Double3R dir, Double3R up) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        return lookAlong_rh_mulAdd(dirImpl.x, dirImpl.y, dirImpl.z, upImpl.x, upImpl.y, upImpl.z);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_rh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, @Mutated DoubleQuat dest) {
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
        return lookAlong_rh_s183ca1c4_1_fma(dirX, dirY, dirZ, upX, upY, upZ, dest, (DoubleQuatImpl) dest, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0), _t31, _t32, _t33, java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33)));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_rh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, @Mutated DoubleQuat dest) {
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
        return lookAlong_rh_s183ca1c4_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dest, (DoubleQuatImpl) dest, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0, _t31, _t32, _t33, _t32 * _t32 + (_t31 * _t31 + _t33 * _t33));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_rh_s183ca1c4_1_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, DoubleQuat dest, DoubleQuatImpl d, double _t0, double _t8, double _t13, double _t14, double _t15, double _t16, double _t17, double _t31, double _t32, double _t33, double _t36) {
        if (!(_t36 > java.lang.Math.fma(java.lang.Math.fma(_t8, _t8, _t36), 1.0097419586828951E-28, 2.2250738585072014E-308) && _t36 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, dest);
        double _t40 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t41 = _t32 * _t40;
        double _t42 = _t31 * _t40;
        double _t43 = _t33 * _t40;
        double _t58 = java.lang.Math.fma(_t16, _t42, -_t14 * _t43);
        double _t59 = java.lang.Math.fma(_t15, _t43, -_t16 * _t41);
        double _t71 = java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, _t17)));
        double _t74 = java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(-_t31, _t40, _t17)));
        return lookAlong_rh_s183ca1c4_2_fma(d, _t0, _t13, _t14, _t15, _t31, _t40, _t41, _t42, java.lang.Math.fma(dirX, _t13, _t41), java.lang.Math.fma(_t32, _t40, -_t14), java.lang.Math.fma(_t14, _t41, -_t15 * _t42), java.lang.Math.fma(-dirY, _t13, _t58), -_t16 - _t58, java.lang.Math.fma(_t33, _t40, _t59), java.lang.Math.fma(-_t33, _t40, _t59), _t71, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t0, _t13, 1.0)))), 0.5 / java.lang.Math.sqrt(_t71), _t74, 0.5 / java.lang.Math.sqrt(_t74));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_rh_s183ca1c4_1_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, DoubleQuat dest, DoubleQuatImpl d, double _t0, double _t8, double _t13, double _t14, double _t15, double _t16, double _t17, double _t31, double _t32, double _t33, double _t36) {
        if (!(_t36 > (_t8 * _t8 + _t36) * 1.0097419586828951E-28 + 2.2250738585072014E-308 && _t36 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dest);
        double _t40 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t41 = _t32 * _t40;
        double _t42 = _t31 * _t40;
        double _t43 = _t33 * _t40;
        double _t58 = _t16 * _t42 - _t14 * _t43;
        double _t59 = _t15 * _t43 - _t16 * _t41;
        double _t71 = _t31 * _t40 + (_t15 * _t42 + _t17 - _t14 * _t41);
        double _t74 = _t14 * _t41 + (_t17 - _t31 * _t40 - _t15 * _t42);
        return lookAlong_rh_s183ca1c4_2_mulAdd(d, _t0, _t13, _t14, _t15, _t31, _t40, _t41, _t42, dirX * _t13 + _t41, _t32 * _t40 - _t14, _t14 * _t41 - _t15 * _t42, _t58 - dirY * _t13, -_t16 - _t58, _t33 * _t40 + _t59, _t59 - _t33 * _t40, _t71, _t14 * _t41 + (_t31 * _t40 + (_t0 * _t13 + 1.0) - _t15 * _t42), 0.5 / java.lang.Math.sqrt(_t71), _t74, 0.5 / java.lang.Math.sqrt(_t74));
    }

    /**
     * Piece 3 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleQuat lookAlong_rh_s183ca1c4_2_fma(DoubleQuatImpl d, double _t0, double _t13, double _t14, double _t15, double _t31, double _t40, double _t41, double _t42, double _t45, double _t49, double _t57, double _t63, double _t65, double _t67, double _t68, double _t71, double _t72, double _sp2, double _t74, double _sp4) {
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
        double _rd0 = this.x;
        double _rd1 = this.y;
        double _rd2 = this.z;
        d.x = java.lang.Math.fma(_rd0, _t120, this.w * _t121) + java.lang.Math.fma(_rd1, _t122, -(_rd2 * _t119));
        return lookAlong_rh_s183ca1c4_3_fma(d, _t119, _t120, _t121, _t122, _rd0, _rd1, _rd2);
    }

    /**
     * Piece 3 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleQuat lookAlong_rh_s183ca1c4_2_mulAdd(DoubleQuatImpl d, double _t0, double _t13, double _t14, double _t15, double _t31, double _t40, double _t41, double _t42, double _t45, double _t49, double _t57, double _t63, double _t65, double _t67, double _t68, double _t71, double _t72, double _sp2, double _t74, double _sp4) {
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
        double _rd0 = this.x;
        double _rd1 = this.y;
        double _rd2 = this.z;
        d.x = _rd0 * _t120 + this.w * _t121 + (_rd1 * _t122 - _rd2 * _t119);
        return lookAlong_rh_s183ca1c4_3_mulAdd(d, _t119, _t120, _t121, _t122, _rd0, _rd1, _rd2);
    }

    /**
     * Piece 4 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleQuat lookAlong_rh_s183ca1c4_3_fma(DoubleQuatImpl d, double _t119, double _t120, double _t121, double _t122, double _rd0, double _rd1, double _rd2) {
        d.y = java.lang.Math.fma(_rd1, _t120, _rd2 * _t121) + java.lang.Math.fma(this.w, _t119, -_rd0 * _t122);
        d.z = java.lang.Math.fma(_rd0, _t119, this.w * _t122) + java.lang.Math.fma(_rd2, _t120, -(_rd1 * _t121));
        d.w = java.lang.Math.fma(this.w, _t120, -_rd0 * _t121) - java.lang.Math.fma(_rd1, _t119, _rd2 * _t122);
        return d;
    }

    /**
     * Piece 4 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleQuat lookAlong_rh_s183ca1c4_3_mulAdd(DoubleQuatImpl d, double _t119, double _t120, double _t121, double _t122, double _rd0, double _rd1, double _rd2) {
        d.y = _rd1 * _t120 + _rd2 * _t121 + (this.w * _t119 - _rd0 * _t122);
        d.z = _rd0 * _t119 + this.w * _t122 + (_rd2 * _t120 - _rd1 * _t121);
        d.w = this.w * _t120 - _rd0 * _t121 - (_rd1 * _t119 + _rd2 * _t122);
        return d;
    }

    /**
     * Private in-place self-form body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED};
     * reached only through the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleQuat lookAlong_rh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        return lookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ, Joml.RETURN_NEW ? Joml.doubleQuat() : this);
    }

    /**
     * Private in-place self-form body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED};
     * reached only through the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleQuat lookAlong_rh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        return lookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, Joml.RETURN_NEW ? Joml.doubleQuat() : this);
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleQuat lookAlong_rh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, @Mutated DoubleQuat dest) {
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
        return lookAlong_rh_degenerate_sf2324b45_1_fma((DoubleQuatImpl) dest, _t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(_t18, _t24, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleQuat lookAlong_rh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, @Mutated DoubleQuat dest) {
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
        return lookAlong_rh_degenerate_sf2324b45_1_mulAdd((DoubleQuatImpl) dest, _t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, _t18 * _t24 + 1.0, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    /** Piece 2 of {@code lookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_rh_degenerate_sf2324b45_1_fma(DoubleQuatImpl d, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return lookAlong_rh_degenerate_sf2324b45_2_fma(d, _t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), java.lang.Math.fma(_t53, _t27, _t54 * -_t28), java.lang.Math.fma(_t56, _t28, _t53 * -_t26), java.lang.Math.fma(_t20, -_t24, _t73), -_t26 - _t73, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t54, _t28, _t31))), java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t54, -_t28, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t18, _t24, 1.0)))));
    }

    /** Piece 2 of {@code lookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_rh_degenerate_sf2324b45_1_mulAdd(DoubleQuatImpl d, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return lookAlong_rh_degenerate_sf2324b45_2_mulAdd(d, _t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t53 * _t27 - _t54 * _t28, _t56 * _t28 - _t53 * _t26, _t73 - _t20 * _t24, -_t26 - _t73, _t52 * _t49 + (_t54 * _t28 + _t31 - _t53 * _t27), _t53 * _t27 + (_t52 * _t49 + (1.0 - _t18 * _t24) - _t54 * _t28));
    }

    /**
     * Piece 3 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleQuat lookAlong_rh_degenerate_sf2324b45_2_fma(DoubleQuatImpl d, double _t18, double _t24, double _t27, double _t28, double _t31, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t76, double _t77, double _t81, double _t82) {
        double _t84 = java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t54, -_t28, java.lang.Math.fma(_t52, -_t49, _t31)));
        double _t88 = java.lang.Math.fma(-_t18, _t24, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(_t52, -_t49, 1.0))));
        return lookAlong_rh_degenerate_sf2324b45_3_fma(d, _t18, _t24, _t28, _t49, _t52, _t54, _t57, _t59, _t69, _t76, _t77, _t81, _t82, 0.5 / java.lang.Math.sqrt(_t81), _t84, 0.5 / java.lang.Math.sqrt(_t84), _t88, 0.5 / java.lang.Math.sqrt(_t82), 0.5 / java.lang.Math.sqrt(_t88), java.lang.Math.fma(_t52, _t50, _t72), java.lang.Math.fma(-_t52, _t50, _t72));
    }

    /**
     * Piece 3 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleQuat lookAlong_rh_degenerate_sf2324b45_2_mulAdd(DoubleQuatImpl d, double _t18, double _t24, double _t27, double _t28, double _t31, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t76, double _t77, double _t81, double _t82) {
        double _t84 = _t53 * _t27 + (_t31 - _t52 * _t49 - _t54 * _t28);
        double _t88 = _t54 * _t28 + (1.0 - _t52 * _t49) - _t53 * _t27 - _t18 * _t24;
        return lookAlong_rh_degenerate_sf2324b45_3_mulAdd(d, _t18, _t24, _t28, _t49, _t52, _t54, _t57, _t59, _t69, _t76, _t77, _t81, _t82, 0.5 / java.lang.Math.sqrt(_t81), _t84, 0.5 / java.lang.Math.sqrt(_t84), _t88, 0.5 / java.lang.Math.sqrt(_t82), 0.5 / java.lang.Math.sqrt(_t88), _t52 * _t50 + _t72, _t72 - _t52 * _t50);
    }

    /**
     * Piece 4 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleQuat lookAlong_rh_degenerate_sf2324b45_3_fma(DoubleQuatImpl d, double _t18, double _t24, double _t28, double _t49, double _t52, double _t54, double _t57, double _t59, double _t69, double _t76, double _t77, double _t81, double _t82, double _sp1, double _t84, double _sp3, double _t88, double _sp0, double _sp2, double _t97, double _t98) {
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
        double _rd0 = this.x;
        double _rd1 = this.y;
        double _rd2 = this.z;
        d.x = java.lang.Math.fma(_rd0, _t132, this.w * _t133) + java.lang.Math.fma(_rd1, _t134, -(_rd2 * _t131));
        d.y = java.lang.Math.fma(_rd1, _t132, _rd2 * _t133) + java.lang.Math.fma(this.w, _t131, -_rd0 * _t134);
        return lookAlong_rh_degenerate_sf2324b45_4_fma(d, _t131, _t132, _t133, _t134, _rd0, _rd1, _rd2);
    }

    /**
     * Piece 4 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleQuat lookAlong_rh_degenerate_sf2324b45_3_mulAdd(DoubleQuatImpl d, double _t18, double _t24, double _t28, double _t49, double _t52, double _t54, double _t57, double _t59, double _t69, double _t76, double _t77, double _t81, double _t82, double _sp1, double _t84, double _sp3, double _t88, double _sp0, double _sp2, double _t97, double _t98) {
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
        double _rd0 = this.x;
        double _rd1 = this.y;
        double _rd2 = this.z;
        d.x = _rd0 * _t132 + this.w * _t133 + (_rd1 * _t134 - _rd2 * _t131);
        d.y = _rd1 * _t132 + _rd2 * _t133 + (this.w * _t131 - _rd0 * _t134);
        d.z = _rd0 * _t131 + this.w * _t134 + (_rd2 * _t132 - _rd1 * _t133);
        d.w = this.w * _t132 - _rd0 * _t133 - (_rd1 * _t131 + _rd2 * _t134);
        return d;
    }

    /**
     * Piece 5 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleQuat lookAlong_rh_degenerate_sf2324b45_4_fma(DoubleQuatImpl d, double _t131, double _t132, double _t133, double _t134, double _rd0, double _rd1, double _rd2) {
        d.z = java.lang.Math.fma(_rd0, _t131, this.w * _t134) + java.lang.Math.fma(_rd2, _t132, -(_rd1 * _t133));
        d.w = java.lang.Math.fma(this.w, _t132, -_rd0 * _t133) - java.lang.Math.fma(_rd1, _t131, _rd2 * _t134);
        return d;
    }

    /**
     * Apply a view rotation looking along {@code dir} from the origin to this quaternion and store
     * the result in {@code dest}.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this quaternion and {@code L} is the "look
     * along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within an angle of about 32 units in the last place of 1) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included. (The raw-storage {@code *Ops}
     * kernels need a non-zero direction and up vector that are not parallel.)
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
    public DoubleQuat lookAlong(Double3R dir, Double3R up, Handedness handedness, @Mutated DoubleQuat dest) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_lh_fma(dir, up, dest) : lookAlong_lh_mulAdd(dir, up, dest); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dir, up, dest) : lookAlong_rh_mulAdd(dir, up, dest); }
        }
    }

    /**
     * Apply a view rotation looking along {@code dir} from the origin to this quaternion.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this quaternion and {@code L} is the "look
     * along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within an angle of about 32 units in the last place of 1) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included. (The raw-storage {@code *Ops}
     * kernels need a non-zero direction and up vector that are not parallel.)
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dir the direction to look along, i.e. the direction mapped to {@code -z}
     *        (right-handed) or {@code +z} (left-handed)
     * @param up the direction of "up"
     * @param handedness the handedness of the coordinate system to map into
     * @return this (a new instance when {@code Joml.RETURN_NEW} is enabled)
     */
    @Mutated public DoubleQuat lookAlong(Double3R dir, Double3R up, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_lh_fma(dir, up) : lookAlong_lh_mulAdd(dir, up); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dir, up) : lookAlong_rh_mulAdd(dir, up); }
        }
    }

    /**
     * Apply a view rotation looking along ({@code dirX}, {@code dirY}, {@code dirZ}) from the
     * origin to this quaternion and store the result in {@code dest}.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this quaternion and {@code L} is the "look
     * along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within an angle of about 32 units in the last place of 1) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included. (The raw-storage {@code *Ops}
     * kernels need a non-zero direction and up vector that are not parallel.)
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
    public DoubleQuat lookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, Handedness handedness, @Mutated DoubleQuat dest) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_lh_fma(dirX, dirY, dirZ, upX, upY, upZ, dest) : lookAlong_lh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dest); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ, dest) : lookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dest); }
        }
    }

    /**
     * Apply a view rotation looking along ({@code dirX}, {@code dirY}, {@code dirZ}) from the
     * origin to this quaternion.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this quaternion and {@code L} is the "look
     * along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within an angle of about 32 units in the last place of 1) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included. (The raw-storage {@code *Ops}
     * kernels need a non-zero direction and up vector that are not parallel.)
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
    @Mutated public DoubleQuat lookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_lh_fma(dirX, dirY, dirZ, upX, upY, upZ) : lookAlong_lh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ) : lookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ); }
        }
    }

    /**
     * Apply a view rotation looking along {@code dir} from the origin to this quaternion and store
     * the result in {@code dest}.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this quaternion and {@code L} is the "look
     * along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within an angle of about 32 units in the last place of 1) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included. (The raw-storage {@code *Ops}
     * kernels need a non-zero direction and up vector that are not parallel.)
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
    public DoubleQuat lookAlong(Double3R dir, Double3R up, @Mutated DoubleQuat dest) { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dir, up, dest) : lookAlong_rh_mulAdd(dir, up, dest); }

    /**
     * Apply a view rotation looking along {@code dir} from the origin to this quaternion.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this quaternion and {@code L} is the "look
     * along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within an angle of about 32 units in the last place of 1) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included. (The raw-storage {@code *Ops}
     * kernels need a non-zero direction and up vector that are not parallel.)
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
    @Mutated public DoubleQuat lookAlong(Double3R dir, Double3R up) { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dir, up) : lookAlong_rh_mulAdd(dir, up); }

    /**
     * Apply a view rotation looking along ({@code dirX}, {@code dirY}, {@code dirZ}) from the
     * origin to this quaternion and store the result in {@code dest}.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this quaternion and {@code L} is the "look
     * along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within an angle of about 32 units in the last place of 1) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included. (The raw-storage {@code *Ops}
     * kernels need a non-zero direction and up vector that are not parallel.)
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
    public DoubleQuat lookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, @Mutated DoubleQuat dest) { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ, dest) : lookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, dest); }

    /**
     * Apply a view rotation looking along ({@code dirX}, {@code dirY}, {@code dirZ}) from the
     * origin to this quaternion.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this quaternion and {@code L} is the "look
     * along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within an angle of about 32 units in the last place of 1) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included. (The raw-storage {@code *Ops}
     * kernels need a non-zero direction and up vector that are not parallel.)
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
    @Mutated public DoubleQuat lookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ) : lookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ); }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_lh_fma(Double3R dir, Double3R up, double epsilon, @Mutated DoubleQuat dest) {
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
        double _t21 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t30 = java.lang.Math.fma(dirZ, _t21, -dirY * _t22);
        double _t31 = java.lang.Math.fma(dirY, _t23, -(dirX * _t21));
        double _t32 = java.lang.Math.fma(dirX, _t22, -(dirZ * _t23));
        return lookAlong_lh_s7e43cb75_1_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest, (DoubleQuatImpl) dest, _t7, 1.0 / java.lang.Math.sqrt(_t6), _t30, _t31, _t32, java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30)));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_lh_mulAdd(Double3R dir, Double3R up, double epsilon, @Mutated DoubleQuat dest) {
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
        double _t21 = upY - dirY * _sp0;
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upX - dirX * _sp0;
        double _t30 = dirZ * _t21 - dirY * _t22;
        double _t31 = dirY * _t23 - dirX * _t21;
        double _t32 = dirX * _t22 - dirZ * _t23;
        return lookAlong_lh_s7e43cb75_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest, (DoubleQuatImpl) dest, _t7, 1.0 / java.lang.Math.sqrt(_t6), _t30, _t31, _t32, _t31 * _t31 + (_t32 * _t32 + _t30 * _t30));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleQuat lookAlong_lh_fma(Double3R dir, Double3R up, double epsilon) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        return lookAlong_lh_fma(dirImpl.x, dirImpl.y, dirImpl.z, upImpl.x, upImpl.y, upImpl.z, epsilon);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleQuat lookAlong_lh_mulAdd(Double3R dir, Double3R up, double epsilon) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        return lookAlong_lh_mulAdd(dirImpl.x, dirImpl.y, dirImpl.z, upImpl.x, upImpl.y, upImpl.z, epsilon);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_lh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, @Mutated DoubleQuat dest) {
        double _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest);
        double _t21 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t30 = java.lang.Math.fma(dirZ, _t21, -dirY * _t22);
        double _t31 = java.lang.Math.fma(dirY, _t23, -(dirX * _t21));
        double _t32 = java.lang.Math.fma(dirX, _t22, -(dirZ * _t23));
        return lookAlong_lh_s7e43cb75_1_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest, (DoubleQuatImpl) dest, _t7, 1.0 / java.lang.Math.sqrt(_t6), _t30, _t31, _t32, java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30)));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_lh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, @Mutated DoubleQuat dest) {
        double _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest);
        double _t21 = upY - dirY * _sp0;
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upX - dirX * _sp0;
        double _t30 = dirZ * _t21 - dirY * _t22;
        double _t31 = dirY * _t23 - dirX * _t21;
        double _t32 = dirX * _t22 - dirZ * _t23;
        return lookAlong_lh_s7e43cb75_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest, (DoubleQuatImpl) dest, _t7, 1.0 / java.lang.Math.sqrt(_t6), _t30, _t31, _t32, _t31 * _t31 + (_t32 * _t32 + _t30 * _t30));
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_lh_s7e43cb75_1_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, DoubleQuat dest, DoubleQuatImpl d, double _t7, double _t12, double _t30, double _t31, double _t32, double _t35) {
        if (!(_t35 > java.lang.Math.fma(epsilon + 5.048709793414476E-29, java.lang.Math.fma(_t7, _t7, _t35), 2.2250738585072014E-308))) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest);
        double _t39 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t1 = -dirZ;
        double _t13 = dirZ * _t12;
        double _t14 = dirX * _t12;
        double _t15 = dirY * _t12;
        double _t40 = _t30 * _t39;
        double _t41 = _t31 * _t39;
        double _t42 = _t32 * _t39;
        double _t58 = java.lang.Math.fma(_t14, _t42, -(_t15 * _t40));
        double _t59 = java.lang.Math.fma(_t15, _t41, -(_t13 * _t42));
        return lookAlong_lh_s7e43cb75_2_fma(dirZ, d, _t12, _t30, _t39, this.x, this.w, this.y, this.z, _t1, _t13, _t14, _t40, _t41, java.lang.Math.fma(-_t30, _t39, 1.0), java.lang.Math.fma(dirX, _t12, _t41), java.lang.Math.fma(_t31, _t39, -_t14), java.lang.Math.fma(_t13, _t40, -(_t14 * _t41)), java.lang.Math.fma(dirY, _t12, _t58), java.lang.Math.fma(dirY, _t12, -_t58), java.lang.Math.fma(_t32, _t39, _t59), java.lang.Math.fma(-_t32, _t39, _t59), java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(dirZ, _t12, 1.0)))), java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(_t1, _t12, 1.0)))));
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_lh_s7e43cb75_1_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, DoubleQuat dest, DoubleQuatImpl d, double _t7, double _t12, double _t30, double _t31, double _t32, double _t35) {
        if (!(_t35 > (epsilon + 5.048709793414476E-29) * (_t7 * _t7 + _t35) + 2.2250738585072014E-308)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest);
        double _t39 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t1 = -dirZ;
        double _t13 = dirZ * _t12;
        double _t14 = dirX * _t12;
        double _t15 = dirY * _t12;
        double _t40 = _t30 * _t39;
        double _t41 = _t31 * _t39;
        double _t42 = _t32 * _t39;
        double _t58 = _t14 * _t42 - _t15 * _t40;
        double _t59 = _t15 * _t41 - _t13 * _t42;
        return lookAlong_lh_s7e43cb75_2_mulAdd(dirZ, d, _t12, _t30, _t39, this.x, this.w, this.y, this.z, _t1, _t13, _t14, _t40, _t41, 1.0 - _t30 * _t39, dirX * _t12 + _t41, _t31 * _t39 - _t14, _t13 * _t40 - _t14 * _t41, dirY * _t12 + _t58, dirY * _t12 - _t58, _t32 * _t39 + _t59, _t59 - _t32 * _t39, _t13 * _t40 + (_t30 * _t39 + (dirZ * _t12 + 1.0) - _t14 * _t41), _t30 * _t39 + (_t14 * _t41 + (_t1 * _t12 + 1.0) - _t13 * _t40));
    }

    /** Piece 3 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_lh_s7e43cb75_2_fma(double dirZ, DoubleQuatImpl d, double _t12, double _t30, double _t39, double _r0, double _r1, double _r2, double _r3, double _t1, double _t13, double _t14, double _t40, double _t41, double _t43, double _t44, double _t48, double _t56, double _t61, double _t63, double _t66, double _t67, double _t70, double _t72) {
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
        return lookAlong_lh_s7e43cb75_3_fma(d, _r0, _r1, _r2, _r3, _t118, _t119, _t120, _t121);
    }

    /** Piece 3 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_lh_s7e43cb75_2_mulAdd(double dirZ, DoubleQuatImpl d, double _t12, double _t30, double _t39, double _r0, double _r1, double _r2, double _r3, double _t1, double _t13, double _t14, double _t40, double _t41, double _t43, double _t44, double _t48, double _t56, double _t61, double _t63, double _t66, double _t67, double _t70, double _t72) {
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
        return lookAlong_lh_s7e43cb75_3_mulAdd(d, _r0, _r1, _r2, _r3, _t118, _t119, _t120, _t121);
    }

    /** Piece 4 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_lh_s7e43cb75_3_fma(DoubleQuatImpl d, double _r0, double _r1, double _r2, double _r3, double _t118, double _t119, double _t120, double _t121) {
        d.x = java.lang.Math.fma(_r0, _t121, _r1 * _t118) + java.lang.Math.fma(_r2, _t119, -(_r3 * _t120));
        d.y = java.lang.Math.fma(_r2, _t121, _r3 * _t118) + java.lang.Math.fma(_r1, _t120, -_r0 * _t119);
        d.z = java.lang.Math.fma(_r0, _t120, _r1 * _t119) + java.lang.Math.fma(_r3, _t121, -(_r2 * _t118));
        d.w = java.lang.Math.fma(_r1, _t121, -_r0 * _t118) - java.lang.Math.fma(_r2, _t120, _r3 * _t119);
        return d;
    }

    /** Piece 4 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_lh_s7e43cb75_3_mulAdd(DoubleQuatImpl d, double _r0, double _r1, double _r2, double _r3, double _t118, double _t119, double _t120, double _t121) {
        d.x = _r0 * _t121 + _r1 * _t118 + (_r2 * _t119 - _r3 * _t120);
        d.y = _r2 * _t121 + _r3 * _t118 + (_r1 * _t120 - _r0 * _t119);
        d.z = _r0 * _t120 + _r1 * _t119 + (_r3 * _t121 - _r2 * _t118);
        d.w = _r1 * _t121 - _r0 * _t118 - (_r2 * _t120 + _r3 * _t119);
        return d;
    }

    /**
     * Private in-place self-form body of {@code lookAlong} for {@code Handedness.LEFT_HANDED};
     * reached only through the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleQuat lookAlong_lh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        return lookAlong_lh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, Joml.RETURN_NEW ? Joml.doubleQuat() : this);
    }

    /**
     * Private in-place self-form body of {@code lookAlong} for {@code Handedness.LEFT_HANDED};
     * reached only through the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleQuat lookAlong_lh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        return lookAlong_lh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, Joml.RETURN_NEW ? Joml.doubleQuat() : this);
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleQuat lookAlong_lh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, @Mutated DoubleQuat dest) {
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
        return lookAlong_lh_degenerate_s84179920_1_fma(epsilon, (DoubleQuatImpl) dest, this.x, this.w, this.y, this.z, _t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(-_t24, _t18, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleQuat lookAlong_lh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, @Mutated DoubleQuat dest) {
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
        return lookAlong_lh_degenerate_s84179920_1_mulAdd(epsilon, (DoubleQuatImpl) dest, this.x, this.w, this.y, this.z, _t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, 1.0 - _t24 * _t18, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    /** Piece 2 of {@code lookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_lh_degenerate_s84179920_1_fma(double epsilon, DoubleQuatImpl d, double _r0, double _r1, double _r2, double _r3, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return lookAlong_lh_degenerate_s8cf8056b_2_fma(d, _r0, _r1, _r2, _r3, _t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), java.lang.Math.fma(_t54, _t28, -(_t53 * _t27)), java.lang.Math.fma(_t53, _t26, -(_t56 * _t28)), java.lang.Math.fma(_t22, _t24, _t73), java.lang.Math.fma(_t22, _t24, -_t73), java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(_t24, _t18, 1.0)))));
    }

    /** Piece 2 of {@code lookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_lh_degenerate_s84179920_1_mulAdd(double epsilon, DoubleQuatImpl d, double _r0, double _r1, double _r2, double _r3, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return lookAlong_lh_degenerate_s8cf8056b_2_mulAdd(d, _r0, _r1, _r2, _r3, _t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t54 * _t28 - _t53 * _t27, _t53 * _t26 - _t56 * _t28, _t22 * _t24 + _t73, _t22 * _t24 - _t73, _t54 * _t28 + (_t52 * _t49 + (_t24 * _t18 + 1.0) - _t53 * _t27));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_rh_fma(Double3R dir, Double3R up, double epsilon, @Mutated DoubleQuat dest) {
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
        return lookAlong_rh_scccad9f_1_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest, (DoubleQuatImpl) dest, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0), _t31, _t32, _t33, java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33)));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_rh_mulAdd(Double3R dir, Double3R up, double epsilon, @Mutated DoubleQuat dest) {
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
        return lookAlong_rh_scccad9f_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest, (DoubleQuatImpl) dest, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0, _t31, _t32, _t33, _t32 * _t32 + (_t31 * _t31 + _t33 * _t33));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleQuat lookAlong_rh_fma(Double3R dir, Double3R up, double epsilon) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        return lookAlong_rh_fma(dirImpl.x, dirImpl.y, dirImpl.z, upImpl.x, upImpl.y, upImpl.z, epsilon);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleQuat lookAlong_rh_mulAdd(Double3R dir, Double3R up, double epsilon) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        return lookAlong_rh_mulAdd(dirImpl.x, dirImpl.y, dirImpl.z, upImpl.x, upImpl.y, upImpl.z, epsilon);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_rh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, @Mutated DoubleQuat dest) {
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
        return lookAlong_rh_scccad9f_1_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest, (DoubleQuatImpl) dest, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0), _t31, _t32, _t33, java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33)));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_rh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, @Mutated DoubleQuat dest) {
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
        return lookAlong_rh_scccad9f_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest, (DoubleQuatImpl) dest, -dirZ, _t8, _t13, dirX * _t13, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0, _t31, _t32, _t33, _t32 * _t32 + (_t31 * _t31 + _t33 * _t33));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_rh_scccad9f_1_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, DoubleQuat dest, DoubleQuatImpl d, double _t0, double _t8, double _t13, double _t14, double _t15, double _t16, double _t17, double _t31, double _t32, double _t33, double _t36) {
        if (!(_t36 > java.lang.Math.fma(epsilon + 5.048709793414476E-29, java.lang.Math.fma(_t8, _t8, _t36), 2.2250738585072014E-308))) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest);
        double _t40 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t41 = _t32 * _t40;
        double _t42 = _t31 * _t40;
        double _t43 = _t33 * _t40;
        double _t58 = java.lang.Math.fma(_t16, _t42, -_t14 * _t43);
        double _t59 = java.lang.Math.fma(_t15, _t43, -_t16 * _t41);
        double _t71 = java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, _t17)));
        double _t74 = java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(-_t31, _t40, _t17)));
        return lookAlong_rh_s183ca1c4_2_fma(d, _t0, _t13, _t14, _t15, _t31, _t40, _t41, _t42, java.lang.Math.fma(dirX, _t13, _t41), java.lang.Math.fma(_t32, _t40, -_t14), java.lang.Math.fma(_t14, _t41, -_t15 * _t42), java.lang.Math.fma(-dirY, _t13, _t58), -_t16 - _t58, java.lang.Math.fma(_t33, _t40, _t59), java.lang.Math.fma(-_t33, _t40, _t59), _t71, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t0, _t13, 1.0)))), 0.5 / java.lang.Math.sqrt(_t71), _t74, 0.5 / java.lang.Math.sqrt(_t74));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_rh_scccad9f_1_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, DoubleQuat dest, DoubleQuatImpl d, double _t0, double _t8, double _t13, double _t14, double _t15, double _t16, double _t17, double _t31, double _t32, double _t33, double _t36) {
        if (!(_t36 > (epsilon + 5.048709793414476E-29) * (_t8 * _t8 + _t36) + 2.2250738585072014E-308)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest);
        double _t40 = 1.0 / java.lang.Math.sqrt(_t36);
        double _t41 = _t32 * _t40;
        double _t42 = _t31 * _t40;
        double _t43 = _t33 * _t40;
        double _t58 = _t16 * _t42 - _t14 * _t43;
        double _t59 = _t15 * _t43 - _t16 * _t41;
        double _t71 = _t31 * _t40 + (_t15 * _t42 + _t17 - _t14 * _t41);
        double _t74 = _t14 * _t41 + (_t17 - _t31 * _t40 - _t15 * _t42);
        return lookAlong_rh_s183ca1c4_2_mulAdd(d, _t0, _t13, _t14, _t15, _t31, _t40, _t41, _t42, dirX * _t13 + _t41, _t32 * _t40 - _t14, _t14 * _t41 - _t15 * _t42, _t58 - dirY * _t13, -_t16 - _t58, _t33 * _t40 + _t59, _t59 - _t33 * _t40, _t71, _t14 * _t41 + (_t31 * _t40 + (_t0 * _t13 + 1.0) - _t15 * _t42), 0.5 / java.lang.Math.sqrt(_t71), _t74, 0.5 / java.lang.Math.sqrt(_t74));
    }

    /**
     * Private in-place self-form body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED};
     * reached only through the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleQuat lookAlong_rh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        return lookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, Joml.RETURN_NEW ? Joml.doubleQuat() : this);
    }

    /**
     * Private in-place self-form body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED};
     * reached only through the public {@code lookAlong} dispatcher.
     */
    @Mutated private DoubleQuat lookAlong_rh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        return lookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, Joml.RETURN_NEW ? Joml.doubleQuat() : this);
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleQuat lookAlong_rh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, @Mutated DoubleQuat dest) {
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
        return lookAlong_rh_degenerate_sdc8a7b3e_1_fma(epsilon, (DoubleQuatImpl) dest, _t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(_t18, _t24, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleQuat lookAlong_rh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, @Mutated DoubleQuat dest) {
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
        return lookAlong_rh_degenerate_sdc8a7b3e_1_mulAdd(epsilon, (DoubleQuatImpl) dest, _t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, _t18 * _t24 + 1.0, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    /** Piece 2 of {@code lookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_rh_degenerate_sdc8a7b3e_1_fma(double epsilon, DoubleQuatImpl d, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return lookAlong_rh_degenerate_sf2324b45_2_fma(d, _t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), java.lang.Math.fma(_t53, _t27, _t54 * -_t28), java.lang.Math.fma(_t56, _t28, _t53 * -_t26), java.lang.Math.fma(_t20, -_t24, _t73), -_t26 - _t73, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t54, _t28, _t31))), java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t54, -_t28, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t18, _t24, 1.0)))));
    }

    /** Piece 2 of {@code lookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_rh_degenerate_sdc8a7b3e_1_mulAdd(double epsilon, DoubleQuatImpl d, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return lookAlong_rh_degenerate_sf2324b45_2_mulAdd(d, _t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t53 * _t27 - _t54 * _t28, _t56 * _t28 - _t53 * _t26, _t73 - _t20 * _t24, -_t26 - _t73, _t52 * _t49 + (_t54 * _t28 + _t31 - _t53 * _t27), _t53 * _t27 + (_t52 * _t49 + (1.0 - _t18 * _t24) - _t54 * _t28));
    }

    /**
     * Apply a view rotation looking along {@code dir} from the origin to this quaternion and store
     * the result in {@code dest}.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this quaternion and {@code L} is the "look
     * along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within the angle whose squared sine is {@code epsilon}) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included. (The raw-storage {@code *Ops}
     * kernels need a non-zero direction and up vector that are not parallel.)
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
    public DoubleQuat lookAlong(Double3R dir, Double3R up, double epsilon, Handedness handedness, @Mutated DoubleQuat dest) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_lh_fma(dir, up, epsilon, dest) : lookAlong_lh_mulAdd(dir, up, epsilon, dest); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dir, up, epsilon, dest) : lookAlong_rh_mulAdd(dir, up, epsilon, dest); }
        }
    }

    /**
     * Apply a view rotation looking along {@code dir} from the origin to this quaternion.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this quaternion and {@code L} is the "look
     * along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within the angle whose squared sine is {@code epsilon}) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included. (The raw-storage {@code *Ops}
     * kernels need a non-zero direction and up vector that are not parallel.)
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
    @Mutated public DoubleQuat lookAlong(Double3R dir, Double3R up, double epsilon, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_lh_fma(dir, up, epsilon) : lookAlong_lh_mulAdd(dir, up, epsilon); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dir, up, epsilon) : lookAlong_rh_mulAdd(dir, up, epsilon); }
        }
    }

    /**
     * Apply a view rotation looking along ({@code dirX}, {@code dirY}, {@code dirZ}) from the
     * origin to this quaternion and store the result in {@code dest}.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this quaternion and {@code L} is the "look
     * along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within the angle whose squared sine is {@code epsilon}) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included. (The raw-storage {@code *Ops}
     * kernels need a non-zero direction and up vector that are not parallel.)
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
    public DoubleQuat lookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, Handedness handedness, @Mutated DoubleQuat dest) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_lh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest) : lookAlong_lh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest) : lookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest); }
        }
    }

    /**
     * Apply a view rotation looking along ({@code dirX}, {@code dirY}, {@code dirZ}) from the
     * origin to this quaternion.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this quaternion and {@code L} is the "look
     * along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within the angle whose squared sine is {@code epsilon}) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included. (The raw-storage {@code *Ops}
     * kernels need a non-zero direction and up vector that are not parallel.)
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
    @Mutated public DoubleQuat lookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_lh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon) : lookAlong_lh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon) : lookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon); }
        }
    }

    /**
     * Apply a view rotation looking along {@code dir} from the origin to this quaternion and store
     * the result in {@code dest}.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this quaternion and {@code L} is the "look
     * along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within the angle whose squared sine is {@code epsilon}) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included. (The raw-storage {@code *Ops}
     * kernels need a non-zero direction and up vector that are not parallel.)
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
    public DoubleQuat lookAlong(Double3R dir, Double3R up, double epsilon, @Mutated DoubleQuat dest) { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dir, up, epsilon, dest) : lookAlong_rh_mulAdd(dir, up, epsilon, dest); }

    /**
     * Apply a view rotation looking along {@code dir} from the origin to this quaternion.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this quaternion and {@code L} is the "look
     * along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within the angle whose squared sine is {@code epsilon}) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included. (The raw-storage {@code *Ops}
     * kernels need a non-zero direction and up vector that are not parallel.)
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
    @Mutated public DoubleQuat lookAlong(Double3R dir, Double3R up, double epsilon) { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dir, up, epsilon) : lookAlong_rh_mulAdd(dir, up, epsilon); }

    /**
     * Apply a view rotation looking along ({@code dirX}, {@code dirY}, {@code dirZ}) from the
     * origin to this quaternion and store the result in {@code dest}.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this quaternion and {@code L} is the "look
     * along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within the angle whose squared sine is {@code epsilon}) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included. (The raw-storage {@code *Ops}
     * kernels need a non-zero direction and up vector that are not parallel.)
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
    public DoubleQuat lookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, @Mutated DoubleQuat dest) { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest) : lookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon, dest); }

    /**
     * Apply a view rotation looking along ({@code dirX}, {@code dirY}, {@code dirZ}) from the
     * origin to this quaternion.
     * <p>
     * The result is {@code Q * L}, where {@code Q} is this quaternion and {@code L} is the "look
     * along". In {@code Q * L * v}, {@code L} acts first.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within the angle whose squared sine is {@code epsilon}) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included. (The raw-storage {@code *Ops}
     * kernels need a non-zero direction and up vector that are not parallel.)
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
    @Mutated public DoubleQuat lookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon) : lookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon); }

    /**
     * Set this quaternion to a rotation of {@code angle} radians about the axis {@code axis}.
     * <p>
     * Valid input: {@code axis} must have unit length.
     *
     * @param angle the angle in radians
     * @param axis the rotation axis
     * @return this
     */
    @Mutated public DoubleQuat makeRotationAxis(double angle, Double3R axis) {
        Double3Impl axisImpl = (Double3Impl) axis;
        double axisX = axisImpl.x;
        double axisY = axisImpl.y;
        double axisZ = axisImpl.z;
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return makeRotationX(axisX * angle);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return makeRotationY(axisY * angle);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return makeRotationZ(axisZ * angle);
        double _t0 = 0.5 * angle;
        double _t1 = Math.sinWithCos(_t0);
        this.x = axisX * _t1;
        this.y = axisY * _t1;
        this.z = axisZ * _t1;
        this.w = Math.cosWithSin(_t0);
        return this;
    }

    /**
     * Set this quaternion to a rotation of {@code angle} radians about the axis ({@code axisX},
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
    @Mutated public DoubleQuat makeRotationAxis(double angle, double axisX, double axisY, double axisZ) {
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return makeRotationX(axisX * angle);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return makeRotationY(axisY * angle);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return makeRotationZ(axisZ * angle);
        double _t0 = 0.5 * angle;
        double _t1 = Math.sinWithCos(_t0);
        this.x = axisX * _t1;
        this.y = axisY * _t1;
        this.z = axisZ * _t1;
        this.w = Math.cosWithSin(_t0);
        return this;
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleQuat makeRotationLookAlong_lh_fma(Double3R dir, Double3R up) {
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
        return makeRotationLookAlong_lh_s5c9915aa_1_fma(dirX, dirY, dirZ, this, 1.0 / java.lang.Math.sqrt(_t6), _t30, _t31, _t32, 1.0 / java.lang.Math.sqrt(_t35));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleQuat makeRotationLookAlong_lh_mulAdd(Double3R dir, Double3R up) {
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
        return makeRotationLookAlong_lh_s5c9915aa_1_mulAdd(dirX, dirY, dirZ, this, 1.0 / java.lang.Math.sqrt(_t6), _t30, _t31, _t32, 1.0 / java.lang.Math.sqrt(_t35));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleQuat makeRotationLookAlong_lh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        return makeRotationLookAlong_lh_s5c9915aa_1_fma(dirX, dirY, dirZ, this, 1.0 / java.lang.Math.sqrt(_t6), _t30, _t31, _t32, 1.0 / java.lang.Math.sqrt(_t35));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleQuat makeRotationLookAlong_lh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        return makeRotationLookAlong_lh_s5c9915aa_1_mulAdd(dirX, dirY, dirZ, this, 1.0 / java.lang.Math.sqrt(_t6), _t30, _t31, _t32, 1.0 / java.lang.Math.sqrt(_t35));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat makeRotationLookAlong_lh_s5c9915aa_1_fma(double dirX, double dirY, double dirZ, DoubleQuatImpl d, double _t12, double _t30, double _t31, double _t32, double _t39) {
        double _t1 = -dirZ;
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
        return makeRotationLookAlong_lh_s5c9915aa_2_fma(d, _t12, _t1, _t13, _t14, _t40, _t41, _t43, java.lang.Math.fma(dirX, _t12, _t41), java.lang.Math.fma(_t31, _t39, -_t14), _t56, java.lang.Math.fma(dirY, _t12, _t57), java.lang.Math.fma(dirY, _t12, -_t57), Math.max(_t56, _t13), java.lang.Math.fma(_t32, _t39, _t59), java.lang.Math.fma(-_t32, _t39, _t59), java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(_t30, _t39, _t56)), _t70, 0.5 / java.lang.Math.sqrt(_t70), java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(_t1, _t12, 1.0)))), java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, _t43))));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat makeRotationLookAlong_lh_s5c9915aa_1_mulAdd(double dirX, double dirY, double dirZ, DoubleQuatImpl d, double _t12, double _t30, double _t31, double _t32, double _t39) {
        double _t1 = -dirZ;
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
        return makeRotationLookAlong_lh_s5c9915aa_2_mulAdd(d, _t12, _t1, _t13, _t14, _t40, _t41, _t43, dirX * _t12 + _t41, _t31 * _t39 - _t14, _t56, dirY * _t12 + _t57, dirY * _t12 - _t57, Math.max(_t56, _t13), _t32 * _t39 + _t59, _t59 - _t32 * _t39, dirZ * _t12 + (_t30 * _t39 + _t56), _t70, 0.5 / java.lang.Math.sqrt(_t70), _t30 * _t39 + (_t14 * _t41 + (_t1 * _t12 + 1.0) - _t13 * _t40), dirZ * _t12 + (_t14 * _t41 + _t43 - _t13 * _t40));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private DoubleQuat makeRotationLookAlong_lh_s5c9915aa_2_fma(DoubleQuatImpl d, double _t12, double _t1, double _t13, double _t14, double _t40, double _t41, double _t43, double _t44, double _t49, double _t56, double _t61, double _t62, double _t63, double _t66, double _t67, double _t69, double _t70, double _sp1, double _t72, double _t73) {
        double _t74 = java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t1, _t12, _t43)));
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t73);
        double _sp4 = 0.5 / java.lang.Math.sqrt(_t72);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t74);
        d.x = _t69 > 0.0 ? _sp1 * _t62 : _t40 > _t63 ? 0.5 * java.lang.Math.sqrt(_t72) : _t56 > _t13 ? _sp2 * _t66 : _sp3 * _t44;
        d.y = _t69 > 0.0 ? _sp1 * _t49 : _t40 > _t63 ? _sp4 * _t66 : _t56 > _t13 ? 0.5 * java.lang.Math.sqrt(_t74) : _sp3 * _t61;
        d.z = _t69 > 0.0 ? _sp1 * _t67 : _t40 > _t63 ? _sp4 * _t44 : _t56 > _t13 ? _sp2 * _t61 : 0.5 * java.lang.Math.sqrt(_t73);
        d.w = _t69 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t70) : _t40 > _t63 ? _sp4 * _t62 : _t56 > _t13 ? _sp2 * _t49 : _sp3 * _t67;
        return d;
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private DoubleQuat makeRotationLookAlong_lh_s5c9915aa_2_mulAdd(DoubleQuatImpl d, double _t12, double _t1, double _t13, double _t14, double _t40, double _t41, double _t43, double _t44, double _t49, double _t56, double _t61, double _t62, double _t63, double _t66, double _t67, double _t69, double _t70, double _sp1, double _t72, double _t73) {
        double _t74 = _t13 * _t40 + (_t1 * _t12 + _t43 - _t14 * _t41);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t73);
        double _sp4 = 0.5 / java.lang.Math.sqrt(_t72);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t74);
        d.x = _t69 > 0.0 ? _sp1 * _t62 : _t40 > _t63 ? 0.5 * java.lang.Math.sqrt(_t72) : _t56 > _t13 ? _sp2 * _t66 : _sp3 * _t44;
        d.y = _t69 > 0.0 ? _sp1 * _t49 : _t40 > _t63 ? _sp4 * _t66 : _t56 > _t13 ? 0.5 * java.lang.Math.sqrt(_t74) : _sp3 * _t61;
        d.z = _t69 > 0.0 ? _sp1 * _t67 : _t40 > _t63 ? _sp4 * _t44 : _t56 > _t13 ? _sp2 * _t61 : 0.5 * java.lang.Math.sqrt(_t73);
        d.w = _t69 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t70) : _t40 > _t63 ? _sp4 * _t62 : _t56 > _t13 ? _sp2 * _t49 : _sp3 * _t67;
        return d;
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    @Mutated private DoubleQuat makeRotationLookAlong_lh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
    @Mutated private DoubleQuat makeRotationLookAlong_lh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
    private DoubleQuat makeRotationLookAlong_lh_degenerate_s4577925b_1_fma(DoubleQuatImpl d, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
    private DoubleQuat makeRotationLookAlong_lh_degenerate_s4577925b_1_mulAdd(DoubleQuatImpl d, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
    private DoubleQuat makeRotationLookAlong_lh_degenerate_s4577925b_2_fma(DoubleQuatImpl d, double _t18, double _t24, double _t27, double _t28, double _t32, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t74, double _t76, double _t77, double _t80) {
        double _t81 = java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(_t24, _t18, 1.0))));
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t81);
        double _t83 = java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t54, _t28, java.lang.Math.fma(_t53, _t27, _t32)));
        double _t84 = java.lang.Math.fma(_t24, _t18, java.lang.Math.fma(-_t54, _t28, java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t52, -_t49, 1.0))));
        double _t85 = java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t52, -_t49, _t32)));
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t84);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t85);
        double _t89 = java.lang.Math.fma(_t52, _t50, _t72);
        d.x = _t80 > 0.0 ? _sp0 * _t77 : _t54 > _t74 ? 0.5 * java.lang.Math.sqrt(_t83) : _t69 > _t28 ? _sp1 * _t89 : _sp2 * _t57;
        return makeRotationLookAlong_lh_degenerate_s4577925b_3(d, _t28, _t54, _t57, _t59, _t69, _t74, _t76, _t77, _t80, _t81, _sp0, _t84, _t85, _sp2, 0.5 / java.lang.Math.sqrt(_t83), _sp1, _t89, java.lang.Math.fma(-_t52, _t50, _t72));
    }

    /** Piece 3 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleQuat makeRotationLookAlong_lh_degenerate_s4577925b_2_mulAdd(DoubleQuatImpl d, double _t18, double _t24, double _t27, double _t28, double _t32, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t74, double _t76, double _t77, double _t80) {
        double _t81 = _t54 * _t28 + (_t52 * _t49 + (_t24 * _t18 + 1.0) - _t53 * _t27);
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t81);
        double _t83 = _t52 * _t49 + (_t53 * _t27 + _t32 - _t54 * _t28);
        double _t84 = _t24 * _t18 + (_t53 * _t27 + (1.0 - _t52 * _t49) - _t54 * _t28);
        double _t85 = _t54 * _t28 + (_t32 - _t52 * _t49 - _t53 * _t27);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t84);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t85);
        double _t89 = _t52 * _t50 + _t72;
        d.x = _t80 > 0.0 ? _sp0 * _t77 : _t54 > _t74 ? 0.5 * java.lang.Math.sqrt(_t83) : _t69 > _t28 ? _sp1 * _t89 : _sp2 * _t57;
        return makeRotationLookAlong_lh_degenerate_s4577925b_3(d, _t28, _t54, _t57, _t59, _t69, _t74, _t76, _t77, _t80, _t81, _sp0, _t84, _t85, _sp2, 0.5 / java.lang.Math.sqrt(_t83), _sp1, _t89, _t72 - _t52 * _t50);
    }

    /** Piece 4 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleQuat makeRotationLookAlong_lh_degenerate_s4577925b_3(DoubleQuatImpl d, double _t28, double _t54, double _t57, double _t59, double _t69, double _t74, double _t76, double _t77, double _t80, double _t81, double _sp0, double _t84, double _t85, double _sp2, double _sp3, double _sp1, double _t89, double _t90) {
        d.y = _t80 > 0.0 ? _sp0 * _t59 : _t54 > _t74 ? _sp3 * _t89 : _t69 > _t28 ? 0.5 * java.lang.Math.sqrt(_t85) : _sp2 * _t76;
        d.z = _t80 > 0.0 ? _sp0 * _t90 : _t54 > _t74 ? _sp3 * _t57 : _t69 > _t28 ? _sp1 * _t76 : 0.5 * java.lang.Math.sqrt(_t84);
        d.w = _t80 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t81) : _t54 > _t74 ? _sp3 * _t77 : _t69 > _t28 ? _sp1 * _t59 : _sp2 * _t90;
        return d;
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleQuat makeRotationLookAlong_rh_fma(Double3R dir, Double3R up) {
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
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t31 = java.lang.Math.fma(dirY, _t22, -(dirZ * _t23));
        double _t32 = java.lang.Math.fma(dirX, _t23, -(dirY * _t24));
        double _t33 = java.lang.Math.fma(dirZ, _t24, -dirX * _t22);
        double _t36 = java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33));
        if (!(_t36 > java.lang.Math.fma(java.lang.Math.fma(_t8, _t8, _t36), 1.0097419586828951E-28, 2.2250738585072014E-308) && _t36 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_rh_sf0b2d43c_1_fma(dirX, dirY, dirZ, this, 1.0 / java.lang.Math.sqrt(_t7), _t31, _t32, _t33, 1.0 / java.lang.Math.sqrt(_t36), -dirZ);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleQuat makeRotationLookAlong_rh_mulAdd(Double3R dir, Double3R up) {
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
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upY - dirY * _sp0;
        double _t24 = upX - dirX * _sp0;
        double _t31 = dirY * _t22 - dirZ * _t23;
        double _t32 = dirX * _t23 - dirY * _t24;
        double _t33 = dirZ * _t24 - dirX * _t22;
        double _t36 = _t32 * _t32 + (_t31 * _t31 + _t33 * _t33);
        if (!(_t36 > (_t8 * _t8 + _t36) * 1.0097419586828951E-28 + 2.2250738585072014E-308 && _t36 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_rh_sf0b2d43c_1_mulAdd(dirX, dirY, dirZ, this, 1.0 / java.lang.Math.sqrt(_t7), _t31, _t32, _t33, 1.0 / java.lang.Math.sqrt(_t36), -dirZ);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleQuat makeRotationLookAlong_rh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t31 = java.lang.Math.fma(dirY, _t22, -(dirZ * _t23));
        double _t32 = java.lang.Math.fma(dirX, _t23, -(dirY * _t24));
        double _t33 = java.lang.Math.fma(dirZ, _t24, -dirX * _t22);
        double _t36 = java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33));
        if (!(_t36 > java.lang.Math.fma(java.lang.Math.fma(_t8, _t8, _t36), 1.0097419586828951E-28, 2.2250738585072014E-308) && _t36 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_rh_sf0b2d43c_1_fma(dirX, dirY, dirZ, this, 1.0 / java.lang.Math.sqrt(_t7), _t31, _t32, _t33, 1.0 / java.lang.Math.sqrt(_t36), -dirZ);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleQuat makeRotationLookAlong_rh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upY - dirY * _sp0;
        double _t24 = upX - dirX * _sp0;
        double _t31 = dirY * _t22 - dirZ * _t23;
        double _t32 = dirX * _t23 - dirY * _t24;
        double _t33 = dirZ * _t24 - dirX * _t22;
        double _t36 = _t32 * _t32 + (_t31 * _t31 + _t33 * _t33);
        if (!(_t36 > (_t8 * _t8 + _t36) * 1.0097419586828951E-28 + 2.2250738585072014E-308 && _t36 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_rh_sf0b2d43c_1_mulAdd(dirX, dirY, dirZ, this, 1.0 / java.lang.Math.sqrt(_t7), _t31, _t32, _t33, 1.0 / java.lang.Math.sqrt(_t36), -dirZ);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat makeRotationLookAlong_rh_sf0b2d43c_1_fma(double dirX, double dirY, double dirZ, DoubleQuatImpl d, double _t13, double _t31, double _t32, double _t33, double _t40, double _t0) {
        double _t14 = dirX * _t13;
        double _t15 = dirZ * _t13;
        double _t16 = dirY * _t13;
        double _t17 = java.lang.Math.fma(dirZ, _t13, 1.0);
        double _t41 = _t32 * _t40;
        double _t42 = _t31 * _t40;
        double _t43 = _t33 * _t40;
        double _t57 = java.lang.Math.fma(_t14, _t41, -_t15 * _t42);
        double _t58 = java.lang.Math.fma(_t16, _t42, -_t14 * _t43);
        double _t59 = java.lang.Math.fma(_t15, _t43, -_t16 * _t41);
        double _t71 = java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, _t17)));
        double _t72 = java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t0, _t13, 1.0))));
        return makeRotationLookAlong_rh_sf0b2d43c_2_fma(d, _t13, _t31, _t40, _t0, _t14, _t15, _t41, _t42, java.lang.Math.fma(dirX, _t13, _t41), java.lang.Math.fma(_t32, _t40, -_t14), _t57, java.lang.Math.fma(-dirY, _t13, _t58), -_t16 - _t58, Math.max(_t57, -_t15), java.lang.Math.fma(_t33, _t40, _t59), java.lang.Math.fma(-_t33, _t40, _t59), java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t31, _t40, _t57)), _t71, _t72, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(-_t31, _t40, _t17))), 0.5 / java.lang.Math.sqrt(_t71), 0.5 / java.lang.Math.sqrt(_t72));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat makeRotationLookAlong_rh_sf0b2d43c_1_mulAdd(double dirX, double dirY, double dirZ, DoubleQuatImpl d, double _t13, double _t31, double _t32, double _t33, double _t40, double _t0) {
        double _t14 = dirX * _t13;
        double _t15 = dirZ * _t13;
        double _t16 = dirY * _t13;
        double _t17 = dirZ * _t13 + 1.0;
        double _t41 = _t32 * _t40;
        double _t42 = _t31 * _t40;
        double _t43 = _t33 * _t40;
        double _t57 = _t14 * _t41 - _t15 * _t42;
        double _t58 = _t16 * _t42 - _t14 * _t43;
        double _t59 = _t15 * _t43 - _t16 * _t41;
        double _t71 = _t31 * _t40 + (_t15 * _t42 + _t17 - _t14 * _t41);
        double _t72 = _t14 * _t41 + (_t31 * _t40 + (_t0 * _t13 + 1.0) - _t15 * _t42);
        return makeRotationLookAlong_rh_sf0b2d43c_2_mulAdd(d, _t13, _t31, _t40, _t0, _t14, _t15, _t41, _t42, dirX * _t13 + _t41, _t32 * _t40 - _t14, _t57, _t58 - dirY * _t13, -_t16 - _t58, Math.max(_t57, -_t15), _t33 * _t40 + _t59, _t59 - _t33 * _t40, _t0 * _t13 + (_t31 * _t40 + _t57), _t71, _t72, _t14 * _t41 + (_t17 - _t31 * _t40 - _t15 * _t42), 0.5 / java.lang.Math.sqrt(_t71), 0.5 / java.lang.Math.sqrt(_t72));
    }

    /** Piece 3 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat makeRotationLookAlong_rh_sf0b2d43c_2_fma(DoubleQuatImpl d, double _t13, double _t31, double _t40, double _t0, double _t14, double _t15, double _t41, double _t42, double _t45, double _t49, double _t57, double _t63, double _t64, double _t65, double _t67, double _t68, double _t70, double _t71, double _t72, double _t73, double _sp4, double _sp1) {
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t73);
        double _t77 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, java.lang.Math.fma(-_t31, _t40, 1.0))));
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t77);
        d.x = _t70 > 0.0 ? _sp1 * _t64 : _t42 > _t65 ? 0.5 * java.lang.Math.sqrt(_t71) : _t57 > -_t15 ? _sp2 * _t67 : _sp3 * _t49;
        d.y = _t70 > 0.0 ? _sp1 * _t45 : _t42 > _t65 ? _sp4 * _t67 : _t57 > -_t15 ? 0.5 * java.lang.Math.sqrt(_t73) : _sp3 * _t63;
        d.z = _t70 > 0.0 ? _sp1 * _t68 : _t42 > _t65 ? _sp4 * _t49 : _t57 > -_t15 ? _sp2 * _t63 : 0.5 * java.lang.Math.sqrt(_t77);
        d.w = _t70 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t72) : _t42 > _t65 ? _sp4 * _t64 : _t57 > -_t15 ? _sp2 * _t45 : _sp3 * _t68;
        return d;
    }

    /** Piece 3 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat makeRotationLookAlong_rh_sf0b2d43c_2_mulAdd(DoubleQuatImpl d, double _t13, double _t31, double _t40, double _t0, double _t14, double _t15, double _t41, double _t42, double _t45, double _t49, double _t57, double _t63, double _t64, double _t65, double _t67, double _t68, double _t70, double _t71, double _t72, double _t73, double _sp4, double _sp1) {
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t73);
        double _t77 = _t0 * _t13 + (_t15 * _t42 + (1.0 - _t31 * _t40) - _t14 * _t41);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t77);
        d.x = _t70 > 0.0 ? _sp1 * _t64 : _t42 > _t65 ? 0.5 * java.lang.Math.sqrt(_t71) : _t57 > -_t15 ? _sp2 * _t67 : _sp3 * _t49;
        d.y = _t70 > 0.0 ? _sp1 * _t45 : _t42 > _t65 ? _sp4 * _t67 : _t57 > -_t15 ? 0.5 * java.lang.Math.sqrt(_t73) : _sp3 * _t63;
        d.z = _t70 > 0.0 ? _sp1 * _t68 : _t42 > _t65 ? _sp4 * _t49 : _t57 > -_t15 ? _sp2 * _t63 : 0.5 * java.lang.Math.sqrt(_t77);
        d.w = _t70 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t72) : _t42 > _t65 ? _sp4 * _t64 : _t57 > -_t15 ? _sp2 * _t45 : _sp3 * _t68;
        return d;
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    @Mutated private DoubleQuat makeRotationLookAlong_rh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
    @Mutated private DoubleQuat makeRotationLookAlong_rh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
    private DoubleQuat makeRotationLookAlong_rh_degenerate_sbd49e209_1_fma(DoubleQuatImpl d, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
    private DoubleQuat makeRotationLookAlong_rh_degenerate_sbd49e209_1_mulAdd(DoubleQuatImpl d, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
    private DoubleQuat makeRotationLookAlong_rh_degenerate_sbd49e209_2_fma(DoubleQuatImpl d, double _t18, double _t24, double _t27, double _t28, double _t31, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t75, double _t76, double _t77, double _t80, double _t81) {
        double _t82 = java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t54, -_t28, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t18, _t24, 1.0))));
        double _t83 = java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t54, -_t28, java.lang.Math.fma(_t52, -_t49, _t31)));
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t82);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t83);
        double _t87 = java.lang.Math.fma(-_t18, _t24, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(_t52, -_t49, 1.0))));
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t87);
        double _t89 = java.lang.Math.fma(_t52, _t50, _t72);
        d.x = _t80 > 0.0 ? _sp0 * _t77 : _t54 > _t75 ? 0.5 * java.lang.Math.sqrt(_t81) : _t69 > -_t28 ? _sp1 * _t89 : _sp2 * _t59;
        return makeRotationLookAlong_rh_degenerate_sbd49e209_3(d, _t28, _t54, _t57, _t59, _t69, _t75, _t76, _t77, _t80, _t82, _t83, 0.5 / java.lang.Math.sqrt(_t81), _sp0, _sp1, _t87, _sp2, _t89, java.lang.Math.fma(-_t52, _t50, _t72));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private DoubleQuat makeRotationLookAlong_rh_degenerate_sbd49e209_2_mulAdd(DoubleQuatImpl d, double _t18, double _t24, double _t27, double _t28, double _t31, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t75, double _t76, double _t77, double _t80, double _t81) {
        double _t82 = _t53 * _t27 + (_t52 * _t49 + (1.0 - _t18 * _t24) - _t54 * _t28);
        double _t83 = _t53 * _t27 + (_t31 - _t52 * _t49 - _t54 * _t28);
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t82);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t83);
        double _t87 = _t54 * _t28 + (1.0 - _t52 * _t49) - _t53 * _t27 - _t18 * _t24;
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t87);
        double _t89 = _t52 * _t50 + _t72;
        d.x = _t80 > 0.0 ? _sp0 * _t77 : _t54 > _t75 ? 0.5 * java.lang.Math.sqrt(_t81) : _t69 > -_t28 ? _sp1 * _t89 : _sp2 * _t59;
        return makeRotationLookAlong_rh_degenerate_sbd49e209_3(d, _t28, _t54, _t57, _t59, _t69, _t75, _t76, _t77, _t80, _t82, _t83, 0.5 / java.lang.Math.sqrt(_t81), _sp0, _sp1, _t87, _sp2, _t89, _t72 - _t52 * _t50);
    }

    /**
     * Piece 4 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private DoubleQuat makeRotationLookAlong_rh_degenerate_sbd49e209_3(DoubleQuatImpl d, double _t28, double _t54, double _t57, double _t59, double _t69, double _t75, double _t76, double _t77, double _t80, double _t82, double _t83, double _sp3, double _sp0, double _sp1, double _t87, double _sp2, double _t89, double _t90) {
        d.y = _t80 > 0.0 ? _sp0 * _t57 : _t54 > _t75 ? _sp3 * _t89 : _t69 > -_t28 ? 0.5 * java.lang.Math.sqrt(_t83) : _sp2 * _t76;
        d.z = _t80 > 0.0 ? _sp0 * _t90 : _t54 > _t75 ? _sp3 * _t59 : _t69 > -_t28 ? _sp1 * _t76 : 0.5 * java.lang.Math.sqrt(_t87);
        d.w = _t80 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t82) : _t54 > _t75 ? _sp3 * _t77 : _t69 > -_t28 ? _sp1 * _t57 : _sp2 * _t90;
        return d;
    }

    /**
     * Set this quaternion to a view rotation looking along {@code dir} from the origin.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within an angle of about 32 units in the last place of 1) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included. (The raw-storage {@code *Ops}
     * kernels need a non-zero direction and up vector that are not parallel.)
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dir the direction to look along, i.e. the direction mapped to {@code -z}
     *        (right-handed) or {@code +z} (left-handed)
     * @param up the direction of "up"
     * @param handedness the handedness of the coordinate system to map into
     * @return this
     */
    @Mutated public DoubleQuat makeRotationLookAlong(Double3R dir, Double3R up, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_lh_fma(dir, up) : makeRotationLookAlong_lh_mulAdd(dir, up); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dir, up) : makeRotationLookAlong_rh_mulAdd(dir, up); }
        }
    }

    /**
     * Set this quaternion to a view rotation looking along ({@code dirX}, {@code dirY},
     * {@code dirZ}) from the origin.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within an angle of about 32 units in the last place of 1) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included. (The raw-storage {@code *Ops}
     * kernels need a non-zero direction and up vector that are not parallel.)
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
    @Mutated public DoubleQuat makeRotationLookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_lh_fma(dirX, dirY, dirZ, upX, upY, upZ) : makeRotationLookAlong_lh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ) : makeRotationLookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ); }
        }
    }

    /**
     * Set this quaternion to a view rotation looking along {@code dir} from the origin.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within an angle of about 32 units in the last place of 1) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included. (The raw-storage {@code *Ops}
     * kernels need a non-zero direction and up vector that are not parallel.)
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
    @Mutated public DoubleQuat makeRotationLookAlong(Double3R dir, Double3R up) { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dir, up) : makeRotationLookAlong_rh_mulAdd(dir, up); }

    /**
     * Set this quaternion to a view rotation looking along ({@code dirX}, {@code dirY},
     * {@code dirZ}) from the origin.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within an angle of about 32 units in the last place of 1) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included. (The raw-storage {@code *Ops}
     * kernels need a non-zero direction and up vector that are not parallel.)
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
    @Mutated public DoubleQuat makeRotationLookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ) : makeRotationLookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ); }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleQuat makeRotationLookAlong_lh_fma(Double3R dir, Double3R up, double epsilon) {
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
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t21 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t30 = java.lang.Math.fma(dirZ, _t21, -dirY * _t22);
        double _t31 = java.lang.Math.fma(dirY, _t23, -(dirX * _t21));
        double _t32 = java.lang.Math.fma(dirX, _t22, -(dirZ * _t23));
        double _t35 = java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30));
        if (!(_t35 > java.lang.Math.fma(epsilon + 5.048709793414476E-29, java.lang.Math.fma(_t7, _t7, _t35), 2.2250738585072014E-308))) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_lh_s4c0dc561_1_fma(dirX, dirY, dirZ, this, 1.0 / java.lang.Math.sqrt(_t6), _t30, _t31, _t32, _t35);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleQuat makeRotationLookAlong_lh_mulAdd(Double3R dir, Double3R up, double epsilon) {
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
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t21 = upY - dirY * _sp0;
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upX - dirX * _sp0;
        double _t30 = dirZ * _t21 - dirY * _t22;
        double _t31 = dirY * _t23 - dirX * _t21;
        double _t32 = dirX * _t22 - dirZ * _t23;
        double _t35 = _t31 * _t31 + (_t32 * _t32 + _t30 * _t30);
        if (!(_t35 > (epsilon + 5.048709793414476E-29) * (_t7 * _t7 + _t35) + 2.2250738585072014E-308)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_lh_s4c0dc561_1_mulAdd(dirX, dirY, dirZ, this, 1.0 / java.lang.Math.sqrt(_t6), _t30, _t31, _t32, _t35);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleQuat makeRotationLookAlong_lh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t21 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t30 = java.lang.Math.fma(dirZ, _t21, -dirY * _t22);
        double _t31 = java.lang.Math.fma(dirY, _t23, -(dirX * _t21));
        double _t32 = java.lang.Math.fma(dirX, _t22, -(dirZ * _t23));
        double _t35 = java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30));
        if (!(_t35 > java.lang.Math.fma(epsilon + 5.048709793414476E-29, java.lang.Math.fma(_t7, _t7, _t35), 2.2250738585072014E-308))) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_lh_s4c0dc561_1_fma(dirX, dirY, dirZ, this, 1.0 / java.lang.Math.sqrt(_t6), _t30, _t31, _t32, _t35);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleQuat makeRotationLookAlong_lh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t21 = upY - dirY * _sp0;
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upX - dirX * _sp0;
        double _t30 = dirZ * _t21 - dirY * _t22;
        double _t31 = dirY * _t23 - dirX * _t21;
        double _t32 = dirX * _t22 - dirZ * _t23;
        double _t35 = _t31 * _t31 + (_t32 * _t32 + _t30 * _t30);
        if (!(_t35 > (epsilon + 5.048709793414476E-29) * (_t7 * _t7 + _t35) + 2.2250738585072014E-308)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_lh_s4c0dc561_1_mulAdd(dirX, dirY, dirZ, this, 1.0 / java.lang.Math.sqrt(_t6), _t30, _t31, _t32, _t35);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat makeRotationLookAlong_lh_s4c0dc561_1_fma(double dirX, double dirY, double dirZ, DoubleQuatImpl d, double _t12, double _t30, double _t31, double _t32, double _t35) {
        double _t39 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t1 = -dirZ;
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
        return makeRotationLookAlong_lh_s5c9915aa_2_fma(d, _t12, _t1, _t13, _t14, _t40, _t41, _t43, java.lang.Math.fma(dirX, _t12, _t41), java.lang.Math.fma(_t31, _t39, -_t14), _t56, java.lang.Math.fma(dirY, _t12, _t57), java.lang.Math.fma(dirY, _t12, -_t57), Math.max(_t56, _t13), java.lang.Math.fma(_t32, _t39, _t59), java.lang.Math.fma(-_t32, _t39, _t59), java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(_t30, _t39, _t56)), _t70, 0.5 / java.lang.Math.sqrt(_t70), java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(_t1, _t12, 1.0)))), java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, _t43))));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat makeRotationLookAlong_lh_s4c0dc561_1_mulAdd(double dirX, double dirY, double dirZ, DoubleQuatImpl d, double _t12, double _t30, double _t31, double _t32, double _t35) {
        double _t39 = 1.0 / java.lang.Math.sqrt(_t35);
        double _t1 = -dirZ;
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
        return makeRotationLookAlong_lh_s5c9915aa_2_mulAdd(d, _t12, _t1, _t13, _t14, _t40, _t41, _t43, dirX * _t12 + _t41, _t31 * _t39 - _t14, _t56, dirY * _t12 + _t57, dirY * _t12 - _t57, Math.max(_t56, _t13), _t32 * _t39 + _t59, _t59 - _t32 * _t39, dirZ * _t12 + (_t30 * _t39 + _t56), _t70, 0.5 / java.lang.Math.sqrt(_t70), _t30 * _t39 + (_t14 * _t41 + (_t1 * _t12 + 1.0) - _t13 * _t40), dirZ * _t12 + (_t14 * _t41 + _t43 - _t13 * _t40));
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    @Mutated private DoubleQuat makeRotationLookAlong_lh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
    @Mutated private DoubleQuat makeRotationLookAlong_lh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
    private DoubleQuat makeRotationLookAlong_lh_degenerate_s76e68778_1_fma(double epsilon, DoubleQuatImpl d, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
    private DoubleQuat makeRotationLookAlong_lh_degenerate_s76e68778_1_mulAdd(double epsilon, DoubleQuatImpl d, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
    private DoubleQuat makeRotationLookAlong_lh_degenerate_s76e68778_2_fma(DoubleQuatImpl d, double _t18, double _t24, double _t27, double _t28, double _t32, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t74, double _t76, double _t77, double _t80, double _t81) {
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t81);
        double _t83 = java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t54, _t28, java.lang.Math.fma(_t53, _t27, _t32)));
        double _t84 = java.lang.Math.fma(_t24, _t18, java.lang.Math.fma(-_t54, _t28, java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t52, -_t49, 1.0))));
        double _t85 = java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t52, -_t49, _t32)));
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t84);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t83);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t85);
        double _t89 = java.lang.Math.fma(_t52, _t50, _t72);
        d.x = _t80 > 0.0 ? _sp0 * _t77 : _t54 > _t74 ? 0.5 * java.lang.Math.sqrt(_t83) : _t69 > _t28 ? _sp1 * _t89 : _sp2 * _t57;
        d.y = _t80 > 0.0 ? _sp0 * _t59 : _t54 > _t74 ? _sp3 * _t89 : _t69 > _t28 ? 0.5 * java.lang.Math.sqrt(_t85) : _sp2 * _t76;
        return makeRotationLookAlong_lh_degenerate_s76e68778_3(d, _t28, _t54, _t57, _t59, _t69, _t74, _t76, _t77, _t80, _t81, _sp0, _t84, _sp2, _sp3, _sp1, java.lang.Math.fma(-_t52, _t50, _t72));
    }

    /** Piece 3 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleQuat makeRotationLookAlong_lh_degenerate_s76e68778_2_mulAdd(DoubleQuatImpl d, double _t18, double _t24, double _t27, double _t28, double _t32, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t74, double _t76, double _t77, double _t80, double _t81) {
        double _sp0 = 0.5 / java.lang.Math.sqrt(_t81);
        double _t83 = _t52 * _t49 + (_t53 * _t27 + _t32 - _t54 * _t28);
        double _t84 = _t24 * _t18 + (_t53 * _t27 + (1.0 - _t52 * _t49) - _t54 * _t28);
        double _t85 = _t54 * _t28 + (_t32 - _t52 * _t49 - _t53 * _t27);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t84);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t83);
        double _sp1 = 0.5 / java.lang.Math.sqrt(_t85);
        double _t89 = _t52 * _t50 + _t72;
        d.x = _t80 > 0.0 ? _sp0 * _t77 : _t54 > _t74 ? 0.5 * java.lang.Math.sqrt(_t83) : _t69 > _t28 ? _sp1 * _t89 : _sp2 * _t57;
        d.y = _t80 > 0.0 ? _sp0 * _t59 : _t54 > _t74 ? _sp3 * _t89 : _t69 > _t28 ? 0.5 * java.lang.Math.sqrt(_t85) : _sp2 * _t76;
        return makeRotationLookAlong_lh_degenerate_s76e68778_3(d, _t28, _t54, _t57, _t59, _t69, _t74, _t76, _t77, _t80, _t81, _sp0, _t84, _sp2, _sp3, _sp1, _t72 - _t52 * _t50);
    }

    /** Piece 4 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleQuat makeRotationLookAlong_lh_degenerate_s76e68778_3(DoubleQuatImpl d, double _t28, double _t54, double _t57, double _t59, double _t69, double _t74, double _t76, double _t77, double _t80, double _t81, double _sp0, double _t84, double _sp2, double _sp3, double _sp1, double _t90) {
        d.z = _t80 > 0.0 ? _sp0 * _t90 : _t54 > _t74 ? _sp3 * _t57 : _t69 > _t28 ? _sp1 * _t76 : 0.5 * java.lang.Math.sqrt(_t84);
        d.w = _t80 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t81) : _t54 > _t74 ? _sp3 * _t77 : _t69 > _t28 ? _sp1 * _t59 : _sp2 * _t90;
        return d;
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleQuat makeRotationLookAlong_rh_fma(Double3R dir, Double3R up, double epsilon) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        return makeRotationLookAlong_rh_fma(dirImpl.x, dirImpl.y, dirImpl.z, upImpl.x, upImpl.y, upImpl.z, epsilon);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleQuat makeRotationLookAlong_rh_mulAdd(Double3R dir, Double3R up, double epsilon) {
        Double3Impl dirImpl = (Double3Impl) dir;
        Double3Impl upImpl = (Double3Impl) up;
        return makeRotationLookAlong_rh_mulAdd(dirImpl.x, dirImpl.y, dirImpl.z, upImpl.x, upImpl.y, upImpl.z, epsilon);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleQuat makeRotationLookAlong_rh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        return makeRotationLookAlong_rh_sacb5e2cf_1_fma(dirY, this, _t13, _t31, _t32, _t33, _t40, -dirZ, dirX * _t13, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0), _t41, _t31 * _t40, _t33 * _t40, java.lang.Math.fma(dirX, _t13, _t41));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    @Mutated private DoubleQuat makeRotationLookAlong_rh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        return makeRotationLookAlong_rh_sacb5e2cf_1_mulAdd(dirY, this, _t13, _t31, _t32, _t33, _t40, -dirZ, dirX * _t13, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0, _t41, _t31 * _t40, _t33 * _t40, dirX * _t13 + _t41);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat makeRotationLookAlong_rh_sacb5e2cf_1_fma(double dirY, DoubleQuatImpl d, double _t13, double _t31, double _t32, double _t33, double _t40, double _t0, double _t14, double _t15, double _t16, double _t17, double _t41, double _t42, double _t43, double _t45) {
        double _t57 = java.lang.Math.fma(_t14, _t41, -_t15 * _t42);
        double _t58 = java.lang.Math.fma(_t16, _t42, -_t14 * _t43);
        double _t59 = java.lang.Math.fma(_t15, _t43, -_t16 * _t41);
        double _t71 = java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, _t17)));
        double _t72 = java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t0, _t13, 1.0))));
        double _t73 = java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(-_t31, _t40, _t17)));
        double _t77 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, java.lang.Math.fma(-_t31, _t40, 1.0))));
        return makeRotationLookAlong_rh_sacb5e2cf_2(d, _t15, _t42, _t45, java.lang.Math.fma(_t32, _t40, -_t14), _t57, java.lang.Math.fma(-dirY, _t13, _t58), -_t16 - _t58, Math.max(_t57, -_t15), java.lang.Math.fma(_t33, _t40, _t59), java.lang.Math.fma(-_t33, _t40, _t59), java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t31, _t40, _t57)), _t71, _t72, _t73, 0.5 / java.lang.Math.sqrt(_t71), 0.5 / java.lang.Math.sqrt(_t72), 0.5 / java.lang.Math.sqrt(_t73), _t77, 0.5 / java.lang.Math.sqrt(_t77));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat makeRotationLookAlong_rh_sacb5e2cf_1_mulAdd(double dirY, DoubleQuatImpl d, double _t13, double _t31, double _t32, double _t33, double _t40, double _t0, double _t14, double _t15, double _t16, double _t17, double _t41, double _t42, double _t43, double _t45) {
        double _t57 = _t14 * _t41 - _t15 * _t42;
        double _t58 = _t16 * _t42 - _t14 * _t43;
        double _t59 = _t15 * _t43 - _t16 * _t41;
        double _t71 = _t31 * _t40 + (_t15 * _t42 + _t17 - _t14 * _t41);
        double _t72 = _t14 * _t41 + (_t31 * _t40 + (_t0 * _t13 + 1.0) - _t15 * _t42);
        double _t73 = _t14 * _t41 + (_t17 - _t31 * _t40 - _t15 * _t42);
        double _t77 = _t0 * _t13 + (_t15 * _t42 + (1.0 - _t31 * _t40) - _t14 * _t41);
        return makeRotationLookAlong_rh_sacb5e2cf_2(d, _t15, _t42, _t45, _t32 * _t40 - _t14, _t57, _t58 - dirY * _t13, -_t16 - _t58, Math.max(_t57, -_t15), _t33 * _t40 + _t59, _t59 - _t33 * _t40, _t0 * _t13 + (_t31 * _t40 + _t57), _t71, _t72, _t73, 0.5 / java.lang.Math.sqrt(_t71), 0.5 / java.lang.Math.sqrt(_t72), 0.5 / java.lang.Math.sqrt(_t73), _t77, 0.5 / java.lang.Math.sqrt(_t77));
    }

    /** Piece 3 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat makeRotationLookAlong_rh_sacb5e2cf_2(DoubleQuatImpl d, double _t15, double _t42, double _t45, double _t49, double _t57, double _t63, double _t64, double _t65, double _t67, double _t68, double _t70, double _t71, double _t72, double _t73, double _sp4, double _sp1, double _sp2, double _t77, double _sp3) {
        d.x = _t70 > 0.0 ? _sp1 * _t64 : _t42 > _t65 ? 0.5 * java.lang.Math.sqrt(_t71) : _t57 > -_t15 ? _sp2 * _t67 : _sp3 * _t49;
        d.y = _t70 > 0.0 ? _sp1 * _t45 : _t42 > _t65 ? _sp4 * _t67 : _t57 > -_t15 ? 0.5 * java.lang.Math.sqrt(_t73) : _sp3 * _t63;
        d.z = _t70 > 0.0 ? _sp1 * _t68 : _t42 > _t65 ? _sp4 * _t49 : _t57 > -_t15 ? _sp2 * _t63 : 0.5 * java.lang.Math.sqrt(_t77);
        d.w = _t70 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t72) : _t42 > _t65 ? _sp4 * _t64 : _t57 > -_t15 ? _sp2 * _t45 : _sp3 * _t68;
        return d;
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    @Mutated private DoubleQuat makeRotationLookAlong_rh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
    @Mutated private DoubleQuat makeRotationLookAlong_rh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
    private DoubleQuat makeRotationLookAlong_rh_degenerate_sf59a41da_1_fma(double epsilon, DoubleQuatImpl d, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
    private DoubleQuat makeRotationLookAlong_rh_degenerate_sf59a41da_1_mulAdd(double epsilon, DoubleQuatImpl d, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
     * Set this quaternion to a view rotation looking along {@code dir} from the origin.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within the angle whose squared sine is {@code epsilon}) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included. (The raw-storage {@code *Ops}
     * kernels need a non-zero direction and up vector that are not parallel.)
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
    @Mutated public DoubleQuat makeRotationLookAlong(Double3R dir, Double3R up, double epsilon, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_lh_fma(dir, up, epsilon) : makeRotationLookAlong_lh_mulAdd(dir, up, epsilon); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dir, up, epsilon) : makeRotationLookAlong_rh_mulAdd(dir, up, epsilon); }
        }
    }

    /**
     * Set this quaternion to a view rotation looking along ({@code dirX}, {@code dirY},
     * {@code dirZ}) from the origin.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within the angle whose squared sine is {@code epsilon}) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included. (The raw-storage {@code *Ops}
     * kernels need a non-zero direction and up vector that are not parallel.)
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
    @Mutated public DoubleQuat makeRotationLookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_lh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon) : makeRotationLookAlong_lh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon) : makeRotationLookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon); }
        }
    }

    /**
     * Set this quaternion to a view rotation looking along {@code dir} from the origin.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within the angle whose squared sine is {@code epsilon}) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included. (The raw-storage {@code *Ops}
     * kernels need a non-zero direction and up vector that are not parallel.)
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
    @Mutated public DoubleQuat makeRotationLookAlong(Double3R dir, Double3R up, double epsilon) { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dir, up, epsilon) : makeRotationLookAlong_rh_mulAdd(dir, up, epsilon); }

    /**
     * Set this quaternion to a view rotation looking along ({@code dirX}, {@code dirY},
     * {@code dirZ}) from the origin.
     * <p>
     * Degenerate input still gives a proper rotation: an up vector parallel to the view direction
     * (to within the angle whose squared sine is {@code epsilon}) or zero is replaced by one
     * perpendicular to it, and a zero view direction gives the identity orientation; NaN input
     * gives NaN. The rotation is orthonormal to working precision for vectors in the valid range,
     * an up vector however close to the view direction included. (The raw-storage {@code *Ops}
     * kernels need a non-zero direction and up vector that are not parallel.)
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
    @Mutated public DoubleQuat makeRotationLookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon) : makeRotationLookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon); }

    /**
     * Set this quaternion to the rotation that maps {@code fromDir} onto {@code toDir} (for
     * opposite vectors an arbitrary perpendicular rotation axis is chosen).
     * <p>
     * The half-vector form stays accurate for nearly antiparallel inputs down to the 180-degree
     * fallback, which is taken when {@code 1 + dot(fromDir, toDir)} is no larger than {@code 1e-13}
     * (about 4.5e-7 radians from opposite); only there is the perpendicular axis chosen
     * arbitrarily, and the result is then off by at most that angle. The threshold also covers
     * directions normalized only to {@code float} precision.
     * <p>
     * Valid input: {@code fromDir} must have unit length; {@code toDir} must have unit length.
     *
     * @param fromDir the direction to rotate from (must be a unit vector)
     * @param toDir the direction to rotate onto (must be a unit vector)
     * @return this
     */
    @Mutated public DoubleQuat makeRotationTo(Double3R fromDir, Double3R toDir) {
        Double3Impl fromDirImpl = (Double3Impl) fromDir;
        Double3Impl toDirImpl = (Double3Impl) toDir;
        double fromDirX = fromDirImpl.x;
        double fromDirY = fromDirImpl.y;
        double fromDirZ = fromDirImpl.z;
        double toDirX = toDirImpl.x;
        double toDirY = toDirImpl.y;
        double toDirZ = toDirImpl.z;
        if (!org.joml2.internal.FmaSwitch.ON) return makeRotationTo_mulAdd(fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ);
        double _t0 = java.lang.Math.abs(fromDirX);
        double _t1 = java.lang.Math.abs(fromDirZ);
        double _t3 = fromDirZ + toDirZ;
        double _t4 = fromDirX + toDirX;
        double _t5 = fromDirY + toDirY;
        double _t13 = _t0 > _t1 ? -fromDirX : fromDirZ;
        double _t14 = java.lang.Math.fma(fromDirX, _t5, -(fromDirY * _t4));
        double _t15 = java.lang.Math.fma(fromDirY, _t3, -(fromDirZ * _t5));
        double _t16 = java.lang.Math.fma(fromDirZ, _t4, -(fromDirX * _t3));
        double _t23 = 0.5 * java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5));
        double _t26 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t14, _t14, java.lang.Math.fma(_t15, _t15, _t16 * _t16)));
        double _t27 = _t26 > _t23 ? _t23 : 0.0;
        makeRotationTo_s6ca4b61d_c0(this, 1.0 / java.lang.Math.sqrt(_t27 > 1.0E-13 ? _t26 : java.lang.Math.fma(fromDirY, fromDirY, _t13 * _t13)), _t27, _t15, _t0, _t1, fromDirY, _t16, _t13, _t14);
        return this;
    }

    /** Private store group 0 of {@code makeRotationTo}: computes and stores it; reached only through it. */
    private void makeRotationTo_s6ca4b61d_c0(DoubleQuatImpl _dst, double _t29, double _t27, double _t15, double _t0, double _t1, double fromDirY, double _t16, double _t13, double _t14) {
        _dst.x = _t29 * (_t27 > 1.0E-13 ? _t15 : _t0 > _t1 ? fromDirY : 0.0);
        _dst.y = _t29 * (_t27 > 1.0E-13 ? _t16 : _t13);
        _dst.z = _t29 * (_t27 > 1.0E-13 ? _t14 : _t0 > _t1 ? 0.0 : -fromDirY);
        _dst.w = _t29 * (_t27 > 1.0E-13 ? _t27 : 0.0);
    }

    /**
     * Set this quaternion to the rotation that maps ({@code fromDirX}, {@code fromDirY},
     * {@code fromDirZ}) onto ({@code toDirX}, {@code toDirY}, {@code toDirZ}) (for opposite vectors
     * an arbitrary perpendicular rotation axis is chosen).
     * <p>
     * The half-vector form stays accurate for nearly antiparallel inputs down to the 180-degree
     * fallback, which is taken when {@code 1 + dot(fromDir, toDir)} is no larger than {@code 1e-13}
     * (about 4.5e-7 radians from opposite); only there is the perpendicular axis chosen
     * arbitrarily, and the result is then off by at most that angle. The threshold also covers
     * directions normalized only to {@code float} precision.
     * <p>
     * Valid input: {@code (fromDirX, fromDirY, fromDirZ)} must have unit length;
     * {@code (toDirX, toDirY, toDirZ)} must have unit length.
     *
     * @param fromDirX the {@code x} component of the vector {@code (fromDirX, fromDirY, fromDirZ)}
     * @param fromDirY the {@code y} component of the vector {@code (fromDirX, fromDirY, fromDirZ)}
     * @param fromDirZ the {@code z} component of the vector {@code (fromDirX, fromDirY, fromDirZ)}
     * @param toDirX the {@code x} component of the vector {@code (toDirX, toDirY, toDirZ)}
     * @param toDirY the {@code y} component of the vector {@code (toDirX, toDirY, toDirZ)}
     * @param toDirZ the {@code z} component of the vector {@code (toDirX, toDirY, toDirZ)}
     * @return this
     */
    @Mutated public DoubleQuat makeRotationTo(double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeRotationTo_mulAdd(fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ);
        double _t0 = java.lang.Math.abs(fromDirX);
        double _t1 = java.lang.Math.abs(fromDirZ);
        double _t3 = fromDirZ + toDirZ;
        double _t4 = fromDirX + toDirX;
        double _t5 = fromDirY + toDirY;
        double _t13 = _t0 > _t1 ? -fromDirX : fromDirZ;
        double _t14 = java.lang.Math.fma(fromDirX, _t5, -(fromDirY * _t4));
        double _t15 = java.lang.Math.fma(fromDirY, _t3, -(fromDirZ * _t5));
        double _t16 = java.lang.Math.fma(fromDirZ, _t4, -(fromDirX * _t3));
        double _t23 = 0.5 * java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5));
        double _t26 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t14, _t14, java.lang.Math.fma(_t15, _t15, _t16 * _t16)));
        double _t27 = _t26 > _t23 ? _t23 : 0.0;
        makeRotationTo_s6ca4b61d_c0(this, 1.0 / java.lang.Math.sqrt(_t27 > 1.0E-13 ? _t26 : java.lang.Math.fma(fromDirY, fromDirY, _t13 * _t13)), _t27, _t15, _t0, _t1, fromDirY, _t16, _t13, _t14);
        return this;
    }

    /** {@code makeRotationTo} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat makeRotationTo_mulAdd(double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ) {
        double _t0 = java.lang.Math.abs(fromDirX);
        double _t1 = java.lang.Math.abs(fromDirZ);
        double _t3 = fromDirZ + toDirZ;
        double _t4 = fromDirX + toDirX;
        double _t5 = fromDirY + toDirY;
        double _t13 = _t0 > _t1 ? -fromDirX : fromDirZ;
        double _t14 = fromDirX * _t5 - fromDirY * _t4;
        double _t15 = fromDirY * _t3 - fromDirZ * _t5;
        double _t16 = fromDirZ * _t4 - fromDirX * _t3;
        double _t23 = 0.5 * (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5));
        double _t26 = _t23 * _t23 + (_t14 * _t14 + (_t15 * _t15 + _t16 * _t16));
        double _t27 = _t26 > _t23 ? _t23 : 0.0;
        makeRotationTo_s6ca4b61d_c0(this, 1.0 / java.lang.Math.sqrt(_t27 > 1.0E-13 ? _t26 : fromDirY * fromDirY + _t13 * _t13), _t27, _t15, _t0, _t1, fromDirY, _t16, _t13, _t14);
        return this;
    }

    /**
     * Set this quaternion to the rotation that maps {@code fromDir} onto {@code toDir} (for
     * opposite vectors an arbitrary perpendicular rotation axis is chosen).
     * <p>
     * The half-vector form stays accurate for nearly antiparallel inputs down to the 180-degree
     * fallback, which is taken when {@code 1 + dot(fromDir, toDir)} is no larger than
     * {@code epsilon}; only there is the perpendicular axis chosen arbitrarily.
     * <p>
     * Valid input: {@code fromDir} must have unit length; {@code toDir} must have unit length;
     * {@code epsilon} must not be negative.
     *
     * @param fromDir the direction to rotate from (must be a unit vector)
     * @param toDir the direction to rotate onto (must be a unit vector)
     * @param epsilon the value of {@code 1 + dot(fromDir, toDir)} at or below which the directions
     *        count as opposite and an arbitrary perpendicular rotation axis is chosen; the overload
     *        without it uses {@code 1e-13}
     * @return this
     */
    @Mutated public DoubleQuat makeRotationTo(Double3R fromDir, Double3R toDir, double epsilon) {
        Double3Impl fromDirImpl = (Double3Impl) fromDir;
        Double3Impl toDirImpl = (Double3Impl) toDir;
        double fromDirX = fromDirImpl.x;
        double fromDirY = fromDirImpl.y;
        double fromDirZ = fromDirImpl.z;
        double toDirX = toDirImpl.x;
        double toDirY = toDirImpl.y;
        double toDirZ = toDirImpl.z;
        if (!org.joml2.internal.FmaSwitch.ON) return makeRotationTo_mulAdd(fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ, epsilon);
        double _t0 = java.lang.Math.abs(fromDirX);
        double _t1 = java.lang.Math.abs(fromDirZ);
        double _t3 = fromDirZ + toDirZ;
        double _t4 = fromDirX + toDirX;
        double _t5 = fromDirY + toDirY;
        double _t13 = _t0 > _t1 ? -fromDirX : fromDirZ;
        double _t14 = java.lang.Math.fma(fromDirX, _t5, -(fromDirY * _t4));
        double _t15 = java.lang.Math.fma(fromDirY, _t3, -(fromDirZ * _t5));
        double _t16 = java.lang.Math.fma(fromDirZ, _t4, -(fromDirX * _t3));
        double _t23 = 0.5 * java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5));
        double _t26 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t14, _t14, java.lang.Math.fma(_t15, _t15, _t16 * _t16)));
        double _t27 = _t26 > _t23 ? _t23 : 0.0;
        makeRotationTo_s640110ac_c0(this, 1.0 / java.lang.Math.sqrt(_t27 > epsilon ? _t26 : java.lang.Math.fma(fromDirY, fromDirY, _t13 * _t13)), _t27, epsilon, _t15, _t0, _t1, fromDirY, _t16, _t13, _t14);
        return this;
    }

    /** Private store group 0 of {@code makeRotationTo}: computes and stores it; reached only through it. */
    private void makeRotationTo_s640110ac_c0(DoubleQuatImpl _dst, double _t29, double _t27, double epsilon, double _t15, double _t0, double _t1, double fromDirY, double _t16, double _t13, double _t14) {
        _dst.x = _t29 * (_t27 > epsilon ? _t15 : _t0 > _t1 ? fromDirY : 0.0);
        _dst.y = _t29 * (_t27 > epsilon ? _t16 : _t13);
        _dst.z = _t29 * (_t27 > epsilon ? _t14 : _t0 > _t1 ? 0.0 : -fromDirY);
        _dst.w = _t29 * (_t27 > epsilon ? _t27 : 0.0);
    }

    /**
     * Set this quaternion to the rotation that maps ({@code fromDirX}, {@code fromDirY},
     * {@code fromDirZ}) onto ({@code toDirX}, {@code toDirY}, {@code toDirZ}) (for opposite vectors
     * an arbitrary perpendicular rotation axis is chosen).
     * <p>
     * The half-vector form stays accurate for nearly antiparallel inputs down to the 180-degree
     * fallback, which is taken when {@code 1 + dot(fromDir, toDir)} is no larger than
     * {@code epsilon}; only there is the perpendicular axis chosen arbitrarily.
     * <p>
     * Valid input: {@code (fromDirX, fromDirY, fromDirZ)} must have unit length;
     * {@code (toDirX, toDirY, toDirZ)} must have unit length; {@code epsilon} must not be negative.
     *
     * @param fromDirX the {@code x} component of the vector {@code (fromDirX, fromDirY, fromDirZ)}
     * @param fromDirY the {@code y} component of the vector {@code (fromDirX, fromDirY, fromDirZ)}
     * @param fromDirZ the {@code z} component of the vector {@code (fromDirX, fromDirY, fromDirZ)}
     * @param toDirX the {@code x} component of the vector {@code (toDirX, toDirY, toDirZ)}
     * @param toDirY the {@code y} component of the vector {@code (toDirX, toDirY, toDirZ)}
     * @param toDirZ the {@code z} component of the vector {@code (toDirX, toDirY, toDirZ)}
     * @param epsilon the value of {@code 1 + dot(fromDir, toDir)} at or below which the directions
     *        count as opposite and an arbitrary perpendicular rotation axis is chosen; the overload
     *        without it uses {@code 1e-13}
     * @return this
     */
    @Mutated public DoubleQuat makeRotationTo(double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ, double epsilon) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeRotationTo_mulAdd(fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ, epsilon);
        double _t0 = java.lang.Math.abs(fromDirX);
        double _t1 = java.lang.Math.abs(fromDirZ);
        double _t3 = fromDirZ + toDirZ;
        double _t4 = fromDirX + toDirX;
        double _t5 = fromDirY + toDirY;
        double _t13 = _t0 > _t1 ? -fromDirX : fromDirZ;
        double _t14 = java.lang.Math.fma(fromDirX, _t5, -(fromDirY * _t4));
        double _t15 = java.lang.Math.fma(fromDirY, _t3, -(fromDirZ * _t5));
        double _t16 = java.lang.Math.fma(fromDirZ, _t4, -(fromDirX * _t3));
        double _t23 = 0.5 * java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5));
        double _t26 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t14, _t14, java.lang.Math.fma(_t15, _t15, _t16 * _t16)));
        double _t27 = _t26 > _t23 ? _t23 : 0.0;
        makeRotationTo_s640110ac_c0(this, 1.0 / java.lang.Math.sqrt(_t27 > epsilon ? _t26 : java.lang.Math.fma(fromDirY, fromDirY, _t13 * _t13)), _t27, epsilon, _t15, _t0, _t1, fromDirY, _t16, _t13, _t14);
        return this;
    }

    /** {@code makeRotationTo} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat makeRotationTo_mulAdd(double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ, double epsilon) {
        double _t0 = java.lang.Math.abs(fromDirX);
        double _t1 = java.lang.Math.abs(fromDirZ);
        double _t3 = fromDirZ + toDirZ;
        double _t4 = fromDirX + toDirX;
        double _t5 = fromDirY + toDirY;
        double _t13 = _t0 > _t1 ? -fromDirX : fromDirZ;
        double _t14 = fromDirX * _t5 - fromDirY * _t4;
        double _t15 = fromDirY * _t3 - fromDirZ * _t5;
        double _t16 = fromDirZ * _t4 - fromDirX * _t3;
        double _t23 = 0.5 * (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5));
        double _t26 = _t23 * _t23 + (_t14 * _t14 + (_t15 * _t15 + _t16 * _t16));
        double _t27 = _t26 > _t23 ? _t23 : 0.0;
        makeRotationTo_s640110ac_c0(this, 1.0 / java.lang.Math.sqrt(_t27 > epsilon ? _t26 : fromDirY * fromDirY + _t13 * _t13), _t27, epsilon, _t15, _t0, _t1, fromDirY, _t16, _t13, _t14);
        return this;
    }

    /**
     * Set this quaternion to a rotation of {@code angle} radians about the X axis.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return this
     */
    @Mutated public DoubleQuat makeRotationX(double angle) {
        double _t0 = 0.5 * angle;
        this.x = Math.sinWithCos(_t0);
        this.y = 0.0;
        this.z = 0.0;
        this.w = Math.cosWithSin(_t0);
        return this;
    }

    /**
     * Set this quaternion to a rotation of {@code angleX}, {@code angleY} and {@code angleZ}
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
    @Mutated public DoubleQuat makeRotationXYZ(double angleX, double angleY, double angleZ) {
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
        this.x = java.lang.Math.fma(_t9, _t5, _t10 * _t8);
        this.y = java.lang.Math.fma(_t10, _t5, _t9 * -_t8);
        this.z = java.lang.Math.fma(_t11, _t5, _t12 * _t8);
        this.w = java.lang.Math.fma(_t12, _t5, _t11 * -_t8);
        return this;
    }

    /** {@code makeRotationXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat makeRotationXYZ_mulAdd(double angleX, double angleY, double angleZ) {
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
        this.x = _t9 * _t5 + _t10 * _t8;
        this.y = _t10 * _t5 - _t9 * _t8;
        this.z = _t11 * _t5 + _t12 * _t8;
        this.w = _t12 * _t5 - _t11 * _t8;
        return this;
    }

    /**
     * Set this quaternion to a rotation of {@code angleX}, {@code angleZ} and {@code angleY}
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
    @Mutated public DoubleQuat makeRotationXZY(double angleX, double angleZ, double angleY) {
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
        this.x = java.lang.Math.fma(_t9, _t5, -(_t10 * _t8));
        this.y = java.lang.Math.fma(_t11, _t8, -(_t12 * _t5));
        this.z = java.lang.Math.fma(_t9, _t8, _t10 * _t5);
        this.w = java.lang.Math.fma(_t12, _t8, _t11 * _t5);
        return this;
    }

    /** {@code makeRotationXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat makeRotationXZY_mulAdd(double angleX, double angleZ, double angleY) {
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
        this.x = _t9 * _t5 - _t10 * _t8;
        this.y = _t11 * _t8 - _t12 * _t5;
        this.z = _t9 * _t8 + _t10 * _t5;
        this.w = _t12 * _t8 + _t11 * _t5;
        return this;
    }

    /**
     * Set this quaternion to a rotation of {@code angle} radians about the Y axis.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return this
     */
    @Mutated public DoubleQuat makeRotationY(double angle) {
        double _t0 = 0.5 * angle;
        this.x = 0.0;
        this.y = Math.sinWithCos(_t0);
        this.z = 0.0;
        this.w = Math.cosWithSin(_t0);
        return this;
    }

    /**
     * Set this quaternion to a rotation of {@code angleY}, {@code angleX} and {@code angleZ}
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
    @Mutated public DoubleQuat makeRotationYXZ(double angleY, double angleX, double angleZ) {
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
        this.x = java.lang.Math.fma(_t9, _t5, _t10 * _t8);
        this.y = java.lang.Math.fma(_t10, _t5, -(_t9 * _t8));
        this.z = java.lang.Math.fma(_t11, _t8, -(_t12 * _t5));
        this.w = java.lang.Math.fma(_t12, _t8, _t11 * _t5);
        return this;
    }

    /** {@code makeRotationYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat makeRotationYXZ_mulAdd(double angleY, double angleX, double angleZ) {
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
        this.x = _t9 * _t5 + _t10 * _t8;
        this.y = _t10 * _t5 - _t9 * _t8;
        this.z = _t11 * _t8 - _t12 * _t5;
        this.w = _t12 * _t8 + _t11 * _t5;
        return this;
    }

    /**
     * Set this quaternion to a rotation of {@code angleY}, {@code angleZ} and {@code angleX}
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
    @Mutated public DoubleQuat makeRotationYZX(double angleY, double angleZ, double angleX) {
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
        this.x = java.lang.Math.fma(_t9, _t5, _t10 * _t8);
        this.y = java.lang.Math.fma(_t11, _t5, _t12 * _t8);
        this.z = java.lang.Math.fma(_t12, _t5, _t11 * -_t8);
        this.w = java.lang.Math.fma(_t10, _t5, _t9 * -_t8);
        return this;
    }

    /** {@code makeRotationYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat makeRotationYZX_mulAdd(double angleY, double angleZ, double angleX) {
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
        this.x = _t9 * _t5 + _t10 * _t8;
        this.y = _t11 * _t5 + _t12 * _t8;
        this.z = _t12 * _t5 - _t11 * _t8;
        this.w = _t10 * _t5 - _t9 * _t8;
        return this;
    }

    /**
     * Set this quaternion to a rotation of {@code angle} radians about the Z axis.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return this
     */
    @Mutated public DoubleQuat makeRotationZ(double angle) {
        double _t0 = 0.5 * angle;
        this.x = 0.0;
        this.y = 0.0;
        this.z = Math.sinWithCos(_t0);
        this.w = Math.cosWithSin(_t0);
        return this;
    }

    /**
     * Set this quaternion to a rotation of {@code angleZ}, {@code angleX} and {@code angleY}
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
    @Mutated public DoubleQuat makeRotationZXY(double angleZ, double angleX, double angleY) {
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
        this.x = java.lang.Math.fma(_t9, _t5, _t10 * -_t8);
        this.y = java.lang.Math.fma(_t11, _t5, _t12 * _t8);
        this.z = java.lang.Math.fma(_t9, _t8, _t10 * _t5);
        this.w = java.lang.Math.fma(_t12, _t5, _t11 * -_t8);
        return this;
    }

    /** {@code makeRotationZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat makeRotationZXY_mulAdd(double angleZ, double angleX, double angleY) {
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
        this.x = _t9 * _t5 - _t10 * _t8;
        this.y = _t11 * _t5 + _t12 * _t8;
        this.z = _t9 * _t8 + _t10 * _t5;
        this.w = _t12 * _t5 - _t11 * _t8;
        return this;
    }

    /**
     * Set this quaternion to a rotation of {@code angleZ}, {@code angleY} and {@code angleX}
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
    @Mutated public DoubleQuat makeRotationZYX(double angleZ, double angleY, double angleX) {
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
        this.x = java.lang.Math.fma(_t9, _t5, -(_t10 * _t8));
        this.y = java.lang.Math.fma(_t11, _t8, _t12 * _t5);
        this.z = java.lang.Math.fma(_t12, _t8, -(_t11 * _t5));
        this.w = java.lang.Math.fma(_t10, _t5, _t9 * _t8);
        return this;
    }

    /** {@code makeRotationZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat makeRotationZYX_mulAdd(double angleZ, double angleY, double angleX) {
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
        this.x = _t9 * _t5 - _t10 * _t8;
        this.y = _t11 * _t8 + _t12 * _t5;
        this.z = _t12 * _t8 - _t11 * _t5;
        this.w = _t10 * _t5 + _t9 * _t8;
        return this;
    }

    /**
     * Pre-multiply a rotation of {@code angle} radians about the X axis onto this quaternion and
     * store the result in {@code dest}.
     * <p>
     * The result is {@code R * Q}, where {@code Q} is this quaternion and {@code R} is the
     * rotation. In {@code R * Q * v}, {@code R} acts last.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat preRotateX(double angle, @Mutated DoubleQuat dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            double _rd0 = this.x;
            double _rd1 = this.y;
            d.x = java.lang.Math.fma(_rd0, _t1, this.w * _t2);
            d.y = java.lang.Math.fma(_rd1, _t1, -(this.z * _t2));
            d.z = java.lang.Math.fma(_rd1, _t2, this.z * _t1);
            d.w = java.lang.Math.fma(this.w, _t1, -(_rd0 * _t2));
            return d;
        } else {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            double _rd0 = this.x;
            double _rd1 = this.y;
            d.x = _rd0 * _t1 + this.w * _t2;
            d.y = _rd1 * _t1 - this.z * _t2;
            d.z = _rd1 * _t2 + this.z * _t1;
            d.w = this.w * _t1 - _rd0 * _t2;
            return d;
        }
    }

    /**
     * Pre-multiply a rotation of {@code angle} radians about the Y axis onto this quaternion and
     * store the result in {@code dest}.
     * <p>
     * The result is {@code R * Q}, where {@code Q} is this quaternion and {@code R} is the
     * rotation. In {@code R * Q * v}, {@code R} acts last.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat preRotateY(double angle, @Mutated DoubleQuat dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            double _rd0 = this.x;
            double _rd1 = this.y;
            d.x = java.lang.Math.fma(_rd0, _t1, this.z * _t2);
            d.y = java.lang.Math.fma(_rd1, _t1, this.w * _t2);
            d.z = java.lang.Math.fma(this.z, _t1, -(_rd0 * _t2));
            d.w = java.lang.Math.fma(this.w, _t1, -(_rd1 * _t2));
            return d;
        } else {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            double _rd0 = this.x;
            double _rd1 = this.y;
            d.x = _rd0 * _t1 + this.z * _t2;
            d.y = _rd1 * _t1 + this.w * _t2;
            d.z = this.z * _t1 - _rd0 * _t2;
            d.w = this.w * _t1 - _rd1 * _t2;
            return d;
        }
    }

    /**
     * Pre-multiply a rotation of {@code angle} radians about the Z axis onto this quaternion and
     * store the result in {@code dest}.
     * <p>
     * The result is {@code R * Q}, where {@code Q} is this quaternion and {@code R} is the
     * rotation. In {@code R * Q * v}, {@code R} acts last.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat preRotateZ(double angle, @Mutated DoubleQuat dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            double _rd0 = this.x;
            double _rd1 = this.z;
            d.x = java.lang.Math.fma(_rd0, _t1, -(this.y * _t2));
            d.y = java.lang.Math.fma(_rd0, _t2, this.y * _t1);
            d.z = java.lang.Math.fma(_rd1, _t1, this.w * _t2);
            d.w = java.lang.Math.fma(this.w, _t1, -(_rd1 * _t2));
            return d;
        } else {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            double _rd0 = this.x;
            double _rd1 = this.z;
            d.x = _rd0 * _t1 - this.y * _t2;
            d.y = _rd0 * _t2 + this.y * _t1;
            d.z = _rd1 * _t1 + this.w * _t2;
            d.w = this.w * _t1 - _rd1 * _t2;
            return d;
        }
    }

    /**
     * Apply a rotation of {@code angle} radians about the axis {@code axis} to this quaternion and
     * store the result in {@code dest}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: {@code axis} must have unit length.
     *
     * @param angle the angle in radians
     * @param axis the rotation axis
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat rotateAxis(double angle, Double3R axis, @Mutated DoubleQuat dest) {
        Double3Impl axisImpl = (Double3Impl) axis;
        double axisX = axisImpl.x;
        double axisY = axisImpl.y;
        double axisZ = axisImpl.z;
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return rotateX(axisX * angle, dest);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return rotateY(axisY * angle, dest);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return rotateZ(axisZ * angle, dest);
        if (org.joml2.internal.FmaSwitch.ON) return rotateAxis_fma(angle, axisX, axisY, axisZ, dest);
        return rotateAxis_mulAdd(angle, axisX, axisY, axisZ, dest);
    }

    /**
     * Apply a rotation of {@code angle} radians about the axis ({@code axisX}, {@code axisY},
     * {@code axisZ}) to this quaternion and store the result in {@code dest}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this quaternion and {@code R} is the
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
    public DoubleQuat rotateAxis(double angle, double axisX, double axisY, double axisZ, @Mutated DoubleQuat dest) {
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return rotateX(axisX * angle, dest);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return rotateY(axisY * angle, dest);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return rotateZ(axisZ * angle, dest);
        if (org.joml2.internal.FmaSwitch.ON) return rotateAxis_fma(angle, axisX, axisY, axisZ, dest);
        return rotateAxis_mulAdd(angle, axisX, axisY, axisZ, dest);
    }

    /** {@code rotateAxis} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat rotateAxis_fma(double angle, double axisX, double axisY, double axisZ, @Mutated DoubleQuat dest) {
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        double _rd0 = this.x;
        double _rd1 = this.y;
        double _rd2 = this.z;
        d.x = java.lang.Math.fma(_rd0, _t1, java.lang.Math.fma(axisX, this.w, java.lang.Math.fma(axisZ, _rd1, -(axisY * _rd2))) * _t2);
        d.y = java.lang.Math.fma(_rd1, _t1, java.lang.Math.fma(axisY, this.w, java.lang.Math.fma(axisX, _rd2, -(axisZ * _rd0))) * _t2);
        d.z = java.lang.Math.fma(_rd2, _t1, java.lang.Math.fma(axisZ, this.w, java.lang.Math.fma(axisY, _rd0, -(axisX * _rd1))) * _t2);
        d.w = java.lang.Math.fma(this.w, _t1, -java.lang.Math.fma(axisZ, _rd2, java.lang.Math.fma(axisX, _rd0, axisY * _rd1)) * _t2);
        return d;
    }

    /** {@code rotateAxis} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat rotateAxis_mulAdd(double angle, double axisX, double axisY, double axisZ, @Mutated DoubleQuat dest) {
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        double _rd0 = this.x;
        double _rd1 = this.y;
        double _rd2 = this.z;
        d.x = _rd0 * _t1 + (axisX * this.w + (axisZ * _rd1 - axisY * _rd2)) * _t2;
        d.y = _rd1 * _t1 + (axisY * this.w + (axisX * _rd2 - axisZ * _rd0)) * _t2;
        d.z = _rd2 * _t1 + (axisZ * this.w + (axisY * _rd0 - axisX * _rd1)) * _t2;
        d.w = this.w * _t1 - (axisZ * _rd2 + (axisX * _rd0 + axisY * _rd1)) * _t2;
        return d;
    }

    /**
     * Apply the rotation that maps {@code fromDir} onto {@code toDir} (for opposite vectors an
     * arbitrary perpendicular rotation axis is chosen) to this quaternion and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * The half-vector form stays accurate for nearly antiparallel inputs down to the 180-degree
     * fallback, which is taken when {@code 1 + dot(fromDir, toDir)} is no larger than {@code 1e-13}
     * (about 4.5e-7 radians from opposite); only there is the perpendicular axis chosen
     * arbitrarily, and the result is then off by at most that angle. The threshold also covers
     * directions normalized only to {@code float} precision.
     * <p>
     * Valid input: {@code fromDir} must have unit length; {@code toDir} must have unit length.
     *
     * @param fromDir the direction to rotate from (must be a unit vector)
     * @param toDir the direction to rotate onto (must be a unit vector)
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat rotateTo(Double3R fromDir, Double3R toDir, @Mutated DoubleQuat dest) {
        Double3Impl fromDirImpl = (Double3Impl) fromDir;
        Double3Impl toDirImpl = (Double3Impl) toDir;
        double fromDirX = fromDirImpl.x;
        double fromDirY = fromDirImpl.y;
        double fromDirZ = fromDirImpl.z;
        double toDirX = toDirImpl.x;
        double toDirY = toDirImpl.y;
        double toDirZ = toDirImpl.z;
        if (!org.joml2.internal.FmaSwitch.ON) return rotateTo_mulAdd(fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ, dest);
        double _t0 = java.lang.Math.abs(fromDirX);
        double _t1 = java.lang.Math.abs(fromDirZ);
        double _t4 = fromDirZ + toDirZ;
        double _t5 = fromDirX + toDirX;
        double _t6 = fromDirY + toDirY;
        double _t17 = java.lang.Math.fma(fromDirX, _t6, -(fromDirY * _t5));
        double _t18 = java.lang.Math.fma(fromDirY, _t4, -(fromDirZ * _t6));
        double _t19 = java.lang.Math.fma(fromDirZ, _t5, -(fromDirX * _t4));
        double _t26 = 0.5 * java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t5, _t5, _t6 * _t6));
        double _t29 = java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19)));
        return rotateTo_s5e3358c8_1_fma(fromDirY, (DoubleQuatImpl) dest, this.x, this.w, this.y, this.z, _t0, _t1, _t0 > _t1 ? -fromDirX : fromDirZ, _t17, _t18, _t19, _t29, _t29 > _t26 ? _t26 : 0.0);
    }

    /**
     * Apply the rotation that maps ({@code fromDirX}, {@code fromDirY}, {@code fromDirZ}) onto
     * ({@code toDirX}, {@code toDirY}, {@code toDirZ}) (for opposite vectors an arbitrary
     * perpendicular rotation axis is chosen) to this quaternion and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * The half-vector form stays accurate for nearly antiparallel inputs down to the 180-degree
     * fallback, which is taken when {@code 1 + dot(fromDir, toDir)} is no larger than {@code 1e-13}
     * (about 4.5e-7 radians from opposite); only there is the perpendicular axis chosen
     * arbitrarily, and the result is then off by at most that angle. The threshold also covers
     * directions normalized only to {@code float} precision.
     * <p>
     * Valid input: {@code (fromDirX, fromDirY, fromDirZ)} must have unit length;
     * {@code (toDirX, toDirY, toDirZ)} must have unit length.
     *
     * @param fromDirX the {@code x} component of the vector {@code (fromDirX, fromDirY, fromDirZ)}
     * @param fromDirY the {@code y} component of the vector {@code (fromDirX, fromDirY, fromDirZ)}
     * @param fromDirZ the {@code z} component of the vector {@code (fromDirX, fromDirY, fromDirZ)}
     * @param toDirX the {@code x} component of the vector {@code (toDirX, toDirY, toDirZ)}
     * @param toDirY the {@code y} component of the vector {@code (toDirX, toDirY, toDirZ)}
     * @param toDirZ the {@code z} component of the vector {@code (toDirX, toDirY, toDirZ)}
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat rotateTo(double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ, @Mutated DoubleQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateTo_mulAdd(fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ, dest);
        double _t0 = java.lang.Math.abs(fromDirX);
        double _t1 = java.lang.Math.abs(fromDirZ);
        double _t4 = fromDirZ + toDirZ;
        double _t5 = fromDirX + toDirX;
        double _t6 = fromDirY + toDirY;
        double _t17 = java.lang.Math.fma(fromDirX, _t6, -(fromDirY * _t5));
        double _t18 = java.lang.Math.fma(fromDirY, _t4, -(fromDirZ * _t6));
        double _t19 = java.lang.Math.fma(fromDirZ, _t5, -(fromDirX * _t4));
        double _t26 = 0.5 * java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t5, _t5, _t6 * _t6));
        double _t29 = java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19)));
        return rotateTo_s5e3358c8_1_fma(fromDirY, (DoubleQuatImpl) dest, this.x, this.w, this.y, this.z, _t0, _t1, _t0 > _t1 ? -fromDirX : fromDirZ, _t17, _t18, _t19, _t29, _t29 > _t26 ? _t26 : 0.0);
    }

    /** {@code rotateTo} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat rotateTo_mulAdd(double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ, @Mutated DoubleQuat dest) {
        double _t0 = java.lang.Math.abs(fromDirX);
        double _t1 = java.lang.Math.abs(fromDirZ);
        double _t4 = fromDirZ + toDirZ;
        double _t5 = fromDirX + toDirX;
        double _t6 = fromDirY + toDirY;
        double _t17 = fromDirX * _t6 - fromDirY * _t5;
        double _t18 = fromDirY * _t4 - fromDirZ * _t6;
        double _t19 = fromDirZ * _t5 - fromDirX * _t4;
        double _t26 = 0.5 * (_t4 * _t4 + (_t5 * _t5 + _t6 * _t6));
        double _t29 = _t26 * _t26 + (_t17 * _t17 + (_t18 * _t18 + _t19 * _t19));
        return rotateTo_s5e3358c8_1_mulAdd(fromDirY, (DoubleQuatImpl) dest, this.x, this.w, this.y, this.z, _t0, _t1, _t0 > _t1 ? -fromDirX : fromDirZ, _t17, _t18, _t19, _t29, _t29 > _t26 ? _t26 : 0.0);
    }

    /** Piece 2 of {@code rotateTo}, split to fit the inline budget; reached only through it. */
    private DoubleQuat rotateTo_s5e3358c8_1_fma(double fromDirY, DoubleQuatImpl d, double _r0, double _r1, double _r2, double _r3, double _t0, double _t1, double _t16, double _t17, double _t18, double _t19, double _t29, double _t30) {
        double _t35, _t37, _t38, _t39, _t40;
        if (_t30 > 1.0E-13) {
            _t35 = 1.0 / java.lang.Math.sqrt(_t29);
            _t37 = _t35 * _t18;
            _t38 = _t35 * _t17;
            _t39 = _t35 * _t19;
            _t40 = _t35 * _t30;
        } else {
            if (_t0 > _t1) {
                _t35 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(fromDirY, fromDirY, _t16 * _t16));
                _t37 = _t35 * fromDirY;
                _t38 = 0.0;
                _t39 = _t35 * _t16;
                _t40 = 0.0;
            } else {
                _t35 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(fromDirY, fromDirY, _t16 * _t16));
                _t37 = 0.0;
                _t38 = _t35 * -fromDirY;
                _t39 = _t35 * _t16;
                _t40 = 0.0;
            }
        }
        d.x = java.lang.Math.fma(_r0, _t40, _r1 * _t37) + java.lang.Math.fma(_r2, _t38, -(_r3 * _t39));
        d.y = java.lang.Math.fma(_r2, _t40, _r3 * _t37) + java.lang.Math.fma(_r1, _t39, -_r0 * _t38);
        d.z = java.lang.Math.fma(_r0, _t39, _r1 * _t38) + java.lang.Math.fma(_r3, _t40, -(_r2 * _t37));
        d.w = java.lang.Math.fma(_r1, _t40, -_r0 * _t37) - java.lang.Math.fma(_r2, _t39, _r3 * _t38);
        return d;
    }

    /** Piece 2 of {@code rotateTo}, split to fit the inline budget; reached only through it. */
    private DoubleQuat rotateTo_s5e3358c8_1_mulAdd(double fromDirY, DoubleQuatImpl d, double _r0, double _r1, double _r2, double _r3, double _t0, double _t1, double _t16, double _t17, double _t18, double _t19, double _t29, double _t30) {
        double _t35, _t37, _t38, _t39, _t40;
        if (_t30 > 1.0E-13) {
            _t35 = 1.0 / java.lang.Math.sqrt(_t29);
            _t37 = _t35 * _t18;
            _t38 = _t35 * _t17;
            _t39 = _t35 * _t19;
            _t40 = _t35 * _t30;
        } else {
            if (_t0 > _t1) {
                _t35 = 1.0 / java.lang.Math.sqrt(fromDirY * fromDirY + _t16 * _t16);
                _t37 = _t35 * fromDirY;
                _t38 = 0.0;
                _t39 = _t35 * _t16;
                _t40 = 0.0;
            } else {
                _t35 = 1.0 / java.lang.Math.sqrt(fromDirY * fromDirY + _t16 * _t16);
                _t37 = 0.0;
                _t38 = _t35 * -fromDirY;
                _t39 = _t35 * _t16;
                _t40 = 0.0;
            }
        }
        d.x = _r0 * _t40 + _r1 * _t37 + (_r2 * _t38 - _r3 * _t39);
        d.y = _r2 * _t40 + _r3 * _t37 + (_r1 * _t39 - _r0 * _t38);
        d.z = _r0 * _t39 + _r1 * _t38 + (_r3 * _t40 - _r2 * _t37);
        d.w = _r1 * _t40 - _r0 * _t37 - (_r2 * _t39 + _r3 * _t38);
        return d;
    }

    /**
     * Apply the rotation that maps {@code fromDir} onto {@code toDir} (for opposite vectors an
     * arbitrary perpendicular rotation axis is chosen) to this quaternion and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * The half-vector form stays accurate for nearly antiparallel inputs down to the 180-degree
     * fallback, which is taken when {@code 1 + dot(fromDir, toDir)} is no larger than
     * {@code epsilon}; only there is the perpendicular axis chosen arbitrarily.
     * <p>
     * Valid input: {@code fromDir} must have unit length; {@code toDir} must have unit length;
     * {@code epsilon} must not be negative.
     *
     * @param fromDir the direction to rotate from (must be a unit vector)
     * @param toDir the direction to rotate onto (must be a unit vector)
     * @param epsilon the value of {@code 1 + dot(fromDir, toDir)} at or below which the directions
     *        count as opposite and an arbitrary perpendicular rotation axis is chosen; the overload
     *        without it uses {@code 1e-13}
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat rotateTo(Double3R fromDir, Double3R toDir, double epsilon, @Mutated DoubleQuat dest) {
        Double3Impl fromDirImpl = (Double3Impl) fromDir;
        Double3Impl toDirImpl = (Double3Impl) toDir;
        double fromDirX = fromDirImpl.x;
        double fromDirY = fromDirImpl.y;
        double fromDirZ = fromDirImpl.z;
        double toDirX = toDirImpl.x;
        double toDirY = toDirImpl.y;
        double toDirZ = toDirImpl.z;
        if (!org.joml2.internal.FmaSwitch.ON) return rotateTo_mulAdd(fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ, epsilon, dest);
        double _t0 = java.lang.Math.abs(fromDirX);
        double _t1 = java.lang.Math.abs(fromDirZ);
        double _t4 = fromDirZ + toDirZ;
        double _t5 = fromDirX + toDirX;
        double _t6 = fromDirY + toDirY;
        double _t17 = java.lang.Math.fma(fromDirX, _t6, -(fromDirY * _t5));
        double _t18 = java.lang.Math.fma(fromDirY, _t4, -(fromDirZ * _t6));
        double _t19 = java.lang.Math.fma(fromDirZ, _t5, -(fromDirX * _t4));
        double _t26 = 0.5 * java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t5, _t5, _t6 * _t6));
        double _t29 = java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19)));
        return rotateTo_scd6c6373_1_fma(fromDirY, epsilon, (DoubleQuatImpl) dest, this.x, this.w, this.y, this.z, _t0, _t1, _t0 > _t1 ? -fromDirX : fromDirZ, _t17, _t18, _t19, _t29, _t29 > _t26 ? _t26 : 0.0);
    }

    /**
     * Apply the rotation that maps ({@code fromDirX}, {@code fromDirY}, {@code fromDirZ}) onto
     * ({@code toDirX}, {@code toDirY}, {@code toDirZ}) (for opposite vectors an arbitrary
     * perpendicular rotation axis is chosen) to this quaternion and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * The half-vector form stays accurate for nearly antiparallel inputs down to the 180-degree
     * fallback, which is taken when {@code 1 + dot(fromDir, toDir)} is no larger than
     * {@code epsilon}; only there is the perpendicular axis chosen arbitrarily.
     * <p>
     * Valid input: {@code (fromDirX, fromDirY, fromDirZ)} must have unit length;
     * {@code (toDirX, toDirY, toDirZ)} must have unit length; {@code epsilon} must not be negative.
     *
     * @param fromDirX the {@code x} component of the vector {@code (fromDirX, fromDirY, fromDirZ)}
     * @param fromDirY the {@code y} component of the vector {@code (fromDirX, fromDirY, fromDirZ)}
     * @param fromDirZ the {@code z} component of the vector {@code (fromDirX, fromDirY, fromDirZ)}
     * @param toDirX the {@code x} component of the vector {@code (toDirX, toDirY, toDirZ)}
     * @param toDirY the {@code y} component of the vector {@code (toDirX, toDirY, toDirZ)}
     * @param toDirZ the {@code z} component of the vector {@code (toDirX, toDirY, toDirZ)}
     * @param epsilon the value of {@code 1 + dot(fromDir, toDir)} at or below which the directions
     *        count as opposite and an arbitrary perpendicular rotation axis is chosen; the overload
     *        without it uses {@code 1e-13}
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat rotateTo(double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ, double epsilon, @Mutated DoubleQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateTo_mulAdd(fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ, epsilon, dest);
        double _t0 = java.lang.Math.abs(fromDirX);
        double _t1 = java.lang.Math.abs(fromDirZ);
        double _t4 = fromDirZ + toDirZ;
        double _t5 = fromDirX + toDirX;
        double _t6 = fromDirY + toDirY;
        double _t17 = java.lang.Math.fma(fromDirX, _t6, -(fromDirY * _t5));
        double _t18 = java.lang.Math.fma(fromDirY, _t4, -(fromDirZ * _t6));
        double _t19 = java.lang.Math.fma(fromDirZ, _t5, -(fromDirX * _t4));
        double _t26 = 0.5 * java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t5, _t5, _t6 * _t6));
        double _t29 = java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19)));
        return rotateTo_scd6c6373_1_fma(fromDirY, epsilon, (DoubleQuatImpl) dest, this.x, this.w, this.y, this.z, _t0, _t1, _t0 > _t1 ? -fromDirX : fromDirZ, _t17, _t18, _t19, _t29, _t29 > _t26 ? _t26 : 0.0);
    }

    /** {@code rotateTo} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat rotateTo_mulAdd(double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ, double epsilon, @Mutated DoubleQuat dest) {
        double _t0 = java.lang.Math.abs(fromDirX);
        double _t1 = java.lang.Math.abs(fromDirZ);
        double _t4 = fromDirZ + toDirZ;
        double _t5 = fromDirX + toDirX;
        double _t6 = fromDirY + toDirY;
        double _t17 = fromDirX * _t6 - fromDirY * _t5;
        double _t18 = fromDirY * _t4 - fromDirZ * _t6;
        double _t19 = fromDirZ * _t5 - fromDirX * _t4;
        double _t26 = 0.5 * (_t4 * _t4 + (_t5 * _t5 + _t6 * _t6));
        double _t29 = _t26 * _t26 + (_t17 * _t17 + (_t18 * _t18 + _t19 * _t19));
        return rotateTo_scd6c6373_1_mulAdd(fromDirY, epsilon, (DoubleQuatImpl) dest, this.x, this.w, this.y, this.z, _t0, _t1, _t0 > _t1 ? -fromDirX : fromDirZ, _t17, _t18, _t19, _t29, _t29 > _t26 ? _t26 : 0.0);
    }

    /** Piece 2 of {@code rotateTo}, split to fit the inline budget; reached only through it. */
    private DoubleQuat rotateTo_scd6c6373_1_fma(double fromDirY, double epsilon, DoubleQuatImpl d, double _r0, double _r1, double _r2, double _r3, double _t0, double _t1, double _t16, double _t17, double _t18, double _t19, double _t29, double _t30) {
        double _t35, _t37, _t38, _t39, _t40;
        if (_t30 > epsilon) {
            _t35 = 1.0 / java.lang.Math.sqrt(_t29);
            _t37 = _t35 * _t18;
            _t38 = _t35 * _t17;
            _t39 = _t35 * _t19;
            _t40 = _t35 * _t30;
        } else {
            if (_t0 > _t1) {
                _t35 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(fromDirY, fromDirY, _t16 * _t16));
                _t37 = _t35 * fromDirY;
                _t38 = 0.0;
                _t39 = _t35 * _t16;
                _t40 = 0.0;
            } else {
                _t35 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(fromDirY, fromDirY, _t16 * _t16));
                _t37 = 0.0;
                _t38 = _t35 * -fromDirY;
                _t39 = _t35 * _t16;
                _t40 = 0.0;
            }
        }
        d.x = java.lang.Math.fma(_r0, _t40, _r1 * _t37) + java.lang.Math.fma(_r2, _t38, -(_r3 * _t39));
        d.y = java.lang.Math.fma(_r2, _t40, _r3 * _t37) + java.lang.Math.fma(_r1, _t39, -_r0 * _t38);
        d.z = java.lang.Math.fma(_r0, _t39, _r1 * _t38) + java.lang.Math.fma(_r3, _t40, -(_r2 * _t37));
        d.w = java.lang.Math.fma(_r1, _t40, -_r0 * _t37) - java.lang.Math.fma(_r2, _t39, _r3 * _t38);
        return d;
    }

    /** Piece 2 of {@code rotateTo}, split to fit the inline budget; reached only through it. */
    private DoubleQuat rotateTo_scd6c6373_1_mulAdd(double fromDirY, double epsilon, DoubleQuatImpl d, double _r0, double _r1, double _r2, double _r3, double _t0, double _t1, double _t16, double _t17, double _t18, double _t19, double _t29, double _t30) {
        double _t35, _t37, _t38, _t39, _t40;
        if (_t30 > epsilon) {
            _t35 = 1.0 / java.lang.Math.sqrt(_t29);
            _t37 = _t35 * _t18;
            _t38 = _t35 * _t17;
            _t39 = _t35 * _t19;
            _t40 = _t35 * _t30;
        } else {
            if (_t0 > _t1) {
                _t35 = 1.0 / java.lang.Math.sqrt(fromDirY * fromDirY + _t16 * _t16);
                _t37 = _t35 * fromDirY;
                _t38 = 0.0;
                _t39 = _t35 * _t16;
                _t40 = 0.0;
            } else {
                _t35 = 1.0 / java.lang.Math.sqrt(fromDirY * fromDirY + _t16 * _t16);
                _t37 = 0.0;
                _t38 = _t35 * -fromDirY;
                _t39 = _t35 * _t16;
                _t40 = 0.0;
            }
        }
        d.x = _r0 * _t40 + _r1 * _t37 + (_r2 * _t38 - _r3 * _t39);
        d.y = _r2 * _t40 + _r3 * _t37 + (_r1 * _t39 - _r0 * _t38);
        d.z = _r0 * _t39 + _r1 * _t38 + (_r3 * _t40 - _r2 * _t37);
        d.w = _r1 * _t40 - _r0 * _t37 - (_r2 * _t39 + _r3 * _t38);
        return d;
    }

    /**
     * Rotate this quaternion by {@code angle} radians about the local X axis and store the result
     * in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat rotateX(double angle, @Mutated DoubleQuat dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            double _rd0 = this.x;
            double _rd1 = this.y;
            d.x = java.lang.Math.fma(_rd0, _t1, this.w * _t2);
            d.y = java.lang.Math.fma(_rd1, _t1, this.z * _t2);
            d.z = java.lang.Math.fma(this.z, _t1, -(_rd1 * _t2));
            d.w = java.lang.Math.fma(this.w, _t1, -(_rd0 * _t2));
            return d;
        } else {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            double _rd0 = this.x;
            double _rd1 = this.y;
            d.x = _rd0 * _t1 + this.w * _t2;
            d.y = _rd1 * _t1 + this.z * _t2;
            d.z = this.z * _t1 - _rd1 * _t2;
            d.w = this.w * _t1 - _rd0 * _t2;
            return d;
        }
    }

    /**
     * Apply a rotation of {@code angleX}, {@code angleY} and {@code angleZ} radians about the X, Y
     * and Z axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rx * Ry * Rz}, so a vector is rotated about the fixed Z axis first,
     * then Y, then X), to this quaternion and store the result in {@code dest}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this quaternion and {@code R} is the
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
    public DoubleQuat rotateXYZ(double angleX, double angleY, double angleZ, @Mutated DoubleQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateXYZ_mulAdd(angleX, angleY, angleZ, dest);
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleY;
        double _t2 = 0.5 * angleZ;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.sinWithCos(_t0);
        double _t5 = Math.cosWithSin(_t1);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.sinWithCos(_t2);
        double _t8 = Math.cosWithSin(_t2);
        double _t15 = java.lang.Math.fma(this.y, _t3, this.z * _t4);
        double _t16 = java.lang.Math.fma(this.x, _t3, this.w * _t4);
        double _t17 = java.lang.Math.fma(this.w, _t3, -(this.x * _t4));
        double _t18 = java.lang.Math.fma(this.z, _t3, -(this.y * _t4));
        double _t25 = java.lang.Math.fma(_t15, _t5, _t17 * _t6);
        double _t26 = java.lang.Math.fma(_t16, _t6, _t18 * _t5);
        double _t27 = java.lang.Math.fma(_t16, _t5, _t18 * -_t6);
        double _t28 = java.lang.Math.fma(_t17, _t5, _t15 * -_t6);
        d.x = java.lang.Math.fma(_t25, _t7, _t27 * _t8);
        d.y = java.lang.Math.fma(_t25, _t8, _t27 * -_t7);
        d.z = java.lang.Math.fma(_t26, _t8, _t28 * _t7);
        d.w = java.lang.Math.fma(_t28, _t8, _t26 * -_t7);
        return d;
    }

    /** {@code rotateXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat rotateXYZ_mulAdd(double angleX, double angleY, double angleZ, @Mutated DoubleQuat dest) {
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleY;
        double _t2 = 0.5 * angleZ;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.sinWithCos(_t0);
        double _t5 = Math.cosWithSin(_t1);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.sinWithCos(_t2);
        double _t8 = Math.cosWithSin(_t2);
        double _t15 = this.y * _t3 + this.z * _t4;
        double _t16 = this.x * _t3 + this.w * _t4;
        double _t17 = this.w * _t3 - this.x * _t4;
        double _t18 = this.z * _t3 - this.y * _t4;
        double _t25 = _t15 * _t5 + _t17 * _t6;
        double _t26 = _t16 * _t6 + _t18 * _t5;
        double _t27 = _t16 * _t5 - _t18 * _t6;
        double _t28 = _t17 * _t5 - _t15 * _t6;
        d.x = _t25 * _t7 + _t27 * _t8;
        d.y = _t25 * _t8 - _t27 * _t7;
        d.z = _t26 * _t8 + _t28 * _t7;
        d.w = _t28 * _t8 - _t26 * _t7;
        return d;
    }

    /**
     * Apply a rotation of {@code angleX}, {@code angleZ} and {@code angleY} radians about the X, Z
     * and Y axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rx * Rz * Ry}, so a vector is rotated about the fixed Y axis first,
     * then Z, then X), to this quaternion and store the result in {@code dest}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this quaternion and {@code R} is the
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
    public DoubleQuat rotateXZY(double angleX, double angleZ, double angleY, @Mutated DoubleQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateXZY_mulAdd(angleX, angleZ, angleY, dest);
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleY;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.sinWithCos(_t0);
        double _t5 = Math.cosWithSin(_t1);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t2);
        double _t8 = Math.sinWithCos(_t2);
        double _t15 = java.lang.Math.fma(this.x, _t3, this.w * _t4);
        double _t16 = java.lang.Math.fma(this.y, _t3, this.z * _t4);
        double _t17 = java.lang.Math.fma(this.z, _t3, -(this.y * _t4));
        double _t18 = java.lang.Math.fma(this.w, _t3, -(this.x * _t4));
        double _t25 = java.lang.Math.fma(_t15, _t5, _t16 * _t6);
        double _t26 = java.lang.Math.fma(_t16, _t5, _t15 * -_t6);
        double _t27 = java.lang.Math.fma(_t17, _t5, _t18 * _t6);
        double _t28 = java.lang.Math.fma(_t18, _t5, _t17 * -_t6);
        d.x = java.lang.Math.fma(_t25, _t7, _t27 * -_t8);
        d.y = java.lang.Math.fma(_t26, _t7, _t28 * _t8);
        d.z = java.lang.Math.fma(_t25, _t8, _t27 * _t7);
        d.w = java.lang.Math.fma(_t28, _t7, _t26 * -_t8);
        return d;
    }

    /** {@code rotateXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat rotateXZY_mulAdd(double angleX, double angleZ, double angleY, @Mutated DoubleQuat dest) {
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t0 = 0.5 * angleX;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleY;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.sinWithCos(_t0);
        double _t5 = Math.cosWithSin(_t1);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t2);
        double _t8 = Math.sinWithCos(_t2);
        double _t15 = this.x * _t3 + this.w * _t4;
        double _t16 = this.y * _t3 + this.z * _t4;
        double _t17 = this.z * _t3 - this.y * _t4;
        double _t18 = this.w * _t3 - this.x * _t4;
        double _t25 = _t15 * _t5 + _t16 * _t6;
        double _t26 = _t16 * _t5 - _t15 * _t6;
        double _t27 = _t17 * _t5 + _t18 * _t6;
        double _t28 = _t18 * _t5 - _t17 * _t6;
        d.x = _t25 * _t7 - _t27 * _t8;
        d.y = _t26 * _t7 + _t28 * _t8;
        d.z = _t25 * _t8 + _t27 * _t7;
        d.w = _t28 * _t7 - _t26 * _t8;
        return d;
    }

    /**
     * Rotate this quaternion by {@code angle} radians about the local Y axis and store the result
     * in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat rotateY(double angle, @Mutated DoubleQuat dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            double _rd0 = this.x;
            double _rd1 = this.y;
            d.x = java.lang.Math.fma(_rd0, _t1, -(this.z * _t2));
            d.y = java.lang.Math.fma(_rd1, _t1, this.w * _t2);
            d.z = java.lang.Math.fma(_rd0, _t2, this.z * _t1);
            d.w = java.lang.Math.fma(this.w, _t1, -(_rd1 * _t2));
            return d;
        } else {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            double _rd0 = this.x;
            double _rd1 = this.y;
            d.x = _rd0 * _t1 - this.z * _t2;
            d.y = _rd1 * _t1 + this.w * _t2;
            d.z = _rd0 * _t2 + this.z * _t1;
            d.w = this.w * _t1 - _rd1 * _t2;
            return d;
        }
    }

    /**
     * Apply a rotation of {@code angleY}, {@code angleX} and {@code angleZ} radians about the Y, X
     * and Z axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Ry * Rx * Rz}, so a vector is rotated about the fixed Z axis first,
     * then X, then Y), to this quaternion and store the result in {@code dest}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this quaternion and {@code R} is the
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
    public DoubleQuat rotateYXZ(double angleY, double angleX, double angleZ, @Mutated DoubleQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateYXZ_mulAdd(angleY, angleX, angleZ, dest);
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t0 = 0.5 * angleY;
        double _t1 = 0.5 * angleX;
        double _t2 = 0.5 * angleZ;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.cosWithSin(_t0);
        double _t5 = Math.sinWithCos(_t1);
        double _t6 = Math.cosWithSin(_t1);
        double _t7 = Math.sinWithCos(_t2);
        double _t8 = Math.cosWithSin(_t2);
        double _t15 = java.lang.Math.fma(this.x, _t3, this.z * _t4);
        double _t16 = java.lang.Math.fma(this.y, _t4, this.w * _t3);
        double _t17 = java.lang.Math.fma(this.x, _t4, -(this.z * _t3));
        double _t18 = java.lang.Math.fma(this.w, _t4, -(this.y * _t3));
        double _t25 = java.lang.Math.fma(_t15, _t5, _t16 * _t6);
        double _t26 = java.lang.Math.fma(_t15, _t6, _t16 * -_t5);
        double _t27 = java.lang.Math.fma(_t17, _t6, _t18 * _t5);
        double _t28 = java.lang.Math.fma(_t18, _t6, _t17 * -_t5);
        d.x = java.lang.Math.fma(_t25, _t7, _t27 * _t8);
        d.y = java.lang.Math.fma(_t25, _t8, _t27 * -_t7);
        d.z = java.lang.Math.fma(_t26, _t8, _t28 * _t7);
        d.w = java.lang.Math.fma(_t28, _t8, _t26 * -_t7);
        return d;
    }

    /** {@code rotateYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat rotateYXZ_mulAdd(double angleY, double angleX, double angleZ, @Mutated DoubleQuat dest) {
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t0 = 0.5 * angleY;
        double _t1 = 0.5 * angleX;
        double _t2 = 0.5 * angleZ;
        double _t3 = Math.sinWithCos(_t0);
        double _t4 = Math.cosWithSin(_t0);
        double _t5 = Math.sinWithCos(_t1);
        double _t6 = Math.cosWithSin(_t1);
        double _t7 = Math.sinWithCos(_t2);
        double _t8 = Math.cosWithSin(_t2);
        double _t15 = this.x * _t3 + this.z * _t4;
        double _t16 = this.y * _t4 + this.w * _t3;
        double _t17 = this.x * _t4 - this.z * _t3;
        double _t18 = this.w * _t4 - this.y * _t3;
        double _t25 = _t15 * _t5 + _t16 * _t6;
        double _t26 = _t15 * _t6 - _t16 * _t5;
        double _t27 = _t17 * _t6 + _t18 * _t5;
        double _t28 = _t18 * _t6 - _t17 * _t5;
        d.x = _t25 * _t7 + _t27 * _t8;
        d.y = _t25 * _t8 - _t27 * _t7;
        d.z = _t26 * _t8 + _t28 * _t7;
        d.w = _t28 * _t8 - _t26 * _t7;
        return d;
    }

    /**
     * Apply a rotation of {@code angleY}, {@code angleZ} and {@code angleX} radians about the Y, Z
     * and X axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Ry * Rz * Rx}, so a vector is rotated about the fixed X axis first,
     * then Z, then Y), to this quaternion and store the result in {@code dest}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this quaternion and {@code R} is the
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
    public DoubleQuat rotateYZX(double angleY, double angleZ, double angleX, @Mutated DoubleQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateYZX_mulAdd(angleY, angleZ, angleX, dest);
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t0 = 0.5 * angleY;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleX;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.sinWithCos(_t0);
        double _t5 = Math.sinWithCos(_t1);
        double _t6 = Math.cosWithSin(_t1);
        double _t7 = Math.cosWithSin(_t2);
        double _t8 = Math.sinWithCos(_t2);
        double _t15 = java.lang.Math.fma(this.y, _t3, this.w * _t4);
        double _t16 = java.lang.Math.fma(this.x, _t4, this.z * _t3);
        double _t17 = java.lang.Math.fma(this.x, _t3, -(this.z * _t4));
        double _t18 = java.lang.Math.fma(this.w, _t3, -(this.y * _t4));
        double _t25 = java.lang.Math.fma(_t15, _t5, _t17 * _t6);
        double _t26 = java.lang.Math.fma(_t16, _t6, _t18 * _t5);
        double _t27 = java.lang.Math.fma(_t18, _t6, _t16 * -_t5);
        double _t28 = java.lang.Math.fma(_t15, _t6, _t17 * -_t5);
        d.x = java.lang.Math.fma(_t25, _t7, _t27 * _t8);
        d.y = java.lang.Math.fma(_t26, _t8, _t28 * _t7);
        d.z = java.lang.Math.fma(_t26, _t7, _t28 * -_t8);
        d.w = java.lang.Math.fma(_t27, _t7, _t25 * -_t8);
        return d;
    }

    /** {@code rotateYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat rotateYZX_mulAdd(double angleY, double angleZ, double angleX, @Mutated DoubleQuat dest) {
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t0 = 0.5 * angleY;
        double _t1 = 0.5 * angleZ;
        double _t2 = 0.5 * angleX;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.sinWithCos(_t0);
        double _t5 = Math.sinWithCos(_t1);
        double _t6 = Math.cosWithSin(_t1);
        double _t7 = Math.cosWithSin(_t2);
        double _t8 = Math.sinWithCos(_t2);
        double _t15 = this.y * _t3 + this.w * _t4;
        double _t16 = this.x * _t4 + this.z * _t3;
        double _t17 = this.x * _t3 - this.z * _t4;
        double _t18 = this.w * _t3 - this.y * _t4;
        double _t25 = _t15 * _t5 + _t17 * _t6;
        double _t26 = _t16 * _t6 + _t18 * _t5;
        double _t27 = _t18 * _t6 - _t16 * _t5;
        double _t28 = _t15 * _t6 - _t17 * _t5;
        d.x = _t25 * _t7 + _t27 * _t8;
        d.y = _t26 * _t8 + _t28 * _t7;
        d.z = _t26 * _t7 - _t28 * _t8;
        d.w = _t27 * _t7 - _t25 * _t8;
        return d;
    }

    /**
     * Rotate this quaternion by {@code angle} radians about the local Z axis and store the result
     * in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @param dest the destination
     * @return dest
     */
    public DoubleQuat rotateZ(double angle, @Mutated DoubleQuat dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            double _rd0 = this.x;
            double _rd1 = this.z;
            d.x = java.lang.Math.fma(_rd0, _t1, this.y * _t2);
            d.y = java.lang.Math.fma(this.y, _t1, -(_rd0 * _t2));
            d.z = java.lang.Math.fma(_rd1, _t1, this.w * _t2);
            d.w = java.lang.Math.fma(this.w, _t1, -(_rd1 * _t2));
            return d;
        } else {
            DoubleQuatImpl d = (DoubleQuatImpl) dest;
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            double _rd0 = this.x;
            double _rd1 = this.z;
            d.x = _rd0 * _t1 + this.y * _t2;
            d.y = this.y * _t1 - _rd0 * _t2;
            d.z = _rd1 * _t1 + this.w * _t2;
            d.w = this.w * _t1 - _rd1 * _t2;
            return d;
        }
    }

    /**
     * Apply a rotation of {@code angleZ}, {@code angleX} and {@code angleY} radians about the Z, X
     * and Y axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rz * Rx * Ry}, so a vector is rotated about the fixed Y axis first,
     * then X, then Z), to this quaternion and store the result in {@code dest}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this quaternion and {@code R} is the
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
    public DoubleQuat rotateZXY(double angleZ, double angleX, double angleY, @Mutated DoubleQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateZXY_mulAdd(angleZ, angleX, angleY, dest);
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t0 = 0.5 * angleZ;
        double _t1 = 0.5 * angleX;
        double _t2 = 0.5 * angleY;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.sinWithCos(_t0);
        double _t5 = Math.cosWithSin(_t1);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t2);
        double _t8 = Math.sinWithCos(_t2);
        double _t15 = java.lang.Math.fma(this.x, _t3, this.y * _t4);
        double _t16 = java.lang.Math.fma(this.z, _t3, this.w * _t4);
        double _t17 = java.lang.Math.fma(this.w, _t3, -(this.z * _t4));
        double _t18 = java.lang.Math.fma(this.y, _t3, -(this.x * _t4));
        double _t25 = java.lang.Math.fma(_t15, _t5, _t17 * _t6);
        double _t26 = java.lang.Math.fma(_t16, _t6, _t18 * _t5);
        double _t27 = java.lang.Math.fma(_t16, _t5, _t18 * -_t6);
        double _t28 = java.lang.Math.fma(_t17, _t5, _t15 * -_t6);
        d.x = java.lang.Math.fma(_t25, _t7, _t27 * -_t8);
        d.y = java.lang.Math.fma(_t26, _t7, _t28 * _t8);
        d.z = java.lang.Math.fma(_t25, _t8, _t27 * _t7);
        d.w = java.lang.Math.fma(_t28, _t7, _t26 * -_t8);
        return d;
    }

    /** {@code rotateZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat rotateZXY_mulAdd(double angleZ, double angleX, double angleY, @Mutated DoubleQuat dest) {
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t0 = 0.5 * angleZ;
        double _t1 = 0.5 * angleX;
        double _t2 = 0.5 * angleY;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.sinWithCos(_t0);
        double _t5 = Math.cosWithSin(_t1);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t2);
        double _t8 = Math.sinWithCos(_t2);
        double _t15 = this.x * _t3 + this.y * _t4;
        double _t16 = this.z * _t3 + this.w * _t4;
        double _t17 = this.w * _t3 - this.z * _t4;
        double _t18 = this.y * _t3 - this.x * _t4;
        double _t25 = _t15 * _t5 + _t17 * _t6;
        double _t26 = _t16 * _t6 + _t18 * _t5;
        double _t27 = _t16 * _t5 - _t18 * _t6;
        double _t28 = _t17 * _t5 - _t15 * _t6;
        d.x = _t25 * _t7 - _t27 * _t8;
        d.y = _t26 * _t7 + _t28 * _t8;
        d.z = _t25 * _t8 + _t27 * _t7;
        d.w = _t28 * _t7 - _t26 * _t8;
        return d;
    }

    /**
     * Apply a rotation of {@code angleZ}, {@code angleY} and {@code angleX} radians about the Z, Y
     * and X axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rz * Ry * Rx}, so a vector is rotated about the fixed X axis first,
     * then Y, then Z), to this quaternion and store the result in {@code dest}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this quaternion and {@code R} is the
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
    public DoubleQuat rotateZYX(double angleZ, double angleY, double angleX, @Mutated DoubleQuat dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateZYX_mulAdd(angleZ, angleY, angleX, dest);
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t0 = 0.5 * angleZ;
        double _t1 = 0.5 * angleY;
        double _t2 = 0.5 * angleX;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.sinWithCos(_t0);
        double _t5 = Math.cosWithSin(_t1);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t2);
        double _t8 = Math.sinWithCos(_t2);
        double _t15 = java.lang.Math.fma(this.x, _t3, this.y * _t4);
        double _t16 = java.lang.Math.fma(this.z, _t3, this.w * _t4);
        double _t17 = java.lang.Math.fma(this.w, _t3, -(this.z * _t4));
        double _t18 = java.lang.Math.fma(this.y, _t3, -(this.x * _t4));
        double _t25 = java.lang.Math.fma(_t15, _t6, _t16 * _t5);
        double _t26 = java.lang.Math.fma(_t15, _t5, _t16 * -_t6);
        double _t27 = java.lang.Math.fma(_t18, _t5, _t17 * _t6);
        double _t28 = java.lang.Math.fma(_t17, _t5, _t18 * -_t6);
        d.x = java.lang.Math.fma(_t26, _t7, _t28 * _t8);
        d.y = java.lang.Math.fma(_t25, _t8, _t27 * _t7);
        d.z = java.lang.Math.fma(_t25, _t7, _t27 * -_t8);
        d.w = java.lang.Math.fma(_t28, _t7, _t26 * -_t8);
        return d;
    }

    /** {@code rotateZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat rotateZYX_mulAdd(double angleZ, double angleY, double angleX, @Mutated DoubleQuat dest) {
        DoubleQuatImpl d = (DoubleQuatImpl) dest;
        double _t0 = 0.5 * angleZ;
        double _t1 = 0.5 * angleY;
        double _t2 = 0.5 * angleX;
        double _t3 = Math.cosWithSin(_t0);
        double _t4 = Math.sinWithCos(_t0);
        double _t5 = Math.cosWithSin(_t1);
        double _t6 = Math.sinWithCos(_t1);
        double _t7 = Math.cosWithSin(_t2);
        double _t8 = Math.sinWithCos(_t2);
        double _t15 = this.x * _t3 + this.y * _t4;
        double _t16 = this.z * _t3 + this.w * _t4;
        double _t17 = this.w * _t3 - this.z * _t4;
        double _t18 = this.y * _t3 - this.x * _t4;
        double _t25 = _t15 * _t6 + _t16 * _t5;
        double _t26 = _t15 * _t5 - _t16 * _t6;
        double _t27 = _t18 * _t5 + _t17 * _t6;
        double _t28 = _t17 * _t5 - _t18 * _t6;
        d.x = _t26 * _t7 + _t28 * _t8;
        d.y = _t25 * _t8 + _t27 * _t7;
        d.z = _t25 * _t7 - _t27 * _t8;
        d.w = _t28 * _t7 - _t26 * _t8;
        return d;
    }

    /**
     * Transform {@code v} by this quaternion and store the result in {@code dest}.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param v the vector to transform
     * @param dest the destination
     * @return dest
     */
    public Double3 transform(Double3R v, @Mutated Double3 dest) {
        Double3Impl vImpl = (Double3Impl) v;
        double vX = vImpl.x;
        double vY = vImpl.y;
        double vZ = vImpl.z;
        if (!org.joml2.internal.FmaSwitch.ON) return transform_mulAdd(vX, vY, vZ, dest);
        Double3Impl d = (Double3Impl) dest;
        double _t9 = 2.0 * java.lang.Math.fma(this.x, vY, -(this.y * vX));
        double _t10 = 2.0 * java.lang.Math.fma(this.z, vX, -(this.x * vZ));
        double _t11 = 2.0 * java.lang.Math.fma(this.y, vZ, -(this.z * vY));
        d.x = java.lang.Math.fma(this.y, _t9, java.lang.Math.fma(-this.z, _t10, java.lang.Math.fma(this.w, _t11, vX)));
        d.y = java.lang.Math.fma(this.z, _t11, java.lang.Math.fma(-this.x, _t9, java.lang.Math.fma(this.w, _t10, vY)));
        d.z = java.lang.Math.fma(this.x, _t10, java.lang.Math.fma(-this.y, _t11, java.lang.Math.fma(this.w, _t9, vZ)));
        return d;
    }

    /**
     * Transform ({@code vX}, {@code vY}, {@code vZ}) by this quaternion and store the result in
     * {@code dest}.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ)}
     * @param dest the destination
     * @return dest
     */
    public Double3 transform(double vX, double vY, double vZ, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return transform_mulAdd(vX, vY, vZ, dest);
        Double3Impl d = (Double3Impl) dest;
        double _t9 = 2.0 * java.lang.Math.fma(this.x, vY, -(this.y * vX));
        double _t10 = 2.0 * java.lang.Math.fma(this.z, vX, -(this.x * vZ));
        double _t11 = 2.0 * java.lang.Math.fma(this.y, vZ, -(this.z * vY));
        d.x = java.lang.Math.fma(this.y, _t9, java.lang.Math.fma(-this.z, _t10, java.lang.Math.fma(this.w, _t11, vX)));
        d.y = java.lang.Math.fma(this.z, _t11, java.lang.Math.fma(-this.x, _t9, java.lang.Math.fma(this.w, _t10, vY)));
        d.z = java.lang.Math.fma(this.x, _t10, java.lang.Math.fma(-this.y, _t11, java.lang.Math.fma(this.w, _t9, vZ)));
        return d;
    }

    /** {@code transform} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 transform_mulAdd(double vX, double vY, double vZ, @Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t9 = 2.0 * (this.x * vY - this.y * vX);
        double _t10 = 2.0 * (this.z * vX - this.x * vZ);
        double _t11 = 2.0 * (this.y * vZ - this.z * vY);
        d.x = this.y * _t9 + (this.w * _t11 + vX - this.z * _t10);
        d.y = this.z * _t11 + (this.w * _t10 + vY - this.x * _t9);
        d.z = this.x * _t10 + (this.w * _t9 + vZ - this.y * _t11);
        return d;
    }

    /**
     * Transform {@code v} by the inverse of this quaternion and store the result in {@code dest}.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param v the vector to transform
     * @param dest the destination
     * @return dest
     */
    public Double3 transformInverse(Double3R v, @Mutated Double3 dest) {
        Double3Impl vImpl = (Double3Impl) v;
        double vX = vImpl.x;
        double vY = vImpl.y;
        double vZ = vImpl.z;
        if (!org.joml2.internal.FmaSwitch.ON) return transformInverse_mulAdd(vX, vY, vZ, dest);
        Double3Impl d = (Double3Impl) dest;
        double _t9 = 2.0 * java.lang.Math.fma(this.x, vZ, -(this.z * vX));
        double _t10 = 2.0 * java.lang.Math.fma(this.y, vX, -(this.x * vY));
        double _t11 = 2.0 * java.lang.Math.fma(this.z, vY, -(this.y * vZ));
        d.x = java.lang.Math.fma(this.z, _t9, java.lang.Math.fma(-this.y, _t10, java.lang.Math.fma(this.w, _t11, vX)));
        d.y = java.lang.Math.fma(this.x, _t10, java.lang.Math.fma(-this.z, _t11, java.lang.Math.fma(this.w, _t9, vY)));
        d.z = java.lang.Math.fma(this.y, _t11, java.lang.Math.fma(-this.x, _t9, java.lang.Math.fma(this.w, _t10, vZ)));
        return d;
    }

    /**
     * Transform ({@code vX}, {@code vY}, {@code vZ}) by the inverse of this quaternion and store
     * the result in {@code dest}.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ)}
     * @param dest the destination
     * @return dest
     */
    public Double3 transformInverse(double vX, double vY, double vZ, @Mutated Double3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return transformInverse_mulAdd(vX, vY, vZ, dest);
        Double3Impl d = (Double3Impl) dest;
        double _t9 = 2.0 * java.lang.Math.fma(this.x, vZ, -(this.z * vX));
        double _t10 = 2.0 * java.lang.Math.fma(this.y, vX, -(this.x * vY));
        double _t11 = 2.0 * java.lang.Math.fma(this.z, vY, -(this.y * vZ));
        d.x = java.lang.Math.fma(this.z, _t9, java.lang.Math.fma(-this.y, _t10, java.lang.Math.fma(this.w, _t11, vX)));
        d.y = java.lang.Math.fma(this.x, _t10, java.lang.Math.fma(-this.z, _t11, java.lang.Math.fma(this.w, _t9, vY)));
        d.z = java.lang.Math.fma(this.y, _t11, java.lang.Math.fma(-this.x, _t9, java.lang.Math.fma(this.w, _t10, vZ)));
        return d;
    }

    /** {@code transformInverse} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 transformInverse_mulAdd(double vX, double vY, double vZ, @Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        double _t9 = 2.0 * (this.x * vZ - this.z * vX);
        double _t10 = 2.0 * (this.y * vX - this.x * vY);
        double _t11 = 2.0 * (this.z * vY - this.y * vZ);
        d.x = this.z * _t9 + (this.w * _t11 + vX - this.y * _t10);
        d.y = this.x * _t10 + (this.w * _t9 + vY - this.z * _t11);
        d.z = this.y * _t11 + (this.w * _t10 + vZ - this.x * _t9);
        return d;
    }

    public double x() { return this.x; }
    public double y() { return this.y; }
    public double z() { return this.z; }
    public double w() { return this.w; }

    @Override public String toString() {
        return "DoubleQuat(" + this.x + ", " + this.y + ", " + this.z + ", " + this.w + ")";
    }

    @Override public boolean equals(@org.jspecify.annotations.Nullable Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof DoubleQuatImpl)) return false;
        DoubleQuatImpl o = (DoubleQuatImpl) obj;
        return Double.doubleToLongBits(x) == Double.doubleToLongBits(o.x)
            && Double.doubleToLongBits(y) == Double.doubleToLongBits(o.y)
            && Double.doubleToLongBits(z) == Double.doubleToLongBits(o.z)
            && Double.doubleToLongBits(w) == Double.doubleToLongBits(o.w);
    }

    @Override public int hashCode() {
        int h = 1;
        h = 31 * h + (int) (Double.doubleToLongBits(x) ^ Double.doubleToLongBits(x) >>> 32);
        h = 31 * h + (int) (Double.doubleToLongBits(y) ^ Double.doubleToLongBits(y) >>> 32);
        h = 31 * h + (int) (Double.doubleToLongBits(z) ^ Double.doubleToLongBits(z) >>> 32);
        h = 31 * h + (int) (Double.doubleToLongBits(w) ^ Double.doubleToLongBits(w) >>> 32);
        return h;
    }

    @Override public boolean isFinite() {
        return Double.isFinite(x)
            && Double.isFinite(y)
            && Double.isFinite(z)
            && Double.isFinite(w);
    }

    @Override public boolean isNaN() {
        return Double.isNaN(x)
            || Double.isNaN(y)
            || Double.isNaN(z)
            || Double.isNaN(w);
    }

    @Override public boolean equalsEpsilon(DoubleQuatR other, double epsilon) {
        DoubleQuatImpl otherImpl = (DoubleQuatImpl) other;
        return java.lang.Math.abs(x - otherImpl.x) <= epsilon
            && java.lang.Math.abs(y - otherImpl.y) <= epsilon
            && java.lang.Math.abs(z - otherImpl.z) <= epsilon
            && java.lang.Math.abs(w - otherImpl.w) <= epsilon;
    }

    public double[] store(@Mutated double[] dest, int offset) {
        dest[offset] = this.x;
        dest[offset + 1] = this.y;
        dest[offset + 2] = this.z;
        dest[offset + 3] = this.w;
        return dest;
    }

    @Mutated public DoubleQuat load(double[] src, int offset) {
        this.x = src[offset];
        this.y = src[offset + 1];
        this.z = src[offset + 2];
        this.w = src[offset + 3];
        return this;
    }

    public DoubleBuffer store(@Mutated DoubleBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, buf.position(), buf);
    }

    public DoubleBuffer storeAbsolute(int index, @Mutated DoubleBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, index, buf);
    }

    public DoubleBuffer storeRelative(@Mutated DoubleBuffer buf) {
        if (buf.remaining() < 4) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeAbsolute(this, pos, buf);
        buf.position(pos + 4);
        return buf;
    }

    @Mutated public DoubleQuat load(DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(this, buf.position(), buf);
    }

    @Mutated public DoubleQuat loadAbsolute(int index, DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(this, index, buf);
    }

    @Mutated public DoubleQuat loadRelative(DoubleBuffer buf) {
        if (buf.remaining() < 4) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadAbsolute(this, pos, buf);
        buf.position(pos + 4);
        return this;
    }

    public ByteBuffer store(@Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, buf.position(), buf);
    }

    public ByteBuffer storeAbsolute(int index, @Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, index, buf);
    }

    public ByteBuffer storeRelative(@Mutated ByteBuffer buf) {
        if (buf.remaining() < 32) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeAbsolute(this, pos, buf);
        buf.position(pos + 32);
        return buf;
    }

    @Mutated public DoubleQuat load(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(this, buf.position(), buf);
    }

    @Mutated public DoubleQuat loadAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(this, index, buf);
    }

    @Mutated public DoubleQuat loadRelative(ByteBuffer buf) {
        if (buf.remaining() < 32) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadAbsolute(this, pos, buf);
        buf.position(pos + 32);
        return this;
    }

    public DoubleQuat storeUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeUnsafe(this, address);
    }

    @Mutated public DoubleQuat loadUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadUnsafe(this, address);
    }

    public MemorySegment store(@Mutated MemorySegment dest) { return StoreLoad.SEG_OPS.store(this, 0L, dest); }

    public MemorySegment store(long offset, @Mutated MemorySegment dest) {
        return StoreLoad.SEG_OPS.store(this, offset, dest);
    }

    @Mutated public DoubleQuat load(MemorySegment src) { return StoreLoad.SEG_OPS.load(this, 0L, src); }

    @Mutated public DoubleQuat load(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.load(this, offset, src);
    }

    public float[] store(@Mutated float[] dest, int offset) {
        dest[offset] = (float) this.x;
        dest[offset + 1] = (float) this.y;
        dest[offset + 2] = (float) this.z;
        dest[offset + 3] = (float) this.w;
        return dest;
    }

    @Mutated public DoubleQuat load(float[] src, int offset) {
        this.x = src[offset];
        this.y = src[offset + 1];
        this.z = src[offset + 2];
        this.w = src[offset + 3];
        return this;
    }

    public FloatBuffer store(@Mutated FloatBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, buf.position(), buf);
    }

    public FloatBuffer storeAbsolute(int index, @Mutated FloatBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, index, buf);
    }

    public FloatBuffer storeRelative(@Mutated FloatBuffer buf) {
        if (buf.remaining() < 4) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeAbsolute(this, pos, buf);
        buf.position(pos + 4);
        return buf;
    }

    @Mutated public DoubleQuat load(FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(this, buf.position(), buf);
    }

    @Mutated public DoubleQuat loadAbsolute(int index, FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(this, index, buf);
    }

    @Mutated public DoubleQuat loadRelative(FloatBuffer buf) {
        if (buf.remaining() < 4) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadAbsolute(this, pos, buf);
        buf.position(pos + 4);
        return this;
    }

    public ByteBuffer storeFloat(@Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeFloatAbsolute(this, buf.position(), buf);
    }

    public ByteBuffer storeFloatAbsolute(int index, @Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeFloatAbsolute(this, index, buf);
    }

    public ByteBuffer storeFloatRelative(@Mutated ByteBuffer buf) {
        if (buf.remaining() < 16) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeFloatAbsolute(this, pos, buf);
        buf.position(pos + 16);
        return buf;
    }

    @Mutated public DoubleQuat loadFloat(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadFloatAbsolute(this, buf.position(), buf);
    }

    @Mutated public DoubleQuat loadFloatAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadFloatAbsolute(this, index, buf);
    }

    @Mutated public DoubleQuat loadFloatRelative(ByteBuffer buf) {
        if (buf.remaining() < 16) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadFloatAbsolute(this, pos, buf);
        buf.position(pos + 16);
        return this;
    }

    public DoubleQuat storeFloatUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeFloatUnsafe(this, address);
    }

    @Mutated public DoubleQuat loadFloatUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadFloatUnsafe(this, address);
    }

    public MemorySegment storeFloat(@Mutated MemorySegment dest) { return StoreLoad.SEG_OPS.storeFloat(this, 0L, dest); }

    public MemorySegment storeFloat(long offset, @Mutated MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeFloat(this, offset, dest);
    }

    @Mutated public DoubleQuat loadFloat(MemorySegment src) { return StoreLoad.SEG_OPS.loadFloat(this, 0L, src); }

    @Mutated public DoubleQuat loadFloat(long offset, MemorySegment src) {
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
     * The angle between two unit quaternions a and b from s = |a+b|^2, clamped to [0, 4]:
     * 2 asin(|a-b|/2) up to pi/2 and pi - 2 asin(|a+b|/2) beyond, so asin always sees an
     * argument of at most sqrt(2)/2 and the angle stays accurate at both ends.
     */
    private static double quatArcAngle(double s) {
        double d = 4.0 - s;
        return s > d ? 2.0 * Math.asin(0.5 * java.lang.Math.sqrt(d)) : Math.PI - 2.0 * Math.asin(0.5 * java.lang.Math.sqrt(s));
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
