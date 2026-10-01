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
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;

/**
 * Generated implementation of {@link Double4x2} backed by a {@code double[]} array, with Vector API
 * SIMD kernels where profitable.
 * <p>
 * Not part of the public API - obtain instances through the {@link Joml} factory methods.
 */
public class Double4x2Impl implements Double4x2 {
    public double[] data;
    public int properties;

    /** Store/load dispatch targets, picked on the first store/load (see {@code Joml.storeLoadBackend()}). */
    private static final class StoreLoad {
        static final Double4x2SegOps SEG_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new Double4x2SegOpsUnsafe()
            : new Double4x2SegOpsMS();
        static final Double4x2BbOps BB_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new Double4x2BbOpsUnsafe()
            : new Double4x2BbOpsApi();
        static final Double4x2RawOps RAW_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new Double4x2RawOpsUnsafe()
            : new Double4x2RawOpsApi();
    }

    public Double4x2Impl() {
        data = new double[8];
        data[0] = 1;
        data[5] = 1;
        properties = Joml.BIT_IDENTITY;
    }

    public Double4x2Impl(double m00, double m01, double m10, double m11, double m20, double m21, double m30, double m31) {
        double[] dd = this.data = new double[8];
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

    public Double4x2Impl(Double4x2R src) {
        Double4x2Impl s = (Double4x2Impl) src;
        this.data = s.data.clone();
        this.properties = s.properties;
    }

    /**
     * Return {@code Joml.BIT_IDENTITY} if the diagonal is all ones and every other element is zero.
     * Otherwise return {@code 0}.
     * <p>
     * The comparison uses {@code ==} with no tolerance.
     * <p>
     * This shape tracks only the identity because it cannot represent a homogeneous transform.
     * <p>
     * This query leaves the cached property bits unchanged.
     *
     * @return the determined property bits
     */
    public int determineProperties() {
        if (this.data[0] != 1 || this.data[4] != 0 || this.data[1] != 0 || this.data[5] != 1 || this.data[2] != 0 || this.data[6] != 0 || this.data[3] != 0 || this.data[7] != 0) return 0;
        return Joml.BIT_IDENTITY;
    }

    /** {@return whether this matrix is known to be the identity} O(1) read of the cached property bits; conservative. */
    @Override public boolean isIdentity() { return this.properties >= Joml.BIT_IDENTITY; }

    /**
     * Private body of {@code getColumn}, specialized by runtime matrix properties; reached only
     * through the public {@code getColumn} dispatcher.
     */
    private Double4 getColumn_identity(int col, @Mutated Double4 dest) {
        double[] dd = ((Double4Impl) dest).data;
        double _idxSw0;
        double _idxSw1;
        switch (col) {
            case 0: _idxSw0 = 1.0; _idxSw1 = 0.0; break;
            case 1: _idxSw0 = 0.0; _idxSw1 = 1.0; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + col);
        }
        dd[0] = _idxSw0;
        dd[1] = _idxSw1;
        dd[2] = 0.0;
        dd[3] = 0.0;
        return dest;
    }

    /**
     * Private body of {@code getColumn}, specialized by runtime matrix properties; reached only
     * through the public {@code getColumn} dispatcher.
     */
    private Double4 getColumn_general(int col, @Mutated Double4 dest) {
        double[] sd = this.data;
        double[] dd = ((Double4Impl) dest).data;
        double _idxSw0;
        double _idxSw1;
        double _idxSw2;
        double _idxSw3;
        switch (col) {
            case 0: _idxSw0 = sd[0]; _idxSw1 = sd[1]; _idxSw2 = sd[2]; _idxSw3 = sd[3]; break;
            case 1: _idxSw0 = sd[4]; _idxSw1 = sd[5]; _idxSw2 = sd[6]; _idxSw3 = sd[7]; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + col);
        }
        dd[0] = _idxSw0;
        dd[1] = _idxSw1;
        dd[2] = _idxSw2;
        dd[3] = _idxSw3;
        return dest;
    }

    /**
     * Get the column at the given index of this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param col the column index
     * @param dest the destination
     * @return dest
     * @throws IndexOutOfBoundsException if {@code col} is not in {@code [0, COLUMNS)}
     */
    public Double4 getColumn(int col, @Mutated Double4 dest) {
        if (this.properties >= Joml.BIT_IDENTITY) return getColumn_identity(col, dest);
        return getColumn_general(col, dest);
    }

    /**
     * Private body of {@code getRow}, specialized by runtime matrix properties; reached only
     * through the public {@code getRow} dispatcher.
     */
    private Double2 getRow_identity(int row, @Mutated Double2 dest) {
        double[] dd = ((Double2Impl) dest).data;
        double _idxSw0;
        double _idxSw1;
        switch (row) {
            case 0: _idxSw0 = 1.0; _idxSw1 = 0.0; break;
            case 1: _idxSw0 = 0.0; _idxSw1 = 1.0; break;
            case 2: _idxSw0 = 0.0; _idxSw1 = 0.0; break;
            case 3: _idxSw0 = 0.0; _idxSw1 = 0.0; break;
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
    private Double2 getRow_general(int row, @Mutated Double2 dest) {
        double[] sd = this.data;
        double[] dd = ((Double2Impl) dest).data;
        double _idxSw0;
        double _idxSw1;
        switch (row) {
            case 0: _idxSw0 = sd[0]; _idxSw1 = sd[4]; break;
            case 1: _idxSw0 = sd[1]; _idxSw1 = sd[5]; break;
            case 2: _idxSw0 = sd[2]; _idxSw1 = sd[6]; break;
            case 3: _idxSw0 = sd[3]; _idxSw1 = sd[7]; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + row);
        }
        dd[0] = _idxSw0;
        dd[1] = _idxSw1;
        return dest;
    }

    /**
     * Get the row at the given index of this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param row the row index
     * @param dest the destination
     * @return dest
     * @throws IndexOutOfBoundsException if {@code row} is not in {@code [0, ROWS)}
     */
    public Double2 getRow(int row, @Mutated Double2 dest) {
        if (this.properties >= Joml.BIT_IDENTITY) return getRow_identity(row, dest);
        return getRow_general(row, dest);
    }

    /**
     * Compute the Frobenius norm of this matrix.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @return the Frobenius norm of this matrix
     */
    public double frobeniusNorm() {
        if (org.joml2.internal.FmaSwitch.ON) {
            double[] sd = this.data;
            return java.lang.Math.sqrt(java.lang.Math.fma(sd[0], sd[0], sd[4] * sd[4]) + java.lang.Math.fma(sd[1], sd[1], sd[5] * sd[5]) + (java.lang.Math.fma(sd[2], sd[2], sd[6] * sd[6]) + java.lang.Math.fma(sd[3], sd[3], sd[7] * sd[7])));
        } else {
            double[] sd = this.data;
            return java.lang.Math.sqrt(sd[0] * sd[0] + sd[4] * sd[4] + (sd[1] * sd[1] + sd[5] * sd[5]) + (sd[2] * sd[2] + sd[6] * sd[6] + (sd[3] * sd[3] + sd[7] * sd[7])));
        }
    }

    /**
     * Private body of {@code transpose}, specialized by runtime matrix properties; reached only
     * through the public {@code transpose} dispatcher.
     */
    private Double2x4 transpose_identity(@Mutated Double2x4 dest) {
        double[] dd = ((Double2x4Impl) dest).data;
        double[] _DATA_0 = DATA_0;
        if (DoubleVector.SPECIES_PREFERRED.length() >= 8) {
            DoubleVector.fromArray(DoubleVector.SPECIES_512, _DATA_0, 0).intoArray(dd, 0);
        } else {
            DoubleVector.fromArray(COL_SPECIES, _DATA_0, 0).intoArray(dd, 0);
            DoubleVector.fromArray(COL_SPECIES, _DATA_0, 4).intoArray(dd, 4);
        }
        ((Double2x4Impl) dest).properties = Joml.BIT_IDENTITY;
        return dest;
    }

    /**
     * Private body of {@code transpose}, specialized by runtime matrix properties; reached only
     * through the public {@code transpose} dispatcher.
     */
    private Double2x4 transpose_general(@Mutated Double2x4 dest) {
        double[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        var _col1 = DoubleVector.fromArray(COL_SPECIES, sd, 4);
        DoubleVector.fromArray(COL_SPECIES, sd, 0).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Double2x4Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Transpose this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public Double2x4 transpose(@Mutated Double2x4 dest) {
        if (COL_NARROW) return transpose_narrow(dest);
        if (this.properties >= Joml.BIT_IDENTITY) return transpose_identity(dest);
        return transpose_general(dest);
    }

    /**
     * Add {@code other} to this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the matrix to add
     * @param dest the destination
     * @return dest
     */
    public Double4x2 add(Double4x2R other, @Mutated Double4x2 dest) {
        if (COL_NARROW) return add_narrow(other, dest);
        double[] sd = this.data;
        double[] otherData = ((Double4x2Impl) other).data;
        double[] dd = ((Double4x2Impl) dest).data;
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _lanes = _sp.length();
        int _i = 0;
        for (; _i + _lanes <= 8; _i += _lanes) {
            DoubleVector.fromArray(_sp, otherData, _i).add(DoubleVector.fromArray(_sp, sd, _i)).intoArray(dd, _i);
        }
        for (; _i < 8; _i++) {
            dd[_i] = otherData[_i] + sd[_i];
        }
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Add ({@code m00}, {@code m01}, {@code m10}, {@code m11}, {@code m20}, {@code m21},
     * {@code m30}, {@code m31}) to this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m20 the element in row 2, column 0 of the matrix
     * @param m21 the element in row 2, column 1 of the matrix
     * @param m30 the element in row 3, column 0 of the matrix
     * @param m31 the element in row 3, column 1 of the matrix
     * @param dest the destination
     * @return dest
     */
    public Double4x2 add(double m00, double m01, double m10, double m11, double m20, double m21, double m30, double m31, @Mutated Double4x2 dest) {
        if (COL_NARROW) return add_narrow(m00, m01, m10, m11, m20, m21, m30, m31, dest);
        double[] sd = this.data;
        double[] dd = ((Double4x2Impl) dest).data;
        var _col1 = DoubleVector.zero(COL_SPECIES).withLane(0, m01).withLane(1, m11).withLane(2, m21).withLane(3, m31).add(DoubleVector.fromArray(COL_SPECIES, sd, 4));
        DoubleVector.zero(COL_SPECIES).withLane(0, m00).withLane(1, m10).withLane(2, m20).withLane(3, m30).add(DoubleVector.fromArray(COL_SPECIES, sd, 0)).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Double4x2 mul_identity(double scalar, @Mutated Double4x2 dest) {
        double[] dd = ((Double4x2Impl) dest).data;
        var _sv0 = DoubleVector.broadcast(COL_SPECIES, 0.0);
        _sv0.withLane(0, scalar).intoArray(dd, 0);
        _sv0.withLane(1, scalar).intoArray(dd, 4);
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Double4x2 mul_general(double scalar, @Mutated Double4x2 dest) {
        double[] sd = this.data;
        double[] dd = ((Double4x2Impl) dest).data;
        var _sv0 = DoubleVector.broadcast(COL_SPECIES, scalar);
        var _col1 = _sv0.mul(DoubleVector.fromArray(COL_SPECIES, sd, 4));
        _sv0.mul(DoubleVector.fromArray(COL_SPECIES, sd, 0)).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Multiply each component of this matrix by {@code scalar} and store the result in
     * {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param scalar the factor to multiply each component by
     * @param dest the destination
     * @return dest
     */
    public Double4x2 mul(double scalar, @Mutated Double4x2 dest) {
        if (COL_NARROW) return mul_narrow(scalar, dest);
        if (this.properties >= Joml.BIT_IDENTITY) return mul_identity(scalar, dest);
        return mul_general(scalar, dest);
    }

    /**
     * Multiply each component of this matrix by {@code scalar}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param scalar the factor to multiply each component by
     * @return this (a new instance when {@code Joml.RETURN_NEW} is enabled)
     */
    @Mutated public Double4x2 mul(double scalar) {
        if (COL_NARROW) return mul_narrow(scalar);
        if (Joml.RETURN_NEW) return mul(scalar, Joml.double4x2());
        if (this.properties >= Joml.BIT_IDENTITY) {
            double[] dd = this.data;
            dd[0] = scalar;
            dd[5] = scalar;
            this.properties = 0;
            return this;
        }
        return mul_general(scalar, this);
    }

    /**
     * Negate this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public Double4x2 negate(@Mutated Double4x2 dest) {
        if (COL_NARROW) return negate_narrow(dest);
        double[] sd = this.data;
        double[] dd = ((Double4x2Impl) dest).data;
        var _col1 = DoubleVector.fromArray(COL_SPECIES, sd, 4).neg();
        DoubleVector.fromArray(COL_SPECIES, sd, 0).neg().intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Subtract {@code other} from this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the matrix to subtract
     * @param dest the destination
     * @return dest
     */
    public Double4x2 sub(Double4x2R other, @Mutated Double4x2 dest) {
        if (COL_NARROW) return sub_narrow(other, dest);
        double[] sd = this.data;
        double[] otherData = ((Double4x2Impl) other).data;
        double[] dd = ((Double4x2Impl) dest).data;
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _lanes = _sp.length();
        int _i = 0;
        for (; _i + _lanes <= 8; _i += _lanes) {
            DoubleVector.fromArray(_sp, sd, _i).sub(DoubleVector.fromArray(_sp, otherData, _i)).intoArray(dd, _i);
        }
        for (; _i < 8; _i++) {
            dd[_i] = sd[_i] - otherData[_i];
        }
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Subtract ({@code m00}, {@code m01}, {@code m10}, {@code m11}, {@code m20}, {@code m21},
     * {@code m30}, {@code m31}) from this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m20 the element in row 2, column 0 of the matrix
     * @param m21 the element in row 2, column 1 of the matrix
     * @param m30 the element in row 3, column 0 of the matrix
     * @param m31 the element in row 3, column 1 of the matrix
     * @param dest the destination
     * @return dest
     */
    public Double4x2 sub(double m00, double m01, double m10, double m11, double m20, double m21, double m30, double m31, @Mutated Double4x2 dest) {
        if (COL_NARROW) return sub_narrow(m00, m01, m10, m11, m20, m21, m30, m31, dest);
        double[] sd = this.data;
        double[] dd = ((Double4x2Impl) dest).data;
        var _col1 = DoubleVector.fromArray(COL_SPECIES, sd, 4).sub(DoubleVector.zero(COL_SPECIES).withLane(0, m01).withLane(1, m11).withLane(2, m21).withLane(3, m31));
        DoubleVector.fromArray(COL_SPECIES, sd, 0).sub(DoubleVector.zero(COL_SPECIES).withLane(0, m00).withLane(1, m10).withLane(2, m20).withLane(3, m30)).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Set this matrix to the given values.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param v the matrix to copy
     * @return this
     */
    @Mutated public Double4x2 set(Double4x2R v) {
        if (COL_NARROW) return set_narrow(v);
        double[] dd = this.data;
        double[] vData = ((Double4x2Impl) v).data;
        var _col1 = DoubleVector.fromArray(COL_SPECIES, vData, 4);
        DoubleVector.fromArray(COL_SPECIES, vData, 0).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        this.properties = ((Double4x2Impl) v).properties;
        return this;
    }

    /**
     * Set this matrix to the given values.
     * <p>
     * Valid input: the package defaults apply.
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
    @Mutated public Double4x2 set(double m00, double m01, double m10, double m11, double m20, double m21, double m30, double m31) {
        double[] dd = this.data;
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
     * Convert this matrix to {@code float} precision and store the result in {@code dest}.
     * <p>
     * The conversion may lose precision or range.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public Float4x2 toFloat(@Mutated Float4x2 dest) {
        double[] sd = this.data;
        float[] dd = ((Float4x2Impl) dest).data;
        dd[0] = (float) sd[0];
        dd[1] = (float) sd[1];
        dd[2] = (float) sd[2];
        dd[3] = (float) sd[3];
        dd[4] = (float) sd[4];
        dd[5] = (float) sd[5];
        dd[6] = (float) sd[6];
        dd[7] = (float) sd[7];
        ((Float4x2Impl) dest).properties = this.properties;
        return dest;
    }

    /**
     * Set this matrix to the identity.
     * <p>
     * Valid input: no input required.
     *
     * @return this
     */
    @Mutated public Double4x2 makeIdentity() {
        if (COL_NARROW) return makeIdentity_narrow();
        double[] dd = this.data;
        double[] _DATA_0 = DATA_0;
        if (DoubleVector.SPECIES_PREFERRED.length() >= 8) {
            DoubleVector.fromArray(DoubleVector.SPECIES_512, _DATA_0, 0).intoArray(dd, 0);
        } else {
            DoubleVector.fromArray(COL_SPECIES, _DATA_0, 0).intoArray(dd, 0);
            DoubleVector.fromArray(COL_SPECIES, _DATA_0, 4).intoArray(dd, 4);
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
     * shows when this component is much larger in magnitude than the other one (1e17 towards 1 ends
     * at 0).
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the matrix to interpolate towards
     * @param t the interpolation factor, typically within {@code [0, 1]}
     * @param dest the destination
     * @return dest
     */
    public Double4x2 lerp(Double4x2R other, double t, @Mutated Double4x2 dest) {
        if (COL_NARROW) return lerp_narrow(other, t, dest);
        if (SimdMath.USE_FMA) return lerp_fma(other, t, dest);
        return lerp_mulAdd(other, t, dest);
    }

    private Double4x2 lerp_fma(Double4x2R other, double t, @Mutated Double4x2 dest) {
        double[] sd = this.data;
        double[] otherData = ((Double4x2Impl) other).data;
        double[] dd = ((Double4x2Impl) dest).data;
        var _sv0 = DoubleVector.broadcast(COL_SPECIES, t);
        var _sv1 = DoubleVector.fromArray(COL_SPECIES, sd, 0);
        var _sv2 = DoubleVector.fromArray(COL_SPECIES, sd, 4);
        var _col1 = _sv0.fma(DoubleVector.fromArray(COL_SPECIES, otherData, 4).sub(_sv2), _sv2);
        _sv0.fma(DoubleVector.fromArray(COL_SPECIES, otherData, 0).sub(_sv1), _sv1).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Double4x2Impl) dest).properties = this.properties & ((Double4x2Impl) other).properties;
        return dest;
    }

    private Double4x2 lerp_mulAdd(Double4x2R other, double t, @Mutated Double4x2 dest) {
        double[] sd = this.data;
        double[] otherData = ((Double4x2Impl) other).data;
        double[] dd = ((Double4x2Impl) dest).data;
        var _sv0 = DoubleVector.broadcast(COL_SPECIES, t);
        var _sv1 = DoubleVector.fromArray(COL_SPECIES, sd, 0);
        var _sv2 = DoubleVector.fromArray(COL_SPECIES, sd, 4);
        var _col1 = _sv0.mul(DoubleVector.fromArray(COL_SPECIES, otherData, 4).sub(_sv2)).add(_sv2);
        _sv0.mul(DoubleVector.fromArray(COL_SPECIES, otherData, 0).sub(_sv1)).add(_sv1).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Double4x2Impl) dest).properties = this.properties & ((Double4x2Impl) other).properties;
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
     * shows when this component is much larger in magnitude than the other one (1e17 towards 1 ends
     * at 0).
     * <p>
     * Valid input: the package defaults apply.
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
     * @param dest the destination
     * @return dest
     */
    public Double4x2 lerp(double m00, double m01, double m10, double m11, double m20, double m21, double m30, double m31, double t, @Mutated Double4x2 dest) {
        if (COL_NARROW) return lerp_narrow(m00, m01, m10, m11, m20, m21, m30, m31, t, dest);
        if (SimdMath.USE_FMA) {
            double[] sd = this.data;
            double[] dd = ((Double4x2Impl) dest).data;
            var _sv0 = DoubleVector.broadcast(COL_SPECIES, t);
            var _sv1 = DoubleVector.fromArray(COL_SPECIES, sd, 0);
            var _sv2 = DoubleVector.fromArray(COL_SPECIES, sd, 4);
            _sv0.fma(DoubleVector.zero(COL_SPECIES).withLane(0, m00).withLane(1, m10).withLane(2, m20).withLane(3, m30).sub(_sv1), _sv1).intoArray(dd, 0);
            _sv0.fma(DoubleVector.zero(COL_SPECIES).withLane(0, m01).withLane(1, m11).withLane(2, m21).withLane(3, m31).sub(_sv2), _sv2).intoArray(dd, 4);
            ((Double4x2Impl) dest).properties = 0;
            return dest;
        }
        return lerp_mulAdd(m00, m01, m10, m11, m20, m21, m30, m31, t, dest);
    }

    private Double4x2 lerp_mulAdd(double m00, double m01, double m10, double m11, double m20, double m21, double m30, double m31, double t, @Mutated Double4x2 dest) {
        double[] sd = this.data;
        double[] dd = ((Double4x2Impl) dest).data;
        var _sv0 = DoubleVector.broadcast(COL_SPECIES, t);
        var _sv1 = DoubleVector.fromArray(COL_SPECIES, sd, 0);
        var _sv2 = DoubleVector.fromArray(COL_SPECIES, sd, 4);
        _sv0.mul(DoubleVector.zero(COL_SPECIES).withLane(0, m00).withLane(1, m10).withLane(2, m20).withLane(3, m30).sub(_sv1)).add(_sv1).intoArray(dd, 0);
        _sv0.mul(DoubleVector.zero(COL_SPECIES).withLane(0, m01).withLane(1, m11).withLane(2, m21).withLane(3, m31).sub(_sv2)).add(_sv2).intoArray(dd, 4);
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    private Double4x2 mul_identity_fma(Double2x2R right, @Mutated Double4x2 dest) {
        double[] sd = this.data;
        double[] rightData = ((Double2x2Impl) right).data;
        double[] dd = ((Double4x2Impl) dest).data;
        VectorSpecies<Double> _COL_SPECIES = COL_SPECIES;
        var _sv0 = DoubleVector.fromArray(_COL_SPECIES, sd, 0);
        var _sv1 = DoubleVector.fromArray(_COL_SPECIES, sd, 4);
        var _col1 = DoubleVector.broadcast(_COL_SPECIES, rightData[2]).fma(_sv0, DoubleVector.broadcast(_COL_SPECIES, rightData[3]).mul(_sv1));
        DoubleVector.broadcast(_COL_SPECIES, rightData[0]).fma(_sv0, DoubleVector.broadcast(_COL_SPECIES, rightData[1]).mul(_sv1)).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Double4x2Impl) dest).properties = (((Double2x2Impl) right).properties & Joml.UNIQUE_IDENTITY) != 0 ? Joml.BIT_IDENTITY : 0;
        return dest;
    }

    private Double4x2 mul_identity_mulAdd(Double2x2R right, @Mutated Double4x2 dest) {
        double[] sd = this.data;
        double[] rightData = ((Double2x2Impl) right).data;
        double[] dd = ((Double4x2Impl) dest).data;
        VectorSpecies<Double> _COL_SPECIES = COL_SPECIES;
        var _sv0 = DoubleVector.fromArray(_COL_SPECIES, sd, 0);
        var _sv1 = DoubleVector.fromArray(_COL_SPECIES, sd, 4);
        var _col1 = DoubleVector.broadcast(_COL_SPECIES, rightData[2]).mul(_sv0).add(DoubleVector.broadcast(_COL_SPECIES, rightData[3]).mul(_sv1));
        DoubleVector.broadcast(_COL_SPECIES, rightData[0]).mul(_sv0).add(DoubleVector.broadcast(_COL_SPECIES, rightData[1]).mul(_sv1)).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Double4x2Impl) dest).properties = (((Double2x2Impl) right).properties & Joml.UNIQUE_IDENTITY) != 0 ? Joml.BIT_IDENTITY : 0;
        return dest;
    }

    /**
     * Multiply this matrix by {@code right} and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the other
     * operand. In {@code M * R * v}, {@code R} acts first.
     * <p>
     * This is the plain 4x2 * 2x2 matrix product: the inner dimensions meet, no operand is
     * extended.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param right the right operand
     * @param dest the destination
     * @return dest
     */
    public Double4x2 mul(Double2x2R right, @Mutated Double4x2 dest) {
        if (COL_NARROW) return mul_narrow(right, dest);
        if (this.properties >= Joml.BIT_IDENTITY) {
            if (SimdMath.USE_FMA) return mul_identity_fma(right, dest);
            return mul_identity_mulAdd(right, dest);
        }
        VectorSpecies<Double> _COL_SPECIES = COL_SPECIES;
        if (SimdMath.USE_FMA) {
            double[] sd = this.data;
            double[] rightData = ((Double2x2Impl) right).data;
            double[] dd = ((Double4x2Impl) dest).data;
            var _sv0 = DoubleVector.fromArray(_COL_SPECIES, sd, 0);
            var _sv1 = DoubleVector.fromArray(_COL_SPECIES, sd, 4);
            var _col1 = DoubleVector.broadcast(_COL_SPECIES, rightData[2]).fma(_sv0, DoubleVector.broadcast(_COL_SPECIES, rightData[3]).mul(_sv1));
            DoubleVector.broadcast(_COL_SPECIES, rightData[0]).fma(_sv0, DoubleVector.broadcast(_COL_SPECIES, rightData[1]).mul(_sv1)).intoArray(dd, 0);
            _col1.intoArray(dd, 4);
            ((Double4x2Impl) dest).properties = 0;
            return dest;
        }
        double[] sd = this.data;
        double[] rightData = ((Double2x2Impl) right).data;
        double[] dd = ((Double4x2Impl) dest).data;
        var _sv0 = DoubleVector.fromArray(_COL_SPECIES, sd, 0);
        var _sv1 = DoubleVector.fromArray(_COL_SPECIES, sd, 4);
        var _col1 = DoubleVector.broadcast(_COL_SPECIES, rightData[2]).mul(_sv0).add(DoubleVector.broadcast(_COL_SPECIES, rightData[3]).mul(_sv1));
        DoubleVector.broadcast(_COL_SPECIES, rightData[0]).mul(_sv0).add(DoubleVector.broadcast(_COL_SPECIES, rightData[1]).mul(_sv1)).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Multiply this matrix by {@code right}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the other
     * operand. In {@code M * R * v}, {@code R} acts first.
     * <p>
     * This is the plain 4x2 * 2x2 matrix product: the inner dimensions meet, no operand is
     * extended.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param right the right operand
     * @return this (a new instance when {@code Joml.RETURN_NEW} is enabled)
     */
    @Mutated public Double4x2 mul(Double2x2R right) {
        if (COL_NARROW) return mul_narrow(right);
        if (Joml.RETURN_NEW) return mul(right, Joml.double4x2());
        if (this.properties >= Joml.BIT_IDENTITY) {
            if (SimdMath.USE_FMA) return mul_identity_fma(right, this);
            return mul_identity_mulAdd(right, this);
        }
        VectorSpecies<Double> _COL_SPECIES = COL_SPECIES;
        if (SimdMath.USE_FMA) {
            double[] sd = this.data;
            double[] rightData = ((Double2x2Impl) right).data;
            double[] dd = this.data;
            var _sv0 = DoubleVector.fromArray(_COL_SPECIES, sd, 0);
            var _sv1 = DoubleVector.fromArray(_COL_SPECIES, sd, 4);
            var _col1 = DoubleVector.broadcast(_COL_SPECIES, rightData[2]).fma(_sv0, DoubleVector.broadcast(_COL_SPECIES, rightData[3]).mul(_sv1));
            DoubleVector.broadcast(_COL_SPECIES, rightData[0]).fma(_sv0, DoubleVector.broadcast(_COL_SPECIES, rightData[1]).mul(_sv1)).intoArray(dd, 0);
            _col1.intoArray(dd, 4);
            this.properties = 0;
            return this;
        }
        double[] sd = this.data;
        double[] rightData = ((Double2x2Impl) right).data;
        double[] dd = this.data;
        var _sv0 = DoubleVector.fromArray(_COL_SPECIES, sd, 0);
        var _sv1 = DoubleVector.fromArray(_COL_SPECIES, sd, 4);
        var _col1 = DoubleVector.broadcast(_COL_SPECIES, rightData[2]).mul(_sv0).add(DoubleVector.broadcast(_COL_SPECIES, rightData[3]).mul(_sv1));
        DoubleVector.broadcast(_COL_SPECIES, rightData[0]).mul(_sv0).add(DoubleVector.broadcast(_COL_SPECIES, rightData[1]).mul(_sv1)).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        this.properties = 0;
        return this;
    }

    private Double4x2 preMul_general_mulAdd(Double4x4R other, @Mutated Double4x2 dest) {
        double[] sd = this.data;
        double[] otherData = ((Double4x4Impl) other).data;
        double[] dd = ((Double4x2Impl) dest).data;
        VectorSpecies<Double> _COL_SPECIES = COL_SPECIES;
        var _sv0 = DoubleVector.fromArray(_COL_SPECIES, otherData, 12);
        var _sv1 = DoubleVector.fromArray(_COL_SPECIES, otherData, 8);
        var _sv2 = DoubleVector.fromArray(_COL_SPECIES, otherData, 0);
        var _sv3 = DoubleVector.fromArray(_COL_SPECIES, otherData, 4);
        var _col1 = _sv0.mul(DoubleVector.broadcast(_COL_SPECIES, sd[7])).add(_sv1.mul(DoubleVector.broadcast(_COL_SPECIES, sd[6])).add(_sv2.mul(DoubleVector.broadcast(_COL_SPECIES, sd[4])).add(_sv3.mul(DoubleVector.broadcast(_COL_SPECIES, sd[5])))));
        _sv0.mul(DoubleVector.broadcast(_COL_SPECIES, sd[3])).add(_sv1.mul(DoubleVector.broadcast(_COL_SPECIES, sd[2])).add(_sv2.mul(DoubleVector.broadcast(_COL_SPECIES, sd[0])).add(_sv3.mul(DoubleVector.broadcast(_COL_SPECIES, sd[1]))))).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Pre-multiply the transformation {@code other} onto this matrix and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code T * M}, where {@code M} is this matrix and {@code T} is the given
     * transformation. In {@code T * M * v}, {@code T} acts last.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the left operand
     * @param dest the destination
     * @return dest
     */
    public Double4x2 preMul(Double4x4R other, @Mutated Double4x2 dest) {
        if (COL_NARROW) return preMul_narrow(other, dest);
        VectorSpecies<Double> _COL_SPECIES = COL_SPECIES;
        if (this.properties >= Joml.BIT_IDENTITY) {
            double[] otherData = ((Double4x4Impl) other).data;
            double[] dd = ((Double4x2Impl) dest).data;
            var _col1 = DoubleVector.fromArray(_COL_SPECIES, otherData, 4);
            DoubleVector.fromArray(_COL_SPECIES, otherData, 0).intoArray(dd, 0);
            _col1.intoArray(dd, 4);
            ((Double4x2Impl) dest).properties = (((Double4x4Impl) other).properties & Joml.UNIQUE_IDENTITY) != 0 ? Joml.BIT_IDENTITY : 0;
            return dest;
        }
        if (SimdMath.USE_FMA) {
            double[] sd = this.data;
            double[] otherData = ((Double4x4Impl) other).data;
            double[] dd = ((Double4x2Impl) dest).data;
            var _sv0 = DoubleVector.fromArray(_COL_SPECIES, otherData, 12);
            var _sv1 = DoubleVector.fromArray(_COL_SPECIES, otherData, 8);
            var _sv2 = DoubleVector.fromArray(_COL_SPECIES, otherData, 0);
            var _sv3 = DoubleVector.fromArray(_COL_SPECIES, otherData, 4);
            var _col1 = _sv0.fma(DoubleVector.broadcast(_COL_SPECIES, sd[7]), _sv1.fma(DoubleVector.broadcast(_COL_SPECIES, sd[6]), _sv2.fma(DoubleVector.broadcast(_COL_SPECIES, sd[4]), _sv3.mul(DoubleVector.broadcast(_COL_SPECIES, sd[5])))));
            _sv0.fma(DoubleVector.broadcast(_COL_SPECIES, sd[3]), _sv1.fma(DoubleVector.broadcast(_COL_SPECIES, sd[2]), _sv2.fma(DoubleVector.broadcast(_COL_SPECIES, sd[0]), _sv3.mul(DoubleVector.broadcast(_COL_SPECIES, sd[1]))))).intoArray(dd, 0);
            _col1.intoArray(dd, 4);
            ((Double4x2Impl) dest).properties = 0;
            return dest;
        }
        return preMul_general_mulAdd(other, dest);
    }

    /**
     * Pre-multiply the transformation {@code other} onto this matrix.
     * <p>
     * The result is {@code T * M}, where {@code M} is this matrix and {@code T} is the given
     * transformation. In {@code T * M * v}, {@code T} acts last.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the left operand
     * @return this (a new instance when {@code Joml.RETURN_NEW} is enabled)
     */
    @Mutated public Double4x2 preMul(Double4x4R other) {
        if (COL_NARROW) return preMul_narrow(other);
        if (Joml.RETURN_NEW) return preMul(other, Joml.double4x2());
        VectorSpecies<Double> _COL_SPECIES = COL_SPECIES;
        if (this.properties >= Joml.BIT_IDENTITY) {
            double[] otherData = ((Double4x4Impl) other).data;
            double[] dd = this.data;
            var _col1 = DoubleVector.fromArray(_COL_SPECIES, otherData, 4);
            DoubleVector.fromArray(_COL_SPECIES, otherData, 0).intoArray(dd, 0);
            _col1.intoArray(dd, 4);
            this.properties = (((Double4x4Impl) other).properties & Joml.UNIQUE_IDENTITY) != 0 ? Joml.BIT_IDENTITY : 0;
            return this;
        }
        if (SimdMath.USE_FMA) {
            double[] sd = this.data;
            double[] otherData = ((Double4x4Impl) other).data;
            double[] dd = this.data;
            var _sv0 = DoubleVector.fromArray(_COL_SPECIES, otherData, 12);
            var _sv1 = DoubleVector.fromArray(_COL_SPECIES, otherData, 8);
            var _sv2 = DoubleVector.fromArray(_COL_SPECIES, otherData, 0);
            var _sv3 = DoubleVector.fromArray(_COL_SPECIES, otherData, 4);
            var _col1 = _sv0.fma(DoubleVector.broadcast(_COL_SPECIES, sd[7]), _sv1.fma(DoubleVector.broadcast(_COL_SPECIES, sd[6]), _sv2.fma(DoubleVector.broadcast(_COL_SPECIES, sd[4]), _sv3.mul(DoubleVector.broadcast(_COL_SPECIES, sd[5])))));
            _sv0.fma(DoubleVector.broadcast(_COL_SPECIES, sd[3]), _sv1.fma(DoubleVector.broadcast(_COL_SPECIES, sd[2]), _sv2.fma(DoubleVector.broadcast(_COL_SPECIES, sd[0]), _sv3.mul(DoubleVector.broadcast(_COL_SPECIES, sd[1]))))).intoArray(dd, 0);
            _col1.intoArray(dd, 4);
            this.properties = 0;
            return this;
        }
        return preMul_general_mulAdd(other, this);
    }

    /**
     * Add {@code other} scaled by {@code weight} to this matrix and store the result in
     * {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param other the matrix to scale and add
     * @param weight the factor to scale {@code other} by before adding
     * @param dest the destination
     * @return dest
     */
    public Double4x2 addScaled(Double4x2R other, double weight, @Mutated Double4x2 dest) {
        if (COL_NARROW) return addScaled_narrow(other, weight, dest);
        if (SimdMath.USE_FMA) return addScaled_fma(other, weight, dest);
        return addScaled_mulAdd(other, weight, dest);
    }

    private Double4x2 addScaled_fma(Double4x2R other, double weight, @Mutated Double4x2 dest) {
        double[] sd = this.data;
        double[] otherData = ((Double4x2Impl) other).data;
        double[] dd = ((Double4x2Impl) dest).data;
        var _sv0 = DoubleVector.broadcast(COL_SPECIES, weight);
        var _col1 = _sv0.fma(DoubleVector.fromArray(COL_SPECIES, otherData, 4), DoubleVector.fromArray(COL_SPECIES, sd, 4));
        _sv0.fma(DoubleVector.fromArray(COL_SPECIES, otherData, 0), DoubleVector.fromArray(COL_SPECIES, sd, 0)).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    private Double4x2 addScaled_mulAdd(Double4x2R other, double weight, @Mutated Double4x2 dest) {
        double[] sd = this.data;
        double[] otherData = ((Double4x2Impl) other).data;
        double[] dd = ((Double4x2Impl) dest).data;
        var _sv0 = DoubleVector.broadcast(COL_SPECIES, weight);
        var _col1 = _sv0.mul(DoubleVector.fromArray(COL_SPECIES, otherData, 4)).add(DoubleVector.fromArray(COL_SPECIES, sd, 4));
        _sv0.mul(DoubleVector.fromArray(COL_SPECIES, otherData, 0)).add(DoubleVector.fromArray(COL_SPECIES, sd, 0)).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Add ({@code m00}, {@code m01}, {@code m10}, {@code m11}, {@code m20}, {@code m21},
     * {@code m30}, {@code m31}) scaled by {@code weight} to this matrix and store the result in
     * {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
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
     * @param dest the destination
     * @return dest
     */
    public Double4x2 addScaled(double m00, double m01, double m10, double m11, double m20, double m21, double m30, double m31, double weight, @Mutated Double4x2 dest) {
        if (COL_NARROW) return addScaled_narrow(m00, m01, m10, m11, m20, m21, m30, m31, weight, dest);
        VectorSpecies<Double> _COL_SPECIES = COL_SPECIES;
        if (SimdMath.USE_FMA) {
            double[] sd = this.data;
            double[] dd = ((Double4x2Impl) dest).data;
            var _sv0 = DoubleVector.broadcast(_COL_SPECIES, weight);
            var _col1 = _sv0.fma(DoubleVector.zero(_COL_SPECIES).withLane(0, m01).withLane(1, m11).withLane(2, m21).withLane(3, m31), DoubleVector.fromArray(_COL_SPECIES, sd, 4));
            _sv0.fma(DoubleVector.zero(_COL_SPECIES).withLane(0, m00).withLane(1, m10).withLane(2, m20).withLane(3, m30), DoubleVector.fromArray(_COL_SPECIES, sd, 0)).intoArray(dd, 0);
            _col1.intoArray(dd, 4);
            ((Double4x2Impl) dest).properties = 0;
            return dest;
        }
        double[] sd = this.data;
        double[] dd = ((Double4x2Impl) dest).data;
        var _sv0 = DoubleVector.broadcast(_COL_SPECIES, weight);
        var _col1 = _sv0.mul(DoubleVector.zero(_COL_SPECIES).withLane(0, m01).withLane(1, m11).withLane(2, m21).withLane(3, m31)).add(DoubleVector.fromArray(_COL_SPECIES, sd, 4));
        _sv0.mul(DoubleVector.zero(_COL_SPECIES).withLane(0, m00).withLane(1, m10).withLane(2, m20).withLane(3, m30)).add(DoubleVector.fromArray(_COL_SPECIES, sd, 0)).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Compute the matrix-vector product {@code this * v} and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param v the right operand of the product
     * @param dest the destination
     * @return dest
     */
    public Double4 mul(Double2R v, @Mutated Double4 dest) {
        double[] vData = ((Double2Impl) v).data;
        if (COL_NARROW) return mul_narrow(v, dest);
        double vX = vData[0];
        double vY = vData[1];
        if (SimdMath.USE_FMA) return mul_identity_fma(vX, vY, dest);
        return mul_identity_mulAdd(vX, vY, dest);
    }

    private Double4 mul_identity_fma(double vX, double vY, @Mutated Double4 dest) {
        double[] sd = this.data;
        double[] dd = ((Double4Impl) dest).data;
        DoubleVector.fromArray(COL_SPECIES, sd, 0).fma(DoubleVector.broadcast(COL_SPECIES, vX), DoubleVector.fromArray(COL_SPECIES, sd, 4).mul(DoubleVector.broadcast(COL_SPECIES, vY))).intoArray(dd, 0);
        return dest;
    }

    private Double4 mul_identity_mulAdd(double vX, double vY, @Mutated Double4 dest) {
        double[] sd = this.data;
        double[] dd = ((Double4Impl) dest).data;
        DoubleVector.fromArray(COL_SPECIES, sd, 0).mul(DoubleVector.broadcast(COL_SPECIES, vX)).add(DoubleVector.fromArray(COL_SPECIES, sd, 4).mul(DoubleVector.broadcast(COL_SPECIES, vY))).intoArray(dd, 0);
        return dest;
    }

    /**
     * Compute the matrix-vector product {@code this * v} and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY)}
     * @param vY the {@code y} component of the vector {@code (vX, vY)}
     * @param dest the destination
     * @return dest
     */
    public Double4 mul(double vX, double vY, @Mutated Double4 dest) {
        if (COL_NARROW) return mul_narrow(vX, vY, dest);
        if (SimdMath.USE_FMA) return mul_identity_fma(vX, vY, dest);
        return mul_identity_mulAdd(vX, vY, dest);
    }

    public double m00() { return data[0]; }
    public double m01() { return data[4]; }
    public double m10() { return data[1]; }
    public double m11() { return data[5]; }
    public double m20() { return data[2]; }
    public double m21() { return data[6]; }
    public double m30() { return data[3]; }
    public double m31() { return data[7]; }

    @Override public String toString() {
        return "Double4x2(\n    " + this.data[0] + ", " + this.data[4] + "\n    " + this.data[1] + ", " + this.data[5] + "\n    " + this.data[2] + ", " + this.data[6] + "\n    " + this.data[3] + ", " + this.data[7] + "\n)";
    }

    @Override public boolean equals(@org.jspecify.annotations.Nullable Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Double4x2Impl)) return false;
        Double4x2Impl o = (Double4x2Impl) obj;
        return java.util.Arrays.equals(data, o.data);
    }

    @Override public int hashCode() {
        return java.util.Arrays.hashCode(data);
    }

    @Override public boolean isFinite() {
        return Double.isFinite(data[0])
            && Double.isFinite(data[1])
            && Double.isFinite(data[2])
            && Double.isFinite(data[3])
            && Double.isFinite(data[4])
            && Double.isFinite(data[5])
            && Double.isFinite(data[6])
            && Double.isFinite(data[7]);
    }

    @Override public boolean isNaN() {
        return Double.isNaN(data[0])
            || Double.isNaN(data[1])
            || Double.isNaN(data[2])
            || Double.isNaN(data[3])
            || Double.isNaN(data[4])
            || Double.isNaN(data[5])
            || Double.isNaN(data[6])
            || Double.isNaN(data[7]);
    }

    @Override public boolean equalsEpsilon(Double4x2R other, double epsilon) {
        double[] otherData = ((Double4x2Impl) other).data;
        double[] sd = this.data;
        return java.lang.Math.abs(sd[0] - otherData[0]) <= epsilon
            && java.lang.Math.abs(sd[4] - otherData[4]) <= epsilon
            && java.lang.Math.abs(sd[1] - otherData[1]) <= epsilon
            && java.lang.Math.abs(sd[5] - otherData[5]) <= epsilon
            && java.lang.Math.abs(sd[2] - otherData[2]) <= epsilon
            && java.lang.Math.abs(sd[6] - otherData[6]) <= epsilon
            && java.lang.Math.abs(sd[3] - otherData[3]) <= epsilon
            && java.lang.Math.abs(sd[7] - otherData[7]) <= epsilon;
    }

    public double[] storeCM(@Mutated double[] dest, int offset) {
        if (COL_NARROW) {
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
        double[] d = this.data;
        if (DoubleVector.SPECIES_PREFERRED.length() >= 8) {
            DoubleVector.fromArray(DoubleVector.SPECIES_512, d, 0).intoArray(dest, offset);
        } else {
            DoubleVector.fromArray(COL_SPECIES, d, 0).intoArray(dest, offset);
            DoubleVector.fromArray(COL_SPECIES, d, 4).intoArray(dest, offset + 4);
        }
        return dest;
    }

    @Mutated public Double4x2 loadCM(double[] src, int offset) {
        if (COL_NARROW) {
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
        double[] d = this.data;
        if (DoubleVector.SPECIES_PREFERRED.length() >= 8) {
            DoubleVector.fromArray(DoubleVector.SPECIES_512, src, offset).intoArray(d, 0);
        } else {
            DoubleVector.fromArray(COL_SPECIES, src, offset).intoArray(d, 0);
            DoubleVector.fromArray(COL_SPECIES, src, offset + 4).intoArray(d, 4);
        }
        this.properties = determineProperties();
        return this;
    }

    public DoubleBuffer storeCMAbsolute(int index, @Mutated DoubleBuffer buf) {
        if (COL_NARROW) return StoreLoad.BB_OPS.storeCMAbsolute(this, index, buf);
        if (!buf.hasArray()) return StoreLoad.BB_OPS.storeCMAbsolute(this, index, buf);
        java.util.Objects.checkFromIndexSize(index, 8, buf.limit());
        double[] d = this.data;
        double[] arr = buf.array();
        int off = buf.arrayOffset() + index;
        if (DoubleVector.SPECIES_PREFERRED.length() >= 8) {
            DoubleVector.fromArray(DoubleVector.SPECIES_512, d, 0).intoArray(arr, off);
        } else {
            DoubleVector.fromArray(COL_SPECIES, d, 0).intoArray(arr, off);
            DoubleVector.fromArray(COL_SPECIES, d, 4).intoArray(arr, off + 4);
        }
        return buf;
    }

    @Mutated public Double4x2 loadCMAbsolute(int index, DoubleBuffer buf) {
        if (COL_NARROW) return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf);
        if (!buf.hasArray()) return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf);
        java.util.Objects.checkFromIndexSize(index, 8, buf.limit());
        double[] d = this.data;
        double[] arr = buf.array();
        int off = buf.arrayOffset() + index;
        if (DoubleVector.SPECIES_PREFERRED.length() >= 8) {
            DoubleVector.fromArray(DoubleVector.SPECIES_512, arr, off).intoArray(d, 0);
        } else {
            DoubleVector.fromArray(COL_SPECIES, arr, off).intoArray(d, 0);
            DoubleVector.fromArray(COL_SPECIES, arr, off + 4).intoArray(d, 4);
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
        if (buf.remaining() < 64) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMAbsolute(this, pos, buf);
        buf.position(pos + 64);
        return buf;
    }

    @Mutated public Double4x2 loadCM(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, buf.position(), buf);
    }

    @Mutated public Double4x2 loadCMAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf);
    }

    @Mutated public Double4x2 loadCMRelative(ByteBuffer buf) {
        if (buf.remaining() < 64) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMAbsolute(this, pos, buf);
        buf.position(pos + 64);
        return this;
    }

    public Double4x2 storeCMUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeCMUnsafe(this, address);
    }

    @Mutated public Double4x2 loadCMUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadCMUnsafe(this, address);
    }

    private boolean storeCMLanes(MemorySegment dest, long offset) {
        byte[] b = HeapSegments.laneBytes(dest, true);
        if (b == null) return false;
        int at = HeapSegments.index(dest, offset, 64);
        double[] d = this.data;
        if (DoubleVector.SPECIES_PREFERRED.length() >= 8) {
            DoubleVector.fromArray(DoubleVector.SPECIES_512, d, 0).reinterpretAsBytes().intoArray(b, at);
        } else {
            DoubleVector.fromArray(COL_SPECIES, d, 0).reinterpretAsBytes().intoArray(b, at);
            DoubleVector.fromArray(COL_SPECIES, d, 4).reinterpretAsBytes().intoArray(b, at + 32);
        }
        return true;
    }

    public MemorySegment storeCM(long offset, @Mutated MemorySegment dest) {
        if (COL_NARROW) return StoreLoad.SEG_OPS.storeCM(this, offset, dest);
        if (!dest.isNative() && storeCMLanes(dest, offset)) return dest;
        double[] d = this.data;
        if (DoubleVector.SPECIES_PREFERRED.length() >= 8) {
            DoubleVector.fromArray(DoubleVector.SPECIES_512, d, 0).intoMemorySegment(dest, offset, ByteOrder.nativeOrder());
        } else {
            DoubleVector.fromArray(COL_SPECIES, d, 0).intoMemorySegment(dest, offset, ByteOrder.nativeOrder());
            DoubleVector.fromArray(COL_SPECIES, d, 4).intoMemorySegment(dest, offset + 32L, ByteOrder.nativeOrder());
        }
        return dest;
    }

    private boolean loadCMLanes(MemorySegment src, long offset) {
        byte[] b = HeapSegments.laneBytes(src, false);
        if (b == null) return false;
        int at = HeapSegments.index(src, offset, 64);
        double[] d = this.data;
        if (DoubleVector.SPECIES_PREFERRED.length() >= 8) {
            ByteVector.fromArray(ByteVector.SPECIES_512, b, at).reinterpretAsDoubles().intoArray(d, 0);
        } else {
            ByteVector.fromArray(ByteVector.SPECIES_256, b, at).reinterpretAsDoubles().intoArray(d, 0);
            ByteVector.fromArray(ByteVector.SPECIES_256, b, at + 32).reinterpretAsDoubles().intoArray(d, 4);
        }
        this.properties = determineProperties();
        return true;
    }

    @Mutated public Double4x2 loadCM(long offset, MemorySegment src) {
        if (COL_NARROW) return StoreLoad.SEG_OPS.loadCM(this, offset, src);
        if (!src.isNative() && loadCMLanes(src, offset)) return this;
        double[] d = this.data;
        if (DoubleVector.SPECIES_PREFERRED.length() >= 8) {
            DoubleVector.fromMemorySegment(DoubleVector.SPECIES_512, src, offset, ByteOrder.nativeOrder()).intoArray(d, 0);
        } else {
            DoubleVector.fromMemorySegment(COL_SPECIES, src, offset, ByteOrder.nativeOrder()).intoArray(d, 0);
            DoubleVector.fromMemorySegment(COL_SPECIES, src, offset + 32L, ByteOrder.nativeOrder()).intoArray(d, 4);
        }
        this.properties = determineProperties();
        return this;
    }

    public float[] storeCM(@Mutated float[] dest, int offset) {
        dest[offset] = (float) this.data[0];
        dest[offset + 1] = (float) this.data[1];
        dest[offset + 2] = (float) this.data[2];
        dest[offset + 3] = (float) this.data[3];
        dest[offset + 4] = (float) this.data[4];
        dest[offset + 5] = (float) this.data[5];
        dest[offset + 6] = (float) this.data[6];
        dest[offset + 7] = (float) this.data[7];
        return dest;
    }

    @Mutated public Double4x2 loadCM(float[] src, int offset) {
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

    @Mutated public Double4x2 loadCM(FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, buf.position(), buf);
    }

    @Mutated public Double4x2 loadCMAbsolute(int index, FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf);
    }

    @Mutated public Double4x2 loadCMRelative(FloatBuffer buf) {
        if (buf.remaining() < 8) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMAbsolute(this, pos, buf);
        buf.position(pos + 8);
        return this;
    }

    public ByteBuffer storeCMFloat(@Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeCMFloatAbsolute(this, buf.position(), buf);
    }

    public ByteBuffer storeCMFloatAbsolute(int index, @Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeCMFloatAbsolute(this, index, buf);
    }

    public ByteBuffer storeCMFloatRelative(@Mutated ByteBuffer buf) {
        if (buf.remaining() < 32) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMFloatAbsolute(this, pos, buf);
        buf.position(pos + 32);
        return buf;
    }

    @Mutated public Double4x2 loadCMFloat(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadCMFloatAbsolute(this, buf.position(), buf);
    }

    @Mutated public Double4x2 loadCMFloatAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadCMFloatAbsolute(this, index, buf);
    }

    @Mutated public Double4x2 loadCMFloatRelative(ByteBuffer buf) {
        if (buf.remaining() < 32) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMFloatAbsolute(this, pos, buf);
        buf.position(pos + 32);
        return this;
    }

    public Double4x2 storeCMFloatUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeCMFloatUnsafe(this, address);
    }

    @Mutated public Double4x2 loadCMFloatUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadCMFloatUnsafe(this, address);
    }

    public MemorySegment storeCMFloat(@Mutated MemorySegment dest) { return StoreLoad.SEG_OPS.storeCMFloat(this, 0L, dest); }

    public MemorySegment storeCMFloat(long offset, @Mutated MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeCMFloat(this, offset, dest);
    }

    @Mutated public Double4x2 loadCMFloat(MemorySegment src) { return StoreLoad.SEG_OPS.loadCMFloat(this, 0L, src); }

    @Mutated public Double4x2 loadCMFloat(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.loadCMFloat(this, offset, src);
    }

    public double[] storeRM(@Mutated double[] dest, int offset) {
        if (dest == this.data) return storeRM_aliased(dest, offset);
        return storeRM_distinct(dest, offset);
    }

    private double[] storeRM_distinct(double[] dest, int offset) {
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

    private double[] storeRM_aliased(double[] dest, int offset) {
        double[] d = this.data;
        double t1 = d[1];
        double t2 = d[2];
        double t3 = d[3];
        double t4 = d[4];
        double t5 = d[5];
        double t6 = d[6];
        double t7 = d[7];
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

    @Mutated public Double4x2 loadRM(double[] src, int offset) {
        if (src == this.data) return loadRM_aliased(src, offset);
        return loadRM_distinct(src, offset);
    }

    private Double4x2 loadRM_distinct(double[] src, int offset) {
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

    private Double4x2 loadRM_aliased(double[] src, int offset) {
        double t1 = src[offset + 1];
        double t2 = src[offset + 2];
        double t3 = src[offset + 3];
        double t4 = src[offset + 4];
        double t5 = src[offset + 5];
        double t6 = src[offset + 6];
        double t7 = src[offset + 7];
        double[] d = this.data;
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

    @Mutated public Double4x2 loadRM(DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, buf.position(), buf);
    }

    @Mutated public Double4x2 loadRMAbsolute(int index, DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, index, buf);
    }

    @Mutated public Double4x2 loadRMRelative(DoubleBuffer buf) {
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
        if (buf.remaining() < 64) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRMAbsolute(this, pos, buf);
        buf.position(pos + 64);
        return buf;
    }

    @Mutated public Double4x2 loadRM(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, buf.position(), buf);
    }

    @Mutated public Double4x2 loadRMAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, index, buf);
    }

    @Mutated public Double4x2 loadRMRelative(ByteBuffer buf) {
        if (buf.remaining() < 64) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMAbsolute(this, pos, buf);
        buf.position(pos + 64);
        return this;
    }

    public Double4x2 storeRMUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeRMUnsafe(this, address);
    }

    @Mutated public Double4x2 loadRMUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadRMUnsafe(this, address);
    }

    public MemorySegment storeRM(@Mutated MemorySegment dest) { return StoreLoad.SEG_OPS.storeRM(this, 0L, dest); }

    public MemorySegment storeRM(long offset, @Mutated MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeRM(this, offset, dest);
    }

    @Mutated public Double4x2 loadRM(MemorySegment src) { return StoreLoad.SEG_OPS.loadRM(this, 0L, src); }

    @Mutated public Double4x2 loadRM(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.loadRM(this, offset, src);
    }

    public float[] storeRM(@Mutated float[] dest, int offset) {
        dest[offset] = (float) this.data[0];
        dest[offset + 1] = (float) this.data[4];
        dest[offset + 2] = (float) this.data[1];
        dest[offset + 3] = (float) this.data[5];
        dest[offset + 4] = (float) this.data[2];
        dest[offset + 5] = (float) this.data[6];
        dest[offset + 6] = (float) this.data[3];
        dest[offset + 7] = (float) this.data[7];
        return dest;
    }

    @Mutated public Double4x2 loadRM(float[] src, int offset) {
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

    @Mutated public Double4x2 loadRM(FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, buf.position(), buf);
    }

    @Mutated public Double4x2 loadRMAbsolute(int index, FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, index, buf);
    }

    @Mutated public Double4x2 loadRMRelative(FloatBuffer buf) {
        if (buf.remaining() < 8) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMAbsolute(this, pos, buf);
        buf.position(pos + 8);
        return this;
    }

    public ByteBuffer storeRMFloat(@Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeRMFloatAbsolute(this, buf.position(), buf);
    }

    public ByteBuffer storeRMFloatAbsolute(int index, @Mutated ByteBuffer buf) {
        return StoreLoad.BB_OPS.storeRMFloatAbsolute(this, index, buf);
    }

    public ByteBuffer storeRMFloatRelative(@Mutated ByteBuffer buf) {
        if (buf.remaining() < 32) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRMFloatAbsolute(this, pos, buf);
        buf.position(pos + 32);
        return buf;
    }

    @Mutated public Double4x2 loadRMFloat(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadRMFloatAbsolute(this, buf.position(), buf);
    }

    @Mutated public Double4x2 loadRMFloatAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadRMFloatAbsolute(this, index, buf);
    }

    @Mutated public Double4x2 loadRMFloatRelative(ByteBuffer buf) {
        if (buf.remaining() < 32) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMFloatAbsolute(this, pos, buf);
        buf.position(pos + 32);
        return this;
    }

    public Double4x2 storeRMFloatUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeRMFloatUnsafe(this, address);
    }

    @Mutated public Double4x2 loadRMFloatUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadRMFloatUnsafe(this, address);
    }

    public MemorySegment storeRMFloat(@Mutated MemorySegment dest) { return StoreLoad.SEG_OPS.storeRMFloat(this, 0L, dest); }

    public MemorySegment storeRMFloat(long offset, @Mutated MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeRMFloat(this, offset, dest);
    }

    @Mutated public Double4x2 loadRMFloat(MemorySegment src) { return StoreLoad.SEG_OPS.loadRMFloat(this, 0L, src); }

    @Mutated public Double4x2 loadRMFloat(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.loadRMFloat(this, offset, src);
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

    @Mutated public Double4x2 loadCM(double[] src, int offset, int stride) {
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

    @Mutated public Double4x2 loadCM(DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Double4x2 loadCMAbsolute(int index, DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf, stride);
    }

    @Mutated public Double4x2 loadCMRelative(DoubleBuffer buf, int stride) {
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
        if (buf.remaining() < 16L * stride) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMAbsolute(this, pos, buf, stride);
        buf.position(pos + 16 * stride);
        return buf;
    }

    @Mutated public Double4x2 loadCM(ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Double4x2 loadCMAbsolute(int index, ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf, stride);
    }

    @Mutated public Double4x2 loadCMRelative(ByteBuffer buf, int stride) {
        if (buf.remaining() < 16L * stride) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMAbsolute(this, pos, buf, stride);
        buf.position(pos + 16 * stride);
        return this;
    }

    public Double4x2 storeCMUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.storeCMUnsafe(this, address, stride);
    }

    @Mutated public Double4x2 loadCMUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.loadCMUnsafe(this, address, stride);
    }

    public MemorySegment storeCM(@Mutated MemorySegment dest, int stride) { return StoreLoad.SEG_OPS.storeCM(this, 0L, dest, stride); }

    public MemorySegment storeCM(long offset, @Mutated MemorySegment dest, int stride) {
        return StoreLoad.SEG_OPS.storeCM(this, offset, dest, stride);
    }

    @Mutated public Double4x2 loadCM(MemorySegment src, int stride) { return StoreLoad.SEG_OPS.loadCM(this, 0L, src, stride); }

    @Mutated public Double4x2 loadCM(long offset, MemorySegment src, int stride) {
        return StoreLoad.SEG_OPS.loadCM(this, offset, src, stride);
    }

    public float[] storeCM(@Mutated float[] dest, int offset, int stride) {
        int _p1 = offset + stride;
        dest[offset] = (float) this.data[0];
        dest[offset + 1] = (float) this.data[1];
        dest[offset + 2] = (float) this.data[2];
        dest[offset + 3] = (float) this.data[3];
        dest[_p1] = (float) this.data[4];
        dest[_p1 + 1] = (float) this.data[5];
        dest[_p1 + 2] = (float) this.data[6];
        dest[_p1 + 3] = (float) this.data[7];
        return dest;
    }

    @Mutated public Double4x2 loadCM(float[] src, int offset, int stride) {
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

    @Mutated public Double4x2 loadCM(FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Double4x2 loadCMAbsolute(int index, FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf, stride);
    }

    @Mutated public Double4x2 loadCMRelative(FloatBuffer buf, int stride) {
        if (buf.remaining() < 2L * stride) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMAbsolute(this, pos, buf, stride);
        buf.position(pos + 2 * stride);
        return this;
    }

    public ByteBuffer storeCMFloat(@Mutated ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeCMFloatAbsolute(this, buf.position(), buf, stride);
    }

    public ByteBuffer storeCMFloatAbsolute(int index, @Mutated ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeCMFloatAbsolute(this, index, buf, stride);
    }

    public ByteBuffer storeCMFloatRelative(@Mutated ByteBuffer buf, int stride) {
        if (buf.remaining() < 8L * stride) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMFloatAbsolute(this, pos, buf, stride);
        buf.position(pos + 8 * stride);
        return buf;
    }

    @Mutated public Double4x2 loadCMFloat(ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMFloatAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Double4x2 loadCMFloatAbsolute(int index, ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMFloatAbsolute(this, index, buf, stride);
    }

    @Mutated public Double4x2 loadCMFloatRelative(ByteBuffer buf, int stride) {
        if (buf.remaining() < 8L * stride) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMFloatAbsolute(this, pos, buf, stride);
        buf.position(pos + 8 * stride);
        return this;
    }

    public Double4x2 storeCMFloatUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.storeCMFloatUnsafe(this, address, stride);
    }

    @Mutated public Double4x2 loadCMFloatUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.loadCMFloatUnsafe(this, address, stride);
    }

    public MemorySegment storeCMFloat(@Mutated MemorySegment dest, int stride) { return StoreLoad.SEG_OPS.storeCMFloat(this, 0L, dest, stride); }

    public MemorySegment storeCMFloat(long offset, @Mutated MemorySegment dest, int stride) {
        return StoreLoad.SEG_OPS.storeCMFloat(this, offset, dest, stride);
    }

    @Mutated public Double4x2 loadCMFloat(MemorySegment src, int stride) { return StoreLoad.SEG_OPS.loadCMFloat(this, 0L, src, stride); }

    @Mutated public Double4x2 loadCMFloat(long offset, MemorySegment src, int stride) {
        return StoreLoad.SEG_OPS.loadCMFloat(this, offset, src, stride);
    }

    public double[] storeRM(@Mutated double[] dest, int offset, int stride) {
        if (dest == this.data) return storeRM_aliased(dest, offset, stride);
        return storeRM_distinct(dest, offset, stride);
    }

    private double[] storeRM_distinct(double[] dest, int offset, int stride) {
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

    private double[] storeRM_aliased(double[] dest, int offset, int stride) {
        double[] d = this.data;
        double t1 = d[1];
        double t2 = d[2];
        double t3 = d[3];
        double t4 = d[4];
        double t5 = d[5];
        double t6 = d[6];
        double t7 = d[7];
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

    @Mutated public Double4x2 loadRM(double[] src, int offset, int stride) {
        if (src == this.data) return loadRM_aliased(src, offset, stride);
        return loadRM_distinct(src, offset, stride);
    }

    private Double4x2 loadRM_distinct(double[] src, int offset, int stride) {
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

    private Double4x2 loadRM_aliased(double[] src, int offset, int stride) {
        int _p1 = offset + stride;
        int _p2 = _p1 + stride;
        int _p3 = _p2 + stride;
        double t1 = src[offset + 1];
        double t2 = src[_p1];
        double t3 = src[_p1 + 1];
        double t4 = src[_p2];
        double t5 = src[_p2 + 1];
        double t6 = src[_p3];
        double t7 = src[_p3 + 1];
        double[] d = this.data;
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

    @Mutated public Double4x2 loadRM(DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Double4x2 loadRMAbsolute(int index, DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, index, buf, stride);
    }

    @Mutated public Double4x2 loadRMRelative(DoubleBuffer buf, int stride) {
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
        if (buf.remaining() < 32L * stride) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRMAbsolute(this, pos, buf, stride);
        buf.position(pos + 32 * stride);
        return buf;
    }

    @Mutated public Double4x2 loadRM(ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Double4x2 loadRMAbsolute(int index, ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, index, buf, stride);
    }

    @Mutated public Double4x2 loadRMRelative(ByteBuffer buf, int stride) {
        if (buf.remaining() < 32L * stride) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMAbsolute(this, pos, buf, stride);
        buf.position(pos + 32 * stride);
        return this;
    }

    public Double4x2 storeRMUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.storeRMUnsafe(this, address, stride);
    }

    @Mutated public Double4x2 loadRMUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.loadRMUnsafe(this, address, stride);
    }

    public MemorySegment storeRM(@Mutated MemorySegment dest, int stride) { return StoreLoad.SEG_OPS.storeRM(this, 0L, dest, stride); }

    public MemorySegment storeRM(long offset, @Mutated MemorySegment dest, int stride) {
        return StoreLoad.SEG_OPS.storeRM(this, offset, dest, stride);
    }

    @Mutated public Double4x2 loadRM(MemorySegment src, int stride) { return StoreLoad.SEG_OPS.loadRM(this, 0L, src, stride); }

    @Mutated public Double4x2 loadRM(long offset, MemorySegment src, int stride) {
        return StoreLoad.SEG_OPS.loadRM(this, offset, src, stride);
    }

    public float[] storeRM(@Mutated float[] dest, int offset, int stride) {
        int _p1 = offset + stride;
        int _p2 = _p1 + stride;
        int _p3 = _p2 + stride;
        dest[offset] = (float) this.data[0];
        dest[offset + 1] = (float) this.data[4];
        dest[_p1] = (float) this.data[1];
        dest[_p1 + 1] = (float) this.data[5];
        dest[_p2] = (float) this.data[2];
        dest[_p2 + 1] = (float) this.data[6];
        dest[_p3] = (float) this.data[3];
        dest[_p3 + 1] = (float) this.data[7];
        return dest;
    }

    @Mutated public Double4x2 loadRM(float[] src, int offset, int stride) {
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

    @Mutated public Double4x2 loadRM(FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Double4x2 loadRMAbsolute(int index, FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, index, buf, stride);
    }

    @Mutated public Double4x2 loadRMRelative(FloatBuffer buf, int stride) {
        if (buf.remaining() < 4L * stride) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMAbsolute(this, pos, buf, stride);
        buf.position(pos + 4 * stride);
        return this;
    }

    public ByteBuffer storeRMFloat(@Mutated ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeRMFloatAbsolute(this, buf.position(), buf, stride);
    }

    public ByteBuffer storeRMFloatAbsolute(int index, @Mutated ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeRMFloatAbsolute(this, index, buf, stride);
    }

    public ByteBuffer storeRMFloatRelative(@Mutated ByteBuffer buf, int stride) {
        if (buf.remaining() < 16L * stride) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRMFloatAbsolute(this, pos, buf, stride);
        buf.position(pos + 16 * stride);
        return buf;
    }

    @Mutated public Double4x2 loadRMFloat(ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMFloatAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Double4x2 loadRMFloatAbsolute(int index, ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMFloatAbsolute(this, index, buf, stride);
    }

    @Mutated public Double4x2 loadRMFloatRelative(ByteBuffer buf, int stride) {
        if (buf.remaining() < 16L * stride) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMFloatAbsolute(this, pos, buf, stride);
        buf.position(pos + 16 * stride);
        return this;
    }

    public Double4x2 storeRMFloatUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.storeRMFloatUnsafe(this, address, stride);
    }

    @Mutated public Double4x2 loadRMFloatUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.loadRMFloatUnsafe(this, address, stride);
    }

    public MemorySegment storeRMFloat(@Mutated MemorySegment dest, int stride) { return StoreLoad.SEG_OPS.storeRMFloat(this, 0L, dest, stride); }

    public MemorySegment storeRMFloat(long offset, @Mutated MemorySegment dest, int stride) {
        return StoreLoad.SEG_OPS.storeRMFloat(this, offset, dest, stride);
    }

    @Mutated public Double4x2 loadRMFloat(MemorySegment src, int stride) { return StoreLoad.SEG_OPS.loadRMFloat(this, 0L, src, stride); }

    @Mutated public Double4x2 loadRMFloat(long offset, MemorySegment src, int stride) {
        return StoreLoad.SEG_OPS.loadRMFloat(this, offset, src, stride);
    }

    private static final VectorSpecies<Double> COL_SPECIES = DoubleVector.SPECIES_256;
    private static final double[] DATA_0 = new double[] {1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0};

    /** The column species is wider than this machine's vector unit, or {@code joml.strictMath} is on (the same result on every machine, whatever its vector unit holds): take the scalar twins. */
    private static final boolean COL_NARROW = org.joml2.Math.strictMath() || COL_SPECIES.length() > DoubleVector.SPECIES_PREFERRED.length();

    private Double4x2 add_narrow(Double4x2R other, @Mutated Double4x2 dest) {
        double[] sd = this.data;
        double[] otherData = ((Double4x2Impl) other).data;
        double[] dd = ((Double4x2Impl) dest).data;
        dd[0] = otherData[0] + sd[0];
        dd[1] = otherData[1] + sd[1];
        dd[2] = otherData[2] + sd[2];
        dd[3] = otherData[3] + sd[3];
        dd[4] = otherData[4] + sd[4];
        dd[5] = otherData[5] + sd[5];
        dd[6] = otherData[6] + sd[6];
        dd[7] = otherData[7] + sd[7];
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    private Double4x2 add_narrow(double m00, double m01, double m10, double m11, double m20, double m21, double m30, double m31, @Mutated Double4x2 dest) {
        double[] sd = this.data;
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

    private Double4x2 negate_narrow(@Mutated Double4x2 dest) {
        double[] sd = this.data;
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

    private Double4x2 sub_narrow(Double4x2R other, @Mutated Double4x2 dest) {
        double[] sd = this.data;
        double[] otherData = ((Double4x2Impl) other).data;
        double[] dd = ((Double4x2Impl) dest).data;
        dd[0] = sd[0] - otherData[0];
        dd[1] = sd[1] - otherData[1];
        dd[2] = sd[2] - otherData[2];
        dd[3] = sd[3] - otherData[3];
        dd[4] = sd[4] - otherData[4];
        dd[5] = sd[5] - otherData[5];
        dd[6] = sd[6] - otherData[6];
        dd[7] = sd[7] - otherData[7];
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    private Double4x2 sub_narrow(double m00, double m01, double m10, double m11, double m20, double m21, double m30, double m31, @Mutated Double4x2 dest) {
        double[] sd = this.data;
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

    private Double4x2 set_narrow(Double4x2R v) {
        double[] dd = this.data;
        double[] vData = ((Double4x2Impl) v).data;
        dd[0] = vData[0];
        dd[1] = vData[1];
        dd[2] = vData[2];
        dd[3] = vData[3];
        dd[4] = vData[4];
        dd[5] = vData[5];
        dd[6] = vData[6];
        dd[7] = vData[7];
        this.properties = ((Double4x2Impl) v).properties;
        return this;
    }

    private Double4x2 makeIdentity_narrow() {
        double[] dd = this.data;
        dd[0] = 1.0;
        dd[1] = 0.0;
        dd[2] = 0.0;
        dd[3] = 0.0;
        dd[4] = 0.0;
        dd[5] = 1.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        this.properties = Joml.BIT_IDENTITY;
        return this;
    }

    private Double2x4 transpose_narrow(@Mutated Double2x4 dest) {
        if (this.properties >= Joml.BIT_IDENTITY) return transpose_identity_narrow(dest);
        return transpose_general_narrow(dest);
    }

    private Double4x2 mul_narrow(double scalar, @Mutated Double4x2 dest) {
        if (this.properties >= Joml.BIT_IDENTITY) return mul_identity_narrow(scalar, dest);
        return org.joml2.internal.FmaSwitch.ON ? mul_general_fma_narrow(scalar, dest) : mul_general_mulAdd_narrow(scalar, dest);
    }

    private Double4x2 mul_narrow(double scalar) {
        if (org.joml2.internal.FmaSwitch.ON) {
            if (Joml.RETURN_NEW) return mul(scalar, Joml.double4x2());
            if (this.properties >= Joml.BIT_IDENTITY) {
                double[] dd = this.data;
                dd[0] = scalar;
                dd[5] = scalar;
                this.properties = 0;
                return this;
            }
            return mul_general_fma_narrow(scalar, this);
        } else {
            if (Joml.RETURN_NEW) return mul(scalar, Joml.double4x2());
            if (this.properties >= Joml.BIT_IDENTITY) {
                double[] dd = this.data;
                dd[0] = scalar;
                dd[5] = scalar;
                this.properties = 0;
                return this;
            }
            return mul_general_mulAdd_narrow(scalar, this);
        }
    }

    private Double4x2 lerp_narrow(Double4x2R other, double t, @Mutated Double4x2 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return lerp_mulAdd_narrow(other, t, dest);
        double[] sd = this.data;
        double[] otherData = ((Double4x2Impl) other).data;
        double[] dd = ((Double4x2Impl) dest).data;
        dd[0] = java.lang.Math.fma(t, otherData[0] - sd[0], sd[0]);
        dd[1] = java.lang.Math.fma(t, otherData[1] - sd[1], sd[1]);
        dd[2] = java.lang.Math.fma(t, otherData[2] - sd[2], sd[2]);
        dd[3] = java.lang.Math.fma(t, otherData[3] - sd[3], sd[3]);
        dd[4] = java.lang.Math.fma(t, otherData[4] - sd[4], sd[4]);
        dd[5] = java.lang.Math.fma(t, otherData[5] - sd[5], sd[5]);
        dd[6] = java.lang.Math.fma(t, otherData[6] - sd[6], sd[6]);
        dd[7] = java.lang.Math.fma(t, otherData[7] - sd[7], sd[7]);
        ((Double4x2Impl) dest).properties = this.properties & ((Double4x2Impl) other).properties;
        return dest;
    }

    private Double4x2 lerp_narrow(double m00, double m01, double m10, double m11, double m20, double m21, double m30, double m31, double t, @Mutated Double4x2 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return lerp_mulAdd_narrow(m00, m01, m10, m11, m20, m21, m30, m31, t, dest);
        double[] sd = this.data;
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

    private Double4x2 mul_narrow(Double2x2R right, @Mutated Double4x2 dest) {
        if (this.properties >= Joml.BIT_IDENTITY) return mul_identity_narrow(right, dest);
        return org.joml2.internal.FmaSwitch.ON ? mul_general_fma_narrow(right, dest) : mul_general_mulAdd_narrow(right, dest);
    }

    private Double4x2 mul_narrow(Double2x2R right) {
        if (org.joml2.internal.FmaSwitch.ON) {
            if (Joml.RETURN_NEW) return mul(right, Joml.double4x2());
            if (this.properties >= Joml.BIT_IDENTITY) {
                double[] rightData = ((Double2x2Impl) right).data;
                double[] dd = this.data;
                dd[0] = rightData[0];
                dd[1] = rightData[1];
                dd[4] = rightData[2];
                dd[5] = rightData[3];
                this.properties = (((Double2x2Impl) right).properties & Joml.UNIQUE_IDENTITY) != 0 ? Joml.BIT_IDENTITY : 0;
                return this;
            }
            return mul_general_fma_narrow(right, this);
        } else {
            if (Joml.RETURN_NEW) return mul(right, Joml.double4x2());
            if (this.properties >= Joml.BIT_IDENTITY) {
                double[] rightData = ((Double2x2Impl) right).data;
                double[] dd = this.data;
                dd[0] = rightData[0];
                dd[1] = rightData[1];
                dd[4] = rightData[2];
                dd[5] = rightData[3];
                this.properties = (((Double2x2Impl) right).properties & Joml.UNIQUE_IDENTITY) != 0 ? Joml.BIT_IDENTITY : 0;
                return this;
            }
            return mul_general_mulAdd_narrow(right, this);
        }
    }

    private Double4x2 preMul_narrow(Double4x4R other, @Mutated Double4x2 dest) {
        if (this.properties >= Joml.BIT_IDENTITY) return preMul_identity_narrow(other, dest);
        return org.joml2.internal.FmaSwitch.ON ? preMul_general_fma_narrow(other, dest) : preMul_general_mulAdd_narrow(other, dest);
    }

    private Double4x2 preMul_narrow(Double4x4R other) {
        if (org.joml2.internal.FmaSwitch.ON) {
            if (Joml.RETURN_NEW) return preMul(other, Joml.double4x2());
            if (this.properties >= Joml.BIT_IDENTITY) return preMul_identity_narrow(other, this);
            return preMul_general_fma_narrow(other, this);
        } else {
            if (Joml.RETURN_NEW) return preMul(other, Joml.double4x2());
            if (this.properties >= Joml.BIT_IDENTITY) return preMul_identity_narrow(other, this);
            return preMul_general_mulAdd_narrow(other, this);
        }
    }

    private Double4x2 addScaled_narrow(Double4x2R other, double weight, @Mutated Double4x2 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return addScaled_mulAdd_narrow(other, weight, dest);
        double[] sd = this.data;
        double[] otherData = ((Double4x2Impl) other).data;
        double[] dd = ((Double4x2Impl) dest).data;
        dd[0] = java.lang.Math.fma(weight, otherData[0], sd[0]);
        dd[1] = java.lang.Math.fma(weight, otherData[1], sd[1]);
        dd[2] = java.lang.Math.fma(weight, otherData[2], sd[2]);
        dd[3] = java.lang.Math.fma(weight, otherData[3], sd[3]);
        dd[4] = java.lang.Math.fma(weight, otherData[4], sd[4]);
        dd[5] = java.lang.Math.fma(weight, otherData[5], sd[5]);
        dd[6] = java.lang.Math.fma(weight, otherData[6], sd[6]);
        dd[7] = java.lang.Math.fma(weight, otherData[7], sd[7]);
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    private Double4x2 addScaled_narrow(double m00, double m01, double m10, double m11, double m20, double m21, double m30, double m31, double weight, @Mutated Double4x2 dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double[] sd = this.data;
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
        } else {
            double[] sd = this.data;
            double[] dd = ((Double4x2Impl) dest).data;
            dd[0] = weight * m00 + sd[0];
            dd[1] = weight * m10 + sd[1];
            dd[2] = weight * m20 + sd[2];
            dd[3] = weight * m30 + sd[3];
            dd[4] = weight * m01 + sd[4];
            dd[5] = weight * m11 + sd[5];
            dd[6] = weight * m21 + sd[6];
            dd[7] = weight * m31 + sd[7];
            ((Double4x2Impl) dest).properties = 0;
            return dest;
        }
    }

    private Double4 mul_narrow(Double2R v, @Mutated Double4 dest) {
        double[] vData = ((Double2Impl) v).data;
        double vX = vData[0];
        double vY = vData[1];
        if (this.properties >= Joml.BIT_IDENTITY) {
            double[] dd = ((Double4Impl) dest).data;
            dd[0] = vX;
            dd[1] = vY;
            dd[2] = 0.0;
            dd[3] = 0.0;
            return dest;
        }
        return org.joml2.internal.FmaSwitch.ON ? mul_general_fma_narrow(vX, vY, dest) : mul_general_mulAdd_narrow(vX, vY, dest);
    }

    private Double4 mul_narrow(double vX, double vY, @Mutated Double4 dest) {
        if (this.properties >= Joml.BIT_IDENTITY) {
            double[] dd = ((Double4Impl) dest).data;
            dd[0] = vX;
            dd[1] = vY;
            dd[2] = 0.0;
            dd[3] = 0.0;
            return dest;
        }
        return org.joml2.internal.FmaSwitch.ON ? mul_general_fma_narrow(vX, vY, dest) : mul_general_mulAdd_narrow(vX, vY, dest);
    }

    private Double2x4 transpose_identity_narrow(@Mutated Double2x4 dest) {
        double[] dd = ((Double2x4Impl) dest).data;
        dd[0] = 1.0;
        dd[1] = 0.0;
        dd[2] = 0.0;
        dd[3] = 0.0;
        dd[4] = 0.0;
        dd[5] = 1.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        ((Double2x4Impl) dest).properties = Joml.BIT_IDENTITY;
        return dest;
    }

    private Double2x4 transpose_general_narrow(@Mutated Double2x4 dest) {
        double[] sd = this.data;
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

    private Double4x2 mul_identity_narrow(double scalar, @Mutated Double4x2 dest) {
        double[] dd = ((Double4x2Impl) dest).data;
        dd[0] = scalar;
        dd[1] = 0.0;
        dd[2] = 0.0;
        dd[3] = 0.0;
        dd[4] = 0.0;
        dd[5] = scalar;
        dd[6] = 0.0;
        dd[7] = 0.0;
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    private Double4x2 mul_identity_narrow(Double2x2R right, @Mutated Double4x2 dest) {
        double[] rightData = ((Double2x2Impl) right).data;
        double[] dd = ((Double4x2Impl) dest).data;
        dd[0] = rightData[0];
        dd[1] = rightData[1];
        dd[2] = 0.0;
        dd[3] = 0.0;
        dd[4] = rightData[2];
        dd[5] = rightData[3];
        dd[6] = 0.0;
        dd[7] = 0.0;
        ((Double4x2Impl) dest).properties = (((Double2x2Impl) right).properties & Joml.UNIQUE_IDENTITY) != 0 ? Joml.BIT_IDENTITY : 0;
        return dest;
    }

    private Double4x2 mul_general_fma_narrow(double scalar, @Mutated Double4x2 dest) {
        double[] sd = this.data;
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

    private Double4x2 mul_general_fma_narrow(Double2x2R right, @Mutated Double4x2 dest) {
        double[] sd = this.data;
        double[] rightData = ((Double2x2Impl) right).data;
        double[] dd = ((Double4x2Impl) dest).data;
        double _rd0 = rightData[0];
        double _rd1 = rightData[1];
        double _rd2 = rightData[2];
        double _rd3 = rightData[3];
        double _rd4 = sd[0];
        double _rd5 = sd[1];
        double _rd6 = sd[2];
        double _rd7 = sd[3];
        double _rd8 = sd[4];
        double _rd9 = sd[5];
        double _rd10 = sd[6];
        double _rd11 = sd[7];
        dd[0] = java.lang.Math.fma(_rd0, _rd4, _rd1 * _rd8);
        dd[1] = java.lang.Math.fma(_rd0, _rd5, _rd1 * _rd9);
        dd[2] = java.lang.Math.fma(_rd0, _rd6, _rd1 * _rd10);
        dd[3] = java.lang.Math.fma(_rd0, _rd7, _rd1 * _rd11);
        dd[4] = java.lang.Math.fma(_rd2, _rd4, _rd3 * _rd8);
        dd[5] = java.lang.Math.fma(_rd2, _rd5, _rd3 * _rd9);
        dd[6] = java.lang.Math.fma(_rd2, _rd6, _rd3 * _rd10);
        dd[7] = java.lang.Math.fma(_rd2, _rd7, _rd3 * _rd11);
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    private Double4 mul_general_fma_narrow(double vX, double vY, @Mutated Double4 dest) {
        double[] sd = this.data;
        double[] dd = ((Double4Impl) dest).data;
        dd[0] = java.lang.Math.fma(sd[0], vX, sd[4] * vY);
        dd[1] = java.lang.Math.fma(sd[1], vX, sd[5] * vY);
        dd[2] = java.lang.Math.fma(sd[2], vX, sd[6] * vY);
        dd[3] = java.lang.Math.fma(sd[3], vX, sd[7] * vY);
        return dest;
    }

    private Double4x2 mul_general_mulAdd_narrow(double scalar, @Mutated Double4x2 dest) {
        double[] sd = this.data;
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

    private Double4x2 mul_general_mulAdd_narrow(Double2x2R right, @Mutated Double4x2 dest) {
        double[] sd = this.data;
        double[] rightData = ((Double2x2Impl) right).data;
        double[] dd = ((Double4x2Impl) dest).data;
        double _rd0 = rightData[0];
        double _rd1 = rightData[1];
        double _rd2 = rightData[2];
        double _rd3 = rightData[3];
        double _rd4 = sd[0];
        double _rd5 = sd[1];
        double _rd6 = sd[2];
        double _rd7 = sd[3];
        double _rd8 = sd[4];
        double _rd9 = sd[5];
        double _rd10 = sd[6];
        double _rd11 = sd[7];
        dd[0] = _rd0 * _rd4 + _rd1 * _rd8;
        dd[1] = _rd0 * _rd5 + _rd1 * _rd9;
        dd[2] = _rd0 * _rd6 + _rd1 * _rd10;
        dd[3] = _rd0 * _rd7 + _rd1 * _rd11;
        dd[4] = _rd2 * _rd4 + _rd3 * _rd8;
        dd[5] = _rd2 * _rd5 + _rd3 * _rd9;
        dd[6] = _rd2 * _rd6 + _rd3 * _rd10;
        dd[7] = _rd2 * _rd7 + _rd3 * _rd11;
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    private Double4 mul_general_mulAdd_narrow(double vX, double vY, @Mutated Double4 dest) {
        double[] sd = this.data;
        double[] dd = ((Double4Impl) dest).data;
        dd[0] = sd[0] * vX + sd[4] * vY;
        dd[1] = sd[1] * vX + sd[5] * vY;
        dd[2] = sd[2] * vX + sd[6] * vY;
        dd[3] = sd[3] * vX + sd[7] * vY;
        return dest;
    }

    private Double4x2 lerp_mulAdd_narrow(Double4x2R other, double t, @Mutated Double4x2 dest) {
        double[] sd = this.data;
        double[] otherData = ((Double4x2Impl) other).data;
        double[] dd = ((Double4x2Impl) dest).data;
        dd[0] = t * (otherData[0] - sd[0]) + sd[0];
        dd[1] = t * (otherData[1] - sd[1]) + sd[1];
        dd[2] = t * (otherData[2] - sd[2]) + sd[2];
        dd[3] = t * (otherData[3] - sd[3]) + sd[3];
        dd[4] = t * (otherData[4] - sd[4]) + sd[4];
        dd[5] = t * (otherData[5] - sd[5]) + sd[5];
        dd[6] = t * (otherData[6] - sd[6]) + sd[6];
        dd[7] = t * (otherData[7] - sd[7]) + sd[7];
        ((Double4x2Impl) dest).properties = this.properties & ((Double4x2Impl) other).properties;
        return dest;
    }

    private Double4x2 lerp_mulAdd_narrow(double m00, double m01, double m10, double m11, double m20, double m21, double m30, double m31, double t, @Mutated Double4x2 dest) {
        double[] sd = this.data;
        double[] dd = ((Double4x2Impl) dest).data;
        dd[0] = t * (m00 - sd[0]) + sd[0];
        dd[1] = t * (m10 - sd[1]) + sd[1];
        dd[2] = t * (m20 - sd[2]) + sd[2];
        dd[3] = t * (m30 - sd[3]) + sd[3];
        dd[4] = t * (m01 - sd[4]) + sd[4];
        dd[5] = t * (m11 - sd[5]) + sd[5];
        dd[6] = t * (m21 - sd[6]) + sd[6];
        dd[7] = t * (m31 - sd[7]) + sd[7];
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    private Double4x2 preMul_identity_narrow(Double4x4R other, @Mutated Double4x2 dest) {
        double[] otherData = ((Double4x4Impl) other).data;
        double[] dd = ((Double4x2Impl) dest).data;
        dd[0] = otherData[0];
        dd[1] = otherData[1];
        dd[2] = otherData[2];
        dd[3] = otherData[3];
        dd[4] = otherData[4];
        dd[5] = otherData[5];
        dd[6] = otherData[6];
        dd[7] = otherData[7];
        ((Double4x2Impl) dest).properties = (((Double4x4Impl) other).properties & Joml.UNIQUE_IDENTITY) != 0 ? Joml.BIT_IDENTITY : 0;
        return dest;
    }

    private Double4x2 preMul_general_fma_narrow(Double4x4R other, @Mutated Double4x2 dest) {
        double[] sd = this.data;
        double[] otherData = ((Double4x4Impl) other).data;
        double[] dd = ((Double4x2Impl) dest).data;
        double _rd0 = otherData[0];
        double _rd1 = otherData[1];
        double _rd2 = otherData[2];
        double _rd3 = otherData[3];
        double _rd4 = otherData[4];
        double _rd5 = otherData[5];
        double _rd6 = otherData[6];
        double _rd7 = otherData[7];
        double _rd8 = otherData[8];
        double _rd9 = otherData[9];
        double _rd10 = otherData[10];
        double _rd11 = otherData[11];
        double _rd12 = otherData[12];
        double _rd13 = otherData[13];
        double _rd14 = otherData[14];
        double _rd15 = otherData[15];
        double _rd16 = sd[0];
        double _rd17 = sd[1];
        double _rd18 = sd[2];
        double _rd19 = sd[3];
        double _rd20 = sd[4];
        double _rd21 = sd[5];
        double _rd22 = sd[6];
        double _rd23 = sd[7];
        dd[0] = java.lang.Math.fma(_rd12, _rd19, java.lang.Math.fma(_rd8, _rd18, java.lang.Math.fma(_rd0, _rd16, _rd4 * _rd17)));
        dd[1] = java.lang.Math.fma(_rd13, _rd19, java.lang.Math.fma(_rd9, _rd18, java.lang.Math.fma(_rd1, _rd16, _rd5 * _rd17)));
        return preMul_general_s868a1aa5_1_fma_narrow(dest, dd, _rd0, _rd1, _rd2, _rd3, _rd4, _rd5, _rd6, _rd7, _rd8, _rd9, _rd10, _rd11, _rd12, _rd13, _rd14, _rd15, _rd16, _rd17, _rd18, _rd19, _rd20, _rd21, _rd22, _rd23);
    }

    private Double4x2 preMul_general_mulAdd_narrow(Double4x4R other, @Mutated Double4x2 dest) {
        double[] sd = this.data;
        double[] otherData = ((Double4x4Impl) other).data;
        double[] dd = ((Double4x2Impl) dest).data;
        double _rd0 = otherData[0];
        double _rd1 = otherData[1];
        double _rd2 = otherData[2];
        double _rd3 = otherData[3];
        double _rd4 = otherData[4];
        double _rd5 = otherData[5];
        double _rd6 = otherData[6];
        double _rd7 = otherData[7];
        double _rd8 = otherData[8];
        double _rd9 = otherData[9];
        double _rd10 = otherData[10];
        double _rd11 = otherData[11];
        double _rd12 = otherData[12];
        double _rd13 = otherData[13];
        double _rd14 = otherData[14];
        double _rd15 = otherData[15];
        double _rd16 = sd[0];
        double _rd17 = sd[1];
        double _rd18 = sd[2];
        double _rd19 = sd[3];
        double _rd20 = sd[4];
        double _rd21 = sd[5];
        double _rd22 = sd[6];
        double _rd23 = sd[7];
        dd[0] = _rd12 * _rd19 + (_rd8 * _rd18 + (_rd0 * _rd16 + _rd4 * _rd17));
        dd[1] = _rd13 * _rd19 + (_rd9 * _rd18 + (_rd1 * _rd16 + _rd5 * _rd17));
        return preMul_general_s868a1aa5_1_mulAdd_narrow(dest, dd, _rd0, _rd1, _rd2, _rd3, _rd4, _rd5, _rd6, _rd7, _rd8, _rd9, _rd10, _rd11, _rd12, _rd13, _rd14, _rd15, _rd16, _rd17, _rd18, _rd19, _rd20, _rd21, _rd22, _rd23);
    }

    private Double4x2 addScaled_mulAdd_narrow(Double4x2R other, double weight, @Mutated Double4x2 dest) {
        double[] sd = this.data;
        double[] otherData = ((Double4x2Impl) other).data;
        double[] dd = ((Double4x2Impl) dest).data;
        dd[0] = weight * otherData[0] + sd[0];
        dd[1] = weight * otherData[1] + sd[1];
        dd[2] = weight * otherData[2] + sd[2];
        dd[3] = weight * otherData[3] + sd[3];
        dd[4] = weight * otherData[4] + sd[4];
        dd[5] = weight * otherData[5] + sd[5];
        dd[6] = weight * otherData[6] + sd[6];
        dd[7] = weight * otherData[7] + sd[7];
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    private Double4x2 preMul_general_s868a1aa5_1_fma_narrow(Double4x2 dest, double[] dd, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5, double _rd6, double _rd7, double _rd8, double _rd9, double _rd10, double _rd11, double _rd12, double _rd13, double _rd14, double _rd15, double _rd16, double _rd17, double _rd18, double _rd19, double _rd20, double _rd21, double _rd22, double _rd23) {
        dd[2] = java.lang.Math.fma(_rd14, _rd19, java.lang.Math.fma(_rd10, _rd18, java.lang.Math.fma(_rd2, _rd16, _rd6 * _rd17)));
        dd[3] = java.lang.Math.fma(_rd15, _rd19, java.lang.Math.fma(_rd11, _rd18, java.lang.Math.fma(_rd3, _rd16, _rd7 * _rd17)));
        dd[4] = java.lang.Math.fma(_rd12, _rd23, java.lang.Math.fma(_rd8, _rd22, java.lang.Math.fma(_rd0, _rd20, _rd4 * _rd21)));
        dd[5] = java.lang.Math.fma(_rd13, _rd23, java.lang.Math.fma(_rd9, _rd22, java.lang.Math.fma(_rd1, _rd20, _rd5 * _rd21)));
        dd[6] = java.lang.Math.fma(_rd14, _rd23, java.lang.Math.fma(_rd10, _rd22, java.lang.Math.fma(_rd2, _rd20, _rd6 * _rd21)));
        dd[7] = java.lang.Math.fma(_rd15, _rd23, java.lang.Math.fma(_rd11, _rd22, java.lang.Math.fma(_rd3, _rd20, _rd7 * _rd21)));
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }

    private Double4x2 preMul_general_s868a1aa5_1_mulAdd_narrow(Double4x2 dest, double[] dd, double _rd0, double _rd1, double _rd2, double _rd3, double _rd4, double _rd5, double _rd6, double _rd7, double _rd8, double _rd9, double _rd10, double _rd11, double _rd12, double _rd13, double _rd14, double _rd15, double _rd16, double _rd17, double _rd18, double _rd19, double _rd20, double _rd21, double _rd22, double _rd23) {
        dd[2] = _rd14 * _rd19 + (_rd10 * _rd18 + (_rd2 * _rd16 + _rd6 * _rd17));
        dd[3] = _rd15 * _rd19 + (_rd11 * _rd18 + (_rd3 * _rd16 + _rd7 * _rd17));
        dd[4] = _rd12 * _rd23 + (_rd8 * _rd22 + (_rd0 * _rd20 + _rd4 * _rd21));
        dd[5] = _rd13 * _rd23 + (_rd9 * _rd22 + (_rd1 * _rd20 + _rd5 * _rd21));
        dd[6] = _rd14 * _rd23 + (_rd10 * _rd22 + (_rd2 * _rd20 + _rd6 * _rd21));
        dd[7] = _rd15 * _rd23 + (_rd11 * _rd22 + (_rd3 * _rd20 + _rd7 * _rd21));
        ((Double4x2Impl) dest).properties = 0;
        return dest;
    }
}
