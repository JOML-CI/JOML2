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
 * Immutable dual quaternion of double-precision {@code double} components, declared as a value
 * record.
 * <p>
 * Operations leave their operands unchanged. If the result equals an operand, JOML may return that
 * operand. Value records have no identity and the JVM may flatten them.
 * <p>
 * A rigid motion is a unit dual quaternion: a unit real part, and a dual part orthogonal to it. The
 * operations that apply or convert this dual quaternion, and {@code inverseUnit}, assume it and do
 * not divide the real part's length out; {@code invert} is the general inverse of any dual
 * quaternion with a non-zero real part. A value that has drifted from unit length (after many
 * multiplications, say) gives wrong results rather than an error: {@code normalize} it first.
 * <p>
 * {@code equals} compares component bits using {@code Double.doubleToLongBits}. It distinguishes
 * {@code 0.0} from {@code -0.0} and treats all NaNs as equal. {@code hashCode} uses the same bit
 * patterns.
 * <p>
 * {@code equalsEpsilon} checks each component against the tolerance. A NaN never matches. Even
 * equal infinities fail this test because {@code Inf - Inf} is NaN. An infinity matches a finite
 * value only if {@code epsilon} is infinite.
 *
 * @param rX the {@code rX} component
 * @param rY the {@code rY} component
 * @param rZ the {@code rZ} component
 * @param rW the {@code rW} component
 * @param dX the {@code dX} component
 * @param dY the {@code dY} component
 * @param dZ the {@code dZ} component
 * @param dW the {@code dW} component
 */
@jdk.internal.vm.annotation.LooselyConsistentValue
public value record DoubleDualQuat(double rX, double rY, double rZ, double rW, double dX, double dY, double dZ, double dW) {
    /** Bytes per value in the default {@code store}/{@code load} layout. */
    public static final int BYTES = 64;

    /** The zero dual quaternion (all components 0). */
    public static final DoubleDualQuat ZERO = new DoubleDualQuat(0, 0, 0, 0, 0, 0, 0, 0);

    /** The identity dual quaternion. */
    public static final DoubleDualQuat IDENTITY = new DoubleDualQuat();

    /**
     * Canonical constructor.
     * <p>
     * Valid input: any value, including NaN and infinities.
     *
     * @param rX the {@code rX} component
     * @param rY the {@code rY} component
     * @param rZ the {@code rZ} component
     * @param rW the {@code rW} component
     * @param dX the {@code dX} component
     * @param dY the {@code dY} component
     * @param dZ the {@code dZ} component
     * @param dW the {@code dW} component
     */
    public DoubleDualQuat(double rX, double rY, double rZ, double rW, double dX, double dY, double dZ, double dW) {
        this.rX = rX;
        this.rY = rY;
        this.rZ = rZ;
        this.rW = rW;
        this.dX = dX;
        this.dY = dY;
        this.dZ = dZ;
        this.dW = dW;
    }

    /**
     * Create a new instance initialized to the identity.
     * <p>
     * Valid input: no input required.
     */
    public DoubleDualQuat() {
        this(0, 0, 0, 1, 0, 0, 0, 0);
    }

    /**
     * Create a dual quaternion from its real and dual parts.
     * <p>
     * Valid input: any value, including NaN and infinities.
     *
     * @param real the real part, i.e. the rotation quaternion
     * @param dual the dual part, carrying the translation
     */
    public DoubleDualQuat(DoubleQuat real, DoubleQuat dual) {
        this(real.x(), real.y(), real.z(), real.w(), dual.x(), dual.y(), dual.z(), dual.w());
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
    public static DoubleDualQuat[] newArray(int length) {
        return (DoubleDualQuat[]) org.joml2.internal.value.FlatArrays.newArray(DoubleDualQuat.class, length, ZERO);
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
    public static DoubleDualQuat[] newArray(int length, DoubleDualQuat init) {
        return (DoubleDualQuat[]) org.joml2.internal.value.FlatArrays.newArray(DoubleDualQuat.class, length, init);
    }

    /** {@return the {@code rX} component} <p>Valid input: any value, including NaN and infinities. */
    public double rX() { return rX; }

    /** {@return the {@code rY} component} <p>Valid input: any value, including NaN and infinities. */
    public double rY() { return rY; }

    /** {@return the {@code rZ} component} <p>Valid input: any value, including NaN and infinities. */
    public double rZ() { return rZ; }

    /** {@return the {@code rW} component} <p>Valid input: any value, including NaN and infinities. */
    public double rW() { return rW; }

    /** {@return the {@code dX} component} <p>Valid input: any value, including NaN and infinities. */
    public double dX() { return dX; }

    /** {@return the {@code dY} component} <p>Valid input: any value, including NaN and infinities. */
    public double dY() { return dY; }

    /** {@return the {@code dZ} component} <p>Valid input: any value, including NaN and infinities. */
    public double dZ() { return dZ; }

    /** {@return the {@code dW} component} <p>Valid input: any value, including NaN and infinities. */
    public double dW() { return dW; }

    /**
     * Add {@code other} to this dual quaternion.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the dual quaternion to add
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat add(DoubleDualQuat other) {
        double otherRX = other.rX;
        double otherRY = other.rY;
        double otherRZ = other.rZ;
        double otherRW = other.rW;
        double otherDX = other.dX;
        double otherDY = other.dY;
        double otherDZ = other.dZ;
        double otherDW = other.dW;
        return new DoubleDualQuat(otherRX + this.rX, otherRY + this.rY, otherRZ + this.rZ, otherRW + this.rW, otherDX + this.dX, otherDY + this.dY, otherDZ + this.dZ, otherDW + this.dW);
    }

    /**
     * Add ({@code otherRX}, {@code otherRY}, {@code otherRZ}, {@code otherRW}, {@code otherDX},
     * {@code otherDY}, {@code otherDZ}, {@code otherDW}) to this dual quaternion.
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
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat add(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW) {
        return new DoubleDualQuat(otherRX + this.rX, otherRY + this.rY, otherRZ + this.rZ, otherRW + this.rW, otherDX + this.dX, otherDY + this.dY, otherDZ + this.dZ, otherDW + this.dW);
    }

    /**
     * Multiply each component of this dual quaternion by {@code scalar}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param scalar the factor to multiply each component by
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat mul(double scalar) {
        return new DoubleDualQuat(scalar * this.rX, scalar * this.rY, scalar * this.rZ, scalar * this.rW, scalar * this.dX, scalar * this.dY, scalar * this.dZ, scalar * this.dW);
    }

    /**
     * Negate this dual quaternion.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat negate() {
        return new DoubleDualQuat(-this.rX, -this.rY, -this.rZ, -this.rW, -this.dX, -this.dY, -this.dZ, -this.dW);
    }

    /**
     * Subtract {@code other} from this dual quaternion.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the dual quaternion to subtract
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat sub(DoubleDualQuat other) {
        double otherRX = other.rX;
        double otherRY = other.rY;
        double otherRZ = other.rZ;
        double otherRW = other.rW;
        double otherDX = other.dX;
        double otherDY = other.dY;
        double otherDZ = other.dZ;
        double otherDW = other.dW;
        return new DoubleDualQuat(this.rX - otherRX, this.rY - otherRY, this.rZ - otherRZ, this.rW - otherRW, this.dX - otherDX, this.dY - otherDY, this.dZ - otherDZ, this.dW - otherDW);
    }

    /**
     * Subtract ({@code otherRX}, {@code otherRY}, {@code otherRZ}, {@code otherRW},
     * {@code otherDX}, {@code otherDY}, {@code otherDZ}, {@code otherDW}) from this dual
     * quaternion.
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
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat sub(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW) {
        return new DoubleDualQuat(this.rX - otherRX, this.rY - otherRY, this.rZ - otherRZ, this.rW - otherRW, this.dX - otherDX, this.dY - otherDY, this.dZ - otherDZ, this.dW - otherDW);
    }

    /**
     * Convert this dual quaternion to {@code float} precision, returning the result as a new
     * instance.
     * <p>
     * The conversion may lose precision or range.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return a new {@code FloatDualQuat} holding the result
     */
    public FloatDualQuat toFloat() {
        return new FloatDualQuat((float) this.rX, (float) this.rY, (float) this.rZ, (float) this.rW, (float) this.dX, (float) this.dY, (float) this.dZ, (float) this.dW);
    }

    /**
     * Create the rigid motion of the given rigid transform (an exact conversion - both represent
     * rotation plus translation).
     * <p>
     * Valid input: the rotation of {@code r} must have unit length.
     *
     * @param r the rigid transform to convert
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeFromRigid(DoubleRigid r) {
        double rTX = r.tX();
        double rTY = r.tY();
        double rTZ = r.tZ();
        double rRX = r.rX();
        double rRY = r.rY();
        double rRZ = r.rZ();
        double rRW = r.rW();
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = 0.5 * rTZ;
            double _t1 = 0.5 * rTY;
            double _t2 = 0.5 * rTX;
            return new DoubleDualQuat(rRX, rRY, rRZ, rRW, java.lang.Math.fma(-rRY, _t0, java.lang.Math.fma(rRZ, _t1, rRW * _t2)), java.lang.Math.fma(rRX, _t0, java.lang.Math.fma(rRW, _t1, -(rRZ * _t2))), java.lang.Math.fma(rRW, _t0, java.lang.Math.fma(rRY, _t2, -(rRX * _t1))), -java.lang.Math.fma(rRZ, _t0, java.lang.Math.fma(rRX, _t2, rRY * _t1)));
        } else {
            double _t0 = 0.5 * rTZ;
            double _t1 = 0.5 * rTY;
            double _t2 = 0.5 * rTX;
            return new DoubleDualQuat(rRX, rRY, rRZ, rRW, rRZ * _t1 + rRW * _t2 - rRY * _t0, rRX * _t0 + (rRW * _t1 - rRZ * _t2), rRW * _t0 + (rRY * _t2 - rRX * _t1), -(rRZ * _t0 + (rRX * _t2 + rRY * _t1)));
        }
    }

    /**
     * Create the rigid motion of the given rigid transform (an exact conversion - both represent
     * rotation plus translation).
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
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeFromRigid(double rTX, double rTY, double rTZ, double rRX, double rRY, double rRZ, double rRW) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = 0.5 * rTZ;
            double _t1 = 0.5 * rTY;
            double _t2 = 0.5 * rTX;
            return new DoubleDualQuat(rRX, rRY, rRZ, rRW, java.lang.Math.fma(-rRY, _t0, java.lang.Math.fma(rRZ, _t1, rRW * _t2)), java.lang.Math.fma(rRX, _t0, java.lang.Math.fma(rRW, _t1, -(rRZ * _t2))), java.lang.Math.fma(rRW, _t0, java.lang.Math.fma(rRY, _t2, -(rRX * _t1))), -java.lang.Math.fma(rRZ, _t0, java.lang.Math.fma(rRX, _t2, rRY * _t1)));
        } else {
            double _t0 = 0.5 * rTZ;
            double _t1 = 0.5 * rTY;
            double _t2 = 0.5 * rTX;
            return new DoubleDualQuat(rRX, rRY, rRZ, rRW, rRZ * _t1 + rRW * _t2 - rRY * _t0, rRX * _t0 + (rRW * _t1 - rRZ * _t2), rRW * _t0 + (rRY * _t2 - rRX * _t1), -(rRZ * _t0 + (rRX * _t2 + rRY * _t1)));
        }
    }

    /**
     * Create the rigid motion (rotation and translation) of the given transform; the scale is
     * dropped (dual quaternions cannot represent it).
     * <p>
     * Valid input: the rotation of {@code t} must have unit length.
     *
     * @param t the transform to convert
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeFromTransform(DoubleTransform t) {
        double tTX = t.tX();
        double tTY = t.tY();
        double tTZ = t.tZ();
        double tRX = t.rX();
        double tRY = t.rY();
        double tRZ = t.rZ();
        double tRW = t.rW();
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = 0.5 * tTZ;
            double _t1 = 0.5 * tTY;
            double _t2 = 0.5 * tTX;
            return new DoubleDualQuat(tRX, tRY, tRZ, tRW, java.lang.Math.fma(-tRY, _t0, java.lang.Math.fma(tRZ, _t1, tRW * _t2)), java.lang.Math.fma(tRX, _t0, java.lang.Math.fma(tRW, _t1, -(tRZ * _t2))), java.lang.Math.fma(tRW, _t0, java.lang.Math.fma(tRY, _t2, -(tRX * _t1))), -java.lang.Math.fma(tRZ, _t0, java.lang.Math.fma(tRX, _t2, tRY * _t1)));
        } else {
            double _t0 = 0.5 * tTZ;
            double _t1 = 0.5 * tTY;
            double _t2 = 0.5 * tTX;
            return new DoubleDualQuat(tRX, tRY, tRZ, tRW, tRZ * _t1 + tRW * _t2 - tRY * _t0, tRX * _t0 + (tRW * _t1 - tRZ * _t2), tRW * _t0 + (tRY * _t2 - tRX * _t1), -(tRZ * _t0 + (tRX * _t2 + tRY * _t1)));
        }
    }

    /**
     * Create the rigid motion (rotation and translation) of the given transform; the scale is
     * dropped (dual quaternions cannot represent it).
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
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeFromTransform(double tTX, double tTY, double tTZ, double tRX, double tRY, double tRZ, double tRW, double tSX, double tSY, double tSZ) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = 0.5 * tTZ;
            double _t1 = 0.5 * tTY;
            double _t2 = 0.5 * tTX;
            return new DoubleDualQuat(tRX, tRY, tRZ, tRW, java.lang.Math.fma(-tRY, _t0, java.lang.Math.fma(tRZ, _t1, tRW * _t2)), java.lang.Math.fma(tRX, _t0, java.lang.Math.fma(tRW, _t1, -(tRZ * _t2))), java.lang.Math.fma(tRW, _t0, java.lang.Math.fma(tRY, _t2, -(tRX * _t1))), -java.lang.Math.fma(tRZ, _t0, java.lang.Math.fma(tRX, _t2, tRY * _t1)));
        } else {
            double _t0 = 0.5 * tTZ;
            double _t1 = 0.5 * tTY;
            double _t2 = 0.5 * tTX;
            return new DoubleDualQuat(tRX, tRY, tRZ, tRW, tRZ * _t1 + tRW * _t2 - tRY * _t0, tRX * _t0 + (tRW * _t1 - tRZ * _t2), tRW * _t0 + (tRY * _t2 - tRX * _t1), -(tRZ * _t0 + (tRX * _t2 + tRY * _t1)));
        }
    }

    /**
     * Convert this unit dual quaternion to a rigid transform (an exact conversion - both represent
     * rotation plus translation).
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @return the resulting rigid transform
     */
    public DoubleRigid toRigid() {
        if (!org.joml2.internal.FmaSwitch.ON) return new DoubleRigid(2.0 * (this.rY * this.dZ - this.rZ * this.dY + (this.rW * this.dX - this.rX * this.dW)), 2.0 * (this.rZ * this.dX - this.rX * this.dZ + (this.rW * this.dY - this.rY * this.dW)), 2.0 * (this.rX * this.dY - this.rY * this.dX + (this.rW * this.dZ - this.rZ * this.dW)), this.rX, this.rY, this.rZ, this.rW);
        return new DoubleRigid(2.0 * (java.lang.Math.fma(this.rY, this.dZ, -(this.rZ * this.dY)) + java.lang.Math.fma(this.rW, this.dX, this.rX * -this.dW)), 2.0 * (java.lang.Math.fma(this.rZ, this.dX, -(this.rX * this.dZ)) + java.lang.Math.fma(this.rW, this.dY, this.rY * -this.dW)), 2.0 * (java.lang.Math.fma(this.rX, this.dY, -(this.rY * this.dX)) + java.lang.Math.fma(this.rW, this.dZ, this.rZ * -this.dW)), this.rX, this.rY, this.rZ, this.rW);
    }

    /**
     * Convert this unit dual quaternion to a TRS transform (translation and rotation from the rigid
     * motion, scale = 1).
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @return the resulting transform
     */
    public DoubleTransform toTransform() {
        if (!org.joml2.internal.FmaSwitch.ON) return toTransform_mulAdd();
        return new DoubleTransform(2.0 * (java.lang.Math.fma(this.rY, this.dZ, -(this.rZ * this.dY)) + java.lang.Math.fma(this.rW, this.dX, this.rX * -this.dW)), 2.0 * (java.lang.Math.fma(this.rZ, this.dX, -(this.rX * this.dZ)) + java.lang.Math.fma(this.rW, this.dY, this.rY * -this.dW)), 2.0 * (java.lang.Math.fma(this.rX, this.dY, -(this.rY * this.dX)) + java.lang.Math.fma(this.rW, this.dZ, this.rZ * -this.dW)), this.rX, this.rY, this.rZ, this.rW, 1.0, 1.0, 1.0);
    }

    /** {@code toTransform} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleTransform toTransform_mulAdd() {
        return new DoubleTransform(2.0 * (this.rY * this.dZ - this.rZ * this.dY + (this.rW * this.dX - this.rX * this.dW)), 2.0 * (this.rZ * this.dX - this.rX * this.dZ + (this.rW * this.dY - this.rY * this.dW)), 2.0 * (this.rX * this.dY - this.rY * this.dX + (this.rW * this.dZ - this.rZ * this.dW)), this.rX, this.rY, this.rZ, this.rW, 1.0, 1.0, 1.0);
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
     * Create the rotation of {@code angle} radians about the axis {@code axis}, combined with a
     * translation by {@code translation}.
     * <p>
     * Valid input: {@code axis} must have unit length.
     *
     * @param axis the rotation axis
     * @param angle the angle in radians
     * @param translation the translation
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeFromAxisAngle(Double3 axis, double angle, Double3 translation) {
        double axisX = axis.x();
        double axisY = axis.y();
        double axisZ = axis.z();
        double translationX = translation.x();
        double translationY = translation.y();
        double translationZ = translation.z();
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
        return new DoubleDualQuat(_t6, _t7, _t8, _t2, java.lang.Math.fma(-_t3, _t7, java.lang.Math.fma(_t4, _t2, _t5 * _t8)), java.lang.Math.fma(_t3, _t6, java.lang.Math.fma(_t5, _t2, -(_t4 * _t8))), java.lang.Math.fma(_t3, _t2, java.lang.Math.fma(_t4, _t7, -(_t5 * _t6))), -java.lang.Math.fma(_t3, _t8, java.lang.Math.fma(_t4, _t6, _t5 * _t7)));
    }

    /**
     * Create the rotation of {@code angle} radians about the axis ({@code axisX}, {@code axisY},
     * {@code axisZ}), combined with a translation by ({@code translationX}, {@code translationY},
     * {@code translationZ}).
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
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeFromAxisAngle(double axisX, double axisY, double axisZ, double angle, double translationX, double translationY, double translationZ) {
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
        return new DoubleDualQuat(_t6, _t7, _t8, _t2, java.lang.Math.fma(-_t3, _t7, java.lang.Math.fma(_t4, _t2, _t5 * _t8)), java.lang.Math.fma(_t3, _t6, java.lang.Math.fma(_t5, _t2, -(_t4 * _t8))), java.lang.Math.fma(_t3, _t2, java.lang.Math.fma(_t4, _t7, -(_t5 * _t6))), -java.lang.Math.fma(_t3, _t8, java.lang.Math.fma(_t4, _t6, _t5 * _t7)));
    }

    /** {@code makeFromAxisAngle} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static DoubleDualQuat makeFromAxisAngle_mulAdd(double axisX, double axisY, double axisZ, double angle, double translationX, double translationY, double translationZ) {
        double _t0 = 0.5 * angle;
        double _t1 = Math.sinWithCos(_t0);
        double _t2 = Math.cosWithSin(_t0);
        double _t3 = 0.5 * translationZ;
        double _t4 = 0.5 * translationX;
        double _t5 = 0.5 * translationY;
        double _t6 = axisX * _t1;
        double _t7 = axisY * _t1;
        double _t8 = axisZ * _t1;
        return new DoubleDualQuat(_t6, _t7, _t8, _t2, _t4 * _t2 + _t5 * _t8 - _t3 * _t7, _t3 * _t6 + (_t5 * _t2 - _t4 * _t8), _t3 * _t2 + (_t4 * _t7 - _t5 * _t6), -(_t3 * _t8 + (_t4 * _t6 + _t5 * _t7)));
    }

    /**
     * Create an identity dual quaternion.
     * <p>
     * Valid input: no input required.
     *
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeIdentity() {
        return new DoubleDualQuat(0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 0.0);
    }

    /**
     * Create a rigid transformation that first rotates by {@code rotation} and then translates by
     * {@code translation} ({@code T * R}).
     * <p>
     * Valid input: {@code rotation} must have unit length.
     *
     * @param translation the translation
     * @param rotation the rotation
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeTranslationRotation(Double3 translation, DoubleQuat rotation) {
        double translationX = translation.x();
        double translationY = translation.y();
        double translationZ = translation.z();
        double rotationX = rotation.x();
        double rotationY = rotation.y();
        double rotationZ = rotation.z();
        double rotationW = rotation.w();
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = 0.5 * translationZ;
            double _t1 = 0.5 * translationY;
            double _t2 = 0.5 * translationX;
            return new DoubleDualQuat(rotationX, rotationY, rotationZ, rotationW, java.lang.Math.fma(-rotationY, _t0, java.lang.Math.fma(rotationZ, _t1, rotationW * _t2)), java.lang.Math.fma(rotationX, _t0, java.lang.Math.fma(rotationW, _t1, -(rotationZ * _t2))), java.lang.Math.fma(rotationW, _t0, java.lang.Math.fma(rotationY, _t2, -(rotationX * _t1))), -java.lang.Math.fma(rotationZ, _t0, java.lang.Math.fma(rotationX, _t2, rotationY * _t1)));
        } else {
            double _t0 = 0.5 * translationZ;
            double _t1 = 0.5 * translationY;
            double _t2 = 0.5 * translationX;
            return new DoubleDualQuat(rotationX, rotationY, rotationZ, rotationW, rotationZ * _t1 + rotationW * _t2 - rotationY * _t0, rotationX * _t0 + (rotationW * _t1 - rotationZ * _t2), rotationW * _t0 + (rotationY * _t2 - rotationX * _t1), -(rotationZ * _t0 + (rotationX * _t2 + rotationY * _t1)));
        }
    }

    /**
     * Create a rigid transformation that first rotates by ({@code rotationX}, {@code rotationY},
     * {@code rotationZ}, {@code rotationW}) and then translates by ({@code translationX},
     * {@code translationY}, {@code translationZ}) ({@code T * R}).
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
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeTranslationRotation(double translationX, double translationY, double translationZ, double rotationX, double rotationY, double rotationZ, double rotationW) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = 0.5 * translationZ;
            double _t1 = 0.5 * translationY;
            double _t2 = 0.5 * translationX;
            return new DoubleDualQuat(rotationX, rotationY, rotationZ, rotationW, java.lang.Math.fma(-rotationY, _t0, java.lang.Math.fma(rotationZ, _t1, rotationW * _t2)), java.lang.Math.fma(rotationX, _t0, java.lang.Math.fma(rotationW, _t1, -(rotationZ * _t2))), java.lang.Math.fma(rotationW, _t0, java.lang.Math.fma(rotationY, _t2, -(rotationX * _t1))), -java.lang.Math.fma(rotationZ, _t0, java.lang.Math.fma(rotationX, _t2, rotationY * _t1)));
        } else {
            double _t0 = 0.5 * translationZ;
            double _t1 = 0.5 * translationY;
            double _t2 = 0.5 * translationX;
            return new DoubleDualQuat(rotationX, rotationY, rotationZ, rotationW, rotationZ * _t1 + rotationW * _t2 - rotationY * _t0, rotationX * _t0 + (rotationW * _t1 - rotationZ * _t2), rotationW * _t0 + (rotationY * _t2 - rotationX * _t1), -(rotationZ * _t0 + (rotationX * _t2 + rotationY * _t1)));
        }
    }

    /**
     * Create an all-zero dual quaternion.
     * <p>
     * Valid input: no input required.
     *
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeZero() {
        return DoubleDualQuat.ZERO;
    }

    /**
     * Create a rotation by {@code rotation}.
     * <p>
     * Valid input: {@code rotation} must have unit length.
     *
     * @param rotation the rotation
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeRotation(DoubleQuat rotation) {
        double rotationX = rotation.x();
        double rotationY = rotation.y();
        double rotationZ = rotation.z();
        double rotationW = rotation.w();
        return new DoubleDualQuat(rotationX, rotationY, rotationZ, rotationW, 0.0, 0.0, 0.0, 0.0);
    }

    /**
     * Create a rotation by ({@code rotationX}, {@code rotationY}, {@code rotationZ},
     * {@code rotationW}).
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
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeRotation(double rotationX, double rotationY, double rotationZ, double rotationW) {
        return new DoubleDualQuat(rotationX, rotationY, rotationZ, rotationW, 0.0, 0.0, 0.0, 0.0);
    }

    /**
     * Create a translation by {@code translation}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param translation the translation
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeTranslation(Double3 translation) {
        double translationX = translation.x();
        double translationY = translation.y();
        double translationZ = translation.z();
        return new DoubleDualQuat(0.0, 0.0, 0.0, 1.0, 0.5 * translationX, 0.5 * translationY, 0.5 * translationZ, 0.0);
    }

    /**
     * Create a translation by ({@code translationX}, {@code translationY}, {@code translationZ}).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param translationX the {@code x} component of the vector
     *        {@code (translationX, translationY, translationZ)}
     * @param translationY the {@code y} component of the vector
     *        {@code (translationX, translationY, translationZ)}
     * @param translationZ the {@code z} component of the vector
     *        {@code (translationX, translationY, translationZ)}
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeTranslation(double translationX, double translationY, double translationZ) {
        return new DoubleDualQuat(0.0, 0.0, 0.0, 1.0, 0.5 * translationX, 0.5 * translationY, 0.5 * translationZ, 0.0);
    }

    /**
     * Blend this dual quaternion with {@code other} using dual-quaternion linear blending with the
     * weight {@code t}.
     * <p>
     * The interpolation starts at this dual quaternion (weight {@code 0}) and ends at {@code other}
     * (weight {@code 1}).
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion; {@code other} must be a
     * unit dual quaternion; {@code t} must lie in {@code [0, 1]}.
     *
     * @param other the dual quaternion to blend towards
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat dlb(DoubleDualQuat other, double t) {
        return dlb(other.rX, other.rY, other.rZ, other.rW, other.dX, other.dY, other.dZ, other.dW, t);
    }

    /**
     * Blend this dual quaternion with ({@code otherRX}, {@code otherRY}, {@code otherRZ},
     * {@code otherRW}, {@code otherDX}, {@code otherDY}, {@code otherDZ}, {@code otherDW}) using
     * dual-quaternion linear blending with the weight {@code t}.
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
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat dlb(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, double t) {
        if (!org.joml2.internal.FmaSwitch.ON) return dlb_mulAdd(otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW, t);
        double _t0 = 1.0 - t;
        double _t10 = java.lang.Math.fma(otherRX, this.rX, otherRY * this.rY) + java.lang.Math.fma(otherRZ, this.rZ, otherRW * this.rW) < 0.0 ? -t : t;
        double _t11 = java.lang.Math.fma(otherRX, _t10, this.rX * _t0);
        double _t12 = java.lang.Math.fma(otherRY, _t10, this.rY * _t0);
        double _t13 = java.lang.Math.fma(otherRZ, _t10, this.rZ * _t0);
        double _t14 = java.lang.Math.fma(otherRW, _t10, this.rW * _t0);
        double _t20 = 1.0 / java.lang.Math.sqrt(java.lang.Math.fma(_t11, _t11, _t12 * _t12) + java.lang.Math.fma(_t13, _t13, _t14 * _t14));
        double _t21 = _t0 * _t20;
        double _t22 = _t20 * _t10;
        return new DoubleDualQuat(_t11 * _t20, _t12 * _t20, _t13 * _t20, _t14 * _t20, java.lang.Math.fma(otherDX, _t22, this.dX * _t21), java.lang.Math.fma(otherDY, _t22, this.dY * _t21), java.lang.Math.fma(otherDZ, _t22, this.dZ * _t21), java.lang.Math.fma(otherDW, _t22, this.dW * _t21));
    }

    /** {@code dlb} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat dlb_mulAdd(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, double t) {
        double _t0 = 1.0 - t;
        double _t10 = otherRX * this.rX + otherRY * this.rY + (otherRZ * this.rZ + otherRW * this.rW) < 0.0 ? -t : t;
        double _t11 = otherRX * _t10 + this.rX * _t0;
        double _t12 = otherRY * _t10 + this.rY * _t0;
        double _t13 = otherRZ * _t10 + this.rZ * _t0;
        double _t14 = otherRW * _t10 + this.rW * _t0;
        double _t20 = 1.0 / java.lang.Math.sqrt(_t11 * _t11 + _t12 * _t12 + (_t13 * _t13 + _t14 * _t14));
        double _t21 = _t0 * _t20;
        double _t22 = _t20 * _t10;
        return new DoubleDualQuat(_t11 * _t20, _t12 * _t20, _t13 * _t20, _t14 * _t20, otherDX * _t22 + this.dX * _t21, otherDY * _t22 + this.dY * _t21, otherDZ * _t22 + this.dZ * _t21, otherDW * _t22 + this.dW * _t21);
    }

    /**
     * Linearly interpolate between this dual quaternion and {@code other} using the interpolation
     * factor {@code t}.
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
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat lerp(DoubleDualQuat other, double t) {
        return lerp(other.rX, other.rY, other.rZ, other.rW, other.dX, other.dY, other.dZ, other.dW, t);
    }

    /**
     * Linearly interpolate between this dual quaternion and ({@code otherRX}, {@code otherRY},
     * {@code otherRZ}, {@code otherRW}, {@code otherDX}, {@code otherDY}, {@code otherDZ},
     * {@code otherDW}) using the interpolation factor {@code t}.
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
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat lerp(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, double t) {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new DoubleDualQuat(java.lang.Math.fma(t, otherRX - this.rX, this.rX), java.lang.Math.fma(t, otherRY - this.rY, this.rY), java.lang.Math.fma(t, otherRZ - this.rZ, this.rZ), java.lang.Math.fma(t, otherRW - this.rW, this.rW), java.lang.Math.fma(t, otherDX - this.dX, this.dX), java.lang.Math.fma(t, otherDY - this.dY, this.dY), java.lang.Math.fma(t, otherDZ - this.dZ, this.dZ), java.lang.Math.fma(t, otherDW - this.dW, this.dW));
        } else {
            return new DoubleDualQuat(t * (otherRX - this.rX) + this.rX, t * (otherRY - this.rY) + this.rY, t * (otherRZ - this.rZ) + this.rZ, t * (otherRW - this.rW) + this.rW, t * (otherDX - this.dX) + this.dX, t * (otherDY - this.dY) + this.dY, t * (otherDZ - this.dZ) + this.dZ, t * (otherDW - this.dW) + this.dW);
        }
    }

    /**
     * Screw-linearly interpolate between this dual quaternion and {@code other} using the
     * interpolation factor {@code t}.
     * <p>
     * The interpolation starts at this dual quaternion (interpolation factor {@code 0}) and ends at
     * {@code other} (interpolation factor {@code 1}).
     * <p>
     * Valid input: {@code other} must be a unit dual quaternion; this dual quaternion must be a
     * unit dual quaternion; {@code t} must lie in {@code [0, 1]}.
     *
     * @param other the dual quaternion to interpolate towards
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat sclerp(DoubleDualQuat other, double t) {
        return sclerp(other.rX, other.rY, other.rZ, other.rW, other.dX, other.dY, other.dZ, other.dW, t);
    }

    /** Private tail of {@code sclerp}; reached only through it. */
    private DoubleDualQuat sclerp_s1d9843f9_tail_fma(double _t13, double _t36, double _t38, double _t17, double _t31, double _t2, double _t26, double t, double otherRX, double _t37, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW) {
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
        return new DoubleDualQuat(java.lang.Math.fma(otherRX, _t39, this.rX * _t37), java.lang.Math.fma(otherRY, _t39, this.rY * _t37), java.lang.Math.fma(otherRZ, _t39, this.rZ * _t37), java.lang.Math.fma(otherRW, _t39, this.rW * _t37), java.lang.Math.fma(otherDX, _t39, java.lang.Math.fma(this.dX, _t37, java.lang.Math.fma(otherRX, _t43, this.rX * _t44))), java.lang.Math.fma(otherDY, _t39, java.lang.Math.fma(this.dY, _t37, java.lang.Math.fma(otherRY, _t43, this.rY * _t44))), java.lang.Math.fma(otherDZ, _t39, java.lang.Math.fma(this.dZ, _t37, java.lang.Math.fma(otherRZ, _t43, this.rZ * _t44))), java.lang.Math.fma(otherDW, _t39, java.lang.Math.fma(this.dW, _t37, java.lang.Math.fma(otherRW, _t43, this.rW * _t44))));
    }

    /** Private tail of {@code sclerp}; reached only through it. */
    private DoubleDualQuat sclerp_s1d9843f9_tail_mulAdd(double _t13, double _t36, double _t38, double _t17, double _t31, double _t2, double _t26, double t, double otherRX, double _t37, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW) {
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
        return new DoubleDualQuat(otherRX * _t39 + this.rX * _t37, otherRY * _t39 + this.rY * _t37, otherRZ * _t39 + this.rZ * _t37, otherRW * _t39 + this.rW * _t37, otherDX * _t39 + (this.dX * _t37 + (otherRX * _t43 + this.rX * _t44)), otherDY * _t39 + (this.dY * _t37 + (otherRY * _t43 + this.rY * _t44)), otherDZ * _t39 + (this.dZ * _t37 + (otherRZ * _t43 + this.rZ * _t44)), otherDW * _t39 + (this.dW * _t37 + (otherRW * _t43 + this.rW * _t44)));
    }

    /**
     * Screw-linearly interpolate between this dual quaternion and ({@code otherRX},
     * {@code otherRY}, {@code otherRZ}, {@code otherRW}, {@code otherDX}, {@code otherDY},
     * {@code otherDZ}, {@code otherDW}) using the interpolation factor {@code t}.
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
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat sclerp(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, double t) {
        if (!org.joml2.internal.FmaSwitch.ON) return sclerp_mulAdd(otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW, t);
        double _t2 = Math.min(t, 1.0 - t);
        double _t13 = java.lang.Math.fma(otherRW, this.rW, java.lang.Math.fma(otherRZ, this.rZ, java.lang.Math.fma(otherRX, this.rX, otherRY * this.rY)));
        double _t17 = Math.min(java.lang.Math.abs(_t13), 0.9999999999999999);
        double _t20 = 1.0 - _t17;
        double _t21 = Math.acos(_t17) * _t2;
        double _t23 = Math.cosWithSin(_t21);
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
        return sclerp_s1d9843f9_tail_fma(_t13, _t36, java.lang.Math.fma(_t31, _t17, -(_t23 * _t2)) * _t29 * _t29, _t17, _t31, _t2, java.lang.Math.fma(otherDX, this.rX, otherDY * this.rY) + java.lang.Math.fma(otherDZ, this.rZ, otherDW * this.rW) + (java.lang.Math.fma(otherRX, this.dX, otherRY * this.dY) + java.lang.Math.fma(otherRZ, this.dZ, otherRW * this.dW)), t, otherRX, _t37, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW);
    }

    /** {@code sclerp} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat sclerp_mulAdd(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, double t) {
        double _t2 = Math.min(t, 1.0 - t);
        double _t13 = otherRW * this.rW + (otherRZ * this.rZ + (otherRX * this.rX + otherRY * this.rY));
        double _t17 = Math.min(java.lang.Math.abs(_t13), 0.9999999999999999);
        double _t21 = Math.acos(_t17) * _t2;
        double _t23 = Math.cosWithSin(_t21);
        double _t29 = 1.0 / java.lang.Math.sqrt((1.0 - _t17) * (_t17 + 1));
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
        return sclerp_s1d9843f9_tail_mulAdd(_t13, _t36, (_t31 * _t17 - _t23 * _t2) * _t29 * _t29, _t17, _t31, _t2, otherDX * this.rX + otherDY * this.rY + (otherDZ * this.rZ + otherDW * this.rW) + (otherRX * this.dX + otherRY * this.dY + (otherRZ * this.dZ + otherRW * this.dW)), t, otherRX, _t37, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW);
    }

    /**
     * Multiply this dual quaternion by {@code other}.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this dual quaternion and {@code R} is the
     * other operand. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the right operand
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat mul(DoubleDualQuat other) {
        return mul(other.rX, other.rY, other.rZ, other.rW, other.dX, other.dY, other.dZ, other.dW);
    }

    /** Private tail of {@code mul}; reached only through it. */
    private DoubleDualQuat mul_s63cfeaa0_tail_fma(double otherRX, double otherRW, double otherRY, double otherRZ, double otherDX, double otherDW, double otherDY, double otherDZ, double _sfx0, double _sfx1, double _sfx2, double _sfx3, double _sfx4) {
        double _sfx5 = java.lang.Math.fma(otherRX, this.dZ, otherRW * this.dY) + java.lang.Math.fma(otherRY, this.dW, -otherRZ * this.dX) + (java.lang.Math.fma(otherDX, this.rZ, otherDW * this.rY) + java.lang.Math.fma(otherDY, this.rW, otherDZ * -this.rX));
        double _sfx6 = java.lang.Math.fma(otherRY, this.dX, otherRZ * this.dW) + java.lang.Math.fma(otherRW, this.dZ, -otherRX * this.dY) + (java.lang.Math.fma(otherDY, this.rX, otherDZ * this.rW) + java.lang.Math.fma(otherDW, this.rZ, otherDX * -this.rY));
        double _sfx7 = java.lang.Math.fma(otherRW, this.dW, -otherRX * this.dX) + java.lang.Math.fma(-otherRZ, this.dZ, -otherRY * this.dY) + (java.lang.Math.fma(otherDW, this.rW, otherDX * -this.rX) + java.lang.Math.fma(otherDZ, -this.rZ, otherDY * -this.rY));
        return new DoubleDualQuat(_sfx0, _sfx1, _sfx2, _sfx3, _sfx4, _sfx5, _sfx6, _sfx7);
    }

    /** Private tail of {@code mul}; reached only through it. */
    private DoubleDualQuat mul_s63cfeaa0_tail_mulAdd(double otherRX, double otherRW, double otherRY, double otherRZ, double otherDX, double otherDW, double otherDY, double otherDZ, double _sfx0, double _sfx1, double _sfx2, double _sfx3, double _sfx4) {
        double _sfx5 = otherRX * this.dZ + otherRW * this.dY + (otherRY * this.dW - otherRZ * this.dX) + (otherDX * this.rZ + otherDW * this.rY + (otherDY * this.rW - otherDZ * this.rX));
        double _sfx6 = otherRY * this.dX + otherRZ * this.dW + (otherRW * this.dZ - otherRX * this.dY) + (otherDY * this.rX + otherDZ * this.rW + (otherDW * this.rZ - otherDX * this.rY));
        double _sfx7 = otherRW * this.dW - otherRX * this.dX + (-otherRZ * this.dZ - otherRY * this.dY) + (otherDW * this.rW - otherDX * this.rX + (otherDZ * -this.rZ - otherDY * this.rY));
        return new DoubleDualQuat(_sfx0, _sfx1, _sfx2, _sfx3, _sfx4, _sfx5, _sfx6, _sfx7);
    }

    /**
     * Multiply this dual quaternion by ({@code otherRX}, {@code otherRY}, {@code otherRZ},
     * {@code otherRW}, {@code otherDX}, {@code otherDY}, {@code otherDZ}, {@code otherDW}).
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
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat mul(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW) {
        if (!org.joml2.internal.FmaSwitch.ON) return mul_mulAdd(otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW);
        double _sfx0 = java.lang.Math.fma(otherRX, this.rW, otherRW * this.rX) + java.lang.Math.fma(otherRZ, this.rY, -otherRY * this.rZ);
        double _sfx1 = java.lang.Math.fma(otherRX, this.rZ, otherRW * this.rY) + java.lang.Math.fma(otherRY, this.rW, otherRZ * -this.rX);
        double _sfx2 = java.lang.Math.fma(otherRY, this.rX, otherRZ * this.rW) + java.lang.Math.fma(otherRW, this.rZ, -otherRX * this.rY);
        double _sfx3 = java.lang.Math.fma(otherRW, this.rW, otherRX * -this.rX) - java.lang.Math.fma(otherRY, this.rY, otherRZ * this.rZ);
        double _sfx4 = java.lang.Math.fma(otherRX, this.dW, otherRW * this.dX) + java.lang.Math.fma(otherRZ, this.dY, -otherRY * this.dZ) + (java.lang.Math.fma(otherDX, this.rW, otherDW * this.rX) + java.lang.Math.fma(otherDZ, this.rY, otherDY * -this.rZ));
        return mul_s63cfeaa0_tail_fma(otherRX, otherRW, otherRY, otherRZ, otherDX, otherDW, otherDY, otherDZ, _sfx0, _sfx1, _sfx2, _sfx3, _sfx4);
    }

    /** {@code mul} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat mul_mulAdd(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW) {
        double _sfx0 = otherRX * this.rW + otherRW * this.rX + (otherRZ * this.rY - otherRY * this.rZ);
        double _sfx1 = otherRX * this.rZ + otherRW * this.rY + (otherRY * this.rW - otherRZ * this.rX);
        double _sfx2 = otherRY * this.rX + otherRZ * this.rW + (otherRW * this.rZ - otherRX * this.rY);
        double _sfx3 = otherRW * this.rW - otherRX * this.rX - (otherRY * this.rY + otherRZ * this.rZ);
        double _sfx4 = otherRX * this.dW + otherRW * this.dX + (otherRZ * this.dY - otherRY * this.dZ) + (otherDX * this.rW + otherDW * this.rX + (otherDZ * this.rY - otherDY * this.rZ));
        return mul_s63cfeaa0_tail_mulAdd(otherRX, otherRW, otherRY, otherRZ, otherDX, otherDW, otherDY, otherDZ, _sfx0, _sfx1, _sfx2, _sfx3, _sfx4);
    }

    /**
     * Multiply this dual quaternion on the left by {@code other}.
     * <p>
     * The result is {@code R * Q}, where {@code Q} is this dual quaternion and {@code R} is the
     * other operand. In {@code R * Q * v}, {@code R} acts last.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the left operand
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat preMul(DoubleDualQuat other) {
        return preMul(other.rX, other.rY, other.rZ, other.rW, other.dX, other.dY, other.dZ, other.dW);
    }

    /** Private tail of {@code preMul}; reached only through it. */
    private DoubleDualQuat preMul_s63cfeaa0_tail_fma(double otherRY, double otherRZ, double otherRW, double otherRX, double otherDY, double otherDZ, double otherDW, double otherDX, double _sfx0, double _sfx1, double _sfx2, double _sfx3, double _sfx4) {
        double _sfx5 = java.lang.Math.fma(otherRY, this.dW, otherRZ * this.dX) + java.lang.Math.fma(otherRW, this.dY, -otherRX * this.dZ) + (java.lang.Math.fma(otherDY, this.rW, otherDZ * this.rX) + java.lang.Math.fma(otherDW, this.rY, otherDX * -this.rZ));
        double _sfx6 = java.lang.Math.fma(otherRX, this.dY, otherRW * this.dZ) + java.lang.Math.fma(otherRZ, this.dW, -otherRY * this.dX) + (java.lang.Math.fma(otherDX, this.rY, otherDW * this.rZ) + java.lang.Math.fma(otherDZ, this.rW, otherDY * -this.rX));
        double _sfx7 = java.lang.Math.fma(otherRW, this.dW, -otherRX * this.dX) + java.lang.Math.fma(-otherRZ, this.dZ, -otherRY * this.dY) + (java.lang.Math.fma(otherDW, this.rW, otherDX * -this.rX) + java.lang.Math.fma(otherDZ, -this.rZ, otherDY * -this.rY));
        return new DoubleDualQuat(_sfx0, _sfx1, _sfx2, _sfx3, _sfx4, _sfx5, _sfx6, _sfx7);
    }

    /** Private tail of {@code preMul}; reached only through it. */
    private DoubleDualQuat preMul_s63cfeaa0_tail_mulAdd(double otherRY, double otherRZ, double otherRW, double otherRX, double otherDY, double otherDZ, double otherDW, double otherDX, double _sfx0, double _sfx1, double _sfx2, double _sfx3, double _sfx4) {
        double _sfx5 = otherRY * this.dW + otherRZ * this.dX + (otherRW * this.dY - otherRX * this.dZ) + (otherDY * this.rW + otherDZ * this.rX + (otherDW * this.rY - otherDX * this.rZ));
        double _sfx6 = otherRX * this.dY + otherRW * this.dZ + (otherRZ * this.dW - otherRY * this.dX) + (otherDX * this.rY + otherDW * this.rZ + (otherDZ * this.rW - otherDY * this.rX));
        double _sfx7 = otherRW * this.dW - otherRX * this.dX + (-otherRZ * this.dZ - otherRY * this.dY) + (otherDW * this.rW - otherDX * this.rX + (otherDZ * -this.rZ - otherDY * this.rY));
        return new DoubleDualQuat(_sfx0, _sfx1, _sfx2, _sfx3, _sfx4, _sfx5, _sfx6, _sfx7);
    }

    /**
     * Multiply this dual quaternion on the left by ({@code otherRX}, {@code otherRY},
     * {@code otherRZ}, {@code otherRW}, {@code otherDX}, {@code otherDY}, {@code otherDZ},
     * {@code otherDW}).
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
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat preMul(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW) {
        if (!org.joml2.internal.FmaSwitch.ON) return preMul_mulAdd(otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW);
        double _sfx0 = java.lang.Math.fma(otherRX, this.rW, otherRW * this.rX) + java.lang.Math.fma(otherRY, this.rZ, -otherRZ * this.rY);
        double _sfx1 = java.lang.Math.fma(otherRY, this.rW, otherRZ * this.rX) + java.lang.Math.fma(otherRW, this.rY, -otherRX * this.rZ);
        double _sfx2 = java.lang.Math.fma(otherRX, this.rY, otherRW * this.rZ) + java.lang.Math.fma(otherRZ, this.rW, -otherRY * this.rX);
        double _sfx3 = java.lang.Math.fma(otherRW, this.rW, -otherRX * this.rX) - java.lang.Math.fma(otherRY, this.rY, otherRZ * this.rZ);
        double _sfx4 = java.lang.Math.fma(otherRX, this.dW, otherRW * this.dX) + java.lang.Math.fma(otherRY, this.dZ, -otherRZ * this.dY) + (java.lang.Math.fma(otherDX, this.rW, otherDW * this.rX) + java.lang.Math.fma(otherDY, this.rZ, otherDZ * -this.rY));
        return preMul_s63cfeaa0_tail_fma(otherRY, otherRZ, otherRW, otherRX, otherDY, otherDZ, otherDW, otherDX, _sfx0, _sfx1, _sfx2, _sfx3, _sfx4);
    }

    /** {@code preMul} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat preMul_mulAdd(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW) {
        double _sfx0 = otherRX * this.rW + otherRW * this.rX + (otherRY * this.rZ - otherRZ * this.rY);
        double _sfx1 = otherRY * this.rW + otherRZ * this.rX + (otherRW * this.rY - otherRX * this.rZ);
        double _sfx2 = otherRX * this.rY + otherRW * this.rZ + (otherRZ * this.rW - otherRY * this.rX);
        double _sfx3 = otherRW * this.rW - otherRX * this.rX - (otherRY * this.rY + otherRZ * this.rZ);
        double _sfx4 = otherRX * this.dW + otherRW * this.dX + (otherRY * this.dZ - otherRZ * this.dY) + (otherDX * this.rW + otherDW * this.rX + (otherDY * this.rZ - otherDZ * this.rY));
        return preMul_s63cfeaa0_tail_mulAdd(otherRY, otherRZ, otherRW, otherRX, otherDY, otherDZ, otherDW, otherDX, _sfx0, _sfx1, _sfx2, _sfx3, _sfx4);
    }

    /**
     * Add {@code other} scaled by {@code weight} to this dual quaternion.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the dual quaternion to scale and add
     * @param weight the factor to scale {@code other} by before adding
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat addScaled(DoubleDualQuat other, double weight) {
        double otherRX = other.rX;
        double otherRY = other.rY;
        double otherRZ = other.rZ;
        double otherRW = other.rW;
        double otherDX = other.dX;
        double otherDY = other.dY;
        double otherDZ = other.dZ;
        double otherDW = other.dW;
        if (org.joml2.internal.FmaSwitch.ON) {
            return new DoubleDualQuat(java.lang.Math.fma(weight, otherRX, this.rX), java.lang.Math.fma(weight, otherRY, this.rY), java.lang.Math.fma(weight, otherRZ, this.rZ), java.lang.Math.fma(weight, otherRW, this.rW), java.lang.Math.fma(weight, otherDX, this.dX), java.lang.Math.fma(weight, otherDY, this.dY), java.lang.Math.fma(weight, otherDZ, this.dZ), java.lang.Math.fma(weight, otherDW, this.dW));
        } else {
            return new DoubleDualQuat(weight * otherRX + this.rX, weight * otherRY + this.rY, weight * otherRZ + this.rZ, weight * otherRW + this.rW, weight * otherDX + this.dX, weight * otherDY + this.dY, weight * otherDZ + this.dZ, weight * otherDW + this.dW);
        }
    }

    /**
     * Add ({@code otherRX}, {@code otherRY}, {@code otherRZ}, {@code otherRW}, {@code otherDX},
     * {@code otherDY}, {@code otherDZ}, {@code otherDW}) scaled by {@code weight} to this dual
     * quaternion.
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
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat addScaled(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW, double weight) {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new DoubleDualQuat(java.lang.Math.fma(weight, otherRX, this.rX), java.lang.Math.fma(weight, otherRY, this.rY), java.lang.Math.fma(weight, otherRZ, this.rZ), java.lang.Math.fma(weight, otherRW, this.rW), java.lang.Math.fma(weight, otherDX, this.dX), java.lang.Math.fma(weight, otherDY, this.dY), java.lang.Math.fma(weight, otherDZ, this.dZ), java.lang.Math.fma(weight, otherDW, this.dW));
        } else {
            return new DoubleDualQuat(weight * otherRX + this.rX, weight * otherRY + this.rY, weight * otherRZ + this.rZ, weight * otherRW + this.rW, weight * otherDX + this.dX, weight * otherDY + this.dY, weight * otherDZ + this.dZ, weight * otherDW + this.dW);
        }
    }

    /**
     * Conjugate both parts of this dual quaternion (the inverse for a unit dual quaternion).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat conjugate() {
        return new DoubleDualQuat(-this.rX, -this.rY, -this.rZ, this.rW, -this.dX, -this.dY, -this.dZ, this.dW);
    }

    /**
     * Find the rigid transformation {@code D} that satisfies {@code this * D = other}
     * ({@code D = this^-1 * other}).
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param other the target dual quaternion, reached by composing this dual quaternion with the
     *        result
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat difference(DoubleDualQuat other) {
        return difference(other.rX, other.rY, other.rZ, other.rW, other.dX, other.dY, other.dZ, other.dW);
    }

    /** Private tail of {@code difference}; reached only through it. */
    private DoubleDualQuat difference_s63cfeaa0_tail_fma(double otherRY, double otherRZ, double _t0, double otherRW, double otherDY, double otherDZ, double otherDX, double otherDW, double otherRX, double _sfx0, double _sfx1, double _sfx2, double _sfx3, double _sfx4) {
        double _sfx5 = java.lang.Math.fma(otherRY, this.dW, otherRZ * this.dX) + java.lang.Math.fma(_t0, this.dZ, -otherRW * this.dY) + (java.lang.Math.fma(otherDY, this.rW, otherDZ * this.rX) + java.lang.Math.fma(otherDX, -this.rZ, otherDW * -this.rY));
        double _sfx6 = java.lang.Math.fma(otherRX, this.dY, -otherRW * this.dZ) + java.lang.Math.fma(otherRZ, this.dW, -(otherRY * this.dX)) + (java.lang.Math.fma(otherDX, this.rY, otherDW * -this.rZ) + java.lang.Math.fma(otherDZ, this.rW, otherDY * -this.rX));
        double _sfx7 = java.lang.Math.fma(otherRX, this.dX, otherRW * this.dW) + java.lang.Math.fma(otherRY, this.dY, otherRZ * this.dZ) + (java.lang.Math.fma(otherDX, this.rX, otherDW * this.rW) + java.lang.Math.fma(otherDY, this.rY, otherDZ * this.rZ));
        return new DoubleDualQuat(_sfx0, _sfx1, _sfx2, _sfx3, _sfx4, _sfx5, _sfx6, _sfx7);
    }

    /** Private tail of {@code difference}; reached only through it. */
    private DoubleDualQuat difference_s63cfeaa0_tail_mulAdd(double otherRY, double otherRZ, double _t0, double otherRW, double otherDY, double otherDZ, double otherDX, double otherDW, double otherRX, double _sfx0, double _sfx1, double _sfx2, double _sfx3, double _sfx4) {
        double _sfx5 = otherRY * this.dW + otherRZ * this.dX + (_t0 * this.dZ - otherRW * this.dY) + (otherDY * this.rW + otherDZ * this.rX + (otherDX * -this.rZ - otherDW * this.rY));
        double _sfx6 = otherRX * this.dY - otherRW * this.dZ + (otherRZ * this.dW - otherRY * this.dX) + (otherDX * this.rY - otherDW * this.rZ + (otherDZ * this.rW - otherDY * this.rX));
        double _sfx7 = otherRX * this.dX + otherRW * this.dW + (otherRY * this.dY + otherRZ * this.dZ) + (otherDX * this.rX + otherDW * this.rW + (otherDY * this.rY + otherDZ * this.rZ));
        return new DoubleDualQuat(_sfx0, _sfx1, _sfx2, _sfx3, _sfx4, _sfx5, _sfx6, _sfx7);
    }

    /**
     * Find the rigid transformation {@code D} that satisfies
     * {@code this * D = (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}
     * ({@code D = this^-1 * (otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW)}).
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
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat difference(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW) {
        if (!org.joml2.internal.FmaSwitch.ON) return difference_mulAdd(otherRX, otherRY, otherRZ, otherRW, otherDX, otherDY, otherDZ, otherDW);
        double _t0 = -otherRX;
        double _sfx0 = java.lang.Math.fma(otherRX, this.rW, -otherRW * this.rX) + java.lang.Math.fma(otherRY, this.rZ, otherRZ * -this.rY);
        double _sfx1 = java.lang.Math.fma(otherRY, this.rW, otherRZ * this.rX) + java.lang.Math.fma(_t0, this.rZ, -otherRW * this.rY);
        double _sfx2 = java.lang.Math.fma(otherRX, this.rY, -otherRW * this.rZ) + java.lang.Math.fma(otherRZ, this.rW, otherRY * -this.rX);
        double _sfx3 = java.lang.Math.fma(otherRX, this.rX, otherRW * this.rW) - java.lang.Math.fma(otherRZ, -this.rZ, otherRY * -this.rY);
        double _sfx4 = java.lang.Math.fma(otherRX, this.dW, -otherRW * this.dX) + java.lang.Math.fma(otherRY, this.dZ, -(otherRZ * this.dY)) + (java.lang.Math.fma(otherDX, this.rW, otherDW * -this.rX) + java.lang.Math.fma(otherDY, this.rZ, otherDZ * -this.rY));
        return difference_s63cfeaa0_tail_fma(otherRY, otherRZ, _t0, otherRW, otherDY, otherDZ, otherDX, otherDW, otherRX, _sfx0, _sfx1, _sfx2, _sfx3, _sfx4);
    }

    /** {@code difference} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat difference_mulAdd(double otherRX, double otherRY, double otherRZ, double otherRW, double otherDX, double otherDY, double otherDZ, double otherDW) {
        double _t0 = -otherRX;
        double _sfx0 = otherRX * this.rW - otherRW * this.rX + (otherRY * this.rZ - otherRZ * this.rY);
        double _sfx1 = otherRY * this.rW + otherRZ * this.rX + (_t0 * this.rZ - otherRW * this.rY);
        double _sfx2 = otherRX * this.rY - otherRW * this.rZ + (otherRZ * this.rW - otherRY * this.rX);
        double _sfx3 = otherRX * this.rX + otherRW * this.rW - (otherRZ * -this.rZ - otherRY * this.rY);
        double _sfx4 = otherRX * this.dW - otherRW * this.dX + (otherRY * this.dZ - otherRZ * this.dY) + (otherDX * this.rW - otherDW * this.rX + (otherDY * this.rZ - otherDZ * this.rY));
        return difference_s63cfeaa0_tail_mulAdd(otherRY, otherRZ, _t0, otherRW, otherDY, otherDZ, otherDX, otherDW, otherRX, _sfx0, _sfx1, _sfx2, _sfx3, _sfx4);
    }

    /**
     * Compute the dot product of this dual quaternion and {@code other}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the other operand of the dot product
     * @return the dot product of this dual quaternion and {@code other}
     */
    public double dot(DoubleDualQuat other) {
        double otherRX = other.rX;
        double otherRY = other.rY;
        double otherRZ = other.rZ;
        double otherRW = other.rW;
        double otherDX = other.dX;
        double otherDY = other.dY;
        double otherDZ = other.dZ;
        double otherDW = other.dW;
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
     * Compute the dual-number conjugate of this dual quaternion.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat dualConjugate() {
        return new DoubleDualQuat(this.rX, this.rY, this.rZ, this.rW, -this.dX, -this.dY, -this.dZ, -this.dW);
    }

    /**
     * Compute the exponential of this dual quaternion.
     * <p>
     * Interpret the input as a screw motion generator like the one returned by {@code log}. Ignore
     * the scalar parts {@code rW} and {@code dW}, treating both as zero. The result is a unit dual
     * quaternion.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat exp() {
        if (!org.joml2.internal.FmaSwitch.ON) return exp_mulAdd();
        double _t4 = java.lang.Math.fma(this.rZ, this.dZ, java.lang.Math.fma(this.rX, this.dX, this.rY * this.dY));
        double _t5 = java.lang.Math.fma(this.rX, this.rX, java.lang.Math.fma(this.rY, this.rY, java.lang.Math.fma(this.rZ, this.rZ, 1.232595164407831E-32)));
        double _t6 = java.lang.Math.sqrt(_t5);
        double _t9 = Math.cosWithSin(_t6);
        double _t11 = Math.sinWithCos(_t6) / _t6;
        double _sp0 = _t4 * (_t9 - _t11) / _t5;
        return new DoubleDualQuat(this.rX * _t11, this.rY * _t11, this.rZ * _t11, _t9, java.lang.Math.fma(this.dX, _t11, this.rX * _sp0), java.lang.Math.fma(this.dY, _t11, this.rY * _sp0), java.lang.Math.fma(this.dZ, _t11, this.rZ * _sp0), -(_t4 * _t11));
    }

    /** {@code exp} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat exp_mulAdd() {
        double _t4 = this.rZ * this.dZ + (this.rX * this.dX + this.rY * this.dY);
        double _t5 = this.rX * this.rX + (this.rY * this.rY + (this.rZ * this.rZ + 1.232595164407831E-32));
        double _t6 = java.lang.Math.sqrt(_t5);
        double _t9 = Math.cosWithSin(_t6);
        double _t11 = Math.sinWithCos(_t6) / _t6;
        double _sp0 = _t4 * (_t9 - _t11) / _t5;
        return new DoubleDualQuat(this.rX * _t11, this.rY * _t11, this.rZ * _t11, _t9, this.dX * _t11 + this.rX * _sp0, this.dY * _t11 + this.rY * _sp0, this.dZ * _t11 + this.rZ * _sp0, -(_t4 * _t11));
    }

    /**
     * Get the dual part of this dual quaternion.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the resulting quaternion
     */
    public DoubleQuat getDual() {
        return new DoubleQuat(this.dX, this.dY, this.dZ, this.dW);
    }

    /**
     * Get the Euler angles in radians of this dual quaternion for rotations about the X, Y and Z
     * axes, in that order (intrinsic rotations, each about the axes the previous ones turned: the
     * matrix product {@code Rx * Ry * Rz}, so a vector is rotated about the fixed Z axis first,
     * then Y, then X).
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
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Double3 getEulerAnglesXYZ() {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesXYZ_mulAdd();
        double _t4 = this.rY * this.rZ;
        double _t5 = this.rY * this.rW;
        double _t6 = java.lang.Math.fma(-this.rX, this.rX, 0.5);
        double _t7 = java.lang.Math.fma(this.rX, this.rW, _t4);
        double _t8 = java.lang.Math.fma(this.rX, this.rW, -_t4);
        double _t9 = java.lang.Math.fma(-this.rY, this.rY, _t6);
        double _t10 = java.lang.Math.fma(-this.rZ, this.rZ, _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 1.9721522630525295E-31) {
            return new Double3(Math.atan2(_t7, _t10), Math.atan2(java.lang.Math.fma(this.rX, this.rZ, _t5), java.lang.Math.sqrt(_t12)), 0.0);
        } else {
            return new Double3(Math.atan2(_t8, _t9), Math.atan2(java.lang.Math.fma(this.rX, this.rZ, _t5), java.lang.Math.sqrt(_t12)), Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.rX, this.rY, this.rZ * this.rW), _t9, java.lang.Math.fma(this.rX, this.rZ, -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10)));
        }
    }

    /** {@code getEulerAnglesXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesXYZ_mulAdd() {
        double _t4 = this.rY * this.rZ;
        double _t5 = this.rY * this.rW;
        double _t6 = 0.5 - this.rX * this.rX;
        double _t7 = this.rX * this.rW + _t4;
        double _t8 = this.rX * this.rW - _t4;
        double _t9 = _t6 - this.rY * this.rY;
        double _t10 = _t6 - this.rZ * this.rZ;
        double _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 1.9721522630525295E-31) {
            return new Double3(Math.atan2(_t7, _t10), Math.atan2(this.rX * this.rZ + _t5, java.lang.Math.sqrt(_t12)), 0.0);
        } else {
            return new Double3(Math.atan2(_t8, _t9), Math.atan2(this.rX * this.rZ + _t5, java.lang.Math.sqrt(_t12)), Math.atan2((this.rX * this.rY + this.rZ * this.rW) * _t9 + (this.rX * this.rZ - _t5) * _t8, _t7 * _t8 + _t9 * _t10));
        }
    }

    /**
     * Get the Euler angles in radians of this dual quaternion for rotations about the X, Y and Z
     * axes, in that order (intrinsic rotations, each about the axes the previous ones turned: the
     * matrix product {@code Rx * Ry * Rz}, so a vector is rotated about the fixed Z axis first,
     * then Y, then X).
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
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Double3 getEulerAnglesXYZ(double epsilon) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesXYZ_mulAdd(epsilon);
        double _t4 = this.rY * this.rZ;
        double _t5 = this.rY * this.rW;
        double _t6 = java.lang.Math.fma(-this.rX, this.rX, 0.5);
        double _t7 = java.lang.Math.fma(this.rX, this.rW, _t4);
        double _t8 = java.lang.Math.fma(this.rX, this.rW, -_t4);
        double _t9 = java.lang.Math.fma(-this.rY, this.rY, _t6);
        double _t10 = java.lang.Math.fma(-this.rZ, this.rZ, _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 0.25 * epsilon) {
            return new Double3(Math.atan2(_t7, _t10), Math.atan2(java.lang.Math.fma(this.rX, this.rZ, _t5), java.lang.Math.sqrt(_t12)), 0.0);
        } else {
            return new Double3(Math.atan2(_t8, _t9), Math.atan2(java.lang.Math.fma(this.rX, this.rZ, _t5), java.lang.Math.sqrt(_t12)), Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.rX, this.rY, this.rZ * this.rW), _t9, java.lang.Math.fma(this.rX, this.rZ, -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10)));
        }
    }

    /** {@code getEulerAnglesXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesXYZ_mulAdd(double epsilon) {
        double _t4 = this.rY * this.rZ;
        double _t5 = this.rY * this.rW;
        double _t6 = 0.5 - this.rX * this.rX;
        double _t7 = this.rX * this.rW + _t4;
        double _t8 = this.rX * this.rW - _t4;
        double _t9 = _t6 - this.rY * this.rY;
        double _t10 = _t6 - this.rZ * this.rZ;
        double _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 0.25 * epsilon) {
            return new Double3(Math.atan2(_t7, _t10), Math.atan2(this.rX * this.rZ + _t5, java.lang.Math.sqrt(_t12)), 0.0);
        } else {
            return new Double3(Math.atan2(_t8, _t9), Math.atan2(this.rX * this.rZ + _t5, java.lang.Math.sqrt(_t12)), Math.atan2((this.rX * this.rY + this.rZ * this.rW) * _t9 + (this.rX * this.rZ - _t5) * _t8, _t7 * _t8 + _t9 * _t10));
        }
    }

    /**
     * Get the Euler angles in radians of this dual quaternion for rotations about the X, Z and Y
     * axes, in that order (intrinsic rotations, each about the axes the previous ones turned: the
     * matrix product {@code Rx * Rz * Ry}, so a vector is rotated about the fixed Y axis first,
     * then Z, then X).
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
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Double3 getEulerAnglesXZY() {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesXZY_mulAdd();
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
            return new Double3(Math.atan2(_t8, _t10), 0.0, Math.atan2(java.lang.Math.fma(_t1, this.rY, _t5), java.lang.Math.sqrt(_t12)));
        } else {
            return new Double3(Math.atan2(_t7, _t9), Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.rX, this.rY, _t5), _t7, _t9 * java.lang.Math.fma(-this.rX, this.rZ, this.rY * this.rW)), java.lang.Math.fma(_t7, _t8, _t10 * _t9)), Math.atan2(java.lang.Math.fma(_t1, this.rY, _t5), java.lang.Math.sqrt(_t12)));
        }
    }

    /** {@code getEulerAnglesXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesXZY_mulAdd() {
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
            return new Double3(Math.atan2(_t8, _t10), 0.0, Math.atan2(_t1 * this.rY + _t5, java.lang.Math.sqrt(_t12)));
        } else {
            return new Double3(Math.atan2(_t7, _t9), Math.atan2((this.rX * this.rY + _t5) * _t7 + _t9 * (this.rY * this.rW - this.rX * this.rZ), _t7 * _t8 + _t10 * _t9), Math.atan2(_t1 * this.rY + _t5, java.lang.Math.sqrt(_t12)));
        }
    }

    /**
     * Get the Euler angles in radians of this dual quaternion for rotations about the X, Z and Y
     * axes, in that order (intrinsic rotations, each about the axes the previous ones turned: the
     * matrix product {@code Rx * Rz * Ry}, so a vector is rotated about the fixed Y axis first,
     * then Z, then X).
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
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Double3 getEulerAnglesXZY(double epsilon) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesXZY_mulAdd(epsilon);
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
            return new Double3(Math.atan2(_t8, _t10), 0.0, Math.atan2(java.lang.Math.fma(_t1, this.rY, _t5), java.lang.Math.sqrt(_t12)));
        } else {
            return new Double3(Math.atan2(_t7, _t9), Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.rX, this.rY, _t5), _t7, _t9 * java.lang.Math.fma(-this.rX, this.rZ, this.rY * this.rW)), java.lang.Math.fma(_t7, _t8, _t10 * _t9)), Math.atan2(java.lang.Math.fma(_t1, this.rY, _t5), java.lang.Math.sqrt(_t12)));
        }
    }

    /** {@code getEulerAnglesXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesXZY_mulAdd(double epsilon) {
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
            return new Double3(Math.atan2(_t8, _t10), 0.0, Math.atan2(_t1 * this.rY + _t5, java.lang.Math.sqrt(_t12)));
        } else {
            return new Double3(Math.atan2(_t7, _t9), Math.atan2((this.rX * this.rY + _t5) * _t7 + _t9 * (this.rY * this.rW - this.rX * this.rZ), _t7 * _t8 + _t10 * _t9), Math.atan2(_t1 * this.rY + _t5, java.lang.Math.sqrt(_t12)));
        }
    }

    /**
     * Get the Euler angles in radians of this dual quaternion for rotations about the Y, X and Z
     * axes, in that order (intrinsic rotations, each about the axes the previous ones turned: the
     * matrix product {@code Ry * Rx * Rz}, so a vector is rotated about the fixed Z axis first,
     * then X, then Y).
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
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Double3 getEulerAnglesYXZ() {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesYXZ_mulAdd();
        double _t0 = -this.rX;
        double _t4 = this.rY * this.rZ;
        double _t5 = this.rY * this.rW;
        double _t6 = java.lang.Math.fma(-this.rY, this.rY, 0.5);
        double _t7 = java.lang.Math.fma(this.rX, this.rZ, _t5);
        double _t8 = java.lang.Math.fma(_t0, this.rZ, _t5);
        double _t9 = java.lang.Math.fma(_t0, this.rX, _t6);
        double _t10 = java.lang.Math.fma(-this.rZ, this.rZ, _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 1.9721522630525295E-31) {
            return new Double3(Math.atan2(java.lang.Math.fma(this.rX, this.rW, -_t4), java.lang.Math.sqrt(_t12)), Math.atan2(_t8, _t10), 0.0);
        } else {
            return new Double3(Math.atan2(java.lang.Math.fma(this.rX, this.rW, -_t4), java.lang.Math.sqrt(_t12)), Math.atan2(_t7, _t9), Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(this.rX, this.rW, _t4), _t9 * java.lang.Math.fma(-this.rX, this.rY, this.rZ * this.rW)), java.lang.Math.fma(_t7, _t8, _t9 * _t10)));
        }
    }

    /** {@code getEulerAnglesYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesYXZ_mulAdd() {
        double _t0 = -this.rX;
        double _t4 = this.rY * this.rZ;
        double _t5 = this.rY * this.rW;
        double _t6 = 0.5 - this.rY * this.rY;
        double _t7 = this.rX * this.rZ + _t5;
        double _t8 = _t0 * this.rZ + _t5;
        double _t9 = _t0 * this.rX + _t6;
        double _t10 = _t6 - this.rZ * this.rZ;
        double _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 1.9721522630525295E-31) {
            return new Double3(Math.atan2(this.rX * this.rW - _t4, java.lang.Math.sqrt(_t12)), Math.atan2(_t8, _t10), 0.0);
        } else {
            return new Double3(Math.atan2(this.rX * this.rW - _t4, java.lang.Math.sqrt(_t12)), Math.atan2(_t7, _t9), Math.atan2(_t7 * (this.rX * this.rW + _t4) + _t9 * (this.rZ * this.rW - this.rX * this.rY), _t7 * _t8 + _t9 * _t10));
        }
    }

    /**
     * Get the Euler angles in radians of this dual quaternion for rotations about the Y, X and Z
     * axes, in that order (intrinsic rotations, each about the axes the previous ones turned: the
     * matrix product {@code Ry * Rx * Rz}, so a vector is rotated about the fixed Z axis first,
     * then X, then Y).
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
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Double3 getEulerAnglesYXZ(double epsilon) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesYXZ_mulAdd(epsilon);
        double _t0 = -this.rX;
        double _t4 = this.rY * this.rZ;
        double _t5 = this.rY * this.rW;
        double _t6 = java.lang.Math.fma(-this.rY, this.rY, 0.5);
        double _t7 = java.lang.Math.fma(this.rX, this.rZ, _t5);
        double _t8 = java.lang.Math.fma(_t0, this.rZ, _t5);
        double _t9 = java.lang.Math.fma(_t0, this.rX, _t6);
        double _t10 = java.lang.Math.fma(-this.rZ, this.rZ, _t6);
        double _t12 = java.lang.Math.fma(_t7, _t7, _t9 * _t9);
        if (_t12 <= 0.25 * epsilon) {
            return new Double3(Math.atan2(java.lang.Math.fma(this.rX, this.rW, -_t4), java.lang.Math.sqrt(_t12)), Math.atan2(_t8, _t10), 0.0);
        } else {
            return new Double3(Math.atan2(java.lang.Math.fma(this.rX, this.rW, -_t4), java.lang.Math.sqrt(_t12)), Math.atan2(_t7, _t9), Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(this.rX, this.rW, _t4), _t9 * java.lang.Math.fma(-this.rX, this.rY, this.rZ * this.rW)), java.lang.Math.fma(_t7, _t8, _t9 * _t10)));
        }
    }

    /** {@code getEulerAnglesYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesYXZ_mulAdd(double epsilon) {
        double _t0 = -this.rX;
        double _t4 = this.rY * this.rZ;
        double _t5 = this.rY * this.rW;
        double _t6 = 0.5 - this.rY * this.rY;
        double _t7 = this.rX * this.rZ + _t5;
        double _t8 = _t0 * this.rZ + _t5;
        double _t9 = _t0 * this.rX + _t6;
        double _t10 = _t6 - this.rZ * this.rZ;
        double _t12 = _t7 * _t7 + _t9 * _t9;
        if (_t12 <= 0.25 * epsilon) {
            return new Double3(Math.atan2(this.rX * this.rW - _t4, java.lang.Math.sqrt(_t12)), Math.atan2(_t8, _t10), 0.0);
        } else {
            return new Double3(Math.atan2(this.rX * this.rW - _t4, java.lang.Math.sqrt(_t12)), Math.atan2(_t7, _t9), Math.atan2(_t7 * (this.rX * this.rW + _t4) + _t9 * (this.rZ * this.rW - this.rX * this.rY), _t7 * _t8 + _t9 * _t10));
        }
    }

    /**
     * Get the Euler angles in radians of this dual quaternion for rotations about the Y, Z and X
     * axes, in that order (intrinsic rotations, each about the axes the previous ones turned: the
     * matrix product {@code Ry * Rz * Rx}, so a vector is rotated about the fixed X axis first,
     * then Z, then Y).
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
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Double3 getEulerAnglesYZX() {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesYZX_mulAdd();
        double _t4 = this.rX * this.rZ;
        double _t5 = this.rZ * this.rW;
        double _t6 = java.lang.Math.fma(-this.rY, this.rY, 0.5);
        double _t7 = java.lang.Math.fma(this.rY, this.rW, _t4);
        double _t8 = java.lang.Math.fma(this.rY, this.rW, -_t4);
        double _t9 = java.lang.Math.fma(-this.rZ, this.rZ, _t6);
        double _t10 = java.lang.Math.fma(-this.rX, this.rX, _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 1.9721522630525295E-31) {
            return new Double3(0.0, Math.atan2(_t7, _t10), Math.atan2(java.lang.Math.fma(this.rX, this.rY, _t5), java.lang.Math.sqrt(_t12)));
        } else {
            return new Double3(Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.rX, this.rW, this.rY * this.rZ), _t9, java.lang.Math.fma(this.rX, this.rY, -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t10 * _t9)), Math.atan2(_t8, _t9), Math.atan2(java.lang.Math.fma(this.rX, this.rY, _t5), java.lang.Math.sqrt(_t12)));
        }
    }

    /** {@code getEulerAnglesYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesYZX_mulAdd() {
        double _t4 = this.rX * this.rZ;
        double _t5 = this.rZ * this.rW;
        double _t6 = 0.5 - this.rY * this.rY;
        double _t7 = this.rY * this.rW + _t4;
        double _t8 = this.rY * this.rW - _t4;
        double _t9 = _t6 - this.rZ * this.rZ;
        double _t10 = _t6 - this.rX * this.rX;
        double _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 1.9721522630525295E-31) {
            return new Double3(0.0, Math.atan2(_t7, _t10), Math.atan2(this.rX * this.rY + _t5, java.lang.Math.sqrt(_t12)));
        } else {
            return new Double3(Math.atan2((this.rX * this.rW + this.rY * this.rZ) * _t9 + (this.rX * this.rY - _t5) * _t8, _t7 * _t8 + _t10 * _t9), Math.atan2(_t8, _t9), Math.atan2(this.rX * this.rY + _t5, java.lang.Math.sqrt(_t12)));
        }
    }

    /**
     * Get the Euler angles in radians of this dual quaternion for rotations about the Y, Z and X
     * axes, in that order (intrinsic rotations, each about the axes the previous ones turned: the
     * matrix product {@code Ry * Rz * Rx}, so a vector is rotated about the fixed X axis first,
     * then Z, then Y).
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
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Double3 getEulerAnglesYZX(double epsilon) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesYZX_mulAdd(epsilon);
        double _t4 = this.rX * this.rZ;
        double _t5 = this.rZ * this.rW;
        double _t6 = java.lang.Math.fma(-this.rY, this.rY, 0.5);
        double _t7 = java.lang.Math.fma(this.rY, this.rW, _t4);
        double _t8 = java.lang.Math.fma(this.rY, this.rW, -_t4);
        double _t9 = java.lang.Math.fma(-this.rZ, this.rZ, _t6);
        double _t10 = java.lang.Math.fma(-this.rX, this.rX, _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 0.25 * epsilon) {
            return new Double3(0.0, Math.atan2(_t7, _t10), Math.atan2(java.lang.Math.fma(this.rX, this.rY, _t5), java.lang.Math.sqrt(_t12)));
        } else {
            return new Double3(Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.rX, this.rW, this.rY * this.rZ), _t9, java.lang.Math.fma(this.rX, this.rY, -_t5) * _t8), java.lang.Math.fma(_t7, _t8, _t10 * _t9)), Math.atan2(_t8, _t9), Math.atan2(java.lang.Math.fma(this.rX, this.rY, _t5), java.lang.Math.sqrt(_t12)));
        }
    }

    /** {@code getEulerAnglesYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesYZX_mulAdd(double epsilon) {
        double _t4 = this.rX * this.rZ;
        double _t5 = this.rZ * this.rW;
        double _t6 = 0.5 - this.rY * this.rY;
        double _t7 = this.rY * this.rW + _t4;
        double _t8 = this.rY * this.rW - _t4;
        double _t9 = _t6 - this.rZ * this.rZ;
        double _t10 = _t6 - this.rX * this.rX;
        double _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 0.25 * epsilon) {
            return new Double3(0.0, Math.atan2(_t7, _t10), Math.atan2(this.rX * this.rY + _t5, java.lang.Math.sqrt(_t12)));
        } else {
            return new Double3(Math.atan2((this.rX * this.rW + this.rY * this.rZ) * _t9 + (this.rX * this.rY - _t5) * _t8, _t7 * _t8 + _t10 * _t9), Math.atan2(_t8, _t9), Math.atan2(this.rX * this.rY + _t5, java.lang.Math.sqrt(_t12)));
        }
    }

    /**
     * Get the Euler angles in radians of this dual quaternion for rotations about the Z, X and Y
     * axes, in that order (intrinsic rotations, each about the axes the previous ones turned: the
     * matrix product {@code Rz * Rx * Ry}, so a vector is rotated about the fixed Y axis first,
     * then X, then Z).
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
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Double3 getEulerAnglesZXY() {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesZXY_mulAdd();
        double _t0 = -this.rX;
        double _t4 = this.rY * this.rZ;
        double _t5 = this.rX * this.rY;
        double _t6 = java.lang.Math.fma(-this.rZ, this.rZ, 0.5);
        double _t7 = java.lang.Math.fma(this.rZ, this.rW, _t5);
        double _t8 = java.lang.Math.fma(this.rZ, this.rW, -_t5);
        double _t9 = java.lang.Math.fma(_t0, this.rX, _t6);
        double _t10 = java.lang.Math.fma(-this.rY, this.rY, _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 1.9721522630525295E-31) {
            return new Double3(Math.atan2(java.lang.Math.fma(this.rX, this.rW, _t4), java.lang.Math.sqrt(_t12)), 0.0, Math.atan2(_t7, _t10));
        } else {
            return new Double3(Math.atan2(java.lang.Math.fma(this.rX, this.rW, _t4), java.lang.Math.sqrt(_t12)), Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.rX, this.rZ, this.rY * this.rW), _t9, java.lang.Math.fma(_t0, this.rW, _t4) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10)), Math.atan2(_t8, _t9));
        }
    }

    /** {@code getEulerAnglesZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesZXY_mulAdd() {
        double _t0 = -this.rX;
        double _t4 = this.rY * this.rZ;
        double _t5 = this.rX * this.rY;
        double _t6 = 0.5 - this.rZ * this.rZ;
        double _t7 = this.rZ * this.rW + _t5;
        double _t8 = this.rZ * this.rW - _t5;
        double _t9 = _t0 * this.rX + _t6;
        double _t10 = _t6 - this.rY * this.rY;
        double _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 1.9721522630525295E-31) {
            return new Double3(Math.atan2(this.rX * this.rW + _t4, java.lang.Math.sqrt(_t12)), 0.0, Math.atan2(_t7, _t10));
        } else {
            return new Double3(Math.atan2(this.rX * this.rW + _t4, java.lang.Math.sqrt(_t12)), Math.atan2((this.rX * this.rZ + this.rY * this.rW) * _t9 + (_t0 * this.rW + _t4) * _t8, _t7 * _t8 + _t9 * _t10), Math.atan2(_t8, _t9));
        }
    }

    /**
     * Get the Euler angles in radians of this dual quaternion for rotations about the Z, X and Y
     * axes, in that order (intrinsic rotations, each about the axes the previous ones turned: the
     * matrix product {@code Rz * Rx * Ry}, so a vector is rotated about the fixed Y axis first,
     * then X, then Z).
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
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Double3 getEulerAnglesZXY(double epsilon) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesZXY_mulAdd(epsilon);
        double _t0 = -this.rX;
        double _t4 = this.rY * this.rZ;
        double _t5 = this.rX * this.rY;
        double _t6 = java.lang.Math.fma(-this.rZ, this.rZ, 0.5);
        double _t7 = java.lang.Math.fma(this.rZ, this.rW, _t5);
        double _t8 = java.lang.Math.fma(this.rZ, this.rW, -_t5);
        double _t9 = java.lang.Math.fma(_t0, this.rX, _t6);
        double _t10 = java.lang.Math.fma(-this.rY, this.rY, _t6);
        double _t12 = java.lang.Math.fma(_t9, _t9, _t8 * _t8);
        if (_t12 <= 0.25 * epsilon) {
            return new Double3(Math.atan2(java.lang.Math.fma(this.rX, this.rW, _t4), java.lang.Math.sqrt(_t12)), 0.0, Math.atan2(_t7, _t10));
        } else {
            return new Double3(Math.atan2(java.lang.Math.fma(this.rX, this.rW, _t4), java.lang.Math.sqrt(_t12)), Math.atan2(java.lang.Math.fma(java.lang.Math.fma(this.rX, this.rZ, this.rY * this.rW), _t9, java.lang.Math.fma(_t0, this.rW, _t4) * _t8), java.lang.Math.fma(_t7, _t8, _t9 * _t10)), Math.atan2(_t8, _t9));
        }
    }

    /** {@code getEulerAnglesZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesZXY_mulAdd(double epsilon) {
        double _t0 = -this.rX;
        double _t4 = this.rY * this.rZ;
        double _t5 = this.rX * this.rY;
        double _t6 = 0.5 - this.rZ * this.rZ;
        double _t7 = this.rZ * this.rW + _t5;
        double _t8 = this.rZ * this.rW - _t5;
        double _t9 = _t0 * this.rX + _t6;
        double _t10 = _t6 - this.rY * this.rY;
        double _t12 = _t9 * _t9 + _t8 * _t8;
        if (_t12 <= 0.25 * epsilon) {
            return new Double3(Math.atan2(this.rX * this.rW + _t4, java.lang.Math.sqrt(_t12)), 0.0, Math.atan2(_t7, _t10));
        } else {
            return new Double3(Math.atan2(this.rX * this.rW + _t4, java.lang.Math.sqrt(_t12)), Math.atan2((this.rX * this.rZ + this.rY * this.rW) * _t9 + (_t0 * this.rW + _t4) * _t8, _t7 * _t8 + _t9 * _t10), Math.atan2(_t8, _t9));
        }
    }

    /**
     * Get the Euler angles in radians of this dual quaternion for rotations about the Z, Y and X
     * axes, in that order (intrinsic rotations, each about the axes the previous ones turned: the
     * matrix product {@code Rz * Ry * Rx}, so a vector is rotated about the fixed X axis first,
     * then Y, then Z).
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
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Double3 getEulerAnglesZYX() {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesZYX_mulAdd();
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
            return new Double3(0.0, Math.atan2(java.lang.Math.fma(_t3, this.rZ, _t5), java.lang.Math.sqrt(_t12)), Math.atan2(_t8, _t10));
        } else {
            return new Double3(Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(this.rX, this.rZ, _t5), _t9 * java.lang.Math.fma(-this.rY, this.rZ, this.rX * this.rW)), java.lang.Math.fma(_t7, _t8, _t10 * _t9)), Math.atan2(java.lang.Math.fma(_t3, this.rZ, _t5), java.lang.Math.sqrt(_t12)), Math.atan2(_t7, _t9));
        }
    }

    /** {@code getEulerAnglesZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesZYX_mulAdd() {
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
            return new Double3(0.0, Math.atan2(_t3 * this.rZ + _t5, java.lang.Math.sqrt(_t12)), Math.atan2(_t8, _t10));
        } else {
            return new Double3(Math.atan2(_t7 * (this.rX * this.rZ + _t5) + _t9 * (this.rX * this.rW - this.rY * this.rZ), _t7 * _t8 + _t10 * _t9), Math.atan2(_t3 * this.rZ + _t5, java.lang.Math.sqrt(_t12)), Math.atan2(_t7, _t9));
        }
    }

    /**
     * Get the Euler angles in radians of this dual quaternion for rotations about the Z, Y and X
     * axes, in that order (intrinsic rotations, each about the axes the previous ones turned: the
     * matrix product {@code Rz * Ry * Rx}, so a vector is rotated about the fixed X axis first,
     * then Y, then Z).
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
     * @return the Euler angles in radians: about X in {@code x}, about Y in {@code y}, about Z in
     *        {@code z}
     */
    public Double3 getEulerAnglesZYX(double epsilon) {
        if (!org.joml2.internal.FmaSwitch.ON) return getEulerAnglesZYX_mulAdd(epsilon);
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
            return new Double3(0.0, Math.atan2(java.lang.Math.fma(_t3, this.rZ, _t5), java.lang.Math.sqrt(_t12)), Math.atan2(_t8, _t10));
        } else {
            return new Double3(Math.atan2(java.lang.Math.fma(_t7, java.lang.Math.fma(this.rX, this.rZ, _t5), _t9 * java.lang.Math.fma(-this.rY, this.rZ, this.rX * this.rW)), java.lang.Math.fma(_t7, _t8, _t10 * _t9)), Math.atan2(java.lang.Math.fma(_t3, this.rZ, _t5), java.lang.Math.sqrt(_t12)), Math.atan2(_t7, _t9));
        }
    }

    /** {@code getEulerAnglesZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 getEulerAnglesZYX_mulAdd(double epsilon) {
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
            return new Double3(0.0, Math.atan2(_t3 * this.rZ + _t5, java.lang.Math.sqrt(_t12)), Math.atan2(_t8, _t10));
        } else {
            return new Double3(Math.atan2(_t7 * (this.rX * this.rZ + _t5) + _t9 * (this.rX * this.rW - this.rY * this.rZ), _t7 * _t8 + _t10 * _t9), Math.atan2(_t3 * this.rZ + _t5, java.lang.Math.sqrt(_t12)), Math.atan2(_t7, _t9));
        }
    }

    /**
     * Get the rotation of this dual quaternion, i.e. its raw real part (a unit quaternion only when
     * this dual quaternion has unit length).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the resulting quaternion
     */
    public DoubleQuat getRotation() {
        return new DoubleQuat(this.rX, this.rY, this.rZ, this.rW);
    }

    /**
     * Get the translation of this dual quaternion, i.e. {@code 2 * dual * conj(real)} (the actual
     * translation only when this dual quaternion has unit length).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the resulting vector
     */
    public Double3 getTranslation() {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new Double3(2.0 * (java.lang.Math.fma(this.rY, this.dZ, -(this.rZ * this.dY)) + java.lang.Math.fma(this.rW, this.dX, this.rX * -this.dW)), 2.0 * (java.lang.Math.fma(this.rZ, this.dX, -(this.rX * this.dZ)) + java.lang.Math.fma(this.rW, this.dY, this.rY * -this.dW)), 2.0 * (java.lang.Math.fma(this.rX, this.dY, -(this.rY * this.dX)) + java.lang.Math.fma(this.rW, this.dZ, this.rZ * -this.dW)));
        } else {
            return new Double3(2.0 * (this.rY * this.dZ - this.rZ * this.dY + (this.rW * this.dX - this.rX * this.dW)), 2.0 * (this.rZ * this.dX - this.rX * this.dZ + (this.rW * this.dY - this.rY * this.dW)), 2.0 * (this.rX * this.dY - this.rY * this.dX + (this.rW * this.dZ - this.rZ * this.dW)));
        }
    }

    /**
     * Compute the inverse of this dual quaternion (its conjugate, for a unit dual quaternion).
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat inverseUnit() {
        return new DoubleDualQuat(-this.rX, -this.rY, -this.rZ, this.rW, -this.dX, -this.dY, -this.dZ, this.dW);
    }

    /**
     * Invert this dual quaternion.
     * <p>
     * Valid input: the real part of this dual quaternion must be non-zero.
     *
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat invert() {
        if (!org.joml2.internal.FmaSwitch.ON) return invert_mulAdd();
        double _t8_inv = 1.0 / (java.lang.Math.fma(this.rX, this.rX, this.rY * this.rY) + java.lang.Math.fma(this.rZ, this.rZ, this.rW * this.rW));
        double _sp0 = 2.0 * (java.lang.Math.fma(this.rX, this.dX, this.rY * this.dY) + java.lang.Math.fma(this.rZ, this.dZ, this.rW * this.dW)) * _t8_inv * _t8_inv;
        return new DoubleDualQuat(this.rX * -_t8_inv, this.rY * -_t8_inv, this.rZ * -_t8_inv, this.rW * _t8_inv, java.lang.Math.fma(this.rX, _sp0, this.dX * -_t8_inv), java.lang.Math.fma(this.rY, _sp0, this.dY * -_t8_inv), java.lang.Math.fma(this.rZ, _sp0, this.dZ * -_t8_inv), java.lang.Math.fma(this.dW, _t8_inv, -(this.rW * _sp0)));
    }

    /** {@code invert} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat invert_mulAdd() {
        double _t8_inv = 1.0 / (this.rX * this.rX + this.rY * this.rY + (this.rZ * this.rZ + this.rW * this.rW));
        double _sp0 = 2.0 * (this.rX * this.dX + this.rY * this.dY + (this.rZ * this.dZ + this.rW * this.dW)) * _t8_inv * _t8_inv;
        return new DoubleDualQuat(this.rX * -_t8_inv, this.rY * -_t8_inv, this.rZ * -_t8_inv, this.rW * _t8_inv, this.rX * _sp0 - this.dX * _t8_inv, this.rY * _sp0 - this.dY * _t8_inv, this.rZ * _sp0 - this.dZ * _t8_inv, this.dW * _t8_inv - this.rW * _sp0);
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
     * Compute the natural logarithm of this dual quaternion.
     * <p>
     * The input must be a unit dual quaternion. The result is a pure dual quaternion with both
     * scalar parts zero, ready to pass to {@code exp}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat log() {
        if (!org.joml2.internal.FmaSwitch.ON) return log_mulAdd();
        double _t0 = java.lang.Math.abs(this.rW);
        double _t3 = java.lang.Math.fma(this.rX, this.rX, java.lang.Math.fma(this.rY, this.rY, java.lang.Math.fma(this.rZ, this.rZ, 1.232595164407831E-32)));
        double _t7 = Math.atan2(java.lang.Math.sqrt(_t3), _t0) / java.lang.Math.sqrt(_t3);
        double _sp0 = this.dW * java.lang.Math.fma(_t7, _t0, -1.0) / _t3;
        double _t10 = this.rW < 0.0 ? -_t7 : _t7;
        return new DoubleDualQuat(this.rX * _t10, this.rY * _t10, this.rZ * _t10, 0.0, java.lang.Math.fma(this.dX, _t10, this.rX * _sp0), java.lang.Math.fma(this.dY, _t10, this.rY * _sp0), java.lang.Math.fma(this.dZ, _t10, this.rZ * _sp0), 0.0);
    }

    /** {@code log} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat log_mulAdd() {
        double _t0 = java.lang.Math.abs(this.rW);
        double _t3 = this.rX * this.rX + (this.rY * this.rY + (this.rZ * this.rZ + 1.232595164407831E-32));
        double _t7 = Math.atan2(java.lang.Math.sqrt(_t3), _t0) / java.lang.Math.sqrt(_t3);
        double _sp0 = this.dW * (_t7 * _t0 - 1.0) / _t3;
        double _t10 = this.rW < 0.0 ? -_t7 : _t7;
        return new DoubleDualQuat(this.rX * _t10, this.rY * _t10, this.rZ * _t10, 0.0, this.dX * _t10 + this.rX * _sp0, this.dY * _t10 + this.rY * _sp0, this.dZ * _t10 + this.rZ * _sp0, 0.0);
    }

    /** Private tail of {@code makeFromMatrix}; reached only through it. */
    private static DoubleDualQuat makeFromMatrix_sa000ec_tail_fma(double _t16, double _sp0, double _t6, Double4x4 m, double _t7, double _t18, double _sp1, double _t8, double _sp2, double _t9, double _t10, double _sp3, double _t19, double _t11, double _t12, double _t20, double _t17, double _t2, double _t3, double _t4) {
        double _t65, _t66, _t67;
        if (_t16 > 0.0) {
            _t65 = _sp0 * _t6;
            _t66 = _sp0 * _t10;
            _t67 = _sp0 * _t12;
        } else {
            if (m.m00() > _t7) {
                _t65 = 0.5 * java.lang.Math.sqrt(_t18);
                _t66 = _sp3 * _t8;
                _t67 = _sp3 * _t9;
            } else {
                if (m.m11() > m.m22()) {
                    _t65 = _sp1 * _t8;
                    _t66 = 0.5 * java.lang.Math.sqrt(_t19);
                    _t67 = _sp1 * _t11;
                } else {
                    _t65 = _sp2 * _t9;
                    _t66 = _sp2 * _t11;
                    _t67 = 0.5 * java.lang.Math.sqrt(_t20);
                }
            }
        }
        return makeFromMatrix_sa000ec_tail2_fma(_t16, _t17, m, _t7, _sp3, _t6, _sp1, _t10, _sp2, _t12, _t65, _t66, _t67, _t2, _t3, _t4);
    }

    /** Private tail of {@code makeFromMatrix}; reached only through it. */
    private static DoubleDualQuat makeFromMatrix_sa000ec_tail_mulAdd(double _t16, double _sp0, double _t6, Double4x4 m, double _t7, double _t18, double _sp1, double _t8, double _sp2, double _t9, double _t10, double _sp3, double _t19, double _t11, double _t12, double _t20, double _t17, double _t2, double _t3, double _t4) {
        double _t65, _t66, _t67;
        if (_t16 > 0.0) {
            _t65 = _sp0 * _t6;
            _t66 = _sp0 * _t10;
            _t67 = _sp0 * _t12;
        } else {
            if (m.m00() > _t7) {
                _t65 = 0.5 * java.lang.Math.sqrt(_t18);
                _t66 = _sp3 * _t8;
                _t67 = _sp3 * _t9;
            } else {
                if (m.m11() > m.m22()) {
                    _t65 = _sp1 * _t8;
                    _t66 = 0.5 * java.lang.Math.sqrt(_t19);
                    _t67 = _sp1 * _t11;
                } else {
                    _t65 = _sp2 * _t9;
                    _t66 = _sp2 * _t11;
                    _t67 = 0.5 * java.lang.Math.sqrt(_t20);
                }
            }
        }
        return makeFromMatrix_sa000ec_tail2_mulAdd(_t16, _t17, m, _t7, _sp3, _t6, _sp1, _t10, _sp2, _t12, _t65, _t66, _t67, _t2, _t3, _t4);
    }

    /** Private tail of {@code makeFromMatrix}; reached only through it. */
    private static DoubleDualQuat makeFromMatrix_sa000ec_tail2_fma(double _t16, double _t17, Double4x4 m, double _t7, double _sp3, double _t6, double _sp1, double _t10, double _sp2, double _t12, double _t65, double _t66, double _t67, double _t2, double _t3, double _t4) {
        double _t68 = _t16 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t17) : m.m00() > _t7 ? _sp3 * _t6 : m.m11() > m.m22() ? _sp1 * _t10 : _sp2 * _t12;
        double _sfx4 = java.lang.Math.fma(-_t2, _t66, java.lang.Math.fma(_t3, _t68, _t4 * _t67));
        double _sfx5 = java.lang.Math.fma(_t2, _t65, java.lang.Math.fma(_t4, _t68, -(_t3 * _t67)));
        double _sfx6 = java.lang.Math.fma(_t2, _t68, java.lang.Math.fma(_t3, _t66, -(_t4 * _t65)));
        double _sfx7 = -java.lang.Math.fma(_t2, _t67, java.lang.Math.fma(_t3, _t65, _t4 * _t66));
        return new DoubleDualQuat(_t65, _t66, _t67, _t68, _sfx4, _sfx5, _sfx6, _sfx7);
    }

    /** Private tail of {@code makeFromMatrix}; reached only through it. */
    private static DoubleDualQuat makeFromMatrix_sa000ec_tail2_mulAdd(double _t16, double _t17, Double4x4 m, double _t7, double _sp3, double _t6, double _sp1, double _t10, double _sp2, double _t12, double _t65, double _t66, double _t67, double _t2, double _t3, double _t4) {
        double _t68 = _t16 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t17) : m.m00() > _t7 ? _sp3 * _t6 : m.m11() > m.m22() ? _sp1 * _t10 : _sp2 * _t12;
        double _sfx4 = _t3 * _t68 + _t4 * _t67 - _t2 * _t66;
        double _sfx5 = _t2 * _t65 + (_t4 * _t68 - _t3 * _t67);
        double _sfx6 = _t2 * _t68 + (_t3 * _t66 - _t4 * _t65);
        double _sfx7 = -(_t2 * _t67 + (_t3 * _t65 + _t4 * _t66));
        return new DoubleDualQuat(_t65, _t66, _t67, _t68, _sfx4, _sfx5, _sfx6, _sfx7);
    }

    /**
     * Create the rigid motion of the given matrix: rotation from its upper-left 3x3 block and
     * translation from its last column.
     * <p>
     * Valid input: {@code m} must be a rigid transformation (a rotation with any translation).
     *
     * @param m the matrix to convert
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeFromMatrix(Double4x4 m) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeFromMatrix_mulAdd(m);
        double _m_m00 = m.m00();
        double _t1 = 1.0 - _m_m00;
        double _m_m22 = m.m22();
        double _m_m11 = m.m11();
        double _t16 = _m_m22 + (_m_m00 + _m_m11);
        double _t17 = 1.0 + _t16;
        double _t18 = _m_m00 + (1.0 - _m_m11 - _m_m22);
        double _t19 = _m_m11 + (_t1 - _m_m22);
        double _t20 = _m_m22 + (_t1 - _m_m11);
        double _m_m21 = m.m21();
        double _m_m12 = m.m12();
        double _m_m01 = m.m01();
        double _m_m10 = m.m10();
        double _m_m02 = m.m02();
        double _m_m20 = m.m20();
        return makeFromMatrix_sa000ec_tail_fma(_t16, 0.5 / java.lang.Math.sqrt(_t17), _m_m21 - _m_m12, m, Math.max(_m_m11, _m_m22), _t18, 0.5 / java.lang.Math.sqrt(_t19), _m_m01 + _m_m10, 0.5 / java.lang.Math.sqrt(_t20), _m_m02 + _m_m20, _m_m02 - _m_m20, 0.5 / java.lang.Math.sqrt(_t18), _t19, _m_m12 + _m_m21, _m_m10 - _m_m01, _t20, _t17, 0.5 * m.m23(), 0.5 * m.m03(), 0.5 * m.m13());
    }

    /** {@code makeFromMatrix} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static DoubleDualQuat makeFromMatrix_mulAdd(Double4x4 m) {
        double _m_m00 = m.m00();
        double _t1 = 1.0 - _m_m00;
        double _m_m22 = m.m22();
        double _m_m11 = m.m11();
        double _t16 = _m_m22 + (_m_m00 + _m_m11);
        double _t17 = 1.0 + _t16;
        double _t18 = _m_m00 + (1.0 - _m_m11 - _m_m22);
        double _t19 = _m_m11 + (_t1 - _m_m22);
        double _t20 = _m_m22 + (_t1 - _m_m11);
        double _m_m21 = m.m21();
        double _m_m12 = m.m12();
        double _m_m01 = m.m01();
        double _m_m10 = m.m10();
        double _m_m02 = m.m02();
        double _m_m20 = m.m20();
        return makeFromMatrix_sa000ec_tail_mulAdd(_t16, 0.5 / java.lang.Math.sqrt(_t17), _m_m21 - _m_m12, m, Math.max(_m_m11, _m_m22), _t18, 0.5 / java.lang.Math.sqrt(_t19), _m_m01 + _m_m10, 0.5 / java.lang.Math.sqrt(_t20), _m_m02 + _m_m20, _m_m02 - _m_m20, 0.5 / java.lang.Math.sqrt(_t18), _t19, _m_m12 + _m_m21, _m_m10 - _m_m01, _t20, _t17, 0.5 * m.m23(), 0.5 * m.m03(), 0.5 * m.m13());
    }

    /** Private tail of {@code makeFromMatrix}; reached only through it. */
    private static DoubleDualQuat makeFromMatrix_s91e96b_tail_fma(double _t16, double _sp0, double _t6, Double3x4 m, double _t7, double _t18, double _sp1, double _t8, double _sp2, double _t9, double _t10, double _sp3, double _t19, double _t11, double _t12, double _t20, double _t17, double _t2, double _t3, double _t4) {
        double _t65, _t66, _t67;
        if (_t16 > 0.0) {
            _t65 = _sp0 * _t6;
            _t66 = _sp0 * _t10;
            _t67 = _sp0 * _t12;
        } else {
            if (m.m00() > _t7) {
                _t65 = 0.5 * java.lang.Math.sqrt(_t18);
                _t66 = _sp3 * _t8;
                _t67 = _sp3 * _t9;
            } else {
                if (m.m11() > m.m22()) {
                    _t65 = _sp1 * _t8;
                    _t66 = 0.5 * java.lang.Math.sqrt(_t19);
                    _t67 = _sp1 * _t11;
                } else {
                    _t65 = _sp2 * _t9;
                    _t66 = _sp2 * _t11;
                    _t67 = 0.5 * java.lang.Math.sqrt(_t20);
                }
            }
        }
        return makeFromMatrix_s91e96b_tail2_fma(_t16, _t17, m, _t7, _sp3, _t6, _sp1, _t10, _sp2, _t12, _t65, _t66, _t67, _t2, _t3, _t4);
    }

    /** Private tail of {@code makeFromMatrix}; reached only through it. */
    private static DoubleDualQuat makeFromMatrix_s91e96b_tail_mulAdd(double _t16, double _sp0, double _t6, Double3x4 m, double _t7, double _t18, double _sp1, double _t8, double _sp2, double _t9, double _t10, double _sp3, double _t19, double _t11, double _t12, double _t20, double _t17, double _t2, double _t3, double _t4) {
        double _t65, _t66, _t67;
        if (_t16 > 0.0) {
            _t65 = _sp0 * _t6;
            _t66 = _sp0 * _t10;
            _t67 = _sp0 * _t12;
        } else {
            if (m.m00() > _t7) {
                _t65 = 0.5 * java.lang.Math.sqrt(_t18);
                _t66 = _sp3 * _t8;
                _t67 = _sp3 * _t9;
            } else {
                if (m.m11() > m.m22()) {
                    _t65 = _sp1 * _t8;
                    _t66 = 0.5 * java.lang.Math.sqrt(_t19);
                    _t67 = _sp1 * _t11;
                } else {
                    _t65 = _sp2 * _t9;
                    _t66 = _sp2 * _t11;
                    _t67 = 0.5 * java.lang.Math.sqrt(_t20);
                }
            }
        }
        return makeFromMatrix_s91e96b_tail2_mulAdd(_t16, _t17, m, _t7, _sp3, _t6, _sp1, _t10, _sp2, _t12, _t65, _t66, _t67, _t2, _t3, _t4);
    }

    /** Private tail of {@code makeFromMatrix}; reached only through it. */
    private static DoubleDualQuat makeFromMatrix_s91e96b_tail2_fma(double _t16, double _t17, Double3x4 m, double _t7, double _sp3, double _t6, double _sp1, double _t10, double _sp2, double _t12, double _t65, double _t66, double _t67, double _t2, double _t3, double _t4) {
        double _t68 = _t16 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t17) : m.m00() > _t7 ? _sp3 * _t6 : m.m11() > m.m22() ? _sp1 * _t10 : _sp2 * _t12;
        double _sfx4 = java.lang.Math.fma(-_t2, _t66, java.lang.Math.fma(_t3, _t68, _t4 * _t67));
        double _sfx5 = java.lang.Math.fma(_t2, _t65, java.lang.Math.fma(_t4, _t68, -(_t3 * _t67)));
        double _sfx6 = java.lang.Math.fma(_t2, _t68, java.lang.Math.fma(_t3, _t66, -(_t4 * _t65)));
        double _sfx7 = -java.lang.Math.fma(_t2, _t67, java.lang.Math.fma(_t3, _t65, _t4 * _t66));
        return new DoubleDualQuat(_t65, _t66, _t67, _t68, _sfx4, _sfx5, _sfx6, _sfx7);
    }

    /** Private tail of {@code makeFromMatrix}; reached only through it. */
    private static DoubleDualQuat makeFromMatrix_s91e96b_tail2_mulAdd(double _t16, double _t17, Double3x4 m, double _t7, double _sp3, double _t6, double _sp1, double _t10, double _sp2, double _t12, double _t65, double _t66, double _t67, double _t2, double _t3, double _t4) {
        double _t68 = _t16 > 0.0 ? 0.5 * java.lang.Math.sqrt(_t17) : m.m00() > _t7 ? _sp3 * _t6 : m.m11() > m.m22() ? _sp1 * _t10 : _sp2 * _t12;
        double _sfx4 = _t3 * _t68 + _t4 * _t67 - _t2 * _t66;
        double _sfx5 = _t2 * _t65 + (_t4 * _t68 - _t3 * _t67);
        double _sfx6 = _t2 * _t68 + (_t3 * _t66 - _t4 * _t65);
        double _sfx7 = -(_t2 * _t67 + (_t3 * _t65 + _t4 * _t66));
        return new DoubleDualQuat(_t65, _t66, _t67, _t68, _sfx4, _sfx5, _sfx6, _sfx7);
    }

    /**
     * Create the rigid motion of the given matrix: rotation from its upper-left 3x3 block and
     * translation from its last column.
     * <p>
     * Valid input: {@code m} must be a rigid transformation (a rotation with any translation).
     *
     * @param m the matrix to convert
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeFromMatrix(Double3x4 m) {
        if (!org.joml2.internal.FmaSwitch.ON) return makeFromMatrix_mulAdd(m);
        double _m_m00 = m.m00();
        double _t1 = 1.0 - _m_m00;
        double _m_m22 = m.m22();
        double _m_m11 = m.m11();
        double _t16 = _m_m22 + (_m_m00 + _m_m11);
        double _t17 = 1.0 + _t16;
        double _t18 = _m_m00 + (1.0 - _m_m11 - _m_m22);
        double _t19 = _m_m11 + (_t1 - _m_m22);
        double _t20 = _m_m22 + (_t1 - _m_m11);
        double _m_m21 = m.m21();
        double _m_m12 = m.m12();
        double _m_m01 = m.m01();
        double _m_m10 = m.m10();
        double _m_m02 = m.m02();
        double _m_m20 = m.m20();
        return makeFromMatrix_s91e96b_tail_fma(_t16, 0.5 / java.lang.Math.sqrt(_t17), _m_m21 - _m_m12, m, Math.max(_m_m11, _m_m22), _t18, 0.5 / java.lang.Math.sqrt(_t19), _m_m01 + _m_m10, 0.5 / java.lang.Math.sqrt(_t20), _m_m02 + _m_m20, _m_m02 - _m_m20, 0.5 / java.lang.Math.sqrt(_t18), _t19, _m_m12 + _m_m21, _m_m10 - _m_m01, _t20, _t17, 0.5 * m.m23(), 0.5 * m.m03(), 0.5 * m.m13());
    }

    /** {@code makeFromMatrix} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static DoubleDualQuat makeFromMatrix_mulAdd(Double3x4 m) {
        double _m_m00 = m.m00();
        double _t1 = 1.0 - _m_m00;
        double _m_m22 = m.m22();
        double _m_m11 = m.m11();
        double _t16 = _m_m22 + (_m_m00 + _m_m11);
        double _t17 = 1.0 + _t16;
        double _t18 = _m_m00 + (1.0 - _m_m11 - _m_m22);
        double _t19 = _m_m11 + (_t1 - _m_m22);
        double _t20 = _m_m22 + (_t1 - _m_m11);
        double _m_m21 = m.m21();
        double _m_m12 = m.m12();
        double _m_m01 = m.m01();
        double _m_m10 = m.m10();
        double _m_m02 = m.m02();
        double _m_m20 = m.m20();
        return makeFromMatrix_s91e96b_tail_mulAdd(_t16, 0.5 / java.lang.Math.sqrt(_t17), _m_m21 - _m_m12, m, Math.max(_m_m11, _m_m22), _t18, 0.5 / java.lang.Math.sqrt(_t19), _m_m01 + _m_m10, 0.5 / java.lang.Math.sqrt(_t20), _m_m02 + _m_m20, _m_m02 - _m_m20, 0.5 / java.lang.Math.sqrt(_t18), _t19, _m_m12 + _m_m21, _m_m10 - _m_m01, _t20, _t17, 0.5 * m.m23(), 0.5 * m.m03(), 0.5 * m.m13());
    }

    /**
     * Create the rotation represented by the given matrix, with zero translation. The rotation
     * block must be orthonormal with determinant +1. Scale or shear can change the angle. Use
     * {@code getNormalizedRotation} to remove scale first.
     * <p>
     * Valid input: {@code m} must be a rotation matrix.
     *
     * @param m the matrix to convert
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeFromMatrix(Double3x3 m) {
        double _m_m00 = m.m00();
        double _t1 = 1.0 - _m_m00;
        double _m_m22 = m.m22();
        double _m_m11 = m.m11();
        double _t13 = _m_m22 + (_m_m00 + _m_m11);
        double _t14 = 1.0 + _t13;
        double _t15 = _m_m00 + (1.0 - _m_m11 - _m_m22);
        double _t16 = _m_m11 + (_t1 - _m_m22);
        double _t17 = _m_m22 + (_t1 - _m_m11);
        double _m_m21 = m.m21();
        double _m_m12 = m.m12();
        double _m_m01 = m.m01();
        double _m_m10 = m.m10();
        double _m_m02 = m.m02();
        double _m_m20 = m.m20();
        return makeFromMatrix_s4b73775e_1(m, _m_m21 - _m_m12, _m_m01 + _m_m10, _m_m02 + _m_m20, _m_m02 - _m_m20, _m_m12 + _m_m21, _m_m10 - _m_m01, _t13, _t14, _t15, _t16, _t17, 0.5 / java.lang.Math.sqrt(_t14), 0.5 / java.lang.Math.sqrt(_t16), 0.5 / java.lang.Math.sqrt(_t17), 0.5 / java.lang.Math.sqrt(_t15));
    }

    /** Piece 2 of {@code makeFromMatrix}, split to fit the inline budget; reached only through it. */
    private static DoubleDualQuat makeFromMatrix_s4b73775e_1(Double3x3 m, double _t3, double _t5, double _t6, double _t7, double _t8, double _t9, double _t13, double _t14, double _t15, double _t16, double _t17, double _sp0, double _sp1, double _sp2, double _sp3) {
        double _sfx0, _sfx1, _sfx2, _sfx3;
        if (_t13 > 0.0) {
            _sfx0 = _sp0 * _t3;
            _sfx1 = _sp0 * _t7;
            _sfx2 = _sp0 * _t9;
            _sfx3 = 0.5 * java.lang.Math.sqrt(_t14);
        } else {
            double _m_m11 = m.m11();
            double _m_m22 = m.m22();
            if (m.m00() > Math.max(_m_m11, _m_m22)) {
                _sfx0 = 0.5 * java.lang.Math.sqrt(_t15);
                _sfx1 = _sp3 * _t5;
                _sfx2 = _sp3 * _t6;
                _sfx3 = _sp3 * _t3;
            } else {
                if (_m_m11 > _m_m22) {
                    _sfx0 = _sp1 * _t5;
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
        return new DoubleDualQuat(_sfx0, _sfx1, _sfx2, _sfx3, 0.0, 0.0, 0.0, 0.0);
    }

    /**
     * Normalize this dual quaternion so that its real (rotation) part has unit length (a zero real
     * part yields the zero dual quaternion).
     * <p>
     * Valid input: nonzero magnitudes must lie between {@code 1.5e-154} and {@code 3.8e153}.
     *
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat normalize() {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t4 = java.lang.Math.fma(this.rX, this.rX, this.rY * this.rY) + java.lang.Math.fma(this.rZ, this.rZ, this.rW * this.rW);
            double _t6 = _t4 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t4) : 0.0;
            return new DoubleDualQuat(this.rX * _t6, this.rY * _t6, this.rZ * _t6, this.rW * _t6, this.dX * _t6, this.dY * _t6, this.dZ * _t6, this.dW * _t6);
        } else {
            double _t4 = this.rX * this.rX + this.rY * this.rY + (this.rZ * this.rZ + this.rW * this.rW);
            double _t6 = _t4 != 0.0 ? 1.0 / java.lang.Math.sqrt(_t4) : 0.0;
            return new DoubleDualQuat(this.rX * _t6, this.rY * _t6, this.rZ * _t6, this.rW * _t6, this.dX * _t6, this.dY * _t6, this.dZ * _t6, this.dW * _t6);
        }
    }

    /**
     * Raise this dual quaternion to the power of {@code t} (screw-motion power: {@code t = 0}
     * yields the identity, {@code t = 1} yields {@code this}).
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion; {@code t} must lie in
     * {@code [-67108864, 67108864]}.
     *
     * @param t the exponent
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat pow(double t) {
        if (!org.joml2.internal.FmaSwitch.ON) return pow_mulAdd(t);
        double _t0 = java.lang.Math.abs(this.rW);
        double _t3 = java.lang.Math.fma(this.rX, this.rX, java.lang.Math.fma(this.rY, this.rY, java.lang.Math.fma(this.rZ, this.rZ, 1.232595164407831E-32)));
        double _t7 = t * Math.atan2(java.lang.Math.sqrt(_t3), _t0);
        double _t9 = Math.cosWithSin(_t7);
        double _t12 = Math.sinWithCos(_t7) / java.lang.Math.sqrt(_t3);
        double _sp0 = this.dW * java.lang.Math.fma(_t12, _t0, -(t * _t9)) / _t3;
        double _t15 = this.rW < 0.0 ? -_t12 : _t12;
        return new DoubleDualQuat(this.rX * _t15, this.rY * _t15, this.rZ * _t15, _t9, java.lang.Math.fma(this.dX, _t15, this.rX * _sp0), java.lang.Math.fma(this.dY, _t15, this.rY * _sp0), java.lang.Math.fma(this.dZ, _t15, this.rZ * _sp0), t * this.dW * _t15);
    }

    /** {@code pow} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat pow_mulAdd(double t) {
        double _t0 = java.lang.Math.abs(this.rW);
        double _t3 = this.rX * this.rX + (this.rY * this.rY + (this.rZ * this.rZ + 1.232595164407831E-32));
        double _t7 = t * Math.atan2(java.lang.Math.sqrt(_t3), _t0);
        double _t9 = Math.cosWithSin(_t7);
        double _t12 = Math.sinWithCos(_t7) / java.lang.Math.sqrt(_t3);
        double _sp0 = this.dW * (_t12 * _t0 - t * _t9) / _t3;
        double _t15 = this.rW < 0.0 ? -_t12 : _t12;
        return new DoubleDualQuat(this.rX * _t15, this.rY * _t15, this.rZ * _t15, _t9, this.dX * _t15 + this.rX * _sp0, this.dY * _t15 + this.rY * _sp0, this.dZ * _t15 + this.rZ * _sp0, t * this.dW * _t15);
    }

    /**
     * Set the dual half of this dual quaternion to {@code dual}, keeping the real (rotation) half
     * as it is.
     * <p>
     * The encoded translation {@code 2 * dual * conj(real)} follows the new dual half; use
     * {@code setTranslation} to set the translation itself.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dual the new dual half
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat setDual(DoubleQuat dual) {
        double dualX = dual.x();
        double dualY = dual.y();
        double dualZ = dual.z();
        double dualW = dual.w();
        return new DoubleDualQuat(this.rX, this.rY, this.rZ, this.rW, dualX, dualY, dualZ, dualW);
    }

    /**
     * Set the dual half of this dual quaternion to ({@code dualX}, {@code dualY}, {@code dualZ},
     * {@code dualW}), keeping the real (rotation) half as it is.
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
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat setDual(double dualX, double dualY, double dualZ, double dualW) {
        return new DoubleDualQuat(this.rX, this.rY, this.rZ, this.rW, dualX, dualY, dualZ, dualW);
    }

    /**
     * Set the real (rotation) half of this dual quaternion to {@code real}, keeping the dual half
     * as it is.
     * <p>
     * The encoded translation {@code 2 * dual * conj(real)} changes with the real half; use
     * {@code setRotation} to replace the rotation and keep the translation.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param real the new real (rotation) half
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat setReal(DoubleQuat real) {
        double realX = real.x();
        double realY = real.y();
        double realZ = real.z();
        double realW = real.w();
        return new DoubleDualQuat(realX, realY, realZ, realW, this.dX, this.dY, this.dZ, this.dW);
    }

    /**
     * Set the real (rotation) half of this dual quaternion to ({@code realX}, {@code realY},
     * {@code realZ}, {@code realW}), keeping the dual half as it is.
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
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat setReal(double realX, double realY, double realZ, double realW) {
        return new DoubleDualQuat(realX, realY, realZ, realW, this.dX, this.dY, this.dZ, this.dW);
    }

    /**
     * Set the rotation of this dual quaternion to {@code rotation}.
     * <p>
     * Valid input: {@code rotation} must have unit length.
     *
     * @param rotation the new rotation
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat setRotation(DoubleQuat rotation) {
        double rotationX = rotation.x();
        double rotationY = rotation.y();
        double rotationZ = rotation.z();
        double rotationW = rotation.w();
        if (!org.joml2.internal.FmaSwitch.ON) return setRotation_mulAdd(rotationX, rotationY, rotationZ, rotationW);
        double _t18 = java.lang.Math.fma(this.rX, this.dY, -(this.rY * this.dX)) + java.lang.Math.fma(this.rW, this.dZ, this.rZ * -this.dW);
        double _t19 = java.lang.Math.fma(this.rZ, this.dX, -(this.rX * this.dZ)) + java.lang.Math.fma(this.rW, this.dY, this.rY * -this.dW);
        double _t20 = java.lang.Math.fma(this.rY, this.dZ, -(this.rZ * this.dY)) + java.lang.Math.fma(this.rW, this.dX, this.rX * -this.dW);
        return new DoubleDualQuat(rotationX, rotationY, rotationZ, rotationW, java.lang.Math.fma(-rotationY, _t18, java.lang.Math.fma(rotationZ, _t19, rotationW * _t20)), java.lang.Math.fma(rotationX, _t18, java.lang.Math.fma(rotationW, _t19, -(rotationZ * _t20))), java.lang.Math.fma(rotationW, _t18, java.lang.Math.fma(rotationY, _t20, -(rotationX * _t19))), -java.lang.Math.fma(rotationZ, _t18, java.lang.Math.fma(rotationX, _t20, rotationY * _t19)));
    }

    /**
     * Set the rotation of this dual quaternion to ({@code rotationX}, {@code rotationY},
     * {@code rotationZ}, {@code rotationW}).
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
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat setRotation(double rotationX, double rotationY, double rotationZ, double rotationW) {
        if (!org.joml2.internal.FmaSwitch.ON) return setRotation_mulAdd(rotationX, rotationY, rotationZ, rotationW);
        double _t18 = java.lang.Math.fma(this.rX, this.dY, -(this.rY * this.dX)) + java.lang.Math.fma(this.rW, this.dZ, this.rZ * -this.dW);
        double _t19 = java.lang.Math.fma(this.rZ, this.dX, -(this.rX * this.dZ)) + java.lang.Math.fma(this.rW, this.dY, this.rY * -this.dW);
        double _t20 = java.lang.Math.fma(this.rY, this.dZ, -(this.rZ * this.dY)) + java.lang.Math.fma(this.rW, this.dX, this.rX * -this.dW);
        return new DoubleDualQuat(rotationX, rotationY, rotationZ, rotationW, java.lang.Math.fma(-rotationY, _t18, java.lang.Math.fma(rotationZ, _t19, rotationW * _t20)), java.lang.Math.fma(rotationX, _t18, java.lang.Math.fma(rotationW, _t19, -(rotationZ * _t20))), java.lang.Math.fma(rotationW, _t18, java.lang.Math.fma(rotationY, _t20, -(rotationX * _t19))), -java.lang.Math.fma(rotationZ, _t18, java.lang.Math.fma(rotationX, _t20, rotationY * _t19)));
    }

    /** {@code setRotation} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat setRotation_mulAdd(double rotationX, double rotationY, double rotationZ, double rotationW) {
        double _t18 = this.rX * this.dY - this.rY * this.dX + (this.rW * this.dZ - this.rZ * this.dW);
        double _t19 = this.rZ * this.dX - this.rX * this.dZ + (this.rW * this.dY - this.rY * this.dW);
        double _t20 = this.rY * this.dZ - this.rZ * this.dY + (this.rW * this.dX - this.rX * this.dW);
        return new DoubleDualQuat(rotationX, rotationY, rotationZ, rotationW, rotationZ * _t19 + rotationW * _t20 - rotationY * _t18, rotationX * _t18 + (rotationW * _t19 - rotationZ * _t20), rotationW * _t18 + (rotationY * _t20 - rotationX * _t19), -(rotationZ * _t18 + (rotationX * _t20 + rotationY * _t19)));
    }

    /**
     * Set the translation of this dual quaternion to {@code translation}.
     * <p>
     * Valid input: the real part of this dual quaternion must have unit length.
     *
     * @param translation the new translation
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat setTranslation(Double3 translation) {
        return setTranslation(translation.x(), translation.y(), translation.z());
    }

    /**
     * Set the translation of this dual quaternion to ({@code translationX}, {@code translationY},
     * {@code translationZ}).
     * <p>
     * Valid input: the real part of this dual quaternion must have unit length.
     *
     * @param translationX the {@code x} component of the vector
     *        {@code (translationX, translationY, translationZ)}
     * @param translationY the {@code y} component of the vector
     *        {@code (translationX, translationY, translationZ)}
     * @param translationZ the {@code z} component of the vector
     *        {@code (translationX, translationY, translationZ)}
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat setTranslation(double translationX, double translationY, double translationZ) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t0 = 0.5 * translationZ;
            double _t1 = 0.5 * translationY;
            double _t2 = 0.5 * translationX;
            return new DoubleDualQuat(this.rX, this.rY, this.rZ, this.rW, java.lang.Math.fma(-this.rY, _t0, java.lang.Math.fma(this.rZ, _t1, this.rW * _t2)), java.lang.Math.fma(this.rX, _t0, java.lang.Math.fma(this.rW, _t1, -(this.rZ * _t2))), java.lang.Math.fma(this.rW, _t0, java.lang.Math.fma(this.rY, _t2, -(this.rX * _t1))), -java.lang.Math.fma(this.rZ, _t0, java.lang.Math.fma(this.rX, _t2, this.rY * _t1)));
        } else {
            double _t0 = 0.5 * translationZ;
            double _t1 = 0.5 * translationY;
            double _t2 = 0.5 * translationX;
            return new DoubleDualQuat(this.rX, this.rY, this.rZ, this.rW, this.rZ * _t1 + this.rW * _t2 - this.rY * _t0, this.rX * _t0 + (this.rW * _t1 - this.rZ * _t2), this.rW * _t0 + (this.rY * _t2 - this.rX * _t1), -(this.rZ * _t0 + (this.rX * _t2 + this.rY * _t1)));
        }
    }

    /** Private per-column body of {@code toMatrix}, stored into {@code _m}; reached only through it. */
    private void toMatrix_s0_c0_fma(double _t0, double _t3, double _t10, double _t5, double _t7, double _t8, double[] _m) {
        _m[0] = java.lang.Math.fma(_t0, _t3, _t10);
        _m[4] = java.lang.Math.fma(this.rY, _t5, _t7);
        _m[8] = java.lang.Math.fma(this.rZ, _t5, -_t8);
        _m[12] = 0.0;
    }

    /** Private per-column body of {@code toMatrix}, stored into {@code _m}; reached only through it. */
    private void toMatrix_s0_c1_fma(double _t5, double _t7, double _t2, double _t10, double _t3, double _t9, double[] _m) {
        _m[1] = java.lang.Math.fma(this.rY, _t5, -_t7);
        _m[5] = java.lang.Math.fma(_t2, _t5, _t10);
        _m[9] = java.lang.Math.fma(this.rZ, _t3, _t9);
        _m[13] = 0.0;
    }

    /** Private per-column body of {@code toMatrix}, stored into {@code _m}; reached only through it. */
    private void toMatrix_s0_c2_fma(double _t5, double _t8, double _t3, double _t9, double _t2, double _t0, double[] _m) {
        _m[2] = java.lang.Math.fma(this.rZ, _t5, _t8);
        _m[6] = java.lang.Math.fma(this.rZ, _t3, -_t9);
        _m[10] = java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0));
        _m[14] = 0.0;
    }

    /** Private per-column body of {@code toMatrix}, stored into {@code _m}; reached only through it. */
    private void toMatrix_s0_c2_mulAdd(double _t5, double _t8, double _t3, double _t9, double _t2, double _t0, double[] _m) {
        _m[2] = this.rZ * _t5 + _t8;
        _m[6] = this.rZ * _t3 - _t9;
        _m[10] = _t2 * _t5 + (_t0 * _t3 + 1.0);
        _m[14] = 0.0;
    }

    /** Private per-column body of {@code toMatrix}, stored into {@code _m}; reached only through it. */
    private void toMatrix_s0_c3_fma(double _t6, double _t5, double _t3, double _t4, double[] _m) {
        _m[3] = java.lang.Math.fma(this.dX, _t6, -this.dW * _t5) + java.lang.Math.fma(this.dZ, _t3, -(this.dY * _t4));
        _m[7] = java.lang.Math.fma(this.dX, _t4, -(this.dZ * _t5)) + java.lang.Math.fma(this.dY, _t6, -this.dW * _t3);
        _m[11] = java.lang.Math.fma(this.dY, _t5, -(this.dX * _t3)) + java.lang.Math.fma(this.dZ, _t6, -this.dW * _t4);
        _m[15] = 1.0;
    }

    /** Private per-column body of {@code toMatrix}, stored into {@code _m}; reached only through it. */
    private void toMatrix_s0_c3_mulAdd(double _t6, double _t5, double _t3, double _t4, double[] _m) {
        _m[3] = this.dX * _t6 - this.dW * _t5 + (this.dZ * _t3 - this.dY * _t4);
        _m[7] = this.dX * _t4 - this.dZ * _t5 + (this.dY * _t6 - this.dW * _t3);
        _m[11] = this.dY * _t5 - this.dX * _t3 + (this.dZ * _t6 - this.dW * _t4);
        _m[15] = 1.0;
    }

    /**
     * Compute the matrix representation of this dual quaternion.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @return the resulting matrix
     */
    public Double4x4 toMatrix() {
        if (!org.joml2.internal.FmaSwitch.ON) return toMatrix_mulAdd();
        double _t0 = -this.rY;
        double _t2 = -this.rX;
        double _t3 = this.rY + this.rY;
        double _t4 = this.rZ + this.rZ;
        double _t5 = this.rX + this.rX;
        double _t7 = this.rW * _t4;
        double _t8 = this.rW * _t3;
        double _t9 = this.rW * _t5;
        double _t10 = java.lang.Math.fma(-this.rZ, _t4, 1.0);
        double[] _m = new double[16];
        toMatrix_s0_c0_fma(_t0, _t3, _t10, _t5, _t7, _t8, _m);
        toMatrix_s0_c1_fma(_t5, _t7, _t2, _t10, _t3, _t9, _m);
        toMatrix_s0_c2_fma(_t5, _t8, _t3, _t9, _t2, _t0, _m);
        toMatrix_s0_c3_fma(this.rW + this.rW, _t5, _t3, _t4, _m);
        return new Double4x4(_m[0], _m[1], _m[2], _m[3], _m[4], _m[5], _m[6], _m[7], _m[8], _m[9], _m[10], _m[11], _m[12], _m[13], _m[14], _m[15], Joml.BIT_RIGID);
    }

    /** {@code toMatrix} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double4x4 toMatrix_mulAdd() {
        double _t0 = -this.rY;
        double _t2 = -this.rX;
        double _t3 = this.rY + this.rY;
        double _t4 = this.rZ + this.rZ;
        double _t5 = this.rX + this.rX;
        double _t7 = this.rW * _t4;
        double _t8 = this.rW * _t3;
        double _t9 = this.rW * _t5;
        double _t10 = 1.0 - this.rZ * _t4;
        double[] _m = new double[16];
        _m[0] = _t0 * _t3 + _t10;
        _m[4] = this.rY * _t5 + _t7;
        _m[8] = this.rZ * _t5 - _t8;
        _m[12] = 0.0;
        _m[1] = this.rY * _t5 - _t7;
        _m[5] = _t2 * _t5 + _t10;
        _m[9] = this.rZ * _t3 + _t9;
        _m[13] = 0.0;
        toMatrix_s0_c2_mulAdd(_t5, _t8, _t3, _t9, _t2, _t0, _m);
        toMatrix_s0_c3_mulAdd(this.rW + this.rW, _t5, _t3, _t4, _m);
        return new Double4x4(_m[0], _m[1], _m[2], _m[3], _m[4], _m[5], _m[6], _m[7], _m[8], _m[9], _m[10], _m[11], _m[12], _m[13], _m[14], _m[15], Joml.BIT_RIGID);
    }

    /**
     * Compute the 3x3 matrix representation of the rotation part of this dual quaternion (the
     * encoded translation is dropped).
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @return the resulting matrix
     */
    public Double3x3 toMatrix3x3() {
        if (!org.joml2.internal.FmaSwitch.ON) return toMatrix3x3_mulAdd();
        double _t0 = -this.rY;
        double _t2 = -this.rX;
        double _t3 = this.rY + this.rY;
        double _t4 = this.rZ + this.rZ;
        double _t5 = this.rX + this.rX;
        double _t6 = this.rW * _t4;
        double _t7 = this.rW * _t3;
        double _t8 = this.rW * _t5;
        double _t9 = java.lang.Math.fma(-this.rZ, _t4, 1.0);
        return new Double3x3(java.lang.Math.fma(_t0, _t3, _t9), java.lang.Math.fma(this.rY, _t5, -_t6), java.lang.Math.fma(this.rZ, _t5, _t7), java.lang.Math.fma(this.rY, _t5, _t6), java.lang.Math.fma(_t2, _t5, _t9), java.lang.Math.fma(this.rZ, _t3, -_t8), java.lang.Math.fma(this.rZ, _t5, -_t7), java.lang.Math.fma(this.rZ, _t3, _t8), java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0)), 0);
    }

    /** {@code toMatrix3x3} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3x3 toMatrix3x3_mulAdd() {
        double _t0 = -this.rY;
        double _t2 = -this.rX;
        double _t3 = this.rY + this.rY;
        double _t4 = this.rZ + this.rZ;
        double _t5 = this.rX + this.rX;
        double _t6 = this.rW * _t4;
        double _t7 = this.rW * _t3;
        double _t8 = this.rW * _t5;
        double _t9 = 1.0 - this.rZ * _t4;
        return new Double3x3(_t0 * _t3 + _t9, this.rY * _t5 - _t6, this.rZ * _t5 + _t7, this.rY * _t5 + _t6, _t2 * _t5 + _t9, this.rZ * _t3 - _t8, this.rZ * _t5 - _t7, this.rZ * _t3 + _t8, _t2 * _t5 + (_t0 * _t3 + 1.0), 0);
    }

    /** Private per-column body of {@code toMatrix3x4}, stored into {@code _m}; reached only through it. */
    private void toMatrix3x4_s0_c0_fma(double _t0, double _t3, double _t10, double _t5, double _t7, double _t8, double[] _m) {
        _m[0] = java.lang.Math.fma(_t0, _t3, _t10);
        _m[4] = java.lang.Math.fma(this.rY, _t5, _t7);
        _m[8] = java.lang.Math.fma(this.rZ, _t5, -_t8);
    }

    /** Private per-column body of {@code toMatrix3x4}, stored into {@code _m}; reached only through it. */
    private void toMatrix3x4_s0_c1_fma(double _t5, double _t7, double _t2, double _t10, double _t3, double _t9, double[] _m) {
        _m[1] = java.lang.Math.fma(this.rY, _t5, -_t7);
        _m[5] = java.lang.Math.fma(_t2, _t5, _t10);
        _m[9] = java.lang.Math.fma(this.rZ, _t3, _t9);
    }

    /** Private per-column body of {@code toMatrix3x4}, stored into {@code _m}; reached only through it. */
    private void toMatrix3x4_s0_c2_fma(double _t5, double _t8, double _t3, double _t9, double _t2, double _t0, double[] _m) {
        _m[2] = java.lang.Math.fma(this.rZ, _t5, _t8);
        _m[6] = java.lang.Math.fma(this.rZ, _t3, -_t9);
        _m[10] = java.lang.Math.fma(_t2, _t5, java.lang.Math.fma(_t0, _t3, 1.0));
    }

    /** Private per-column body of {@code toMatrix3x4}, stored into {@code _m}; reached only through it. */
    private void toMatrix3x4_s0_c3_fma(double _t6, double _t5, double _t3, double _t4, double[] _m) {
        _m[3] = java.lang.Math.fma(this.dX, _t6, -this.dW * _t5) + java.lang.Math.fma(this.dZ, _t3, -(this.dY * _t4));
        _m[7] = java.lang.Math.fma(this.dX, _t4, -(this.dZ * _t5)) + java.lang.Math.fma(this.dY, _t6, -this.dW * _t3);
        _m[11] = java.lang.Math.fma(this.dY, _t5, -(this.dX * _t3)) + java.lang.Math.fma(this.dZ, _t6, -this.dW * _t4);
    }

    /** Private per-column body of {@code toMatrix3x4}, stored into {@code _m}; reached only through it. */
    private void toMatrix3x4_s0_c3_mulAdd(double _t6, double _t5, double _t3, double _t4, double[] _m) {
        _m[3] = this.dX * _t6 - this.dW * _t5 + (this.dZ * _t3 - this.dY * _t4);
        _m[7] = this.dX * _t4 - this.dZ * _t5 + (this.dY * _t6 - this.dW * _t3);
        _m[11] = this.dY * _t5 - this.dX * _t3 + (this.dZ * _t6 - this.dW * _t4);
    }

    /**
     * Compute the 3x4 matrix representation of this dual quaternion (the omitted last row is
     * implicitly {@code 0, 0, 0, 1}).
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @return the resulting matrix
     */
    public Double3x4 toMatrix3x4() {
        if (!org.joml2.internal.FmaSwitch.ON) return toMatrix3x4_mulAdd();
        double _t0 = -this.rY;
        double _t2 = -this.rX;
        double _t3 = this.rY + this.rY;
        double _t4 = this.rZ + this.rZ;
        double _t5 = this.rX + this.rX;
        double _t7 = this.rW * _t4;
        double _t8 = this.rW * _t3;
        double _t9 = this.rW * _t5;
        double _t10 = java.lang.Math.fma(-this.rZ, _t4, 1.0);
        double[] _m = new double[12];
        toMatrix3x4_s0_c0_fma(_t0, _t3, _t10, _t5, _t7, _t8, _m);
        toMatrix3x4_s0_c1_fma(_t5, _t7, _t2, _t10, _t3, _t9, _m);
        toMatrix3x4_s0_c2_fma(_t5, _t8, _t3, _t9, _t2, _t0, _m);
        toMatrix3x4_s0_c3_fma(this.rW + this.rW, _t5, _t3, _t4, _m);
        return new Double3x4(_m[0], _m[1], _m[2], _m[3], _m[4], _m[5], _m[6], _m[7], _m[8], _m[9], _m[10], _m[11], Joml.BIT_RIGID);
    }

    /** {@code toMatrix3x4} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3x4 toMatrix3x4_mulAdd() {
        double _t0 = -this.rY;
        double _t2 = -this.rX;
        double _t3 = this.rY + this.rY;
        double _t4 = this.rZ + this.rZ;
        double _t5 = this.rX + this.rX;
        double _t7 = this.rW * _t4;
        double _t8 = this.rW * _t3;
        double _t9 = this.rW * _t5;
        double _t10 = 1.0 - this.rZ * _t4;
        double[] _m = new double[12];
        _m[0] = _t0 * _t3 + _t10;
        _m[4] = this.rY * _t5 + _t7;
        _m[8] = this.rZ * _t5 - _t8;
        _m[1] = this.rY * _t5 - _t7;
        _m[5] = _t2 * _t5 + _t10;
        _m[9] = this.rZ * _t3 + _t9;
        _m[2] = this.rZ * _t5 + _t8;
        _m[6] = this.rZ * _t3 - _t9;
        _m[10] = _t2 * _t5 + (_t0 * _t3 + 1.0);
        toMatrix3x4_s0_c3_mulAdd(this.rW + this.rW, _t5, _t3, _t4, _m);
        return new Double3x4(_m[0], _m[1], _m[2], _m[3], _m[4], _m[5], _m[6], _m[7], _m[8], _m[9], _m[10], _m[11], Joml.BIT_RIGID);
    }

    /**
     * Normalize this dual quaternion so that its real (rotation) part has unit length, unless that
     * part has zero length.
     * <p>
     * Valid input: nonzero magnitudes must lie between {@code 1.5e-154} and {@code 3.8e153}.
     *
     * @return the normalized dual quaternion, or an empty {@code Optional} when the real part has
     *        zero length
     */
    public java.util.Optional<DoubleDualQuat> tryNormalize() {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _ct0 = java.lang.Math.fma(this.rX, this.rX, this.rY * this.rY) + java.lang.Math.fma(this.rZ, this.rZ, this.rW * this.rW);
            if (!(_ct0 > 0.0)) return java.util.Optional.empty();
            double _t6 = 1.0 / java.lang.Math.sqrt(_ct0);
            return java.util.Optional.of(new DoubleDualQuat(this.rX * _t6, this.rY * _t6, this.rZ * _t6, this.rW * _t6, this.dX * _t6, this.dY * _t6, this.dZ * _t6, this.dW * _t6));
        } else {
            double _ct0 = this.rX * this.rX + this.rY * this.rY + (this.rZ * this.rZ + this.rW * this.rW);
            if (!(_ct0 > 0.0)) return java.util.Optional.empty();
            double _t6 = 1.0 / java.lang.Math.sqrt(_ct0);
            return java.util.Optional.of(new DoubleDualQuat(this.rX * _t6, this.rY * _t6, this.rZ * _t6, this.rW * _t6, this.dX * _t6, this.dY * _t6, this.dZ * _t6, this.dW * _t6));
        }
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_lh_fma(Double3 dir, Double3 up) {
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
        double _t21 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t30 = java.lang.Math.fma(dirZ, _t21, -dirY * _t22);
        double _t31 = java.lang.Math.fma(dirY, _t23, -(dirX * _t21));
        double _t32 = java.lang.Math.fma(dirX, _t22, -(dirZ * _t23));
        double _t35 = java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30));
        if (!(_t35 > java.lang.Math.fma(java.lang.Math.fma(_t7, _t7, _t35), 1.0097419586828951E-28, 2.2250738585072014E-308) && _t35 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_lh_sd9f2f6ce_1_fma(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t6), _t30, _t31, _t32, 1.0 / java.lang.Math.sqrt(_t35), -dirZ);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_lh_mulAdd(Double3 dir, Double3 up) {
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
        double _t21 = upY - dirY * _sp0;
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upX - dirX * _sp0;
        double _t30 = dirZ * _t21 - dirY * _t22;
        double _t31 = dirY * _t23 - dirX * _t21;
        double _t32 = dirX * _t22 - dirZ * _t23;
        double _t35 = _t31 * _t31 + (_t32 * _t32 + _t30 * _t30);
        if (!(_t35 > (_t7 * _t7 + _t35) * 1.0097419586828951E-28 + 2.2250738585072014E-308 && _t35 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_lh_sd9f2f6ce_1_mulAdd(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t6), _t30, _t31, _t32, 1.0 / java.lang.Math.sqrt(_t35), -dirZ);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_lh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        double _t21 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t30 = java.lang.Math.fma(dirZ, _t21, -dirY * _t22);
        double _t31 = java.lang.Math.fma(dirY, _t23, -(dirX * _t21));
        double _t32 = java.lang.Math.fma(dirX, _t22, -(dirZ * _t23));
        double _t35 = java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30));
        if (!(_t35 > java.lang.Math.fma(java.lang.Math.fma(_t7, _t7, _t35), 1.0097419586828951E-28, 2.2250738585072014E-308) && _t35 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_lh_sd9f2f6ce_1_fma(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t6), _t30, _t31, _t32, 1.0 / java.lang.Math.sqrt(_t35), -dirZ);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_lh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t7 / _t6;
        if (!(_t6 > 2.2250738585072014E-308 && _t6 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        double _t21 = upY - dirY * _sp0;
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upX - dirX * _sp0;
        double _t30 = dirZ * _t21 - dirY * _t22;
        double _t31 = dirY * _t23 - dirX * _t21;
        double _t32 = dirX * _t22 - dirZ * _t23;
        double _t35 = _t31 * _t31 + (_t32 * _t32 + _t30 * _t30);
        if (!(_t35 > (_t7 * _t7 + _t35) * 1.0097419586828951E-28 + 2.2250738585072014E-308 && _t35 < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_lh_sd9f2f6ce_1_mulAdd(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t6), _t30, _t31, _t32, 1.0 / java.lang.Math.sqrt(_t35), -dirZ);
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_sd9f2f6ce_1_fma(double dirX, double dirY, double dirZ, double _t12, double _t30, double _t31, double _t32, double _t39, double _t1) {
        double _t13 = dirZ * _t12;
        double _t14 = dirX * _t12;
        double _t15 = dirY * _t12;
        double _t40 = _t30 * _t39;
        double _t41 = _t31 * _t39;
        double _t42 = _t32 * _t39;
        double _t43 = java.lang.Math.fma(-_t30, _t39, 1.0);
        double _t58 = java.lang.Math.fma(_t14, _t42, -(_t15 * _t40));
        double _t59 = java.lang.Math.fma(_t15, _t41, -(_t13 * _t42));
        double _t70 = java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(dirZ, _t12, 1.0))));
        double _t72 = java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(_t1, _t12, 1.0))));
        return lookAlong_lh_sd9f2f6ce_2_fma(dirZ, _t12, _t30, _t39, _t13, _t40, java.lang.Math.fma(dirX, _t12, _t41), java.lang.Math.fma(_t31, _t39, -_t14), java.lang.Math.fma(_t13, _t40, -(_t14 * _t41)), java.lang.Math.fma(dirY, _t12, _t58), java.lang.Math.fma(dirY, _t12, -_t58), java.lang.Math.fma(_t32, _t39, _t59), java.lang.Math.fma(-_t32, _t39, _t59), _t70, _t72, java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, _t43))), 0.5 / java.lang.Math.sqrt(_t70), 0.5 / java.lang.Math.sqrt(_t72), java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t1, _t12, _t43))));
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_sd9f2f6ce_1_mulAdd(double dirX, double dirY, double dirZ, double _t12, double _t30, double _t31, double _t32, double _t39, double _t1) {
        double _t13 = dirZ * _t12;
        double _t14 = dirX * _t12;
        double _t15 = dirY * _t12;
        double _t40 = _t30 * _t39;
        double _t41 = _t31 * _t39;
        double _t42 = _t32 * _t39;
        double _t43 = 1.0 - _t30 * _t39;
        double _t58 = _t14 * _t42 - _t15 * _t40;
        double _t59 = _t15 * _t41 - _t13 * _t42;
        double _t70 = _t13 * _t40 + (_t30 * _t39 + (dirZ * _t12 + 1.0) - _t14 * _t41);
        double _t72 = _t30 * _t39 + (_t14 * _t41 + (_t1 * _t12 + 1.0) - _t13 * _t40);
        return lookAlong_lh_sd9f2f6ce_2_mulAdd(dirZ, _t12, _t30, _t39, _t13, _t40, dirX * _t12 + _t41, _t31 * _t39 - _t14, _t13 * _t40 - _t14 * _t41, dirY * _t12 + _t58, dirY * _t12 - _t58, _t32 * _t39 + _t59, _t59 - _t32 * _t39, _t70, _t72, dirZ * _t12 + (_t14 * _t41 + _t43 - _t13 * _t40), 0.5 / java.lang.Math.sqrt(_t70), 0.5 / java.lang.Math.sqrt(_t72), _t13 * _t40 + (_t1 * _t12 + _t43 - _t14 * _t41));
    }

    /** Piece 3 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_sd9f2f6ce_2_fma(double dirZ, double _t12, double _t30, double _t39, double _t13, double _t40, double _t44, double _t48, double _t56, double _t61, double _t63, double _t66, double _t67, double _t70, double _t72, double _t73, double _sp1, double _sp4, double _t76) {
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
        return lookAlong_lh_sd9f2f6ce_3_fma(_t118, _t119, _t120, _t121, java.lang.Math.fma(this.rX, _t121, this.rW * _t118) + java.lang.Math.fma(this.rY, _t119, -(this.rZ * _t120)), java.lang.Math.fma(this.rY, _t121, this.rZ * _t118) + java.lang.Math.fma(this.rW, _t120, -this.rX * _t119));
    }

    /** Piece 3 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_sd9f2f6ce_2_mulAdd(double dirZ, double _t12, double _t30, double _t39, double _t13, double _t40, double _t44, double _t48, double _t56, double _t61, double _t63, double _t66, double _t67, double _t70, double _t72, double _t73, double _sp1, double _sp4, double _t76) {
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
        return lookAlong_lh_sd9f2f6ce_3_mulAdd(_t118, _t119, _t120, _t121, this.rX * _t121 + this.rW * _t118 + (this.rY * _t119 - this.rZ * _t120), this.rY * _t121 + this.rZ * _t118 + (this.rW * _t120 - this.rX * _t119));
    }

    /** Piece 4 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_sd9f2f6ce_3_fma(double _t118, double _t119, double _t120, double _t121, double _sfx0, double _sfx1) {
        double _sfx2 = java.lang.Math.fma(this.rX, _t120, this.rW * _t119) + java.lang.Math.fma(this.rZ, _t121, -(this.rY * _t118));
        double _sfx3 = java.lang.Math.fma(this.rW, _t121, -this.rX * _t118) - java.lang.Math.fma(this.rY, _t120, this.rZ * _t119);
        double _sfx4 = java.lang.Math.fma(this.dX, _t121, this.dW * _t118) + java.lang.Math.fma(this.dY, _t119, -(this.dZ * _t120));
        double _sfx5 = java.lang.Math.fma(this.dY, _t121, this.dZ * _t118) + java.lang.Math.fma(this.dW, _t120, -this.dX * _t119);
        double _sfx6 = java.lang.Math.fma(this.dX, _t120, this.dW * _t119) + java.lang.Math.fma(this.dZ, _t121, -(this.dY * _t118));
        double _sfx7 = java.lang.Math.fma(this.dW, _t121, -this.dX * _t118) - java.lang.Math.fma(this.dY, _t120, this.dZ * _t119);
        return new DoubleDualQuat(_sfx0, _sfx1, _sfx2, _sfx3, _sfx4, _sfx5, _sfx6, _sfx7);
    }

    /** Piece 4 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_sd9f2f6ce_3_mulAdd(double _t118, double _t119, double _t120, double _t121, double _sfx0, double _sfx1) {
        double _el2 = this.rX * _t120 + this.rW * _t119 + (this.rZ * _t121 - this.rY * _t118);
        double _el3 = this.rW * _t121 - this.rX * _t118 - (this.rY * _t120 + this.rZ * _t119);
        double _el4 = this.dX * _t121 + this.dW * _t118 + (this.dY * _t119 - this.dZ * _t120);
        double _el5 = this.dY * _t121 + this.dZ * _t118 + (this.dW * _t120 - this.dX * _t119);
        double _el6 = this.dX * _t120 + this.dW * _t119 + (this.dZ * _t121 - this.dY * _t118);
        double _el7 = this.dW * _t121 - this.dX * _t118 - (this.dY * _t120 + this.dZ * _t119);
        return new DoubleDualQuat(_sfx0, _sfx1, _el2, _el3, _el4, _el5, _el6, _el7);
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleDualQuat lookAlong_lh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        return lookAlong_lh_degenerate_sc9fd6f9f_1_fma(_t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(-_t24, _t18, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleDualQuat lookAlong_lh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        return lookAlong_lh_degenerate_sc9fd6f9f_1_mulAdd(_t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, 1.0 - _t24 * _t18, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    /** Piece 2 of {@code lookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_degenerate_sc9fd6f9f_1_fma(double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return lookAlong_lh_degenerate_sc9fd6f9f_2_fma(_t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), java.lang.Math.fma(_t54, _t28, -(_t53 * _t27)), java.lang.Math.fma(_t53, _t26, -(_t56 * _t28)), java.lang.Math.fma(_t22, _t24, _t73), java.lang.Math.fma(_t22, _t24, -_t73), java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(_t24, _t18, 1.0)))), java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t54, _t28, java.lang.Math.fma(_t53, _t27, _t32))));
    }

    /** Piece 2 of {@code lookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_degenerate_sc9fd6f9f_1_mulAdd(double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return lookAlong_lh_degenerate_sc9fd6f9f_2_mulAdd(_t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t54 * _t28 - _t53 * _t27, _t53 * _t26 - _t56 * _t28, _t22 * _t24 + _t73, _t22 * _t24 - _t73, _t54 * _t28 + (_t52 * _t49 + (_t24 * _t18 + 1.0) - _t53 * _t27), _t52 * _t49 + (_t53 * _t27 + _t32 - _t54 * _t28));
    }

    /**
     * Piece 3 of {@code lookAlong_lh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_lh_degenerate_sc9fd6f9f_2_fma(double _t18, double _t24, double _t27, double _t28, double _t32, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t76, double _t77, double _t81, double _t83) {
        double _t84 = java.lang.Math.fma(_t24, _t18, java.lang.Math.fma(-_t54, _t28, java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t52, -_t49, 1.0))));
        double _t87 = java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t52, -_t49, _t32)));
        return lookAlong_lh_degenerate_sc9fd6f9f_3_fma(_t18, _t24, _t28, _t49, _t52, _t54, _t57, _t59, _t69, _t76, _t77, _t81, _t83, _t84, 0.5 / java.lang.Math.sqrt(_t81), 0.5 / java.lang.Math.sqrt(_t83), _t87, 0.5 / java.lang.Math.sqrt(_t84), 0.5 / java.lang.Math.sqrt(_t87), java.lang.Math.fma(_t52, _t50, _t72), java.lang.Math.fma(-_t52, _t50, _t72));
    }

    /**
     * Piece 3 of {@code lookAlong_lh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_lh_degenerate_sc9fd6f9f_2_mulAdd(double _t18, double _t24, double _t27, double _t28, double _t32, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t76, double _t77, double _t81, double _t83) {
        double _t84 = _t24 * _t18 + (_t53 * _t27 + (1.0 - _t52 * _t49) - _t54 * _t28);
        double _t87 = _t54 * _t28 + (_t32 - _t52 * _t49 - _t53 * _t27);
        return lookAlong_lh_degenerate_sc9fd6f9f_3_mulAdd(_t18, _t24, _t28, _t49, _t52, _t54, _t57, _t59, _t69, _t76, _t77, _t81, _t83, _t84, 0.5 / java.lang.Math.sqrt(_t81), 0.5 / java.lang.Math.sqrt(_t83), _t87, 0.5 / java.lang.Math.sqrt(_t84), 0.5 / java.lang.Math.sqrt(_t87), _t52 * _t50 + _t72, _t72 - _t52 * _t50);
    }

    /**
     * Piece 4 of {@code lookAlong_lh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_lh_degenerate_sc9fd6f9f_3_fma(double _t18, double _t24, double _t28, double _t49, double _t52, double _t54, double _t57, double _t59, double _t69, double _t76, double _t77, double _t81, double _t83, double _t84, double _sp0, double _sp3, double _t87, double _sp2, double _sp1, double _t97, double _t98) {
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
        return lookAlong_lh_degenerate_sc9fd6f9f_4_fma(_t131, _t132, _t133, _t134, java.lang.Math.fma(this.rX, _t134, this.rW * _t131) + java.lang.Math.fma(this.rY, _t132, -(this.rZ * _t133)), java.lang.Math.fma(this.rY, _t134, this.rZ * _t131) + java.lang.Math.fma(this.rW, _t133, -this.rX * _t132), java.lang.Math.fma(this.rX, _t133, this.rW * _t132) + java.lang.Math.fma(this.rZ, _t134, -(this.rY * _t131)));
    }

    /**
     * Piece 4 of {@code lookAlong_lh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_lh_degenerate_sc9fd6f9f_3_mulAdd(double _t18, double _t24, double _t28, double _t49, double _t52, double _t54, double _t57, double _t59, double _t69, double _t76, double _t77, double _t81, double _t83, double _t84, double _sp0, double _sp3, double _t87, double _sp2, double _sp1, double _t97, double _t98) {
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
        return lookAlong_lh_degenerate_sc9fd6f9f_4_mulAdd(_t131, _t132, _t133, _t134, this.rX * _t134 + this.rW * _t131 + (this.rY * _t132 - this.rZ * _t133), this.rY * _t134 + this.rZ * _t131 + (this.rW * _t133 - this.rX * _t132), this.rX * _t133 + this.rW * _t132 + (this.rZ * _t134 - this.rY * _t131));
    }

    /**
     * Piece 5 of {@code lookAlong_lh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_lh_degenerate_sc9fd6f9f_4_fma(double _t131, double _t132, double _t133, double _t134, double _sfx0, double _sfx1, double _sfx2) {
        double _sfx3 = java.lang.Math.fma(this.rW, _t134, -this.rX * _t131) - java.lang.Math.fma(this.rY, _t133, this.rZ * _t132);
        double _sfx4 = java.lang.Math.fma(this.dX, _t134, this.dW * _t131) + java.lang.Math.fma(this.dY, _t132, -(this.dZ * _t133));
        double _sfx5 = java.lang.Math.fma(this.dY, _t134, this.dZ * _t131) + java.lang.Math.fma(this.dW, _t133, -this.dX * _t132);
        double _sfx6 = java.lang.Math.fma(this.dX, _t133, this.dW * _t132) + java.lang.Math.fma(this.dZ, _t134, -(this.dY * _t131));
        double _sfx7 = java.lang.Math.fma(this.dW, _t134, -this.dX * _t131) - java.lang.Math.fma(this.dY, _t133, this.dZ * _t132);
        return new DoubleDualQuat(_sfx0, _sfx1, _sfx2, _sfx3, _sfx4, _sfx5, _sfx6, _sfx7);
    }

    /**
     * Piece 5 of {@code lookAlong_lh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_lh_degenerate_sc9fd6f9f_4_mulAdd(double _t131, double _t132, double _t133, double _t134, double _sfx0, double _sfx1, double _sfx2) {
        double _el3 = this.rW * _t134 - this.rX * _t131 - (this.rY * _t133 + this.rZ * _t132);
        double _el4 = this.dX * _t134 + this.dW * _t131 + (this.dY * _t132 - this.dZ * _t133);
        double _el5 = this.dY * _t134 + this.dZ * _t131 + (this.dW * _t133 - this.dX * _t132);
        double _el6 = this.dX * _t133 + this.dW * _t132 + (this.dZ * _t134 - this.dY * _t131);
        double _el7 = this.dW * _t134 - this.dX * _t131 - (this.dY * _t133 + this.dZ * _t132);
        return new DoubleDualQuat(_sfx0, _sfx1, _sfx2, _el3, _el4, _el5, _el6, _el7);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_rh_fma(Double3 dir, Double3 up) {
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
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t31 = java.lang.Math.fma(dirY, _t22, -(dirZ * _t23));
        double _t32 = java.lang.Math.fma(dirX, _t23, -(dirY * _t24));
        double _t33 = java.lang.Math.fma(dirZ, _t24, -dirX * _t22);
        double _t36 = java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33));
        if (!(_t36 > java.lang.Math.fma(java.lang.Math.fma(_t8, _t8, _t36), 1.0097419586828951E-28, 2.2250738585072014E-308) && _t36 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_rh_sbfc82748_1_fma(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t7), _t31, _t32, _t33, 1.0 / java.lang.Math.sqrt(_t36), -dirZ);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_rh_mulAdd(Double3 dir, Double3 up) {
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
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upY - dirY * _sp0;
        double _t24 = upX - dirX * _sp0;
        double _t31 = dirY * _t22 - dirZ * _t23;
        double _t32 = dirX * _t23 - dirY * _t24;
        double _t33 = dirZ * _t24 - dirX * _t22;
        double _t36 = _t32 * _t32 + (_t31 * _t31 + _t33 * _t33);
        if (!(_t36 > (_t8 * _t8 + _t36) * 1.0097419586828951E-28 + 2.2250738585072014E-308 && _t36 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_rh_sbfc82748_1_mulAdd(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t7), _t31, _t32, _t33, 1.0 / java.lang.Math.sqrt(_t36), -dirZ);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_rh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t31 = java.lang.Math.fma(dirY, _t22, -(dirZ * _t23));
        double _t32 = java.lang.Math.fma(dirX, _t23, -(dirY * _t24));
        double _t33 = java.lang.Math.fma(dirZ, _t24, -dirX * _t22);
        double _t36 = java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33));
        if (!(_t36 > java.lang.Math.fma(java.lang.Math.fma(_t8, _t8, _t36), 1.0097419586828951E-28, 2.2250738585072014E-308) && _t36 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_rh_sbfc82748_1_fma(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t7), _t31, _t32, _t33, 1.0 / java.lang.Math.sqrt(_t36), -dirZ);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_rh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upY - dirY * _sp0;
        double _t24 = upX - dirX * _sp0;
        double _t31 = dirY * _t22 - dirZ * _t23;
        double _t32 = dirX * _t23 - dirY * _t24;
        double _t33 = dirZ * _t24 - dirX * _t22;
        double _t36 = _t32 * _t32 + (_t31 * _t31 + _t33 * _t33);
        if (!(_t36 > (_t8 * _t8 + _t36) * 1.0097419586828951E-28 + 2.2250738585072014E-308 && _t36 < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        return lookAlong_rh_sbfc82748_1_mulAdd(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t7), _t31, _t32, _t33, 1.0 / java.lang.Math.sqrt(_t36), -dirZ);
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_rh_sbfc82748_1_fma(double dirX, double dirY, double dirZ, double _t13, double _t31, double _t32, double _t33, double _t40, double _t0) {
        double _t14 = dirX * _t13;
        double _t15 = dirZ * _t13;
        double _t16 = dirY * _t13;
        double _t17 = java.lang.Math.fma(dirZ, _t13, 1.0);
        double _t41 = _t32 * _t40;
        double _t42 = _t31 * _t40;
        double _t43 = _t33 * _t40;
        double _t58 = java.lang.Math.fma(_t16, _t42, -_t14 * _t43);
        double _t59 = java.lang.Math.fma(_t15, _t43, -_t16 * _t41);
        double _t71 = java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, _t17)));
        double _t74 = java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(-_t31, _t40, _t17)));
        return lookAlong_rh_sbfc82748_2_fma(_t13, _t31, _t40, _t0, _t15, _t42, java.lang.Math.fma(dirX, _t13, _t41), java.lang.Math.fma(_t32, _t40, -_t14), java.lang.Math.fma(_t14, _t41, -_t15 * _t42), java.lang.Math.fma(-dirY, _t13, _t58), -_t16 - _t58, java.lang.Math.fma(_t33, _t40, _t59), java.lang.Math.fma(-_t33, _t40, _t59), _t71, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t0, _t13, 1.0)))), 0.5 / java.lang.Math.sqrt(_t71), _t74, 0.5 / java.lang.Math.sqrt(_t74), java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, java.lang.Math.fma(-_t31, _t40, 1.0)))));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_rh_sbfc82748_1_mulAdd(double dirX, double dirY, double dirZ, double _t13, double _t31, double _t32, double _t33, double _t40, double _t0) {
        double _t14 = dirX * _t13;
        double _t15 = dirZ * _t13;
        double _t16 = dirY * _t13;
        double _t17 = dirZ * _t13 + 1.0;
        double _t41 = _t32 * _t40;
        double _t42 = _t31 * _t40;
        double _t43 = _t33 * _t40;
        double _t58 = _t16 * _t42 - _t14 * _t43;
        double _t59 = _t15 * _t43 - _t16 * _t41;
        double _t71 = _t31 * _t40 + (_t15 * _t42 + _t17 - _t14 * _t41);
        double _t74 = _t14 * _t41 + (_t17 - _t31 * _t40 - _t15 * _t42);
        return lookAlong_rh_sbfc82748_2_mulAdd(_t13, _t31, _t40, _t0, _t15, _t42, dirX * _t13 + _t41, _t32 * _t40 - _t14, _t14 * _t41 - _t15 * _t42, _t58 - dirY * _t13, -_t16 - _t58, _t33 * _t40 + _t59, _t59 - _t33 * _t40, _t71, _t14 * _t41 + (_t31 * _t40 + (_t0 * _t13 + 1.0) - _t15 * _t42), 0.5 / java.lang.Math.sqrt(_t71), _t74, 0.5 / java.lang.Math.sqrt(_t74), _t0 * _t13 + (_t15 * _t42 + (1.0 - _t31 * _t40) - _t14 * _t41));
    }

    /** Piece 3 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_rh_sbfc82748_2_fma(double _t13, double _t31, double _t40, double _t0, double _t15, double _t42, double _t45, double _t49, double _t57, double _t63, double _t65, double _t67, double _t68, double _t71, double _t72, double _sp2, double _t74, double _sp4, double _t78) {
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
        return lookAlong_rh_sbfc82748_3_fma(_t119, _t120, _t121, _t122, java.lang.Math.fma(this.rX, _t120, this.rW * _t121) + java.lang.Math.fma(this.rY, _t122, -(this.rZ * _t119)), java.lang.Math.fma(this.rY, _t120, this.rZ * _t121) + java.lang.Math.fma(this.rW, _t119, -this.rX * _t122));
    }

    /** Piece 3 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_rh_sbfc82748_2_mulAdd(double _t13, double _t31, double _t40, double _t0, double _t15, double _t42, double _t45, double _t49, double _t57, double _t63, double _t65, double _t67, double _t68, double _t71, double _t72, double _sp2, double _t74, double _sp4, double _t78) {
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
        return lookAlong_rh_sbfc82748_3_mulAdd(_t119, _t120, _t121, _t122, this.rX * _t120 + this.rW * _t121 + (this.rY * _t122 - this.rZ * _t119), this.rY * _t120 + this.rZ * _t121 + (this.rW * _t119 - this.rX * _t122));
    }

    /** Piece 4 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_rh_sbfc82748_3_fma(double _t119, double _t120, double _t121, double _t122, double _sfx0, double _sfx1) {
        double _sfx2 = java.lang.Math.fma(this.rX, _t119, this.rW * _t122) + java.lang.Math.fma(this.rZ, _t120, -(this.rY * _t121));
        double _sfx3 = java.lang.Math.fma(this.rW, _t120, -this.rX * _t121) - java.lang.Math.fma(this.rY, _t119, this.rZ * _t122);
        double _sfx4 = java.lang.Math.fma(this.dX, _t120, this.dW * _t121) + java.lang.Math.fma(this.dY, _t122, -(this.dZ * _t119));
        double _sfx5 = java.lang.Math.fma(this.dY, _t120, this.dZ * _t121) + java.lang.Math.fma(this.dW, _t119, -this.dX * _t122);
        double _sfx6 = java.lang.Math.fma(this.dX, _t119, this.dW * _t122) + java.lang.Math.fma(this.dZ, _t120, -(this.dY * _t121));
        double _sfx7 = java.lang.Math.fma(this.dW, _t120, -this.dX * _t121) - java.lang.Math.fma(this.dY, _t119, this.dZ * _t122);
        return new DoubleDualQuat(_sfx0, _sfx1, _sfx2, _sfx3, _sfx4, _sfx5, _sfx6, _sfx7);
    }

    /** Piece 4 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_rh_sbfc82748_3_mulAdd(double _t119, double _t120, double _t121, double _t122, double _sfx0, double _sfx1) {
        double _el2 = this.rX * _t119 + this.rW * _t122 + (this.rZ * _t120 - this.rY * _t121);
        double _el3 = this.rW * _t120 - this.rX * _t121 - (this.rY * _t119 + this.rZ * _t122);
        double _el4 = this.dX * _t120 + this.dW * _t121 + (this.dY * _t122 - this.dZ * _t119);
        double _el5 = this.dY * _t120 + this.dZ * _t121 + (this.dW * _t119 - this.dX * _t122);
        double _el6 = this.dX * _t119 + this.dW * _t122 + (this.dZ * _t120 - this.dY * _t121);
        double _el7 = this.dW * _t120 - this.dX * _t121 - (this.dY * _t119 + this.dZ * _t122);
        return new DoubleDualQuat(_sfx0, _sfx1, _el2, _el3, _el4, _el5, _el6, _el7);
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleDualQuat lookAlong_rh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        return lookAlong_rh_degenerate_s50196d65_1_fma(_t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(_t18, _t24, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleDualQuat lookAlong_rh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        return lookAlong_rh_degenerate_s50196d65_1_mulAdd(_t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, _t18 * _t24 + 1.0, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    /** Piece 2 of {@code lookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_rh_degenerate_s50196d65_1_fma(double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return lookAlong_rh_degenerate_s50196d65_2_fma(_t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), java.lang.Math.fma(_t53, _t27, _t54 * -_t28), java.lang.Math.fma(_t56, _t28, _t53 * -_t26), java.lang.Math.fma(_t20, -_t24, _t73), -_t26 - _t73, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t54, _t28, _t31))), java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t54, -_t28, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t18, _t24, 1.0)))));
    }

    /** Piece 2 of {@code lookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_rh_degenerate_s50196d65_1_mulAdd(double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return lookAlong_rh_degenerate_s50196d65_2_mulAdd(_t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t53 * _t27 - _t54 * _t28, _t56 * _t28 - _t53 * _t26, _t73 - _t20 * _t24, -_t26 - _t73, _t52 * _t49 + (_t54 * _t28 + _t31 - _t53 * _t27), _t53 * _t27 + (_t52 * _t49 + (1.0 - _t18 * _t24) - _t54 * _t28));
    }

    /**
     * Piece 3 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_rh_degenerate_s50196d65_2_fma(double _t18, double _t24, double _t27, double _t28, double _t31, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t76, double _t77, double _t81, double _t82) {
        double _t84 = java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t54, -_t28, java.lang.Math.fma(_t52, -_t49, _t31)));
        double _t88 = java.lang.Math.fma(-_t18, _t24, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(_t52, -_t49, 1.0))));
        return lookAlong_rh_degenerate_s50196d65_3_fma(_t18, _t24, _t28, _t49, _t52, _t54, _t57, _t59, _t69, _t76, _t77, _t81, _t82, 0.5 / java.lang.Math.sqrt(_t81), _t84, 0.5 / java.lang.Math.sqrt(_t84), _t88, 0.5 / java.lang.Math.sqrt(_t82), 0.5 / java.lang.Math.sqrt(_t88), java.lang.Math.fma(_t52, _t50, _t72), java.lang.Math.fma(-_t52, _t50, _t72));
    }

    /**
     * Piece 3 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_rh_degenerate_s50196d65_2_mulAdd(double _t18, double _t24, double _t27, double _t28, double _t31, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t76, double _t77, double _t81, double _t82) {
        double _t84 = _t53 * _t27 + (_t31 - _t52 * _t49 - _t54 * _t28);
        double _t88 = _t54 * _t28 + (1.0 - _t52 * _t49) - _t53 * _t27 - _t18 * _t24;
        return lookAlong_rh_degenerate_s50196d65_3_mulAdd(_t18, _t24, _t28, _t49, _t52, _t54, _t57, _t59, _t69, _t76, _t77, _t81, _t82, 0.5 / java.lang.Math.sqrt(_t81), _t84, 0.5 / java.lang.Math.sqrt(_t84), _t88, 0.5 / java.lang.Math.sqrt(_t82), 0.5 / java.lang.Math.sqrt(_t88), _t52 * _t50 + _t72, _t72 - _t52 * _t50);
    }

    /**
     * Piece 4 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_rh_degenerate_s50196d65_3_fma(double _t18, double _t24, double _t28, double _t49, double _t52, double _t54, double _t57, double _t59, double _t69, double _t76, double _t77, double _t81, double _t82, double _sp1, double _t84, double _sp3, double _t88, double _sp0, double _sp2, double _t97, double _t98) {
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
        return lookAlong_rh_degenerate_s50196d65_4_fma(_t131, _t132, _t133, _t134, java.lang.Math.fma(this.rX, _t132, this.rW * _t133) + java.lang.Math.fma(this.rY, _t134, -(this.rZ * _t131)), java.lang.Math.fma(this.rY, _t132, this.rZ * _t133) + java.lang.Math.fma(this.rW, _t131, -this.rX * _t134), java.lang.Math.fma(this.rX, _t131, this.rW * _t134) + java.lang.Math.fma(this.rZ, _t132, -(this.rY * _t133)));
    }

    /**
     * Piece 4 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_rh_degenerate_s50196d65_3_mulAdd(double _t18, double _t24, double _t28, double _t49, double _t52, double _t54, double _t57, double _t59, double _t69, double _t76, double _t77, double _t81, double _t82, double _sp1, double _t84, double _sp3, double _t88, double _sp0, double _sp2, double _t97, double _t98) {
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
        return lookAlong_rh_degenerate_s50196d65_4_mulAdd(_t131, _t132, _t133, _t134, this.rX * _t132 + this.rW * _t133 + (this.rY * _t134 - this.rZ * _t131), this.rY * _t132 + this.rZ * _t133 + (this.rW * _t131 - this.rX * _t134), this.rX * _t131 + this.rW * _t134 + (this.rZ * _t132 - this.rY * _t133));
    }

    /**
     * Piece 5 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_rh_degenerate_s50196d65_4_fma(double _t131, double _t132, double _t133, double _t134, double _sfx0, double _sfx1, double _sfx2) {
        double _sfx3 = java.lang.Math.fma(this.rW, _t132, -this.rX * _t133) - java.lang.Math.fma(this.rY, _t131, this.rZ * _t134);
        double _sfx4 = java.lang.Math.fma(this.dX, _t132, this.dW * _t133) + java.lang.Math.fma(this.dY, _t134, -(this.dZ * _t131));
        double _sfx5 = java.lang.Math.fma(this.dY, _t132, this.dZ * _t133) + java.lang.Math.fma(this.dW, _t131, -this.dX * _t134);
        double _sfx6 = java.lang.Math.fma(this.dX, _t131, this.dW * _t134) + java.lang.Math.fma(this.dZ, _t132, -(this.dY * _t133));
        double _sfx7 = java.lang.Math.fma(this.dW, _t132, -this.dX * _t133) - java.lang.Math.fma(this.dY, _t131, this.dZ * _t134);
        return new DoubleDualQuat(_sfx0, _sfx1, _sfx2, _sfx3, _sfx4, _sfx5, _sfx6, _sfx7);
    }

    /**
     * Piece 5 of {@code lookAlong_rh_degenerate}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_rh_degenerate_s50196d65_4_mulAdd(double _t131, double _t132, double _t133, double _t134, double _sfx0, double _sfx1, double _sfx2) {
        double _el3 = this.rW * _t132 - this.rX * _t133 - (this.rY * _t131 + this.rZ * _t134);
        double _el4 = this.dX * _t132 + this.dW * _t133 + (this.dY * _t134 - this.dZ * _t131);
        double _el5 = this.dY * _t132 + this.dZ * _t133 + (this.dW * _t131 - this.dX * _t134);
        double _el6 = this.dX * _t131 + this.dW * _t134 + (this.dZ * _t132 - this.dY * _t133);
        double _el7 = this.dW * _t132 - this.dX * _t133 - (this.dY * _t131 + this.dZ * _t134);
        return new DoubleDualQuat(_sfx0, _sfx1, _sfx2, _el3, _el4, _el5, _el6, _el7);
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
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat lookAlong(Double3 dir, Double3 up, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_lh_fma(dir, up) : lookAlong_lh_mulAdd(dir, up); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dir, up) : lookAlong_rh_mulAdd(dir, up); }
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
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat lookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_lh_fma(dirX, dirY, dirZ, upX, upY, upZ) : lookAlong_lh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ) : lookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ); }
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
     * Uses {@link Handedness#RIGHT_HANDED} for {@code handedness}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dir the direction to look along, i.e. the direction mapped to {@code -z}
     *        (right-handed) or {@code +z} (left-handed)
     * @param up the direction of "up"
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat lookAlong(Double3 dir, Double3 up) { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dir, up) : lookAlong_rh_mulAdd(dir, up); }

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
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat lookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ) : lookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ); }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_lh_fma(Double3 dir, Double3 up, double epsilon) {
        double dirX = dir.x();
        double dirY = dir.y();
        double dirZ = dir.z();
        double upX = up.x();
        double upY = up.y();
        double upZ = up.z();
        double[] _bundle0 = lookAlong_lh_s9084cd75_1_fma(dirX, dirY, dirZ, upX, upY, upZ);
        if (!(_bundle0[0] > 2.2250738585072014E-308 && _bundle0[0] < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double[] _bundle1 = lookAlong_lh_s9084cd75_2_fma(dirX, dirY, dirZ, upX, upY, upZ, _bundle0[2]);
        if (!(_bundle1[3] > java.lang.Math.fma(epsilon + 5.048709793414476E-29, java.lang.Math.fma(_bundle0[1], _bundle0[1], _bundle1[3]), 2.2250738585072014E-308))) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t12 = 1.0 / java.lang.Math.sqrt(_bundle0[0]);
        double _t39 = 1.0 / java.lang.Math.sqrt(_bundle1[3]);
        double _t14 = dirX * _t12;
        double _t41 = _bundle1[1] * _t39;
        return lookAlong_lh_s9084cd75_5_fma(dirY, dirZ, _bundle1, _t12, _t39, -dirZ, dirZ * _t12, _t14, dirY * _t12, _bundle1[0] * _t39, _t41, _bundle1[2] * _t39, java.lang.Math.fma(-_bundle1[0], _t39, 1.0), java.lang.Math.fma(dirX, _t12, _t41), java.lang.Math.fma(_bundle1[1], _t39, -_t14));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_lh_mulAdd(Double3 dir, Double3 up, double epsilon) {
        double dirX = dir.x();
        double dirY = dir.y();
        double dirZ = dir.z();
        double upX = up.x();
        double upY = up.y();
        double upZ = up.z();
        double[] _bundle0 = lookAlong_lh_s9084cd75_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        if (!(_bundle0[0] > 2.2250738585072014E-308 && _bundle0[0] < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double[] _bundle1 = lookAlong_lh_s9084cd75_2_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, _bundle0[2]);
        if (!(_bundle1[3] > (epsilon + 5.048709793414476E-29) * (_bundle0[1] * _bundle0[1] + _bundle1[3]) + 2.2250738585072014E-308)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t12 = 1.0 / java.lang.Math.sqrt(_bundle0[0]);
        double _t39 = 1.0 / java.lang.Math.sqrt(_bundle1[3]);
        double _t14 = dirX * _t12;
        double _t41 = _bundle1[1] * _t39;
        return lookAlong_lh_s9084cd75_5_mulAdd(dirY, dirZ, _bundle1, _t12, _t39, -dirZ, dirZ * _t12, _t14, dirY * _t12, _bundle1[0] * _t39, _t41, _bundle1[2] * _t39, 1.0 - _bundle1[0] * _t39, dirX * _t12 + _t41, _bundle1[1] * _t39 - _t14);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_lh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double[] _bundle0 = lookAlong_lh_s9084cd75_1_fma(dirX, dirY, dirZ, upX, upY, upZ);
        if (!(_bundle0[0] > 2.2250738585072014E-308 && _bundle0[0] < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double[] _bundle1 = lookAlong_lh_s9084cd75_2_fma(dirX, dirY, dirZ, upX, upY, upZ, _bundle0[2]);
        if (!(_bundle1[3] > java.lang.Math.fma(epsilon + 5.048709793414476E-29, java.lang.Math.fma(_bundle0[1], _bundle0[1], _bundle1[3]), 2.2250738585072014E-308))) return lookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t12 = 1.0 / java.lang.Math.sqrt(_bundle0[0]);
        double _t39 = 1.0 / java.lang.Math.sqrt(_bundle1[3]);
        double _t14 = dirX * _t12;
        double _t41 = _bundle1[1] * _t39;
        return lookAlong_lh_s9084cd75_5_fma(dirY, dirZ, _bundle1, _t12, _t39, -dirZ, dirZ * _t12, _t14, dirY * _t12, _bundle1[0] * _t39, _t41, _bundle1[2] * _t39, java.lang.Math.fma(-_bundle1[0], _t39, 1.0), java.lang.Math.fma(dirX, _t12, _t41), java.lang.Math.fma(_bundle1[1], _t39, -_t14));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.LEFT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_lh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double[] _bundle0 = lookAlong_lh_s9084cd75_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        if (!(_bundle0[0] > 2.2250738585072014E-308 && _bundle0[0] < Double.POSITIVE_INFINITY)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double[] _bundle1 = lookAlong_lh_s9084cd75_2_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, _bundle0[2]);
        if (!(_bundle1[3] > (epsilon + 5.048709793414476E-29) * (_bundle0[1] * _bundle0[1] + _bundle1[3]) + 2.2250738585072014E-308)) return lookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t12 = 1.0 / java.lang.Math.sqrt(_bundle0[0]);
        double _t39 = 1.0 / java.lang.Math.sqrt(_bundle1[3]);
        double _t14 = dirX * _t12;
        double _t41 = _bundle1[1] * _t39;
        return lookAlong_lh_s9084cd75_5_mulAdd(dirY, dirZ, _bundle1, _t12, _t39, -dirZ, dirZ * _t12, _t14, dirY * _t12, _bundle1[0] * _t39, _t41, _bundle1[2] * _t39, 1.0 - _bundle1[0] * _t39, dirX * _t12 + _t41, _bundle1[1] * _t39 - _t14);
    }

    /**
     * Part 1 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical private
     * paths of {@code lookAlong}; reached only through it.
     */
    private double[] lookAlong_lh_s9084cd75_1_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t6 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t7 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        return new double[] {_t6, _t7, _t7 / _t6};
    }

    /**
     * Part 1 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical private
     * paths of {@code lookAlong}; reached only through it.
     */
    private double[] lookAlong_lh_s9084cd75_1_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
        double _t6 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t7 = dirZ * upZ + (dirX * upX + dirY * upY);
        return new double[] {_t6, _t7, _t7 / _t6};
    }

    /** Part 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private double[] lookAlong_lh_s9084cd75_2_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double _sp0) {
        double _t21 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t30 = java.lang.Math.fma(dirZ, _t21, -dirY * _t22);
        double _t31 = java.lang.Math.fma(dirY, _t23, -(dirX * _t21));
        double _t32 = java.lang.Math.fma(dirX, _t22, -(dirZ * _t23));
        return new double[] {_t30, _t31, _t32, java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30))};
    }

    /** Part 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private double[] lookAlong_lh_s9084cd75_2_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double _sp0) {
        double _t21 = upY - dirY * _sp0;
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upX - dirX * _sp0;
        double _t30 = dirZ * _t21 - dirY * _t22;
        double _t31 = dirY * _t23 - dirX * _t21;
        double _t32 = dirX * _t22 - dirZ * _t23;
        return new double[] {_t30, _t31, _t32, _t31 * _t31 + (_t32 * _t32 + _t30 * _t30)};
    }

    /**
     * Part 3 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical private
     * paths of {@code lookAlong}; reached only through it.
     */
    private double[] lookAlong_lh_s9084cd75_3_fma(double _t121, double _t118, double _t119, double _t120) {
        double _sfx0 = java.lang.Math.fma(this.rX, _t121, this.rW * _t118) + java.lang.Math.fma(this.rY, _t119, -(this.rZ * _t120));
        double _sfx1 = java.lang.Math.fma(this.rY, _t121, this.rZ * _t118) + java.lang.Math.fma(this.rW, _t120, -this.rX * _t119);
        return new double[] {_sfx0, _sfx1};
    }

    /**
     * Part 4 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical private
     * paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_lh_s9084cd75_4_fma(double _t120, double _t119, double _t121, double _t118, double[] _bundle2) {
        double _sfx2 = java.lang.Math.fma(this.rX, _t120, this.rW * _t119) + java.lang.Math.fma(this.rZ, _t121, -(this.rY * _t118));
        double _sfx3 = java.lang.Math.fma(this.rW, _t121, -this.rX * _t118) - java.lang.Math.fma(this.rY, _t120, this.rZ * _t119);
        double _sfx4 = java.lang.Math.fma(this.dX, _t121, this.dW * _t118) + java.lang.Math.fma(this.dY, _t119, -(this.dZ * _t120));
        double _sfx5 = java.lang.Math.fma(this.dY, _t121, this.dZ * _t118) + java.lang.Math.fma(this.dW, _t120, -this.dX * _t119);
        double _sfx6 = java.lang.Math.fma(this.dX, _t120, this.dW * _t119) + java.lang.Math.fma(this.dZ, _t121, -(this.dY * _t118));
        double _sfx7 = java.lang.Math.fma(this.dW, _t121, -this.dX * _t118) - java.lang.Math.fma(this.dY, _t120, this.dZ * _t119);
        return new DoubleDualQuat(_bundle2[0], _bundle2[1], _sfx2, _sfx3, _sfx4, _sfx5, _sfx6, _sfx7);
    }

    /**
     * Part 4 of {@code lookAlong_lh}, split to fit the inline budget. Shared by 2 identical private
     * paths of {@code lookAlong}; reached only through it.
     */
    private DoubleDualQuat lookAlong_lh_s9084cd75_4_mulAdd(double _t120, double _t119, double _t121, double _t118, double[] _bundle2) {
        double _el2 = this.rX * _t120 + this.rW * _t119 + (this.rZ * _t121 - this.rY * _t118);
        double _el3 = this.rW * _t121 - this.rX * _t118 - (this.rY * _t120 + this.rZ * _t119);
        double _el4 = this.dX * _t121 + this.dW * _t118 + (this.dY * _t119 - this.dZ * _t120);
        double _el5 = this.dY * _t121 + this.dZ * _t118 + (this.dW * _t120 - this.dX * _t119);
        double _el6 = this.dX * _t120 + this.dW * _t119 + (this.dZ * _t121 - this.dY * _t118);
        double _el7 = this.dW * _t121 - this.dX * _t118 - (this.dY * _t120 + this.dZ * _t119);
        return new DoubleDualQuat(_bundle2[0], _bundle2[1], _el2, _el3, _el4, _el5, _el6, _el7);
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_s9084cd75_5_fma(double dirY, double dirZ, double[] _bundle1, double _t12, double _t39, double _t1, double _t13, double _t14, double _t15, double _t40, double _t41, double _t42, double _t43, double _t44, double _t48) {
        double _t58 = java.lang.Math.fma(_t14, _t42, -(_t15 * _t40));
        double _t59 = java.lang.Math.fma(_t15, _t41, -(_t13 * _t42));
        double _t70 = java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_bundle1[0], _t39, java.lang.Math.fma(dirZ, _t12, 1.0))));
        double _t72 = java.lang.Math.fma(_bundle1[0], _t39, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(_t1, _t12, 1.0))));
        double _t73 = java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, _t43)));
        double _t76 = java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t1, _t12, _t43)));
        return lookAlong_lh_s9084cd75_6_fma(dirZ, _bundle1, _t12, _t39, _t13, _t40, _t44, _t48, java.lang.Math.fma(_t13, _t40, -(_t14 * _t41)), java.lang.Math.fma(dirY, _t12, _t58), java.lang.Math.fma(dirY, _t12, -_t58), java.lang.Math.fma(_bundle1[2], _t39, _t59), java.lang.Math.fma(-_bundle1[2], _t39, _t59), _t70, _t72, _t73, 0.5 / java.lang.Math.sqrt(_t70), 0.5 / java.lang.Math.sqrt(_t72), _t76, 0.5 / java.lang.Math.sqrt(_t73), 0.5 / java.lang.Math.sqrt(_t76));
    }

    /** Piece 2 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_s9084cd75_5_mulAdd(double dirY, double dirZ, double[] _bundle1, double _t12, double _t39, double _t1, double _t13, double _t14, double _t15, double _t40, double _t41, double _t42, double _t43, double _t44, double _t48) {
        double _t58 = _t14 * _t42 - _t15 * _t40;
        double _t59 = _t15 * _t41 - _t13 * _t42;
        double _t70 = _t13 * _t40 + (_bundle1[0] * _t39 + (dirZ * _t12 + 1.0) - _t14 * _t41);
        double _t72 = _bundle1[0] * _t39 + (_t14 * _t41 + (_t1 * _t12 + 1.0) - _t13 * _t40);
        double _t73 = dirZ * _t12 + (_t14 * _t41 + _t43 - _t13 * _t40);
        double _t76 = _t13 * _t40 + (_t1 * _t12 + _t43 - _t14 * _t41);
        return lookAlong_lh_s9084cd75_6_mulAdd(dirZ, _bundle1, _t12, _t39, _t13, _t40, _t44, _t48, _t13 * _t40 - _t14 * _t41, dirY * _t12 + _t58, dirY * _t12 - _t58, _bundle1[2] * _t39 + _t59, _t59 - _bundle1[2] * _t39, _t70, _t72, _t73, 0.5 / java.lang.Math.sqrt(_t70), 0.5 / java.lang.Math.sqrt(_t72), _t76, 0.5 / java.lang.Math.sqrt(_t73), 0.5 / java.lang.Math.sqrt(_t76));
    }

    /** Piece 3 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_s9084cd75_6_fma(double dirZ, double[] _bundle1, double _t12, double _t39, double _t13, double _t40, double _t44, double _t48, double _t56, double _t61, double _t63, double _t66, double _t67, double _t70, double _t72, double _t73, double _sp1, double _sp4, double _t76, double _sp3, double _sp2) {
        double _t118, _t119, _t120, _t121;
        if (java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(_bundle1[0], _t39, _t56)) > 0.0) {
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
        double[] _bundle2 = lookAlong_lh_s9084cd75_3_fma(_t121, _t118, _t119, _t120);
        return lookAlong_lh_s9084cd75_4_fma(_t120, _t119, _t121, _t118, _bundle2);
    }

    /** Piece 3 of {@code lookAlong_lh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_s9084cd75_6_mulAdd(double dirZ, double[] _bundle1, double _t12, double _t39, double _t13, double _t40, double _t44, double _t48, double _t56, double _t61, double _t63, double _t66, double _t67, double _t70, double _t72, double _t73, double _sp1, double _sp4, double _t76, double _sp3, double _sp2) {
        double _t118, _t119, _t120, _t121;
        if (dirZ * _t12 + (_bundle1[0] * _t39 + _t56) > 0.0) {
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
        double[] _bundle2 = new double[] {this.rX * _t121 + this.rW * _t118 + (this.rY * _t119 - this.rZ * _t120), this.rY * _t121 + this.rZ * _t118 + (this.rW * _t120 - this.rX * _t119)};
        return lookAlong_lh_s9084cd75_4_mulAdd(_t120, _t119, _t121, _t118, _bundle2);
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleDualQuat lookAlong_lh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        return lookAlong_lh_degenerate_s18e2215c_1_fma(epsilon, _t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(-_t24, _t18, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleDualQuat lookAlong_lh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        return lookAlong_lh_degenerate_s18e2215c_1_mulAdd(epsilon, _t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, 1.0 - _t24 * _t18, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    /** Piece 2 of {@code lookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_degenerate_s18e2215c_1_fma(double epsilon, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return lookAlong_lh_degenerate_sc9fd6f9f_2_fma(_t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), java.lang.Math.fma(_t54, _t28, -(_t53 * _t27)), java.lang.Math.fma(_t53, _t26, -(_t56 * _t28)), java.lang.Math.fma(_t22, _t24, _t73), java.lang.Math.fma(_t22, _t24, -_t73), java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(_t24, _t18, 1.0)))), java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t54, _t28, java.lang.Math.fma(_t53, _t27, _t32))));
    }

    /** Piece 2 of {@code lookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_lh_degenerate_s18e2215c_1_mulAdd(double epsilon, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return lookAlong_lh_degenerate_sc9fd6f9f_2_mulAdd(_t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t54 * _t28 - _t53 * _t27, _t53 * _t26 - _t56 * _t28, _t22 * _t24 + _t73, _t22 * _t24 - _t73, _t54 * _t28 + (_t52 * _t49 + (_t24 * _t18 + 1.0) - _t53 * _t27), _t52 * _t49 + (_t53 * _t27 + _t32 - _t54 * _t28));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_rh_fma(Double3 dir, Double3 up, double epsilon) {
        double dirX = dir.x();
        double dirY = dir.y();
        double dirZ = dir.z();
        double upX = up.x();
        double upY = up.y();
        double upZ = up.z();
        double[] _bundle0 = lookAlong_lh_s9084cd75_1_fma(dirX, dirY, dirZ, upX, upY, upZ);
        if (!(_bundle0[0] > 2.2250738585072014E-308 && _bundle0[0] < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double[] _bundle1 = lookAlong_rh_sb232829b_2_fma(dirX, dirY, dirZ, upX, upY, upZ, _bundle0[2]);
        if (!(_bundle1[3] > java.lang.Math.fma(epsilon + 5.048709793414476E-29, java.lang.Math.fma(_bundle0[1], _bundle0[1], _bundle1[3]), 2.2250738585072014E-308))) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t13 = 1.0 / java.lang.Math.sqrt(_bundle0[0]);
        double _t40 = 1.0 / java.lang.Math.sqrt(_bundle1[3]);
        double _t14 = dirX * _t13;
        double _t41 = _bundle1[1] * _t40;
        return lookAlong_rh_sb232829b_5_fma(dirY, _bundle1, _t13, _t40, -dirZ, _t14, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0), _t41, _bundle1[0] * _t40, _bundle1[2] * _t40, java.lang.Math.fma(dirX, _t13, _t41), java.lang.Math.fma(_bundle1[1], _t40, -_t14));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_rh_mulAdd(Double3 dir, Double3 up, double epsilon) {
        double dirX = dir.x();
        double dirY = dir.y();
        double dirZ = dir.z();
        double upX = up.x();
        double upY = up.y();
        double upZ = up.z();
        double[] _bundle0 = lookAlong_lh_s9084cd75_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        if (!(_bundle0[0] > 2.2250738585072014E-308 && _bundle0[0] < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double[] _bundle1 = lookAlong_rh_sb232829b_2_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, _bundle0[2]);
        if (!(_bundle1[3] > (epsilon + 5.048709793414476E-29) * (_bundle0[1] * _bundle0[1] + _bundle1[3]) + 2.2250738585072014E-308)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t13 = 1.0 / java.lang.Math.sqrt(_bundle0[0]);
        double _t40 = 1.0 / java.lang.Math.sqrt(_bundle1[3]);
        double _t14 = dirX * _t13;
        double _t41 = _bundle1[1] * _t40;
        return lookAlong_rh_sb232829b_5_mulAdd(dirY, _bundle1, _t13, _t40, -dirZ, _t14, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0, _t41, _bundle1[0] * _t40, _bundle1[2] * _t40, dirX * _t13 + _t41, _bundle1[1] * _t40 - _t14);
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_rh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double[] _bundle0 = lookAlong_lh_s9084cd75_1_fma(dirX, dirY, dirZ, upX, upY, upZ);
        if (!(_bundle0[0] > 2.2250738585072014E-308 && _bundle0[0] < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double[] _bundle1 = lookAlong_rh_sb232829b_2_fma(dirX, dirY, dirZ, upX, upY, upZ, _bundle0[2]);
        if (!(_bundle1[3] > java.lang.Math.fma(epsilon + 5.048709793414476E-29, java.lang.Math.fma(_bundle0[1], _bundle0[1], _bundle1[3]), 2.2250738585072014E-308))) return lookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t13 = 1.0 / java.lang.Math.sqrt(_bundle0[0]);
        double _t40 = 1.0 / java.lang.Math.sqrt(_bundle1[3]);
        double _t14 = dirX * _t13;
        double _t41 = _bundle1[1] * _t40;
        return lookAlong_rh_sb232829b_5_fma(dirY, _bundle1, _t13, _t40, -dirZ, _t14, dirZ * _t13, dirY * _t13, java.lang.Math.fma(dirZ, _t13, 1.0), _t41, _bundle1[0] * _t40, _bundle1[2] * _t40, java.lang.Math.fma(dirX, _t13, _t41), java.lang.Math.fma(_bundle1[1], _t40, -_t14));
    }

    /**
     * Private body of {@code lookAlong} for {@code Handedness.RIGHT_HANDED}; reached only through
     * the public {@code lookAlong} dispatcher.
     */
    private DoubleDualQuat lookAlong_rh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double[] _bundle0 = lookAlong_lh_s9084cd75_1_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        if (!(_bundle0[0] > 2.2250738585072014E-308 && _bundle0[0] < Double.POSITIVE_INFINITY)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double[] _bundle1 = lookAlong_rh_sb232829b_2_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, _bundle0[2]);
        if (!(_bundle1[3] > (epsilon + 5.048709793414476E-29) * (_bundle0[1] * _bundle0[1] + _bundle1[3]) + 2.2250738585072014E-308)) return lookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t13 = 1.0 / java.lang.Math.sqrt(_bundle0[0]);
        double _t40 = 1.0 / java.lang.Math.sqrt(_bundle1[3]);
        double _t14 = dirX * _t13;
        double _t41 = _bundle1[1] * _t40;
        return lookAlong_rh_sb232829b_5_mulAdd(dirY, _bundle1, _t13, _t40, -dirZ, _t14, dirZ * _t13, dirY * _t13, dirZ * _t13 + 1.0, _t41, _bundle1[0] * _t40, _bundle1[2] * _t40, dirX * _t13 + _t41, _bundle1[1] * _t40 - _t14);
    }

    /** Part 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private double[] lookAlong_rh_sb232829b_2_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double _sp0) {
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t31 = java.lang.Math.fma(dirY, _t22, -(dirZ * _t23));
        double _t32 = java.lang.Math.fma(dirX, _t23, -(dirY * _t24));
        double _t33 = java.lang.Math.fma(dirZ, _t24, -dirX * _t22);
        return new double[] {_t31, _t32, _t33, java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33))};
    }

    /** Part 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private double[] lookAlong_rh_sb232829b_2_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double _sp0) {
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upY - dirY * _sp0;
        double _t24 = upX - dirX * _sp0;
        double _t31 = dirY * _t22 - dirZ * _t23;
        double _t32 = dirX * _t23 - dirY * _t24;
        double _t33 = dirZ * _t24 - dirX * _t22;
        return new double[] {_t31, _t32, _t33, _t32 * _t32 + (_t31 * _t31 + _t33 * _t33)};
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_rh_sb232829b_5_fma(double dirY, double[] _bundle1, double _t13, double _t40, double _t0, double _t14, double _t15, double _t16, double _t17, double _t41, double _t42, double _t43, double _t45, double _t49) {
        double _t58 = java.lang.Math.fma(_t16, _t42, -_t14 * _t43);
        double _t59 = java.lang.Math.fma(_t15, _t43, -_t16 * _t41);
        double _t71 = java.lang.Math.fma(_bundle1[0], _t40, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, _t17)));
        double _t72 = java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(_bundle1[0], _t40, java.lang.Math.fma(_t0, _t13, 1.0))));
        double _t74 = java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(-_bundle1[0], _t40, _t17)));
        double _t78 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, java.lang.Math.fma(-_bundle1[0], _t40, 1.0))));
        return lookAlong_rh_sb232829b_6_fma(_bundle1, _t13, _t40, _t0, _t15, _t42, _t45, _t49, java.lang.Math.fma(_t14, _t41, -_t15 * _t42), java.lang.Math.fma(-dirY, _t13, _t58), -_t16 - _t58, java.lang.Math.fma(_bundle1[2], _t40, _t59), java.lang.Math.fma(-_bundle1[2], _t40, _t59), _t71, _t72, 0.5 / java.lang.Math.sqrt(_t71), _t74, 0.5 / java.lang.Math.sqrt(_t74), _t78, 0.5 / java.lang.Math.sqrt(_t72), 0.5 / java.lang.Math.sqrt(_t78));
    }

    /** Piece 2 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_rh_sb232829b_5_mulAdd(double dirY, double[] _bundle1, double _t13, double _t40, double _t0, double _t14, double _t15, double _t16, double _t17, double _t41, double _t42, double _t43, double _t45, double _t49) {
        double _t58 = _t16 * _t42 - _t14 * _t43;
        double _t59 = _t15 * _t43 - _t16 * _t41;
        double _t71 = _bundle1[0] * _t40 + (_t15 * _t42 + _t17 - _t14 * _t41);
        double _t72 = _t14 * _t41 + (_bundle1[0] * _t40 + (_t0 * _t13 + 1.0) - _t15 * _t42);
        double _t74 = _t14 * _t41 + (_t17 - _bundle1[0] * _t40 - _t15 * _t42);
        double _t78 = _t0 * _t13 + (_t15 * _t42 + (1.0 - _bundle1[0] * _t40) - _t14 * _t41);
        return lookAlong_rh_sb232829b_6_mulAdd(_bundle1, _t13, _t40, _t0, _t15, _t42, _t45, _t49, _t14 * _t41 - _t15 * _t42, _t58 - dirY * _t13, -_t16 - _t58, _bundle1[2] * _t40 + _t59, _t59 - _bundle1[2] * _t40, _t71, _t72, 0.5 / java.lang.Math.sqrt(_t71), _t74, 0.5 / java.lang.Math.sqrt(_t74), _t78, 0.5 / java.lang.Math.sqrt(_t72), 0.5 / java.lang.Math.sqrt(_t78));
    }

    /** Piece 3 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_rh_sb232829b_6_fma(double[] _bundle1, double _t13, double _t40, double _t0, double _t15, double _t42, double _t45, double _t49, double _t57, double _t63, double _t65, double _t67, double _t68, double _t71, double _t72, double _sp2, double _t74, double _sp4, double _t78, double _sp1, double _sp3) {
        double _t119, _t120, _t121, _t122;
        if (java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_bundle1[0], _t40, _t57)) > 0.0) {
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
        double[] _bundle2 = lookAlong_lh_s9084cd75_3_fma(_t120, _t121, _t122, _t119);
        return lookAlong_lh_s9084cd75_4_fma(_t119, _t122, _t120, _t121, _bundle2);
    }

    /** Piece 3 of {@code lookAlong_rh}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_rh_sb232829b_6_mulAdd(double[] _bundle1, double _t13, double _t40, double _t0, double _t15, double _t42, double _t45, double _t49, double _t57, double _t63, double _t65, double _t67, double _t68, double _t71, double _t72, double _sp2, double _t74, double _sp4, double _t78, double _sp1, double _sp3) {
        double _t119, _t120, _t121, _t122;
        if (_t0 * _t13 + (_bundle1[0] * _t40 + _t57) > 0.0) {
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
        double[] _bundle2 = new double[] {this.rX * _t120 + this.rW * _t121 + (this.rY * _t122 - this.rZ * _t119), this.rY * _t120 + this.rZ * _t121 + (this.rW * _t119 - this.rX * _t122)};
        return lookAlong_lh_s9084cd75_4_mulAdd(_t119, _t122, _t120, _t121, _bundle2);
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleDualQuat lookAlong_rh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        return lookAlong_rh_degenerate_se8f60756_1_fma(epsilon, _t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(_t18, _t24, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
    }

    /**
     * Degenerate-input path of {@code lookAlong}: its methods leave here when their input spans no
     * proper basis (a zero direction, an up vector parallel to it or zero, NaN); reached only
     * through them.
     */
    private DoubleDualQuat lookAlong_rh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        return lookAlong_rh_degenerate_se8f60756_1_mulAdd(epsilon, _t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, _t18 * _t24 + 1.0, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    /** Piece 2 of {@code lookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_rh_degenerate_se8f60756_1_fma(double epsilon, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return lookAlong_rh_degenerate_s50196d65_2_fma(_t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), java.lang.Math.fma(_t53, _t27, _t54 * -_t28), java.lang.Math.fma(_t56, _t28, _t53 * -_t26), java.lang.Math.fma(_t20, -_t24, _t73), -_t26 - _t73, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t54, _t28, _t31))), java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t54, -_t28, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t18, _t24, 1.0)))));
    }

    /** Piece 2 of {@code lookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private DoubleDualQuat lookAlong_rh_degenerate_se8f60756_1_mulAdd(double epsilon, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return lookAlong_rh_degenerate_s50196d65_2_mulAdd(_t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t53 * _t27 - _t54 * _t28, _t56 * _t28 - _t53 * _t26, _t73 - _t20 * _t24, -_t26 - _t73, _t52 * _t49 + (_t54 * _t28 + _t31 - _t53 * _t27), _t53 * _t27 + (_t52 * _t49 + (1.0 - _t18 * _t24) - _t54 * _t28));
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
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat lookAlong(Double3 dir, Double3 up, double epsilon, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_lh_fma(dir, up, epsilon) : lookAlong_lh_mulAdd(dir, up, epsilon); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dir, up, epsilon) : lookAlong_rh_mulAdd(dir, up, epsilon); }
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
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat lookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, Handedness handedness) {
        switch (handedness) {
            case LEFT_HANDED -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_lh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon) : lookAlong_lh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon); }
            default -> { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon) : lookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon); }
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
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat lookAlong(Double3 dir, Double3 up, double epsilon) { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dir, up, epsilon) : lookAlong_rh_mulAdd(dir, up, epsilon); }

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
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat lookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) { return org.joml2.internal.FmaSwitch.ON ? lookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon) : lookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon); }

    /**
     * Create a rotation of {@code angle} radians about the axis {@code axis}.
     * <p>
     * Valid input: {@code axis} must have unit length.
     *
     * @param angle the angle in radians
     * @param axis the rotation axis
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeRotationAxis(double angle, Double3 axis) {
        double axisX = axis.x();
        double axisY = axis.y();
        double axisZ = axis.z();
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return makeRotationX(axisX * angle);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return makeRotationY(axisY * angle);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return makeRotationZ(axisZ * angle);
        double _t0 = 0.5 * angle;
        double _t1 = Math.sinWithCos(_t0);
        return new DoubleDualQuat(axisX * _t1, axisY * _t1, axisZ * _t1, Math.cosWithSin(_t0), 0.0, 0.0, 0.0, 0.0);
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
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeRotationAxis(double angle, double axisX, double axisY, double axisZ) {
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return makeRotationX(axisX * angle);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return makeRotationY(axisY * angle);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return makeRotationZ(axisZ * angle);
        double _t0 = 0.5 * angle;
        double _t1 = Math.sinWithCos(_t0);
        return new DoubleDualQuat(axisX * _t1, axisY * _t1, axisZ * _t1, Math.cosWithSin(_t0), 0.0, 0.0, 0.0, 0.0);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleDualQuat makeRotationLookAlong_lh_fma(Double3 dir, Double3 up) {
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
        double _t21 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t30 = java.lang.Math.fma(dirZ, _t21, -dirY * _t22);
        double _t31 = java.lang.Math.fma(dirY, _t23, -(dirX * _t21));
        double _t32 = java.lang.Math.fma(dirX, _t22, -(dirZ * _t23));
        double _t35 = java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30));
        if (!(_t35 > java.lang.Math.fma(java.lang.Math.fma(_t7, _t7, _t35), 1.0097419586828951E-28, 2.2250738585072014E-308) && _t35 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_lh_s5c9915aa_1_fma(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t6), _t30, _t31, _t32, 1.0 / java.lang.Math.sqrt(_t35), -dirZ);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleDualQuat makeRotationLookAlong_lh_mulAdd(Double3 dir, Double3 up) {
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
        double _t21 = upY - dirY * _sp0;
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upX - dirX * _sp0;
        double _t30 = dirZ * _t21 - dirY * _t22;
        double _t31 = dirY * _t23 - dirX * _t21;
        double _t32 = dirX * _t22 - dirZ * _t23;
        double _t35 = _t31 * _t31 + (_t32 * _t32 + _t30 * _t30);
        if (!(_t35 > (_t7 * _t7 + _t35) * 1.0097419586828951E-28 + 2.2250738585072014E-308 && _t35 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_lh_s5c9915aa_1_mulAdd(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t6), _t30, _t31, _t32, 1.0 / java.lang.Math.sqrt(_t35), -dirZ);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleDualQuat makeRotationLookAlong_lh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        return makeRotationLookAlong_lh_s5c9915aa_1_fma(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t6), _t30, _t31, _t32, 1.0 / java.lang.Math.sqrt(_t35), -dirZ);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleDualQuat makeRotationLookAlong_lh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        return makeRotationLookAlong_lh_s5c9915aa_1_mulAdd(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t6), _t30, _t31, _t32, 1.0 / java.lang.Math.sqrt(_t35), -dirZ);
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static DoubleDualQuat makeRotationLookAlong_lh_s5c9915aa_1_fma(double dirX, double dirY, double dirZ, double _t12, double _t30, double _t31, double _t32, double _t39, double _t1) {
        double _t13 = dirZ * _t12;
        double _t14 = dirX * _t12;
        double _t15 = dirY * _t12;
        double _t40 = _t30 * _t39;
        double _t41 = _t31 * _t39;
        double _t42 = _t32 * _t39;
        double _t43 = java.lang.Math.fma(-_t30, _t39, 1.0);
        double _t57 = java.lang.Math.fma(_t14, _t42, -(_t15 * _t40));
        double _t59 = java.lang.Math.fma(_t15, _t41, -(_t13 * _t42));
        double _t70 = java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(dirZ, _t12, 1.0))));
        double _t73 = java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, _t43)));
        return makeRotationLookAlong_lh_s5c9915aa_2_fma(dirZ, _t12, _t30, _t39, _t13, _t40, java.lang.Math.fma(dirX, _t12, _t41), java.lang.Math.fma(_t31, _t39, -_t14), java.lang.Math.fma(_t13, _t40, -(_t14 * _t41)), java.lang.Math.fma(dirY, _t12, _t57), java.lang.Math.fma(dirY, _t12, -_t57), java.lang.Math.fma(_t32, _t39, _t59), java.lang.Math.fma(-_t32, _t39, _t59), _t70, 0.5 / java.lang.Math.sqrt(_t70), java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(_t1, _t12, 1.0)))), _t73, java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t1, _t12, _t43))), 0.5 / java.lang.Math.sqrt(_t73));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static DoubleDualQuat makeRotationLookAlong_lh_s5c9915aa_1_mulAdd(double dirX, double dirY, double dirZ, double _t12, double _t30, double _t31, double _t32, double _t39, double _t1) {
        double _t13 = dirZ * _t12;
        double _t14 = dirX * _t12;
        double _t15 = dirY * _t12;
        double _t40 = _t30 * _t39;
        double _t41 = _t31 * _t39;
        double _t42 = _t32 * _t39;
        double _t43 = 1.0 - _t30 * _t39;
        double _t57 = _t14 * _t42 - _t15 * _t40;
        double _t59 = _t15 * _t41 - _t13 * _t42;
        double _t70 = _t13 * _t40 + (_t30 * _t39 + (dirZ * _t12 + 1.0) - _t14 * _t41);
        double _t73 = dirZ * _t12 + (_t14 * _t41 + _t43 - _t13 * _t40);
        return makeRotationLookAlong_lh_s5c9915aa_2_mulAdd(dirZ, _t12, _t30, _t39, _t13, _t40, dirX * _t12 + _t41, _t31 * _t39 - _t14, _t13 * _t40 - _t14 * _t41, dirY * _t12 + _t57, dirY * _t12 - _t57, _t32 * _t39 + _t59, _t59 - _t32 * _t39, _t70, 0.5 / java.lang.Math.sqrt(_t70), _t30 * _t39 + (_t14 * _t41 + (_t1 * _t12 + 1.0) - _t13 * _t40), _t73, _t13 * _t40 + (_t1 * _t12 + _t43 - _t14 * _t41), 0.5 / java.lang.Math.sqrt(_t73));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static DoubleDualQuat makeRotationLookAlong_lh_s5c9915aa_2_fma(double dirZ, double _t12, double _t30, double _t39, double _t13, double _t40, double _t44, double _t49, double _t56, double _t61, double _t62, double _t66, double _t67, double _t70, double _sp1, double _t72, double _t73, double _t74, double _sp3) {
        double _sp4 = 0.5 / java.lang.Math.sqrt(_t72);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t74);
        double _sfx0, _sfx1, _sfx2, _sfx3;
        if (java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(_t30, _t39, _t56)) > 0.0) {
            _sfx0 = _sp1 * _t62;
            _sfx1 = _sp1 * _t49;
            _sfx2 = _sp1 * _t67;
            _sfx3 = 0.5 * java.lang.Math.sqrt(_t70);
        } else {
            if (_t40 > Math.max(_t56, _t13)) {
                _sfx0 = 0.5 * java.lang.Math.sqrt(_t72);
                _sfx1 = _sp4 * _t66;
                _sfx2 = _sp4 * _t44;
                _sfx3 = _sp4 * _t62;
            } else {
                if (_t56 > _t13) {
                    _sfx0 = _sp2 * _t66;
                    _sfx1 = 0.5 * java.lang.Math.sqrt(_t74);
                    _sfx2 = _sp2 * _t61;
                    _sfx3 = _sp2 * _t49;
                } else {
                    _sfx0 = _sp3 * _t44;
                    _sfx1 = _sp3 * _t61;
                    _sfx2 = 0.5 * java.lang.Math.sqrt(_t73);
                    _sfx3 = _sp3 * _t67;
                }
            }
        }
        return new DoubleDualQuat(_sfx0, _sfx1, _sfx2, _sfx3, 0.0, 0.0, 0.0, 0.0);
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_lh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static DoubleDualQuat makeRotationLookAlong_lh_s5c9915aa_2_mulAdd(double dirZ, double _t12, double _t30, double _t39, double _t13, double _t40, double _t44, double _t49, double _t56, double _t61, double _t62, double _t66, double _t67, double _t70, double _sp1, double _t72, double _t73, double _t74, double _sp3) {
        double _sp4 = 0.5 / java.lang.Math.sqrt(_t72);
        double _sp2 = 0.5 / java.lang.Math.sqrt(_t74);
        double _sfx0, _sfx1, _sfx2, _sfx3;
        if (dirZ * _t12 + (_t30 * _t39 + _t56) > 0.0) {
            _sfx0 = _sp1 * _t62;
            _sfx1 = _sp1 * _t49;
            _sfx2 = _sp1 * _t67;
            _sfx3 = 0.5 * java.lang.Math.sqrt(_t70);
        } else {
            if (_t40 > Math.max(_t56, _t13)) {
                _sfx0 = 0.5 * java.lang.Math.sqrt(_t72);
                _sfx1 = _sp4 * _t66;
                _sfx2 = _sp4 * _t44;
                _sfx3 = _sp4 * _t62;
            } else {
                if (_t56 > _t13) {
                    _sfx0 = _sp2 * _t66;
                    _sfx1 = 0.5 * java.lang.Math.sqrt(_t74);
                    _sfx2 = _sp2 * _t61;
                    _sfx3 = _sp2 * _t49;
                } else {
                    _sfx0 = _sp3 * _t44;
                    _sfx1 = _sp3 * _t61;
                    _sfx2 = 0.5 * java.lang.Math.sqrt(_t73);
                    _sfx3 = _sp3 * _t67;
                }
            }
        }
        return new DoubleDualQuat(_sfx0, _sfx1, _sfx2, _sfx3, 0.0, 0.0, 0.0, 0.0);
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    private static DoubleDualQuat makeRotationLookAlong_lh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        return makeRotationLookAlong_lh_degenerate_s4577925b_1_fma(_t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(-_t24, _t18, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    private static DoubleDualQuat makeRotationLookAlong_lh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        return makeRotationLookAlong_lh_degenerate_s4577925b_1_mulAdd(_t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, 1.0 - _t24 * _t18, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private static DoubleDualQuat makeRotationLookAlong_lh_degenerate_s4577925b_1_fma(double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return makeRotationLookAlong_lh_degenerate_s4577925b_2_fma(_t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), java.lang.Math.fma(_t54, _t28, -(_t53 * _t27)), java.lang.Math.fma(_t53, _t26, -(_t56 * _t28)), java.lang.Math.fma(_t22, _t24, _t73), java.lang.Math.fma(_t22, _t24, -_t73), _t81, 0.5 / java.lang.Math.sqrt(_t81));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private static DoubleDualQuat makeRotationLookAlong_lh_degenerate_s4577925b_1_mulAdd(double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return makeRotationLookAlong_lh_degenerate_s4577925b_2_mulAdd(_t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t54 * _t28 - _t53 * _t27, _t53 * _t26 - _t56 * _t28, _t22 * _t24 + _t73, _t22 * _t24 - _t73, _t81, 0.5 / java.lang.Math.sqrt(_t81));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private static DoubleDualQuat makeRotationLookAlong_lh_degenerate_s4577925b_2_fma(double _t18, double _t24, double _t27, double _t28, double _t32, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t76, double _t77, double _t81, double _sp0) {
        double _t83 = java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t54, _t28, java.lang.Math.fma(_t53, _t27, _t32)));
        double _t84 = java.lang.Math.fma(_t24, _t18, java.lang.Math.fma(-_t54, _t28, java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t52, -_t49, 1.0))));
        double _t85 = java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t52, -_t49, _t32)));
        return makeRotationLookAlong_lh_degenerate_s4577925b_3_fma(_t18, _t24, _t28, _t49, _t52, _t54, _t57, _t59, _t69, _t76, _t77, _t81, _sp0, _t83, _t84, _t85, 0.5 / java.lang.Math.sqrt(_t84), 0.5 / java.lang.Math.sqrt(_t83), 0.5 / java.lang.Math.sqrt(_t85), java.lang.Math.fma(_t52, _t50, _t72), java.lang.Math.fma(-_t52, _t50, _t72));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private static DoubleDualQuat makeRotationLookAlong_lh_degenerate_s4577925b_2_mulAdd(double _t18, double _t24, double _t27, double _t28, double _t32, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t76, double _t77, double _t81, double _sp0) {
        double _t83 = _t52 * _t49 + (_t53 * _t27 + _t32 - _t54 * _t28);
        double _t84 = _t24 * _t18 + (_t53 * _t27 + (1.0 - _t52 * _t49) - _t54 * _t28);
        double _t85 = _t54 * _t28 + (_t32 - _t52 * _t49 - _t53 * _t27);
        return makeRotationLookAlong_lh_degenerate_s4577925b_3_mulAdd(_t18, _t24, _t28, _t49, _t52, _t54, _t57, _t59, _t69, _t76, _t77, _t81, _sp0, _t83, _t84, _t85, 0.5 / java.lang.Math.sqrt(_t84), 0.5 / java.lang.Math.sqrt(_t83), 0.5 / java.lang.Math.sqrt(_t85), _t52 * _t50 + _t72, _t72 - _t52 * _t50);
    }

    /**
     * Piece 4 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private static DoubleDualQuat makeRotationLookAlong_lh_degenerate_s4577925b_3_fma(double _t18, double _t24, double _t28, double _t49, double _t52, double _t54, double _t57, double _t59, double _t69, double _t76, double _t77, double _t81, double _sp0, double _t83, double _t84, double _t85, double _sp2, double _sp3, double _sp1, double _t89, double _t90) {
        double _sfx0, _sfx1, _sfx2, _sfx3;
        if (java.lang.Math.fma(_t24, _t18, java.lang.Math.fma(_t52, _t49, _t69)) > 0.0) {
            _sfx0 = _sp0 * _t77;
            _sfx1 = _sp0 * _t59;
            _sfx2 = _sp0 * _t90;
            _sfx3 = 0.5 * java.lang.Math.sqrt(_t81);
        } else {
            if (_t54 > Math.max(_t69, _t28)) {
                _sfx0 = 0.5 * java.lang.Math.sqrt(_t83);
                _sfx1 = _sp3 * _t89;
                _sfx2 = _sp3 * _t57;
                _sfx3 = _sp3 * _t77;
            } else {
                if (_t69 > _t28) {
                    _sfx0 = _sp1 * _t89;
                    _sfx1 = 0.5 * java.lang.Math.sqrt(_t85);
                    _sfx2 = _sp1 * _t76;
                    _sfx3 = _sp1 * _t59;
                } else {
                    _sfx0 = _sp2 * _t57;
                    _sfx1 = _sp2 * _t76;
                    _sfx2 = 0.5 * java.lang.Math.sqrt(_t84);
                    _sfx3 = _sp2 * _t90;
                }
            }
        }
        return new DoubleDualQuat(_sfx0, _sfx1, _sfx2, _sfx3, 0.0, 0.0, 0.0, 0.0);
    }

    /**
     * Piece 4 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private static DoubleDualQuat makeRotationLookAlong_lh_degenerate_s4577925b_3_mulAdd(double _t18, double _t24, double _t28, double _t49, double _t52, double _t54, double _t57, double _t59, double _t69, double _t76, double _t77, double _t81, double _sp0, double _t83, double _t84, double _t85, double _sp2, double _sp3, double _sp1, double _t89, double _t90) {
        double _sfx0, _sfx1, _sfx2, _sfx3;
        if (_t24 * _t18 + (_t52 * _t49 + _t69) > 0.0) {
            _sfx0 = _sp0 * _t77;
            _sfx1 = _sp0 * _t59;
            _sfx2 = _sp0 * _t90;
            _sfx3 = 0.5 * java.lang.Math.sqrt(_t81);
        } else {
            if (_t54 > Math.max(_t69, _t28)) {
                _sfx0 = 0.5 * java.lang.Math.sqrt(_t83);
                _sfx1 = _sp3 * _t89;
                _sfx2 = _sp3 * _t57;
                _sfx3 = _sp3 * _t77;
            } else {
                if (_t69 > _t28) {
                    _sfx0 = _sp1 * _t89;
                    _sfx1 = 0.5 * java.lang.Math.sqrt(_t85);
                    _sfx2 = _sp1 * _t76;
                    _sfx3 = _sp1 * _t59;
                } else {
                    _sfx0 = _sp2 * _t57;
                    _sfx1 = _sp2 * _t76;
                    _sfx2 = 0.5 * java.lang.Math.sqrt(_t84);
                    _sfx3 = _sp2 * _t90;
                }
            }
        }
        return new DoubleDualQuat(_sfx0, _sfx1, _sfx2, _sfx3, 0.0, 0.0, 0.0, 0.0);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleDualQuat makeRotationLookAlong_rh_fma(Double3 dir, Double3 up) {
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
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t31 = java.lang.Math.fma(dirY, _t22, -(dirZ * _t23));
        double _t32 = java.lang.Math.fma(dirX, _t23, -(dirY * _t24));
        double _t33 = java.lang.Math.fma(dirZ, _t24, -dirX * _t22);
        double _t36 = java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33));
        if (!(_t36 > java.lang.Math.fma(java.lang.Math.fma(_t8, _t8, _t36), 1.0097419586828951E-28, 2.2250738585072014E-308) && _t36 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_rh_sf0b2d43c_1_fma(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t7), _t31, _t32, _t33, 1.0 / java.lang.Math.sqrt(_t36), -dirZ);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleDualQuat makeRotationLookAlong_rh_mulAdd(Double3 dir, Double3 up) {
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
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upY - dirY * _sp0;
        double _t24 = upX - dirX * _sp0;
        double _t31 = dirY * _t22 - dirZ * _t23;
        double _t32 = dirX * _t23 - dirY * _t24;
        double _t33 = dirZ * _t24 - dirX * _t22;
        double _t36 = _t32 * _t32 + (_t31 * _t31 + _t33 * _t33);
        if (!(_t36 > (_t8 * _t8 + _t36) * 1.0097419586828951E-28 + 2.2250738585072014E-308 && _t36 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ);
        return makeRotationLookAlong_rh_sf0b2d43c_1_mulAdd(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t7), _t31, _t32, _t33, 1.0 / java.lang.Math.sqrt(_t36), -dirZ);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleDualQuat makeRotationLookAlong_rh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        return makeRotationLookAlong_rh_sf0b2d43c_1_fma(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t7), _t31, _t32, _t33, 1.0 / java.lang.Math.sqrt(_t36), -dirZ);
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleDualQuat makeRotationLookAlong_rh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        return makeRotationLookAlong_rh_sf0b2d43c_1_mulAdd(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t7), _t31, _t32, _t33, 1.0 / java.lang.Math.sqrt(_t36), -dirZ);
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static DoubleDualQuat makeRotationLookAlong_rh_sf0b2d43c_1_fma(double dirX, double dirY, double dirZ, double _t13, double _t31, double _t32, double _t33, double _t40, double _t0) {
        double _t14 = dirX * _t13;
        double _t15 = dirZ * _t13;
        double _t16 = dirY * _t13;
        double _t17 = java.lang.Math.fma(dirZ, _t13, 1.0);
        double _t41 = _t32 * _t40;
        double _t42 = _t31 * _t40;
        double _t43 = _t33 * _t40;
        double _t58 = java.lang.Math.fma(_t16, _t42, -_t14 * _t43);
        double _t59 = java.lang.Math.fma(_t15, _t43, -_t16 * _t41);
        double _t71 = java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, _t17)));
        double _t72 = java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t0, _t13, 1.0))));
        double _t73 = java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(-_t31, _t40, _t17)));
        return makeRotationLookAlong_rh_sf0b2d43c_2_fma(_t13, _t31, _t40, _t0, _t14, _t15, _t41, _t42, java.lang.Math.fma(dirX, _t13, _t41), java.lang.Math.fma(_t32, _t40, -_t14), java.lang.Math.fma(_t14, _t41, -_t15 * _t42), java.lang.Math.fma(-dirY, _t13, _t58), -_t16 - _t58, java.lang.Math.fma(_t33, _t40, _t59), java.lang.Math.fma(-_t33, _t40, _t59), _t71, _t72, _t73, 0.5 / java.lang.Math.sqrt(_t71), 0.5 / java.lang.Math.sqrt(_t72), 0.5 / java.lang.Math.sqrt(_t73));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static DoubleDualQuat makeRotationLookAlong_rh_sf0b2d43c_1_mulAdd(double dirX, double dirY, double dirZ, double _t13, double _t31, double _t32, double _t33, double _t40, double _t0) {
        double _t14 = dirX * _t13;
        double _t15 = dirZ * _t13;
        double _t16 = dirY * _t13;
        double _t17 = dirZ * _t13 + 1.0;
        double _t41 = _t32 * _t40;
        double _t42 = _t31 * _t40;
        double _t43 = _t33 * _t40;
        double _t58 = _t16 * _t42 - _t14 * _t43;
        double _t59 = _t15 * _t43 - _t16 * _t41;
        double _t71 = _t31 * _t40 + (_t15 * _t42 + _t17 - _t14 * _t41);
        double _t72 = _t14 * _t41 + (_t31 * _t40 + (_t0 * _t13 + 1.0) - _t15 * _t42);
        double _t73 = _t14 * _t41 + (_t17 - _t31 * _t40 - _t15 * _t42);
        return makeRotationLookAlong_rh_sf0b2d43c_2_mulAdd(_t13, _t31, _t40, _t0, _t14, _t15, _t41, _t42, dirX * _t13 + _t41, _t32 * _t40 - _t14, _t14 * _t41 - _t15 * _t42, _t58 - dirY * _t13, -_t16 - _t58, _t33 * _t40 + _t59, _t59 - _t33 * _t40, _t71, _t72, _t73, 0.5 / java.lang.Math.sqrt(_t71), 0.5 / java.lang.Math.sqrt(_t72), 0.5 / java.lang.Math.sqrt(_t73));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static DoubleDualQuat makeRotationLookAlong_rh_sf0b2d43c_2_fma(double _t13, double _t31, double _t40, double _t0, double _t14, double _t15, double _t41, double _t42, double _t45, double _t49, double _t57, double _t63, double _t64, double _t67, double _t68, double _t71, double _t72, double _t73, double _sp4, double _sp1, double _sp2) {
        double _t77 = java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, java.lang.Math.fma(-_t31, _t40, 1.0))));
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t77);
        double _sfx0, _sfx1, _sfx2, _sfx3;
        if (java.lang.Math.fma(_t0, _t13, java.lang.Math.fma(_t31, _t40, _t57)) > 0.0) {
            _sfx0 = _sp1 * _t64;
            _sfx1 = _sp1 * _t45;
            _sfx2 = _sp1 * _t68;
            _sfx3 = 0.5 * java.lang.Math.sqrt(_t72);
        } else {
            if (_t42 > Math.max(_t57, -_t15)) {
                _sfx0 = 0.5 * java.lang.Math.sqrt(_t71);
                _sfx1 = _sp4 * _t67;
                _sfx2 = _sp4 * _t49;
                _sfx3 = _sp4 * _t64;
            } else {
                if (_t57 > -_t15) {
                    _sfx0 = _sp2 * _t67;
                    _sfx1 = 0.5 * java.lang.Math.sqrt(_t73);
                    _sfx2 = _sp2 * _t63;
                    _sfx3 = _sp2 * _t45;
                } else {
                    _sfx0 = _sp3 * _t49;
                    _sfx1 = _sp3 * _t63;
                    _sfx2 = 0.5 * java.lang.Math.sqrt(_t77);
                    _sfx3 = _sp3 * _t68;
                }
            }
        }
        return new DoubleDualQuat(_sfx0, _sfx1, _sfx2, _sfx3, 0.0, 0.0, 0.0, 0.0);
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_rh}, split to fit the inline budget. Shared by 2
     * identical private paths of {@code makeRotationLookAlong}; reached only through it.
     */
    private static DoubleDualQuat makeRotationLookAlong_rh_sf0b2d43c_2_mulAdd(double _t13, double _t31, double _t40, double _t0, double _t14, double _t15, double _t41, double _t42, double _t45, double _t49, double _t57, double _t63, double _t64, double _t67, double _t68, double _t71, double _t72, double _t73, double _sp4, double _sp1, double _sp2) {
        double _t77 = _t0 * _t13 + (_t15 * _t42 + (1.0 - _t31 * _t40) - _t14 * _t41);
        double _sp3 = 0.5 / java.lang.Math.sqrt(_t77);
        double _sfx0, _sfx1, _sfx2, _sfx3;
        if (_t0 * _t13 + (_t31 * _t40 + _t57) > 0.0) {
            _sfx0 = _sp1 * _t64;
            _sfx1 = _sp1 * _t45;
            _sfx2 = _sp1 * _t68;
            _sfx3 = 0.5 * java.lang.Math.sqrt(_t72);
        } else {
            if (_t42 > Math.max(_t57, -_t15)) {
                _sfx0 = 0.5 * java.lang.Math.sqrt(_t71);
                _sfx1 = _sp4 * _t67;
                _sfx2 = _sp4 * _t49;
                _sfx3 = _sp4 * _t64;
            } else {
                if (_t57 > -_t15) {
                    _sfx0 = _sp2 * _t67;
                    _sfx1 = 0.5 * java.lang.Math.sqrt(_t73);
                    _sfx2 = _sp2 * _t63;
                    _sfx3 = _sp2 * _t45;
                } else {
                    _sfx0 = _sp3 * _t49;
                    _sfx1 = _sp3 * _t63;
                    _sfx2 = 0.5 * java.lang.Math.sqrt(_t77);
                    _sfx3 = _sp3 * _t68;
                }
            }
        }
        return new DoubleDualQuat(_sfx0, _sfx1, _sfx2, _sfx3, 0.0, 0.0, 0.0, 0.0);
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    private static DoubleDualQuat makeRotationLookAlong_rh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        return makeRotationLookAlong_rh_degenerate_sbd49e209_1_fma(_t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(_t18, _t24, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    private static DoubleDualQuat makeRotationLookAlong_rh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) {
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
        return makeRotationLookAlong_rh_degenerate_sbd49e209_1_mulAdd(_t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, _t18 * _t24 + 1.0, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private static DoubleDualQuat makeRotationLookAlong_rh_degenerate_sbd49e209_1_fma(double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return makeRotationLookAlong_rh_degenerate_sbd49e209_2_fma(_t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), java.lang.Math.fma(_t53, _t27, _t54 * -_t28), java.lang.Math.fma(_t56, _t28, _t53 * -_t26), java.lang.Math.fma(_t20, -_t24, _t73), -_t26 - _t73, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t54, _t28, _t31))), java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t54, -_t28, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t18, _t24, 1.0)))));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private static DoubleDualQuat makeRotationLookAlong_rh_degenerate_sbd49e209_1_mulAdd(double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return makeRotationLookAlong_rh_degenerate_sbd49e209_2_mulAdd(_t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t53 * _t27 - _t54 * _t28, _t56 * _t28 - _t53 * _t26, _t73 - _t20 * _t24, -_t26 - _t73, _t52 * _t49 + (_t54 * _t28 + _t31 - _t53 * _t27), _t53 * _t27 + (_t52 * _t49 + (1.0 - _t18 * _t24) - _t54 * _t28));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private static DoubleDualQuat makeRotationLookAlong_rh_degenerate_sbd49e209_2_fma(double _t18, double _t24, double _t27, double _t28, double _t31, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t76, double _t77, double _t81, double _t82) {
        double _t83 = java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t54, -_t28, java.lang.Math.fma(_t52, -_t49, _t31)));
        double _t87 = java.lang.Math.fma(-_t18, _t24, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t54, _t28, java.lang.Math.fma(_t52, -_t49, 1.0))));
        return makeRotationLookAlong_rh_degenerate_sbd49e209_3_fma(_t18, _t24, _t28, _t49, _t52, _t54, _t57, _t59, _t69, _t76, _t77, _t81, _t82, _t83, 0.5 / java.lang.Math.sqrt(_t81), 0.5 / java.lang.Math.sqrt(_t82), 0.5 / java.lang.Math.sqrt(_t83), _t87, 0.5 / java.lang.Math.sqrt(_t87), java.lang.Math.fma(_t52, _t50, _t72), java.lang.Math.fma(-_t52, _t50, _t72));
    }

    /**
     * Piece 3 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private static DoubleDualQuat makeRotationLookAlong_rh_degenerate_sbd49e209_2_mulAdd(double _t18, double _t24, double _t27, double _t28, double _t31, double _t49, double _t50, double _t52, double _t53, double _t54, double _t57, double _t59, double _t69, double _t72, double _t76, double _t77, double _t81, double _t82) {
        double _t83 = _t53 * _t27 + (_t31 - _t52 * _t49 - _t54 * _t28);
        double _t87 = _t54 * _t28 + (1.0 - _t52 * _t49) - _t53 * _t27 - _t18 * _t24;
        return makeRotationLookAlong_rh_degenerate_sbd49e209_3_mulAdd(_t18, _t24, _t28, _t49, _t52, _t54, _t57, _t59, _t69, _t76, _t77, _t81, _t82, _t83, 0.5 / java.lang.Math.sqrt(_t81), 0.5 / java.lang.Math.sqrt(_t82), 0.5 / java.lang.Math.sqrt(_t83), _t87, 0.5 / java.lang.Math.sqrt(_t87), _t52 * _t50 + _t72, _t72 - _t52 * _t50);
    }

    /**
     * Piece 4 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private static DoubleDualQuat makeRotationLookAlong_rh_degenerate_sbd49e209_3_fma(double _t18, double _t24, double _t28, double _t49, double _t52, double _t54, double _t57, double _t59, double _t69, double _t76, double _t77, double _t81, double _t82, double _t83, double _sp3, double _sp0, double _sp1, double _t87, double _sp2, double _t89, double _t90) {
        double _sfx0, _sfx1, _sfx2, _sfx3;
        if (java.lang.Math.fma(_t18, -_t24, java.lang.Math.fma(_t52, _t49, _t69)) > 0.0) {
            _sfx0 = _sp0 * _t77;
            _sfx1 = _sp0 * _t57;
            _sfx2 = _sp0 * _t90;
            _sfx3 = 0.5 * java.lang.Math.sqrt(_t82);
        } else {
            if (_t54 > Math.max(_t69, -_t28)) {
                _sfx0 = 0.5 * java.lang.Math.sqrt(_t81);
                _sfx1 = _sp3 * _t89;
                _sfx2 = _sp3 * _t59;
                _sfx3 = _sp3 * _t77;
            } else {
                if (_t69 > -_t28) {
                    _sfx0 = _sp1 * _t89;
                    _sfx1 = 0.5 * java.lang.Math.sqrt(_t83);
                    _sfx2 = _sp1 * _t76;
                    _sfx3 = _sp1 * _t57;
                } else {
                    _sfx0 = _sp2 * _t59;
                    _sfx1 = _sp2 * _t76;
                    _sfx2 = 0.5 * java.lang.Math.sqrt(_t87);
                    _sfx3 = _sp2 * _t90;
                }
            }
        }
        return new DoubleDualQuat(_sfx0, _sfx1, _sfx2, _sfx3, 0.0, 0.0, 0.0, 0.0);
    }

    /**
     * Piece 4 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget.
     * Shared by 2 identical private paths of {@code makeRotationLookAlong}; reached only through
     * it.
     */
    private static DoubleDualQuat makeRotationLookAlong_rh_degenerate_sbd49e209_3_mulAdd(double _t18, double _t24, double _t28, double _t49, double _t52, double _t54, double _t57, double _t59, double _t69, double _t76, double _t77, double _t81, double _t82, double _t83, double _sp3, double _sp0, double _sp1, double _t87, double _sp2, double _t89, double _t90) {
        double _sfx0, _sfx1, _sfx2, _sfx3;
        if (_t52 * _t49 + _t69 - _t18 * _t24 > 0.0) {
            _sfx0 = _sp0 * _t77;
            _sfx1 = _sp0 * _t57;
            _sfx2 = _sp0 * _t90;
            _sfx3 = 0.5 * java.lang.Math.sqrt(_t82);
        } else {
            if (_t54 > Math.max(_t69, -_t28)) {
                _sfx0 = 0.5 * java.lang.Math.sqrt(_t81);
                _sfx1 = _sp3 * _t89;
                _sfx2 = _sp3 * _t59;
                _sfx3 = _sp3 * _t77;
            } else {
                if (_t69 > -_t28) {
                    _sfx0 = _sp1 * _t89;
                    _sfx1 = 0.5 * java.lang.Math.sqrt(_t83);
                    _sfx2 = _sp1 * _t76;
                    _sfx3 = _sp1 * _t57;
                } else {
                    _sfx0 = _sp2 * _t59;
                    _sfx1 = _sp2 * _t76;
                    _sfx2 = 0.5 * java.lang.Math.sqrt(_t87);
                    _sfx3 = _sp2 * _t90;
                }
            }
        }
        return new DoubleDualQuat(_sfx0, _sfx1, _sfx2, _sfx3, 0.0, 0.0, 0.0, 0.0);
    }

    /**
     * Create a view rotation looking along {@code dir} from the origin.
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
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeRotationLookAlong(Double3 dir, Double3 up, Handedness handedness) {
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
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeRotationLookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, Handedness handedness) {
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
     * an up vector however close to the view direction included.
     * <p>
     * Uses {@link Handedness#RIGHT_HANDED} for {@code handedness}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dir the direction to look along, i.e. the direction mapped to {@code -z}
     *        (right-handed) or {@code +z} (left-handed)
     * @param up the direction of "up"
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeRotationLookAlong(Double3 dir, Double3 up) { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dir, up) : makeRotationLookAlong_rh_mulAdd(dir, up); }

    /**
     * Create a view rotation looking along ({@code dirX}, {@code dirY}, {@code dirZ}) from the
     * origin.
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
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeRotationLookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ) { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ) : makeRotationLookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ); }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleDualQuat makeRotationLookAlong_lh_fma(Double3 dir, Double3 up, double epsilon) {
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
        double _t21 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t30 = java.lang.Math.fma(dirZ, _t21, -dirY * _t22);
        double _t31 = java.lang.Math.fma(dirY, _t23, -(dirX * _t21));
        double _t32 = java.lang.Math.fma(dirX, _t22, -(dirZ * _t23));
        double _t35 = java.lang.Math.fma(_t31, _t31, java.lang.Math.fma(_t32, _t32, _t30 * _t30));
        if (!(_t35 > java.lang.Math.fma(epsilon + 5.048709793414476E-29, java.lang.Math.fma(_t7, _t7, _t35), 2.2250738585072014E-308))) return makeRotationLookAlong_lh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_lh_s4c0dc561_1_fma(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t6), _t30, _t31, _t32, 1.0 / java.lang.Math.sqrt(_t35));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleDualQuat makeRotationLookAlong_lh_mulAdd(Double3 dir, Double3 up, double epsilon) {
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
        double _t21 = upY - dirY * _sp0;
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upX - dirX * _sp0;
        double _t30 = dirZ * _t21 - dirY * _t22;
        double _t31 = dirY * _t23 - dirX * _t21;
        double _t32 = dirX * _t22 - dirZ * _t23;
        double _t35 = _t31 * _t31 + (_t32 * _t32 + _t30 * _t30);
        if (!(_t35 > (epsilon + 5.048709793414476E-29) * (_t7 * _t7 + _t35) + 2.2250738585072014E-308)) return makeRotationLookAlong_lh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_lh_s4c0dc561_1_mulAdd(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t6), _t30, _t31, _t32, 1.0 / java.lang.Math.sqrt(_t35));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleDualQuat makeRotationLookAlong_lh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        return makeRotationLookAlong_lh_s4c0dc561_1_fma(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t6), _t30, _t31, _t32, 1.0 / java.lang.Math.sqrt(_t35));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.LEFT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleDualQuat makeRotationLookAlong_lh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        return makeRotationLookAlong_lh_s4c0dc561_1_mulAdd(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t6), _t30, _t31, _t32, 1.0 / java.lang.Math.sqrt(_t35));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static DoubleDualQuat makeRotationLookAlong_lh_s4c0dc561_1_fma(double dirX, double dirY, double dirZ, double _t12, double _t30, double _t31, double _t32, double _t39) {
        double _t1 = -dirZ;
        double _t13 = dirZ * _t12;
        double _t14 = dirX * _t12;
        double _t15 = dirY * _t12;
        double _t40 = _t30 * _t39;
        double _t41 = _t31 * _t39;
        double _t42 = _t32 * _t39;
        double _t43 = java.lang.Math.fma(-_t30, _t39, 1.0);
        double _t57 = java.lang.Math.fma(_t14, _t42, -(_t15 * _t40));
        double _t59 = java.lang.Math.fma(_t15, _t41, -(_t13 * _t42));
        double _t70 = java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(dirZ, _t12, 1.0))));
        double _t73 = java.lang.Math.fma(dirZ, _t12, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, _t43)));
        return makeRotationLookAlong_lh_s5c9915aa_2_fma(dirZ, _t12, _t30, _t39, _t13, _t40, java.lang.Math.fma(dirX, _t12, _t41), java.lang.Math.fma(_t31, _t39, -_t14), java.lang.Math.fma(_t13, _t40, -(_t14 * _t41)), java.lang.Math.fma(dirY, _t12, _t57), java.lang.Math.fma(dirY, _t12, -_t57), java.lang.Math.fma(_t32, _t39, _t59), java.lang.Math.fma(-_t32, _t39, _t59), _t70, 0.5 / java.lang.Math.sqrt(_t70), java.lang.Math.fma(_t30, _t39, java.lang.Math.fma(-_t13, _t40, java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(_t1, _t12, 1.0)))), _t73, java.lang.Math.fma(_t13, _t40, java.lang.Math.fma(-_t14, _t41, java.lang.Math.fma(_t1, _t12, _t43))), 0.5 / java.lang.Math.sqrt(_t73));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh}, split to fit the inline budget; reached only through it. */
    private static DoubleDualQuat makeRotationLookAlong_lh_s4c0dc561_1_mulAdd(double dirX, double dirY, double dirZ, double _t12, double _t30, double _t31, double _t32, double _t39) {
        double _t1 = -dirZ;
        double _t13 = dirZ * _t12;
        double _t14 = dirX * _t12;
        double _t15 = dirY * _t12;
        double _t40 = _t30 * _t39;
        double _t41 = _t31 * _t39;
        double _t42 = _t32 * _t39;
        double _t43 = 1.0 - _t30 * _t39;
        double _t57 = _t14 * _t42 - _t15 * _t40;
        double _t59 = _t15 * _t41 - _t13 * _t42;
        double _t70 = _t13 * _t40 + (_t30 * _t39 + (dirZ * _t12 + 1.0) - _t14 * _t41);
        double _t73 = dirZ * _t12 + (_t14 * _t41 + _t43 - _t13 * _t40);
        return makeRotationLookAlong_lh_s5c9915aa_2_mulAdd(dirZ, _t12, _t30, _t39, _t13, _t40, dirX * _t12 + _t41, _t31 * _t39 - _t14, _t13 * _t40 - _t14 * _t41, dirY * _t12 + _t57, dirY * _t12 - _t57, _t32 * _t39 + _t59, _t59 - _t32 * _t39, _t70, 0.5 / java.lang.Math.sqrt(_t70), _t30 * _t39 + (_t14 * _t41 + (_t1 * _t12 + 1.0) - _t13 * _t40), _t73, _t13 * _t40 + (_t1 * _t12 + _t43 - _t14 * _t41), 0.5 / java.lang.Math.sqrt(_t73));
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    private static DoubleDualQuat makeRotationLookAlong_lh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        return makeRotationLookAlong_lh_degenerate_s76e68778_1_fma(epsilon, _t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(-_t24, _t18, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    private static DoubleDualQuat makeRotationLookAlong_lh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        return makeRotationLookAlong_lh_degenerate_s76e68778_1_mulAdd(epsilon, _t16, _t18, _t19, _t20, _t22, _t23, _t24, _t22 * _t24, _t27, _t28, _t29, _t30, 1.0 - _t24 * _t18, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private static DoubleDualQuat makeRotationLookAlong_lh_degenerate_s76e68778_1_fma(double epsilon, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return makeRotationLookAlong_lh_degenerate_s4577925b_2_fma(_t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), java.lang.Math.fma(_t54, _t28, -(_t53 * _t27)), java.lang.Math.fma(_t53, _t26, -(_t56 * _t28)), java.lang.Math.fma(_t22, _t24, _t73), java.lang.Math.fma(_t22, _t24, -_t73), _t81, 0.5 / java.lang.Math.sqrt(_t81));
    }

    /** Piece 2 of {@code makeRotationLookAlong_lh_degenerate}, split to fit the inline budget; reached only through it. */
    private static DoubleDualQuat makeRotationLookAlong_lh_degenerate_s76e68778_1_mulAdd(double epsilon, double _t16, double _t18, double _t19, double _t20, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t32, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return makeRotationLookAlong_lh_degenerate_s4577925b_2_mulAdd(_t18, _t24, _t27, _t28, _t32, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t54 * _t28 - _t53 * _t27, _t53 * _t26 - _t56 * _t28, _t22 * _t24 + _t73, _t22 * _t24 - _t73, _t81, 0.5 / java.lang.Math.sqrt(_t81));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleDualQuat makeRotationLookAlong_rh_fma(Double3 dir, Double3 up, double epsilon) {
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
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t31 = java.lang.Math.fma(dirY, _t22, -(dirZ * _t23));
        double _t32 = java.lang.Math.fma(dirX, _t23, -(dirY * _t24));
        double _t33 = java.lang.Math.fma(dirZ, _t24, -dirX * _t22);
        double _t36 = java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33));
        if (!(_t36 > java.lang.Math.fma(epsilon + 5.048709793414476E-29, java.lang.Math.fma(_t8, _t8, _t36), 2.2250738585072014E-308))) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_rh_sacb5e2cf_1_fma(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t7), _t31, _t32, _t33, 1.0 / java.lang.Math.sqrt(_t36));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleDualQuat makeRotationLookAlong_rh_mulAdd(Double3 dir, Double3 up, double epsilon) {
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
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upY - dirY * _sp0;
        double _t24 = upX - dirX * _sp0;
        double _t31 = dirY * _t22 - dirZ * _t23;
        double _t32 = dirX * _t23 - dirY * _t24;
        double _t33 = dirZ * _t24 - dirX * _t22;
        double _t36 = _t32 * _t32 + (_t31 * _t31 + _t33 * _t33);
        if (!(_t36 > (epsilon + 5.048709793414476E-29) * (_t8 * _t8 + _t36) + 2.2250738585072014E-308)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_rh_sacb5e2cf_1_mulAdd(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t7), _t31, _t32, _t33, 1.0 / java.lang.Math.sqrt(_t36));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleDualQuat makeRotationLookAlong_rh_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t7 = java.lang.Math.fma(dirZ, dirZ, java.lang.Math.fma(dirX, dirX, dirY * dirY));
        double _t8 = java.lang.Math.fma(dirZ, upZ, java.lang.Math.fma(dirX, upX, dirY * upY));
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t22 = java.lang.Math.fma(-dirZ, _sp0, upZ);
        double _t23 = java.lang.Math.fma(-dirY, _sp0, upY);
        double _t24 = java.lang.Math.fma(-dirX, _sp0, upX);
        double _t31 = java.lang.Math.fma(dirY, _t22, -(dirZ * _t23));
        double _t32 = java.lang.Math.fma(dirX, _t23, -(dirY * _t24));
        double _t33 = java.lang.Math.fma(dirZ, _t24, -dirX * _t22);
        double _t36 = java.lang.Math.fma(_t32, _t32, java.lang.Math.fma(_t31, _t31, _t33 * _t33));
        if (!(_t36 > java.lang.Math.fma(epsilon + 5.048709793414476E-29, java.lang.Math.fma(_t8, _t8, _t36), 2.2250738585072014E-308))) return makeRotationLookAlong_rh_degenerate_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_rh_sacb5e2cf_1_fma(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t7), _t31, _t32, _t33, 1.0 / java.lang.Math.sqrt(_t36));
    }

    /**
     * Private body of {@code makeRotationLookAlong} for {@code Handedness.RIGHT_HANDED}; reached
     * only through the public {@code makeRotationLookAlong} dispatcher.
     */
    private static DoubleDualQuat makeRotationLookAlong_rh_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
        double _t7 = dirZ * dirZ + (dirX * dirX + dirY * dirY);
        double _t8 = dirZ * upZ + (dirX * upX + dirY * upY);
        double _sp0 = _t8 / _t7;
        if (!(_t7 > 2.2250738585072014E-308 && _t7 < Double.POSITIVE_INFINITY)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        double _t22 = upZ - dirZ * _sp0;
        double _t23 = upY - dirY * _sp0;
        double _t24 = upX - dirX * _sp0;
        double _t31 = dirY * _t22 - dirZ * _t23;
        double _t32 = dirX * _t23 - dirY * _t24;
        double _t33 = dirZ * _t24 - dirX * _t22;
        double _t36 = _t32 * _t32 + (_t31 * _t31 + _t33 * _t33);
        if (!(_t36 > (epsilon + 5.048709793414476E-29) * (_t8 * _t8 + _t36) + 2.2250738585072014E-308)) return makeRotationLookAlong_rh_degenerate_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon);
        return makeRotationLookAlong_rh_sacb5e2cf_1_mulAdd(dirX, dirY, dirZ, 1.0 / java.lang.Math.sqrt(_t7), _t31, _t32, _t33, 1.0 / java.lang.Math.sqrt(_t36));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static DoubleDualQuat makeRotationLookAlong_rh_sacb5e2cf_1_fma(double dirX, double dirY, double dirZ, double _t13, double _t31, double _t32, double _t33, double _t40) {
        double _t0 = -dirZ;
        double _t14 = dirX * _t13;
        double _t15 = dirZ * _t13;
        double _t16 = dirY * _t13;
        double _t17 = java.lang.Math.fma(dirZ, _t13, 1.0);
        double _t41 = _t32 * _t40;
        double _t42 = _t31 * _t40;
        double _t43 = _t33 * _t40;
        double _t58 = java.lang.Math.fma(_t16, _t42, -_t14 * _t43);
        double _t59 = java.lang.Math.fma(_t15, _t43, -_t16 * _t41);
        double _t71 = java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t14, -_t41, java.lang.Math.fma(_t15, _t42, _t17)));
        double _t72 = java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(_t31, _t40, java.lang.Math.fma(_t0, _t13, 1.0))));
        double _t73 = java.lang.Math.fma(_t14, _t41, java.lang.Math.fma(-_t15, _t42, java.lang.Math.fma(-_t31, _t40, _t17)));
        return makeRotationLookAlong_rh_sf0b2d43c_2_fma(_t13, _t31, _t40, _t0, _t14, _t15, _t41, _t42, java.lang.Math.fma(dirX, _t13, _t41), java.lang.Math.fma(_t32, _t40, -_t14), java.lang.Math.fma(_t14, _t41, -_t15 * _t42), java.lang.Math.fma(-dirY, _t13, _t58), -_t16 - _t58, java.lang.Math.fma(_t33, _t40, _t59), java.lang.Math.fma(-_t33, _t40, _t59), _t71, _t72, _t73, 0.5 / java.lang.Math.sqrt(_t71), 0.5 / java.lang.Math.sqrt(_t72), 0.5 / java.lang.Math.sqrt(_t73));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh}, split to fit the inline budget; reached only through it. */
    private static DoubleDualQuat makeRotationLookAlong_rh_sacb5e2cf_1_mulAdd(double dirX, double dirY, double dirZ, double _t13, double _t31, double _t32, double _t33, double _t40) {
        double _t0 = -dirZ;
        double _t14 = dirX * _t13;
        double _t15 = dirZ * _t13;
        double _t16 = dirY * _t13;
        double _t17 = dirZ * _t13 + 1.0;
        double _t41 = _t32 * _t40;
        double _t42 = _t31 * _t40;
        double _t43 = _t33 * _t40;
        double _t58 = _t16 * _t42 - _t14 * _t43;
        double _t59 = _t15 * _t43 - _t16 * _t41;
        double _t71 = _t31 * _t40 + (_t15 * _t42 + _t17 - _t14 * _t41);
        double _t72 = _t14 * _t41 + (_t31 * _t40 + (_t0 * _t13 + 1.0) - _t15 * _t42);
        double _t73 = _t14 * _t41 + (_t17 - _t31 * _t40 - _t15 * _t42);
        return makeRotationLookAlong_rh_sf0b2d43c_2_mulAdd(_t13, _t31, _t40, _t0, _t14, _t15, _t41, _t42, dirX * _t13 + _t41, _t32 * _t40 - _t14, _t14 * _t41 - _t15 * _t42, _t58 - dirY * _t13, -_t16 - _t58, _t33 * _t40 + _t59, _t59 - _t33 * _t40, _t71, _t72, _t73, 0.5 / java.lang.Math.sqrt(_t71), 0.5 / java.lang.Math.sqrt(_t72), 0.5 / java.lang.Math.sqrt(_t73));
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    private static DoubleDualQuat makeRotationLookAlong_rh_degenerate_fma(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        return makeRotationLookAlong_rh_degenerate_sf59a41da_1_fma(epsilon, _t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, java.lang.Math.fma(_t18, _t24, 1.0), _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, java.lang.Math.fma(_t33, _t33, java.lang.Math.fma(_t34, _t34, _t35 * _t35)));
    }

    /**
     * Degenerate-input path of {@code makeRotationLookAlong}: its methods leave here when their
     * input spans no proper basis (a zero direction, an up vector parallel to it or zero, NaN);
     * reached only through them.
     */
    private static DoubleDualQuat makeRotationLookAlong_rh_degenerate_mulAdd(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) {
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
        return makeRotationLookAlong_rh_degenerate_sf59a41da_1_mulAdd(epsilon, _t16, _t18, _t20, _t21, _t22, _t23, _t24, _t20 * _t24, _t27, _t28, _t29, _t30, _t18 * _t24 + 1.0, _t33, _t34, _t35, _t29 > _t30 ? _t27 : -_t28, _t33 * _t33 + (_t34 * _t34 + _t35 * _t35));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private static DoubleDualQuat makeRotationLookAlong_rh_degenerate_sf59a41da_1_fma(double epsilon, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return makeRotationLookAlong_rh_degenerate_sbd49e209_2_fma(_t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, java.lang.Math.fma(_t52, _t48, _t27), java.lang.Math.fma(_t52, _t48, -_t27), java.lang.Math.fma(_t53, _t27, _t54 * -_t28), java.lang.Math.fma(_t56, _t28, _t53 * -_t26), java.lang.Math.fma(_t20, -_t24, _t73), -_t26 - _t73, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t53, _t27, java.lang.Math.fma(_t54, _t28, _t31))), java.lang.Math.fma(_t53, _t27, java.lang.Math.fma(_t54, -_t28, java.lang.Math.fma(_t52, _t49, java.lang.Math.fma(-_t18, _t24, 1.0)))));
    }

    /** Piece 2 of {@code makeRotationLookAlong_rh_degenerate}, split to fit the inline budget; reached only through it. */
    private static DoubleDualQuat makeRotationLookAlong_rh_degenerate_sf59a41da_1_mulAdd(double epsilon, double _t16, double _t18, double _t20, double _t21, double _t22, double _t23, double _t24, double _t26, double _t27, double _t28, double _t29, double _t30, double _t31, double _t33, double _t34, double _t35, double _t43, double _t46) {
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
        return makeRotationLookAlong_rh_degenerate_sbd49e209_2_mulAdd(_t18, _t24, _t27, _t28, _t31, _t49, _t50, _t52, _t53, _t54, _t52 * _t48 + _t27, _t52 * _t48 - _t27, _t53 * _t27 - _t54 * _t28, _t56 * _t28 - _t53 * _t26, _t73 - _t20 * _t24, -_t26 - _t73, _t52 * _t49 + (_t54 * _t28 + _t31 - _t53 * _t27), _t53 * _t27 + (_t52 * _t49 + (1.0 - _t18 * _t24) - _t54 * _t28));
    }

    /**
     * Create a view rotation looking along {@code dir} from the origin.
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
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeRotationLookAlong(Double3 dir, Double3 up, double epsilon, Handedness handedness) {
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
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeRotationLookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon, Handedness handedness) {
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
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeRotationLookAlong(Double3 dir, Double3 up, double epsilon) { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dir, up, epsilon) : makeRotationLookAlong_rh_mulAdd(dir, up, epsilon); }

    /**
     * Create a view rotation looking along ({@code dirX}, {@code dirY}, {@code dirZ}) from the
     * origin.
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
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeRotationLookAlong(double dirX, double dirY, double dirZ, double upX, double upY, double upZ, double epsilon) { return org.joml2.internal.FmaSwitch.ON ? makeRotationLookAlong_rh_fma(dirX, dirY, dirZ, upX, upY, upZ, epsilon) : makeRotationLookAlong_rh_mulAdd(dirX, dirY, dirZ, upX, upY, upZ, epsilon); }

    /**
     * Create a rotation of {@code angle} radians about the X axis.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeRotationX(double angle) {
        double _t0 = 0.5 * angle;
        return new DoubleDualQuat(Math.sinWithCos(_t0), 0.0, 0.0, Math.cosWithSin(_t0), 0.0, 0.0, 0.0, 0.0);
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
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeRotationXYZ(double angleX, double angleY, double angleZ) {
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
            return new DoubleDualQuat(java.lang.Math.fma(_t9, _t5, _t10 * _t8), java.lang.Math.fma(_t10, _t5, _t9 * -_t8), java.lang.Math.fma(_t11, _t5, _t12 * _t8), java.lang.Math.fma(_t12, _t5, _t11 * -_t8), 0.0, 0.0, 0.0, 0.0);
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
            return new DoubleDualQuat(_t9 * _t5 + _t10 * _t8, _t10 * _t5 - _t9 * _t8, _t11 * _t5 + _t12 * _t8, _t12 * _t5 - _t11 * _t8, 0.0, 0.0, 0.0, 0.0);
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
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeRotationXZY(double angleX, double angleZ, double angleY) {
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
            return new DoubleDualQuat(java.lang.Math.fma(_t9, _t5, -(_t10 * _t8)), java.lang.Math.fma(_t11, _t8, -(_t12 * _t5)), java.lang.Math.fma(_t9, _t8, _t10 * _t5), java.lang.Math.fma(_t12, _t8, _t11 * _t5), 0.0, 0.0, 0.0, 0.0);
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
            return new DoubleDualQuat(_t9 * _t5 - _t10 * _t8, _t11 * _t8 - _t12 * _t5, _t9 * _t8 + _t10 * _t5, _t12 * _t8 + _t11 * _t5, 0.0, 0.0, 0.0, 0.0);
        }
    }

    /**
     * Create a rotation of {@code angle} radians about the Y axis.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeRotationY(double angle) {
        double _t0 = 0.5 * angle;
        return new DoubleDualQuat(0.0, Math.sinWithCos(_t0), 0.0, Math.cosWithSin(_t0), 0.0, 0.0, 0.0, 0.0);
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
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeRotationYXZ(double angleY, double angleX, double angleZ) {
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
            return new DoubleDualQuat(java.lang.Math.fma(_t9, _t5, _t10 * _t8), java.lang.Math.fma(_t10, _t5, -(_t9 * _t8)), java.lang.Math.fma(_t11, _t8, -(_t12 * _t5)), java.lang.Math.fma(_t12, _t8, _t11 * _t5), 0.0, 0.0, 0.0, 0.0);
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
            return new DoubleDualQuat(_t9 * _t5 + _t10 * _t8, _t10 * _t5 - _t9 * _t8, _t11 * _t8 - _t12 * _t5, _t12 * _t8 + _t11 * _t5, 0.0, 0.0, 0.0, 0.0);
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
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeRotationYZX(double angleY, double angleZ, double angleX) {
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
            return new DoubleDualQuat(java.lang.Math.fma(_t9, _t5, _t10 * _t8), java.lang.Math.fma(_t11, _t5, _t12 * _t8), java.lang.Math.fma(_t12, _t5, _t11 * -_t8), java.lang.Math.fma(_t10, _t5, _t9 * -_t8), 0.0, 0.0, 0.0, 0.0);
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
            return new DoubleDualQuat(_t9 * _t5 + _t10 * _t8, _t11 * _t5 + _t12 * _t8, _t12 * _t5 - _t11 * _t8, _t10 * _t5 - _t9 * _t8, 0.0, 0.0, 0.0, 0.0);
        }
    }

    /**
     * Create a rotation of {@code angle} radians about the Z axis.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeRotationZ(double angle) {
        double _t0 = 0.5 * angle;
        return new DoubleDualQuat(0.0, 0.0, Math.sinWithCos(_t0), Math.cosWithSin(_t0), 0.0, 0.0, 0.0, 0.0);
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
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeRotationZXY(double angleZ, double angleX, double angleY) {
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
            return new DoubleDualQuat(java.lang.Math.fma(_t9, _t5, _t10 * -_t8), java.lang.Math.fma(_t11, _t5, _t12 * _t8), java.lang.Math.fma(_t9, _t8, _t10 * _t5), java.lang.Math.fma(_t12, _t5, _t11 * -_t8), 0.0, 0.0, 0.0, 0.0);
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
            return new DoubleDualQuat(_t9 * _t5 - _t10 * _t8, _t11 * _t5 + _t12 * _t8, _t9 * _t8 + _t10 * _t5, _t12 * _t5 - _t11 * _t8, 0.0, 0.0, 0.0, 0.0);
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
     * @return the resulting dual quaternion
     */
    public static DoubleDualQuat makeRotationZYX(double angleZ, double angleY, double angleX) {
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
            return new DoubleDualQuat(java.lang.Math.fma(_t9, _t5, -(_t10 * _t8)), java.lang.Math.fma(_t11, _t8, _t12 * _t5), java.lang.Math.fma(_t12, _t8, -(_t11 * _t5)), java.lang.Math.fma(_t10, _t5, _t9 * _t8), 0.0, 0.0, 0.0, 0.0);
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
            return new DoubleDualQuat(_t9 * _t5 - _t10 * _t8, _t11 * _t8 + _t12 * _t5, _t12 * _t8 - _t11 * _t5, _t10 * _t5 + _t9 * _t8, 0.0, 0.0, 0.0, 0.0);
        }
    }

    /**
     * Pre-multiply the rotation represented by the quaternion {@code rotation} onto this dual
     * quaternion.
     * <p>
     * The result is {@code R * Q}, where {@code Q} is this dual quaternion and {@code R} is the
     * rotation. In {@code R * Q * v}, {@code R} acts last.
     * <p>
     * Valid input: {@code rotation} must have unit length.
     *
     * @param rotation the rotation
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat preRotate(DoubleQuat rotation) {
        return preRotate(rotation.x(), rotation.y(), rotation.z(), rotation.w());
    }

    /** Private tail of {@code preRotate}; reached only through it. */
    private DoubleDualQuat preRotate_s3241000a_tail_fma(double rotationX, double rotationW, double rotationY, double rotationZ, double _sfx0, double _sfx1, double _sfx2, double _sfx3) {
        double _sfx4 = java.lang.Math.fma(rotationX, this.dW, rotationW * this.dX) + java.lang.Math.fma(rotationY, this.dZ, -rotationZ * this.dY);
        double _sfx5 = java.lang.Math.fma(rotationY, this.dW, rotationZ * this.dX) + java.lang.Math.fma(rotationW, this.dY, -rotationX * this.dZ);
        double _sfx6 = java.lang.Math.fma(rotationX, this.dY, rotationW * this.dZ) + java.lang.Math.fma(rotationZ, this.dW, -rotationY * this.dX);
        double _sfx7 = java.lang.Math.fma(rotationW, this.dW, -rotationX * this.dX) - java.lang.Math.fma(rotationY, this.dY, rotationZ * this.dZ);
        return new DoubleDualQuat(_sfx0, _sfx1, _sfx2, _sfx3, _sfx4, _sfx5, _sfx6, _sfx7);
    }

    /** Private tail of {@code preRotate}; reached only through it. */
    private DoubleDualQuat preRotate_s3241000a_tail_mulAdd(double rotationX, double rotationW, double rotationY, double rotationZ, double _sfx0, double _sfx1, double _sfx2, double _sfx3) {
        double _sfx4 = rotationX * this.dW + rotationW * this.dX + (rotationY * this.dZ - rotationZ * this.dY);
        double _sfx5 = rotationY * this.dW + rotationZ * this.dX + (rotationW * this.dY - rotationX * this.dZ);
        double _sfx6 = rotationX * this.dY + rotationW * this.dZ + (rotationZ * this.dW - rotationY * this.dX);
        double _sfx7 = rotationW * this.dW - rotationX * this.dX - (rotationY * this.dY + rotationZ * this.dZ);
        return new DoubleDualQuat(_sfx0, _sfx1, _sfx2, _sfx3, _sfx4, _sfx5, _sfx6, _sfx7);
    }

    /**
     * Pre-multiply the rotation represented by the quaternion ({@code rotationX},
     * {@code rotationY}, {@code rotationZ}, {@code rotationW}) onto this dual quaternion.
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
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat preRotate(double rotationX, double rotationY, double rotationZ, double rotationW) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _sfx0 = java.lang.Math.fma(rotationX, this.rW, rotationW * this.rX) + java.lang.Math.fma(rotationY, this.rZ, -rotationZ * this.rY);
            double _sfx1 = java.lang.Math.fma(rotationY, this.rW, rotationZ * this.rX) + java.lang.Math.fma(rotationW, this.rY, -rotationX * this.rZ);
            double _sfx2 = java.lang.Math.fma(rotationX, this.rY, rotationW * this.rZ) + java.lang.Math.fma(rotationZ, this.rW, -rotationY * this.rX);
            double _sfx3 = java.lang.Math.fma(rotationW, this.rW, -rotationX * this.rX) - java.lang.Math.fma(rotationY, this.rY, rotationZ * this.rZ);
            return preRotate_s3241000a_tail_fma(rotationX, rotationW, rotationY, rotationZ, _sfx0, _sfx1, _sfx2, _sfx3);
        } else {
            double _sfx0 = rotationX * this.rW + rotationW * this.rX + (rotationY * this.rZ - rotationZ * this.rY);
            double _sfx1 = rotationY * this.rW + rotationZ * this.rX + (rotationW * this.rY - rotationX * this.rZ);
            double _sfx2 = rotationX * this.rY + rotationW * this.rZ + (rotationZ * this.rW - rotationY * this.rX);
            double _sfx3 = rotationW * this.rW - rotationX * this.rX - (rotationY * this.rY + rotationZ * this.rZ);
            return preRotate_s3241000a_tail_mulAdd(rotationX, rotationW, rotationY, rotationZ, _sfx0, _sfx1, _sfx2, _sfx3);
        }
    }

    /**
     * Apply the rotation represented by the quaternion {@code rotation} to this dual quaternion.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this dual quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: {@code rotation} must have unit length.
     *
     * @param rotation the rotation to apply
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat rotate(DoubleQuat rotation) {
        return rotate(rotation.x(), rotation.y(), rotation.z(), rotation.w());
    }

    /** Private tail of {@code rotate}; reached only through it. */
    private DoubleDualQuat rotate_s3241000a_tail_fma(double rotationX, double rotationW, double rotationZ, double rotationY, double _sfx0, double _sfx1, double _sfx2, double _sfx3) {
        double _sfx4 = java.lang.Math.fma(rotationX, this.dW, rotationW * this.dX) + java.lang.Math.fma(rotationZ, this.dY, -rotationY * this.dZ);
        double _sfx5 = java.lang.Math.fma(rotationX, this.dZ, rotationW * this.dY) + java.lang.Math.fma(rotationY, this.dW, -rotationZ * this.dX);
        double _sfx6 = java.lang.Math.fma(rotationY, this.dX, rotationZ * this.dW) + java.lang.Math.fma(rotationW, this.dZ, -rotationX * this.dY);
        double _sfx7 = java.lang.Math.fma(rotationW, this.dW, -rotationX * this.dX) - java.lang.Math.fma(rotationY, this.dY, rotationZ * this.dZ);
        return new DoubleDualQuat(_sfx0, _sfx1, _sfx2, _sfx3, _sfx4, _sfx5, _sfx6, _sfx7);
    }

    /** Private tail of {@code rotate}; reached only through it. */
    private DoubleDualQuat rotate_s3241000a_tail_mulAdd(double rotationX, double rotationW, double rotationZ, double rotationY, double _sfx0, double _sfx1, double _sfx2, double _sfx3) {
        double _sfx4 = rotationX * this.dW + rotationW * this.dX + (rotationZ * this.dY - rotationY * this.dZ);
        double _sfx5 = rotationX * this.dZ + rotationW * this.dY + (rotationY * this.dW - rotationZ * this.dX);
        double _sfx6 = rotationY * this.dX + rotationZ * this.dW + (rotationW * this.dZ - rotationX * this.dY);
        double _sfx7 = rotationW * this.dW - rotationX * this.dX - (rotationY * this.dY + rotationZ * this.dZ);
        return new DoubleDualQuat(_sfx0, _sfx1, _sfx2, _sfx3, _sfx4, _sfx5, _sfx6, _sfx7);
    }

    /**
     * Apply the rotation represented by the quaternion ({@code rotationX}, {@code rotationY},
     * {@code rotationZ}, {@code rotationW}) to this dual quaternion.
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
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat rotate(double rotationX, double rotationY, double rotationZ, double rotationW) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _sfx0 = java.lang.Math.fma(rotationX, this.rW, rotationW * this.rX) + java.lang.Math.fma(rotationZ, this.rY, -rotationY * this.rZ);
            double _sfx1 = java.lang.Math.fma(rotationX, this.rZ, rotationW * this.rY) + java.lang.Math.fma(rotationY, this.rW, -rotationZ * this.rX);
            double _sfx2 = java.lang.Math.fma(rotationY, this.rX, rotationZ * this.rW) + java.lang.Math.fma(rotationW, this.rZ, -rotationX * this.rY);
            double _sfx3 = java.lang.Math.fma(rotationW, this.rW, -rotationX * this.rX) - java.lang.Math.fma(rotationY, this.rY, rotationZ * this.rZ);
            return rotate_s3241000a_tail_fma(rotationX, rotationW, rotationZ, rotationY, _sfx0, _sfx1, _sfx2, _sfx3);
        } else {
            double _sfx0 = rotationX * this.rW + rotationW * this.rX + (rotationZ * this.rY - rotationY * this.rZ);
            double _sfx1 = rotationX * this.rZ + rotationW * this.rY + (rotationY * this.rW - rotationZ * this.rX);
            double _sfx2 = rotationY * this.rX + rotationZ * this.rW + (rotationW * this.rZ - rotationX * this.rY);
            double _sfx3 = rotationW * this.rW - rotationX * this.rX - (rotationY * this.rY + rotationZ * this.rZ);
            return rotate_s3241000a_tail_mulAdd(rotationX, rotationW, rotationZ, rotationY, _sfx0, _sfx1, _sfx2, _sfx3);
        }
    }

    /**
     * Apply a rotation of {@code angle} radians about the axis {@code axis} to this dual
     * quaternion.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this dual quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: {@code axis} must have unit length.
     *
     * @param angle the angle in radians
     * @param axis the rotation axis
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat rotateAxis(double angle, Double3 axis) {
        double axisX = axis.x();
        double axisY = axis.y();
        double axisZ = axis.z();
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return rotateX(axisX * angle);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return rotateY(axisY * angle);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return rotateZ(axisZ * angle);
        if (org.joml2.internal.FmaSwitch.ON) return rotateAxis_fma(angle, axisX, axisY, axisZ);
        return rotateAxis_mulAdd(angle, axisX, axisY, axisZ);
    }

    /** Private tail of {@code rotateAxis}; reached only through it. */
    private DoubleDualQuat rotateAxis_s56e2ebbb_tail_fma(double _t1, double axisX, double axisZ, double axisY, double _t2, double _sfx0, double _sfx1, double _sfx2, double _sfx3) {
        double _sfx4 = java.lang.Math.fma(this.dX, _t1, java.lang.Math.fma(axisX, this.dW, java.lang.Math.fma(axisZ, this.dY, -axisY * this.dZ)) * _t2);
        double _sfx5 = java.lang.Math.fma(this.dY, _t1, java.lang.Math.fma(axisY, this.dW, java.lang.Math.fma(axisX, this.dZ, -axisZ * this.dX)) * _t2);
        double _sfx6 = java.lang.Math.fma(this.dZ, _t1, java.lang.Math.fma(axisZ, this.dW, java.lang.Math.fma(axisY, this.dX, -axisX * this.dY)) * _t2);
        double _sfx7 = java.lang.Math.fma(this.dW, _t1, -java.lang.Math.fma(axisZ, this.dZ, java.lang.Math.fma(axisX, this.dX, axisY * this.dY)) * _t2);
        return new DoubleDualQuat(_sfx0, _sfx1, _sfx2, _sfx3, _sfx4, _sfx5, _sfx6, _sfx7);
    }

    /**
     * Apply a rotation of {@code angle} radians about the axis ({@code axisX}, {@code axisY},
     * {@code axisZ}) to this dual quaternion.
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
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat rotateAxis(double angle, double axisX, double axisY, double axisZ) {
        if (axisY == 0 && axisZ == 0 && java.lang.Math.abs(axisX) == 1) return rotateX(axisX * angle);
        if (axisX == 0 && axisZ == 0 && java.lang.Math.abs(axisY) == 1) return rotateY(axisY * angle);
        if (axisX == 0 && axisY == 0 && java.lang.Math.abs(axisZ) == 1) return rotateZ(axisZ * angle);
        if (org.joml2.internal.FmaSwitch.ON) return rotateAxis_fma(angle, axisX, axisY, axisZ);
        return rotateAxis_mulAdd(angle, axisX, axisY, axisZ);
    }

    /** {@code rotateAxis} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateAxis_fma(double angle, double axisX, double axisY, double axisZ) {
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        double _sfx0 = java.lang.Math.fma(this.rX, _t1, java.lang.Math.fma(axisX, this.rW, java.lang.Math.fma(axisZ, this.rY, -axisY * this.rZ)) * _t2);
        double _sfx1 = java.lang.Math.fma(this.rY, _t1, java.lang.Math.fma(axisY, this.rW, java.lang.Math.fma(axisX, this.rZ, -axisZ * this.rX)) * _t2);
        double _sfx2 = java.lang.Math.fma(this.rZ, _t1, java.lang.Math.fma(axisZ, this.rW, java.lang.Math.fma(axisY, this.rX, -axisX * this.rY)) * _t2);
        double _sfx3 = java.lang.Math.fma(this.rW, _t1, -java.lang.Math.fma(axisZ, this.rZ, java.lang.Math.fma(axisX, this.rX, axisY * this.rY)) * _t2);
        return rotateAxis_s56e2ebbb_tail_fma(_t1, axisX, axisZ, axisY, _t2, _sfx0, _sfx1, _sfx2, _sfx3);
    }

    /** {@code rotateAxis} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateAxis_mulAdd(double angle, double axisX, double axisY, double axisZ) {
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        double _sfx0 = this.rX * _t1 + (axisX * this.rW + (axisZ * this.rY - axisY * this.rZ)) * _t2;
        double _sfx1 = this.rY * _t1 + (axisY * this.rW + (axisX * this.rZ - axisZ * this.rX)) * _t2;
        double _sfx2 = this.rZ * _t1 + (axisZ * this.rW + (axisY * this.rX - axisX * this.rY)) * _t2;
        double _sfx3 = this.rW * _t1 - (axisZ * this.rZ + (axisX * this.rX + axisY * this.rY)) * _t2;
        double _sfx4 = this.dX * _t1 + (axisX * this.dW + (axisZ * this.dY - axisY * this.dZ)) * _t2;
        double _sfx5 = this.dY * _t1 + (axisY * this.dW + (axisX * this.dZ - axisZ * this.dX)) * _t2;
        double _sfx6 = this.dZ * _t1 + (axisZ * this.dW + (axisY * this.dX - axisX * this.dY)) * _t2;
        double _sfx7 = this.dW * _t1 - (axisZ * this.dZ + (axisX * this.dX + axisY * this.dY)) * _t2;
        return new DoubleDualQuat(_sfx0, _sfx1, _sfx2, _sfx3, _sfx4, _sfx5, _sfx6, _sfx7);
    }

    /**
     * Apply a rotation of {@code angle} radians about the X axis to this dual quaternion.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this dual quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat rotateX(double angle) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateX_mulAdd(angle);
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        return new DoubleDualQuat(java.lang.Math.fma(this.rX, _t1, this.rW * _t2), java.lang.Math.fma(this.rY, _t1, this.rZ * _t2), java.lang.Math.fma(this.rZ, _t1, -(this.rY * _t2)), java.lang.Math.fma(this.rW, _t1, -(this.rX * _t2)), java.lang.Math.fma(this.dX, _t1, this.dW * _t2), java.lang.Math.fma(this.dY, _t1, this.dZ * _t2), java.lang.Math.fma(this.dZ, _t1, -(this.dY * _t2)), java.lang.Math.fma(this.dW, _t1, -(this.dX * _t2)));
    }

    /** {@code rotateX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateX_mulAdd(double angle) {
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        return new DoubleDualQuat(this.rX * _t1 + this.rW * _t2, this.rY * _t1 + this.rZ * _t2, this.rZ * _t1 - this.rY * _t2, this.rW * _t1 - this.rX * _t2, this.dX * _t1 + this.dW * _t2, this.dY * _t1 + this.dZ * _t2, this.dZ * _t1 - this.dY * _t2, this.dW * _t1 - this.dX * _t2);
    }

    /**
     * Private tail of {@code rotateXYZ}. Shared by the identical private paths of
     * {@code rotateXYZ}, {@code rotateXZY}, {@code rotateYXZ}, {@code rotateYZX}, {@code rotateZXY}
     * and {@code rotateZYX}; reached only through them.
     */
    private DoubleDualQuat rotateXYZ_s361a4ff5_tail_fma(double _t22, double _t20, double _t21, double _t19, double _sfx0, double _sfx1) {
        double _sfx2 = java.lang.Math.fma(this.rX, _t22, this.rW * _t20) + java.lang.Math.fma(this.rZ, _t21, -(this.rY * _t19));
        double _sfx3 = java.lang.Math.fma(this.rW, _t21, -this.rX * _t19) - java.lang.Math.fma(this.rY, _t22, this.rZ * _t20);
        double _sfx4 = java.lang.Math.fma(this.dX, _t21, this.dW * _t19) + java.lang.Math.fma(this.dY, _t20, -(this.dZ * _t22));
        double _sfx5 = java.lang.Math.fma(this.dY, _t21, this.dZ * _t19) + java.lang.Math.fma(this.dW, _t22, -this.dX * _t20);
        double _sfx6 = java.lang.Math.fma(this.dX, _t22, this.dW * _t20) + java.lang.Math.fma(this.dZ, _t21, -(this.dY * _t19));
        double _sfx7 = java.lang.Math.fma(this.dW, _t21, -this.dX * _t19) - java.lang.Math.fma(this.dY, _t22, this.dZ * _t20);
        return new DoubleDualQuat(_sfx0, _sfx1, _sfx2, _sfx3, _sfx4, _sfx5, _sfx6, _sfx7);
    }

    /**
     * Private tail of {@code rotateXYZ}. Shared by the identical private paths of
     * {@code rotateXYZ}, {@code rotateXZY}, {@code rotateYXZ}, {@code rotateYZX}, {@code rotateZXY}
     * and {@code rotateZYX}; reached only through them.
     */
    private DoubleDualQuat rotateXYZ_s361a4ff5_tail_mulAdd(double _t22, double _t20, double _t21, double _t19, double _sfx0, double _sfx1) {
        double _sfx2 = this.rX * _t22 + this.rW * _t20 + (this.rZ * _t21 - this.rY * _t19);
        double _sfx3 = this.rW * _t21 - this.rX * _t19 - (this.rY * _t22 + this.rZ * _t20);
        double _sfx4 = this.dX * _t21 + this.dW * _t19 + (this.dY * _t20 - this.dZ * _t22);
        double _sfx5 = this.dY * _t21 + this.dZ * _t19 + (this.dW * _t22 - this.dX * _t20);
        double _sfx6 = this.dX * _t22 + this.dW * _t20 + (this.dZ * _t21 - this.dY * _t19);
        double _sfx7 = this.dW * _t21 - this.dX * _t19 - (this.dY * _t22 + this.dZ * _t20);
        return new DoubleDualQuat(_sfx0, _sfx1, _sfx2, _sfx3, _sfx4, _sfx5, _sfx6, _sfx7);
    }

    /**
     * Apply a rotation of {@code angleX}, {@code angleY} and {@code angleZ} radians about the X, Y
     * and Z axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rx * Ry * Rz}, so a vector is rotated about the fixed Z axis first,
     * then Y, then X), to this dual quaternion.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this dual quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat rotateXYZ(double angleX, double angleY, double angleZ) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateXYZ_mulAdd(angleX, angleY, angleZ);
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
        double _sfx0 = java.lang.Math.fma(this.rX, _t21, this.rW * _t19) + java.lang.Math.fma(this.rY, _t20, -(this.rZ * _t22));
        double _sfx1 = java.lang.Math.fma(this.rY, _t21, this.rZ * _t19) + java.lang.Math.fma(this.rW, _t22, -this.rX * _t20);
        return rotateXYZ_s361a4ff5_tail_fma(_t22, _t20, _t21, _t19, _sfx0, _sfx1);
    }

    /** {@code rotateXYZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateXYZ_mulAdd(double angleX, double angleY, double angleZ) {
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
        double _sfx0 = this.rX * _t21 + this.rW * _t19 + (this.rY * _t20 - this.rZ * _t22);
        double _sfx1 = this.rY * _t21 + this.rZ * _t19 + (this.rW * _t22 - this.rX * _t20);
        return rotateXYZ_s361a4ff5_tail_mulAdd(_t22, _t20, _t21, _t19, _sfx0, _sfx1);
    }

    /**
     * Apply a rotation of {@code angleX}, {@code angleZ} and {@code angleY} radians about the X, Z
     * and Y axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rx * Rz * Ry}, so a vector is rotated about the fixed Y axis first,
     * then Z, then X), to this dual quaternion.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this dual quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat rotateXZY(double angleX, double angleZ, double angleY) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateXZY_mulAdd(angleX, angleZ, angleY);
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
        double _sfx0 = java.lang.Math.fma(this.rX, _t19, this.rW * _t21) + java.lang.Math.fma(this.rY, _t20, -(this.rZ * _t22));
        double _sfx1 = java.lang.Math.fma(this.rY, _t19, this.rZ * _t21) + java.lang.Math.fma(this.rW, _t22, -this.rX * _t20);
        return rotateXYZ_s361a4ff5_tail_fma(_t22, _t20, _t19, _t21, _sfx0, _sfx1);
    }

    /** {@code rotateXZY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateXZY_mulAdd(double angleX, double angleZ, double angleY) {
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
        double _sfx0 = this.rX * _t19 + this.rW * _t21 + (this.rY * _t20 - this.rZ * _t22);
        double _sfx1 = this.rY * _t19 + this.rZ * _t21 + (this.rW * _t22 - this.rX * _t20);
        return rotateXYZ_s361a4ff5_tail_mulAdd(_t22, _t20, _t19, _t21, _sfx0, _sfx1);
    }

    /**
     * Apply a rotation of {@code angle} radians about the Y axis to this dual quaternion.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this dual quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat rotateY(double angle) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateY_mulAdd(angle);
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        return new DoubleDualQuat(java.lang.Math.fma(this.rX, _t1, -(this.rZ * _t2)), java.lang.Math.fma(this.rY, _t1, this.rW * _t2), java.lang.Math.fma(this.rX, _t2, this.rZ * _t1), java.lang.Math.fma(this.rW, _t1, -(this.rY * _t2)), java.lang.Math.fma(this.dX, _t1, -(this.dZ * _t2)), java.lang.Math.fma(this.dY, _t1, this.dW * _t2), java.lang.Math.fma(this.dX, _t2, this.dZ * _t1), java.lang.Math.fma(this.dW, _t1, -(this.dY * _t2)));
    }

    /** {@code rotateY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateY_mulAdd(double angle) {
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        return new DoubleDualQuat(this.rX * _t1 - this.rZ * _t2, this.rY * _t1 + this.rW * _t2, this.rX * _t2 + this.rZ * _t1, this.rW * _t1 - this.rY * _t2, this.dX * _t1 - this.dZ * _t2, this.dY * _t1 + this.dW * _t2, this.dX * _t2 + this.dZ * _t1, this.dW * _t1 - this.dY * _t2);
    }

    /**
     * Apply a rotation of {@code angleY}, {@code angleX} and {@code angleZ} radians about the Y, X
     * and Z axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Ry * Rx * Rz}, so a vector is rotated about the fixed Z axis first,
     * then X, then Y), to this dual quaternion.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this dual quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat rotateYXZ(double angleY, double angleX, double angleZ) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateYXZ_mulAdd(angleY, angleX, angleZ);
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
        double _sfx0 = java.lang.Math.fma(this.rX, _t19, this.rW * _t20) + java.lang.Math.fma(this.rY, _t21, -(this.rZ * _t22));
        double _sfx1 = java.lang.Math.fma(this.rY, _t19, this.rZ * _t20) + java.lang.Math.fma(this.rW, _t22, -this.rX * _t21);
        return rotateXYZ_s361a4ff5_tail_fma(_t22, _t21, _t19, _t20, _sfx0, _sfx1);
    }

    /** {@code rotateYXZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateYXZ_mulAdd(double angleY, double angleX, double angleZ) {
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
        double _sfx0 = this.rX * _t19 + this.rW * _t20 + (this.rY * _t21 - this.rZ * _t22);
        double _sfx1 = this.rY * _t19 + this.rZ * _t20 + (this.rW * _t22 - this.rX * _t21);
        return rotateXYZ_s361a4ff5_tail_mulAdd(_t22, _t21, _t19, _t20, _sfx0, _sfx1);
    }

    /**
     * Apply a rotation of {@code angleY}, {@code angleZ} and {@code angleX} radians about the Y, Z
     * and X axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Ry * Rz * Rx}, so a vector is rotated about the fixed X axis first,
     * then Z, then Y), to this dual quaternion.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this dual quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleX the angle in radians to rotate about the X axis
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat rotateYZX(double angleY, double angleZ, double angleX) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateYZX_mulAdd(angleY, angleZ, angleX);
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
        double _sfx0 = java.lang.Math.fma(this.rX, _t21, this.rW * _t19) + java.lang.Math.fma(this.rY, _t22, -(this.rZ * _t20));
        double _sfx1 = java.lang.Math.fma(this.rY, _t21, this.rZ * _t19) + java.lang.Math.fma(this.rW, _t20, -this.rX * _t22);
        return rotateXYZ_s361a4ff5_tail_fma(_t20, _t22, _t21, _t19, _sfx0, _sfx1);
    }

    /** {@code rotateYZX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateYZX_mulAdd(double angleY, double angleZ, double angleX) {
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
        double _sfx0 = this.rX * _t21 + this.rW * _t19 + (this.rY * _t22 - this.rZ * _t20);
        double _sfx1 = this.rY * _t21 + this.rZ * _t19 + (this.rW * _t20 - this.rX * _t22);
        return rotateXYZ_s361a4ff5_tail_mulAdd(_t20, _t22, _t21, _t19, _sfx0, _sfx1);
    }

    /**
     * Apply a rotation of {@code angle} radians about the Z axis to this dual quaternion.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this dual quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angle the angle in radians
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat rotateZ(double angle) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateZ_mulAdd(angle);
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        return new DoubleDualQuat(java.lang.Math.fma(this.rX, _t1, this.rY * _t2), java.lang.Math.fma(this.rY, _t1, -(this.rX * _t2)), java.lang.Math.fma(this.rZ, _t1, this.rW * _t2), java.lang.Math.fma(this.rW, _t1, -(this.rZ * _t2)), java.lang.Math.fma(this.dX, _t1, this.dY * _t2), java.lang.Math.fma(this.dY, _t1, -(this.dX * _t2)), java.lang.Math.fma(this.dZ, _t1, this.dW * _t2), java.lang.Math.fma(this.dW, _t1, -(this.dZ * _t2)));
    }

    /** {@code rotateZ} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateZ_mulAdd(double angle) {
        double _t0 = 0.5 * angle;
        double _t1 = Math.cosWithSin(_t0);
        double _t2 = Math.sinWithCos(_t0);
        return new DoubleDualQuat(this.rX * _t1 + this.rY * _t2, this.rY * _t1 - this.rX * _t2, this.rZ * _t1 + this.rW * _t2, this.rW * _t1 - this.rZ * _t2, this.dX * _t1 + this.dY * _t2, this.dY * _t1 - this.dX * _t2, this.dZ * _t1 + this.dW * _t2, this.dW * _t1 - this.dZ * _t2);
    }

    /**
     * Apply a rotation of {@code angleZ}, {@code angleX} and {@code angleY} radians about the Z, X
     * and Y axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rz * Rx * Ry}, so a vector is rotated about the fixed Y axis first,
     * then X, then Z), to this dual quaternion.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this dual quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleX the angle in radians to rotate about the X axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat rotateZXY(double angleZ, double angleX, double angleY) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateZXY_mulAdd(angleZ, angleX, angleY);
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
        double _sfx0 = java.lang.Math.fma(this.rX, _t21, this.rW * _t22) + java.lang.Math.fma(this.rY, _t19, -(this.rZ * _t20));
        double _sfx1 = java.lang.Math.fma(this.rY, _t21, this.rZ * _t22) + java.lang.Math.fma(this.rW, _t20, -this.rX * _t19);
        return rotateXYZ_s361a4ff5_tail_fma(_t20, _t19, _t21, _t22, _sfx0, _sfx1);
    }

    /** {@code rotateZXY} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateZXY_mulAdd(double angleZ, double angleX, double angleY) {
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
        double _sfx0 = this.rX * _t21 + this.rW * _t22 + (this.rY * _t19 - this.rZ * _t20);
        double _sfx1 = this.rY * _t21 + this.rZ * _t22 + (this.rW * _t20 - this.rX * _t19);
        return rotateXYZ_s361a4ff5_tail_mulAdd(_t20, _t19, _t21, _t22, _sfx0, _sfx1);
    }

    /**
     * Apply a rotation of {@code angleZ}, {@code angleY} and {@code angleX} radians about the Z, Y
     * and X axes, in that order (intrinsic rotations, each about the axes the previous ones turned:
     * the matrix product {@code Rz * Ry * Rx}, so a vector is rotated about the fixed X axis first,
     * then Y, then Z), to this dual quaternion.
     * <p>
     * The result is {@code Q * R}, where {@code Q} is this dual quaternion and {@code R} is the
     * rotation. In {@code Q * R * v}, {@code R} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param angleZ the angle in radians to rotate about the Z axis
     * @param angleY the angle in radians to rotate about the Y axis
     * @param angleX the angle in radians to rotate about the X axis
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat rotateZYX(double angleZ, double angleY, double angleX) {
        if (!org.joml2.internal.FmaSwitch.ON) return rotateZYX_mulAdd(angleZ, angleY, angleX);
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
        double _sfx0 = java.lang.Math.fma(this.rX, _t19, this.rW * _t21) + java.lang.Math.fma(this.rY, _t22, -(this.rZ * _t20));
        double _sfx1 = java.lang.Math.fma(this.rY, _t19, this.rZ * _t21) + java.lang.Math.fma(this.rW, _t20, -this.rX * _t22);
        return rotateXYZ_s361a4ff5_tail_fma(_t20, _t22, _t19, _t21, _sfx0, _sfx1);
    }

    /** {@code rotateZYX} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat rotateZYX_mulAdd(double angleZ, double angleY, double angleX) {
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
        double _sfx0 = this.rX * _t19 + this.rW * _t21 + (this.rY * _t22 - this.rZ * _t20);
        double _sfx1 = this.rY * _t19 + this.rZ * _t21 + (this.rW * _t20 - this.rX * _t22);
        return rotateXYZ_s361a4ff5_tail_mulAdd(_t20, _t22, _t19, _t21, _sfx0, _sfx1);
    }

    /**
     * Apply a translation by {@code translation} to this dual quaternion.
     * <p>
     * The result is {@code Q * T}, where {@code Q} is this dual quaternion and {@code T} is the
     * translation. In {@code Q * T * v}, {@code T} acts first.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param translation the translation offsets
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat translate(Double3 translation) {
        double translationX = translation.x();
        double translationY = translation.y();
        double translationZ = translation.z();
        if (!org.joml2.internal.FmaSwitch.ON) return translate_mulAdd(translationX, translationY, translationZ);
        double _t0 = -this.rZ;
        double _t1 = -this.rX;
        double _t2 = -this.rY;
        double _t3 = 0.5 * translationZ;
        double _t4 = 0.5 * translationY;
        double _t5 = 0.5 * translationX;
        return new DoubleDualQuat(this.rX, this.rY, this.rZ, this.rW, java.lang.Math.fma(this.rY, _t3, java.lang.Math.fma(_t0, _t4, java.lang.Math.fma(this.rW, _t5, this.dX))), java.lang.Math.fma(this.rW, _t4, java.lang.Math.fma(_t1, _t3, java.lang.Math.fma(this.rZ, _t5, this.dY))), java.lang.Math.fma(this.rX, _t4, java.lang.Math.fma(this.rW, _t3, java.lang.Math.fma(_t2, _t5, this.dZ))), java.lang.Math.fma(_t1, _t5, java.lang.Math.fma(_t2, _t4, java.lang.Math.fma(_t0, _t3, this.dW))));
    }

    /**
     * Apply a translation by ({@code translationX}, {@code translationY}, {@code translationZ}) to
     * this dual quaternion.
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
     * @return the resulting dual quaternion
     */
    public DoubleDualQuat translate(double translationX, double translationY, double translationZ) {
        if (!org.joml2.internal.FmaSwitch.ON) return translate_mulAdd(translationX, translationY, translationZ);
        double _t0 = -this.rZ;
        double _t1 = -this.rX;
        double _t2 = -this.rY;
        double _t3 = 0.5 * translationZ;
        double _t4 = 0.5 * translationY;
        double _t5 = 0.5 * translationX;
        return new DoubleDualQuat(this.rX, this.rY, this.rZ, this.rW, java.lang.Math.fma(this.rY, _t3, java.lang.Math.fma(_t0, _t4, java.lang.Math.fma(this.rW, _t5, this.dX))), java.lang.Math.fma(this.rW, _t4, java.lang.Math.fma(_t1, _t3, java.lang.Math.fma(this.rZ, _t5, this.dY))), java.lang.Math.fma(this.rX, _t4, java.lang.Math.fma(this.rW, _t3, java.lang.Math.fma(_t2, _t5, this.dZ))), java.lang.Math.fma(_t1, _t5, java.lang.Math.fma(_t2, _t4, java.lang.Math.fma(_t0, _t3, this.dW))));
    }

    /** {@code translate} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private DoubleDualQuat translate_mulAdd(double translationX, double translationY, double translationZ) {
        double _t0 = -this.rZ;
        double _t1 = -this.rX;
        double _t2 = -this.rY;
        double _t3 = 0.5 * translationZ;
        double _t4 = 0.5 * translationY;
        double _t5 = 0.5 * translationX;
        return new DoubleDualQuat(this.rX, this.rY, this.rZ, this.rW, this.rY * _t3 + (_t0 * _t4 + (this.rW * _t5 + this.dX)), this.rW * _t4 + (_t1 * _t3 + (this.rZ * _t5 + this.dY)), this.rX * _t4 + (this.rW * _t3 + (_t2 * _t5 + this.dZ)), _t1 * _t5 + (_t2 * _t4 + (_t0 * _t3 + this.dW)));
    }

    /**
     * Transform {@code p} by this dual quaternion.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param p the position to transform
     * @return the resulting vector
     */
    public Double3 transform(Double3 p) {
        double pX = p.x();
        double pY = p.y();
        double pZ = p.z();
        if (!org.joml2.internal.FmaSwitch.ON) return transform_mulAdd(pX, pY, pZ);
        double _t1 = -this.rZ;
        double _t4 = -this.rX;
        double _t5 = -this.rY;
        double _t6 = this.dW + this.dW;
        double _t13 = 2.0 * java.lang.Math.fma(pY, this.rX, java.lang.Math.fma(pX, -this.rY, this.dZ));
        double _t14 = 2.0 * java.lang.Math.fma(pX, this.rZ, java.lang.Math.fma(pZ, -this.rX, this.dY));
        double _t15 = 2.0 * java.lang.Math.fma(pZ, this.rY, java.lang.Math.fma(pY, -this.rZ, this.dX));
        return new Double3(java.lang.Math.fma(this.rY, _t13, java.lang.Math.fma(_t1, _t14, java.lang.Math.fma(this.rW, _t15, java.lang.Math.fma(_t4, _t6, pX)))), java.lang.Math.fma(this.rZ, _t15, java.lang.Math.fma(_t4, _t13, java.lang.Math.fma(this.rW, _t14, java.lang.Math.fma(_t5, _t6, pY)))), java.lang.Math.fma(this.rX, _t14, java.lang.Math.fma(_t5, _t15, java.lang.Math.fma(this.rW, _t13, java.lang.Math.fma(_t1, _t6, pZ)))));
    }

    /**
     * Transform ({@code pX}, {@code pY}, {@code pZ}) by this dual quaternion.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param pX the {@code x} component of the vector {@code (pX, pY, pZ)}
     * @param pY the {@code y} component of the vector {@code (pX, pY, pZ)}
     * @param pZ the {@code z} component of the vector {@code (pX, pY, pZ)}
     * @return the resulting vector
     */
    public Double3 transform(double pX, double pY, double pZ) {
        if (!org.joml2.internal.FmaSwitch.ON) return transform_mulAdd(pX, pY, pZ);
        double _t1 = -this.rZ;
        double _t4 = -this.rX;
        double _t5 = -this.rY;
        double _t6 = this.dW + this.dW;
        double _t13 = 2.0 * java.lang.Math.fma(pY, this.rX, java.lang.Math.fma(pX, -this.rY, this.dZ));
        double _t14 = 2.0 * java.lang.Math.fma(pX, this.rZ, java.lang.Math.fma(pZ, -this.rX, this.dY));
        double _t15 = 2.0 * java.lang.Math.fma(pZ, this.rY, java.lang.Math.fma(pY, -this.rZ, this.dX));
        return new Double3(java.lang.Math.fma(this.rY, _t13, java.lang.Math.fma(_t1, _t14, java.lang.Math.fma(this.rW, _t15, java.lang.Math.fma(_t4, _t6, pX)))), java.lang.Math.fma(this.rZ, _t15, java.lang.Math.fma(_t4, _t13, java.lang.Math.fma(this.rW, _t14, java.lang.Math.fma(_t5, _t6, pY)))), java.lang.Math.fma(this.rX, _t14, java.lang.Math.fma(_t5, _t15, java.lang.Math.fma(this.rW, _t13, java.lang.Math.fma(_t1, _t6, pZ)))));
    }

    /** {@code transform} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 transform_mulAdd(double pX, double pY, double pZ) {
        double _t1 = -this.rZ;
        double _t4 = -this.rX;
        double _t5 = -this.rY;
        double _t6 = this.dW + this.dW;
        double _t13 = 2.0 * (pY * this.rX + (this.dZ - pX * this.rY));
        double _t14 = 2.0 * (pX * this.rZ + (this.dY - pZ * this.rX));
        double _t15 = 2.0 * (pZ * this.rY + (this.dX - pY * this.rZ));
        return new Double3(this.rY * _t13 + (_t1 * _t14 + (this.rW * _t15 + (_t4 * _t6 + pX))), this.rZ * _t15 + (_t4 * _t13 + (this.rW * _t14 + (_t5 * _t6 + pY))), this.rX * _t14 + (_t5 * _t15 + (this.rW * _t13 + (_t1 * _t6 + pZ))));
    }

    /**
     * Transform the direction by this dual quaternion, ignoring any translation.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param v the direction to transform
     * @return the resulting vector
     */
    public Double3 transformDirection(Double3 v) {
        double vX = v.x();
        double vY = v.y();
        double vZ = v.z();
        if (!org.joml2.internal.FmaSwitch.ON) return transformDirection_mulAdd(vX, vY, vZ);
        double _t9 = 2.0 * java.lang.Math.fma(this.rX, vY, -(this.rY * vX));
        double _t10 = 2.0 * java.lang.Math.fma(this.rZ, vX, -(this.rX * vZ));
        double _t11 = 2.0 * java.lang.Math.fma(this.rY, vZ, -(this.rZ * vY));
        return new Double3(java.lang.Math.fma(this.rY, _t9, java.lang.Math.fma(-this.rZ, _t10, java.lang.Math.fma(this.rW, _t11, vX))), java.lang.Math.fma(this.rZ, _t11, java.lang.Math.fma(-this.rX, _t9, java.lang.Math.fma(this.rW, _t10, vY))), java.lang.Math.fma(this.rX, _t10, java.lang.Math.fma(-this.rY, _t11, java.lang.Math.fma(this.rW, _t9, vZ))));
    }

    /**
     * Transform the direction by this dual quaternion, ignoring any translation.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ)}
     * @return the resulting vector
     */
    public Double3 transformDirection(double vX, double vY, double vZ) {
        if (!org.joml2.internal.FmaSwitch.ON) return transformDirection_mulAdd(vX, vY, vZ);
        double _t9 = 2.0 * java.lang.Math.fma(this.rX, vY, -(this.rY * vX));
        double _t10 = 2.0 * java.lang.Math.fma(this.rZ, vX, -(this.rX * vZ));
        double _t11 = 2.0 * java.lang.Math.fma(this.rY, vZ, -(this.rZ * vY));
        return new Double3(java.lang.Math.fma(this.rY, _t9, java.lang.Math.fma(-this.rZ, _t10, java.lang.Math.fma(this.rW, _t11, vX))), java.lang.Math.fma(this.rZ, _t11, java.lang.Math.fma(-this.rX, _t9, java.lang.Math.fma(this.rW, _t10, vY))), java.lang.Math.fma(this.rX, _t10, java.lang.Math.fma(-this.rY, _t11, java.lang.Math.fma(this.rW, _t9, vZ))));
    }

    /** {@code transformDirection} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 transformDirection_mulAdd(double vX, double vY, double vZ) {
        double _t9 = 2.0 * (this.rX * vY - this.rY * vX);
        double _t10 = 2.0 * (this.rZ * vX - this.rX * vZ);
        double _t11 = 2.0 * (this.rY * vZ - this.rZ * vY);
        return new Double3(this.rY * _t9 + (this.rW * _t11 + vX - this.rZ * _t10), this.rZ * _t11 + (this.rW * _t10 + vY - this.rX * _t9), this.rX * _t10 + (this.rW * _t9 + vZ - this.rY * _t11));
    }

    /**
     * Transform the given direction by the inverse of this dual quaternion's rotation (world to
     * local), ignoring the translation, without materializing {@code invert()}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param v the direction to transform
     * @return the resulting vector
     */
    public Double3 transformDirectionInverse(Double3 v) {
        double vX = v.x();
        double vY = v.y();
        double vZ = v.z();
        if (!org.joml2.internal.FmaSwitch.ON) return transformDirectionInverse_mulAdd(vX, vY, vZ);
        double _t9 = 2.0 * java.lang.Math.fma(this.rX, vZ, -(this.rZ * vX));
        double _t10 = 2.0 * java.lang.Math.fma(this.rY, vX, -(this.rX * vY));
        double _t11 = 2.0 * java.lang.Math.fma(this.rZ, vY, -(this.rY * vZ));
        return new Double3(java.lang.Math.fma(this.rZ, _t9, java.lang.Math.fma(-this.rY, _t10, java.lang.Math.fma(this.rW, _t11, vX))), java.lang.Math.fma(this.rX, _t10, java.lang.Math.fma(-this.rZ, _t11, java.lang.Math.fma(this.rW, _t9, vY))), java.lang.Math.fma(this.rY, _t11, java.lang.Math.fma(-this.rX, _t9, java.lang.Math.fma(this.rW, _t10, vZ))));
    }

    /**
     * Transform the given direction by the inverse of this dual quaternion's rotation (world to
     * local), ignoring the translation, without materializing {@code invert()}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ)}
     * @return the resulting vector
     */
    public Double3 transformDirectionInverse(double vX, double vY, double vZ) {
        if (!org.joml2.internal.FmaSwitch.ON) return transformDirectionInverse_mulAdd(vX, vY, vZ);
        double _t9 = 2.0 * java.lang.Math.fma(this.rX, vZ, -(this.rZ * vX));
        double _t10 = 2.0 * java.lang.Math.fma(this.rY, vX, -(this.rX * vY));
        double _t11 = 2.0 * java.lang.Math.fma(this.rZ, vY, -(this.rY * vZ));
        return new Double3(java.lang.Math.fma(this.rZ, _t9, java.lang.Math.fma(-this.rY, _t10, java.lang.Math.fma(this.rW, _t11, vX))), java.lang.Math.fma(this.rX, _t10, java.lang.Math.fma(-this.rZ, _t11, java.lang.Math.fma(this.rW, _t9, vY))), java.lang.Math.fma(this.rY, _t11, java.lang.Math.fma(-this.rX, _t9, java.lang.Math.fma(this.rW, _t10, vZ))));
    }

    /** {@code transformDirectionInverse} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 transformDirectionInverse_mulAdd(double vX, double vY, double vZ) {
        double _t9 = 2.0 * (this.rX * vZ - this.rZ * vX);
        double _t10 = 2.0 * (this.rY * vX - this.rX * vY);
        double _t11 = 2.0 * (this.rZ * vY - this.rY * vZ);
        return new Double3(this.rZ * _t9 + (this.rW * _t11 + vX - this.rY * _t10), this.rX * _t10 + (this.rW * _t9 + vY - this.rZ * _t11), this.rY * _t11 + (this.rW * _t10 + vZ - this.rX * _t9));
    }

    /**
     * Transform {@code p} by the inverse of this dual quaternion.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param p the position to transform
     * @return the resulting vector
     */
    public Double3 transformInverse(Double3 p) {
        double pX = p.x();
        double pY = p.y();
        double pZ = p.z();
        if (!org.joml2.internal.FmaSwitch.ON) return transformInverse_mulAdd(pX, pY, pZ);
        double _t6 = this.dW + this.dW;
        double _t13 = 2.0 * java.lang.Math.fma(pZ, this.rX, java.lang.Math.fma(-pX, this.rZ, -this.dY));
        double _t14 = 2.0 * java.lang.Math.fma(pX, this.rY, java.lang.Math.fma(-pY, this.rX, -this.dZ));
        double _t15 = 2.0 * java.lang.Math.fma(pY, this.rZ, java.lang.Math.fma(-pZ, this.rY, -this.dX));
        return new Double3(java.lang.Math.fma(this.rX, _t6, java.lang.Math.fma(this.rZ, _t13, java.lang.Math.fma(-this.rY, _t14, java.lang.Math.fma(this.rW, _t15, pX)))), java.lang.Math.fma(this.rY, _t6, java.lang.Math.fma(this.rX, _t14, java.lang.Math.fma(-this.rZ, _t15, java.lang.Math.fma(this.rW, _t13, pY)))), java.lang.Math.fma(this.rZ, _t6, java.lang.Math.fma(this.rY, _t15, java.lang.Math.fma(-this.rX, _t13, java.lang.Math.fma(this.rW, _t14, pZ)))));
    }

    /**
     * Transform ({@code pX}, {@code pY}, {@code pZ}) by the inverse of this dual quaternion.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param pX the {@code x} component of the vector {@code (pX, pY, pZ)}
     * @param pY the {@code y} component of the vector {@code (pX, pY, pZ)}
     * @param pZ the {@code z} component of the vector {@code (pX, pY, pZ)}
     * @return the resulting vector
     */
    public Double3 transformInverse(double pX, double pY, double pZ) {
        if (!org.joml2.internal.FmaSwitch.ON) return transformInverse_mulAdd(pX, pY, pZ);
        double _t6 = this.dW + this.dW;
        double _t13 = 2.0 * java.lang.Math.fma(pZ, this.rX, java.lang.Math.fma(-pX, this.rZ, -this.dY));
        double _t14 = 2.0 * java.lang.Math.fma(pX, this.rY, java.lang.Math.fma(-pY, this.rX, -this.dZ));
        double _t15 = 2.0 * java.lang.Math.fma(pY, this.rZ, java.lang.Math.fma(-pZ, this.rY, -this.dX));
        return new Double3(java.lang.Math.fma(this.rX, _t6, java.lang.Math.fma(this.rZ, _t13, java.lang.Math.fma(-this.rY, _t14, java.lang.Math.fma(this.rW, _t15, pX)))), java.lang.Math.fma(this.rY, _t6, java.lang.Math.fma(this.rX, _t14, java.lang.Math.fma(-this.rZ, _t15, java.lang.Math.fma(this.rW, _t13, pY)))), java.lang.Math.fma(this.rZ, _t6, java.lang.Math.fma(this.rY, _t15, java.lang.Math.fma(-this.rX, _t13, java.lang.Math.fma(this.rW, _t14, pZ)))));
    }

    /** {@code transformInverse} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3 transformInverse_mulAdd(double pX, double pY, double pZ) {
        double _t6 = this.dW + this.dW;
        double _t13 = 2.0 * (pZ * this.rX + (-pX * this.rZ - this.dY));
        double _t14 = 2.0 * (pX * this.rY + (-pY * this.rX - this.dZ));
        double _t15 = 2.0 * (pY * this.rZ + (-pZ * this.rY - this.dX));
        return new Double3(this.rX * _t6 + (this.rZ * _t13 + (this.rW * _t15 + pX - this.rY * _t14)), this.rY * _t6 + (this.rX * _t14 + (this.rW * _t13 + pY - this.rZ * _t15)), this.rZ * _t6 + (this.rY * _t15 + (this.rW * _t14 + pZ - this.rX * _t13)));
    }

    /**
     * Transform the position by this dual quaternion, treating it as a point with an implicit
     * {@code w = 1}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param p the position to transform
     * @return the resulting vector
     */
    public Double3 transformPosition(Double3 p) {
        return transform(p);
    }

    /**
     * Transform the position by this dual quaternion, treating it as a point with an implicit
     * {@code w = 1}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param pX the {@code x} component of the vector {@code (pX, pY, pZ)}
     * @param pY the {@code y} component of the vector {@code (pX, pY, pZ)}
     * @param pZ the {@code z} component of the vector {@code (pX, pY, pZ)}
     * @return the resulting vector
     */
    public Double3 transformPosition(double pX, double pY, double pZ) {
        if (!org.joml2.internal.FmaSwitch.ON) return transform_mulAdd(pX, pY, pZ);
        double _t1 = -this.rZ;
        double _t4 = -this.rX;
        double _t5 = -this.rY;
        double _t6 = this.dW + this.dW;
        double _t13 = 2.0 * java.lang.Math.fma(pY, this.rX, java.lang.Math.fma(pX, -this.rY, this.dZ));
        double _t14 = 2.0 * java.lang.Math.fma(pX, this.rZ, java.lang.Math.fma(pZ, -this.rX, this.dY));
        double _t15 = 2.0 * java.lang.Math.fma(pZ, this.rY, java.lang.Math.fma(pY, -this.rZ, this.dX));
        return new Double3(java.lang.Math.fma(this.rY, _t13, java.lang.Math.fma(_t1, _t14, java.lang.Math.fma(this.rW, _t15, java.lang.Math.fma(_t4, _t6, pX)))), java.lang.Math.fma(this.rZ, _t15, java.lang.Math.fma(_t4, _t13, java.lang.Math.fma(this.rW, _t14, java.lang.Math.fma(_t5, _t6, pY)))), java.lang.Math.fma(this.rX, _t14, java.lang.Math.fma(_t5, _t15, java.lang.Math.fma(this.rW, _t13, java.lang.Math.fma(_t1, _t6, pZ)))));
    }

    /**
     * Transform the given position by the inverse of this dual quaternion (world to local), without
     * materializing {@code invert()}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param p the position to transform
     * @return the resulting vector
     */
    public Double3 transformPositionInverse(Double3 p) {
        return transformInverse(p);
    }

    /**
     * Transform the given position by the inverse of this dual quaternion (world to local), without
     * materializing {@code invert()}.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param pX the {@code x} component of the vector {@code (pX, pY, pZ)}
     * @param pY the {@code y} component of the vector {@code (pX, pY, pZ)}
     * @param pZ the {@code z} component of the vector {@code (pX, pY, pZ)}
     * @return the resulting vector
     */
    public Double3 transformPositionInverse(double pX, double pY, double pZ) {
        if (!org.joml2.internal.FmaSwitch.ON) return transformInverse_mulAdd(pX, pY, pZ);
        double _t6 = this.dW + this.dW;
        double _t13 = 2.0 * java.lang.Math.fma(pZ, this.rX, java.lang.Math.fma(-pX, this.rZ, -this.dY));
        double _t14 = 2.0 * java.lang.Math.fma(pX, this.rY, java.lang.Math.fma(-pY, this.rX, -this.dZ));
        double _t15 = 2.0 * java.lang.Math.fma(pY, this.rZ, java.lang.Math.fma(-pZ, this.rY, -this.dX));
        return new Double3(java.lang.Math.fma(this.rX, _t6, java.lang.Math.fma(this.rZ, _t13, java.lang.Math.fma(-this.rY, _t14, java.lang.Math.fma(this.rW, _t15, pX)))), java.lang.Math.fma(this.rY, _t6, java.lang.Math.fma(this.rX, _t14, java.lang.Math.fma(-this.rZ, _t15, java.lang.Math.fma(this.rW, _t13, pY)))), java.lang.Math.fma(this.rZ, _t6, java.lang.Math.fma(this.rY, _t15, java.lang.Math.fma(-this.rX, _t13, java.lang.Math.fma(this.rW, _t14, pZ)))));
    }

    /**
     * Transform the given vector by the rotation part of this dual quaternion, ignoring the
     * translation.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param v the vector to transform
     * @return the resulting vector
     */
    public Double3 transformVector(Double3 v) {
        return transformDirection(v);
    }

    /**
     * Transform the given vector by the rotation part of this dual quaternion, ignoring the
     * translation.
     * <p>
     * Valid input: this dual quaternion must be a unit dual quaternion.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ)}
     * @return the resulting vector
     */
    public Double3 transformVector(double vX, double vY, double vZ) {
        if (!org.joml2.internal.FmaSwitch.ON) return transformDirection_mulAdd(vX, vY, vZ);
        double _t9 = 2.0 * java.lang.Math.fma(this.rX, vY, -(this.rY * vX));
        double _t10 = 2.0 * java.lang.Math.fma(this.rZ, vX, -(this.rX * vZ));
        double _t11 = 2.0 * java.lang.Math.fma(this.rY, vZ, -(this.rZ * vY));
        return new Double3(java.lang.Math.fma(this.rY, _t9, java.lang.Math.fma(-this.rZ, _t10, java.lang.Math.fma(this.rW, _t11, vX))), java.lang.Math.fma(this.rZ, _t11, java.lang.Math.fma(-this.rX, _t9, java.lang.Math.fma(this.rW, _t10, vY))), java.lang.Math.fma(this.rX, _t10, java.lang.Math.fma(-this.rY, _t11, java.lang.Math.fma(this.rW, _t9, vZ))));
    }

    /**
     * {@return a copy with the {@code rX} component replaced by {@code v}}
     * <p>
     * Valid input: any value, including NaN and infinities.
     *
     * @param v the new value of the {@code rX} component
     */
    public DoubleDualQuat withRX(double v) {
        return new DoubleDualQuat(v, rY, rZ, rW, dX, dY, dZ, dW);
    }

    /**
     * {@return a copy with the {@code rY} component replaced by {@code v}}
     * <p>
     * Valid input: any value, including NaN and infinities.
     *
     * @param v the new value of the {@code rY} component
     */
    public DoubleDualQuat withRY(double v) {
        return new DoubleDualQuat(rX, v, rZ, rW, dX, dY, dZ, dW);
    }

    /**
     * {@return a copy with the {@code rZ} component replaced by {@code v}}
     * <p>
     * Valid input: any value, including NaN and infinities.
     *
     * @param v the new value of the {@code rZ} component
     */
    public DoubleDualQuat withRZ(double v) {
        return new DoubleDualQuat(rX, rY, v, rW, dX, dY, dZ, dW);
    }

    /**
     * {@return a copy with the {@code rW} component replaced by {@code v}}
     * <p>
     * Valid input: any value, including NaN and infinities.
     *
     * @param v the new value of the {@code rW} component
     */
    public DoubleDualQuat withRW(double v) {
        return new DoubleDualQuat(rX, rY, rZ, v, dX, dY, dZ, dW);
    }

    /**
     * {@return a copy with the {@code dX} component replaced by {@code v}}
     * <p>
     * Valid input: any value, including NaN and infinities.
     *
     * @param v the new value of the {@code dX} component
     */
    public DoubleDualQuat withDX(double v) {
        return new DoubleDualQuat(rX, rY, rZ, rW, v, dY, dZ, dW);
    }

    /**
     * {@return a copy with the {@code dY} component replaced by {@code v}}
     * <p>
     * Valid input: any value, including NaN and infinities.
     *
     * @param v the new value of the {@code dY} component
     */
    public DoubleDualQuat withDY(double v) {
        return new DoubleDualQuat(rX, rY, rZ, rW, dX, v, dZ, dW);
    }

    /**
     * {@return a copy with the {@code dZ} component replaced by {@code v}}
     * <p>
     * Valid input: any value, including NaN and infinities.
     *
     * @param v the new value of the {@code dZ} component
     */
    public DoubleDualQuat withDZ(double v) {
        return new DoubleDualQuat(rX, rY, rZ, rW, dX, dY, v, dW);
    }

    /**
     * {@return a copy with the {@code dW} component replaced by {@code v}}
     * <p>
     * Valid input: any value, including NaN and infinities.
     *
     * @param v the new value of the {@code dW} component
     */
    public DoubleDualQuat withDW(double v) {
        return new DoubleDualQuat(rX, rY, rZ, rW, dX, dY, dZ, v);
    }

    @Override public String toString() {
        return "DoubleDualQuat(" + this.rX + ", " + this.rY + ", " + this.rZ + ", " + this.rW + ", " + this.dX + ", " + this.dY + ", " + this.dZ + ", " + this.dW + ")";
    }

    @Override public boolean equals(@org.jspecify.annotations.Nullable Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof DoubleDualQuat)) return false;
        DoubleDualQuat o = (DoubleDualQuat) obj;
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

    /** {@return whether all components of this value are finite, i.e. neither NaN nor infinite} <p>Valid input: any value, including NaN and infinities. */
    public boolean isFinite() {
        return Double.isFinite(rX)
            && Double.isFinite(rY)
            && Double.isFinite(rZ)
            && Double.isFinite(rW)
            && Double.isFinite(dX)
            && Double.isFinite(dY)
            && Double.isFinite(dZ)
            && Double.isFinite(dW);
    }

    /** {@return whether any component of this value is NaN} <p>Valid input: any value, including NaN and infinities. */
    public boolean isNaN() {
        return Double.isNaN(rX)
            || Double.isNaN(rY)
            || Double.isNaN(rZ)
            || Double.isNaN(rW)
            || Double.isNaN(dX)
            || Double.isNaN(dY)
            || Double.isNaN(dZ)
            || Double.isNaN(dW);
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
    public boolean equalsEpsilon(DoubleDualQuat other, double epsilon) {
        return java.lang.Math.abs(rX - other.rX) <= epsilon
            && java.lang.Math.abs(rY - other.rY) <= epsilon
            && java.lang.Math.abs(rZ - other.rZ) <= epsilon
            && java.lang.Math.abs(rW - other.rW) <= epsilon
            && java.lang.Math.abs(dX - other.dX) <= epsilon
            && java.lang.Math.abs(dY - other.dY) <= epsilon
            && java.lang.Math.abs(dZ - other.dZ) <= epsilon
            && java.lang.Math.abs(dW - other.dW) <= epsilon;
    }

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
     * @return a new {@code DoubleDualQuat} holding the loaded elements
     */
    public static DoubleDualQuat load(double[] src, int offset) {
        double _c0 = src[offset];
        double _c1 = src[offset + 1];
        double _c2 = src[offset + 2];
        double _c3 = src[offset + 3];
        double _c4 = src[offset + 4];
        double _c5 = src[offset + 5];
        double _c6 = src[offset + 6];
        double _c7 = src[offset + 7];
        return new DoubleDualQuat(_c0, _c1, _c2, _c3, _c4, _c5, _c6, _c7);
    }

    /**
     * Load the elements from the given array.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements read must lie within
     * {@code src}.
     *
     * @param src the source array
     * @return a new {@code DoubleDualQuat} holding the loaded elements
     */
    public static DoubleDualQuat load(double[] src) { return load(src, 0); }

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
        if (buf.remaining() < 8) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeAbsolute(this, pos, buf);
        buf.position(pos + 8);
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
     * @return a new {@code DoubleDualQuat} holding the loaded elements
     */
    public static DoubleDualQuat load(DoubleBuffer buf) {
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
     * @return a new {@code DoubleDualQuat} holding the loaded elements
     */
    public static DoubleDualQuat loadAbsolute(int index, DoubleBuffer buf) {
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
     * @return a new {@code DoubleDualQuat} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the buffer than the position
     *        advances over; nothing is loaded and the position is unchanged
     */
    public static DoubleDualQuat loadRelative(DoubleBuffer buf) {
        if (buf.remaining() < 8) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        DoubleDualQuat r = StoreLoad.BB_OPS.loadAbsolute(pos, buf);
        buf.position(pos + 8);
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
        if (buf.remaining() < 64) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeAbsolute(this, pos, buf);
        buf.position(pos + 64);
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
     * @return a new {@code DoubleDualQuat} holding the loaded elements
     */
    public static DoubleDualQuat load(ByteBuffer buf) {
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
     * @return a new {@code DoubleDualQuat} holding the loaded elements
     */
    public static DoubleDualQuat loadAbsolute(int index, ByteBuffer buf) {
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
     * @return a new {@code DoubleDualQuat} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the byte buffer than the
     *        position advances over; nothing is loaded and the position is unchanged
     */
    public static DoubleDualQuat loadRelative(ByteBuffer buf) {
        if (buf.remaining() < 64) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        DoubleDualQuat r = StoreLoad.BB_OPS.loadAbsolute(pos, buf);
        buf.position(pos + 64);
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
    public DoubleDualQuat storeUnsafe(long address) {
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
     * @return a new {@code DoubleDualQuat} holding the loaded elements
     */
    public static DoubleDualQuat loadUnsafe(long address) {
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
     * @return a new {@code DoubleDualQuat} holding the loaded elements
     */
    public static DoubleDualQuat load(MemorySegment src) { return StoreLoad.SEG_OPS.load(0L, src); }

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
     * @return a new {@code DoubleDualQuat} holding the loaded elements
     */
    public static DoubleDualQuat load(long offset, MemorySegment src) {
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
     * @return a new {@code DoubleDualQuat} holding the loaded elements
     */
    public static DoubleDualQuat load(float[] src, int offset) {
        double _c0 = src[offset];
        double _c1 = src[offset + 1];
        double _c2 = src[offset + 2];
        double _c3 = src[offset + 3];
        double _c4 = src[offset + 4];
        double _c5 = src[offset + 5];
        double _c6 = src[offset + 6];
        double _c7 = src[offset + 7];
        return new DoubleDualQuat(_c0, _c1, _c2, _c3, _c4, _c5, _c6, _c7);
    }

    /**
     * Load the elements from the given array, converting each element from {@code float}.
     * <p>
     * Valid input: any value, including NaN and infinities; the elements read must lie within
     * {@code src}.
     *
     * @param src the source array
     * @return a new {@code DoubleDualQuat} holding the loaded elements
     */
    public static DoubleDualQuat load(float[] src) { return load(src, 0); }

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
        if (buf.remaining() < 8) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeAbsolute(this, pos, buf);
        buf.position(pos + 8);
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
     * @return a new {@code DoubleDualQuat} holding the loaded elements
     */
    public static DoubleDualQuat load(FloatBuffer buf) {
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
     * @return a new {@code DoubleDualQuat} holding the loaded elements
     */
    public static DoubleDualQuat loadAbsolute(int index, FloatBuffer buf) {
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
     * @return a new {@code DoubleDualQuat} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the buffer than the position
     *        advances over; nothing is loaded and the position is unchanged
     */
    public static DoubleDualQuat loadRelative(FloatBuffer buf) {
        if (buf.remaining() < 8) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        DoubleDualQuat r = StoreLoad.BB_OPS.loadAbsolute(pos, buf);
        buf.position(pos + 8);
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
        if (buf.remaining() < 32) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeFloatAbsolute(this, pos, buf);
        buf.position(pos + 32);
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
     * @return a new {@code DoubleDualQuat} holding the loaded elements
     */
    public static DoubleDualQuat loadFloat(ByteBuffer buf) {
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
     * @return a new {@code DoubleDualQuat} holding the loaded elements
     */
    public static DoubleDualQuat loadFloatAbsolute(int index, ByteBuffer buf) {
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
     * @return a new {@code DoubleDualQuat} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the byte buffer than the
     *        position advances over; nothing is loaded and the position is unchanged
     */
    public static DoubleDualQuat loadFloatRelative(ByteBuffer buf) {
        if (buf.remaining() < 32) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        DoubleDualQuat r = StoreLoad.BB_OPS.loadFloatAbsolute(pos, buf);
        buf.position(pos + 32);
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
    public DoubleDualQuat storeFloatUnsafe(long address) {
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
     * @return a new {@code DoubleDualQuat} holding the loaded elements
     */
    public static DoubleDualQuat loadFloatUnsafe(long address) {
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
     * @return a new {@code DoubleDualQuat} holding the loaded elements
     */
    public static DoubleDualQuat loadFloat(MemorySegment src) { return StoreLoad.SEG_OPS.loadFloat(0L, src); }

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
     * @return a new {@code DoubleDualQuat} holding the loaded elements
     */
    public static DoubleDualQuat loadFloat(long offset, MemorySegment src) {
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

    private abstract static class DoubleDualQuatSegOps {
        public abstract MemorySegment store(DoubleDualQuat self, long offset, MemorySegment dest);
        public abstract DoubleDualQuat load(long offset, MemorySegment src);
        public abstract MemorySegment storeFloat(DoubleDualQuat self, long offset, MemorySegment dest);
        public abstract DoubleDualQuat loadFloat(long offset, MemorySegment src);
    }

    private static final class DoubleDualQuatSegOpsMS extends DoubleDualQuatSegOps {
        public MemorySegment store(DoubleDualQuat self, long offset, MemorySegment dest) {
            java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = ValueLayout.JAVA_DOUBLE_UNALIGNED;
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset, self.rX);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 8L, self.rY);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 16L, self.rZ);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 24L, self.rW);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 32L, self.dX);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 40L, self.dY);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 48L, self.dZ);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 56L, self.dW);
            return dest;
        }

        public DoubleDualQuat load(long offset, MemorySegment src) {
            java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = ValueLayout.JAVA_DOUBLE_UNALIGNED;
            double _c0 = src.get(_JAVA_DOUBLE_UNALIGNED, offset);
            double _c1 = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 8L);
            double _c2 = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 16L);
            double _c3 = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 24L);
            double _c4 = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 32L);
            double _c5 = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 40L);
            double _c6 = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 48L);
            double _c7 = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 56L);
            return new DoubleDualQuat(_c0, _c1, _c2, _c3, _c4, _c5, _c6, _c7);
        }

        public MemorySegment storeFloat(DoubleDualQuat self, long offset, MemorySegment dest) {
            java.lang.foreign.ValueLayout.OfFloat _JAVA_FLOAT_UNALIGNED = ValueLayout.JAVA_FLOAT_UNALIGNED;
            dest.set(_JAVA_FLOAT_UNALIGNED, offset, (float) self.rX);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 4L, (float) self.rY);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 8L, (float) self.rZ);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 12L, (float) self.rW);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 16L, (float) self.dX);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 20L, (float) self.dY);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 24L, (float) self.dZ);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 28L, (float) self.dW);
            return dest;
        }

        public DoubleDualQuat loadFloat(long offset, MemorySegment src) {
            java.lang.foreign.ValueLayout.OfFloat _JAVA_FLOAT_UNALIGNED = ValueLayout.JAVA_FLOAT_UNALIGNED;
            double _c0 = src.get(_JAVA_FLOAT_UNALIGNED, offset);
            double _c1 = src.get(_JAVA_FLOAT_UNALIGNED, offset + 4L);
            double _c2 = src.get(_JAVA_FLOAT_UNALIGNED, offset + 8L);
            double _c3 = src.get(_JAVA_FLOAT_UNALIGNED, offset + 12L);
            double _c4 = src.get(_JAVA_FLOAT_UNALIGNED, offset + 16L);
            double _c5 = src.get(_JAVA_FLOAT_UNALIGNED, offset + 20L);
            double _c6 = src.get(_JAVA_FLOAT_UNALIGNED, offset + 24L);
            double _c7 = src.get(_JAVA_FLOAT_UNALIGNED, offset + 28L);
            return new DoubleDualQuat(_c0, _c1, _c2, _c3, _c4, _c5, _c6, _c7);
        }
    }

    private static final class DoubleDualQuatSegOpsUnsafe extends DoubleDualQuatSegOps {
        private static final DoubleDualQuatSegOpsMS MS = new DoubleDualQuatSegOpsMS();

        public MemorySegment store(DoubleDualQuat self, long offset, MemorySegment dest) {
            if (dest.isReadOnly()) return MS.store(self, offset, dest);
            if (!dest.isNative()) return storeOnHeap(self, offset, dest);
            long address = dest.address() + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(address, self.rX);
            _U.putDouble(address + 8L, self.rY);
            _U.putDouble(address + 16L, self.rZ);
            _U.putDouble(address + 24L, self.rW);
            _U.putDouble(address + 32L, self.dX);
            _U.putDouble(address + 40L, self.dY);
            _U.putDouble(address + 48L, self.dZ);
            _U.putDouble(address + 56L, self.dW);
            return dest;
        }

        private static MemorySegment storeOnHeap(DoubleDualQuat self, long offset, MemorySegment dest) {
            byte[] bytes = HeapSegments.bytes(dest);
            if (bytes == null) return MS.store(self, offset, dest);
            long address = HeapSegments.offset(dest) + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(bytes, address, self.rX);
            _U.putDouble(bytes, address + 8L, self.rY);
            _U.putDouble(bytes, address + 16L, self.rZ);
            _U.putDouble(bytes, address + 24L, self.rW);
            _U.putDouble(bytes, address + 32L, self.dX);
            _U.putDouble(bytes, address + 40L, self.dY);
            _U.putDouble(bytes, address + 48L, self.dZ);
            _U.putDouble(bytes, address + 56L, self.dW);
            return dest;
        }

        public DoubleDualQuat load(long offset, MemorySegment src) {
            if (!src.isNative()) return loadOnHeap(offset, src);
            long address = src.address() + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getDouble(address);
            double _c1 = _U.getDouble(address + 8L);
            double _c2 = _U.getDouble(address + 16L);
            double _c3 = _U.getDouble(address + 24L);
            double _c4 = _U.getDouble(address + 32L);
            double _c5 = _U.getDouble(address + 40L);
            double _c6 = _U.getDouble(address + 48L);
            double _c7 = _U.getDouble(address + 56L);
            return new DoubleDualQuat(_c0, _c1, _c2, _c3, _c4, _c5, _c6, _c7);
        }

        private static DoubleDualQuat loadOnHeap(long offset, MemorySegment src) {
            byte[] bytes = HeapSegments.bytes(src);
            if (bytes == null) return MS.load(offset, src);
            long address = HeapSegments.offset(src) + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getDouble(bytes, address);
            double _c1 = _U.getDouble(bytes, address + 8L);
            double _c2 = _U.getDouble(bytes, address + 16L);
            double _c3 = _U.getDouble(bytes, address + 24L);
            double _c4 = _U.getDouble(bytes, address + 32L);
            double _c5 = _U.getDouble(bytes, address + 40L);
            double _c6 = _U.getDouble(bytes, address + 48L);
            double _c7 = _U.getDouble(bytes, address + 56L);
            return new DoubleDualQuat(_c0, _c1, _c2, _c3, _c4, _c5, _c6, _c7);
        }

        public MemorySegment storeFloat(DoubleDualQuat self, long offset, MemorySegment dest) {
            if (dest.isReadOnly()) return MS.storeFloat(self, offset, dest);
            if (!dest.isNative()) return storeFloatOnHeap(self, offset, dest);
            long address = dest.address() + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(address, (float) self.rX);
            _U.putFloat(address + 4L, (float) self.rY);
            _U.putFloat(address + 8L, (float) self.rZ);
            _U.putFloat(address + 12L, (float) self.rW);
            _U.putFloat(address + 16L, (float) self.dX);
            _U.putFloat(address + 20L, (float) self.dY);
            _U.putFloat(address + 24L, (float) self.dZ);
            _U.putFloat(address + 28L, (float) self.dW);
            return dest;
        }

        private static MemorySegment storeFloatOnHeap(DoubleDualQuat self, long offset, MemorySegment dest) {
            byte[] bytes = HeapSegments.bytes(dest);
            if (bytes == null) return MS.storeFloat(self, offset, dest);
            long address = HeapSegments.offset(dest) + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(bytes, address, (float) self.rX);
            _U.putFloat(bytes, address + 4L, (float) self.rY);
            _U.putFloat(bytes, address + 8L, (float) self.rZ);
            _U.putFloat(bytes, address + 12L, (float) self.rW);
            _U.putFloat(bytes, address + 16L, (float) self.dX);
            _U.putFloat(bytes, address + 20L, (float) self.dY);
            _U.putFloat(bytes, address + 24L, (float) self.dZ);
            _U.putFloat(bytes, address + 28L, (float) self.dW);
            return dest;
        }

        public DoubleDualQuat loadFloat(long offset, MemorySegment src) {
            if (!src.isNative()) return loadFloatOnHeap(offset, src);
            long address = src.address() + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getFloat(address);
            double _c1 = _U.getFloat(address + 4L);
            double _c2 = _U.getFloat(address + 8L);
            double _c3 = _U.getFloat(address + 12L);
            double _c4 = _U.getFloat(address + 16L);
            double _c5 = _U.getFloat(address + 20L);
            double _c6 = _U.getFloat(address + 24L);
            double _c7 = _U.getFloat(address + 28L);
            return new DoubleDualQuat(_c0, _c1, _c2, _c3, _c4, _c5, _c6, _c7);
        }

        private static DoubleDualQuat loadFloatOnHeap(long offset, MemorySegment src) {
            byte[] bytes = HeapSegments.bytes(src);
            if (bytes == null) return MS.loadFloat(offset, src);
            long address = HeapSegments.offset(src) + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getFloat(bytes, address);
            double _c1 = _U.getFloat(bytes, address + 4L);
            double _c2 = _U.getFloat(bytes, address + 8L);
            double _c3 = _U.getFloat(bytes, address + 12L);
            double _c4 = _U.getFloat(bytes, address + 16L);
            double _c5 = _U.getFloat(bytes, address + 20L);
            double _c6 = _U.getFloat(bytes, address + 24L);
            double _c7 = _U.getFloat(bytes, address + 28L);
            return new DoubleDualQuat(_c0, _c1, _c2, _c3, _c4, _c5, _c6, _c7);
        }
    }

    private abstract static class DoubleDualQuatBbOps {
        public abstract DoubleBuffer storeAbsolute(DoubleDualQuat self, int index, DoubleBuffer buf);
        public abstract DoubleDualQuat loadAbsolute(int index, DoubleBuffer buf);
        public abstract ByteBuffer storeAbsolute(DoubleDualQuat self, int index, ByteBuffer buf);
        public abstract DoubleDualQuat loadAbsolute(int index, ByteBuffer buf);
        public abstract FloatBuffer storeAbsolute(DoubleDualQuat self, int index, FloatBuffer buf);
        public abstract DoubleDualQuat loadAbsolute(int index, FloatBuffer buf);
        public abstract ByteBuffer storeFloatAbsolute(DoubleDualQuat self, int index, ByteBuffer buf);
        public abstract DoubleDualQuat loadFloatAbsolute(int index, ByteBuffer buf);
    }

    private static final class DoubleDualQuatBbOpsApi extends DoubleDualQuatBbOps {
        public DoubleBuffer storeAbsolute(DoubleDualQuat self, int index, DoubleBuffer buf) {
            buf.put(index, self.rX);
            buf.put(index + 1, self.rY);
            buf.put(index + 2, self.rZ);
            buf.put(index + 3, self.rW);
            buf.put(index + 4, self.dX);
            buf.put(index + 5, self.dY);
            buf.put(index + 6, self.dZ);
            buf.put(index + 7, self.dW);
            return buf;
        }

        public DoubleDualQuat loadAbsolute(int index, DoubleBuffer buf) {
            double _c0 = buf.get(index);
            double _c1 = buf.get(index + 1);
            double _c2 = buf.get(index + 2);
            double _c3 = buf.get(index + 3);
            double _c4 = buf.get(index + 4);
            double _c5 = buf.get(index + 5);
            double _c6 = buf.get(index + 6);
            double _c7 = buf.get(index + 7);
            return new DoubleDualQuat(_c0, _c1, _c2, _c3, _c4, _c5, _c6, _c7);
        }

        public ByteBuffer storeAbsolute(DoubleDualQuat self, int index, ByteBuffer buf) {
            buf.putDouble(index, self.rX);
            buf.putDouble(index + 8, self.rY);
            buf.putDouble(index + 16, self.rZ);
            buf.putDouble(index + 24, self.rW);
            buf.putDouble(index + 32, self.dX);
            buf.putDouble(index + 40, self.dY);
            buf.putDouble(index + 48, self.dZ);
            buf.putDouble(index + 56, self.dW);
            return buf;
        }

        public DoubleDualQuat loadAbsolute(int index, ByteBuffer buf) {
            double _c0 = buf.getDouble(index);
            double _c1 = buf.getDouble(index + 8);
            double _c2 = buf.getDouble(index + 16);
            double _c3 = buf.getDouble(index + 24);
            double _c4 = buf.getDouble(index + 32);
            double _c5 = buf.getDouble(index + 40);
            double _c6 = buf.getDouble(index + 48);
            double _c7 = buf.getDouble(index + 56);
            return new DoubleDualQuat(_c0, _c1, _c2, _c3, _c4, _c5, _c6, _c7);
        }

        public FloatBuffer storeAbsolute(DoubleDualQuat self, int index, FloatBuffer buf) {
            buf.put(index, (float) self.rX);
            buf.put(index + 1, (float) self.rY);
            buf.put(index + 2, (float) self.rZ);
            buf.put(index + 3, (float) self.rW);
            buf.put(index + 4, (float) self.dX);
            buf.put(index + 5, (float) self.dY);
            buf.put(index + 6, (float) self.dZ);
            buf.put(index + 7, (float) self.dW);
            return buf;
        }

        public DoubleDualQuat loadAbsolute(int index, FloatBuffer buf) {
            double _c0 = buf.get(index);
            double _c1 = buf.get(index + 1);
            double _c2 = buf.get(index + 2);
            double _c3 = buf.get(index + 3);
            double _c4 = buf.get(index + 4);
            double _c5 = buf.get(index + 5);
            double _c6 = buf.get(index + 6);
            double _c7 = buf.get(index + 7);
            return new DoubleDualQuat(_c0, _c1, _c2, _c3, _c4, _c5, _c6, _c7);
        }

        public ByteBuffer storeFloatAbsolute(DoubleDualQuat self, int index, ByteBuffer buf) {
            buf.putFloat(index, (float) self.rX);
            buf.putFloat(index + 4, (float) self.rY);
            buf.putFloat(index + 8, (float) self.rZ);
            buf.putFloat(index + 12, (float) self.rW);
            buf.putFloat(index + 16, (float) self.dX);
            buf.putFloat(index + 20, (float) self.dY);
            buf.putFloat(index + 24, (float) self.dZ);
            buf.putFloat(index + 28, (float) self.dW);
            return buf;
        }

        public DoubleDualQuat loadFloatAbsolute(int index, ByteBuffer buf) {
            double _c0 = buf.getFloat(index);
            double _c1 = buf.getFloat(index + 4);
            double _c2 = buf.getFloat(index + 8);
            double _c3 = buf.getFloat(index + 12);
            double _c4 = buf.getFloat(index + 16);
            double _c5 = buf.getFloat(index + 20);
            double _c6 = buf.getFloat(index + 24);
            double _c7 = buf.getFloat(index + 28);
            return new DoubleDualQuat(_c0, _c1, _c2, _c3, _c4, _c5, _c6, _c7);
        }
    }

    private static final class DoubleDualQuatBbOpsUnsafe extends DoubleDualQuatBbOps {
        private static final DoubleDualQuatBbOpsApi API = new DoubleDualQuatBbOpsApi();

        public DoubleBuffer storeAbsolute(DoubleDualQuat self, int index, DoubleBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return API.storeAbsolute(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 8L;
            _U.putDouble(address, self.rX);
            _U.putDouble(address + 8L, self.rY);
            _U.putDouble(address + 16L, self.rZ);
            _U.putDouble(address + 24L, self.rW);
            _U.putDouble(address + 32L, self.dX);
            _U.putDouble(address + 40L, self.dY);
            _U.putDouble(address + 48L, self.dZ);
            _U.putDouble(address + 56L, self.dW);
            return buf;
        }

        public DoubleDualQuat loadAbsolute(int index, DoubleBuffer buf) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return API.loadAbsolute(index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 8L;
            double _c0 = _U.getDouble(address);
            double _c1 = _U.getDouble(address + 8L);
            double _c2 = _U.getDouble(address + 16L);
            double _c3 = _U.getDouble(address + 24L);
            double _c4 = _U.getDouble(address + 32L);
            double _c5 = _U.getDouble(address + 40L);
            double _c6 = _U.getDouble(address + 48L);
            double _c7 = _U.getDouble(address + 56L);
            return new DoubleDualQuat(_c0, _c1, _c2, _c3, _c4, _c5, _c6, _c7);
        }

        public ByteBuffer storeAbsolute(DoubleDualQuat self, int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return storeAbsoluteElse(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            _U.putDouble(address, self.rX);
            _U.putDouble(address + 8L, self.rY);
            _U.putDouble(address + 16L, self.rZ);
            _U.putDouble(address + 24L, self.rW);
            _U.putDouble(address + 32L, self.dX);
            _U.putDouble(address + 40L, self.dY);
            _U.putDouble(address + 48L, self.dZ);
            _U.putDouble(address + 56L, self.dW);
            return buf;
        }

        private static ByteBuffer storeAbsoluteElse(DoubleDualQuat self, int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.storeAbsolute(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            _U.putDouble(bytes, address, self.rX);
            _U.putDouble(bytes, address + 8L, self.rY);
            _U.putDouble(bytes, address + 16L, self.rZ);
            _U.putDouble(bytes, address + 24L, self.rW);
            _U.putDouble(bytes, address + 32L, self.dX);
            _U.putDouble(bytes, address + 40L, self.dY);
            _U.putDouble(bytes, address + 48L, self.dZ);
            _U.putDouble(bytes, address + 56L, self.dW);
            return buf;
        }

        public DoubleDualQuat loadAbsolute(int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return loadAbsoluteElse(index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            double _c0 = _U.getDouble(address);
            double _c1 = _U.getDouble(address + 8L);
            double _c2 = _U.getDouble(address + 16L);
            double _c3 = _U.getDouble(address + 24L);
            double _c4 = _U.getDouble(address + 32L);
            double _c5 = _U.getDouble(address + 40L);
            double _c6 = _U.getDouble(address + 48L);
            double _c7 = _U.getDouble(address + 56L);
            return new DoubleDualQuat(_c0, _c1, _c2, _c3, _c4, _c5, _c6, _c7);
        }

        private static DoubleDualQuat loadAbsoluteElse(int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.loadAbsolute(index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            double _c0 = _U.getDouble(bytes, address);
            double _c1 = _U.getDouble(bytes, address + 8L);
            double _c2 = _U.getDouble(bytes, address + 16L);
            double _c3 = _U.getDouble(bytes, address + 24L);
            double _c4 = _U.getDouble(bytes, address + 32L);
            double _c5 = _U.getDouble(bytes, address + 40L);
            double _c6 = _U.getDouble(bytes, address + 48L);
            double _c7 = _U.getDouble(bytes, address + 56L);
            return new DoubleDualQuat(_c0, _c1, _c2, _c3, _c4, _c5, _c6, _c7);
        }

        public FloatBuffer storeAbsolute(DoubleDualQuat self, int index, FloatBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return API.storeAbsolute(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 4L;
            _U.putFloat(address, (float) self.rX);
            _U.putFloat(address + 4L, (float) self.rY);
            _U.putFloat(address + 8L, (float) self.rZ);
            _U.putFloat(address + 12L, (float) self.rW);
            _U.putFloat(address + 16L, (float) self.dX);
            _U.putFloat(address + 20L, (float) self.dY);
            _U.putFloat(address + 24L, (float) self.dZ);
            _U.putFloat(address + 28L, (float) self.dW);
            return buf;
        }

        public DoubleDualQuat loadAbsolute(int index, FloatBuffer buf) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return API.loadAbsolute(index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 4L;
            double _c0 = _U.getFloat(address);
            double _c1 = _U.getFloat(address + 4L);
            double _c2 = _U.getFloat(address + 8L);
            double _c3 = _U.getFloat(address + 12L);
            double _c4 = _U.getFloat(address + 16L);
            double _c5 = _U.getFloat(address + 20L);
            double _c6 = _U.getFloat(address + 24L);
            double _c7 = _U.getFloat(address + 28L);
            return new DoubleDualQuat(_c0, _c1, _c2, _c3, _c4, _c5, _c6, _c7);
        }

        public ByteBuffer storeFloatAbsolute(DoubleDualQuat self, int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return storeFloatAbsoluteElse(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            _U.putFloat(address, (float) self.rX);
            _U.putFloat(address + 4L, (float) self.rY);
            _U.putFloat(address + 8L, (float) self.rZ);
            _U.putFloat(address + 12L, (float) self.rW);
            _U.putFloat(address + 16L, (float) self.dX);
            _U.putFloat(address + 20L, (float) self.dY);
            _U.putFloat(address + 24L, (float) self.dZ);
            _U.putFloat(address + 28L, (float) self.dW);
            return buf;
        }

        private static ByteBuffer storeFloatAbsoluteElse(DoubleDualQuat self, int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.storeFloatAbsolute(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            _U.putFloat(bytes, address, (float) self.rX);
            _U.putFloat(bytes, address + 4L, (float) self.rY);
            _U.putFloat(bytes, address + 8L, (float) self.rZ);
            _U.putFloat(bytes, address + 12L, (float) self.rW);
            _U.putFloat(bytes, address + 16L, (float) self.dX);
            _U.putFloat(bytes, address + 20L, (float) self.dY);
            _U.putFloat(bytes, address + 24L, (float) self.dZ);
            _U.putFloat(bytes, address + 28L, (float) self.dW);
            return buf;
        }

        public DoubleDualQuat loadFloatAbsolute(int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return loadFloatAbsoluteElse(index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            double _c0 = _U.getFloat(address);
            double _c1 = _U.getFloat(address + 4L);
            double _c2 = _U.getFloat(address + 8L);
            double _c3 = _U.getFloat(address + 12L);
            double _c4 = _U.getFloat(address + 16L);
            double _c5 = _U.getFloat(address + 20L);
            double _c6 = _U.getFloat(address + 24L);
            double _c7 = _U.getFloat(address + 28L);
            return new DoubleDualQuat(_c0, _c1, _c2, _c3, _c4, _c5, _c6, _c7);
        }

        private static DoubleDualQuat loadFloatAbsoluteElse(int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.loadFloatAbsolute(index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            double _c0 = _U.getFloat(bytes, address);
            double _c1 = _U.getFloat(bytes, address + 4L);
            double _c2 = _U.getFloat(bytes, address + 8L);
            double _c3 = _U.getFloat(bytes, address + 12L);
            double _c4 = _U.getFloat(bytes, address + 16L);
            double _c5 = _U.getFloat(bytes, address + 20L);
            double _c6 = _U.getFloat(bytes, address + 24L);
            double _c7 = _U.getFloat(bytes, address + 28L);
            return new DoubleDualQuat(_c0, _c1, _c2, _c3, _c4, _c5, _c6, _c7);
        }
    }

    private abstract static class DoubleDualQuatRawOps {
        public abstract DoubleDualQuat storeUnsafe(DoubleDualQuat self, long address);
        public abstract DoubleDualQuat loadUnsafe(long address);
        public abstract DoubleDualQuat storeFloatUnsafe(DoubleDualQuat self, long address);
        public abstract DoubleDualQuat loadFloatUnsafe(long address);
    }

    private static final class DoubleDualQuatRawOpsApi extends DoubleDualQuatRawOps {
        public DoubleDualQuat storeUnsafe(DoubleDualQuat self, long address) {
            self.store(0L, virtualMemory().asSlice(address, 64L));
            return self;
        }

        public DoubleDualQuat loadUnsafe(long address) {
            return DoubleDualQuat.load(0L, virtualMemory().asSlice(address, 64L));
        }

        public DoubleDualQuat storeFloatUnsafe(DoubleDualQuat self, long address) {
            self.storeFloat(0L, virtualMemory().asSlice(address, 32L));
            return self;
        }

        public DoubleDualQuat loadFloatUnsafe(long address) {
            return DoubleDualQuat.loadFloat(0L, virtualMemory().asSlice(address, 32L));
        }
    }

    private static final class DoubleDualQuatRawOpsUnsafe extends DoubleDualQuatRawOps {
        public DoubleDualQuat storeUnsafe(DoubleDualQuat self, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(address, self.rX);
            _U.putDouble(address + 8L, self.rY);
            _U.putDouble(address + 16L, self.rZ);
            _U.putDouble(address + 24L, self.rW);
            _U.putDouble(address + 32L, self.dX);
            _U.putDouble(address + 40L, self.dY);
            _U.putDouble(address + 48L, self.dZ);
            _U.putDouble(address + 56L, self.dW);
            return self;
        }

        public DoubleDualQuat storeHeap(DoubleDualQuat self, byte[] bytes, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(bytes, address, self.rX);
            _U.putDouble(bytes, address + 8L, self.rY);
            _U.putDouble(bytes, address + 16L, self.rZ);
            _U.putDouble(bytes, address + 24L, self.rW);
            _U.putDouble(bytes, address + 32L, self.dX);
            _U.putDouble(bytes, address + 40L, self.dY);
            _U.putDouble(bytes, address + 48L, self.dZ);
            _U.putDouble(bytes, address + 56L, self.dW);
            return self;
        }

        public DoubleDualQuat loadUnsafe(long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getDouble(address);
            double _c1 = _U.getDouble(address + 8L);
            double _c2 = _U.getDouble(address + 16L);
            double _c3 = _U.getDouble(address + 24L);
            double _c4 = _U.getDouble(address + 32L);
            double _c5 = _U.getDouble(address + 40L);
            double _c6 = _U.getDouble(address + 48L);
            double _c7 = _U.getDouble(address + 56L);
            return new DoubleDualQuat(_c0, _c1, _c2, _c3, _c4, _c5, _c6, _c7);
        }

        public DoubleDualQuat loadHeap(byte[] bytes, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getDouble(bytes, address);
            double _c1 = _U.getDouble(bytes, address + 8L);
            double _c2 = _U.getDouble(bytes, address + 16L);
            double _c3 = _U.getDouble(bytes, address + 24L);
            double _c4 = _U.getDouble(bytes, address + 32L);
            double _c5 = _U.getDouble(bytes, address + 40L);
            double _c6 = _U.getDouble(bytes, address + 48L);
            double _c7 = _U.getDouble(bytes, address + 56L);
            return new DoubleDualQuat(_c0, _c1, _c2, _c3, _c4, _c5, _c6, _c7);
        }

        public DoubleDualQuat storeFloatUnsafe(DoubleDualQuat self, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(address, (float) self.rX);
            _U.putFloat(address + 4L, (float) self.rY);
            _U.putFloat(address + 8L, (float) self.rZ);
            _U.putFloat(address + 12L, (float) self.rW);
            _U.putFloat(address + 16L, (float) self.dX);
            _U.putFloat(address + 20L, (float) self.dY);
            _U.putFloat(address + 24L, (float) self.dZ);
            _U.putFloat(address + 28L, (float) self.dW);
            return self;
        }

        public DoubleDualQuat storeFloatHeap(DoubleDualQuat self, byte[] bytes, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(bytes, address, (float) self.rX);
            _U.putFloat(bytes, address + 4L, (float) self.rY);
            _U.putFloat(bytes, address + 8L, (float) self.rZ);
            _U.putFloat(bytes, address + 12L, (float) self.rW);
            _U.putFloat(bytes, address + 16L, (float) self.dX);
            _U.putFloat(bytes, address + 20L, (float) self.dY);
            _U.putFloat(bytes, address + 24L, (float) self.dZ);
            _U.putFloat(bytes, address + 28L, (float) self.dW);
            return self;
        }

        public DoubleDualQuat loadFloatUnsafe(long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getFloat(address);
            double _c1 = _U.getFloat(address + 4L);
            double _c2 = _U.getFloat(address + 8L);
            double _c3 = _U.getFloat(address + 12L);
            double _c4 = _U.getFloat(address + 16L);
            double _c5 = _U.getFloat(address + 20L);
            double _c6 = _U.getFloat(address + 24L);
            double _c7 = _U.getFloat(address + 28L);
            return new DoubleDualQuat(_c0, _c1, _c2, _c3, _c4, _c5, _c6, _c7);
        }

        public DoubleDualQuat loadFloatHeap(byte[] bytes, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getFloat(bytes, address);
            double _c1 = _U.getFloat(bytes, address + 4L);
            double _c2 = _U.getFloat(bytes, address + 8L);
            double _c3 = _U.getFloat(bytes, address + 12L);
            double _c4 = _U.getFloat(bytes, address + 16L);
            double _c5 = _U.getFloat(bytes, address + 20L);
            double _c6 = _U.getFloat(bytes, address + 24L);
            double _c7 = _U.getFloat(bytes, address + 28L);
            return new DoubleDualQuat(_c0, _c1, _c2, _c3, _c4, _c5, _c6, _c7);
        }
    }
}
