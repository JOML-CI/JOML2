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
 * Generated implementation of {@link Float4x3} backed by individual scalar fields.
 * <p>
 * Not part of the public API - obtain instances through the {@link Joml} factory methods.
 */
public class Float4x3Impl implements Float4x3 {
    public float m00;
    public float m10;
    public float m20;
    public float m30;
    public float m01;
    public float m11;
    public float m21;
    public float m31;
    public float m02;
    public float m12;
    public float m22;
    public float m32;
    public int properties;

    /** Store/load dispatch targets, picked on the first store/load (see {@code Joml.storeLoadBackend()}). */
    private static final class StoreLoad {
        static final Float4x3SegOps SEG_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new Float4x3SegOpsUnsafe()
            : new Float4x3SegOpsMS();
        static final Float4x3BbOps BB_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new Float4x3BbOpsUnsafe()
            : new Float4x3BbOpsApi();
        static final Float4x3RawOps RAW_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new Float4x3RawOpsUnsafe()
            : new Float4x3RawOpsApi();
    }

    public Float4x3Impl() {
        m00 = 1;
        m11 = 1;
        m22 = 1;
        properties = Joml.BIT_IDENTITY;
    }

    public Float4x3Impl(float m00, float m01, float m02, float m10, float m11, float m12, float m20, float m21, float m22, float m30, float m31, float m32) {
        this.m00 = m00;
        this.m10 = m10;
        this.m20 = m20;
        this.m30 = m30;
        this.m01 = m01;
        this.m11 = m11;
        this.m21 = m21;
        this.m31 = m31;
        this.m02 = m02;
        this.m12 = m12;
        this.m22 = m22;
        this.m32 = m32;
        this.properties = determineProperties();
    }

    public Float4x3Impl(Float4x3R src) {
        Float4x3Impl srcImpl = (Float4x3Impl) src;
        this.m00 = srcImpl.m00;
        this.m10 = srcImpl.m10;
        this.m20 = srcImpl.m20;
        this.m30 = srcImpl.m30;
        this.m01 = srcImpl.m01;
        this.m11 = srcImpl.m11;
        this.m21 = srcImpl.m21;
        this.m31 = srcImpl.m31;
        this.m02 = srcImpl.m02;
        this.m12 = srcImpl.m12;
        this.m22 = srcImpl.m22;
        this.m32 = srcImpl.m32;
        this.properties = ((Float4x3Impl) src).properties;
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
        if (this.m00 != 1 || this.m01 != 0 || this.m02 != 0 || this.m10 != 0 || this.m11 != 1 || this.m12 != 0 || this.m20 != 0 || this.m21 != 0 || this.m22 != 1 || this.m30 != 0 || this.m31 != 0 || this.m32 != 0) return 0;
        return 15;
    }

    /** {@return whether this matrix is known to be the identity} O(1) read of the cached property bits; conservative. */
    @Override public boolean isIdentity() { return (this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY; }

    /**
     * Private body of {@code getColumn}, specialized by runtime matrix properties; reached only
     * through the public {@code getColumn} dispatcher.
     */
    private Float4 getColumn_identity(int col, @Mutated Float4 dest) {
        Float4Impl d = (Float4Impl) dest;
        float _idxSw0;
        float _idxSw1;
        float _idxSw2;
        switch (col) {
            case 0: _idxSw0 = 1.0f; _idxSw1 = 0.0f; _idxSw2 = 0.0f; break;
            case 1: _idxSw0 = 0.0f; _idxSw1 = 1.0f; _idxSw2 = 0.0f; break;
            case 2: _idxSw0 = 0.0f; _idxSw1 = 0.0f; _idxSw2 = 1.0f; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + col);
        }
        d.x = _idxSw0;
        d.y = _idxSw1;
        d.z = _idxSw2;
        d.w = 0.0f;
        return d;
    }

    /**
     * Private body of {@code getColumn}, specialized by runtime matrix properties; reached only
     * through the public {@code getColumn} dispatcher.
     */
    private Float4 getColumn_general(int col, @Mutated Float4 dest) {
        Float4Impl d = (Float4Impl) dest;
        float _idxSw3;
        float _idxSw4;
        float _idxSw5;
        float _idxSw6;
        switch (col) {
            case 0: _idxSw3 = this.m00; _idxSw4 = this.m10; _idxSw5 = this.m20; _idxSw6 = this.m30; break;
            case 1: _idxSw3 = this.m01; _idxSw4 = this.m11; _idxSw5 = this.m21; _idxSw6 = this.m31; break;
            case 2: _idxSw3 = this.m02; _idxSw4 = this.m12; _idxSw5 = this.m22; _idxSw6 = this.m32; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + col);
        }
        d.x = _idxSw3;
        d.y = _idxSw4;
        d.z = _idxSw5;
        d.w = _idxSw6;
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
    public Float4 getColumn(int col, @Mutated Float4 dest) {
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
    public Double4 getColumn(int col, @Mutated Double4 dest) {
        Double4Impl d = (Double4Impl) dest;
        float _idxSw7;
        float _idxSw8;
        float _idxSw9;
        float _idxSw10;
        switch (col) {
            case 0: _idxSw7 = this.m00; _idxSw8 = this.m10; _idxSw9 = this.m20; _idxSw10 = this.m30; break;
            case 1: _idxSw7 = this.m01; _idxSw8 = this.m11; _idxSw9 = this.m21; _idxSw10 = this.m31; break;
            case 2: _idxSw7 = this.m02; _idxSw8 = this.m12; _idxSw9 = this.m22; _idxSw10 = this.m32; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + col);
        }
        d.x = _idxSw7;
        d.y = _idxSw8;
        d.z = _idxSw9;
        d.w = _idxSw10;
        return d;
    }

    /**
     * Private body of {@code getRow}, specialized by runtime matrix properties; reached only
     * through the public {@code getRow} dispatcher.
     */
    private Float3 getRow_identity(int row, @Mutated Float3 dest) {
        Float3Impl d = (Float3Impl) dest;
        float _idxSw0;
        float _idxSw1;
        float _idxSw2;
        switch (row) {
            case 0: _idxSw0 = 1.0f; _idxSw1 = 0.0f; _idxSw2 = 0.0f; break;
            case 1: _idxSw0 = 0.0f; _idxSw1 = 1.0f; _idxSw2 = 0.0f; break;
            case 2: _idxSw0 = 0.0f; _idxSw1 = 0.0f; _idxSw2 = 1.0f; break;
            case 3: _idxSw0 = 0.0f; _idxSw1 = 0.0f; _idxSw2 = 0.0f; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + row);
        }
        d.x = _idxSw0;
        d.y = _idxSw1;
        d.z = _idxSw2;
        return d;
    }

    /**
     * Private body of {@code getRow}, specialized by runtime matrix properties; reached only
     * through the public {@code getRow} dispatcher.
     */
    private Float3 getRow_general(int row, @Mutated Float3 dest) {
        Float3Impl d = (Float3Impl) dest;
        float _idxSw3;
        float _idxSw4;
        float _idxSw5;
        switch (row) {
            case 0: _idxSw3 = this.m00; _idxSw4 = this.m01; _idxSw5 = this.m02; break;
            case 1: _idxSw3 = this.m10; _idxSw4 = this.m11; _idxSw5 = this.m12; break;
            case 2: _idxSw3 = this.m20; _idxSw4 = this.m21; _idxSw5 = this.m22; break;
            case 3: _idxSw3 = this.m30; _idxSw4 = this.m31; _idxSw5 = this.m32; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + row);
        }
        d.x = _idxSw3;
        d.y = _idxSw4;
        d.z = _idxSw5;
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
    public Float3 getRow(int row, @Mutated Float3 dest) {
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
    public Double3 getRow(int row, @Mutated Double3 dest) {
        Double3Impl d = (Double3Impl) dest;
        float _idxSw6;
        float _idxSw7;
        float _idxSw8;
        switch (row) {
            case 0: _idxSw6 = this.m00; _idxSw7 = this.m01; _idxSw8 = this.m02; break;
            case 1: _idxSw6 = this.m10; _idxSw7 = this.m11; _idxSw8 = this.m12; break;
            case 2: _idxSw6 = this.m20; _idxSw7 = this.m21; _idxSw8 = this.m22; break;
            case 3: _idxSw6 = this.m30; _idxSw7 = this.m31; _idxSw8 = this.m32; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + row);
        }
        d.x = _idxSw6;
        d.y = _idxSw7;
        d.z = _idxSw8;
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
            return (float) java.lang.Math.sqrt(java.lang.Math.fma(this.m00, this.m00, java.lang.Math.fma(this.m01, this.m01, this.m02 * this.m02)) + java.lang.Math.fma(this.m10, this.m10, java.lang.Math.fma(this.m11, this.m11, this.m12 * this.m12)) + (java.lang.Math.fma(this.m20, this.m20, java.lang.Math.fma(this.m21, this.m21, this.m22 * this.m22)) + java.lang.Math.fma(this.m30, this.m30, java.lang.Math.fma(this.m31, this.m31, this.m32 * this.m32))));
        } else {
            return (float) java.lang.Math.sqrt(((this.m00) * (this.m00) + (((this.m01) * (this.m01) + (this.m02 * this.m02)))) + ((this.m10) * (this.m10) + (((this.m11) * (this.m11) + (this.m12 * this.m12)))) + (((this.m20) * (this.m20) + (((this.m21) * (this.m21) + (this.m22 * this.m22)))) + ((this.m30) * (this.m30) + (((this.m31) * (this.m31) + (this.m32 * this.m32))))));
        }
    }

    /**
     * Private body of {@code transpose}, specialized by runtime matrix properties; reached only
     * through the public {@code transpose} dispatcher.
     */
    private Float3x4 transpose_identity(@Mutated Float3x4 dest) {
        Float3x4Impl d = (Float3x4Impl) dest;
        d.m00 = 1.0f;
        d.m01 = 0.0f;
        d.m02 = 0.0f;
        d.m03 = 0.0f;
        d.m10 = 0.0f;
        d.m11 = 1.0f;
        d.m12 = 0.0f;
        d.m13 = 0.0f;
        d.m20 = 0.0f;
        d.m21 = 0.0f;
        d.m22 = 1.0f;
        d.m23 = 0.0f;
        d.properties = Joml.BIT_IDENTITY;
        return d;
    }

    /**
     * Private body of {@code transpose}, specialized by runtime matrix properties; reached only
     * through the public {@code transpose} dispatcher.
     */
    private Float3x4 transpose_general(@Mutated Float3x4 dest) {
        Float3x4Impl d = (Float3x4Impl) dest;
        d.m00 = this.m00;
        d.m01 = this.m10;
        d.m02 = this.m20;
        d.m03 = this.m30;
        d.m10 = this.m01;
        d.m11 = this.m11;
        d.m12 = this.m21;
        d.m13 = this.m31;
        d.m20 = this.m02;
        d.m21 = this.m12;
        d.m22 = this.m22;
        d.m23 = this.m32;
        d.properties = Joml.BIT_AFFINE;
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
    public Float3x4 transpose(@Mutated Float3x4 dest) {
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
    public Double3x4 transpose(@Mutated Double3x4 dest) {
        Double3x4Impl d = (Double3x4Impl) dest;
        d.m00 = this.m00;
        d.m01 = this.m10;
        d.m02 = this.m20;
        d.m03 = this.m30;
        d.m10 = this.m01;
        d.m11 = this.m11;
        d.m12 = this.m21;
        d.m13 = this.m31;
        d.m20 = this.m02;
        d.m21 = this.m12;
        d.m22 = this.m22;
        d.m23 = this.m32;
        d.properties = Joml.BIT_AFFINE;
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
    public Float4x3 add(Float4x3R other, @Mutated Float4x3 dest) {
        Float4x3Impl d = (Float4x3Impl) dest;
        Float4x3Impl otherImpl = (Float4x3Impl) other;
        d.m00 = otherImpl.m00 + this.m00;
        d.m10 = otherImpl.m10 + this.m10;
        d.m20 = otherImpl.m20 + this.m20;
        d.m30 = otherImpl.m30 + this.m30;
        d.m01 = otherImpl.m01 + this.m01;
        d.m11 = otherImpl.m11 + this.m11;
        d.m21 = otherImpl.m21 + this.m21;
        d.m31 = otherImpl.m31 + this.m31;
        d.m02 = otherImpl.m02 + this.m02;
        d.m12 = otherImpl.m12 + this.m12;
        d.m22 = otherImpl.m22 + this.m22;
        d.m32 = otherImpl.m32 + this.m32;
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
    public Double4x3 add(Float4x3R other, @Mutated Double4x3 dest) {
        Float4x3Impl otherImpl = (Float4x3Impl) other;
        float m00 = otherImpl.m00;
        float m01 = otherImpl.m01;
        float m02 = otherImpl.m02;
        float m10 = otherImpl.m10;
        float m11 = otherImpl.m11;
        float m12 = otherImpl.m12;
        float m20 = otherImpl.m20;
        float m21 = otherImpl.m21;
        float m22 = otherImpl.m22;
        float m30 = otherImpl.m30;
        float m31 = otherImpl.m31;
        float m32 = otherImpl.m32;
        Double4x3Impl d = (Double4x3Impl) dest;
        d.m00 = m00 + this.m00;
        d.m10 = m10 + this.m10;
        d.m20 = m20 + this.m20;
        d.m30 = m30 + this.m30;
        d.m01 = m01 + this.m01;
        d.m11 = m11 + this.m11;
        d.m21 = m21 + this.m21;
        d.m31 = m31 + this.m31;
        d.m02 = m02 + this.m02;
        d.m12 = m12 + this.m12;
        d.m22 = m22 + this.m22;
        d.m32 = m32 + this.m32;
        d.properties = 0;
        return d;
    }

    /**
     * Add ({@code m00}, {@code m01}, {@code m02}, {@code m10}, {@code m11}, {@code m12},
     * {@code m20}, {@code m21}, {@code m22}, {@code m30}, {@code m31}, {@code m32}) to this matrix
     * and store the result in {@code dest}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m02 the element in row 0, column 2 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @param m20 the element in row 2, column 0 of the matrix
     * @param m21 the element in row 2, column 1 of the matrix
     * @param m22 the element in row 2, column 2 of the matrix
     * @param m30 the element in row 3, column 0 of the matrix
     * @param m31 the element in row 3, column 1 of the matrix
     * @param m32 the element in row 3, column 2 of the matrix
     * @param dest will hold the result
     * @return dest
     */
    public Float4x3 add(float m00, float m01, float m02, float m10, float m11, float m12, float m20, float m21, float m22, float m30, float m31, float m32, @Mutated Float4x3 dest) {
        Float4x3Impl d = (Float4x3Impl) dest;
        d.m00 = m00 + this.m00;
        d.m10 = m10 + this.m10;
        d.m20 = m20 + this.m20;
        d.m30 = m30 + this.m30;
        d.m01 = m01 + this.m01;
        d.m11 = m11 + this.m11;
        d.m21 = m21 + this.m21;
        d.m31 = m31 + this.m31;
        d.m02 = m02 + this.m02;
        d.m12 = m12 + this.m12;
        d.m22 = m22 + this.m22;
        d.m32 = m32 + this.m32;
        d.properties = 0;
        return d;
    }

    /**
     * Add ({@code m00}, {@code m01}, {@code m02}, {@code m10}, {@code m11}, {@code m12},
     * {@code m20}, {@code m21}, {@code m22}, {@code m30}, {@code m31}, {@code m32}) to this matrix
     * and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m02 the element in row 0, column 2 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @param m20 the element in row 2, column 0 of the matrix
     * @param m21 the element in row 2, column 1 of the matrix
     * @param m22 the element in row 2, column 2 of the matrix
     * @param m30 the element in row 3, column 0 of the matrix
     * @param m31 the element in row 3, column 1 of the matrix
     * @param m32 the element in row 3, column 2 of the matrix
     * @param dest will hold the result
     * @return dest
     */
    public Double4x3 add(float m00, float m01, float m02, float m10, float m11, float m12, float m20, float m21, float m22, float m30, float m31, float m32, @Mutated Double4x3 dest) {
        Double4x3Impl d = (Double4x3Impl) dest;
        d.m00 = m00 + this.m00;
        d.m10 = m10 + this.m10;
        d.m20 = m20 + this.m20;
        d.m30 = m30 + this.m30;
        d.m01 = m01 + this.m01;
        d.m11 = m11 + this.m11;
        d.m21 = m21 + this.m21;
        d.m31 = m31 + this.m31;
        d.m02 = m02 + this.m02;
        d.m12 = m12 + this.m12;
        d.m22 = m22 + this.m22;
        d.m32 = m32 + this.m32;
        d.properties = 0;
        return d;
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Float4x3 mul_identity(float scalar, @Mutated Float4x3 dest) {
        Float4x3Impl d = (Float4x3Impl) dest;
        d.m00 = scalar;
        d.m10 = 0.0f;
        d.m20 = 0.0f;
        d.m30 = 0.0f;
        d.m01 = 0.0f;
        d.m11 = scalar;
        d.m21 = 0.0f;
        d.m31 = 0.0f;
        d.m02 = 0.0f;
        d.m12 = 0.0f;
        d.m22 = scalar;
        d.m32 = 0.0f;
        d.properties = 0;
        return d;
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Float4x3 mul_general_fma(float scalar, @Mutated Float4x3 dest) {
        Float4x3Impl d = (Float4x3Impl) dest;
        d.m00 = scalar * this.m00;
        d.m10 = scalar * this.m10;
        d.m20 = scalar * this.m20;
        d.m30 = scalar * this.m30;
        d.m01 = scalar * this.m01;
        d.m11 = scalar * this.m11;
        d.m21 = scalar * this.m21;
        d.m31 = scalar * this.m31;
        d.m02 = scalar * this.m02;
        d.m12 = scalar * this.m12;
        d.m22 = scalar * this.m22;
        d.m32 = scalar * this.m32;
        d.properties = 0;
        return d;
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Float4x3 mul_general_mulAdd(float scalar, @Mutated Float4x3 dest) {
        Float4x3Impl d = (Float4x3Impl) dest;
        d.m00 = scalar * this.m00;
        d.m10 = scalar * this.m10;
        d.m20 = scalar * this.m20;
        d.m30 = scalar * this.m30;
        d.m01 = scalar * this.m01;
        d.m11 = scalar * this.m11;
        d.m21 = scalar * this.m21;
        d.m31 = scalar * this.m31;
        d.m02 = scalar * this.m02;
        d.m12 = scalar * this.m12;
        d.m22 = scalar * this.m22;
        d.m32 = scalar * this.m32;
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
    public Float4x3 mul(float scalar, @Mutated Float4x3 dest) {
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
    @Mutated public Float4x3 mul(float scalar) {
        if (org.joml2.internal.FmaSwitch.ON) {
            if (Joml.RETURN_NEW) return mul(scalar, Joml.float4x3());
            if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) {
                this.m00 = scalar;
                this.m11 = scalar;
                this.m22 = scalar;
                this.properties = 0;
                return this;
            }
            return mul_general_fma(scalar, this);
        } else {
            if (Joml.RETURN_NEW) return mul(scalar, Joml.float4x3());
            if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) {
                this.m00 = scalar;
                this.m11 = scalar;
                this.m22 = scalar;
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
    public Double4x3 mul(float scalar, @Mutated Double4x3 dest) {
        Double4x3Impl d = (Double4x3Impl) dest;
        d.m00 = scalar * this.m00;
        d.m10 = scalar * this.m10;
        d.m20 = scalar * this.m20;
        d.m30 = scalar * this.m30;
        d.m01 = scalar * this.m01;
        d.m11 = scalar * this.m11;
        d.m21 = scalar * this.m21;
        d.m31 = scalar * this.m31;
        d.m02 = scalar * this.m02;
        d.m12 = scalar * this.m12;
        d.m22 = scalar * this.m22;
        d.m32 = scalar * this.m32;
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
    public Float4x3 negate(@Mutated Float4x3 dest) {
        Float4x3Impl d = (Float4x3Impl) dest;
        d.m00 = -this.m00;
        d.m10 = -this.m10;
        d.m20 = -this.m20;
        d.m30 = -this.m30;
        d.m01 = -this.m01;
        d.m11 = -this.m11;
        d.m21 = -this.m21;
        d.m31 = -this.m31;
        d.m02 = -this.m02;
        d.m12 = -this.m12;
        d.m22 = -this.m22;
        d.m32 = -this.m32;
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
    public Double4x3 negate(@Mutated Double4x3 dest) {
        Double4x3Impl d = (Double4x3Impl) dest;
        d.m00 = -this.m00;
        d.m10 = -this.m10;
        d.m20 = -this.m20;
        d.m30 = -this.m30;
        d.m01 = -this.m01;
        d.m11 = -this.m11;
        d.m21 = -this.m21;
        d.m31 = -this.m31;
        d.m02 = -this.m02;
        d.m12 = -this.m12;
        d.m22 = -this.m22;
        d.m32 = -this.m32;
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
    public Float4x3 sub(Float4x3R other, @Mutated Float4x3 dest) {
        Float4x3Impl d = (Float4x3Impl) dest;
        Float4x3Impl otherImpl = (Float4x3Impl) other;
        d.m00 = this.m00 - otherImpl.m00;
        d.m10 = this.m10 - otherImpl.m10;
        d.m20 = this.m20 - otherImpl.m20;
        d.m30 = this.m30 - otherImpl.m30;
        d.m01 = this.m01 - otherImpl.m01;
        d.m11 = this.m11 - otherImpl.m11;
        d.m21 = this.m21 - otherImpl.m21;
        d.m31 = this.m31 - otherImpl.m31;
        d.m02 = this.m02 - otherImpl.m02;
        d.m12 = this.m12 - otherImpl.m12;
        d.m22 = this.m22 - otherImpl.m22;
        d.m32 = this.m32 - otherImpl.m32;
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
    public Double4x3 sub(Float4x3R other, @Mutated Double4x3 dest) {
        Float4x3Impl otherImpl = (Float4x3Impl) other;
        float m00 = otherImpl.m00;
        float m01 = otherImpl.m01;
        float m02 = otherImpl.m02;
        float m10 = otherImpl.m10;
        float m11 = otherImpl.m11;
        float m12 = otherImpl.m12;
        float m20 = otherImpl.m20;
        float m21 = otherImpl.m21;
        float m22 = otherImpl.m22;
        float m30 = otherImpl.m30;
        float m31 = otherImpl.m31;
        float m32 = otherImpl.m32;
        Double4x3Impl d = (Double4x3Impl) dest;
        d.m00 = this.m00 - m00;
        d.m10 = this.m10 - m10;
        d.m20 = this.m20 - m20;
        d.m30 = this.m30 - m30;
        d.m01 = this.m01 - m01;
        d.m11 = this.m11 - m11;
        d.m21 = this.m21 - m21;
        d.m31 = this.m31 - m31;
        d.m02 = this.m02 - m02;
        d.m12 = this.m12 - m12;
        d.m22 = this.m22 - m22;
        d.m32 = this.m32 - m32;
        d.properties = 0;
        return d;
    }

    /**
     * Subtract ({@code m00}, {@code m01}, {@code m02}, {@code m10}, {@code m11}, {@code m12},
     * {@code m20}, {@code m21}, {@code m22}, {@code m30}, {@code m31}, {@code m32}) from this
     * matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m02 the element in row 0, column 2 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @param m20 the element in row 2, column 0 of the matrix
     * @param m21 the element in row 2, column 1 of the matrix
     * @param m22 the element in row 2, column 2 of the matrix
     * @param m30 the element in row 3, column 0 of the matrix
     * @param m31 the element in row 3, column 1 of the matrix
     * @param m32 the element in row 3, column 2 of the matrix
     * @param dest will hold the result
     * @return dest
     */
    public Float4x3 sub(float m00, float m01, float m02, float m10, float m11, float m12, float m20, float m21, float m22, float m30, float m31, float m32, @Mutated Float4x3 dest) {
        Float4x3Impl d = (Float4x3Impl) dest;
        d.m00 = this.m00 - m00;
        d.m10 = this.m10 - m10;
        d.m20 = this.m20 - m20;
        d.m30 = this.m30 - m30;
        d.m01 = this.m01 - m01;
        d.m11 = this.m11 - m11;
        d.m21 = this.m21 - m21;
        d.m31 = this.m31 - m31;
        d.m02 = this.m02 - m02;
        d.m12 = this.m12 - m12;
        d.m22 = this.m22 - m22;
        d.m32 = this.m32 - m32;
        d.properties = 0;
        return d;
    }

    /**
     * Subtract ({@code m00}, {@code m01}, {@code m02}, {@code m10}, {@code m11}, {@code m12},
     * {@code m20}, {@code m21}, {@code m22}, {@code m30}, {@code m31}, {@code m32}) from this
     * matrix and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m02 the element in row 0, column 2 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @param m20 the element in row 2, column 0 of the matrix
     * @param m21 the element in row 2, column 1 of the matrix
     * @param m22 the element in row 2, column 2 of the matrix
     * @param m30 the element in row 3, column 0 of the matrix
     * @param m31 the element in row 3, column 1 of the matrix
     * @param m32 the element in row 3, column 2 of the matrix
     * @param dest will hold the result
     * @return dest
     */
    public Double4x3 sub(float m00, float m01, float m02, float m10, float m11, float m12, float m20, float m21, float m22, float m30, float m31, float m32, @Mutated Double4x3 dest) {
        Double4x3Impl d = (Double4x3Impl) dest;
        d.m00 = this.m00 - m00;
        d.m10 = this.m10 - m10;
        d.m20 = this.m20 - m20;
        d.m30 = this.m30 - m30;
        d.m01 = this.m01 - m01;
        d.m11 = this.m11 - m11;
        d.m21 = this.m21 - m21;
        d.m31 = this.m31 - m31;
        d.m02 = this.m02 - m02;
        d.m12 = this.m12 - m12;
        d.m22 = this.m22 - m22;
        d.m32 = this.m32 - m32;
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
    @Mutated public Float4x3 set(Float4x3R v) {
        Float4x3Impl vImpl = (Float4x3Impl) v;
        this.m00 = vImpl.m00;
        this.m10 = vImpl.m10;
        this.m20 = vImpl.m20;
        this.m30 = vImpl.m30;
        this.m01 = vImpl.m01;
        this.m11 = vImpl.m11;
        this.m21 = vImpl.m21;
        this.m31 = vImpl.m31;
        this.m02 = vImpl.m02;
        this.m12 = vImpl.m12;
        this.m22 = vImpl.m22;
        this.m32 = vImpl.m32;
        this.properties = ((Float4x3Impl) v).properties;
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
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @param m20 the element in row 2, column 0 of the matrix
     * @param m21 the element in row 2, column 1 of the matrix
     * @param m22 the element in row 2, column 2 of the matrix
     * @param m30 the element in row 3, column 0 of the matrix
     * @param m31 the element in row 3, column 1 of the matrix
     * @param m32 the element in row 3, column 2 of the matrix
     * @return this
     */
    @Mutated public Float4x3 set(float m00, float m01, float m02, float m10, float m11, float m12, float m20, float m21, float m22, float m30, float m31, float m32) {
        this.m00 = m00;
        this.m10 = m10;
        this.m20 = m20;
        this.m30 = m30;
        this.m01 = m01;
        this.m11 = m11;
        this.m21 = m21;
        this.m31 = m31;
        this.m02 = m02;
        this.m12 = m12;
        this.m22 = m22;
        this.m32 = m32;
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
    public Double4x3 toDouble(@Mutated Double4x3 dest) {
        Double4x3Impl d = (Double4x3Impl) dest;
        d.m00 = this.m00;
        d.m10 = this.m10;
        d.m20 = this.m20;
        d.m30 = this.m30;
        d.m01 = this.m01;
        d.m11 = this.m11;
        d.m21 = this.m21;
        d.m31 = this.m31;
        d.m02 = this.m02;
        d.m12 = this.m12;
        d.m22 = this.m22;
        d.m32 = this.m32;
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
    @Mutated public Float4x3 makeIdentity() {
        this.m00 = 1.0f;
        this.m10 = 0.0f;
        this.m20 = 0.0f;
        this.m30 = 0.0f;
        this.m01 = 0.0f;
        this.m11 = 1.0f;
        this.m21 = 0.0f;
        this.m31 = 0.0f;
        this.m02 = 0.0f;
        this.m12 = 0.0f;
        this.m22 = 1.0f;
        this.m32 = 0.0f;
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
    public Float4x3 lerp(Float4x3R other, float t, @Mutated Float4x3 dest) {
        Float4x3Impl otherImpl = (Float4x3Impl) other;
        if (!org.joml2.internal.FmaSwitch.ON) return lerp_mulAdd(other, t, dest);
        Float4x3Impl d = (Float4x3Impl) dest;
        float _r0 = otherImpl.m00;
        float _r1 = this.m00;
        float _r2 = otherImpl.m01;
        float _r3 = this.m01;
        float _r4 = otherImpl.m02;
        float _r5 = this.m02;
        float _r6 = otherImpl.m10;
        float _r7 = this.m10;
        float _r8 = otherImpl.m11;
        float _r9 = this.m11;
        float _r10 = otherImpl.m12;
        float _r11 = this.m12;
        float _r12 = otherImpl.m20;
        float _r13 = this.m20;
        float _r14 = otherImpl.m21;
        float _r15 = this.m21;
        float _r16 = otherImpl.m22;
        float _r17 = this.m22;
        float _r18 = otherImpl.m30;
        float _r19 = this.m30;
        float _r20 = otherImpl.m31;
        float _r21 = this.m31;
        float _r22 = otherImpl.m32;
        float _r23 = this.m32;
        d.m00 = java.lang.Math.fma(t, _r0 - _r1, _r1);
        d.m01 = java.lang.Math.fma(t, _r2 - _r3, _r3);
        d.m02 = java.lang.Math.fma(t, _r4 - _r5, _r5);
        d.m10 = java.lang.Math.fma(t, _r6 - _r7, _r7);
        d.m11 = java.lang.Math.fma(t, _r8 - _r9, _r9);
        return lerp_sb88bc4e2_1_fma(other, t, d, _r10, _r11, _r12, _r13, _r14, _r15, _r16, _r17, _r18, _r19, _r20, _r21, _r22, _r23);
    }

    /** {@code lerp} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float4x3 lerp_mulAdd(Float4x3R other, float t, @Mutated Float4x3 dest) {
        Float4x3Impl d = (Float4x3Impl) dest;
        Float4x3Impl otherImpl = (Float4x3Impl) other;
        float _r0 = otherImpl.m00;
        float _r1 = this.m00;
        float _r2 = otherImpl.m01;
        float _r3 = this.m01;
        float _r4 = otherImpl.m02;
        float _r5 = this.m02;
        float _r6 = otherImpl.m10;
        float _r7 = this.m10;
        float _r8 = otherImpl.m11;
        float _r9 = this.m11;
        float _r10 = otherImpl.m12;
        float _r11 = this.m12;
        float _r12 = otherImpl.m20;
        float _r13 = this.m20;
        float _r14 = otherImpl.m21;
        float _r15 = this.m21;
        float _r16 = otherImpl.m22;
        float _r17 = this.m22;
        float _r18 = otherImpl.m30;
        float _r19 = this.m30;
        float _r20 = otherImpl.m31;
        float _r21 = this.m31;
        float _r22 = otherImpl.m32;
        float _r23 = this.m32;
        d.m00 = ((t) * (_r0 - _r1) + (_r1));
        d.m01 = ((t) * (_r2 - _r3) + (_r3));
        d.m02 = ((t) * (_r4 - _r5) + (_r5));
        d.m10 = ((t) * (_r6 - _r7) + (_r7));
        d.m11 = ((t) * (_r8 - _r9) + (_r9));
        return lerp_sb88bc4e2_1_mulAdd(other, t, d, _r10, _r11, _r12, _r13, _r14, _r15, _r16, _r17, _r18, _r19, _r20, _r21, _r22, _r23);
    }

    /** Piece 2 of {@code lerp}, split to fit the inline budget; reached only through it. */
    private Float4x3 lerp_sb88bc4e2_1_fma(Float4x3R other, float t, Float4x3Impl d, float _r10, float _r11, float _r12, float _r13, float _r14, float _r15, float _r16, float _r17, float _r18, float _r19, float _r20, float _r21, float _r22, float _r23) {
        d.m12 = java.lang.Math.fma(t, _r10 - _r11, _r11);
        d.m20 = java.lang.Math.fma(t, _r12 - _r13, _r13);
        d.m21 = java.lang.Math.fma(t, _r14 - _r15, _r15);
        d.m22 = java.lang.Math.fma(t, _r16 - _r17, _r17);
        d.m30 = java.lang.Math.fma(t, _r18 - _r19, _r19);
        d.m31 = java.lang.Math.fma(t, _r20 - _r21, _r21);
        d.m32 = java.lang.Math.fma(t, _r22 - _r23, _r23);
        d.properties = this.properties & ((Float4x3Impl) other).properties;
        return d;
    }

    /** Piece 2 of {@code lerp}, split to fit the inline budget; reached only through it. */
    private Float4x3 lerp_sb88bc4e2_1_mulAdd(Float4x3R other, float t, Float4x3Impl d, float _r10, float _r11, float _r12, float _r13, float _r14, float _r15, float _r16, float _r17, float _r18, float _r19, float _r20, float _r21, float _r22, float _r23) {
        d.m12 = ((t) * (_r10 - _r11) + (_r11));
        d.m20 = ((t) * (_r12 - _r13) + (_r13));
        d.m21 = ((t) * (_r14 - _r15) + (_r15));
        d.m22 = ((t) * (_r16 - _r17) + (_r17));
        d.m30 = ((t) * (_r18 - _r19) + (_r19));
        d.m31 = ((t) * (_r20 - _r21) + (_r21));
        d.m32 = ((t) * (_r22 - _r23) + (_r23));
        d.properties = this.properties & ((Float4x3Impl) other).properties;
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
    public Double4x3 lerp(Float4x3R other, float t, @Mutated Double4x3 dest) {
        Float4x3Impl otherImpl = (Float4x3Impl) other;
        float m00 = otherImpl.m00;
        float m01 = otherImpl.m01;
        float m02 = otherImpl.m02;
        float m10 = otherImpl.m10;
        float m11 = otherImpl.m11;
        float m12 = otherImpl.m12;
        float m20 = otherImpl.m20;
        float m21 = otherImpl.m21;
        float m22 = otherImpl.m22;
        float m30 = otherImpl.m30;
        float m31 = otherImpl.m31;
        float m32 = otherImpl.m32;
        if (org.joml2.internal.FmaSwitch.ON) return lerp_fma(m00, m01, m02, m10, m11, m12, m20, m21, m22, m30, m31, m32, t, dest);
        return lerp_mulAdd(m00, m01, m02, m10, m11, m12, m20, m21, m22, m30, m31, m32, t, dest);
    }

    /**
     * Linearly interpolate between this matrix and ({@code m00}, {@code m01}, {@code m02},
     * {@code m10}, {@code m11}, {@code m12}, {@code m20}, {@code m21}, {@code m22}, {@code m30},
     * {@code m31}, {@code m32}) using the interpolation factor {@code t} and store the result in
     * {@code dest}.
     * <p>
     * The interpolation starts at this matrix (interpolation factor {@code 0}) and ends at
     * ({@code m00}, {@code m01}, {@code m02}, {@code m10}, {@code m11}, {@code m12}, {@code m20},
     * {@code m21}, {@code m22}, {@code m30}, {@code m31}, {@code m32}) (interpolation factor
     * {@code 1}). Each linearly interpolated component is {@code this + (other - this) * t}, as in
     * JOML and glMatrix: monotone in {@code t} and exact at {@code 0}, but at {@code 1} exact only
     * up to the rounding of {@code other - this}, which shows when this component is much larger in
     * magnitude than the other one (1e8 towards 1 ends at 0).
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m02 the element in row 0, column 2 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @param m20 the element in row 2, column 0 of the matrix
     * @param m21 the element in row 2, column 1 of the matrix
     * @param m22 the element in row 2, column 2 of the matrix
     * @param m30 the element in row 3, column 0 of the matrix
     * @param m31 the element in row 3, column 1 of the matrix
     * @param m32 the element in row 3, column 2 of the matrix
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @param dest will hold the result
     * @return dest
     */
    public Float4x3 lerp(float m00, float m01, float m02, float m10, float m11, float m12, float m20, float m21, float m22, float m30, float m31, float m32, float t, @Mutated Float4x3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return lerp_mulAdd(m00, m01, m02, m10, m11, m12, m20, m21, m22, m30, m31, m32, t, dest);
        Float4x3Impl d = (Float4x3Impl) dest;
        d.m00 = java.lang.Math.fma(t, m00 - this.m00, this.m00);
        d.m10 = java.lang.Math.fma(t, m10 - this.m10, this.m10);
        d.m20 = java.lang.Math.fma(t, m20 - this.m20, this.m20);
        d.m30 = java.lang.Math.fma(t, m30 - this.m30, this.m30);
        d.m01 = java.lang.Math.fma(t, m01 - this.m01, this.m01);
        d.m11 = java.lang.Math.fma(t, m11 - this.m11, this.m11);
        d.m21 = java.lang.Math.fma(t, m21 - this.m21, this.m21);
        d.m31 = java.lang.Math.fma(t, m31 - this.m31, this.m31);
        d.m02 = java.lang.Math.fma(t, m02 - this.m02, this.m02);
        d.m12 = java.lang.Math.fma(t, m12 - this.m12, this.m12);
        d.m22 = java.lang.Math.fma(t, m22 - this.m22, this.m22);
        d.m32 = java.lang.Math.fma(t, m32 - this.m32, this.m32);
        d.properties = 0;
        return d;
    }

    /** {@code lerp} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float4x3 lerp_mulAdd(float m00, float m01, float m02, float m10, float m11, float m12, float m20, float m21, float m22, float m30, float m31, float m32, float t, @Mutated Float4x3 dest) {
        Float4x3Impl d = (Float4x3Impl) dest;
        d.m00 = ((t) * (m00 - this.m00) + (this.m00));
        d.m10 = ((t) * (m10 - this.m10) + (this.m10));
        d.m20 = ((t) * (m20 - this.m20) + (this.m20));
        d.m30 = ((t) * (m30 - this.m30) + (this.m30));
        d.m01 = ((t) * (m01 - this.m01) + (this.m01));
        d.m11 = ((t) * (m11 - this.m11) + (this.m11));
        d.m21 = ((t) * (m21 - this.m21) + (this.m21));
        d.m31 = ((t) * (m31 - this.m31) + (this.m31));
        d.m02 = ((t) * (m02 - this.m02) + (this.m02));
        d.m12 = ((t) * (m12 - this.m12) + (this.m12));
        d.m22 = ((t) * (m22 - this.m22) + (this.m22));
        d.m32 = ((t) * (m32 - this.m32) + (this.m32));
        d.properties = 0;
        return d;
    }

    /**
     * Linearly interpolate between this matrix and ({@code m00}, {@code m01}, {@code m02},
     * {@code m10}, {@code m11}, {@code m12}, {@code m20}, {@code m21}, {@code m22}, {@code m30},
     * {@code m31}, {@code m32}) using the interpolation factor {@code t} and store the result in
     * {@code dest}.
     * <p>
     * The interpolation starts at this matrix (interpolation factor {@code 0}) and ends at
     * ({@code m00}, {@code m01}, {@code m02}, {@code m10}, {@code m11}, {@code m12}, {@code m20},
     * {@code m21}, {@code m22}, {@code m30}, {@code m31}, {@code m32}) (interpolation factor
     * {@code 1}). Each linearly interpolated component is {@code this + (other - this) * t}, as in
     * JOML and glMatrix: monotone in {@code t} and exact at {@code 0}, but at {@code 1} exact only
     * up to the rounding of {@code other - this}, which shows when this component is much larger in
     * magnitude than the other one (1e8 towards 1 ends at 0).
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m02 the element in row 0, column 2 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @param m20 the element in row 2, column 0 of the matrix
     * @param m21 the element in row 2, column 1 of the matrix
     * @param m22 the element in row 2, column 2 of the matrix
     * @param m30 the element in row 3, column 0 of the matrix
     * @param m31 the element in row 3, column 1 of the matrix
     * @param m32 the element in row 3, column 2 of the matrix
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @param dest will hold the result
     * @return dest
     */
    public Double4x3 lerp(float m00, float m01, float m02, float m10, float m11, float m12, float m20, float m21, float m22, float m30, float m31, float m32, float t, @Mutated Double4x3 dest) {
        if (org.joml2.internal.FmaSwitch.ON) return lerp_fma(m00, m01, m02, m10, m11, m12, m20, m21, m22, m30, m31, m32, t, dest);
        return lerp_mulAdd(m00, m01, m02, m10, m11, m12, m20, m21, m22, m30, m31, m32, t, dest);
    }

    /** {@code lerp} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double4x3 lerp_fma(float m00, float m01, float m02, float m10, float m11, float m12, float m20, float m21, float m22, float m30, float m31, float m32, float t, @Mutated Double4x3 dest) {
        Double4x3Impl d = (Double4x3Impl) dest;
        d.m00 = java.lang.Math.fma(t, m00 - this.m00, this.m00);
        d.m10 = java.lang.Math.fma(t, m10 - this.m10, this.m10);
        d.m20 = java.lang.Math.fma(t, m20 - this.m20, this.m20);
        d.m30 = java.lang.Math.fma(t, m30 - this.m30, this.m30);
        d.m01 = java.lang.Math.fma(t, m01 - this.m01, this.m01);
        d.m11 = java.lang.Math.fma(t, m11 - this.m11, this.m11);
        d.m21 = java.lang.Math.fma(t, m21 - this.m21, this.m21);
        d.m31 = java.lang.Math.fma(t, m31 - this.m31, this.m31);
        d.m02 = java.lang.Math.fma(t, m02 - this.m02, this.m02);
        d.m12 = java.lang.Math.fma(t, m12 - this.m12, this.m12);
        d.m22 = java.lang.Math.fma(t, m22 - this.m22, this.m22);
        d.m32 = java.lang.Math.fma(t, m32 - this.m32, this.m32);
        d.properties = 0;
        return d;
    }

    /** {@code lerp} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double4x3 lerp_mulAdd(float m00, float m01, float m02, float m10, float m11, float m12, float m20, float m21, float m22, float m30, float m31, float m32, float t, @Mutated Double4x3 dest) {
        Double4x3Impl d = (Double4x3Impl) dest;
        d.m00 = ((t) * (m00 - this.m00) + (this.m00));
        d.m10 = ((t) * (m10 - this.m10) + (this.m10));
        d.m20 = ((t) * (m20 - this.m20) + (this.m20));
        d.m30 = ((t) * (m30 - this.m30) + (this.m30));
        d.m01 = ((t) * (m01 - this.m01) + (this.m01));
        d.m11 = ((t) * (m11 - this.m11) + (this.m11));
        d.m21 = ((t) * (m21 - this.m21) + (this.m21));
        d.m31 = ((t) * (m31 - this.m31) + (this.m31));
        d.m02 = ((t) * (m02 - this.m02) + (this.m02));
        d.m12 = ((t) * (m12 - this.m12) + (this.m12));
        d.m22 = ((t) * (m22 - this.m22) + (this.m22));
        d.m32 = ((t) * (m32 - this.m32) + (this.m32));
        d.properties = 0;
        return d;
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Float4x3 mul_identity(Float3x3R right, @Mutated Float4x3 dest) {
        Float4x3Impl d = (Float4x3Impl) dest;
        Float3x3Impl rightImpl = (Float3x3Impl) right;
        d.m00 = rightImpl.m00;
        d.m10 = rightImpl.m10;
        d.m20 = rightImpl.m20;
        d.m30 = 0.0f;
        d.m01 = rightImpl.m01;
        d.m11 = rightImpl.m11;
        d.m21 = rightImpl.m21;
        d.m31 = 0.0f;
        d.m02 = rightImpl.m02;
        d.m12 = rightImpl.m12;
        d.m22 = rightImpl.m22;
        d.m32 = 0.0f;
        d.properties = (((Float3x3Impl) right).properties & Joml.UNIQUE_IDENTITY) != 0 ? Joml.BIT_IDENTITY : 0;
        return d;
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Float4x3 mul_general_fma(Float3x3R right, @Mutated Float4x3 dest) {
        Float4x3Impl d = (Float4x3Impl) dest;
        Float3x3Impl rightImpl = (Float3x3Impl) right;
        float _r0 = rightImpl.m20;
        float _r1 = this.m02;
        float _r2 = rightImpl.m00;
        float _r3 = this.m00;
        float _r4 = rightImpl.m10;
        float _r5 = this.m01;
        float _r6 = rightImpl.m21;
        float _r7 = rightImpl.m01;
        float _r8 = rightImpl.m11;
        float _r9 = rightImpl.m22;
        float _r10 = rightImpl.m02;
        float _r11 = rightImpl.m12;
        float _r12 = this.m12;
        float _r13 = this.m10;
        float _r14 = this.m11;
        float _r15 = this.m22;
        float _r16 = this.m20;
        float _r17 = this.m21;
        float _r18 = this.m32;
        float _r19 = this.m30;
        float _r20 = this.m31;
        d.m00 = java.lang.Math.fma(_r0, _r1, java.lang.Math.fma(_r2, _r3, _r4 * _r5));
        d.m01 = java.lang.Math.fma(_r6, _r1, java.lang.Math.fma(_r7, _r3, _r8 * _r5));
        d.m02 = java.lang.Math.fma(_r9, _r1, java.lang.Math.fma(_r10, _r3, _r11 * _r5));
        d.m10 = java.lang.Math.fma(_r0, _r12, java.lang.Math.fma(_r2, _r13, _r4 * _r14));
        d.m11 = java.lang.Math.fma(_r6, _r12, java.lang.Math.fma(_r7, _r13, _r8 * _r14));
        return mul_general_se6f2b5d7_1_fma(d, _r0, _r2, _r4, _r6, _r7, _r8, _r9, _r10, _r11, _r12, _r13, _r14, _r15, _r16, _r17, _r18, _r19, _r20);
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Float4x3 mul_general_mulAdd(Float3x3R right, @Mutated Float4x3 dest) {
        Float4x3Impl d = (Float4x3Impl) dest;
        Float3x3Impl rightImpl = (Float3x3Impl) right;
        float _r0 = rightImpl.m20;
        float _r1 = this.m02;
        float _r2 = rightImpl.m00;
        float _r3 = this.m00;
        float _r4 = rightImpl.m10;
        float _r5 = this.m01;
        float _r6 = rightImpl.m21;
        float _r7 = rightImpl.m01;
        float _r8 = rightImpl.m11;
        float _r9 = rightImpl.m22;
        float _r10 = rightImpl.m02;
        float _r11 = rightImpl.m12;
        float _r12 = this.m12;
        float _r13 = this.m10;
        float _r14 = this.m11;
        float _r15 = this.m22;
        float _r16 = this.m20;
        float _r17 = this.m21;
        float _r18 = this.m32;
        float _r19 = this.m30;
        float _r20 = this.m31;
        d.m00 = ((_r0) * (_r1) + (((_r2) * (_r3) + (_r4 * _r5))));
        d.m01 = ((_r6) * (_r1) + (((_r7) * (_r3) + (_r8 * _r5))));
        d.m02 = ((_r9) * (_r1) + (((_r10) * (_r3) + (_r11 * _r5))));
        d.m10 = ((_r0) * (_r12) + (((_r2) * (_r13) + (_r4 * _r14))));
        d.m11 = ((_r6) * (_r12) + (((_r7) * (_r13) + (_r8 * _r14))));
        return mul_general_se6f2b5d7_1_mulAdd(d, _r0, _r2, _r4, _r6, _r7, _r8, _r9, _r10, _r11, _r12, _r13, _r14, _r15, _r16, _r17, _r18, _r19, _r20);
    }

    /** Piece 2 of {@code mul_general}, split to fit the inline budget; reached only through it. */
    private Float4x3 mul_general_se6f2b5d7_1_fma(Float4x3Impl d, float _r0, float _r2, float _r4, float _r6, float _r7, float _r8, float _r9, float _r10, float _r11, float _r12, float _r13, float _r14, float _r15, float _r16, float _r17, float _r18, float _r19, float _r20) {
        d.m12 = java.lang.Math.fma(_r9, _r12, java.lang.Math.fma(_r10, _r13, _r11 * _r14));
        d.m20 = java.lang.Math.fma(_r0, _r15, java.lang.Math.fma(_r2, _r16, _r4 * _r17));
        d.m21 = java.lang.Math.fma(_r6, _r15, java.lang.Math.fma(_r7, _r16, _r8 * _r17));
        d.m22 = java.lang.Math.fma(_r9, _r15, java.lang.Math.fma(_r10, _r16, _r11 * _r17));
        d.m30 = java.lang.Math.fma(_r0, _r18, java.lang.Math.fma(_r2, _r19, _r4 * _r20));
        d.m31 = java.lang.Math.fma(_r6, _r18, java.lang.Math.fma(_r7, _r19, _r8 * _r20));
        d.m32 = java.lang.Math.fma(_r9, _r18, java.lang.Math.fma(_r10, _r19, _r11 * _r20));
        d.properties = 0;
        return d;
    }

    /** Piece 2 of {@code mul_general}, split to fit the inline budget; reached only through it. */
    private Float4x3 mul_general_se6f2b5d7_1_mulAdd(Float4x3Impl d, float _r0, float _r2, float _r4, float _r6, float _r7, float _r8, float _r9, float _r10, float _r11, float _r12, float _r13, float _r14, float _r15, float _r16, float _r17, float _r18, float _r19, float _r20) {
        d.m12 = ((_r9) * (_r12) + (((_r10) * (_r13) + (_r11 * _r14))));
        d.m20 = ((_r0) * (_r15) + (((_r2) * (_r16) + (_r4 * _r17))));
        d.m21 = ((_r6) * (_r15) + (((_r7) * (_r16) + (_r8 * _r17))));
        d.m22 = ((_r9) * (_r15) + (((_r10) * (_r16) + (_r11 * _r17))));
        d.m30 = ((_r0) * (_r18) + (((_r2) * (_r19) + (_r4 * _r20))));
        d.m31 = ((_r6) * (_r18) + (((_r7) * (_r19) + (_r8 * _r20))));
        d.m32 = ((_r9) * (_r18) + (((_r10) * (_r19) + (_r11 * _r20))));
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
     * This is the plain 4x3 * 3x3 matrix product: the inner dimensions meet, no operand is
     * extended.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param right the right operand
     * @param dest will hold the result
     * @return dest
     */
    public Float4x3 mul(Float3x3R right, @Mutated Float4x3 dest) {
        if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) return mul_identity(right, dest);
        return (org.joml2.internal.FmaSwitch.ON ? mul_general_fma(right, dest) : mul_general_mulAdd(right, dest));
    }

    /**
     * Multiply this matrix by {@code right}.
     * <p>
     * If {@code M} is {@code this} matrix and {@code R} the operand, then the new matrix will be
     * {@code M * R}. So when transforming a vector {@code v} with the new matrix by using
     * {@code M * R * v}, the transformation of the operand will be applied first.
     * <p>
     * This is the plain 4x3 * 3x3 matrix product: the inner dimensions meet, no operand is
     * extended.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param right the right operand
     * @return this (a new instance when {@code Joml.RETURN_NEW} is enabled)
     */
    @Mutated public Float4x3 mul(Float3x3R right) {
        if (org.joml2.internal.FmaSwitch.ON) {
            if (Joml.RETURN_NEW) return mul(right, Joml.float4x3());
            if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) {
                Float3x3Impl rightImpl = (Float3x3Impl) right;
                this.m00 = rightImpl.m00;
                this.m10 = rightImpl.m10;
                this.m20 = rightImpl.m20;
                this.m01 = rightImpl.m01;
                this.m11 = rightImpl.m11;
                this.m21 = rightImpl.m21;
                this.m02 = rightImpl.m02;
                this.m12 = rightImpl.m12;
                this.m22 = rightImpl.m22;
                this.properties = (((Float3x3Impl) right).properties & Joml.UNIQUE_IDENTITY) != 0 ? Joml.BIT_IDENTITY : 0;
                return this;
            }
            return mul_general_fma(right, this);
        } else {
            if (Joml.RETURN_NEW) return mul(right, Joml.float4x3());
            if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) {
                Float3x3Impl rightImpl = (Float3x3Impl) right;
                this.m00 = rightImpl.m00;
                this.m10 = rightImpl.m10;
                this.m20 = rightImpl.m20;
                this.m01 = rightImpl.m01;
                this.m11 = rightImpl.m11;
                this.m21 = rightImpl.m21;
                this.m02 = rightImpl.m02;
                this.m12 = rightImpl.m12;
                this.m22 = rightImpl.m22;
                this.properties = (((Float3x3Impl) right).properties & Joml.UNIQUE_IDENTITY) != 0 ? Joml.BIT_IDENTITY : 0;
                return this;
            }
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
     * This is the plain 4x3 * 3x3 matrix product: the inner dimensions meet, no operand is
     * extended.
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
    public Double4x3 mul(Float3x3R right, @Mutated Double4x3 dest) {
        Float3x3Impl rightImpl = (Float3x3Impl) right;
        if (!org.joml2.internal.FmaSwitch.ON) return mul_mulAdd(right, dest);
        Double4x3Impl d = (Double4x3Impl) dest;
        float _r0 = rightImpl.m20;
        float _r1 = this.m02;
        float _r2 = rightImpl.m00;
        float _r3 = this.m00;
        float _r4 = rightImpl.m10;
        float _r5 = this.m01;
        float _r6 = rightImpl.m21;
        float _r7 = rightImpl.m01;
        float _r8 = rightImpl.m11;
        float _r9 = rightImpl.m22;
        float _r10 = rightImpl.m02;
        float _r11 = rightImpl.m12;
        float _r12 = this.m12;
        float _r13 = this.m10;
        float _r14 = this.m11;
        float _r15 = this.m22;
        float _r16 = this.m20;
        float _r17 = this.m21;
        float _r18 = this.m32;
        float _r19 = this.m30;
        float _r20 = this.m31;
        d.m00 = java.lang.Math.fma(_r0, _r1, java.lang.Math.fma(_r2, _r3, _r4 * _r5));
        d.m01 = java.lang.Math.fma(_r6, _r1, java.lang.Math.fma(_r7, _r3, _r8 * _r5));
        d.m02 = java.lang.Math.fma(_r9, _r1, java.lang.Math.fma(_r10, _r3, _r11 * _r5));
        d.m10 = java.lang.Math.fma(_r0, _r12, java.lang.Math.fma(_r2, _r13, _r4 * _r14));
        return mul_se021cdfd_1_fma(d, _r0, _r2, _r4, _r6, _r7, _r8, _r9, _r10, _r11, _r12, _r13, _r14, _r15, _r16, _r17, _r18, _r19, _r20);
    }

    /** {@code mul} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double4x3 mul_mulAdd(Float3x3R right, @Mutated Double4x3 dest) {
        Double4x3Impl d = (Double4x3Impl) dest;
        Float3x3Impl rightImpl = (Float3x3Impl) right;
        float _r0 = rightImpl.m20;
        float _r1 = this.m02;
        float _r2 = rightImpl.m00;
        float _r3 = this.m00;
        float _r4 = rightImpl.m10;
        float _r5 = this.m01;
        float _r6 = rightImpl.m21;
        float _r7 = rightImpl.m01;
        float _r8 = rightImpl.m11;
        float _r9 = rightImpl.m22;
        float _r10 = rightImpl.m02;
        float _r11 = rightImpl.m12;
        float _r12 = this.m12;
        float _r13 = this.m10;
        float _r14 = this.m11;
        float _r15 = this.m22;
        float _r16 = this.m20;
        float _r17 = this.m21;
        float _r18 = this.m32;
        float _r19 = this.m30;
        float _r20 = this.m31;
        d.m00 = ((_r0) * (_r1) + (((_r2) * (_r3) + (_r4 * _r5))));
        d.m01 = ((_r6) * (_r1) + (((_r7) * (_r3) + (_r8 * _r5))));
        d.m02 = ((_r9) * (_r1) + (((_r10) * (_r3) + (_r11 * _r5))));
        d.m10 = ((_r0) * (_r12) + (((_r2) * (_r13) + (_r4 * _r14))));
        return mul_se021cdfd_1_mulAdd(d, _r0, _r2, _r4, _r6, _r7, _r8, _r9, _r10, _r11, _r12, _r13, _r14, _r15, _r16, _r17, _r18, _r19, _r20);
    }

    /** Piece 2 of {@code mul}, split to fit the inline budget; reached only through it. */
    private Double4x3 mul_se021cdfd_1_fma(Double4x3Impl d, float _r0, float _r2, float _r4, float _r6, float _r7, float _r8, float _r9, float _r10, float _r11, float _r12, float _r13, float _r14, float _r15, float _r16, float _r17, float _r18, float _r19, float _r20) {
        d.m11 = java.lang.Math.fma(_r6, _r12, java.lang.Math.fma(_r7, _r13, _r8 * _r14));
        d.m12 = java.lang.Math.fma(_r9, _r12, java.lang.Math.fma(_r10, _r13, _r11 * _r14));
        d.m20 = java.lang.Math.fma(_r0, _r15, java.lang.Math.fma(_r2, _r16, _r4 * _r17));
        d.m21 = java.lang.Math.fma(_r6, _r15, java.lang.Math.fma(_r7, _r16, _r8 * _r17));
        d.m22 = java.lang.Math.fma(_r9, _r15, java.lang.Math.fma(_r10, _r16, _r11 * _r17));
        d.m30 = java.lang.Math.fma(_r0, _r18, java.lang.Math.fma(_r2, _r19, _r4 * _r20));
        d.m31 = java.lang.Math.fma(_r6, _r18, java.lang.Math.fma(_r7, _r19, _r8 * _r20));
        d.m32 = java.lang.Math.fma(_r9, _r18, java.lang.Math.fma(_r10, _r19, _r11 * _r20));
        d.properties = 0;
        return d;
    }

    /** Piece 2 of {@code mul}, split to fit the inline budget; reached only through it. */
    private Double4x3 mul_se021cdfd_1_mulAdd(Double4x3Impl d, float _r0, float _r2, float _r4, float _r6, float _r7, float _r8, float _r9, float _r10, float _r11, float _r12, float _r13, float _r14, float _r15, float _r16, float _r17, float _r18, float _r19, float _r20) {
        d.m11 = ((_r6) * (_r12) + (((_r7) * (_r13) + (_r8 * _r14))));
        d.m12 = ((_r9) * (_r12) + (((_r10) * (_r13) + (_r11 * _r14))));
        d.m20 = ((_r0) * (_r15) + (((_r2) * (_r16) + (_r4 * _r17))));
        d.m21 = ((_r6) * (_r15) + (((_r7) * (_r16) + (_r8 * _r17))));
        d.m22 = ((_r9) * (_r15) + (((_r10) * (_r16) + (_r11 * _r17))));
        d.m30 = ((_r0) * (_r18) + (((_r2) * (_r19) + (_r4 * _r20))));
        d.m31 = ((_r6) * (_r18) + (((_r7) * (_r19) + (_r8 * _r20))));
        d.m32 = ((_r9) * (_r18) + (((_r10) * (_r19) + (_r11 * _r20))));
        d.properties = 0;
        return d;
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Float4x3 preMul_identity(Float4x4R other, @Mutated Float4x3 dest) {
        Float4x3Impl d = (Float4x3Impl) dest;
        Float4x4Impl otherImpl = (Float4x4Impl) other;
        d.m00 = otherImpl.m00;
        d.m10 = otherImpl.m10;
        d.m20 = otherImpl.m20;
        d.m30 = otherImpl.m30;
        d.m01 = otherImpl.m01;
        d.m11 = otherImpl.m11;
        d.m21 = otherImpl.m21;
        d.m31 = otherImpl.m31;
        d.m02 = otherImpl.m02;
        d.m12 = otherImpl.m12;
        d.m22 = otherImpl.m22;
        d.m32 = otherImpl.m32;
        d.properties = (((Float4x4Impl) other).properties & Joml.UNIQUE_IDENTITY) != 0 ? Joml.BIT_IDENTITY : 0;
        return d;
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Float4x3 preMul_general_fma(Float4x4R other, @Mutated Float4x3 dest) {
        Float4x3Impl d = (Float4x3Impl) dest;
        Float4x4Impl otherImpl = (Float4x4Impl) other;
        float _r0 = otherImpl.m03;
        float _r1 = this.m30;
        float _r2 = otherImpl.m02;
        float _r3 = this.m20;
        float _r4 = otherImpl.m00;
        float _r5 = this.m00;
        float _r6 = otherImpl.m01;
        float _r7 = this.m10;
        float _r8 = this.m31;
        float _r9 = this.m21;
        float _r10 = this.m01;
        float _r11 = this.m11;
        float _r12 = this.m32;
        float _r13 = this.m22;
        float _r14 = this.m02;
        float _r15 = this.m12;
        float _r16 = otherImpl.m13;
        float _r17 = otherImpl.m12;
        float _r18 = otherImpl.m10;
        float _r19 = otherImpl.m11;
        float _r20 = otherImpl.m23;
        float _r21 = otherImpl.m22;
        float _r22 = otherImpl.m20;
        float _r23 = otherImpl.m21;
        float _r24 = otherImpl.m33;
        float _r25 = otherImpl.m32;
        float _r26 = otherImpl.m30;
        float _r27 = preMul_general_s2961167e_1_fma(other, d, _r0, _r1, _r2, _r3, _r4, _r5, _r6, _r7, _r8, _r9, _r10, _r11, _r12, _r13, _r14, _r15, _r16, _r17, _r18, _r19, _r20, _r21, _r22, _r23, _r24, _r25, _r26);
        return preMul_general_s2961167e_2_fma(d, _r8, _r9, _r10, _r11, _r12, _r13, _r14, _r15, _r24, _r25, _r26, _r27);
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Float4x3 preMul_general_mulAdd(Float4x4R other, @Mutated Float4x3 dest) {
        Float4x3Impl d = (Float4x3Impl) dest;
        Float4x4Impl otherImpl = (Float4x4Impl) other;
        float _r0 = otherImpl.m03;
        float _r1 = this.m30;
        float _r2 = otherImpl.m02;
        float _r3 = this.m20;
        float _r4 = otherImpl.m00;
        float _r5 = this.m00;
        float _r6 = otherImpl.m01;
        float _r7 = this.m10;
        float _r8 = this.m31;
        float _r9 = this.m21;
        float _r10 = this.m01;
        float _r11 = this.m11;
        float _r12 = this.m32;
        float _r13 = this.m22;
        float _r14 = this.m02;
        float _r15 = this.m12;
        float _r16 = otherImpl.m13;
        float _r17 = otherImpl.m12;
        float _r18 = otherImpl.m10;
        float _r19 = otherImpl.m11;
        float _r20 = otherImpl.m23;
        float _r21 = otherImpl.m22;
        float _r22 = otherImpl.m20;
        float _r23 = otherImpl.m21;
        float _r24 = otherImpl.m33;
        float _r25 = otherImpl.m32;
        float _r26 = otherImpl.m30;
        float _r27 = preMul_general_s2961167e_1_mulAdd(other, d, _r0, _r1, _r2, _r3, _r4, _r5, _r6, _r7, _r8, _r9, _r10, _r11, _r12, _r13, _r14, _r15, _r16, _r17, _r18, _r19, _r20, _r21, _r22, _r23, _r24, _r25, _r26);
        d.m31 = ((_r24) * (_r8) + (((_r25) * (_r9) + (((_r26) * (_r10) + (_r27 * _r11))))));
        d.m32 = ((_r24) * (_r12) + (((_r25) * (_r13) + (((_r26) * (_r14) + (_r27 * _r15))))));
        d.properties = 0;
        return d;
    }

    /** Part 1 of {@code preMul_general}, split to fit the inline budget; reached only through it. */
    private float preMul_general_s2961167e_1_fma(Float4x4R other, Float4x3Impl d, float _r0, float _r1, float _r2, float _r3, float _r4, float _r5, float _r6, float _r7, float _r8, float _r9, float _r10, float _r11, float _r12, float _r13, float _r14, float _r15, float _r16, float _r17, float _r18, float _r19, float _r20, float _r21, float _r22, float _r23, float _r24, float _r25, float _r26) {
        float _r27 = ((Float4x4Impl) other).m31;
        d.m00 = java.lang.Math.fma(_r0, _r1, java.lang.Math.fma(_r2, _r3, java.lang.Math.fma(_r4, _r5, _r6 * _r7)));
        d.m01 = java.lang.Math.fma(_r0, _r8, java.lang.Math.fma(_r2, _r9, java.lang.Math.fma(_r4, _r10, _r6 * _r11)));
        d.m02 = java.lang.Math.fma(_r0, _r12, java.lang.Math.fma(_r2, _r13, java.lang.Math.fma(_r4, _r14, _r6 * _r15)));
        d.m10 = java.lang.Math.fma(_r16, _r1, java.lang.Math.fma(_r17, _r3, java.lang.Math.fma(_r18, _r5, _r19 * _r7)));
        d.m11 = java.lang.Math.fma(_r16, _r8, java.lang.Math.fma(_r17, _r9, java.lang.Math.fma(_r18, _r10, _r19 * _r11)));
        d.m12 = java.lang.Math.fma(_r16, _r12, java.lang.Math.fma(_r17, _r13, java.lang.Math.fma(_r18, _r14, _r19 * _r15)));
        d.m20 = java.lang.Math.fma(_r20, _r1, java.lang.Math.fma(_r21, _r3, java.lang.Math.fma(_r22, _r5, _r23 * _r7)));
        d.m21 = java.lang.Math.fma(_r20, _r8, java.lang.Math.fma(_r21, _r9, java.lang.Math.fma(_r22, _r10, _r23 * _r11)));
        d.m22 = java.lang.Math.fma(_r20, _r12, java.lang.Math.fma(_r21, _r13, java.lang.Math.fma(_r22, _r14, _r23 * _r15)));
        d.m30 = java.lang.Math.fma(_r24, _r1, java.lang.Math.fma(_r25, _r3, java.lang.Math.fma(_r26, _r5, _r27 * _r7)));
        return _r27;
    }

    /** Part 1 of {@code preMul_general}, split to fit the inline budget; reached only through it. */
    private float preMul_general_s2961167e_1_mulAdd(Float4x4R other, Float4x3Impl d, float _r0, float _r1, float _r2, float _r3, float _r4, float _r5, float _r6, float _r7, float _r8, float _r9, float _r10, float _r11, float _r12, float _r13, float _r14, float _r15, float _r16, float _r17, float _r18, float _r19, float _r20, float _r21, float _r22, float _r23, float _r24, float _r25, float _r26) {
        float _r27 = ((Float4x4Impl) other).m31;
        d.m00 = ((_r0) * (_r1) + (((_r2) * (_r3) + (((_r4) * (_r5) + (_r6 * _r7))))));
        d.m01 = ((_r0) * (_r8) + (((_r2) * (_r9) + (((_r4) * (_r10) + (_r6 * _r11))))));
        d.m02 = ((_r0) * (_r12) + (((_r2) * (_r13) + (((_r4) * (_r14) + (_r6 * _r15))))));
        d.m10 = ((_r16) * (_r1) + (((_r17) * (_r3) + (((_r18) * (_r5) + (_r19 * _r7))))));
        d.m11 = ((_r16) * (_r8) + (((_r17) * (_r9) + (((_r18) * (_r10) + (_r19 * _r11))))));
        d.m12 = ((_r16) * (_r12) + (((_r17) * (_r13) + (((_r18) * (_r14) + (_r19 * _r15))))));
        d.m20 = ((_r20) * (_r1) + (((_r21) * (_r3) + (((_r22) * (_r5) + (_r23 * _r7))))));
        d.m21 = ((_r20) * (_r8) + (((_r21) * (_r9) + (((_r22) * (_r10) + (_r23 * _r11))))));
        d.m22 = ((_r20) * (_r12) + (((_r21) * (_r13) + (((_r22) * (_r14) + (_r23 * _r15))))));
        d.m30 = ((_r24) * (_r1) + (((_r25) * (_r3) + (((_r26) * (_r5) + (_r27 * _r7))))));
        return _r27;
    }

    /** Part 2 of {@code preMul_general}, split to fit the inline budget; reached only through it. */
    private Float4x3 preMul_general_s2961167e_2_fma(Float4x3Impl d, float _r8, float _r9, float _r10, float _r11, float _r12, float _r13, float _r14, float _r15, float _r24, float _r25, float _r26, float _r27) {
        d.m31 = java.lang.Math.fma(_r24, _r8, java.lang.Math.fma(_r25, _r9, java.lang.Math.fma(_r26, _r10, _r27 * _r11)));
        d.m32 = java.lang.Math.fma(_r24, _r12, java.lang.Math.fma(_r25, _r13, java.lang.Math.fma(_r26, _r14, _r27 * _r15)));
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
    public Float4x3 preMul(Float4x4R other, @Mutated Float4x3 dest) {
        if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) return preMul_identity(other, dest);
        return (org.joml2.internal.FmaSwitch.ON ? preMul_general_fma(other, dest) : preMul_general_mulAdd(other, dest));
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
    @Mutated public Float4x3 preMul(Float4x4R other) {
        if (org.joml2.internal.FmaSwitch.ON) {
            if (Joml.RETURN_NEW) return preMul(other, Joml.float4x3());
            if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) return preMul_identity(other, this);
            return preMul_general_fma(other, this);
        } else {
            if (Joml.RETURN_NEW) return preMul(other, Joml.float4x3());
            if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) return preMul_identity(other, this);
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
    public Double4x3 preMul(Float4x4R other, @Mutated Double4x3 dest) {
        Float4x4Impl otherImpl = (Float4x4Impl) other;
        if (!org.joml2.internal.FmaSwitch.ON) return preMul_mulAdd(other, dest);
        Double4x3Impl d = (Double4x3Impl) dest;
        float _r0 = otherImpl.m03;
        float _r1 = this.m30;
        float _r2 = otherImpl.m02;
        float _r3 = this.m20;
        float _r4 = otherImpl.m00;
        float _r5 = this.m00;
        float _r6 = otherImpl.m01;
        float _r7 = this.m10;
        float _r8 = this.m31;
        float _r9 = this.m21;
        float _r10 = this.m01;
        float _r11 = this.m11;
        float _r12 = this.m32;
        float _r13 = this.m22;
        float _r14 = this.m02;
        float _r15 = this.m12;
        float _r16 = otherImpl.m13;
        float _r17 = otherImpl.m12;
        float _r18 = otherImpl.m10;
        float _r19 = otherImpl.m11;
        float _r20 = otherImpl.m23;
        float _r21 = otherImpl.m22;
        float _r22 = otherImpl.m20;
        float _r23 = otherImpl.m21;
        float _r24 = otherImpl.m33;
        float _r25 = otherImpl.m32;
        float _r26 = otherImpl.m30;
        float _r27 = preMul_sf86f58ae_1_fma(other, d, _r0, _r1, _r2, _r3, _r4, _r5, _r6, _r7, _r8, _r9, _r10, _r11, _r12, _r13, _r14, _r15);
        return preMul_sf86f58ae_2_fma(d, _r1, _r3, _r5, _r7, _r8, _r9, _r10, _r11, _r12, _r13, _r14, _r15, _r16, _r17, _r18, _r19, _r20, _r21, _r22, _r23, _r24, _r25, _r26, _r27);
    }

    /** {@code preMul} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double4x3 preMul_mulAdd(Float4x4R other, @Mutated Double4x3 dest) {
        Double4x3Impl d = (Double4x3Impl) dest;
        Float4x4Impl otherImpl = (Float4x4Impl) other;
        float _r0 = otherImpl.m03;
        float _r1 = this.m30;
        float _r2 = otherImpl.m02;
        float _r3 = this.m20;
        float _r4 = otherImpl.m00;
        float _r5 = this.m00;
        float _r6 = otherImpl.m01;
        float _r7 = this.m10;
        float _r8 = this.m31;
        float _r9 = this.m21;
        float _r10 = this.m01;
        float _r11 = this.m11;
        float _r12 = this.m32;
        float _r13 = this.m22;
        float _r14 = this.m02;
        float _r15 = this.m12;
        float _r16 = otherImpl.m13;
        float _r17 = otherImpl.m12;
        float _r18 = otherImpl.m10;
        float _r19 = otherImpl.m11;
        float _r20 = otherImpl.m23;
        float _r21 = otherImpl.m22;
        float _r22 = otherImpl.m20;
        float _r23 = otherImpl.m21;
        float _r24 = otherImpl.m33;
        float _r25 = otherImpl.m32;
        float _r26 = otherImpl.m30;
        float _r27 = preMul_sf86f58ae_1_mulAdd(other, d, _r0, _r1, _r2, _r3, _r4, _r5, _r6, _r7, _r8, _r9, _r10, _r11, _r12, _r13, _r14, _r15);
        return preMul_sf86f58ae_2_mulAdd(d, _r1, _r3, _r5, _r7, _r8, _r9, _r10, _r11, _r12, _r13, _r14, _r15, _r16, _r17, _r18, _r19, _r20, _r21, _r22, _r23, _r24, _r25, _r26, _r27);
    }

    /** Part 1 of {@code preMul}, split to fit the inline budget; reached only through it. */
    private float preMul_sf86f58ae_1_fma(Float4x4R other, Double4x3Impl d, float _r0, float _r1, float _r2, float _r3, float _r4, float _r5, float _r6, float _r7, float _r8, float _r9, float _r10, float _r11, float _r12, float _r13, float _r14, float _r15) {
        float _r27 = ((Float4x4Impl) other).m31;
        d.m00 = java.lang.Math.fma(_r0, _r1, java.lang.Math.fma(_r2, _r3, java.lang.Math.fma(_r4, _r5, _r6 * _r7)));
        d.m01 = java.lang.Math.fma(_r0, _r8, java.lang.Math.fma(_r2, _r9, java.lang.Math.fma(_r4, _r10, _r6 * _r11)));
        d.m02 = java.lang.Math.fma(_r0, _r12, java.lang.Math.fma(_r2, _r13, java.lang.Math.fma(_r4, _r14, _r6 * _r15)));
        return _r27;
    }

    /** Part 1 of {@code preMul}, split to fit the inline budget; reached only through it. */
    private float preMul_sf86f58ae_1_mulAdd(Float4x4R other, Double4x3Impl d, float _r0, float _r1, float _r2, float _r3, float _r4, float _r5, float _r6, float _r7, float _r8, float _r9, float _r10, float _r11, float _r12, float _r13, float _r14, float _r15) {
        float _r27 = ((Float4x4Impl) other).m31;
        d.m00 = ((_r0) * (_r1) + (((_r2) * (_r3) + (((_r4) * (_r5) + (_r6 * _r7))))));
        d.m01 = ((_r0) * (_r8) + (((_r2) * (_r9) + (((_r4) * (_r10) + (_r6 * _r11))))));
        d.m02 = ((_r0) * (_r12) + (((_r2) * (_r13) + (((_r4) * (_r14) + (_r6 * _r15))))));
        return _r27;
    }

    /** Part 2 of {@code preMul}, split to fit the inline budget; reached only through it. */
    private Double4x3 preMul_sf86f58ae_2_fma(Double4x3Impl d, float _r1, float _r3, float _r5, float _r7, float _r8, float _r9, float _r10, float _r11, float _r12, float _r13, float _r14, float _r15, float _r16, float _r17, float _r18, float _r19, float _r20, float _r21, float _r22, float _r23, float _r24, float _r25, float _r26, float _r27) {
        d.m10 = java.lang.Math.fma(_r16, _r1, java.lang.Math.fma(_r17, _r3, java.lang.Math.fma(_r18, _r5, _r19 * _r7)));
        d.m11 = java.lang.Math.fma(_r16, _r8, java.lang.Math.fma(_r17, _r9, java.lang.Math.fma(_r18, _r10, _r19 * _r11)));
        d.m12 = java.lang.Math.fma(_r16, _r12, java.lang.Math.fma(_r17, _r13, java.lang.Math.fma(_r18, _r14, _r19 * _r15)));
        d.m20 = java.lang.Math.fma(_r20, _r1, java.lang.Math.fma(_r21, _r3, java.lang.Math.fma(_r22, _r5, _r23 * _r7)));
        d.m21 = java.lang.Math.fma(_r20, _r8, java.lang.Math.fma(_r21, _r9, java.lang.Math.fma(_r22, _r10, _r23 * _r11)));
        d.m22 = java.lang.Math.fma(_r20, _r12, java.lang.Math.fma(_r21, _r13, java.lang.Math.fma(_r22, _r14, _r23 * _r15)));
        d.m30 = java.lang.Math.fma(_r24, _r1, java.lang.Math.fma(_r25, _r3, java.lang.Math.fma(_r26, _r5, _r27 * _r7)));
        d.m31 = java.lang.Math.fma(_r24, _r8, java.lang.Math.fma(_r25, _r9, java.lang.Math.fma(_r26, _r10, _r27 * _r11)));
        d.m32 = java.lang.Math.fma(_r24, _r12, java.lang.Math.fma(_r25, _r13, java.lang.Math.fma(_r26, _r14, _r27 * _r15)));
        d.properties = 0;
        return d;
    }

    /** Part 2 of {@code preMul}, split to fit the inline budget; reached only through it. */
    private Double4x3 preMul_sf86f58ae_2_mulAdd(Double4x3Impl d, float _r1, float _r3, float _r5, float _r7, float _r8, float _r9, float _r10, float _r11, float _r12, float _r13, float _r14, float _r15, float _r16, float _r17, float _r18, float _r19, float _r20, float _r21, float _r22, float _r23, float _r24, float _r25, float _r26, float _r27) {
        d.m10 = ((_r16) * (_r1) + (((_r17) * (_r3) + (((_r18) * (_r5) + (_r19 * _r7))))));
        d.m11 = ((_r16) * (_r8) + (((_r17) * (_r9) + (((_r18) * (_r10) + (_r19 * _r11))))));
        d.m12 = ((_r16) * (_r12) + (((_r17) * (_r13) + (((_r18) * (_r14) + (_r19 * _r15))))));
        d.m20 = ((_r20) * (_r1) + (((_r21) * (_r3) + (((_r22) * (_r5) + (_r23 * _r7))))));
        d.m21 = ((_r20) * (_r8) + (((_r21) * (_r9) + (((_r22) * (_r10) + (_r23 * _r11))))));
        d.m22 = ((_r20) * (_r12) + (((_r21) * (_r13) + (((_r22) * (_r14) + (_r23 * _r15))))));
        d.m30 = ((_r24) * (_r1) + (((_r25) * (_r3) + (((_r26) * (_r5) + (_r27 * _r7))))));
        d.m31 = ((_r24) * (_r8) + (((_r25) * (_r9) + (((_r26) * (_r10) + (_r27 * _r11))))));
        d.m32 = ((_r24) * (_r12) + (((_r25) * (_r13) + (((_r26) * (_r14) + (_r27 * _r15))))));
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
    public Float4x3 addScaled(Float4x3R other, float weight, @Mutated Float4x3 dest) {
        Float4x3Impl otherImpl = (Float4x3Impl) other;
        if (!org.joml2.internal.FmaSwitch.ON) return addScaled_mulAdd(other, weight, dest);
        Float4x3Impl d = (Float4x3Impl) dest;
        d.m00 = java.lang.Math.fma(weight, otherImpl.m00, this.m00);
        d.m10 = java.lang.Math.fma(weight, otherImpl.m10, this.m10);
        d.m20 = java.lang.Math.fma(weight, otherImpl.m20, this.m20);
        d.m30 = java.lang.Math.fma(weight, otherImpl.m30, this.m30);
        d.m01 = java.lang.Math.fma(weight, otherImpl.m01, this.m01);
        d.m11 = java.lang.Math.fma(weight, otherImpl.m11, this.m11);
        d.m21 = java.lang.Math.fma(weight, otherImpl.m21, this.m21);
        d.m31 = java.lang.Math.fma(weight, otherImpl.m31, this.m31);
        d.m02 = java.lang.Math.fma(weight, otherImpl.m02, this.m02);
        d.m12 = java.lang.Math.fma(weight, otherImpl.m12, this.m12);
        d.m22 = java.lang.Math.fma(weight, otherImpl.m22, this.m22);
        d.m32 = java.lang.Math.fma(weight, otherImpl.m32, this.m32);
        d.properties = 0;
        return d;
    }

    /** {@code addScaled} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float4x3 addScaled_mulAdd(Float4x3R other, float weight, @Mutated Float4x3 dest) {
        Float4x3Impl d = (Float4x3Impl) dest;
        Float4x3Impl otherImpl = (Float4x3Impl) other;
        d.m00 = ((weight) * (otherImpl.m00) + (this.m00));
        d.m10 = ((weight) * (otherImpl.m10) + (this.m10));
        d.m20 = ((weight) * (otherImpl.m20) + (this.m20));
        d.m30 = ((weight) * (otherImpl.m30) + (this.m30));
        d.m01 = ((weight) * (otherImpl.m01) + (this.m01));
        d.m11 = ((weight) * (otherImpl.m11) + (this.m11));
        d.m21 = ((weight) * (otherImpl.m21) + (this.m21));
        d.m31 = ((weight) * (otherImpl.m31) + (this.m31));
        d.m02 = ((weight) * (otherImpl.m02) + (this.m02));
        d.m12 = ((weight) * (otherImpl.m12) + (this.m12));
        d.m22 = ((weight) * (otherImpl.m22) + (this.m22));
        d.m32 = ((weight) * (otherImpl.m32) + (this.m32));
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
    public Double4x3 addScaled(Float4x3R other, float weight, @Mutated Double4x3 dest) {
        Float4x3Impl otherImpl = (Float4x3Impl) other;
        return addScaled(otherImpl.m00, otherImpl.m01, otherImpl.m02, otherImpl.m10, otherImpl.m11, otherImpl.m12, otherImpl.m20, otherImpl.m21, otherImpl.m22, otherImpl.m30, otherImpl.m31, otherImpl.m32, weight, dest);
    }

    /**
     * Add ({@code m00}, {@code m01}, {@code m02}, {@code m10}, {@code m11}, {@code m12},
     * {@code m20}, {@code m21}, {@code m22}, {@code m30}, {@code m31}, {@code m32}) scaled by
     * {@code weight} to this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m02 the element in row 0, column 2 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @param m20 the element in row 2, column 0 of the matrix
     * @param m21 the element in row 2, column 1 of the matrix
     * @param m22 the element in row 2, column 2 of the matrix
     * @param m30 the element in row 3, column 0 of the matrix
     * @param m31 the element in row 3, column 1 of the matrix
     * @param m32 the element in row 3, column 2 of the matrix
     * @param weight the factor to scale ({@code m00}, {@code m01}, {@code m02}, {@code m10},
     *        {@code m11}, {@code m12}, {@code m20}, {@code m21}, {@code m22}, {@code m30},
     *        {@code m31}, {@code m32}) by before adding
     * @param dest will hold the result
     * @return dest
     */
    public Float4x3 addScaled(float m00, float m01, float m02, float m10, float m11, float m12, float m20, float m21, float m22, float m30, float m31, float m32, float weight, @Mutated Float4x3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return addScaled_mulAdd(m00, m01, m02, m10, m11, m12, m20, m21, m22, m30, m31, m32, weight, dest);
        Float4x3Impl d = (Float4x3Impl) dest;
        d.m00 = java.lang.Math.fma(weight, m00, this.m00);
        d.m10 = java.lang.Math.fma(weight, m10, this.m10);
        d.m20 = java.lang.Math.fma(weight, m20, this.m20);
        d.m30 = java.lang.Math.fma(weight, m30, this.m30);
        d.m01 = java.lang.Math.fma(weight, m01, this.m01);
        d.m11 = java.lang.Math.fma(weight, m11, this.m11);
        d.m21 = java.lang.Math.fma(weight, m21, this.m21);
        d.m31 = java.lang.Math.fma(weight, m31, this.m31);
        d.m02 = java.lang.Math.fma(weight, m02, this.m02);
        d.m12 = java.lang.Math.fma(weight, m12, this.m12);
        d.m22 = java.lang.Math.fma(weight, m22, this.m22);
        d.m32 = java.lang.Math.fma(weight, m32, this.m32);
        d.properties = 0;
        return d;
    }

    /** {@code addScaled} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float4x3 addScaled_mulAdd(float m00, float m01, float m02, float m10, float m11, float m12, float m20, float m21, float m22, float m30, float m31, float m32, float weight, @Mutated Float4x3 dest) {
        Float4x3Impl d = (Float4x3Impl) dest;
        d.m00 = ((weight) * (m00) + (this.m00));
        d.m10 = ((weight) * (m10) + (this.m10));
        d.m20 = ((weight) * (m20) + (this.m20));
        d.m30 = ((weight) * (m30) + (this.m30));
        d.m01 = ((weight) * (m01) + (this.m01));
        d.m11 = ((weight) * (m11) + (this.m11));
        d.m21 = ((weight) * (m21) + (this.m21));
        d.m31 = ((weight) * (m31) + (this.m31));
        d.m02 = ((weight) * (m02) + (this.m02));
        d.m12 = ((weight) * (m12) + (this.m12));
        d.m22 = ((weight) * (m22) + (this.m22));
        d.m32 = ((weight) * (m32) + (this.m32));
        d.properties = 0;
        return d;
    }

    /**
     * Add ({@code m00}, {@code m01}, {@code m02}, {@code m10}, {@code m11}, {@code m12},
     * {@code m20}, {@code m21}, {@code m22}, {@code m30}, {@code m31}, {@code m32}) scaled by
     * {@code weight} to this matrix and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m02 the element in row 0, column 2 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @param m20 the element in row 2, column 0 of the matrix
     * @param m21 the element in row 2, column 1 of the matrix
     * @param m22 the element in row 2, column 2 of the matrix
     * @param m30 the element in row 3, column 0 of the matrix
     * @param m31 the element in row 3, column 1 of the matrix
     * @param m32 the element in row 3, column 2 of the matrix
     * @param weight the factor to scale ({@code m00}, {@code m01}, {@code m02}, {@code m10},
     *        {@code m11}, {@code m12}, {@code m20}, {@code m21}, {@code m22}, {@code m30},
     *        {@code m31}, {@code m32}) by before adding
     * @param dest will hold the result
     * @return dest
     */
    public Double4x3 addScaled(float m00, float m01, float m02, float m10, float m11, float m12, float m20, float m21, float m22, float m30, float m31, float m32, float weight, @Mutated Double4x3 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return addScaled_mulAdd(m00, m01, m02, m10, m11, m12, m20, m21, m22, m30, m31, m32, weight, dest);
        Double4x3Impl d = (Double4x3Impl) dest;
        d.m00 = java.lang.Math.fma(weight, m00, this.m00);
        d.m10 = java.lang.Math.fma(weight, m10, this.m10);
        d.m20 = java.lang.Math.fma(weight, m20, this.m20);
        d.m30 = java.lang.Math.fma(weight, m30, this.m30);
        d.m01 = java.lang.Math.fma(weight, m01, this.m01);
        d.m11 = java.lang.Math.fma(weight, m11, this.m11);
        d.m21 = java.lang.Math.fma(weight, m21, this.m21);
        d.m31 = java.lang.Math.fma(weight, m31, this.m31);
        d.m02 = java.lang.Math.fma(weight, m02, this.m02);
        d.m12 = java.lang.Math.fma(weight, m12, this.m12);
        d.m22 = java.lang.Math.fma(weight, m22, this.m22);
        d.m32 = java.lang.Math.fma(weight, m32, this.m32);
        d.properties = 0;
        return d;
    }

    /** {@code addScaled} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double4x3 addScaled_mulAdd(float m00, float m01, float m02, float m10, float m11, float m12, float m20, float m21, float m22, float m30, float m31, float m32, float weight, @Mutated Double4x3 dest) {
        Double4x3Impl d = (Double4x3Impl) dest;
        d.m00 = ((weight) * (m00) + (this.m00));
        d.m10 = ((weight) * (m10) + (this.m10));
        d.m20 = ((weight) * (m20) + (this.m20));
        d.m30 = ((weight) * (m30) + (this.m30));
        d.m01 = ((weight) * (m01) + (this.m01));
        d.m11 = ((weight) * (m11) + (this.m11));
        d.m21 = ((weight) * (m21) + (this.m21));
        d.m31 = ((weight) * (m31) + (this.m31));
        d.m02 = ((weight) * (m02) + (this.m02));
        d.m12 = ((weight) * (m12) + (this.m12));
        d.m22 = ((weight) * (m22) + (this.m22));
        d.m32 = ((weight) * (m32) + (this.m32));
        d.properties = 0;
        return d;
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
    public Float4 mul(Float3R v, @Mutated Float4 dest) {
        Float3Impl vImpl = (Float3Impl) v;
        float vX = vImpl.x;
        float vY = vImpl.y;
        float vZ = vImpl.z;
        if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) {
            Float4Impl d = (Float4Impl) dest;
            d.x = vX;
            d.y = vY;
            d.z = vZ;
            d.w = 0.0f;
            return d;
        }
        return (org.joml2.internal.FmaSwitch.ON ? mul_general_fma(vX, vY, vZ, dest) : mul_general_mulAdd(vX, vY, vZ, dest));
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
    public Double4 mul(Float3R v, @Mutated Double4 dest) {
        Float3Impl vImpl = (Float3Impl) v;
        float vX = vImpl.x;
        float vY = vImpl.y;
        float vZ = vImpl.z;
        if (org.joml2.internal.FmaSwitch.ON) {
            Double4Impl d = (Double4Impl) dest;
            d.x = java.lang.Math.fma(this.m02, vZ, java.lang.Math.fma(this.m00, vX, this.m01 * vY));
            d.y = java.lang.Math.fma(this.m12, vZ, java.lang.Math.fma(this.m10, vX, this.m11 * vY));
            d.z = java.lang.Math.fma(this.m22, vZ, java.lang.Math.fma(this.m20, vX, this.m21 * vY));
            d.w = java.lang.Math.fma(this.m32, vZ, java.lang.Math.fma(this.m30, vX, this.m31 * vY));
            return d;
        } else {
            Double4Impl d = (Double4Impl) dest;
            d.x = ((this.m02) * (vZ) + (((this.m00) * (vX) + (this.m01 * vY))));
            d.y = ((this.m12) * (vZ) + (((this.m10) * (vX) + (this.m11 * vY))));
            d.z = ((this.m22) * (vZ) + (((this.m20) * (vX) + (this.m21 * vY))));
            d.w = ((this.m32) * (vZ) + (((this.m30) * (vX) + (this.m31 * vY))));
            return d;
        }
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Float4 mul_general_fma(float vX, float vY, float vZ, @Mutated Float4 dest) {
        Float4Impl d = (Float4Impl) dest;
        d.x = java.lang.Math.fma(this.m02, vZ, java.lang.Math.fma(this.m00, vX, this.m01 * vY));
        d.y = java.lang.Math.fma(this.m12, vZ, java.lang.Math.fma(this.m10, vX, this.m11 * vY));
        d.z = java.lang.Math.fma(this.m22, vZ, java.lang.Math.fma(this.m20, vX, this.m21 * vY));
        d.w = java.lang.Math.fma(this.m32, vZ, java.lang.Math.fma(this.m30, vX, this.m31 * vY));
        return d;
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Float4 mul_general_mulAdd(float vX, float vY, float vZ, @Mutated Float4 dest) {
        Float4Impl d = (Float4Impl) dest;
        d.x = ((this.m02) * (vZ) + (((this.m00) * (vX) + (this.m01 * vY))));
        d.y = ((this.m12) * (vZ) + (((this.m10) * (vX) + (this.m11 * vY))));
        d.z = ((this.m22) * (vZ) + (((this.m20) * (vX) + (this.m21 * vY))));
        d.w = ((this.m32) * (vZ) + (((this.m30) * (vX) + (this.m31 * vY))));
        return d;
    }

    /**
     * Multiply this matrix by the given vector, i.e. compute the matrix-vector product
     * {@code this * v}, and store the result in {@code dest}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ)}
     * @param dest will hold the result
     * @return dest
     */
    public Float4 mul(float vX, float vY, float vZ, @Mutated Float4 dest) {
        if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) {
            Float4Impl d = (Float4Impl) dest;
            d.x = vX;
            d.y = vY;
            d.z = vZ;
            d.w = 0.0f;
            return d;
        }
        return (org.joml2.internal.FmaSwitch.ON ? mul_general_fma(vX, vY, vZ, dest) : mul_general_mulAdd(vX, vY, vZ, dest));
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
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ)}
     * @param dest will hold the result
     * @return dest
     */
    public Double4 mul(float vX, float vY, float vZ, @Mutated Double4 dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            Double4Impl d = (Double4Impl) dest;
            d.x = java.lang.Math.fma(this.m02, vZ, java.lang.Math.fma(this.m00, vX, this.m01 * vY));
            d.y = java.lang.Math.fma(this.m12, vZ, java.lang.Math.fma(this.m10, vX, this.m11 * vY));
            d.z = java.lang.Math.fma(this.m22, vZ, java.lang.Math.fma(this.m20, vX, this.m21 * vY));
            d.w = java.lang.Math.fma(this.m32, vZ, java.lang.Math.fma(this.m30, vX, this.m31 * vY));
            return d;
        } else {
            Double4Impl d = (Double4Impl) dest;
            d.x = ((this.m02) * (vZ) + (((this.m00) * (vX) + (this.m01 * vY))));
            d.y = ((this.m12) * (vZ) + (((this.m10) * (vX) + (this.m11 * vY))));
            d.z = ((this.m22) * (vZ) + (((this.m20) * (vX) + (this.m21 * vY))));
            d.w = ((this.m32) * (vZ) + (((this.m30) * (vX) + (this.m31 * vY))));
            return d;
        }
    }

    public float m00() { return this.m00; }
    public float m01() { return this.m01; }
    public float m02() { return this.m02; }
    public float m10() { return this.m10; }
    public float m11() { return this.m11; }
    public float m12() { return this.m12; }
    public float m20() { return this.m20; }
    public float m21() { return this.m21; }
    public float m22() { return this.m22; }
    public float m30() { return this.m30; }
    public float m31() { return this.m31; }
    public float m32() { return this.m32; }

    @Override public String toString() {
        return "Float4x3(\n    " + this.m00 + ", " + this.m01 + ", " + this.m02 + "\n    " + this.m10 + ", " + this.m11 + ", " + this.m12 + "\n    " + this.m20 + ", " + this.m21 + ", " + this.m22 + "\n    " + this.m30 + ", " + this.m31 + ", " + this.m32 + "\n)";
    }

    @Override public boolean equals(@org.jspecify.annotations.Nullable Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Float4x3Impl)) return false;
        Float4x3Impl o = (Float4x3Impl) obj;
        return Float.floatToIntBits(m00) == Float.floatToIntBits(o.m00)
            && Float.floatToIntBits(m01) == Float.floatToIntBits(o.m01)
            && Float.floatToIntBits(m02) == Float.floatToIntBits(o.m02)
            && Float.floatToIntBits(m10) == Float.floatToIntBits(o.m10)
            && Float.floatToIntBits(m11) == Float.floatToIntBits(o.m11)
            && Float.floatToIntBits(m12) == Float.floatToIntBits(o.m12)
            && Float.floatToIntBits(m20) == Float.floatToIntBits(o.m20)
            && Float.floatToIntBits(m21) == Float.floatToIntBits(o.m21)
            && Float.floatToIntBits(m22) == Float.floatToIntBits(o.m22)
            && Float.floatToIntBits(m30) == Float.floatToIntBits(o.m30)
            && Float.floatToIntBits(m31) == Float.floatToIntBits(o.m31)
            && Float.floatToIntBits(m32) == Float.floatToIntBits(o.m32);
    }

    @Override public int hashCode() {
        int h = 1;
        h = 31 * h + Float.floatToIntBits(m00);
        h = 31 * h + Float.floatToIntBits(m01);
        h = 31 * h + Float.floatToIntBits(m02);
        h = 31 * h + Float.floatToIntBits(m10);
        h = 31 * h + Float.floatToIntBits(m11);
        h = 31 * h + Float.floatToIntBits(m12);
        h = 31 * h + Float.floatToIntBits(m20);
        h = 31 * h + Float.floatToIntBits(m21);
        h = 31 * h + Float.floatToIntBits(m22);
        h = 31 * h + Float.floatToIntBits(m30);
        h = 31 * h + Float.floatToIntBits(m31);
        h = 31 * h + Float.floatToIntBits(m32);
        return h;
    }

    @Override public boolean isFinite() {
        return Float.isFinite(m00)
            && Float.isFinite(m01)
            && Float.isFinite(m02)
            && Float.isFinite(m10)
            && Float.isFinite(m11)
            && Float.isFinite(m12)
            && Float.isFinite(m20)
            && Float.isFinite(m21)
            && Float.isFinite(m22)
            && Float.isFinite(m30)
            && Float.isFinite(m31)
            && Float.isFinite(m32);
    }

    @Override public boolean isNaN() {
        return Float.isNaN(m00)
            || Float.isNaN(m01)
            || Float.isNaN(m02)
            || Float.isNaN(m10)
            || Float.isNaN(m11)
            || Float.isNaN(m12)
            || Float.isNaN(m20)
            || Float.isNaN(m21)
            || Float.isNaN(m22)
            || Float.isNaN(m30)
            || Float.isNaN(m31)
            || Float.isNaN(m32);
    }

    @Override public boolean equalsEpsilon(Float4x3R other, float epsilon) {
        Float4x3Impl otherImpl = (Float4x3Impl) other;
        return java.lang.Math.abs(m00 - otherImpl.m00) <= epsilon
            && java.lang.Math.abs(m01 - otherImpl.m01) <= epsilon
            && java.lang.Math.abs(m02 - otherImpl.m02) <= epsilon
            && java.lang.Math.abs(m10 - otherImpl.m10) <= epsilon
            && java.lang.Math.abs(m11 - otherImpl.m11) <= epsilon
            && java.lang.Math.abs(m12 - otherImpl.m12) <= epsilon
            && java.lang.Math.abs(m20 - otherImpl.m20) <= epsilon
            && java.lang.Math.abs(m21 - otherImpl.m21) <= epsilon
            && java.lang.Math.abs(m22 - otherImpl.m22) <= epsilon
            && java.lang.Math.abs(m30 - otherImpl.m30) <= epsilon
            && java.lang.Math.abs(m31 - otherImpl.m31) <= epsilon
            && java.lang.Math.abs(m32 - otherImpl.m32) <= epsilon;
    }

    public float[] storeCM(@Mutated float[] dest, int offset) {
        dest[offset] = this.m00;
        dest[offset + 1] = this.m10;
        dest[offset + 2] = this.m20;
        dest[offset + 3] = this.m30;
        dest[offset + 4] = this.m01;
        dest[offset + 5] = this.m11;
        dest[offset + 6] = this.m21;
        dest[offset + 7] = this.m31;
        dest[offset + 8] = this.m02;
        dest[offset + 9] = this.m12;
        dest[offset + 10] = this.m22;
        dest[offset + 11] = this.m32;
        return dest;
    }

    @Mutated public Float4x3 loadCM(float[] src, int offset) {
        this.m00 = src[offset];
        this.m10 = src[offset + 1];
        this.m20 = src[offset + 2];
        this.m30 = src[offset + 3];
        this.m01 = src[offset + 4];
        this.m11 = src[offset + 5];
        this.m21 = src[offset + 6];
        this.m31 = src[offset + 7];
        this.m02 = src[offset + 8];
        this.m12 = src[offset + 9];
        this.m22 = src[offset + 10];
        this.m32 = src[offset + 11];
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
        if (buf.remaining() < 12) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMAbsolute(this, pos, buf);
        buf.position(pos + 12);
        return buf;
    }

    @Mutated public Float4x3 loadCM(FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, buf.position(), buf);
    }

    @Mutated public Float4x3 loadCMAbsolute(int index, FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf);
    }

    @Mutated public Float4x3 loadCMRelative(FloatBuffer buf) {
        if (buf.remaining() < 12) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMAbsolute(this, pos, buf);
        buf.position(pos + 12);
        return this;
    }

    public ByteBuffer storeCM(@Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeCMAbsolute(this, buf.position(), buf);
    }

    public ByteBuffer storeCMAbsolute(int index, @Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeCMAbsolute(this, index, buf);
    }

    public ByteBuffer storeCMRelative(@Mutated ByteBuffer buf) {
        if (buf.remaining() < 48) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMAbsolute(this, pos, buf);
        buf.position(pos + 48);
        return buf;
    }

    @Mutated public Float4x3 loadCM(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, buf.position(), buf);
    }

    @Mutated public Float4x3 loadCMAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf);
    }

    @Mutated public Float4x3 loadCMRelative(ByteBuffer buf) {
        if (buf.remaining() < 48) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMAbsolute(this, pos, buf);
        buf.position(pos + 48);
        return this;
    }

    public Float4x3 storeCMUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeCMUnsafe(this, address);
    }

    @Mutated public Float4x3 loadCMUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadCMUnsafe(this, address);
    }

    public MemorySegment storeCM(@Mutated MemorySegment dest) { return StoreLoad.SEG_OPS.storeCM(this, 0L, dest); }

    public MemorySegment storeCM(long offset, @Mutated MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeCM(this, offset, dest);
    }

    @Mutated public Float4x3 loadCM(MemorySegment src) { return StoreLoad.SEG_OPS.loadCM(this, 0L, src); }

    @Mutated public Float4x3 loadCM(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.loadCM(this, offset, src);
    }

    public double[] storeCM(@Mutated double[] dest, int offset) {
        dest[offset] = this.m00;
        dest[offset + 1] = this.m10;
        dest[offset + 2] = this.m20;
        dest[offset + 3] = this.m30;
        dest[offset + 4] = this.m01;
        dest[offset + 5] = this.m11;
        dest[offset + 6] = this.m21;
        dest[offset + 7] = this.m31;
        dest[offset + 8] = this.m02;
        dest[offset + 9] = this.m12;
        dest[offset + 10] = this.m22;
        dest[offset + 11] = this.m32;
        return dest;
    }

    @Mutated public Float4x3 loadCM(double[] src, int offset) {
        this.m00 = (float) src[offset];
        this.m10 = (float) src[offset + 1];
        this.m20 = (float) src[offset + 2];
        this.m30 = (float) src[offset + 3];
        this.m01 = (float) src[offset + 4];
        this.m11 = (float) src[offset + 5];
        this.m21 = (float) src[offset + 6];
        this.m31 = (float) src[offset + 7];
        this.m02 = (float) src[offset + 8];
        this.m12 = (float) src[offset + 9];
        this.m22 = (float) src[offset + 10];
        this.m32 = (float) src[offset + 11];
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
        if (buf.remaining() < 12) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMAbsolute(this, pos, buf);
        buf.position(pos + 12);
        return buf;
    }

    @Mutated public Float4x3 loadCM(DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, buf.position(), buf);
    }

    @Mutated public Float4x3 loadCMAbsolute(int index, DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf);
    }

    @Mutated public Float4x3 loadCMRelative(DoubleBuffer buf) {
        if (buf.remaining() < 12) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMAbsolute(this, pos, buf);
        buf.position(pos + 12);
        return this;
    }

    public ByteBuffer storeCMDouble(@Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeCMDoubleAbsolute(this, buf.position(), buf);
    }

    public ByteBuffer storeCMDoubleAbsolute(int index, @Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeCMDoubleAbsolute(this, index, buf);
    }

    public ByteBuffer storeCMDoubleRelative(@Mutated ByteBuffer buf) {
        if (buf.remaining() < 96) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMDoubleAbsolute(this, pos, buf);
        buf.position(pos + 96);
        return buf;
    }

    @Mutated public Float4x3 loadCMDouble(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadCMDoubleAbsolute(this, buf.position(), buf);
    }

    @Mutated public Float4x3 loadCMDoubleAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadCMDoubleAbsolute(this, index, buf);
    }

    @Mutated public Float4x3 loadCMDoubleRelative(ByteBuffer buf) {
        if (buf.remaining() < 96) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMDoubleAbsolute(this, pos, buf);
        buf.position(pos + 96);
        return this;
    }

    public Float4x3 storeCMDoubleUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeCMDoubleUnsafe(this, address);
    }

    @Mutated public Float4x3 loadCMDoubleUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadCMDoubleUnsafe(this, address);
    }

    public MemorySegment storeCMDouble(@Mutated MemorySegment dest) { return StoreLoad.SEG_OPS.storeCMDouble(this, 0L, dest); }

    public MemorySegment storeCMDouble(long offset, @Mutated MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeCMDouble(this, offset, dest);
    }

    @Mutated public Float4x3 loadCMDouble(MemorySegment src) { return StoreLoad.SEG_OPS.loadCMDouble(this, 0L, src); }

    @Mutated public Float4x3 loadCMDouble(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.loadCMDouble(this, offset, src);
    }

    public float[] storeRM(@Mutated float[] dest, int offset) {
        dest[offset] = this.m00;
        dest[offset + 1] = this.m01;
        dest[offset + 2] = this.m02;
        dest[offset + 3] = this.m10;
        dest[offset + 4] = this.m11;
        dest[offset + 5] = this.m12;
        dest[offset + 6] = this.m20;
        dest[offset + 7] = this.m21;
        dest[offset + 8] = this.m22;
        dest[offset + 9] = this.m30;
        dest[offset + 10] = this.m31;
        dest[offset + 11] = this.m32;
        return dest;
    }

    @Mutated public Float4x3 loadRM(float[] src, int offset) {
        this.m00 = src[offset];
        this.m01 = src[offset + 1];
        this.m02 = src[offset + 2];
        this.m10 = src[offset + 3];
        this.m11 = src[offset + 4];
        this.m12 = src[offset + 5];
        this.m20 = src[offset + 6];
        this.m21 = src[offset + 7];
        this.m22 = src[offset + 8];
        this.m30 = src[offset + 9];
        this.m31 = src[offset + 10];
        this.m32 = src[offset + 11];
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
        if (buf.remaining() < 12) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRMAbsolute(this, pos, buf);
        buf.position(pos + 12);
        return buf;
    }

    @Mutated public Float4x3 loadRM(FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, buf.position(), buf);
    }

    @Mutated public Float4x3 loadRMAbsolute(int index, FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, index, buf);
    }

    @Mutated public Float4x3 loadRMRelative(FloatBuffer buf) {
        if (buf.remaining() < 12) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMAbsolute(this, pos, buf);
        buf.position(pos + 12);
        return this;
    }

    public ByteBuffer storeRM(@Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeRMAbsolute(this, buf.position(), buf);
    }

    public ByteBuffer storeRMAbsolute(int index, @Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeRMAbsolute(this, index, buf);
    }

    public ByteBuffer storeRMRelative(@Mutated ByteBuffer buf) {
        if (buf.remaining() < 48) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRMAbsolute(this, pos, buf);
        buf.position(pos + 48);
        return buf;
    }

    @Mutated public Float4x3 loadRM(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, buf.position(), buf);
    }

    @Mutated public Float4x3 loadRMAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, index, buf);
    }

    @Mutated public Float4x3 loadRMRelative(ByteBuffer buf) {
        if (buf.remaining() < 48) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMAbsolute(this, pos, buf);
        buf.position(pos + 48);
        return this;
    }

    public Float4x3 storeRMUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeRMUnsafe(this, address);
    }

    @Mutated public Float4x3 loadRMUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadRMUnsafe(this, address);
    }

    public MemorySegment storeRM(@Mutated MemorySegment dest) { return StoreLoad.SEG_OPS.storeRM(this, 0L, dest); }

    public MemorySegment storeRM(long offset, @Mutated MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeRM(this, offset, dest);
    }

    @Mutated public Float4x3 loadRM(MemorySegment src) { return StoreLoad.SEG_OPS.loadRM(this, 0L, src); }

    @Mutated public Float4x3 loadRM(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.loadRM(this, offset, src);
    }

    public double[] storeRM(@Mutated double[] dest, int offset) {
        dest[offset] = this.m00;
        dest[offset + 1] = this.m01;
        dest[offset + 2] = this.m02;
        dest[offset + 3] = this.m10;
        dest[offset + 4] = this.m11;
        dest[offset + 5] = this.m12;
        dest[offset + 6] = this.m20;
        dest[offset + 7] = this.m21;
        dest[offset + 8] = this.m22;
        dest[offset + 9] = this.m30;
        dest[offset + 10] = this.m31;
        dest[offset + 11] = this.m32;
        return dest;
    }

    @Mutated public Float4x3 loadRM(double[] src, int offset) {
        this.m00 = (float) src[offset];
        this.m01 = (float) src[offset + 1];
        this.m02 = (float) src[offset + 2];
        this.m10 = (float) src[offset + 3];
        this.m11 = (float) src[offset + 4];
        this.m12 = (float) src[offset + 5];
        this.m20 = (float) src[offset + 6];
        this.m21 = (float) src[offset + 7];
        this.m22 = (float) src[offset + 8];
        this.m30 = (float) src[offset + 9];
        this.m31 = (float) src[offset + 10];
        this.m32 = (float) src[offset + 11];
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
        if (buf.remaining() < 12) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRMAbsolute(this, pos, buf);
        buf.position(pos + 12);
        return buf;
    }

    @Mutated public Float4x3 loadRM(DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, buf.position(), buf);
    }

    @Mutated public Float4x3 loadRMAbsolute(int index, DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, index, buf);
    }

    @Mutated public Float4x3 loadRMRelative(DoubleBuffer buf) {
        if (buf.remaining() < 12) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMAbsolute(this, pos, buf);
        buf.position(pos + 12);
        return this;
    }

    public ByteBuffer storeRMDouble(@Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeRMDoubleAbsolute(this, buf.position(), buf);
    }

    public ByteBuffer storeRMDoubleAbsolute(int index, @Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeRMDoubleAbsolute(this, index, buf);
    }

    public ByteBuffer storeRMDoubleRelative(@Mutated ByteBuffer buf) {
        if (buf.remaining() < 96) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRMDoubleAbsolute(this, pos, buf);
        buf.position(pos + 96);
        return buf;
    }

    @Mutated public Float4x3 loadRMDouble(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadRMDoubleAbsolute(this, buf.position(), buf);
    }

    @Mutated public Float4x3 loadRMDoubleAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadRMDoubleAbsolute(this, index, buf);
    }

    @Mutated public Float4x3 loadRMDoubleRelative(ByteBuffer buf) {
        if (buf.remaining() < 96) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMDoubleAbsolute(this, pos, buf);
        buf.position(pos + 96);
        return this;
    }

    public Float4x3 storeRMDoubleUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeRMDoubleUnsafe(this, address);
    }

    @Mutated public Float4x3 loadRMDoubleUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadRMDoubleUnsafe(this, address);
    }

    public MemorySegment storeRMDouble(@Mutated MemorySegment dest) { return StoreLoad.SEG_OPS.storeRMDouble(this, 0L, dest); }

    public MemorySegment storeRMDouble(long offset, @Mutated MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeRMDouble(this, offset, dest);
    }

    @Mutated public Float4x3 loadRMDouble(MemorySegment src) { return StoreLoad.SEG_OPS.loadRMDouble(this, 0L, src); }

    @Mutated public Float4x3 loadRMDouble(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.loadRMDouble(this, offset, src);
    }

    public float[] storeCM(@Mutated float[] dest, int offset, int stride) {
        int _p1 = offset + stride;
        int _p2 = _p1 + stride;
        dest[offset] = this.m00;
        dest[offset + 1] = this.m10;
        dest[offset + 2] = this.m20;
        dest[offset + 3] = this.m30;
        dest[_p1] = this.m01;
        dest[_p1 + 1] = this.m11;
        dest[_p1 + 2] = this.m21;
        dest[_p1 + 3] = this.m31;
        dest[_p2] = this.m02;
        dest[_p2 + 1] = this.m12;
        dest[_p2 + 2] = this.m22;
        dest[_p2 + 3] = this.m32;
        return dest;
    }

    @Mutated public Float4x3 loadCM(float[] src, int offset, int stride) {
        int _p1 = offset + stride;
        int _p2 = _p1 + stride;
        this.m00 = src[offset];
        this.m10 = src[offset + 1];
        this.m20 = src[offset + 2];
        this.m30 = src[offset + 3];
        this.m01 = src[_p1];
        this.m11 = src[_p1 + 1];
        this.m21 = src[_p1 + 2];
        this.m31 = src[_p1 + 3];
        this.m02 = src[_p2];
        this.m12 = src[_p2 + 1];
        this.m22 = src[_p2 + 2];
        this.m32 = src[_p2 + 3];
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
        if (buf.remaining() < 3L * stride) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMAbsolute(this, pos, buf, stride);
        buf.position(pos + 3 * stride);
        return buf;
    }

    @Mutated public Float4x3 loadCM(FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Float4x3 loadCMAbsolute(int index, FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf, stride);
    }

    @Mutated public Float4x3 loadCMRelative(FloatBuffer buf, int stride) {
        if (buf.remaining() < 3L * stride) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMAbsolute(this, pos, buf, stride);
        buf.position(pos + 3 * stride);
        return this;
    }

    public ByteBuffer storeCM(@Mutated ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeCMAbsolute(this, buf.position(), buf, stride);
    }

    public ByteBuffer storeCMAbsolute(int index, @Mutated ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeCMAbsolute(this, index, buf, stride);
    }

    public ByteBuffer storeCMRelative(@Mutated ByteBuffer buf, int stride) {
        if (buf.remaining() < 3L * stride * 4) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMAbsolute(this, pos, buf, stride);
        buf.position(pos + 3 * stride * 4);
        return buf;
    }

    @Mutated public Float4x3 loadCM(ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Float4x3 loadCMAbsolute(int index, ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf, stride);
    }

    @Mutated public Float4x3 loadCMRelative(ByteBuffer buf, int stride) {
        if (buf.remaining() < 3L * stride * 4) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMAbsolute(this, pos, buf, stride);
        buf.position(pos + 3 * stride * 4);
        return this;
    }

    public Float4x3 storeCMUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.storeCMUnsafe(this, address, stride);
    }

    @Mutated public Float4x3 loadCMUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.loadCMUnsafe(this, address, stride);
    }

    public MemorySegment storeCM(@Mutated MemorySegment dest, int stride) { return StoreLoad.SEG_OPS.storeCM(this, 0L, dest, stride); }

    public MemorySegment storeCM(long offset, @Mutated MemorySegment dest, int stride) {
        return StoreLoad.SEG_OPS.storeCM(this, offset, dest, stride);
    }

    @Mutated public Float4x3 loadCM(MemorySegment src, int stride) { return StoreLoad.SEG_OPS.loadCM(this, 0L, src, stride); }

    @Mutated public Float4x3 loadCM(long offset, MemorySegment src, int stride) {
        return StoreLoad.SEG_OPS.loadCM(this, offset, src, stride);
    }

    public double[] storeCM(@Mutated double[] dest, int offset, int stride) {
        int _p1 = offset + stride;
        int _p2 = _p1 + stride;
        dest[offset] = this.m00;
        dest[offset + 1] = this.m10;
        dest[offset + 2] = this.m20;
        dest[offset + 3] = this.m30;
        dest[_p1] = this.m01;
        dest[_p1 + 1] = this.m11;
        dest[_p1 + 2] = this.m21;
        dest[_p1 + 3] = this.m31;
        dest[_p2] = this.m02;
        dest[_p2 + 1] = this.m12;
        dest[_p2 + 2] = this.m22;
        dest[_p2 + 3] = this.m32;
        return dest;
    }

    @Mutated public Float4x3 loadCM(double[] src, int offset, int stride) {
        int _p1 = offset + stride;
        int _p2 = _p1 + stride;
        this.m00 = (float) src[offset];
        this.m10 = (float) src[offset + 1];
        this.m20 = (float) src[offset + 2];
        this.m30 = (float) src[offset + 3];
        this.m01 = (float) src[_p1];
        this.m11 = (float) src[_p1 + 1];
        this.m21 = (float) src[_p1 + 2];
        this.m31 = (float) src[_p1 + 3];
        this.m02 = (float) src[_p2];
        this.m12 = (float) src[_p2 + 1];
        this.m22 = (float) src[_p2 + 2];
        this.m32 = (float) src[_p2 + 3];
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
        if (buf.remaining() < 3L * stride) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMAbsolute(this, pos, buf, stride);
        buf.position(pos + 3 * stride);
        return buf;
    }

    @Mutated public Float4x3 loadCM(DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Float4x3 loadCMAbsolute(int index, DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf, stride);
    }

    @Mutated public Float4x3 loadCMRelative(DoubleBuffer buf, int stride) {
        if (buf.remaining() < 3L * stride) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMAbsolute(this, pos, buf, stride);
        buf.position(pos + 3 * stride);
        return this;
    }

    public ByteBuffer storeCMDouble(@Mutated ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeCMDoubleAbsolute(this, buf.position(), buf, stride);
    }

    public ByteBuffer storeCMDoubleAbsolute(int index, @Mutated ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeCMDoubleAbsolute(this, index, buf, stride);
    }

    public ByteBuffer storeCMDoubleRelative(@Mutated ByteBuffer buf, int stride) {
        if (buf.remaining() < 3L * stride * 8) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMDoubleAbsolute(this, pos, buf, stride);
        buf.position(pos + 3 * stride * 8);
        return buf;
    }

    @Mutated public Float4x3 loadCMDouble(ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMDoubleAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Float4x3 loadCMDoubleAbsolute(int index, ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMDoubleAbsolute(this, index, buf, stride);
    }

    @Mutated public Float4x3 loadCMDoubleRelative(ByteBuffer buf, int stride) {
        if (buf.remaining() < 3L * stride * 8) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMDoubleAbsolute(this, pos, buf, stride);
        buf.position(pos + 3 * stride * 8);
        return this;
    }

    public Float4x3 storeCMDoubleUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.storeCMDoubleUnsafe(this, address, stride);
    }

    @Mutated public Float4x3 loadCMDoubleUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.loadCMDoubleUnsafe(this, address, stride);
    }

    public MemorySegment storeCMDouble(@Mutated MemorySegment dest, int stride) { return StoreLoad.SEG_OPS.storeCMDouble(this, 0L, dest, stride); }

    public MemorySegment storeCMDouble(long offset, @Mutated MemorySegment dest, int stride) {
        return StoreLoad.SEG_OPS.storeCMDouble(this, offset, dest, stride);
    }

    @Mutated public Float4x3 loadCMDouble(MemorySegment src, int stride) { return StoreLoad.SEG_OPS.loadCMDouble(this, 0L, src, stride); }

    @Mutated public Float4x3 loadCMDouble(long offset, MemorySegment src, int stride) {
        return StoreLoad.SEG_OPS.loadCMDouble(this, offset, src, stride);
    }

    public float[] storeRM(@Mutated float[] dest, int offset, int stride) {
        int _p1 = offset + stride;
        int _p2 = _p1 + stride;
        int _p3 = _p2 + stride;
        dest[offset] = this.m00;
        dest[offset + 1] = this.m01;
        dest[offset + 2] = this.m02;
        dest[_p1] = this.m10;
        dest[_p1 + 1] = this.m11;
        dest[_p1 + 2] = this.m12;
        dest[_p2] = this.m20;
        dest[_p2 + 1] = this.m21;
        dest[_p2 + 2] = this.m22;
        dest[_p3] = this.m30;
        dest[_p3 + 1] = this.m31;
        dest[_p3 + 2] = this.m32;
        return dest;
    }

    @Mutated public Float4x3 loadRM(float[] src, int offset, int stride) {
        int _p1 = offset + stride;
        int _p2 = _p1 + stride;
        int _p3 = _p2 + stride;
        this.m00 = src[offset];
        this.m01 = src[offset + 1];
        this.m02 = src[offset + 2];
        this.m10 = src[_p1];
        this.m11 = src[_p1 + 1];
        this.m12 = src[_p1 + 2];
        this.m20 = src[_p2];
        this.m21 = src[_p2 + 1];
        this.m22 = src[_p2 + 2];
        this.m30 = src[_p3];
        this.m31 = src[_p3 + 1];
        this.m32 = src[_p3 + 2];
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
        if (buf.remaining() < 4L * stride) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRMAbsolute(this, pos, buf, stride);
        buf.position(pos + 4 * stride);
        return buf;
    }

    @Mutated public Float4x3 loadRM(FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Float4x3 loadRMAbsolute(int index, FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, index, buf, stride);
    }

    @Mutated public Float4x3 loadRMRelative(FloatBuffer buf, int stride) {
        if (buf.remaining() < 4L * stride) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMAbsolute(this, pos, buf, stride);
        buf.position(pos + 4 * stride);
        return this;
    }

    public ByteBuffer storeRM(@Mutated ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeRMAbsolute(this, buf.position(), buf, stride);
    }

    public ByteBuffer storeRMAbsolute(int index, @Mutated ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeRMAbsolute(this, index, buf, stride);
    }

    public ByteBuffer storeRMRelative(@Mutated ByteBuffer buf, int stride) {
        if (buf.remaining() < 4L * stride * 4) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRMAbsolute(this, pos, buf, stride);
        buf.position(pos + 4 * stride * 4);
        return buf;
    }

    @Mutated public Float4x3 loadRM(ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Float4x3 loadRMAbsolute(int index, ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, index, buf, stride);
    }

    @Mutated public Float4x3 loadRMRelative(ByteBuffer buf, int stride) {
        if (buf.remaining() < 4L * stride * 4) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMAbsolute(this, pos, buf, stride);
        buf.position(pos + 4 * stride * 4);
        return this;
    }

    public Float4x3 storeRMUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.storeRMUnsafe(this, address, stride);
    }

    @Mutated public Float4x3 loadRMUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.loadRMUnsafe(this, address, stride);
    }

    public MemorySegment storeRM(@Mutated MemorySegment dest, int stride) { return StoreLoad.SEG_OPS.storeRM(this, 0L, dest, stride); }

    public MemorySegment storeRM(long offset, @Mutated MemorySegment dest, int stride) {
        return StoreLoad.SEG_OPS.storeRM(this, offset, dest, stride);
    }

    @Mutated public Float4x3 loadRM(MemorySegment src, int stride) { return StoreLoad.SEG_OPS.loadRM(this, 0L, src, stride); }

    @Mutated public Float4x3 loadRM(long offset, MemorySegment src, int stride) {
        return StoreLoad.SEG_OPS.loadRM(this, offset, src, stride);
    }

    public double[] storeRM(@Mutated double[] dest, int offset, int stride) {
        int _p1 = offset + stride;
        int _p2 = _p1 + stride;
        int _p3 = _p2 + stride;
        dest[offset] = this.m00;
        dest[offset + 1] = this.m01;
        dest[offset + 2] = this.m02;
        dest[_p1] = this.m10;
        dest[_p1 + 1] = this.m11;
        dest[_p1 + 2] = this.m12;
        dest[_p2] = this.m20;
        dest[_p2 + 1] = this.m21;
        dest[_p2 + 2] = this.m22;
        dest[_p3] = this.m30;
        dest[_p3 + 1] = this.m31;
        dest[_p3 + 2] = this.m32;
        return dest;
    }

    @Mutated public Float4x3 loadRM(double[] src, int offset, int stride) {
        int _p1 = offset + stride;
        int _p2 = _p1 + stride;
        int _p3 = _p2 + stride;
        this.m00 = (float) src[offset];
        this.m01 = (float) src[offset + 1];
        this.m02 = (float) src[offset + 2];
        this.m10 = (float) src[_p1];
        this.m11 = (float) src[_p1 + 1];
        this.m12 = (float) src[_p1 + 2];
        this.m20 = (float) src[_p2];
        this.m21 = (float) src[_p2 + 1];
        this.m22 = (float) src[_p2 + 2];
        this.m30 = (float) src[_p3];
        this.m31 = (float) src[_p3 + 1];
        this.m32 = (float) src[_p3 + 2];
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
        if (buf.remaining() < 4L * stride) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRMAbsolute(this, pos, buf, stride);
        buf.position(pos + 4 * stride);
        return buf;
    }

    @Mutated public Float4x3 loadRM(DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Float4x3 loadRMAbsolute(int index, DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, index, buf, stride);
    }

    @Mutated public Float4x3 loadRMRelative(DoubleBuffer buf, int stride) {
        if (buf.remaining() < 4L * stride) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMAbsolute(this, pos, buf, stride);
        buf.position(pos + 4 * stride);
        return this;
    }

    public ByteBuffer storeRMDouble(@Mutated ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeRMDoubleAbsolute(this, buf.position(), buf, stride);
    }

    public ByteBuffer storeRMDoubleAbsolute(int index, @Mutated ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeRMDoubleAbsolute(this, index, buf, stride);
    }

    public ByteBuffer storeRMDoubleRelative(@Mutated ByteBuffer buf, int stride) {
        if (buf.remaining() < 4L * stride * 8) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRMDoubleAbsolute(this, pos, buf, stride);
        buf.position(pos + 4 * stride * 8);
        return buf;
    }

    @Mutated public Float4x3 loadRMDouble(ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMDoubleAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Float4x3 loadRMDoubleAbsolute(int index, ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMDoubleAbsolute(this, index, buf, stride);
    }

    @Mutated public Float4x3 loadRMDoubleRelative(ByteBuffer buf, int stride) {
        if (buf.remaining() < 4L * stride * 8) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMDoubleAbsolute(this, pos, buf, stride);
        buf.position(pos + 4 * stride * 8);
        return this;
    }

    public Float4x3 storeRMDoubleUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.storeRMDoubleUnsafe(this, address, stride);
    }

    @Mutated public Float4x3 loadRMDoubleUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.loadRMDoubleUnsafe(this, address, stride);
    }

    public MemorySegment storeRMDouble(@Mutated MemorySegment dest, int stride) { return StoreLoad.SEG_OPS.storeRMDouble(this, 0L, dest, stride); }

    public MemorySegment storeRMDouble(long offset, @Mutated MemorySegment dest, int stride) {
        return StoreLoad.SEG_OPS.storeRMDouble(this, offset, dest, stride);
    }

    @Mutated public Float4x3 loadRMDouble(MemorySegment src, int stride) { return StoreLoad.SEG_OPS.loadRMDouble(this, 0L, src, stride); }

    @Mutated public Float4x3 loadRMDouble(long offset, MemorySegment src, int stride) {
        return StoreLoad.SEG_OPS.loadRMDouble(this, offset, src, stride);
    }
}
