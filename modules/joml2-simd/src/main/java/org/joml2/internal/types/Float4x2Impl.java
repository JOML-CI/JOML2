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
import java.nio.FloatBuffer;
import java.nio.DoubleBuffer;

/**
 * Generated implementation of {@link Float4x2} backed by a {@code float[]} array, with Vector API
 * SIMD kernels where profitable.
 * <p>
 * Not part of the public API - obtain instances through the {@link Joml} factory methods.
 */
public class Float4x2Impl implements Float4x2 {
    public float[] data;
    public int properties;

    /** Store/load dispatch targets, picked on the first store/load (see {@code Joml.storeLoadBackend()}). */
    private static final class StoreLoad {
        static final Float4x2SegOps SEG_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new Float4x2SegOpsUnsafe()
            : new Float4x2SegOpsMS();
        static final Float4x2BbOps BB_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new Float4x2BbOpsUnsafe()
            : new Float4x2BbOpsApi();
        static final Float4x2RawOps RAW_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new Float4x2RawOpsUnsafe()
            : new Float4x2RawOpsApi();
    }

    public Float4x2Impl() {
        data = new float[8];
        data[0] = 1;
        data[5] = 1;
        properties = Joml.BIT_IDENTITY;
    }

    public Float4x2Impl(float m00, float m01, float m10, float m11, float m20, float m21, float m30, float m31) {
        float[] dd = this.data = new float[8];
        dd[0] = m00;
        dd[1] = m10;
        dd[2] = m20;
        dd[3] = m30;
        dd[4] = m01;
        dd[5] = m11;
        dd[6] = m21;
        dd[7] = m31;
        this.properties = determineProperties();
    }

    public Float4x2Impl(Float4x2R src) {
        Float4x2Impl s = (Float4x2Impl) src;
        this.data = s.data.clone();
        this.properties = s.properties;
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
        if (this.data[0] != 1 || this.data[4] != 0 || this.data[1] != 0 || this.data[5] != 1 || this.data[2] != 0 || this.data[6] != 0 || this.data[3] != 0 || this.data[7] != 0) return 0;
        return 15;
    }

    /** {@return whether this matrix is known to be the identity} O(1) read of the cached property bits; conservative. */
    @Override public boolean isIdentity() { return (this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY; }

    /**
     * Private body of {@code getColumn}, specialized by runtime matrix properties; reached only
     * through the public {@code getColumn} dispatcher.
     */
    private Float4 getColumn_identity(int col, @Mutated Float4 dest) {
        float[] dd = ((Float4Impl) dest).data;
        float _idxSw0;
        float _idxSw1;
        switch (col) {
            case 0: _idxSw0 = 1.0f; _idxSw1 = 0.0f; break;
            case 1: _idxSw0 = 0.0f; _idxSw1 = 1.0f; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + col);
        }
        dd[0] = _idxSw0;
        dd[1] = _idxSw1;
        dd[2] = 0.0f;
        dd[3] = 0.0f;
        return dest;
    }

    /**
     * Private body of {@code getColumn}, specialized by runtime matrix properties; reached only
     * through the public {@code getColumn} dispatcher.
     */
    private Float4 getColumn_general(int col, @Mutated Float4 dest) {
        float[] sd = this.data;
        float[] dd = ((Float4Impl) dest).data;
        float _idxSw2;
        float _idxSw3;
        float _idxSw4;
        float _idxSw5;
        switch (col) {
            case 0: _idxSw2 = sd[0]; _idxSw3 = sd[1]; _idxSw4 = sd[2]; _idxSw5 = sd[3]; break;
            case 1: _idxSw2 = sd[4]; _idxSw3 = sd[5]; _idxSw4 = sd[6]; _idxSw5 = sd[7]; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + col);
        }
        dd[0] = _idxSw2;
        dd[1] = _idxSw3;
        dd[2] = _idxSw4;
        dd[3] = _idxSw5;
        return dest;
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
        float[] sd = this.data;
        double[] dd = ((Double4Impl) dest).data;
        float _idxSw6;
        float _idxSw7;
        float _idxSw8;
        float _idxSw9;
        switch (col) {
            case 0: _idxSw6 = sd[0]; _idxSw7 = sd[1]; _idxSw8 = sd[2]; _idxSw9 = sd[3]; break;
            case 1: _idxSw6 = sd[4]; _idxSw7 = sd[5]; _idxSw8 = sd[6]; _idxSw9 = sd[7]; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + col);
        }
        dd[0] = _idxSw6;
        dd[1] = _idxSw7;
        dd[2] = _idxSw8;
        dd[3] = _idxSw9;
        return dest;
    }

    /**
     * Private body of {@code getRow}, specialized by runtime matrix properties; reached only
     * through the public {@code getRow} dispatcher.
     */
    private Float2 getRow_identity(int row, @Mutated Float2 dest) {
        float[] dd = ((Float2Impl) dest).data;
        float _idxSw0;
        float _idxSw1;
        switch (row) {
            case 0: _idxSw0 = 1.0f; _idxSw1 = 0.0f; break;
            case 1: _idxSw0 = 0.0f; _idxSw1 = 1.0f; break;
            case 2: _idxSw0 = 0.0f; _idxSw1 = 0.0f; break;
            case 3: _idxSw0 = 0.0f; _idxSw1 = 0.0f; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + row);
        }
        dd[0] = _idxSw0;
        dd[1] = _idxSw1;
        return dest;
    }

    /**
     * Private body of {@code getRow}, specialized by runtime matrix properties; reached only
     * through the public {@code getRow} dispatcher.
     */
    private Float2 getRow_general(int row, @Mutated Float2 dest) {
        float[] sd = this.data;
        float[] dd = ((Float2Impl) dest).data;
        float _idxSw2;
        float _idxSw3;
        switch (row) {
            case 0: _idxSw2 = sd[0]; _idxSw3 = sd[4]; break;
            case 1: _idxSw2 = sd[1]; _idxSw3 = sd[5]; break;
            case 2: _idxSw2 = sd[2]; _idxSw3 = sd[6]; break;
            case 3: _idxSw2 = sd[3]; _idxSw3 = sd[7]; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + row);
        }
        dd[0] = _idxSw2;
        dd[1] = _idxSw3;
        return dest;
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
    public Float2 getRow(int row, @Mutated Float2 dest) {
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
    public Double2 getRow(int row, @Mutated Double2 dest) {
        float[] sd = this.data;
        double[] dd = ((Double2Impl) dest).data;
        float _idxSw4;
        float _idxSw5;
        switch (row) {
            case 0: _idxSw4 = sd[0]; _idxSw5 = sd[4]; break;
            case 1: _idxSw4 = sd[1]; _idxSw5 = sd[5]; break;
            case 2: _idxSw4 = sd[2]; _idxSw5 = sd[6]; break;
            case 3: _idxSw4 = sd[3]; _idxSw5 = sd[7]; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + row);
        }
        dd[0] = _idxSw4;
        dd[1] = _idxSw5;
        return dest;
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
            float[] sd = this.data;
            return (float) java.lang.Math.sqrt(java.lang.Math.fma(sd[0], sd[0], sd[4] * sd[4]) + java.lang.Math.fma(sd[1], sd[1], sd[5] * sd[5]) + (java.lang.Math.fma(sd[2], sd[2], sd[6] * sd[6]) + java.lang.Math.fma(sd[3], sd[3], sd[7] * sd[7])));
        } else {
            float[] sd = this.data;
            return (float) java.lang.Math.sqrt(((sd[0]) * (sd[0]) + (sd[4] * sd[4])) + ((sd[1]) * (sd[1]) + (sd[5] * sd[5])) + (((sd[2]) * (sd[2]) + (sd[6] * sd[6])) + ((sd[3]) * (sd[3]) + (sd[7] * sd[7]))));
        }
    }

    /**
     * Private body of {@code transpose}, specialized by runtime matrix properties; reached only
     * through the public {@code transpose} dispatcher.
     */
    private Float2x4 transpose_identity(@Mutated Float2x4 dest) {
        float[] dd = ((Float2x4Impl) dest).data;
        float[] _DATA_0 = DATA_0;
        if (FloatVector.SPECIES_PREFERRED.length() >= 8) {
            FloatVector.fromArray(FloatVector.SPECIES_256, _DATA_0, 0).intoArray(dd, 0);
        } else {
            FloatVector.fromArray(COL_SPECIES, _DATA_0, 0).intoArray(dd, 0);
            FloatVector.fromArray(COL_SPECIES, _DATA_0, 4).intoArray(dd, 4);
        }
        ((Float2x4Impl) dest).properties = Joml.BIT_IDENTITY;
        return dest;
    }

    /**
     * Private body of {@code transpose}, specialized by runtime matrix properties; reached only
     * through the public {@code transpose} dispatcher.
     */
    private Float2x4 transpose_general(@Mutated Float2x4 dest) {
        float[] sd = this.data;
        float[] dd = ((Float2x4Impl) dest).data;
        var _col1 = FloatVector.fromArray(COL_SPECIES, sd, 4);
        FloatVector.fromArray(COL_SPECIES, sd, 0).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Float2x4Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Transpose this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param dest will hold the result
     * @return dest
     */
    public Float2x4 transpose(@Mutated Float2x4 dest) {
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
    public Double2x4 transpose(@Mutated Double2x4 dest) {
        float[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = sd[3];
        dd[4] = sd[4];
        dd[5] = sd[5];
        dd[6] = sd[6];
        dd[7] = sd[7];
        ((Double2x4Impl) dest).properties = 0;
        return dest;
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
    public Float4x2 add(Float4x2R other, @Mutated Float4x2 dest) {
        float[] sd = this.data;
        float[] otherData = ((Float4x2Impl) other).data;
        float[] dd = ((Float4x2Impl) dest).data;
        var _sp = FloatVector.SPECIES_PREFERRED;
        int _lanes = _sp.length();
        int _i = 0;
        for (; _i + _lanes <= 8; _i += _lanes) {
            FloatVector.fromArray(_sp, otherData, _i).add(FloatVector.fromArray(_sp, sd, _i)).intoArray(dd, _i);
        }
        for (; _i < 8; _i++) {
            dd[_i] = otherData[_i] + sd[_i];
        }
        ((Float4x2Impl) dest).properties = 0;
        return dest;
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
    public Double4x2 add(Float4x2R other, @Mutated Double4x2 dest) {
        float[] otherData = ((Float4x2Impl) other).data;
        float m01 = otherData[4];
        float m10 = otherData[1];
        float m11 = otherData[5];
        float m20 = otherData[2];
        float m21 = otherData[6];
        float m30 = otherData[3];
        float m31 = otherData[7];
        float[] sd = this.data;
        double[] dd = ((Double4x2Impl) dest).data;
        dd[0] = otherData[0] + sd[0];
        dd[1] = m10 + sd[1];
        dd[2] = m20 + sd[2];
        dd[3] = m30 + sd[3];
        dd[4] = m01 + sd[4];
        dd[5] = m11 + sd[5];
        dd[6] = m21 + sd[6];
        dd[7] = m31 + sd[7];
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Add ({@code m00}, {@code m01}, {@code m10}, {@code m11}, {@code m20}, {@code m21},
     * {@code m30}, {@code m31}) to this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m20 the element in row 2, column 0 of the matrix
     * @param m21 the element in row 2, column 1 of the matrix
     * @param m30 the element in row 3, column 0 of the matrix
     * @param m31 the element in row 3, column 1 of the matrix
     * @param dest will hold the result
     * @return dest
     */
    public Float4x2 add(float m00, float m01, float m10, float m11, float m20, float m21, float m30, float m31, @Mutated Float4x2 dest) {
        float[] sd = this.data;
        float[] dd = ((Float4x2Impl) dest).data;
        dd[0] = m00 + sd[0];
        dd[1] = m10 + sd[1];
        dd[2] = m20 + sd[2];
        dd[3] = m30 + sd[3];
        dd[4] = m01 + sd[4];
        dd[5] = m11 + sd[5];
        dd[6] = m21 + sd[6];
        dd[7] = m31 + sd[7];
        ((Float4x2Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Add ({@code m00}, {@code m01}, {@code m10}, {@code m11}, {@code m20}, {@code m21},
     * {@code m30}, {@code m31}) to this matrix and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m20 the element in row 2, column 0 of the matrix
     * @param m21 the element in row 2, column 1 of the matrix
     * @param m30 the element in row 3, column 0 of the matrix
     * @param m31 the element in row 3, column 1 of the matrix
     * @param dest will hold the result
     * @return dest
     */
    public Double4x2 add(float m00, float m01, float m10, float m11, float m20, float m21, float m30, float m31, @Mutated Double4x2 dest) {
        float[] sd = this.data;
        double[] dd = ((Double4x2Impl) dest).data;
        dd[0] = m00 + sd[0];
        dd[1] = m10 + sd[1];
        dd[2] = m20 + sd[2];
        dd[3] = m30 + sd[3];
        dd[4] = m01 + sd[4];
        dd[5] = m11 + sd[5];
        dd[6] = m21 + sd[6];
        dd[7] = m31 + sd[7];
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Float4x2 mul_identity(float scalar, @Mutated Float4x2 dest) {
        float[] sd = this.data;
        float[] dd = ((Float4x2Impl) dest).data;
        var _sv0 = FloatVector.broadcast(COL_SPECIES, scalar);
        var _col1 = _sv0.mul(FloatVector.fromArray(COL_SPECIES, sd, 4));
        _sv0.mul(FloatVector.fromArray(COL_SPECIES, sd, 0)).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Float4x2Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Float4x2 mul_general(float scalar, @Mutated Float4x2 dest) {
        float[] sd = this.data;
        float[] dd = ((Float4x2Impl) dest).data;
        var _sv0 = FloatVector.broadcast(COL_SPECIES, scalar);
        var _col1 = _sv0.mul(FloatVector.fromArray(COL_SPECIES, sd, 4));
        _sv0.mul(FloatVector.fromArray(COL_SPECIES, sd, 0)).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Float4x2Impl) dest).properties = 0;
        return dest;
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
    public Float4x2 mul(float scalar, @Mutated Float4x2 dest) {
        return mul_identity(scalar, dest);
    }

    /**
     * Multiply each component of this matrix by {@code scalar}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param scalar the factor to multiply each component by
     * @return this (a new instance when {@code Joml.RETURN_NEW} is enabled)
     */
    @Mutated public Float4x2 mul(float scalar) {
        if (Joml.RETURN_NEW) return mul(scalar, Joml.float4x2());
        if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) return mul_identity(scalar, this);
        return mul_general(scalar, this);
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
    public Double4x2 mul(float scalar, @Mutated Double4x2 dest) {
        float[] sd = this.data;
        double[] dd = ((Double4x2Impl) dest).data;
        dd[0] = scalar * sd[0];
        dd[1] = scalar * sd[1];
        dd[2] = scalar * sd[2];
        dd[3] = scalar * sd[3];
        dd[4] = scalar * sd[4];
        dd[5] = scalar * sd[5];
        dd[6] = scalar * sd[6];
        dd[7] = scalar * sd[7];
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Negate this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param dest will hold the result
     * @return dest
     */
    public Float4x2 negate(@Mutated Float4x2 dest) {
        float[] sd = this.data;
        float[] dd = ((Float4x2Impl) dest).data;
        var _col1 = FloatVector.fromArray(COL_SPECIES, sd, 4).neg();
        FloatVector.fromArray(COL_SPECIES, sd, 0).neg().intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Float4x2Impl) dest).properties = 0;
        return dest;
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
    public Double4x2 negate(@Mutated Double4x2 dest) {
        float[] sd = this.data;
        double[] dd = ((Double4x2Impl) dest).data;
        dd[0] = -sd[0];
        dd[1] = -sd[1];
        dd[2] = -sd[2];
        dd[3] = -sd[3];
        dd[4] = -sd[4];
        dd[5] = -sd[5];
        dd[6] = -sd[6];
        dd[7] = -sd[7];
        ((Double4x2Impl) dest).properties = 0;
        return dest;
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
    public Float4x2 sub(Float4x2R other, @Mutated Float4x2 dest) {
        float[] sd = this.data;
        float[] otherData = ((Float4x2Impl) other).data;
        float[] dd = ((Float4x2Impl) dest).data;
        var _sp = FloatVector.SPECIES_PREFERRED;
        int _lanes = _sp.length();
        int _i = 0;
        for (; _i + _lanes <= 8; _i += _lanes) {
            FloatVector.fromArray(_sp, sd, _i).sub(FloatVector.fromArray(_sp, otherData, _i)).intoArray(dd, _i);
        }
        for (; _i < 8; _i++) {
            dd[_i] = sd[_i] - otherData[_i];
        }
        ((Float4x2Impl) dest).properties = 0;
        return dest;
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
    public Double4x2 sub(Float4x2R other, @Mutated Double4x2 dest) {
        float[] otherData = ((Float4x2Impl) other).data;
        float m01 = otherData[4];
        float m10 = otherData[1];
        float m11 = otherData[5];
        float m20 = otherData[2];
        float m21 = otherData[6];
        float m30 = otherData[3];
        float m31 = otherData[7];
        float[] sd = this.data;
        double[] dd = ((Double4x2Impl) dest).data;
        dd[0] = sd[0] - otherData[0];
        dd[1] = sd[1] - m10;
        dd[2] = sd[2] - m20;
        dd[3] = sd[3] - m30;
        dd[4] = sd[4] - m01;
        dd[5] = sd[5] - m11;
        dd[6] = sd[6] - m21;
        dd[7] = sd[7] - m31;
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Subtract ({@code m00}, {@code m01}, {@code m10}, {@code m11}, {@code m20}, {@code m21},
     * {@code m30}, {@code m31}) from this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m20 the element in row 2, column 0 of the matrix
     * @param m21 the element in row 2, column 1 of the matrix
     * @param m30 the element in row 3, column 0 of the matrix
     * @param m31 the element in row 3, column 1 of the matrix
     * @param dest will hold the result
     * @return dest
     */
    public Float4x2 sub(float m00, float m01, float m10, float m11, float m20, float m21, float m30, float m31, @Mutated Float4x2 dest) {
        float[] sd = this.data;
        float[] dd = ((Float4x2Impl) dest).data;
        dd[0] = sd[0] - m00;
        dd[1] = sd[1] - m10;
        dd[2] = sd[2] - m20;
        dd[3] = sd[3] - m30;
        dd[4] = sd[4] - m01;
        dd[5] = sd[5] - m11;
        dd[6] = sd[6] - m21;
        dd[7] = sd[7] - m31;
        ((Float4x2Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Subtract ({@code m00}, {@code m01}, {@code m10}, {@code m11}, {@code m20}, {@code m21},
     * {@code m30}, {@code m31}) from this matrix and store the result in {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m20 the element in row 2, column 0 of the matrix
     * @param m21 the element in row 2, column 1 of the matrix
     * @param m30 the element in row 3, column 0 of the matrix
     * @param m31 the element in row 3, column 1 of the matrix
     * @param dest will hold the result
     * @return dest
     */
    public Double4x2 sub(float m00, float m01, float m10, float m11, float m20, float m21, float m30, float m31, @Mutated Double4x2 dest) {
        float[] sd = this.data;
        double[] dd = ((Double4x2Impl) dest).data;
        dd[0] = sd[0] - m00;
        dd[1] = sd[1] - m10;
        dd[2] = sd[2] - m20;
        dd[3] = sd[3] - m30;
        dd[4] = sd[4] - m01;
        dd[5] = sd[5] - m11;
        dd[6] = sd[6] - m21;
        dd[7] = sd[7] - m31;
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Set this matrix to the given values.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param v the matrix to copy
     * @return this
     */
    @Mutated public Float4x2 set(Float4x2R v) {
        float[] dd = this.data;
        float[] vData = ((Float4x2Impl) v).data;
        var _col1 = FloatVector.fromArray(COL_SPECIES, vData, 4);
        FloatVector.fromArray(COL_SPECIES, vData, 0).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        this.properties = ((Float4x2Impl) v).properties;
        return this;
    }

    /**
     * Set this matrix to the given values.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m20 the element in row 2, column 0 of the matrix
     * @param m21 the element in row 2, column 1 of the matrix
     * @param m30 the element in row 3, column 0 of the matrix
     * @param m31 the element in row 3, column 1 of the matrix
     * @return this
     */
    @Mutated public Float4x2 set(float m00, float m01, float m10, float m11, float m20, float m21, float m30, float m31) {
        float[] dd = this.data;
        dd[0] = m00;
        dd[1] = m10;
        dd[2] = m20;
        dd[3] = m30;
        dd[4] = m01;
        dd[5] = m11;
        dd[6] = m21;
        dd[7] = m31;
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
    public Double4x2 toDouble(@Mutated Double4x2 dest) {
        float[] sd = this.data;
        double[] dd = ((Double4x2Impl) dest).data;
        dd[0] = sd[0];
        dd[1] = sd[1];
        dd[2] = sd[2];
        dd[3] = sd[3];
        dd[4] = sd[4];
        dd[5] = sd[5];
        dd[6] = sd[6];
        dd[7] = sd[7];
        ((Double4x2Impl) dest).properties = this.properties;
        return dest;
    }

    /**
     * Set this matrix to the identity.
     * <p>
     * Valid input: the method reads no input.
     *
     * @return this
     */
    @Mutated public Float4x2 makeIdentity() {
        float[] dd = this.data;
        float[] _DATA_0 = DATA_0;
        if (FloatVector.SPECIES_PREFERRED.length() >= 8) {
            FloatVector.fromArray(FloatVector.SPECIES_256, _DATA_0, 0).intoArray(dd, 0);
        } else {
            FloatVector.fromArray(COL_SPECIES, _DATA_0, 0).intoArray(dd, 0);
            FloatVector.fromArray(COL_SPECIES, _DATA_0, 4).intoArray(dd, 4);
        }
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
    public Float4x2 lerp(Float4x2R other, float t, @Mutated Float4x2 dest) {
        if (SimdMath.USE_FMA) return lerp_fma(other, t, dest);
        return lerp_mulAdd(other, t, dest);
    }

    private Float4x2 lerp_fma(Float4x2R other, float t, @Mutated Float4x2 dest) {
        float[] sd = this.data;
        float[] otherData = ((Float4x2Impl) other).data;
        float[] dd = ((Float4x2Impl) dest).data;
        var _sv0 = FloatVector.broadcast(COL_SPECIES, t);
        var _sv1 = FloatVector.fromArray(COL_SPECIES, sd, 0);
        var _sv2 = FloatVector.fromArray(COL_SPECIES, sd, 4);
        var _col1 = _sv0.fma(FloatVector.fromArray(COL_SPECIES, otherData, 4).sub(_sv2), _sv2);
        _sv0.fma(FloatVector.fromArray(COL_SPECIES, otherData, 0).sub(_sv1), _sv1).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Float4x2Impl) dest).properties = this.properties & ((Float4x2Impl) other).properties;
        return dest;
    }

    private Float4x2 lerp_mulAdd(Float4x2R other, float t, @Mutated Float4x2 dest) {
        float[] sd = this.data;
        float[] otherData = ((Float4x2Impl) other).data;
        float[] dd = ((Float4x2Impl) dest).data;
        var _sv0 = FloatVector.broadcast(COL_SPECIES, t);
        var _sv1 = FloatVector.fromArray(COL_SPECIES, sd, 0);
        var _sv2 = FloatVector.fromArray(COL_SPECIES, sd, 4);
        var _col1 = _sv0.mul(FloatVector.fromArray(COL_SPECIES, otherData, 4).sub(_sv2)).add(_sv2);
        _sv0.mul(FloatVector.fromArray(COL_SPECIES, otherData, 0).sub(_sv1)).add(_sv1).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Float4x2Impl) dest).properties = this.properties & ((Float4x2Impl) other).properties;
        return dest;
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
    public Double4x2 lerp(Float4x2R other, float t, @Mutated Double4x2 dest) {
        float[] otherData = ((Float4x2Impl) other).data;
        float m00 = otherData[0];
        float m01 = otherData[4];
        float m10 = otherData[1];
        float m11 = otherData[5];
        float m20 = otherData[2];
        float m21 = otherData[6];
        float m30 = otherData[3];
        float m31 = otherData[7];
        if (!org.joml2.internal.FmaSwitch.ON) return lerp_mulAdd(m00, m01, m10, m11, m20, m21, m30, m31, t, dest);
        float[] sd = this.data;
        double[] dd = ((Double4x2Impl) dest).data;
        dd[0] = java.lang.Math.fma(t, m00 - sd[0], sd[0]);
        dd[1] = java.lang.Math.fma(t, m10 - sd[1], sd[1]);
        dd[2] = java.lang.Math.fma(t, m20 - sd[2], sd[2]);
        dd[3] = java.lang.Math.fma(t, m30 - sd[3], sd[3]);
        dd[4] = java.lang.Math.fma(t, m01 - sd[4], sd[4]);
        dd[5] = java.lang.Math.fma(t, m11 - sd[5], sd[5]);
        dd[6] = java.lang.Math.fma(t, m21 - sd[6], sd[6]);
        dd[7] = java.lang.Math.fma(t, m31 - sd[7], sd[7]);
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Linearly interpolate between this matrix and ({@code m00}, {@code m01}, {@code m10},
     * {@code m11}, {@code m20}, {@code m21}, {@code m30}, {@code m31}) using the interpolation
     * factor {@code t} and store the result in {@code dest}.
     * <p>
     * The interpolation starts at this matrix (interpolation factor {@code 0}) and ends at
     * ({@code m00}, {@code m01}, {@code m10}, {@code m11}, {@code m20}, {@code m21}, {@code m30},
     * {@code m31}) (interpolation factor {@code 1}). Each linearly interpolated component is
     * {@code this + (other - this) * t}, as in JOML and glMatrix: monotone in {@code t} and exact
     * at {@code 0}, but at {@code 1} exact only up to the rounding of {@code other - this}, which
     * shows when this component is much larger in magnitude than the other one (1e8 towards 1 ends
     * at 0).
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m20 the element in row 2, column 0 of the matrix
     * @param m21 the element in row 2, column 1 of the matrix
     * @param m30 the element in row 3, column 0 of the matrix
     * @param m31 the element in row 3, column 1 of the matrix
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @param dest will hold the result
     * @return dest
     */
    public Float4x2 lerp(float m00, float m01, float m10, float m11, float m20, float m21, float m30, float m31, float t, @Mutated Float4x2 dest) {
        VectorSpecies<Float> _COL_SPECIES = COL_SPECIES;
        if (SimdMath.USE_FMA) {
            float[] sd = this.data;
            float[] dd = ((Float4x2Impl) dest).data;
            var _sv0 = FloatVector.broadcast(_COL_SPECIES, t);
            var _sv1 = FloatVector.fromArray(_COL_SPECIES, sd, 0);
            var _sv2 = FloatVector.fromArray(_COL_SPECIES, sd, 4);
            _sv0.fma(FloatVector.zero(_COL_SPECIES).withLane(0, m00).withLane(1, m10).withLane(2, m20).withLane(3, m30).sub(_sv1), _sv1).intoArray(dd, 0);
            _sv0.fma(FloatVector.zero(_COL_SPECIES).withLane(0, m01).withLane(1, m11).withLane(2, m21).withLane(3, m31).sub(_sv2), _sv2).intoArray(dd, 4);
            ((Float4x2Impl) dest).properties = 0;
            return dest;
        }
        float[] sd = this.data;
        float[] dd = ((Float4x2Impl) dest).data;
        var _sv0 = FloatVector.broadcast(_COL_SPECIES, t);
        var _sv1 = FloatVector.fromArray(_COL_SPECIES, sd, 0);
        var _sv2 = FloatVector.fromArray(_COL_SPECIES, sd, 4);
        _sv0.mul(FloatVector.zero(_COL_SPECIES).withLane(0, m00).withLane(1, m10).withLane(2, m20).withLane(3, m30).sub(_sv1)).add(_sv1).intoArray(dd, 0);
        _sv0.mul(FloatVector.zero(_COL_SPECIES).withLane(0, m01).withLane(1, m11).withLane(2, m21).withLane(3, m31).sub(_sv2)).add(_sv2).intoArray(dd, 4);
        ((Float4x2Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Linearly interpolate between this matrix and ({@code m00}, {@code m01}, {@code m10},
     * {@code m11}, {@code m20}, {@code m21}, {@code m30}, {@code m31}) using the interpolation
     * factor {@code t} and store the result in {@code dest}.
     * <p>
     * The interpolation starts at this matrix (interpolation factor {@code 0}) and ends at
     * ({@code m00}, {@code m01}, {@code m10}, {@code m11}, {@code m20}, {@code m21}, {@code m30},
     * {@code m31}) (interpolation factor {@code 1}). Each linearly interpolated component is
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
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m20 the element in row 2, column 0 of the matrix
     * @param m21 the element in row 2, column 1 of the matrix
     * @param m30 the element in row 3, column 0 of the matrix
     * @param m31 the element in row 3, column 1 of the matrix
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @param dest will hold the result
     * @return dest
     */
    public Double4x2 lerp(float m00, float m01, float m10, float m11, float m20, float m21, float m30, float m31, float t, @Mutated Double4x2 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return lerp_mulAdd(m00, m01, m10, m11, m20, m21, m30, m31, t, dest);
        float[] sd = this.data;
        double[] dd = ((Double4x2Impl) dest).data;
        dd[0] = java.lang.Math.fma(t, m00 - sd[0], sd[0]);
        dd[1] = java.lang.Math.fma(t, m10 - sd[1], sd[1]);
        dd[2] = java.lang.Math.fma(t, m20 - sd[2], sd[2]);
        dd[3] = java.lang.Math.fma(t, m30 - sd[3], sd[3]);
        dd[4] = java.lang.Math.fma(t, m01 - sd[4], sd[4]);
        dd[5] = java.lang.Math.fma(t, m11 - sd[5], sd[5]);
        dd[6] = java.lang.Math.fma(t, m21 - sd[6], sd[6]);
        dd[7] = java.lang.Math.fma(t, m31 - sd[7], sd[7]);
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    /** {@code lerp} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double4x2 lerp_mulAdd(float m00, float m01, float m10, float m11, float m20, float m21, float m30, float m31, float t, @Mutated Double4x2 dest) {
        float[] sd = this.data;
        double[] dd = ((Double4x2Impl) dest).data;
        dd[0] = ((t) * (m00 - sd[0]) + (sd[0]));
        dd[1] = ((t) * (m10 - sd[1]) + (sd[1]));
        dd[2] = ((t) * (m20 - sd[2]) + (sd[2]));
        dd[3] = ((t) * (m30 - sd[3]) + (sd[3]));
        dd[4] = ((t) * (m01 - sd[4]) + (sd[4]));
        dd[5] = ((t) * (m11 - sd[5]) + (sd[5]));
        dd[6] = ((t) * (m21 - sd[6]) + (sd[6]));
        dd[7] = ((t) * (m31 - sd[7]) + (sd[7]));
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Float4x2 mul_identity(Float2x2R right, @Mutated Float4x2 dest) {
        if (SimdMath.USE_FMA) return mul_identity_fma(right, dest);
        return mul_identity_mulAdd(right, dest);
    }

    private Float4x2 mul_identity_fma(Float2x2R right, @Mutated Float4x2 dest) {
        float[] sd = this.data;
        float[] rightData = ((Float2x2Impl) right).data;
        float[] dd = ((Float4x2Impl) dest).data;
        VectorSpecies<Float> _COL_SPECIES = COL_SPECIES;
        var _sv0 = FloatVector.fromArray(_COL_SPECIES, sd, 0);
        var _sv1 = FloatVector.fromArray(_COL_SPECIES, sd, 4);
        var _col1 = FloatVector.broadcast(_COL_SPECIES, rightData[2]).fma(_sv0, FloatVector.broadcast(_COL_SPECIES, rightData[3]).mul(_sv1));
        FloatVector.broadcast(_COL_SPECIES, rightData[0]).fma(_sv0, FloatVector.broadcast(_COL_SPECIES, rightData[1]).mul(_sv1)).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Float4x2Impl) dest).properties = (((Float2x2Impl) right).properties & Joml.UNIQUE_IDENTITY) != 0 ? Joml.BIT_IDENTITY : 0;
        return dest;
    }

    private Float4x2 mul_identity_mulAdd(Float2x2R right, @Mutated Float4x2 dest) {
        float[] sd = this.data;
        float[] rightData = ((Float2x2Impl) right).data;
        float[] dd = ((Float4x2Impl) dest).data;
        VectorSpecies<Float> _COL_SPECIES = COL_SPECIES;
        var _sv0 = FloatVector.fromArray(_COL_SPECIES, sd, 0);
        var _sv1 = FloatVector.fromArray(_COL_SPECIES, sd, 4);
        var _col1 = FloatVector.broadcast(_COL_SPECIES, rightData[2]).mul(_sv0).add(FloatVector.broadcast(_COL_SPECIES, rightData[3]).mul(_sv1));
        FloatVector.broadcast(_COL_SPECIES, rightData[0]).mul(_sv0).add(FloatVector.broadcast(_COL_SPECIES, rightData[1]).mul(_sv1)).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Float4x2Impl) dest).properties = (((Float2x2Impl) right).properties & Joml.UNIQUE_IDENTITY) != 0 ? Joml.BIT_IDENTITY : 0;
        return dest;
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Float4x2 mul_general(Float2x2R right, @Mutated Float4x2 dest) {
        if (SimdMath.USE_FMA) return mul_general_fma(right, dest);
        return mul_general_mulAdd(right, dest);
    }

    private Float4x2 mul_general_fma(Float2x2R right, @Mutated Float4x2 dest) {
        float[] sd = this.data;
        float[] rightData = ((Float2x2Impl) right).data;
        float[] dd = ((Float4x2Impl) dest).data;
        VectorSpecies<Float> _COL_SPECIES = COL_SPECIES;
        var _sv0 = FloatVector.fromArray(_COL_SPECIES, sd, 0);
        var _sv1 = FloatVector.fromArray(_COL_SPECIES, sd, 4);
        var _col1 = FloatVector.broadcast(_COL_SPECIES, rightData[2]).fma(_sv0, FloatVector.broadcast(_COL_SPECIES, rightData[3]).mul(_sv1));
        FloatVector.broadcast(_COL_SPECIES, rightData[0]).fma(_sv0, FloatVector.broadcast(_COL_SPECIES, rightData[1]).mul(_sv1)).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Float4x2Impl) dest).properties = 0;
        return dest;
    }

    private Float4x2 mul_general_mulAdd(Float2x2R right, @Mutated Float4x2 dest) {
        float[] sd = this.data;
        float[] rightData = ((Float2x2Impl) right).data;
        float[] dd = ((Float4x2Impl) dest).data;
        VectorSpecies<Float> _COL_SPECIES = COL_SPECIES;
        var _sv0 = FloatVector.fromArray(_COL_SPECIES, sd, 0);
        var _sv1 = FloatVector.fromArray(_COL_SPECIES, sd, 4);
        var _col1 = FloatVector.broadcast(_COL_SPECIES, rightData[2]).mul(_sv0).add(FloatVector.broadcast(_COL_SPECIES, rightData[3]).mul(_sv1));
        FloatVector.broadcast(_COL_SPECIES, rightData[0]).mul(_sv0).add(FloatVector.broadcast(_COL_SPECIES, rightData[1]).mul(_sv1)).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Float4x2Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Multiply this matrix by {@code right} and store the result in {@code dest}.
     * <p>
     * If {@code M} is {@code this} matrix and {@code R} the operand, then the new matrix will be
     * {@code M * R}. So when transforming a vector {@code v} with the new matrix by using
     * {@code M * R * v}, the transformation of the operand will be applied first.
     * <p>
     * This is the plain 4x2 * 2x2 matrix product: the inner dimensions meet, no operand is
     * extended.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param right the right operand
     * @param dest will hold the result
     * @return dest
     */
    public Float4x2 mul(Float2x2R right, @Mutated Float4x2 dest) {
        if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) {
            if (SimdMath.USE_FMA) return mul_identity_fma(right, dest);
            return mul_identity_mulAdd(right, dest);
        }
        if (SimdMath.USE_FMA) return mul_general_fma(right, dest);
        return mul_general_mulAdd(right, dest);
    }

    /**
     * Multiply this matrix by {@code right}.
     * <p>
     * If {@code M} is {@code this} matrix and {@code R} the operand, then the new matrix will be
     * {@code M * R}. So when transforming a vector {@code v} with the new matrix by using
     * {@code M * R * v}, the transformation of the operand will be applied first.
     * <p>
     * This is the plain 4x2 * 2x2 matrix product: the inner dimensions meet, no operand is
     * extended.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param right the right operand
     * @return this (a new instance when {@code Joml.RETURN_NEW} is enabled)
     */
    @Mutated public Float4x2 mul(Float2x2R right) {
        if (Joml.RETURN_NEW) return mul(right, Joml.float4x2());
        if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) return mul_identity(right, this);
        return mul_general(right, this);
    }

    /**
     * Multiply this matrix by {@code right} and store the result in {@code dest}.
     * <p>
     * If {@code M} is {@code this} matrix and {@code R} the operand, then the new matrix will be
     * {@code M * R}. So when transforming a vector {@code v} with the new matrix by using
     * {@code M * R * v}, the transformation of the operand will be applied first.
     * <p>
     * This is the plain 4x2 * 2x2 matrix product: the inner dimensions meet, no operand is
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
    public Double4x2 mul(Float2x2R right, @Mutated Double4x2 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return mul_mulAdd(right, dest);
        float[] sd = this.data;
        float[] rightData = ((Float2x2Impl) right).data;
        double[] dd = ((Double4x2Impl) dest).data;
        dd[0] = java.lang.Math.fma(rightData[0], sd[0], rightData[1] * sd[4]);
        dd[1] = java.lang.Math.fma(rightData[0], sd[1], rightData[1] * sd[5]);
        dd[2] = java.lang.Math.fma(rightData[0], sd[2], rightData[1] * sd[6]);
        dd[3] = java.lang.Math.fma(rightData[0], sd[3], rightData[1] * sd[7]);
        dd[4] = java.lang.Math.fma(rightData[2], sd[0], rightData[3] * sd[4]);
        dd[5] = java.lang.Math.fma(rightData[2], sd[1], rightData[3] * sd[5]);
        dd[6] = java.lang.Math.fma(rightData[2], sd[2], rightData[3] * sd[6]);
        dd[7] = java.lang.Math.fma(rightData[2], sd[3], rightData[3] * sd[7]);
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    /** {@code mul} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double4x2 mul_mulAdd(Float2x2R right, @Mutated Double4x2 dest) {
        float[] sd = this.data;
        float[] rightData = ((Float2x2Impl) right).data;
        double[] dd = ((Double4x2Impl) dest).data;
        dd[0] = ((rightData[0]) * (sd[0]) + (rightData[1] * sd[4]));
        dd[1] = ((rightData[0]) * (sd[1]) + (rightData[1] * sd[5]));
        dd[2] = ((rightData[0]) * (sd[2]) + (rightData[1] * sd[6]));
        dd[3] = ((rightData[0]) * (sd[3]) + (rightData[1] * sd[7]));
        dd[4] = ((rightData[2]) * (sd[0]) + (rightData[3] * sd[4]));
        dd[5] = ((rightData[2]) * (sd[1]) + (rightData[3] * sd[5]));
        dd[6] = ((rightData[2]) * (sd[2]) + (rightData[3] * sd[6]));
        dd[7] = ((rightData[2]) * (sd[3]) + (rightData[3] * sd[7]));
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Float4x2 preMul_identity(Float4x4R other, @Mutated Float4x2 dest) {
        float[] otherData = ((Float4x4Impl) other).data;
        float[] dd = ((Float4x2Impl) dest).data;
        var _col1 = FloatVector.fromArray(COL_SPECIES, otherData, 4);
        FloatVector.fromArray(COL_SPECIES, otherData, 0).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Float4x2Impl) dest).properties = (((Float4x4Impl) other).properties & Joml.UNIQUE_IDENTITY) != 0 ? Joml.BIT_IDENTITY : 0;
        return dest;
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Float4x2 preMul_general(Float4x4R other, @Mutated Float4x2 dest) {
        if (SimdMath.USE_FMA) return preMul_general_fma(other, dest);
        return preMul_general_mulAdd(other, dest);
    }

    private Float4x2 preMul_general_fma(Float4x4R other, @Mutated Float4x2 dest) {
        float[] sd = this.data;
        float[] otherData = ((Float4x4Impl) other).data;
        float[] dd = ((Float4x2Impl) dest).data;
        VectorSpecies<Float> _COL_SPECIES = COL_SPECIES;
        var _sv0 = FloatVector.fromArray(_COL_SPECIES, otherData, 12);
        var _sv1 = FloatVector.fromArray(_COL_SPECIES, otherData, 8);
        var _sv2 = FloatVector.fromArray(_COL_SPECIES, otherData, 0);
        var _sv3 = FloatVector.fromArray(_COL_SPECIES, otherData, 4);
        var _col1 = _sv0.fma(FloatVector.broadcast(_COL_SPECIES, sd[7]), _sv1.fma(FloatVector.broadcast(_COL_SPECIES, sd[6]), _sv2.fma(FloatVector.broadcast(_COL_SPECIES, sd[4]), _sv3.mul(FloatVector.broadcast(_COL_SPECIES, sd[5])))));
        _sv0.fma(FloatVector.broadcast(_COL_SPECIES, sd[3]), _sv1.fma(FloatVector.broadcast(_COL_SPECIES, sd[2]), _sv2.fma(FloatVector.broadcast(_COL_SPECIES, sd[0]), _sv3.mul(FloatVector.broadcast(_COL_SPECIES, sd[1]))))).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Float4x2Impl) dest).properties = 0;
        return dest;
    }

    private Float4x2 preMul_general_mulAdd(Float4x4R other, @Mutated Float4x2 dest) {
        float[] sd = this.data;
        float[] otherData = ((Float4x4Impl) other).data;
        float[] dd = ((Float4x2Impl) dest).data;
        VectorSpecies<Float> _COL_SPECIES = COL_SPECIES;
        var _sv0 = FloatVector.fromArray(_COL_SPECIES, otherData, 12);
        var _sv1 = FloatVector.fromArray(_COL_SPECIES, otherData, 8);
        var _sv2 = FloatVector.fromArray(_COL_SPECIES, otherData, 0);
        var _sv3 = FloatVector.fromArray(_COL_SPECIES, otherData, 4);
        var _col1 = _sv0.mul(FloatVector.broadcast(_COL_SPECIES, sd[7])).add(_sv1.mul(FloatVector.broadcast(_COL_SPECIES, sd[6])).add(_sv2.mul(FloatVector.broadcast(_COL_SPECIES, sd[4])).add(_sv3.mul(FloatVector.broadcast(_COL_SPECIES, sd[5])))));
        _sv0.mul(FloatVector.broadcast(_COL_SPECIES, sd[3])).add(_sv1.mul(FloatVector.broadcast(_COL_SPECIES, sd[2])).add(_sv2.mul(FloatVector.broadcast(_COL_SPECIES, sd[0])).add(_sv3.mul(FloatVector.broadcast(_COL_SPECIES, sd[1]))))).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Float4x2Impl) dest).properties = 0;
        return dest;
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
    public Float4x2 preMul(Float4x4R other, @Mutated Float4x2 dest) {
        if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) return preMul_identity(other, dest);
        if (SimdMath.USE_FMA) return preMul_general_fma(other, dest);
        return preMul_general_mulAdd(other, dest);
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
    @Mutated public Float4x2 preMul(Float4x4R other) {
        if (Joml.RETURN_NEW) return preMul(other, Joml.float4x2());
        if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) return preMul_identity(other, this);
        return preMul_general(other, this);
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
    public Double4x2 preMul(Float4x4R other, @Mutated Double4x2 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return preMul_mulAdd(other, dest);
        float[] sd = this.data;
        float[] otherData = ((Float4x4Impl) other).data;
        double[] dd = ((Double4x2Impl) dest).data;
        dd[0] = java.lang.Math.fma(otherData[12], sd[3], java.lang.Math.fma(otherData[8], sd[2], java.lang.Math.fma(otherData[0], sd[0], otherData[4] * sd[1])));
        dd[1] = java.lang.Math.fma(otherData[13], sd[3], java.lang.Math.fma(otherData[9], sd[2], java.lang.Math.fma(otherData[1], sd[0], otherData[5] * sd[1])));
        dd[2] = java.lang.Math.fma(otherData[14], sd[3], java.lang.Math.fma(otherData[10], sd[2], java.lang.Math.fma(otherData[2], sd[0], otherData[6] * sd[1])));
        dd[3] = java.lang.Math.fma(otherData[15], sd[3], java.lang.Math.fma(otherData[11], sd[2], java.lang.Math.fma(otherData[3], sd[0], otherData[7] * sd[1])));
        dd[4] = java.lang.Math.fma(otherData[12], sd[7], java.lang.Math.fma(otherData[8], sd[6], java.lang.Math.fma(otherData[0], sd[4], otherData[4] * sd[5])));
        return preMul_sd163df3b_1_fma(dest, sd, otherData, dd);
    }

    /** {@code preMul} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double4x2 preMul_mulAdd(Float4x4R other, @Mutated Double4x2 dest) {
        float[] sd = this.data;
        float[] otherData = ((Float4x4Impl) other).data;
        double[] dd = ((Double4x2Impl) dest).data;
        dd[0] = ((otherData[12]) * (sd[3]) + (((otherData[8]) * (sd[2]) + (((otherData[0]) * (sd[0]) + (otherData[4] * sd[1]))))));
        dd[1] = ((otherData[13]) * (sd[3]) + (((otherData[9]) * (sd[2]) + (((otherData[1]) * (sd[0]) + (otherData[5] * sd[1]))))));
        dd[2] = ((otherData[14]) * (sd[3]) + (((otherData[10]) * (sd[2]) + (((otherData[2]) * (sd[0]) + (otherData[6] * sd[1]))))));
        dd[3] = ((otherData[15]) * (sd[3]) + (((otherData[11]) * (sd[2]) + (((otherData[3]) * (sd[0]) + (otherData[7] * sd[1]))))));
        dd[4] = ((otherData[12]) * (sd[7]) + (((otherData[8]) * (sd[6]) + (((otherData[0]) * (sd[4]) + (otherData[4] * sd[5]))))));
        return preMul_sd163df3b_1_mulAdd(dest, sd, otherData, dd);
    }

    /** Piece 2 of {@code preMul}, split to fit the inline budget; reached only through it. */
    private Double4x2 preMul_sd163df3b_1_fma(Double4x2 dest, float[] sd, float[] otherData, double[] dd) {
        dd[5] = java.lang.Math.fma(otherData[13], sd[7], java.lang.Math.fma(otherData[9], sd[6], java.lang.Math.fma(otherData[1], sd[4], otherData[5] * sd[5])));
        dd[6] = java.lang.Math.fma(otherData[14], sd[7], java.lang.Math.fma(otherData[10], sd[6], java.lang.Math.fma(otherData[2], sd[4], otherData[6] * sd[5])));
        dd[7] = java.lang.Math.fma(otherData[15], sd[7], java.lang.Math.fma(otherData[11], sd[6], java.lang.Math.fma(otherData[3], sd[4], otherData[7] * sd[5])));
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    /** Piece 2 of {@code preMul}, split to fit the inline budget; reached only through it. */
    private Double4x2 preMul_sd163df3b_1_mulAdd(Double4x2 dest, float[] sd, float[] otherData, double[] dd) {
        dd[5] = ((otherData[13]) * (sd[7]) + (((otherData[9]) * (sd[6]) + (((otherData[1]) * (sd[4]) + (otherData[5] * sd[5]))))));
        dd[6] = ((otherData[14]) * (sd[7]) + (((otherData[10]) * (sd[6]) + (((otherData[2]) * (sd[4]) + (otherData[6] * sd[5]))))));
        dd[7] = ((otherData[15]) * (sd[7]) + (((otherData[11]) * (sd[6]) + (((otherData[3]) * (sd[4]) + (otherData[7] * sd[5]))))));
        ((Double4x2Impl) dest).properties = 0;
        return dest;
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
    public Float4x2 addScaled(Float4x2R other, float weight, @Mutated Float4x2 dest) {
        if (SimdMath.USE_FMA) return addScaled_fma(other, weight, dest);
        return addScaled_mulAdd(other, weight, dest);
    }

    private Float4x2 addScaled_fma(Float4x2R other, float weight, @Mutated Float4x2 dest) {
        float[] sd = this.data;
        float[] otherData = ((Float4x2Impl) other).data;
        float[] dd = ((Float4x2Impl) dest).data;
        var _sv0 = FloatVector.broadcast(COL_SPECIES, weight);
        var _col1 = _sv0.fma(FloatVector.fromArray(COL_SPECIES, otherData, 4), FloatVector.fromArray(COL_SPECIES, sd, 4));
        _sv0.fma(FloatVector.fromArray(COL_SPECIES, otherData, 0), FloatVector.fromArray(COL_SPECIES, sd, 0)).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Float4x2Impl) dest).properties = 0;
        return dest;
    }

    private Float4x2 addScaled_mulAdd(Float4x2R other, float weight, @Mutated Float4x2 dest) {
        float[] sd = this.data;
        float[] otherData = ((Float4x2Impl) other).data;
        float[] dd = ((Float4x2Impl) dest).data;
        var _sv0 = FloatVector.broadcast(COL_SPECIES, weight);
        var _col1 = _sv0.mul(FloatVector.fromArray(COL_SPECIES, otherData, 4)).add(FloatVector.fromArray(COL_SPECIES, sd, 4));
        _sv0.mul(FloatVector.fromArray(COL_SPECIES, otherData, 0)).add(FloatVector.fromArray(COL_SPECIES, sd, 0)).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Float4x2Impl) dest).properties = 0;
        return dest;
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
    public Double4x2 addScaled(Float4x2R other, float weight, @Mutated Double4x2 dest) {
        float[] otherData = ((Float4x2Impl) other).data;
        float m00 = otherData[0];
        float m01 = otherData[4];
        float m10 = otherData[1];
        float m11 = otherData[5];
        float m20 = otherData[2];
        float m21 = otherData[6];
        float m30 = otherData[3];
        float m31 = otherData[7];
        if (!org.joml2.internal.FmaSwitch.ON) return addScaled_mulAdd(m00, m01, m10, m11, m20, m21, m30, m31, weight, dest);
        float[] sd = this.data;
        double[] dd = ((Double4x2Impl) dest).data;
        dd[0] = java.lang.Math.fma(weight, m00, sd[0]);
        dd[1] = java.lang.Math.fma(weight, m10, sd[1]);
        dd[2] = java.lang.Math.fma(weight, m20, sd[2]);
        dd[3] = java.lang.Math.fma(weight, m30, sd[3]);
        dd[4] = java.lang.Math.fma(weight, m01, sd[4]);
        dd[5] = java.lang.Math.fma(weight, m11, sd[5]);
        dd[6] = java.lang.Math.fma(weight, m21, sd[6]);
        dd[7] = java.lang.Math.fma(weight, m31, sd[7]);
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Add ({@code m00}, {@code m01}, {@code m10}, {@code m11}, {@code m20}, {@code m21},
     * {@code m30}, {@code m31}) scaled by {@code weight} to this matrix and store the result in
     * {@code dest}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m20 the element in row 2, column 0 of the matrix
     * @param m21 the element in row 2, column 1 of the matrix
     * @param m30 the element in row 3, column 0 of the matrix
     * @param m31 the element in row 3, column 1 of the matrix
     * @param weight the factor to scale ({@code m00}, {@code m01}, {@code m10}, {@code m11},
     *        {@code m20}, {@code m21}, {@code m30}, {@code m31}) by before adding
     * @param dest will hold the result
     * @return dest
     */
    public Float4x2 addScaled(float m00, float m01, float m10, float m11, float m20, float m21, float m30, float m31, float weight, @Mutated Float4x2 dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            float[] sd = this.data;
            float[] dd = ((Float4x2Impl) dest).data;
            dd[0] = java.lang.Math.fma(weight, m00, sd[0]);
            dd[1] = java.lang.Math.fma(weight, m10, sd[1]);
            dd[2] = java.lang.Math.fma(weight, m20, sd[2]);
            dd[3] = java.lang.Math.fma(weight, m30, sd[3]);
            dd[4] = java.lang.Math.fma(weight, m01, sd[4]);
            dd[5] = java.lang.Math.fma(weight, m11, sd[5]);
            dd[6] = java.lang.Math.fma(weight, m21, sd[6]);
            dd[7] = java.lang.Math.fma(weight, m31, sd[7]);
            ((Float4x2Impl) dest).properties = 0;
            return dest;
        } else {
            float[] sd = this.data;
            float[] dd = ((Float4x2Impl) dest).data;
            dd[0] = ((weight) * (m00) + (sd[0]));
            dd[1] = ((weight) * (m10) + (sd[1]));
            dd[2] = ((weight) * (m20) + (sd[2]));
            dd[3] = ((weight) * (m30) + (sd[3]));
            dd[4] = ((weight) * (m01) + (sd[4]));
            dd[5] = ((weight) * (m11) + (sd[5]));
            dd[6] = ((weight) * (m21) + (sd[6]));
            dd[7] = ((weight) * (m31) + (sd[7]));
            ((Float4x2Impl) dest).properties = 0;
            return dest;
        }
    }

    /**
     * Add ({@code m00}, {@code m01}, {@code m10}, {@code m11}, {@code m20}, {@code m21},
     * {@code m30}, {@code m31}) scaled by {@code weight} to this matrix and store the result in
     * {@code dest}.
     * <p>
     * The computation is performed at {@code float} precision; each result component is widened to
     * {@code double} only when stored.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m20 the element in row 2, column 0 of the matrix
     * @param m21 the element in row 2, column 1 of the matrix
     * @param m30 the element in row 3, column 0 of the matrix
     * @param m31 the element in row 3, column 1 of the matrix
     * @param weight the factor to scale ({@code m00}, {@code m01}, {@code m10}, {@code m11},
     *        {@code m20}, {@code m21}, {@code m30}, {@code m31}) by before adding
     * @param dest will hold the result
     * @return dest
     */
    public Double4x2 addScaled(float m00, float m01, float m10, float m11, float m20, float m21, float m30, float m31, float weight, @Mutated Double4x2 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return addScaled_mulAdd(m00, m01, m10, m11, m20, m21, m30, m31, weight, dest);
        float[] sd = this.data;
        double[] dd = ((Double4x2Impl) dest).data;
        dd[0] = java.lang.Math.fma(weight, m00, sd[0]);
        dd[1] = java.lang.Math.fma(weight, m10, sd[1]);
        dd[2] = java.lang.Math.fma(weight, m20, sd[2]);
        dd[3] = java.lang.Math.fma(weight, m30, sd[3]);
        dd[4] = java.lang.Math.fma(weight, m01, sd[4]);
        dd[5] = java.lang.Math.fma(weight, m11, sd[5]);
        dd[6] = java.lang.Math.fma(weight, m21, sd[6]);
        dd[7] = java.lang.Math.fma(weight, m31, sd[7]);
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    /** {@code addScaled} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double4x2 addScaled_mulAdd(float m00, float m01, float m10, float m11, float m20, float m21, float m30, float m31, float weight, @Mutated Double4x2 dest) {
        float[] sd = this.data;
        double[] dd = ((Double4x2Impl) dest).data;
        dd[0] = ((weight) * (m00) + (sd[0]));
        dd[1] = ((weight) * (m10) + (sd[1]));
        dd[2] = ((weight) * (m20) + (sd[2]));
        dd[3] = ((weight) * (m30) + (sd[3]));
        dd[4] = ((weight) * (m01) + (sd[4]));
        dd[5] = ((weight) * (m11) + (sd[5]));
        dd[6] = ((weight) * (m21) + (sd[6]));
        dd[7] = ((weight) * (m31) + (sd[7]));
        ((Double4x2Impl) dest).properties = 0;
        return dest;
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
    public Float4 mul(Float2R v, @Mutated Float4 dest) {
        float[] vData = ((Float2Impl) v).data;
        float vX = vData[0];
        float vY = vData[1];
        if (SimdMath.USE_FMA) return mul_identity_fma(vX, vY, dest);
        return mul_identity_mulAdd(vX, vY, dest);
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
    public Double4 mul(Float2R v, @Mutated Double4 dest) {
        float[] vData = ((Float2Impl) v).data;
        float vX = vData[0];
        float vY = vData[1];
        if (org.joml2.internal.FmaSwitch.ON) {
            float[] sd = this.data;
            double[] dd = ((Double4Impl) dest).data;
            dd[0] = java.lang.Math.fma(sd[0], vX, sd[4] * vY);
            dd[1] = java.lang.Math.fma(sd[1], vX, sd[5] * vY);
            dd[2] = java.lang.Math.fma(sd[2], vX, sd[6] * vY);
            dd[3] = java.lang.Math.fma(sd[3], vX, sd[7] * vY);
            return dest;
        } else {
            float[] sd = this.data;
            double[] dd = ((Double4Impl) dest).data;
            dd[0] = ((sd[0]) * (vX) + (sd[4] * vY));
            dd[1] = ((sd[1]) * (vX) + (sd[5] * vY));
            dd[2] = ((sd[2]) * (vX) + (sd[6] * vY));
            dd[3] = ((sd[3]) * (vX) + (sd[7] * vY));
            return dest;
        }
    }

    private Float4 mul_identity_fma(float vX, float vY, @Mutated Float4 dest) {
        float[] sd = this.data;
        float[] dd = ((Float4Impl) dest).data;
        FloatVector.fromArray(COL_SPECIES, sd, 0).fma(FloatVector.broadcast(COL_SPECIES, vX), FloatVector.fromArray(COL_SPECIES, sd, 4).mul(FloatVector.broadcast(COL_SPECIES, vY))).intoArray(dd, 0);
        return dest;
    }

    private Float4 mul_identity_mulAdd(float vX, float vY, @Mutated Float4 dest) {
        float[] sd = this.data;
        float[] dd = ((Float4Impl) dest).data;
        FloatVector.fromArray(COL_SPECIES, sd, 0).mul(FloatVector.broadcast(COL_SPECIES, vX)).add(FloatVector.fromArray(COL_SPECIES, sd, 4).mul(FloatVector.broadcast(COL_SPECIES, vY))).intoArray(dd, 0);
        return dest;
    }

    /**
     * Multiply this matrix by the given vector, i.e. compute the matrix-vector product
     * {@code this * v}, and store the result in {@code dest}.
     * <p>
     * Valid input: the default range of the package documentation.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY)}
     * @param vY the {@code y} component of the vector {@code (vX, vY)}
     * @param dest will hold the result
     * @return dest
     */
    public Float4 mul(float vX, float vY, @Mutated Float4 dest) {
        if (SimdMath.USE_FMA) return mul_identity_fma(vX, vY, dest);
        return mul_identity_mulAdd(vX, vY, dest);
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
     * @param vX the {@code x} component of the vector {@code (vX, vY)}
     * @param vY the {@code y} component of the vector {@code (vX, vY)}
     * @param dest will hold the result
     * @return dest
     */
    public Double4 mul(float vX, float vY, @Mutated Double4 dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            float[] sd = this.data;
            double[] dd = ((Double4Impl) dest).data;
            dd[0] = java.lang.Math.fma(sd[0], vX, sd[4] * vY);
            dd[1] = java.lang.Math.fma(sd[1], vX, sd[5] * vY);
            dd[2] = java.lang.Math.fma(sd[2], vX, sd[6] * vY);
            dd[3] = java.lang.Math.fma(sd[3], vX, sd[7] * vY);
            return dest;
        } else {
            float[] sd = this.data;
            double[] dd = ((Double4Impl) dest).data;
            dd[0] = ((sd[0]) * (vX) + (sd[4] * vY));
            dd[1] = ((sd[1]) * (vX) + (sd[5] * vY));
            dd[2] = ((sd[2]) * (vX) + (sd[6] * vY));
            dd[3] = ((sd[3]) * (vX) + (sd[7] * vY));
            return dest;
        }
    }

    public float m00() { return data[0]; }
    public float m01() { return data[4]; }
    public float m10() { return data[1]; }
    public float m11() { return data[5]; }
    public float m20() { return data[2]; }
    public float m21() { return data[6]; }
    public float m30() { return data[3]; }
    public float m31() { return data[7]; }

    @Override public String toString() {
        return "Float4x2(\n    " + this.data[0] + ", " + this.data[4] + "\n    " + this.data[1] + ", " + this.data[5] + "\n    " + this.data[2] + ", " + this.data[6] + "\n    " + this.data[3] + ", " + this.data[7] + "\n)";
    }

    @Override public boolean equals(@org.jspecify.annotations.Nullable Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Float4x2Impl)) return false;
        Float4x2Impl o = (Float4x2Impl) obj;
        return java.util.Arrays.equals(data, o.data);
    }

    @Override public int hashCode() {
        return java.util.Arrays.hashCode(data);
    }

    @Override public boolean isFinite() {
        return Float.isFinite(data[0])
            && Float.isFinite(data[1])
            && Float.isFinite(data[2])
            && Float.isFinite(data[3])
            && Float.isFinite(data[4])
            && Float.isFinite(data[5])
            && Float.isFinite(data[6])
            && Float.isFinite(data[7]);
    }

    @Override public boolean isNaN() {
        return Float.isNaN(data[0])
            || Float.isNaN(data[1])
            || Float.isNaN(data[2])
            || Float.isNaN(data[3])
            || Float.isNaN(data[4])
            || Float.isNaN(data[5])
            || Float.isNaN(data[6])
            || Float.isNaN(data[7]);
    }

    @Override public boolean equalsEpsilon(Float4x2R other, float epsilon) {
        float[] otherData = ((Float4x2Impl) other).data;
        float[] sd = this.data;
        return java.lang.Math.abs(sd[0] - otherData[0]) <= epsilon
            && java.lang.Math.abs(sd[4] - otherData[4]) <= epsilon
            && java.lang.Math.abs(sd[1] - otherData[1]) <= epsilon
            && java.lang.Math.abs(sd[5] - otherData[5]) <= epsilon
            && java.lang.Math.abs(sd[2] - otherData[2]) <= epsilon
            && java.lang.Math.abs(sd[6] - otherData[6]) <= epsilon
            && java.lang.Math.abs(sd[3] - otherData[3]) <= epsilon
            && java.lang.Math.abs(sd[7] - otherData[7]) <= epsilon;
    }

    public float[] storeCM(@Mutated float[] dest, int offset) {
        float[] d = this.data;
        if (FloatVector.SPECIES_PREFERRED.length() >= 8) {
            FloatVector.fromArray(FloatVector.SPECIES_256, d, 0).intoArray(dest, offset);
        } else {
            FloatVector.fromArray(COL_SPECIES, d, 0).intoArray(dest, offset);
            FloatVector.fromArray(COL_SPECIES, d, 4).intoArray(dest, offset + 4);
        }
        return dest;
    }

    @Mutated public Float4x2 loadCM(float[] src, int offset) {
        float[] d = this.data;
        if (FloatVector.SPECIES_PREFERRED.length() >= 8) {
            FloatVector.fromArray(FloatVector.SPECIES_256, src, offset).intoArray(d, 0);
        } else {
            FloatVector.fromArray(COL_SPECIES, src, offset).intoArray(d, 0);
            FloatVector.fromArray(COL_SPECIES, src, offset + 4).intoArray(d, 4);
        }
        this.properties = determineProperties();
        return this;
    }

    public FloatBuffer storeCMAbsolute(int index, @Mutated FloatBuffer buf) {
        if (!buf.hasArray()) return StoreLoad.BB_OPS.storeCMAbsolute(this, index, buf);
        java.util.Objects.checkFromIndexSize(index, 8, buf.limit());
        float[] d = this.data;
        float[] arr = buf.array();
        int off = buf.arrayOffset() + index;
        if (FloatVector.SPECIES_PREFERRED.length() >= 8) {
            FloatVector.fromArray(FloatVector.SPECIES_256, d, 0).intoArray(arr, off);
        } else {
            FloatVector.fromArray(COL_SPECIES, d, 0).intoArray(arr, off);
            FloatVector.fromArray(COL_SPECIES, d, 4).intoArray(arr, off + 4);
        }
        return buf;
    }

    @Mutated public Float4x2 loadCMAbsolute(int index, FloatBuffer buf) {
        if (!buf.hasArray()) return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf);
        java.util.Objects.checkFromIndexSize(index, 8, buf.limit());
        float[] d = this.data;
        float[] arr = buf.array();
        int off = buf.arrayOffset() + index;
        if (FloatVector.SPECIES_PREFERRED.length() >= 8) {
            FloatVector.fromArray(FloatVector.SPECIES_256, arr, off).intoArray(d, 0);
        } else {
            FloatVector.fromArray(COL_SPECIES, arr, off).intoArray(d, 0);
            FloatVector.fromArray(COL_SPECIES, arr, off + 4).intoArray(d, 4);
        }
        this.properties = determineProperties();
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

    @Mutated public Float4x2 loadCM(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, buf.position(), buf);
    }

    @Mutated public Float4x2 loadCMAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf);
    }

    @Mutated public Float4x2 loadCMRelative(ByteBuffer buf) {
        if (buf.remaining() < 32) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMAbsolute(this, pos, buf);
        buf.position(pos + 32);
        return this;
    }

    public Float4x2 storeCMUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeCMUnsafe(this, address);
    }

    @Mutated public Float4x2 loadCMUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadCMUnsafe(this, address);
    }

    private boolean storeCMLanes(MemorySegment dest, long offset) {
        byte[] b = HeapSegments.laneBytes(dest, true);
        if (b == null) return false;
        int at = HeapSegments.index(dest, offset, 32);
        float[] d = this.data;
        if (FloatVector.SPECIES_PREFERRED.length() >= 8) {
            FloatVector.fromArray(FloatVector.SPECIES_256, d, 0).reinterpretAsBytes().intoArray(b, at);
        } else {
            FloatVector.fromArray(COL_SPECIES, d, 0).reinterpretAsBytes().intoArray(b, at);
            FloatVector.fromArray(COL_SPECIES, d, 4).reinterpretAsBytes().intoArray(b, at + 16);
        }
        return true;
    }

    public MemorySegment storeCM(long offset, @Mutated MemorySegment dest) {
        if (!dest.isNative() && storeCMLanes(dest, offset)) return dest;
        float[] d = this.data;
        if (FloatVector.SPECIES_PREFERRED.length() >= 8) {
            FloatVector.fromArray(FloatVector.SPECIES_256, d, 0).intoMemorySegment(dest, offset, ByteOrder.nativeOrder());
        } else {
            FloatVector.fromArray(COL_SPECIES, d, 0).intoMemorySegment(dest, offset, ByteOrder.nativeOrder());
            FloatVector.fromArray(COL_SPECIES, d, 4).intoMemorySegment(dest, offset + 16L, ByteOrder.nativeOrder());
        }
        return dest;
    }

    private boolean loadCMLanes(MemorySegment src, long offset) {
        byte[] b = HeapSegments.laneBytes(src, false);
        if (b == null) return false;
        int at = HeapSegments.index(src, offset, 32);
        float[] d = this.data;
        if (FloatVector.SPECIES_PREFERRED.length() >= 8) {
            ByteVector.fromArray(ByteVector.SPECIES_256, b, at).reinterpretAsFloats().intoArray(d, 0);
        } else {
            ByteVector.fromArray(ByteVector.SPECIES_128, b, at).reinterpretAsFloats().intoArray(d, 0);
            ByteVector.fromArray(ByteVector.SPECIES_128, b, at + 16).reinterpretAsFloats().intoArray(d, 4);
        }
        this.properties = determineProperties();
        return true;
    }

    @Mutated public Float4x2 loadCM(long offset, MemorySegment src) {
        if (!src.isNative() && loadCMLanes(src, offset)) return this;
        float[] d = this.data;
        if (FloatVector.SPECIES_PREFERRED.length() >= 8) {
            FloatVector.fromMemorySegment(FloatVector.SPECIES_256, src, offset, ByteOrder.nativeOrder()).intoArray(d, 0);
        } else {
            FloatVector.fromMemorySegment(COL_SPECIES, src, offset, ByteOrder.nativeOrder()).intoArray(d, 0);
            FloatVector.fromMemorySegment(COL_SPECIES, src, offset + 16L, ByteOrder.nativeOrder()).intoArray(d, 4);
        }
        this.properties = determineProperties();
        return this;
    }

    public double[] storeCM(@Mutated double[] dest, int offset) {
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

    @Mutated public Float4x2 loadCM(double[] src, int offset) {
        this.data[0] = (float) src[offset];
        this.data[1] = (float) src[offset + 1];
        this.data[2] = (float) src[offset + 2];
        this.data[3] = (float) src[offset + 3];
        this.data[4] = (float) src[offset + 4];
        this.data[5] = (float) src[offset + 5];
        this.data[6] = (float) src[offset + 6];
        this.data[7] = (float) src[offset + 7];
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

    @Mutated public Float4x2 loadCM(DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, buf.position(), buf);
    }

    @Mutated public Float4x2 loadCMAbsolute(int index, DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf);
    }

    @Mutated public Float4x2 loadCMRelative(DoubleBuffer buf) {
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

    @Mutated public Float4x2 loadCMDouble(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadCMDoubleAbsolute(this, buf.position(), buf);
    }

    @Mutated public Float4x2 loadCMDoubleAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadCMDoubleAbsolute(this, index, buf);
    }

    @Mutated public Float4x2 loadCMDoubleRelative(ByteBuffer buf) {
        if (buf.remaining() < 64) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMDoubleAbsolute(this, pos, buf);
        buf.position(pos + 64);
        return this;
    }

    public Float4x2 storeCMDoubleUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeCMDoubleUnsafe(this, address);
    }

    @Mutated public Float4x2 loadCMDoubleUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadCMDoubleUnsafe(this, address);
    }

    public MemorySegment storeCMDouble(@Mutated MemorySegment dest) { return StoreLoad.SEG_OPS.storeCMDouble(this, 0L, dest); }

    public MemorySegment storeCMDouble(long offset, @Mutated MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeCMDouble(this, offset, dest);
    }

    @Mutated public Float4x2 loadCMDouble(MemorySegment src) { return StoreLoad.SEG_OPS.loadCMDouble(this, 0L, src); }

    @Mutated public Float4x2 loadCMDouble(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.loadCMDouble(this, offset, src);
    }

    public float[] storeRM(@Mutated float[] dest, int offset) {
        if (dest == this.data) return storeRM_aliased(dest, offset);
        return storeRM_distinct(dest, offset);
    }

    private float[] storeRM_distinct(float[] dest, int offset) {
        dest[offset] = this.data[0];
        dest[offset + 1] = this.data[4];
        dest[offset + 2] = this.data[1];
        dest[offset + 3] = this.data[5];
        dest[offset + 4] = this.data[2];
        dest[offset + 5] = this.data[6];
        dest[offset + 6] = this.data[3];
        dest[offset + 7] = this.data[7];
        return dest;
    }

    private float[] storeRM_aliased(float[] dest, int offset) {
        float[] d = this.data;
        float t1 = d[1];
        float t2 = d[2];
        float t3 = d[3];
        float t4 = d[4];
        float t5 = d[5];
        float t6 = d[6];
        float t7 = d[7];
        dest[offset] = d[0];
        dest[offset + 1] = t4;
        dest[offset + 2] = t1;
        dest[offset + 3] = t5;
        dest[offset + 4] = t2;
        dest[offset + 5] = t6;
        dest[offset + 6] = t3;
        dest[offset + 7] = t7;
        return dest;
    }

    @Mutated public Float4x2 loadRM(float[] src, int offset) {
        if (src == this.data) return loadRM_aliased(src, offset);
        return loadRM_distinct(src, offset);
    }

    private Float4x2 loadRM_distinct(float[] src, int offset) {
        this.data[0] = src[offset];
        this.data[4] = src[offset + 1];
        this.data[1] = src[offset + 2];
        this.data[5] = src[offset + 3];
        this.data[2] = src[offset + 4];
        this.data[6] = src[offset + 5];
        this.data[3] = src[offset + 6];
        this.data[7] = src[offset + 7];
        this.properties = determineProperties();
        return this;
    }

    private Float4x2 loadRM_aliased(float[] src, int offset) {
        float t1 = src[offset + 1];
        float t2 = src[offset + 2];
        float t3 = src[offset + 3];
        float t4 = src[offset + 4];
        float t5 = src[offset + 5];
        float t6 = src[offset + 6];
        float t7 = src[offset + 7];
        float[] d = this.data;
        d[0] = src[offset];
        d[4] = t1;
        d[1] = t2;
        d[5] = t3;
        d[2] = t4;
        d[6] = t5;
        d[3] = t6;
        d[7] = t7;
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

    @Mutated public Float4x2 loadRM(FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, buf.position(), buf);
    }

    @Mutated public Float4x2 loadRMAbsolute(int index, FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, index, buf);
    }

    @Mutated public Float4x2 loadRMRelative(FloatBuffer buf) {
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

    @Mutated public Float4x2 loadRM(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, buf.position(), buf);
    }

    @Mutated public Float4x2 loadRMAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, index, buf);
    }

    @Mutated public Float4x2 loadRMRelative(ByteBuffer buf) {
        if (buf.remaining() < 32) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMAbsolute(this, pos, buf);
        buf.position(pos + 32);
        return this;
    }

    public Float4x2 storeRMUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeRMUnsafe(this, address);
    }

    @Mutated public Float4x2 loadRMUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadRMUnsafe(this, address);
    }

    public MemorySegment storeRM(@Mutated MemorySegment dest) { return StoreLoad.SEG_OPS.storeRM(this, 0L, dest); }

    public MemorySegment storeRM(long offset, @Mutated MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeRM(this, offset, dest);
    }

    @Mutated public Float4x2 loadRM(MemorySegment src) { return StoreLoad.SEG_OPS.loadRM(this, 0L, src); }

    @Mutated public Float4x2 loadRM(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.loadRM(this, offset, src);
    }

    public double[] storeRM(@Mutated double[] dest, int offset) {
        dest[offset] = this.data[0];
        dest[offset + 1] = this.data[4];
        dest[offset + 2] = this.data[1];
        dest[offset + 3] = this.data[5];
        dest[offset + 4] = this.data[2];
        dest[offset + 5] = this.data[6];
        dest[offset + 6] = this.data[3];
        dest[offset + 7] = this.data[7];
        return dest;
    }

    @Mutated public Float4x2 loadRM(double[] src, int offset) {
        this.data[0] = (float) src[offset];
        this.data[4] = (float) src[offset + 1];
        this.data[1] = (float) src[offset + 2];
        this.data[5] = (float) src[offset + 3];
        this.data[2] = (float) src[offset + 4];
        this.data[6] = (float) src[offset + 5];
        this.data[3] = (float) src[offset + 6];
        this.data[7] = (float) src[offset + 7];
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

    @Mutated public Float4x2 loadRM(DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, buf.position(), buf);
    }

    @Mutated public Float4x2 loadRMAbsolute(int index, DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, index, buf);
    }

    @Mutated public Float4x2 loadRMRelative(DoubleBuffer buf) {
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

    @Mutated public Float4x2 loadRMDouble(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadRMDoubleAbsolute(this, buf.position(), buf);
    }

    @Mutated public Float4x2 loadRMDoubleAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadRMDoubleAbsolute(this, index, buf);
    }

    @Mutated public Float4x2 loadRMDoubleRelative(ByteBuffer buf) {
        if (buf.remaining() < 64) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMDoubleAbsolute(this, pos, buf);
        buf.position(pos + 64);
        return this;
    }

    public Float4x2 storeRMDoubleUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeRMDoubleUnsafe(this, address);
    }

    @Mutated public Float4x2 loadRMDoubleUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadRMDoubleUnsafe(this, address);
    }

    public MemorySegment storeRMDouble(@Mutated MemorySegment dest) { return StoreLoad.SEG_OPS.storeRMDouble(this, 0L, dest); }

    public MemorySegment storeRMDouble(long offset, @Mutated MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeRMDouble(this, offset, dest);
    }

    @Mutated public Float4x2 loadRMDouble(MemorySegment src) { return StoreLoad.SEG_OPS.loadRMDouble(this, 0L, src); }

    @Mutated public Float4x2 loadRMDouble(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.loadRMDouble(this, offset, src);
    }

    public float[] storeCM(@Mutated float[] dest, int offset, int stride) {
        int _p1 = offset + stride;
        dest[offset] = this.data[0];
        dest[offset + 1] = this.data[1];
        dest[offset + 2] = this.data[2];
        dest[offset + 3] = this.data[3];
        dest[_p1] = this.data[4];
        dest[_p1 + 1] = this.data[5];
        dest[_p1 + 2] = this.data[6];
        dest[_p1 + 3] = this.data[7];
        return dest;
    }

    @Mutated public Float4x2 loadCM(float[] src, int offset, int stride) {
        int _p1 = offset + stride;
        this.data[0] = src[offset];
        this.data[1] = src[offset + 1];
        this.data[2] = src[offset + 2];
        this.data[3] = src[offset + 3];
        this.data[4] = src[_p1];
        this.data[5] = src[_p1 + 1];
        this.data[6] = src[_p1 + 2];
        this.data[7] = src[_p1 + 3];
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
        if (buf.remaining() < 2L * stride) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMAbsolute(this, pos, buf, stride);
        buf.position(pos + 2 * stride);
        return buf;
    }

    @Mutated public Float4x2 loadCM(FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Float4x2 loadCMAbsolute(int index, FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf, stride);
    }

    @Mutated public Float4x2 loadCMRelative(FloatBuffer buf, int stride) {
        if (buf.remaining() < 2L * stride) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMAbsolute(this, pos, buf, stride);
        buf.position(pos + 2 * stride);
        return this;
    }

    public ByteBuffer storeCM(@Mutated ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeCMAbsolute(this, buf.position(), buf, stride);
    }

    public ByteBuffer storeCMAbsolute(int index, @Mutated ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeCMAbsolute(this, index, buf, stride);
    }

    public ByteBuffer storeCMRelative(@Mutated ByteBuffer buf, int stride) {
        if (buf.remaining() < 2L * stride * 4) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMAbsolute(this, pos, buf, stride);
        buf.position(pos + 2 * stride * 4);
        return buf;
    }

    @Mutated public Float4x2 loadCM(ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Float4x2 loadCMAbsolute(int index, ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf, stride);
    }

    @Mutated public Float4x2 loadCMRelative(ByteBuffer buf, int stride) {
        if (buf.remaining() < 2L * stride * 4) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMAbsolute(this, pos, buf, stride);
        buf.position(pos + 2 * stride * 4);
        return this;
    }

    public Float4x2 storeCMUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.storeCMUnsafe(this, address, stride);
    }

    @Mutated public Float4x2 loadCMUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.loadCMUnsafe(this, address, stride);
    }

    public MemorySegment storeCM(@Mutated MemorySegment dest, int stride) { return StoreLoad.SEG_OPS.storeCM(this, 0L, dest, stride); }

    public MemorySegment storeCM(long offset, @Mutated MemorySegment dest, int stride) {
        return StoreLoad.SEG_OPS.storeCM(this, offset, dest, stride);
    }

    @Mutated public Float4x2 loadCM(MemorySegment src, int stride) { return StoreLoad.SEG_OPS.loadCM(this, 0L, src, stride); }

    @Mutated public Float4x2 loadCM(long offset, MemorySegment src, int stride) {
        return StoreLoad.SEG_OPS.loadCM(this, offset, src, stride);
    }

    public double[] storeCM(@Mutated double[] dest, int offset, int stride) {
        int _p1 = offset + stride;
        dest[offset] = this.data[0];
        dest[offset + 1] = this.data[1];
        dest[offset + 2] = this.data[2];
        dest[offset + 3] = this.data[3];
        dest[_p1] = this.data[4];
        dest[_p1 + 1] = this.data[5];
        dest[_p1 + 2] = this.data[6];
        dest[_p1 + 3] = this.data[7];
        return dest;
    }

    @Mutated public Float4x2 loadCM(double[] src, int offset, int stride) {
        int _p1 = offset + stride;
        this.data[0] = (float) src[offset];
        this.data[1] = (float) src[offset + 1];
        this.data[2] = (float) src[offset + 2];
        this.data[3] = (float) src[offset + 3];
        this.data[4] = (float) src[_p1];
        this.data[5] = (float) src[_p1 + 1];
        this.data[6] = (float) src[_p1 + 2];
        this.data[7] = (float) src[_p1 + 3];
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
        if (buf.remaining() < 2L * stride) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMAbsolute(this, pos, buf, stride);
        buf.position(pos + 2 * stride);
        return buf;
    }

    @Mutated public Float4x2 loadCM(DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Float4x2 loadCMAbsolute(int index, DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf, stride);
    }

    @Mutated public Float4x2 loadCMRelative(DoubleBuffer buf, int stride) {
        if (buf.remaining() < 2L * stride) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMAbsolute(this, pos, buf, stride);
        buf.position(pos + 2 * stride);
        return this;
    }

    public ByteBuffer storeCMDouble(@Mutated ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeCMDoubleAbsolute(this, buf.position(), buf, stride);
    }

    public ByteBuffer storeCMDoubleAbsolute(int index, @Mutated ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeCMDoubleAbsolute(this, index, buf, stride);
    }

    public ByteBuffer storeCMDoubleRelative(@Mutated ByteBuffer buf, int stride) {
        if (buf.remaining() < 2L * stride * 8) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMDoubleAbsolute(this, pos, buf, stride);
        buf.position(pos + 2 * stride * 8);
        return buf;
    }

    @Mutated public Float4x2 loadCMDouble(ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMDoubleAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Float4x2 loadCMDoubleAbsolute(int index, ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMDoubleAbsolute(this, index, buf, stride);
    }

    @Mutated public Float4x2 loadCMDoubleRelative(ByteBuffer buf, int stride) {
        if (buf.remaining() < 2L * stride * 8) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMDoubleAbsolute(this, pos, buf, stride);
        buf.position(pos + 2 * stride * 8);
        return this;
    }

    public Float4x2 storeCMDoubleUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.storeCMDoubleUnsafe(this, address, stride);
    }

    @Mutated public Float4x2 loadCMDoubleUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.loadCMDoubleUnsafe(this, address, stride);
    }

    public MemorySegment storeCMDouble(@Mutated MemorySegment dest, int stride) { return StoreLoad.SEG_OPS.storeCMDouble(this, 0L, dest, stride); }

    public MemorySegment storeCMDouble(long offset, @Mutated MemorySegment dest, int stride) {
        return StoreLoad.SEG_OPS.storeCMDouble(this, offset, dest, stride);
    }

    @Mutated public Float4x2 loadCMDouble(MemorySegment src, int stride) { return StoreLoad.SEG_OPS.loadCMDouble(this, 0L, src, stride); }

    @Mutated public Float4x2 loadCMDouble(long offset, MemorySegment src, int stride) {
        return StoreLoad.SEG_OPS.loadCMDouble(this, offset, src, stride);
    }

    public float[] storeRM(@Mutated float[] dest, int offset, int stride) {
        if (dest == this.data) return storeRM_aliased(dest, offset, stride);
        return storeRM_distinct(dest, offset, stride);
    }

    private float[] storeRM_distinct(float[] dest, int offset, int stride) {
        int _p1 = offset + stride;
        int _p2 = _p1 + stride;
        int _p3 = _p2 + stride;
        dest[offset] = this.data[0];
        dest[offset + 1] = this.data[4];
        dest[_p1] = this.data[1];
        dest[_p1 + 1] = this.data[5];
        dest[_p2] = this.data[2];
        dest[_p2 + 1] = this.data[6];
        dest[_p3] = this.data[3];
        dest[_p3 + 1] = this.data[7];
        return dest;
    }

    private float[] storeRM_aliased(float[] dest, int offset, int stride) {
        float[] d = this.data;
        float t1 = d[1];
        float t2 = d[2];
        float t3 = d[3];
        float t4 = d[4];
        float t5 = d[5];
        float t6 = d[6];
        float t7 = d[7];
        int _p1 = offset + stride;
        int _p2 = _p1 + stride;
        int _p3 = _p2 + stride;
        dest[offset] = d[0];
        dest[offset + 1] = t4;
        dest[_p1] = t1;
        dest[_p1 + 1] = t5;
        dest[_p2] = t2;
        dest[_p2 + 1] = t6;
        dest[_p3] = t3;
        dest[_p3 + 1] = t7;
        return dest;
    }

    @Mutated public Float4x2 loadRM(float[] src, int offset, int stride) {
        if (src == this.data) return loadRM_aliased(src, offset, stride);
        return loadRM_distinct(src, offset, stride);
    }

    private Float4x2 loadRM_distinct(float[] src, int offset, int stride) {
        int _p1 = offset + stride;
        int _p2 = _p1 + stride;
        int _p3 = _p2 + stride;
        this.data[0] = src[offset];
        this.data[4] = src[offset + 1];
        this.data[1] = src[_p1];
        this.data[5] = src[_p1 + 1];
        this.data[2] = src[_p2];
        this.data[6] = src[_p2 + 1];
        this.data[3] = src[_p3];
        this.data[7] = src[_p3 + 1];
        this.properties = determineProperties();
        return this;
    }

    private Float4x2 loadRM_aliased(float[] src, int offset, int stride) {
        int _p1 = offset + stride;
        int _p2 = _p1 + stride;
        int _p3 = _p2 + stride;
        float t1 = src[offset + 1];
        float t2 = src[_p1];
        float t3 = src[_p1 + 1];
        float t4 = src[_p2];
        float t5 = src[_p2 + 1];
        float t6 = src[_p3];
        float t7 = src[_p3 + 1];
        float[] d = this.data;
        d[0] = src[offset];
        d[4] = t1;
        d[1] = t2;
        d[5] = t3;
        d[2] = t4;
        d[6] = t5;
        d[3] = t6;
        d[7] = t7;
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

    @Mutated public Float4x2 loadRM(FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Float4x2 loadRMAbsolute(int index, FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, index, buf, stride);
    }

    @Mutated public Float4x2 loadRMRelative(FloatBuffer buf, int stride) {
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

    @Mutated public Float4x2 loadRM(ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Float4x2 loadRMAbsolute(int index, ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, index, buf, stride);
    }

    @Mutated public Float4x2 loadRMRelative(ByteBuffer buf, int stride) {
        if (buf.remaining() < 4L * stride * 4) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMAbsolute(this, pos, buf, stride);
        buf.position(pos + 4 * stride * 4);
        return this;
    }

    public Float4x2 storeRMUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.storeRMUnsafe(this, address, stride);
    }

    @Mutated public Float4x2 loadRMUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.loadRMUnsafe(this, address, stride);
    }

    public MemorySegment storeRM(@Mutated MemorySegment dest, int stride) { return StoreLoad.SEG_OPS.storeRM(this, 0L, dest, stride); }

    public MemorySegment storeRM(long offset, @Mutated MemorySegment dest, int stride) {
        return StoreLoad.SEG_OPS.storeRM(this, offset, dest, stride);
    }

    @Mutated public Float4x2 loadRM(MemorySegment src, int stride) { return StoreLoad.SEG_OPS.loadRM(this, 0L, src, stride); }

    @Mutated public Float4x2 loadRM(long offset, MemorySegment src, int stride) {
        return StoreLoad.SEG_OPS.loadRM(this, offset, src, stride);
    }

    public double[] storeRM(@Mutated double[] dest, int offset, int stride) {
        int _p1 = offset + stride;
        int _p2 = _p1 + stride;
        int _p3 = _p2 + stride;
        dest[offset] = this.data[0];
        dest[offset + 1] = this.data[4];
        dest[_p1] = this.data[1];
        dest[_p1 + 1] = this.data[5];
        dest[_p2] = this.data[2];
        dest[_p2 + 1] = this.data[6];
        dest[_p3] = this.data[3];
        dest[_p3 + 1] = this.data[7];
        return dest;
    }

    @Mutated public Float4x2 loadRM(double[] src, int offset, int stride) {
        int _p1 = offset + stride;
        int _p2 = _p1 + stride;
        int _p3 = _p2 + stride;
        this.data[0] = (float) src[offset];
        this.data[4] = (float) src[offset + 1];
        this.data[1] = (float) src[_p1];
        this.data[5] = (float) src[_p1 + 1];
        this.data[2] = (float) src[_p2];
        this.data[6] = (float) src[_p2 + 1];
        this.data[3] = (float) src[_p3];
        this.data[7] = (float) src[_p3 + 1];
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

    @Mutated public Float4x2 loadRM(DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Float4x2 loadRMAbsolute(int index, DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, index, buf, stride);
    }

    @Mutated public Float4x2 loadRMRelative(DoubleBuffer buf, int stride) {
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

    @Mutated public Float4x2 loadRMDouble(ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMDoubleAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Float4x2 loadRMDoubleAbsolute(int index, ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMDoubleAbsolute(this, index, buf, stride);
    }

    @Mutated public Float4x2 loadRMDoubleRelative(ByteBuffer buf, int stride) {
        if (buf.remaining() < 4L * stride * 8) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMDoubleAbsolute(this, pos, buf, stride);
        buf.position(pos + 4 * stride * 8);
        return this;
    }

    public Float4x2 storeRMDoubleUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.storeRMDoubleUnsafe(this, address, stride);
    }

    @Mutated public Float4x2 loadRMDoubleUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.loadRMDoubleUnsafe(this, address, stride);
    }

    public MemorySegment storeRMDouble(@Mutated MemorySegment dest, int stride) { return StoreLoad.SEG_OPS.storeRMDouble(this, 0L, dest, stride); }

    public MemorySegment storeRMDouble(long offset, @Mutated MemorySegment dest, int stride) {
        return StoreLoad.SEG_OPS.storeRMDouble(this, offset, dest, stride);
    }

    @Mutated public Float4x2 loadRMDouble(MemorySegment src, int stride) { return StoreLoad.SEG_OPS.loadRMDouble(this, 0L, src, stride); }

    @Mutated public Float4x2 loadRMDouble(long offset, MemorySegment src, int stride) {
        return StoreLoad.SEG_OPS.loadRMDouble(this, offset, src, stride);
    }

    private static final VectorSpecies<Float> COL_SPECIES = FloatVector.SPECIES_128;
    private static final float[] DATA_0 = new float[] {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f};
}
