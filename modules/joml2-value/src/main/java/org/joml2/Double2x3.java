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
 * Immutable 2x3 matrix of double-precision {@code double} components, declared as a value record.
 * <p>
 * All operations leave the receiver unchanged and return their result as a value. An operation
 * whose result equals one of its operands may return that operand instead of allocating a new
 * instance; as a value class, instances have no identity and may be flattened by the JVM.
 * <p>
 * Structural property bits: the matrix caches whether it is known to be the identity, a pure
 * translation, orthogonal (a proper rotation, with any translation) or affine, and the operations
 * dispatch to cheaper arms on those bits. The {@code make*} factories set the bits from what they
 * construct and the computing operations derive them from their operands' bits; the element
 * constructors and the {@code load*} factories recompute them with {@code determineProperties()},
 * which compares elements exactly against {@code 0} and {@code 1} and infers identity, translation
 * and affine only. A rotation loaded from a buffer or set from scalars is therefore merely affine -
 * never orthogonal - until it is rebuilt through a {@code make*} factory.
 * <p>
 * {@code equals} compares the components element-wise and bitwise, as by
 * {@code Double.doubleToLongBits}: {@code 0.0} and {@code -0.0} are not equal, and NaN is equal to
 * NaN; the cached structural property bits are ignored, so two matrix objects holding the same
 * elements are equal whatever either one has determined about itself. {@code hashCode} is
 * consistent with it (derived from the same bit patterns).
 * <p>
 * {@code equalsEpsilon} compares per component with a tolerance: an infinite component never
 * compares equal to an equal infinity (the difference {@code Inf - Inf} is NaN), and to a finite
 * one only under an infinite {@code epsilon}; a NaN component never compares equal to anything.
 *
 * @param m00 the element in row 0, column 0
 * @param m01 the element in row 0, column 1
 * @param m02 the element in row 0, column 2
 * @param m10 the element in row 1, column 0
 * @param m11 the element in row 1, column 1
 * @param m12 the element in row 1, column 2
 * @param properties the cached structural property bits
 */
@jdk.internal.vm.annotation.LooselyConsistentValue
public value record Double2x3(double m00, double m01, double m02, double m10, double m11, double m12, int properties) {
    /** The number of bytes one instance occupies in the natural {@code store}/{@code load} layout. */
    public static final int BYTES = 48;

    /** The number of rows - the tight stride of the column-major ({@code storeCM}/{@code loadCM}) strided overloads. */
    public static final int ROWS = 2;

    /** The number of columns - the tight stride of the row-major ({@code storeRM}/{@code loadRM}) strided overloads. */
    public static final int COLUMNS = 3;

    /** The zero matrix (all components 0). */
    public static final Double2x3 ZERO = new Double2x3(0, 0, 0, 0, 0, 0);

    /** The identity matrix. */
    public static final Double2x3 IDENTITY = new Double2x3();

    /**
     * Canonical constructor, taking the cached property bits as given.
     * <p>
     * The bits are trusted as-is and never validated: they are {@code 0} or one of the
     * {@code Joml.BIT_*} masks (each includes the bits of the weaker ones; a {@code Joml.UNIQUE_*}
     * bit on its own is none of them), and wrong bits produce wrong results from every dispatched
     * operation. Prefer the {@code make*} factories, or the element constructor, which computes the
     * bits itself.
     * <p>
     * Valid input: any value, NaN and the infinities included.
     *
     * @param m00 the element in row 0, column 0
     * @param m01 the element in row 0, column 1
     * @param m02 the element in row 0, column 2
     * @param m10 the element in row 1, column 0
     * @param m11 the element in row 1, column 1
     * @param m12 the element in row 1, column 2
     * @param properties the cached property bits, taken as given: {@code 0} or one of the
     *        {@code Joml.BIT_*} masks
     */
    public Double2x3(double m00, double m01, double m02, double m10, double m11, double m12, int properties) {
        this.m00 = m00;
        this.m01 = m01;
        this.m02 = m02;
        this.m10 = m10;
        this.m11 = m11;
        this.m12 = m12;
        this.properties = properties;
    }

    /**
     * Create a new instance initialized to the identity.
     * <p>
     * Valid input: the method reads no input.
     */
    public Double2x3() {
        this(1, 0, 0, 0, 1, 0, Joml.BIT_IDENTITY);
    }

    /**
     * Create a matrix from the given elements, computing the cached property bits.
     * <p>
     * Valid input: any value, NaN and the infinities included.
     *
     * @param m00 the element in row 0, column 0
     * @param m01 the element in row 0, column 1
     * @param m02 the element in row 0, column 2
     * @param m10 the element in row 1, column 0
     * @param m11 the element in row 1, column 1
     * @param m12 the element in row 1, column 2
     */
    public Double2x3(double m00, double m01, double m02, double m10, double m11, double m12) {
        this(m00, m01, m02, m10, m11, m12, props(m00, m01, m02, m10, m11, m12));
    }

    /**
     * Create a matrix from the given column vectors.
     * <p>
     * Valid input: any value, NaN and the infinities included.
     *
     * @param c0 the first column
     * @param c1 the second column
     * @param c2 the third column
     */
    public Double2x3(Double2 c0, Double2 c1, Double2 c2) {
        this(c0.x(), c1.x(), c2.x(), c0.y(), c1.y(), c2.y());
    }

    /**
     * Create a matrix from the given column vectors and precomputed property bits (no
     * recomputation).
     * <p>
     * The bits are trusted as-is and never validated: they are {@code 0} or one of the
     * {@code Joml.BIT_*} masks (each includes the bits of the weaker ones; a {@code Joml.UNIQUE_*}
     * bit on its own is none of them), and wrong bits produce wrong results from every dispatched
     * operation. Prefer the {@code make*} factories, or the element constructor, which computes the
     * bits itself.
     * <p>
     * Valid input: any value, NaN and the infinities included.
     *
     * @param c0 the first column
     * @param c1 the second column
     * @param c2 the third column
     * @param properties the cached property bits, taken as given: {@code 0} or one of the
     *        {@code Joml.BIT_*} masks
     */
    public Double2x3(Double2 c0, Double2 c1, Double2 c2, int properties) {
        this(c0.x(), c1.x(), c2.x(), c0.y(), c1.y(), c2.y(), properties);
    }

    /**
     * Create a matrix by identity-extending {@code src} with a zero translation column.
     * <p>
     * Valid input: any value, NaN and the infinities included.
     *
     * @param src the matrix to convert
     */
    public Double2x3(Double2x2 src) {
        this(src.m00(), src.m01(), 0, src.m10(), src.m11(), 0);
    }

    /**
     * Create a matrix by truncating {@code src} to the overlapping cells.
     * <p>
     * Valid input: any value, NaN and the infinities included.
     *
     * @param src the matrix to convert
     */
    public Double2x3(Double3x3 src) {
        this(src.m00(), src.m01(), src.m02(), src.m10(), src.m11(), src.m12());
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
    public static Double2x3[] newArray(int length) {
        return (Double2x3[]) org.joml2.internal.value.FlatArrays.newArray(Double2x3.class, length, ZERO);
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
    public static Double2x3[] newArray(int length, Double2x3 init) {
        return (Double2x3[]) org.joml2.internal.value.FlatArrays.newArray(Double2x3.class, length, init);
    }

    /** {@return the element in row 0, column 0} <p>Valid input: any value, NaN and the infinities included. */
    public double m00() { return m00; }

    /** {@return the element in row 0, column 1} <p>Valid input: any value, NaN and the infinities included. */
    public double m01() { return m01; }

    /** {@return the element in row 0, column 2} <p>Valid input: any value, NaN and the infinities included. */
    public double m02() { return m02; }

    /** {@return the element in row 1, column 0} <p>Valid input: any value, NaN and the infinities included. */
    public double m10() { return m10; }

    /** {@return the element in row 1, column 1} <p>Valid input: any value, NaN and the infinities included. */
    public double m11() { return m11; }

    /** {@return the element in row 1, column 2} <p>Valid input: any value, NaN and the infinities included. */
    public double m12() { return m12; }

    /** {@return the cached structural property bits} <p>Valid input: any value, NaN and the infinities included. */
    public int properties() { return properties; }

    private static int props(double m00, double m01, double m02, double m10, double m11, double m12) {
        if (m00 != 1 || m01 != 0 || m10 != 0 || m11 != 1) return Joml.BIT_AFFINE;
        if (m02 != 0 || m12 != 0) return Joml.BIT_TRANSLATION;
        return Joml.BIT_IDENTITY;
    }

    /**
     * Numerically determine the structural properties of this matrix (identity, translation,
     * affinity) and return them as property bits.
     * <p>
     * The comparison is exact: an element counts as {@code 0} or {@code 1} only when it is exactly
     * that value (as by {@code ==}), with no tolerance. A {@code double} element {@code 1 + 1e-8}
     * is therefore not an identity element, while the {@code float} literal {@code 1 + 1e-8f}
     * already rounds to {@code 1.0f} and is.
     * <p>
     * Only identity, translation and affine are inferred (the identity and a pure translation carry
     * the orthogonal bit they imply); a general rotation block is never recognised as orthogonal. A
     * rotation loaded from a buffer or set from scalars therefore takes the affine dispatch arms
     * until it is rebuilt through a {@code make*} factory, which sets the bits from what it
     * constructs.
     * <p>
     * This is a pure query: it does not update this matrix's cached property bits.
     * <p>
     * Valid input: any value, NaN and the infinities included.
     *
     * @return the determined property bits
     */
    public int determineProperties() {
        if (this.m00 != 1 || this.m01 != 0 || this.m10 != 0 || this.m11 != 1) return Joml.BIT_AFFINE;
        if (this.m02 != 0 || this.m12 != 0) return Joml.BIT_TRANSLATION;
        return Joml.BIT_IDENTITY;
    }

    /** {@return whether this matrix is known to be the identity} O(1) read of the cached property bits; conservative. <p>Valid input: any value, NaN and the infinities included. */
    public boolean isIdentity() { return this.properties >= Joml.BIT_IDENTITY; }

    /** {@return whether this matrix is known to be a pure translation} O(1) read of the cached property bits; conservative. <p>Valid input: any value, NaN and the infinities included. */
    public boolean isTranslation() { return this.properties >= Joml.BIT_TRANSLATION; }

    /** {@return whether this matrix is known to be orthogonal, i.e. its upper-left block is orthonormal with positive determinant (a proper rotation; a reflection is affine, not orthogonal)} O(1) read of the cached property bits; conservative. <p>Valid input: any value, NaN and the infinities included. */
    public boolean isOrthogonal() { return this.properties >= Joml.BIT_ORTHOGONAL; }

    /** {@return whether this matrix is affine} Always {@code true} for this shape. <p>Valid input: any value, NaN and the infinities included. */
    public boolean isAffine() { return true; }

    /**
     * Private body of {@code getColumn}, specialized by runtime matrix properties; reached only
     * through the public {@code getColumn} dispatcher.
     */
    private Double2 getColumn_identity(int col) {
        return switch (col) {
            case 0 -> new Double2(1.0, 0.0);
            case 1 -> new Double2(0.0, 1.0);
            case 2 -> Double2.ZERO;
            default -> throw new IndexOutOfBoundsException("Index out of range: " + col);
        };
    }

    /**
     * Private body of {@code getColumn}, specialized by runtime matrix properties; reached only
     * through the public {@code getColumn} dispatcher.
     */
    private Double2 getColumn_translation(int col) {
        return switch (col) {
            case 0 -> new Double2(1.0, 0.0);
            case 1 -> new Double2(0.0, 1.0);
            case 2 -> new Double2(this.m02, this.m12);
            default -> throw new IndexOutOfBoundsException("Index out of range: " + col);
        };
    }

    /**
     * Private body of {@code getColumn}, specialized by runtime matrix properties; reached only
     * through the public {@code getColumn} dispatcher.
     */
    private Double2 getColumn_general(int col) {
        return switch (col) {
            case 0 -> new Double2(this.m00, this.m10);
            case 1 -> new Double2(this.m01, this.m11);
            case 2 -> new Double2(this.m02, this.m12);
            default -> throw new IndexOutOfBoundsException("Index out of range: " + col);
        };
    }

    /**
     * Get the column at the given index of this matrix, returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param col the column index
     * @return the resulting vector
     * @throws IndexOutOfBoundsException if {@code col} is not in {@code [0, COLUMNS)}
     */
    public Double2 getColumn(int col) {
        int p = this.properties;
        if (p < Joml.BIT_TRANSLATION) return getColumn_general(col);
        if (p >= Joml.BIT_IDENTITY) return getColumn_identity(col);
        return getColumn_translation(col);
    }

    /**
     * Compute the rotation angle in radians ({@code atan2(m10, m00)}) of this matrix; it is still
     * recovered under a uniform scale, or a scale applied before the rotation ({@code M = R * S})
     * whose x factor is positive.
     * <p>
     * Valid input: this matrix must be a rotation matrix, possibly scaled uniformly.
     *
     * @return the rotation angle in radians ({@code atan2(m10, m00)}) of this matrix; it is still
     *        recovered under a uniform scale, or a scale applied before the rotation
     *        ({@code M = R * S}) whose x factor is positive
     */
    public double getRotationAngle() {
        return Math.atan2(this.m10, this.m00);
    }

    /**
     * Private body of {@code getRow}, specialized by runtime matrix properties; reached only
     * through the public {@code getRow} dispatcher.
     */
    private Double3 getRow_identity(int row) {
        return switch (row) {
            case 0 -> new Double3(1.0, 0.0, 0.0);
            case 1 -> new Double3(0.0, 1.0, 0.0);
            default -> throw new IndexOutOfBoundsException("Index out of range: " + row);
        };
    }

    /**
     * Private body of {@code getRow}, specialized by runtime matrix properties; reached only
     * through the public {@code getRow} dispatcher.
     */
    private Double3 getRow_translation(int row) {
        return switch (row) {
            case 0 -> new Double3(1.0, 0.0, this.m02);
            case 1 -> new Double3(0.0, 1.0, this.m12);
            default -> throw new IndexOutOfBoundsException("Index out of range: " + row);
        };
    }

    /**
     * Private body of {@code getRow}, specialized by runtime matrix properties; reached only
     * through the public {@code getRow} dispatcher.
     */
    private Double3 getRow_general(int row) {
        return switch (row) {
            case 0 -> new Double3(this.m00, this.m01, this.m02);
            case 1 -> new Double3(this.m10, this.m11, this.m12);
            default -> throw new IndexOutOfBoundsException("Index out of range: " + row);
        };
    }

    /**
     * Get the row at the given index of this matrix, returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param row the row index
     * @return the resulting vector
     * @throws IndexOutOfBoundsException if {@code row} is not in {@code [0, ROWS)}
     */
    public Double3 getRow(int row) {
        int p = this.properties;
        if (p < Joml.BIT_TRANSLATION) return getRow_general(row);
        if (p >= Joml.BIT_IDENTITY) return getRow_identity(row);
        return getRow_translation(row);
    }

    /**
     * Get the translation of this matrix, returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return the resulting vector
     */
    public Double2 getTranslation() {
        if (this.properties >= Joml.BIT_IDENTITY) return Double2.ZERO;
        return new Double2(this.m02, this.m12);
    }

    /**
     * Compute the determinant of the linear part (the upper-left square block) of this matrix.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return the determinant of the linear part (the upper-left square block) of this matrix
     */
    public double determinant() {
        if (org.joml2.internal.FmaSwitch.ON) {
            double _t1 = -(this.m01 * this.m10);
            return java.lang.Math.fma(this.m00, this.m11, _t1) - java.lang.Math.fma(this.m01, this.m10, _t1);
        } else {
            double _t1 = -(this.m01 * this.m10);
            return this.m00 * this.m11 + _t1 - (this.m01 * this.m10 + _t1);
        }
    }

    /**
     * Compute the Frobenius norm of this matrix.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return the Frobenius norm of this matrix
     */
    public double frobeniusNorm() {
        if (org.joml2.internal.FmaSwitch.ON) {
            return java.lang.Math.sqrt(java.lang.Math.fma(this.m12, this.m12, java.lang.Math.fma(this.m11, this.m11, java.lang.Math.fma(this.m10, this.m10, java.lang.Math.fma(this.m02, this.m02, java.lang.Math.fma(this.m00, this.m00, this.m01 * this.m01))))));
        } else {
            return java.lang.Math.sqrt(this.m12 * this.m12 + (this.m11 * this.m11 + (this.m10 * this.m10 + (this.m02 * this.m02 + (this.m00 * this.m00 + this.m01 * this.m01)))));
        }
    }

    /**
     * Private body of {@code invert}, specialized by runtime matrix properties; reached only
     * through the public {@code invert} dispatcher.
     */
    private Double2x3 invert_orthogonal_fma() {
        double _t2 = -this.m10 * this.m12;
        double _t3 = -this.m11 * this.m12;
        return new Double2x3(this.m11, this.m10, java.lang.Math.fma(this.m02, -this.m11, _t2) - java.lang.Math.fma(this.m10, this.m12, _t2), -this.m10, this.m11, java.lang.Math.fma(this.m02, this.m10, _t3) - java.lang.Math.fma(this.m11, this.m12, _t3), Joml.BIT_ORTHOGONAL);
    }

    /**
     * Private body of {@code invert}, specialized by runtime matrix properties; reached only
     * through the public {@code invert} dispatcher.
     */
    private Double2x3 invert_general_fma() {
        double _t3 = -(this.m01 * this.m10);
        double _t4 = -(this.m01 * this.m12);
        double _t5 = -(this.m02 * this.m10);
        double _t9 = java.lang.Math.fma(this.m00, this.m11, _t3) - java.lang.Math.fma(this.m01, this.m10, _t3);
        if (!(java.lang.Math.abs(_t9) > 2.2250738585072014E-308 && java.lang.Math.abs(_t9) < 4.49423283715579E307)) {
            int p = this.properties;
            if (p < Joml.BIT_ORTHOGONAL) return invert_degenerate_general_fma();
            if (p >= Joml.BIT_IDENTITY) return new Double2x3(1.0, 0.0, 0.0, 0.0, 1.0, 0.0, Joml.BIT_IDENTITY);
            if (p >= Joml.BIT_TRANSLATION) return new Double2x3(1.0, 0.0, -this.m02, 0.0, 1.0, -this.m12, Joml.BIT_TRANSLATION);
            return invert_degenerate_orthogonal_fma();
        }
        double _t9_inv = 1.0 / _t9;
        return new Double2x3(this.m11 * _t9_inv, -(this.m01 * _t9_inv), (java.lang.Math.fma(this.m01, this.m12, _t4) - java.lang.Math.fma(this.m02, this.m11, _t4)) * _t9_inv, -(this.m10 * _t9_inv), this.m00 * _t9_inv, (java.lang.Math.fma(this.m02, this.m10, _t5) - java.lang.Math.fma(this.m00, this.m12, _t5)) * _t9_inv, Joml.BIT_AFFINE);
    }

    /**
     * Private body of {@code invert}, specialized by runtime matrix properties; reached only
     * through the public {@code invert} dispatcher.
     */
    private Double2x3 invert_general_mulAdd() {
        double _t3 = -(this.m01 * this.m10);
        double _t4 = -(this.m01 * this.m12);
        double _t5 = -(this.m02 * this.m10);
        double _t9 = this.m00 * this.m11 + _t3 - (this.m01 * this.m10 + _t3);
        if (!(java.lang.Math.abs(_t9) > 2.2250738585072014E-308 && java.lang.Math.abs(_t9) < 4.49423283715579E307)) return invert_degenerate_mulAdd();
        double _t9_inv = 1.0 / _t9;
        return new Double2x3(this.m11 * _t9_inv, -(this.m01 * _t9_inv), (this.m01 * this.m12 + _t4 - (this.m02 * this.m11 + _t4)) * _t9_inv, -(this.m10 * _t9_inv), this.m00 * _t9_inv, (this.m02 * this.m10 + _t5 - (this.m00 * this.m12 + _t5)) * _t9_inv, Joml.BIT_AFFINE);
    }

    /**
     * Invert this affine matrix, i.e. compute the inverse of the implied square homogeneous matrix,
     * returning the result as a value.
     * <p>
     * Valid input: this matrix must be invertible.
     *
     * @return the resulting matrix
     */
    public Double2x3 invert() {
        if (org.joml2.internal.FmaSwitch.ON) {
            int p = this.properties;
            if (p < Joml.BIT_ORTHOGONAL) return invert_general_fma();
            if (p >= Joml.BIT_IDENTITY) return new Double2x3(1.0, 0.0, 0.0, 0.0, 1.0, 0.0, Joml.BIT_IDENTITY);
            if (p >= Joml.BIT_TRANSLATION) return new Double2x3(1.0, 0.0, -this.m02, 0.0, 1.0, -this.m12, Joml.BIT_TRANSLATION);
            return invert_orthogonal_fma();
        } else {
            int p = this.properties;
            if (p < Joml.BIT_ORTHOGONAL) return invert_general_mulAdd();
            if (p >= Joml.BIT_IDENTITY) return new Double2x3(1.0, 0.0, 0.0, 0.0, 1.0, 0.0, Joml.BIT_IDENTITY);
            if (p >= Joml.BIT_TRANSLATION) return new Double2x3(1.0, 0.0, -this.m02, 0.0, 1.0, -this.m12, Joml.BIT_TRANSLATION);
            double _t2 = -this.m10 * this.m12;
            double _t3 = -this.m11 * this.m12;
            return new Double2x3(this.m11, this.m10, _t2 - this.m02 * this.m11 - (this.m10 * this.m12 + _t2), -this.m10, this.m11, this.m02 * this.m10 + _t3 - (this.m11 * this.m12 + _t3), Joml.BIT_ORTHOGONAL);
        }
    }

    /**
     * Degenerate-input path of {@code invert}: its methods leave here when the determinant or its
     * reciprocal leaves the normal floating-point range (a singular matrix, one scaled far from 1,
     * NaN); reached only through them.
     */
    private Double2x3 invert_degenerate_orthogonal_fma() {
        double _t0 = unitScale(this.m10, this.m11, this.m10);
        double _t1 = unitScale(this.m00, this.m01, this.m00);
        double _t8 = this.m11 * _t0;
        double _t9 = this.m00 * _t1;
        double _t10 = this.m01 * _t1;
        double _t11 = this.m10 * _t0;
        double _t12 = this.m02 * _t1;
        double _t13 = this.m12 * _t0;
        double _t16 = -(_t10 * _t13);
        double _t17 = -(_t12 * _t11);
        double _t18_inv = 1.0 / detCold(_t9, _t10, _t11, _t8);
        double _sp1 = _t0 * _t18_inv;
        double _sp0 = _t1 * _t18_inv;
        return new Double2x3(_t8 * _sp0, -(_t10 * _sp1), (java.lang.Math.fma(_t10, _t13, _t16) - java.lang.Math.fma(_t12, _t8, _t16)) * _t18_inv, -(_t11 * _sp0), _t9 * _sp1, (java.lang.Math.fma(_t12, _t11, _t17) - java.lang.Math.fma(_t9, _t13, _t17)) * _t18_inv, Joml.BIT_ORTHOGONAL);
    }

    /**
     * Degenerate-input path of {@code invert}: its methods leave here when the determinant or its
     * reciprocal leaves the normal floating-point range (a singular matrix, one scaled far from 1,
     * NaN); reached only through them.
     */
    private Double2x3 invert_degenerate_orthogonal_mulAdd() {
        double _t0 = unitScale(this.m10, this.m11, this.m10);
        double _t1 = unitScale(this.m00, this.m01, this.m00);
        double _t8 = this.m11 * _t0;
        double _t9 = this.m00 * _t1;
        double _t10 = this.m01 * _t1;
        double _t11 = this.m10 * _t0;
        double _t12 = this.m02 * _t1;
        double _t13 = this.m12 * _t0;
        double _t16 = -(_t10 * _t13);
        double _t17 = -(_t12 * _t11);
        double _t18_inv = 1.0 / detCold(_t9, _t10, _t11, _t8);
        double _sp1 = _t0 * _t18_inv;
        double _sp0 = _t1 * _t18_inv;
        return new Double2x3(_t8 * _sp0, -(_t10 * _sp1), (_t10 * _t13 + _t16 - (_t12 * _t8 + _t16)) * _t18_inv, -(_t11 * _sp0), _t9 * _sp1, (_t12 * _t11 + _t17 - (_t9 * _t13 + _t17)) * _t18_inv, Joml.BIT_ORTHOGONAL);
    }

    /**
     * Degenerate-input path of {@code invert}: its methods leave here when the determinant or its
     * reciprocal leaves the normal floating-point range (a singular matrix, one scaled far from 1,
     * NaN); reached only through them.
     */
    private Double2x3 invert_degenerate_general_fma() {
        double _t0 = unitScale(this.m10, this.m11, this.m10);
        double _t1 = unitScale(this.m00, this.m01, this.m00);
        double _t8 = this.m11 * _t0;
        double _t9 = this.m00 * _t1;
        double _t10 = this.m01 * _t1;
        double _t11 = this.m10 * _t0;
        double _t12 = this.m02 * _t1;
        double _t13 = this.m12 * _t0;
        double _t16 = -(_t10 * _t13);
        double _t17 = -(_t12 * _t11);
        double _t18_inv = 1.0 / detCold(_t9, _t10, _t11, _t8);
        double _sp1 = _t0 * _t18_inv;
        double _sp0 = _t1 * _t18_inv;
        return new Double2x3(_t8 * _sp0, -(_t10 * _sp1), (java.lang.Math.fma(_t10, _t13, _t16) - java.lang.Math.fma(_t12, _t8, _t16)) * _t18_inv, -(_t11 * _sp0), _t9 * _sp1, (java.lang.Math.fma(_t12, _t11, _t17) - java.lang.Math.fma(_t9, _t13, _t17)) * _t18_inv, Joml.BIT_AFFINE);
    }

    /**
     * Degenerate-input path of {@code invert}: its methods leave here when the determinant or its
     * reciprocal leaves the normal floating-point range (a singular matrix, one scaled far from 1,
     * NaN); reached only through them.
     */
    private Double2x3 invert_degenerate_general_mulAdd() {
        double _t0 = unitScale(this.m10, this.m11, this.m10);
        double _t1 = unitScale(this.m00, this.m01, this.m00);
        double _t8 = this.m11 * _t0;
        double _t9 = this.m00 * _t1;
        double _t10 = this.m01 * _t1;
        double _t11 = this.m10 * _t0;
        double _t12 = this.m02 * _t1;
        double _t13 = this.m12 * _t0;
        double _t16 = -(_t10 * _t13);
        double _t17 = -(_t12 * _t11);
        double _t18_inv = 1.0 / detCold(_t9, _t10, _t11, _t8);
        double _sp1 = _t0 * _t18_inv;
        double _sp0 = _t1 * _t18_inv;
        return new Double2x3(_t8 * _sp0, -(_t10 * _sp1), (_t10 * _t13 + _t16 - (_t12 * _t8 + _t16)) * _t18_inv, -(_t11 * _sp0), _t9 * _sp1, (_t12 * _t11 + _t17 - (_t9 * _t13 + _t17)) * _t18_inv, Joml.BIT_AFFINE);
    }

    /**
     * Degenerate-input path of {@code invert}: its methods leave here when the determinant or its
     * reciprocal leaves the normal floating-point range (a singular matrix, one scaled far from 1,
     * NaN); reached only through them.
     */
    private Double2x3 invert_degenerate_mulAdd() {
        int p = this.properties;
        if (p < Joml.BIT_ORTHOGONAL) return invert_degenerate_general_mulAdd();
        if (p >= Joml.BIT_IDENTITY) return new Double2x3(1.0, 0.0, 0.0, 0.0, 1.0, 0.0, Joml.BIT_IDENTITY);
        if (p >= Joml.BIT_TRANSLATION) return new Double2x3(1.0, 0.0, -this.m02, 0.0, 1.0, -this.m12, Joml.BIT_TRANSLATION);
        return invert_degenerate_orthogonal_mulAdd();
    }

    /**
     * Private per-column body of {@code invertProduct_general_s60810ecc_tail}, stored into
     * {@code _m}. Shared by 2 identical private paths of {@code invertProduct}; reached only
     * through it.
     */
    private void invertProduct_general_s60810ecc_tail_s75de8f77_c0_fma(double _t42, double _t43, double _t52, double _t36, double _t37, double _t45, double _t55, double _t41, double[] _m) {
        _m[0] = java.lang.Math.fma(_t42, _t43, _t52) + java.lang.Math.fma(_t36, _t37, -_t52);
        _m[3] = java.lang.Math.fma(_t45, _t37, _t55) + java.lang.Math.fma(_t43, _t41, -_t55);
    }

    /**
     * Private per-column body of {@code invertProduct_general_s60810ecc_tail}, stored into
     * {@code _m}. Shared by 2 identical private paths of {@code invertProduct}; reached only
     * through it.
     */
    private void invertProduct_general_s60810ecc_tail_s75de8f77_c1_fma(double _t42, double _t38, double _t54, double _t44, double _t36, double _t45, double _t53, double _t41, double[] _m) {
        _m[1] = java.lang.Math.fma(_t42, _t38, _t54) + java.lang.Math.fma(_t44, _t36, -_t54);
        _m[4] = java.lang.Math.fma(_t45, _t44, _t53) + java.lang.Math.fma(_t41, _t38, -_t53);
    }

    /**
     * Private per-column body of {@code invertProduct_general_s60810ecc_tail}, stored into
     * {@code _m}. Shared by 2 identical private paths of {@code invertProduct}; reached only
     * through it.
     */
    private void invertProduct_general_s60810ecc_tail_s75de8f77_c2_fma(double _t42, double _t50, double _t51, double _t36, Double2x3 other, double _t10, double _t24_inv, double _t45, double _t41, double _t11, double[] _m) {
        _m[2] = java.lang.Math.fma(_t42, _t50, java.lang.Math.fma(_t51, _t36, -((java.lang.Math.fma(other.m02, other.m11, _t10) - java.lang.Math.fma(other.m01, other.m12, _t10)) * _t24_inv)));
        _m[5] = java.lang.Math.fma(_t45, _t51, java.lang.Math.fma(_t50, _t41, -((java.lang.Math.fma(other.m00, other.m12, _t11) - java.lang.Math.fma(other.m02, other.m10, _t11)) * _t24_inv)));
    }

    /**
     * Private per-column body of {@code invertProduct_general_s60810ecc_tail}, stored into
     * {@code _m}. Shared by 2 identical private paths of {@code invertProduct}; reached only
     * through it.
     */
    private void invertProduct_general_s60810ecc_tail_s75de8f77_c2_mulAdd(double _t42, double _t50, double _t51, double _t36, Double2x3 other, double _t10, double _t24_inv, double _t45, double _t41, double _t11, double[] _m) {
        _m[2] = _t42 * _t50 + (_t51 * _t36 - (other.m02 * other.m11 + _t10 - (other.m01 * other.m12 + _t10)) * _t24_inv);
        _m[5] = _t45 * _t51 + (_t50 * _t41 - (other.m00 * other.m12 + _t11 - (other.m02 * other.m10 + _t11)) * _t24_inv);
    }

    /** Private tail of {@code invertProduct_general}; reached only through it. */
    private Double2x3 invertProduct_general_s60810ecc_tail_fma(double _t25, Double2x3 other, double _t24, double _t24_inv, double _t25_inv, double _t8, double _t9, double _t36, double _t10, double _t11, int _props) {
        double _t37 = this.m11 / _t25;
        double _t38 = this.m00 / _t25;
        double _t41 = other.m00 / _t24;
        double _t42 = -(other.m01 * _t24_inv);
        double _t43 = -(this.m10 * _t25_inv);
        double _t44 = -(this.m01 * _t25_inv);
        double _t45 = -(other.m10 * _t24_inv);
        double[] _m = new double[6];
        invertProduct_general_s60810ecc_tail_s75de8f77_c0_fma(_t42, _t43, _t36 * _t37, _t36, _t37, _t45, _t43 * _t41, _t41, _m);
        invertProduct_general_s60810ecc_tail_s75de8f77_c1_fma(_t42, _t38, _t44 * _t36, _t44, _t36, _t45, _t41 * _t38, _t41, _m);
        invertProduct_general_s60810ecc_tail_s75de8f77_c2_fma(_t42, -((java.lang.Math.fma(this.m00, this.m12, _t8) - java.lang.Math.fma(this.m02, this.m10, _t8)) * _t25_inv), -((java.lang.Math.fma(this.m02, this.m11, _t9) - java.lang.Math.fma(this.m01, this.m12, _t9)) * _t25_inv), _t36, other, _t10, _t24_inv, _t45, _t41, _t11, _m);
        return new Double2x3(_m[0], _m[1], _m[2], _m[3], _m[4], _m[5], _props);
    }

    /** Private tail of {@code invertProduct_general}; reached only through it. */
    private Double2x3 invertProduct_general_s60810ecc_tail_mulAdd(double _t25, Double2x3 other, double _t24, double _t24_inv, double _t25_inv, double _t8, double _t9, double _t36, double _t10, double _t11, int _props) {
        double _t37 = this.m11 / _t25;
        double _t38 = this.m00 / _t25;
        double _t41 = other.m00 / _t24;
        double _t42 = -(other.m01 * _t24_inv);
        double _t43 = -(this.m10 * _t25_inv);
        double _t44 = -(this.m01 * _t25_inv);
        double _t45 = -(other.m10 * _t24_inv);
        double[] _m = new double[6];
        {
            double _t52 = _t36 * _t37;
            double _t55 = _t43 * _t41;
            _m[0] = _t42 * _t43 + _t52 + (_t36 * _t37 - _t52);
            _m[3] = _t45 * _t37 + _t55 + (_t43 * _t41 - _t55);
        }
        {
            double _t54 = _t44 * _t36;
            double _t53 = _t41 * _t38;
            _m[1] = _t42 * _t38 + _t54 + (_t44 * _t36 - _t54);
            _m[4] = _t45 * _t44 + _t53 + (_t41 * _t38 - _t53);
        }
        invertProduct_general_s60810ecc_tail_s75de8f77_c2_mulAdd(_t42, -((this.m00 * this.m12 + _t8 - (this.m02 * this.m10 + _t8)) * _t25_inv), -((this.m02 * this.m11 + _t9 - (this.m01 * this.m12 + _t9)) * _t25_inv), _t36, other, _t10, _t24_inv, _t45, _t41, _t11, _m);
        return new Double2x3(_m[0], _m[1], _m[2], _m[3], _m[4], _m[5], _props);
    }

    /**
     * Private body of {@code invertProduct}, specialized by runtime matrix properties; reached only
     * through the public {@code invertProduct} dispatcher.
     */
    private Double2x3 invertProduct_general_fma(Double2x3 other) {
        double _t6 = -(other.m01 * other.m10);
        double _t7 = -(this.m01 * this.m10);
        double _t24 = java.lang.Math.fma(other.m00, other.m11, _t6) - java.lang.Math.fma(other.m01, other.m10, _t6);
        if (!(java.lang.Math.abs(_t24) > 2.2250738585072014E-308 && java.lang.Math.abs(_t24) < 4.49423283715579E307)) return invertProduct_degenerate_fma(other);
        double _t25 = java.lang.Math.fma(this.m00, this.m11, _t7) - java.lang.Math.fma(this.m01, this.m10, _t7);
        if (!(java.lang.Math.abs(_t25) > 2.2250738585072014E-308 && java.lang.Math.abs(_t25) < 4.49423283715579E307)) return invertProduct_degenerate_fma(other);
        return invertProduct_general_s60810ecc_tail_fma(_t25, other, _t24, 1.0 / _t24, 1.0 / _t25, -(this.m02 * this.m10), -(this.m01 * this.m12), other.m11 / _t24, -(other.m01 * other.m12), -(other.m02 * other.m10), Joml.BIT_AFFINE & other.properties);
    }

    /**
     * Private body of {@code invertProduct}, specialized by runtime matrix properties; reached only
     * through the public {@code invertProduct} dispatcher.
     */
    private Double2x3 invertProduct_general_mulAdd(Double2x3 other) {
        double _t6 = -(other.m01 * other.m10);
        double _t7 = -(this.m01 * this.m10);
        double _t24 = other.m00 * other.m11 + _t6 - (other.m01 * other.m10 + _t6);
        if (!(java.lang.Math.abs(_t24) > 2.2250738585072014E-308 && java.lang.Math.abs(_t24) < 4.49423283715579E307)) return invertProduct_degenerate_mulAdd(other);
        double _t25 = this.m00 * this.m11 + _t7 - (this.m01 * this.m10 + _t7);
        if (!(java.lang.Math.abs(_t25) > 2.2250738585072014E-308 && java.lang.Math.abs(_t25) < 4.49423283715579E307)) return invertProduct_degenerate_mulAdd(other);
        return invertProduct_general_s60810ecc_tail_mulAdd(_t25, other, _t24, 1.0 / _t24, 1.0 / _t25, -(this.m02 * this.m10), -(this.m01 * this.m12), other.m11 / _t24, -(other.m01 * other.m12), -(other.m02 * other.m10), Joml.BIT_AFFINE & other.properties);
    }

    /**
     * Private body of {@code invertProduct}, specialized by runtime matrix properties; reached only
     * through the public {@code invertProduct} dispatcher.
     */
    private Double2x3 invertProduct_identity_fma(Double2x3 other) {
        double _t3 = -(other.m01 * other.m10);
        double _t4 = -(other.m01 * other.m12);
        double _t5 = -(other.m02 * other.m10);
        double _t9 = java.lang.Math.fma(other.m00, other.m11, _t3) - java.lang.Math.fma(other.m01, other.m10, _t3);
        if (!(java.lang.Math.abs(_t9) > 2.2250738585072014E-308 && java.lang.Math.abs(_t9) < 4.49423283715579E307)) return invertProduct_degenerate_fma(other);
        double _t9_inv = 1.0 / _t9;
        return new Double2x3(other.m11 / _t9, -(other.m01 * _t9_inv), -((java.lang.Math.fma(other.m02, other.m11, _t4) - java.lang.Math.fma(other.m01, other.m12, _t4)) * _t9_inv), -(other.m10 * _t9_inv), other.m00 / _t9, -((java.lang.Math.fma(other.m00, other.m12, _t5) - java.lang.Math.fma(other.m02, other.m10, _t5)) * _t9_inv), other.properties);
    }

    /**
     * Private body of {@code invertProduct}, specialized by runtime matrix properties; reached only
     * through the public {@code invertProduct} dispatcher.
     */
    private Double2x3 invertProduct_identity_mulAdd(Double2x3 other) {
        double _t3 = -(other.m01 * other.m10);
        double _t4 = -(other.m01 * other.m12);
        double _t5 = -(other.m02 * other.m10);
        double _t9 = other.m00 * other.m11 + _t3 - (other.m01 * other.m10 + _t3);
        if (!(java.lang.Math.abs(_t9) > 2.2250738585072014E-308 && java.lang.Math.abs(_t9) < 4.49423283715579E307)) return invertProduct_degenerate_mulAdd(other);
        double _t9_inv = 1.0 / _t9;
        return new Double2x3(other.m11 / _t9, -(other.m01 * _t9_inv), -((other.m02 * other.m11 + _t4 - (other.m01 * other.m12 + _t4)) * _t9_inv), -(other.m10 * _t9_inv), other.m00 / _t9, -((other.m00 * other.m12 + _t5 - (other.m02 * other.m10 + _t5)) * _t9_inv), other.properties);
    }

    /**
     * Private body of {@code invertProduct}, specialized by runtime matrix properties; reached only
     * through the public {@code invertProduct} dispatcher.
     */
    private Double2x3 invertProduct_translation_fma(Double2x3 other) {
        double _t2 = -this.m02;
        double _t3 = -this.m12;
        double _t7 = -(other.m01 * other.m10);
        double _t8 = -(other.m01 * other.m12);
        double _t9 = -(other.m02 * other.m10);
        double _t13 = java.lang.Math.fma(other.m00, other.m11, _t7) - java.lang.Math.fma(other.m01, other.m10, _t7);
        if (!(java.lang.Math.abs(_t13) > 2.2250738585072014E-308 && java.lang.Math.abs(_t13) < 4.49423283715579E307)) return invertProduct_degenerate_fma(other);
        double _t13_inv = 1.0 / _t13;
        double _t18 = other.m11 / _t13;
        double _t21 = other.m00 / _t13;
        double _t22 = -(other.m01 * _t13_inv);
        double _t23 = -(other.m10 * _t13_inv);
        return new Double2x3(_t18, _t22, java.lang.Math.fma(_t2, _t18, java.lang.Math.fma(_t3, _t22, -((java.lang.Math.fma(other.m02, other.m11, _t8) - java.lang.Math.fma(other.m01, other.m12, _t8)) * _t13_inv))), _t23, _t21, java.lang.Math.fma(_t2, _t23, java.lang.Math.fma(_t3, _t21, -((java.lang.Math.fma(other.m00, other.m12, _t9) - java.lang.Math.fma(other.m02, other.m10, _t9)) * _t13_inv))), Joml.BIT_TRANSLATION & other.properties);
    }

    /**
     * Private body of {@code invertProduct}, specialized by runtime matrix properties; reached only
     * through the public {@code invertProduct} dispatcher.
     */
    private Double2x3 invertProduct_translation_mulAdd(Double2x3 other) {
        double _t2 = -this.m02;
        double _t3 = -this.m12;
        double _t7 = -(other.m01 * other.m10);
        double _t8 = -(other.m01 * other.m12);
        double _t9 = -(other.m02 * other.m10);
        double _t13 = other.m00 * other.m11 + _t7 - (other.m01 * other.m10 + _t7);
        if (!(java.lang.Math.abs(_t13) > 2.2250738585072014E-308 && java.lang.Math.abs(_t13) < 4.49423283715579E307)) return invertProduct_degenerate_mulAdd(other);
        double _t13_inv = 1.0 / _t13;
        double _t18 = other.m11 / _t13;
        double _t21 = other.m00 / _t13;
        double _t22 = -(other.m01 * _t13_inv);
        double _t23 = -(other.m10 * _t13_inv);
        return new Double2x3(_t18, _t22, _t2 * _t18 + (_t3 * _t22 - (other.m02 * other.m11 + _t8 - (other.m01 * other.m12 + _t8)) * _t13_inv), _t23, _t21, _t2 * _t23 + (_t3 * _t21 - (other.m00 * other.m12 + _t9 - (other.m02 * other.m10 + _t9)) * _t13_inv), Joml.BIT_TRANSLATION & other.properties);
    }

    /** Private per-column body of {@code invertProduct_orthogonal_s60810ecc_tail}, stored into {@code _m}; reached only through it. */
    private void invertProduct_orthogonal_s60810ecc_tail_s1dc8b98a_c0_fma(double _t0, double _t32, double _t40, double _t4, double _t36, double _t37, double _t39, double _t35, double[] _m, int _at) {
        _m[_at] = java.lang.Math.fma(_t0, _t32, _t40) + java.lang.Math.fma(_t4, _t36, -_t40);
        _m[_at + 3] = java.lang.Math.fma(_t0, _t37, _t39) + java.lang.Math.fma(_t4, _t35, -_t39);
    }

    /** Private tail of {@code invertProduct_orthogonal}; reached only through it. */
    private Double2x3 invertProduct_orthogonal_s60810ecc_tail_fma(Double2x3 other, double _t27, double _t27_inv, double _t5, double _t32, double _t4, double _t0, double _t2, double _t25, double _t26, double _t14, double _t15, int _props) {
        double _t35 = other.m00 / _t27;
        double _t36 = -(other.m01 * _t27_inv);
        double _t37 = -(other.m10 * _t27_inv);
        double[] _m = new double[6];
        invertProduct_orthogonal_s60810ecc_tail_s1dc8b98a_c0_fma(_t0, _t32, _t4 * _t36, _t4, _t36, _t37, _t4 * _t35, _t35, _m, 0);
        invertProduct_orthogonal_s60810ecc_tail_s1dc8b98a_c0_fma(_t2, _t36, _t5 * _t32, _t5, _t32, _t35, _t5 * _t37, _t37, _m, 1);
        invertProduct_general_s60810ecc_tail_s75de8f77_c2_fma(_t36, _t25, _t26, _t32, other, _t14, _t27_inv, _t37, _t35, _t15, _m);
        return new Double2x3(_m[0], _m[1], _m[2], _m[3], _m[4], _m[5], _props);
    }

    /** Private tail of {@code invertProduct_orthogonal}; reached only through it. */
    private Double2x3 invertProduct_orthogonal_s60810ecc_tail_mulAdd(Double2x3 other, double _t27, double _t27_inv, double _t5, double _t32, double _t4, double _t0, double _t2, double _t25, double _t26, double _t14, double _t15, int _props) {
        double _t35 = other.m00 / _t27;
        double _t36 = -(other.m01 * _t27_inv);
        double _t37 = -(other.m10 * _t27_inv);
        double[] _m = new double[6];
        {
            double _t40 = _t4 * _t36;
            double _t39 = _t4 * _t35;
            _m[0] = _t0 * _t32 + _t40 + (_t4 * _t36 - _t40);
            _m[0 + 3] = _t0 * _t37 + _t39 + (_t4 * _t35 - _t39);
        }
        {
            double _t40 = _t5 * _t32;
            double _t39 = _t5 * _t37;
            _m[1] = _t2 * _t36 + _t40 + (_t5 * _t32 - _t40);
            _m[1 + 3] = _t2 * _t35 + _t39 + (_t5 * _t37 - _t39);
        }
        invertProduct_general_s60810ecc_tail_s75de8f77_c2_mulAdd(_t36, _t25, _t26, _t32, other, _t14, _t27_inv, _t37, _t35, _t15, _m);
        return new Double2x3(_m[0], _m[1], _m[2], _m[3], _m[4], _m[5], _props);
    }

    /**
     * Private body of {@code invertProduct}, specialized by runtime matrix properties; reached only
     * through the public {@code invertProduct} dispatcher.
     */
    private Double2x3 invertProduct_orthogonal_fma(Double2x3 other) {
        double _t11 = -(other.m01 * other.m10);
        double _t27 = java.lang.Math.fma(other.m00, other.m11, _t11) - java.lang.Math.fma(other.m01, other.m10, _t11);
        if (!(java.lang.Math.abs(_t27) > 2.2250738585072014E-308 && java.lang.Math.abs(_t27) < 4.49423283715579E307)) return invertProduct_degenerate_fma(other);
        double _t12 = -(this.m00 * this.m12);
        double _t13 = -(this.m02 * this.m11);
        return invertProduct_orthogonal_s60810ecc_tail_fma(other, _t27, 1.0 / _t27, -this.m01, other.m11 / _t27, -this.m10, this.m11, this.m00, java.lang.Math.fma(this.m02, this.m10, _t12) - java.lang.Math.fma(this.m00, this.m12, _t12), java.lang.Math.fma(this.m01, this.m12, _t13) - java.lang.Math.fma(this.m02, this.m11, _t13), -(other.m01 * other.m12), -(other.m02 * other.m10), Joml.BIT_ORTHOGONAL & other.properties);
    }

    /**
     * Private body of {@code invertProduct}, specialized by runtime matrix properties; reached only
     * through the public {@code invertProduct} dispatcher.
     */
    private Double2x3 invertProduct_orthogonal_mulAdd(Double2x3 other) {
        double _t11 = -(other.m01 * other.m10);
        double _t27 = other.m00 * other.m11 + _t11 - (other.m01 * other.m10 + _t11);
        if (!(java.lang.Math.abs(_t27) > 2.2250738585072014E-308 && java.lang.Math.abs(_t27) < 4.49423283715579E307)) return invertProduct_degenerate_mulAdd(other);
        double _t12 = -(this.m00 * this.m12);
        double _t13 = -(this.m02 * this.m11);
        return invertProduct_orthogonal_s60810ecc_tail_mulAdd(other, _t27, 1.0 / _t27, -this.m01, other.m11 / _t27, -this.m10, this.m11, this.m00, this.m02 * this.m10 + _t12 - (this.m00 * this.m12 + _t12), this.m01 * this.m12 + _t13 - (this.m02 * this.m11 + _t13), -(other.m01 * other.m12), -(other.m02 * other.m10), Joml.BIT_ORTHOGONAL & other.properties);
    }

    /**
     * Private body of {@code invertProduct}, specialized by runtime matrix properties; reached only
     * through the public {@code invertProduct} dispatcher.
     */
    private Double2x3 invertProduct_orthogonal_identity_fma(Double2x3 other) {
        double _t2 = -(this.m02 * this.m11);
        double _t3 = -(this.m00 * this.m12);
        return new Double2x3(this.m11, -this.m01, java.lang.Math.fma(this.m01, this.m12, _t2) - java.lang.Math.fma(this.m02, this.m11, _t2), -this.m10, this.m00, java.lang.Math.fma(this.m02, this.m10, _t3) - java.lang.Math.fma(this.m00, this.m12, _t3), Joml.BIT_ORTHOGONAL & other.properties);
    }

    /**
     * Private body of {@code invertProduct}, specialized by runtime matrix properties; reached only
     * through the public {@code invertProduct} dispatcher.
     */
    private Double2x3 invertProduct_orthogonal_identity_mulAdd(Double2x3 other) {
        double _t2 = -(this.m02 * this.m11);
        double _t3 = -(this.m00 * this.m12);
        return new Double2x3(this.m11, -this.m01, this.m01 * this.m12 + _t2 - (this.m02 * this.m11 + _t2), -this.m10, this.m00, this.m02 * this.m10 + _t3 - (this.m00 * this.m12 + _t3), Joml.BIT_ORTHOGONAL & other.properties);
    }

    /**
     * Private body of {@code invertProduct}, specialized by runtime matrix properties; reached only
     * through the public {@code invertProduct} dispatcher.
     */
    private Double2x3 invertProduct_orthogonal_translation_fma(Double2x3 other) {
        double _t2 = -(this.m02 * this.m11);
        double _t3 = -(this.m00 * this.m12);
        return new Double2x3(this.m11, -this.m01, -other.m02 + (java.lang.Math.fma(this.m01, this.m12, _t2) - java.lang.Math.fma(this.m02, this.m11, _t2)), -this.m10, this.m00, -other.m12 + (java.lang.Math.fma(this.m02, this.m10, _t3) - java.lang.Math.fma(this.m00, this.m12, _t3)), Joml.BIT_ORTHOGONAL & other.properties);
    }

    /**
     * Private body of {@code invertProduct}, specialized by runtime matrix properties; reached only
     * through the public {@code invertProduct} dispatcher.
     */
    private Double2x3 invertProduct_orthogonal_translation_mulAdd(Double2x3 other) {
        double _t2 = -(this.m02 * this.m11);
        double _t3 = -(this.m00 * this.m12);
        return new Double2x3(this.m11, -this.m01, -other.m02 + (this.m01 * this.m12 + _t2 - (this.m02 * this.m11 + _t2)), -this.m10, this.m00, -other.m12 + (this.m02 * this.m10 + _t3 - (this.m00 * this.m12 + _t3)), Joml.BIT_ORTHOGONAL & other.properties);
    }

    /**
     * Private body of {@code invertProduct}, specialized by runtime matrix properties; reached only
     * through the public {@code invertProduct} dispatcher.
     */
    private Double2x3 invertProduct_general_identity_fma(Double2x3 other) {
        double _t3 = -(this.m01 * this.m10);
        double _t4 = -(this.m01 * this.m12);
        double _t5 = -(this.m02 * this.m10);
        double _t9 = java.lang.Math.fma(this.m00, this.m11, _t3) - java.lang.Math.fma(this.m01, this.m10, _t3);
        if (!(java.lang.Math.abs(_t9) > 2.2250738585072014E-308 && java.lang.Math.abs(_t9) < 4.49423283715579E307)) return invertProduct_degenerate_fma(other);
        double _t9_inv = 1.0 / _t9;
        return new Double2x3(this.m11 / _t9, -(this.m01 * _t9_inv), -((java.lang.Math.fma(this.m02, this.m11, _t4) - java.lang.Math.fma(this.m01, this.m12, _t4)) * _t9_inv), -(this.m10 * _t9_inv), this.m00 / _t9, -((java.lang.Math.fma(this.m00, this.m12, _t5) - java.lang.Math.fma(this.m02, this.m10, _t5)) * _t9_inv), Joml.BIT_AFFINE & other.properties);
    }

    /**
     * Private body of {@code invertProduct}, specialized by runtime matrix properties; reached only
     * through the public {@code invertProduct} dispatcher.
     */
    private Double2x3 invertProduct_general_identity_mulAdd(Double2x3 other) {
        double _t3 = -(this.m01 * this.m10);
        double _t4 = -(this.m01 * this.m12);
        double _t5 = -(this.m02 * this.m10);
        double _t9 = this.m00 * this.m11 + _t3 - (this.m01 * this.m10 + _t3);
        if (!(java.lang.Math.abs(_t9) > 2.2250738585072014E-308 && java.lang.Math.abs(_t9) < 4.49423283715579E307)) return invertProduct_degenerate_mulAdd(other);
        double _t9_inv = 1.0 / _t9;
        return new Double2x3(this.m11 / _t9, -(this.m01 * _t9_inv), -((this.m02 * this.m11 + _t4 - (this.m01 * this.m12 + _t4)) * _t9_inv), -(this.m10 * _t9_inv), this.m00 / _t9, -((this.m00 * this.m12 + _t5 - (this.m02 * this.m10 + _t5)) * _t9_inv), Joml.BIT_AFFINE & other.properties);
    }

    /**
     * Private body of {@code invertProduct}, specialized by runtime matrix properties; reached only
     * through the public {@code invertProduct} dispatcher.
     */
    private Double2x3 invertProduct_general_translation_fma(Double2x3 other) {
        double _t3 = -(this.m01 * this.m10);
        double _t4 = -(this.m01 * this.m12);
        double _t5 = -(this.m02 * this.m10);
        double _t9 = java.lang.Math.fma(this.m00, this.m11, _t3) - java.lang.Math.fma(this.m01, this.m10, _t3);
        if (!(java.lang.Math.abs(_t9) > 2.2250738585072014E-308 && java.lang.Math.abs(_t9) < 4.49423283715579E307)) return invertProduct_degenerate_fma(other);
        double _t9_inv = 1.0 / _t9;
        return new Double2x3(this.m11 / _t9, -(this.m01 * _t9_inv), -other.m02 - (java.lang.Math.fma(this.m02, this.m11, _t4) - java.lang.Math.fma(this.m01, this.m12, _t4)) * _t9_inv, -(this.m10 * _t9_inv), this.m00 / _t9, -other.m12 - (java.lang.Math.fma(this.m00, this.m12, _t5) - java.lang.Math.fma(this.m02, this.m10, _t5)) * _t9_inv, Joml.BIT_AFFINE & other.properties);
    }

    /**
     * Private body of {@code invertProduct}, specialized by runtime matrix properties; reached only
     * through the public {@code invertProduct} dispatcher.
     */
    private Double2x3 invertProduct_general_translation_mulAdd(Double2x3 other) {
        double _t3 = -(this.m01 * this.m10);
        double _t4 = -(this.m01 * this.m12);
        double _t5 = -(this.m02 * this.m10);
        double _t9 = this.m00 * this.m11 + _t3 - (this.m01 * this.m10 + _t3);
        if (!(java.lang.Math.abs(_t9) > 2.2250738585072014E-308 && java.lang.Math.abs(_t9) < 4.49423283715579E307)) return invertProduct_degenerate_mulAdd(other);
        double _t9_inv = 1.0 / _t9;
        return new Double2x3(this.m11 / _t9, -(this.m01 * _t9_inv), -other.m02 - (this.m02 * this.m11 + _t4 - (this.m01 * this.m12 + _t4)) * _t9_inv, -(this.m10 * _t9_inv), this.m00 / _t9, -other.m12 - (this.m00 * this.m12 + _t5 - (this.m02 * this.m10 + _t5)) * _t9_inv, Joml.BIT_AFFINE & other.properties);
    }

    /**
     * Compute the inverse of the product of this matrix and {@code other}, i.e.
     * {@code (this * other)^-1}, returning the result as a value.
     * <p>
     * It is computed as the product of the two factors' inverses in reverse order, so its accuracy
     * is bounded by the condition numbers of the two factors, not by the condition number of
     * {@code this * other}, which can be as large as their product.
     * <p>
     * Valid input: the product of this matrix and {@code other} must be invertible.
     *
     * @param other the right factor of the product
     * @return the resulting matrix
     */
    public Double2x3 invertProduct(Double2x3 other) {
        if (!org.joml2.internal.FmaSwitch.ON) return invertProduct_mulAdd(other);
        int p = this.properties;
        int q = other.properties;
        if (p < Joml.BIT_ORTHOGONAL) {
            if (q < Joml.BIT_TRANSLATION) return invertProduct_general_fma(other);
            if (q >= Joml.BIT_IDENTITY) return invertProduct_general_identity_fma(other);
            return invertProduct_general_translation_fma(other);
        }
        if (p >= Joml.BIT_IDENTITY) {
            if (q < Joml.BIT_TRANSLATION) return invertProduct_identity_fma(other);
            if (q >= Joml.BIT_IDENTITY) return new Double2x3(1.0, 0.0, 0.0, 0.0, 1.0, 0.0, other.properties);
            return new Double2x3(1.0, 0.0, -other.m02, 0.0, 1.0, -other.m12, other.properties);
        }
        if (p >= Joml.BIT_TRANSLATION) {
            if (q < Joml.BIT_TRANSLATION) return invertProduct_translation_fma(other);
            if (q >= Joml.BIT_IDENTITY) return new Double2x3(1.0, 0.0, -this.m02, 0.0, 1.0, -this.m12, Joml.BIT_TRANSLATION & other.properties);
            return new Double2x3(1.0, 0.0, -other.m02 - this.m02, 0.0, 1.0, -other.m12 - this.m12, Joml.BIT_TRANSLATION & other.properties);
        }
        if (q < Joml.BIT_TRANSLATION) return invertProduct_orthogonal_fma(other);
        if (q >= Joml.BIT_IDENTITY) return invertProduct_orthogonal_identity_fma(other);
        return invertProduct_orthogonal_translation_fma(other);
    }

    /** {@code invertProduct} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double2x3 invertProduct_mulAdd(Double2x3 other) {
        int p = this.properties;
        int q = other.properties;
        if (p < Joml.BIT_ORTHOGONAL) {
            if (q < Joml.BIT_TRANSLATION) return invertProduct_general_mulAdd(other);
            if (q >= Joml.BIT_IDENTITY) return invertProduct_general_identity_mulAdd(other);
            return invertProduct_general_translation_mulAdd(other);
        }
        if (p >= Joml.BIT_IDENTITY) {
            if (q < Joml.BIT_TRANSLATION) return invertProduct_identity_mulAdd(other);
            if (q >= Joml.BIT_IDENTITY) return new Double2x3(1.0, 0.0, 0.0, 0.0, 1.0, 0.0, other.properties);
            return new Double2x3(1.0, 0.0, -other.m02, 0.0, 1.0, -other.m12, other.properties);
        }
        if (p >= Joml.BIT_TRANSLATION) {
            if (q < Joml.BIT_TRANSLATION) return invertProduct_translation_mulAdd(other);
            if (q >= Joml.BIT_IDENTITY) return new Double2x3(1.0, 0.0, -this.m02, 0.0, 1.0, -this.m12, Joml.BIT_TRANSLATION & other.properties);
            return new Double2x3(1.0, 0.0, -other.m02 - this.m02, 0.0, 1.0, -other.m12 - this.m12, Joml.BIT_TRANSLATION & other.properties);
        }
        if (q < Joml.BIT_TRANSLATION) return invertProduct_orthogonal_mulAdd(other);
        if (q >= Joml.BIT_IDENTITY) return invertProduct_orthogonal_identity_mulAdd(other);
        return invertProduct_orthogonal_translation_mulAdd(other);
    }

    /**
     * Private per-column body of {@code invertProduct_s427d81db_tail}, stored into {@code _m}.
     * Shared by 2 identical private paths of {@code invertProduct}; reached only through it.
     */
    private void invertProduct_s427d81db_tail_s3db8c39a_c2_fma(double _t42, double _t50, double _t51, double _t36, double m02, double m11, double _t10, double m01, double m12, double _t24_inv, double _t45, double _t41, double m00, double _t11, double m10, double[] _m) {
        _m[2] = java.lang.Math.fma(_t42, _t50, java.lang.Math.fma(_t51, _t36, -((java.lang.Math.fma(m02, m11, _t10) - java.lang.Math.fma(m01, m12, _t10)) * _t24_inv)));
        _m[5] = java.lang.Math.fma(_t45, _t51, java.lang.Math.fma(_t50, _t41, -((java.lang.Math.fma(m00, m12, _t11) - java.lang.Math.fma(m02, m10, _t11)) * _t24_inv)));
    }

    /**
     * Private per-column body of {@code invertProduct_s427d81db_tail}, stored into {@code _m}.
     * Shared by 2 identical private paths of {@code invertProduct}; reached only through it.
     */
    private void invertProduct_s427d81db_tail_s3db8c39a_c2_mulAdd(double _t42, double _t50, double _t51, double _t36, double m02, double m11, double _t10, double m01, double m12, double _t24_inv, double _t45, double _t41, double m00, double _t11, double m10, double[] _m) {
        _m[2] = _t42 * _t50 + (_t51 * _t36 - (m02 * m11 + _t10 - (m01 * m12 + _t10)) * _t24_inv);
        _m[5] = _t45 * _t51 + (_t50 * _t41 - (m00 * m12 + _t11 - (m02 * m10 + _t11)) * _t24_inv);
    }

    /** Private tail of {@code invertProduct}; reached only through it. */
    private Double2x3 invertProduct_s427d81db_tail_fma(double _t25, double m00, double _t24, double m01, double _t24_inv, double _t25_inv, double m10, double _t8, double _t9, double _t36, double _t37, double m02, double m11, double _t10, double m12, double _t11, int _props) {
        double _t38 = this.m00 / _t25;
        double _t41 = m00 / _t24;
        double _t42 = -(m01 * _t24_inv);
        double _t43 = -(this.m10 * _t25_inv);
        double _t44 = -(this.m01 * _t25_inv);
        double _t45 = -(m10 * _t24_inv);
        double[] _m = new double[6];
        invertProduct_general_s60810ecc_tail_s75de8f77_c0_fma(_t42, _t43, _t36 * _t37, _t36, _t37, _t45, _t43 * _t41, _t41, _m);
        invertProduct_general_s60810ecc_tail_s75de8f77_c1_fma(_t42, _t38, _t44 * _t36, _t44, _t36, _t45, _t41 * _t38, _t41, _m);
        invertProduct_s427d81db_tail_s3db8c39a_c2_fma(_t42, -((java.lang.Math.fma(this.m00, this.m12, _t8) - java.lang.Math.fma(this.m02, this.m10, _t8)) * _t25_inv), -((java.lang.Math.fma(this.m02, this.m11, _t9) - java.lang.Math.fma(this.m01, this.m12, _t9)) * _t25_inv), _t36, m02, m11, _t10, m01, m12, _t24_inv, _t45, _t41, m00, _t11, m10, _m);
        return new Double2x3(_m[0], _m[1], _m[2], _m[3], _m[4], _m[5], _props);
    }

    /** Private tail of {@code invertProduct}; reached only through it. */
    private Double2x3 invertProduct_s427d81db_tail_mulAdd(double _t25, double m00, double _t24, double m01, double _t24_inv, double _t25_inv, double m10, double _t8, double _t9, double _t36, double _t37, double m02, double m11, double _t10, double m12, double _t11, int _props) {
        double _t38 = this.m00 / _t25;
        double _t41 = m00 / _t24;
        double _t42 = -(m01 * _t24_inv);
        double _t43 = -(this.m10 * _t25_inv);
        double _t44 = -(this.m01 * _t25_inv);
        double _t45 = -(m10 * _t24_inv);
        double[] _m = new double[6];
        {
            double _t52 = _t36 * _t37;
            double _t55 = _t43 * _t41;
            _m[0] = _t42 * _t43 + _t52 + (_t36 * _t37 - _t52);
            _m[3] = _t45 * _t37 + _t55 + (_t43 * _t41 - _t55);
        }
        {
            double _t54 = _t44 * _t36;
            double _t53 = _t41 * _t38;
            _m[1] = _t42 * _t38 + _t54 + (_t44 * _t36 - _t54);
            _m[4] = _t45 * _t44 + _t53 + (_t41 * _t38 - _t53);
        }
        invertProduct_s427d81db_tail_s3db8c39a_c2_mulAdd(_t42, -((this.m00 * this.m12 + _t8 - (this.m02 * this.m10 + _t8)) * _t25_inv), -((this.m02 * this.m11 + _t9 - (this.m01 * this.m12 + _t9)) * _t25_inv), _t36, m02, m11, _t10, m01, m12, _t24_inv, _t45, _t41, m00, _t11, m10, _m);
        return new Double2x3(_m[0], _m[1], _m[2], _m[3], _m[4], _m[5], _props);
    }

    /**
     * Compute the inverse of the product of this matrix and ({@code m00}, {@code m01}, {@code m02},
     * {@code m10}, {@code m11}, {@code m12}), returning the result as a value.
     * <p>
     * It is computed as the product of the two factors' inverses in reverse order, so its accuracy
     * is bounded by the condition numbers of the two factors, not by the condition number of the
     * product, which can be as large as their product.
     * <p>
     * Valid input: the product of this matrix and {@code (m00, m01, m02, m10, m11, m12)} must be
     * invertible.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m02 the element in row 0, column 2 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @return the resulting matrix
     */
    public Double2x3 invertProduct(double m00, double m01, double m02, double m10, double m11, double m12) {
        if (!org.joml2.internal.FmaSwitch.ON) return invertProduct_mulAdd(m00, m01, m02, m10, m11, m12);
        double _t6 = -(m01 * m10);
        double _t7 = -(this.m01 * this.m10);
        double _t24 = java.lang.Math.fma(m00, m11, _t6) - java.lang.Math.fma(m01, m10, _t6);
        if (!(java.lang.Math.abs(_t24) > 2.2250738585072014E-308 && java.lang.Math.abs(_t24) < 4.49423283715579E307)) return invertProduct_degenerate_fma(m00, m01, m02, m10, m11, m12);
        double _t25 = java.lang.Math.fma(this.m00, this.m11, _t7) - java.lang.Math.fma(this.m01, this.m10, _t7);
        if (!(java.lang.Math.abs(_t25) > 2.2250738585072014E-308 && java.lang.Math.abs(_t25) < 4.49423283715579E307)) return invertProduct_degenerate_fma(m00, m01, m02, m10, m11, m12);
        return invertProduct_s427d81db_tail_fma(_t25, m00, _t24, m01, 1.0 / _t24, 1.0 / _t25, m10, -(this.m02 * this.m10), -(this.m01 * this.m12), m11 / _t24, this.m11 / _t25, m02, m11, -(m01 * m12), m12, -(m02 * m10), Joml.BIT_AFFINE);
    }

    /** {@code invertProduct} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double2x3 invertProduct_mulAdd(double m00, double m01, double m02, double m10, double m11, double m12) {
        double _t6 = -(m01 * m10);
        double _t7 = -(this.m01 * this.m10);
        double _t24 = m00 * m11 + _t6 - (m01 * m10 + _t6);
        if (!(java.lang.Math.abs(_t24) > 2.2250738585072014E-308 && java.lang.Math.abs(_t24) < 4.49423283715579E307)) return invertProduct_degenerate_mulAdd(m00, m01, m02, m10, m11, m12);
        double _t25 = this.m00 * this.m11 + _t7 - (this.m01 * this.m10 + _t7);
        if (!(java.lang.Math.abs(_t25) > 2.2250738585072014E-308 && java.lang.Math.abs(_t25) < 4.49423283715579E307)) return invertProduct_degenerate_mulAdd(m00, m01, m02, m10, m11, m12);
        return invertProduct_s427d81db_tail_mulAdd(_t25, m00, _t24, m01, 1.0 / _t24, 1.0 / _t25, m10, -(this.m02 * this.m10), -(this.m01 * this.m12), m11 / _t24, this.m11 / _t25, m02, m11, -(m01 * m12), m12, -(m02 * m10), Joml.BIT_AFFINE);
    }

    /**
     * Degenerate-input path of {@code invertProduct}: its methods leave here when the determinant
     * or its reciprocal leaves the normal floating-point range (a singular matrix, one scaled far
     * from 1, NaN); reached only through them.
     */
    private Double2x3 invertProduct_degenerate_general_fma(Double2x3 other, int _props) {
        double[] _bundle0 = invertProduct_degenerate_general_s437d157a_1(other);
        double[] _bundle1 = invertProduct_degenerate_general_s437d157a_2_fma(other, _bundle0[0], _bundle0[1], _bundle0[2], _bundle0[3], _bundle0[4], _bundle0[5], _bundle0[6], _bundle0[7]);
        double[] _bundle2 = invertProduct_degenerate_general_s437d157a_3_fma(_bundle0, _bundle1);
        return new Double2x3(_bundle2[0], _bundle2[1], _bundle2[2], _bundle2[3], _bundle2[4], _bundle2[5], _props);
    }

    /**
     * Degenerate-input path of {@code invertProduct}: its methods leave here when the determinant
     * or its reciprocal leaves the normal floating-point range (a singular matrix, one scaled far
     * from 1, NaN); reached only through them.
     */
    private Double2x3 invertProduct_degenerate_general_mulAdd(Double2x3 other, int _props) {
        double[] _bundle0 = invertProduct_degenerate_general_s437d157a_1(other);
        double[] _bundle1 = invertProduct_degenerate_general_s437d157a_2_mulAdd(other, _bundle0[0], _bundle0[1], _bundle0[2], _bundle0[3], _bundle0[4], _bundle0[5], _bundle0[6], _bundle0[7]);
        double[] _bundle2 = invertProduct_degenerate_general_s437d157a_3_mulAdd(_bundle0, _bundle1);
        return new Double2x3(_bundle2[0], _bundle2[1], _bundle2[2], _bundle2[3], _bundle2[4], _bundle2[5], _props);
    }

    /** Part 1 of {@code invertProduct_degenerate_general}, split to fit the inline budget; reached only through it. */
    private double[] invertProduct_degenerate_general_s437d157a_1(Double2x3 other) {
        double _t0 = unitScale(other.m00, other.m01, other.m00);
        double _t1 = unitScale(other.m10, other.m11, other.m10);
        return new double[] {_t0, _t1, unitScale(this.m10, this.m11, this.m10), unitScale(this.m00, this.m01, this.m00), other.m01 * _t0, other.m00 * _t0, other.m10 * _t1, other.m11 * _t1};
    }

    /** Part 2 of {@code invertProduct_degenerate_general}, split to fit the inline budget; reached only through it. */
    private double[] invertProduct_degenerate_general_s437d157a_2_fma(Double2x3 other, double _t0, double _t1, double _t2, double _t3, double _t16, double _t17, double _t18, double _t19) {
        double _t20 = this.m10 * _t2;
        double _t21 = this.m00 * _t3;
        double _t22 = this.m01 * _t3;
        double _t23 = this.m11 * _t2;
        double _t24 = this.m12 * _t2;
        double _t25 = this.m02 * _t3;
        double _t40 = -(_t25 * _t20);
        double _t41 = -(_t22 * _t24);
        double _t44 = detCold(_t17, _t16, _t18, _t19);
        double _t44_inv = 1.0 / _t44;
        double _t45 = detCold(_t21, _t22, _t20, _t23);
        double _t45_inv = 1.0 / _t45;
        return new double[] {other.m02 * _t0, other.m12 * _t1, _t44_inv, _t19 * _t0 / _t44, _t23 * _t3 / _t45, _t21 * _t2 / _t45, _t17 * _t1 / _t44, -(_t16 * _t1 * _t44_inv), -(_t20 * _t3 * _t45_inv), -(_t22 * _t2 * _t45_inv), -(_t18 * _t0 * _t44_inv), -((java.lang.Math.fma(_t21, _t24, _t40) - java.lang.Math.fma(_t25, _t20, _t40)) * _t45_inv), -((java.lang.Math.fma(_t25, _t23, _t41) - java.lang.Math.fma(_t22, _t24, _t41)) * _t45_inv)};
    }

    /** Part 2 of {@code invertProduct_degenerate_general}, split to fit the inline budget; reached only through it. */
    private double[] invertProduct_degenerate_general_s437d157a_2_mulAdd(Double2x3 other, double _t0, double _t1, double _t2, double _t3, double _t16, double _t17, double _t18, double _t19) {
        double _t20 = this.m10 * _t2;
        double _t21 = this.m00 * _t3;
        double _t22 = this.m01 * _t3;
        double _t23 = this.m11 * _t2;
        double _t24 = this.m12 * _t2;
        double _t25 = this.m02 * _t3;
        double _t40 = -(_t25 * _t20);
        double _t41 = -(_t22 * _t24);
        double _t44 = detCold(_t17, _t16, _t18, _t19);
        double _t44_inv = 1.0 / _t44;
        double _t45 = detCold(_t21, _t22, _t20, _t23);
        double _t45_inv = 1.0 / _t45;
        return new double[] {other.m02 * _t0, other.m12 * _t1, _t44_inv, _t19 * _t0 / _t44, _t23 * _t3 / _t45, _t21 * _t2 / _t45, _t17 * _t1 / _t44, -(_t16 * _t1 * _t44_inv), -(_t20 * _t3 * _t45_inv), -(_t22 * _t2 * _t45_inv), -(_t18 * _t0 * _t44_inv), -((_t21 * _t24 + _t40 - (_t25 * _t20 + _t40)) * _t45_inv), -((_t25 * _t23 + _t41 - (_t22 * _t24 + _t41)) * _t45_inv)};
    }

    /**
     * Part 3 of {@code invertProduct_degenerate_general}, split to fit the inline budget. Shared by
     * 2 identical private paths of {@code invertProduct}; reached only through it.
     */
    private double[] invertProduct_degenerate_general_s437d157a_3_fma(double[] _bundle0, double[] _bundle1) {
        double _t16 = _bundle0[4];
        double _t18 = _bundle0[6];
        double _t26 = _bundle1[0];
        double _t27 = _bundle1[1];
        double _t44_inv = _bundle1[2];
        double _t60 = _bundle1[3];
        double _t61 = _bundle1[4];
        double _t62 = _bundle1[5];
        double _t65 = _bundle1[6];
        double _t66 = _bundle1[7];
        double _t67 = _bundle1[8];
        double _t68 = _bundle1[9];
        double _t69 = _bundle1[10];
        double _t80 = _bundle1[11];
        double _t81 = _bundle1[12];
        double _t42 = -(_t16 * _t27);
        double _t43 = -(_t26 * _t18);
        double _t72 = _t60 * _t61;
        double _t73 = _t65 * _t62;
        double _t74 = _t68 * _t60;
        double _t75 = _t67 * _t65;
        return new double[] {java.lang.Math.fma(_t66, _t67, _t72) + java.lang.Math.fma(_t60, _t61, -_t72), java.lang.Math.fma(_t66, _t62, _t74) + java.lang.Math.fma(_t68, _t60, -_t74), java.lang.Math.fma(_t80, _t66, java.lang.Math.fma(_t81, _t60, -((java.lang.Math.fma(_t26, _bundle0[7], _t42) - java.lang.Math.fma(_t16, _t27, _t42)) * _t44_inv))), java.lang.Math.fma(_t69, _t61, _t75) + java.lang.Math.fma(_t67, _t65, -_t75), java.lang.Math.fma(_t69, _t68, _t73) + java.lang.Math.fma(_t65, _t62, -_t73), java.lang.Math.fma(_t80, _t65, java.lang.Math.fma(_t81, _t69, -((java.lang.Math.fma(_bundle0[5], _t27, _t43) - java.lang.Math.fma(_t26, _t18, _t43)) * _t44_inv)))};
    }

    /**
     * Part 3 of {@code invertProduct_degenerate_general}, split to fit the inline budget. Shared by
     * 2 identical private paths of {@code invertProduct}; reached only through it.
     */
    private double[] invertProduct_degenerate_general_s437d157a_3_mulAdd(double[] _bundle0, double[] _bundle1) {
        double _t16 = _bundle0[4];
        double _t18 = _bundle0[6];
        double _t26 = _bundle1[0];
        double _t27 = _bundle1[1];
        double _t44_inv = _bundle1[2];
        double _t60 = _bundle1[3];
        double _t61 = _bundle1[4];
        double _t62 = _bundle1[5];
        double _t65 = _bundle1[6];
        double _t66 = _bundle1[7];
        double _t67 = _bundle1[8];
        double _t68 = _bundle1[9];
        double _t69 = _bundle1[10];
        double _t80 = _bundle1[11];
        double _t81 = _bundle1[12];
        double _t42 = -(_t16 * _t27);
        double _t43 = -(_t26 * _t18);
        double _t72 = _t60 * _t61;
        double _t73 = _t65 * _t62;
        double _t74 = _t68 * _t60;
        double _t75 = _t67 * _t65;
        return new double[] {_t66 * _t67 + _t72 + (_t60 * _t61 - _t72), _t66 * _t62 + _t74 + (_t68 * _t60 - _t74), _t80 * _t66 + (_t81 * _t60 - (_t26 * _bundle0[7] + _t42 - (_t16 * _t27 + _t42)) * _t44_inv), _t69 * _t61 + _t75 + (_t67 * _t65 - _t75), _t69 * _t68 + _t73 + (_t65 * _t62 - _t73), _t80 * _t65 + (_t81 * _t69 - (_bundle0[5] * _t27 + _t43 - (_t26 * _t18 + _t43)) * _t44_inv)};
    }

    /**
     * Degenerate-input path of {@code invertProduct}: its methods leave here when the determinant
     * or its reciprocal leaves the normal floating-point range (a singular matrix, one scaled far
     * from 1, NaN); reached only through them.
     */
    private Double2x3 invertProduct_degenerate_identity_fma(Double2x3 other) {
        double _t0 = unitScale(other.m10, other.m11, other.m10);
        double _t1 = unitScale(other.m00, other.m01, other.m00);
        double _t8 = other.m11 * _t0;
        double _t9 = other.m00 * _t1;
        double _t10 = other.m01 * _t1;
        double _t11 = other.m10 * _t0;
        double _t12 = other.m02 * _t1;
        double _t13 = other.m12 * _t0;
        double _t16 = -(_t10 * _t13);
        double _t17 = -(_t12 * _t11);
        double _t18 = detCold(_t9, _t10, _t11, _t8);
        double _t18_inv = 1.0 / _t18;
        return new Double2x3(_t8 * _t1 / _t18, -(_t10 * _t0 * _t18_inv), -((java.lang.Math.fma(_t12, _t8, _t16) - java.lang.Math.fma(_t10, _t13, _t16)) * _t18_inv), -(_t11 * _t1 * _t18_inv), _t9 * _t0 / _t18, -((java.lang.Math.fma(_t9, _t13, _t17) - java.lang.Math.fma(_t12, _t11, _t17)) * _t18_inv), other.properties);
    }

    /**
     * Degenerate-input path of {@code invertProduct}: its methods leave here when the determinant
     * or its reciprocal leaves the normal floating-point range (a singular matrix, one scaled far
     * from 1, NaN); reached only through them.
     */
    private Double2x3 invertProduct_degenerate_identity_mulAdd(Double2x3 other) {
        double _t0 = unitScale(other.m10, other.m11, other.m10);
        double _t1 = unitScale(other.m00, other.m01, other.m00);
        double _t8 = other.m11 * _t0;
        double _t9 = other.m00 * _t1;
        double _t10 = other.m01 * _t1;
        double _t11 = other.m10 * _t0;
        double _t12 = other.m02 * _t1;
        double _t13 = other.m12 * _t0;
        double _t16 = -(_t10 * _t13);
        double _t17 = -(_t12 * _t11);
        double _t18 = detCold(_t9, _t10, _t11, _t8);
        double _t18_inv = 1.0 / _t18;
        return new Double2x3(_t8 * _t1 / _t18, -(_t10 * _t0 * _t18_inv), -((_t12 * _t8 + _t16 - (_t10 * _t13 + _t16)) * _t18_inv), -(_t11 * _t1 * _t18_inv), _t9 * _t0 / _t18, -((_t9 * _t13 + _t17 - (_t12 * _t11 + _t17)) * _t18_inv), other.properties);
    }

    /**
     * Degenerate-input path of {@code invertProduct}: its methods leave here when the determinant
     * or its reciprocal leaves the normal floating-point range (a singular matrix, one scaled far
     * from 1, NaN); reached only through them.
     */
    private Double2x3 invertProduct_degenerate_translation_fma(Double2x3 other) {
        double _t6 = unitScale(other.m10, other.m11, other.m10);
        double _t7 = unitScale(other.m00, other.m01, other.m00);
        double _t14 = other.m11 * _t6;
        double _t15 = other.m00 * _t7;
        double _t16 = other.m01 * _t7;
        double _t17 = other.m10 * _t6;
        double _t18 = other.m02 * _t7;
        double _t19 = other.m12 * _t6;
        double _t28 = detCold(_t15, _t16, _t17, _t14);
        double _t28_inv = 1.0 / _t28;
        double _t33 = _t14 * _t7 / _t28;
        double _t36 = _t15 * _t6 / _t28;
        double _t37 = -(_t16 * _t6 * _t28_inv);
        double _t38 = -(_t17 * _t7 * _t28_inv);
        double[] _m = new double[6];
        _m[0] = _t33;
        _m[0 + 3] = _t38;
        _m[1] = _t37;
        _m[1 + 3] = _t36;
        invertProduct_s427d81db_tail_s3db8c39a_c2_fma(_t37, -this.m12, -this.m02, _t33, _t18, _t14, -(_t16 * _t19), _t16, _t19, _t28_inv, _t38, _t36, _t15, -(_t18 * _t17), _t17, _m);
        return new Double2x3(_m[0], _m[1], _m[2], _m[3], _m[4], _m[5], Joml.BIT_TRANSLATION & other.properties);
    }

    /**
     * Degenerate-input path of {@code invertProduct}: its methods leave here when the determinant
     * or its reciprocal leaves the normal floating-point range (a singular matrix, one scaled far
     * from 1, NaN); reached only through them.
     */
    private Double2x3 invertProduct_degenerate_translation_mulAdd(Double2x3 other) {
        double _t6 = unitScale(other.m10, other.m11, other.m10);
        double _t7 = unitScale(other.m00, other.m01, other.m00);
        double _t14 = other.m11 * _t6;
        double _t15 = other.m00 * _t7;
        double _t16 = other.m01 * _t7;
        double _t17 = other.m10 * _t6;
        double _t18 = other.m02 * _t7;
        double _t19 = other.m12 * _t6;
        double _t28 = detCold(_t15, _t16, _t17, _t14);
        double _t28_inv = 1.0 / _t28;
        double _t33 = _t14 * _t7 / _t28;
        double _t36 = _t15 * _t6 / _t28;
        double _t37 = -(_t16 * _t6 * _t28_inv);
        double _t38 = -(_t17 * _t7 * _t28_inv);
        double[] _m = new double[6];
        _m[0] = _t33;
        _m[0 + 3] = _t38;
        _m[1] = _t37;
        _m[1 + 3] = _t36;
        invertProduct_s427d81db_tail_s3db8c39a_c2_mulAdd(_t37, -this.m12, -this.m02, _t33, _t18, _t14, -(_t16 * _t19), _t16, _t19, _t28_inv, _t38, _t36, _t15, -(_t18 * _t17), _t17, _m);
        return new Double2x3(_m[0], _m[1], _m[2], _m[3], _m[4], _m[5], Joml.BIT_TRANSLATION & other.properties);
    }

    /**
     * Degenerate-input path of {@code invertProduct}: its methods leave here when the determinant
     * or its reciprocal leaves the normal floating-point range (a singular matrix, one scaled far
     * from 1, NaN); reached only through them.
     */
    private Double2x3 invertProduct_degenerate_orthogonal_identity_fma(int _props) {
        double _t0 = unitScale(this.m10, this.m11, this.m10);
        double _t1 = unitScale(this.m00, this.m01, this.m00);
        double _t8 = this.m11 * _t0;
        double _t9 = this.m00 * _t1;
        double _t10 = this.m01 * _t1;
        double _t11 = this.m10 * _t0;
        double _t12 = this.m02 * _t1;
        double _t13 = this.m12 * _t0;
        double _t16 = -(_t10 * _t13);
        double _t17 = -(_t12 * _t11);
        double _t18 = detCold(_t9, _t10, _t11, _t8);
        double _t18_inv = 1.0 / _t18;
        return new Double2x3(_t8 * _t1 / _t18, -(_t10 * _t0 * _t18_inv), -((java.lang.Math.fma(_t12, _t8, _t16) - java.lang.Math.fma(_t10, _t13, _t16)) * _t18_inv), -(_t11 * _t1 * _t18_inv), _t9 * _t0 / _t18, -((java.lang.Math.fma(_t9, _t13, _t17) - java.lang.Math.fma(_t12, _t11, _t17)) * _t18_inv), _props);
    }

    /**
     * Degenerate-input path of {@code invertProduct}: its methods leave here when the determinant
     * or its reciprocal leaves the normal floating-point range (a singular matrix, one scaled far
     * from 1, NaN); reached only through them.
     */
    private Double2x3 invertProduct_degenerate_orthogonal_identity_mulAdd(int _props) {
        double _t0 = unitScale(this.m10, this.m11, this.m10);
        double _t1 = unitScale(this.m00, this.m01, this.m00);
        double _t8 = this.m11 * _t0;
        double _t9 = this.m00 * _t1;
        double _t10 = this.m01 * _t1;
        double _t11 = this.m10 * _t0;
        double _t12 = this.m02 * _t1;
        double _t13 = this.m12 * _t0;
        double _t16 = -(_t10 * _t13);
        double _t17 = -(_t12 * _t11);
        double _t18 = detCold(_t9, _t10, _t11, _t8);
        double _t18_inv = 1.0 / _t18;
        return new Double2x3(_t8 * _t1 / _t18, -(_t10 * _t0 * _t18_inv), -((_t12 * _t8 + _t16 - (_t10 * _t13 + _t16)) * _t18_inv), -(_t11 * _t1 * _t18_inv), _t9 * _t0 / _t18, -((_t9 * _t13 + _t17 - (_t12 * _t11 + _t17)) * _t18_inv), _props);
    }

    /**
     * Degenerate-input path of {@code invertProduct}: its methods leave here when the determinant
     * or its reciprocal leaves the normal floating-point range (a singular matrix, one scaled far
     * from 1, NaN); reached only through them.
     */
    private Double2x3 invertProduct_degenerate_orthogonal_translation_fma(Double2x3 other, int _props) {
        double _t0 = unitScale(this.m10, this.m11, this.m10);
        double _t1 = unitScale(this.m00, this.m01, this.m00);
        double _t8 = this.m11 * _t0;
        double _t9 = this.m00 * _t1;
        double _t10 = this.m01 * _t1;
        double _t11 = this.m10 * _t0;
        double _t12 = this.m02 * _t1;
        double _t13 = this.m12 * _t0;
        double _t16 = -(_t10 * _t13);
        double _t17 = -(_t12 * _t11);
        double _t18 = detCold(_t9, _t10, _t11, _t8);
        double _t18_inv = 1.0 / _t18;
        return new Double2x3(_t8 * _t1 / _t18, -(_t10 * _t0 * _t18_inv), -((java.lang.Math.fma(_t12, _t8, _t16) - java.lang.Math.fma(_t10, _t13, _t16)) * _t18_inv) - other.m02, -(_t11 * _t1 * _t18_inv), _t9 * _t0 / _t18, -((java.lang.Math.fma(_t9, _t13, _t17) - java.lang.Math.fma(_t12, _t11, _t17)) * _t18_inv) - other.m12, _props);
    }

    /**
     * Degenerate-input path of {@code invertProduct}: its methods leave here when the determinant
     * or its reciprocal leaves the normal floating-point range (a singular matrix, one scaled far
     * from 1, NaN); reached only through them.
     */
    private Double2x3 invertProduct_degenerate_orthogonal_translation_mulAdd(Double2x3 other, int _props) {
        double _t0 = unitScale(this.m10, this.m11, this.m10);
        double _t1 = unitScale(this.m00, this.m01, this.m00);
        double _t8 = this.m11 * _t0;
        double _t9 = this.m00 * _t1;
        double _t10 = this.m01 * _t1;
        double _t11 = this.m10 * _t0;
        double _t12 = this.m02 * _t1;
        double _t13 = this.m12 * _t0;
        double _t16 = -(_t10 * _t13);
        double _t17 = -(_t12 * _t11);
        double _t18 = detCold(_t9, _t10, _t11, _t8);
        double _t18_inv = 1.0 / _t18;
        return new Double2x3(_t8 * _t1 / _t18, -(_t10 * _t0 * _t18_inv), -((_t12 * _t8 + _t16 - (_t10 * _t13 + _t16)) * _t18_inv) - other.m02, -(_t11 * _t1 * _t18_inv), _t9 * _t0 / _t18, -((_t9 * _t13 + _t17 - (_t12 * _t11 + _t17)) * _t18_inv) - other.m12, _props);
    }

    /**
     * Degenerate-input path of {@code invertProduct}: its methods leave here when the determinant
     * or its reciprocal leaves the normal floating-point range (a singular matrix, one scaled far
     * from 1, NaN); reached only through them.
     */
    private Double2x3 invertProduct_degenerate_fma(Double2x3 other) {
        int p = this.properties;
        int q = other.properties;
        if (p < Joml.BIT_ORTHOGONAL) {
            if (q < Joml.BIT_TRANSLATION) return invertProduct_degenerate_general_fma(other, Joml.BIT_AFFINE & q);
            if (q >= Joml.BIT_IDENTITY) return invertProduct_degenerate_orthogonal_identity_fma(Joml.BIT_AFFINE & q);
            return invertProduct_degenerate_orthogonal_translation_fma(other, Joml.BIT_AFFINE & q);
        }
        if (p >= Joml.BIT_IDENTITY) {
            if (q < Joml.BIT_TRANSLATION) return invertProduct_degenerate_identity_fma(other);
            if (q >= Joml.BIT_IDENTITY) return new Double2x3(1.0, 0.0, 0.0, 0.0, 1.0, 0.0, other.properties);
            return new Double2x3(1.0, 0.0, -other.m02, 0.0, 1.0, -other.m12, other.properties);
        }
        if (p >= Joml.BIT_TRANSLATION) {
            if (q < Joml.BIT_TRANSLATION) return invertProduct_degenerate_translation_fma(other);
            if (q >= Joml.BIT_IDENTITY) return new Double2x3(1.0, 0.0, -this.m02, 0.0, 1.0, -this.m12, Joml.BIT_TRANSLATION & other.properties);
            return new Double2x3(1.0, 0.0, -other.m02 - this.m02, 0.0, 1.0, -other.m12 - this.m12, Joml.BIT_TRANSLATION & other.properties);
        }
        if (q < Joml.BIT_TRANSLATION) return invertProduct_degenerate_general_fma(other, Joml.BIT_ORTHOGONAL & q);
        if (q >= Joml.BIT_IDENTITY) return invertProduct_degenerate_orthogonal_identity_fma(Joml.BIT_ORTHOGONAL & q);
        return invertProduct_degenerate_orthogonal_translation_fma(other, Joml.BIT_ORTHOGONAL & q);
    }

    /**
     * Degenerate-input path of {@code invertProduct}: its methods leave here when the determinant
     * or its reciprocal leaves the normal floating-point range (a singular matrix, one scaled far
     * from 1, NaN); reached only through them.
     */
    private Double2x3 invertProduct_degenerate_mulAdd(Double2x3 other) {
        int p = this.properties;
        int q = other.properties;
        if (p < Joml.BIT_ORTHOGONAL) {
            if (q < Joml.BIT_TRANSLATION) return invertProduct_degenerate_general_mulAdd(other, Joml.BIT_AFFINE & q);
            if (q >= Joml.BIT_IDENTITY) return invertProduct_degenerate_orthogonal_identity_mulAdd(Joml.BIT_AFFINE & q);
            return invertProduct_degenerate_orthogonal_translation_mulAdd(other, Joml.BIT_AFFINE & q);
        }
        if (p >= Joml.BIT_IDENTITY) {
            if (q < Joml.BIT_TRANSLATION) return invertProduct_degenerate_identity_mulAdd(other);
            if (q >= Joml.BIT_IDENTITY) return new Double2x3(1.0, 0.0, 0.0, 0.0, 1.0, 0.0, other.properties);
            return new Double2x3(1.0, 0.0, -other.m02, 0.0, 1.0, -other.m12, other.properties);
        }
        if (p >= Joml.BIT_TRANSLATION) {
            if (q < Joml.BIT_TRANSLATION) return invertProduct_degenerate_translation_mulAdd(other);
            if (q >= Joml.BIT_IDENTITY) return new Double2x3(1.0, 0.0, -this.m02, 0.0, 1.0, -this.m12, Joml.BIT_TRANSLATION & other.properties);
            return new Double2x3(1.0, 0.0, -other.m02 - this.m02, 0.0, 1.0, -other.m12 - this.m12, Joml.BIT_TRANSLATION & other.properties);
        }
        if (q < Joml.BIT_TRANSLATION) return invertProduct_degenerate_general_mulAdd(other, Joml.BIT_ORTHOGONAL & q);
        if (q >= Joml.BIT_IDENTITY) return invertProduct_degenerate_orthogonal_identity_mulAdd(Joml.BIT_ORTHOGONAL & q);
        return invertProduct_degenerate_orthogonal_translation_mulAdd(other, Joml.BIT_ORTHOGONAL & q);
    }

    /**
     * Degenerate-input path of {@code invertProduct}: its methods leave here when the determinant
     * or its reciprocal leaves the normal floating-point range (a singular matrix, one scaled far
     * from 1, NaN); reached only through them.
     */
    private Double2x3 invertProduct_degenerate_fma(double m00, double m01, double m02, double m10, double m11, double m12) {
        double[] _bundle0 = invertProduct_degenerate_s27b8964e_1(m00, m01, m10, m11);
        double[] _bundle1 = invertProduct_degenerate_s27b8964e_2_fma(m02, m12, _bundle0[0], _bundle0[1], _bundle0[2], _bundle0[3], _bundle0[4], _bundle0[5], _bundle0[6], _bundle0[7]);
        double[] _bundle2 = invertProduct_degenerate_general_s437d157a_3_fma(_bundle0, _bundle1);
        return new Double2x3(_bundle2[0], _bundle2[1], _bundle2[2], _bundle2[3], _bundle2[4], _bundle2[5], Joml.BIT_AFFINE);
    }

    /**
     * Degenerate-input path of {@code invertProduct}: its methods leave here when the determinant
     * or its reciprocal leaves the normal floating-point range (a singular matrix, one scaled far
     * from 1, NaN); reached only through them.
     */
    private Double2x3 invertProduct_degenerate_mulAdd(double m00, double m01, double m02, double m10, double m11, double m12) {
        double[] _bundle0 = invertProduct_degenerate_s27b8964e_1(m00, m01, m10, m11);
        double[] _bundle1 = invertProduct_degenerate_s27b8964e_2_mulAdd(m02, m12, _bundle0[0], _bundle0[1], _bundle0[2], _bundle0[3], _bundle0[4], _bundle0[5], _bundle0[6], _bundle0[7]);
        double[] _bundle2 = invertProduct_degenerate_general_s437d157a_3_mulAdd(_bundle0, _bundle1);
        return new Double2x3(_bundle2[0], _bundle2[1], _bundle2[2], _bundle2[3], _bundle2[4], _bundle2[5], Joml.BIT_AFFINE);
    }

    /** Part 1 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private double[] invertProduct_degenerate_s27b8964e_1(double m00, double m01, double m10, double m11) {
        double _t0 = unitScale(m00, m01, m00);
        double _t1 = unitScale(m10, m11, m10);
        return new double[] {_t0, _t1, unitScale(this.m10, this.m11, this.m10), unitScale(this.m00, this.m01, this.m00), m01 * _t0, m00 * _t0, m10 * _t1, m11 * _t1};
    }

    /** Part 2 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private double[] invertProduct_degenerate_s27b8964e_2_fma(double m02, double m12, double _t0, double _t1, double _t2, double _t3, double _t16, double _t17, double _t18, double _t19) {
        double _t20 = this.m10 * _t2;
        double _t21 = this.m00 * _t3;
        double _t22 = this.m01 * _t3;
        double _t23 = this.m11 * _t2;
        double _t24 = this.m12 * _t2;
        double _t25 = this.m02 * _t3;
        double _t40 = -(_t25 * _t20);
        double _t41 = -(_t22 * _t24);
        double _t44 = detCold(_t17, _t16, _t18, _t19);
        double _t44_inv = 1.0 / _t44;
        double _t45 = detCold(_t21, _t22, _t20, _t23);
        double _t45_inv = 1.0 / _t45;
        return new double[] {m02 * _t0, m12 * _t1, _t44_inv, _t19 * _t0 / _t44, _t23 * _t3 / _t45, _t21 * _t2 / _t45, _t17 * _t1 / _t44, -(_t16 * _t1 * _t44_inv), -(_t20 * _t3 * _t45_inv), -(_t22 * _t2 * _t45_inv), -(_t18 * _t0 * _t44_inv), -((java.lang.Math.fma(_t21, _t24, _t40) - java.lang.Math.fma(_t25, _t20, _t40)) * _t45_inv), -((java.lang.Math.fma(_t25, _t23, _t41) - java.lang.Math.fma(_t22, _t24, _t41)) * _t45_inv)};
    }

    /** Part 2 of {@code invertProduct_degenerate}, split to fit the inline budget; reached only through it. */
    private double[] invertProduct_degenerate_s27b8964e_2_mulAdd(double m02, double m12, double _t0, double _t1, double _t2, double _t3, double _t16, double _t17, double _t18, double _t19) {
        double _t20 = this.m10 * _t2;
        double _t21 = this.m00 * _t3;
        double _t22 = this.m01 * _t3;
        double _t23 = this.m11 * _t2;
        double _t24 = this.m12 * _t2;
        double _t25 = this.m02 * _t3;
        double _t40 = -(_t25 * _t20);
        double _t41 = -(_t22 * _t24);
        double _t44 = detCold(_t17, _t16, _t18, _t19);
        double _t44_inv = 1.0 / _t44;
        double _t45 = detCold(_t21, _t22, _t20, _t23);
        double _t45_inv = 1.0 / _t45;
        return new double[] {m02 * _t0, m12 * _t1, _t44_inv, _t19 * _t0 / _t44, _t23 * _t3 / _t45, _t21 * _t2 / _t45, _t17 * _t1 / _t44, -(_t16 * _t1 * _t44_inv), -(_t20 * _t3 * _t45_inv), -(_t22 * _t2 * _t45_inv), -(_t18 * _t0 * _t44_inv), -((_t21 * _t24 + _t40 - (_t25 * _t20 + _t40)) * _t45_inv), -((_t25 * _t23 + _t41 - (_t22 * _t24 + _t41)) * _t45_inv)};
    }

    /**
     * Private body of {@code transpose}, specialized by runtime matrix properties; reached only
     * through the public {@code transpose} dispatcher.
     */
    private Double3x2 transpose_identity() {
        return new Double3x2(1.0, 0.0, 0.0, 1.0, 0.0, 0.0, Joml.BIT_IDENTITY);
    }

    /**
     * Private body of {@code transpose}, specialized by runtime matrix properties; reached only
     * through the public {@code transpose} dispatcher.
     */
    private Double3x2 transpose_translation() {
        return new Double3x2(1.0, 0.0, 0.0, 1.0, this.m02, this.m12, 0);
    }

    /**
     * Private body of {@code transpose}, specialized by runtime matrix properties; reached only
     * through the public {@code transpose} dispatcher.
     */
    private Double3x2 transpose_general() {
        return new Double3x2(this.m00, this.m10, this.m01, this.m11, this.m02, this.m12, 0);
    }

    /**
     * Transpose this matrix, returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return the resulting matrix
     */
    public Double3x2 transpose() {
        int p = this.properties;
        if (p < Joml.BIT_TRANSLATION) return transpose_general();
        if (p >= Joml.BIT_IDENTITY) return transpose_identity();
        return transpose_translation();
    }

    /**
     * Add {@code other} to this matrix, returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the matrix to add
     * @return the resulting matrix
     */
    public Double2x3 add(Double2x3 other) {
        return new Double2x3(other.m00 + this.m00, other.m01 + this.m01, other.m02 + this.m02, other.m10 + this.m10, other.m11 + this.m11, other.m12 + this.m12, Joml.BIT_AFFINE & other.properties);
    }

    /**
     * Add ({@code m00}, {@code m01}, {@code m02}, {@code m10}, {@code m11}, {@code m12}) to this
     * matrix, returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m02 the element in row 0, column 2 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @return the resulting matrix
     */
    public Double2x3 add(double m00, double m01, double m02, double m10, double m11, double m12) {
        return new Double2x3(m00 + this.m00, m01 + this.m01, m02 + this.m02, m10 + this.m10, m11 + this.m11, m12 + this.m12, Joml.BIT_AFFINE);
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties. Shared by the
     * identical private paths of {@code mul}, {@code preMul} and {@code preScale}; reached only
     * through them.
     */
    private Double2x3 mul_identity(double scalar) {
        return new Double2x3(scalar, 0.0, 0.0, 0.0, scalar, 0.0, Joml.BIT_AFFINE);
    }

    /**
     * Multiply each component of this matrix by {@code scalar}, returning the result as a value.
     * <p>
     * Only the stored elements take part: the implicit last row {@code (0, 0, 1)} stays as it is,
     * so the result is still affine.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param scalar the factor to multiply each component by
     * @return the resulting matrix
     */
    public Double2x3 mul(double scalar) {
        int p = this.properties;
        if (p < Joml.BIT_TRANSLATION) return (org.joml2.internal.FmaSwitch.ON ? new Double2x3(scalar * this.m00, scalar * this.m01, scalar * this.m02, scalar * this.m10, scalar * this.m11, scalar * this.m12, Joml.BIT_AFFINE) : new Double2x3(scalar * this.m00, scalar * this.m01, scalar * this.m02, scalar * this.m10, scalar * this.m11, scalar * this.m12, Joml.BIT_AFFINE));
        if (p >= Joml.BIT_IDENTITY) return mul_identity(scalar);
        return (org.joml2.internal.FmaSwitch.ON ? new Double2x3(scalar, 0.0, scalar * this.m02, 0.0, scalar, scalar * this.m12, Joml.BIT_AFFINE) : new Double2x3(scalar, 0.0, scalar * this.m02, 0.0, scalar, scalar * this.m12, Joml.BIT_AFFINE));
    }

    /**
     * Negate this matrix, returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return the resulting matrix
     */
    public Double2x3 negate() {
        return new Double2x3(-this.m00, -this.m01, -this.m02, -this.m10, -this.m11, -this.m12, Joml.BIT_AFFINE);
    }

    /**
     * Subtract {@code other} from this matrix, returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the matrix to subtract
     * @return the resulting matrix
     */
    public Double2x3 sub(Double2x3 other) {
        return new Double2x3(this.m00 - other.m00, this.m01 - other.m01, this.m02 - other.m02, this.m10 - other.m10, this.m11 - other.m11, this.m12 - other.m12, Joml.BIT_AFFINE & other.properties);
    }

    /**
     * Subtract ({@code m00}, {@code m01}, {@code m02}, {@code m10}, {@code m11}, {@code m12}) from
     * this matrix, returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m02 the element in row 0, column 2 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @return the resulting matrix
     */
    public Double2x3 sub(double m00, double m01, double m02, double m10, double m11, double m12) {
        return new Double2x3(this.m00 - m00, this.m01 - m01, this.m02 - m02, this.m10 - m10, this.m11 - m11, this.m12 - m12, Joml.BIT_AFFINE);
    }

    /**
     * Replace the translation of this matrix, keeping every other element.
     * <p>
     * Only the first two elements of the last column change, so a square matrix keeps the
     * projective element that sits below them. Unlike {@code translate}, this replaces the
     * translation instead of composing a translation onto the existing transformation.
     * <p>
     * The result is returned as a value; {@code this} is not modified.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param t the translation offsets
     * @return the resulting matrix
     */
    public Double2x3 withTranslation(Double2 t) {
        double tX = t.x();
        double tY = t.y();
        int p = this.properties;
        if (p < Joml.BIT_ORTHOGONAL) return new Double2x3(this.m00, this.m01, tX, this.m10, this.m11, tY, Joml.BIT_AFFINE);
        if (p >= Joml.BIT_TRANSLATION) return new Double2x3(1.0, 0.0, tX, 0.0, 1.0, tY, Joml.BIT_TRANSLATION);
        return new Double2x3(this.m00, this.m01, tX, this.m10, this.m11, tY, Joml.BIT_ORTHOGONAL);
    }

    /**
     * Replace the translation of this matrix, keeping every other element.
     * <p>
     * Only the first two elements of the last column change, so a square matrix keeps the
     * projective element that sits below them. Unlike {@code translate}, this replaces the
     * translation instead of composing a translation onto the existing transformation.
     * <p>
     * The result is returned as a value; {@code this} is not modified.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param tX the {@code x} component of the translation offsets {@code (tX, tY)}
     * @param tY the {@code y} component of the translation offsets {@code (tX, tY)}
     * @return the resulting matrix
     */
    public Double2x3 withTranslation(double tX, double tY) {
        int p = this.properties;
        if (p < Joml.BIT_ORTHOGONAL) return new Double2x3(this.m00, this.m01, tX, this.m10, this.m11, tY, Joml.BIT_AFFINE);
        if (p >= Joml.BIT_TRANSLATION) return new Double2x3(1.0, 0.0, tX, 0.0, 1.0, tY, Joml.BIT_TRANSLATION);
        return new Double2x3(this.m00, this.m01, tX, this.m10, this.m11, tY, Joml.BIT_ORTHOGONAL);
    }

    /**
     * Convert this matrix to {@code float} precision, returning the result as a new instance.
     * <p>
     * The conversion may lose precision or range.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return a new {@code Float2x3} holding the result
     */
    public Float2x3 toFloat() {
        return new Float2x3((float) (this.m00), (float) (this.m01), (float) (this.m02), (float) (this.m10), (float) (this.m11), (float) (this.m12), this.properties);
    }

    /**
     * Private body of {@code to2x2}, specialized by runtime matrix properties; reached only through
     * the public {@code to2x2} dispatcher.
     */
    private Double2x2 to2x2_general() {
        return new Double2x2(this.m00, this.m01, this.m10, this.m11, 0);
    }

    /**
     * Extract the upper-left 2x2 linear block of this matrix (dropping the translation column),
     * returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return the resulting matrix
     */
    public Double2x2 to2x2() {
        if (this.properties >= Joml.BIT_TRANSLATION) return new Double2x2(1.0, 0.0, 0.0, 1.0, Joml.BIT_IDENTITY);
        return to2x2_general();
    }

    /**
     * Extend this matrix to a 3x3 matrix, filling the missing cells with identity, returning the
     * result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return the resulting matrix
     */
    public Double3x3 to3x3() {
        int p = this.properties;
        if (p < Joml.BIT_ORTHOGONAL) return new Double3x3(this.m00, this.m01, this.m02, this.m10, this.m11, this.m12, 0.0, 0.0, 1.0, Joml.BIT_AFFINE);
        if (p >= Joml.BIT_IDENTITY) return new Double3x3(1.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0, 0.0, 1.0, Joml.BIT_IDENTITY);
        if (p >= Joml.BIT_TRANSLATION) return new Double3x3(1.0, 0.0, this.m02, 0.0, 1.0, this.m12, 0.0, 0.0, 1.0, Joml.BIT_TRANSLATION);
        return new Double3x3(this.m00, this.m01, this.m02, this.m10, this.m11, this.m12, 0.0, 0.0, 1.0, Joml.BIT_ORTHOGONAL);
    }

    /**
     * Create an identity matrix.
     * <p>
     * Valid input: the method reads no input.
     *
     * @return the resulting matrix
     */
    public static Double2x3 makeIdentity() {
        return new Double2x3(1.0, 0.0, 0.0, 0.0, 1.0, 0.0, Joml.BIT_IDENTITY);
    }

    /**
     * Linearly interpolate between this matrix and {@code other} using the interpolation factor
     * {@code t}, returning the result as a value.
     * <p>
     * The interpolation starts at this matrix (interpolation factor {@code 0}) and ends at
     * {@code other} (interpolation factor {@code 1}). Each linearly interpolated component is
     * {@code this + (other - this) * t}, as in JOML and glMatrix: monotone in {@code t} and exact
     * at {@code 0}, but at {@code 1} exact only up to the rounding of {@code other - this}, which
     * shows when this component is much larger in magnitude than the other one (1e17 towards 1 ends
     * at 0).
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the matrix to interpolate towards
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @return the resulting matrix
     */
    public Double2x3 lerp(Double2x3 other, double t) {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new Double2x3(java.lang.Math.fma(t, other.m00 - this.m00, this.m00), java.lang.Math.fma(t, other.m01 - this.m01, this.m01), java.lang.Math.fma(t, other.m02 - this.m02, this.m02), java.lang.Math.fma(t, other.m10 - this.m10, this.m10), java.lang.Math.fma(t, other.m11 - this.m11, this.m11), java.lang.Math.fma(t, other.m12 - this.m12, this.m12), ((Joml.UNIQUE_IDENTITY | Joml.UNIQUE_TRANSLATION | Joml.UNIQUE_AFFINE) & this.properties & other.properties) | ((Joml.UNIQUE_TRANSLATION & this.properties & other.properties) >> 1));
        } else {
            return new Double2x3(t * (other.m00 - this.m00) + this.m00, t * (other.m01 - this.m01) + this.m01, t * (other.m02 - this.m02) + this.m02, t * (other.m10 - this.m10) + this.m10, t * (other.m11 - this.m11) + this.m11, t * (other.m12 - this.m12) + this.m12, ((Joml.UNIQUE_IDENTITY | Joml.UNIQUE_TRANSLATION | Joml.UNIQUE_AFFINE) & this.properties & other.properties) | ((Joml.UNIQUE_TRANSLATION & this.properties & other.properties) >> 1));
        }
    }

    /**
     * Linearly interpolate between this matrix and ({@code m00}, {@code m01}, {@code m02},
     * {@code m10}, {@code m11}, {@code m12}) using the interpolation factor {@code t}, returning
     * the result as a value.
     * <p>
     * The interpolation starts at this matrix (interpolation factor {@code 0}) and ends at
     * ({@code m00}, {@code m01}, {@code m02}, {@code m10}, {@code m11}, {@code m12}) (interpolation
     * factor {@code 1}). Each linearly interpolated component is {@code this + (other - this) * t},
     * as in JOML and glMatrix: monotone in {@code t} and exact at {@code 0}, but at {@code 1} exact
     * only up to the rounding of {@code other - this}, which shows when this component is much
     * larger in magnitude than the other one (1e17 towards 1 ends at 0).
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m02 the element in row 0, column 2 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @return the resulting matrix
     */
    public Double2x3 lerp(double m00, double m01, double m02, double m10, double m11, double m12, double t) {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new Double2x3(java.lang.Math.fma(t, m00 - this.m00, this.m00), java.lang.Math.fma(t, m01 - this.m01, this.m01), java.lang.Math.fma(t, m02 - this.m02, this.m02), java.lang.Math.fma(t, m10 - this.m10, this.m10), java.lang.Math.fma(t, m11 - this.m11, this.m11), java.lang.Math.fma(t, m12 - this.m12, this.m12), Joml.BIT_AFFINE);
        } else {
            return new Double2x3(t * (m00 - this.m00) + this.m00, t * (m01 - this.m01) + this.m01, t * (m02 - this.m02) + this.m02, t * (m10 - this.m10) + this.m10, t * (m11 - this.m11) + this.m11, t * (m12 - this.m12) + this.m12, Joml.BIT_AFFINE);
        }
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Double2x3 mul_general_fma(Double2x3 right) {
        return new Double2x3(java.lang.Math.fma(right.m00, this.m00, right.m10 * this.m01), java.lang.Math.fma(right.m01, this.m00, right.m11 * this.m01), java.lang.Math.fma(right.m02, this.m00, java.lang.Math.fma(right.m12, this.m01, this.m02)), java.lang.Math.fma(right.m00, this.m10, right.m10 * this.m11), java.lang.Math.fma(right.m01, this.m10, right.m11 * this.m11), java.lang.Math.fma(right.m02, this.m10, java.lang.Math.fma(right.m12, this.m11, this.m12)), Joml.BIT_AFFINE & right.properties);
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Double2x3 mul_general_mulAdd(Double2x3 right) {
        return new Double2x3(right.m00 * this.m00 + right.m10 * this.m01, right.m01 * this.m00 + right.m11 * this.m01, right.m02 * this.m00 + (right.m12 * this.m01 + this.m02), right.m00 * this.m10 + right.m10 * this.m11, right.m01 * this.m10 + right.m11 * this.m11, right.m02 * this.m10 + (right.m12 * this.m11 + this.m12), Joml.BIT_AFFINE & right.properties);
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties. Shared by the
     * identical private paths of {@code mul} and {@code preScale}; reached only through them.
     */
    private Double2x3 mul_translation_fma(Double2x3 right) {
        return new Double2x3(right.m00, right.m01, right.m02 + this.m02, right.m10, right.m11, right.m12 + this.m12, Joml.BIT_TRANSLATION & right.properties);
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Double2x3 mul_orthogonal_fma(Double2x3 right) {
        return new Double2x3(java.lang.Math.fma(right.m00, this.m11, right.m10 * -this.m10), java.lang.Math.fma(right.m01, this.m11, right.m11 * -this.m10), java.lang.Math.fma(right.m12, -this.m10, java.lang.Math.fma(right.m02, this.m11, this.m02)), java.lang.Math.fma(right.m00, this.m10, right.m10 * this.m11), java.lang.Math.fma(right.m01, this.m10, right.m11 * this.m11), java.lang.Math.fma(right.m02, this.m10, java.lang.Math.fma(right.m12, this.m11, this.m12)), Joml.BIT_ORTHOGONAL & right.properties);
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Double2x3 mul_orthogonal_mulAdd(Double2x3 right) {
        return new Double2x3(right.m00 * this.m11 - right.m10 * this.m10, right.m01 * this.m11 - right.m11 * this.m10, right.m02 * this.m11 + this.m02 - right.m12 * this.m10, right.m00 * this.m10 + right.m10 * this.m11, right.m01 * this.m10 + right.m11 * this.m11, right.m02 * this.m10 + (right.m12 * this.m11 + this.m12), Joml.BIT_ORTHOGONAL & right.properties);
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Double2x3 mul_orthogonal_translation_fma(Double2x3 right, int _props) {
        return new Double2x3(this.m00, this.m01, java.lang.Math.fma(right.m02, this.m00, java.lang.Math.fma(right.m12, this.m01, this.m02)), this.m10, this.m11, java.lang.Math.fma(right.m02, this.m10, java.lang.Math.fma(right.m12, this.m11, this.m12)), _props);
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Double2x3 mul_orthogonal_translation_mulAdd(Double2x3 right, int _props) {
        return new Double2x3(this.m00, this.m01, right.m02 * this.m00 + (right.m12 * this.m01 + this.m02), this.m10, this.m11, right.m02 * this.m10 + (right.m12 * this.m11 + this.m12), _props);
    }

    /**
     * Multiply this matrix by {@code right}, returning the result as a value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code R} the operand, then the new matrix will be
     * {@code M * R}. So when transforming a vector {@code v} with the new matrix by using
     * {@code M * R * v}, the transformation of the operand will be applied first.
     * <p>
     * Both operands are identity-extended to this matrix's square size for the multiplication, and
     * the product is projected back onto this shape.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param right the right operand
     * @return the resulting matrix
     */
    public Double2x3 mul(Double2x3 right) {
        if (org.joml2.internal.FmaSwitch.ON) {
            int p = this.properties;
            int q = right.properties;
            if (q >= Joml.BIT_IDENTITY) return this;
            if (p < Joml.BIT_ORTHOGONAL) {
                if (q >= Joml.BIT_TRANSLATION) return mul_orthogonal_translation_fma(right, Joml.BIT_AFFINE & q);
                return mul_general_fma(right);
            }
            if (p >= Joml.BIT_IDENTITY) return right;
            if (p >= Joml.BIT_TRANSLATION) {
                if (q >= Joml.BIT_TRANSLATION) return new Double2x3(1.0, 0.0, right.m02 + this.m02, 0.0, 1.0, right.m12 + this.m12, Joml.BIT_TRANSLATION & right.properties);
                return mul_translation_fma(right);
            }
            if (q >= Joml.BIT_TRANSLATION) return mul_orthogonal_translation_fma(right, Joml.BIT_ORTHOGONAL & q);
            return mul_orthogonal_fma(right);
        } else {
            int p = this.properties;
            int q = right.properties;
            if (q >= Joml.BIT_IDENTITY) return this;
            if (p < Joml.BIT_ORTHOGONAL) {
                if (q >= Joml.BIT_TRANSLATION) return mul_orthogonal_translation_mulAdd(right, Joml.BIT_AFFINE & q);
                return mul_general_mulAdd(right);
            }
            if (p >= Joml.BIT_IDENTITY) return right;
            if (p >= Joml.BIT_TRANSLATION) {
                if (q >= Joml.BIT_TRANSLATION) return new Double2x3(1.0, 0.0, right.m02 + this.m02, 0.0, 1.0, right.m12 + this.m12, Joml.BIT_TRANSLATION & right.properties);
                return new Double2x3(right.m00, right.m01, right.m02 + this.m02, right.m10, right.m11, right.m12 + this.m12, Joml.BIT_TRANSLATION & right.properties);
            }
            if (q >= Joml.BIT_TRANSLATION) return mul_orthogonal_translation_mulAdd(right, Joml.BIT_ORTHOGONAL & q);
            return mul_orthogonal_mulAdd(right);
        }
    }

    /**
     * Multiply this matrix by ({@code m00}, {@code m01}, {@code m02}, {@code m10}, {@code m11},
     * {@code m12}), returning the result as a value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code R} the operand, then the new matrix will be
     * {@code M * R}. So when transforming a vector {@code v} with the new matrix by using
     * {@code M * R * v}, the transformation of the operand will be applied first.
     * <p>
     * Both operands are identity-extended to this matrix's square size for the multiplication, and
     * the product is projected back onto this shape.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m02 the element in row 0, column 2 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @return the resulting matrix
     */
    public Double2x3 mul(double m00, double m01, double m02, double m10, double m11, double m12) {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new Double2x3(java.lang.Math.fma(m00, this.m00, m10 * this.m01), java.lang.Math.fma(m01, this.m00, m11 * this.m01), java.lang.Math.fma(m02, this.m00, java.lang.Math.fma(m12, this.m01, this.m02)), java.lang.Math.fma(m00, this.m10, m10 * this.m11), java.lang.Math.fma(m01, this.m10, m11 * this.m11), java.lang.Math.fma(m02, this.m10, java.lang.Math.fma(m12, this.m11, this.m12)), Joml.BIT_AFFINE);
        } else {
            return new Double2x3(m00 * this.m00 + m10 * this.m01, m01 * this.m00 + m11 * this.m01, m02 * this.m00 + (m12 * this.m01 + this.m02), m00 * this.m10 + m10 * this.m11, m01 * this.m10 + m11 * this.m11, m02 * this.m10 + (m12 * this.m11 + this.m12), Joml.BIT_AFFINE);
        }
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Double2x3 mul_orthogonal_fma(Double2x2 right) {
        double _right_m00 = right.m00();
        double _right_m10 = right.m10();
        double _right_m01 = right.m01();
        double _right_m11 = right.m11();
        return new Double2x3(java.lang.Math.fma(_right_m00, this.m11, _right_m10 * -this.m10), java.lang.Math.fma(_right_m01, this.m11, _right_m11 * -this.m10), this.m02, java.lang.Math.fma(_right_m00, this.m10, _right_m10 * this.m11), java.lang.Math.fma(_right_m01, this.m10, _right_m11 * this.m11), this.m12, (right.properties() & Joml.UNIQUE_IDENTITY) != 0 ? Joml.BIT_ORTHOGONAL : Joml.BIT_AFFINE);
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Double2x3 mul_orthogonal_mulAdd(Double2x2 right) {
        double _right_m00 = right.m00();
        double _right_m10 = right.m10();
        double _right_m01 = right.m01();
        double _right_m11 = right.m11();
        return new Double2x3(_right_m00 * this.m11 - _right_m10 * this.m10, _right_m01 * this.m11 - _right_m11 * this.m10, this.m02, _right_m00 * this.m10 + _right_m10 * this.m11, _right_m01 * this.m10 + _right_m11 * this.m11, this.m12, (right.properties() & Joml.UNIQUE_IDENTITY) != 0 ? Joml.BIT_ORTHOGONAL : Joml.BIT_AFFINE);
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Double2x3 mul_general_fma(Double2x2 right) {
        double _right_m00 = right.m00();
        double _right_m10 = right.m10();
        double _right_m01 = right.m01();
        double _right_m11 = right.m11();
        return new Double2x3(java.lang.Math.fma(_right_m00, this.m00, _right_m10 * this.m01), java.lang.Math.fma(_right_m01, this.m00, _right_m11 * this.m01), this.m02, java.lang.Math.fma(_right_m00, this.m10, _right_m10 * this.m11), java.lang.Math.fma(_right_m01, this.m10, _right_m11 * this.m11), this.m12, Joml.BIT_AFFINE);
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Double2x3 mul_general_mulAdd(Double2x2 right) {
        double _right_m00 = right.m00();
        double _right_m10 = right.m10();
        double _right_m01 = right.m01();
        double _right_m11 = right.m11();
        return new Double2x3(_right_m00 * this.m00 + _right_m10 * this.m01, _right_m01 * this.m00 + _right_m11 * this.m01, this.m02, _right_m00 * this.m10 + _right_m10 * this.m11, _right_m01 * this.m10 + _right_m11 * this.m11, this.m12, Joml.BIT_AFFINE);
    }

    /**
     * Multiply this matrix by {@code right}, returning the result as a value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code R} the operand, then the new matrix will be
     * {@code M * R}. So when transforming a vector {@code v} with the new matrix by using
     * {@code M * R * v}, the transformation of the operand will be applied first.
     * <p>
     * The operand is identity-extended to this matrix's square size before the multiplication, and
     * the product is projected back onto this shape.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param right the right operand
     * @return the resulting matrix
     */
    public Double2x3 mul(Double2x2 right) {
        int p = this.properties;
        if (p < Joml.BIT_ORTHOGONAL) return (org.joml2.internal.FmaSwitch.ON ? mul_general_fma(right) : mul_general_mulAdd(right));
        if (p >= Joml.BIT_IDENTITY) return new Double2x3(right.m00(), right.m01(), 0.0, right.m10(), right.m11(), 0.0, (right.properties() & Joml.UNIQUE_IDENTITY) != 0 ? Joml.BIT_IDENTITY : Joml.BIT_AFFINE);
        if (p >= Joml.BIT_TRANSLATION) return (org.joml2.internal.FmaSwitch.ON ? new Double2x3(right.m00(), right.m01(), this.m02, right.m10(), right.m11(), this.m12, (right.properties() & Joml.UNIQUE_IDENTITY) != 0 ? Joml.BIT_TRANSLATION : Joml.BIT_AFFINE) : new Double2x3(right.m00(), right.m01(), this.m02, right.m10(), right.m11(), this.m12, (right.properties() & Joml.UNIQUE_IDENTITY) != 0 ? Joml.BIT_TRANSLATION : Joml.BIT_AFFINE));
        return (org.joml2.internal.FmaSwitch.ON ? mul_orthogonal_fma(right) : mul_orthogonal_mulAdd(right));
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Double3x3 mul_general_fma(Double3x3 right) {
        double _right_m20 = right.m20();
        double _right_m00 = right.m00();
        double _right_m10 = right.m10();
        double _right_m21 = right.m21();
        double _right_m01 = right.m01();
        double _right_m11 = right.m11();
        double _right_m22 = right.m22();
        double _right_m02 = right.m02();
        double _right_m12 = right.m12();
        return new Double3x3(java.lang.Math.fma(_right_m20, this.m02, java.lang.Math.fma(_right_m00, this.m00, _right_m10 * this.m01)), java.lang.Math.fma(_right_m21, this.m02, java.lang.Math.fma(_right_m01, this.m00, _right_m11 * this.m01)), java.lang.Math.fma(_right_m22, this.m02, java.lang.Math.fma(_right_m02, this.m00, _right_m12 * this.m01)), java.lang.Math.fma(_right_m20, this.m12, java.lang.Math.fma(_right_m00, this.m10, _right_m10 * this.m11)), java.lang.Math.fma(_right_m21, this.m12, java.lang.Math.fma(_right_m01, this.m10, _right_m11 * this.m11)), java.lang.Math.fma(_right_m22, this.m12, java.lang.Math.fma(_right_m02, this.m10, _right_m12 * this.m11)), _right_m20, _right_m21, _right_m22, 0);
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Double3x3 mul_general_mulAdd(Double3x3 right) {
        double _right_m20 = right.m20();
        double _right_m00 = right.m00();
        double _right_m10 = right.m10();
        double _right_m21 = right.m21();
        double _right_m01 = right.m01();
        double _right_m11 = right.m11();
        double _right_m22 = right.m22();
        double _right_m02 = right.m02();
        double _right_m12 = right.m12();
        return new Double3x3(_right_m20 * this.m02 + (_right_m00 * this.m00 + _right_m10 * this.m01), _right_m21 * this.m02 + (_right_m01 * this.m00 + _right_m11 * this.m01), _right_m22 * this.m02 + (_right_m02 * this.m00 + _right_m12 * this.m01), _right_m20 * this.m12 + (_right_m00 * this.m10 + _right_m10 * this.m11), _right_m21 * this.m12 + (_right_m01 * this.m10 + _right_m11 * this.m11), _right_m22 * this.m12 + (_right_m02 * this.m10 + _right_m12 * this.m11), _right_m20, _right_m21, _right_m22, 0);
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties. Shared by the
     * identical private paths of {@code mul} and {@code preScale}; reached only through them.
     */
    private Double3x3 mul_translation_fma(Double3x3 right) {
        double _right_m20 = right.m20();
        double _right_m21 = right.m21();
        double _right_m22 = right.m22();
        return new Double3x3(java.lang.Math.fma(_right_m20, this.m02, right.m00()), java.lang.Math.fma(_right_m21, this.m02, right.m01()), java.lang.Math.fma(_right_m22, this.m02, right.m02()), java.lang.Math.fma(_right_m20, this.m12, right.m10()), java.lang.Math.fma(_right_m21, this.m12, right.m11()), java.lang.Math.fma(_right_m22, this.m12, right.m12()), _right_m20, _right_m21, _right_m22, Joml.BIT_TRANSLATION & right.properties());
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties. Shared by the
     * identical private paths of {@code mul} and {@code preScale}; reached only through them.
     */
    private Double3x3 mul_translation_mulAdd(Double3x3 right) {
        double _right_m20 = right.m20();
        double _right_m21 = right.m21();
        double _right_m22 = right.m22();
        return new Double3x3(_right_m20 * this.m02 + right.m00(), _right_m21 * this.m02 + right.m01(), _right_m22 * this.m02 + right.m02(), _right_m20 * this.m12 + right.m10(), _right_m21 * this.m12 + right.m11(), _right_m22 * this.m12 + right.m12(), _right_m20, _right_m21, _right_m22, Joml.BIT_TRANSLATION & right.properties());
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Double3x3 mul_orthogonal_fma(Double3x3 right) {
        double _right_m20 = right.m20();
        double _right_m00 = right.m00();
        double _right_m10 = right.m10();
        double _right_m21 = right.m21();
        double _right_m01 = right.m01();
        double _right_m11 = right.m11();
        double _right_m22 = right.m22();
        double _right_m02 = right.m02();
        double _right_m12 = right.m12();
        return new Double3x3(java.lang.Math.fma(_right_m20, this.m02, java.lang.Math.fma(_right_m00, this.m11, _right_m10 * -this.m10)), java.lang.Math.fma(_right_m21, this.m02, java.lang.Math.fma(_right_m01, this.m11, _right_m11 * -this.m10)), java.lang.Math.fma(_right_m22, this.m02, java.lang.Math.fma(_right_m02, this.m11, _right_m12 * -this.m10)), java.lang.Math.fma(_right_m20, this.m12, java.lang.Math.fma(_right_m00, this.m10, _right_m10 * this.m11)), java.lang.Math.fma(_right_m21, this.m12, java.lang.Math.fma(_right_m01, this.m10, _right_m11 * this.m11)), java.lang.Math.fma(_right_m22, this.m12, java.lang.Math.fma(_right_m02, this.m10, _right_m12 * this.m11)), _right_m20, _right_m21, _right_m22, Joml.BIT_ORTHOGONAL & right.properties());
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Double3x3 mul_orthogonal_mulAdd(Double3x3 right) {
        double _right_m20 = right.m20();
        double _right_m00 = right.m00();
        double _right_m10 = right.m10();
        double _right_m21 = right.m21();
        double _right_m01 = right.m01();
        double _right_m11 = right.m11();
        double _right_m22 = right.m22();
        double _right_m02 = right.m02();
        double _right_m12 = right.m12();
        return new Double3x3(_right_m20 * this.m02 + (_right_m00 * this.m11 - _right_m10 * this.m10), _right_m21 * this.m02 + (_right_m01 * this.m11 - _right_m11 * this.m10), _right_m22 * this.m02 + (_right_m02 * this.m11 - _right_m12 * this.m10), _right_m20 * this.m12 + (_right_m00 * this.m10 + _right_m10 * this.m11), _right_m21 * this.m12 + (_right_m01 * this.m10 + _right_m11 * this.m11), _right_m22 * this.m12 + (_right_m02 * this.m10 + _right_m12 * this.m11), _right_m20, _right_m21, _right_m22, Joml.BIT_ORTHOGONAL & right.properties());
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Double3x3 mul_orthogonal_translation_fma(Double3x3 right, int _props) {
        double _right_m02 = right.m02();
        double _right_m12 = right.m12();
        return new Double3x3(this.m00, this.m01, java.lang.Math.fma(_right_m02, this.m00, java.lang.Math.fma(_right_m12, this.m01, this.m02)), this.m10, this.m11, java.lang.Math.fma(_right_m02, this.m10, java.lang.Math.fma(_right_m12, this.m11, this.m12)), 0.0, 0.0, 1.0, _props);
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Double3x3 mul_orthogonal_translation_mulAdd(Double3x3 right, int _props) {
        double _right_m02 = right.m02();
        double _right_m12 = right.m12();
        return new Double3x3(this.m00, this.m01, _right_m02 * this.m00 + (_right_m12 * this.m01 + this.m02), this.m10, this.m11, _right_m02 * this.m10 + (_right_m12 * this.m11 + this.m12), 0.0, 0.0, 1.0, _props);
    }

    /**
     * Multiply this matrix by the given matrix, returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param right the right operand
     * @return the resulting matrix
     */
    public Double3x3 mul(Double3x3 right) {
        if (!org.joml2.internal.FmaSwitch.ON) return mul_mulAdd(right);
        int p = this.properties;
        int _right_properties = right.properties();
        if (p < Joml.BIT_ORTHOGONAL) {
            if (_right_properties < Joml.BIT_TRANSLATION) return mul_general_fma(right);
            if (_right_properties >= Joml.BIT_IDENTITY) return new Double3x3(this.m00, this.m01, this.m02, this.m10, this.m11, this.m12, 0.0, 0.0, 1.0, Joml.BIT_AFFINE & _right_properties);
            return mul_orthogonal_translation_fma(right, Joml.BIT_AFFINE & _right_properties);
        }
        if (p >= Joml.BIT_IDENTITY) return right;
        if (p >= Joml.BIT_TRANSLATION) {
            if (_right_properties < Joml.BIT_TRANSLATION) return mul_translation_fma(right);
            if (_right_properties >= Joml.BIT_IDENTITY) return new Double3x3(1.0, 0.0, this.m02, 0.0, 1.0, this.m12, 0.0, 0.0, 1.0, Joml.BIT_TRANSLATION & _right_properties);
            return new Double3x3(1.0, 0.0, right.m02() + this.m02, 0.0, 1.0, right.m12() + this.m12, 0.0, 0.0, 1.0, Joml.BIT_TRANSLATION & right.properties());
        }
        if (_right_properties < Joml.BIT_TRANSLATION) return mul_orthogonal_fma(right);
        if (_right_properties >= Joml.BIT_IDENTITY) return new Double3x3(this.m00, this.m01, this.m02, this.m10, this.m11, this.m12, 0.0, 0.0, 1.0, Joml.BIT_ORTHOGONAL & _right_properties);
        return mul_orthogonal_translation_fma(right, Joml.BIT_ORTHOGONAL & _right_properties);
    }

    /** {@code mul} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3x3 mul_mulAdd(Double3x3 right) {
        int p = this.properties;
        int _right_properties = right.properties();
        if (p < Joml.BIT_ORTHOGONAL) {
            if (_right_properties < Joml.BIT_TRANSLATION) return mul_general_mulAdd(right);
            if (_right_properties >= Joml.BIT_IDENTITY) return new Double3x3(this.m00, this.m01, this.m02, this.m10, this.m11, this.m12, 0.0, 0.0, 1.0, Joml.BIT_AFFINE & _right_properties);
            return mul_orthogonal_translation_mulAdd(right, Joml.BIT_AFFINE & _right_properties);
        }
        if (p >= Joml.BIT_IDENTITY) return right;
        if (p >= Joml.BIT_TRANSLATION) {
            if (_right_properties < Joml.BIT_TRANSLATION) return mul_translation_mulAdd(right);
            if (_right_properties >= Joml.BIT_IDENTITY) return new Double3x3(1.0, 0.0, this.m02, 0.0, 1.0, this.m12, 0.0, 0.0, 1.0, Joml.BIT_TRANSLATION & _right_properties);
            return new Double3x3(1.0, 0.0, right.m02() + this.m02, 0.0, 1.0, right.m12() + this.m12, 0.0, 0.0, 1.0, Joml.BIT_TRANSLATION & right.properties());
        }
        if (_right_properties < Joml.BIT_TRANSLATION) return mul_orthogonal_mulAdd(right);
        if (_right_properties >= Joml.BIT_IDENTITY) return new Double3x3(this.m00, this.m01, this.m02, this.m10, this.m11, this.m12, 0.0, 0.0, 1.0, Joml.BIT_ORTHOGONAL & _right_properties);
        return mul_orthogonal_translation_mulAdd(right, Joml.BIT_ORTHOGONAL & _right_properties);
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Double2x3 preMul_general_fma(Double2x3 other) {
        return new Double2x3(java.lang.Math.fma(other.m00, this.m00, other.m01 * this.m10), java.lang.Math.fma(other.m00, this.m01, other.m01 * this.m11), java.lang.Math.fma(other.m00, this.m02, java.lang.Math.fma(other.m01, this.m12, other.m02)), java.lang.Math.fma(other.m10, this.m00, other.m11 * this.m10), java.lang.Math.fma(other.m10, this.m01, other.m11 * this.m11), java.lang.Math.fma(other.m10, this.m02, java.lang.Math.fma(other.m11, this.m12, other.m12)), Joml.BIT_AFFINE & other.properties);
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Double2x3 preMul_general_mulAdd(Double2x3 other) {
        return new Double2x3(other.m00 * this.m00 + other.m01 * this.m10, other.m00 * this.m01 + other.m01 * this.m11, other.m00 * this.m02 + (other.m01 * this.m12 + other.m02), other.m10 * this.m00 + other.m11 * this.m10, other.m10 * this.m01 + other.m11 * this.m11, other.m10 * this.m02 + (other.m11 * this.m12 + other.m12), Joml.BIT_AFFINE & other.properties);
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Double2x3 preMul_translation_fma(Double2x3 other) {
        return new Double2x3(other.m00, other.m01, java.lang.Math.fma(other.m00, this.m02, java.lang.Math.fma(other.m01, this.m12, other.m02)), other.m10, other.m11, java.lang.Math.fma(other.m10, this.m02, java.lang.Math.fma(other.m11, this.m12, other.m12)), Joml.BIT_TRANSLATION & other.properties);
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Double2x3 preMul_translation_mulAdd(Double2x3 other) {
        return new Double2x3(other.m00, other.m01, other.m00 * this.m02 + (other.m01 * this.m12 + other.m02), other.m10, other.m11, other.m10 * this.m02 + (other.m11 * this.m12 + other.m12), Joml.BIT_TRANSLATION & other.properties);
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Double2x3 preMul_orthogonal_fma(Double2x3 other) {
        return new Double2x3(java.lang.Math.fma(other.m00, this.m11, other.m01 * this.m10), java.lang.Math.fma(other.m01, this.m11, other.m00 * -this.m10), java.lang.Math.fma(other.m00, this.m02, java.lang.Math.fma(other.m01, this.m12, other.m02)), java.lang.Math.fma(other.m10, this.m11, other.m11 * this.m10), java.lang.Math.fma(other.m11, this.m11, other.m10 * -this.m10), java.lang.Math.fma(other.m10, this.m02, java.lang.Math.fma(other.m11, this.m12, other.m12)), Joml.BIT_ORTHOGONAL & other.properties);
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Double2x3 preMul_orthogonal_mulAdd(Double2x3 other) {
        return new Double2x3(other.m00 * this.m11 + other.m01 * this.m10, other.m01 * this.m11 - other.m00 * this.m10, other.m00 * this.m02 + (other.m01 * this.m12 + other.m02), other.m10 * this.m11 + other.m11 * this.m10, other.m11 * this.m11 - other.m10 * this.m10, other.m10 * this.m02 + (other.m11 * this.m12 + other.m12), Joml.BIT_ORTHOGONAL & other.properties);
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Double2x3 preMul_orthogonal_translation(Double2x3 other, int _props) {
        return new Double2x3(this.m00, this.m01, other.m02 + this.m02, this.m10, this.m11, other.m12 + this.m12, _props);
    }

    /**
     * Pre-multiply the transformation {@code other} onto this matrix, returning the result as a
     * value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code T} the given transformation matrix, then the
     * new matrix will be {@code T * M}. So when transforming a vector {@code v} with the new matrix
     * by using {@code T * M * v}, the given transformation will be applied last.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the left operand
     * @return the resulting matrix
     */
    public Double2x3 preMul(Double2x3 other) {
        if (org.joml2.internal.FmaSwitch.ON) {
            int p = this.properties;
            int q = other.properties;
            if (q >= Joml.BIT_IDENTITY) return this;
            if (p < Joml.BIT_ORTHOGONAL) {
                if (q >= Joml.BIT_TRANSLATION) return preMul_orthogonal_translation(other, Joml.BIT_AFFINE & q);
                return preMul_general_fma(other);
            }
            if (p >= Joml.BIT_IDENTITY) return other;
            if (p >= Joml.BIT_TRANSLATION) {
                if (q >= Joml.BIT_TRANSLATION) return new Double2x3(1.0, 0.0, other.m02 + this.m02, 0.0, 1.0, other.m12 + this.m12, Joml.BIT_TRANSLATION & other.properties);
                return preMul_translation_fma(other);
            }
            if (q >= Joml.BIT_TRANSLATION) return preMul_orthogonal_translation(other, Joml.BIT_ORTHOGONAL & q);
            return preMul_orthogonal_fma(other);
        } else {
            int p = this.properties;
            int q = other.properties;
            if (q >= Joml.BIT_IDENTITY) return this;
            if (p < Joml.BIT_ORTHOGONAL) {
                if (q >= Joml.BIT_TRANSLATION) return preMul_orthogonal_translation(other, Joml.BIT_AFFINE & q);
                return preMul_general_mulAdd(other);
            }
            if (p >= Joml.BIT_IDENTITY) return other;
            if (p >= Joml.BIT_TRANSLATION) {
                if (q >= Joml.BIT_TRANSLATION) return new Double2x3(1.0, 0.0, other.m02 + this.m02, 0.0, 1.0, other.m12 + this.m12, Joml.BIT_TRANSLATION & other.properties);
                return preMul_translation_mulAdd(other);
            }
            if (q >= Joml.BIT_TRANSLATION) return preMul_orthogonal_translation(other, Joml.BIT_ORTHOGONAL & q);
            return preMul_orthogonal_mulAdd(other);
        }
    }

    /**
     * Pre-multiply the transformation ({@code m00}, {@code m01}, {@code m02}, {@code m10},
     * {@code m11}, {@code m12}) onto this matrix, returning the result as a value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code T} the given transformation matrix, then the
     * new matrix will be {@code T * M}. So when transforming a vector {@code v} with the new matrix
     * by using {@code T * M * v}, the given transformation will be applied last.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m02 the element in row 0, column 2 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @return the resulting matrix
     */
    public Double2x3 preMul(double m00, double m01, double m02, double m10, double m11, double m12) {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new Double2x3(java.lang.Math.fma(m00, this.m00, m01 * this.m10), java.lang.Math.fma(m00, this.m01, m01 * this.m11), java.lang.Math.fma(m00, this.m02, java.lang.Math.fma(m01, this.m12, m02)), java.lang.Math.fma(m10, this.m00, m11 * this.m10), java.lang.Math.fma(m10, this.m01, m11 * this.m11), java.lang.Math.fma(m10, this.m02, java.lang.Math.fma(m11, this.m12, m12)), Joml.BIT_AFFINE);
        } else {
            return new Double2x3(m00 * this.m00 + m01 * this.m10, m00 * this.m01 + m01 * this.m11, m00 * this.m02 + (m01 * this.m12 + m02), m10 * this.m00 + m11 * this.m10, m10 * this.m01 + m11 * this.m11, m10 * this.m02 + (m11 * this.m12 + m12), Joml.BIT_AFFINE);
        }
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Double2x3 preMul_translation_fma(Double2x2 other) {
        double _other_m00 = other.m00();
        double _other_m01 = other.m01();
        double _other_m10 = other.m10();
        double _other_m11 = other.m11();
        return new Double2x3(_other_m00, _other_m01, java.lang.Math.fma(_other_m00, this.m02, _other_m01 * this.m12), _other_m10, _other_m11, java.lang.Math.fma(_other_m10, this.m02, _other_m11 * this.m12), (other.properties() & Joml.UNIQUE_IDENTITY) != 0 ? Joml.BIT_TRANSLATION : Joml.BIT_AFFINE);
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Double2x3 preMul_translation_mulAdd(Double2x2 other) {
        double _other_m00 = other.m00();
        double _other_m01 = other.m01();
        double _other_m10 = other.m10();
        double _other_m11 = other.m11();
        return new Double2x3(_other_m00, _other_m01, _other_m00 * this.m02 + _other_m01 * this.m12, _other_m10, _other_m11, _other_m10 * this.m02 + _other_m11 * this.m12, (other.properties() & Joml.UNIQUE_IDENTITY) != 0 ? Joml.BIT_TRANSLATION : Joml.BIT_AFFINE);
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Double2x3 preMul_orthogonal_fma(Double2x2 other) {
        double _other_m00 = other.m00();
        double _other_m01 = other.m01();
        double _other_m10 = other.m10();
        double _other_m11 = other.m11();
        return new Double2x3(java.lang.Math.fma(_other_m00, this.m11, _other_m01 * this.m10), java.lang.Math.fma(_other_m01, this.m11, _other_m00 * -this.m10), java.lang.Math.fma(_other_m00, this.m02, _other_m01 * this.m12), java.lang.Math.fma(_other_m10, this.m11, _other_m11 * this.m10), java.lang.Math.fma(_other_m11, this.m11, _other_m10 * -this.m10), java.lang.Math.fma(_other_m10, this.m02, _other_m11 * this.m12), (other.properties() & Joml.UNIQUE_IDENTITY) != 0 ? Joml.BIT_ORTHOGONAL : Joml.BIT_AFFINE);
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Double2x3 preMul_orthogonal_mulAdd(Double2x2 other) {
        double _other_m00 = other.m00();
        double _other_m01 = other.m01();
        double _other_m10 = other.m10();
        double _other_m11 = other.m11();
        return new Double2x3(_other_m00 * this.m11 + _other_m01 * this.m10, _other_m01 * this.m11 - _other_m00 * this.m10, _other_m00 * this.m02 + _other_m01 * this.m12, _other_m10 * this.m11 + _other_m11 * this.m10, _other_m11 * this.m11 - _other_m10 * this.m10, _other_m10 * this.m02 + _other_m11 * this.m12, (other.properties() & Joml.UNIQUE_IDENTITY) != 0 ? Joml.BIT_ORTHOGONAL : Joml.BIT_AFFINE);
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Double2x3 preMul_general_fma(Double2x2 other) {
        double _other_m00 = other.m00();
        double _other_m01 = other.m01();
        double _other_m10 = other.m10();
        double _other_m11 = other.m11();
        return new Double2x3(java.lang.Math.fma(_other_m00, this.m00, _other_m01 * this.m10), java.lang.Math.fma(_other_m00, this.m01, _other_m01 * this.m11), java.lang.Math.fma(_other_m00, this.m02, _other_m01 * this.m12), java.lang.Math.fma(_other_m10, this.m00, _other_m11 * this.m10), java.lang.Math.fma(_other_m10, this.m01, _other_m11 * this.m11), java.lang.Math.fma(_other_m10, this.m02, _other_m11 * this.m12), Joml.BIT_AFFINE);
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Double2x3 preMul_general_mulAdd(Double2x2 other) {
        double _other_m00 = other.m00();
        double _other_m01 = other.m01();
        double _other_m10 = other.m10();
        double _other_m11 = other.m11();
        return new Double2x3(_other_m00 * this.m00 + _other_m01 * this.m10, _other_m00 * this.m01 + _other_m01 * this.m11, _other_m00 * this.m02 + _other_m01 * this.m12, _other_m10 * this.m00 + _other_m11 * this.m10, _other_m10 * this.m01 + _other_m11 * this.m11, _other_m10 * this.m02 + _other_m11 * this.m12, Joml.BIT_AFFINE);
    }

    /**
     * Pre-multiply {@code other} onto this matrix, returning the result as a value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code R} the operand, then the new matrix will be
     * {@code R * M}. So when transforming a vector {@code v} with the new matrix by using
     * {@code R * M * v}, the transformation of the operand will be applied last.
     * <p>
     * The operand is identity-extended to this matrix's square size before the multiplication, and
     * the product is projected back onto this shape.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the left operand
     * @return the resulting matrix
     */
    public Double2x3 preMul(Double2x2 other) {
        int p = this.properties;
        if (p < Joml.BIT_ORTHOGONAL) return (org.joml2.internal.FmaSwitch.ON ? preMul_general_fma(other) : preMul_general_mulAdd(other));
        if (p >= Joml.BIT_IDENTITY) return new Double2x3(other.m00(), other.m01(), 0.0, other.m10(), other.m11(), 0.0, (other.properties() & Joml.UNIQUE_IDENTITY) != 0 ? Joml.BIT_IDENTITY : Joml.BIT_AFFINE);
        if (p >= Joml.BIT_TRANSLATION) return (org.joml2.internal.FmaSwitch.ON ? preMul_translation_fma(other) : preMul_translation_mulAdd(other));
        return (org.joml2.internal.FmaSwitch.ON ? preMul_orthogonal_fma(other) : preMul_orthogonal_mulAdd(other));
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Double3x3 preMul_general_fma(Double3x3 other) {
        double _other_m00 = other.m00();
        double _other_m01 = other.m01();
        double _other_m10 = other.m10();
        double _other_m11 = other.m11();
        double _other_m20 = other.m20();
        double _other_m21 = other.m21();
        return new Double3x3(java.lang.Math.fma(_other_m00, this.m00, _other_m01 * this.m10), java.lang.Math.fma(_other_m00, this.m01, _other_m01 * this.m11), java.lang.Math.fma(_other_m00, this.m02, java.lang.Math.fma(_other_m01, this.m12, other.m02())), java.lang.Math.fma(_other_m10, this.m00, _other_m11 * this.m10), java.lang.Math.fma(_other_m10, this.m01, _other_m11 * this.m11), java.lang.Math.fma(_other_m10, this.m02, java.lang.Math.fma(_other_m11, this.m12, other.m12())), java.lang.Math.fma(_other_m20, this.m00, _other_m21 * this.m10), java.lang.Math.fma(_other_m20, this.m01, _other_m21 * this.m11), java.lang.Math.fma(_other_m20, this.m02, java.lang.Math.fma(_other_m21, this.m12, other.m22())), 0);
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Double3x3 preMul_general_mulAdd(Double3x3 other) {
        double _other_m00 = other.m00();
        double _other_m01 = other.m01();
        double _other_m10 = other.m10();
        double _other_m11 = other.m11();
        double _other_m20 = other.m20();
        double _other_m21 = other.m21();
        return new Double3x3(_other_m00 * this.m00 + _other_m01 * this.m10, _other_m00 * this.m01 + _other_m01 * this.m11, _other_m00 * this.m02 + (_other_m01 * this.m12 + other.m02()), _other_m10 * this.m00 + _other_m11 * this.m10, _other_m10 * this.m01 + _other_m11 * this.m11, _other_m10 * this.m02 + (_other_m11 * this.m12 + other.m12()), _other_m20 * this.m00 + _other_m21 * this.m10, _other_m20 * this.m01 + _other_m21 * this.m11, _other_m20 * this.m02 + (_other_m21 * this.m12 + other.m22()), 0);
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Double3x3 preMul_translation_fma(Double3x3 other) {
        double _other_m00 = other.m00();
        double _other_m01 = other.m01();
        double _other_m10 = other.m10();
        double _other_m11 = other.m11();
        double _other_m20 = other.m20();
        double _other_m21 = other.m21();
        return new Double3x3(_other_m00, _other_m01, java.lang.Math.fma(_other_m00, this.m02, java.lang.Math.fma(_other_m01, this.m12, other.m02())), _other_m10, _other_m11, java.lang.Math.fma(_other_m10, this.m02, java.lang.Math.fma(_other_m11, this.m12, other.m12())), _other_m20, _other_m21, java.lang.Math.fma(_other_m20, this.m02, java.lang.Math.fma(_other_m21, this.m12, other.m22())), Joml.BIT_TRANSLATION & other.properties());
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Double3x3 preMul_translation_mulAdd(Double3x3 other) {
        double _other_m00 = other.m00();
        double _other_m01 = other.m01();
        double _other_m10 = other.m10();
        double _other_m11 = other.m11();
        double _other_m20 = other.m20();
        double _other_m21 = other.m21();
        return new Double3x3(_other_m00, _other_m01, _other_m00 * this.m02 + (_other_m01 * this.m12 + other.m02()), _other_m10, _other_m11, _other_m10 * this.m02 + (_other_m11 * this.m12 + other.m12()), _other_m20, _other_m21, _other_m20 * this.m02 + (_other_m21 * this.m12 + other.m22()), Joml.BIT_TRANSLATION & other.properties());
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Double3x3 preMul_orthogonal_fma(Double3x3 other) {
        double _other_m00 = other.m00();
        double _other_m01 = other.m01();
        double _other_m10 = other.m10();
        double _other_m11 = other.m11();
        double _other_m20 = other.m20();
        double _other_m21 = other.m21();
        return new Double3x3(java.lang.Math.fma(_other_m00, this.m11, _other_m01 * this.m10), java.lang.Math.fma(_other_m01, this.m11, _other_m00 * -this.m10), java.lang.Math.fma(_other_m00, this.m02, java.lang.Math.fma(_other_m01, this.m12, other.m02())), java.lang.Math.fma(_other_m10, this.m11, _other_m11 * this.m10), java.lang.Math.fma(_other_m11, this.m11, _other_m10 * -this.m10), java.lang.Math.fma(_other_m10, this.m02, java.lang.Math.fma(_other_m11, this.m12, other.m12())), java.lang.Math.fma(_other_m20, this.m11, _other_m21 * this.m10), java.lang.Math.fma(_other_m21, this.m11, _other_m20 * -this.m10), java.lang.Math.fma(_other_m20, this.m02, java.lang.Math.fma(_other_m21, this.m12, other.m22())), Joml.BIT_ORTHOGONAL & other.properties());
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Double3x3 preMul_orthogonal_mulAdd(Double3x3 other) {
        double _other_m00 = other.m00();
        double _other_m01 = other.m01();
        double _other_m10 = other.m10();
        double _other_m11 = other.m11();
        double _other_m20 = other.m20();
        double _other_m21 = other.m21();
        return new Double3x3(_other_m00 * this.m11 + _other_m01 * this.m10, _other_m01 * this.m11 - _other_m00 * this.m10, _other_m00 * this.m02 + (_other_m01 * this.m12 + other.m02()), _other_m10 * this.m11 + _other_m11 * this.m10, _other_m11 * this.m11 - _other_m10 * this.m10, _other_m10 * this.m02 + (_other_m11 * this.m12 + other.m12()), _other_m20 * this.m11 + _other_m21 * this.m10, _other_m21 * this.m11 - _other_m20 * this.m10, _other_m20 * this.m02 + (_other_m21 * this.m12 + other.m22()), Joml.BIT_ORTHOGONAL & other.properties());
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Double3x3 preMul_orthogonal_translation(Double3x3 other, int _props) {
        return new Double3x3(this.m00, this.m01, other.m02() + this.m02, this.m10, this.m11, other.m12() + this.m12, 0.0, 0.0, 1.0, _props);
    }

    /**
     * Pre-multiply the given matrix onto this matrix, i.e. compute {@code other * this}, returning
     * the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the left operand
     * @return the resulting matrix
     */
    public Double3x3 preMul(Double3x3 other) {
        if (!org.joml2.internal.FmaSwitch.ON) return preMul_mulAdd(other);
        int p = this.properties;
        int _other_properties = other.properties();
        if (p < Joml.BIT_ORTHOGONAL) {
            if (_other_properties < Joml.BIT_TRANSLATION) return preMul_general_fma(other);
            if (_other_properties >= Joml.BIT_IDENTITY) return new Double3x3(this.m00, this.m01, this.m02, this.m10, this.m11, this.m12, 0.0, 0.0, 1.0, Joml.BIT_AFFINE & _other_properties);
            return preMul_orthogonal_translation(other, Joml.BIT_AFFINE & _other_properties);
        }
        if (p >= Joml.BIT_IDENTITY) return other;
        if (p >= Joml.BIT_TRANSLATION) {
            if (_other_properties < Joml.BIT_TRANSLATION) return preMul_translation_fma(other);
            if (_other_properties >= Joml.BIT_IDENTITY) return new Double3x3(1.0, 0.0, this.m02, 0.0, 1.0, this.m12, 0.0, 0.0, 1.0, Joml.BIT_TRANSLATION & _other_properties);
            return new Double3x3(1.0, 0.0, other.m02() + this.m02, 0.0, 1.0, other.m12() + this.m12, 0.0, 0.0, 1.0, Joml.BIT_TRANSLATION & other.properties());
        }
        if (_other_properties < Joml.BIT_TRANSLATION) return preMul_orthogonal_fma(other);
        if (_other_properties >= Joml.BIT_IDENTITY) return new Double3x3(this.m00, this.m01, this.m02, this.m10, this.m11, this.m12, 0.0, 0.0, 1.0, Joml.BIT_ORTHOGONAL & _other_properties);
        return preMul_orthogonal_translation(other, Joml.BIT_ORTHOGONAL & _other_properties);
    }

    /** {@code preMul} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double3x3 preMul_mulAdd(Double3x3 other) {
        int p = this.properties;
        int _other_properties = other.properties();
        if (p < Joml.BIT_ORTHOGONAL) {
            if (_other_properties < Joml.BIT_TRANSLATION) return preMul_general_mulAdd(other);
            if (_other_properties >= Joml.BIT_IDENTITY) return new Double3x3(this.m00, this.m01, this.m02, this.m10, this.m11, this.m12, 0.0, 0.0, 1.0, Joml.BIT_AFFINE & _other_properties);
            return preMul_orthogonal_translation(other, Joml.BIT_AFFINE & _other_properties);
        }
        if (p >= Joml.BIT_IDENTITY) return other;
        if (p >= Joml.BIT_TRANSLATION) {
            if (_other_properties < Joml.BIT_TRANSLATION) return preMul_translation_mulAdd(other);
            if (_other_properties >= Joml.BIT_IDENTITY) return new Double3x3(1.0, 0.0, this.m02, 0.0, 1.0, this.m12, 0.0, 0.0, 1.0, Joml.BIT_TRANSLATION & _other_properties);
            return new Double3x3(1.0, 0.0, other.m02() + this.m02, 0.0, 1.0, other.m12() + this.m12, 0.0, 0.0, 1.0, Joml.BIT_TRANSLATION & other.properties());
        }
        if (_other_properties < Joml.BIT_TRANSLATION) return preMul_orthogonal_mulAdd(other);
        if (_other_properties >= Joml.BIT_IDENTITY) return new Double3x3(this.m00, this.m01, this.m02, this.m10, this.m11, this.m12, 0.0, 0.0, 1.0, Joml.BIT_ORTHOGONAL & _other_properties);
        return preMul_orthogonal_translation(other, Joml.BIT_ORTHOGONAL & _other_properties);
    }

    /**
     * Add {@code other} scaled by {@code weight} to this matrix, returning the result as a value.
     * <p>
     * Only the stored elements take part: the implicit last row {@code (0, 0, 1)} stays as it is,
     * so the result is still affine.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the matrix to scale and add
     * @param weight the factor to scale {@code other} by before adding
     * @return the resulting matrix
     */
    public Double2x3 addScaled(Double2x3 other, double weight) {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new Double2x3(java.lang.Math.fma(weight, other.m00, this.m00), java.lang.Math.fma(weight, other.m01, this.m01), java.lang.Math.fma(weight, other.m02, this.m02), java.lang.Math.fma(weight, other.m10, this.m10), java.lang.Math.fma(weight, other.m11, this.m11), java.lang.Math.fma(weight, other.m12, this.m12), Joml.BIT_AFFINE & other.properties);
        } else {
            return new Double2x3(weight * other.m00 + this.m00, weight * other.m01 + this.m01, weight * other.m02 + this.m02, weight * other.m10 + this.m10, weight * other.m11 + this.m11, weight * other.m12 + this.m12, Joml.BIT_AFFINE & other.properties);
        }
    }

    /**
     * Add ({@code m00}, {@code m01}, {@code m02}, {@code m10}, {@code m11}, {@code m12}) scaled by
     * {@code weight} to this matrix, returning the result as a value.
     * <p>
     * Only the stored elements take part: the implicit last row {@code (0, 0, 1)} stays as it is,
     * so the result is still affine.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m02 the element in row 0, column 2 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @param weight the factor to scale ({@code m00}, {@code m01}, {@code m02}, {@code m10},
     *        {@code m11}, {@code m12}) by before adding
     * @return the resulting matrix
     */
    public Double2x3 addScaled(double m00, double m01, double m02, double m10, double m11, double m12, double weight) {
        if (org.joml2.internal.FmaSwitch.ON) {
            return new Double2x3(java.lang.Math.fma(weight, m00, this.m00), java.lang.Math.fma(weight, m01, this.m01), java.lang.Math.fma(weight, m02, this.m02), java.lang.Math.fma(weight, m10, this.m10), java.lang.Math.fma(weight, m11, this.m11), java.lang.Math.fma(weight, m12, this.m12), Joml.BIT_AFFINE);
        } else {
            return new Double2x3(weight * m00 + this.m00, weight * m01 + this.m01, weight * m02 + this.m02, weight * m10 + this.m10, weight * m11 + this.m11, weight * m12 + this.m12, Joml.BIT_AFFINE);
        }
    }

    /**
     * Create the 2D orthographic projection that maps the rectangle
     * {@code [left, right] x [bottom, top]} onto {@code [-1, +1] x [-1, +1]}.
     * <p>
     * Valid input: {@code left} and {@code right} must differ; {@code bottom} and {@code top} must
     * differ.
     *
     * @param left the x coordinate of the left edge of the view rectangle
     * @param right the x coordinate of the right edge of the view rectangle
     * @param bottom the y coordinate of the bottom edge of the view rectangle
     * @param top the y coordinate of the top edge of the view rectangle
     * @return the resulting matrix
     */
    public static Double2x3 makeOrtho(double left, double right, double bottom, double top) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        return new Double2x3(_t0_inv + _t0_inv, 0.0, -(left + right) * _t0_inv, 0.0, _t1_inv + _t1_inv, -(bottom + top) * _t1_inv, Joml.BIT_AFFINE);
    }

    /**
     * Create a rotation by {@code angle}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param angle the angle in radians
     * @return the resulting matrix
     */
    public static Double2x3 makeRotation(double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        return new Double2x3(_t0, -_t1, 0.0, _t1, _t0, 0.0, Joml.BIT_ORTHOGONAL);
    }

    /**
     * Create a scaling transformation that scales by {@code v}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param v the scale factors
     * @return the resulting matrix
     */
    public static Double2x3 makeScaling(Double2 v) {
        double vX = v.x();
        double vY = v.y();
        return new Double2x3(vX, 0.0, 0.0, 0.0, vY, 0.0, Joml.BIT_AFFINE);
    }

    /**
     * Create a scaling transformation that scales by ({@code vX}, {@code vY}).
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY)}
     * @param vY the {@code y} component of the vector {@code (vX, vY)}
     * @return the resulting matrix
     */
    public static Double2x3 makeScaling(double vX, double vY) {
        return new Double2x3(vX, 0.0, 0.0, 0.0, vY, 0.0, Joml.BIT_AFFINE);
    }

    /**
     * Create a scaling transformation that scales by {@code s}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param s the uniform scale factor
     * @return the resulting matrix
     */
    public static Double2x3 makeScaling(double s) {
        return new Double2x3(s, 0.0, 0.0, 0.0, s, 0.0, Joml.BIT_AFFINE);
    }

    /**
     * Create a translation transformation that translates by {@code v}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param v the translation offsets
     * @return the resulting matrix
     */
    public static Double2x3 makeTranslation(Double2 v) {
        double vX = v.x();
        double vY = v.y();
        return new Double2x3(1.0, 0.0, vX, 0.0, 1.0, vY, Joml.BIT_TRANSLATION);
    }

    /**
     * Create a translation transformation that translates by ({@code vX}, {@code vY}).
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param vX the {@code x} component of the translation offsets {@code (vX, vY)}
     * @param vY the {@code y} component of the translation offsets {@code (vX, vY)}
     * @return the resulting matrix
     */
    public static Double2x3 makeTranslation(double vX, double vY) {
        return new Double2x3(1.0, 0.0, vX, 0.0, 1.0, vY, Joml.BIT_TRANSLATION);
    }

    /**
     * Private body of {@code ortho}, specialized by runtime matrix properties; reached only through
     * the public {@code ortho} dispatcher.
     */
    private Double2x3 ortho_translation_fma(double left, double right, double bottom, double top) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        return new Double2x3(_t0_inv + _t0_inv, 0.0, java.lang.Math.fma(-(left + right), _t0_inv, this.m02), 0.0, _t1_inv + _t1_inv, java.lang.Math.fma(-(bottom + top), _t1_inv, this.m12), Joml.BIT_AFFINE);
    }

    /**
     * Private body of {@code ortho}, specialized by runtime matrix properties; reached only through
     * the public {@code ortho} dispatcher.
     */
    private Double2x3 ortho_translation_mulAdd(double left, double right, double bottom, double top) {
        double _t0_inv = 1.0 / (right - left);
        double _t1_inv = 1.0 / (top - bottom);
        return new Double2x3(_t0_inv + _t0_inv, 0.0, this.m02 - (left + right) * _t0_inv, 0.0, _t1_inv + _t1_inv, this.m12 - (bottom + top) * _t1_inv, Joml.BIT_AFFINE);
    }

    /**
     * Private body of {@code ortho}, specialized by runtime matrix properties; reached only through
     * the public {@code ortho} dispatcher.
     */
    private Double2x3 ortho_orthogonal_fma(double left, double right, double bottom, double top) {
        double _t0_inv = 1.0 / (right - left);
        double _sp0 = _t0_inv + _t0_inv;
        double _t1_inv = 1.0 / (top - bottom);
        double _sp1 = _t1_inv + _t1_inv;
        double _sp2 = _t0_inv * (left + right);
        double _sp3 = _t1_inv * (bottom + top);
        return new Double2x3(_sp0 * this.m00, _sp1 * this.m01, java.lang.Math.fma(this.m01, -_sp3, java.lang.Math.fma(-this.m00, _sp2, this.m02)), _sp0 * this.m10, _sp1 * this.m11, java.lang.Math.fma(this.m11, -_sp3, java.lang.Math.fma(-this.m10, _sp2, this.m12)), Joml.BIT_AFFINE);
    }

    /**
     * Private body of {@code ortho}, specialized by runtime matrix properties; reached only through
     * the public {@code ortho} dispatcher.
     */
    private Double2x3 ortho_orthogonal_mulAdd(double left, double right, double bottom, double top) {
        double _t0_inv = 1.0 / (right - left);
        double _sp0 = _t0_inv + _t0_inv;
        double _t1_inv = 1.0 / (top - bottom);
        double _sp1 = _t1_inv + _t1_inv;
        double _sp2 = _t0_inv * (left + right);
        double _sp3 = _t1_inv * (bottom + top);
        return new Double2x3(_sp0 * this.m00, _sp1 * this.m01, this.m02 - this.m00 * _sp2 - this.m01 * _sp3, _sp0 * this.m10, _sp1 * this.m11, this.m12 - this.m10 * _sp2 - this.m11 * _sp3, Joml.BIT_AFFINE);
    }

    /**
     * Private body of {@code ortho}, specialized by runtime matrix properties; reached only through
     * the public {@code ortho} dispatcher.
     */
    private Double2x3 ortho_general_fma(double left, double right, double bottom, double top) {
        double _t0_inv = 1.0 / (right - left);
        double _sp0 = _t0_inv + _t0_inv;
        double _t1_inv = 1.0 / (top - bottom);
        double _sp1 = _t1_inv + _t1_inv;
        double _sp2 = _t0_inv * (left + right);
        double _sp3 = _t1_inv * (bottom + top);
        return new Double2x3(_sp0 * this.m00, _sp1 * this.m01, this.m02 + java.lang.Math.fma(this.m01, -_sp3, -(this.m00 * _sp2)), _sp0 * this.m10, _sp1 * this.m11, this.m12 + java.lang.Math.fma(this.m11, -_sp3, -(this.m10 * _sp2)), Joml.BIT_AFFINE);
    }

    /**
     * Private body of {@code ortho}, specialized by runtime matrix properties; reached only through
     * the public {@code ortho} dispatcher.
     */
    private Double2x3 ortho_general_mulAdd(double left, double right, double bottom, double top) {
        double _t0_inv = 1.0 / (right - left);
        double _sp0 = _t0_inv + _t0_inv;
        double _t1_inv = 1.0 / (top - bottom);
        double _sp1 = _t1_inv + _t1_inv;
        double _sp2 = _t0_inv * (left + right);
        double _sp3 = _t1_inv * (bottom + top);
        return new Double2x3(_sp0 * this.m00, _sp1 * this.m01, this.m02 + (this.m01 * -_sp3 - this.m00 * _sp2), _sp0 * this.m10, _sp1 * this.m11, this.m12 + (this.m11 * -_sp3 - this.m10 * _sp2), Joml.BIT_AFFINE);
    }

    /**
     * Apply a 2D orthographic projection that maps the rectangle
     * {@code [left, right] x [bottom, top]} onto {@code [-1, +1] x [-1, +1]} to this matrix,
     * returning the result as a value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code O} the orthographic projection matrix, then
     * the new matrix will be {@code M * O}. So when transforming a vector {@code v} with the new
     * matrix by using {@code M * O * v}, the orthographic projection will be applied first.
     * <p>
     * Valid input: {@code left} and {@code right} must differ; {@code bottom} and {@code top} must
     * differ.
     *
     * @param left the x coordinate of the left edge of the view rectangle
     * @param right the x coordinate of the right edge of the view rectangle
     * @param bottom the y coordinate of the bottom edge of the view rectangle
     * @param top the y coordinate of the top edge of the view rectangle
     * @return the resulting matrix
     */
    public Double2x3 ortho(double left, double right, double bottom, double top) {
        int p = this.properties;
        if (p < Joml.BIT_ORTHOGONAL) return (org.joml2.internal.FmaSwitch.ON ? ortho_general_fma(left, right, bottom, top) : ortho_general_mulAdd(left, right, bottom, top));
        if (p >= Joml.BIT_IDENTITY) {
            double _t0_inv = 1.0 / (right - left);
            double _t1_inv = 1.0 / (top - bottom);
            return new Double2x3(_t0_inv + _t0_inv, 0.0, -(left + right) * _t0_inv, 0.0, _t1_inv + _t1_inv, -(bottom + top) * _t1_inv, Joml.BIT_AFFINE);
        }
        if (p >= Joml.BIT_TRANSLATION) return (org.joml2.internal.FmaSwitch.ON ? ortho_translation_fma(left, right, bottom, top) : ortho_translation_mulAdd(left, right, bottom, top));
        return (org.joml2.internal.FmaSwitch.ON ? ortho_orthogonal_fma(left, right, bottom, top) : ortho_orthogonal_mulAdd(left, right, bottom, top));
    }

    /**
     * Private body of {@code preRotate}, specialized by runtime matrix properties; reached only
     * through the public {@code preRotate} dispatcher.
     */
    private Double2x3 preRotate_translation_fma(double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        return new Double2x3(_t0, -_t1, java.lang.Math.fma(this.m02, _t0, -(this.m12 * _t1)), _t1, _t0, java.lang.Math.fma(this.m02, _t1, this.m12 * _t0), Joml.BIT_ORTHOGONAL);
    }

    /**
     * Private body of {@code preRotate}, specialized by runtime matrix properties; reached only
     * through the public {@code preRotate} dispatcher.
     */
    private Double2x3 preRotate_translation_mulAdd(double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        return new Double2x3(_t0, -_t1, this.m02 * _t0 - this.m12 * _t1, _t1, _t0, this.m02 * _t1 + this.m12 * _t0, Joml.BIT_ORTHOGONAL);
    }

    /**
     * Private body of {@code preRotate}, specialized by runtime matrix properties; reached only
     * through the public {@code preRotate} dispatcher.
     */
    private Double2x3 preRotate_orthogonal_fma(double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        return new Double2x3(java.lang.Math.fma(this.m00, _t0, -(this.m10 * _t1)), java.lang.Math.fma(this.m01, _t0, -(this.m11 * _t1)), java.lang.Math.fma(this.m02, _t0, -(this.m12 * _t1)), java.lang.Math.fma(this.m00, _t1, this.m10 * _t0), java.lang.Math.fma(this.m01, _t1, this.m11 * _t0), java.lang.Math.fma(this.m02, _t1, this.m12 * _t0), Joml.BIT_ORTHOGONAL);
    }

    /**
     * Private body of {@code preRotate}, specialized by runtime matrix properties; reached only
     * through the public {@code preRotate} dispatcher.
     */
    private Double2x3 preRotate_orthogonal_mulAdd(double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        return new Double2x3(this.m00 * _t0 - this.m10 * _t1, this.m01 * _t0 - this.m11 * _t1, this.m02 * _t0 - this.m12 * _t1, this.m00 * _t1 + this.m10 * _t0, this.m01 * _t1 + this.m11 * _t0, this.m02 * _t1 + this.m12 * _t0, Joml.BIT_ORTHOGONAL);
    }

    /**
     * Private body of {@code preRotate}, specialized by runtime matrix properties; reached only
     * through the public {@code preRotate} dispatcher.
     */
    private Double2x3 preRotate_general_fma(double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        return new Double2x3(java.lang.Math.fma(this.m00, _t0, -(this.m10 * _t1)), java.lang.Math.fma(this.m01, _t0, -(this.m11 * _t1)), java.lang.Math.fma(this.m02, _t0, -(this.m12 * _t1)), java.lang.Math.fma(this.m00, _t1, this.m10 * _t0), java.lang.Math.fma(this.m01, _t1, this.m11 * _t0), java.lang.Math.fma(this.m02, _t1, this.m12 * _t0), Joml.BIT_AFFINE);
    }

    /**
     * Private body of {@code preRotate}, specialized by runtime matrix properties; reached only
     * through the public {@code preRotate} dispatcher.
     */
    private Double2x3 preRotate_general_mulAdd(double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        return new Double2x3(this.m00 * _t0 - this.m10 * _t1, this.m01 * _t0 - this.m11 * _t1, this.m02 * _t0 - this.m12 * _t1, this.m00 * _t1 + this.m10 * _t0, this.m01 * _t1 + this.m11 * _t0, this.m02 * _t1 + this.m12 * _t0, Joml.BIT_AFFINE);
    }

    /**
     * Pre-multiply a rotation by {@code angle} onto this matrix, returning the result as a value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code R} the rotation matrix, then the new matrix
     * will be {@code R * M}. So when transforming a vector {@code v} with the new matrix by using
     * {@code R * M * v}, the rotation will be applied last.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param angle the angle in radians
     * @return the resulting matrix
     */
    public Double2x3 preRotate(double angle) {
        if (org.joml2.internal.FmaSwitch.ON) {
            int p = this.properties;
            if (p < Joml.BIT_ORTHOGONAL) return preRotate_general_fma(angle);
            if (p >= Joml.BIT_IDENTITY) {
                double _t0 = Math.cosWithSin(angle);
                double _t1 = Math.sinWithCos(angle);
                return new Double2x3(_t0, -_t1, 0.0, _t1, _t0, 0.0, Joml.BIT_ORTHOGONAL);
            }
            if (p >= Joml.BIT_TRANSLATION) return preRotate_translation_fma(angle);
            return preRotate_orthogonal_fma(angle);
        } else {
            int p = this.properties;
            if (p < Joml.BIT_ORTHOGONAL) return preRotate_general_mulAdd(angle);
            if (p >= Joml.BIT_IDENTITY) {
                double _t0 = Math.cosWithSin(angle);
                double _t1 = Math.sinWithCos(angle);
                return new Double2x3(_t0, -_t1, 0.0, _t1, _t0, 0.0, Joml.BIT_ORTHOGONAL);
            }
            if (p >= Joml.BIT_TRANSLATION) return preRotate_translation_mulAdd(angle);
            return preRotate_orthogonal_mulAdd(angle);
        }
    }

    /**
     * Pre-multiply the rotation {@code angle} about the pivot point {@code pivot} onto this matrix,
     * returning the result as a value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code R} the rotation matrix, then the new matrix
     * will be {@code R * M}. So when transforming a vector {@code v} with the new matrix by using
     * {@code R * M * v}, the rotation will be applied last.
     * <p>
     * The pivot sandwich {@code translate(pivot) * R * translate(-pivot)} is evaluated so that its
     * translation part, {@code pivot - R * pivot}, keeps its accuracy for pivots far from the
     * origin.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param angle the angle in radians
     * @param pivot the pivot point
     * @return the resulting matrix
     */
    public Double2x3 preRotateAround(double angle, Double2 pivot) {
        double pivotX = pivot.x();
        double pivotY = pivot.y();
        int p = this.properties;
        if (p < Joml.BIT_ORTHOGONAL) return (org.joml2.internal.FmaSwitch.ON ? preRotateAround_general_fma(angle, pivotX, pivotY) : preRotateAround_general_mulAdd(angle, pivotX, pivotY));
        if (p >= Joml.BIT_IDENTITY) return (org.joml2.internal.FmaSwitch.ON ? preRotateAround_identity_fma(angle, pivotX, pivotY) : preRotateAround_identity_mulAdd(angle, pivotX, pivotY));
        if (p >= Joml.BIT_TRANSLATION) return (org.joml2.internal.FmaSwitch.ON ? preRotateAround_translation_fma(angle, pivotX, pivotY) : preRotateAround_translation_mulAdd(angle, pivotX, pivotY));
        return (org.joml2.internal.FmaSwitch.ON ? preRotateAround_orthogonal_fma(angle, pivotX, pivotY) : preRotateAround_orthogonal_mulAdd(angle, pivotX, pivotY));
    }

    /**
     * Private body of {@code preRotateAround}, specialized by runtime matrix properties. Shared by
     * the identical private paths of {@code preRotateAround} and {@code rotateAround}; reached only
     * through them.
     */
    private Double2x3 preRotateAround_identity_fma(double angle, double pivotX, double pivotY) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t6 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        return new Double2x3(_t0, -_t1, java.lang.Math.fma(pivotX, _t6, pivotY * _t1), _t1, _t0, java.lang.Math.fma(pivotY, _t6, -(pivotX * _t1)), Joml.BIT_ORTHOGONAL);
    }

    /**
     * Private body of {@code preRotateAround}, specialized by runtime matrix properties. Shared by
     * the identical private paths of {@code preRotateAround} and {@code rotateAround}; reached only
     * through them.
     */
    private Double2x3 preRotateAround_identity_mulAdd(double angle, double pivotX, double pivotY) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t6 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        return new Double2x3(_t0, -_t1, pivotX * _t6 + pivotY * _t1, _t1, _t0, pivotY * _t6 - pivotX * _t1, Joml.BIT_ORTHOGONAL);
    }

    /**
     * Private body of {@code preRotateAround}, specialized by runtime matrix properties; reached
     * only through the public {@code preRotateAround} dispatcher.
     */
    private Double2x3 preRotateAround_translation_fma(double angle, double pivotX, double pivotY) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t6 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        return new Double2x3(_t0, -_t1, java.lang.Math.fma(pivotX, _t6, pivotY * _t1) + java.lang.Math.fma(this.m02, _t0, -(this.m12 * _t1)), _t1, _t0, java.lang.Math.fma(this.m02, _t1, this.m12 * _t0) + java.lang.Math.fma(pivotY, _t6, -(pivotX * _t1)), Joml.BIT_ORTHOGONAL);
    }

    /**
     * Private body of {@code preRotateAround}, specialized by runtime matrix properties; reached
     * only through the public {@code preRotateAround} dispatcher.
     */
    private Double2x3 preRotateAround_translation_mulAdd(double angle, double pivotX, double pivotY) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t6 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        return new Double2x3(_t0, -_t1, pivotX * _t6 + pivotY * _t1 + (this.m02 * _t0 - this.m12 * _t1), _t1, _t0, this.m02 * _t1 + this.m12 * _t0 + (pivotY * _t6 - pivotX * _t1), Joml.BIT_ORTHOGONAL);
    }

    /**
     * Private body of {@code preRotateAround}, specialized by runtime matrix properties; reached
     * only through the public {@code preRotateAround} dispatcher.
     */
    private Double2x3 preRotateAround_orthogonal_fma(double angle, double pivotX, double pivotY) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t6 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        return new Double2x3(java.lang.Math.fma(this.m00, _t0, -(this.m10 * _t1)), java.lang.Math.fma(this.m01, _t0, -(this.m11 * _t1)), java.lang.Math.fma(pivotX, _t6, pivotY * _t1) + java.lang.Math.fma(this.m02, _t0, -(this.m12 * _t1)), java.lang.Math.fma(this.m00, _t1, this.m10 * _t0), java.lang.Math.fma(this.m01, _t1, this.m11 * _t0), java.lang.Math.fma(this.m02, _t1, this.m12 * _t0) + java.lang.Math.fma(pivotY, _t6, -(pivotX * _t1)), Joml.BIT_ORTHOGONAL);
    }

    /**
     * Private body of {@code preRotateAround}, specialized by runtime matrix properties; reached
     * only through the public {@code preRotateAround} dispatcher.
     */
    private Double2x3 preRotateAround_orthogonal_mulAdd(double angle, double pivotX, double pivotY) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t6 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        return new Double2x3(this.m00 * _t0 - this.m10 * _t1, this.m01 * _t0 - this.m11 * _t1, pivotX * _t6 + pivotY * _t1 + (this.m02 * _t0 - this.m12 * _t1), this.m00 * _t1 + this.m10 * _t0, this.m01 * _t1 + this.m11 * _t0, this.m02 * _t1 + this.m12 * _t0 + (pivotY * _t6 - pivotX * _t1), Joml.BIT_ORTHOGONAL);
    }

    /**
     * Private body of {@code preRotateAround}, specialized by runtime matrix properties; reached
     * only through the public {@code preRotateAround} dispatcher.
     */
    private Double2x3 preRotateAround_general_fma(double angle, double pivotX, double pivotY) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t6 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        return new Double2x3(java.lang.Math.fma(this.m00, _t0, -(this.m10 * _t1)), java.lang.Math.fma(this.m01, _t0, -(this.m11 * _t1)), java.lang.Math.fma(pivotX, _t6, pivotY * _t1) + java.lang.Math.fma(this.m02, _t0, -(this.m12 * _t1)), java.lang.Math.fma(this.m00, _t1, this.m10 * _t0), java.lang.Math.fma(this.m01, _t1, this.m11 * _t0), java.lang.Math.fma(this.m02, _t1, this.m12 * _t0) + java.lang.Math.fma(pivotY, _t6, -(pivotX * _t1)), Joml.BIT_AFFINE);
    }

    /**
     * Private body of {@code preRotateAround}, specialized by runtime matrix properties; reached
     * only through the public {@code preRotateAround} dispatcher.
     */
    private Double2x3 preRotateAround_general_mulAdd(double angle, double pivotX, double pivotY) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t6 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        return new Double2x3(this.m00 * _t0 - this.m10 * _t1, this.m01 * _t0 - this.m11 * _t1, pivotX * _t6 + pivotY * _t1 + (this.m02 * _t0 - this.m12 * _t1), this.m00 * _t1 + this.m10 * _t0, this.m01 * _t1 + this.m11 * _t0, this.m02 * _t1 + this.m12 * _t0 + (pivotY * _t6 - pivotX * _t1), Joml.BIT_AFFINE);
    }

    /**
     * Pre-multiply the rotation {@code angle} about the pivot point ({@code pivotX},
     * {@code pivotY}) onto this matrix, returning the result as a value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code R} the rotation matrix, then the new matrix
     * will be {@code R * M}. So when transforming a vector {@code v} with the new matrix by using
     * {@code R * M * v}, the rotation will be applied last.
     * <p>
     * The pivot sandwich {@code translate(pivot) * R * translate(-pivot)} is evaluated so that its
     * translation part, {@code pivot - R * pivot}, keeps its accuracy for pivots far from the
     * origin.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param angle the angle in radians
     * @param pivotX the {@code x} component of the vector {@code (pivotX, pivotY)}
     * @param pivotY the {@code y} component of the vector {@code (pivotX, pivotY)}
     * @return the resulting matrix
     */
    public Double2x3 preRotateAround(double angle, double pivotX, double pivotY) {
        int p = this.properties;
        if (p < Joml.BIT_ORTHOGONAL) return (org.joml2.internal.FmaSwitch.ON ? preRotateAround_general_fma(angle, pivotX, pivotY) : preRotateAround_general_mulAdd(angle, pivotX, pivotY));
        if (p >= Joml.BIT_IDENTITY) return (org.joml2.internal.FmaSwitch.ON ? preRotateAround_identity_fma(angle, pivotX, pivotY) : preRotateAround_identity_mulAdd(angle, pivotX, pivotY));
        if (p >= Joml.BIT_TRANSLATION) return (org.joml2.internal.FmaSwitch.ON ? preRotateAround_translation_fma(angle, pivotX, pivotY) : preRotateAround_translation_mulAdd(angle, pivotX, pivotY));
        return (org.joml2.internal.FmaSwitch.ON ? preRotateAround_orthogonal_fma(angle, pivotX, pivotY) : preRotateAround_orthogonal_mulAdd(angle, pivotX, pivotY));
    }

    /**
     * Pre-multiply a scaling by {@code v} onto this matrix, returning the result as a value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code S} the scaling matrix, then the new matrix
     * will be {@code S * M}. So when transforming a vector {@code p} with the new matrix by using
     * {@code S * M * p}, the scaling will be applied last.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param v the scale factors
     * @return the resulting matrix
     */
    public Double2x3 preScale(Double2 v) {
        double vX = v.x();
        double vY = v.y();
        int p = this.properties;
        if (p < Joml.BIT_TRANSLATION) return new Double2x3(this.m00 * vX, this.m01 * vX, this.m02 * vX, this.m10 * vY, this.m11 * vY, this.m12 * vY, Joml.BIT_AFFINE);
        if (p >= Joml.BIT_IDENTITY) return new Double2x3(vX, 0.0, 0.0, 0.0, vY, 0.0, Joml.BIT_AFFINE);
        return new Double2x3(vX, 0.0, this.m02 * vX, 0.0, vY, this.m12 * vY, Joml.BIT_AFFINE);
    }

    /**
     * Pre-multiply a scaling by ({@code vX}, {@code vY}) onto this matrix, returning the result as
     * a value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code S} the scaling matrix, then the new matrix
     * will be {@code S * M}. So when transforming a vector {@code v} with the new matrix by using
     * {@code S * M * v}, the scaling will be applied last.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY)}
     * @param vY the {@code y} component of the vector {@code (vX, vY)}
     * @return the resulting matrix
     */
    public Double2x3 preScale(double vX, double vY) {
        int p = this.properties;
        if (p < Joml.BIT_TRANSLATION) return new Double2x3(this.m00 * vX, this.m01 * vX, this.m02 * vX, this.m10 * vY, this.m11 * vY, this.m12 * vY, Joml.BIT_AFFINE);
        if (p >= Joml.BIT_IDENTITY) return new Double2x3(vX, 0.0, 0.0, 0.0, vY, 0.0, Joml.BIT_AFFINE);
        return new Double2x3(vX, 0.0, this.m02 * vX, 0.0, vY, this.m12 * vY, Joml.BIT_AFFINE);
    }

    /**
     * Pre-multiply a scaling by {@code s} onto this matrix, returning the result as a value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code S} the scaling matrix, then the new matrix
     * will be {@code S * M}. So when transforming a vector {@code v} with the new matrix by using
     * {@code S * M * v}, the scaling will be applied last.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param s the uniform scale factor
     * @return the resulting matrix
     */
    public Double2x3 preScale(double s) {
        int p = this.properties;
        if (p < Joml.BIT_TRANSLATION) return new Double2x3(s * this.m00, s * this.m01, s * this.m02, s * this.m10, s * this.m11, s * this.m12, Joml.BIT_AFFINE);
        if (p >= Joml.BIT_IDENTITY) return mul_identity(s);
        return (org.joml2.internal.FmaSwitch.ON ? new Double2x3(s, 0.0, s * this.m02, 0.0, s, s * this.m12, Joml.BIT_AFFINE) : new Double2x3(s, 0.0, s * this.m02, 0.0, s, s * this.m12, Joml.BIT_AFFINE));
    }

    /**
     * Pre-multiply a scaling by {@code s} about the pivot point {@code pivot} onto this matrix,
     * returning the result as a value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code S} the scaling matrix, then the new matrix
     * will be {@code S * M}. So when transforming a vector {@code v} with the new matrix by using
     * {@code S * M * v}, the scaling will be applied last.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param s the uniform scale factor
     * @param pivot the pivot point
     * @return the resulting matrix
     */
    public Double2x3 preScaleAround(double s, Double2 pivot) {
        double pivotX = pivot.x();
        double pivotY = pivot.y();
        if (org.joml2.internal.FmaSwitch.ON) {
            int p = this.properties;
            if (p < Joml.BIT_TRANSLATION) return preScaleAround_general_fma(s, pivotX, pivotY);
            if (p >= Joml.BIT_IDENTITY) {
                double _t0 = 1.0 - s;
                return new Double2x3(s, 0.0, pivotX * _t0, 0.0, s, pivotY * _t0, Joml.BIT_AFFINE);
            }
            return preScaleAround_translation_fma(s, pivotX, pivotY);
        } else {
            int p = this.properties;
            if (p < Joml.BIT_TRANSLATION) return preScaleAround_general_mulAdd(s, pivotX, pivotY);
            if (p >= Joml.BIT_IDENTITY) {
                double _t0 = 1.0 - s;
                return new Double2x3(s, 0.0, pivotX * _t0, 0.0, s, pivotY * _t0, Joml.BIT_AFFINE);
            }
            return preScaleAround_translation_mulAdd(s, pivotX, pivotY);
        }
    }

    /**
     * Private body of {@code preScaleAround}, specialized by runtime matrix properties; reached
     * only through the public {@code preScaleAround} dispatcher.
     */
    private Double2x3 preScaleAround_translation_fma(double s, double pivotX, double pivotY) {
        double _t0 = 1.0 - s;
        return new Double2x3(s, 0.0, java.lang.Math.fma(s, this.m02, pivotX * _t0), 0.0, s, java.lang.Math.fma(s, this.m12, pivotY * _t0), Joml.BIT_AFFINE);
    }

    /**
     * Private body of {@code preScaleAround}, specialized by runtime matrix properties; reached
     * only through the public {@code preScaleAround} dispatcher.
     */
    private Double2x3 preScaleAround_translation_mulAdd(double s, double pivotX, double pivotY) {
        double _t0 = 1.0 - s;
        return new Double2x3(s, 0.0, s * this.m02 + pivotX * _t0, 0.0, s, s * this.m12 + pivotY * _t0, Joml.BIT_AFFINE);
    }

    /**
     * Private body of {@code preScaleAround}, specialized by runtime matrix properties; reached
     * only through the public {@code preScaleAround} dispatcher.
     */
    private Double2x3 preScaleAround_general_fma(double s, double pivotX, double pivotY) {
        double _t0 = 1.0 - s;
        return new Double2x3(s * this.m00, s * this.m01, java.lang.Math.fma(s, this.m02, pivotX * _t0), s * this.m10, s * this.m11, java.lang.Math.fma(s, this.m12, pivotY * _t0), Joml.BIT_AFFINE);
    }

    /**
     * Private body of {@code preScaleAround}, specialized by runtime matrix properties; reached
     * only through the public {@code preScaleAround} dispatcher.
     */
    private Double2x3 preScaleAround_general_mulAdd(double s, double pivotX, double pivotY) {
        double _t0 = 1.0 - s;
        return new Double2x3(s * this.m00, s * this.m01, s * this.m02 + pivotX * _t0, s * this.m10, s * this.m11, s * this.m12 + pivotY * _t0, Joml.BIT_AFFINE);
    }

    /**
     * Pre-multiply a scaling by {@code s} about the pivot point ({@code pivotX}, {@code pivotY})
     * onto this matrix, returning the result as a value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code S} the scaling matrix, then the new matrix
     * will be {@code S * M}. So when transforming a vector {@code v} with the new matrix by using
     * {@code S * M * v}, the scaling will be applied last.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param s the uniform scale factor
     * @param pivotX the {@code x} component of the vector {@code (pivotX, pivotY)}
     * @param pivotY the {@code y} component of the vector {@code (pivotX, pivotY)}
     * @return the resulting matrix
     */
    public Double2x3 preScaleAround(double s, double pivotX, double pivotY) {
        if (org.joml2.internal.FmaSwitch.ON) {
            int p = this.properties;
            if (p < Joml.BIT_TRANSLATION) return preScaleAround_general_fma(s, pivotX, pivotY);
            if (p >= Joml.BIT_IDENTITY) {
                double _t0 = 1.0 - s;
                return new Double2x3(s, 0.0, pivotX * _t0, 0.0, s, pivotY * _t0, Joml.BIT_AFFINE);
            }
            return preScaleAround_translation_fma(s, pivotX, pivotY);
        } else {
            int p = this.properties;
            if (p < Joml.BIT_TRANSLATION) return preScaleAround_general_mulAdd(s, pivotX, pivotY);
            if (p >= Joml.BIT_IDENTITY) {
                double _t0 = 1.0 - s;
                return new Double2x3(s, 0.0, pivotX * _t0, 0.0, s, pivotY * _t0, Joml.BIT_AFFINE);
            }
            return preScaleAround_translation_mulAdd(s, pivotX, pivotY);
        }
    }

    /**
     * Pre-multiply a scaling by {@code s} about the pivot point {@code pivot} onto this matrix,
     * returning the result as a value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code S} the scaling matrix, then the new matrix
     * will be {@code S * M}. So when transforming a vector {@code v} with the new matrix by using
     * {@code S * M * v}, the scaling will be applied last.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param s the scale factors
     * @param pivot the pivot point
     * @return the resulting matrix
     */
    public Double2x3 preScaleAround(Double2 s, Double2 pivot) {
        double sX = s.x();
        double sY = s.y();
        double pivotX = pivot.x();
        double pivotY = pivot.y();
        if (this.properties >= Joml.BIT_IDENTITY) return new Double2x3(sX, 0.0, pivotX * (1.0 - sX), 0.0, sY, pivotY * (1.0 - sY), Joml.BIT_AFFINE);
        return (org.joml2.internal.FmaSwitch.ON ? preScaleAround_general_fma(sX, sY, pivotX, pivotY) : new Double2x3(sX * this.m00, sX * this.m01, pivotX * (1.0 - sX) + sX * this.m02, sY * this.m10, sY * this.m11, pivotY * (1.0 - sY) + sY * this.m12, Joml.BIT_AFFINE));
    }

    /**
     * Private body of {@code preScaleAround}, specialized by runtime matrix properties; reached
     * only through the public {@code preScaleAround} dispatcher.
     */
    private Double2x3 preScaleAround_general_fma(double sX, double sY, double pivotX, double pivotY) {
        return new Double2x3(sX * this.m00, sX * this.m01, java.lang.Math.fma(pivotX, 1.0 - sX, sX * this.m02), sY * this.m10, sY * this.m11, java.lang.Math.fma(pivotY, 1.0 - sY, sY * this.m12), Joml.BIT_AFFINE);
    }

    /**
     * Pre-multiply a scaling by ({@code sX}, {@code sY}) about the pivot point ({@code pivotX},
     * {@code pivotY}) onto this matrix, returning the result as a value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code S} the scaling matrix, then the new matrix
     * will be {@code S * M}. So when transforming a vector {@code v} with the new matrix by using
     * {@code S * M * v}, the scaling will be applied last.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param sX the {@code x} component of the vector {@code (sX, sY)}
     * @param sY the {@code y} component of the vector {@code (sX, sY)}
     * @param pivotX the {@code x} component of the vector {@code (pivotX, pivotY)}
     * @param pivotY the {@code y} component of the vector {@code (pivotX, pivotY)}
     * @return the resulting matrix
     */
    public Double2x3 preScaleAround(double sX, double sY, double pivotX, double pivotY) {
        if (this.properties >= Joml.BIT_IDENTITY) return new Double2x3(sX, 0.0, pivotX * (1.0 - sX), 0.0, sY, pivotY * (1.0 - sY), Joml.BIT_AFFINE);
        return (org.joml2.internal.FmaSwitch.ON ? preScaleAround_general_fma(sX, sY, pivotX, pivotY) : new Double2x3(sX * this.m00, sX * this.m01, pivotX * (1.0 - sX) + sX * this.m02, sY * this.m10, sY * this.m11, pivotY * (1.0 - sY) + sY * this.m12, Joml.BIT_AFFINE));
    }

    /**
     * Pre-multiply a translation by {@code v} onto this matrix, returning the result as a value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code T} the translation matrix, then the new matrix
     * will be {@code T * M}. So when transforming a vector {@code p} with the new matrix by using
     * {@code T * M * p}, the translation will be applied last.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param v the translation offsets
     * @return the resulting matrix
     */
    public Double2x3 preTranslate(Double2 v) {
        double vX = v.x();
        double vY = v.y();
        int p = this.properties;
        if (p < Joml.BIT_ORTHOGONAL) return new Double2x3(this.m00, this.m01, this.m02 + vX, this.m10, this.m11, this.m12 + vY, Joml.BIT_AFFINE);
        if (p >= Joml.BIT_IDENTITY) return new Double2x3(1.0, 0.0, vX, 0.0, 1.0, vY, Joml.BIT_TRANSLATION);
        if (p >= Joml.BIT_TRANSLATION) return new Double2x3(1.0, 0.0, this.m02 + vX, 0.0, 1.0, this.m12 + vY, Joml.BIT_TRANSLATION);
        return new Double2x3(this.m00, this.m01, this.m02 + vX, this.m10, this.m11, this.m12 + vY, Joml.BIT_ORTHOGONAL);
    }

    /**
     * Pre-multiply a translation by ({@code vX}, {@code vY}) onto this matrix, returning the result
     * as a value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code T} the translation matrix, then the new matrix
     * will be {@code T * M}. So when transforming a vector {@code v} with the new matrix by using
     * {@code T * M * v}, the translation will be applied last.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY)}
     * @param vY the {@code y} component of the vector {@code (vX, vY)}
     * @return the resulting matrix
     */
    public Double2x3 preTranslate(double vX, double vY) {
        int p = this.properties;
        if (p < Joml.BIT_ORTHOGONAL) return new Double2x3(this.m00, this.m01, this.m02 + vX, this.m10, this.m11, this.m12 + vY, Joml.BIT_AFFINE);
        if (p >= Joml.BIT_IDENTITY) return new Double2x3(1.0, 0.0, vX, 0.0, 1.0, vY, Joml.BIT_TRANSLATION);
        if (p >= Joml.BIT_TRANSLATION) return new Double2x3(1.0, 0.0, this.m02 + vX, 0.0, 1.0, this.m12 + vY, Joml.BIT_TRANSLATION);
        return new Double2x3(this.m00, this.m01, this.m02 + vX, this.m10, this.m11, this.m12 + vY, Joml.BIT_ORTHOGONAL);
    }

    /**
     * Private body of {@code rotate}, specialized by runtime matrix properties; reached only
     * through the public {@code rotate} dispatcher.
     */
    private Double2x3 rotate_orthogonal_fma(double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        return new Double2x3(java.lang.Math.fma(this.m00, _t0, this.m01 * _t1), java.lang.Math.fma(this.m01, _t0, -(this.m00 * _t1)), this.m02, java.lang.Math.fma(this.m10, _t0, this.m11 * _t1), java.lang.Math.fma(this.m11, _t0, -(this.m10 * _t1)), this.m12, Joml.BIT_ORTHOGONAL);
    }

    /**
     * Private body of {@code rotate}, specialized by runtime matrix properties; reached only
     * through the public {@code rotate} dispatcher.
     */
    private Double2x3 rotate_orthogonal_mulAdd(double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        return new Double2x3(this.m00 * _t0 + this.m01 * _t1, this.m01 * _t0 - this.m00 * _t1, this.m02, this.m10 * _t0 + this.m11 * _t1, this.m11 * _t0 - this.m10 * _t1, this.m12, Joml.BIT_ORTHOGONAL);
    }

    /**
     * Private body of {@code rotate}, specialized by runtime matrix properties; reached only
     * through the public {@code rotate} dispatcher.
     */
    private Double2x3 rotate_general_fma(double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        return new Double2x3(java.lang.Math.fma(this.m00, _t0, this.m01 * _t1), java.lang.Math.fma(this.m01, _t0, -(this.m00 * _t1)), this.m02, java.lang.Math.fma(this.m10, _t0, this.m11 * _t1), java.lang.Math.fma(this.m11, _t0, -(this.m10 * _t1)), this.m12, Joml.BIT_AFFINE);
    }

    /**
     * Private body of {@code rotate}, specialized by runtime matrix properties; reached only
     * through the public {@code rotate} dispatcher.
     */
    private Double2x3 rotate_general_mulAdd(double angle) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        return new Double2x3(this.m00 * _t0 + this.m01 * _t1, this.m01 * _t0 - this.m00 * _t1, this.m02, this.m10 * _t0 + this.m11 * _t1, this.m11 * _t0 - this.m10 * _t1, this.m12, Joml.BIT_AFFINE);
    }

    /**
     * Apply a rotation by {@code angle} to this matrix, returning the result as a value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code R} the rotation matrix, then the new matrix
     * will be {@code M * R}. So when transforming a vector {@code v} with the new matrix by using
     * {@code M * R * v}, the rotation will be applied first.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param angle the angle in radians
     * @return the resulting matrix
     */
    public Double2x3 rotate(double angle) {
        if (org.joml2.internal.FmaSwitch.ON) {
            int p = this.properties;
            if (p < Joml.BIT_ORTHOGONAL) return rotate_general_fma(angle);
            if (p >= Joml.BIT_IDENTITY) {
                double _t0 = Math.cosWithSin(angle);
                double _t1 = Math.sinWithCos(angle);
                return new Double2x3(_t0, -_t1, 0.0, _t1, _t0, 0.0, Joml.BIT_ORTHOGONAL);
            }
            if (p >= Joml.BIT_TRANSLATION) {
                double _t0 = Math.cosWithSin(angle);
                double _t1 = Math.sinWithCos(angle);
                return new Double2x3(_t0, -_t1, this.m02, _t1, _t0, this.m12, Joml.BIT_ORTHOGONAL);
            }
            return rotate_orthogonal_fma(angle);
        } else {
            int p = this.properties;
            if (p < Joml.BIT_ORTHOGONAL) return rotate_general_mulAdd(angle);
            if (p >= Joml.BIT_IDENTITY) {
                double _t0 = Math.cosWithSin(angle);
                double _t1 = Math.sinWithCos(angle);
                return new Double2x3(_t0, -_t1, 0.0, _t1, _t0, 0.0, Joml.BIT_ORTHOGONAL);
            }
            if (p >= Joml.BIT_TRANSLATION) {
                double _t0 = Math.cosWithSin(angle);
                double _t1 = Math.sinWithCos(angle);
                return new Double2x3(_t0, -_t1, this.m02, _t1, _t0, this.m12, Joml.BIT_ORTHOGONAL);
            }
            return rotate_orthogonal_mulAdd(angle);
        }
    }

    /**
     * Apply the rotation {@code angle} about the pivot point {@code pivot} to this matrix,
     * returning the result as a value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code R} the rotation matrix, then the new matrix
     * will be {@code M * R}. So when transforming a vector {@code v} with the new matrix by using
     * {@code M * R * v}, the rotation will be applied first.
     * <p>
     * The pivot sandwich {@code translate(pivot) * R * translate(-pivot)} is evaluated so that its
     * translation part, {@code pivot - R * pivot}, keeps its accuracy for pivots far from the
     * origin.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param angle the angle in radians
     * @param pivot the pivot point
     * @return the resulting matrix
     */
    public Double2x3 rotateAround(double angle, Double2 pivot) {
        double pivotX = pivot.x();
        double pivotY = pivot.y();
        int p = this.properties;
        if (p < Joml.BIT_ORTHOGONAL) return (org.joml2.internal.FmaSwitch.ON ? rotateAround_general_fma(angle, pivotX, pivotY) : rotateAround_general_mulAdd(angle, pivotX, pivotY));
        if (p >= Joml.BIT_IDENTITY) return (org.joml2.internal.FmaSwitch.ON ? preRotateAround_identity_fma(angle, pivotX, pivotY) : preRotateAround_identity_mulAdd(angle, pivotX, pivotY));
        if (p >= Joml.BIT_TRANSLATION) return (org.joml2.internal.FmaSwitch.ON ? rotateAround_translation_fma(angle, pivotX, pivotY) : rotateAround_translation_mulAdd(angle, pivotX, pivotY));
        return (org.joml2.internal.FmaSwitch.ON ? rotateAround_orthogonal_fma(angle, pivotX, pivotY) : rotateAround_orthogonal_mulAdd(angle, pivotX, pivotY));
    }

    /**
     * Private body of {@code rotateAround}, specialized by runtime matrix properties; reached only
     * through the public {@code rotateAround} dispatcher.
     */
    private Double2x3 rotateAround_translation_fma(double angle, double pivotX, double pivotY) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t6 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        return new Double2x3(_t0, -_t1, java.lang.Math.fma(pivotX, _t6, java.lang.Math.fma(pivotY, _t1, this.m02)), _t1, _t0, java.lang.Math.fma(pivotY, _t6, java.lang.Math.fma(-pivotX, _t1, this.m12)), Joml.BIT_ORTHOGONAL);
    }

    /**
     * Private body of {@code rotateAround}, specialized by runtime matrix properties; reached only
     * through the public {@code rotateAround} dispatcher.
     */
    private Double2x3 rotateAround_translation_mulAdd(double angle, double pivotX, double pivotY) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t6 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        return new Double2x3(_t0, -_t1, pivotX * _t6 + (pivotY * _t1 + this.m02), _t1, _t0, pivotY * _t6 + (this.m12 - pivotX * _t1), Joml.BIT_ORTHOGONAL);
    }

    /**
     * Private body of {@code rotateAround}, specialized by runtime matrix properties; reached only
     * through the public {@code rotateAround} dispatcher.
     */
    private Double2x3 rotateAround_orthogonal_fma(double angle, double pivotX, double pivotY) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        double _t10 = java.lang.Math.fma(pivotX, _t9, pivotY * _t1);
        double _t11 = java.lang.Math.fma(pivotY, _t9, -(pivotX * _t1));
        return new Double2x3(java.lang.Math.fma(this.m00, _t0, this.m01 * _t1), java.lang.Math.fma(this.m01, _t0, -(this.m00 * _t1)), java.lang.Math.fma(this.m00, _t10, java.lang.Math.fma(this.m01, _t11, this.m02)), java.lang.Math.fma(this.m10, _t0, this.m11 * _t1), java.lang.Math.fma(this.m11, _t0, -(this.m10 * _t1)), java.lang.Math.fma(this.m10, _t10, java.lang.Math.fma(this.m11, _t11, this.m12)), Joml.BIT_ORTHOGONAL);
    }

    /**
     * Private body of {@code rotateAround}, specialized by runtime matrix properties; reached only
     * through the public {@code rotateAround} dispatcher.
     */
    private Double2x3 rotateAround_orthogonal_mulAdd(double angle, double pivotX, double pivotY) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        double _t10 = pivotX * _t9 + pivotY * _t1;
        double _t11 = pivotY * _t9 - pivotX * _t1;
        return new Double2x3(this.m00 * _t0 + this.m01 * _t1, this.m01 * _t0 - this.m00 * _t1, this.m00 * _t10 + (this.m01 * _t11 + this.m02), this.m10 * _t0 + this.m11 * _t1, this.m11 * _t0 - this.m10 * _t1, this.m10 * _t10 + (this.m11 * _t11 + this.m12), Joml.BIT_ORTHOGONAL);
    }

    /**
     * Private body of {@code rotateAround}, specialized by runtime matrix properties; reached only
     * through the public {@code rotateAround} dispatcher.
     */
    private Double2x3 rotateAround_general_fma(double angle, double pivotX, double pivotY) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        double _t10 = java.lang.Math.fma(pivotX, _t9, pivotY * _t1);
        double _t11 = java.lang.Math.fma(pivotY, _t9, -(pivotX * _t1));
        return new Double2x3(java.lang.Math.fma(this.m00, _t0, this.m01 * _t1), java.lang.Math.fma(this.m01, _t0, -(this.m00 * _t1)), java.lang.Math.fma(this.m00, _t10, java.lang.Math.fma(this.m01, _t11, this.m02)), java.lang.Math.fma(this.m10, _t0, this.m11 * _t1), java.lang.Math.fma(this.m11, _t0, -(this.m10 * _t1)), java.lang.Math.fma(this.m10, _t10, java.lang.Math.fma(this.m11, _t11, this.m12)), Joml.BIT_AFFINE);
    }

    /**
     * Private body of {@code rotateAround}, specialized by runtime matrix properties; reached only
     * through the public {@code rotateAround} dispatcher.
     */
    private Double2x3 rotateAround_general_mulAdd(double angle, double pivotX, double pivotY) {
        double _t0 = Math.cosWithSin(angle);
        double _t1 = Math.sinWithCos(angle);
        double _t9 = _t0 > 0.0 ? _t1 * _t1 / (1.0 + _t0) : 1.0 - _t0;
        double _t10 = pivotX * _t9 + pivotY * _t1;
        double _t11 = pivotY * _t9 - pivotX * _t1;
        return new Double2x3(this.m00 * _t0 + this.m01 * _t1, this.m01 * _t0 - this.m00 * _t1, this.m00 * _t10 + (this.m01 * _t11 + this.m02), this.m10 * _t0 + this.m11 * _t1, this.m11 * _t0 - this.m10 * _t1, this.m10 * _t10 + (this.m11 * _t11 + this.m12), Joml.BIT_AFFINE);
    }

    /**
     * Apply the rotation {@code angle} about the pivot point ({@code pivotX}, {@code pivotY}) to
     * this matrix, returning the result as a value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code R} the rotation matrix, then the new matrix
     * will be {@code M * R}. So when transforming a vector {@code v} with the new matrix by using
     * {@code M * R * v}, the rotation will be applied first.
     * <p>
     * The pivot sandwich {@code translate(pivot) * R * translate(-pivot)} is evaluated so that its
     * translation part, {@code pivot - R * pivot}, keeps its accuracy for pivots far from the
     * origin.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param angle the angle in radians
     * @param pivotX the {@code x} component of the vector {@code (pivotX, pivotY)}
     * @param pivotY the {@code y} component of the vector {@code (pivotX, pivotY)}
     * @return the resulting matrix
     */
    public Double2x3 rotateAround(double angle, double pivotX, double pivotY) {
        int p = this.properties;
        if (p < Joml.BIT_ORTHOGONAL) return (org.joml2.internal.FmaSwitch.ON ? rotateAround_general_fma(angle, pivotX, pivotY) : rotateAround_general_mulAdd(angle, pivotX, pivotY));
        if (p >= Joml.BIT_IDENTITY) return (org.joml2.internal.FmaSwitch.ON ? preRotateAround_identity_fma(angle, pivotX, pivotY) : preRotateAround_identity_mulAdd(angle, pivotX, pivotY));
        if (p >= Joml.BIT_TRANSLATION) return (org.joml2.internal.FmaSwitch.ON ? rotateAround_translation_fma(angle, pivotX, pivotY) : rotateAround_translation_mulAdd(angle, pivotX, pivotY));
        return (org.joml2.internal.FmaSwitch.ON ? rotateAround_orthogonal_fma(angle, pivotX, pivotY) : rotateAround_orthogonal_mulAdd(angle, pivotX, pivotY));
    }

    /**
     * Apply a scaling by {@code v} to this matrix, returning the result as a value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code S} the scaling matrix, then the new matrix
     * will be {@code M * S}. So when transforming a vector {@code p} with the new matrix by using
     * {@code M * S * p}, the scaling will be applied first.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param v the scale factors
     * @return the resulting matrix
     */
    public Double2x3 scale(Double2 v) {
        double vX = v.x();
        double vY = v.y();
        int p = this.properties;
        if (p < Joml.BIT_TRANSLATION) return new Double2x3(this.m00 * vX, this.m01 * vY, this.m02, this.m10 * vX, this.m11 * vY, this.m12, Joml.BIT_AFFINE);
        if (p >= Joml.BIT_IDENTITY) return new Double2x3(vX, 0.0, 0.0, 0.0, vY, 0.0, Joml.BIT_AFFINE);
        return new Double2x3(vX, 0.0, this.m02, 0.0, vY, this.m12, Joml.BIT_AFFINE);
    }

    /**
     * Apply a scaling by ({@code vX}, {@code vY}) to this matrix, returning the result as a value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code S} the scaling matrix, then the new matrix
     * will be {@code M * S}. So when transforming a vector {@code v} with the new matrix by using
     * {@code M * S * v}, the scaling will be applied first.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY)}
     * @param vY the {@code y} component of the vector {@code (vX, vY)}
     * @return the resulting matrix
     */
    public Double2x3 scale(double vX, double vY) {
        int p = this.properties;
        if (p < Joml.BIT_TRANSLATION) return new Double2x3(this.m00 * vX, this.m01 * vY, this.m02, this.m10 * vX, this.m11 * vY, this.m12, Joml.BIT_AFFINE);
        if (p >= Joml.BIT_IDENTITY) return new Double2x3(vX, 0.0, 0.0, 0.0, vY, 0.0, Joml.BIT_AFFINE);
        return new Double2x3(vX, 0.0, this.m02, 0.0, vY, this.m12, Joml.BIT_AFFINE);
    }

    /**
     * Private body of {@code scale}, specialized by runtime matrix properties; reached only through
     * the public {@code scale} dispatcher.
     */
    private Double2x3 scale_translation(double s) {
        return new Double2x3(s, 0.0, this.m02, 0.0, s, this.m12, Joml.BIT_AFFINE);
    }

    /**
     * Private body of {@code scale}, specialized by runtime matrix properties; reached only through
     * the public {@code scale} dispatcher.
     */
    private Double2x3 scale_general(double s) {
        return new Double2x3(s * this.m00, s * this.m01, this.m02, s * this.m10, s * this.m11, this.m12, Joml.BIT_AFFINE);
    }

    /**
     * Apply a scaling by {@code s} to this matrix, returning the result as a value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code S} the scaling matrix, then the new matrix
     * will be {@code M * S}. So when transforming a vector {@code v} with the new matrix by using
     * {@code M * S * v}, the scaling will be applied first.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param s the uniform scale factor
     * @return the resulting matrix
     */
    public Double2x3 scale(double s) {
        int p = this.properties;
        if (p < Joml.BIT_TRANSLATION) return scale_general(s);
        if (p >= Joml.BIT_IDENTITY) return mul_identity(s);
        return scale_translation(s);
    }

    /**
     * Apply a scaling by {@code s} about the pivot point {@code pivot} to this matrix, returning
     * the result as a value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code S} the scaling matrix, then the new matrix
     * will be {@code M * S}. So when transforming a vector {@code v} with the new matrix by using
     * {@code M * S * v}, the scaling will be applied first.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param s the uniform scale factor
     * @param pivot the pivot point
     * @return the resulting matrix
     */
    public Double2x3 scaleAround(double s, Double2 pivot) {
        double pivotX = pivot.x();
        double pivotY = pivot.y();
        if (org.joml2.internal.FmaSwitch.ON) {
            int p = this.properties;
            if (p >= Joml.BIT_IDENTITY) {
                double _t0 = 1.0 - s;
                return new Double2x3(s, 0.0, pivotX * _t0, 0.0, s, pivotY * _t0, Joml.BIT_AFFINE);
            }
            if (p >= Joml.BIT_TRANSLATION) return scaleAround_translation_fma(s, pivotX, pivotY);
            return scaleAround_orthogonal_fma(s, pivotX, pivotY);
        } else {
            int p = this.properties;
            if (p >= Joml.BIT_IDENTITY) {
                double _t0 = 1.0 - s;
                return new Double2x3(s, 0.0, pivotX * _t0, 0.0, s, pivotY * _t0, Joml.BIT_AFFINE);
            }
            if (p >= Joml.BIT_TRANSLATION) return scaleAround_translation_mulAdd(s, pivotX, pivotY);
            return scaleAround_orthogonal_mulAdd(s, pivotX, pivotY);
        }
    }

    /**
     * Private body of {@code scaleAround}, specialized by runtime matrix properties; reached only
     * through the public {@code scaleAround} dispatcher.
     */
    private Double2x3 scaleAround_translation_fma(double s, double pivotX, double pivotY) {
        double _t0 = 1.0 - s;
        return new Double2x3(s, 0.0, java.lang.Math.fma(pivotX, _t0, this.m02), 0.0, s, java.lang.Math.fma(pivotY, _t0, this.m12), Joml.BIT_AFFINE);
    }

    /**
     * Private body of {@code scaleAround}, specialized by runtime matrix properties; reached only
     * through the public {@code scaleAround} dispatcher.
     */
    private Double2x3 scaleAround_translation_mulAdd(double s, double pivotX, double pivotY) {
        double _t0 = 1.0 - s;
        return new Double2x3(s, 0.0, pivotX * _t0 + this.m02, 0.0, s, pivotY * _t0 + this.m12, Joml.BIT_AFFINE);
    }

    /**
     * Private body of {@code scaleAround}, specialized by runtime matrix properties; reached only
     * through the public {@code scaleAround} dispatcher.
     */
    private Double2x3 scaleAround_orthogonal_fma(double s, double pivotX, double pivotY) {
        double _t0 = 1.0 - s;
        double _t1 = pivotX * _t0;
        double _t2 = pivotY * _t0;
        return new Double2x3(s * this.m00, s * this.m01, java.lang.Math.fma(this.m00, _t1, java.lang.Math.fma(this.m01, _t2, this.m02)), s * this.m10, s * this.m11, java.lang.Math.fma(this.m10, _t1, java.lang.Math.fma(this.m11, _t2, this.m12)), Joml.BIT_AFFINE);
    }

    /**
     * Private body of {@code scaleAround}, specialized by runtime matrix properties; reached only
     * through the public {@code scaleAround} dispatcher.
     */
    private Double2x3 scaleAround_orthogonal_mulAdd(double s, double pivotX, double pivotY) {
        double _t0 = 1.0 - s;
        double _t1 = pivotX * _t0;
        double _t2 = pivotY * _t0;
        return new Double2x3(s * this.m00, s * this.m01, this.m00 * _t1 + (this.m01 * _t2 + this.m02), s * this.m10, s * this.m11, this.m10 * _t1 + (this.m11 * _t2 + this.m12), Joml.BIT_AFFINE);
    }

    /**
     * Apply a scaling by {@code s} about the pivot point ({@code pivotX}, {@code pivotY}) to this
     * matrix, returning the result as a value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code S} the scaling matrix, then the new matrix
     * will be {@code M * S}. So when transforming a vector {@code v} with the new matrix by using
     * {@code M * S * v}, the scaling will be applied first.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param s the uniform scale factor
     * @param pivotX the {@code x} component of the vector {@code (pivotX, pivotY)}
     * @param pivotY the {@code y} component of the vector {@code (pivotX, pivotY)}
     * @return the resulting matrix
     */
    public Double2x3 scaleAround(double s, double pivotX, double pivotY) {
        if (org.joml2.internal.FmaSwitch.ON) {
            int p = this.properties;
            if (p >= Joml.BIT_IDENTITY) {
                double _t0 = 1.0 - s;
                return new Double2x3(s, 0.0, pivotX * _t0, 0.0, s, pivotY * _t0, Joml.BIT_AFFINE);
            }
            if (p >= Joml.BIT_TRANSLATION) return scaleAround_translation_fma(s, pivotX, pivotY);
            return scaleAround_orthogonal_fma(s, pivotX, pivotY);
        } else {
            int p = this.properties;
            if (p >= Joml.BIT_IDENTITY) {
                double _t0 = 1.0 - s;
                return new Double2x3(s, 0.0, pivotX * _t0, 0.0, s, pivotY * _t0, Joml.BIT_AFFINE);
            }
            if (p >= Joml.BIT_TRANSLATION) return scaleAround_translation_mulAdd(s, pivotX, pivotY);
            return scaleAround_orthogonal_mulAdd(s, pivotX, pivotY);
        }
    }

    /**
     * Apply a scaling by {@code s} about the pivot point {@code pivot} to this matrix, returning
     * the result as a value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code S} the scaling matrix, then the new matrix
     * will be {@code M * S}. So when transforming a vector {@code v} with the new matrix by using
     * {@code M * S * v}, the scaling will be applied first.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param s the scale factors
     * @param pivot the pivot point
     * @return the resulting matrix
     */
    public Double2x3 scaleAround(Double2 s, Double2 pivot) {
        double sX = s.x();
        double sY = s.y();
        double pivotX = pivot.x();
        double pivotY = pivot.y();
        int p = this.properties;
        if (p >= Joml.BIT_IDENTITY) return new Double2x3(sX, 0.0, pivotX * (1.0 - sX), 0.0, sY, pivotY * (1.0 - sY), Joml.BIT_AFFINE);
        if (p >= Joml.BIT_TRANSLATION) return (org.joml2.internal.FmaSwitch.ON ? scaleAround_translation_fma(sX, sY, pivotX, pivotY) : new Double2x3(sX, 0.0, pivotX * (1.0 - sX) + this.m02, 0.0, sY, pivotY * (1.0 - sY) + this.m12, Joml.BIT_AFFINE));
        return (org.joml2.internal.FmaSwitch.ON ? scaleAround_orthogonal_fma(sX, sY, pivotX, pivotY) : scaleAround_orthogonal_mulAdd(sX, sY, pivotX, pivotY));
    }

    /**
     * Private body of {@code scaleAround}, specialized by runtime matrix properties; reached only
     * through the public {@code scaleAround} dispatcher.
     */
    private Double2x3 scaleAround_translation_fma(double sX, double sY, double pivotX, double pivotY) {
        return new Double2x3(sX, 0.0, java.lang.Math.fma(pivotX, 1.0 - sX, this.m02), 0.0, sY, java.lang.Math.fma(pivotY, 1.0 - sY, this.m12), Joml.BIT_AFFINE);
    }

    /**
     * Private body of {@code scaleAround}, specialized by runtime matrix properties; reached only
     * through the public {@code scaleAround} dispatcher.
     */
    private Double2x3 scaleAround_orthogonal_fma(double sX, double sY, double pivotX, double pivotY) {
        double _t2 = pivotX * (1.0 - sX);
        double _t3 = pivotY * (1.0 - sY);
        return new Double2x3(sX * this.m00, sY * this.m01, java.lang.Math.fma(this.m00, _t2, java.lang.Math.fma(this.m01, _t3, this.m02)), sX * this.m10, sY * this.m11, java.lang.Math.fma(this.m10, _t2, java.lang.Math.fma(this.m11, _t3, this.m12)), Joml.BIT_AFFINE);
    }

    /**
     * Private body of {@code scaleAround}, specialized by runtime matrix properties; reached only
     * through the public {@code scaleAround} dispatcher.
     */
    private Double2x3 scaleAround_orthogonal_mulAdd(double sX, double sY, double pivotX, double pivotY) {
        double _t2 = pivotX * (1.0 - sX);
        double _t3 = pivotY * (1.0 - sY);
        return new Double2x3(sX * this.m00, sY * this.m01, this.m00 * _t2 + (this.m01 * _t3 + this.m02), sX * this.m10, sY * this.m11, this.m10 * _t2 + (this.m11 * _t3 + this.m12), Joml.BIT_AFFINE);
    }

    /**
     * Apply a scaling by ({@code sX}, {@code sY}) about the pivot point ({@code pivotX},
     * {@code pivotY}) to this matrix, returning the result as a value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code S} the scaling matrix, then the new matrix
     * will be {@code M * S}. So when transforming a vector {@code v} with the new matrix by using
     * {@code M * S * v}, the scaling will be applied first.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param sX the {@code x} component of the vector {@code (sX, sY)}
     * @param sY the {@code y} component of the vector {@code (sX, sY)}
     * @param pivotX the {@code x} component of the vector {@code (pivotX, pivotY)}
     * @param pivotY the {@code y} component of the vector {@code (pivotX, pivotY)}
     * @return the resulting matrix
     */
    public Double2x3 scaleAround(double sX, double sY, double pivotX, double pivotY) {
        int p = this.properties;
        if (p >= Joml.BIT_IDENTITY) return new Double2x3(sX, 0.0, pivotX * (1.0 - sX), 0.0, sY, pivotY * (1.0 - sY), Joml.BIT_AFFINE);
        if (p >= Joml.BIT_TRANSLATION) return (org.joml2.internal.FmaSwitch.ON ? scaleAround_translation_fma(sX, sY, pivotX, pivotY) : new Double2x3(sX, 0.0, pivotX * (1.0 - sX) + this.m02, 0.0, sY, pivotY * (1.0 - sY) + this.m12, Joml.BIT_AFFINE));
        return (org.joml2.internal.FmaSwitch.ON ? scaleAround_orthogonal_fma(sX, sY, pivotX, pivotY) : scaleAround_orthogonal_mulAdd(sX, sY, pivotX, pivotY));
    }

    /**
     * Apply a translation by {@code v} to this matrix, returning the result as a value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code T} the translation matrix, then the new matrix
     * will be {@code M * T}. So when transforming a vector {@code p} with the new matrix by using
     * {@code M * T * p}, the translation will be applied first.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param v the translation offsets
     * @return the resulting matrix
     */
    public Double2x3 translate(Double2 v) {
        double vX = v.x();
        double vY = v.y();
        if (org.joml2.internal.FmaSwitch.ON) {
            int p = this.properties;
            if (p < Joml.BIT_ORTHOGONAL) return translate_general_fma(vX, vY);
            if (p >= Joml.BIT_IDENTITY) return new Double2x3(1.0, 0.0, vX, 0.0, 1.0, vY, Joml.BIT_TRANSLATION);
            if (p >= Joml.BIT_TRANSLATION) return new Double2x3(1.0, 0.0, this.m02 + vX, 0.0, 1.0, this.m12 + vY, Joml.BIT_TRANSLATION);
            return translate_orthogonal_fma(vX, vY);
        } else {
            int p = this.properties;
            if (p < Joml.BIT_ORTHOGONAL) return new Double2x3(this.m00, this.m01, this.m00 * vX + (this.m01 * vY + this.m02), this.m10, this.m11, this.m10 * vX + (this.m11 * vY + this.m12), Joml.BIT_AFFINE);
            if (p >= Joml.BIT_IDENTITY) return new Double2x3(1.0, 0.0, vX, 0.0, 1.0, vY, Joml.BIT_TRANSLATION);
            if (p >= Joml.BIT_TRANSLATION) return new Double2x3(1.0, 0.0, this.m02 + vX, 0.0, 1.0, this.m12 + vY, Joml.BIT_TRANSLATION);
            return new Double2x3(this.m00, this.m01, this.m00 * vX + (this.m01 * vY + this.m02), this.m10, this.m11, this.m10 * vX + (this.m11 * vY + this.m12), Joml.BIT_ORTHOGONAL);
        }
    }

    /**
     * Private body of {@code translate}, specialized by runtime matrix properties; reached only
     * through the public {@code translate} dispatcher.
     */
    private Double2x3 translate_orthogonal_fma(double vX, double vY) {
        return new Double2x3(this.m00, this.m01, java.lang.Math.fma(this.m00, vX, java.lang.Math.fma(this.m01, vY, this.m02)), this.m10, this.m11, java.lang.Math.fma(this.m10, vX, java.lang.Math.fma(this.m11, vY, this.m12)), Joml.BIT_ORTHOGONAL);
    }

    /**
     * Private body of {@code translate}, specialized by runtime matrix properties; reached only
     * through the public {@code translate} dispatcher.
     */
    private Double2x3 translate_general_fma(double vX, double vY) {
        return new Double2x3(this.m00, this.m01, java.lang.Math.fma(this.m00, vX, java.lang.Math.fma(this.m01, vY, this.m02)), this.m10, this.m11, java.lang.Math.fma(this.m10, vX, java.lang.Math.fma(this.m11, vY, this.m12)), Joml.BIT_AFFINE);
    }

    /**
     * Apply a translation by ({@code vX}, {@code vY}) to this matrix, returning the result as a
     * value.
     * <p>
     * If {@code M} is {@code this} matrix and {@code T} the translation matrix, then the new matrix
     * will be {@code M * T}. So when transforming a vector {@code v} with the new matrix by using
     * {@code M * T * v}, the translation will be applied first.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param vX the {@code x} component of the translation offsets {@code (vX, vY)}
     * @param vY the {@code y} component of the translation offsets {@code (vX, vY)}
     * @return the resulting matrix
     */
    public Double2x3 translate(double vX, double vY) {
        if (org.joml2.internal.FmaSwitch.ON) {
            int p = this.properties;
            if (p < Joml.BIT_ORTHOGONAL) return translate_general_fma(vX, vY);
            if (p >= Joml.BIT_IDENTITY) return new Double2x3(1.0, 0.0, vX, 0.0, 1.0, vY, Joml.BIT_TRANSLATION);
            if (p >= Joml.BIT_TRANSLATION) return new Double2x3(1.0, 0.0, this.m02 + vX, 0.0, 1.0, this.m12 + vY, Joml.BIT_TRANSLATION);
            return translate_orthogonal_fma(vX, vY);
        } else {
            int p = this.properties;
            if (p < Joml.BIT_ORTHOGONAL) return new Double2x3(this.m00, this.m01, this.m00 * vX + (this.m01 * vY + this.m02), this.m10, this.m11, this.m10 * vX + (this.m11 * vY + this.m12), Joml.BIT_AFFINE);
            if (p >= Joml.BIT_IDENTITY) return new Double2x3(1.0, 0.0, vX, 0.0, 1.0, vY, Joml.BIT_TRANSLATION);
            if (p >= Joml.BIT_TRANSLATION) return new Double2x3(1.0, 0.0, this.m02 + vX, 0.0, 1.0, this.m12 + vY, Joml.BIT_TRANSLATION);
            return new Double2x3(this.m00, this.m01, this.m00 * vX + (this.m01 * vY + this.m02), this.m10, this.m11, this.m10 * vX + (this.m11 * vY + this.m12), Joml.BIT_ORTHOGONAL);
        }
    }

    /**
     * Unproject the given window coordinates into object space using this matrix (which is inverted
     * internally) and the given viewport, returning the result as a value.
     * <p>
     * Valid input: this matrix must be invertible; each component of the size of {@code viewport}
     * must be non-zero.
     *
     * @param winCoords the window coordinates {@code (x, y)} to unproject
     * @param viewport the viewport {@code [x, y, width, height]}
     * @return the resulting vector
     */
    public Double2 unproject(Double2 winCoords, Double4 viewport) {
        double winCoordsX = winCoords.x();
        double winCoordsY = winCoords.y();
        double viewportX = viewport.x();
        double viewportY = viewport.y();
        double viewportZ = viewport.z();
        double viewportW = viewport.w();
        if (org.joml2.internal.FmaSwitch.ON) {
            int p = this.properties;
            if (p < Joml.BIT_ORTHOGONAL) return unproject_general_fma(winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
            if (p >= Joml.BIT_IDENTITY) return new Double2(2.0 * (winCoordsX - viewportX) / viewportZ - 1.0, 2.0 * (winCoordsY - viewportY) / viewportW - 1.0);
            if (p >= Joml.BIT_TRANSLATION) return unproject_translation(winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
            return unproject_orthogonal_fma(winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        } else {
            int p = this.properties;
            if (p < Joml.BIT_ORTHOGONAL) return unproject_general_mulAdd(winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
            if (p >= Joml.BIT_IDENTITY) return new Double2(2.0 * (winCoordsX - viewportX) / viewportZ - 1.0, 2.0 * (winCoordsY - viewportY) / viewportW - 1.0);
            if (p >= Joml.BIT_TRANSLATION) return unproject_translation(winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
            return unproject_orthogonal_mulAdd(winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        }
    }

    /**
     * Private body of {@code unproject}, specialized by runtime matrix properties; reached only
     * through the public {@code unproject} dispatcher.
     */
    private Double2 unproject_translation(double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        return new Double2(2.0 * (winCoordsX - viewportX) / viewportZ - 1.0 - this.m02, 2.0 * (winCoordsY - viewportY) / viewportW - 1.0 - this.m12);
    }

    /**
     * Private body of {@code unproject}, specialized by runtime matrix properties; reached only
     * through the public {@code unproject} dispatcher.
     */
    private Double2 unproject_orthogonal_fma(double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        double _t10 = 2.0 * (winCoordsY - viewportY) / viewportW - 1.0 - this.m12;
        double _t11 = 2.0 * (winCoordsX - viewportX) / viewportZ - 1.0 - this.m02;
        double _t12 = this.m11 * _t11;
        double _t14 = -(this.m10 * _t11);
        return new Double2(java.lang.Math.fma(this.m10, _t10, _t12) + java.lang.Math.fma(this.m11, _t11, -_t12), java.lang.Math.fma(this.m11, _t10, _t14) - java.lang.Math.fma(this.m10, _t11, _t14));
    }

    /**
     * Private body of {@code unproject}, specialized by runtime matrix properties; reached only
     * through the public {@code unproject} dispatcher.
     */
    private Double2 unproject_orthogonal_mulAdd(double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        double _t10 = 2.0 * (winCoordsY - viewportY) / viewportW - 1.0 - this.m12;
        double _t11 = 2.0 * (winCoordsX - viewportX) / viewportZ - 1.0 - this.m02;
        double _t12 = this.m11 * _t11;
        double _t14 = -(this.m10 * _t11);
        return new Double2(this.m10 * _t10 + _t12 + (this.m11 * _t11 - _t12), this.m11 * _t10 + _t14 - (this.m10 * _t11 + _t14));
    }

    /**
     * Private body of {@code unproject}, specialized by runtime matrix properties; reached only
     * through the public {@code unproject} dispatcher.
     */
    private Double2 unproject_general_fma(double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        double _t3 = -(this.m01 * this.m10);
        double _t14 = 2.0 * (winCoordsX - viewportX) / viewportZ - 1.0 - this.m02;
        double _t15 = 2.0 * (winCoordsY - viewportY) / viewportW - 1.0 - this.m12;
        double _t18 = -(this.m01 * _t15);
        double _t19 = -(this.m10 * _t14);
        double _t20_inv = 1.0 / (java.lang.Math.fma(this.m00, this.m11, _t3) - java.lang.Math.fma(this.m01, this.m10, _t3));
        return new Double2((java.lang.Math.fma(this.m11, _t14, _t18) - java.lang.Math.fma(this.m01, _t15, _t18)) * _t20_inv, (java.lang.Math.fma(this.m00, _t15, _t19) - java.lang.Math.fma(this.m10, _t14, _t19)) * _t20_inv);
    }

    /**
     * Private body of {@code unproject}, specialized by runtime matrix properties; reached only
     * through the public {@code unproject} dispatcher.
     */
    private Double2 unproject_general_mulAdd(double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        double _t3 = -(this.m01 * this.m10);
        double _t14 = 2.0 * (winCoordsX - viewportX) / viewportZ - 1.0 - this.m02;
        double _t15 = 2.0 * (winCoordsY - viewportY) / viewportW - 1.0 - this.m12;
        double _t18 = -(this.m01 * _t15);
        double _t19 = -(this.m10 * _t14);
        double _t20_inv = 1.0 / (this.m00 * this.m11 + _t3 - (this.m01 * this.m10 + _t3));
        return new Double2((this.m11 * _t14 + _t18 - (this.m01 * _t15 + _t18)) * _t20_inv, (this.m00 * _t15 + _t19 - (this.m10 * _t14 + _t19)) * _t20_inv);
    }

    /**
     * Unproject the given window coordinates into object space using this matrix (which is inverted
     * internally) and the given viewport, returning the result as a value.
     * <p>
     * Valid input: this matrix must be invertible; each component of the size of
     * {@code (viewportX, viewportY, viewportZ, viewportW)} must be non-zero.
     *
     * @param winCoordsX the {@code x} component of the window coordinates {@code (x, y)} to
     *        unproject
     * @param winCoordsY the {@code y} component of the window coordinates {@code (x, y)} to
     *        unproject
     * @param viewportX the x coordinate of the corner of the viewport
     *        {@code (viewportX, viewportY, viewportZ, viewportW)} (x, y, width, height)
     * @param viewportY the y coordinate of the corner of the viewport
     *        {@code (viewportX, viewportY, viewportZ, viewportW)} (x, y, width, height)
     * @param viewportZ the width of the viewport
     *        {@code (viewportX, viewportY, viewportZ, viewportW)} (x, y, width, height)
     * @param viewportW the height of the viewport
     *        {@code (viewportX, viewportY, viewportZ, viewportW)} (x, y, width, height)
     * @return the resulting vector
     */
    public Double2 unproject(double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        if (org.joml2.internal.FmaSwitch.ON) {
            int p = this.properties;
            if (p < Joml.BIT_ORTHOGONAL) return unproject_general_fma(winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
            if (p >= Joml.BIT_IDENTITY) return new Double2(2.0 * (winCoordsX - viewportX) / viewportZ - 1.0, 2.0 * (winCoordsY - viewportY) / viewportW - 1.0);
            if (p >= Joml.BIT_TRANSLATION) return unproject_translation(winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
            return unproject_orthogonal_fma(winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        } else {
            int p = this.properties;
            if (p < Joml.BIT_ORTHOGONAL) return unproject_general_mulAdd(winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
            if (p >= Joml.BIT_IDENTITY) return new Double2(2.0 * (winCoordsX - viewportX) / viewportZ - 1.0, 2.0 * (winCoordsY - viewportY) / viewportW - 1.0);
            if (p >= Joml.BIT_TRANSLATION) return unproject_translation(winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
            return unproject_orthogonal_mulAdd(winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        }
    }

    /**
     * Unproject the given window coordinates into object space using this matrix (which is assumed
     * to be the inverse of a projection-view matrix) and the given viewport, returning the result
     * as a value.
     * <p>
     * Valid input: each component of the size of {@code viewport} must be non-zero.
     *
     * @param winCoords the window coordinates {@code (x, y)} to unproject
     * @param viewport the viewport {@code [x, y, width, height]}
     * @return the resulting vector
     */
    public Double2 unprojectInv(Double2 winCoords, Double4 viewport) {
        double winCoordsX = winCoords.x();
        double winCoordsY = winCoords.y();
        double viewportX = viewport.x();
        double viewportY = viewport.y();
        double viewportZ = viewport.z();
        double viewportW = viewport.w();
        if (org.joml2.internal.FmaSwitch.ON) {
            int p = this.properties;
            if (p >= Joml.BIT_IDENTITY) return new Double2(2.0 * (winCoordsX - viewportX) / viewportZ - 1.0, 2.0 * (winCoordsY - viewportY) / viewportW - 1.0);
            if (p >= Joml.BIT_TRANSLATION) return new Double2(this.m02 + (2.0 * (winCoordsX - viewportX) / viewportZ - 1.0), this.m12 + (2.0 * (winCoordsY - viewportY) / viewportW - 1.0));
            return unprojectInv_orthogonal_fma(winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        } else {
            int p = this.properties;
            if (p >= Joml.BIT_IDENTITY) return new Double2(2.0 * (winCoordsX - viewportX) / viewportZ - 1.0, 2.0 * (winCoordsY - viewportY) / viewportW - 1.0);
            if (p >= Joml.BIT_TRANSLATION) return new Double2(this.m02 + (2.0 * (winCoordsX - viewportX) / viewportZ - 1.0), this.m12 + (2.0 * (winCoordsY - viewportY) / viewportW - 1.0));
            return unprojectInv_orthogonal_mulAdd(winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        }
    }

    /**
     * Private body of {@code unprojectInv}, specialized by runtime matrix properties. Shared by 2
     * identical private paths of {@code unprojectInv}; reached only through it.
     */
    private Double2 unprojectInv_orthogonal_fma(double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        double _t6 = 2.0 * (winCoordsX - viewportX) / viewportZ - 1.0;
        double _t7 = 2.0 * (winCoordsY - viewportY) / viewportW - 1.0;
        return new Double2(java.lang.Math.fma(this.m00, _t6, java.lang.Math.fma(this.m01, _t7, this.m02)), java.lang.Math.fma(this.m10, _t6, java.lang.Math.fma(this.m11, _t7, this.m12)));
    }

    /**
     * Private body of {@code unprojectInv}, specialized by runtime matrix properties. Shared by 2
     * identical private paths of {@code unprojectInv}; reached only through it.
     */
    private Double2 unprojectInv_orthogonal_mulAdd(double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        double _t6 = 2.0 * (winCoordsX - viewportX) / viewportZ - 1.0;
        double _t7 = 2.0 * (winCoordsY - viewportY) / viewportW - 1.0;
        return new Double2(this.m00 * _t6 + (this.m01 * _t7 + this.m02), this.m10 * _t6 + (this.m11 * _t7 + this.m12));
    }

    /**
     * Unproject the given window coordinates into object space using this matrix (which is assumed
     * to be the inverse of a projection-view matrix) and the given viewport, returning the result
     * as a value.
     * <p>
     * Valid input: each component of the size of
     * {@code (viewportX, viewportY, viewportZ, viewportW)} must be non-zero.
     *
     * @param winCoordsX the {@code x} component of the window coordinates {@code (x, y)} to
     *        unproject
     * @param winCoordsY the {@code y} component of the window coordinates {@code (x, y)} to
     *        unproject
     * @param viewportX the x coordinate of the corner of the viewport
     *        {@code (viewportX, viewportY, viewportZ, viewportW)} (x, y, width, height)
     * @param viewportY the y coordinate of the corner of the viewport
     *        {@code (viewportX, viewportY, viewportZ, viewportW)} (x, y, width, height)
     * @param viewportZ the width of the viewport
     *        {@code (viewportX, viewportY, viewportZ, viewportW)} (x, y, width, height)
     * @param viewportW the height of the viewport
     *        {@code (viewportX, viewportY, viewportZ, viewportW)} (x, y, width, height)
     * @return the resulting vector
     */
    public Double2 unprojectInv(double winCoordsX, double winCoordsY, double viewportX, double viewportY, double viewportZ, double viewportW) {
        if (org.joml2.internal.FmaSwitch.ON) {
            int p = this.properties;
            if (p >= Joml.BIT_IDENTITY) return new Double2(2.0 * (winCoordsX - viewportX) / viewportZ - 1.0, 2.0 * (winCoordsY - viewportY) / viewportW - 1.0);
            if (p >= Joml.BIT_TRANSLATION) return new Double2(this.m02 + (2.0 * (winCoordsX - viewportX) / viewportZ - 1.0), this.m12 + (2.0 * (winCoordsY - viewportY) / viewportW - 1.0));
            return unprojectInv_orthogonal_fma(winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        } else {
            int p = this.properties;
            if (p >= Joml.BIT_IDENTITY) return new Double2(2.0 * (winCoordsX - viewportX) / viewportZ - 1.0, 2.0 * (winCoordsY - viewportY) / viewportW - 1.0);
            if (p >= Joml.BIT_TRANSLATION) return new Double2(this.m02 + (2.0 * (winCoordsX - viewportX) / viewportZ - 1.0), this.m12 + (2.0 * (winCoordsY - viewportY) / viewportW - 1.0));
            return unprojectInv_orthogonal_mulAdd(winCoordsX, winCoordsY, viewportX, viewportY, viewportZ, viewportW);
        }
    }

    /**
     * Multiply this matrix by the given vector, i.e. compute the matrix-vector product
     * {@code this * v}, returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param v the right operand of the product
     * @return the resulting vector
     */
    public Double2 mul(Double3 v) {
        double vX = v.x();
        double vY = v.y();
        double vZ = v.z();
        if (org.joml2.internal.FmaSwitch.ON) {
            int p = this.properties;
            if (p < Joml.BIT_TRANSLATION) return mul_general_fma(vX, vY, vZ);
            if (p >= Joml.BIT_IDENTITY) return new Double2(vX, vY);
            return new Double2(java.lang.Math.fma(this.m02, vZ, vX), java.lang.Math.fma(this.m12, vZ, vY));
        } else {
            int p = this.properties;
            if (p < Joml.BIT_TRANSLATION) return new Double2(this.m02 * vZ + (this.m00 * vX + this.m01 * vY), this.m12 * vZ + (this.m10 * vX + this.m11 * vY));
            if (p >= Joml.BIT_IDENTITY) return new Double2(vX, vY);
            return new Double2(this.m02 * vZ + vX, this.m12 * vZ + vY);
        }
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Double2 mul_general_fma(double vX, double vY, double vZ) {
        return new Double2(java.lang.Math.fma(this.m02, vZ, java.lang.Math.fma(this.m00, vX, this.m01 * vY)), java.lang.Math.fma(this.m12, vZ, java.lang.Math.fma(this.m10, vX, this.m11 * vY)));
    }

    /**
     * Multiply this matrix by the given vector, i.e. compute the matrix-vector product
     * {@code this * v}, returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ)}
     * @return the resulting vector
     */
    public Double2 mul(double vX, double vY, double vZ) {
        if (org.joml2.internal.FmaSwitch.ON) {
            int p = this.properties;
            if (p < Joml.BIT_TRANSLATION) return mul_general_fma(vX, vY, vZ);
            if (p >= Joml.BIT_IDENTITY) return new Double2(vX, vY);
            return new Double2(java.lang.Math.fma(this.m02, vZ, vX), java.lang.Math.fma(this.m12, vZ, vY));
        } else {
            int p = this.properties;
            if (p < Joml.BIT_TRANSLATION) return new Double2(this.m02 * vZ + (this.m00 * vX + this.m01 * vY), this.m12 * vZ + (this.m10 * vX + this.m11 * vY));
            if (p >= Joml.BIT_IDENTITY) return new Double2(vX, vY);
            return new Double2(this.m02 * vZ + vX, this.m12 * vZ + vY);
        }
    }

    /**
     * Transform the given direction by this matrix, ignoring any translation, returning the result
     * as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param v the direction to transform
     * @return the resulting vector
     */
    public Double2 transformDirection(Double2 v) {
        double vX = v.x();
        double vY = v.y();
        if (org.joml2.internal.FmaSwitch.ON) {
            if (this.properties >= Joml.BIT_TRANSLATION) return new Double2(vX, vY);
            return transformDirection_general_fma(vX, vY);
        } else {
            if (this.properties >= Joml.BIT_TRANSLATION) return new Double2(vX, vY);
            return new Double2(this.m00 * vX + this.m01 * vY, this.m10 * vX + this.m11 * vY);
        }
    }

    /**
     * Private body of {@code transformDirection}, specialized by runtime matrix properties; reached
     * only through the public {@code transformDirection} dispatcher.
     */
    private Double2 transformDirection_general_fma(double vX, double vY) {
        return new Double2(java.lang.Math.fma(this.m00, vX, this.m01 * vY), java.lang.Math.fma(this.m10, vX, this.m11 * vY));
    }

    /**
     * Transform the given direction by this matrix, ignoring any translation, returning the result
     * as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY)}
     * @param vY the {@code y} component of the vector {@code (vX, vY)}
     * @return the resulting vector
     */
    public Double2 transformDirection(double vX, double vY) {
        if (org.joml2.internal.FmaSwitch.ON) {
            if (this.properties >= Joml.BIT_TRANSLATION) return new Double2(vX, vY);
            return transformDirection_general_fma(vX, vY);
        } else {
            if (this.properties >= Joml.BIT_TRANSLATION) return new Double2(vX, vY);
            return new Double2(this.m00 * vX + this.m01 * vY, this.m10 * vX + this.m11 * vY);
        }
    }

    /**
     * Transform the given position by this matrix, treating it as a point with an implicit
     * {@code w = 1}, returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param v the position to transform
     * @return the resulting vector
     */
    public Double2 transformPosition(Double2 v) {
        double vX = v.x();
        double vY = v.y();
        if (org.joml2.internal.FmaSwitch.ON) {
            int p = this.properties;
            if (p < Joml.BIT_TRANSLATION) return transformPosition_general_fma(vX, vY);
            if (p >= Joml.BIT_IDENTITY) return new Double2(vX, vY);
            return new Double2(this.m02 + vX, this.m12 + vY);
        } else {
            int p = this.properties;
            if (p < Joml.BIT_TRANSLATION) return new Double2(this.m00 * vX + (this.m01 * vY + this.m02), this.m10 * vX + (this.m11 * vY + this.m12));
            if (p >= Joml.BIT_IDENTITY) return new Double2(vX, vY);
            return new Double2(this.m02 + vX, this.m12 + vY);
        }
    }

    /**
     * Private body of {@code transformPosition}, specialized by runtime matrix properties; reached
     * only through the public {@code transformPosition} dispatcher.
     */
    private Double2 transformPosition_general_fma(double vX, double vY) {
        return new Double2(java.lang.Math.fma(this.m00, vX, java.lang.Math.fma(this.m01, vY, this.m02)), java.lang.Math.fma(this.m10, vX, java.lang.Math.fma(this.m11, vY, this.m12)));
    }

    /**
     * Transform the given position by this matrix, treating it as a point with an implicit
     * {@code w = 1}, returning the result as a value.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY)}
     * @param vY the {@code y} component of the vector {@code (vX, vY)}
     * @return the resulting vector
     */
    public Double2 transformPosition(double vX, double vY) {
        if (org.joml2.internal.FmaSwitch.ON) {
            int p = this.properties;
            if (p < Joml.BIT_TRANSLATION) return transformPosition_general_fma(vX, vY);
            if (p >= Joml.BIT_IDENTITY) return new Double2(vX, vY);
            return new Double2(this.m02 + vX, this.m12 + vY);
        } else {
            int p = this.properties;
            if (p < Joml.BIT_TRANSLATION) return new Double2(this.m00 * vX + (this.m01 * vY + this.m02), this.m10 * vX + (this.m11 * vY + this.m12));
            if (p >= Joml.BIT_IDENTITY) return new Double2(vX, vY);
            return new Double2(this.m02 + vX, this.m12 + vY);
        }
    }

    /**
     * {@return a copy with the {@code m00} element replaced by {@code v}}
     * <p>
     * Valid input: any value, NaN and the infinities included.
     *
     * @param v the new value of the {@code m00} element
     */
    public Double2x3 withM00(double v) {
        return new Double2x3(v, m01, m02, m10, m11, m12);
    }

    /**
     * {@return a copy with the {@code m01} element replaced by {@code v}}
     * <p>
     * Valid input: any value, NaN and the infinities included.
     *
     * @param v the new value of the {@code m01} element
     */
    public Double2x3 withM01(double v) {
        return new Double2x3(m00, v, m02, m10, m11, m12);
    }

    /**
     * {@return a copy with the {@code m02} element replaced by {@code v}}
     * <p>
     * Valid input: any value, NaN and the infinities included.
     *
     * @param v the new value of the {@code m02} element
     */
    public Double2x3 withM02(double v) {
        return new Double2x3(m00, m01, v, m10, m11, m12);
    }

    /**
     * {@return a copy with the {@code m10} element replaced by {@code v}}
     * <p>
     * Valid input: any value, NaN and the infinities included.
     *
     * @param v the new value of the {@code m10} element
     */
    public Double2x3 withM10(double v) {
        return new Double2x3(m00, m01, m02, v, m11, m12);
    }

    /**
     * {@return a copy with the {@code m11} element replaced by {@code v}}
     * <p>
     * Valid input: any value, NaN and the infinities included.
     *
     * @param v the new value of the {@code m11} element
     */
    public Double2x3 withM11(double v) {
        return new Double2x3(m00, m01, m02, m10, v, m12);
    }

    /**
     * {@return a copy with the {@code m12} element replaced by {@code v}}
     * <p>
     * Valid input: any value, NaN and the infinities included.
     *
     * @param v the new value of the {@code m12} element
     */
    public Double2x3 withM12(double v) {
        return new Double2x3(m00, m01, m02, m10, m11, v);
    }

    /**
     * {@return a copy with the cached property bits replaced by {@code properties}}
     * <p>
     * The bits are trusted as-is and never validated: they are {@code 0} or one of the
     * {@code Joml.BIT_*} masks (each includes the bits of the weaker ones; a {@code Joml.UNIQUE_*}
     * bit on its own is none of them), and wrong bits produce wrong results from every dispatched
     * operation. Prefer the {@code make*} factories, or the element constructor, which computes the
     * bits itself. {@code withProperties(determineProperties())} recomputes them from the elements.
     * <p>
     * Valid input: any value, NaN and the infinities included.
     *
     * @param properties the cached property bits, taken as given: {@code 0} or one of the
     *        {@code Joml.BIT_*} masks
     */
    public Double2x3 withProperties(int properties) {
        return new Double2x3(m00, m01, m02, m10, m11, m12, properties);
    }

    @Override public String toString() {
        return "Double2x3(\n    " + this.m00 + ", " + this.m01 + ", " + this.m02 + "\n    " + this.m10 + ", " + this.m11 + ", " + this.m12 + "\n)";
    }

    @Override public boolean equals(@org.jspecify.annotations.Nullable Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Double2x3)) return false;
        Double2x3 o = (Double2x3) obj;
        return Double.doubleToLongBits(m00) == Double.doubleToLongBits(o.m00)
            && Double.doubleToLongBits(m01) == Double.doubleToLongBits(o.m01)
            && Double.doubleToLongBits(m02) == Double.doubleToLongBits(o.m02)
            && Double.doubleToLongBits(m10) == Double.doubleToLongBits(o.m10)
            && Double.doubleToLongBits(m11) == Double.doubleToLongBits(o.m11)
            && Double.doubleToLongBits(m12) == Double.doubleToLongBits(o.m12);
    }

    @Override public int hashCode() {
        int h = 1;
        h = 31 * h + (int) (Double.doubleToLongBits(m00) ^ (Double.doubleToLongBits(m00) >>> 32));
        h = 31 * h + (int) (Double.doubleToLongBits(m01) ^ (Double.doubleToLongBits(m01) >>> 32));
        h = 31 * h + (int) (Double.doubleToLongBits(m02) ^ (Double.doubleToLongBits(m02) >>> 32));
        h = 31 * h + (int) (Double.doubleToLongBits(m10) ^ (Double.doubleToLongBits(m10) >>> 32));
        h = 31 * h + (int) (Double.doubleToLongBits(m11) ^ (Double.doubleToLongBits(m11) >>> 32));
        h = 31 * h + (int) (Double.doubleToLongBits(m12) ^ (Double.doubleToLongBits(m12) >>> 32));
        return h;
    }

    /** {@return whether all components of this value are finite, i.e. neither NaN nor infinite} <p>Valid input: any value, NaN and the infinities included. */
    public boolean isFinite() {
        return Double.isFinite(m00)
            && Double.isFinite(m01)
            && Double.isFinite(m02)
            && Double.isFinite(m10)
            && Double.isFinite(m11)
            && Double.isFinite(m12);
    }

    /** {@return whether any component of this value is NaN} <p>Valid input: any value, NaN and the infinities included. */
    public boolean isNaN() {
        return Double.isNaN(m00)
            || Double.isNaN(m01)
            || Double.isNaN(m02)
            || Double.isNaN(m10)
            || Double.isNaN(m11)
            || Double.isNaN(m12);
    }

    /**
     * Compare this value component-wise against {@code other}, allowing a difference of at
     * most {@code epsilon} per component.
     * <p>
     * {@code equalsEpsilon} compares per component with a tolerance: an infinite component never
     * compares equal to an equal infinity (the difference {@code Inf - Inf} is NaN), and to a
     * finite one only under an infinite {@code epsilon}; a NaN component never compares equal to
     * anything.
     * <p>
     * Valid input: any value, NaN and the infinities included.
     *
     * @param other the value to compare against
     * @param epsilon the maximum allowed difference per component
     * @return {@code true} if all components differ by at most {@code epsilon}, {@code false} otherwise
     */
    public boolean equalsEpsilon(Double2x3 other, double epsilon) {
        return java.lang.Math.abs(m00 - other.m00) <= epsilon
            && java.lang.Math.abs(m01 - other.m01) <= epsilon
            && java.lang.Math.abs(m02 - other.m02) <= epsilon
            && java.lang.Math.abs(m10 - other.m10) <= epsilon
            && java.lang.Math.abs(m11 - other.m11) <= epsilon
            && java.lang.Math.abs(m12 - other.m12) <= epsilon;
    }

    /** Store/load dispatch targets, picked on the first store/load (see {@code Joml.storeLoadBackend()}). */
    private static final class StoreLoad {
        static final Double2x3SegOps SEG_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new Double2x3SegOpsUnsafe()
            : new Double2x3SegOpsMS();
        static final Double2x3BbOps BB_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new Double2x3BbOpsUnsafe()
            : new Double2x3BbOpsApi();
        static final Double2x3RawOps RAW_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new Double2x3RawOpsUnsafe()
            : new Double2x3RawOpsApi();
    }

    /**
     * Store the elements into the given array in column-major order, starting at the given offset.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @param offset the start offset in the array, in elements
     * @return dest
     */
    public double[] storeCM(double[] dest, int offset) {
        dest[offset] = this.m00;
        dest[offset + 1] = this.m10;
        dest[offset + 2] = this.m01;
        dest[offset + 3] = this.m11;
        dest[offset + 4] = this.m02;
        dest[offset + 5] = this.m12;
        return dest;
    }

    /**
     * Store the elements into the given array in column-major order.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @return dest
     */
    public double[] storeCM(double[] dest) { return storeCM(dest, 0); }

    /**
     * Load the elements from the given array in column-major order, starting at the given offset.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source array
     * @param offset the start offset in the array, in elements
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCM(double[] src, int offset) {
        double _c0 = src[offset];
        double _c3 = src[offset + 1];
        double _c1 = src[offset + 2];
        double _c4 = src[offset + 3];
        double _c2 = src[offset + 4];
        double _c5 = src[offset + 5];
        return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
    }

    /**
     * Load the elements from the given array in column-major order.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source array
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCM(double[] src) { return loadCM(src, 0); }

    /**
     * Store the elements into the given buffer in column-major order, starting at its current
     * position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     */
    public DoubleBuffer storeCM(DoubleBuffer buf) {
        return StoreLoad.BB_OPS.storeCMAbsolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given buffer in column-major order, starting at the given
     * absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the destination buffer
     * @return buf
     */
    public DoubleBuffer storeCMAbsolute(int index, DoubleBuffer buf) {
        return StoreLoad.BB_OPS.storeCMAbsolute(this, index, buf);
    }

    /**
     * Store the elements into the given buffer in column-major order, starting at its current
     * position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public DoubleBuffer storeCMRelative(DoubleBuffer buf) {
        if (buf.remaining() < 6) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMAbsolute(this, pos, buf);
        buf.position(pos + 6);
        return buf;
    }

    /**
     * Load the elements from the given buffer in column-major order, starting at its current
     * position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source buffer
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCM(DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(buf.position(), buf);
    }

    /**
     * Load the elements from the given buffer in column-major order, starting at the given absolute
     * index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the source buffer
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCMAbsolute(int index, DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(index, buf);
    }

    /**
     * Load the elements from the given buffer in column-major order, starting at its current
     * position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source buffer
     * @return a new {@code Double2x3} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the buffer than the position
     *        advances over; nothing is loaded and the position is unchanged
     */
    public static Double2x3 loadCMRelative(DoubleBuffer buf) {
        if (buf.remaining() < 6) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        Double2x3 r = StoreLoad.BB_OPS.loadCMAbsolute(pos, buf);
        buf.position(pos + 6);
        return r;
    }

    /**
     * Store the elements into the given byte buffer in column-major order, starting at its current
     * position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     */
    public ByteBuffer storeCM(ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeCMAbsolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given byte buffer in column-major order, starting at the given
     * absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the destination byte buffer
     * @return buf
     */
    public ByteBuffer storeCMAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeCMAbsolute(this, index, buf);
    }

    /**
     * Store the elements into the given byte buffer in column-major order, starting at its current
     * position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the byte buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public ByteBuffer storeCMRelative(ByteBuffer buf) {
        if (buf.remaining() < 48) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMAbsolute(this, pos, buf);
        buf.position(pos + 48);
        return buf;
    }

    /**
     * Load the elements from the given byte buffer in column-major order, starting at its current
     * position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source byte buffer
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCM(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(buf.position(), buf);
    }

    /**
     * Load the elements from the given byte buffer in column-major order, starting at the given
     * absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the source byte buffer
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCMAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(index, buf);
    }

    /**
     * Load the elements from the given byte buffer in column-major order, starting at its current
     * position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source byte buffer
     * @return a new {@code Double2x3} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the byte buffer than the
     *        position advances over; nothing is loaded and the position is unchanged
     */
    public static Double2x3 loadCMRelative(ByteBuffer buf) {
        if (buf.remaining() < 48) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        Double2x3 r = StoreLoad.BB_OPS.loadCMAbsolute(pos, buf);
        buf.position(pos + 48);
        return r;
    }

    /**
     * Store the elements into the given raw memory address in column-major order. No bounds or
     * liveness checks are performed.
     * <p>
     * Valid input: any value, NaN and the infinities included; the memory at {@code address} must
     * be writable for all the elements.
     *
     * @param address the raw memory address
     * @return this
     */
    public Double2x3 storeCMUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeCMUnsafe(this, address);
    }

    /**
     * Load the elements from the given raw memory address in column-major order. No bounds or
     * liveness checks are performed.
     * <p>
     * Valid input: any value, NaN and the infinities included; the memory at {@code address} must
     * be readable for all the elements.
     *
     * @param address the raw memory address
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCMUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadCMUnsafe(address);
    }

    /**
     * Store the elements into the given memory segment in column-major order.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment storeCM(MemorySegment dest) { return StoreLoad.SEG_OPS.storeCM(this, 0L, dest); }

    /**
     * Store the elements into the given memory segment in column-major order, starting at the given
     * offset.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment storeCM(long offset, MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeCM(this, offset, dest);
    }

    /**
     * Load the elements from the given memory segment in column-major order.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source memory segment
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCM(MemorySegment src) { return StoreLoad.SEG_OPS.loadCM(0L, src); }

    /**
     * Load the elements from the given memory segment in column-major order, starting at the given
     * offset.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param src the source memory segment
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCM(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.loadCM(offset, src);
    }

    /**
     * Store the elements into the given array in column-major order, converting each element to
     * {@code float}, starting at the given offset.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @param offset the start offset in the array, in elements
     * @return dest
     */
    public float[] storeCM(float[] dest, int offset) {
        dest[offset] = (float) this.m00;
        dest[offset + 1] = (float) this.m10;
        dest[offset + 2] = (float) this.m01;
        dest[offset + 3] = (float) this.m11;
        dest[offset + 4] = (float) this.m02;
        dest[offset + 5] = (float) this.m12;
        return dest;
    }

    /**
     * Store the elements into the given array in column-major order, converting each element to
     * {@code float}.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @return dest
     */
    public float[] storeCM(float[] dest) { return storeCM(dest, 0); }

    /**
     * Load the elements from the given array in column-major order, converting each element from
     * {@code float}, starting at the given offset.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source array
     * @param offset the start offset in the array, in elements
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCM(float[] src, int offset) {
        double _c0 = src[offset];
        double _c3 = src[offset + 1];
        double _c1 = src[offset + 2];
        double _c4 = src[offset + 3];
        double _c2 = src[offset + 4];
        double _c5 = src[offset + 5];
        return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
    }

    /**
     * Load the elements from the given array in column-major order, converting each element from
     * {@code float}.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source array
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCM(float[] src) { return loadCM(src, 0); }

    /**
     * Store the elements into the given buffer in column-major order, converting each element to
     * {@code float}, starting at its current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     */
    public FloatBuffer storeCM(FloatBuffer buf) {
        return StoreLoad.BB_OPS.storeCMAbsolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given buffer in column-major order, converting each element to
     * {@code float}, starting at the given absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the destination buffer
     * @return buf
     */
    public FloatBuffer storeCMAbsolute(int index, FloatBuffer buf) {
        return StoreLoad.BB_OPS.storeCMAbsolute(this, index, buf);
    }

    /**
     * Store the elements into the given buffer in column-major order, converting each element to
     * {@code float}, starting at its current position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public FloatBuffer storeCMRelative(FloatBuffer buf) {
        if (buf.remaining() < 6) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMAbsolute(this, pos, buf);
        buf.position(pos + 6);
        return buf;
    }

    /**
     * Load the elements from the given buffer in column-major order, converting each element from
     * {@code float}, starting at its current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source buffer
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCM(FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(buf.position(), buf);
    }

    /**
     * Load the elements from the given buffer in column-major order, converting each element from
     * {@code float}, starting at the given absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the source buffer
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCMAbsolute(int index, FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(index, buf);
    }

    /**
     * Load the elements from the given buffer in column-major order, converting each element from
     * {@code float}, starting at its current position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source buffer
     * @return a new {@code Double2x3} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the buffer than the position
     *        advances over; nothing is loaded and the position is unchanged
     */
    public static Double2x3 loadCMRelative(FloatBuffer buf) {
        if (buf.remaining() < 6) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        Double2x3 r = StoreLoad.BB_OPS.loadCMAbsolute(pos, buf);
        buf.position(pos + 6);
        return r;
    }

    /**
     * Store the elements into the given byte buffer in column-major order, converting each element
     * to {@code float}, starting at its current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     */
    public ByteBuffer storeCMFloat(ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeCMFloatAbsolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given byte buffer in column-major order, converting each element
     * to {@code float}, starting at the given absolute index (the position is not used or
     * modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the destination byte buffer
     * @return buf
     */
    public ByteBuffer storeCMFloatAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeCMFloatAbsolute(this, index, buf);
    }

    /**
     * Store the elements into the given byte buffer in column-major order, converting each element
     * to {@code float}, starting at its current position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the byte buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public ByteBuffer storeCMFloatRelative(ByteBuffer buf) {
        if (buf.remaining() < 24) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMFloatAbsolute(this, pos, buf);
        buf.position(pos + 24);
        return buf;
    }

    /**
     * Load the elements from the given byte buffer in column-major order, converting each element
     * from {@code float}, starting at its current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source byte buffer
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCMFloat(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadCMFloatAbsolute(buf.position(), buf);
    }

    /**
     * Load the elements from the given byte buffer in column-major order, converting each element
     * from {@code float}, starting at the given absolute index (the position is not used or
     * modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the source byte buffer
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCMFloatAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadCMFloatAbsolute(index, buf);
    }

    /**
     * Load the elements from the given byte buffer in column-major order, converting each element
     * from {@code float}, starting at its current position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source byte buffer
     * @return a new {@code Double2x3} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the byte buffer than the
     *        position advances over; nothing is loaded and the position is unchanged
     */
    public static Double2x3 loadCMFloatRelative(ByteBuffer buf) {
        if (buf.remaining() < 24) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        Double2x3 r = StoreLoad.BB_OPS.loadCMFloatAbsolute(pos, buf);
        buf.position(pos + 24);
        return r;
    }

    /**
     * Store the elements into the given raw memory address in column-major order, converting each
     * element to {@code float}. No bounds or liveness checks are performed.
     * <p>
     * Valid input: any value, NaN and the infinities included; the memory at {@code address} must
     * be writable for all the elements.
     *
     * @param address the raw memory address
     * @return this
     */
    public Double2x3 storeCMFloatUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeCMFloatUnsafe(this, address);
    }

    /**
     * Load the elements from the given raw memory address in column-major order, converting each
     * element from {@code float}. No bounds or liveness checks are performed.
     * <p>
     * Valid input: any value, NaN and the infinities included; the memory at {@code address} must
     * be readable for all the elements.
     *
     * @param address the raw memory address
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCMFloatUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadCMFloatUnsafe(address);
    }

    /**
     * Store the elements into the given memory segment in column-major order, converting each
     * element to {@code float}.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment storeCMFloat(MemorySegment dest) { return StoreLoad.SEG_OPS.storeCMFloat(this, 0L, dest); }

    /**
     * Store the elements into the given memory segment in column-major order, converting each
     * element to {@code float}, starting at the given offset.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment storeCMFloat(long offset, MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeCMFloat(this, offset, dest);
    }

    /**
     * Load the elements from the given memory segment in column-major order, converting each
     * element from {@code float}.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source memory segment
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCMFloat(MemorySegment src) { return StoreLoad.SEG_OPS.loadCMFloat(0L, src); }

    /**
     * Load the elements from the given memory segment in column-major order, converting each
     * element from {@code float}, starting at the given offset.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param src the source memory segment
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCMFloat(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.loadCMFloat(offset, src);
    }

    /**
     * Store the elements into the given array in row-major order, starting at the given offset.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @param offset the start offset in the array, in elements
     * @return dest
     */
    public double[] storeRM(double[] dest, int offset) {
        dest[offset] = this.m00;
        dest[offset + 1] = this.m01;
        dest[offset + 2] = this.m02;
        dest[offset + 3] = this.m10;
        dest[offset + 4] = this.m11;
        dest[offset + 5] = this.m12;
        return dest;
    }

    /**
     * Store the elements into the given array in row-major order.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @return dest
     */
    public double[] storeRM(double[] dest) { return storeRM(dest, 0); }

    /**
     * Load the elements from the given array in row-major order, starting at the given offset.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source array
     * @param offset the start offset in the array, in elements
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRM(double[] src, int offset) {
        double _c0 = src[offset];
        double _c1 = src[offset + 1];
        double _c2 = src[offset + 2];
        double _c3 = src[offset + 3];
        double _c4 = src[offset + 4];
        double _c5 = src[offset + 5];
        return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
    }

    /**
     * Load the elements from the given array in row-major order.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source array
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRM(double[] src) { return loadRM(src, 0); }

    /**
     * Store the elements into the given buffer in row-major order, starting at its current position
     * (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     */
    public DoubleBuffer storeRM(DoubleBuffer buf) {
        return StoreLoad.BB_OPS.storeRMAbsolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given buffer in row-major order, starting at the given absolute
     * index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the destination buffer
     * @return buf
     */
    public DoubleBuffer storeRMAbsolute(int index, DoubleBuffer buf) {
        return StoreLoad.BB_OPS.storeRMAbsolute(this, index, buf);
    }

    /**
     * Store the elements into the given buffer in row-major order, starting at its current position
     * and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public DoubleBuffer storeRMRelative(DoubleBuffer buf) {
        if (buf.remaining() < 6) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRMAbsolute(this, pos, buf);
        buf.position(pos + 6);
        return buf;
    }

    /**
     * Load the elements from the given buffer in row-major order, starting at its current position
     * (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source buffer
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRM(DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(buf.position(), buf);
    }

    /**
     * Load the elements from the given buffer in row-major order, starting at the given absolute
     * index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the source buffer
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRMAbsolute(int index, DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(index, buf);
    }

    /**
     * Load the elements from the given buffer in row-major order, starting at its current position
     * and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source buffer
     * @return a new {@code Double2x3} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the buffer than the position
     *        advances over; nothing is loaded and the position is unchanged
     */
    public static Double2x3 loadRMRelative(DoubleBuffer buf) {
        if (buf.remaining() < 6) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        Double2x3 r = StoreLoad.BB_OPS.loadRMAbsolute(pos, buf);
        buf.position(pos + 6);
        return r;
    }

    /**
     * Store the elements into the given byte buffer in row-major order, starting at its current
     * position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     */
    public ByteBuffer storeRM(ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeRMAbsolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given byte buffer in row-major order, starting at the given
     * absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the destination byte buffer
     * @return buf
     */
    public ByteBuffer storeRMAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeRMAbsolute(this, index, buf);
    }

    /**
     * Store the elements into the given byte buffer in row-major order, starting at its current
     * position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the byte buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public ByteBuffer storeRMRelative(ByteBuffer buf) {
        if (buf.remaining() < 48) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRMAbsolute(this, pos, buf);
        buf.position(pos + 48);
        return buf;
    }

    /**
     * Load the elements from the given byte buffer in row-major order, starting at its current
     * position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source byte buffer
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRM(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(buf.position(), buf);
    }

    /**
     * Load the elements from the given byte buffer in row-major order, starting at the given
     * absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the source byte buffer
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRMAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(index, buf);
    }

    /**
     * Load the elements from the given byte buffer in row-major order, starting at its current
     * position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source byte buffer
     * @return a new {@code Double2x3} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the byte buffer than the
     *        position advances over; nothing is loaded and the position is unchanged
     */
    public static Double2x3 loadRMRelative(ByteBuffer buf) {
        if (buf.remaining() < 48) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        Double2x3 r = StoreLoad.BB_OPS.loadRMAbsolute(pos, buf);
        buf.position(pos + 48);
        return r;
    }

    /**
     * Store the elements into the given raw memory address in row-major order. No bounds or
     * liveness checks are performed.
     * <p>
     * Valid input: any value, NaN and the infinities included; the memory at {@code address} must
     * be writable for all the elements.
     *
     * @param address the raw memory address
     * @return this
     */
    public Double2x3 storeRMUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeRMUnsafe(this, address);
    }

    /**
     * Load the elements from the given raw memory address in row-major order. No bounds or liveness
     * checks are performed.
     * <p>
     * Valid input: any value, NaN and the infinities included; the memory at {@code address} must
     * be readable for all the elements.
     *
     * @param address the raw memory address
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRMUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadRMUnsafe(address);
    }

    /**
     * Store the elements into the given memory segment in row-major order.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment storeRM(MemorySegment dest) { return StoreLoad.SEG_OPS.storeRM(this, 0L, dest); }

    /**
     * Store the elements into the given memory segment in row-major order, starting at the given
     * offset.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment storeRM(long offset, MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeRM(this, offset, dest);
    }

    /**
     * Load the elements from the given memory segment in row-major order.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source memory segment
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRM(MemorySegment src) { return StoreLoad.SEG_OPS.loadRM(0L, src); }

    /**
     * Load the elements from the given memory segment in row-major order, starting at the given
     * offset.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param src the source memory segment
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRM(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.loadRM(offset, src);
    }

    /**
     * Store the elements into the given array in row-major order, converting each element to
     * {@code float}, starting at the given offset.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @param offset the start offset in the array, in elements
     * @return dest
     */
    public float[] storeRM(float[] dest, int offset) {
        dest[offset] = (float) this.m00;
        dest[offset + 1] = (float) this.m01;
        dest[offset + 2] = (float) this.m02;
        dest[offset + 3] = (float) this.m10;
        dest[offset + 4] = (float) this.m11;
        dest[offset + 5] = (float) this.m12;
        return dest;
    }

    /**
     * Store the elements into the given array in row-major order, converting each element to
     * {@code float}.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @return dest
     */
    public float[] storeRM(float[] dest) { return storeRM(dest, 0); }

    /**
     * Load the elements from the given array in row-major order, converting each element from
     * {@code float}, starting at the given offset.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source array
     * @param offset the start offset in the array, in elements
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRM(float[] src, int offset) {
        double _c0 = src[offset];
        double _c1 = src[offset + 1];
        double _c2 = src[offset + 2];
        double _c3 = src[offset + 3];
        double _c4 = src[offset + 4];
        double _c5 = src[offset + 5];
        return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
    }

    /**
     * Load the elements from the given array in row-major order, converting each element from
     * {@code float}.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source array
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRM(float[] src) { return loadRM(src, 0); }

    /**
     * Store the elements into the given buffer in row-major order, converting each element to
     * {@code float}, starting at its current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     */
    public FloatBuffer storeRM(FloatBuffer buf) {
        return StoreLoad.BB_OPS.storeRMAbsolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given buffer in row-major order, converting each element to
     * {@code float}, starting at the given absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the destination buffer
     * @return buf
     */
    public FloatBuffer storeRMAbsolute(int index, FloatBuffer buf) {
        return StoreLoad.BB_OPS.storeRMAbsolute(this, index, buf);
    }

    /**
     * Store the elements into the given buffer in row-major order, converting each element to
     * {@code float}, starting at its current position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public FloatBuffer storeRMRelative(FloatBuffer buf) {
        if (buf.remaining() < 6) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRMAbsolute(this, pos, buf);
        buf.position(pos + 6);
        return buf;
    }

    /**
     * Load the elements from the given buffer in row-major order, converting each element from
     * {@code float}, starting at its current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source buffer
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRM(FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(buf.position(), buf);
    }

    /**
     * Load the elements from the given buffer in row-major order, converting each element from
     * {@code float}, starting at the given absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the source buffer
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRMAbsolute(int index, FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(index, buf);
    }

    /**
     * Load the elements from the given buffer in row-major order, converting each element from
     * {@code float}, starting at its current position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source buffer
     * @return a new {@code Double2x3} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the buffer than the position
     *        advances over; nothing is loaded and the position is unchanged
     */
    public static Double2x3 loadRMRelative(FloatBuffer buf) {
        if (buf.remaining() < 6) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        Double2x3 r = StoreLoad.BB_OPS.loadRMAbsolute(pos, buf);
        buf.position(pos + 6);
        return r;
    }

    /**
     * Store the elements into the given byte buffer in row-major order, converting each element to
     * {@code float}, starting at its current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     */
    public ByteBuffer storeRMFloat(ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeRMFloatAbsolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given byte buffer in row-major order, converting each element to
     * {@code float}, starting at the given absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the destination byte buffer
     * @return buf
     */
    public ByteBuffer storeRMFloatAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeRMFloatAbsolute(this, index, buf);
    }

    /**
     * Store the elements into the given byte buffer in row-major order, converting each element to
     * {@code float}, starting at its current position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the byte buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public ByteBuffer storeRMFloatRelative(ByteBuffer buf) {
        if (buf.remaining() < 24) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRMFloatAbsolute(this, pos, buf);
        buf.position(pos + 24);
        return buf;
    }

    /**
     * Load the elements from the given byte buffer in row-major order, converting each element from
     * {@code float}, starting at its current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source byte buffer
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRMFloat(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadRMFloatAbsolute(buf.position(), buf);
    }

    /**
     * Load the elements from the given byte buffer in row-major order, converting each element from
     * {@code float}, starting at the given absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the source byte buffer
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRMFloatAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadRMFloatAbsolute(index, buf);
    }

    /**
     * Load the elements from the given byte buffer in row-major order, converting each element from
     * {@code float}, starting at its current position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source byte buffer
     * @return a new {@code Double2x3} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the byte buffer than the
     *        position advances over; nothing is loaded and the position is unchanged
     */
    public static Double2x3 loadRMFloatRelative(ByteBuffer buf) {
        if (buf.remaining() < 24) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        Double2x3 r = StoreLoad.BB_OPS.loadRMFloatAbsolute(pos, buf);
        buf.position(pos + 24);
        return r;
    }

    /**
     * Store the elements into the given raw memory address in row-major order, converting each
     * element to {@code float}. No bounds or liveness checks are performed.
     * <p>
     * Valid input: any value, NaN and the infinities included; the memory at {@code address} must
     * be writable for all the elements.
     *
     * @param address the raw memory address
     * @return this
     */
    public Double2x3 storeRMFloatUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeRMFloatUnsafe(this, address);
    }

    /**
     * Load the elements from the given raw memory address in row-major order, converting each
     * element from {@code float}. No bounds or liveness checks are performed.
     * <p>
     * Valid input: any value, NaN and the infinities included; the memory at {@code address} must
     * be readable for all the elements.
     *
     * @param address the raw memory address
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRMFloatUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadRMFloatUnsafe(address);
    }

    /**
     * Store the elements into the given memory segment in row-major order, converting each element
     * to {@code float}.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment storeRMFloat(MemorySegment dest) { return StoreLoad.SEG_OPS.storeRMFloat(this, 0L, dest); }

    /**
     * Store the elements into the given memory segment in row-major order, converting each element
     * to {@code float}, starting at the given offset.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment storeRMFloat(long offset, MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeRMFloat(this, offset, dest);
    }

    /**
     * Load the elements from the given memory segment in row-major order, converting each element
     * from {@code float}.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source memory segment
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRMFloat(MemorySegment src) { return StoreLoad.SEG_OPS.loadRMFloat(0L, src); }

    /**
     * Load the elements from the given memory segment in row-major order, converting each element
     * from {@code float}, starting at the given offset.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param src the source memory segment
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRMFloat(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.loadRMFloat(offset, src);
    }

    /**
     * Store the elements into the given array in column-major order, starting at the given offset,
     * with {@code stride} elements between the starts of consecutive columns.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @param offset the start offset in the array, in elements
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the array are not checked for all of them)
     * @return dest
     */
    public double[] storeCM(double[] dest, int offset, int stride) {
        int _p1 = offset + stride;
        int _p2 = _p1 + stride;
        dest[offset] = this.m00;
        dest[offset + 1] = this.m10;
        dest[_p1] = this.m01;
        dest[_p1 + 1] = this.m11;
        dest[_p2] = this.m02;
        dest[_p2 + 1] = this.m12;
        return dest;
    }

    /**
     * Load the elements from the given array in column-major order, starting at the given offset,
     * with {@code stride} elements between the starts of consecutive columns.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source array
     * @param offset the start offset in the array, in elements
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the array are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCM(double[] src, int offset, int stride) {
        int _p1 = offset + stride;
        int _p2 = _p1 + stride;
        double _c0 = src[offset];
        double _c3 = src[offset + 1];
        double _c1 = src[_p1];
        double _c4 = src[_p1 + 1];
        double _c2 = src[_p2];
        double _c5 = src[_p2 + 1];
        return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
    }

    /**
     * Store the elements into the given buffer in column-major order, starting at its current
     * position (the position is not modified), with {@code stride} elements between the starts of
     * consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the buffer are not checked for all of them)
     * @return buf
     */
    public DoubleBuffer storeCM(DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeCMAbsolute(this, buf.position(), buf, stride);
    }

    /**
     * Store the elements into the given buffer in column-major order, starting at the given
     * absolute index (the position is not used or modified), with {@code stride} elements between
     * the starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the destination buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the buffer are not checked for all of them)
     * @return buf
     */
    public DoubleBuffer storeCMAbsolute(int index, DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeCMAbsolute(this, index, buf, stride);
    }

    /**
     * Store the elements into the given buffer in column-major order, starting at its current
     * position and advancing the position accordingly, with {@code stride} elements between the
     * starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the buffer are not checked for all of them)
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public DoubleBuffer storeCMRelative(DoubleBuffer buf, int stride) {
        if (buf.remaining() < 3L * stride) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMAbsolute(this, pos, buf, stride);
        buf.position(pos + 3 * stride);
        return buf;
    }

    /**
     * Load the elements from the given buffer in column-major order, starting at its current
     * position (the position is not modified), with {@code stride} elements between the starts of
     * consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the buffer are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCM(DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(buf.position(), buf, stride);
    }

    /**
     * Load the elements from the given buffer in column-major order, starting at the given absolute
     * index (the position is not used or modified), with {@code stride} elements between the starts
     * of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the source buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the buffer are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCMAbsolute(int index, DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(index, buf, stride);
    }

    /**
     * Load the elements from the given buffer in column-major order, starting at its current
     * position and advancing the position accordingly, with {@code stride} elements between the
     * starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the buffer are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the buffer than the position
     *        advances over; nothing is loaded and the position is unchanged
     */
    public static Double2x3 loadCMRelative(DoubleBuffer buf, int stride) {
        if (buf.remaining() < 3L * stride) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        Double2x3 r = StoreLoad.BB_OPS.loadCMAbsolute(pos, buf, stride);
        buf.position(pos + 3 * stride);
        return r;
    }

    /**
     * Store the elements into the given byte buffer in column-major order, starting at its current
     * position (the position is not modified), with {@code stride} elements between the starts of
     * consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the byte buffer are not checked for all of them)
     * @return buf
     */
    public ByteBuffer storeCM(ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeCMAbsolute(this, buf.position(), buf, stride);
    }

    /**
     * Store the elements into the given byte buffer in column-major order, starting at the given
     * absolute index (the position is not used or modified), with {@code stride} elements between
     * the starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the destination byte buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the byte buffer are not checked for all of them)
     * @return buf
     */
    public ByteBuffer storeCMAbsolute(int index, ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeCMAbsolute(this, index, buf, stride);
    }

    /**
     * Store the elements into the given byte buffer in column-major order, starting at its current
     * position and advancing the position accordingly, with {@code stride} elements between the
     * starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the byte buffer are not checked for all of them)
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the byte buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public ByteBuffer storeCMRelative(ByteBuffer buf, int stride) {
        if (buf.remaining() < 3L * stride * 8) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMAbsolute(this, pos, buf, stride);
        buf.position(pos + 3 * stride * 8);
        return buf;
    }

    /**
     * Load the elements from the given byte buffer in column-major order, starting at its current
     * position (the position is not modified), with {@code stride} elements between the starts of
     * consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source byte buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the byte buffer are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCM(ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(buf.position(), buf, stride);
    }

    /**
     * Load the elements from the given byte buffer in column-major order, starting at the given
     * absolute index (the position is not used or modified), with {@code stride} elements between
     * the starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the source byte buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the byte buffer are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCMAbsolute(int index, ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(index, buf, stride);
    }

    /**
     * Load the elements from the given byte buffer in column-major order, starting at its current
     * position and advancing the position accordingly, with {@code stride} elements between the
     * starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source byte buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the byte buffer are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the byte buffer than the
     *        position advances over; nothing is loaded and the position is unchanged
     */
    public static Double2x3 loadCMRelative(ByteBuffer buf, int stride) {
        if (buf.remaining() < 3L * stride * 8) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        Double2x3 r = StoreLoad.BB_OPS.loadCMAbsolute(pos, buf, stride);
        buf.position(pos + 3 * stride * 8);
        return r;
    }

    /**
     * Store the elements into the given raw memory address in column-major order, with
     * {@code stride} elements between the starts of consecutive columns. No bounds or liveness
     * checks are performed.
     * <p>
     * Valid input: any value, NaN and the infinities included; the memory at {@code address} must
     * be writable for all the elements.
     *
     * @param address the raw memory address
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the raw memory address are not checked for all of
     *        them)
     * @return this
     */
    public Double2x3 storeCMUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.storeCMUnsafe(this, address, stride);
    }

    /**
     * Load the elements from the given raw memory address in column-major order, with
     * {@code stride} elements between the starts of consecutive columns. No bounds or liveness
     * checks are performed.
     * <p>
     * Valid input: any value, NaN and the infinities included; the memory at {@code address} must
     * be readable for all the elements.
     *
     * @param address the raw memory address
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the raw memory address are not checked for all of
     *        them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCMUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.loadCMUnsafe(address, stride);
    }

    /**
     * Store the elements into the given memory segment in column-major order, with {@code stride}
     * elements between the starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination memory segment
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the memory segment are not checked for all of them)
     * @return dest
     */
    public MemorySegment storeCM(MemorySegment dest, int stride) { return StoreLoad.SEG_OPS.storeCM(this, 0L, dest, stride); }

    /**
     * Store the elements into the given memory segment in column-major order, starting at the given
     * offset, with {@code stride} elements between the starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param dest the destination memory segment
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the memory segment are not checked for all of them)
     * @return dest
     */
    public MemorySegment storeCM(long offset, MemorySegment dest, int stride) {
        return StoreLoad.SEG_OPS.storeCM(this, offset, dest, stride);
    }

    /**
     * Load the elements from the given memory segment in column-major order, with {@code stride}
     * elements between the starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source memory segment
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the memory segment are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCM(MemorySegment src, int stride) { return StoreLoad.SEG_OPS.loadCM(0L, src, stride); }

    /**
     * Load the elements from the given memory segment in column-major order, starting at the given
     * offset, with {@code stride} elements between the starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param src the source memory segment
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the memory segment are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCM(long offset, MemorySegment src, int stride) {
        return StoreLoad.SEG_OPS.loadCM(offset, src, stride);
    }

    /**
     * Store the elements into the given array in column-major order, converting each element to
     * {@code float}, starting at the given offset, with {@code stride} elements between the starts
     * of consecutive columns.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @param offset the start offset in the array, in elements
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the array are not checked for all of them)
     * @return dest
     */
    public float[] storeCM(float[] dest, int offset, int stride) {
        int _p1 = offset + stride;
        int _p2 = _p1 + stride;
        dest[offset] = (float) this.m00;
        dest[offset + 1] = (float) this.m10;
        dest[_p1] = (float) this.m01;
        dest[_p1 + 1] = (float) this.m11;
        dest[_p2] = (float) this.m02;
        dest[_p2 + 1] = (float) this.m12;
        return dest;
    }

    /**
     * Load the elements from the given array in column-major order, converting each element from
     * {@code float}, starting at the given offset, with {@code stride} elements between the starts
     * of consecutive columns.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source array
     * @param offset the start offset in the array, in elements
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the array are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCM(float[] src, int offset, int stride) {
        int _p1 = offset + stride;
        int _p2 = _p1 + stride;
        double _c0 = src[offset];
        double _c3 = src[offset + 1];
        double _c1 = src[_p1];
        double _c4 = src[_p1 + 1];
        double _c2 = src[_p2];
        double _c5 = src[_p2 + 1];
        return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
    }

    /**
     * Store the elements into the given buffer in column-major order, converting each element to
     * {@code float}, starting at its current position (the position is not modified), with
     * {@code stride} elements between the starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the buffer are not checked for all of them)
     * @return buf
     */
    public FloatBuffer storeCM(FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeCMAbsolute(this, buf.position(), buf, stride);
    }

    /**
     * Store the elements into the given buffer in column-major order, converting each element to
     * {@code float}, starting at the given absolute index (the position is not used or modified),
     * with {@code stride} elements between the starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the destination buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the buffer are not checked for all of them)
     * @return buf
     */
    public FloatBuffer storeCMAbsolute(int index, FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeCMAbsolute(this, index, buf, stride);
    }

    /**
     * Store the elements into the given buffer in column-major order, converting each element to
     * {@code float}, starting at its current position and advancing the position accordingly, with
     * {@code stride} elements between the starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the buffer are not checked for all of them)
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public FloatBuffer storeCMRelative(FloatBuffer buf, int stride) {
        if (buf.remaining() < 3L * stride) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMAbsolute(this, pos, buf, stride);
        buf.position(pos + 3 * stride);
        return buf;
    }

    /**
     * Load the elements from the given buffer in column-major order, converting each element from
     * {@code float}, starting at its current position (the position is not modified), with
     * {@code stride} elements between the starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the buffer are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCM(FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(buf.position(), buf, stride);
    }

    /**
     * Load the elements from the given buffer in column-major order, converting each element from
     * {@code float}, starting at the given absolute index (the position is not used or modified),
     * with {@code stride} elements between the starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the source buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the buffer are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCMAbsolute(int index, FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(index, buf, stride);
    }

    /**
     * Load the elements from the given buffer in column-major order, converting each element from
     * {@code float}, starting at its current position and advancing the position accordingly, with
     * {@code stride} elements between the starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the buffer are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the buffer than the position
     *        advances over; nothing is loaded and the position is unchanged
     */
    public static Double2x3 loadCMRelative(FloatBuffer buf, int stride) {
        if (buf.remaining() < 3L * stride) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        Double2x3 r = StoreLoad.BB_OPS.loadCMAbsolute(pos, buf, stride);
        buf.position(pos + 3 * stride);
        return r;
    }

    /**
     * Store the elements into the given byte buffer in column-major order, converting each element
     * to {@code float}, starting at its current position (the position is not modified), with
     * {@code stride} elements between the starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the byte buffer are not checked for all of them)
     * @return buf
     */
    public ByteBuffer storeCMFloat(ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeCMFloatAbsolute(this, buf.position(), buf, stride);
    }

    /**
     * Store the elements into the given byte buffer in column-major order, converting each element
     * to {@code float}, starting at the given absolute index (the position is not used or
     * modified), with {@code stride} elements between the starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the destination byte buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the byte buffer are not checked for all of them)
     * @return buf
     */
    public ByteBuffer storeCMFloatAbsolute(int index, ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeCMFloatAbsolute(this, index, buf, stride);
    }

    /**
     * Store the elements into the given byte buffer in column-major order, converting each element
     * to {@code float}, starting at its current position and advancing the position accordingly,
     * with {@code stride} elements between the starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the byte buffer are not checked for all of them)
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the byte buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public ByteBuffer storeCMFloatRelative(ByteBuffer buf, int stride) {
        if (buf.remaining() < 3L * stride * 4) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMFloatAbsolute(this, pos, buf, stride);
        buf.position(pos + 3 * stride * 4);
        return buf;
    }

    /**
     * Load the elements from the given byte buffer in column-major order, converting each element
     * from {@code float}, starting at its current position (the position is not modified), with
     * {@code stride} elements between the starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source byte buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the byte buffer are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCMFloat(ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMFloatAbsolute(buf.position(), buf, stride);
    }

    /**
     * Load the elements from the given byte buffer in column-major order, converting each element
     * from {@code float}, starting at the given absolute index (the position is not used or
     * modified), with {@code stride} elements between the starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the source byte buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the byte buffer are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCMFloatAbsolute(int index, ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMFloatAbsolute(index, buf, stride);
    }

    /**
     * Load the elements from the given byte buffer in column-major order, converting each element
     * from {@code float}, starting at its current position and advancing the position accordingly,
     * with {@code stride} elements between the starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source byte buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the byte buffer are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the byte buffer than the
     *        position advances over; nothing is loaded and the position is unchanged
     */
    public static Double2x3 loadCMFloatRelative(ByteBuffer buf, int stride) {
        if (buf.remaining() < 3L * stride * 4) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        Double2x3 r = StoreLoad.BB_OPS.loadCMFloatAbsolute(pos, buf, stride);
        buf.position(pos + 3 * stride * 4);
        return r;
    }

    /**
     * Store the elements into the given raw memory address in column-major order, converting each
     * element to {@code float}, with {@code stride} elements between the starts of consecutive
     * columns. No bounds or liveness checks are performed.
     * <p>
     * Valid input: any value, NaN and the infinities included; the memory at {@code address} must
     * be writable for all the elements.
     *
     * @param address the raw memory address
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the raw memory address are not checked for all of
     *        them)
     * @return this
     */
    public Double2x3 storeCMFloatUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.storeCMFloatUnsafe(this, address, stride);
    }

    /**
     * Load the elements from the given raw memory address in column-major order, converting each
     * element from {@code float}, with {@code stride} elements between the starts of consecutive
     * columns. No bounds or liveness checks are performed.
     * <p>
     * Valid input: any value, NaN and the infinities included; the memory at {@code address} must
     * be readable for all the elements.
     *
     * @param address the raw memory address
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the raw memory address are not checked for all of
     *        them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCMFloatUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.loadCMFloatUnsafe(address, stride);
    }

    /**
     * Store the elements into the given memory segment in column-major order, converting each
     * element to {@code float}, with {@code stride} elements between the starts of consecutive
     * columns.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination memory segment
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the memory segment are not checked for all of them)
     * @return dest
     */
    public MemorySegment storeCMFloat(MemorySegment dest, int stride) { return StoreLoad.SEG_OPS.storeCMFloat(this, 0L, dest, stride); }

    /**
     * Store the elements into the given memory segment in column-major order, converting each
     * element to {@code float}, starting at the given offset, with {@code stride} elements between
     * the starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param dest the destination memory segment
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the memory segment are not checked for all of them)
     * @return dest
     */
    public MemorySegment storeCMFloat(long offset, MemorySegment dest, int stride) {
        return StoreLoad.SEG_OPS.storeCMFloat(this, offset, dest, stride);
    }

    /**
     * Load the elements from the given memory segment in column-major order, converting each
     * element from {@code float}, with {@code stride} elements between the starts of consecutive
     * columns.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source memory segment
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the memory segment are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCMFloat(MemorySegment src, int stride) { return StoreLoad.SEG_OPS.loadCMFloat(0L, src, stride); }

    /**
     * Load the elements from the given memory segment in column-major order, converting each
     * element from {@code float}, starting at the given offset, with {@code stride} elements
     * between the starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param src the source memory segment
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the memory segment are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadCMFloat(long offset, MemorySegment src, int stride) {
        return StoreLoad.SEG_OPS.loadCMFloat(offset, src, stride);
    }

    /**
     * Store the elements into the given array in row-major order, starting at the given offset,
     * with {@code stride} elements between the starts of consecutive rows.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @param offset the start offset in the array, in elements
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the array are not checked for all of them)
     * @return dest
     */
    public double[] storeRM(double[] dest, int offset, int stride) {
        int _p1 = offset + stride;
        dest[offset] = this.m00;
        dest[offset + 1] = this.m01;
        dest[offset + 2] = this.m02;
        dest[_p1] = this.m10;
        dest[_p1 + 1] = this.m11;
        dest[_p1 + 2] = this.m12;
        return dest;
    }

    /**
     * Load the elements from the given array in row-major order, starting at the given offset, with
     * {@code stride} elements between the starts of consecutive rows.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source array
     * @param offset the start offset in the array, in elements
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the array are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRM(double[] src, int offset, int stride) {
        int _p1 = offset + stride;
        double _c0 = src[offset];
        double _c1 = src[offset + 1];
        double _c2 = src[offset + 2];
        double _c3 = src[_p1];
        double _c4 = src[_p1 + 1];
        double _c5 = src[_p1 + 2];
        return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
    }

    /**
     * Store the elements into the given buffer in row-major order, starting at its current position
     * (the position is not modified), with {@code stride} elements between the starts of
     * consecutive rows.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the buffer are not checked for all of them)
     * @return buf
     */
    public DoubleBuffer storeRM(DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeRMAbsolute(this, buf.position(), buf, stride);
    }

    /**
     * Store the elements into the given buffer in row-major order, starting at the given absolute
     * index (the position is not used or modified), with {@code stride} elements between the starts
     * of consecutive rows.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the destination buffer
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the buffer are not checked for all of them)
     * @return buf
     */
    public DoubleBuffer storeRMAbsolute(int index, DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeRMAbsolute(this, index, buf, stride);
    }

    /**
     * Store the elements into the given buffer in row-major order, starting at its current position
     * and advancing the position accordingly, with {@code stride} elements between the starts of
     * consecutive rows.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the buffer are not checked for all of them)
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public DoubleBuffer storeRMRelative(DoubleBuffer buf, int stride) {
        if (buf.remaining() < 2L * stride) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRMAbsolute(this, pos, buf, stride);
        buf.position(pos + 2 * stride);
        return buf;
    }

    /**
     * Load the elements from the given buffer in row-major order, starting at its current position
     * (the position is not modified), with {@code stride} elements between the starts of
     * consecutive rows.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source buffer
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the buffer are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRM(DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(buf.position(), buf, stride);
    }

    /**
     * Load the elements from the given buffer in row-major order, starting at the given absolute
     * index (the position is not used or modified), with {@code stride} elements between the starts
     * of consecutive rows.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the source buffer
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the buffer are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRMAbsolute(int index, DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(index, buf, stride);
    }

    /**
     * Load the elements from the given buffer in row-major order, starting at its current position
     * and advancing the position accordingly, with {@code stride} elements between the starts of
     * consecutive rows.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source buffer
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the buffer are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the buffer than the position
     *        advances over; nothing is loaded and the position is unchanged
     */
    public static Double2x3 loadRMRelative(DoubleBuffer buf, int stride) {
        if (buf.remaining() < 2L * stride) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        Double2x3 r = StoreLoad.BB_OPS.loadRMAbsolute(pos, buf, stride);
        buf.position(pos + 2 * stride);
        return r;
    }

    /**
     * Store the elements into the given byte buffer in row-major order, starting at its current
     * position (the position is not modified), with {@code stride} elements between the starts of
     * consecutive rows.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the byte buffer are not checked for all of them)
     * @return buf
     */
    public ByteBuffer storeRM(ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeRMAbsolute(this, buf.position(), buf, stride);
    }

    /**
     * Store the elements into the given byte buffer in row-major order, starting at the given
     * absolute index (the position is not used or modified), with {@code stride} elements between
     * the starts of consecutive rows.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the destination byte buffer
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the byte buffer are not checked for all of them)
     * @return buf
     */
    public ByteBuffer storeRMAbsolute(int index, ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeRMAbsolute(this, index, buf, stride);
    }

    /**
     * Store the elements into the given byte buffer in row-major order, starting at its current
     * position and advancing the position accordingly, with {@code stride} elements between the
     * starts of consecutive rows.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the byte buffer are not checked for all of them)
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the byte buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public ByteBuffer storeRMRelative(ByteBuffer buf, int stride) {
        if (buf.remaining() < 2L * stride * 8) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRMAbsolute(this, pos, buf, stride);
        buf.position(pos + 2 * stride * 8);
        return buf;
    }

    /**
     * Load the elements from the given byte buffer in row-major order, starting at its current
     * position (the position is not modified), with {@code stride} elements between the starts of
     * consecutive rows.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source byte buffer
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the byte buffer are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRM(ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(buf.position(), buf, stride);
    }

    /**
     * Load the elements from the given byte buffer in row-major order, starting at the given
     * absolute index (the position is not used or modified), with {@code stride} elements between
     * the starts of consecutive rows.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the source byte buffer
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the byte buffer are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRMAbsolute(int index, ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(index, buf, stride);
    }

    /**
     * Load the elements from the given byte buffer in row-major order, starting at its current
     * position and advancing the position accordingly, with {@code stride} elements between the
     * starts of consecutive rows.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source byte buffer
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the byte buffer are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the byte buffer than the
     *        position advances over; nothing is loaded and the position is unchanged
     */
    public static Double2x3 loadRMRelative(ByteBuffer buf, int stride) {
        if (buf.remaining() < 2L * stride * 8) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        Double2x3 r = StoreLoad.BB_OPS.loadRMAbsolute(pos, buf, stride);
        buf.position(pos + 2 * stride * 8);
        return r;
    }

    /**
     * Store the elements into the given raw memory address in row-major order, with {@code stride}
     * elements between the starts of consecutive rows. No bounds or liveness checks are performed.
     * <p>
     * Valid input: any value, NaN and the infinities included; the memory at {@code address} must
     * be writable for all the elements.
     *
     * @param address the raw memory address
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the raw memory address are not checked for all of them)
     * @return this
     */
    public Double2x3 storeRMUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.storeRMUnsafe(this, address, stride);
    }

    /**
     * Load the elements from the given raw memory address in row-major order, with {@code stride}
     * elements between the starts of consecutive rows. No bounds or liveness checks are performed.
     * <p>
     * Valid input: any value, NaN and the infinities included; the memory at {@code address} must
     * be readable for all the elements.
     *
     * @param address the raw memory address
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the raw memory address are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRMUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.loadRMUnsafe(address, stride);
    }

    /**
     * Store the elements into the given memory segment in row-major order, with {@code stride}
     * elements between the starts of consecutive rows.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination memory segment
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the memory segment are not checked for all of them)
     * @return dest
     */
    public MemorySegment storeRM(MemorySegment dest, int stride) { return StoreLoad.SEG_OPS.storeRM(this, 0L, dest, stride); }

    /**
     * Store the elements into the given memory segment in row-major order, starting at the given
     * offset, with {@code stride} elements between the starts of consecutive rows.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param dest the destination memory segment
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the memory segment are not checked for all of them)
     * @return dest
     */
    public MemorySegment storeRM(long offset, MemorySegment dest, int stride) {
        return StoreLoad.SEG_OPS.storeRM(this, offset, dest, stride);
    }

    /**
     * Load the elements from the given memory segment in row-major order, with {@code stride}
     * elements between the starts of consecutive rows.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source memory segment
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the memory segment are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRM(MemorySegment src, int stride) { return StoreLoad.SEG_OPS.loadRM(0L, src, stride); }

    /**
     * Load the elements from the given memory segment in row-major order, starting at the given
     * offset, with {@code stride} elements between the starts of consecutive rows.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param src the source memory segment
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the memory segment are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRM(long offset, MemorySegment src, int stride) {
        return StoreLoad.SEG_OPS.loadRM(offset, src, stride);
    }

    /**
     * Store the elements into the given array in row-major order, converting each element to
     * {@code float}, starting at the given offset, with {@code stride} elements between the starts
     * of consecutive rows.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @param offset the start offset in the array, in elements
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the array are not checked for all of them)
     * @return dest
     */
    public float[] storeRM(float[] dest, int offset, int stride) {
        int _p1 = offset + stride;
        dest[offset] = (float) this.m00;
        dest[offset + 1] = (float) this.m01;
        dest[offset + 2] = (float) this.m02;
        dest[_p1] = (float) this.m10;
        dest[_p1 + 1] = (float) this.m11;
        dest[_p1 + 2] = (float) this.m12;
        return dest;
    }

    /**
     * Load the elements from the given array in row-major order, converting each element from
     * {@code float}, starting at the given offset, with {@code stride} elements between the starts
     * of consecutive rows.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source array
     * @param offset the start offset in the array, in elements
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the array are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRM(float[] src, int offset, int stride) {
        int _p1 = offset + stride;
        double _c0 = src[offset];
        double _c1 = src[offset + 1];
        double _c2 = src[offset + 2];
        double _c3 = src[_p1];
        double _c4 = src[_p1 + 1];
        double _c5 = src[_p1 + 2];
        return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
    }

    /**
     * Store the elements into the given buffer in row-major order, converting each element to
     * {@code float}, starting at its current position (the position is not modified), with
     * {@code stride} elements between the starts of consecutive rows.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the buffer are not checked for all of them)
     * @return buf
     */
    public FloatBuffer storeRM(FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeRMAbsolute(this, buf.position(), buf, stride);
    }

    /**
     * Store the elements into the given buffer in row-major order, converting each element to
     * {@code float}, starting at the given absolute index (the position is not used or modified),
     * with {@code stride} elements between the starts of consecutive rows.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the destination buffer
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the buffer are not checked for all of them)
     * @return buf
     */
    public FloatBuffer storeRMAbsolute(int index, FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeRMAbsolute(this, index, buf, stride);
    }

    /**
     * Store the elements into the given buffer in row-major order, converting each element to
     * {@code float}, starting at its current position and advancing the position accordingly, with
     * {@code stride} elements between the starts of consecutive rows.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the buffer are not checked for all of them)
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public FloatBuffer storeRMRelative(FloatBuffer buf, int stride) {
        if (buf.remaining() < 2L * stride) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRMAbsolute(this, pos, buf, stride);
        buf.position(pos + 2 * stride);
        return buf;
    }

    /**
     * Load the elements from the given buffer in row-major order, converting each element from
     * {@code float}, starting at its current position (the position is not modified), with
     * {@code stride} elements between the starts of consecutive rows.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source buffer
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the buffer are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRM(FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(buf.position(), buf, stride);
    }

    /**
     * Load the elements from the given buffer in row-major order, converting each element from
     * {@code float}, starting at the given absolute index (the position is not used or modified),
     * with {@code stride} elements between the starts of consecutive rows.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the source buffer
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the buffer are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRMAbsolute(int index, FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(index, buf, stride);
    }

    /**
     * Load the elements from the given buffer in row-major order, converting each element from
     * {@code float}, starting at its current position and advancing the position accordingly, with
     * {@code stride} elements between the starts of consecutive rows.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source buffer
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the buffer are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the buffer than the position
     *        advances over; nothing is loaded and the position is unchanged
     */
    public static Double2x3 loadRMRelative(FloatBuffer buf, int stride) {
        if (buf.remaining() < 2L * stride) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        Double2x3 r = StoreLoad.BB_OPS.loadRMAbsolute(pos, buf, stride);
        buf.position(pos + 2 * stride);
        return r;
    }

    /**
     * Store the elements into the given byte buffer in row-major order, converting each element to
     * {@code float}, starting at its current position (the position is not modified), with
     * {@code stride} elements between the starts of consecutive rows.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the byte buffer are not checked for all of them)
     * @return buf
     */
    public ByteBuffer storeRMFloat(ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeRMFloatAbsolute(this, buf.position(), buf, stride);
    }

    /**
     * Store the elements into the given byte buffer in row-major order, converting each element to
     * {@code float}, starting at the given absolute index (the position is not used or modified),
     * with {@code stride} elements between the starts of consecutive rows.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the destination byte buffer
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the byte buffer are not checked for all of them)
     * @return buf
     */
    public ByteBuffer storeRMFloatAbsolute(int index, ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeRMFloatAbsolute(this, index, buf, stride);
    }

    /**
     * Store the elements into the given byte buffer in row-major order, converting each element to
     * {@code float}, starting at its current position and advancing the position accordingly, with
     * {@code stride} elements between the starts of consecutive rows.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the byte buffer are not checked for all of them)
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the byte buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public ByteBuffer storeRMFloatRelative(ByteBuffer buf, int stride) {
        if (buf.remaining() < 2L * stride * 4) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRMFloatAbsolute(this, pos, buf, stride);
        buf.position(pos + 2 * stride * 4);
        return buf;
    }

    /**
     * Load the elements from the given byte buffer in row-major order, converting each element from
     * {@code float}, starting at its current position (the position is not modified), with
     * {@code stride} elements between the starts of consecutive rows.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source byte buffer
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the byte buffer are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRMFloat(ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMFloatAbsolute(buf.position(), buf, stride);
    }

    /**
     * Load the elements from the given byte buffer in row-major order, converting each element from
     * {@code float}, starting at the given absolute index (the position is not used or modified),
     * with {@code stride} elements between the starts of consecutive rows.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the source byte buffer
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the byte buffer are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRMFloatAbsolute(int index, ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMFloatAbsolute(index, buf, stride);
    }

    /**
     * Load the elements from the given byte buffer in row-major order, converting each element from
     * {@code float}, starting at its current position and advancing the position accordingly, with
     * {@code stride} elements between the starts of consecutive rows.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code buf}.
     *
     * @param buf the source byte buffer
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the byte buffer are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the byte buffer than the
     *        position advances over; nothing is loaded and the position is unchanged
     */
    public static Double2x3 loadRMFloatRelative(ByteBuffer buf, int stride) {
        if (buf.remaining() < 2L * stride * 4) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        Double2x3 r = StoreLoad.BB_OPS.loadRMFloatAbsolute(pos, buf, stride);
        buf.position(pos + 2 * stride * 4);
        return r;
    }

    /**
     * Store the elements into the given raw memory address in row-major order, converting each
     * element to {@code float}, with {@code stride} elements between the starts of consecutive
     * rows. No bounds or liveness checks are performed.
     * <p>
     * Valid input: any value, NaN and the infinities included; the memory at {@code address} must
     * be writable for all the elements.
     *
     * @param address the raw memory address
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the raw memory address are not checked for all of them)
     * @return this
     */
    public Double2x3 storeRMFloatUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.storeRMFloatUnsafe(this, address, stride);
    }

    /**
     * Load the elements from the given raw memory address in row-major order, converting each
     * element from {@code float}, with {@code stride} elements between the starts of consecutive
     * rows. No bounds or liveness checks are performed.
     * <p>
     * Valid input: any value, NaN and the infinities included; the memory at {@code address} must
     * be readable for all the elements.
     *
     * @param address the raw memory address
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the raw memory address are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRMFloatUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.loadRMFloatUnsafe(address, stride);
    }

    /**
     * Store the elements into the given memory segment in row-major order, converting each element
     * to {@code float}, with {@code stride} elements between the starts of consecutive rows.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination memory segment
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the memory segment are not checked for all of them)
     * @return dest
     */
    public MemorySegment storeRMFloat(MemorySegment dest, int stride) { return StoreLoad.SEG_OPS.storeRMFloat(this, 0L, dest, stride); }

    /**
     * Store the elements into the given memory segment in row-major order, converting each element
     * to {@code float}, starting at the given offset, with {@code stride} elements between the
     * starts of consecutive rows.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param dest the destination memory segment
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the memory segment are not checked for all of them)
     * @return dest
     */
    public MemorySegment storeRMFloat(long offset, MemorySegment dest, int stride) {
        return StoreLoad.SEG_OPS.storeRMFloat(this, offset, dest, stride);
    }

    /**
     * Load the elements from the given memory segment in row-major order, converting each element
     * from {@code float}, with {@code stride} elements between the starts of consecutive rows.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source memory segment
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the memory segment are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRMFloat(MemorySegment src, int stride) { return StoreLoad.SEG_OPS.loadRMFloat(0L, src, stride); }

    /**
     * Load the elements from the given memory segment in row-major order, converting each element
     * from {@code float}, starting at the given offset, with {@code stride} elements between the
     * starts of consecutive rows.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param src the source memory segment
     * @param stride the number of elements between the starts of consecutive rows; must be at least
     *        the number of elements of one row (with a smaller or negative stride the rows overlap
     *        and the bounds of the memory segment are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadRMFloat(long offset, MemorySegment src, int stride) {
        return StoreLoad.SEG_OPS.loadRMFloat(offset, src, stride);
    }

    /**
     * Store the elements into the given array in column-major order, identity-extended to a 3x3
     * matrix, starting at the given offset.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @param offset the start offset in the array, in elements
     * @return dest
     */
    public double[] storeCM3x3(double[] dest, int offset) {
        dest[offset] = this.m00;
        dest[offset + 1] = this.m10;
        dest[offset + 2] = 0.0;
        dest[offset + 3] = this.m01;
        dest[offset + 4] = this.m11;
        dest[offset + 5] = 0.0;
        dest[offset + 6] = this.m02;
        dest[offset + 7] = this.m12;
        dest[offset + 8] = 1.0;
        return dest;
    }

    /**
     * Store the elements into the given array in column-major order, identity-extended to a 3x3
     * matrix.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @return dest
     */
    public double[] storeCM3x3(double[] dest) { return storeCM3x3(dest, 0); }

    /**
     * Store the elements into the given buffer in column-major order, identity-extended to a 3x3
     * matrix, starting at its current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     */
    public DoubleBuffer storeCM3x3(DoubleBuffer buf) {
        return StoreLoad.BB_OPS.storeCM3x3Absolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given buffer in column-major order, identity-extended to a 3x3
     * matrix, starting at the given absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the destination buffer
     * @return buf
     */
    public DoubleBuffer storeCM3x3Absolute(int index, DoubleBuffer buf) {
        return StoreLoad.BB_OPS.storeCM3x3Absolute(this, index, buf);
    }

    /**
     * Store the elements into the given buffer in column-major order, identity-extended to a 3x3
     * matrix, starting at its current position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public DoubleBuffer storeCM3x3Relative(DoubleBuffer buf) {
        if (buf.remaining() < 9) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCM3x3Absolute(this, pos, buf);
        buf.position(pos + 9);
        return buf;
    }

    /**
     * Store the elements into the given byte buffer in column-major order, identity-extended to a
     * 3x3 matrix, starting at its current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     */
    public ByteBuffer storeCM3x3(ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeCM3x3Absolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given byte buffer in column-major order, identity-extended to a
     * 3x3 matrix, starting at the given absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the destination byte buffer
     * @return buf
     */
    public ByteBuffer storeCM3x3Absolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeCM3x3Absolute(this, index, buf);
    }

    /**
     * Store the elements into the given byte buffer in column-major order, identity-extended to a
     * 3x3 matrix, starting at its current position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the byte buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public ByteBuffer storeCM3x3Relative(ByteBuffer buf) {
        if (buf.remaining() < 72) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCM3x3Absolute(this, pos, buf);
        buf.position(pos + 72);
        return buf;
    }

    /**
     * Store the elements into the given raw memory address in column-major order, identity-extended
     * to a 3x3 matrix. No bounds or liveness checks are performed.
     * <p>
     * Valid input: any value, NaN and the infinities included; the memory at {@code address} must
     * be writable for all the elements.
     *
     * @param address the raw memory address
     * @return this
     */
    public Double2x3 storeCM3x3Unsafe(long address) {
        return StoreLoad.RAW_OPS.storeCM3x3Unsafe(this, address);
    }

    /**
     * Store the elements into the given memory segment in column-major order, identity-extended to
     * a 3x3 matrix.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment storeCM3x3(MemorySegment dest) { return StoreLoad.SEG_OPS.storeCM3x3(this, 0L, dest); }

    /**
     * Store the elements into the given memory segment in column-major order, identity-extended to
     * a 3x3 matrix, starting at the given offset.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment storeCM3x3(long offset, MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeCM3x3(this, offset, dest);
    }

    /**
     * Store the elements into the given array in column-major order, identity-extended to a 3x3
     * matrix, converting each element to {@code float}, starting at the given offset.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @param offset the start offset in the array, in elements
     * @return dest
     */
    public float[] storeCM3x3(float[] dest, int offset) {
        dest[offset] = (float) this.m00;
        dest[offset + 1] = (float) this.m10;
        dest[offset + 2] = 0.0f;
        dest[offset + 3] = (float) this.m01;
        dest[offset + 4] = (float) this.m11;
        dest[offset + 5] = 0.0f;
        dest[offset + 6] = (float) this.m02;
        dest[offset + 7] = (float) this.m12;
        dest[offset + 8] = 1.0f;
        return dest;
    }

    /**
     * Store the elements into the given array in column-major order, identity-extended to a 3x3
     * matrix, converting each element to {@code float}.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @return dest
     */
    public float[] storeCM3x3(float[] dest) { return storeCM3x3(dest, 0); }

    /**
     * Store the elements into the given buffer in column-major order, identity-extended to a 3x3
     * matrix, converting each element to {@code float}, starting at its current position (the
     * position is not modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     */
    public FloatBuffer storeCM3x3(FloatBuffer buf) {
        return StoreLoad.BB_OPS.storeCM3x3Absolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given buffer in column-major order, identity-extended to a 3x3
     * matrix, converting each element to {@code float}, starting at the given absolute index (the
     * position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the destination buffer
     * @return buf
     */
    public FloatBuffer storeCM3x3Absolute(int index, FloatBuffer buf) {
        return StoreLoad.BB_OPS.storeCM3x3Absolute(this, index, buf);
    }

    /**
     * Store the elements into the given buffer in column-major order, identity-extended to a 3x3
     * matrix, converting each element to {@code float}, starting at its current position and
     * advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public FloatBuffer storeCM3x3Relative(FloatBuffer buf) {
        if (buf.remaining() < 9) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCM3x3Absolute(this, pos, buf);
        buf.position(pos + 9);
        return buf;
    }

    /**
     * Store the elements into the given byte buffer in column-major order, identity-extended to a
     * 3x3 matrix, converting each element to {@code float}, starting at its current position (the
     * position is not modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     */
    public ByteBuffer storeCM3x3Float(ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeCM3x3FloatAbsolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given byte buffer in column-major order, identity-extended to a
     * 3x3 matrix, converting each element to {@code float}, starting at the given absolute index
     * (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the destination byte buffer
     * @return buf
     */
    public ByteBuffer storeCM3x3FloatAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeCM3x3FloatAbsolute(this, index, buf);
    }

    /**
     * Store the elements into the given byte buffer in column-major order, identity-extended to a
     * 3x3 matrix, converting each element to {@code float}, starting at its current position and
     * advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the byte buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public ByteBuffer storeCM3x3FloatRelative(ByteBuffer buf) {
        if (buf.remaining() < 36) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCM3x3FloatAbsolute(this, pos, buf);
        buf.position(pos + 36);
        return buf;
    }

    /**
     * Store the elements into the given raw memory address in column-major order, identity-extended
     * to a 3x3 matrix, converting each element to {@code float}. No bounds or liveness checks are
     * performed.
     * <p>
     * Valid input: any value, NaN and the infinities included; the memory at {@code address} must
     * be writable for all the elements.
     *
     * @param address the raw memory address
     * @return this
     */
    public Double2x3 storeCM3x3FloatUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeCM3x3FloatUnsafe(this, address);
    }

    /**
     * Store the elements into the given memory segment in column-major order, identity-extended to
     * a 3x3 matrix, converting each element to {@code float}.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment storeCM3x3Float(MemorySegment dest) { return StoreLoad.SEG_OPS.storeCM3x3Float(this, 0L, dest); }

    /**
     * Store the elements into the given memory segment in column-major order, identity-extended to
     * a 3x3 matrix, converting each element to {@code float}, starting at the given offset.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment storeCM3x3Float(long offset, MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeCM3x3Float(this, offset, dest);
    }

    /**
     * Store the elements into the given array in row-major order, identity-extended to a 3x3
     * matrix, starting at the given offset.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @param offset the start offset in the array, in elements
     * @return dest
     */
    public double[] storeRM3x3(double[] dest, int offset) {
        dest[offset] = this.m00;
        dest[offset + 1] = this.m01;
        dest[offset + 2] = this.m02;
        dest[offset + 3] = this.m10;
        dest[offset + 4] = this.m11;
        dest[offset + 5] = this.m12;
        dest[offset + 6] = 0.0;
        dest[offset + 7] = 0.0;
        dest[offset + 8] = 1.0;
        return dest;
    }

    /**
     * Store the elements into the given array in row-major order, identity-extended to a 3x3
     * matrix.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @return dest
     */
    public double[] storeRM3x3(double[] dest) { return storeRM3x3(dest, 0); }

    /**
     * Store the elements into the given buffer in row-major order, identity-extended to a 3x3
     * matrix, starting at its current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     */
    public DoubleBuffer storeRM3x3(DoubleBuffer buf) {
        return StoreLoad.BB_OPS.storeRM3x3Absolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given buffer in row-major order, identity-extended to a 3x3
     * matrix, starting at the given absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the destination buffer
     * @return buf
     */
    public DoubleBuffer storeRM3x3Absolute(int index, DoubleBuffer buf) {
        return StoreLoad.BB_OPS.storeRM3x3Absolute(this, index, buf);
    }

    /**
     * Store the elements into the given buffer in row-major order, identity-extended to a 3x3
     * matrix, starting at its current position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public DoubleBuffer storeRM3x3Relative(DoubleBuffer buf) {
        if (buf.remaining() < 9) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRM3x3Absolute(this, pos, buf);
        buf.position(pos + 9);
        return buf;
    }

    /**
     * Store the elements into the given byte buffer in row-major order, identity-extended to a 3x3
     * matrix, starting at its current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     */
    public ByteBuffer storeRM3x3(ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeRM3x3Absolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given byte buffer in row-major order, identity-extended to a 3x3
     * matrix, starting at the given absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the destination byte buffer
     * @return buf
     */
    public ByteBuffer storeRM3x3Absolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeRM3x3Absolute(this, index, buf);
    }

    /**
     * Store the elements into the given byte buffer in row-major order, identity-extended to a 3x3
     * matrix, starting at its current position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the byte buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public ByteBuffer storeRM3x3Relative(ByteBuffer buf) {
        if (buf.remaining() < 72) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRM3x3Absolute(this, pos, buf);
        buf.position(pos + 72);
        return buf;
    }

    /**
     * Store the elements into the given raw memory address in row-major order, identity-extended to
     * a 3x3 matrix. No bounds or liveness checks are performed.
     * <p>
     * Valid input: any value, NaN and the infinities included; the memory at {@code address} must
     * be writable for all the elements.
     *
     * @param address the raw memory address
     * @return this
     */
    public Double2x3 storeRM3x3Unsafe(long address) {
        return StoreLoad.RAW_OPS.storeRM3x3Unsafe(this, address);
    }

    /**
     * Store the elements into the given memory segment in row-major order, identity-extended to a
     * 3x3 matrix.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment storeRM3x3(MemorySegment dest) { return StoreLoad.SEG_OPS.storeRM3x3(this, 0L, dest); }

    /**
     * Store the elements into the given memory segment in row-major order, identity-extended to a
     * 3x3 matrix, starting at the given offset.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment storeRM3x3(long offset, MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeRM3x3(this, offset, dest);
    }

    /**
     * Store the elements into the given array in row-major order, identity-extended to a 3x3
     * matrix, converting each element to {@code float}, starting at the given offset.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @param offset the start offset in the array, in elements
     * @return dest
     */
    public float[] storeRM3x3(float[] dest, int offset) {
        dest[offset] = (float) this.m00;
        dest[offset + 1] = (float) this.m01;
        dest[offset + 2] = (float) this.m02;
        dest[offset + 3] = (float) this.m10;
        dest[offset + 4] = (float) this.m11;
        dest[offset + 5] = (float) this.m12;
        dest[offset + 6] = 0.0f;
        dest[offset + 7] = 0.0f;
        dest[offset + 8] = 1.0f;
        return dest;
    }

    /**
     * Store the elements into the given array in row-major order, identity-extended to a 3x3
     * matrix, converting each element to {@code float}.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @return dest
     */
    public float[] storeRM3x3(float[] dest) { return storeRM3x3(dest, 0); }

    /**
     * Store the elements into the given buffer in row-major order, identity-extended to a 3x3
     * matrix, converting each element to {@code float}, starting at its current position (the
     * position is not modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     */
    public FloatBuffer storeRM3x3(FloatBuffer buf) {
        return StoreLoad.BB_OPS.storeRM3x3Absolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given buffer in row-major order, identity-extended to a 3x3
     * matrix, converting each element to {@code float}, starting at the given absolute index (the
     * position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the destination buffer
     * @return buf
     */
    public FloatBuffer storeRM3x3Absolute(int index, FloatBuffer buf) {
        return StoreLoad.BB_OPS.storeRM3x3Absolute(this, index, buf);
    }

    /**
     * Store the elements into the given buffer in row-major order, identity-extended to a 3x3
     * matrix, converting each element to {@code float}, starting at its current position and
     * advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public FloatBuffer storeRM3x3Relative(FloatBuffer buf) {
        if (buf.remaining() < 9) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRM3x3Absolute(this, pos, buf);
        buf.position(pos + 9);
        return buf;
    }

    /**
     * Store the elements into the given byte buffer in row-major order, identity-extended to a 3x3
     * matrix, converting each element to {@code float}, starting at its current position (the
     * position is not modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     */
    public ByteBuffer storeRM3x3Float(ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeRM3x3FloatAbsolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given byte buffer in row-major order, identity-extended to a 3x3
     * matrix, converting each element to {@code float}, starting at the given absolute index (the
     * position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the destination byte buffer
     * @return buf
     */
    public ByteBuffer storeRM3x3FloatAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeRM3x3FloatAbsolute(this, index, buf);
    }

    /**
     * Store the elements into the given byte buffer in row-major order, identity-extended to a 3x3
     * matrix, converting each element to {@code float}, starting at its current position and
     * advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the byte buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public ByteBuffer storeRM3x3FloatRelative(ByteBuffer buf) {
        if (buf.remaining() < 36) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRM3x3FloatAbsolute(this, pos, buf);
        buf.position(pos + 36);
        return buf;
    }

    /**
     * Store the elements into the given raw memory address in row-major order, identity-extended to
     * a 3x3 matrix, converting each element to {@code float}. No bounds or liveness checks are
     * performed.
     * <p>
     * Valid input: any value, NaN and the infinities included; the memory at {@code address} must
     * be writable for all the elements.
     *
     * @param address the raw memory address
     * @return this
     */
    public Double2x3 storeRM3x3FloatUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeRM3x3FloatUnsafe(this, address);
    }

    /**
     * Store the elements into the given memory segment in row-major order, identity-extended to a
     * 3x3 matrix, converting each element to {@code float}.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment storeRM3x3Float(MemorySegment dest) { return StoreLoad.SEG_OPS.storeRM3x3Float(this, 0L, dest); }

    /**
     * Store the elements into the given memory segment in row-major order, identity-extended to a
     * 3x3 matrix, converting each element to {@code float}, starting at the given offset.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment storeRM3x3Float(long offset, MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeRM3x3Float(this, offset, dest);
    }

    /**
     * Store the elements into the given array in column-major order, extended to a 4x4 matrix with
     * the translation column moved to its last column and identity filling the gap, starting at the
     * given offset.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @param offset the start offset in the array, in elements
     * @return dest
     */
    public double[] storeCM4x4(double[] dest, int offset) {
        dest[offset] = this.m00;
        dest[offset + 1] = this.m10;
        dest[offset + 2] = 0.0;
        dest[offset + 3] = 0.0;
        dest[offset + 4] = this.m01;
        dest[offset + 5] = this.m11;
        dest[offset + 6] = 0.0;
        dest[offset + 7] = 0.0;
        dest[offset + 8] = 0.0;
        dest[offset + 9] = 0.0;
        dest[offset + 10] = 1.0;
        dest[offset + 11] = 0.0;
        dest[offset + 12] = this.m02;
        dest[offset + 13] = this.m12;
        dest[offset + 14] = 0.0;
        dest[offset + 15] = 1.0;
        return dest;
    }

    /**
     * Store the elements into the given array in column-major order, extended to a 4x4 matrix with
     * the translation column moved to its last column and identity filling the gap.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @return dest
     */
    public double[] storeCM4x4(double[] dest) { return storeCM4x4(dest, 0); }

    /**
     * Store the elements into the given buffer in column-major order, extended to a 4x4 matrix with
     * the translation column moved to its last column and identity filling the gap, starting at its
     * current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     */
    public DoubleBuffer storeCM4x4(DoubleBuffer buf) {
        return StoreLoad.BB_OPS.storeCM4x4Absolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given buffer in column-major order, extended to a 4x4 matrix with
     * the translation column moved to its last column and identity filling the gap, starting at the
     * given absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the destination buffer
     * @return buf
     */
    public DoubleBuffer storeCM4x4Absolute(int index, DoubleBuffer buf) {
        return StoreLoad.BB_OPS.storeCM4x4Absolute(this, index, buf);
    }

    /**
     * Store the elements into the given buffer in column-major order, extended to a 4x4 matrix with
     * the translation column moved to its last column and identity filling the gap, starting at its
     * current position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public DoubleBuffer storeCM4x4Relative(DoubleBuffer buf) {
        if (buf.remaining() < 16) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCM4x4Absolute(this, pos, buf);
        buf.position(pos + 16);
        return buf;
    }

    /**
     * Store the elements into the given byte buffer in column-major order, extended to a 4x4 matrix
     * with the translation column moved to its last column and identity filling the gap, starting
     * at its current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     */
    public ByteBuffer storeCM4x4(ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeCM4x4Absolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given byte buffer in column-major order, extended to a 4x4 matrix
     * with the translation column moved to its last column and identity filling the gap, starting
     * at the given absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the destination byte buffer
     * @return buf
     */
    public ByteBuffer storeCM4x4Absolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeCM4x4Absolute(this, index, buf);
    }

    /**
     * Store the elements into the given byte buffer in column-major order, extended to a 4x4 matrix
     * with the translation column moved to its last column and identity filling the gap, starting
     * at its current position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the byte buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public ByteBuffer storeCM4x4Relative(ByteBuffer buf) {
        if (buf.remaining() < 128) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCM4x4Absolute(this, pos, buf);
        buf.position(pos + 128);
        return buf;
    }

    /**
     * Store the elements into the given raw memory address in column-major order, extended to a 4x4
     * matrix with the translation column moved to its last column and identity filling the gap. No
     * bounds or liveness checks are performed.
     * <p>
     * Valid input: any value, NaN and the infinities included; the memory at {@code address} must
     * be writable for all the elements.
     *
     * @param address the raw memory address
     * @return this
     */
    public Double2x3 storeCM4x4Unsafe(long address) {
        return StoreLoad.RAW_OPS.storeCM4x4Unsafe(this, address);
    }

    /**
     * Store the elements into the given memory segment in column-major order, extended to a 4x4
     * matrix with the translation column moved to its last column and identity filling the gap.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment storeCM4x4(MemorySegment dest) { return StoreLoad.SEG_OPS.storeCM4x4(this, 0L, dest); }

    /**
     * Store the elements into the given memory segment in column-major order, extended to a 4x4
     * matrix with the translation column moved to its last column and identity filling the gap,
     * starting at the given offset.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment storeCM4x4(long offset, MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeCM4x4(this, offset, dest);
    }

    /**
     * Store the elements into the given array in column-major order, extended to a 4x4 matrix with
     * the translation column moved to its last column and identity filling the gap, converting each
     * element to {@code float}, starting at the given offset.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @param offset the start offset in the array, in elements
     * @return dest
     */
    public float[] storeCM4x4(float[] dest, int offset) {
        dest[offset] = (float) this.m00;
        dest[offset + 1] = (float) this.m10;
        dest[offset + 2] = 0.0f;
        dest[offset + 3] = 0.0f;
        dest[offset + 4] = (float) this.m01;
        dest[offset + 5] = (float) this.m11;
        dest[offset + 6] = 0.0f;
        dest[offset + 7] = 0.0f;
        dest[offset + 8] = 0.0f;
        dest[offset + 9] = 0.0f;
        dest[offset + 10] = 1.0f;
        dest[offset + 11] = 0.0f;
        dest[offset + 12] = (float) this.m02;
        dest[offset + 13] = (float) this.m12;
        dest[offset + 14] = 0.0f;
        dest[offset + 15] = 1.0f;
        return dest;
    }

    /**
     * Store the elements into the given array in column-major order, extended to a 4x4 matrix with
     * the translation column moved to its last column and identity filling the gap, converting each
     * element to {@code float}.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @return dest
     */
    public float[] storeCM4x4(float[] dest) { return storeCM4x4(dest, 0); }

    /**
     * Store the elements into the given buffer in column-major order, extended to a 4x4 matrix with
     * the translation column moved to its last column and identity filling the gap, converting each
     * element to {@code float}, starting at its current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     */
    public FloatBuffer storeCM4x4(FloatBuffer buf) {
        return StoreLoad.BB_OPS.storeCM4x4Absolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given buffer in column-major order, extended to a 4x4 matrix with
     * the translation column moved to its last column and identity filling the gap, converting each
     * element to {@code float}, starting at the given absolute index (the position is not used or
     * modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the destination buffer
     * @return buf
     */
    public FloatBuffer storeCM4x4Absolute(int index, FloatBuffer buf) {
        return StoreLoad.BB_OPS.storeCM4x4Absolute(this, index, buf);
    }

    /**
     * Store the elements into the given buffer in column-major order, extended to a 4x4 matrix with
     * the translation column moved to its last column and identity filling the gap, converting each
     * element to {@code float}, starting at its current position and advancing the position
     * accordingly.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public FloatBuffer storeCM4x4Relative(FloatBuffer buf) {
        if (buf.remaining() < 16) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCM4x4Absolute(this, pos, buf);
        buf.position(pos + 16);
        return buf;
    }

    /**
     * Store the elements into the given byte buffer in column-major order, extended to a 4x4 matrix
     * with the translation column moved to its last column and identity filling the gap, converting
     * each element to {@code float}, starting at its current position (the position is not
     * modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     */
    public ByteBuffer storeCM4x4Float(ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeCM4x4FloatAbsolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given byte buffer in column-major order, extended to a 4x4 matrix
     * with the translation column moved to its last column and identity filling the gap, converting
     * each element to {@code float}, starting at the given absolute index (the position is not used
     * or modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the destination byte buffer
     * @return buf
     */
    public ByteBuffer storeCM4x4FloatAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeCM4x4FloatAbsolute(this, index, buf);
    }

    /**
     * Store the elements into the given byte buffer in column-major order, extended to a 4x4 matrix
     * with the translation column moved to its last column and identity filling the gap, converting
     * each element to {@code float}, starting at its current position and advancing the position
     * accordingly.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the byte buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public ByteBuffer storeCM4x4FloatRelative(ByteBuffer buf) {
        if (buf.remaining() < 64) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCM4x4FloatAbsolute(this, pos, buf);
        buf.position(pos + 64);
        return buf;
    }

    /**
     * Store the elements into the given raw memory address in column-major order, extended to a 4x4
     * matrix with the translation column moved to its last column and identity filling the gap,
     * converting each element to {@code float}. No bounds or liveness checks are performed.
     * <p>
     * Valid input: any value, NaN and the infinities included; the memory at {@code address} must
     * be writable for all the elements.
     *
     * @param address the raw memory address
     * @return this
     */
    public Double2x3 storeCM4x4FloatUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeCM4x4FloatUnsafe(this, address);
    }

    /**
     * Store the elements into the given memory segment in column-major order, extended to a 4x4
     * matrix with the translation column moved to its last column and identity filling the gap,
     * converting each element to {@code float}.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment storeCM4x4Float(MemorySegment dest) { return StoreLoad.SEG_OPS.storeCM4x4Float(this, 0L, dest); }

    /**
     * Store the elements into the given memory segment in column-major order, extended to a 4x4
     * matrix with the translation column moved to its last column and identity filling the gap,
     * converting each element to {@code float}, starting at the given offset.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment storeCM4x4Float(long offset, MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeCM4x4Float(this, offset, dest);
    }

    /**
     * Store the elements into the given array in row-major order, extended to a 4x4 matrix with the
     * translation column moved to its last column and identity filling the gap, starting at the
     * given offset.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @param offset the start offset in the array, in elements
     * @return dest
     */
    public double[] storeRM4x4(double[] dest, int offset) {
        dest[offset] = this.m00;
        dest[offset + 1] = this.m01;
        dest[offset + 2] = 0.0;
        dest[offset + 3] = this.m02;
        dest[offset + 4] = this.m10;
        dest[offset + 5] = this.m11;
        dest[offset + 6] = 0.0;
        dest[offset + 7] = this.m12;
        dest[offset + 8] = 0.0;
        dest[offset + 9] = 0.0;
        dest[offset + 10] = 1.0;
        dest[offset + 11] = 0.0;
        dest[offset + 12] = 0.0;
        dest[offset + 13] = 0.0;
        dest[offset + 14] = 0.0;
        dest[offset + 15] = 1.0;
        return dest;
    }

    /**
     * Store the elements into the given array in row-major order, extended to a 4x4 matrix with the
     * translation column moved to its last column and identity filling the gap.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @return dest
     */
    public double[] storeRM4x4(double[] dest) { return storeRM4x4(dest, 0); }

    /**
     * Store the elements into the given buffer in row-major order, extended to a 4x4 matrix with
     * the translation column moved to its last column and identity filling the gap, starting at its
     * current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     */
    public DoubleBuffer storeRM4x4(DoubleBuffer buf) {
        return StoreLoad.BB_OPS.storeRM4x4Absolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given buffer in row-major order, extended to a 4x4 matrix with
     * the translation column moved to its last column and identity filling the gap, starting at the
     * given absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the destination buffer
     * @return buf
     */
    public DoubleBuffer storeRM4x4Absolute(int index, DoubleBuffer buf) {
        return StoreLoad.BB_OPS.storeRM4x4Absolute(this, index, buf);
    }

    /**
     * Store the elements into the given buffer in row-major order, extended to a 4x4 matrix with
     * the translation column moved to its last column and identity filling the gap, starting at its
     * current position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public DoubleBuffer storeRM4x4Relative(DoubleBuffer buf) {
        if (buf.remaining() < 16) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRM4x4Absolute(this, pos, buf);
        buf.position(pos + 16);
        return buf;
    }

    /**
     * Store the elements into the given byte buffer in row-major order, extended to a 4x4 matrix
     * with the translation column moved to its last column and identity filling the gap, starting
     * at its current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     */
    public ByteBuffer storeRM4x4(ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeRM4x4Absolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given byte buffer in row-major order, extended to a 4x4 matrix
     * with the translation column moved to its last column and identity filling the gap, starting
     * at the given absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the destination byte buffer
     * @return buf
     */
    public ByteBuffer storeRM4x4Absolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeRM4x4Absolute(this, index, buf);
    }

    /**
     * Store the elements into the given byte buffer in row-major order, extended to a 4x4 matrix
     * with the translation column moved to its last column and identity filling the gap, starting
     * at its current position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the byte buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public ByteBuffer storeRM4x4Relative(ByteBuffer buf) {
        if (buf.remaining() < 128) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRM4x4Absolute(this, pos, buf);
        buf.position(pos + 128);
        return buf;
    }

    /**
     * Store the elements into the given raw memory address in row-major order, extended to a 4x4
     * matrix with the translation column moved to its last column and identity filling the gap. No
     * bounds or liveness checks are performed.
     * <p>
     * Valid input: any value, NaN and the infinities included; the memory at {@code address} must
     * be writable for all the elements.
     *
     * @param address the raw memory address
     * @return this
     */
    public Double2x3 storeRM4x4Unsafe(long address) {
        return StoreLoad.RAW_OPS.storeRM4x4Unsafe(this, address);
    }

    /**
     * Store the elements into the given memory segment in row-major order, extended to a 4x4 matrix
     * with the translation column moved to its last column and identity filling the gap.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment storeRM4x4(MemorySegment dest) { return StoreLoad.SEG_OPS.storeRM4x4(this, 0L, dest); }

    /**
     * Store the elements into the given memory segment in row-major order, extended to a 4x4 matrix
     * with the translation column moved to its last column and identity filling the gap, starting
     * at the given offset.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment storeRM4x4(long offset, MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeRM4x4(this, offset, dest);
    }

    /**
     * Store the elements into the given array in row-major order, extended to a 4x4 matrix with the
     * translation column moved to its last column and identity filling the gap, converting each
     * element to {@code float}, starting at the given offset.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @param offset the start offset in the array, in elements
     * @return dest
     */
    public float[] storeRM4x4(float[] dest, int offset) {
        dest[offset] = (float) this.m00;
        dest[offset + 1] = (float) this.m01;
        dest[offset + 2] = 0.0f;
        dest[offset + 3] = (float) this.m02;
        dest[offset + 4] = (float) this.m10;
        dest[offset + 5] = (float) this.m11;
        dest[offset + 6] = 0.0f;
        dest[offset + 7] = (float) this.m12;
        dest[offset + 8] = 0.0f;
        dest[offset + 9] = 0.0f;
        dest[offset + 10] = 1.0f;
        dest[offset + 11] = 0.0f;
        dest[offset + 12] = 0.0f;
        dest[offset + 13] = 0.0f;
        dest[offset + 14] = 0.0f;
        dest[offset + 15] = 1.0f;
        return dest;
    }

    /**
     * Store the elements into the given array in row-major order, extended to a 4x4 matrix with the
     * translation column moved to its last column and identity filling the gap, converting each
     * element to {@code float}.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @return dest
     */
    public float[] storeRM4x4(float[] dest) { return storeRM4x4(dest, 0); }

    /**
     * Store the elements into the given buffer in row-major order, extended to a 4x4 matrix with
     * the translation column moved to its last column and identity filling the gap, converting each
     * element to {@code float}, starting at its current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     */
    public FloatBuffer storeRM4x4(FloatBuffer buf) {
        return StoreLoad.BB_OPS.storeRM4x4Absolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given buffer in row-major order, extended to a 4x4 matrix with
     * the translation column moved to its last column and identity filling the gap, converting each
     * element to {@code float}, starting at the given absolute index (the position is not used or
     * modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute element index in the buffer
     * @param buf the destination buffer
     * @return buf
     */
    public FloatBuffer storeRM4x4Absolute(int index, FloatBuffer buf) {
        return StoreLoad.BB_OPS.storeRM4x4Absolute(this, index, buf);
    }

    /**
     * Store the elements into the given buffer in row-major order, extended to a 4x4 matrix with
     * the translation column moved to its last column and identity filling the gap, converting each
     * element to {@code float}, starting at its current position and advancing the position
     * accordingly.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public FloatBuffer storeRM4x4Relative(FloatBuffer buf) {
        if (buf.remaining() < 16) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRM4x4Absolute(this, pos, buf);
        buf.position(pos + 16);
        return buf;
    }

    /**
     * Store the elements into the given byte buffer in row-major order, extended to a 4x4 matrix
     * with the translation column moved to its last column and identity filling the gap, converting
     * each element to {@code float}, starting at its current position (the position is not
     * modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     */
    public ByteBuffer storeRM4x4Float(ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeRM4x4FloatAbsolute(this, buf.position(), buf);
    }

    /**
     * Store the elements into the given byte buffer in row-major order, extended to a 4x4 matrix
     * with the translation column moved to its last column and identity filling the gap, converting
     * each element to {@code float}, starting at the given absolute index (the position is not used
     * or modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param buf the destination byte buffer
     * @return buf
     */
    public ByteBuffer storeRM4x4FloatAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeRM4x4FloatAbsolute(this, index, buf);
    }

    /**
     * Store the elements into the given byte buffer in row-major order, extended to a 4x4 matrix
     * with the translation column moved to its last column and identity filling the gap, converting
     * each element to {@code float}, starting at its current position and advancing the position
     * accordingly.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code buf}.
     *
     * @param buf the destination byte buffer
     * @return buf
     * @throws java.nio.BufferOverflowException if less remains in the byte buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public ByteBuffer storeRM4x4FloatRelative(ByteBuffer buf) {
        if (buf.remaining() < 64) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRM4x4FloatAbsolute(this, pos, buf);
        buf.position(pos + 64);
        return buf;
    }

    /**
     * Store the elements into the given raw memory address in row-major order, extended to a 4x4
     * matrix with the translation column moved to its last column and identity filling the gap,
     * converting each element to {@code float}. No bounds or liveness checks are performed.
     * <p>
     * Valid input: any value, NaN and the infinities included; the memory at {@code address} must
     * be writable for all the elements.
     *
     * @param address the raw memory address
     * @return this
     */
    public Double2x3 storeRM4x4FloatUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeRM4x4FloatUnsafe(this, address);
    }

    /**
     * Store the elements into the given memory segment in row-major order, extended to a 4x4 matrix
     * with the translation column moved to its last column and identity filling the gap, converting
     * each element to {@code float}.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment storeRM4x4Float(MemorySegment dest) { return StoreLoad.SEG_OPS.storeRM4x4Float(this, 0L, dest); }

    /**
     * Store the elements into the given memory segment in row-major order, extended to a 4x4 matrix
     * with the translation column moved to its last column and identity filling the gap, converting
     * each element to {@code float}, starting at the given offset.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment storeRM4x4Float(long offset, MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeRM4x4Float(this, offset, dest);
    }

    /**
     * Store the elements into the given array in column-major order.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @return dest
     */
    public double[] store(double[] dest) { return storeCM(dest, 0); }

    /**
     * Store the elements into the given array in column-major order, starting at the given offset.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @param offset the start offset in the array, in elements
     * @return dest
     */
    public double[] store(double[] dest, int offset) { return storeCM(dest, offset); }

    /**
     * Store the elements into the given buffer in column-major order, starting at its current
     * position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination buffer
     * @return dest
     */
    public DoubleBuffer store(DoubleBuffer dest) { return StoreLoad.BB_OPS.storeCMAbsolute(this, dest.position(), dest); }

    /**
     * Store the elements into the given buffer in column-major order, starting at the given
     * absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param index the absolute element index in the buffer
     * @param dest the destination buffer
     * @return dest
     */
    public DoubleBuffer store(int index, DoubleBuffer dest) { return StoreLoad.BB_OPS.storeCMAbsolute(this, index, dest); }

    /**
     * Store the elements into the given buffer in column-major order, starting at its current
     * position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination buffer
     * @return dest
     * @throws java.nio.BufferOverflowException if less remains in the buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public DoubleBuffer storeRelative(DoubleBuffer dest) { return storeCMRelative(dest); }

    /**
     * Store the elements into the given array in column-major order, converting each element to
     * {@code float}.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @return dest
     */
    public float[] store(float[] dest) { return storeCM(dest, 0); }

    /**
     * Store the elements into the given array in column-major order, converting each element to
     * {@code float}, starting at the given offset.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @param offset the start offset in the array, in elements
     * @return dest
     */
    public float[] store(float[] dest, int offset) { return storeCM(dest, offset); }

    /**
     * Store the elements into the given buffer in column-major order, converting each element to
     * {@code float}, starting at its current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination buffer
     * @return dest
     */
    public FloatBuffer store(FloatBuffer dest) { return StoreLoad.BB_OPS.storeCMAbsolute(this, dest.position(), dest); }

    /**
     * Store the elements into the given buffer in column-major order, converting each element to
     * {@code float}, starting at the given absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param index the absolute element index in the buffer
     * @param dest the destination buffer
     * @return dest
     */
    public FloatBuffer store(int index, FloatBuffer dest) { return StoreLoad.BB_OPS.storeCMAbsolute(this, index, dest); }

    /**
     * Store the elements into the given buffer in column-major order, converting each element to
     * {@code float}, starting at its current position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination buffer
     * @return dest
     * @throws java.nio.BufferOverflowException if less remains in the buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public FloatBuffer storeRelative(FloatBuffer dest) { return storeCMRelative(dest); }

    /**
     * Store the elements into the given byte buffer in column-major order, starting at its current
     * position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination byte buffer
     * @return dest
     */
    public ByteBuffer store(ByteBuffer dest) { return StoreLoad.BB_OPS.storeCMAbsolute(this, dest.position(), dest); }

    /**
     * Store the elements into the given byte buffer in column-major order, starting at the given
     * absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param dest the destination byte buffer
     * @return dest
     */
    public ByteBuffer store(int index, ByteBuffer dest) { return StoreLoad.BB_OPS.storeCMAbsolute(this, index, dest); }

    /**
     * Store the elements into the given byte buffer in column-major order, starting at its current
     * position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination byte buffer
     * @return dest
     * @throws java.nio.BufferOverflowException if less remains in the byte buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public ByteBuffer storeRelative(ByteBuffer dest) { return storeCMRelative(dest); }

    /**
     * Store the elements into the given memory segment in column-major order.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment store(MemorySegment dest) { return StoreLoad.SEG_OPS.storeCM(this, 0L, dest); }

    /**
     * Store the elements into the given memory segment in column-major order, starting at the given
     * offset.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment store(long offset, MemorySegment dest) { return StoreLoad.SEG_OPS.storeCM(this, offset, dest); }

    /**
     * Store the elements into the given raw memory address in column-major order. No bounds or
     * liveness checks are performed.
     * <p>
     * Valid input: any value, NaN and the infinities included; the memory at {@code address} must
     * be writable for all the elements.
     *
     * @param address the raw memory address
     * @return this
     */
    public Double2x3 storeUnsafe(long address) { return StoreLoad.RAW_OPS.storeCMUnsafe(this, address); }

    /**
     * Store the elements into the given array in column-major order, starting at the given offset,
     * with {@code stride} elements between the starts of consecutive columns.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @param offset the start offset in the array, in elements
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the array are not checked for all of them)
     * @return dest
     */
    public double[] store(double[] dest, int offset, int stride) { return storeCM(dest, offset, stride); }

    /**
     * Store the elements into the given array in column-major order, converting each element to
     * {@code float}, starting at the given offset, with {@code stride} elements between the starts
     * of consecutive columns.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @param offset the start offset in the array, in elements
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the array are not checked for all of them)
     * @return dest
     */
    public float[] store(float[] dest, int offset, int stride) { return storeCM(dest, offset, stride); }

    /**
     * Store the elements into the given buffer in column-major order, starting at the given
     * absolute index (the position is not used or modified), with {@code stride} elements between
     * the starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param index the absolute element index in the buffer
     * @param dest the destination buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the buffer are not checked for all of them)
     * @return dest
     */
    public DoubleBuffer store(int index, DoubleBuffer dest, int stride) { return StoreLoad.BB_OPS.storeCMAbsolute(this, index, dest, stride); }

    /**
     * Store the elements into the given buffer in column-major order, starting at its current
     * position and advancing the position accordingly, with {@code stride} elements between the
     * starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the buffer are not checked for all of them)
     * @return dest
     * @throws java.nio.BufferOverflowException if less remains in the buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public DoubleBuffer storeRelative(DoubleBuffer dest, int stride) { return storeCMRelative(dest, stride); }

    /**
     * Store the elements into the given buffer in column-major order, converting each element to
     * {@code float}, starting at the given absolute index (the position is not used or modified),
     * with {@code stride} elements between the starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param index the absolute element index in the buffer
     * @param dest the destination buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the buffer are not checked for all of them)
     * @return dest
     */
    public FloatBuffer store(int index, FloatBuffer dest, int stride) { return StoreLoad.BB_OPS.storeCMAbsolute(this, index, dest, stride); }

    /**
     * Store the elements into the given buffer in column-major order, converting each element to
     * {@code float}, starting at its current position and advancing the position accordingly, with
     * {@code stride} elements between the starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the buffer are not checked for all of them)
     * @return dest
     * @throws java.nio.BufferOverflowException if less remains in the buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public FloatBuffer storeRelative(FloatBuffer dest, int stride) { return storeCMRelative(dest, stride); }

    /**
     * Store the elements into the given byte buffer in column-major order, starting at the given
     * absolute index (the position is not used or modified), with {@code stride} elements between
     * the starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param dest the destination byte buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the byte buffer are not checked for all of them)
     * @return dest
     */
    public ByteBuffer store(int index, ByteBuffer dest, int stride) { return StoreLoad.BB_OPS.storeCMAbsolute(this, index, dest, stride); }

    /**
     * Store the elements into the given byte buffer in column-major order, starting at its current
     * position and advancing the position accordingly, with {@code stride} elements between the
     * starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination byte buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the byte buffer are not checked for all of them)
     * @return dest
     * @throws java.nio.BufferOverflowException if less remains in the byte buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public ByteBuffer storeRelative(ByteBuffer dest, int stride) { return storeCMRelative(dest, stride); }

    /**
     * Store the elements into the given memory segment in column-major order, starting at the given
     * offset, with {@code stride} elements between the starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param dest the destination memory segment
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the memory segment are not checked for all of them)
     * @return dest
     */
    public MemorySegment store(long offset, MemorySegment dest, int stride) { return StoreLoad.SEG_OPS.storeCM(this, offset, dest, stride); }

    /**
     * Store the elements into the given raw memory address in column-major order, with
     * {@code stride} elements between the starts of consecutive columns. No bounds or liveness
     * checks are performed.
     * <p>
     * Valid input: any value, NaN and the infinities included; the memory at {@code address} must
     * be writable for all the elements.
     *
     * @param address the raw memory address
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the raw memory address are not checked for all of
     *        them)
     * @return this
     */
    public Double2x3 storeUnsafe(long address, int stride) { return StoreLoad.RAW_OPS.storeCMUnsafe(this, address, stride); }

    /**
     * Load the elements from the given array in column-major order.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source array
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 load(double[] src) { return loadCM(src, 0); }

    /**
     * Load the elements from the given array in column-major order, starting at the given offset.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source array
     * @param offset the start offset in the array, in elements
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 load(double[] src, int offset) { return loadCM(src, offset); }

    /**
     * Load the elements from the given buffer in column-major order, starting at its current
     * position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source buffer
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 load(DoubleBuffer src) { return StoreLoad.BB_OPS.loadCMAbsolute(src.position(), src); }

    /**
     * Load the elements from the given buffer in column-major order, starting at the given absolute
     * index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param index the absolute element index in the buffer
     * @param src the source buffer
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 load(int index, DoubleBuffer src) { return StoreLoad.BB_OPS.loadCMAbsolute(index, src); }

    /**
     * Load the elements from the given buffer in column-major order, starting at its current
     * position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source buffer
     * @return a new {@code Double2x3} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the buffer than the position
     *        advances over; nothing is loaded and the position is unchanged
     */
    public static Double2x3 loadRelative(DoubleBuffer src) { return loadCMRelative(src); }

    /**
     * Load the elements from the given array in column-major order, converting each element from
     * {@code float}.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source array
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 load(float[] src) { return loadCM(src, 0); }

    /**
     * Load the elements from the given array in column-major order, converting each element from
     * {@code float}, starting at the given offset.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source array
     * @param offset the start offset in the array, in elements
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 load(float[] src, int offset) { return loadCM(src, offset); }

    /**
     * Load the elements from the given buffer in column-major order, converting each element from
     * {@code float}, starting at its current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source buffer
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 load(FloatBuffer src) { return StoreLoad.BB_OPS.loadCMAbsolute(src.position(), src); }

    /**
     * Load the elements from the given buffer in column-major order, converting each element from
     * {@code float}, starting at the given absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param index the absolute element index in the buffer
     * @param src the source buffer
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 load(int index, FloatBuffer src) { return StoreLoad.BB_OPS.loadCMAbsolute(index, src); }

    /**
     * Load the elements from the given buffer in column-major order, converting each element from
     * {@code float}, starting at its current position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source buffer
     * @return a new {@code Double2x3} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the buffer than the position
     *        advances over; nothing is loaded and the position is unchanged
     */
    public static Double2x3 loadRelative(FloatBuffer src) { return loadCMRelative(src); }

    /**
     * Load the elements from the given byte buffer in column-major order, starting at its current
     * position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source byte buffer
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 load(ByteBuffer src) { return StoreLoad.BB_OPS.loadCMAbsolute(src.position(), src); }

    /**
     * Load the elements from the given byte buffer in column-major order, starting at the given
     * absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param src the source byte buffer
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 load(int index, ByteBuffer src) { return StoreLoad.BB_OPS.loadCMAbsolute(index, src); }

    /**
     * Load the elements from the given byte buffer in column-major order, starting at its current
     * position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source byte buffer
     * @return a new {@code Double2x3} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the byte buffer than the
     *        position advances over; nothing is loaded and the position is unchanged
     */
    public static Double2x3 loadRelative(ByteBuffer src) { return loadCMRelative(src); }

    /**
     * Load the elements from the given memory segment in column-major order.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source memory segment
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 load(MemorySegment src) { return StoreLoad.SEG_OPS.loadCM(0L, src); }

    /**
     * Load the elements from the given memory segment in column-major order, starting at the given
     * offset.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param src the source memory segment
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 load(long offset, MemorySegment src) { return StoreLoad.SEG_OPS.loadCM(offset, src); }

    /**
     * Load the elements from the given raw memory address in column-major order. No bounds or
     * liveness checks are performed.
     * <p>
     * Valid input: any value, NaN and the infinities included; the memory at {@code address} must
     * be readable for all the elements.
     *
     * @param address the raw memory address
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadUnsafe(long address) { return StoreLoad.RAW_OPS.loadCMUnsafe(address); }

    /**
     * Load the elements from the given array in column-major order, starting at the given offset,
     * with {@code stride} elements between the starts of consecutive columns.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source array
     * @param offset the start offset in the array, in elements
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the array are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 load(double[] src, int offset, int stride) { return loadCM(src, offset, stride); }

    /**
     * Load the elements from the given array in column-major order, converting each element from
     * {@code float}, starting at the given offset, with {@code stride} elements between the starts
     * of consecutive columns.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source array
     * @param offset the start offset in the array, in elements
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the array are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 load(float[] src, int offset, int stride) { return loadCM(src, offset, stride); }

    /**
     * Load the elements from the given buffer in column-major order, starting at the given absolute
     * index (the position is not used or modified), with {@code stride} elements between the starts
     * of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param index the absolute element index in the buffer
     * @param src the source buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the buffer are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 load(int index, DoubleBuffer src, int stride) { return StoreLoad.BB_OPS.loadCMAbsolute(index, src, stride); }

    /**
     * Load the elements from the given buffer in column-major order, starting at its current
     * position and advancing the position accordingly, with {@code stride} elements between the
     * starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the buffer are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the buffer than the position
     *        advances over; nothing is loaded and the position is unchanged
     */
    public static Double2x3 loadRelative(DoubleBuffer src, int stride) { return loadCMRelative(src, stride); }

    /**
     * Load the elements from the given buffer in column-major order, converting each element from
     * {@code float}, starting at the given absolute index (the position is not used or modified),
     * with {@code stride} elements between the starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param index the absolute element index in the buffer
     * @param src the source buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the buffer are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 load(int index, FloatBuffer src, int stride) { return StoreLoad.BB_OPS.loadCMAbsolute(index, src, stride); }

    /**
     * Load the elements from the given buffer in column-major order, converting each element from
     * {@code float}, starting at its current position and advancing the position accordingly, with
     * {@code stride} elements between the starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the buffer are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the buffer than the position
     *        advances over; nothing is loaded and the position is unchanged
     */
    public static Double2x3 loadRelative(FloatBuffer src, int stride) { return loadCMRelative(src, stride); }

    /**
     * Load the elements from the given byte buffer in column-major order, starting at the given
     * absolute index (the position is not used or modified), with {@code stride} elements between
     * the starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param src the source byte buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the byte buffer are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 load(int index, ByteBuffer src, int stride) { return StoreLoad.BB_OPS.loadCMAbsolute(index, src, stride); }

    /**
     * Load the elements from the given byte buffer in column-major order, starting at its current
     * position and advancing the position accordingly, with {@code stride} elements between the
     * starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param src the source byte buffer
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the byte buffer are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     * @throws java.nio.BufferUnderflowException if less remains in the byte buffer than the
     *        position advances over; nothing is loaded and the position is unchanged
     */
    public static Double2x3 loadRelative(ByteBuffer src, int stride) { return loadCMRelative(src, stride); }

    /**
     * Load the elements from the given memory segment in column-major order, starting at the given
     * offset, with {@code stride} elements between the starts of consecutive columns.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements read must lie within
     * {@code src}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param src the source memory segment
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the memory segment are not checked for all of them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 load(long offset, MemorySegment src, int stride) { return StoreLoad.SEG_OPS.loadCM(offset, src, stride); }

    /**
     * Load the elements from the given raw memory address in column-major order, with
     * {@code stride} elements between the starts of consecutive columns. No bounds or liveness
     * checks are performed.
     * <p>
     * Valid input: any value, NaN and the infinities included; the memory at {@code address} must
     * be readable for all the elements.
     *
     * @param address the raw memory address
     * @param stride the number of elements between the starts of consecutive columns; must be at
     *        least the number of elements of one column (with a smaller or negative stride the
     *        columns overlap and the bounds of the raw memory address are not checked for all of
     *        them)
     * @return a new {@code Double2x3} holding the loaded elements
     */
    public static Double2x3 loadUnsafe(long address, int stride) { return StoreLoad.RAW_OPS.loadCMUnsafe(address, stride); }

    /**
     * Store the elements into the given array in column-major order, identity-extended to a 3x3
     * matrix.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @return dest
     */
    public double[] store3x3(double[] dest) { return storeCM3x3(dest, 0); }

    /**
     * Store the elements into the given array in column-major order, identity-extended to a 3x3
     * matrix, starting at the given offset.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @param offset the start offset in the array, in elements
     * @return dest
     */
    public double[] store3x3(double[] dest, int offset) { return storeCM3x3(dest, offset); }

    /**
     * Store the elements into the given buffer in column-major order, identity-extended to a 3x3
     * matrix, starting at its current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination buffer
     * @return dest
     */
    public DoubleBuffer store3x3(DoubleBuffer dest) { return StoreLoad.BB_OPS.storeCM3x3Absolute(this, dest.position(), dest); }

    /**
     * Store the elements into the given buffer in column-major order, identity-extended to a 3x3
     * matrix, starting at the given absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param index the absolute element index in the buffer
     * @param dest the destination buffer
     * @return dest
     */
    public DoubleBuffer store3x3(int index, DoubleBuffer dest) { return StoreLoad.BB_OPS.storeCM3x3Absolute(this, index, dest); }

    /**
     * Store the elements into the given buffer in column-major order, identity-extended to a 3x3
     * matrix, starting at its current position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination buffer
     * @return dest
     * @throws java.nio.BufferOverflowException if less remains in the buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public DoubleBuffer store3x3Relative(DoubleBuffer dest) { return storeCM3x3Relative(dest); }

    /**
     * Store the elements into the given array in column-major order, identity-extended to a 3x3
     * matrix, converting each element to {@code float}.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @return dest
     */
    public float[] store3x3(float[] dest) { return storeCM3x3(dest, 0); }

    /**
     * Store the elements into the given array in column-major order, identity-extended to a 3x3
     * matrix, converting each element to {@code float}, starting at the given offset.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @param offset the start offset in the array, in elements
     * @return dest
     */
    public float[] store3x3(float[] dest, int offset) { return storeCM3x3(dest, offset); }

    /**
     * Store the elements into the given buffer in column-major order, identity-extended to a 3x3
     * matrix, converting each element to {@code float}, starting at its current position (the
     * position is not modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination buffer
     * @return dest
     */
    public FloatBuffer store3x3(FloatBuffer dest) { return StoreLoad.BB_OPS.storeCM3x3Absolute(this, dest.position(), dest); }

    /**
     * Store the elements into the given buffer in column-major order, identity-extended to a 3x3
     * matrix, converting each element to {@code float}, starting at the given absolute index (the
     * position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param index the absolute element index in the buffer
     * @param dest the destination buffer
     * @return dest
     */
    public FloatBuffer store3x3(int index, FloatBuffer dest) { return StoreLoad.BB_OPS.storeCM3x3Absolute(this, index, dest); }

    /**
     * Store the elements into the given buffer in column-major order, identity-extended to a 3x3
     * matrix, converting each element to {@code float}, starting at its current position and
     * advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination buffer
     * @return dest
     * @throws java.nio.BufferOverflowException if less remains in the buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public FloatBuffer store3x3Relative(FloatBuffer dest) { return storeCM3x3Relative(dest); }

    /**
     * Store the elements into the given byte buffer in column-major order, identity-extended to a
     * 3x3 matrix, starting at its current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination byte buffer
     * @return dest
     */
    public ByteBuffer store3x3(ByteBuffer dest) { return StoreLoad.BB_OPS.storeCM3x3Absolute(this, dest.position(), dest); }

    /**
     * Store the elements into the given byte buffer in column-major order, identity-extended to a
     * 3x3 matrix, starting at the given absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param dest the destination byte buffer
     * @return dest
     */
    public ByteBuffer store3x3(int index, ByteBuffer dest) { return StoreLoad.BB_OPS.storeCM3x3Absolute(this, index, dest); }

    /**
     * Store the elements into the given byte buffer in column-major order, identity-extended to a
     * 3x3 matrix, starting at its current position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination byte buffer
     * @return dest
     * @throws java.nio.BufferOverflowException if less remains in the byte buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public ByteBuffer store3x3Relative(ByteBuffer dest) { return storeCM3x3Relative(dest); }

    /**
     * Store the elements into the given memory segment in column-major order, identity-extended to
     * a 3x3 matrix.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment store3x3(MemorySegment dest) { return StoreLoad.SEG_OPS.storeCM3x3(this, 0L, dest); }

    /**
     * Store the elements into the given memory segment in column-major order, identity-extended to
     * a 3x3 matrix, starting at the given offset.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment store3x3(long offset, MemorySegment dest) { return StoreLoad.SEG_OPS.storeCM3x3(this, offset, dest); }

    /**
     * Store the elements into the given raw memory address in column-major order, identity-extended
     * to a 3x3 matrix. No bounds or liveness checks are performed.
     * <p>
     * Valid input: any value, NaN and the infinities included; the memory at {@code address} must
     * be writable for all the elements.
     *
     * @param address the raw memory address
     * @return this
     */
    public Double2x3 store3x3Unsafe(long address) { return StoreLoad.RAW_OPS.storeCM3x3Unsafe(this, address); }

    /**
     * Store the elements into the given array in column-major order, extended to a 4x4 matrix with
     * the translation column moved to its last column and identity filling the gap.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @return dest
     */
    public double[] store4x4(double[] dest) { return storeCM4x4(dest, 0); }

    /**
     * Store the elements into the given array in column-major order, extended to a 4x4 matrix with
     * the translation column moved to its last column and identity filling the gap, starting at the
     * given offset.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @param offset the start offset in the array, in elements
     * @return dest
     */
    public double[] store4x4(double[] dest, int offset) { return storeCM4x4(dest, offset); }

    /**
     * Store the elements into the given buffer in column-major order, extended to a 4x4 matrix with
     * the translation column moved to its last column and identity filling the gap, starting at its
     * current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination buffer
     * @return dest
     */
    public DoubleBuffer store4x4(DoubleBuffer dest) { return StoreLoad.BB_OPS.storeCM4x4Absolute(this, dest.position(), dest); }

    /**
     * Store the elements into the given buffer in column-major order, extended to a 4x4 matrix with
     * the translation column moved to its last column and identity filling the gap, starting at the
     * given absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param index the absolute element index in the buffer
     * @param dest the destination buffer
     * @return dest
     */
    public DoubleBuffer store4x4(int index, DoubleBuffer dest) { return StoreLoad.BB_OPS.storeCM4x4Absolute(this, index, dest); }

    /**
     * Store the elements into the given buffer in column-major order, extended to a 4x4 matrix with
     * the translation column moved to its last column and identity filling the gap, starting at its
     * current position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination buffer
     * @return dest
     * @throws java.nio.BufferOverflowException if less remains in the buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public DoubleBuffer store4x4Relative(DoubleBuffer dest) { return storeCM4x4Relative(dest); }

    /**
     * Store the elements into the given array in column-major order, extended to a 4x4 matrix with
     * the translation column moved to its last column and identity filling the gap, converting each
     * element to {@code float}.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @return dest
     */
    public float[] store4x4(float[] dest) { return storeCM4x4(dest, 0); }

    /**
     * Store the elements into the given array in column-major order, extended to a 4x4 matrix with
     * the translation column moved to its last column and identity filling the gap, converting each
     * element to {@code float}, starting at the given offset.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination array
     * @param offset the start offset in the array, in elements
     * @return dest
     */
    public float[] store4x4(float[] dest, int offset) { return storeCM4x4(dest, offset); }

    /**
     * Store the elements into the given buffer in column-major order, extended to a 4x4 matrix with
     * the translation column moved to its last column and identity filling the gap, converting each
     * element to {@code float}, starting at its current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination buffer
     * @return dest
     */
    public FloatBuffer store4x4(FloatBuffer dest) { return StoreLoad.BB_OPS.storeCM4x4Absolute(this, dest.position(), dest); }

    /**
     * Store the elements into the given buffer in column-major order, extended to a 4x4 matrix with
     * the translation column moved to its last column and identity filling the gap, converting each
     * element to {@code float}, starting at the given absolute index (the position is not used or
     * modified).
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param index the absolute element index in the buffer
     * @param dest the destination buffer
     * @return dest
     */
    public FloatBuffer store4x4(int index, FloatBuffer dest) { return StoreLoad.BB_OPS.storeCM4x4Absolute(this, index, dest); }

    /**
     * Store the elements into the given buffer in column-major order, extended to a 4x4 matrix with
     * the translation column moved to its last column and identity filling the gap, converting each
     * element to {@code float}, starting at its current position and advancing the position
     * accordingly.
     * <p>
     * With the UNSAFE backend, a direct buffer in native byte order takes the fast path; any other
     * byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination buffer
     * @return dest
     * @throws java.nio.BufferOverflowException if less remains in the buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public FloatBuffer store4x4Relative(FloatBuffer dest) { return storeCM4x4Relative(dest); }

    /**
     * Store the elements into the given byte buffer in column-major order, extended to a 4x4 matrix
     * with the translation column moved to its last column and identity filling the gap, starting
     * at its current position (the position is not modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination byte buffer
     * @return dest
     */
    public ByteBuffer store4x4(ByteBuffer dest) { return StoreLoad.BB_OPS.storeCM4x4Absolute(this, dest.position(), dest); }

    /**
     * Store the elements into the given byte buffer in column-major order, extended to a 4x4 matrix
     * with the translation column moved to its last column and identity filling the gap, starting
     * at the given absolute index (the position is not used or modified).
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param index the absolute byte index in the byte buffer
     * @param dest the destination byte buffer
     * @return dest
     */
    public ByteBuffer store4x4(int index, ByteBuffer dest) { return StoreLoad.BB_OPS.storeCM4x4Absolute(this, index, dest); }

    /**
     * Store the elements into the given byte buffer in column-major order, extended to a 4x4 matrix
     * with the translation column moved to its last column and identity filling the gap, starting
     * at its current position and advancing the position accordingly.
     * <p>
     * With the UNSAFE backend, a direct or heap buffer in native byte order takes the fast path;
     * any other byte order is honoured through the slower API path.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination byte buffer
     * @return dest
     * @throws java.nio.BufferOverflowException if less remains in the byte buffer than the position
     *        advances over; nothing is written and the position is unchanged
     */
    public ByteBuffer store4x4Relative(ByteBuffer dest) { return storeCM4x4Relative(dest); }

    /**
     * Store the elements into the given memory segment in column-major order, extended to a 4x4
     * matrix with the translation column moved to its last column and identity filling the gap.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment store4x4(MemorySegment dest) { return StoreLoad.SEG_OPS.storeCM4x4(this, 0L, dest); }

    /**
     * Store the elements into the given memory segment in column-major order, extended to a 4x4
     * matrix with the translation column moved to its last column and identity filling the gap,
     * starting at the given offset.
     * <p>
     * With the UNSAFE backend, offsets into direct buffers, native-order heap {@code ByteBuffer}s,
     * native segments and {@code byte[]}-backed heap segments are not bounds-checked and segment
     * liveness / thread confinement is not verified; the API backend performs the standard checks.
     * <p>
     * Valid input: any value, NaN and the infinities included; the elements written must lie within
     * {@code dest}.
     *
     * @param offset the start offset into the memory segment, in bytes
     * @param dest the destination memory segment
     * @return dest
     */
    public MemorySegment store4x4(long offset, MemorySegment dest) { return StoreLoad.SEG_OPS.storeCM4x4(this, offset, dest); }

    /**
     * Store the elements into the given raw memory address in column-major order, extended to a 4x4
     * matrix with the translation column moved to its last column and identity filling the gap. No
     * bounds or liveness checks are performed.
     * <p>
     * Valid input: any value, NaN and the infinities included; the memory at {@code address} must
     * be writable for all the elements.
     *
     * @param address the raw memory address
     * @return this
     */
    public Double2x3 store4x4Unsafe(long address) { return StoreLoad.RAW_OPS.storeCM4x4Unsafe(this, address); }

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

    private abstract static class Double2x3SegOps {
        public abstract MemorySegment storeCM(Double2x3 self, long offset, MemorySegment dest);
        public abstract Double2x3 loadCM(long offset, MemorySegment src);
        public abstract MemorySegment storeCMFloat(Double2x3 self, long offset, MemorySegment dest);
        public abstract Double2x3 loadCMFloat(long offset, MemorySegment src);
        public abstract MemorySegment storeRM(Double2x3 self, long offset, MemorySegment dest);
        public abstract Double2x3 loadRM(long offset, MemorySegment src);
        public abstract MemorySegment storeRMFloat(Double2x3 self, long offset, MemorySegment dest);
        public abstract Double2x3 loadRMFloat(long offset, MemorySegment src);
        public abstract MemorySegment storeCM(Double2x3 self, long offset, MemorySegment dest, int stride);
        public abstract Double2x3 loadCM(long offset, MemorySegment src, int stride);
        public abstract MemorySegment storeCMFloat(Double2x3 self, long offset, MemorySegment dest, int stride);
        public abstract Double2x3 loadCMFloat(long offset, MemorySegment src, int stride);
        public abstract MemorySegment storeRM(Double2x3 self, long offset, MemorySegment dest, int stride);
        public abstract Double2x3 loadRM(long offset, MemorySegment src, int stride);
        public abstract MemorySegment storeRMFloat(Double2x3 self, long offset, MemorySegment dest, int stride);
        public abstract Double2x3 loadRMFloat(long offset, MemorySegment src, int stride);
        public abstract MemorySegment storeCM3x3(Double2x3 self, long offset, MemorySegment dest);
        public abstract MemorySegment storeCM3x3Float(Double2x3 self, long offset, MemorySegment dest);
        public abstract MemorySegment storeRM3x3(Double2x3 self, long offset, MemorySegment dest);
        public abstract MemorySegment storeRM3x3Float(Double2x3 self, long offset, MemorySegment dest);
        public abstract MemorySegment storeCM4x4(Double2x3 self, long offset, MemorySegment dest);
        public abstract MemorySegment storeCM4x4Float(Double2x3 self, long offset, MemorySegment dest);
        public abstract MemorySegment storeRM4x4(Double2x3 self, long offset, MemorySegment dest);
        public abstract MemorySegment storeRM4x4Float(Double2x3 self, long offset, MemorySegment dest);
    }

    private static final class Double2x3SegOpsMS extends Double2x3SegOps {
        public MemorySegment storeCM(Double2x3 self, long offset, MemorySegment dest) {
            java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = ValueLayout.JAVA_DOUBLE_UNALIGNED;
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset, self.m00);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 8L, self.m10);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 16L, self.m01);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 24L, self.m11);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 32L, self.m02);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 40L, self.m12);
            return dest;
        }

        public Double2x3 loadCM(long offset, MemorySegment src) {
            java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = ValueLayout.JAVA_DOUBLE_UNALIGNED;
            double _c0 = src.get(_JAVA_DOUBLE_UNALIGNED, offset);
            double _c3 = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 8L);
            double _c1 = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 16L);
            double _c4 = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 24L);
            double _c2 = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 32L);
            double _c5 = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 40L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public MemorySegment storeCMFloat(Double2x3 self, long offset, MemorySegment dest) {
            java.lang.foreign.ValueLayout.OfFloat _JAVA_FLOAT_UNALIGNED = ValueLayout.JAVA_FLOAT_UNALIGNED;
            dest.set(_JAVA_FLOAT_UNALIGNED, offset, (float) self.m00);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 4L, (float) self.m10);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 8L, (float) self.m01);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 12L, (float) self.m11);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 16L, (float) self.m02);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 20L, (float) self.m12);
            return dest;
        }

        public Double2x3 loadCMFloat(long offset, MemorySegment src) {
            java.lang.foreign.ValueLayout.OfFloat _JAVA_FLOAT_UNALIGNED = ValueLayout.JAVA_FLOAT_UNALIGNED;
            double _c0 = src.get(_JAVA_FLOAT_UNALIGNED, offset);
            double _c3 = src.get(_JAVA_FLOAT_UNALIGNED, offset + 4L);
            double _c1 = src.get(_JAVA_FLOAT_UNALIGNED, offset + 8L);
            double _c4 = src.get(_JAVA_FLOAT_UNALIGNED, offset + 12L);
            double _c2 = src.get(_JAVA_FLOAT_UNALIGNED, offset + 16L);
            double _c5 = src.get(_JAVA_FLOAT_UNALIGNED, offset + 20L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public MemorySegment storeRM(Double2x3 self, long offset, MemorySegment dest) {
            java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = ValueLayout.JAVA_DOUBLE_UNALIGNED;
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset, self.m00);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 8L, self.m01);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 16L, self.m02);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 24L, self.m10);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 32L, self.m11);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 40L, self.m12);
            return dest;
        }

        public Double2x3 loadRM(long offset, MemorySegment src) {
            java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = ValueLayout.JAVA_DOUBLE_UNALIGNED;
            double _c0 = src.get(_JAVA_DOUBLE_UNALIGNED, offset);
            double _c1 = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 8L);
            double _c2 = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 16L);
            double _c3 = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 24L);
            double _c4 = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 32L);
            double _c5 = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 40L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public MemorySegment storeRMFloat(Double2x3 self, long offset, MemorySegment dest) {
            java.lang.foreign.ValueLayout.OfFloat _JAVA_FLOAT_UNALIGNED = ValueLayout.JAVA_FLOAT_UNALIGNED;
            dest.set(_JAVA_FLOAT_UNALIGNED, offset, (float) self.m00);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 4L, (float) self.m01);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 8L, (float) self.m02);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 12L, (float) self.m10);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 16L, (float) self.m11);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 20L, (float) self.m12);
            return dest;
        }

        public Double2x3 loadRMFloat(long offset, MemorySegment src) {
            java.lang.foreign.ValueLayout.OfFloat _JAVA_FLOAT_UNALIGNED = ValueLayout.JAVA_FLOAT_UNALIGNED;
            double _c0 = src.get(_JAVA_FLOAT_UNALIGNED, offset);
            double _c1 = src.get(_JAVA_FLOAT_UNALIGNED, offset + 4L);
            double _c2 = src.get(_JAVA_FLOAT_UNALIGNED, offset + 8L);
            double _c3 = src.get(_JAVA_FLOAT_UNALIGNED, offset + 12L);
            double _c4 = src.get(_JAVA_FLOAT_UNALIGNED, offset + 16L);
            double _c5 = src.get(_JAVA_FLOAT_UNALIGNED, offset + 20L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public MemorySegment storeCM(Double2x3 self, long offset, MemorySegment dest, int stride) {
            long _ps = stride * 8L;
            long _p1 = offset + _ps;
            long _p2 = _p1 + _ps;
            java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = ValueLayout.JAVA_DOUBLE_UNALIGNED;
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset, self.m00);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 8, self.m10);
            dest.set(_JAVA_DOUBLE_UNALIGNED, _p1, self.m01);
            dest.set(_JAVA_DOUBLE_UNALIGNED, _p1 + 8, self.m11);
            dest.set(_JAVA_DOUBLE_UNALIGNED, _p2, self.m02);
            dest.set(_JAVA_DOUBLE_UNALIGNED, _p2 + 8, self.m12);
            return dest;
        }

        public Double2x3 loadCM(long offset, MemorySegment src, int stride) {
            long _ps = stride * 8L;
            long _p1 = offset + _ps;
            long _p2 = _p1 + _ps;
            java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = ValueLayout.JAVA_DOUBLE_UNALIGNED;
            double _c0 = src.get(_JAVA_DOUBLE_UNALIGNED, offset);
            double _c3 = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 8);
            double _c1 = src.get(_JAVA_DOUBLE_UNALIGNED, _p1);
            double _c4 = src.get(_JAVA_DOUBLE_UNALIGNED, _p1 + 8);
            double _c2 = src.get(_JAVA_DOUBLE_UNALIGNED, _p2);
            double _c5 = src.get(_JAVA_DOUBLE_UNALIGNED, _p2 + 8);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public MemorySegment storeCMFloat(Double2x3 self, long offset, MemorySegment dest, int stride) {
            long _ps = stride * 4L;
            long _p1 = offset + _ps;
            long _p2 = _p1 + _ps;
            java.lang.foreign.ValueLayout.OfFloat _JAVA_FLOAT_UNALIGNED = ValueLayout.JAVA_FLOAT_UNALIGNED;
            dest.set(_JAVA_FLOAT_UNALIGNED, offset, (float) self.m00);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 4, (float) self.m10);
            dest.set(_JAVA_FLOAT_UNALIGNED, _p1, (float) self.m01);
            dest.set(_JAVA_FLOAT_UNALIGNED, _p1 + 4, (float) self.m11);
            dest.set(_JAVA_FLOAT_UNALIGNED, _p2, (float) self.m02);
            dest.set(_JAVA_FLOAT_UNALIGNED, _p2 + 4, (float) self.m12);
            return dest;
        }

        public Double2x3 loadCMFloat(long offset, MemorySegment src, int stride) {
            long _ps = stride * 4L;
            long _p1 = offset + _ps;
            long _p2 = _p1 + _ps;
            java.lang.foreign.ValueLayout.OfFloat _JAVA_FLOAT_UNALIGNED = ValueLayout.JAVA_FLOAT_UNALIGNED;
            double _c0 = src.get(_JAVA_FLOAT_UNALIGNED, offset);
            double _c3 = src.get(_JAVA_FLOAT_UNALIGNED, offset + 4);
            double _c1 = src.get(_JAVA_FLOAT_UNALIGNED, _p1);
            double _c4 = src.get(_JAVA_FLOAT_UNALIGNED, _p1 + 4);
            double _c2 = src.get(_JAVA_FLOAT_UNALIGNED, _p2);
            double _c5 = src.get(_JAVA_FLOAT_UNALIGNED, _p2 + 4);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public MemorySegment storeRM(Double2x3 self, long offset, MemorySegment dest, int stride) {
            long _ps = stride * 8L;
            long _p1 = offset + _ps;
            java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = ValueLayout.JAVA_DOUBLE_UNALIGNED;
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset, self.m00);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 8, self.m01);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 16, self.m02);
            dest.set(_JAVA_DOUBLE_UNALIGNED, _p1, self.m10);
            dest.set(_JAVA_DOUBLE_UNALIGNED, _p1 + 8, self.m11);
            dest.set(_JAVA_DOUBLE_UNALIGNED, _p1 + 16, self.m12);
            return dest;
        }

        public Double2x3 loadRM(long offset, MemorySegment src, int stride) {
            long _ps = stride * 8L;
            long _p1 = offset + _ps;
            java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = ValueLayout.JAVA_DOUBLE_UNALIGNED;
            double _c0 = src.get(_JAVA_DOUBLE_UNALIGNED, offset);
            double _c1 = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 8);
            double _c2 = src.get(_JAVA_DOUBLE_UNALIGNED, offset + 16);
            double _c3 = src.get(_JAVA_DOUBLE_UNALIGNED, _p1);
            double _c4 = src.get(_JAVA_DOUBLE_UNALIGNED, _p1 + 8);
            double _c5 = src.get(_JAVA_DOUBLE_UNALIGNED, _p1 + 16);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public MemorySegment storeRMFloat(Double2x3 self, long offset, MemorySegment dest, int stride) {
            long _ps = stride * 4L;
            long _p1 = offset + _ps;
            java.lang.foreign.ValueLayout.OfFloat _JAVA_FLOAT_UNALIGNED = ValueLayout.JAVA_FLOAT_UNALIGNED;
            dest.set(_JAVA_FLOAT_UNALIGNED, offset, (float) self.m00);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 4, (float) self.m01);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 8, (float) self.m02);
            dest.set(_JAVA_FLOAT_UNALIGNED, _p1, (float) self.m10);
            dest.set(_JAVA_FLOAT_UNALIGNED, _p1 + 4, (float) self.m11);
            dest.set(_JAVA_FLOAT_UNALIGNED, _p1 + 8, (float) self.m12);
            return dest;
        }

        public Double2x3 loadRMFloat(long offset, MemorySegment src, int stride) {
            long _ps = stride * 4L;
            long _p1 = offset + _ps;
            java.lang.foreign.ValueLayout.OfFloat _JAVA_FLOAT_UNALIGNED = ValueLayout.JAVA_FLOAT_UNALIGNED;
            double _c0 = src.get(_JAVA_FLOAT_UNALIGNED, offset);
            double _c1 = src.get(_JAVA_FLOAT_UNALIGNED, offset + 4);
            double _c2 = src.get(_JAVA_FLOAT_UNALIGNED, offset + 8);
            double _c3 = src.get(_JAVA_FLOAT_UNALIGNED, _p1);
            double _c4 = src.get(_JAVA_FLOAT_UNALIGNED, _p1 + 4);
            double _c5 = src.get(_JAVA_FLOAT_UNALIGNED, _p1 + 8);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public MemorySegment storeCM3x3(Double2x3 self, long offset, MemorySegment dest) {
            java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = ValueLayout.JAVA_DOUBLE_UNALIGNED;
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset, self.m00);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 8L, self.m10);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 16L, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 24L, self.m01);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 32L, self.m11);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 40L, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 48L, self.m02);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 56L, self.m12);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 64L, 1.0);
            return dest;
        }

        public MemorySegment storeCM3x3Float(Double2x3 self, long offset, MemorySegment dest) {
            java.lang.foreign.ValueLayout.OfFloat _JAVA_FLOAT_UNALIGNED = ValueLayout.JAVA_FLOAT_UNALIGNED;
            dest.set(_JAVA_FLOAT_UNALIGNED, offset, (float) self.m00);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 4L, (float) self.m10);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 8L, 0.0f);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 12L, (float) self.m01);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 16L, (float) self.m11);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 20L, 0.0f);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 24L, (float) self.m02);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 28L, (float) self.m12);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 32L, 1.0f);
            return dest;
        }

        public MemorySegment storeRM3x3(Double2x3 self, long offset, MemorySegment dest) {
            java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = ValueLayout.JAVA_DOUBLE_UNALIGNED;
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset, self.m00);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 8L, self.m01);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 16L, self.m02);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 24L, self.m10);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 32L, self.m11);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 40L, self.m12);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 48L, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 56L, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 64L, 1.0);
            return dest;
        }

        public MemorySegment storeRM3x3Float(Double2x3 self, long offset, MemorySegment dest) {
            java.lang.foreign.ValueLayout.OfFloat _JAVA_FLOAT_UNALIGNED = ValueLayout.JAVA_FLOAT_UNALIGNED;
            dest.set(_JAVA_FLOAT_UNALIGNED, offset, (float) self.m00);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 4L, (float) self.m01);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 8L, (float) self.m02);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 12L, (float) self.m10);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 16L, (float) self.m11);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 20L, (float) self.m12);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 24L, 0.0f);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 28L, 0.0f);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 32L, 1.0f);
            return dest;
        }

        public MemorySegment storeCM4x4(Double2x3 self, long offset, MemorySegment dest) {
            java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = ValueLayout.JAVA_DOUBLE_UNALIGNED;
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset, self.m00);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 8L, self.m10);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 16L, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 24L, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 32L, self.m01);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 40L, self.m11);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 48L, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 56L, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 64L, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 72L, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 80L, 1.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 88L, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 96L, self.m02);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 104L, self.m12);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 112L, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 120L, 1.0);
            return dest;
        }

        public MemorySegment storeCM4x4Float(Double2x3 self, long offset, MemorySegment dest) {
            java.lang.foreign.ValueLayout.OfFloat _JAVA_FLOAT_UNALIGNED = ValueLayout.JAVA_FLOAT_UNALIGNED;
            dest.set(_JAVA_FLOAT_UNALIGNED, offset, (float) self.m00);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 4L, (float) self.m10);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 8L, 0.0f);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 12L, 0.0f);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 16L, (float) self.m01);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 20L, (float) self.m11);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 24L, 0.0f);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 28L, 0.0f);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 32L, 0.0f);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 36L, 0.0f);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 40L, 1.0f);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 44L, 0.0f);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 48L, (float) self.m02);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 52L, (float) self.m12);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 56L, 0.0f);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 60L, 1.0f);
            return dest;
        }

        public MemorySegment storeRM4x4(Double2x3 self, long offset, MemorySegment dest) {
            java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = ValueLayout.JAVA_DOUBLE_UNALIGNED;
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset, self.m00);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 8L, self.m01);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 16L, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 24L, self.m02);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 32L, self.m10);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 40L, self.m11);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 48L, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 56L, self.m12);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 64L, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 72L, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 80L, 1.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 88L, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 96L, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 104L, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 112L, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, offset + 120L, 1.0);
            return dest;
        }

        public MemorySegment storeRM4x4Float(Double2x3 self, long offset, MemorySegment dest) {
            java.lang.foreign.ValueLayout.OfFloat _JAVA_FLOAT_UNALIGNED = ValueLayout.JAVA_FLOAT_UNALIGNED;
            dest.set(_JAVA_FLOAT_UNALIGNED, offset, (float) self.m00);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 4L, (float) self.m01);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 8L, 0.0f);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 12L, (float) self.m02);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 16L, (float) self.m10);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 20L, (float) self.m11);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 24L, 0.0f);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 28L, (float) self.m12);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 32L, 0.0f);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 36L, 0.0f);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 40L, 1.0f);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 44L, 0.0f);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 48L, 0.0f);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 52L, 0.0f);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 56L, 0.0f);
            dest.set(_JAVA_FLOAT_UNALIGNED, offset + 60L, 1.0f);
            return dest;
        }
    }

    private static final class Double2x3SegOpsUnsafe extends Double2x3SegOps {
        private static final Double2x3SegOpsMS MS = new Double2x3SegOpsMS();

        public MemorySegment storeCM(Double2x3 self, long offset, MemorySegment dest) {
            if (dest.isReadOnly()) return MS.storeCM(self, offset, dest);
            if (!dest.isNative()) return storeCMOnHeap(self, offset, dest);
            long address = dest.address() + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8L, self.m10);
            _U.putDouble(address + 16L, self.m01);
            _U.putDouble(address + 24L, self.m11);
            _U.putDouble(address + 32L, self.m02);
            _U.putDouble(address + 40L, self.m12);
            return dest;
        }

        private static MemorySegment storeCMOnHeap(Double2x3 self, long offset, MemorySegment dest) {
            byte[] bytes = HeapSegments.bytes(dest);
            if (bytes == null) return MS.storeCM(self, offset, dest);
            long address = HeapSegments.offset(dest) + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(bytes, address, self.m00);
            _U.putDouble(bytes, address + 8L, self.m10);
            _U.putDouble(bytes, address + 16L, self.m01);
            _U.putDouble(bytes, address + 24L, self.m11);
            _U.putDouble(bytes, address + 32L, self.m02);
            _U.putDouble(bytes, address + 40L, self.m12);
            return dest;
        }

        public Double2x3 loadCM(long offset, MemorySegment src) {
            if (!src.isNative()) return loadCMOnHeap(offset, src);
            long address = src.address() + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getDouble(address);
            double _c3 = _U.getDouble(address + 8L);
            double _c1 = _U.getDouble(address + 16L);
            double _c4 = _U.getDouble(address + 24L);
            double _c2 = _U.getDouble(address + 32L);
            double _c5 = _U.getDouble(address + 40L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        private static Double2x3 loadCMOnHeap(long offset, MemorySegment src) {
            byte[] bytes = HeapSegments.bytes(src);
            if (bytes == null) return MS.loadCM(offset, src);
            long address = HeapSegments.offset(src) + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getDouble(bytes, address);
            double _c3 = _U.getDouble(bytes, address + 8L);
            double _c1 = _U.getDouble(bytes, address + 16L);
            double _c4 = _U.getDouble(bytes, address + 24L);
            double _c2 = _U.getDouble(bytes, address + 32L);
            double _c5 = _U.getDouble(bytes, address + 40L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public MemorySegment storeCMFloat(Double2x3 self, long offset, MemorySegment dest) {
            if (dest.isReadOnly()) return MS.storeCMFloat(self, offset, dest);
            if (!dest.isNative()) return storeCMFloatOnHeap(self, offset, dest);
            long address = dest.address() + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4L, (float) self.m10);
            _U.putFloat(address + 8L, (float) self.m01);
            _U.putFloat(address + 12L, (float) self.m11);
            _U.putFloat(address + 16L, (float) self.m02);
            _U.putFloat(address + 20L, (float) self.m12);
            return dest;
        }

        private static MemorySegment storeCMFloatOnHeap(Double2x3 self, long offset, MemorySegment dest) {
            byte[] bytes = HeapSegments.bytes(dest);
            if (bytes == null) return MS.storeCMFloat(self, offset, dest);
            long address = HeapSegments.offset(dest) + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(bytes, address, (float) self.m00);
            _U.putFloat(bytes, address + 4L, (float) self.m10);
            _U.putFloat(bytes, address + 8L, (float) self.m01);
            _U.putFloat(bytes, address + 12L, (float) self.m11);
            _U.putFloat(bytes, address + 16L, (float) self.m02);
            _U.putFloat(bytes, address + 20L, (float) self.m12);
            return dest;
        }

        public Double2x3 loadCMFloat(long offset, MemorySegment src) {
            if (!src.isNative()) return loadCMFloatOnHeap(offset, src);
            long address = src.address() + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getFloat(address);
            double _c3 = _U.getFloat(address + 4L);
            double _c1 = _U.getFloat(address + 8L);
            double _c4 = _U.getFloat(address + 12L);
            double _c2 = _U.getFloat(address + 16L);
            double _c5 = _U.getFloat(address + 20L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        private static Double2x3 loadCMFloatOnHeap(long offset, MemorySegment src) {
            byte[] bytes = HeapSegments.bytes(src);
            if (bytes == null) return MS.loadCMFloat(offset, src);
            long address = HeapSegments.offset(src) + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getFloat(bytes, address);
            double _c3 = _U.getFloat(bytes, address + 4L);
            double _c1 = _U.getFloat(bytes, address + 8L);
            double _c4 = _U.getFloat(bytes, address + 12L);
            double _c2 = _U.getFloat(bytes, address + 16L);
            double _c5 = _U.getFloat(bytes, address + 20L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public MemorySegment storeRM(Double2x3 self, long offset, MemorySegment dest) {
            if (dest.isReadOnly()) return MS.storeRM(self, offset, dest);
            if (!dest.isNative()) return storeRMOnHeap(self, offset, dest);
            long address = dest.address() + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8L, self.m01);
            _U.putDouble(address + 16L, self.m02);
            _U.putDouble(address + 24L, self.m10);
            _U.putDouble(address + 32L, self.m11);
            _U.putDouble(address + 40L, self.m12);
            return dest;
        }

        private static MemorySegment storeRMOnHeap(Double2x3 self, long offset, MemorySegment dest) {
            byte[] bytes = HeapSegments.bytes(dest);
            if (bytes == null) return MS.storeRM(self, offset, dest);
            long address = HeapSegments.offset(dest) + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(bytes, address, self.m00);
            _U.putDouble(bytes, address + 8L, self.m01);
            _U.putDouble(bytes, address + 16L, self.m02);
            _U.putDouble(bytes, address + 24L, self.m10);
            _U.putDouble(bytes, address + 32L, self.m11);
            _U.putDouble(bytes, address + 40L, self.m12);
            return dest;
        }

        public Double2x3 loadRM(long offset, MemorySegment src) {
            if (!src.isNative()) return loadRMOnHeap(offset, src);
            long address = src.address() + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getDouble(address);
            double _c1 = _U.getDouble(address + 8L);
            double _c2 = _U.getDouble(address + 16L);
            double _c3 = _U.getDouble(address + 24L);
            double _c4 = _U.getDouble(address + 32L);
            double _c5 = _U.getDouble(address + 40L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        private static Double2x3 loadRMOnHeap(long offset, MemorySegment src) {
            byte[] bytes = HeapSegments.bytes(src);
            if (bytes == null) return MS.loadRM(offset, src);
            long address = HeapSegments.offset(src) + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getDouble(bytes, address);
            double _c1 = _U.getDouble(bytes, address + 8L);
            double _c2 = _U.getDouble(bytes, address + 16L);
            double _c3 = _U.getDouble(bytes, address + 24L);
            double _c4 = _U.getDouble(bytes, address + 32L);
            double _c5 = _U.getDouble(bytes, address + 40L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public MemorySegment storeRMFloat(Double2x3 self, long offset, MemorySegment dest) {
            if (dest.isReadOnly()) return MS.storeRMFloat(self, offset, dest);
            if (!dest.isNative()) return storeRMFloatOnHeap(self, offset, dest);
            long address = dest.address() + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4L, (float) self.m01);
            _U.putFloat(address + 8L, (float) self.m02);
            _U.putFloat(address + 12L, (float) self.m10);
            _U.putFloat(address + 16L, (float) self.m11);
            _U.putFloat(address + 20L, (float) self.m12);
            return dest;
        }

        private static MemorySegment storeRMFloatOnHeap(Double2x3 self, long offset, MemorySegment dest) {
            byte[] bytes = HeapSegments.bytes(dest);
            if (bytes == null) return MS.storeRMFloat(self, offset, dest);
            long address = HeapSegments.offset(dest) + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(bytes, address, (float) self.m00);
            _U.putFloat(bytes, address + 4L, (float) self.m01);
            _U.putFloat(bytes, address + 8L, (float) self.m02);
            _U.putFloat(bytes, address + 12L, (float) self.m10);
            _U.putFloat(bytes, address + 16L, (float) self.m11);
            _U.putFloat(bytes, address + 20L, (float) self.m12);
            return dest;
        }

        public Double2x3 loadRMFloat(long offset, MemorySegment src) {
            if (!src.isNative()) return loadRMFloatOnHeap(offset, src);
            long address = src.address() + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getFloat(address);
            double _c1 = _U.getFloat(address + 4L);
            double _c2 = _U.getFloat(address + 8L);
            double _c3 = _U.getFloat(address + 12L);
            double _c4 = _U.getFloat(address + 16L);
            double _c5 = _U.getFloat(address + 20L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        private static Double2x3 loadRMFloatOnHeap(long offset, MemorySegment src) {
            byte[] bytes = HeapSegments.bytes(src);
            if (bytes == null) return MS.loadRMFloat(offset, src);
            long address = HeapSegments.offset(src) + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getFloat(bytes, address);
            double _c1 = _U.getFloat(bytes, address + 4L);
            double _c2 = _U.getFloat(bytes, address + 8L);
            double _c3 = _U.getFloat(bytes, address + 12L);
            double _c4 = _U.getFloat(bytes, address + 16L);
            double _c5 = _U.getFloat(bytes, address + 20L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public MemorySegment storeCM(Double2x3 self, long offset, MemorySegment dest, int stride) {
            if (dest.isReadOnly()) return MS.storeCM(self, offset, dest, stride);
            if (!dest.isNative()) return storeCMOnHeap(self, offset, dest, stride);
            long address = dest.address() + offset;
            long _ps = stride * 8L;
            long _p1 = address + _ps;
            long _p2 = _p1 + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8, self.m10);
            _U.putDouble(_p1, self.m01);
            _U.putDouble(_p1 + 8, self.m11);
            _U.putDouble(_p2, self.m02);
            _U.putDouble(_p2 + 8, self.m12);
            return dest;
        }

        private static MemorySegment storeCMOnHeap(Double2x3 self, long offset, MemorySegment dest, int stride) {
            byte[] bytes = HeapSegments.bytes(dest);
            if (bytes == null) return MS.storeCM(self, offset, dest, stride);
            long address = HeapSegments.offset(dest) + offset;
            long _ps = stride * 8L;
            long _p1 = address + _ps;
            long _p2 = _p1 + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(bytes, address, self.m00);
            _U.putDouble(bytes, address + 8, self.m10);
            _U.putDouble(bytes, _p1, self.m01);
            _U.putDouble(bytes, _p1 + 8, self.m11);
            _U.putDouble(bytes, _p2, self.m02);
            _U.putDouble(bytes, _p2 + 8, self.m12);
            return dest;
        }

        public Double2x3 loadCM(long offset, MemorySegment src, int stride) {
            if (!src.isNative()) return loadCMOnHeap(offset, src, stride);
            long address = src.address() + offset;
            long _ps = stride * 8L;
            long _p1 = address + _ps;
            long _p2 = _p1 + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getDouble(address);
            double _c3 = _U.getDouble(address + 8);
            double _c1 = _U.getDouble(_p1);
            double _c4 = _U.getDouble(_p1 + 8);
            double _c2 = _U.getDouble(_p2);
            double _c5 = _U.getDouble(_p2 + 8);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        private static Double2x3 loadCMOnHeap(long offset, MemorySegment src, int stride) {
            byte[] bytes = HeapSegments.bytes(src);
            if (bytes == null) return MS.loadCM(offset, src, stride);
            long address = HeapSegments.offset(src) + offset;
            long _ps = stride * 8L;
            long _p1 = address + _ps;
            long _p2 = _p1 + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getDouble(bytes, address);
            double _c3 = _U.getDouble(bytes, address + 8);
            double _c1 = _U.getDouble(bytes, _p1);
            double _c4 = _U.getDouble(bytes, _p1 + 8);
            double _c2 = _U.getDouble(bytes, _p2);
            double _c5 = _U.getDouble(bytes, _p2 + 8);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public MemorySegment storeCMFloat(Double2x3 self, long offset, MemorySegment dest, int stride) {
            if (dest.isReadOnly()) return MS.storeCMFloat(self, offset, dest, stride);
            if (!dest.isNative()) return storeCMFloatOnHeap(self, offset, dest, stride);
            long address = dest.address() + offset;
            long _ps = stride * 4L;
            long _p1 = address + _ps;
            long _p2 = _p1 + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4, (float) self.m10);
            _U.putFloat(_p1, (float) self.m01);
            _U.putFloat(_p1 + 4, (float) self.m11);
            _U.putFloat(_p2, (float) self.m02);
            _U.putFloat(_p2 + 4, (float) self.m12);
            return dest;
        }

        private static MemorySegment storeCMFloatOnHeap(Double2x3 self, long offset, MemorySegment dest, int stride) {
            byte[] bytes = HeapSegments.bytes(dest);
            if (bytes == null) return MS.storeCMFloat(self, offset, dest, stride);
            long address = HeapSegments.offset(dest) + offset;
            long _ps = stride * 4L;
            long _p1 = address + _ps;
            long _p2 = _p1 + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(bytes, address, (float) self.m00);
            _U.putFloat(bytes, address + 4, (float) self.m10);
            _U.putFloat(bytes, _p1, (float) self.m01);
            _U.putFloat(bytes, _p1 + 4, (float) self.m11);
            _U.putFloat(bytes, _p2, (float) self.m02);
            _U.putFloat(bytes, _p2 + 4, (float) self.m12);
            return dest;
        }

        public Double2x3 loadCMFloat(long offset, MemorySegment src, int stride) {
            if (!src.isNative()) return loadCMFloatOnHeap(offset, src, stride);
            long address = src.address() + offset;
            long _ps = stride * 4L;
            long _p1 = address + _ps;
            long _p2 = _p1 + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getFloat(address);
            double _c3 = _U.getFloat(address + 4);
            double _c1 = _U.getFloat(_p1);
            double _c4 = _U.getFloat(_p1 + 4);
            double _c2 = _U.getFloat(_p2);
            double _c5 = _U.getFloat(_p2 + 4);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        private static Double2x3 loadCMFloatOnHeap(long offset, MemorySegment src, int stride) {
            byte[] bytes = HeapSegments.bytes(src);
            if (bytes == null) return MS.loadCMFloat(offset, src, stride);
            long address = HeapSegments.offset(src) + offset;
            long _ps = stride * 4L;
            long _p1 = address + _ps;
            long _p2 = _p1 + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getFloat(bytes, address);
            double _c3 = _U.getFloat(bytes, address + 4);
            double _c1 = _U.getFloat(bytes, _p1);
            double _c4 = _U.getFloat(bytes, _p1 + 4);
            double _c2 = _U.getFloat(bytes, _p2);
            double _c5 = _U.getFloat(bytes, _p2 + 4);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public MemorySegment storeRM(Double2x3 self, long offset, MemorySegment dest, int stride) {
            if (dest.isReadOnly()) return MS.storeRM(self, offset, dest, stride);
            if (!dest.isNative()) return storeRMOnHeap(self, offset, dest, stride);
            long address = dest.address() + offset;
            long _ps = stride * 8L;
            long _p1 = address + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8, self.m01);
            _U.putDouble(address + 16, self.m02);
            _U.putDouble(_p1, self.m10);
            _U.putDouble(_p1 + 8, self.m11);
            _U.putDouble(_p1 + 16, self.m12);
            return dest;
        }

        private static MemorySegment storeRMOnHeap(Double2x3 self, long offset, MemorySegment dest, int stride) {
            byte[] bytes = HeapSegments.bytes(dest);
            if (bytes == null) return MS.storeRM(self, offset, dest, stride);
            long address = HeapSegments.offset(dest) + offset;
            long _ps = stride * 8L;
            long _p1 = address + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(bytes, address, self.m00);
            _U.putDouble(bytes, address + 8, self.m01);
            _U.putDouble(bytes, address + 16, self.m02);
            _U.putDouble(bytes, _p1, self.m10);
            _U.putDouble(bytes, _p1 + 8, self.m11);
            _U.putDouble(bytes, _p1 + 16, self.m12);
            return dest;
        }

        public Double2x3 loadRM(long offset, MemorySegment src, int stride) {
            if (!src.isNative()) return loadRMOnHeap(offset, src, stride);
            long address = src.address() + offset;
            long _ps = stride * 8L;
            long _p1 = address + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getDouble(address);
            double _c1 = _U.getDouble(address + 8);
            double _c2 = _U.getDouble(address + 16);
            double _c3 = _U.getDouble(_p1);
            double _c4 = _U.getDouble(_p1 + 8);
            double _c5 = _U.getDouble(_p1 + 16);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        private static Double2x3 loadRMOnHeap(long offset, MemorySegment src, int stride) {
            byte[] bytes = HeapSegments.bytes(src);
            if (bytes == null) return MS.loadRM(offset, src, stride);
            long address = HeapSegments.offset(src) + offset;
            long _ps = stride * 8L;
            long _p1 = address + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getDouble(bytes, address);
            double _c1 = _U.getDouble(bytes, address + 8);
            double _c2 = _U.getDouble(bytes, address + 16);
            double _c3 = _U.getDouble(bytes, _p1);
            double _c4 = _U.getDouble(bytes, _p1 + 8);
            double _c5 = _U.getDouble(bytes, _p1 + 16);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public MemorySegment storeRMFloat(Double2x3 self, long offset, MemorySegment dest, int stride) {
            if (dest.isReadOnly()) return MS.storeRMFloat(self, offset, dest, stride);
            if (!dest.isNative()) return storeRMFloatOnHeap(self, offset, dest, stride);
            long address = dest.address() + offset;
            long _ps = stride * 4L;
            long _p1 = address + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4, (float) self.m01);
            _U.putFloat(address + 8, (float) self.m02);
            _U.putFloat(_p1, (float) self.m10);
            _U.putFloat(_p1 + 4, (float) self.m11);
            _U.putFloat(_p1 + 8, (float) self.m12);
            return dest;
        }

        private static MemorySegment storeRMFloatOnHeap(Double2x3 self, long offset, MemorySegment dest, int stride) {
            byte[] bytes = HeapSegments.bytes(dest);
            if (bytes == null) return MS.storeRMFloat(self, offset, dest, stride);
            long address = HeapSegments.offset(dest) + offset;
            long _ps = stride * 4L;
            long _p1 = address + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(bytes, address, (float) self.m00);
            _U.putFloat(bytes, address + 4, (float) self.m01);
            _U.putFloat(bytes, address + 8, (float) self.m02);
            _U.putFloat(bytes, _p1, (float) self.m10);
            _U.putFloat(bytes, _p1 + 4, (float) self.m11);
            _U.putFloat(bytes, _p1 + 8, (float) self.m12);
            return dest;
        }

        public Double2x3 loadRMFloat(long offset, MemorySegment src, int stride) {
            if (!src.isNative()) return loadRMFloatOnHeap(offset, src, stride);
            long address = src.address() + offset;
            long _ps = stride * 4L;
            long _p1 = address + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getFloat(address);
            double _c1 = _U.getFloat(address + 4);
            double _c2 = _U.getFloat(address + 8);
            double _c3 = _U.getFloat(_p1);
            double _c4 = _U.getFloat(_p1 + 4);
            double _c5 = _U.getFloat(_p1 + 8);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        private static Double2x3 loadRMFloatOnHeap(long offset, MemorySegment src, int stride) {
            byte[] bytes = HeapSegments.bytes(src);
            if (bytes == null) return MS.loadRMFloat(offset, src, stride);
            long address = HeapSegments.offset(src) + offset;
            long _ps = stride * 4L;
            long _p1 = address + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getFloat(bytes, address);
            double _c1 = _U.getFloat(bytes, address + 4);
            double _c2 = _U.getFloat(bytes, address + 8);
            double _c3 = _U.getFloat(bytes, _p1);
            double _c4 = _U.getFloat(bytes, _p1 + 4);
            double _c5 = _U.getFloat(bytes, _p1 + 8);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public MemorySegment storeCM3x3(Double2x3 self, long offset, MemorySegment dest) {
            if (dest.isReadOnly()) return MS.storeCM3x3(self, offset, dest);
            if (!dest.isNative()) return storeCM3x3OnHeap(self, offset, dest);
            long address = dest.address() + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8L, self.m10);
            _U.putDouble(address + 16L, 0.0);
            _U.putDouble(address + 24L, self.m01);
            _U.putDouble(address + 32L, self.m11);
            _U.putDouble(address + 40L, 0.0);
            _U.putDouble(address + 48L, self.m02);
            _U.putDouble(address + 56L, self.m12);
            _U.putDouble(address + 64L, 1.0);
            return dest;
        }

        private static MemorySegment storeCM3x3OnHeap(Double2x3 self, long offset, MemorySegment dest) {
            byte[] bytes = HeapSegments.bytes(dest);
            if (bytes == null) return MS.storeCM3x3(self, offset, dest);
            long address = HeapSegments.offset(dest) + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(bytes, address, self.m00);
            _U.putDouble(bytes, address + 8L, self.m10);
            _U.putDouble(bytes, address + 16L, 0.0);
            _U.putDouble(bytes, address + 24L, self.m01);
            _U.putDouble(bytes, address + 32L, self.m11);
            _U.putDouble(bytes, address + 40L, 0.0);
            _U.putDouble(bytes, address + 48L, self.m02);
            _U.putDouble(bytes, address + 56L, self.m12);
            _U.putDouble(bytes, address + 64L, 1.0);
            return dest;
        }

        public MemorySegment storeCM3x3Float(Double2x3 self, long offset, MemorySegment dest) {
            if (dest.isReadOnly()) return MS.storeCM3x3Float(self, offset, dest);
            if (!dest.isNative()) return storeCM3x3FloatOnHeap(self, offset, dest);
            long address = dest.address() + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4L, (float) self.m10);
            _U.putFloat(address + 8L, 0.0f);
            _U.putFloat(address + 12L, (float) self.m01);
            _U.putFloat(address + 16L, (float) self.m11);
            _U.putFloat(address + 20L, 0.0f);
            _U.putFloat(address + 24L, (float) self.m02);
            _U.putFloat(address + 28L, (float) self.m12);
            _U.putFloat(address + 32L, 1.0f);
            return dest;
        }

        private static MemorySegment storeCM3x3FloatOnHeap(Double2x3 self, long offset, MemorySegment dest) {
            byte[] bytes = HeapSegments.bytes(dest);
            if (bytes == null) return MS.storeCM3x3Float(self, offset, dest);
            long address = HeapSegments.offset(dest) + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(bytes, address, (float) self.m00);
            _U.putFloat(bytes, address + 4L, (float) self.m10);
            _U.putFloat(bytes, address + 8L, 0.0f);
            _U.putFloat(bytes, address + 12L, (float) self.m01);
            _U.putFloat(bytes, address + 16L, (float) self.m11);
            _U.putFloat(bytes, address + 20L, 0.0f);
            _U.putFloat(bytes, address + 24L, (float) self.m02);
            _U.putFloat(bytes, address + 28L, (float) self.m12);
            _U.putFloat(bytes, address + 32L, 1.0f);
            return dest;
        }

        public MemorySegment storeRM3x3(Double2x3 self, long offset, MemorySegment dest) {
            if (dest.isReadOnly()) return MS.storeRM3x3(self, offset, dest);
            if (!dest.isNative()) return storeRM3x3OnHeap(self, offset, dest);
            long address = dest.address() + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8L, self.m01);
            _U.putDouble(address + 16L, self.m02);
            _U.putDouble(address + 24L, self.m10);
            _U.putDouble(address + 32L, self.m11);
            _U.putDouble(address + 40L, self.m12);
            _U.putDouble(address + 48L, 0.0);
            _U.putDouble(address + 56L, 0.0);
            _U.putDouble(address + 64L, 1.0);
            return dest;
        }

        private static MemorySegment storeRM3x3OnHeap(Double2x3 self, long offset, MemorySegment dest) {
            byte[] bytes = HeapSegments.bytes(dest);
            if (bytes == null) return MS.storeRM3x3(self, offset, dest);
            long address = HeapSegments.offset(dest) + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(bytes, address, self.m00);
            _U.putDouble(bytes, address + 8L, self.m01);
            _U.putDouble(bytes, address + 16L, self.m02);
            _U.putDouble(bytes, address + 24L, self.m10);
            _U.putDouble(bytes, address + 32L, self.m11);
            _U.putDouble(bytes, address + 40L, self.m12);
            _U.putDouble(bytes, address + 48L, 0.0);
            _U.putDouble(bytes, address + 56L, 0.0);
            _U.putDouble(bytes, address + 64L, 1.0);
            return dest;
        }

        public MemorySegment storeRM3x3Float(Double2x3 self, long offset, MemorySegment dest) {
            if (dest.isReadOnly()) return MS.storeRM3x3Float(self, offset, dest);
            if (!dest.isNative()) return storeRM3x3FloatOnHeap(self, offset, dest);
            long address = dest.address() + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4L, (float) self.m01);
            _U.putFloat(address + 8L, (float) self.m02);
            _U.putFloat(address + 12L, (float) self.m10);
            _U.putFloat(address + 16L, (float) self.m11);
            _U.putFloat(address + 20L, (float) self.m12);
            _U.putFloat(address + 24L, 0.0f);
            _U.putFloat(address + 28L, 0.0f);
            _U.putFloat(address + 32L, 1.0f);
            return dest;
        }

        private static MemorySegment storeRM3x3FloatOnHeap(Double2x3 self, long offset, MemorySegment dest) {
            byte[] bytes = HeapSegments.bytes(dest);
            if (bytes == null) return MS.storeRM3x3Float(self, offset, dest);
            long address = HeapSegments.offset(dest) + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(bytes, address, (float) self.m00);
            _U.putFloat(bytes, address + 4L, (float) self.m01);
            _U.putFloat(bytes, address + 8L, (float) self.m02);
            _U.putFloat(bytes, address + 12L, (float) self.m10);
            _U.putFloat(bytes, address + 16L, (float) self.m11);
            _U.putFloat(bytes, address + 20L, (float) self.m12);
            _U.putFloat(bytes, address + 24L, 0.0f);
            _U.putFloat(bytes, address + 28L, 0.0f);
            _U.putFloat(bytes, address + 32L, 1.0f);
            return dest;
        }

        public MemorySegment storeCM4x4(Double2x3 self, long offset, MemorySegment dest) {
            if (dest.isReadOnly()) return MS.storeCM4x4(self, offset, dest);
            if (!dest.isNative()) return storeCM4x4OnHeap(self, offset, dest);
            long address = dest.address() + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8L, self.m10);
            _U.putDouble(address + 16L, 0.0);
            _U.putDouble(address + 24L, 0.0);
            _U.putDouble(address + 32L, self.m01);
            _U.putDouble(address + 40L, self.m11);
            _U.putDouble(address + 48L, 0.0);
            _U.putDouble(address + 56L, 0.0);
            _U.putDouble(address + 64L, 0.0);
            _U.putDouble(address + 72L, 0.0);
            _U.putDouble(address + 80L, 1.0);
            _U.putDouble(address + 88L, 0.0);
            _U.putDouble(address + 96L, self.m02);
            _U.putDouble(address + 104L, self.m12);
            _U.putDouble(address + 112L, 0.0);
            _U.putDouble(address + 120L, 1.0);
            return dest;
        }

        private static MemorySegment storeCM4x4OnHeap(Double2x3 self, long offset, MemorySegment dest) {
            byte[] bytes = HeapSegments.bytes(dest);
            if (bytes == null) return MS.storeCM4x4(self, offset, dest);
            long address = HeapSegments.offset(dest) + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(bytes, address, self.m00);
            _U.putDouble(bytes, address + 8L, self.m10);
            _U.putDouble(bytes, address + 16L, 0.0);
            _U.putDouble(bytes, address + 24L, 0.0);
            _U.putDouble(bytes, address + 32L, self.m01);
            _U.putDouble(bytes, address + 40L, self.m11);
            _U.putDouble(bytes, address + 48L, 0.0);
            _U.putDouble(bytes, address + 56L, 0.0);
            _U.putDouble(bytes, address + 64L, 0.0);
            _U.putDouble(bytes, address + 72L, 0.0);
            _U.putDouble(bytes, address + 80L, 1.0);
            _U.putDouble(bytes, address + 88L, 0.0);
            _U.putDouble(bytes, address + 96L, self.m02);
            _U.putDouble(bytes, address + 104L, self.m12);
            _U.putDouble(bytes, address + 112L, 0.0);
            _U.putDouble(bytes, address + 120L, 1.0);
            return dest;
        }

        public MemorySegment storeCM4x4Float(Double2x3 self, long offset, MemorySegment dest) {
            if (dest.isReadOnly()) return MS.storeCM4x4Float(self, offset, dest);
            if (!dest.isNative()) return storeCM4x4FloatOnHeap(self, offset, dest);
            long address = dest.address() + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4L, (float) self.m10);
            _U.putFloat(address + 8L, 0.0f);
            _U.putFloat(address + 12L, 0.0f);
            _U.putFloat(address + 16L, (float) self.m01);
            _U.putFloat(address + 20L, (float) self.m11);
            _U.putFloat(address + 24L, 0.0f);
            _U.putFloat(address + 28L, 0.0f);
            _U.putFloat(address + 32L, 0.0f);
            _U.putFloat(address + 36L, 0.0f);
            _U.putFloat(address + 40L, 1.0f);
            _U.putFloat(address + 44L, 0.0f);
            _U.putFloat(address + 48L, (float) self.m02);
            _U.putFloat(address + 52L, (float) self.m12);
            _U.putFloat(address + 56L, 0.0f);
            _U.putFloat(address + 60L, 1.0f);
            return dest;
        }

        private static MemorySegment storeCM4x4FloatOnHeap(Double2x3 self, long offset, MemorySegment dest) {
            byte[] bytes = HeapSegments.bytes(dest);
            if (bytes == null) return MS.storeCM4x4Float(self, offset, dest);
            long address = HeapSegments.offset(dest) + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(bytes, address, (float) self.m00);
            _U.putFloat(bytes, address + 4L, (float) self.m10);
            _U.putFloat(bytes, address + 8L, 0.0f);
            _U.putFloat(bytes, address + 12L, 0.0f);
            _U.putFloat(bytes, address + 16L, (float) self.m01);
            _U.putFloat(bytes, address + 20L, (float) self.m11);
            _U.putFloat(bytes, address + 24L, 0.0f);
            _U.putFloat(bytes, address + 28L, 0.0f);
            _U.putFloat(bytes, address + 32L, 0.0f);
            _U.putFloat(bytes, address + 36L, 0.0f);
            _U.putFloat(bytes, address + 40L, 1.0f);
            _U.putFloat(bytes, address + 44L, 0.0f);
            _U.putFloat(bytes, address + 48L, (float) self.m02);
            _U.putFloat(bytes, address + 52L, (float) self.m12);
            _U.putFloat(bytes, address + 56L, 0.0f);
            _U.putFloat(bytes, address + 60L, 1.0f);
            return dest;
        }

        public MemorySegment storeRM4x4(Double2x3 self, long offset, MemorySegment dest) {
            if (dest.isReadOnly()) return MS.storeRM4x4(self, offset, dest);
            if (!dest.isNative()) return storeRM4x4OnHeap(self, offset, dest);
            long address = dest.address() + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8L, self.m01);
            _U.putDouble(address + 16L, 0.0);
            _U.putDouble(address + 24L, self.m02);
            _U.putDouble(address + 32L, self.m10);
            _U.putDouble(address + 40L, self.m11);
            _U.putDouble(address + 48L, 0.0);
            _U.putDouble(address + 56L, self.m12);
            _U.putDouble(address + 64L, 0.0);
            _U.putDouble(address + 72L, 0.0);
            _U.putDouble(address + 80L, 1.0);
            _U.putDouble(address + 88L, 0.0);
            _U.putDouble(address + 96L, 0.0);
            _U.putDouble(address + 104L, 0.0);
            _U.putDouble(address + 112L, 0.0);
            _U.putDouble(address + 120L, 1.0);
            return dest;
        }

        private static MemorySegment storeRM4x4OnHeap(Double2x3 self, long offset, MemorySegment dest) {
            byte[] bytes = HeapSegments.bytes(dest);
            if (bytes == null) return MS.storeRM4x4(self, offset, dest);
            long address = HeapSegments.offset(dest) + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(bytes, address, self.m00);
            _U.putDouble(bytes, address + 8L, self.m01);
            _U.putDouble(bytes, address + 16L, 0.0);
            _U.putDouble(bytes, address + 24L, self.m02);
            _U.putDouble(bytes, address + 32L, self.m10);
            _U.putDouble(bytes, address + 40L, self.m11);
            _U.putDouble(bytes, address + 48L, 0.0);
            _U.putDouble(bytes, address + 56L, self.m12);
            _U.putDouble(bytes, address + 64L, 0.0);
            _U.putDouble(bytes, address + 72L, 0.0);
            _U.putDouble(bytes, address + 80L, 1.0);
            _U.putDouble(bytes, address + 88L, 0.0);
            _U.putDouble(bytes, address + 96L, 0.0);
            _U.putDouble(bytes, address + 104L, 0.0);
            _U.putDouble(bytes, address + 112L, 0.0);
            _U.putDouble(bytes, address + 120L, 1.0);
            return dest;
        }

        public MemorySegment storeRM4x4Float(Double2x3 self, long offset, MemorySegment dest) {
            if (dest.isReadOnly()) return MS.storeRM4x4Float(self, offset, dest);
            if (!dest.isNative()) return storeRM4x4FloatOnHeap(self, offset, dest);
            long address = dest.address() + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4L, (float) self.m01);
            _U.putFloat(address + 8L, 0.0f);
            _U.putFloat(address + 12L, (float) self.m02);
            _U.putFloat(address + 16L, (float) self.m10);
            _U.putFloat(address + 20L, (float) self.m11);
            _U.putFloat(address + 24L, 0.0f);
            _U.putFloat(address + 28L, (float) self.m12);
            _U.putFloat(address + 32L, 0.0f);
            _U.putFloat(address + 36L, 0.0f);
            _U.putFloat(address + 40L, 1.0f);
            _U.putFloat(address + 44L, 0.0f);
            _U.putFloat(address + 48L, 0.0f);
            _U.putFloat(address + 52L, 0.0f);
            _U.putFloat(address + 56L, 0.0f);
            _U.putFloat(address + 60L, 1.0f);
            return dest;
        }

        private static MemorySegment storeRM4x4FloatOnHeap(Double2x3 self, long offset, MemorySegment dest) {
            byte[] bytes = HeapSegments.bytes(dest);
            if (bytes == null) return MS.storeRM4x4Float(self, offset, dest);
            long address = HeapSegments.offset(dest) + offset;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(bytes, address, (float) self.m00);
            _U.putFloat(bytes, address + 4L, (float) self.m01);
            _U.putFloat(bytes, address + 8L, 0.0f);
            _U.putFloat(bytes, address + 12L, (float) self.m02);
            _U.putFloat(bytes, address + 16L, (float) self.m10);
            _U.putFloat(bytes, address + 20L, (float) self.m11);
            _U.putFloat(bytes, address + 24L, 0.0f);
            _U.putFloat(bytes, address + 28L, (float) self.m12);
            _U.putFloat(bytes, address + 32L, 0.0f);
            _U.putFloat(bytes, address + 36L, 0.0f);
            _U.putFloat(bytes, address + 40L, 1.0f);
            _U.putFloat(bytes, address + 44L, 0.0f);
            _U.putFloat(bytes, address + 48L, 0.0f);
            _U.putFloat(bytes, address + 52L, 0.0f);
            _U.putFloat(bytes, address + 56L, 0.0f);
            _U.putFloat(bytes, address + 60L, 1.0f);
            return dest;
        }
    }

    private abstract static class Double2x3BbOps {
        public abstract DoubleBuffer storeCMAbsolute(Double2x3 self, int index, DoubleBuffer buf);
        public abstract Double2x3 loadCMAbsolute(int index, DoubleBuffer buf);
        public abstract ByteBuffer storeCMAbsolute(Double2x3 self, int index, ByteBuffer buf);
        public abstract Double2x3 loadCMAbsolute(int index, ByteBuffer buf);
        public abstract FloatBuffer storeCMAbsolute(Double2x3 self, int index, FloatBuffer buf);
        public abstract Double2x3 loadCMAbsolute(int index, FloatBuffer buf);
        public abstract ByteBuffer storeCMFloatAbsolute(Double2x3 self, int index, ByteBuffer buf);
        public abstract Double2x3 loadCMFloatAbsolute(int index, ByteBuffer buf);
        public abstract DoubleBuffer storeRMAbsolute(Double2x3 self, int index, DoubleBuffer buf);
        public abstract Double2x3 loadRMAbsolute(int index, DoubleBuffer buf);
        public abstract ByteBuffer storeRMAbsolute(Double2x3 self, int index, ByteBuffer buf);
        public abstract Double2x3 loadRMAbsolute(int index, ByteBuffer buf);
        public abstract FloatBuffer storeRMAbsolute(Double2x3 self, int index, FloatBuffer buf);
        public abstract Double2x3 loadRMAbsolute(int index, FloatBuffer buf);
        public abstract ByteBuffer storeRMFloatAbsolute(Double2x3 self, int index, ByteBuffer buf);
        public abstract Double2x3 loadRMFloatAbsolute(int index, ByteBuffer buf);
        public abstract DoubleBuffer storeCMAbsolute(Double2x3 self, int index, DoubleBuffer buf, int stride);
        public abstract Double2x3 loadCMAbsolute(int index, DoubleBuffer buf, int stride);
        public abstract ByteBuffer storeCMAbsolute(Double2x3 self, int index, ByteBuffer buf, int stride);
        public abstract Double2x3 loadCMAbsolute(int index, ByteBuffer buf, int stride);
        public abstract FloatBuffer storeCMAbsolute(Double2x3 self, int index, FloatBuffer buf, int stride);
        public abstract Double2x3 loadCMAbsolute(int index, FloatBuffer buf, int stride);
        public abstract ByteBuffer storeCMFloatAbsolute(Double2x3 self, int index, ByteBuffer buf, int stride);
        public abstract Double2x3 loadCMFloatAbsolute(int index, ByteBuffer buf, int stride);
        public abstract DoubleBuffer storeRMAbsolute(Double2x3 self, int index, DoubleBuffer buf, int stride);
        public abstract Double2x3 loadRMAbsolute(int index, DoubleBuffer buf, int stride);
        public abstract ByteBuffer storeRMAbsolute(Double2x3 self, int index, ByteBuffer buf, int stride);
        public abstract Double2x3 loadRMAbsolute(int index, ByteBuffer buf, int stride);
        public abstract FloatBuffer storeRMAbsolute(Double2x3 self, int index, FloatBuffer buf, int stride);
        public abstract Double2x3 loadRMAbsolute(int index, FloatBuffer buf, int stride);
        public abstract ByteBuffer storeRMFloatAbsolute(Double2x3 self, int index, ByteBuffer buf, int stride);
        public abstract Double2x3 loadRMFloatAbsolute(int index, ByteBuffer buf, int stride);
        public abstract DoubleBuffer storeCM3x3Absolute(Double2x3 self, int index, DoubleBuffer buf);
        public abstract ByteBuffer storeCM3x3Absolute(Double2x3 self, int index, ByteBuffer buf);
        public abstract FloatBuffer storeCM3x3Absolute(Double2x3 self, int index, FloatBuffer buf);
        public abstract ByteBuffer storeCM3x3FloatAbsolute(Double2x3 self, int index, ByteBuffer buf);
        public abstract DoubleBuffer storeRM3x3Absolute(Double2x3 self, int index, DoubleBuffer buf);
        public abstract ByteBuffer storeRM3x3Absolute(Double2x3 self, int index, ByteBuffer buf);
        public abstract FloatBuffer storeRM3x3Absolute(Double2x3 self, int index, FloatBuffer buf);
        public abstract ByteBuffer storeRM3x3FloatAbsolute(Double2x3 self, int index, ByteBuffer buf);
        public abstract DoubleBuffer storeCM4x4Absolute(Double2x3 self, int index, DoubleBuffer buf);
        public abstract ByteBuffer storeCM4x4Absolute(Double2x3 self, int index, ByteBuffer buf);
        public abstract FloatBuffer storeCM4x4Absolute(Double2x3 self, int index, FloatBuffer buf);
        public abstract ByteBuffer storeCM4x4FloatAbsolute(Double2x3 self, int index, ByteBuffer buf);
        public abstract DoubleBuffer storeRM4x4Absolute(Double2x3 self, int index, DoubleBuffer buf);
        public abstract ByteBuffer storeRM4x4Absolute(Double2x3 self, int index, ByteBuffer buf);
        public abstract FloatBuffer storeRM4x4Absolute(Double2x3 self, int index, FloatBuffer buf);
        public abstract ByteBuffer storeRM4x4FloatAbsolute(Double2x3 self, int index, ByteBuffer buf);
    }

    private static final class Double2x3BbOpsApi extends Double2x3BbOps {
        public DoubleBuffer storeCMAbsolute(Double2x3 self, int index, DoubleBuffer buf) {
            buf.put(index, self.m00);
            buf.put(index + 1, self.m10);
            buf.put(index + 2, self.m01);
            buf.put(index + 3, self.m11);
            buf.put(index + 4, self.m02);
            buf.put(index + 5, self.m12);
            return buf;
        }

        public Double2x3 loadCMAbsolute(int index, DoubleBuffer buf) {
            double _c0 = buf.get(index);
            double _c3 = buf.get(index + 1);
            double _c1 = buf.get(index + 2);
            double _c4 = buf.get(index + 3);
            double _c2 = buf.get(index + 4);
            double _c5 = buf.get(index + 5);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public ByteBuffer storeCMAbsolute(Double2x3 self, int index, ByteBuffer buf) {
            buf.putDouble(index, self.m00);
            buf.putDouble(index + 8, self.m10);
            buf.putDouble(index + 16, self.m01);
            buf.putDouble(index + 24, self.m11);
            buf.putDouble(index + 32, self.m02);
            buf.putDouble(index + 40, self.m12);
            return buf;
        }

        public Double2x3 loadCMAbsolute(int index, ByteBuffer buf) {
            double _c0 = buf.getDouble(index);
            double _c3 = buf.getDouble(index + 8);
            double _c1 = buf.getDouble(index + 16);
            double _c4 = buf.getDouble(index + 24);
            double _c2 = buf.getDouble(index + 32);
            double _c5 = buf.getDouble(index + 40);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public FloatBuffer storeCMAbsolute(Double2x3 self, int index, FloatBuffer buf) {
            buf.put(index, (float) self.m00);
            buf.put(index + 1, (float) self.m10);
            buf.put(index + 2, (float) self.m01);
            buf.put(index + 3, (float) self.m11);
            buf.put(index + 4, (float) self.m02);
            buf.put(index + 5, (float) self.m12);
            return buf;
        }

        public Double2x3 loadCMAbsolute(int index, FloatBuffer buf) {
            double _c0 = buf.get(index);
            double _c3 = buf.get(index + 1);
            double _c1 = buf.get(index + 2);
            double _c4 = buf.get(index + 3);
            double _c2 = buf.get(index + 4);
            double _c5 = buf.get(index + 5);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public ByteBuffer storeCMFloatAbsolute(Double2x3 self, int index, ByteBuffer buf) {
            buf.putFloat(index, (float) self.m00);
            buf.putFloat(index + 4, (float) self.m10);
            buf.putFloat(index + 8, (float) self.m01);
            buf.putFloat(index + 12, (float) self.m11);
            buf.putFloat(index + 16, (float) self.m02);
            buf.putFloat(index + 20, (float) self.m12);
            return buf;
        }

        public Double2x3 loadCMFloatAbsolute(int index, ByteBuffer buf) {
            double _c0 = buf.getFloat(index);
            double _c3 = buf.getFloat(index + 4);
            double _c1 = buf.getFloat(index + 8);
            double _c4 = buf.getFloat(index + 12);
            double _c2 = buf.getFloat(index + 16);
            double _c5 = buf.getFloat(index + 20);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public DoubleBuffer storeRMAbsolute(Double2x3 self, int index, DoubleBuffer buf) {
            buf.put(index, self.m00);
            buf.put(index + 1, self.m01);
            buf.put(index + 2, self.m02);
            buf.put(index + 3, self.m10);
            buf.put(index + 4, self.m11);
            buf.put(index + 5, self.m12);
            return buf;
        }

        public Double2x3 loadRMAbsolute(int index, DoubleBuffer buf) {
            double _c0 = buf.get(index);
            double _c1 = buf.get(index + 1);
            double _c2 = buf.get(index + 2);
            double _c3 = buf.get(index + 3);
            double _c4 = buf.get(index + 4);
            double _c5 = buf.get(index + 5);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public ByteBuffer storeRMAbsolute(Double2x3 self, int index, ByteBuffer buf) {
            buf.putDouble(index, self.m00);
            buf.putDouble(index + 8, self.m01);
            buf.putDouble(index + 16, self.m02);
            buf.putDouble(index + 24, self.m10);
            buf.putDouble(index + 32, self.m11);
            buf.putDouble(index + 40, self.m12);
            return buf;
        }

        public Double2x3 loadRMAbsolute(int index, ByteBuffer buf) {
            double _c0 = buf.getDouble(index);
            double _c1 = buf.getDouble(index + 8);
            double _c2 = buf.getDouble(index + 16);
            double _c3 = buf.getDouble(index + 24);
            double _c4 = buf.getDouble(index + 32);
            double _c5 = buf.getDouble(index + 40);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public FloatBuffer storeRMAbsolute(Double2x3 self, int index, FloatBuffer buf) {
            buf.put(index, (float) self.m00);
            buf.put(index + 1, (float) self.m01);
            buf.put(index + 2, (float) self.m02);
            buf.put(index + 3, (float) self.m10);
            buf.put(index + 4, (float) self.m11);
            buf.put(index + 5, (float) self.m12);
            return buf;
        }

        public Double2x3 loadRMAbsolute(int index, FloatBuffer buf) {
            double _c0 = buf.get(index);
            double _c1 = buf.get(index + 1);
            double _c2 = buf.get(index + 2);
            double _c3 = buf.get(index + 3);
            double _c4 = buf.get(index + 4);
            double _c5 = buf.get(index + 5);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public ByteBuffer storeRMFloatAbsolute(Double2x3 self, int index, ByteBuffer buf) {
            buf.putFloat(index, (float) self.m00);
            buf.putFloat(index + 4, (float) self.m01);
            buf.putFloat(index + 8, (float) self.m02);
            buf.putFloat(index + 12, (float) self.m10);
            buf.putFloat(index + 16, (float) self.m11);
            buf.putFloat(index + 20, (float) self.m12);
            return buf;
        }

        public Double2x3 loadRMFloatAbsolute(int index, ByteBuffer buf) {
            double _c0 = buf.getFloat(index);
            double _c1 = buf.getFloat(index + 4);
            double _c2 = buf.getFloat(index + 8);
            double _c3 = buf.getFloat(index + 12);
            double _c4 = buf.getFloat(index + 16);
            double _c5 = buf.getFloat(index + 20);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public DoubleBuffer storeCMAbsolute(Double2x3 self, int index, DoubleBuffer buf, int stride) {
            int _p1 = index + stride;
            int _p2 = _p1 + stride;
            buf.put(index, self.m00);
            buf.put(index + 1, self.m10);
            buf.put(_p1, self.m01);
            buf.put(_p1 + 1, self.m11);
            buf.put(_p2, self.m02);
            buf.put(_p2 + 1, self.m12);
            return buf;
        }

        public Double2x3 loadCMAbsolute(int index, DoubleBuffer buf, int stride) {
            int _p1 = index + stride;
            int _p2 = _p1 + stride;
            double _c0 = buf.get(index);
            double _c3 = buf.get(index + 1);
            double _c1 = buf.get(_p1);
            double _c4 = buf.get(_p1 + 1);
            double _c2 = buf.get(_p2);
            double _c5 = buf.get(_p2 + 1);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public ByteBuffer storeCMAbsolute(Double2x3 self, int index, ByteBuffer buf, int stride) {
            int _ps = stride * 8;
            int _p1 = index + _ps;
            int _p2 = _p1 + _ps;
            buf.putDouble(index, self.m00);
            buf.putDouble(index + 8, self.m10);
            buf.putDouble(_p1, self.m01);
            buf.putDouble(_p1 + 8, self.m11);
            buf.putDouble(_p2, self.m02);
            buf.putDouble(_p2 + 8, self.m12);
            return buf;
        }

        public Double2x3 loadCMAbsolute(int index, ByteBuffer buf, int stride) {
            int _ps = stride * 8;
            int _p1 = index + _ps;
            int _p2 = _p1 + _ps;
            double _c0 = buf.getDouble(index);
            double _c3 = buf.getDouble(index + 8);
            double _c1 = buf.getDouble(_p1);
            double _c4 = buf.getDouble(_p1 + 8);
            double _c2 = buf.getDouble(_p2);
            double _c5 = buf.getDouble(_p2 + 8);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public FloatBuffer storeCMAbsolute(Double2x3 self, int index, FloatBuffer buf, int stride) {
            int _p1 = index + stride;
            int _p2 = _p1 + stride;
            buf.put(index, (float) self.m00);
            buf.put(index + 1, (float) self.m10);
            buf.put(_p1, (float) self.m01);
            buf.put(_p1 + 1, (float) self.m11);
            buf.put(_p2, (float) self.m02);
            buf.put(_p2 + 1, (float) self.m12);
            return buf;
        }

        public Double2x3 loadCMAbsolute(int index, FloatBuffer buf, int stride) {
            int _p1 = index + stride;
            int _p2 = _p1 + stride;
            double _c0 = buf.get(index);
            double _c3 = buf.get(index + 1);
            double _c1 = buf.get(_p1);
            double _c4 = buf.get(_p1 + 1);
            double _c2 = buf.get(_p2);
            double _c5 = buf.get(_p2 + 1);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public ByteBuffer storeCMFloatAbsolute(Double2x3 self, int index, ByteBuffer buf, int stride) {
            int _ps = stride * 4;
            int _p1 = index + _ps;
            int _p2 = _p1 + _ps;
            buf.putFloat(index, (float) self.m00);
            buf.putFloat(index + 4, (float) self.m10);
            buf.putFloat(_p1, (float) self.m01);
            buf.putFloat(_p1 + 4, (float) self.m11);
            buf.putFloat(_p2, (float) self.m02);
            buf.putFloat(_p2 + 4, (float) self.m12);
            return buf;
        }

        public Double2x3 loadCMFloatAbsolute(int index, ByteBuffer buf, int stride) {
            int _ps = stride * 4;
            int _p1 = index + _ps;
            int _p2 = _p1 + _ps;
            double _c0 = buf.getFloat(index);
            double _c3 = buf.getFloat(index + 4);
            double _c1 = buf.getFloat(_p1);
            double _c4 = buf.getFloat(_p1 + 4);
            double _c2 = buf.getFloat(_p2);
            double _c5 = buf.getFloat(_p2 + 4);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public DoubleBuffer storeRMAbsolute(Double2x3 self, int index, DoubleBuffer buf, int stride) {
            int _p1 = index + stride;
            buf.put(index, self.m00);
            buf.put(index + 1, self.m01);
            buf.put(index + 2, self.m02);
            buf.put(_p1, self.m10);
            buf.put(_p1 + 1, self.m11);
            buf.put(_p1 + 2, self.m12);
            return buf;
        }

        public Double2x3 loadRMAbsolute(int index, DoubleBuffer buf, int stride) {
            int _p1 = index + stride;
            double _c0 = buf.get(index);
            double _c1 = buf.get(index + 1);
            double _c2 = buf.get(index + 2);
            double _c3 = buf.get(_p1);
            double _c4 = buf.get(_p1 + 1);
            double _c5 = buf.get(_p1 + 2);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public ByteBuffer storeRMAbsolute(Double2x3 self, int index, ByteBuffer buf, int stride) {
            int _ps = stride * 8;
            int _p1 = index + _ps;
            buf.putDouble(index, self.m00);
            buf.putDouble(index + 8, self.m01);
            buf.putDouble(index + 16, self.m02);
            buf.putDouble(_p1, self.m10);
            buf.putDouble(_p1 + 8, self.m11);
            buf.putDouble(_p1 + 16, self.m12);
            return buf;
        }

        public Double2x3 loadRMAbsolute(int index, ByteBuffer buf, int stride) {
            int _ps = stride * 8;
            int _p1 = index + _ps;
            double _c0 = buf.getDouble(index);
            double _c1 = buf.getDouble(index + 8);
            double _c2 = buf.getDouble(index + 16);
            double _c3 = buf.getDouble(_p1);
            double _c4 = buf.getDouble(_p1 + 8);
            double _c5 = buf.getDouble(_p1 + 16);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public FloatBuffer storeRMAbsolute(Double2x3 self, int index, FloatBuffer buf, int stride) {
            int _p1 = index + stride;
            buf.put(index, (float) self.m00);
            buf.put(index + 1, (float) self.m01);
            buf.put(index + 2, (float) self.m02);
            buf.put(_p1, (float) self.m10);
            buf.put(_p1 + 1, (float) self.m11);
            buf.put(_p1 + 2, (float) self.m12);
            return buf;
        }

        public Double2x3 loadRMAbsolute(int index, FloatBuffer buf, int stride) {
            int _p1 = index + stride;
            double _c0 = buf.get(index);
            double _c1 = buf.get(index + 1);
            double _c2 = buf.get(index + 2);
            double _c3 = buf.get(_p1);
            double _c4 = buf.get(_p1 + 1);
            double _c5 = buf.get(_p1 + 2);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public ByteBuffer storeRMFloatAbsolute(Double2x3 self, int index, ByteBuffer buf, int stride) {
            int _ps = stride * 4;
            int _p1 = index + _ps;
            buf.putFloat(index, (float) self.m00);
            buf.putFloat(index + 4, (float) self.m01);
            buf.putFloat(index + 8, (float) self.m02);
            buf.putFloat(_p1, (float) self.m10);
            buf.putFloat(_p1 + 4, (float) self.m11);
            buf.putFloat(_p1 + 8, (float) self.m12);
            return buf;
        }

        public Double2x3 loadRMFloatAbsolute(int index, ByteBuffer buf, int stride) {
            int _ps = stride * 4;
            int _p1 = index + _ps;
            double _c0 = buf.getFloat(index);
            double _c1 = buf.getFloat(index + 4);
            double _c2 = buf.getFloat(index + 8);
            double _c3 = buf.getFloat(_p1);
            double _c4 = buf.getFloat(_p1 + 4);
            double _c5 = buf.getFloat(_p1 + 8);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public DoubleBuffer storeCM3x3Absolute(Double2x3 self, int index, DoubleBuffer buf) {
            buf.put(index, self.m00);
            buf.put(index + 1, self.m10);
            buf.put(index + 2, 0.0);
            buf.put(index + 3, self.m01);
            buf.put(index + 4, self.m11);
            buf.put(index + 5, 0.0);
            buf.put(index + 6, self.m02);
            buf.put(index + 7, self.m12);
            buf.put(index + 8, 1.0);
            return buf;
        }

        public ByteBuffer storeCM3x3Absolute(Double2x3 self, int index, ByteBuffer buf) {
            buf.putDouble(index, self.m00);
            buf.putDouble(index + 8, self.m10);
            buf.putDouble(index + 16, 0.0);
            buf.putDouble(index + 24, self.m01);
            buf.putDouble(index + 32, self.m11);
            buf.putDouble(index + 40, 0.0);
            buf.putDouble(index + 48, self.m02);
            buf.putDouble(index + 56, self.m12);
            buf.putDouble(index + 64, 1.0);
            return buf;
        }

        public FloatBuffer storeCM3x3Absolute(Double2x3 self, int index, FloatBuffer buf) {
            buf.put(index, (float) self.m00);
            buf.put(index + 1, (float) self.m10);
            buf.put(index + 2, 0.0f);
            buf.put(index + 3, (float) self.m01);
            buf.put(index + 4, (float) self.m11);
            buf.put(index + 5, 0.0f);
            buf.put(index + 6, (float) self.m02);
            buf.put(index + 7, (float) self.m12);
            buf.put(index + 8, 1.0f);
            return buf;
        }

        public ByteBuffer storeCM3x3FloatAbsolute(Double2x3 self, int index, ByteBuffer buf) {
            buf.putFloat(index, (float) self.m00);
            buf.putFloat(index + 4, (float) self.m10);
            buf.putFloat(index + 8, 0.0f);
            buf.putFloat(index + 12, (float) self.m01);
            buf.putFloat(index + 16, (float) self.m11);
            buf.putFloat(index + 20, 0.0f);
            buf.putFloat(index + 24, (float) self.m02);
            buf.putFloat(index + 28, (float) self.m12);
            buf.putFloat(index + 32, 1.0f);
            return buf;
        }

        public DoubleBuffer storeRM3x3Absolute(Double2x3 self, int index, DoubleBuffer buf) {
            buf.put(index, self.m00);
            buf.put(index + 1, self.m01);
            buf.put(index + 2, self.m02);
            buf.put(index + 3, self.m10);
            buf.put(index + 4, self.m11);
            buf.put(index + 5, self.m12);
            buf.put(index + 6, 0.0);
            buf.put(index + 7, 0.0);
            buf.put(index + 8, 1.0);
            return buf;
        }

        public ByteBuffer storeRM3x3Absolute(Double2x3 self, int index, ByteBuffer buf) {
            buf.putDouble(index, self.m00);
            buf.putDouble(index + 8, self.m01);
            buf.putDouble(index + 16, self.m02);
            buf.putDouble(index + 24, self.m10);
            buf.putDouble(index + 32, self.m11);
            buf.putDouble(index + 40, self.m12);
            buf.putDouble(index + 48, 0.0);
            buf.putDouble(index + 56, 0.0);
            buf.putDouble(index + 64, 1.0);
            return buf;
        }

        public FloatBuffer storeRM3x3Absolute(Double2x3 self, int index, FloatBuffer buf) {
            buf.put(index, (float) self.m00);
            buf.put(index + 1, (float) self.m01);
            buf.put(index + 2, (float) self.m02);
            buf.put(index + 3, (float) self.m10);
            buf.put(index + 4, (float) self.m11);
            buf.put(index + 5, (float) self.m12);
            buf.put(index + 6, 0.0f);
            buf.put(index + 7, 0.0f);
            buf.put(index + 8, 1.0f);
            return buf;
        }

        public ByteBuffer storeRM3x3FloatAbsolute(Double2x3 self, int index, ByteBuffer buf) {
            buf.putFloat(index, (float) self.m00);
            buf.putFloat(index + 4, (float) self.m01);
            buf.putFloat(index + 8, (float) self.m02);
            buf.putFloat(index + 12, (float) self.m10);
            buf.putFloat(index + 16, (float) self.m11);
            buf.putFloat(index + 20, (float) self.m12);
            buf.putFloat(index + 24, 0.0f);
            buf.putFloat(index + 28, 0.0f);
            buf.putFloat(index + 32, 1.0f);
            return buf;
        }

        public DoubleBuffer storeCM4x4Absolute(Double2x3 self, int index, DoubleBuffer buf) {
            buf.put(index, self.m00);
            buf.put(index + 1, self.m10);
            buf.put(index + 2, 0.0);
            buf.put(index + 3, 0.0);
            buf.put(index + 4, self.m01);
            buf.put(index + 5, self.m11);
            buf.put(index + 6, 0.0);
            buf.put(index + 7, 0.0);
            buf.put(index + 8, 0.0);
            buf.put(index + 9, 0.0);
            buf.put(index + 10, 1.0);
            buf.put(index + 11, 0.0);
            buf.put(index + 12, self.m02);
            buf.put(index + 13, self.m12);
            buf.put(index + 14, 0.0);
            buf.put(index + 15, 1.0);
            return buf;
        }

        public ByteBuffer storeCM4x4Absolute(Double2x3 self, int index, ByteBuffer buf) {
            buf.putDouble(index, self.m00);
            buf.putDouble(index + 8, self.m10);
            buf.putDouble(index + 16, 0.0);
            buf.putDouble(index + 24, 0.0);
            buf.putDouble(index + 32, self.m01);
            buf.putDouble(index + 40, self.m11);
            buf.putDouble(index + 48, 0.0);
            buf.putDouble(index + 56, 0.0);
            buf.putDouble(index + 64, 0.0);
            buf.putDouble(index + 72, 0.0);
            buf.putDouble(index + 80, 1.0);
            buf.putDouble(index + 88, 0.0);
            buf.putDouble(index + 96, self.m02);
            buf.putDouble(index + 104, self.m12);
            buf.putDouble(index + 112, 0.0);
            buf.putDouble(index + 120, 1.0);
            return buf;
        }

        public FloatBuffer storeCM4x4Absolute(Double2x3 self, int index, FloatBuffer buf) {
            buf.put(index, (float) self.m00);
            buf.put(index + 1, (float) self.m10);
            buf.put(index + 2, 0.0f);
            buf.put(index + 3, 0.0f);
            buf.put(index + 4, (float) self.m01);
            buf.put(index + 5, (float) self.m11);
            buf.put(index + 6, 0.0f);
            buf.put(index + 7, 0.0f);
            buf.put(index + 8, 0.0f);
            buf.put(index + 9, 0.0f);
            buf.put(index + 10, 1.0f);
            buf.put(index + 11, 0.0f);
            buf.put(index + 12, (float) self.m02);
            buf.put(index + 13, (float) self.m12);
            buf.put(index + 14, 0.0f);
            buf.put(index + 15, 1.0f);
            return buf;
        }

        public ByteBuffer storeCM4x4FloatAbsolute(Double2x3 self, int index, ByteBuffer buf) {
            buf.putFloat(index, (float) self.m00);
            buf.putFloat(index + 4, (float) self.m10);
            buf.putFloat(index + 8, 0.0f);
            buf.putFloat(index + 12, 0.0f);
            buf.putFloat(index + 16, (float) self.m01);
            buf.putFloat(index + 20, (float) self.m11);
            buf.putFloat(index + 24, 0.0f);
            buf.putFloat(index + 28, 0.0f);
            buf.putFloat(index + 32, 0.0f);
            buf.putFloat(index + 36, 0.0f);
            buf.putFloat(index + 40, 1.0f);
            buf.putFloat(index + 44, 0.0f);
            buf.putFloat(index + 48, (float) self.m02);
            buf.putFloat(index + 52, (float) self.m12);
            buf.putFloat(index + 56, 0.0f);
            buf.putFloat(index + 60, 1.0f);
            return buf;
        }

        public DoubleBuffer storeRM4x4Absolute(Double2x3 self, int index, DoubleBuffer buf) {
            buf.put(index, self.m00);
            buf.put(index + 1, self.m01);
            buf.put(index + 2, 0.0);
            buf.put(index + 3, self.m02);
            buf.put(index + 4, self.m10);
            buf.put(index + 5, self.m11);
            buf.put(index + 6, 0.0);
            buf.put(index + 7, self.m12);
            buf.put(index + 8, 0.0);
            buf.put(index + 9, 0.0);
            buf.put(index + 10, 1.0);
            buf.put(index + 11, 0.0);
            buf.put(index + 12, 0.0);
            buf.put(index + 13, 0.0);
            buf.put(index + 14, 0.0);
            buf.put(index + 15, 1.0);
            return buf;
        }

        public ByteBuffer storeRM4x4Absolute(Double2x3 self, int index, ByteBuffer buf) {
            buf.putDouble(index, self.m00);
            buf.putDouble(index + 8, self.m01);
            buf.putDouble(index + 16, 0.0);
            buf.putDouble(index + 24, self.m02);
            buf.putDouble(index + 32, self.m10);
            buf.putDouble(index + 40, self.m11);
            buf.putDouble(index + 48, 0.0);
            buf.putDouble(index + 56, self.m12);
            buf.putDouble(index + 64, 0.0);
            buf.putDouble(index + 72, 0.0);
            buf.putDouble(index + 80, 1.0);
            buf.putDouble(index + 88, 0.0);
            buf.putDouble(index + 96, 0.0);
            buf.putDouble(index + 104, 0.0);
            buf.putDouble(index + 112, 0.0);
            buf.putDouble(index + 120, 1.0);
            return buf;
        }

        public FloatBuffer storeRM4x4Absolute(Double2x3 self, int index, FloatBuffer buf) {
            buf.put(index, (float) self.m00);
            buf.put(index + 1, (float) self.m01);
            buf.put(index + 2, 0.0f);
            buf.put(index + 3, (float) self.m02);
            buf.put(index + 4, (float) self.m10);
            buf.put(index + 5, (float) self.m11);
            buf.put(index + 6, 0.0f);
            buf.put(index + 7, (float) self.m12);
            buf.put(index + 8, 0.0f);
            buf.put(index + 9, 0.0f);
            buf.put(index + 10, 1.0f);
            buf.put(index + 11, 0.0f);
            buf.put(index + 12, 0.0f);
            buf.put(index + 13, 0.0f);
            buf.put(index + 14, 0.0f);
            buf.put(index + 15, 1.0f);
            return buf;
        }

        public ByteBuffer storeRM4x4FloatAbsolute(Double2x3 self, int index, ByteBuffer buf) {
            buf.putFloat(index, (float) self.m00);
            buf.putFloat(index + 4, (float) self.m01);
            buf.putFloat(index + 8, 0.0f);
            buf.putFloat(index + 12, (float) self.m02);
            buf.putFloat(index + 16, (float) self.m10);
            buf.putFloat(index + 20, (float) self.m11);
            buf.putFloat(index + 24, 0.0f);
            buf.putFloat(index + 28, (float) self.m12);
            buf.putFloat(index + 32, 0.0f);
            buf.putFloat(index + 36, 0.0f);
            buf.putFloat(index + 40, 1.0f);
            buf.putFloat(index + 44, 0.0f);
            buf.putFloat(index + 48, 0.0f);
            buf.putFloat(index + 52, 0.0f);
            buf.putFloat(index + 56, 0.0f);
            buf.putFloat(index + 60, 1.0f);
            return buf;
        }
    }

    private static final class Double2x3BbOpsUnsafe extends Double2x3BbOps {
        private static final Double2x3BbOpsApi API = new Double2x3BbOpsApi();
        private static final Double2x3RawOpsUnsafe RAW = new Double2x3RawOpsUnsafe();

        public DoubleBuffer storeCMAbsolute(Double2x3 self, int index, DoubleBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return API.storeCMAbsolute(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 8L;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8L, self.m10);
            _U.putDouble(address + 16L, self.m01);
            _U.putDouble(address + 24L, self.m11);
            _U.putDouble(address + 32L, self.m02);
            _U.putDouble(address + 40L, self.m12);
            return buf;
        }

        public Double2x3 loadCMAbsolute(int index, DoubleBuffer buf) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return API.loadCMAbsolute(index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 8L;
            double _c0 = _U.getDouble(address);
            double _c3 = _U.getDouble(address + 8L);
            double _c1 = _U.getDouble(address + 16L);
            double _c4 = _U.getDouble(address + 24L);
            double _c2 = _U.getDouble(address + 32L);
            double _c5 = _U.getDouble(address + 40L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public ByteBuffer storeCMAbsolute(Double2x3 self, int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return storeCMAbsoluteElse(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8L, self.m10);
            _U.putDouble(address + 16L, self.m01);
            _U.putDouble(address + 24L, self.m11);
            _U.putDouble(address + 32L, self.m02);
            _U.putDouble(address + 40L, self.m12);
            return buf;
        }

        private static ByteBuffer storeCMAbsoluteElse(Double2x3 self, int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.storeCMAbsolute(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            _U.putDouble(bytes, address, self.m00);
            _U.putDouble(bytes, address + 8L, self.m10);
            _U.putDouble(bytes, address + 16L, self.m01);
            _U.putDouble(bytes, address + 24L, self.m11);
            _U.putDouble(bytes, address + 32L, self.m02);
            _U.putDouble(bytes, address + 40L, self.m12);
            return buf;
        }

        public Double2x3 loadCMAbsolute(int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return loadCMAbsoluteElse(index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            double _c0 = _U.getDouble(address);
            double _c3 = _U.getDouble(address + 8L);
            double _c1 = _U.getDouble(address + 16L);
            double _c4 = _U.getDouble(address + 24L);
            double _c2 = _U.getDouble(address + 32L);
            double _c5 = _U.getDouble(address + 40L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        private static Double2x3 loadCMAbsoluteElse(int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.loadCMAbsolute(index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            double _c0 = _U.getDouble(bytes, address);
            double _c3 = _U.getDouble(bytes, address + 8L);
            double _c1 = _U.getDouble(bytes, address + 16L);
            double _c4 = _U.getDouble(bytes, address + 24L);
            double _c2 = _U.getDouble(bytes, address + 32L);
            double _c5 = _U.getDouble(bytes, address + 40L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public FloatBuffer storeCMAbsolute(Double2x3 self, int index, FloatBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return API.storeCMAbsolute(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 4L;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4L, (float) self.m10);
            _U.putFloat(address + 8L, (float) self.m01);
            _U.putFloat(address + 12L, (float) self.m11);
            _U.putFloat(address + 16L, (float) self.m02);
            _U.putFloat(address + 20L, (float) self.m12);
            return buf;
        }

        public Double2x3 loadCMAbsolute(int index, FloatBuffer buf) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return API.loadCMAbsolute(index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 4L;
            double _c0 = _U.getFloat(address);
            double _c3 = _U.getFloat(address + 4L);
            double _c1 = _U.getFloat(address + 8L);
            double _c4 = _U.getFloat(address + 12L);
            double _c2 = _U.getFloat(address + 16L);
            double _c5 = _U.getFloat(address + 20L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public ByteBuffer storeCMFloatAbsolute(Double2x3 self, int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return storeCMFloatAbsoluteElse(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4L, (float) self.m10);
            _U.putFloat(address + 8L, (float) self.m01);
            _U.putFloat(address + 12L, (float) self.m11);
            _U.putFloat(address + 16L, (float) self.m02);
            _U.putFloat(address + 20L, (float) self.m12);
            return buf;
        }

        private static ByteBuffer storeCMFloatAbsoluteElse(Double2x3 self, int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.storeCMFloatAbsolute(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            _U.putFloat(bytes, address, (float) self.m00);
            _U.putFloat(bytes, address + 4L, (float) self.m10);
            _U.putFloat(bytes, address + 8L, (float) self.m01);
            _U.putFloat(bytes, address + 12L, (float) self.m11);
            _U.putFloat(bytes, address + 16L, (float) self.m02);
            _U.putFloat(bytes, address + 20L, (float) self.m12);
            return buf;
        }

        public Double2x3 loadCMFloatAbsolute(int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return loadCMFloatAbsoluteElse(index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            double _c0 = _U.getFloat(address);
            double _c3 = _U.getFloat(address + 4L);
            double _c1 = _U.getFloat(address + 8L);
            double _c4 = _U.getFloat(address + 12L);
            double _c2 = _U.getFloat(address + 16L);
            double _c5 = _U.getFloat(address + 20L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        private static Double2x3 loadCMFloatAbsoluteElse(int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.loadCMFloatAbsolute(index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            double _c0 = _U.getFloat(bytes, address);
            double _c3 = _U.getFloat(bytes, address + 4L);
            double _c1 = _U.getFloat(bytes, address + 8L);
            double _c4 = _U.getFloat(bytes, address + 12L);
            double _c2 = _U.getFloat(bytes, address + 16L);
            double _c5 = _U.getFloat(bytes, address + 20L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public DoubleBuffer storeRMAbsolute(Double2x3 self, int index, DoubleBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return API.storeRMAbsolute(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 8L;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8L, self.m01);
            _U.putDouble(address + 16L, self.m02);
            _U.putDouble(address + 24L, self.m10);
            _U.putDouble(address + 32L, self.m11);
            _U.putDouble(address + 40L, self.m12);
            return buf;
        }

        public Double2x3 loadRMAbsolute(int index, DoubleBuffer buf) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return API.loadRMAbsolute(index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 8L;
            double _c0 = _U.getDouble(address);
            double _c1 = _U.getDouble(address + 8L);
            double _c2 = _U.getDouble(address + 16L);
            double _c3 = _U.getDouble(address + 24L);
            double _c4 = _U.getDouble(address + 32L);
            double _c5 = _U.getDouble(address + 40L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public ByteBuffer storeRMAbsolute(Double2x3 self, int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return storeRMAbsoluteElse(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8L, self.m01);
            _U.putDouble(address + 16L, self.m02);
            _U.putDouble(address + 24L, self.m10);
            _U.putDouble(address + 32L, self.m11);
            _U.putDouble(address + 40L, self.m12);
            return buf;
        }

        private static ByteBuffer storeRMAbsoluteElse(Double2x3 self, int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.storeRMAbsolute(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            _U.putDouble(bytes, address, self.m00);
            _U.putDouble(bytes, address + 8L, self.m01);
            _U.putDouble(bytes, address + 16L, self.m02);
            _U.putDouble(bytes, address + 24L, self.m10);
            _U.putDouble(bytes, address + 32L, self.m11);
            _U.putDouble(bytes, address + 40L, self.m12);
            return buf;
        }

        public Double2x3 loadRMAbsolute(int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return loadRMAbsoluteElse(index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            double _c0 = _U.getDouble(address);
            double _c1 = _U.getDouble(address + 8L);
            double _c2 = _U.getDouble(address + 16L);
            double _c3 = _U.getDouble(address + 24L);
            double _c4 = _U.getDouble(address + 32L);
            double _c5 = _U.getDouble(address + 40L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        private static Double2x3 loadRMAbsoluteElse(int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.loadRMAbsolute(index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            double _c0 = _U.getDouble(bytes, address);
            double _c1 = _U.getDouble(bytes, address + 8L);
            double _c2 = _U.getDouble(bytes, address + 16L);
            double _c3 = _U.getDouble(bytes, address + 24L);
            double _c4 = _U.getDouble(bytes, address + 32L);
            double _c5 = _U.getDouble(bytes, address + 40L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public FloatBuffer storeRMAbsolute(Double2x3 self, int index, FloatBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return API.storeRMAbsolute(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 4L;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4L, (float) self.m01);
            _U.putFloat(address + 8L, (float) self.m02);
            _U.putFloat(address + 12L, (float) self.m10);
            _U.putFloat(address + 16L, (float) self.m11);
            _U.putFloat(address + 20L, (float) self.m12);
            return buf;
        }

        public Double2x3 loadRMAbsolute(int index, FloatBuffer buf) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return API.loadRMAbsolute(index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 4L;
            double _c0 = _U.getFloat(address);
            double _c1 = _U.getFloat(address + 4L);
            double _c2 = _U.getFloat(address + 8L);
            double _c3 = _U.getFloat(address + 12L);
            double _c4 = _U.getFloat(address + 16L);
            double _c5 = _U.getFloat(address + 20L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public ByteBuffer storeRMFloatAbsolute(Double2x3 self, int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return storeRMFloatAbsoluteElse(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4L, (float) self.m01);
            _U.putFloat(address + 8L, (float) self.m02);
            _U.putFloat(address + 12L, (float) self.m10);
            _U.putFloat(address + 16L, (float) self.m11);
            _U.putFloat(address + 20L, (float) self.m12);
            return buf;
        }

        private static ByteBuffer storeRMFloatAbsoluteElse(Double2x3 self, int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.storeRMFloatAbsolute(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            _U.putFloat(bytes, address, (float) self.m00);
            _U.putFloat(bytes, address + 4L, (float) self.m01);
            _U.putFloat(bytes, address + 8L, (float) self.m02);
            _U.putFloat(bytes, address + 12L, (float) self.m10);
            _U.putFloat(bytes, address + 16L, (float) self.m11);
            _U.putFloat(bytes, address + 20L, (float) self.m12);
            return buf;
        }

        public Double2x3 loadRMFloatAbsolute(int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return loadRMFloatAbsoluteElse(index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            double _c0 = _U.getFloat(address);
            double _c1 = _U.getFloat(address + 4L);
            double _c2 = _U.getFloat(address + 8L);
            double _c3 = _U.getFloat(address + 12L);
            double _c4 = _U.getFloat(address + 16L);
            double _c5 = _U.getFloat(address + 20L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        private static Double2x3 loadRMFloatAbsoluteElse(int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.loadRMFloatAbsolute(index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            double _c0 = _U.getFloat(bytes, address);
            double _c1 = _U.getFloat(bytes, address + 4L);
            double _c2 = _U.getFloat(bytes, address + 8L);
            double _c3 = _U.getFloat(bytes, address + 12L);
            double _c4 = _U.getFloat(bytes, address + 16L);
            double _c5 = _U.getFloat(bytes, address + 20L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public DoubleBuffer storeCMAbsolute(Double2x3 self, int index, DoubleBuffer buf, int stride) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return API.storeCMAbsolute(self, index, buf, stride);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 8L;
            long _ps = stride * 8L;
            long _p1 = address + _ps;
            long _p2 = _p1 + _ps;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8, self.m10);
            _U.putDouble(_p1, self.m01);
            _U.putDouble(_p1 + 8, self.m11);
            _U.putDouble(_p2, self.m02);
            _U.putDouble(_p2 + 8, self.m12);
            return buf;
        }

        public Double2x3 loadCMAbsolute(int index, DoubleBuffer buf, int stride) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return API.loadCMAbsolute(index, buf, stride);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 8L;
            long _ps = stride * 8L;
            long _p1 = address + _ps;
            long _p2 = _p1 + _ps;
            double _c0 = _U.getDouble(address);
            double _c3 = _U.getDouble(address + 8);
            double _c1 = _U.getDouble(_p1);
            double _c4 = _U.getDouble(_p1 + 8);
            double _c2 = _U.getDouble(_p2);
            double _c5 = _U.getDouble(_p2 + 8);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public ByteBuffer storeCMAbsolute(Double2x3 self, int index, ByteBuffer buf, int stride) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return storeCMAbsoluteElse(self, index, buf, stride);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            long _ps = stride * 8L;
            long _p1 = address + _ps;
            long _p2 = _p1 + _ps;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8, self.m10);
            _U.putDouble(_p1, self.m01);
            _U.putDouble(_p1 + 8, self.m11);
            _U.putDouble(_p2, self.m02);
            _U.putDouble(_p2 + 8, self.m12);
            return buf;
        }

        private static ByteBuffer storeCMAbsoluteElse(Double2x3 self, int index, ByteBuffer buf, int stride) {
            byte[] bytes = buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.storeCMAbsolute(self, index, buf, stride);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            long _ps = stride * 8L;
            long _p1 = address + _ps;
            long _p2 = _p1 + _ps;
            _U.putDouble(bytes, address, self.m00);
            _U.putDouble(bytes, address + 8, self.m10);
            _U.putDouble(bytes, _p1, self.m01);
            _U.putDouble(bytes, _p1 + 8, self.m11);
            _U.putDouble(bytes, _p2, self.m02);
            _U.putDouble(bytes, _p2 + 8, self.m12);
            return buf;
        }

        public Double2x3 loadCMAbsolute(int index, ByteBuffer buf, int stride) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return loadCMAbsoluteElse(index, buf, stride);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            long _ps = stride * 8L;
            long _p1 = address + _ps;
            long _p2 = _p1 + _ps;
            double _c0 = _U.getDouble(address);
            double _c3 = _U.getDouble(address + 8);
            double _c1 = _U.getDouble(_p1);
            double _c4 = _U.getDouble(_p1 + 8);
            double _c2 = _U.getDouble(_p2);
            double _c5 = _U.getDouble(_p2 + 8);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        private static Double2x3 loadCMAbsoluteElse(int index, ByteBuffer buf, int stride) {
            byte[] bytes = buf.isDirect() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.loadCMAbsolute(index, buf, stride);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            long _ps = stride * 8L;
            long _p1 = address + _ps;
            long _p2 = _p1 + _ps;
            double _c0 = _U.getDouble(bytes, address);
            double _c3 = _U.getDouble(bytes, address + 8);
            double _c1 = _U.getDouble(bytes, _p1);
            double _c4 = _U.getDouble(bytes, _p1 + 8);
            double _c2 = _U.getDouble(bytes, _p2);
            double _c5 = _U.getDouble(bytes, _p2 + 8);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public FloatBuffer storeCMAbsolute(Double2x3 self, int index, FloatBuffer buf, int stride) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return API.storeCMAbsolute(self, index, buf, stride);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 4L;
            long _ps = stride * 4L;
            long _p1 = address + _ps;
            long _p2 = _p1 + _ps;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4, (float) self.m10);
            _U.putFloat(_p1, (float) self.m01);
            _U.putFloat(_p1 + 4, (float) self.m11);
            _U.putFloat(_p2, (float) self.m02);
            _U.putFloat(_p2 + 4, (float) self.m12);
            return buf;
        }

        public Double2x3 loadCMAbsolute(int index, FloatBuffer buf, int stride) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return API.loadCMAbsolute(index, buf, stride);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 4L;
            long _ps = stride * 4L;
            long _p1 = address + _ps;
            long _p2 = _p1 + _ps;
            double _c0 = _U.getFloat(address);
            double _c3 = _U.getFloat(address + 4);
            double _c1 = _U.getFloat(_p1);
            double _c4 = _U.getFloat(_p1 + 4);
            double _c2 = _U.getFloat(_p2);
            double _c5 = _U.getFloat(_p2 + 4);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public ByteBuffer storeCMFloatAbsolute(Double2x3 self, int index, ByteBuffer buf, int stride) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return storeCMFloatAbsoluteElse(self, index, buf, stride);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            long _ps = stride * 4L;
            long _p1 = address + _ps;
            long _p2 = _p1 + _ps;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4, (float) self.m10);
            _U.putFloat(_p1, (float) self.m01);
            _U.putFloat(_p1 + 4, (float) self.m11);
            _U.putFloat(_p2, (float) self.m02);
            _U.putFloat(_p2 + 4, (float) self.m12);
            return buf;
        }

        private static ByteBuffer storeCMFloatAbsoluteElse(Double2x3 self, int index, ByteBuffer buf, int stride) {
            byte[] bytes = buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.storeCMFloatAbsolute(self, index, buf, stride);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            long _ps = stride * 4L;
            long _p1 = address + _ps;
            long _p2 = _p1 + _ps;
            _U.putFloat(bytes, address, (float) self.m00);
            _U.putFloat(bytes, address + 4, (float) self.m10);
            _U.putFloat(bytes, _p1, (float) self.m01);
            _U.putFloat(bytes, _p1 + 4, (float) self.m11);
            _U.putFloat(bytes, _p2, (float) self.m02);
            _U.putFloat(bytes, _p2 + 4, (float) self.m12);
            return buf;
        }

        public Double2x3 loadCMFloatAbsolute(int index, ByteBuffer buf, int stride) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return loadCMFloatAbsoluteElse(index, buf, stride);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            long _ps = stride * 4L;
            long _p1 = address + _ps;
            long _p2 = _p1 + _ps;
            double _c0 = _U.getFloat(address);
            double _c3 = _U.getFloat(address + 4);
            double _c1 = _U.getFloat(_p1);
            double _c4 = _U.getFloat(_p1 + 4);
            double _c2 = _U.getFloat(_p2);
            double _c5 = _U.getFloat(_p2 + 4);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        private static Double2x3 loadCMFloatAbsoluteElse(int index, ByteBuffer buf, int stride) {
            byte[] bytes = buf.isDirect() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.loadCMFloatAbsolute(index, buf, stride);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            long _ps = stride * 4L;
            long _p1 = address + _ps;
            long _p2 = _p1 + _ps;
            double _c0 = _U.getFloat(bytes, address);
            double _c3 = _U.getFloat(bytes, address + 4);
            double _c1 = _U.getFloat(bytes, _p1);
            double _c4 = _U.getFloat(bytes, _p1 + 4);
            double _c2 = _U.getFloat(bytes, _p2);
            double _c5 = _U.getFloat(bytes, _p2 + 4);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public DoubleBuffer storeRMAbsolute(Double2x3 self, int index, DoubleBuffer buf, int stride) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return API.storeRMAbsolute(self, index, buf, stride);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 8L;
            long _ps = stride * 8L;
            long _p1 = address + _ps;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8, self.m01);
            _U.putDouble(address + 16, self.m02);
            _U.putDouble(_p1, self.m10);
            _U.putDouble(_p1 + 8, self.m11);
            _U.putDouble(_p1 + 16, self.m12);
            return buf;
        }

        public Double2x3 loadRMAbsolute(int index, DoubleBuffer buf, int stride) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return API.loadRMAbsolute(index, buf, stride);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 8L;
            long _ps = stride * 8L;
            long _p1 = address + _ps;
            double _c0 = _U.getDouble(address);
            double _c1 = _U.getDouble(address + 8);
            double _c2 = _U.getDouble(address + 16);
            double _c3 = _U.getDouble(_p1);
            double _c4 = _U.getDouble(_p1 + 8);
            double _c5 = _U.getDouble(_p1 + 16);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public ByteBuffer storeRMAbsolute(Double2x3 self, int index, ByteBuffer buf, int stride) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return storeRMAbsoluteElse(self, index, buf, stride);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            long _ps = stride * 8L;
            long _p1 = address + _ps;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8, self.m01);
            _U.putDouble(address + 16, self.m02);
            _U.putDouble(_p1, self.m10);
            _U.putDouble(_p1 + 8, self.m11);
            _U.putDouble(_p1 + 16, self.m12);
            return buf;
        }

        private static ByteBuffer storeRMAbsoluteElse(Double2x3 self, int index, ByteBuffer buf, int stride) {
            byte[] bytes = buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.storeRMAbsolute(self, index, buf, stride);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            long _ps = stride * 8L;
            long _p1 = address + _ps;
            _U.putDouble(bytes, address, self.m00);
            _U.putDouble(bytes, address + 8, self.m01);
            _U.putDouble(bytes, address + 16, self.m02);
            _U.putDouble(bytes, _p1, self.m10);
            _U.putDouble(bytes, _p1 + 8, self.m11);
            _U.putDouble(bytes, _p1 + 16, self.m12);
            return buf;
        }

        public Double2x3 loadRMAbsolute(int index, ByteBuffer buf, int stride) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return loadRMAbsoluteElse(index, buf, stride);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            long _ps = stride * 8L;
            long _p1 = address + _ps;
            double _c0 = _U.getDouble(address);
            double _c1 = _U.getDouble(address + 8);
            double _c2 = _U.getDouble(address + 16);
            double _c3 = _U.getDouble(_p1);
            double _c4 = _U.getDouble(_p1 + 8);
            double _c5 = _U.getDouble(_p1 + 16);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        private static Double2x3 loadRMAbsoluteElse(int index, ByteBuffer buf, int stride) {
            byte[] bytes = buf.isDirect() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.loadRMAbsolute(index, buf, stride);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            long _ps = stride * 8L;
            long _p1 = address + _ps;
            double _c0 = _U.getDouble(bytes, address);
            double _c1 = _U.getDouble(bytes, address + 8);
            double _c2 = _U.getDouble(bytes, address + 16);
            double _c3 = _U.getDouble(bytes, _p1);
            double _c4 = _U.getDouble(bytes, _p1 + 8);
            double _c5 = _U.getDouble(bytes, _p1 + 16);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public FloatBuffer storeRMAbsolute(Double2x3 self, int index, FloatBuffer buf, int stride) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return API.storeRMAbsolute(self, index, buf, stride);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 4L;
            long _ps = stride * 4L;
            long _p1 = address + _ps;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4, (float) self.m01);
            _U.putFloat(address + 8, (float) self.m02);
            _U.putFloat(_p1, (float) self.m10);
            _U.putFloat(_p1 + 4, (float) self.m11);
            _U.putFloat(_p1 + 8, (float) self.m12);
            return buf;
        }

        public Double2x3 loadRMAbsolute(int index, FloatBuffer buf, int stride) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return API.loadRMAbsolute(index, buf, stride);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 4L;
            long _ps = stride * 4L;
            long _p1 = address + _ps;
            double _c0 = _U.getFloat(address);
            double _c1 = _U.getFloat(address + 4);
            double _c2 = _U.getFloat(address + 8);
            double _c3 = _U.getFloat(_p1);
            double _c4 = _U.getFloat(_p1 + 4);
            double _c5 = _U.getFloat(_p1 + 8);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public ByteBuffer storeRMFloatAbsolute(Double2x3 self, int index, ByteBuffer buf, int stride) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return storeRMFloatAbsoluteElse(self, index, buf, stride);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            long _ps = stride * 4L;
            long _p1 = address + _ps;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4, (float) self.m01);
            _U.putFloat(address + 8, (float) self.m02);
            _U.putFloat(_p1, (float) self.m10);
            _U.putFloat(_p1 + 4, (float) self.m11);
            _U.putFloat(_p1 + 8, (float) self.m12);
            return buf;
        }

        private static ByteBuffer storeRMFloatAbsoluteElse(Double2x3 self, int index, ByteBuffer buf, int stride) {
            byte[] bytes = buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.storeRMFloatAbsolute(self, index, buf, stride);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            long _ps = stride * 4L;
            long _p1 = address + _ps;
            _U.putFloat(bytes, address, (float) self.m00);
            _U.putFloat(bytes, address + 4, (float) self.m01);
            _U.putFloat(bytes, address + 8, (float) self.m02);
            _U.putFloat(bytes, _p1, (float) self.m10);
            _U.putFloat(bytes, _p1 + 4, (float) self.m11);
            _U.putFloat(bytes, _p1 + 8, (float) self.m12);
            return buf;
        }

        public Double2x3 loadRMFloatAbsolute(int index, ByteBuffer buf, int stride) {
            if (!buf.isDirect() || buf.order() != ByteOrder.nativeOrder()) return loadRMFloatAbsoluteElse(index, buf, stride);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            long _ps = stride * 4L;
            long _p1 = address + _ps;
            double _c0 = _U.getFloat(address);
            double _c1 = _U.getFloat(address + 4);
            double _c2 = _U.getFloat(address + 8);
            double _c3 = _U.getFloat(_p1);
            double _c4 = _U.getFloat(_p1 + 4);
            double _c5 = _U.getFloat(_p1 + 8);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        private static Double2x3 loadRMFloatAbsoluteElse(int index, ByteBuffer buf, int stride) {
            byte[] bytes = buf.isDirect() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.loadRMFloatAbsolute(index, buf, stride);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            long _ps = stride * 4L;
            long _p1 = address + _ps;
            double _c0 = _U.getFloat(bytes, address);
            double _c1 = _U.getFloat(bytes, address + 4);
            double _c2 = _U.getFloat(bytes, address + 8);
            double _c3 = _U.getFloat(bytes, _p1);
            double _c4 = _U.getFloat(bytes, _p1 + 4);
            double _c5 = _U.getFloat(bytes, _p1 + 8);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public DoubleBuffer storeCM3x3Absolute(Double2x3 self, int index, DoubleBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return API.storeCM3x3Absolute(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 8L;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8L, self.m10);
            _U.putDouble(address + 16L, 0.0);
            _U.putDouble(address + 24L, self.m01);
            _U.putDouble(address + 32L, self.m11);
            _U.putDouble(address + 40L, 0.0);
            _U.putDouble(address + 48L, self.m02);
            _U.putDouble(address + 56L, self.m12);
            _U.putDouble(address + 64L, 1.0);
            return buf;
        }

        public ByteBuffer storeCM3x3Absolute(Double2x3 self, int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return storeCM3x3AbsoluteElse(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8L, self.m10);
            _U.putDouble(address + 16L, 0.0);
            _U.putDouble(address + 24L, self.m01);
            _U.putDouble(address + 32L, self.m11);
            _U.putDouble(address + 40L, 0.0);
            _U.putDouble(address + 48L, self.m02);
            _U.putDouble(address + 56L, self.m12);
            _U.putDouble(address + 64L, 1.0);
            return buf;
        }

        private static ByteBuffer storeCM3x3AbsoluteElse(Double2x3 self, int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.storeCM3x3Absolute(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            _U.putDouble(bytes, address, self.m00);
            _U.putDouble(bytes, address + 8L, self.m10);
            _U.putDouble(bytes, address + 16L, 0.0);
            _U.putDouble(bytes, address + 24L, self.m01);
            _U.putDouble(bytes, address + 32L, self.m11);
            _U.putDouble(bytes, address + 40L, 0.0);
            _U.putDouble(bytes, address + 48L, self.m02);
            _U.putDouble(bytes, address + 56L, self.m12);
            _U.putDouble(bytes, address + 64L, 1.0);
            return buf;
        }

        public FloatBuffer storeCM3x3Absolute(Double2x3 self, int index, FloatBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return API.storeCM3x3Absolute(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 4L;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4L, (float) self.m10);
            _U.putFloat(address + 8L, 0.0f);
            _U.putFloat(address + 12L, (float) self.m01);
            _U.putFloat(address + 16L, (float) self.m11);
            _U.putFloat(address + 20L, 0.0f);
            _U.putFloat(address + 24L, (float) self.m02);
            _U.putFloat(address + 28L, (float) self.m12);
            _U.putFloat(address + 32L, 1.0f);
            return buf;
        }

        public ByteBuffer storeCM3x3FloatAbsolute(Double2x3 self, int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return storeCM3x3FloatAbsoluteElse(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4L, (float) self.m10);
            _U.putFloat(address + 8L, 0.0f);
            _U.putFloat(address + 12L, (float) self.m01);
            _U.putFloat(address + 16L, (float) self.m11);
            _U.putFloat(address + 20L, 0.0f);
            _U.putFloat(address + 24L, (float) self.m02);
            _U.putFloat(address + 28L, (float) self.m12);
            _U.putFloat(address + 32L, 1.0f);
            return buf;
        }

        private static ByteBuffer storeCM3x3FloatAbsoluteElse(Double2x3 self, int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.storeCM3x3FloatAbsolute(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            _U.putFloat(bytes, address, (float) self.m00);
            _U.putFloat(bytes, address + 4L, (float) self.m10);
            _U.putFloat(bytes, address + 8L, 0.0f);
            _U.putFloat(bytes, address + 12L, (float) self.m01);
            _U.putFloat(bytes, address + 16L, (float) self.m11);
            _U.putFloat(bytes, address + 20L, 0.0f);
            _U.putFloat(bytes, address + 24L, (float) self.m02);
            _U.putFloat(bytes, address + 28L, (float) self.m12);
            _U.putFloat(bytes, address + 32L, 1.0f);
            return buf;
        }

        public DoubleBuffer storeRM3x3Absolute(Double2x3 self, int index, DoubleBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return API.storeRM3x3Absolute(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 8L;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8L, self.m01);
            _U.putDouble(address + 16L, self.m02);
            _U.putDouble(address + 24L, self.m10);
            _U.putDouble(address + 32L, self.m11);
            _U.putDouble(address + 40L, self.m12);
            _U.putDouble(address + 48L, 0.0);
            _U.putDouble(address + 56L, 0.0);
            _U.putDouble(address + 64L, 1.0);
            return buf;
        }

        public ByteBuffer storeRM3x3Absolute(Double2x3 self, int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return storeRM3x3AbsoluteElse(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8L, self.m01);
            _U.putDouble(address + 16L, self.m02);
            _U.putDouble(address + 24L, self.m10);
            _U.putDouble(address + 32L, self.m11);
            _U.putDouble(address + 40L, self.m12);
            _U.putDouble(address + 48L, 0.0);
            _U.putDouble(address + 56L, 0.0);
            _U.putDouble(address + 64L, 1.0);
            return buf;
        }

        private static ByteBuffer storeRM3x3AbsoluteElse(Double2x3 self, int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.storeRM3x3Absolute(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            _U.putDouble(bytes, address, self.m00);
            _U.putDouble(bytes, address + 8L, self.m01);
            _U.putDouble(bytes, address + 16L, self.m02);
            _U.putDouble(bytes, address + 24L, self.m10);
            _U.putDouble(bytes, address + 32L, self.m11);
            _U.putDouble(bytes, address + 40L, self.m12);
            _U.putDouble(bytes, address + 48L, 0.0);
            _U.putDouble(bytes, address + 56L, 0.0);
            _U.putDouble(bytes, address + 64L, 1.0);
            return buf;
        }

        public FloatBuffer storeRM3x3Absolute(Double2x3 self, int index, FloatBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return API.storeRM3x3Absolute(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 4L;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4L, (float) self.m01);
            _U.putFloat(address + 8L, (float) self.m02);
            _U.putFloat(address + 12L, (float) self.m10);
            _U.putFloat(address + 16L, (float) self.m11);
            _U.putFloat(address + 20L, (float) self.m12);
            _U.putFloat(address + 24L, 0.0f);
            _U.putFloat(address + 28L, 0.0f);
            _U.putFloat(address + 32L, 1.0f);
            return buf;
        }

        public ByteBuffer storeRM3x3FloatAbsolute(Double2x3 self, int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return storeRM3x3FloatAbsoluteElse(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4L, (float) self.m01);
            _U.putFloat(address + 8L, (float) self.m02);
            _U.putFloat(address + 12L, (float) self.m10);
            _U.putFloat(address + 16L, (float) self.m11);
            _U.putFloat(address + 20L, (float) self.m12);
            _U.putFloat(address + 24L, 0.0f);
            _U.putFloat(address + 28L, 0.0f);
            _U.putFloat(address + 32L, 1.0f);
            return buf;
        }

        private static ByteBuffer storeRM3x3FloatAbsoluteElse(Double2x3 self, int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.storeRM3x3FloatAbsolute(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            _U.putFloat(bytes, address, (float) self.m00);
            _U.putFloat(bytes, address + 4L, (float) self.m01);
            _U.putFloat(bytes, address + 8L, (float) self.m02);
            _U.putFloat(bytes, address + 12L, (float) self.m10);
            _U.putFloat(bytes, address + 16L, (float) self.m11);
            _U.putFloat(bytes, address + 20L, (float) self.m12);
            _U.putFloat(bytes, address + 24L, 0.0f);
            _U.putFloat(bytes, address + 28L, 0.0f);
            _U.putFloat(bytes, address + 32L, 1.0f);
            return buf;
        }

        public DoubleBuffer storeCM4x4Absolute(Double2x3 self, int index, DoubleBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return API.storeCM4x4Absolute(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 8L;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8L, self.m10);
            _U.putDouble(address + 16L, 0.0);
            _U.putDouble(address + 24L, 0.0);
            _U.putDouble(address + 32L, self.m01);
            _U.putDouble(address + 40L, self.m11);
            _U.putDouble(address + 48L, 0.0);
            _U.putDouble(address + 56L, 0.0);
            _U.putDouble(address + 64L, 0.0);
            _U.putDouble(address + 72L, 0.0);
            _U.putDouble(address + 80L, 1.0);
            _U.putDouble(address + 88L, 0.0);
            _U.putDouble(address + 96L, self.m02);
            _U.putDouble(address + 104L, self.m12);
            _U.putDouble(address + 112L, 0.0);
            _U.putDouble(address + 120L, 1.0);
            return buf;
        }

        public ByteBuffer storeCM4x4Absolute(Double2x3 self, int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return storeCM4x4AbsoluteElse(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8L, self.m10);
            _U.putDouble(address + 16L, 0.0);
            _U.putDouble(address + 24L, 0.0);
            _U.putDouble(address + 32L, self.m01);
            _U.putDouble(address + 40L, self.m11);
            _U.putDouble(address + 48L, 0.0);
            _U.putDouble(address + 56L, 0.0);
            _U.putDouble(address + 64L, 0.0);
            _U.putDouble(address + 72L, 0.0);
            _U.putDouble(address + 80L, 1.0);
            _U.putDouble(address + 88L, 0.0);
            _U.putDouble(address + 96L, self.m02);
            _U.putDouble(address + 104L, self.m12);
            _U.putDouble(address + 112L, 0.0);
            _U.putDouble(address + 120L, 1.0);
            return buf;
        }

        private static ByteBuffer storeCM4x4AbsoluteElse(Double2x3 self, int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.storeCM4x4Absolute(self, index, buf);
            RAW.storeCM4x4Heap(self, bytes, U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index);
            return buf;
        }

        public FloatBuffer storeCM4x4Absolute(Double2x3 self, int index, FloatBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return API.storeCM4x4Absolute(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 4L;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4L, (float) self.m10);
            _U.putFloat(address + 8L, 0.0f);
            _U.putFloat(address + 12L, 0.0f);
            _U.putFloat(address + 16L, (float) self.m01);
            _U.putFloat(address + 20L, (float) self.m11);
            _U.putFloat(address + 24L, 0.0f);
            _U.putFloat(address + 28L, 0.0f);
            _U.putFloat(address + 32L, 0.0f);
            _U.putFloat(address + 36L, 0.0f);
            _U.putFloat(address + 40L, 1.0f);
            _U.putFloat(address + 44L, 0.0f);
            _U.putFloat(address + 48L, (float) self.m02);
            _U.putFloat(address + 52L, (float) self.m12);
            _U.putFloat(address + 56L, 0.0f);
            _U.putFloat(address + 60L, 1.0f);
            return buf;
        }

        public ByteBuffer storeCM4x4FloatAbsolute(Double2x3 self, int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return storeCM4x4FloatAbsoluteElse(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4L, (float) self.m10);
            _U.putFloat(address + 8L, 0.0f);
            _U.putFloat(address + 12L, 0.0f);
            _U.putFloat(address + 16L, (float) self.m01);
            _U.putFloat(address + 20L, (float) self.m11);
            _U.putFloat(address + 24L, 0.0f);
            _U.putFloat(address + 28L, 0.0f);
            _U.putFloat(address + 32L, 0.0f);
            _U.putFloat(address + 36L, 0.0f);
            _U.putFloat(address + 40L, 1.0f);
            _U.putFloat(address + 44L, 0.0f);
            _U.putFloat(address + 48L, (float) self.m02);
            _U.putFloat(address + 52L, (float) self.m12);
            _U.putFloat(address + 56L, 0.0f);
            _U.putFloat(address + 60L, 1.0f);
            return buf;
        }

        private static ByteBuffer storeCM4x4FloatAbsoluteElse(Double2x3 self, int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.storeCM4x4FloatAbsolute(self, index, buf);
            RAW.storeCM4x4FloatHeap(self, bytes, U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index);
            return buf;
        }

        public DoubleBuffer storeRM4x4Absolute(Double2x3 self, int index, DoubleBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return API.storeRM4x4Absolute(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 8L;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8L, self.m01);
            _U.putDouble(address + 16L, 0.0);
            _U.putDouble(address + 24L, self.m02);
            _U.putDouble(address + 32L, self.m10);
            _U.putDouble(address + 40L, self.m11);
            _U.putDouble(address + 48L, 0.0);
            _U.putDouble(address + 56L, self.m12);
            _U.putDouble(address + 64L, 0.0);
            _U.putDouble(address + 72L, 0.0);
            _U.putDouble(address + 80L, 1.0);
            _U.putDouble(address + 88L, 0.0);
            _U.putDouble(address + 96L, 0.0);
            _U.putDouble(address + 104L, 0.0);
            _U.putDouble(address + 112L, 0.0);
            _U.putDouble(address + 120L, 1.0);
            return buf;
        }

        public ByteBuffer storeRM4x4Absolute(Double2x3 self, int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return storeRM4x4AbsoluteElse(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8L, self.m01);
            _U.putDouble(address + 16L, 0.0);
            _U.putDouble(address + 24L, self.m02);
            _U.putDouble(address + 32L, self.m10);
            _U.putDouble(address + 40L, self.m11);
            _U.putDouble(address + 48L, 0.0);
            _U.putDouble(address + 56L, self.m12);
            _U.putDouble(address + 64L, 0.0);
            _U.putDouble(address + 72L, 0.0);
            _U.putDouble(address + 80L, 1.0);
            _U.putDouble(address + 88L, 0.0);
            _U.putDouble(address + 96L, 0.0);
            _U.putDouble(address + 104L, 0.0);
            _U.putDouble(address + 112L, 0.0);
            _U.putDouble(address + 120L, 1.0);
            return buf;
        }

        private static ByteBuffer storeRM4x4AbsoluteElse(Double2x3 self, int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.storeRM4x4Absolute(self, index, buf);
            RAW.storeRM4x4Heap(self, bytes, U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index);
            return buf;
        }

        public FloatBuffer storeRM4x4Absolute(Double2x3 self, int index, FloatBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return API.storeRM4x4Absolute(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index * 4L;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4L, (float) self.m01);
            _U.putFloat(address + 8L, 0.0f);
            _U.putFloat(address + 12L, (float) self.m02);
            _U.putFloat(address + 16L, (float) self.m10);
            _U.putFloat(address + 20L, (float) self.m11);
            _U.putFloat(address + 24L, 0.0f);
            _U.putFloat(address + 28L, (float) self.m12);
            _U.putFloat(address + 32L, 0.0f);
            _U.putFloat(address + 36L, 0.0f);
            _U.putFloat(address + 40L, 1.0f);
            _U.putFloat(address + 44L, 0.0f);
            _U.putFloat(address + 48L, 0.0f);
            _U.putFloat(address + 52L, 0.0f);
            _U.putFloat(address + 56L, 0.0f);
            _U.putFloat(address + 60L, 1.0f);
            return buf;
        }

        public ByteBuffer storeRM4x4FloatAbsolute(Double2x3 self, int index, ByteBuffer buf) {
            if (!buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder()) return storeRM4x4FloatAbsoluteElse(self, index, buf);
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            long address = _U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4L, (float) self.m01);
            _U.putFloat(address + 8L, 0.0f);
            _U.putFloat(address + 12L, (float) self.m02);
            _U.putFloat(address + 16L, (float) self.m10);
            _U.putFloat(address + 20L, (float) self.m11);
            _U.putFloat(address + 24L, 0.0f);
            _U.putFloat(address + 28L, (float) self.m12);
            _U.putFloat(address + 32L, 0.0f);
            _U.putFloat(address + 36L, 0.0f);
            _U.putFloat(address + 40L, 1.0f);
            _U.putFloat(address + 44L, 0.0f);
            _U.putFloat(address + 48L, 0.0f);
            _U.putFloat(address + 52L, 0.0f);
            _U.putFloat(address + 56L, 0.0f);
            _U.putFloat(address + 60L, 1.0f);
            return buf;
        }

        private static ByteBuffer storeRM4x4FloatAbsoluteElse(Double2x3 self, int index, ByteBuffer buf) {
            byte[] bytes = buf.isDirect() || buf.isReadOnly() || buf.order() != ByteOrder.nativeOrder() ? null : UnsafeCopy.heapBytes(buf);
            if (bytes == null) return API.storeRM4x4FloatAbsolute(self, index, buf);
            RAW.storeRM4x4FloatHeap(self, bytes, U.getLong(buf, UnsafeCopy.BB_ADDRESS_OFFSET) + index);
            return buf;
        }
    }

    private abstract static class Double2x3RawOps {
        public abstract Double2x3 storeCMUnsafe(Double2x3 self, long address);
        public abstract Double2x3 loadCMUnsafe(long address);
        public abstract Double2x3 storeCMFloatUnsafe(Double2x3 self, long address);
        public abstract Double2x3 loadCMFloatUnsafe(long address);
        public abstract Double2x3 storeRMUnsafe(Double2x3 self, long address);
        public abstract Double2x3 loadRMUnsafe(long address);
        public abstract Double2x3 storeRMFloatUnsafe(Double2x3 self, long address);
        public abstract Double2x3 loadRMFloatUnsafe(long address);
        public abstract Double2x3 storeCMUnsafe(Double2x3 self, long address, int stride);
        public abstract Double2x3 loadCMUnsafe(long address, int stride);
        public abstract Double2x3 storeCMFloatUnsafe(Double2x3 self, long address, int stride);
        public abstract Double2x3 loadCMFloatUnsafe(long address, int stride);
        public abstract Double2x3 storeRMUnsafe(Double2x3 self, long address, int stride);
        public abstract Double2x3 loadRMUnsafe(long address, int stride);
        public abstract Double2x3 storeRMFloatUnsafe(Double2x3 self, long address, int stride);
        public abstract Double2x3 loadRMFloatUnsafe(long address, int stride);
        public abstract Double2x3 storeCM3x3Unsafe(Double2x3 self, long address);
        public abstract Double2x3 storeCM3x3FloatUnsafe(Double2x3 self, long address);
        public abstract Double2x3 storeRM3x3Unsafe(Double2x3 self, long address);
        public abstract Double2x3 storeRM3x3FloatUnsafe(Double2x3 self, long address);
        public abstract Double2x3 storeCM4x4Unsafe(Double2x3 self, long address);
        public abstract Double2x3 storeCM4x4FloatUnsafe(Double2x3 self, long address);
        public abstract Double2x3 storeRM4x4Unsafe(Double2x3 self, long address);
        public abstract Double2x3 storeRM4x4FloatUnsafe(Double2x3 self, long address);
    }

    private static final class Double2x3RawOpsApi extends Double2x3RawOps {
        public Double2x3 storeCMUnsafe(Double2x3 self, long address) {
            self.storeCM(0L, virtualMemory().asSlice(address, 48L));
            return self;
        }

        public Double2x3 loadCMUnsafe(long address) {
            return Double2x3.loadCM(0L, virtualMemory().asSlice(address, 48L));
        }

        public Double2x3 storeCMFloatUnsafe(Double2x3 self, long address) {
            self.storeCMFloat(0L, virtualMemory().asSlice(address, 24L));
            return self;
        }

        public Double2x3 loadCMFloatUnsafe(long address) {
            return Double2x3.loadCMFloat(0L, virtualMemory().asSlice(address, 24L));
        }

        public Double2x3 storeRMUnsafe(Double2x3 self, long address) {
            self.storeRM(0L, virtualMemory().asSlice(address, 48L));
            return self;
        }

        public Double2x3 loadRMUnsafe(long address) {
            return Double2x3.loadRM(0L, virtualMemory().asSlice(address, 48L));
        }

        public Double2x3 storeRMFloatUnsafe(Double2x3 self, long address) {
            self.storeRMFloat(0L, virtualMemory().asSlice(address, 24L));
            return self;
        }

        public Double2x3 loadRMFloatUnsafe(long address) {
            return Double2x3.loadRMFloat(0L, virtualMemory().asSlice(address, 24L));
        }

        public Double2x3 storeCMUnsafe(Double2x3 self, long address, int stride) {
            self.storeCM(0L, virtualMemory().asSlice(address, 8L * (2 * stride + 2)), stride);
            return self;
        }

        public Double2x3 loadCMUnsafe(long address, int stride) {
            return Double2x3.loadCM(0L, virtualMemory().asSlice(address, 8L * (2 * stride + 2)), stride);
        }

        public Double2x3 storeCMFloatUnsafe(Double2x3 self, long address, int stride) {
            self.storeCMFloat(0L, virtualMemory().asSlice(address, 4L * (2 * stride + 2)), stride);
            return self;
        }

        public Double2x3 loadCMFloatUnsafe(long address, int stride) {
            return Double2x3.loadCMFloat(0L, virtualMemory().asSlice(address, 4L * (2 * stride + 2)), stride);
        }

        public Double2x3 storeRMUnsafe(Double2x3 self, long address, int stride) {
            self.storeRM(0L, virtualMemory().asSlice(address, 8L * (stride + 3)), stride);
            return self;
        }

        public Double2x3 loadRMUnsafe(long address, int stride) {
            return Double2x3.loadRM(0L, virtualMemory().asSlice(address, 8L * (stride + 3)), stride);
        }

        public Double2x3 storeRMFloatUnsafe(Double2x3 self, long address, int stride) {
            self.storeRMFloat(0L, virtualMemory().asSlice(address, 4L * (stride + 3)), stride);
            return self;
        }

        public Double2x3 loadRMFloatUnsafe(long address, int stride) {
            return Double2x3.loadRMFloat(0L, virtualMemory().asSlice(address, 4L * (stride + 3)), stride);
        }

        public Double2x3 storeCM3x3Unsafe(Double2x3 self, long address) {
            self.storeCM3x3(0L, virtualMemory().asSlice(address, 72L));
            return self;
        }

        public Double2x3 storeCM3x3FloatUnsafe(Double2x3 self, long address) {
            self.storeCM3x3Float(0L, virtualMemory().asSlice(address, 36L));
            return self;
        }

        public Double2x3 storeRM3x3Unsafe(Double2x3 self, long address) {
            self.storeRM3x3(0L, virtualMemory().asSlice(address, 72L));
            return self;
        }

        public Double2x3 storeRM3x3FloatUnsafe(Double2x3 self, long address) {
            self.storeRM3x3Float(0L, virtualMemory().asSlice(address, 36L));
            return self;
        }

        public Double2x3 storeCM4x4Unsafe(Double2x3 self, long address) {
            self.storeCM4x4(0L, virtualMemory().asSlice(address, 128L));
            return self;
        }

        public Double2x3 storeCM4x4FloatUnsafe(Double2x3 self, long address) {
            self.storeCM4x4Float(0L, virtualMemory().asSlice(address, 64L));
            return self;
        }

        public Double2x3 storeRM4x4Unsafe(Double2x3 self, long address) {
            self.storeRM4x4(0L, virtualMemory().asSlice(address, 128L));
            return self;
        }

        public Double2x3 storeRM4x4FloatUnsafe(Double2x3 self, long address) {
            self.storeRM4x4Float(0L, virtualMemory().asSlice(address, 64L));
            return self;
        }
    }

    private static final class Double2x3RawOpsUnsafe extends Double2x3RawOps {
        public Double2x3 storeCMUnsafe(Double2x3 self, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8L, self.m10);
            _U.putDouble(address + 16L, self.m01);
            _U.putDouble(address + 24L, self.m11);
            _U.putDouble(address + 32L, self.m02);
            _U.putDouble(address + 40L, self.m12);
            return self;
        }

        public Double2x3 storeCMHeap(Double2x3 self, byte[] bytes, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(bytes, address, self.m00);
            _U.putDouble(bytes, address + 8L, self.m10);
            _U.putDouble(bytes, address + 16L, self.m01);
            _U.putDouble(bytes, address + 24L, self.m11);
            _U.putDouble(bytes, address + 32L, self.m02);
            _U.putDouble(bytes, address + 40L, self.m12);
            return self;
        }

        public Double2x3 loadCMUnsafe(long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getDouble(address);
            double _c3 = _U.getDouble(address + 8L);
            double _c1 = _U.getDouble(address + 16L);
            double _c4 = _U.getDouble(address + 24L);
            double _c2 = _U.getDouble(address + 32L);
            double _c5 = _U.getDouble(address + 40L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public Double2x3 loadCMHeap(byte[] bytes, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getDouble(bytes, address);
            double _c3 = _U.getDouble(bytes, address + 8L);
            double _c1 = _U.getDouble(bytes, address + 16L);
            double _c4 = _U.getDouble(bytes, address + 24L);
            double _c2 = _U.getDouble(bytes, address + 32L);
            double _c5 = _U.getDouble(bytes, address + 40L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public Double2x3 storeCMFloatUnsafe(Double2x3 self, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4L, (float) self.m10);
            _U.putFloat(address + 8L, (float) self.m01);
            _U.putFloat(address + 12L, (float) self.m11);
            _U.putFloat(address + 16L, (float) self.m02);
            _U.putFloat(address + 20L, (float) self.m12);
            return self;
        }

        public Double2x3 storeCMFloatHeap(Double2x3 self, byte[] bytes, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(bytes, address, (float) self.m00);
            _U.putFloat(bytes, address + 4L, (float) self.m10);
            _U.putFloat(bytes, address + 8L, (float) self.m01);
            _U.putFloat(bytes, address + 12L, (float) self.m11);
            _U.putFloat(bytes, address + 16L, (float) self.m02);
            _U.putFloat(bytes, address + 20L, (float) self.m12);
            return self;
        }

        public Double2x3 loadCMFloatUnsafe(long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getFloat(address);
            double _c3 = _U.getFloat(address + 4L);
            double _c1 = _U.getFloat(address + 8L);
            double _c4 = _U.getFloat(address + 12L);
            double _c2 = _U.getFloat(address + 16L);
            double _c5 = _U.getFloat(address + 20L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public Double2x3 loadCMFloatHeap(byte[] bytes, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getFloat(bytes, address);
            double _c3 = _U.getFloat(bytes, address + 4L);
            double _c1 = _U.getFloat(bytes, address + 8L);
            double _c4 = _U.getFloat(bytes, address + 12L);
            double _c2 = _U.getFloat(bytes, address + 16L);
            double _c5 = _U.getFloat(bytes, address + 20L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public Double2x3 storeRMUnsafe(Double2x3 self, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8L, self.m01);
            _U.putDouble(address + 16L, self.m02);
            _U.putDouble(address + 24L, self.m10);
            _U.putDouble(address + 32L, self.m11);
            _U.putDouble(address + 40L, self.m12);
            return self;
        }

        public Double2x3 storeRMHeap(Double2x3 self, byte[] bytes, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(bytes, address, self.m00);
            _U.putDouble(bytes, address + 8L, self.m01);
            _U.putDouble(bytes, address + 16L, self.m02);
            _U.putDouble(bytes, address + 24L, self.m10);
            _U.putDouble(bytes, address + 32L, self.m11);
            _U.putDouble(bytes, address + 40L, self.m12);
            return self;
        }

        public Double2x3 loadRMUnsafe(long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getDouble(address);
            double _c1 = _U.getDouble(address + 8L);
            double _c2 = _U.getDouble(address + 16L);
            double _c3 = _U.getDouble(address + 24L);
            double _c4 = _U.getDouble(address + 32L);
            double _c5 = _U.getDouble(address + 40L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public Double2x3 loadRMHeap(byte[] bytes, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getDouble(bytes, address);
            double _c1 = _U.getDouble(bytes, address + 8L);
            double _c2 = _U.getDouble(bytes, address + 16L);
            double _c3 = _U.getDouble(bytes, address + 24L);
            double _c4 = _U.getDouble(bytes, address + 32L);
            double _c5 = _U.getDouble(bytes, address + 40L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public Double2x3 storeRMFloatUnsafe(Double2x3 self, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4L, (float) self.m01);
            _U.putFloat(address + 8L, (float) self.m02);
            _U.putFloat(address + 12L, (float) self.m10);
            _U.putFloat(address + 16L, (float) self.m11);
            _U.putFloat(address + 20L, (float) self.m12);
            return self;
        }

        public Double2x3 storeRMFloatHeap(Double2x3 self, byte[] bytes, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(bytes, address, (float) self.m00);
            _U.putFloat(bytes, address + 4L, (float) self.m01);
            _U.putFloat(bytes, address + 8L, (float) self.m02);
            _U.putFloat(bytes, address + 12L, (float) self.m10);
            _U.putFloat(bytes, address + 16L, (float) self.m11);
            _U.putFloat(bytes, address + 20L, (float) self.m12);
            return self;
        }

        public Double2x3 loadRMFloatUnsafe(long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getFloat(address);
            double _c1 = _U.getFloat(address + 4L);
            double _c2 = _U.getFloat(address + 8L);
            double _c3 = _U.getFloat(address + 12L);
            double _c4 = _U.getFloat(address + 16L);
            double _c5 = _U.getFloat(address + 20L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public Double2x3 loadRMFloatHeap(byte[] bytes, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getFloat(bytes, address);
            double _c1 = _U.getFloat(bytes, address + 4L);
            double _c2 = _U.getFloat(bytes, address + 8L);
            double _c3 = _U.getFloat(bytes, address + 12L);
            double _c4 = _U.getFloat(bytes, address + 16L);
            double _c5 = _U.getFloat(bytes, address + 20L);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public Double2x3 storeCMUnsafe(Double2x3 self, long address, int stride) {
            long _ps = stride * 8L;
            long _p1 = address + _ps;
            long _p2 = _p1 + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8, self.m10);
            _U.putDouble(_p1, self.m01);
            _U.putDouble(_p1 + 8, self.m11);
            _U.putDouble(_p2, self.m02);
            _U.putDouble(_p2 + 8, self.m12);
            return self;
        }

        public Double2x3 storeCMHeap(Double2x3 self, byte[] bytes, long address, int stride) {
            long _ps = stride * 8L;
            long _p1 = address + _ps;
            long _p2 = _p1 + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(bytes, address, self.m00);
            _U.putDouble(bytes, address + 8, self.m10);
            _U.putDouble(bytes, _p1, self.m01);
            _U.putDouble(bytes, _p1 + 8, self.m11);
            _U.putDouble(bytes, _p2, self.m02);
            _U.putDouble(bytes, _p2 + 8, self.m12);
            return self;
        }

        public Double2x3 loadCMUnsafe(long address, int stride) {
            long _ps = stride * 8L;
            long _p1 = address + _ps;
            long _p2 = _p1 + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getDouble(address);
            double _c3 = _U.getDouble(address + 8);
            double _c1 = _U.getDouble(_p1);
            double _c4 = _U.getDouble(_p1 + 8);
            double _c2 = _U.getDouble(_p2);
            double _c5 = _U.getDouble(_p2 + 8);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public Double2x3 loadCMHeap(byte[] bytes, long address, int stride) {
            long _ps = stride * 8L;
            long _p1 = address + _ps;
            long _p2 = _p1 + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getDouble(bytes, address);
            double _c3 = _U.getDouble(bytes, address + 8);
            double _c1 = _U.getDouble(bytes, _p1);
            double _c4 = _U.getDouble(bytes, _p1 + 8);
            double _c2 = _U.getDouble(bytes, _p2);
            double _c5 = _U.getDouble(bytes, _p2 + 8);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public Double2x3 storeCMFloatUnsafe(Double2x3 self, long address, int stride) {
            long _ps = stride * 4L;
            long _p1 = address + _ps;
            long _p2 = _p1 + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4, (float) self.m10);
            _U.putFloat(_p1, (float) self.m01);
            _U.putFloat(_p1 + 4, (float) self.m11);
            _U.putFloat(_p2, (float) self.m02);
            _U.putFloat(_p2 + 4, (float) self.m12);
            return self;
        }

        public Double2x3 storeCMFloatHeap(Double2x3 self, byte[] bytes, long address, int stride) {
            long _ps = stride * 4L;
            long _p1 = address + _ps;
            long _p2 = _p1 + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(bytes, address, (float) self.m00);
            _U.putFloat(bytes, address + 4, (float) self.m10);
            _U.putFloat(bytes, _p1, (float) self.m01);
            _U.putFloat(bytes, _p1 + 4, (float) self.m11);
            _U.putFloat(bytes, _p2, (float) self.m02);
            _U.putFloat(bytes, _p2 + 4, (float) self.m12);
            return self;
        }

        public Double2x3 loadCMFloatUnsafe(long address, int stride) {
            long _ps = stride * 4L;
            long _p1 = address + _ps;
            long _p2 = _p1 + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getFloat(address);
            double _c3 = _U.getFloat(address + 4);
            double _c1 = _U.getFloat(_p1);
            double _c4 = _U.getFloat(_p1 + 4);
            double _c2 = _U.getFloat(_p2);
            double _c5 = _U.getFloat(_p2 + 4);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public Double2x3 loadCMFloatHeap(byte[] bytes, long address, int stride) {
            long _ps = stride * 4L;
            long _p1 = address + _ps;
            long _p2 = _p1 + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getFloat(bytes, address);
            double _c3 = _U.getFloat(bytes, address + 4);
            double _c1 = _U.getFloat(bytes, _p1);
            double _c4 = _U.getFloat(bytes, _p1 + 4);
            double _c2 = _U.getFloat(bytes, _p2);
            double _c5 = _U.getFloat(bytes, _p2 + 4);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public Double2x3 storeRMUnsafe(Double2x3 self, long address, int stride) {
            long _ps = stride * 8L;
            long _p1 = address + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8, self.m01);
            _U.putDouble(address + 16, self.m02);
            _U.putDouble(_p1, self.m10);
            _U.putDouble(_p1 + 8, self.m11);
            _U.putDouble(_p1 + 16, self.m12);
            return self;
        }

        public Double2x3 storeRMHeap(Double2x3 self, byte[] bytes, long address, int stride) {
            long _ps = stride * 8L;
            long _p1 = address + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(bytes, address, self.m00);
            _U.putDouble(bytes, address + 8, self.m01);
            _U.putDouble(bytes, address + 16, self.m02);
            _U.putDouble(bytes, _p1, self.m10);
            _U.putDouble(bytes, _p1 + 8, self.m11);
            _U.putDouble(bytes, _p1 + 16, self.m12);
            return self;
        }

        public Double2x3 loadRMUnsafe(long address, int stride) {
            long _ps = stride * 8L;
            long _p1 = address + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getDouble(address);
            double _c1 = _U.getDouble(address + 8);
            double _c2 = _U.getDouble(address + 16);
            double _c3 = _U.getDouble(_p1);
            double _c4 = _U.getDouble(_p1 + 8);
            double _c5 = _U.getDouble(_p1 + 16);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public Double2x3 loadRMHeap(byte[] bytes, long address, int stride) {
            long _ps = stride * 8L;
            long _p1 = address + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getDouble(bytes, address);
            double _c1 = _U.getDouble(bytes, address + 8);
            double _c2 = _U.getDouble(bytes, address + 16);
            double _c3 = _U.getDouble(bytes, _p1);
            double _c4 = _U.getDouble(bytes, _p1 + 8);
            double _c5 = _U.getDouble(bytes, _p1 + 16);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public Double2x3 storeRMFloatUnsafe(Double2x3 self, long address, int stride) {
            long _ps = stride * 4L;
            long _p1 = address + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4, (float) self.m01);
            _U.putFloat(address + 8, (float) self.m02);
            _U.putFloat(_p1, (float) self.m10);
            _U.putFloat(_p1 + 4, (float) self.m11);
            _U.putFloat(_p1 + 8, (float) self.m12);
            return self;
        }

        public Double2x3 storeRMFloatHeap(Double2x3 self, byte[] bytes, long address, int stride) {
            long _ps = stride * 4L;
            long _p1 = address + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(bytes, address, (float) self.m00);
            _U.putFloat(bytes, address + 4, (float) self.m01);
            _U.putFloat(bytes, address + 8, (float) self.m02);
            _U.putFloat(bytes, _p1, (float) self.m10);
            _U.putFloat(bytes, _p1 + 4, (float) self.m11);
            _U.putFloat(bytes, _p1 + 8, (float) self.m12);
            return self;
        }

        public Double2x3 loadRMFloatUnsafe(long address, int stride) {
            long _ps = stride * 4L;
            long _p1 = address + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getFloat(address);
            double _c1 = _U.getFloat(address + 4);
            double _c2 = _U.getFloat(address + 8);
            double _c3 = _U.getFloat(_p1);
            double _c4 = _U.getFloat(_p1 + 4);
            double _c5 = _U.getFloat(_p1 + 8);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public Double2x3 loadRMFloatHeap(byte[] bytes, long address, int stride) {
            long _ps = stride * 4L;
            long _p1 = address + _ps;
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            double _c0 = _U.getFloat(bytes, address);
            double _c1 = _U.getFloat(bytes, address + 4);
            double _c2 = _U.getFloat(bytes, address + 8);
            double _c3 = _U.getFloat(bytes, _p1);
            double _c4 = _U.getFloat(bytes, _p1 + 4);
            double _c5 = _U.getFloat(bytes, _p1 + 8);
            return new Double2x3(_c0, _c1, _c2, _c3, _c4, _c5);
        }

        public Double2x3 storeCM3x3Unsafe(Double2x3 self, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8L, self.m10);
            _U.putDouble(address + 16L, 0.0);
            _U.putDouble(address + 24L, self.m01);
            _U.putDouble(address + 32L, self.m11);
            _U.putDouble(address + 40L, 0.0);
            _U.putDouble(address + 48L, self.m02);
            _U.putDouble(address + 56L, self.m12);
            _U.putDouble(address + 64L, 1.0);
            return self;
        }

        public Double2x3 storeCM3x3Heap(Double2x3 self, byte[] bytes, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(bytes, address, self.m00);
            _U.putDouble(bytes, address + 8L, self.m10);
            _U.putDouble(bytes, address + 16L, 0.0);
            _U.putDouble(bytes, address + 24L, self.m01);
            _U.putDouble(bytes, address + 32L, self.m11);
            _U.putDouble(bytes, address + 40L, 0.0);
            _U.putDouble(bytes, address + 48L, self.m02);
            _U.putDouble(bytes, address + 56L, self.m12);
            _U.putDouble(bytes, address + 64L, 1.0);
            return self;
        }

        public Double2x3 storeCM3x3FloatUnsafe(Double2x3 self, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4L, (float) self.m10);
            _U.putFloat(address + 8L, 0.0f);
            _U.putFloat(address + 12L, (float) self.m01);
            _U.putFloat(address + 16L, (float) self.m11);
            _U.putFloat(address + 20L, 0.0f);
            _U.putFloat(address + 24L, (float) self.m02);
            _U.putFloat(address + 28L, (float) self.m12);
            _U.putFloat(address + 32L, 1.0f);
            return self;
        }

        public Double2x3 storeCM3x3FloatHeap(Double2x3 self, byte[] bytes, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(bytes, address, (float) self.m00);
            _U.putFloat(bytes, address + 4L, (float) self.m10);
            _U.putFloat(bytes, address + 8L, 0.0f);
            _U.putFloat(bytes, address + 12L, (float) self.m01);
            _U.putFloat(bytes, address + 16L, (float) self.m11);
            _U.putFloat(bytes, address + 20L, 0.0f);
            _U.putFloat(bytes, address + 24L, (float) self.m02);
            _U.putFloat(bytes, address + 28L, (float) self.m12);
            _U.putFloat(bytes, address + 32L, 1.0f);
            return self;
        }

        public Double2x3 storeRM3x3Unsafe(Double2x3 self, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8L, self.m01);
            _U.putDouble(address + 16L, self.m02);
            _U.putDouble(address + 24L, self.m10);
            _U.putDouble(address + 32L, self.m11);
            _U.putDouble(address + 40L, self.m12);
            _U.putDouble(address + 48L, 0.0);
            _U.putDouble(address + 56L, 0.0);
            _U.putDouble(address + 64L, 1.0);
            return self;
        }

        public Double2x3 storeRM3x3Heap(Double2x3 self, byte[] bytes, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(bytes, address, self.m00);
            _U.putDouble(bytes, address + 8L, self.m01);
            _U.putDouble(bytes, address + 16L, self.m02);
            _U.putDouble(bytes, address + 24L, self.m10);
            _U.putDouble(bytes, address + 32L, self.m11);
            _U.putDouble(bytes, address + 40L, self.m12);
            _U.putDouble(bytes, address + 48L, 0.0);
            _U.putDouble(bytes, address + 56L, 0.0);
            _U.putDouble(bytes, address + 64L, 1.0);
            return self;
        }

        public Double2x3 storeRM3x3FloatUnsafe(Double2x3 self, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4L, (float) self.m01);
            _U.putFloat(address + 8L, (float) self.m02);
            _U.putFloat(address + 12L, (float) self.m10);
            _U.putFloat(address + 16L, (float) self.m11);
            _U.putFloat(address + 20L, (float) self.m12);
            _U.putFloat(address + 24L, 0.0f);
            _U.putFloat(address + 28L, 0.0f);
            _U.putFloat(address + 32L, 1.0f);
            return self;
        }

        public Double2x3 storeRM3x3FloatHeap(Double2x3 self, byte[] bytes, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(bytes, address, (float) self.m00);
            _U.putFloat(bytes, address + 4L, (float) self.m01);
            _U.putFloat(bytes, address + 8L, (float) self.m02);
            _U.putFloat(bytes, address + 12L, (float) self.m10);
            _U.putFloat(bytes, address + 16L, (float) self.m11);
            _U.putFloat(bytes, address + 20L, (float) self.m12);
            _U.putFloat(bytes, address + 24L, 0.0f);
            _U.putFloat(bytes, address + 28L, 0.0f);
            _U.putFloat(bytes, address + 32L, 1.0f);
            return self;
        }

        public Double2x3 storeCM4x4Unsafe(Double2x3 self, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8L, self.m10);
            _U.putDouble(address + 16L, 0.0);
            _U.putDouble(address + 24L, 0.0);
            _U.putDouble(address + 32L, self.m01);
            _U.putDouble(address + 40L, self.m11);
            _U.putDouble(address + 48L, 0.0);
            _U.putDouble(address + 56L, 0.0);
            _U.putDouble(address + 64L, 0.0);
            _U.putDouble(address + 72L, 0.0);
            _U.putDouble(address + 80L, 1.0);
            _U.putDouble(address + 88L, 0.0);
            _U.putDouble(address + 96L, self.m02);
            _U.putDouble(address + 104L, self.m12);
            _U.putDouble(address + 112L, 0.0);
            _U.putDouble(address + 120L, 1.0);
            return self;
        }

        public Double2x3 storeCM4x4Heap(Double2x3 self, byte[] bytes, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(bytes, address, self.m00);
            _U.putDouble(bytes, address + 8L, self.m10);
            _U.putDouble(bytes, address + 16L, 0.0);
            _U.putDouble(bytes, address + 24L, 0.0);
            _U.putDouble(bytes, address + 32L, self.m01);
            _U.putDouble(bytes, address + 40L, self.m11);
            _U.putDouble(bytes, address + 48L, 0.0);
            _U.putDouble(bytes, address + 56L, 0.0);
            _U.putDouble(bytes, address + 64L, 0.0);
            _U.putDouble(bytes, address + 72L, 0.0);
            _U.putDouble(bytes, address + 80L, 1.0);
            _U.putDouble(bytes, address + 88L, 0.0);
            _U.putDouble(bytes, address + 96L, self.m02);
            _U.putDouble(bytes, address + 104L, self.m12);
            _U.putDouble(bytes, address + 112L, 0.0);
            _U.putDouble(bytes, address + 120L, 1.0);
            return self;
        }

        public Double2x3 storeCM4x4FloatUnsafe(Double2x3 self, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4L, (float) self.m10);
            _U.putFloat(address + 8L, 0.0f);
            _U.putFloat(address + 12L, 0.0f);
            _U.putFloat(address + 16L, (float) self.m01);
            _U.putFloat(address + 20L, (float) self.m11);
            _U.putFloat(address + 24L, 0.0f);
            _U.putFloat(address + 28L, 0.0f);
            _U.putFloat(address + 32L, 0.0f);
            _U.putFloat(address + 36L, 0.0f);
            _U.putFloat(address + 40L, 1.0f);
            _U.putFloat(address + 44L, 0.0f);
            _U.putFloat(address + 48L, (float) self.m02);
            _U.putFloat(address + 52L, (float) self.m12);
            _U.putFloat(address + 56L, 0.0f);
            _U.putFloat(address + 60L, 1.0f);
            return self;
        }

        public Double2x3 storeCM4x4FloatHeap(Double2x3 self, byte[] bytes, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(bytes, address, (float) self.m00);
            _U.putFloat(bytes, address + 4L, (float) self.m10);
            _U.putFloat(bytes, address + 8L, 0.0f);
            _U.putFloat(bytes, address + 12L, 0.0f);
            _U.putFloat(bytes, address + 16L, (float) self.m01);
            _U.putFloat(bytes, address + 20L, (float) self.m11);
            _U.putFloat(bytes, address + 24L, 0.0f);
            _U.putFloat(bytes, address + 28L, 0.0f);
            _U.putFloat(bytes, address + 32L, 0.0f);
            _U.putFloat(bytes, address + 36L, 0.0f);
            _U.putFloat(bytes, address + 40L, 1.0f);
            _U.putFloat(bytes, address + 44L, 0.0f);
            _U.putFloat(bytes, address + 48L, (float) self.m02);
            _U.putFloat(bytes, address + 52L, (float) self.m12);
            _U.putFloat(bytes, address + 56L, 0.0f);
            _U.putFloat(bytes, address + 60L, 1.0f);
            return self;
        }

        public Double2x3 storeRM4x4Unsafe(Double2x3 self, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(address, self.m00);
            _U.putDouble(address + 8L, self.m01);
            _U.putDouble(address + 16L, 0.0);
            _U.putDouble(address + 24L, self.m02);
            _U.putDouble(address + 32L, self.m10);
            _U.putDouble(address + 40L, self.m11);
            _U.putDouble(address + 48L, 0.0);
            _U.putDouble(address + 56L, self.m12);
            _U.putDouble(address + 64L, 0.0);
            _U.putDouble(address + 72L, 0.0);
            _U.putDouble(address + 80L, 1.0);
            _U.putDouble(address + 88L, 0.0);
            _U.putDouble(address + 96L, 0.0);
            _U.putDouble(address + 104L, 0.0);
            _U.putDouble(address + 112L, 0.0);
            _U.putDouble(address + 120L, 1.0);
            return self;
        }

        public Double2x3 storeRM4x4Heap(Double2x3 self, byte[] bytes, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putDouble(bytes, address, self.m00);
            _U.putDouble(bytes, address + 8L, self.m01);
            _U.putDouble(bytes, address + 16L, 0.0);
            _U.putDouble(bytes, address + 24L, self.m02);
            _U.putDouble(bytes, address + 32L, self.m10);
            _U.putDouble(bytes, address + 40L, self.m11);
            _U.putDouble(bytes, address + 48L, 0.0);
            _U.putDouble(bytes, address + 56L, self.m12);
            _U.putDouble(bytes, address + 64L, 0.0);
            _U.putDouble(bytes, address + 72L, 0.0);
            _U.putDouble(bytes, address + 80L, 1.0);
            _U.putDouble(bytes, address + 88L, 0.0);
            _U.putDouble(bytes, address + 96L, 0.0);
            _U.putDouble(bytes, address + 104L, 0.0);
            _U.putDouble(bytes, address + 112L, 0.0);
            _U.putDouble(bytes, address + 120L, 1.0);
            return self;
        }

        public Double2x3 storeRM4x4FloatUnsafe(Double2x3 self, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(address, (float) self.m00);
            _U.putFloat(address + 4L, (float) self.m01);
            _U.putFloat(address + 8L, 0.0f);
            _U.putFloat(address + 12L, (float) self.m02);
            _U.putFloat(address + 16L, (float) self.m10);
            _U.putFloat(address + 20L, (float) self.m11);
            _U.putFloat(address + 24L, 0.0f);
            _U.putFloat(address + 28L, (float) self.m12);
            _U.putFloat(address + 32L, 0.0f);
            _U.putFloat(address + 36L, 0.0f);
            _U.putFloat(address + 40L, 1.0f);
            _U.putFloat(address + 44L, 0.0f);
            _U.putFloat(address + 48L, 0.0f);
            _U.putFloat(address + 52L, 0.0f);
            _U.putFloat(address + 56L, 0.0f);
            _U.putFloat(address + 60L, 1.0f);
            return self;
        }

        public Double2x3 storeRM4x4FloatHeap(Double2x3 self, byte[] bytes, long address) {
            org.joml2.internal.unsafe.UnsafeOps _U = U;
            _U.putFloat(bytes, address, (float) self.m00);
            _U.putFloat(bytes, address + 4L, (float) self.m01);
            _U.putFloat(bytes, address + 8L, 0.0f);
            _U.putFloat(bytes, address + 12L, (float) self.m02);
            _U.putFloat(bytes, address + 16L, (float) self.m10);
            _U.putFloat(bytes, address + 20L, (float) self.m11);
            _U.putFloat(bytes, address + 24L, 0.0f);
            _U.putFloat(bytes, address + 28L, (float) self.m12);
            _U.putFloat(bytes, address + 32L, 0.0f);
            _U.putFloat(bytes, address + 36L, 0.0f);
            _U.putFloat(bytes, address + 40L, 1.0f);
            _U.putFloat(bytes, address + 44L, 0.0f);
            _U.putFloat(bytes, address + 48L, 0.0f);
            _U.putFloat(bytes, address + 52L, 0.0f);
            _U.putFloat(bytes, address + 56L, 0.0f);
            _U.putFloat(bytes, address + 60L, 1.0f);
            return self;
        }
    }
}
