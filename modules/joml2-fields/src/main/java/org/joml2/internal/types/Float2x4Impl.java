// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.types;

import org.joml2.*;
import org.joml2.Math;
import org.joml2.internal.storeload.*;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;
import java.nio.ByteBuffer;
import java.nio.FloatBuffer;
import java.nio.DoubleBuffer;

/**
 * Generated implementation of {@link Float2x4} backed by individual scalar fields.
 * <p>
 * Not part of the public API - obtain instances through the {@link Joml} factory methods.
 */
public class Float2x4Impl implements Float2x4 {
    public float m00;
    public float m01;
    public float m02;
    public float m03;
    public float m10;
    public float m11;
    public float m12;
    public float m13;
    public int properties;

    /** Store/load dispatch targets, picked on the first store/load (see {@code Joml.storeLoadBackend()}). */
    private static final class StoreLoad {
        static final Float2x4SegOps SEG_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new Float2x4SegOpsUnsafe()
            : new Float2x4SegOpsMS();
        static final Float2x4BbOps BB_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new Float2x4BbOpsUnsafe()
            : new Float2x4BbOpsApi();
        static final Float2x4RawOps RAW_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new Float2x4RawOpsUnsafe()
            : new Float2x4RawOpsApi();
    }

    public Float2x4Impl() {
        m00 = 1;
        m11 = 1;
        properties = Joml.BIT_IDENTITY;
    }

    public Float2x4Impl(float m00, float m01, float m02, float m03, float m10, float m11, float m12, float m13) {
        this.m00 = m00;
        this.m01 = m01;
        this.m02 = m02;
        this.m03 = m03;
        this.m10 = m10;
        this.m11 = m11;
        this.m12 = m12;
        this.m13 = m13;
        this.properties = determineProperties();
    }

    public Float2x4Impl(Float2x4R src) {
        Float2x4Impl srcImpl = (Float2x4Impl) src;
        this.m00 = srcImpl.m00;
        this.m01 = srcImpl.m01;
        this.m02 = srcImpl.m02;
        this.m03 = srcImpl.m03;
        this.m10 = srcImpl.m10;
        this.m11 = srcImpl.m11;
        this.m12 = srcImpl.m12;
        this.m13 = srcImpl.m13;
        this.properties = ((Float2x4Impl) src).properties;
    }

    /**
     * Numerically determine whether this matrix is the identity - ones on its main diagonal, zeros
     * everywhere else, as {@code makeIdentity} sets it - and return the matching property bits:
     * {@code Joml.BIT_IDENTITY} if it is, {@code 0} otherwise.
     * <p>
     * The comparison is exact: an element counts as {@code 0} or {@code 1} only when it is exactly
     * that value (as by {@code ==}), with no tolerance.
     * <p>
     * This shape tracks the identity alone: it holds no homogeneous transform, so there is no
     * translation, orthogonality or affinity for its bits to describe.
     * <p>
     * This is a pure query: it does not update this matrix's cached property bits.
     *
     * @return the determined property bits
     */
    public int determineProperties() {
        if (this.m00 != 1 || this.m01 != 0 || this.m02 != 0 || this.m03 != 0 || this.m10 != 0 || this.m11 != 1 || this.m12 != 0 || this.m13 != 0) return 0;
        return 15;
    }

    /** {@return whether this matrix is known to be the identity} O(1) read of the cached property bits; conservative. */
    @Override public boolean isIdentity() { return (this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY; }

    /**
     * Private body of {@code getColumn}, specialized by runtime matrix properties; reached only
     * through the public {@code getColumn} dispatcher.
     */
    private Float2 getColumn_identity(int col, @Mutated Float2 dest) {
        Float2Impl d = (Float2Impl) dest;
        float _idxSw0;
        float _idxSw1;
        switch (col) {
            case 0: _idxSw0 = 1.0f; _idxSw1 = 0.0f; break;
            case 1: _idxSw0 = 0.0f; _idxSw1 = 1.0f; break;
            case 2: _idxSw0 = 0.0f; _idxSw1 = 0.0f; break;
            case 3: _idxSw0 = 0.0f; _idxSw1 = 0.0f; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + col);
        }
        d.x = _idxSw0;
        d.y = _idxSw1;
        return d;
    }

    /**
     * Private body of {@code getColumn}, specialized by runtime matrix properties; reached only
     * through the public {@code getColumn} dispatcher.
     */
    private Float2 getColumn_general(int col, @Mutated Float2 dest) {
        Float2Impl d = (Float2Impl) dest;
        float _idxSw2;
        float _idxSw3;
        switch (col) {
            case 0: _idxSw2 = this.m00; _idxSw3 = this.m10; break;
            case 1: _idxSw2 = this.m01; _idxSw3 = this.m11; break;
            case 2: _idxSw2 = this.m02; _idxSw3 = this.m12; break;
            case 3: _idxSw2 = this.m03; _idxSw3 = this.m13; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + col);
        }
        d.x = _idxSw2;
        d.y = _idxSw3;
        return d;
    }

    /**
     * Get the column at the given index of this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param col the column index
     * @param dest will hold the result
     * @return dest
     * @throws IndexOutOfBoundsException if {@code col} is not in {@code [0, COLUMNS)}
     */
    public Float2 getColumn(int col, @Mutated Float2 dest) {
        if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) return getColumn_identity(col, dest);
        return getColumn_general(col, dest);
    }

    /**
     * Get the column at the given index of this matrix and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param col the column index
     * @param dest will hold the result
     * @return dest
     * @throws IndexOutOfBoundsException if {@code col} is not in {@code [0, COLUMNS)}
     */
    public Double2 getColumn(int col, @Mutated Double2 dest) {
        Double2Impl d = (Double2Impl) dest;
        float _idxSw4;
        float _idxSw5;
        switch (col) {
            case 0: _idxSw4 = this.m00; _idxSw5 = this.m10; break;
            case 1: _idxSw4 = this.m01; _idxSw5 = this.m11; break;
            case 2: _idxSw4 = this.m02; _idxSw5 = this.m12; break;
            case 3: _idxSw4 = this.m03; _idxSw5 = this.m13; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + col);
        }
        d.x = _idxSw4;
        d.y = _idxSw5;
        return d;
    }

    /**
     * Private body of {@code getRow}, specialized by runtime matrix properties; reached only
     * through the public {@code getRow} dispatcher.
     */
    private Float4 getRow_identity(int row, @Mutated Float4 dest) {
        Float4Impl d = (Float4Impl) dest;
        float _idxSw0;
        float _idxSw1;
        switch (row) {
            case 0: _idxSw0 = 1.0f; _idxSw1 = 0.0f; break;
            case 1: _idxSw0 = 0.0f; _idxSw1 = 1.0f; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + row);
        }
        d.x = _idxSw0;
        d.y = _idxSw1;
        d.z = 0.0f;
        d.w = 0.0f;
        return d;
    }

    /**
     * Private body of {@code getRow}, specialized by runtime matrix properties; reached only
     * through the public {@code getRow} dispatcher.
     */
    private Float4 getRow_general(int row, @Mutated Float4 dest) {
        Float4Impl d = (Float4Impl) dest;
        float _idxSw2;
        float _idxSw3;
        float _idxSw4;
        float _idxSw5;
        switch (row) {
            case 0: _idxSw2 = this.m00; _idxSw3 = this.m01; _idxSw4 = this.m02; _idxSw5 = this.m03; break;
            case 1: _idxSw2 = this.m10; _idxSw3 = this.m11; _idxSw4 = this.m12; _idxSw5 = this.m13; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + row);
        }
        d.x = _idxSw2;
        d.y = _idxSw3;
        d.z = _idxSw4;
        d.w = _idxSw5;
        return d;
    }

    /**
     * Get the row at the given index of this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param row the row index
     * @param dest will hold the result
     * @return dest
     * @throws IndexOutOfBoundsException if {@code row} is not in {@code [0, ROWS)}
     */
    public Float4 getRow(int row, @Mutated Float4 dest) {
        if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) return getRow_identity(row, dest);
        return getRow_general(row, dest);
    }

    /**
     * Get the row at the given index of this matrix and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param row the row index
     * @param dest will hold the result
     * @return dest
     * @throws IndexOutOfBoundsException if {@code row} is not in {@code [0, ROWS)}
     */
    public Double4 getRow(int row, @Mutated Double4 dest) {
        Double4Impl d = (Double4Impl) dest;
        float _idxSw6;
        float _idxSw7;
        float _idxSw8;
        float _idxSw9;
        switch (row) {
            case 0: _idxSw6 = this.m00; _idxSw7 = this.m01; _idxSw8 = this.m02; _idxSw9 = this.m03; break;
            case 1: _idxSw6 = this.m10; _idxSw7 = this.m11; _idxSw8 = this.m12; _idxSw9 = this.m13; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + row);
        }
        d.x = _idxSw6;
        d.y = _idxSw7;
        d.z = _idxSw8;
        d.w = _idxSw9;
        return d;
    }

    /**
     * Compute the Frobenius norm of this matrix.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @return the Frobenius norm of this matrix
     */
    public float frobeniusNorm() {
        if (org.joml2.internal.FmaSwitch.ON) {
            return (float) java.lang.Math.sqrt(java.lang.Math.fma(this.m00, this.m00, this.m01 * this.m01) + java.lang.Math.fma(this.m02, this.m02, this.m03 * this.m03) + (java.lang.Math.fma(this.m10, this.m10, this.m11 * this.m11) + java.lang.Math.fma(this.m12, this.m12, this.m13 * this.m13)));
        } else {
            return (float) java.lang.Math.sqrt(((this.m00) * (this.m00) + (this.m01 * this.m01)) + ((this.m02) * (this.m02) + (this.m03 * this.m03)) + (((this.m10) * (this.m10) + (this.m11 * this.m11)) + ((this.m12) * (this.m12) + (this.m13 * this.m13))));
        }
    }

    /**
     * Private body of {@code transpose}, specialized by runtime matrix properties; reached only
     * through the public {@code transpose} dispatcher.
     */
    private Float4x2 transpose_identity(@Mutated Float4x2 dest) {
        Float4x2Impl d = (Float4x2Impl) dest;
        d.m00 = 1.0f;
        d.m10 = 0.0f;
        d.m20 = 0.0f;
        d.m30 = 0.0f;
        d.m01 = 0.0f;
        d.m11 = 1.0f;
        d.m21 = 0.0f;
        d.m31 = 0.0f;
        d.properties = Joml.BIT_IDENTITY;
        return d;
    }

    /**
     * Private body of {@code transpose}, specialized by runtime matrix properties; reached only
     * through the public {@code transpose} dispatcher.
     */
    private Float4x2 transpose_general(@Mutated Float4x2 dest) {
        Float4x2Impl d = (Float4x2Impl) dest;
        d.m00 = this.m00;
        d.m10 = this.m01;
        d.m20 = this.m02;
        d.m30 = this.m03;
        d.m01 = this.m10;
        d.m11 = this.m11;
        d.m21 = this.m12;
        d.m31 = this.m13;
        d.properties = 0;
        return d;
    }

    /**
     * Transpose this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param dest will hold the result
     * @return dest
     */
    public Float4x2 transpose(@Mutated Float4x2 dest) {
        if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) return transpose_identity(dest);
        return transpose_general(dest);
    }

    /**
     * Transpose this matrix and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param dest will hold the result
     * @return dest
     */
    public Double4x2 transpose(@Mutated Double4x2 dest) {
        Double4x2Impl d = (Double4x2Impl) dest;
        d.m00 = this.m00;
        d.m10 = this.m01;
        d.m20 = this.m02;
        d.m30 = this.m03;
        d.m01 = this.m10;
        d.m11 = this.m11;
        d.m21 = this.m12;
        d.m31 = this.m13;
        d.properties = 0;
        return d;
    }

    /**
     * Add {@code other} to this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the matrix to add
     * @param dest will hold the result
     * @return dest
     */
    public Float2x4 add(Float2x4R other, @Mutated Float2x4 dest) {
        Float2x4Impl d = (Float2x4Impl) dest;
        Float2x4Impl otherImpl = (Float2x4Impl) other;
        d.m00 = otherImpl.m00 + this.m00;
        d.m01 = otherImpl.m01 + this.m01;
        d.m02 = otherImpl.m02 + this.m02;
        d.m03 = otherImpl.m03 + this.m03;
        d.m10 = otherImpl.m10 + this.m10;
        d.m11 = otherImpl.m11 + this.m11;
        d.m12 = otherImpl.m12 + this.m12;
        d.m13 = otherImpl.m13 + this.m13;
        d.properties = 0;
        return d;
    }

    /**
     * Add {@code other} to this matrix and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the matrix to add
     * @param dest will hold the result
     * @return dest
     */
    public Double2x4 add(Float2x4R other, @Mutated Double2x4 dest) {
        Float2x4Impl otherImpl = (Float2x4Impl) other;
        float m00 = otherImpl.m00;
        float m01 = otherImpl.m01;
        float m02 = otherImpl.m02;
        float m03 = otherImpl.m03;
        float m10 = otherImpl.m10;
        float m11 = otherImpl.m11;
        float m12 = otherImpl.m12;
        float m13 = otherImpl.m13;
        Double2x4Impl d = (Double2x4Impl) dest;
        d.m00 = m00 + this.m00;
        d.m01 = m01 + this.m01;
        d.m02 = m02 + this.m02;
        d.m03 = m03 + this.m03;
        d.m10 = m10 + this.m10;
        d.m11 = m11 + this.m11;
        d.m12 = m12 + this.m12;
        d.m13 = m13 + this.m13;
        d.properties = 0;
        return d;
    }

    /**
     * Add ({@code m00}, {@code m01}, {@code m02}, {@code m03}, {@code m10}, {@code m11},
     * {@code m12}, {@code m13}) to this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m02 the element in row 0, column 2 of the matrix
     * @param m03 the element in row 0, column 3 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @param m13 the element in row 1, column 3 of the matrix
     * @param dest will hold the result
     * @return dest
     */
    public Float2x4 add(float m00, float m01, float m02, float m03, float m10, float m11, float m12, float m13, @Mutated Float2x4 dest) {
        Float2x4Impl d = (Float2x4Impl) dest;
        d.m00 = m00 + this.m00;
        d.m01 = m01 + this.m01;
        d.m02 = m02 + this.m02;
        d.m03 = m03 + this.m03;
        d.m10 = m10 + this.m10;
        d.m11 = m11 + this.m11;
        d.m12 = m12 + this.m12;
        d.m13 = m13 + this.m13;
        d.properties = 0;
        return d;
    }

    /**
     * Add ({@code m00}, {@code m01}, {@code m02}, {@code m03}, {@code m10}, {@code m11},
     * {@code m12}, {@code m13}) to this matrix and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m02 the element in row 0, column 2 of the matrix
     * @param m03 the element in row 0, column 3 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @param m13 the element in row 1, column 3 of the matrix
     * @param dest will hold the result
     * @return dest
     */
    public Double2x4 add(float m00, float m01, float m02, float m03, float m10, float m11, float m12, float m13, @Mutated Double2x4 dest) {
        Double2x4Impl d = (Double2x4Impl) dest;
        d.m00 = m00 + this.m00;
        d.m01 = m01 + this.m01;
        d.m02 = m02 + this.m02;
        d.m03 = m03 + this.m03;
        d.m10 = m10 + this.m10;
        d.m11 = m11 + this.m11;
        d.m12 = m12 + this.m12;
        d.m13 = m13 + this.m13;
        d.properties = 0;
        return d;
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Float2x4 mul_identity(float scalar, @Mutated Float2x4 dest) {
        Float2x4Impl d = (Float2x4Impl) dest;
        d.m00 = scalar;
        d.m01 = 0.0f;
        d.m02 = 0.0f;
        d.m03 = 0.0f;
        d.m10 = 0.0f;
        d.m11 = scalar;
        d.m12 = 0.0f;
        d.m13 = 0.0f;
        d.properties = 0;
        return d;
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Float2x4 mul_general_fma(float scalar, @Mutated Float2x4 dest) {
        Float2x4Impl d = (Float2x4Impl) dest;
        d.m00 = scalar * this.m00;
        d.m01 = scalar * this.m01;
        d.m02 = scalar * this.m02;
        d.m03 = scalar * this.m03;
        d.m10 = scalar * this.m10;
        d.m11 = scalar * this.m11;
        d.m12 = scalar * this.m12;
        d.m13 = scalar * this.m13;
        d.properties = 0;
        return d;
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Float2x4 mul_general_mulAdd(float scalar, @Mutated Float2x4 dest) {
        Float2x4Impl d = (Float2x4Impl) dest;
        d.m00 = scalar * this.m00;
        d.m01 = scalar * this.m01;
        d.m02 = scalar * this.m02;
        d.m03 = scalar * this.m03;
        d.m10 = scalar * this.m10;
        d.m11 = scalar * this.m11;
        d.m12 = scalar * this.m12;
        d.m13 = scalar * this.m13;
        d.properties = 0;
        return d;
    }

    /**
     * Multiply each component of this matrix by {@code scalar} and store the result in
     * {@code dest}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param scalar the factor to multiply each component by
     * @param dest will hold the result
     * @return dest
     */
    public Float2x4 mul(float scalar, @Mutated Float2x4 dest) {
        if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) return mul_identity(scalar, dest);
        return (org.joml2.internal.FmaSwitch.ON ? mul_general_fma(scalar, dest) : mul_general_mulAdd(scalar, dest));
    }

    /**
     * Multiply each component of this matrix by {@code scalar}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param scalar the factor to multiply each component by
     * @return this (a new instance when {@code Joml.RETURN_NEW} is enabled)
     */
    @Mutated public Float2x4 mul(float scalar) {
        if (org.joml2.internal.FmaSwitch.ON) {
            if (Joml.RETURN_NEW) return mul(scalar, Joml.float2x4());
            if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) {
                this.m00 = scalar;
                this.m11 = scalar;
                this.properties = 0;
                return this;
            }
            return mul_general_fma(scalar, this);
        } else {
            if (Joml.RETURN_NEW) return mul(scalar, Joml.float2x4());
            if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) {
                this.m00 = scalar;
                this.m11 = scalar;
                this.properties = 0;
                return this;
            }
            return mul_general_mulAdd(scalar, this);
        }
    }

    /**
     * Multiply each component of this matrix by {@code scalar} and store the result in
     * {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param scalar the factor to multiply each component by
     * @param dest will hold the result
     * @return dest
     */
    public Double2x4 mul(float scalar, @Mutated Double2x4 dest) {
        Double2x4Impl d = (Double2x4Impl) dest;
        d.m00 = scalar * this.m00;
        d.m01 = scalar * this.m01;
        d.m02 = scalar * this.m02;
        d.m03 = scalar * this.m03;
        d.m10 = scalar * this.m10;
        d.m11 = scalar * this.m11;
        d.m12 = scalar * this.m12;
        d.m13 = scalar * this.m13;
        d.properties = 0;
        return d;
    }

    /**
     * Negate this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param dest will hold the result
     * @return dest
     */
    public Float2x4 negate(@Mutated Float2x4 dest) {
        Float2x4Impl d = (Float2x4Impl) dest;
        d.m00 = -this.m00;
        d.m01 = -this.m01;
        d.m02 = -this.m02;
        d.m03 = -this.m03;
        d.m10 = -this.m10;
        d.m11 = -this.m11;
        d.m12 = -this.m12;
        d.m13 = -this.m13;
        d.properties = 0;
        return d;
    }

    /**
     * Negate this matrix and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param dest will hold the result
     * @return dest
     */
    public Double2x4 negate(@Mutated Double2x4 dest) {
        Double2x4Impl d = (Double2x4Impl) dest;
        d.m00 = -this.m00;
        d.m01 = -this.m01;
        d.m02 = -this.m02;
        d.m03 = -this.m03;
        d.m10 = -this.m10;
        d.m11 = -this.m11;
        d.m12 = -this.m12;
        d.m13 = -this.m13;
        d.properties = 0;
        return d;
    }

    /**
     * Subtract {@code other} from this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the matrix to subtract
     * @param dest will hold the result
     * @return dest
     */
    public Float2x4 sub(Float2x4R other, @Mutated Float2x4 dest) {
        Float2x4Impl d = (Float2x4Impl) dest;
        Float2x4Impl otherImpl = (Float2x4Impl) other;
        d.m00 = this.m00 - otherImpl.m00;
        d.m01 = this.m01 - otherImpl.m01;
        d.m02 = this.m02 - otherImpl.m02;
        d.m03 = this.m03 - otherImpl.m03;
        d.m10 = this.m10 - otherImpl.m10;
        d.m11 = this.m11 - otherImpl.m11;
        d.m12 = this.m12 - otherImpl.m12;
        d.m13 = this.m13 - otherImpl.m13;
        d.properties = 0;
        return d;
    }

    /**
     * Subtract {@code other} from this matrix and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the matrix to subtract
     * @param dest will hold the result
     * @return dest
     */
    public Double2x4 sub(Float2x4R other, @Mutated Double2x4 dest) {
        Float2x4Impl otherImpl = (Float2x4Impl) other;
        float m00 = otherImpl.m00;
        float m01 = otherImpl.m01;
        float m02 = otherImpl.m02;
        float m03 = otherImpl.m03;
        float m10 = otherImpl.m10;
        float m11 = otherImpl.m11;
        float m12 = otherImpl.m12;
        float m13 = otherImpl.m13;
        Double2x4Impl d = (Double2x4Impl) dest;
        d.m00 = this.m00 - m00;
        d.m01 = this.m01 - m01;
        d.m02 = this.m02 - m02;
        d.m03 = this.m03 - m03;
        d.m10 = this.m10 - m10;
        d.m11 = this.m11 - m11;
        d.m12 = this.m12 - m12;
        d.m13 = this.m13 - m13;
        d.properties = 0;
        return d;
    }

    /**
     * Subtract ({@code m00}, {@code m01}, {@code m02}, {@code m03}, {@code m10}, {@code m11},
     * {@code m12}, {@code m13}) from this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m02 the element in row 0, column 2 of the matrix
     * @param m03 the element in row 0, column 3 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @param m13 the element in row 1, column 3 of the matrix
     * @param dest will hold the result
     * @return dest
     */
    public Float2x4 sub(float m00, float m01, float m02, float m03, float m10, float m11, float m12, float m13, @Mutated Float2x4 dest) {
        Float2x4Impl d = (Float2x4Impl) dest;
        d.m00 = this.m00 - m00;
        d.m01 = this.m01 - m01;
        d.m02 = this.m02 - m02;
        d.m03 = this.m03 - m03;
        d.m10 = this.m10 - m10;
        d.m11 = this.m11 - m11;
        d.m12 = this.m12 - m12;
        d.m13 = this.m13 - m13;
        d.properties = 0;
        return d;
    }

    /**
     * Subtract ({@code m00}, {@code m01}, {@code m02}, {@code m03}, {@code m10}, {@code m11},
     * {@code m12}, {@code m13}) from this matrix and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m02 the element in row 0, column 2 of the matrix
     * @param m03 the element in row 0, column 3 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @param m13 the element in row 1, column 3 of the matrix
     * @param dest will hold the result
     * @return dest
     */
    public Double2x4 sub(float m00, float m01, float m02, float m03, float m10, float m11, float m12, float m13, @Mutated Double2x4 dest) {
        Double2x4Impl d = (Double2x4Impl) dest;
        d.m00 = this.m00 - m00;
        d.m01 = this.m01 - m01;
        d.m02 = this.m02 - m02;
        d.m03 = this.m03 - m03;
        d.m10 = this.m10 - m10;
        d.m11 = this.m11 - m11;
        d.m12 = this.m12 - m12;
        d.m13 = this.m13 - m13;
        d.properties = 0;
        return d;
    }

    /**
     * Set this matrix to the given values.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param v the matrix to copy
     * @return this
     */
    @Mutated public Float2x4 set(Float2x4R v) {
        Float2x4Impl vImpl = (Float2x4Impl) v;
        this.m00 = vImpl.m00;
        this.m01 = vImpl.m01;
        this.m02 = vImpl.m02;
        this.m03 = vImpl.m03;
        this.m10 = vImpl.m10;
        this.m11 = vImpl.m11;
        this.m12 = vImpl.m12;
        this.m13 = vImpl.m13;
        this.properties = ((Float2x4Impl) v).properties;
        return this;
    }

    /**
     * Set this matrix to the given values.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m02 the element in row 0, column 2 of the matrix
     * @param m03 the element in row 0, column 3 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @param m13 the element in row 1, column 3 of the matrix
     * @return this
     */
    @Mutated public Float2x4 set(float m00, float m01, float m02, float m03, float m10, float m11, float m12, float m13) {
        this.m00 = m00;
        this.m01 = m01;
        this.m02 = m02;
        this.m03 = m03;
        this.m10 = m10;
        this.m11 = m11;
        this.m12 = m12;
        this.m13 = m13;
        this.properties = determineProperties();
        return this;
    }

    /**
     * Convert this matrix to {@code double} precision and store the result in {@code dest}.
     * <p>
     * The cached property bits are kept: the identity converts exactly.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param dest will hold the result
     * @return dest
     */
    public Double2x4 toDouble(@Mutated Double2x4 dest) {
        Double2x4Impl d = (Double2x4Impl) dest;
        d.m00 = this.m00;
        d.m01 = this.m01;
        d.m02 = this.m02;
        d.m03 = this.m03;
        d.m10 = this.m10;
        d.m11 = this.m11;
        d.m12 = this.m12;
        d.m13 = this.m13;
        d.properties = this.properties;
        return d;
    }

    /**
     * Set this matrix to the identity.
     * <p>
     * Valid input: the method reads no input.
     *
     * @return this
     */
    @Mutated public Float2x4 makeIdentity() {
        this.m00 = 1.0f;
        this.m01 = 0.0f;
        this.m02 = 0.0f;
        this.m03 = 0.0f;
        this.m10 = 0.0f;
        this.m11 = 1.0f;
        this.m12 = 0.0f;
        this.m13 = 0.0f;
        this.properties = Joml.BIT_IDENTITY;
        return this;
    }

    /**
     * Linearly interpolate between this matrix and {@code other} using the interpolation factor
     * {@code t} and store the result in {@code dest}.
     * <p>
     * The interpolation starts at this matrix (interpolation factor {@code 0}) and ends at
     * {@code other} (interpolation factor {@code 1}). Each linearly interpolated component is
     * {@code this + (other - this) * t}, as in JOML and glMatrix: monotone in {@code t} and exact
     * at {@code 0}, but at {@code 1} exact only up to the rounding of {@code other - this}, which
     * shows when this component is much larger in magnitude than the other one (1e8 towards 1 ends
     * at 0).
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the matrix to interpolate towards
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @param dest will hold the result
     * @return dest
     */
    public Float2x4 lerp(Float2x4R other, float t, @Mutated Float2x4 dest) {
        Float2x4Impl otherImpl = (Float2x4Impl) other;
        if (!org.joml2.internal.FmaSwitch.ON) return lerp_mulAdd(other, t, dest);
        Float2x4Impl d = (Float2x4Impl) dest;
        d.m00 = java.lang.Math.fma(t, otherImpl.m00 - this.m00, this.m00);
        d.m01 = java.lang.Math.fma(t, otherImpl.m01 - this.m01, this.m01);
        d.m02 = java.lang.Math.fma(t, otherImpl.m02 - this.m02, this.m02);
        d.m03 = java.lang.Math.fma(t, otherImpl.m03 - this.m03, this.m03);
        d.m10 = java.lang.Math.fma(t, otherImpl.m10 - this.m10, this.m10);
        d.m11 = java.lang.Math.fma(t, otherImpl.m11 - this.m11, this.m11);
        d.m12 = java.lang.Math.fma(t, otherImpl.m12 - this.m12, this.m12);
        d.m13 = java.lang.Math.fma(t, otherImpl.m13 - this.m13, this.m13);
        d.properties = this.properties & ((Float2x4Impl) other).properties;
        return d;
    }

    /** {@code lerp} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float2x4 lerp_mulAdd(Float2x4R other, float t, @Mutated Float2x4 dest) {
        Float2x4Impl d = (Float2x4Impl) dest;
        Float2x4Impl otherImpl = (Float2x4Impl) other;
        d.m00 = ((t) * (otherImpl.m00 - this.m00) + (this.m00));
        d.m01 = ((t) * (otherImpl.m01 - this.m01) + (this.m01));
        d.m02 = ((t) * (otherImpl.m02 - this.m02) + (this.m02));
        d.m03 = ((t) * (otherImpl.m03 - this.m03) + (this.m03));
        d.m10 = ((t) * (otherImpl.m10 - this.m10) + (this.m10));
        d.m11 = ((t) * (otherImpl.m11 - this.m11) + (this.m11));
        d.m12 = ((t) * (otherImpl.m12 - this.m12) + (this.m12));
        d.m13 = ((t) * (otherImpl.m13 - this.m13) + (this.m13));
        d.properties = this.properties & ((Float2x4Impl) other).properties;
        return d;
    }

    /**
     * Linearly interpolate between this matrix and {@code other} using the interpolation factor
     * {@code t} and store the result in {@code dest}.
     * <p>
     * The interpolation starts at this matrix (interpolation factor {@code 0}) and ends at
     * {@code other} (interpolation factor {@code 1}). Each linearly interpolated component is
     * {@code this + (other - this) * t}, as in JOML and glMatrix: monotone in {@code t} and exact
     * at {@code 0}, but at {@code 1} exact only up to the rounding of {@code other - this}, which
     * shows when this component is much larger in magnitude than the other one (1e8 towards 1 ends
     * at 0).
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the matrix to interpolate towards
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @param dest will hold the result
     * @return dest
     */
    public Double2x4 lerp(Float2x4R other, float t, @Mutated Double2x4 dest) {
        Float2x4Impl otherImpl = (Float2x4Impl) other;
        float m00 = otherImpl.m00;
        float m01 = otherImpl.m01;
        float m02 = otherImpl.m02;
        float m03 = otherImpl.m03;
        float m10 = otherImpl.m10;
        float m11 = otherImpl.m11;
        float m12 = otherImpl.m12;
        float m13 = otherImpl.m13;
        if (!org.joml2.internal.FmaSwitch.ON) return lerp_mulAdd(m00, m01, m02, m03, m10, m11, m12, m13, t, dest);
        Double2x4Impl d = (Double2x4Impl) dest;
        d.m00 = java.lang.Math.fma(t, m00 - this.m00, this.m00);
        d.m01 = java.lang.Math.fma(t, m01 - this.m01, this.m01);
        d.m02 = java.lang.Math.fma(t, m02 - this.m02, this.m02);
        d.m03 = java.lang.Math.fma(t, m03 - this.m03, this.m03);
        d.m10 = java.lang.Math.fma(t, m10 - this.m10, this.m10);
        d.m11 = java.lang.Math.fma(t, m11 - this.m11, this.m11);
        d.m12 = java.lang.Math.fma(t, m12 - this.m12, this.m12);
        d.m13 = java.lang.Math.fma(t, m13 - this.m13, this.m13);
        d.properties = 0;
        return d;
    }

    /**
     * Linearly interpolate between this matrix and ({@code m00}, {@code m01}, {@code m02},
     * {@code m03}, {@code m10}, {@code m11}, {@code m12}, {@code m13}) using the interpolation
     * factor {@code t} and store the result in {@code dest}.
     * <p>
     * The interpolation starts at this matrix (interpolation factor {@code 0}) and ends at
     * ({@code m00}, {@code m01}, {@code m02}, {@code m03}, {@code m10}, {@code m11}, {@code m12},
     * {@code m13}) (interpolation factor {@code 1}). Each linearly interpolated component is
     * {@code this + (other - this) * t}, as in JOML and glMatrix: monotone in {@code t} and exact
     * at {@code 0}, but at {@code 1} exact only up to the rounding of {@code other - this}, which
     * shows when this component is much larger in magnitude than the other one (1e8 towards 1 ends
     * at 0).
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m02 the element in row 0, column 2 of the matrix
     * @param m03 the element in row 0, column 3 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @param m13 the element in row 1, column 3 of the matrix
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @param dest will hold the result
     * @return dest
     */
    public Float2x4 lerp(float m00, float m01, float m02, float m03, float m10, float m11, float m12, float m13, float t, @Mutated Float2x4 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return lerp_mulAdd(m00, m01, m02, m03, m10, m11, m12, m13, t, dest);
        Float2x4Impl d = (Float2x4Impl) dest;
        d.m00 = java.lang.Math.fma(t, m00 - this.m00, this.m00);
        d.m01 = java.lang.Math.fma(t, m01 - this.m01, this.m01);
        d.m02 = java.lang.Math.fma(t, m02 - this.m02, this.m02);
        d.m03 = java.lang.Math.fma(t, m03 - this.m03, this.m03);
        d.m10 = java.lang.Math.fma(t, m10 - this.m10, this.m10);
        d.m11 = java.lang.Math.fma(t, m11 - this.m11, this.m11);
        d.m12 = java.lang.Math.fma(t, m12 - this.m12, this.m12);
        d.m13 = java.lang.Math.fma(t, m13 - this.m13, this.m13);
        d.properties = 0;
        return d;
    }

    /** {@code lerp} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float2x4 lerp_mulAdd(float m00, float m01, float m02, float m03, float m10, float m11, float m12, float m13, float t, @Mutated Float2x4 dest) {
        Float2x4Impl d = (Float2x4Impl) dest;
        d.m00 = ((t) * (m00 - this.m00) + (this.m00));
        d.m01 = ((t) * (m01 - this.m01) + (this.m01));
        d.m02 = ((t) * (m02 - this.m02) + (this.m02));
        d.m03 = ((t) * (m03 - this.m03) + (this.m03));
        d.m10 = ((t) * (m10 - this.m10) + (this.m10));
        d.m11 = ((t) * (m11 - this.m11) + (this.m11));
        d.m12 = ((t) * (m12 - this.m12) + (this.m12));
        d.m13 = ((t) * (m13 - this.m13) + (this.m13));
        d.properties = 0;
        return d;
    }

    /**
     * Linearly interpolate between this matrix and ({@code m00}, {@code m01}, {@code m02},
     * {@code m03}, {@code m10}, {@code m11}, {@code m12}, {@code m13}) using the interpolation
     * factor {@code t} and store the result in {@code dest}.
     * <p>
     * The interpolation starts at this matrix (interpolation factor {@code 0}) and ends at
     * ({@code m00}, {@code m01}, {@code m02}, {@code m03}, {@code m10}, {@code m11}, {@code m12},
     * {@code m13}) (interpolation factor {@code 1}). Each linearly interpolated component is
     * {@code this + (other - this) * t}, as in JOML and glMatrix: monotone in {@code t} and exact
     * at {@code 0}, but at {@code 1} exact only up to the rounding of {@code other - this}, which
     * shows when this component is much larger in magnitude than the other one (1e8 towards 1 ends
     * at 0).
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m02 the element in row 0, column 2 of the matrix
     * @param m03 the element in row 0, column 3 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @param m13 the element in row 1, column 3 of the matrix
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @param dest will hold the result
     * @return dest
     */
    public Double2x4 lerp(float m00, float m01, float m02, float m03, float m10, float m11, float m12, float m13, float t, @Mutated Double2x4 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return lerp_mulAdd(m00, m01, m02, m03, m10, m11, m12, m13, t, dest);
        Double2x4Impl d = (Double2x4Impl) dest;
        d.m00 = java.lang.Math.fma(t, m00 - this.m00, this.m00);
        d.m01 = java.lang.Math.fma(t, m01 - this.m01, this.m01);
        d.m02 = java.lang.Math.fma(t, m02 - this.m02, this.m02);
        d.m03 = java.lang.Math.fma(t, m03 - this.m03, this.m03);
        d.m10 = java.lang.Math.fma(t, m10 - this.m10, this.m10);
        d.m11 = java.lang.Math.fma(t, m11 - this.m11, this.m11);
        d.m12 = java.lang.Math.fma(t, m12 - this.m12, this.m12);
        d.m13 = java.lang.Math.fma(t, m13 - this.m13, this.m13);
        d.properties = 0;
        return d;
    }

    /** {@code lerp} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double2x4 lerp_mulAdd(float m00, float m01, float m02, float m03, float m10, float m11, float m12, float m13, float t, @Mutated Double2x4 dest) {
        Double2x4Impl d = (Double2x4Impl) dest;
        d.m00 = ((t) * (m00 - this.m00) + (this.m00));
        d.m01 = ((t) * (m01 - this.m01) + (this.m01));
        d.m02 = ((t) * (m02 - this.m02) + (this.m02));
        d.m03 = ((t) * (m03 - this.m03) + (this.m03));
        d.m10 = ((t) * (m10 - this.m10) + (this.m10));
        d.m11 = ((t) * (m11 - this.m11) + (this.m11));
        d.m12 = ((t) * (m12 - this.m12) + (this.m12));
        d.m13 = ((t) * (m13 - this.m13) + (this.m13));
        d.properties = 0;
        return d;
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Float2x4 mul_general_fma(Float2x4R right, @Mutated Float2x4 dest) {
        Float2x4Impl d = (Float2x4Impl) dest;
        Float2x4Impl rightImpl = (Float2x4Impl) right;
        float _rd0 = rightImpl.m00;
        float _rd1 = rightImpl.m01;
        float _rd2 = rightImpl.m02;
        float _rd3 = rightImpl.m03;
        float _rd4 = this.m00;
        float _rd5 = this.m01;
        float _rd6 = this.m10;
        float _rd7 = this.m11;
        d.m00 = java.lang.Math.fma(_rd0, _rd4, rightImpl.m10 * _rd5);
        d.m01 = java.lang.Math.fma(_rd1, _rd4, rightImpl.m11 * _rd5);
        d.m02 = java.lang.Math.fma(_rd2, _rd4, java.lang.Math.fma(rightImpl.m12, _rd5, this.m02));
        d.m03 = java.lang.Math.fma(_rd3, _rd4, java.lang.Math.fma(rightImpl.m13, _rd5, this.m03));
        d.m10 = java.lang.Math.fma(_rd0, _rd6, rightImpl.m10 * _rd7);
        d.m11 = java.lang.Math.fma(_rd1, _rd6, rightImpl.m11 * _rd7);
        d.m12 = java.lang.Math.fma(_rd2, _rd6, java.lang.Math.fma(rightImpl.m12, _rd7, this.m12));
        d.m13 = java.lang.Math.fma(_rd3, _rd6, java.lang.Math.fma(rightImpl.m13, _rd7, this.m13));
        d.properties = 0;
        return d;
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Float2x4 mul_general_mulAdd(Float2x4R right, @Mutated Float2x4 dest) {
        Float2x4Impl d = (Float2x4Impl) dest;
        Float2x4Impl rightImpl = (Float2x4Impl) right;
        float _rd0 = rightImpl.m00;
        float _rd1 = rightImpl.m01;
        float _rd2 = rightImpl.m02;
        float _rd3 = rightImpl.m03;
        float _rd4 = this.m00;
        float _rd5 = this.m01;
        float _rd6 = this.m10;
        float _rd7 = this.m11;
        d.m00 = ((_rd0) * (_rd4) + (rightImpl.m10 * _rd5));
        d.m01 = ((_rd1) * (_rd4) + (rightImpl.m11 * _rd5));
        d.m02 = ((_rd2) * (_rd4) + (((rightImpl.m12) * (_rd5) + (this.m02))));
        d.m03 = ((_rd3) * (_rd4) + (((rightImpl.m13) * (_rd5) + (this.m03))));
        d.m10 = ((_rd0) * (_rd6) + (rightImpl.m10 * _rd7));
        d.m11 = ((_rd1) * (_rd6) + (rightImpl.m11 * _rd7));
        d.m12 = ((_rd2) * (_rd6) + (((rightImpl.m12) * (_rd7) + (this.m12))));
        d.m13 = ((_rd3) * (_rd6) + (((rightImpl.m13) * (_rd7) + (this.m13))));
        d.properties = 0;
        return d;
    }

    /**
     * Multiply this matrix by {@code right} and store the result in {@code dest}.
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
     * @param dest will hold the result
     * @return dest
     */
    public Float2x4 mul(Float2x4R right, @Mutated Float2x4 dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) return dest.set(right);
            int q = ((Float2x4Impl) right).properties;
            if ((q & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) return dest.set(this);
            return mul_general_fma(right, dest);
        } else {
            if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) return dest.set(right);
            int q = ((Float2x4Impl) right).properties;
            if ((q & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) return dest.set(this);
            return mul_general_mulAdd(right, dest);
        }
    }

    /**
     * Multiply this matrix by {@code right}.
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
     * @return this (a new instance when {@code Joml.RETURN_NEW} is enabled)
     */
    @Mutated public Float2x4 mul(Float2x4R right) {
        if (org.joml2.internal.FmaSwitch.ON) {
            if (Joml.RETURN_NEW) return mul(right, Joml.float2x4());
            if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) return this.set(right);
            int q = ((Float2x4Impl) right).properties;
            if ((q & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) return this;
            return mul_general_fma(right, this);
        } else {
            if (Joml.RETURN_NEW) return mul(right, Joml.float2x4());
            if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) return this.set(right);
            int q = ((Float2x4Impl) right).properties;
            if ((q & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) return this;
            return mul_general_mulAdd(right, this);
        }
    }

    /**
     * Multiply this matrix by {@code right} and store the result in {@code dest}.
     * <p>
     * If {@code M} is {@code this} matrix and {@code R} the operand, then the new matrix will be
     * {@code M * R}. So when transforming a vector {@code v} with the new matrix by using
     * {@code M * R * v}, the transformation of the operand will be applied first.
     * <p>
     * Both operands are identity-extended to this matrix's square size for the multiplication, and
     * the product is projected back onto this shape.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param right the right operand
     * @param dest will hold the result
     * @return dest
     */
    public Double2x4 mul(Float2x4R right, @Mutated Double2x4 dest) {
        Float2x4Impl rightImpl = (Float2x4Impl) right;
        float m00 = rightImpl.m00;
        float m01 = rightImpl.m01;
        float m02 = rightImpl.m02;
        float m03 = rightImpl.m03;
        float m10 = rightImpl.m10;
        float m11 = rightImpl.m11;
        float m12 = rightImpl.m12;
        float m13 = rightImpl.m13;
        if (!org.joml2.internal.FmaSwitch.ON) return mul_mulAdd(m00, m01, m02, m03, m10, m11, m12, m13, dest);
        Double2x4Impl d = (Double2x4Impl) dest;
        d.m00 = java.lang.Math.fma(m00, this.m00, m10 * this.m01);
        d.m01 = java.lang.Math.fma(m01, this.m00, m11 * this.m01);
        d.m02 = java.lang.Math.fma(m02, this.m00, java.lang.Math.fma(m12, this.m01, this.m02));
        d.m03 = java.lang.Math.fma(m03, this.m00, java.lang.Math.fma(m13, this.m01, this.m03));
        d.m10 = java.lang.Math.fma(m00, this.m10, m10 * this.m11);
        d.m11 = java.lang.Math.fma(m01, this.m10, m11 * this.m11);
        d.m12 = java.lang.Math.fma(m02, this.m10, java.lang.Math.fma(m12, this.m11, this.m12));
        d.m13 = java.lang.Math.fma(m03, this.m10, java.lang.Math.fma(m13, this.m11, this.m13));
        d.properties = 0;
        return d;
    }

    /**
     * Multiply this matrix by ({@code m00}, {@code m01}, {@code m02}, {@code m03}, {@code m10},
     * {@code m11}, {@code m12}, {@code m13}) and store the result in {@code dest}.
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
     * @param m03 the element in row 0, column 3 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @param m13 the element in row 1, column 3 of the matrix
     * @param dest will hold the result
     * @return dest
     */
    public Float2x4 mul(float m00, float m01, float m02, float m03, float m10, float m11, float m12, float m13, @Mutated Float2x4 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return mul_mulAdd(m00, m01, m02, m03, m10, m11, m12, m13, dest);
        Float2x4Impl d = (Float2x4Impl) dest;
        float _rd0 = this.m00;
        float _rd1 = this.m01;
        float _rd2 = this.m10;
        float _rd3 = this.m11;
        d.m00 = java.lang.Math.fma(m00, _rd0, m10 * _rd1);
        d.m01 = java.lang.Math.fma(m01, _rd0, m11 * _rd1);
        d.m02 = java.lang.Math.fma(m02, _rd0, java.lang.Math.fma(m12, _rd1, this.m02));
        d.m03 = java.lang.Math.fma(m03, _rd0, java.lang.Math.fma(m13, _rd1, this.m03));
        d.m10 = java.lang.Math.fma(m00, _rd2, m10 * _rd3);
        d.m11 = java.lang.Math.fma(m01, _rd2, m11 * _rd3);
        d.m12 = java.lang.Math.fma(m02, _rd2, java.lang.Math.fma(m12, _rd3, this.m12));
        d.m13 = java.lang.Math.fma(m03, _rd2, java.lang.Math.fma(m13, _rd3, this.m13));
        d.properties = 0;
        return d;
    }

    /** {@code mul} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float2x4 mul_mulAdd(float m00, float m01, float m02, float m03, float m10, float m11, float m12, float m13, @Mutated Float2x4 dest) {
        Float2x4Impl d = (Float2x4Impl) dest;
        float _rd0 = this.m00;
        float _rd1 = this.m01;
        float _rd2 = this.m10;
        float _rd3 = this.m11;
        d.m00 = ((m00) * (_rd0) + (m10 * _rd1));
        d.m01 = ((m01) * (_rd0) + (m11 * _rd1));
        d.m02 = ((m02) * (_rd0) + (((m12) * (_rd1) + (this.m02))));
        d.m03 = ((m03) * (_rd0) + (((m13) * (_rd1) + (this.m03))));
        d.m10 = ((m00) * (_rd2) + (m10 * _rd3));
        d.m11 = ((m01) * (_rd2) + (m11 * _rd3));
        d.m12 = ((m02) * (_rd2) + (((m12) * (_rd3) + (this.m12))));
        d.m13 = ((m03) * (_rd2) + (((m13) * (_rd3) + (this.m13))));
        d.properties = 0;
        return d;
    }

    /**
     * Multiply this matrix by ({@code m00}, {@code m01}, {@code m02}, {@code m03}, {@code m10},
     * {@code m11}, {@code m12}, {@code m13}) and store the result in {@code dest}.
     * <p>
     * If {@code M} is {@code this} matrix and {@code R} the operand, then the new matrix will be
     * {@code M * R}. So when transforming a vector {@code v} with the new matrix by using
     * {@code M * R * v}, the transformation of the operand will be applied first.
     * <p>
     * Both operands are identity-extended to this matrix's square size for the multiplication, and
     * the product is projected back onto this shape.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m02 the element in row 0, column 2 of the matrix
     * @param m03 the element in row 0, column 3 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @param m13 the element in row 1, column 3 of the matrix
     * @param dest will hold the result
     * @return dest
     */
    public Double2x4 mul(float m00, float m01, float m02, float m03, float m10, float m11, float m12, float m13, @Mutated Double2x4 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return mul_mulAdd(m00, m01, m02, m03, m10, m11, m12, m13, dest);
        Double2x4Impl d = (Double2x4Impl) dest;
        d.m00 = java.lang.Math.fma(m00, this.m00, m10 * this.m01);
        d.m01 = java.lang.Math.fma(m01, this.m00, m11 * this.m01);
        d.m02 = java.lang.Math.fma(m02, this.m00, java.lang.Math.fma(m12, this.m01, this.m02));
        d.m03 = java.lang.Math.fma(m03, this.m00, java.lang.Math.fma(m13, this.m01, this.m03));
        d.m10 = java.lang.Math.fma(m00, this.m10, m10 * this.m11);
        d.m11 = java.lang.Math.fma(m01, this.m10, m11 * this.m11);
        d.m12 = java.lang.Math.fma(m02, this.m10, java.lang.Math.fma(m12, this.m11, this.m12));
        d.m13 = java.lang.Math.fma(m03, this.m10, java.lang.Math.fma(m13, this.m11, this.m13));
        d.properties = 0;
        return d;
    }

    /** {@code mul} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double2x4 mul_mulAdd(float m00, float m01, float m02, float m03, float m10, float m11, float m12, float m13, @Mutated Double2x4 dest) {
        Double2x4Impl d = (Double2x4Impl) dest;
        d.m00 = ((m00) * (this.m00) + (m10 * this.m01));
        d.m01 = ((m01) * (this.m00) + (m11 * this.m01));
        d.m02 = ((m02) * (this.m00) + (((m12) * (this.m01) + (this.m02))));
        d.m03 = ((m03) * (this.m00) + (((m13) * (this.m01) + (this.m03))));
        d.m10 = ((m00) * (this.m10) + (m10 * this.m11));
        d.m11 = ((m01) * (this.m10) + (m11 * this.m11));
        d.m12 = ((m02) * (this.m10) + (((m12) * (this.m11) + (this.m12))));
        d.m13 = ((m03) * (this.m10) + (((m13) * (this.m11) + (this.m13))));
        d.properties = 0;
        return d;
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Float2x4 preMul_general_fma(Float2x4R other, @Mutated Float2x4 dest) {
        Float2x4Impl d = (Float2x4Impl) dest;
        Float2x4Impl otherImpl = (Float2x4Impl) other;
        float _rd0 = otherImpl.m00;
        float _rd1 = otherImpl.m01;
        float _rd2 = otherImpl.m10;
        float _rd3 = otherImpl.m11;
        float _rd4 = this.m00;
        float _rd5 = this.m01;
        float _rd6 = this.m02;
        float _rd7 = this.m03;
        d.m00 = java.lang.Math.fma(_rd0, _rd4, _rd1 * this.m10);
        d.m01 = java.lang.Math.fma(_rd0, _rd5, _rd1 * this.m11);
        d.m02 = java.lang.Math.fma(_rd0, _rd6, java.lang.Math.fma(_rd1, this.m12, otherImpl.m02));
        d.m03 = java.lang.Math.fma(_rd0, _rd7, java.lang.Math.fma(_rd1, this.m13, otherImpl.m03));
        d.m10 = java.lang.Math.fma(_rd2, _rd4, _rd3 * this.m10);
        d.m11 = java.lang.Math.fma(_rd2, _rd5, _rd3 * this.m11);
        d.m12 = java.lang.Math.fma(_rd2, _rd6, java.lang.Math.fma(_rd3, this.m12, otherImpl.m12));
        d.m13 = java.lang.Math.fma(_rd2, _rd7, java.lang.Math.fma(_rd3, this.m13, otherImpl.m13));
        d.properties = 0;
        return d;
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Float2x4 preMul_general_mulAdd(Float2x4R other, @Mutated Float2x4 dest) {
        Float2x4Impl d = (Float2x4Impl) dest;
        Float2x4Impl otherImpl = (Float2x4Impl) other;
        float _rd0 = otherImpl.m00;
        float _rd1 = otherImpl.m01;
        float _rd2 = otherImpl.m10;
        float _rd3 = otherImpl.m11;
        float _rd4 = this.m00;
        float _rd5 = this.m01;
        float _rd6 = this.m02;
        float _rd7 = this.m03;
        d.m00 = ((_rd0) * (_rd4) + (_rd1 * this.m10));
        d.m01 = ((_rd0) * (_rd5) + (_rd1 * this.m11));
        d.m02 = ((_rd0) * (_rd6) + (((_rd1) * (this.m12) + (otherImpl.m02))));
        d.m03 = ((_rd0) * (_rd7) + (((_rd1) * (this.m13) + (otherImpl.m03))));
        d.m10 = ((_rd2) * (_rd4) + (_rd3 * this.m10));
        d.m11 = ((_rd2) * (_rd5) + (_rd3 * this.m11));
        d.m12 = ((_rd2) * (_rd6) + (((_rd3) * (this.m12) + (otherImpl.m12))));
        d.m13 = ((_rd2) * (_rd7) + (((_rd3) * (this.m13) + (otherImpl.m13))));
        d.properties = 0;
        return d;
    }

    /**
     * Pre-multiply the transformation {@code other} onto this matrix and store the result in
     * {@code dest}.
     * <p>
     * If {@code M} is {@code this} matrix and {@code T} the given transformation matrix, then the
     * new matrix will be {@code T * M}. So when transforming a vector {@code v} with the new matrix
     * by using {@code T * M * v}, the given transformation will be applied last.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the left operand
     * @param dest will hold the result
     * @return dest
     */
    public Float2x4 preMul(Float2x4R other, @Mutated Float2x4 dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) return dest.set(other);
            int q = ((Float2x4Impl) other).properties;
            if ((q & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) return dest.set(this);
            return preMul_general_fma(other, dest);
        } else {
            if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) return dest.set(other);
            int q = ((Float2x4Impl) other).properties;
            if ((q & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) return dest.set(this);
            return preMul_general_mulAdd(other, dest);
        }
    }

    /**
     * Pre-multiply the transformation {@code other} onto this matrix.
     * <p>
     * If {@code M} is {@code this} matrix and {@code T} the given transformation matrix, then the
     * new matrix will be {@code T * M}. So when transforming a vector {@code v} with the new matrix
     * by using {@code T * M * v}, the given transformation will be applied last.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the left operand
     * @return this (a new instance when {@code Joml.RETURN_NEW} is enabled)
     */
    @Mutated public Float2x4 preMul(Float2x4R other) {
        if (org.joml2.internal.FmaSwitch.ON) {
            if (Joml.RETURN_NEW) return preMul(other, Joml.float2x4());
            if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) return this.set(other);
            int q = ((Float2x4Impl) other).properties;
            if ((q & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) return this;
            return preMul_general_fma(other, this);
        } else {
            if (Joml.RETURN_NEW) return preMul(other, Joml.float2x4());
            if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) return this.set(other);
            int q = ((Float2x4Impl) other).properties;
            if ((q & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) return this;
            return preMul_general_mulAdd(other, this);
        }
    }

    /**
     * Pre-multiply the transformation {@code other} onto this matrix and store the result in
     * {@code dest}.
     * <p>
     * If {@code M} is {@code this} matrix and {@code T} the given transformation matrix, then the
     * new matrix will be {@code T * M}. So when transforming a vector {@code v} with the new matrix
     * by using {@code T * M * v}, the given transformation will be applied last.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the left operand
     * @param dest will hold the result
     * @return dest
     */
    public Double2x4 preMul(Float2x4R other, @Mutated Double2x4 dest) {
        Float2x4Impl otherImpl = (Float2x4Impl) other;
        float m00 = otherImpl.m00;
        float m01 = otherImpl.m01;
        float m02 = otherImpl.m02;
        float m03 = otherImpl.m03;
        float m10 = otherImpl.m10;
        float m11 = otherImpl.m11;
        float m12 = otherImpl.m12;
        float m13 = otherImpl.m13;
        if (!org.joml2.internal.FmaSwitch.ON) return preMul_mulAdd(m00, m01, m02, m03, m10, m11, m12, m13, dest);
        Double2x4Impl d = (Double2x4Impl) dest;
        d.m00 = java.lang.Math.fma(m00, this.m00, m01 * this.m10);
        d.m01 = java.lang.Math.fma(m00, this.m01, m01 * this.m11);
        d.m02 = java.lang.Math.fma(m00, this.m02, java.lang.Math.fma(m01, this.m12, m02));
        d.m03 = java.lang.Math.fma(m00, this.m03, java.lang.Math.fma(m01, this.m13, m03));
        d.m10 = java.lang.Math.fma(m10, this.m00, m11 * this.m10);
        d.m11 = java.lang.Math.fma(m10, this.m01, m11 * this.m11);
        d.m12 = java.lang.Math.fma(m10, this.m02, java.lang.Math.fma(m11, this.m12, m12));
        d.m13 = java.lang.Math.fma(m10, this.m03, java.lang.Math.fma(m11, this.m13, m13));
        d.properties = 0;
        return d;
    }

    /**
     * Pre-multiply the transformation ({@code m00}, {@code m01}, {@code m02}, {@code m03},
     * {@code m10}, {@code m11}, {@code m12}, {@code m13}) onto this matrix and store the result in
     * {@code dest}.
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
     * @param m03 the element in row 0, column 3 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @param m13 the element in row 1, column 3 of the matrix
     * @param dest will hold the result
     * @return dest
     */
    public Float2x4 preMul(float m00, float m01, float m02, float m03, float m10, float m11, float m12, float m13, @Mutated Float2x4 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return preMul_mulAdd(m00, m01, m02, m03, m10, m11, m12, m13, dest);
        Float2x4Impl d = (Float2x4Impl) dest;
        float _rd0 = this.m00;
        float _rd1 = this.m01;
        float _rd2 = this.m02;
        float _rd3 = this.m03;
        d.m00 = java.lang.Math.fma(m00, _rd0, m01 * this.m10);
        d.m01 = java.lang.Math.fma(m00, _rd1, m01 * this.m11);
        d.m02 = java.lang.Math.fma(m00, _rd2, java.lang.Math.fma(m01, this.m12, m02));
        d.m03 = java.lang.Math.fma(m00, _rd3, java.lang.Math.fma(m01, this.m13, m03));
        d.m10 = java.lang.Math.fma(m10, _rd0, m11 * this.m10);
        d.m11 = java.lang.Math.fma(m10, _rd1, m11 * this.m11);
        d.m12 = java.lang.Math.fma(m10, _rd2, java.lang.Math.fma(m11, this.m12, m12));
        d.m13 = java.lang.Math.fma(m10, _rd3, java.lang.Math.fma(m11, this.m13, m13));
        d.properties = 0;
        return d;
    }

    /** {@code preMul} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float2x4 preMul_mulAdd(float m00, float m01, float m02, float m03, float m10, float m11, float m12, float m13, @Mutated Float2x4 dest) {
        Float2x4Impl d = (Float2x4Impl) dest;
        float _rd0 = this.m00;
        float _rd1 = this.m01;
        float _rd2 = this.m02;
        float _rd3 = this.m03;
        d.m00 = ((m00) * (_rd0) + (m01 * this.m10));
        d.m01 = ((m00) * (_rd1) + (m01 * this.m11));
        d.m02 = ((m00) * (_rd2) + (((m01) * (this.m12) + (m02))));
        d.m03 = ((m00) * (_rd3) + (((m01) * (this.m13) + (m03))));
        d.m10 = ((m10) * (_rd0) + (m11 * this.m10));
        d.m11 = ((m10) * (_rd1) + (m11 * this.m11));
        d.m12 = ((m10) * (_rd2) + (((m11) * (this.m12) + (m12))));
        d.m13 = ((m10) * (_rd3) + (((m11) * (this.m13) + (m13))));
        d.properties = 0;
        return d;
    }

    /**
     * Pre-multiply the transformation ({@code m00}, {@code m01}, {@code m02}, {@code m03},
     * {@code m10}, {@code m11}, {@code m12}, {@code m13}) onto this matrix and store the result in
     * {@code dest}.
     * <p>
     * If {@code M} is {@code this} matrix and {@code T} the given transformation matrix, then the
     * new matrix will be {@code T * M}. So when transforming a vector {@code v} with the new matrix
     * by using {@code T * M * v}, the given transformation will be applied last.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m02 the element in row 0, column 2 of the matrix
     * @param m03 the element in row 0, column 3 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @param m13 the element in row 1, column 3 of the matrix
     * @param dest will hold the result
     * @return dest
     */
    public Double2x4 preMul(float m00, float m01, float m02, float m03, float m10, float m11, float m12, float m13, @Mutated Double2x4 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return preMul_mulAdd(m00, m01, m02, m03, m10, m11, m12, m13, dest);
        Double2x4Impl d = (Double2x4Impl) dest;
        d.m00 = java.lang.Math.fma(m00, this.m00, m01 * this.m10);
        d.m01 = java.lang.Math.fma(m00, this.m01, m01 * this.m11);
        d.m02 = java.lang.Math.fma(m00, this.m02, java.lang.Math.fma(m01, this.m12, m02));
        d.m03 = java.lang.Math.fma(m00, this.m03, java.lang.Math.fma(m01, this.m13, m03));
        d.m10 = java.lang.Math.fma(m10, this.m00, m11 * this.m10);
        d.m11 = java.lang.Math.fma(m10, this.m01, m11 * this.m11);
        d.m12 = java.lang.Math.fma(m10, this.m02, java.lang.Math.fma(m11, this.m12, m12));
        d.m13 = java.lang.Math.fma(m10, this.m03, java.lang.Math.fma(m11, this.m13, m13));
        d.properties = 0;
        return d;
    }

    /** {@code preMul} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double2x4 preMul_mulAdd(float m00, float m01, float m02, float m03, float m10, float m11, float m12, float m13, @Mutated Double2x4 dest) {
        Double2x4Impl d = (Double2x4Impl) dest;
        d.m00 = ((m00) * (this.m00) + (m01 * this.m10));
        d.m01 = ((m00) * (this.m01) + (m01 * this.m11));
        d.m02 = ((m00) * (this.m02) + (((m01) * (this.m12) + (m02))));
        d.m03 = ((m00) * (this.m03) + (((m01) * (this.m13) + (m03))));
        d.m10 = ((m10) * (this.m00) + (m11 * this.m10));
        d.m11 = ((m10) * (this.m01) + (m11 * this.m11));
        d.m12 = ((m10) * (this.m02) + (((m11) * (this.m12) + (m12))));
        d.m13 = ((m10) * (this.m03) + (((m11) * (this.m13) + (m13))));
        d.properties = 0;
        return d;
    }

    /**
     * Add {@code other} scaled by {@code weight} to this matrix and store the result in
     * {@code dest}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the matrix to scale and add
     * @param weight the factor to scale {@code other} by before adding
     * @param dest will hold the result
     * @return dest
     */
    public Float2x4 addScaled(Float2x4R other, float weight, @Mutated Float2x4 dest) {
        Float2x4Impl otherImpl = (Float2x4Impl) other;
        if (!org.joml2.internal.FmaSwitch.ON) return addScaled_mulAdd(other, weight, dest);
        Float2x4Impl d = (Float2x4Impl) dest;
        d.m00 = java.lang.Math.fma(weight, otherImpl.m00, this.m00);
        d.m01 = java.lang.Math.fma(weight, otherImpl.m01, this.m01);
        d.m02 = java.lang.Math.fma(weight, otherImpl.m02, this.m02);
        d.m03 = java.lang.Math.fma(weight, otherImpl.m03, this.m03);
        d.m10 = java.lang.Math.fma(weight, otherImpl.m10, this.m10);
        d.m11 = java.lang.Math.fma(weight, otherImpl.m11, this.m11);
        d.m12 = java.lang.Math.fma(weight, otherImpl.m12, this.m12);
        d.m13 = java.lang.Math.fma(weight, otherImpl.m13, this.m13);
        d.properties = 0;
        return d;
    }

    /** {@code addScaled} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float2x4 addScaled_mulAdd(Float2x4R other, float weight, @Mutated Float2x4 dest) {
        Float2x4Impl d = (Float2x4Impl) dest;
        Float2x4Impl otherImpl = (Float2x4Impl) other;
        d.m00 = ((weight) * (otherImpl.m00) + (this.m00));
        d.m01 = ((weight) * (otherImpl.m01) + (this.m01));
        d.m02 = ((weight) * (otherImpl.m02) + (this.m02));
        d.m03 = ((weight) * (otherImpl.m03) + (this.m03));
        d.m10 = ((weight) * (otherImpl.m10) + (this.m10));
        d.m11 = ((weight) * (otherImpl.m11) + (this.m11));
        d.m12 = ((weight) * (otherImpl.m12) + (this.m12));
        d.m13 = ((weight) * (otherImpl.m13) + (this.m13));
        d.properties = 0;
        return d;
    }

    /**
     * Add {@code other} scaled by {@code weight} to this matrix and store the result in
     * {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param other the matrix to scale and add
     * @param weight the factor to scale {@code other} by before adding
     * @param dest will hold the result
     * @return dest
     */
    public Double2x4 addScaled(Float2x4R other, float weight, @Mutated Double2x4 dest) {
        Float2x4Impl otherImpl = (Float2x4Impl) other;
        return addScaled(otherImpl.m00, otherImpl.m01, otherImpl.m02, otherImpl.m03, otherImpl.m10, otherImpl.m11, otherImpl.m12, otherImpl.m13, weight, dest);
    }

    /**
     * Add ({@code m00}, {@code m01}, {@code m02}, {@code m03}, {@code m10}, {@code m11},
     * {@code m12}, {@code m13}) scaled by {@code weight} to this matrix and store the result in
     * {@code dest}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m02 the element in row 0, column 2 of the matrix
     * @param m03 the element in row 0, column 3 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @param m13 the element in row 1, column 3 of the matrix
     * @param weight the factor to scale ({@code m00}, {@code m01}, {@code m02}, {@code m03},
     *        {@code m10}, {@code m11}, {@code m12}, {@code m13}) by before adding
     * @param dest will hold the result
     * @return dest
     */
    public Float2x4 addScaled(float m00, float m01, float m02, float m03, float m10, float m11, float m12, float m13, float weight, @Mutated Float2x4 dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            Float2x4Impl d = (Float2x4Impl) dest;
            d.m00 = java.lang.Math.fma(weight, m00, this.m00);
            d.m01 = java.lang.Math.fma(weight, m01, this.m01);
            d.m02 = java.lang.Math.fma(weight, m02, this.m02);
            d.m03 = java.lang.Math.fma(weight, m03, this.m03);
            d.m10 = java.lang.Math.fma(weight, m10, this.m10);
            d.m11 = java.lang.Math.fma(weight, m11, this.m11);
            d.m12 = java.lang.Math.fma(weight, m12, this.m12);
            d.m13 = java.lang.Math.fma(weight, m13, this.m13);
            d.properties = 0;
            return d;
        } else {
            Float2x4Impl d = (Float2x4Impl) dest;
            d.m00 = ((weight) * (m00) + (this.m00));
            d.m01 = ((weight) * (m01) + (this.m01));
            d.m02 = ((weight) * (m02) + (this.m02));
            d.m03 = ((weight) * (m03) + (this.m03));
            d.m10 = ((weight) * (m10) + (this.m10));
            d.m11 = ((weight) * (m11) + (this.m11));
            d.m12 = ((weight) * (m12) + (this.m12));
            d.m13 = ((weight) * (m13) + (this.m13));
            d.properties = 0;
            return d;
        }
    }

    /**
     * Add ({@code m00}, {@code m01}, {@code m02}, {@code m03}, {@code m10}, {@code m11},
     * {@code m12}, {@code m13}) scaled by {@code weight} to this matrix and store the result in
     * {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m02 the element in row 0, column 2 of the matrix
     * @param m03 the element in row 0, column 3 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @param m13 the element in row 1, column 3 of the matrix
     * @param weight the factor to scale ({@code m00}, {@code m01}, {@code m02}, {@code m03},
     *        {@code m10}, {@code m11}, {@code m12}, {@code m13}) by before adding
     * @param dest will hold the result
     * @return dest
     */
    public Double2x4 addScaled(float m00, float m01, float m02, float m03, float m10, float m11, float m12, float m13, float weight, @Mutated Double2x4 dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            Double2x4Impl d = (Double2x4Impl) dest;
            d.m00 = java.lang.Math.fma(weight, m00, this.m00);
            d.m01 = java.lang.Math.fma(weight, m01, this.m01);
            d.m02 = java.lang.Math.fma(weight, m02, this.m02);
            d.m03 = java.lang.Math.fma(weight, m03, this.m03);
            d.m10 = java.lang.Math.fma(weight, m10, this.m10);
            d.m11 = java.lang.Math.fma(weight, m11, this.m11);
            d.m12 = java.lang.Math.fma(weight, m12, this.m12);
            d.m13 = java.lang.Math.fma(weight, m13, this.m13);
            d.properties = 0;
            return d;
        } else {
            Double2x4Impl d = (Double2x4Impl) dest;
            d.m00 = ((weight) * (m00) + (this.m00));
            d.m01 = ((weight) * (m01) + (this.m01));
            d.m02 = ((weight) * (m02) + (this.m02));
            d.m03 = ((weight) * (m03) + (this.m03));
            d.m10 = ((weight) * (m10) + (this.m10));
            d.m11 = ((weight) * (m11) + (this.m11));
            d.m12 = ((weight) * (m12) + (this.m12));
            d.m13 = ((weight) * (m13) + (this.m13));
            d.properties = 0;
            return d;
        }
    }

    /**
     * Multiply this matrix by the given vector, i.e. compute the matrix-vector product
     * {@code this * v}, and store the result in {@code dest}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param v the right operand of the product
     * @param dest will hold the result
     * @return dest
     */
    public Float2 mul(Float4R v, @Mutated Float2 dest) {
        Float4Impl vImpl = (Float4Impl) v;
        float vX = vImpl.x;
        float vY = vImpl.y;
        float vZ = vImpl.z;
        float vW = vImpl.w;
        if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) {
            Float2Impl d = (Float2Impl) dest;
            d.x = vX;
            d.y = vY;
            return d;
        }
        return (org.joml2.internal.FmaSwitch.ON ? mul_general_fma(vX, vY, vZ, vW, dest) : mul_general_mulAdd(vX, vY, vZ, vW, dest));
    }

    /**
     * Multiply this matrix by the given vector, i.e. compute the matrix-vector product
     * {@code this * v}, and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param v the right operand of the product
     * @param dest will hold the result
     * @return dest
     */
    public Double2 mul(Float4R v, @Mutated Double2 dest) {
        Float4Impl vImpl = (Float4Impl) v;
        float vX = vImpl.x;
        float vY = vImpl.y;
        float vZ = vImpl.z;
        float vW = vImpl.w;
        if (org.joml2.internal.FmaSwitch.ON) {
            Double2Impl d = (Double2Impl) dest;
            d.x = java.lang.Math.fma(this.m03, vW, java.lang.Math.fma(this.m02, vZ, java.lang.Math.fma(this.m00, vX, this.m01 * vY)));
            d.y = java.lang.Math.fma(this.m13, vW, java.lang.Math.fma(this.m12, vZ, java.lang.Math.fma(this.m10, vX, this.m11 * vY)));
            return d;
        } else {
            Double2Impl d = (Double2Impl) dest;
            d.x = ((this.m03) * (vW) + (((this.m02) * (vZ) + (((this.m00) * (vX) + (this.m01 * vY))))));
            d.y = ((this.m13) * (vW) + (((this.m12) * (vZ) + (((this.m10) * (vX) + (this.m11 * vY))))));
            return d;
        }
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Float2 mul_general_fma(float vX, float vY, float vZ, float vW, @Mutated Float2 dest) {
        Float2Impl d = (Float2Impl) dest;
        d.x = java.lang.Math.fma(this.m03, vW, java.lang.Math.fma(this.m02, vZ, java.lang.Math.fma(this.m00, vX, this.m01 * vY)));
        d.y = java.lang.Math.fma(this.m13, vW, java.lang.Math.fma(this.m12, vZ, java.lang.Math.fma(this.m10, vX, this.m11 * vY)));
        return d;
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Float2 mul_general_mulAdd(float vX, float vY, float vZ, float vW, @Mutated Float2 dest) {
        Float2Impl d = (Float2Impl) dest;
        d.x = ((this.m03) * (vW) + (((this.m02) * (vZ) + (((this.m00) * (vX) + (this.m01 * vY))))));
        d.y = ((this.m13) * (vW) + (((this.m12) * (vZ) + (((this.m10) * (vX) + (this.m11 * vY))))));
        return d;
    }

    /**
     * Multiply this matrix by the given vector, i.e. compute the matrix-vector product
     * {@code this * v}, and store the result in {@code dest}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ, vW)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ, vW)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ, vW)}
     * @param vW the {@code w} component of the vector {@code (vX, vY, vZ, vW)}
     * @param dest will hold the result
     * @return dest
     */
    public Float2 mul(float vX, float vY, float vZ, float vW, @Mutated Float2 dest) {
        if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) {
            Float2Impl d = (Float2Impl) dest;
            d.x = vX;
            d.y = vY;
            return d;
        }
        return (org.joml2.internal.FmaSwitch.ON ? mul_general_fma(vX, vY, vZ, vW, dest) : mul_general_mulAdd(vX, vY, vZ, vW, dest));
    }

    /**
     * Multiply this matrix by the given vector, i.e. compute the matrix-vector product
     * {@code this * v}, and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ, vW)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ, vW)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ, vW)}
     * @param vW the {@code w} component of the vector {@code (vX, vY, vZ, vW)}
     * @param dest will hold the result
     * @return dest
     */
    public Double2 mul(float vX, float vY, float vZ, float vW, @Mutated Double2 dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            Double2Impl d = (Double2Impl) dest;
            d.x = java.lang.Math.fma(this.m03, vW, java.lang.Math.fma(this.m02, vZ, java.lang.Math.fma(this.m00, vX, this.m01 * vY)));
            d.y = java.lang.Math.fma(this.m13, vW, java.lang.Math.fma(this.m12, vZ, java.lang.Math.fma(this.m10, vX, this.m11 * vY)));
            return d;
        } else {
            Double2Impl d = (Double2Impl) dest;
            d.x = ((this.m03) * (vW) + (((this.m02) * (vZ) + (((this.m00) * (vX) + (this.m01 * vY))))));
            d.y = ((this.m13) * (vW) + (((this.m12) * (vZ) + (((this.m10) * (vX) + (this.m11 * vY))))));
            return d;
        }
    }

    public float m00() { return this.m00; }
    public float m01() { return this.m01; }
    public float m02() { return this.m02; }
    public float m03() { return this.m03; }
    public float m10() { return this.m10; }
    public float m11() { return this.m11; }
    public float m12() { return this.m12; }
    public float m13() { return this.m13; }

    @Override public String toString() {
        return "Float2x4(\n    " + this.m00 + ", " + this.m01 + ", " + this.m02 + ", " + this.m03 + "\n    " + this.m10 + ", " + this.m11 + ", " + this.m12 + ", " + this.m13 + "\n)";
    }

    @Override public boolean equals(@org.jspecify.annotations.Nullable Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Float2x4Impl)) return false;
        Float2x4Impl o = (Float2x4Impl) obj;
        return Float.floatToIntBits(m00) == Float.floatToIntBits(o.m00)
            && Float.floatToIntBits(m01) == Float.floatToIntBits(o.m01)
            && Float.floatToIntBits(m02) == Float.floatToIntBits(o.m02)
            && Float.floatToIntBits(m03) == Float.floatToIntBits(o.m03)
            && Float.floatToIntBits(m10) == Float.floatToIntBits(o.m10)
            && Float.floatToIntBits(m11) == Float.floatToIntBits(o.m11)
            && Float.floatToIntBits(m12) == Float.floatToIntBits(o.m12)
            && Float.floatToIntBits(m13) == Float.floatToIntBits(o.m13);
    }

    @Override public int hashCode() {
        int h = 1;
        h = 31 * h + Float.floatToIntBits(m00);
        h = 31 * h + Float.floatToIntBits(m01);
        h = 31 * h + Float.floatToIntBits(m02);
        h = 31 * h + Float.floatToIntBits(m03);
        h = 31 * h + Float.floatToIntBits(m10);
        h = 31 * h + Float.floatToIntBits(m11);
        h = 31 * h + Float.floatToIntBits(m12);
        h = 31 * h + Float.floatToIntBits(m13);
        return h;
    }

    @Override public boolean isFinite() {
        return Float.isFinite(m00)
            && Float.isFinite(m01)
            && Float.isFinite(m02)
            && Float.isFinite(m03)
            && Float.isFinite(m10)
            && Float.isFinite(m11)
            && Float.isFinite(m12)
            && Float.isFinite(m13);
    }

    @Override public boolean isNaN() {
        return Float.isNaN(m00)
            || Float.isNaN(m01)
            || Float.isNaN(m02)
            || Float.isNaN(m03)
            || Float.isNaN(m10)
            || Float.isNaN(m11)
            || Float.isNaN(m12)
            || Float.isNaN(m13);
    }

    @Override public boolean equalsEpsilon(Float2x4R other, float epsilon) {
        Float2x4Impl otherImpl = (Float2x4Impl) other;
        return java.lang.Math.abs(m00 - otherImpl.m00) <= epsilon
            && java.lang.Math.abs(m01 - otherImpl.m01) <= epsilon
            && java.lang.Math.abs(m02 - otherImpl.m02) <= epsilon
            && java.lang.Math.abs(m03 - otherImpl.m03) <= epsilon
            && java.lang.Math.abs(m10 - otherImpl.m10) <= epsilon
            && java.lang.Math.abs(m11 - otherImpl.m11) <= epsilon
            && java.lang.Math.abs(m12 - otherImpl.m12) <= epsilon
            && java.lang.Math.abs(m13 - otherImpl.m13) <= epsilon;
    }

    public float[] storeCM(@Mutated float[] dest, int offset) {
        dest[offset] = this.m00;
        dest[offset + 1] = this.m10;
        dest[offset + 2] = this.m01;
        dest[offset + 3] = this.m11;
        dest[offset + 4] = this.m02;
        dest[offset + 5] = this.m12;
        dest[offset + 6] = this.m03;
        dest[offset + 7] = this.m13;
        return dest;
    }

    @Mutated public Float2x4 loadCM(float[] src, int offset) {
        this.m00 = src[offset];
        this.m10 = src[offset + 1];
        this.m01 = src[offset + 2];
        this.m11 = src[offset + 3];
        this.m02 = src[offset + 4];
        this.m12 = src[offset + 5];
        this.m03 = src[offset + 6];
        this.m13 = src[offset + 7];
        this.properties = determineProperties();
        return this;
    }

    public FloatBuffer storeCM(@Mutated FloatBuffer buf) {
        return StoreLoad.BB_OPS.storeCMAbsolute(this, buf.position(), buf);
    }

    public FloatBuffer storeCMAbsolute(int index, @Mutated FloatBuffer buf) {
        return StoreLoad.BB_OPS.storeCMAbsolute(this, index, buf);
    }

    public FloatBuffer storeCMRelative(@Mutated FloatBuffer buf) {
        if (buf.remaining() < 8) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMAbsolute(this, pos, buf);
        buf.position(pos + 8);
        return buf;
    }

    @Mutated public Float2x4 loadCM(FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, buf.position(), buf);
    }

    @Mutated public Float2x4 loadCMAbsolute(int index, FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf);
    }

    @Mutated public Float2x4 loadCMRelative(FloatBuffer buf) {
        if (buf.remaining() < 8) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMAbsolute(this, pos, buf);
        buf.position(pos + 8);
        return this;
    }

    public ByteBuffer storeCM(@Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeCMAbsolute(this, buf.position(), buf);
    }

    public ByteBuffer storeCMAbsolute(int index, @Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeCMAbsolute(this, index, buf);
    }

    public ByteBuffer storeCMRelative(@Mutated ByteBuffer buf) {
        if (buf.remaining() < 32) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMAbsolute(this, pos, buf);
        buf.position(pos + 32);
        return buf;
    }

    @Mutated public Float2x4 loadCM(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, buf.position(), buf);
    }

    @Mutated public Float2x4 loadCMAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf);
    }

    @Mutated public Float2x4 loadCMRelative(ByteBuffer buf) {
        if (buf.remaining() < 32) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMAbsolute(this, pos, buf);
        buf.position(pos + 32);
        return this;
    }

    public Float2x4 storeCMUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeCMUnsafe(this, address);
    }

    @Mutated public Float2x4 loadCMUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadCMUnsafe(this, address);
    }

    public MemorySegment storeCM(@Mutated MemorySegment dest) { return StoreLoad.SEG_OPS.storeCM(this, 0L, dest); }

    public MemorySegment storeCM(long offset, @Mutated MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeCM(this, offset, dest);
    }

    @Mutated public Float2x4 loadCM(MemorySegment src) { return StoreLoad.SEG_OPS.loadCM(this, 0L, src); }

    @Mutated public Float2x4 loadCM(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.loadCM(this, offset, src);
    }

    public double[] storeCM(@Mutated double[] dest, int offset) {
        dest[offset] = this.m00;
        dest[offset + 1] = this.m10;
        dest[offset + 2] = this.m01;
        dest[offset + 3] = this.m11;
        dest[offset + 4] = this.m02;
        dest[offset + 5] = this.m12;
        dest[offset + 6] = this.m03;
        dest[offset + 7] = this.m13;
        return dest;
    }

    @Mutated public Float2x4 loadCM(double[] src, int offset) {
        this.m00 = (float) src[offset];
        this.m10 = (float) src[offset + 1];
        this.m01 = (float) src[offset + 2];
        this.m11 = (float) src[offset + 3];
        this.m02 = (float) src[offset + 4];
        this.m12 = (float) src[offset + 5];
        this.m03 = (float) src[offset + 6];
        this.m13 = (float) src[offset + 7];
        this.properties = determineProperties();
        return this;
    }

    public DoubleBuffer storeCM(@Mutated DoubleBuffer buf) {
        return StoreLoad.BB_OPS.storeCMAbsolute(this, buf.position(), buf);
    }

    public DoubleBuffer storeCMAbsolute(int index, @Mutated DoubleBuffer buf) {
        return StoreLoad.BB_OPS.storeCMAbsolute(this, index, buf);
    }

    public DoubleBuffer storeCMRelative(@Mutated DoubleBuffer buf) {
        if (buf.remaining() < 8) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMAbsolute(this, pos, buf);
        buf.position(pos + 8);
        return buf;
    }

    @Mutated public Float2x4 loadCM(DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, buf.position(), buf);
    }

    @Mutated public Float2x4 loadCMAbsolute(int index, DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf);
    }

    @Mutated public Float2x4 loadCMRelative(DoubleBuffer buf) {
        if (buf.remaining() < 8) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMAbsolute(this, pos, buf);
        buf.position(pos + 8);
        return this;
    }

    public ByteBuffer storeCMDouble(@Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeCMDoubleAbsolute(this, buf.position(), buf);
    }

    public ByteBuffer storeCMDoubleAbsolute(int index, @Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeCMDoubleAbsolute(this, index, buf);
    }

    public ByteBuffer storeCMDoubleRelative(@Mutated ByteBuffer buf) {
        if (buf.remaining() < 64) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMDoubleAbsolute(this, pos, buf);
        buf.position(pos + 64);
        return buf;
    }

    @Mutated public Float2x4 loadCMDouble(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadCMDoubleAbsolute(this, buf.position(), buf);
    }

    @Mutated public Float2x4 loadCMDoubleAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadCMDoubleAbsolute(this, index, buf);
    }

    @Mutated public Float2x4 loadCMDoubleRelative(ByteBuffer buf) {
        if (buf.remaining() < 64) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMDoubleAbsolute(this, pos, buf);
        buf.position(pos + 64);
        return this;
    }

    public Float2x4 storeCMDoubleUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeCMDoubleUnsafe(this, address);
    }

    @Mutated public Float2x4 loadCMDoubleUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadCMDoubleUnsafe(this, address);
    }

    public MemorySegment storeCMDouble(@Mutated MemorySegment dest) { return StoreLoad.SEG_OPS.storeCMDouble(this, 0L, dest); }

    public MemorySegment storeCMDouble(long offset, @Mutated MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeCMDouble(this, offset, dest);
    }

    @Mutated public Float2x4 loadCMDouble(MemorySegment src) { return StoreLoad.SEG_OPS.loadCMDouble(this, 0L, src); }

    @Mutated public Float2x4 loadCMDouble(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.loadCMDouble(this, offset, src);
    }

    public float[] storeRM(@Mutated float[] dest, int offset) {
        dest[offset] = this.m00;
        dest[offset + 1] = this.m01;
        dest[offset + 2] = this.m02;
        dest[offset + 3] = this.m03;
        dest[offset + 4] = this.m10;
        dest[offset + 5] = this.m11;
        dest[offset + 6] = this.m12;
        dest[offset + 7] = this.m13;
        return dest;
    }

    @Mutated public Float2x4 loadRM(float[] src, int offset) {
        this.m00 = src[offset];
        this.m01 = src[offset + 1];
        this.m02 = src[offset + 2];
        this.m03 = src[offset + 3];
        this.m10 = src[offset + 4];
        this.m11 = src[offset + 5];
        this.m12 = src[offset + 6];
        this.m13 = src[offset + 7];
        this.properties = determineProperties();
        return this;
    }

    public FloatBuffer storeRM(@Mutated FloatBuffer buf) {
        return StoreLoad.BB_OPS.storeRMAbsolute(this, buf.position(), buf);
    }

    public FloatBuffer storeRMAbsolute(int index, @Mutated FloatBuffer buf) {
        return StoreLoad.BB_OPS.storeRMAbsolute(this, index, buf);
    }

    public FloatBuffer storeRMRelative(@Mutated FloatBuffer buf) {
        if (buf.remaining() < 8) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRMAbsolute(this, pos, buf);
        buf.position(pos + 8);
        return buf;
    }

    @Mutated public Float2x4 loadRM(FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, buf.position(), buf);
    }

    @Mutated public Float2x4 loadRMAbsolute(int index, FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, index, buf);
    }

    @Mutated public Float2x4 loadRMRelative(FloatBuffer buf) {
        if (buf.remaining() < 8) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMAbsolute(this, pos, buf);
        buf.position(pos + 8);
        return this;
    }

    public ByteBuffer storeRM(@Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeRMAbsolute(this, buf.position(), buf);
    }

    public ByteBuffer storeRMAbsolute(int index, @Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeRMAbsolute(this, index, buf);
    }

    public ByteBuffer storeRMRelative(@Mutated ByteBuffer buf) {
        if (buf.remaining() < 32) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRMAbsolute(this, pos, buf);
        buf.position(pos + 32);
        return buf;
    }

    @Mutated public Float2x4 loadRM(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, buf.position(), buf);
    }

    @Mutated public Float2x4 loadRMAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, index, buf);
    }

    @Mutated public Float2x4 loadRMRelative(ByteBuffer buf) {
        if (buf.remaining() < 32) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMAbsolute(this, pos, buf);
        buf.position(pos + 32);
        return this;
    }

    public Float2x4 storeRMUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeRMUnsafe(this, address);
    }

    @Mutated public Float2x4 loadRMUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadRMUnsafe(this, address);
    }

    public MemorySegment storeRM(@Mutated MemorySegment dest) { return StoreLoad.SEG_OPS.storeRM(this, 0L, dest); }

    public MemorySegment storeRM(long offset, @Mutated MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeRM(this, offset, dest);
    }

    @Mutated public Float2x4 loadRM(MemorySegment src) { return StoreLoad.SEG_OPS.loadRM(this, 0L, src); }

    @Mutated public Float2x4 loadRM(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.loadRM(this, offset, src);
    }

    public double[] storeRM(@Mutated double[] dest, int offset) {
        dest[offset] = this.m00;
        dest[offset + 1] = this.m01;
        dest[offset + 2] = this.m02;
        dest[offset + 3] = this.m03;
        dest[offset + 4] = this.m10;
        dest[offset + 5] = this.m11;
        dest[offset + 6] = this.m12;
        dest[offset + 7] = this.m13;
        return dest;
    }

    @Mutated public Float2x4 loadRM(double[] src, int offset) {
        this.m00 = (float) src[offset];
        this.m01 = (float) src[offset + 1];
        this.m02 = (float) src[offset + 2];
        this.m03 = (float) src[offset + 3];
        this.m10 = (float) src[offset + 4];
        this.m11 = (float) src[offset + 5];
        this.m12 = (float) src[offset + 6];
        this.m13 = (float) src[offset + 7];
        this.properties = determineProperties();
        return this;
    }

    public DoubleBuffer storeRM(@Mutated DoubleBuffer buf) {
        return StoreLoad.BB_OPS.storeRMAbsolute(this, buf.position(), buf);
    }

    public DoubleBuffer storeRMAbsolute(int index, @Mutated DoubleBuffer buf) {
        return StoreLoad.BB_OPS.storeRMAbsolute(this, index, buf);
    }

    public DoubleBuffer storeRMRelative(@Mutated DoubleBuffer buf) {
        if (buf.remaining() < 8) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRMAbsolute(this, pos, buf);
        buf.position(pos + 8);
        return buf;
    }

    @Mutated public Float2x4 loadRM(DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, buf.position(), buf);
    }

    @Mutated public Float2x4 loadRMAbsolute(int index, DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, index, buf);
    }

    @Mutated public Float2x4 loadRMRelative(DoubleBuffer buf) {
        if (buf.remaining() < 8) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMAbsolute(this, pos, buf);
        buf.position(pos + 8);
        return this;
    }

    public ByteBuffer storeRMDouble(@Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeRMDoubleAbsolute(this, buf.position(), buf);
    }

    public ByteBuffer storeRMDoubleAbsolute(int index, @Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeRMDoubleAbsolute(this, index, buf);
    }

    public ByteBuffer storeRMDoubleRelative(@Mutated ByteBuffer buf) {
        if (buf.remaining() < 64) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRMDoubleAbsolute(this, pos, buf);
        buf.position(pos + 64);
        return buf;
    }

    @Mutated public Float2x4 loadRMDouble(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadRMDoubleAbsolute(this, buf.position(), buf);
    }

    @Mutated public Float2x4 loadRMDoubleAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadRMDoubleAbsolute(this, index, buf);
    }

    @Mutated public Float2x4 loadRMDoubleRelative(ByteBuffer buf) {
        if (buf.remaining() < 64) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMDoubleAbsolute(this, pos, buf);
        buf.position(pos + 64);
        return this;
    }

    public Float2x4 storeRMDoubleUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeRMDoubleUnsafe(this, address);
    }

    @Mutated public Float2x4 loadRMDoubleUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadRMDoubleUnsafe(this, address);
    }

    public MemorySegment storeRMDouble(@Mutated MemorySegment dest) { return StoreLoad.SEG_OPS.storeRMDouble(this, 0L, dest); }

    public MemorySegment storeRMDouble(long offset, @Mutated MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeRMDouble(this, offset, dest);
    }

    @Mutated public Float2x4 loadRMDouble(MemorySegment src) { return StoreLoad.SEG_OPS.loadRMDouble(this, 0L, src); }

    @Mutated public Float2x4 loadRMDouble(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.loadRMDouble(this, offset, src);
    }

    public float[] storeCM(@Mutated float[] dest, int offset, int stride) {
        int _p1 = offset + stride;
        int _p2 = _p1 + stride;
        int _p3 = _p2 + stride;
        dest[offset] = this.m00;
        dest[offset + 1] = this.m10;
        dest[_p1] = this.m01;
        dest[_p1 + 1] = this.m11;
        dest[_p2] = this.m02;
        dest[_p2 + 1] = this.m12;
        dest[_p3] = this.m03;
        dest[_p3 + 1] = this.m13;
        return dest;
    }

    @Mutated public Float2x4 loadCM(float[] src, int offset, int stride) {
        int _p1 = offset + stride;
        int _p2 = _p1 + stride;
        int _p3 = _p2 + stride;
        this.m00 = src[offset];
        this.m10 = src[offset + 1];
        this.m01 = src[_p1];
        this.m11 = src[_p1 + 1];
        this.m02 = src[_p2];
        this.m12 = src[_p2 + 1];
        this.m03 = src[_p3];
        this.m13 = src[_p3 + 1];
        this.properties = determineProperties();
        return this;
    }

    public FloatBuffer storeCM(@Mutated FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeCMAbsolute(this, buf.position(), buf, stride);
    }

    public FloatBuffer storeCMAbsolute(int index, @Mutated FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeCMAbsolute(this, index, buf, stride);
    }

    public FloatBuffer storeCMRelative(@Mutated FloatBuffer buf, int stride) {
        if (buf.remaining() < 4L * stride) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMAbsolute(this, pos, buf, stride);
        buf.position(pos + 4 * stride);
        return buf;
    }

    @Mutated public Float2x4 loadCM(FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Float2x4 loadCMAbsolute(int index, FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf, stride);
    }

    @Mutated public Float2x4 loadCMRelative(FloatBuffer buf, int stride) {
        if (buf.remaining() < 4L * stride) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMAbsolute(this, pos, buf, stride);
        buf.position(pos + 4 * stride);
        return this;
    }

    public ByteBuffer storeCM(@Mutated ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeCMAbsolute(this, buf.position(), buf, stride);
    }

    public ByteBuffer storeCMAbsolute(int index, @Mutated ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeCMAbsolute(this, index, buf, stride);
    }

    public ByteBuffer storeCMRelative(@Mutated ByteBuffer buf, int stride) {
        if (buf.remaining() < 4L * stride * 4) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMAbsolute(this, pos, buf, stride);
        buf.position(pos + 4 * stride * 4);
        return buf;
    }

    @Mutated public Float2x4 loadCM(ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Float2x4 loadCMAbsolute(int index, ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf, stride);
    }

    @Mutated public Float2x4 loadCMRelative(ByteBuffer buf, int stride) {
        if (buf.remaining() < 4L * stride * 4) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMAbsolute(this, pos, buf, stride);
        buf.position(pos + 4 * stride * 4);
        return this;
    }

    public Float2x4 storeCMUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.storeCMUnsafe(this, address, stride);
    }

    @Mutated public Float2x4 loadCMUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.loadCMUnsafe(this, address, stride);
    }

    public MemorySegment storeCM(@Mutated MemorySegment dest, int stride) { return StoreLoad.SEG_OPS.storeCM(this, 0L, dest, stride); }

    public MemorySegment storeCM(long offset, @Mutated MemorySegment dest, int stride) {
        return StoreLoad.SEG_OPS.storeCM(this, offset, dest, stride);
    }

    @Mutated public Float2x4 loadCM(MemorySegment src, int stride) { return StoreLoad.SEG_OPS.loadCM(this, 0L, src, stride); }

    @Mutated public Float2x4 loadCM(long offset, MemorySegment src, int stride) {
        return StoreLoad.SEG_OPS.loadCM(this, offset, src, stride);
    }

    public double[] storeCM(@Mutated double[] dest, int offset, int stride) {
        int _p1 = offset + stride;
        int _p2 = _p1 + stride;
        int _p3 = _p2 + stride;
        dest[offset] = this.m00;
        dest[offset + 1] = this.m10;
        dest[_p1] = this.m01;
        dest[_p1 + 1] = this.m11;
        dest[_p2] = this.m02;
        dest[_p2 + 1] = this.m12;
        dest[_p3] = this.m03;
        dest[_p3 + 1] = this.m13;
        return dest;
    }

    @Mutated public Float2x4 loadCM(double[] src, int offset, int stride) {
        int _p1 = offset + stride;
        int _p2 = _p1 + stride;
        int _p3 = _p2 + stride;
        this.m00 = (float) src[offset];
        this.m10 = (float) src[offset + 1];
        this.m01 = (float) src[_p1];
        this.m11 = (float) src[_p1 + 1];
        this.m02 = (float) src[_p2];
        this.m12 = (float) src[_p2 + 1];
        this.m03 = (float) src[_p3];
        this.m13 = (float) src[_p3 + 1];
        this.properties = determineProperties();
        return this;
    }

    public DoubleBuffer storeCM(@Mutated DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeCMAbsolute(this, buf.position(), buf, stride);
    }

    public DoubleBuffer storeCMAbsolute(int index, @Mutated DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeCMAbsolute(this, index, buf, stride);
    }

    public DoubleBuffer storeCMRelative(@Mutated DoubleBuffer buf, int stride) {
        if (buf.remaining() < 4L * stride) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMAbsolute(this, pos, buf, stride);
        buf.position(pos + 4 * stride);
        return buf;
    }

    @Mutated public Float2x4 loadCM(DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Float2x4 loadCMAbsolute(int index, DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf, stride);
    }

    @Mutated public Float2x4 loadCMRelative(DoubleBuffer buf, int stride) {
        if (buf.remaining() < 4L * stride) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMAbsolute(this, pos, buf, stride);
        buf.position(pos + 4 * stride);
        return this;
    }

    public ByteBuffer storeCMDouble(@Mutated ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeCMDoubleAbsolute(this, buf.position(), buf, stride);
    }

    public ByteBuffer storeCMDoubleAbsolute(int index, @Mutated ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeCMDoubleAbsolute(this, index, buf, stride);
    }

    public ByteBuffer storeCMDoubleRelative(@Mutated ByteBuffer buf, int stride) {
        if (buf.remaining() < 4L * stride * 8) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMDoubleAbsolute(this, pos, buf, stride);
        buf.position(pos + 4 * stride * 8);
        return buf;
    }

    @Mutated public Float2x4 loadCMDouble(ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMDoubleAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Float2x4 loadCMDoubleAbsolute(int index, ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMDoubleAbsolute(this, index, buf, stride);
    }

    @Mutated public Float2x4 loadCMDoubleRelative(ByteBuffer buf, int stride) {
        if (buf.remaining() < 4L * stride * 8) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMDoubleAbsolute(this, pos, buf, stride);
        buf.position(pos + 4 * stride * 8);
        return this;
    }

    public Float2x4 storeCMDoubleUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.storeCMDoubleUnsafe(this, address, stride);
    }

    @Mutated public Float2x4 loadCMDoubleUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.loadCMDoubleUnsafe(this, address, stride);
    }

    public MemorySegment storeCMDouble(@Mutated MemorySegment dest, int stride) { return StoreLoad.SEG_OPS.storeCMDouble(this, 0L, dest, stride); }

    public MemorySegment storeCMDouble(long offset, @Mutated MemorySegment dest, int stride) {
        return StoreLoad.SEG_OPS.storeCMDouble(this, offset, dest, stride);
    }

    @Mutated public Float2x4 loadCMDouble(MemorySegment src, int stride) { return StoreLoad.SEG_OPS.loadCMDouble(this, 0L, src, stride); }

    @Mutated public Float2x4 loadCMDouble(long offset, MemorySegment src, int stride) {
        return StoreLoad.SEG_OPS.loadCMDouble(this, offset, src, stride);
    }

    public float[] storeRM(@Mutated float[] dest, int offset, int stride) {
        int _p1 = offset + stride;
        dest[offset] = this.m00;
        dest[offset + 1] = this.m01;
        dest[offset + 2] = this.m02;
        dest[offset + 3] = this.m03;
        dest[_p1] = this.m10;
        dest[_p1 + 1] = this.m11;
        dest[_p1 + 2] = this.m12;
        dest[_p1 + 3] = this.m13;
        return dest;
    }

    @Mutated public Float2x4 loadRM(float[] src, int offset, int stride) {
        int _p1 = offset + stride;
        this.m00 = src[offset];
        this.m01 = src[offset + 1];
        this.m02 = src[offset + 2];
        this.m03 = src[offset + 3];
        this.m10 = src[_p1];
        this.m11 = src[_p1 + 1];
        this.m12 = src[_p1 + 2];
        this.m13 = src[_p1 + 3];
        this.properties = determineProperties();
        return this;
    }

    public FloatBuffer storeRM(@Mutated FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeRMAbsolute(this, buf.position(), buf, stride);
    }

    public FloatBuffer storeRMAbsolute(int index, @Mutated FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeRMAbsolute(this, index, buf, stride);
    }

    public FloatBuffer storeRMRelative(@Mutated FloatBuffer buf, int stride) {
        if (buf.remaining() < 2L * stride) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRMAbsolute(this, pos, buf, stride);
        buf.position(pos + 2 * stride);
        return buf;
    }

    @Mutated public Float2x4 loadRM(FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Float2x4 loadRMAbsolute(int index, FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, index, buf, stride);
    }

    @Mutated public Float2x4 loadRMRelative(FloatBuffer buf, int stride) {
        if (buf.remaining() < 2L * stride) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMAbsolute(this, pos, buf, stride);
        buf.position(pos + 2 * stride);
        return this;
    }

    public ByteBuffer storeRM(@Mutated ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeRMAbsolute(this, buf.position(), buf, stride);
    }

    public ByteBuffer storeRMAbsolute(int index, @Mutated ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeRMAbsolute(this, index, buf, stride);
    }

    public ByteBuffer storeRMRelative(@Mutated ByteBuffer buf, int stride) {
        if (buf.remaining() < 2L * stride * 4) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRMAbsolute(this, pos, buf, stride);
        buf.position(pos + 2 * stride * 4);
        return buf;
    }

    @Mutated public Float2x4 loadRM(ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Float2x4 loadRMAbsolute(int index, ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, index, buf, stride);
    }

    @Mutated public Float2x4 loadRMRelative(ByteBuffer buf, int stride) {
        if (buf.remaining() < 2L * stride * 4) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMAbsolute(this, pos, buf, stride);
        buf.position(pos + 2 * stride * 4);
        return this;
    }

    public Float2x4 storeRMUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.storeRMUnsafe(this, address, stride);
    }

    @Mutated public Float2x4 loadRMUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.loadRMUnsafe(this, address, stride);
    }

    public MemorySegment storeRM(@Mutated MemorySegment dest, int stride) { return StoreLoad.SEG_OPS.storeRM(this, 0L, dest, stride); }

    public MemorySegment storeRM(long offset, @Mutated MemorySegment dest, int stride) {
        return StoreLoad.SEG_OPS.storeRM(this, offset, dest, stride);
    }

    @Mutated public Float2x4 loadRM(MemorySegment src, int stride) { return StoreLoad.SEG_OPS.loadRM(this, 0L, src, stride); }

    @Mutated public Float2x4 loadRM(long offset, MemorySegment src, int stride) {
        return StoreLoad.SEG_OPS.loadRM(this, offset, src, stride);
    }

    public double[] storeRM(@Mutated double[] dest, int offset, int stride) {
        int _p1 = offset + stride;
        dest[offset] = this.m00;
        dest[offset + 1] = this.m01;
        dest[offset + 2] = this.m02;
        dest[offset + 3] = this.m03;
        dest[_p1] = this.m10;
        dest[_p1 + 1] = this.m11;
        dest[_p1 + 2] = this.m12;
        dest[_p1 + 3] = this.m13;
        return dest;
    }

    @Mutated public Float2x4 loadRM(double[] src, int offset, int stride) {
        int _p1 = offset + stride;
        this.m00 = (float) src[offset];
        this.m01 = (float) src[offset + 1];
        this.m02 = (float) src[offset + 2];
        this.m03 = (float) src[offset + 3];
        this.m10 = (float) src[_p1];
        this.m11 = (float) src[_p1 + 1];
        this.m12 = (float) src[_p1 + 2];
        this.m13 = (float) src[_p1 + 3];
        this.properties = determineProperties();
        return this;
    }

    public DoubleBuffer storeRM(@Mutated DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeRMAbsolute(this, buf.position(), buf, stride);
    }

    public DoubleBuffer storeRMAbsolute(int index, @Mutated DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeRMAbsolute(this, index, buf, stride);
    }

    public DoubleBuffer storeRMRelative(@Mutated DoubleBuffer buf, int stride) {
        if (buf.remaining() < 2L * stride) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRMAbsolute(this, pos, buf, stride);
        buf.position(pos + 2 * stride);
        return buf;
    }

    @Mutated public Float2x4 loadRM(DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Float2x4 loadRMAbsolute(int index, DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, index, buf, stride);
    }

    @Mutated public Float2x4 loadRMRelative(DoubleBuffer buf, int stride) {
        if (buf.remaining() < 2L * stride) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMAbsolute(this, pos, buf, stride);
        buf.position(pos + 2 * stride);
        return this;
    }

    public ByteBuffer storeRMDouble(@Mutated ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeRMDoubleAbsolute(this, buf.position(), buf, stride);
    }

    public ByteBuffer storeRMDoubleAbsolute(int index, @Mutated ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeRMDoubleAbsolute(this, index, buf, stride);
    }

    public ByteBuffer storeRMDoubleRelative(@Mutated ByteBuffer buf, int stride) {
        if (buf.remaining() < 2L * stride * 8) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRMDoubleAbsolute(this, pos, buf, stride);
        buf.position(pos + 2 * stride * 8);
        return buf;
    }

    @Mutated public Float2x4 loadRMDouble(ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMDoubleAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Float2x4 loadRMDoubleAbsolute(int index, ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMDoubleAbsolute(this, index, buf, stride);
    }

    @Mutated public Float2x4 loadRMDoubleRelative(ByteBuffer buf, int stride) {
        if (buf.remaining() < 2L * stride * 8) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMDoubleAbsolute(this, pos, buf, stride);
        buf.position(pos + 2 * stride * 8);
        return this;
    }

    public Float2x4 storeRMDoubleUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.storeRMDoubleUnsafe(this, address, stride);
    }

    @Mutated public Float2x4 loadRMDoubleUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.loadRMDoubleUnsafe(this, address, stride);
    }

    public MemorySegment storeRMDouble(@Mutated MemorySegment dest, int stride) { return StoreLoad.SEG_OPS.storeRMDouble(this, 0L, dest, stride); }

    public MemorySegment storeRMDouble(long offset, @Mutated MemorySegment dest, int stride) {
        return StoreLoad.SEG_OPS.storeRMDouble(this, offset, dest, stride);
    }

    @Mutated public Float2x4 loadRMDouble(MemorySegment src, int stride) { return StoreLoad.SEG_OPS.loadRMDouble(this, 0L, src, stride); }

    @Mutated public Float2x4 loadRMDouble(long offset, MemorySegment src, int stride) {
        return StoreLoad.SEG_OPS.loadRMDouble(this, offset, src, stride);
    }
}
