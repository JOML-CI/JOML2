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
 * Generated implementation of {@link Float2x4} backed by a {@code float[]} array, with Vector API
 * SIMD kernels where profitable.
 * <p>
 * Not part of the public API - obtain instances through the {@link Joml} factory methods.
 */
public class Float2x4Impl implements Float2x4 {
    public float[] data;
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
        data = new float[8];
        data[0] = 1;
        data[5] = 1;
        properties = Joml.BIT_IDENTITY;
    }

    public Float2x4Impl(float m00, float m01, float m02, float m03, float m10, float m11, float m12, float m13) {
        float[] dd = this.data = new float[8];
        dd[0] = m00;
        dd[1] = m01;
        dd[2] = m02;
        dd[3] = m03;
        dd[4] = m10;
        dd[5] = m11;
        dd[6] = m12;
        dd[7] = m13;
        this.properties = determineProperties();
    }

    public Float2x4Impl(Float2x4R src) {
        Float2x4Impl s = (Float2x4Impl) src;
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
        if (this.data[0] != 1 || this.data[1] != 0 || this.data[2] != 0 || this.data[3] != 0 || this.data[4] != 0 || this.data[5] != 1 || this.data[6] != 0 || this.data[7] != 0) return 0;
        return 15;
    }

    /** {@return whether this matrix is known to be the identity} O(1) read of the cached property bits; conservative. */
    @Override public boolean isIdentity() { return (this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY; }

    /**
     * Private body of {@code getColumn}, specialized by runtime matrix properties; reached only
     * through the public {@code getColumn} dispatcher.
     */
    private Float2 getColumn_identity(int col, @Mutated Float2 dest) {
        float[] dd = ((Float2Impl) dest).data;
        float _idxSw0;
        float _idxSw1;
        switch (col) {
            case 0: _idxSw0 = 1.0f; _idxSw1 = 0.0f; break;
            case 1: _idxSw0 = 0.0f; _idxSw1 = 1.0f; break;
            case 2: _idxSw0 = 0.0f; _idxSw1 = 0.0f; break;
            case 3: _idxSw0 = 0.0f; _idxSw1 = 0.0f; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + col);
        }
        dd[0] = _idxSw0;
        dd[1] = _idxSw1;
        return dest;
    }

    /**
     * Private body of {@code getColumn}, specialized by runtime matrix properties; reached only
     * through the public {@code getColumn} dispatcher.
     */
    private Float2 getColumn_general(int col, @Mutated Float2 dest) {
        float[] sd = this.data;
        float[] dd = ((Float2Impl) dest).data;
        float _idxSw2;
        float _idxSw3;
        switch (col) {
            case 0: _idxSw2 = sd[0]; _idxSw3 = sd[4]; break;
            case 1: _idxSw2 = sd[1]; _idxSw3 = sd[5]; break;
            case 2: _idxSw2 = sd[2]; _idxSw3 = sd[6]; break;
            case 3: _idxSw2 = sd[3]; _idxSw3 = sd[7]; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + col);
        }
        dd[0] = _idxSw2;
        dd[1] = _idxSw3;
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
        float[] sd = this.data;
        double[] dd = ((Double2Impl) dest).data;
        float _idxSw4;
        float _idxSw5;
        switch (col) {
            case 0: _idxSw4 = sd[0]; _idxSw5 = sd[4]; break;
            case 1: _idxSw4 = sd[1]; _idxSw5 = sd[5]; break;
            case 2: _idxSw4 = sd[2]; _idxSw5 = sd[6]; break;
            case 3: _idxSw4 = sd[3]; _idxSw5 = sd[7]; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + col);
        }
        dd[0] = _idxSw4;
        dd[1] = _idxSw5;
        return dest;
    }

    /**
     * Private body of {@code getRow}, specialized by runtime matrix properties; reached only
     * through the public {@code getRow} dispatcher.
     */
    private Float4 getRow_identity(int row, @Mutated Float4 dest) {
        float[] dd = ((Float4Impl) dest).data;
        float _idxSw0;
        float _idxSw1;
        switch (row) {
            case 0: _idxSw0 = 1.0f; _idxSw1 = 0.0f; break;
            case 1: _idxSw0 = 0.0f; _idxSw1 = 1.0f; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + row);
        }
        dd[0] = _idxSw0;
        dd[1] = _idxSw1;
        dd[2] = 0.0f;
        dd[3] = 0.0f;
        return dest;
    }

    /**
     * Private body of {@code getRow}, specialized by runtime matrix properties; reached only
     * through the public {@code getRow} dispatcher.
     */
    private Float4 getRow_general(int row, @Mutated Float4 dest) {
        float[] sd = this.data;
        float[] dd = ((Float4Impl) dest).data;
        float _idxSw2;
        float _idxSw3;
        float _idxSw4;
        float _idxSw5;
        switch (row) {
            case 0: _idxSw2 = sd[0]; _idxSw3 = sd[1]; _idxSw4 = sd[2]; _idxSw5 = sd[3]; break;
            case 1: _idxSw2 = sd[4]; _idxSw3 = sd[5]; _idxSw4 = sd[6]; _idxSw5 = sd[7]; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + row);
        }
        dd[0] = _idxSw2;
        dd[1] = _idxSw3;
        dd[2] = _idxSw4;
        dd[3] = _idxSw5;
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
        float[] sd = this.data;
        double[] dd = ((Double4Impl) dest).data;
        float _idxSw6;
        float _idxSw7;
        float _idxSw8;
        float _idxSw9;
        switch (row) {
            case 0: _idxSw6 = sd[0]; _idxSw7 = sd[1]; _idxSw8 = sd[2]; _idxSw9 = sd[3]; break;
            case 1: _idxSw6 = sd[4]; _idxSw7 = sd[5]; _idxSw8 = sd[6]; _idxSw9 = sd[7]; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + row);
        }
        dd[0] = _idxSw6;
        dd[1] = _idxSw7;
        dd[2] = _idxSw8;
        dd[3] = _idxSw9;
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
            return (float) java.lang.Math.sqrt(java.lang.Math.fma(sd[0], sd[0], sd[1] * sd[1]) + java.lang.Math.fma(sd[2], sd[2], sd[3] * sd[3]) + (java.lang.Math.fma(sd[4], sd[4], sd[5] * sd[5]) + java.lang.Math.fma(sd[6], sd[6], sd[7] * sd[7])));
        } else {
            float[] sd = this.data;
            return (float) java.lang.Math.sqrt(((sd[0]) * (sd[0]) + (sd[1] * sd[1])) + ((sd[2]) * (sd[2]) + (sd[3] * sd[3])) + (((sd[4]) * (sd[4]) + (sd[5] * sd[5])) + ((sd[6]) * (sd[6]) + (sd[7] * sd[7]))));
        }
    }

    /**
     * Private body of {@code transpose}, specialized by runtime matrix properties; reached only
     * through the public {@code transpose} dispatcher.
     */
    private Float4x2 transpose_identity(@Mutated Float4x2 dest) {
        float[] dd = ((Float4x2Impl) dest).data;
        float[] _DATA_0 = DATA_0;
        if (FloatVector.SPECIES_PREFERRED.length() >= 8) {
            FloatVector.fromArray(FloatVector.SPECIES_256, _DATA_0, 0).intoArray(dd, 0);
        } else {
            FloatVector.fromArray(COL_SPECIES, _DATA_0, 0).intoArray(dd, 0);
            FloatVector.fromArray(COL_SPECIES, _DATA_0, 4).intoArray(dd, 4);
        }
        ((Float4x2Impl) dest).properties = Joml.BIT_IDENTITY;
        return dest;
    }

    /**
     * Private body of {@code transpose}, specialized by runtime matrix properties; reached only
     * through the public {@code transpose} dispatcher.
     */
    private Float4x2 transpose_general(@Mutated Float4x2 dest) {
        float[] sd = this.data;
        float[] dd = ((Float4x2Impl) dest).data;
        var _col1 = FloatVector.fromArray(COL_SPECIES, sd, 4);
        FloatVector.fromArray(COL_SPECIES, sd, 0).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Float4x2Impl) dest).properties = 0;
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
        ((Double4x2Impl) dest).properties = 0;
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
    public Float2x4 add(Float2x4R other, @Mutated Float2x4 dest) {
        float[] sd = this.data;
        float[] otherData = ((Float2x4Impl) other).data;
        float[] dd = ((Float2x4Impl) dest).data;
        var _sp = FloatVector.SPECIES_PREFERRED;
        int _lanes = _sp.length();
        int _i = 0;
        for (; _i + _lanes <= 8; _i += _lanes) {
            FloatVector.fromArray(_sp, otherData, _i).add(FloatVector.fromArray(_sp, sd, _i)).intoArray(dd, _i);
        }
        for (; _i < 8; _i++) {
            dd[_i] = otherData[_i] + sd[_i];
        }
        ((Float2x4Impl) dest).properties = 0;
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
    public Double2x4 add(Float2x4R other, @Mutated Double2x4 dest) {
        float[] otherData = ((Float2x4Impl) other).data;
        float m01 = otherData[1];
        float m02 = otherData[2];
        float m03 = otherData[3];
        float m10 = otherData[4];
        float m11 = otherData[5];
        float m12 = otherData[6];
        float m13 = otherData[7];
        float[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        dd[0] = otherData[0] + sd[0];
        dd[1] = m01 + sd[1];
        dd[2] = m02 + sd[2];
        dd[3] = m03 + sd[3];
        dd[4] = m10 + sd[4];
        dd[5] = m11 + sd[5];
        dd[6] = m12 + sd[6];
        dd[7] = m13 + sd[7];
        ((Double2x4Impl) dest).properties = 0;
        return dest;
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
        float[] sd = this.data;
        float[] dd = ((Float2x4Impl) dest).data;
        dd[0] = m00 + sd[0];
        dd[1] = m01 + sd[1];
        dd[2] = m02 + sd[2];
        dd[3] = m03 + sd[3];
        dd[4] = m10 + sd[4];
        dd[5] = m11 + sd[5];
        dd[6] = m12 + sd[6];
        dd[7] = m13 + sd[7];
        ((Float2x4Impl) dest).properties = 0;
        return dest;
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
        float[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        dd[0] = m00 + sd[0];
        dd[1] = m01 + sd[1];
        dd[2] = m02 + sd[2];
        dd[3] = m03 + sd[3];
        dd[4] = m10 + sd[4];
        dd[5] = m11 + sd[5];
        dd[6] = m12 + sd[6];
        dd[7] = m13 + sd[7];
        ((Double2x4Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Float2x4 mul_identity(float scalar, @Mutated Float2x4 dest) {
        float[] sd = this.data;
        float[] dd = ((Float2x4Impl) dest).data;
        var _sv0 = FloatVector.broadcast(COL_SPECIES, scalar);
        var _col1 = _sv0.mul(FloatVector.fromArray(COL_SPECIES, sd, 4));
        _sv0.mul(FloatVector.fromArray(COL_SPECIES, sd, 0)).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Float2x4Impl) dest).properties = 0;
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
    public Float2x4 mul(float scalar, @Mutated Float2x4 dest) {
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
    @Mutated public Float2x4 mul(float scalar) {
        if (org.joml2.internal.FmaSwitch.ON) {
            if (Joml.RETURN_NEW) return mul(scalar, Joml.float2x4());
            int p = this.properties;
            return mul_identity(scalar, this);
        } else {
            if (Joml.RETURN_NEW) return mul(scalar, Joml.float2x4());
            int p = this.properties;
            return mul_identity(scalar, this);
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
        float[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        dd[0] = scalar * sd[0];
        dd[1] = scalar * sd[1];
        dd[2] = scalar * sd[2];
        dd[3] = scalar * sd[3];
        dd[4] = scalar * sd[4];
        dd[5] = scalar * sd[5];
        dd[6] = scalar * sd[6];
        dd[7] = scalar * sd[7];
        ((Double2x4Impl) dest).properties = 0;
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
    public Float2x4 negate(@Mutated Float2x4 dest) {
        float[] sd = this.data;
        float[] dd = ((Float2x4Impl) dest).data;
        var _col1 = FloatVector.fromArray(COL_SPECIES, sd, 4).neg();
        FloatVector.fromArray(COL_SPECIES, sd, 0).neg().intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Float2x4Impl) dest).properties = 0;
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
    public Double2x4 negate(@Mutated Double2x4 dest) {
        float[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        dd[0] = -sd[0];
        dd[1] = -sd[1];
        dd[2] = -sd[2];
        dd[3] = -sd[3];
        dd[4] = -sd[4];
        dd[5] = -sd[5];
        dd[6] = -sd[6];
        dd[7] = -sd[7];
        ((Double2x4Impl) dest).properties = 0;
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
    public Float2x4 sub(Float2x4R other, @Mutated Float2x4 dest) {
        float[] sd = this.data;
        float[] otherData = ((Float2x4Impl) other).data;
        float[] dd = ((Float2x4Impl) dest).data;
        var _sp = FloatVector.SPECIES_PREFERRED;
        int _lanes = _sp.length();
        int _i = 0;
        for (; _i + _lanes <= 8; _i += _lanes) {
            FloatVector.fromArray(_sp, sd, _i).sub(FloatVector.fromArray(_sp, otherData, _i)).intoArray(dd, _i);
        }
        for (; _i < 8; _i++) {
            dd[_i] = sd[_i] - otherData[_i];
        }
        ((Float2x4Impl) dest).properties = 0;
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
    public Double2x4 sub(Float2x4R other, @Mutated Double2x4 dest) {
        float[] otherData = ((Float2x4Impl) other).data;
        float m01 = otherData[1];
        float m02 = otherData[2];
        float m03 = otherData[3];
        float m10 = otherData[4];
        float m11 = otherData[5];
        float m12 = otherData[6];
        float m13 = otherData[7];
        float[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        dd[0] = sd[0] - otherData[0];
        dd[1] = sd[1] - m01;
        dd[2] = sd[2] - m02;
        dd[3] = sd[3] - m03;
        dd[4] = sd[4] - m10;
        dd[5] = sd[5] - m11;
        dd[6] = sd[6] - m12;
        dd[7] = sd[7] - m13;
        ((Double2x4Impl) dest).properties = 0;
        return dest;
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
        float[] sd = this.data;
        float[] dd = ((Float2x4Impl) dest).data;
        dd[0] = sd[0] - m00;
        dd[1] = sd[1] - m01;
        dd[2] = sd[2] - m02;
        dd[3] = sd[3] - m03;
        dd[4] = sd[4] - m10;
        dd[5] = sd[5] - m11;
        dd[6] = sd[6] - m12;
        dd[7] = sd[7] - m13;
        ((Float2x4Impl) dest).properties = 0;
        return dest;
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
        float[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        dd[0] = sd[0] - m00;
        dd[1] = sd[1] - m01;
        dd[2] = sd[2] - m02;
        dd[3] = sd[3] - m03;
        dd[4] = sd[4] - m10;
        dd[5] = sd[5] - m11;
        dd[6] = sd[6] - m12;
        dd[7] = sd[7] - m13;
        ((Double2x4Impl) dest).properties = 0;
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
    @Mutated public Float2x4 set(Float2x4R v) {
        float[] dd = this.data;
        float[] vData = ((Float2x4Impl) v).data;
        var _col1 = FloatVector.fromArray(COL_SPECIES, vData, 4);
        FloatVector.fromArray(COL_SPECIES, vData, 0).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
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
        float[] dd = this.data;
        dd[0] = m00;
        dd[1] = m01;
        dd[2] = m02;
        dd[3] = m03;
        dd[4] = m10;
        dd[5] = m11;
        dd[6] = m12;
        dd[7] = m13;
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
        ((Double2x4Impl) dest).properties = this.properties;
        return dest;
    }

    /**
     * Set this matrix to the identity.
     * <p>
     * Valid input: the method reads no input.
     *
     * @return this
     */
    @Mutated public Float2x4 makeIdentity() {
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
    public Float2x4 lerp(Float2x4R other, float t, @Mutated Float2x4 dest) {
        if (SimdMath.USE_FMA) return lerp_fma(other, t, dest);
        return lerp_mulAdd(other, t, dest);
    }

    private Float2x4 lerp_fma(Float2x4R other, float t, @Mutated Float2x4 dest) {
        float[] sd = this.data;
        float[] otherData = ((Float2x4Impl) other).data;
        float[] dd = ((Float2x4Impl) dest).data;
        var _sv0 = FloatVector.broadcast(COL_SPECIES, t);
        var _sv1 = FloatVector.fromArray(COL_SPECIES, sd, 0);
        var _sv2 = FloatVector.fromArray(COL_SPECIES, sd, 4);
        var _col1 = _sv0.fma(FloatVector.fromArray(COL_SPECIES, otherData, 4).sub(_sv2), _sv2);
        _sv0.fma(FloatVector.fromArray(COL_SPECIES, otherData, 0).sub(_sv1), _sv1).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Float2x4Impl) dest).properties = this.properties & ((Float2x4Impl) other).properties;
        return dest;
    }

    private Float2x4 lerp_mulAdd(Float2x4R other, float t, @Mutated Float2x4 dest) {
        float[] sd = this.data;
        float[] otherData = ((Float2x4Impl) other).data;
        float[] dd = ((Float2x4Impl) dest).data;
        var _sv0 = FloatVector.broadcast(COL_SPECIES, t);
        var _sv1 = FloatVector.fromArray(COL_SPECIES, sd, 0);
        var _sv2 = FloatVector.fromArray(COL_SPECIES, sd, 4);
        var _col1 = _sv0.mul(FloatVector.fromArray(COL_SPECIES, otherData, 4).sub(_sv2)).add(_sv2);
        _sv0.mul(FloatVector.fromArray(COL_SPECIES, otherData, 0).sub(_sv1)).add(_sv1).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Float2x4Impl) dest).properties = this.properties & ((Float2x4Impl) other).properties;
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
    public Double2x4 lerp(Float2x4R other, float t, @Mutated Double2x4 dest) {
        float[] otherData = ((Float2x4Impl) other).data;
        float m00 = otherData[0];
        float m01 = otherData[1];
        float m02 = otherData[2];
        float m03 = otherData[3];
        float m10 = otherData[4];
        float m11 = otherData[5];
        float m12 = otherData[6];
        float m13 = otherData[7];
        if (!org.joml2.internal.FmaSwitch.ON) return lerp_mulAdd(m00, m01, m02, m03, m10, m11, m12, m13, t, dest);
        float[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        dd[0] = java.lang.Math.fma(t, m00 - sd[0], sd[0]);
        dd[1] = java.lang.Math.fma(t, m01 - sd[1], sd[1]);
        dd[2] = java.lang.Math.fma(t, m02 - sd[2], sd[2]);
        dd[3] = java.lang.Math.fma(t, m03 - sd[3], sd[3]);
        dd[4] = java.lang.Math.fma(t, m10 - sd[4], sd[4]);
        dd[5] = java.lang.Math.fma(t, m11 - sd[5], sd[5]);
        dd[6] = java.lang.Math.fma(t, m12 - sd[6], sd[6]);
        dd[7] = java.lang.Math.fma(t, m13 - sd[7], sd[7]);
        ((Double2x4Impl) dest).properties = 0;
        return dest;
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
        VectorSpecies<Float> _COL_SPECIES = COL_SPECIES;
        if (SimdMath.USE_FMA) {
            float[] sd = this.data;
            float[] dd = ((Float2x4Impl) dest).data;
            var _sv0 = FloatVector.broadcast(_COL_SPECIES, t);
            var _sv1 = FloatVector.fromArray(_COL_SPECIES, sd, 0);
            var _sv2 = FloatVector.fromArray(_COL_SPECIES, sd, 4);
            _sv0.fma(FloatVector.zero(_COL_SPECIES).withLane(0, m00).withLane(1, m01).withLane(2, m02).withLane(3, m03).sub(_sv1), _sv1).intoArray(dd, 0);
            _sv0.fma(FloatVector.zero(_COL_SPECIES).withLane(0, m10).withLane(1, m11).withLane(2, m12).withLane(3, m13).sub(_sv2), _sv2).intoArray(dd, 4);
            ((Float2x4Impl) dest).properties = 0;
            return dest;
        }
        float[] sd = this.data;
        float[] dd = ((Float2x4Impl) dest).data;
        var _sv0 = FloatVector.broadcast(_COL_SPECIES, t);
        var _sv1 = FloatVector.fromArray(_COL_SPECIES, sd, 0);
        var _sv2 = FloatVector.fromArray(_COL_SPECIES, sd, 4);
        _sv0.mul(FloatVector.zero(_COL_SPECIES).withLane(0, m00).withLane(1, m01).withLane(2, m02).withLane(3, m03).sub(_sv1)).add(_sv1).intoArray(dd, 0);
        _sv0.mul(FloatVector.zero(_COL_SPECIES).withLane(0, m10).withLane(1, m11).withLane(2, m12).withLane(3, m13).sub(_sv2)).add(_sv2).intoArray(dd, 4);
        ((Float2x4Impl) dest).properties = 0;
        return dest;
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
        float[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        dd[0] = java.lang.Math.fma(t, m00 - sd[0], sd[0]);
        dd[1] = java.lang.Math.fma(t, m01 - sd[1], sd[1]);
        dd[2] = java.lang.Math.fma(t, m02 - sd[2], sd[2]);
        dd[3] = java.lang.Math.fma(t, m03 - sd[3], sd[3]);
        dd[4] = java.lang.Math.fma(t, m10 - sd[4], sd[4]);
        dd[5] = java.lang.Math.fma(t, m11 - sd[5], sd[5]);
        dd[6] = java.lang.Math.fma(t, m12 - sd[6], sd[6]);
        dd[7] = java.lang.Math.fma(t, m13 - sd[7], sd[7]);
        ((Double2x4Impl) dest).properties = 0;
        return dest;
    }

    /** {@code lerp} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double2x4 lerp_mulAdd(float m00, float m01, float m02, float m03, float m10, float m11, float m12, float m13, float t, @Mutated Double2x4 dest) {
        float[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        dd[0] = ((t) * (m00 - sd[0]) + (sd[0]));
        dd[1] = ((t) * (m01 - sd[1]) + (sd[1]));
        dd[2] = ((t) * (m02 - sd[2]) + (sd[2]));
        dd[3] = ((t) * (m03 - sd[3]) + (sd[3]));
        dd[4] = ((t) * (m10 - sd[4]) + (sd[4]));
        dd[5] = ((t) * (m11 - sd[5]) + (sd[5]));
        dd[6] = ((t) * (m12 - sd[6]) + (sd[6]));
        dd[7] = ((t) * (m13 - sd[7]) + (sd[7]));
        ((Double2x4Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Float2x4 mul_general_fma(Float2x4R right, @Mutated Float2x4 dest) {
        float[] sd = this.data;
        float[] rightData = ((Float2x4Impl) right).data;
        float[] dd = ((Float2x4Impl) dest).data;
        float _buf0 = java.lang.Math.fma(rightData[1], sd[0], rightData[5] * sd[1]);
        float _buf1 = java.lang.Math.fma(rightData[2], sd[0], java.lang.Math.fma(rightData[6], sd[1], sd[2]));
        float _buf2 = java.lang.Math.fma(rightData[3], sd[0], java.lang.Math.fma(rightData[7], sd[1], sd[3]));
        float _buf3 = java.lang.Math.fma(rightData[0], sd[4], rightData[4] * sd[5]);
        dd[0] = java.lang.Math.fma(rightData[0], sd[0], rightData[4] * sd[1]);
        dd[6] = java.lang.Math.fma(rightData[2], sd[4], java.lang.Math.fma(rightData[6], sd[5], sd[6]));
        dd[7] = java.lang.Math.fma(rightData[3], sd[4], java.lang.Math.fma(rightData[7], sd[5], sd[7]));
        dd[5] = java.lang.Math.fma(rightData[1], sd[4], rightData[5] * sd[5]);
        dd[1] = _buf0;
        dd[2] = _buf1;
        dd[3] = _buf2;
        dd[4] = _buf3;
        ((Float2x4Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Float2x4 mul_general_mulAdd(Float2x4R right, @Mutated Float2x4 dest) {
        float[] sd = this.data;
        float[] rightData = ((Float2x4Impl) right).data;
        float[] dd = ((Float2x4Impl) dest).data;
        float _buf0 = ((rightData[1]) * (sd[0]) + (rightData[5] * sd[1]));
        float _buf1 = ((rightData[2]) * (sd[0]) + (((rightData[6]) * (sd[1]) + (sd[2]))));
        float _buf2 = ((rightData[3]) * (sd[0]) + (((rightData[7]) * (sd[1]) + (sd[3]))));
        float _buf3 = ((rightData[0]) * (sd[4]) + (rightData[4] * sd[5]));
        dd[0] = ((rightData[0]) * (sd[0]) + (rightData[4] * sd[1]));
        dd[6] = ((rightData[2]) * (sd[4]) + (((rightData[6]) * (sd[5]) + (sd[6]))));
        dd[7] = ((rightData[3]) * (sd[4]) + (((rightData[7]) * (sd[5]) + (sd[7]))));
        dd[5] = ((rightData[1]) * (sd[4]) + (rightData[5] * sd[5]));
        dd[1] = _buf0;
        dd[2] = _buf1;
        dd[3] = _buf2;
        dd[4] = _buf3;
        ((Float2x4Impl) dest).properties = 0;
        return dest;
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
        float[] rightData = ((Float2x4Impl) right).data;
        float m00 = rightData[0];
        float m01 = rightData[1];
        float m02 = rightData[2];
        float m03 = rightData[3];
        float m10 = rightData[4];
        float m11 = rightData[5];
        float m12 = rightData[6];
        float m13 = rightData[7];
        if (!org.joml2.internal.FmaSwitch.ON) return mul_mulAdd(m00, m01, m02, m03, m10, m11, m12, m13, dest);
        float[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        dd[0] = java.lang.Math.fma(m00, sd[0], m10 * sd[1]);
        dd[1] = java.lang.Math.fma(m01, sd[0], m11 * sd[1]);
        dd[2] = java.lang.Math.fma(m02, sd[0], java.lang.Math.fma(m12, sd[1], sd[2]));
        dd[3] = java.lang.Math.fma(m03, sd[0], java.lang.Math.fma(m13, sd[1], sd[3]));
        dd[4] = java.lang.Math.fma(m00, sd[4], m10 * sd[5]);
        dd[5] = java.lang.Math.fma(m01, sd[4], m11 * sd[5]);
        dd[6] = java.lang.Math.fma(m02, sd[4], java.lang.Math.fma(m12, sd[5], sd[6]));
        dd[7] = java.lang.Math.fma(m03, sd[4], java.lang.Math.fma(m13, sd[5], sd[7]));
        ((Double2x4Impl) dest).properties = 0;
        return dest;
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
        float[] sd = this.data;
        float[] dd = ((Float2x4Impl) dest).data;
        float _buf0 = java.lang.Math.fma(m00, sd[0], m10 * sd[1]);
        dd[2] = java.lang.Math.fma(m02, sd[0], java.lang.Math.fma(m12, sd[1], sd[2]));
        dd[3] = java.lang.Math.fma(m03, sd[0], java.lang.Math.fma(m13, sd[1], sd[3]));
        dd[1] = java.lang.Math.fma(m01, sd[0], m11 * sd[1]);
        float _buf1 = java.lang.Math.fma(m00, sd[4], m10 * sd[5]);
        dd[6] = java.lang.Math.fma(m02, sd[4], java.lang.Math.fma(m12, sd[5], sd[6]));
        dd[7] = java.lang.Math.fma(m03, sd[4], java.lang.Math.fma(m13, sd[5], sd[7]));
        dd[5] = java.lang.Math.fma(m01, sd[4], m11 * sd[5]);
        dd[0] = _buf0;
        dd[4] = _buf1;
        ((Float2x4Impl) dest).properties = 0;
        return dest;
    }

    /** {@code mul} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float2x4 mul_mulAdd(float m00, float m01, float m02, float m03, float m10, float m11, float m12, float m13, @Mutated Float2x4 dest) {
        float[] sd = this.data;
        float[] dd = ((Float2x4Impl) dest).data;
        float _buf0 = ((m00) * (sd[0]) + (m10 * sd[1]));
        dd[2] = ((m02) * (sd[0]) + (((m12) * (sd[1]) + (sd[2]))));
        dd[3] = ((m03) * (sd[0]) + (((m13) * (sd[1]) + (sd[3]))));
        dd[1] = ((m01) * (sd[0]) + (m11 * sd[1]));
        float _buf1 = ((m00) * (sd[4]) + (m10 * sd[5]));
        dd[6] = ((m02) * (sd[4]) + (((m12) * (sd[5]) + (sd[6]))));
        dd[7] = ((m03) * (sd[4]) + (((m13) * (sd[5]) + (sd[7]))));
        dd[5] = ((m01) * (sd[4]) + (m11 * sd[5]));
        dd[0] = _buf0;
        dd[4] = _buf1;
        ((Float2x4Impl) dest).properties = 0;
        return dest;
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
        float[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        dd[0] = java.lang.Math.fma(m00, sd[0], m10 * sd[1]);
        dd[1] = java.lang.Math.fma(m01, sd[0], m11 * sd[1]);
        dd[2] = java.lang.Math.fma(m02, sd[0], java.lang.Math.fma(m12, sd[1], sd[2]));
        dd[3] = java.lang.Math.fma(m03, sd[0], java.lang.Math.fma(m13, sd[1], sd[3]));
        dd[4] = java.lang.Math.fma(m00, sd[4], m10 * sd[5]);
        dd[5] = java.lang.Math.fma(m01, sd[4], m11 * sd[5]);
        dd[6] = java.lang.Math.fma(m02, sd[4], java.lang.Math.fma(m12, sd[5], sd[6]));
        dd[7] = java.lang.Math.fma(m03, sd[4], java.lang.Math.fma(m13, sd[5], sd[7]));
        ((Double2x4Impl) dest).properties = 0;
        return dest;
    }

    /** {@code mul} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double2x4 mul_mulAdd(float m00, float m01, float m02, float m03, float m10, float m11, float m12, float m13, @Mutated Double2x4 dest) {
        float[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        dd[0] = ((m00) * (sd[0]) + (m10 * sd[1]));
        dd[1] = ((m01) * (sd[0]) + (m11 * sd[1]));
        dd[2] = ((m02) * (sd[0]) + (((m12) * (sd[1]) + (sd[2]))));
        dd[3] = ((m03) * (sd[0]) + (((m13) * (sd[1]) + (sd[3]))));
        dd[4] = ((m00) * (sd[4]) + (m10 * sd[5]));
        dd[5] = ((m01) * (sd[4]) + (m11 * sd[5]));
        dd[6] = ((m02) * (sd[4]) + (((m12) * (sd[5]) + (sd[6]))));
        dd[7] = ((m03) * (sd[4]) + (((m13) * (sd[5]) + (sd[7]))));
        ((Double2x4Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Float2x4 preMul_general_fma(Float2x4R other, @Mutated Float2x4 dest) {
        float[] sd = this.data;
        float[] otherData = ((Float2x4Impl) other).data;
        float[] dd = ((Float2x4Impl) dest).data;
        float _buf0 = java.lang.Math.fma(otherData[0], sd[1], otherData[1] * sd[5]);
        float _buf1 = java.lang.Math.fma(otherData[0], sd[2], java.lang.Math.fma(otherData[1], sd[6], otherData[2]));
        float _buf2 = java.lang.Math.fma(otherData[0], sd[3], java.lang.Math.fma(otherData[1], sd[7], otherData[3]));
        float _buf3 = java.lang.Math.fma(otherData[4], sd[0], otherData[5] * sd[4]);
        dd[0] = java.lang.Math.fma(otherData[0], sd[0], otherData[1] * sd[4]);
        dd[6] = java.lang.Math.fma(otherData[4], sd[2], java.lang.Math.fma(otherData[5], sd[6], otherData[6]));
        dd[7] = java.lang.Math.fma(otherData[4], sd[3], java.lang.Math.fma(otherData[5], sd[7], otherData[7]));
        dd[5] = java.lang.Math.fma(otherData[4], sd[1], otherData[5] * sd[5]);
        dd[1] = _buf0;
        dd[2] = _buf1;
        dd[3] = _buf2;
        dd[4] = _buf3;
        ((Float2x4Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Float2x4 preMul_general_mulAdd(Float2x4R other, @Mutated Float2x4 dest) {
        float[] sd = this.data;
        float[] otherData = ((Float2x4Impl) other).data;
        float[] dd = ((Float2x4Impl) dest).data;
        float _buf0 = ((otherData[0]) * (sd[1]) + (otherData[1] * sd[5]));
        float _buf1 = ((otherData[0]) * (sd[2]) + (((otherData[1]) * (sd[6]) + (otherData[2]))));
        float _buf2 = ((otherData[0]) * (sd[3]) + (((otherData[1]) * (sd[7]) + (otherData[3]))));
        float _buf3 = ((otherData[4]) * (sd[0]) + (otherData[5] * sd[4]));
        dd[0] = ((otherData[0]) * (sd[0]) + (otherData[1] * sd[4]));
        dd[6] = ((otherData[4]) * (sd[2]) + (((otherData[5]) * (sd[6]) + (otherData[6]))));
        dd[7] = ((otherData[4]) * (sd[3]) + (((otherData[5]) * (sd[7]) + (otherData[7]))));
        dd[5] = ((otherData[4]) * (sd[1]) + (otherData[5] * sd[5]));
        dd[1] = _buf0;
        dd[2] = _buf1;
        dd[3] = _buf2;
        dd[4] = _buf3;
        ((Float2x4Impl) dest).properties = 0;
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
        float[] otherData = ((Float2x4Impl) other).data;
        float m00 = otherData[0];
        float m01 = otherData[1];
        float m02 = otherData[2];
        float m03 = otherData[3];
        float m10 = otherData[4];
        float m11 = otherData[5];
        float m12 = otherData[6];
        float m13 = otherData[7];
        if (!org.joml2.internal.FmaSwitch.ON) return preMul_mulAdd(m00, m01, m02, m03, m10, m11, m12, m13, dest);
        float[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        dd[0] = java.lang.Math.fma(m00, sd[0], m01 * sd[4]);
        dd[1] = java.lang.Math.fma(m00, sd[1], m01 * sd[5]);
        dd[2] = java.lang.Math.fma(m00, sd[2], java.lang.Math.fma(m01, sd[6], m02));
        dd[3] = java.lang.Math.fma(m00, sd[3], java.lang.Math.fma(m01, sd[7], m03));
        dd[4] = java.lang.Math.fma(m10, sd[0], m11 * sd[4]);
        dd[5] = java.lang.Math.fma(m10, sd[1], m11 * sd[5]);
        dd[6] = java.lang.Math.fma(m10, sd[2], java.lang.Math.fma(m11, sd[6], m12));
        dd[7] = java.lang.Math.fma(m10, sd[3], java.lang.Math.fma(m11, sd[7], m13));
        ((Double2x4Impl) dest).properties = 0;
        return dest;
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
        float[] sd = this.data;
        float[] dd = ((Float2x4Impl) dest).data;
        float _buf0 = java.lang.Math.fma(m00, sd[0], m01 * sd[4]);
        float _buf1 = java.lang.Math.fma(m00, sd[1], m01 * sd[5]);
        float _buf2 = java.lang.Math.fma(m00, sd[2], java.lang.Math.fma(m01, sd[6], m02));
        float _buf3 = java.lang.Math.fma(m00, sd[3], java.lang.Math.fma(m01, sd[7], m03));
        dd[4] = java.lang.Math.fma(m10, sd[0], m11 * sd[4]);
        dd[5] = java.lang.Math.fma(m10, sd[1], m11 * sd[5]);
        dd[6] = java.lang.Math.fma(m10, sd[2], java.lang.Math.fma(m11, sd[6], m12));
        dd[7] = java.lang.Math.fma(m10, sd[3], java.lang.Math.fma(m11, sd[7], m13));
        dd[0] = _buf0;
        dd[1] = _buf1;
        dd[2] = _buf2;
        dd[3] = _buf3;
        ((Float2x4Impl) dest).properties = 0;
        return dest;
    }

    /** {@code preMul} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Float2x4 preMul_mulAdd(float m00, float m01, float m02, float m03, float m10, float m11, float m12, float m13, @Mutated Float2x4 dest) {
        float[] sd = this.data;
        float[] dd = ((Float2x4Impl) dest).data;
        float _buf0 = ((m00) * (sd[0]) + (m01 * sd[4]));
        float _buf1 = ((m00) * (sd[1]) + (m01 * sd[5]));
        float _buf2 = ((m00) * (sd[2]) + (((m01) * (sd[6]) + (m02))));
        float _buf3 = ((m00) * (sd[3]) + (((m01) * (sd[7]) + (m03))));
        dd[4] = ((m10) * (sd[0]) + (m11 * sd[4]));
        dd[5] = ((m10) * (sd[1]) + (m11 * sd[5]));
        dd[6] = ((m10) * (sd[2]) + (((m11) * (sd[6]) + (m12))));
        dd[7] = ((m10) * (sd[3]) + (((m11) * (sd[7]) + (m13))));
        dd[0] = _buf0;
        dd[1] = _buf1;
        dd[2] = _buf2;
        dd[3] = _buf3;
        ((Float2x4Impl) dest).properties = 0;
        return dest;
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
        float[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        dd[0] = java.lang.Math.fma(m00, sd[0], m01 * sd[4]);
        dd[1] = java.lang.Math.fma(m00, sd[1], m01 * sd[5]);
        dd[2] = java.lang.Math.fma(m00, sd[2], java.lang.Math.fma(m01, sd[6], m02));
        dd[3] = java.lang.Math.fma(m00, sd[3], java.lang.Math.fma(m01, sd[7], m03));
        dd[4] = java.lang.Math.fma(m10, sd[0], m11 * sd[4]);
        dd[5] = java.lang.Math.fma(m10, sd[1], m11 * sd[5]);
        dd[6] = java.lang.Math.fma(m10, sd[2], java.lang.Math.fma(m11, sd[6], m12));
        dd[7] = java.lang.Math.fma(m10, sd[3], java.lang.Math.fma(m11, sd[7], m13));
        ((Double2x4Impl) dest).properties = 0;
        return dest;
    }

    /** {@code preMul} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double2x4 preMul_mulAdd(float m00, float m01, float m02, float m03, float m10, float m11, float m12, float m13, @Mutated Double2x4 dest) {
        float[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        dd[0] = ((m00) * (sd[0]) + (m01 * sd[4]));
        dd[1] = ((m00) * (sd[1]) + (m01 * sd[5]));
        dd[2] = ((m00) * (sd[2]) + (((m01) * (sd[6]) + (m02))));
        dd[3] = ((m00) * (sd[3]) + (((m01) * (sd[7]) + (m03))));
        dd[4] = ((m10) * (sd[0]) + (m11 * sd[4]));
        dd[5] = ((m10) * (sd[1]) + (m11 * sd[5]));
        dd[6] = ((m10) * (sd[2]) + (((m11) * (sd[6]) + (m12))));
        dd[7] = ((m10) * (sd[3]) + (((m11) * (sd[7]) + (m13))));
        ((Double2x4Impl) dest).properties = 0;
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
    public Float2x4 addScaled(Float2x4R other, float weight, @Mutated Float2x4 dest) {
        if (SimdMath.USE_FMA) return addScaled_fma(other, weight, dest);
        return addScaled_mulAdd(other, weight, dest);
    }

    private Float2x4 addScaled_fma(Float2x4R other, float weight, @Mutated Float2x4 dest) {
        float[] sd = this.data;
        float[] otherData = ((Float2x4Impl) other).data;
        float[] dd = ((Float2x4Impl) dest).data;
        var _sv0 = FloatVector.broadcast(COL_SPECIES, weight);
        var _col1 = _sv0.fma(FloatVector.fromArray(COL_SPECIES, otherData, 4), FloatVector.fromArray(COL_SPECIES, sd, 4));
        _sv0.fma(FloatVector.fromArray(COL_SPECIES, otherData, 0), FloatVector.fromArray(COL_SPECIES, sd, 0)).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Float2x4Impl) dest).properties = 0;
        return dest;
    }

    private Float2x4 addScaled_mulAdd(Float2x4R other, float weight, @Mutated Float2x4 dest) {
        float[] sd = this.data;
        float[] otherData = ((Float2x4Impl) other).data;
        float[] dd = ((Float2x4Impl) dest).data;
        var _sv0 = FloatVector.broadcast(COL_SPECIES, weight);
        var _col1 = _sv0.mul(FloatVector.fromArray(COL_SPECIES, otherData, 4)).add(FloatVector.fromArray(COL_SPECIES, sd, 4));
        _sv0.mul(FloatVector.fromArray(COL_SPECIES, otherData, 0)).add(FloatVector.fromArray(COL_SPECIES, sd, 0)).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Float2x4Impl) dest).properties = 0;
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
    public Double2x4 addScaled(Float2x4R other, float weight, @Mutated Double2x4 dest) {
        float[] otherData = ((Float2x4Impl) other).data;
        float m00 = otherData[0];
        float m01 = otherData[1];
        float m02 = otherData[2];
        float m03 = otherData[3];
        float m10 = otherData[4];
        float m11 = otherData[5];
        float m12 = otherData[6];
        float m13 = otherData[7];
        if (!org.joml2.internal.FmaSwitch.ON) return addScaled_mulAdd(m00, m01, m02, m03, m10, m11, m12, m13, weight, dest);
        float[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        dd[0] = java.lang.Math.fma(weight, m00, sd[0]);
        dd[1] = java.lang.Math.fma(weight, m01, sd[1]);
        dd[2] = java.lang.Math.fma(weight, m02, sd[2]);
        dd[3] = java.lang.Math.fma(weight, m03, sd[3]);
        dd[4] = java.lang.Math.fma(weight, m10, sd[4]);
        dd[5] = java.lang.Math.fma(weight, m11, sd[5]);
        dd[6] = java.lang.Math.fma(weight, m12, sd[6]);
        dd[7] = java.lang.Math.fma(weight, m13, sd[7]);
        ((Double2x4Impl) dest).properties = 0;
        return dest;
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
            float[] sd = this.data;
            float[] dd = ((Float2x4Impl) dest).data;
            dd[0] = java.lang.Math.fma(weight, m00, sd[0]);
            dd[1] = java.lang.Math.fma(weight, m01, sd[1]);
            dd[2] = java.lang.Math.fma(weight, m02, sd[2]);
            dd[3] = java.lang.Math.fma(weight, m03, sd[3]);
            dd[4] = java.lang.Math.fma(weight, m10, sd[4]);
            dd[5] = java.lang.Math.fma(weight, m11, sd[5]);
            dd[6] = java.lang.Math.fma(weight, m12, sd[6]);
            dd[7] = java.lang.Math.fma(weight, m13, sd[7]);
            ((Float2x4Impl) dest).properties = 0;
            return dest;
        } else {
            float[] sd = this.data;
            float[] dd = ((Float2x4Impl) dest).data;
            dd[0] = ((weight) * (m00) + (sd[0]));
            dd[1] = ((weight) * (m01) + (sd[1]));
            dd[2] = ((weight) * (m02) + (sd[2]));
            dd[3] = ((weight) * (m03) + (sd[3]));
            dd[4] = ((weight) * (m10) + (sd[4]));
            dd[5] = ((weight) * (m11) + (sd[5]));
            dd[6] = ((weight) * (m12) + (sd[6]));
            dd[7] = ((weight) * (m13) + (sd[7]));
            ((Float2x4Impl) dest).properties = 0;
            return dest;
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
        if (!org.joml2.internal.FmaSwitch.ON) return addScaled_mulAdd(m00, m01, m02, m03, m10, m11, m12, m13, weight, dest);
        float[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        dd[0] = java.lang.Math.fma(weight, m00, sd[0]);
        dd[1] = java.lang.Math.fma(weight, m01, sd[1]);
        dd[2] = java.lang.Math.fma(weight, m02, sd[2]);
        dd[3] = java.lang.Math.fma(weight, m03, sd[3]);
        dd[4] = java.lang.Math.fma(weight, m10, sd[4]);
        dd[5] = java.lang.Math.fma(weight, m11, sd[5]);
        dd[6] = java.lang.Math.fma(weight, m12, sd[6]);
        dd[7] = java.lang.Math.fma(weight, m13, sd[7]);
        ((Double2x4Impl) dest).properties = 0;
        return dest;
    }

    /** {@code addScaled} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double2x4 addScaled_mulAdd(float m00, float m01, float m02, float m03, float m10, float m11, float m12, float m13, float weight, @Mutated Double2x4 dest) {
        float[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        dd[0] = ((weight) * (m00) + (sd[0]));
        dd[1] = ((weight) * (m01) + (sd[1]));
        dd[2] = ((weight) * (m02) + (sd[2]));
        dd[3] = ((weight) * (m03) + (sd[3]));
        dd[4] = ((weight) * (m10) + (sd[4]));
        dd[5] = ((weight) * (m11) + (sd[5]));
        dd[6] = ((weight) * (m12) + (sd[6]));
        dd[7] = ((weight) * (m13) + (sd[7]));
        ((Double2x4Impl) dest).properties = 0;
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
    public Float2 mul(Float4R v, @Mutated Float2 dest) {
        float[] vData = ((Float4Impl) v).data;
        float vX = vData[0];
        float vY = vData[1];
        float vZ = vData[2];
        float vW = vData[3];
        if ((this.properties & Joml.BIT_IDENTITY) == Joml.BIT_IDENTITY) {
            float[] dd = ((Float2Impl) dest).data;
            dd[0] = vX;
            dd[1] = vY;
            return dest;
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
        float[] vData = ((Float4Impl) v).data;
        float vX = vData[0];
        float vY = vData[1];
        float vZ = vData[2];
        float vW = vData[3];
        if (org.joml2.internal.FmaSwitch.ON) {
            float[] sd = this.data;
            double[] dd = ((Double2Impl) dest).data;
            dd[0] = java.lang.Math.fma(sd[3], vW, java.lang.Math.fma(sd[2], vZ, java.lang.Math.fma(sd[0], vX, sd[1] * vY)));
            dd[1] = java.lang.Math.fma(sd[7], vW, java.lang.Math.fma(sd[6], vZ, java.lang.Math.fma(sd[4], vX, sd[5] * vY)));
            return dest;
        } else {
            float[] sd = this.data;
            double[] dd = ((Double2Impl) dest).data;
            dd[0] = ((sd[3]) * (vW) + (((sd[2]) * (vZ) + (((sd[0]) * (vX) + (sd[1] * vY))))));
            dd[1] = ((sd[7]) * (vW) + (((sd[6]) * (vZ) + (((sd[4]) * (vX) + (sd[5] * vY))))));
            return dest;
        }
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Float2 mul_general_fma(float vX, float vY, float vZ, float vW, @Mutated Float2 dest) {
        float[] sd = this.data;
        float[] dd = ((Float2Impl) dest).data;
        dd[0] = java.lang.Math.fma(sd[3], vW, java.lang.Math.fma(sd[2], vZ, java.lang.Math.fma(sd[0], vX, sd[1] * vY)));
        dd[1] = java.lang.Math.fma(sd[7], vW, java.lang.Math.fma(sd[6], vZ, java.lang.Math.fma(sd[4], vX, sd[5] * vY)));
        return dest;
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Float2 mul_general_mulAdd(float vX, float vY, float vZ, float vW, @Mutated Float2 dest) {
        float[] sd = this.data;
        float[] dd = ((Float2Impl) dest).data;
        dd[0] = ((sd[3]) * (vW) + (((sd[2]) * (vZ) + (((sd[0]) * (vX) + (sd[1] * vY))))));
        dd[1] = ((sd[7]) * (vW) + (((sd[6]) * (vZ) + (((sd[4]) * (vX) + (sd[5] * vY))))));
        return dest;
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
            float[] dd = ((Float2Impl) dest).data;
            dd[0] = vX;
            dd[1] = vY;
            return dest;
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
            float[] sd = this.data;
            double[] dd = ((Double2Impl) dest).data;
            dd[0] = java.lang.Math.fma(sd[3], vW, java.lang.Math.fma(sd[2], vZ, java.lang.Math.fma(sd[0], vX, sd[1] * vY)));
            dd[1] = java.lang.Math.fma(sd[7], vW, java.lang.Math.fma(sd[6], vZ, java.lang.Math.fma(sd[4], vX, sd[5] * vY)));
            return dest;
        } else {
            float[] sd = this.data;
            double[] dd = ((Double2Impl) dest).data;
            dd[0] = ((sd[3]) * (vW) + (((sd[2]) * (vZ) + (((sd[0]) * (vX) + (sd[1] * vY))))));
            dd[1] = ((sd[7]) * (vW) + (((sd[6]) * (vZ) + (((sd[4]) * (vX) + (sd[5] * vY))))));
            return dest;
        }
    }

    public float m00() { return data[0]; }
    public float m01() { return data[1]; }
    public float m02() { return data[2]; }
    public float m03() { return data[3]; }
    public float m10() { return data[4]; }
    public float m11() { return data[5]; }
    public float m12() { return data[6]; }
    public float m13() { return data[7]; }

    @Override public String toString() {
        return "Float2x4(\n    " + this.data[0] + ", " + this.data[1] + ", " + this.data[2] + ", " + this.data[3] + "\n    " + this.data[4] + ", " + this.data[5] + ", " + this.data[6] + ", " + this.data[7] + "\n)";
    }

    @Override public boolean equals(@org.jspecify.annotations.Nullable Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Float2x4Impl)) return false;
        Float2x4Impl o = (Float2x4Impl) obj;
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

    @Override public boolean equalsEpsilon(Float2x4R other, float epsilon) {
        float[] otherData = ((Float2x4Impl) other).data;
        float[] sd = this.data;
        return java.lang.Math.abs(sd[0] - otherData[0]) <= epsilon
            && java.lang.Math.abs(sd[1] - otherData[1]) <= epsilon
            && java.lang.Math.abs(sd[2] - otherData[2]) <= epsilon
            && java.lang.Math.abs(sd[3] - otherData[3]) <= epsilon
            && java.lang.Math.abs(sd[4] - otherData[4]) <= epsilon
            && java.lang.Math.abs(sd[5] - otherData[5]) <= epsilon
            && java.lang.Math.abs(sd[6] - otherData[6]) <= epsilon
            && java.lang.Math.abs(sd[7] - otherData[7]) <= epsilon;
    }

    public float[] storeCM(@Mutated float[] dest, int offset) {
        if (dest == this.data) return storeCM_aliased(dest, offset);
        return storeCM_distinct(dest, offset);
    }

    private float[] storeCM_distinct(float[] dest, int offset) {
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

    private float[] storeCM_aliased(float[] dest, int offset) {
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

    @Mutated public Float2x4 loadCM(float[] src, int offset) {
        if (src == this.data) return loadCM_aliased(src, offset);
        return loadCM_distinct(src, offset);
    }

    private Float2x4 loadCM_distinct(float[] src, int offset) {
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

    private Float2x4 loadCM_aliased(float[] src, int offset) {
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

    @Mutated public Float2x4 loadCM(double[] src, int offset) {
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

    @Mutated public Float2x4 loadRM(float[] src, int offset) {
        this.data[0] = src[offset];
        this.data[1] = src[offset + 1];
        this.data[2] = src[offset + 2];
        this.data[3] = src[offset + 3];
        this.data[4] = src[offset + 4];
        this.data[5] = src[offset + 5];
        this.data[6] = src[offset + 6];
        this.data[7] = src[offset + 7];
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

    @Mutated public Float2x4 loadRM(double[] src, int offset) {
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
        if (dest == this.data) return storeCM_aliased(dest, offset, stride);
        return storeCM_distinct(dest, offset, stride);
    }

    private float[] storeCM_distinct(float[] dest, int offset, int stride) {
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

    private float[] storeCM_aliased(float[] dest, int offset, int stride) {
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

    @Mutated public Float2x4 loadCM(float[] src, int offset, int stride) {
        if (src == this.data) return loadCM_aliased(src, offset, stride);
        return loadCM_distinct(src, offset, stride);
    }

    private Float2x4 loadCM_distinct(float[] src, int offset, int stride) {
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

    private Float2x4 loadCM_aliased(float[] src, int offset, int stride) {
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

    @Mutated public Float2x4 loadCM(double[] src, int offset, int stride) {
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

    @Mutated public Float2x4 loadRM(float[] src, int offset, int stride) {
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

    @Mutated public Float2x4 loadRM(double[] src, int offset, int stride) {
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

    private static final VectorSpecies<Float> COL_SPECIES = FloatVector.SPECIES_128;
    private static final float[] DATA_0 = new float[] {1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f};
}
