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
 * Generated implementation of {@link Double2x4} backed by a {@code double[]} array, with Vector API
 * SIMD kernels where profitable.
 * <p>
 * Not part of the public API - obtain instances through the {@link Joml} factory methods.
 */
public class Double2x4Impl implements Double2x4 {
    public double[] data;
    public int properties;

    /** Store/load dispatch targets, picked on the first store/load (see {@code Joml.storeLoadBackend()}). */
    private static final class StoreLoad {
        static final Double2x4SegOps SEG_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new Double2x4SegOpsUnsafe()
            : new Double2x4SegOpsMS();
        static final Double2x4BbOps BB_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new Double2x4BbOpsUnsafe()
            : new Double2x4BbOpsApi();
        static final Double2x4RawOps RAW_OPS = Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE
            ? new Double2x4RawOpsUnsafe()
            : new Double2x4RawOpsApi();
    }

    public Double2x4Impl() {
        data = new double[8];
        data[0] = 1;
        data[5] = 1;
        properties = Joml.BIT_IDENTITY;
    }

    public Double2x4Impl(double m00, double m01, double m02, double m03, double m10, double m11, double m12, double m13) {
        double[] dd = this.data = new double[8];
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

    public Double2x4Impl(Double2x4R src) {
        Double2x4Impl s = (Double2x4Impl) src;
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
        if (this.data[0] != 1 || this.data[1] != 0 || this.data[2] != 0 || this.data[3] != 0 || this.data[4] != 0 || this.data[5] != 1 || this.data[6] != 0 || this.data[7] != 0) return 0;
        return Joml.BIT_IDENTITY;
    }

    /** {@return whether this matrix is known to be the identity} O(1) read of the cached property bits; conservative. */
    @Override public boolean isIdentity() { return this.properties >= Joml.BIT_IDENTITY; }

    /**
     * Private body of {@code getColumn}, specialized by runtime matrix properties; reached only
     * through the public {@code getColumn} dispatcher.
     */
    private Double2 getColumn_identity(int col, @Mutated Double2 dest) {
        double[] dd = ((Double2Impl) dest).data;
        double _idxSw0;
        double _idxSw1;
        switch (col) {
            case 0: _idxSw0 = 1.0; _idxSw1 = 0.0; break;
            case 1: _idxSw0 = 0.0; _idxSw1 = 1.0; break;
            case 2: _idxSw0 = 0.0; _idxSw1 = 0.0; break;
            case 3: _idxSw0 = 0.0; _idxSw1 = 0.0; break;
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
    private Double2 getColumn_general(int col, @Mutated Double2 dest) {
        double[] sd = this.data;
        double[] dd = ((Double2Impl) dest).data;
        double _idxSw0;
        double _idxSw1;
        switch (col) {
            case 0: _idxSw0 = sd[0]; _idxSw1 = sd[4]; break;
            case 1: _idxSw0 = sd[1]; _idxSw1 = sd[5]; break;
            case 2: _idxSw0 = sd[2]; _idxSw1 = sd[6]; break;
            case 3: _idxSw0 = sd[3]; _idxSw1 = sd[7]; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + col);
        }
        dd[0] = _idxSw0;
        dd[1] = _idxSw1;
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
    public Double2 getColumn(int col, @Mutated Double2 dest) {
        if (this.properties >= Joml.BIT_IDENTITY) return getColumn_identity(col, dest);
        return getColumn_general(col, dest);
    }

    /**
     * Private body of {@code getRow}, specialized by runtime matrix properties; reached only
     * through the public {@code getRow} dispatcher.
     */
    private Double4 getRow_identity(int row, @Mutated Double4 dest) {
        double[] dd = ((Double4Impl) dest).data;
        double _idxSw0;
        double _idxSw1;
        switch (row) {
            case 0: _idxSw0 = 1.0; _idxSw1 = 0.0; break;
            case 1: _idxSw0 = 0.0; _idxSw1 = 1.0; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + row);
        }
        dd[0] = _idxSw0;
        dd[1] = _idxSw1;
        dd[2] = 0.0;
        dd[3] = 0.0;
        return dest;
    }

    /**
     * Private body of {@code getRow}, specialized by runtime matrix properties; reached only
     * through the public {@code getRow} dispatcher.
     */
    private Double4 getRow_general(int row, @Mutated Double4 dest) {
        double[] sd = this.data;
        double[] dd = ((Double4Impl) dest).data;
        double _idxSw0;
        double _idxSw1;
        double _idxSw2;
        double _idxSw3;
        switch (row) {
            case 0: _idxSw0 = sd[0]; _idxSw1 = sd[1]; _idxSw2 = sd[2]; _idxSw3 = sd[3]; break;
            case 1: _idxSw0 = sd[4]; _idxSw1 = sd[5]; _idxSw2 = sd[6]; _idxSw3 = sd[7]; break;
            default: throw new IndexOutOfBoundsException("Index out of range: " + row);
        }
        dd[0] = _idxSw0;
        dd[1] = _idxSw1;
        dd[2] = _idxSw2;
        dd[3] = _idxSw3;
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
    public Double4 getRow(int row, @Mutated Double4 dest) {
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
            return java.lang.Math.sqrt(java.lang.Math.fma(sd[0], sd[0], sd[1] * sd[1]) + java.lang.Math.fma(sd[2], sd[2], sd[3] * sd[3]) + (java.lang.Math.fma(sd[4], sd[4], sd[5] * sd[5]) + java.lang.Math.fma(sd[6], sd[6], sd[7] * sd[7])));
        } else {
            double[] sd = this.data;
            return java.lang.Math.sqrt(sd[0] * sd[0] + sd[1] * sd[1] + (sd[2] * sd[2] + sd[3] * sd[3]) + (sd[4] * sd[4] + sd[5] * sd[5] + (sd[6] * sd[6] + sd[7] * sd[7])));
        }
    }

    /**
     * Private body of {@code transpose}, specialized by runtime matrix properties; reached only
     * through the public {@code transpose} dispatcher.
     */
    private Double4x2 transpose_identity(@Mutated Double4x2 dest) {
        double[] dd = ((Double4x2Impl) dest).data;
        double[] _DATA_0 = DATA_0;
        if (DoubleVector.SPECIES_PREFERRED.length() >= 8) {
            DoubleVector.fromArray(DoubleVector.SPECIES_512, _DATA_0, 0).intoArray(dd, 0);
        } else {
            DoubleVector.fromArray(COL_SPECIES, _DATA_0, 0).intoArray(dd, 0);
            DoubleVector.fromArray(COL_SPECIES, _DATA_0, 4).intoArray(dd, 4);
        }
        ((Double4x2Impl) dest).properties = Joml.BIT_IDENTITY;
        return dest;
    }

    /**
     * Private body of {@code transpose}, specialized by runtime matrix properties; reached only
     * through the public {@code transpose} dispatcher.
     */
    private Double4x2 transpose_general(@Mutated Double4x2 dest) {
        double[] sd = this.data;
        double[] dd = ((Double4x2Impl) dest).data;
        var _col1 = DoubleVector.fromArray(COL_SPECIES, sd, 4);
        DoubleVector.fromArray(COL_SPECIES, sd, 0).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Double4x2Impl) dest).properties = 0;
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
    public Double4x2 transpose(@Mutated Double4x2 dest) {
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
    public Double2x4 add(Double2x4R other, @Mutated Double2x4 dest) {
        if (COL_NARROW) return add_narrow(other, dest);
        double[] sd = this.data;
        double[] otherData = ((Double2x4Impl) other).data;
        double[] dd = ((Double2x4Impl) dest).data;
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _lanes = _sp.length();
        int _i = 0;
        for (; _i + _lanes <= 8; _i += _lanes) {
            DoubleVector.fromArray(_sp, otherData, _i).add(DoubleVector.fromArray(_sp, sd, _i)).intoArray(dd, _i);
        }
        for (; _i < 8; _i++) {
            dd[_i] = otherData[_i] + sd[_i];
        }
        ((Double2x4Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Add ({@code m00}, {@code m01}, {@code m02}, {@code m03}, {@code m10}, {@code m11},
     * {@code m12}, {@code m13}) to this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m02 the element in row 0, column 2 of the matrix
     * @param m03 the element in row 0, column 3 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @param m13 the element in row 1, column 3 of the matrix
     * @param dest the destination
     * @return dest
     */
    public Double2x4 add(double m00, double m01, double m02, double m03, double m10, double m11, double m12, double m13, @Mutated Double2x4 dest) {
        if (COL_NARROW) return add_narrow(m00, m01, m02, m03, m10, m11, m12, m13, dest);
        double[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        var _col1 = DoubleVector.zero(COL_SPECIES).withLane(0, m10).withLane(1, m11).withLane(2, m12).withLane(3, m13).add(DoubleVector.fromArray(COL_SPECIES, sd, 4));
        DoubleVector.zero(COL_SPECIES).withLane(0, m00).withLane(1, m01).withLane(2, m02).withLane(3, m03).add(DoubleVector.fromArray(COL_SPECIES, sd, 0)).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Double2x4Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Double2x4 mul_general_fma(double scalar, @Mutated Double2x4 dest) {
        double[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        var _sv0 = DoubleVector.broadcast(COL_SPECIES, scalar);
        var _col1 = _sv0.mul(DoubleVector.fromArray(COL_SPECIES, sd, 4));
        _sv0.mul(DoubleVector.fromArray(COL_SPECIES, sd, 0)).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Double2x4Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Double2x4 mul_general_mulAdd(double scalar, @Mutated Double2x4 dest) {
        double[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        var _sv0 = DoubleVector.broadcast(COL_SPECIES, scalar);
        var _col1 = _sv0.mul(DoubleVector.fromArray(COL_SPECIES, sd, 4));
        _sv0.mul(DoubleVector.fromArray(COL_SPECIES, sd, 0)).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Double2x4Impl) dest).properties = 0;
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
    public Double2x4 mul(double scalar, @Mutated Double2x4 dest) {
        if (COL_NARROW) return mul_narrow(scalar, dest);
        if (this.properties >= Joml.BIT_IDENTITY) {
            double[] dd = ((Double2x4Impl) dest).data;
            var _sv0 = DoubleVector.broadcast(COL_SPECIES, 0.0);
            _sv0.withLane(0, scalar).intoArray(dd, 0);
            _sv0.withLane(1, scalar).intoArray(dd, 4);
            ((Double2x4Impl) dest).properties = 0;
            return dest;
        }
        return org.joml2.internal.FmaSwitch.ON ? mul_general_fma(scalar, dest) : mul_general_mulAdd(scalar, dest);
    }

    /**
     * Multiply each component of this matrix by {@code scalar}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param scalar the factor to multiply each component by
     * @return this (a new instance when {@code Joml.RETURN_NEW} is enabled)
     */
    @Mutated public Double2x4 mul(double scalar) {
        if (COL_NARROW) return mul_narrow(scalar);
        if (org.joml2.internal.FmaSwitch.ON) {
            if (Joml.RETURN_NEW) return mul(scalar, Joml.double2x4());
            if (this.properties >= Joml.BIT_IDENTITY) {
                double[] dd = this.data;
                dd[0] = scalar;
                dd[5] = scalar;
                this.properties = 0;
                return this;
            }
            return mul_general_fma(scalar, this);
        } else {
            if (Joml.RETURN_NEW) return mul(scalar, Joml.double2x4());
            if (this.properties >= Joml.BIT_IDENTITY) {
                double[] dd = this.data;
                dd[0] = scalar;
                dd[5] = scalar;
                this.properties = 0;
                return this;
            }
            return mul_general_mulAdd(scalar, this);
        }
    }

    /**
     * Negate this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public Double2x4 negate(@Mutated Double2x4 dest) {
        if (COL_NARROW) return negate_narrow(dest);
        double[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        var _col1 = DoubleVector.fromArray(COL_SPECIES, sd, 4).neg();
        DoubleVector.fromArray(COL_SPECIES, sd, 0).neg().intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Double2x4Impl) dest).properties = 0;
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
    public Double2x4 sub(Double2x4R other, @Mutated Double2x4 dest) {
        if (COL_NARROW) return sub_narrow(other, dest);
        double[] sd = this.data;
        double[] otherData = ((Double2x4Impl) other).data;
        double[] dd = ((Double2x4Impl) dest).data;
        var _sp = DoubleVector.SPECIES_PREFERRED;
        int _lanes = _sp.length();
        int _i = 0;
        for (; _i + _lanes <= 8; _i += _lanes) {
            DoubleVector.fromArray(_sp, sd, _i).sub(DoubleVector.fromArray(_sp, otherData, _i)).intoArray(dd, _i);
        }
        for (; _i < 8; _i++) {
            dd[_i] = sd[_i] - otherData[_i];
        }
        ((Double2x4Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Subtract ({@code m00}, {@code m01}, {@code m02}, {@code m03}, {@code m10}, {@code m11},
     * {@code m12}, {@code m13}) from this matrix and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m02 the element in row 0, column 2 of the matrix
     * @param m03 the element in row 0, column 3 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @param m13 the element in row 1, column 3 of the matrix
     * @param dest the destination
     * @return dest
     */
    public Double2x4 sub(double m00, double m01, double m02, double m03, double m10, double m11, double m12, double m13, @Mutated Double2x4 dest) {
        if (COL_NARROW) return sub_narrow(m00, m01, m02, m03, m10, m11, m12, m13, dest);
        double[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        var _col1 = DoubleVector.fromArray(COL_SPECIES, sd, 4).sub(DoubleVector.zero(COL_SPECIES).withLane(0, m10).withLane(1, m11).withLane(2, m12).withLane(3, m13));
        DoubleVector.fromArray(COL_SPECIES, sd, 0).sub(DoubleVector.zero(COL_SPECIES).withLane(0, m00).withLane(1, m01).withLane(2, m02).withLane(3, m03)).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Double2x4Impl) dest).properties = 0;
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
    @Mutated public Double2x4 set(Double2x4R v) {
        if (COL_NARROW) return set_narrow(v);
        double[] dd = this.data;
        double[] vData = ((Double2x4Impl) v).data;
        var _col1 = DoubleVector.fromArray(COL_SPECIES, vData, 4);
        DoubleVector.fromArray(COL_SPECIES, vData, 0).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        this.properties = ((Double2x4Impl) v).properties;
        return this;
    }

    /**
     * Set this matrix to the given values.
     * <p>
     * Valid input: the package defaults apply.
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
    @Mutated public Double2x4 set(double m00, double m01, double m02, double m03, double m10, double m11, double m12, double m13) {
        double[] dd = this.data;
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
     * Convert this matrix to {@code float} precision and store the result in {@code dest}.
     * <p>
     * The conversion may lose precision or range.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param dest the destination
     * @return dest
     */
    public Float2x4 toFloat(@Mutated Float2x4 dest) {
        double[] sd = this.data;
        float[] dd = ((Float2x4Impl) dest).data;
        dd[0] = (float) sd[0];
        dd[1] = (float) sd[1];
        dd[2] = (float) sd[2];
        dd[3] = (float) sd[3];
        dd[4] = (float) sd[4];
        dd[5] = (float) sd[5];
        dd[6] = (float) sd[6];
        dd[7] = (float) sd[7];
        ((Float2x4Impl) dest).properties = this.properties;
        return dest;
    }

    /**
     * Set this matrix to the identity.
     * <p>
     * Valid input: no input required.
     *
     * @return this
     */
    @Mutated public Double2x4 makeIdentity() {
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
    public Double2x4 lerp(Double2x4R other, double t, @Mutated Double2x4 dest) {
        if (COL_NARROW) return lerp_narrow(other, t, dest);
        if (SimdMath.USE_FMA) return lerp_fma(other, t, dest);
        return lerp_mulAdd(other, t, dest);
    }

    private Double2x4 lerp_fma(Double2x4R other, double t, @Mutated Double2x4 dest) {
        double[] sd = this.data;
        double[] otherData = ((Double2x4Impl) other).data;
        double[] dd = ((Double2x4Impl) dest).data;
        var _sv0 = DoubleVector.broadcast(COL_SPECIES, t);
        var _sv1 = DoubleVector.fromArray(COL_SPECIES, sd, 0);
        var _sv2 = DoubleVector.fromArray(COL_SPECIES, sd, 4);
        var _col1 = _sv0.fma(DoubleVector.fromArray(COL_SPECIES, otherData, 4).sub(_sv2), _sv2);
        _sv0.fma(DoubleVector.fromArray(COL_SPECIES, otherData, 0).sub(_sv1), _sv1).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Double2x4Impl) dest).properties = this.properties & ((Double2x4Impl) other).properties;
        return dest;
    }

    private Double2x4 lerp_mulAdd(Double2x4R other, double t, @Mutated Double2x4 dest) {
        double[] sd = this.data;
        double[] otherData = ((Double2x4Impl) other).data;
        double[] dd = ((Double2x4Impl) dest).data;
        var _sv0 = DoubleVector.broadcast(COL_SPECIES, t);
        var _sv1 = DoubleVector.fromArray(COL_SPECIES, sd, 0);
        var _sv2 = DoubleVector.fromArray(COL_SPECIES, sd, 4);
        var _col1 = _sv0.mul(DoubleVector.fromArray(COL_SPECIES, otherData, 4).sub(_sv2)).add(_sv2);
        _sv0.mul(DoubleVector.fromArray(COL_SPECIES, otherData, 0).sub(_sv1)).add(_sv1).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Double2x4Impl) dest).properties = this.properties & ((Double2x4Impl) other).properties;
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
     * shows when this component is much larger in magnitude than the other one (1e17 towards 1 ends
     * at 0).
     * <p>
     * Valid input: the package defaults apply.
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
     * @param dest the destination
     * @return dest
     */
    public Double2x4 lerp(double m00, double m01, double m02, double m03, double m10, double m11, double m12, double m13, double t, @Mutated Double2x4 dest) {
        if (COL_NARROW) return lerp_narrow(m00, m01, m02, m03, m10, m11, m12, m13, t, dest);
        if (SimdMath.USE_FMA) {
            double[] sd = this.data;
            double[] dd = ((Double2x4Impl) dest).data;
            var _sv0 = DoubleVector.broadcast(COL_SPECIES, t);
            var _sv1 = DoubleVector.fromArray(COL_SPECIES, sd, 0);
            var _sv2 = DoubleVector.fromArray(COL_SPECIES, sd, 4);
            _sv0.fma(DoubleVector.zero(COL_SPECIES).withLane(0, m00).withLane(1, m01).withLane(2, m02).withLane(3, m03).sub(_sv1), _sv1).intoArray(dd, 0);
            _sv0.fma(DoubleVector.zero(COL_SPECIES).withLane(0, m10).withLane(1, m11).withLane(2, m12).withLane(3, m13).sub(_sv2), _sv2).intoArray(dd, 4);
            ((Double2x4Impl) dest).properties = 0;
            return dest;
        }
        return lerp_mulAdd(m00, m01, m02, m03, m10, m11, m12, m13, t, dest);
    }

    private Double2x4 lerp_mulAdd(double m00, double m01, double m02, double m03, double m10, double m11, double m12, double m13, double t, @Mutated Double2x4 dest) {
        double[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        var _sv0 = DoubleVector.broadcast(COL_SPECIES, t);
        var _sv1 = DoubleVector.fromArray(COL_SPECIES, sd, 0);
        var _sv2 = DoubleVector.fromArray(COL_SPECIES, sd, 4);
        _sv0.mul(DoubleVector.zero(COL_SPECIES).withLane(0, m00).withLane(1, m01).withLane(2, m02).withLane(3, m03).sub(_sv1)).add(_sv1).intoArray(dd, 0);
        _sv0.mul(DoubleVector.zero(COL_SPECIES).withLane(0, m10).withLane(1, m11).withLane(2, m12).withLane(3, m13).sub(_sv2)).add(_sv2).intoArray(dd, 4);
        ((Double2x4Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Double2x4 mul_general_fma(Double2x4R right, @Mutated Double2x4 dest) {
        double[] sd = this.data;
        double[] rightData = ((Double2x4Impl) right).data;
        double[] dd = ((Double2x4Impl) dest).data;
        double _rd0 = rightData[0];
        double _rd1 = rightData[1];
        double _rd2 = rightData[2];
        double _rd3 = rightData[3];
        double _rd4 = rightData[4];
        double _rd5 = rightData[5];
        double _rd6 = rightData[6];
        double _rd7 = rightData[7];
        double _rd8 = sd[0];
        double _rd9 = sd[1];
        double _rd10 = sd[4];
        double _rd11 = sd[5];
        dd[0] = java.lang.Math.fma(_rd0, _rd8, _rd4 * _rd9);
        dd[1] = java.lang.Math.fma(_rd1, _rd8, _rd5 * _rd9);
        dd[2] = java.lang.Math.fma(_rd2, _rd8, java.lang.Math.fma(_rd6, _rd9, sd[2]));
        dd[3] = java.lang.Math.fma(_rd3, _rd8, java.lang.Math.fma(_rd7, _rd9, sd[3]));
        dd[4] = java.lang.Math.fma(_rd0, _rd10, _rd4 * _rd11);
        dd[5] = java.lang.Math.fma(_rd1, _rd10, _rd5 * _rd11);
        dd[6] = java.lang.Math.fma(_rd2, _rd10, java.lang.Math.fma(_rd6, _rd11, sd[6]));
        dd[7] = java.lang.Math.fma(_rd3, _rd10, java.lang.Math.fma(_rd7, _rd11, sd[7]));
        ((Double2x4Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Double2x4 mul_general_mulAdd(Double2x4R right, @Mutated Double2x4 dest) {
        double[] sd = this.data;
        double[] rightData = ((Double2x4Impl) right).data;
        double[] dd = ((Double2x4Impl) dest).data;
        double _rd0 = rightData[0];
        double _rd1 = rightData[1];
        double _rd2 = rightData[2];
        double _rd3 = rightData[3];
        double _rd4 = rightData[4];
        double _rd5 = rightData[5];
        double _rd6 = rightData[6];
        double _rd7 = rightData[7];
        double _rd8 = sd[0];
        double _rd9 = sd[1];
        double _rd10 = sd[4];
        double _rd11 = sd[5];
        dd[0] = _rd0 * _rd8 + _rd4 * _rd9;
        dd[1] = _rd1 * _rd8 + _rd5 * _rd9;
        dd[2] = _rd2 * _rd8 + (_rd6 * _rd9 + sd[2]);
        dd[3] = _rd3 * _rd8 + (_rd7 * _rd9 + sd[3]);
        dd[4] = _rd0 * _rd10 + _rd4 * _rd11;
        dd[5] = _rd1 * _rd10 + _rd5 * _rd11;
        dd[6] = _rd2 * _rd10 + (_rd6 * _rd11 + sd[6]);
        dd[7] = _rd3 * _rd10 + (_rd7 * _rd11 + sd[7]);
        ((Double2x4Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Multiply this matrix by {@code right} and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the other
     * operand. In {@code M * R * v}, {@code R} acts first.
     * <p>
     * Fill missing entries of both matrices from the identity matrix, multiply, then keep the rows
     * and columns that fit the result.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param right the right operand
     * @param dest the destination
     * @return dest
     */
    public Double2x4 mul(Double2x4R right, @Mutated Double2x4 dest) {
        if (COL_NARROW) return mul_narrow(right, dest);
        if (org.joml2.internal.FmaSwitch.ON) {
            if (this.properties >= Joml.BIT_IDENTITY) return dest.set(right);
            int q = ((Double2x4Impl) right).properties;
            if (q >= Joml.BIT_IDENTITY) return dest.set(this);
            return mul_general_fma(right, dest);
        } else {
            if (this.properties >= Joml.BIT_IDENTITY) return dest.set(right);
            int q = ((Double2x4Impl) right).properties;
            if (q >= Joml.BIT_IDENTITY) return dest.set(this);
            return mul_general_mulAdd(right, dest);
        }
    }

    /**
     * Multiply this matrix by {@code right}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the other
     * operand. In {@code M * R * v}, {@code R} acts first.
     * <p>
     * Fill missing entries of both matrices from the identity matrix, multiply, then keep the rows
     * and columns that fit the result.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param right the right operand
     * @return this (a new instance when {@code Joml.RETURN_NEW} is enabled)
     */
    @Mutated public Double2x4 mul(Double2x4R right) {
        if (COL_NARROW) return mul_narrow(right);
        if (org.joml2.internal.FmaSwitch.ON) {
            if (Joml.RETURN_NEW) return mul(right, Joml.double2x4());
            if (this.properties >= Joml.BIT_IDENTITY) return this.set(right);
            int q = ((Double2x4Impl) right).properties;
            if (q >= Joml.BIT_IDENTITY) return this;
            return mul_general_fma(right, this);
        } else {
            if (Joml.RETURN_NEW) return mul(right, Joml.double2x4());
            if (this.properties >= Joml.BIT_IDENTITY) return this.set(right);
            int q = ((Double2x4Impl) right).properties;
            if (q >= Joml.BIT_IDENTITY) return this;
            return mul_general_mulAdd(right, this);
        }
    }

    /**
     * Multiply this matrix by ({@code m00}, {@code m01}, {@code m02}, {@code m03}, {@code m10},
     * {@code m11}, {@code m12}, {@code m13}) and store the result in {@code dest}.
     * <p>
     * The result is {@code M * R}, where {@code M} is this matrix and {@code R} is the other
     * operand. In {@code M * R * v}, {@code R} acts first.
     * <p>
     * Fill missing entries of both matrices from the identity matrix, multiply, then keep the rows
     * and columns that fit the result.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m02 the element in row 0, column 2 of the matrix
     * @param m03 the element in row 0, column 3 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @param m13 the element in row 1, column 3 of the matrix
     * @param dest the destination
     * @return dest
     */
    public Double2x4 mul(double m00, double m01, double m02, double m03, double m10, double m11, double m12, double m13, @Mutated Double2x4 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return mul_mulAdd(m00, m01, m02, m03, m10, m11, m12, m13, dest);
        double[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[4];
        double _rd3 = sd[5];
        dd[0] = java.lang.Math.fma(m00, _rd0, m10 * _rd1);
        dd[1] = java.lang.Math.fma(m01, _rd0, m11 * _rd1);
        dd[2] = java.lang.Math.fma(m02, _rd0, java.lang.Math.fma(m12, _rd1, sd[2]));
        dd[3] = java.lang.Math.fma(m03, _rd0, java.lang.Math.fma(m13, _rd1, sd[3]));
        dd[4] = java.lang.Math.fma(m00, _rd2, m10 * _rd3);
        dd[5] = java.lang.Math.fma(m01, _rd2, m11 * _rd3);
        dd[6] = java.lang.Math.fma(m02, _rd2, java.lang.Math.fma(m12, _rd3, sd[6]));
        dd[7] = java.lang.Math.fma(m03, _rd2, java.lang.Math.fma(m13, _rd3, sd[7]));
        ((Double2x4Impl) dest).properties = 0;
        return dest;
    }

    /** {@code mul} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double2x4 mul_mulAdd(double m00, double m01, double m02, double m03, double m10, double m11, double m12, double m13, @Mutated Double2x4 dest) {
        double[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[4];
        double _rd3 = sd[5];
        dd[0] = m00 * _rd0 + m10 * _rd1;
        dd[1] = m01 * _rd0 + m11 * _rd1;
        dd[2] = m02 * _rd0 + (m12 * _rd1 + sd[2]);
        dd[3] = m03 * _rd0 + (m13 * _rd1 + sd[3]);
        dd[4] = m00 * _rd2 + m10 * _rd3;
        dd[5] = m01 * _rd2 + m11 * _rd3;
        dd[6] = m02 * _rd2 + (m12 * _rd3 + sd[6]);
        dd[7] = m03 * _rd2 + (m13 * _rd3 + sd[7]);
        ((Double2x4Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Double2x4 preMul_general_fma(Double2x4R other, @Mutated Double2x4 dest) {
        double[] sd = this.data;
        double[] otherData = ((Double2x4Impl) other).data;
        double[] dd = ((Double2x4Impl) dest).data;
        double _rd0 = otherData[0];
        double _rd1 = otherData[1];
        double _rd2 = otherData[4];
        double _rd3 = otherData[5];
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
        dd[2] = java.lang.Math.fma(_rd0, _rd6, java.lang.Math.fma(_rd1, _rd10, otherData[2]));
        dd[3] = java.lang.Math.fma(_rd0, _rd7, java.lang.Math.fma(_rd1, _rd11, otherData[3]));
        dd[4] = java.lang.Math.fma(_rd2, _rd4, _rd3 * _rd8);
        dd[5] = java.lang.Math.fma(_rd2, _rd5, _rd3 * _rd9);
        dd[6] = java.lang.Math.fma(_rd2, _rd6, java.lang.Math.fma(_rd3, _rd10, otherData[6]));
        dd[7] = java.lang.Math.fma(_rd2, _rd7, java.lang.Math.fma(_rd3, _rd11, otherData[7]));
        ((Double2x4Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Private body of {@code preMul}, specialized by runtime matrix properties; reached only
     * through the public {@code preMul} dispatcher.
     */
    private Double2x4 preMul_general_mulAdd(Double2x4R other, @Mutated Double2x4 dest) {
        double[] sd = this.data;
        double[] otherData = ((Double2x4Impl) other).data;
        double[] dd = ((Double2x4Impl) dest).data;
        double _rd0 = otherData[0];
        double _rd1 = otherData[1];
        double _rd2 = otherData[4];
        double _rd3 = otherData[5];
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
        dd[2] = _rd0 * _rd6 + (_rd1 * _rd10 + otherData[2]);
        dd[3] = _rd0 * _rd7 + (_rd1 * _rd11 + otherData[3]);
        dd[4] = _rd2 * _rd4 + _rd3 * _rd8;
        dd[5] = _rd2 * _rd5 + _rd3 * _rd9;
        dd[6] = _rd2 * _rd6 + (_rd3 * _rd10 + otherData[6]);
        dd[7] = _rd2 * _rd7 + (_rd3 * _rd11 + otherData[7]);
        ((Double2x4Impl) dest).properties = 0;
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
    public Double2x4 preMul(Double2x4R other, @Mutated Double2x4 dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            if (this.properties >= Joml.BIT_IDENTITY) return dest.set(other);
            int q = ((Double2x4Impl) other).properties;
            if (q >= Joml.BIT_IDENTITY) return dest.set(this);
            return preMul_general_fma(other, dest);
        } else {
            if (this.properties >= Joml.BIT_IDENTITY) return dest.set(other);
            int q = ((Double2x4Impl) other).properties;
            if (q >= Joml.BIT_IDENTITY) return dest.set(this);
            return preMul_general_mulAdd(other, dest);
        }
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
    @Mutated public Double2x4 preMul(Double2x4R other) {
        if (org.joml2.internal.FmaSwitch.ON) {
            if (Joml.RETURN_NEW) return preMul(other, Joml.double2x4());
            if (this.properties >= Joml.BIT_IDENTITY) return this.set(other);
            int q = ((Double2x4Impl) other).properties;
            if (q >= Joml.BIT_IDENTITY) return this;
            return preMul_general_fma(other, this);
        } else {
            if (Joml.RETURN_NEW) return preMul(other, Joml.double2x4());
            if (this.properties >= Joml.BIT_IDENTITY) return this.set(other);
            int q = ((Double2x4Impl) other).properties;
            if (q >= Joml.BIT_IDENTITY) return this;
            return preMul_general_mulAdd(other, this);
        }
    }

    /**
     * Pre-multiply the transformation ({@code m00}, {@code m01}, {@code m02}, {@code m03},
     * {@code m10}, {@code m11}, {@code m12}, {@code m13}) onto this matrix and store the result in
     * {@code dest}.
     * <p>
     * The result is {@code T * M}, where {@code M} is this matrix and {@code T} is the given
     * transformation. In {@code T * M * v}, {@code T} acts last.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param m00 the element in row 0, column 0 of the matrix
     * @param m01 the element in row 0, column 1 of the matrix
     * @param m02 the element in row 0, column 2 of the matrix
     * @param m03 the element in row 0, column 3 of the matrix
     * @param m10 the element in row 1, column 0 of the matrix
     * @param m11 the element in row 1, column 1 of the matrix
     * @param m12 the element in row 1, column 2 of the matrix
     * @param m13 the element in row 1, column 3 of the matrix
     * @param dest the destination
     * @return dest
     */
    public Double2x4 preMul(double m00, double m01, double m02, double m03, double m10, double m11, double m12, double m13, @Mutated Double2x4 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return preMul_mulAdd(m00, m01, m02, m03, m10, m11, m12, m13, dest);
        double[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = java.lang.Math.fma(m00, _rd0, m01 * _rd4);
        dd[1] = java.lang.Math.fma(m00, _rd1, m01 * _rd5);
        dd[2] = java.lang.Math.fma(m00, _rd2, java.lang.Math.fma(m01, _rd6, m02));
        dd[3] = java.lang.Math.fma(m00, _rd3, java.lang.Math.fma(m01, _rd7, m03));
        dd[4] = java.lang.Math.fma(m10, _rd0, m11 * _rd4);
        dd[5] = java.lang.Math.fma(m10, _rd1, m11 * _rd5);
        dd[6] = java.lang.Math.fma(m10, _rd2, java.lang.Math.fma(m11, _rd6, m12));
        dd[7] = java.lang.Math.fma(m10, _rd3, java.lang.Math.fma(m11, _rd7, m13));
        ((Double2x4Impl) dest).properties = 0;
        return dest;
    }

    /** {@code preMul} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private Double2x4 preMul_mulAdd(double m00, double m01, double m02, double m03, double m10, double m11, double m12, double m13, @Mutated Double2x4 dest) {
        double[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        double _rd0 = sd[0];
        double _rd1 = sd[1];
        double _rd2 = sd[2];
        double _rd3 = sd[3];
        double _rd4 = sd[4];
        double _rd5 = sd[5];
        double _rd6 = sd[6];
        double _rd7 = sd[7];
        dd[0] = m00 * _rd0 + m01 * _rd4;
        dd[1] = m00 * _rd1 + m01 * _rd5;
        dd[2] = m00 * _rd2 + (m01 * _rd6 + m02);
        dd[3] = m00 * _rd3 + (m01 * _rd7 + m03);
        dd[4] = m10 * _rd0 + m11 * _rd4;
        dd[5] = m10 * _rd1 + m11 * _rd5;
        dd[6] = m10 * _rd2 + (m11 * _rd6 + m12);
        dd[7] = m10 * _rd3 + (m11 * _rd7 + m13);
        ((Double2x4Impl) dest).properties = 0;
        return dest;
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
    public Double2x4 addScaled(Double2x4R other, double weight, @Mutated Double2x4 dest) {
        if (COL_NARROW) return addScaled_narrow(other, weight, dest);
        if (SimdMath.USE_FMA) return addScaled_fma(other, weight, dest);
        return addScaled_mulAdd(other, weight, dest);
    }

    private Double2x4 addScaled_fma(Double2x4R other, double weight, @Mutated Double2x4 dest) {
        double[] sd = this.data;
        double[] otherData = ((Double2x4Impl) other).data;
        double[] dd = ((Double2x4Impl) dest).data;
        var _sv0 = DoubleVector.broadcast(COL_SPECIES, weight);
        var _col1 = _sv0.fma(DoubleVector.fromArray(COL_SPECIES, otherData, 4), DoubleVector.fromArray(COL_SPECIES, sd, 4));
        _sv0.fma(DoubleVector.fromArray(COL_SPECIES, otherData, 0), DoubleVector.fromArray(COL_SPECIES, sd, 0)).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Double2x4Impl) dest).properties = 0;
        return dest;
    }

    private Double2x4 addScaled_mulAdd(Double2x4R other, double weight, @Mutated Double2x4 dest) {
        double[] sd = this.data;
        double[] otherData = ((Double2x4Impl) other).data;
        double[] dd = ((Double2x4Impl) dest).data;
        var _sv0 = DoubleVector.broadcast(COL_SPECIES, weight);
        var _col1 = _sv0.mul(DoubleVector.fromArray(COL_SPECIES, otherData, 4)).add(DoubleVector.fromArray(COL_SPECIES, sd, 4));
        _sv0.mul(DoubleVector.fromArray(COL_SPECIES, otherData, 0)).add(DoubleVector.fromArray(COL_SPECIES, sd, 0)).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Double2x4Impl) dest).properties = 0;
        return dest;
    }

    /**
     * Add ({@code m00}, {@code m01}, {@code m02}, {@code m03}, {@code m10}, {@code m11},
     * {@code m12}, {@code m13}) scaled by {@code weight} to this matrix and store the result in
     * {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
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
     * @param dest the destination
     * @return dest
     */
    public Double2x4 addScaled(double m00, double m01, double m02, double m03, double m10, double m11, double m12, double m13, double weight, @Mutated Double2x4 dest) {
        if (COL_NARROW) return addScaled_narrow(m00, m01, m02, m03, m10, m11, m12, m13, weight, dest);
        VectorSpecies<Double> _COL_SPECIES = COL_SPECIES;
        if (SimdMath.USE_FMA) {
            double[] sd = this.data;
            double[] dd = ((Double2x4Impl) dest).data;
            var _sv0 = DoubleVector.broadcast(_COL_SPECIES, weight);
            var _col1 = _sv0.fma(DoubleVector.zero(_COL_SPECIES).withLane(0, m10).withLane(1, m11).withLane(2, m12).withLane(3, m13), DoubleVector.fromArray(_COL_SPECIES, sd, 4));
            _sv0.fma(DoubleVector.zero(_COL_SPECIES).withLane(0, m00).withLane(1, m01).withLane(2, m02).withLane(3, m03), DoubleVector.fromArray(_COL_SPECIES, sd, 0)).intoArray(dd, 0);
            _col1.intoArray(dd, 4);
            ((Double2x4Impl) dest).properties = 0;
            return dest;
        }
        double[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        var _sv0 = DoubleVector.broadcast(_COL_SPECIES, weight);
        var _col1 = _sv0.mul(DoubleVector.zero(_COL_SPECIES).withLane(0, m10).withLane(1, m11).withLane(2, m12).withLane(3, m13)).add(DoubleVector.fromArray(_COL_SPECIES, sd, 4));
        _sv0.mul(DoubleVector.zero(_COL_SPECIES).withLane(0, m00).withLane(1, m01).withLane(2, m02).withLane(3, m03)).add(DoubleVector.fromArray(_COL_SPECIES, sd, 0)).intoArray(dd, 0);
        _col1.intoArray(dd, 4);
        ((Double2x4Impl) dest).properties = 0;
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
    public Double2 mul(Double4R v, @Mutated Double2 dest) {
        double[] vData = ((Double4Impl) v).data;
        if (COL_NARROW) return mul_narrow(v, dest);
        double vX = vData[0];
        double vY = vData[1];
        double vZ = vData[2];
        double vW = vData[3];
        if (this.properties >= Joml.BIT_IDENTITY) {
            double[] dd = ((Double2Impl) dest).data;
            dd[0] = vX;
            dd[1] = vY;
            return dest;
        }
        return org.joml2.internal.FmaSwitch.ON ? mul_general_fma(vX, vY, vZ, vW, dest) : mul_general_mulAdd(vX, vY, vZ, vW, dest);
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Double2 mul_general_fma(double vX, double vY, double vZ, double vW, @Mutated Double2 dest) {
        double[] sd = this.data;
        double[] dd = ((Double2Impl) dest).data;
        dd[0] = java.lang.Math.fma(sd[3], vW, java.lang.Math.fma(sd[2], vZ, java.lang.Math.fma(sd[0], vX, sd[1] * vY)));
        dd[1] = java.lang.Math.fma(sd[7], vW, java.lang.Math.fma(sd[6], vZ, java.lang.Math.fma(sd[4], vX, sd[5] * vY)));
        return dest;
    }

    /**
     * Private body of {@code mul}, specialized by runtime matrix properties; reached only through
     * the public {@code mul} dispatcher.
     */
    private Double2 mul_general_mulAdd(double vX, double vY, double vZ, double vW, @Mutated Double2 dest) {
        double[] sd = this.data;
        double[] dd = ((Double2Impl) dest).data;
        dd[0] = sd[3] * vW + (sd[2] * vZ + (sd[0] * vX + sd[1] * vY));
        dd[1] = sd[7] * vW + (sd[6] * vZ + (sd[4] * vX + sd[5] * vY));
        return dest;
    }

    /**
     * Compute the matrix-vector product {@code this * v} and store the result in {@code dest}.
     * <p>
     * Valid input: the package defaults apply.
     *
     * @param vX the {@code x} component of the vector {@code (vX, vY, vZ, vW)}
     * @param vY the {@code y} component of the vector {@code (vX, vY, vZ, vW)}
     * @param vZ the {@code z} component of the vector {@code (vX, vY, vZ, vW)}
     * @param vW the {@code w} component of the vector {@code (vX, vY, vZ, vW)}
     * @param dest the destination
     * @return dest
     */
    public Double2 mul(double vX, double vY, double vZ, double vW, @Mutated Double2 dest) {
        if (COL_NARROW) return mul_narrow(vX, vY, vZ, vW, dest);
        if (this.properties >= Joml.BIT_IDENTITY) {
            double[] dd = ((Double2Impl) dest).data;
            dd[0] = vX;
            dd[1] = vY;
            return dest;
        }
        return org.joml2.internal.FmaSwitch.ON ? mul_general_fma(vX, vY, vZ, vW, dest) : mul_general_mulAdd(vX, vY, vZ, vW, dest);
    }

    public double m00() { return data[0]; }
    public double m01() { return data[1]; }
    public double m02() { return data[2]; }
    public double m03() { return data[3]; }
    public double m10() { return data[4]; }
    public double m11() { return data[5]; }
    public double m12() { return data[6]; }
    public double m13() { return data[7]; }

    @Override public String toString() {
        return "Double2x4(\n    " + this.data[0] + ", " + this.data[1] + ", " + this.data[2] + ", " + this.data[3] + "\n    " + this.data[4] + ", " + this.data[5] + ", " + this.data[6] + ", " + this.data[7] + "\n)";
    }

    @Override public boolean equals(@org.jspecify.annotations.Nullable Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Double2x4Impl)) return false;
        Double2x4Impl o = (Double2x4Impl) obj;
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

    @Override public boolean equalsEpsilon(Double2x4R other, double epsilon) {
        double[] otherData = ((Double2x4Impl) other).data;
        double[] sd = this.data;
        return java.lang.Math.abs(sd[0] - otherData[0]) <= epsilon
            && java.lang.Math.abs(sd[1] - otherData[1]) <= epsilon
            && java.lang.Math.abs(sd[2] - otherData[2]) <= epsilon
            && java.lang.Math.abs(sd[3] - otherData[3]) <= epsilon
            && java.lang.Math.abs(sd[4] - otherData[4]) <= epsilon
            && java.lang.Math.abs(sd[5] - otherData[5]) <= epsilon
            && java.lang.Math.abs(sd[6] - otherData[6]) <= epsilon
            && java.lang.Math.abs(sd[7] - otherData[7]) <= epsilon;
    }

    public double[] storeCM(@Mutated double[] dest, int offset) {
        if (dest == this.data) return storeCM_aliased(dest, offset);
        return storeCM_distinct(dest, offset);
    }

    private double[] storeCM_distinct(double[] dest, int offset) {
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

    private double[] storeCM_aliased(double[] dest, int offset) {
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

    @Mutated public Double2x4 loadCM(double[] src, int offset) {
        if (src == this.data) return loadCM_aliased(src, offset);
        return loadCM_distinct(src, offset);
    }

    private Double2x4 loadCM_distinct(double[] src, int offset) {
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

    private Double2x4 loadCM_aliased(double[] src, int offset) {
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

    @Mutated public Double2x4 loadCM(DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, buf.position(), buf);
    }

    @Mutated public Double2x4 loadCMAbsolute(int index, DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf);
    }

    @Mutated public Double2x4 loadCMRelative(DoubleBuffer buf) {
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
        if (buf.remaining() < 64) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMAbsolute(this, pos, buf);
        buf.position(pos + 64);
        return buf;
    }

    @Mutated public Double2x4 loadCM(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, buf.position(), buf);
    }

    @Mutated public Double2x4 loadCMAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf);
    }

    @Mutated public Double2x4 loadCMRelative(ByteBuffer buf) {
        if (buf.remaining() < 64) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMAbsolute(this, pos, buf);
        buf.position(pos + 64);
        return this;
    }

    public Double2x4 storeCMUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeCMUnsafe(this, address);
    }

    @Mutated public Double2x4 loadCMUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadCMUnsafe(this, address);
    }

    public MemorySegment storeCM(@Mutated MemorySegment dest) { return StoreLoad.SEG_OPS.storeCM(this, 0L, dest); }

    public MemorySegment storeCM(long offset, @Mutated MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeCM(this, offset, dest);
    }

    @Mutated public Double2x4 loadCM(MemorySegment src) { return StoreLoad.SEG_OPS.loadCM(this, 0L, src); }

    @Mutated public Double2x4 loadCM(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.loadCM(this, offset, src);
    }

    public float[] storeCM(@Mutated float[] dest, int offset) {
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

    @Mutated public Double2x4 loadCM(float[] src, int offset) {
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

    @Mutated public Double2x4 loadCM(FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, buf.position(), buf);
    }

    @Mutated public Double2x4 loadCMAbsolute(int index, FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf);
    }

    @Mutated public Double2x4 loadCMRelative(FloatBuffer buf) {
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

    @Mutated public Double2x4 loadCMFloat(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadCMFloatAbsolute(this, buf.position(), buf);
    }

    @Mutated public Double2x4 loadCMFloatAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadCMFloatAbsolute(this, index, buf);
    }

    @Mutated public Double2x4 loadCMFloatRelative(ByteBuffer buf) {
        if (buf.remaining() < 32) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMFloatAbsolute(this, pos, buf);
        buf.position(pos + 32);
        return this;
    }

    public Double2x4 storeCMFloatUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeCMFloatUnsafe(this, address);
    }

    @Mutated public Double2x4 loadCMFloatUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadCMFloatUnsafe(this, address);
    }

    public MemorySegment storeCMFloat(@Mutated MemorySegment dest) { return StoreLoad.SEG_OPS.storeCMFloat(this, 0L, dest); }

    public MemorySegment storeCMFloat(long offset, @Mutated MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeCMFloat(this, offset, dest);
    }

    @Mutated public Double2x4 loadCMFloat(MemorySegment src) { return StoreLoad.SEG_OPS.loadCMFloat(this, 0L, src); }

    @Mutated public Double2x4 loadCMFloat(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.loadCMFloat(this, offset, src);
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

    @Mutated public Double2x4 loadRM(double[] src, int offset) {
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

    @Mutated public Double2x4 loadRM(DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, buf.position(), buf);
    }

    @Mutated public Double2x4 loadRMAbsolute(int index, DoubleBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, index, buf);
    }

    @Mutated public Double2x4 loadRMRelative(DoubleBuffer buf) {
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

    @Mutated public Double2x4 loadRM(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, buf.position(), buf);
    }

    @Mutated public Double2x4 loadRMAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, index, buf);
    }

    @Mutated public Double2x4 loadRMRelative(ByteBuffer buf) {
        if (buf.remaining() < 64) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMAbsolute(this, pos, buf);
        buf.position(pos + 64);
        return this;
    }

    public Double2x4 storeRMUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeRMUnsafe(this, address);
    }

    @Mutated public Double2x4 loadRMUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadRMUnsafe(this, address);
    }

    public MemorySegment storeRM(@Mutated MemorySegment dest) { return StoreLoad.SEG_OPS.storeRM(this, 0L, dest); }

    public MemorySegment storeRM(long offset, @Mutated MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeRM(this, offset, dest);
    }

    @Mutated public Double2x4 loadRM(MemorySegment src) { return StoreLoad.SEG_OPS.loadRM(this, 0L, src); }

    @Mutated public Double2x4 loadRM(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.loadRM(this, offset, src);
    }

    public float[] storeRM(@Mutated float[] dest, int offset) {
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

    @Mutated public Double2x4 loadRM(float[] src, int offset) {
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

    @Mutated public Double2x4 loadRM(FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, buf.position(), buf);
    }

    @Mutated public Double2x4 loadRMAbsolute(int index, FloatBuffer buf) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, index, buf);
    }

    @Mutated public Double2x4 loadRMRelative(FloatBuffer buf) {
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

    @Mutated public Double2x4 loadRMFloat(ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadRMFloatAbsolute(this, buf.position(), buf);
    }

    @Mutated public Double2x4 loadRMFloatAbsolute(int index, ByteBuffer buf) {
        return StoreLoad.BB_OPS.loadRMFloatAbsolute(this, index, buf);
    }

    @Mutated public Double2x4 loadRMFloatRelative(ByteBuffer buf) {
        if (buf.remaining() < 32) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMFloatAbsolute(this, pos, buf);
        buf.position(pos + 32);
        return this;
    }

    public Double2x4 storeRMFloatUnsafe(long address) {
        return StoreLoad.RAW_OPS.storeRMFloatUnsafe(this, address);
    }

    @Mutated public Double2x4 loadRMFloatUnsafe(long address) {
        return StoreLoad.RAW_OPS.loadRMFloatUnsafe(this, address);
    }

    public MemorySegment storeRMFloat(@Mutated MemorySegment dest) { return StoreLoad.SEG_OPS.storeRMFloat(this, 0L, dest); }

    public MemorySegment storeRMFloat(long offset, @Mutated MemorySegment dest) {
        return StoreLoad.SEG_OPS.storeRMFloat(this, offset, dest);
    }

    @Mutated public Double2x4 loadRMFloat(MemorySegment src) { return StoreLoad.SEG_OPS.loadRMFloat(this, 0L, src); }

    @Mutated public Double2x4 loadRMFloat(long offset, MemorySegment src) {
        return StoreLoad.SEG_OPS.loadRMFloat(this, offset, src);
    }

    public double[] storeCM(@Mutated double[] dest, int offset, int stride) {
        if (dest == this.data) return storeCM_aliased(dest, offset, stride);
        return storeCM_distinct(dest, offset, stride);
    }

    private double[] storeCM_distinct(double[] dest, int offset, int stride) {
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

    private double[] storeCM_aliased(double[] dest, int offset, int stride) {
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

    @Mutated public Double2x4 loadCM(double[] src, int offset, int stride) {
        if (src == this.data) return loadCM_aliased(src, offset, stride);
        return loadCM_distinct(src, offset, stride);
    }

    private Double2x4 loadCM_distinct(double[] src, int offset, int stride) {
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

    private Double2x4 loadCM_aliased(double[] src, int offset, int stride) {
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

    @Mutated public Double2x4 loadCM(DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Double2x4 loadCMAbsolute(int index, DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf, stride);
    }

    @Mutated public Double2x4 loadCMRelative(DoubleBuffer buf, int stride) {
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
        if (buf.remaining() < 32L * stride) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMAbsolute(this, pos, buf, stride);
        buf.position(pos + 32 * stride);
        return buf;
    }

    @Mutated public Double2x4 loadCM(ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Double2x4 loadCMAbsolute(int index, ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf, stride);
    }

    @Mutated public Double2x4 loadCMRelative(ByteBuffer buf, int stride) {
        if (buf.remaining() < 32L * stride) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMAbsolute(this, pos, buf, stride);
        buf.position(pos + 32 * stride);
        return this;
    }

    public Double2x4 storeCMUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.storeCMUnsafe(this, address, stride);
    }

    @Mutated public Double2x4 loadCMUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.loadCMUnsafe(this, address, stride);
    }

    public MemorySegment storeCM(@Mutated MemorySegment dest, int stride) { return StoreLoad.SEG_OPS.storeCM(this, 0L, dest, stride); }

    public MemorySegment storeCM(long offset, @Mutated MemorySegment dest, int stride) {
        return StoreLoad.SEG_OPS.storeCM(this, offset, dest, stride);
    }

    @Mutated public Double2x4 loadCM(MemorySegment src, int stride) { return StoreLoad.SEG_OPS.loadCM(this, 0L, src, stride); }

    @Mutated public Double2x4 loadCM(long offset, MemorySegment src, int stride) {
        return StoreLoad.SEG_OPS.loadCM(this, offset, src, stride);
    }

    public float[] storeCM(@Mutated float[] dest, int offset, int stride) {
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

    @Mutated public Double2x4 loadCM(float[] src, int offset, int stride) {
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

    @Mutated public Double2x4 loadCM(FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Double2x4 loadCMAbsolute(int index, FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMAbsolute(this, index, buf, stride);
    }

    @Mutated public Double2x4 loadCMRelative(FloatBuffer buf, int stride) {
        if (buf.remaining() < 4L * stride) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMAbsolute(this, pos, buf, stride);
        buf.position(pos + 4 * stride);
        return this;
    }

    public ByteBuffer storeCMFloat(@Mutated ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeCMFloatAbsolute(this, buf.position(), buf, stride);
    }

    public ByteBuffer storeCMFloatAbsolute(int index, @Mutated ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeCMFloatAbsolute(this, index, buf, stride);
    }

    public ByteBuffer storeCMFloatRelative(@Mutated ByteBuffer buf, int stride) {
        if (buf.remaining() < 16L * stride) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeCMFloatAbsolute(this, pos, buf, stride);
        buf.position(pos + 16 * stride);
        return buf;
    }

    @Mutated public Double2x4 loadCMFloat(ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMFloatAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Double2x4 loadCMFloatAbsolute(int index, ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadCMFloatAbsolute(this, index, buf, stride);
    }

    @Mutated public Double2x4 loadCMFloatRelative(ByteBuffer buf, int stride) {
        if (buf.remaining() < 16L * stride) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadCMFloatAbsolute(this, pos, buf, stride);
        buf.position(pos + 16 * stride);
        return this;
    }

    public Double2x4 storeCMFloatUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.storeCMFloatUnsafe(this, address, stride);
    }

    @Mutated public Double2x4 loadCMFloatUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.loadCMFloatUnsafe(this, address, stride);
    }

    public MemorySegment storeCMFloat(@Mutated MemorySegment dest, int stride) { return StoreLoad.SEG_OPS.storeCMFloat(this, 0L, dest, stride); }

    public MemorySegment storeCMFloat(long offset, @Mutated MemorySegment dest, int stride) {
        return StoreLoad.SEG_OPS.storeCMFloat(this, offset, dest, stride);
    }

    @Mutated public Double2x4 loadCMFloat(MemorySegment src, int stride) { return StoreLoad.SEG_OPS.loadCMFloat(this, 0L, src, stride); }

    @Mutated public Double2x4 loadCMFloat(long offset, MemorySegment src, int stride) {
        return StoreLoad.SEG_OPS.loadCMFloat(this, offset, src, stride);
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

    @Mutated public Double2x4 loadRM(double[] src, int offset, int stride) {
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

    @Mutated public Double2x4 loadRM(DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Double2x4 loadRMAbsolute(int index, DoubleBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, index, buf, stride);
    }

    @Mutated public Double2x4 loadRMRelative(DoubleBuffer buf, int stride) {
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
        if (buf.remaining() < 16L * stride) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRMAbsolute(this, pos, buf, stride);
        buf.position(pos + 16 * stride);
        return buf;
    }

    @Mutated public Double2x4 loadRM(ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Double2x4 loadRMAbsolute(int index, ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, index, buf, stride);
    }

    @Mutated public Double2x4 loadRMRelative(ByteBuffer buf, int stride) {
        if (buf.remaining() < 16L * stride) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMAbsolute(this, pos, buf, stride);
        buf.position(pos + 16 * stride);
        return this;
    }

    public Double2x4 storeRMUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.storeRMUnsafe(this, address, stride);
    }

    @Mutated public Double2x4 loadRMUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.loadRMUnsafe(this, address, stride);
    }

    public MemorySegment storeRM(@Mutated MemorySegment dest, int stride) { return StoreLoad.SEG_OPS.storeRM(this, 0L, dest, stride); }

    public MemorySegment storeRM(long offset, @Mutated MemorySegment dest, int stride) {
        return StoreLoad.SEG_OPS.storeRM(this, offset, dest, stride);
    }

    @Mutated public Double2x4 loadRM(MemorySegment src, int stride) { return StoreLoad.SEG_OPS.loadRM(this, 0L, src, stride); }

    @Mutated public Double2x4 loadRM(long offset, MemorySegment src, int stride) {
        return StoreLoad.SEG_OPS.loadRM(this, offset, src, stride);
    }

    public float[] storeRM(@Mutated float[] dest, int offset, int stride) {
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

    @Mutated public Double2x4 loadRM(float[] src, int offset, int stride) {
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

    @Mutated public Double2x4 loadRM(FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Double2x4 loadRMAbsolute(int index, FloatBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMAbsolute(this, index, buf, stride);
    }

    @Mutated public Double2x4 loadRMRelative(FloatBuffer buf, int stride) {
        if (buf.remaining() < 2L * stride) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMAbsolute(this, pos, buf, stride);
        buf.position(pos + 2 * stride);
        return this;
    }

    public ByteBuffer storeRMFloat(@Mutated ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeRMFloatAbsolute(this, buf.position(), buf, stride);
    }

    public ByteBuffer storeRMFloatAbsolute(int index, @Mutated ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.storeRMFloatAbsolute(this, index, buf, stride);
    }

    public ByteBuffer storeRMFloatRelative(@Mutated ByteBuffer buf, int stride) {
        if (buf.remaining() < 8L * stride) throw new java.nio.BufferOverflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.storeRMFloatAbsolute(this, pos, buf, stride);
        buf.position(pos + 8 * stride);
        return buf;
    }

    @Mutated public Double2x4 loadRMFloat(ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMFloatAbsolute(this, buf.position(), buf, stride);
    }

    @Mutated public Double2x4 loadRMFloatAbsolute(int index, ByteBuffer buf, int stride) {
        return StoreLoad.BB_OPS.loadRMFloatAbsolute(this, index, buf, stride);
    }

    @Mutated public Double2x4 loadRMFloatRelative(ByteBuffer buf, int stride) {
        if (buf.remaining() < 8L * stride) throw new java.nio.BufferUnderflowException();
        int pos = buf.position();
        StoreLoad.BB_OPS.loadRMFloatAbsolute(this, pos, buf, stride);
        buf.position(pos + 8 * stride);
        return this;
    }

    public Double2x4 storeRMFloatUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.storeRMFloatUnsafe(this, address, stride);
    }

    @Mutated public Double2x4 loadRMFloatUnsafe(long address, int stride) {
        return StoreLoad.RAW_OPS.loadRMFloatUnsafe(this, address, stride);
    }

    public MemorySegment storeRMFloat(@Mutated MemorySegment dest, int stride) { return StoreLoad.SEG_OPS.storeRMFloat(this, 0L, dest, stride); }

    public MemorySegment storeRMFloat(long offset, @Mutated MemorySegment dest, int stride) {
        return StoreLoad.SEG_OPS.storeRMFloat(this, offset, dest, stride);
    }

    @Mutated public Double2x4 loadRMFloat(MemorySegment src, int stride) { return StoreLoad.SEG_OPS.loadRMFloat(this, 0L, src, stride); }

    @Mutated public Double2x4 loadRMFloat(long offset, MemorySegment src, int stride) {
        return StoreLoad.SEG_OPS.loadRMFloat(this, offset, src, stride);
    }

    private static final VectorSpecies<Double> COL_SPECIES = DoubleVector.SPECIES_256;
    private static final double[] DATA_0 = new double[] {1.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0, 0.0};

    /** The column species is wider than this machine's vector unit, or {@code joml.strictMath} is on (the same result on every machine, whatever its vector unit holds): take the scalar twins. */
    private static final boolean COL_NARROW = org.joml2.Math.strictMath() || COL_SPECIES.length() > DoubleVector.SPECIES_PREFERRED.length();

    private Double2x4 add_narrow(Double2x4R other, @Mutated Double2x4 dest) {
        double[] sd = this.data;
        double[] otherData = ((Double2x4Impl) other).data;
        double[] dd = ((Double2x4Impl) dest).data;
        dd[0] = otherData[0] + sd[0];
        dd[1] = otherData[1] + sd[1];
        dd[2] = otherData[2] + sd[2];
        dd[3] = otherData[3] + sd[3];
        dd[4] = otherData[4] + sd[4];
        dd[5] = otherData[5] + sd[5];
        dd[6] = otherData[6] + sd[6];
        dd[7] = otherData[7] + sd[7];
        ((Double2x4Impl) dest).properties = 0;
        return dest;
    }

    private Double2x4 add_narrow(double m00, double m01, double m02, double m03, double m10, double m11, double m12, double m13, @Mutated Double2x4 dest) {
        double[] sd = this.data;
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

    private Double2x4 negate_narrow(@Mutated Double2x4 dest) {
        double[] sd = this.data;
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

    private Double2x4 sub_narrow(Double2x4R other, @Mutated Double2x4 dest) {
        double[] sd = this.data;
        double[] otherData = ((Double2x4Impl) other).data;
        double[] dd = ((Double2x4Impl) dest).data;
        dd[0] = sd[0] - otherData[0];
        dd[1] = sd[1] - otherData[1];
        dd[2] = sd[2] - otherData[2];
        dd[3] = sd[3] - otherData[3];
        dd[4] = sd[4] - otherData[4];
        dd[5] = sd[5] - otherData[5];
        dd[6] = sd[6] - otherData[6];
        dd[7] = sd[7] - otherData[7];
        ((Double2x4Impl) dest).properties = 0;
        return dest;
    }

    private Double2x4 sub_narrow(double m00, double m01, double m02, double m03, double m10, double m11, double m12, double m13, @Mutated Double2x4 dest) {
        double[] sd = this.data;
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

    private Double2x4 set_narrow(Double2x4R v) {
        double[] dd = this.data;
        double[] vData = ((Double2x4Impl) v).data;
        dd[0] = vData[0];
        dd[1] = vData[1];
        dd[2] = vData[2];
        dd[3] = vData[3];
        dd[4] = vData[4];
        dd[5] = vData[5];
        dd[6] = vData[6];
        dd[7] = vData[7];
        this.properties = ((Double2x4Impl) v).properties;
        return this;
    }

    private Double2x4 makeIdentity_narrow() {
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

    private Double4x2 transpose_narrow(@Mutated Double4x2 dest) {
        if (this.properties >= Joml.BIT_IDENTITY) return transpose_identity_narrow(dest);
        return transpose_general_narrow(dest);
    }

    private Double2x4 mul_narrow(double scalar, @Mutated Double2x4 dest) {
        if (this.properties >= Joml.BIT_IDENTITY) return mul_identity_narrow(scalar, dest);
        return org.joml2.internal.FmaSwitch.ON ? mul_general_fma_narrow(scalar, dest) : mul_general_mulAdd_narrow(scalar, dest);
    }

    private Double2x4 mul_narrow(double scalar) {
        if (org.joml2.internal.FmaSwitch.ON) {
            if (Joml.RETURN_NEW) return mul(scalar, Joml.double2x4());
            if (this.properties >= Joml.BIT_IDENTITY) {
                double[] dd = this.data;
                dd[0] = scalar;
                dd[5] = scalar;
                this.properties = 0;
                return this;
            }
            return mul_general_fma_narrow(scalar, this);
        } else {
            if (Joml.RETURN_NEW) return mul(scalar, Joml.double2x4());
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

    private Double2x4 lerp_narrow(Double2x4R other, double t, @Mutated Double2x4 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return lerp_mulAdd_narrow(other, t, dest);
        double[] sd = this.data;
        double[] otherData = ((Double2x4Impl) other).data;
        double[] dd = ((Double2x4Impl) dest).data;
        dd[0] = java.lang.Math.fma(t, otherData[0] - sd[0], sd[0]);
        dd[1] = java.lang.Math.fma(t, otherData[1] - sd[1], sd[1]);
        dd[2] = java.lang.Math.fma(t, otherData[2] - sd[2], sd[2]);
        dd[3] = java.lang.Math.fma(t, otherData[3] - sd[3], sd[3]);
        dd[4] = java.lang.Math.fma(t, otherData[4] - sd[4], sd[4]);
        dd[5] = java.lang.Math.fma(t, otherData[5] - sd[5], sd[5]);
        dd[6] = java.lang.Math.fma(t, otherData[6] - sd[6], sd[6]);
        dd[7] = java.lang.Math.fma(t, otherData[7] - sd[7], sd[7]);
        ((Double2x4Impl) dest).properties = this.properties & ((Double2x4Impl) other).properties;
        return dest;
    }

    private Double2x4 lerp_narrow(double m00, double m01, double m02, double m03, double m10, double m11, double m12, double m13, double t, @Mutated Double2x4 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return lerp_mulAdd_narrow(m00, m01, m02, m03, m10, m11, m12, m13, t, dest);
        double[] sd = this.data;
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

    private Double2x4 mul_narrow(Double2x4R right, @Mutated Double2x4 dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            if (this.properties >= Joml.BIT_IDENTITY) return dest.set(right);
            int q = ((Double2x4Impl) right).properties;
            if (q >= Joml.BIT_IDENTITY) return dest.set(this);
            return mul_general_fma_narrow(right, dest);
        } else {
            if (this.properties >= Joml.BIT_IDENTITY) return dest.set(right);
            int q = ((Double2x4Impl) right).properties;
            if (q >= Joml.BIT_IDENTITY) return dest.set(this);
            return mul_general_mulAdd_narrow(right, dest);
        }
    }

    private Double2x4 mul_narrow(Double2x4R right) {
        if (org.joml2.internal.FmaSwitch.ON) {
            if (Joml.RETURN_NEW) return mul(right, Joml.double2x4());
            if (this.properties >= Joml.BIT_IDENTITY) return this.set(right);
            int q = ((Double2x4Impl) right).properties;
            if (q >= Joml.BIT_IDENTITY) return this;
            return mul_general_fma_narrow(right, this);
        } else {
            if (Joml.RETURN_NEW) return mul(right, Joml.double2x4());
            if (this.properties >= Joml.BIT_IDENTITY) return this.set(right);
            int q = ((Double2x4Impl) right).properties;
            if (q >= Joml.BIT_IDENTITY) return this;
            return mul_general_mulAdd_narrow(right, this);
        }
    }

    private Double2x4 addScaled_narrow(Double2x4R other, double weight, @Mutated Double2x4 dest) {
        if (!org.joml2.internal.FmaSwitch.ON) return addScaled_mulAdd_narrow(other, weight, dest);
        double[] sd = this.data;
        double[] otherData = ((Double2x4Impl) other).data;
        double[] dd = ((Double2x4Impl) dest).data;
        dd[0] = java.lang.Math.fma(weight, otherData[0], sd[0]);
        dd[1] = java.lang.Math.fma(weight, otherData[1], sd[1]);
        dd[2] = java.lang.Math.fma(weight, otherData[2], sd[2]);
        dd[3] = java.lang.Math.fma(weight, otherData[3], sd[3]);
        dd[4] = java.lang.Math.fma(weight, otherData[4], sd[4]);
        dd[5] = java.lang.Math.fma(weight, otherData[5], sd[5]);
        dd[6] = java.lang.Math.fma(weight, otherData[6], sd[6]);
        dd[7] = java.lang.Math.fma(weight, otherData[7], sd[7]);
        ((Double2x4Impl) dest).properties = 0;
        return dest;
    }

    private Double2x4 addScaled_narrow(double m00, double m01, double m02, double m03, double m10, double m11, double m12, double m13, double weight, @Mutated Double2x4 dest) {
        if (org.joml2.internal.FmaSwitch.ON) {
            double[] sd = this.data;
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
        } else {
            double[] sd = this.data;
            double[] dd = ((Double2x4Impl) dest).data;
            dd[0] = weight * m00 + sd[0];
            dd[1] = weight * m01 + sd[1];
            dd[2] = weight * m02 + sd[2];
            dd[3] = weight * m03 + sd[3];
            dd[4] = weight * m10 + sd[4];
            dd[5] = weight * m11 + sd[5];
            dd[6] = weight * m12 + sd[6];
            dd[7] = weight * m13 + sd[7];
            ((Double2x4Impl) dest).properties = 0;
            return dest;
        }
    }

    private Double2 mul_narrow(Double4R v, @Mutated Double2 dest) {
        double[] vData = ((Double4Impl) v).data;
        double vX = vData[0];
        double vY = vData[1];
        double vZ = vData[2];
        double vW = vData[3];
        if (this.properties >= Joml.BIT_IDENTITY) {
            double[] dd = ((Double2Impl) dest).data;
            dd[0] = vX;
            dd[1] = vY;
            return dest;
        }
        return org.joml2.internal.FmaSwitch.ON ? mul_general_fma_narrow(vX, vY, vZ, vW, dest) : mul_general_mulAdd_narrow(vX, vY, vZ, vW, dest);
    }

    private Double2 mul_narrow(double vX, double vY, double vZ, double vW, @Mutated Double2 dest) {
        if (this.properties >= Joml.BIT_IDENTITY) {
            double[] dd = ((Double2Impl) dest).data;
            dd[0] = vX;
            dd[1] = vY;
            return dest;
        }
        return org.joml2.internal.FmaSwitch.ON ? mul_general_fma_narrow(vX, vY, vZ, vW, dest) : mul_general_mulAdd_narrow(vX, vY, vZ, vW, dest);
    }

    private Double4x2 transpose_identity_narrow(@Mutated Double4x2 dest) {
        double[] dd = ((Double4x2Impl) dest).data;
        dd[0] = 1.0;
        dd[1] = 0.0;
        dd[2] = 0.0;
        dd[3] = 0.0;
        dd[4] = 0.0;
        dd[5] = 1.0;
        dd[6] = 0.0;
        dd[7] = 0.0;
        ((Double4x2Impl) dest).properties = Joml.BIT_IDENTITY;
        return dest;
    }

    private Double4x2 transpose_general_narrow(@Mutated Double4x2 dest) {
        double[] sd = this.data;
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

    private Double2x4 mul_identity_narrow(double scalar, @Mutated Double2x4 dest) {
        double[] dd = ((Double2x4Impl) dest).data;
        dd[0] = scalar;
        dd[1] = 0.0;
        dd[2] = 0.0;
        dd[3] = 0.0;
        dd[4] = 0.0;
        dd[5] = scalar;
        dd[6] = 0.0;
        dd[7] = 0.0;
        ((Double2x4Impl) dest).properties = 0;
        return dest;
    }

    private Double2x4 mul_general_fma_narrow(double scalar, @Mutated Double2x4 dest) {
        double[] sd = this.data;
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

    private Double2x4 mul_general_fma_narrow(Double2x4R right, @Mutated Double2x4 dest) {
        double[] sd = this.data;
        double[] rightData = ((Double2x4Impl) right).data;
        double[] dd = ((Double2x4Impl) dest).data;
        double _rd0 = rightData[0];
        double _rd1 = rightData[1];
        double _rd2 = rightData[2];
        double _rd3 = rightData[3];
        double _rd4 = rightData[4];
        double _rd5 = rightData[5];
        double _rd6 = rightData[6];
        double _rd7 = rightData[7];
        double _rd8 = sd[0];
        double _rd9 = sd[1];
        double _rd10 = sd[4];
        double _rd11 = sd[5];
        dd[0] = java.lang.Math.fma(_rd0, _rd8, _rd4 * _rd9);
        dd[1] = java.lang.Math.fma(_rd1, _rd8, _rd5 * _rd9);
        dd[2] = java.lang.Math.fma(_rd2, _rd8, java.lang.Math.fma(_rd6, _rd9, sd[2]));
        dd[3] = java.lang.Math.fma(_rd3, _rd8, java.lang.Math.fma(_rd7, _rd9, sd[3]));
        dd[4] = java.lang.Math.fma(_rd0, _rd10, _rd4 * _rd11);
        dd[5] = java.lang.Math.fma(_rd1, _rd10, _rd5 * _rd11);
        dd[6] = java.lang.Math.fma(_rd2, _rd10, java.lang.Math.fma(_rd6, _rd11, sd[6]));
        dd[7] = java.lang.Math.fma(_rd3, _rd10, java.lang.Math.fma(_rd7, _rd11, sd[7]));
        ((Double2x4Impl) dest).properties = 0;
        return dest;
    }

    private Double2 mul_general_fma_narrow(double vX, double vY, double vZ, double vW, @Mutated Double2 dest) {
        double[] sd = this.data;
        double[] dd = ((Double2Impl) dest).data;
        dd[0] = java.lang.Math.fma(sd[3], vW, java.lang.Math.fma(sd[2], vZ, java.lang.Math.fma(sd[0], vX, sd[1] * vY)));
        dd[1] = java.lang.Math.fma(sd[7], vW, java.lang.Math.fma(sd[6], vZ, java.lang.Math.fma(sd[4], vX, sd[5] * vY)));
        return dest;
    }

    private Double2x4 mul_general_mulAdd_narrow(double scalar, @Mutated Double2x4 dest) {
        double[] sd = this.data;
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

    private Double2x4 mul_general_mulAdd_narrow(Double2x4R right, @Mutated Double2x4 dest) {
        double[] sd = this.data;
        double[] rightData = ((Double2x4Impl) right).data;
        double[] dd = ((Double2x4Impl) dest).data;
        double _rd0 = rightData[0];
        double _rd1 = rightData[1];
        double _rd2 = rightData[2];
        double _rd3 = rightData[3];
        double _rd4 = rightData[4];
        double _rd5 = rightData[5];
        double _rd6 = rightData[6];
        double _rd7 = rightData[7];
        double _rd8 = sd[0];
        double _rd9 = sd[1];
        double _rd10 = sd[4];
        double _rd11 = sd[5];
        dd[0] = _rd0 * _rd8 + _rd4 * _rd9;
        dd[1] = _rd1 * _rd8 + _rd5 * _rd9;
        dd[2] = _rd2 * _rd8 + (_rd6 * _rd9 + sd[2]);
        dd[3] = _rd3 * _rd8 + (_rd7 * _rd9 + sd[3]);
        dd[4] = _rd0 * _rd10 + _rd4 * _rd11;
        dd[5] = _rd1 * _rd10 + _rd5 * _rd11;
        dd[6] = _rd2 * _rd10 + (_rd6 * _rd11 + sd[6]);
        dd[7] = _rd3 * _rd10 + (_rd7 * _rd11 + sd[7]);
        ((Double2x4Impl) dest).properties = 0;
        return dest;
    }

    private Double2 mul_general_mulAdd_narrow(double vX, double vY, double vZ, double vW, @Mutated Double2 dest) {
        double[] sd = this.data;
        double[] dd = ((Double2Impl) dest).data;
        dd[0] = sd[3] * vW + (sd[2] * vZ + (sd[0] * vX + sd[1] * vY));
        dd[1] = sd[7] * vW + (sd[6] * vZ + (sd[4] * vX + sd[5] * vY));
        return dest;
    }

    private Double2x4 lerp_mulAdd_narrow(Double2x4R other, double t, @Mutated Double2x4 dest) {
        double[] sd = this.data;
        double[] otherData = ((Double2x4Impl) other).data;
        double[] dd = ((Double2x4Impl) dest).data;
        dd[0] = t * (otherData[0] - sd[0]) + sd[0];
        dd[1] = t * (otherData[1] - sd[1]) + sd[1];
        dd[2] = t * (otherData[2] - sd[2]) + sd[2];
        dd[3] = t * (otherData[3] - sd[3]) + sd[3];
        dd[4] = t * (otherData[4] - sd[4]) + sd[4];
        dd[5] = t * (otherData[5] - sd[5]) + sd[5];
        dd[6] = t * (otherData[6] - sd[6]) + sd[6];
        dd[7] = t * (otherData[7] - sd[7]) + sd[7];
        ((Double2x4Impl) dest).properties = this.properties & ((Double2x4Impl) other).properties;
        return dest;
    }

    private Double2x4 lerp_mulAdd_narrow(double m00, double m01, double m02, double m03, double m10, double m11, double m12, double m13, double t, @Mutated Double2x4 dest) {
        double[] sd = this.data;
        double[] dd = ((Double2x4Impl) dest).data;
        dd[0] = t * (m00 - sd[0]) + sd[0];
        dd[1] = t * (m01 - sd[1]) + sd[1];
        dd[2] = t * (m02 - sd[2]) + sd[2];
        dd[3] = t * (m03 - sd[3]) + sd[3];
        dd[4] = t * (m10 - sd[4]) + sd[4];
        dd[5] = t * (m11 - sd[5]) + sd[5];
        dd[6] = t * (m12 - sd[6]) + sd[6];
        dd[7] = t * (m13 - sd[7]) + sd[7];
        ((Double2x4Impl) dest).properties = 0;
        return dest;
    }

    private Double2x4 addScaled_mulAdd_narrow(Double2x4R other, double weight, @Mutated Double2x4 dest) {
        double[] sd = this.data;
        double[] otherData = ((Double2x4Impl) other).data;
        double[] dd = ((Double2x4Impl) dest).data;
        dd[0] = weight * otherData[0] + sd[0];
        dd[1] = weight * otherData[1] + sd[1];
        dd[2] = weight * otherData[2] + sd[2];
        dd[3] = weight * otherData[3] + sd[3];
        dd[4] = weight * otherData[4] + sd[4];
        dd[5] = weight * otherData[5] + sd[5];
        dd[6] = weight * otherData[6] + sd[6];
        dd[7] = weight * otherData[7] + sd[7];
        ((Double2x4Impl) dest).properties = 0;
        return dest;
    }
}
