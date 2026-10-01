// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2;

import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.nio.ByteBuffer;
import java.nio.LongBuffer;
import java.nio.IntBuffer;
import org.joml2.internal.unsafe.HeapSegments;
import static org.joml2.internal.unsafe.UnsafeOpsHolder.U;
import java.nio.ByteOrder;
import org.joml2.internal.unsafe.UnsafeCopy;
import static org.joml2.internal.unsafe.VirtualMemoryHolder.virtualMemory;

/**
 * Immutable 3D vector of {@code long} components, declared as a value record.
 * <p>
 * All operations leave the receiver unchanged and return their result as a value. An operation
 * whose result equals one of its operands may return that operand instead of allocating a new
 * instance; as a value class, instances have no identity and may be flattened by the JVM.
 * <p>
 * {@code equals} compares the components element-wise with {@code ==}. {@code hashCode} is
 * consistent with it.
 * <p>
 * {@code equalsEpsilon} compares per component with an exact, non-negative integer tolerance: the
 * larger-minus-smaller difference is compared as an unsigned value ({@code Long.compareUnsigned}),
 * so the two are compared exactly without overflow, and a negative {@code epsilon} matches nothing.
 *
 * @param x the {@code x} component
 * @param y the {@code y} component
 * @param z the {@code z} component
 */
@jdk.internal.vm.annotation.LooselyConsistentValue
public value record Long3(long x, long y, long z) {
    /** The number of bytes one instance occupies in the natural {@code store}/{@code load} layout. */
    public static final int BYTES = 24;

    /** The zero vector (all components 0). */
    public static final Long3 ZERO = new Long3(0, 0, 0);

    /**
     * Canonical constructor.
     * <p>
     * Valid input: any value.
     *
     * @param x the {@code x} component
     * @param y the {@code y} component
     * @param z the {@code z} component
     */
    public Long3(long x, long y, long z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    /**
     * Create a new instance initialized to all zeros.
     * <p>
     * Valid input: the method reads no input.
     */
    public Long3() {
        this(0, 0, 0);
    }

    /**
     * Create a vector with all components set to {@code s}.
     * <p>
     * Valid input: any value.
     *
     * @param s the value assigned to every component
     */
    public Long3(long s) {
        this(s, s, s);
    }

    /**
     * Create a vector composed of the given parts, in order.
     * <p>
     * Valid input: any value.
     *
     * @param v0 the {@code x} component
     * @param v1 the {@code y} and {@code z} components
     */
    public Long3(long v0, Long2 v1) {
        this(v0, v1.x(), v1.y());
    }

    /**
     * Create a vector composed of the given parts, in order.
     * <p>
     * Valid input: any value.
     *
     * @param v0 the {@code x} and {@code y} components
     * @param v1 the {@code z} component
     */
    public Long3(Long2 v0, long v1) {
        this(v0.x(), v0.y(), v1);
    }

    /**
     * Create an array of {@code length} elements, each {@link #ZERO}.
     * <p>
     * The array is flat where the JVM lets this library create one: when the application exports
     * {@code java.base/jdk.internal.value} to it
     * ({@code --add-exports java.base/jdk.internal.value=org.joml2}, or {@code =ALL-UNNAMED} on the
     * classpath). Its elements are then stored inline, without an object each: reading one follows
     * no reference and storing one allocates nothing. Such an array holds no {@code null} - storing
     * one throws {@link NullPointerException} - and an element written by one thread while another
     * reads it can be read torn, part old, part new. Without the export it is an ordinary array,
     * filled the same way.
     * <p>
     * Valid input: {@code length} must not be negative.
     *
     * @param length the number of elements
     * @return the new array
     * @throws NegativeArraySizeException if {@code length} is negative
     */
    public static Long3[] newArray(int length) {
        return (Long3[]) org.joml2.internal.value.FlatArrays.newArray(Long3.class, length, ZERO);
    }

    /**
     * Create an array of {@code length} elements, each {@code init}.
     * <p>
     * The array is flat where the JVM lets this library create one: when the application exports
     * {@code java.base/jdk.internal.value} to it
     * ({@code --add-exports java.base/jdk.internal.value=org.joml2}, or {@code =ALL-UNNAMED} on the
     * classpath). Its elements are then stored inline, without an object each: reading one follows
     * no reference and storing one allocates nothing. Such an array holds no {@code null} - storing
     * one throws {@link NullPointerException} - and an element written by one thread while another
     * reads it can be read torn, part old, part new. Without the export it is an ordinary array,
     * filled the same way.
     * <p>
     * Valid input: {@code length} must not be negative.
     *
     * @param length the number of elements
     * @param init the value every element starts as
     * @return the new array
     * @throws NullPointerException if {@code init} is null
     * @throws NegativeArraySizeException if {@code length} is negative
     */
    public static Long3[] newArray(int length, Long3 init) {
        return (Long3[]) org.joml2.internal.value.FlatArrays.newArray(Long3.class, length, init);
    }

    /** {@return the {@code x} component} <p>Valid input: any value. */
    public long x() { return x; }

    /** {@return the {@code y} component} <p>Valid input: any value. */
    public long y() { return y; }

    /** {@return the {@code z} component} <p>Valid input: any value. */
    public long z() { return z; }

    /**
     * Add {@code other} to this vector, returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the vector to add
     * @return the resulting vector
     */
    public Long3 add(Long3 other) {
        long otherX = other.x;
        long otherY = other.y;
        long otherZ = other.z;
        return new Long3(otherX + this.x, otherY + this.y, otherZ + this.z);
    }

    /**
     * Add ({@code otherX}, {@code otherY}, {@code otherZ}) to this vector, returning the result as
     * a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param otherX the {@code x} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherY the {@code y} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherZ the {@code z} component of the vector {@code (otherX, otherY, otherZ)}
     * @return the resulting vector
     */
    public Long3 add(long otherX, long otherY, long otherZ) {
        return new Long3(otherX + this.x, otherY + this.y, otherZ + this.z);
    }

    /**
     * Compute the component-wise ceiling division of this vector by {@code scalar}, returning the
     * result as a value.
     * <p>
     * Valid input: {@code scalar} must be non-zero.
     *
     * @param scalar the divisor
     * @return the resulting vector
     */
    public Long3 ceilDiv(long scalar) {
        return new Long3(java.lang.Math.ceilDiv(this.x, scalar), java.lang.Math.ceilDiv(this.y, scalar), java.lang.Math.ceilDiv(this.z, scalar));
    }

    /**
     * Compute the component-wise ceiling division of this vector by {@code other}, returning the
     * result as a value.
     * <p>
     * Valid input: each component of {@code other} must be non-zero.
     *
     * @param other the vector of per-component divisors
     * @return the resulting vector
     */
    public Long3 ceilDiv(Long3 other) {
        long otherX = other.x;
        long otherY = other.y;
        long otherZ = other.z;
        return new Long3(java.lang.Math.ceilDiv(this.x, otherX), java.lang.Math.ceilDiv(this.y, otherY), java.lang.Math.ceilDiv(this.z, otherZ));
    }

    /**
     * Compute the component-wise ceiling division of this vector by ({@code otherX},
     * {@code otherY}, {@code otherZ}), returning the result as a value.
     * <p>
     * Valid input: each component of {@code (otherX, otherY, otherZ)} must be non-zero.
     *
     * @param otherX the {@code x} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherY the {@code y} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherZ the {@code z} component of the vector {@code (otherX, otherY, otherZ)}
     * @return the resulting vector
     */
    public Long3 ceilDiv(long otherX, long otherY, long otherZ) {
        return new Long3(java.lang.Math.ceilDiv(this.x, otherX), java.lang.Math.ceilDiv(this.y, otherY), java.lang.Math.ceilDiv(this.z, otherZ));
    }

    /**
     * Compute the component-wise ceiling modulus of this vector and {@code scalar}, returning the
     * result as a value.
     * <p>
     * Valid input: {@code scalar} must be non-zero.
     *
     * @param scalar the divisor
     * @return the resulting vector
     */
    public Long3 ceilMod(long scalar) {
        return new Long3(java.lang.Math.ceilMod(this.x, scalar), java.lang.Math.ceilMod(this.y, scalar), java.lang.Math.ceilMod(this.z, scalar));
    }

    /**
     * Compute the component-wise ceiling modulus of this vector and {@code other}, returning the
     * result as a value.
     * <p>
     * Valid input: each component of {@code other} must be non-zero.
     *
     * @param other the vector of per-component divisors
     * @return the resulting vector
     */
    public Long3 ceilMod(Long3 other) {
        long otherX = other.x;
        long otherY = other.y;
        long otherZ = other.z;
        return new Long3(java.lang.Math.ceilMod(this.x, otherX), java.lang.Math.ceilMod(this.y, otherY), java.lang.Math.ceilMod(this.z, otherZ));
    }

    /**
     * Compute the component-wise ceiling modulus of this vector and ({@code otherX},
     * {@code otherY}, {@code otherZ}), returning the result as a value.
     * <p>
     * Valid input: each component of {@code (otherX, otherY, otherZ)} must be non-zero.
     *
     * @param otherX the {@code x} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherY the {@code y} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherZ the {@code z} component of the vector {@code (otherX, otherY, otherZ)}
     * @return the resulting vector
     */
    public Long3 ceilMod(long otherX, long otherY, long otherZ) {
        return new Long3(java.lang.Math.ceilMod(this.x, otherX), java.lang.Math.ceilMod(this.y, otherY), java.lang.Math.ceilMod(this.z, otherZ));
    }

    /**
     * Divide each component of this vector by {@code scalar} (integer division, truncating toward
     * zero), returning the result as a value.
     * <p>
     * Valid input: {@code scalar} must be non-zero.
     *
     * @param scalar the divisor
     * @return the resulting vector
     */
    public Long3 div(long scalar) {
        return new Long3(this.x / scalar, this.y / scalar, this.z / scalar);
    }

    /**
     * Divide this vector component-wise by {@code other} (integer division, truncating toward
     * zero), returning the result as a value.
     * <p>
     * Valid input: each component of {@code other} must be non-zero.
     *
     * @param other the vector of per-component divisors
     * @return the resulting vector
     */
    public Long3 div(Long3 other) {
        long otherX = other.x;
        long otherY = other.y;
        long otherZ = other.z;
        return new Long3(this.x / otherX, this.y / otherY, this.z / otherZ);
    }

    /**
     * Divide this vector component-wise by ({@code otherX}, {@code otherY}, {@code otherZ})
     * (integer division, truncating toward zero), returning the result as a value.
     * <p>
     * Valid input: each component of {@code (otherX, otherY, otherZ)} must be non-zero.
     *
     * @param otherX the {@code x} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherY the {@code y} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherZ the {@code z} component of the vector {@code (otherX, otherY, otherZ)}
     * @return the resulting vector
     */
    public Long3 div(long otherX, long otherY, long otherZ) {
        return new Long3(this.x / otherX, this.y / otherY, this.z / otherZ);
    }

    /**
     * Compute the component-wise floor division of this vector by {@code scalar}, returning the
     * result as a value.
     * <p>
     * Valid input: {@code scalar} must be non-zero.
     *
     * @param scalar the divisor
     * @return the resulting vector
     */
    public Long3 floorDiv(long scalar) {
        return new Long3(Math.floorDiv(this.x, scalar), Math.floorDiv(this.y, scalar), Math.floorDiv(this.z, scalar));
    }

    /**
     * Compute the component-wise floor division of this vector by {@code other}, returning the
     * result as a value.
     * <p>
     * Valid input: each component of {@code other} must be non-zero.
     *
     * @param other the vector of per-component divisors
     * @return the resulting vector
     */
    public Long3 floorDiv(Long3 other) {
        long otherX = other.x;
        long otherY = other.y;
        long otherZ = other.z;
        return new Long3(Math.floorDiv(this.x, otherX), Math.floorDiv(this.y, otherY), Math.floorDiv(this.z, otherZ));
    }

    /**
     * Compute the component-wise floor division of this vector by ({@code otherX}, {@code otherY},
     * {@code otherZ}), returning the result as a value.
     * <p>
     * Valid input: each component of {@code (otherX, otherY, otherZ)} must be non-zero.
     *
     * @param otherX the {@code x} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherY the {@code y} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherZ the {@code z} component of the vector {@code (otherX, otherY, otherZ)}
     * @return the resulting vector
     */
    public Long3 floorDiv(long otherX, long otherY, long otherZ) {
        return new Long3(Math.floorDiv(this.x, otherX), Math.floorDiv(this.y, otherY), Math.floorDiv(this.z, otherZ));
    }

    /**
     * Compute the component-wise floor modulus of this vector and {@code scalar}, returning the
     * result as a value.
     * <p>
     * Valid input: {@code scalar} must be non-zero.
     *
     * @param scalar the divisor
     * @return the resulting vector
     */
    public Long3 floorMod(long scalar) {
        return new Long3(Math.floorMod(this.x, scalar), Math.floorMod(this.y, scalar), Math.floorMod(this.z, scalar));
    }

    /**
     * Compute the component-wise floor modulus of this vector and {@code other}, returning the
     * result as a value.
     * <p>
     * Valid input: each component of {@code other} must be non-zero.
     *
     * @param other the vector of per-component divisors
     * @return the resulting vector
     */
    public Long3 floorMod(Long3 other) {
        long otherX = other.x;
        long otherY = other.y;
        long otherZ = other.z;
        return new Long3(Math.floorMod(this.x, otherX), Math.floorMod(this.y, otherY), Math.floorMod(this.z, otherZ));
    }

    /**
     * Compute the component-wise floor modulus of this vector and ({@code otherX}, {@code otherY},
     * {@code otherZ}), returning the result as a value.
     * <p>
     * Valid input: each component of {@code (otherX, otherY, otherZ)} must be non-zero.
     *
     * @param otherX the {@code x} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherY the {@code y} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherZ the {@code z} component of the vector {@code (otherX, otherY, otherZ)}
     * @return the resulting vector
     */
    public Long3 floorMod(long otherX, long otherY, long otherZ) {
        return new Long3(Math.floorMod(this.x, otherX), Math.floorMod(this.y, otherY), Math.floorMod(this.z, otherZ));
    }

    /**
     * Multiply each component of this vector by {@code scalar}, returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param scalar the factor to multiply each component by
     * @return the resulting vector
     */
    public Long3 mul(long scalar) {
        return new Long3(scalar * this.x, scalar * this.y, scalar * this.z);
    }

    /**
     * Multiply this vector component-wise by {@code other}, returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the vector of per-component factors
     * @return the resulting vector
     */
    public Long3 mul(Long3 other) {
        long otherX = other.x;
        long otherY = other.y;
        long otherZ = other.z;
        return new Long3(otherX * this.x, otherY * this.y, otherZ * this.z);
    }

    /**
     * Multiply this vector component-wise by ({@code otherX}, {@code otherY}, {@code otherZ}),
     * returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param otherX the {@code x} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherY the {@code y} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherZ the {@code z} component of the vector {@code (otherX, otherY, otherZ)}
     * @return the resulting vector
     */
    public Long3 mul(long otherX, long otherY, long otherZ) {
        return new Long3(otherX * this.x, otherY * this.y, otherZ * this.z);
    }

    /**
     * Negate this vector, returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return the resulting vector
     */
    public Long3 negate() {
        return new Long3(-this.x, -this.y, -this.z);
    }

    /**
     * Compute the component-wise truncated remainder of this vector and {@code scalar} (the
     * remainder carries the sign of the dividend, exactly Java's {@code %}, so it pairs with
     * {@code div}), returning the result as a value.
     * <p>
     * Valid input: {@code scalar} must be non-zero.
     *
     * @param scalar the divisor
     * @return the resulting vector
     */
    public Long3 rem(long scalar) {
        return new Long3(this.x % scalar, this.y % scalar, this.z % scalar);
    }

    /**
     * Compute the component-wise truncated remainder of this vector and {@code other} (the
     * remainder carries the sign of the dividend, exactly Java's {@code %}, so it pairs with
     * {@code div}), returning the result as a value.
     * <p>
     * Valid input: each component of {@code other} must be non-zero.
     *
     * @param other the vector of per-component divisors
     * @return the resulting vector
     */
    public Long3 rem(Long3 other) {
        long otherX = other.x;
        long otherY = other.y;
        long otherZ = other.z;
        return new Long3(this.x % otherX, this.y % otherY, this.z % otherZ);
    }

    /**
     * Compute the component-wise truncated remainder of this vector and ({@code otherX},
     * {@code otherY}, {@code otherZ}) (the remainder carries the sign of the dividend, exactly
     * Java's {@code %}, so it pairs with {@code div}), returning the result as a value.
     * <p>
     * Valid input: each component of {@code (otherX, otherY, otherZ)} must be non-zero.
     *
     * @param otherX the {@code x} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherY the {@code y} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherZ the {@code z} component of the vector {@code (otherX, otherY, otherZ)}
     * @return the resulting vector
     */
    public Long3 rem(long otherX, long otherY, long otherZ) {
        return new Long3(this.x % otherX, this.y % otherY, this.z % otherZ);
    }

    /**
     * Subtract {@code other} from this vector, returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the vector to subtract
     * @return the resulting vector
     */
    public Long3 sub(Long3 other) {
        long otherX = other.x;
        long otherY = other.y;
        long otherZ = other.z;
        return new Long3(this.x - otherX, this.y - otherY, this.z - otherZ);
    }

    /**
     * Subtract ({@code otherX}, {@code otherY}, {@code otherZ}) from this vector, returning the
     * result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param otherX the {@code x} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherY the {@code y} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherZ the {@code z} component of the vector {@code (otherX, otherY, otherZ)}
     * @return the resulting vector
     */
    public Long3 sub(long otherX, long otherY, long otherZ) {
        return new Long3(this.x - otherX, this.y - otherY, this.z - otherZ);
    }

    /**
     * Compute the bitwise AND of each component of this vector and {@code other}, returning the
     * result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the other operand of the bitwise AND
     * @return the resulting vector
     */
    public Long3 and(Long3 other) {
        long otherX = other.x;
        long otherY = other.y;
        long otherZ = other.z;
        return new Long3(this.x & otherX, this.y & otherY, this.z & otherZ);
    }

    /**
     * Compute the bitwise AND of each component of this vector and ({@code otherX}, {@code otherY},
     * {@code otherZ}), returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param otherX the {@code x} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherY the {@code y} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherZ the {@code z} component of the vector {@code (otherX, otherY, otherZ)}
     * @return the resulting vector
     */
    public Long3 and(long otherX, long otherY, long otherZ) {
        return new Long3(this.x & otherX, this.y & otherY, this.z & otherZ);
    }

    /**
     * Compute the number of one-bits of each component of this vector, returning the result as a
     * value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return the resulting vector
     */
    public Long3 bitCount() {
        return new Long3(Math.bitCount(this.x), Math.bitCount(this.y), Math.bitCount(this.z));
    }

    /**
     * Compute the bitwise NOT of each component of this vector, returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return the resulting vector
     */
    public Long3 not() {
        return new Long3(~this.x, ~this.y, ~this.z);
    }

    /**
     * Compute the number of leading zero bits of each component of this vector, returning the
     * result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return the resulting vector
     */
    public Long3 numberOfLeadingZeros() {
        return new Long3(Math.numberOfLeadingZeros(this.x), Math.numberOfLeadingZeros(this.y), Math.numberOfLeadingZeros(this.z));
    }

    /**
     * Compute the number of trailing zero bits of each component of this vector, returning the
     * result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return the resulting vector
     */
    public Long3 numberOfTrailingZeros() {
        return new Long3(Math.numberOfTrailingZeros(this.x), Math.numberOfTrailingZeros(this.y), Math.numberOfTrailingZeros(this.z));
    }

    /**
     * Compute the bitwise OR of each component of this vector and {@code other}, returning the
     * result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the other operand of the bitwise OR
     * @return the resulting vector
     */
    public Long3 or(Long3 other) {
        long otherX = other.x;
        long otherY = other.y;
        long otherZ = other.z;
        return new Long3(this.x | otherX, this.y | otherY, this.z | otherZ);
    }

    /**
     * Compute the bitwise OR of each component of this vector and ({@code otherX}, {@code otherY},
     * {@code otherZ}), returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param otherX the {@code x} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherY the {@code y} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherZ the {@code z} component of the vector {@code (otherX, otherY, otherZ)}
     * @return the resulting vector
     */
    public Long3 or(long otherX, long otherY, long otherZ) {
        return new Long3(this.x | otherX, this.y | otherY, this.z | otherZ);
    }

    /**
     * Compute the bit-reversed value of each component of this vector, returning the result as a
     * value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return the resulting vector
     */
    public Long3 reverseBits() {
        return new Long3(Math.reverseBits(this.x), Math.reverseBits(this.y), Math.reverseBits(this.z));
    }

    /**
     * Compute the byte-reversed value of each component of this vector, returning the result as a
     * value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return the resulting vector
     */
    public Long3 reverseBytes() {
        return new Long3(Math.reverseBytes(this.x), Math.reverseBytes(this.y), Math.reverseBytes(this.z));
    }

    /**
     * Rotate the bits of each component of this vector left by {@code distance} positions,
     * returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param distance the number of bit positions to rotate by
     * @return the resulting vector
     */
    public Long3 rotateLeft(long distance) {
        return new Long3(Math.rotateLeft(this.x, distance), Math.rotateLeft(this.y, distance), Math.rotateLeft(this.z, distance));
    }

    /**
     * Rotate the bits of each component of this vector right by {@code distance} positions,
     * returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param distance the number of bit positions to rotate by
     * @return the resulting vector
     */
    public Long3 rotateRight(long distance) {
        return new Long3(Math.rotateRight(this.x, distance), Math.rotateRight(this.y, distance), Math.rotateRight(this.z, distance));
    }

    /**
     * Shift each component of this vector left by {@code shift} bits, returning the result as a
     * value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param shift the number of bit positions to shift by
     * @return the resulting vector
     */
    public Long3 shl(long shift) {
        return new Long3(this.x << shift, this.y << shift, this.z << shift);
    }

    /**
     * Arithmetically shift each component of this vector right by {@code shift} bits, returning the
     * result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param shift the number of bit positions to shift by
     * @return the resulting vector
     */
    public Long3 shr(long shift) {
        return new Long3(this.x >> shift, this.y >> shift, this.z >> shift);
    }

    /**
     * Logically shift each component of this vector right by {@code shift} bits, returning the
     * result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param shift the number of bit positions to shift by
     * @return the resulting vector
     */
    public Long3 ushr(long shift) {
        return new Long3(this.x >>> shift, this.y >>> shift, this.z >>> shift);
    }

    /**
     * Compute the bitwise XOR of each component of this vector and {@code other}, returning the
     * result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the other operand of the bitwise XOR
     * @return the resulting vector
     */
    public Long3 xor(Long3 other) {
        long otherX = other.x;
        long otherY = other.y;
        long otherZ = other.z;
        return new Long3(this.x ^ otherX, this.y ^ otherY, this.z ^ otherZ);
    }

    /**
     * Compute the bitwise XOR of each component of this vector and ({@code otherX}, {@code otherY},
     * {@code otherZ}), returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param otherX the {@code x} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherY the {@code y} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherZ the {@code z} component of the vector {@code (otherX, otherY, otherZ)}
     * @return the resulting vector
     */
    public Long3 xor(long otherX, long otherY, long otherZ) {
        return new Long3(this.x ^ otherX, this.y ^ otherY, this.z ^ otherZ);
    }

    /**
     * Convert this vector to {@code float} precision, returning the result as a new instance.
     * <p>
     * The conversion may lose precision or range.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return a new {@code Float3} holding the result
     */
    public Float3 toFloat() {
        return new Float3(this.x, this.y, this.z);
    }

    /**
     * Convert this vector to {@code double} precision, returning the result as a new instance.
     * <p>
     * The conversion may lose precision or range.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return a new {@code Double3} holding the result
     */
    public Double3 toDouble() {
        return new Double3(this.x, this.y, this.z);
    }

    /**
     * Convert this vector to {@code byte} precision, returning the result as a new instance.
     * <p>
     * The conversion may lose precision or range.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return a new {@code Byte3} holding the result
     */
    public Byte3 toByte() {
        return new Byte3((byte) (this.x), (byte) (this.y), (byte) (this.z));
    }

    /**
     * Convert this vector to {@code short} precision, returning the result as a new instance.
     * <p>
     * The conversion may lose precision or range.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return a new {@code Short3} holding the result
     */
    public Short3 toShort() {
        return new Short3((short) (this.x), (short) (this.y), (short) (this.z));
    }

    /**
     * Convert this vector to {@code int} precision, returning the result as a new instance.
     * <p>
     * The conversion may lose precision or range.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return a new {@code Int3} holding the result
     */
    public Int3 toInt() {
        return new Int3((int) (this.x), (int) (this.y), (int) (this.z));
    }

    /**
     * Create an all-zero vector.
     * <p>
     * Valid input: the method reads no input.
     *
     * @return the resulting vector
     */
    public static Long3 makeZero() {
        return Long3.ZERO;
    }

    /**
     * Compute the absolute value of each component of this vector, returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return the resulting vector
     */
    public Long3 absolute() {
        return new Long3(java.lang.Math.abs(this.x), java.lang.Math.abs(this.y), java.lang.Math.abs(this.z));
    }

    /**
     * Clamp each component of this vector between {@code min} and {@code max}, returning the result
     * as a value.
     * <p>
     * Valid input: {@code min} must not exceed {@code max} in any component.
     *
     * @param min the lower bound
     * @param max the upper bound
     * @return the resulting vector
     */
    public Long3 clamp(long min, long max) {
        return new Long3(java.lang.Math.min(java.lang.Math.max(this.x, min), max), java.lang.Math.min(java.lang.Math.max(this.y, min), max), java.lang.Math.min(java.lang.Math.max(this.z, min), max));
    }

    /**
     * Clamp each component of this vector between {@code min} and {@code max}, returning the result
     * as a value.
     * <p>
     * Valid input: {@code min} must not exceed {@code max} in any component.
     *
     * @param min the per-component lower bounds
     * @param max the per-component upper bounds
     * @return the resulting vector
     */
    public Long3 clamp(Long3 min, Long3 max) {
        long minX = min.x;
        long minY = min.y;
        long minZ = min.z;
        long maxX = max.x;
        long maxY = max.y;
        long maxZ = max.z;
        return new Long3(java.lang.Math.min(java.lang.Math.max(this.x, minX), maxX), java.lang.Math.min(java.lang.Math.max(this.y, minY), maxY), java.lang.Math.min(java.lang.Math.max(this.z, minZ), maxZ));
    }

    /**
     * Clamp each component of this vector between ({@code minX}, {@code minY}, {@code minZ}) and
     * ({@code maxX}, {@code maxY}, {@code maxZ}), returning the result as a value.
     * <p>
     * Valid input: {@code (minX, minY, minZ)} must not exceed {@code (maxX, maxY, maxZ)} in any
     * component.
     *
     * @param minX the {@code x} component of the vector {@code (minX, minY, minZ)}
     * @param minY the {@code y} component of the vector {@code (minX, minY, minZ)}
     * @param minZ the {@code z} component of the vector {@code (minX, minY, minZ)}
     * @param maxX the {@code x} component of the vector {@code (maxX, maxY, maxZ)}
     * @param maxY the {@code y} component of the vector {@code (maxX, maxY, maxZ)}
     * @param maxZ the {@code z} component of the vector {@code (maxX, maxY, maxZ)}
     * @return the resulting vector
     */
    public Long3 clamp(long minX, long minY, long minZ, long maxX, long maxY, long maxZ) {
        return new Long3(java.lang.Math.min(java.lang.Math.max(this.x, minX), maxX), java.lang.Math.min(java.lang.Math.max(this.y, minY), maxY), java.lang.Math.min(java.lang.Math.max(this.z, minZ), maxZ));
    }

    /**
     * Compute the sum of all components of this vector.
     * <p>
     * The value is computed in {@code long}, the widest integer type, so a result outside the
     * {@code long} range wraps.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return the sum of all components of this vector
     */
    public long compAdd() {
        return this.z + (this.x + this.y);
    }

    /**
     * Compute the largest component of this vector.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return the largest component of this vector
     */
    public long compMax() {
        return java.lang.Math.max(java.lang.Math.max(this.x, this.y), this.z);
    }

    /**
     * Compute the smallest component of this vector.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return the smallest component of this vector
     */
    public long compMin() {
        return java.lang.Math.min(java.lang.Math.min(this.x, this.y), this.z);
    }

    /**
     * Compute the product of all components of this vector.
     * <p>
     * The value is computed in {@code long}, the widest integer type, so a result outside the
     * {@code long} range wraps.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return the product of all components of this vector
     */
    public long compMul() {
        return this.z * this.x * this.y;
    }

    /**
     * Compute the cross product of this vector and {@code other}, in that order
     * ({@code this x other}), returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the right operand of the cross product
     * @return the resulting vector
     */
    public Long3 cross(Long3 other) {
        long otherX = other.x;
        long otherY = other.y;
        long otherZ = other.z;
        return new Long3(otherZ * this.y - otherY * this.z, otherX * this.z - otherZ * this.x, otherY * this.x - otherX * this.y);
    }

    /**
     * Compute the cross product of this vector and ({@code otherX}, {@code otherY},
     * {@code otherZ}), in that order ({@code this x (otherX, otherY, otherZ)}), returning the
     * result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param otherX the {@code x} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherY the {@code y} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherZ the {@code z} component of the vector {@code (otherX, otherY, otherZ)}
     * @return the resulting vector
     */
    public Long3 cross(long otherX, long otherY, long otherZ) {
        return new Long3(otherZ * this.y - otherY * this.z, otherX * this.z - otherZ * this.x, otherY * this.x - otherX * this.y);
    }

    /**
     * Compute the squared distance between this vector and {@code other}.
     * <p>
     * The value is computed in {@code long}, the widest integer type, so a result outside the
     * {@code long} range wraps.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the vector to measure the distance to
     * @return the squared distance between this vector and {@code other}
     */
    public long distanceSquared(Long3 other) {
        long _t0 = this.x - other.x;
        long _t1 = this.y - other.y;
        long _t2 = this.z - other.z;
        return _t0 * _t0 + _t1 * _t1 + _t2 * _t2;
    }

    /**
     * Compute the squared distance between this vector and ({@code otherX}, {@code otherY},
     * {@code otherZ}).
     * <p>
     * The value is computed in {@code long}, the widest integer type, so a result outside the
     * {@code long} range wraps.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param otherX the {@code x} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherY the {@code y} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherZ the {@code z} component of the vector {@code (otherX, otherY, otherZ)}
     * @return the squared distance between this vector and ({@code otherX}, {@code otherY},
     *        {@code otherZ})
     */
    public long distanceSquared(long otherX, long otherY, long otherZ) {
        long _t0 = this.x - otherX;
        long _t1 = this.y - otherY;
        long _t2 = this.z - otherZ;
        return _t0 * _t0 + _t1 * _t1 + _t2 * _t2;
    }

    /**
     * Compute the dot product of this vector and {@code other}.
     * <p>
     * The value is computed in {@code long}, the widest integer type, so a result outside the
     * {@code long} range wraps.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the other operand of the dot product
     * @return the dot product of this vector and {@code other}
     */
    public long dot(Long3 other) {
        return other.x * this.x + other.y * this.y + other.z * this.z;
    }

    /**
     * Compute the dot product of this vector and ({@code otherX}, {@code otherY}, {@code otherZ}).
     * <p>
     * The value is computed in {@code long}, the widest integer type, so a result outside the
     * {@code long} range wraps.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param otherX the {@code x} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherY the {@code y} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherZ the {@code z} component of the vector {@code (otherX, otherY, otherZ)}
     * @return the dot product of this vector and ({@code otherX}, {@code otherY}, {@code otherZ})
     */
    public long dot(long otherX, long otherY, long otherZ) {
        return otherX * this.x + otherY * this.y + otherZ * this.z;
    }

    /**
     * Compute the squared length of this vector.
     * <p>
     * The value is computed in {@code long}, the widest integer type, so a result outside the
     * {@code long} range wraps.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return the squared length of this vector
     */
    public long lengthSquared() {
        return this.x * this.x + this.y * this.y + this.z * this.z;
    }

    /**
     * Compute the Manhattan distance between this vector and {@code other}.
     * <p>
     * The value is computed in {@code long}, the widest integer type, so a result outside the
     * {@code long} range wraps.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the vector to measure the distance to
     * @return the Manhattan distance between this vector and {@code other}
     */
    public long manhattanDistance(Long3 other) {
        return java.lang.Math.abs(this.x - other.x) + java.lang.Math.abs(this.y - other.y) + java.lang.Math.abs(this.z - other.z);
    }

    /**
     * Compute the Manhattan distance between this vector and ({@code otherX}, {@code otherY},
     * {@code otherZ}).
     * <p>
     * The value is computed in {@code long}, the widest integer type, so a result outside the
     * {@code long} range wraps.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param otherX the {@code x} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherY the {@code y} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherZ the {@code z} component of the vector {@code (otherX, otherY, otherZ)}
     * @return the Manhattan distance between this vector and ({@code otherX}, {@code otherY},
     *        {@code otherZ})
     */
    public long manhattanDistance(long otherX, long otherY, long otherZ) {
        return java.lang.Math.abs(this.x - otherX) + java.lang.Math.abs(this.y - otherY) + java.lang.Math.abs(this.z - otherZ);
    }

    /**
     * Compute the Manhattan length (sum of the absolute components) of this vector.
     * <p>
     * The value is computed in {@code long}, the widest integer type, so a result outside the
     * {@code long} range wraps.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return the Manhattan length (sum of the absolute components) of this vector
     */
    public long manhattanLength() {
        return java.lang.Math.abs(this.x) + java.lang.Math.abs(this.y) + java.lang.Math.abs(this.z);
    }

    /**
     * Compute the larger of each component of this vector and {@code scalar}, returning the result
     * as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param scalar the value to take the component-wise maximum with
     * @return the resulting vector
     */
    public Long3 max(long scalar) {
        return new Long3(java.lang.Math.max(this.x, scalar), java.lang.Math.max(this.y, scalar), java.lang.Math.max(this.z, scalar));
    }

    /**
     * Compute the larger of each component of this vector and the corresponding component of
     * {@code other}, returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the vector to take the component-wise maximum with
     * @return the resulting vector
     */
    public Long3 max(Long3 other) {
        long otherX = other.x;
        long otherY = other.y;
        long otherZ = other.z;
        return new Long3(java.lang.Math.max(this.x, otherX), java.lang.Math.max(this.y, otherY), java.lang.Math.max(this.z, otherZ));
    }

    /**
     * Compute the larger of each component of this vector and the corresponding component of
     * ({@code otherX}, {@code otherY}, {@code otherZ}), returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param otherX the {@code x} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherY the {@code y} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherZ the {@code z} component of the vector {@code (otherX, otherY, otherZ)}
     * @return the resulting vector
     */
    public Long3 max(long otherX, long otherY, long otherZ) {
        return new Long3(java.lang.Math.max(this.x, otherX), java.lang.Math.max(this.y, otherY), java.lang.Math.max(this.z, otherZ));
    }

    /**
     * Compute the smaller of each component of this vector and {@code scalar}, returning the result
     * as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param scalar the value to take the component-wise minimum with
     * @return the resulting vector
     */
    public Long3 min(long scalar) {
        return new Long3(java.lang.Math.min(this.x, scalar), java.lang.Math.min(this.y, scalar), java.lang.Math.min(this.z, scalar));
    }

    /**
     * Compute the smaller of each component of this vector and the corresponding component of
     * {@code other}, returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the vector to take the component-wise minimum with
     * @return the resulting vector
     */
    public Long3 min(Long3 other) {
        long otherX = other.x;
        long otherY = other.y;
        long otherZ = other.z;
        return new Long3(java.lang.Math.min(this.x, otherX), java.lang.Math.min(this.y, otherY), java.lang.Math.min(this.z, otherZ));
    }

    /**
     * Compute the smaller of each component of this vector and the corresponding component of
     * ({@code otherX}, {@code otherY}, {@code otherZ}), returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param otherX the {@code x} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherY the {@code y} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherZ the {@code z} component of the vector {@code (otherX, otherY, otherZ)}
     * @return the resulting vector
     */
    public Long3 min(long otherX, long otherY, long otherZ) {
        return new Long3(java.lang.Math.min(this.x, otherX), java.lang.Math.min(this.y, otherY), java.lang.Math.min(this.z, otherZ));
    }

    /**
     * Compute the sign of each component of this vector, returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return the resulting vector
     */
    public Long3 sign() {
        return new Long3(Math.signum(this.x), Math.signum(this.y), Math.signum(this.z));
    }

    /**
     * Add {@code other} to this vector, clamping to the value range instead of overflowing,
     * returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the vector to add
     * @return the resulting vector
     */
    public Long3 satAdd(Long3 other) {
        long otherX = other.x;
        long otherY = other.y;
        long otherZ = other.z;
        return new Long3(org.joml2.SaturatingMath.satAddL(this.x, otherX), org.joml2.SaturatingMath.satAddL(this.y, otherY), org.joml2.SaturatingMath.satAddL(this.z, otherZ));
    }

    /**
     * Add ({@code otherX}, {@code otherY}, {@code otherZ}) to this vector, clamping to the value
     * range instead of overflowing, returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param otherX the {@code x} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherY the {@code y} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherZ the {@code z} component of the vector {@code (otherX, otherY, otherZ)}
     * @return the resulting vector
     */
    public Long3 satAdd(long otherX, long otherY, long otherZ) {
        return new Long3(org.joml2.SaturatingMath.satAddL(this.x, otherX), org.joml2.SaturatingMath.satAddL(this.y, otherY), org.joml2.SaturatingMath.satAddL(this.z, otherZ));
    }

    /**
     * Multiply this vector by {@code other}, clamping to the value range instead of overflowing,
     * returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the vector of per-component factors
     * @return the resulting vector
     */
    public Long3 satMul(Long3 other) {
        long otherX = other.x;
        long otherY = other.y;
        long otherZ = other.z;
        return new Long3(org.joml2.SaturatingMath.satMulL(this.x, otherX), org.joml2.SaturatingMath.satMulL(this.y, otherY), org.joml2.SaturatingMath.satMulL(this.z, otherZ));
    }

    /**
     * Multiply this vector by ({@code otherX}, {@code otherY}, {@code otherZ}), clamping to the
     * value range instead of overflowing, returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param otherX the {@code x} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherY the {@code y} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherZ the {@code z} component of the vector {@code (otherX, otherY, otherZ)}
     * @return the resulting vector
     */
    public Long3 satMul(long otherX, long otherY, long otherZ) {
        return new Long3(org.joml2.SaturatingMath.satMulL(this.x, otherX), org.joml2.SaturatingMath.satMulL(this.y, otherY), org.joml2.SaturatingMath.satMulL(this.z, otherZ));
    }

    /**
     * Negate this vector, clamping to the value range instead of overflowing, returning the result
     * as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return the resulting vector
     */
    public Long3 satNegate() {
        return new Long3(org.joml2.SaturatingMath.satNegL(this.x), org.joml2.SaturatingMath.satNegL(this.y), org.joml2.SaturatingMath.satNegL(this.z));
    }

    /**
     * Subtract {@code other} from this vector, clamping to the value range instead of overflowing,
     * returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the vector to subtract
     * @return the resulting vector
     */
    public Long3 satSub(Long3 other) {
        long otherX = other.x;
        long otherY = other.y;
        long otherZ = other.z;
        return new Long3(org.joml2.SaturatingMath.satSubL(this.x, otherX), org.joml2.SaturatingMath.satSubL(this.y, otherY), org.joml2.SaturatingMath.satSubL(this.z, otherZ));
    }

    /**
     * Subtract ({@code otherX}, {@code otherY}, {@code otherZ}) from this vector, clamping to the
     * value range instead of overflowing, returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param otherX the {@code x} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherY the {@code y} component of the vector {@code (otherX, otherY, otherZ)}
     * @param otherZ the {@code z} component of the vector {@code (otherX, otherY, otherZ)}
     * @return the resulting vector
     */
    public Long3 satSub(long otherX, long otherY, long otherZ) {
        return new Long3(org.joml2.SaturatingMath.satSubL(this.x, otherX), org.joml2.SaturatingMath.satSubL(this.y, otherY), org.joml2.SaturatingMath.satSubL(this.z, otherZ));
    }

    /**
     * Copy the {@code x}, {@code y} and {@code z} components of this vector into a 4D vector with
     * {@code w = 0}, returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return the resulting vector
     */
    public Long4 xyz0() {
        return new Long4(this.x, this.y, this.z, 0L);
    }

    /**
     * Copy the {@code x}, {@code y} and {@code z} components of this vector into a 4D vector with
     * {@code w = 1}, returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return the resulting vector
     */
    public Long4 xyz1() {
        return new Long4(this.x, this.y, this.z, 1L);
    }

    /**
     * {@return a copy of this vector with the X component replaced by the given value}
     * <p>
     * Valid input: any value.
     *
     * @param x the new value of the {@code x} component
     */
    public Long3 withX(long x) {
        return new Long3(x, this.y, this.z);
    }

    /**
     * {@return a copy of this vector with the Y component replaced by the given value}
     * <p>
     * Valid input: any value.
     *
     * @param y the new value of the {@code y} component
     */
    public Long3 withY(long y) {
        return new Long3(this.x, y, this.z);
    }

    /**
     * {@return a copy of this vector with the XY components replaced by the given values}
     * <p>
     * Valid input: any value.
     *
     * @param x the new value of the {@code x} component
     * @param y the new value of the {@code y} component
     */
    public Long3 withXY(long x, long y) {
        return new Long3(x, y, this.z);
    }

    /**
     * {@return a copy of this vector with the Z component replaced by the given value}
     * <p>
     * Valid input: any value.
     *
     * @param z the new value of the {@code z} component
     */
    public Long3 withZ(long z) {
        return new Long3(this.x, this.y, z);
    }

    /**
     * {@return a copy of this vector with the XZ components replaced by the given values}
     * <p>
     * Valid input: any value.
     *
     * @param x the new value of the {@code x} component
     * @param z the new value of the {@code z} component
     */
    public Long3 withXZ(long x, long z) {
        return new Long3(x, this.y, z);
    }

    /**
     * {@return a copy of this vector with the YZ components replaced by the given values}
     * <p>
     * Valid input: any value.
     *
     * @param y the new value of the {@code y} component
     * @param z the new value of the {@code z} component
     */
    public Long3 withYZ(long y, long z) {
        return new Long3(this.x, y, z);
    }

    /**
     * {@return a copy of this vector with the XYZ components replaced by the given values}
     * <p>
     * Valid input: any value.
     *
     * @param x the new value of the {@code x} component
     * @param y the new value of the {@code y} component
     * @param z the new value of the {@code z} component
     */
    public Long3 withXYZ(long x, long y, long z) {
        return new Long3(x, y, z);
    }

    /**
     * Get the component at index {@code i}: 0 for {@code x}, 1 for {@code y} and 2 for {@code z}.
     * <p>
     * Valid input: any value.
     *
     * @param i the component index
     * @return the component at index {@code i}
     * @throws IndexOutOfBoundsException if {@code i} is not in {@code [0, 3)}
     */
    public long get(int i) {
        return switch (i) {
            case 0 -> x;
            case 1 -> y;
            case 2 -> z;
            default -> throw new IndexOutOfBoundsException("Index out of range: " + i);
        };
    }

    /**
     * {@return a copy of this vector with the component at index {@code i} replaced by {@code v}}
     * The indices are 0 for {@code x}, 1 for {@code y} and 2 for {@code z}.
     * <p>
     * Valid input: any value.
     *
     * @param i the index of the component to replace
     * @param v the new value of that component
     * @throws IndexOutOfBoundsException if {@code i} is not in {@code [0, 3)}
     */
    public Long3 withComponent(int i, long v) {
        return switch (i) {
            case 0 -> new Long3(v, y, z);
            case 1 -> new Long3(x, v, z);
            case 2 -> new Long3(x, y, v);
            default -> throw new IndexOutOfBoundsException("Index out of range: " + i);
        };
    }

    /**
     * {@return the index of the component with the largest absolute value} The indices are 0 for
     * {@code x}, 1 for {@code y} and 2 for {@code z}; of several components with that absolute
     * value, the first one's index is returned.
     * <p>
     * Valid input: any value.
     */
    public int maxAbsIndex() {
        long m = x > 0 ? -x : x;
        int i = 0;
        long a1 = y > 0 ? -y : y;
        if (a1 < m) {
            m = a1;
            i = 1;
        }
        long a2 = z > 0 ? -z : z;
        if (a2 < m) {
            i = 2;
        }
        return i;
    }

    /**
     * {@return the index of the component with the smallest absolute value} The indices are 0 for
     * {@code x}, 1 for {@code y} and 2 for {@code z}; of several components with that absolute
     * value, the first one's index is returned.
     * <p>
     * Valid input: any value.
     */
    public int minAbsIndex() {
        long m = x > 0 ? -x : x;
        int i = 0;
        long a1 = y > 0 ? -y : y;
        if (a1 > m) {
            m = a1;
            i = 1;
        }
        long a2 = z > 0 ? -z : z;
        if (a2 > m) {
            i = 2;
        }
        return i;
    }

    /** {@return a new vector holding the components ({@code x}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long2 xx() {
        return new Long2(x, x);
    }

    /** {@return a new vector holding the components ({@code x}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long2 xy() {
        return new Long2(x, y);
    }

    /** {@return a new vector holding the components ({@code x}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long2 xz() {
        return new Long2(x, z);
    }

    /** {@return a new vector holding the components ({@code y}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long2 yx() {
        return new Long2(y, x);
    }

    /** {@return a new vector holding the components ({@code y}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long2 yy() {
        return new Long2(y, y);
    }

    /** {@return a new vector holding the components ({@code y}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long2 yz() {
        return new Long2(y, z);
    }

    /** {@return a new vector holding the components ({@code z}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long2 zx() {
        return new Long2(z, x);
    }

    /** {@return a new vector holding the components ({@code z}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long2 zy() {
        return new Long2(z, y);
    }

    /** {@return a new vector holding the components ({@code z}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long2 zz() {
        return new Long2(z, z);
    }

    /** {@return a new vector holding the components ({@code x}, {@code x}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long3 xxx() {
        return new Long3(x, x, x);
    }

    /** {@return a new vector holding the components ({@code x}, {@code x}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long3 xxy() {
        return new Long3(x, x, y);
    }

    /** {@return a new vector holding the components ({@code x}, {@code x}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long3 xxz() {
        return new Long3(x, x, z);
    }

    /** {@return a new vector holding the components ({@code x}, {@code y}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long3 xyx() {
        return new Long3(x, y, x);
    }

    /** {@return a new vector holding the components ({@code x}, {@code y}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long3 xyy() {
        return new Long3(x, y, y);
    }

    /** {@return a new vector holding the components ({@code x}, {@code y}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long3 xyz() {
        return new Long3(x, y, z);
    }

    /** {@return a new vector holding the components ({@code x}, {@code z}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long3 xzx() {
        return new Long3(x, z, x);
    }

    /** {@return a new vector holding the components ({@code x}, {@code z}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long3 xzy() {
        return new Long3(x, z, y);
    }

    /** {@return a new vector holding the components ({@code x}, {@code z}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long3 xzz() {
        return new Long3(x, z, z);
    }

    /** {@return a new vector holding the components ({@code y}, {@code x}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long3 yxx() {
        return new Long3(y, x, x);
    }

    /** {@return a new vector holding the components ({@code y}, {@code x}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long3 yxy() {
        return new Long3(y, x, y);
    }

    /** {@return a new vector holding the components ({@code y}, {@code x}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long3 yxz() {
        return new Long3(y, x, z);
    }

    /** {@return a new vector holding the components ({@code y}, {@code y}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long3 yyx() {
        return new Long3(y, y, x);
    }

    /** {@return a new vector holding the components ({@code y}, {@code y}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long3 yyy() {
        return new Long3(y, y, y);
    }

    /** {@return a new vector holding the components ({@code y}, {@code y}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long3 yyz() {
        return new Long3(y, y, z);
    }

    /** {@return a new vector holding the components ({@code y}, {@code z}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long3 yzx() {
        return new Long3(y, z, x);
    }

    /** {@return a new vector holding the components ({@code y}, {@code z}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long3 yzy() {
        return new Long3(y, z, y);
    }

    /** {@return a new vector holding the components ({@code y}, {@code z}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long3 yzz() {
        return new Long3(y, z, z);
    }

    /** {@return a new vector holding the components ({@code z}, {@code x}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long3 zxx() {
        return new Long3(z, x, x);
    }

    /** {@return a new vector holding the components ({@code z}, {@code x}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long3 zxy() {
        return new Long3(z, x, y);
    }

    /** {@return a new vector holding the components ({@code z}, {@code x}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long3 zxz() {
        return new Long3(z, x, z);
    }

    /** {@return a new vector holding the components ({@code z}, {@code y}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long3 zyx() {
        return new Long3(z, y, x);
    }

    /** {@return a new vector holding the components ({@code z}, {@code y}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long3 zyy() {
        return new Long3(z, y, y);
    }

    /** {@return a new vector holding the components ({@code z}, {@code y}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long3 zyz() {
        return new Long3(z, y, z);
    }

    /** {@return a new vector holding the components ({@code z}, {@code z}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long3 zzx() {
        return new Long3(z, z, x);
    }

    /** {@return a new vector holding the components ({@code z}, {@code z}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long3 zzy() {
        return new Long3(z, z, y);
    }

    /** {@return a new vector holding the components ({@code z}, {@code z}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long3 zzz() {
        return new Long3(z, z, z);
    }

    /** {@return a new vector holding the components ({@code x}, {@code x}, {@code x}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 xxxx() {
        return new Long4(x, x, x, x);
    }

    /** {@return a new vector holding the components ({@code x}, {@code x}, {@code x}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 xxxy() {
        return new Long4(x, x, x, y);
    }

    /** {@return a new vector holding the components ({@code x}, {@code x}, {@code x}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 xxxz() {
        return new Long4(x, x, x, z);
    }

    /** {@return a new vector holding the components ({@code x}, {@code x}, {@code y}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 xxyx() {
        return new Long4(x, x, y, x);
    }

    /** {@return a new vector holding the components ({@code x}, {@code x}, {@code y}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 xxyy() {
        return new Long4(x, x, y, y);
    }

    /** {@return a new vector holding the components ({@code x}, {@code x}, {@code y}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 xxyz() {
        return new Long4(x, x, y, z);
    }

    /** {@return a new vector holding the components ({@code x}, {@code x}, {@code z}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 xxzx() {
        return new Long4(x, x, z, x);
    }

    /** {@return a new vector holding the components ({@code x}, {@code x}, {@code z}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 xxzy() {
        return new Long4(x, x, z, y);
    }

    /** {@return a new vector holding the components ({@code x}, {@code x}, {@code z}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 xxzz() {
        return new Long4(x, x, z, z);
    }

    /** {@return a new vector holding the components ({@code x}, {@code y}, {@code x}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 xyxx() {
        return new Long4(x, y, x, x);
    }

    /** {@return a new vector holding the components ({@code x}, {@code y}, {@code x}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 xyxy() {
        return new Long4(x, y, x, y);
    }

    /** {@return a new vector holding the components ({@code x}, {@code y}, {@code x}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 xyxz() {
        return new Long4(x, y, x, z);
    }

    /** {@return a new vector holding the components ({@code x}, {@code y}, {@code y}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 xyyx() {
        return new Long4(x, y, y, x);
    }

    /** {@return a new vector holding the components ({@code x}, {@code y}, {@code y}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 xyyy() {
        return new Long4(x, y, y, y);
    }

    /** {@return a new vector holding the components ({@code x}, {@code y}, {@code y}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 xyyz() {
        return new Long4(x, y, y, z);
    }

    /** {@return a new vector holding the components ({@code x}, {@code y}, {@code z}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 xyzx() {
        return new Long4(x, y, z, x);
    }

    /** {@return a new vector holding the components ({@code x}, {@code y}, {@code z}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 xyzy() {
        return new Long4(x, y, z, y);
    }

    /** {@return a new vector holding the components ({@code x}, {@code y}, {@code z}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 xyzz() {
        return new Long4(x, y, z, z);
    }

    /** {@return a new vector holding the components ({@code x}, {@code z}, {@code x}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 xzxx() {
        return new Long4(x, z, x, x);
    }

    /** {@return a new vector holding the components ({@code x}, {@code z}, {@code x}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 xzxy() {
        return new Long4(x, z, x, y);
    }

    /** {@return a new vector holding the components ({@code x}, {@code z}, {@code x}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 xzxz() {
        return new Long4(x, z, x, z);
    }

    /** {@return a new vector holding the components ({@code x}, {@code z}, {@code y}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 xzyx() {
        return new Long4(x, z, y, x);
    }

    /** {@return a new vector holding the components ({@code x}, {@code z}, {@code y}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 xzyy() {
        return new Long4(x, z, y, y);
    }

    /** {@return a new vector holding the components ({@code x}, {@code z}, {@code y}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 xzyz() {
        return new Long4(x, z, y, z);
    }

    /** {@return a new vector holding the components ({@code x}, {@code z}, {@code z}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 xzzx() {
        return new Long4(x, z, z, x);
    }

    /** {@return a new vector holding the components ({@code x}, {@code z}, {@code z}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 xzzy() {
        return new Long4(x, z, z, y);
    }

    /** {@return a new vector holding the components ({@code x}, {@code z}, {@code z}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 xzzz() {
        return new Long4(x, z, z, z);
    }

    /** {@return a new vector holding the components ({@code y}, {@code x}, {@code x}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 yxxx() {
        return new Long4(y, x, x, x);
    }

    /** {@return a new vector holding the components ({@code y}, {@code x}, {@code x}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 yxxy() {
        return new Long4(y, x, x, y);
    }

    /** {@return a new vector holding the components ({@code y}, {@code x}, {@code x}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 yxxz() {
        return new Long4(y, x, x, z);
    }

    /** {@return a new vector holding the components ({@code y}, {@code x}, {@code y}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 yxyx() {
        return new Long4(y, x, y, x);
    }

    /** {@return a new vector holding the components ({@code y}, {@code x}, {@code y}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 yxyy() {
        return new Long4(y, x, y, y);
    }

    /** {@return a new vector holding the components ({@code y}, {@code x}, {@code y}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 yxyz() {
        return new Long4(y, x, y, z);
    }

    /** {@return a new vector holding the components ({@code y}, {@code x}, {@code z}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 yxzx() {
        return new Long4(y, x, z, x);
    }

    /** {@return a new vector holding the components ({@code y}, {@code x}, {@code z}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 yxzy() {
        return new Long4(y, x, z, y);
    }

    /** {@return a new vector holding the components ({@code y}, {@code x}, {@code z}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 yxzz() {
        return new Long4(y, x, z, z);
    }

    /** {@return a new vector holding the components ({@code y}, {@code y}, {@code x}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 yyxx() {
        return new Long4(y, y, x, x);
    }

    /** {@return a new vector holding the components ({@code y}, {@code y}, {@code x}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 yyxy() {
        return new Long4(y, y, x, y);
    }

    /** {@return a new vector holding the components ({@code y}, {@code y}, {@code x}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 yyxz() {
        return new Long4(y, y, x, z);
    }

    /** {@return a new vector holding the components ({@code y}, {@code y}, {@code y}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 yyyx() {
        return new Long4(y, y, y, x);
    }

    /** {@return a new vector holding the components ({@code y}, {@code y}, {@code y}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 yyyy() {
        return new Long4(y, y, y, y);
    }

    /** {@return a new vector holding the components ({@code y}, {@code y}, {@code y}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 yyyz() {
        return new Long4(y, y, y, z);
    }

    /** {@return a new vector holding the components ({@code y}, {@code y}, {@code z}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 yyzx() {
        return new Long4(y, y, z, x);
    }

    /** {@return a new vector holding the components ({@code y}, {@code y}, {@code z}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 yyzy() {
        return new Long4(y, y, z, y);
    }

    /** {@return a new vector holding the components ({@code y}, {@code y}, {@code z}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 yyzz() {
        return new Long4(y, y, z, z);
    }

    /** {@return a new vector holding the components ({@code y}, {@code z}, {@code x}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 yzxx() {
        return new Long4(y, z, x, x);
    }

    /** {@return a new vector holding the components ({@code y}, {@code z}, {@code x}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 yzxy() {
        return new Long4(y, z, x, y);
    }

    /** {@return a new vector holding the components ({@code y}, {@code z}, {@code x}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 yzxz() {
        return new Long4(y, z, x, z);
    }

    /** {@return a new vector holding the components ({@code y}, {@code z}, {@code y}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 yzyx() {
        return new Long4(y, z, y, x);
    }

    /** {@return a new vector holding the components ({@code y}, {@code z}, {@code y}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 yzyy() {
        return new Long4(y, z, y, y);
    }

    /** {@return a new vector holding the components ({@code y}, {@code z}, {@code y}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 yzyz() {
        return new Long4(y, z, y, z);
    }

    /** {@return a new vector holding the components ({@code y}, {@code z}, {@code z}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 yzzx() {
        return new Long4(y, z, z, x);
    }

    /** {@return a new vector holding the components ({@code y}, {@code z}, {@code z}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 yzzy() {
        return new Long4(y, z, z, y);
    }

    /** {@return a new vector holding the components ({@code y}, {@code z}, {@code z}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 yzzz() {
        return new Long4(y, z, z, z);
    }

    /** {@return a new vector holding the components ({@code z}, {@code x}, {@code x}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 zxxx() {
        return new Long4(z, x, x, x);
    }

    /** {@return a new vector holding the components ({@code z}, {@code x}, {@code x}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 zxxy() {
        return new Long4(z, x, x, y);
    }

    /** {@return a new vector holding the components ({@code z}, {@code x}, {@code x}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 zxxz() {
        return new Long4(z, x, x, z);
    }

    /** {@return a new vector holding the components ({@code z}, {@code x}, {@code y}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 zxyx() {
        return new Long4(z, x, y, x);
    }

    /** {@return a new vector holding the components ({@code z}, {@code x}, {@code y}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 zxyy() {
        return new Long4(z, x, y, y);
    }

    /** {@return a new vector holding the components ({@code z}, {@code x}, {@code y}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 zxyz() {
        return new Long4(z, x, y, z);
    }

    /** {@return a new vector holding the components ({@code z}, {@code x}, {@code z}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 zxzx() {
        return new Long4(z, x, z, x);
    }

    /** {@return a new vector holding the components ({@code z}, {@code x}, {@code z}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 zxzy() {
        return new Long4(z, x, z, y);
    }

    /** {@return a new vector holding the components ({@code z}, {@code x}, {@code z}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 zxzz() {
        return new Long4(z, x, z, z);
    }

    /** {@return a new vector holding the components ({@code z}, {@code y}, {@code x}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 zyxx() {
        return new Long4(z, y, x, x);
    }

    /** {@return a new vector holding the components ({@code z}, {@code y}, {@code x}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 zyxy() {
        return new Long4(z, y, x, y);
    }

    /** {@return a new vector holding the components ({@code z}, {@code y}, {@code x}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 zyxz() {
        return new Long4(z, y, x, z);
    }

    /** {@return a new vector holding the components ({@code z}, {@code y}, {@code y}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 zyyx() {
        return new Long4(z, y, y, x);
    }

    /** {@return a new vector holding the components ({@code z}, {@code y}, {@code y}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 zyyy() {
        return new Long4(z, y, y, y);
    }

    /** {@return a new vector holding the components ({@code z}, {@code y}, {@code y}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 zyyz() {
        return new Long4(z, y, y, z);
    }

    /** {@return a new vector holding the components ({@code z}, {@code y}, {@code z}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 zyzx() {
        return new Long4(z, y, z, x);
    }

    /** {@return a new vector holding the components ({@code z}, {@code y}, {@code z}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 zyzy() {
        return new Long4(z, y, z, y);
    }

    /** {@return a new vector holding the components ({@code z}, {@code y}, {@code z}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 zyzz() {
        return new Long4(z, y, z, z);
    }

    /** {@return a new vector holding the components ({@code z}, {@code z}, {@code x}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 zzxx() {
        return new Long4(z, z, x, x);
    }

    /** {@return a new vector holding the components ({@code z}, {@code z}, {@code x}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 zzxy() {
        return new Long4(z, z, x, y);
    }

    /** {@return a new vector holding the components ({@code z}, {@code z}, {@code x}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 zzxz() {
        return new Long4(z, z, x, z);
    }

    /** {@return a new vector holding the components ({@code z}, {@code z}, {@code y}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 zzyx() {
        return new Long4(z, z, y, x);
    }

    /** {@return a new vector holding the components ({@code z}, {@code z}, {@code y}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 zzyy() {
        return new Long4(z, z, y, y);
    }

    /** {@return a new vector holding the components ({@code z}, {@code z}, {@code y}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 zzyz() {
        return new Long4(z, z, y, z);
    }

    /** {@return a new vector holding the components ({@code z}, {@code z}, {@code z}, {@code x}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 zzzx() {
        return new Long4(z, z, z, x);
    }

    /** {@return a new vector holding the components ({@code z}, {@code z}, {@code z}, {@code y}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 zzzy() {
        return new Long4(z, z, z, y);
    }

    /** {@return a new vector holding the components ({@code z}, {@code z}, {@code z}, {@code z}) of this vector, in that order} <p>Valid input: any value. */
    public Long4 zzzz() {
        return new Long4(z, z, z, z);
    }

    @Override public String toString() {
        return "Long3(" + this.x + ", " + this.y + ", " + this.z + ")";
    }

    @Override public boolean equals(@org.jspecify.annotations.Nullable Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Long3)) return false;
        Long3 o = (Long3) obj;
        return x == o.x
            && y == o.y
            && z == o.z;
    }

    @Override public int hashCode() {
        int h = 1;
        h = 31 * h + (int) (x ^ (x >>> 32));
        h = 31 * h + (int) (y ^ (y >>> 32));
        h = 31 * h + (int) (z ^ (z >>> 32));
        return h;
    }

    /** {@return whether all components of this value are finite} Integer components always are, so this always returns {@code true}. <p>Valid input: any value. */
    public boolean isFinite() {
        return true;
    }

    /** {@return whether any component of this value is NaN} Integer components never are, so this always returns {@code false}. <p>Valid input: any value. */
    public boolean isNaN() {
        return false;
    }

    /**
     * Compare this value component-wise against {@code other}, allowing a difference of at
     * most {@code epsilon} per component.
     * <p>
     * {@code equalsEpsilon} compares per component with an exact, non-negative integer tolerance:
     * the larger-minus-smaller difference is compared as an unsigned value ({@code
     * Long.compareUnsigned}), so the two are compared exactly without overflow, and a negative
     * {@code epsilon} matches nothing.
     * <p>
     * Valid input: any value.
     *
     * @param other the value to compare against
     * @param epsilon the maximum allowed difference per component
     * @return {@code true} if all components differ by at most {@code epsilon}, {@code false} otherwise
     */
    public boolean equalsEpsilon(Long3 other, long epsilon) {
        return epsilon >= 0
            && Long.compareUnsigned(x >= other.x ? x - other.x : other.x - x, epsilon) <= 0
            && Long.compareUnsigned(y >= other.y ? y - other.y : other.y - y, epsilon) <= 0
            && Long.compareUnsigned(z >= other.z ? z - other.z : other.z - z, epsilon) <= 0;
    }

    /** Store/load dispatch targets, picked on the first store/load (see {@code Joml.storeLoadBackend()}). */
    private static final class StoreLoad {
        static final Long3SegOps SEG_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new Long3SegOpsUnsafe()
            : new Long3SegOpsMS();
        static final Long3BbOps BB_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new Long3BbOpsUnsafe()
            : new Long3BbOpsApi();
        static final Long3RawOps RAW_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new Long3RawOpsUnsafe()
            : new Long3RawOpsApi();
    }

    /**
     * Store the elements into the given array, starting at the given offset.
     * <p>
     * Valid input: any value; the elements written must lie within {@code dest}.
     *
     * @param dest the destination array
     * @param offset the start offset in the array, in elements
     * @return dest
     */
    public long[] store(long[] dest, int offset) {
        dest[offset] = this.x;
        dest[offset + 1] = this.y;
        dest[offset + 2] = this.z;
        return dest;
    }

    /**
     * Store the elements into the given array.
     * <p>
     * Valid input: any value; the elements written must lie within {@code dest}.
     *
     * @param dest the destination array
     * @return dest
     */
    public long[] store(long[] dest) { return store(dest, 0); }

    /**
     * Load the elements from the given array, starting at the given offset.
     * <p>
     * Valid input: any value; the elements read must lie within {@code src}.
     *
     * @param src the source array
     * @param offset the start offset in the array, in elements
     * @return a new {@code Long3} holding the loaded elements
     */
    public static Long3 load(long[] src, int offset) {
        long _c0 = src[offset];
        long _c1 = src[offset + 1];
        long _c2 = src[offset + 2];
        return new Long3(_c0, _c1, _c2);
    }

    /**
     * Load the elements from the given array.
     * <p>
     * Valid input: any value; the elements read must lie within {@code src}.
     *
     * @param src the source array
     * @return a new {@code Long3} holding the loaded elements
     */
    public static Long3 load(long[] src) { return load(src, 0); }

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
     * Valid input: any value; the elements written must lie within {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     */
    public LongBuffer store(LongBuffer buf) {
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
     * Valid input: any value; the elements written must lie within {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the destination buffer
     * @return buf
     */
    public LongBuffer storeAbsolute(int index, LongBuffer buf) {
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
     * Valid input: any value; the elements written must lie within {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public LongBuffer storeRelative(LongBuffer buf) {
        if (buf.remaining() < 3) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeAbsolute(this, pos, buf);
        buf.position(pos + 3);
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
     * Valid input: any value; the elements read must lie within {@code buf}.
     *
     * @param buf the source buffer
     * @return a new {@code Long3} holding the loaded elements
     */
    public static Long3 load(LongBuffer buf) {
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
     * Valid input: any value; the elements read must lie within {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the source buffer
     * @return a new {@code Long3} holding the loaded elements
     */
    public static Long3 loadAbsolute(int index, LongBuffer buf) {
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
     * Valid input: any value; the elements read must lie within {@code buf}.
     *
     * @param buf the source buffer
     * @return a new {@code Long3} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the buffer than the position
     *        advances over; nothing is loaded and the position is unchanged
     */
    public static Long3 loadRelative(LongBuffer buf) {
        if (buf.remaining() < 3) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        Long3 r = StoreLoad.BB_OPS.loadAbsolute(pos, buf);
        buf.position(pos + 3);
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
     * Valid input: any value; the elements written must lie within {@code buf}.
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
     * Valid input: any value; the elements written must lie within {@code buf}.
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
     * Valid input: any value; the elements written must lie within {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the byte buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public ByteBuffer storeRelative(ByteBuffer buf) {
        if (buf.remaining() < 24) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeAbsolute(this, pos, buf);
        buf.position(pos + 24);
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
     * Valid input: any value; the elements read must lie within {@code buf}.
     *
     * @param buf the source byte buffer
     * @return a new {@code Long3} holding the loaded elements
     */
    public static Long3 load(ByteBuffer buf) {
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
     * Valid input: any value; the elements read must lie within {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the source byte buffer
     * @return a new {@code Long3} holding the loaded elements
     */
    public static Long3 loadAbsolute(int index, ByteBuffer buf) {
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
     * Valid input: any value; the elements read must lie within {@code buf}.
     *
     * @param buf the source byte buffer
     * @return a new {@code Long3} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the byte buffer than the
     *        position advances over; nothing is loaded and the position is unchanged
     */
    public static Long3 loadRelative(ByteBuffer buf) {
        if (buf.remaining() < 24) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        Long3 r = StoreLoad.BB_OPS.loadAbsolute(pos, buf);
        buf.position(pos + 24);
        return r;
    }

    /**
     * Store the elements into the given raw memory address. No bounds or liveness checks are
     * performed.
     * <p>
     * Valid input: any value; the memory at {@code address} must be writable for all the elements.
     *
     * @param address the raw memory address
     * @return this
     */
    public Long3 storeUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeUnsafe(this, address);
    }

    /**
     * Load the elements from the given raw memory address. No bounds or liveness checks are
     * performed.
     * <p>
     * Valid input: any value; the memory at {@code address} must be readable for all the elements.
     *
     * @param address the raw memory address
     * @return a new {@code Long3} holding the loaded elements
     */
    public static Long3 loadUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadUnsafe(address);
    }

    /**
     * Store the elements into the given memory segment.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value; the elements written must lie within {@code dest}.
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
     * Valid input: any value; the elements written must lie within {@code dest}.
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
     * Valid input: any value; the elements read must lie within {@code src}.
     *
     * @param src the source memory segment
     * @return a new {@code Long3} holding the loaded elements
     */
    public static Long3 load(MemorySegment src) { return StoreLoad.SEG_OPS.load(0L, src); }

    /**
     * Load the elements from the given memory segment, starting at the given offset.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value; the elements read must lie within {@code src}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param src the source memory segment
     * @return a new {@code Long3} holding the loaded elements
     */
    public static Long3 load(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.load(offset, src);
    }

    /**
     * Store the elements into the given array, converting each element to {@code int}, starting at
     * the given offset.
     * <p>
     * Valid input: any value; the elements written must lie within {@code dest}.
     *
     * @param dest the destination array
     * @param offset the start offset in the array, in elements
     * @return dest
     */
    public int[] store(int[] dest, int offset) {
        dest[offset] = (int) this.x;
        dest[offset + 1] = (int) this.y;
        dest[offset + 2] = (int) this.z;
        return dest;
    }

    /**
     * Store the elements into the given array, converting each element to {@code int}.
     * <p>
     * Valid input: any value; the elements written must lie within {@code dest}.
     *
     * @param dest the destination array
     * @return dest
     */
    public int[] store(int[] dest) { return store(dest, 0); }

    /**
     * Load the elements from the given array, converting each element from {@code int}, starting at
     * the given offset.
     * <p>
     * Valid input: any value; the elements read must lie within {@code src}.
     *
     * @param src the source array
     * @param offset the start offset in the array, in elements
     * @return a new {@code Long3} holding the loaded elements
     */
    public static Long3 load(int[] src, int offset) {
        long _c0 = src[offset];
        long _c1 = src[offset + 1];
        long _c2 = src[offset + 2];
        return new Long3(_c0, _c1, _c2);
    }

    /**
     * Load the elements from the given array, converting each element from {@code int}.
     * <p>
     * Valid input: any value; the elements read must lie within {@code src}.
     *
     * @param src the source array
     * @return a new {@code Long3} holding the loaded elements
     */
    public static Long3 load(int[] src) { return load(src, 0); }

    /**
     * Store the elements into the given buffer, converting each element to {@code int}, starting at
     * its current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value; the elements written must lie within {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     */
    public IntBuffer store(IntBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given buffer, converting each element to {@code int}, starting at
     * the given absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value; the elements written must lie within {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the destination buffer
     * @return buf
     */
    public IntBuffer storeAbsolute(int index, IntBuffer buf) {
        return StoreLoad.BB_OPS.storeAbsolute(this, index, buf);
    }

    /**
     * Store the elements into the given buffer, converting each element to {@code int}, starting at
     * its current position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value; the elements written must lie within {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public IntBuffer storeRelative(IntBuffer buf) {
        if (buf.remaining() < 3) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeAbsolute(this, pos, buf);
        buf.position(pos + 3);
        return buf;
    }

    /**
     * Load the elements from the given buffer, converting each element from {@code int}, starting
     * at its current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value; the elements read must lie within {@code buf}.
     *
     * @param buf the source buffer
     * @return a new {@code Long3} holding the loaded elements
     */
    public static Long3 load(IntBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(buf.position(), buf);
    }

    /**
     * Load the elements from the given buffer, converting each element from {@code int}, starting
     * at the given absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value; the elements read must lie within {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the source buffer
     * @return a new {@code Long3} holding the loaded elements
     */
    public static Long3 loadAbsolute(int index, IntBuffer buf) {
        return StoreLoad.BB_OPS.loadAbsolute(index, buf);
    }

    /**
     * Load the elements from the given buffer, converting each element from {@code int}, starting
     * at its current position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value; the elements read must lie within {@code buf}.
     *
     * @param buf the source buffer
     * @return a new {@code Long3} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the buffer than the position
     *        advances over; nothing is loaded and the position is unchanged
     */
    public static Long3 loadRelative(IntBuffer buf) {
        if (buf.remaining() < 3) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        Long3 r = StoreLoad.BB_OPS.loadAbsolute(pos, buf);
        buf.position(pos + 3);
        return r;
    }

    /**
     * Store the elements into the given byte buffer, converting each element to {@code int},
     * starting at its current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value; the elements written must lie within {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     */
    public ByteBuffer storeInt(ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeIntAbsolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given byte buffer, converting each element to {@code int},
     * starting at the given absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value; the elements written must lie within {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the destination byte buffer
     * @return buf
     */
    public ByteBuffer storeIntAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeIntAbsolute(this, index, buf);
    }

    /**
     * Store the elements into the given byte buffer, converting each element to {@code int},
     * starting at its current position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value; the elements written must lie within {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the byte buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public ByteBuffer storeIntRelative(ByteBuffer buf) {
        if (buf.remaining() < 12) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeIntAbsolute(this, pos, buf);
        buf.position(pos + 12);
        return buf;
    }

    /**
     * Load the elements from the given byte buffer, converting each element from {@code int},
     * starting at its current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value; the elements read must lie within {@code buf}.
     *
     * @param buf the source byte buffer
     * @return a new {@code Long3} holding the loaded elements
     */
    public static Long3 loadInt(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadIntAbsolute(buf.position(), buf);
    }

    /**
     * Load the elements from the given byte buffer, converting each element from {@code int},
     * starting at the given absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value; the elements read must lie within {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the source byte buffer
     * @return a new {@code Long3} holding the loaded elements
     */
    public static Long3 loadIntAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadIntAbsolute(index, buf);
    }

    /**
     * Load the elements from the given byte buffer, converting each element from {@code int},
     * starting at its current position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value; the elements read must lie within {@code buf}.
     *
     * @param buf the source byte buffer
     * @return a new {@code Long3} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the byte buffer than the
     *        position advances over; nothing is loaded and the position is unchanged
     */
    public static Long3 loadIntRelative(ByteBuffer buf) {
        if (buf.remaining() < 12) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        Long3 r = StoreLoad.BB_OPS.loadIntAbsolute(pos, buf);
        buf.position(pos + 12);
        return r;
    }

    /**
     * Store the elements into the given raw memory address, converting each element to {@code int}.
     * No bounds or liveness checks are performed.
     * <p>
     * Valid input: any value; the memory at {@code address} must be writable for all the elements.
     *
     * @param address the raw memory address
     * @return this
     */
    public Long3 storeIntUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeIntUnsafe(this, address);
    }

    /**
     * Load the elements from the given raw memory address, converting each element from
     * {@code int}. No bounds or liveness checks are performed.
     * <p>
     * Valid input: any value; the memory at {@code address} must be readable for all the elements.
     *
     * @param address the raw memory address
     * @return a new {@code Long3} holding the loaded elements
     */
    public static Long3 loadIntUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadIntUnsafe(address);
    }

    /**
     * Store the elements into the given memory segment, converting each element to {@code int}.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value; the elements written must lie within {@code dest}.
     *
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment storeInt(MemorySegment dest) { return StoreLoad.SEG_OPS.storeInt(this, 0L, dest); }

    /**
     * Store the elements into the given memory segment, converting each element to {@code int},
     * starting at the given offset.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value; the elements written must lie within {@code dest}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment storeInt(long offset, MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeInt(this, offset, dest);
    }

    /**
     * Load the elements from the given memory segment, converting each element from {@code int}.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value; the elements read must lie within {@code src}.
     *
     * @param src the source memory segment
     * @return a new {@code Long3} holding the loaded elements
     */
    public static Long3 loadInt(MemorySegment src) { return StoreLoad.SEG_OPS.loadInt(0L, src); }

    /**
     * Load the elements from the given memory segment, converting each element from {@code int},
     * starting at the given offset.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value; the elements read must lie within {@code src}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param src the source memory segment
     * @return a new {@code Long3} holding the loaded elements
     */
    public static Long3 loadInt(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.loadInt(offset, src);
    }

    private abstract static class Long3SegOps {
        public abstract MemorySegment store(Long3 self, long offset, MemorySegment dest);
        public abstract Long3 load(long offset, MemorySegment src);
        public abstract MemorySegment storeInt(Long3 self, long offset, MemorySegment dest);
        public abstract Long3 loadInt(long offset, MemorySegment src);
    }

    private static final class Long3SegOpsMS extends Long3SegOps {
        public MemorySegment store(Long3 self, long offset, MemorySegment dest) {
            dest.set(ValueLayout.JAVA_LONG_UNALIGNED, offset, self.x);
            dest.set(ValueLayout.JAVA_LONG_UNALIGNED, offset + 8L, self.y);
            dest.set(ValueLayout.JAVA_LONG_UNALIGNED, offset + 16L, self.z);
            return dest;
        }

        public Long3 load(long offset, MemorySegment src) {
            long _c0 = src.get(ValueLayout.JAVA_LONG_UNALIGNED, offset);
            long _c1 = src.get(ValueLayout.JAVA_LONG_UNALIGNED, offset + 8L);
            long _c2 = src.get(ValueLayout.JAVA_LONG_UNALIGNED, offset + 16L);
            return new Long3(_c0, _c1, _c2);
        }

        public MemorySegment storeInt(Long3 self, long offset, MemorySegment dest) {
            dest.set(ValueLayout.JAVA_INT_UNALIGNED, offset, (int) self.x);
            dest.set(ValueLayout.JAVA_INT_UNALIGNED, offset + 4L, (int) self.y);
            dest.set(ValueLayout.JAVA_INT_UNALIGNED, offset + 8L, (int) self.z);
            return dest;
        }

        public Long3 loadInt(long offset, MemorySegment src) {
            long _c0 = src.get(ValueLayout.JAVA_INT_UNALIGNED, offset);
            long _c1 = src.get(ValueLayout.JAVA_INT_UNALIGNED, offset + 4L);
            long _c2 = src.get(ValueLayout.JAVA_INT_UNALIGNED, offset + 8L);
            return new Long3(_c0, _c1, _c2);
        }
    }

    private static final class Long3SegOpsUnsafe extends Long3SegOps {
        private static final Long3SegOpsMS MS = new Long3SegOpsMS();

        public MemorySegment store(Long3 self, long offset, MemorySegment dest) {
            if (dest.isReadOnly()) return MS.store(self, offset, dest);
            if (!dest.isNative()) return storeOnHeap(self, offset, dest);
            long address = dest.address() + offset;
            U.putLong(address, self.x);
            U.putLong(address + 8L, self.y);
            U.putLong(address + 16L, self.z);
            return dest;
        }

        private static MemorySegment storeOnHeap(Long3 self, long offset, MemorySegment dest) {
            byte[] bytes = HeapSegments.bytes(dest);
            if (bytes == null) return MS.store(self, offset, dest);
            long address = HeapSegments.offset(dest) + offset;
            U.putLong(bytes, address, self.x);
            U.putLong(bytes, address + 8L, self.y);
            U.putLong(bytes, address + 16L, self.z);
            return dest;
        }

        public Long3 load(long offset, MemorySegment src) {
            if (!src.isNative()) return loadOnHeap(offset, src);
            long address = src.address() + offset;
            long _c0 = U.getLong(address);
            long _c1 = U.getLong(address + 8L);
            long _c2 = U.getLong(address + 16L);
            return new Long3(_c0, _c1, _c2);
        }

        private static Long3 loadOnHeap(long offset, MemorySegment src) {
            byte[] bytes = HeapSegments.bytes(src);
            if (bytes == null) return MS.load(offset, src);
            long address = HeapSegments.offset(src) + offset;
            long _c0 = U.getLong(bytes, address);
            long _c1 = U.getLong(bytes, address + 8L);
            long _c2 = U.getLong(bytes, address + 16L);
            return new Long3(_c0, _c1, _c2);
        }

        public MemorySegment storeInt(Long3 self, long offset, MemorySegment dest) {
            if (dest.isReadOnly()) return MS.storeInt(self, offset, dest);
            if (!dest.isNative()) return storeIntOnHeap(self, offset, dest);
            long address = dest.address() + offset;
            U.putInt(address, (int) self.x);
            U.putInt(address + 4L, (int) self.y);
            U.putInt(address + 8L, (int) self.z);
            return dest;
        }

        private static MemorySegment storeIntOnHeap(Long3 self, long offset, MemorySegment dest) {
            byte[] bytes = HeapSegments.bytes(dest);
            if (bytes == null) return MS.storeInt(self, offset, dest);
            long address = HeapSegments.offset(dest) + offset;
            U.putInt(bytes, address, (int) self.x);
            U.putInt(bytes, address + 4L, (int) self.y);
            U.putInt(bytes, address + 8L, (int) self.z);
            return dest;
        }

        public Long3 loadInt(long offset, MemorySegment src) {
            if (!src.isNative()) return loadIntOnHeap(offset, src);
            long address = src.address() + offset;
            long _c0 = U.getInt(address);
            long _c1 = U.getInt(address + 4L);
            long _c2 = U.getInt(address + 8L);
            return new Long3(_c0, _c1, _c2);
        }

        private static Long3 loadIntOnHeap(long offset, MemorySegment src) {
            byte[] bytes = HeapSegments.bytes(src);
            if (bytes == null) return MS.loadInt(offset, src);
            long address = HeapSegments.offset(src) + offset;
            long _c0 = U.getInt(bytes, address);
            long _c1 = U.getInt(bytes, address + 4L);
            long _c2 = U.getInt(bytes, address + 8L);
            return new Long3(_c0, _c1, _c2);
        }
    }

    private abstract static class Long3BbOps {
        public abstract LongBuffer storeAbsolute(Long3 self, int index, LongBuffer buf);
        public abstract Long3 loadAbsolute(int index, LongBuffer buf);
        public abstract ByteBuffer storeAbsolute(Long3 self, int index, ByteBuffer buf);
        public abstract Long3 loadAbsolute(int index, ByteBuffer buf);
        public abstract IntBuffer storeAbsolute(Long3 self, int index, IntBuffer buf);
        public abstract Long3 loadAbsolute(int index, IntBuffer buf);
        public abstract ByteBuffer storeIntAbsolute(Long3 self, int index, ByteBuffer buf);
        public abstract Long3 loadIntAbsolute(int index, ByteBuffer buf);
    }

    private static final class Long3BbOpsApi extends Long3BbOps {
        public LongBuffer storeAbsolute(Long3 self, int index, LongBuffer buf) {
            buf.put(index, self.x);
            buf.put(index + 1, self.y);
            buf.put(index + 2, self.z);
            return buf;
        }

        public Long3 loadAbsolute(int index, LongBuffer buf) {
            long _c0 = buf.get(index);
            long _c1 = buf.get(index + 1);
            long _c2 = buf.get(index + 2);
            return new Long3(_c0, _c1, _c2);
        }

        public ByteBuffer storeAbsolute(Long3 self, int index, ByteBuffer buf) {
            buf.putLong(index, self.x);
            buf.putLong(index + 8, self.y);
            buf.putLong(index + 16, self.z);
            return buf;
        }

        public Long3 loadAbsolute(int index, ByteBuffer buf) {
            long _c0 = buf.getLong(index);
            long _c1 = buf.getLong(index + 8);
            long _c2 = buf.getLong(index + 16);
            return new Long3(_c0, _c1, _c2);
        }

        public IntBuffer storeAbsolute(Long3 self, int index, IntBuffer buf) {
            buf.put(index, (int) self.x);
            buf.put(index + 1, (int) self.y);
            buf.put(index + 2, (int) self.z);
            return buf;
        }

        public Long3 loadAbsolute(int index, IntBuffer buf) {
            long _c0 = buf.get(index);
            long _c1 = buf.get(index + 1);
            long _c2 = buf.get(index + 2);
            return new Long3(_c0, _c1, _c2);
        }

        public ByteBuffer storeIntAbsolute(Long3 self, int index, ByteBuffer buf) {
            buf.putInt(index, (int) self.x);
            buf.putInt(index + 4, (int) self.y);
            buf.putInt(index + 8, (int) self.z);
            return buf;
        }

        public Long3 loadIntAbsolute(int index, ByteBuffer buf) {
            long _c0 = buf.getInt(index);
            long _c1 = buf.getInt(index + 4);
            long _c2 = buf.getInt(index + 8);
            return new Long3(_c0, _c1, _c2);
        }
    }

    private static final class Long3BbOpsUnsafe extends Long3BbOps {
        private static final Long3BbOpsApi API = new Long3BbOpsApi();

        public LongBuffer storeAbsolute(Long3 self, int index, LongBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return API.storeAbsolute(self, index, buf);
            long address = U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 8L;
            U.putLong(address, self.x);
            U.putLong(address + 8L, self.y);
            U.putLong(address + 16L, self.z);
            return buf;
        }

        public Long3 loadAbsolute(int index, LongBuffer buf) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return API.loadAbsolute(index, buf);
            long address = U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 8L;
            long _c0 = U.getLong(address);
            long _c1 = U.getLong(address + 8L);
            long _c2 = U.getLong(address + 16L);
            return new Long3(_c0, _c1, _c2);
        }

        public ByteBuffer storeAbsolute(Long3 self, int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return storeAbsoluteElse(self, index, buf);
            long address = U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            U.putLong(address, self.x);
            U.putLong(address + 8L, self.y);
            U.putLong(address + 16L, self.z);
            return buf;
        }

        private static ByteBuffer storeAbsoluteElse(Long3 self, int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.storeAbsolute(self, index, buf);
            long address = U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            U.putLong(bytes, address, self.x);
            U.putLong(bytes, address + 8L, self.y);
            U.putLong(bytes, address + 16L, self.z);
            return buf;
        }

        public Long3 loadAbsolute(int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return loadAbsoluteElse(index, buf);
            long address = U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            long _c0 = U.getLong(address);
            long _c1 = U.getLong(address + 8L);
            long _c2 = U.getLong(address + 16L);
            return new Long3(_c0, _c1, _c2);
        }

        private static Long3 loadAbsoluteElse(int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.loadAbsolute(index, buf);
            long address = U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            long _c0 = U.getLong(bytes, address);
            long _c1 = U.getLong(bytes, address + 8L);
            long _c2 = U.getLong(bytes, address + 16L);
            return new Long3(_c0, _c1, _c2);
        }

        public IntBuffer storeAbsolute(Long3 self, int index, IntBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return API.storeAbsolute(self, index, buf);
            long address = U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 4L;
            U.putInt(address, (int) self.x);
            U.putInt(address + 4L, (int) self.y);
            U.putInt(address + 8L, (int) self.z);
            return buf;
        }

        public Long3 loadAbsolute(int index, IntBuffer buf) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return API.loadAbsolute(index, buf);
            long address = U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 4L;
            long _c0 = U.getInt(address);
            long _c1 = U.getInt(address + 4L);
            long _c2 = U.getInt(address + 8L);
            return new Long3(_c0, _c1, _c2);
        }

        public ByteBuffer storeIntAbsolute(Long3 self, int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return storeIntAbsoluteElse(self, index, buf);
            long address = U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            U.putInt(address, (int) self.x);
            U.putInt(address + 4L, (int) self.y);
            U.putInt(address + 8L, (int) self.z);
            return buf;
        }

        private static ByteBuffer storeIntAbsoluteElse(Long3 self, int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.storeIntAbsolute(self, index, buf);
            long address = U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            U.putInt(bytes, address, (int) self.x);
            U.putInt(bytes, address + 4L, (int) self.y);
            U.putInt(bytes, address + 8L, (int) self.z);
            return buf;
        }

        public Long3 loadIntAbsolute(int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return loadIntAbsoluteElse(index, buf);
            long address = U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            long _c0 = U.getInt(address);
            long _c1 = U.getInt(address + 4L);
            long _c2 = U.getInt(address + 8L);
            return new Long3(_c0, _c1, _c2);
        }

        private static Long3 loadIntAbsoluteElse(int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.loadIntAbsolute(index, buf);
            long address = U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            long _c0 = U.getInt(bytes, address);
            long _c1 = U.getInt(bytes, address + 4L);
            long _c2 = U.getInt(bytes, address + 8L);
            return new Long3(_c0, _c1, _c2);
        }
    }

    private abstract static class Long3RawOps {
        public abstract Long3 storeUnsafe(Long3 self, long address);
        public abstract Long3 loadUnsafe(long address);
        public abstract Long3 storeIntUnsafe(Long3 self, long address);
        public abstract Long3 loadIntUnsafe(long address);
    }

    private static final class Long3RawOpsApi extends Long3RawOps {
        public Long3 storeUnsafe(Long3 self, long address) {
            self.store(0L, virtualMemory().asSlice(address, 24L));
            return self;
        }

        public Long3 loadUnsafe(long address) {
            return Long3.load(0L, virtualMemory().asSlice(address, 24L));
        }

        public Long3 storeIntUnsafe(Long3 self, long address) {
            self.storeInt(0L, virtualMemory().asSlice(address, 12L));
            return self;
        }

        public Long3 loadIntUnsafe(long address) {
            return Long3.loadInt(0L, virtualMemory().asSlice(address, 12L));
        }
    }

    private static final class Long3RawOpsUnsafe extends Long3RawOps {
        public Long3 storeUnsafe(Long3 self, long address) {
            U.putLong(address, self.x);
            U.putLong(address + 8L, self.y);
            U.putLong(address + 16L, self.z);
            return self;
        }

        public Long3 storeHeap(Long3 self, byte[] bytes, long address) {
            U.putLong(bytes, address, self.x);
            U.putLong(bytes, address + 8L, self.y);
            U.putLong(bytes, address + 16L, self.z);
            return self;
        }

        public Long3 loadUnsafe(long address) {
            long _c0 = U.getLong(address);
            long _c1 = U.getLong(address + 8L);
            long _c2 = U.getLong(address + 16L);
            return new Long3(_c0, _c1, _c2);
        }

        public Long3 loadHeap(byte[] bytes, long address) {
            long _c0 = U.getLong(bytes, address);
            long _c1 = U.getLong(bytes, address + 8L);
            long _c2 = U.getLong(bytes, address + 16L);
            return new Long3(_c0, _c1, _c2);
        }

        public Long3 storeIntUnsafe(Long3 self, long address) {
            U.putInt(address, (int) self.x);
            U.putInt(address + 4L, (int) self.y);
            U.putInt(address + 8L, (int) self.z);
            return self;
        }

        public Long3 storeIntHeap(Long3 self, byte[] bytes, long address) {
            U.putInt(bytes, address, (int) self.x);
            U.putInt(bytes, address + 4L, (int) self.y);
            U.putInt(bytes, address + 8L, (int) self.z);
            return self;
        }

        public Long3 loadIntUnsafe(long address) {
            long _c0 = U.getInt(address);
            long _c1 = U.getInt(address + 4L);
            long _c2 = U.getInt(address + 8L);
            return new Long3(_c0, _c1, _c2);
        }

        public Long3 loadIntHeap(byte[] bytes, long address) {
            long _c0 = U.getInt(bytes, address);
            long _c1 = U.getInt(bytes, address + 4L);
            long _c2 = U.getInt(bytes, address + 8L);
            return new Long3(_c0, _c1, _c2);
        }
    }
}
