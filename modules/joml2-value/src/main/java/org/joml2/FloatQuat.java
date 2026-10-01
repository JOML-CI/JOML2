// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2;

import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.DoubleBuffer;
import org.joml2.internal.unsafe.HeapSegments;
import static org.joml2.internal.unsafe.UnsafeOpsHolder.U;
import java.nio.ByteOrder;
import org.joml2.internal.unsafe.UnsafeCopy;
import static org.joml2.internal.unsafe.VirtualMemoryHolder.virtualMemory;

/**
 * Immutable quaternion of single-precision {@code float} components, declared as a value record.
 * <p>
 * Operations leave their operands unchanged. If the result equals an operand, JOML may return that
 * operand. Value records have no identity and the JVM may flatten them.
 * <p>
 * A rotation is a unit quaternion. The operations that apply this quaternion as a rotation - the
 * transforms, the matrix conversions, the Euler angles, {@code angleTo} and {@code rotateTowards} -
 * assume unit length and do not divide it out. A value that has drifted from unit length (after
 * many multiplications, say) gives wrong results rather than an error: {@code normalize} it first.
 * <p>
 * {@code equals} compares component bits using {@code Float.floatToIntBits}. It distinguishes
 * {@code 0.0} from {@code -0.0} and treats all NaNs as equal. {@code hashCode} uses the same bit
 * patterns.
 * <p>
 * {@code equalsEpsilon} checks each component against the tolerance. A NaN never matches. Even
 * equal infinities fail this test because {@code Inf - Inf} is NaN. An infinity matches a finite
 * value only if {@code epsilon} is infinite.
 *
 * @param x the {@code x} component
 * @param y the {@code y} component
 * @param z the {@code z} component
 * @param w the {@code w} component
 */
@jdk.internal.vm.annotation.LooselyConsistentValue
public value record FloatQuat(float x, float y, float z, float w) {
    /** Bytes per value in the default {@code store}/{@code load} layout. */
    public static final int BYTES = 16;

    /** The zero quaternion (all components 0). */
    public static final FloatQuat ZERO = new FloatQuat(0, 0, 0, 0);

    /** The identity quaternion. */
    public static final FloatQuat IDENTITY = new FloatQuat();

    /**
     * Canonical constructor.
     * <p>
     * Valid input: any value, including NaN and infinities.
     *
     * @param x the {@code x} component
     * @param y the {@code y} component
     * @param z the {@code z} component
     * @param w the {@code w} component
     */
    public FloatQuat(float x, float y, float z, float w) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.w = w;
    }

    /**
     * Create a new instance initialized to the identity.
     * <p>
     * Valid input: no input required.
     */
    public FloatQuat() {
        this(0, 0, 0, 1);
    }

    /**
     * Create an array of {@code length} elements and fill it with {@link #ZERO}.
     * <p>
     * To store elements inline, run with
     * {@code --add-exports java.base/jdk.internal.value=org.joml2} (use {@code ALL-UNNAMED} on the
     * classpath). If the JDK's flat array factory is unavailable, this method fills a regular array
     * instead. Flat arrays store values directly, so reading an element needs no pointer lookup and
     * writing one allocates no object. Storing {@code null} throws {@link NullPointerException}.
     * Synchronize concurrent reads and writes to the same element. Otherwise a reader can see a mix
     * of old and new components.
     * <p>
     * Valid input: {@code length} must not be negative.
     *
     * @param length the number of elements
     * @return the new array
     * @throws NegativeArraySizeException if {@code length} is negative
     */
    public static FloatQuat[] newArray(int length) {
        return (FloatQuat[]) org.joml2.internal.value.FlatArrays.newArray(FloatQuat.class, length, ZERO);
    }

    /**
     * Create an array of {@code length} elements and fill it with {@code init}.
     * <p>
     * To store elements inline, run with
     * {@code --add-exports java.base/jdk.internal.value=org.joml2} (use {@code ALL-UNNAMED} on the
     * classpath). If the JDK's flat array factory is unavailable, this method fills a regular array
     * instead. Flat arrays store values directly, so reading an element needs no pointer lookup and
     * writing one allocates no object. Storing {@code null} throws {@link NullPointerException}.
     * Synchronize concurrent reads and writes to the same element. Otherwise a reader can see a mix
     * of old and new components.
     * <p>
     * Valid input: {@code length} must not be negative.
     *
     * @param length the number of elements
     * @param init the initial value of each element
     * @return the new array
     * @throws NullPointerException if {@code init} is null
     * @throws NegativeArraySizeException if {@code length} is negative
     */
    public static FloatQuat[] newArray(int length, FloatQuat init) {
        return (FloatQuat[]) org.joml2.internal.value.FlatArrays.newArray(FloatQuat.class, length, init);
    }

    /** {@return the {@code x} component} <p>Valid input: any value, including NaN and infinities. */
    public float x() { return x; }

    /** {@return the {@code y} component} <p>Valid input: any value, including NaN and infinities. */
    public float y() { return y; }

    /** {@return the {@code z} component} <p>Valid input: any value, including NaN and infinities. */
    public float z() { return z; }

    /** {@return the {@code w} component} <p>Valid input: any value, including NaN and infinities. */
    public float w() { return w; }

    /**
     * Create a rotation uniformly distributed over all rotations, drawing the 3 samples of
     * {@code makeUniformRotation} from {@code rng}, each with {@code rng.nextFloat()}, in parameter
     * order.
     * <p>
     * Valid input: any value.
     *
     * @param rng the random number generator to draw the 3 samples from
     * @return the resulting quaternion
     */
    public static FloatQuat makeRandomRotation(java.util.Random rng) {
        return makeUniformRotation(rng.nextFloat(), rng.nextFloat(), rng.nextFloat());
    }

    /**
     * Invert this quaternion.
     * <p>
     * Valid input: this quaternion must be non-zero.
     *
     * @return the resulting quaternion
     */
    public FloatQuat invert() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t3_inv = 1.0f / java.lang.Math.fma(this.w, this.w, java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y)));
            return new FloatQuat(this.x * -_t3_inv, this.y * -_t3_inv, this.z * -_t3_inv, this.w * _t3_inv);
        } else {
            float _t3_inv = 1.0f / (this.w * this.w + (this.z * this.z + (this.x * this.x + this.y * this.y)));
            return new FloatQuat(this.x * -_t3_inv, this.y * -_t3_inv, this.z * -_t3_inv, this.w * _t3_inv);
        }
    }

    /**
     * Compute the inverse of the product of this quaternion and {@code other} as
     * {@code (this * other)^-1}.
     * <p>
     * Valid input: this quaternion must be non-zero; {@code other} must be non-zero.
     *
     * @param other the right factor of the product
     * @return the resulting quaternion
     */
    public FloatQuat invertProduct(FloatQuat other) {
        float otherX = other.x;
        float otherY = other.y;
        float otherZ = other.z;
        float otherW = other.w;
        if (!org.joml2.internal.FmaSwitch.ON) return invertProduct_mulAdd(otherX, otherY, otherZ, otherW);
        float _t20 = java.lang.Math.fma(otherX, this.w, otherW * this.x) + java.lang.Math.fma(otherZ, this.y, -(otherY * this.z));
        float _t21 = java.lang.Math.fma(otherW, this.w, -otherX * this.x) - java.lang.Math.fma(otherY, this.y, otherZ * this.z);
        float _t22 = java.lang.Math.fma(otherY, this.x, otherZ * this.w) + java.lang.Math.fma(otherW, this.z, -otherX * this.y);
        float _t23 = java.lang.Math.fma(otherX, this.z, otherW * this.y) + java.lang.Math.fma(otherY, this.w, -(otherZ * this.x));
        float _t27_inv = 1.0f / java.lang.Math.fma(_t21, _t21, java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t23, _t23, _t20 * _t20)));
        return new FloatQuat(_t20 * -_t27_inv, _t23 * -_t27_inv, _t22 * -_t27_inv, _t21 * _t27_inv);
    }

    /**
     * Compute the inverse of the product of this quaternion and ({@code otherX}, {@code otherY},
     * {@code otherZ}, {@code otherW}).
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
     * @return the resulting quaternion
     */
    public FloatQuat invertProduct(float otherX, float otherY, float otherZ, float otherW) {
        if (!org.joml2.internal.FmaSwitch.ON) return invertProduct_mulAdd(otherX, otherY, otherZ, otherW);
        float _t20 = java.lang.Math.fma(otherX, this.w, otherW * this.x) + java.lang.Math.fma(otherZ, this.y, -(otherY * this.z));
        float _t21 = java.lang.Math.fma(otherW, this.w, -otherX * this.x) - java.lang.Math.fma(otherY, this.y, otherZ * this.z);
        float _t22 = java.lang.Math.fma(otherY, this.x, otherZ * this.w) + java.lang.Math.fma(otherW, this.z, -otherX * this.y);
        float _t23 = java.lang.Math.fma(otherX, this.z, otherW * this.y) + java.lang.Math.fma(otherY, this.w, -(otherZ * this.x));
        float _t27_inv = 1.0f / java.lang.Math.fma(_t21, _t21, java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t23, _t23, _t20 * _t20)));
        return new FloatQuat(_t20 * -_t27_inv, _t23 * -_t27_inv, _t22 * -_t27_inv, _t21 * _t27_inv);
    }

    /** {@code invertProduct} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatQuat invertProduct_mulAdd(float otherX, float otherY, float otherZ, float otherW) {
        float _t20 = otherX * this.w + otherW * this.x + (otherZ * this.y - otherY * this.z);
        float _t21 = otherW * this.w - otherX * this.x - (otherY * this.y + otherZ * this.z);
        float _t22 = otherY * this.x + otherZ * this.w + (otherW * this.z - otherX * this.y);
        float _t23 = otherX * this.z + otherW * this.y + (otherY * this.w - otherZ * this.x);
        float _t27_inv = 1.0f / (_t21 * _t21 + (_t22 * _t22 + (_t23 * _t23 + _t20 * _t20)));
        return new FloatQuat(_t20 * -_t27_inv, _t23 * -_t27_inv, _t22 * -_t27_inv, _t21 * _t27_inv);
    }

    /**
     * Add {@code other} to this quaternion.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the quaternion to add
     * @return the resulting quaternion
     */
    public FloatQuat add(FloatQuat other) {
        float otherX = other.x;
        float otherY = other.y;
        float otherZ = other.z;
        float otherW = other.w;
        return new FloatQuat(otherX + this.x, otherY + this.y, otherZ + this.z, otherW + this.w);
    }

    /**
     * Add ({@code otherX}, {@code otherY}, {@code otherZ}, {@code otherW}) to this quaternion.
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
     * @return the resulting quaternion
     */
    public FloatQuat add(float otherX, float otherY, float otherZ, float otherW) {
        return new FloatQuat(otherX + this.x, otherY + this.y, otherZ + this.z, otherW + this.w);
    }

    /**
     * Multiply each component of this quaternion by {@code scalar}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param scalar the factor to multiply each component by
     * @return the resulting quaternion
     */
    public FloatQuat mul(float scalar) {
        return new FloatQuat(scalar * this.x, scalar * this.y, scalar * this.z, scalar * this.w);
    }

    /**
     * Negate this quaternion.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the resulting quaternion
     */
    public FloatQuat negate() {
        return new FloatQuat(-this.x, -this.y, -this.z, -this.w);
    }

    /**
     * Subtract {@code other} from this quaternion.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the quaternion to subtract
     * @return the resulting quaternion
     */
    public FloatQuat sub(FloatQuat other) {
        float otherX = other.x;
        float otherY = other.y;
        float otherZ = other.z;
        float otherW = other.w;
        return new FloatQuat(this.x - otherX, this.y - otherY, this.z - otherZ, this.w - otherW);
    }

    /**
     * Subtract ({@code otherX}, {@code otherY}, {@code otherZ}, {@code otherW}) from this
     * quaternion.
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
     * @return the resulting quaternion
     */
    public FloatQuat sub(float otherX, float otherY, float otherZ, float otherW) {
        return new FloatQuat(this.x - otherX, this.y - otherY, this.z - otherZ, this.w - otherW);
    }

    /**
     * Create the unit quaternion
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
     * @return the resulting quaternion
     */
    public static FloatQuat makeUniformRotation(float u1, float u2, float u3) {
        float _t0 = (float) java.lang.Math.sqrt(u1);
        float _t1 = u2 * 6.2831855f;
        float _t3 = u3 * 6.2831855f;
        float _t4 = (float) java.lang.Math.sqrt(1.0f - u1);
        return new FloatQuat(Math.sinWithCos(_t1) * _t4, Math.cosWithSin(_t1) * _t4, Math.sinWithCos(_t3) * _t0, Math.cosWithSin(_t3) * _t0);
    }

    /**
     * Convert this quaternion to {@code double} precision, returning the result as a new instance.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return a new {@code DoubleQuat} holding the result
     */
    public DoubleQuat toDouble() {
        return new DoubleQuat(this.x, this.y, this.z, this.w);
    }

    /**
     * Create the rotation (real) part of the unit dual quaternion {@code dq}.
     * <p>
     * Valid input: {@code dq} must be a unit dual quaternion.
     *
     * @param dq the dual quaternion to convert
     * @return the resulting quaternion
     */
    public static FloatQuat makeFromDualQuat(FloatDualQuat dq) {
        float dqRX = dq.rX();
        float dqRY = dq.rY();
        float dqRZ = dq.rZ();
        float dqRW = dq.rW();
        return new FloatQuat(dqRX, dqRY, dqRZ, dqRW);
    }

    /**
     * Create the rotation (real) part of the unit dual quaternion ({@code dqRX}, {@code dqRY},
     * {@code dqRZ}, {@code dqRW}, {@code dqDX}, {@code dqDY}, {@code dqDZ}, {@code dqDW}).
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
     * @return the resulting quaternion
     */
    public static FloatQuat makeFromDualQuat(float dqRX, float dqRY, float dqRZ, float dqRW, float dqDX, float dqDY, float dqDZ, float dqDW) {
        return new FloatQuat(dqRX, dqRY, dqRZ, dqRW);
    }

    /**
     * Create the rotation represented by the given matrix. The rotation block must be orthonormal
     * with determinant +1. Scale or shear can change the angle. Use {@code getNormalizedRotation}
     * to remove scale first.
     * <p>
     * Valid input: {@code m} must be a rotation matrix.
     *
     * @param m the matrix to convert
     * @return the resulting quaternion
     */
    public static FloatQuat makeFromMatrix(Float3x3 m) {
        float _m_m00 = m.m00();
        float _m_m11 = m.m11();
        float _t0 = _m_m00 + _m_m11;
        float _m_m22 = m.m22();
        float _t10 = _m_m22 + _t0;
        float _t14 = 1.0f + _t10;
        float _t15 = 1.0f + (_m_m00 - (_m_m11 + _m_m22));
        float _t16 = 1.0f + (_m_m11 - (_m_m00 + _m_m22));
        float _t17 = 1.0f + (_m_m22 - _t0);
        float _m_m21 = m.m21();
        float _m_m12 = m.m12();
        float _m_m01 = m.m01();
        float _m_m10 = m.m10();
        float _m_m02 = m.m02();
        float _m_m20 = m.m20();
        return makeFromMatrix_s6b8df64f_1(m, _m_m21 - _m_m12, _m_m01 + _m_m10, _m_m02 + _m_m20, _m_m02 - _m_m20, _m_m12 + _m_m21, _m_m10 - _m_m01, _t10, _t14, _t15, _t16, _t17, 0.5f / (float) java.lang.Math.sqrt(_t14), 0.5f / (float) java.lang.Math.sqrt(_t16), 0.5f / (float) java.lang.Math.sqrt(_t17), 0.5f / (float) java.lang.Math.sqrt(_t15));
    }

    /** Piece 2 of {@code makeFromMatrix}, split to fit the inline budget; reached only through it. */
    private static FloatQuat makeFromMatrix_s6b8df64f_1(Float3x3 m, float _t1, float _t4, float _t6, float _t7, float _t8, float _t9, float _t10, float _t14, float _t15, float _t16, float _t17, float _sp0, float _sp1, float _sp2, float _sp3) {
        float _sfx0, _sfx1, _sfx2, _sfx3;
        if (_t10 > 0.0f) {
            _sfx0 = _sp0 * _t1;
            _sfx1 = _sp0 * _t7;
            _sfx2 = _sp0 * _t9;
            _sfx3 = 0.5f * (float) java.lang.Math.sqrt(_t14);
        } else {
            float _m_m11 = m.m11();
            float _m_m22 = m.m22();
            if (m.m00() > Math.max(_m_m11, _m_m22)) {
                _sfx0 = 0.5f * (float) java.lang.Math.sqrt(_t15);
                _sfx1 = _sp3 * _t4;
                _sfx2 = _sp3 * _t6;
                _sfx3 = _sp3 * _t1;
            } else {
                if (_m_m11 > _m_m22) {
                    _sfx0 = _sp1 * _t4;
                    _sfx1 = 0.5f * (float) java.lang.Math.sqrt(_t16);
                    _sfx2 = _sp1 * _t8;
                    _sfx3 = _sp1 * _t7;
                } else {
                    _sfx0 = _sp2 * _t6;
                    _sfx1 = _sp2 * _t8;
                    _sfx2 = 0.5f * (float) java.lang.Math.sqrt(_t17);
                    _sfx3 = _sp2 * _t9;
                }
            }
        }
        return new FloatQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /**
     * Create the rotation represented by the given matrix. The rotation block must be orthonormal
     * with determinant +1. Scale or shear can change the angle. Use {@code getNormalizedRotation}
     * to remove scale first.
     * <p>
     * Valid input: {@code m} must be a rigid transformation (a rotation with any translation).
     *
     * @param m the matrix to convert
     * @return the resulting quaternion
     */
    public static FloatQuat makeFromMatrix(Float3x4 m) {
        float _m_m00 = m.m00();
        float _m_m11 = m.m11();
        float _t0 = _m_m00 + _m_m11;
        float _m_m22 = m.m22();
        float _t10 = _m_m22 + _t0;
        float _t14 = 1.0f + _t10;
        float _t15 = 1.0f + (_m_m00 - (_m_m11 + _m_m22));
        float _t16 = 1.0f + (_m_m11 - (_m_m00 + _m_m22));
        float _t17 = 1.0f + (_m_m22 - _t0);
        float _m_m21 = m.m21();
        float _m_m12 = m.m12();
        float _m_m01 = m.m01();
        float _m_m10 = m.m10();
        float _m_m02 = m.m02();
        float _m_m20 = m.m20();
        return makeFromMatrix_s69dd4b8e_1(m, _m_m21 - _m_m12, _m_m01 + _m_m10, _m_m02 + _m_m20, _m_m02 - _m_m20, _m_m12 + _m_m21, _m_m10 - _m_m01, _t10, _t14, _t15, _t16, _t17, 0.5f / (float) java.lang.Math.sqrt(_t14), 0.5f / (float) java.lang.Math.sqrt(_t16), 0.5f / (float) java.lang.Math.sqrt(_t17), 0.5f / (float) java.lang.Math.sqrt(_t15));
    }

    /** Piece 2 of {@code makeFromMatrix}, split to fit the inline budget; reached only through it. */
    private static FloatQuat makeFromMatrix_s69dd4b8e_1(Float3x4 m, float _t1, float _t4, float _t6, float _t7, float _t8, float _t9, float _t10, float _t14, float _t15, float _t16, float _t17, float _sp0, float _sp1, float _sp2, float _sp3) {
        float _sfx0, _sfx1, _sfx2, _sfx3;
        if (_t10 > 0.0f) {
            _sfx0 = _sp0 * _t1;
            _sfx1 = _sp0 * _t7;
            _sfx2 = _sp0 * _t9;
            _sfx3 = 0.5f * (float) java.lang.Math.sqrt(_t14);
        } else {
            float _m_m11 = m.m11();
            float _m_m22 = m.m22();
            if (m.m00() > Math.max(_m_m11, _m_m22)) {
                _sfx0 = 0.5f * (float) java.lang.Math.sqrt(_t15);
                _sfx1 = _sp3 * _t4;
                _sfx2 = _sp3 * _t6;
                _sfx3 = _sp3 * _t1;
            } else {
                if (_m_m11 > _m_m22) {
                    _sfx0 = _sp1 * _t4;
                    _sfx1 = 0.5f * (float) java.lang.Math.sqrt(_t16);
                    _sfx2 = _sp1 * _t8;
                    _sfx3 = _sp1 * _t7;
                } else {
                    _sfx0 = _sp2 * _t6;
                    _sfx1 = _sp2 * _t8;
                    _sfx2 = 0.5f * (float) java.lang.Math.sqrt(_t17);
                    _sfx3 = _sp2 * _t9;
                }
            }
        }
        return new FloatQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /**
     * Create the rotation represented by the given matrix. The rotation block must be orthonormal
     * with determinant +1. Scale or shear can change the angle. Use {@code getNormalizedRotation}
     * to remove scale first.
     * <p>
     * Valid input: {@code m} must be a rigid transformation (a rotation with any translation).
     *
     * @param m the matrix to convert
     * @return the resulting quaternion
     */
    public static FloatQuat makeFromMatrix(Float4x4 m) {
        float _m_m00 = m.m00();
        float _m_m11 = m.m11();
        float _t0 = _m_m00 + _m_m11;
        float _m_m22 = m.m22();
        float _t10 = _m_m22 + _t0;
        float _t14 = 1.0f + _t10;
        float _t15 = 1.0f + (_m_m00 - (_m_m11 + _m_m22));
        float _t16 = 1.0f + (_m_m11 - (_m_m00 + _m_m22));
        float _t17 = 1.0f + (_m_m22 - _t0);
        float _m_m21 = m.m21();
        float _m_m12 = m.m12();
        float _m_m01 = m.m01();
        float _m_m10 = m.m10();
        float _m_m02 = m.m02();
        float _m_m20 = m.m20();
        return makeFromMatrix_s4d2e9ff7_1(m, _m_m21 - _m_m12, _m_m01 + _m_m10, _m_m02 + _m_m20, _m_m02 - _m_m20, _m_m12 + _m_m21, _m_m10 - _m_m01, _t10, _t14, _t15, _t16, _t17, 0.5f / (float) java.lang.Math.sqrt(_t14), 0.5f / (float) java.lang.Math.sqrt(_t16), 0.5f / (float) java.lang.Math.sqrt(_t17), 0.5f / (float) java.lang.Math.sqrt(_t15));
    }

    /** Piece 2 of {@code makeFromMatrix}, split to fit the inline budget; reached only through it. */
    private static FloatQuat makeFromMatrix_s4d2e9ff7_1(Float4x4 m, float _t1, float _t4, float _t6, float _t7, float _t8, float _t9, float _t10, float _t14, float _t15, float _t16, float _t17, float _sp0, float _sp1, float _sp2, float _sp3) {
        float _sfx0, _sfx1, _sfx2, _sfx3;
        if (_t10 > 0.0f) {
            _sfx0 = _sp0 * _t1;
            _sfx1 = _sp0 * _t7;
            _sfx2 = _sp0 * _t9;
            _sfx3 = 0.5f * (float) java.lang.Math.sqrt(_t14);
        } else {
            float _m_m11 = m.m11();
            float _m_m22 = m.m22();
            if (m.m00() > Math.max(_m_m11, _m_m22)) {
                _sfx0 = 0.5f * (float) java.lang.Math.sqrt(_t15);
                _sfx1 = _sp3 * _t4;
                _sfx2 = _sp3 * _t6;
                _sfx3 = _sp3 * _t1;
            } else {
                if (_m_m11 > _m_m22) {
                    _sfx0 = _sp1 * _t4;
                    _sfx1 = 0.5f * (float) java.lang.Math.sqrt(_t16);
                    _sfx2 = _sp1 * _t8;
                    _sfx3 = _sp1 * _t7;
                } else {
                    _sfx0 = _sp2 * _t6;
                    _sfx1 = _sp2 * _t8;
                    _sfx2 = 0.5f * (float) java.lang.Math.sqrt(_t17);
                    _sfx3 = _sp2 * _t9;
                }
            }
        }
        return new FloatQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /**
     * Convert this quaternion to a pure-rotation dual quaternion (zero dual part).
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @return the resulting dual quaternion
     */
    public FloatDualQuat toDualQuat() {
        return new FloatDualQuat(this.x, this.y, this.z, this.w, 0.0f, 0.0f, 0.0f, 0.0f);
    }

    /**
     * Compute the matrix representation of this quaternion.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @return the resulting matrix
     */
    public Float4x4 toMatrix() {
        if (!org.joml2.internal.FmaSwitch.ON) return toMatrix_mulAdd();
        float _t0 = -this.y;
        float _t2 = -this.x;
        float _t3 = this.y + this.y;
        float _t4 = this.z + this.z;
        float _t5 = this.x + this.x;
        float _t6 = this.w * _t4;
        float _t7 = this.w * _t3;
        float _t8 = this.w * _t5;
        float _t9 = java.lang.Math.fma(-this.z, _t4, 1.0f);
        return new Float4x4(java.lang.Math.fma(_t0, _t3, _t9), java.lang.Math.fma(this.y, _t5, -_t6), java.lang.Math.fma(this.z, _t5, _t7), 0.0f, java.lang.Math.fma(this.y, _t5, _t6), java.lang.Math.fma(_t2, _t5, _t9), java.lang.Math.fma(this.z, _t3, -_t8), 0.0f, java.lang.Math.fma(this.z, _t5, -_t7), java.lang.Math.fma(this.z, _t3, _t8), java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0f)), 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, Joml.BIT_RIGID);
    }

    /** {@code toMatrix} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float4x4 toMatrix_mulAdd() {
        float _t0 = -this.y;
        float _t2 = -this.x;
        float _t3 = this.y + this.y;
        float _t4 = this.z + this.z;
        float _t5 = this.x + this.x;
        float _t6 = this.w * _t4;
        float _t7 = this.w * _t3;
        float _t8 = this.w * _t5;
        float _t9 = 1.0f - this.z * _t4;
        return new Float4x4(_t0 * _t3 + _t9, this.y * _t5 - _t6, this.z * _t5 + _t7, 0.0f, this.y * _t5 + _t6, _t2 * _t5 + _t9, this.z * _t3 - _t8, 0.0f, this.z * _t5 - _t7, this.z * _t3 + _t8, _t2 * _t5 + (_t0 * _t3 + 1.0f), 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, Joml.BIT_RIGID);
    }

    /**
     * Compute the 3x3 rotation matrix representation of this quaternion.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @return the resulting matrix
     */
    public Float3x3 toMatrix3x3() {
        if (!org.joml2.internal.FmaSwitch.ON) return toMatrix3x3_mulAdd();
        float _t0 = -this.y;
        float _t2 = -this.x;
        float _t3 = this.y + this.y;
        float _t4 = this.z + this.z;
        float _t5 = this.x + this.x;
        float _t6 = this.w * _t4;
        float _t7 = this.w * _t3;
        float _t8 = this.w * _t5;
        float _t9 = java.lang.Math.fma(-this.z, _t4, 1.0f);
        return new Float3x3(java.lang.Math.fma(_t0, _t3, _t9), java.lang.Math.fma(this.y, _t5, -_t6), java.lang.Math.fma(this.z, _t5, _t7), java.lang.Math.fma(this.y, _t5, _t6), java.lang.Math.fma(_t2, _t5, _t9), java.lang.Math.fma(this.z, _t3, -_t8), java.lang.Math.fma(this.z, _t5, -_t7), java.lang.Math.fma(this.z, _t3, _t8), java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0f)), 0);
    }

    /** {@code toMatrix3x3} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3x3 toMatrix3x3_mulAdd() {
        float _t0 = -this.y;
        float _t2 = -this.x;
        float _t3 = this.y + this.y;
        float _t4 = this.z + this.z;
        float _t5 = this.x + this.x;
        float _t6 = this.w * _t4;
        float _t7 = this.w * _t3;
        float _t8 = this.w * _t5;
        float _t9 = 1.0f - this.z * _t4;
        return new Float3x3(_t0 * _t3 + _t9, this.y * _t5 - _t6, this.z * _t5 + _t7, this.y * _t5 + _t6, _t2 * _t5 + _t9, this.z * _t3 - _t8, this.z * _t5 - _t7, this.z * _t3 + _t8, _t2 * _t5 + (_t0 * _t3 + 1.0f), 0);
    }

    /**
     * Compute the 3x4 matrix representation of this quaternion (the omitted last row is implicitly
     * {@code 0, 0, 0, 1}).
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @return the resulting matrix
     */
    public Float3x4 toMatrix3x4() {
        if (!org.joml2.internal.FmaSwitch.ON) return toMatrix3x4_mulAdd();
        float _t0 = -this.y;
        float _t2 = -this.x;
        float _t3 = this.y + this.y;
        float _t4 = this.z + this.z;
        float _t5 = this.x + this.x;
        float _t6 = this.w * _t4;
        float _t7 = this.w * _t3;
        float _t8 = this.w * _t5;
        float _t9 = java.lang.Math.fma(-this.z, _t4, 1.0f);
        return new Float3x4(java.lang.Math.fma(_t0, _t3, _t9), java.lang.Math.fma(this.y, _t5, -_t6), java.lang.Math.fma(this.z, _t5, _t7), 0.0f, java.lang.Math.fma(this.y, _t5, _t6), java.lang.Math.fma(_t2, _t5, _t9), java.lang.Math.fma(this.z, _t3, -_t8), 0.0f, java.lang.Math.fma(this.z, _t5, -_t7), java.lang.Math.fma(this.z, _t3, _t8), java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0f)), 0.0f, Joml.BIT_RIGID);
    }

    /** {@code toMatrix3x4} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3x4 toMatrix3x4_mulAdd() {
        float _t0 = -this.y;
        float _t2 = -this.x;
        float _t3 = this.y + this.y;
        float _t4 = this.z + this.z;
        float _t5 = this.x + this.x;
        float _t6 = this.w * _t4;
        float _t7 = this.w * _t3;
        float _t8 = this.w * _t5;
        float _t9 = 1.0f - this.z * _t4;
        return new Float3x4(_t0 * _t3 + _t9, this.y * _t5 - _t6, this.z * _t5 + _t7, 0.0f, this.y * _t5 + _t6, _t2 * _t5 + _t9, this.z * _t3 - _t8, 0.0f, this.z * _t5 - _t7, this.z * _t3 + _t8, _t2 * _t5 + (_t0 * _t3 + 1.0f), 0.0f, Joml.BIT_RIGID);
    }

    /**
     * Result value of {@code decomposeSwingTwist}.
     *
     * @param swing the swing
     * @param twist the twist
     */
    @jdk.internal.vm.annotation.LooselyConsistentValue
    public value record DecomposeSwingTwistResult(FloatQuat swing, FloatQuat twist) {
        /**
         * Canonical constructor.
         * <p>
         * Valid input: any value, including NaN and infinities.
         *
         * @param swing the swing
         * @param twist the twist
         */
        public DecomposeSwingTwistResult(FloatQuat swing, FloatQuat twist) {
            this.swing = swing;
            this.twist = twist;
        }

        /** {@return the {@code swing} component} <p>Valid input: any value, including NaN and infinities. */
        public FloatQuat swing() { return swing; }

        /** {@return the {@code twist} component} <p>Valid input: any value, including NaN and infinities. */
        public FloatQuat twist() { return twist; }
    }

    /**
     * Decompose this quaternion into a twist about {@code axis} followed by a swing about an axis
     * perpendicular to it, such that {@code swing * twist} is this rotation (the twist acts on a
     * vector first).
     * <p>
     * Equivalent to calling {@code getSwing} and {@code getTwist} separately, but shares the work.
     * The twist is the identity rotation ({@code IDENTITY} or its negation) when the rotation is a
     * pure swing; in the 180-degree perpendicular case, where it is undefined, it is
     * {@code IDENTITY}.
     * <p>
     * Valid input: {@code axis} must have unit length; this quaternion must have unit length.
     *
     * @param axis the rotation axis
     * @return a new result value holding the swing and the twist
     */
    public DecomposeSwingTwistResult decomposeSwingTwist(Float3 axis) {
        if (!org.joml2.internal.FmaSwitch.ON) return decomposeSwingTwist_mulAdd(axis);
        float _axis_z = axis.z();
        float _axis_x = axis.x();
        float _axis_y = axis.y();
        float _t2 = java.lang.Math.fma(_axis_z, this.z, java.lang.Math.fma(_axis_x, this.x, _axis_y * this.y));
        float _t4 = java.lang.Math.fma(this.w, this.w, _t2 * _t2);
        float _t5 = 1.0f / (float) java.lang.Math.sqrt(_t4);
        float _t8, _t9;
        if (_t4 > 1.0E-14f) {
            _t8 = this.w * _t5;
            _t9 = _t2 * _t5;
        } else {
            _t8 = 1.0f;
            _t9 = 0.0f;
        }
        float _t10 = _axis_z * _t9;
        float _t11 = _axis_y * _t9;
        float _t12 = _axis_x * _t9;
        return new DecomposeSwingTwistResult(new FloatQuat(java.lang.Math.fma(-this.y, _t10, java.lang.Math.fma(this.z, _t11, java.lang.Math.fma(this.x, _t8, -this.w * _t12))), java.lang.Math.fma(-this.z, _t12, java.lang.Math.fma(this.x, _t10, java.lang.Math.fma(this.y, _t8, -this.w * _t11))), java.lang.Math.fma(-this.x, _t11, java.lang.Math.fma(this.y, _t12, java.lang.Math.fma(this.z, _t8, -this.w * _t10))), _t4 > 1.0E-14f ? (float) java.lang.Math.sqrt(_t4) : this.w), new FloatQuat(_t12, _t11, _t10, _t8));
    }

    /** {@code decomposeSwingTwist} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DecomposeSwingTwistResult decomposeSwingTwist_mulAdd(Float3 axis) {
        float _axis_z = axis.z();
        float _axis_x = axis.x();
        float _axis_y = axis.y();
        float _t2 = _axis_z * this.z + (_axis_x * this.x + _axis_y * this.y);
        float _t4 = this.w * this.w + _t2 * _t2;
        float _t5 = 1.0f / (float) java.lang.Math.sqrt(_t4);
        float _t8, _t9;
        if (_t4 > 1.0E-14f) {
            _t8 = this.w * _t5;
            _t9 = _t2 * _t5;
        } else {
            _t8 = 1.0f;
            _t9 = 0.0f;
        }
        float _t10 = _axis_z * _t9;
        float _t11 = _axis_y * _t9;
        float _t12 = _axis_x * _t9;
        return new DecomposeSwingTwistResult(new FloatQuat(this.z * _t11 + (this.x * _t8 - this.w * _t12) - this.y * _t10, this.x * _t10 + (this.y * _t8 - this.w * _t11) - this.z * _t12, this.y * _t12 + (this.z * _t8 - this.w * _t10) - this.x * _t11, _t4 > 1.0E-14f ? (float) java.lang.Math.sqrt(_t4) : this.w), new FloatQuat(_t12, _t11, _t10, _t8));
    }

    /**
     * Extract the swing component of this quaternion: the rotation perpendicular to {@code axis} in
     * the swing-twist decomposition.
     * <p>
     * The swing carries the rotation that tilts the axis itself; its own axis is perpendicular to
     * the given one.
     * <p>
     * Valid input: {@code axis} must have unit length; this quaternion must have unit length.
     *
     * @param axis the rotation axis
     * @return the resulting quaternion
     */
    public FloatQuat getSwing(Float3 axis) {
        float axisX = axis.x();
        float axisY = axis.y();
        float axisZ = axis.z();
        if (!org.joml2.internal.FmaSwitch.ON) return getSwing_mulAdd(axisX, axisY, axisZ);
        float _t2 = java.lang.Math.fma(axisZ, this.z, java.lang.Math.fma(axisX, this.x, axisY * this.y));
        float _t4 = java.lang.Math.fma(this.w, this.w, _t2 * _t2);
        float _t5 = 1.0f / (float) java.lang.Math.sqrt(_t4);
        float _t8, _t9;
        if (_t4 > 1.0E-14f) {
            _t8 = this.w * _t5;
            _t9 = _t2 * _t5;
        } else {
            _t8 = 1.0f;
            _t9 = 0.0f;
        }
        float _t10 = axisZ * _t9;
        float _t11 = axisY * _t9;
        float _t12 = axisX * _t9;
        return new FloatQuat(java.lang.Math.fma(-this.y, _t10, java.lang.Math.fma(this.z, _t11, java.lang.Math.fma(this.x, _t8, -this.w * _t12))), java.lang.Math.fma(-this.z, _t12, java.lang.Math.fma(this.x, _t10, java.lang.Math.fma(this.y, _t8, -this.w * _t11))), java.lang.Math.fma(-this.x, _t11, java.lang.Math.fma(this.y, _t12, java.lang.Math.fma(this.z, _t8, -this.w * _t10))), _t4 > 1.0E-14f ? (float) java.lang.Math.sqrt(_t4) : this.w);
    }

    /**
     * Extract the swing component of this quaternion: the rotation perpendicular to ({@code axisX},
     * {@code axisY}, {@code axisZ}) in the swing-twist decomposition.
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
     * @return the resulting quaternion
     */
    public FloatQuat getSwing(float axisX, float axisY, float axisZ) {
        if (!org.joml2.internal.FmaSwitch.ON) return getSwing_mulAdd(axisX, axisY, axisZ);
        float _t2 = java.lang.Math.fma(axisZ, this.z, java.lang.Math.fma(axisX, this.x, axisY * this.y));
        float _t4 = java.lang.Math.fma(this.w, this.w, _t2 * _t2);
        float _t5 = 1.0f / (float) java.lang.Math.sqrt(_t4);
        float _t8, _t9;
        if (_t4 > 1.0E-14f) {
            _t8 = this.w * _t5;
            _t9 = _t2 * _t5;
        } else {
            _t8 = 1.0f;
            _t9 = 0.0f;
        }
        float _t10 = axisZ * _t9;
        float _t11 = axisY * _t9;
        float _t12 = axisX * _t9;
        return new FloatQuat(java.lang.Math.fma(-this.y, _t10, java.lang.Math.fma(this.z, _t11, java.lang.Math.fma(this.x, _t8, -this.w * _t12))), java.lang.Math.fma(-this.z, _t12, java.lang.Math.fma(this.x, _t10, java.lang.Math.fma(this.y, _t8, -this.w * _t11))), java.lang.Math.fma(-this.x, _t11, java.lang.Math.fma(this.y, _t12, java.lang.Math.fma(this.z, _t8, -this.w * _t10))), _t4 > 1.0E-14f ? (float) java.lang.Math.sqrt(_t4) : this.w);
    }

    /** {@code getSwing} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatQuat getSwing_mulAdd(float axisX, float axisY, float axisZ) {
        float _t2 = axisZ * this.z + (axisX * this.x + axisY * this.y);
        float _t4 = this.w * this.w + _t2 * _t2;
        float _t5 = 1.0f / (float) java.lang.Math.sqrt(_t4);
        float _t8, _t9;
        if (_t4 > 1.0E-14f) {
            _t8 = this.w * _t5;
            _t9 = _t2 * _t5;
        } else {
            _t8 = 1.0f;
            _t9 = 0.0f;
        }
        float _t10 = axisZ * _t9;
        float _t11 = axisY * _t9;
        float _t12 = axisX * _t9;
        return new FloatQuat(this.z * _t11 + (this.x * _t8 - this.w * _t12) - this.y * _t10, this.x * _t10 + (this.y * _t8 - this.w * _t11) - this.z * _t12, this.y * _t12 + (this.z * _t8 - this.w * _t10) - this.x * _t11, _t4 > 1.0E-14f ? (float) java.lang.Math.sqrt(_t4) : this.w);
    }

    /**
     * Extract the twist component of this quaternion: the rotation about {@code axis} in the
     * swing-twist decomposition.
     * <p>
     * The twist is the rotation about the axis alone; it is the identity rotation ({@code IDENTITY}
     * or its negation) when the rotation is a pure swing, and {@code IDENTITY} in the 180-degree
     * perpendicular case where the twist angle is undefined.
     * <p>
     * Valid input: {@code axis} must have unit length.
     *
     * @param axis the rotation axis
     * @return the resulting quaternion
     */
    public FloatQuat getTwist(Float3 axis) {
        float axisX = axis.x();
        float axisY = axis.y();
        float axisZ = axis.z();
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t2 = java.lang.Math.fma(axisZ, this.z, java.lang.Math.fma(axisX, this.x, axisY * this.y));
            float _t4 = java.lang.Math.fma(this.w, this.w, _t2 * _t2);
            float _t5 = 1.0f / (float) java.lang.Math.sqrt(_t4);
            float _t7 = _t4 > 1.0E-14f ? _t2 * _t5 : 0.0f;
            return new FloatQuat(axisX * _t7, axisY * _t7, axisZ * _t7, _t4 > 1.0E-14f ? this.w * _t5 : 1.0f);
        } else {
            float _t2 = axisZ * this.z + (axisX * this.x + axisY * this.y);
            float _t4 = this.w * this.w + _t2 * _t2;
            float _t5 = 1.0f / (float) java.lang.Math.sqrt(_t4);
            float _t7 = _t4 > 1.0E-14f ? _t2 * _t5 : 0.0f;
            return new FloatQuat(axisX * _t7, axisY * _t7, axisZ * _t7, _t4 > 1.0E-14f ? this.w * _t5 : 1.0f);
        }
    }

    /**
     * Extract the twist component of this quaternion: the rotation about ({@code axisX},
     * {@code axisY}, {@code axisZ}) in the swing-twist decomposition.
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
     * @return the resulting quaternion
     */
    public FloatQuat getTwist(float axisX, float axisY, float axisZ) {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t2 = java.lang.Math.fma(axisZ, this.z, java.lang.Math.fma(axisX, this.x, axisY * this.y));
            float _t4 = java.lang.Math.fma(this.w, this.w, _t2 * _t2);
            float _t5 = 1.0f / (float) java.lang.Math.sqrt(_t4);
            float _t7 = _t4 > 1.0E-14f ? _t2 * _t5 : 0.0f;
            return new FloatQuat(axisX * _t7, axisY * _t7, axisZ * _t7, _t4 > 1.0E-14f ? this.w * _t5 : 1.0f);
        } else {
            float _t2 = axisZ * this.z + (axisX * this.x + axisY * this.y);
            float _t4 = this.w * this.w + _t2 * _t2;
            float _t5 = 1.0f / (float) java.lang.Math.sqrt(_t4);
            float _t7 = _t4 > 1.0E-14f ? _t2 * _t5 : 0.0f;
            return new FloatQuat(axisX * _t7, axisY * _t7, axisZ * _t7, _t4 > 1.0E-14f ? this.w * _t5 : 1.0f);
        }
    }

    /**
     * Create an identity quaternion.
     * <p>
     * Valid input: no input required.
     *
     * @return the resulting quaternion
     */
    public static FloatQuat makeIdentity() {
        return new FloatQuat(0.0f, 0.0f, 0.0f, 1.0f);
    }

    /**
     * Create an all-zero quaternion.
     * <p>
     * Valid input: no input required.
     *
     * @return the resulting quaternion
     */
    public static FloatQuat makeZero() {
        return FloatQuat.ZERO;
    }

    /**
     * Linearly interpolate between this quaternion and {@code other} using the interpolation factor
     * {@code t}.
     * <p>
     * The interpolation starts at this quaternion (interpolation factor {@code 0}) and ends at
     * {@code other} (interpolation factor {@code 1}). Each linearly interpolated component is
     * {@code this + (other - this) * t}, as in JOML and glMatrix: monotone in {@code t} and exact
     * at {@code 0}, but at {@code 1} exact only up to the rounding of {@code other - this}, which
     * shows when this component is much larger in magnitude than the other one (1e8 towards 1 ends
     * at 0).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the quaternion to interpolate towards
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @return the resulting quaternion
     */
    public FloatQuat lerp(FloatQuat other, float t) {
        float otherX = other.x;
        float otherY = other.y;
        float otherZ = other.z;
        float otherW = other.w;
        if (org.joml2.internal.FmaSwitch.ON) {
            return new FloatQuat(java.lang.Math.fma(t, otherX - this.x, this.x), java.lang.Math.fma(t, otherY - this.y, this.y), java.lang.Math.fma(t, otherZ - this.z, this.z), java.lang.Math.fma(t, otherW - this.w, this.w));
        } else {
            return new FloatQuat(t * (otherX - this.x) + this.x, t * (otherY - this.y) + this.y, t * (otherZ - this.z) + this.z, t * (otherW - this.w) + this.w);
        }
    }

    /**
     * Linearly interpolate between this quaternion and ({@code otherX}, {@code otherY},
     * {@code otherZ}, {@code otherW}) using the interpolation factor {@code t}.
     * <p>
     * The interpolation starts at this quaternion (interpolation factor {@code 0}) and ends at
     * ({@code otherX}, {@code otherY}, {@code otherZ}, {@code otherW}) (interpolation factor
     * {@code 1}). Each linearly interpolated component is {@code this + (other - this) * t}, as in
     * JOML and glMatrix: monotone in {@code t} and exact at {@code 0}, but at {@code 1} exact only
     * up to the rounding of {@code other - this}, which shows when this component is much larger in
     * magnitude than the other one (1e8 towards 1 ends at 0).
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
     * @return the resulting quaternion
     */
    public FloatQuat lerp(float otherX, float otherY, float otherZ, float otherW, float t) {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new FloatQuat(java.lang.Math.fma(t, otherX - this.x, this.x), java.lang.Math.fma(t, otherY - this.y, this.y), java.lang.Math.fma(t, otherZ - this.z, this.z), java.lang.Math.fma(t, otherW - this.w, this.w));
        } else {
            return new FloatQuat(t * (otherX - this.x) + this.x, t * (otherY - this.y) + this.y, t * (otherZ - this.z) + this.z, t * (otherW - this.w) + this.w);
        }
    }

    /**
     * Interpolate between this quaternion and {@code target} using the interpolation factor
     * {@code alpha} and normalize the result.
     * <p>
     * The interpolation starts at this quaternion (interpolation factor {@code 0}) and ends at
     * {@code target} (interpolation factor {@code 1}).
     * <p>
     * Valid input: {@code alpha} must lie in {@code [0, 1]}.
     *
     * @param target the target rotation
     * @param alpha the interpolation factor, typically within {@code [0, 1]}
     * @return the resulting quaternion
     */
    public FloatQuat nlerp(FloatQuat target, float alpha) {
        return nlerp(target.x, target.y, target.z, target.w, alpha);
    }

    /**
     * Interpolate between this quaternion and ({@code targetX}, {@code targetY}, {@code targetZ},
     * {@code targetW}) using the interpolation factor {@code alpha} and normalize the result.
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
     * @return the resulting quaternion
     */
    public FloatQuat nlerp(float targetX, float targetY, float targetZ, float targetW, float alpha) {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t0 = 1.0f - alpha;
            float _t5 = java.lang.Math.fma(alpha, targetW, this.w * _t0);
            float _t6 = java.lang.Math.fma(alpha, targetZ, this.z * _t0);
            float _t7 = java.lang.Math.fma(alpha, targetX, this.x * _t0);
            float _t8 = java.lang.Math.fma(alpha, targetY, this.y * _t0);
            float _t12 = java.lang.Math.fma(_t5, _t5, java.lang.Math.fma(_t6, _t6, java.lang.Math.fma(_t7, _t7, _t8 * _t8)));
            float _t13 = 1.0f / (float) java.lang.Math.sqrt(_t12);
            if (_t12 != 0.0f) {
                return new FloatQuat(_t7 * _t13, _t8 * _t13, _t6 * _t13, _t5 * _t13);
            } else {
                return FloatQuat.ZERO;
            }
        } else {
            float _t0 = 1.0f - alpha;
            float _t5 = alpha * targetW + this.w * _t0;
            float _t6 = alpha * targetZ + this.z * _t0;
            float _t7 = alpha * targetX + this.x * _t0;
            float _t8 = alpha * targetY + this.y * _t0;
            float _t12 = _t5 * _t5 + (_t6 * _t6 + (_t7 * _t7 + _t8 * _t8));
            float _t13 = 1.0f / (float) java.lang.Math.sqrt(_t12);
            if (_t12 != 0.0f) {
                return new FloatQuat(_t7 * _t13, _t8 * _t13, _t6 * _t13, _t5 * _t13);
            } else {
                return FloatQuat.ZERO;
            }
        }
    }

    /**
     * Interpolate along the shortest path between this quaternion and {@code target} using the
     * interpolation factor {@code alpha} and normalize the result.
     * <p>
     * The interpolation starts at this quaternion (interpolation factor {@code 0}) and ends at
     * {@code target} (interpolation factor {@code 1}), or at its negation - the same rotation -
     * when the two quaternions' dot product is negative.
     * <p>
     * Valid input: {@code alpha} must lie in {@code [0, 1]}.
     *
     * @param target the target rotation
     * @param alpha the interpolation factor, typically within {@code [0, 1]}
     * @return the resulting quaternion
     */
    public FloatQuat nlerpShortest(FloatQuat target, float alpha) {
        float targetX = target.x;
        float targetY = target.y;
        float targetZ = target.z;
        float targetW = target.w;
        if (!org.joml2.internal.FmaSwitch.ON) return nlerpShortest_mulAdd(targetX, targetY, targetZ, targetW, alpha);
        float _t0 = 1.0f - alpha;
        float _t5 = java.lang.Math.fma(this.w, targetW, java.lang.Math.fma(this.z, targetZ, java.lang.Math.fma(this.x, targetX, this.y * targetY))) < 0.0f ? -alpha : alpha;
        float _t10 = java.lang.Math.fma(this.w, _t0, targetW * _t5);
        float _t11 = java.lang.Math.fma(this.z, _t0, targetZ * _t5);
        float _t12 = java.lang.Math.fma(this.x, _t0, targetX * _t5);
        float _t13 = java.lang.Math.fma(this.y, _t0, targetY * _t5);
        float _t17 = java.lang.Math.fma(_t10, _t10, java.lang.Math.fma(_t11, _t11, java.lang.Math.fma(_t12, _t12, _t13 * _t13)));
        float _t18 = 1.0f / (float) java.lang.Math.sqrt(_t17);
        if (_t17 != 0.0f) {
            return new FloatQuat(_t12 * _t18, _t13 * _t18, _t11 * _t18, _t10 * _t18);
        } else {
            return FloatQuat.ZERO;
        }
    }

    /**
     * Interpolate along the shortest path between this quaternion and ({@code targetX},
     * {@code targetY}, {@code targetZ}, {@code targetW}) using the interpolation factor
     * {@code alpha} and normalize the result.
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
     * @return the resulting quaternion
     */
    public FloatQuat nlerpShortest(float targetX, float targetY, float targetZ, float targetW, float alpha) {
        if (!org.joml2.internal.FmaSwitch.ON) return nlerpShortest_mulAdd(targetX, targetY, targetZ, targetW, alpha);
        float _t0 = 1.0f - alpha;
        float _t5 = java.lang.Math.fma(this.w, targetW, java.lang.Math.fma(this.z, targetZ, java.lang.Math.fma(this.x, targetX, this.y * targetY))) < 0.0f ? -alpha : alpha;
        float _t10 = java.lang.Math.fma(this.w, _t0, targetW * _t5);
        float _t11 = java.lang.Math.fma(this.z, _t0, targetZ * _t5);
        float _t12 = java.lang.Math.fma(this.x, _t0, targetX * _t5);
        float _t13 = java.lang.Math.fma(this.y, _t0, targetY * _t5);
        float _t17 = java.lang.Math.fma(_t10, _t10, java.lang.Math.fma(_t11, _t11, java.lang.Math.fma(_t12, _t12, _t13 * _t13)));
        float _t18 = 1.0f / (float) java.lang.Math.sqrt(_t17);
        if (_t17 != 0.0f) {
            return new FloatQuat(_t12 * _t18, _t13 * _t18, _t11 * _t18, _t10 * _t18);
        } else {
            return FloatQuat.ZERO;
        }
    }

    /** {@code nlerpShortest} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatQuat nlerpShortest_mulAdd(float targetX, float targetY, float targetZ, float targetW, float alpha) {
        float _t0 = 1.0f - alpha;
        float _t5 = this.w * targetW + (this.z * targetZ + (this.x * targetX + this.y * targetY)) < 0.0f ? -alpha : alpha;
        float _t10 = this.w * _t0 + targetW * _t5;
        float _t11 = this.z * _t0 + targetZ * _t5;
        float _t12 = this.x * _t0 + targetX * _t5;
        float _t13 = this.y * _t0 + targetY * _t5;
        float _t17 = _t10 * _t10 + (_t11 * _t11 + (_t12 * _t12 + _t13 * _t13));
        float _t18 = 1.0f / (float) java.lang.Math.sqrt(_t17);
        if (_t17 != 0.0f) {
            return new FloatQuat(_t12 * _t18, _t13 * _t18, _t11 * _t18, _t10 * _t18);
        } else {
            return FloatQuat.ZERO;
        }
    }

    /**
     * Spherically interpolate between this quaternion and {@code target} using the interpolation
     * factor {@code alpha}.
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
     * @return the resulting quaternion
     */
    public FloatQuat slerp(FloatQuat target, float alpha) {
        float targetX = target.x;
        float targetY = target.y;
        float targetZ = target.z;
        float targetW = target.w;
        if (!org.joml2.internal.FmaSwitch.ON) return slerp_mulAdd(targetX, targetY, targetZ, targetW, alpha);
        float _t2 = this.w + targetW;
        float _t3 = this.z + targetZ;
        float _t4 = this.x + targetX;
        float _t5 = this.y + targetY;
        float _t10 = Math.min(4.0f, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5))));
        float _t14 = Math.min(alpha, 1.0f - alpha) * quatArcAngle_fma(_t10);
        float _ct0 = (float) java.lang.Math.sqrt((4.0f - _t10) * _t10);
        if (!(_ct0 > 2.0E-6f && _ct0 < Float.POSITIVE_INFINITY)) return slerp_degenerate_fma(targetX, targetY, targetZ, targetW, alpha);
        float _t22 = 2.0f * Math.sinWithCos(_t14) / _ct0;
        float _t24 = java.lang.Math.fma(java.lang.Math.fma(-0.5f, _t10, 1.0f), _t22, Math.cosWithSin(_t14));
        float _t25, _t26;
        if (alpha < 0.5f) {
            _t25 = _t24;
            _t26 = _t22;
        } else {
            _t25 = _t22;
            _t26 = _t24;
        }
        return new FloatQuat(java.lang.Math.fma(this.x, _t25, targetX * _t26), java.lang.Math.fma(this.y, _t25, targetY * _t26), java.lang.Math.fma(this.z, _t25, targetZ * _t26), java.lang.Math.fma(this.w, _t25, targetW * _t26));
    }

    /**
     * Spherically interpolate between this quaternion and ({@code targetX}, {@code targetY},
     * {@code targetZ}, {@code targetW}) using the interpolation factor {@code alpha}.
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
     * @return the resulting quaternion
     */
    public FloatQuat slerp(float targetX, float targetY, float targetZ, float targetW, float alpha) {
        if (!org.joml2.internal.FmaSwitch.ON) return slerp_mulAdd(targetX, targetY, targetZ, targetW, alpha);
        float _t2 = this.w + targetW;
        float _t3 = this.z + targetZ;
        float _t4 = this.x + targetX;
        float _t5 = this.y + targetY;
        float _t10 = Math.min(4.0f, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5))));
        float _t14 = Math.min(alpha, 1.0f - alpha) * quatArcAngle_fma(_t10);
        float _ct0 = (float) java.lang.Math.sqrt((4.0f - _t10) * _t10);
        if (!(_ct0 > 2.0E-6f && _ct0 < Float.POSITIVE_INFINITY)) return slerp_degenerate_fma(targetX, targetY, targetZ, targetW, alpha);
        float _t22 = 2.0f * Math.sinWithCos(_t14) / _ct0;
        float _t24 = java.lang.Math.fma(java.lang.Math.fma(-0.5f, _t10, 1.0f), _t22, Math.cosWithSin(_t14));
        float _t25, _t26;
        if (alpha < 0.5f) {
            _t25 = _t24;
            _t26 = _t22;
        } else {
            _t25 = _t22;
            _t26 = _t24;
        }
        return new FloatQuat(java.lang.Math.fma(this.x, _t25, targetX * _t26), java.lang.Math.fma(this.y, _t25, targetY * _t26), java.lang.Math.fma(this.z, _t25, targetZ * _t26), java.lang.Math.fma(this.w, _t25, targetW * _t26));
    }

    /** {@code slerp} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatQuat slerp_mulAdd(float targetX, float targetY, float targetZ, float targetW, float alpha) {
        float _t2 = this.w + targetW;
        float _t3 = this.z + targetZ;
        float _t4 = this.x + targetX;
        float _t5 = this.y + targetY;
        float _t10 = Math.min(4.0f, _t2 * _t2 + (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5)));
        float _t14 = Math.min(alpha, 1.0f - alpha) * quatArcAngle_mulAdd(_t10);
        float _ct0 = (float) java.lang.Math.sqrt((4.0f - _t10) * _t10);
        if (!(_ct0 > 2.0E-6f && _ct0 < Float.POSITIVE_INFINITY)) return slerp_degenerate_mulAdd(targetX, targetY, targetZ, targetW, alpha);
        float _t22 = 2.0f * Math.sinWithCos(_t14) / _ct0;
        float _t24 = (1.0f - 0.5f * _t10) * _t22 + Math.cosWithSin(_t14);
        float _t25, _t26;
        if (alpha < 0.5f) {
            _t25 = _t24;
            _t26 = _t22;
        } else {
            _t25 = _t22;
            _t26 = _t24;
        }
        return new FloatQuat(this.x * _t25 + targetX * _t26, this.y * _t25 + targetY * _t26, this.z * _t25 + targetZ * _t26, this.w * _t25 + targetW * _t26);
    }

    /**
     * Degenerate-arc path of {@code slerp}: its methods leave here when the two quaternions are
     * equal or opposite to within the precision (the sine of the angle between them is too small to
     * divide by) or NaN; reached only through them.
     */
    private FloatQuat slerp_degenerate_fma(float targetX, float targetY, float targetZ, float targetW, float alpha) {
        float _t1 = this.w + targetW;
        float _t2 = this.z + targetZ;
        float _t3 = this.x + targetX;
        float _t4 = this.y + targetY;
        float _t5 = alpha < 0.5f ? 1.0f : 0.0f;
        float _t11 = Math.min(4.0f, java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, _t4 * _t4))));
        float _t13, _t14;
        if (_t11 > 4.0f - _t11) {
            _t13 = 1.0f - alpha;
            _t14 = alpha;
        } else {
            _t13 = _t5;
            _t14 = 1.0f - _t5;
        }
        return new FloatQuat(java.lang.Math.fma(this.x, _t13, targetX * _t14), java.lang.Math.fma(this.y, _t13, targetY * _t14), java.lang.Math.fma(this.z, _t13, targetZ * _t14), java.lang.Math.fma(this.w, _t13, targetW * _t14));
    }

    /**
     * Degenerate-arc path of {@code slerp}: its methods leave here when the two quaternions are
     * equal or opposite to within the precision (the sine of the angle between them is too small to
     * divide by) or NaN; reached only through them.
     */
    private FloatQuat slerp_degenerate_mulAdd(float targetX, float targetY, float targetZ, float targetW, float alpha) {
        float _t1 = this.w + targetW;
        float _t2 = this.z + targetZ;
        float _t3 = this.x + targetX;
        float _t4 = this.y + targetY;
        float _t5 = alpha < 0.5f ? 1.0f : 0.0f;
        float _t11 = Math.min(4.0f, _t1 * _t1 + (_t2 * _t2 + (_t3 * _t3 + _t4 * _t4)));
        float _t13, _t14;
        if (_t11 > 4.0f - _t11) {
            _t13 = 1.0f - alpha;
            _t14 = alpha;
        } else {
            _t13 = _t5;
            _t14 = 1.0f - _t5;
        }
        return new FloatQuat(this.x * _t13 + targetX * _t14, this.y * _t13 + targetY * _t14, this.z * _t13 + targetZ * _t14, this.w * _t13 + targetW * _t14);
    }

    /**
     * Spherically interpolate along the shortest path between this quaternion and {@code target}
     * using the interpolation factor {@code alpha}.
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
     * @return the resulting quaternion
     */
    public FloatQuat slerpShortest(FloatQuat target, float alpha) {
        float targetX = target.x;
        float targetY = target.y;
        float targetZ = target.z;
        float targetW = target.w;
        if (!org.joml2.internal.FmaSwitch.ON) return slerpShortest_mulAdd(targetX, targetY, targetZ, targetW, alpha);
        float _t3 = java.lang.Math.fma(this.w, targetW, java.lang.Math.fma(this.z, targetZ, java.lang.Math.fma(this.x, targetX, this.y * targetY)));
        float _t5 = Math.min(1.0f, java.lang.Math.abs(_t3));
        float _t7 = alpha * Math.acos(_t5);
        float _t13 = _t5 < 1.0f ? Math.sinWithCos(_t7) / (float) java.lang.Math.sqrt(java.lang.Math.fma(-_t5, _t5, 1.0f)) : alpha;
        float _t14 = java.lang.Math.fma(-_t5, _t13, Math.cosWithSin(_t7));
        float _t15 = _t3 < 0.0f ? -_t13 : _t13;
        float _t20 = java.lang.Math.fma(this.x, _t14, targetX * _t15);
        float _t21 = java.lang.Math.fma(this.w, _t14, targetW * _t15);
        float _t22 = java.lang.Math.fma(this.z, _t14, targetZ * _t15);
        float _t23 = java.lang.Math.fma(this.y, _t14, targetY * _t15);
        float _t28 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t21, _t21, java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t20, _t20, _t23 * _t23))));
        return new FloatQuat(_t20 * _t28, _t23 * _t28, _t22 * _t28, _t21 * _t28);
    }

    /**
     * Spherically interpolate along the shortest path between this quaternion and ({@code targetX},
     * {@code targetY}, {@code targetZ}, {@code targetW}) using the interpolation factor
     * {@code alpha}.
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
     * @return the resulting quaternion
     */
    public FloatQuat slerpShortest(float targetX, float targetY, float targetZ, float targetW, float alpha) {
        if (!org.joml2.internal.FmaSwitch.ON) return slerpShortest_mulAdd(targetX, targetY, targetZ, targetW, alpha);
        float _t3 = java.lang.Math.fma(this.w, targetW, java.lang.Math.fma(this.z, targetZ, java.lang.Math.fma(this.x, targetX, this.y * targetY)));
        float _t5 = Math.min(1.0f, java.lang.Math.abs(_t3));
        float _t7 = alpha * Math.acos(_t5);
        float _t13 = _t5 < 1.0f ? Math.sinWithCos(_t7) / (float) java.lang.Math.sqrt(java.lang.Math.fma(-_t5, _t5, 1.0f)) : alpha;
        float _t14 = java.lang.Math.fma(-_t5, _t13, Math.cosWithSin(_t7));
        float _t15 = _t3 < 0.0f ? -_t13 : _t13;
        float _t20 = java.lang.Math.fma(this.x, _t14, targetX * _t15);
        float _t21 = java.lang.Math.fma(this.w, _t14, targetW * _t15);
        float _t22 = java.lang.Math.fma(this.z, _t14, targetZ * _t15);
        float _t23 = java.lang.Math.fma(this.y, _t14, targetY * _t15);
        float _t28 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t21, _t21, java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t20, _t20, _t23 * _t23))));
        return new FloatQuat(_t20 * _t28, _t23 * _t28, _t22 * _t28, _t21 * _t28);
    }

    /** {@code slerpShortest} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatQuat slerpShortest_mulAdd(float targetX, float targetY, float targetZ, float targetW, float alpha) {
        float _t3 = this.w * targetW + (this.z * targetZ + (this.x * targetX + this.y * targetY));
        float _t5 = Math.min(1.0f, java.lang.Math.abs(_t3));
        float _t7 = alpha * Math.acos(_t5);
        float _t13 = _t5 < 1.0f ? Math.sinWithCos(_t7) / (float) java.lang.Math.sqrt(1.0f - _t5 * _t5) : alpha;
        float _t14 = Math.cosWithSin(_t7) - _t5 * _t13;
        float _t15 = _t3 < 0.0f ? -_t13 : _t13;
        float _t20 = this.x * _t14 + targetX * _t15;
        float _t21 = this.w * _t14 + targetW * _t15;
        float _t22 = this.z * _t14 + targetZ * _t15;
        float _t23 = this.y * _t14 + targetY * _t15;
        float _t28 = 1.0f / (float) java.lang.Math.sqrt(_t21 * _t21 + (_t22 * _t22 + (_t20 * _t20 + _t23 * _t23)));
        return new FloatQuat(_t20 * _t28, _t23 * _t28, _t22 * _t28, _t21 * _t28);
    }

    /**
     * Perform spherical quadrangle interpolation (SQUAD) between this quaternion (the start
     * rotation) and the target rotation, shaped by the two inner control quaternions.
     * <p>
     * Valid input: this quaternion must have unit length; {@code control0} must have unit length;
     * {@code control1} must have unit length; {@code target} must have unit length; {@code t} must
     * lie in {@code [0, 1]}.
     *
     * @param control0 the inner control quaternion associated with the start rotation
     * @param control1 the inner control quaternion associated with the end rotation
     * @param target the target rotation
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @return the resulting quaternion
     */
    public FloatQuat squad(FloatQuat control0, FloatQuat control1, FloatQuat target, float t) {
        float control0X = control0.x;
        float control0Y = control0.y;
        float control0Z = control0.z;
        float control0W = control0.w;
        float control1X = control1.x;
        float control1Y = control1.y;
        float control1Z = control1.z;
        float control1W = control1.w;
        float targetX = target.x;
        float targetY = target.y;
        float targetZ = target.z;
        float targetW = target.w;
        if (!org.joml2.internal.FmaSwitch.ON) return squad_mulAdd(control0X, control0Y, control0Z, control0W, control1X, control1Y, control1Z, control1W, targetX, targetY, targetZ, targetW, t);
        float _t0 = 1.0f - t;
        float _t2 = control0W + control1W;
        float _t3 = control0Z + control1Z;
        float _t4 = control0X + control1X;
        float _t5 = control0Y + control1Y;
        float _t7 = this.w + targetW;
        float _t8 = this.z + targetZ;
        float _t9 = this.x + targetX;
        float _t10 = this.y + targetY;
        return squad_s14071083_3_fma(control0X, control0Y, control0Z, control0W, control1X, control1Y, control1Z, control1W, targetX, targetY, targetZ, targetW, t, _t0, Math.min(t, _t0), Math.min(4.0f, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5)))), Math.min(4.0f, java.lang.Math.fma(_t7, _t7, java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10)))));
    }

    /**
     * Perform spherical quadrangle interpolation (SQUAD) between this quaternion (the start
     * rotation) and the target rotation, shaped by the two inner control quaternions.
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
     * @return the resulting quaternion
     */
    public FloatQuat squad(float control0X, float control0Y, float control0Z, float control0W, float control1X, float control1Y, float control1Z, float control1W, float targetX, float targetY, float targetZ, float targetW, float t) {
        if (!org.joml2.internal.FmaSwitch.ON) return squad_mulAdd(control0X, control0Y, control0Z, control0W, control1X, control1Y, control1Z, control1W, targetX, targetY, targetZ, targetW, t);
        float _t0 = 1.0f - t;
        float _t2 = control0W + control1W;
        float _t3 = control0Z + control1Z;
        float _t4 = control0X + control1X;
        float _t5 = control0Y + control1Y;
        float _t7 = this.w + targetW;
        float _t8 = this.z + targetZ;
        float _t9 = this.x + targetX;
        float _t10 = this.y + targetY;
        return squad_s14071083_3_fma(control0X, control0Y, control0Z, control0W, control1X, control1Y, control1Z, control1W, targetX, targetY, targetZ, targetW, t, _t0, Math.min(t, _t0), Math.min(4.0f, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5)))), Math.min(4.0f, java.lang.Math.fma(_t7, _t7, java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10)))));
    }

    /** {@code squad} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatQuat squad_mulAdd(float control0X, float control0Y, float control0Z, float control0W, float control1X, float control1Y, float control1Z, float control1W, float targetX, float targetY, float targetZ, float targetW, float t) {
        float _t0 = 1.0f - t;
        float _t2 = control0W + control1W;
        float _t3 = control0Z + control1Z;
        float _t4 = control0X + control1X;
        float _t5 = control0Y + control1Y;
        float _t7 = this.w + targetW;
        float _t8 = this.z + targetZ;
        float _t9 = this.x + targetX;
        float _t10 = this.y + targetY;
        return squad_s14071083_3_mulAdd(control0X, control0Y, control0Z, control0W, control1X, control1Y, control1Z, control1W, targetX, targetY, targetZ, targetW, t, _t0, Math.min(t, _t0), Math.min(4.0f, _t2 * _t2 + (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5))), Math.min(4.0f, _t7 * _t7 + (_t8 * _t8 + (_t9 * _t9 + _t10 * _t10))));
    }

    /** Part 1 of {@code squad}, split to fit the inline budget; reached only through it. */
    private float[] squad_s14071083_1_fma(float control0X, float control0Y, float control0Z, float control0W, float control1X, float control1Y, float control1Z, float control1W, float targetX, float targetY, float targetZ, float targetW, float _t56, float _t57, float _t58, float _t59) {
        return new float[] {java.lang.Math.fma(control0X, _t56, control1X * _t57), java.lang.Math.fma(control0W, _t56, control1W * _t57), java.lang.Math.fma(this.w, _t58, targetW * _t59), java.lang.Math.fma(control0Z, _t56, control1Z * _t57), java.lang.Math.fma(this.z, _t58, targetZ * _t59), java.lang.Math.fma(this.x, _t58, targetX * _t59), java.lang.Math.fma(control0Y, _t56, control1Y * _t57), java.lang.Math.fma(this.y, _t58, targetY * _t59)};
    }

    /** Part 1 of {@code squad}, split to fit the inline budget; reached only through it. */
    private float[] squad_s14071083_1_mulAdd(float control0X, float control0Y, float control0Z, float control0W, float control1X, float control1Y, float control1Z, float control1W, float targetX, float targetY, float targetZ, float targetW, float _t56, float _t57, float _t58, float _t59) {
        return new float[] {control0X * _t56 + control1X * _t57, control0W * _t56 + control1W * _t57, this.w * _t58 + targetW * _t59, control0Z * _t56 + control1Z * _t57, this.z * _t58 + targetZ * _t59, this.x * _t58 + targetX * _t59, control0Y * _t56 + control1Y * _t57, this.y * _t58 + targetY * _t59};
    }

    /** Part 2 of {@code squad}, split to fit the inline budget; reached only through it. */
    private FloatQuat squad_s14071083_2_fma(float t, float _t0, float[] _bundle0) {
        float _t68 = _bundle0[0];
        float _t69 = _bundle0[1];
        float _t70 = _bundle0[2];
        float _t71 = _bundle0[3];
        float _t72 = _bundle0[4];
        float _t73 = _bundle0[5];
        float _t74 = _bundle0[6];
        float _t75 = _bundle0[7];
        float _t11 = _t0 * (t + t);
        float _t76 = _t69 + _t70;
        float _t77 = _t71 + _t72;
        float _t78 = _t68 + _t73;
        float _t79 = _t74 + _t75;
        float _t84 = Math.min(4.0f, java.lang.Math.fma(_t76, _t76, java.lang.Math.fma(_t77, _t77, java.lang.Math.fma(_t78, _t78, _t79 * _t79))));
        float _t86 = 4.0f - _t84;
        float _t89 = _t11 * quatArcAngle_fma(_t84);
        float _t93 = (float) java.lang.Math.sqrt(_t86 * _t84);
        float _t96 = _t84 > _t86 ? _t11 : 0.0f;
        float _t98 = 2.0f / _t93 * Math.sinWithCos(_t89);
        float _t100, _t101;
        if (_t93 > 2.0E-6f) {
            _t100 = _t98;
            _t101 = java.lang.Math.fma(java.lang.Math.fma(-0.5f, _t84, 1.0f), _t98, Math.cosWithSin(_t89));
        } else {
            _t100 = _t96;
            _t101 = 1.0f - _t96;
        }
        float _sfx0 = java.lang.Math.fma(_t68, _t100, _t73 * _t101);
        float _sfx1 = java.lang.Math.fma(_t74, _t100, _t75 * _t101);
        float _sfx2 = java.lang.Math.fma(_t71, _t100, _t72 * _t101);
        float _sfx3 = java.lang.Math.fma(_t69, _t100, _t70 * _t101);
        return new FloatQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /** Part 2 of {@code squad}, split to fit the inline budget; reached only through it. */
    private FloatQuat squad_s14071083_2_mulAdd(float t, float _t0, float[] _bundle0) {
        float _t68 = _bundle0[0];
        float _t69 = _bundle0[1];
        float _t70 = _bundle0[2];
        float _t71 = _bundle0[3];
        float _t72 = _bundle0[4];
        float _t73 = _bundle0[5];
        float _t74 = _bundle0[6];
        float _t75 = _bundle0[7];
        float _t11 = _t0 * (t + t);
        float _t76 = _t69 + _t70;
        float _t77 = _t71 + _t72;
        float _t78 = _t68 + _t73;
        float _t79 = _t74 + _t75;
        float _t84 = Math.min(4.0f, _t76 * _t76 + (_t77 * _t77 + (_t78 * _t78 + _t79 * _t79)));
        float _t86 = 4.0f - _t84;
        float _t89 = _t11 * quatArcAngle_mulAdd(_t84);
        float _t93 = (float) java.lang.Math.sqrt(_t86 * _t84);
        float _t96 = _t84 > _t86 ? _t11 : 0.0f;
        float _t98 = 2.0f / _t93 * Math.sinWithCos(_t89);
        float _t100, _t101;
        if (_t93 > 2.0E-6f) {
            _t100 = _t98;
            _t101 = (1.0f - 0.5f * _t84) * _t98 + Math.cosWithSin(_t89);
        } else {
            _t100 = _t96;
            _t101 = 1.0f - _t96;
        }
        float _sfx0 = _t68 * _t100 + _t73 * _t101;
        float _sfx1 = _t74 * _t100 + _t75 * _t101;
        float _sfx2 = _t71 * _t100 + _t72 * _t101;
        float _sfx3 = _t69 * _t100 + _t70 * _t101;
        return new FloatQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /** Piece 2 of {@code squad}, split to fit the inline budget; reached only through it. */
    private FloatQuat squad_s14071083_3_fma(float control0X, float control0Y, float control0Z, float control0W, float control1X, float control1Y, float control1Z, float control1W, float targetX, float targetY, float targetZ, float targetW, float t, float _t0, float _t6, float _t20, float _t21) {
        float _t24 = 4.0f - _t20;
        float _t25 = 4.0f - _t21;
        float _t30 = _t6 * quatArcAngle_fma(_t20);
        float _t31 = _t6 * quatArcAngle_fma(_t21);
        float _t38 = (float) java.lang.Math.sqrt(_t24 * _t20);
        float _t40 = (float) java.lang.Math.sqrt(_t25 * _t21);
        float _t44 = _t20 > _t24 ? _t6 : 0.0f;
        float _t45 = _t21 > _t25 ? _t6 : 0.0f;
        float _t48 = 2.0f / _t38 * Math.sinWithCos(_t30);
        float _t49 = 2.0f / _t40 * Math.sinWithCos(_t31);
        float _t52, _t54;
        if (_t38 > 2.0E-6f) {
            _t52 = _t48;
            _t54 = java.lang.Math.fma(java.lang.Math.fma(-0.5f, _t20, 1.0f), _t48, Math.cosWithSin(_t30));
        } else {
            _t52 = _t44;
            _t54 = 1.0f - _t44;
        }
        float _t53, _t55;
        if (_t40 > 2.0E-6f) {
            _t53 = _t49;
            _t55 = java.lang.Math.fma(java.lang.Math.fma(-0.5f, _t21, 1.0f), _t49, Math.cosWithSin(_t31));
        } else {
            _t53 = _t45;
            _t55 = 1.0f - _t45;
        }
        float _t56, _t57, _t58, _t59;
        if (t < 0.5f) {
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
        float[] _bundle0 = squad_s14071083_1_fma(control0X, control0Y, control0Z, control0W, control1X, control1Y, control1Z, control1W, targetX, targetY, targetZ, targetW, _t56, _t57, _t58, _t59);
        return squad_s14071083_2_fma(t, _t0, _bundle0);
    }

    /** Piece 2 of {@code squad}, split to fit the inline budget; reached only through it. */
    private FloatQuat squad_s14071083_3_mulAdd(float control0X, float control0Y, float control0Z, float control0W, float control1X, float control1Y, float control1Z, float control1W, float targetX, float targetY, float targetZ, float targetW, float t, float _t0, float _t6, float _t20, float _t21) {
        float _t24 = 4.0f - _t20;
        float _t25 = 4.0f - _t21;
        float _t30 = _t6 * quatArcAngle_mulAdd(_t20);
        float _t31 = _t6 * quatArcAngle_mulAdd(_t21);
        float _t38 = (float) java.lang.Math.sqrt(_t24 * _t20);
        float _t40 = (float) java.lang.Math.sqrt(_t25 * _t21);
        float _t44 = _t20 > _t24 ? _t6 : 0.0f;
        float _t45 = _t21 > _t25 ? _t6 : 0.0f;
        float _t48 = 2.0f / _t38 * Math.sinWithCos(_t30);
        float _t49 = 2.0f / _t40 * Math.sinWithCos(_t31);
        float _t52, _t54;
        if (_t38 > 2.0E-6f) {
            _t52 = _t48;
            _t54 = (1.0f - 0.5f * _t20) * _t48 + Math.cosWithSin(_t30);
        } else {
            _t52 = _t44;
            _t54 = 1.0f - _t44;
        }
        float _t53, _t55;
        if (_t40 > 2.0E-6f) {
            _t53 = _t49;
            _t55 = (1.0f - 0.5f * _t21) * _t49 + Math.cosWithSin(_t31);
        } else {
            _t53 = _t45;
            _t55 = 1.0f - _t45;
        }
        float _t56, _t57, _t58, _t59;
        if (t < 0.5f) {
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
        float[] _bundle0 = squad_s14071083_1_mulAdd(control0X, control0Y, control0Z, control0W, control1X, control1Y, control1Z, control1W, targetX, targetY, targetZ, targetW, _t56, _t57, _t58, _t59);
        return squad_s14071083_2_mulAdd(t, _t0, _bundle0);
    }

    /**
     * Multiply this quaternion by {@code other}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this quaternion and {@code R} is the other
     * operand. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the right operand
     * @return the resulting quaternion
     */
    public FloatQuat mul(FloatQuat other) {
        float otherX = other.x;
        float otherY = other.y;
        float otherZ = other.z;
        float otherW = other.w;
        if (org.joml2.internal.FmaSwitch.ON) {
            return new FloatQuat(java.lang.Math.fma(otherX, this.w, otherW * this.x) + java.lang.Math.fma(otherZ, this.y, -(otherY * this.z)), java.lang.Math.fma(otherX, this.z, otherW * this.y) + java.lang.Math.fma(otherY, this.w, otherZ * -this.x), java.lang.Math.fma(otherY, this.x, otherZ * this.w) + java.lang.Math.fma(otherW, this.z, -(otherX * this.y)), java.lang.Math.fma(otherW, this.w, otherX * -this.x) - java.lang.Math.fma(otherY, this.y, otherZ * this.z));
        } else {
            return new FloatQuat(otherX * this.w + otherW * this.x + (otherZ * this.y - otherY * this.z), otherX * this.z + otherW * this.y + (otherY * this.w - otherZ * this.x), otherY * this.x + otherZ * this.w + (otherW * this.z - otherX * this.y), otherW * this.w - otherX * this.x - (otherY * this.y + otherZ * this.z));
        }
    }

    /**
     * Multiply this quaternion by ({@code otherX}, {@code otherY}, {@code otherZ}, {@code otherW}).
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
     * @return the resulting quaternion
     */
    public FloatQuat mul(float otherX, float otherY, float otherZ, float otherW) {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new FloatQuat(java.lang.Math.fma(otherX, this.w, otherW * this.x) + java.lang.Math.fma(otherZ, this.y, -(otherY * this.z)), java.lang.Math.fma(otherX, this.z, otherW * this.y) + java.lang.Math.fma(otherY, this.w, otherZ * -this.x), java.lang.Math.fma(otherY, this.x, otherZ * this.w) + java.lang.Math.fma(otherW, this.z, -(otherX * this.y)), java.lang.Math.fma(otherW, this.w, otherX * -this.x) - java.lang.Math.fma(otherY, this.y, otherZ * this.z));
        } else {
            return new FloatQuat(otherX * this.w + otherW * this.x + (otherZ * this.y - otherY * this.z), otherX * this.z + otherW * this.y + (otherY * this.w - otherZ * this.x), otherY * this.x + otherZ * this.w + (otherW * this.z - otherX * this.y), otherW * this.w - otherX * this.x - (otherY * this.y + otherZ * this.z));
        }
    }

    /**
     * Pre-multiply the transformation {@code other} onto this quaternion.
     * <p>
     * The result is {@code T * Q}, where {@code Q} is this quaternion and {@code T} is the given
     * transformation. In {@code T * Q * v}, {@code T} acts last.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the left operand
     * @return the resulting quaternion
     */
    public FloatQuat preMul(FloatQuat other) {
        float otherX = other.x;
        float otherY = other.y;
        float otherZ = other.z;
        float otherW = other.w;
        if (org.joml2.internal.FmaSwitch.ON) {
            return new FloatQuat(java.lang.Math.fma(otherX, this.w, otherW * this.x) + java.lang.Math.fma(otherY, this.z, -(otherZ * this.y)), java.lang.Math.fma(otherY, this.w, otherZ * this.x) + java.lang.Math.fma(otherW, this.y, -otherX * this.z), java.lang.Math.fma(otherX, this.y, otherW * this.z) + java.lang.Math.fma(otherZ, this.w, -(otherY * this.x)), java.lang.Math.fma(otherW, this.w, -otherX * this.x) - java.lang.Math.fma(otherY, this.y, otherZ * this.z));
        } else {
            return new FloatQuat(otherX * this.w + otherW * this.x + (otherY * this.z - otherZ * this.y), otherY * this.w + otherZ * this.x + (otherW * this.y - otherX * this.z), otherX * this.y + otherW * this.z + (otherZ * this.w - otherY * this.x), otherW * this.w - otherX * this.x - (otherY * this.y + otherZ * this.z));
        }
    }

    /**
     * Pre-multiply the transformation ({@code otherX}, {@code otherY}, {@code otherZ},
     * {@code otherW}) onto this quaternion.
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
     * @return the resulting quaternion
     */
    public FloatQuat preMul(float otherX, float otherY, float otherZ, float otherW) {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new FloatQuat(java.lang.Math.fma(otherX, this.w, otherW * this.x) + java.lang.Math.fma(otherY, this.z, -(otherZ * this.y)), java.lang.Math.fma(otherY, this.w, otherZ * this.x) + java.lang.Math.fma(otherW, this.y, -otherX * this.z), java.lang.Math.fma(otherX, this.y, otherW * this.z) + java.lang.Math.fma(otherZ, this.w, -(otherY * this.x)), java.lang.Math.fma(otherW, this.w, -otherX * this.x) - java.lang.Math.fma(otherY, this.y, otherZ * this.z));
        } else {
            return new FloatQuat(otherX * this.w + otherW * this.x + (otherY * this.z - otherZ * this.y), otherY * this.w + otherZ * this.x + (otherW * this.y - otherX * this.z), otherX * this.y + otherW * this.z + (otherZ * this.w - otherY * this.x), otherW * this.w - otherX * this.x - (otherY * this.y + otherZ * this.z));
        }
    }

    /**
     * Add {@code other} scaled by {@code weight} to this quaternion.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the quaternion to scale and add
     * @param weight the factor to scale {@code other} by before adding
     * @return the resulting quaternion
     */
    public FloatQuat addScaled(FloatQuat other, float weight) {
        float otherX = other.x;
        float otherY = other.y;
        float otherZ = other.z;
        float otherW = other.w;
        if (org.joml2.internal.FmaSwitch.ON) {
            return new FloatQuat(java.lang.Math.fma(weight, otherX, this.x), java.lang.Math.fma(weight, otherY, this.y), java.lang.Math.fma(weight, otherZ, this.z), java.lang.Math.fma(weight, otherW, this.w));
        } else {
            return new FloatQuat(weight * otherX + this.x, weight * otherY + this.y, weight * otherZ + this.z, weight * otherW + this.w);
        }
    }

    /**
     * Add ({@code otherX}, {@code otherY}, {@code otherZ}, {@code otherW}) scaled by {@code weight}
     * to this quaternion.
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
     * @return the resulting quaternion
     */
    public FloatQuat addScaled(float otherX, float otherY, float otherZ, float otherW, float weight) {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new FloatQuat(java.lang.Math.fma(weight, otherX, this.x), java.lang.Math.fma(weight, otherY, this.y), java.lang.Math.fma(weight, otherZ, this.z), java.lang.Math.fma(weight, otherW, this.w));
        } else {
            return new FloatQuat(weight * otherX + this.x, weight * otherY + this.y, weight * otherZ + this.z, weight * otherW + this.w);
        }
    }

    /**
     * Compute the rotation angle of this quaternion in radians.
     * <p>
     * Using {@code atan2} preserves {@code float} precision near zero, where {@code acos} loses
     * accuracy.
     * <p>
     * Result range: {@code [0, 2*PI]}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the rotation angle of this quaternion in radians
     */
    public float angle() {
        if (org.joml2.internal.FmaSwitch.ON) {
            return 2.0f * Math.atan2((float) java.lang.Math.sqrt(java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y))), this.w);
        } else {
            return 2.0f * Math.atan2((float) java.lang.Math.sqrt(this.z * this.z + (this.x * this.x + this.y * this.y)), this.w);
        }
    }

    /**
     * Compute the shortest angle in radians between the rotations of this quaternion and
     * {@code other}, in {@code [0, PI]} (zero for a quaternion and its negation).
     * <p>
     * Using {@code atan2} preserves {@code float} precision near zero, where {@code acos} loses
     * accuracy.
     * <p>
     * Valid input: this quaternion must have unit length; {@code other} must have unit length.
     *
     * @param other the quaternion to measure the angle to
     * @return the shortest angle in radians between the rotations of this quaternion and
     *        {@code other}, in {@code [0, PI]} (zero for a quaternion and its negation)
     */
    public float angleTo(FloatQuat other) {
        float otherX = other.x;
        float otherY = other.y;
        float otherZ = other.z;
        float otherW = other.w;
        if (!org.joml2.internal.FmaSwitch.ON) return angleTo_mulAdd(otherX, otherY, otherZ, otherW);
        float _t7 = java.lang.Math.fma(otherW, this.w, java.lang.Math.fma(otherZ, this.z, java.lang.Math.fma(otherX, this.x, otherY * this.y)));
        float _t8 = java.lang.Math.abs(_t7);
        float _t9 = _t7 < 0.0f ? -1.0f : 1.0f;
        float _t10 = java.lang.Math.fma(-otherW, _t9, this.w);
        float _t11 = java.lang.Math.fma(-otherZ, _t9, this.z);
        float _t12 = java.lang.Math.fma(-otherX, _t9, this.x);
        float _t13 = java.lang.Math.fma(-otherY, _t9, this.y);
        float _t17 = java.lang.Math.fma(_t10, _t10, java.lang.Math.fma(_t11, _t11, java.lang.Math.fma(_t12, _t12, _t13 * _t13)));
        return 2.0f * Math.atan2((float) java.lang.Math.sqrt(_t17 * java.lang.Math.fma(0.25f, _t17, _t8)), _t8);
    }

    /**
     * Compute the shortest angle in radians between the rotations of this quaternion and
     * ({@code otherX}, {@code otherY}, {@code otherZ}, {@code otherW}), in {@code [0, PI]} (zero
     * for a quaternion and its negation).
     * <p>
     * Using {@code atan2} preserves {@code float} precision near zero, where {@code acos} loses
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
    public float angleTo(float otherX, float otherY, float otherZ, float otherW) {
        if (!org.joml2.internal.FmaSwitch.ON) return angleTo_mulAdd(otherX, otherY, otherZ, otherW);
        float _t7 = java.lang.Math.fma(otherW, this.w, java.lang.Math.fma(otherZ, this.z, java.lang.Math.fma(otherX, this.x, otherY * this.y)));
        float _t8 = java.lang.Math.abs(_t7);
        float _t9 = _t7 < 0.0f ? -1.0f : 1.0f;
        float _t10 = java.lang.Math.fma(-otherW, _t9, this.w);
        float _t11 = java.lang.Math.fma(-otherZ, _t9, this.z);
        float _t12 = java.lang.Math.fma(-otherX, _t9, this.x);
        float _t13 = java.lang.Math.fma(-otherY, _t9, this.y);
        float _t17 = java.lang.Math.fma(_t10, _t10, java.lang.Math.fma(_t11, _t11, java.lang.Math.fma(_t12, _t12, _t13 * _t13)));
        return 2.0f * Math.atan2((float) java.lang.Math.sqrt(_t17 * java.lang.Math.fma(0.25f, _t17, _t8)), _t8);
    }

    /** {@code angleTo} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private float angleTo_mulAdd(float otherX, float otherY, float otherZ, float otherW) {
        float _t7 = otherW * this.w + (otherZ * this.z + (otherX * this.x + otherY * this.y));
        float _t8 = java.lang.Math.abs(_t7);
        float _t9 = _t7 < 0.0f ? -1.0f : 1.0f;
        float _t10 = this.w - otherW * _t9;
        float _t11 = this.z - otherZ * _t9;
        float _t12 = this.x - otherX * _t9;
        float _t13 = this.y - otherY * _t9;
        float _t17 = _t10 * _t10 + (_t11 * _t11 + (_t12 * _t12 + _t13 * _t13));
        return 2.0f * Math.atan2((float) java.lang.Math.sqrt(_t17 * (0.25f * _t17 + _t8)), _t8);
    }

    /**
     * Get the normalized rotation axis of this quaternion (zero when the rotation angle is zero).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the resulting vector
     */
    public Float3 axis() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t2 = java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y));
            float _t4 = _t2 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t2) : 0.0f;
            return new Float3(this.x * _t4, this.y * _t4, this.z * _t4);
        } else {
            float _t2 = this.z * this.z + (this.x * this.x + this.y * this.y);
            float _t4 = _t2 != 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t2) : 0.0f;
            return new Float3(this.x * _t4, this.y * _t4, this.z * _t4);
        }
    }

    /**
     * Compute the nonnegative {@code w} that gives this quaternion unit length for its current
     * {@code x}, {@code y} and {@code z}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the resulting quaternion
     */
    public FloatQuat calculateW() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t0 = java.lang.Math.abs(this.x);
            float _t1 = java.lang.Math.abs(this.y);
            float _t2 = java.lang.Math.abs(this.z);
            float _t3 = Math.max(_t0, _t1);
            float _t4 = Math.min(_t0, _t1);
            float _t5 = Math.min(_t3, _t2);
            float _t6 = Math.max(_t3, _t2);
            return new FloatQuat(this.x, this.y, this.z, (float) java.lang.Math.sqrt(Math.max(0.0f, java.lang.Math.fma(-_t5, _t5, java.lang.Math.fma(-_t4, _t4, java.lang.Math.fma(-_t6, _t6, 1.0f))))));
        } else {
            float _t0 = java.lang.Math.abs(this.x);
            float _t1 = java.lang.Math.abs(this.y);
            float _t2 = java.lang.Math.abs(this.z);
            float _t3 = Math.max(_t0, _t1);
            float _t4 = Math.min(_t0, _t1);
            float _t5 = Math.min(_t3, _t2);
            float _t6 = Math.max(_t3, _t2);
            return new FloatQuat(this.x, this.y, this.z, (float) java.lang.Math.sqrt(Math.max(0.0f, 1.0f - _t6 * _t6 - _t4 * _t4 - _t5 * _t5)));
        }
    }

    /**
     * Conjugate this quaternion.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the resulting quaternion
     */
    public FloatQuat conjugate() {
        return new FloatQuat(-this.x, -this.y, -this.z, this.w);
    }

    /**
     * Conjugate this quaternion by {@code q}, i.e. compute {@code q * this * q^-1}.
     * <p>
     * Valid input: {@code q} must have unit length.
     *
     * @param q the quaternion to conjugate by
     * @return the resulting quaternion
     */
    public FloatQuat conjugateBy(FloatQuat q) {
        float qX = q.x;
        float qY = q.y;
        float qZ = q.z;
        float qW = q.w;
        if (!org.joml2.internal.FmaSwitch.ON) return conjugateBy_mulAdd(qX, qY, qZ, qW);
        float _t0 = -qY;
        float _t13 = java.lang.Math.fma(_t0, this.x, java.lang.Math.fma(qX, this.y, qW * this.z));
        float _t14 = java.lang.Math.fma(qZ, this.x, java.lang.Math.fma(qW, this.y, -(qX * this.z)));
        float _t15 = java.lang.Math.fma(qW, this.x, java.lang.Math.fma(qY, this.z, -qZ * this.y));
        float _t16 = -(qX * this.x) - java.lang.Math.fma(qY, this.y, qZ * this.z);
        return new FloatQuat(java.lang.Math.fma(qY, _t13, -qZ * _t14) + java.lang.Math.fma(qW, _t15, -qX * _t16), java.lang.Math.fma(qZ, _t15, -(qY * _t16)) + java.lang.Math.fma(qW, _t14, -qX * _t13), java.lang.Math.fma(qX, _t14, qW * _t13) + java.lang.Math.fma(_t0, _t15, -qZ * _t16), this.w);
    }

    /**
     * Conjugate this quaternion by ({@code qX}, {@code qY}, {@code qZ}, {@code qW}), i.e. compute
     * {@code q * this * q^-1}.
     * <p>
     * Valid input: {@code (qX, qY, qZ, qW)} must have unit length.
     *
     * @param qX the {@code x} component of the quaternion {@code (qX, qY, qZ, qW)}
     * @param qY the {@code y} component of the quaternion {@code (qX, qY, qZ, qW)}
     * @param qZ the {@code z} component of the quaternion {@code (qX, qY, qZ, qW)}
     * @param qW the {@code w} component of the quaternion {@code (qX, qY, qZ, qW)}
     * @return the resulting quaternion
     */
    public FloatQuat conjugateBy(float qX, float qY, float qZ, float qW) {
        if (!org.joml2.internal.FmaSwitch.ON) return conjugateBy_mulAdd(qX, qY, qZ, qW);
        float _t0 = -qY;
        float _t13 = java.lang.Math.fma(_t0, this.x, java.lang.Math.fma(qX, this.y, qW * this.z));
        float _t14 = java.lang.Math.fma(qZ, this.x, java.lang.Math.fma(qW, this.y, -(qX * this.z)));
        float _t15 = java.lang.Math.fma(qW, this.x, java.lang.Math.fma(qY, this.z, -qZ * this.y));
        float _t16 = -(qX * this.x) - java.lang.Math.fma(qY, this.y, qZ * this.z);
        return new FloatQuat(java.lang.Math.fma(qY, _t13, -qZ * _t14) + java.lang.Math.fma(qW, _t15, -qX * _t16), java.lang.Math.fma(qZ, _t15, -(qY * _t16)) + java.lang.Math.fma(qW, _t14, -qX * _t13), java.lang.Math.fma(qX, _t14, qW * _t13) + java.lang.Math.fma(_t0, _t15, -qZ * _t16), this.w);
    }

    /** {@code conjugateBy} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatQuat conjugateBy_mulAdd(float qX, float qY, float qZ, float qW) {
        float _t0 = -qY;
        float _t13 = _t0 * this.x + (qX * this.y + qW * this.z);
        float _t14 = qZ * this.x + (qW * this.y - qX * this.z);
        float _t15 = qW * this.x + (qY * this.z - qZ * this.y);
        float _t16 = -(qX * this.x) - (qY * this.y + qZ * this.z);
        return new FloatQuat(qY * _t13 - qZ * _t14 + (qW * _t15 - qX * _t16), qZ * _t15 - qY * _t16 + (qW * _t14 - qX * _t13), qX * _t14 + qW * _t13 + (_t0 * _t15 - qZ * _t16), this.w);
    }

    /**
     * Find the rotation {@code D} that satisfies {@code this * D = other}
     * ({@code D = this^-1 * other}).
     * <p>
     * Valid input: this quaternion must be non-zero.
     *
     * @param other the target quaternion, reached by composing this quaternion with the result
     * @return the resulting quaternion
     */
    public FloatQuat difference(FloatQuat other) {
        float otherX = other.x;
        float otherY = other.y;
        float otherZ = other.z;
        float otherW = other.w;
        if (!org.joml2.internal.FmaSwitch.ON) return difference_mulAdd(otherX, otherY, otherZ, otherW);
        float _t3_inv = 1.0f / java.lang.Math.fma(this.w, this.w, java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y)));
        float _sp1 = _t3_inv * this.z;
        float _sp0 = this.y * _t3_inv;
        return new FloatQuat((java.lang.Math.fma(otherX, this.w, -otherW * this.x) + java.lang.Math.fma(otherY, this.z, -otherZ * this.y)) * _t3_inv, java.lang.Math.fma(java.lang.Math.fma(otherY, this.w, otherZ * this.x), _t3_inv, java.lang.Math.fma(-otherX, _sp1, -otherW * _sp0)), (java.lang.Math.fma(otherX, this.y, -otherW * this.z) + java.lang.Math.fma(otherZ, this.w, -otherY * this.x)) * _t3_inv, java.lang.Math.fma(java.lang.Math.fma(otherX, this.x, otherW * this.w), _t3_inv, java.lang.Math.fma(otherZ, _sp1, otherY * _sp0)));
    }

    /**
     * Find the rotation {@code D} that satisfies
     * {@code this * D = (otherX, otherY, otherZ, otherW)}
     * ({@code D = this^-1 * (otherX, otherY, otherZ, otherW)}).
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
     * @return the resulting quaternion
     */
    public FloatQuat difference(float otherX, float otherY, float otherZ, float otherW) {
        if (!org.joml2.internal.FmaSwitch.ON) return difference_mulAdd(otherX, otherY, otherZ, otherW);
        float _t3_inv = 1.0f / java.lang.Math.fma(this.w, this.w, java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y)));
        float _sp1 = _t3_inv * this.z;
        float _sp0 = this.y * _t3_inv;
        return new FloatQuat((java.lang.Math.fma(otherX, this.w, -otherW * this.x) + java.lang.Math.fma(otherY, this.z, -otherZ * this.y)) * _t3_inv, java.lang.Math.fma(java.lang.Math.fma(otherY, this.w, otherZ * this.x), _t3_inv, java.lang.Math.fma(-otherX, _sp1, -otherW * _sp0)), (java.lang.Math.fma(otherX, this.y, -otherW * this.z) + java.lang.Math.fma(otherZ, this.w, -otherY * this.x)) * _t3_inv, java.lang.Math.fma(java.lang.Math.fma(otherX, this.x, otherW * this.w), _t3_inv, java.lang.Math.fma(otherZ, _sp1, otherY * _sp0)));
    }

    /** {@code difference} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatQuat difference_mulAdd(float otherX, float otherY, float otherZ, float otherW) {
        float _t3_inv = 1.0f / (this.w * this.w + (this.z * this.z + (this.x * this.x + this.y * this.y)));
        float _sp1 = _t3_inv * this.z;
        float _sp0 = this.y * _t3_inv;
        return new FloatQuat((otherX * this.w - otherW * this.x + (otherY * this.z - otherZ * this.y)) * _t3_inv, (otherY * this.w + otherZ * this.x) * _t3_inv + (-otherX * _sp1 - otherW * _sp0), (otherX * this.y - otherW * this.z + (otherZ * this.w - otherY * this.x)) * _t3_inv, (otherX * this.x + otherW * this.w) * _t3_inv + (otherZ * _sp1 + otherY * _sp0));
    }

    /**
     * Compute the dot product of this quaternion and {@code other}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the other operand of the dot product
     * @return the dot product of this quaternion and {@code other}
     */
    public float dot(FloatQuat other) {
        float otherX = other.x;
        float otherY = other.y;
        float otherZ = other.z;
        float otherW = other.w;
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
    public float dot(float otherX, float otherY, float otherZ, float otherW) {
        if (org.joml2.internal.FmaSwitch.ON) {
            return java.lang.Math.fma(otherW, this.w, java.lang.Math.fma(otherZ, this.z, java.lang.Math.fma(otherX, this.x, otherY * this.y)));
        } else {
            return otherW * this.w + (otherZ * this.z + (otherX * this.x + otherY * this.y));
        }
    }

    /**
     * Compute the exponential of this quaternion.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the resulting quaternion
     */
    public FloatQuat exp() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t2 = Math.exp(this.w);
            if (!(_t2 < Float.POSITIVE_INFINITY)) return exp_degenerate_fma();
            float _t4 = java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y));
            float _t5 = (float) java.lang.Math.sqrt(_t4);
            float _t11 = _t2 * (_t4 > 0.0f ? Math.sinWithCos(_t5) / _t5 : 1.0f);
            return new FloatQuat(this.x * _t11, this.y * _t11, this.z * _t11, Math.cosWithSin(_t5) * _t2);
        } else {
            float _t2 = Math.exp(this.w);
            if (!(_t2 < Float.POSITIVE_INFINITY)) return exp_degenerate_mulAdd();
            float _t4 = this.z * this.z + (this.x * this.x + this.y * this.y);
            float _t5 = (float) java.lang.Math.sqrt(_t4);
            float _t11 = _t2 * (_t4 > 0.0f ? Math.sinWithCos(_t5) / _t5 : 1.0f);
            return new FloatQuat(this.x * _t11, this.y * _t11, this.z * _t11, Math.cosWithSin(_t5) * _t2);
        }
    }

    /**
     * Degenerate-input path of {@code exp}: its methods leave here when the exponential of the
     * scalar part overflows or is NaN; reached only through them.
     */
    private FloatQuat exp_degenerate_fma() {
        float _t3 = Math.min(Math.exp(0.5f * this.w), 3.4028235E38f);
        float _t5 = java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y));
        float _t6 = (float) java.lang.Math.sqrt(_t5);
        float _t11 = _t5 > 0.0f ? Math.sinWithCos(_t6) / _t6 : 1.0f;
        return new FloatQuat(_t3 * (_t3 * (this.x * _t11)), _t3 * (_t3 * (this.y * _t11)), _t3 * (_t3 * (this.z * _t11)), _t3 * (_t3 * Math.cosWithSin(_t6)));
    }

    /**
     * Degenerate-input path of {@code exp}: its methods leave here when the exponential of the
     * scalar part overflows or is NaN; reached only through them.
     */
    private FloatQuat exp_degenerate_mulAdd() {
        float _t3 = Math.min(Math.exp(0.5f * this.w), 3.4028235E38f);
        float _t5 = this.z * this.z + (this.x * this.x + this.y * this.y);
        float _t6 = (float) java.lang.Math.sqrt(_t5);
        float _t11 = _t5 > 0.0f ? Math.sinWithCos(_t6) / _t6 : 1.0f;
        return new FloatQuat(_t3 * (_t3 * (this.x * _t11)), _t3 * (_t3 * (this.y * _t11)), _t3 * (_t3 * (this.z * _t11)), _t3 * (_t3 * Math.cosWithSin(_t6)));
    }

    /**
     * Get the Euler angles in radians of this quaternion for rotations about the X, Y and Z axes,
     * in that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rx * Ry * Rz}, so a vector is rotated about the fixed Z axis first, then Y,
     * then X).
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
     * Valid input: this quaternion must have unit length.
     *
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Float3 getEulerAnglesXYZ() {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesXYZ_mulAdd();
        float _t4 = this.y * this.z;
        float _t5 = this.y * this.w;
        float _t6 = java.lang.Math.fma(-this.x, this.x, 0.5f);
        float _t7 = java.lang.Math.fma(this.x, this.w, _t4);
        float _t8 = java.lang.Math.fma(this.x, this.w, -_t4);
        float _t9 = java.lang.Math.fma(-this.y, this.y, _t6);
        float _t10 = java.lang.Math.fma(-this.z, this.z, _t6);
        float _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 5.684342E-14f) {
            return new Float3(Math.atan2(_t7, _t10), Math.atan2(java.lang.Math.fma(this.x, this.z, _t5), (float) java.lang.Math.sqrt(_t12)), 0.0f);
        } else {
            return new Float3(Math.atan2(_t8, _t9), Math.atan2(java.lang.Math.fma(this.x, this.z, _t5), (float) java.lang.Math.sqrt(_t12)), Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.x, this.y, this.z * this.w), _t9, java.lang.Math.fma(this.x, this.z, -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10)));
        }
    }

    /** {@code getEulerAnglesXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 getEulerAnglesXYZ_mulAdd() {
        float _t4 = this.y * this.z;
        float _t5 = this.y * this.w;
        float _t6 = 0.5f - this.x * this.x;
        float _t7 = this.x * this.w + _t4;
        float _t8 = this.x * this.w - _t4;
        float _t9 = _t6 - this.y * this.y;
        float _t10 = _t6 - this.z * this.z;
        float _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 5.684342E-14f) {
            return new Float3(Math.atan2(_t7, _t10), Math.atan2(this.x * this.z + _t5, (float) java.lang.Math.sqrt(_t12)), 0.0f);
        } else {
            return new Float3(Math.atan2(_t8, _t9), Math.atan2(this.x * this.z + _t5, (float) java.lang.Math.sqrt(_t12)), Math.atan2((this.x * this.y + this.z * this.w) * _t9 + (this.x * this.z - _t5) * _t8, _t7 * _t8 + _t9 * _t10));
        }
    }

    /**
     * Get the Euler angles in radians of this quaternion for rotations about the X, Y and Z axes,
     * in that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rx * Ry * Rz}, so a vector is rotated about the fixed Z axis first, then Y,
     * then X).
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
     * Valid input: this quaternion must have unit length; {@code epsilon} must lie in
     * {@code [0, 1)}.
     *
     * @param epsilon the gimbal-lock tolerance: the rotation counts as locked when the squared
     *        cosine of the middle angle is at most {@code epsilon} times the sum of the squares it
     *        is formed from (the first angle then carries the coupled rotation and the last is 0);
     *        the overload without it uses {@code 2^-42}
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Float3 getEulerAnglesXYZ(float epsilon) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesXYZ_mulAdd(epsilon);
        float _t4 = this.y * this.z;
        float _t5 = this.y * this.w;
        float _t6 = java.lang.Math.fma(-this.x, this.x, 0.5f);
        float _t7 = java.lang.Math.fma(this.x, this.w, _t4);
        float _t8 = java.lang.Math.fma(this.x, this.w, -_t4);
        float _t9 = java.lang.Math.fma(-this.y, this.y, _t6);
        float _t10 = java.lang.Math.fma(-this.z, this.z, _t6);
        float _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 0.25f * epsilon) {
            return new Float3(Math.atan2(_t7, _t10), Math.atan2(java.lang.Math.fma(this.x, this.z, _t5), (float) java.lang.Math.sqrt(_t12)), 0.0f);
        } else {
            return new Float3(Math.atan2(_t8, _t9), Math.atan2(java.lang.Math.fma(this.x, this.z, _t5), (float) java.lang.Math.sqrt(_t12)), Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.x, this.y, this.z * this.w), _t9, java.lang.Math.fma(this.x, this.z, -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10)));
        }
    }

    /** {@code getEulerAnglesXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 getEulerAnglesXYZ_mulAdd(float epsilon) {
        float _t4 = this.y * this.z;
        float _t5 = this.y * this.w;
        float _t6 = 0.5f - this.x * this.x;
        float _t7 = this.x * this.w + _t4;
        float _t8 = this.x * this.w - _t4;
        float _t9 = _t6 - this.y * this.y;
        float _t10 = _t6 - this.z * this.z;
        float _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 0.25f * epsilon) {
            return new Float3(Math.atan2(_t7, _t10), Math.atan2(this.x * this.z + _t5, (float) java.lang.Math.sqrt(_t12)), 0.0f);
        } else {
            return new Float3(Math.atan2(_t8, _t9), Math.atan2(this.x * this.z + _t5, (float) java.lang.Math.sqrt(_t12)), Math.atan2((this.x * this.y + this.z * this.w) * _t9 + (this.x * this.z - _t5) * _t8, _t7 * _t8 + _t9 * _t10));
        }
    }

    /**
     * Get the Euler angles in radians of this quaternion for rotations about the X, Z and Y axes,
     * in that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rx * Rz * Ry}, so a vector is rotated about the fixed Y axis first, then Z,
     * then X).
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
     * Valid input: this quaternion must have unit length.
     *
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Float3 getEulerAnglesXZY() {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesXZY_mulAdd();
        float _t1 = -this.x;
        float _t4 = this.y * this.z;
        float _t5 = this.z * this.w;
        float _t6 = java.lang.Math.fma(_t1, this.x, 0.5f);
        float _t7 = java.lang.Math.fma(this.x, this.w, _t4);
        float _t8 = java.lang.Math.fma(this.x, this.w, -_t4);
        float _t9 = java.lang.Math.fma(-this.z, this.z, _t6);
        float _t10 = java.lang.Math.fma(-this.y, this.y, _t6);
        float _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 5.684342E-14f) {
            return new Float3(Math.atan2(_t8, _t10), 0.0f, Math.atan2(java.lang.Math.fma(_t1, this.y, _t5), (float) java.lang.Math.sqrt(_t12)));
        } else {
            return new Float3(Math.atan2(_t7, _t9), Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.x, this.y, _t5), _t7, _t9 * java.lang.Math.fma(-this.x, this.z, this.y * this.w)), java.lang.Math.fma(_t7, _t8, _t10 * _t9)), Math.atan2(java.lang.Math.fma(_t1, this.y, _t5), (float) java.lang.Math.sqrt(_t12)));
        }
    }

    /** {@code getEulerAnglesXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 getEulerAnglesXZY_mulAdd() {
        float _t1 = -this.x;
        float _t4 = this.y * this.z;
        float _t5 = this.z * this.w;
        float _t6 = _t1 * this.x + 0.5f;
        float _t7 = this.x * this.w + _t4;
        float _t8 = this.x * this.w - _t4;
        float _t9 = _t6 - this.z * this.z;
        float _t10 = _t6 - this.y * this.y;
        float _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 5.684342E-14f) {
            return new Float3(Math.atan2(_t8, _t10), 0.0f, Math.atan2(_t1 * this.y + _t5, (float) java.lang.Math.sqrt(_t12)));
        } else {
            return new Float3(Math.atan2(_t7, _t9), Math.atan2((this.x * this.y + _t5) * _t7 + _t9 * (this.y * this.w - this.x * this.z), _t7 * _t8 + _t10 * _t9), Math.atan2(_t1 * this.y + _t5, (float) java.lang.Math.sqrt(_t12)));
        }
    }

    /**
     * Get the Euler angles in radians of this quaternion for rotations about the X, Z and Y axes,
     * in that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rx * Rz * Ry}, so a vector is rotated about the fixed Y axis first, then Z,
     * then X).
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
     * Valid input: this quaternion must have unit length; {@code epsilon} must lie in
     * {@code [0, 1)}.
     *
     * @param epsilon the gimbal-lock tolerance: the rotation counts as locked when the squared
     *        cosine of the middle angle is at most {@code epsilon} times the sum of the squares it
     *        is formed from (the first angle then carries the coupled rotation and the last is 0);
     *        the overload without it uses {@code 2^-42}
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Float3 getEulerAnglesXZY(float epsilon) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesXZY_mulAdd(epsilon);
        float _t1 = -this.x;
        float _t4 = this.y * this.z;
        float _t5 = this.z * this.w;
        float _t6 = java.lang.Math.fma(_t1, this.x, 0.5f);
        float _t7 = java.lang.Math.fma(this.x, this.w, _t4);
        float _t8 = java.lang.Math.fma(this.x, this.w, -_t4);
        float _t9 = java.lang.Math.fma(-this.z, this.z, _t6);
        float _t10 = java.lang.Math.fma(-this.y, this.y, _t6);
        float _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 0.25f * epsilon) {
            return new Float3(Math.atan2(_t8, _t10), 0.0f, Math.atan2(java.lang.Math.fma(_t1, this.y, _t5), (float) java.lang.Math.sqrt(_t12)));
        } else {
            return new Float3(Math.atan2(_t7, _t9), Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.x, this.y, _t5), _t7, _t9 * java.lang.Math.fma(-this.x, this.z, this.y * this.w)), java.lang.Math.fma(_t7, _t8, _t10 * _t9)), Math.atan2(java.lang.Math.fma(_t1, this.y, _t5), (float) java.lang.Math.sqrt(_t12)));
        }
    }

    /** {@code getEulerAnglesXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 getEulerAnglesXZY_mulAdd(float epsilon) {
        float _t1 = -this.x;
        float _t4 = this.y * this.z;
        float _t5 = this.z * this.w;
        float _t6 = _t1 * this.x + 0.5f;
        float _t7 = this.x * this.w + _t4;
        float _t8 = this.x * this.w - _t4;
        float _t9 = _t6 - this.z * this.z;
        float _t10 = _t6 - this.y * this.y;
        float _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 0.25f * epsilon) {
            return new Float3(Math.atan2(_t8, _t10), 0.0f, Math.atan2(_t1 * this.y + _t5, (float) java.lang.Math.sqrt(_t12)));
        } else {
            return new Float3(Math.atan2(_t7, _t9), Math.atan2((this.x * this.y + _t5) * _t7 + _t9 * (this.y * this.w - this.x * this.z), _t7 * _t8 + _t10 * _t9), Math.atan2(_t1 * this.y + _t5, (float) java.lang.Math.sqrt(_t12)));
        }
    }

    /**
     * Get the Euler angles in radians of this quaternion for rotations about the Y, X and Z axes,
     * in that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Ry * Rx * Rz}, so a vector is rotated about the fixed Z axis first, then X,
     * then Y).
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
     * Valid input: this quaternion must have unit length.
     *
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Float3 getEulerAnglesYXZ() {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesYXZ_mulAdd();
        float _t0 = -this.x;
        float _t4 = this.y * this.z;
        float _t5 = this.y * this.w;
        float _t6 = java.lang.Math.fma(-this.y, this.y, 0.5f);
        float _t7 = java.lang.Math.fma(this.x, this.z, _t5);
        float _t8 = java.lang.Math.fma(_t0, this.z, _t5);
        float _t9 = java.lang.Math.fma(_t0, this.x, _t6);
        float _t10 = java.lang.Math.fma(-this.z, this.z, _t6);
        float _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 5.684342E-14f) {
            return new Float3(Math.atan2(java.lang.Math.fma(this.x, this.w, -_t4), (float) java.lang.Math.sqrt(_t12)), Math.atan2(_t8, _t10), 0.0f);
        } else {
            return new Float3(Math.atan2(java.lang.Math.fma(this.x, this.w, -_t4), (float) java.lang.Math.sqrt(_t12)), Math.atan2(_t7, _t9), Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(this.x, this.w, _t4), _t9 * java.lang.Math.fma(-this.x, this.y, this.z * this.w)), java.lang.Math.fma(_t7, _t8, _t9 * _t10)));
        }
    }

    /** {@code getEulerAnglesYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 getEulerAnglesYXZ_mulAdd() {
        float _t0 = -this.x;
        float _t4 = this.y * this.z;
        float _t5 = this.y * this.w;
        float _t6 = 0.5f - this.y * this.y;
        float _t7 = this.x * this.z + _t5;
        float _t8 = _t0 * this.z + _t5;
        float _t9 = _t0 * this.x + _t6;
        float _t10 = _t6 - this.z * this.z;
        float _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 5.684342E-14f) {
            return new Float3(Math.atan2(this.x * this.w - _t4, (float) java.lang.Math.sqrt(_t12)), Math.atan2(_t8, _t10), 0.0f);
        } else {
            return new Float3(Math.atan2(this.x * this.w - _t4, (float) java.lang.Math.sqrt(_t12)), Math.atan2(_t7, _t9), Math.atan2(_t7 * (this.x * this.w + _t4) + _t9 * (this.z * this.w - this.x * this.y), _t7 * _t8 + _t9 * _t10));
        }
    }

    /**
     * Get the Euler angles in radians of this quaternion for rotations about the Y, X and Z axes,
     * in that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Ry * Rx * Rz}, so a vector is rotated about the fixed Z axis first, then X,
     * then Y).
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
     * Valid input: this quaternion must have unit length; {@code epsilon} must lie in
     * {@code [0, 1)}.
     *
     * @param epsilon the gimbal-lock tolerance: the rotation counts as locked when the squared
     *        cosine of the middle angle is at most {@code epsilon} times the sum of the squares it
     *        is formed from (the first angle then carries the coupled rotation and the last is 0);
     *        the overload without it uses {@code 2^-42}
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Float3 getEulerAnglesYXZ(float epsilon) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesYXZ_mulAdd(epsilon);
        float _t0 = -this.x;
        float _t4 = this.y * this.z;
        float _t5 = this.y * this.w;
        float _t6 = java.lang.Math.fma(-this.y, this.y, 0.5f);
        float _t7 = java.lang.Math.fma(this.x, this.z, _t5);
        float _t8 = java.lang.Math.fma(_t0, this.z, _t5);
        float _t9 = java.lang.Math.fma(_t0, this.x, _t6);
        float _t10 = java.lang.Math.fma(-this.z, this.z, _t6);
        float _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 0.25f * epsilon) {
            return new Float3(Math.atan2(java.lang.Math.fma(this.x, this.w, -_t4), (float) java.lang.Math.sqrt(_t12)), Math.atan2(_t8, _t10), 0.0f);
        } else {
            return new Float3(Math.atan2(java.lang.Math.fma(this.x, this.w, -_t4), (float) java.lang.Math.sqrt(_t12)), Math.atan2(_t7, _t9), Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(this.x, this.w, _t4), _t9 * java.lang.Math.fma(-this.x, this.y, this.z * this.w)), java.lang.Math.fma(_t7, _t8, _t9 * _t10)));
        }
    }

    /** {@code getEulerAnglesYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 getEulerAnglesYXZ_mulAdd(float epsilon) {
        float _t0 = -this.x;
        float _t4 = this.y * this.z;
        float _t5 = this.y * this.w;
        float _t6 = 0.5f - this.y * this.y;
        float _t7 = this.x * this.z + _t5;
        float _t8 = _t0 * this.z + _t5;
        float _t9 = _t0 * this.x + _t6;
        float _t10 = _t6 - this.z * this.z;
        float _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 0.25f * epsilon) {
            return new Float3(Math.atan2(this.x * this.w - _t4, (float) java.lang.Math.sqrt(_t12)), Math.atan2(_t8, _t10), 0.0f);
        } else {
            return new Float3(Math.atan2(this.x * this.w - _t4, (float) java.lang.Math.sqrt(_t12)), Math.atan2(_t7, _t9), Math.atan2(_t7 * (this.x * this.w + _t4) + _t9 * (this.z * this.w - this.x * this.y), _t7 * _t8 + _t9 * _t10));
        }
    }

    /**
     * Get the Euler angles in radians of this quaternion for rotations about the Y, Z and X axes,
     * in that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Ry * Rz * Rx}, so a vector is rotated about the fixed X axis first, then Z,
     * then Y).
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
     * Valid input: this quaternion must have unit length.
     *
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Float3 getEulerAnglesYZX() {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesYZX_mulAdd();
        float _t4 = this.x * this.z;
        float _t5 = this.z * this.w;
        float _t6 = java.lang.Math.fma(-this.y, this.y, 0.5f);
        float _t7 = java.lang.Math.fma(this.y, this.w, _t4);
        float _t8 = java.lang.Math.fma(this.y, this.w, -_t4);
        float _t9 = java.lang.Math.fma(-this.z, this.z, _t6);
        float _t10 = java.lang.Math.fma(-this.x, this.x, _t6);
        float _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 5.684342E-14f) {
            return new Float3(0.0f, Math.atan2(_t7, _t10), Math.atan2(java.lang.Math.fma(this.x, this.y, _t5), (float) java.lang.Math.sqrt(_t12)));
        } else {
            return new Float3(Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.x, this.w, this.y * this.z), _t9, java.lang.Math.fma(this.x, this.y, -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t10 * _t9)), Math.atan2(_t8, _t9), Math.atan2(java.lang.Math.fma(this.x, this.y, _t5), (float) java.lang.Math.sqrt(_t12)));
        }
    }

    /** {@code getEulerAnglesYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 getEulerAnglesYZX_mulAdd() {
        float _t4 = this.x * this.z;
        float _t5 = this.z * this.w;
        float _t6 = 0.5f - this.y * this.y;
        float _t7 = this.y * this.w + _t4;
        float _t8 = this.y * this.w - _t4;
        float _t9 = _t6 - this.z * this.z;
        float _t10 = _t6 - this.x * this.x;
        float _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 5.684342E-14f) {
            return new Float3(0.0f, Math.atan2(_t7, _t10), Math.atan2(this.x * this.y + _t5, (float) java.lang.Math.sqrt(_t12)));
        } else {
            return new Float3(Math.atan2((this.x * this.w + this.y * this.z) * _t9 + (this.x * this.y - _t5) * _t8, _t7 * _t8 + _t10 * _t9), Math.atan2(_t8, _t9), Math.atan2(this.x * this.y + _t5, (float) java.lang.Math.sqrt(_t12)));
        }
    }

    /**
     * Get the Euler angles in radians of this quaternion for rotations about the Y, Z and X axes,
     * in that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Ry * Rz * Rx}, so a vector is rotated about the fixed X axis first, then Z,
     * then Y).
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
     * Valid input: this quaternion must have unit length; {@code epsilon} must lie in
     * {@code [0, 1)}.
     *
     * @param epsilon the gimbal-lock tolerance: the rotation counts as locked when the squared
     *        cosine of the middle angle is at most {@code epsilon} times the sum of the squares it
     *        is formed from (the first angle then carries the coupled rotation and the last is 0);
     *        the overload without it uses {@code 2^-42}
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Float3 getEulerAnglesYZX(float epsilon) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesYZX_mulAdd(epsilon);
        float _t4 = this.x * this.z;
        float _t5 = this.z * this.w;
        float _t6 = java.lang.Math.fma(-this.y, this.y, 0.5f);
        float _t7 = java.lang.Math.fma(this.y, this.w, _t4);
        float _t8 = java.lang.Math.fma(this.y, this.w, -_t4);
        float _t9 = java.lang.Math.fma(-this.z, this.z, _t6);
        float _t10 = java.lang.Math.fma(-this.x, this.x, _t6);
        float _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 0.25f * epsilon) {
            return new Float3(0.0f, Math.atan2(_t7, _t10), Math.atan2(java.lang.Math.fma(this.x, this.y, _t5), (float) java.lang.Math.sqrt(_t12)));
        } else {
            return new Float3(Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.x, this.w, this.y * this.z), _t9, java.lang.Math.fma(this.x, this.y, -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t10 * _t9)), Math.atan2(_t8, _t9), Math.atan2(java.lang.Math.fma(this.x, this.y, _t5), (float) java.lang.Math.sqrt(_t12)));
        }
    }

    /** {@code getEulerAnglesYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 getEulerAnglesYZX_mulAdd(float epsilon) {
        float _t4 = this.x * this.z;
        float _t5 = this.z * this.w;
        float _t6 = 0.5f - this.y * this.y;
        float _t7 = this.y * this.w + _t4;
        float _t8 = this.y * this.w - _t4;
        float _t9 = _t6 - this.z * this.z;
        float _t10 = _t6 - this.x * this.x;
        float _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 0.25f * epsilon) {
            return new Float3(0.0f, Math.atan2(_t7, _t10), Math.atan2(this.x * this.y + _t5, (float) java.lang.Math.sqrt(_t12)));
        } else {
            return new Float3(Math.atan2((this.x * this.w + this.y * this.z) * _t9 + (this.x * this.y - _t5) * _t8, _t7 * _t8 + _t10 * _t9), Math.atan2(_t8, _t9), Math.atan2(this.x * this.y + _t5, (float) java.lang.Math.sqrt(_t12)));
        }
    }

    /**
     * Get the Euler angles in radians of this quaternion for rotations about the Z, X and Y axes,
     * in that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rz * Rx * Ry}, so a vector is rotated about the fixed Y axis first, then X,
     * then Z).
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
     * Valid input: this quaternion must have unit length.
     *
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Float3 getEulerAnglesZXY() {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesZXY_mulAdd();
        float _t0 = -this.x;
        float _t4 = this.y * this.z;
        float _t5 = this.x * this.y;
        float _t6 = java.lang.Math.fma(-this.z, this.z, 0.5f);
        float _t7 = java.lang.Math.fma(this.z, this.w, _t5);
        float _t8 = java.lang.Math.fma(this.z, this.w, -_t5);
        float _t9 = java.lang.Math.fma(_t0, this.x, _t6);
        float _t10 = java.lang.Math.fma(-this.y, this.y, _t6);
        float _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 5.684342E-14f) {
            return new Float3(Math.atan2(java.lang.Math.fma(this.x, this.w, _t4), (float) java.lang.Math.sqrt(_t12)), 0.0f, Math.atan2(_t7, _t10));
        } else {
            return new Float3(Math.atan2(java.lang.Math.fma(this.x, this.w, _t4), (float) java.lang.Math.sqrt(_t12)), Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.x, this.z, this.y * this.w), _t9, java.lang.Math.fma(_t0, this.w, _t4) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10)), Math.atan2(_t8, _t9));
        }
    }

    /** {@code getEulerAnglesZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 getEulerAnglesZXY_mulAdd() {
        float _t0 = -this.x;
        float _t4 = this.y * this.z;
        float _t5 = this.x * this.y;
        float _t6 = 0.5f - this.z * this.z;
        float _t7 = this.z * this.w + _t5;
        float _t8 = this.z * this.w - _t5;
        float _t9 = _t0 * this.x + _t6;
        float _t10 = _t6 - this.y * this.y;
        float _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 5.684342E-14f) {
            return new Float3(Math.atan2(this.x * this.w + _t4, (float) java.lang.Math.sqrt(_t12)), 0.0f, Math.atan2(_t7, _t10));
        } else {
            return new Float3(Math.atan2(this.x * this.w + _t4, (float) java.lang.Math.sqrt(_t12)), Math.atan2((this.x * this.z + this.y * this.w) * _t9 + (_t0 * this.w + _t4) * _t8, _t7 * _t8 + _t9 * _t10), Math.atan2(_t8, _t9));
        }
    }

    /**
     * Get the Euler angles in radians of this quaternion for rotations about the Z, X and Y axes,
     * in that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rz * Rx * Ry}, so a vector is rotated about the fixed Y axis first, then X,
     * then Z).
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
     * Valid input: this quaternion must have unit length; {@code epsilon} must lie in
     * {@code [0, 1)}.
     *
     * @param epsilon the gimbal-lock tolerance: the rotation counts as locked when the squared
     *        cosine of the middle angle is at most {@code epsilon} times the sum of the squares it
     *        is formed from (the first angle then carries the coupled rotation and the last is 0);
     *        the overload without it uses {@code 2^-42}
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Float3 getEulerAnglesZXY(float epsilon) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesZXY_mulAdd(epsilon);
        float _t0 = -this.x;
        float _t4 = this.y * this.z;
        float _t5 = this.x * this.y;
        float _t6 = java.lang.Math.fma(-this.z, this.z, 0.5f);
        float _t7 = java.lang.Math.fma(this.z, this.w, _t5);
        float _t8 = java.lang.Math.fma(this.z, this.w, -_t5);
        float _t9 = java.lang.Math.fma(_t0, this.x, _t6);
        float _t10 = java.lang.Math.fma(-this.y, this.y, _t6);
        float _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 0.25f * epsilon) {
            return new Float3(Math.atan2(java.lang.Math.fma(this.x, this.w, _t4), (float) java.lang.Math.sqrt(_t12)), 0.0f, Math.atan2(_t7, _t10));
        } else {
            return new Float3(Math.atan2(java.lang.Math.fma(this.x, this.w, _t4), (float) java.lang.Math.sqrt(_t12)), Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.x, this.z, this.y * this.w), _t9, java.lang.Math.fma(_t0, this.w, _t4) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10)), Math.atan2(_t8, _t9));
        }
    }

    /** {@code getEulerAnglesZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 getEulerAnglesZXY_mulAdd(float epsilon) {
        float _t0 = -this.x;
        float _t4 = this.y * this.z;
        float _t5 = this.x * this.y;
        float _t6 = 0.5f - this.z * this.z;
        float _t7 = this.z * this.w + _t5;
        float _t8 = this.z * this.w - _t5;
        float _t9 = _t0 * this.x + _t6;
        float _t10 = _t6 - this.y * this.y;
        float _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 0.25f * epsilon) {
            return new Float3(Math.atan2(this.x * this.w + _t4, (float) java.lang.Math.sqrt(_t12)), 0.0f, Math.atan2(_t7, _t10));
        } else {
            return new Float3(Math.atan2(this.x * this.w + _t4, (float) java.lang.Math.sqrt(_t12)), Math.atan2((this.x * this.z + this.y * this.w) * _t9 + (_t0 * this.w + _t4) * _t8, _t7 * _t8 + _t9 * _t10), Math.atan2(_t8, _t9));
        }
    }

    /**
     * Get the Euler angles in radians of this quaternion for rotations about the Z, Y and X axes,
     * in that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rz * Ry * Rx}, so a vector is rotated about the fixed X axis first, then Y,
     * then Z).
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
     * Valid input: this quaternion must have unit length.
     *
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Float3 getEulerAnglesZYX() {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesZYX_mulAdd();
        float _t3 = -this.x;
        float _t4 = this.z * this.w;
        float _t5 = this.y * this.w;
        float _t6 = java.lang.Math.fma(-this.z, this.z, 0.5f);
        float _t7 = java.lang.Math.fma(this.x, this.y, _t4);
        float _t8 = java.lang.Math.fma(_t3, this.y, _t4);
        float _t9 = java.lang.Math.fma(-this.y, this.y, _t6);
        float _t10 = java.lang.Math.fma(_t3, this.x, _t6);
        float _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 5.684342E-14f) {
            return new Float3(0.0f, Math.atan2(java.lang.Math.fma(_t3, this.z, _t5), (float) java.lang.Math.sqrt(_t12)), Math.atan2(_t8, _t10));
        } else {
            return new Float3(Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(this.x, this.z, _t5), _t9 * java.lang.Math.fma(-this.y, this.z, this.x * this.w)), java.lang.Math.fma(_t7, _t8, _t10 * _t9)), Math.atan2(java.lang.Math.fma(_t3, this.z, _t5), (float) java.lang.Math.sqrt(_t12)), Math.atan2(_t7, _t9));
        }
    }

    /** {@code getEulerAnglesZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 getEulerAnglesZYX_mulAdd() {
        float _t3 = -this.x;
        float _t4 = this.z * this.w;
        float _t5 = this.y * this.w;
        float _t6 = 0.5f - this.z * this.z;
        float _t7 = this.x * this.y + _t4;
        float _t8 = _t3 * this.y + _t4;
        float _t9 = _t6 - this.y * this.y;
        float _t10 = _t3 * this.x + _t6;
        float _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 5.684342E-14f) {
            return new Float3(0.0f, Math.atan2(_t3 * this.z + _t5, (float) java.lang.Math.sqrt(_t12)), Math.atan2(_t8, _t10));
        } else {
            return new Float3(Math.atan2(_t7 * (this.x * this.z + _t5) + _t9 * (this.x * this.w - this.y * this.z), _t7 * _t8 + _t10 * _t9), Math.atan2(_t3 * this.z + _t5, (float) java.lang.Math.sqrt(_t12)), Math.atan2(_t7, _t9));
        }
    }

    /**
     * Get the Euler angles in radians of this quaternion for rotations about the Z, Y and X axes,
     * in that order (intrinsic rotations, each about the axes the previous ones turned: the matrix
     * product {@code Rz * Ry * Rx}, so a vector is rotated about the fixed X axis first, then Y,
     * then Z).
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
     * Valid input: this quaternion must have unit length; {@code epsilon} must lie in
     * {@code [0, 1)}.
     *
     * @param epsilon the gimbal-lock tolerance: the rotation counts as locked when the squared
     *        cosine of the middle angle is at most {@code epsilon} times the sum of the squares it
     *        is formed from (the first angle then carries the coupled rotation and the last is 0);
     *        the overload without it uses {@code 2^-42}
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Float3 getEulerAnglesZYX(float epsilon) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesZYX_mulAdd(epsilon);
        float _t3 = -this.x;
        float _t4 = this.z * this.w;
        float _t5 = this.y * this.w;
        float _t6 = java.lang.Math.fma(-this.z, this.z, 0.5f);
        float _t7 = java.lang.Math.fma(this.x, this.y, _t4);
        float _t8 = java.lang.Math.fma(_t3, this.y, _t4);
        float _t9 = java.lang.Math.fma(-this.y, this.y, _t6);
        float _t10 = java.lang.Math.fma(_t3, this.x, _t6);
        float _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 0.25f * epsilon) {
            return new Float3(0.0f, Math.atan2(java.lang.Math.fma(_t3, this.z, _t5), (float) java.lang.Math.sqrt(_t12)), Math.atan2(_t8, _t10));
        } else {
            return new Float3(Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(this.x, this.z, _t5), _t9 * java.lang.Math.fma(-this.y, this.z, this.x * this.w)), java.lang.Math.fma(_t7, _t8, _t10 * _t9)), Math.atan2(java.lang.Math.fma(_t3, this.z, _t5), (float) java.lang.Math.sqrt(_t12)), Math.atan2(_t7, _t9));
        }
    }

    /** {@code getEulerAnglesZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float3 getEulerAnglesZYX_mulAdd(float epsilon) {
        float _t3 = -this.x;
        float _t4 = this.z * this.w;
        float _t5 = this.y * this.w;
        float _t6 = 0.5f - this.z * this.z;
        float _t7 = this.x * this.y + _t4;
        float _t8 = _t3 * this.y + _t4;
        float _t9 = _t6 - this.y * this.y;
        float _t10 = _t3 * this.x + _t6;
        float _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 0.25f * epsilon) {
            return new Float3(0.0f, Math.atan2(_t3 * this.z + _t5, (float) java.lang.Math.sqrt(_t12)), Math.atan2(_t8, _t10));
        } else {
            return new Float3(Math.atan2(_t7 * (this.x * this.z + _t5) + _t9 * (this.x * this.w - this.y * this.z), _t7 * _t8 + _t10 * _t9), Math.atan2(_t3 * this.z + _t5, (float) java.lang.Math.sqrt(_t12)), Math.atan2(_t7, _t9));
        }
    }

    /**
     * Integrate the angular velocity in the reference frame over the time step and apply the
     * resulting rotation on the left ({@code dq * this}).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angularVel the angular velocity, in radians per second, applied in the reference frame
     * @param dt the time step
     * @return the resulting quaternion
     */
    public FloatQuat integrate(Float3 angularVel, float dt) {
        float angularVelX = angularVel.x();
        float angularVelY = angularVel.y();
        float angularVelZ = angularVel.z();
        if (!org.joml2.internal.FmaSwitch.ON) return integrate_mulAdd(angularVelX, angularVelY, angularVelZ, dt);
        float _t0 = 0.5f * dt;
        float _t1 = angularVelZ * _t0;
        float _t2 = angularVelX * _t0;
        float _t3 = angularVelY * _t0;
        float _t6 = java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, _t3 * _t3));
        float _t7 = (float) java.lang.Math.sqrt(_t6);
        float _t9 = Math.cosWithSin(_t7);
        float _t12 = _t6 > 0.0f ? Math.sinWithCos(_t7) / _t7 : 1.0f;
        return new FloatQuat(java.lang.Math.fma(this.x, _t9, java.lang.Math.fma(this.w, _t2, java.lang.Math.fma(this.z, _t3, -(this.y * _t1))) * _t12), java.lang.Math.fma(this.y, _t9, java.lang.Math.fma(this.w, _t3, java.lang.Math.fma(this.x, _t1, -(this.z * _t2))) * _t12), java.lang.Math.fma(this.z, _t9, java.lang.Math.fma(this.w, _t1, java.lang.Math.fma(this.y, _t2, -(this.x * _t3))) * _t12), java.lang.Math.fma(this.w, _t9, -java.lang.Math.fma(this.z, _t1, java.lang.Math.fma(this.x, _t2, this.y * _t3)) * _t12));
    }

    /**
     * Integrate the angular velocity in the reference frame over the time step and apply the
     * resulting rotation on the left ({@code dq * this}).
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
     * @return the resulting quaternion
     */
    public FloatQuat integrate(float angularVelX, float angularVelY, float angularVelZ, float dt) {
        if (!org.joml2.internal.FmaSwitch.ON) return integrate_mulAdd(angularVelX, angularVelY, angularVelZ, dt);
        float _t0 = 0.5f * dt;
        float _t1 = angularVelZ * _t0;
        float _t2 = angularVelX * _t0;
        float _t3 = angularVelY * _t0;
        float _t6 = java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, _t3 * _t3));
        float _t7 = (float) java.lang.Math.sqrt(_t6);
        float _t9 = Math.cosWithSin(_t7);
        float _t12 = _t6 > 0.0f ? Math.sinWithCos(_t7) / _t7 : 1.0f;
        return new FloatQuat(java.lang.Math.fma(this.x, _t9, java.lang.Math.fma(this.w, _t2, java.lang.Math.fma(this.z, _t3, -(this.y * _t1))) * _t12), java.lang.Math.fma(this.y, _t9, java.lang.Math.fma(this.w, _t3, java.lang.Math.fma(this.x, _t1, -(this.z * _t2))) * _t12), java.lang.Math.fma(this.z, _t9, java.lang.Math.fma(this.w, _t1, java.lang.Math.fma(this.y, _t2, -(this.x * _t3))) * _t12), java.lang.Math.fma(this.w, _t9, -java.lang.Math.fma(this.z, _t1, java.lang.Math.fma(this.x, _t2, this.y * _t3)) * _t12));
    }

    /** {@code integrate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatQuat integrate_mulAdd(float angularVelX, float angularVelY, float angularVelZ, float dt) {
        float _t0 = 0.5f * dt;
        float _t1 = angularVelZ * _t0;
        float _t2 = angularVelX * _t0;
        float _t3 = angularVelY * _t0;
        float _t6 = _t1 * _t1 + (_t2 * _t2 + _t3 * _t3);
        float _t7 = (float) java.lang.Math.sqrt(_t6);
        float _t9 = Math.cosWithSin(_t7);
        float _t12 = _t6 > 0.0f ? Math.sinWithCos(_t7) / _t7 : 1.0f;
        return new FloatQuat(this.x * _t9 + (this.w * _t2 + (this.z * _t3 - this.y * _t1)) * _t12, this.y * _t9 + (this.w * _t3 + (this.x * _t1 - this.z * _t2)) * _t12, this.z * _t9 + (this.w * _t1 + (this.y * _t2 - this.x * _t3)) * _t12, this.w * _t9 - (this.z * _t1 + (this.x * _t2 + this.y * _t3)) * _t12);
    }

    /**
     * Obtain the direction of {@code -X} before the transformation represented by this quaternion
     * is applied.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the resulting vector
     */
    public Float3 invNegativeX() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t7 = java.lang.Math.fma(this.x, this.z, this.y * this.w);
            float _t8 = java.lang.Math.fma(this.x, this.y, -this.z * this.w);
            float _t12 = 0.5f * java.lang.Math.fma(-this.z, this.z, java.lang.Math.fma(-this.y, this.y, java.lang.Math.fma(this.x, this.x, this.w * this.w)));
            float _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
            float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
            if (_t14 != 0.0f) {
                return new Float3(-(_t12 * _t15), -(_t8 * _t15), -(_t7 * _t15));
            } else {
                return Float3.ZERO;
            }
        } else {
            float _t7 = this.x * this.z + this.y * this.w;
            float _t8 = this.x * this.y - this.z * this.w;
            float _t12 = 0.5f * (this.x * this.x + this.w * this.w - this.y * this.y - this.z * this.z);
            float _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
            float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
            if (_t14 != 0.0f) {
                return new Float3(-(_t12 * _t15), -(_t8 * _t15), -(_t7 * _t15));
            } else {
                return Float3.ZERO;
            }
        }
    }

    /**
     * Obtain the direction of {@code -Y} before the transformation represented by this quaternion
     * is applied.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the resulting vector
     */
    public Float3 invNegativeY() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t7 = java.lang.Math.fma(this.x, this.y, this.z * this.w);
            float _t8 = java.lang.Math.fma(this.y, this.z, -this.x * this.w);
            float _t12 = 0.5f * java.lang.Math.fma(-this.x, this.x, java.lang.Math.fma(-this.z, this.z, java.lang.Math.fma(this.y, this.y, this.w * this.w)));
            float _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
            float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
            if (_t14 != 0.0f) {
                return new Float3(-(_t7 * _t15), -(_t12 * _t15), -(_t8 * _t15));
            } else {
                return Float3.ZERO;
            }
        } else {
            float _t7 = this.x * this.y + this.z * this.w;
            float _t8 = this.y * this.z - this.x * this.w;
            float _t12 = 0.5f * (this.y * this.y + this.w * this.w - this.z * this.z - this.x * this.x);
            float _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
            float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
            if (_t14 != 0.0f) {
                return new Float3(-(_t7 * _t15), -(_t12 * _t15), -(_t8 * _t15));
            } else {
                return Float3.ZERO;
            }
        }
    }

    /**
     * Obtain the direction of {@code -Z} before the transformation represented by this quaternion
     * is applied.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the resulting vector
     */
    public Float3 invNegativeZ() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t7 = java.lang.Math.fma(this.x, this.w, this.y * this.z);
            float _t8 = java.lang.Math.fma(this.x, this.z, -this.y * this.w);
            float _t12 = 0.5f * java.lang.Math.fma(-this.y, this.y, java.lang.Math.fma(-this.x, this.x, java.lang.Math.fma(this.z, this.z, this.w * this.w)));
            float _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
            float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
            if (_t14 != 0.0f) {
                return new Float3(-(_t8 * _t15), -(_t7 * _t15), -(_t12 * _t15));
            } else {
                return Float3.ZERO;
            }
        } else {
            float _t7 = this.x * this.w + this.y * this.z;
            float _t8 = this.x * this.z - this.y * this.w;
            float _t12 = 0.5f * (this.z * this.z + this.w * this.w - this.x * this.x - this.y * this.y);
            float _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
            float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
            if (_t14 != 0.0f) {
                return new Float3(-(_t8 * _t15), -(_t7 * _t15), -(_t12 * _t15));
            } else {
                return Float3.ZERO;
            }
        }
    }

    /**
     * Obtain the direction of {@code -X} before the transformation represented by this quaternion
     * is applied.
     * <p>
     * This method skips the normalization the plain variant performs.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @return the resulting vector
     */
    public Float3 invNormalizedNegativeX() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t0 = this.z + this.z;
            float _t1 = this.y + this.y;
            return new Float3(java.lang.Math.fma(this.z, _t0, java.lang.Math.fma(this.y, _t1, -1.0f)), java.lang.Math.fma(this.w, _t0, -(this.x * _t1)), -java.lang.Math.fma(this.x, _t0, this.w * _t1));
        } else {
            float _t0 = this.z + this.z;
            float _t1 = this.y + this.y;
            return new Float3(this.z * _t0 + (this.y * _t1 - 1.0f), this.w * _t0 - this.x * _t1, -(this.x * _t0 + this.w * _t1));
        }
    }

    /**
     * Obtain the direction of {@code -Y} before the transformation represented by this quaternion
     * is applied.
     * <p>
     * This method skips the normalization the plain variant performs.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @return the resulting vector
     */
    public Float3 invNormalizedNegativeY() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t0 = this.x + this.x;
            float _t1 = this.z + this.z;
            return new Float3(-java.lang.Math.fma(this.y, _t0, this.w * _t1), java.lang.Math.fma(this.x, _t0, java.lang.Math.fma(this.z, _t1, -1.0f)), java.lang.Math.fma(this.w, _t0, -(this.y * _t1)));
        } else {
            float _t0 = this.x + this.x;
            float _t1 = this.z + this.z;
            return new Float3(-(this.y * _t0 + this.w * _t1), this.x * _t0 + (this.z * _t1 - 1.0f), this.w * _t0 - this.y * _t1);
        }
    }

    /**
     * Obtain the direction of {@code -Z} before the transformation represented by this quaternion
     * is applied.
     * <p>
     * This method skips the normalization the plain variant performs.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @return the resulting vector
     */
    public Float3 invNormalizedNegativeZ() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t0 = this.y + this.y;
            float _t1 = this.x + this.x;
            return new Float3(java.lang.Math.fma(this.w, _t0, -(this.z * _t1)), -java.lang.Math.fma(this.z, _t0, this.w * _t1), java.lang.Math.fma(this.y, _t0, java.lang.Math.fma(this.x, _t1, -1.0f)));
        } else {
            float _t0 = this.y + this.y;
            float _t1 = this.x + this.x;
            return new Float3(this.w * _t0 - this.z * _t1, -(this.z * _t0 + this.w * _t1), this.y * _t0 + (this.x * _t1 - 1.0f));
        }
    }

    /**
     * Obtain the direction of {@code +X} before the transformation represented by this quaternion
     * is applied.
     * <p>
     * This method skips the normalization the plain variant performs.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @return the resulting vector
     */
    public Float3 invNormalizedPositiveX() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t0 = this.y + this.y;
            float _t1 = this.z + this.z;
            return new Float3(java.lang.Math.fma(-this.y, _t0, java.lang.Math.fma(-this.z, _t1, 1.0f)), java.lang.Math.fma(this.x, _t0, -(this.w * _t1)), java.lang.Math.fma(this.x, _t1, this.w * _t0));
        } else {
            float _t0 = this.y + this.y;
            float _t1 = this.z + this.z;
            return new Float3(1.0f - this.z * _t1 - this.y * _t0, this.x * _t0 - this.w * _t1, this.x * _t1 + this.w * _t0);
        }
    }

    /**
     * Obtain the direction of {@code +Y} before the transformation represented by this quaternion
     * is applied.
     * <p>
     * This method skips the normalization the plain variant performs.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @return the resulting vector
     */
    public Float3 invNormalizedPositiveY() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t0 = this.x + this.x;
            float _t1 = this.z + this.z;
            return new Float3(java.lang.Math.fma(this.y, _t0, this.w * _t1), java.lang.Math.fma(-this.z, _t1, java.lang.Math.fma(-this.x, _t0, 1.0f)), java.lang.Math.fma(this.y, _t1, -(this.w * _t0)));
        } else {
            float _t0 = this.x + this.x;
            float _t1 = this.z + this.z;
            return new Float3(this.y * _t0 + this.w * _t1, 1.0f - this.x * _t0 - this.z * _t1, this.y * _t1 - this.w * _t0);
        }
    }

    /**
     * Obtain the direction of {@code +Z} before the transformation represented by this quaternion
     * is applied.
     * <p>
     * This method skips the normalization the plain variant performs.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @return the resulting vector
     */
    public Float3 invNormalizedPositiveZ() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t0 = this.x + this.x;
            float _t1 = this.y + this.y;
            return new Float3(java.lang.Math.fma(this.z, _t0, -(this.w * _t1)), java.lang.Math.fma(this.z, _t1, this.w * _t0), java.lang.Math.fma(-this.x, _t0, java.lang.Math.fma(-this.y, _t1, 1.0f)));
        } else {
            float _t0 = this.x + this.x;
            float _t1 = this.y + this.y;
            return new Float3(this.z * _t0 - this.w * _t1, this.z * _t1 + this.w * _t0, 1.0f - this.y * _t1 - this.x * _t0);
        }
    }

    /**
     * Obtain the direction of {@code +X} before the transformation represented by this quaternion
     * is applied.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the resulting vector
     */
    public Float3 invPositiveX() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t7 = java.lang.Math.fma(this.x, this.z, this.y * this.w);
            float _t8 = java.lang.Math.fma(this.x, this.y, -this.z * this.w);
            float _t12 = 0.5f * java.lang.Math.fma(-this.z, this.z, java.lang.Math.fma(-this.y, this.y, java.lang.Math.fma(this.x, this.x, this.w * this.w)));
            float _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
            float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
            if (_t14 != 0.0f) {
                return new Float3(_t12 * _t15, _t8 * _t15, _t7 * _t15);
            } else {
                return Float3.ZERO;
            }
        } else {
            float _t7 = this.x * this.z + this.y * this.w;
            float _t8 = this.x * this.y - this.z * this.w;
            float _t12 = 0.5f * (this.x * this.x + this.w * this.w - this.y * this.y - this.z * this.z);
            float _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
            float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
            if (_t14 != 0.0f) {
                return new Float3(_t12 * _t15, _t8 * _t15, _t7 * _t15);
            } else {
                return Float3.ZERO;
            }
        }
    }

    /**
     * Obtain the direction of {@code +Y} before the transformation represented by this quaternion
     * is applied.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the resulting vector
     */
    public Float3 invPositiveY() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t7 = java.lang.Math.fma(this.x, this.y, this.z * this.w);
            float _t8 = java.lang.Math.fma(this.y, this.z, -this.x * this.w);
            float _t12 = 0.5f * java.lang.Math.fma(-this.x, this.x, java.lang.Math.fma(-this.z, this.z, java.lang.Math.fma(this.y, this.y, this.w * this.w)));
            float _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
            float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
            if (_t14 != 0.0f) {
                return new Float3(_t7 * _t15, _t12 * _t15, _t8 * _t15);
            } else {
                return Float3.ZERO;
            }
        } else {
            float _t7 = this.x * this.y + this.z * this.w;
            float _t8 = this.y * this.z - this.x * this.w;
            float _t12 = 0.5f * (this.y * this.y + this.w * this.w - this.z * this.z - this.x * this.x);
            float _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
            float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
            if (_t14 != 0.0f) {
                return new Float3(_t7 * _t15, _t12 * _t15, _t8 * _t15);
            } else {
                return Float3.ZERO;
            }
        }
    }

    /**
     * Obtain the direction of {@code +Z} before the transformation represented by this quaternion
     * is applied.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the resulting vector
     */
    public Float3 invPositiveZ() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t7 = java.lang.Math.fma(this.x, this.w, this.y * this.z);
            float _t8 = java.lang.Math.fma(this.x, this.z, -this.y * this.w);
            float _t12 = 0.5f * java.lang.Math.fma(-this.y, this.y, java.lang.Math.fma(-this.x, this.x, java.lang.Math.fma(this.z, this.z, this.w * this.w)));
            float _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
            float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
            if (_t14 != 0.0f) {
                return new Float3(_t8 * _t15, _t7 * _t15, _t12 * _t15);
            } else {
                return Float3.ZERO;
            }
        } else {
            float _t7 = this.x * this.w + this.y * this.z;
            float _t8 = this.x * this.z - this.y * this.w;
            float _t12 = 0.5f * (this.z * this.z + this.w * this.w - this.x * this.x - this.y * this.y);
            float _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
            float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
            if (_t14 != 0.0f) {
                return new Float3(_t8 * _t15, _t7 * _t15, _t12 * _t15);
            } else {
                return Float3.ZERO;
            }
        }
    }

    /**
     * Compute the length of this quaternion.
     * <p>
     * Result range: {@code [0, Infinity)}.
     * <p>
     * Valid input: nonzero magnitudes must lie between {@code 1e-19} and {@code 5e18}.
     *
     * @return the length of this quaternion
     */
    public float length() {
        if (org.joml2.internal.FmaSwitch.ON) {
            return (float) java.lang.Math.sqrt(java.lang.Math.fma(this.w, this.w, java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y))));
        } else {
            return (float) java.lang.Math.sqrt(this.w * this.w + (this.z * this.z + (this.x * this.x + this.y * this.y)));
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
    public float lengthSquared() {
        if (org.joml2.internal.FmaSwitch.ON) {
            return java.lang.Math.fma(this.w, this.w, java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y)));
        } else {
            return this.w * this.w + (this.z * this.z + (this.x * this.x + this.y * this.y));
        }
    }

    /**
     * Compute the natural logarithm of this quaternion.
     * <p>
     * The rotation angle is recovered with {@code atan2}, so it keeps full {@code float} resolution
     * down to 0 - small rotations are not truncated.
     * <p>
     * For a negative real quaternion ({@code x = y = z = 0}, {@code w < 0}), the axis of rotation
     * is undetermined. This method returns the logarithm of {@code -w} with a zero vector part.
     * Applying {@code exp} to that result gives the positive real quaternion.
     * <p>
     * Valid input: this quaternion must be non-zero.
     *
     * @return the resulting quaternion
     */
    public FloatQuat log() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t2 = java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y));
            float _t7 = _t2 > 0.0f ? Math.atan2((float) java.lang.Math.sqrt(_t2), this.w) / (float) java.lang.Math.sqrt(_t2) : 0.0f;
            return new FloatQuat(this.x * _t7, this.y * _t7, this.z * _t7, 0.5f * Math.log(java.lang.Math.fma(this.w, this.w, _t2)));
        } else {
            float _t2 = this.z * this.z + (this.x * this.x + this.y * this.y);
            float _t7 = _t2 > 0.0f ? Math.atan2((float) java.lang.Math.sqrt(_t2), this.w) / (float) java.lang.Math.sqrt(_t2) : 0.0f;
            return new FloatQuat(this.x * _t7, this.y * _t7, this.z * _t7, 0.5f * Math.log(this.w * this.w + _t2));
        }
    }

    /**
     * Obtain the direction of {@code -X} after the transformation represented by this quaternion is
     * applied.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the resulting vector
     */
    public Float3 negativeX() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t7 = java.lang.Math.fma(this.x, this.y, this.z * this.w);
            float _t8 = java.lang.Math.fma(this.x, this.z, -this.y * this.w);
            float _t12 = 0.5f * java.lang.Math.fma(-this.z, this.z, java.lang.Math.fma(-this.y, this.y, java.lang.Math.fma(this.x, this.x, this.w * this.w)));
            float _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
            float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
            if (_t14 != 0.0f) {
                return new Float3(-(_t12 * _t15), -(_t7 * _t15), -(_t8 * _t15));
            } else {
                return Float3.ZERO;
            }
        } else {
            float _t7 = this.x * this.y + this.z * this.w;
            float _t8 = this.x * this.z - this.y * this.w;
            float _t12 = 0.5f * (this.x * this.x + this.w * this.w - this.y * this.y - this.z * this.z);
            float _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
            float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
            if (_t14 != 0.0f) {
                return new Float3(-(_t12 * _t15), -(_t7 * _t15), -(_t8 * _t15));
            } else {
                return Float3.ZERO;
            }
        }
    }

    /**
     * Obtain the direction of {@code -Y} after the transformation represented by this quaternion is
     * applied.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the resulting vector
     */
    public Float3 negativeY() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t7 = java.lang.Math.fma(this.x, this.w, this.y * this.z);
            float _t8 = java.lang.Math.fma(this.x, this.y, -this.z * this.w);
            float _t12 = 0.5f * java.lang.Math.fma(-this.x, this.x, java.lang.Math.fma(-this.z, this.z, java.lang.Math.fma(this.y, this.y, this.w * this.w)));
            float _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
            float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
            if (_t14 != 0.0f) {
                return new Float3(-(_t8 * _t15), -(_t12 * _t15), -(_t7 * _t15));
            } else {
                return Float3.ZERO;
            }
        } else {
            float _t7 = this.x * this.w + this.y * this.z;
            float _t8 = this.x * this.y - this.z * this.w;
            float _t12 = 0.5f * (this.y * this.y + this.w * this.w - this.z * this.z - this.x * this.x);
            float _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
            float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
            if (_t14 != 0.0f) {
                return new Float3(-(_t8 * _t15), -(_t12 * _t15), -(_t7 * _t15));
            } else {
                return Float3.ZERO;
            }
        }
    }

    /**
     * Obtain the direction of {@code -Z} after the transformation represented by this quaternion is
     * applied.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the resulting vector
     */
    public Float3 negativeZ() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t7 = java.lang.Math.fma(this.x, this.z, this.y * this.w);
            float _t8 = java.lang.Math.fma(this.y, this.z, -this.x * this.w);
            float _t12 = 0.5f * java.lang.Math.fma(-this.y, this.y, java.lang.Math.fma(-this.x, this.x, java.lang.Math.fma(this.z, this.z, this.w * this.w)));
            float _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
            float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
            if (_t14 != 0.0f) {
                return new Float3(-(_t7 * _t15), -(_t8 * _t15), -(_t12 * _t15));
            } else {
                return Float3.ZERO;
            }
        } else {
            float _t7 = this.x * this.z + this.y * this.w;
            float _t8 = this.y * this.z - this.x * this.w;
            float _t12 = 0.5f * (this.z * this.z + this.w * this.w - this.x * this.x - this.y * this.y);
            float _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
            float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
            if (_t14 != 0.0f) {
                return new Float3(-(_t7 * _t15), -(_t8 * _t15), -(_t12 * _t15));
            } else {
                return Float3.ZERO;
            }
        }
    }

    /**
     * Normalize this quaternion to unit length.
     * <p>
     * Valid input: nonzero magnitudes must lie between {@code 1e-19} and {@code 5e18}.
     *
     * @return the resulting quaternion
     */
    public FloatQuat normalize() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t3 = java.lang.Math.fma(this.w, this.w, java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y)));
            float _t4 = 1.0f / (float) java.lang.Math.sqrt(_t3);
            if (_t3 != 0.0f) {
                return new FloatQuat(this.x * _t4, this.y * _t4, this.z * _t4, this.w * _t4);
            } else {
                return FloatQuat.ZERO;
            }
        } else {
            float _t3 = this.w * this.w + (this.z * this.z + (this.x * this.x + this.y * this.y));
            float _t4 = 1.0f / (float) java.lang.Math.sqrt(_t3);
            if (_t3 != 0.0f) {
                return new FloatQuat(this.x * _t4, this.y * _t4, this.z * _t4, this.w * _t4);
            } else {
                return FloatQuat.ZERO;
            }
        }
    }

    /**
     * Obtain the direction of {@code -X} after the transformation represented by this quaternion is
     * applied.
     * <p>
     * This method skips the normalization the plain variant performs.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @return the resulting vector
     */
    public Float3 normalizedNegativeX() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t0 = this.z + this.z;
            float _t1 = this.y + this.y;
            return new Float3(java.lang.Math.fma(this.z, _t0, java.lang.Math.fma(this.y, _t1, -1.0f)), -java.lang.Math.fma(this.x, _t1, this.w * _t0), java.lang.Math.fma(this.w, _t1, -(this.x * _t0)));
        } else {
            float _t0 = this.z + this.z;
            float _t1 = this.y + this.y;
            return new Float3(this.z * _t0 + (this.y * _t1 - 1.0f), -(this.x * _t1 + this.w * _t0), this.w * _t1 - this.x * _t0);
        }
    }

    /**
     * Obtain the direction of {@code -Y} after the transformation represented by this quaternion is
     * applied.
     * <p>
     * This method skips the normalization the plain variant performs.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @return the resulting vector
     */
    public Float3 normalizedNegativeY() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t0 = this.z + this.z;
            float _t1 = this.x + this.x;
            return new Float3(java.lang.Math.fma(this.w, _t0, -(this.y * _t1)), java.lang.Math.fma(this.x, _t1, java.lang.Math.fma(this.z, _t0, -1.0f)), -java.lang.Math.fma(this.y, _t0, this.w * _t1));
        } else {
            float _t0 = this.z + this.z;
            float _t1 = this.x + this.x;
            return new Float3(this.w * _t0 - this.y * _t1, this.x * _t1 + (this.z * _t0 - 1.0f), -(this.y * _t0 + this.w * _t1));
        }
    }

    /**
     * Obtain the direction of {@code -Z} after the transformation represented by this quaternion is
     * applied.
     * <p>
     * This method skips the normalization the plain variant performs.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @return the resulting vector
     */
    public Float3 normalizedNegativeZ() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t0 = this.x + this.x;
            float _t1 = this.y + this.y;
            return new Float3(-java.lang.Math.fma(this.z, _t0, this.w * _t1), java.lang.Math.fma(this.w, _t0, -(this.z * _t1)), java.lang.Math.fma(this.y, _t1, java.lang.Math.fma(this.x, _t0, -1.0f)));
        } else {
            float _t0 = this.x + this.x;
            float _t1 = this.y + this.y;
            return new Float3(-(this.z * _t0 + this.w * _t1), this.w * _t0 - this.z * _t1, this.y * _t1 + (this.x * _t0 - 1.0f));
        }
    }

    /**
     * Obtain the direction of {@code +X} after the transformation represented by this quaternion is
     * applied.
     * <p>
     * This method skips the normalization the plain variant performs.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @return the resulting vector
     */
    public Float3 normalizedPositiveX() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t0 = this.y + this.y;
            float _t1 = this.z + this.z;
            return new Float3(java.lang.Math.fma(-this.y, _t0, java.lang.Math.fma(-this.z, _t1, 1.0f)), java.lang.Math.fma(this.x, _t0, this.w * _t1), java.lang.Math.fma(this.x, _t1, -(this.w * _t0)));
        } else {
            float _t0 = this.y + this.y;
            float _t1 = this.z + this.z;
            return new Float3(1.0f - this.z * _t1 - this.y * _t0, this.x * _t0 + this.w * _t1, this.x * _t1 - this.w * _t0);
        }
    }

    /**
     * Obtain the direction of {@code +Y} after the transformation represented by this quaternion is
     * applied.
     * <p>
     * This method skips the normalization the plain variant performs.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @return the resulting vector
     */
    public Float3 normalizedPositiveY() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t0 = this.x + this.x;
            float _t1 = this.z + this.z;
            return new Float3(java.lang.Math.fma(this.y, _t0, -(this.w * _t1)), java.lang.Math.fma(-this.z, _t1, java.lang.Math.fma(-this.x, _t0, 1.0f)), java.lang.Math.fma(this.y, _t1, this.w * _t0));
        } else {
            float _t0 = this.x + this.x;
            float _t1 = this.z + this.z;
            return new Float3(this.y * _t0 - this.w * _t1, 1.0f - this.x * _t0 - this.z * _t1, this.y * _t1 + this.w * _t0);
        }
    }

    /**
     * Obtain the direction of {@code +Z} after the transformation represented by this quaternion is
     * applied.
     * <p>
     * This method skips the normalization the plain variant performs.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @return the resulting vector
     */
    public Float3 normalizedPositiveZ() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t0 = this.x + this.x;
            float _t1 = this.y + this.y;
            return new Float3(java.lang.Math.fma(this.z, _t0, this.w * _t1), java.lang.Math.fma(this.z, _t1, -(this.w * _t0)), java.lang.Math.fma(-this.x, _t0, java.lang.Math.fma(-this.y, _t1, 1.0f)));
        } else {
            float _t0 = this.x + this.x;
            float _t1 = this.y + this.y;
            return new Float3(this.z * _t0 + this.w * _t1, this.z * _t1 - this.w * _t0, 1.0f - this.y * _t1 - this.x * _t0);
        }
    }

    /**
     * Obtain the direction of {@code +X} after the transformation represented by this quaternion is
     * applied.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the resulting vector
     */
    public Float3 positiveX() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t7 = java.lang.Math.fma(this.x, this.y, this.z * this.w);
            float _t8 = java.lang.Math.fma(this.x, this.z, -this.y * this.w);
            float _t12 = 0.5f * java.lang.Math.fma(-this.z, this.z, java.lang.Math.fma(-this.y, this.y, java.lang.Math.fma(this.x, this.x, this.w * this.w)));
            float _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
            float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
            if (_t14 != 0.0f) {
                return new Float3(_t12 * _t15, _t7 * _t15, _t8 * _t15);
            } else {
                return Float3.ZERO;
            }
        } else {
            float _t7 = this.x * this.y + this.z * this.w;
            float _t8 = this.x * this.z - this.y * this.w;
            float _t12 = 0.5f * (this.x * this.x + this.w * this.w - this.y * this.y - this.z * this.z);
            float _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
            float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
            if (_t14 != 0.0f) {
                return new Float3(_t12 * _t15, _t7 * _t15, _t8 * _t15);
            } else {
                return Float3.ZERO;
            }
        }
    }

    /**
     * Obtain the direction of {@code +Y} after the transformation represented by this quaternion is
     * applied.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the resulting vector
     */
    public Float3 positiveY() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t7 = java.lang.Math.fma(this.x, this.w, this.y * this.z);
            float _t8 = java.lang.Math.fma(this.x, this.y, -this.z * this.w);
            float _t12 = 0.5f * java.lang.Math.fma(-this.x, this.x, java.lang.Math.fma(-this.z, this.z, java.lang.Math.fma(this.y, this.y, this.w * this.w)));
            float _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
            float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
            if (_t14 != 0.0f) {
                return new Float3(_t8 * _t15, _t12 * _t15, _t7 * _t15);
            } else {
                return Float3.ZERO;
            }
        } else {
            float _t7 = this.x * this.w + this.y * this.z;
            float _t8 = this.x * this.y - this.z * this.w;
            float _t12 = 0.5f * (this.y * this.y + this.w * this.w - this.z * this.z - this.x * this.x);
            float _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
            float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
            if (_t14 != 0.0f) {
                return new Float3(_t8 * _t15, _t12 * _t15, _t7 * _t15);
            } else {
                return Float3.ZERO;
            }
        }
    }

    /**
     * Obtain the direction of {@code +Z} after the transformation represented by this quaternion is
     * applied.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the resulting vector
     */
    public Float3 positiveZ() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t7 = java.lang.Math.fma(this.x, this.z, this.y * this.w);
            float _t8 = java.lang.Math.fma(this.y, this.z, -this.x * this.w);
            float _t12 = 0.5f * java.lang.Math.fma(-this.y, this.y, java.lang.Math.fma(-this.x, this.x, java.lang.Math.fma(this.z, this.z, this.w * this.w)));
            float _t14 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t7, _t7, _t8 * _t8));
            float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
            if (_t14 != 0.0f) {
                return new Float3(_t7 * _t15, _t8 * _t15, _t12 * _t15);
            } else {
                return Float3.ZERO;
            }
        } else {
            float _t7 = this.x * this.z + this.y * this.w;
            float _t8 = this.y * this.z - this.x * this.w;
            float _t12 = 0.5f * (this.z * this.z + this.w * this.w - this.x * this.x - this.y * this.y);
            float _t14 = _t12 * _t12 + (_t7 * _t7 + _t8 * _t8);
            float _t15 = 1.0f / (float) java.lang.Math.sqrt(_t14);
            if (_t14 != 0.0f) {
                return new Float3(_t7 * _t15, _t8 * _t15, _t12 * _t15);
            } else {
                return Float3.ZERO;
            }
        }
    }

    /**
     * Raise this quaternion to the power of {@code t}, i.e. compute {@code exp(t * log(this))}.
     * <p>
     * The rotation angle is recovered with {@code atan2}, so it keeps full {@code float} resolution
     * down to 0 - small rotations are not truncated.
     * <p>
     * Valid input: {@code t} must lie in {@code [-4096, 4096]}.
     *
     * @param t the exponent
     * @return the resulting quaternion
     */
    public FloatQuat pow(float t) {
        if (!org.joml2.internal.FmaSwitch.ON) return pow_mulAdd(t);
        float _t2 = java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y));
        float _t7 = t * Math.atan2((float) java.lang.Math.sqrt(_t2), this.w);
        float _t14 = Math.exp(t == 0.0f ? 0.0f : t * 0.5f * Math.log(java.lang.Math.fma(this.w, this.w, _t2)));
        if (!(_t14 < Float.POSITIVE_INFINITY)) return pow_degenerate_fma(t);
        float _t15 = _t2 > 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t2) : 0.0f;
        float _t16 = Math.sinWithCos(_t7) * _t14;
        return new FloatQuat(_t16 * (this.x * _t15), _t16 * (this.y * _t15), _t16 * (this.z * _t15), _t14 * (_t2 > 0.0f ? Math.cosWithSin(_t7) : 1.0f));
    }

    /** {@code pow} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatQuat pow_mulAdd(float t) {
        float _t2 = this.z * this.z + (this.x * this.x + this.y * this.y);
        float _t7 = t * Math.atan2((float) java.lang.Math.sqrt(_t2), this.w);
        float _t14 = Math.exp(t == 0.0f ? 0.0f : t * 0.5f * Math.log(this.w * this.w + _t2));
        if (!(_t14 < Float.POSITIVE_INFINITY)) return pow_degenerate_mulAdd(t);
        float _t15 = _t2 > 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t2) : 0.0f;
        float _t16 = Math.sinWithCos(_t7) * _t14;
        return new FloatQuat(_t16 * (this.x * _t15), _t16 * (this.y * _t15), _t16 * (this.z * _t15), _t14 * (_t2 > 0.0f ? Math.cosWithSin(_t7) : 1.0f));
    }

    /**
     * Degenerate-input path of {@code pow}: its methods leave here when the exponential of the
     * scalar part overflows or is NaN; reached only through them.
     */
    private FloatQuat pow_degenerate_fma(float t) {
        float _t2 = java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y));
        float _t8 = t * Math.atan2((float) java.lang.Math.sqrt(_t2), this.w);
        float _t9 = Math.sinWithCos(_t8);
        float _t15 = Math.min(Math.exp(0.5f * (t == 0.0f ? 0.0f : t * 0.5f * Math.log(java.lang.Math.fma(this.w, this.w, _t2)))), 3.4028235E38f);
        float _t16 = _t2 > 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t2) : 0.0f;
        return new FloatQuat(_t15 * (_t15 * (_t9 * (this.x * _t16))), _t15 * (_t15 * (_t9 * (this.y * _t16))), _t15 * (_t15 * (_t9 * (this.z * _t16))), _t15 * (_t15 * (_t2 > 0.0f ? Math.cosWithSin(_t8) : 1.0f)));
    }

    /**
     * Degenerate-input path of {@code pow}: its methods leave here when the exponential of the
     * scalar part overflows or is NaN; reached only through them.
     */
    private FloatQuat pow_degenerate_mulAdd(float t) {
        float _t2 = this.z * this.z + (this.x * this.x + this.y * this.y);
        float _t8 = t * Math.atan2((float) java.lang.Math.sqrt(_t2), this.w);
        float _t9 = Math.sinWithCos(_t8);
        float _t15 = Math.min(Math.exp(0.5f * (t == 0.0f ? 0.0f : t * 0.5f * Math.log(this.w * this.w + _t2))), 3.4028235E38f);
        float _t16 = _t2 > 0.0f ? 1.0f / (float) java.lang.Math.sqrt(_t2) : 0.0f;
        return new FloatQuat(_t15 * (_t15 * (_t9 * (this.x * _t16))), _t15 * (_t15 * (_t9 * (this.y * _t16))), _t15 * (_t15 * (_t9 * (this.z * _t16))), _t15 * (_t15 * (_t2 > 0.0f ? Math.cosWithSin(_t8) : 1.0f)));
    }

    /**
     * Multiply this quaternion on the left by {@code other}.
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
     * @return the resulting quaternion
     */
    public FloatQuat premul(FloatQuat other) {
        return preMul(other);
    }

    /**
     * Multiply this quaternion on the left by ({@code otherX}, {@code otherY}, {@code otherZ},
     * {@code otherW}).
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
     * @return the resulting quaternion
     */
    public FloatQuat premul(float otherX, float otherY, float otherZ, float otherW) {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new FloatQuat(java.lang.Math.fma(otherX, this.w, otherW * this.x) + java.lang.Math.fma(otherY, this.z, -(otherZ * this.y)), java.lang.Math.fma(otherY, this.w, otherZ * this.x) + java.lang.Math.fma(otherW, this.y, -otherX * this.z), java.lang.Math.fma(otherX, this.y, otherW * this.z) + java.lang.Math.fma(otherZ, this.w, -(otherY * this.x)), java.lang.Math.fma(otherW, this.w, -otherX * this.x) - java.lang.Math.fma(otherY, this.y, otherZ * this.z));
        } else {
            return new FloatQuat(otherX * this.w + otherW * this.x + (otherY * this.z - otherZ * this.y), otherY * this.w + otherZ * this.x + (otherW * this.y - otherX * this.z), otherX * this.y + otherW * this.z + (otherZ * this.w - otherY * this.x), otherW * this.w - otherX * this.x - (otherY * this.y + otherZ * this.z));
        }
    }

    /**
     * Rotate this quaternion towards {@code target}, by at most the specified angle.
     * <p>
     * The angle between the rotations comes from the differences of their components, so it keeps
     * full {@code float} resolution down to 0 - the last small step is not lost.
     * <p>
     * Valid input: this quaternion must have unit length; {@code target} must have unit length;
     * {@code step} must not be negative.
     *
     * @param target the target rotation
     * @param step the maximum rotation angle in radians
     * @return the resulting quaternion
     */
    public FloatQuat rotateTowards(FloatQuat target, float step) {
        float targetX = target.x;
        float targetY = target.y;
        float targetZ = target.z;
        float targetW = target.w;
        if (!org.joml2.internal.FmaSwitch.ON) return rotateTowards_mulAdd(targetX, targetY, targetZ, targetW, step);
        float _t5 = Math.min(0.5f * step, 2.0f);
        float _t11 = java.lang.Math.fma(this.w, targetW, java.lang.Math.fma(this.z, targetZ, java.lang.Math.fma(this.x, targetX, this.y * targetY)));
        float _t12 = java.lang.Math.abs(_t11);
        float _t13 = _t11 < 0.0f ? -1.0f : 1.0f;
        float _t14 = java.lang.Math.fma(-targetW, _t13, this.w);
        float _t15 = java.lang.Math.fma(-targetZ, _t13, this.z);
        float _t16 = java.lang.Math.fma(-targetX, _t13, this.x);
        float _t17 = java.lang.Math.fma(-targetY, _t13, this.y);
        float _t21 = java.lang.Math.fma(_t14, _t14, java.lang.Math.fma(_t15, _t15, java.lang.Math.fma(_t16, _t16, _t17 * _t17)));
        return rotateTowards_s6b684b4e_tail_fma(Math.sinWithCos(_t5) / (float) java.lang.Math.sqrt(_t21 * java.lang.Math.fma(0.25f, _t21, _t12)), _t12, _t5, _t13, targetX, targetW, targetZ, targetY);
    }

    /** Private tail of {@code rotateTowards}; reached only through it. */
    private FloatQuat rotateTowards_s6b684b4e_tail_fma(float _t25, float _t12, float _t5, float _t13, float targetX, float targetW, float targetZ, float targetY) {
        float _t27 = java.lang.Math.fma(-_t25, _t12, Math.cosWithSin(_t5));
        float _t28, _t29;
        if (_t27 > 0.0f) {
            _t28 = _t27;
            _t29 = _t25 * _t13;
        } else {
            _t28 = 0.0f;
            _t29 = _t13;
        }
        float _t34 = java.lang.Math.fma(this.x, _t28, targetX * _t29);
        float _t35 = java.lang.Math.fma(this.w, _t28, targetW * _t29);
        float _t36 = java.lang.Math.fma(this.z, _t28, targetZ * _t29);
        float _t37 = java.lang.Math.fma(this.y, _t28, targetY * _t29);
        float _t42 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t35, _t35, java.lang.Math.fma(_t36, _t36, java.lang.Math.fma(_t34, _t34, _t37 * _t37))));
        return new FloatQuat(_t34 * _t42, _t37 * _t42, _t36 * _t42, _t35 * _t42);
    }

    /** Private tail of {@code rotateTowards}; reached only through it. */
    private FloatQuat rotateTowards_s6b684b4e_tail_mulAdd(float _t25, float _t12, float _t5, float _t13, float targetX, float targetW, float targetZ, float targetY) {
        float _t27 = Math.cosWithSin(_t5) - _t25 * _t12;
        float _t28, _t29;
        if (_t27 > 0.0f) {
            _t28 = _t27;
            _t29 = _t25 * _t13;
        } else {
            _t28 = 0.0f;
            _t29 = _t13;
        }
        float _t34 = this.x * _t28 + targetX * _t29;
        float _t35 = this.w * _t28 + targetW * _t29;
        float _t36 = this.z * _t28 + targetZ * _t29;
        float _t37 = this.y * _t28 + targetY * _t29;
        float _t42 = 1.0f / (float) java.lang.Math.sqrt(_t35 * _t35 + (_t36 * _t36 + (_t34 * _t34 + _t37 * _t37)));
        return new FloatQuat(_t34 * _t42, _t37 * _t42, _t36 * _t42, _t35 * _t42);
    }

    /**
     * Rotate this quaternion towards ({@code targetX}, {@code targetY}, {@code targetZ},
     * {@code targetW}), by at most the specified angle.
     * <p>
     * The angle between the rotations comes from the differences of their components, so it keeps
     * full {@code float} resolution down to 0 - the last small step is not lost.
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
     * @return the resulting quaternion
     */
    public FloatQuat rotateTowards(float targetX, float targetY, float targetZ, float targetW, float step) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateTowards_mulAdd(targetX, targetY, targetZ, targetW, step);
        float _t5 = Math.min(0.5f * step, 2.0f);
        float _t11 = java.lang.Math.fma(this.w, targetW, java.lang.Math.fma(this.z, targetZ, java.lang.Math.fma(this.x, targetX, this.y * targetY)));
        float _t12 = java.lang.Math.abs(_t11);
        float _t13 = _t11 < 0.0f ? -1.0f : 1.0f;
        float _t14 = java.lang.Math.fma(-targetW, _t13, this.w);
        float _t15 = java.lang.Math.fma(-targetZ, _t13, this.z);
        float _t16 = java.lang.Math.fma(-targetX, _t13, this.x);
        float _t17 = java.lang.Math.fma(-targetY, _t13, this.y);
        float _t21 = java.lang.Math.fma(_t14, _t14, java.lang.Math.fma(_t15, _t15, java.lang.Math.fma(_t16, _t16, _t17 * _t17)));
        return rotateTowards_s6b684b4e_tail_fma(Math.sinWithCos(_t5) / (float) java.lang.Math.sqrt(_t21 * java.lang.Math.fma(0.25f, _t21, _t12)), _t12, _t5, _t13, targetX, targetW, targetZ, targetY);
    }

    /** {@code rotateTowards} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatQuat rotateTowards_mulAdd(float targetX, float targetY, float targetZ, float targetW, float step) {
        float _t5 = Math.min(0.5f * step, 2.0f);
        float _t11 = this.w * targetW + (this.z * targetZ + (this.x * targetX + this.y * targetY));
        float _t12 = java.lang.Math.abs(_t11);
        float _t13 = _t11 < 0.0f ? -1.0f : 1.0f;
        float _t14 = this.w - targetW * _t13;
        float _t15 = this.z - targetZ * _t13;
        float _t16 = this.x - targetX * _t13;
        float _t17 = this.y - targetY * _t13;
        float _t21 = _t14 * _t14 + (_t15 * _t15 + (_t16 * _t16 + _t17 * _t17));
        return rotateTowards_s6b684b4e_tail_mulAdd(Math.sinWithCos(_t5) / (float) java.lang.Math.sqrt(_t21 * (0.25f * _t21 + _t12)), _t12, _t5, _t13, targetX, targetW, targetZ, targetY);
    }

    /**
     * Get the normalized rotation axis of this quaternion, unless the rotation angle is zero.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the rotation axis, or an empty {@code Optional} when the rotation angle is zero
     */
    public java.util.Optional<Float3> tryAxis() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _ct0 = java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y));
            if (!(_ct0 > 0.0f)) return java.util.Optional.empty();
            float _t4 = 1.0f / (float) java.lang.Math.sqrt(_ct0);
            return java.util.Optional.of(new Float3(this.x * _t4, this.y * _t4, this.z * _t4));
        } else {
            float _ct0 = this.z * this.z + (this.x * this.x + this.y * this.y);
            if (!(_ct0 > 0.0f)) return java.util.Optional.empty();
            float _t4 = 1.0f / (float) java.lang.Math.sqrt(_ct0);
            return java.util.Optional.of(new Float3(this.x * _t4, this.y * _t4, this.z * _t4));
        }
    }

    /**
     * Compute the nonnegative {@code w} that gives this quaternion unit length for its current
     * {@code x}, {@code y} and {@code z}, if such a value exists.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return this quaternion with the recomputed {@code w}, or an empty {@code Optional} when
     *        {@code x² + y² + z²} exceeds 1 by more than 8 units in the last place of 1 (no unit
     *        quaternion has these components); within that tolerance, {@code w} is 0
     */
    public java.util.Optional<FloatQuat> tryCalculateW() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t0 = java.lang.Math.abs(this.x);
            float _t1 = java.lang.Math.abs(this.y);
            float _t2 = java.lang.Math.abs(this.z);
            float _t3 = Math.max(_t0, _t1);
            float _t4 = Math.min(_t0, _t1);
            float _t5 = Math.min(_t3, _t2);
            float _t6 = Math.max(_t3, _t2);
            float _ct0 = java.lang.Math.fma(-_t5, _t5, java.lang.Math.fma(-_t4, _t4, java.lang.Math.fma(-_t6, _t6, 1.0f)));
            if (!(_ct0 > -9.536744E-7f)) return java.util.Optional.empty();
            return java.util.Optional.of(new FloatQuat(this.x, this.y, this.z, (float) java.lang.Math.sqrt(Math.max(0.0f, _ct0))));
        } else {
            float _t0 = java.lang.Math.abs(this.x);
            float _t1 = java.lang.Math.abs(this.y);
            float _t2 = java.lang.Math.abs(this.z);
            float _t3 = Math.max(_t0, _t1);
            float _t4 = Math.min(_t0, _t1);
            float _t5 = Math.min(_t3, _t2);
            float _t6 = Math.max(_t3, _t2);
            float _ct0 = 1.0f - _t6 * _t6 - _t4 * _t4 - _t5 * _t5;
            if (!(_ct0 > -9.536744E-7f)) return java.util.Optional.empty();
            return java.util.Optional.of(new FloatQuat(this.x, this.y, this.z, (float) java.lang.Math.sqrt(Math.max(0.0f, _ct0))));
        }
    }

    /**
     * Compute the nonnegative {@code w} that gives this quaternion unit length for its current
     * {@code x}, {@code y} and {@code z}, if such a value exists.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @param epsilon how far {@code x² + y² + z²} may exceed 1 for {@code w} to be 0 rather than
     *        the result empty; the overload without it uses {@code 8 * 2^-23}
     * @return this quaternion with the recomputed {@code w}, or an empty {@code Optional} when
     *        {@code x² + y² + z²} exceeds 1 by more than {@code epsilon} (no unit quaternion has
     *        these components); within that tolerance, {@code w} is 0
     */
    public java.util.Optional<FloatQuat> tryCalculateW(float epsilon) {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t0 = java.lang.Math.abs(this.x);
            float _t1 = java.lang.Math.abs(this.y);
            float _t2 = java.lang.Math.abs(this.z);
            float _t3 = Math.max(_t0, _t1);
            float _t4 = Math.min(_t0, _t1);
            float _t5 = Math.min(_t3, _t2);
            float _t6 = Math.max(_t3, _t2);
            float _ct0 = java.lang.Math.fma(-_t5, _t5, java.lang.Math.fma(-_t4, _t4, java.lang.Math.fma(-_t6, _t6, 1.0f)));
            if (!(_ct0 > Math.nextDown(-epsilon))) return java.util.Optional.empty();
            return java.util.Optional.of(new FloatQuat(this.x, this.y, this.z, (float) java.lang.Math.sqrt(Math.max(0.0f, _ct0))));
        } else {
            float _t0 = java.lang.Math.abs(this.x);
            float _t1 = java.lang.Math.abs(this.y);
            float _t2 = java.lang.Math.abs(this.z);
            float _t3 = Math.max(_t0, _t1);
            float _t4 = Math.min(_t0, _t1);
            float _t5 = Math.min(_t3, _t2);
            float _t6 = Math.max(_t3, _t2);
            float _ct0 = 1.0f - _t6 * _t6 - _t4 * _t4 - _t5 * _t5;
            if (!(_ct0 > Math.nextDown(-epsilon))) return java.util.Optional.empty();
            return java.util.Optional.of(new FloatQuat(this.x, this.y, this.z, (float) java.lang.Math.sqrt(Math.max(0.0f, _ct0))));
        }
    }

    /**
     * Normalize this quaternion to unit length, unless it has zero length.
     * <p>
     * Valid input: nonzero magnitudes must lie between {@code 1e-19} and {@code 5e18}.
     *
     * @return the normalized quaternion, or an empty {@code Optional} when this quaternion has zero
     *        length
     */
    public java.util.Optional<FloatQuat> tryNormalize() {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _ct0 = java.lang.Math.fma(this.w, this.w, java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y)));
            if (!(_ct0 > 0.0f)) return java.util.Optional.empty();
            float _t5 = 1.0f / (float) java.lang.Math.sqrt(_ct0);
            return java.util.Optional.of(new FloatQuat(this.x * _t5, this.y * _t5, this.z * _t5, this.w * _t5));
        } else {
            float _ct0 = this.w * this.w + (this.z * this.z + (this.x * this.x + this.y * this.y));
            if (!(_ct0 > 0.0f)) return java.util.Optional.empty();
            float _t5 = 1.0f / (float) java.lang.Math.sqrt(_ct0);
            return java.util.Optional.of(new FloatQuat(this.x * _t5, this.y * _t5, this.z * _t5, this.w * _t5));
        }
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private FloatQuat lookAlong_lh_fma(Float3 dir, Float3 up) {
        return lookAlong_lh_fma(dir.x(), dir.y(), dir.z(), up.x(), up.y(), up.z());
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private FloatQuat lookAlong_lh_mulAdd(Float3 dir, Float3 up) {
        float dirX = dir.x();
        float dirY = dir.y();
        float dirZ = dir.z();
        float upX = up.x();
        float upY = up.y();
        float upZ = up.z();
        float _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        float _sp0 = _t7 / _t6;
        if (!(_t6 > 1.1754944E-38f && _t6 < Float.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        float _t12 = 1.0f / (float) java.lang.Math.sqrt(_t6);
        float _t21 = upY - dirY * _sp0;
        float _t22 = upZ - dirZ * _sp0;
        float _t23 = upX - dirX * _sp0;
        float _t30 = dirZ * _t21 - dirY * _t22;
        float _t31 = dirY * _t23 - dirX * _t21;
        float _t32 = dirX * _t22 - dirZ * _t23;
        float _t35 = _t31 * _t31 + (_t32 * _t32 + _t30 * _t30);
        if (!(_t35 > (_t7 * _t7 + _t35) * 2.910383E-11f + 1.1754944E-38f && _t35 < Float.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_lh_s524747ee_tail_mulAdd(dirX, _t12, dirY, _t30, 1.0f / (float) java.lang.Math.sqrt(_t35), _t31, _t32, dirZ * _t12, dirZ, -dirZ);
    }

    /**
     * Private tail of {@code lookAlong_lh}. Shared by 2 identical private paths of
     * {@code lookAlong}; reached only through it.
     */
    private FloatQuat lookAlong_lh_s524747ee_tail_fma(float dirX, float _t12, float dirY, float _t30, float _t39, float _t31, float _t32, float _t13, float dirZ, float _t1) {
        float _t14 = dirX * _t12;
        float _t15 = dirY * _t12;
        float _t40 = _t30 * _t39;
        float _t41 = _t31 * _t39;
        float _t42 = _t32 * _t39;
        float _t56 = java.lang.Math.fma(_t13, _t40, -(_t14 * _t41));
        float _t58 = java.lang.Math.fma(_t14, _t42, -(_t15 * _t40));
        float _t59 = java.lang.Math.fma(_t15, _t41, -(_t13 * _t42));
        return lookAlong_lh_s524747ee_tail2_fma(dirZ, _t12, _t13, _t40, _t14, _t41, java.lang.Math.fma(-_t30, _t39, 1.0f), java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(dirZ, _t12, 1.0f)))), java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(_t1, _t12, 1.0f)))), _t1, java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(_t30, _t39, _t56)), java.lang.Math.fma(dirY, _t12, -_t58), Math.max(_t56, _t13), _t56, java.lang.Math.fma(_t32, _t39, _t59), java.lang.Math.fma(dirX, _t12, _t41), java.lang.Math.fma(-_t32, _t39, _t59), java.lang.Math.fma(dirY, _t12, _t58), java.lang.Math.fma(_t31, _t39, -_t14));
    }

    /**
     * Private tail of {@code lookAlong_lh}. Shared by 2 identical private paths of
     * {@code lookAlong}; reached only through it.
     */
    private FloatQuat lookAlong_lh_s524747ee_tail_mulAdd(float dirX, float _t12, float dirY, float _t30, float _t39, float _t31, float _t32, float _t13, float dirZ, float _t1) {
        float _t14 = dirX * _t12;
        float _t15 = dirY * _t12;
        float _t40 = _t30 * _t39;
        float _t41 = _t31 * _t39;
        float _t42 = _t32 * _t39;
        float _t56 = _t13 * _t40 - _t14 * _t41;
        float _t58 = _t14 * _t42 - _t15 * _t40;
        float _t59 = _t15 * _t41 - _t13 * _t42;
        return lookAlong_lh_s524747ee_tail2_mulAdd(dirZ, _t12, _t13, _t40, _t14, _t41, 1.0f - _t30 * _t39, _t13 * _t40 + (_t30 * _t39 + (dirZ * _t12 + 1.0f) - _t14 * _t41), _t30 * _t39 + (_t14 * _t41 + (_t1 * _t12 + 1.0f) - _t13 * _t40), _t1, dirZ * _t12 + (_t30 * _t39 + _t56), dirY * _t12 - _t58, Math.max(_t56, _t13), _t56, _t32 * _t39 + _t59, dirX * _t12 + _t41, _t59 - _t32 * _t39, dirY * _t12 + _t58, _t31 * _t39 - _t14);
    }

    /**
     * Private tail of {@code lookAlong_lh}. Shared by 2 identical private paths of
     * {@code lookAlong}; reached only through it.
     */
    private FloatQuat lookAlong_lh_s524747ee_tail2_fma(float dirZ, float _t12, float _t13, float _t40, float _t14, float _t41, float _t43, float _t70, float _t72, float _t1, float _t69, float _t63, float _t62, float _t56, float _t66, float _t44, float _t67, float _t61, float _t48) {
        float _t73 = java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, _t43)));
        float _sp1 = 0.5f / (float) java.lang.Math.sqrt(_t70);
        float _sp4 = 0.5f / (float) java.lang.Math.sqrt(_t72);
        float _t76 = java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t1, _t12, _t43)));
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t73);
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t76);
        float _t118, _t119;
        if (_t69 > 0.0f) {
            _t118 = _sp1 * _t63;
            _t119 = _sp1 * _t67;
        } else {
            if (_t40 > _t62) {
                _t118 = 0.5f * (float) java.lang.Math.sqrt(_t72);
                _t119 = _sp4 * _t44;
            } else {
                if (_t56 > _t13) {
                    _t118 = _sp2 * _t66;
                    _t119 = _sp2 * _t61;
                } else {
                    _t118 = _sp3 * _t44;
                    _t119 = 0.5f * (float) java.lang.Math.sqrt(_t73);
                }
            }
        }
        return lookAlong_lh_s524747ee_tail3_fma(_t69, _sp1, _t48, _t40, _t62, _sp4, _t66, _t56, _t13, _t76, _sp3, _t61, _t70, _t63, _sp2, _t67, _t118, _t119);
    }

    /**
     * Private tail of {@code lookAlong_lh}. Shared by 2 identical private paths of
     * {@code lookAlong}; reached only through it.
     */
    private FloatQuat lookAlong_lh_s524747ee_tail2_mulAdd(float dirZ, float _t12, float _t13, float _t40, float _t14, float _t41, float _t43, float _t70, float _t72, float _t1, float _t69, float _t63, float _t62, float _t56, float _t66, float _t44, float _t67, float _t61, float _t48) {
        float _t73 = dirZ * _t12 + (_t14 * _t41 + _t43 - _t13 * _t40);
        float _sp1 = 0.5f / (float) java.lang.Math.sqrt(_t70);
        float _sp4 = 0.5f / (float) java.lang.Math.sqrt(_t72);
        float _t76 = _t13 * _t40 + (_t1 * _t12 + _t43 - _t14 * _t41);
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t73);
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t76);
        float _t118, _t119;
        if (_t69 > 0.0f) {
            _t118 = _sp1 * _t63;
            _t119 = _sp1 * _t67;
        } else {
            if (_t40 > _t62) {
                _t118 = 0.5f * (float) java.lang.Math.sqrt(_t72);
                _t119 = _sp4 * _t44;
            } else {
                if (_t56 > _t13) {
                    _t118 = _sp2 * _t66;
                    _t119 = _sp2 * _t61;
                } else {
                    _t118 = _sp3 * _t44;
                    _t119 = 0.5f * (float) java.lang.Math.sqrt(_t73);
                }
            }
        }
        return lookAlong_lh_s524747ee_tail3_mulAdd(_t69, _sp1, _t48, _t40, _t62, _sp4, _t66, _t56, _t13, _t76, _sp3, _t61, _t70, _t63, _sp2, _t67, _t118, _t119);
    }

    /**
     * Private tail of {@code lookAlong_lh}. Shared by 4 identical private paths of
     * {@code lookAlong}; reached only through it.
     */
    private FloatQuat lookAlong_lh_s524747ee_tail3_fma(float _t69, float _sp1, float _t48, float _t40, float _t62, float _sp4, float _t66, float _t56, float _t13, float _t76, float _sp3, float _t61, float _t70, float _t63, float _sp2, float _t67, float _t118, float _t119) {
        float _t120, _t121;
        if (_t69 > 0.0f) {
            _t120 = _sp1 * _t48;
            _t121 = 0.5f * (float) java.lang.Math.sqrt(_t70);
        } else {
            if (_t40 > _t62) {
                _t120 = _sp4 * _t66;
                _t121 = _sp4 * _t63;
            } else {
                if (_t56 > _t13) {
                    _t120 = 0.5f * (float) java.lang.Math.sqrt(_t76);
                    _t121 = _sp2 * _t48;
                } else {
                    _t120 = _sp3 * _t61;
                    _t121 = _sp3 * _t67;
                }
            }
        }
        float _sfx0 = java.lang.Math.fma(this.x, _t121, this.w * _t118) + java.lang.Math.fma(this.y, _t119, -(this.z * _t120));
        float _sfx1 = java.lang.Math.fma(this.y, _t121, this.z * _t118) + java.lang.Math.fma(this.w, _t120, -this.x * _t119);
        float _sfx2 = java.lang.Math.fma(this.x, _t120, this.w * _t119) + java.lang.Math.fma(this.z, _t121, -(this.y * _t118));
        float _sfx3 = java.lang.Math.fma(this.w, _t121, -this.x * _t118) - java.lang.Math.fma(this.y, _t120, this.z * _t119);
        return new FloatQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /**
     * Private tail of {@code lookAlong_lh}. Shared by 4 identical private paths of
     * {@code lookAlong}; reached only through it.
     */
    private FloatQuat lookAlong_lh_s524747ee_tail3_mulAdd(float _t69, float _sp1, float _t48, float _t40, float _t62, float _sp4, float _t66, float _t56, float _t13, float _t76, float _sp3, float _t61, float _t70, float _t63, float _sp2, float _t67, float _t118, float _t119) {
        float _t120, _t121;
        if (_t69 > 0.0f) {
            _t120 = _sp1 * _t48;
            _t121 = 0.5f * (float) java.lang.Math.sqrt(_t70);
        } else {
            if (_t40 > _t62) {
                _t120 = _sp4 * _t66;
                _t121 = _sp4 * _t63;
            } else {
                if (_t56 > _t13) {
                    _t120 = 0.5f * (float) java.lang.Math.sqrt(_t76);
                    _t121 = _sp2 * _t48;
                } else {
                    _t120 = _sp3 * _t61;
                    _t121 = _sp3 * _t67;
                }
            }
        }
        float _sfx0 = this.x * _t121 + this.w * _t118 + (this.y * _t119 - this.z * _t120);
        float _sfx1 = this.y * _t121 + this.z * _t118 + (this.w * _t120 - this.x * _t119);
        float _sfx2 = this.x * _t120 + this.w * _t119 + (this.z * _t121 - this.y * _t118);
        float _sfx3 = this.w * _t121 - this.x * _t118 - (this.y * _t120 + this.z * _t119);
        return new FloatQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private FloatQuat lookAlong_lh_fma(float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        float _sp0 = _t7 / _t6;
        if (!(_t6 > 1.1754944E-38f && _t6 < Float.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        float _t12 = 1.0f / (float) java.lang.Math.sqrt(_t6);
        float _t21 = java.lang.Math.fma(-dirY, _sp0, upY);
        float _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        float _t23 = java.lang.Math.fma(-dirX, _sp0, upX);
        float _t30 = java.lang.Math.fma(dirZ, _t21, -dirY * _t22);
        float _t31 = java.lang.Math.fma(dirY, _t23, -(dirX * _t21));
        float _t32 = java.lang.Math.fma(dirX, _t22, -(dirZ * _t23));
        float _t35 = java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30));
        if (!(_t35 > java.lang.Math.fma(java.lang.Math.fma(_t7, _t7, _t35), 2.910383E-11f, 1.1754944E-38f) && _t35 < Float.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_lh_s524747ee_tail_fma(dirX, _t12, dirY, _t30, 1.0f / (float) java.lang.Math.sqrt(_t35), _t31, _t32, dirZ * _t12, dirZ, -dirZ);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private FloatQuat lookAlong_lh_mulAdd(float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        float _sp0 = _t7 / _t6;
        if (!(_t6 > 1.1754944E-38f && _t6 < Float.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        float _t12 = 1.0f / (float) java.lang.Math.sqrt(_t6);
        float _t21 = upY - dirY * _sp0;
        float _t22 = upZ - dirZ * _sp0;
        float _t23 = upX - dirX * _sp0;
        float _t30 = dirZ * _t21 - dirY * _t22;
        float _t31 = dirY * _t23 - dirX * _t21;
        float _t32 = dirX * _t22 - dirZ * _t23;
        float _t35 = _t31 * _t31 + (_t32 * _t32 + _t30 * _t30);
        if (!(_t35 > (_t7 * _t7 + _t35) * 2.910383E-11f + 1.1754944E-38f && _t35 < Float.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_lh_s524747ee_tail_mulAdd(dirX, _t12, dirY, _t30, 1.0f / (float) java.lang.Math.sqrt(_t35), _t31, _t32, dirZ * _t12, dirZ, -dirZ);
    }

    /** Private tail of {@code lookAlong_lh_degenerate}; reached only through it. */
    private FloatQuat lookAlong_lh_degenerate_s524747ee_tail_fma(float _t31, float _t27, float _t21, float _t24, float _t25, float _t22, float _t23, float _t26, float _t19, float _t32, float _t30, float _t29) {
        float _t33 = java.lang.Math.abs(_t31);
        float _t36 = (float) ((double) _t24 * _t23 - (double) _t25 * _t22 + 0.0);
        float _t37 = (float) ((double) _t26 * _t22 - (double) _t24 * _t21 + 0.0);
        float _t38 = (float) ((double) _t25 * _t21 - (double) _t26 * _t23 + 0.0);
        float _t46 = _t32 > _t33 ? _t30 : -_t31;
        float _t49 = java.lang.Math.fma(_t36, _t36, java.lang.Math.fma(_t37, _t37, _t38 * _t38));
        float _t51, _t52, _t53, _t55;
        if (_t49 <= _t19 * java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t24, _t24, _t25 * _t25)) * 1.4551915E-11f) {
            if (_t32 > _t33) {
                _t51 = 0.0f;
                _t52 = -_t29;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t29, _t29, _t46 * _t46));
            } else {
                _t51 = _t29;
                _t52 = 0.0f;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t29, _t29, _t46 * _t46));
            }
        } else {
            _t51 = _t36;
            _t52 = _t38;
            _t53 = _t37;
            _t55 = 1.0f / (float) java.lang.Math.sqrt(_t49);
        }
        return lookAlong_lh_degenerate_s524747ee_tail2_fma(_t55, _t53, _t51, _t30, _t55 * _t52, _t31, _t55 * _t51, _t29, _t23, _t27, _t21, _t52, java.lang.Math.fma(-_t27, _t21, 1.0f));
    }

    /** Private tail of {@code lookAlong_lh_degenerate}; reached only through it. */
    private FloatQuat lookAlong_lh_degenerate_s524747ee_tail_mulAdd(float _t31, float _t27, float _t21, float _t24, float _t25, float _t22, float _t23, float _t26, float _t19, float _t32, float _t30, float _t29) {
        float _t33 = java.lang.Math.abs(_t31);
        float _t36 = (float) ((double) _t24 * _t23 - (double) _t25 * _t22 + 0.0);
        float _t37 = (float) ((double) _t26 * _t22 - (double) _t24 * _t21 + 0.0);
        float _t38 = (float) ((double) _t25 * _t21 - (double) _t26 * _t23 + 0.0);
        float _t46 = _t32 > _t33 ? _t30 : -_t31;
        float _t49 = _t36 * _t36 + (_t37 * _t37 + _t38 * _t38);
        float _t51, _t52, _t53, _t55;
        if (_t49 <= _t19 * (_t26 * _t26 + (_t24 * _t24 + _t25 * _t25)) * 1.4551915E-11f) {
            if (_t32 > _t33) {
                _t51 = 0.0f;
                _t52 = -_t29;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(_t29 * _t29 + _t46 * _t46);
            } else {
                _t51 = _t29;
                _t52 = 0.0f;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(_t29 * _t29 + _t46 * _t46);
            }
        } else {
            _t51 = _t36;
            _t52 = _t38;
            _t53 = _t37;
            _t55 = 1.0f / (float) java.lang.Math.sqrt(_t49);
        }
        return lookAlong_lh_degenerate_s524747ee_tail2_mulAdd(_t55, _t53, _t51, _t30, _t55 * _t52, _t31, _t55 * _t51, _t29, _t23, _t27, _t21, _t52, 1.0f - _t27 * _t21);
    }

    /**
     * Private tail of {@code lookAlong_lh_degenerate}. Shared by 2 identical private paths of
     * {@code lookAlong}; reached only through it.
     */
    private FloatQuat lookAlong_lh_degenerate_s524747ee_tail2_fma(float _t55, float _t53, float _t51, float _t30, float _t57, float _t31, float _t56, float _t29, float _t23, float _t27, float _t21, float _t52, float _t35) {
        float _t59 = _t55 * _t53;
        float _t72 = java.lang.Math.fma(_t57, _t31, -(_t56 * _t30));
        float _t76 = java.lang.Math.fma(_t59, _t30, -(_t57 * _t29));
        float _t84 = java.lang.Math.fma(_t57, _t31, java.lang.Math.fma(-_t56, _t30, java.lang.Math.fma(_t55, _t52, java.lang.Math.fma(_t27, _t21, 1.0f))));
        float _t86 = java.lang.Math.fma(_t55, _t52, java.lang.Math.fma(-_t57, _t31, java.lang.Math.fma(_t56, _t30, _t35)));
        return lookAlong_lh_degenerate_s524747ee_tail3_fma(_t57, _t31, _t56, _t30, _t55, _t52, _t35, java.lang.Math.fma(_t27, _t21, java.lang.Math.fma(-_t57, _t31, java.lang.Math.fma(_t56, _t30, java.lang.Math.fma(_t55, -_t52, 1.0f)))), _t53, java.lang.Math.fma(_t56, _t29, -(_t59 * _t31)), java.lang.Math.fma(_t27, _t21, java.lang.Math.fma(_t55, _t52, _t72)), 0.5f / (float) java.lang.Math.sqrt(_t84), java.lang.Math.fma(_t23, _t27, -_t76), Math.max(_t72, _t31), _t86, _t72, java.lang.Math.fma(_t55, _t51, _t30), 0.5f / (float) java.lang.Math.sqrt(_t86), java.lang.Math.fma(_t23, _t27, _t76), java.lang.Math.fma(_t55, _t51, -_t30), _t84);
    }

    /**
     * Private tail of {@code lookAlong_lh_degenerate}. Shared by 2 identical private paths of
     * {@code lookAlong}; reached only through it.
     */
    private FloatQuat lookAlong_lh_degenerate_s524747ee_tail2_mulAdd(float _t55, float _t53, float _t51, float _t30, float _t57, float _t31, float _t56, float _t29, float _t23, float _t27, float _t21, float _t52, float _t35) {
        float _t59 = _t55 * _t53;
        float _t72 = _t57 * _t31 - _t56 * _t30;
        float _t76 = _t59 * _t30 - _t57 * _t29;
        float _t84 = _t57 * _t31 + (_t55 * _t52 + (_t27 * _t21 + 1.0f) - _t56 * _t30);
        float _t86 = _t55 * _t52 + (_t56 * _t30 + _t35 - _t57 * _t31);
        return lookAlong_lh_degenerate_s524747ee_tail3_mulAdd(_t57, _t31, _t56, _t30, _t55, _t52, _t35, _t27 * _t21 + (_t56 * _t30 + (1.0f - _t55 * _t52) - _t57 * _t31), _t53, _t56 * _t29 - _t59 * _t31, _t27 * _t21 + (_t55 * _t52 + _t72), 0.5f / (float) java.lang.Math.sqrt(_t84), _t23 * _t27 - _t76, Math.max(_t72, _t31), _t86, _t72, _t55 * _t51 + _t30, 0.5f / (float) java.lang.Math.sqrt(_t86), _t23 * _t27 + _t76, _t55 * _t51 - _t30, _t84);
    }

    /**
     * Private tail of {@code lookAlong_lh_degenerate}. Shared by 2 identical private paths of
     * {@code lookAlong}; reached only through it.
     */
    private FloatQuat lookAlong_lh_degenerate_s524747ee_tail3_fma(float _t57, float _t31, float _t56, float _t30, float _t55, float _t52, float _t35, float _t87, float _t53, float _t75, float _t83, float _sp0, float _t80, float _t77, float _t86, float _t72, float _t60, float _sp3, float _t79, float _t62, float _t84) {
        float _t90 = java.lang.Math.fma(_t57, _t31, java.lang.Math.fma(-_t56, _t30, java.lang.Math.fma(_t55, -_t52, _t35)));
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t87);
        float _sp1 = 0.5f / (float) java.lang.Math.sqrt(_t90);
        float _t100 = java.lang.Math.fma(_t55, _t53, _t75);
        float _t101 = java.lang.Math.fma(-_t55, _t53, _t75);
        float _t134, _t135;
        if (_t83 > 0.0f) {
            _t134 = _sp0 * _t80;
            _t135 = _sp0 * _t101;
        } else {
            if (_t57 > _t77) {
                _t134 = 0.5f * (float) java.lang.Math.sqrt(_t86);
                _t135 = _sp3 * _t60;
            } else {
                if (_t72 > _t31) {
                    _t134 = _sp1 * _t100;
                    _t135 = _sp1 * _t79;
                } else {
                    _t134 = _sp2 * _t60;
                    _t135 = 0.5f * (float) java.lang.Math.sqrt(_t87);
                }
            }
        }
        return lookAlong_lh_s524747ee_tail3_fma(_t83, _sp0, _t62, _t57, _t77, _sp3, _t100, _t72, _t31, _t90, _sp2, _t79, _t84, _t80, _sp1, _t101, _t134, _t135);
    }

    /**
     * Private tail of {@code lookAlong_lh_degenerate}. Shared by 2 identical private paths of
     * {@code lookAlong}; reached only through it.
     */
    private FloatQuat lookAlong_lh_degenerate_s524747ee_tail3_mulAdd(float _t57, float _t31, float _t56, float _t30, float _t55, float _t52, float _t35, float _t87, float _t53, float _t75, float _t83, float _sp0, float _t80, float _t77, float _t86, float _t72, float _t60, float _sp3, float _t79, float _t62, float _t84) {
        float _t90 = _t57 * _t31 + (_t35 - _t55 * _t52 - _t56 * _t30);
        float _sp2 = 0.5f / (float) java.lang.Math.sqrt(_t87);
        float _sp1 = 0.5f / (float) java.lang.Math.sqrt(_t90);
        float _t100 = _t55 * _t53 + _t75;
        float _t101 = _t75 - _t55 * _t53;
        float _t134, _t135;
        if (_t83 > 0.0f) {
            _t134 = _sp0 * _t80;
            _t135 = _sp0 * _t101;
        } else {
            if (_t57 > _t77) {
                _t134 = 0.5f * (float) java.lang.Math.sqrt(_t86);
                _t135 = _sp3 * _t60;
            } else {
                if (_t72 > _t31) {
                    _t134 = _sp1 * _t100;
                    _t135 = _sp1 * _t79;
                } else {
                    _t134 = _sp2 * _t60;
                    _t135 = 0.5f * (float) java.lang.Math.sqrt(_t87);
                }
            }
        }
        return lookAlong_lh_s524747ee_tail3_mulAdd(_t83, _sp0, _t62, _t57, _t77, _sp3, _t100, _t72, _t31, _t90, _sp2, _t79, _t84, _t80, _sp1, _t101, _t134, _t135);
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private FloatQuat lookAlong_lh_degenerate_fma(float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t0 = unitScale(dirX, dirY, dirZ);
        float _t1 = unitScale(upX, upY, upZ);
        float _t8 = dirZ * _t0;
        float _t9 = dirX * _t0;
        float _t10 = dirY * _t0;
        float _t19 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        float _t21, _t22, _t23, _t24, _t25, _t26, _t27;
        if (_t19 == 0.0f) {
            _t21 = 1.0f;
            _t22 = 0.0f;
            _t23 = 0.0f;
            _t24 = 0.0f;
            _t25 = 1.0f;
            _t26 = 0.0f;
            _t27 = 1.0f;
        } else {
            _t21 = _t8;
            _t22 = _t9;
            _t23 = _t10;
            _t24 = upX * _t1 * 4.2949673E9f;
            _t25 = upY * _t1 * 4.2949673E9f;
            _t26 = upZ * _t1 * 4.2949673E9f;
            _t27 = 1.0f / (float) java.lang.Math.sqrt(_t19);
        }
        float _t30 = _t22 * _t27;
        return lookAlong_lh_degenerate_s524747ee_tail_fma(_t27 * _t21, _t27, _t21, _t24, _t25, _t22, _t23, _t26, _t19, java.lang.Math.abs(_t30), _t30, _t23 * _t27);
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private FloatQuat lookAlong_lh_degenerate_mulAdd(float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t0 = unitScale(dirX, dirY, dirZ);
        float _t1 = unitScale(upX, upY, upZ);
        float _t8 = dirZ * _t0;
        float _t9 = dirX * _t0;
        float _t10 = dirY * _t0;
        float _t19 = _t8 * _t8 + (_t9 * _t9 + _t10 * _t10);
        float _t21, _t22, _t23, _t24, _t25, _t26, _t27;
        if (_t19 == 0.0f) {
            _t21 = 1.0f;
            _t22 = 0.0f;
            _t23 = 0.0f;
            _t24 = 0.0f;
            _t25 = 1.0f;
            _t26 = 0.0f;
            _t27 = 1.0f;
        } else {
            _t21 = _t8;
            _t22 = _t9;
            _t23 = _t10;
            _t24 = upX * _t1 * 4.2949673E9f;
            _t25 = upY * _t1 * 4.2949673E9f;
            _t26 = upZ * _t1 * 4.2949673E9f;
            _t27 = 1.0f / (float) java.lang.Math.sqrt(_t19);
        }
        float _t30 = _t22 * _t27;
        return lookAlong_lh_degenerate_s524747ee_tail_mulAdd(_t27 * _t21, _t27, _t21, _t24, _t25, _t22, _t23, _t26, _t19, java.lang.Math.abs(_t30), _t30, _t23 * _t27);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private FloatQuat lookAlong_rh_fma(Float3 dir, Float3 up) {
        float dirX = dir.x();
        float dirY = dir.y();
        float dirZ = dir.z();
        float upX = up.x();
        float upY = up.y();
        float upZ = up.z();
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        float _sp0 = _t8 / _t7;
        if (!(_t7 > 1.1754944E-38f && _t7 < Float.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        float _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        float _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        float _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        float _t31 = java.lang.Math.fma(dirY, _t22, -(dirZ * _t23));
        float _t32 = java.lang.Math.fma(dirX, _t23, -(dirY * _t24));
        float _t33 = java.lang.Math.fma(dirZ, _t24, -dirX * _t22);
        float _t36 = java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33));
        if (!(_t36 > java.lang.Math.fma(java.lang.Math.fma(_t8, _t8, _t36), 2.910383E-11f, 1.1754944E-38f) && _t36 < Float.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_rh_sa6198d78_1_fma(dirX, dirY, dirZ, 1.0f / (float) java.lang.Math.sqrt(_t7), _t31, _t32, _t33, 1.0f / (float) java.lang.Math.sqrt(_t36), -dirZ);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private FloatQuat lookAlong_rh_mulAdd(Float3 dir, Float3 up) {
        float dirX = dir.x();
        float dirY = dir.y();
        float dirZ = dir.z();
        float upX = up.x();
        float upY = up.y();
        float upZ = up.z();
        float _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        float _sp0 = _t8 / _t7;
        if (!(_t7 > 1.1754944E-38f && _t7 < Float.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        float _t22 = upZ - dirZ * _sp0;
        float _t23 = upY - dirY * _sp0;
        float _t24 = upX - dirX * _sp0;
        float _t31 = dirY * _t22 - dirZ * _t23;
        float _t32 = dirX * _t23 - dirY * _t24;
        float _t33 = dirZ * _t24 - dirX * _t22;
        float _t36 = _t32 * _t32 + (_t31 * _t31 + _t33 * _t33);
        if (!(_t36 > (_t8 * _t8 + _t36) * 2.910383E-11f + 1.1754944E-38f && _t36 < Float.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_rh_sa6198d78_1_mulAdd(dirX, dirY, dirZ, 1.0f / (float) java.lang.Math.sqrt(_t7), _t31, _t32, _t33, 1.0f / (float) java.lang.Math.sqrt(_t36), -dirZ);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private FloatQuat lookAlong_rh_fma(float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        float _sp0 = _t8 / _t7;
        if (!(_t7 > 1.1754944E-38f && _t7 < Float.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        float _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        float _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        float _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        float _t31 = java.lang.Math.fma(dirY, _t22, -(dirZ * _t23));
        float _t32 = java.lang.Math.fma(dirX, _t23, -(dirY * _t24));
        float _t33 = java.lang.Math.fma(dirZ, _t24, -dirX * _t22);
        float _t36 = java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33));
        if (!(_t36 > java.lang.Math.fma(java.lang.Math.fma(_t8, _t8, _t36), 2.910383E-11f, 1.1754944E-38f) && _t36 < Float.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_rh_sa6198d78_1_fma(dirX, dirY, dirZ, 1.0f / (float) java.lang.Math.sqrt(_t7), _t31, _t32, _t33, 1.0f / (float) java.lang.Math.sqrt(_t36), -dirZ);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private FloatQuat lookAlong_rh_mulAdd(float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        float _sp0 = _t8 / _t7;
        if (!(_t7 > 1.1754944E-38f && _t7 < Float.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        float _t22 = upZ - dirZ * _sp0;
        float _t23 = upY - dirY * _sp0;
        float _t24 = upX - dirX * _sp0;
        float _t31 = dirY * _t22 - dirZ * _t23;
        float _t32 = dirX * _t23 - dirY * _t24;
        float _t33 = dirZ * _t24 - dirX * _t22;
        float _t36 = _t32 * _t32 + (_t31 * _t31 + _t33 * _t33);
        if (!(_t36 > (_t8 * _t8 + _t36) * 2.910383E-11f + 1.1754944E-38f && _t36 < Float.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_rh_sa6198d78_1_mulAdd(dirX, dirY, dirZ, 1.0f / (float) java.lang.Math.sqrt(_t7), _t31, _t32, _t33, 1.0f / (float) java.lang.Math.sqrt(_t36), -dirZ);
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private FloatQuat lookAlong_rh_sa6198d78_1_fma(float dirX, float dirY, float dirZ, float _t13, float _t31, float _t32, float _t33, float _t40, float _t0) {
        float _t14 = dirX * _t13;
        float _t15 = dirZ * _t13;
        float _t16 = dirY * _t13;
        float _t17 = java.lang.Math.fma(dirZ, _t13, 1.0f);
        float _t41 = _t32 * _t40;
        float _t42 = _t31 * _t40;
        float _t43 = _t33 * _t40;
        float _t58 = java.lang.Math.fma(_t16, _t42, -_t14 * _t43);
        float _t59 = java.lang.Math.fma(_t15, _t43, -_t16 * _t41);
        float _t71 = java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, _t17)));
        float _t72 = java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t0, _t13, 1.0f))));
        float _t74 = java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(-_t31, _t40, _t17)));
        return lookAlong_rh_sa6198d78_2_fma(_t13, _t31, _t40, _t0, _t15, _t42, java.lang.Math.fma(dirX, _t13, _t41), java.lang.Math.fma(_t32, _t40, -_t14), java.lang.Math.fma(_t14, _t41, -_t15 * _t42), java.lang.Math.fma(-dirY, _t13, _t58), -_t16 - _t58, java.lang.Math.fma(_t33, _t40, _t59), java.lang.Math.fma(-_t33, _t40, _t59), _t71, _t72, 0.5f / (float) java.lang.Math.sqrt(_t71), _t74, 0.5f / (float) java.lang.Math.sqrt(_t74), java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, java.lang.Math.fma(-_t31, _t40, 1.0f)))), 0.5f / (float) java.lang.Math.sqrt(_t72));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private FloatQuat lookAlong_rh_sa6198d78_1_mulAdd(float dirX, float dirY, float dirZ, float _t13, float _t31, float _t32, float _t33, float _t40, float _t0) {
        float _t14 = dirX * _t13;
        float _t15 = dirZ * _t13;
        float _t16 = dirY * _t13;
        float _t17 = dirZ * _t13 + 1.0f;
        float _t41 = _t32 * _t40;
        float _t42 = _t31 * _t40;
        float _t43 = _t33 * _t40;
        float _t58 = _t16 * _t42 - _t14 * _t43;
        float _t59 = _t15 * _t43 - _t16 * _t41;
        float _t71 = _t31 * _t40 + (_t15 * _t42 + _t17 - _t14 * _t41);
        float _t72 = _t14 * _t41 + (_t31 * _t40 + (_t0 * _t13 + 1.0f) - _t15 * _t42);
        float _t74 = _t14 * _t41 + (_t17 - _t31 * _t40 - _t15 * _t42);
        return lookAlong_rh_sa6198d78_2_mulAdd(_t13, _t31, _t40, _t0, _t15, _t42, dirX * _t13 + _t41, _t32 * _t40 - _t14, _t14 * _t41 - _t15 * _t42, _t58 - dirY * _t13, -_t16 - _t58, _t33 * _t40 + _t59, _t59 - _t33 * _t40, _t71, _t72, 0.5f / (float) java.lang.Math.sqrt(_t71), _t74, 0.5f / (float) java.lang.Math.sqrt(_t74), _t0 * _t13 + (_t15 * _t42 + (1.0f - _t31 * _t40) - _t14 * _t41), 0.5f / (float) java.lang.Math.sqrt(_t72));
    }

    /** Piece 3 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private FloatQuat lookAlong_rh_sa6198d78_2_fma(float _t13, float _t31, float _t40, float _t0, float _t15, float _t42, float _t45, float _t49, float _t57, float _t63, float _t65, float _t67, float _t68, float _t71, float _t72, float _sp2, float _t74, float _sp4, float _t78, float _sp1) {
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t78);
        float _t119, _t120, _t121, _t122;
        if (java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t31, _t40, _t57)) > 0.0f) {
            _t119 = _sp1 * _t45;
            _t120 = 0.5f * (float) java.lang.Math.sqrt(_t72);
            _t121 = _sp1 * _t65;
            _t122 = _sp1 * _t68;
        } else {
            if (_t42 > Math.max(_t57, -_t15)) {
                _t119 = _sp2 * _t67;
                _t120 = _sp2 * _t65;
                _t121 = 0.5f * (float) java.lang.Math.sqrt(_t71);
                _t122 = _sp2 * _t49;
            } else {
                if (_t57 > -_t15) {
                    _t119 = 0.5f * (float) java.lang.Math.sqrt(_t74);
                    _t120 = _sp4 * _t45;
                    _t121 = _sp4 * _t67;
                    _t122 = _sp4 * _t63;
                } else {
                    _t119 = _sp3 * _t63;
                    _t120 = _sp3 * _t68;
                    _t121 = _sp3 * _t49;
                    _t122 = 0.5f * (float) java.lang.Math.sqrt(_t78);
                }
            }
        }
        return lookAlong_rh_sa6198d78_3_fma(_t119, _t120, _t121, _t122, java.lang.Math.fma(this.x, _t120, this.w * _t121) + java.lang.Math.fma(this.y, _t122, -(this.z * _t119)), java.lang.Math.fma(this.y, _t120, this.z * _t121) + java.lang.Math.fma(this.w, _t119, -this.x * _t122), java.lang.Math.fma(this.x, _t119, this.w * _t122) + java.lang.Math.fma(this.z, _t120, -(this.y * _t121)));
    }

    /** Piece 3 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private FloatQuat lookAlong_rh_sa6198d78_2_mulAdd(float _t13, float _t31, float _t40, float _t0, float _t15, float _t42, float _t45, float _t49, float _t57, float _t63, float _t65, float _t67, float _t68, float _t71, float _t72, float _sp2, float _t74, float _sp4, float _t78, float _sp1) {
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t78);
        float _t119, _t120, _t121, _t122;
        if (_t0 * _t13 + (_t31 * _t40 + _t57) > 0.0f) {
            _t119 = _sp1 * _t45;
            _t120 = 0.5f * (float) java.lang.Math.sqrt(_t72);
            _t121 = _sp1 * _t65;
            _t122 = _sp1 * _t68;
        } else {
            if (_t42 > Math.max(_t57, -_t15)) {
                _t119 = _sp2 * _t67;
                _t120 = _sp2 * _t65;
                _t121 = 0.5f * (float) java.lang.Math.sqrt(_t71);
                _t122 = _sp2 * _t49;
            } else {
                if (_t57 > -_t15) {
                    _t119 = 0.5f * (float) java.lang.Math.sqrt(_t74);
                    _t120 = _sp4 * _t45;
                    _t121 = _sp4 * _t67;
                    _t122 = _sp4 * _t63;
                } else {
                    _t119 = _sp3 * _t63;
                    _t120 = _sp3 * _t68;
                    _t121 = _sp3 * _t49;
                    _t122 = 0.5f * (float) java.lang.Math.sqrt(_t78);
                }
            }
        }
        return lookAlong_rh_sa6198d78_3_mulAdd(_t119, _t120, _t121, _t122, this.x * _t120 + this.w * _t121 + (this.y * _t122 - this.z * _t119), this.y * _t120 + this.z * _t121 + (this.w * _t119 - this.x * _t122), this.x * _t119 + this.w * _t122 + (this.z * _t120 - this.y * _t121));
    }

    /**
     * Piece 4 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 3 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private FloatQuat lookAlong_rh_sa6198d78_3_fma(float _t119, float _t120, float _t121, float _t122, float _sfx0, float _sfx1, float _sfx2) {
        float _sfx3 = java.lang.Math.fma(this.w, _t120, -this.x * _t121) - java.lang.Math.fma(this.y, _t119, this.z * _t122);
        return new FloatQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /**
     * Piece 4 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 3 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private FloatQuat lookAlong_rh_sa6198d78_3_mulAdd(float _t119, float _t120, float _t121, float _t122, float _sfx0, float _sfx1, float _sfx2) {
        float _el3 = this.w * _t120 - this.x * _t121 - (this.y * _t119 + this.z * _t122);
        return new FloatQuat(_sfx0, _sfx1, _sfx2, _el3);
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private FloatQuat lookAlong_rh_degenerate_fma(float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t0 = unitScale(dirX, dirY, dirZ);
        float _t1 = unitScale(upX, upY, upZ);
        float _t8 = dirZ * _t0;
        float _t9 = dirX * _t0;
        float _t10 = dirY * _t0;
        float _t19 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        float _t21, _t22, _t23, _t24, _t25, _t26, _t27;
        if (_t19 == 0.0f) {
            _t21 = -1.0f;
            _t22 = 0.0f;
            _t23 = 0.0f;
            _t24 = 0.0f;
            _t25 = 1.0f;
            _t26 = 0.0f;
            _t27 = 1.0f;
        } else {
            _t21 = _t8;
            _t22 = _t9;
            _t23 = _t10;
            _t24 = upX * _t1 * 4.2949673E9f;
            _t25 = upY * _t1 * 4.2949673E9f;
            _t26 = upZ * _t1 * 4.2949673E9f;
            _t27 = 1.0f / (float) java.lang.Math.sqrt(_t19);
        }
        float _t30 = _t22 * _t27;
        float _t31 = _t21 * _t27;
        float _t32 = java.lang.Math.abs(_t30);
        float _t33 = java.lang.Math.abs(_t31);
        return lookAlong_rh_degenerate_sd3e64a41_1_fma(_t19, _t21, _t23, _t24, _t25, _t26, _t27, _t23 * _t27, _t30, _t31, _t32, _t33, java.lang.Math.fma(_t21, _t27, 1.0f), (float) ((double) _t22 * _t25 - (double) _t23 * _t24 + 0.0), (float) ((double) _t21 * _t24 - (double) _t22 * _t26 + 0.0), (float) ((double) _t23 * _t26 - (double) _t21 * _t25 + 0.0), _t32 > _t33 ? _t30 : -_t31);
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private FloatQuat lookAlong_rh_degenerate_mulAdd(float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t0 = unitScale(dirX, dirY, dirZ);
        float _t1 = unitScale(upX, upY, upZ);
        float _t8 = dirZ * _t0;
        float _t9 = dirX * _t0;
        float _t10 = dirY * _t0;
        float _t19 = _t8 * _t8 + (_t9 * _t9 + _t10 * _t10);
        float _t21, _t22, _t23, _t24, _t25, _t26, _t27;
        if (_t19 == 0.0f) {
            _t21 = -1.0f;
            _t22 = 0.0f;
            _t23 = 0.0f;
            _t24 = 0.0f;
            _t25 = 1.0f;
            _t26 = 0.0f;
            _t27 = 1.0f;
        } else {
            _t21 = _t8;
            _t22 = _t9;
            _t23 = _t10;
            _t24 = upX * _t1 * 4.2949673E9f;
            _t25 = upY * _t1 * 4.2949673E9f;
            _t26 = upZ * _t1 * 4.2949673E9f;
            _t27 = 1.0f / (float) java.lang.Math.sqrt(_t19);
        }
        float _t30 = _t22 * _t27;
        float _t31 = _t21 * _t27;
        float _t32 = java.lang.Math.abs(_t30);
        float _t33 = java.lang.Math.abs(_t31);
        return lookAlong_rh_degenerate_sd3e64a41_1_mulAdd(_t19, _t21, _t23, _t24, _t25, _t26, _t27, _t23 * _t27, _t30, _t31, _t32, _t33, _t21 * _t27 + 1.0f, (float) ((double) _t22 * _t25 - (double) _t23 * _t24 + 0.0), (float) ((double) _t21 * _t24 - (double) _t22 * _t26 + 0.0), (float) ((double) _t23 * _t26 - (double) _t21 * _t25 + 0.0), _t32 > _t33 ? _t30 : -_t31);
    }

    /** Piece 2 of {@code lookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private FloatQuat lookAlong_rh_degenerate_sd3e64a41_1_fma(float _t19, float _t21, float _t23, float _t24, float _t25, float _t26, float _t27, float _t29, float _t30, float _t31, float _t32, float _t33, float _t34, float _t36, float _t37, float _t38, float _t46) {
        float _t49 = java.lang.Math.fma(_t36, _t36, java.lang.Math.fma(_t37, _t37, _t38 * _t38));
        float _t51, _t52, _t53, _t55;
        if (_t49 <= _t19 * java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t24, _t24, _t25 * _t25)) * 1.4551915E-11f) {
            if (_t32 > _t33) {
                _t51 = 0.0f;
                _t52 = -_t29;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t29, _t29, _t46 * _t46));
            } else {
                _t51 = _t29;
                _t52 = 0.0f;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t29, _t29, _t46 * _t46));
            }
        } else {
            _t51 = _t36;
            _t52 = _t38;
            _t53 = _t37;
            _t55 = 1.0f / (float) java.lang.Math.sqrt(_t49);
        }
        float _t56 = _t55 * _t51;
        float _t57 = _t55 * _t52;
        float _t59 = _t55 * _t53;
        float _t76 = java.lang.Math.fma(_t57, _t29, _t59 * -_t30);
        return lookAlong_rh_degenerate_sd3e64a41_2_fma(_t21, _t27, _t30, _t31, _t34, _t52, _t53, _t55, _t56, _t57, java.lang.Math.fma(_t55, _t51, _t30), java.lang.Math.fma(_t55, _t51, -_t30), java.lang.Math.fma(_t56, _t30, _t57 * -_t31), java.lang.Math.fma(_t59, _t31, _t56 * -_t29), java.lang.Math.fma(_t23, -_t27, _t76), -_t29 - _t76, java.lang.Math.fma(_t55, _t52, java.lang.Math.fma(-_t56, _t30, java.lang.Math.fma(_t57, _t31, _t34))));
    }

    /** Piece 2 of {@code lookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private FloatQuat lookAlong_rh_degenerate_sd3e64a41_1_mulAdd(float _t19, float _t21, float _t23, float _t24, float _t25, float _t26, float _t27, float _t29, float _t30, float _t31, float _t32, float _t33, float _t34, float _t36, float _t37, float _t38, float _t46) {
        float _t49 = _t36 * _t36 + (_t37 * _t37 + _t38 * _t38);
        float _t51, _t52, _t53, _t55;
        if (_t49 <= _t19 * (_t26 * _t26 + (_t24 * _t24 + _t25 * _t25)) * 1.4551915E-11f) {
            if (_t32 > _t33) {
                _t51 = 0.0f;
                _t52 = -_t29;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(_t29 * _t29 + _t46 * _t46);
            } else {
                _t51 = _t29;
                _t52 = 0.0f;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(_t29 * _t29 + _t46 * _t46);
            }
        } else {
            _t51 = _t36;
            _t52 = _t38;
            _t53 = _t37;
            _t55 = 1.0f / (float) java.lang.Math.sqrt(_t49);
        }
        float _t56 = _t55 * _t51;
        float _t57 = _t55 * _t52;
        float _t59 = _t55 * _t53;
        float _t76 = _t57 * _t29 - _t59 * _t30;
        return lookAlong_rh_degenerate_sd3e64a41_2_mulAdd(_t21, _t27, _t30, _t31, _t34, _t52, _t53, _t55, _t56, _t57, _t55 * _t51 + _t30, _t55 * _t51 - _t30, _t56 * _t30 - _t57 * _t31, _t59 * _t31 - _t56 * _t29, _t76 - _t23 * _t27, -_t29 - _t76, _t55 * _t52 + (_t57 * _t31 + _t34 - _t56 * _t30));
    }

    /**
     * Piece 3 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private FloatQuat lookAlong_rh_degenerate_sd3e64a41_2_fma(float _t21, float _t27, float _t30, float _t31, float _t34, float _t52, float _t53, float _t55, float _t56, float _t57, float _t60, float _t62, float _t72, float _t75, float _t79, float _t80, float _t84) {
        float _t85 = java.lang.Math.fma(_t56, _t30, java.lang.Math.fma(_t57, -_t31, java.lang.Math.fma(_t55, _t52, java.lang.Math.fma(-_t21, _t27, 1.0f))));
        float _t87 = java.lang.Math.fma(_t56, _t30, java.lang.Math.fma(_t57, -_t31, java.lang.Math.fma(_t55, -_t52, _t34)));
        float _t91 = java.lang.Math.fma(-_t21, _t27, java.lang.Math.fma(-_t56, _t30, java.lang.Math.fma(_t57, _t31, java.lang.Math.fma(_t55, -_t52, 1.0f))));
        return lookAlong_rh_degenerate_sd3e64a41_3_fma(_t21, _t27, _t31, _t52, _t55, _t57, _t60, _t62, _t72, _t79, _t80, _t84, _t85, 0.5f / (float) java.lang.Math.sqrt(_t84), _t87, 0.5f / (float) java.lang.Math.sqrt(_t87), _t91, 0.5f / (float) java.lang.Math.sqrt(_t85), 0.5f / (float) java.lang.Math.sqrt(_t91), java.lang.Math.fma(_t55, _t53, _t75), java.lang.Math.fma(-_t55, _t53, _t75));
    }

    /**
     * Piece 3 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private FloatQuat lookAlong_rh_degenerate_sd3e64a41_2_mulAdd(float _t21, float _t27, float _t30, float _t31, float _t34, float _t52, float _t53, float _t55, float _t56, float _t57, float _t60, float _t62, float _t72, float _t75, float _t79, float _t80, float _t84) {
        float _t85 = _t56 * _t30 + (_t55 * _t52 + (1.0f - _t21 * _t27) - _t57 * _t31);
        float _t87 = _t56 * _t30 + (_t34 - _t55 * _t52 - _t57 * _t31);
        float _t91 = _t57 * _t31 + (1.0f - _t55 * _t52) - _t56 * _t30 - _t21 * _t27;
        return lookAlong_rh_degenerate_sd3e64a41_3_mulAdd(_t21, _t27, _t31, _t52, _t55, _t57, _t60, _t62, _t72, _t79, _t80, _t84, _t85, 0.5f / (float) java.lang.Math.sqrt(_t84), _t87, 0.5f / (float) java.lang.Math.sqrt(_t87), _t91, 0.5f / (float) java.lang.Math.sqrt(_t85), 0.5f / (float) java.lang.Math.sqrt(_t91), _t55 * _t53 + _t75, _t75 - _t55 * _t53);
    }

    /**
     * Piece 4 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private FloatQuat lookAlong_rh_degenerate_sd3e64a41_3_fma(float _t21, float _t27, float _t31, float _t52, float _t55, float _t57, float _t60, float _t62, float _t72, float _t79, float _t80, float _t84, float _t85, float _sp1, float _t87, float _sp3, float _t91, float _sp0, float _sp2, float _t100, float _t101) {
        float _t134, _t135, _t136, _t137;
        if (java.lang.Math.fma(_t21, -_t27, java.lang.Math.fma(_t55, _t52, _t72)) > 0.0f) {
            _t134 = _sp0 * _t60;
            _t135 = 0.5f * (float) java.lang.Math.sqrt(_t85);
            _t136 = _sp0 * _t80;
            _t137 = _sp0 * _t101;
        } else {
            if (_t57 > Math.max(_t72, -_t31)) {
                _t134 = _sp1 * _t100;
                _t135 = _sp1 * _t80;
                _t136 = 0.5f * (float) java.lang.Math.sqrt(_t84);
                _t137 = _sp1 * _t62;
            } else {
                if (_t72 > -_t31) {
                    _t134 = 0.5f * (float) java.lang.Math.sqrt(_t87);
                    _t135 = _sp3 * _t60;
                    _t136 = _sp3 * _t100;
                    _t137 = _sp3 * _t79;
                } else {
                    _t134 = _sp2 * _t79;
                    _t135 = _sp2 * _t101;
                    _t136 = _sp2 * _t62;
                    _t137 = 0.5f * (float) java.lang.Math.sqrt(_t91);
                }
            }
        }
        return lookAlong_rh_sa6198d78_3_fma(_t134, _t135, _t136, _t137, java.lang.Math.fma(this.x, _t135, this.w * _t136) + java.lang.Math.fma(this.y, _t137, -(this.z * _t134)), java.lang.Math.fma(this.y, _t135, this.z * _t136) + java.lang.Math.fma(this.w, _t134, -this.x * _t137), java.lang.Math.fma(this.x, _t134, this.w * _t137) + java.lang.Math.fma(this.z, _t135, -(this.y * _t136)));
    }

    /**
     * Piece 4 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private FloatQuat lookAlong_rh_degenerate_sd3e64a41_3_mulAdd(float _t21, float _t27, float _t31, float _t52, float _t55, float _t57, float _t60, float _t62, float _t72, float _t79, float _t80, float _t84, float _t85, float _sp1, float _t87, float _sp3, float _t91, float _sp0, float _sp2, float _t100, float _t101) {
        float _t134, _t135, _t136, _t137;
        if (_t55 * _t52 + _t72 - _t21 * _t27 > 0.0f) {
            _t134 = _sp0 * _t60;
            _t135 = 0.5f * (float) java.lang.Math.sqrt(_t85);
            _t136 = _sp0 * _t80;
            _t137 = _sp0 * _t101;
        } else {
            if (_t57 > Math.max(_t72, -_t31)) {
                _t134 = _sp1 * _t100;
                _t135 = _sp1 * _t80;
                _t136 = 0.5f * (float) java.lang.Math.sqrt(_t84);
                _t137 = _sp1 * _t62;
            } else {
                if (_t72 > -_t31) {
                    _t134 = 0.5f * (float) java.lang.Math.sqrt(_t87);
                    _t135 = _sp3 * _t60;
                    _t136 = _sp3 * _t100;
                    _t137 = _sp3 * _t79;
                } else {
                    _t134 = _sp2 * _t79;
                    _t135 = _sp2 * _t101;
                    _t136 = _sp2 * _t62;
                    _t137 = 0.5f * (float) java.lang.Math.sqrt(_t91);
                }
            }
        }
        return lookAlong_rh_sa6198d78_3_mulAdd(_t134, _t135, _t136, _t137, this.x * _t135 + this.w * _t136 + (this.y * _t137 - this.z * _t134), this.y * _t135 + this.z * _t136 + (this.w * _t134 - this.x * _t137), this.x * _t134 + this.w * _t137 + (this.z * _t135 - this.y * _t136));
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
     * @return the resulting quaternion
     */
    public FloatQuat lookAlong(Float3 dir, Float3 up, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_lh_fma(dir, up) : lookAlong_lh_mulAdd(dir, up); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dir, up) : lookAlong_rh_mulAdd(dir, up); }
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
     * @return the resulting quaternion
     */
    public FloatQuat lookAlong(float dirX, float dirY, float dirZ, float upX, float upY, float upZ, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_lh_fma(dirX, dirY, dirZ, upX, upY, upZ) : lookAlong_lh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ) : lookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ); }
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
     * Uses {@link Handedness#RIGHT_HANDED} for {@code handedness}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dir the direction to look along, i.e. the direction mapped to {@code -z}
     *        (right-handed) or {@code +z} (left-handed)
     * @param up the direction of "up"
     * @return the resulting quaternion
     */
    public FloatQuat lookAlong(Float3 dir, Float3 up) { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dir, up) : lookAlong_rh_mulAdd(dir, up); }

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
     * @return the resulting quaternion
     */
    public FloatQuat lookAlong(float dirX, float dirY, float dirZ, float upX, float upY, float upZ) { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ) : lookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ); }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private FloatQuat lookAlong_lh_fma(Float3 dir, Float3 up, float epsilon) {
        return lookAlong_lh_fma(dir.x(), dir.y(), dir.z(), up.x(), up.y(), up.z(), epsilon);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private FloatQuat lookAlong_lh_mulAdd(Float3 dir, Float3 up, float epsilon) {
        float dirX = dir.x();
        float dirY = dir.y();
        float dirZ = dir.z();
        float upX = up.x();
        float upY = up.y();
        float upZ = up.z();
        float _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        float _sp0 = _t7 / _t6;
        if (!(_t6 > 1.1754944E-38f && _t6 < Float.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float _t12 = 1.0f / (float) java.lang.Math.sqrt(_t6);
        float _t21 = upY - dirY * _sp0;
        float _t22 = upZ - dirZ * _sp0;
        float _t23 = upX - dirX * _sp0;
        float _t30 = dirZ * _t21 - dirY * _t22;
        float _t31 = dirY * _t23 - dirX * _t21;
        float _t32 = dirX * _t22 - dirZ * _t23;
        float _t35 = _t31 * _t31 + (_t32 * _t32 + _t30 * _t30);
        if (!(_t35 > (epsilon + 1.4551915E-11f) * (_t7 * _t7 + _t35) + 1.1754944E-38f)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_lh_s524747ee_tail_mulAdd(dirX, _t12, dirY, _t30, 1.0f / (float) java.lang.Math.sqrt(_t35), _t31, _t32, dirZ * _t12, dirZ, -dirZ);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private FloatQuat lookAlong_lh_fma(float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        float _sp0 = _t7 / _t6;
        if (!(_t6 > 1.1754944E-38f && _t6 < Float.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float _t12 = 1.0f / (float) java.lang.Math.sqrt(_t6);
        float _t21 = java.lang.Math.fma(-dirY, _sp0, upY);
        float _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        float _t23 = java.lang.Math.fma(-dirX, _sp0, upX);
        float _t30 = java.lang.Math.fma(dirZ, _t21, -dirY * _t22);
        float _t31 = java.lang.Math.fma(dirY, _t23, -(dirX * _t21));
        float _t32 = java.lang.Math.fma(dirX, _t22, -(dirZ * _t23));
        float _t35 = java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30));
        if (!(_t35 > java.lang.Math.fma(epsilon + 1.4551915E-11f, java.lang.Math.fma(_t7, _t7, _t35), 1.1754944E-38f))) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_lh_s524747ee_tail_fma(dirX, _t12, dirY, _t30, 1.0f / (float) java.lang.Math.sqrt(_t35), _t31, _t32, dirZ * _t12, dirZ, -dirZ);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private FloatQuat lookAlong_lh_mulAdd(float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        float _sp0 = _t7 / _t6;
        if (!(_t6 > 1.1754944E-38f && _t6 < Float.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float _t12 = 1.0f / (float) java.lang.Math.sqrt(_t6);
        float _t21 = upY - dirY * _sp0;
        float _t22 = upZ - dirZ * _sp0;
        float _t23 = upX - dirX * _sp0;
        float _t30 = dirZ * _t21 - dirY * _t22;
        float _t31 = dirY * _t23 - dirX * _t21;
        float _t32 = dirX * _t22 - dirZ * _t23;
        float _t35 = _t31 * _t31 + (_t32 * _t32 + _t30 * _t30);
        if (!(_t35 > (epsilon + 1.4551915E-11f) * (_t7 * _t7 + _t35) + 1.1754944E-38f)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_lh_s524747ee_tail_mulAdd(dirX, _t12, dirY, _t30, 1.0f / (float) java.lang.Math.sqrt(_t35), _t31, _t32, dirZ * _t12, dirZ, -dirZ);
    }

    /** Private tail of {@code lookAlong_lh_degenerate}; reached only through it. */
    private FloatQuat lookAlong_lh_degenerate_s4334b04_tail_fma(float _t31, float _t27, float _t21, float _t24, float _t25, float _t22, float _t23, float _t26, float epsilon, float _t19, float _t32, float _t30, float _t29) {
        float _t33 = java.lang.Math.abs(_t31);
        float _t36 = (float) ((double) _t24 * _t23 - (double) _t25 * _t22 + 0.0);
        float _t37 = (float) ((double) _t26 * _t22 - (double) _t24 * _t21 + 0.0);
        float _t38 = (float) ((double) _t25 * _t21 - (double) _t26 * _t23 + 0.0);
        float _t46 = _t32 > _t33 ? _t30 : -_t31;
        float _t49 = java.lang.Math.fma(_t36, _t36, java.lang.Math.fma(_t37, _t37, _t38 * _t38));
        float _t51, _t52, _t53, _t55;
        if (_t49 <= epsilon * _t19 * java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t24, _t24, _t25 * _t25))) {
            if (_t32 > _t33) {
                _t51 = 0.0f;
                _t52 = -_t29;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t29, _t29, _t46 * _t46));
            } else {
                _t51 = _t29;
                _t52 = 0.0f;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t29, _t29, _t46 * _t46));
            }
        } else {
            _t51 = _t36;
            _t52 = _t38;
            _t53 = _t37;
            _t55 = 1.0f / (float) java.lang.Math.sqrt(_t49);
        }
        return lookAlong_lh_degenerate_s524747ee_tail2_fma(_t55, _t53, _t51, _t30, _t55 * _t52, _t31, _t55 * _t51, _t29, _t23, _t27, _t21, _t52, java.lang.Math.fma(-_t27, _t21, 1.0f));
    }

    /** Private tail of {@code lookAlong_lh_degenerate}; reached only through it. */
    private FloatQuat lookAlong_lh_degenerate_s4334b04_tail_mulAdd(float _t31, float _t27, float _t21, float _t24, float _t25, float _t22, float _t23, float _t26, float epsilon, float _t19, float _t32, float _t30, float _t29) {
        float _t33 = java.lang.Math.abs(_t31);
        float _t36 = (float) ((double) _t24 * _t23 - (double) _t25 * _t22 + 0.0);
        float _t37 = (float) ((double) _t26 * _t22 - (double) _t24 * _t21 + 0.0);
        float _t38 = (float) ((double) _t25 * _t21 - (double) _t26 * _t23 + 0.0);
        float _t46 = _t32 > _t33 ? _t30 : -_t31;
        float _t49 = _t36 * _t36 + (_t37 * _t37 + _t38 * _t38);
        float _t51, _t52, _t53, _t55;
        if (_t49 <= epsilon * _t19 * (_t26 * _t26 + (_t24 * _t24 + _t25 * _t25))) {
            if (_t32 > _t33) {
                _t51 = 0.0f;
                _t52 = -_t29;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(_t29 * _t29 + _t46 * _t46);
            } else {
                _t51 = _t29;
                _t52 = 0.0f;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(_t29 * _t29 + _t46 * _t46);
            }
        } else {
            _t51 = _t36;
            _t52 = _t38;
            _t53 = _t37;
            _t55 = 1.0f / (float) java.lang.Math.sqrt(_t49);
        }
        return lookAlong_lh_degenerate_s524747ee_tail2_mulAdd(_t55, _t53, _t51, _t30, _t55 * _t52, _t31, _t55 * _t51, _t29, _t23, _t27, _t21, _t52, 1.0f - _t27 * _t21);
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private FloatQuat lookAlong_lh_degenerate_fma(float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t0 = unitScale(dirX, dirY, dirZ);
        float _t1 = unitScale(upX, upY, upZ);
        float _t8 = dirZ * _t0;
        float _t9 = dirX * _t0;
        float _t10 = dirY * _t0;
        float _t19 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        float _t21, _t22, _t23, _t24, _t25, _t26, _t27;
        if (_t19 == 0.0f) {
            _t21 = 1.0f;
            _t22 = 0.0f;
            _t23 = 0.0f;
            _t24 = 0.0f;
            _t25 = 1.0f;
            _t26 = 0.0f;
            _t27 = 1.0f;
        } else {
            _t21 = _t8;
            _t22 = _t9;
            _t23 = _t10;
            _t24 = upX * _t1 * 4.2949673E9f;
            _t25 = upY * _t1 * 4.2949673E9f;
            _t26 = upZ * _t1 * 4.2949673E9f;
            _t27 = 1.0f / (float) java.lang.Math.sqrt(_t19);
        }
        float _t30 = _t22 * _t27;
        return lookAlong_lh_degenerate_s4334b04_tail_fma(_t27 * _t21, _t27, _t21, _t24, _t25, _t22, _t23, _t26, epsilon, _t19, java.lang.Math.abs(_t30), _t30, _t23 * _t27);
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private FloatQuat lookAlong_lh_degenerate_mulAdd(float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t0 = unitScale(dirX, dirY, dirZ);
        float _t1 = unitScale(upX, upY, upZ);
        float _t8 = dirZ * _t0;
        float _t9 = dirX * _t0;
        float _t10 = dirY * _t0;
        float _t19 = _t8 * _t8 + (_t9 * _t9 + _t10 * _t10);
        float _t21, _t22, _t23, _t24, _t25, _t26, _t27;
        if (_t19 == 0.0f) {
            _t21 = 1.0f;
            _t22 = 0.0f;
            _t23 = 0.0f;
            _t24 = 0.0f;
            _t25 = 1.0f;
            _t26 = 0.0f;
            _t27 = 1.0f;
        } else {
            _t21 = _t8;
            _t22 = _t9;
            _t23 = _t10;
            _t24 = upX * _t1 * 4.2949673E9f;
            _t25 = upY * _t1 * 4.2949673E9f;
            _t26 = upZ * _t1 * 4.2949673E9f;
            _t27 = 1.0f / (float) java.lang.Math.sqrt(_t19);
        }
        float _t30 = _t22 * _t27;
        return lookAlong_lh_degenerate_s4334b04_tail_mulAdd(_t27 * _t21, _t27, _t21, _t24, _t25, _t22, _t23, _t26, epsilon, _t19, java.lang.Math.abs(_t30), _t30, _t23 * _t27);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private FloatQuat lookAlong_rh_fma(Float3 dir, Float3 up, float epsilon) {
        float dirX = dir.x();
        float dirY = dir.y();
        float dirZ = dir.z();
        float upX = up.x();
        float upY = up.y();
        float upZ = up.z();
        float[] _bundle0 = lookAlong_rh_sa76f63ac_1_fma(dirX, dirY, dirZ, upX, upY, upZ);
        if (!(_bundle0[0] > 1.1754944E-38f && _bundle0[0] < Float.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float[] _bundle1 = lookAlong_rh_sa76f63ac_2_fma(dirX, dirY, dirZ, upX, upY, upZ, _bundle0[2]);
        if (!(_bundle1[3] > java.lang.Math.fma(epsilon + 1.4551915E-11f, java.lang.Math.fma(_bundle0[1], _bundle0[1], _bundle1[3]), 1.1754944E-38f))) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float _t13 = 1.0f / (float) java.lang.Math.sqrt(_bundle0[0]);
        float _t40 = 1.0f / (float) java.lang.Math.sqrt(_bundle1[3]);
        float _t14 = dirX * _t13;
        float _t41 = _bundle1[1] * _t40;
        return lookAlong_rh_sa76f63ac_4_fma(dirY, _bundle1, _t13, _t40, -dirZ, _t14, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0f), _t41, _bundle1[0] * _t40, _bundle1[2] * _t40, java.lang.Math.fma(dirX, _t13, _t41), java.lang.Math.fma(_bundle1[1], _t40, -_t14));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private FloatQuat lookAlong_rh_mulAdd(Float3 dir, Float3 up, float epsilon) {
        float dirX = dir.x();
        float dirY = dir.y();
        float dirZ = dir.z();
        float upX = up.x();
        float upY = up.y();
        float upZ = up.z();
        float[] _bundle0 = lookAlong_rh_sa76f63ac_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        if (!(_bundle0[0] > 1.1754944E-38f && _bundle0[0] < Float.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float[] _bundle1 = lookAlong_rh_sa76f63ac_2_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, _bundle0[2]);
        if (!(_bundle1[3] > (epsilon + 1.4551915E-11f) * (_bundle0[1] * _bundle0[1] + _bundle1[3]) + 1.1754944E-38f)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float _t13 = 1.0f / (float) java.lang.Math.sqrt(_bundle0[0]);
        float _t40 = 1.0f / (float) java.lang.Math.sqrt(_bundle1[3]);
        float _t14 = dirX * _t13;
        float _t41 = _bundle1[1] * _t40;
        return lookAlong_rh_sa76f63ac_4_mulAdd(dirY, _bundle1, _t13, _t40, -dirZ, _t14, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0f, _t41, _bundle1[0] * _t40, _bundle1[2] * _t40, dirX * _t13 + _t41, _bundle1[1] * _t40 - _t14);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private FloatQuat lookAlong_rh_fma(float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float[] _bundle0 = lookAlong_rh_sa76f63ac_1_fma(dirX, dirY, dirZ, upX, upY, upZ);
        if (!(_bundle0[0] > 1.1754944E-38f && _bundle0[0] < Float.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float[] _bundle1 = lookAlong_rh_sa76f63ac_2_fma(dirX, dirY, dirZ, upX, upY, upZ, _bundle0[2]);
        if (!(_bundle1[3] > java.lang.Math.fma(epsilon + 1.4551915E-11f, java.lang.Math.fma(_bundle0[1], _bundle0[1], _bundle1[3]), 1.1754944E-38f))) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float _t13 = 1.0f / (float) java.lang.Math.sqrt(_bundle0[0]);
        float _t40 = 1.0f / (float) java.lang.Math.sqrt(_bundle1[3]);
        float _t14 = dirX * _t13;
        float _t41 = _bundle1[1] * _t40;
        return lookAlong_rh_sa76f63ac_4_fma(dirY, _bundle1, _t13, _t40, -dirZ, _t14, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0f), _t41, _bundle1[0] * _t40, _bundle1[2] * _t40, java.lang.Math.fma(dirX, _t13, _t41), java.lang.Math.fma(_bundle1[1], _t40, -_t14));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private FloatQuat lookAlong_rh_mulAdd(float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float[] _bundle0 = lookAlong_rh_sa76f63ac_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        if (!(_bundle0[0] > 1.1754944E-38f && _bundle0[0] < Float.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float[] _bundle1 = lookAlong_rh_sa76f63ac_2_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, _bundle0[2]);
        if (!(_bundle1[3] > (epsilon + 1.4551915E-11f) * (_bundle0[1] * _bundle0[1] + _bundle1[3]) + 1.1754944E-38f)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float _t13 = 1.0f / (float) java.lang.Math.sqrt(_bundle0[0]);
        float _t40 = 1.0f / (float) java.lang.Math.sqrt(_bundle1[3]);
        float _t14 = dirX * _t13;
        float _t41 = _bundle1[1] * _t40;
        return lookAlong_rh_sa76f63ac_4_mulAdd(dirY, _bundle1, _t13, _t40, -dirZ, _t14, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0f, _t41, _bundle1[0] * _t40, _bundle1[2] * _t40, dirX * _t13 + _t41, _bundle1[1] * _t40 - _t14);
    }

    /** Part 1 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private float[] lookAlong_rh_sa76f63ac_1_fma(float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        return new float[] {_t7, _t8, _t8 / _t7};
    }

    /** Part 1 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private float[] lookAlong_rh_sa76f63ac_1_mulAdd(float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        return new float[] {_t7, _t8, _t8 / _t7};
    }

    /** Part 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private float[] lookAlong_rh_sa76f63ac_2_fma(float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float _sp0) {
        float _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        float _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        float _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        float _t31 = java.lang.Math.fma(dirY, _t22, -(dirZ * _t23));
        float _t32 = java.lang.Math.fma(dirX, _t23, -(dirY * _t24));
        float _t33 = java.lang.Math.fma(dirZ, _t24, -dirX * _t22);
        return new float[] {_t31, _t32, _t33, java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33))};
    }

    /** Part 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private float[] lookAlong_rh_sa76f63ac_2_mulAdd(float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float _sp0) {
        float _t22 = upZ - dirZ * _sp0;
        float _t23 = upY - dirY * _sp0;
        float _t24 = upX - dirX * _sp0;
        float _t31 = dirY * _t22 - dirZ * _t23;
        float _t32 = dirX * _t23 - dirY * _t24;
        float _t33 = dirZ * _t24 - dirX * _t22;
        return new float[] {_t31, _t32, _t33, _t32 * _t32 + (_t31 * _t31 + _t33 * _t33)};
    }

    /** Part 3 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private FloatQuat lookAlong_rh_sa76f63ac_3_fma(float _t120, float _t121, float _t122, float _t119) {
        float _sfx0 = java.lang.Math.fma(this.x, _t120, this.w * _t121) + java.lang.Math.fma(this.y, _t122, -(this.z * _t119));
        float _sfx1 = java.lang.Math.fma(this.y, _t120, this.z * _t121) + java.lang.Math.fma(this.w, _t119, -this.x * _t122);
        float _sfx2 = java.lang.Math.fma(this.x, _t119, this.w * _t122) + java.lang.Math.fma(this.z, _t120, -(this.y * _t121));
        float _sfx3 = java.lang.Math.fma(this.w, _t120, -this.x * _t121) - java.lang.Math.fma(this.y, _t119, this.z * _t122);
        return new FloatQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /** Part 3 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private FloatQuat lookAlong_rh_sa76f63ac_3_mulAdd(float _t120, float _t121, float _t122, float _t119) {
        float _el0 = this.x * _t120 + this.w * _t121 + (this.y * _t122 - this.z * _t119);
        float _el1 = this.y * _t120 + this.z * _t121 + (this.w * _t119 - this.x * _t122);
        float _el2 = this.x * _t119 + this.w * _t122 + (this.z * _t120 - this.y * _t121);
        float _el3 = this.w * _t120 - this.x * _t121 - (this.y * _t119 + this.z * _t122);
        return new FloatQuat(_el0, _el1, _el2, _el3);
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private FloatQuat lookAlong_rh_sa76f63ac_4_fma(float dirY, float[] _bundle1, float _t13, float _t40, float _t0, float _t14, float _t15, float _t16, float _t17, float _t41, float _t42, float _t43, float _t45, float _t49) {
        float _t58 = java.lang.Math.fma(_t16, _t42, -_t14 * _t43);
        float _t59 = java.lang.Math.fma(_t15, _t43, -_t16 * _t41);
        float _t71 = java.lang.Math.fma(_bundle1[0], _t40, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, _t17)));
        float _t72 = java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(_bundle1[0], _t40, java.lang.Math.fma(_t0, _t13, 1.0f))));
        float _t74 = java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(-_bundle1[0], _t40, _t17)));
        float _t78 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, java.lang.Math.fma(-_bundle1[0], _t40, 1.0f))));
        return lookAlong_rh_sa76f63ac_5_fma(_bundle1, _t13, _t40, _t0, _t15, _t42, _t45, _t49, java.lang.Math.fma(_t14, _t41, -_t15 * _t42), java.lang.Math.fma(-dirY, _t13, _t58), -_t16 - _t58, java.lang.Math.fma(_bundle1[2], _t40, _t59), java.lang.Math.fma(-_bundle1[2], _t40, _t59), _t71, _t72, 0.5f / (float) java.lang.Math.sqrt(_t71), _t74, 0.5f / (float) java.lang.Math.sqrt(_t74), _t78, 0.5f / (float) java.lang.Math.sqrt(_t72), 0.5f / (float) java.lang.Math.sqrt(_t78));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private FloatQuat lookAlong_rh_sa76f63ac_4_mulAdd(float dirY, float[] _bundle1, float _t13, float _t40, float _t0, float _t14, float _t15, float _t16, float _t17, float _t41, float _t42, float _t43, float _t45, float _t49) {
        float _t58 = _t16 * _t42 - _t14 * _t43;
        float _t59 = _t15 * _t43 - _t16 * _t41;
        float _t71 = _bundle1[0] * _t40 + (_t15 * _t42 + _t17 - _t14 * _t41);
        float _t72 = _t14 * _t41 + (_bundle1[0] * _t40 + (_t0 * _t13 + 1.0f) - _t15 * _t42);
        float _t74 = _t14 * _t41 + (_t17 - _bundle1[0] * _t40 - _t15 * _t42);
        float _t78 = _t0 * _t13 + (_t15 * _t42 + (1.0f - _bundle1[0] * _t40) - _t14 * _t41);
        return lookAlong_rh_sa76f63ac_5_mulAdd(_bundle1, _t13, _t40, _t0, _t15, _t42, _t45, _t49, _t14 * _t41 - _t15 * _t42, _t58 - dirY * _t13, -_t16 - _t58, _bundle1[2] * _t40 + _t59, _t59 - _bundle1[2] * _t40, _t71, _t72, 0.5f / (float) java.lang.Math.sqrt(_t71), _t74, 0.5f / (float) java.lang.Math.sqrt(_t74), _t78, 0.5f / (float) java.lang.Math.sqrt(_t72), 0.5f / (float) java.lang.Math.sqrt(_t78));
    }

    /** Piece 3 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private FloatQuat lookAlong_rh_sa76f63ac_5_fma(float[] _bundle1, float _t13, float _t40, float _t0, float _t15, float _t42, float _t45, float _t49, float _t57, float _t63, float _t65, float _t67, float _t68, float _t71, float _t72, float _sp2, float _t74, float _sp4, float _t78, float _sp1, float _sp3) {
        float _t119, _t120, _t121, _t122;
        if (java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_bundle1[0], _t40, _t57)) > 0.0f) {
            _t119 = _sp1 * _t45;
            _t120 = 0.5f * (float) java.lang.Math.sqrt(_t72);
            _t121 = _sp1 * _t65;
            _t122 = _sp1 * _t68;
        } else {
            if (_t42 > Math.max(_t57, -_t15)) {
                _t119 = _sp2 * _t67;
                _t120 = _sp2 * _t65;
                _t121 = 0.5f * (float) java.lang.Math.sqrt(_t71);
                _t122 = _sp2 * _t49;
            } else {
                if (_t57 > -_t15) {
                    _t119 = 0.5f * (float) java.lang.Math.sqrt(_t74);
                    _t120 = _sp4 * _t45;
                    _t121 = _sp4 * _t67;
                    _t122 = _sp4 * _t63;
                } else {
                    _t119 = _sp3 * _t63;
                    _t120 = _sp3 * _t68;
                    _t121 = _sp3 * _t49;
                    _t122 = 0.5f * (float) java.lang.Math.sqrt(_t78);
                }
            }
        }
        return lookAlong_rh_sa76f63ac_3_fma(_t120, _t121, _t122, _t119);
    }

    /** Piece 3 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private FloatQuat lookAlong_rh_sa76f63ac_5_mulAdd(float[] _bundle1, float _t13, float _t40, float _t0, float _t15, float _t42, float _t45, float _t49, float _t57, float _t63, float _t65, float _t67, float _t68, float _t71, float _t72, float _sp2, float _t74, float _sp4, float _t78, float _sp1, float _sp3) {
        float _t119, _t120, _t121, _t122;
        if (_t0 * _t13 + (_bundle1[0] * _t40 + _t57) > 0.0f) {
            _t119 = _sp1 * _t45;
            _t120 = 0.5f * (float) java.lang.Math.sqrt(_t72);
            _t121 = _sp1 * _t65;
            _t122 = _sp1 * _t68;
        } else {
            if (_t42 > Math.max(_t57, -_t15)) {
                _t119 = _sp2 * _t67;
                _t120 = _sp2 * _t65;
                _t121 = 0.5f * (float) java.lang.Math.sqrt(_t71);
                _t122 = _sp2 * _t49;
            } else {
                if (_t57 > -_t15) {
                    _t119 = 0.5f * (float) java.lang.Math.sqrt(_t74);
                    _t120 = _sp4 * _t45;
                    _t121 = _sp4 * _t67;
                    _t122 = _sp4 * _t63;
                } else {
                    _t119 = _sp3 * _t63;
                    _t120 = _sp3 * _t68;
                    _t121 = _sp3 * _t49;
                    _t122 = 0.5f * (float) java.lang.Math.sqrt(_t78);
                }
            }
        }
        return lookAlong_rh_sa76f63ac_3_mulAdd(_t120, _t121, _t122, _t119);
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private FloatQuat lookAlong_rh_degenerate_fma(float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t0 = unitScale(dirX, dirY, dirZ);
        float _t1 = unitScale(upX, upY, upZ);
        float _t8 = dirZ * _t0;
        float _t9 = dirX * _t0;
        float _t10 = dirY * _t0;
        float _t19 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        float _t21, _t22, _t23, _t24, _t25, _t26, _t27;
        if (_t19 == 0.0f) {
            _t21 = -1.0f;
            _t22 = 0.0f;
            _t23 = 0.0f;
            _t24 = 0.0f;
            _t25 = 1.0f;
            _t26 = 0.0f;
            _t27 = 1.0f;
        } else {
            _t21 = _t8;
            _t22 = _t9;
            _t23 = _t10;
            _t24 = upX * _t1 * 4.2949673E9f;
            _t25 = upY * _t1 * 4.2949673E9f;
            _t26 = upZ * _t1 * 4.2949673E9f;
            _t27 = 1.0f / (float) java.lang.Math.sqrt(_t19);
        }
        float _t30 = _t22 * _t27;
        float _t31 = _t21 * _t27;
        float _t32 = java.lang.Math.abs(_t30);
        float _t33 = java.lang.Math.abs(_t31);
        return lookAlong_rh_degenerate_s31c84b27_1_fma(epsilon, _t19, _t21, _t23, _t24, _t25, _t26, _t27, _t23 * _t27, _t30, _t31, _t32, _t33, java.lang.Math.fma(_t21, _t27, 1.0f), (float) ((double) _t22 * _t25 - (double) _t23 * _t24 + 0.0), (float) ((double) _t21 * _t24 - (double) _t22 * _t26 + 0.0), (float) ((double) _t23 * _t26 - (double) _t21 * _t25 + 0.0), _t32 > _t33 ? _t30 : -_t31);
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private FloatQuat lookAlong_rh_degenerate_mulAdd(float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t0 = unitScale(dirX, dirY, dirZ);
        float _t1 = unitScale(upX, upY, upZ);
        float _t8 = dirZ * _t0;
        float _t9 = dirX * _t0;
        float _t10 = dirY * _t0;
        float _t19 = _t8 * _t8 + (_t9 * _t9 + _t10 * _t10);
        float _t21, _t22, _t23, _t24, _t25, _t26, _t27;
        if (_t19 == 0.0f) {
            _t21 = -1.0f;
            _t22 = 0.0f;
            _t23 = 0.0f;
            _t24 = 0.0f;
            _t25 = 1.0f;
            _t26 = 0.0f;
            _t27 = 1.0f;
        } else {
            _t21 = _t8;
            _t22 = _t9;
            _t23 = _t10;
            _t24 = upX * _t1 * 4.2949673E9f;
            _t25 = upY * _t1 * 4.2949673E9f;
            _t26 = upZ * _t1 * 4.2949673E9f;
            _t27 = 1.0f / (float) java.lang.Math.sqrt(_t19);
        }
        float _t30 = _t22 * _t27;
        float _t31 = _t21 * _t27;
        float _t32 = java.lang.Math.abs(_t30);
        float _t33 = java.lang.Math.abs(_t31);
        return lookAlong_rh_degenerate_s31c84b27_1_mulAdd(epsilon, _t19, _t21, _t23, _t24, _t25, _t26, _t27, _t23 * _t27, _t30, _t31, _t32, _t33, _t21 * _t27 + 1.0f, (float) ((double) _t22 * _t25 - (double) _t23 * _t24 + 0.0), (float) ((double) _t21 * _t24 - (double) _t22 * _t26 + 0.0), (float) ((double) _t23 * _t26 - (double) _t21 * _t25 + 0.0), _t32 > _t33 ? _t30 : -_t31);
    }

    /** Piece 2 of {@code lookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private FloatQuat lookAlong_rh_degenerate_s31c84b27_1_fma(float epsilon, float _t19, float _t21, float _t23, float _t24, float _t25, float _t26, float _t27, float _t29, float _t30, float _t31, float _t32, float _t33, float _t34, float _t36, float _t37, float _t38, float _t46) {
        float _t49 = java.lang.Math.fma(_t36, _t36, java.lang.Math.fma(_t37, _t37, _t38 * _t38));
        float _t51, _t52, _t53, _t55;
        if (_t49 <= epsilon * _t19 * java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t24, _t24, _t25 * _t25))) {
            if (_t32 > _t33) {
                _t51 = 0.0f;
                _t52 = -_t29;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t29, _t29, _t46 * _t46));
            } else {
                _t51 = _t29;
                _t52 = 0.0f;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t29, _t29, _t46 * _t46));
            }
        } else {
            _t51 = _t36;
            _t52 = _t38;
            _t53 = _t37;
            _t55 = 1.0f / (float) java.lang.Math.sqrt(_t49);
        }
        float _t56 = _t55 * _t51;
        float _t57 = _t55 * _t52;
        float _t59 = _t55 * _t53;
        float _t76 = java.lang.Math.fma(_t57, _t29, _t59 * -_t30);
        return lookAlong_rh_degenerate_sd3e64a41_2_fma(_t21, _t27, _t30, _t31, _t34, _t52, _t53, _t55, _t56, _t57, java.lang.Math.fma(_t55, _t51, _t30), java.lang.Math.fma(_t55, _t51, -_t30), java.lang.Math.fma(_t56, _t30, _t57 * -_t31), java.lang.Math.fma(_t59, _t31, _t56 * -_t29), java.lang.Math.fma(_t23, -_t27, _t76), -_t29 - _t76, java.lang.Math.fma(_t55, _t52, java.lang.Math.fma(-_t56, _t30, java.lang.Math.fma(_t57, _t31, _t34))));
    }

    /** Piece 2 of {@code lookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private FloatQuat lookAlong_rh_degenerate_s31c84b27_1_mulAdd(float epsilon, float _t19, float _t21, float _t23, float _t24, float _t25, float _t26, float _t27, float _t29, float _t30, float _t31, float _t32, float _t33, float _t34, float _t36, float _t37, float _t38, float _t46) {
        float _t49 = _t36 * _t36 + (_t37 * _t37 + _t38 * _t38);
        float _t51, _t52, _t53, _t55;
        if (_t49 <= epsilon * _t19 * (_t26 * _t26 + (_t24 * _t24 + _t25 * _t25))) {
            if (_t32 > _t33) {
                _t51 = 0.0f;
                _t52 = -_t29;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(_t29 * _t29 + _t46 * _t46);
            } else {
                _t51 = _t29;
                _t52 = 0.0f;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(_t29 * _t29 + _t46 * _t46);
            }
        } else {
            _t51 = _t36;
            _t52 = _t38;
            _t53 = _t37;
            _t55 = 1.0f / (float) java.lang.Math.sqrt(_t49);
        }
        float _t56 = _t55 * _t51;
        float _t57 = _t55 * _t52;
        float _t59 = _t55 * _t53;
        float _t76 = _t57 * _t29 - _t59 * _t30;
        return lookAlong_rh_degenerate_sd3e64a41_2_mulAdd(_t21, _t27, _t30, _t31, _t34, _t52, _t53, _t55, _t56, _t57, _t55 * _t51 + _t30, _t55 * _t51 - _t30, _t56 * _t30 - _t57 * _t31, _t59 * _t31 - _t56 * _t29, _t76 - _t23 * _t27, -_t29 - _t76, _t55 * _t52 + (_t57 * _t31 + _t34 - _t56 * _t30));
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
     *        place of {@code up}); the overload without it uses {@code 2^-36}
     * @param handedness the handedness of the coordinate system to map into
     * @return the resulting quaternion
     */
    public FloatQuat lookAlong(Float3 dir, Float3 up, float epsilon, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_lh_fma(dir, up, epsilon) : lookAlong_lh_mulAdd(dir, up, epsilon); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dir, up, epsilon) : lookAlong_rh_mulAdd(dir, up, epsilon); }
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
     *        place of {@code up}); the overload without it uses {@code 2^-36}
     * @param handedness the handedness of the coordinate system to map into
     * @return the resulting quaternion
     */
    public FloatQuat lookAlong(float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_lh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon) : lookAlong_lh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon) : lookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon); }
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
     * Uses {@link Handedness#RIGHT_HANDED} for {@code handedness}.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @param dir the direction to look along, i.e. the direction mapped to {@code -z}
     *        (right-handed) or {@code +z} (left-handed)
     * @param up the direction of "up"
     * @param epsilon the squared sine of the angle between {@code up} and the direction at or below
     *        which they count as parallel (a direction perpendicular to the view then takes the
     *        place of {@code up}); the overload without it uses {@code 2^-36}
     * @return the resulting quaternion
     */
    public FloatQuat lookAlong(Float3 dir, Float3 up, float epsilon) { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dir, up, epsilon) : lookAlong_rh_mulAdd(dir, up, epsilon); }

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
     *        place of {@code up}); the overload without it uses {@code 2^-36}
     * @return the resulting quaternion
     */
    public FloatQuat lookAlong(float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon) : lookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon); }

    /**
     * Create a rotation of {@code angle} radians about the axis {@code axis}.
     * <p>
     * Valid input: {@code axis} must have unit length.
     *
     * @param angle the angle in radians
     * @param axis the rotation axis
     * @return the resulting quaternion
     */
    public static FloatQuat makeRotationAxis(float angle, Float3 axis) {
        float axisX = axis.x();
        float axisY = axis.y();
        float axisZ = axis.z();
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return makeRotationX(axisX * angle);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return makeRotationY(axisY * angle);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return makeRotationZ(axisZ * angle);
        float _t0 = 0.5f * angle;
        float _t1 = Math.sinWithCos(_t0);
        return new FloatQuat(axisX * _t1, axisY * _t1, axisZ * _t1, Math.cosWithSin(_t0));
    }

    /**
     * Create a rotation of {@code angle} radians about the axis ({@code axisX}, {@code axisY},
     * {@code axisZ}).
     * <p>
     * Valid input: {@code (axisX, axisY, axisZ)} must have unit length.
     *
     * @param angle the angle in radians
     * @param axisX the {@code x} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @param axisY the {@code y} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @param axisZ the {@code z} component of the rotation axis {@code (axisX, axisY, axisZ)}
     * @return the resulting quaternion
     */
    public static FloatQuat makeRotationAxis(float angle, float axisX, float axisY, float axisZ) {
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return makeRotationX(axisX * angle);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return makeRotationY(axisY * angle);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return makeRotationZ(axisZ * angle);
        float _t0 = 0.5f * angle;
        float _t1 = Math.sinWithCos(_t0);
        return new FloatQuat(axisX * _t1, axisY * _t1, axisZ * _t1, Math.cosWithSin(_t0));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static FloatQuat makeRotationLookAlong_lh_fma(Float3 dir, Float3 up) {
        float dirX = dir.x();
        float dirY = dir.y();
        float dirZ = dir.z();
        float upX = up.x();
        float upY = up.y();
        float upZ = up.z();
        float _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        float _sp0 = _t7 / _t6;
        if (!(_t6 > 1.1754944E-38f && _t6 < Float.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        float _t12 = 1.0f / (float) java.lang.Math.sqrt(_t6);
        float _t21 = java.lang.Math.fma(-dirY, _sp0, upY);
        float _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        float _t23 = java.lang.Math.fma(-dirX, _sp0, upX);
        float _t30 = java.lang.Math.fma(dirZ, _t21, -dirY * _t22);
        float _t31 = java.lang.Math.fma(dirY, _t23, -(dirX * _t21));
        float _t32 = java.lang.Math.fma(dirX, _t22, -(dirZ * _t23));
        float _t35 = java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30));
        if (!(_t35 > java.lang.Math.fma(java.lang.Math.fma(_t7, _t7, _t35), 2.910383E-11f, 1.1754944E-38f) && _t35 < Float.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_lh_s96c6b39a_1_fma(dirX, dirY, dirZ, _t12, _t30, _t31, _t32, 1.0f / (float) java.lang.Math.sqrt(_t35), -dirZ, dirZ * _t12, dirX * _t12);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static FloatQuat makeRotationLookAlong_lh_mulAdd(Float3 dir, Float3 up) {
        float dirX = dir.x();
        float dirY = dir.y();
        float dirZ = dir.z();
        float upX = up.x();
        float upY = up.y();
        float upZ = up.z();
        float _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        float _sp0 = _t7 / _t6;
        if (!(_t6 > 1.1754944E-38f && _t6 < Float.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        float _t12 = 1.0f / (float) java.lang.Math.sqrt(_t6);
        float _t21 = upY - dirY * _sp0;
        float _t22 = upZ - dirZ * _sp0;
        float _t23 = upX - dirX * _sp0;
        float _t30 = dirZ * _t21 - dirY * _t22;
        float _t31 = dirY * _t23 - dirX * _t21;
        float _t32 = dirX * _t22 - dirZ * _t23;
        float _t35 = _t31 * _t31 + (_t32 * _t32 + _t30 * _t30);
        if (!(_t35 > (_t7 * _t7 + _t35) * 2.910383E-11f + 1.1754944E-38f && _t35 < Float.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_lh_s96c6b39a_1_mulAdd(dirX, dirY, dirZ, _t12, _t30, _t31, _t32, 1.0f / (float) java.lang.Math.sqrt(_t35), -dirZ, dirZ * _t12, dirX * _t12);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static FloatQuat makeRotationLookAlong_lh_fma(float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        float _sp0 = _t7 / _t6;
        if (!(_t6 > 1.1754944E-38f && _t6 < Float.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        float _t12 = 1.0f / (float) java.lang.Math.sqrt(_t6);
        float _t21 = java.lang.Math.fma(-dirY, _sp0, upY);
        float _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        float _t23 = java.lang.Math.fma(-dirX, _sp0, upX);
        float _t30 = java.lang.Math.fma(dirZ, _t21, -dirY * _t22);
        float _t31 = java.lang.Math.fma(dirY, _t23, -(dirX * _t21));
        float _t32 = java.lang.Math.fma(dirX, _t22, -(dirZ * _t23));
        float _t35 = java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30));
        if (!(_t35 > java.lang.Math.fma(java.lang.Math.fma(_t7, _t7, _t35), 2.910383E-11f, 1.1754944E-38f) && _t35 < Float.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_lh_s96c6b39a_1_fma(dirX, dirY, dirZ, _t12, _t30, _t31, _t32, 1.0f / (float) java.lang.Math.sqrt(_t35), -dirZ, dirZ * _t12, dirX * _t12);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static FloatQuat makeRotationLookAlong_lh_mulAdd(float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        float _sp0 = _t7 / _t6;
        if (!(_t6 > 1.1754944E-38f && _t6 < Float.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        float _t12 = 1.0f / (float) java.lang.Math.sqrt(_t6);
        float _t21 = upY - dirY * _sp0;
        float _t22 = upZ - dirZ * _sp0;
        float _t23 = upX - dirX * _sp0;
        float _t30 = dirZ * _t21 - dirY * _t22;
        float _t31 = dirY * _t23 - dirX * _t21;
        float _t32 = dirX * _t22 - dirZ * _t23;
        float _t35 = _t31 * _t31 + (_t32 * _t32 + _t30 * _t30);
        if (!(_t35 > (_t7 * _t7 + _t35) * 2.910383E-11f + 1.1754944E-38f && _t35 < Float.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_lh_s96c6b39a_1_mulAdd(dirX, dirY, dirZ, _t12, _t30, _t31, _t32, 1.0f / (float) java.lang.Math.sqrt(_t35), -dirZ, dirZ * _t12, dirX * _t12);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static FloatQuat makeRotationLookAlong_lh_s96c6b39a_1_fma(float dirX, float dirY, float dirZ, float _t12, float _t30, float _t31, float _t32, float _t39, float _t1, float _t13, float _t14) {
        float _t15 = dirY * _t12;
        float _t40 = _t30 * _t39;
        float _t41 = _t31 * _t39;
        float _t42 = _t32 * _t39;
        float _t43 = java.lang.Math.fma(-_t30, _t39, 1.0f);
        float _t57 = java.lang.Math.fma(_t14, _t42, -(_t15 * _t40));
        float _t59 = java.lang.Math.fma(_t15, _t41, -(_t13 * _t42));
        float _t70 = java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(dirZ, _t12, 1.0f))));
        float _t72 = java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(_t1, _t12, 1.0f))));
        float _t73 = java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, _t43)));
        float _t74 = java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t1, _t12, _t43)));
        return makeRotationLookAlong_lh_s96c6b39a_2_fma(dirZ, _t12, _t30, _t39, _t13, _t40, java.lang.Math.fma(dirX, _t12, _t41), java.lang.Math.fma(_t31, _t39, -_t14), java.lang.Math.fma(_t13, _t40, -(_t14 * _t41)), java.lang.Math.fma(dirY, _t12, _t57), java.lang.Math.fma(dirY, _t12, -_t57), java.lang.Math.fma(_t32, _t39, _t59), java.lang.Math.fma(-_t32, _t39, _t59), _t70, 0.5f / (float) java.lang.Math.sqrt(_t70), _t72, _t73, _t74, 0.5f / (float) java.lang.Math.sqrt(_t73), 0.5f / (float) java.lang.Math.sqrt(_t72), 0.5f / (float) java.lang.Math.sqrt(_t74));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static FloatQuat makeRotationLookAlong_lh_s96c6b39a_1_mulAdd(float dirX, float dirY, float dirZ, float _t12, float _t30, float _t31, float _t32, float _t39, float _t1, float _t13, float _t14) {
        float _t15 = dirY * _t12;
        float _t40 = _t30 * _t39;
        float _t41 = _t31 * _t39;
        float _t42 = _t32 * _t39;
        float _t43 = 1.0f - _t30 * _t39;
        float _t57 = _t14 * _t42 - _t15 * _t40;
        float _t59 = _t15 * _t41 - _t13 * _t42;
        float _t70 = _t13 * _t40 + (_t30 * _t39 + (dirZ * _t12 + 1.0f) - _t14 * _t41);
        float _t72 = _t30 * _t39 + (_t14 * _t41 + (_t1 * _t12 + 1.0f) - _t13 * _t40);
        float _t73 = dirZ * _t12 + (_t14 * _t41 + _t43 - _t13 * _t40);
        float _t74 = _t13 * _t40 + (_t1 * _t12 + _t43 - _t14 * _t41);
        return makeRotationLookAlong_lh_s96c6b39a_2_mulAdd(dirZ, _t12, _t30, _t39, _t13, _t40, dirX * _t12 + _t41, _t31 * _t39 - _t14, _t13 * _t40 - _t14 * _t41, dirY * _t12 + _t57, dirY * _t12 - _t57, _t32 * _t39 + _t59, _t59 - _t32 * _t39, _t70, 0.5f / (float) java.lang.Math.sqrt(_t70), _t72, _t73, _t74, 0.5f / (float) java.lang.Math.sqrt(_t73), 0.5f / (float) java.lang.Math.sqrt(_t72), 0.5f / (float) java.lang.Math.sqrt(_t74));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static FloatQuat makeRotationLookAlong_lh_s96c6b39a_2_fma(float dirZ, float _t12, float _t30, float _t39, float _t13, float _t40, float _t44, float _t49, float _t56, float _t61, float _t62, float _t66, float _t67, float _t70, float _sp1, float _t72, float _t73, float _t74, float _sp3, float _sp4, float _sp2) {
        float _sfx0, _sfx1, _sfx2, _sfx3;
        if (java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(_t30, _t39, _t56)) > 0.0f) {
            _sfx0 = _sp1 * _t62;
            _sfx1 = _sp1 * _t49;
            _sfx2 = _sp1 * _t67;
            _sfx3 = 0.5f * (float) java.lang.Math.sqrt(_t70);
        } else {
            if (_t40 > Math.max(_t56, _t13)) {
                _sfx0 = 0.5f * (float) java.lang.Math.sqrt(_t72);
                _sfx1 = _sp4 * _t66;
                _sfx2 = _sp4 * _t44;
                _sfx3 = _sp4 * _t62;
            } else {
                if (_t56 > _t13) {
                    _sfx0 = _sp2 * _t66;
                    _sfx1 = 0.5f * (float) java.lang.Math.sqrt(_t74);
                    _sfx2 = _sp2 * _t61;
                    _sfx3 = _sp2 * _t49;
                } else {
                    _sfx0 = _sp3 * _t44;
                    _sfx1 = _sp3 * _t61;
                    _sfx2 = 0.5f * (float) java.lang.Math.sqrt(_t73);
                    _sfx3 = _sp3 * _t67;
                }
            }
        }
        return new FloatQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static FloatQuat makeRotationLookAlong_lh_s96c6b39a_2_mulAdd(float dirZ, float _t12, float _t30, float _t39, float _t13, float _t40, float _t44, float _t49, float _t56, float _t61, float _t62, float _t66, float _t67, float _t70, float _sp1, float _t72, float _t73, float _t74, float _sp3, float _sp4, float _sp2) {
        float _sfx0, _sfx1, _sfx2, _sfx3;
        if (dirZ * _t12 + (_t30 * _t39 + _t56) > 0.0f) {
            _sfx0 = _sp1 * _t62;
            _sfx1 = _sp1 * _t49;
            _sfx2 = _sp1 * _t67;
            _sfx3 = 0.5f * (float) java.lang.Math.sqrt(_t70);
        } else {
            if (_t40 > Math.max(_t56, _t13)) {
                _sfx0 = 0.5f * (float) java.lang.Math.sqrt(_t72);
                _sfx1 = _sp4 * _t66;
                _sfx2 = _sp4 * _t44;
                _sfx3 = _sp4 * _t62;
            } else {
                if (_t56 > _t13) {
                    _sfx0 = _sp2 * _t66;
                    _sfx1 = 0.5f * (float) java.lang.Math.sqrt(_t74);
                    _sfx2 = _sp2 * _t61;
                    _sfx3 = _sp2 * _t49;
                } else {
                    _sfx0 = _sp3 * _t44;
                    _sfx1 = _sp3 * _t61;
                    _sfx2 = 0.5f * (float) java.lang.Math.sqrt(_t73);
                    _sfx3 = _sp3 * _t67;
                }
            }
        }
        return new FloatQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    private static FloatQuat makeRotationLookAlong_lh_degenerate_fma(float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t0 = unitScale(dirX, dirY, dirZ);
        float _t1 = unitScale(upX, upY, upZ);
        float _t8 = dirZ * _t0;
        float _t9 = dirX * _t0;
        float _t10 = dirY * _t0;
        float _t19 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        float _t21, _t22, _t23, _t24, _t25, _t26, _t27;
        if (_t19 == 0.0f) {
            _t21 = 1.0f;
            _t22 = 0.0f;
            _t23 = 0.0f;
            _t24 = 0.0f;
            _t25 = 1.0f;
            _t26 = 0.0f;
            _t27 = 1.0f;
        } else {
            _t21 = _t8;
            _t22 = _t9;
            _t23 = _t10;
            _t24 = upX * _t1 * 4.2949673E9f;
            _t25 = upY * _t1 * 4.2949673E9f;
            _t26 = upZ * _t1 * 4.2949673E9f;
            _t27 = 1.0f / (float) java.lang.Math.sqrt(_t19);
        }
        float _t30 = _t22 * _t27;
        float _t31 = _t27 * _t21;
        float _t32 = java.lang.Math.abs(_t30);
        float _t33 = java.lang.Math.abs(_t31);
        return makeRotationLookAlong_lh_degenerate_s2c1aa5ef_1_fma(_t19, _t21, _t23, _t24, _t25, _t26, _t27, _t23 * _t27, _t30, _t31, _t32, _t33, java.lang.Math.fma(-_t27, _t21, 1.0f), (float) ((double) _t24 * _t23 - (double) _t25 * _t22 + 0.0), (float) ((double) _t26 * _t22 - (double) _t24 * _t21 + 0.0), (float) ((double) _t25 * _t21 - (double) _t26 * _t23 + 0.0), _t32 > _t33 ? _t30 : -_t31);
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    private static FloatQuat makeRotationLookAlong_lh_degenerate_mulAdd(float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t0 = unitScale(dirX, dirY, dirZ);
        float _t1 = unitScale(upX, upY, upZ);
        float _t8 = dirZ * _t0;
        float _t9 = dirX * _t0;
        float _t10 = dirY * _t0;
        float _t19 = _t8 * _t8 + (_t9 * _t9 + _t10 * _t10);
        float _t21, _t22, _t23, _t24, _t25, _t26, _t27;
        if (_t19 == 0.0f) {
            _t21 = 1.0f;
            _t22 = 0.0f;
            _t23 = 0.0f;
            _t24 = 0.0f;
            _t25 = 1.0f;
            _t26 = 0.0f;
            _t27 = 1.0f;
        } else {
            _t21 = _t8;
            _t22 = _t9;
            _t23 = _t10;
            _t24 = upX * _t1 * 4.2949673E9f;
            _t25 = upY * _t1 * 4.2949673E9f;
            _t26 = upZ * _t1 * 4.2949673E9f;
            _t27 = 1.0f / (float) java.lang.Math.sqrt(_t19);
        }
        float _t30 = _t22 * _t27;
        float _t31 = _t27 * _t21;
        float _t32 = java.lang.Math.abs(_t30);
        float _t33 = java.lang.Math.abs(_t31);
        return makeRotationLookAlong_lh_degenerate_s2c1aa5ef_1_mulAdd(_t19, _t21, _t23, _t24, _t25, _t26, _t27, _t23 * _t27, _t30, _t31, _t32, _t33, 1.0f - _t27 * _t21, (float) ((double) _t24 * _t23 - (double) _t25 * _t22 + 0.0), (float) ((double) _t26 * _t22 - (double) _t24 * _t21 + 0.0), (float) ((double) _t25 * _t21 - (double) _t26 * _t23 + 0.0), _t32 > _t33 ? _t30 : -_t31);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private static FloatQuat makeRotationLookAlong_lh_degenerate_s2c1aa5ef_1_fma(float _t19, float _t21, float _t23, float _t24, float _t25, float _t26, float _t27, float _t29, float _t30, float _t31, float _t32, float _t33, float _t35, float _t36, float _t37, float _t38, float _t46) {
        float _t49 = java.lang.Math.fma(_t36, _t36, java.lang.Math.fma(_t37, _t37, _t38 * _t38));
        float _t51, _t52, _t53, _t55;
        if (_t49 <= _t19 * java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t24, _t24, _t25 * _t25)) * 1.4551915E-11f) {
            if (_t32 > _t33) {
                _t51 = 0.0f;
                _t52 = -_t29;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t29, _t29, _t46 * _t46));
            } else {
                _t51 = _t29;
                _t52 = 0.0f;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t29, _t29, _t46 * _t46));
            }
        } else {
            _t51 = _t36;
            _t52 = _t38;
            _t53 = _t37;
            _t55 = 1.0f / (float) java.lang.Math.sqrt(_t49);
        }
        float _t56 = _t55 * _t51;
        float _t57 = _t55 * _t52;
        float _t59 = _t55 * _t53;
        float _t76 = java.lang.Math.fma(_t59, _t30, -(_t57 * _t29));
        return makeRotationLookAlong_lh_degenerate_s2c1aa5ef_2_fma(_t21, _t27, _t30, _t31, _t35, _t52, _t53, _t55, _t56, _t57, java.lang.Math.fma(_t55, _t51, _t30), java.lang.Math.fma(_t55, _t51, -_t30), java.lang.Math.fma(_t57, _t31, -(_t56 * _t30)), java.lang.Math.fma(_t56, _t29, -(_t59 * _t31)), java.lang.Math.fma(_t23, _t27, _t76), java.lang.Math.fma(_t23, _t27, -_t76), java.lang.Math.fma(_t57, _t31, java.lang.Math.fma(-_t56, _t30, java.lang.Math.fma(_t55, _t52, java.lang.Math.fma(_t27, _t21, 1.0f)))));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private static FloatQuat makeRotationLookAlong_lh_degenerate_s2c1aa5ef_1_mulAdd(float _t19, float _t21, float _t23, float _t24, float _t25, float _t26, float _t27, float _t29, float _t30, float _t31, float _t32, float _t33, float _t35, float _t36, float _t37, float _t38, float _t46) {
        float _t49 = _t36 * _t36 + (_t37 * _t37 + _t38 * _t38);
        float _t51, _t52, _t53, _t55;
        if (_t49 <= _t19 * (_t26 * _t26 + (_t24 * _t24 + _t25 * _t25)) * 1.4551915E-11f) {
            if (_t32 > _t33) {
                _t51 = 0.0f;
                _t52 = -_t29;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(_t29 * _t29 + _t46 * _t46);
            } else {
                _t51 = _t29;
                _t52 = 0.0f;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(_t29 * _t29 + _t46 * _t46);
            }
        } else {
            _t51 = _t36;
            _t52 = _t38;
            _t53 = _t37;
            _t55 = 1.0f / (float) java.lang.Math.sqrt(_t49);
        }
        float _t56 = _t55 * _t51;
        float _t57 = _t55 * _t52;
        float _t59 = _t55 * _t53;
        float _t76 = _t59 * _t30 - _t57 * _t29;
        return makeRotationLookAlong_lh_degenerate_s2c1aa5ef_2_mulAdd(_t21, _t27, _t30, _t31, _t35, _t52, _t53, _t55, _t56, _t57, _t55 * _t51 + _t30, _t55 * _t51 - _t30, _t57 * _t31 - _t56 * _t30, _t56 * _t29 - _t59 * _t31, _t23 * _t27 + _t76, _t23 * _t27 - _t76, _t57 * _t31 + (_t55 * _t52 + (_t27 * _t21 + 1.0f) - _t56 * _t30));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private static FloatQuat makeRotationLookAlong_lh_degenerate_s2c1aa5ef_2_fma(float _t21, float _t27, float _t30, float _t31, float _t35, float _t52, float _t53, float _t55, float _t56, float _t57, float _t60, float _t62, float _t72, float _t75, float _t79, float _t80, float _t84) {
        float _t86 = java.lang.Math.fma(_t55, _t52, java.lang.Math.fma(-_t57, _t31, java.lang.Math.fma(_t56, _t30, _t35)));
        float _t87 = java.lang.Math.fma(_t27, _t21, java.lang.Math.fma(-_t57, _t31, java.lang.Math.fma(_t56, _t30, java.lang.Math.fma(_t55, -_t52, 1.0f))));
        float _t88 = java.lang.Math.fma(_t57, _t31, java.lang.Math.fma(-_t56, _t30, java.lang.Math.fma(_t55, -_t52, _t35)));
        return makeRotationLookAlong_lh_degenerate_s2c1aa5ef_3_fma(_t21, _t27, _t31, _t52, _t55, _t57, _t60, _t62, _t72, _t79, _t80, _t84, 0.5f / (float) java.lang.Math.sqrt(_t84), _t86, _t87, _t88, 0.5f / (float) java.lang.Math.sqrt(_t87), 0.5f / (float) java.lang.Math.sqrt(_t86), 0.5f / (float) java.lang.Math.sqrt(_t88), java.lang.Math.fma(_t55, _t53, _t75), java.lang.Math.fma(-_t55, _t53, _t75));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private static FloatQuat makeRotationLookAlong_lh_degenerate_s2c1aa5ef_2_mulAdd(float _t21, float _t27, float _t30, float _t31, float _t35, float _t52, float _t53, float _t55, float _t56, float _t57, float _t60, float _t62, float _t72, float _t75, float _t79, float _t80, float _t84) {
        float _t86 = _t55 * _t52 + (_t56 * _t30 + _t35 - _t57 * _t31);
        float _t87 = _t27 * _t21 + (_t56 * _t30 + (1.0f - _t55 * _t52) - _t57 * _t31);
        float _t88 = _t57 * _t31 + (_t35 - _t55 * _t52 - _t56 * _t30);
        return makeRotationLookAlong_lh_degenerate_s2c1aa5ef_3_mulAdd(_t21, _t27, _t31, _t52, _t55, _t57, _t60, _t62, _t72, _t79, _t80, _t84, 0.5f / (float) java.lang.Math.sqrt(_t84), _t86, _t87, _t88, 0.5f / (float) java.lang.Math.sqrt(_t87), 0.5f / (float) java.lang.Math.sqrt(_t86), 0.5f / (float) java.lang.Math.sqrt(_t88), _t55 * _t53 + _t75, _t75 - _t55 * _t53);
    }

    /**
     * Piece 4 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private static FloatQuat makeRotationLookAlong_lh_degenerate_s2c1aa5ef_3_fma(float _t21, float _t27, float _t31, float _t52, float _t55, float _t57, float _t60, float _t62, float _t72, float _t79, float _t80, float _t84, float _sp0, float _t86, float _t87, float _t88, float _sp2, float _sp3, float _sp1, float _t92, float _t93) {
        float _sfx0, _sfx1, _sfx2, _sfx3;
        if (java.lang.Math.fma(_t27, _t21, java.lang.Math.fma(_t55, _t52, _t72)) > 0.0f) {
            _sfx0 = _sp0 * _t80;
            _sfx1 = _sp0 * _t62;
            _sfx2 = _sp0 * _t93;
            _sfx3 = 0.5f * (float) java.lang.Math.sqrt(_t84);
        } else {
            if (_t57 > Math.max(_t72, _t31)) {
                _sfx0 = 0.5f * (float) java.lang.Math.sqrt(_t86);
                _sfx1 = _sp3 * _t92;
                _sfx2 = _sp3 * _t60;
                _sfx3 = _sp3 * _t80;
            } else {
                if (_t72 > _t31) {
                    _sfx0 = _sp1 * _t92;
                    _sfx1 = 0.5f * (float) java.lang.Math.sqrt(_t88);
                    _sfx2 = _sp1 * _t79;
                    _sfx3 = _sp1 * _t62;
                } else {
                    _sfx0 = _sp2 * _t60;
                    _sfx1 = _sp2 * _t79;
                    _sfx2 = 0.5f * (float) java.lang.Math.sqrt(_t87);
                    _sfx3 = _sp2 * _t93;
                }
            }
        }
        return new FloatQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /**
     * Piece 4 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private static FloatQuat makeRotationLookAlong_lh_degenerate_s2c1aa5ef_3_mulAdd(float _t21, float _t27, float _t31, float _t52, float _t55, float _t57, float _t60, float _t62, float _t72, float _t79, float _t80, float _t84, float _sp0, float _t86, float _t87, float _t88, float _sp2, float _sp3, float _sp1, float _t92, float _t93) {
        float _sfx0, _sfx1, _sfx2, _sfx3;
        if (_t27 * _t21 + (_t55 * _t52 + _t72) > 0.0f) {
            _sfx0 = _sp0 * _t80;
            _sfx1 = _sp0 * _t62;
            _sfx2 = _sp0 * _t93;
            _sfx3 = 0.5f * (float) java.lang.Math.sqrt(_t84);
        } else {
            if (_t57 > Math.max(_t72, _t31)) {
                _sfx0 = 0.5f * (float) java.lang.Math.sqrt(_t86);
                _sfx1 = _sp3 * _t92;
                _sfx2 = _sp3 * _t60;
                _sfx3 = _sp3 * _t80;
            } else {
                if (_t72 > _t31) {
                    _sfx0 = _sp1 * _t92;
                    _sfx1 = 0.5f * (float) java.lang.Math.sqrt(_t88);
                    _sfx2 = _sp1 * _t79;
                    _sfx3 = _sp1 * _t62;
                } else {
                    _sfx0 = _sp2 * _t60;
                    _sfx1 = _sp2 * _t79;
                    _sfx2 = 0.5f * (float) java.lang.Math.sqrt(_t87);
                    _sfx3 = _sp2 * _t93;
                }
            }
        }
        return new FloatQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static FloatQuat makeRotationLookAlong_rh_fma(Float3 dir, Float3 up) {
        float dirX = dir.x();
        float dirY = dir.y();
        float dirZ = dir.z();
        float upX = up.x();
        float upY = up.y();
        float upZ = up.z();
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        float _sp0 = _t8 / _t7;
        if (!(_t7 > 1.1754944E-38f && _t7 < Float.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        float _t13 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        float _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        float _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        float _t31 = java.lang.Math.fma(dirY, _t22, -(dirZ * _t23));
        float _t32 = java.lang.Math.fma(dirX, _t23, -(dirY * _t24));
        float _t33 = java.lang.Math.fma(dirZ, _t24, -dirX * _t22);
        float _t36 = java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33));
        if (!(_t36 > java.lang.Math.fma(java.lang.Math.fma(_t8, _t8, _t36), 2.910383E-11f, 1.1754944E-38f) && _t36 < Float.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_rh_s1465dddc_1_fma(dirX, dirY, dirZ, _t13, _t31, _t32, _t33, 1.0f / (float) java.lang.Math.sqrt(_t36), -dirZ, dirX * _t13, dirZ * _t13);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static FloatQuat makeRotationLookAlong_rh_mulAdd(Float3 dir, Float3 up) {
        float dirX = dir.x();
        float dirY = dir.y();
        float dirZ = dir.z();
        float upX = up.x();
        float upY = up.y();
        float upZ = up.z();
        float _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        float _sp0 = _t8 / _t7;
        if (!(_t7 > 1.1754944E-38f && _t7 < Float.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        float _t13 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t22 = upZ - dirZ * _sp0;
        float _t23 = upY - dirY * _sp0;
        float _t24 = upX - dirX * _sp0;
        float _t31 = dirY * _t22 - dirZ * _t23;
        float _t32 = dirX * _t23 - dirY * _t24;
        float _t33 = dirZ * _t24 - dirX * _t22;
        float _t36 = _t32 * _t32 + (_t31 * _t31 + _t33 * _t33);
        if (!(_t36 > (_t8 * _t8 + _t36) * 2.910383E-11f + 1.1754944E-38f && _t36 < Float.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_rh_s1465dddc_1_mulAdd(dirX, dirY, dirZ, _t13, _t31, _t32, _t33, 1.0f / (float) java.lang.Math.sqrt(_t36), -dirZ, dirX * _t13, dirZ * _t13);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static FloatQuat makeRotationLookAlong_rh_fma(float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        float _sp0 = _t8 / _t7;
        if (!(_t7 > 1.1754944E-38f && _t7 < Float.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        float _t13 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        float _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        float _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        float _t31 = java.lang.Math.fma(dirY, _t22, -(dirZ * _t23));
        float _t32 = java.lang.Math.fma(dirX, _t23, -(dirY * _t24));
        float _t33 = java.lang.Math.fma(dirZ, _t24, -dirX * _t22);
        float _t36 = java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33));
        if (!(_t36 > java.lang.Math.fma(java.lang.Math.fma(_t8, _t8, _t36), 2.910383E-11f, 1.1754944E-38f) && _t36 < Float.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_rh_s1465dddc_1_fma(dirX, dirY, dirZ, _t13, _t31, _t32, _t33, 1.0f / (float) java.lang.Math.sqrt(_t36), -dirZ, dirX * _t13, dirZ * _t13);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static FloatQuat makeRotationLookAlong_rh_mulAdd(float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        float _sp0 = _t8 / _t7;
        if (!(_t7 > 1.1754944E-38f && _t7 < Float.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        float _t13 = 1.0f / (float) java.lang.Math.sqrt(_t7);
        float _t22 = upZ - dirZ * _sp0;
        float _t23 = upY - dirY * _sp0;
        float _t24 = upX - dirX * _sp0;
        float _t31 = dirY * _t22 - dirZ * _t23;
        float _t32 = dirX * _t23 - dirY * _t24;
        float _t33 = dirZ * _t24 - dirX * _t22;
        float _t36 = _t32 * _t32 + (_t31 * _t31 + _t33 * _t33);
        if (!(_t36 > (_t8 * _t8 + _t36) * 2.910383E-11f + 1.1754944E-38f && _t36 < Float.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_rh_s1465dddc_1_mulAdd(dirX, dirY, dirZ, _t13, _t31, _t32, _t33, 1.0f / (float) java.lang.Math.sqrt(_t36), -dirZ, dirX * _t13, dirZ * _t13);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static FloatQuat makeRotationLookAlong_rh_s1465dddc_1_fma(float dirX, float dirY, float dirZ, float _t13, float _t31, float _t32, float _t33, float _t40, float _t0, float _t14, float _t15) {
        float _t16 = dirY * _t13;
        float _t17 = java.lang.Math.fma(dirZ, _t13, 1.0f);
        float _t41 = _t32 * _t40;
        float _t42 = _t31 * _t40;
        float _t43 = _t33 * _t40;
        float _t58 = java.lang.Math.fma(_t16, _t42, -_t14 * _t43);
        float _t59 = java.lang.Math.fma(_t15, _t43, -_t16 * _t41);
        float _t71 = java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, _t17)));
        float _t72 = java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t0, _t13, 1.0f))));
        float _t73 = java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(-_t31, _t40, _t17)));
        float _t77 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, java.lang.Math.fma(-_t31, _t40, 1.0f))));
        return makeRotationLookAlong_rh_s1465dddc_2_fma(_t13, _t31, _t40, _t0, _t15, _t42, java.lang.Math.fma(dirX, _t13, _t41), java.lang.Math.fma(_t32, _t40, -_t14), java.lang.Math.fma(_t14, _t41, -_t15 * _t42), java.lang.Math.fma(-dirY, _t13, _t58), -_t16 - _t58, java.lang.Math.fma(_t33, _t40, _t59), java.lang.Math.fma(-_t33, _t40, _t59), _t71, _t72, _t73, 0.5f / (float) java.lang.Math.sqrt(_t71), 0.5f / (float) java.lang.Math.sqrt(_t72), 0.5f / (float) java.lang.Math.sqrt(_t73), _t77, 0.5f / (float) java.lang.Math.sqrt(_t77));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static FloatQuat makeRotationLookAlong_rh_s1465dddc_1_mulAdd(float dirX, float dirY, float dirZ, float _t13, float _t31, float _t32, float _t33, float _t40, float _t0, float _t14, float _t15) {
        float _t16 = dirY * _t13;
        float _t17 = dirZ * _t13 + 1.0f;
        float _t41 = _t32 * _t40;
        float _t42 = _t31 * _t40;
        float _t43 = _t33 * _t40;
        float _t58 = _t16 * _t42 - _t14 * _t43;
        float _t59 = _t15 * _t43 - _t16 * _t41;
        float _t71 = _t31 * _t40 + (_t15 * _t42 + _t17 - _t14 * _t41);
        float _t72 = _t14 * _t41 + (_t31 * _t40 + (_t0 * _t13 + 1.0f) - _t15 * _t42);
        float _t73 = _t14 * _t41 + (_t17 - _t31 * _t40 - _t15 * _t42);
        float _t77 = _t0 * _t13 + (_t15 * _t42 + (1.0f - _t31 * _t40) - _t14 * _t41);
        return makeRotationLookAlong_rh_s1465dddc_2_mulAdd(_t13, _t31, _t40, _t0, _t15, _t42, dirX * _t13 + _t41, _t32 * _t40 - _t14, _t14 * _t41 - _t15 * _t42, _t58 - dirY * _t13, -_t16 - _t58, _t33 * _t40 + _t59, _t59 - _t33 * _t40, _t71, _t72, _t73, 0.5f / (float) java.lang.Math.sqrt(_t71), 0.5f / (float) java.lang.Math.sqrt(_t72), 0.5f / (float) java.lang.Math.sqrt(_t73), _t77, 0.5f / (float) java.lang.Math.sqrt(_t77));
    }

    /** Piece 3 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static FloatQuat makeRotationLookAlong_rh_s1465dddc_2_fma(float _t13, float _t31, float _t40, float _t0, float _t15, float _t42, float _t45, float _t49, float _t57, float _t63, float _t64, float _t67, float _t68, float _t71, float _t72, float _t73, float _sp4, float _sp1, float _sp2, float _t77, float _sp3) {
        float _sfx0, _sfx1, _sfx2, _sfx3;
        if (java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t31, _t40, _t57)) > 0.0f) {
            _sfx0 = _sp1 * _t64;
            _sfx1 = _sp1 * _t45;
            _sfx2 = _sp1 * _t68;
            _sfx3 = 0.5f * (float) java.lang.Math.sqrt(_t72);
        } else {
            if (_t42 > Math.max(_t57, -_t15)) {
                _sfx0 = 0.5f * (float) java.lang.Math.sqrt(_t71);
                _sfx1 = _sp4 * _t67;
                _sfx2 = _sp4 * _t49;
                _sfx3 = _sp4 * _t64;
            } else {
                if (_t57 > -_t15) {
                    _sfx0 = _sp2 * _t67;
                    _sfx1 = 0.5f * (float) java.lang.Math.sqrt(_t73);
                    _sfx2 = _sp2 * _t63;
                    _sfx3 = _sp2 * _t45;
                } else {
                    _sfx0 = _sp3 * _t49;
                    _sfx1 = _sp3 * _t63;
                    _sfx2 = 0.5f * (float) java.lang.Math.sqrt(_t77);
                    _sfx3 = _sp3 * _t68;
                }
            }
        }
        return new FloatQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /** Piece 3 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static FloatQuat makeRotationLookAlong_rh_s1465dddc_2_mulAdd(float _t13, float _t31, float _t40, float _t0, float _t15, float _t42, float _t45, float _t49, float _t57, float _t63, float _t64, float _t67, float _t68, float _t71, float _t72, float _t73, float _sp4, float _sp1, float _sp2, float _t77, float _sp3) {
        float _sfx0, _sfx1, _sfx2, _sfx3;
        if (_t0 * _t13 + (_t31 * _t40 + _t57) > 0.0f) {
            _sfx0 = _sp1 * _t64;
            _sfx1 = _sp1 * _t45;
            _sfx2 = _sp1 * _t68;
            _sfx3 = 0.5f * (float) java.lang.Math.sqrt(_t72);
        } else {
            if (_t42 > Math.max(_t57, -_t15)) {
                _sfx0 = 0.5f * (float) java.lang.Math.sqrt(_t71);
                _sfx1 = _sp4 * _t67;
                _sfx2 = _sp4 * _t49;
                _sfx3 = _sp4 * _t64;
            } else {
                if (_t57 > -_t15) {
                    _sfx0 = _sp2 * _t67;
                    _sfx1 = 0.5f * (float) java.lang.Math.sqrt(_t73);
                    _sfx2 = _sp2 * _t63;
                    _sfx3 = _sp2 * _t45;
                } else {
                    _sfx0 = _sp3 * _t49;
                    _sfx1 = _sp3 * _t63;
                    _sfx2 = 0.5f * (float) java.lang.Math.sqrt(_t77);
                    _sfx3 = _sp3 * _t68;
                }
            }
        }
        return new FloatQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    private static FloatQuat makeRotationLookAlong_rh_degenerate_fma(float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t0 = unitScale(dirX, dirY, dirZ);
        float _t1 = unitScale(upX, upY, upZ);
        float _t8 = dirZ * _t0;
        float _t9 = dirX * _t0;
        float _t10 = dirY * _t0;
        float _t19 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        float _t21, _t22, _t23, _t24, _t25, _t26, _t27;
        if (_t19 == 0.0f) {
            _t21 = -1.0f;
            _t22 = 0.0f;
            _t23 = 0.0f;
            _t24 = 0.0f;
            _t25 = 1.0f;
            _t26 = 0.0f;
            _t27 = 1.0f;
        } else {
            _t21 = _t8;
            _t22 = _t9;
            _t23 = _t10;
            _t24 = upX * _t1 * 4.2949673E9f;
            _t25 = upY * _t1 * 4.2949673E9f;
            _t26 = upZ * _t1 * 4.2949673E9f;
            _t27 = 1.0f / (float) java.lang.Math.sqrt(_t19);
        }
        float _t30 = _t22 * _t27;
        float _t31 = _t21 * _t27;
        float _t32 = java.lang.Math.abs(_t30);
        float _t33 = java.lang.Math.abs(_t31);
        return makeRotationLookAlong_rh_degenerate_s57efa25_1_fma(_t19, _t21, _t23, _t24, _t25, _t26, _t27, _t23 * _t27, _t30, _t31, _t32, _t33, java.lang.Math.fma(_t21, _t27, 1.0f), (float) ((double) _t22 * _t25 - (double) _t23 * _t24 + 0.0), (float) ((double) _t21 * _t24 - (double) _t22 * _t26 + 0.0), (float) ((double) _t23 * _t26 - (double) _t21 * _t25 + 0.0), _t32 > _t33 ? _t30 : -_t31);
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    private static FloatQuat makeRotationLookAlong_rh_degenerate_mulAdd(float dirX, float dirY, float dirZ, float upX, float upY, float upZ) {
        float _t0 = unitScale(dirX, dirY, dirZ);
        float _t1 = unitScale(upX, upY, upZ);
        float _t8 = dirZ * _t0;
        float _t9 = dirX * _t0;
        float _t10 = dirY * _t0;
        float _t19 = _t8 * _t8 + (_t9 * _t9 + _t10 * _t10);
        float _t21, _t22, _t23, _t24, _t25, _t26, _t27;
        if (_t19 == 0.0f) {
            _t21 = -1.0f;
            _t22 = 0.0f;
            _t23 = 0.0f;
            _t24 = 0.0f;
            _t25 = 1.0f;
            _t26 = 0.0f;
            _t27 = 1.0f;
        } else {
            _t21 = _t8;
            _t22 = _t9;
            _t23 = _t10;
            _t24 = upX * _t1 * 4.2949673E9f;
            _t25 = upY * _t1 * 4.2949673E9f;
            _t26 = upZ * _t1 * 4.2949673E9f;
            _t27 = 1.0f / (float) java.lang.Math.sqrt(_t19);
        }
        float _t30 = _t22 * _t27;
        float _t31 = _t21 * _t27;
        float _t32 = java.lang.Math.abs(_t30);
        float _t33 = java.lang.Math.abs(_t31);
        return makeRotationLookAlong_rh_degenerate_s57efa25_1_mulAdd(_t19, _t21, _t23, _t24, _t25, _t26, _t27, _t23 * _t27, _t30, _t31, _t32, _t33, _t21 * _t27 + 1.0f, (float) ((double) _t22 * _t25 - (double) _t23 * _t24 + 0.0), (float) ((double) _t21 * _t24 - (double) _t22 * _t26 + 0.0), (float) ((double) _t23 * _t26 - (double) _t21 * _t25 + 0.0), _t32 > _t33 ? _t30 : -_t31);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private static FloatQuat makeRotationLookAlong_rh_degenerate_s57efa25_1_fma(float _t19, float _t21, float _t23, float _t24, float _t25, float _t26, float _t27, float _t29, float _t30, float _t31, float _t32, float _t33, float _t34, float _t36, float _t37, float _t38, float _t46) {
        float _t49 = java.lang.Math.fma(_t36, _t36, java.lang.Math.fma(_t37, _t37, _t38 * _t38));
        float _t51, _t52, _t53, _t55;
        if (_t49 <= _t19 * java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t24, _t24, _t25 * _t25)) * 1.4551915E-11f) {
            if (_t32 > _t33) {
                _t51 = 0.0f;
                _t52 = -_t29;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t29, _t29, _t46 * _t46));
            } else {
                _t51 = _t29;
                _t52 = 0.0f;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t29, _t29, _t46 * _t46));
            }
        } else {
            _t51 = _t36;
            _t52 = _t38;
            _t53 = _t37;
            _t55 = 1.0f / (float) java.lang.Math.sqrt(_t49);
        }
        float _t56 = _t55 * _t51;
        float _t57 = _t55 * _t52;
        float _t59 = _t55 * _t53;
        float _t76 = java.lang.Math.fma(_t57, _t29, _t59 * -_t30);
        return makeRotationLookAlong_rh_degenerate_s57efa25_2_fma(_t21, _t27, _t30, _t31, _t34, _t52, _t53, _t55, _t56, _t57, java.lang.Math.fma(_t55, _t51, _t30), java.lang.Math.fma(_t55, _t51, -_t30), java.lang.Math.fma(_t56, _t30, _t57 * -_t31), java.lang.Math.fma(_t59, _t31, _t56 * -_t29), java.lang.Math.fma(_t23, -_t27, _t76), -_t29 - _t76, java.lang.Math.fma(_t55, _t52, java.lang.Math.fma(-_t56, _t30, java.lang.Math.fma(_t57, _t31, _t34))));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private static FloatQuat makeRotationLookAlong_rh_degenerate_s57efa25_1_mulAdd(float _t19, float _t21, float _t23, float _t24, float _t25, float _t26, float _t27, float _t29, float _t30, float _t31, float _t32, float _t33, float _t34, float _t36, float _t37, float _t38, float _t46) {
        float _t49 = _t36 * _t36 + (_t37 * _t37 + _t38 * _t38);
        float _t51, _t52, _t53, _t55;
        if (_t49 <= _t19 * (_t26 * _t26 + (_t24 * _t24 + _t25 * _t25)) * 1.4551915E-11f) {
            if (_t32 > _t33) {
                _t51 = 0.0f;
                _t52 = -_t29;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(_t29 * _t29 + _t46 * _t46);
            } else {
                _t51 = _t29;
                _t52 = 0.0f;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(_t29 * _t29 + _t46 * _t46);
            }
        } else {
            _t51 = _t36;
            _t52 = _t38;
            _t53 = _t37;
            _t55 = 1.0f / (float) java.lang.Math.sqrt(_t49);
        }
        float _t56 = _t55 * _t51;
        float _t57 = _t55 * _t52;
        float _t59 = _t55 * _t53;
        float _t76 = _t57 * _t29 - _t59 * _t30;
        return makeRotationLookAlong_rh_degenerate_s57efa25_2_mulAdd(_t21, _t27, _t30, _t31, _t34, _t52, _t53, _t55, _t56, _t57, _t55 * _t51 + _t30, _t55 * _t51 - _t30, _t56 * _t30 - _t57 * _t31, _t59 * _t31 - _t56 * _t29, _t76 - _t23 * _t27, -_t29 - _t76, _t55 * _t52 + (_t57 * _t31 + _t34 - _t56 * _t30));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private static FloatQuat makeRotationLookAlong_rh_degenerate_s57efa25_2_fma(float _t21, float _t27, float _t30, float _t31, float _t34, float _t52, float _t53, float _t55, float _t56, float _t57, float _t60, float _t62, float _t72, float _t75, float _t79, float _t80, float _t84) {
        float _t85 = java.lang.Math.fma(_t56, _t30, java.lang.Math.fma(_t57, -_t31, java.lang.Math.fma(_t55, _t52, java.lang.Math.fma(-_t21, _t27, 1.0f))));
        float _t86 = java.lang.Math.fma(_t56, _t30, java.lang.Math.fma(_t57, -_t31, java.lang.Math.fma(_t55, -_t52, _t34)));
        float _t90 = java.lang.Math.fma(-_t21, _t27, java.lang.Math.fma(-_t56, _t30, java.lang.Math.fma(_t57, _t31, java.lang.Math.fma(_t55, -_t52, 1.0f))));
        return makeRotationLookAlong_rh_degenerate_s57efa25_3_fma(_t21, _t27, _t31, _t52, _t55, _t57, _t60, _t62, _t72, _t79, _t80, _t84, _t85, _t86, 0.5f / (float) java.lang.Math.sqrt(_t84), 0.5f / (float) java.lang.Math.sqrt(_t85), 0.5f / (float) java.lang.Math.sqrt(_t86), _t90, 0.5f / (float) java.lang.Math.sqrt(_t90), java.lang.Math.fma(_t55, _t53, _t75), java.lang.Math.fma(-_t55, _t53, _t75));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private static FloatQuat makeRotationLookAlong_rh_degenerate_s57efa25_2_mulAdd(float _t21, float _t27, float _t30, float _t31, float _t34, float _t52, float _t53, float _t55, float _t56, float _t57, float _t60, float _t62, float _t72, float _t75, float _t79, float _t80, float _t84) {
        float _t85 = _t56 * _t30 + (_t55 * _t52 + (1.0f - _t21 * _t27) - _t57 * _t31);
        float _t86 = _t56 * _t30 + (_t34 - _t55 * _t52 - _t57 * _t31);
        float _t90 = _t57 * _t31 + (1.0f - _t55 * _t52) - _t56 * _t30 - _t21 * _t27;
        return makeRotationLookAlong_rh_degenerate_s57efa25_3_mulAdd(_t21, _t27, _t31, _t52, _t55, _t57, _t60, _t62, _t72, _t79, _t80, _t84, _t85, _t86, 0.5f / (float) java.lang.Math.sqrt(_t84), 0.5f / (float) java.lang.Math.sqrt(_t85), 0.5f / (float) java.lang.Math.sqrt(_t86), _t90, 0.5f / (float) java.lang.Math.sqrt(_t90), _t55 * _t53 + _t75, _t75 - _t55 * _t53);
    }

    /**
     * Piece 4 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private static FloatQuat makeRotationLookAlong_rh_degenerate_s57efa25_3_fma(float _t21, float _t27, float _t31, float _t52, float _t55, float _t57, float _t60, float _t62, float _t72, float _t79, float _t80, float _t84, float _t85, float _t86, float _sp3, float _sp0, float _sp1, float _t90, float _sp2, float _t92, float _t93) {
        float _sfx0, _sfx1, _sfx2, _sfx3;
        if (java.lang.Math.fma(_t21, -_t27, java.lang.Math.fma(_t55, _t52, _t72)) > 0.0f) {
            _sfx0 = _sp0 * _t80;
            _sfx1 = _sp0 * _t60;
            _sfx2 = _sp0 * _t93;
            _sfx3 = 0.5f * (float) java.lang.Math.sqrt(_t85);
        } else {
            if (_t57 > Math.max(_t72, -_t31)) {
                _sfx0 = 0.5f * (float) java.lang.Math.sqrt(_t84);
                _sfx1 = _sp3 * _t92;
                _sfx2 = _sp3 * _t62;
                _sfx3 = _sp3 * _t80;
            } else {
                if (_t72 > -_t31) {
                    _sfx0 = _sp1 * _t92;
                    _sfx1 = 0.5f * (float) java.lang.Math.sqrt(_t86);
                    _sfx2 = _sp1 * _t79;
                    _sfx3 = _sp1 * _t60;
                } else {
                    _sfx0 = _sp2 * _t62;
                    _sfx1 = _sp2 * _t79;
                    _sfx2 = 0.5f * (float) java.lang.Math.sqrt(_t90);
                    _sfx3 = _sp2 * _t93;
                }
            }
        }
        return new FloatQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /**
     * Piece 4 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private static FloatQuat makeRotationLookAlong_rh_degenerate_s57efa25_3_mulAdd(float _t21, float _t27, float _t31, float _t52, float _t55, float _t57, float _t60, float _t62, float _t72, float _t79, float _t80, float _t84, float _t85, float _t86, float _sp3, float _sp0, float _sp1, float _t90, float _sp2, float _t92, float _t93) {
        float _sfx0, _sfx1, _sfx2, _sfx3;
        if (_t55 * _t52 + _t72 - _t21 * _t27 > 0.0f) {
            _sfx0 = _sp0 * _t80;
            _sfx1 = _sp0 * _t60;
            _sfx2 = _sp0 * _t93;
            _sfx3 = 0.5f * (float) java.lang.Math.sqrt(_t85);
        } else {
            if (_t57 > Math.max(_t72, -_t31)) {
                _sfx0 = 0.5f * (float) java.lang.Math.sqrt(_t84);
                _sfx1 = _sp3 * _t92;
                _sfx2 = _sp3 * _t62;
                _sfx3 = _sp3 * _t80;
            } else {
                if (_t72 > -_t31) {
                    _sfx0 = _sp1 * _t92;
                    _sfx1 = 0.5f * (float) java.lang.Math.sqrt(_t86);
                    _sfx2 = _sp1 * _t79;
                    _sfx3 = _sp1 * _t60;
                } else {
                    _sfx0 = _sp2 * _t62;
                    _sfx1 = _sp2 * _t79;
                    _sfx2 = 0.5f * (float) java.lang.Math.sqrt(_t90);
                    _sfx3 = _sp2 * _t93;
                }
            }
        }
        return new FloatQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /**
     * Create a view rotation looking along {@code dir} from the origin.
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
     * @return the resulting quaternion
     */
    public static FloatQuat makeRotationLookAlong(Float3 dir, Float3 up, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_lh_fma(dir, up) : makeRotationLookAlong_lh_mulAdd(dir, up); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dir, up) : makeRotationLookAlong_rh_mulAdd(dir, up); }
        }
    }

    /**
     * Create a view rotation looking along ({@code dirX}, {@code dirY}, {@code dirZ}) from the
     * origin.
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
     * @return the resulting quaternion
     */
    public static FloatQuat makeRotationLookAlong(float dirX, float dirY, float dirZ, float upX, float upY, float upZ, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_lh_fma(dirX, dirY, dirZ, upX, upY, upZ) : makeRotationLookAlong_lh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ) : makeRotationLookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ); }
        }
    }

    /**
     * Create a view rotation looking along {@code dir} from the origin.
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
     * @return the resulting quaternion
     */
    public static FloatQuat makeRotationLookAlong(Float3 dir, Float3 up) { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dir, up) : makeRotationLookAlong_rh_mulAdd(dir, up); }

    /**
     * Create a view rotation looking along ({@code dirX}, {@code dirY}, {@code dirZ}) from the
     * origin.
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
     * @return the resulting quaternion
     */
    public static FloatQuat makeRotationLookAlong(float dirX, float dirY, float dirZ, float upX, float upY, float upZ) { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ) : makeRotationLookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ); }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static FloatQuat makeRotationLookAlong_lh_fma(Float3 dir, Float3 up, float epsilon) {
        return makeRotationLookAlong_lh_fma(dir.x(), dir.y(), dir.z(), up.x(), up.y(), up.z(), epsilon);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static FloatQuat makeRotationLookAlong_lh_mulAdd(Float3 dir, Float3 up, float epsilon) {
        return makeRotationLookAlong_lh_mulAdd(dir.x(), dir.y(), dir.z(), up.x(), up.y(), up.z(), epsilon);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static FloatQuat makeRotationLookAlong_lh_fma(float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        float _sp0 = _t7 / _t6;
        if (!(_t6 > 1.1754944E-38f && _t6 < Float.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float _t12 = 1.0f / (float) java.lang.Math.sqrt(_t6);
        float _t21 = java.lang.Math.fma(-dirY, _sp0, upY);
        float _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        float _t23 = java.lang.Math.fma(-dirX, _sp0, upX);
        float _t30 = java.lang.Math.fma(dirZ, _t21, -dirY * _t22);
        float _t31 = java.lang.Math.fma(dirY, _t23, -(dirX * _t21));
        float _t32 = java.lang.Math.fma(dirX, _t22, -(dirZ * _t23));
        float _t35 = java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30));
        if (!(_t35 > java.lang.Math.fma(epsilon + 1.4551915E-11f, java.lang.Math.fma(_t7, _t7, _t35), 1.1754944E-38f))) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float _t39 = 1.0f / (float) java.lang.Math.sqrt(_t35);
        float _t14 = dirX * _t12;
        float _t41 = _t31 * _t39;
        return makeRotationLookAlong_lh_s6268dd16_1_fma(dirY, dirZ, _t12, _t30, _t32, _t39, -dirZ, dirZ * _t12, _t14, dirY * _t12, _t30 * _t39, _t41, _t32 * _t39, java.lang.Math.fma(-_t30, _t39, 1.0f), java.lang.Math.fma(dirX, _t12, _t41), java.lang.Math.fma(_t31, _t39, -_t14));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static FloatQuat makeRotationLookAlong_lh_mulAdd(float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        float _sp0 = _t7 / _t6;
        if (!(_t6 > 1.1754944E-38f && _t6 < Float.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float _t12 = 1.0f / (float) java.lang.Math.sqrt(_t6);
        float _t21 = upY - dirY * _sp0;
        float _t22 = upZ - dirZ * _sp0;
        float _t23 = upX - dirX * _sp0;
        float _t30 = dirZ * _t21 - dirY * _t22;
        float _t31 = dirY * _t23 - dirX * _t21;
        float _t32 = dirX * _t22 - dirZ * _t23;
        float _t35 = _t31 * _t31 + (_t32 * _t32 + _t30 * _t30);
        if (!(_t35 > (epsilon + 1.4551915E-11f) * (_t7 * _t7 + _t35) + 1.1754944E-38f)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float _t39 = 1.0f / (float) java.lang.Math.sqrt(_t35);
        float _t14 = dirX * _t12;
        float _t41 = _t31 * _t39;
        return makeRotationLookAlong_lh_s6268dd16_1_mulAdd(dirY, dirZ, _t12, _t30, _t32, _t39, -dirZ, dirZ * _t12, _t14, dirY * _t12, _t30 * _t39, _t41, _t32 * _t39, 1.0f - _t30 * _t39, dirX * _t12 + _t41, _t31 * _t39 - _t14);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static FloatQuat makeRotationLookAlong_lh_s6268dd16_1_fma(float dirY, float dirZ, float _t12, float _t30, float _t32, float _t39, float _t1, float _t13, float _t14, float _t15, float _t40, float _t41, float _t42, float _t43, float _t44, float _t49) {
        float _t57 = java.lang.Math.fma(_t14, _t42, -(_t15 * _t40));
        float _t59 = java.lang.Math.fma(_t15, _t41, -(_t13 * _t42));
        float _t70 = java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(dirZ, _t12, 1.0f))));
        float _t72 = java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(_t1, _t12, 1.0f))));
        float _t73 = java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, _t43)));
        float _t74 = java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t1, _t12, _t43)));
        return makeRotationLookAlong_lh_s96c6b39a_2_fma(dirZ, _t12, _t30, _t39, _t13, _t40, _t44, _t49, java.lang.Math.fma(_t13, _t40, -(_t14 * _t41)), java.lang.Math.fma(dirY, _t12, _t57), java.lang.Math.fma(dirY, _t12, -_t57), java.lang.Math.fma(_t32, _t39, _t59), java.lang.Math.fma(-_t32, _t39, _t59), _t70, 0.5f / (float) java.lang.Math.sqrt(_t70), _t72, _t73, _t74, 0.5f / (float) java.lang.Math.sqrt(_t73), 0.5f / (float) java.lang.Math.sqrt(_t72), 0.5f / (float) java.lang.Math.sqrt(_t74));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static FloatQuat makeRotationLookAlong_lh_s6268dd16_1_mulAdd(float dirY, float dirZ, float _t12, float _t30, float _t32, float _t39, float _t1, float _t13, float _t14, float _t15, float _t40, float _t41, float _t42, float _t43, float _t44, float _t49) {
        float _t57 = _t14 * _t42 - _t15 * _t40;
        float _t59 = _t15 * _t41 - _t13 * _t42;
        float _t70 = _t13 * _t40 + (_t30 * _t39 + (dirZ * _t12 + 1.0f) - _t14 * _t41);
        float _t72 = _t30 * _t39 + (_t14 * _t41 + (_t1 * _t12 + 1.0f) - _t13 * _t40);
        float _t73 = dirZ * _t12 + (_t14 * _t41 + _t43 - _t13 * _t40);
        float _t74 = _t13 * _t40 + (_t1 * _t12 + _t43 - _t14 * _t41);
        return makeRotationLookAlong_lh_s96c6b39a_2_mulAdd(dirZ, _t12, _t30, _t39, _t13, _t40, _t44, _t49, _t13 * _t40 - _t14 * _t41, dirY * _t12 + _t57, dirY * _t12 - _t57, _t32 * _t39 + _t59, _t59 - _t32 * _t39, _t70, 0.5f / (float) java.lang.Math.sqrt(_t70), _t72, _t73, _t74, 0.5f / (float) java.lang.Math.sqrt(_t73), 0.5f / (float) java.lang.Math.sqrt(_t72), 0.5f / (float) java.lang.Math.sqrt(_t74));
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    private static FloatQuat makeRotationLookAlong_lh_degenerate_fma(float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t0 = unitScale(dirX, dirY, dirZ);
        float _t1 = unitScale(upX, upY, upZ);
        float _t8 = dirZ * _t0;
        float _t9 = dirX * _t0;
        float _t10 = dirY * _t0;
        float _t19 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        float _t21, _t22, _t23, _t24, _t25, _t26, _t27;
        if (_t19 == 0.0f) {
            _t21 = 1.0f;
            _t22 = 0.0f;
            _t23 = 0.0f;
            _t24 = 0.0f;
            _t25 = 1.0f;
            _t26 = 0.0f;
            _t27 = 1.0f;
        } else {
            _t21 = _t8;
            _t22 = _t9;
            _t23 = _t10;
            _t24 = upX * _t1 * 4.2949673E9f;
            _t25 = upY * _t1 * 4.2949673E9f;
            _t26 = upZ * _t1 * 4.2949673E9f;
            _t27 = 1.0f / (float) java.lang.Math.sqrt(_t19);
        }
        float _t30 = _t22 * _t27;
        float _t31 = _t27 * _t21;
        float _t32 = java.lang.Math.abs(_t30);
        float _t33 = java.lang.Math.abs(_t31);
        return makeRotationLookAlong_lh_degenerate_sf46b18a5_1_fma(epsilon, _t19, _t21, _t23, _t24, _t25, _t26, _t27, _t23 * _t27, _t30, _t31, _t32, _t33, java.lang.Math.fma(-_t27, _t21, 1.0f), (float) ((double) _t24 * _t23 - (double) _t25 * _t22 + 0.0), (float) ((double) _t26 * _t22 - (double) _t24 * _t21 + 0.0), (float) ((double) _t25 * _t21 - (double) _t26 * _t23 + 0.0), _t32 > _t33 ? _t30 : -_t31);
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    private static FloatQuat makeRotationLookAlong_lh_degenerate_mulAdd(float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t0 = unitScale(dirX, dirY, dirZ);
        float _t1 = unitScale(upX, upY, upZ);
        float _t8 = dirZ * _t0;
        float _t9 = dirX * _t0;
        float _t10 = dirY * _t0;
        float _t19 = _t8 * _t8 + (_t9 * _t9 + _t10 * _t10);
        float _t21, _t22, _t23, _t24, _t25, _t26, _t27;
        if (_t19 == 0.0f) {
            _t21 = 1.0f;
            _t22 = 0.0f;
            _t23 = 0.0f;
            _t24 = 0.0f;
            _t25 = 1.0f;
            _t26 = 0.0f;
            _t27 = 1.0f;
        } else {
            _t21 = _t8;
            _t22 = _t9;
            _t23 = _t10;
            _t24 = upX * _t1 * 4.2949673E9f;
            _t25 = upY * _t1 * 4.2949673E9f;
            _t26 = upZ * _t1 * 4.2949673E9f;
            _t27 = 1.0f / (float) java.lang.Math.sqrt(_t19);
        }
        float _t30 = _t22 * _t27;
        float _t31 = _t27 * _t21;
        float _t32 = java.lang.Math.abs(_t30);
        float _t33 = java.lang.Math.abs(_t31);
        return makeRotationLookAlong_lh_degenerate_sf46b18a5_1_mulAdd(epsilon, _t19, _t21, _t23, _t24, _t25, _t26, _t27, _t23 * _t27, _t30, _t31, _t32, _t33, 1.0f - _t27 * _t21, (float) ((double) _t24 * _t23 - (double) _t25 * _t22 + 0.0), (float) ((double) _t26 * _t22 - (double) _t24 * _t21 + 0.0), (float) ((double) _t25 * _t21 - (double) _t26 * _t23 + 0.0), _t32 > _t33 ? _t30 : -_t31);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private static FloatQuat makeRotationLookAlong_lh_degenerate_sf46b18a5_1_fma(float epsilon, float _t19, float _t21, float _t23, float _t24, float _t25, float _t26, float _t27, float _t29, float _t30, float _t31, float _t32, float _t33, float _t35, float _t36, float _t37, float _t38, float _t46) {
        float _t49 = java.lang.Math.fma(_t36, _t36, java.lang.Math.fma(_t37, _t37, _t38 * _t38));
        float _t51, _t52, _t53, _t55;
        if (_t49 <= epsilon * _t19 * java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t24, _t24, _t25 * _t25))) {
            if (_t32 > _t33) {
                _t51 = 0.0f;
                _t52 = -_t29;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t29, _t29, _t46 * _t46));
            } else {
                _t51 = _t29;
                _t52 = 0.0f;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t29, _t29, _t46 * _t46));
            }
        } else {
            _t51 = _t36;
            _t52 = _t38;
            _t53 = _t37;
            _t55 = 1.0f / (float) java.lang.Math.sqrt(_t49);
        }
        float _t56 = _t55 * _t51;
        float _t57 = _t55 * _t52;
        float _t59 = _t55 * _t53;
        float _t76 = java.lang.Math.fma(_t59, _t30, -(_t57 * _t29));
        return makeRotationLookAlong_lh_degenerate_s2c1aa5ef_2_fma(_t21, _t27, _t30, _t31, _t35, _t52, _t53, _t55, _t56, _t57, java.lang.Math.fma(_t55, _t51, _t30), java.lang.Math.fma(_t55, _t51, -_t30), java.lang.Math.fma(_t57, _t31, -(_t56 * _t30)), java.lang.Math.fma(_t56, _t29, -(_t59 * _t31)), java.lang.Math.fma(_t23, _t27, _t76), java.lang.Math.fma(_t23, _t27, -_t76), java.lang.Math.fma(_t57, _t31, java.lang.Math.fma(-_t56, _t30, java.lang.Math.fma(_t55, _t52, java.lang.Math.fma(_t27, _t21, 1.0f)))));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private static FloatQuat makeRotationLookAlong_lh_degenerate_sf46b18a5_1_mulAdd(float epsilon, float _t19, float _t21, float _t23, float _t24, float _t25, float _t26, float _t27, float _t29, float _t30, float _t31, float _t32, float _t33, float _t35, float _t36, float _t37, float _t38, float _t46) {
        float _t49 = _t36 * _t36 + (_t37 * _t37 + _t38 * _t38);
        float _t51, _t52, _t53, _t55;
        if (_t49 <= epsilon * _t19 * (_t26 * _t26 + (_t24 * _t24 + _t25 * _t25))) {
            if (_t32 > _t33) {
                _t51 = 0.0f;
                _t52 = -_t29;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(_t29 * _t29 + _t46 * _t46);
            } else {
                _t51 = _t29;
                _t52 = 0.0f;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(_t29 * _t29 + _t46 * _t46);
            }
        } else {
            _t51 = _t36;
            _t52 = _t38;
            _t53 = _t37;
            _t55 = 1.0f / (float) java.lang.Math.sqrt(_t49);
        }
        float _t56 = _t55 * _t51;
        float _t57 = _t55 * _t52;
        float _t59 = _t55 * _t53;
        float _t76 = _t59 * _t30 - _t57 * _t29;
        return makeRotationLookAlong_lh_degenerate_s2c1aa5ef_2_mulAdd(_t21, _t27, _t30, _t31, _t35, _t52, _t53, _t55, _t56, _t57, _t55 * _t51 + _t30, _t55 * _t51 - _t30, _t57 * _t31 - _t56 * _t30, _t56 * _t29 - _t59 * _t31, _t23 * _t27 + _t76, _t23 * _t27 - _t76, _t57 * _t31 + (_t55 * _t52 + (_t27 * _t21 + 1.0f) - _t56 * _t30));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static FloatQuat makeRotationLookAlong_rh_fma(Float3 dir, Float3 up, float epsilon) {
        float dirX = dir.x();
        float dirY = dir.y();
        float dirZ = dir.z();
        float upX = up.x();
        float upY = up.y();
        float upZ = up.z();
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        float _sp0 = _t8 / _t7;
        if (!(_t7 > 1.1754944E-38f && _t7 < Float.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        float _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        float _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        float _t31 = java.lang.Math.fma(dirY, _t22, -(dirZ * _t23));
        float _t32 = java.lang.Math.fma(dirX, _t23, -(dirY * _t24));
        float _t33 = java.lang.Math.fma(dirZ, _t24, -dirX * _t22);
        float _t36 = java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33));
        if (!(_t36 > java.lang.Math.fma(epsilon + 1.4551915E-11f, java.lang.Math.fma(_t8, _t8, _t36), 1.1754944E-38f))) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_rh_s2009b560_1_fma(dirX, dirY, dirZ, 1.0f / (float) java.lang.Math.sqrt(_t7), _t31, _t32, _t33, 1.0f / (float) java.lang.Math.sqrt(_t36), -dirZ);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static FloatQuat makeRotationLookAlong_rh_mulAdd(Float3 dir, Float3 up, float epsilon) {
        float dirX = dir.x();
        float dirY = dir.y();
        float dirZ = dir.z();
        float upX = up.x();
        float upY = up.y();
        float upZ = up.z();
        float _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        float _sp0 = _t8 / _t7;
        if (!(_t7 > 1.1754944E-38f && _t7 < Float.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float _t22 = upZ - dirZ * _sp0;
        float _t23 = upY - dirY * _sp0;
        float _t24 = upX - dirX * _sp0;
        float _t31 = dirY * _t22 - dirZ * _t23;
        float _t32 = dirX * _t23 - dirY * _t24;
        float _t33 = dirZ * _t24 - dirX * _t22;
        float _t36 = _t32 * _t32 + (_t31 * _t31 + _t33 * _t33);
        if (!(_t36 > (epsilon + 1.4551915E-11f) * (_t8 * _t8 + _t36) + 1.1754944E-38f)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_rh_s2009b560_1_mulAdd(dirX, dirY, dirZ, 1.0f / (float) java.lang.Math.sqrt(_t7), _t31, _t32, _t33, 1.0f / (float) java.lang.Math.sqrt(_t36), -dirZ);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static FloatQuat makeRotationLookAlong_rh_fma(float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        float _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        float _sp0 = _t8 / _t7;
        if (!(_t7 > 1.1754944E-38f && _t7 < Float.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        float _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        float _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        float _t31 = java.lang.Math.fma(dirY, _t22, -(dirZ * _t23));
        float _t32 = java.lang.Math.fma(dirX, _t23, -(dirY * _t24));
        float _t33 = java.lang.Math.fma(dirZ, _t24, -dirX * _t22);
        float _t36 = java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33));
        if (!(_t36 > java.lang.Math.fma(epsilon + 1.4551915E-11f, java.lang.Math.fma(_t8, _t8, _t36), 1.1754944E-38f))) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_rh_s2009b560_1_fma(dirX, dirY, dirZ, 1.0f / (float) java.lang.Math.sqrt(_t7), _t31, _t32, _t33, 1.0f / (float) java.lang.Math.sqrt(_t36), -dirZ);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static FloatQuat makeRotationLookAlong_rh_mulAdd(float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        float _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        float _sp0 = _t8 / _t7;
        if (!(_t7 > 1.1754944E-38f && _t7 < Float.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        float _t22 = upZ - dirZ * _sp0;
        float _t23 = upY - dirY * _sp0;
        float _t24 = upX - dirX * _sp0;
        float _t31 = dirY * _t22 - dirZ * _t23;
        float _t32 = dirX * _t23 - dirY * _t24;
        float _t33 = dirZ * _t24 - dirX * _t22;
        float _t36 = _t32 * _t32 + (_t31 * _t31 + _t33 * _t33);
        if (!(_t36 > (epsilon + 1.4551915E-11f) * (_t8 * _t8 + _t36) + 1.1754944E-38f)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_rh_s2009b560_1_mulAdd(dirX, dirY, dirZ, 1.0f / (float) java.lang.Math.sqrt(_t7), _t31, _t32, _t33, 1.0f / (float) java.lang.Math.sqrt(_t36), -dirZ);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static FloatQuat makeRotationLookAlong_rh_s2009b560_1_fma(float dirX, float dirY, float dirZ, float _t13, float _t31, float _t32, float _t33, float _t40, float _t0) {
        float _t14 = dirX * _t13;
        float _t15 = dirZ * _t13;
        float _t16 = dirY * _t13;
        float _t17 = java.lang.Math.fma(dirZ, _t13, 1.0f);
        float _t41 = _t32 * _t40;
        float _t42 = _t31 * _t40;
        float _t43 = _t33 * _t40;
        float _t58 = java.lang.Math.fma(_t16, _t42, -_t14 * _t43);
        float _t59 = java.lang.Math.fma(_t15, _t43, -_t16 * _t41);
        float _t71 = java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, _t17)));
        float _t72 = java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t0, _t13, 1.0f))));
        float _t73 = java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(-_t31, _t40, _t17)));
        return makeRotationLookAlong_rh_s2009b560_2_fma(_t13, _t31, _t40, _t0, _t15, _t42, java.lang.Math.fma(dirX, _t13, _t41), java.lang.Math.fma(_t32, _t40, -_t14), java.lang.Math.fma(_t14, _t41, -_t15 * _t42), java.lang.Math.fma(-dirY, _t13, _t58), -_t16 - _t58, java.lang.Math.fma(_t33, _t40, _t59), java.lang.Math.fma(-_t33, _t40, _t59), _t71, _t72, _t73, 0.5f / (float) java.lang.Math.sqrt(_t71), 0.5f / (float) java.lang.Math.sqrt(_t72), 0.5f / (float) java.lang.Math.sqrt(_t73), java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, java.lang.Math.fma(-_t31, _t40, 1.0f)))));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static FloatQuat makeRotationLookAlong_rh_s2009b560_1_mulAdd(float dirX, float dirY, float dirZ, float _t13, float _t31, float _t32, float _t33, float _t40, float _t0) {
        float _t14 = dirX * _t13;
        float _t15 = dirZ * _t13;
        float _t16 = dirY * _t13;
        float _t17 = dirZ * _t13 + 1.0f;
        float _t41 = _t32 * _t40;
        float _t42 = _t31 * _t40;
        float _t43 = _t33 * _t40;
        float _t58 = _t16 * _t42 - _t14 * _t43;
        float _t59 = _t15 * _t43 - _t16 * _t41;
        float _t71 = _t31 * _t40 + (_t15 * _t42 + _t17 - _t14 * _t41);
        float _t72 = _t14 * _t41 + (_t31 * _t40 + (_t0 * _t13 + 1.0f) - _t15 * _t42);
        float _t73 = _t14 * _t41 + (_t17 - _t31 * _t40 - _t15 * _t42);
        return makeRotationLookAlong_rh_s2009b560_2_mulAdd(_t13, _t31, _t40, _t0, _t15, _t42, dirX * _t13 + _t41, _t32 * _t40 - _t14, _t14 * _t41 - _t15 * _t42, _t58 - dirY * _t13, -_t16 - _t58, _t33 * _t40 + _t59, _t59 - _t33 * _t40, _t71, _t72, _t73, 0.5f / (float) java.lang.Math.sqrt(_t71), 0.5f / (float) java.lang.Math.sqrt(_t72), 0.5f / (float) java.lang.Math.sqrt(_t73), _t0 * _t13 + (_t15 * _t42 + (1.0f - _t31 * _t40) - _t14 * _t41));
    }

    /** Piece 3 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static FloatQuat makeRotationLookAlong_rh_s2009b560_2_fma(float _t13, float _t31, float _t40, float _t0, float _t15, float _t42, float _t45, float _t49, float _t57, float _t63, float _t64, float _t67, float _t68, float _t71, float _t72, float _t73, float _sp4, float _sp1, float _sp2, float _t77) {
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t77);
        float _sfx0, _sfx1, _sfx2, _sfx3;
        if (java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t31, _t40, _t57)) > 0.0f) {
            _sfx0 = _sp1 * _t64;
            _sfx1 = _sp1 * _t45;
            _sfx2 = _sp1 * _t68;
            _sfx3 = 0.5f * (float) java.lang.Math.sqrt(_t72);
        } else {
            if (_t42 > Math.max(_t57, -_t15)) {
                _sfx0 = 0.5f * (float) java.lang.Math.sqrt(_t71);
                _sfx1 = _sp4 * _t67;
                _sfx2 = _sp4 * _t49;
                _sfx3 = _sp4 * _t64;
            } else {
                if (_t57 > -_t15) {
                    _sfx0 = _sp2 * _t67;
                    _sfx1 = 0.5f * (float) java.lang.Math.sqrt(_t73);
                    _sfx2 = _sp2 * _t63;
                    _sfx3 = _sp2 * _t45;
                } else {
                    _sfx0 = _sp3 * _t49;
                    _sfx1 = _sp3 * _t63;
                    _sfx2 = 0.5f * (float) java.lang.Math.sqrt(_t77);
                    _sfx3 = _sp3 * _t68;
                }
            }
        }
        return new FloatQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /** Piece 3 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static FloatQuat makeRotationLookAlong_rh_s2009b560_2_mulAdd(float _t13, float _t31, float _t40, float _t0, float _t15, float _t42, float _t45, float _t49, float _t57, float _t63, float _t64, float _t67, float _t68, float _t71, float _t72, float _t73, float _sp4, float _sp1, float _sp2, float _t77) {
        float _sp3 = 0.5f / (float) java.lang.Math.sqrt(_t77);
        float _sfx0, _sfx1, _sfx2, _sfx3;
        if (_t0 * _t13 + (_t31 * _t40 + _t57) > 0.0f) {
            _sfx0 = _sp1 * _t64;
            _sfx1 = _sp1 * _t45;
            _sfx2 = _sp1 * _t68;
            _sfx3 = 0.5f * (float) java.lang.Math.sqrt(_t72);
        } else {
            if (_t42 > Math.max(_t57, -_t15)) {
                _sfx0 = 0.5f * (float) java.lang.Math.sqrt(_t71);
                _sfx1 = _sp4 * _t67;
                _sfx2 = _sp4 * _t49;
                _sfx3 = _sp4 * _t64;
            } else {
                if (_t57 > -_t15) {
                    _sfx0 = _sp2 * _t67;
                    _sfx1 = 0.5f * (float) java.lang.Math.sqrt(_t73);
                    _sfx2 = _sp2 * _t63;
                    _sfx3 = _sp2 * _t45;
                } else {
                    _sfx0 = _sp3 * _t49;
                    _sfx1 = _sp3 * _t63;
                    _sfx2 = 0.5f * (float) java.lang.Math.sqrt(_t77);
                    _sfx3 = _sp3 * _t68;
                }
            }
        }
        return new FloatQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    private static FloatQuat makeRotationLookAlong_rh_degenerate_fma(float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t0 = unitScale(dirX, dirY, dirZ);
        float _t1 = unitScale(upX, upY, upZ);
        float _t8 = dirZ * _t0;
        float _t9 = dirX * _t0;
        float _t10 = dirY * _t0;
        float _t19 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        float _t21, _t22, _t23, _t24, _t25, _t26, _t27;
        if (_t19 == 0.0f) {
            _t21 = -1.0f;
            _t22 = 0.0f;
            _t23 = 0.0f;
            _t24 = 0.0f;
            _t25 = 1.0f;
            _t26 = 0.0f;
            _t27 = 1.0f;
        } else {
            _t21 = _t8;
            _t22 = _t9;
            _t23 = _t10;
            _t24 = upX * _t1 * 4.2949673E9f;
            _t25 = upY * _t1 * 4.2949673E9f;
            _t26 = upZ * _t1 * 4.2949673E9f;
            _t27 = 1.0f / (float) java.lang.Math.sqrt(_t19);
        }
        float _t30 = _t22 * _t27;
        float _t31 = _t21 * _t27;
        float _t32 = java.lang.Math.abs(_t30);
        float _t33 = java.lang.Math.abs(_t31);
        return makeRotationLookAlong_rh_degenerate_s65a2e42b_1_fma(epsilon, _t19, _t21, _t23, _t24, _t25, _t26, _t27, _t23 * _t27, _t30, _t31, _t32, _t33, java.lang.Math.fma(_t21, _t27, 1.0f), (float) ((double) _t22 * _t25 - (double) _t23 * _t24 + 0.0), (float) ((double) _t21 * _t24 - (double) _t22 * _t26 + 0.0), (float) ((double) _t23 * _t26 - (double) _t21 * _t25 + 0.0), _t32 > _t33 ? _t30 : -_t31);
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    private static FloatQuat makeRotationLookAlong_rh_degenerate_mulAdd(float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) {
        float _t0 = unitScale(dirX, dirY, dirZ);
        float _t1 = unitScale(upX, upY, upZ);
        float _t8 = dirZ * _t0;
        float _t9 = dirX * _t0;
        float _t10 = dirY * _t0;
        float _t19 = _t8 * _t8 + (_t9 * _t9 + _t10 * _t10);
        float _t21, _t22, _t23, _t24, _t25, _t26, _t27;
        if (_t19 == 0.0f) {
            _t21 = -1.0f;
            _t22 = 0.0f;
            _t23 = 0.0f;
            _t24 = 0.0f;
            _t25 = 1.0f;
            _t26 = 0.0f;
            _t27 = 1.0f;
        } else {
            _t21 = _t8;
            _t22 = _t9;
            _t23 = _t10;
            _t24 = upX * _t1 * 4.2949673E9f;
            _t25 = upY * _t1 * 4.2949673E9f;
            _t26 = upZ * _t1 * 4.2949673E9f;
            _t27 = 1.0f / (float) java.lang.Math.sqrt(_t19);
        }
        float _t30 = _t22 * _t27;
        float _t31 = _t21 * _t27;
        float _t32 = java.lang.Math.abs(_t30);
        float _t33 = java.lang.Math.abs(_t31);
        return makeRotationLookAlong_rh_degenerate_s65a2e42b_1_mulAdd(epsilon, _t19, _t21, _t23, _t24, _t25, _t26, _t27, _t23 * _t27, _t30, _t31, _t32, _t33, _t21 * _t27 + 1.0f, (float) ((double) _t22 * _t25 - (double) _t23 * _t24 + 0.0), (float) ((double) _t21 * _t24 - (double) _t22 * _t26 + 0.0), (float) ((double) _t23 * _t26 - (double) _t21 * _t25 + 0.0), _t32 > _t33 ? _t30 : -_t31);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private static FloatQuat makeRotationLookAlong_rh_degenerate_s65a2e42b_1_fma(float epsilon, float _t19, float _t21, float _t23, float _t24, float _t25, float _t26, float _t27, float _t29, float _t30, float _t31, float _t32, float _t33, float _t34, float _t36, float _t37, float _t38, float _t46) {
        float _t49 = java.lang.Math.fma(_t36, _t36, java.lang.Math.fma(_t37, _t37, _t38 * _t38));
        float _t51, _t52, _t53, _t55;
        if (_t49 <= epsilon * _t19 * java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t24, _t24, _t25 * _t25))) {
            if (_t32 > _t33) {
                _t51 = 0.0f;
                _t52 = -_t29;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t29, _t29, _t46 * _t46));
            } else {
                _t51 = _t29;
                _t52 = 0.0f;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(_t29, _t29, _t46 * _t46));
            }
        } else {
            _t51 = _t36;
            _t52 = _t38;
            _t53 = _t37;
            _t55 = 1.0f / (float) java.lang.Math.sqrt(_t49);
        }
        float _t56 = _t55 * _t51;
        float _t57 = _t55 * _t52;
        float _t59 = _t55 * _t53;
        float _t76 = java.lang.Math.fma(_t57, _t29, _t59 * -_t30);
        return makeRotationLookAlong_rh_degenerate_s57efa25_2_fma(_t21, _t27, _t30, _t31, _t34, _t52, _t53, _t55, _t56, _t57, java.lang.Math.fma(_t55, _t51, _t30), java.lang.Math.fma(_t55, _t51, -_t30), java.lang.Math.fma(_t56, _t30, _t57 * -_t31), java.lang.Math.fma(_t59, _t31, _t56 * -_t29), java.lang.Math.fma(_t23, -_t27, _t76), -_t29 - _t76, java.lang.Math.fma(_t55, _t52, java.lang.Math.fma(-_t56, _t30, java.lang.Math.fma(_t57, _t31, _t34))));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private static FloatQuat makeRotationLookAlong_rh_degenerate_s65a2e42b_1_mulAdd(float epsilon, float _t19, float _t21, float _t23, float _t24, float _t25, float _t26, float _t27, float _t29, float _t30, float _t31, float _t32, float _t33, float _t34, float _t36, float _t37, float _t38, float _t46) {
        float _t49 = _t36 * _t36 + (_t37 * _t37 + _t38 * _t38);
        float _t51, _t52, _t53, _t55;
        if (_t49 <= epsilon * _t19 * (_t26 * _t26 + (_t24 * _t24 + _t25 * _t25))) {
            if (_t32 > _t33) {
                _t51 = 0.0f;
                _t52 = -_t29;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(_t29 * _t29 + _t46 * _t46);
            } else {
                _t51 = _t29;
                _t52 = 0.0f;
                _t53 = _t46;
                _t55 = 1.0f / (float) java.lang.Math.sqrt(_t29 * _t29 + _t46 * _t46);
            }
        } else {
            _t51 = _t36;
            _t52 = _t38;
            _t53 = _t37;
            _t55 = 1.0f / (float) java.lang.Math.sqrt(_t49);
        }
        float _t56 = _t55 * _t51;
        float _t57 = _t55 * _t52;
        float _t59 = _t55 * _t53;
        float _t76 = _t57 * _t29 - _t59 * _t30;
        return makeRotationLookAlong_rh_degenerate_s57efa25_2_mulAdd(_t21, _t27, _t30, _t31, _t34, _t52, _t53, _t55, _t56, _t57, _t55 * _t51 + _t30, _t55 * _t51 - _t30, _t56 * _t30 - _t57 * _t31, _t59 * _t31 - _t56 * _t29, _t76 - _t23 * _t27, -_t29 - _t76, _t55 * _t52 + (_t57 * _t31 + _t34 - _t56 * _t30));
    }

    /**
     * Create a view rotation looking along {@code dir} from the origin.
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
     *        place of {@code up}); the overload without it uses {@code 2^-36}
     * @param handedness the handedness of the coordinate system to map into
     * @return the resulting quaternion
     */
    public static FloatQuat makeRotationLookAlong(Float3 dir, Float3 up, float epsilon, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_lh_fma(dir, up, epsilon) : makeRotationLookAlong_lh_mulAdd(dir, up, epsilon); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dir, up, epsilon) : makeRotationLookAlong_rh_mulAdd(dir, up, epsilon); }
        }
    }

    /**
     * Create a view rotation looking along ({@code dirX}, {@code dirY}, {@code dirZ}) from the
     * origin.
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
     *        place of {@code up}); the overload without it uses {@code 2^-36}
     * @param handedness the handedness of the coordinate system to map into
     * @return the resulting quaternion
     */
    public static FloatQuat makeRotationLookAlong(float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_lh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon) : makeRotationLookAlong_lh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon) : makeRotationLookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon); }
        }
    }

    /**
     * Create a view rotation looking along {@code dir} from the origin.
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
     *        place of {@code up}); the overload without it uses {@code 2^-36}
     * @return the resulting quaternion
     */
    public static FloatQuat makeRotationLookAlong(Float3 dir, Float3 up, float epsilon) { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dir, up, epsilon) : makeRotationLookAlong_rh_mulAdd(dir, up, epsilon); }

    /**
     * Create a view rotation looking along ({@code dirX}, {@code dirY}, {@code dirZ}) from the
     * origin.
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
     *        place of {@code up}); the overload without it uses {@code 2^-36}
     * @return the resulting quaternion
     */
    public static FloatQuat makeRotationLookAlong(float dirX, float dirY, float dirZ, float upX, float upY, float upZ, float epsilon) { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon) : makeRotationLookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon); }

    /**
     * Create the rotation that maps {@code fromDir} onto {@code toDir} (for opposite vectors an
     * arbitrary perpendicular rotation axis is chosen).
     * <p>
     * The half-vector form stays accurate for nearly antiparallel inputs down to the 180-degree
     * fallback, which is taken when {@code 1 + dot(fromDir, toDir)} is no larger than {@code 6e-8}
     * (about 3.5e-4 radians, 0.02 degrees, from opposite); only there is the perpendicular axis
     * chosen arbitrarily, and the result is then off by at most that angle.
     * <p>
     * Valid input: {@code fromDir} must have unit length; {@code toDir} must have unit length.
     *
     * @param fromDir the direction to rotate from (must be a unit vector)
     * @param toDir the direction to rotate onto (must be a unit vector)
     * @return the resulting quaternion
     */
    public static FloatQuat makeRotationTo(Float3 fromDir, Float3 toDir) {
        return makeRotationTo(fromDir.x(), fromDir.y(), fromDir.z(), toDir.x(), toDir.y(), toDir.z());
    }

    /**
     * Create the rotation that maps ({@code fromDirX}, {@code fromDirY}, {@code fromDirZ}) onto
     * ({@code toDirX}, {@code toDirY}, {@code toDirZ}) (for opposite vectors an arbitrary
     * perpendicular rotation axis is chosen).
     * <p>
     * The half-vector form stays accurate for nearly antiparallel inputs down to the 180-degree
     * fallback, which is taken when {@code 1 + dot(fromDir, toDir)} is no larger than {@code 6e-8}
     * (about 3.5e-4 radians, 0.02 degrees, from opposite); only there is the perpendicular axis
     * chosen arbitrarily, and the result is then off by at most that angle.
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
     * @return the resulting quaternion
     */
    public static FloatQuat makeRotationTo(float fromDirX, float fromDirY, float fromDirZ, float toDirX, float toDirY, float toDirZ) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeRotationTo_mulAdd(fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ);
        float _t0 = java.lang.Math.abs(fromDirX);
        float _t1 = java.lang.Math.abs(fromDirZ);
        float _t3 = fromDirZ + toDirZ;
        float _t4 = fromDirX + toDirX;
        float _t5 = fromDirY + toDirY;
        float _t13 = _t0 > _t1 ? -fromDirX : fromDirZ;
        float _t14 = java.lang.Math.fma(fromDirX, _t5, -(fromDirY * _t4));
        float _t15 = java.lang.Math.fma(fromDirY, _t3, -(fromDirZ * _t5));
        float _t16 = java.lang.Math.fma(fromDirZ, _t4, -(fromDirX * _t3));
        float _t23 = 0.5f * java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5));
        float _t26 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t14, _t14, java.lang.Math.fma(_t15, _t15, _t16 * _t16)));
        float _t27 = _t26 > _t23 ? _t23 : 0.0f;
        float _t29 = 1.0f / (float) java.lang.Math.sqrt(_t27 > 6.0E-8f ? _t26 : java.lang.Math.fma(fromDirY, fromDirY, _t13 * _t13));
        if (_t27 > 6.0E-8f) {
            return new FloatQuat(_t29 * _t15, _t29 * _t16, _t29 * _t14, _t29 * _t27);
        } else {
            if (_t0 > _t1) {
                return new FloatQuat(_t29 * fromDirY, _t29 * _t13, 0.0f, 0.0f);
            } else {
                return new FloatQuat(0.0f, _t29 * _t13, _t29 * -fromDirY, 0.0f);
            }
        }
    }

    /** {@code makeRotationTo} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static FloatQuat makeRotationTo_mulAdd(float fromDirX, float fromDirY, float fromDirZ, float toDirX, float toDirY, float toDirZ) {
        float _t0 = java.lang.Math.abs(fromDirX);
        float _t1 = java.lang.Math.abs(fromDirZ);
        float _t3 = fromDirZ + toDirZ;
        float _t4 = fromDirX + toDirX;
        float _t5 = fromDirY + toDirY;
        float _t13 = _t0 > _t1 ? -fromDirX : fromDirZ;
        float _t14 = fromDirX * _t5 - fromDirY * _t4;
        float _t15 = fromDirY * _t3 - fromDirZ * _t5;
        float _t16 = fromDirZ * _t4 - fromDirX * _t3;
        float _t23 = 0.5f * (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5));
        float _t26 = _t23 * _t23 + (_t14 * _t14 + (_t15 * _t15 + _t16 * _t16));
        float _t27 = _t26 > _t23 ? _t23 : 0.0f;
        float _t29 = 1.0f / (float) java.lang.Math.sqrt(_t27 > 6.0E-8f ? _t26 : fromDirY * fromDirY + _t13 * _t13);
        if (_t27 > 6.0E-8f) {
            return new FloatQuat(_t29 * _t15, _t29 * _t16, _t29 * _t14, _t29 * _t27);
        } else {
            if (_t0 > _t1) {
                return new FloatQuat(_t29 * fromDirY, _t29 * _t13, 0.0f, 0.0f);
            } else {
                return new FloatQuat(0.0f, _t29 * _t13, _t29 * -fromDirY, 0.0f);
            }
        }
    }

    /**
     * Create the rotation that maps {@code fromDir} onto {@code toDir} (for opposite vectors an
     * arbitrary perpendicular rotation axis is chosen).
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
     *        without it uses {@code 6e-8}
     * @return the resulting quaternion
     */
    public static FloatQuat makeRotationTo(Float3 fromDir, Float3 toDir, float epsilon) {
        return makeRotationTo(fromDir.x(), fromDir.y(), fromDir.z(), toDir.x(), toDir.y(), toDir.z(), epsilon);
    }

    /**
     * Create the rotation that maps ({@code fromDirX}, {@code fromDirY}, {@code fromDirZ}) onto
     * ({@code toDirX}, {@code toDirY}, {@code toDirZ}) (for opposite vectors an arbitrary
     * perpendicular rotation axis is chosen).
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
     *        without it uses {@code 6e-8}
     * @return the resulting quaternion
     */
    public static FloatQuat makeRotationTo(float fromDirX, float fromDirY, float fromDirZ, float toDirX, float toDirY, float toDirZ, float epsilon) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeRotationTo_mulAdd(fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ, epsilon);
        float _t0 = java.lang.Math.abs(fromDirX);
        float _t1 = java.lang.Math.abs(fromDirZ);
        float _t3 = fromDirZ + toDirZ;
        float _t4 = fromDirX + toDirX;
        float _t5 = fromDirY + toDirY;
        float _t13 = _t0 > _t1 ? -fromDirX : fromDirZ;
        float _t14 = java.lang.Math.fma(fromDirX, _t5, -(fromDirY * _t4));
        float _t15 = java.lang.Math.fma(fromDirY, _t3, -(fromDirZ * _t5));
        float _t16 = java.lang.Math.fma(fromDirZ, _t4, -(fromDirX * _t3));
        float _t23 = 0.5f * java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5));
        float _t26 = java.lang.Math.fma(_t23, _t23, java.lang.Math.fma(_t14, _t14, java.lang.Math.fma(_t15, _t15, _t16 * _t16)));
        float _t27 = _t26 > _t23 ? _t23 : 0.0f;
        float _t29 = 1.0f / (float) java.lang.Math.sqrt(_t27 > epsilon ? _t26 : java.lang.Math.fma(fromDirY, fromDirY, _t13 * _t13));
        if (_t27 > epsilon) {
            return new FloatQuat(_t29 * _t15, _t29 * _t16, _t29 * _t14, _t29 * _t27);
        } else {
            if (_t0 > _t1) {
                return new FloatQuat(_t29 * fromDirY, _t29 * _t13, 0.0f, 0.0f);
            } else {
                return new FloatQuat(0.0f, _t29 * _t13, _t29 * -fromDirY, 0.0f);
            }
        }
    }

    /** {@code makeRotationTo} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static FloatQuat makeRotationTo_mulAdd(float fromDirX, float fromDirY, float fromDirZ, float toDirX, float toDirY, float toDirZ, float epsilon) {
        float _t0 = java.lang.Math.abs(fromDirX);
        float _t1 = java.lang.Math.abs(fromDirZ);
        float _t3 = fromDirZ + toDirZ;
        float _t4 = fromDirX + toDirX;
        float _t5 = fromDirY + toDirY;
        float _t13 = _t0 > _t1 ? -fromDirX : fromDirZ;
        float _t14 = fromDirX * _t5 - fromDirY * _t4;
        float _t15 = fromDirY * _t3 - fromDirZ * _t5;
        float _t16 = fromDirZ * _t4 - fromDirX * _t3;
        float _t23 = 0.5f * (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5));
        float _t26 = _t23 * _t23 + (_t14 * _t14 + (_t15 * _t15 + _t16 * _t16));
        float _t27 = _t26 > _t23 ? _t23 : 0.0f;
        float _t29 = 1.0f / (float) java.lang.Math.sqrt(_t27 > epsilon ? _t26 : fromDirY * fromDirY + _t13 * _t13);
        if (_t27 > epsilon) {
            return new FloatQuat(_t29 * _t15, _t29 * _t16, _t29 * _t14, _t29 * _t27);
        } else {
            if (_t0 > _t1) {
                return new FloatQuat(_t29 * fromDirY, _t29 * _t13, 0.0f, 0.0f);
            } else {
                return new FloatQuat(0.0f, _t29 * _t13, _t29 * -fromDirY, 0.0f);
            }
        }
    }

    /**
     * Create a rotation of {@code angle} radians about the X axis.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return the resulting quaternion
     */
    public static FloatQuat makeRotationX(float angle) {
        float _t0 = 0.5f * angle;
        return new FloatQuat(Math.sinWithCos(_t0), 0.0f, 0.0f, Math.cosWithSin(_t0));
    }

    /**
     * Create a rotation of {@code angleX}, {@code angleY} and {@code angleZ} radians about the X, Y
     * and Z axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rx * Ry * Rz}, so a vector is rotated about the fixed Z axis first,
     * then Y, then X).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @return the resulting quaternion
     */
    public static FloatQuat makeRotationXYZ(float angleX, float angleY, float angleZ) {
        if (org.joml2.internal.FmaSwitch.ON) {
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
            return new FloatQuat(java.lang.Math.fma(_t9, _t5, _t10 * _t8), java.lang.Math.fma(_t10, _t5, _t9 * -_t8), java.lang.Math.fma(_t11, _t5, _t12 * _t8), java.lang.Math.fma(_t12, _t5, _t11 * -_t8));
        } else {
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
            return new FloatQuat(_t9 * _t5 + _t10 * _t8, _t10 * _t5 - _t9 * _t8, _t11 * _t5 + _t12 * _t8, _t12 * _t5 - _t11 * _t8);
        }
    }

    /**
     * Create a rotation of {@code angleX}, {@code angleZ} and {@code angleY} radians about the X, Z
     * and Y axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rx * Rz * Ry}, so a vector is rotated about the fixed Y axis first,
     * then Z, then X).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @return the resulting quaternion
     */
    public static FloatQuat makeRotationXZY(float angleX, float angleZ, float angleY) {
        if (org.joml2.internal.FmaSwitch.ON) {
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
            return new FloatQuat(java.lang.Math.fma(_t9, _t5, -(_t10 * _t8)), java.lang.Math.fma(_t11, _t8, -(_t12 * _t5)), java.lang.Math.fma(_t9, _t8, _t10 * _t5), java.lang.Math.fma(_t12, _t8, _t11 * _t5));
        } else {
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
            return new FloatQuat(_t9 * _t5 - _t10 * _t8, _t11 * _t8 - _t12 * _t5, _t9 * _t8 + _t10 * _t5, _t12 * _t8 + _t11 * _t5);
        }
    }

    /**
     * Create a rotation of {@code angle} radians about the Y axis.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return the resulting quaternion
     */
    public static FloatQuat makeRotationY(float angle) {
        float _t0 = 0.5f * angle;
        return new FloatQuat(0.0f, Math.sinWithCos(_t0), 0.0f, Math.cosWithSin(_t0));
    }

    /**
     * Create a rotation of {@code angleY}, {@code angleX} and {@code angleZ} radians about the Y, X
     * and Z axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Ry * Rx * Rz}, so a vector is rotated about the fixed Z axis first,
     * then X, then Y).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @return the resulting quaternion
     */
    public static FloatQuat makeRotationYXZ(float angleY, float angleX, float angleZ) {
        if (org.joml2.internal.FmaSwitch.ON) {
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
            return new FloatQuat(java.lang.Math.fma(_t9, _t5, _t10 * _t8), java.lang.Math.fma(_t10, _t5, -(_t9 * _t8)), java.lang.Math.fma(_t11, _t8, -(_t12 * _t5)), java.lang.Math.fma(_t12, _t8, _t11 * _t5));
        } else {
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
            return new FloatQuat(_t9 * _t5 + _t10 * _t8, _t10 * _t5 - _t9 * _t8, _t11 * _t8 - _t12 * _t5, _t12 * _t8 + _t11 * _t5);
        }
    }

    /**
     * Create a rotation of {@code angleY}, {@code angleZ} and {@code angleX} radians about the Y, Z
     * and X axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Ry * Rz * Rx}, so a vector is rotated about the fixed X axis first,
     * then Z, then Y).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleX the angle in radians to rotate about the X axis
     * @return the resulting quaternion
     */
    public static FloatQuat makeRotationYZX(float angleY, float angleZ, float angleX) {
        if (org.joml2.internal.FmaSwitch.ON) {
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
            return new FloatQuat(java.lang.Math.fma(_t9, _t5, _t10 * _t8), java.lang.Math.fma(_t11, _t5, _t12 * _t8), java.lang.Math.fma(_t12, _t5, _t11 * -_t8), java.lang.Math.fma(_t10, _t5, _t9 * -_t8));
        } else {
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
            return new FloatQuat(_t9 * _t5 + _t10 * _t8, _t11 * _t5 + _t12 * _t8, _t12 * _t5 - _t11 * _t8, _t10 * _t5 - _t9 * _t8);
        }
    }

    /**
     * Create a rotation of {@code angle} radians about the Z axis.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return the resulting quaternion
     */
    public static FloatQuat makeRotationZ(float angle) {
        float _t0 = 0.5f * angle;
        return new FloatQuat(0.0f, 0.0f, Math.sinWithCos(_t0), Math.cosWithSin(_t0));
    }

    /**
     * Create a rotation of {@code angleZ}, {@code angleX} and {@code angleY} radians about the Z, X
     * and Y axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rz * Rx * Ry}, so a vector is rotated about the fixed Y axis first,
     * then X, then Z).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @return the resulting quaternion
     */
    public static FloatQuat makeRotationZXY(float angleZ, float angleX, float angleY) {
        if (org.joml2.internal.FmaSwitch.ON) {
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
            return new FloatQuat(java.lang.Math.fma(_t9, _t5, _t10 * -_t8), java.lang.Math.fma(_t11, _t5, _t12 * _t8), java.lang.Math.fma(_t9, _t8, _t10 * _t5), java.lang.Math.fma(_t12, _t5, _t11 * -_t8));
        } else {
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
            return new FloatQuat(_t9 * _t5 - _t10 * _t8, _t11 * _t5 + _t12 * _t8, _t9 * _t8 + _t10 * _t5, _t12 * _t5 - _t11 * _t8);
        }
    }

    /**
     * Create a rotation of {@code angleZ}, {@code angleY} and {@code angleX} radians about the Z, Y
     * and X axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rz * Ry * Rx}, so a vector is rotated about the fixed X axis first,
     * then Y, then Z).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleX the angle in radians to rotate about the X axis
     * @return the resulting quaternion
     */
    public static FloatQuat makeRotationZYX(float angleZ, float angleY, float angleX) {
        if (org.joml2.internal.FmaSwitch.ON) {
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
            return new FloatQuat(java.lang.Math.fma(_t9, _t5, -(_t10 * _t8)), java.lang.Math.fma(_t11, _t8, _t12 * _t5), java.lang.Math.fma(_t12, _t8, -(_t11 * _t5)), java.lang.Math.fma(_t10, _t5, _t9 * _t8));
        } else {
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
            return new FloatQuat(_t9 * _t5 - _t10 * _t8, _t11 * _t8 + _t12 * _t5, _t12 * _t8 - _t11 * _t5, _t10 * _t5 + _t9 * _t8);
        }
    }

    /**
     * Pre-multiply a rotation of {@code angle} radians about the X axis onto this quaternion.
     * <p>
     * The result is {@code R * Q}, where {@code Q} is this quaternion and {@code R} is the
     * rotation. In {@code R * Q * v}, {@code R} acts last.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return the resulting quaternion
     */
    public FloatQuat preRotateX(float angle) {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t0 = 0.5f * angle;
            float _t1 = Math.cosWithSin(_t0);
            float _t2 = Math.sinWithCos(_t0);
            return new FloatQuat(java.lang.Math.fma(this.x, _t1, this.w * _t2), java.lang.Math.fma(this.y, _t1, -(this.z * _t2)), java.lang.Math.fma(this.y, _t2, this.z * _t1), java.lang.Math.fma(this.w, _t1, -(this.x * _t2)));
        } else {
            float _t0 = 0.5f * angle;
            float _t1 = Math.cosWithSin(_t0);
            float _t2 = Math.sinWithCos(_t0);
            return new FloatQuat(this.x * _t1 + this.w * _t2, this.y * _t1 - this.z * _t2, this.y * _t2 + this.z * _t1, this.w * _t1 - this.x * _t2);
        }
    }

    /**
     * Pre-multiply a rotation of {@code angle} radians about the Y axis onto this quaternion.
     * <p>
     * The result is {@code R * Q}, where {@code Q} is this quaternion and {@code R} is the
     * rotation. In {@code R * Q * v}, {@code R} acts last.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return the resulting quaternion
     */
    public FloatQuat preRotateY(float angle) {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t0 = 0.5f * angle;
            float _t1 = Math.cosWithSin(_t0);
            float _t2 = Math.sinWithCos(_t0);
            return new FloatQuat(java.lang.Math.fma(this.x, _t1, this.z * _t2), java.lang.Math.fma(this.y, _t1, this.w * _t2), java.lang.Math.fma(this.z, _t1, -(this.x * _t2)), java.lang.Math.fma(this.w, _t1, -(this.y * _t2)));
        } else {
            float _t0 = 0.5f * angle;
            float _t1 = Math.cosWithSin(_t0);
            float _t2 = Math.sinWithCos(_t0);
            return new FloatQuat(this.x * _t1 + this.z * _t2, this.y * _t1 + this.w * _t2, this.z * _t1 - this.x * _t2, this.w * _t1 - this.y * _t2);
        }
    }

    /**
     * Pre-multiply a rotation of {@code angle} radians about the Z axis onto this quaternion.
     * <p>
     * The result is {@code R * Q}, where {@code Q} is this quaternion and {@code R} is the
     * rotation. In {@code R * Q * v}, {@code R} acts last.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return the resulting quaternion
     */
    public FloatQuat preRotateZ(float angle) {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t0 = 0.5f * angle;
            float _t1 = Math.cosWithSin(_t0);
            float _t2 = Math.sinWithCos(_t0);
            return new FloatQuat(java.lang.Math.fma(this.x, _t1, -(this.y * _t2)), java.lang.Math.fma(this.x, _t2, this.y * _t1), java.lang.Math.fma(this.z, _t1, this.w * _t2), java.lang.Math.fma(this.w, _t1, -(this.z * _t2)));
        } else {
            float _t0 = 0.5f * angle;
            float _t1 = Math.cosWithSin(_t0);
            float _t2 = Math.sinWithCos(_t0);
            return new FloatQuat(this.x * _t1 - this.y * _t2, this.x * _t2 + this.y * _t1, this.z * _t1 + this.w * _t2, this.w * _t1 - this.z * _t2);
        }
    }

    /**
     * Apply a rotation of {@code angle} radians about the axis {@code axis} to this quaternion.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: {@code axis} must have unit length.
     *
     * @param angle the angle in radians
     * @param axis the rotation axis
     * @return the resulting quaternion
     */
    public FloatQuat rotateAxis(float angle, Float3 axis) {
        return rotateAxis(angle, axis.x(), axis.y(), axis.z());
    }

    /**
     * Apply a rotation of {@code angle} radians about the axis ({@code axisX}, {@code axisY},
     * {@code axisZ}) to this quaternion.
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
     * @return the resulting quaternion
     */
    public FloatQuat rotateAxis(float angle, float axisX, float axisY, float axisZ) {
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return rotateX(axisX * angle);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return rotateY(axisY * angle);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return rotateZ(axisZ * angle);
        if (!org.joml2.internal.FmaSwitch.ON) return rotateAxis_mulAdd(angle, axisX, axisY, axisZ);
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        return new FloatQuat(java.lang.Math.fma(this.x, _t1, java.lang.Math.fma(axisX, this.w, java.lang.Math.fma(axisZ, this.y, -(axisY * this.z))) * _t2), java.lang.Math.fma(this.y, _t1, java.lang.Math.fma(axisY, this.w, java.lang.Math.fma(axisX, this.z, -(axisZ * this.x))) * _t2), java.lang.Math.fma(this.z, _t1, java.lang.Math.fma(axisZ, this.w, java.lang.Math.fma(axisY, this.x, -(axisX * this.y))) * _t2), java.lang.Math.fma(this.w, _t1, -java.lang.Math.fma(axisZ, this.z, java.lang.Math.fma(axisX, this.x, axisY * this.y)) * _t2));
    }

    /** {@code rotateAxis} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatQuat rotateAxis_mulAdd(float angle, float axisX, float axisY, float axisZ) {
        float _t0 = 0.5f * angle;
        float _t1 = Math.cosWithSin(_t0);
        float _t2 = Math.sinWithCos(_t0);
        return new FloatQuat(this.x * _t1 + (axisX * this.w + (axisZ * this.y - axisY * this.z)) * _t2, this.y * _t1 + (axisY * this.w + (axisX * this.z - axisZ * this.x)) * _t2, this.z * _t1 + (axisZ * this.w + (axisY * this.x - axisX * this.y)) * _t2, this.w * _t1 - (axisZ * this.z + (axisX * this.x + axisY * this.y)) * _t2);
    }

    /**
     * Apply the rotation that maps {@code fromDir} onto {@code toDir} (for opposite vectors an
     * arbitrary perpendicular rotation axis is chosen) to this quaternion.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * The half-vector form stays accurate for nearly antiparallel inputs down to the 180-degree
     * fallback, which is taken when {@code 1 + dot(fromDir, toDir)} is no larger than {@code 6e-8}
     * (about 3.5e-4 radians, 0.02 degrees, from opposite); only there is the perpendicular axis
     * chosen arbitrarily, and the result is then off by at most that angle.
     * <p>
     * Valid input: {@code fromDir} must have unit length; {@code toDir} must have unit length.
     *
     * @param fromDir the direction to rotate from (must be a unit vector)
     * @param toDir the direction to rotate onto (must be a unit vector)
     * @return the resulting quaternion
     */
    public FloatQuat rotateTo(Float3 fromDir, Float3 toDir) {
        float fromDirX = fromDir.x();
        float fromDirY = fromDir.y();
        float fromDirZ = fromDir.z();
        float toDirX = toDir.x();
        float toDirY = toDir.y();
        float toDirZ = toDir.z();
        if (!org.joml2.internal.FmaSwitch.ON) return rotateTo_mulAdd(fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ);
        float _t0 = java.lang.Math.abs(fromDirX);
        float _t1 = java.lang.Math.abs(fromDirZ);
        float _t4 = fromDirZ + toDirZ;
        float _t5 = fromDirX + toDirX;
        float _t6 = fromDirY + toDirY;
        float _t17 = java.lang.Math.fma(fromDirX, _t6, -(fromDirY * _t5));
        float _t18 = java.lang.Math.fma(fromDirY, _t4, -(fromDirZ * _t6));
        float _t19 = java.lang.Math.fma(fromDirZ, _t5, -(fromDirX * _t4));
        float _t26 = 0.5f * java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t5, _t5, _t6 * _t6));
        float _t29 = java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19)));
        return rotateTo_sde403c30_1_fma(fromDirY, _t0, _t1, _t0 > _t1 ? -fromDirX : fromDirZ, _t17, _t18, _t19, _t29, _t29 > _t26 ? _t26 : 0.0f);
    }

    /**
     * Apply the rotation that maps ({@code fromDirX}, {@code fromDirY}, {@code fromDirZ}) onto
     * ({@code toDirX}, {@code toDirY}, {@code toDirZ}) (for opposite vectors an arbitrary
     * perpendicular rotation axis is chosen) to this quaternion.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * The half-vector form stays accurate for nearly antiparallel inputs down to the 180-degree
     * fallback, which is taken when {@code 1 + dot(fromDir, toDir)} is no larger than {@code 6e-8}
     * (about 3.5e-4 radians, 0.02 degrees, from opposite); only there is the perpendicular axis
     * chosen arbitrarily, and the result is then off by at most that angle.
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
     * @return the resulting quaternion
     */
    public FloatQuat rotateTo(float fromDirX, float fromDirY, float fromDirZ, float toDirX, float toDirY, float toDirZ) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateTo_mulAdd(fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ);
        float _t0 = java.lang.Math.abs(fromDirX);
        float _t1 = java.lang.Math.abs(fromDirZ);
        float _t4 = fromDirZ + toDirZ;
        float _t5 = fromDirX + toDirX;
        float _t6 = fromDirY + toDirY;
        float _t17 = java.lang.Math.fma(fromDirX, _t6, -(fromDirY * _t5));
        float _t18 = java.lang.Math.fma(fromDirY, _t4, -(fromDirZ * _t6));
        float _t19 = java.lang.Math.fma(fromDirZ, _t5, -(fromDirX * _t4));
        float _t26 = 0.5f * java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t5, _t5, _t6 * _t6));
        float _t29 = java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19)));
        return rotateTo_sde403c30_1_fma(fromDirY, _t0, _t1, _t0 > _t1 ? -fromDirX : fromDirZ, _t17, _t18, _t19, _t29, _t29 > _t26 ? _t26 : 0.0f);
    }

    /** {@code rotateTo} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatQuat rotateTo_mulAdd(float fromDirX, float fromDirY, float fromDirZ, float toDirX, float toDirY, float toDirZ) {
        float _t0 = java.lang.Math.abs(fromDirX);
        float _t1 = java.lang.Math.abs(fromDirZ);
        float _t4 = fromDirZ + toDirZ;
        float _t5 = fromDirX + toDirX;
        float _t6 = fromDirY + toDirY;
        float _t17 = fromDirX * _t6 - fromDirY * _t5;
        float _t18 = fromDirY * _t4 - fromDirZ * _t6;
        float _t19 = fromDirZ * _t5 - fromDirX * _t4;
        float _t26 = 0.5f * (_t4 * _t4 + (_t5 * _t5 + _t6 * _t6));
        float _t29 = _t26 * _t26 + (_t17 * _t17 + (_t18 * _t18 + _t19 * _t19));
        return rotateTo_sde403c30_1_mulAdd(fromDirY, _t0, _t1, _t0 > _t1 ? -fromDirX : fromDirZ, _t17, _t18, _t19, _t29, _t29 > _t26 ? _t26 : 0.0f);
    }

    /** Piece 2 of {@code rotateTo}, split to fit the inline budget; reached only through it. */
    private FloatQuat rotateTo_sde403c30_1_fma(float fromDirY, float _t0, float _t1, float _t16, float _t17, float _t18, float _t19, float _t29, float _t30) {
        float _t35, _t37, _t38, _t39, _t40;
        if (_t30 > 6.0E-8f) {
            _t35 = 1.0f / (float) java.lang.Math.sqrt(_t29);
            _t37 = _t35 * _t18;
            _t38 = _t35 * _t17;
            _t39 = _t35 * _t19;
            _t40 = _t35 * _t30;
        } else {
            if (_t0 > _t1) {
                _t35 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(fromDirY, fromDirY, _t16 * _t16));
                _t37 = _t35 * fromDirY;
                _t38 = 0.0f;
                _t39 = _t35 * _t16;
                _t40 = 0.0f;
            } else {
                _t35 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(fromDirY, fromDirY, _t16 * _t16));
                _t37 = 0.0f;
                _t38 = _t35 * -fromDirY;
                _t39 = _t35 * _t16;
                _t40 = 0.0f;
            }
        }
        float _sfx0 = java.lang.Math.fma(this.x, _t40, this.w * _t37) + java.lang.Math.fma(this.y, _t38, -(this.z * _t39));
        float _sfx1 = java.lang.Math.fma(this.y, _t40, this.z * _t37) + java.lang.Math.fma(this.w, _t39, -this.x * _t38);
        float _sfx2 = java.lang.Math.fma(this.x, _t39, this.w * _t38) + java.lang.Math.fma(this.z, _t40, -(this.y * _t37));
        float _sfx3 = java.lang.Math.fma(this.w, _t40, -this.x * _t37) - java.lang.Math.fma(this.y, _t39, this.z * _t38);
        return new FloatQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /** Piece 2 of {@code rotateTo}, split to fit the inline budget; reached only through it. */
    private FloatQuat rotateTo_sde403c30_1_mulAdd(float fromDirY, float _t0, float _t1, float _t16, float _t17, float _t18, float _t19, float _t29, float _t30) {
        float _t35, _t37, _t38, _t39, _t40;
        if (_t30 > 6.0E-8f) {
            _t35 = 1.0f / (float) java.lang.Math.sqrt(_t29);
            _t37 = _t35 * _t18;
            _t38 = _t35 * _t17;
            _t39 = _t35 * _t19;
            _t40 = _t35 * _t30;
        } else {
            if (_t0 > _t1) {
                _t35 = 1.0f / (float) java.lang.Math.sqrt(fromDirY * fromDirY + _t16 * _t16);
                _t37 = _t35 * fromDirY;
                _t38 = 0.0f;
                _t39 = _t35 * _t16;
                _t40 = 0.0f;
            } else {
                _t35 = 1.0f / (float) java.lang.Math.sqrt(fromDirY * fromDirY + _t16 * _t16);
                _t37 = 0.0f;
                _t38 = _t35 * -fromDirY;
                _t39 = _t35 * _t16;
                _t40 = 0.0f;
            }
        }
        float _el0 = this.x * _t40 + this.w * _t37 + (this.y * _t38 - this.z * _t39);
        float _el1 = this.y * _t40 + this.z * _t37 + (this.w * _t39 - this.x * _t38);
        float _el2 = this.x * _t39 + this.w * _t38 + (this.z * _t40 - this.y * _t37);
        float _el3 = this.w * _t40 - this.x * _t37 - (this.y * _t39 + this.z * _t38);
        return new FloatQuat(_el0, _el1, _el2, _el3);
    }

    /**
     * Apply the rotation that maps {@code fromDir} onto {@code toDir} (for opposite vectors an
     * arbitrary perpendicular rotation axis is chosen) to this quaternion.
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
     *        without it uses {@code 6e-8}
     * @return the resulting quaternion
     */
    public FloatQuat rotateTo(Float3 fromDir, Float3 toDir, float epsilon) {
        float fromDirX = fromDir.x();
        float fromDirY = fromDir.y();
        float fromDirZ = fromDir.z();
        float toDirX = toDir.x();
        float toDirY = toDir.y();
        float toDirZ = toDir.z();
        if (!org.joml2.internal.FmaSwitch.ON) return rotateTo_mulAdd(fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ, epsilon);
        float _t0 = java.lang.Math.abs(fromDirX);
        float _t1 = java.lang.Math.abs(fromDirZ);
        float _t4 = fromDirZ + toDirZ;
        float _t5 = fromDirX + toDirX;
        float _t6 = fromDirY + toDirY;
        float _t17 = java.lang.Math.fma(fromDirX, _t6, -(fromDirY * _t5));
        float _t18 = java.lang.Math.fma(fromDirY, _t4, -(fromDirZ * _t6));
        float _t19 = java.lang.Math.fma(fromDirZ, _t5, -(fromDirX * _t4));
        float _t26 = 0.5f * java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t5, _t5, _t6 * _t6));
        float _t29 = java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19)));
        return rotateTo_sc6707304_1_fma(fromDirY, epsilon, _t0, _t1, _t0 > _t1 ? -fromDirX : fromDirZ, _t17, _t18, _t19, _t29, _t29 > _t26 ? _t26 : 0.0f);
    }

    /**
     * Apply the rotation that maps ({@code fromDirX}, {@code fromDirY}, {@code fromDirZ}) onto
     * ({@code toDirX}, {@code toDirY}, {@code toDirZ}) (for opposite vectors an arbitrary
     * perpendicular rotation axis is chosen) to this quaternion.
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
     *        without it uses {@code 6e-8}
     * @return the resulting quaternion
     */
    public FloatQuat rotateTo(float fromDirX, float fromDirY, float fromDirZ, float toDirX, float toDirY, float toDirZ, float epsilon) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateTo_mulAdd(fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ, epsilon);
        float _t0 = java.lang.Math.abs(fromDirX);
        float _t1 = java.lang.Math.abs(fromDirZ);
        float _t4 = fromDirZ + toDirZ;
        float _t5 = fromDirX + toDirX;
        float _t6 = fromDirY + toDirY;
        float _t17 = java.lang.Math.fma(fromDirX, _t6, -(fromDirY * _t5));
        float _t18 = java.lang.Math.fma(fromDirY, _t4, -(fromDirZ * _t6));
        float _t19 = java.lang.Math.fma(fromDirZ, _t5, -(fromDirX * _t4));
        float _t26 = 0.5f * java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t5, _t5, _t6 * _t6));
        float _t29 = java.lang.Math.fma(_t26, _t26, java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19)));
        return rotateTo_sc6707304_1_fma(fromDirY, epsilon, _t0, _t1, _t0 > _t1 ? -fromDirX : fromDirZ, _t17, _t18, _t19, _t29, _t29 > _t26 ? _t26 : 0.0f);
    }

    /** {@code rotateTo} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatQuat rotateTo_mulAdd(float fromDirX, float fromDirY, float fromDirZ, float toDirX, float toDirY, float toDirZ, float epsilon) {
        float _t0 = java.lang.Math.abs(fromDirX);
        float _t1 = java.lang.Math.abs(fromDirZ);
        float _t4 = fromDirZ + toDirZ;
        float _t5 = fromDirX + toDirX;
        float _t6 = fromDirY + toDirY;
        float _t17 = fromDirX * _t6 - fromDirY * _t5;
        float _t18 = fromDirY * _t4 - fromDirZ * _t6;
        float _t19 = fromDirZ * _t5 - fromDirX * _t4;
        float _t26 = 0.5f * (_t4 * _t4 + (_t5 * _t5 + _t6 * _t6));
        float _t29 = _t26 * _t26 + (_t17 * _t17 + (_t18 * _t18 + _t19 * _t19));
        return rotateTo_sc6707304_1_mulAdd(fromDirY, epsilon, _t0, _t1, _t0 > _t1 ? -fromDirX : fromDirZ, _t17, _t18, _t19, _t29, _t29 > _t26 ? _t26 : 0.0f);
    }

    /** Piece 2 of {@code rotateTo}, split to fit the inline budget; reached only through it. */
    private FloatQuat rotateTo_sc6707304_1_fma(float fromDirY, float epsilon, float _t0, float _t1, float _t16, float _t17, float _t18, float _t19, float _t29, float _t30) {
        float _t35, _t37, _t38, _t39, _t40;
        if (_t30 > epsilon) {
            _t35 = 1.0f / (float) java.lang.Math.sqrt(_t29);
            _t37 = _t35 * _t18;
            _t38 = _t35 * _t17;
            _t39 = _t35 * _t19;
            _t40 = _t35 * _t30;
        } else {
            if (_t0 > _t1) {
                _t35 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(fromDirY, fromDirY, _t16 * _t16));
                _t37 = _t35 * fromDirY;
                _t38 = 0.0f;
                _t39 = _t35 * _t16;
                _t40 = 0.0f;
            } else {
                _t35 = 1.0f / (float) java.lang.Math.sqrt(java.lang.Math.fma(fromDirY, fromDirY, _t16 * _t16));
                _t37 = 0.0f;
                _t38 = _t35 * -fromDirY;
                _t39 = _t35 * _t16;
                _t40 = 0.0f;
            }
        }
        float _sfx0 = java.lang.Math.fma(this.x, _t40, this.w * _t37) + java.lang.Math.fma(this.y, _t38, -(this.z * _t39));
        float _sfx1 = java.lang.Math.fma(this.y, _t40, this.z * _t37) + java.lang.Math.fma(this.w, _t39, -this.x * _t38);
        float _sfx2 = java.lang.Math.fma(this.x, _t39, this.w * _t38) + java.lang.Math.fma(this.z, _t40, -(this.y * _t37));
        float _sfx3 = java.lang.Math.fma(this.w, _t40, -this.x * _t37) - java.lang.Math.fma(this.y, _t39, this.z * _t38);
        return new FloatQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /** Piece 2 of {@code rotateTo}, split to fit the inline budget; reached only through it. */
    private FloatQuat rotateTo_sc6707304_1_mulAdd(float fromDirY, float epsilon, float _t0, float _t1, float _t16, float _t17, float _t18, float _t19, float _t29, float _t30) {
        float _t35, _t37, _t38, _t39, _t40;
        if (_t30 > epsilon) {
            _t35 = 1.0f / (float) java.lang.Math.sqrt(_t29);
            _t37 = _t35 * _t18;
            _t38 = _t35 * _t17;
            _t39 = _t35 * _t19;
            _t40 = _t35 * _t30;
        } else {
            if (_t0 > _t1) {
                _t35 = 1.0f / (float) java.lang.Math.sqrt(fromDirY * fromDirY + _t16 * _t16);
                _t37 = _t35 * fromDirY;
                _t38 = 0.0f;
                _t39 = _t35 * _t16;
                _t40 = 0.0f;
            } else {
                _t35 = 1.0f / (float) java.lang.Math.sqrt(fromDirY * fromDirY + _t16 * _t16);
                _t37 = 0.0f;
                _t38 = _t35 * -fromDirY;
                _t39 = _t35 * _t16;
                _t40 = 0.0f;
            }
        }
        float _el0 = this.x * _t40 + this.w * _t37 + (this.y * _t38 - this.z * _t39);
        float _el1 = this.y * _t40 + this.z * _t37 + (this.w * _t39 - this.x * _t38);
        float _el2 = this.x * _t39 + this.w * _t38 + (this.z * _t40 - this.y * _t37);
        float _el3 = this.w * _t40 - this.x * _t37 - (this.y * _t39 + this.z * _t38);
        return new FloatQuat(_el0, _el1, _el2, _el3);
    }

    /**
     * Rotate this quaternion by {@code angle} radians about the local X axis.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return the resulting quaternion
     */
    public FloatQuat rotateX(float angle) {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t0 = 0.5f * angle;
            float _t1 = Math.cosWithSin(_t0);
            float _t2 = Math.sinWithCos(_t0);
            return new FloatQuat(java.lang.Math.fma(this.x, _t1, this.w * _t2), java.lang.Math.fma(this.y, _t1, this.z * _t2), java.lang.Math.fma(this.z, _t1, -(this.y * _t2)), java.lang.Math.fma(this.w, _t1, -(this.x * _t2)));
        } else {
            float _t0 = 0.5f * angle;
            float _t1 = Math.cosWithSin(_t0);
            float _t2 = Math.sinWithCos(_t0);
            return new FloatQuat(this.x * _t1 + this.w * _t2, this.y * _t1 + this.z * _t2, this.z * _t1 - this.y * _t2, this.w * _t1 - this.x * _t2);
        }
    }

    /**
     * Apply a rotation of {@code angleX}, {@code angleY} and {@code angleZ} radians about the X, Y
     * and Z axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rx * Ry * Rz}, so a vector is rotated about the fixed Z axis first,
     * then Y, then X), to this quaternion.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @return the resulting quaternion
     */
    public FloatQuat rotateXYZ(float angleX, float angleY, float angleZ) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateXYZ_mulAdd(angleX, angleY, angleZ);
        float _t0 = 0.5f * angleX;
        float _t1 = 0.5f * angleY;
        float _t2 = 0.5f * angleZ;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.sinWithCos(_t2);
        float _t8 = Math.cosWithSin(_t2);
        float _t15 = java.lang.Math.fma(this.y, _t3, this.z * _t4);
        float _t16 = java.lang.Math.fma(this.x, _t3, this.w * _t4);
        float _t17 = java.lang.Math.fma(this.w, _t3, -(this.x * _t4));
        float _t18 = java.lang.Math.fma(this.z, _t3, -(this.y * _t4));
        float _t25 = java.lang.Math.fma(_t15, _t5, _t17 * _t6);
        float _t26 = java.lang.Math.fma(_t16, _t6, _t18 * _t5);
        float _t27 = java.lang.Math.fma(_t16, _t5, _t18 * -_t6);
        float _t28 = java.lang.Math.fma(_t17, _t5, _t15 * -_t6);
        return new FloatQuat(java.lang.Math.fma(_t25, _t7, _t27 * _t8), java.lang.Math.fma(_t25, _t8, _t27 * -_t7), java.lang.Math.fma(_t26, _t8, _t28 * _t7), java.lang.Math.fma(_t28, _t8, _t26 * -_t7));
    }

    /** {@code rotateXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatQuat rotateXYZ_mulAdd(float angleX, float angleY, float angleZ) {
        float _t0 = 0.5f * angleX;
        float _t1 = 0.5f * angleY;
        float _t2 = 0.5f * angleZ;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.sinWithCos(_t2);
        float _t8 = Math.cosWithSin(_t2);
        float _t15 = this.y * _t3 + this.z * _t4;
        float _t16 = this.x * _t3 + this.w * _t4;
        float _t17 = this.w * _t3 - this.x * _t4;
        float _t18 = this.z * _t3 - this.y * _t4;
        float _t25 = _t15 * _t5 + _t17 * _t6;
        float _t26 = _t16 * _t6 + _t18 * _t5;
        float _t27 = _t16 * _t5 - _t18 * _t6;
        float _t28 = _t17 * _t5 - _t15 * _t6;
        return new FloatQuat(_t25 * _t7 + _t27 * _t8, _t25 * _t8 - _t27 * _t7, _t26 * _t8 + _t28 * _t7, _t28 * _t8 - _t26 * _t7);
    }

    /**
     * Apply a rotation of {@code angleX}, {@code angleZ} and {@code angleY} radians about the X, Z
     * and Y axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rx * Rz * Ry}, so a vector is rotated about the fixed Y axis first,
     * then Z, then X), to this quaternion.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @return the resulting quaternion
     */
    public FloatQuat rotateXZY(float angleX, float angleZ, float angleY) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateXZY_mulAdd(angleX, angleZ, angleY);
        float _t0 = 0.5f * angleX;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleY;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _t15 = java.lang.Math.fma(this.x, _t3, this.w * _t4);
        float _t16 = java.lang.Math.fma(this.y, _t3, this.z * _t4);
        float _t17 = java.lang.Math.fma(this.z, _t3, -(this.y * _t4));
        float _t18 = java.lang.Math.fma(this.w, _t3, -(this.x * _t4));
        float _t25 = java.lang.Math.fma(_t15, _t5, _t16 * _t6);
        float _t26 = java.lang.Math.fma(_t16, _t5, _t15 * -_t6);
        float _t27 = java.lang.Math.fma(_t17, _t5, _t18 * _t6);
        float _t28 = java.lang.Math.fma(_t18, _t5, _t17 * -_t6);
        return new FloatQuat(java.lang.Math.fma(_t25, _t7, _t27 * -_t8), java.lang.Math.fma(_t26, _t7, _t28 * _t8), java.lang.Math.fma(_t25, _t8, _t27 * _t7), java.lang.Math.fma(_t28, _t7, _t26 * -_t8));
    }

    /** {@code rotateXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatQuat rotateXZY_mulAdd(float angleX, float angleZ, float angleY) {
        float _t0 = 0.5f * angleX;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleY;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _t15 = this.x * _t3 + this.w * _t4;
        float _t16 = this.y * _t3 + this.z * _t4;
        float _t17 = this.z * _t3 - this.y * _t4;
        float _t18 = this.w * _t3 - this.x * _t4;
        float _t25 = _t15 * _t5 + _t16 * _t6;
        float _t26 = _t16 * _t5 - _t15 * _t6;
        float _t27 = _t17 * _t5 + _t18 * _t6;
        float _t28 = _t18 * _t5 - _t17 * _t6;
        return new FloatQuat(_t25 * _t7 - _t27 * _t8, _t26 * _t7 + _t28 * _t8, _t25 * _t8 + _t27 * _t7, _t28 * _t7 - _t26 * _t8);
    }

    /**
     * Rotate this quaternion by {@code angle} radians about the local Y axis.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return the resulting quaternion
     */
    public FloatQuat rotateY(float angle) {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t0 = 0.5f * angle;
            float _t1 = Math.cosWithSin(_t0);
            float _t2 = Math.sinWithCos(_t0);
            return new FloatQuat(java.lang.Math.fma(this.x, _t1, -(this.z * _t2)), java.lang.Math.fma(this.y, _t1, this.w * _t2), java.lang.Math.fma(this.x, _t2, this.z * _t1), java.lang.Math.fma(this.w, _t1, -(this.y * _t2)));
        } else {
            float _t0 = 0.5f * angle;
            float _t1 = Math.cosWithSin(_t0);
            float _t2 = Math.sinWithCos(_t0);
            return new FloatQuat(this.x * _t1 - this.z * _t2, this.y * _t1 + this.w * _t2, this.x * _t2 + this.z * _t1, this.w * _t1 - this.y * _t2);
        }
    }

    /**
     * Apply a rotation of {@code angleY}, {@code angleX} and {@code angleZ} radians about the Y, X
     * and Z axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Ry * Rx * Rz}, so a vector is rotated about the fixed Z axis first,
     * then X, then Y), to this quaternion.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @return the resulting quaternion
     */
    public FloatQuat rotateYXZ(float angleY, float angleX, float angleZ) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateYXZ_mulAdd(angleY, angleX, angleZ);
        float _t0 = 0.5f * angleY;
        float _t1 = 0.5f * angleX;
        float _t2 = 0.5f * angleZ;
        float _t3 = Math.sinWithCos(_t0);
        float _t4 = Math.cosWithSin(_t0);
        float _t5 = Math.sinWithCos(_t1);
        float _t6 = Math.cosWithSin(_t1);
        float _t7 = Math.sinWithCos(_t2);
        float _t8 = Math.cosWithSin(_t2);
        float _t15 = java.lang.Math.fma(this.x, _t3, this.z * _t4);
        float _t16 = java.lang.Math.fma(this.y, _t4, this.w * _t3);
        float _t17 = java.lang.Math.fma(this.x, _t4, -(this.z * _t3));
        float _t18 = java.lang.Math.fma(this.w, _t4, -(this.y * _t3));
        float _t25 = java.lang.Math.fma(_t15, _t5, _t16 * _t6);
        float _t26 = java.lang.Math.fma(_t15, _t6, _t16 * -_t5);
        float _t27 = java.lang.Math.fma(_t17, _t6, _t18 * _t5);
        float _t28 = java.lang.Math.fma(_t18, _t6, _t17 * -_t5);
        return new FloatQuat(java.lang.Math.fma(_t25, _t7, _t27 * _t8), java.lang.Math.fma(_t25, _t8, _t27 * -_t7), java.lang.Math.fma(_t26, _t8, _t28 * _t7), java.lang.Math.fma(_t28, _t8, _t26 * -_t7));
    }

    /** {@code rotateYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatQuat rotateYXZ_mulAdd(float angleY, float angleX, float angleZ) {
        float _t0 = 0.5f * angleY;
        float _t1 = 0.5f * angleX;
        float _t2 = 0.5f * angleZ;
        float _t3 = Math.sinWithCos(_t0);
        float _t4 = Math.cosWithSin(_t0);
        float _t5 = Math.sinWithCos(_t1);
        float _t6 = Math.cosWithSin(_t1);
        float _t7 = Math.sinWithCos(_t2);
        float _t8 = Math.cosWithSin(_t2);
        float _t15 = this.x * _t3 + this.z * _t4;
        float _t16 = this.y * _t4 + this.w * _t3;
        float _t17 = this.x * _t4 - this.z * _t3;
        float _t18 = this.w * _t4 - this.y * _t3;
        float _t25 = _t15 * _t5 + _t16 * _t6;
        float _t26 = _t15 * _t6 - _t16 * _t5;
        float _t27 = _t17 * _t6 + _t18 * _t5;
        float _t28 = _t18 * _t6 - _t17 * _t5;
        return new FloatQuat(_t25 * _t7 + _t27 * _t8, _t25 * _t8 - _t27 * _t7, _t26 * _t8 + _t28 * _t7, _t28 * _t8 - _t26 * _t7);
    }

    /**
     * Apply a rotation of {@code angleY}, {@code angleZ} and {@code angleX} radians about the Y, Z
     * and X axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Ry * Rz * Rx}, so a vector is rotated about the fixed X axis first,
     * then Z, then Y), to this quaternion.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleX the angle in radians to rotate about the X axis
     * @return the resulting quaternion
     */
    public FloatQuat rotateYZX(float angleY, float angleZ, float angleX) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateYZX_mulAdd(angleY, angleZ, angleX);
        float _t0 = 0.5f * angleY;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleX;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.sinWithCos(_t1);
        float _t6 = Math.cosWithSin(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _t15 = java.lang.Math.fma(this.y, _t3, this.w * _t4);
        float _t16 = java.lang.Math.fma(this.x, _t4, this.z * _t3);
        float _t17 = java.lang.Math.fma(this.x, _t3, -(this.z * _t4));
        float _t18 = java.lang.Math.fma(this.w, _t3, -(this.y * _t4));
        float _t25 = java.lang.Math.fma(_t15, _t5, _t17 * _t6);
        float _t26 = java.lang.Math.fma(_t16, _t6, _t18 * _t5);
        float _t27 = java.lang.Math.fma(_t18, _t6, _t16 * -_t5);
        float _t28 = java.lang.Math.fma(_t15, _t6, _t17 * -_t5);
        return new FloatQuat(java.lang.Math.fma(_t25, _t7, _t27 * _t8), java.lang.Math.fma(_t26, _t8, _t28 * _t7), java.lang.Math.fma(_t26, _t7, _t28 * -_t8), java.lang.Math.fma(_t27, _t7, _t25 * -_t8));
    }

    /** {@code rotateYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatQuat rotateYZX_mulAdd(float angleY, float angleZ, float angleX) {
        float _t0 = 0.5f * angleY;
        float _t1 = 0.5f * angleZ;
        float _t2 = 0.5f * angleX;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.sinWithCos(_t1);
        float _t6 = Math.cosWithSin(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _t15 = this.y * _t3 + this.w * _t4;
        float _t16 = this.x * _t4 + this.z * _t3;
        float _t17 = this.x * _t3 - this.z * _t4;
        float _t18 = this.w * _t3 - this.y * _t4;
        float _t25 = _t15 * _t5 + _t17 * _t6;
        float _t26 = _t16 * _t6 + _t18 * _t5;
        float _t27 = _t18 * _t6 - _t16 * _t5;
        float _t28 = _t15 * _t6 - _t17 * _t5;
        return new FloatQuat(_t25 * _t7 + _t27 * _t8, _t26 * _t8 + _t28 * _t7, _t26 * _t7 - _t28 * _t8, _t27 * _t7 - _t25 * _t8);
    }

    /**
     * Rotate this quaternion by {@code angle} radians about the local Z axis.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return the resulting quaternion
     */
    public FloatQuat rotateZ(float angle) {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t0 = 0.5f * angle;
            float _t1 = Math.cosWithSin(_t0);
            float _t2 = Math.sinWithCos(_t0);
            return new FloatQuat(java.lang.Math.fma(this.x, _t1, this.y * _t2), java.lang.Math.fma(this.y, _t1, -(this.x * _t2)), java.lang.Math.fma(this.z, _t1, this.w * _t2), java.lang.Math.fma(this.w, _t1, -(this.z * _t2)));
        } else {
            float _t0 = 0.5f * angle;
            float _t1 = Math.cosWithSin(_t0);
            float _t2 = Math.sinWithCos(_t0);
            return new FloatQuat(this.x * _t1 + this.y * _t2, this.y * _t1 - this.x * _t2, this.z * _t1 + this.w * _t2, this.w * _t1 - this.z * _t2);
        }
    }

    /**
     * Apply a rotation of {@code angleZ}, {@code angleX} and {@code angleY} radians about the Z, X
     * and Y axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rz * Rx * Ry}, so a vector is rotated about the fixed Y axis first,
     * then X, then Z), to this quaternion.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @return the resulting quaternion
     */
    public FloatQuat rotateZXY(float angleZ, float angleX, float angleY) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateZXY_mulAdd(angleZ, angleX, angleY);
        float _t0 = 0.5f * angleZ;
        float _t1 = 0.5f * angleX;
        float _t2 = 0.5f * angleY;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _t15 = java.lang.Math.fma(this.x, _t3, this.y * _t4);
        float _t16 = java.lang.Math.fma(this.z, _t3, this.w * _t4);
        float _t17 = java.lang.Math.fma(this.w, _t3, -(this.z * _t4));
        float _t18 = java.lang.Math.fma(this.y, _t3, -(this.x * _t4));
        float _t25 = java.lang.Math.fma(_t15, _t5, _t17 * _t6);
        float _t26 = java.lang.Math.fma(_t16, _t6, _t18 * _t5);
        float _t27 = java.lang.Math.fma(_t16, _t5, _t18 * -_t6);
        float _t28 = java.lang.Math.fma(_t17, _t5, _t15 * -_t6);
        return new FloatQuat(java.lang.Math.fma(_t25, _t7, _t27 * -_t8), java.lang.Math.fma(_t26, _t7, _t28 * _t8), java.lang.Math.fma(_t25, _t8, _t27 * _t7), java.lang.Math.fma(_t28, _t7, _t26 * -_t8));
    }

    /** {@code rotateZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatQuat rotateZXY_mulAdd(float angleZ, float angleX, float angleY) {
        float _t0 = 0.5f * angleZ;
        float _t1 = 0.5f * angleX;
        float _t2 = 0.5f * angleY;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _t15 = this.x * _t3 + this.y * _t4;
        float _t16 = this.z * _t3 + this.w * _t4;
        float _t17 = this.w * _t3 - this.z * _t4;
        float _t18 = this.y * _t3 - this.x * _t4;
        float _t25 = _t15 * _t5 + _t17 * _t6;
        float _t26 = _t16 * _t6 + _t18 * _t5;
        float _t27 = _t16 * _t5 - _t18 * _t6;
        float _t28 = _t17 * _t5 - _t15 * _t6;
        return new FloatQuat(_t25 * _t7 - _t27 * _t8, _t26 * _t7 + _t28 * _t8, _t25 * _t8 + _t27 * _t7, _t28 * _t7 - _t26 * _t8);
    }

    /**
     * Apply a rotation of {@code angleZ}, {@code angleY} and {@code angleX} radians about the Z, Y
     * and X axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rz * Ry * Rx}, so a vector is rotated about the fixed X axis first,
     * then Y, then Z), to this quaternion.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleX the angle in radians to rotate about the X axis
     * @return the resulting quaternion
     */
    public FloatQuat rotateZYX(float angleZ, float angleY, float angleX) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateZYX_mulAdd(angleZ, angleY, angleX);
        float _t0 = 0.5f * angleZ;
        float _t1 = 0.5f * angleY;
        float _t2 = 0.5f * angleX;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _t15 = java.lang.Math.fma(this.x, _t3, this.y * _t4);
        float _t16 = java.lang.Math.fma(this.z, _t3, this.w * _t4);
        float _t17 = java.lang.Math.fma(this.w, _t3, -(this.z * _t4));
        float _t18 = java.lang.Math.fma(this.y, _t3, -(this.x * _t4));
        float _t25 = java.lang.Math.fma(_t15, _t6, _t16 * _t5);
        float _t26 = java.lang.Math.fma(_t15, _t5, _t16 * -_t6);
        float _t27 = java.lang.Math.fma(_t18, _t5, _t17 * _t6);
        float _t28 = java.lang.Math.fma(_t17, _t5, _t18 * -_t6);
        return new FloatQuat(java.lang.Math.fma(_t26, _t7, _t28 * _t8), java.lang.Math.fma(_t25, _t8, _t27 * _t7), java.lang.Math.fma(_t25, _t7, _t27 * -_t8), java.lang.Math.fma(_t28, _t7, _t26 * -_t8));
    }

    /** {@code rotateZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private FloatQuat rotateZYX_mulAdd(float angleZ, float angleY, float angleX) {
        float _t0 = 0.5f * angleZ;
        float _t1 = 0.5f * angleY;
        float _t2 = 0.5f * angleX;
        float _t3 = Math.cosWithSin(_t0);
        float _t4 = Math.sinWithCos(_t0);
        float _t5 = Math.cosWithSin(_t1);
        float _t6 = Math.sinWithCos(_t1);
        float _t7 = Math.cosWithSin(_t2);
        float _t8 = Math.sinWithCos(_t2);
        float _t15 = this.x * _t3 + this.y * _t4;
        float _t16 = this.z * _t3 + this.w * _t4;
        float _t17 = this.w * _t3 - this.z * _t4;
        float _t18 = this.y * _t3 - this.x * _t4;
        float _t25 = _t15 * _t6 + _t16 * _t5;
        float _t26 = _t15 * _t5 - _t16 * _t6;
        float _t27 = _t18 * _t5 + _t17 * _t6;
        float _t28 = _t17 * _t5 - _t18 * _t6;
        return new FloatQuat(_t26 * _t7 + _t28 * _t8, _t25 * _t8 + _t27 * _t7, _t25 * _t7 - _t27 * _t8, _t28 * _t7 - _t26 * _t8);
    }

    /**
     * Transform {@code v} by this quaternion.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param v the vector to transform
     * @return the resulting vector
     */
    public Float3 transform(Float3 v) {
        return transform(v.x(), v.y(), v.z());
    }

    /**
     * Transform ({@code vX}, {@code vY}, {@code vZ}) by this quaternion.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ)}
     * @return the resulting vector
     */
    public Float3 transform(float vX, float vY, float vZ) {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t9 = 2.0f * java.lang.Math.fma(this.x, vY, -(this.y * vX));
            float _t10 = 2.0f * java.lang.Math.fma(this.z, vX, -(this.x * vZ));
            float _t11 = 2.0f * java.lang.Math.fma(this.y, vZ, -(this.z * vY));
            return new Float3(java.lang.Math.fma(this.y, _t9, java.lang.Math.fma(-this.z, _t10, java.lang.Math.fma(this.w, _t11, vX))), java.lang.Math.fma(this.z, _t11, java.lang.Math.fma(-this.x, _t9, java.lang.Math.fma(this.w, _t10, vY))), java.lang.Math.fma(this.x, _t10, java.lang.Math.fma(-this.y, _t11, java.lang.Math.fma(this.w, _t9, vZ))));
        } else {
            float _t9 = 2.0f * (this.x * vY - this.y * vX);
            float _t10 = 2.0f * (this.z * vX - this.x * vZ);
            float _t11 = 2.0f * (this.y * vZ - this.z * vY);
            return new Float3(this.y * _t9 + (this.w * _t11 + vX - this.z * _t10), this.z * _t11 + (this.w * _t10 + vY - this.x * _t9), this.x * _t10 + (this.w * _t9 + vZ - this.y * _t11));
        }
    }

    /**
     * Transform {@code v} by the inverse of this quaternion.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param v the vector to transform
     * @return the resulting vector
     */
    public Float3 transformInverse(Float3 v) {
        return transformInverse(v.x(), v.y(), v.z());
    }

    /**
     * Transform ({@code vX}, {@code vY}, {@code vZ}) by the inverse of this quaternion.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ)}
     * @return the resulting vector
     */
    public Float3 transformInverse(float vX, float vY, float vZ) {
        if (org.joml2.internal.FmaSwitch.ON) {
            float _t9 = 2.0f * java.lang.Math.fma(this.x, vZ, -(this.z * vX));
            float _t10 = 2.0f * java.lang.Math.fma(this.y, vX, -(this.x * vY));
            float _t11 = 2.0f * java.lang.Math.fma(this.z, vY, -(this.y * vZ));
            return new Float3(java.lang.Math.fma(this.z, _t9, java.lang.Math.fma(-this.y, _t10, java.lang.Math.fma(this.w, _t11, vX))), java.lang.Math.fma(this.x, _t10, java.lang.Math.fma(-this.z, _t11, java.lang.Math.fma(this.w, _t9, vY))), java.lang.Math.fma(this.y, _t11, java.lang.Math.fma(-this.x, _t9, java.lang.Math.fma(this.w, _t10, vZ))));
        } else {
            float _t9 = 2.0f * (this.x * vZ - this.z * vX);
            float _t10 = 2.0f * (this.y * vX - this.x * vY);
            float _t11 = 2.0f * (this.z * vY - this.y * vZ);
            return new Float3(this.z * _t9 + (this.w * _t11 + vX - this.y * _t10), this.x * _t10 + (this.w * _t9 + vY - this.z * _t11), this.y * _t11 + (this.w * _t10 + vZ - this.x * _t9));
        }
    }

    /**
     * {@return a copy with the {@code x} component replaced by {@code v}}
     * <p>
     * Valid input: any value, including NaN and infinities.
     *
     * @param v the new value of the {@code x} component
     */
    public FloatQuat withX(float v) {
        return new FloatQuat(v, y, z, w);
    }

    /**
     * {@return a copy with the {@code y} component replaced by {@code v}}
     * <p>
     * Valid input: any value, including NaN and infinities.
     *
     * @param v the new value of the {@code y} component
     */
    public FloatQuat withY(float v) {
        return new FloatQuat(x, v, z, w);
    }

    /**
     * {@return a copy with the {@code z} component replaced by {@code v}}
     * <p>
     * Valid input: any value, including NaN and infinities.
     *
     * @param v the new value of the {@code z} component
     */
    public FloatQuat withZ(float v) {
        return new FloatQuat(x, y, v, w);
    }

    /**
     * {@return a copy with the {@code w} component replaced by {@code v}}
     * <p>
     * Valid input: any value, including NaN and infinities.
     *
     * @param v the new value of the {@code w} component
     */
    public FloatQuat withW(float v) {
        return new FloatQuat(x, y, z, v);
    }

    @Override public String toString() {
        return "FloatQuat(" + this.x + ", " + this.y + ", " + this.z + ", " + this.w + ")";
    }

    @Override public boolean equals(@org.jspecify.annotations.Nullable Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof FloatQuat)) return false;
        FloatQuat o = (FloatQuat) obj;
        return Float.floatToIntBits(x) == Float.floatToIntBits(o.x)
            && Float.floatToIntBits(y) == Float.floatToIntBits(o.y)
            && Float.floatToIntBits(z) == Float.floatToIntBits(o.z)
            && Float.floatToIntBits(w) == Float.floatToIntBits(o.w);
    }

    @Override public int hashCode() {
        int h = 1;
        h = 31 * h + Float.floatToIntBits(x);
        h = 31 * h + Float.floatToIntBits(y);
        h = 31 * h + Float.floatToIntBits(z);
        h = 31 * h + Float.floatToIntBits(w);
        return h;
    }

    /** {@return whether all components of this value are finite, i.e. neither NaN nor infinite} <p>Valid input: any value, including NaN and infinities. */
    public boolean isFinite() {
        return Float.isFinite(x)
            && Float.isFinite(y)
            && Float.isFinite(z)
            && Float.isFinite(w);
    }

    /** {@return whether any component of this value is NaN} <p>Valid input: any value, including NaN and infinities. */
    public boolean isNaN() {
        return Float.isNaN(x)
            || Float.isNaN(y)
            || Float.isNaN(z)
            || Float.isNaN(w);
    }

    /**
     * Compare this value component-wise against {@code other}, allowing a difference of at
     * most {@code epsilon} per component.
     * <p>
     * {@code equalsEpsilon} checks each component against the tolerance. A NaN never matches. Even
     * equal infinities fail this test because {@code Inf - Inf} is NaN. An infinity matches a
     * finite value only if {@code epsilon} is infinite.
     * <p>
     * Valid input: any value, including NaN and infinities.
     *
     * @param other the value to compare against
     * @param epsilon the maximum allowed difference per component
     * @return {@code true} if all components differ by at most {@code epsilon}, {@code false} otherwise
     */
    public boolean equalsEpsilon(FloatQuat other, float epsilon) {
        return java.lang.Math.abs(x - other.x) <= epsilon
            && java.lang.Math.abs(y - other.y) <= epsilon
            && java.lang.Math.abs(z - other.z) <= epsilon
            && java.lang.Math.abs(w - other.w) <= epsilon;
    }

    /** Store/load dispatch targets, picked on the first store/load (see {@code Joml.storeLoadBackend()}). */
    private static final class StoreLoad {
        static final FloatQuatSegOps SEG_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new FloatQuatSegOpsUnsafe()
            : new FloatQuatSegOpsMS();
        static final FloatQuatBbOps BB_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new FloatQuatBbOpsUnsafe()
            : new FloatQuatBbOpsApi();
        static final FloatQuatRawOps RAW_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new FloatQuatRawOpsUnsafe()
            : new FloatQuatRawOpsApi();
    }

    /**
     * Store the elements into the given array, starting at the given offset.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @param offset the start offset in the array, in elements
     * @return dest
     */
    public float[] store(float[] dest, int offset) {
        dest[offset] = this.x;
        dest[offset + 1] = this.y;
        dest[offset + 2] = this.z;
        dest[offset + 3] = this.w;
        return dest;
    }

    /**
     * Store the elements into the given array.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @return dest
     */
    public float[] store(float[] dest) { return store(dest, 0); }

    /**
     * Load the elements from the given array, starting at the given offset.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements read must lie within
     * {@code src}.
     *
     * @param src the source array
     * @param offset the start offset in the array, in elements
     * @return a new {@code FloatQuat} holding the loaded elements
     */
    public static FloatQuat load(float[] src, int offset) {
        float _c0 = src[offset];
        float _c1 = src[offset + 1];
        float _c2 = src[offset + 2];
        float _c3 = src[offset + 3];
        return new FloatQuat(_c0, _c1, _c2, _c3);
    }

    /**
     * Load the elements from the given array.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements read must lie within
     * {@code src}.
     *
     * @param src the source array
     * @return a new {@code FloatQuat} holding the loaded elements
     */
    public static FloatQuat load(float[] src) { return load(src, 0); }

    /**
     * Store the elements into the given buffer, starting at its current position (the position is
     * not modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     */
    public FloatBuffer store(FloatBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given buffer, starting at the given absolute index (the position
     * is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the destination buffer
     * @return buf
     */
    public FloatBuffer storeAbsolute(int index, FloatBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, index, buf);
    }

    /**
     * Store the elements into the given buffer, starting at its current position and advancing the
     * position accordingly.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public FloatBuffer storeRelative(FloatBuffer buf) {
        if (buf.remaining() < 4) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeAbsolute(this, pos, buf);
        buf.position(pos + 4);
        return buf;
    }

    /**
     * Load the elements from the given buffer, starting at its current position (the position is
     * not modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source buffer
     * @return a new {@code FloatQuat} holding the loaded elements
     */
    public static FloatQuat load(FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(buf.position(), buf);
    }

    /**
     * Load the elements from the given buffer, starting at the given absolute index (the position
     * is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements read must lie within
     * {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the source buffer
     * @return a new {@code FloatQuat} holding the loaded elements
     */
    public static FloatQuat loadAbsolute(int index, FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(index, buf);
    }

    /**
     * Load the elements from the given buffer, starting at its current position and advancing the
     * position accordingly.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source buffer
     * @return a new {@code FloatQuat} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the buffer than the position
     *        advances over; nothing is loaded and the position is unchanged
     */
    public static FloatQuat loadRelative(FloatBuffer buf) {
        if (buf.remaining() < 4) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        FloatQuat r = StoreLoad.BB_OPS.loadAbsolute(pos, buf);
        buf.position(pos + 4);
        return r;
    }

    /**
     * Store the elements into the given byte buffer, starting at its current position (the position
     * is not modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     */
    public ByteBuffer store(ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given byte buffer, starting at the given absolute index (the
     * position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the destination byte buffer
     * @return buf
     */
    public ByteBuffer storeAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, index, buf);
    }

    /**
     * Store the elements into the given byte buffer, starting at its current position and advancing
     * the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the byte buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public ByteBuffer storeRelative(ByteBuffer buf) {
        if (buf.remaining() < 16) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeAbsolute(this, pos, buf);
        buf.position(pos + 16);
        return buf;
    }

    /**
     * Load the elements from the given byte buffer, starting at its current position (the position
     * is not modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source byte buffer
     * @return a new {@code FloatQuat} holding the loaded elements
     */
    public static FloatQuat load(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(buf.position(), buf);
    }

    /**
     * Load the elements from the given byte buffer, starting at the given absolute index (the
     * position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements read must lie within
     * {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the source byte buffer
     * @return a new {@code FloatQuat} holding the loaded elements
     */
    public static FloatQuat loadAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(index, buf);
    }

    /**
     * Load the elements from the given byte buffer, starting at its current position and advancing
     * the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source byte buffer
     * @return a new {@code FloatQuat} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the byte buffer than the
     *        position advances over; nothing is loaded and the position is unchanged
     */
    public static FloatQuat loadRelative(ByteBuffer buf) {
        if (buf.remaining() < 16) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        FloatQuat r = StoreLoad.BB_OPS.loadAbsolute(pos, buf);
        buf.position(pos + 16);
        return r;
    }

    /**
     * Store the elements into the given raw memory address. No bounds or liveness checks are
     * performed.
     * <p>
     * Valid input: any value, including NaN and infinities; the memory at {@code address} must be
     * writable for all the elements.
     *
     * @param address the raw memory address
     * @return this
     */
    public FloatQuat storeUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeUnsafe(this, address);
    }

    /**
     * Load the elements from the given raw memory address. No bounds or liveness checks are
     * performed.
     * <p>
     * Valid input: any value, including NaN and infinities; the memory at {@code address} must be
     * readable for all the elements.
     *
     * @param address the raw memory address
     * @return a new {@code FloatQuat} holding the loaded elements
     */
    public static FloatQuat loadUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadUnsafe(address);
    }

    /**
     * Store the elements into the given memory segment.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment store(MemorySegment dest) { return StoreLoad.SEG_OPS.store(this, 0L, dest); }

    /**
     * Store the elements into the given memory segment, starting at the given offset.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements written must lie within
     * {@code dest}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment store(long offset, MemorySegment dest) {
        return StoreLoad.SEG_OPS.store(this, offset, dest);
    }

    /**
     * Load the elements from the given memory segment.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements read must lie within
     * {@code src}.
     *
     * @param src the source memory segment
     * @return a new {@code FloatQuat} holding the loaded elements
     */
    public static FloatQuat load(MemorySegment src) { return StoreLoad.SEG_OPS.load(0L, src); }

    /**
     * Load the elements from the given memory segment, starting at the given offset.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements read must lie within
     * {@code src}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param src the source memory segment
     * @return a new {@code FloatQuat} holding the loaded elements
     */
    public static FloatQuat load(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.load(offset, src);
    }

    /**
     * Store the elements into the given array, converting each element to {@code double}, starting
     * at the given offset.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @param offset the start offset in the array, in elements
     * @return dest
     */
    public double[] store(double[] dest, int offset) {
        dest[offset] = this.x;
        dest[offset + 1] = this.y;
        dest[offset + 2] = this.z;
        dest[offset + 3] = this.w;
        return dest;
    }

    /**
     * Store the elements into the given array, converting each element to {@code double}.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @return dest
     */
    public double[] store(double[] dest) { return store(dest, 0); }

    /**
     * Load the elements from the given array, converting each element from {@code double}, starting
     * at the given offset.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements read must lie within
     * {@code src}.
     *
     * @param src the source array
     * @param offset the start offset in the array, in elements
     * @return a new {@code FloatQuat} holding the loaded elements
     */
    public static FloatQuat load(double[] src, int offset) {
        float _c0 = (float) src[offset];
        float _c1 = (float) src[offset + 1];
        float _c2 = (float) src[offset + 2];
        float _c3 = (float) src[offset + 3];
        return new FloatQuat(_c0, _c1, _c2, _c3);
    }

    /**
     * Load the elements from the given array, converting each element from {@code double}.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements read must lie within
     * {@code src}.
     *
     * @param src the source array
     * @return a new {@code FloatQuat} holding the loaded elements
     */
    public static FloatQuat load(double[] src) { return load(src, 0); }

    /**
     * Store the elements into the given buffer, converting each element to {@code double}, starting
     * at its current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     */
    public DoubleBuffer store(DoubleBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given buffer, converting each element to {@code double}, starting
     * at the given absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the destination buffer
     * @return buf
     */
    public DoubleBuffer storeAbsolute(int index, DoubleBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, index, buf);
    }

    /**
     * Store the elements into the given buffer, converting each element to {@code double}, starting
     * at its current position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public DoubleBuffer storeRelative(DoubleBuffer buf) {
        if (buf.remaining() < 4) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeAbsolute(this, pos, buf);
        buf.position(pos + 4);
        return buf;
    }

    /**
     * Load the elements from the given buffer, converting each element from {@code double},
     * starting at its current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source buffer
     * @return a new {@code FloatQuat} holding the loaded elements
     */
    public static FloatQuat load(DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(buf.position(), buf);
    }

    /**
     * Load the elements from the given buffer, converting each element from {@code double},
     * starting at the given absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements read must lie within
     * {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the source buffer
     * @return a new {@code FloatQuat} holding the loaded elements
     */
    public static FloatQuat loadAbsolute(int index, DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(index, buf);
    }

    /**
     * Load the elements from the given buffer, converting each element from {@code double},
     * starting at its current position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source buffer
     * @return a new {@code FloatQuat} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the buffer than the position
     *        advances over; nothing is loaded and the position is unchanged
     */
    public static FloatQuat loadRelative(DoubleBuffer buf) {
        if (buf.remaining() < 4) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        FloatQuat r = StoreLoad.BB_OPS.loadAbsolute(pos, buf);
        buf.position(pos + 4);
        return r;
    }

    /**
     * Store the elements into the given byte buffer, converting each element to {@code double},
     * starting at its current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     */
    public ByteBuffer storeDouble(ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeDoubleAbsolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given byte buffer, converting each element to {@code double},
     * starting at the given absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the destination byte buffer
     * @return buf
     */
    public ByteBuffer storeDoubleAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeDoubleAbsolute(this, index, buf);
    }

    /**
     * Store the elements into the given byte buffer, converting each element to {@code double},
     * starting at its current position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the byte buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public ByteBuffer storeDoubleRelative(ByteBuffer buf) {
        if (buf.remaining() < 32) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeDoubleAbsolute(this, pos, buf);
        buf.position(pos + 32);
        return buf;
    }

    /**
     * Load the elements from the given byte buffer, converting each element from {@code double},
     * starting at its current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source byte buffer
     * @return a new {@code FloatQuat} holding the loaded elements
     */
    public static FloatQuat loadDouble(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadDoubleAbsolute(buf.position(), buf);
    }

    /**
     * Load the elements from the given byte buffer, converting each element from {@code double},
     * starting at the given absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements read must lie within
     * {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the source byte buffer
     * @return a new {@code FloatQuat} holding the loaded elements
     */
    public static FloatQuat loadDoubleAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadDoubleAbsolute(index, buf);
    }

    /**
     * Load the elements from the given byte buffer, converting each element from {@code double},
     * starting at its current position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source byte buffer
     * @return a new {@code FloatQuat} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the byte buffer than the
     *        position advances over; nothing is loaded and the position is unchanged
     */
    public static FloatQuat loadDoubleRelative(ByteBuffer buf) {
        if (buf.remaining() < 32) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        FloatQuat r = StoreLoad.BB_OPS.loadDoubleAbsolute(pos, buf);
        buf.position(pos + 32);
        return r;
    }

    /**
     * Store the elements into the given raw memory address, converting each element to
     * {@code double}. No bounds or liveness checks are performed.
     * <p>
     * Valid input: any value, including NaN and infinities; the memory at {@code address} must be
     * writable for all the elements.
     *
     * @param address the raw memory address
     * @return this
     */
    public FloatQuat storeDoubleUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeDoubleUnsafe(this, address);
    }

    /**
     * Load the elements from the given raw memory address, converting each element from
     * {@code double}. No bounds or liveness checks are performed.
     * <p>
     * Valid input: any value, including NaN and infinities; the memory at {@code address} must be
     * readable for all the elements.
     *
     * @param address the raw memory address
     * @return a new {@code FloatQuat} holding the loaded elements
     */
    public static FloatQuat loadDoubleUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadDoubleUnsafe(address);
    }

    /**
     * Store the elements into the given memory segment, converting each element to {@code double}.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment storeDouble(MemorySegment dest) { return StoreLoad.SEG_OPS.storeDouble(this, 0L, dest); }

    /**
     * Store the elements into the given memory segment, converting each element to {@code double},
     * starting at the given offset.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements written must lie within
     * {@code dest}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment storeDouble(long offset, MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeDouble(this, offset, dest);
    }

    /**
     * Load the elements from the given memory segment, converting each element from {@code double}.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements read must lie within
     * {@code src}.
     *
     * @param src the source memory segment
     * @return a new {@code FloatQuat} holding the loaded elements
     */
    public static FloatQuat loadDouble(MemorySegment src) { return StoreLoad.SEG_OPS.loadDouble(0L, src); }

    /**
     * Load the elements from the given memory segment, converting each element from {@code double},
     * starting at the given offset.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements read must lie within
     * {@code src}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param src the source memory segment
     * @return a new {@code FloatQuat} holding the loaded elements
     */
    public static FloatQuat loadDouble(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.loadDouble(offset, src);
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

    private abstract static class FloatQuatSegOps {
        public abstract MemorySegment store(FloatQuat self, long offset, MemorySegment dest);
        public abstract FloatQuat load(long offset, MemorySegment src);
        public abstract MemorySegment storeDouble(FloatQuat self, long offset, MemorySegment dest);
        public abstract FloatQuat loadDouble(long offset, MemorySegment src);
    }

    private static final class FloatQuatSegOpsMS extends FloatQuatSegOps {
        public MemorySegment store(FloatQuat self, long offset, MemorySegment dest) {
            dest.set(ValueLayout.JAVA_FLOAT_UNALIGNED, offset, self.x);
            dest.set(ValueLayout.JAVA_FLOAT_UNALIGNED, offset + 4L, self.y);
            dest.set(ValueLayout.JAVA_FLOAT_UNALIGNED, offset + 8L, self.z);
            dest.set(ValueLayout.JAVA_FLOAT_UNALIGNED, offset + 12L, self.w);
            return dest;
        }

        public FloatQuat load(long offset, MemorySegment src) {
            float _c0 = src.get(ValueLayout.JAVA_FLOAT_UNALIGNED, offset);
            float _c1 = src.get(ValueLayout.JAVA_FLOAT_UNALIGNED, offset + 4L);
            float _c2 = src.get(ValueLayout.JAVA_FLOAT_UNALIGNED, offset + 8L);
            float _c3 = src.get(ValueLayout.JAVA_FLOAT_UNALIGNED, offset + 12L);
            return new FloatQuat(_c0, _c1, _c2, _c3);
        }

        public MemorySegment storeDouble(FloatQuat self, long offset, MemorySegment dest) {
            dest.set(ValueLayout.JAVA_DOUBLE_UNALIGNED, offset, self.x);
            dest.set(ValueLayout.JAVA_DOUBLE_UNALIGNED, offset + 8L, self.y);
            dest.set(ValueLayout.JAVA_DOUBLE_UNALIGNED, offset + 16L, self.z);
            dest.set(ValueLayout.JAVA_DOUBLE_UNALIGNED, offset + 24L, self.w);
            return dest;
        }

        public FloatQuat loadDouble(long offset, MemorySegment src) {
            float _c0 = (float) src.get(ValueLayout.JAVA_DOUBLE_UNALIGNED, offset);
            float _c1 = (float) src.get(ValueLayout.JAVA_DOUBLE_UNALIGNED, offset + 8L);
            float _c2 = (float) src.get(ValueLayout.JAVA_DOUBLE_UNALIGNED, offset + 16L);
            float _c3 = (float) src.get(ValueLayout.JAVA_DOUBLE_UNALIGNED, offset + 24L);
            return new FloatQuat(_c0, _c1, _c2, _c3);
        }
    }

    private static final class FloatQuatSegOpsUnsafe extends FloatQuatSegOps {
        private static final FloatQuatSegOpsMS MS = new FloatQuatSegOpsMS();

        public MemorySegment store(FloatQuat self, long offset, MemorySegment dest) {
            if (dest.isReadOnly()) return MS.store(self, offset, dest);
            if (!dest.isNative()) return storeOnHeap(self, offset, dest);
            long address = dest.address() + offset;
            U.putFloat(address, self.x);
            U.putFloat(address + 4L, self.y);
            U.putFloat(address + 8L, self.z);
            U.putFloat(address + 12L, self.w);
            return dest;
        }

        private static MemorySegment storeOnHeap(FloatQuat self, long offset, MemorySegment dest) {
            byte[] bytes = HeapSegments.bytes(dest);
            if (bytes == null) return MS.store(self, offset, dest);
            long address = HeapSegments.offset(dest) + offset;
            U.putFloat(bytes, address, self.x);
            U.putFloat(bytes, address + 4L, self.y);
            U.putFloat(bytes, address + 8L, self.z);
            U.putFloat(bytes, address + 12L, self.w);
            return dest;
        }

        public FloatQuat load(long offset, MemorySegment src) {
            if (!src.isNative()) return loadOnHeap(offset, src);
            long address = src.address() + offset;
            float _c0 = U.getFloat(address);
            float _c1 = U.getFloat(address + 4L);
            float _c2 = U.getFloat(address + 8L);
            float _c3 = U.getFloat(address + 12L);
            return new FloatQuat(_c0, _c1, _c2, _c3);
        }

        private static FloatQuat loadOnHeap(long offset, MemorySegment src) {
            byte[] bytes = HeapSegments.bytes(src);
            if (bytes == null) return MS.load(offset, src);
            long address = HeapSegments.offset(src) + offset;
            float _c0 = U.getFloat(bytes, address);
            float _c1 = U.getFloat(bytes, address + 4L);
            float _c2 = U.getFloat(bytes, address + 8L);
            float _c3 = U.getFloat(bytes, address + 12L);
            return new FloatQuat(_c0, _c1, _c2, _c3);
        }

        public MemorySegment storeDouble(FloatQuat self, long offset, MemorySegment dest) {
            if (dest.isReadOnly()) return MS.storeDouble(self, offset, dest);
            if (!dest.isNative()) return storeDoubleOnHeap(self, offset, dest);
            long address = dest.address() + offset;
            U.putDouble(address, self.x);
            U.putDouble(address + 8L, self.y);
            U.putDouble(address + 16L, self.z);
            U.putDouble(address + 24L, self.w);
            return dest;
        }

        private static MemorySegment storeDoubleOnHeap(FloatQuat self, long offset, MemorySegment dest) {
            byte[] bytes = HeapSegments.bytes(dest);
            if (bytes == null) return MS.storeDouble(self, offset, dest);
            long address = HeapSegments.offset(dest) + offset;
            U.putDouble(bytes, address, self.x);
            U.putDouble(bytes, address + 8L, self.y);
            U.putDouble(bytes, address + 16L, self.z);
            U.putDouble(bytes, address + 24L, self.w);
            return dest;
        }

        public FloatQuat loadDouble(long offset, MemorySegment src) {
            if (!src.isNative()) return loadDoubleOnHeap(offset, src);
            long address = src.address() + offset;
            float _c0 = (float) U.getDouble(address);
            float _c1 = (float) U.getDouble(address + 8L);
            float _c2 = (float) U.getDouble(address + 16L);
            float _c3 = (float) U.getDouble(address + 24L);
            return new FloatQuat(_c0, _c1, _c2, _c3);
        }

        private static FloatQuat loadDoubleOnHeap(long offset, MemorySegment src) {
            byte[] bytes = HeapSegments.bytes(src);
            if (bytes == null) return MS.loadDouble(offset, src);
            long address = HeapSegments.offset(src) + offset;
            float _c0 = (float) U.getDouble(bytes, address);
            float _c1 = (float) U.getDouble(bytes, address + 8L);
            float _c2 = (float) U.getDouble(bytes, address + 16L);
            float _c3 = (float) U.getDouble(bytes, address + 24L);
            return new FloatQuat(_c0, _c1, _c2, _c3);
        }
    }

    private abstract static class FloatQuatBbOps {
        public abstract FloatBuffer storeAbsolute(FloatQuat self, int index, FloatBuffer buf);
        public abstract FloatQuat loadAbsolute(int index, FloatBuffer buf);
        public abstract ByteBuffer storeAbsolute(FloatQuat self, int index, ByteBuffer buf);
        public abstract FloatQuat loadAbsolute(int index, ByteBuffer buf);
        public abstract DoubleBuffer storeAbsolute(FloatQuat self, int index, DoubleBuffer buf);
        public abstract FloatQuat loadAbsolute(int index, DoubleBuffer buf);
        public abstract ByteBuffer storeDoubleAbsolute(FloatQuat self, int index, ByteBuffer buf);
        public abstract FloatQuat loadDoubleAbsolute(int index, ByteBuffer buf);
    }

    private static final class FloatQuatBbOpsApi extends FloatQuatBbOps {
        public FloatBuffer storeAbsolute(FloatQuat self, int index, FloatBuffer buf) {
            buf.put(index, self.x);
            buf.put(index + 1, self.y);
            buf.put(index + 2, self.z);
            buf.put(index + 3, self.w);
            return buf;
        }

        public FloatQuat loadAbsolute(int index, FloatBuffer buf) {
            float _c0 = buf.get(index);
            float _c1 = buf.get(index + 1);
            float _c2 = buf.get(index + 2);
            float _c3 = buf.get(index + 3);
            return new FloatQuat(_c0, _c1, _c2, _c3);
        }

        public ByteBuffer storeAbsolute(FloatQuat self, int index, ByteBuffer buf) {
            buf.putFloat(index, self.x);
            buf.putFloat(index + 4, self.y);
            buf.putFloat(index + 8, self.z);
            buf.putFloat(index + 12, self.w);
            return buf;
        }

        public FloatQuat loadAbsolute(int index, ByteBuffer buf) {
            float _c0 = buf.getFloat(index);
            float _c1 = buf.getFloat(index + 4);
            float _c2 = buf.getFloat(index + 8);
            float _c3 = buf.getFloat(index + 12);
            return new FloatQuat(_c0, _c1, _c2, _c3);
        }

        public DoubleBuffer storeAbsolute(FloatQuat self, int index, DoubleBuffer buf) {
            buf.put(index, self.x);
            buf.put(index + 1, self.y);
            buf.put(index + 2, self.z);
            buf.put(index + 3, self.w);
            return buf;
        }

        public FloatQuat loadAbsolute(int index, DoubleBuffer buf) {
            float _c0 = (float) buf.get(index);
            float _c1 = (float) buf.get(index + 1);
            float _c2 = (float) buf.get(index + 2);
            float _c3 = (float) buf.get(index + 3);
            return new FloatQuat(_c0, _c1, _c2, _c3);
        }

        public ByteBuffer storeDoubleAbsolute(FloatQuat self, int index, ByteBuffer buf) {
            buf.putDouble(index, self.x);
            buf.putDouble(index + 8, self.y);
            buf.putDouble(index + 16, self.z);
            buf.putDouble(index + 24, self.w);
            return buf;
        }

        public FloatQuat loadDoubleAbsolute(int index, ByteBuffer buf) {
            float _c0 = (float) buf.getDouble(index);
            float _c1 = (float) buf.getDouble(index + 8);
            float _c2 = (float) buf.getDouble(index + 16);
            float _c3 = (float) buf.getDouble(index + 24);
            return new FloatQuat(_c0, _c1, _c2, _c3);
        }
    }

    private static final class FloatQuatBbOpsUnsafe extends FloatQuatBbOps {
        private static final FloatQuatBbOpsApi API = new FloatQuatBbOpsApi();

        public FloatBuffer storeAbsolute(FloatQuat self, int index, FloatBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return API.storeAbsolute(self, index, buf);
            long address = U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 4L;
            U.putFloat(address, self.x);
            U.putFloat(address + 4L, self.y);
            U.putFloat(address + 8L, self.z);
            U.putFloat(address + 12L, self.w);
            return buf;
        }

        public FloatQuat loadAbsolute(int index, FloatBuffer buf) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return API.loadAbsolute(index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 4L;
            float _c0 = _U.getFloat(address);
            float _c1 = _U.getFloat(address + 4L);
            float _c2 = _U.getFloat(address + 8L);
            float _c3 = _U.getFloat(address + 12L);
            return new FloatQuat(_c0, _c1, _c2, _c3);
        }

        public ByteBuffer storeAbsolute(FloatQuat self, int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return storeAbsoluteElse(self, index, buf);
            long address = U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            U.putFloat(address, self.x);
            U.putFloat(address + 4L, self.y);
            U.putFloat(address + 8L, self.z);
            U.putFloat(address + 12L, self.w);
            return buf;
        }

        private static ByteBuffer storeAbsoluteElse(FloatQuat self, int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.storeAbsolute(self, index, buf);
            long address = U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            U.putFloat(bytes, address, self.x);
            U.putFloat(bytes, address + 4L, self.y);
            U.putFloat(bytes, address + 8L, self.z);
            U.putFloat(bytes, address + 12L, self.w);
            return buf;
        }

        public FloatQuat loadAbsolute(int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return loadAbsoluteElse(index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            float _c0 = _U.getFloat(address);
            float _c1 = _U.getFloat(address + 4L);
            float _c2 = _U.getFloat(address + 8L);
            float _c3 = _U.getFloat(address + 12L);
            return new FloatQuat(_c0, _c1, _c2, _c3);
        }

        private static FloatQuat loadAbsoluteElse(int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.loadAbsolute(index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            float _c0 = _U.getFloat(bytes, address);
            float _c1 = _U.getFloat(bytes, address + 4L);
            float _c2 = _U.getFloat(bytes, address + 8L);
            float _c3 = _U.getFloat(bytes, address + 12L);
            return new FloatQuat(_c0, _c1, _c2, _c3);
        }

        public DoubleBuffer storeAbsolute(FloatQuat self, int index, DoubleBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return API.storeAbsolute(self, index, buf);
            long address = U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 8L;
            U.putDouble(address, self.x);
            U.putDouble(address + 8L, self.y);
            U.putDouble(address + 16L, self.z);
            U.putDouble(address + 24L, self.w);
            return buf;
        }

        public FloatQuat loadAbsolute(int index, DoubleBuffer buf) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return API.loadAbsolute(index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 8L;
            float _c0 = (float) _U.getDouble(address);
            float _c1 = (float) _U.getDouble(address + 8L);
            float _c2 = (float) _U.getDouble(address + 16L);
            float _c3 = (float) _U.getDouble(address + 24L);
            return new FloatQuat(_c0, _c1, _c2, _c3);
        }

        public ByteBuffer storeDoubleAbsolute(FloatQuat self, int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return storeDoubleAbsoluteElse(self, index, buf);
            long address = U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            U.putDouble(address, self.x);
            U.putDouble(address + 8L, self.y);
            U.putDouble(address + 16L, self.z);
            U.putDouble(address + 24L, self.w);
            return buf;
        }

        private static ByteBuffer storeDoubleAbsoluteElse(FloatQuat self, int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.storeDoubleAbsolute(self, index, buf);
            long address = U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            U.putDouble(bytes, address, self.x);
            U.putDouble(bytes, address + 8L, self.y);
            U.putDouble(bytes, address + 16L, self.z);
            U.putDouble(bytes, address + 24L, self.w);
            return buf;
        }

        public FloatQuat loadDoubleAbsolute(int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return loadDoubleAbsoluteElse(index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            float _c0 = (float) _U.getDouble(address);
            float _c1 = (float) _U.getDouble(address + 8L);
            float _c2 = (float) _U.getDouble(address + 16L);
            float _c3 = (float) _U.getDouble(address + 24L);
            return new FloatQuat(_c0, _c1, _c2, _c3);
        }

        private static FloatQuat loadDoubleAbsoluteElse(int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.loadDoubleAbsolute(index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            float _c0 = (float) _U.getDouble(bytes, address);
            float _c1 = (float) _U.getDouble(bytes, address + 8L);
            float _c2 = (float) _U.getDouble(bytes, address + 16L);
            float _c3 = (float) _U.getDouble(bytes, address + 24L);
            return new FloatQuat(_c0, _c1, _c2, _c3);
        }
    }

    private abstract static class FloatQuatRawOps {
        public abstract FloatQuat storeUnsafe(FloatQuat self, long address);
        public abstract FloatQuat loadUnsafe(long address);
        public abstract FloatQuat storeDoubleUnsafe(FloatQuat self, long address);
        public abstract FloatQuat loadDoubleUnsafe(long address);
    }

    private static final class FloatQuatRawOpsApi extends FloatQuatRawOps {
        public FloatQuat storeUnsafe(FloatQuat self, long address) {
            self.store(0L, virtualMemory().asSlice(address, 16L));
            return self;
        }

        public FloatQuat loadUnsafe(long address) {
            return FloatQuat.load(0L, virtualMemory().asSlice(address, 16L));
        }

        public FloatQuat storeDoubleUnsafe(FloatQuat self, long address) {
            self.storeDouble(0L, virtualMemory().asSlice(address, 32L));
            return self;
        }

        public FloatQuat loadDoubleUnsafe(long address) {
            return FloatQuat.loadDouble(0L, virtualMemory().asSlice(address, 32L));
        }
    }

    private static final class FloatQuatRawOpsUnsafe extends FloatQuatRawOps {
        public FloatQuat storeUnsafe(FloatQuat self, long address) {
            U.putFloat(address, self.x);
            U.putFloat(address + 4L, self.y);
            U.putFloat(address + 8L, self.z);
            U.putFloat(address + 12L, self.w);
            return self;
        }

        public FloatQuat storeHeap(FloatQuat self, byte[] bytes, long address) {
            U.putFloat(bytes, address, self.x);
            U.putFloat(bytes, address + 4L, self.y);
            U.putFloat(bytes, address + 8L, self.z);
            U.putFloat(bytes, address + 12L, self.w);
            return self;
        }

        public FloatQuat loadUnsafe(long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            float _c0 = _U.getFloat(address);
            float _c1 = _U.getFloat(address + 4L);
            float _c2 = _U.getFloat(address + 8L);
            float _c3 = _U.getFloat(address + 12L);
            return new FloatQuat(_c0, _c1, _c2, _c3);
        }

        public FloatQuat loadHeap(byte[] bytes, long address) {
            float _c0 = U.getFloat(bytes, address);
            float _c1 = U.getFloat(bytes, address + 4L);
            float _c2 = U.getFloat(bytes, address + 8L);
            float _c3 = U.getFloat(bytes, address + 12L);
            return new FloatQuat(_c0, _c1, _c2, _c3);
        }

        public FloatQuat storeDoubleUnsafe(FloatQuat self, long address) {
            U.putDouble(address, self.x);
            U.putDouble(address + 8L, self.y);
            U.putDouble(address + 16L, self.z);
            U.putDouble(address + 24L, self.w);
            return self;
        }

        public FloatQuat storeDoubleHeap(FloatQuat self, byte[] bytes, long address) {
            U.putDouble(bytes, address, self.x);
            U.putDouble(bytes, address + 8L, self.y);
            U.putDouble(bytes, address + 16L, self.z);
            U.putDouble(bytes, address + 24L, self.w);
            return self;
        }

        public FloatQuat loadDoubleUnsafe(long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            float _c0 = (float) _U.getDouble(address);
            float _c1 = (float) _U.getDouble(address + 8L);
            float _c2 = (float) _U.getDouble(address + 16L);
            float _c3 = (float) _U.getDouble(address + 24L);
            return new FloatQuat(_c0, _c1, _c2, _c3);
        }

        public FloatQuat loadDoubleHeap(byte[] bytes, long address) {
            float _c0 = (float) U.getDouble(bytes, address);
            float _c1 = (float) U.getDouble(bytes, address + 8L);
            float _c2 = (float) U.getDouble(bytes, address + 16L);
            float _c3 = (float) U.getDouble(bytes, address + 24L);
            return new FloatQuat(_c0, _c1, _c2, _c3);
        }
    }
}
