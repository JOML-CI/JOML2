// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2;

import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import org.joml2.internal.unsafe.HeapSegments;
import static org.joml2.internal.unsafe.UnsafeOpsHolder.U;
import java.nio.ByteOrder;
import org.joml2.internal.unsafe.UnsafeCopy;
import static org.joml2.internal.unsafe.VirtualMemoryHolder.virtualMemory;

/**
 * Immutable quaternion of double-precision {@code double} components, declared as a value record.
 * <p>
 * Operations leave their operands unchanged. If the result equals an operand, JOML may return that
 * operand. Value records have no identity and the JVM may flatten them.
 * <p>
 * A rotation is a unit quaternion. The operations that apply this quaternion as a rotation - the
 * transforms, the matrix conversions, the Euler angles, {@code angleTo} and {@code rotateTowards} -
 * assume unit length and do not divide it out. A value that has drifted from unit length (after
 * many multiplications, say) gives wrong results rather than an error: {@code normalize} it first.
 * <p>
 * {@code equals} compares component bits using {@code Double.doubleToLongBits}. It distinguishes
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
public value record DoubleQuat(double x, double y, double z, double w) {
    /** Bytes per value in the default {@code store}/{@code load} layout. */
    public static final int BYTES = 32;

    /** The zero quaternion (all components 0). */
    public static final DoubleQuat ZERO = new DoubleQuat(0, 0, 0, 0);

    /** The identity quaternion. */
    public static final DoubleQuat IDENTITY = new DoubleQuat();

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
    public DoubleQuat(double x, double y, double z, double w) {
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
    public DoubleQuat() {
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
    public static DoubleQuat[] newArray(int length) {
        return (DoubleQuat[]) org.joml2.internal.value.FlatArrays.newArray(DoubleQuat.class, length, ZERO);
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
    public static DoubleQuat[] newArray(int length, DoubleQuat init) {
        return (DoubleQuat[]) org.joml2.internal.value.FlatArrays.newArray(DoubleQuat.class, length, init);
    }

    /** {@return the {@code x} component} <p>Valid input: any value, including NaN and infinities. */
    public double x() { return x; }

    /** {@return the {@code y} component} <p>Valid input: any value, including NaN and infinities. */
    public double y() { return y; }

    /** {@return the {@code z} component} <p>Valid input: any value, including NaN and infinities. */
    public double z() { return z; }

    /** {@return the {@code w} component} <p>Valid input: any value, including NaN and infinities. */
    public double w() { return w; }

    /**
     * Create a rotation uniformly distributed over all rotations, drawing the 3 samples of
     * {@code makeUniformRotation} from {@code rng}, each with {@code rng.nextDouble()}, in
     * parameter order.
     * <p>
     * Valid input: any value.
     *
     * @param rng the random number generator to draw the 3 samples from
     * @return the resulting quaternion
     */
    public static DoubleQuat makeRandomRotation(java.util.Random rng) {
        return makeUniformRotation(rng.nextDouble(), rng.nextDouble(), rng.nextDouble());
    }

    /**
     * Invert this quaternion.
     * <p>
     * Valid input: this quaternion must be non-zero.
     *
     * @return the resulting quaternion
     */
    public DoubleQuat invert() {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t3_inv = 1.0 / java.lang.Math.fma(this.w, this.w, java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y)));
            return new DoubleQuat(-(this.x * _t3_inv), -(this.y * _t3_inv), -(this.z * _t3_inv), this.w * _t3_inv);
        } else {
            double _t3_inv = 1.0 / (this.w * this.w + (this.z * this.z + (this.x * this.x + this.y * this.y)));
            return new DoubleQuat(-(this.x * _t3_inv), -(this.y * _t3_inv), -(this.z * _t3_inv), this.w * _t3_inv);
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
    public DoubleQuat invertProduct(DoubleQuat other) {
        double otherX = other.x;
        double otherY = other.y;
        double otherZ = other.z;
        double otherW = other.w;
        if (!org.joml2.internal.FmaSwitch.ON) return invertProduct_mulAdd(otherX, otherY, otherZ, otherW);
        double _t20 = java.lang.Math.fma(otherX, this.w, otherW * this.x) + java.lang.Math.fma(otherZ, this.y, -(otherY * this.z));
        double _t21 = java.lang.Math.fma(otherW, this.w, -otherX * this.x) - java.lang.Math.fma(otherY, this.y, otherZ * this.z);
        double _t22 = java.lang.Math.fma(otherY, this.x, otherZ * this.w) + java.lang.Math.fma(otherW, this.z, -otherX * this.y);
        double _t23 = java.lang.Math.fma(otherX, this.z, otherW * this.y) + java.lang.Math.fma(otherY, this.w, -(otherZ * this.x));
        double _t27_inv = 1.0 / java.lang.Math.fma(_t21, _t21, java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t23, _t23, _t20 * _t20)));
        return new DoubleQuat(-(_t20 * _t27_inv), -(_t23 * _t27_inv), -(_t22 * _t27_inv), _t21 * _t27_inv);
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
    public DoubleQuat invertProduct(double otherX, double otherY, double otherZ, double otherW) {
        if (!org.joml2.internal.FmaSwitch.ON) return invertProduct_mulAdd(otherX, otherY, otherZ, otherW);
        double _t20 = java.lang.Math.fma(otherX, this.w, otherW * this.x) + java.lang.Math.fma(otherZ, this.y, -(otherY * this.z));
        double _t21 = java.lang.Math.fma(otherW, this.w, -otherX * this.x) - java.lang.Math.fma(otherY, this.y, otherZ * this.z);
        double _t22 = java.lang.Math.fma(otherY, this.x, otherZ * this.w) + java.lang.Math.fma(otherW, this.z, -otherX * this.y);
        double _t23 = java.lang.Math.fma(otherX, this.z, otherW * this.y) + java.lang.Math.fma(otherY, this.w, -(otherZ * this.x));
        double _t27_inv = 1.0 / java.lang.Math.fma(_t21, _t21, java.lang.Math.fma(_t22, _t22, java.lang.Math.fma(_t23, _t23, _t20 * _t20)));
        return new DoubleQuat(-(_t20 * _t27_inv), -(_t23 * _t27_inv), -(_t22 * _t27_inv), _t21 * _t27_inv);
    }

    /** {@code invertProduct} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat invertProduct_mulAdd(double otherX, double otherY, double otherZ, double otherW) {
        double _t20 = otherX * this.w + otherW * this.x + (otherZ * this.y - otherY * this.z);
        double _t21 = otherW * this.w - otherX * this.x - (otherY * this.y + otherZ * this.z);
        double _t22 = otherY * this.x + otherZ * this.w + (otherW * this.z - otherX * this.y);
        double _t23 = otherX * this.z + otherW * this.y + (otherY * this.w - otherZ * this.x);
        double _t27_inv = 1.0 / (_t21 * _t21 + (_t22 * _t22 + (_t23 * _t23 + _t20 * _t20)));
        return new DoubleQuat(-(_t20 * _t27_inv), -(_t23 * _t27_inv), -(_t22 * _t27_inv), _t21 * _t27_inv);
    }

    /**
     * Add {@code other} to this quaternion.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the quaternion to add
     * @return the resulting quaternion
     */
    public DoubleQuat add(DoubleQuat other) {
        double otherX = other.x;
        double otherY = other.y;
        double otherZ = other.z;
        double otherW = other.w;
        return new DoubleQuat(otherX + this.x, otherY + this.y, otherZ + this.z, otherW + this.w);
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
    public DoubleQuat add(double otherX, double otherY, double otherZ, double otherW) {
        return new DoubleQuat(otherX + this.x, otherY + this.y, otherZ + this.z, otherW + this.w);
    }

    /**
     * Multiply each component of this quaternion by {@code scalar}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param scalar the factor to multiply each component by
     * @return the resulting quaternion
     */
    public DoubleQuat mul(double scalar) {
        return new DoubleQuat(scalar * this.x, scalar * this.y, scalar * this.z, scalar * this.w);
    }

    /**
     * Negate this quaternion.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the resulting quaternion
     */
    public DoubleQuat negate() {
        return new DoubleQuat(-this.x, -this.y, -this.z, -this.w);
    }

    /**
     * Subtract {@code other} from this quaternion.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the quaternion to subtract
     * @return the resulting quaternion
     */
    public DoubleQuat sub(DoubleQuat other) {
        double otherX = other.x;
        double otherY = other.y;
        double otherZ = other.z;
        double otherW = other.w;
        return new DoubleQuat(this.x - otherX, this.y - otherY, this.z - otherZ, this.w - otherW);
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
    public DoubleQuat sub(double otherX, double otherY, double otherZ, double otherW) {
        return new DoubleQuat(this.x - otherX, this.y - otherY, this.z - otherZ, this.w - otherW);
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
    public static DoubleQuat makeUniformRotation(double u1, double u2, double u3) {
        double _t0 = java.lang.Math.sqrt(u1);
        double _t1 = u2 * 6.283185307179586;
        double _t3 = u3 * 6.283185307179586;
        double _t4 = java.lang.Math.sqrt(1.0 - u1);
        return new DoubleQuat(Math.sinWithCos(_t1) * _t4, Math.cosWithSin(_t1) * _t4, Math.sinWithCos(_t3) * _t0, Math.cosWithSin(_t3) * _t0);
    }

    /**
     * Convert this quaternion to {@code float} precision, returning the result as a new instance.
     * <p>
     * The conversion may lose precision or range.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return a new {@code FloatQuat} holding the result
     */
    public FloatQuat toFloat() {
        return new FloatQuat((float) this.x, (float) this.y, (float) this.z, (float) this.w);
    }

    /**
     * Create the rotation (real) part of the unit dual quaternion {@code dq}.
     * <p>
     * Valid input: {@code dq} must be a unit dual quaternion.
     *
     * @param dq the dual quaternion to convert
     * @return the resulting quaternion
     */
    public static DoubleQuat makeFromDualQuat(DoubleDualQuat dq) {
        double dqRX = dq.rX();
        double dqRY = dq.rY();
        double dqRZ = dq.rZ();
        double dqRW = dq.rW();
        return new DoubleQuat(dqRX, dqRY, dqRZ, dqRW);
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
    public static DoubleQuat makeFromDualQuat(double dqRX, double dqRY, double dqRZ, double dqRW, double dqDX, double dqDY, double dqDZ, double dqDW) {
        return new DoubleQuat(dqRX, dqRY, dqRZ, dqRW);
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
    public static DoubleQuat makeFromMatrix(Double3x3 m) {
        double _m_m00 = m.m00();
        double _m_m11 = m.m11();
        double _t0 = _m_m00 + _m_m11;
        double _m_m22 = m.m22();
        double _t10 = _m_m22 + _t0;
        double _t14 = 1.0 + _t10;
        double _t15 = 1.0 + (_m_m00 - (_m_m11 + _m_m22));
        double _t16 = 1.0 + (_m_m11 - (_m_m00 + _m_m22));
        double _t17 = 1.0 + (_m_m22 - _t0);
        double _m_m21 = m.m21();
        double _m_m12 = m.m12();
        double _m_m01 = m.m01();
        double _m_m10 = m.m10();
        double _m_m02 = m.m02();
        double _m_m20 = m.m20();
        return makeFromMatrix_s4b73775e_1(m, _m_m21 - _m_m12, _m_m01 + _m_m10, _m_m02 + _m_m20, _m_m02 - _m_m20, _m_m12 + _m_m21, _m_m10 - _m_m01, _t10, _t14, _t15, _t16, _t17, 0.5 * (1.0 / java.lang.Math.sqrt(_t14)), 0.5 * (1.0 / java.lang.Math.sqrt(_t16)), 0.5 * (1.0 / java.lang.Math.sqrt(_t17)), 0.5 * (1.0 / java.lang.Math.sqrt(_t15)));
    }

    /** Piece 2 of {@code makeFromMatrix}, split to fit the inline budget; reached only through it. */
    private static DoubleQuat makeFromMatrix_s4b73775e_1(Double3x3 m, double _t1, double _t4, double _t6, double _t7, double _t8, double _t9, double _t10, double _t14, double _t15, double _t16, double _t17, double _sp0, double _sp1, double _sp2, double _sp3) {
        double _sfx0, _sfx1, _sfx2, _sfx3;
        if (_t10 > 0.0) {
            _sfx0 = _sp0 * _t1;
            _sfx1 = _sp0 * _t7;
            _sfx2 = _sp0 * _t9;
            _sfx3 = 0.5 * java.lang.Math.sqrt(_t14);
        } else {
            double _m_m11 = m.m11();
            double _m_m22 = m.m22();
            if (m.m00() > Math.max(_m_m11, _m_m22)) {
                _sfx0 = 0.5 * java.lang.Math.sqrt(_t15);
                _sfx1 = _sp3 * _t4;
                _sfx2 = _sp3 * _t6;
                _sfx3 = _sp3 * _t1;
            } else {
                if (_m_m11 > _m_m22) {
                    _sfx0 = _sp1 * _t4;
                    _sfx1 = 0.5 * java.lang.Math.sqrt(_t16);
                    _sfx2 = _sp1 * _t8;
                    _sfx3 = _sp1 * _t7;
                } else {
                    _sfx0 = _sp2 * _t6;
                    _sfx1 = _sp2 * _t8;
                    _sfx2 = 0.5 * java.lang.Math.sqrt(_t17);
                    _sfx3 = _sp2 * _t9;
                }
            }
        }
        return new DoubleQuat(_sfx0, _sfx1, _sfx2, _sfx3);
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
    public static DoubleQuat makeFromMatrix(Double3x4 m) {
        double _m_m00 = m.m00();
        double _m_m11 = m.m11();
        double _t0 = _m_m00 + _m_m11;
        double _m_m22 = m.m22();
        double _t10 = _m_m22 + _t0;
        double _t14 = 1.0 + _t10;
        double _t15 = 1.0 + (_m_m00 - (_m_m11 + _m_m22));
        double _t16 = 1.0 + (_m_m11 - (_m_m00 + _m_m22));
        double _t17 = 1.0 + (_m_m22 - _t0);
        double _m_m21 = m.m21();
        double _m_m12 = m.m12();
        double _m_m01 = m.m01();
        double _m_m10 = m.m10();
        double _m_m02 = m.m02();
        double _m_m20 = m.m20();
        return makeFromMatrix_s4d24221f_1(m, _m_m21 - _m_m12, _m_m01 + _m_m10, _m_m02 + _m_m20, _m_m02 - _m_m20, _m_m12 + _m_m21, _m_m10 - _m_m01, _t10, _t14, _t15, _t16, _t17, 0.5 * (1.0 / java.lang.Math.sqrt(_t14)), 0.5 * (1.0 / java.lang.Math.sqrt(_t16)), 0.5 * (1.0 / java.lang.Math.sqrt(_t17)), 0.5 * (1.0 / java.lang.Math.sqrt(_t15)));
    }

    /** Piece 2 of {@code makeFromMatrix}, split to fit the inline budget; reached only through it. */
    private static DoubleQuat makeFromMatrix_s4d24221f_1(Double3x4 m, double _t1, double _t4, double _t6, double _t7, double _t8, double _t9, double _t10, double _t14, double _t15, double _t16, double _t17, double _sp0, double _sp1, double _sp2, double _sp3) {
        double _sfx0, _sfx1, _sfx2, _sfx3;
        if (_t10 > 0.0) {
            _sfx0 = _sp0 * _t1;
            _sfx1 = _sp0 * _t7;
            _sfx2 = _sp0 * _t9;
            _sfx3 = 0.5 * java.lang.Math.sqrt(_t14);
        } else {
            double _m_m11 = m.m11();
            double _m_m22 = m.m22();
            if (m.m00() > Math.max(_m_m11, _m_m22)) {
                _sfx0 = 0.5 * java.lang.Math.sqrt(_t15);
                _sfx1 = _sp3 * _t4;
                _sfx2 = _sp3 * _t6;
                _sfx3 = _sp3 * _t1;
            } else {
                if (_m_m11 > _m_m22) {
                    _sfx0 = _sp1 * _t4;
                    _sfx1 = 0.5 * java.lang.Math.sqrt(_t16);
                    _sfx2 = _sp1 * _t8;
                    _sfx3 = _sp1 * _t7;
                } else {
                    _sfx0 = _sp2 * _t6;
                    _sfx1 = _sp2 * _t8;
                    _sfx2 = 0.5 * java.lang.Math.sqrt(_t17);
                    _sfx3 = _sp2 * _t9;
                }
            }
        }
        return new DoubleQuat(_sfx0, _sfx1, _sfx2, _sfx3);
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
    public static DoubleQuat makeFromMatrix(Double4x4 m) {
        double _m_m00 = m.m00();
        double _m_m11 = m.m11();
        double _t0 = _m_m00 + _m_m11;
        double _m_m22 = m.m22();
        double _t10 = _m_m22 + _t0;
        double _t14 = 1.0 + _t10;
        double _t15 = 1.0 + (_m_m00 - (_m_m11 + _m_m22));
        double _t16 = 1.0 + (_m_m11 - (_m_m00 + _m_m22));
        double _t17 = 1.0 + (_m_m22 - _t0);
        double _m_m21 = m.m21();
        double _m_m12 = m.m12();
        double _m_m01 = m.m01();
        double _m_m10 = m.m10();
        double _m_m02 = m.m02();
        double _m_m20 = m.m20();
        return makeFromMatrix_sf93a4716_1(m, _m_m21 - _m_m12, _m_m01 + _m_m10, _m_m02 + _m_m20, _m_m02 - _m_m20, _m_m12 + _m_m21, _m_m10 - _m_m01, _t10, _t14, _t15, _t16, _t17, 0.5 * (1.0 / java.lang.Math.sqrt(_t14)), 0.5 * (1.0 / java.lang.Math.sqrt(_t16)), 0.5 * (1.0 / java.lang.Math.sqrt(_t17)), 0.5 * (1.0 / java.lang.Math.sqrt(_t15)));
    }

    /** Piece 2 of {@code makeFromMatrix}, split to fit the inline budget; reached only through it. */
    private static DoubleQuat makeFromMatrix_sf93a4716_1(Double4x4 m, double _t1, double _t4, double _t6, double _t7, double _t8, double _t9, double _t10, double _t14, double _t15, double _t16, double _t17, double _sp0, double _sp1, double _sp2, double _sp3) {
        double _sfx0, _sfx1, _sfx2, _sfx3;
        if (_t10 > 0.0) {
            _sfx0 = _sp0 * _t1;
            _sfx1 = _sp0 * _t7;
            _sfx2 = _sp0 * _t9;
            _sfx3 = 0.5 * java.lang.Math.sqrt(_t14);
        } else {
            double _m_m11 = m.m11();
            double _m_m22 = m.m22();
            if (m.m00() > Math.max(_m_m11, _m_m22)) {
                _sfx0 = 0.5 * java.lang.Math.sqrt(_t15);
                _sfx1 = _sp3 * _t4;
                _sfx2 = _sp3 * _t6;
                _sfx3 = _sp3 * _t1;
            } else {
                if (_m_m11 > _m_m22) {
                    _sfx0 = _sp1 * _t4;
                    _sfx1 = 0.5 * java.lang.Math.sqrt(_t16);
                    _sfx2 = _sp1 * _t8;
                    _sfx3 = _sp1 * _t7;
                } else {
                    _sfx0 = _sp2 * _t6;
                    _sfx1 = _sp2 * _t8;
                    _sfx2 = 0.5 * java.lang.Math.sqrt(_t17);
                    _sfx3 = _sp2 * _t9;
                }
            }
        }
        return new DoubleQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /**
     * Convert this quaternion to a pure-rotation dual quaternion (zero dual part).
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat toDualQuat() {
        return new DoubleDualQuat(this.x, this.y, this.z, this.w, 0.0, 0.0, 0.0, 0.0);
    }

    /**
     * Compute the matrix representation of this quaternion.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @return the resulting matrix
     */
    public Double4x4 toMatrix() {
        if (!org.joml2.internal.FmaSwitch.ON) return toMatrix_mulAdd();
        double _t0 = this.z * this.z;
        double _t1 = this.z * this.w;
        double _t2 = this.y * this.w;
        return new Double4x4(java.lang.Math.fma(-2.0, java.lang.Math.fma(this.y, this.y, _t0), 1.0), 2.0 * java.lang.Math.fma(this.x, this.y, -_t1), 2.0 * java.lang.Math.fma(this.x, this.z, _t2), 0.0, 2.0 * java.lang.Math.fma(this.x, this.y, _t1), java.lang.Math.fma(-2.0, java.lang.Math.fma(this.x, this.x, _t0), 1.0), 2.0 * java.lang.Math.fma(this.y, this.z, -(this.x * this.w)), 0.0, 2.0 * java.lang.Math.fma(this.x, this.z, -_t2), 2.0 * java.lang.Math.fma(this.x, this.w, this.y * this.z), java.lang.Math.fma(-2.0, java.lang.Math.fma(this.x, this.x, this.y * this.y), 1.0), 0.0, 0.0, 0.0, 0.0, 1.0, Joml.BIT_RIGID);
    }

    /** {@code toMatrix} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double4x4 toMatrix_mulAdd() {
        double _t0 = this.z * this.z;
        double _t1 = this.z * this.w;
        double _t2 = this.y * this.w;
        return new Double4x4(1.0 - 2.0 * (this.y * this.y + _t0), 2.0 * (this.x * this.y - _t1), 2.0 * (this.x * this.z + _t2), 0.0, 2.0 * (this.x * this.y + _t1), 1.0 - 2.0 * (this.x * this.x + _t0), 2.0 * (this.y * this.z - this.x * this.w), 0.0, 2.0 * (this.x * this.z - _t2), 2.0 * (this.x * this.w + this.y * this.z), 1.0 - 2.0 * (this.x * this.x + this.y * this.y), 0.0, 0.0, 0.0, 0.0, 1.0, Joml.BIT_RIGID);
    }

    /**
     * Compute the 3x3 rotation matrix representation of this quaternion.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @return the resulting matrix
     */
    public Double3x3 toMatrix3x3() {
        if (!org.joml2.internal.FmaSwitch.ON) return toMatrix3x3_mulAdd();
        double _t0 = this.z * this.z;
        double _t1 = this.z * this.w;
        double _t2 = this.y * this.w;
        return new Double3x3(java.lang.Math.fma(-2.0, java.lang.Math.fma(this.y, this.y, _t0), 1.0), 2.0 * java.lang.Math.fma(this.x, this.y, -_t1), 2.0 * java.lang.Math.fma(this.x, this.z, _t2), 2.0 * java.lang.Math.fma(this.x, this.y, _t1), java.lang.Math.fma(-2.0, java.lang.Math.fma(this.x, this.x, _t0), 1.0), 2.0 * java.lang.Math.fma(this.y, this.z, -(this.x * this.w)), 2.0 * java.lang.Math.fma(this.x, this.z, -_t2), 2.0 * java.lang.Math.fma(this.x, this.w, this.y * this.z), java.lang.Math.fma(-2.0, java.lang.Math.fma(this.x, this.x, this.y * this.y), 1.0), 0);
    }

    /** {@code toMatrix3x3} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3x3 toMatrix3x3_mulAdd() {
        double _t0 = this.z * this.z;
        double _t1 = this.z * this.w;
        double _t2 = this.y * this.w;
        return new Double3x3(1.0 - 2.0 * (this.y * this.y + _t0), 2.0 * (this.x * this.y - _t1), 2.0 * (this.x * this.z + _t2), 2.0 * (this.x * this.y + _t1), 1.0 - 2.0 * (this.x * this.x + _t0), 2.0 * (this.y * this.z - this.x * this.w), 2.0 * (this.x * this.z - _t2), 2.0 * (this.x * this.w + this.y * this.z), 1.0 - 2.0 * (this.x * this.x + this.y * this.y), 0);
    }

    /**
     * Compute the 3x4 matrix representation of this quaternion (the omitted last row is implicitly
     * {@code 0, 0, 0, 1}).
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @return the resulting matrix
     */
    public Double3x4 toMatrix3x4() {
        if (!org.joml2.internal.FmaSwitch.ON) return toMatrix3x4_mulAdd();
        double _t0 = this.z * this.z;
        double _t1 = this.z * this.w;
        double _t2 = this.y * this.w;
        return new Double3x4(java.lang.Math.fma(-2.0, java.lang.Math.fma(this.y, this.y, _t0), 1.0), 2.0 * java.lang.Math.fma(this.x, this.y, -_t1), 2.0 * java.lang.Math.fma(this.x, this.z, _t2), 0.0, 2.0 * java.lang.Math.fma(this.x, this.y, _t1), java.lang.Math.fma(-2.0, java.lang.Math.fma(this.x, this.x, _t0), 1.0), 2.0 * java.lang.Math.fma(this.y, this.z, -(this.x * this.w)), 0.0, 2.0 * java.lang.Math.fma(this.x, this.z, -_t2), 2.0 * java.lang.Math.fma(this.x, this.w, this.y * this.z), java.lang.Math.fma(-2.0, java.lang.Math.fma(this.x, this.x, this.y * this.y), 1.0), 0.0, Joml.BIT_RIGID);
    }

    /** {@code toMatrix3x4} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3x4 toMatrix3x4_mulAdd() {
        double _t0 = this.z * this.z;
        double _t1 = this.z * this.w;
        double _t2 = this.y * this.w;
        return new Double3x4(1.0 - 2.0 * (this.y * this.y + _t0), 2.0 * (this.x * this.y - _t1), 2.0 * (this.x * this.z + _t2), 0.0, 2.0 * (this.x * this.y + _t1), 1.0 - 2.0 * (this.x * this.x + _t0), 2.0 * (this.y * this.z - this.x * this.w), 0.0, 2.0 * (this.x * this.z - _t2), 2.0 * (this.x * this.w + this.y * this.z), 1.0 - 2.0 * (this.x * this.x + this.y * this.y), 0.0, Joml.BIT_RIGID);
    }

    /**
     * Result value of {@code decomposeSwingTwist}.
     *
     * @param swing the swing
     * @param twist the twist
     */
    @jdk.internal.vm.annotation.LooselyConsistentValue
    public value record DecomposeSwingTwistResult(DoubleQuat swing, DoubleQuat twist) {
        /**
         * Canonical constructor.
         * <p>
         * Valid input: any value, including NaN and infinities.
         *
         * @param swing the swing
         * @param twist the twist
         */
        public DecomposeSwingTwistResult(DoubleQuat swing, DoubleQuat twist) {
            this.swing = swing;
            this.twist = twist;
        }

        /** {@return the {@code swing} component} <p>Valid input: any value, including NaN and infinities. */
        public DoubleQuat swing() { return swing; }

        /** {@return the {@code twist} component} <p>Valid input: any value, including NaN and infinities. */
        public DoubleQuat twist() { return twist; }
    }

    /** Private tail of {@code decomposeSwingTwist}; reached only through it. */
    private DecomposeSwingTwistResult decomposeSwingTwist_sce8ee9f_tail_fma(double _t4, double _t5, Double3 axis, double _t7) {
        double _t11, _t12, _t13, _t14;
        if (_t4 > 1.0E-30) {
            _t11 = this.w * _t5;
            _t12 = axis.x() * _t7;
            _t13 = axis.y() * _t7;
            _t14 = axis.z() * _t7;
        } else {
            _t11 = 1.0;
            _t12 = 0.0;
            _t13 = 0.0;
            _t14 = 0.0;
        }
        return new DecomposeSwingTwistResult(new DoubleQuat(java.lang.Math.fma(this.x, _t11, -this.w * _t12) + java.lang.Math.fma(this.z, _t13, -this.y * _t14), java.lang.Math.fma(this.x, _t14, -this.w * _t13) + java.lang.Math.fma(this.y, _t11, -this.z * _t12), java.lang.Math.fma(this.y, _t12, this.z * _t11) + java.lang.Math.fma(-this.x, _t13, -this.w * _t14), java.lang.Math.fma(this.x, _t12, this.w * _t11) - java.lang.Math.fma(-this.z, _t14, -this.y * _t13)), new DoubleQuat(_t12, _t13, _t14, _t11));
    }

    /** Private tail of {@code decomposeSwingTwist}; reached only through it. */
    private DecomposeSwingTwistResult decomposeSwingTwist_sce8ee9f_tail_mulAdd(double _t4, double _t5, Double3 axis, double _t7) {
        double _t11, _t12, _t13, _t14;
        if (_t4 > 1.0E-30) {
            _t11 = this.w * _t5;
            _t12 = axis.x() * _t7;
            _t13 = axis.y() * _t7;
            _t14 = axis.z() * _t7;
        } else {
            _t11 = 1.0;
            _t12 = 0.0;
            _t13 = 0.0;
            _t14 = 0.0;
        }
        return new DecomposeSwingTwistResult(new DoubleQuat(this.x * _t11 - this.w * _t12 + (this.z * _t13 - this.y * _t14), this.x * _t14 - this.w * _t13 + (this.y * _t11 - this.z * _t12), this.y * _t12 + this.z * _t11 + (-this.x * _t13 - this.w * _t14), this.x * _t12 + this.w * _t11 - (-this.z * _t14 - this.y * _t13)), new DoubleQuat(_t12, _t13, _t14, _t11));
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
    public DecomposeSwingTwistResult decomposeSwingTwist(Double3 axis) {
        double _axis_z = axis.z();
        double _axis_x = axis.x();
        double _axis_y = axis.y();
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t2 = java.lang.Math.fma(_axis_z, this.z, java.lang.Math.fma(_axis_x, this.x, _axis_y * this.y));
            double _t4 = java.lang.Math.fma(this.w, this.w, _t2 * _t2);
            double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
            return decomposeSwingTwist_sce8ee9f_tail_fma(_t4, _t5, axis, _t2 * _t5);
        } else {
            double _t2 = _axis_z * this.z + (_axis_x * this.x + _axis_y * this.y);
            double _t4 = this.w * this.w + _t2 * _t2;
            double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
            return decomposeSwingTwist_sce8ee9f_tail_mulAdd(_t4, _t5, axis, _t2 * _t5);
        }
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
    public DoubleQuat getSwing(Double3 axis) {
        double axisX = axis.x();
        double axisY = axis.y();
        double axisZ = axis.z();
        if (!org.joml2.internal.FmaSwitch.ON) return getSwing_mulAdd(axisX, axisY, axisZ);
        double _t2 = java.lang.Math.fma(axisZ, this.z, java.lang.Math.fma(axisX, this.x, axisY * this.y));
        double _t4 = java.lang.Math.fma(this.w, this.w, _t2 * _t2);
        double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
        double _t7 = _t2 * _t5;
        double _t11, _t12, _t13, _t14;
        if (_t4 > 1.0E-30) {
            _t11 = this.w * _t5;
            _t12 = axisX * _t7;
            _t13 = axisY * _t7;
            _t14 = axisZ * _t7;
        } else {
            _t11 = 1.0;
            _t12 = 0.0;
            _t13 = 0.0;
            _t14 = 0.0;
        }
        return new DoubleQuat(java.lang.Math.fma(this.x, _t11, -this.w * _t12) + java.lang.Math.fma(this.z, _t13, -this.y * _t14), java.lang.Math.fma(this.x, _t14, -this.w * _t13) + java.lang.Math.fma(this.y, _t11, -this.z * _t12), java.lang.Math.fma(this.y, _t12, this.z * _t11) + java.lang.Math.fma(-this.x, _t13, -this.w * _t14), java.lang.Math.fma(this.x, _t12, this.w * _t11) - java.lang.Math.fma(-this.z, _t14, -this.y * _t13));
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
    public DoubleQuat getSwing(double axisX, double axisY, double axisZ) {
        if (!org.joml2.internal.FmaSwitch.ON) return getSwing_mulAdd(axisX, axisY, axisZ);
        double _t2 = java.lang.Math.fma(axisZ, this.z, java.lang.Math.fma(axisX, this.x, axisY * this.y));
        double _t4 = java.lang.Math.fma(this.w, this.w, _t2 * _t2);
        double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
        double _t7 = _t2 * _t5;
        double _t11, _t12, _t13, _t14;
        if (_t4 > 1.0E-30) {
            _t11 = this.w * _t5;
            _t12 = axisX * _t7;
            _t13 = axisY * _t7;
            _t14 = axisZ * _t7;
        } else {
            _t11 = 1.0;
            _t12 = 0.0;
            _t13 = 0.0;
            _t14 = 0.0;
        }
        return new DoubleQuat(java.lang.Math.fma(this.x, _t11, -this.w * _t12) + java.lang.Math.fma(this.z, _t13, -this.y * _t14), java.lang.Math.fma(this.x, _t14, -this.w * _t13) + java.lang.Math.fma(this.y, _t11, -this.z * _t12), java.lang.Math.fma(this.y, _t12, this.z * _t11) + java.lang.Math.fma(-this.x, _t13, -this.w * _t14), java.lang.Math.fma(this.x, _t12, this.w * _t11) - java.lang.Math.fma(-this.z, _t14, -this.y * _t13));
    }

    /** {@code getSwing} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat getSwing_mulAdd(double axisX, double axisY, double axisZ) {
        double _t2 = axisZ * this.z + (axisX * this.x + axisY * this.y);
        double _t4 = this.w * this.w + _t2 * _t2;
        double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
        double _t7 = _t2 * _t5;
        double _t11, _t12, _t13, _t14;
        if (_t4 > 1.0E-30) {
            _t11 = this.w * _t5;
            _t12 = axisX * _t7;
            _t13 = axisY * _t7;
            _t14 = axisZ * _t7;
        } else {
            _t11 = 1.0;
            _t12 = 0.0;
            _t13 = 0.0;
            _t14 = 0.0;
        }
        return new DoubleQuat(this.x * _t11 - this.w * _t12 + (this.z * _t13 - this.y * _t14), this.x * _t14 - this.w * _t13 + (this.y * _t11 - this.z * _t12), this.y * _t12 + this.z * _t11 + (-this.x * _t13 - this.w * _t14), this.x * _t12 + this.w * _t11 - (-this.z * _t14 - this.y * _t13));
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
    public DoubleQuat getTwist(Double3 axis) {
        double axisX = axis.x();
        double axisY = axis.y();
        double axisZ = axis.z();
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t2 = java.lang.Math.fma(axisZ, this.z, java.lang.Math.fma(axisX, this.x, axisY * this.y));
            double _t4 = java.lang.Math.fma(this.w, this.w, _t2 * _t2);
            double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
            double _t6 = _t2 * _t5;
            if (_t4 > 1.0E-30) {
                return new DoubleQuat(axisX * _t6, axisY * _t6, axisZ * _t6, this.w * _t5);
            } else {
                return new DoubleQuat(0.0, 0.0, 0.0, 1.0);
            }
        } else {
            double _t2 = axisZ * this.z + (axisX * this.x + axisY * this.y);
            double _t4 = this.w * this.w + _t2 * _t2;
            double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
            double _t6 = _t2 * _t5;
            if (_t4 > 1.0E-30) {
                return new DoubleQuat(axisX * _t6, axisY * _t6, axisZ * _t6, this.w * _t5);
            } else {
                return new DoubleQuat(0.0, 0.0, 0.0, 1.0);
            }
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
    public DoubleQuat getTwist(double axisX, double axisY, double axisZ) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t2 = java.lang.Math.fma(axisZ, this.z, java.lang.Math.fma(axisX, this.x, axisY * this.y));
            double _t4 = java.lang.Math.fma(this.w, this.w, _t2 * _t2);
            double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
            double _t6 = _t2 * _t5;
            if (_t4 > 1.0E-30) {
                return new DoubleQuat(axisX * _t6, axisY * _t6, axisZ * _t6, this.w * _t5);
            } else {
                return new DoubleQuat(0.0, 0.0, 0.0, 1.0);
            }
        } else {
            double _t2 = axisZ * this.z + (axisX * this.x + axisY * this.y);
            double _t4 = this.w * this.w + _t2 * _t2;
            double _t5 = 1.0 / java.lang.Math.sqrt(_t4);
            double _t6 = _t2 * _t5;
            if (_t4 > 1.0E-30) {
                return new DoubleQuat(axisX * _t6, axisY * _t6, axisZ * _t6, this.w * _t5);
            } else {
                return new DoubleQuat(0.0, 0.0, 0.0, 1.0);
            }
        }
    }

    /**
     * Create an identity quaternion.
     * <p>
     * Valid input: no input required.
     *
     * @return the resulting quaternion
     */
    public static DoubleQuat makeIdentity() {
        return new DoubleQuat(0.0, 0.0, 0.0, 1.0);
    }

    /**
     * Create an all-zero quaternion.
     * <p>
     * Valid input: no input required.
     *
     * @return the resulting quaternion
     */
    public static DoubleQuat makeZero() {
        return DoubleQuat.ZERO;
    }

    /**
     * Linearly interpolate between this quaternion and {@code other} using the interpolation factor
     * {@code t}.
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
     * @return the resulting quaternion
     */
    public DoubleQuat lerp(DoubleQuat other, double t) {
        double otherX = other.x;
        double otherY = other.y;
        double otherZ = other.z;
        double otherW = other.w;
        if (org.joml2.internal.FmaSwitch.ON) {
            return new DoubleQuat(java.lang.Math.fma(t, otherX - this.x, this.x), java.lang.Math.fma(t, otherY - this.y, this.y), java.lang.Math.fma(t, otherZ - this.z, this.z), java.lang.Math.fma(t, otherW - this.w, this.w));
        } else {
            return new DoubleQuat(t * (otherX - this.x) + this.x, t * (otherY - this.y) + this.y, t * (otherZ - this.z) + this.z, t * (otherW - this.w) + this.w);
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
     * @return the resulting quaternion
     */
    public DoubleQuat lerp(double otherX, double otherY, double otherZ, double otherW, double t) {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new DoubleQuat(java.lang.Math.fma(t, otherX - this.x, this.x), java.lang.Math.fma(t, otherY - this.y, this.y), java.lang.Math.fma(t, otherZ - this.z, this.z), java.lang.Math.fma(t, otherW - this.w, this.w));
        } else {
            return new DoubleQuat(t * (otherX - this.x) + this.x, t * (otherY - this.y) + this.y, t * (otherZ - this.z) + this.z, t * (otherW - this.w) + this.w);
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
    public DoubleQuat nlerp(DoubleQuat target, double alpha) {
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
    public DoubleQuat nlerp(double targetX, double targetY, double targetZ, double targetW, double alpha) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = 1.0 - alpha;
            double _t5 = java.lang.Math.fma(alpha, targetW, this.w * _t0);
            double _t6 = java.lang.Math.fma(alpha, targetZ, this.z * _t0);
            double _t7 = java.lang.Math.fma(alpha, targetX, this.x * _t0);
            double _t8 = java.lang.Math.fma(alpha, targetY, this.y * _t0);
            double _t12 = java.lang.Math.fma(_t5, _t5, java.lang.Math.fma(_t6, _t6, java.lang.Math.fma(_t7, _t7, _t8 * _t8)));
            double _t13 = 1.0 / java.lang.Math.sqrt(_t12);
            if (_t12 != 0.0) {
                return new DoubleQuat(_t7 * _t13, _t8 * _t13, _t6 * _t13, _t5 * _t13);
            } else {
                return DoubleQuat.ZERO;
            }
        } else {
            double _t0 = 1.0 - alpha;
            double _t5 = alpha * targetW + this.w * _t0;
            double _t6 = alpha * targetZ + this.z * _t0;
            double _t7 = alpha * targetX + this.x * _t0;
            double _t8 = alpha * targetY + this.y * _t0;
            double _t12 = _t5 * _t5 + (_t6 * _t6 + (_t7 * _t7 + _t8 * _t8));
            double _t13 = 1.0 / java.lang.Math.sqrt(_t12);
            if (_t12 != 0.0) {
                return new DoubleQuat(_t7 * _t13, _t8 * _t13, _t6 * _t13, _t5 * _t13);
            } else {
                return DoubleQuat.ZERO;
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
    public DoubleQuat nlerpShortest(DoubleQuat target, double alpha) {
        double targetX = target.x;
        double targetY = target.y;
        double targetZ = target.z;
        double targetW = target.w;
        if (!org.joml2.internal.FmaSwitch.ON) return nlerpShortest_mulAdd(targetX, targetY, targetZ, targetW, alpha);
        double _t1 = 1.0 - alpha;
        double _t18, _t19, _t20, _t21;
        if (-java.lang.Math.fma(this.w, targetW, java.lang.Math.fma(this.z, targetZ, java.lang.Math.fma(this.x, targetX, this.y * targetY))) > 0.0) {
            _t18 = java.lang.Math.fma(alpha, -targetW, this.w * _t1);
            _t19 = java.lang.Math.fma(alpha, -targetZ, this.z * _t1);
            _t20 = java.lang.Math.fma(alpha, -targetX, this.x * _t1);
            _t21 = java.lang.Math.fma(alpha, -targetY, this.y * _t1);
        } else {
            _t18 = java.lang.Math.fma(alpha, targetW, this.w * _t1);
            _t19 = java.lang.Math.fma(alpha, targetZ, this.z * _t1);
            _t20 = java.lang.Math.fma(alpha, targetX, this.x * _t1);
            _t21 = java.lang.Math.fma(alpha, targetY, this.y * _t1);
        }
        double _t25 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t20, _t20, _t21 * _t21)));
        double _t26 = 1.0 / java.lang.Math.sqrt(_t25);
        if (_t25 != 0.0) {
            return new DoubleQuat(_t20 * _t26, _t21 * _t26, _t19 * _t26, _t18 * _t26);
        } else {
            return DoubleQuat.ZERO;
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
    public DoubleQuat nlerpShortest(double targetX, double targetY, double targetZ, double targetW, double alpha) {
        if (!org.joml2.internal.FmaSwitch.ON) return nlerpShortest_mulAdd(targetX, targetY, targetZ, targetW, alpha);
        double _t1 = 1.0 - alpha;
        double _t18, _t19, _t20, _t21;
        if (-java.lang.Math.fma(this.w, targetW, java.lang.Math.fma(this.z, targetZ, java.lang.Math.fma(this.x, targetX, this.y * targetY))) > 0.0) {
            _t18 = java.lang.Math.fma(alpha, -targetW, this.w * _t1);
            _t19 = java.lang.Math.fma(alpha, -targetZ, this.z * _t1);
            _t20 = java.lang.Math.fma(alpha, -targetX, this.x * _t1);
            _t21 = java.lang.Math.fma(alpha, -targetY, this.y * _t1);
        } else {
            _t18 = java.lang.Math.fma(alpha, targetW, this.w * _t1);
            _t19 = java.lang.Math.fma(alpha, targetZ, this.z * _t1);
            _t20 = java.lang.Math.fma(alpha, targetX, this.x * _t1);
            _t21 = java.lang.Math.fma(alpha, targetY, this.y * _t1);
        }
        double _t25 = java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, java.lang.Math.fma(_t20, _t20, _t21 * _t21)));
        double _t26 = 1.0 / java.lang.Math.sqrt(_t25);
        if (_t25 != 0.0) {
            return new DoubleQuat(_t20 * _t26, _t21 * _t26, _t19 * _t26, _t18 * _t26);
        } else {
            return DoubleQuat.ZERO;
        }
    }

    /** {@code nlerpShortest} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat nlerpShortest_mulAdd(double targetX, double targetY, double targetZ, double targetW, double alpha) {
        double _t1 = 1.0 - alpha;
        double _t18, _t19, _t20, _t21;
        if (-(this.w * targetW + (this.z * targetZ + (this.x * targetX + this.y * targetY))) > 0.0) {
            _t18 = this.w * _t1 - alpha * targetW;
            _t19 = this.z * _t1 - alpha * targetZ;
            _t20 = this.x * _t1 - alpha * targetX;
            _t21 = this.y * _t1 - alpha * targetY;
        } else {
            _t18 = alpha * targetW + this.w * _t1;
            _t19 = alpha * targetZ + this.z * _t1;
            _t20 = alpha * targetX + this.x * _t1;
            _t21 = alpha * targetY + this.y * _t1;
        }
        double _t25 = _t18 * _t18 + (_t19 * _t19 + (_t20 * _t20 + _t21 * _t21));
        double _t26 = 1.0 / java.lang.Math.sqrt(_t25);
        if (_t25 != 0.0) {
            return new DoubleQuat(_t20 * _t26, _t21 * _t26, _t19 * _t26, _t18 * _t26);
        } else {
            return DoubleQuat.ZERO;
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
    public DoubleQuat slerp(DoubleQuat target, double alpha) {
        double targetX = target.x;
        double targetY = target.y;
        double targetZ = target.z;
        double targetW = target.w;
        if (!org.joml2.internal.FmaSwitch.ON) return slerp_mulAdd(targetX, targetY, targetZ, targetW, alpha);
        double _t2 = this.w + targetW;
        double _t3 = this.z + targetZ;
        double _t4 = this.x + targetX;
        double _t5 = this.y + targetY;
        double _t10 = Math.min(4.0, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5))));
        double _t14 = Math.min(alpha, 1.0 - alpha) * quatArcAngle(_t10);
        double _ct0 = java.lang.Math.sqrt((4.0 - _t10) * _t10);
        if (!(_ct0 > 2.0E-14 && _ct0 < Double.POSITIVE_INFINITY)) return slerp_degenerate_fma(targetX, targetY, targetZ, targetW, alpha);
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
        return new DoubleQuat(java.lang.Math.fma(this.x, _t25, targetX * _t26), java.lang.Math.fma(this.y, _t25, targetY * _t26), java.lang.Math.fma(this.z, _t25, targetZ * _t26), java.lang.Math.fma(this.w, _t25, targetW * _t26));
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
    public DoubleQuat slerp(double targetX, double targetY, double targetZ, double targetW, double alpha) {
        if (!org.joml2.internal.FmaSwitch.ON) return slerp_mulAdd(targetX, targetY, targetZ, targetW, alpha);
        double _t2 = this.w + targetW;
        double _t3 = this.z + targetZ;
        double _t4 = this.x + targetX;
        double _t5 = this.y + targetY;
        double _t10 = Math.min(4.0, java.lang.Math.fma(_t2, _t2, java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, _t5 * _t5))));
        double _t14 = Math.min(alpha, 1.0 - alpha) * quatArcAngle(_t10);
        double _ct0 = java.lang.Math.sqrt((4.0 - _t10) * _t10);
        if (!(_ct0 > 2.0E-14 && _ct0 < Double.POSITIVE_INFINITY)) return slerp_degenerate_fma(targetX, targetY, targetZ, targetW, alpha);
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
        return new DoubleQuat(java.lang.Math.fma(this.x, _t25, targetX * _t26), java.lang.Math.fma(this.y, _t25, targetY * _t26), java.lang.Math.fma(this.z, _t25, targetZ * _t26), java.lang.Math.fma(this.w, _t25, targetW * _t26));
    }

    /** {@code slerp} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat slerp_mulAdd(double targetX, double targetY, double targetZ, double targetW, double alpha) {
        double _t2 = this.w + targetW;
        double _t3 = this.z + targetZ;
        double _t4 = this.x + targetX;
        double _t5 = this.y + targetY;
        double _t10 = Math.min(4.0, _t2 * _t2 + (_t3 * _t3 + (_t4 * _t4 + _t5 * _t5)));
        double _t14 = Math.min(alpha, 1.0 - alpha) * quatArcAngle(_t10);
        double _ct0 = java.lang.Math.sqrt((4.0 - _t10) * _t10);
        if (!(_ct0 > 2.0E-14 && _ct0 < Double.POSITIVE_INFINITY)) return slerp_degenerate_mulAdd(targetX, targetY, targetZ, targetW, alpha);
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
        return new DoubleQuat(this.x * _t25 + targetX * _t26, this.y * _t25 + targetY * _t26, this.z * _t25 + targetZ * _t26, this.w * _t25 + targetW * _t26);
    }

    /**
     * Degenerate-arc path of {@code slerp}: its methods leave here when the two quaternions are
     * equal or opposite to within the precision (the sine of the angle between them is too small to
     * divide by) or NaN; reached only through them.
     */
    private DoubleQuat slerp_degenerate_fma(double targetX, double targetY, double targetZ, double targetW, double alpha) {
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
        return new DoubleQuat(java.lang.Math.fma(this.x, _t13, targetX * _t14), java.lang.Math.fma(this.y, _t13, targetY * _t14), java.lang.Math.fma(this.z, _t13, targetZ * _t14), java.lang.Math.fma(this.w, _t13, targetW * _t14));
    }

    /**
     * Degenerate-arc path of {@code slerp}: its methods leave here when the two quaternions are
     * equal or opposite to within the precision (the sine of the angle between them is too small to
     * divide by) or NaN; reached only through them.
     */
    private DoubleQuat slerp_degenerate_mulAdd(double targetX, double targetY, double targetZ, double targetW, double alpha) {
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
        return new DoubleQuat(this.x * _t13 + targetX * _t14, this.y * _t13 + targetY * _t14, this.z * _t13 + targetZ * _t14, this.w * _t13 + targetW * _t14);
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
    public DoubleQuat slerpShortest(DoubleQuat target, double alpha) {
        double targetX = target.x;
        double targetY = target.y;
        double targetZ = target.z;
        double targetW = target.w;
        if (!org.joml2.internal.FmaSwitch.ON) return slerpShortest_mulAdd(targetX, targetY, targetZ, targetW, alpha);
        double _t0 = 1.0 - alpha;
        double _t12 = java.lang.Math.fma(this.w, targetW, java.lang.Math.fma(this.z, targetZ, java.lang.Math.fma(this.x, targetX, this.y * targetY)));
        double _t15 = Math.min(1.0, java.lang.Math.abs(_t12));
        double _t17 = Math.acos(_t15);
        double _t21, _t22, _t23, _t24;
        if (-_t12 > 0.0) {
            _t21 = -targetW;
            _t22 = -targetZ;
            _t23 = -targetX;
            _t24 = -targetY;
        } else {
            _t21 = targetW;
            _t22 = targetZ;
            _t23 = targetX;
            _t24 = targetY;
        }
        double _t30 = java.lang.Math.fma(-_t15, _t15, 1.0);
        double _t32 = 1.0 / java.lang.Math.sqrt(_t30);
        return slerpShortest_s66703101_tail_fma(java.lang.Math.sqrt(_t30), Math.sin(_t0 * _t17) * _t32, Math.sin(alpha * _t17) * _t32, _t21, alpha, _t0, _t22, _t23, _t24);
    }

    /** Private tail of {@code slerpShortest}; reached only through it. */
    private DoubleQuat slerpShortest_s66703101_tail_fma(double _t31, double _t34, double _t33, double _t21, double alpha, double _t0, double _t22, double _t23, double _t24) {
        double _t43, _t44, _t45, _t46;
        if (_t31 > 0.0) {
            _t43 = java.lang.Math.fma(this.w, _t34, _t33 * _t21);
            _t44 = java.lang.Math.fma(this.z, _t34, _t33 * _t22);
            _t45 = java.lang.Math.fma(this.x, _t34, _t33 * _t23);
            _t46 = java.lang.Math.fma(this.y, _t34, _t33 * _t24);
        } else {
            _t43 = java.lang.Math.fma(alpha, _t21, this.w * _t0);
            _t44 = java.lang.Math.fma(alpha, _t22, this.z * _t0);
            _t45 = java.lang.Math.fma(alpha, _t23, this.x * _t0);
            _t46 = java.lang.Math.fma(alpha, _t24, this.y * _t0);
        }
        double _t51 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t43, _t43, java.lang.Math.fma(_t44, _t44, java.lang.Math.fma(_t45, _t45, _t46 * _t46))));
        return new DoubleQuat(_t51 * _t45, _t51 * _t46, _t51 * _t44, _t51 * _t43);
    }

    /** Private tail of {@code slerpShortest}; reached only through it. */
    private DoubleQuat slerpShortest_s66703101_tail_mulAdd(double _t31, double _t34, double _t33, double _t21, double alpha, double _t0, double _t22, double _t23, double _t24) {
        double _t43, _t44, _t45, _t46;
        if (_t31 > 0.0) {
            _t43 = this.w * _t34 + _t33 * _t21;
            _t44 = this.z * _t34 + _t33 * _t22;
            _t45 = this.x * _t34 + _t33 * _t23;
            _t46 = this.y * _t34 + _t33 * _t24;
        } else {
            _t43 = alpha * _t21 + this.w * _t0;
            _t44 = alpha * _t22 + this.z * _t0;
            _t45 = alpha * _t23 + this.x * _t0;
            _t46 = alpha * _t24 + this.y * _t0;
        }
        double _t51 = 1.0 / java.lang.Math.sqrt(_t43 * _t43 + (_t44 * _t44 + (_t45 * _t45 + _t46 * _t46)));
        return new DoubleQuat(_t51 * _t45, _t51 * _t46, _t51 * _t44, _t51 * _t43);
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
    public DoubleQuat slerpShortest(double targetX, double targetY, double targetZ, double targetW, double alpha) {
        if (!org.joml2.internal.FmaSwitch.ON) return slerpShortest_mulAdd(targetX, targetY, targetZ, targetW, alpha);
        double _t0 = 1.0 - alpha;
        double _t12 = java.lang.Math.fma(this.w, targetW, java.lang.Math.fma(this.z, targetZ, java.lang.Math.fma(this.x, targetX, this.y * targetY)));
        double _t15 = Math.min(1.0, java.lang.Math.abs(_t12));
        double _t17 = Math.acos(_t15);
        double _t21, _t22, _t23, _t24;
        if (-_t12 > 0.0) {
            _t21 = -targetW;
            _t22 = -targetZ;
            _t23 = -targetX;
            _t24 = -targetY;
        } else {
            _t21 = targetW;
            _t22 = targetZ;
            _t23 = targetX;
            _t24 = targetY;
        }
        double _t30 = java.lang.Math.fma(-_t15, _t15, 1.0);
        double _t32 = 1.0 / java.lang.Math.sqrt(_t30);
        return slerpShortest_s66703101_tail_fma(java.lang.Math.sqrt(_t30), Math.sin(_t0 * _t17) * _t32, Math.sin(alpha * _t17) * _t32, _t21, alpha, _t0, _t22, _t23, _t24);
    }

    /** {@code slerpShortest} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat slerpShortest_mulAdd(double targetX, double targetY, double targetZ, double targetW, double alpha) {
        double _t0 = 1.0 - alpha;
        double _t12 = this.w * targetW + (this.z * targetZ + (this.x * targetX + this.y * targetY));
        double _t15 = Math.min(1.0, java.lang.Math.abs(_t12));
        double _t17 = Math.acos(_t15);
        double _t21, _t22, _t23, _t24;
        if (-_t12 > 0.0) {
            _t21 = -targetW;
            _t22 = -targetZ;
            _t23 = -targetX;
            _t24 = -targetY;
        } else {
            _t21 = targetW;
            _t22 = targetZ;
            _t23 = targetX;
            _t24 = targetY;
        }
        double _t30 = 1.0 - _t15 * _t15;
        double _t32 = 1.0 / java.lang.Math.sqrt(_t30);
        return slerpShortest_s66703101_tail_mulAdd(java.lang.Math.sqrt(_t30), Math.sin(_t0 * _t17) * _t32, Math.sin(alpha * _t17) * _t32, _t21, alpha, _t0, _t22, _t23, _t24);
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
    public DoubleQuat squad(DoubleQuat control0, DoubleQuat control1, DoubleQuat target, double t) {
        return squad(control0.x, control0.y, control0.z, control0.w, control1.x, control1.y, control1.z, control1.w, target.x, target.y, target.z, target.w, t);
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
    public DoubleQuat squad(double control0X, double control0Y, double control0Z, double control0W, double control1X, double control1Y, double control1Z, double control1W, double targetX, double targetY, double targetZ, double targetW, double t) {
        if (!org.joml2.internal.FmaSwitch.ON) return squad_mulAdd(control0X, control0Y, control0Z, control0W, control1X, control1Y, control1Z, control1W, targetX, targetY, targetZ, targetW, t);
        double _t0 = 1.0 - t;
        double _t1 = t + t;
        double _t3 = control0W + control1W;
        double _t4 = control0Z + control1Z;
        double _t5 = control0X + control1X;
        double _t6 = control0Y + control1Y;
        double _t7 = Math.min(t, _t0);
        double _t8 = this.w + targetW;
        double _t9 = this.z + targetZ;
        double _t10 = this.x + targetX;
        double _t11 = this.y + targetY;
        double _t12 = _t0 * _t1;
        double _t23 = Math.min(4.0, java.lang.Math.fma(_t3, _t3, java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t5, _t5, _t6 * _t6))));
        double _t24 = Math.min(4.0, java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, java.lang.Math.fma(_t10, _t10, _t11 * _t11))));
        double _t27 = 4.0 - _t23;
        double _t28 = 4.0 - _t24;
        return squad_sa7490d9e_1_fma(control0X, control0Y, control0Z, control0W, control1X, control1Y, control1Z, control1W, targetX, targetY, targetZ, targetW, t, _t7, _t12, Math.min(_t12, java.lang.Math.fma(-_t0, _t1, 1.0)), _t23, _t24, _t27, _t28, _t7 * quatArcAngle(_t23), _t7 * quatArcAngle(_t24), java.lang.Math.sqrt(_t27 * _t23), java.lang.Math.sqrt(_t28 * _t24));
    }

    /** {@code squad} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat squad_mulAdd(double control0X, double control0Y, double control0Z, double control0W, double control1X, double control1Y, double control1Z, double control1W, double targetX, double targetY, double targetZ, double targetW, double t) {
        double _t0 = 1.0 - t;
        double _t1 = t + t;
        double _t3 = control0W + control1W;
        double _t4 = control0Z + control1Z;
        double _t5 = control0X + control1X;
        double _t6 = control0Y + control1Y;
        double _t7 = Math.min(t, _t0);
        double _t8 = this.w + targetW;
        double _t9 = this.z + targetZ;
        double _t10 = this.x + targetX;
        double _t11 = this.y + targetY;
        double _t12 = _t0 * _t1;
        double _t23 = Math.min(4.0, _t3 * _t3 + (_t4 * _t4 + (_t5 * _t5 + _t6 * _t6)));
        double _t24 = Math.min(4.0, _t8 * _t8 + (_t9 * _t9 + (_t10 * _t10 + _t11 * _t11)));
        double _t27 = 4.0 - _t23;
        double _t28 = 4.0 - _t24;
        return squad_sa7490d9e_1_mulAdd(control0X, control0Y, control0Z, control0W, control1X, control1Y, control1Z, control1W, targetX, targetY, targetZ, targetW, t, _t7, _t12, Math.min(_t12, 1.0 - _t0 * _t1), _t23, _t24, _t27, _t28, _t7 * quatArcAngle(_t23), _t7 * quatArcAngle(_t24), java.lang.Math.sqrt(_t27 * _t23), java.lang.Math.sqrt(_t28 * _t24));
    }

    /** Piece 2 of {@code squad}, split to fit the inline budget; reached only through it. */
    private DoubleQuat squad_sa7490d9e_1_fma(double control0X, double control0Y, double control0Z, double control0W, double control1X, double control1Y, double control1Z, double control1W, double targetX, double targetY, double targetZ, double targetW, double t, double _t7, double _t12, double _t16, double _t23, double _t24, double _t27, double _t28, double _t33, double _t34, double _t41, double _t43) {
        double _t47 = _t23 > _t27 ? _t7 : 0.0;
        double _t48 = _t24 > _t28 ? _t7 : 0.0;
        double _t51 = 2.0 / _t41 * Math.sinWithCos(_t33);
        double _t52 = 2.0 / _t43 * Math.sinWithCos(_t34);
        double _t55, _t57;
        if (_t41 > 2.0E-14) {
            _t55 = _t51;
            _t57 = java.lang.Math.fma(java.lang.Math.fma(-0.5, _t23, 1.0), _t51, Math.cosWithSin(_t33));
        } else {
            _t55 = _t47;
            _t57 = 1.0 - _t47;
        }
        double _t56, _t58;
        if (_t43 > 2.0E-14) {
            _t56 = _t52;
            _t58 = java.lang.Math.fma(java.lang.Math.fma(-0.5, _t24, 1.0), _t52, Math.cosWithSin(_t34));
        } else {
            _t56 = _t48;
            _t58 = 1.0 - _t48;
        }
        double _t59, _t60, _t61, _t62;
        if (t < 0.5) {
            _t59 = _t57;
            _t60 = _t55;
            _t61 = _t58;
            _t62 = _t56;
        } else {
            _t59 = _t55;
            _t60 = _t57;
            _t61 = _t56;
            _t62 = _t58;
        }
        return squad_sa7490d9e_2_fma(_t12, _t16, java.lang.Math.fma(control0X, _t59, control1X * _t60), java.lang.Math.fma(control0W, _t59, control1W * _t60), java.lang.Math.fma(this.w, _t61, targetW * _t62), java.lang.Math.fma(control0Z, _t59, control1Z * _t60), java.lang.Math.fma(this.z, _t61, targetZ * _t62), java.lang.Math.fma(this.x, _t61, targetX * _t62), java.lang.Math.fma(control0Y, _t59, control1Y * _t60), java.lang.Math.fma(this.y, _t61, targetY * _t62));
    }

    /** Piece 2 of {@code squad}, split to fit the inline budget; reached only through it. */
    private DoubleQuat squad_sa7490d9e_1_mulAdd(double control0X, double control0Y, double control0Z, double control0W, double control1X, double control1Y, double control1Z, double control1W, double targetX, double targetY, double targetZ, double targetW, double t, double _t7, double _t12, double _t16, double _t23, double _t24, double _t27, double _t28, double _t33, double _t34, double _t41, double _t43) {
        double _t47 = _t23 > _t27 ? _t7 : 0.0;
        double _t48 = _t24 > _t28 ? _t7 : 0.0;
        double _t51 = 2.0 / _t41 * Math.sinWithCos(_t33);
        double _t52 = 2.0 / _t43 * Math.sinWithCos(_t34);
        double _t55, _t57;
        if (_t41 > 2.0E-14) {
            _t55 = _t51;
            _t57 = (1.0 - 0.5 * _t23) * _t51 + Math.cosWithSin(_t33);
        } else {
            _t55 = _t47;
            _t57 = 1.0 - _t47;
        }
        double _t56, _t58;
        if (_t43 > 2.0E-14) {
            _t56 = _t52;
            _t58 = (1.0 - 0.5 * _t24) * _t52 + Math.cosWithSin(_t34);
        } else {
            _t56 = _t48;
            _t58 = 1.0 - _t48;
        }
        double _t59, _t60, _t61, _t62;
        if (t < 0.5) {
            _t59 = _t57;
            _t60 = _t55;
            _t61 = _t58;
            _t62 = _t56;
        } else {
            _t59 = _t55;
            _t60 = _t57;
            _t61 = _t56;
            _t62 = _t58;
        }
        return squad_sa7490d9e_2_mulAdd(_t12, _t16, control0X * _t59 + control1X * _t60, control0W * _t59 + control1W * _t60, this.w * _t61 + targetW * _t62, control0Z * _t59 + control1Z * _t60, this.z * _t61 + targetZ * _t62, this.x * _t61 + targetX * _t62, control0Y * _t59 + control1Y * _t60, this.y * _t61 + targetY * _t62);
    }

    /** Piece 3 of {@code squad}, split to fit the inline budget; reached only through it. */
    private DoubleQuat squad_sa7490d9e_2_fma(double _t12, double _t16, double _t71, double _t72, double _t73, double _t74, double _t75, double _t76, double _t77, double _t78) {
        double _t79 = _t72 + _t73;
        double _t80 = _t74 + _t75;
        double _t81 = _t71 + _t76;
        double _t82 = _t77 + _t78;
        double _t87 = Math.min(4.0, java.lang.Math.fma(_t79, _t79, java.lang.Math.fma(_t80, _t80, java.lang.Math.fma(_t81, _t81, _t82 * _t82))));
        double _t89 = 4.0 - _t87;
        double _t92 = _t16 * quatArcAngle(_t87);
        double _t96 = java.lang.Math.sqrt(_t89 * _t87);
        double _t99 = _t87 > _t89 ? _t16 : 0.0;
        double _t101 = 2.0 / _t96 * Math.sinWithCos(_t92);
        double _t103, _t104;
        if (_t96 > 2.0E-14) {
            _t103 = _t101;
            _t104 = java.lang.Math.fma(java.lang.Math.fma(-0.5, _t87, 1.0), _t101, Math.cosWithSin(_t92));
        } else {
            _t103 = _t99;
            _t104 = 1.0 - _t99;
        }
        double _t105, _t106;
        if (_t12 < 0.5) {
            _t105 = _t103;
            _t106 = _t104;
        } else {
            _t105 = _t104;
            _t106 = _t103;
        }
        double _sfx0 = java.lang.Math.fma(_t71, _t105, _t76 * _t106);
        double _sfx1 = java.lang.Math.fma(_t77, _t105, _t78 * _t106);
        double _sfx2 = java.lang.Math.fma(_t74, _t105, _t75 * _t106);
        double _sfx3 = java.lang.Math.fma(_t72, _t105, _t73 * _t106);
        return new DoubleQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /** Piece 3 of {@code squad}, split to fit the inline budget; reached only through it. */
    private DoubleQuat squad_sa7490d9e_2_mulAdd(double _t12, double _t16, double _t71, double _t72, double _t73, double _t74, double _t75, double _t76, double _t77, double _t78) {
        double _t79 = _t72 + _t73;
        double _t80 = _t74 + _t75;
        double _t81 = _t71 + _t76;
        double _t82 = _t77 + _t78;
        double _t87 = Math.min(4.0, _t79 * _t79 + (_t80 * _t80 + (_t81 * _t81 + _t82 * _t82)));
        double _t89 = 4.0 - _t87;
        double _t92 = _t16 * quatArcAngle(_t87);
        double _t96 = java.lang.Math.sqrt(_t89 * _t87);
        double _t99 = _t87 > _t89 ? _t16 : 0.0;
        double _t101 = 2.0 / _t96 * Math.sinWithCos(_t92);
        double _t103, _t104;
        if (_t96 > 2.0E-14) {
            _t103 = _t101;
            _t104 = (1.0 - 0.5 * _t87) * _t101 + Math.cosWithSin(_t92);
        } else {
            _t103 = _t99;
            _t104 = 1.0 - _t99;
        }
        double _t105, _t106;
        if (_t12 < 0.5) {
            _t105 = _t103;
            _t106 = _t104;
        } else {
            _t105 = _t104;
            _t106 = _t103;
        }
        double _sfx0 = _t71 * _t105 + _t76 * _t106;
        double _sfx1 = _t77 * _t105 + _t78 * _t106;
        double _sfx2 = _t74 * _t105 + _t75 * _t106;
        double _sfx3 = _t72 * _t105 + _t73 * _t106;
        return new DoubleQuat(_sfx0, _sfx1, _sfx2, _sfx3);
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
    public DoubleQuat mul(DoubleQuat other) {
        double otherX = other.x;
        double otherY = other.y;
        double otherZ = other.z;
        double otherW = other.w;
        if (org.joml2.internal.FmaSwitch.ON) {
            return new DoubleQuat(java.lang.Math.fma(otherX, this.w, otherW * this.x) + java.lang.Math.fma(otherZ, this.y, -(otherY * this.z)), java.lang.Math.fma(otherX, this.z, otherW * this.y) + java.lang.Math.fma(otherY, this.w, otherZ * -this.x), java.lang.Math.fma(otherY, this.x, otherZ * this.w) + java.lang.Math.fma(otherW, this.z, -(otherX * this.y)), java.lang.Math.fma(otherW, this.w, otherX * -this.x) - java.lang.Math.fma(otherY, this.y, otherZ * this.z));
        } else {
            return new DoubleQuat(otherX * this.w + otherW * this.x + (otherZ * this.y - otherY * this.z), otherX * this.z + otherW * this.y + (otherY * this.w - otherZ * this.x), otherY * this.x + otherZ * this.w + (otherW * this.z - otherX * this.y), otherW * this.w - otherX * this.x - (otherY * this.y + otherZ * this.z));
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
    public DoubleQuat mul(double otherX, double otherY, double otherZ, double otherW) {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new DoubleQuat(java.lang.Math.fma(otherX, this.w, otherW * this.x) + java.lang.Math.fma(otherZ, this.y, -(otherY * this.z)), java.lang.Math.fma(otherX, this.z, otherW * this.y) + java.lang.Math.fma(otherY, this.w, otherZ * -this.x), java.lang.Math.fma(otherY, this.x, otherZ * this.w) + java.lang.Math.fma(otherW, this.z, -(otherX * this.y)), java.lang.Math.fma(otherW, this.w, otherX * -this.x) - java.lang.Math.fma(otherY, this.y, otherZ * this.z));
        } else {
            return new DoubleQuat(otherX * this.w + otherW * this.x + (otherZ * this.y - otherY * this.z), otherX * this.z + otherW * this.y + (otherY * this.w - otherZ * this.x), otherY * this.x + otherZ * this.w + (otherW * this.z - otherX * this.y), otherW * this.w - otherX * this.x - (otherY * this.y + otherZ * this.z));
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
    public DoubleQuat preMul(DoubleQuat other) {
        double otherX = other.x;
        double otherY = other.y;
        double otherZ = other.z;
        double otherW = other.w;
        if (org.joml2.internal.FmaSwitch.ON) {
            return new DoubleQuat(java.lang.Math.fma(otherX, this.w, otherW * this.x) + java.lang.Math.fma(otherY, this.z, -(otherZ * this.y)), java.lang.Math.fma(otherY, this.w, otherZ * this.x) + java.lang.Math.fma(otherW, this.y, -otherX * this.z), java.lang.Math.fma(otherX, this.y, otherW * this.z) + java.lang.Math.fma(otherZ, this.w, -(otherY * this.x)), java.lang.Math.fma(otherW, this.w, -otherX * this.x) - java.lang.Math.fma(otherY, this.y, otherZ * this.z));
        } else {
            return new DoubleQuat(otherX * this.w + otherW * this.x + (otherY * this.z - otherZ * this.y), otherY * this.w + otherZ * this.x + (otherW * this.y - otherX * this.z), otherX * this.y + otherW * this.z + (otherZ * this.w - otherY * this.x), otherW * this.w - otherX * this.x - (otherY * this.y + otherZ * this.z));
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
    public DoubleQuat preMul(double otherX, double otherY, double otherZ, double otherW) {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new DoubleQuat(java.lang.Math.fma(otherX, this.w, otherW * this.x) + java.lang.Math.fma(otherY, this.z, -(otherZ * this.y)), java.lang.Math.fma(otherY, this.w, otherZ * this.x) + java.lang.Math.fma(otherW, this.y, -otherX * this.z), java.lang.Math.fma(otherX, this.y, otherW * this.z) + java.lang.Math.fma(otherZ, this.w, -(otherY * this.x)), java.lang.Math.fma(otherW, this.w, -otherX * this.x) - java.lang.Math.fma(otherY, this.y, otherZ * this.z));
        } else {
            return new DoubleQuat(otherX * this.w + otherW * this.x + (otherY * this.z - otherZ * this.y), otherY * this.w + otherZ * this.x + (otherW * this.y - otherX * this.z), otherX * this.y + otherW * this.z + (otherZ * this.w - otherY * this.x), otherW * this.w - otherX * this.x - (otherY * this.y + otherZ * this.z));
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
    public DoubleQuat addScaled(DoubleQuat other, double weight) {
        double otherX = other.x;
        double otherY = other.y;
        double otherZ = other.z;
        double otherW = other.w;
        if (org.joml2.internal.FmaSwitch.ON) {
            return new DoubleQuat(java.lang.Math.fma(weight, otherX, this.x), java.lang.Math.fma(weight, otherY, this.y), java.lang.Math.fma(weight, otherZ, this.z), java.lang.Math.fma(weight, otherW, this.w));
        } else {
            return new DoubleQuat(weight * otherX + this.x, weight * otherY + this.y, weight * otherZ + this.z, weight * otherW + this.w);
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
    public DoubleQuat addScaled(double otherX, double otherY, double otherZ, double otherW, double weight) {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new DoubleQuat(java.lang.Math.fma(weight, otherX, this.x), java.lang.Math.fma(weight, otherY, this.y), java.lang.Math.fma(weight, otherZ, this.z), java.lang.Math.fma(weight, otherW, this.w));
        } else {
            return new DoubleQuat(weight * otherX + this.x, weight * otherY + this.y, weight * otherZ + this.z, weight * otherW + this.w);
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
    public double angleTo(DoubleQuat other) {
        double otherX = other.x;
        double otherY = other.y;
        double otherZ = other.z;
        double otherW = other.w;
        if (!org.joml2.internal.FmaSwitch.ON) return angleTo_mulAdd(otherX, otherY, otherZ, otherW);
        double _t9, _t10, _t11, _t12;
        if (-java.lang.Math.fma(otherW, this.w, java.lang.Math.fma(otherZ, this.z, java.lang.Math.fma(otherX, this.x, otherY * this.y))) > 0.0) {
            _t9 = -otherW;
            _t10 = -otherZ;
            _t11 = -otherX;
            _t12 = -otherY;
        } else {
            _t9 = otherW;
            _t10 = otherZ;
            _t11 = otherX;
            _t12 = otherY;
        }
        double _t13 = this.w - _t9;
        double _t14 = this.z - _t10;
        double _t15 = this.x - _t11;
        double _t16 = this.y - _t12;
        double _t17 = this.w + _t9;
        double _t18 = this.z + _t10;
        double _t19 = this.x + _t11;
        double _t20 = this.y + _t12;
        return 4.0 * Math.atan2(java.lang.Math.sqrt(java.lang.Math.fma(_t13, _t13, java.lang.Math.fma(_t14, _t14, java.lang.Math.fma(_t15, _t15, _t16 * _t16)))), java.lang.Math.sqrt(java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20)))));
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
        double _t9, _t10, _t11, _t12;
        if (-java.lang.Math.fma(otherW, this.w, java.lang.Math.fma(otherZ, this.z, java.lang.Math.fma(otherX, this.x, otherY * this.y))) > 0.0) {
            _t9 = -otherW;
            _t10 = -otherZ;
            _t11 = -otherX;
            _t12 = -otherY;
        } else {
            _t9 = otherW;
            _t10 = otherZ;
            _t11 = otherX;
            _t12 = otherY;
        }
        double _t13 = this.w - _t9;
        double _t14 = this.z - _t10;
        double _t15 = this.x - _t11;
        double _t16 = this.y - _t12;
        double _t17 = this.w + _t9;
        double _t18 = this.z + _t10;
        double _t19 = this.x + _t11;
        double _t20 = this.y + _t12;
        return 4.0 * Math.atan2(java.lang.Math.sqrt(java.lang.Math.fma(_t13, _t13, java.lang.Math.fma(_t14, _t14, java.lang.Math.fma(_t15, _t15, _t16 * _t16)))), java.lang.Math.sqrt(java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20)))));
    }

    /** {@code angleTo} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private double angleTo_mulAdd(double otherX, double otherY, double otherZ, double otherW) {
        double _t9, _t10, _t11, _t12;
        if (-(otherW * this.w + (otherZ * this.z + (otherX * this.x + otherY * this.y))) > 0.0) {
            _t9 = -otherW;
            _t10 = -otherZ;
            _t11 = -otherX;
            _t12 = -otherY;
        } else {
            _t9 = otherW;
            _t10 = otherZ;
            _t11 = otherX;
            _t12 = otherY;
        }
        double _t13 = this.w - _t9;
        double _t14 = this.z - _t10;
        double _t15 = this.x - _t11;
        double _t16 = this.y - _t12;
        double _t17 = this.w + _t9;
        double _t18 = this.z + _t10;
        double _t19 = this.x + _t11;
        double _t20 = this.y + _t12;
        return 4.0 * Math.atan2(java.lang.Math.sqrt(_t13 * _t13 + (_t14 * _t14 + (_t15 * _t15 + _t16 * _t16))), java.lang.Math.sqrt(_t17 * _t17 + (_t18 * _t18 + (_t19 * _t19 + _t20 * _t20))));
    }

    /**
     * Get the normalized rotation axis of this quaternion (zero when the rotation angle is zero).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the resulting vector
     */
    public Double3 axis() {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t2 = java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y));
            double _t3 = 1.0 / java.lang.Math.sqrt(_t2);
            if (_t2 > 0.0) {
                return new Double3(this.x * _t3, this.y * _t3, this.z * _t3);
            } else {
                return Double3.ZERO;
            }
        } else {
            double _t2 = this.z * this.z + (this.x * this.x + this.y * this.y);
            double _t3 = 1.0 / java.lang.Math.sqrt(_t2);
            if (_t2 > 0.0) {
                return new Double3(this.x * _t3, this.y * _t3, this.z * _t3);
            } else {
                return Double3.ZERO;
            }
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
    public DoubleQuat calculateW() {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = java.lang.Math.abs(this.x);
            double _t1 = java.lang.Math.abs(this.y);
            double _t2 = java.lang.Math.abs(this.z);
            double _t3 = Math.max(_t0, _t1);
            double _t4 = Math.min(_t0, _t1);
            double _t5 = Math.min(_t3, _t2);
            double _t6 = Math.max(_t3, _t2);
            return new DoubleQuat(this.x, this.y, this.z, java.lang.Math.sqrt(Math.max(0.0, java.lang.Math.fma(-_t5, _t5, java.lang.Math.fma(-_t4, _t4, java.lang.Math.fma(-_t6, _t6, 1.0))))));
        } else {
            double _t0 = java.lang.Math.abs(this.x);
            double _t1 = java.lang.Math.abs(this.y);
            double _t2 = java.lang.Math.abs(this.z);
            double _t3 = Math.max(_t0, _t1);
            double _t4 = Math.min(_t0, _t1);
            double _t5 = Math.min(_t3, _t2);
            double _t6 = Math.max(_t3, _t2);
            return new DoubleQuat(this.x, this.y, this.z, java.lang.Math.sqrt(Math.max(0.0, 1.0 - _t6 * _t6 - _t4 * _t4 - _t5 * _t5)));
        }
    }

    /**
     * Conjugate this quaternion.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the resulting quaternion
     */
    public DoubleQuat conjugate() {
        return new DoubleQuat(-this.x, -this.y, -this.z, this.w);
    }

    /**
     * Conjugate this quaternion by {@code q} using {@code q * this * conj(q)} (equivalent to
     * {@code q * this * q^-1} for unit quaternions).
     * <p>
     * Valid input: {@code q} must have unit length.
     *
     * @param q the quaternion to conjugate by
     * @return the resulting quaternion
     */
    public DoubleQuat conjugateBy(DoubleQuat q) {
        double qX = q.x;
        double qY = q.y;
        double qZ = q.z;
        double qW = q.w;
        if (!org.joml2.internal.FmaSwitch.ON) return conjugateBy_mulAdd(qX, qY, qZ, qW);
        double _t20 = java.lang.Math.fma(qX, this.y, qW * this.z) + java.lang.Math.fma(qZ, this.w, qY * -this.x);
        double _t21 = java.lang.Math.fma(qY, this.w, qZ * this.x) + java.lang.Math.fma(qW, this.y, -(qX * this.z));
        double _t22 = java.lang.Math.fma(qX, this.w, qW * this.x) + java.lang.Math.fma(qY, this.z, -(qZ * this.y));
        double _t23 = java.lang.Math.fma(qW, this.w, qX * -this.x) - java.lang.Math.fma(qY, this.y, qZ * this.z);
        return new DoubleQuat(java.lang.Math.fma(qY, _t20, -qZ * _t21) + java.lang.Math.fma(qW, _t22, -qX * _t23), java.lang.Math.fma(qZ, _t22, -qY * _t23) + java.lang.Math.fma(qW, _t21, -qX * _t20), java.lang.Math.fma(qX, _t21, qW * _t20) + java.lang.Math.fma(-qY, _t22, -qZ * _t23), java.lang.Math.fma(qX, _t22, qW * _t23) - java.lang.Math.fma(-qZ, _t20, -qY * _t21));
    }

    /**
     * Conjugate this quaternion by ({@code qX}, {@code qY}, {@code qZ}, {@code qW}) using
     * {@code q * this * conj(q)} (equivalent to {@code q * this * q^-1} for unit quaternions).
     * <p>
     * Valid input: {@code (qX, qY, qZ, qW)} must have unit length.
     *
     * @param qX the {@code x} component of the quaternion {@code (qX, qY, qZ, qW)}
     * @param qY the {@code y} component of the quaternion {@code (qX, qY, qZ, qW)}
     * @param qZ the {@code z} component of the quaternion {@code (qX, qY, qZ, qW)}
     * @param qW the {@code w} component of the quaternion {@code (qX, qY, qZ, qW)}
     * @return the resulting quaternion
     */
    public DoubleQuat conjugateBy(double qX, double qY, double qZ, double qW) {
        if (!org.joml2.internal.FmaSwitch.ON) return conjugateBy_mulAdd(qX, qY, qZ, qW);
        double _t20 = java.lang.Math.fma(qX, this.y, qW * this.z) + java.lang.Math.fma(qZ, this.w, qY * -this.x);
        double _t21 = java.lang.Math.fma(qY, this.w, qZ * this.x) + java.lang.Math.fma(qW, this.y, -(qX * this.z));
        double _t22 = java.lang.Math.fma(qX, this.w, qW * this.x) + java.lang.Math.fma(qY, this.z, -(qZ * this.y));
        double _t23 = java.lang.Math.fma(qW, this.w, qX * -this.x) - java.lang.Math.fma(qY, this.y, qZ * this.z);
        return new DoubleQuat(java.lang.Math.fma(qY, _t20, -qZ * _t21) + java.lang.Math.fma(qW, _t22, -qX * _t23), java.lang.Math.fma(qZ, _t22, -qY * _t23) + java.lang.Math.fma(qW, _t21, -qX * _t20), java.lang.Math.fma(qX, _t21, qW * _t20) + java.lang.Math.fma(-qY, _t22, -qZ * _t23), java.lang.Math.fma(qX, _t22, qW * _t23) - java.lang.Math.fma(-qZ, _t20, -qY * _t21));
    }

    /** {@code conjugateBy} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat conjugateBy_mulAdd(double qX, double qY, double qZ, double qW) {
        double _t20 = qX * this.y + qW * this.z + (qZ * this.w - qY * this.x);
        double _t21 = qY * this.w + qZ * this.x + (qW * this.y - qX * this.z);
        double _t22 = qX * this.w + qW * this.x + (qY * this.z - qZ * this.y);
        double _t23 = qW * this.w - qX * this.x - (qY * this.y + qZ * this.z);
        return new DoubleQuat(qY * _t20 - qZ * _t21 + (qW * _t22 - qX * _t23), qZ * _t22 - qY * _t23 + (qW * _t21 - qX * _t20), qX * _t21 + qW * _t20 + (-qY * _t22 - qZ * _t23), qX * _t22 + qW * _t23 - (-qZ * _t20 - qY * _t21));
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
    public DoubleQuat difference(DoubleQuat other) {
        double otherX = other.x;
        double otherY = other.y;
        double otherZ = other.z;
        double otherW = other.w;
        if (!org.joml2.internal.FmaSwitch.ON) return difference_mulAdd(otherX, otherY, otherZ, otherW);
        double _t3_inv = 1.0 / java.lang.Math.fma(this.w, this.w, java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y)));
        double _sp1 = _t3_inv * this.z;
        double _sp0 = this.y * _t3_inv;
        return new DoubleQuat((java.lang.Math.fma(otherX, this.w, -otherW * this.x) + java.lang.Math.fma(otherY, this.z, -otherZ * this.y)) * _t3_inv, java.lang.Math.fma(java.lang.Math.fma(otherY, this.w, otherZ * this.x), _t3_inv, java.lang.Math.fma(-otherX, _sp1, -otherW * _sp0)), (java.lang.Math.fma(otherX, this.y, -otherW * this.z) + java.lang.Math.fma(otherZ, this.w, -otherY * this.x)) * _t3_inv, java.lang.Math.fma(java.lang.Math.fma(otherX, this.x, otherW * this.w), _t3_inv, java.lang.Math.fma(otherZ, _sp1, otherY * _sp0)));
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
    public DoubleQuat difference(double otherX, double otherY, double otherZ, double otherW) {
        if (!org.joml2.internal.FmaSwitch.ON) return difference_mulAdd(otherX, otherY, otherZ, otherW);
        double _t3_inv = 1.0 / java.lang.Math.fma(this.w, this.w, java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y)));
        double _sp1 = _t3_inv * this.z;
        double _sp0 = this.y * _t3_inv;
        return new DoubleQuat((java.lang.Math.fma(otherX, this.w, -otherW * this.x) + java.lang.Math.fma(otherY, this.z, -otherZ * this.y)) * _t3_inv, java.lang.Math.fma(java.lang.Math.fma(otherY, this.w, otherZ * this.x), _t3_inv, java.lang.Math.fma(-otherX, _sp1, -otherW * _sp0)), (java.lang.Math.fma(otherX, this.y, -otherW * this.z) + java.lang.Math.fma(otherZ, this.w, -otherY * this.x)) * _t3_inv, java.lang.Math.fma(java.lang.Math.fma(otherX, this.x, otherW * this.w), _t3_inv, java.lang.Math.fma(otherZ, _sp1, otherY * _sp0)));
    }

    /** {@code difference} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat difference_mulAdd(double otherX, double otherY, double otherZ, double otherW) {
        double _t3_inv = 1.0 / (this.w * this.w + (this.z * this.z + (this.x * this.x + this.y * this.y)));
        double _sp1 = _t3_inv * this.z;
        double _sp0 = this.y * _t3_inv;
        return new DoubleQuat((otherX * this.w - otherW * this.x + (otherY * this.z - otherZ * this.y)) * _t3_inv, (otherY * this.w + otherZ * this.x) * _t3_inv + (-otherX * _sp1 - otherW * _sp0), (otherX * this.y - otherW * this.z + (otherZ * this.w - otherY * this.x)) * _t3_inv, (otherX * this.x + otherW * this.w) * _t3_inv + (otherZ * _sp1 + otherY * _sp0));
    }

    /**
     * Compute the dot product of this quaternion and {@code other}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the other operand of the dot product
     * @return the dot product of this quaternion and {@code other}
     */
    public double dot(DoubleQuat other) {
        double otherX = other.x;
        double otherY = other.y;
        double otherZ = other.z;
        double otherW = other.w;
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
     * Compute the exponential of this quaternion.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the resulting quaternion
     */
    public DoubleQuat exp() {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t2 = Math.exp(this.w);
            if (!(_t2 > -1.0 && _t2 < Double.POSITIVE_INFINITY)) return exp_degenerate_fma();
            double _t4 = java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y));
            double _t5 = java.lang.Math.sqrt(_t4);
            double _t10 = _t2 * (Math.sinWithCos(_t5) / _t5);
            if (_t4 > 0.0) {
                return new DoubleQuat(this.x * _t10, this.y * _t10, this.z * _t10, Math.cosWithSin(_t5) * _t2);
            } else {
                return new DoubleQuat(0.0, 0.0, 0.0, Math.cosWithSin(_t5) * _t2);
            }
        } else {
            double _t2 = Math.exp(this.w);
            if (!(_t2 > -1.0 && _t2 < Double.POSITIVE_INFINITY)) return exp_degenerate_mulAdd();
            double _t4 = this.z * this.z + (this.x * this.x + this.y * this.y);
            double _t5 = java.lang.Math.sqrt(_t4);
            double _t10 = _t2 * (Math.sinWithCos(_t5) / _t5);
            if (_t4 > 0.0) {
                return new DoubleQuat(this.x * _t10, this.y * _t10, this.z * _t10, Math.cosWithSin(_t5) * _t2);
            } else {
                return new DoubleQuat(0.0, 0.0, 0.0, Math.cosWithSin(_t5) * _t2);
            }
        }
    }

    /**
     * Degenerate-input path of {@code exp}: its methods leave here when the exponential of the
     * scalar part overflows or is NaN; reached only through them.
     */
    private DoubleQuat exp_degenerate_fma() {
        double _t3 = Math.min(Math.exp(0.5 * this.w), 1.7976931348623157E308);
        double _t5 = java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y));
        double _t6 = java.lang.Math.sqrt(_t5);
        double _t10 = Math.sinWithCos(_t6) / _t6;
        if (_t5 > 0.0) {
            return new DoubleQuat(_t3 * (_t3 * (this.x * _t10)), _t3 * (_t3 * (this.y * _t10)), _t3 * (_t3 * (this.z * _t10)), _t3 * (Math.cosWithSin(_t6) * _t3));
        } else {
            return new DoubleQuat(0.0, 0.0, 0.0, _t3 * (Math.cosWithSin(_t6) * _t3));
        }
    }

    /**
     * Degenerate-input path of {@code exp}: its methods leave here when the exponential of the
     * scalar part overflows or is NaN; reached only through them.
     */
    private DoubleQuat exp_degenerate_mulAdd() {
        double _t3 = Math.min(Math.exp(0.5 * this.w), 1.7976931348623157E308);
        double _t5 = this.z * this.z + (this.x * this.x + this.y * this.y);
        double _t6 = java.lang.Math.sqrt(_t5);
        double _t10 = Math.sinWithCos(_t6) / _t6;
        if (_t5 > 0.0) {
            return new DoubleQuat(_t3 * (_t3 * (this.x * _t10)), _t3 * (_t3 * (this.y * _t10)), _t3 * (_t3 * (this.z * _t10)), _t3 * (Math.cosWithSin(_t6) * _t3));
        } else {
            return new DoubleQuat(0.0, 0.0, 0.0, _t3 * (Math.cosWithSin(_t6) * _t3));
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
     * {@code double} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Double3 getEulerAnglesXYZ() {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesXYZ_mulAdd();
        double _t1 = this.y * this.z;
        double _t2 = this.y * this.w;
        double _t10 = 2.0 * java.lang.Math.fma(this.x, this.z, _t2);
        double _t11 = 2.0 * java.lang.Math.fma(this.x, this.w, _t1);
        double _t12 = 2.0 * java.lang.Math.fma(this.x, this.w, -_t1);
        double _t13 = java.lang.Math.fma(-2.0, java.lang.Math.fma(this.x, this.x, this.y * this.y), 1.0);
        double _t14 = java.lang.Math.fma(-2.0, java.lang.Math.fma(this.x, this.x, this.z * this.z), 1.0);
        double _t16 = java.lang.Math.fma(_t13, _t13, _t12 * _t12);
        if (_t16 <= java.lang.Math.fma(_t10, _t10, _t16) * 7.888609052210118E-31) {
            return new Double3(Math.atan2(_t11, _t14), Math.atan2(_t10, java.lang.Math.sqrt(_t16)), 0.0);
        } else {
            return new Double3(Math.atan2(_t12, _t13), Math.atan2(_t10, java.lang.Math.sqrt(_t16)), Math.atan2(java.lang.Math.fma(_t13, 2.0 * java.lang.Math.fma(this.x, this.y, this.z * this.w), 2.0 * java.lang.Math.fma(this.x, this.z, -_t2) * _t12), java.lang.Math.fma(_t13, _t14, _t11 * _t12)));
        }
    }

    /** {@code getEulerAnglesXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesXYZ_mulAdd() {
        double _t1 = this.y * this.z;
        double _t2 = this.y * this.w;
        double _t10 = 2.0 * (this.x * this.z + _t2);
        double _t11 = 2.0 * (this.x * this.w + _t1);
        double _t12 = 2.0 * (this.x * this.w - _t1);
        double _t13 = 1.0 - 2.0 * (this.x * this.x + this.y * this.y);
        double _t14 = 1.0 - 2.0 * (this.x * this.x + this.z * this.z);
        double _t16 = _t13 * _t13 + _t12 * _t12;
        if (_t16 <= (_t10 * _t10 + _t16) * 7.888609052210118E-31) {
            return new Double3(Math.atan2(_t11, _t14), Math.atan2(_t10, java.lang.Math.sqrt(_t16)), 0.0);
        } else {
            return new Double3(Math.atan2(_t12, _t13), Math.atan2(_t10, java.lang.Math.sqrt(_t16)), Math.atan2(_t13 * (2.0 * (this.x * this.y + this.z * this.w)) + 2.0 * (this.x * this.z - _t2) * _t12, _t13 * _t14 + _t11 * _t12));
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
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Double3 getEulerAnglesXYZ(double epsilon) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesXYZ_mulAdd(epsilon);
        double _t1 = this.y * this.z;
        double _t2 = this.y * this.w;
        double _t10 = 2.0 * java.lang.Math.fma(this.x, this.z, _t2);
        double _t11 = 2.0 * java.lang.Math.fma(this.x, this.w, _t1);
        double _t12 = 2.0 * java.lang.Math.fma(this.x, this.w, -_t1);
        double _t13 = java.lang.Math.fma(-2.0, java.lang.Math.fma(this.x, this.x, this.y * this.y), 1.0);
        double _t14 = java.lang.Math.fma(-2.0, java.lang.Math.fma(this.x, this.x, this.z * this.z), 1.0);
        double _t16 = java.lang.Math.fma(_t13, _t13, _t12 * _t12);
        if (_t16 <= epsilon * java.lang.Math.fma(_t10, _t10, _t16)) {
            return new Double3(Math.atan2(_t11, _t14), Math.atan2(_t10, java.lang.Math.sqrt(_t16)), 0.0);
        } else {
            return new Double3(Math.atan2(_t12, _t13), Math.atan2(_t10, java.lang.Math.sqrt(_t16)), Math.atan2(java.lang.Math.fma(_t13, 2.0 * java.lang.Math.fma(this.x, this.y, this.z * this.w), 2.0 * java.lang.Math.fma(this.x, this.z, -_t2) * _t12), java.lang.Math.fma(_t13, _t14, _t11 * _t12)));
        }
    }

    /** {@code getEulerAnglesXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesXYZ_mulAdd(double epsilon) {
        double _t1 = this.y * this.z;
        double _t2 = this.y * this.w;
        double _t10 = 2.0 * (this.x * this.z + _t2);
        double _t11 = 2.0 * (this.x * this.w + _t1);
        double _t12 = 2.0 * (this.x * this.w - _t1);
        double _t13 = 1.0 - 2.0 * (this.x * this.x + this.y * this.y);
        double _t14 = 1.0 - 2.0 * (this.x * this.x + this.z * this.z);
        double _t16 = _t13 * _t13 + _t12 * _t12;
        if (_t16 <= epsilon * (_t10 * _t10 + _t16)) {
            return new Double3(Math.atan2(_t11, _t14), Math.atan2(_t10, java.lang.Math.sqrt(_t16)), 0.0);
        } else {
            return new Double3(Math.atan2(_t12, _t13), Math.atan2(_t10, java.lang.Math.sqrt(_t16)), Math.atan2(_t13 * (2.0 * (this.x * this.y + this.z * this.w)) + 2.0 * (this.x * this.z - _t2) * _t12, _t13 * _t14 + _t11 * _t12));
        }
    }

    /** Private tail of {@code getEulerAnglesXZY}; reached only through it. */
    private Double3 getEulerAnglesXZY_s0_tail_fma(double _t10, double _t14, double _t1, double _t12, double _t9, double _t11) {
        if (_t14 <= java.lang.Math.fma(_t10, _t10, _t14) * 7.888609052210118E-31) {
            return new Double3(Math.atan2(2.0 * java.lang.Math.fma(this.x, this.w, -_t1), _t12), 0.0, Math.atan2(_t10, java.lang.Math.sqrt(_t14)));
        } else {
            return new Double3(Math.atan2(_t9, _t11), Math.atan2(java.lang.Math.fma(2.0 * java.lang.Math.fma(this.x, this.y, this.z * this.w), _t9, _t11 * -2.0 * java.lang.Math.fma(this.x, this.z, this.y * -this.w)), java.lang.Math.fma(_t12, _t11, _t9 * -2.0 * java.lang.Math.fma(this.y, this.z, this.x * -this.w))), Math.atan2(_t10, java.lang.Math.sqrt(_t14)));
        }
    }

    /** Private tail of {@code getEulerAnglesXZY}; reached only through it. */
    private Double3 getEulerAnglesXZY_s0_tail_mulAdd(double _t10, double _t14, double _t1, double _t12, double _t9, double _t11) {
        if (_t14 <= (_t10 * _t10 + _t14) * 7.888609052210118E-31) {
            return new Double3(Math.atan2(2.0 * (this.x * this.w - _t1), _t12), 0.0, Math.atan2(_t10, java.lang.Math.sqrt(_t14)));
        } else {
            return new Double3(Math.atan2(_t9, _t11), Math.atan2(2.0 * (this.x * this.y + this.z * this.w) * _t9 - _t11 * 2.0 * (this.x * this.z - this.y * this.w), _t12 * _t11 - _t9 * 2.0 * (this.y * this.z - this.x * this.w)), Math.atan2(_t10, java.lang.Math.sqrt(_t14)));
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
     * {@code double} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Double3 getEulerAnglesXZY() {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t1 = this.y * this.z;
            double _t9 = 2.0 * java.lang.Math.fma(this.x, this.w, _t1);
            double _t11 = java.lang.Math.fma(-2.0, java.lang.Math.fma(this.x, this.x, this.z * this.z), 1.0);
            return getEulerAnglesXZY_s0_tail_fma(2.0 * java.lang.Math.fma(this.z, this.w, -(this.x * this.y)), java.lang.Math.fma(_t11, _t11, _t9 * _t9), _t1, java.lang.Math.fma(-2.0, java.lang.Math.fma(this.x, this.x, this.y * this.y), 1.0), _t9, _t11);
        } else {
            double _t1 = this.y * this.z;
            double _t9 = 2.0 * (this.x * this.w + _t1);
            double _t11 = 1.0 - 2.0 * (this.x * this.x + this.z * this.z);
            return getEulerAnglesXZY_s0_tail_mulAdd(2.0 * (this.z * this.w - this.x * this.y), _t11 * _t11 + _t9 * _t9, _t1, 1.0 - 2.0 * (this.x * this.x + this.y * this.y), _t9, _t11);
        }
    }

    /** Private tail of {@code getEulerAnglesXZY}; reached only through it. */
    private Double3 getEulerAnglesXZY_s57caca1b_tail_fma(double epsilon, double _t10, double _t14, double _t1, double _t12, double _t9, double _t11) {
        if (_t14 <= epsilon * java.lang.Math.fma(_t10, _t10, _t14)) {
            return new Double3(Math.atan2(2.0 * java.lang.Math.fma(this.x, this.w, -_t1), _t12), 0.0, Math.atan2(_t10, java.lang.Math.sqrt(_t14)));
        } else {
            return new Double3(Math.atan2(_t9, _t11), Math.atan2(java.lang.Math.fma(2.0 * java.lang.Math.fma(this.x, this.y, this.z * this.w), _t9, _t11 * -2.0 * java.lang.Math.fma(this.x, this.z, this.y * -this.w)), java.lang.Math.fma(_t12, _t11, _t9 * -2.0 * java.lang.Math.fma(this.y, this.z, this.x * -this.w))), Math.atan2(_t10, java.lang.Math.sqrt(_t14)));
        }
    }

    /** Private tail of {@code getEulerAnglesXZY}; reached only through it. */
    private Double3 getEulerAnglesXZY_s57caca1b_tail_mulAdd(double epsilon, double _t10, double _t14, double _t1, double _t12, double _t9, double _t11) {
        if (_t14 <= epsilon * (_t10 * _t10 + _t14)) {
            return new Double3(Math.atan2(2.0 * (this.x * this.w - _t1), _t12), 0.0, Math.atan2(_t10, java.lang.Math.sqrt(_t14)));
        } else {
            return new Double3(Math.atan2(_t9, _t11), Math.atan2(2.0 * (this.x * this.y + this.z * this.w) * _t9 - _t11 * 2.0 * (this.x * this.z - this.y * this.w), _t12 * _t11 - _t9 * 2.0 * (this.y * this.z - this.x * this.w)), Math.atan2(_t10, java.lang.Math.sqrt(_t14)));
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
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Double3 getEulerAnglesXZY(double epsilon) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t1 = this.y * this.z;
            double _t9 = 2.0 * java.lang.Math.fma(this.x, this.w, _t1);
            double _t11 = java.lang.Math.fma(-2.0, java.lang.Math.fma(this.x, this.x, this.z * this.z), 1.0);
            return getEulerAnglesXZY_s57caca1b_tail_fma(epsilon, 2.0 * java.lang.Math.fma(this.z, this.w, -(this.x * this.y)), java.lang.Math.fma(_t11, _t11, _t9 * _t9), _t1, java.lang.Math.fma(-2.0, java.lang.Math.fma(this.x, this.x, this.y * this.y), 1.0), _t9, _t11);
        } else {
            double _t1 = this.y * this.z;
            double _t9 = 2.0 * (this.x * this.w + _t1);
            double _t11 = 1.0 - 2.0 * (this.x * this.x + this.z * this.z);
            return getEulerAnglesXZY_s57caca1b_tail_mulAdd(epsilon, 2.0 * (this.z * this.w - this.x * this.y), _t11 * _t11 + _t9 * _t9, _t1, 1.0 - 2.0 * (this.x * this.x + this.y * this.y), _t9, _t11);
        }
    }

    /** Private tail of {@code getEulerAnglesYXZ}; reached only through it. */
    private Double3 getEulerAnglesYXZ_s0_tail_fma(double _t10, double _t14, double _t12, double _t9, double _t11, double _t0, double _t2) {
        if (_t14 <= java.lang.Math.fma(_t10, _t10, _t14) * 7.888609052210118E-31) {
            return new Double3(Math.atan2(_t10, java.lang.Math.sqrt(_t14)), Math.atan2(2.0 * java.lang.Math.fma(this.y, this.w, -(this.x * this.z)), _t12), 0.0);
        } else {
            return new Double3(Math.atan2(_t10, java.lang.Math.sqrt(_t14)), Math.atan2(_t9, _t11), Math.atan2(java.lang.Math.fma(_t9, 2.0 * java.lang.Math.fma(this.x, this.w, _t0), _t11 * -2.0 * java.lang.Math.fma(this.x, this.y, -(this.z * this.w))), java.lang.Math.fma(_t11, _t12, _t9 * -2.0 * java.lang.Math.fma(this.x, this.z, -_t2))));
        }
    }

    /** Private tail of {@code getEulerAnglesYXZ}; reached only through it. */
    private Double3 getEulerAnglesYXZ_s0_tail_mulAdd(double _t10, double _t14, double _t12, double _t9, double _t11, double _t0, double _t2) {
        if (_t14 <= (_t10 * _t10 + _t14) * 7.888609052210118E-31) {
            return new Double3(Math.atan2(_t10, java.lang.Math.sqrt(_t14)), Math.atan2(2.0 * (this.y * this.w - this.x * this.z), _t12), 0.0);
        } else {
            return new Double3(Math.atan2(_t10, java.lang.Math.sqrt(_t14)), Math.atan2(_t9, _t11), Math.atan2(_t9 * (2.0 * (this.x * this.w + _t0)) - _t11 * 2.0 * (this.x * this.y - this.z * this.w), _t11 * _t12 - _t9 * 2.0 * (this.x * this.z - _t2)));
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
     * {@code double} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Double3 getEulerAnglesYXZ() {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = this.y * this.z;
            double _t2 = this.y * this.w;
            double _t9 = 2.0 * java.lang.Math.fma(this.x, this.z, _t2);
            double _t11 = java.lang.Math.fma(-2.0, java.lang.Math.fma(this.x, this.x, this.y * this.y), 1.0);
            return getEulerAnglesYXZ_s0_tail_fma(2.0 * java.lang.Math.fma(this.x, this.w, -_t0), java.lang.Math.fma(_t11, _t11, _t9 * _t9), java.lang.Math.fma(-2.0, java.lang.Math.fma(this.y, this.y, this.z * this.z), 1.0), _t9, _t11, _t0, _t2);
        } else {
            double _t0 = this.y * this.z;
            double _t2 = this.y * this.w;
            double _t9 = 2.0 * (this.x * this.z + _t2);
            double _t11 = 1.0 - 2.0 * (this.x * this.x + this.y * this.y);
            return getEulerAnglesYXZ_s0_tail_mulAdd(2.0 * (this.x * this.w - _t0), _t11 * _t11 + _t9 * _t9, 1.0 - 2.0 * (this.y * this.y + this.z * this.z), _t9, _t11, _t0, _t2);
        }
    }

    /** Private tail of {@code getEulerAnglesYXZ}; reached only through it. */
    private Double3 getEulerAnglesYXZ_s57caca1b_tail_fma(double epsilon, double _t10, double _t14, double _t12, double _t9, double _t11, double _t0, double _t2) {
        if (_t14 <= epsilon * java.lang.Math.fma(_t10, _t10, _t14)) {
            return new Double3(Math.atan2(_t10, java.lang.Math.sqrt(_t14)), Math.atan2(2.0 * java.lang.Math.fma(this.y, this.w, -(this.x * this.z)), _t12), 0.0);
        } else {
            return new Double3(Math.atan2(_t10, java.lang.Math.sqrt(_t14)), Math.atan2(_t9, _t11), Math.atan2(java.lang.Math.fma(_t9, 2.0 * java.lang.Math.fma(this.x, this.w, _t0), _t11 * -2.0 * java.lang.Math.fma(this.x, this.y, -(this.z * this.w))), java.lang.Math.fma(_t11, _t12, _t9 * -2.0 * java.lang.Math.fma(this.x, this.z, -_t2))));
        }
    }

    /** Private tail of {@code getEulerAnglesYXZ}; reached only through it. */
    private Double3 getEulerAnglesYXZ_s57caca1b_tail_mulAdd(double epsilon, double _t10, double _t14, double _t12, double _t9, double _t11, double _t0, double _t2) {
        if (_t14 <= epsilon * (_t10 * _t10 + _t14)) {
            return new Double3(Math.atan2(_t10, java.lang.Math.sqrt(_t14)), Math.atan2(2.0 * (this.y * this.w - this.x * this.z), _t12), 0.0);
        } else {
            return new Double3(Math.atan2(_t10, java.lang.Math.sqrt(_t14)), Math.atan2(_t9, _t11), Math.atan2(_t9 * (2.0 * (this.x * this.w + _t0)) - _t11 * 2.0 * (this.x * this.y - this.z * this.w), _t11 * _t12 - _t9 * 2.0 * (this.x * this.z - _t2)));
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
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Double3 getEulerAnglesYXZ(double epsilon) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = this.y * this.z;
            double _t2 = this.y * this.w;
            double _t9 = 2.0 * java.lang.Math.fma(this.x, this.z, _t2);
            double _t11 = java.lang.Math.fma(-2.0, java.lang.Math.fma(this.x, this.x, this.y * this.y), 1.0);
            return getEulerAnglesYXZ_s57caca1b_tail_fma(epsilon, 2.0 * java.lang.Math.fma(this.x, this.w, -_t0), java.lang.Math.fma(_t11, _t11, _t9 * _t9), java.lang.Math.fma(-2.0, java.lang.Math.fma(this.y, this.y, this.z * this.z), 1.0), _t9, _t11, _t0, _t2);
        } else {
            double _t0 = this.y * this.z;
            double _t2 = this.y * this.w;
            double _t9 = 2.0 * (this.x * this.z + _t2);
            double _t11 = 1.0 - 2.0 * (this.x * this.x + this.y * this.y);
            return getEulerAnglesYXZ_s57caca1b_tail_mulAdd(epsilon, 2.0 * (this.x * this.w - _t0), _t11 * _t11 + _t9 * _t9, 1.0 - 2.0 * (this.y * this.y + this.z * this.z), _t9, _t11, _t0, _t2);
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
     * {@code double} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Double3 getEulerAnglesYZX() {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesYZX_mulAdd();
        double _t2 = this.z * this.w;
        double _t11 = 2.0 * java.lang.Math.fma(this.x, this.y, _t2);
        double _t12 = 2.0 * java.lang.Math.fma(this.x, this.z, this.y * this.w);
        double _t13 = 2.0 * java.lang.Math.fma(this.y, this.w, -(this.x * this.z));
        double _t14 = java.lang.Math.fma(-2.0, java.lang.Math.fma(this.y, this.y, this.z * this.z), 1.0);
        double _t15 = java.lang.Math.fma(-2.0, java.lang.Math.fma(this.x, this.x, this.y * this.y), 1.0);
        double _t17 = java.lang.Math.fma(_t14, _t14, _t13 * _t13);
        if (_t17 <= java.lang.Math.fma(_t11, _t11, _t17) * 7.888609052210118E-31) {
            return new Double3(0.0, Math.atan2(_t12, _t15), Math.atan2(_t11, java.lang.Math.sqrt(_t17)));
        } else {
            return new Double3(Math.atan2(java.lang.Math.fma(_t14, 2.0 * java.lang.Math.fma(this.x, this.w, this.y * this.z), 2.0 * java.lang.Math.fma(this.x, this.y, -_t2) * _t13), java.lang.Math.fma(_t15, _t14, _t12 * _t13)), Math.atan2(_t13, _t14), Math.atan2(_t11, java.lang.Math.sqrt(_t17)));
        }
    }

    /** {@code getEulerAnglesYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesYZX_mulAdd() {
        double _t2 = this.z * this.w;
        double _t11 = 2.0 * (this.x * this.y + _t2);
        double _t12 = 2.0 * (this.x * this.z + this.y * this.w);
        double _t13 = 2.0 * (this.y * this.w - this.x * this.z);
        double _t14 = 1.0 - 2.0 * (this.y * this.y + this.z * this.z);
        double _t15 = 1.0 - 2.0 * (this.x * this.x + this.y * this.y);
        double _t17 = _t14 * _t14 + _t13 * _t13;
        if (_t17 <= (_t11 * _t11 + _t17) * 7.888609052210118E-31) {
            return new Double3(0.0, Math.atan2(_t12, _t15), Math.atan2(_t11, java.lang.Math.sqrt(_t17)));
        } else {
            return new Double3(Math.atan2(_t14 * (2.0 * (this.x * this.w + this.y * this.z)) + 2.0 * (this.x * this.y - _t2) * _t13, _t15 * _t14 + _t12 * _t13), Math.atan2(_t13, _t14), Math.atan2(_t11, java.lang.Math.sqrt(_t17)));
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
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Double3 getEulerAnglesYZX(double epsilon) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesYZX_mulAdd(epsilon);
        double _t2 = this.z * this.w;
        double _t11 = 2.0 * java.lang.Math.fma(this.x, this.y, _t2);
        double _t12 = 2.0 * java.lang.Math.fma(this.x, this.z, this.y * this.w);
        double _t13 = 2.0 * java.lang.Math.fma(this.y, this.w, -(this.x * this.z));
        double _t14 = java.lang.Math.fma(-2.0, java.lang.Math.fma(this.y, this.y, this.z * this.z), 1.0);
        double _t15 = java.lang.Math.fma(-2.0, java.lang.Math.fma(this.x, this.x, this.y * this.y), 1.0);
        double _t17 = java.lang.Math.fma(_t14, _t14, _t13 * _t13);
        if (_t17 <= epsilon * java.lang.Math.fma(_t11, _t11, _t17)) {
            return new Double3(0.0, Math.atan2(_t12, _t15), Math.atan2(_t11, java.lang.Math.sqrt(_t17)));
        } else {
            return new Double3(Math.atan2(java.lang.Math.fma(_t14, 2.0 * java.lang.Math.fma(this.x, this.w, this.y * this.z), 2.0 * java.lang.Math.fma(this.x, this.y, -_t2) * _t13), java.lang.Math.fma(_t15, _t14, _t12 * _t13)), Math.atan2(_t13, _t14), Math.atan2(_t11, java.lang.Math.sqrt(_t17)));
        }
    }

    /** {@code getEulerAnglesYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesYZX_mulAdd(double epsilon) {
        double _t2 = this.z * this.w;
        double _t11 = 2.0 * (this.x * this.y + _t2);
        double _t12 = 2.0 * (this.x * this.z + this.y * this.w);
        double _t13 = 2.0 * (this.y * this.w - this.x * this.z);
        double _t14 = 1.0 - 2.0 * (this.y * this.y + this.z * this.z);
        double _t15 = 1.0 - 2.0 * (this.x * this.x + this.y * this.y);
        double _t17 = _t14 * _t14 + _t13 * _t13;
        if (_t17 <= epsilon * (_t11 * _t11 + _t17)) {
            return new Double3(0.0, Math.atan2(_t12, _t15), Math.atan2(_t11, java.lang.Math.sqrt(_t17)));
        } else {
            return new Double3(Math.atan2(_t14 * (2.0 * (this.x * this.w + this.y * this.z)) + 2.0 * (this.x * this.y - _t2) * _t13, _t15 * _t14 + _t12 * _t13), Math.atan2(_t13, _t14), Math.atan2(_t11, java.lang.Math.sqrt(_t17)));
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
     * {@code double} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Double3 getEulerAnglesZXY() {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesZXY_mulAdd();
        double _t1 = this.z * this.z;
        double _t10 = 2.0 * java.lang.Math.fma(this.x, this.w, this.y * this.z);
        double _t11 = 2.0 * java.lang.Math.fma(this.x, this.y, this.z * this.w);
        double _t12 = 2.0 * java.lang.Math.fma(this.z, this.w, -(this.x * this.y));
        double _t13 = java.lang.Math.fma(-2.0, java.lang.Math.fma(this.x, this.x, _t1), 1.0);
        double _t14 = java.lang.Math.fma(-2.0, java.lang.Math.fma(this.y, this.y, _t1), 1.0);
        double _t16 = java.lang.Math.fma(_t13, _t13, _t12 * _t12);
        if (_t16 <= java.lang.Math.fma(_t10, _t10, _t16) * 7.888609052210118E-31) {
            return new Double3(Math.atan2(_t10, java.lang.Math.sqrt(_t16)), 0.0, Math.atan2(_t11, _t14));
        } else {
            return new Double3(Math.atan2(_t10, java.lang.Math.sqrt(_t16)), Math.atan2(java.lang.Math.fma(_t13, 2.0 * java.lang.Math.fma(this.x, this.z, this.y * this.w), 2.0 * java.lang.Math.fma(this.y, this.z, -(this.x * this.w)) * _t12), java.lang.Math.fma(_t13, _t14, _t11 * _t12)), Math.atan2(_t12, _t13));
        }
    }

    /** {@code getEulerAnglesZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesZXY_mulAdd() {
        double _t1 = this.z * this.z;
        double _t10 = 2.0 * (this.x * this.w + this.y * this.z);
        double _t11 = 2.0 * (this.x * this.y + this.z * this.w);
        double _t12 = 2.0 * (this.z * this.w - this.x * this.y);
        double _t13 = 1.0 - 2.0 * (this.x * this.x + _t1);
        double _t14 = 1.0 - 2.0 * (this.y * this.y + _t1);
        double _t16 = _t13 * _t13 + _t12 * _t12;
        if (_t16 <= (_t10 * _t10 + _t16) * 7.888609052210118E-31) {
            return new Double3(Math.atan2(_t10, java.lang.Math.sqrt(_t16)), 0.0, Math.atan2(_t11, _t14));
        } else {
            return new Double3(Math.atan2(_t10, java.lang.Math.sqrt(_t16)), Math.atan2(_t13 * (2.0 * (this.x * this.z + this.y * this.w)) + 2.0 * (this.y * this.z - this.x * this.w) * _t12, _t13 * _t14 + _t11 * _t12), Math.atan2(_t12, _t13));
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
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Double3 getEulerAnglesZXY(double epsilon) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesZXY_mulAdd(epsilon);
        double _t1 = this.z * this.z;
        double _t10 = 2.0 * java.lang.Math.fma(this.x, this.w, this.y * this.z);
        double _t11 = 2.0 * java.lang.Math.fma(this.x, this.y, this.z * this.w);
        double _t12 = 2.0 * java.lang.Math.fma(this.z, this.w, -(this.x * this.y));
        double _t13 = java.lang.Math.fma(-2.0, java.lang.Math.fma(this.x, this.x, _t1), 1.0);
        double _t14 = java.lang.Math.fma(-2.0, java.lang.Math.fma(this.y, this.y, _t1), 1.0);
        double _t16 = java.lang.Math.fma(_t13, _t13, _t12 * _t12);
        if (_t16 <= epsilon * java.lang.Math.fma(_t10, _t10, _t16)) {
            return new Double3(Math.atan2(_t10, java.lang.Math.sqrt(_t16)), 0.0, Math.atan2(_t11, _t14));
        } else {
            return new Double3(Math.atan2(_t10, java.lang.Math.sqrt(_t16)), Math.atan2(java.lang.Math.fma(_t13, 2.0 * java.lang.Math.fma(this.x, this.z, this.y * this.w), 2.0 * java.lang.Math.fma(this.y, this.z, -(this.x * this.w)) * _t12), java.lang.Math.fma(_t13, _t14, _t11 * _t12)), Math.atan2(_t12, _t13));
        }
    }

    /** {@code getEulerAnglesZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesZXY_mulAdd(double epsilon) {
        double _t1 = this.z * this.z;
        double _t10 = 2.0 * (this.x * this.w + this.y * this.z);
        double _t11 = 2.0 * (this.x * this.y + this.z * this.w);
        double _t12 = 2.0 * (this.z * this.w - this.x * this.y);
        double _t13 = 1.0 - 2.0 * (this.x * this.x + _t1);
        double _t14 = 1.0 - 2.0 * (this.y * this.y + _t1);
        double _t16 = _t13 * _t13 + _t12 * _t12;
        if (_t16 <= epsilon * (_t10 * _t10 + _t16)) {
            return new Double3(Math.atan2(_t10, java.lang.Math.sqrt(_t16)), 0.0, Math.atan2(_t11, _t14));
        } else {
            return new Double3(Math.atan2(_t10, java.lang.Math.sqrt(_t16)), Math.atan2(_t13 * (2.0 * (this.x * this.z + this.y * this.w)) + 2.0 * (this.y * this.z - this.x * this.w) * _t12, _t13 * _t14 + _t11 * _t12), Math.atan2(_t12, _t13));
        }
    }

    /** Private tail of {@code getEulerAnglesZYX}; reached only through it. */
    private Double3 getEulerAnglesZYX_s0_tail_fma(double _t9, double _t13, double _t8, double _t10, double _t11, double _t1) {
        if (_t13 <= java.lang.Math.fma(_t9, _t9, _t13) * 7.888609052210118E-31) {
            return new Double3(0.0, Math.atan2(_t9, java.lang.Math.sqrt(_t13)), Math.atan2(2.0 * java.lang.Math.fma(this.z, this.w, -this.x * this.y), _t11));
        } else {
            return new Double3(Math.atan2(java.lang.Math.fma(_t8, 2.0 * java.lang.Math.fma(this.x, this.z, this.y * this.w), _t10 * -2.0 * java.lang.Math.fma(this.y, this.z, -(this.x * this.w))), java.lang.Math.fma(_t11, _t10, _t8 * -2.0 * java.lang.Math.fma(this.x, this.y, -_t1))), Math.atan2(_t9, java.lang.Math.sqrt(_t13)), Math.atan2(_t8, _t10));
        }
    }

    /** Private tail of {@code getEulerAnglesZYX}; reached only through it. */
    private Double3 getEulerAnglesZYX_s0_tail_mulAdd(double _t9, double _t13, double _t8, double _t10, double _t11, double _t1) {
        if (_t13 <= (_t9 * _t9 + _t13) * 7.888609052210118E-31) {
            return new Double3(0.0, Math.atan2(_t9, java.lang.Math.sqrt(_t13)), Math.atan2(2.0 * (this.z * this.w - this.x * this.y), _t11));
        } else {
            return new Double3(Math.atan2(_t8 * (2.0 * (this.x * this.z + this.y * this.w)) - _t10 * 2.0 * (this.y * this.z - this.x * this.w), _t11 * _t10 - _t8 * 2.0 * (this.x * this.y - _t1)), Math.atan2(_t9, java.lang.Math.sqrt(_t13)), Math.atan2(_t8, _t10));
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
     * {@code double} resolution over its whole range, down to 0. The last angle is read off the
     * rotation the first one leaves, so the three rebuild the rotation to within rounding even next
     * to the gimbal lock.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Double3 getEulerAnglesZYX() {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = this.z * this.z;
            double _t1 = this.z * this.w;
            double _t8 = 2.0 * java.lang.Math.fma(this.x, this.y, _t1);
            double _t10 = java.lang.Math.fma(-2.0, java.lang.Math.fma(this.y, this.y, _t0), 1.0);
            return getEulerAnglesZYX_s0_tail_fma(2.0 * java.lang.Math.fma(this.y, this.w, -this.x * this.z), java.lang.Math.fma(_t10, _t10, _t8 * _t8), _t8, _t10, java.lang.Math.fma(-2.0, java.lang.Math.fma(this.x, this.x, _t0), 1.0), _t1);
        } else {
            double _t0 = this.z * this.z;
            double _t1 = this.z * this.w;
            double _t8 = 2.0 * (this.x * this.y + _t1);
            double _t10 = 1.0 - 2.0 * (this.y * this.y + _t0);
            return getEulerAnglesZYX_s0_tail_mulAdd(2.0 * (this.y * this.w - this.x * this.z), _t10 * _t10 + _t8 * _t8, _t8, _t10, 1.0 - 2.0 * (this.x * this.x + _t0), _t1);
        }
    }

    /** Private tail of {@code getEulerAnglesZYX}; reached only through it. */
    private Double3 getEulerAnglesZYX_s57caca1b_tail_fma(double epsilon, double _t9, double _t13, double _t8, double _t10, double _t11, double _t1) {
        if (_t13 <= epsilon * java.lang.Math.fma(_t9, _t9, _t13)) {
            return new Double3(0.0, Math.atan2(_t9, java.lang.Math.sqrt(_t13)), Math.atan2(2.0 * java.lang.Math.fma(this.z, this.w, -this.x * this.y), _t11));
        } else {
            return new Double3(Math.atan2(java.lang.Math.fma(_t8, 2.0 * java.lang.Math.fma(this.x, this.z, this.y * this.w), _t10 * -2.0 * java.lang.Math.fma(this.y, this.z, -(this.x * this.w))), java.lang.Math.fma(_t11, _t10, _t8 * -2.0 * java.lang.Math.fma(this.x, this.y, -_t1))), Math.atan2(_t9, java.lang.Math.sqrt(_t13)), Math.atan2(_t8, _t10));
        }
    }

    /** Private tail of {@code getEulerAnglesZYX}; reached only through it. */
    private Double3 getEulerAnglesZYX_s57caca1b_tail_mulAdd(double epsilon, double _t9, double _t13, double _t8, double _t10, double _t11, double _t1) {
        if (_t13 <= epsilon * (_t9 * _t9 + _t13)) {
            return new Double3(0.0, Math.atan2(_t9, java.lang.Math.sqrt(_t13)), Math.atan2(2.0 * (this.z * this.w - this.x * this.y), _t11));
        } else {
            return new Double3(Math.atan2(_t8 * (2.0 * (this.x * this.z + this.y * this.w)) - _t10 * 2.0 * (this.y * this.z - this.x * this.w), _t11 * _t10 - _t8 * 2.0 * (this.x * this.y - _t1)), Math.atan2(_t9, java.lang.Math.sqrt(_t13)), Math.atan2(_t8, _t10));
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
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Double3 getEulerAnglesZYX(double epsilon) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = this.z * this.z;
            double _t1 = this.z * this.w;
            double _t8 = 2.0 * java.lang.Math.fma(this.x, this.y, _t1);
            double _t10 = java.lang.Math.fma(-2.0, java.lang.Math.fma(this.y, this.y, _t0), 1.0);
            return getEulerAnglesZYX_s57caca1b_tail_fma(epsilon, 2.0 * java.lang.Math.fma(this.y, this.w, -this.x * this.z), java.lang.Math.fma(_t10, _t10, _t8 * _t8), _t8, _t10, java.lang.Math.fma(-2.0, java.lang.Math.fma(this.x, this.x, _t0), 1.0), _t1);
        } else {
            double _t0 = this.z * this.z;
            double _t1 = this.z * this.w;
            double _t8 = 2.0 * (this.x * this.y + _t1);
            double _t10 = 1.0 - 2.0 * (this.y * this.y + _t0);
            return getEulerAnglesZYX_s57caca1b_tail_mulAdd(epsilon, 2.0 * (this.y * this.w - this.x * this.z), _t10 * _t10 + _t8 * _t8, _t8, _t10, 1.0 - 2.0 * (this.x * this.x + _t0), _t1);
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
    public DoubleQuat integrate(Double3 angularVel, double dt) {
        double angularVelX = angularVel.x();
        double angularVelY = angularVel.y();
        double angularVelZ = angularVel.z();
        if (!org.joml2.internal.FmaSwitch.ON) return integrate_mulAdd(angularVelX, angularVelY, angularVelZ, dt);
        double _t0 = 0.5 * dt;
        double _t1 = angularVelZ * _t0;
        double _t2 = angularVelX * _t0;
        double _t3 = angularVelY * _t0;
        double _t6 = java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, _t3 * _t3));
        double _t7 = java.lang.Math.sqrt(_t6);
        double _t9 = Math.cosWithSin(_t7);
        double _t11 = Math.sinWithCos(_t7) / _t7;
        double _t15, _t16, _t17;
        if (_t6 > 0.0) {
            _t15 = _t2 * _t11;
            _t16 = _t3 * _t11;
            _t17 = _t1 * _t11;
        } else {
            _t15 = 0.0;
            _t16 = 0.0;
            _t17 = 0.0;
        }
        return new DoubleQuat(java.lang.Math.fma(this.x, _t9, this.w * _t15) + java.lang.Math.fma(this.z, _t16, -(this.y * _t17)), java.lang.Math.fma(this.x, _t17, this.w * _t16) + java.lang.Math.fma(this.y, _t9, -(this.z * _t15)), java.lang.Math.fma(this.y, _t15, this.z * _t9) + java.lang.Math.fma(this.w, _t17, -this.x * _t16), java.lang.Math.fma(this.w, _t9, -this.x * _t15) - java.lang.Math.fma(this.y, _t16, this.z * _t17));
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
    public DoubleQuat integrate(double angularVelX, double angularVelY, double angularVelZ, double dt) {
        if (!org.joml2.internal.FmaSwitch.ON) return integrate_mulAdd(angularVelX, angularVelY, angularVelZ, dt);
        double _t0 = 0.5 * dt;
        double _t1 = angularVelZ * _t0;
        double _t2 = angularVelX * _t0;
        double _t3 = angularVelY * _t0;
        double _t6 = java.lang.Math.fma(_t1, _t1, java.lang.Math.fma(_t2, _t2, _t3 * _t3));
        double _t7 = java.lang.Math.sqrt(_t6);
        double _t9 = Math.cosWithSin(_t7);
        double _t11 = Math.sinWithCos(_t7) / _t7;
        double _t15, _t16, _t17;
        if (_t6 > 0.0) {
            _t15 = _t2 * _t11;
            _t16 = _t3 * _t11;
            _t17 = _t1 * _t11;
        } else {
            _t15 = 0.0;
            _t16 = 0.0;
            _t17 = 0.0;
        }
        return new DoubleQuat(java.lang.Math.fma(this.x, _t9, this.w * _t15) + java.lang.Math.fma(this.z, _t16, -(this.y * _t17)), java.lang.Math.fma(this.x, _t17, this.w * _t16) + java.lang.Math.fma(this.y, _t9, -(this.z * _t15)), java.lang.Math.fma(this.y, _t15, this.z * _t9) + java.lang.Math.fma(this.w, _t17, -this.x * _t16), java.lang.Math.fma(this.w, _t9, -this.x * _t15) - java.lang.Math.fma(this.y, _t16, this.z * _t17));
    }

    /** {@code integrate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat integrate_mulAdd(double angularVelX, double angularVelY, double angularVelZ, double dt) {
        double _t0 = 0.5 * dt;
        double _t1 = angularVelZ * _t0;
        double _t2 = angularVelX * _t0;
        double _t3 = angularVelY * _t0;
        double _t6 = _t1 * _t1 + (_t2 * _t2 + _t3 * _t3);
        double _t7 = java.lang.Math.sqrt(_t6);
        double _t9 = Math.cosWithSin(_t7);
        double _t11 = Math.sinWithCos(_t7) / _t7;
        double _t15, _t16, _t17;
        if (_t6 > 0.0) {
            _t15 = _t2 * _t11;
            _t16 = _t3 * _t11;
            _t17 = _t1 * _t11;
        } else {
            _t15 = 0.0;
            _t16 = 0.0;
            _t17 = 0.0;
        }
        return new DoubleQuat(this.x * _t9 + this.w * _t15 + (this.z * _t16 - this.y * _t17), this.x * _t17 + this.w * _t16 + (this.y * _t9 - this.z * _t15), this.y * _t15 + this.z * _t9 + (this.w * _t17 - this.x * _t16), this.w * _t9 - this.x * _t15 - (this.y * _t16 + this.z * _t17));
    }

    /**
     * Obtain the direction of {@code -X} before the transformation represented by this quaternion
     * is applied.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the resulting vector
     */
    public Double3 invNegativeX() {
        if (!org.joml2.internal.FmaSwitch.ON) return invNegativeX_mulAdd();
        double _t9 = 2.0 * java.lang.Math.fma(this.x, this.z, this.y * this.w);
        double _t10 = 2.0 * java.lang.Math.fma(this.x, this.y, -(this.z * this.w));
        double _t12 = java.lang.Math.fma(-this.z, this.z, java.lang.Math.fma(-this.y, this.y, java.lang.Math.fma(this.x, this.x, this.w * this.w)));
        double _t15 = java.lang.Math.fma(_t9, _t9, java.lang.Math.fma(_t12, _t12, _t10 * _t10));
        double _t16 = 1.0 / java.lang.Math.sqrt(_t15);
        if (_t15 != 0.0) {
            return new Double3(-(_t12 * _t16), -(_t10 * _t16), -(_t9 * _t16));
        } else {
            return Double3.ZERO;
        }
    }

    /** {@code invNegativeX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 invNegativeX_mulAdd() {
        double _t9 = 2.0 * (this.x * this.z + this.y * this.w);
        double _t10 = 2.0 * (this.x * this.y - this.z * this.w);
        double _t12 = this.x * this.x + this.w * this.w - this.y * this.y - this.z * this.z;
        double _t15 = _t9 * _t9 + (_t12 * _t12 + _t10 * _t10);
        double _t16 = 1.0 / java.lang.Math.sqrt(_t15);
        if (_t15 != 0.0) {
            return new Double3(-(_t12 * _t16), -(_t10 * _t16), -(_t9 * _t16));
        } else {
            return Double3.ZERO;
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
    public Double3 invNegativeY() {
        if (!org.joml2.internal.FmaSwitch.ON) return invNegativeY_mulAdd();
        double _t9 = 2.0 * java.lang.Math.fma(this.x, this.y, this.z * this.w);
        double _t10 = 2.0 * java.lang.Math.fma(this.y, this.z, -this.x * this.w);
        double _t12 = java.lang.Math.fma(-this.z, this.z, java.lang.Math.fma(this.y, this.y, java.lang.Math.fma(this.w, this.w, -this.x * this.x)));
        double _t15 = java.lang.Math.fma(_t10, _t10, java.lang.Math.fma(_t12, _t12, _t9 * _t9));
        double _t16 = 1.0 / java.lang.Math.sqrt(_t15);
        if (_t15 != 0.0) {
            return new Double3(-(_t9 * _t16), -(_t12 * _t16), -(_t10 * _t16));
        } else {
            return Double3.ZERO;
        }
    }

    /** {@code invNegativeY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 invNegativeY_mulAdd() {
        double _t9 = 2.0 * (this.x * this.y + this.z * this.w);
        double _t10 = 2.0 * (this.y * this.z - this.x * this.w);
        double _t12 = this.y * this.y + (this.w * this.w - this.x * this.x) - this.z * this.z;
        double _t15 = _t10 * _t10 + (_t12 * _t12 + _t9 * _t9);
        double _t16 = 1.0 / java.lang.Math.sqrt(_t15);
        if (_t15 != 0.0) {
            return new Double3(-(_t9 * _t16), -(_t12 * _t16), -(_t10 * _t16));
        } else {
            return Double3.ZERO;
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
    public Double3 invNegativeZ() {
        if (!org.joml2.internal.FmaSwitch.ON) return invNegativeZ_mulAdd();
        double _t9 = 2.0 * java.lang.Math.fma(this.x, this.w, this.y * this.z);
        double _t10 = 2.0 * java.lang.Math.fma(this.x, this.z, -(this.y * this.w));
        double _t12 = java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(-this.y, this.y, java.lang.Math.fma(this.w, this.w, -this.x * this.x)));
        double _t15 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        double _t16 = 1.0 / java.lang.Math.sqrt(_t15);
        if (_t15 != 0.0) {
            return new Double3(-(_t10 * _t16), -(_t9 * _t16), -(_t12 * _t16));
        } else {
            return Double3.ZERO;
        }
    }

    /** {@code invNegativeZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 invNegativeZ_mulAdd() {
        double _t9 = 2.0 * (this.x * this.w + this.y * this.z);
        double _t10 = 2.0 * (this.x * this.z - this.y * this.w);
        double _t12 = this.z * this.z + (this.w * this.w - this.x * this.x - this.y * this.y);
        double _t15 = _t12 * _t12 + (_t9 * _t9 + _t10 * _t10);
        double _t16 = 1.0 / java.lang.Math.sqrt(_t15);
        if (_t15 != 0.0) {
            return new Double3(-(_t10 * _t16), -(_t9 * _t16), -(_t12 * _t16));
        } else {
            return Double3.ZERO;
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
    public Double3 invNormalizedNegativeX() {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new Double3(java.lang.Math.fma(2.0, java.lang.Math.fma(this.y, this.y, this.z * this.z), -1.0), -2.0 * java.lang.Math.fma(this.x, this.y, -(this.z * this.w)), -2.0 * java.lang.Math.fma(this.x, this.z, this.y * this.w));
        } else {
            return new Double3(2.0 * (this.y * this.y + this.z * this.z) - 1.0, -2.0 * (this.x * this.y - this.z * this.w), -2.0 * (this.x * this.z + this.y * this.w));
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
    public Double3 invNormalizedNegativeY() {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new Double3(-2.0 * java.lang.Math.fma(this.x, this.y, this.z * this.w), java.lang.Math.fma(2.0, java.lang.Math.fma(this.x, this.x, this.z * this.z), -1.0), -2.0 * java.lang.Math.fma(this.y, this.z, -(this.x * this.w)));
        } else {
            return new Double3(-2.0 * (this.x * this.y + this.z * this.w), 2.0 * (this.x * this.x + this.z * this.z) - 1.0, -2.0 * (this.y * this.z - this.x * this.w));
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
    public Double3 invNormalizedNegativeZ() {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new Double3(-2.0 * java.lang.Math.fma(this.x, this.z, -(this.y * this.w)), -2.0 * java.lang.Math.fma(this.x, this.w, this.y * this.z), java.lang.Math.fma(2.0, java.lang.Math.fma(this.x, this.x, this.y * this.y), -1.0));
        } else {
            return new Double3(-2.0 * (this.x * this.z - this.y * this.w), -2.0 * (this.x * this.w + this.y * this.z), 2.0 * (this.x * this.x + this.y * this.y) - 1.0);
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
    public Double3 invNormalizedPositiveX() {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new Double3(java.lang.Math.fma(-2.0, java.lang.Math.fma(this.y, this.y, this.z * this.z), 1.0), 2.0 * java.lang.Math.fma(this.x, this.y, -(this.z * this.w)), 2.0 * java.lang.Math.fma(this.x, this.z, this.y * this.w));
        } else {
            return new Double3(1.0 - 2.0 * (this.y * this.y + this.z * this.z), 2.0 * (this.x * this.y - this.z * this.w), 2.0 * (this.x * this.z + this.y * this.w));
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
    public Double3 invNormalizedPositiveY() {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new Double3(2.0 * java.lang.Math.fma(this.x, this.y, this.z * this.w), java.lang.Math.fma(-2.0, java.lang.Math.fma(this.x, this.x, this.z * this.z), 1.0), 2.0 * java.lang.Math.fma(this.y, this.z, -(this.x * this.w)));
        } else {
            return new Double3(2.0 * (this.x * this.y + this.z * this.w), 1.0 - 2.0 * (this.x * this.x + this.z * this.z), 2.0 * (this.y * this.z - this.x * this.w));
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
    public Double3 invNormalizedPositiveZ() {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new Double3(2.0 * java.lang.Math.fma(this.x, this.z, -(this.y * this.w)), 2.0 * java.lang.Math.fma(this.x, this.w, this.y * this.z), java.lang.Math.fma(-2.0, java.lang.Math.fma(this.x, this.x, this.y * this.y), 1.0));
        } else {
            return new Double3(2.0 * (this.x * this.z - this.y * this.w), 2.0 * (this.x * this.w + this.y * this.z), 1.0 - 2.0 * (this.x * this.x + this.y * this.y));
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
    public Double3 invPositiveX() {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t9 = 2.0 * java.lang.Math.fma(this.x, this.z, this.y * this.w);
            double _t10 = 2.0 * java.lang.Math.fma(this.x, this.y, -(this.z * this.w));
            double _t12 = java.lang.Math.fma(-this.z, this.z, java.lang.Math.fma(-this.y, this.y, java.lang.Math.fma(this.x, this.x, this.w * this.w)));
            double _t15 = java.lang.Math.fma(_t9, _t9, java.lang.Math.fma(_t12, _t12, _t10 * _t10));
            double _t16 = 1.0 / java.lang.Math.sqrt(_t15);
            if (_t15 != 0.0) {
                return new Double3(_t12 * _t16, _t10 * _t16, _t9 * _t16);
            } else {
                return Double3.ZERO;
            }
        } else {
            double _t9 = 2.0 * (this.x * this.z + this.y * this.w);
            double _t10 = 2.0 * (this.x * this.y - this.z * this.w);
            double _t12 = this.x * this.x + this.w * this.w - this.y * this.y - this.z * this.z;
            double _t15 = _t9 * _t9 + (_t12 * _t12 + _t10 * _t10);
            double _t16 = 1.0 / java.lang.Math.sqrt(_t15);
            if (_t15 != 0.0) {
                return new Double3(_t12 * _t16, _t10 * _t16, _t9 * _t16);
            } else {
                return Double3.ZERO;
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
    public Double3 invPositiveY() {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t9 = 2.0 * java.lang.Math.fma(this.x, this.y, this.z * this.w);
            double _t10 = 2.0 * java.lang.Math.fma(this.y, this.z, -this.x * this.w);
            double _t12 = java.lang.Math.fma(-this.z, this.z, java.lang.Math.fma(this.y, this.y, java.lang.Math.fma(this.w, this.w, -this.x * this.x)));
            double _t15 = java.lang.Math.fma(_t10, _t10, java.lang.Math.fma(_t12, _t12, _t9 * _t9));
            double _t16 = 1.0 / java.lang.Math.sqrt(_t15);
            if (_t15 != 0.0) {
                return new Double3(_t9 * _t16, _t12 * _t16, _t10 * _t16);
            } else {
                return Double3.ZERO;
            }
        } else {
            double _t9 = 2.0 * (this.x * this.y + this.z * this.w);
            double _t10 = 2.0 * (this.y * this.z - this.x * this.w);
            double _t12 = this.y * this.y + (this.w * this.w - this.x * this.x) - this.z * this.z;
            double _t15 = _t10 * _t10 + (_t12 * _t12 + _t9 * _t9);
            double _t16 = 1.0 / java.lang.Math.sqrt(_t15);
            if (_t15 != 0.0) {
                return new Double3(_t9 * _t16, _t12 * _t16, _t10 * _t16);
            } else {
                return Double3.ZERO;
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
    public Double3 invPositiveZ() {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t9 = 2.0 * java.lang.Math.fma(this.x, this.w, this.y * this.z);
            double _t10 = 2.0 * java.lang.Math.fma(this.x, this.z, -(this.y * this.w));
            double _t12 = java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(-this.y, this.y, java.lang.Math.fma(this.w, this.w, -this.x * this.x)));
            double _t15 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
            double _t16 = 1.0 / java.lang.Math.sqrt(_t15);
            if (_t15 != 0.0) {
                return new Double3(_t10 * _t16, _t9 * _t16, _t12 * _t16);
            } else {
                return Double3.ZERO;
            }
        } else {
            double _t9 = 2.0 * (this.x * this.w + this.y * this.z);
            double _t10 = 2.0 * (this.x * this.z - this.y * this.w);
            double _t12 = this.z * this.z + (this.w * this.w - this.x * this.x - this.y * this.y);
            double _t15 = _t12 * _t12 + (_t9 * _t9 + _t10 * _t10);
            double _t16 = 1.0 / java.lang.Math.sqrt(_t15);
            if (_t15 != 0.0) {
                return new Double3(_t10 * _t16, _t9 * _t16, _t12 * _t16);
            } else {
                return Double3.ZERO;
            }
        }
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
     * Compute the natural logarithm of this quaternion.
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
     * @return the resulting quaternion
     */
    public DoubleQuat log() {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t2 = java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y));
            double _t6 = Math.atan2(java.lang.Math.sqrt(_t2), this.w) * (1.0 / java.lang.Math.sqrt(_t2));
            if (_t2 > 0.0) {
                return new DoubleQuat(this.x * _t6, this.y * _t6, this.z * _t6, Math.log(java.lang.Math.sqrt(java.lang.Math.fma(this.w, this.w, _t2))));
            } else {
                return new DoubleQuat(0.0, 0.0, 0.0, Math.log(java.lang.Math.sqrt(java.lang.Math.fma(this.w, this.w, _t2))));
            }
        } else {
            double _t2 = this.z * this.z + (this.x * this.x + this.y * this.y);
            double _t6 = Math.atan2(java.lang.Math.sqrt(_t2), this.w) * (1.0 / java.lang.Math.sqrt(_t2));
            if (_t2 > 0.0) {
                return new DoubleQuat(this.x * _t6, this.y * _t6, this.z * _t6, Math.log(java.lang.Math.sqrt(this.w * this.w + _t2)));
            } else {
                return new DoubleQuat(0.0, 0.0, 0.0, Math.log(java.lang.Math.sqrt(this.w * this.w + _t2)));
            }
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
    public Double3 negativeX() {
        if (!org.joml2.internal.FmaSwitch.ON) return negativeX_mulAdd();
        double _t9 = 2.0 * java.lang.Math.fma(this.x, this.y, this.z * this.w);
        double _t10 = 2.0 * java.lang.Math.fma(this.x, this.z, -this.y * this.w);
        double _t12 = java.lang.Math.fma(-this.z, this.z, java.lang.Math.fma(-this.y, this.y, java.lang.Math.fma(this.x, this.x, this.w * this.w)));
        double _t15 = java.lang.Math.fma(_t10, _t10, java.lang.Math.fma(_t12, _t12, _t9 * _t9));
        double _t16 = 1.0 / java.lang.Math.sqrt(_t15);
        if (_t15 != 0.0) {
            return new Double3(-(_t12 * _t16), -(_t9 * _t16), -(_t10 * _t16));
        } else {
            return Double3.ZERO;
        }
    }

    /** {@code negativeX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 negativeX_mulAdd() {
        double _t9 = 2.0 * (this.x * this.y + this.z * this.w);
        double _t10 = 2.0 * (this.x * this.z - this.y * this.w);
        double _t12 = this.x * this.x + this.w * this.w - this.y * this.y - this.z * this.z;
        double _t15 = _t10 * _t10 + (_t12 * _t12 + _t9 * _t9);
        double _t16 = 1.0 / java.lang.Math.sqrt(_t15);
        if (_t15 != 0.0) {
            return new Double3(-(_t12 * _t16), -(_t9 * _t16), -(_t10 * _t16));
        } else {
            return Double3.ZERO;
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
    public Double3 negativeY() {
        if (!org.joml2.internal.FmaSwitch.ON) return negativeY_mulAdd();
        double _t9 = 2.0 * java.lang.Math.fma(this.x, this.w, this.y * this.z);
        double _t10 = 2.0 * java.lang.Math.fma(this.x, this.y, -(this.z * this.w));
        double _t12 = java.lang.Math.fma(-this.z, this.z, java.lang.Math.fma(this.y, this.y, java.lang.Math.fma(this.w, this.w, -this.x * this.x)));
        double _t15 = java.lang.Math.fma(_t9, _t9, java.lang.Math.fma(_t12, _t12, _t10 * _t10));
        double _t16 = 1.0 / java.lang.Math.sqrt(_t15);
        if (_t15 != 0.0) {
            return new Double3(-(_t10 * _t16), -(_t12 * _t16), -(_t9 * _t16));
        } else {
            return Double3.ZERO;
        }
    }

    /** {@code negativeY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 negativeY_mulAdd() {
        double _t9 = 2.0 * (this.x * this.w + this.y * this.z);
        double _t10 = 2.0 * (this.x * this.y - this.z * this.w);
        double _t12 = this.y * this.y + (this.w * this.w - this.x * this.x) - this.z * this.z;
        double _t15 = _t9 * _t9 + (_t12 * _t12 + _t10 * _t10);
        double _t16 = 1.0 / java.lang.Math.sqrt(_t15);
        if (_t15 != 0.0) {
            return new Double3(-(_t10 * _t16), -(_t12 * _t16), -(_t9 * _t16));
        } else {
            return Double3.ZERO;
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
    public Double3 negativeZ() {
        if (!org.joml2.internal.FmaSwitch.ON) return negativeZ_mulAdd();
        double _t9 = 2.0 * java.lang.Math.fma(this.x, this.z, this.y * this.w);
        double _t10 = 2.0 * java.lang.Math.fma(this.y, this.z, -this.x * this.w);
        double _t12 = java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(-this.y, this.y, java.lang.Math.fma(this.w, this.w, -this.x * this.x)));
        double _t15 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        double _t16 = 1.0 / java.lang.Math.sqrt(_t15);
        if (_t15 != 0.0) {
            return new Double3(-(_t9 * _t16), -(_t10 * _t16), -(_t12 * _t16));
        } else {
            return Double3.ZERO;
        }
    }

    /** {@code negativeZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 negativeZ_mulAdd() {
        double _t9 = 2.0 * (this.x * this.z + this.y * this.w);
        double _t10 = 2.0 * (this.y * this.z - this.x * this.w);
        double _t12 = this.z * this.z + (this.w * this.w - this.x * this.x - this.y * this.y);
        double _t15 = _t12 * _t12 + (_t9 * _t9 + _t10 * _t10);
        double _t16 = 1.0 / java.lang.Math.sqrt(_t15);
        if (_t15 != 0.0) {
            return new Double3(-(_t9 * _t16), -(_t10 * _t16), -(_t12 * _t16));
        } else {
            return Double3.ZERO;
        }
    }

    /**
     * Normalize this quaternion to unit length.
     * <p>
     * Valid input: nonzero magnitudes must lie between {@code 1.5e-154} and {@code 3.8e153}.
     *
     * @return the resulting quaternion
     */
    public DoubleQuat normalize() {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t3 = java.lang.Math.fma(this.w, this.w, java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y)));
            double _t4 = 1.0 / java.lang.Math.sqrt(_t3);
            if (_t3 != 0.0) {
                return new DoubleQuat(this.x * _t4, this.y * _t4, this.z * _t4, this.w * _t4);
            } else {
                return DoubleQuat.ZERO;
            }
        } else {
            double _t3 = this.w * this.w + (this.z * this.z + (this.x * this.x + this.y * this.y));
            double _t4 = 1.0 / java.lang.Math.sqrt(_t3);
            if (_t3 != 0.0) {
                return new DoubleQuat(this.x * _t4, this.y * _t4, this.z * _t4, this.w * _t4);
            } else {
                return DoubleQuat.ZERO;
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
    public Double3 normalizedNegativeX() {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new Double3(java.lang.Math.fma(2.0, java.lang.Math.fma(this.y, this.y, this.z * this.z), -1.0), -2.0 * java.lang.Math.fma(this.x, this.y, this.z * this.w), -2.0 * java.lang.Math.fma(this.x, this.z, -(this.y * this.w)));
        } else {
            return new Double3(2.0 * (this.y * this.y + this.z * this.z) - 1.0, -2.0 * (this.x * this.y + this.z * this.w), -2.0 * (this.x * this.z - this.y * this.w));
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
    public Double3 normalizedNegativeY() {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new Double3(-2.0 * java.lang.Math.fma(this.x, this.y, -(this.z * this.w)), java.lang.Math.fma(2.0, java.lang.Math.fma(this.x, this.x, this.z * this.z), -1.0), -2.0 * java.lang.Math.fma(this.x, this.w, this.y * this.z));
        } else {
            return new Double3(-2.0 * (this.x * this.y - this.z * this.w), 2.0 * (this.x * this.x + this.z * this.z) - 1.0, -2.0 * (this.x * this.w + this.y * this.z));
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
    public Double3 normalizedNegativeZ() {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new Double3(-2.0 * java.lang.Math.fma(this.x, this.z, this.y * this.w), -2.0 * java.lang.Math.fma(this.y, this.z, -(this.x * this.w)), java.lang.Math.fma(2.0, java.lang.Math.fma(this.x, this.x, this.y * this.y), -1.0));
        } else {
            return new Double3(-2.0 * (this.x * this.z + this.y * this.w), -2.0 * (this.y * this.z - this.x * this.w), 2.0 * (this.x * this.x + this.y * this.y) - 1.0);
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
    public Double3 normalizedPositiveX() {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new Double3(java.lang.Math.fma(-2.0, java.lang.Math.fma(this.y, this.y, this.z * this.z), 1.0), 2.0 * java.lang.Math.fma(this.x, this.y, this.z * this.w), 2.0 * java.lang.Math.fma(this.x, this.z, -(this.y * this.w)));
        } else {
            return new Double3(1.0 - 2.0 * (this.y * this.y + this.z * this.z), 2.0 * (this.x * this.y + this.z * this.w), 2.0 * (this.x * this.z - this.y * this.w));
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
    public Double3 normalizedPositiveY() {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new Double3(2.0 * java.lang.Math.fma(this.x, this.y, -(this.z * this.w)), java.lang.Math.fma(-2.0, java.lang.Math.fma(this.x, this.x, this.z * this.z), 1.0), 2.0 * java.lang.Math.fma(this.x, this.w, this.y * this.z));
        } else {
            return new Double3(2.0 * (this.x * this.y - this.z * this.w), 1.0 - 2.0 * (this.x * this.x + this.z * this.z), 2.0 * (this.x * this.w + this.y * this.z));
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
    public Double3 normalizedPositiveZ() {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new Double3(2.0 * java.lang.Math.fma(this.x, this.z, this.y * this.w), 2.0 * java.lang.Math.fma(this.y, this.z, -(this.x * this.w)), java.lang.Math.fma(-2.0, java.lang.Math.fma(this.x, this.x, this.y * this.y), 1.0));
        } else {
            return new Double3(2.0 * (this.x * this.z + this.y * this.w), 2.0 * (this.y * this.z - this.x * this.w), 1.0 - 2.0 * (this.x * this.x + this.y * this.y));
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
    public Double3 positiveX() {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t9 = 2.0 * java.lang.Math.fma(this.x, this.y, this.z * this.w);
            double _t10 = 2.0 * java.lang.Math.fma(this.x, this.z, -this.y * this.w);
            double _t12 = java.lang.Math.fma(-this.z, this.z, java.lang.Math.fma(-this.y, this.y, java.lang.Math.fma(this.x, this.x, this.w * this.w)));
            double _t15 = java.lang.Math.fma(_t10, _t10, java.lang.Math.fma(_t12, _t12, _t9 * _t9));
            double _t16 = 1.0 / java.lang.Math.sqrt(_t15);
            if (_t15 != 0.0) {
                return new Double3(_t12 * _t16, _t9 * _t16, _t10 * _t16);
            } else {
                return Double3.ZERO;
            }
        } else {
            double _t9 = 2.0 * (this.x * this.y + this.z * this.w);
            double _t10 = 2.0 * (this.x * this.z - this.y * this.w);
            double _t12 = this.x * this.x + this.w * this.w - this.y * this.y - this.z * this.z;
            double _t15 = _t10 * _t10 + (_t12 * _t12 + _t9 * _t9);
            double _t16 = 1.0 / java.lang.Math.sqrt(_t15);
            if (_t15 != 0.0) {
                return new Double3(_t12 * _t16, _t9 * _t16, _t10 * _t16);
            } else {
                return Double3.ZERO;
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
    public Double3 positiveY() {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t9 = 2.0 * java.lang.Math.fma(this.x, this.w, this.y * this.z);
            double _t10 = 2.0 * java.lang.Math.fma(this.x, this.y, -(this.z * this.w));
            double _t12 = java.lang.Math.fma(-this.z, this.z, java.lang.Math.fma(this.y, this.y, java.lang.Math.fma(this.w, this.w, -this.x * this.x)));
            double _t15 = java.lang.Math.fma(_t9, _t9, java.lang.Math.fma(_t12, _t12, _t10 * _t10));
            double _t16 = 1.0 / java.lang.Math.sqrt(_t15);
            if (_t15 != 0.0) {
                return new Double3(_t10 * _t16, _t12 * _t16, _t9 * _t16);
            } else {
                return Double3.ZERO;
            }
        } else {
            double _t9 = 2.0 * (this.x * this.w + this.y * this.z);
            double _t10 = 2.0 * (this.x * this.y - this.z * this.w);
            double _t12 = this.y * this.y + (this.w * this.w - this.x * this.x) - this.z * this.z;
            double _t15 = _t9 * _t9 + (_t12 * _t12 + _t10 * _t10);
            double _t16 = 1.0 / java.lang.Math.sqrt(_t15);
            if (_t15 != 0.0) {
                return new Double3(_t10 * _t16, _t12 * _t16, _t9 * _t16);
            } else {
                return Double3.ZERO;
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
    public Double3 positiveZ() {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t9 = 2.0 * java.lang.Math.fma(this.x, this.z, this.y * this.w);
            double _t10 = 2.0 * java.lang.Math.fma(this.y, this.z, -this.x * this.w);
            double _t12 = java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(-this.y, this.y, java.lang.Math.fma(this.w, this.w, -this.x * this.x)));
            double _t15 = java.lang.Math.fma(_t12, _t12, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
            double _t16 = 1.0 / java.lang.Math.sqrt(_t15);
            if (_t15 != 0.0) {
                return new Double3(_t9 * _t16, _t10 * _t16, _t12 * _t16);
            } else {
                return Double3.ZERO;
            }
        } else {
            double _t9 = 2.0 * (this.x * this.z + this.y * this.w);
            double _t10 = 2.0 * (this.y * this.z - this.x * this.w);
            double _t12 = this.z * this.z + (this.w * this.w - this.x * this.x - this.y * this.y);
            double _t15 = _t12 * _t12 + (_t9 * _t9 + _t10 * _t10);
            double _t16 = 1.0 / java.lang.Math.sqrt(_t15);
            if (_t15 != 0.0) {
                return new Double3(_t9 * _t16, _t10 * _t16, _t12 * _t16);
            } else {
                return Double3.ZERO;
            }
        }
    }

    /**
     * Raise this quaternion to the power of {@code t}, i.e. compute {@code exp(t * log(this))}.
     * <p>
     * The rotation angle is recovered with {@code atan2}, so it keeps full {@code double}
     * resolution down to 0 - small rotations are not truncated.
     * <p>
     * Valid input: {@code t} must lie in {@code [-67108864, 67108864]}.
     *
     * @param t the exponent
     * @return the resulting quaternion
     */
    public DoubleQuat pow(double t) {
        if (!org.joml2.internal.FmaSwitch.ON) return pow_mulAdd(t);
        double _t2 = java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y));
        double _t12 = Math.exp(t == 0.0 ? 0.0 : t * Math.log(java.lang.Math.sqrt(java.lang.Math.fma(this.w, this.w, _t2))));
        if (!(_t12 > -1.0 && _t12 < Double.POSITIVE_INFINITY)) return pow_degenerate_fma(t);
        double _t13 = Math.atan2(java.lang.Math.sqrt(_t2), this.w) * (1.0 / java.lang.Math.sqrt(_t2));
        double _t20, _t21, _t22;
        if (_t2 > 0.0) {
            _t20 = t * this.z * _t13;
            _t21 = t * this.x * _t13;
            _t22 = t * this.y * _t13;
        } else {
            _t20 = t * 0.0;
            _t21 = t * 0.0;
            _t22 = t * 0.0;
        }
        double _t25 = java.lang.Math.fma(_t20, _t20, java.lang.Math.fma(_t21, _t21, _t22 * _t22));
        double _t26 = java.lang.Math.sqrt(_t25);
        double _t31 = _t12 * (Math.sinWithCos(_t26) / _t26);
        if (_t25 > 0.0) {
            return new DoubleQuat(_t21 * _t31, _t22 * _t31, _t20 * _t31, Math.cosWithSin(_t26) * _t12);
        } else {
            return new DoubleQuat(0.0, 0.0, 0.0, Math.cosWithSin(_t26) * _t12);
        }
    }

    /** {@code pow} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat pow_mulAdd(double t) {
        double _t2 = this.z * this.z + (this.x * this.x + this.y * this.y);
        double _t12 = Math.exp(t == 0.0 ? 0.0 : t * Math.log(java.lang.Math.sqrt(this.w * this.w + _t2)));
        if (!(_t12 > -1.0 && _t12 < Double.POSITIVE_INFINITY)) return pow_degenerate_mulAdd(t);
        double _t13 = Math.atan2(java.lang.Math.sqrt(_t2), this.w) * (1.0 / java.lang.Math.sqrt(_t2));
        double _t20, _t21, _t22;
        if (_t2 > 0.0) {
            _t20 = t * this.z * _t13;
            _t21 = t * this.x * _t13;
            _t22 = t * this.y * _t13;
        } else {
            _t20 = t * 0.0;
            _t21 = t * 0.0;
            _t22 = t * 0.0;
        }
        double _t25 = _t20 * _t20 + (_t21 * _t21 + _t22 * _t22);
        double _t26 = java.lang.Math.sqrt(_t25);
        double _t31 = _t12 * (Math.sinWithCos(_t26) / _t26);
        if (_t25 > 0.0) {
            return new DoubleQuat(_t21 * _t31, _t22 * _t31, _t20 * _t31, Math.cosWithSin(_t26) * _t12);
        } else {
            return new DoubleQuat(0.0, 0.0, 0.0, Math.cosWithSin(_t26) * _t12);
        }
    }

    /** Private tail of {@code pow_degenerate}; reached only through it. */
    private DoubleQuat pow_degenerate_s5107cfe5_tail_fma(double _t21, double _t22, double _t23, double _t13) {
        double _t26 = java.lang.Math.fma(_t21, _t21, java.lang.Math.fma(_t22, _t22, _t23 * _t23));
        double _t27 = java.lang.Math.sqrt(_t26);
        double _t31 = Math.sinWithCos(_t27) / _t27;
        if (_t26 > 0.0) {
            return new DoubleQuat(_t13 * (_t13 * (_t22 * _t31)), _t13 * (_t13 * (_t23 * _t31)), _t13 * (_t13 * (_t21 * _t31)), _t13 * (Math.cosWithSin(_t27) * _t13));
        } else {
            return new DoubleQuat(0.0, 0.0, 0.0, _t13 * (Math.cosWithSin(_t27) * _t13));
        }
    }

    /** Private tail of {@code pow_degenerate}; reached only through it. */
    private DoubleQuat pow_degenerate_s5107cfe5_tail_mulAdd(double _t21, double _t22, double _t23, double _t13) {
        double _t26 = _t21 * _t21 + (_t22 * _t22 + _t23 * _t23);
        double _t27 = java.lang.Math.sqrt(_t26);
        double _t31 = Math.sinWithCos(_t27) / _t27;
        if (_t26 > 0.0) {
            return new DoubleQuat(_t13 * (_t13 * (_t22 * _t31)), _t13 * (_t13 * (_t23 * _t31)), _t13 * (_t13 * (_t21 * _t31)), _t13 * (Math.cosWithSin(_t27) * _t13));
        } else {
            return new DoubleQuat(0.0, 0.0, 0.0, _t13 * (Math.cosWithSin(_t27) * _t13));
        }
    }

    /**
     * Degenerate-input path of {@code pow}: its methods leave here when the exponential of the
     * scalar part overflows or is NaN; reached only through them.
     */
    private DoubleQuat pow_degenerate_fma(double t) {
        double _t2 = java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y));
        double _t14 = Math.atan2(java.lang.Math.sqrt(_t2), this.w) * (1.0 / java.lang.Math.sqrt(_t2));
        double _t21, _t22, _t23;
        if (_t2 > 0.0) {
            _t21 = t * this.z * _t14;
            _t22 = t * this.x * _t14;
            _t23 = t * this.y * _t14;
        } else {
            _t21 = t * 0.0;
            _t22 = t * 0.0;
            _t23 = t * 0.0;
        }
        return pow_degenerate_s5107cfe5_tail_fma(_t21, _t22, _t23, Math.min(Math.exp(0.5 * (t == 0.0 ? 0.0 : t * Math.log(java.lang.Math.sqrt(java.lang.Math.fma(this.w, this.w, _t2))))), 1.7976931348623157E308));
    }

    /**
     * Degenerate-input path of {@code pow}: its methods leave here when the exponential of the
     * scalar part overflows or is NaN; reached only through them.
     */
    private DoubleQuat pow_degenerate_mulAdd(double t) {
        double _t2 = this.z * this.z + (this.x * this.x + this.y * this.y);
        double _t14 = Math.atan2(java.lang.Math.sqrt(_t2), this.w) * (1.0 / java.lang.Math.sqrt(_t2));
        double _t21, _t22, _t23;
        if (_t2 > 0.0) {
            _t21 = t * this.z * _t14;
            _t22 = t * this.x * _t14;
            _t23 = t * this.y * _t14;
        } else {
            _t21 = t * 0.0;
            _t22 = t * 0.0;
            _t23 = t * 0.0;
        }
        return pow_degenerate_s5107cfe5_tail_mulAdd(_t21, _t22, _t23, Math.min(Math.exp(0.5 * (t == 0.0 ? 0.0 : t * Math.log(java.lang.Math.sqrt(this.w * this.w + _t2)))), 1.7976931348623157E308));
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
    public DoubleQuat premul(DoubleQuat other) {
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
    public DoubleQuat premul(double otherX, double otherY, double otherZ, double otherW) {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new DoubleQuat(java.lang.Math.fma(otherX, this.w, otherW * this.x) + java.lang.Math.fma(otherY, this.z, -(otherZ * this.y)), java.lang.Math.fma(otherY, this.w, otherZ * this.x) + java.lang.Math.fma(otherW, this.y, -otherX * this.z), java.lang.Math.fma(otherX, this.y, otherW * this.z) + java.lang.Math.fma(otherZ, this.w, -(otherY * this.x)), java.lang.Math.fma(otherW, this.w, -otherX * this.x) - java.lang.Math.fma(otherY, this.y, otherZ * this.z));
        } else {
            return new DoubleQuat(otherX * this.w + otherW * this.x + (otherY * this.z - otherZ * this.y), otherY * this.w + otherZ * this.x + (otherW * this.y - otherX * this.z), otherX * this.y + otherW * this.z + (otherZ * this.w - otherY * this.x), otherW * this.w - otherX * this.x - (otherY * this.y + otherZ * this.z));
        }
    }

    /**
     * Rotate this quaternion towards {@code target}, by at most the specified angle.
     * <p>
     * The rotation angle is recovered with {@code atan2}, so it keeps full {@code double}
     * resolution down to 0 - small rotations are not truncated.
     * <p>
     * Valid input: this quaternion must have unit length; {@code target} must have unit length;
     * {@code step} must not be negative.
     *
     * @param target the target rotation
     * @param step the maximum rotation angle in radians
     * @return the resulting quaternion
     */
    public DoubleQuat rotateTowards(DoubleQuat target, double step) {
        return rotateTowards(target.x, target.y, target.z, target.w, step);
    }

    /** Private tail of {@code rotateTowards}; reached only through it. */
    private DoubleQuat rotateTowards_s287f86c9_tail_fma(double _t33, double _t34, double step, double _sp0, double _t31, double _t9, double _t10, double _t11, double _t12) {
        double _t35 = _t33 + _t33;
        double _t38 = _t34 > 0.0 ? Math.min(1.0, step / _t34) : 0.0;
        double _t39 = 1.0 - _t38;
        double _t50 = _sp0 * Math.sin(_t35 * _t38);
        double _t51 = _sp0 * Math.sin(_t39 * _t35);
        double _t64, _t65, _t66, _t67;
        if (_t31 > 0.0) {
            _t64 = java.lang.Math.fma(this.w, _t51, _t50 * _t9);
            _t65 = java.lang.Math.fma(this.z, _t51, _t50 * _t10);
            _t66 = java.lang.Math.fma(this.x, _t51, _t50 * _t11);
            _t67 = java.lang.Math.fma(this.y, _t51, _t50 * _t12);
        } else {
            _t64 = java.lang.Math.fma(this.w, _t39, _t9 * _t38);
            _t65 = java.lang.Math.fma(this.z, _t39, _t10 * _t38);
            _t66 = java.lang.Math.fma(this.x, _t39, _t11 * _t38);
            _t67 = java.lang.Math.fma(this.y, _t39, _t12 * _t38);
        }
        double _t72 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t64, _t64, java.lang.Math.fma(_t65, _t65, java.lang.Math.fma(_t66, _t66, _t67 * _t67))));
        return new DoubleQuat(_t72 * _t66, _t72 * _t67, _t72 * _t65, _t72 * _t64);
    }

    /** Private tail of {@code rotateTowards}; reached only through it. */
    private DoubleQuat rotateTowards_s287f86c9_tail_mulAdd(double _t33, double _t34, double step, double _sp0, double _t31, double _t9, double _t10, double _t11, double _t12) {
        double _t35 = _t33 + _t33;
        double _t38 = _t34 > 0.0 ? Math.min(1.0, step / _t34) : 0.0;
        double _t39 = 1.0 - _t38;
        double _t50 = _sp0 * Math.sin(_t35 * _t38);
        double _t51 = _sp0 * Math.sin(_t39 * _t35);
        double _t64, _t65, _t66, _t67;
        if (_t31 > 0.0) {
            _t64 = this.w * _t51 + _t50 * _t9;
            _t65 = this.z * _t51 + _t50 * _t10;
            _t66 = this.x * _t51 + _t50 * _t11;
            _t67 = this.y * _t51 + _t50 * _t12;
        } else {
            _t64 = this.w * _t39 + _t9 * _t38;
            _t65 = this.z * _t39 + _t10 * _t38;
            _t66 = this.x * _t39 + _t11 * _t38;
            _t67 = this.y * _t39 + _t12 * _t38;
        }
        double _t72 = 1.0 / java.lang.Math.sqrt(_t64 * _t64 + (_t65 * _t65 + (_t66 * _t66 + _t67 * _t67)));
        return new DoubleQuat(_t72 * _t66, _t72 * _t67, _t72 * _t65, _t72 * _t64);
    }

    /**
     * Rotate this quaternion towards ({@code targetX}, {@code targetY}, {@code targetZ},
     * {@code targetW}), by at most the specified angle.
     * <p>
     * The rotation angle is recovered with {@code atan2}, so it keeps full {@code double}
     * resolution down to 0 - small rotations are not truncated.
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
    public DoubleQuat rotateTowards(double targetX, double targetY, double targetZ, double targetW, double step) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateTowards_mulAdd(targetX, targetY, targetZ, targetW, step);
        double _t9, _t10, _t11, _t12;
        if (-java.lang.Math.fma(this.w, targetW, java.lang.Math.fma(this.z, targetZ, java.lang.Math.fma(this.x, targetX, this.y * targetY))) > 0.0) {
            _t9 = -targetW;
            _t10 = -targetZ;
            _t11 = -targetX;
            _t12 = -targetY;
        } else {
            _t9 = targetW;
            _t10 = targetZ;
            _t11 = targetX;
            _t12 = targetY;
        }
        double _t13 = this.w + _t9;
        double _t14 = this.z + _t10;
        double _t15 = this.x + _t11;
        double _t16 = this.y + _t12;
        double _t17 = this.w - _t9;
        double _t18 = this.z - _t10;
        double _t19 = this.x - _t11;
        double _t20 = this.y - _t12;
        double _t27 = java.lang.Math.fma(_t13, _t13, java.lang.Math.fma(_t14, _t14, java.lang.Math.fma(_t15, _t15, _t16 * _t16)));
        double _t28 = java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, java.lang.Math.fma(_t19, _t19, _t20 * _t20)));
        double _t31 = _t27 * _t28;
        double _t33 = Math.atan2(java.lang.Math.sqrt(_t28), java.lang.Math.sqrt(_t27));
        return rotateTowards_s287f86c9_tail_fma(_t33, 4.0 * _t33, step, 2.0 * (1.0 / java.lang.Math.sqrt(_t31)), _t31, _t9, _t10, _t11, _t12);
    }

    /** {@code rotateTowards} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat rotateTowards_mulAdd(double targetX, double targetY, double targetZ, double targetW, double step) {
        double _t9, _t10, _t11, _t12;
        if (-(this.w * targetW + (this.z * targetZ + (this.x * targetX + this.y * targetY))) > 0.0) {
            _t9 = -targetW;
            _t10 = -targetZ;
            _t11 = -targetX;
            _t12 = -targetY;
        } else {
            _t9 = targetW;
            _t10 = targetZ;
            _t11 = targetX;
            _t12 = targetY;
        }
        double _t13 = this.w + _t9;
        double _t14 = this.z + _t10;
        double _t15 = this.x + _t11;
        double _t16 = this.y + _t12;
        double _t17 = this.w - _t9;
        double _t18 = this.z - _t10;
        double _t19 = this.x - _t11;
        double _t20 = this.y - _t12;
        double _t27 = _t13 * _t13 + (_t14 * _t14 + (_t15 * _t15 + _t16 * _t16));
        double _t28 = _t17 * _t17 + (_t18 * _t18 + (_t19 * _t19 + _t20 * _t20));
        double _t31 = _t27 * _t28;
        double _t33 = Math.atan2(java.lang.Math.sqrt(_t28), java.lang.Math.sqrt(_t27));
        return rotateTowards_s287f86c9_tail_mulAdd(_t33, 4.0 * _t33, step, 2.0 * (1.0 / java.lang.Math.sqrt(_t31)), _t31, _t9, _t10, _t11, _t12);
    }

    /**
     * Get the normalized rotation axis of this quaternion, unless the rotation angle is zero.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the rotation axis, or an empty {@code Optional} when the rotation angle is zero
     */
    public java.util.Optional<Double3> tryAxis() {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _ct0 = java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y));
            if (!(_ct0 > 0.0)) return java.util.Optional.empty();
            double _t4 = 1.0 / java.lang.Math.sqrt(_ct0);
            return java.util.Optional.of(new Double3(this.x * _t4, this.y * _t4, this.z * _t4));
        } else {
            double _ct0 = this.z * this.z + (this.x * this.x + this.y * this.y);
            if (!(_ct0 > 0.0)) return java.util.Optional.empty();
            double _t4 = 1.0 / java.lang.Math.sqrt(_ct0);
            return java.util.Optional.of(new Double3(this.x * _t4, this.y * _t4, this.z * _t4));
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
    public java.util.Optional<DoubleQuat> tryCalculateW() {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = java.lang.Math.abs(this.x);
            double _t1 = java.lang.Math.abs(this.y);
            double _t2 = java.lang.Math.abs(this.z);
            double _t3 = Math.max(_t0, _t1);
            double _t4 = Math.min(_t0, _t1);
            double _t5 = Math.min(_t3, _t2);
            double _t6 = Math.max(_t3, _t2);
            double _ct0 = java.lang.Math.fma(-_t5, _t5, java.lang.Math.fma(-_t4, _t4, java.lang.Math.fma(-_t6, _t6, 1.0)));
            if (!(_ct0 > Math.nextDown(-1.7763568394002505E-15) && _ct0 < Double.POSITIVE_INFINITY)) return java.util.Optional.empty();
            return java.util.Optional.of(new DoubleQuat(this.x, this.y, this.z, java.lang.Math.sqrt(Math.max(0.0, _ct0))));
        } else {
            double _t0 = java.lang.Math.abs(this.x);
            double _t1 = java.lang.Math.abs(this.y);
            double _t2 = java.lang.Math.abs(this.z);
            double _t3 = Math.max(_t0, _t1);
            double _t4 = Math.min(_t0, _t1);
            double _t5 = Math.min(_t3, _t2);
            double _t6 = Math.max(_t3, _t2);
            double _ct0 = 1.0 - _t6 * _t6 - _t4 * _t4 - _t5 * _t5;
            if (!(_ct0 > Math.nextDown(-1.7763568394002505E-15) && _ct0 < Double.POSITIVE_INFINITY)) return java.util.Optional.empty();
            return java.util.Optional.of(new DoubleQuat(this.x, this.y, this.z, java.lang.Math.sqrt(Math.max(0.0, _ct0))));
        }
    }

    /**
     * Compute the nonnegative {@code w} that gives this quaternion unit length for its current
     * {@code x}, {@code y} and {@code z}, if such a value exists.
     * <p>
     * Valid input: {@code epsilon} must not be negative.
     *
     * @param epsilon how far {@code x² + y² + z²} may exceed 1 for {@code w} to be 0 rather than
     *        the result empty; the overload without it uses {@code 8 * 2^-52}
     * @return this quaternion with the recomputed {@code w}, or an empty {@code Optional} when
     *        {@code x² + y² + z²} exceeds 1 by more than {@code epsilon} (no unit quaternion has
     *        these components); within that tolerance, {@code w} is 0
     */
    public java.util.Optional<DoubleQuat> tryCalculateW(double epsilon) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = java.lang.Math.abs(this.x);
            double _t1 = java.lang.Math.abs(this.y);
            double _t2 = java.lang.Math.abs(this.z);
            double _t3 = Math.max(_t0, _t1);
            double _t4 = Math.min(_t0, _t1);
            double _t5 = Math.min(_t3, _t2);
            double _t6 = Math.max(_t3, _t2);
            double _ct0 = java.lang.Math.fma(-_t5, _t5, java.lang.Math.fma(-_t4, _t4, java.lang.Math.fma(-_t6, _t6, 1.0)));
            if (!(_ct0 > Math.nextDown(-epsilon) && _ct0 < Double.POSITIVE_INFINITY)) return java.util.Optional.empty();
            return java.util.Optional.of(new DoubleQuat(this.x, this.y, this.z, java.lang.Math.sqrt(Math.max(0.0, _ct0))));
        } else {
            double _t0 = java.lang.Math.abs(this.x);
            double _t1 = java.lang.Math.abs(this.y);
            double _t2 = java.lang.Math.abs(this.z);
            double _t3 = Math.max(_t0, _t1);
            double _t4 = Math.min(_t0, _t1);
            double _t5 = Math.min(_t3, _t2);
            double _t6 = Math.max(_t3, _t2);
            double _ct0 = 1.0 - _t6 * _t6 - _t4 * _t4 - _t5 * _t5;
            if (!(_ct0 > Math.nextDown(-epsilon) && _ct0 < Double.POSITIVE_INFINITY)) return java.util.Optional.empty();
            return java.util.Optional.of(new DoubleQuat(this.x, this.y, this.z, java.lang.Math.sqrt(Math.max(0.0, _ct0))));
        }
    }

    /**
     * Normalize this quaternion to unit length, unless it has zero length.
     * <p>
     * Valid input: nonzero magnitudes must lie between {@code 1.5e-154} and {@code 3.8e153}.
     *
     * @return the normalized quaternion, or an empty {@code Optional} when this quaternion has zero
     *        length
     */
    public java.util.Optional<DoubleQuat> tryNormalize() {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _ct0 = java.lang.Math.fma(this.w, this.w, java.lang.Math.fma(this.z, this.z, java.lang.Math.fma(this.x, this.x, this.y * this.y)));
            if (!(_ct0 > 0.0)) return java.util.Optional.empty();
            double _t5 = 1.0 / java.lang.Math.sqrt(_ct0);
            return java.util.Optional.of(new DoubleQuat(this.x * _t5, this.y * _t5, this.z * _t5, this.w * _t5));
        } else {
            double _ct0 = this.w * this.w + (this.z * this.z + (this.x * this.x + this.y * this.y));
            if (!(_ct0 > 0.0)) return java.util.Optional.empty();
            double _t5 = 1.0 / java.lang.Math.sqrt(_ct0);
            return java.util.Optional.of(new DoubleQuat(this.x * _t5, this.y * _t5, this.z * _t5, this.w * _t5));
        }
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_lh_fma(Double3 dir, Double3 up) {
        double dirX = dir.x();
        double dirY = dir.y();
        double dirZ = dir.z();
        double upX = up.x();
        double upY = up.y();
        double upZ = up.z();
        double _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t25 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t32 = java.lang.Math.fma(dirZ, _t23, -dirY * _t24);
        double _t33 = java.lang.Math.fma(dirY, _t25, -(dirX * _t23));
        double _t34 = java.lang.Math.fma(dirX, _t24, -(dirZ * _t25));
        double _t39 = java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t32 * _t32));
        if (!(_t39 > java.lang.Math.fma(java.lang.Math.fma(_t7, _t7, _t39), 1.0097419586828951E-28, 2.2250738585072014E-308) && _t39 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_lh_sd9f2f6ce_1_fma(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t6), _t32, _t33, _t34, 1.0 / java.lang.Math.sqrt(_t39), -dirZ);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_lh_mulAdd(Double3 dir, Double3 up) {
        double dirX = dir.x();
        double dirY = dir.y();
        double dirZ = dir.z();
        double upX = up.x();
        double upY = up.y();
        double upZ = up.z();
        double _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        double _t23 = upY - dirY * _sp0;
        double _t24 = upZ - dirZ * _sp0;
        double _t25 = upX - dirX * _sp0;
        double _t32 = dirZ * _t23 - dirY * _t24;
        double _t33 = dirY * _t25 - dirX * _t23;
        double _t34 = dirX * _t24 - dirZ * _t25;
        double _t39 = _t33 * _t33 + (_t34 * _t34 + _t32 * _t32);
        if (!(_t39 > (_t7 * _t7 + _t39) * 1.0097419586828951E-28 + 2.2250738585072014E-308 && _t39 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_lh_sd9f2f6ce_1_mulAdd(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t6), _t32, _t33, _t34, 1.0 / java.lang.Math.sqrt(_t39), -dirZ);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_lh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t25 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t32 = java.lang.Math.fma(dirZ, _t23, -dirY * _t24);
        double _t33 = java.lang.Math.fma(dirY, _t25, -(dirX * _t23));
        double _t34 = java.lang.Math.fma(dirX, _t24, -(dirZ * _t25));
        double _t39 = java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t32 * _t32));
        if (!(_t39 > java.lang.Math.fma(java.lang.Math.fma(_t7, _t7, _t39), 1.0097419586828951E-28, 2.2250738585072014E-308) && _t39 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_lh_sd9f2f6ce_1_fma(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t6), _t32, _t33, _t34, 1.0 / java.lang.Math.sqrt(_t39), -dirZ);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_lh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        double _t23 = upY - dirY * _sp0;
        double _t24 = upZ - dirZ * _sp0;
        double _t25 = upX - dirX * _sp0;
        double _t32 = dirZ * _t23 - dirY * _t24;
        double _t33 = dirY * _t25 - dirX * _t23;
        double _t34 = dirX * _t24 - dirZ * _t25;
        double _t39 = _t33 * _t33 + (_t34 * _t34 + _t32 * _t32);
        if (!(_t39 > (_t7 * _t7 + _t39) * 1.0097419586828951E-28 + 2.2250738585072014E-308 && _t39 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_lh_sd9f2f6ce_1_mulAdd(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t6), _t32, _t33, _t34, 1.0 / java.lang.Math.sqrt(_t39), -dirZ);
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_lh_sd9f2f6ce_1_fma(double dirX, double dirY, double dirZ, double _t12, double _t32, double _t33, double _t34, double _t43, double _t1) {
        double _t13 = dirZ * _t12;
        double _t14 = dirX * _t12;
        double _t15 = dirY * _t12;
        double _t16 = -_t14;
        double _t18 = -_t13;
        double _t44 = _t32 * _t43;
        double _t45 = _t33 * _t43;
        double _t46 = _t34 * _t43;
        double _t47 = java.lang.Math.fma(-_t32, _t43, 1.0);
        double _t62 = java.lang.Math.fma(_t14, _t46, -(_t15 * _t44));
        double _t63 = java.lang.Math.fma(_t15, _t45, -(_t13 * _t46));
        double _t75 = java.lang.Math.fma(_t13, _t44, java.lang.Math.fma(_t16, _t45, java.lang.Math.fma(_t32, _t43, java.lang.Math.fma(dirZ, _t12, 1.0))));
        double _t77 = java.lang.Math.fma(_t32, _t43, java.lang.Math.fma(_t18, _t44, java.lang.Math.fma(_t14, _t45, java.lang.Math.fma(_t1, _t12, 1.0))));
        return lookAlong_lh_sd9f2f6ce_2_fma(dirZ, _t12, _t32, _t43, _t13, _t44, java.lang.Math.fma(dirX, _t12, _t45), java.lang.Math.fma(_t33, _t43, _t16), java.lang.Math.fma(_t13, _t44, -(_t14 * _t45)), java.lang.Math.fma(dirY, _t12, _t62), java.lang.Math.fma(dirY, _t12, -_t62), java.lang.Math.fma(_t34, _t43, _t63), java.lang.Math.fma(-_t34, _t43, _t63), _t75, _t77, java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(_t18, _t44, java.lang.Math.fma(_t14, _t45, _t47))), 0.5 * (1.0 / java.lang.Math.sqrt(_t75)), 0.5 * (1.0 / java.lang.Math.sqrt(_t77)), java.lang.Math.fma(_t13, _t44, java.lang.Math.fma(_t16, _t45, java.lang.Math.fma(_t1, _t12, _t47))));
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_lh_sd9f2f6ce_1_mulAdd(double dirX, double dirY, double dirZ, double _t12, double _t32, double _t33, double _t34, double _t43, double _t1) {
        double _t13 = dirZ * _t12;
        double _t14 = dirX * _t12;
        double _t15 = dirY * _t12;
        double _t16 = -_t14;
        double _t18 = -_t13;
        double _t44 = _t32 * _t43;
        double _t45 = _t33 * _t43;
        double _t46 = _t34 * _t43;
        double _t47 = 1.0 - _t32 * _t43;
        double _t62 = _t14 * _t46 - _t15 * _t44;
        double _t63 = _t15 * _t45 - _t13 * _t46;
        double _t75 = _t13 * _t44 + (_t16 * _t45 + (_t32 * _t43 + (dirZ * _t12 + 1.0)));
        double _t77 = _t32 * _t43 + (_t18 * _t44 + (_t14 * _t45 + (_t1 * _t12 + 1.0)));
        return lookAlong_lh_sd9f2f6ce_2_mulAdd(dirZ, _t12, _t32, _t43, _t13, _t44, dirX * _t12 + _t45, _t33 * _t43 + _t16, _t13 * _t44 - _t14 * _t45, dirY * _t12 + _t62, dirY * _t12 - _t62, _t34 * _t43 + _t63, _t63 - _t34 * _t43, _t75, _t77, dirZ * _t12 + (_t18 * _t44 + (_t14 * _t45 + _t47)), 0.5 * (1.0 / java.lang.Math.sqrt(_t75)), 0.5 * (1.0 / java.lang.Math.sqrt(_t77)), _t13 * _t44 + (_t16 * _t45 + (_t1 * _t12 + _t47)));
    }

    /** Piece 3 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_lh_sd9f2f6ce_2_fma(double dirZ, double _t12, double _t32, double _t43, double _t13, double _t44, double _t48, double _t52, double _t60, double _t66, double _t68, double _t71, double _t72, double _t75, double _t77, double _t78, double _sp1, double _sp4, double _t81) {
        double _sp3 = 0.5 * (1.0 / java.lang.Math.sqrt(_t78));
        double _sp2 = 0.5 * (1.0 / java.lang.Math.sqrt(_t81));
        double _t123, _t124, _t125, _t126;
        if (java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(_t32, _t43, _t60)) > 0.0) {
            _t123 = _sp1 * _t68;
            _t124 = _sp1 * _t72;
            _t125 = _sp1 * _t52;
            _t126 = 0.5 * java.lang.Math.sqrt(_t75);
        } else {
            if (_t44 > Math.max(_t60, _t13)) {
                _t123 = 0.5 * java.lang.Math.sqrt(_t77);
                _t124 = _sp4 * _t48;
                _t125 = _sp4 * _t71;
                _t126 = _sp4 * _t68;
            } else {
                if (_t60 > _t13) {
                    _t123 = _sp2 * _t71;
                    _t124 = _sp2 * _t66;
                    _t125 = 0.5 * java.lang.Math.sqrt(_t81);
                    _t126 = _sp2 * _t52;
                } else {
                    _t123 = _sp3 * _t48;
                    _t124 = 0.5 * java.lang.Math.sqrt(_t78);
                    _t125 = _sp3 * _t66;
                    _t126 = _sp3 * _t72;
                }
            }
        }
        return lookAlong_lh_sd9f2f6ce_3_fma(_t123, _t124, _t125, _t126, java.lang.Math.fma(this.x, _t126, this.w * _t123) + java.lang.Math.fma(this.y, _t124, -(this.z * _t125)), java.lang.Math.fma(this.y, _t126, this.z * _t123) + java.lang.Math.fma(this.w, _t125, -this.x * _t124));
    }

    /** Piece 3 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_lh_sd9f2f6ce_2_mulAdd(double dirZ, double _t12, double _t32, double _t43, double _t13, double _t44, double _t48, double _t52, double _t60, double _t66, double _t68, double _t71, double _t72, double _t75, double _t77, double _t78, double _sp1, double _sp4, double _t81) {
        double _sp3 = 0.5 * (1.0 / java.lang.Math.sqrt(_t78));
        double _sp2 = 0.5 * (1.0 / java.lang.Math.sqrt(_t81));
        double _t123, _t124, _t125, _t126;
        if (dirZ * _t12 + (_t32 * _t43 + _t60) > 0.0) {
            _t123 = _sp1 * _t68;
            _t124 = _sp1 * _t72;
            _t125 = _sp1 * _t52;
            _t126 = 0.5 * java.lang.Math.sqrt(_t75);
        } else {
            if (_t44 > Math.max(_t60, _t13)) {
                _t123 = 0.5 * java.lang.Math.sqrt(_t77);
                _t124 = _sp4 * _t48;
                _t125 = _sp4 * _t71;
                _t126 = _sp4 * _t68;
            } else {
                if (_t60 > _t13) {
                    _t123 = _sp2 * _t71;
                    _t124 = _sp2 * _t66;
                    _t125 = 0.5 * java.lang.Math.sqrt(_t81);
                    _t126 = _sp2 * _t52;
                } else {
                    _t123 = _sp3 * _t48;
                    _t124 = 0.5 * java.lang.Math.sqrt(_t78);
                    _t125 = _sp3 * _t66;
                    _t126 = _sp3 * _t72;
                }
            }
        }
        return lookAlong_lh_sd9f2f6ce_3_mulAdd(_t123, _t124, _t125, _t126, this.x * _t126 + this.w * _t123 + (this.y * _t124 - this.z * _t125), this.y * _t126 + this.z * _t123 + (this.w * _t125 - this.x * _t124));
    }

    /**
     * Piece 4 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleQuat lookAlong_lh_sd9f2f6ce_3_fma(double _t123, double _t124, double _t125, double _t126, double _sfx0, double _sfx1) {
        double _sfx2 = java.lang.Math.fma(this.x, _t125, this.w * _t124) + java.lang.Math.fma(this.z, _t126, -(this.y * _t123));
        double _sfx3 = java.lang.Math.fma(this.w, _t126, -this.x * _t123) - java.lang.Math.fma(this.y, _t125, this.z * _t124);
        return new DoubleQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /**
     * Piece 4 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleQuat lookAlong_lh_sd9f2f6ce_3_mulAdd(double _t123, double _t124, double _t125, double _t126, double _sfx0, double _sfx1) {
        double _el2 = this.x * _t125 + this.w * _t124 + (this.z * _t126 - this.y * _t123);
        double _el3 = this.w * _t126 - this.x * _t123 - (this.y * _t125 + this.z * _t124);
        return new DoubleQuat(_sfx0, _sfx1, _el2, _el3);
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleQuat lookAlong_lh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t19 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        double _t20 = 1.0 / java.lang.Math.sqrt(_t19);
        double _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32;
        if (_t19 == 0.0) {
            _t24 = 0.0;
            _t25 = 0.0;
            _t26 = 1.0;
            _t27 = 0.0;
            _t28 = 1.0;
            _t29 = 0.0;
            _t30 = 0.0;
            _t31 = 1.0;
            _t32 = 0.0;
        } else {
            _t24 = _t9;
            _t25 = _t10;
            _t26 = _t8;
            _t27 = upX * _t1 * 1.0;
            _t28 = upY * _t1 * 1.0;
            _t29 = upZ * _t1 * 1.0;
            _t30 = _t20 * _t9;
            _t31 = _t20 * _t8;
            _t32 = _t20 * _t10;
        }
        double _t41 = detCold(_t27, _t28, _t24, _t25);
        double _t42 = detCold(_t29, _t27, _t26, _t24);
        double _t43 = detCold(_t28, _t29, _t25, _t26);
        double _t45, _t46, _t50;
        if (java.lang.Math.abs(_t30) > java.lang.Math.abs(_t31)) {
            _t45 = 0.0;
            _t46 = -_t32;
            _t50 = _t30;
        } else {
            _t45 = _t32;
            _t46 = 0.0;
            _t50 = -_t31;
        }
        return lookAlong_lh_degenerate_sc9fd6f9f_1_fma(_t19, _t27, _t28, _t29, _t30, _t31, _t32, 1.0 + _t31, 1.0 - _t31, _t41, _t42, _t43, _t45, _t46, _t50, java.lang.Math.fma(_t41, _t41, java.lang.Math.fma(_t42, _t42, _t43 * _t43)));
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleQuat lookAlong_lh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t19 = _t8 * _t8 + (_t9 * _t9 + _t10 * _t10);
        double _t20 = 1.0 / java.lang.Math.sqrt(_t19);
        double _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32;
        if (_t19 == 0.0) {
            _t24 = 0.0;
            _t25 = 0.0;
            _t26 = 1.0;
            _t27 = 0.0;
            _t28 = 1.0;
            _t29 = 0.0;
            _t30 = 0.0;
            _t31 = 1.0;
            _t32 = 0.0;
        } else {
            _t24 = _t9;
            _t25 = _t10;
            _t26 = _t8;
            _t27 = upX * _t1 * 1.0;
            _t28 = upY * _t1 * 1.0;
            _t29 = upZ * _t1 * 1.0;
            _t30 = _t20 * _t9;
            _t31 = _t20 * _t8;
            _t32 = _t20 * _t10;
        }
        double _t41 = detCold(_t27, _t28, _t24, _t25);
        double _t42 = detCold(_t29, _t27, _t26, _t24);
        double _t43 = detCold(_t28, _t29, _t25, _t26);
        double _t45, _t46, _t50;
        if (java.lang.Math.abs(_t30) > java.lang.Math.abs(_t31)) {
            _t45 = 0.0;
            _t46 = -_t32;
            _t50 = _t30;
        } else {
            _t45 = _t32;
            _t46 = 0.0;
            _t50 = -_t31;
        }
        return lookAlong_lh_degenerate_sc9fd6f9f_1_mulAdd(_t19, _t27, _t28, _t29, _t30, _t31, _t32, 1.0 + _t31, 1.0 - _t31, _t41, _t42, _t43, _t45, _t46, _t50, _t41 * _t41 + (_t42 * _t42 + _t43 * _t43));
    }

    /** Piece 2 of {@code lookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_lh_degenerate_sc9fd6f9f_1_fma(double _t19, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t38, double _t39, double _t41, double _t42, double _t43, double _t45, double _t46, double _t50, double _t54) {
        double _t57, _t58, _t59, _t61;
        if (_t54 <= _t19 * java.lang.Math.fma(_t29, _t29, java.lang.Math.fma(_t27, _t27, _t28 * _t28)) * 5.048709793414476E-29) {
            _t57 = _t45;
            _t58 = _t46;
            _t59 = _t50;
            _t61 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t45, _t45, java.lang.Math.fma(_t46, _t46, _t50 * _t50)));
        } else {
            _t57 = _t41;
            _t58 = _t43;
            _t59 = _t42;
            _t61 = 1.0 / java.lang.Math.sqrt(_t54);
        }
        double _t63 = _t61 * _t57;
        double _t64 = _t61 * _t58;
        double _t65 = -_t63;
        double _t66 = -_t64;
        double _t67 = _t61 * _t59;
        double _t94 = java.lang.Math.fma(_t61, _t58, java.lang.Math.fma(_t66, _t31, java.lang.Math.fma(_t63, _t30, _t39)));
        return lookAlong_lh_degenerate_sc9fd6f9f_2_fma(_t30, _t31, _t38, _t39, _t58, _t59, _t61, -_t61, _t63, _t64, _t65, _t66, java.lang.Math.fma(_t61, _t57, _t30), java.lang.Math.fma(_t61, _t57, -_t30), java.lang.Math.fma(_t64, _t31, -(_t63 * _t30)), java.lang.Math.fma(_t63, _t32, -(_t67 * _t31)), java.lang.Math.fma(_t67, -_t30, java.lang.Math.fma(_t64, _t32, _t32)), java.lang.Math.fma(_t67, _t30, java.lang.Math.fma(_t66, _t32, _t32)), java.lang.Math.fma(_t64, _t31, java.lang.Math.fma(_t65, _t30, java.lang.Math.fma(_t61, _t58, _t38))), _t94, 0.5 * (1.0 / java.lang.Math.sqrt(_t94)));
    }

    /** Piece 2 of {@code lookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_lh_degenerate_sc9fd6f9f_1_mulAdd(double _t19, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t38, double _t39, double _t41, double _t42, double _t43, double _t45, double _t46, double _t50, double _t54) {
        double _t57, _t58, _t59, _t61;
        if (_t54 <= _t19 * (_t29 * _t29 + (_t27 * _t27 + _t28 * _t28)) * 5.048709793414476E-29) {
            _t57 = _t45;
            _t58 = _t46;
            _t59 = _t50;
            _t61 = 1.0 / java.lang.Math.sqrt(_t45 * _t45 + (_t46 * _t46 + _t50 * _t50));
        } else {
            _t57 = _t41;
            _t58 = _t43;
            _t59 = _t42;
            _t61 = 1.0 / java.lang.Math.sqrt(_t54);
        }
        double _t63 = _t61 * _t57;
        double _t64 = _t61 * _t58;
        double _t65 = -_t63;
        double _t66 = -_t64;
        double _t67 = _t61 * _t59;
        double _t94 = _t61 * _t58 + (_t66 * _t31 + (_t63 * _t30 + _t39));
        return lookAlong_lh_degenerate_sc9fd6f9f_2_mulAdd(_t30, _t31, _t38, _t39, _t58, _t59, _t61, -_t61, _t63, _t64, _t65, _t66, _t61 * _t57 + _t30, _t61 * _t57 - _t30, _t64 * _t31 - _t63 * _t30, _t63 * _t32 - _t67 * _t31, _t64 * _t32 + _t32 - _t67 * _t30, _t67 * _t30 + (_t66 * _t32 + _t32), _t64 * _t31 + (_t65 * _t30 + (_t61 * _t58 + _t38)), _t94, 0.5 * (1.0 / java.lang.Math.sqrt(_t94)));
    }

    /**
     * Piece 3 of {@code lookAlong_lh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleQuat lookAlong_lh_degenerate_sc9fd6f9f_2_fma(double _t30, double _t31, double _t38, double _t39, double _t58, double _t59, double _t61, double _t62, double _t63, double _t64, double _t65, double _t66, double _t68, double _t72, double _t83, double _t87, double _t90, double _t91, double _t93, double _t94, double _sp3) {
        double _t97 = java.lang.Math.fma(_t64, _t31, java.lang.Math.fma(_t65, _t30, java.lang.Math.fma(_t62, _t58, _t39)));
        double _t98 = java.lang.Math.fma(_t66, _t31, java.lang.Math.fma(_t63, _t30, java.lang.Math.fma(_t62, _t58, _t38)));
        double _sp0 = 0.5 * (1.0 / java.lang.Math.sqrt(_t93));
        double _sp1 = 0.5 * (1.0 / java.lang.Math.sqrt(_t97));
        double _sp2 = 0.5 * (1.0 / java.lang.Math.sqrt(_t98));
        double _t109 = java.lang.Math.fma(_t61, _t59, _t87);
        double _t110 = java.lang.Math.fma(_t62, _t59, _t87);
        double _t143, _t144, _t145, _t146;
        if (java.lang.Math.fma(_t64, _t31, java.lang.Math.fma(_t65, _t30, java.lang.Math.fma(_t61, _t58, _t31))) > 0.0) {
            _t143 = _sp0 * _t90;
            _t144 = _sp0 * _t110;
            _t145 = _sp0 * _t72;
            _t146 = 0.5 * java.lang.Math.sqrt(_t93);
        } else {
            if (_t64 > Math.max(_t83, _t31)) {
                _t143 = 0.5 * java.lang.Math.sqrt(_t94);
                _t144 = _sp3 * _t68;
                _t145 = _sp3 * _t109;
                _t146 = _sp3 * _t90;
            } else {
                if (_t83 > _t31) {
                    _t143 = _sp1 * _t109;
                    _t144 = _sp1 * _t91;
                    _t145 = 0.5 * java.lang.Math.sqrt(_t97);
                    _t146 = _sp1 * _t72;
                } else {
                    _t143 = _sp2 * _t68;
                    _t144 = 0.5 * java.lang.Math.sqrt(_t98);
                    _t145 = _sp2 * _t91;
                    _t146 = _sp2 * _t110;
                }
            }
        }
        return lookAlong_lh_degenerate_sc9fd6f9f_3_fma(_t143, _t144, _t145, _t146);
    }

    /**
     * Piece 3 of {@code lookAlong_lh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleQuat lookAlong_lh_degenerate_sc9fd6f9f_2_mulAdd(double _t30, double _t31, double _t38, double _t39, double _t58, double _t59, double _t61, double _t62, double _t63, double _t64, double _t65, double _t66, double _t68, double _t72, double _t83, double _t87, double _t90, double _t91, double _t93, double _t94, double _sp3) {
        double _t97 = _t64 * _t31 + (_t65 * _t30 + (_t62 * _t58 + _t39));
        double _t98 = _t66 * _t31 + (_t63 * _t30 + (_t62 * _t58 + _t38));
        double _sp0 = 0.5 * (1.0 / java.lang.Math.sqrt(_t93));
        double _sp1 = 0.5 * (1.0 / java.lang.Math.sqrt(_t97));
        double _sp2 = 0.5 * (1.0 / java.lang.Math.sqrt(_t98));
        double _t109 = _t61 * _t59 + _t87;
        double _t110 = _t62 * _t59 + _t87;
        double _t143, _t144, _t145, _t146;
        if (_t64 * _t31 + (_t65 * _t30 + (_t61 * _t58 + _t31)) > 0.0) {
            _t143 = _sp0 * _t90;
            _t144 = _sp0 * _t110;
            _t145 = _sp0 * _t72;
            _t146 = 0.5 * java.lang.Math.sqrt(_t93);
        } else {
            if (_t64 > Math.max(_t83, _t31)) {
                _t143 = 0.5 * java.lang.Math.sqrt(_t94);
                _t144 = _sp3 * _t68;
                _t145 = _sp3 * _t109;
                _t146 = _sp3 * _t90;
            } else {
                if (_t83 > _t31) {
                    _t143 = _sp1 * _t109;
                    _t144 = _sp1 * _t91;
                    _t145 = 0.5 * java.lang.Math.sqrt(_t97);
                    _t146 = _sp1 * _t72;
                } else {
                    _t143 = _sp2 * _t68;
                    _t144 = 0.5 * java.lang.Math.sqrt(_t98);
                    _t145 = _sp2 * _t91;
                    _t146 = _sp2 * _t110;
                }
            }
        }
        return lookAlong_lh_degenerate_sc9fd6f9f_3_mulAdd(_t143, _t144, _t145, _t146);
    }

    /**
     * Piece 4 of {@code lookAlong_lh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleQuat lookAlong_lh_degenerate_sc9fd6f9f_3_fma(double _t143, double _t144, double _t145, double _t146) {
        double _sfx0 = java.lang.Math.fma(this.x, _t146, this.w * _t143) + java.lang.Math.fma(this.y, _t144, -(this.z * _t145));
        double _sfx1 = java.lang.Math.fma(this.y, _t146, this.z * _t143) + java.lang.Math.fma(this.w, _t145, -this.x * _t144);
        double _sfx2 = java.lang.Math.fma(this.x, _t145, this.w * _t144) + java.lang.Math.fma(this.z, _t146, -(this.y * _t143));
        double _sfx3 = java.lang.Math.fma(this.w, _t146, -this.x * _t143) - java.lang.Math.fma(this.y, _t145, this.z * _t144);
        return new DoubleQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /**
     * Piece 4 of {@code lookAlong_lh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleQuat lookAlong_lh_degenerate_sc9fd6f9f_3_mulAdd(double _t143, double _t144, double _t145, double _t146) {
        double _el0 = this.x * _t146 + this.w * _t143 + (this.y * _t144 - this.z * _t145);
        double _el1 = this.y * _t146 + this.z * _t143 + (this.w * _t145 - this.x * _t144);
        double _el2 = this.x * _t145 + this.w * _t144 + (this.z * _t146 - this.y * _t143);
        double _el3 = this.w * _t146 - this.x * _t143 - (this.y * _t145 + this.z * _t144);
        return new DoubleQuat(_el0, _el1, _el2, _el3);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_rh_fma(Double3 dir, Double3 up) {
        double dirX = dir.x();
        double dirY = dir.y();
        double dirZ = dir.z();
        double upX = up.x();
        double upY = up.y();
        double upZ = up.z();
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        double _t25 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t26 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t27 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t34 = java.lang.Math.fma(dirY, _t25, -(dirZ * _t26));
        double _t35 = java.lang.Math.fma(dirX, _t26, -(dirY * _t27));
        double _t36 = java.lang.Math.fma(dirZ, _t27, -dirX * _t25);
        double _t41 = java.lang.Math.fma(_t35, _t35, java.lang.Math.fma(_t34, _t34, _t36 * _t36));
        if (!(_t41 > java.lang.Math.fma(java.lang.Math.fma(_t8, _t8, _t41), 1.0097419586828951E-28, 2.2250738585072014E-308) && _t41 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_rh_sbfc82748_1_fma(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t7), _t34, _t35, _t36, 1.0 / java.lang.Math.sqrt(_t41), -dirZ);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_rh_mulAdd(Double3 dir, Double3 up) {
        double dirX = dir.x();
        double dirY = dir.y();
        double dirZ = dir.z();
        double upX = up.x();
        double upY = up.y();
        double upZ = up.z();
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        double _t25 = upZ - dirZ * _sp0;
        double _t26 = upY - dirY * _sp0;
        double _t27 = upX - dirX * _sp0;
        double _t34 = dirY * _t25 - dirZ * _t26;
        double _t35 = dirX * _t26 - dirY * _t27;
        double _t36 = dirZ * _t27 - dirX * _t25;
        double _t41 = _t35 * _t35 + (_t34 * _t34 + _t36 * _t36);
        if (!(_t41 > (_t8 * _t8 + _t41) * 1.0097419586828951E-28 + 2.2250738585072014E-308 && _t41 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_rh_sbfc82748_1_mulAdd(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t7), _t34, _t35, _t36, 1.0 / java.lang.Math.sqrt(_t41), -dirZ);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_rh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        double _t25 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t26 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t27 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t34 = java.lang.Math.fma(dirY, _t25, -(dirZ * _t26));
        double _t35 = java.lang.Math.fma(dirX, _t26, -(dirY * _t27));
        double _t36 = java.lang.Math.fma(dirZ, _t27, -dirX * _t25);
        double _t41 = java.lang.Math.fma(_t35, _t35, java.lang.Math.fma(_t34, _t34, _t36 * _t36));
        if (!(_t41 > java.lang.Math.fma(java.lang.Math.fma(_t8, _t8, _t41), 1.0097419586828951E-28, 2.2250738585072014E-308) && _t41 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_rh_sbfc82748_1_fma(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t7), _t34, _t35, _t36, 1.0 / java.lang.Math.sqrt(_t41), -dirZ);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_rh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        double _t25 = upZ - dirZ * _sp0;
        double _t26 = upY - dirY * _sp0;
        double _t27 = upX - dirX * _sp0;
        double _t34 = dirY * _t25 - dirZ * _t26;
        double _t35 = dirX * _t26 - dirY * _t27;
        double _t36 = dirZ * _t27 - dirX * _t25;
        double _t41 = _t35 * _t35 + (_t34 * _t34 + _t36 * _t36);
        if (!(_t41 > (_t8 * _t8 + _t41) * 1.0097419586828951E-28 + 2.2250738585072014E-308 && _t41 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_rh_sbfc82748_1_mulAdd(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t7), _t34, _t35, _t36, 1.0 / java.lang.Math.sqrt(_t41), -dirZ);
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_rh_sbfc82748_1_fma(double dirX, double dirY, double dirZ, double _t13, double _t34, double _t35, double _t36, double _t45, double _t0) {
        double _t14 = dirX * _t13;
        double _t15 = dirZ * _t13;
        double _t16 = dirY * _t13;
        double _t17 = -_t15;
        double _t19 = -_t14;
        double _t20 = java.lang.Math.fma(dirZ, _t13, 1.0);
        double _t37 = -_t34;
        double _t46 = _t35 * _t45;
        double _t47 = _t34 * _t45;
        double _t48 = _t36 * _t45;
        double _t63 = java.lang.Math.fma(_t16, _t47, -(_t14 * _t48));
        double _t64 = java.lang.Math.fma(_t15, _t48, -_t16 * _t46);
        double _t76 = java.lang.Math.fma(_t34, _t45, java.lang.Math.fma(_t19, _t46, java.lang.Math.fma(_t15, _t47, _t20)));
        double _t79 = java.lang.Math.fma(_t14, _t46, java.lang.Math.fma(_t17, _t47, java.lang.Math.fma(_t37, _t45, _t20)));
        return lookAlong_rh_sbfc82748_2_fma(_t13, _t34, _t45, _t0, _t15, _t17, _t19, _t37, _t46, _t47, java.lang.Math.fma(dirX, _t13, _t46), java.lang.Math.fma(_t35, _t45, _t19), java.lang.Math.fma(_t14, _t46, -(_t15 * _t47)), java.lang.Math.fma(-dirY, _t13, _t63), -_t16 - _t63, java.lang.Math.fma(_t36, _t45, _t64), java.lang.Math.fma(-_t36, _t45, _t64), _t76, java.lang.Math.fma(_t14, _t46, java.lang.Math.fma(_t17, _t47, java.lang.Math.fma(_t34, _t45, java.lang.Math.fma(_t0, _t13, 1.0)))), 0.5 * (1.0 / java.lang.Math.sqrt(_t76)), _t79, 0.5 * (1.0 / java.lang.Math.sqrt(_t79)));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_rh_sbfc82748_1_mulAdd(double dirX, double dirY, double dirZ, double _t13, double _t34, double _t35, double _t36, double _t45, double _t0) {
        double _t14 = dirX * _t13;
        double _t15 = dirZ * _t13;
        double _t16 = dirY * _t13;
        double _t17 = -_t15;
        double _t19 = -_t14;
        double _t20 = dirZ * _t13 + 1.0;
        double _t37 = -_t34;
        double _t46 = _t35 * _t45;
        double _t47 = _t34 * _t45;
        double _t48 = _t36 * _t45;
        double _t63 = _t16 * _t47 - _t14 * _t48;
        double _t64 = _t15 * _t48 - _t16 * _t46;
        double _t76 = _t34 * _t45 + (_t19 * _t46 + (_t15 * _t47 + _t20));
        double _t79 = _t14 * _t46 + (_t17 * _t47 + (_t37 * _t45 + _t20));
        return lookAlong_rh_sbfc82748_2_mulAdd(_t13, _t34, _t45, _t0, _t15, _t17, _t19, _t37, _t46, _t47, dirX * _t13 + _t46, _t35 * _t45 + _t19, _t14 * _t46 - _t15 * _t47, _t63 - dirY * _t13, -_t16 - _t63, _t36 * _t45 + _t64, _t64 - _t36 * _t45, _t76, _t14 * _t46 + (_t17 * _t47 + (_t34 * _t45 + (_t0 * _t13 + 1.0))), 0.5 * (1.0 / java.lang.Math.sqrt(_t76)), _t79, 0.5 * (1.0 / java.lang.Math.sqrt(_t79)));
    }

    /**
     * Piece 3 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleQuat lookAlong_rh_sbfc82748_2_fma(double _t13, double _t34, double _t45, double _t0, double _t15, double _t17, double _t19, double _t37, double _t46, double _t47, double _t50, double _t54, double _t62, double _t68, double _t70, double _t72, double _t73, double _t76, double _t77, double _sp2, double _t79, double _sp4) {
        double _t83 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t19, _t46, java.lang.Math.fma(_t15, _t47, java.lang.Math.fma(_t37, _t45, 1.0))));
        double _sp1 = 0.5 * (1.0 / java.lang.Math.sqrt(_t77));
        double _sp3 = 0.5 * (1.0 / java.lang.Math.sqrt(_t83));
        double _t124, _t125, _t126, _t127;
        if (java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t34, _t45, _t62)) > 0.0) {
            _t124 = _sp1 * _t50;
            _t125 = 0.5 * java.lang.Math.sqrt(_t77);
            _t126 = _sp1 * _t70;
            _t127 = _sp1 * _t73;
        } else {
            if (_t47 > Math.max(_t62, _t17)) {
                _t124 = _sp2 * _t72;
                _t125 = _sp2 * _t70;
                _t126 = 0.5 * java.lang.Math.sqrt(_t76);
                _t127 = _sp2 * _t54;
            } else {
                if (_t62 > _t17) {
                    _t124 = 0.5 * java.lang.Math.sqrt(_t79);
                    _t125 = _sp4 * _t50;
                    _t126 = _sp4 * _t72;
                    _t127 = _sp4 * _t68;
                } else {
                    _t124 = _sp3 * _t68;
                    _t125 = _sp3 * _t73;
                    _t126 = _sp3 * _t54;
                    _t127 = 0.5 * java.lang.Math.sqrt(_t83);
                }
            }
        }
        return lookAlong_rh_sbfc82748_3_fma(_t124, _t125, _t126, _t127, java.lang.Math.fma(this.x, _t125, this.w * _t126) + java.lang.Math.fma(this.y, _t127, -(this.z * _t124)));
    }

    /**
     * Piece 3 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleQuat lookAlong_rh_sbfc82748_2_mulAdd(double _t13, double _t34, double _t45, double _t0, double _t15, double _t17, double _t19, double _t37, double _t46, double _t47, double _t50, double _t54, double _t62, double _t68, double _t70, double _t72, double _t73, double _t76, double _t77, double _sp2, double _t79, double _sp4) {
        double _t83 = _t0 * _t13 + (_t19 * _t46 + (_t15 * _t47 + (_t37 * _t45 + 1.0)));
        double _sp1 = 0.5 * (1.0 / java.lang.Math.sqrt(_t77));
        double _sp3 = 0.5 * (1.0 / java.lang.Math.sqrt(_t83));
        double _t124, _t125, _t126, _t127;
        if (_t0 * _t13 + (_t34 * _t45 + _t62) > 0.0) {
            _t124 = _sp1 * _t50;
            _t125 = 0.5 * java.lang.Math.sqrt(_t77);
            _t126 = _sp1 * _t70;
            _t127 = _sp1 * _t73;
        } else {
            if (_t47 > Math.max(_t62, _t17)) {
                _t124 = _sp2 * _t72;
                _t125 = _sp2 * _t70;
                _t126 = 0.5 * java.lang.Math.sqrt(_t76);
                _t127 = _sp2 * _t54;
            } else {
                if (_t62 > _t17) {
                    _t124 = 0.5 * java.lang.Math.sqrt(_t79);
                    _t125 = _sp4 * _t50;
                    _t126 = _sp4 * _t72;
                    _t127 = _sp4 * _t68;
                } else {
                    _t124 = _sp3 * _t68;
                    _t125 = _sp3 * _t73;
                    _t126 = _sp3 * _t54;
                    _t127 = 0.5 * java.lang.Math.sqrt(_t83);
                }
            }
        }
        return lookAlong_rh_sbfc82748_3_mulAdd(_t124, _t125, _t126, _t127, this.x * _t125 + this.w * _t126 + (this.y * _t127 - this.z * _t124));
    }

    /**
     * Piece 4 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleQuat lookAlong_rh_sbfc82748_3_fma(double _t124, double _t125, double _t126, double _t127, double _sfx0) {
        double _sfx1 = java.lang.Math.fma(this.y, _t125, this.z * _t126) + java.lang.Math.fma(this.w, _t124, -this.x * _t127);
        double _sfx2 = java.lang.Math.fma(this.x, _t124, this.w * _t127) + java.lang.Math.fma(this.z, _t125, -(this.y * _t126));
        double _sfx3 = java.lang.Math.fma(this.w, _t125, -this.x * _t126) - java.lang.Math.fma(this.y, _t124, this.z * _t127);
        return new DoubleQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /**
     * Piece 4 of {@code lookAlong_rh}, split to fit the inline budget. Shared by 2 identical
     * private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleQuat lookAlong_rh_sbfc82748_3_mulAdd(double _t124, double _t125, double _t126, double _t127, double _sfx0) {
        double _el1 = this.y * _t125 + this.z * _t126 + (this.w * _t124 - this.x * _t127);
        double _el2 = this.x * _t124 + this.w * _t127 + (this.z * _t125 - this.y * _t126);
        double _el3 = this.w * _t125 - this.x * _t126 - (this.y * _t124 + this.z * _t127);
        return new DoubleQuat(_sfx0, _el1, _el2, _el3);
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleQuat lookAlong_rh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t19 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        double _t20 = 1.0 / java.lang.Math.sqrt(_t19);
        double _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32;
        if (_t19 == 0.0) {
            _t24 = 0.0;
            _t25 = 0.0;
            _t26 = -1.0;
            _t27 = 0.0;
            _t28 = 1.0;
            _t29 = 0.0;
            _t30 = 0.0;
            _t31 = -1.0;
            _t32 = 0.0;
        } else {
            _t24 = _t9;
            _t25 = _t10;
            _t26 = _t8;
            _t27 = upX * _t1 * 1.0;
            _t28 = upY * _t1 * 1.0;
            _t29 = upZ * _t1 * 1.0;
            _t30 = _t20 * _t9;
            _t31 = _t20 * _t8;
            _t32 = _t20 * _t10;
        }
        double _t35 = -_t32;
        double _t36 = -_t31;
        double _t45, _t46, _t50;
        if (java.lang.Math.abs(_t30) > java.lang.Math.abs(_t31)) {
            _t45 = 0.0;
            _t46 = _t35;
            _t50 = _t30;
        } else {
            _t45 = _t32;
            _t46 = 0.0;
            _t50 = _t36;
        }
        return lookAlong_rh_degenerate_s50196d65_1_fma(_t19, _t27, _t28, _t29, _t30, _t31, _t32, _t35, _t36, 1.0 - _t31, 1.0 + _t31, detCold(_t24, _t25, _t27, _t28), detCold(_t26, _t24, _t29, _t27), detCold(_t25, _t26, _t28, _t29), _t45, _t46, _t50);
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleQuat lookAlong_rh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t19 = _t8 * _t8 + (_t9 * _t9 + _t10 * _t10);
        double _t20 = 1.0 / java.lang.Math.sqrt(_t19);
        double _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32;
        if (_t19 == 0.0) {
            _t24 = 0.0;
            _t25 = 0.0;
            _t26 = -1.0;
            _t27 = 0.0;
            _t28 = 1.0;
            _t29 = 0.0;
            _t30 = 0.0;
            _t31 = -1.0;
            _t32 = 0.0;
        } else {
            _t24 = _t9;
            _t25 = _t10;
            _t26 = _t8;
            _t27 = upX * _t1 * 1.0;
            _t28 = upY * _t1 * 1.0;
            _t29 = upZ * _t1 * 1.0;
            _t30 = _t20 * _t9;
            _t31 = _t20 * _t8;
            _t32 = _t20 * _t10;
        }
        double _t35 = -_t32;
        double _t36 = -_t31;
        double _t45, _t46, _t50;
        if (java.lang.Math.abs(_t30) > java.lang.Math.abs(_t31)) {
            _t45 = 0.0;
            _t46 = _t35;
            _t50 = _t30;
        } else {
            _t45 = _t32;
            _t46 = 0.0;
            _t50 = _t36;
        }
        return lookAlong_rh_degenerate_s50196d65_1_mulAdd(_t19, _t27, _t28, _t29, _t30, _t31, _t32, _t35, _t36, 1.0 - _t31, 1.0 + _t31, detCold(_t24, _t25, _t27, _t28), detCold(_t26, _t24, _t29, _t27), detCold(_t25, _t26, _t28, _t29), _t45, _t46, _t50);
    }

    /** Piece 2 of {@code lookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_rh_degenerate_s50196d65_1_fma(double _t19, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t35, double _t36, double _t38, double _t39, double _t41, double _t42, double _t43, double _t45, double _t46, double _t50) {
        double _t54 = java.lang.Math.fma(_t41, _t41, java.lang.Math.fma(_t42, _t42, _t43 * _t43));
        double _t57, _t58, _t59, _t61;
        if (_t54 <= _t19 * java.lang.Math.fma(_t29, _t29, java.lang.Math.fma(_t27, _t27, _t28 * _t28)) * 5.048709793414476E-29) {
            _t57 = _t45;
            _t58 = _t46;
            _t59 = _t50;
            _t61 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t45, _t45, java.lang.Math.fma(_t46, _t46, _t50 * _t50)));
        } else {
            _t57 = _t41;
            _t58 = _t43;
            _t59 = _t42;
            _t61 = 1.0 / java.lang.Math.sqrt(_t54);
        }
        double _t63 = _t61 * _t57;
        double _t64 = _t61 * _t58;
        double _t65 = -_t63;
        double _t66 = -_t64;
        double _t67 = _t61 * _t59;
        return lookAlong_rh_degenerate_s50196d65_2_fma(_t30, _t31, _t36, _t38, _t39, _t58, _t59, _t61, -_t61, _t63, _t64, _t65, _t66, java.lang.Math.fma(_t61, _t57, _t30), java.lang.Math.fma(_t61, _t57, -_t30), java.lang.Math.fma(_t63, _t30, -(_t64 * _t31)), java.lang.Math.fma(_t67, _t31, -(_t63 * _t32)), java.lang.Math.fma(_t66, _t32, java.lang.Math.fma(_t67, _t30, _t35)), java.lang.Math.fma(_t64, _t32, java.lang.Math.fma(_t67, -_t30, _t35)), java.lang.Math.fma(_t63, _t30, java.lang.Math.fma(_t66, _t31, java.lang.Math.fma(_t61, _t58, _t38))), java.lang.Math.fma(_t61, _t58, java.lang.Math.fma(_t65, _t30, java.lang.Math.fma(_t64, _t31, _t39))));
    }

    /** Piece 2 of {@code lookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_rh_degenerate_s50196d65_1_mulAdd(double _t19, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t35, double _t36, double _t38, double _t39, double _t41, double _t42, double _t43, double _t45, double _t46, double _t50) {
        double _t54 = _t41 * _t41 + (_t42 * _t42 + _t43 * _t43);
        double _t57, _t58, _t59, _t61;
        if (_t54 <= _t19 * (_t29 * _t29 + (_t27 * _t27 + _t28 * _t28)) * 5.048709793414476E-29) {
            _t57 = _t45;
            _t58 = _t46;
            _t59 = _t50;
            _t61 = 1.0 / java.lang.Math.sqrt(_t45 * _t45 + (_t46 * _t46 + _t50 * _t50));
        } else {
            _t57 = _t41;
            _t58 = _t43;
            _t59 = _t42;
            _t61 = 1.0 / java.lang.Math.sqrt(_t54);
        }
        double _t63 = _t61 * _t57;
        double _t64 = _t61 * _t58;
        double _t65 = -_t63;
        double _t66 = -_t64;
        double _t67 = _t61 * _t59;
        return lookAlong_rh_degenerate_s50196d65_2_mulAdd(_t30, _t31, _t36, _t38, _t39, _t58, _t59, _t61, -_t61, _t63, _t64, _t65, _t66, _t61 * _t57 + _t30, _t61 * _t57 - _t30, _t63 * _t30 - _t64 * _t31, _t67 * _t31 - _t63 * _t32, _t66 * _t32 + (_t67 * _t30 + _t35), _t64 * _t32 + (_t35 - _t67 * _t30), _t63 * _t30 + (_t66 * _t31 + (_t61 * _t58 + _t38)), _t61 * _t58 + (_t65 * _t30 + (_t64 * _t31 + _t39)));
    }

    /**
     * Piece 3 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleQuat lookAlong_rh_degenerate_s50196d65_2_fma(double _t30, double _t31, double _t36, double _t38, double _t39, double _t58, double _t59, double _t61, double _t62, double _t63, double _t64, double _t65, double _t66, double _t68, double _t70, double _t82, double _t87, double _t90, double _t91, double _t93, double _t94) {
        double _t97 = java.lang.Math.fma(_t63, _t30, java.lang.Math.fma(_t66, _t31, java.lang.Math.fma(_t62, _t58, _t39)));
        double _t98 = java.lang.Math.fma(_t65, _t30, java.lang.Math.fma(_t64, _t31, java.lang.Math.fma(_t62, _t58, _t38)));
        return lookAlong_rh_degenerate_s50196d65_3_fma(_t30, _t31, _t36, _t58, _t61, _t63, _t64, _t66, _t68, _t70, _t82, _t90, _t91, _t93, _t94, 0.5 * (1.0 / java.lang.Math.sqrt(_t94)), _t97, _t98, 0.5 * (1.0 / java.lang.Math.sqrt(_t93)), 0.5 * (1.0 / java.lang.Math.sqrt(_t97)), 0.5 * (1.0 / java.lang.Math.sqrt(_t98)), java.lang.Math.fma(_t61, _t59, _t87), java.lang.Math.fma(_t62, _t59, _t87));
    }

    /**
     * Piece 3 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleQuat lookAlong_rh_degenerate_s50196d65_2_mulAdd(double _t30, double _t31, double _t36, double _t38, double _t39, double _t58, double _t59, double _t61, double _t62, double _t63, double _t64, double _t65, double _t66, double _t68, double _t70, double _t82, double _t87, double _t90, double _t91, double _t93, double _t94) {
        double _t97 = _t63 * _t30 + (_t66 * _t31 + (_t62 * _t58 + _t39));
        double _t98 = _t65 * _t30 + (_t64 * _t31 + (_t62 * _t58 + _t38));
        return lookAlong_rh_degenerate_s50196d65_3_mulAdd(_t30, _t31, _t36, _t58, _t61, _t63, _t64, _t66, _t68, _t70, _t82, _t90, _t91, _t93, _t94, 0.5 * (1.0 / java.lang.Math.sqrt(_t94)), _t97, _t98, 0.5 * (1.0 / java.lang.Math.sqrt(_t93)), 0.5 * (1.0 / java.lang.Math.sqrt(_t97)), 0.5 * (1.0 / java.lang.Math.sqrt(_t98)), _t61 * _t59 + _t87, _t62 * _t59 + _t87);
    }

    /**
     * Piece 4 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleQuat lookAlong_rh_degenerate_s50196d65_3_fma(double _t30, double _t31, double _t36, double _t58, double _t61, double _t63, double _t64, double _t66, double _t68, double _t70, double _t82, double _t90, double _t91, double _t93, double _t94, double _sp1, double _t97, double _t98, double _sp0, double _sp3, double _sp2, double _t109, double _t110) {
        double _t143, _t144, _t145, _t146;
        if (java.lang.Math.fma(_t63, _t30, java.lang.Math.fma(_t66, _t31, java.lang.Math.fma(_t61, _t58, _t36))) > 0.0) {
            _t143 = _sp0 * _t68;
            _t144 = 0.5 * java.lang.Math.sqrt(_t93);
            _t145 = _sp0 * _t90;
            _t146 = _sp0 * _t110;
        } else {
            if (_t64 > Math.max(_t82, _t36)) {
                _t143 = _sp1 * _t109;
                _t144 = _sp1 * _t90;
                _t145 = 0.5 * java.lang.Math.sqrt(_t94);
                _t146 = _sp1 * _t70;
            } else {
                if (_t82 > _t36) {
                    _t143 = 0.5 * java.lang.Math.sqrt(_t97);
                    _t144 = _sp3 * _t68;
                    _t145 = _sp3 * _t109;
                    _t146 = _sp3 * _t91;
                } else {
                    _t143 = _sp2 * _t91;
                    _t144 = _sp2 * _t110;
                    _t145 = _sp2 * _t70;
                    _t146 = 0.5 * java.lang.Math.sqrt(_t98);
                }
            }
        }
        return lookAlong_rh_degenerate_s50196d65_4_fma(_t143, _t144, _t145, _t146, java.lang.Math.fma(this.x, _t144, this.w * _t145) + java.lang.Math.fma(this.y, _t146, -(this.z * _t143)), java.lang.Math.fma(this.y, _t144, this.z * _t145) + java.lang.Math.fma(this.w, _t143, -this.x * _t146), java.lang.Math.fma(this.x, _t143, this.w * _t146) + java.lang.Math.fma(this.z, _t144, -(this.y * _t145)));
    }

    /**
     * Piece 4 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleQuat lookAlong_rh_degenerate_s50196d65_3_mulAdd(double _t30, double _t31, double _t36, double _t58, double _t61, double _t63, double _t64, double _t66, double _t68, double _t70, double _t82, double _t90, double _t91, double _t93, double _t94, double _sp1, double _t97, double _t98, double _sp0, double _sp3, double _sp2, double _t109, double _t110) {
        double _t143, _t144, _t145, _t146;
        if (_t63 * _t30 + (_t66 * _t31 + (_t61 * _t58 + _t36)) > 0.0) {
            _t143 = _sp0 * _t68;
            _t144 = 0.5 * java.lang.Math.sqrt(_t93);
            _t145 = _sp0 * _t90;
            _t146 = _sp0 * _t110;
        } else {
            if (_t64 > Math.max(_t82, _t36)) {
                _t143 = _sp1 * _t109;
                _t144 = _sp1 * _t90;
                _t145 = 0.5 * java.lang.Math.sqrt(_t94);
                _t146 = _sp1 * _t70;
            } else {
                if (_t82 > _t36) {
                    _t143 = 0.5 * java.lang.Math.sqrt(_t97);
                    _t144 = _sp3 * _t68;
                    _t145 = _sp3 * _t109;
                    _t146 = _sp3 * _t91;
                } else {
                    _t143 = _sp2 * _t91;
                    _t144 = _sp2 * _t110;
                    _t145 = _sp2 * _t70;
                    _t146 = 0.5 * java.lang.Math.sqrt(_t98);
                }
            }
        }
        return lookAlong_rh_degenerate_s50196d65_4_mulAdd(_t143, _t144, _t145, _t146, this.x * _t144 + this.w * _t145 + (this.y * _t146 - this.z * _t143), this.y * _t144 + this.z * _t145 + (this.w * _t143 - this.x * _t146), this.x * _t143 + this.w * _t146 + (this.z * _t144 - this.y * _t145));
    }

    /**
     * Piece 5 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleQuat lookAlong_rh_degenerate_s50196d65_4_fma(double _t143, double _t144, double _t145, double _t146, double _sfx0, double _sfx1, double _sfx2) {
        double _sfx3 = java.lang.Math.fma(this.w, _t144, -this.x * _t145) - java.lang.Math.fma(this.y, _t143, this.z * _t146);
        return new DoubleQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /**
     * Piece 5 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleQuat lookAlong_rh_degenerate_s50196d65_4_mulAdd(double _t143, double _t144, double _t145, double _t146, double _sfx0, double _sfx1, double _sfx2) {
        double _el3 = this.w * _t144 - this.x * _t145 - (this.y * _t143 + this.z * _t146);
        return new DoubleQuat(_sfx0, _sfx1, _sfx2, _el3);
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
    public DoubleQuat lookAlong(Double3 dir, Double3 up, Handedness handedness) {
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
    public DoubleQuat lookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, Handedness handedness) {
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
    public DoubleQuat lookAlong(Double3 dir, Double3 up) { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dir, up) : lookAlong_rh_mulAdd(dir, up); }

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
    public DoubleQuat lookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ) : lookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ); }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_lh_fma(Double3 dir, Double3 up, double epsilon) {
        double dirX = dir.x();
        double dirY = dir.y();
        double dirZ = dir.z();
        double upX = up.x();
        double upY = up.y();
        double upZ = up.z();
        double _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t25 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t32 = java.lang.Math.fma(dirZ, _t23, -dirY * _t24);
        double _t33 = java.lang.Math.fma(dirY, _t25, -(dirX * _t23));
        double _t34 = java.lang.Math.fma(dirX, _t24, -(dirZ * _t25));
        double _t39 = java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t32 * _t32));
        if (!(_t39 > java.lang.Math.fma(epsilon + 5.048709793414476E-29, java.lang.Math.fma(_t7, _t7, _t39), 2.2250738585072014E-308))) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_lh_s9084cd75_1_fma(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t6), _t32, _t33, _t34, _t39);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_lh_mulAdd(Double3 dir, Double3 up, double epsilon) {
        double dirX = dir.x();
        double dirY = dir.y();
        double dirZ = dir.z();
        double upX = up.x();
        double upY = up.y();
        double upZ = up.z();
        double _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t23 = upY - dirY * _sp0;
        double _t24 = upZ - dirZ * _sp0;
        double _t25 = upX - dirX * _sp0;
        double _t32 = dirZ * _t23 - dirY * _t24;
        double _t33 = dirY * _t25 - dirX * _t23;
        double _t34 = dirX * _t24 - dirZ * _t25;
        double _t39 = _t33 * _t33 + (_t34 * _t34 + _t32 * _t32);
        if (!(_t39 > (epsilon + 5.048709793414476E-29) * (_t7 * _t7 + _t39) + 2.2250738585072014E-308)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_lh_s9084cd75_1_mulAdd(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t6), _t32, _t33, _t34, _t39);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_lh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t25 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t32 = java.lang.Math.fma(dirZ, _t23, -dirY * _t24);
        double _t33 = java.lang.Math.fma(dirY, _t25, -(dirX * _t23));
        double _t34 = java.lang.Math.fma(dirX, _t24, -(dirZ * _t25));
        double _t39 = java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t32 * _t32));
        if (!(_t39 > java.lang.Math.fma(epsilon + 5.048709793414476E-29, java.lang.Math.fma(_t7, _t7, _t39), 2.2250738585072014E-308))) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_lh_s9084cd75_1_fma(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t6), _t32, _t33, _t34, _t39);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_lh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t23 = upY - dirY * _sp0;
        double _t24 = upZ - dirZ * _sp0;
        double _t25 = upX - dirX * _sp0;
        double _t32 = dirZ * _t23 - dirY * _t24;
        double _t33 = dirY * _t25 - dirX * _t23;
        double _t34 = dirX * _t24 - dirZ * _t25;
        double _t39 = _t33 * _t33 + (_t34 * _t34 + _t32 * _t32);
        if (!(_t39 > (epsilon + 5.048709793414476E-29) * (_t7 * _t7 + _t39) + 2.2250738585072014E-308)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_lh_s9084cd75_1_mulAdd(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t6), _t32, _t33, _t34, _t39);
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_lh_s9084cd75_1_fma(double dirX, double dirY, double dirZ, double _t12, double _t32, double _t33, double _t34, double _t39) {
        double _t43 = 1.0 / java.lang.Math.sqrt(_t39);
        double _t1 = -dirZ;
        double _t13 = dirZ * _t12;
        double _t14 = dirX * _t12;
        double _t15 = dirY * _t12;
        double _t16 = -_t14;
        double _t18 = -_t13;
        double _t44 = _t32 * _t43;
        double _t45 = _t33 * _t43;
        double _t46 = _t34 * _t43;
        double _t47 = java.lang.Math.fma(-_t32, _t43, 1.0);
        double _t62 = java.lang.Math.fma(_t14, _t46, -(_t15 * _t44));
        double _t63 = java.lang.Math.fma(_t15, _t45, -(_t13 * _t46));
        double _t75 = java.lang.Math.fma(_t13, _t44, java.lang.Math.fma(_t16, _t45, java.lang.Math.fma(_t32, _t43, java.lang.Math.fma(dirZ, _t12, 1.0))));
        double _t77 = java.lang.Math.fma(_t32, _t43, java.lang.Math.fma(_t18, _t44, java.lang.Math.fma(_t14, _t45, java.lang.Math.fma(_t1, _t12, 1.0))));
        return lookAlong_lh_s9084cd75_2_fma(dirZ, _t12, _t32, _t43, _t1, _t13, _t16, _t44, _t45, _t47, java.lang.Math.fma(dirX, _t12, _t45), java.lang.Math.fma(_t33, _t43, _t16), java.lang.Math.fma(_t13, _t44, -(_t14 * _t45)), java.lang.Math.fma(dirY, _t12, _t62), java.lang.Math.fma(dirY, _t12, -_t62), java.lang.Math.fma(_t34, _t43, _t63), java.lang.Math.fma(-_t34, _t43, _t63), _t75, _t77, java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(_t18, _t44, java.lang.Math.fma(_t14, _t45, _t47))), 0.5 * (1.0 / java.lang.Math.sqrt(_t75)), 0.5 * (1.0 / java.lang.Math.sqrt(_t77)));
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_lh_s9084cd75_1_mulAdd(double dirX, double dirY, double dirZ, double _t12, double _t32, double _t33, double _t34, double _t39) {
        double _t43 = 1.0 / java.lang.Math.sqrt(_t39);
        double _t1 = -dirZ;
        double _t13 = dirZ * _t12;
        double _t14 = dirX * _t12;
        double _t15 = dirY * _t12;
        double _t16 = -_t14;
        double _t18 = -_t13;
        double _t44 = _t32 * _t43;
        double _t45 = _t33 * _t43;
        double _t46 = _t34 * _t43;
        double _t47 = 1.0 - _t32 * _t43;
        double _t62 = _t14 * _t46 - _t15 * _t44;
        double _t63 = _t15 * _t45 - _t13 * _t46;
        double _t75 = _t13 * _t44 + (_t16 * _t45 + (_t32 * _t43 + (dirZ * _t12 + 1.0)));
        double _t77 = _t32 * _t43 + (_t18 * _t44 + (_t14 * _t45 + (_t1 * _t12 + 1.0)));
        return lookAlong_lh_s9084cd75_2_mulAdd(dirZ, _t12, _t32, _t43, _t1, _t13, _t16, _t44, _t45, _t47, dirX * _t12 + _t45, _t33 * _t43 + _t16, _t13 * _t44 - _t14 * _t45, dirY * _t12 + _t62, dirY * _t12 - _t62, _t34 * _t43 + _t63, _t63 - _t34 * _t43, _t75, _t77, dirZ * _t12 + (_t18 * _t44 + (_t14 * _t45 + _t47)), 0.5 * (1.0 / java.lang.Math.sqrt(_t75)), 0.5 * (1.0 / java.lang.Math.sqrt(_t77)));
    }

    /** Piece 3 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_lh_s9084cd75_2_fma(double dirZ, double _t12, double _t32, double _t43, double _t1, double _t13, double _t16, double _t44, double _t45, double _t47, double _t48, double _t52, double _t60, double _t66, double _t68, double _t71, double _t72, double _t75, double _t77, double _t78, double _sp1, double _sp4) {
        double _t81 = java.lang.Math.fma(_t13, _t44, java.lang.Math.fma(_t16, _t45, java.lang.Math.fma(_t1, _t12, _t47)));
        double _sp3 = 0.5 * (1.0 / java.lang.Math.sqrt(_t78));
        double _sp2 = 0.5 * (1.0 / java.lang.Math.sqrt(_t81));
        double _t123, _t124, _t125, _t126;
        if (java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(_t32, _t43, _t60)) > 0.0) {
            _t123 = _sp1 * _t68;
            _t124 = _sp1 * _t72;
            _t125 = _sp1 * _t52;
            _t126 = 0.5 * java.lang.Math.sqrt(_t75);
        } else {
            if (_t44 > Math.max(_t60, _t13)) {
                _t123 = 0.5 * java.lang.Math.sqrt(_t77);
                _t124 = _sp4 * _t48;
                _t125 = _sp4 * _t71;
                _t126 = _sp4 * _t68;
            } else {
                if (_t60 > _t13) {
                    _t123 = _sp2 * _t71;
                    _t124 = _sp2 * _t66;
                    _t125 = 0.5 * java.lang.Math.sqrt(_t81);
                    _t126 = _sp2 * _t52;
                } else {
                    _t123 = _sp3 * _t48;
                    _t124 = 0.5 * java.lang.Math.sqrt(_t78);
                    _t125 = _sp3 * _t66;
                    _t126 = _sp3 * _t72;
                }
            }
        }
        return lookAlong_lh_sd9f2f6ce_3_fma(_t123, _t124, _t125, _t126, java.lang.Math.fma(this.x, _t126, this.w * _t123) + java.lang.Math.fma(this.y, _t124, -(this.z * _t125)), java.lang.Math.fma(this.y, _t126, this.z * _t123) + java.lang.Math.fma(this.w, _t125, -this.x * _t124));
    }

    /** Piece 3 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_lh_s9084cd75_2_mulAdd(double dirZ, double _t12, double _t32, double _t43, double _t1, double _t13, double _t16, double _t44, double _t45, double _t47, double _t48, double _t52, double _t60, double _t66, double _t68, double _t71, double _t72, double _t75, double _t77, double _t78, double _sp1, double _sp4) {
        double _t81 = _t13 * _t44 + (_t16 * _t45 + (_t1 * _t12 + _t47));
        double _sp3 = 0.5 * (1.0 / java.lang.Math.sqrt(_t78));
        double _sp2 = 0.5 * (1.0 / java.lang.Math.sqrt(_t81));
        double _t123, _t124, _t125, _t126;
        if (dirZ * _t12 + (_t32 * _t43 + _t60) > 0.0) {
            _t123 = _sp1 * _t68;
            _t124 = _sp1 * _t72;
            _t125 = _sp1 * _t52;
            _t126 = 0.5 * java.lang.Math.sqrt(_t75);
        } else {
            if (_t44 > Math.max(_t60, _t13)) {
                _t123 = 0.5 * java.lang.Math.sqrt(_t77);
                _t124 = _sp4 * _t48;
                _t125 = _sp4 * _t71;
                _t126 = _sp4 * _t68;
            } else {
                if (_t60 > _t13) {
                    _t123 = _sp2 * _t71;
                    _t124 = _sp2 * _t66;
                    _t125 = 0.5 * java.lang.Math.sqrt(_t81);
                    _t126 = _sp2 * _t52;
                } else {
                    _t123 = _sp3 * _t48;
                    _t124 = 0.5 * java.lang.Math.sqrt(_t78);
                    _t125 = _sp3 * _t66;
                    _t126 = _sp3 * _t72;
                }
            }
        }
        return lookAlong_lh_sd9f2f6ce_3_mulAdd(_t123, _t124, _t125, _t126, this.x * _t126 + this.w * _t123 + (this.y * _t124 - this.z * _t125), this.y * _t126 + this.z * _t123 + (this.w * _t125 - this.x * _t124));
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleQuat lookAlong_lh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t19 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        double _t20 = 1.0 / java.lang.Math.sqrt(_t19);
        double _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32;
        if (_t19 == 0.0) {
            _t24 = 0.0;
            _t25 = 0.0;
            _t26 = 1.0;
            _t27 = 0.0;
            _t28 = 1.0;
            _t29 = 0.0;
            _t30 = 0.0;
            _t31 = 1.0;
            _t32 = 0.0;
        } else {
            _t24 = _t9;
            _t25 = _t10;
            _t26 = _t8;
            _t27 = upX * _t1 * 1.0;
            _t28 = upY * _t1 * 1.0;
            _t29 = upZ * _t1 * 1.0;
            _t30 = _t20 * _t9;
            _t31 = _t20 * _t8;
            _t32 = _t20 * _t10;
        }
        double _t41 = detCold(_t27, _t28, _t24, _t25);
        double _t42 = detCold(_t29, _t27, _t26, _t24);
        double _t43 = detCold(_t28, _t29, _t25, _t26);
        double _t45, _t46, _t50;
        if (java.lang.Math.abs(_t30) > java.lang.Math.abs(_t31)) {
            _t45 = 0.0;
            _t46 = -_t32;
            _t50 = _t30;
        } else {
            _t45 = _t32;
            _t46 = 0.0;
            _t50 = -_t31;
        }
        return lookAlong_lh_degenerate_s18e2215c_1_fma(epsilon, _t19, _t27, _t28, _t29, _t30, _t31, _t32, 1.0 + _t31, 1.0 - _t31, _t41, _t42, _t43, _t45, _t46, _t50, java.lang.Math.fma(_t41, _t41, java.lang.Math.fma(_t42, _t42, _t43 * _t43)));
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleQuat lookAlong_lh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t19 = _t8 * _t8 + (_t9 * _t9 + _t10 * _t10);
        double _t20 = 1.0 / java.lang.Math.sqrt(_t19);
        double _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32;
        if (_t19 == 0.0) {
            _t24 = 0.0;
            _t25 = 0.0;
            _t26 = 1.0;
            _t27 = 0.0;
            _t28 = 1.0;
            _t29 = 0.0;
            _t30 = 0.0;
            _t31 = 1.0;
            _t32 = 0.0;
        } else {
            _t24 = _t9;
            _t25 = _t10;
            _t26 = _t8;
            _t27 = upX * _t1 * 1.0;
            _t28 = upY * _t1 * 1.0;
            _t29 = upZ * _t1 * 1.0;
            _t30 = _t20 * _t9;
            _t31 = _t20 * _t8;
            _t32 = _t20 * _t10;
        }
        double _t41 = detCold(_t27, _t28, _t24, _t25);
        double _t42 = detCold(_t29, _t27, _t26, _t24);
        double _t43 = detCold(_t28, _t29, _t25, _t26);
        double _t45, _t46, _t50;
        if (java.lang.Math.abs(_t30) > java.lang.Math.abs(_t31)) {
            _t45 = 0.0;
            _t46 = -_t32;
            _t50 = _t30;
        } else {
            _t45 = _t32;
            _t46 = 0.0;
            _t50 = -_t31;
        }
        return lookAlong_lh_degenerate_s18e2215c_1_mulAdd(epsilon, _t19, _t27, _t28, _t29, _t30, _t31, _t32, 1.0 + _t31, 1.0 - _t31, _t41, _t42, _t43, _t45, _t46, _t50, _t41 * _t41 + (_t42 * _t42 + _t43 * _t43));
    }

    /** Piece 2 of {@code lookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_lh_degenerate_s18e2215c_1_fma(double epsilon, double _t19, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t38, double _t39, double _t41, double _t42, double _t43, double _t45, double _t46, double _t50, double _t54) {
        double _t57, _t58, _t59, _t61;
        if (_t54 <= epsilon * _t19 * java.lang.Math.fma(_t29, _t29, java.lang.Math.fma(_t27, _t27, _t28 * _t28))) {
            _t57 = _t45;
            _t58 = _t46;
            _t59 = _t50;
            _t61 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t45, _t45, java.lang.Math.fma(_t46, _t46, _t50 * _t50)));
        } else {
            _t57 = _t41;
            _t58 = _t43;
            _t59 = _t42;
            _t61 = 1.0 / java.lang.Math.sqrt(_t54);
        }
        double _t63 = _t61 * _t57;
        double _t64 = _t61 * _t58;
        double _t65 = -_t63;
        double _t66 = -_t64;
        double _t67 = _t61 * _t59;
        double _t94 = java.lang.Math.fma(_t61, _t58, java.lang.Math.fma(_t66, _t31, java.lang.Math.fma(_t63, _t30, _t39)));
        return lookAlong_lh_degenerate_sc9fd6f9f_2_fma(_t30, _t31, _t38, _t39, _t58, _t59, _t61, -_t61, _t63, _t64, _t65, _t66, java.lang.Math.fma(_t61, _t57, _t30), java.lang.Math.fma(_t61, _t57, -_t30), java.lang.Math.fma(_t64, _t31, -(_t63 * _t30)), java.lang.Math.fma(_t63, _t32, -(_t67 * _t31)), java.lang.Math.fma(_t67, -_t30, java.lang.Math.fma(_t64, _t32, _t32)), java.lang.Math.fma(_t67, _t30, java.lang.Math.fma(_t66, _t32, _t32)), java.lang.Math.fma(_t64, _t31, java.lang.Math.fma(_t65, _t30, java.lang.Math.fma(_t61, _t58, _t38))), _t94, 0.5 * (1.0 / java.lang.Math.sqrt(_t94)));
    }

    /** Piece 2 of {@code lookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_lh_degenerate_s18e2215c_1_mulAdd(double epsilon, double _t19, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t38, double _t39, double _t41, double _t42, double _t43, double _t45, double _t46, double _t50, double _t54) {
        double _t57, _t58, _t59, _t61;
        if (_t54 <= epsilon * _t19 * (_t29 * _t29 + (_t27 * _t27 + _t28 * _t28))) {
            _t57 = _t45;
            _t58 = _t46;
            _t59 = _t50;
            _t61 = 1.0 / java.lang.Math.sqrt(_t45 * _t45 + (_t46 * _t46 + _t50 * _t50));
        } else {
            _t57 = _t41;
            _t58 = _t43;
            _t59 = _t42;
            _t61 = 1.0 / java.lang.Math.sqrt(_t54);
        }
        double _t63 = _t61 * _t57;
        double _t64 = _t61 * _t58;
        double _t65 = -_t63;
        double _t66 = -_t64;
        double _t67 = _t61 * _t59;
        double _t94 = _t61 * _t58 + (_t66 * _t31 + (_t63 * _t30 + _t39));
        return lookAlong_lh_degenerate_sc9fd6f9f_2_mulAdd(_t30, _t31, _t38, _t39, _t58, _t59, _t61, -_t61, _t63, _t64, _t65, _t66, _t61 * _t57 + _t30, _t61 * _t57 - _t30, _t64 * _t31 - _t63 * _t30, _t63 * _t32 - _t67 * _t31, _t64 * _t32 + _t32 - _t67 * _t30, _t67 * _t30 + (_t66 * _t32 + _t32), _t64 * _t31 + (_t65 * _t30 + (_t61 * _t58 + _t38)), _t94, 0.5 * (1.0 / java.lang.Math.sqrt(_t94)));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_rh_fma(Double3 dir, Double3 up, double epsilon) {
        double dirX = dir.x();
        double dirY = dir.y();
        double dirZ = dir.z();
        double upX = up.x();
        double upY = up.y();
        double upZ = up.z();
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t25 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t26 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t27 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t34 = java.lang.Math.fma(dirY, _t25, -(dirZ * _t26));
        double _t35 = java.lang.Math.fma(dirX, _t26, -(dirY * _t27));
        double _t36 = java.lang.Math.fma(dirZ, _t27, -dirX * _t25);
        double _t41 = java.lang.Math.fma(_t35, _t35, java.lang.Math.fma(_t34, _t34, _t36 * _t36));
        if (!(_t41 > java.lang.Math.fma(epsilon + 5.048709793414476E-29, java.lang.Math.fma(_t8, _t8, _t41), 2.2250738585072014E-308))) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_rh_sb232829b_1_fma(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t7), _t34, _t35, _t36, _t41);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_rh_mulAdd(Double3 dir, Double3 up, double epsilon) {
        double dirX = dir.x();
        double dirY = dir.y();
        double dirZ = dir.z();
        double upX = up.x();
        double upY = up.y();
        double upZ = up.z();
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t25 = upZ - dirZ * _sp0;
        double _t26 = upY - dirY * _sp0;
        double _t27 = upX - dirX * _sp0;
        double _t34 = dirY * _t25 - dirZ * _t26;
        double _t35 = dirX * _t26 - dirY * _t27;
        double _t36 = dirZ * _t27 - dirX * _t25;
        double _t41 = _t35 * _t35 + (_t34 * _t34 + _t36 * _t36);
        if (!(_t41 > (epsilon + 5.048709793414476E-29) * (_t8 * _t8 + _t41) + 2.2250738585072014E-308)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_rh_sb232829b_1_mulAdd(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t7), _t34, _t35, _t36, _t41);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_rh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t25 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t26 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t27 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t34 = java.lang.Math.fma(dirY, _t25, -(dirZ * _t26));
        double _t35 = java.lang.Math.fma(dirX, _t26, -(dirY * _t27));
        double _t36 = java.lang.Math.fma(dirZ, _t27, -dirX * _t25);
        double _t41 = java.lang.Math.fma(_t35, _t35, java.lang.Math.fma(_t34, _t34, _t36 * _t36));
        if (!(_t41 > java.lang.Math.fma(epsilon + 5.048709793414476E-29, java.lang.Math.fma(_t8, _t8, _t41), 2.2250738585072014E-308))) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_rh_sb232829b_1_fma(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t7), _t34, _t35, _t36, _t41);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleQuat lookAlong_rh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t25 = upZ - dirZ * _sp0;
        double _t26 = upY - dirY * _sp0;
        double _t27 = upX - dirX * _sp0;
        double _t34 = dirY * _t25 - dirZ * _t26;
        double _t35 = dirX * _t26 - dirY * _t27;
        double _t36 = dirZ * _t27 - dirX * _t25;
        double _t41 = _t35 * _t35 + (_t34 * _t34 + _t36 * _t36);
        if (!(_t41 > (epsilon + 5.048709793414476E-29) * (_t8 * _t8 + _t41) + 2.2250738585072014E-308)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return lookAlong_rh_sb232829b_1_mulAdd(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t7), _t34, _t35, _t36, _t41);
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_rh_sb232829b_1_fma(double dirX, double dirY, double dirZ, double _t13, double _t34, double _t35, double _t36, double _t41) {
        double _t45 = 1.0 / java.lang.Math.sqrt(_t41);
        double _t0 = -dirZ;
        double _t14 = dirX * _t13;
        double _t15 = dirZ * _t13;
        double _t16 = dirY * _t13;
        double _t17 = -_t15;
        double _t19 = -_t14;
        double _t20 = java.lang.Math.fma(dirZ, _t13, 1.0);
        double _t37 = -_t34;
        double _t46 = _t35 * _t45;
        double _t47 = _t34 * _t45;
        double _t48 = _t36 * _t45;
        double _t63 = java.lang.Math.fma(_t16, _t47, -(_t14 * _t48));
        double _t64 = java.lang.Math.fma(_t15, _t48, -_t16 * _t46);
        double _t76 = java.lang.Math.fma(_t34, _t45, java.lang.Math.fma(_t19, _t46, java.lang.Math.fma(_t15, _t47, _t20)));
        double _t79 = java.lang.Math.fma(_t14, _t46, java.lang.Math.fma(_t17, _t47, java.lang.Math.fma(_t37, _t45, _t20)));
        return lookAlong_rh_sbfc82748_2_fma(_t13, _t34, _t45, _t0, _t15, _t17, _t19, _t37, _t46, _t47, java.lang.Math.fma(dirX, _t13, _t46), java.lang.Math.fma(_t35, _t45, _t19), java.lang.Math.fma(_t14, _t46, -(_t15 * _t47)), java.lang.Math.fma(-dirY, _t13, _t63), -_t16 - _t63, java.lang.Math.fma(_t36, _t45, _t64), java.lang.Math.fma(-_t36, _t45, _t64), _t76, java.lang.Math.fma(_t14, _t46, java.lang.Math.fma(_t17, _t47, java.lang.Math.fma(_t34, _t45, java.lang.Math.fma(_t0, _t13, 1.0)))), 0.5 * (1.0 / java.lang.Math.sqrt(_t76)), _t79, 0.5 * (1.0 / java.lang.Math.sqrt(_t79)));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_rh_sb232829b_1_mulAdd(double dirX, double dirY, double dirZ, double _t13, double _t34, double _t35, double _t36, double _t41) {
        double _t45 = 1.0 / java.lang.Math.sqrt(_t41);
        double _t0 = -dirZ;
        double _t14 = dirX * _t13;
        double _t15 = dirZ * _t13;
        double _t16 = dirY * _t13;
        double _t17 = -_t15;
        double _t19 = -_t14;
        double _t20 = dirZ * _t13 + 1.0;
        double _t37 = -_t34;
        double _t46 = _t35 * _t45;
        double _t47 = _t34 * _t45;
        double _t48 = _t36 * _t45;
        double _t63 = _t16 * _t47 - _t14 * _t48;
        double _t64 = _t15 * _t48 - _t16 * _t46;
        double _t76 = _t34 * _t45 + (_t19 * _t46 + (_t15 * _t47 + _t20));
        double _t79 = _t14 * _t46 + (_t17 * _t47 + (_t37 * _t45 + _t20));
        return lookAlong_rh_sbfc82748_2_mulAdd(_t13, _t34, _t45, _t0, _t15, _t17, _t19, _t37, _t46, _t47, dirX * _t13 + _t46, _t35 * _t45 + _t19, _t14 * _t46 - _t15 * _t47, _t63 - dirY * _t13, -_t16 - _t63, _t36 * _t45 + _t64, _t64 - _t36 * _t45, _t76, _t14 * _t46 + (_t17 * _t47 + (_t34 * _t45 + (_t0 * _t13 + 1.0))), 0.5 * (1.0 / java.lang.Math.sqrt(_t76)), _t79, 0.5 * (1.0 / java.lang.Math.sqrt(_t79)));
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleQuat lookAlong_rh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t19 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        double _t20 = 1.0 / java.lang.Math.sqrt(_t19);
        double _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32;
        if (_t19 == 0.0) {
            _t24 = 0.0;
            _t25 = 0.0;
            _t26 = -1.0;
            _t27 = 0.0;
            _t28 = 1.0;
            _t29 = 0.0;
            _t30 = 0.0;
            _t31 = -1.0;
            _t32 = 0.0;
        } else {
            _t24 = _t9;
            _t25 = _t10;
            _t26 = _t8;
            _t27 = upX * _t1 * 1.0;
            _t28 = upY * _t1 * 1.0;
            _t29 = upZ * _t1 * 1.0;
            _t30 = _t20 * _t9;
            _t31 = _t20 * _t8;
            _t32 = _t20 * _t10;
        }
        double _t35 = -_t32;
        double _t36 = -_t31;
        double _t45, _t46, _t50;
        if (java.lang.Math.abs(_t30) > java.lang.Math.abs(_t31)) {
            _t45 = 0.0;
            _t46 = _t35;
            _t50 = _t30;
        } else {
            _t45 = _t32;
            _t46 = 0.0;
            _t50 = _t36;
        }
        return lookAlong_rh_degenerate_se8f60756_1_fma(epsilon, _t19, _t27, _t28, _t29, _t30, _t31, _t32, _t35, _t36, 1.0 - _t31, 1.0 + _t31, detCold(_t24, _t25, _t27, _t28), detCold(_t26, _t24, _t29, _t27), detCold(_t25, _t26, _t28, _t29), _t45, _t46, _t50);
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleQuat lookAlong_rh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t19 = _t8 * _t8 + (_t9 * _t9 + _t10 * _t10);
        double _t20 = 1.0 / java.lang.Math.sqrt(_t19);
        double _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32;
        if (_t19 == 0.0) {
            _t24 = 0.0;
            _t25 = 0.0;
            _t26 = -1.0;
            _t27 = 0.0;
            _t28 = 1.0;
            _t29 = 0.0;
            _t30 = 0.0;
            _t31 = -1.0;
            _t32 = 0.0;
        } else {
            _t24 = _t9;
            _t25 = _t10;
            _t26 = _t8;
            _t27 = upX * _t1 * 1.0;
            _t28 = upY * _t1 * 1.0;
            _t29 = upZ * _t1 * 1.0;
            _t30 = _t20 * _t9;
            _t31 = _t20 * _t8;
            _t32 = _t20 * _t10;
        }
        double _t35 = -_t32;
        double _t36 = -_t31;
        double _t45, _t46, _t50;
        if (java.lang.Math.abs(_t30) > java.lang.Math.abs(_t31)) {
            _t45 = 0.0;
            _t46 = _t35;
            _t50 = _t30;
        } else {
            _t45 = _t32;
            _t46 = 0.0;
            _t50 = _t36;
        }
        return lookAlong_rh_degenerate_se8f60756_1_mulAdd(epsilon, _t19, _t27, _t28, _t29, _t30, _t31, _t32, _t35, _t36, 1.0 - _t31, 1.0 + _t31, detCold(_t24, _t25, _t27, _t28), detCold(_t26, _t24, _t29, _t27), detCold(_t25, _t26, _t28, _t29), _t45, _t46, _t50);
    }

    /** Piece 2 of {@code lookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_rh_degenerate_se8f60756_1_fma(double epsilon, double _t19, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t35, double _t36, double _t38, double _t39, double _t41, double _t42, double _t43, double _t45, double _t46, double _t50) {
        double _t54 = java.lang.Math.fma(_t41, _t41, java.lang.Math.fma(_t42, _t42, _t43 * _t43));
        double _t57, _t58, _t59, _t61;
        if (_t54 <= epsilon * _t19 * java.lang.Math.fma(_t29, _t29, java.lang.Math.fma(_t27, _t27, _t28 * _t28))) {
            _t57 = _t45;
            _t58 = _t46;
            _t59 = _t50;
            _t61 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t45, _t45, java.lang.Math.fma(_t46, _t46, _t50 * _t50)));
        } else {
            _t57 = _t41;
            _t58 = _t43;
            _t59 = _t42;
            _t61 = 1.0 / java.lang.Math.sqrt(_t54);
        }
        double _t63 = _t61 * _t57;
        double _t64 = _t61 * _t58;
        double _t65 = -_t63;
        double _t66 = -_t64;
        double _t67 = _t61 * _t59;
        return lookAlong_rh_degenerate_s50196d65_2_fma(_t30, _t31, _t36, _t38, _t39, _t58, _t59, _t61, -_t61, _t63, _t64, _t65, _t66, java.lang.Math.fma(_t61, _t57, _t30), java.lang.Math.fma(_t61, _t57, -_t30), java.lang.Math.fma(_t63, _t30, -(_t64 * _t31)), java.lang.Math.fma(_t67, _t31, -(_t63 * _t32)), java.lang.Math.fma(_t66, _t32, java.lang.Math.fma(_t67, _t30, _t35)), java.lang.Math.fma(_t64, _t32, java.lang.Math.fma(_t67, -_t30, _t35)), java.lang.Math.fma(_t63, _t30, java.lang.Math.fma(_t66, _t31, java.lang.Math.fma(_t61, _t58, _t38))), java.lang.Math.fma(_t61, _t58, java.lang.Math.fma(_t65, _t30, java.lang.Math.fma(_t64, _t31, _t39))));
    }

    /** Piece 2 of {@code lookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleQuat lookAlong_rh_degenerate_se8f60756_1_mulAdd(double epsilon, double _t19, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t35, double _t36, double _t38, double _t39, double _t41, double _t42, double _t43, double _t45, double _t46, double _t50) {
        double _t54 = _t41 * _t41 + (_t42 * _t42 + _t43 * _t43);
        double _t57, _t58, _t59, _t61;
        if (_t54 <= epsilon * _t19 * (_t29 * _t29 + (_t27 * _t27 + _t28 * _t28))) {
            _t57 = _t45;
            _t58 = _t46;
            _t59 = _t50;
            _t61 = 1.0 / java.lang.Math.sqrt(_t45 * _t45 + (_t46 * _t46 + _t50 * _t50));
        } else {
            _t57 = _t41;
            _t58 = _t43;
            _t59 = _t42;
            _t61 = 1.0 / java.lang.Math.sqrt(_t54);
        }
        double _t63 = _t61 * _t57;
        double _t64 = _t61 * _t58;
        double _t65 = -_t63;
        double _t66 = -_t64;
        double _t67 = _t61 * _t59;
        return lookAlong_rh_degenerate_s50196d65_2_mulAdd(_t30, _t31, _t36, _t38, _t39, _t58, _t59, _t61, -_t61, _t63, _t64, _t65, _t66, _t61 * _t57 + _t30, _t61 * _t57 - _t30, _t63 * _t30 - _t64 * _t31, _t67 * _t31 - _t63 * _t32, _t66 * _t32 + (_t67 * _t30 + _t35), _t64 * _t32 + (_t35 - _t67 * _t30), _t63 * _t30 + (_t66 * _t31 + (_t61 * _t58 + _t38)), _t61 * _t58 + (_t65 * _t30 + (_t64 * _t31 + _t39)));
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
     * @return the resulting quaternion
     */
    public DoubleQuat lookAlong(Double3 dir, Double3 up, double epsilon, Handedness handedness) {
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
     *        place of {@code up}); the overload without it uses {@code 2^-94}
     * @param handedness the handedness of the coordinate system to map into
     * @return the resulting quaternion
     */
    public DoubleQuat lookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, Handedness handedness) {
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
     *        place of {@code up}); the overload without it uses {@code 2^-94}
     * @return the resulting quaternion
     */
    public DoubleQuat lookAlong(Double3 dir, Double3 up, double epsilon) { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dir, up, epsilon) : lookAlong_rh_mulAdd(dir, up, epsilon); }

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
     * @return the resulting quaternion
     */
    public DoubleQuat lookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon) : lookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon); }

    /**
     * Create a rotation of {@code angle} radians about the axis {@code axis}.
     * <p>
     * Valid input: {@code axis} must have unit length.
     *
     * @param angle the angle in radians
     * @param axis the rotation axis
     * @return the resulting quaternion
     */
    public static DoubleQuat makeRotationAxis(double angle, Double3 axis) {
        double axisX = axis.x();
        double axisY = axis.y();
        double axisZ = axis.z();
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return makeRotationX(axisX * angle);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return makeRotationY(axisY * angle);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return makeRotationZ(axisZ * angle);
        double _t0 = 0.5 * angle;
        double _t1 = Math.sinWithCos(_t0);
        return new DoubleQuat(axisX * _t1, axisY * _t1, axisZ * _t1, Math.cosWithSin(_t0));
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
    public static DoubleQuat makeRotationAxis(double angle, double axisX, double axisY, double axisZ) {
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return makeRotationX(axisX * angle);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return makeRotationY(axisY * angle);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return makeRotationZ(axisZ * angle);
        double _t0 = 0.5 * angle;
        double _t1 = Math.sinWithCos(_t0);
        return new DoubleQuat(axisX * _t1, axisY * _t1, axisZ * _t1, Math.cosWithSin(_t0));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleQuat makeRotationLookAlong_lh_fma(Double3 dir, Double3 up) {
        double dirX = dir.x();
        double dirY = dir.y();
        double dirZ = dir.z();
        double upX = up.x();
        double upY = up.y();
        double upZ = up.z();
        double _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t25 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t32 = java.lang.Math.fma(dirZ, _t23, -dirY * _t24);
        double _t33 = java.lang.Math.fma(dirY, _t25, -(dirX * _t23));
        double _t34 = java.lang.Math.fma(dirX, _t24, -(dirZ * _t25));
        double _t39 = java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t32 * _t32));
        if (!(_t39 > java.lang.Math.fma(java.lang.Math.fma(_t7, _t7, _t39), 1.0097419586828951E-28, 2.2250738585072014E-308) && _t39 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_lh_s5c9915aa_1_fma(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t6), _t32, _t33, _t34, 1.0 / java.lang.Math.sqrt(_t39), -dirZ);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleQuat makeRotationLookAlong_lh_mulAdd(Double3 dir, Double3 up) {
        double dirX = dir.x();
        double dirY = dir.y();
        double dirZ = dir.z();
        double upX = up.x();
        double upY = up.y();
        double upZ = up.z();
        double _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        double _t23 = upY - dirY * _sp0;
        double _t24 = upZ - dirZ * _sp0;
        double _t25 = upX - dirX * _sp0;
        double _t32 = dirZ * _t23 - dirY * _t24;
        double _t33 = dirY * _t25 - dirX * _t23;
        double _t34 = dirX * _t24 - dirZ * _t25;
        double _t39 = _t33 * _t33 + (_t34 * _t34 + _t32 * _t32);
        if (!(_t39 > (_t7 * _t7 + _t39) * 1.0097419586828951E-28 + 2.2250738585072014E-308 && _t39 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_lh_s5c9915aa_1_mulAdd(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t6), _t32, _t33, _t34, 1.0 / java.lang.Math.sqrt(_t39), -dirZ);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleQuat makeRotationLookAlong_lh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t25 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t32 = java.lang.Math.fma(dirZ, _t23, -dirY * _t24);
        double _t33 = java.lang.Math.fma(dirY, _t25, -(dirX * _t23));
        double _t34 = java.lang.Math.fma(dirX, _t24, -(dirZ * _t25));
        double _t39 = java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t32 * _t32));
        if (!(_t39 > java.lang.Math.fma(java.lang.Math.fma(_t7, _t7, _t39), 1.0097419586828951E-28, 2.2250738585072014E-308) && _t39 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_lh_s5c9915aa_1_fma(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t6), _t32, _t33, _t34, 1.0 / java.lang.Math.sqrt(_t39), -dirZ);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleQuat makeRotationLookAlong_lh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        double _t23 = upY - dirY * _sp0;
        double _t24 = upZ - dirZ * _sp0;
        double _t25 = upX - dirX * _sp0;
        double _t32 = dirZ * _t23 - dirY * _t24;
        double _t33 = dirY * _t25 - dirX * _t23;
        double _t34 = dirX * _t24 - dirZ * _t25;
        double _t39 = _t33 * _t33 + (_t34 * _t34 + _t32 * _t32);
        if (!(_t39 > (_t7 * _t7 + _t39) * 1.0097419586828951E-28 + 2.2250738585072014E-308 && _t39 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_lh_s5c9915aa_1_mulAdd(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t6), _t32, _t33, _t34, 1.0 / java.lang.Math.sqrt(_t39), -dirZ);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static DoubleQuat makeRotationLookAlong_lh_s5c9915aa_1_fma(double dirX, double dirY, double dirZ, double _t12, double _t32, double _t33, double _t34, double _t43, double _t1) {
        double _t13 = dirZ * _t12;
        double _t14 = dirX * _t12;
        double _t15 = dirY * _t12;
        double _t16 = -_t14;
        double _t18 = -_t13;
        double _t44 = _t32 * _t43;
        double _t45 = _t33 * _t43;
        double _t46 = _t34 * _t43;
        double _t47 = java.lang.Math.fma(-_t32, _t43, 1.0);
        double _t61 = java.lang.Math.fma(_t14, _t46, -(_t15 * _t44));
        double _t63 = java.lang.Math.fma(_t15, _t45, -(_t13 * _t46));
        double _t75 = java.lang.Math.fma(_t13, _t44, java.lang.Math.fma(_t16, _t45, java.lang.Math.fma(_t32, _t43, java.lang.Math.fma(dirZ, _t12, 1.0))));
        double _t78 = java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(_t18, _t44, java.lang.Math.fma(_t14, _t45, _t47)));
        return makeRotationLookAlong_lh_s5c9915aa_2_fma(dirZ, _t12, _t32, _t43, _t13, _t44, java.lang.Math.fma(dirX, _t12, _t45), java.lang.Math.fma(_t33, _t43, _t16), java.lang.Math.fma(_t13, _t44, -(_t14 * _t45)), java.lang.Math.fma(dirY, _t12, _t61), java.lang.Math.fma(dirY, _t12, -_t61), java.lang.Math.fma(_t34, _t43, _t63), java.lang.Math.fma(-_t34, _t43, _t63), _t75, 0.5 * (1.0 / java.lang.Math.sqrt(_t75)), java.lang.Math.fma(_t32, _t43, java.lang.Math.fma(_t18, _t44, java.lang.Math.fma(_t14, _t45, java.lang.Math.fma(_t1, _t12, 1.0)))), _t78, java.lang.Math.fma(_t13, _t44, java.lang.Math.fma(_t16, _t45, java.lang.Math.fma(_t1, _t12, _t47))), 0.5 * (1.0 / java.lang.Math.sqrt(_t78)));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static DoubleQuat makeRotationLookAlong_lh_s5c9915aa_1_mulAdd(double dirX, double dirY, double dirZ, double _t12, double _t32, double _t33, double _t34, double _t43, double _t1) {
        double _t13 = dirZ * _t12;
        double _t14 = dirX * _t12;
        double _t15 = dirY * _t12;
        double _t16 = -_t14;
        double _t18 = -_t13;
        double _t44 = _t32 * _t43;
        double _t45 = _t33 * _t43;
        double _t46 = _t34 * _t43;
        double _t47 = 1.0 - _t32 * _t43;
        double _t61 = _t14 * _t46 - _t15 * _t44;
        double _t63 = _t15 * _t45 - _t13 * _t46;
        double _t75 = _t13 * _t44 + (_t16 * _t45 + (_t32 * _t43 + (dirZ * _t12 + 1.0)));
        double _t78 = dirZ * _t12 + (_t18 * _t44 + (_t14 * _t45 + _t47));
        return makeRotationLookAlong_lh_s5c9915aa_2_mulAdd(dirZ, _t12, _t32, _t43, _t13, _t44, dirX * _t12 + _t45, _t33 * _t43 + _t16, _t13 * _t44 - _t14 * _t45, dirY * _t12 + _t61, dirY * _t12 - _t61, _t34 * _t43 + _t63, _t63 - _t34 * _t43, _t75, 0.5 * (1.0 / java.lang.Math.sqrt(_t75)), _t32 * _t43 + (_t18 * _t44 + (_t14 * _t45 + (_t1 * _t12 + 1.0))), _t78, _t13 * _t44 + (_t16 * _t45 + (_t1 * _t12 + _t47)), 0.5 * (1.0 / java.lang.Math.sqrt(_t78)));
    }

    /** Piece 3 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static DoubleQuat makeRotationLookAlong_lh_s5c9915aa_2_fma(double dirZ, double _t12, double _t32, double _t43, double _t13, double _t44, double _t48, double _t53, double _t60, double _t66, double _t67, double _t71, double _t72, double _t75, double _sp1, double _t77, double _t78, double _t79, double _sp3) {
        double _sp4 = 0.5 * (1.0 / java.lang.Math.sqrt(_t77));
        double _sp2 = 0.5 * (1.0 / java.lang.Math.sqrt(_t79));
        double _sfx0, _sfx1, _sfx2, _sfx3;
        if (java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(_t32, _t43, _t60)) > 0.0) {
            _sfx0 = _sp1 * _t67;
            _sfx1 = _sp1 * _t53;
            _sfx2 = _sp1 * _t72;
            _sfx3 = 0.5 * java.lang.Math.sqrt(_t75);
        } else {
            if (_t44 > Math.max(_t60, _t13)) {
                _sfx0 = 0.5 * java.lang.Math.sqrt(_t77);
                _sfx1 = _sp4 * _t71;
                _sfx2 = _sp4 * _t48;
                _sfx3 = _sp4 * _t67;
            } else {
                if (_t60 > _t13) {
                    _sfx0 = _sp2 * _t71;
                    _sfx1 = 0.5 * java.lang.Math.sqrt(_t79);
                    _sfx2 = _sp2 * _t66;
                    _sfx3 = _sp2 * _t53;
                } else {
                    _sfx0 = _sp3 * _t48;
                    _sfx1 = _sp3 * _t66;
                    _sfx2 = 0.5 * java.lang.Math.sqrt(_t78);
                    _sfx3 = _sp3 * _t72;
                }
            }
        }
        return new DoubleQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /** Piece 3 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static DoubleQuat makeRotationLookAlong_lh_s5c9915aa_2_mulAdd(double dirZ, double _t12, double _t32, double _t43, double _t13, double _t44, double _t48, double _t53, double _t60, double _t66, double _t67, double _t71, double _t72, double _t75, double _sp1, double _t77, double _t78, double _t79, double _sp3) {
        double _sp4 = 0.5 * (1.0 / java.lang.Math.sqrt(_t77));
        double _sp2 = 0.5 * (1.0 / java.lang.Math.sqrt(_t79));
        double _sfx0, _sfx1, _sfx2, _sfx3;
        if (dirZ * _t12 + (_t32 * _t43 + _t60) > 0.0) {
            _sfx0 = _sp1 * _t67;
            _sfx1 = _sp1 * _t53;
            _sfx2 = _sp1 * _t72;
            _sfx3 = 0.5 * java.lang.Math.sqrt(_t75);
        } else {
            if (_t44 > Math.max(_t60, _t13)) {
                _sfx0 = 0.5 * java.lang.Math.sqrt(_t77);
                _sfx1 = _sp4 * _t71;
                _sfx2 = _sp4 * _t48;
                _sfx3 = _sp4 * _t67;
            } else {
                if (_t60 > _t13) {
                    _sfx0 = _sp2 * _t71;
                    _sfx1 = 0.5 * java.lang.Math.sqrt(_t79);
                    _sfx2 = _sp2 * _t66;
                    _sfx3 = _sp2 * _t53;
                } else {
                    _sfx0 = _sp3 * _t48;
                    _sfx1 = _sp3 * _t66;
                    _sfx2 = 0.5 * java.lang.Math.sqrt(_t78);
                    _sfx3 = _sp3 * _t72;
                }
            }
        }
        return new DoubleQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    private static DoubleQuat makeRotationLookAlong_lh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t19 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        double _t20 = 1.0 / java.lang.Math.sqrt(_t19);
        double _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32;
        if (_t19 == 0.0) {
            _t24 = 0.0;
            _t25 = 0.0;
            _t26 = 1.0;
            _t27 = 0.0;
            _t28 = 1.0;
            _t29 = 0.0;
            _t30 = 0.0;
            _t31 = 1.0;
            _t32 = 0.0;
        } else {
            _t24 = _t9;
            _t25 = _t10;
            _t26 = _t8;
            _t27 = upX * _t1 * 1.0;
            _t28 = upY * _t1 * 1.0;
            _t29 = upZ * _t1 * 1.0;
            _t30 = _t20 * _t9;
            _t31 = _t20 * _t8;
            _t32 = _t20 * _t10;
        }
        double _t41 = detCold(_t27, _t28, _t24, _t25);
        double _t42 = detCold(_t29, _t27, _t26, _t24);
        double _t43 = detCold(_t28, _t29, _t25, _t26);
        double _t45, _t46, _t50;
        if (java.lang.Math.abs(_t30) > java.lang.Math.abs(_t31)) {
            _t45 = 0.0;
            _t46 = -_t32;
            _t50 = _t30;
        } else {
            _t45 = _t32;
            _t46 = 0.0;
            _t50 = -_t31;
        }
        return makeRotationLookAlong_lh_degenerate_s4577925b_1_fma(_t19, _t27, _t28, _t29, _t30, _t31, _t32, 1.0 + _t31, 1.0 - _t31, _t41, _t42, _t43, _t45, _t46, _t50, java.lang.Math.fma(_t41, _t41, java.lang.Math.fma(_t42, _t42, _t43 * _t43)));
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    private static DoubleQuat makeRotationLookAlong_lh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t19 = _t8 * _t8 + (_t9 * _t9 + _t10 * _t10);
        double _t20 = 1.0 / java.lang.Math.sqrt(_t19);
        double _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32;
        if (_t19 == 0.0) {
            _t24 = 0.0;
            _t25 = 0.0;
            _t26 = 1.0;
            _t27 = 0.0;
            _t28 = 1.0;
            _t29 = 0.0;
            _t30 = 0.0;
            _t31 = 1.0;
            _t32 = 0.0;
        } else {
            _t24 = _t9;
            _t25 = _t10;
            _t26 = _t8;
            _t27 = upX * _t1 * 1.0;
            _t28 = upY * _t1 * 1.0;
            _t29 = upZ * _t1 * 1.0;
            _t30 = _t20 * _t9;
            _t31 = _t20 * _t8;
            _t32 = _t20 * _t10;
        }
        double _t41 = detCold(_t27, _t28, _t24, _t25);
        double _t42 = detCold(_t29, _t27, _t26, _t24);
        double _t43 = detCold(_t28, _t29, _t25, _t26);
        double _t45, _t46, _t50;
        if (java.lang.Math.abs(_t30) > java.lang.Math.abs(_t31)) {
            _t45 = 0.0;
            _t46 = -_t32;
            _t50 = _t30;
        } else {
            _t45 = _t32;
            _t46 = 0.0;
            _t50 = -_t31;
        }
        return makeRotationLookAlong_lh_degenerate_s4577925b_1_mulAdd(_t19, _t27, _t28, _t29, _t30, _t31, _t32, 1.0 + _t31, 1.0 - _t31, _t41, _t42, _t43, _t45, _t46, _t50, _t41 * _t41 + (_t42 * _t42 + _t43 * _t43));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private static DoubleQuat makeRotationLookAlong_lh_degenerate_s4577925b_1_fma(double _t19, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t38, double _t39, double _t41, double _t42, double _t43, double _t45, double _t46, double _t50, double _t54) {
        double _t57, _t58, _t59, _t61;
        if (_t54 <= _t19 * java.lang.Math.fma(_t29, _t29, java.lang.Math.fma(_t27, _t27, _t28 * _t28)) * 5.048709793414476E-29) {
            _t57 = _t45;
            _t58 = _t46;
            _t59 = _t50;
            _t61 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t45, _t45, java.lang.Math.fma(_t46, _t46, _t50 * _t50)));
        } else {
            _t57 = _t41;
            _t58 = _t43;
            _t59 = _t42;
            _t61 = 1.0 / java.lang.Math.sqrt(_t54);
        }
        double _t63 = _t61 * _t57;
        double _t64 = _t61 * _t58;
        double _t65 = -_t63;
        double _t66 = -_t64;
        double _t67 = _t61 * _t59;
        double _t93 = java.lang.Math.fma(_t64, _t31, java.lang.Math.fma(_t65, _t30, java.lang.Math.fma(_t61, _t58, _t38)));
        return makeRotationLookAlong_lh_degenerate_s4577925b_2_fma(_t30, _t31, _t38, _t39, _t58, _t59, _t61, -_t61, _t63, _t64, _t65, _t66, java.lang.Math.fma(_t61, _t57, _t30), java.lang.Math.fma(_t61, _t57, -_t30), java.lang.Math.fma(_t64, _t31, -(_t63 * _t30)), java.lang.Math.fma(_t63, _t32, -(_t67 * _t31)), java.lang.Math.fma(_t67, -_t30, java.lang.Math.fma(_t64, _t32, _t32)), java.lang.Math.fma(_t67, _t30, java.lang.Math.fma(_t66, _t32, _t32)), _t93, java.lang.Math.fma(_t61, _t58, java.lang.Math.fma(_t66, _t31, java.lang.Math.fma(_t63, _t30, _t39))), 0.5 * (1.0 / java.lang.Math.sqrt(_t93)));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private static DoubleQuat makeRotationLookAlong_lh_degenerate_s4577925b_1_mulAdd(double _t19, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t38, double _t39, double _t41, double _t42, double _t43, double _t45, double _t46, double _t50, double _t54) {
        double _t57, _t58, _t59, _t61;
        if (_t54 <= _t19 * (_t29 * _t29 + (_t27 * _t27 + _t28 * _t28)) * 5.048709793414476E-29) {
            _t57 = _t45;
            _t58 = _t46;
            _t59 = _t50;
            _t61 = 1.0 / java.lang.Math.sqrt(_t45 * _t45 + (_t46 * _t46 + _t50 * _t50));
        } else {
            _t57 = _t41;
            _t58 = _t43;
            _t59 = _t42;
            _t61 = 1.0 / java.lang.Math.sqrt(_t54);
        }
        double _t63 = _t61 * _t57;
        double _t64 = _t61 * _t58;
        double _t65 = -_t63;
        double _t66 = -_t64;
        double _t67 = _t61 * _t59;
        double _t93 = _t64 * _t31 + (_t65 * _t30 + (_t61 * _t58 + _t38));
        return makeRotationLookAlong_lh_degenerate_s4577925b_2_mulAdd(_t30, _t31, _t38, _t39, _t58, _t59, _t61, -_t61, _t63, _t64, _t65, _t66, _t61 * _t57 + _t30, _t61 * _t57 - _t30, _t64 * _t31 - _t63 * _t30, _t63 * _t32 - _t67 * _t31, _t64 * _t32 + _t32 - _t67 * _t30, _t67 * _t30 + (_t66 * _t32 + _t32), _t93, _t61 * _t58 + (_t66 * _t31 + (_t63 * _t30 + _t39)), 0.5 * (1.0 / java.lang.Math.sqrt(_t93)));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private static DoubleQuat makeRotationLookAlong_lh_degenerate_s4577925b_2_fma(double _t30, double _t31, double _t38, double _t39, double _t58, double _t59, double _t61, double _t62, double _t63, double _t64, double _t65, double _t66, double _t68, double _t72, double _t83, double _t87, double _t90, double _t91, double _t93, double _t94, double _sp0) {
        double _t96 = java.lang.Math.fma(_t64, _t31, java.lang.Math.fma(_t65, _t30, java.lang.Math.fma(_t62, _t58, _t39)));
        double _t97 = java.lang.Math.fma(_t66, _t31, java.lang.Math.fma(_t63, _t30, java.lang.Math.fma(_t62, _t58, _t38)));
        return makeRotationLookAlong_lh_degenerate_s4577925b_3_fma(_t30, _t31, _t58, _t61, _t64, _t65, _t68, _t72, _t83, _t90, _t91, _t93, _t94, _sp0, _t96, _t97, 0.5 * (1.0 / java.lang.Math.sqrt(_t94)), 0.5 * (1.0 / java.lang.Math.sqrt(_t96)), 0.5 * (1.0 / java.lang.Math.sqrt(_t97)), java.lang.Math.fma(_t61, _t59, _t87), java.lang.Math.fma(_t62, _t59, _t87));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private static DoubleQuat makeRotationLookAlong_lh_degenerate_s4577925b_2_mulAdd(double _t30, double _t31, double _t38, double _t39, double _t58, double _t59, double _t61, double _t62, double _t63, double _t64, double _t65, double _t66, double _t68, double _t72, double _t83, double _t87, double _t90, double _t91, double _t93, double _t94, double _sp0) {
        double _t96 = _t64 * _t31 + (_t65 * _t30 + (_t62 * _t58 + _t39));
        double _t97 = _t66 * _t31 + (_t63 * _t30 + (_t62 * _t58 + _t38));
        return makeRotationLookAlong_lh_degenerate_s4577925b_3_mulAdd(_t30, _t31, _t58, _t61, _t64, _t65, _t68, _t72, _t83, _t90, _t91, _t93, _t94, _sp0, _t96, _t97, 0.5 * (1.0 / java.lang.Math.sqrt(_t94)), 0.5 * (1.0 / java.lang.Math.sqrt(_t96)), 0.5 * (1.0 / java.lang.Math.sqrt(_t97)), _t61 * _t59 + _t87, _t62 * _t59 + _t87);
    }

    /**
     * Piece 4 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private static DoubleQuat makeRotationLookAlong_lh_degenerate_s4577925b_3_fma(double _t30, double _t31, double _t58, double _t61, double _t64, double _t65, double _t68, double _t72, double _t83, double _t90, double _t91, double _t93, double _t94, double _sp0, double _t96, double _t97, double _sp3, double _sp1, double _sp2, double _t101, double _t102) {
        double _sfx0, _sfx1, _sfx2, _sfx3;
        if (java.lang.Math.fma(_t64, _t31, java.lang.Math.fma(_t65, _t30, java.lang.Math.fma(_t61, _t58, _t31))) > 0.0) {
            _sfx0 = _sp0 * _t90;
            _sfx1 = _sp0 * _t72;
            _sfx2 = _sp0 * _t102;
            _sfx3 = 0.5 * java.lang.Math.sqrt(_t93);
        } else {
            if (_t64 > Math.max(_t83, _t31)) {
                _sfx0 = 0.5 * java.lang.Math.sqrt(_t94);
                _sfx1 = _sp3 * _t101;
                _sfx2 = _sp3 * _t68;
                _sfx3 = _sp3 * _t90;
            } else {
                if (_t83 > _t31) {
                    _sfx0 = _sp1 * _t101;
                    _sfx1 = 0.5 * java.lang.Math.sqrt(_t96);
                    _sfx2 = _sp1 * _t91;
                    _sfx3 = _sp1 * _t72;
                } else {
                    _sfx0 = _sp2 * _t68;
                    _sfx1 = _sp2 * _t91;
                    _sfx2 = 0.5 * java.lang.Math.sqrt(_t97);
                    _sfx3 = _sp2 * _t102;
                }
            }
        }
        return new DoubleQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /**
     * Piece 4 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private static DoubleQuat makeRotationLookAlong_lh_degenerate_s4577925b_3_mulAdd(double _t30, double _t31, double _t58, double _t61, double _t64, double _t65, double _t68, double _t72, double _t83, double _t90, double _t91, double _t93, double _t94, double _sp0, double _t96, double _t97, double _sp3, double _sp1, double _sp2, double _t101, double _t102) {
        double _sfx0, _sfx1, _sfx2, _sfx3;
        if (_t64 * _t31 + (_t65 * _t30 + (_t61 * _t58 + _t31)) > 0.0) {
            _sfx0 = _sp0 * _t90;
            _sfx1 = _sp0 * _t72;
            _sfx2 = _sp0 * _t102;
            _sfx3 = 0.5 * java.lang.Math.sqrt(_t93);
        } else {
            if (_t64 > Math.max(_t83, _t31)) {
                _sfx0 = 0.5 * java.lang.Math.sqrt(_t94);
                _sfx1 = _sp3 * _t101;
                _sfx2 = _sp3 * _t68;
                _sfx3 = _sp3 * _t90;
            } else {
                if (_t83 > _t31) {
                    _sfx0 = _sp1 * _t101;
                    _sfx1 = 0.5 * java.lang.Math.sqrt(_t96);
                    _sfx2 = _sp1 * _t91;
                    _sfx3 = _sp1 * _t72;
                } else {
                    _sfx0 = _sp2 * _t68;
                    _sfx1 = _sp2 * _t91;
                    _sfx2 = 0.5 * java.lang.Math.sqrt(_t97);
                    _sfx3 = _sp2 * _t102;
                }
            }
        }
        return new DoubleQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleQuat makeRotationLookAlong_rh_fma(Double3 dir, Double3 up) {
        double dirX = dir.x();
        double dirY = dir.y();
        double dirZ = dir.z();
        double upX = up.x();
        double upY = up.y();
        double upZ = up.z();
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        double _t25 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t26 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t27 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t34 = java.lang.Math.fma(dirY, _t25, -(dirZ * _t26));
        double _t35 = java.lang.Math.fma(dirX, _t26, -(dirY * _t27));
        double _t36 = java.lang.Math.fma(dirZ, _t27, -dirX * _t25);
        double _t41 = java.lang.Math.fma(_t35, _t35, java.lang.Math.fma(_t34, _t34, _t36 * _t36));
        if (!(_t41 > java.lang.Math.fma(java.lang.Math.fma(_t8, _t8, _t41), 1.0097419586828951E-28, 2.2250738585072014E-308) && _t41 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_rh_sf0b2d43c_1_fma(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t7), _t34, _t35, _t36, 1.0 / java.lang.Math.sqrt(_t41), -dirZ);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleQuat makeRotationLookAlong_rh_mulAdd(Double3 dir, Double3 up) {
        double dirX = dir.x();
        double dirY = dir.y();
        double dirZ = dir.z();
        double upX = up.x();
        double upY = up.y();
        double upZ = up.z();
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        double _t25 = upZ - dirZ * _sp0;
        double _t26 = upY - dirY * _sp0;
        double _t27 = upX - dirX * _sp0;
        double _t34 = dirY * _t25 - dirZ * _t26;
        double _t35 = dirX * _t26 - dirY * _t27;
        double _t36 = dirZ * _t27 - dirX * _t25;
        double _t41 = _t35 * _t35 + (_t34 * _t34 + _t36 * _t36);
        if (!(_t41 > (_t8 * _t8 + _t41) * 1.0097419586828951E-28 + 2.2250738585072014E-308 && _t41 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_rh_sf0b2d43c_1_mulAdd(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t7), _t34, _t35, _t36, 1.0 / java.lang.Math.sqrt(_t41), -dirZ);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleQuat makeRotationLookAlong_rh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        double _t25 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t26 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t27 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t34 = java.lang.Math.fma(dirY, _t25, -(dirZ * _t26));
        double _t35 = java.lang.Math.fma(dirX, _t26, -(dirY * _t27));
        double _t36 = java.lang.Math.fma(dirZ, _t27, -dirX * _t25);
        double _t41 = java.lang.Math.fma(_t35, _t35, java.lang.Math.fma(_t34, _t34, _t36 * _t36));
        if (!(_t41 > java.lang.Math.fma(java.lang.Math.fma(_t8, _t8, _t41), 1.0097419586828951E-28, 2.2250738585072014E-308) && _t41 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_rh_sf0b2d43c_1_fma(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t7), _t34, _t35, _t36, 1.0 / java.lang.Math.sqrt(_t41), -dirZ);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleQuat makeRotationLookAlong_rh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        double _t25 = upZ - dirZ * _sp0;
        double _t26 = upY - dirY * _sp0;
        double _t27 = upX - dirX * _sp0;
        double _t34 = dirY * _t25 - dirZ * _t26;
        double _t35 = dirX * _t26 - dirY * _t27;
        double _t36 = dirZ * _t27 - dirX * _t25;
        double _t41 = _t35 * _t35 + (_t34 * _t34 + _t36 * _t36);
        if (!(_t41 > (_t8 * _t8 + _t41) * 1.0097419586828951E-28 + 2.2250738585072014E-308 && _t41 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_rh_sf0b2d43c_1_mulAdd(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t7), _t34, _t35, _t36, 1.0 / java.lang.Math.sqrt(_t41), -dirZ);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static DoubleQuat makeRotationLookAlong_rh_sf0b2d43c_1_fma(double dirX, double dirY, double dirZ, double _t13, double _t34, double _t35, double _t36, double _t45, double _t0) {
        double _t14 = dirX * _t13;
        double _t15 = dirZ * _t13;
        double _t16 = dirY * _t13;
        double _t18 = -_t15;
        double _t19 = -_t14;
        double _t20 = java.lang.Math.fma(dirZ, _t13, 1.0);
        double _t37 = -_t34;
        double _t46 = _t35 * _t45;
        double _t47 = _t34 * _t45;
        double _t48 = _t36 * _t45;
        double _t63 = java.lang.Math.fma(_t16, _t47, -(_t14 * _t48));
        double _t64 = java.lang.Math.fma(_t15, _t48, -_t16 * _t46);
        double _t76 = java.lang.Math.fma(_t34, _t45, java.lang.Math.fma(_t19, _t46, java.lang.Math.fma(_t15, _t47, _t20)));
        double _t77 = java.lang.Math.fma(_t14, _t46, java.lang.Math.fma(_t18, _t47, java.lang.Math.fma(_t34, _t45, java.lang.Math.fma(_t0, _t13, 1.0))));
        double _t78 = java.lang.Math.fma(_t14, _t46, java.lang.Math.fma(_t18, _t47, java.lang.Math.fma(_t37, _t45, _t20)));
        return makeRotationLookAlong_rh_sf0b2d43c_2_fma(_t13, _t34, _t45, _t0, _t15, _t18, _t19, _t37, _t46, _t47, java.lang.Math.fma(dirX, _t13, _t46), java.lang.Math.fma(_t35, _t45, _t19), java.lang.Math.fma(_t14, _t46, -(_t15 * _t47)), java.lang.Math.fma(-dirY, _t13, _t63), -_t16 - _t63, java.lang.Math.fma(_t36, _t45, _t64), java.lang.Math.fma(-_t36, _t45, _t64), _t76, _t77, _t78, 0.5 * (1.0 / java.lang.Math.sqrt(_t76)), 0.5 * (1.0 / java.lang.Math.sqrt(_t77)), 0.5 * (1.0 / java.lang.Math.sqrt(_t78)));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static DoubleQuat makeRotationLookAlong_rh_sf0b2d43c_1_mulAdd(double dirX, double dirY, double dirZ, double _t13, double _t34, double _t35, double _t36, double _t45, double _t0) {
        double _t14 = dirX * _t13;
        double _t15 = dirZ * _t13;
        double _t16 = dirY * _t13;
        double _t18 = -_t15;
        double _t19 = -_t14;
        double _t20 = dirZ * _t13 + 1.0;
        double _t37 = -_t34;
        double _t46 = _t35 * _t45;
        double _t47 = _t34 * _t45;
        double _t48 = _t36 * _t45;
        double _t63 = _t16 * _t47 - _t14 * _t48;
        double _t64 = _t15 * _t48 - _t16 * _t46;
        double _t76 = _t34 * _t45 + (_t19 * _t46 + (_t15 * _t47 + _t20));
        double _t77 = _t14 * _t46 + (_t18 * _t47 + (_t34 * _t45 + (_t0 * _t13 + 1.0)));
        double _t78 = _t14 * _t46 + (_t18 * _t47 + (_t37 * _t45 + _t20));
        return makeRotationLookAlong_rh_sf0b2d43c_2_mulAdd(_t13, _t34, _t45, _t0, _t15, _t18, _t19, _t37, _t46, _t47, dirX * _t13 + _t46, _t35 * _t45 + _t19, _t14 * _t46 - _t15 * _t47, _t63 - dirY * _t13, -_t16 - _t63, _t36 * _t45 + _t64, _t64 - _t36 * _t45, _t76, _t77, _t78, 0.5 * (1.0 / java.lang.Math.sqrt(_t76)), 0.5 * (1.0 / java.lang.Math.sqrt(_t77)), 0.5 * (1.0 / java.lang.Math.sqrt(_t78)));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static DoubleQuat makeRotationLookAlong_rh_sf0b2d43c_2_fma(double _t13, double _t34, double _t45, double _t0, double _t15, double _t18, double _t19, double _t37, double _t46, double _t47, double _t50, double _t54, double _t62, double _t68, double _t69, double _t72, double _t73, double _t76, double _t77, double _t78, double _sp4, double _sp1, double _sp2) {
        double _t82 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t19, _t46, java.lang.Math.fma(_t15, _t47, java.lang.Math.fma(_t37, _t45, 1.0))));
        double _sp3 = 0.5 * (1.0 / java.lang.Math.sqrt(_t82));
        double _sfx0, _sfx1, _sfx2, _sfx3;
        if (java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t34, _t45, _t62)) > 0.0) {
            _sfx0 = _sp1 * _t69;
            _sfx1 = _sp1 * _t50;
            _sfx2 = _sp1 * _t73;
            _sfx3 = 0.5 * java.lang.Math.sqrt(_t77);
        } else {
            if (_t47 > Math.max(_t62, _t18)) {
                _sfx0 = 0.5 * java.lang.Math.sqrt(_t76);
                _sfx1 = _sp4 * _t72;
                _sfx2 = _sp4 * _t54;
                _sfx3 = _sp4 * _t69;
            } else {
                if (_t62 > _t18) {
                    _sfx0 = _sp2 * _t72;
                    _sfx1 = 0.5 * java.lang.Math.sqrt(_t78);
                    _sfx2 = _sp2 * _t68;
                    _sfx3 = _sp2 * _t50;
                } else {
                    _sfx0 = _sp3 * _t54;
                    _sfx1 = _sp3 * _t68;
                    _sfx2 = 0.5 * java.lang.Math.sqrt(_t82);
                    _sfx3 = _sp3 * _t73;
                }
            }
        }
        return new DoubleQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static DoubleQuat makeRotationLookAlong_rh_sf0b2d43c_2_mulAdd(double _t13, double _t34, double _t45, double _t0, double _t15, double _t18, double _t19, double _t37, double _t46, double _t47, double _t50, double _t54, double _t62, double _t68, double _t69, double _t72, double _t73, double _t76, double _t77, double _t78, double _sp4, double _sp1, double _sp2) {
        double _t82 = _t0 * _t13 + (_t19 * _t46 + (_t15 * _t47 + (_t37 * _t45 + 1.0)));
        double _sp3 = 0.5 * (1.0 / java.lang.Math.sqrt(_t82));
        double _sfx0, _sfx1, _sfx2, _sfx3;
        if (_t0 * _t13 + (_t34 * _t45 + _t62) > 0.0) {
            _sfx0 = _sp1 * _t69;
            _sfx1 = _sp1 * _t50;
            _sfx2 = _sp1 * _t73;
            _sfx3 = 0.5 * java.lang.Math.sqrt(_t77);
        } else {
            if (_t47 > Math.max(_t62, _t18)) {
                _sfx0 = 0.5 * java.lang.Math.sqrt(_t76);
                _sfx1 = _sp4 * _t72;
                _sfx2 = _sp4 * _t54;
                _sfx3 = _sp4 * _t69;
            } else {
                if (_t62 > _t18) {
                    _sfx0 = _sp2 * _t72;
                    _sfx1 = 0.5 * java.lang.Math.sqrt(_t78);
                    _sfx2 = _sp2 * _t68;
                    _sfx3 = _sp2 * _t50;
                } else {
                    _sfx0 = _sp3 * _t54;
                    _sfx1 = _sp3 * _t68;
                    _sfx2 = 0.5 * java.lang.Math.sqrt(_t82);
                    _sfx3 = _sp3 * _t73;
                }
            }
        }
        return new DoubleQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    private static DoubleQuat makeRotationLookAlong_rh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t19 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        double _t20 = 1.0 / java.lang.Math.sqrt(_t19);
        double _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32;
        if (_t19 == 0.0) {
            _t24 = 0.0;
            _t25 = 0.0;
            _t26 = -1.0;
            _t27 = 0.0;
            _t28 = 1.0;
            _t29 = 0.0;
            _t30 = 0.0;
            _t31 = -1.0;
            _t32 = 0.0;
        } else {
            _t24 = _t9;
            _t25 = _t10;
            _t26 = _t8;
            _t27 = upX * _t1 * 1.0;
            _t28 = upY * _t1 * 1.0;
            _t29 = upZ * _t1 * 1.0;
            _t30 = _t20 * _t9;
            _t31 = _t20 * _t8;
            _t32 = _t20 * _t10;
        }
        double _t35 = -_t32;
        double _t36 = -_t31;
        double _t45, _t46, _t50;
        if (java.lang.Math.abs(_t30) > java.lang.Math.abs(_t31)) {
            _t45 = 0.0;
            _t46 = _t35;
            _t50 = _t30;
        } else {
            _t45 = _t32;
            _t46 = 0.0;
            _t50 = _t36;
        }
        return makeRotationLookAlong_rh_degenerate_sbd49e209_1_fma(_t19, _t27, _t28, _t29, _t30, _t31, _t32, _t35, _t36, 1.0 - _t31, 1.0 + _t31, detCold(_t24, _t25, _t27, _t28), detCold(_t26, _t24, _t29, _t27), detCold(_t25, _t26, _t28, _t29), _t45, _t46, _t50);
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    private static DoubleQuat makeRotationLookAlong_rh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t19 = _t8 * _t8 + (_t9 * _t9 + _t10 * _t10);
        double _t20 = 1.0 / java.lang.Math.sqrt(_t19);
        double _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32;
        if (_t19 == 0.0) {
            _t24 = 0.0;
            _t25 = 0.0;
            _t26 = -1.0;
            _t27 = 0.0;
            _t28 = 1.0;
            _t29 = 0.0;
            _t30 = 0.0;
            _t31 = -1.0;
            _t32 = 0.0;
        } else {
            _t24 = _t9;
            _t25 = _t10;
            _t26 = _t8;
            _t27 = upX * _t1 * 1.0;
            _t28 = upY * _t1 * 1.0;
            _t29 = upZ * _t1 * 1.0;
            _t30 = _t20 * _t9;
            _t31 = _t20 * _t8;
            _t32 = _t20 * _t10;
        }
        double _t35 = -_t32;
        double _t36 = -_t31;
        double _t45, _t46, _t50;
        if (java.lang.Math.abs(_t30) > java.lang.Math.abs(_t31)) {
            _t45 = 0.0;
            _t46 = _t35;
            _t50 = _t30;
        } else {
            _t45 = _t32;
            _t46 = 0.0;
            _t50 = _t36;
        }
        return makeRotationLookAlong_rh_degenerate_sbd49e209_1_mulAdd(_t19, _t27, _t28, _t29, _t30, _t31, _t32, _t35, _t36, 1.0 - _t31, 1.0 + _t31, detCold(_t24, _t25, _t27, _t28), detCold(_t26, _t24, _t29, _t27), detCold(_t25, _t26, _t28, _t29), _t45, _t46, _t50);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private static DoubleQuat makeRotationLookAlong_rh_degenerate_sbd49e209_1_fma(double _t19, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t35, double _t36, double _t38, double _t39, double _t41, double _t42, double _t43, double _t45, double _t46, double _t50) {
        double _t54 = java.lang.Math.fma(_t41, _t41, java.lang.Math.fma(_t42, _t42, _t43 * _t43));
        double _t57, _t58, _t59, _t61;
        if (_t54 <= _t19 * java.lang.Math.fma(_t29, _t29, java.lang.Math.fma(_t27, _t27, _t28 * _t28)) * 5.048709793414476E-29) {
            _t57 = _t45;
            _t58 = _t46;
            _t59 = _t50;
            _t61 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t45, _t45, java.lang.Math.fma(_t46, _t46, _t50 * _t50)));
        } else {
            _t57 = _t41;
            _t58 = _t43;
            _t59 = _t42;
            _t61 = 1.0 / java.lang.Math.sqrt(_t54);
        }
        double _t63 = _t61 * _t57;
        double _t64 = _t61 * _t58;
        double _t65 = -_t63;
        double _t66 = -_t64;
        double _t67 = _t61 * _t59;
        return makeRotationLookAlong_rh_degenerate_sbd49e209_2_fma(_t30, _t31, _t36, _t38, _t39, _t58, _t59, _t61, -_t61, _t63, _t64, _t65, _t66, java.lang.Math.fma(_t61, _t57, _t30), java.lang.Math.fma(_t61, _t57, -_t30), java.lang.Math.fma(_t63, _t30, -(_t64 * _t31)), java.lang.Math.fma(_t67, _t31, -(_t63 * _t32)), java.lang.Math.fma(_t66, _t32, java.lang.Math.fma(_t67, _t30, _t35)), java.lang.Math.fma(_t64, _t32, java.lang.Math.fma(_t67, -_t30, _t35)), java.lang.Math.fma(_t63, _t30, java.lang.Math.fma(_t66, _t31, java.lang.Math.fma(_t61, _t58, _t38))), java.lang.Math.fma(_t61, _t58, java.lang.Math.fma(_t65, _t30, java.lang.Math.fma(_t64, _t31, _t39))));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private static DoubleQuat makeRotationLookAlong_rh_degenerate_sbd49e209_1_mulAdd(double _t19, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t35, double _t36, double _t38, double _t39, double _t41, double _t42, double _t43, double _t45, double _t46, double _t50) {
        double _t54 = _t41 * _t41 + (_t42 * _t42 + _t43 * _t43);
        double _t57, _t58, _t59, _t61;
        if (_t54 <= _t19 * (_t29 * _t29 + (_t27 * _t27 + _t28 * _t28)) * 5.048709793414476E-29) {
            _t57 = _t45;
            _t58 = _t46;
            _t59 = _t50;
            _t61 = 1.0 / java.lang.Math.sqrt(_t45 * _t45 + (_t46 * _t46 + _t50 * _t50));
        } else {
            _t57 = _t41;
            _t58 = _t43;
            _t59 = _t42;
            _t61 = 1.0 / java.lang.Math.sqrt(_t54);
        }
        double _t63 = _t61 * _t57;
        double _t64 = _t61 * _t58;
        double _t65 = -_t63;
        double _t66 = -_t64;
        double _t67 = _t61 * _t59;
        return makeRotationLookAlong_rh_degenerate_sbd49e209_2_mulAdd(_t30, _t31, _t36, _t38, _t39, _t58, _t59, _t61, -_t61, _t63, _t64, _t65, _t66, _t61 * _t57 + _t30, _t61 * _t57 - _t30, _t63 * _t30 - _t64 * _t31, _t67 * _t31 - _t63 * _t32, _t66 * _t32 + (_t67 * _t30 + _t35), _t64 * _t32 + (_t35 - _t67 * _t30), _t63 * _t30 + (_t66 * _t31 + (_t61 * _t58 + _t38)), _t61 * _t58 + (_t65 * _t30 + (_t64 * _t31 + _t39)));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private static DoubleQuat makeRotationLookAlong_rh_degenerate_sbd49e209_2_fma(double _t30, double _t31, double _t36, double _t38, double _t39, double _t58, double _t59, double _t61, double _t62, double _t63, double _t64, double _t65, double _t66, double _t68, double _t70, double _t82, double _t87, double _t90, double _t91, double _t93, double _t94) {
        double _t96 = java.lang.Math.fma(_t63, _t30, java.lang.Math.fma(_t66, _t31, java.lang.Math.fma(_t62, _t58, _t39)));
        double _t97 = java.lang.Math.fma(_t65, _t30, java.lang.Math.fma(_t64, _t31, java.lang.Math.fma(_t62, _t58, _t38)));
        return makeRotationLookAlong_rh_degenerate_sbd49e209_3_fma(_t30, _t31, _t36, _t58, _t61, _t63, _t64, _t66, _t68, _t70, _t82, _t90, _t91, _t93, _t94, 0.5 * (1.0 / java.lang.Math.sqrt(_t93)), _t96, _t97, 0.5 * (1.0 / java.lang.Math.sqrt(_t94)), 0.5 * (1.0 / java.lang.Math.sqrt(_t96)), 0.5 * (1.0 / java.lang.Math.sqrt(_t97)), java.lang.Math.fma(_t61, _t59, _t87), java.lang.Math.fma(_t62, _t59, _t87));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private static DoubleQuat makeRotationLookAlong_rh_degenerate_sbd49e209_2_mulAdd(double _t30, double _t31, double _t36, double _t38, double _t39, double _t58, double _t59, double _t61, double _t62, double _t63, double _t64, double _t65, double _t66, double _t68, double _t70, double _t82, double _t87, double _t90, double _t91, double _t93, double _t94) {
        double _t96 = _t63 * _t30 + (_t66 * _t31 + (_t62 * _t58 + _t39));
        double _t97 = _t65 * _t30 + (_t64 * _t31 + (_t62 * _t58 + _t38));
        return makeRotationLookAlong_rh_degenerate_sbd49e209_3_mulAdd(_t30, _t31, _t36, _t58, _t61, _t63, _t64, _t66, _t68, _t70, _t82, _t90, _t91, _t93, _t94, 0.5 * (1.0 / java.lang.Math.sqrt(_t93)), _t96, _t97, 0.5 * (1.0 / java.lang.Math.sqrt(_t94)), 0.5 * (1.0 / java.lang.Math.sqrt(_t96)), 0.5 * (1.0 / java.lang.Math.sqrt(_t97)), _t61 * _t59 + _t87, _t62 * _t59 + _t87);
    }

    /**
     * Piece 4 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private static DoubleQuat makeRotationLookAlong_rh_degenerate_sbd49e209_3_fma(double _t30, double _t31, double _t36, double _t58, double _t61, double _t63, double _t64, double _t66, double _t68, double _t70, double _t82, double _t90, double _t91, double _t93, double _t94, double _sp0, double _t96, double _t97, double _sp3, double _sp1, double _sp2, double _t101, double _t102) {
        double _sfx0, _sfx1, _sfx2, _sfx3;
        if (java.lang.Math.fma(_t63, _t30, java.lang.Math.fma(_t66, _t31, java.lang.Math.fma(_t61, _t58, _t36))) > 0.0) {
            _sfx0 = _sp0 * _t90;
            _sfx1 = _sp0 * _t68;
            _sfx2 = _sp0 * _t102;
            _sfx3 = 0.5 * java.lang.Math.sqrt(_t93);
        } else {
            if (_t64 > Math.max(_t82, _t36)) {
                _sfx0 = 0.5 * java.lang.Math.sqrt(_t94);
                _sfx1 = _sp3 * _t101;
                _sfx2 = _sp3 * _t70;
                _sfx3 = _sp3 * _t90;
            } else {
                if (_t82 > _t36) {
                    _sfx0 = _sp1 * _t101;
                    _sfx1 = 0.5 * java.lang.Math.sqrt(_t96);
                    _sfx2 = _sp1 * _t91;
                    _sfx3 = _sp1 * _t68;
                } else {
                    _sfx0 = _sp2 * _t70;
                    _sfx1 = _sp2 * _t91;
                    _sfx2 = 0.5 * java.lang.Math.sqrt(_t97);
                    _sfx3 = _sp2 * _t102;
                }
            }
        }
        return new DoubleQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /**
     * Piece 4 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private static DoubleQuat makeRotationLookAlong_rh_degenerate_sbd49e209_3_mulAdd(double _t30, double _t31, double _t36, double _t58, double _t61, double _t63, double _t64, double _t66, double _t68, double _t70, double _t82, double _t90, double _t91, double _t93, double _t94, double _sp0, double _t96, double _t97, double _sp3, double _sp1, double _sp2, double _t101, double _t102) {
        double _sfx0, _sfx1, _sfx2, _sfx3;
        if (_t63 * _t30 + (_t66 * _t31 + (_t61 * _t58 + _t36)) > 0.0) {
            _sfx0 = _sp0 * _t90;
            _sfx1 = _sp0 * _t68;
            _sfx2 = _sp0 * _t102;
            _sfx3 = 0.5 * java.lang.Math.sqrt(_t93);
        } else {
            if (_t64 > Math.max(_t82, _t36)) {
                _sfx0 = 0.5 * java.lang.Math.sqrt(_t94);
                _sfx1 = _sp3 * _t101;
                _sfx2 = _sp3 * _t70;
                _sfx3 = _sp3 * _t90;
            } else {
                if (_t82 > _t36) {
                    _sfx0 = _sp1 * _t101;
                    _sfx1 = 0.5 * java.lang.Math.sqrt(_t96);
                    _sfx2 = _sp1 * _t91;
                    _sfx3 = _sp1 * _t68;
                } else {
                    _sfx0 = _sp2 * _t70;
                    _sfx1 = _sp2 * _t91;
                    _sfx2 = 0.5 * java.lang.Math.sqrt(_t97);
                    _sfx3 = _sp2 * _t102;
                }
            }
        }
        return new DoubleQuat(_sfx0, _sfx1, _sfx2, _sfx3);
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
    public static DoubleQuat makeRotationLookAlong(Double3 dir, Double3 up, Handedness handedness) {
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
    public static DoubleQuat makeRotationLookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, Handedness handedness) {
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
    public static DoubleQuat makeRotationLookAlong(Double3 dir, Double3 up) { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dir, up) : makeRotationLookAlong_rh_mulAdd(dir, up); }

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
    public static DoubleQuat makeRotationLookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ) : makeRotationLookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ); }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleQuat makeRotationLookAlong_lh_fma(Double3 dir, Double3 up, double epsilon) {
        double dirX = dir.x();
        double dirY = dir.y();
        double dirZ = dir.z();
        double upX = up.x();
        double upY = up.y();
        double upZ = up.z();
        double _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t25 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t32 = java.lang.Math.fma(dirZ, _t23, -dirY * _t24);
        double _t33 = java.lang.Math.fma(dirY, _t25, -(dirX * _t23));
        double _t34 = java.lang.Math.fma(dirX, _t24, -(dirZ * _t25));
        double _t39 = java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t32 * _t32));
        if (!(_t39 > java.lang.Math.fma(epsilon + 5.048709793414476E-29, java.lang.Math.fma(_t7, _t7, _t39), 2.2250738585072014E-308))) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_lh_s4c0dc561_1_fma(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t6), _t32, _t33, _t34, 1.0 / java.lang.Math.sqrt(_t39));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleQuat makeRotationLookAlong_lh_mulAdd(Double3 dir, Double3 up, double epsilon) {
        double dirX = dir.x();
        double dirY = dir.y();
        double dirZ = dir.z();
        double upX = up.x();
        double upY = up.y();
        double upZ = up.z();
        double _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t23 = upY - dirY * _sp0;
        double _t24 = upZ - dirZ * _sp0;
        double _t25 = upX - dirX * _sp0;
        double _t32 = dirZ * _t23 - dirY * _t24;
        double _t33 = dirY * _t25 - dirX * _t23;
        double _t34 = dirX * _t24 - dirZ * _t25;
        double _t39 = _t33 * _t33 + (_t34 * _t34 + _t32 * _t32);
        if (!(_t39 > (epsilon + 5.048709793414476E-29) * (_t7 * _t7 + _t39) + 2.2250738585072014E-308)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_lh_s4c0dc561_1_mulAdd(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t6), _t32, _t33, _t34, 1.0 / java.lang.Math.sqrt(_t39));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleQuat makeRotationLookAlong_lh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t25 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t32 = java.lang.Math.fma(dirZ, _t23, -dirY * _t24);
        double _t33 = java.lang.Math.fma(dirY, _t25, -(dirX * _t23));
        double _t34 = java.lang.Math.fma(dirX, _t24, -(dirZ * _t25));
        double _t39 = java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t32 * _t32));
        if (!(_t39 > java.lang.Math.fma(epsilon + 5.048709793414476E-29, java.lang.Math.fma(_t7, _t7, _t39), 2.2250738585072014E-308))) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_lh_s4c0dc561_1_fma(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t6), _t32, _t33, _t34, 1.0 / java.lang.Math.sqrt(_t39));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleQuat makeRotationLookAlong_lh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t23 = upY - dirY * _sp0;
        double _t24 = upZ - dirZ * _sp0;
        double _t25 = upX - dirX * _sp0;
        double _t32 = dirZ * _t23 - dirY * _t24;
        double _t33 = dirY * _t25 - dirX * _t23;
        double _t34 = dirX * _t24 - dirZ * _t25;
        double _t39 = _t33 * _t33 + (_t34 * _t34 + _t32 * _t32);
        if (!(_t39 > (epsilon + 5.048709793414476E-29) * (_t7 * _t7 + _t39) + 2.2250738585072014E-308)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_lh_s4c0dc561_1_mulAdd(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t6), _t32, _t33, _t34, 1.0 / java.lang.Math.sqrt(_t39));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static DoubleQuat makeRotationLookAlong_lh_s4c0dc561_1_fma(double dirX, double dirY, double dirZ, double _t12, double _t32, double _t33, double _t34, double _t43) {
        double _t1 = -dirZ;
        double _t13 = dirZ * _t12;
        double _t14 = dirX * _t12;
        double _t15 = dirY * _t12;
        double _t16 = -_t14;
        double _t18 = -_t13;
        double _t44 = _t32 * _t43;
        double _t45 = _t33 * _t43;
        double _t46 = _t34 * _t43;
        double _t47 = java.lang.Math.fma(-_t32, _t43, 1.0);
        double _t61 = java.lang.Math.fma(_t14, _t46, -(_t15 * _t44));
        double _t63 = java.lang.Math.fma(_t15, _t45, -(_t13 * _t46));
        double _t75 = java.lang.Math.fma(_t13, _t44, java.lang.Math.fma(_t16, _t45, java.lang.Math.fma(_t32, _t43, java.lang.Math.fma(dirZ, _t12, 1.0))));
        return makeRotationLookAlong_lh_s4c0dc561_2_fma(dirZ, _t12, _t32, _t43, _t13, _t44, java.lang.Math.fma(dirX, _t12, _t45), java.lang.Math.fma(_t33, _t43, _t16), java.lang.Math.fma(_t13, _t44, -(_t14 * _t45)), java.lang.Math.fma(dirY, _t12, _t61), java.lang.Math.fma(dirY, _t12, -_t61), java.lang.Math.fma(_t34, _t43, _t63), java.lang.Math.fma(-_t34, _t43, _t63), _t75, 0.5 * (1.0 / java.lang.Math.sqrt(_t75)), java.lang.Math.fma(_t32, _t43, java.lang.Math.fma(_t18, _t44, java.lang.Math.fma(_t14, _t45, java.lang.Math.fma(_t1, _t12, 1.0)))), java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(_t18, _t44, java.lang.Math.fma(_t14, _t45, _t47))), java.lang.Math.fma(_t13, _t44, java.lang.Math.fma(_t16, _t45, java.lang.Math.fma(_t1, _t12, _t47))));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static DoubleQuat makeRotationLookAlong_lh_s4c0dc561_1_mulAdd(double dirX, double dirY, double dirZ, double _t12, double _t32, double _t33, double _t34, double _t43) {
        double _t1 = -dirZ;
        double _t13 = dirZ * _t12;
        double _t14 = dirX * _t12;
        double _t15 = dirY * _t12;
        double _t16 = -_t14;
        double _t18 = -_t13;
        double _t44 = _t32 * _t43;
        double _t45 = _t33 * _t43;
        double _t46 = _t34 * _t43;
        double _t47 = 1.0 - _t32 * _t43;
        double _t61 = _t14 * _t46 - _t15 * _t44;
        double _t63 = _t15 * _t45 - _t13 * _t46;
        double _t75 = _t13 * _t44 + (_t16 * _t45 + (_t32 * _t43 + (dirZ * _t12 + 1.0)));
        return makeRotationLookAlong_lh_s4c0dc561_2_mulAdd(dirZ, _t12, _t32, _t43, _t13, _t44, dirX * _t12 + _t45, _t33 * _t43 + _t16, _t13 * _t44 - _t14 * _t45, dirY * _t12 + _t61, dirY * _t12 - _t61, _t34 * _t43 + _t63, _t63 - _t34 * _t43, _t75, 0.5 * (1.0 / java.lang.Math.sqrt(_t75)), _t32 * _t43 + (_t18 * _t44 + (_t14 * _t45 + (_t1 * _t12 + 1.0))), dirZ * _t12 + (_t18 * _t44 + (_t14 * _t45 + _t47)), _t13 * _t44 + (_t16 * _t45 + (_t1 * _t12 + _t47)));
    }

    /** Piece 3 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static DoubleQuat makeRotationLookAlong_lh_s4c0dc561_2_fma(double dirZ, double _t12, double _t32, double _t43, double _t13, double _t44, double _t48, double _t53, double _t60, double _t66, double _t67, double _t71, double _t72, double _t75, double _sp1, double _t77, double _t78, double _t79) {
        double _sp3 = 0.5 * (1.0 / java.lang.Math.sqrt(_t78));
        double _sp4 = 0.5 * (1.0 / java.lang.Math.sqrt(_t77));
        double _sp2 = 0.5 * (1.0 / java.lang.Math.sqrt(_t79));
        double _sfx0, _sfx1, _sfx2, _sfx3;
        if (java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(_t32, _t43, _t60)) > 0.0) {
            _sfx0 = _sp1 * _t67;
            _sfx1 = _sp1 * _t53;
            _sfx2 = _sp1 * _t72;
            _sfx3 = 0.5 * java.lang.Math.sqrt(_t75);
        } else {
            if (_t44 > Math.max(_t60, _t13)) {
                _sfx0 = 0.5 * java.lang.Math.sqrt(_t77);
                _sfx1 = _sp4 * _t71;
                _sfx2 = _sp4 * _t48;
                _sfx3 = _sp4 * _t67;
            } else {
                if (_t60 > _t13) {
                    _sfx0 = _sp2 * _t71;
                    _sfx1 = 0.5 * java.lang.Math.sqrt(_t79);
                    _sfx2 = _sp2 * _t66;
                    _sfx3 = _sp2 * _t53;
                } else {
                    _sfx0 = _sp3 * _t48;
                    _sfx1 = _sp3 * _t66;
                    _sfx2 = 0.5 * java.lang.Math.sqrt(_t78);
                    _sfx3 = _sp3 * _t72;
                }
            }
        }
        return new DoubleQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /** Piece 3 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static DoubleQuat makeRotationLookAlong_lh_s4c0dc561_2_mulAdd(double dirZ, double _t12, double _t32, double _t43, double _t13, double _t44, double _t48, double _t53, double _t60, double _t66, double _t67, double _t71, double _t72, double _t75, double _sp1, double _t77, double _t78, double _t79) {
        double _sp3 = 0.5 * (1.0 / java.lang.Math.sqrt(_t78));
        double _sp4 = 0.5 * (1.0 / java.lang.Math.sqrt(_t77));
        double _sp2 = 0.5 * (1.0 / java.lang.Math.sqrt(_t79));
        double _sfx0, _sfx1, _sfx2, _sfx3;
        if (dirZ * _t12 + (_t32 * _t43 + _t60) > 0.0) {
            _sfx0 = _sp1 * _t67;
            _sfx1 = _sp1 * _t53;
            _sfx2 = _sp1 * _t72;
            _sfx3 = 0.5 * java.lang.Math.sqrt(_t75);
        } else {
            if (_t44 > Math.max(_t60, _t13)) {
                _sfx0 = 0.5 * java.lang.Math.sqrt(_t77);
                _sfx1 = _sp4 * _t71;
                _sfx2 = _sp4 * _t48;
                _sfx3 = _sp4 * _t67;
            } else {
                if (_t60 > _t13) {
                    _sfx0 = _sp2 * _t71;
                    _sfx1 = 0.5 * java.lang.Math.sqrt(_t79);
                    _sfx2 = _sp2 * _t66;
                    _sfx3 = _sp2 * _t53;
                } else {
                    _sfx0 = _sp3 * _t48;
                    _sfx1 = _sp3 * _t66;
                    _sfx2 = 0.5 * java.lang.Math.sqrt(_t78);
                    _sfx3 = _sp3 * _t72;
                }
            }
        }
        return new DoubleQuat(_sfx0, _sfx1, _sfx2, _sfx3);
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    private static DoubleQuat makeRotationLookAlong_lh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t19 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        double _t20 = 1.0 / java.lang.Math.sqrt(_t19);
        double _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32;
        if (_t19 == 0.0) {
            _t24 = 0.0;
            _t25 = 0.0;
            _t26 = 1.0;
            _t27 = 0.0;
            _t28 = 1.0;
            _t29 = 0.0;
            _t30 = 0.0;
            _t31 = 1.0;
            _t32 = 0.0;
        } else {
            _t24 = _t9;
            _t25 = _t10;
            _t26 = _t8;
            _t27 = upX * _t1 * 1.0;
            _t28 = upY * _t1 * 1.0;
            _t29 = upZ * _t1 * 1.0;
            _t30 = _t20 * _t9;
            _t31 = _t20 * _t8;
            _t32 = _t20 * _t10;
        }
        double _t41 = detCold(_t27, _t28, _t24, _t25);
        double _t42 = detCold(_t29, _t27, _t26, _t24);
        double _t43 = detCold(_t28, _t29, _t25, _t26);
        double _t45, _t46, _t50;
        if (java.lang.Math.abs(_t30) > java.lang.Math.abs(_t31)) {
            _t45 = 0.0;
            _t46 = -_t32;
            _t50 = _t30;
        } else {
            _t45 = _t32;
            _t46 = 0.0;
            _t50 = -_t31;
        }
        return makeRotationLookAlong_lh_degenerate_s76e68778_1_fma(epsilon, _t19, _t27, _t28, _t29, _t30, _t31, _t32, 1.0 + _t31, 1.0 - _t31, _t41, _t42, _t43, _t45, _t46, _t50, java.lang.Math.fma(_t41, _t41, java.lang.Math.fma(_t42, _t42, _t43 * _t43)));
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    private static DoubleQuat makeRotationLookAlong_lh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t19 = _t8 * _t8 + (_t9 * _t9 + _t10 * _t10);
        double _t20 = 1.0 / java.lang.Math.sqrt(_t19);
        double _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32;
        if (_t19 == 0.0) {
            _t24 = 0.0;
            _t25 = 0.0;
            _t26 = 1.0;
            _t27 = 0.0;
            _t28 = 1.0;
            _t29 = 0.0;
            _t30 = 0.0;
            _t31 = 1.0;
            _t32 = 0.0;
        } else {
            _t24 = _t9;
            _t25 = _t10;
            _t26 = _t8;
            _t27 = upX * _t1 * 1.0;
            _t28 = upY * _t1 * 1.0;
            _t29 = upZ * _t1 * 1.0;
            _t30 = _t20 * _t9;
            _t31 = _t20 * _t8;
            _t32 = _t20 * _t10;
        }
        double _t41 = detCold(_t27, _t28, _t24, _t25);
        double _t42 = detCold(_t29, _t27, _t26, _t24);
        double _t43 = detCold(_t28, _t29, _t25, _t26);
        double _t45, _t46, _t50;
        if (java.lang.Math.abs(_t30) > java.lang.Math.abs(_t31)) {
            _t45 = 0.0;
            _t46 = -_t32;
            _t50 = _t30;
        } else {
            _t45 = _t32;
            _t46 = 0.0;
            _t50 = -_t31;
        }
        return makeRotationLookAlong_lh_degenerate_s76e68778_1_mulAdd(epsilon, _t19, _t27, _t28, _t29, _t30, _t31, _t32, 1.0 + _t31, 1.0 - _t31, _t41, _t42, _t43, _t45, _t46, _t50, _t41 * _t41 + (_t42 * _t42 + _t43 * _t43));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private static DoubleQuat makeRotationLookAlong_lh_degenerate_s76e68778_1_fma(double epsilon, double _t19, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t38, double _t39, double _t41, double _t42, double _t43, double _t45, double _t46, double _t50, double _t54) {
        double _t57, _t58, _t59, _t61;
        if (_t54 <= epsilon * _t19 * java.lang.Math.fma(_t29, _t29, java.lang.Math.fma(_t27, _t27, _t28 * _t28))) {
            _t57 = _t45;
            _t58 = _t46;
            _t59 = _t50;
            _t61 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t45, _t45, java.lang.Math.fma(_t46, _t46, _t50 * _t50)));
        } else {
            _t57 = _t41;
            _t58 = _t43;
            _t59 = _t42;
            _t61 = 1.0 / java.lang.Math.sqrt(_t54);
        }
        double _t63 = _t61 * _t57;
        double _t64 = _t61 * _t58;
        double _t65 = -_t63;
        double _t66 = -_t64;
        double _t67 = _t61 * _t59;
        double _t93 = java.lang.Math.fma(_t64, _t31, java.lang.Math.fma(_t65, _t30, java.lang.Math.fma(_t61, _t58, _t38)));
        return makeRotationLookAlong_lh_degenerate_s4577925b_2_fma(_t30, _t31, _t38, _t39, _t58, _t59, _t61, -_t61, _t63, _t64, _t65, _t66, java.lang.Math.fma(_t61, _t57, _t30), java.lang.Math.fma(_t61, _t57, -_t30), java.lang.Math.fma(_t64, _t31, -(_t63 * _t30)), java.lang.Math.fma(_t63, _t32, -(_t67 * _t31)), java.lang.Math.fma(_t67, -_t30, java.lang.Math.fma(_t64, _t32, _t32)), java.lang.Math.fma(_t67, _t30, java.lang.Math.fma(_t66, _t32, _t32)), _t93, java.lang.Math.fma(_t61, _t58, java.lang.Math.fma(_t66, _t31, java.lang.Math.fma(_t63, _t30, _t39))), 0.5 * (1.0 / java.lang.Math.sqrt(_t93)));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private static DoubleQuat makeRotationLookAlong_lh_degenerate_s76e68778_1_mulAdd(double epsilon, double _t19, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t38, double _t39, double _t41, double _t42, double _t43, double _t45, double _t46, double _t50, double _t54) {
        double _t57, _t58, _t59, _t61;
        if (_t54 <= epsilon * _t19 * (_t29 * _t29 + (_t27 * _t27 + _t28 * _t28))) {
            _t57 = _t45;
            _t58 = _t46;
            _t59 = _t50;
            _t61 = 1.0 / java.lang.Math.sqrt(_t45 * _t45 + (_t46 * _t46 + _t50 * _t50));
        } else {
            _t57 = _t41;
            _t58 = _t43;
            _t59 = _t42;
            _t61 = 1.0 / java.lang.Math.sqrt(_t54);
        }
        double _t63 = _t61 * _t57;
        double _t64 = _t61 * _t58;
        double _t65 = -_t63;
        double _t66 = -_t64;
        double _t67 = _t61 * _t59;
        double _t93 = _t64 * _t31 + (_t65 * _t30 + (_t61 * _t58 + _t38));
        return makeRotationLookAlong_lh_degenerate_s4577925b_2_mulAdd(_t30, _t31, _t38, _t39, _t58, _t59, _t61, -_t61, _t63, _t64, _t65, _t66, _t61 * _t57 + _t30, _t61 * _t57 - _t30, _t64 * _t31 - _t63 * _t30, _t63 * _t32 - _t67 * _t31, _t64 * _t32 + _t32 - _t67 * _t30, _t67 * _t30 + (_t66 * _t32 + _t32), _t93, _t61 * _t58 + (_t66 * _t31 + (_t63 * _t30 + _t39)), 0.5 * (1.0 / java.lang.Math.sqrt(_t93)));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleQuat makeRotationLookAlong_rh_fma(Double3 dir, Double3 up, double epsilon) {
        double dirX = dir.x();
        double dirY = dir.y();
        double dirZ = dir.z();
        double upX = up.x();
        double upY = up.y();
        double upZ = up.z();
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t25 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t26 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t27 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t34 = java.lang.Math.fma(dirY, _t25, -(dirZ * _t26));
        double _t35 = java.lang.Math.fma(dirX, _t26, -(dirY * _t27));
        double _t36 = java.lang.Math.fma(dirZ, _t27, -dirX * _t25);
        double _t41 = java.lang.Math.fma(_t35, _t35, java.lang.Math.fma(_t34, _t34, _t36 * _t36));
        if (!(_t41 > java.lang.Math.fma(epsilon + 5.048709793414476E-29, java.lang.Math.fma(_t8, _t8, _t41), 2.2250738585072014E-308))) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_rh_sacb5e2cf_1_fma(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t7), _t34, _t35, _t36, 1.0 / java.lang.Math.sqrt(_t41));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleQuat makeRotationLookAlong_rh_mulAdd(Double3 dir, Double3 up, double epsilon) {
        double dirX = dir.x();
        double dirY = dir.y();
        double dirZ = dir.z();
        double upX = up.x();
        double upY = up.y();
        double upZ = up.z();
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t25 = upZ - dirZ * _sp0;
        double _t26 = upY - dirY * _sp0;
        double _t27 = upX - dirX * _sp0;
        double _t34 = dirY * _t25 - dirZ * _t26;
        double _t35 = dirX * _t26 - dirY * _t27;
        double _t36 = dirZ * _t27 - dirX * _t25;
        double _t41 = _t35 * _t35 + (_t34 * _t34 + _t36 * _t36);
        if (!(_t41 > (epsilon + 5.048709793414476E-29) * (_t8 * _t8 + _t41) + 2.2250738585072014E-308)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_rh_sacb5e2cf_1_mulAdd(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t7), _t34, _t35, _t36, 1.0 / java.lang.Math.sqrt(_t41));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleQuat makeRotationLookAlong_rh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t25 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t26 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t27 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t34 = java.lang.Math.fma(dirY, _t25, -(dirZ * _t26));
        double _t35 = java.lang.Math.fma(dirX, _t26, -(dirY * _t27));
        double _t36 = java.lang.Math.fma(dirZ, _t27, -dirX * _t25);
        double _t41 = java.lang.Math.fma(_t35, _t35, java.lang.Math.fma(_t34, _t34, _t36 * _t36));
        if (!(_t41 > java.lang.Math.fma(epsilon + 5.048709793414476E-29, java.lang.Math.fma(_t8, _t8, _t41), 2.2250738585072014E-308))) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_rh_sacb5e2cf_1_fma(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t7), _t34, _t35, _t36, 1.0 / java.lang.Math.sqrt(_t41));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleQuat makeRotationLookAlong_rh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t25 = upZ - dirZ * _sp0;
        double _t26 = upY - dirY * _sp0;
        double _t27 = upX - dirX * _sp0;
        double _t34 = dirY * _t25 - dirZ * _t26;
        double _t35 = dirX * _t26 - dirY * _t27;
        double _t36 = dirZ * _t27 - dirX * _t25;
        double _t41 = _t35 * _t35 + (_t34 * _t34 + _t36 * _t36);
        if (!(_t41 > (epsilon + 5.048709793414476E-29) * (_t8 * _t8 + _t41) + 2.2250738585072014E-308)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_rh_sacb5e2cf_1_mulAdd(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t7), _t34, _t35, _t36, 1.0 / java.lang.Math.sqrt(_t41));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static DoubleQuat makeRotationLookAlong_rh_sacb5e2cf_1_fma(double dirX, double dirY, double dirZ, double _t13, double _t34, double _t35, double _t36, double _t45) {
        double _t0 = -dirZ;
        double _t14 = dirX * _t13;
        double _t15 = dirZ * _t13;
        double _t16 = dirY * _t13;
        double _t18 = -_t15;
        double _t19 = -_t14;
        double _t20 = java.lang.Math.fma(dirZ, _t13, 1.0);
        double _t37 = -_t34;
        double _t46 = _t35 * _t45;
        double _t47 = _t34 * _t45;
        double _t48 = _t36 * _t45;
        double _t63 = java.lang.Math.fma(_t16, _t47, -(_t14 * _t48));
        double _t64 = java.lang.Math.fma(_t15, _t48, -_t16 * _t46);
        double _t76 = java.lang.Math.fma(_t34, _t45, java.lang.Math.fma(_t19, _t46, java.lang.Math.fma(_t15, _t47, _t20)));
        double _t77 = java.lang.Math.fma(_t14, _t46, java.lang.Math.fma(_t18, _t47, java.lang.Math.fma(_t34, _t45, java.lang.Math.fma(_t0, _t13, 1.0))));
        double _t78 = java.lang.Math.fma(_t14, _t46, java.lang.Math.fma(_t18, _t47, java.lang.Math.fma(_t37, _t45, _t20)));
        return makeRotationLookAlong_rh_sf0b2d43c_2_fma(_t13, _t34, _t45, _t0, _t15, _t18, _t19, _t37, _t46, _t47, java.lang.Math.fma(dirX, _t13, _t46), java.lang.Math.fma(_t35, _t45, _t19), java.lang.Math.fma(_t14, _t46, -(_t15 * _t47)), java.lang.Math.fma(-dirY, _t13, _t63), -_t16 - _t63, java.lang.Math.fma(_t36, _t45, _t64), java.lang.Math.fma(-_t36, _t45, _t64), _t76, _t77, _t78, 0.5 * (1.0 / java.lang.Math.sqrt(_t76)), 0.5 * (1.0 / java.lang.Math.sqrt(_t77)), 0.5 * (1.0 / java.lang.Math.sqrt(_t78)));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static DoubleQuat makeRotationLookAlong_rh_sacb5e2cf_1_mulAdd(double dirX, double dirY, double dirZ, double _t13, double _t34, double _t35, double _t36, double _t45) {
        double _t0 = -dirZ;
        double _t14 = dirX * _t13;
        double _t15 = dirZ * _t13;
        double _t16 = dirY * _t13;
        double _t18 = -_t15;
        double _t19 = -_t14;
        double _t20 = dirZ * _t13 + 1.0;
        double _t37 = -_t34;
        double _t46 = _t35 * _t45;
        double _t47 = _t34 * _t45;
        double _t48 = _t36 * _t45;
        double _t63 = _t16 * _t47 - _t14 * _t48;
        double _t64 = _t15 * _t48 - _t16 * _t46;
        double _t76 = _t34 * _t45 + (_t19 * _t46 + (_t15 * _t47 + _t20));
        double _t77 = _t14 * _t46 + (_t18 * _t47 + (_t34 * _t45 + (_t0 * _t13 + 1.0)));
        double _t78 = _t14 * _t46 + (_t18 * _t47 + (_t37 * _t45 + _t20));
        return makeRotationLookAlong_rh_sf0b2d43c_2_mulAdd(_t13, _t34, _t45, _t0, _t15, _t18, _t19, _t37, _t46, _t47, dirX * _t13 + _t46, _t35 * _t45 + _t19, _t14 * _t46 - _t15 * _t47, _t63 - dirY * _t13, -_t16 - _t63, _t36 * _t45 + _t64, _t64 - _t36 * _t45, _t76, _t77, _t78, 0.5 * (1.0 / java.lang.Math.sqrt(_t76)), 0.5 * (1.0 / java.lang.Math.sqrt(_t77)), 0.5 * (1.0 / java.lang.Math.sqrt(_t78)));
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    private static DoubleQuat makeRotationLookAlong_rh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t19 = java.lang.Math.fma(_t8, _t8, java.lang.Math.fma(_t9, _t9, _t10 * _t10));
        double _t20 = 1.0 / java.lang.Math.sqrt(_t19);
        double _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32;
        if (_t19 == 0.0) {
            _t24 = 0.0;
            _t25 = 0.0;
            _t26 = -1.0;
            _t27 = 0.0;
            _t28 = 1.0;
            _t29 = 0.0;
            _t30 = 0.0;
            _t31 = -1.0;
            _t32 = 0.0;
        } else {
            _t24 = _t9;
            _t25 = _t10;
            _t26 = _t8;
            _t27 = upX * _t1 * 1.0;
            _t28 = upY * _t1 * 1.0;
            _t29 = upZ * _t1 * 1.0;
            _t30 = _t20 * _t9;
            _t31 = _t20 * _t8;
            _t32 = _t20 * _t10;
        }
        double _t35 = -_t32;
        double _t36 = -_t31;
        double _t45, _t46, _t50;
        if (java.lang.Math.abs(_t30) > java.lang.Math.abs(_t31)) {
            _t45 = 0.0;
            _t46 = _t35;
            _t50 = _t30;
        } else {
            _t45 = _t32;
            _t46 = 0.0;
            _t50 = _t36;
        }
        return makeRotationLookAlong_rh_degenerate_sf59a41da_1_fma(epsilon, _t19, _t27, _t28, _t29, _t30, _t31, _t32, _t35, _t36, 1.0 - _t31, 1.0 + _t31, detCold(_t24, _t25, _t27, _t28), detCold(_t26, _t24, _t29, _t27), detCold(_t25, _t26, _t28, _t29), _t45, _t46, _t50);
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    private static DoubleQuat makeRotationLookAlong_rh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t0 = unitScale(dirX, dirY, dirZ);
        double _t1 = unitScale(upX, upY, upZ);
        double _t8 = dirZ * _t0;
        double _t9 = dirX * _t0;
        double _t10 = dirY * _t0;
        double _t19 = _t8 * _t8 + (_t9 * _t9 + _t10 * _t10);
        double _t20 = 1.0 / java.lang.Math.sqrt(_t19);
        double _t24, _t25, _t26, _t27, _t28, _t29, _t30, _t31, _t32;
        if (_t19 == 0.0) {
            _t24 = 0.0;
            _t25 = 0.0;
            _t26 = -1.0;
            _t27 = 0.0;
            _t28 = 1.0;
            _t29 = 0.0;
            _t30 = 0.0;
            _t31 = -1.0;
            _t32 = 0.0;
        } else {
            _t24 = _t9;
            _t25 = _t10;
            _t26 = _t8;
            _t27 = upX * _t1 * 1.0;
            _t28 = upY * _t1 * 1.0;
            _t29 = upZ * _t1 * 1.0;
            _t30 = _t20 * _t9;
            _t31 = _t20 * _t8;
            _t32 = _t20 * _t10;
        }
        double _t35 = -_t32;
        double _t36 = -_t31;
        double _t45, _t46, _t50;
        if (java.lang.Math.abs(_t30) > java.lang.Math.abs(_t31)) {
            _t45 = 0.0;
            _t46 = _t35;
            _t50 = _t30;
        } else {
            _t45 = _t32;
            _t46 = 0.0;
            _t50 = _t36;
        }
        return makeRotationLookAlong_rh_degenerate_sf59a41da_1_mulAdd(epsilon, _t19, _t27, _t28, _t29, _t30, _t31, _t32, _t35, _t36, 1.0 - _t31, 1.0 + _t31, detCold(_t24, _t25, _t27, _t28), detCold(_t26, _t24, _t29, _t27), detCold(_t25, _t26, _t28, _t29), _t45, _t46, _t50);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private static DoubleQuat makeRotationLookAlong_rh_degenerate_sf59a41da_1_fma(double epsilon, double _t19, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t35, double _t36, double _t38, double _t39, double _t41, double _t42, double _t43, double _t45, double _t46, double _t50) {
        double _t54 = java.lang.Math.fma(_t41, _t41, java.lang.Math.fma(_t42, _t42, _t43 * _t43));
        double _t57, _t58, _t59, _t61;
        if (_t54 <= epsilon * _t19 * java.lang.Math.fma(_t29, _t29, java.lang.Math.fma(_t27, _t27, _t28 * _t28))) {
            _t57 = _t45;
            _t58 = _t46;
            _t59 = _t50;
            _t61 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t45, _t45, java.lang.Math.fma(_t46, _t46, _t50 * _t50)));
        } else {
            _t57 = _t41;
            _t58 = _t43;
            _t59 = _t42;
            _t61 = 1.0 / java.lang.Math.sqrt(_t54);
        }
        double _t63 = _t61 * _t57;
        double _t64 = _t61 * _t58;
        double _t65 = -_t63;
        double _t66 = -_t64;
        double _t67 = _t61 * _t59;
        return makeRotationLookAlong_rh_degenerate_sbd49e209_2_fma(_t30, _t31, _t36, _t38, _t39, _t58, _t59, _t61, -_t61, _t63, _t64, _t65, _t66, java.lang.Math.fma(_t61, _t57, _t30), java.lang.Math.fma(_t61, _t57, -_t30), java.lang.Math.fma(_t63, _t30, -(_t64 * _t31)), java.lang.Math.fma(_t67, _t31, -(_t63 * _t32)), java.lang.Math.fma(_t66, _t32, java.lang.Math.fma(_t67, _t30, _t35)), java.lang.Math.fma(_t64, _t32, java.lang.Math.fma(_t67, -_t30, _t35)), java.lang.Math.fma(_t63, _t30, java.lang.Math.fma(_t66, _t31, java.lang.Math.fma(_t61, _t58, _t38))), java.lang.Math.fma(_t61, _t58, java.lang.Math.fma(_t65, _t30, java.lang.Math.fma(_t64, _t31, _t39))));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private static DoubleQuat makeRotationLookAlong_rh_degenerate_sf59a41da_1_mulAdd(double epsilon, double _t19, double _t27, double _t28, double _t29, double _t30, double _t31, double _t32, double _t35, double _t36, double _t38, double _t39, double _t41, double _t42, double _t43, double _t45, double _t46, double _t50) {
        double _t54 = _t41 * _t41 + (_t42 * _t42 + _t43 * _t43);
        double _t57, _t58, _t59, _t61;
        if (_t54 <= epsilon * _t19 * (_t29 * _t29 + (_t27 * _t27 + _t28 * _t28))) {
            _t57 = _t45;
            _t58 = _t46;
            _t59 = _t50;
            _t61 = 1.0 / java.lang.Math.sqrt(_t45 * _t45 + (_t46 * _t46 + _t50 * _t50));
        } else {
            _t57 = _t41;
            _t58 = _t43;
            _t59 = _t42;
            _t61 = 1.0 / java.lang.Math.sqrt(_t54);
        }
        double _t63 = _t61 * _t57;
        double _t64 = _t61 * _t58;
        double _t65 = -_t63;
        double _t66 = -_t64;
        double _t67 = _t61 * _t59;
        return makeRotationLookAlong_rh_degenerate_sbd49e209_2_mulAdd(_t30, _t31, _t36, _t38, _t39, _t58, _t59, _t61, -_t61, _t63, _t64, _t65, _t66, _t61 * _t57 + _t30, _t61 * _t57 - _t30, _t63 * _t30 - _t64 * _t31, _t67 * _t31 - _t63 * _t32, _t66 * _t32 + (_t67 * _t30 + _t35), _t64 * _t32 + (_t35 - _t67 * _t30), _t63 * _t30 + (_t66 * _t31 + (_t61 * _t58 + _t38)), _t61 * _t58 + (_t65 * _t30 + (_t64 * _t31 + _t39)));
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
     *        place of {@code up}); the overload without it uses {@code 2^-94}
     * @param handedness the handedness of the coordinate system to map into
     * @return the resulting quaternion
     */
    public static DoubleQuat makeRotationLookAlong(Double3 dir, Double3 up, double epsilon, Handedness handedness) {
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
     *        place of {@code up}); the overload without it uses {@code 2^-94}
     * @param handedness the handedness of the coordinate system to map into
     * @return the resulting quaternion
     */
    public static DoubleQuat makeRotationLookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, Handedness handedness) {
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
     *        place of {@code up}); the overload without it uses {@code 2^-94}
     * @return the resulting quaternion
     */
    public static DoubleQuat makeRotationLookAlong(Double3 dir, Double3 up, double epsilon) { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dir, up, epsilon) : makeRotationLookAlong_rh_mulAdd(dir, up, epsilon); }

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
     *        place of {@code up}); the overload without it uses {@code 2^-94}
     * @return the resulting quaternion
     */
    public static DoubleQuat makeRotationLookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon) : makeRotationLookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon); }

    /**
     * Create the rotation that maps {@code fromDir} onto {@code toDir} (for opposite vectors an
     * arbitrary perpendicular rotation axis is chosen).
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
     * @return the resulting quaternion
     */
    public static DoubleQuat makeRotationTo(Double3 fromDir, Double3 toDir) {
        return makeRotationTo(fromDir.x(), fromDir.y(), fromDir.z(), toDir.x(), toDir.y(), toDir.z());
    }

    /** Private tail of {@code makeRotationTo}; reached only through it. */
    private static DoubleQuat makeRotationTo_s6ca4b61d_tail_fma(double _t15, double _t13, double _t16, double _t22, double _t17, double _t18, double _t19, double _t24) {
        double _t29 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t15, _t15, java.lang.Math.fma(_t13, _t13, _t16 * _t16)));
        double _t31 = java.lang.Math.fma(0.25, _t22 * _t22, java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19)));
        double _t32 = 1.0 / java.lang.Math.sqrt(_t31);
        double _t33 = _t31 > _t24 ? _t24 : 0.0;
        if (_t33 > 1.0E-13) {
            return new DoubleQuat(_t18 * _t32, _t19 * _t32, _t17 * _t32, _t32 * _t33);
        } else {
            return new DoubleQuat(_t29 * _t13, _t29 * _t16, _t29 * _t15, 0.0);
        }
    }

    /** Private tail of {@code makeRotationTo}; reached only through it. */
    private static DoubleQuat makeRotationTo_s6ca4b61d_tail_mulAdd(double _t15, double _t13, double _t16, double _t22, double _t17, double _t18, double _t19, double _t24) {
        double _t29 = 1.0 / java.lang.Math.sqrt(_t15 * _t15 + (_t13 * _t13 + _t16 * _t16));
        double _t31 = 0.25 * (_t22 * _t22) + (_t17 * _t17 + (_t18 * _t18 + _t19 * _t19));
        double _t32 = 1.0 / java.lang.Math.sqrt(_t31);
        double _t33 = _t31 > _t24 ? _t24 : 0.0;
        if (_t33 > 1.0E-13) {
            return new DoubleQuat(_t18 * _t32, _t19 * _t32, _t17 * _t32, _t32 * _t33);
        } else {
            return new DoubleQuat(_t29 * _t13, _t29 * _t16, _t29 * _t15, 0.0);
        }
    }

    /**
     * Create the rotation that maps ({@code fromDirX}, {@code fromDirY}, {@code fromDirZ}) onto
     * ({@code toDirX}, {@code toDirY}, {@code toDirZ}) (for opposite vectors an arbitrary
     * perpendicular rotation axis is chosen).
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
     * @return the resulting quaternion
     */
    public static DoubleQuat makeRotationTo(double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t4 = fromDirZ + toDirZ;
            double _t5 = fromDirX + toDirX;
            double _t6 = fromDirY + toDirY;
            double _t13, _t15, _t16;
            if (java.lang.Math.abs(fromDirZ) < java.lang.Math.abs(fromDirX)) {
                _t13 = fromDirY;
                _t15 = 0.0;
                _t16 = -fromDirX;
            } else {
                _t13 = 0.0;
                _t15 = -fromDirY;
                _t16 = fromDirZ;
            }
            double _t22 = java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t5, _t5, _t6 * _t6));
            return makeRotationTo_s6ca4b61d_tail_fma(_t15, _t13, _t16, _t22, java.lang.Math.fma(fromDirX, _t6, -fromDirY * _t5), java.lang.Math.fma(fromDirY, _t4, -(fromDirZ * _t6)), java.lang.Math.fma(fromDirZ, _t5, -fromDirX * _t4), 0.5 * _t22);
        } else {
            double _t4 = fromDirZ + toDirZ;
            double _t5 = fromDirX + toDirX;
            double _t6 = fromDirY + toDirY;
            double _t13, _t15, _t16;
            if (java.lang.Math.abs(fromDirZ) < java.lang.Math.abs(fromDirX)) {
                _t13 = fromDirY;
                _t15 = 0.0;
                _t16 = -fromDirX;
            } else {
                _t13 = 0.0;
                _t15 = -fromDirY;
                _t16 = fromDirZ;
            }
            double _t22 = _t4 * _t4 + (_t5 * _t5 + _t6 * _t6);
            return makeRotationTo_s6ca4b61d_tail_mulAdd(_t15, _t13, _t16, _t22, fromDirX * _t6 - fromDirY * _t5, fromDirY * _t4 - fromDirZ * _t6, fromDirZ * _t5 - fromDirX * _t4, 0.5 * _t22);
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
     *        without it uses {@code 1e-13}
     * @return the resulting quaternion
     */
    public static DoubleQuat makeRotationTo(Double3 fromDir, Double3 toDir, double epsilon) {
        return makeRotationTo(fromDir.x(), fromDir.y(), fromDir.z(), toDir.x(), toDir.y(), toDir.z(), epsilon);
    }

    /** Private tail of {@code makeRotationTo}; reached only through it. */
    private static DoubleQuat makeRotationTo_s640110ac_tail_fma(double _t15, double _t13, double _t16, double _t22, double _t17, double _t18, double _t19, double _t24, double epsilon) {
        double _t29 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t15, _t15, java.lang.Math.fma(_t13, _t13, _t16 * _t16)));
        double _t31 = java.lang.Math.fma(0.25, _t22 * _t22, java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19)));
        double _t32 = 1.0 / java.lang.Math.sqrt(_t31);
        double _t33 = _t31 > _t24 ? _t24 : 0.0;
        if (_t33 > epsilon) {
            return new DoubleQuat(_t18 * _t32, _t19 * _t32, _t17 * _t32, _t32 * _t33);
        } else {
            return new DoubleQuat(_t29 * _t13, _t29 * _t16, _t29 * _t15, 0.0);
        }
    }

    /** Private tail of {@code makeRotationTo}; reached only through it. */
    private static DoubleQuat makeRotationTo_s640110ac_tail_mulAdd(double _t15, double _t13, double _t16, double _t22, double _t17, double _t18, double _t19, double _t24, double epsilon) {
        double _t29 = 1.0 / java.lang.Math.sqrt(_t15 * _t15 + (_t13 * _t13 + _t16 * _t16));
        double _t31 = 0.25 * (_t22 * _t22) + (_t17 * _t17 + (_t18 * _t18 + _t19 * _t19));
        double _t32 = 1.0 / java.lang.Math.sqrt(_t31);
        double _t33 = _t31 > _t24 ? _t24 : 0.0;
        if (_t33 > epsilon) {
            return new DoubleQuat(_t18 * _t32, _t19 * _t32, _t17 * _t32, _t32 * _t33);
        } else {
            return new DoubleQuat(_t29 * _t13, _t29 * _t16, _t29 * _t15, 0.0);
        }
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
     *        without it uses {@code 1e-13}
     * @return the resulting quaternion
     */
    public static DoubleQuat makeRotationTo(double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ, double epsilon) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t4 = fromDirZ + toDirZ;
            double _t5 = fromDirX + toDirX;
            double _t6 = fromDirY + toDirY;
            double _t13, _t15, _t16;
            if (java.lang.Math.abs(fromDirZ) < java.lang.Math.abs(fromDirX)) {
                _t13 = fromDirY;
                _t15 = 0.0;
                _t16 = -fromDirX;
            } else {
                _t13 = 0.0;
                _t15 = -fromDirY;
                _t16 = fromDirZ;
            }
            double _t22 = java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t5, _t5, _t6 * _t6));
            return makeRotationTo_s640110ac_tail_fma(_t15, _t13, _t16, _t22, java.lang.Math.fma(fromDirX, _t6, -fromDirY * _t5), java.lang.Math.fma(fromDirY, _t4, -(fromDirZ * _t6)), java.lang.Math.fma(fromDirZ, _t5, -fromDirX * _t4), 0.5 * _t22, epsilon);
        } else {
            double _t4 = fromDirZ + toDirZ;
            double _t5 = fromDirX + toDirX;
            double _t6 = fromDirY + toDirY;
            double _t13, _t15, _t16;
            if (java.lang.Math.abs(fromDirZ) < java.lang.Math.abs(fromDirX)) {
                _t13 = fromDirY;
                _t15 = 0.0;
                _t16 = -fromDirX;
            } else {
                _t13 = 0.0;
                _t15 = -fromDirY;
                _t16 = fromDirZ;
            }
            double _t22 = _t4 * _t4 + (_t5 * _t5 + _t6 * _t6);
            return makeRotationTo_s640110ac_tail_mulAdd(_t15, _t13, _t16, _t22, fromDirX * _t6 - fromDirY * _t5, fromDirY * _t4 - fromDirZ * _t6, fromDirZ * _t5 - fromDirX * _t4, 0.5 * _t22, epsilon);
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
    public static DoubleQuat makeRotationX(double angle) {
        double _t0 = 0.5 * angle;
        return new DoubleQuat(Math.sinWithCos(_t0), 0.0, 0.0, Math.cosWithSin(_t0));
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
    public static DoubleQuat makeRotationXYZ(double angleX, double angleY, double angleZ) {
        if (org.joml2.internal.FmaSwitch.ON) {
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
            return new DoubleQuat(java.lang.Math.fma(_t9, _t5, _t10 * _t8), java.lang.Math.fma(_t10, _t5, _t9 * -_t8), java.lang.Math.fma(_t11, _t5, _t12 * _t8), java.lang.Math.fma(_t12, _t5, _t11 * -_t8));
        } else {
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
            return new DoubleQuat(_t9 * _t5 + _t10 * _t8, _t10 * _t5 - _t9 * _t8, _t11 * _t5 + _t12 * _t8, _t12 * _t5 - _t11 * _t8);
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
    public static DoubleQuat makeRotationXZY(double angleX, double angleZ, double angleY) {
        if (org.joml2.internal.FmaSwitch.ON) {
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
            return new DoubleQuat(java.lang.Math.fma(_t9, _t5, -(_t10 * _t8)), java.lang.Math.fma(_t11, _t8, -(_t12 * _t5)), java.lang.Math.fma(_t9, _t8, _t10 * _t5), java.lang.Math.fma(_t12, _t8, _t11 * _t5));
        } else {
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
            return new DoubleQuat(_t9 * _t5 - _t10 * _t8, _t11 * _t8 - _t12 * _t5, _t9 * _t8 + _t10 * _t5, _t12 * _t8 + _t11 * _t5);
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
    public static DoubleQuat makeRotationY(double angle) {
        double _t0 = 0.5 * angle;
        return new DoubleQuat(0.0, Math.sinWithCos(_t0), 0.0, Math.cosWithSin(_t0));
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
    public static DoubleQuat makeRotationYXZ(double angleY, double angleX, double angleZ) {
        if (org.joml2.internal.FmaSwitch.ON) {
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
            return new DoubleQuat(java.lang.Math.fma(_t9, _t5, _t10 * _t8), java.lang.Math.fma(_t10, _t5, -(_t9 * _t8)), java.lang.Math.fma(_t11, _t8, -(_t12 * _t5)), java.lang.Math.fma(_t12, _t8, _t11 * _t5));
        } else {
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
            return new DoubleQuat(_t9 * _t5 + _t10 * _t8, _t10 * _t5 - _t9 * _t8, _t11 * _t8 - _t12 * _t5, _t12 * _t8 + _t11 * _t5);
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
    public static DoubleQuat makeRotationYZX(double angleY, double angleZ, double angleX) {
        if (org.joml2.internal.FmaSwitch.ON) {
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
            return new DoubleQuat(java.lang.Math.fma(_t9, _t5, _t10 * _t8), java.lang.Math.fma(_t11, _t5, _t12 * _t8), java.lang.Math.fma(_t12, _t5, _t11 * -_t8), java.lang.Math.fma(_t10, _t5, _t9 * -_t8));
        } else {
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
            return new DoubleQuat(_t9 * _t5 + _t10 * _t8, _t11 * _t5 + _t12 * _t8, _t12 * _t5 - _t11 * _t8, _t10 * _t5 - _t9 * _t8);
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
    public static DoubleQuat makeRotationZ(double angle) {
        double _t0 = 0.5 * angle;
        return new DoubleQuat(0.0, 0.0, Math.sinWithCos(_t0), Math.cosWithSin(_t0));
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
    public static DoubleQuat makeRotationZXY(double angleZ, double angleX, double angleY) {
        if (org.joml2.internal.FmaSwitch.ON) {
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
            return new DoubleQuat(java.lang.Math.fma(_t9, _t5, _t10 * -_t8), java.lang.Math.fma(_t11, _t5, _t12 * _t8), java.lang.Math.fma(_t9, _t8, _t10 * _t5), java.lang.Math.fma(_t12, _t5, _t11 * -_t8));
        } else {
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
            return new DoubleQuat(_t9 * _t5 - _t10 * _t8, _t11 * _t5 + _t12 * _t8, _t9 * _t8 + _t10 * _t5, _t12 * _t5 - _t11 * _t8);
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
    public static DoubleQuat makeRotationZYX(double angleZ, double angleY, double angleX) {
        if (org.joml2.internal.FmaSwitch.ON) {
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
            return new DoubleQuat(java.lang.Math.fma(_t9, _t5, -(_t10 * _t8)), java.lang.Math.fma(_t11, _t8, _t12 * _t5), java.lang.Math.fma(_t12, _t8, -(_t11 * _t5)), java.lang.Math.fma(_t10, _t5, _t9 * _t8));
        } else {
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
            return new DoubleQuat(_t9 * _t5 - _t10 * _t8, _t11 * _t8 + _t12 * _t5, _t12 * _t8 - _t11 * _t5, _t10 * _t5 + _t9 * _t8);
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
    public DoubleQuat preRotateX(double angle) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            return new DoubleQuat(java.lang.Math.fma(this.x, _t1, this.w * _t2), java.lang.Math.fma(this.y, _t1, -(this.z * _t2)), java.lang.Math.fma(this.y, _t2, this.z * _t1), java.lang.Math.fma(this.w, _t1, -(this.x * _t2)));
        } else {
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            return new DoubleQuat(this.x * _t1 + this.w * _t2, this.y * _t1 - this.z * _t2, this.y * _t2 + this.z * _t1, this.w * _t1 - this.x * _t2);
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
    public DoubleQuat preRotateY(double angle) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            return new DoubleQuat(java.lang.Math.fma(this.x, _t1, this.z * _t2), java.lang.Math.fma(this.y, _t1, this.w * _t2), java.lang.Math.fma(this.z, _t1, -(this.x * _t2)), java.lang.Math.fma(this.w, _t1, -(this.y * _t2)));
        } else {
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            return new DoubleQuat(this.x * _t1 + this.z * _t2, this.y * _t1 + this.w * _t2, this.z * _t1 - this.x * _t2, this.w * _t1 - this.y * _t2);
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
    public DoubleQuat preRotateZ(double angle) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            return new DoubleQuat(java.lang.Math.fma(this.x, _t1, -(this.y * _t2)), java.lang.Math.fma(this.x, _t2, this.y * _t1), java.lang.Math.fma(this.z, _t1, this.w * _t2), java.lang.Math.fma(this.w, _t1, -(this.z * _t2)));
        } else {
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            return new DoubleQuat(this.x * _t1 - this.y * _t2, this.x * _t2 + this.y * _t1, this.z * _t1 + this.w * _t2, this.w * _t1 - this.z * _t2);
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
    public DoubleQuat rotateAxis(double angle, Double3 axis) {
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
    public DoubleQuat rotateAxis(double angle, double axisX, double axisY, double axisZ) {
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return rotateX(axisX * angle);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return rotateY(axisY * angle);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return rotateZ(axisZ * angle);
        if (!org.joml2.internal.FmaSwitch.ON) return rotateAxis_mulAdd(angle, axisX, axisY, axisZ);
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        double _t3 = axisX * _t2;
        double _t4 = axisZ * _t2;
        double _t5 = axisY * _t2;
        return new DoubleQuat(java.lang.Math.fma(this.x, _t1, this.w * _t3) + java.lang.Math.fma(this.y, _t4, -(this.z * _t5)), java.lang.Math.fma(this.y, _t1, this.z * _t3) + java.lang.Math.fma(this.w, _t5, -this.x * _t4), java.lang.Math.fma(this.x, _t5, this.w * _t4) + java.lang.Math.fma(this.z, _t1, -(this.y * _t3)), java.lang.Math.fma(this.w, _t1, -this.x * _t3) - java.lang.Math.fma(this.y, _t5, this.z * _t4));
    }

    /** {@code rotateAxis} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat rotateAxis_mulAdd(double angle, double axisX, double axisY, double axisZ) {
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        double _t3 = axisX * _t2;
        double _t4 = axisZ * _t2;
        double _t5 = axisY * _t2;
        return new DoubleQuat(this.x * _t1 + this.w * _t3 + (this.y * _t4 - this.z * _t5), this.y * _t1 + this.z * _t3 + (this.w * _t5 - this.x * _t4), this.x * _t5 + this.w * _t4 + (this.z * _t1 - this.y * _t3), this.w * _t1 - this.x * _t3 - (this.y * _t5 + this.z * _t4));
    }

    /**
     * Apply the rotation that maps {@code fromDir} onto {@code toDir} (for opposite vectors an
     * arbitrary perpendicular rotation axis is chosen) to this quaternion.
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
     * @return the resulting quaternion
     */
    public DoubleQuat rotateTo(Double3 fromDir, Double3 toDir) {
        double fromDirX = fromDir.x();
        double fromDirY = fromDir.y();
        double fromDirZ = fromDir.z();
        double toDirX = toDir.x();
        double toDirY = toDir.y();
        double toDirZ = toDir.z();
        if (!org.joml2.internal.FmaSwitch.ON) return rotateTo_mulAdd(fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ);
        double _t4 = fromDirZ + toDirZ;
        double _t5 = fromDirX + toDirX;
        double _t6 = fromDirY + toDirY;
        double _t13, _t15, _t16;
        if (java.lang.Math.abs(fromDirZ) < java.lang.Math.abs(fromDirX)) {
            _t13 = fromDirY;
            _t15 = 0.0;
            _t16 = -fromDirX;
        } else {
            _t13 = 0.0;
            _t15 = -fromDirY;
            _t16 = fromDirZ;
        }
        double _t17 = java.lang.Math.fma(fromDirX, _t6, -fromDirY * _t5);
        double _t18 = java.lang.Math.fma(fromDirY, _t4, -(fromDirZ * _t6));
        double _t19 = java.lang.Math.fma(fromDirZ, _t5, -fromDirX * _t4);
        double _t22 = java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t5, _t5, _t6 * _t6));
        double _t24 = 0.5 * _t22;
        double _t34 = java.lang.Math.fma(0.25, _t22 * _t22, java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19)));
        return rotateTo_s6ca4b61d_tail_fma(_t34 > _t24 ? _t24 : 0.0, _t18, 1.0 / java.lang.Math.sqrt(_t34), 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t15, _t15, java.lang.Math.fma(_t13, _t13, _t16 * _t16))), _t13, _t17, _t15, _t19, _t16);
    }

    /** Private tail of {@code rotateTo}; reached only through it. */
    private DoubleQuat rotateTo_s6ca4b61d_tail_fma(double _t39, double _t18, double _t35, double _t29, double _t13, double _t17, double _t15, double _t19, double _t16) {
        double _t41, _t42, _t43, _t44;
        if (_t39 > 1.0E-13) {
            _t41 = _t18 * _t35;
            _t42 = _t17 * _t35;
            _t43 = _t19 * _t35;
            _t44 = _t35 * _t39;
        } else {
            _t41 = _t29 * _t13;
            _t42 = _t29 * _t15;
            _t43 = _t29 * _t16;
            _t44 = 0.0;
        }
        return new DoubleQuat(java.lang.Math.fma(this.x, _t44, this.w * _t41) + java.lang.Math.fma(this.y, _t42, -(this.z * _t43)), java.lang.Math.fma(this.y, _t44, this.z * _t41) + java.lang.Math.fma(this.w, _t43, -this.x * _t42), java.lang.Math.fma(this.x, _t43, this.w * _t42) + java.lang.Math.fma(this.z, _t44, -(this.y * _t41)), java.lang.Math.fma(this.w, _t44, -this.x * _t41) - java.lang.Math.fma(this.y, _t43, this.z * _t42));
    }

    /** Private tail of {@code rotateTo}; reached only through it. */
    private DoubleQuat rotateTo_s6ca4b61d_tail_mulAdd(double _t39, double _t18, double _t35, double _t29, double _t13, double _t17, double _t15, double _t19, double _t16) {
        double _t41, _t42, _t43, _t44;
        if (_t39 > 1.0E-13) {
            _t41 = _t18 * _t35;
            _t42 = _t17 * _t35;
            _t43 = _t19 * _t35;
            _t44 = _t35 * _t39;
        } else {
            _t41 = _t29 * _t13;
            _t42 = _t29 * _t15;
            _t43 = _t29 * _t16;
            _t44 = 0.0;
        }
        return new DoubleQuat(this.x * _t44 + this.w * _t41 + (this.y * _t42 - this.z * _t43), this.y * _t44 + this.z * _t41 + (this.w * _t43 - this.x * _t42), this.x * _t43 + this.w * _t42 + (this.z * _t44 - this.y * _t41), this.w * _t44 - this.x * _t41 - (this.y * _t43 + this.z * _t42));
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
     * @return the resulting quaternion
     */
    public DoubleQuat rotateTo(double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateTo_mulAdd(fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ);
        double _t4 = fromDirZ + toDirZ;
        double _t5 = fromDirX + toDirX;
        double _t6 = fromDirY + toDirY;
        double _t13, _t15, _t16;
        if (java.lang.Math.abs(fromDirZ) < java.lang.Math.abs(fromDirX)) {
            _t13 = fromDirY;
            _t15 = 0.0;
            _t16 = -fromDirX;
        } else {
            _t13 = 0.0;
            _t15 = -fromDirY;
            _t16 = fromDirZ;
        }
        double _t17 = java.lang.Math.fma(fromDirX, _t6, -fromDirY * _t5);
        double _t18 = java.lang.Math.fma(fromDirY, _t4, -(fromDirZ * _t6));
        double _t19 = java.lang.Math.fma(fromDirZ, _t5, -fromDirX * _t4);
        double _t22 = java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t5, _t5, _t6 * _t6));
        double _t24 = 0.5 * _t22;
        double _t34 = java.lang.Math.fma(0.25, _t22 * _t22, java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19)));
        return rotateTo_s6ca4b61d_tail_fma(_t34 > _t24 ? _t24 : 0.0, _t18, 1.0 / java.lang.Math.sqrt(_t34), 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t15, _t15, java.lang.Math.fma(_t13, _t13, _t16 * _t16))), _t13, _t17, _t15, _t19, _t16);
    }

    /** {@code rotateTo} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat rotateTo_mulAdd(double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ) {
        double _t4 = fromDirZ + toDirZ;
        double _t5 = fromDirX + toDirX;
        double _t6 = fromDirY + toDirY;
        double _t13, _t15, _t16;
        if (java.lang.Math.abs(fromDirZ) < java.lang.Math.abs(fromDirX)) {
            _t13 = fromDirY;
            _t15 = 0.0;
            _t16 = -fromDirX;
        } else {
            _t13 = 0.0;
            _t15 = -fromDirY;
            _t16 = fromDirZ;
        }
        double _t17 = fromDirX * _t6 - fromDirY * _t5;
        double _t18 = fromDirY * _t4 - fromDirZ * _t6;
        double _t19 = fromDirZ * _t5 - fromDirX * _t4;
        double _t22 = _t4 * _t4 + (_t5 * _t5 + _t6 * _t6);
        double _t24 = 0.5 * _t22;
        double _t34 = 0.25 * (_t22 * _t22) + (_t17 * _t17 + (_t18 * _t18 + _t19 * _t19));
        return rotateTo_s6ca4b61d_tail_mulAdd(_t34 > _t24 ? _t24 : 0.0, _t18, 1.0 / java.lang.Math.sqrt(_t34), 1.0 / java.lang.Math.sqrt(_t15 * _t15 + (_t13 * _t13 + _t16 * _t16)), _t13, _t17, _t15, _t19, _t16);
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
     *        without it uses {@code 1e-13}
     * @return the resulting quaternion
     */
    public DoubleQuat rotateTo(Double3 fromDir, Double3 toDir, double epsilon) {
        double fromDirX = fromDir.x();
        double fromDirY = fromDir.y();
        double fromDirZ = fromDir.z();
        double toDirX = toDir.x();
        double toDirY = toDir.y();
        double toDirZ = toDir.z();
        if (!org.joml2.internal.FmaSwitch.ON) return rotateTo_mulAdd(fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ, epsilon);
        double _t4 = fromDirZ + toDirZ;
        double _t5 = fromDirX + toDirX;
        double _t6 = fromDirY + toDirY;
        double _t13, _t15, _t16;
        if (java.lang.Math.abs(fromDirZ) < java.lang.Math.abs(fromDirX)) {
            _t13 = fromDirY;
            _t15 = 0.0;
            _t16 = -fromDirX;
        } else {
            _t13 = 0.0;
            _t15 = -fromDirY;
            _t16 = fromDirZ;
        }
        double _t17 = java.lang.Math.fma(fromDirX, _t6, -fromDirY * _t5);
        double _t18 = java.lang.Math.fma(fromDirY, _t4, -(fromDirZ * _t6));
        double _t19 = java.lang.Math.fma(fromDirZ, _t5, -fromDirX * _t4);
        double _t22 = java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t5, _t5, _t6 * _t6));
        double _t24 = 0.5 * _t22;
        double _t34 = java.lang.Math.fma(0.25, _t22 * _t22, java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19)));
        return rotateTo_s640110ac_tail_fma(_t34 > _t24 ? _t24 : 0.0, epsilon, _t18, 1.0 / java.lang.Math.sqrt(_t34), 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t15, _t15, java.lang.Math.fma(_t13, _t13, _t16 * _t16))), _t13, _t17, _t15, _t19, _t16);
    }

    /** Private tail of {@code rotateTo}; reached only through it. */
    private DoubleQuat rotateTo_s640110ac_tail_fma(double _t39, double epsilon, double _t18, double _t35, double _t29, double _t13, double _t17, double _t15, double _t19, double _t16) {
        double _t41, _t42, _t43, _t44;
        if (_t39 > epsilon) {
            _t41 = _t18 * _t35;
            _t42 = _t17 * _t35;
            _t43 = _t19 * _t35;
            _t44 = _t35 * _t39;
        } else {
            _t41 = _t29 * _t13;
            _t42 = _t29 * _t15;
            _t43 = _t29 * _t16;
            _t44 = 0.0;
        }
        return new DoubleQuat(java.lang.Math.fma(this.x, _t44, this.w * _t41) + java.lang.Math.fma(this.y, _t42, -(this.z * _t43)), java.lang.Math.fma(this.y, _t44, this.z * _t41) + java.lang.Math.fma(this.w, _t43, -this.x * _t42), java.lang.Math.fma(this.x, _t43, this.w * _t42) + java.lang.Math.fma(this.z, _t44, -(this.y * _t41)), java.lang.Math.fma(this.w, _t44, -this.x * _t41) - java.lang.Math.fma(this.y, _t43, this.z * _t42));
    }

    /** Private tail of {@code rotateTo}; reached only through it. */
    private DoubleQuat rotateTo_s640110ac_tail_mulAdd(double _t39, double epsilon, double _t18, double _t35, double _t29, double _t13, double _t17, double _t15, double _t19, double _t16) {
        double _t41, _t42, _t43, _t44;
        if (_t39 > epsilon) {
            _t41 = _t18 * _t35;
            _t42 = _t17 * _t35;
            _t43 = _t19 * _t35;
            _t44 = _t35 * _t39;
        } else {
            _t41 = _t29 * _t13;
            _t42 = _t29 * _t15;
            _t43 = _t29 * _t16;
            _t44 = 0.0;
        }
        return new DoubleQuat(this.x * _t44 + this.w * _t41 + (this.y * _t42 - this.z * _t43), this.y * _t44 + this.z * _t41 + (this.w * _t43 - this.x * _t42), this.x * _t43 + this.w * _t42 + (this.z * _t44 - this.y * _t41), this.w * _t44 - this.x * _t41 - (this.y * _t43 + this.z * _t42));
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
     *        without it uses {@code 1e-13}
     * @return the resulting quaternion
     */
    public DoubleQuat rotateTo(double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ, double epsilon) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateTo_mulAdd(fromDirX, fromDirY, fromDirZ, toDirX, toDirY, toDirZ, epsilon);
        double _t4 = fromDirZ + toDirZ;
        double _t5 = fromDirX + toDirX;
        double _t6 = fromDirY + toDirY;
        double _t13, _t15, _t16;
        if (java.lang.Math.abs(fromDirZ) < java.lang.Math.abs(fromDirX)) {
            _t13 = fromDirY;
            _t15 = 0.0;
            _t16 = -fromDirX;
        } else {
            _t13 = 0.0;
            _t15 = -fromDirY;
            _t16 = fromDirZ;
        }
        double _t17 = java.lang.Math.fma(fromDirX, _t6, -fromDirY * _t5);
        double _t18 = java.lang.Math.fma(fromDirY, _t4, -(fromDirZ * _t6));
        double _t19 = java.lang.Math.fma(fromDirZ, _t5, -fromDirX * _t4);
        double _t22 = java.lang.Math.fma(_t4, _t4, java.lang.Math.fma(_t5, _t5, _t6 * _t6));
        double _t24 = 0.5 * _t22;
        double _t34 = java.lang.Math.fma(0.25, _t22 * _t22, java.lang.Math.fma(_t17, _t17, java.lang.Math.fma(_t18, _t18, _t19 * _t19)));
        return rotateTo_s640110ac_tail_fma(_t34 > _t24 ? _t24 : 0.0, epsilon, _t18, 1.0 / java.lang.Math.sqrt(_t34), 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t15, _t15, java.lang.Math.fma(_t13, _t13, _t16 * _t16))), _t13, _t17, _t15, _t19, _t16);
    }

    /** {@code rotateTo} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleQuat rotateTo_mulAdd(double fromDirX, double fromDirY, double fromDirZ, double toDirX, double toDirY, double toDirZ, double epsilon) {
        double _t4 = fromDirZ + toDirZ;
        double _t5 = fromDirX + toDirX;
        double _t6 = fromDirY + toDirY;
        double _t13, _t15, _t16;
        if (java.lang.Math.abs(fromDirZ) < java.lang.Math.abs(fromDirX)) {
            _t13 = fromDirY;
            _t15 = 0.0;
            _t16 = -fromDirX;
        } else {
            _t13 = 0.0;
            _t15 = -fromDirY;
            _t16 = fromDirZ;
        }
        double _t17 = fromDirX * _t6 - fromDirY * _t5;
        double _t18 = fromDirY * _t4 - fromDirZ * _t6;
        double _t19 = fromDirZ * _t5 - fromDirX * _t4;
        double _t22 = _t4 * _t4 + (_t5 * _t5 + _t6 * _t6);
        double _t24 = 0.5 * _t22;
        double _t34 = 0.25 * (_t22 * _t22) + (_t17 * _t17 + (_t18 * _t18 + _t19 * _t19));
        return rotateTo_s640110ac_tail_mulAdd(_t34 > _t24 ? _t24 : 0.0, epsilon, _t18, 1.0 / java.lang.Math.sqrt(_t34), 1.0 / java.lang.Math.sqrt(_t15 * _t15 + (_t13 * _t13 + _t16 * _t16)), _t13, _t17, _t15, _t19, _t16);
    }

    /**
     * Rotate this quaternion by {@code angle} radians about the local X axis.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return the resulting quaternion
     */
    public DoubleQuat rotateX(double angle) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            return new DoubleQuat(java.lang.Math.fma(this.x, _t1, this.w * _t2), java.lang.Math.fma(this.y, _t1, this.z * _t2), java.lang.Math.fma(this.z, _t1, -(this.y * _t2)), java.lang.Math.fma(this.w, _t1, -(this.x * _t2)));
        } else {
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            return new DoubleQuat(this.x * _t1 + this.w * _t2, this.y * _t1 + this.z * _t2, this.z * _t1 - this.y * _t2, this.w * _t1 - this.x * _t2);
        }
    }

    /** Private tail of {@code rotateXYZ}; reached only through it. */
    private DoubleQuat rotateXYZ_s361a4ff5_tail_fma(double _t12, double _t5, double _t11, double _t8, double _t21, double _t19, double _t20) {
        double _t22 = java.lang.Math.fma(_t12, _t5, _t11 * -_t8);
        return new DoubleQuat(java.lang.Math.fma(this.x, _t21, this.w * _t19) + java.lang.Math.fma(this.y, _t20, -(this.z * _t22)), java.lang.Math.fma(this.y, _t21, this.z * _t19) + java.lang.Math.fma(this.w, _t22, -this.x * _t20), java.lang.Math.fma(this.x, _t22, this.w * _t20) + java.lang.Math.fma(this.z, _t21, -(this.y * _t19)), java.lang.Math.fma(this.w, _t21, -this.x * _t19) - java.lang.Math.fma(this.y, _t22, this.z * _t20));
    }

    /**
     * Private tail of {@code rotateXYZ}. Shared by the identical private paths of {@code rotateXYZ}
     * and {@code rotateXZY}; reached only through them.
     */
    private DoubleQuat rotateXYZ_s361a4ff5_tail_mulAdd(double _t12, double _t5, double _t11, double _t8, double _t21, double _t19, double _t20) {
        double _t22 = _t12 * _t5 - _t11 * _t8;
        return new DoubleQuat(this.x * _t21 + this.w * _t19 + (this.y * _t20 - this.z * _t22), this.y * _t21 + this.z * _t19 + (this.w * _t22 - this.x * _t20), this.x * _t22 + this.w * _t20 + (this.z * _t21 - this.y * _t19), this.w * _t21 - this.x * _t19 - (this.y * _t22 + this.z * _t20));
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
    public DoubleQuat rotateXYZ(double angleX, double angleY, double angleZ) {
        if (org.joml2.internal.FmaSwitch.ON) {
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
            return rotateXYZ_s361a4ff5_tail_fma(_t12, _t5, _t11, _t8, java.lang.Math.fma(_t9, _t5, _t10 * -_t8), java.lang.Math.fma(_t11, _t5, _t12 * _t8), java.lang.Math.fma(_t10, _t5, _t9 * _t8));
        } else {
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
            return rotateXYZ_s361a4ff5_tail_mulAdd(_t12, _t5, _t11, _t8, _t9 * _t5 - _t10 * _t8, _t11 * _t5 + _t12 * _t8, _t10 * _t5 + _t9 * _t8);
        }
    }

    /**
     * Private tail of {@code rotateXZY}. Shared by the identical private paths of {@code rotateXZY}
     * and {@code rotateYXZ}; reached only through them.
     */
    private DoubleQuat rotateXZY_s17ac2dd3_tail_fma(double _t10, double _t5, double _t9, double _t8, double _t19, double _t21, double _t20) {
        double _t22 = java.lang.Math.fma(_t10, _t5, -(_t9 * _t8));
        return new DoubleQuat(java.lang.Math.fma(this.x, _t19, this.w * _t21) + java.lang.Math.fma(this.y, _t20, -(this.z * _t22)), java.lang.Math.fma(this.y, _t19, this.z * _t21) + java.lang.Math.fma(this.w, _t22, -this.x * _t20), java.lang.Math.fma(this.x, _t22, this.w * _t20) + java.lang.Math.fma(this.z, _t19, -(this.y * _t21)), java.lang.Math.fma(this.w, _t19, -this.x * _t21) - java.lang.Math.fma(this.y, _t22, this.z * _t20));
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
    public DoubleQuat rotateXZY(double angleX, double angleZ, double angleY) {
        if (org.joml2.internal.FmaSwitch.ON) {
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
            return rotateXZY_s17ac2dd3_tail_fma(_t10, _t5, _t9, _t8, java.lang.Math.fma(_t9, _t5, _t10 * _t8), java.lang.Math.fma(_t11, _t8, -(_t12 * _t5)), java.lang.Math.fma(_t11, _t5, _t12 * _t8));
        } else {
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
            return rotateXYZ_s361a4ff5_tail_mulAdd(_t10, _t5, _t9, _t8, _t9 * _t5 + _t10 * _t8, _t11 * _t8 - _t12 * _t5, _t11 * _t5 + _t12 * _t8);
        }
    }

    /**
     * Rotate this quaternion by {@code angle} radians about the local Y axis.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return the resulting quaternion
     */
    public DoubleQuat rotateY(double angle) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            return new DoubleQuat(java.lang.Math.fma(this.x, _t1, -(this.z * _t2)), java.lang.Math.fma(this.y, _t1, this.w * _t2), java.lang.Math.fma(this.x, _t2, this.z * _t1), java.lang.Math.fma(this.w, _t1, -(this.y * _t2)));
        } else {
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            return new DoubleQuat(this.x * _t1 - this.z * _t2, this.y * _t1 + this.w * _t2, this.x * _t2 + this.z * _t1, this.w * _t1 - this.y * _t2);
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
    public DoubleQuat rotateYXZ(double angleY, double angleX, double angleZ) {
        if (org.joml2.internal.FmaSwitch.ON) {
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
            return rotateXZY_s17ac2dd3_tail_fma(_t12, _t8, _t11, _t5, java.lang.Math.fma(_t9, _t5, _t10 * _t8), java.lang.Math.fma(_t11, _t8, _t12 * _t5), java.lang.Math.fma(_t10, _t5, -(_t9 * _t8)));
        } else {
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
            return rotateXYZ_s361a4ff5_tail_mulAdd(_t12, _t8, _t11, _t5, _t9 * _t5 + _t10 * _t8, _t11 * _t8 + _t12 * _t5, _t10 * _t5 - _t9 * _t8);
        }
    }

    /** Private tail of {@code rotateYZX}; reached only through it. */
    private DoubleQuat rotateYZX_s2c94f613_tail_fma(double _t11, double _t5, double _t12, double _t8, double _t21, double _t19, double _t20) {
        double _t22 = java.lang.Math.fma(_t11, _t5, _t12 * -_t8);
        return new DoubleQuat(java.lang.Math.fma(this.x, _t21, this.w * _t19) + java.lang.Math.fma(this.y, _t22, -(this.z * _t20)), java.lang.Math.fma(this.y, _t21, this.z * _t19) + java.lang.Math.fma(this.w, _t20, -this.x * _t22), java.lang.Math.fma(this.x, _t20, this.w * _t22) + java.lang.Math.fma(this.z, _t21, -(this.y * _t19)), java.lang.Math.fma(this.w, _t21, -this.x * _t19) - java.lang.Math.fma(this.y, _t20, this.z * _t22));
    }

    /**
     * Private tail of {@code rotateYZX}. Shared by the identical private paths of {@code rotateYZX}
     * and {@code rotateZYX}; reached only through them.
     */
    private DoubleQuat rotateYZX_s2c94f613_tail_mulAdd(double _t11, double _t5, double _t12, double _t8, double _t21, double _t19, double _t20) {
        double _t22 = _t11 * _t5 - _t12 * _t8;
        return new DoubleQuat(this.x * _t21 + this.w * _t19 + (this.y * _t22 - this.z * _t20), this.y * _t21 + this.z * _t19 + (this.w * _t20 - this.x * _t22), this.x * _t20 + this.w * _t22 + (this.z * _t21 - this.y * _t19), this.w * _t21 - this.x * _t19 - (this.y * _t20 + this.z * _t22));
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
    public DoubleQuat rotateYZX(double angleY, double angleZ, double angleX) {
        if (org.joml2.internal.FmaSwitch.ON) {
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
            return rotateYZX_s2c94f613_tail_fma(_t11, _t5, _t12, _t8, java.lang.Math.fma(_t9, _t5, _t10 * -_t8), java.lang.Math.fma(_t10, _t5, _t9 * _t8), java.lang.Math.fma(_t12, _t5, _t11 * _t8));
        } else {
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
            return rotateYZX_s2c94f613_tail_mulAdd(_t11, _t5, _t12, _t8, _t9 * _t5 - _t10 * _t8, _t10 * _t5 + _t9 * _t8, _t12 * _t5 + _t11 * _t8);
        }
    }

    /**
     * Rotate this quaternion by {@code angle} radians about the local Z axis.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return the resulting quaternion
     */
    public DoubleQuat rotateZ(double angle) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            return new DoubleQuat(java.lang.Math.fma(this.x, _t1, this.y * _t2), java.lang.Math.fma(this.y, _t1, -(this.x * _t2)), java.lang.Math.fma(this.z, _t1, this.w * _t2), java.lang.Math.fma(this.w, _t1, -(this.z * _t2)));
        } else {
            double _t0 = 0.5 * angle;
            double _t1 = Math.cosWithSin(_t0);
            double _t2 = Math.sinWithCos(_t0);
            return new DoubleQuat(this.x * _t1 + this.y * _t2, this.y * _t1 - this.x * _t2, this.z * _t1 + this.w * _t2, this.w * _t1 - this.z * _t2);
        }
    }

    /** Private tail of {@code rotateZXY}; reached only through it. */
    private DoubleQuat rotateZXY_s7e5a0297_tail_fma(double _t11, double _t5, double _t12, double _t8, double _t21, double _t19, double _t20) {
        double _t22 = java.lang.Math.fma(_t11, _t5, _t12 * -_t8);
        return new DoubleQuat(java.lang.Math.fma(this.x, _t21, this.w * _t22) + java.lang.Math.fma(this.y, _t19, -(this.z * _t20)), java.lang.Math.fma(this.y, _t21, this.z * _t22) + java.lang.Math.fma(this.w, _t20, -this.x * _t19), java.lang.Math.fma(this.x, _t20, this.w * _t19) + java.lang.Math.fma(this.z, _t21, -(this.y * _t22)), java.lang.Math.fma(this.w, _t21, -this.x * _t22) - java.lang.Math.fma(this.y, _t20, this.z * _t19));
    }

    /** Private tail of {@code rotateZXY}; reached only through it. */
    private DoubleQuat rotateZXY_s7e5a0297_tail_mulAdd(double _t11, double _t5, double _t12, double _t8, double _t21, double _t19, double _t20) {
        double _t22 = _t11 * _t5 - _t12 * _t8;
        return new DoubleQuat(this.x * _t21 + this.w * _t22 + (this.y * _t19 - this.z * _t20), this.y * _t21 + this.z * _t22 + (this.w * _t20 - this.x * _t19), this.x * _t20 + this.w * _t19 + (this.z * _t21 - this.y * _t22), this.w * _t21 - this.x * _t22 - (this.y * _t20 + this.z * _t19));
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
    public DoubleQuat rotateZXY(double angleZ, double angleX, double angleY) {
        if (org.joml2.internal.FmaSwitch.ON) {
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
            return rotateZXY_s7e5a0297_tail_fma(_t11, _t5, _t12, _t8, java.lang.Math.fma(_t9, _t5, _t10 * -_t8), java.lang.Math.fma(_t11, _t8, _t12 * _t5), java.lang.Math.fma(_t10, _t5, _t9 * _t8));
        } else {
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
            return rotateZXY_s7e5a0297_tail_mulAdd(_t11, _t5, _t12, _t8, _t9 * _t5 - _t10 * _t8, _t11 * _t8 + _t12 * _t5, _t10 * _t5 + _t9 * _t8);
        }
    }

    /** Private tail of {@code rotateZYX}; reached only through it. */
    private DoubleQuat rotateZYX_s5febe075_tail_fma(double _t11, double _t8, double _t12, double _t5, double _t19, double _t21, double _t20) {
        double _t22 = java.lang.Math.fma(_t11, _t8, -(_t12 * _t5));
        return new DoubleQuat(java.lang.Math.fma(this.x, _t19, this.w * _t21) + java.lang.Math.fma(this.y, _t22, -(this.z * _t20)), java.lang.Math.fma(this.y, _t19, this.z * _t21) + java.lang.Math.fma(this.w, _t20, -this.x * _t22), java.lang.Math.fma(this.x, _t20, this.w * _t22) + java.lang.Math.fma(this.z, _t19, -(this.y * _t21)), java.lang.Math.fma(this.w, _t19, -this.x * _t21) - java.lang.Math.fma(this.y, _t20, this.z * _t22));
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
    public DoubleQuat rotateZYX(double angleZ, double angleY, double angleX) {
        if (org.joml2.internal.FmaSwitch.ON) {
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
            return rotateZYX_s5febe075_tail_fma(_t11, _t8, _t12, _t5, java.lang.Math.fma(_t9, _t5, _t10 * _t8), java.lang.Math.fma(_t10, _t5, -(_t9 * _t8)), java.lang.Math.fma(_t12, _t8, _t11 * _t5));
        } else {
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
            return rotateYZX_s2c94f613_tail_mulAdd(_t11, _t8, _t12, _t5, _t9 * _t5 + _t10 * _t8, _t10 * _t5 - _t9 * _t8, _t12 * _t8 + _t11 * _t5);
        }
    }

    /**
     * Transform {@code v} by this quaternion.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param v the vector to transform
     * @return the resulting vector
     */
    public Double3 transform(Double3 v) {
        double vX = v.x();
        double vY = v.y();
        double vZ = v.z();
        if (!org.joml2.internal.FmaSwitch.ON) return transform_mulAdd(vX, vY, vZ);
        double _t9 = 2.0 * java.lang.Math.fma(this.x, vY, -(this.y * vX));
        double _t10 = 2.0 * java.lang.Math.fma(this.z, vX, -(this.x * vZ));
        double _t11 = 2.0 * java.lang.Math.fma(this.y, vZ, -(this.z * vY));
        return new Double3(java.lang.Math.fma(this.y, _t9, java.lang.Math.fma(-this.z, _t10, java.lang.Math.fma(this.w, _t11, vX))), java.lang.Math.fma(this.z, _t11, java.lang.Math.fma(-this.x, _t9, java.lang.Math.fma(this.w, _t10, vY))), java.lang.Math.fma(this.x, _t10, java.lang.Math.fma(-this.y, _t11, java.lang.Math.fma(this.w, _t9, vZ))));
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
    public Double3 transform(double vX, double vY, double vZ) {
        if (!org.joml2.internal.FmaSwitch.ON) return transform_mulAdd(vX, vY, vZ);
        double _t9 = 2.0 * java.lang.Math.fma(this.x, vY, -(this.y * vX));
        double _t10 = 2.0 * java.lang.Math.fma(this.z, vX, -(this.x * vZ));
        double _t11 = 2.0 * java.lang.Math.fma(this.y, vZ, -(this.z * vY));
        return new Double3(java.lang.Math.fma(this.y, _t9, java.lang.Math.fma(-this.z, _t10, java.lang.Math.fma(this.w, _t11, vX))), java.lang.Math.fma(this.z, _t11, java.lang.Math.fma(-this.x, _t9, java.lang.Math.fma(this.w, _t10, vY))), java.lang.Math.fma(this.x, _t10, java.lang.Math.fma(-this.y, _t11, java.lang.Math.fma(this.w, _t9, vZ))));
    }

    /** {@code transform} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 transform_mulAdd(double vX, double vY, double vZ) {
        double _t9 = 2.0 * (this.x * vY - this.y * vX);
        double _t10 = 2.0 * (this.z * vX - this.x * vZ);
        double _t11 = 2.0 * (this.y * vZ - this.z * vY);
        return new Double3(this.y * _t9 + (this.w * _t11 + vX - this.z * _t10), this.z * _t11 + (this.w * _t10 + vY - this.x * _t9), this.x * _t10 + (this.w * _t9 + vZ - this.y * _t11));
    }

    /**
     * Transform {@code v} by the inverse of this quaternion.
     * <p>
     * Valid input: this quaternion must have unit length.
     *
     * @param v the vector to transform
     * @return the resulting vector
     */
    public Double3 transformInverse(Double3 v) {
        double vX = v.x();
        double vY = v.y();
        double vZ = v.z();
        if (!org.joml2.internal.FmaSwitch.ON) return transformInverse_mulAdd(vX, vY, vZ);
        double _t9 = 2.0 * java.lang.Math.fma(this.x, vZ, -(this.z * vX));
        double _t10 = 2.0 * java.lang.Math.fma(this.y, vX, -(this.x * vY));
        double _t11 = 2.0 * java.lang.Math.fma(this.z, vY, -(this.y * vZ));
        return new Double3(java.lang.Math.fma(this.z, _t9, java.lang.Math.fma(-this.y, _t10, java.lang.Math.fma(this.w, _t11, vX))), java.lang.Math.fma(this.x, _t10, java.lang.Math.fma(-this.z, _t11, java.lang.Math.fma(this.w, _t9, vY))), java.lang.Math.fma(this.y, _t11, java.lang.Math.fma(-this.x, _t9, java.lang.Math.fma(this.w, _t10, vZ))));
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
    public Double3 transformInverse(double vX, double vY, double vZ) {
        if (!org.joml2.internal.FmaSwitch.ON) return transformInverse_mulAdd(vX, vY, vZ);
        double _t9 = 2.0 * java.lang.Math.fma(this.x, vZ, -(this.z * vX));
        double _t10 = 2.0 * java.lang.Math.fma(this.y, vX, -(this.x * vY));
        double _t11 = 2.0 * java.lang.Math.fma(this.z, vY, -(this.y * vZ));
        return new Double3(java.lang.Math.fma(this.z, _t9, java.lang.Math.fma(-this.y, _t10, java.lang.Math.fma(this.w, _t11, vX))), java.lang.Math.fma(this.x, _t10, java.lang.Math.fma(-this.z, _t11, java.lang.Math.fma(this.w, _t9, vY))), java.lang.Math.fma(this.y, _t11, java.lang.Math.fma(-this.x, _t9, java.lang.Math.fma(this.w, _t10, vZ))));
    }

    /** {@code transformInverse} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 transformInverse_mulAdd(double vX, double vY, double vZ) {
        double _t9 = 2.0 * (this.x * vZ - this.z * vX);
        double _t10 = 2.0 * (this.y * vX - this.x * vY);
        double _t11 = 2.0 * (this.z * vY - this.y * vZ);
        return new Double3(this.z * _t9 + (this.w * _t11 + vX - this.y * _t10), this.x * _t10 + (this.w * _t9 + vY - this.z * _t11), this.y * _t11 + (this.w * _t10 + vZ - this.x * _t9));
    }

    /**
     * {@return a copy with the {@code x} component replaced by {@code v}}
     * <p>
     * Valid input: any value, including NaN and infinities.
     *
     * @param v the new value of the {@code x} component
     */
    public DoubleQuat withX(double v) {
        return new DoubleQuat(v, y, z, w);
    }

    /**
     * {@return a copy with the {@code y} component replaced by {@code v}}
     * <p>
     * Valid input: any value, including NaN and infinities.
     *
     * @param v the new value of the {@code y} component
     */
    public DoubleQuat withY(double v) {
        return new DoubleQuat(x, v, z, w);
    }

    /**
     * {@return a copy with the {@code z} component replaced by {@code v}}
     * <p>
     * Valid input: any value, including NaN and infinities.
     *
     * @param v the new value of the {@code z} component
     */
    public DoubleQuat withZ(double v) {
        return new DoubleQuat(x, y, v, w);
    }

    /**
     * {@return a copy with the {@code w} component replaced by {@code v}}
     * <p>
     * Valid input: any value, including NaN and infinities.
     *
     * @param v the new value of the {@code w} component
     */
    public DoubleQuat withW(double v) {
        return new DoubleQuat(x, y, z, v);
    }

    @Override public String toString() {
        return "DoubleQuat(" + this.x + ", " + this.y + ", " + this.z + ", " + this.w + ")";
    }

    @Override public boolean equals(@org.jspecify.annotations.Nullable Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof DoubleQuat)) return false;
        DoubleQuat o = (DoubleQuat) obj;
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

    /** {@return whether all components of this value are finite, i.e. neither NaN nor infinite} <p>Valid input: any value, including NaN and infinities. */
    public boolean isFinite() {
        return Double.isFinite(x)
            && Double.isFinite(y)
            && Double.isFinite(z)
            && Double.isFinite(w);
    }

    /** {@return whether any component of this value is NaN} <p>Valid input: any value, including NaN and infinities. */
    public boolean isNaN() {
        return Double.isNaN(x)
            || Double.isNaN(y)
            || Double.isNaN(z)
            || Double.isNaN(w);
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
    public boolean equalsEpsilon(DoubleQuat other, double epsilon) {
        return java.lang.Math.abs(x - other.x) <= epsilon
            && java.lang.Math.abs(y - other.y) <= epsilon
            && java.lang.Math.abs(z - other.z) <= epsilon
            && java.lang.Math.abs(w - other.w) <= epsilon;
    }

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
    public double[] store(double[] dest, int offset) {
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
    public double[] store(double[] dest) { return store(dest, 0); }

    /**
     * Load the elements from the given array, starting at the given offset.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements read must lie within
     * {@code src}.
     *
     * @param src the source array
     * @param offset the start offset in the array, in elements
     * @return a new {@code DoubleQuat} holding the loaded elements
     */
    public static DoubleQuat load(double[] src, int offset) {
        double _c0 = src[offset];
        double _c1 = src[offset + 1];
        double _c2 = src[offset + 2];
        double _c3 = src[offset + 3];
        return new DoubleQuat(_c0, _c1, _c2, _c3);
    }

    /**
     * Load the elements from the given array.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements read must lie within
     * {@code src}.
     *
     * @param src the source array
     * @return a new {@code DoubleQuat} holding the loaded elements
     */
    public static DoubleQuat load(double[] src) { return load(src, 0); }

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
    public DoubleBuffer store(DoubleBuffer buf) {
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
    public DoubleBuffer storeAbsolute(int index, DoubleBuffer buf) {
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
    public DoubleBuffer storeRelative(DoubleBuffer buf) {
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
     * @return a new {@code DoubleQuat} holding the loaded elements
     */
    public static DoubleQuat load(DoubleBuffer buf) {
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
     * @return a new {@code DoubleQuat} holding the loaded elements
     */
    public static DoubleQuat loadAbsolute(int index, DoubleBuffer buf) {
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
     * @return a new {@code DoubleQuat} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the buffer than the position
     *        advances over; nothing is loaded and the position is unchanged
     */
    public static DoubleQuat loadRelative(DoubleBuffer buf) {
        if (buf.remaining() < 4) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        DoubleQuat r = StoreLoad.BB_OPS.loadAbsolute(pos, buf);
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
        if (buf.remaining() < 32) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeAbsolute(this, pos, buf);
        buf.position(pos + 32);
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
     * @return a new {@code DoubleQuat} holding the loaded elements
     */
    public static DoubleQuat load(ByteBuffer buf) {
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
     * @return a new {@code DoubleQuat} holding the loaded elements
     */
    public static DoubleQuat loadAbsolute(int index, ByteBuffer buf) {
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
     * @return a new {@code DoubleQuat} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the byte buffer than the
     *        position advances over; nothing is loaded and the position is unchanged
     */
    public static DoubleQuat loadRelative(ByteBuffer buf) {
        if (buf.remaining() < 32) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        DoubleQuat r = StoreLoad.BB_OPS.loadAbsolute(pos, buf);
        buf.position(pos + 32);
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
    public DoubleQuat storeUnsafe(long address) {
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
     * @return a new {@code DoubleQuat} holding the loaded elements
     */
    public static DoubleQuat loadUnsafe(long address) {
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
     * @return a new {@code DoubleQuat} holding the loaded elements
     */
    public static DoubleQuat load(MemorySegment src) { return StoreLoad.SEG_OPS.load(0L, src); }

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
     * @return a new {@code DoubleQuat} holding the loaded elements
     */
    public static DoubleQuat load(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.load(offset, src);
    }

    /**
     * Store the elements into the given array, converting each element to {@code float}, starting
     * at the given offset.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @param offset the start offset in the array, in elements
     * @return dest
     */
    public float[] store(float[] dest, int offset) {
        dest[offset] = (float) this.x;
        dest[offset + 1] = (float) this.y;
        dest[offset + 2] = (float) this.z;
        dest[offset + 3] = (float) this.w;
        return dest;
    }

    /**
     * Store the elements into the given array, converting each element to {@code float}.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @return dest
     */
    public float[] store(float[] dest) { return store(dest, 0); }

    /**
     * Load the elements from the given array, converting each element from {@code float}, starting
     * at the given offset.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements read must lie within
     * {@code src}.
     *
     * @param src the source array
     * @param offset the start offset in the array, in elements
     * @return a new {@code DoubleQuat} holding the loaded elements
     */
    public static DoubleQuat load(float[] src, int offset) {
        double _c0 = src[offset];
        double _c1 = src[offset + 1];
        double _c2 = src[offset + 2];
        double _c3 = src[offset + 3];
        return new DoubleQuat(_c0, _c1, _c2, _c3);
    }

    /**
     * Load the elements from the given array, converting each element from {@code float}.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements read must lie within
     * {@code src}.
     *
     * @param src the source array
     * @return a new {@code DoubleQuat} holding the loaded elements
     */
    public static DoubleQuat load(float[] src) { return load(src, 0); }

    /**
     * Store the elements into the given buffer, converting each element to {@code float}, starting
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
    public FloatBuffer store(FloatBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given buffer, converting each element to {@code float}, starting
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
    public FloatBuffer storeAbsolute(int index, FloatBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, index, buf);
    }

    /**
     * Store the elements into the given buffer, converting each element to {@code float}, starting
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
    public FloatBuffer storeRelative(FloatBuffer buf) {
        if (buf.remaining() < 4) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeAbsolute(this, pos, buf);
        buf.position(pos + 4);
        return buf;
    }

    /**
     * Load the elements from the given buffer, converting each element from {@code float}, starting
     * at its current position (the position is not modified).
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
     * @return a new {@code DoubleQuat} holding the loaded elements
     */
    public static DoubleQuat load(FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(buf.position(), buf);
    }

    /**
     * Load the elements from the given buffer, converting each element from {@code float}, starting
     * at the given absolute index (the position is not used or modified).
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
     * @return a new {@code DoubleQuat} holding the loaded elements
     */
    public static DoubleQuat loadAbsolute(int index, FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(index, buf);
    }

    /**
     * Load the elements from the given buffer, converting each element from {@code float}, starting
     * at its current position and advancing the position accordingly.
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
     * @return a new {@code DoubleQuat} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the buffer than the position
     *        advances over; nothing is loaded and the position is unchanged
     */
    public static DoubleQuat loadRelative(FloatBuffer buf) {
        if (buf.remaining() < 4) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        DoubleQuat r = StoreLoad.BB_OPS.loadAbsolute(pos, buf);
        buf.position(pos + 4);
        return r;
    }

    /**
     * Store the elements into the given byte buffer, converting each element to {@code float},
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
    public ByteBuffer storeFloat(ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeFloatAbsolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given byte buffer, converting each element to {@code float},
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
    public ByteBuffer storeFloatAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeFloatAbsolute(this, index, buf);
    }

    /**
     * Store the elements into the given byte buffer, converting each element to {@code float},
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
    public ByteBuffer storeFloatRelative(ByteBuffer buf) {
        if (buf.remaining() < 16) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeFloatAbsolute(this, pos, buf);
        buf.position(pos + 16);
        return buf;
    }

    /**
     * Load the elements from the given byte buffer, converting each element from {@code float},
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
     * @return a new {@code DoubleQuat} holding the loaded elements
     */
    public static DoubleQuat loadFloat(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadFloatAbsolute(buf.position(), buf);
    }

    /**
     * Load the elements from the given byte buffer, converting each element from {@code float},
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
     * @return a new {@code DoubleQuat} holding the loaded elements
     */
    public static DoubleQuat loadFloatAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadFloatAbsolute(index, buf);
    }

    /**
     * Load the elements from the given byte buffer, converting each element from {@code float},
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
     * @return a new {@code DoubleQuat} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the byte buffer than the
     *        position advances over; nothing is loaded and the position is unchanged
     */
    public static DoubleQuat loadFloatRelative(ByteBuffer buf) {
        if (buf.remaining() < 16) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        DoubleQuat r = StoreLoad.BB_OPS.loadFloatAbsolute(pos, buf);
        buf.position(pos + 16);
        return r;
    }

    /**
     * Store the elements into the given raw memory address, converting each element to
     * {@code float}. No bounds or liveness checks are performed.
     * <p>
     * Valid input: any value, including NaN and infinities; the memory at {@code address} must be
     * writable for all the elements.
     *
     * @param address the raw memory address
     * @return this
     */
    public DoubleQuat storeFloatUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeFloatUnsafe(this, address);
    }

    /**
     * Load the elements from the given raw memory address, converting each element from
     * {@code float}. No bounds or liveness checks are performed.
     * <p>
     * Valid input: any value, including NaN and infinities; the memory at {@code address} must be
     * readable for all the elements.
     *
     * @param address the raw memory address
     * @return a new {@code DoubleQuat} holding the loaded elements
     */
    public static DoubleQuat loadFloatUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadFloatUnsafe(address);
    }

    /**
     * Store the elements into the given memory segment, converting each element to {@code float}.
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
    public MemorySegment storeFloat(MemorySegment dest) { return StoreLoad.SEG_OPS.storeFloat(this, 0L, dest); }

    /**
     * Store the elements into the given memory segment, converting each element to {@code float},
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
    public MemorySegment storeFloat(long offset, MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeFloat(this, offset, dest);
    }

    /**
     * Load the elements from the given memory segment, converting each element from {@code float}.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements read must lie within
     * {@code src}.
     *
     * @param src the source memory segment
     * @return a new {@code DoubleQuat} holding the loaded elements
     */
    public static DoubleQuat loadFloat(MemorySegment src) { return StoreLoad.SEG_OPS.loadFloat(0L, src); }

    /**
     * Load the elements from the given memory segment, converting each element from {@code float},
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
     * @return a new {@code DoubleQuat} holding the loaded elements
     */
    public static DoubleQuat loadFloat(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.loadFloat(offset, src);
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

    private abstract static class DoubleQuatSegOps {
        public abstract MemorySegment store(DoubleQuat self, long offset, MemorySegment dest);
        public abstract DoubleQuat load(long offset, MemorySegment src);
        public abstract MemorySegment storeFloat(DoubleQuat self, long offset, MemorySegment dest);
        public abstract DoubleQuat loadFloat(long offset, MemorySegment src);
    }

    private static final class DoubleQuatSegOpsMS extends DoubleQuatSegOps {
        public MemorySegment store(DoubleQuat self, long offset, MemorySegment dest) {
            dest.set(ValueLayout.JAVA_DOUBLE_UNALIGNED, offset, self.x);
            dest.set(ValueLayout.JAVA_DOUBLE_UNALIGNED, offset + 8L, self.y);
            dest.set(ValueLayout.JAVA_DOUBLE_UNALIGNED, offset + 16L, self.z);
            dest.set(ValueLayout.JAVA_DOUBLE_UNALIGNED, offset + 24L, self.w);
            return dest;
        }

        public DoubleQuat load(long offset, MemorySegment src) {
            double _c0 = src.get(ValueLayout.JAVA_DOUBLE_UNALIGNED, offset);
            double _c1 = src.get(ValueLayout.JAVA_DOUBLE_UNALIGNED, offset + 8L);
            double _c2 = src.get(ValueLayout.JAVA_DOUBLE_UNALIGNED, offset + 16L);
            double _c3 = src.get(ValueLayout.JAVA_DOUBLE_UNALIGNED, offset + 24L);
            return new DoubleQuat(_c0, _c1, _c2, _c3);
        }

        public MemorySegment storeFloat(DoubleQuat self, long offset, MemorySegment dest) {
            dest.set(ValueLayout.JAVA_FLOAT_UNALIGNED, offset, (float) self.x);
            dest.set(ValueLayout.JAVA_FLOAT_UNALIGNED, offset + 4L, (float) self.y);
            dest.set(ValueLayout.JAVA_FLOAT_UNALIGNED, offset + 8L, (float) self.z);
            dest.set(ValueLayout.JAVA_FLOAT_UNALIGNED, offset + 12L, (float) self.w);
            return dest;
        }

        public DoubleQuat loadFloat(long offset, MemorySegment src) {
            double _c0 = src.get(ValueLayout.JAVA_FLOAT_UNALIGNED, offset);
            double _c1 = src.get(ValueLayout.JAVA_FLOAT_UNALIGNED, offset + 4L);
            double _c2 = src.get(ValueLayout.JAVA_FLOAT_UNALIGNED, offset + 8L);
            double _c3 = src.get(ValueLayout.JAVA_FLOAT_UNALIGNED, offset + 12L);
            return new DoubleQuat(_c0, _c1, _c2, _c3);
        }
    }

    private static final class DoubleQuatSegOpsUnsafe extends DoubleQuatSegOps {
        private static final DoubleQuatSegOpsMS MS = new DoubleQuatSegOpsMS();

        public MemorySegment store(DoubleQuat self, long offset, MemorySegment dest) {
            if (dest.isReadOnly()) return MS.store(self, offset, dest);
            if (!dest.isNative()) return storeOnHeap(self, offset, dest);
            long address = dest.address() + offset;
            U.putDouble(address, self.x);
            U.putDouble(address + 8L, self.y);
            U.putDouble(address + 16L, self.z);
            U.putDouble(address + 24L, self.w);
            return dest;
        }

        private static MemorySegment storeOnHeap(DoubleQuat self, long offset, MemorySegment dest) {
            byte[] bytes = HeapSegments.bytes(dest);
            if (bytes == null) return MS.store(self, offset, dest);
            long address = HeapSegments.offset(dest) + offset;
            U.putDouble(bytes, address, self.x);
            U.putDouble(bytes, address + 8L, self.y);
            U.putDouble(bytes, address + 16L, self.z);
            U.putDouble(bytes, address + 24L, self.w);
            return dest;
        }

        public DoubleQuat load(long offset, MemorySegment src) {
            if (!src.isNative()) return loadOnHeap(offset, src);
            long address = src.address() + offset;
            double _c0 = U.getDouble(address);
            double _c1 = U.getDouble(address + 8L);
            double _c2 = U.getDouble(address + 16L);
            double _c3 = U.getDouble(address + 24L);
            return new DoubleQuat(_c0, _c1, _c2, _c3);
        }

        private static DoubleQuat loadOnHeap(long offset, MemorySegment src) {
            byte[] bytes = HeapSegments.bytes(src);
            if (bytes == null) return MS.load(offset, src);
            long address = HeapSegments.offset(src) + offset;
            double _c0 = U.getDouble(bytes, address);
            double _c1 = U.getDouble(bytes, address + 8L);
            double _c2 = U.getDouble(bytes, address + 16L);
            double _c3 = U.getDouble(bytes, address + 24L);
            return new DoubleQuat(_c0, _c1, _c2, _c3);
        }

        public MemorySegment storeFloat(DoubleQuat self, long offset, MemorySegment dest) {
            if (dest.isReadOnly()) return MS.storeFloat(self, offset, dest);
            if (!dest.isNative()) return storeFloatOnHeap(self, offset, dest);
            long address = dest.address() + offset;
            U.putFloat(address, (float) self.x);
            U.putFloat(address + 4L, (float) self.y);
            U.putFloat(address + 8L, (float) self.z);
            U.putFloat(address + 12L, (float) self.w);
            return dest;
        }

        private static MemorySegment storeFloatOnHeap(DoubleQuat self, long offset, MemorySegment dest) {
            byte[] bytes = HeapSegments.bytes(dest);
            if (bytes == null) return MS.storeFloat(self, offset, dest);
            long address = HeapSegments.offset(dest) + offset;
            U.putFloat(bytes, address, (float) self.x);
            U.putFloat(bytes, address + 4L, (float) self.y);
            U.putFloat(bytes, address + 8L, (float) self.z);
            U.putFloat(bytes, address + 12L, (float) self.w);
            return dest;
        }

        public DoubleQuat loadFloat(long offset, MemorySegment src) {
            if (!src.isNative()) return loadFloatOnHeap(offset, src);
            long address = src.address() + offset;
            double _c0 = U.getFloat(address);
            double _c1 = U.getFloat(address + 4L);
            double _c2 = U.getFloat(address + 8L);
            double _c3 = U.getFloat(address + 12L);
            return new DoubleQuat(_c0, _c1, _c2, _c3);
        }

        private static DoubleQuat loadFloatOnHeap(long offset, MemorySegment src) {
            byte[] bytes = HeapSegments.bytes(src);
            if (bytes == null) return MS.loadFloat(offset, src);
            long address = HeapSegments.offset(src) + offset;
            double _c0 = U.getFloat(bytes, address);
            double _c1 = U.getFloat(bytes, address + 4L);
            double _c2 = U.getFloat(bytes, address + 8L);
            double _c3 = U.getFloat(bytes, address + 12L);
            return new DoubleQuat(_c0, _c1, _c2, _c3);
        }
    }

    private abstract static class DoubleQuatBbOps {
        public abstract DoubleBuffer storeAbsolute(DoubleQuat self, int index, DoubleBuffer buf);
        public abstract DoubleQuat loadAbsolute(int index, DoubleBuffer buf);
        public abstract ByteBuffer storeAbsolute(DoubleQuat self, int index, ByteBuffer buf);
        public abstract DoubleQuat loadAbsolute(int index, ByteBuffer buf);
        public abstract FloatBuffer storeAbsolute(DoubleQuat self, int index, FloatBuffer buf);
        public abstract DoubleQuat loadAbsolute(int index, FloatBuffer buf);
        public abstract ByteBuffer storeFloatAbsolute(DoubleQuat self, int index, ByteBuffer buf);
        public abstract DoubleQuat loadFloatAbsolute(int index, ByteBuffer buf);
    }

    private static final class DoubleQuatBbOpsApi extends DoubleQuatBbOps {
        public DoubleBuffer storeAbsolute(DoubleQuat self, int index, DoubleBuffer buf) {
            buf.put(index, self.x);
            buf.put(index + 1, self.y);
            buf.put(index + 2, self.z);
            buf.put(index + 3, self.w);
            return buf;
        }

        public DoubleQuat loadAbsolute(int index, DoubleBuffer buf) {
            double _c0 = buf.get(index);
            double _c1 = buf.get(index + 1);
            double _c2 = buf.get(index + 2);
            double _c3 = buf.get(index + 3);
            return new DoubleQuat(_c0, _c1, _c2, _c3);
        }

        public ByteBuffer storeAbsolute(DoubleQuat self, int index, ByteBuffer buf) {
            buf.putDouble(index, self.x);
            buf.putDouble(index + 8, self.y);
            buf.putDouble(index + 16, self.z);
            buf.putDouble(index + 24, self.w);
            return buf;
        }

        public DoubleQuat loadAbsolute(int index, ByteBuffer buf) {
            double _c0 = buf.getDouble(index);
            double _c1 = buf.getDouble(index + 8);
            double _c2 = buf.getDouble(index + 16);
            double _c3 = buf.getDouble(index + 24);
            return new DoubleQuat(_c0, _c1, _c2, _c3);
        }

        public FloatBuffer storeAbsolute(DoubleQuat self, int index, FloatBuffer buf) {
            buf.put(index, (float) self.x);
            buf.put(index + 1, (float) self.y);
            buf.put(index + 2, (float) self.z);
            buf.put(index + 3, (float) self.w);
            return buf;
        }

        public DoubleQuat loadAbsolute(int index, FloatBuffer buf) {
            double _c0 = buf.get(index);
            double _c1 = buf.get(index + 1);
            double _c2 = buf.get(index + 2);
            double _c3 = buf.get(index + 3);
            return new DoubleQuat(_c0, _c1, _c2, _c3);
        }

        public ByteBuffer storeFloatAbsolute(DoubleQuat self, int index, ByteBuffer buf) {
            buf.putFloat(index, (float) self.x);
            buf.putFloat(index + 4, (float) self.y);
            buf.putFloat(index + 8, (float) self.z);
            buf.putFloat(index + 12, (float) self.w);
            return buf;
        }

        public DoubleQuat loadFloatAbsolute(int index, ByteBuffer buf) {
            double _c0 = buf.getFloat(index);
            double _c1 = buf.getFloat(index + 4);
            double _c2 = buf.getFloat(index + 8);
            double _c3 = buf.getFloat(index + 12);
            return new DoubleQuat(_c0, _c1, _c2, _c3);
        }
    }

    private static final class DoubleQuatBbOpsUnsafe extends DoubleQuatBbOps {
        private static final DoubleQuatBbOpsApi API = new DoubleQuatBbOpsApi();

        public DoubleBuffer storeAbsolute(DoubleQuat self, int index, DoubleBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return API.storeAbsolute(self, index, buf);
            long address = U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 8L;
            U.putDouble(address, self.x);
            U.putDouble(address + 8L, self.y);
            U.putDouble(address + 16L, self.z);
            U.putDouble(address + 24L, self.w);
            return buf;
        }

        public DoubleQuat loadAbsolute(int index, DoubleBuffer buf) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return API.loadAbsolute(index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 8L;
            double _c0 = _U.getDouble(address);
            double _c1 = _U.getDouble(address + 8L);
            double _c2 = _U.getDouble(address + 16L);
            double _c3 = _U.getDouble(address + 24L);
            return new DoubleQuat(_c0, _c1, _c2, _c3);
        }

        public ByteBuffer storeAbsolute(DoubleQuat self, int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return storeAbsoluteElse(self, index, buf);
            long address = U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            U.putDouble(address, self.x);
            U.putDouble(address + 8L, self.y);
            U.putDouble(address + 16L, self.z);
            U.putDouble(address + 24L, self.w);
            return buf;
        }

        private static ByteBuffer storeAbsoluteElse(DoubleQuat self, int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.storeAbsolute(self, index, buf);
            long address = U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            U.putDouble(bytes, address, self.x);
            U.putDouble(bytes, address + 8L, self.y);
            U.putDouble(bytes, address + 16L, self.z);
            U.putDouble(bytes, address + 24L, self.w);
            return buf;
        }

        public DoubleQuat loadAbsolute(int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return loadAbsoluteElse(index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            double _c0 = _U.getDouble(address);
            double _c1 = _U.getDouble(address + 8L);
            double _c2 = _U.getDouble(address + 16L);
            double _c3 = _U.getDouble(address + 24L);
            return new DoubleQuat(_c0, _c1, _c2, _c3);
        }

        private static DoubleQuat loadAbsoluteElse(int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.loadAbsolute(index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            double _c0 = _U.getDouble(bytes, address);
            double _c1 = _U.getDouble(bytes, address + 8L);
            double _c2 = _U.getDouble(bytes, address + 16L);
            double _c3 = _U.getDouble(bytes, address + 24L);
            return new DoubleQuat(_c0, _c1, _c2, _c3);
        }

        public FloatBuffer storeAbsolute(DoubleQuat self, int index, FloatBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return API.storeAbsolute(self, index, buf);
            long address = U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 4L;
            U.putFloat(address, (float) self.x);
            U.putFloat(address + 4L, (float) self.y);
            U.putFloat(address + 8L, (float) self.z);
            U.putFloat(address + 12L, (float) self.w);
            return buf;
        }

        public DoubleQuat loadAbsolute(int index, FloatBuffer buf) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return API.loadAbsolute(index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 4L;
            double _c0 = _U.getFloat(address);
            double _c1 = _U.getFloat(address + 4L);
            double _c2 = _U.getFloat(address + 8L);
            double _c3 = _U.getFloat(address + 12L);
            return new DoubleQuat(_c0, _c1, _c2, _c3);
        }

        public ByteBuffer storeFloatAbsolute(DoubleQuat self, int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return storeFloatAbsoluteElse(self, index, buf);
            long address = U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            U.putFloat(address, (float) self.x);
            U.putFloat(address + 4L, (float) self.y);
            U.putFloat(address + 8L, (float) self.z);
            U.putFloat(address + 12L, (float) self.w);
            return buf;
        }

        private static ByteBuffer storeFloatAbsoluteElse(DoubleQuat self, int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.storeFloatAbsolute(self, index, buf);
            long address = U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            U.putFloat(bytes, address, (float) self.x);
            U.putFloat(bytes, address + 4L, (float) self.y);
            U.putFloat(bytes, address + 8L, (float) self.z);
            U.putFloat(bytes, address + 12L, (float) self.w);
            return buf;
        }

        public DoubleQuat loadFloatAbsolute(int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return loadFloatAbsoluteElse(index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            double _c0 = _U.getFloat(address);
            double _c1 = _U.getFloat(address + 4L);
            double _c2 = _U.getFloat(address + 8L);
            double _c3 = _U.getFloat(address + 12L);
            return new DoubleQuat(_c0, _c1, _c2, _c3);
        }

        private static DoubleQuat loadFloatAbsoluteElse(int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.loadFloatAbsolute(index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            double _c0 = _U.getFloat(bytes, address);
            double _c1 = _U.getFloat(bytes, address + 4L);
            double _c2 = _U.getFloat(bytes, address + 8L);
            double _c3 = _U.getFloat(bytes, address + 12L);
            return new DoubleQuat(_c0, _c1, _c2, _c3);
        }
    }

    private abstract static class DoubleQuatRawOps {
        public abstract DoubleQuat storeUnsafe(DoubleQuat self, long address);
        public abstract DoubleQuat loadUnsafe(long address);
        public abstract DoubleQuat storeFloatUnsafe(DoubleQuat self, long address);
        public abstract DoubleQuat loadFloatUnsafe(long address);
    }

    private static final class DoubleQuatRawOpsApi extends DoubleQuatRawOps {
        public DoubleQuat storeUnsafe(DoubleQuat self, long address) {
            self.store(0L, virtualMemory().asSlice(address, 32L));
            return self;
        }

        public DoubleQuat loadUnsafe(long address) {
            return DoubleQuat.load(0L, virtualMemory().asSlice(address, 32L));
        }

        public DoubleQuat storeFloatUnsafe(DoubleQuat self, long address) {
            self.storeFloat(0L, virtualMemory().asSlice(address, 16L));
            return self;
        }

        public DoubleQuat loadFloatUnsafe(long address) {
            return DoubleQuat.loadFloat(0L, virtualMemory().asSlice(address, 16L));
        }
    }

    private static final class DoubleQuatRawOpsUnsafe extends DoubleQuatRawOps {
        public DoubleQuat storeUnsafe(DoubleQuat self, long address) {
            U.putDouble(address, self.x);
            U.putDouble(address + 8L, self.y);
            U.putDouble(address + 16L, self.z);
            U.putDouble(address + 24L, self.w);
            return self;
        }

        public DoubleQuat storeHeap(DoubleQuat self, byte[] bytes, long address) {
            U.putDouble(bytes, address, self.x);
            U.putDouble(bytes, address + 8L, self.y);
            U.putDouble(bytes, address + 16L, self.z);
            U.putDouble(bytes, address + 24L, self.w);
            return self;
        }

        public DoubleQuat loadUnsafe(long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getDouble(address);
            double _c1 = _U.getDouble(address + 8L);
            double _c2 = _U.getDouble(address + 16L);
            double _c3 = _U.getDouble(address + 24L);
            return new DoubleQuat(_c0, _c1, _c2, _c3);
        }

        public DoubleQuat loadHeap(byte[] bytes, long address) {
            double _c0 = U.getDouble(bytes, address);
            double _c1 = U.getDouble(bytes, address + 8L);
            double _c2 = U.getDouble(bytes, address + 16L);
            double _c3 = U.getDouble(bytes, address + 24L);
            return new DoubleQuat(_c0, _c1, _c2, _c3);
        }

        public DoubleQuat storeFloatUnsafe(DoubleQuat self, long address) {
            U.putFloat(address, (float) self.x);
            U.putFloat(address + 4L, (float) self.y);
            U.putFloat(address + 8L, (float) self.z);
            U.putFloat(address + 12L, (float) self.w);
            return self;
        }

        public DoubleQuat storeFloatHeap(DoubleQuat self, byte[] bytes, long address) {
            U.putFloat(bytes, address, (float) self.x);
            U.putFloat(bytes, address + 4L, (float) self.y);
            U.putFloat(bytes, address + 8L, (float) self.z);
            U.putFloat(bytes, address + 12L, (float) self.w);
            return self;
        }

        public DoubleQuat loadFloatUnsafe(long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getFloat(address);
            double _c1 = _U.getFloat(address + 4L);
            double _c2 = _U.getFloat(address + 8L);
            double _c3 = _U.getFloat(address + 12L);
            return new DoubleQuat(_c0, _c1, _c2, _c3);
        }

        public DoubleQuat loadFloatHeap(byte[] bytes, long address) {
            double _c0 = U.getFloat(bytes, address);
            double _c1 = U.getFloat(bytes, address + 4L);
            double _c2 = U.getFloat(bytes, address + 8L);
            double _c3 = U.getFloat(bytes, address + 12L);
            return new DoubleQuat(_c0, _c1, _c2, _c3);
        }
    }
}
