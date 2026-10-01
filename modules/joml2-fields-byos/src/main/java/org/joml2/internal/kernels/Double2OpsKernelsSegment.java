// Copyright (c) 2015-2026 JOML
// SPDX-License-Identifier: MIT
package org.joml2.internal.kernels;

import org.joml2.*;
import org.joml2.Math;
import org.joml2.ops.*;
import org.joml2.internal.unsafe.*;

/**
 * Scalar/Unsafe kernel leaves of {@link Double2Ops} whose leading storage
 * parameter is a {@link java.lang.foreign.MemorySegment}. Split into a sibling compilation unit purely
 * to keep generated sources IDE-sized; public only because {@code Double2Ops}
 * and its SIMD cell call it from their own packages. Not public API.
 */
public final class Double2OpsKernelsSegment {
    private Double2OpsKernelsSegment() {}

    public static java.lang.foreign.MemorySegment add_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.add_unsafe(_destBase, _srcBase, otherX, otherY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment add_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, otherX + src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, otherY + _selfy);
        return dest;
    }

    public static java.lang.foreign.MemorySegment add_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _otherBase = other.address() + otherOffset;
        Double2OpsKernelsAddress.add_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment add_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _othery = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset) + src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _othery + _selfy);
        return dest;
    }

    public static java.lang.foreign.MemorySegment div_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double scalar) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.div_unsafe(_destBase, _srcBase, scalar);
        return dest;
    }

    public static java.lang.foreign.MemorySegment div_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double scalar) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset) / scalar);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _selfy / scalar);
        return dest;
    }

    public static java.lang.foreign.MemorySegment div_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.div_unsafe(_destBase, _srcBase, otherX, otherY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment div_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset) / otherX);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _selfy / otherY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment div_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _otherBase = other.address() + otherOffset;
        Double2OpsKernelsAddress.div_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment div_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _othery = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) / other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _selfy / _othery);
        return dest;
    }

    public static java.lang.foreign.MemorySegment fma_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double b, double cX, double cY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.fma_unsafe(_destBase, _srcBase, b, cX, cY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment fma_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double b, double cX, double cY) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), b, cX));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_selfy, b, cY));
            return dest;
        } else {
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) * b + cX);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _selfy * b + cY);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment fma_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment c, long cOffset, double b) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _cBase = c.address() + cOffset;
        Double2OpsKernelsAddress.fma_unsafe(_destBase, _srcBase, _cBase, b);
        return dest;
    }

    public static java.lang.foreign.MemorySegment fma_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment c, long cOffset, double b) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _cy = c.get(_JAVA_DOUBLE_UNALIGNED, cOffset + 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), b, c.get(_JAVA_DOUBLE_UNALIGNED, cOffset)));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_selfy, b, _cy));
            return dest;
        } else {
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _cy = c.get(_JAVA_DOUBLE_UNALIGNED, cOffset + 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) * b + c.get(_JAVA_DOUBLE_UNALIGNED, cOffset));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _selfy * b + _cy);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment fma_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double bX, double bY, double cX, double cY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.fma_unsafe(_destBase, _srcBase, bX, bY, cX, cY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment fma_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double bX, double bY, double cX, double cY) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), bX, cX));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_selfy, bY, cY));
            return dest;
        } else {
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) * bX + cX);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _selfy * bY + cY);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment fma_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment b, long bOffset, java.lang.foreign.MemorySegment c, long cOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _bBase = b.address() + bOffset;
        long _cBase = c.address() + cOffset;
        Double2OpsKernelsAddress.fma_unsafe(_destBase, _srcBase, _bBase, _cBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment fma_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment b, long bOffset, java.lang.foreign.MemorySegment c, long cOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _by = b.get(_JAVA_DOUBLE_UNALIGNED, bOffset + 8L);
            double _cy = c.get(_JAVA_DOUBLE_UNALIGNED, cOffset + 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), b.get(_JAVA_DOUBLE_UNALIGNED, bOffset), c.get(_JAVA_DOUBLE_UNALIGNED, cOffset)));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_selfy, _by, _cy));
            return dest;
        } else {
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _by = b.get(_JAVA_DOUBLE_UNALIGNED, bOffset + 8L);
            double _cy = c.get(_JAVA_DOUBLE_UNALIGNED, cOffset + 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) * b.get(_JAVA_DOUBLE_UNALIGNED, bOffset) + c.get(_JAVA_DOUBLE_UNALIGNED, cOffset));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _selfy * _by + _cy);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment mul_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double scalar) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.mul_unsafe(_destBase, _srcBase, scalar);
        return dest;
    }

    public static java.lang.foreign.MemorySegment mul_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double scalar) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, scalar * src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, scalar * _selfy);
        return dest;
    }

    public static java.lang.foreign.MemorySegment mul_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.mul_unsafe(_destBase, _srcBase, otherX, otherY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment mul_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, otherX * src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, otherY * _selfy);
        return dest;
    }

    public static java.lang.foreign.MemorySegment mul_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _otherBase = other.address() + otherOffset;
        Double2OpsKernelsAddress.mul_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment mul_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _othery = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset) * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _othery * _selfy);
        return dest;
    }

    public static java.lang.foreign.MemorySegment negate_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.negate_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment negate_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, -src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, -_selfy);
        return dest;
    }

    public static java.lang.foreign.MemorySegment sub_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.sub_unsafe(_destBase, _srcBase, otherX, otherY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment sub_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset) - otherX);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _selfy - otherY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment sub_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _otherBase = other.address() + otherOffset;
        Double2OpsKernelsAddress.sub_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment sub_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _othery = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) - other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _selfy - _othery);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeUniformDirection_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, double u) {
        long _destBase = dest.address() + destOffset;
        Double2OpsKernelsAddress.makeUniformDirection_unsafe(_destBase, u);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeUniformDirection_api(java.lang.foreign.MemorySegment dest, long destOffset, double u) {
        double _t0 = u * 6.283185307179586;
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.cosWithSin(_t0));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.sinWithCos(_t0));
        return dest;
    }

    public static java.lang.foreign.MemorySegment set_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, double vX, double vY) {
        long _destBase = dest.address() + destOffset;
        Double2OpsKernelsAddress.set_unsafe(_destBase, vX, vY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment set_api(java.lang.foreign.MemorySegment dest, long destOffset, double vX, double vY) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, vX);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, vY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment set_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment v, long vOffset) {
        long _destBase = dest.address() + destOffset;
        long _vBase = v.address() + vOffset;
        Double2OpsKernelsAddress.set_unsafe(_destBase, _vBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment set_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment v, long vOffset) {
        double _vy = v.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, vOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, v.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, vOffset));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _vy);
        return dest;
    }

    public static java.lang.foreign.MemorySegment set_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, double s) {
        long _destBase = dest.address() + destOffset;
        Double2OpsKernelsAddress.set_unsafe(_destBase, s);
        return dest;
    }

    public static java.lang.foreign.MemorySegment set_api(java.lang.foreign.MemorySegment dest, long destOffset, double s) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, s);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, s);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeZero_unsafe(java.lang.foreign.MemorySegment dest, long destOffset) {
        long _destBase = dest.address() + destOffset;
        Double2OpsKernelsAddress.makeZero_unsafe(_destBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment makeZero_api(java.lang.foreign.MemorySegment dest, long destOffset) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, 0.0);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
        return dest;
    }

    public static java.lang.foreign.MemorySegment bezier_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double p1X, double p1Y, double p2X, double p2Y, double p3X, double p3Y, double t) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.bezier_unsafe(_destBase, _srcBase, p1X, p1Y, p2X, p2Y, p3X, p3Y, t);
        return dest;
    }

    public static java.lang.foreign.MemorySegment bezier_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double p1X, double p1Y, double p2X, double p2Y, double p3X, double p3Y, double t) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t0 = 1.0 - t;
            double _t3 = t * t * t;
            double _t4 = _t0 * 3.0 * t;
            double _t6 = _t0 * _t0 * _t0;
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(java.lang.Math.fma(t, p2X, p1X * _t0), _t4, java.lang.Math.fma(p3X, _t3, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) * _t6)));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(java.lang.Math.fma(t, p2Y, p1Y * _t0), _t4, java.lang.Math.fma(p3Y, _t3, _selfy * _t6)));
            return dest;
        } else {
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t0 = 1.0 - t;
            double _t3 = t * t * t;
            double _t4 = _t0 * 3.0 * t;
            double _t6 = _t0 * _t0 * _t0;
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, (t * p2X + p1X * _t0) * _t4 + (p3X * _t3 + src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) * _t6));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (t * p2Y + p1Y * _t0) * _t4 + (p3Y * _t3 + _selfy * _t6));
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment bezier_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, java.lang.foreign.MemorySegment p3, long p3Offset, double t) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _p1Base = p1.address() + p1Offset;
        long _p2Base = p2.address() + p2Offset;
        long _p3Base = p3.address() + p3Offset;
        Double2OpsKernelsAddress.bezier_unsafe(_destBase, _srcBase, _p1Base, _p2Base, _p3Base, t);
        return dest;
    }

    public static java.lang.foreign.MemorySegment bezier_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, java.lang.foreign.MemorySegment p3, long p3Offset, double t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return bezier_api_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _p1y = p1.get(_JAVA_DOUBLE_UNALIGNED, p1Offset + 8L);
        double _p2y = p2.get(_JAVA_DOUBLE_UNALIGNED, p2Offset + 8L);
        double _p3y = p3.get(_JAVA_DOUBLE_UNALIGNED, p3Offset + 8L);
        double _t0 = 1.0 - t;
        double _t3 = t * t * t;
        double _t4 = _t0 * 3.0 * t;
        double _t6 = _t0 * _t0 * _t0;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(java.lang.Math.fma(t, p2.get(_JAVA_DOUBLE_UNALIGNED, p2Offset), p1.get(_JAVA_DOUBLE_UNALIGNED, p1Offset) * _t0), _t4, java.lang.Math.fma(p3.get(_JAVA_DOUBLE_UNALIGNED, p3Offset), _t3, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) * _t6)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(java.lang.Math.fma(t, _p2y, _p1y * _t0), _t4, java.lang.Math.fma(_p3y, _t3, _selfy * _t6)));
        return dest;
    }

    /** {@code bezier_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment bezier_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, java.lang.foreign.MemorySegment p3, long p3Offset, double t) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _p1y = p1.get(_JAVA_DOUBLE_UNALIGNED, p1Offset + 8L);
        double _p2y = p2.get(_JAVA_DOUBLE_UNALIGNED, p2Offset + 8L);
        double _p3y = p3.get(_JAVA_DOUBLE_UNALIGNED, p3Offset + 8L);
        double _t0 = 1.0 - t;
        double _t3 = t * t * t;
        double _t4 = _t0 * 3.0 * t;
        double _t6 = _t0 * _t0 * _t0;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, (t * p2.get(_JAVA_DOUBLE_UNALIGNED, p2Offset) + p1.get(_JAVA_DOUBLE_UNALIGNED, p1Offset) * _t0) * _t4 + (p3.get(_JAVA_DOUBLE_UNALIGNED, p3Offset) * _t3 + src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) * _t6));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (t * _p2y + _p1y * _t0) * _t4 + (_p3y * _t3 + _selfy * _t6));
        return dest;
    }

    public static java.lang.foreign.MemorySegment bezier2_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double p1X, double p1Y, double p2X, double p2Y, double t) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.bezier2_unsafe(_destBase, _srcBase, p1X, p1Y, p2X, p2Y, t);
        return dest;
    }

    public static java.lang.foreign.MemorySegment bezier2_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double p1X, double p1Y, double p2X, double p2Y, double t) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t0 = t * t;
            double _t1 = 1.0 - t;
            double _t3 = (t + t) * _t1;
            double _t4 = _t1 * _t1;
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(p2X, _t0, java.lang.Math.fma(p1X, _t3, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) * _t4)));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(p2Y, _t0, java.lang.Math.fma(p1Y, _t3, _selfy * _t4)));
            return dest;
        } else {
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t0 = t * t;
            double _t1 = 1.0 - t;
            double _t3 = (t + t) * _t1;
            double _t4 = _t1 * _t1;
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, p2X * _t0 + (p1X * _t3 + src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) * _t4));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, p2Y * _t0 + (p1Y * _t3 + _selfy * _t4));
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment bezier2_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, double t) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _p1Base = p1.address() + p1Offset;
        long _p2Base = p2.address() + p2Offset;
        Double2OpsKernelsAddress.bezier2_unsafe(_destBase, _srcBase, _p1Base, _p2Base, t);
        return dest;
    }

    public static java.lang.foreign.MemorySegment bezier2_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, double t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return bezier2_api_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, t);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _p1y = p1.get(_JAVA_DOUBLE_UNALIGNED, p1Offset + 8L);
        double _p2y = p2.get(_JAVA_DOUBLE_UNALIGNED, p2Offset + 8L);
        double _t0 = t * t;
        double _t1 = 1.0 - t;
        double _t3 = (t + t) * _t1;
        double _t4 = _t1 * _t1;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(p2.get(_JAVA_DOUBLE_UNALIGNED, p2Offset), _t0, java.lang.Math.fma(p1.get(_JAVA_DOUBLE_UNALIGNED, p1Offset), _t3, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) * _t4)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_p2y, _t0, java.lang.Math.fma(_p1y, _t3, _selfy * _t4)));
        return dest;
    }

    /** {@code bezier2_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment bezier2_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, double t) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _p1y = p1.get(_JAVA_DOUBLE_UNALIGNED, p1Offset + 8L);
        double _p2y = p2.get(_JAVA_DOUBLE_UNALIGNED, p2Offset + 8L);
        double _t0 = t * t;
        double _t1 = 1.0 - t;
        double _t3 = (t + t) * _t1;
        double _t4 = _t1 * _t1;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, p2.get(_JAVA_DOUBLE_UNALIGNED, p2Offset) * _t0 + (p1.get(_JAVA_DOUBLE_UNALIGNED, p1Offset) * _t3 + src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) * _t4));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _p2y * _t0 + (_p1y * _t3 + _selfy * _t4));
        return dest;
    }

    public static java.lang.foreign.MemorySegment bezier2Tangent_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double p1X, double p1Y, double p2X, double p2Y, double t) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.bezier2Tangent_unsafe(_destBase, _srcBase, p1X, p1Y, p2X, p2Y, t);
        return dest;
    }

    public static java.lang.foreign.MemorySegment bezier2Tangent_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double p1X, double p1Y, double p2X, double p2Y, double t) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t0 = t + t;
            double _t1 = java.lang.Math.fma(-2.0, t, 2.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_t1, p1X - src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), (p2X - p1X) * _t0));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t1, p1Y - _selfy, (p2Y - p1Y) * _t0));
            return dest;
        } else {
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t0 = t + t;
            double _t1 = 2.0 * (1 - t);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t1 * (p1X - src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset)) + (p2X - p1X) * _t0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t1 * (p1Y - _selfy) + (p2Y - p1Y) * _t0);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment bezier2Tangent_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, double t) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _p1Base = p1.address() + p1Offset;
        long _p2Base = p2.address() + p2Offset;
        Double2OpsKernelsAddress.bezier2Tangent_unsafe(_destBase, _srcBase, _p1Base, _p2Base, t);
        return dest;
    }

    public static java.lang.foreign.MemorySegment bezier2Tangent_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, double t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return bezier2Tangent_api_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, t);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _p1x = p1.get(_JAVA_DOUBLE_UNALIGNED, p1Offset);
        double _p1y = p1.get(_JAVA_DOUBLE_UNALIGNED, p1Offset + 8L);
        double _p2y = p2.get(_JAVA_DOUBLE_UNALIGNED, p2Offset + 8L);
        double _t0 = t + t;
        double _t1 = java.lang.Math.fma(-2.0, t, 2.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_t1, _p1x - src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), (p2.get(_JAVA_DOUBLE_UNALIGNED, p2Offset) - _p1x) * _t0));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t1, _p1y - _selfy, (_p2y - _p1y) * _t0));
        return dest;
    }

    /** {@code bezier2Tangent_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment bezier2Tangent_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, double t) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _p1x = p1.get(_JAVA_DOUBLE_UNALIGNED, p1Offset);
        double _p1y = p1.get(_JAVA_DOUBLE_UNALIGNED, p1Offset + 8L);
        double _p2y = p2.get(_JAVA_DOUBLE_UNALIGNED, p2Offset + 8L);
        double _t0 = t + t;
        double _t1 = 2.0 * (1 - t);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t1 * (_p1x - src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset)) + (p2.get(_JAVA_DOUBLE_UNALIGNED, p2Offset) - _p1x) * _t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t1 * (_p1y - _selfy) + (_p2y - _p1y) * _t0);
        return dest;
    }

    public static java.lang.foreign.MemorySegment bezierTangent_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double p1X, double p1Y, double p2X, double p2Y, double p3X, double p3Y, double t) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.bezierTangent_unsafe(_destBase, _srcBase, p1X, p1Y, p2X, p2Y, p3X, p3Y, t);
        return dest;
    }

    public static java.lang.foreign.MemorySegment bezierTangent_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double p1X, double p1Y, double p2X, double p2Y, double p3X, double p3Y, double t) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t1 = 1.0 - t;
            double _t2 = 3.0 * t * t;
            double _t5 = 6.0 * t * _t1;
            double _t6 = 3.0 * _t1 * _t1;
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(p3X - p2X, _t2, java.lang.Math.fma(p1X - src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), _t6, (p2X - p1X) * _t5)));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(p3Y - p2Y, _t2, java.lang.Math.fma(p1Y - _selfy, _t6, (p2Y - p1Y) * _t5)));
            return dest;
        } else {
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t1 = 1.0 - t;
            double _t2 = 3.0 * t * t;
            double _t5 = 6.0 * t * _t1;
            double _t6 = 3.0 * _t1 * _t1;
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, (p3X - p2X) * _t2 + ((p1X - src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset)) * _t6 + (p2X - p1X) * _t5));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (p3Y - p2Y) * _t2 + ((p1Y - _selfy) * _t6 + (p2Y - p1Y) * _t5));
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment bezierTangent_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, java.lang.foreign.MemorySegment p3, long p3Offset, double t) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _p1Base = p1.address() + p1Offset;
        long _p2Base = p2.address() + p2Offset;
        long _p3Base = p3.address() + p3Offset;
        Double2OpsKernelsAddress.bezierTangent_unsafe(_destBase, _srcBase, _p1Base, _p2Base, _p3Base, t);
        return dest;
    }

    public static java.lang.foreign.MemorySegment bezierTangent_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, java.lang.foreign.MemorySegment p3, long p3Offset, double t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return bezierTangent_api_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _p1x = p1.get(_JAVA_DOUBLE_UNALIGNED, p1Offset);
        double _p1y = p1.get(_JAVA_DOUBLE_UNALIGNED, p1Offset + 8L);
        double _p2x = p2.get(_JAVA_DOUBLE_UNALIGNED, p2Offset);
        double _p2y = p2.get(_JAVA_DOUBLE_UNALIGNED, p2Offset + 8L);
        double _p3y = p3.get(_JAVA_DOUBLE_UNALIGNED, p3Offset + 8L);
        double _t1 = 1.0 - t;
        double _t2 = 3.0 * t * t;
        double _t5 = 6.0 * t * _t1;
        double _t6 = 3.0 * _t1 * _t1;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(p3.get(_JAVA_DOUBLE_UNALIGNED, p3Offset) - _p2x, _t2, java.lang.Math.fma(_p1x - src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), _t6, (_p2x - _p1x) * _t5)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_p3y - _p2y, _t2, java.lang.Math.fma(_p1y - _selfy, _t6, (_p2y - _p1y) * _t5)));
        return dest;
    }

    /** {@code bezierTangent_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment bezierTangent_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, java.lang.foreign.MemorySegment p3, long p3Offset, double t) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _p1x = p1.get(_JAVA_DOUBLE_UNALIGNED, p1Offset);
        double _p1y = p1.get(_JAVA_DOUBLE_UNALIGNED, p1Offset + 8L);
        double _p2x = p2.get(_JAVA_DOUBLE_UNALIGNED, p2Offset);
        double _p2y = p2.get(_JAVA_DOUBLE_UNALIGNED, p2Offset + 8L);
        double _p3y = p3.get(_JAVA_DOUBLE_UNALIGNED, p3Offset + 8L);
        double _t1 = 1.0 - t;
        double _t2 = 3.0 * t * t;
        double _t5 = 6.0 * t * _t1;
        double _t6 = 3.0 * _t1 * _t1;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, (p3.get(_JAVA_DOUBLE_UNALIGNED, p3Offset) - _p2x) * _t2 + ((_p1x - src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset)) * _t6 + (_p2x - _p1x) * _t5));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (_p3y - _p2y) * _t2 + ((_p1y - _selfy) * _t6 + (_p2y - _p1y) * _t5));
        return dest;
    }

    public static java.lang.foreign.MemorySegment catmullRom_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double p1X, double p1Y, double p2X, double p2Y, double p3X, double p3Y, double t) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.catmullRom_unsafe(_destBase, _srcBase, p1X, p1Y, p2X, p2Y, p3X, p3Y, t);
        return dest;
    }

    public static java.lang.foreign.MemorySegment catmullRom_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double p1X, double p1Y, double p2X, double p2Y, double p3X, double p3Y, double t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return catmullRom_api_mulAdd(dest, destOffset, src, srcOffset, p1X, p1Y, p2X, p2Y, p3X, p3Y, t);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _t0 = 1.0 - t;
        double _t4 = _t0 * 0.5 * t;
        double _t5 = java.lang.Math.fma(java.lang.Math.fma(3.0, t, -1.0), _t4, t);
        double _t6 = java.lang.Math.fma(java.lang.Math.fma(-3.0, t, 2.0), _t4, _t0);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(java.lang.Math.fma(t, p3X, src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset) * _t0), -_t4, java.lang.Math.fma(p1X, _t6, p2X * _t5)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(java.lang.Math.fma(t, p3Y, _selfy * _t0), -_t4, java.lang.Math.fma(p1Y, _t6, p2Y * _t5)));
        return dest;
    }

    /** {@code catmullRom_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment catmullRom_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double p1X, double p1Y, double p2X, double p2Y, double p3X, double p3Y, double t) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _t0 = 1.0 - t;
        double _t4 = _t0 * 0.5 * t;
        double _t5 = (3.0 * t - 1.0) * _t4 + t;
        double _t6 = (2.0 - 3.0 * t) * _t4 + _t0;
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, p1X * _t6 + p2X * _t5 - (t * p3X + src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset) * _t0) * _t4);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, p1Y * _t6 + p2Y * _t5 - (t * p3Y + _selfy * _t0) * _t4);
        return dest;
    }

    public static java.lang.foreign.MemorySegment catmullRom_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, java.lang.foreign.MemorySegment p3, long p3Offset, double t) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _p1Base = p1.address() + p1Offset;
        long _p2Base = p2.address() + p2Offset;
        long _p3Base = p3.address() + p3Offset;
        Double2OpsKernelsAddress.catmullRom_unsafe(_destBase, _srcBase, _p1Base, _p2Base, _p3Base, t);
        return dest;
    }

    public static java.lang.foreign.MemorySegment catmullRom_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, java.lang.foreign.MemorySegment p3, long p3Offset, double t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return catmullRom_api_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _p1y = p1.get(_JAVA_DOUBLE_UNALIGNED, p1Offset + 8L);
        double _p2y = p2.get(_JAVA_DOUBLE_UNALIGNED, p2Offset + 8L);
        double _p3y = p3.get(_JAVA_DOUBLE_UNALIGNED, p3Offset + 8L);
        double _t0 = 1.0 - t;
        double _t4 = _t0 * 0.5 * t;
        double _t5 = java.lang.Math.fma(java.lang.Math.fma(3.0, t, -1.0), _t4, t);
        double _t6 = java.lang.Math.fma(java.lang.Math.fma(-3.0, t, 2.0), _t4, _t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(java.lang.Math.fma(t, p3.get(_JAVA_DOUBLE_UNALIGNED, p3Offset), src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) * _t0), -_t4, java.lang.Math.fma(p1.get(_JAVA_DOUBLE_UNALIGNED, p1Offset), _t6, p2.get(_JAVA_DOUBLE_UNALIGNED, p2Offset) * _t5)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(java.lang.Math.fma(t, _p3y, _selfy * _t0), -_t4, java.lang.Math.fma(_p1y, _t6, _p2y * _t5)));
        return dest;
    }

    /** {@code catmullRom_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment catmullRom_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, java.lang.foreign.MemorySegment p3, long p3Offset, double t) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _p1y = p1.get(_JAVA_DOUBLE_UNALIGNED, p1Offset + 8L);
        double _p2y = p2.get(_JAVA_DOUBLE_UNALIGNED, p2Offset + 8L);
        double _p3y = p3.get(_JAVA_DOUBLE_UNALIGNED, p3Offset + 8L);
        double _t0 = 1.0 - t;
        double _t4 = _t0 * 0.5 * t;
        double _t5 = (3.0 * t - 1.0) * _t4 + t;
        double _t6 = (2.0 - 3.0 * t) * _t4 + _t0;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, p1.get(_JAVA_DOUBLE_UNALIGNED, p1Offset) * _t6 + p2.get(_JAVA_DOUBLE_UNALIGNED, p2Offset) * _t5 - (t * p3.get(_JAVA_DOUBLE_UNALIGNED, p3Offset) + src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) * _t0) * _t4);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _p1y * _t6 + _p2y * _t5 - (t * _p3y + _selfy * _t0) * _t4);
        return dest;
    }

    public static java.lang.foreign.MemorySegment catmullRomTangent_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double p1X, double p1Y, double p2X, double p2Y, double p3X, double p3Y, double t) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.catmullRomTangent_unsafe(_destBase, _srcBase, p1X, p1Y, p2X, p2Y, p3X, p3Y, t);
        return dest;
    }

    public static java.lang.foreign.MemorySegment catmullRomTangent_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double p1X, double p1Y, double p2X, double p2Y, double p3X, double p3Y, double t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return catmullRomTangent_api_mulAdd(dest, destOffset, src, srcOffset, p1X, p1Y, p2X, p2Y, p3X, p3Y, t);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _t1 = java.lang.Math.fma(-0.5, t, 0.5);
        double _t2 = t * _t1;
        double _t3 = 12.0 * _t2;
        double _t6 = java.lang.Math.fma(0.5, t, -3.0 * _t2);
        double _t7 = java.lang.Math.fma(-3.0, _t2, _t1);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(p2X - p1X, _t3, java.lang.Math.fma(p2X - src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset), _t7, (p3X - p1X) * _t6)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(p2Y - p1Y, _t3, java.lang.Math.fma(p2Y - _selfy, _t7, (p3Y - p1Y) * _t6)));
        return dest;
    }

    /** {@code catmullRomTangent_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment catmullRomTangent_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double p1X, double p1Y, double p2X, double p2Y, double p3X, double p3Y, double t) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _t1 = 0.5 * (1 - t);
        double _t2 = t * _t1;
        double _t3 = 12.0 * _t2;
        double _t6 = 0.5 * t - 3.0 * _t2;
        double _t7 = _t1 - 3.0 * _t2;
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, (p2X - p1X) * _t3 + ((p2X - src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)) * _t7 + (p3X - p1X) * _t6));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (p2Y - p1Y) * _t3 + ((p2Y - _selfy) * _t7 + (p3Y - p1Y) * _t6));
        return dest;
    }

    public static java.lang.foreign.MemorySegment catmullRomTangent_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, java.lang.foreign.MemorySegment p3, long p3Offset, double t) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _p1Base = p1.address() + p1Offset;
        long _p2Base = p2.address() + p2Offset;
        long _p3Base = p3.address() + p3Offset;
        Double2OpsKernelsAddress.catmullRomTangent_unsafe(_destBase, _srcBase, _p1Base, _p2Base, _p3Base, t);
        return dest;
    }

    public static java.lang.foreign.MemorySegment catmullRomTangent_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, java.lang.foreign.MemorySegment p3, long p3Offset, double t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return catmullRomTangent_api_mulAdd(dest, destOffset, src, srcOffset, p1, p1Offset, p2, p2Offset, p3, p3Offset, t);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _p1x = p1.get(_JAVA_DOUBLE_UNALIGNED, p1Offset);
        double _p1y = p1.get(_JAVA_DOUBLE_UNALIGNED, p1Offset + 8L);
        double _p2x = p2.get(_JAVA_DOUBLE_UNALIGNED, p2Offset);
        double _p2y = p2.get(_JAVA_DOUBLE_UNALIGNED, p2Offset + 8L);
        double _p3y = p3.get(_JAVA_DOUBLE_UNALIGNED, p3Offset + 8L);
        double _t1 = java.lang.Math.fma(-0.5, t, 0.5);
        double _t2 = t * _t1;
        double _t3 = 12.0 * _t2;
        double _t6 = java.lang.Math.fma(0.5, t, -3.0 * _t2);
        double _t7 = java.lang.Math.fma(-3.0, _t2, _t1);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_p2x - _p1x, _t3, java.lang.Math.fma(_p2x - src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), _t7, (p3.get(_JAVA_DOUBLE_UNALIGNED, p3Offset) - _p1x) * _t6)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_p2y - _p1y, _t3, java.lang.Math.fma(_p2y - _selfy, _t7, (_p3y - _p1y) * _t6)));
        return dest;
    }

    /** {@code catmullRomTangent_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment catmullRomTangent_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment p1, long p1Offset, java.lang.foreign.MemorySegment p2, long p2Offset, java.lang.foreign.MemorySegment p3, long p3Offset, double t) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _p1x = p1.get(_JAVA_DOUBLE_UNALIGNED, p1Offset);
        double _p1y = p1.get(_JAVA_DOUBLE_UNALIGNED, p1Offset + 8L);
        double _p2x = p2.get(_JAVA_DOUBLE_UNALIGNED, p2Offset);
        double _p2y = p2.get(_JAVA_DOUBLE_UNALIGNED, p2Offset + 8L);
        double _p3y = p3.get(_JAVA_DOUBLE_UNALIGNED, p3Offset + 8L);
        double _t1 = 0.5 * (1 - t);
        double _t2 = t * _t1;
        double _t3 = 12.0 * _t2;
        double _t6 = 0.5 * t - 3.0 * _t2;
        double _t7 = _t1 - 3.0 * _t2;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, (_p2x - _p1x) * _t3 + ((_p2x - src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset)) * _t7 + (p3.get(_JAVA_DOUBLE_UNALIGNED, p3Offset) - _p1x) * _t6));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (_p2y - _p1y) * _t3 + ((_p2y - _selfy) * _t7 + (_p3y - _p1y) * _t6));
        return dest;
    }

    public static java.lang.foreign.MemorySegment hermite_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double t0X, double t0Y, double v1X, double v1Y, double t1X, double t1Y, double t) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.hermite_unsafe(_destBase, _srcBase, t0X, t0Y, v1X, v1Y, t1X, t1Y, t);
        return dest;
    }

    public static java.lang.foreign.MemorySegment hermite_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double t0X, double t0Y, double v1X, double v1Y, double t1X, double t1Y, double t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return hermite_api_mulAdd(dest, destOffset, src, srcOffset, t0X, t0Y, v1X, v1Y, t1X, t1Y, t);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _t0 = 1.0 - t;
        double _t1 = t * _t0;
        double _t4 = t * java.lang.Math.fma(2.0, _t1, t);
        double _t5 = java.lang.Math.fma(2.0, _t1, _t0) * _t0;
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(java.lang.Math.fma(t0X, _t0, -t * t1X), _t1, java.lang.Math.fma(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset), _t5, v1X * _t4)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(java.lang.Math.fma(t0Y, _t0, -t * t1Y), _t1, java.lang.Math.fma(_selfy, _t5, v1Y * _t4)));
        return dest;
    }

    /** {@code hermite_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment hermite_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double t0X, double t0Y, double v1X, double v1Y, double t1X, double t1Y, double t) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _t0 = 1.0 - t;
        double _t1 = t * _t0;
        double _t4 = t * (2.0 * _t1 + t);
        double _t5 = (2.0 * _t1 + _t0) * _t0;
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, (t0X * _t0 - t * t1X) * _t1 + (src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset) * _t5 + v1X * _t4));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (t0Y * _t0 - t * t1Y) * _t1 + (_selfy * _t5 + v1Y * _t4));
        return dest;
    }

    public static java.lang.foreign.MemorySegment hermite_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment t0, long t0Offset, java.lang.foreign.MemorySegment v1, long v1Offset, java.lang.foreign.MemorySegment t1, long t1Offset, double t) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _t0Base = t0.address() + t0Offset;
        long _v1Base = v1.address() + v1Offset;
        long _t1Base = t1.address() + t1Offset;
        Double2OpsKernelsAddress.hermite_unsafe(_destBase, _srcBase, _t0Base, _v1Base, _t1Base, t);
        return dest;
    }

    public static java.lang.foreign.MemorySegment hermite_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment t0, long t0Offset, java.lang.foreign.MemorySegment v1, long v1Offset, java.lang.foreign.MemorySegment t1, long t1Offset, double t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return hermite_api_mulAdd(dest, destOffset, src, srcOffset, t0, t0Offset, v1, v1Offset, t1, t1Offset, t);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _t0y = t0.get(_JAVA_DOUBLE_UNALIGNED, t0Offset + 8L);
        double _v1y = v1.get(_JAVA_DOUBLE_UNALIGNED, v1Offset + 8L);
        double _t1y = t1.get(_JAVA_DOUBLE_UNALIGNED, t1Offset + 8L);
        double _t0 = 1.0 - t;
        double _t1 = t * _t0;
        double _t4 = t * java.lang.Math.fma(2.0, _t1, t);
        double _t5 = java.lang.Math.fma(2.0, _t1, _t0) * _t0;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(java.lang.Math.fma(t0.get(_JAVA_DOUBLE_UNALIGNED, t0Offset), _t0, -t * t1.get(_JAVA_DOUBLE_UNALIGNED, t1Offset)), _t1, java.lang.Math.fma(src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), _t5, v1.get(_JAVA_DOUBLE_UNALIGNED, v1Offset) * _t4)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(java.lang.Math.fma(_t0y, _t0, -t * _t1y), _t1, java.lang.Math.fma(_selfy, _t5, _v1y * _t4)));
        return dest;
    }

    /** {@code hermite_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment hermite_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment t0, long t0Offset, java.lang.foreign.MemorySegment v1, long v1Offset, java.lang.foreign.MemorySegment t1, long t1Offset, double t) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _t0y = t0.get(_JAVA_DOUBLE_UNALIGNED, t0Offset + 8L);
        double _v1y = v1.get(_JAVA_DOUBLE_UNALIGNED, v1Offset + 8L);
        double _t1y = t1.get(_JAVA_DOUBLE_UNALIGNED, t1Offset + 8L);
        double _t0 = 1.0 - t;
        double _t1 = t * _t0;
        double _t4 = t * (2.0 * _t1 + t);
        double _t5 = (2.0 * _t1 + _t0) * _t0;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, (t0.get(_JAVA_DOUBLE_UNALIGNED, t0Offset) * _t0 - t * t1.get(_JAVA_DOUBLE_UNALIGNED, t1Offset)) * _t1 + (src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) * _t5 + v1.get(_JAVA_DOUBLE_UNALIGNED, v1Offset) * _t4));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (_t0y * _t0 - t * _t1y) * _t1 + (_selfy * _t5 + _v1y * _t4));
        return dest;
    }

    public static java.lang.foreign.MemorySegment hermiteTangent_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double t0X, double t0Y, double v1X, double v1Y, double t1X, double t1Y, double t) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.hermiteTangent_unsafe(_destBase, _srcBase, t0X, t0Y, v1X, v1Y, t1X, t1Y, t);
        return dest;
    }

    public static java.lang.foreign.MemorySegment hermiteTangent_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double t0X, double t0Y, double v1X, double v1Y, double t1X, double t1Y, double t) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t0 = 1.0 - t;
            double _t1 = t * _t0;
            double _t2 = 6.0 * _t1;
            double _t3 = java.lang.Math.fma(-3.0, _t1, t);
            double _t4 = java.lang.Math.fma(-3.0, _t1, _t0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(v1X - src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), _t2, java.lang.Math.fma(t0X, _t4, t1X * _t3)));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(v1Y - _selfy, _t2, java.lang.Math.fma(t0Y, _t4, t1Y * _t3)));
            return dest;
        } else {
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t0 = 1.0 - t;
            double _t1 = t * _t0;
            double _t2 = 6.0 * _t1;
            double _t3 = t - 3.0 * _t1;
            double _t4 = _t0 - 3.0 * _t1;
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, (v1X - src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset)) * _t2 + (t0X * _t4 + t1X * _t3));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (v1Y - _selfy) * _t2 + (t0Y * _t4 + t1Y * _t3));
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment hermiteTangent_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment t0, long t0Offset, java.lang.foreign.MemorySegment v1, long v1Offset, java.lang.foreign.MemorySegment t1, long t1Offset, double t) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _t0Base = t0.address() + t0Offset;
        long _v1Base = v1.address() + v1Offset;
        long _t1Base = t1.address() + t1Offset;
        Double2OpsKernelsAddress.hermiteTangent_unsafe(_destBase, _srcBase, _t0Base, _v1Base, _t1Base, t);
        return dest;
    }

    public static java.lang.foreign.MemorySegment hermiteTangent_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment t0, long t0Offset, java.lang.foreign.MemorySegment v1, long v1Offset, java.lang.foreign.MemorySegment t1, long t1Offset, double t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return hermiteTangent_api_mulAdd(dest, destOffset, src, srcOffset, t0, t0Offset, v1, v1Offset, t1, t1Offset, t);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _t0y = t0.get(_JAVA_DOUBLE_UNALIGNED, t0Offset + 8L);
        double _v1y = v1.get(_JAVA_DOUBLE_UNALIGNED, v1Offset + 8L);
        double _t1y = t1.get(_JAVA_DOUBLE_UNALIGNED, t1Offset + 8L);
        double _t0 = 1.0 - t;
        double _t1 = t * _t0;
        double _t2 = 6.0 * _t1;
        double _t3 = java.lang.Math.fma(-3.0, _t1, t);
        double _t4 = java.lang.Math.fma(-3.0, _t1, _t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(v1.get(_JAVA_DOUBLE_UNALIGNED, v1Offset) - src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), _t2, java.lang.Math.fma(t0.get(_JAVA_DOUBLE_UNALIGNED, t0Offset), _t4, t1.get(_JAVA_DOUBLE_UNALIGNED, t1Offset) * _t3)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_v1y - _selfy, _t2, java.lang.Math.fma(_t0y, _t4, _t1y * _t3)));
        return dest;
    }

    /** {@code hermiteTangent_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment hermiteTangent_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment t0, long t0Offset, java.lang.foreign.MemorySegment v1, long v1Offset, java.lang.foreign.MemorySegment t1, long t1Offset, double t) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _t0y = t0.get(_JAVA_DOUBLE_UNALIGNED, t0Offset + 8L);
        double _v1y = v1.get(_JAVA_DOUBLE_UNALIGNED, v1Offset + 8L);
        double _t1y = t1.get(_JAVA_DOUBLE_UNALIGNED, t1Offset + 8L);
        double _t0 = 1.0 - t;
        double _t1 = t * _t0;
        double _t2 = 6.0 * _t1;
        double _t3 = t - 3.0 * _t1;
        double _t4 = _t0 - 3.0 * _t1;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, (v1.get(_JAVA_DOUBLE_UNALIGNED, v1Offset) - src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset)) * _t2 + (t0.get(_JAVA_DOUBLE_UNALIGNED, t0Offset) * _t4 + t1.get(_JAVA_DOUBLE_UNALIGNED, t1Offset) * _t3));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (_v1y - _selfy) * _t2 + (_t0y * _t4 + _t1y * _t3));
        return dest;
    }

    public static java.lang.foreign.MemorySegment lerp_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY, double t) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.lerp_unsafe(_destBase, _srcBase, otherX, otherY, t);
        return dest;
    }

    public static java.lang.foreign.MemorySegment lerp_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY, double t) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(t, otherX - _selfx, _selfx));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(t, otherY - _selfy, _selfy));
            return dest;
        } else {
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, t * (otherX - _selfx) + _selfx);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, t * (otherY - _selfy) + _selfy);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment lerp_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double t) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _otherBase = other.address() + otherOffset;
        Double2OpsKernelsAddress.lerp_unsafe(_destBase, _srcBase, _otherBase, t);
        return dest;
    }

    public static java.lang.foreign.MemorySegment lerp_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double t) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _othery = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(t, other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset) - _selfx, _selfx));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(t, _othery - _selfy, _selfy));
            return dest;
        } else {
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _othery = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, t * (other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset) - _selfx) + _selfx);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, t * (_othery - _selfy) + _selfy);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment lerp_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY, double tX, double tY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.lerp_unsafe(_destBase, _srcBase, otherX, otherY, tX, tY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment lerp_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY, double tX, double tY) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(tX, otherX - _selfx, _selfx));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(tY, otherY - _selfy, _selfy));
            return dest;
        } else {
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, tX * (otherX - _selfx) + _selfx);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, tY * (otherY - _selfy) + _selfy);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment lerp_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, java.lang.foreign.MemorySegment t, long tOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _otherBase = other.address() + otherOffset;
        long _tBase = t.address() + tOffset;
        Double2OpsKernelsAddress.lerp_unsafe(_destBase, _srcBase, _otherBase, _tBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment lerp_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, java.lang.foreign.MemorySegment t, long tOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _othery = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
            double _ty = t.get(_JAVA_DOUBLE_UNALIGNED, tOffset + 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(t.get(_JAVA_DOUBLE_UNALIGNED, tOffset), other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset) - _selfx, _selfx));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_ty, _othery - _selfy, _selfy));
            return dest;
        } else {
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _othery = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
            double _ty = t.get(_JAVA_DOUBLE_UNALIGNED, tOffset + 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, t.get(_JAVA_DOUBLE_UNALIGNED, tOffset) * (other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset) - _selfx) + _selfx);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _ty * (_othery - _selfy) + _selfy);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment slerp_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY, double t) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.slerp_unsafe(_destBase, _srcBase, otherX, otherY, t);
        return dest;
    }

    public static java.lang.foreign.MemorySegment slerp_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY, double t) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return slerp_api_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, t);
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _ct0 = Math.atan2(java.lang.Math.fma(otherY, _selfx, -(otherX * _selfy)), java.lang.Math.fma(otherX, _selfx, otherY * _selfy));
        if (!(_ct0 > -3.141592653589777 && _ct0 < 3.141592653589777)) return Double2OpsKernelsSegment.slerp_degenerate(dest, destOffset, src, srcOffset, otherX, otherY, t);
        double _t17 = t * _ct0;
        double _ct1 = java.lang.Math.fma(otherX, otherX, otherY * otherY);
        if (!(_ct1 > 2.0993362836147152E-140 && _ct1 < 4.7634102635436893E139)) return Double2OpsKernelsSegment.slerp_degenerate(dest, destOffset, src, srcOffset, otherX, otherY, t);
        double _ct2 = java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy);
        if (!(_ct2 > 2.0993362836147152E-140 && _ct2 < 4.7634102635436893E139)) return Double2OpsKernelsSegment.slerp_degenerate(dest, destOffset, src, srcOffset, otherX, otherY, t);
        double _t20 = java.lang.Math.fma(t, java.lang.Math.sqrt(_ct1 / _ct2), 1.0 - t);
        double _t21 = _t20 * Math.cosWithSin(_t17);
        double _t22 = _t20 * Math.sinWithCos(_t17);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_selfx, _t21, -(_selfy * _t22)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_selfx, _t22, _selfy * _t21));
        return dest;
    }

    /** {@code slerp_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY, double t) {
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _ct0 = Math.atan2(otherY * _selfx - otherX * _selfy, otherX * _selfx + otherY * _selfy);
        if (!(_ct0 > -3.141592653589777 && _ct0 < 3.141592653589777)) return Double2OpsKernelsSegment.slerp_degenerate(dest, destOffset, src, srcOffset, otherX, otherY, t);
        double _t17 = t * _ct0;
        double _ct1 = otherX * otherX + otherY * otherY;
        if (!(_ct1 > 2.0993362836147152E-140 && _ct1 < 4.7634102635436893E139)) return Double2OpsKernelsSegment.slerp_degenerate(dest, destOffset, src, srcOffset, otherX, otherY, t);
        double _ct2 = _selfx * _selfx + _selfy * _selfy;
        if (!(_ct2 > 2.0993362836147152E-140 && _ct2 < 4.7634102635436893E139)) return Double2OpsKernelsSegment.slerp_degenerate(dest, destOffset, src, srcOffset, otherX, otherY, t);
        double _t20 = t * java.lang.Math.sqrt(_ct1 / _ct2) + (1.0 - t);
        double _t21 = _t20 * Math.cosWithSin(_t17);
        double _t22 = _t20 * Math.sinWithCos(_t17);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _selfx * _t21 - _selfy * _t22);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _selfx * _t22 + _selfy * _t21);
        return dest;
    }

    public static java.lang.foreign.MemorySegment slerp_degenerate(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY, double t) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isNative() && !dest.isReadOnly() && src.isNative()) return Double2OpsKernelsSegment.slerp_degenerate_unsafe(dest, destOffset, src, srcOffset, otherX, otherY, t);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_api_fma(dest, destOffset, src, srcOffset, otherX, otherY, t);
        return slerp_degenerate_api_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, t);
    }

    public static java.lang.foreign.MemorySegment slerp_degenerate_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY, double t) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.slerp_degenerate_unsafe(_destBase, _srcBase, otherX, otherY, t);
        return dest;
    }

    public static java.lang.foreign.MemorySegment slerp_degenerate_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY, double t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_api_fma(dest, destOffset, src, srcOffset, otherX, otherY, t);
        return slerp_degenerate_api_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, t);
    }

    /** {@code slerp_degenerate_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_degenerate_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY, double t) {
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _t2 = unitScale(otherX, otherY, otherX);
        double _t3 = unitScale(_selfx, _selfy, _selfx);
        double _t8 = otherX * _t2;
        double _t9 = otherY * _t2;
        double _t10 = _selfx * _t3;
        double _t11 = _selfy * _t3;
        double _t12 = Math.min(_t3, _t2);
        double _t21 = java.lang.Math.fma(_t8, _t8, _t9 * _t9);
        double _t22 = java.lang.Math.fma(_t10, _t10, _t11 * _t11);
        double _t26 = 1.0 / java.lang.Math.sqrt(_t21);
        double _t27 = 1.0 / java.lang.Math.sqrt(_t22);
        double _sp0 = detCold(_t10, _t11, _t8, _t9) * (_t26 / _t22);
        double _t42 = _t11 * _sp0;
        double _t43 = _t10 * _sp0;
        double _t45 = unitScale(_t42, _t43, _t42);
        double _t52 = _t43 * _t45;
        double _t53 = -(_t42 * _t45);
        return slerp_degenerate_api_fma_sb4a87262_1(dest, destOffset, otherX, otherY, t, _selfx, _selfy, 1.0 / _t12, _t21, _t22, _t27 * _t11, _t27 * _t10, java.lang.Math.fma(_t8, _t10, _t9 * _t11) * _t26 * _t27, java.lang.Math.fma(java.lang.Math.sqrt(_t22) * (_t12 / _t3), 1.0 - t, t * java.lang.Math.sqrt(_t21) * (_t12 / _t2)), _t42, _t43, _t45, _t52, _t53, java.lang.Math.fma(_t53, _t53, _t52 * _t52));
    }

    /** Piece 2 of {@code slerp_degenerate_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_degenerate_api_fma_sb4a87262_1(java.lang.foreign.MemorySegment dest, long destOffset, double otherX, double otherY, double t, double _selfx, double _selfy, double _t12_inv, double _t21, double _t22, double _t30, double _t31, double _t40, double _t41, double _t42, double _t43, double _t45, double _t52, double _t53, double _t55) {
        double _t57 = 1.0 / java.lang.Math.sqrt(_t55);
        double _t59 = t * Math.atan2(java.lang.Math.sqrt(_t55), _t40 * _t45);
        double _t66, _t67;
        if (_t55 > 0.0) {
            _t66 = _t57 * _t52;
            _t67 = _t57 * _t53;
        } else {
            _t66 = _t31;
            _t67 = -_t30;
        }
        return slerp_degenerate_api_fma_sb4a87262_2(dest, destOffset, otherX, otherY, t, _selfx, _selfy, _t12_inv, _t21, _t22, _t30, _t31, _t40, _t42, _t43, _t41 * Math.sinWithCos(_t59), _t41 * Math.cosWithSin(_t59), _t66, _t67);
    }

    /** Piece 3 of {@code slerp_degenerate_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_degenerate_api_fma_sb4a87262_2(java.lang.foreign.MemorySegment dest, long destOffset, double otherX, double otherY, double t, double _selfx, double _selfy, double _t12_inv, double _t21, double _t22, double _t30, double _t31, double _t40, double _t42, double _t43, double _t64, double _t65, double _t66, double _t67) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (_t21 * _t22 > 0.0) {
            if (_t40 < 0.0) {
                if (java.lang.Math.fma(_t43, _t43, _t42 * _t42) <= 5.048709793414476E-29) {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_t64, -_t30, _t65 * _t31) * _t12_inv);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t64, _t31, _t65 * _t30) * _t12_inv);
                } else {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_t64, _t67, _t65 * _t31) * _t12_inv);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t64, _t66, _t65 * _t30) * _t12_inv);
                }
            } else {
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_t64, _t67, _t65 * _t31) * _t12_inv);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t64, _t66, _t65 * _t30) * _t12_inv);
            }
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(t, otherX - _selfx, _selfx));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(t, otherY - _selfy, _selfy));
        }
        return dest;
    }

    /** {@code slerp_degenerate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_degenerate_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY, double t) {
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _t2 = unitScale(otherX, otherY, otherX);
        double _t3 = unitScale(_selfx, _selfy, _selfx);
        double _t8 = otherX * _t2;
        double _t9 = otherY * _t2;
        double _t10 = _selfx * _t3;
        double _t11 = _selfy * _t3;
        double _t12 = Math.min(_t3, _t2);
        double _t21 = _t8 * _t8 + _t9 * _t9;
        double _t22 = _t10 * _t10 + _t11 * _t11;
        double _t26 = 1.0 / java.lang.Math.sqrt(_t21);
        double _t27 = 1.0 / java.lang.Math.sqrt(_t22);
        double _sp0 = detCold(_t10, _t11, _t8, _t9) * (_t26 / _t22);
        double _t42 = _t11 * _sp0;
        double _t43 = _t10 * _sp0;
        double _t45 = unitScale(_t42, _t43, _t42);
        double _t52 = _t43 * _t45;
        double _t53 = -(_t42 * _t45);
        double _t55 = _t53 * _t53 + _t52 * _t52;
        return slerp_degenerate_api_mulAdd_s283075f1_1(dest, destOffset, otherX, otherY, t, _selfx, _selfy, 1.0 / _t12, _t21, _t22, _t27 * _t11, _t27 * _t10, (_t8 * _t10 + _t9 * _t11) * _t26 * _t27, java.lang.Math.sqrt(_t22) * (_t12 / _t3) * (1.0 - t) + t * java.lang.Math.sqrt(_t21) * (_t12 / _t2), _t42, _t43, _t45, _t52, _t53, _t55, 1.0 / java.lang.Math.sqrt(_t55));
    }

    /** Piece 2 of {@code slerp_degenerate_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_degenerate_api_mulAdd_s283075f1_1(java.lang.foreign.MemorySegment dest, long destOffset, double otherX, double otherY, double t, double _selfx, double _selfy, double _t12_inv, double _t21, double _t22, double _t30, double _t31, double _t40, double _t41, double _t42, double _t43, double _t45, double _t52, double _t53, double _t55, double _t57) {
        double _t59 = t * Math.atan2(java.lang.Math.sqrt(_t55), _t40 * _t45);
        double _t66, _t67;
        if (_t55 > 0.0) {
            _t66 = _t57 * _t52;
            _t67 = _t57 * _t53;
        } else {
            _t66 = _t31;
            _t67 = -_t30;
        }
        return slerp_degenerate_api_mulAdd_s283075f1_2(dest, destOffset, otherX, otherY, t, _selfx, _selfy, _t12_inv, _t21, _t22, _t30, _t31, _t40, _t42, _t43, _t41 * Math.sinWithCos(_t59), _t41 * Math.cosWithSin(_t59), _t66, _t67);
    }

    /** Piece 3 of {@code slerp_degenerate_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_degenerate_api_mulAdd_s283075f1_2(java.lang.foreign.MemorySegment dest, long destOffset, double otherX, double otherY, double t, double _selfx, double _selfy, double _t12_inv, double _t21, double _t22, double _t30, double _t31, double _t40, double _t42, double _t43, double _t64, double _t65, double _t66, double _t67) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (_t21 * _t22 > 0.0) {
            if (_t40 < 0.0) {
                if (_t43 * _t43 + _t42 * _t42 <= 5.048709793414476E-29) {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, (_t65 * _t31 - _t64 * _t30) * _t12_inv);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (_t64 * _t31 + _t65 * _t30) * _t12_inv);
                } else {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, (_t64 * _t67 + _t65 * _t31) * _t12_inv);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (_t64 * _t66 + _t65 * _t30) * _t12_inv);
                }
            } else {
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, (_t64 * _t67 + _t65 * _t31) * _t12_inv);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (_t64 * _t66 + _t65 * _t30) * _t12_inv);
            }
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, t * (otherX - _selfx) + _selfx);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, t * (otherY - _selfy) + _selfy);
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment slerp_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double t) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _otherBase = other.address() + otherOffset;
        Double2OpsKernelsAddress.slerp_unsafe(_destBase, _srcBase, _otherBase, t);
        return dest;
    }

    public static java.lang.foreign.MemorySegment slerp_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_api_fma(dest, destOffset, src, srcOffset, other, otherOffset, t);
        return slerp_api_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t);
    }

    /** {@code slerp_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double t) {
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _otherx = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset);
        double _othery = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        double _ct0 = Math.atan2(java.lang.Math.fma(_othery, _selfx, -(_otherx * _selfy)), java.lang.Math.fma(_otherx, _selfx, _othery * _selfy));
        if (!(_ct0 > -3.141592653589777 && _ct0 < 3.141592653589777)) return Double2OpsKernelsSegment.slerp_degenerate(dest, destOffset, src, srcOffset, other, otherOffset, t);
        double _t17 = t * _ct0;
        double _ct1 = java.lang.Math.fma(_otherx, _otherx, _othery * _othery);
        if (!(_ct1 > 2.0993362836147152E-140 && _ct1 < 4.7634102635436893E139)) return Double2OpsKernelsSegment.slerp_degenerate(dest, destOffset, src, srcOffset, other, otherOffset, t);
        double _ct2 = java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy);
        if (!(_ct2 > 2.0993362836147152E-140 && _ct2 < 4.7634102635436893E139)) return Double2OpsKernelsSegment.slerp_degenerate(dest, destOffset, src, srcOffset, other, otherOffset, t);
        double _t20 = java.lang.Math.fma(t, java.lang.Math.sqrt(_ct1 / _ct2), 1.0 - t);
        return slerp_api_fma_s3f688c7b_1(dest, destOffset, _selfx, _selfy, _t20 * Math.cosWithSin(_t17), _t20 * Math.sinWithCos(_t17));
    }

    /** Piece 2 of {@code slerp_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_api_fma_s3f688c7b_1(java.lang.foreign.MemorySegment dest, long destOffset, double _selfx, double _selfy, double _t21, double _t22) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_selfx, _t21, -(_selfy * _t22)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_selfx, _t22, _selfy * _t21));
        return dest;
    }

    /** {@code slerp_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double t) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _otherx = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset);
        double _othery = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        double _ct0 = Math.atan2(_othery * _selfx - _otherx * _selfy, _otherx * _selfx + _othery * _selfy);
        if (!(_ct0 > -3.141592653589777 && _ct0 < 3.141592653589777)) return Double2OpsKernelsSegment.slerp_degenerate(dest, destOffset, src, srcOffset, other, otherOffset, t);
        double _t17 = t * _ct0;
        double _ct1 = _otherx * _otherx + _othery * _othery;
        if (!(_ct1 > 2.0993362836147152E-140 && _ct1 < 4.7634102635436893E139)) return Double2OpsKernelsSegment.slerp_degenerate(dest, destOffset, src, srcOffset, other, otherOffset, t);
        double _ct2 = _selfx * _selfx + _selfy * _selfy;
        if (!(_ct2 > 2.0993362836147152E-140 && _ct2 < 4.7634102635436893E139)) return Double2OpsKernelsSegment.slerp_degenerate(dest, destOffset, src, srcOffset, other, otherOffset, t);
        double _t20 = t * java.lang.Math.sqrt(_ct1 / _ct2) + (1.0 - t);
        double _t21 = _t20 * Math.cosWithSin(_t17);
        double _t22 = _t20 * Math.sinWithCos(_t17);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _selfx * _t21 - _selfy * _t22);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _selfx * _t22 + _selfy * _t21);
        return dest;
    }

    public static java.lang.foreign.MemorySegment slerp_degenerate(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double t) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isNative() && !dest.isReadOnly() && src.isNative() && other.isNative()) return Double2OpsKernelsSegment.slerp_degenerate_unsafe(dest, destOffset, src, srcOffset, other, otherOffset, t);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_api_fma(dest, destOffset, src, srcOffset, other, otherOffset, t);
        return slerp_degenerate_api_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t);
    }

    public static java.lang.foreign.MemorySegment slerp_degenerate_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double t) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _otherBase = other.address() + otherOffset;
        Double2OpsKernelsAddress.slerp_degenerate_unsafe(_destBase, _srcBase, _otherBase, t);
        return dest;
    }

    public static java.lang.foreign.MemorySegment slerp_degenerate_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double t) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_api_fma(dest, destOffset, src, srcOffset, other, otherOffset, t);
        return slerp_degenerate_api_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t);
    }

    /** {@code slerp_degenerate_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_degenerate_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double t) {
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _otherx = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset);
        double _othery = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        double _t2 = unitScale(_otherx, _othery, _otherx);
        double _t3 = unitScale(_selfx, _selfy, _selfx);
        double _t8 = _otherx * _t2;
        double _t9 = _othery * _t2;
        double _t10 = _selfx * _t3;
        double _t11 = _selfy * _t3;
        double _t12 = Math.min(_t3, _t2);
        double _t21 = java.lang.Math.fma(_t8, _t8, _t9 * _t9);
        double _t22 = java.lang.Math.fma(_t10, _t10, _t11 * _t11);
        double _t26 = 1.0 / java.lang.Math.sqrt(_t21);
        double _t27 = 1.0 / java.lang.Math.sqrt(_t22);
        double _sp0 = detCold(_t10, _t11, _t8, _t9) * (_t26 / _t22);
        double _t42 = _t11 * _sp0;
        double _t43 = _t10 * _sp0;
        double _t45 = unitScale(_t42, _t43, _t42);
        return slerp_degenerate_api_fma_sc5e9a6c_1(dest, destOffset, t, _selfx, _selfy, _otherx, _othery, 1.0 / _t12, _t21, _t22, _t27 * _t11, _t27 * _t10, java.lang.Math.fma(_t8, _t10, _t9 * _t11) * _t26 * _t27, java.lang.Math.fma(java.lang.Math.sqrt(_t22) * (_t12 / _t3), 1.0 - t, t * java.lang.Math.sqrt(_t21) * (_t12 / _t2)), _t42, _t43, _t45, _t43 * _t45);
    }

    /** Piece 2 of {@code slerp_degenerate_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_degenerate_api_fma_sc5e9a6c_1(java.lang.foreign.MemorySegment dest, long destOffset, double t, double _selfx, double _selfy, double _otherx, double _othery, double _t12_inv, double _t21, double _t22, double _t30, double _t31, double _t40, double _t41, double _t42, double _t43, double _t45, double _t52) {
        double _t53 = -(_t42 * _t45);
        double _t55 = java.lang.Math.fma(_t53, _t53, _t52 * _t52);
        double _t57 = 1.0 / java.lang.Math.sqrt(_t55);
        double _t59 = t * Math.atan2(java.lang.Math.sqrt(_t55), _t40 * _t45);
        double _t66, _t67;
        if (_t55 > 0.0) {
            _t66 = _t57 * _t52;
            _t67 = _t57 * _t53;
        } else {
            _t66 = _t31;
            _t67 = -_t30;
        }
        return slerp_degenerate_api_fma_sc5e9a6c_2(dest, destOffset, t, _selfx, _selfy, _otherx, _othery, _t12_inv, _t21, _t22, _t30, _t31, _t40, _t42, _t43, _t41 * Math.sinWithCos(_t59), _t41 * Math.cosWithSin(_t59), _t66, _t67);
    }

    /** Piece 3 of {@code slerp_degenerate_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_degenerate_api_fma_sc5e9a6c_2(java.lang.foreign.MemorySegment dest, long destOffset, double t, double _selfx, double _selfy, double _otherx, double _othery, double _t12_inv, double _t21, double _t22, double _t30, double _t31, double _t40, double _t42, double _t43, double _t64, double _t65, double _t66, double _t67) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (_t21 * _t22 > 0.0) {
            if (_t40 < 0.0) {
                if (java.lang.Math.fma(_t43, _t43, _t42 * _t42) <= 5.048709793414476E-29) {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_t64, -_t30, _t65 * _t31) * _t12_inv);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t64, _t31, _t65 * _t30) * _t12_inv);
                } else {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_t64, _t67, _t65 * _t31) * _t12_inv);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t64, _t66, _t65 * _t30) * _t12_inv);
                }
            } else {
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_t64, _t67, _t65 * _t31) * _t12_inv);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t64, _t66, _t65 * _t30) * _t12_inv);
            }
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(t, _otherx - _selfx, _selfx));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(t, _othery - _selfy, _selfy));
        }
        return dest;
    }

    /** {@code slerp_degenerate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_degenerate_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double t) {
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _otherx = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset);
        double _othery = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        double _t2 = unitScale(_otherx, _othery, _otherx);
        double _t3 = unitScale(_selfx, _selfy, _selfx);
        double _t8 = _otherx * _t2;
        double _t9 = _othery * _t2;
        double _t10 = _selfx * _t3;
        double _t11 = _selfy * _t3;
        double _t12 = Math.min(_t3, _t2);
        double _t21 = _t8 * _t8 + _t9 * _t9;
        double _t22 = _t10 * _t10 + _t11 * _t11;
        double _t26 = 1.0 / java.lang.Math.sqrt(_t21);
        double _t27 = 1.0 / java.lang.Math.sqrt(_t22);
        double _sp0 = detCold(_t10, _t11, _t8, _t9) * (_t26 / _t22);
        double _t42 = _t11 * _sp0;
        double _t43 = _t10 * _sp0;
        double _t45 = unitScale(_t42, _t43, _t42);
        return slerp_degenerate_api_mulAdd_s7ac80fbd_1(dest, destOffset, t, _selfx, _selfy, _otherx, _othery, 1.0 / _t12, _t21, _t22, _t27 * _t11, _t27 * _t10, (_t8 * _t10 + _t9 * _t11) * _t26 * _t27, java.lang.Math.sqrt(_t22) * (_t12 / _t3) * (1.0 - t) + t * java.lang.Math.sqrt(_t21) * (_t12 / _t2), _t42, _t43, _t45, _t43 * _t45, -(_t42 * _t45));
    }

    /** Piece 2 of {@code slerp_degenerate_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_degenerate_api_mulAdd_s7ac80fbd_1(java.lang.foreign.MemorySegment dest, long destOffset, double t, double _selfx, double _selfy, double _otherx, double _othery, double _t12_inv, double _t21, double _t22, double _t30, double _t31, double _t40, double _t41, double _t42, double _t43, double _t45, double _t52, double _t53) {
        double _t55 = _t53 * _t53 + _t52 * _t52;
        double _t57 = 1.0 / java.lang.Math.sqrt(_t55);
        double _t59 = t * Math.atan2(java.lang.Math.sqrt(_t55), _t40 * _t45);
        double _t66, _t67;
        if (_t55 > 0.0) {
            _t66 = _t57 * _t52;
            _t67 = _t57 * _t53;
        } else {
            _t66 = _t31;
            _t67 = -_t30;
        }
        return slerp_degenerate_api_mulAdd_s7ac80fbd_2(dest, destOffset, t, _selfx, _selfy, _otherx, _othery, _t12_inv, _t21, _t22, _t30, _t31, _t40, _t42, _t43, _t41 * Math.sinWithCos(_t59), _t41 * Math.cosWithSin(_t59), _t66, _t67);
    }

    /** Piece 3 of {@code slerp_degenerate_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_degenerate_api_mulAdd_s7ac80fbd_2(java.lang.foreign.MemorySegment dest, long destOffset, double t, double _selfx, double _selfy, double _otherx, double _othery, double _t12_inv, double _t21, double _t22, double _t30, double _t31, double _t40, double _t42, double _t43, double _t64, double _t65, double _t66, double _t67) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (_t21 * _t22 > 0.0) {
            if (_t40 < 0.0) {
                if (_t43 * _t43 + _t42 * _t42 <= 5.048709793414476E-29) {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, (_t65 * _t31 - _t64 * _t30) * _t12_inv);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (_t64 * _t31 + _t65 * _t30) * _t12_inv);
                } else {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, (_t64 * _t67 + _t65 * _t31) * _t12_inv);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (_t64 * _t66 + _t65 * _t30) * _t12_inv);
                }
            } else {
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, (_t64 * _t67 + _t65 * _t31) * _t12_inv);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (_t64 * _t66 + _t65 * _t30) * _t12_inv);
            }
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, t * (_otherx - _selfx) + _selfx);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, t * (_othery - _selfy) + _selfy);
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment slerp_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY, double t, double epsilon) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.slerp_unsafe(_destBase, _srcBase, otherX, otherY, t, epsilon);
        return dest;
    }

    public static java.lang.foreign.MemorySegment slerp_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY, double t, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_api_fma(dest, destOffset, src, srcOffset, otherX, otherY, t, epsilon);
        return slerp_api_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, t, epsilon);
    }

    /** {@code slerp_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY, double t, double epsilon) {
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _t9 = java.lang.Math.fma(java.lang.Math.sqrt(epsilon + 5.048709793414476E-29), 1.5707963267948966, -3.141592653589793);
        double _ct0 = java.lang.Math.fma(otherX, otherX, otherY * otherY);
        if (!(_ct0 > 2.0993362836147152E-140 && _ct0 < 4.7634102635436893E139)) return Double2OpsKernelsSegment.slerp_degenerate(dest, destOffset, src, srcOffset, otherX, otherY, t, epsilon);
        double _ct1 = java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy);
        if (!(_ct1 > 2.0993362836147152E-140 && _ct1 < 4.7634102635436893E139)) return Double2OpsKernelsSegment.slerp_degenerate(dest, destOffset, src, srcOffset, otherX, otherY, t, epsilon);
        double _t19 = java.lang.Math.fma(t, java.lang.Math.sqrt(_ct0 / _ct1), 1.0 - t);
        double _ct2 = Math.atan2(java.lang.Math.fma(otherY, _selfx, -(otherX * _selfy)), java.lang.Math.fma(otherX, _selfx, otherY * _selfy));
        if (!(_ct2 > _t9 && _ct2 < -_t9)) return Double2OpsKernelsSegment.slerp_degenerate(dest, destOffset, src, srcOffset, otherX, otherY, t, epsilon);
        double _t21 = t * _ct2;
        double _t24 = _t19 * Math.cosWithSin(_t21);
        double _t25 = _t19 * Math.sinWithCos(_t21);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_selfx, _t24, -(_selfy * _t25)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_selfx, _t25, _selfy * _t24));
        return dest;
    }

    /** {@code slerp_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY, double t, double epsilon) {
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _t9 = java.lang.Math.sqrt(epsilon + 5.048709793414476E-29) * 1.5707963267948966 - 3.141592653589793;
        double _ct0 = otherX * otherX + otherY * otherY;
        if (!(_ct0 > 2.0993362836147152E-140 && _ct0 < 4.7634102635436893E139)) return Double2OpsKernelsSegment.slerp_degenerate(dest, destOffset, src, srcOffset, otherX, otherY, t, epsilon);
        double _ct1 = _selfx * _selfx + _selfy * _selfy;
        if (!(_ct1 > 2.0993362836147152E-140 && _ct1 < 4.7634102635436893E139)) return Double2OpsKernelsSegment.slerp_degenerate(dest, destOffset, src, srcOffset, otherX, otherY, t, epsilon);
        double _t19 = t * java.lang.Math.sqrt(_ct0 / _ct1) + (1.0 - t);
        double _ct2 = Math.atan2(otherY * _selfx - otherX * _selfy, otherX * _selfx + otherY * _selfy);
        if (!(_ct2 > _t9 && _ct2 < -_t9)) return Double2OpsKernelsSegment.slerp_degenerate(dest, destOffset, src, srcOffset, otherX, otherY, t, epsilon);
        double _t21 = t * _ct2;
        double _t24 = _t19 * Math.cosWithSin(_t21);
        double _t25 = _t19 * Math.sinWithCos(_t21);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _selfx * _t24 - _selfy * _t25);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _selfx * _t25 + _selfy * _t24);
        return dest;
    }

    public static java.lang.foreign.MemorySegment slerp_degenerate(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY, double t, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isNative() && !dest.isReadOnly() && src.isNative()) return Double2OpsKernelsSegment.slerp_degenerate_unsafe(dest, destOffset, src, srcOffset, otherX, otherY, t, epsilon);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_api_fma(dest, destOffset, src, srcOffset, otherX, otherY, t, epsilon);
        return slerp_degenerate_api_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, t, epsilon);
    }

    public static java.lang.foreign.MemorySegment slerp_degenerate_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY, double t, double epsilon) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.slerp_degenerate_unsafe(_destBase, _srcBase, otherX, otherY, t, epsilon);
        return dest;
    }

    public static java.lang.foreign.MemorySegment slerp_degenerate_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY, double t, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_api_fma(dest, destOffset, src, srcOffset, otherX, otherY, t, epsilon);
        return slerp_degenerate_api_mulAdd(dest, destOffset, src, srcOffset, otherX, otherY, t, epsilon);
    }

    /** {@code slerp_degenerate_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_degenerate_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY, double t, double epsilon) {
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _t2 = unitScale(otherX, otherY, otherX);
        double _t3 = unitScale(_selfx, _selfy, _selfx);
        double _t8 = otherX * _t2;
        double _t9 = otherY * _t2;
        double _t10 = _selfx * _t3;
        double _t11 = _selfy * _t3;
        double _t12 = Math.min(_t3, _t2);
        double _t21 = java.lang.Math.fma(_t8, _t8, _t9 * _t9);
        double _t22 = java.lang.Math.fma(_t10, _t10, _t11 * _t11);
        double _t26 = 1.0 / java.lang.Math.sqrt(_t21);
        double _t27 = 1.0 / java.lang.Math.sqrt(_t22);
        double _sp0 = detCold(_t10, _t11, _t8, _t9) * (_t26 / _t22);
        double _t42 = _t11 * _sp0;
        double _t43 = _t10 * _sp0;
        double _t45 = unitScale(_t42, _t43, _t42);
        double _t52 = _t43 * _t45;
        double _t53 = -(_t42 * _t45);
        return slerp_degenerate_api_fma_s64ada929_1(dest, destOffset, otherX, otherY, t, epsilon, _selfx, _selfy, 1.0 / _t12, _t21, _t22, _t27 * _t11, _t27 * _t10, java.lang.Math.fma(_t8, _t10, _t9 * _t11) * _t26 * _t27, java.lang.Math.fma(java.lang.Math.sqrt(_t22) * (_t12 / _t3), 1.0 - t, t * java.lang.Math.sqrt(_t21) * (_t12 / _t2)), _t42, _t43, _t45, _t52, _t53, java.lang.Math.fma(_t53, _t53, _t52 * _t52));
    }

    /** Piece 2 of {@code slerp_degenerate_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_degenerate_api_fma_s64ada929_1(java.lang.foreign.MemorySegment dest, long destOffset, double otherX, double otherY, double t, double epsilon, double _selfx, double _selfy, double _t12_inv, double _t21, double _t22, double _t30, double _t31, double _t40, double _t41, double _t42, double _t43, double _t45, double _t52, double _t53, double _t55) {
        double _t57 = 1.0 / java.lang.Math.sqrt(_t55);
        double _t59 = t * Math.atan2(java.lang.Math.sqrt(_t55), _t40 * _t45);
        double _t67, _t68;
        if (_t55 > 0.0) {
            _t67 = _t57 * _t52;
            _t68 = _t57 * _t53;
        } else {
            _t67 = _t31;
            _t68 = -_t30;
        }
        return slerp_degenerate_api_fma_s64ada929_2(dest, destOffset, otherX, otherY, t, epsilon, _selfx, _selfy, _t12_inv, _t21, _t22, _t30, _t31, _t40, _t42, _t43, _t55, _t41 * Math.sinWithCos(_t59), _t41 * Math.cosWithSin(_t59), _t67, _t68);
    }

    /** Piece 3 of {@code slerp_degenerate_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_degenerate_api_fma_s64ada929_2(java.lang.foreign.MemorySegment dest, long destOffset, double otherX, double otherY, double t, double epsilon, double _selfx, double _selfy, double _t12_inv, double _t21, double _t22, double _t30, double _t31, double _t40, double _t42, double _t43, double _t55, double _t65, double _t66, double _t67, double _t68) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (_t21 * _t22 > 0.0) {
            if (_t40 < 0.0) {
                if ((epsilon == 0.0 ? _t55 : java.lang.Math.fma(_t43, _t43, _t42 * _t42)) <= epsilon) {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_t65, -_t30, _t66 * _t31) * _t12_inv);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t65, _t31, _t66 * _t30) * _t12_inv);
                } else {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_t65, _t68, _t66 * _t31) * _t12_inv);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t65, _t67, _t66 * _t30) * _t12_inv);
                }
            } else {
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_t65, _t68, _t66 * _t31) * _t12_inv);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t65, _t67, _t66 * _t30) * _t12_inv);
            }
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(t, otherX - _selfx, _selfx));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(t, otherY - _selfy, _selfy));
        }
        return dest;
    }

    /** {@code slerp_degenerate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_degenerate_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY, double t, double epsilon) {
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _t2 = unitScale(otherX, otherY, otherX);
        double _t3 = unitScale(_selfx, _selfy, _selfx);
        double _t8 = otherX * _t2;
        double _t9 = otherY * _t2;
        double _t10 = _selfx * _t3;
        double _t11 = _selfy * _t3;
        double _t12 = Math.min(_t3, _t2);
        double _t21 = _t8 * _t8 + _t9 * _t9;
        double _t22 = _t10 * _t10 + _t11 * _t11;
        double _t26 = 1.0 / java.lang.Math.sqrt(_t21);
        double _t27 = 1.0 / java.lang.Math.sqrt(_t22);
        double _sp0 = detCold(_t10, _t11, _t8, _t9) * (_t26 / _t22);
        double _t42 = _t11 * _sp0;
        double _t43 = _t10 * _sp0;
        double _t45 = unitScale(_t42, _t43, _t42);
        double _t52 = _t43 * _t45;
        double _t53 = -(_t42 * _t45);
        double _t55 = _t53 * _t53 + _t52 * _t52;
        return slerp_degenerate_api_mulAdd_s326759f2_1(dest, destOffset, otherX, otherY, t, epsilon, _selfx, _selfy, 1.0 / _t12, _t21, _t22, _t27 * _t11, _t27 * _t10, (_t8 * _t10 + _t9 * _t11) * _t26 * _t27, java.lang.Math.sqrt(_t22) * (_t12 / _t3) * (1.0 - t) + t * java.lang.Math.sqrt(_t21) * (_t12 / _t2), _t42, _t43, _t45, _t52, _t53, _t55, 1.0 / java.lang.Math.sqrt(_t55));
    }

    /** Piece 2 of {@code slerp_degenerate_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_degenerate_api_mulAdd_s326759f2_1(java.lang.foreign.MemorySegment dest, long destOffset, double otherX, double otherY, double t, double epsilon, double _selfx, double _selfy, double _t12_inv, double _t21, double _t22, double _t30, double _t31, double _t40, double _t41, double _t42, double _t43, double _t45, double _t52, double _t53, double _t55, double _t57) {
        double _t59 = t * Math.atan2(java.lang.Math.sqrt(_t55), _t40 * _t45);
        double _t67, _t68;
        if (_t55 > 0.0) {
            _t67 = _t57 * _t52;
            _t68 = _t57 * _t53;
        } else {
            _t67 = _t31;
            _t68 = -_t30;
        }
        return slerp_degenerate_api_mulAdd_s326759f2_2(dest, destOffset, otherX, otherY, t, epsilon, _selfx, _selfy, _t12_inv, _t21, _t22, _t30, _t31, _t40, _t42, _t43, _t55, _t41 * Math.sinWithCos(_t59), _t41 * Math.cosWithSin(_t59), _t67, _t68);
    }

    /** Piece 3 of {@code slerp_degenerate_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_degenerate_api_mulAdd_s326759f2_2(java.lang.foreign.MemorySegment dest, long destOffset, double otherX, double otherY, double t, double epsilon, double _selfx, double _selfy, double _t12_inv, double _t21, double _t22, double _t30, double _t31, double _t40, double _t42, double _t43, double _t55, double _t65, double _t66, double _t67, double _t68) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (_t21 * _t22 > 0.0) {
            if (_t40 < 0.0) {
                if ((epsilon == 0.0 ? _t55 : _t43 * _t43 + _t42 * _t42) <= epsilon) {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, (_t66 * _t31 - _t65 * _t30) * _t12_inv);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (_t65 * _t31 + _t66 * _t30) * _t12_inv);
                } else {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, (_t65 * _t68 + _t66 * _t31) * _t12_inv);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (_t65 * _t67 + _t66 * _t30) * _t12_inv);
                }
            } else {
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, (_t65 * _t68 + _t66 * _t31) * _t12_inv);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (_t65 * _t67 + _t66 * _t30) * _t12_inv);
            }
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, t * (otherX - _selfx) + _selfx);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, t * (otherY - _selfy) + _selfy);
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment slerp_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double t, double epsilon) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _otherBase = other.address() + otherOffset;
        Double2OpsKernelsAddress.slerp_unsafe(_destBase, _srcBase, _otherBase, t, epsilon);
        return dest;
    }

    public static java.lang.foreign.MemorySegment slerp_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double t, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_api_fma(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
        return slerp_api_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
    }

    /** {@code slerp_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double t, double epsilon) {
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _otherx = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset);
        double _othery = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        double _t9 = java.lang.Math.fma(java.lang.Math.sqrt(epsilon + 5.048709793414476E-29), 1.5707963267948966, -3.141592653589793);
        double _ct0 = java.lang.Math.fma(_otherx, _otherx, _othery * _othery);
        if (!(_ct0 > 2.0993362836147152E-140 && _ct0 < 4.7634102635436893E139)) return Double2OpsKernelsSegment.slerp_degenerate(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
        double _ct1 = java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy);
        if (!(_ct1 > 2.0993362836147152E-140 && _ct1 < 4.7634102635436893E139)) return Double2OpsKernelsSegment.slerp_degenerate(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
        double _t19 = java.lang.Math.fma(t, java.lang.Math.sqrt(_ct0 / _ct1), 1.0 - t);
        double _ct2 = Math.atan2(java.lang.Math.fma(_othery, _selfx, -(_otherx * _selfy)), java.lang.Math.fma(_otherx, _selfx, _othery * _selfy));
        if (!(_ct2 > _t9 && _ct2 < -_t9)) return Double2OpsKernelsSegment.slerp_degenerate(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
        double _t21 = t * _ct2;
        return slerp_api_fma_s5fd9d918_1(dest, destOffset, _selfx, _selfy, _t19 * Math.cosWithSin(_t21), _t19 * Math.sinWithCos(_t21));
    }

    /** Piece 2 of {@code slerp_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_api_fma_s5fd9d918_1(java.lang.foreign.MemorySegment dest, long destOffset, double _selfx, double _selfy, double _t24, double _t25) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_selfx, _t24, -(_selfy * _t25)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_selfx, _t25, _selfy * _t24));
        return dest;
    }

    /** {@code slerp_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double t, double epsilon) {
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _otherx = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset);
        double _othery = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        double _t9 = java.lang.Math.sqrt(epsilon + 5.048709793414476E-29) * 1.5707963267948966 - 3.141592653589793;
        double _ct0 = _otherx * _otherx + _othery * _othery;
        if (!(_ct0 > 2.0993362836147152E-140 && _ct0 < 4.7634102635436893E139)) return Double2OpsKernelsSegment.slerp_degenerate(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
        double _ct1 = _selfx * _selfx + _selfy * _selfy;
        if (!(_ct1 > 2.0993362836147152E-140 && _ct1 < 4.7634102635436893E139)) return Double2OpsKernelsSegment.slerp_degenerate(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
        double _t19 = t * java.lang.Math.sqrt(_ct0 / _ct1) + (1.0 - t);
        double _ct2 = Math.atan2(_othery * _selfx - _otherx * _selfy, _otherx * _selfx + _othery * _selfy);
        if (!(_ct2 > _t9 && _ct2 < -_t9)) return Double2OpsKernelsSegment.slerp_degenerate(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
        double _t21 = t * _ct2;
        return slerp_api_mulAdd_s4619cc57_1(dest, destOffset, _selfx, _selfy, _t19 * Math.cosWithSin(_t21), _t19 * Math.sinWithCos(_t21));
    }

    /** Piece 2 of {@code slerp_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_api_mulAdd_s4619cc57_1(java.lang.foreign.MemorySegment dest, long destOffset, double _selfx, double _selfy, double _t24, double _t25) {
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _selfx * _t24 - _selfy * _t25);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _selfx * _t25 + _selfy * _t24);
        return dest;
    }

    public static java.lang.foreign.MemorySegment slerp_degenerate(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double t, double epsilon) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && dest.isNative() && !dest.isReadOnly() && src.isNative() && other.isNative()) return Double2OpsKernelsSegment.slerp_degenerate_unsafe(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_api_fma(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
        return slerp_degenerate_api_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
    }

    public static java.lang.foreign.MemorySegment slerp_degenerate_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double t, double epsilon) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _otherBase = other.address() + otherOffset;
        Double2OpsKernelsAddress.slerp_degenerate_unsafe(_destBase, _srcBase, _otherBase, t, epsilon);
        return dest;
    }

    public static java.lang.foreign.MemorySegment slerp_degenerate_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double t, double epsilon) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) return slerp_degenerate_api_fma(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
        return slerp_degenerate_api_mulAdd(dest, destOffset, src, srcOffset, other, otherOffset, t, epsilon);
    }

    /** {@code slerp_degenerate_api} with fused multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_degenerate_api_fma(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double t, double epsilon) {
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _otherx = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset);
        double _othery = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        double _t2 = unitScale(_otherx, _othery, _otherx);
        double _t3 = unitScale(_selfx, _selfy, _selfx);
        double _t8 = _otherx * _t2;
        double _t9 = _othery * _t2;
        double _t10 = _selfx * _t3;
        double _t11 = _selfy * _t3;
        double _t12 = Math.min(_t3, _t2);
        double _t21 = java.lang.Math.fma(_t8, _t8, _t9 * _t9);
        double _t22 = java.lang.Math.fma(_t10, _t10, _t11 * _t11);
        double _t26 = 1.0 / java.lang.Math.sqrt(_t21);
        double _t27 = 1.0 / java.lang.Math.sqrt(_t22);
        double _sp0 = detCold(_t10, _t11, _t8, _t9) * (_t26 / _t22);
        double _t42 = _t11 * _sp0;
        double _t43 = _t10 * _sp0;
        double _t45 = unitScale(_t42, _t43, _t42);
        return slerp_degenerate_api_fma_sead4861f_1(dest, destOffset, t, epsilon, _selfx, _selfy, _otherx, _othery, 1.0 / _t12, _t21, _t22, _t27 * _t11, _t27 * _t10, java.lang.Math.fma(_t8, _t10, _t9 * _t11) * _t26 * _t27, java.lang.Math.fma(java.lang.Math.sqrt(_t22) * (_t12 / _t3), 1.0 - t, t * java.lang.Math.sqrt(_t21) * (_t12 / _t2)), _t42, _t43, _t45, _t43 * _t45);
    }

    /** Piece 2 of {@code slerp_degenerate_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_degenerate_api_fma_sead4861f_1(java.lang.foreign.MemorySegment dest, long destOffset, double t, double epsilon, double _selfx, double _selfy, double _otherx, double _othery, double _t12_inv, double _t21, double _t22, double _t30, double _t31, double _t40, double _t41, double _t42, double _t43, double _t45, double _t52) {
        double _t53 = -(_t42 * _t45);
        double _t55 = java.lang.Math.fma(_t53, _t53, _t52 * _t52);
        double _t57 = 1.0 / java.lang.Math.sqrt(_t55);
        double _t59 = t * Math.atan2(java.lang.Math.sqrt(_t55), _t40 * _t45);
        double _t67, _t68;
        if (_t55 > 0.0) {
            _t67 = _t57 * _t52;
            _t68 = _t57 * _t53;
        } else {
            _t67 = _t31;
            _t68 = -_t30;
        }
        return slerp_degenerate_api_fma_sead4861f_2(dest, destOffset, t, epsilon, _selfx, _selfy, _otherx, _othery, _t12_inv, _t21, _t22, _t30, _t31, _t40, _t42, _t43, _t55, _t41 * Math.sinWithCos(_t59), _t41 * Math.cosWithSin(_t59), _t67, _t68);
    }

    /** Piece 3 of {@code slerp_degenerate_api_fma}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_degenerate_api_fma_sead4861f_2(java.lang.foreign.MemorySegment dest, long destOffset, double t, double epsilon, double _selfx, double _selfy, double _otherx, double _othery, double _t12_inv, double _t21, double _t22, double _t30, double _t31, double _t40, double _t42, double _t43, double _t55, double _t65, double _t66, double _t67, double _t68) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (_t21 * _t22 > 0.0) {
            if (_t40 < 0.0) {
                if ((epsilon == 0.0 ? _t55 : java.lang.Math.fma(_t43, _t43, _t42 * _t42)) <= epsilon) {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_t65, -_t30, _t66 * _t31) * _t12_inv);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t65, _t31, _t66 * _t30) * _t12_inv);
                } else {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_t65, _t68, _t66 * _t31) * _t12_inv);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t65, _t67, _t66 * _t30) * _t12_inv);
                }
            } else {
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_t65, _t68, _t66 * _t31) * _t12_inv);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t65, _t67, _t66 * _t30) * _t12_inv);
            }
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(t, _otherx - _selfx, _selfx));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(t, _othery - _selfy, _selfy));
        }
        return dest;
    }

    /** {@code slerp_degenerate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_degenerate_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset, double t, double epsilon) {
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _otherx = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset);
        double _othery = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        double _t2 = unitScale(_otherx, _othery, _otherx);
        double _t3 = unitScale(_selfx, _selfy, _selfx);
        double _t8 = _otherx * _t2;
        double _t9 = _othery * _t2;
        double _t10 = _selfx * _t3;
        double _t11 = _selfy * _t3;
        double _t12 = Math.min(_t3, _t2);
        double _t21 = _t8 * _t8 + _t9 * _t9;
        double _t22 = _t10 * _t10 + _t11 * _t11;
        double _t26 = 1.0 / java.lang.Math.sqrt(_t21);
        double _t27 = 1.0 / java.lang.Math.sqrt(_t22);
        double _sp0 = detCold(_t10, _t11, _t8, _t9) * (_t26 / _t22);
        double _t42 = _t11 * _sp0;
        double _t43 = _t10 * _sp0;
        double _t45 = unitScale(_t42, _t43, _t42);
        return slerp_degenerate_api_mulAdd_s69c30fbe_1(dest, destOffset, t, epsilon, _selfx, _selfy, _otherx, _othery, 1.0 / _t12, _t21, _t22, _t27 * _t11, _t27 * _t10, (_t8 * _t10 + _t9 * _t11) * _t26 * _t27, java.lang.Math.sqrt(_t22) * (_t12 / _t3) * (1.0 - t) + t * java.lang.Math.sqrt(_t21) * (_t12 / _t2), _t42, _t43, _t45, _t43 * _t45);
    }

    /** Piece 2 of {@code slerp_degenerate_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_degenerate_api_mulAdd_s69c30fbe_1(java.lang.foreign.MemorySegment dest, long destOffset, double t, double epsilon, double _selfx, double _selfy, double _otherx, double _othery, double _t12_inv, double _t21, double _t22, double _t30, double _t31, double _t40, double _t41, double _t42, double _t43, double _t45, double _t52) {
        double _t53 = -(_t42 * _t45);
        double _t55 = _t53 * _t53 + _t52 * _t52;
        double _t57 = 1.0 / java.lang.Math.sqrt(_t55);
        double _t59 = t * Math.atan2(java.lang.Math.sqrt(_t55), _t40 * _t45);
        double _t67, _t68;
        if (_t55 > 0.0) {
            _t67 = _t57 * _t52;
            _t68 = _t57 * _t53;
        } else {
            _t67 = _t31;
            _t68 = -_t30;
        }
        return slerp_degenerate_api_mulAdd_s69c30fbe_2(dest, destOffset, t, epsilon, _selfx, _selfy, _otherx, _othery, _t12_inv, _t21, _t22, _t30, _t31, _t40, _t42, _t43, _t55, _t41 * Math.sinWithCos(_t59), _t41 * Math.cosWithSin(_t59), _t67, _t68);
    }

    /** Piece 3 of {@code slerp_degenerate_api_mulAdd}, split to fit the inline budget; reached only through it. */
    private static java.lang.foreign.MemorySegment slerp_degenerate_api_mulAdd_s69c30fbe_2(java.lang.foreign.MemorySegment dest, long destOffset, double t, double epsilon, double _selfx, double _selfy, double _otherx, double _othery, double _t12_inv, double _t21, double _t22, double _t30, double _t31, double _t40, double _t42, double _t43, double _t55, double _t65, double _t66, double _t67, double _t68) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (_t21 * _t22 > 0.0) {
            if (_t40 < 0.0) {
                if ((epsilon == 0.0 ? _t55 : _t43 * _t43 + _t42 * _t42) <= epsilon) {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, (_t66 * _t31 - _t65 * _t30) * _t12_inv);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (_t65 * _t31 + _t66 * _t30) * _t12_inv);
                } else {
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, (_t65 * _t68 + _t66 * _t31) * _t12_inv);
                    dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (_t65 * _t67 + _t66 * _t30) * _t12_inv);
                }
            } else {
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, (_t65 * _t68 + _t66 * _t31) * _t12_inv);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (_t65 * _t67 + _t66 * _t30) * _t12_inv);
            }
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, t * (_otherx - _selfx) + _selfx);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, t * (_othery - _selfy) + _selfy);
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment absolute_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.absolute_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment absolute_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.abs(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.abs(_selfy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment acos_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.acos_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment acos_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.acos(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.acos(_selfy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment addScaled_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double bX, double bY, double scalar) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.addScaled_unsafe(_destBase, _srcBase, bX, bY, scalar);
        return dest;
    }

    public static java.lang.foreign.MemorySegment addScaled_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double bX, double bY, double scalar) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(scalar, bX, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset)));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(scalar, bY, _selfy));
            return dest;
        } else {
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, scalar * bX + src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, scalar * bY + _selfy);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment addScaled_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment b, long bOffset, double scalar) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _bBase = b.address() + bOffset;
        Double2OpsKernelsAddress.addScaled_unsafe(_destBase, _srcBase, _bBase, scalar);
        return dest;
    }

    public static java.lang.foreign.MemorySegment addScaled_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment b, long bOffset, double scalar) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _by = b.get(_JAVA_DOUBLE_UNALIGNED, bOffset + 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(scalar, b.get(_JAVA_DOUBLE_UNALIGNED, bOffset), src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset)));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(scalar, _by, _selfy));
            return dest;
        } else {
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _by = b.get(_JAVA_DOUBLE_UNALIGNED, bOffset + 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, scalar * b.get(_JAVA_DOUBLE_UNALIGNED, bOffset) + src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, scalar * _by + _selfy);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment addScaled_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double bX, double bY, double cX, double cY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.addScaled_unsafe(_destBase, _srcBase, bX, bY, cX, cY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment addScaled_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double bX, double bY, double cX, double cY) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(bX, cX, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset)));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(bY, cY, _selfy));
            return dest;
        } else {
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, bX * cX + src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, bY * cY + _selfy);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment addScaled_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment b, long bOffset, java.lang.foreign.MemorySegment c, long cOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _bBase = b.address() + bOffset;
        long _cBase = c.address() + cOffset;
        Double2OpsKernelsAddress.addScaled_unsafe(_destBase, _srcBase, _bBase, _cBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment addScaled_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment b, long bOffset, java.lang.foreign.MemorySegment c, long cOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _by = b.get(_JAVA_DOUBLE_UNALIGNED, bOffset + 8L);
            double _cy = c.get(_JAVA_DOUBLE_UNALIGNED, cOffset + 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(b.get(_JAVA_DOUBLE_UNALIGNED, bOffset), c.get(_JAVA_DOUBLE_UNALIGNED, cOffset), src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset)));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_by, _cy, _selfy));
            return dest;
        } else {
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _by = b.get(_JAVA_DOUBLE_UNALIGNED, bOffset + 8L);
            double _cy = c.get(_JAVA_DOUBLE_UNALIGNED, cOffset + 8L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, b.get(_JAVA_DOUBLE_UNALIGNED, bOffset) * c.get(_JAVA_DOUBLE_UNALIGNED, cOffset) + src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _by * _cy + _selfy);
            return dest;
        }
    }

    public static double angleBetween_unsafe(java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        long _srcBase = src.address() + srcOffset;
        return Double2OpsKernelsAddress.angleBetween_unsafe(_srcBase, otherX, otherY);
    }

    public static double angleBetween_api(java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return angleBetween_api_mulAdd(src, srcOffset, otherX, otherY);
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _t1 = otherY * _selfy;
        double _t2 = -(otherX * _selfy);
        double _ct0 = java.lang.Math.abs(java.lang.Math.fma(otherY, _selfx, _t2) - java.lang.Math.fma(otherX, _selfy, _t2));
        if (!(_ct0 > 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative()) return Double2OpsKernelsSegment.angleBetween_degenerate_unsafe(src, srcOffset, otherX, otherY);
            return Double2OpsKernelsSegment.angleBetween_degenerate_api(src, srcOffset, otherX, otherY);
        }
        double _ct1 = java.lang.Math.fma(otherX, _selfx, _t1) + java.lang.Math.fma(otherY, _selfy, -_t1);
        if (!(java.lang.Math.abs(_ct1) < Double.POSITIVE_INFINITY)) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative()) return Double2OpsKernelsSegment.angleBetween_degenerate_unsafe(src, srcOffset, otherX, otherY);
            return Double2OpsKernelsSegment.angleBetween_degenerate_api(src, srcOffset, otherX, otherY);
        }
        return Math.atan2(_ct0, _ct1);
    }

    /** {@code angleBetween_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double angleBetween_api_mulAdd(java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _ct0 = java.lang.Math.abs(otherY * _selfx - otherX * _selfy);
        if (!(_ct0 > 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative()) return Double2OpsKernelsSegment.angleBetween_degenerate_unsafe(src, srcOffset, otherX, otherY);
            return Double2OpsKernelsSegment.angleBetween_degenerate_api(src, srcOffset, otherX, otherY);
        }
        double _ct1 = otherX * _selfx + otherY * _selfy;
        if (!(java.lang.Math.abs(_ct1) < Double.POSITIVE_INFINITY)) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative()) return Double2OpsKernelsSegment.angleBetween_degenerate_unsafe(src, srcOffset, otherX, otherY);
            return Double2OpsKernelsSegment.angleBetween_degenerate_api(src, srcOffset, otherX, otherY);
        }
        return Math.atan2(_ct0, _ct1);
    }

    public static double angleBetween_degenerate(java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative()) return Double2OpsKernelsSegment.angleBetween_degenerate_unsafe(src, srcOffset, otherX, otherY);
        return Double2OpsKernelsSegment.angleBetween_degenerate_api(src, srcOffset, otherX, otherY);
    }

    public static double angleBetween_degenerate_unsafe(java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        long _srcBase = src.address() + srcOffset;
        return Double2OpsKernelsAddress.angleBetween_degenerate_unsafe(_srcBase, otherX, otherY);
    }

    public static double angleBetween_degenerate_api(java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t0 = unitScale(otherX, otherY, otherX);
            double _t1 = unitScale(_selfx, _selfy, _selfx);
            double _t6 = otherY * _t0;
            double _t7 = _selfx * _t1;
            double _t8 = otherX * _t0;
            double _t9 = _selfy * _t1;
            double _t11 = _t6 * _t9;
            double _t12 = -(_t8 * _t9);
            return Math.atan2(java.lang.Math.abs(java.lang.Math.fma(_t6, _t7, _t12) - java.lang.Math.fma(_t8, _t9, _t12)), java.lang.Math.fma(_t8, _t7, _t11) + java.lang.Math.fma(_t6, _t9, -_t11));
        } else {
            double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t0 = unitScale(otherX, otherY, otherX);
            double _t1 = unitScale(_selfx, _selfy, _selfx);
            double _t6 = otherY * _t0;
            double _t7 = _selfx * _t1;
            double _t8 = otherX * _t0;
            double _t9 = _selfy * _t1;
            return Math.atan2(java.lang.Math.abs(_t6 * _t7 - _t8 * _t9), _t8 * _t7 + _t6 * _t9);
        }
    }

    public static double angleBetween_unsafe(java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        long _srcBase = src.address() + srcOffset;
        long _otherBase = other.address() + otherOffset;
        return Double2OpsKernelsAddress.angleBetween_unsafe(_srcBase, _otherBase);
    }

    public static double angleBetween_api(java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return angleBetween_api_mulAdd(src, srcOffset, other, otherOffset);
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _otherx = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset);
        double _othery = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        double _t1 = _othery * _selfy;
        double _t2 = -(_otherx * _selfy);
        double _ct0 = java.lang.Math.abs(java.lang.Math.fma(_othery, _selfx, _t2) - java.lang.Math.fma(_otherx, _selfy, _t2));
        if (!(_ct0 > 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative() && other.isNative()) return Double2OpsKernelsSegment.angleBetween_degenerate_unsafe(src, srcOffset, other, otherOffset);
            return Double2OpsKernelsSegment.angleBetween_degenerate_api(src, srcOffset, other, otherOffset);
        }
        double _ct1 = java.lang.Math.fma(_otherx, _selfx, _t1) + java.lang.Math.fma(_othery, _selfy, -_t1);
        if (!(java.lang.Math.abs(_ct1) < Double.POSITIVE_INFINITY)) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative() && other.isNative()) return Double2OpsKernelsSegment.angleBetween_degenerate_unsafe(src, srcOffset, other, otherOffset);
            return Double2OpsKernelsSegment.angleBetween_degenerate_api(src, srcOffset, other, otherOffset);
        }
        return Math.atan2(_ct0, _ct1);
    }

    /** {@code angleBetween_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double angleBetween_api_mulAdd(java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _otherx = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset);
        double _othery = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        double _ct0 = java.lang.Math.abs(_othery * _selfx - _otherx * _selfy);
        if (!(_ct0 > 2.2250738585072014E-308 && _ct0 < Double.POSITIVE_INFINITY)) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative() && other.isNative()) return Double2OpsKernelsSegment.angleBetween_degenerate_unsafe(src, srcOffset, other, otherOffset);
            return Double2OpsKernelsSegment.angleBetween_degenerate_api(src, srcOffset, other, otherOffset);
        }
        double _ct1 = _otherx * _selfx + _othery * _selfy;
        if (!(java.lang.Math.abs(_ct1) < Double.POSITIVE_INFINITY)) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative() && other.isNative()) return Double2OpsKernelsSegment.angleBetween_degenerate_unsafe(src, srcOffset, other, otherOffset);
            return Double2OpsKernelsSegment.angleBetween_degenerate_api(src, srcOffset, other, otherOffset);
        }
        return Math.atan2(_ct0, _ct1);
    }

    public static double angleBetween_degenerate(java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative() && other.isNative()) return Double2OpsKernelsSegment.angleBetween_degenerate_unsafe(src, srcOffset, other, otherOffset);
        return Double2OpsKernelsSegment.angleBetween_degenerate_api(src, srcOffset, other, otherOffset);
    }

    public static double angleBetween_degenerate_unsafe(java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        long _srcBase = src.address() + srcOffset;
        long _otherBase = other.address() + otherOffset;
        return Double2OpsKernelsAddress.angleBetween_degenerate_unsafe(_srcBase, _otherBase);
    }

    public static double angleBetween_degenerate_api(java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return angleBetween_degenerate_api_mulAdd(src, srcOffset, other, otherOffset);
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _otherx = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset);
        double _othery = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        double _t0 = unitScale(_otherx, _othery, _otherx);
        double _t1 = unitScale(_selfx, _selfy, _selfx);
        double _t6 = _othery * _t0;
        double _t7 = _selfx * _t1;
        double _t8 = _otherx * _t0;
        double _t9 = _selfy * _t1;
        double _t11 = _t6 * _t9;
        double _t12 = -(_t8 * _t9);
        return Math.atan2(java.lang.Math.abs(java.lang.Math.fma(_t6, _t7, _t12) - java.lang.Math.fma(_t8, _t9, _t12)), java.lang.Math.fma(_t8, _t7, _t11) + java.lang.Math.fma(_t6, _t9, -_t11));
    }

    /** {@code angleBetween_degenerate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double angleBetween_degenerate_api_mulAdd(java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _otherx = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset);
        double _othery = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        double _t0 = unitScale(_otherx, _othery, _otherx);
        double _t1 = unitScale(_selfx, _selfy, _selfx);
        double _t6 = _othery * _t0;
        double _t7 = _selfx * _t1;
        double _t8 = _otherx * _t0;
        double _t9 = _selfy * _t1;
        return Math.atan2(java.lang.Math.abs(_t6 * _t7 - _t8 * _t9), _t8 * _t7 + _t6 * _t9);
    }

    public static java.lang.foreign.MemorySegment asin_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.asin_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment asin_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.asin(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.asin(_selfy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment atan_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.atan_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment atan_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan(_selfy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment atan2_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double x) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.atan2_unsafe(_destBase, _srcBase, x);
        return dest;
    }

    public static java.lang.foreign.MemorySegment atan2_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double x) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset), x));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(_selfy, x));
        return dest;
    }

    public static java.lang.foreign.MemorySegment atan2_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double xX, double xY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.atan2_unsafe(_destBase, _srcBase, xX, xY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment atan2_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double xX, double xY) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset), xX));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(_selfy, xY));
        return dest;
    }

    public static java.lang.foreign.MemorySegment atan2_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment x, long xOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _xBase = x.address() + xOffset;
        Double2OpsKernelsAddress.atan2_unsafe(_destBase, _srcBase, _xBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment atan2_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment x, long xOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _xy = x.get(_JAVA_DOUBLE_UNALIGNED, xOffset + 8L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.atan2(src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), x.get(_JAVA_DOUBLE_UNALIGNED, xOffset)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.atan2(_selfy, _xy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment cbrt_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.cbrt_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment cbrt_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.cbrt(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.cbrt(_selfy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment ceil_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.ceil_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment ceil_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.ceil(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.ceil(_selfy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment clamp_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double min, double max) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.clamp_unsafe(_destBase, _srcBase, min, max);
        return dest;
    }

    public static java.lang.foreign.MemorySegment clamp_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double min, double max) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.min(Math.max(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset), min), max));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.min(Math.max(_selfy, min), max));
        return dest;
    }

    public static java.lang.foreign.MemorySegment clamp_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double minX, double minY, double maxX, double maxY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.clamp_unsafe(_destBase, _srcBase, minX, minY, maxX, maxY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment clamp_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double minX, double minY, double maxX, double maxY) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.min(Math.max(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset), minX), maxX));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.min(Math.max(_selfy, minY), maxY));
        return dest;
    }

    public static java.lang.foreign.MemorySegment clamp_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment min, long minOffset, java.lang.foreign.MemorySegment max, long maxOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _minBase = min.address() + minOffset;
        long _maxBase = max.address() + maxOffset;
        Double2OpsKernelsAddress.clamp_unsafe(_destBase, _srcBase, _minBase, _maxBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment clamp_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment min, long minOffset, java.lang.foreign.MemorySegment max, long maxOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _miny = min.get(_JAVA_DOUBLE_UNALIGNED, minOffset + 8L);
        double _maxy = max.get(_JAVA_DOUBLE_UNALIGNED, maxOffset + 8L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.min(Math.max(src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), min.get(_JAVA_DOUBLE_UNALIGNED, minOffset)), max.get(_JAVA_DOUBLE_UNALIGNED, maxOffset)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.min(Math.max(_selfy, _miny), _maxy));
        return dest;
    }

    public static double compAdd_unsafe(java.lang.foreign.MemorySegment src, long srcOffset) {
        long _srcBase = src.address() + srcOffset;
        return Double2OpsKernelsAddress.compAdd_unsafe(_srcBase);
    }

    public static double compAdd_api(java.lang.foreign.MemorySegment src, long srcOffset) {
        return src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset) + src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
    }

    public static double compMax_unsafe(java.lang.foreign.MemorySegment src, long srcOffset) {
        long _srcBase = src.address() + srcOffset;
        return Double2OpsKernelsAddress.compMax_unsafe(_srcBase);
    }

    public static double compMax_api(java.lang.foreign.MemorySegment src, long srcOffset) {
        return Math.max(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset), src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L));
    }

    public static double compMin_unsafe(java.lang.foreign.MemorySegment src, long srcOffset) {
        long _srcBase = src.address() + srcOffset;
        return Double2OpsKernelsAddress.compMin_unsafe(_srcBase);
    }

    public static double compMin_api(java.lang.foreign.MemorySegment src, long srcOffset) {
        return Math.min(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset), src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L));
    }

    public static double compMul_unsafe(java.lang.foreign.MemorySegment src, long srcOffset) {
        long _srcBase = src.address() + srcOffset;
        return Double2OpsKernelsAddress.compMul_unsafe(_srcBase);
    }

    public static double compMul_api(java.lang.foreign.MemorySegment src, long srcOffset) {
        return src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset) * src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
    }

    public static java.lang.foreign.MemorySegment copySign_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double sign) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.copySign_unsafe(_destBase, _srcBase, sign);
        return dest;
    }

    public static java.lang.foreign.MemorySegment copySign_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double sign) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.copySign(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset), sign));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.copySign(_selfy, sign));
        return dest;
    }

    public static java.lang.foreign.MemorySegment copySign_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double signX, double signY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.copySign_unsafe(_destBase, _srcBase, signX, signY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment copySign_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double signX, double signY) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.copySign(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset), signX));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.copySign(_selfy, signY));
        return dest;
    }

    public static java.lang.foreign.MemorySegment copySign_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment sign, long signOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _signBase = sign.address() + signOffset;
        Double2OpsKernelsAddress.copySign_unsafe(_destBase, _srcBase, _signBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment copySign_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment sign, long signOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _signy = sign.get(_JAVA_DOUBLE_UNALIGNED, signOffset + 8L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.copySign(src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), sign.get(_JAVA_DOUBLE_UNALIGNED, signOffset)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.copySign(_selfy, _signy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment cos_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.cos_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment cos_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.cos(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.cos(_selfy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment cosh_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.cosh_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment cosh_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.cosh(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.cosh(_selfy));
        return dest;
    }

    public static double cross_unsafe(java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        long _srcBase = src.address() + srcOffset;
        return Double2OpsKernelsAddress.cross_unsafe(_srcBase, otherX, otherY);
    }

    public static double cross_api(java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t1 = -(otherX * _selfy);
            return java.lang.Math.fma(otherY, src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset), _t1) - java.lang.Math.fma(otherX, _selfy, _t1);
        } else {
            return otherY * src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset) - otherX * src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        }
    }

    public static double cross_unsafe(java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        long _srcBase = src.address() + srcOffset;
        long _otherBase = other.address() + otherOffset;
        return Double2OpsKernelsAddress.cross_unsafe(_srcBase, _otherBase);
    }

    public static double cross_api(java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _otherx = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset);
            double _t1 = -(_otherx * _selfy);
            return java.lang.Math.fma(other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 8L), src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), _t1) - java.lang.Math.fma(_otherx, _selfy, _t1);
        } else {
            return other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 8L) * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) - other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset) * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        }
    }

    public static java.lang.foreign.MemorySegment degrees_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.degrees_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment degrees_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.toDegrees(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.toDegrees(_selfy));
        return dest;
    }

    public static double distance_unsafe(java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        long _srcBase = src.address() + srcOffset;
        return Double2OpsKernelsAddress.distance_unsafe(_srcBase, otherX, otherY);
    }

    public static double distance_api(java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _t0 = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset) - otherX;
            double _t1 = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L) - otherY;
            return java.lang.Math.sqrt(java.lang.Math.fma(_t0, _t0, _t1 * _t1));
        } else {
            double _t0 = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset) - otherX;
            double _t1 = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L) - otherY;
            return java.lang.Math.sqrt(_t0 * _t0 + _t1 * _t1);
        }
    }

    public static double distance_unsafe(java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        long _srcBase = src.address() + srcOffset;
        long _otherBase = other.address() + otherOffset;
        return Double2OpsKernelsAddress.distance_unsafe(_srcBase, _otherBase);
    }

    public static double distance_api(java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _t0 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) - other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset);
            double _t1 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L) - other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
            return java.lang.Math.sqrt(java.lang.Math.fma(_t0, _t0, _t1 * _t1));
        } else {
            double _t0 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) - other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset);
            double _t1 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L) - other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
            return java.lang.Math.sqrt(_t0 * _t0 + _t1 * _t1);
        }
    }

    public static double distanceSquared_unsafe(java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        long _srcBase = src.address() + srcOffset;
        return Double2OpsKernelsAddress.distanceSquared_unsafe(_srcBase, otherX, otherY);
    }

    public static double distanceSquared_api(java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _t0 = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset) - otherX;
            double _t1 = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L) - otherY;
            return java.lang.Math.fma(_t0, _t0, _t1 * _t1);
        } else {
            double _t0 = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset) - otherX;
            double _t1 = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L) - otherY;
            return _t0 * _t0 + _t1 * _t1;
        }
    }

    public static double distanceSquared_unsafe(java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        long _srcBase = src.address() + srcOffset;
        long _otherBase = other.address() + otherOffset;
        return Double2OpsKernelsAddress.distanceSquared_unsafe(_srcBase, _otherBase);
    }

    public static double distanceSquared_api(java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _t0 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) - other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset);
            double _t1 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L) - other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
            return java.lang.Math.fma(_t0, _t0, _t1 * _t1);
        } else {
            double _t0 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) - other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset);
            double _t1 = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L) - other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
            return _t0 * _t0 + _t1 * _t1;
        }
    }

    public static double dot_unsafe(java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        long _srcBase = src.address() + srcOffset;
        return Double2OpsKernelsAddress.dot_unsafe(_srcBase, otherX, otherY);
    }

    public static double dot_api(java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            return java.lang.Math.fma(otherX, src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset), otherY * src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L));
        } else {
            return otherX * src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset) + otherY * src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        }
    }

    public static double dot_unsafe(java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        long _srcBase = src.address() + srcOffset;
        long _otherBase = other.address() + otherOffset;
        return Double2OpsKernelsAddress.dot_unsafe(_srcBase, _otherBase);
    }

    public static double dot_api(java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            return java.lang.Math.fma(other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset), src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 8L) * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L));
        } else {
            return other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset) * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) + other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 8L) * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        }
    }

    public static java.lang.foreign.MemorySegment exp_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.exp_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment exp_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.exp(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.exp(_selfy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment exp2_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.exp2_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment exp2_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.pow(2.0, src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.pow(2.0, _selfy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment expm1_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.expm1_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment expm1_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.expm1(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.expm1(_selfy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment faceforward_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double IX, double IY, double NrefX, double NrefY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.faceforward_unsafe(_destBase, _srcBase, IX, IY, NrefX, NrefY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment faceforward_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double IX, double IY, double NrefX, double NrefY) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t2 = java.lang.Math.fma(IX, NrefX, IY * NrefY) < 0.0 ? 1.0 : -1.0;
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) * _t2);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _selfy * _t2);
            return dest;
        } else {
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t2 = IX * NrefX + IY * NrefY < 0.0 ? 1.0 : -1.0;
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) * _t2);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _selfy * _t2);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment faceforward_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment I, long IOffset, java.lang.foreign.MemorySegment Nref, long NrefOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _IBase = I.address() + IOffset;
        long _NrefBase = Nref.address() + NrefOffset;
        Double2OpsKernelsAddress.faceforward_unsafe(_destBase, _srcBase, _IBase, _NrefBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment faceforward_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment I, long IOffset, java.lang.foreign.MemorySegment Nref, long NrefOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return faceforward_api_mulAdd(dest, destOffset, src, srcOffset, I, IOffset, Nref, NrefOffset);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _t2 = java.lang.Math.fma(I.get(_JAVA_DOUBLE_UNALIGNED, IOffset), Nref.get(_JAVA_DOUBLE_UNALIGNED, NrefOffset), I.get(_JAVA_DOUBLE_UNALIGNED, IOffset + 8L) * Nref.get(_JAVA_DOUBLE_UNALIGNED, NrefOffset + 8L)) < 0.0 ? 1.0 : -1.0;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) * _t2);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _selfy * _t2);
        return dest;
    }

    /** {@code faceforward_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment faceforward_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment I, long IOffset, java.lang.foreign.MemorySegment Nref, long NrefOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _t2 = I.get(_JAVA_DOUBLE_UNALIGNED, IOffset) * Nref.get(_JAVA_DOUBLE_UNALIGNED, NrefOffset) + I.get(_JAVA_DOUBLE_UNALIGNED, IOffset + 8L) * Nref.get(_JAVA_DOUBLE_UNALIGNED, NrefOffset + 8L) < 0.0 ? 1.0 : -1.0;
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) * _t2);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _selfy * _t2);
        return dest;
    }

    public static java.lang.foreign.MemorySegment floor_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.floor_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment floor_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.floor(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.floor(_selfy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment fract_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.fract_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment fract_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.min(_selfx - Math.floor(_selfx), 0.9999999999999999));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.min(_selfy - Math.floor(_selfy), 0.9999999999999999));
        return dest;
    }

    public static java.lang.foreign.MemorySegment hypot_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double y) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.hypot_unsafe(_destBase, _srcBase, y);
        return dest;
    }

    public static java.lang.foreign.MemorySegment hypot_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double y) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.hypot(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset), y));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.hypot(_selfy, y));
        return dest;
    }

    public static java.lang.foreign.MemorySegment hypot_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double yX, double yY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.hypot_unsafe(_destBase, _srcBase, yX, yY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment hypot_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double yX, double yY) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.hypot(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset), yX));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.hypot(_selfy, yY));
        return dest;
    }

    public static java.lang.foreign.MemorySegment hypot_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment y, long yOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _yBase = y.address() + yOffset;
        Double2OpsKernelsAddress.hypot_unsafe(_destBase, _srcBase, _yBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment hypot_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment y, long yOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _yy = y.get(_JAVA_DOUBLE_UNALIGNED, yOffset + 8L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.hypot(src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), y.get(_JAVA_DOUBLE_UNALIGNED, yOffset)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.hypot(_selfy, _yy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment inverse_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.inverse_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment inverse_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, 1.0 / src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 1.0 / _selfy);
        return dest;
    }

    public static java.lang.foreign.MemorySegment inverseSqrt_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.inverseSqrt_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment inverseSqrt_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, 1.0 / java.lang.Math.sqrt(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 1.0 / java.lang.Math.sqrt(_selfy));
        return dest;
    }

    public static double length_unsafe(java.lang.foreign.MemorySegment src, long srcOffset) {
        long _srcBase = src.address() + srcOffset;
        return Double2OpsKernelsAddress.length_unsafe(_srcBase);
    }

    public static double length_api(java.lang.foreign.MemorySegment src, long srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            return java.lang.Math.sqrt(java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy));
        } else {
            double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            return java.lang.Math.sqrt(_selfx * _selfx + _selfy * _selfy);
        }
    }

    public static double lengthSquared_unsafe(java.lang.foreign.MemorySegment src, long srcOffset) {
        long _srcBase = src.address() + srcOffset;
        return Double2OpsKernelsAddress.lengthSquared_unsafe(_srcBase);
    }

    public static double lengthSquared_api(java.lang.foreign.MemorySegment src, long srcOffset) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            return java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy);
        } else {
            double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            return _selfx * _selfx + _selfy * _selfy;
        }
    }

    public static java.lang.foreign.MemorySegment log_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.log_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment log_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.log(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.log(_selfy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment log10_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.log10_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment log10_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.log10(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.log10(_selfy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment log1p_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.log1p_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment log1p_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.log1p(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.log1p(_selfy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment log2_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.log2_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment log2_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.log2(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.log2(_selfy));
        return dest;
    }

    public static double manhattanDistance_unsafe(java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        long _srcBase = src.address() + srcOffset;
        return Double2OpsKernelsAddress.manhattanDistance_unsafe(_srcBase, otherX, otherY);
    }

    public static double manhattanDistance_api(java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        return java.lang.Math.abs(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset) - otherX) + java.lang.Math.abs(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L) - otherY);
    }

    public static double manhattanDistance_unsafe(java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        long _srcBase = src.address() + srcOffset;
        long _otherBase = other.address() + otherOffset;
        return Double2OpsKernelsAddress.manhattanDistance_unsafe(_srcBase, _otherBase);
    }

    public static double manhattanDistance_api(java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        return java.lang.Math.abs(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset) - other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset)) + java.lang.Math.abs(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L) - other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset + 8L));
    }

    public static double manhattanLength_unsafe(java.lang.foreign.MemorySegment src, long srcOffset) {
        long _srcBase = src.address() + srcOffset;
        return Double2OpsKernelsAddress.manhattanLength_unsafe(_srcBase);
    }

    public static double manhattanLength_api(java.lang.foreign.MemorySegment src, long srcOffset) {
        return java.lang.Math.abs(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)) + java.lang.Math.abs(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L));
    }

    public static java.lang.foreign.MemorySegment max_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double scalar) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.max_unsafe(_destBase, _srcBase, scalar);
        return dest;
    }

    public static java.lang.foreign.MemorySegment max_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double scalar) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.max(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset), scalar));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.max(_selfy, scalar));
        return dest;
    }

    public static java.lang.foreign.MemorySegment max_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.max_unsafe(_destBase, _srcBase, otherX, otherY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment max_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.max(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset), otherX));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.max(_selfy, otherY));
        return dest;
    }

    public static java.lang.foreign.MemorySegment max_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _otherBase = other.address() + otherOffset;
        Double2OpsKernelsAddress.max_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment max_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _othery = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.max(src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.max(_selfy, _othery));
        return dest;
    }

    public static java.lang.foreign.MemorySegment min_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double scalar) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.min_unsafe(_destBase, _srcBase, scalar);
        return dest;
    }

    public static java.lang.foreign.MemorySegment min_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double scalar) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.min(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset), scalar));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.min(_selfy, scalar));
        return dest;
    }

    public static java.lang.foreign.MemorySegment min_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.min_unsafe(_destBase, _srcBase, otherX, otherY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment min_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.min(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset), otherX));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.min(_selfy, otherY));
        return dest;
    }

    public static java.lang.foreign.MemorySegment min_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _otherBase = other.address() + otherOffset;
        Double2OpsKernelsAddress.min_unsafe(_destBase, _srcBase, _otherBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment min_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _othery = other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.min(src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), other.get(_JAVA_DOUBLE_UNALIGNED, otherOffset)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.min(_selfy, _othery));
        return dest;
    }

    public static java.lang.foreign.MemorySegment mod_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double y) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.mod_unsafe(_destBase, _srcBase, y);
        return dest;
    }

    public static java.lang.foreign.MemorySegment mod_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double y) {
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, flooredMod(_selfx, y));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, flooredMod(_selfy, y));
        return dest;
    }

    public static java.lang.foreign.MemorySegment mod_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double yX, double yY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.mod_unsafe(_destBase, _srcBase, yX, yY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment mod_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double yX, double yY) {
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, flooredMod(_selfx, yX));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, flooredMod(_selfy, yY));
        return dest;
    }

    public static java.lang.foreign.MemorySegment mod_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment y, long yOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _yBase = y.address() + yOffset;
        Double2OpsKernelsAddress.mod_unsafe(_destBase, _srcBase, _yBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment mod_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment y, long yOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _yx = y.get(_JAVA_DOUBLE_UNALIGNED, yOffset);
        double _yy = y.get(_JAVA_DOUBLE_UNALIGNED, yOffset + 8L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, flooredMod(_selfx, _yx));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, flooredMod(_selfy, _yy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment nextDown_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.nextDown_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment nextDown_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.nextDown(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.nextDown(_selfy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment nextUp_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.nextUp_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment nextUp_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.nextUp(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.nextUp(_selfy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment normalize_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.normalize_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment normalize_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t1 = java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy);
            double _t2 = 1.0 / java.lang.Math.sqrt(_t1);
            if (_t1 != 0.0) {
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _selfx * _t2);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _selfy * _t2);
            } else {
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 0.0);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
            }
            return dest;
        } else {
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t1 = _selfx * _selfx + _selfy * _selfy;
            double _t2 = 1.0 / java.lang.Math.sqrt(_t1);
            if (_t1 != 0.0) {
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _selfx * _t2);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _selfy * _t2);
            } else {
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 0.0);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
            }
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment normalizeMul_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double length) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.normalizeMul_unsafe(_destBase, _srcBase, length);
        return dest;
    }

    public static java.lang.foreign.MemorySegment normalizeMul_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double length) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t1 = java.lang.Math.fma(_selfx, _selfx, _selfy * _selfy);
            double _t3 = length / java.lang.Math.sqrt(_t1);
            if (_t1 != 0.0) {
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _selfx * _t3);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _selfy * _t3);
            } else {
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 0.0);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
            }
            return dest;
        } else {
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t1 = _selfx * _selfx + _selfy * _selfy;
            double _t3 = length / java.lang.Math.sqrt(_t1);
            if (_t1 != 0.0) {
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _selfx * _t3);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _selfy * _t3);
            } else {
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 0.0);
                dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
            }
            return dest;
        }
    }

    public static double orientedAngle_unsafe(java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        long _srcBase = src.address() + srcOffset;
        return Double2OpsKernelsAddress.orientedAngle_unsafe(_srcBase, otherX, otherY);
    }

    public static double orientedAngle_api(java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return orientedAngle_api_mulAdd(src, srcOffset, otherX, otherY);
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _t1 = otherY * _selfy;
        double _t2 = -(otherX * _selfy);
        double _ct0 = java.lang.Math.fma(otherY, _selfx, _t2) - java.lang.Math.fma(otherX, _selfy, _t2);
        if (!(java.lang.Math.abs(_ct0) > 2.2250738585072014E-308 && java.lang.Math.abs(_ct0) < Double.POSITIVE_INFINITY)) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative()) return Double2OpsKernelsSegment.orientedAngle_degenerate_unsafe(src, srcOffset, otherX, otherY);
            return Double2OpsKernelsSegment.orientedAngle_degenerate_api(src, srcOffset, otherX, otherY);
        }
        double _ct1 = java.lang.Math.fma(otherX, _selfx, _t1) + java.lang.Math.fma(otherY, _selfy, -_t1);
        if (!(java.lang.Math.abs(_ct1) < Double.POSITIVE_INFINITY)) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative()) return Double2OpsKernelsSegment.orientedAngle_degenerate_unsafe(src, srcOffset, otherX, otherY);
            return Double2OpsKernelsSegment.orientedAngle_degenerate_api(src, srcOffset, otherX, otherY);
        }
        return Math.atan2(_ct0, _ct1);
    }

    /** {@code orientedAngle_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double orientedAngle_api_mulAdd(java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _ct0 = otherY * _selfx - otherX * _selfy;
        if (!(java.lang.Math.abs(_ct0) > 2.2250738585072014E-308 && java.lang.Math.abs(_ct0) < Double.POSITIVE_INFINITY)) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative()) return Double2OpsKernelsSegment.orientedAngle_degenerate_unsafe(src, srcOffset, otherX, otherY);
            return Double2OpsKernelsSegment.orientedAngle_degenerate_api(src, srcOffset, otherX, otherY);
        }
        double _ct1 = otherX * _selfx + otherY * _selfy;
        if (!(java.lang.Math.abs(_ct1) < Double.POSITIVE_INFINITY)) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative()) return Double2OpsKernelsSegment.orientedAngle_degenerate_unsafe(src, srcOffset, otherX, otherY);
            return Double2OpsKernelsSegment.orientedAngle_degenerate_api(src, srcOffset, otherX, otherY);
        }
        return Math.atan2(_ct0, _ct1);
    }

    public static double orientedAngle_degenerate(java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative()) return Double2OpsKernelsSegment.orientedAngle_degenerate_unsafe(src, srcOffset, otherX, otherY);
        return Double2OpsKernelsSegment.orientedAngle_degenerate_api(src, srcOffset, otherX, otherY);
    }

    public static double orientedAngle_degenerate_unsafe(java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        long _srcBase = src.address() + srcOffset;
        return Double2OpsKernelsAddress.orientedAngle_degenerate_unsafe(_srcBase, otherX, otherY);
    }

    public static double orientedAngle_degenerate_api(java.lang.foreign.MemorySegment src, long srcOffset, double otherX, double otherY) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t0 = unitScale(otherX, otherY, otherX);
            double _t1 = unitScale(_selfx, _selfy, _selfx);
            double _t6 = otherY * _t0;
            double _t7 = _selfx * _t1;
            double _t8 = otherX * _t0;
            double _t9 = _selfy * _t1;
            double _t11 = _t6 * _t9;
            double _t12 = -(_t8 * _t9);
            double _t18 = java.lang.Math.fma(_t6, _t7, _t12) - java.lang.Math.fma(_t8, _t9, _t12);
            double _t20 = Math.atan2(java.lang.Math.abs(_t18), java.lang.Math.fma(_t8, _t7, _t11) + java.lang.Math.fma(_t6, _t9, -_t11));
            return _t18 < 0.0 ? -_t20 : _t20;
        } else {
            double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t0 = unitScale(otherX, otherY, otherX);
            double _t1 = unitScale(_selfx, _selfy, _selfx);
            double _t6 = otherY * _t0;
            double _t7 = _selfx * _t1;
            double _t8 = otherX * _t0;
            double _t9 = _selfy * _t1;
            double _t18 = _t6 * _t7 - _t8 * _t9;
            double _t20 = Math.atan2(java.lang.Math.abs(_t18), _t8 * _t7 + _t6 * _t9);
            return _t18 < 0.0 ? -_t20 : _t20;
        }
    }

    public static double orientedAngle_unsafe(java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        long _srcBase = src.address() + srcOffset;
        long _otherBase = other.address() + otherOffset;
        return Double2OpsKernelsAddress.orientedAngle_unsafe(_srcBase, _otherBase);
    }

    public static double orientedAngle_api(java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return orientedAngle_api_mulAdd(src, srcOffset, other, otherOffset);
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _otherx = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset);
        double _othery = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        double _t1 = _othery * _selfy;
        double _t2 = -(_otherx * _selfy);
        double _ct0 = java.lang.Math.fma(_othery, _selfx, _t2) - java.lang.Math.fma(_otherx, _selfy, _t2);
        if (!(java.lang.Math.abs(_ct0) > 2.2250738585072014E-308 && java.lang.Math.abs(_ct0) < Double.POSITIVE_INFINITY)) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative() && other.isNative()) return Double2OpsKernelsSegment.orientedAngle_degenerate_unsafe(src, srcOffset, other, otherOffset);
            return Double2OpsKernelsSegment.orientedAngle_degenerate_api(src, srcOffset, other, otherOffset);
        }
        double _ct1 = java.lang.Math.fma(_otherx, _selfx, _t1) + java.lang.Math.fma(_othery, _selfy, -_t1);
        if (!(java.lang.Math.abs(_ct1) < Double.POSITIVE_INFINITY)) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative() && other.isNative()) return Double2OpsKernelsSegment.orientedAngle_degenerate_unsafe(src, srcOffset, other, otherOffset);
            return Double2OpsKernelsSegment.orientedAngle_degenerate_api(src, srcOffset, other, otherOffset);
        }
        return Math.atan2(_ct0, _ct1);
    }

    /** {@code orientedAngle_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double orientedAngle_api_mulAdd(java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _otherx = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset);
        double _othery = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        double _ct0 = _othery * _selfx - _otherx * _selfy;
        if (!(java.lang.Math.abs(_ct0) > 2.2250738585072014E-308 && java.lang.Math.abs(_ct0) < Double.POSITIVE_INFINITY)) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative() && other.isNative()) return Double2OpsKernelsSegment.orientedAngle_degenerate_unsafe(src, srcOffset, other, otherOffset);
            return Double2OpsKernelsSegment.orientedAngle_degenerate_api(src, srcOffset, other, otherOffset);
        }
        double _ct1 = _otherx * _selfx + _othery * _selfy;
        if (!(java.lang.Math.abs(_ct1) < Double.POSITIVE_INFINITY)) {
            if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative() && other.isNative()) return Double2OpsKernelsSegment.orientedAngle_degenerate_unsafe(src, srcOffset, other, otherOffset);
            return Double2OpsKernelsSegment.orientedAngle_degenerate_api(src, srcOffset, other, otherOffset);
        }
        return Math.atan2(_ct0, _ct1);
    }

    public static double orientedAngle_degenerate(java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        if (Joml.storeLoadBackend() == StoreLoadBackend.UNSAFE && src.isNative() && other.isNative()) return Double2OpsKernelsSegment.orientedAngle_degenerate_unsafe(src, srcOffset, other, otherOffset);
        return Double2OpsKernelsSegment.orientedAngle_degenerate_api(src, srcOffset, other, otherOffset);
    }

    public static double orientedAngle_degenerate_unsafe(java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        long _srcBase = src.address() + srcOffset;
        long _otherBase = other.address() + otherOffset;
        return Double2OpsKernelsAddress.orientedAngle_degenerate_unsafe(_srcBase, _otherBase);
    }

    public static double orientedAngle_degenerate_api(java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return orientedAngle_degenerate_api_mulAdd(src, srcOffset, other, otherOffset);
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _otherx = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset);
        double _othery = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        double _t0 = unitScale(_otherx, _othery, _otherx);
        double _t1 = unitScale(_selfx, _selfy, _selfx);
        double _t6 = _othery * _t0;
        double _t7 = _selfx * _t1;
        double _t8 = _otherx * _t0;
        double _t9 = _selfy * _t1;
        double _t11 = _t6 * _t9;
        double _t12 = -(_t8 * _t9);
        double _t18 = java.lang.Math.fma(_t6, _t7, _t12) - java.lang.Math.fma(_t8, _t9, _t12);
        double _t20 = Math.atan2(java.lang.Math.abs(_t18), java.lang.Math.fma(_t8, _t7, _t11) + java.lang.Math.fma(_t6, _t9, -_t11));
        return _t18 < 0.0 ? -_t20 : _t20;
    }

    /** {@code orientedAngle_degenerate_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static double orientedAngle_degenerate_api_mulAdd(java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment other, long otherOffset) {
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _otherx = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset);
        double _othery = other.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, otherOffset + 8L);
        double _t0 = unitScale(_otherx, _othery, _otherx);
        double _t1 = unitScale(_selfx, _selfy, _selfx);
        double _t6 = _othery * _t0;
        double _t7 = _selfx * _t1;
        double _t8 = _otherx * _t0;
        double _t9 = _selfy * _t1;
        double _t18 = _t6 * _t7 - _t8 * _t9;
        double _t20 = Math.atan2(java.lang.Math.abs(_t18), _t8 * _t7 + _t6 * _t9);
        return _t18 < 0.0 ? -_t20 : _t20;
    }

    public static java.lang.foreign.MemorySegment outerProduct_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double rowX, double rowY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.outerProduct_unsafe(_destBase, _srcBase, rowX, rowY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment outerProduct_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double rowX, double rowY) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, rowX * _selfx);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, rowX * _selfy);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, rowY * _selfx);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, rowY * _selfy);
        return dest;
    }

    public static java.lang.foreign.MemorySegment outerProduct_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment row, long rowOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _rowBase = row.address() + rowOffset;
        Double2OpsKernelsAddress.outerProduct_unsafe(_destBase, _srcBase, _rowBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment outerProduct_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment row, long rowOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _rowx = row.get(_JAVA_DOUBLE_UNALIGNED, rowOffset);
        double _rowy = row.get(_JAVA_DOUBLE_UNALIGNED, rowOffset + 8L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _rowx * _selfx);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _rowx * _selfy);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 16L, _rowy * _selfx);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 24L, _rowy * _selfy);
        return dest;
    }

    public static java.lang.foreign.MemorySegment pow_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double exponent) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.pow_unsafe(_destBase, _srcBase, exponent);
        return dest;
    }

    public static java.lang.foreign.MemorySegment pow_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double exponent) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.pow(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset), exponent));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.pow(_selfy, exponent));
        return dest;
    }

    public static java.lang.foreign.MemorySegment pow_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double exponentX, double exponentY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.pow_unsafe(_destBase, _srcBase, exponentX, exponentY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment pow_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double exponentX, double exponentY) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.pow(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset), exponentX));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.pow(_selfy, exponentY));
        return dest;
    }

    public static java.lang.foreign.MemorySegment pow_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment exponent, long exponentOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _exponentBase = exponent.address() + exponentOffset;
        Double2OpsKernelsAddress.pow_unsafe(_destBase, _srcBase, _exponentBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment pow_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment exponent, long exponentOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _exponenty = exponent.get(_JAVA_DOUBLE_UNALIGNED, exponentOffset + 8L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, Math.pow(src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), exponent.get(_JAVA_DOUBLE_UNALIGNED, exponentOffset)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.pow(_selfy, _exponenty));
        return dest;
    }

    public static java.lang.foreign.MemorySegment project_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double ontoX, double ontoY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.project_unsafe(_destBase, _srcBase, ontoX, ontoY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment project_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double ontoX, double ontoY) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _t5 = java.lang.Math.fma(ontoX, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), ontoY * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L)) / java.lang.Math.fma(ontoX, ontoX, ontoY * ontoY);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, ontoX * _t5);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, ontoY * _t5);
            return dest;
        } else {
            double _t5 = (ontoX * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) + ontoY * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L)) / (ontoX * ontoX + ontoY * ontoY);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, ontoX * _t5);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, ontoY * _t5);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment project_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment onto, long ontoOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _ontoBase = onto.address() + ontoOffset;
        Double2OpsKernelsAddress.project_unsafe(_destBase, _srcBase, _ontoBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment project_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment onto, long ontoOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _ontox = onto.get(_JAVA_DOUBLE_UNALIGNED, ontoOffset);
            double _ontoy = onto.get(_JAVA_DOUBLE_UNALIGNED, ontoOffset + 8L);
            double _t5 = java.lang.Math.fma(_ontox, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset), _ontoy * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L)) / java.lang.Math.fma(_ontox, _ontox, _ontoy * _ontoy);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _ontox * _t5);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _ontoy * _t5);
            return dest;
        } else {
            double _ontox = onto.get(_JAVA_DOUBLE_UNALIGNED, ontoOffset);
            double _ontoy = onto.get(_JAVA_DOUBLE_UNALIGNED, ontoOffset + 8L);
            double _t5 = (_ontox * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) + _ontoy * src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L)) / (_ontox * _ontox + _ontoy * _ontoy);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _ontox * _t5);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _ontoy * _t5);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment projectOnPlane_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double normalX, double normalY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.projectOnPlane_unsafe(_destBase, _srcBase, normalX, normalY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment projectOnPlane_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double normalX, double normalY) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t1 = java.lang.Math.fma(normalX, _selfx, normalY * _selfy);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(-normalX, _t1, _selfx));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(-normalY, _t1, _selfy));
            return dest;
        } else {
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t1 = normalX * _selfx + normalY * _selfy;
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _selfx - normalX * _t1);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _selfy - normalY * _t1);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment projectOnPlane_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment normal, long normalOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _normalBase = normal.address() + normalOffset;
        Double2OpsKernelsAddress.projectOnPlane_unsafe(_destBase, _srcBase, _normalBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment projectOnPlane_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment normal, long normalOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _normalx = normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset);
            double _normaly = normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset + 8L);
            double _t1 = java.lang.Math.fma(_normalx, _selfx, _normaly * _selfy);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(-_normalx, _t1, _selfx));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(-_normaly, _t1, _selfy));
            return dest;
        } else {
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _normalx = normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset);
            double _normaly = normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset + 8L);
            double _t1 = _normalx * _selfx + _normaly * _selfy;
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _selfx - _normalx * _t1);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _selfy - _normaly * _t1);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment radians_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.radians_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment radians_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.toRadians(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.toRadians(_selfy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment reflect_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double normalX, double normalY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.reflect_unsafe(_destBase, _srcBase, normalX, normalY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment reflect_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double normalX, double normalY) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t2 = 2.0 * java.lang.Math.fma(normalX, _selfx, normalY * _selfy);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(-normalX, _t2, _selfx));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(-normalY, _t2, _selfy));
            return dest;
        } else {
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t2 = 2.0 * (normalX * _selfx + normalY * _selfy);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _selfx - normalX * _t2);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _selfy - normalY * _t2);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment reflect_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment normal, long normalOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _normalBase = normal.address() + normalOffset;
        Double2OpsKernelsAddress.reflect_unsafe(_destBase, _srcBase, _normalBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment reflect_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment normal, long normalOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _normalx = normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset);
            double _normaly = normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset + 8L);
            double _t2 = 2.0 * java.lang.Math.fma(_normalx, _selfx, _normaly * _selfy);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(-_normalx, _t2, _selfx));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(-_normaly, _t2, _selfy));
            return dest;
        } else {
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _normalx = normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset);
            double _normaly = normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset + 8L);
            double _t2 = 2.0 * (_normalx * _selfx + _normaly * _selfy);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _selfx - _normalx * _t2);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _selfy - _normaly * _t2);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment refract_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double normalX, double normalY, double eta) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.refract_unsafe(_destBase, _srcBase, normalX, normalY, eta);
        return dest;
    }

    public static java.lang.foreign.MemorySegment refract_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double normalX, double normalY, double eta) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return refract_api_mulAdd(dest, destOffset, src, srcOffset, normalX, normalY, eta);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _t2 = java.lang.Math.fma(normalX, _selfx, normalY * _selfy);
        double _t5 = java.lang.Math.fma(java.lang.Math.fma(_t2, _t2, -1.0), eta * eta, 1.0);
        double _t7 = java.lang.Math.fma(eta, _t2, java.lang.Math.sqrt(_t5));
        if (_t5 >= 0.0) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(eta, _selfx, -(normalX * _t7)));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(eta, _selfy, -(normalY * _t7)));
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
        }
        return dest;
    }

    /** {@code refract_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment refract_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double normalX, double normalY, double eta) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _t2 = normalX * _selfx + normalY * _selfy;
        double _t5 = (_t2 * _t2 - 1.0) * (eta * eta) + 1.0;
        double _t7 = eta * _t2 + java.lang.Math.sqrt(_t5);
        if (_t5 >= 0.0) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, eta * _selfx - normalX * _t7);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, eta * _selfy - normalY * _t7);
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment refract_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment normal, long normalOffset, double eta) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _normalBase = normal.address() + normalOffset;
        Double2OpsKernelsAddress.refract_unsafe(_destBase, _srcBase, _normalBase, eta);
        return dest;
    }

    public static java.lang.foreign.MemorySegment refract_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment normal, long normalOffset, double eta) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return refract_api_mulAdd(dest, destOffset, src, srcOffset, normal, normalOffset, eta);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _normalx = normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset);
        double _normaly = normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset + 8L);
        double _t2 = java.lang.Math.fma(_normalx, _selfx, _normaly * _selfy);
        double _t5 = java.lang.Math.fma(java.lang.Math.fma(_t2, _t2, -1.0), eta * eta, 1.0);
        double _t7 = java.lang.Math.fma(eta, _t2, java.lang.Math.sqrt(_t5));
        if (_t5 >= 0.0) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(eta, _selfx, -(_normalx * _t7)));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(eta, _selfy, -(_normaly * _t7)));
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
        }
        return dest;
    }

    /** {@code refract_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment refract_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment normal, long normalOffset, double eta) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _normalx = normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset);
        double _normaly = normal.get(_JAVA_DOUBLE_UNALIGNED, normalOffset + 8L);
        double _t2 = _normalx * _selfx + _normaly * _selfy;
        double _t5 = (_t2 * _t2 - 1.0) * (eta * eta) + 1.0;
        double _t7 = eta * _t2 + java.lang.Math.sqrt(_t5);
        if (_t5 >= 0.0) {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, eta * _selfx - _normalx * _t7);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, eta * _selfy - _normaly * _t7);
        } else {
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, 0.0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, 0.0);
        }
        return dest;
    }

    public static java.lang.foreign.MemorySegment round_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.round_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment round_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.rint(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.rint(_selfy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment sign_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.sign_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment sign_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.signum(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.signum(_selfy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment sin_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.sin_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment sin_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.sin(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.sin(_selfy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment sinh_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.sinh_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment sinh_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.sinh(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.sinh(_selfy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment smoothstep_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double edge0, double edge1) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.smoothstep_unsafe(_destBase, _srcBase, edge0, edge1);
        return dest;
    }

    public static java.lang.foreign.MemorySegment smoothstep_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double edge0, double edge1) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _t0_inv = 1.0 / (edge1 - edge0);
            double _t7 = Math.max(0.0, Math.min(1.0, (src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) - edge0) * _t0_inv));
            double _t8 = Math.max(0.0, Math.min(1.0, (src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L) - edge0) * _t0_inv));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(-2.0, _t7, 3.0) * _t7 * _t7);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(-2.0, _t8, 3.0) * _t8 * _t8);
            return dest;
        } else {
            double _t0_inv = 1.0 / (edge1 - edge0);
            double _t7 = Math.max(0.0, Math.min(1.0, (src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) - edge0) * _t0_inv));
            double _t8 = Math.max(0.0, Math.min(1.0, (src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L) - edge0) * _t0_inv));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, (3.0 - 2.0 * _t7) * _t7 * _t7);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (3.0 - 2.0 * _t8) * _t8 * _t8);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment smoothstep_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double edge0X, double edge0Y, double edge1X, double edge1Y) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.smoothstep_unsafe(_destBase, _srcBase, edge0X, edge0Y, edge1X, edge1Y);
        return dest;
    }

    public static java.lang.foreign.MemorySegment smoothstep_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double edge0X, double edge0Y, double edge1X, double edge1Y) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _t8 = Math.max(0.0, Math.min(1.0, (src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) - edge0X) / (edge1X - edge0X)));
            double _t9 = Math.max(0.0, Math.min(1.0, (src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L) - edge0Y) / (edge1Y - edge0Y)));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(-2.0, _t8, 3.0) * _t8 * _t8);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(-2.0, _t9, 3.0) * _t9 * _t9);
            return dest;
        } else {
            double _t8 = Math.max(0.0, Math.min(1.0, (src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) - edge0X) / (edge1X - edge0X)));
            double _t9 = Math.max(0.0, Math.min(1.0, (src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L) - edge0Y) / (edge1Y - edge0Y)));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, (3.0 - 2.0 * _t8) * _t8 * _t8);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (3.0 - 2.0 * _t9) * _t9 * _t9);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment smoothstep_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment edge0, long edge0Offset, java.lang.foreign.MemorySegment edge1, long edge1Offset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _edge0Base = edge0.address() + edge0Offset;
        long _edge1Base = edge1.address() + edge1Offset;
        Double2OpsKernelsAddress.smoothstep_unsafe(_destBase, _srcBase, _edge0Base, _edge1Base);
        return dest;
    }

    public static java.lang.foreign.MemorySegment smoothstep_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment edge0, long edge0Offset, java.lang.foreign.MemorySegment edge1, long edge1Offset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return smoothstep_api_mulAdd(dest, destOffset, src, srcOffset, edge0, edge0Offset, edge1, edge1Offset);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _edge0x = edge0.get(_JAVA_DOUBLE_UNALIGNED, edge0Offset);
        double _edge0y = edge0.get(_JAVA_DOUBLE_UNALIGNED, edge0Offset + 8L);
        double _t8 = Math.max(0.0, Math.min(1.0, (src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) - _edge0x) / (edge1.get(_JAVA_DOUBLE_UNALIGNED, edge1Offset) - _edge0x)));
        double _t9 = Math.max(0.0, Math.min(1.0, (src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L) - _edge0y) / (edge1.get(_JAVA_DOUBLE_UNALIGNED, edge1Offset + 8L) - _edge0y)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(-2.0, _t8, 3.0) * _t8 * _t8);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(-2.0, _t9, 3.0) * _t9 * _t9);
        return dest;
    }

    /** {@code smoothstep_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment smoothstep_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment edge0, long edge0Offset, java.lang.foreign.MemorySegment edge1, long edge1Offset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _edge0x = edge0.get(_JAVA_DOUBLE_UNALIGNED, edge0Offset);
        double _edge0y = edge0.get(_JAVA_DOUBLE_UNALIGNED, edge0Offset + 8L);
        double _t8 = Math.max(0.0, Math.min(1.0, (src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) - _edge0x) / (edge1.get(_JAVA_DOUBLE_UNALIGNED, edge1Offset) - _edge0x)));
        double _t9 = Math.max(0.0, Math.min(1.0, (src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L) - _edge0y) / (edge1.get(_JAVA_DOUBLE_UNALIGNED, edge1Offset + 8L) - _edge0y)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, (3.0 - 2.0 * _t8) * _t8 * _t8);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, (3.0 - 2.0 * _t9) * _t9 * _t9);
        return dest;
    }

    public static java.lang.foreign.MemorySegment sqrt_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.sqrt_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment sqrt_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.sqrt(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.sqrt(_selfy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment step_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double edge) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.step_unsafe(_destBase, _srcBase, edge);
        return dest;
    }

    public static java.lang.foreign.MemorySegment step_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double edge) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset) < edge ? 0.0 : 1.0);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _selfy < edge ? 0.0 : 1.0);
        return dest;
    }

    public static java.lang.foreign.MemorySegment step_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double edgeX, double edgeY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.step_unsafe(_destBase, _srcBase, edgeX, edgeY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment step_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double edgeX, double edgeY) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset) < edgeX ? 0.0 : 1.0);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _selfy < edgeY ? 0.0 : 1.0);
        return dest;
    }

    public static java.lang.foreign.MemorySegment step_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment edge, long edgeOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _edgeBase = edge.address() + edgeOffset;
        Double2OpsKernelsAddress.step_unsafe(_destBase, _srcBase, _edgeBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment step_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment edge, long edgeOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _edgey = edge.get(_JAVA_DOUBLE_UNALIGNED, edgeOffset + 8L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset) < edge.get(_JAVA_DOUBLE_UNALIGNED, edgeOffset) ? 0.0 : 1.0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _selfy < _edgey ? 0.0 : 1.0);
        return dest;
    }

    public static java.lang.foreign.MemorySegment tan_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.tan_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment tan_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.tan(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.tan(_selfy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment tanh_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.tanh_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment tanh_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.tanh(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.tanh(_selfy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment trunc_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.trunc_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment trunc_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfx = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, _selfx >= 0.0 ? Math.floor(_selfx) : Math.ceil(_selfx));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _selfy >= 0.0 ? Math.floor(_selfy) : Math.ceil(_selfy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment ulp_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.ulp_unsafe(_destBase, _srcBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment ulp_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset) {
        double _selfy = src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset, Math.ulp(src.get(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, srcOffset)));
        dest.set(java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED, destOffset + 8L, Math.ulp(_selfy));
        return dest;
    }

    public static java.lang.foreign.MemorySegment preMul_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment mat, long matOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _matBase = mat.address() + matOffset;
        Double2OpsKernelsAddress.preMul_unsafe(_destBase, _srcBase, _matBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preMul_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment mat, long matOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _mat10 = mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 8L);
            double _mat11 = mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 24L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset), _selfx, mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 16L) * _selfy));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_mat10, _selfx, _mat11 * _selfy));
            return dest;
        } else {
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _mat10 = mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 8L);
            double _mat11 = mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 24L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset) * _selfx + mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 16L) * _selfy);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _mat10 * _selfx + _mat11 * _selfy);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment preMulDirectionMat2x3_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment mat, long matOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _matBase = mat.address() + matOffset;
        Double2OpsKernelsAddress.preMulDirectionMat2x3_unsafe(_destBase, _srcBase, _matBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preMulDirectionMat2x3_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment mat, long matOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _mat10 = mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 8L);
            double _mat11 = mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 24L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset), _selfx, mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 16L) * _selfy));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_mat10, _selfx, _mat11 * _selfy));
            return dest;
        } else {
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _mat10 = mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 8L);
            double _mat11 = mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 24L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset) * _selfx + mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 16L) * _selfy);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _mat10 * _selfx + _mat11 * _selfy);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment preMulDirectionMat3x3_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment mat, long matOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _matBase = mat.address() + matOffset;
        Double2OpsKernelsAddress.preMulDirectionMat3x3_unsafe(_destBase, _srcBase, _matBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preMulDirectionMat3x3_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment mat, long matOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _mat10 = mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 8L);
            double _mat11 = mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 32L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset), _selfx, mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 24L) * _selfy));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_mat10, _selfx, _mat11 * _selfy));
            return dest;
        } else {
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _mat10 = mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 8L);
            double _mat11 = mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 32L);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset) * _selfx + mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 24L) * _selfy);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _mat10 * _selfx + _mat11 * _selfy);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment preMulPositionMat4x4_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment mat, long matOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _matBase = mat.address() + matOffset;
        Double2OpsKernelsAddress.preMulPositionMat4x4_unsafe(_destBase, _srcBase, _matBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preMulPositionMat4x4_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment mat, long matOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preMulPositionMat4x4_api_mulAdd(dest, destOffset, src, srcOffset, mat, matOffset);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _mat10 = mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 8L);
        double _mat11 = mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 40L);
        double _mat13 = mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 104L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset), _selfx, java.lang.Math.fma(mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 32L), _selfy, mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 96L))));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_mat10, _selfx, java.lang.Math.fma(_mat11, _selfy, _mat13)));
        return dest;
    }

    /** {@code preMulPositionMat4x4_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preMulPositionMat4x4_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment mat, long matOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _mat10 = mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 8L);
        double _mat11 = mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 40L);
        double _mat13 = mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 104L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset) * _selfx + (mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 32L) * _selfy + mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 96L)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _mat10 * _selfx + (_mat11 * _selfy + _mat13));
        return dest;
    }

    public static java.lang.foreign.MemorySegment preMulPositionMat2x3_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment mat, long matOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _matBase = mat.address() + matOffset;
        Double2OpsKernelsAddress.preMulPositionMat2x3_unsafe(_destBase, _srcBase, _matBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preMulPositionMat2x3_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment mat, long matOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preMulPositionMat2x3_api_mulAdd(dest, destOffset, src, srcOffset, mat, matOffset);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _mat10 = mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 8L);
        double _mat11 = mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 24L);
        double _mat12 = mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 40L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset), _selfx, java.lang.Math.fma(mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 16L), _selfy, mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 32L))));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_mat10, _selfx, java.lang.Math.fma(_mat11, _selfy, _mat12)));
        return dest;
    }

    /** {@code preMulPositionMat2x3_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preMulPositionMat2x3_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment mat, long matOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _mat10 = mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 8L);
        double _mat11 = mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 24L);
        double _mat12 = mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 40L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset) * _selfx + (mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 16L) * _selfy + mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 32L)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _mat10 * _selfx + (_mat11 * _selfy + _mat12));
        return dest;
    }

    public static java.lang.foreign.MemorySegment preMulPositionMat3x3_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment mat, long matOffset) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _matBase = mat.address() + matOffset;
        Double2OpsKernelsAddress.preMulPositionMat3x3_unsafe(_destBase, _srcBase, _matBase);
        return dest;
    }

    public static java.lang.foreign.MemorySegment preMulPositionMat3x3_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment mat, long matOffset) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return preMulPositionMat3x3_api_mulAdd(dest, destOffset, src, srcOffset, mat, matOffset);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _mat10 = mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 8L);
        double _mat11 = mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 32L);
        double _mat12 = mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 56L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset), _selfx, java.lang.Math.fma(mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 24L), _selfy, mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 48L))));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_mat10, _selfx, java.lang.Math.fma(_mat11, _selfy, _mat12)));
        return dest;
    }

    /** {@code preMulPositionMat3x3_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment preMulPositionMat3x3_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment mat, long matOffset) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _mat10 = mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 8L);
        double _mat11 = mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 32L);
        double _mat12 = mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 56L);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset) * _selfx + (mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 24L) * _selfy + mat.get(_JAVA_DOUBLE_UNALIGNED, matOffset + 48L)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _mat10 * _selfx + (_mat11 * _selfy + _mat12));
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotate_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.rotate_unsafe(_destBase, _srcBase, angle);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotate_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t0 = Math.cosWithSin(angle);
            double _t1 = Math.sinWithCos(angle);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(_selfx, _t0, -(_selfy * _t1)));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_selfx, _t1, _selfy * _t0));
            return dest;
        } else {
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t0 = Math.cosWithSin(angle);
            double _t1 = Math.sinWithCos(angle);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _selfx * _t0 - _selfy * _t1);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _selfx * _t1 + _selfy * _t0);
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment rotateAround_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle, double pivotX, double pivotY) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        Double2OpsKernelsAddress.rotateAround_unsafe(_destBase, _srcBase, angle, pivotX, pivotY);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateAround_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, double angle, double pivotX, double pivotY) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t0 = angle * 0.5;
            double _t1 = Math.sinWithCos(_t0);
            double _t3 = _selfx - pivotX;
            double _t5 = _t1 + _t1;
            double _t6 = pivotY - _selfy;
            double _t7 = _t5 * _t1;
            double _t8 = _t5 * Math.cosWithSin(_t0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(-_t3, _t7, java.lang.Math.fma(_t6, _t8, _selfx)));
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t3, _t8, java.lang.Math.fma(_t6, _t7, _selfy)));
            return dest;
        } else {
            double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
            double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
            double _t0 = angle * 0.5;
            double _t1 = Math.sinWithCos(_t0);
            double _t3 = _selfx - pivotX;
            double _t5 = _t1 + _t1;
            double _t6 = pivotY - _selfy;
            double _t7 = _t5 * _t1;
            double _t8 = _t5 * Math.cosWithSin(_t0);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t6 * _t8 + _selfx - _t3 * _t7);
            dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t3 * _t8 + (_t6 * _t7 + _selfy));
            return dest;
        }
    }

    public static java.lang.foreign.MemorySegment rotateAround_unsafe(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment pivot, long pivotOffset, double angle) {
        long _destBase = dest.address() + destOffset;
        long _srcBase = src.address() + srcOffset;
        long _pivotBase = pivot.address() + pivotOffset;
        Double2OpsKernelsAddress.rotateAround_unsafe(_destBase, _srcBase, _pivotBase, angle);
        return dest;
    }

    public static java.lang.foreign.MemorySegment rotateAround_api(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment pivot, long pivotOffset, double angle) {
        if (!org.joml2.internal.kernels.FmaSwitch.ON) return rotateAround_api_mulAdd(dest, destOffset, src, srcOffset, pivot, pivotOffset, angle);
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _t0 = angle * 0.5;
        double _t1 = Math.sinWithCos(_t0);
        double _t3 = _selfx - pivot.get(_JAVA_DOUBLE_UNALIGNED, pivotOffset);
        double _t5 = _t1 + _t1;
        double _t6 = pivot.get(_JAVA_DOUBLE_UNALIGNED, pivotOffset + 8L) - _selfy;
        double _t7 = _t5 * _t1;
        double _t8 = _t5 * Math.cosWithSin(_t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, java.lang.Math.fma(-_t3, _t7, java.lang.Math.fma(_t6, _t8, _selfx)));
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, java.lang.Math.fma(_t3, _t8, java.lang.Math.fma(_t6, _t7, _selfy)));
        return dest;
    }

    /** {@code rotateAround_api} with plain multiply-adds ({@code joml.useFma}); reached only through it. */
    private static java.lang.foreign.MemorySegment rotateAround_api_mulAdd(java.lang.foreign.MemorySegment dest, long destOffset, java.lang.foreign.MemorySegment src, long srcOffset, java.lang.foreign.MemorySegment pivot, long pivotOffset, double angle) {
        java.lang.foreign.ValueLayout.OfDouble _JAVA_DOUBLE_UNALIGNED = java.lang.foreign.ValueLayout.JAVA_DOUBLE_UNALIGNED;
        double _selfx = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset);
        double _selfy = src.get(_JAVA_DOUBLE_UNALIGNED, srcOffset + 8L);
        double _t0 = angle * 0.5;
        double _t1 = Math.sinWithCos(_t0);
        double _t3 = _selfx - pivot.get(_JAVA_DOUBLE_UNALIGNED, pivotOffset);
        double _t5 = _t1 + _t1;
        double _t6 = pivot.get(_JAVA_DOUBLE_UNALIGNED, pivotOffset + 8L) - _selfy;
        double _t7 = _t5 * _t1;
        double _t8 = _t5 * Math.cosWithSin(_t0);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset, _t6 * _t8 + _selfx - _t3 * _t7);
        dest.set(_JAVA_DOUBLE_UNALIGNED, destOffset + 8L, _t3 * _t8 + (_t6 * _t7 + _selfy));
        return dest;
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

    /**
     * The floored remainder of x and y, exactly kotlin.Double.mod: q = floor(x / y) is off by
     * at most one (too large) while it fits the mantissa, so x - y * q with one correction is
     * the floored remainder - a zero one with the sign of x, like x % y; % (a runtime call) only
     * when it does not fit or y is infinite - and with joml.useFma off, which a CPU without the
     * instruction sets: there Math.fma is a software emulation hundreds of times slower than %.
     */
    private static double flooredMod(double x, double y) {
        if (org.joml2.internal.kernels.FmaSwitch.ON) {
            double q = Math.floor(x / y);
            if (java.lang.Math.abs(q) < 0x1p53 && java.lang.Math.abs(y) <= Double.MAX_VALUE) {
                double r = java.lang.Math.fma(-y, q, x);
                if (r * java.lang.Math.signum(y) < 0) r = java.lang.Math.fma(-y, q - 1.0, x);
                return r == 0 ? java.lang.Math.copySign(r, x) : r;
            }
        }
        double r = x % y;
        return r * java.lang.Math.signum(y) < 0 ? r + y : r;
    }
}
